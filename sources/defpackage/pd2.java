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
public class pd2 extends hh0 implements r8a, fu5, zt3, fke, ax7, lc4, er5, g16 {
    public static final float[] Se = new float[8];
    public static TextPaint Te;
    public static TextPaint Ue;
    public static TextPaint Ve;
    public static TextPaint We;
    public static TextPaint Xe;
    public int A0;
    public boolean A1;
    public vd2 A2;
    public int A3;
    public final ld6 A4;
    public float A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public float A9;
    public float Aa;
    public int Ab;
    public final cb7 Ac;
    public final xc2 Ad;
    public final ry1 Ae;
    public int B0;
    public boolean B1;
    public byte B2;
    public int B3;
    public int B4;
    public float B5;
    public boolean B6;
    public int B7;
    public w9b B8;
    public float B9;
    public float Ba;
    public float Bb;
    public fef Bc;
    public Runnable Bd;
    public RectF Be;
    public int C0;
    public boolean C1;
    public CharSequence C2;
    public int C3;
    public final ArrayList C4;
    public int C5;
    public boolean C6;
    public int C7;
    public int C8;
    public StaticLayout C9;
    public jza Ca;
    public float Cb;
    public gd2 Cc;
    public Runnable Cd;
    private final Path Ce;
    public int D0;
    public long D1;
    public int D2;
    public StaticLayout D3;
    public final ArrayList D4;
    public int D5;
    public boolean D6;
    public int D7;
    public qw9 D8;
    public int D9;
    public Integer Da;
    public int Db;
    public ule Dc;
    public int Dd;
    public ColorFilter[] De;
    public boolean E0;
    public boolean E1;
    public int E2;
    public uo E3;
    public uh6 E4;
    public boolean E5;
    public boolean E6;
    public int E7;
    public mie E8;
    public boolean E9;
    private Path Ea;
    public id2 Eb;
    public final boolean Ec;
    public int Ed;
    public int[] Ee;
    public boolean F0;
    public boolean F1;
    public int F2;
    public uo F3;
    public ArrayList F4;
    public String F5;
    public int F6;
    public boolean F7;
    public mie F8;
    public boolean F9;
    public float[] Fa;
    public final wa7 Fb;
    public final d57 Fc;
    public boolean Fd;
    public Paint Fe;
    public final Rect G0;
    public byte G1;
    public int G2;
    public StaticLayout G3;
    public CharacterStyle G4;
    public TLRPC.Message G5;
    public float G6;
    public final Rect G7;
    public int G8;
    public boolean G9;
    public final float Ga;
    public int Gb;
    public final ArrayList Gc;
    public float Gd;
    public boolean Ge;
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
    public StaticLayout H9;
    public float Ha;
    public int Hb;
    public final Stack Hc;
    public Paint Hd;
    public boolean He;
    public boolean I;
    public int I0;
    public boolean I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public int I5;
    public boolean I6;
    public final dd2 I7;
    public wo8 I8;
    public final RectF I9;
    public float Ia;
    public int Ib;
    private final Path Ic;
    public Drawable Id;
    public boolean Ie;
    public boolean J;
    public int J0;
    public byte J1;
    public boolean J2;
    public mie J3;
    public final ed2 J4;
    public int J5;
    public boolean J6;
    public final sd0 J7;
    public boolean J8;
    public m61 J9;
    public StaticLayout Ja;
    public int Jb;
    public c57 Jc;
    public boolean Jd;
    public final RectF Je;
    public boolean K;
    public int K0;
    public float K1;
    public m61 K2;
    public mie K3;
    public final z8a K4;
    public boolean K5;
    public boolean K6;
    public boolean K7;
    public boolean K8;
    public RectF K9;
    public int Ka;
    public int Kb;
    public final xc2 Kc;
    public tpb Kd;
    public boolean Ke;
    public boolean L;
    public int L0;
    public int L1;
    public int L2;
    public mie L3;
    public final u7 L4;
    public boolean L5;
    public boolean L6;
    public boolean L7;
    public boolean L8;
    public lo0 L9;
    public String La;
    public float Lb;
    public final xc2 Lc;
    public int Ld;
    public float Le;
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
    public kza Ma;
    public boolean Mb;
    public long Mc;
    public jd2 Md;
    public float Me;
    public xb7 N;
    public boolean N0;
    public long N1;
    public final md2[] N2;
    public boolean N3;
    public int N4;
    public boolean N5;
    public boolean N6;
    public final ImageReceiver N7;
    public int N8;
    public float N9;
    private Path Na;
    public TLRPC.TL_textWithEntities Nb;
    public float Nc;
    public StaticLayout Nd;
    public int Ne;
    public ub7 O;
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
    public final float[] Oa;
    public float Ob;
    public float Oc;
    public String Od;
    public int Oe;
    public boolean P;
    public int P0;
    public byte P1;
    public final RectF P2;
    public boolean P3;
    public vc2 P4;
    public zc2 P5;
    public int P6;
    public Drawable[] P7;
    public int P8;
    public float P9;
    public StaticLayout Pa;
    public int Pb;
    public db7[] Pc;
    public ed6 Pd;
    public float Pe;
    public final xia Q;
    public float Q0;
    public TLRPC.Document Q1;
    public final int[] Q2;
    public int Q3;
    public wc2 Q4;
    public int Q5;
    public od2 Q6;
    public int[] Q7;
    public final Rect Q8;
    public boolean Q9;
    public int Qa;
    public int Qb;
    public boolean Qc;
    private final Path Qd;
    public final sn Qe;
    public final bf9 R;
    public boolean R0;
    public boolean R1;
    public float R2;
    public int R3;
    public StaticLayout R4;
    public boolean R5;
    public int R6;
    public Drawable R7;
    public final RectF R8;
    public boolean R9;
    public String Ra;
    public int Rb;
    public boolean Rc;
    public final RectF Rd;
    public TL_stars.StarGift Re;
    public final b55 S;
    public boolean S0;
    public cl2 S1;
    public SpannableStringBuilder S2;
    public int S3;
    public double S4;
    public boolean S5;
    public boolean S6;
    public Drawable S7;
    private final Path S8;
    public boolean S9;
    public StaticLayout Sa;
    public boolean Sb;
    public int Sc;
    public Paint Sd;
    public final d55 T;
    public final RadialProgress2 T0;
    public int T1;
    public boolean T2;
    public int T3;
    public int T4;
    public int T5;
    public db7 T6;
    public int T7;
    public final float[] T8;
    public float T9;
    public int Ta;
    public final boolean Tb;
    public float Tc;
    private final Path Td;
    public boolean U;
    public final RadialProgress2 U0;
    public boolean U1;
    public boolean U2;
    public int U3;
    public int U4;
    public kza U5;
    public db7 U6;
    public boolean U7;
    public sn U8;
    public float U9;
    public String Ua;
    public float Ub;
    public float Uc;
    public float Ud;
    public long V;
    public boolean V0;
    public boolean V1;
    public long V2;
    public boolean V3;
    public final ArrayList V4;
    public boolean V5;
    public int V6;
    public boolean V7;
    public ed6 V8;
    public StaticLayout V9;
    public k2d Va;
    public final wd2 Vb;
    public boolean Vc;
    public float Vd;
    public mie W;
    public final int[] W0;
    public boolean W1;
    public boolean W2;
    public boolean W3;
    public final ArrayList W4;
    public dc7 W5;
    public int W6;
    public boolean W7;
    public uh6 W8;
    public int W9;
    public bxb Wa;
    public boolean Wb;
    public Drawable Wc;
    public float Wd;
    public final dd2 X0;
    public boolean X1;
    public boolean X2;
    public boolean X3;
    public float X4;
    public dc7 X5;
    public int X6;
    public CheckBoxBase X7;
    public ArrayList X8;
    private Path X9;
    public TLRPC.FileLocation Xa;
    public boolean Xb;
    public Paint Xc;
    public float Xd;
    public final ImageReceiver Y0;
    public boolean Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public xb7 Y5;
    public int Y6;
    public StaticLayout Y7;
    public int Y8;
    public final StaticLayout[] Y9;
    public String Ya;
    public boolean Yb;
    private final Path Yc;
    public int Yd;
    public ColorMatrixColorFilter Z0;
    public int Z1;
    public fd2 Z2;
    public int Z3;
    public int Z4;
    public boolean Z5;
    public int Z6;
    public StaticLayout Z7;
    public float Z8;
    public int Z9;
    public Object Za;
    public final sn Zb;
    public boolean Zc;
    public int Zd;
    public ed6 a0;
    public final sd0 a1;
    public int a2;
    public int a3;
    public int a4;
    public float a5;
    public boolean a6;
    public boolean a7;
    public final AtomicReference a8;
    public float a9;
    public boolean aa;
    public long ab;
    public i64 ac;
    public float ad;
    public int ae;
    public CornerPathEffect b0;
    public sd2 b1;
    public int b2;
    public qw9 b3;
    public int b4;
    public boolean b5;
    public boolean b6;
    public s6f b7;
    public final ImageReceiver b8;
    public float b9;
    public float ba;
    public String bb;
    public boolean bc;
    public float bd;
    public ac7 be;
    public int c0;
    public ed1 c1;
    public int c2;
    public boolean c3;
    public byte c4;
    public boolean c5;
    public boolean c6;
    public s6f c7;
    public int c8;
    public boolean c9;
    public int ca;
    public an cb;
    public final cd2 cc;
    public jd2 cd;
    public boolean ce;
    public long d0;
    public Paint d1;
    public int d2;
    public boolean d3;
    public int d4;
    public boolean d5;
    public xj5 d6;
    public int d7;
    public int d8;
    public Paint d9;
    public int da;
    public an db;
    public int dc;
    public jd2 dd;
    public boolean de;
    public boolean e;
    public mie e0;
    public ic9 e1;
    public int e2;
    public int e3;
    public boolean e4;
    public boolean e5;
    public AnimatorSet e6;
    public boolean e7;
    public float e8;
    public ymb e9;
    public final float[] ea;
    public k2d eb;
    public int ec;
    public CharSequence ed;
    public long ee;
    public boolean f;
    public ed6 f0;
    public Paint f1;
    public int f2;
    public qw9 f3;
    public boolean f4;
    public boolean f5;
    public final int f6;
    public boolean f7;
    public int f8;
    public TextPaint f9;
    public float fa;
    public k2d fb;
    public float fc;
    public boolean fd;
    public long fe;
    public CornerPathEffect g0;
    public Paint g1;
    public float g2;
    public int g3;
    public boolean g4;
    public boolean g5;
    public final int g6;
    public boolean g7;
    public int g8;
    public ii6 g9;
    public float ga;
    public bxb gb;
    public boolean gc;
    public boolean gd;
    public long ge;
    public int h;
    public int h0;
    public Paint h1;
    public float h2;
    public qw9 h3;
    public final RectF h4;
    public boolean h5;
    public boolean h6;
    public float h7;
    public int h8;
    public TLRPC.TL_textWithEntities h9;
    public StaticLayout ha;
    public String hb;
    public ValueAnimator hc;
    public int hd;
    public final RectF he;
    public hwe i0;
    public mdb i1;
    public int i2;
    public boolean i3;
    public final RectF i4;
    public boolean i5;
    public int i6;
    public int i7;
    public int i8;
    public CharSequence i9;
    public int ia;
    public String ib;
    public byte ic;
    public boolean id;
    public final RectF ie;
    public int j0;
    public boolean j1;
    public StaticLayout j2;
    public final ky9 j3;
    public TLObject j4;
    public int j5;
    public byte[] j6;
    public int j7;
    public int j8;
    public boolean j9;
    public int ja;
    public boolean jb;
    public final cd2 jc;
    public int jd;
    public boolean je;
    public qpb k0;
    public float k1;
    public StaticLayout k2;
    public StaticLayout k3;
    public TLRPC.PhotoSize k4;
    public float k5;
    public byte[] k6;
    public boolean k7;
    public boolean k8;
    public dc7 k9;
    public int ka;
    public boolean kb;
    public final SparseArray kc;
    public jd2 kd;
    public final RectF ke;
    public int l0;
    public float l1;
    public float l2;
    public int l3;
    public TLRPC.PhotoSize l4;
    public boolean l5;
    public boolean l6;
    public int l7;
    public boolean l8;
    public boolean l9;
    public int la;
    public boolean lb;
    public boolean lc;
    public Drawable ld;
    public boolean le;
    public long m0;
    public boolean m1;
    public float m2;
    public int m3;
    public BitmapDrawable m4;
    public boolean m5;
    public boolean m6;
    public int m7;
    public boolean m8;
    public byte m9;
    public CharSequence ma;
    public jn mb;
    public boolean mc;
    public final AtomicReference md;
    public mie me;
    public va4 n;
    public int n0;
    public boolean n1;
    public float n2;
    public boolean n3;
    public String n4;
    public float n5;
    public boolean n6;
    public CheckBoxBase[] n7;
    public boolean n8;
    public boolean n9;
    public boolean na;
    public jn nb;
    public float nc;
    public long nd;
    public ic9 ne;
    public m61 o0;
    public CheckBoxBase o1;
    public float o2;
    public ud2 o3;
    public String o4;
    public int o5;
    public boolean o6;
    public gw5 o7;
    public boolean o8;
    public byte o9;
    public boolean oa;
    public jn ob;
    public float oc;
    public int od;
    public int oe;
    public an p0;
    public CheckBoxBase p1;
    public boolean p2;
    public int p3;
    public boolean p4;
    public gmc p5;
    public boolean p6;
    public uh6 p7;
    public sn p8;
    public boolean p9;
    public Paint pa;
    public jn pb;
    public float pc;
    public int pd;
    public Paint pe;
    public boolean q0;
    public boolean q1;
    public m61 q2;
    public int q3;
    public float q4;
    public ArrayList q5;
    public boolean q6;
    public float q7;
    public float q8;
    public boolean q9;
    Path qa;
    public jn qb;
    public float qc;
    public int qd;
    public Paint qe;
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
    public sy9 ra;
    public m61 rb;
    public long rc;
    public int rd;
    public final m61 re;
    public cl1 s;
    public int s0;
    public float s1;
    public StaticLayout s2;
    public ac7 s3;
    public long s4;
    public are s5;
    public boolean s6;
    public ImageReceiver[] s7;
    public TLRPC.PhotoSize s8;
    public byte s9;
    private Path sa;
    public m61 sb;
    public float sc;
    public float sd;
    public float se;
    public int t0;
    public long t1;
    public StaticLayout t2;
    public ac7 t3;
    public long t4;
    public sn t5;
    public boolean t6;
    public sd0[] t7;
    public int t8;
    public boolean t9;
    public final float[] ta;
    public m61 tb;
    public float tc;
    public float td;
    public Paint te;
    public int u0;
    public int u1;
    public StaticLayout u2;
    public tb9 u3;
    public boolean u4;
    public int u5;
    public boolean u6;
    public boolean[] u7;
    public Drawable u8;
    private Path u9;
    public final ad2 ua;
    public float ub;
    public boolean uc;
    public r60 ud;
    public Paint ue;
    public rd2 v0;
    public fe0 v1;
    public float v2;
    public CharSequence v3;
    public boolean v4;
    public int v5;
    public boolean v6;
    public StaticLayout v7;
    public al9 v8;
    private Path v9;
    private Path va;
    public float vb;
    public float vc;
    public zia vd;
    public float ve;
    public final nk4 w;
    public td2 w0;
    public to2 w1;
    public float w2;
    public ac7 w3;
    public nn w4;
    public boolean w5;
    public boolean w6;
    public co w7;
    public al9 w8;
    public float[] w9;
    public final float[] wa;
    public qw9 wb;
    public float wc;
    public boolean wd;
    public int we;
    public boolean x;
    public int x0;
    public mt4 x1;
    public boolean x2;
    public int x3;
    public pd6 x4;
    public boolean x5;
    public boolean x6;
    public boolean x7;
    public al9 x8;
    public float[] x9;
    public kza xa;
    private Path xb;
    public float xc;
    public boolean xd;
    public ac7 xe;
    public final fo0 y;
    public int y0;
    public boolean y1;
    public RectF y2;
    public float y3;
    public zb7 y4;
    public float y5;
    public boolean y6;
    public int y7;
    public al9 y8;
    public float y9;
    public float ya;
    public final RectF yb;
    public int yc;
    public mq7 yd;
    public float ye;
    public int z0;
    public boolean z1;
    public qd2 z2;
    public float z3;
    public int z4;
    public int z5;
    public long z6;
    public int z7;
    public al9 z8;
    public float z9;
    public float za;
    public final RectF zb;
    public boolean zc;
    public boolean zd;
    public float ze;

    public pd2(Context context, int i, boolean z, d57 d57Var, ule uleVar) {
        super(context);
        boolean z2;
        this.f = true;
        this.w = new nk4((byte) 27);
        i63 i63Var = i63.h;
        this.y = new fo0(0, this, i63Var, 380L, false);
        xia xiaVar = new xia(null);
        this.Q = xiaVar;
        this.R = new bf9(this, xiaVar);
        this.S = new b55(this);
        this.T = new d55(this);
        this.G0 = new Rect();
        this.K0 = -1;
        this.L0 = -1;
        this.W0 = new int[4];
        this.M2 = new Drawable[2];
        this.N2 = new md2[2];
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
        this.A4 = new ld6(this);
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
        this.Y8 = -1;
        this.I9 = new RectF();
        this.Y9 = new StaticLayout[2];
        this.ea = new float[2];
        this.na = true;
        this.ta = new float[2];
        this.ua = new ad2(this);
        this.va = new Path();
        this.wa = new float[8];
        this.Ga = 1.0f;
        this.Na = new Path();
        this.Oa = new float[8];
        this.yb = new RectF();
        this.zb = new RectF();
        if (Build.VERSION.SDK_INT == 28) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Tb = z2;
        this.Ub = 1.0f;
        this.Vb = new wd2(this);
        this.Zb = new sn(200L, this, i63.g);
        this.cc = new cd2(this, (byte) 0);
        this.jc = new cd2(this, (byte) 1);
        this.kc = new SparseArray();
        this.yc = -1;
        this.Ac = new cb7();
        this.Gc = new ArrayList();
        this.Hc = new Stack();
        this.Ic = new Path();
        this.Kc = new xc2(this, (byte) 2);
        this.Lc = new xc2(this, (byte) 3);
        this.Sc = -1;
        this.Vc = false;
        this.Yc = new Path();
        this.md = new AtomicReference();
        this.nd = -1L;
        this.zd = false;
        this.Ad = new xc2(this, (byte) 0);
        this.Jd = true;
        this.Qd = new Path();
        this.Rd = new RectF();
        this.Td = new Path();
        this.ae = -1;
        this.he = new RectF();
        this.ie = new RectF();
        this.ke = new RectF();
        this.re = new m61(this);
        this.ve = 1.0f;
        this.Ae = new ry1(Float.class, "animationOffsetX", (byte) 1);
        this.Ce = new Path();
        this.Je = new RectF();
        this.Qe = new sn(this, 0L, 240L, i63Var);
        this.g6 = i;
        this.Dc = uleVar;
        xiaVar.b = uleVar;
        this.Ec = z;
        this.Fc = d57Var;
        if (d57Var == null) {
            this.Fc = new d57(context, (byte) 26);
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
        this.Fb = drawable;
        dd2 dd2Var = new dd2(this);
        this.I7 = dd2Var;
        dd2Var.C1 = true;
        dd2Var.o0(nm.M(21.0f));
        this.J7 = new sd0((ule) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b8 = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.o0(nm.M(4.0f));
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.N7 = imageReceiver2;
        imageReceiver2.C1 = true;
        imageReceiver2.o0(nm.M(26.1f));
        this.f6 = bu3.q(i).k();
        this.a1 = new sd0((ule) null);
        dd2 dd2Var2 = new dd2(this, this);
        this.X0 = dd2Var2;
        dd2Var2.C1 = true;
        dd2Var2.p0 = true;
        dd2Var2.k1 = this;
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.Y0 = imageReceiver3;
        imageReceiver3.C1 = true;
        imageReceiver3.p0 = true;
        this.T0 = new RadialProgress2(this, uleVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, uleVar);
        this.U0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(nm.M(15.0f));
        ed2 ed2Var = new ed2(this, this);
        this.J4 = ed2Var;
        ed2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        sn snVar = new sn(125L, 600L, i63Var);
        obj.v = snVar;
        obj.w = 1.0f;
        sn snVar2 = new sn(150L, i63.f);
        obj.B = snVar2;
        obj.J = false;
        if (z8a.N == null) {
            z8a.N = new Paint(1);
            z8a.O = new Paint(1);
            Paint paint = z8a.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            z8a.O.setStyle(style);
        }
        this.K4 = obj;
        obj.k = this;
        obj.n = this;
        snVar2.a = this;
        snVar.a = this;
        this.L4 = new u7(this, (byte) 1);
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
        drawable2.n = uleVar;
        drawable2.j = this;
        this.j3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static boolean A2(float f, float f2, float f3, float f4) {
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

    public static StaticLayout Q1(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3, int i4) {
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
        return mab.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, nm.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static boolean R2(jd2 jd2Var, float f, float f2) {
        RectF rectF = jd2Var.d;
        if (f >= rectF.left - nm.M(6.0f) && f <= rectF.right + nm.M(6.0f) && f2 >= rectF.top - nm.M(4.0f) && f2 <= rectF.bottom + nm.M(4.0f)) {
            return true;
        }
        return false;
    }

    public static int S1(ub7 ub7Var) {
        int i = 0;
        if (ub7Var != null) {
            if ((ub7Var.l & 2) == 0) {
                i = nm.M(4.0f);
            }
            if ((ub7Var.l & 1) == 0) {
                return nm.M(4.0f) + i;
            }
        }
        return i;
    }

    public static int T1(StaticLayout staticLayout) {
        if (staticLayout.getLineCount() <= 0) {
            return 0;
        }
        return (int) Math.ceil(staticLayout.getLineWidth(0));
    }

    public static void V3(fd2 fd2Var, ac7 ac7Var, int i, boolean z) {
        StaticLayout staticLayout;
        if (ac7Var != null) {
            ArrayList arrayList = ac7Var.f;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    fd2Var.m(((zb7) arrayList.get(0)).e, z);
                    return;
                }
                fd2Var.b = yle.i2;
                CharSequence charSequence = ac7Var.a;
                if (charSequence == null) {
                    charSequence = "";
                }
                CharSequence charSequence2 = charSequence;
                if (i <= 0) {
                    Point point = nm.q;
                    i = Math.min(point.x, point.y);
                }
                int i2 = i;
                TextPaint textPaint = fd2Var.b;
                if (textPaint == null) {
                    textPaint = fd2Var.a;
                }
                TextPaint textPaint2 = textPaint;
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint2, i2).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
                } else {
                    staticLayout = new StaticLayout(charSequence2, textPaint2, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                fd2Var.m(staticLayout, z);
                return;
            }
        }
        fd2Var.m(null, z);
    }

    public static android.graphics.PointF Y1(int r3, int r4, int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.Y1(int, int, int, int):android.graphics.PointF");
    }

    public static void a1(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((nm.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static boolean c3(String str) {
        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_channel_direct".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_aicomposetone".equals(str)) {
            return false;
        }
        return true;
    }

    public static int[] f2(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        oke okeVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof x6f) && (okeVar = ((x6f) characterStyle).a) != null && (messageEntity = okeVar.d) != null) {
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

    public static CharSequence g4(TLRPC.TL_textWithEntities tL_textWithEntities, dc7 dc7Var) {
        String str = tL_textWithEntities.text;
        if (str == null) {
            str = "";
        }
        CharSequence valueOf = SpannableStringBuilder.valueOf(str);
        try {
            dc7.b(valueOf, tL_textWithEntities.entities, dc7Var.c4(), true, false, false, 0);
            valueOf = oz3.m(valueOf, yle.i2.getFontMetricsInt(), false, null, 0);
            return dc7.Q5(valueOf, tL_textWithEntities.entities, yle.i2.getFontMetricsInt(), false);
        } catch (Exception e) {
            ug4.g(e, true);
            return valueOf;
        }
    }

    private long getAuthorBotVerificationId() {
        dc7 dc7Var;
        k2d k2dVar = this.Va;
        if (k2dVar != null) {
            return gj3.c(k2dVar);
        }
        if (this.Wa != null && (dc7Var = this.W5) != null && dc7.E0(dc7Var.k) != 1271266957 && this.Wa.signature_profiles) {
            long n = gj3.n(this.W5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.g6;
            if (i >= 0) {
                k2d b2 = mk7.w1(i2).b2(Long.valueOf(n));
                if (b2 != null) {
                    return gj3.c(b2);
                }
            } else {
                bxb O0 = mk7.w1(i2).O0(Long.valueOf(-n));
                if (O0 != null) {
                    return gj3.c(O0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        k2d k2dVar = this.Va;
        if (k2dVar != null) {
            return faf.r(k2dVar);
        }
        bxb bxbVar = this.Wa;
        dc7 dc7Var = this.W5;
        if (bxbVar != null) {
            if (dc7Var != null && dc7.E0(dc7Var.k) != 1271266957 && this.Wa.signature_profiles) {
                long n = gj3.n(this.W5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.g6;
                if (i >= 0) {
                    k2d b2 = mk7.w1(i2).b2(Long.valueOf(n));
                    if (b2 != null) {
                        return faf.r(b2);
                    }
                } else {
                    bxb O0 = mk7.w1(i2).O0(Long.valueOf(-n));
                    if (O0 != null) {
                        return O0.title;
                    }
                }
            }
            return this.Wa.title;
        } else if (dc7Var != null && dc7Var.E4()) {
            return this.W5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        dc7 dc7Var;
        k2d k2dVar = this.Va;
        if (k2dVar != null) {
            Long h = faf.h(k2dVar);
            k2d k2dVar2 = this.Va;
            if (h != null) {
                TLRPC.EmojiStatus emojiStatus = k2dVar2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.bb = ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug;
                }
                return h;
            } else if (k2dVar2.premium) {
                return a.b.getDrawable(2131232322).mutate();
            } else {
                return null;
            }
        } else if (this.Wa != null && (dc7Var = this.W5) != null && dc7.E0(dc7Var.k) != 1271266957 && this.Wa.signature_profiles) {
            long n = gj3.n(this.W5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.g6;
            if (i >= 0) {
                k2d b2 = mk7.w1(i2).b2(Long.valueOf(n));
                if (b2 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = b2.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.bb = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return faf.h(b2);
            }
            bxb O0 = mk7.w1(i2).O0(Long.valueOf(-n));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = O0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.bb = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(gj3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (E2()) {
            return nm.M(24.0f);
        }
        if (c4()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return nm.M(f);
    }

    private static TextPaint getCompactAdminPaint() {
        TextPaint textPaint = Xe;
        if (textPaint == null) {
            textPaint = new TextPaint(yle.O2);
            Xe = textPaint;
        }
        textPaint.setTypeface(yle.O2.getTypeface());
        Xe.setTextSize(yle.O2.getTextSize() - nm.M(1.5f));
        return Xe;
    }

    private float getCompactAfterTextTimeX() {
        int M;
        int compactLeft = getCompactLeft();
        if (this.k7) {
            M = 0;
        } else {
            M = this.W5.v2 + nm.M(6.0f);
        }
        return compactLeft + M;
    }

    private float getCompactAfterTextTimeY() {
        int lineBaseline;
        ArrayList arrayList = this.W5.C2;
        zb7 zb7Var = (zb7) h50.g(1, arrayList);
        StaticLayout staticLayout = zb7Var.e;
        if (staticLayout != null && staticLayout.getLineCount() != 0 && this.ha.getLineCount() != 0) {
            int lineCount = zb7Var.e.getLineCount() - 1;
            wd2 wd2Var = this.Vb;
            float s = zb7Var.s(arrayList, wd2Var) + this.x0 + zb7Var.f + wd2Var.k0;
            boolean z = this.k7;
            StaticLayout staticLayout2 = zb7Var.e;
            if (z) {
                lineBaseline = nm.M(2.0f) + staticLayout2.getLineBottom(lineCount);
            } else {
                lineBaseline = staticLayout2.getLineBaseline(lineCount) - this.ha.getLineBaseline(0);
            }
            return s + lineBaseline;
        }
        return (this.m7 - nm.M(7.5f)) - this.ha.getHeight();
    }

    private int getCompactHeaderAboveNameHeight() {
        if (this.id) {
            return 0;
        }
        return this.hd;
    }

    private int getCompactHeaderColor() {
        return yle.u0(yle.z6, this.Dc);
    }

    private static int getCompactHeaderTextShrink() {
        return nm.M(1.0f);
    }

    private int getCompactInShift() {
        if (E2()) {
            return (((getCompactAvatarColumnWidth() + nm.M(12.0f)) + getCompactWideInset()) - nm.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameLift() {
        if (p2()) {
            return nm.M(2.0f);
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (J2() && (i = this.ia) > 0) {
            return nm.M(8.0f) + i + getCompactPaidShift();
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.S9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.ab != 0) {
            compactLeft += nm.M(20.0f);
        }
        if (this.C9 != null) {
            compactLeft += this.D9;
        }
        if (this.Za != null && this.Z6 <= 0) {
            compactLeft += nm.M(1.0f) + (nm.M(20.0f) - nm.M(2.0f));
        }
        if (this.H9 != null) {
            int i = 0;
            float lineWidth = this.H9.getLineWidth(0) + nm.M(8.0f);
            if (n2()) {
                i = nm.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + nm.M(8.0f) + getCompactPaidShift();
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.L) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = ((nm.M(f) + getCompactHeaderAboveNameHeight()) - getCompactNameLift()) + this.Vb.k0;
        StaticLayout staticLayout = this.C9;
        if (staticLayout != null && this.ha != null && staticLayout.getLineCount() > 0 && this.ha.getLineCount() > 0) {
            M += this.C9.getLineBaseline(0) - this.ha.getLineBaseline(0);
        }
        xb7 xb7Var = this.N;
        if (xb7Var != null) {
            wb7 wb7Var = xb7Var.m;
            if (wb7Var.j) {
                return (wb7Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactPaidShift() {
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7.E0(dc7Var.k) < 0 && getStarsPrice() > 0) {
            return nm.M(2.0f);
        }
        return 0;
    }

    private int getCompactReactionsGap() {
        if (E2()) {
            return nm.M(6.0f);
        }
        return 0;
    }

    private int getCompactReactionsTrimDp() {
        if (E2() && this.W5 != null && this.N == null && !this.R.p && !this.F7) {
            return 1;
        }
        return 0;
    }

    private int getCompactSideButtonColumn() {
        dc7 dc7Var;
        if (this.lc && this.m9 != 0 && (dc7Var = this.W5) != null && dc7Var.h5()) {
            return nm.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (E2()) {
            return nm.M(71.0f) * this.h7;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.g7) {
            return nm.M(71.0f);
        }
        return 0;
    }

    private float getCompactTextRight() {
        float left;
        if (this.N != null && this.O != null) {
            float compactContentWidth = getCompactContentWidth() + getCompactLeft();
            if (D2()) {
                left = this.Me;
            } else {
                left = getLeft();
            }
            return compactContentWidth - left;
        }
        return getCompactRight();
    }

    private int getCompactWideInset() {
        if (E2()) {
            return this.W5.B0();
        }
        return 0;
    }

    private hw1 getDraftMessageMeasureController() {
        id2 id2Var = this.Eb;
        if (id2Var != null) {
            return id2Var.R();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.Z0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            nm.p2(colorMatrix, 0.9f);
            nm.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.Z0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private to2 getForwardVerifiedSpan() {
        to2 to2Var = this.w1;
        if (to2Var == null) {
            wo2 wo2Var = new wo2(getContext().getResources().getDrawable(2131232831).mutate(), getContext().getResources().getDrawable(2131232832).mutate());
            wo2Var.x = true;
            to2Var = new to2(0, wo2Var);
            this.w1 = to2Var;
            to2Var.d = false;
        }
        ((wo2) to2Var.c).b.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.u9, this.Dc), PorterDuff.Mode.MULTIPLY));
        this.w1.c((int) (yle.R2.getTextSize() * 0.95f));
        return this.w1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.t1) {
            parentWidth = this.O0;
        }
        if (!nm.E && nm.S1()) {
            if (!nm.R1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - nm.o1(parentWidth, 0, 0);
            }
            return parentWidth;
        }
        return parentWidth;
    }

    private int getNameAvatarCompactSize() {
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.d3()) {
            return 20;
        }
        return 16;
    }

    private float getNameAvatarOffset() {
        float f;
        if (F2()) {
            f = getNameAvatarCompactSize() + 5;
        } else {
            f = 32.33f;
        }
        return nm.M(f);
    }

    private int getNameHeight() {
        int i;
        dc7 dc7Var;
        if (this.S9 && !F2()) {
            if (this.H9 == null) {
                return nm.M(31.0f);
            }
            return nm.M(37.66f);
        }
        if (E2() && (dc7Var = this.W5) != null && dc7Var.b3()) {
            i = nm.M(2.0f);
        } else {
            i = 0;
        }
        return ((int) (yle.Q2.getTextSize() + nm.M(5.0f))) + i;
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        wd2 wd2Var = this.Vb;
        boolean z = wd2Var.S2;
        boolean z2 = this.S9;
        float f3 = 0.0f;
        if (z) {
            f = nm.X1(!z2, z2, wd2Var.N1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = yle.Q2.getTextSize() + nm.M(5.0f);
        if (this.H9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = nm.M(f2);
        if (!F2()) {
            f3 = f;
        }
        return nm.V1(textSize, M, f3);
    }

    private ArrayList<ukc> getRecentRepliers() {
        nic nicVar;
        xb7 xb7Var = this.N;
        if (xb7Var != null && !xb7Var.d.isEmpty() && (nicVar = ((dc7) this.N.d.get(0)).k.replies) != null) {
            return nicVar.recent_repliers;
        }
        nic nicVar2 = this.W5.k.replies;
        if (nicVar2 != null) {
            return nicVar2.recent_repliers;
        }
        return null;
    }

    private qz9 getRoundVideoTimeline() {
        TLRPC.Document document;
        dc7 dc7Var = this.W5;
        if (dc7Var != null) {
            document = dc7Var.I0();
        } else {
            document = null;
        }
        if (document == null) {
            return null;
        }
        return this.W5.W1(pz9.a(document.id));
    }

    private int getSelectionOverlayColor() {
        int i;
        ule uleVar = this.Dc;
        if (uleVar == null) {
            return 0;
        }
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.b4()) {
            i = yle.Jc;
        } else {
            i = yle.ma;
        }
        return uleVar.h(i);
    }

    private int[] getSpokenWords() {
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.k != null && dc7Var.h5() && !dc7Var.M2) {
            return dc7Var.k.voiceTranscriptionWords;
        }
        return null;
    }

    private float getUseTranscribeButtonProgress() {
        wd2 wd2Var = this.Vb;
        boolean z = wd2Var.q1;
        boolean z2 = this.O4;
        if (z) {
            float f = wd2Var.N1;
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
        dc7 dc7Var = this.W5;
        if (dc7Var != null && this.P1 == 3 && this.s3 != null && !this.z1 && this.N == null && dc7Var.h5()) {
            float c = this.s3.c(this.Vb) - nm.M(48.0f);
            if (c > 0.0f && T2()) {
                return mob.z(-this.pd, getVoiceHeaderTop(), c, 0.0f);
            }
        }
        return 0.0f;
    }

    public static String i4(dc7 dc7Var, dc7 dc7Var2, boolean z, int i) {
        TLRPC.Message message;
        zhc zhcVar;
        if (!dc7Var.w1 && !dc7Var.E4() && !dc7.o4(dc7Var.k) && !dc7.r5(dc7Var.k)) {
            if (!dc7Var.r1 || dc7Var.k.date != 2147483646) {
                if (dc7Var.V != 0) {
                    return fj6.T(dc7Var.V) + ", " + fj6.D0().o0().format(dc7Var.V * 1000);
                } else if (dc7Var.k2) {
                    return fj6.T(dc7Var2.k.date) + ", " + fj6.D0().o0().format(dc7Var2.k.date * 1000);
                } else if (z) {
                    if (mk7.w1(dc7Var.K1).r4.m0.f) {
                        if (i == 0 && dc7Var.m3()) {
                            i = ConnectionsManager.getInstance(dc7Var.K1).getCurrentTime();
                        }
                        return fj6.L(i);
                    }
                    return fj6.M0(2131751133, null) + " " + fj6.D0().o0().format(dc7Var2.k.date * 1000);
                } else if (dc7Var.o2 && (zhcVar = (message = dc7Var.k).fwd_from) != null && ((zhcVar.date != 0 || zhcVar.saved_date != 0) && !(dc7.s1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    zhc zhcVar2 = dc7Var.k.fwd_from;
                    int i2 = zhcVar2.saved_date;
                    if (i2 == 0) {
                        i2 = zhcVar2.date;
                    }
                    return fj6.O(i2);
                } else {
                    return fj6.D0().o0().format(dc7Var2.k.date * 1000);
                }
            }
            return "";
        }
        return "";
    }

    public static SpannableStringBuilder j4(CharSequence charSequence) {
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

    public static boolean k3() {
        return tuh.e(2);
    }

    public static StaticLayout l3(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder j4 = j4(charSequence);
        if (j4 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(j4, textPaint, i, truncateAt);
            int M = nm.M(2.0f) + Math.max(1, (int) Math.ceil(Math.max(textPaint.measureText(ellipsize, 0, ellipsize.length()), Layout.getDesiredWidth(ellipsize, textPaint))));
            return mab.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    public static void o4() {
        if (Te == null) {
            TextPaint textPaint = new TextPaint(1);
            Te = textPaint;
            Ue = mob.i(textPaint, 1);
            TextPaint textPaint2 = new TextPaint(1);
            Ve = textPaint2;
            We = mob.i(textPaint2, 1);
        }
        float textSize = yle.i2.getTextSize() * 0.75f;
        Te.setTextSize(textSize);
        Ue.setTextSize(textSize);
        Ve.setTextSize(yle.S2.getTextSize() - getCompactHeaderTextShrink());
        We.setTextSize(yle.T2.getTextSize() - getCompactHeaderTextShrink());
    }

    public static void r0(ImageReceiver imageReceiver) {
        Bitmap m;
        if (imageReceiver != null && (m = imageReceiver.m()) != null) {
            m.recycle();
            imageReceiver.e0(null);
        }
    }

    public static StaticLayout w(SpannableStringBuilder spannableStringBuilder, TextPaint textPaint, int i, int[] iArr, int[] iArr2) {
        return StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, i).setIndents(iArr, iArr2).setMaxLines(2).setBreakStrategy(0).setHyphenationFrequency(0).setEllipsize(TextUtils.TruncateAt.END).setIncludePad(false).build();
    }

    public static kd2 y0(int i, String str, int i2, float f) {
        kd2 kd2Var = new kd2();
        kd2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, yle.G2, i2, TextUtils.TruncateAt.END), yle.G2, nm.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        kd2Var.d = staticLayout;
        kd2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            kd2Var.c = ((float) (kd2Var.b - Math.ceil(kd2Var.d.getLineWidth(0)))) / 2.0f;
            kd2Var.c -= (int) kd2Var.d.getLineLeft(0);
        }
        return kd2Var;
    }

    @Override
    public final void A(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.A(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final void A0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.A0(long, long):void");
    }

    public final void A1(Canvas canvas, ac7 ac7Var, Path path, boolean z, float f, float f2, float f3) {
        CornerPathEffect cornerPathEffect;
        float f4;
        int i;
        if (!path.isEmpty() && f2 > 0.0f) {
            RectF rectF = this.Rd;
            path.computeBounds(rectF, false);
            canvas.save();
            canvas.scale(f, f, rectF.centerX(), rectF.centerY());
            this.Sd.setColor(yle.q1(f2 * f3, this.Yd));
            Paint paint = this.Sd;
            if (z) {
                cornerPathEffect = ed6.c();
            } else {
                cornerPathEffect = null;
            }
            paint.setPathEffect(cornerPathEffect);
            canvas.drawPath(path, this.Sd);
            canvas.clipRect(rectF);
            canvas.clipPath(path);
            float f5 = 1.0f / f;
            canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
            ArrayList arrayList = ac7Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                zb7 zb7Var = (zb7) obj;
                StaticLayout staticLayout = zb7Var.e;
                if (staticLayout != null) {
                    TextPaint paint2 = staticLayout.getPaint();
                    int color = paint2.getColor();
                    paint2.setColor(yle.q1(f3, so2.f(f2, so2.p(color, 255), this.Zd)));
                    canvas.save();
                    if (zb7Var.o()) {
                        float f6 = ac7Var.e;
                        if (zb7Var.M) {
                            i = nm.M(10.0f);
                        } else {
                            i = 0;
                        }
                        f4 = f6 - i;
                    } else {
                        f4 = 0.0f;
                    }
                    canvas.translate(-f4, zb7Var.s(ac7Var.f, this.Vb) + this.Gd + zb7Var.f);
                    zb7Var.e.draw(canvas);
                    canvas.restore();
                    paint2.setColor(color);
                }
            }
            canvas.restore();
        }
    }

    public final void A3(int i, int i2, String str) {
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

    public void A4() {
        int compactAvatarColumnDp;
        dc7 dc7Var = this.W5;
        if (dc7Var == null) {
            return;
        }
        float f = this.ye + this.ze;
        if (!dc7Var.c4() || this.W5.E2) {
            f += this.u1;
        }
        if (E2()) {
            f += getCompactSideMenuShift();
        } else if (this.f7 && !this.W5.c4() && this.O != null) {
            if (q3()) {
                compactAvatarColumnDp = 48;
            } else {
                compactAvatarColumnDp = getCompactAvatarColumnDp();
            }
            f += nm.M(71 - compactAvatarColumnDp) * this.h7;
        }
        setTranslationX(f);
    }

    public final boolean B(MotionEvent motionEvent) {
        RectF rectF;
        id2 id2Var;
        qw9 qw9Var;
        boolean z = false;
        if (this.H9 != null && (rectF = this.K9) != null && (this.Va != null || this.Wa != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) V1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.H9.getText());
                lo0[] lo0VarArr = (lo0[]) spannableString.getSpans(0, spannableString.length(), lo0.class);
                if (contains && lo0VarArr != null && lo0VarArr.length > 0) {
                    z = true;
                }
                this.d3 = z;
                if (z && (qw9Var = this.f3) != null) {
                    qw9Var.setHotspot((int) motionEvent.getX(), (int) V1(motionEvent));
                    this.f3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.d3 && (id2Var = this.Eb) != null) {
                    id2Var.p(this);
                }
                qw9 qw9Var2 = this.f3;
                if (qw9Var2 != null) {
                    qw9Var2.setState(StateSet.NOTHING);
                }
                this.d3 = false;
            }
            return this.d3;
        }
        this.d3 = false;
        return false;
    }

    public final void B0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = zt5.z().t(pg4.D(document));
        if (t != null) {
            A0(t[0], t[1]);
        } else {
            A0(this.W5.H0, document.size);
        }
    }

    public final void B1(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, float f2, float f3, float f4, boolean z6, boolean z7) {
        float photoBottom;
        float f5;
        float f6;
        float f7;
        int M;
        int M2;
        int i;
        Drawable i2;
        Drawable drawable;
        int u0;
        float f8;
        dc7 dc7Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.P1 != 7 || ((dc7Var = this.W5) != null && dc7Var.t4())) {
            photoBottom = getPhotoBottom() + this.z0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.R.i(this.Vb.N1) + nm.M(this.M ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - nm.M(8.5f);
        dc7 dc7Var2 = this.W5;
        float M4 = (dc7Var2 == null || !dc7Var2.Y2()) ? 0.0f : nm.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            aq7 aq7Var = yle.y3;
            if (c4()) {
                if (this.W5.f6()) {
                    f5 = 1.0f;
                    u0 = yle.u0(F2() ? yle.za : yle.Tc, this.Dc);
                    int i3 = this.l7;
                    f8 = z5 ? 24.0f : 22.0f;
                    aq7Var.getClass();
                    f7 = 4.0f;
                    hh0.s(aq7Var, ((i3 - nm.M(f8)) - nm.M(12.0f)) + M4, (M3 - nm.M(12.0f)) + f2);
                    aq7Var.setAlpha((int) (this.q4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    u0 = yle.u0(yle.ed, this.Dc);
                    int i4 = this.l7;
                    f8 = z5 ? 24.0f : 22.0f;
                    aq7Var.getClass();
                    hh0.s(aq7Var, ((i4 - nm.M(f8)) - nm.M(12.0f)) + M4, (M3 - nm.M(12.0f)) + f2);
                    aq7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                u0 = yle.u0(yle.yb, this.Dc);
                aq7Var.getClass();
                f6 = 18.5f;
                hh0.s(aq7Var, (this.l7 - nm.M(18.5f)) - nm.M(12.0f), ((f3 - nm.M(8.5f)) - nm.M(12.0f)) + f2);
                aq7Var.setAlpha((int) (f10 * 255.0f));
            }
            aq7Var.a(u0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, aq7Var.getBounds().centerX(), aq7Var.getBounds().centerY());
            }
            aq7Var.draw(canvas);
            aq7Var.setAlpha(255);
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
            if (c4()) {
                if (z6) {
                    canvas.save();
                }
                if (this.W5.f6()) {
                    drawable = i2("drawableMsgStickerCheck");
                    if (z) {
                        if (z6) {
                            canvas.translate(nm.M(4.8f) * (f5 - f4), 0.0f);
                        }
                        hh0.s(drawable, ((this.l7 - nm.M(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        hh0.s(drawable, ((this.l7 - nm.M(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.q4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * nm.M(4.8f), 0.0f);
                        }
                        hh0.s(yle.z3, (this.l7 - nm.M(z5 ? 28.3f : 26.3f)) - yle.z3.getIntrinsicWidth(), (M3 - yle.z3.getIntrinsicHeight()) + f2);
                    } else {
                        hh0.s(yle.z3, (this.l7 - nm.M(z5 ? 23.5f : 21.5f)) - yle.z3.getIntrinsicWidth(), (M3 - yle.z3.getIntrinsicHeight()) + f2);
                    }
                    yle.z3.setAlpha((int) (this.q4 * 255.0f * f10));
                    drawable = yle.z3;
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
                        canvas.translate((f5 - f4) * nm.M(f7), 0.0f);
                    }
                    i2 = i2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    hh0.s(i2, ((this.l7 - nm.M(22.5f)) - i2.getIntrinsicWidth()) + M4, ((f3 - nm.M((this.I || this.H) ? 9.0f : 8.0f)) - i2.getIntrinsicHeight()) + f2);
                } else {
                    i2 = i2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    hh0.s(i2, ((this.l7 - nm.M(f6)) - i2.getIntrinsicWidth()) + M4, ((f3 - nm.M((this.I || this.H) ? 9.0f : 8.0f)) - i2.getIntrinsicHeight()) + f2);
                }
                i2.setAlpha((int) (f10 * 255.0f));
                if (z8) {
                    canvas.save();
                    canvas.scale(f9, f9, i2.getBounds().centerX(), i2.getBounds().centerY());
                }
                i2.draw(canvas);
                if (z8) {
                    canvas.restore();
                }
                if (z6) {
                    canvas.restore();
                }
                i2.setAlpha(255);
            }
        }
        if (z) {
            if (c4()) {
                Drawable i22 = this.W5.f6() ? i2("drawableMsgStickerHalfCheck") : yle.A3;
                hh0.s(i22, ((this.l7 - nm.M(z5 ? 23.5f : 21.5f)) - i22.getIntrinsicWidth()) + M4, (M3 - i22.getIntrinsicHeight()) + f2);
                i22.setAlpha((int) (this.q4 * 255.0f * f10));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, i22.getBounds().centerX(), i22.getBounds().centerY());
                }
                i22.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                i22.setAlpha(255);
            } else {
                Drawable i23 = i2(z7 ? "drawableMsgOutHalfCheckSelected" : "drawableMsgOutHalfCheck");
                hh0.s(i23, (this.l7 - nm.M(18.0f)) - i23.getIntrinsicWidth(), ((f3 - nm.M((this.I || this.H) ? 9.0f : 8.0f)) - i23.getIntrinsicHeight()) + f2);
                i23.setAlpha((int) (f10 * 255.0f));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, i23.getBounds().centerX(), i23.getBounds().centerY());
                }
                i23.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                i23.setAlpha(255);
            }
        }
        if (z4) {
            boolean c4 = c4();
            int i5 = this.l7;
            if (c4) {
                M = i5 - nm.M(34.5f);
                M2 = nm.M(26.5f);
            } else {
                M = i5 - nm.M(32.0f);
                if (!this.I && !this.H) {
                    f11 = 21.0f;
                }
                M2 = nm.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.i4;
            rectF.set((int) (M + M4), f12, nm.M(14.0f) + i, nm.M(14.0f) + f12);
            int alpha = yle.Z1.getAlpha();
            yle.Z1.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, nm.M(f5), nm.M(f5), yle.Z1);
            yle.Z1.setAlpha(alpha);
            hh0.s(yle.d4, nm.M(6.0f) + i, f12 + nm.M(2.0f));
            yle.d4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, yle.d4.getBounds().centerX(), yle.d4.getBounds().centerY());
            }
            yle.d4.draw(canvas);
            yle.d4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final void B2() {
        id2 id2Var = this.Eb;
        if (id2Var != null && id2Var.j()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void B3(boolean z, boolean z2) {
        xb7 xb7Var;
        xb7 xb7Var2;
        int i;
        dc7 dc7Var;
        if (!z2 || (dc7Var = this.W5) == null || !dc7Var.a0) {
            if (z) {
                this.u3 = null;
                CheckBoxBase checkBoxBase = this.p1;
                ule uleVar = this.Dc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, uleVar, this);
                    this.p1 = checkBoxBase2;
                    if (this.R0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.H != uleVar) {
                    checkBoxBase.H = uleVar;
                    checkBoxBase.b();
                }
                CheckBoxBase checkBoxBase3 = this.p1;
                if (F2()) {
                    i = yle.a7;
                } else {
                    i = -1;
                }
                checkBoxBase3.A = i;
            }
            if (z && (((xb7Var = this.N) != null && xb7Var.d.size() > 1) || ((xb7Var2 = this.Y5) != null && xb7Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase4 = this.o1;
                ule uleVar2 = this.Dc;
                if (checkBoxBase4 == null) {
                    CheckBoxBase checkBoxBase5 = new CheckBoxBase(21, uleVar2, this);
                    this.o1 = checkBoxBase5;
                    if (!checkBoxBase5.y) {
                        checkBoxBase5.y = true;
                        checkBoxBase5.b();
                    }
                    if (this.R0) {
                        this.o1.l = true;
                    }
                } else if (checkBoxBase4.H != uleVar2) {
                    checkBoxBase4.H = uleVar2;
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

    public final void B4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.B4():void");
    }

    public final boolean C(MotionEvent motionEvent) {
        id2 id2Var;
        if (this.H9 == null || (id2Var = this.Eb) == null || !id2Var.c()) {
            return false;
        }
        boolean contains = this.I9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.J9 == null) {
            this.J9 = new m61(this);
        }
        if (motionEvent.getAction() == 0) {
            this.J9.c(contains);
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                this.J9.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.J9.i) {
                this.Eb.P1(this);
            }
            this.J9.c(false);
        } else if (motionEvent.getAction() == 3) {
            this.J9.c(false);
        }
        return this.J9.i;
    }

    public final void C0(int i) {
        int i2;
        int u0;
        int i3;
        int i4;
        int i5;
        if (this.W5.U4()) {
            if (this.W5.c4()) {
                i5 = yle.Ib;
            } else {
                i5 = yle.vd;
            }
            u0 = yle.u0(i5, this.Dc);
        } else {
            if (i == 0) {
                if (this.K5) {
                    if (this.W5.c4()) {
                        i3 = yle.Cb;
                    } else {
                        i3 = yle.id;
                    }
                    u0 = yle.u0(i3, this.Dc);
                } else {
                    al9 al9Var = this.w8;
                    if (al9Var != null) {
                        u0 = al9Var.h();
                    } else {
                        al9 al9Var2 = this.y8;
                        if (al9Var2 != null) {
                            u0 = al9Var2.h();
                        }
                    }
                }
            }
            if (this.W5.c4()) {
                i2 = yle.Ib;
            } else {
                i2 = yle.vd;
            }
            u0 = yle.u0(i2, this.Dc);
        }
        Drawable[] drawableArr = this.M2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            hd2 hd2Var = new hd2(this, i);
            md2[] md2VarArr = this.N2;
            md2VarArr[i] = hd2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.W5.c4()) {
                i4 = yle.Ib;
            } else {
                i4 = yle.vd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{yle.u0(i4, this.Dc) & 436207615}), null, md2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            yle.G1(drawable, u0 & 436207615, true);
        }
        drawableArr[i].setVisible(true, false);
    }

    public final boolean C1(Canvas canvas, StaticLayout staticLayout) {
        boolean z;
        ii6 ii6Var;
        int i;
        float f;
        dc7 dc7Var = this.W5;
        if (dc7Var != null && this.k9 != dc7Var) {
            try {
                if (dc7Var.l2() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = null;
                if (z) {
                    ii6Var = (ii6) mk7.w1(this.g6).o4.N.get(x3f.I(dc7Var));
                } else {
                    ii6Var = null;
                }
                if (this.e9 == null) {
                    if (ii6Var != null && ii6Var.h != null && ii6Var.c != null) {
                        TextPaint textPaint = this.f9;
                        if (textPaint == null) {
                            textPaint = new TextPaint(1);
                            this.f9 = textPaint;
                        }
                        textPaint.set(yle.i2);
                        this.e9 = new ymb(this, this.f9);
                        if (dc7Var.c4()) {
                            i = yle.Sc;
                        } else {
                            i = yle.Rc;
                        }
                        int u0 = yle.u0(i, this.Dc);
                        this.e9.e.g(yle.q1(0.05f, u0), yle.q1(0.15f, u0), yle.q1(0.1f, u0), yle.q1(0.3f, u0));
                        ymb ymbVar = this.e9;
                        ymbVar.g.setPathEffect(new CornerPathEffect(nm.M(5.0f)));
                        ymbVar.J = null;
                        ymb ymbVar2 = this.e9;
                        if (dc7Var.R1 >= 4) {
                            f = -1.0f;
                        } else {
                            f = 0.0f;
                        }
                        ymbVar2.m = f;
                        ymbVar2.n = 1.0f;
                        ymbVar2.p = true;
                        ymbVar2.k(staticLayout.getWidth());
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = ii6Var.h;
                        this.h9 = tL_textWithEntities2;
                        this.i9 = g4(tL_textWithEntities2, dc7Var);
                        this.j9 = false;
                        if (ii6Var.d <= 0 && ii6Var.e >= 0) {
                            S3("", 0, ii6Var, false);
                            this.g9 = null;
                        } else {
                            S3(g4(ii6Var.c, dc7Var), ii6Var.d, ii6Var, false);
                            this.g9 = ii6Var;
                        }
                    }
                }
                this.f9.setColor(yle.i2.getColor());
                this.f9.linkColor = yle.i2.linkColor;
                this.e9.k(staticLayout.getWidth());
                if (ii6Var != null && ii6Var != this.g9 && ii6Var.h == this.h9) {
                    this.g9 = ii6Var;
                    S3(g4(ii6Var.c, dc7Var), ii6Var.d, ii6Var, true);
                } else if (!z && !this.j9) {
                    TLRPC.Message message = dc7Var.k;
                    if (message != null) {
                        tL_textWithEntities = message.translatedText;
                    }
                    if (dc7Var.M2 && tL_textWithEntities != null) {
                        this.j9 = true;
                        ymb ymbVar3 = this.e9;
                        CharSequence g4 = g4(tL_textWithEntities, dc7Var);
                        ymbVar3.getClass();
                        ymbVar3.j(g4, g4.length(), null, 0, true);
                    } else {
                        J1();
                        return false;
                    }
                }
                this.e9.b(0.0f, 0.0f, staticLayout.getHeight(), staticLayout.getWidth(), canvas);
                if (this.j9 && this.e9.f()) {
                    J1();
                }
                return true;
            } catch (Exception e) {
                ug4.g(e, true);
                this.k9 = dc7Var;
                J1();
            }
        }
        return false;
    }

    public final void C2() {
        if (this.N != null && getParent() != null) {
            ((ViewGroup) getParent()).invalidate();
        }
        invalidate();
    }

    public final void C3(boolean z, boolean z2) {
        this.J6 = z;
        this.C6 = z2;
        t4();
        if (this.I4) {
            this.K4.o = M2();
        } else {
            this.J4.p = M2();
        }
        invalidate();
    }

    public final ew9 C4() {
        if (this.W5 != null && e3()) {
            return (ew9) this.W5.z2.g.get(0);
        }
        return null;
    }

    public final boolean D(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.D(android.view.MotionEvent):boolean");
    }

    public final void D0(int i, int i2, boolean z) {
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
        if (this.Vb.i && !z6) {
            return;
        }
        this.fc = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.hc = ofFloat;
        if (z6) {
            ofFloat.setDuration(220L);
        } else {
            ofFloat.setDuration(150L);
        }
        this.hc.setInterpolator(i63.f);
        this.ec = i;
        this.dc = i2;
        this.hc.addUpdateListener(new e40(this, z, (byte) 2));
        this.hc.addListener(new y7(this, z, (byte) 17));
        this.gc = true;
        this.hc.start();
    }

    public void D1(float r18, android.graphics.Canvas r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.D1(float, android.graphics.Canvas, boolean):void");
    }

    public final boolean D2() {
        xb7 xb7Var;
        if (E2() && (xb7Var = this.N) != null && this.O != null && !xb7Var.b && !xb7Var.i) {
            return true;
        }
        return false;
    }

    public final void D3(boolean z, boolean z2, boolean z3) {
        dc7 dc7Var;
        if (z || !z3 || (dc7Var = this.W5) == null || !dc7Var.a0) {
            CheckBoxBase checkBoxBase = this.p1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.o1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            wa7 wa7Var = this.Fb;
            float f = 0.0f;
            if (wa7Var.e == z2) {
                if (wa7Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    wa7Var.d = f;
                    wa7Var.f = false;
                    return;
                }
                return;
            }
            wa7Var.e = z2;
            wa7Var.f = z3;
            if (z3) {
                wa7Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                wa7Var.d = f;
            }
            wa7Var.a();
            pd2 pd2Var = wa7Var.m;
            if (pd2Var != null) {
                pd2Var.invalidate();
                if (pd2Var.getParent() != null) {
                    ((ViewGroup) pd2Var.getParent()).invalidate();
                }
            }
        }
    }

    public final boolean D4() {
        if (this.W5 != null && e3() && !E2()) {
            if ((TextUtils.isEmpty(this.W5.z) || this.z1) && this.R.p) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean E(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.E(android.view.MotionEvent):boolean");
    }

    public final void E0() {
        dc7 dc7Var;
        id2 id2Var;
        d5d d5dVar;
        k2d k2dVar;
        TLRPC.MessageMedia messageMedia;
        if (this.W5.E2() && !this.W5.C5()) {
            dc7 dc7Var2 = this.W5;
            if (!dc7Var2.O0) {
                if (this.Eb != null && dc7Var2.C4()) {
                    this.Eb.c1(this);
                    return;
                } else {
                    f4(this.k1, this.l1);
                    return;
                }
            }
        }
        dc7 dc7Var3 = this.W5;
        int i = dc7Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = dc7Var3.k;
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
                            this.Eb.Y1(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !dc7Var3.Y2()) {
            dc7 dc7Var4 = this.W5;
            int i3 = dc7Var4.D;
            if (i3 == 12) {
                long j = dc7.s1(dc7Var4.k).user_id;
                if (j != 0) {
                    k2dVar = mk7.w1(this.g6).b2(Long.valueOf(j));
                } else {
                    k2dVar = null;
                }
                this.Eb.W1(this, k2dVar, this.k1, this.l1);
            } else if (i3 == 5) {
                if (this.U3 != -1) {
                    F0(false);
                } else if (MediaController.x().H(this.W5) && !MediaController.x().G()) {
                    MediaController.x().P(this.W5, true);
                } else {
                    this.Eb.h2(this, this.W5);
                }
            } else if (i3 == 8) {
                int i4 = this.U3;
                if (i4 != -1 && (i4 != 1 || !this.F1 || !this.N5)) {
                    if (i4 == 2 || i4 == 0) {
                        F0(false);
                        return;
                    }
                    return;
                }
                this.Eb.r0(this, this.k1, this.l1, false);
            } else if (this.P1 != 4 && !dc7Var4.P2(true)) {
                dc7 dc7Var5 = this.W5;
                int i5 = dc7Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.P1;
                    if (b == 1) {
                        if (this.U3 == -1) {
                            this.Eb.r0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (dc7Var5.a1 != null) {
                        id2 id2Var2 = this.Eb;
                        if (id2Var2 != null) {
                            id2Var2.r0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.U3 == -1 && (d5dVar = dc7.s1(dc7Var5.k).webpage) != null) {
                            String str = d5dVar.embed_url;
                            if (str != null && str.length() != 0) {
                                this.Eb.B1(this.W5, d5dVar.embed_url, d5dVar.site_name, d5dVar.description, d5dVar.url, d5dVar.embed_width, d5dVar.embed_height);
                                return;
                            } else {
                                f21.u(getContext(), d5dVar.url);
                                return;
                            }
                        }
                        return;
                    } else if (this.X1) {
                        if (this.U3 == -1) {
                            this.Eb.r0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (Build.VERSION.SDK_INT >= 26 && (id2Var = this.Eb) != null) {
                        if (i5 == 16) {
                            id2Var.z(this, 0.0f, 0.0f);
                            return;
                        } else {
                            id2Var.b2(this, this.Y3, this.Z3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.Eb.r0(this, this.k1, this.l1, false);
            } else if (this.U3 != -1 && (!this.C1 || (!this.N5 && (((dc7Var = this.W5) == null || !dc7Var.P2(true)) && (!apa.v0 || !this.F1))))) {
                if (this.C1) {
                    F0(true);
                    return;
                }
                int i6 = this.U3;
                if (i6 == 0 || i6 == 3) {
                    F0(false);
                }
            } else {
                this.Eb.r0(this, this.k1, this.l1, false);
            }
        } else {
            int i7 = this.U3;
            if (i7 == -1) {
                this.Eb.r0(this, this.k1, this.l1, false);
            } else if (i7 == 0) {
                F0(false);
            }
        }
    }

    public final void E1(Canvas canvas, float f, boolean z, float f2, StaticLayout staticLayout, float f3, boolean z2) {
        int i;
        float f4;
        wd2 wd2Var;
        dd2 dd2Var;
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
        pd2 pd2Var;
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
        wd2 wd2Var2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i6;
        Paint j2;
        float f11;
        float f12;
        int M3;
        boolean z16;
        float photoBottom;
        bf9 bf9Var;
        int i7;
        float f13;
        int i8;
        boolean z17;
        float f14;
        wd2 wd2Var3;
        float f15;
        float f16;
        boolean z18;
        int i9;
        boolean z19;
        boolean z20;
        boolean z21;
        dc7 dc7Var;
        dc7 dc7Var2;
        TextPaint textPaint;
        int i10;
        int i11;
        pd2 pd2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!pd2Var2.na || pd2Var2.P) && pd2Var2.c4()) || staticLayout == null) {
            return;
        }
        dc7 dc7Var3 = pd2Var2.W5;
        if ((!dc7Var3.Z || pd2Var2.O == null) && (i = dc7Var3.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = yle.N2;
                if (pd2Var2.E2()) {
                    i10 = pd2Var2.W5.c4() ? yle.dc : yle.Yd;
                } else {
                    i10 = yle.Tc;
                }
                int u0 = yle.u0(i10, pd2Var2.Dc);
                boolean M22 = pd2Var2.M2();
                dc7 dc7Var4 = pd2Var2.W5;
                if (M22) {
                    i11 = dc7Var4.c4() ? yle.Yb : yle.Zd;
                } else {
                    i11 = dc7Var4.c4() ? yle.dc : yle.Yd;
                }
                textPaint2.setColor(so2.f(pd2Var2.getVideoTranscriptionProgress(), u0, yle.u0(i11, pd2Var2.Dc)));
            } else {
                boolean c42 = pd2Var2.c4();
                dc7 dc7Var5 = pd2Var2.W5;
                if (c42) {
                    if (dc7Var5.f6()) {
                        yle.N2.setColor(yle.u0(pd2Var2.F2() ? yle.za : yle.Tc, pd2Var2.Dc));
                    } else {
                        yle.N2.setColor(yle.u0(yle.Vd, pd2Var2.Dc));
                    }
                } else if (dc7Var5.c4()) {
                    yle.N2.setColor(yle.u0(z2 ? yle.Yb : yle.dc, pd2Var2.Dc));
                } else {
                    yle.N2.setColor(yle.u0(z2 ? yle.Zd : yle.Yd, pd2Var2.Dc));
                }
            }
            if (pd2Var2.J2() || pd2Var2.I2()) {
                yle.N2.setColor(yle.u0(z2 ? yle.Zd : yle.Yd, pd2Var2.Dc));
            }
            float f17 = pd2Var2.getTransitionParams().M1 ? pd2Var2.getTransitionParams().N1 * f : f;
            if (f17 != 1.0f) {
                yle.N2.setAlpha((int) (textPaint.getAlpha() * f17));
            }
            canvas2.save();
            if (pd2Var2.M && !pd2Var2.c4() && !pd2Var2.J2() && !pd2Var2.I2()) {
                canvas2.translate(0.0f, nm.M(2.0f));
            }
            float f18 = pd2Var2.m7;
            wd2 wd2Var4 = pd2Var2.Vb;
            if (wd2Var4.x0) {
                f18 += wd2Var4.j0;
            }
            xb7 xb7Var = pd2Var2.N;
            if (xb7Var == null || !xb7Var.m.j) {
                f4 = f2;
            } else {
                f18 -= pd2Var2.getTranslationY();
                f4 = f2 + pd2Var2.N.m.g;
            }
            float f19 = f18;
            float f20 = f4;
            if (pd2Var2.M && pd2Var2.c4()) {
                f19 += nm.M(1.0f);
            }
            float f21 = f19;
            if (wd2Var4.x0) {
                float f22 = pd2Var2.ze;
                f4 += f22;
                f20 += f22;
            }
            float f23 = f4;
            boolean e6 = pd2Var2.W5.e6();
            bf9 bf9Var2 = pd2Var2.R;
            if (e6) {
                bf9Var2.getClass();
            }
            if (wd2Var4.U0) {
                f20 = y69.d(1.0f, wd2Var4.N1, wd2Var4.Z0, f20);
            }
            float f24 = f20;
            boolean c43 = pd2Var2.c4();
            RectF rectF = pd2Var2.i4;
            dd2 dd2Var2 = pd2Var2.X0;
            if (c43) {
                if (pd2Var2.F7) {
                    i6 = pd2Var2.E2() ? pd2Var2.getCommentButtonHeight() : nm.M(41.3f);
                } else {
                    i6 = 0;
                }
                int i12 = -i6;
                if (pd2Var2.W5.f6()) {
                    pd2Var2.T3();
                    j2 = pd2Var2.g2(1.0f, 1);
                } else {
                    j2 = pd2Var2.j2("paintChatTimeBackground");
                }
                int alpha = j2.getAlpha();
                float f25 = f17;
                yle.N2.setAlpha((int) (pd2Var2.q4 * 255.0f * f25));
                dc7 dc7Var6 = pd2Var2.W5;
                if (dc7Var6 == null || dc7Var6.D != 4) {
                    f11 = f23;
                    f12 = f25;
                } else {
                    float f26 = dd2Var2.F() ? 1.0f : dd2Var2.l1;
                    if (!dd2Var2.D()) {
                        f26 = 0.0f;
                    }
                    f11 = f23;
                    f12 = nm.V1(0.35f, 1.0f, f26);
                }
                dc7 dc7Var7 = pd2Var2.W5;
                if (dc7Var7 != null && dc7Var7.B0) {
                    an anVar = pd2Var2.p0;
                    f12 *= anVar == null ? 0.0f : anVar.e();
                }
                j2.setAlpha((int) mob.C(alpha, pd2Var2.q4, f12, 0.6f));
                if (pd2Var2.D4()) {
                    int M4 = nm.M(8.0f);
                    int i13 = apa.U0;
                    if (i13 > 2) {
                        i13 -= 2;
                    }
                    M3 = Math.min(M4, nm.M(i13));
                    z16 = apa.U0 >= 10;
                    c = 2;
                } else {
                    byte b = pd2Var2.P1;
                    if (b != 7 && b != 6 && pd2Var2.W5.D != 19) {
                        int[] iArr = dd2Var2.a1;
                        c = 2;
                        M3 = Math.min(nm.M(8.0f), Math.max(iArr[2], iArr[3]));
                        z16 = apa.U0 >= 10;
                    } else {
                        c = 2;
                        int M5 = nm.M(4.0f);
                        dc7 dc7Var8 = pd2Var2.W5;
                        M3 = M5 + ((dc7Var8 == null || !dc7Var8.Y2()) ? 0 : nm.M(8.0f));
                        z16 = false;
                    }
                }
                dc7 dc7Var9 = pd2Var2.W5;
                float M6 = f11 + ((dc7Var9 == null || !dc7Var9.Y2()) ? 0 : nm.M(-6.0f));
                if (pd2Var2.m0 != 0) {
                    M6 -= nm.M(18.0f);
                }
                float M7 = M6 - nm.M(z16 ? 6.0f : 4.0f);
                dc7 dc7Var10 = pd2Var2.W5;
                float M8 = (dc7Var10 == null || !dc7Var10.Y2()) ? 0.0f : nm.M(2.0f);
                int i14 = M3;
                if (pd2Var2.P1 != 7 || ((dc7Var2 = pd2Var2.W5) != null && dc7Var2.t4())) {
                    photoBottom = pd2Var2.getPhotoBottom() + pd2Var2.z0;
                } else {
                    photoBottom = f21 - ((1.0f - pd2Var2.getVideoTranscriptionProgress()) * (bf9Var2.i(wd2Var4.N1) + nm.M(pd2Var2.M ? 4.0f : 5.0f)));
                }
                float f27 = photoBottom;
                float M9 = f27 - nm.M(23.0f);
                float max = Math.max(nm.M(17.0f), yle.N2.getTextSize() + nm.M(5.0f));
                if (pd2Var2.P1 != 7 || pd2Var2.E2() || pd2Var2.getVideoTranscriptionProgress() != 0.0f || (((dc7Var = pd2Var2.W5) != null && dc7Var.t4()) || !bf9Var2.p)) {
                    bf9Var = bf9Var2;
                    i7 = i14;
                } else {
                    max = nm.M(18.0f);
                    bf9Var = bf9Var2;
                    canvas2.translate(Math.min(dd2Var2.q() + nm.M(55.0f), (pd2Var2.l7 - nm.M(18.0f)) - ((M8 * 2.0f) + (f3 + nm.M((z16 ? 12 : 8) + (pd2Var2.W5.c4() ? 20 : 0))))) - M7, dd2Var2.w() - (M9 + max));
                    i7 = (int) (max / 2.0f);
                }
                float f28 = M7 - M8;
                float f29 = M8 + M7 + f3;
                int i15 = z16 ? 12 : 8;
                if (pd2Var2.W5.c4()) {
                    f13 = max;
                    i8 = (pd2Var2.W5.D == 19 ? 4 : 0) + 20;
                } else {
                    f13 = max;
                    i8 = 0;
                }
                rectF.set(f28, M9, f29 + nm.M(i15 + i8), M9 + f13);
                xj5 xj5Var = pd2Var2.d6;
                if (xj5Var != null) {
                    xj5Var.c(canvas2, rectF, i7);
                } else if (!dc7.o4(pd2Var2.W5.k)) {
                    if (pd2Var2.W5.E2() && pd2Var2.W5.D != 5) {
                        pd2Var2.H4.rewind();
                        float f30 = i7;
                        pd2Var2.H4.addRoundRect(rectF, f30, f30, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(pd2Var2.H4);
                        ImageReceiver imageReceiver = pd2Var2.W5.C5() ? dd2Var2 : pd2Var2.Y0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.g(canvas2);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint j22 = pd2Var2.j2("paintChatTimeBackground");
                        int alpha3 = j22.getAlpha();
                        j22.setAlpha((int) (alpha3 * pd2Var2.r4 * 0.4f));
                        canvas2.drawRoundRect(rectF, f30, f30, j22);
                        j22.setAlpha(alpha3);
                    } else {
                        pd2Var2.T3();
                        float f31 = i7;
                        canvas2.drawRoundRect(rectF, f31, f31, j2);
                    }
                }
                j2.setAlpha(alpha);
                float f32 = -staticLayout.getLineLeft(0);
                dc7 dc7Var11 = pd2Var2.W5;
                float M10 = f32 + ((dc7Var11 == null || !dc7Var11.Y2()) ? 0 : nm.M(-6.0f));
                if (pd2Var2.W5.e6()) {
                    bf9Var.getClass();
                }
                if ((!qe2.T(pd2Var2.Wa) || pd2Var2.Wa.megagroup) && (pd2Var2.W5.k.flags & 1024) == 0 && pd2Var2.Sa == null && !pd2Var2.w6) {
                    i4 = i12;
                    wd2Var = wd2Var4;
                    str = "paintChatTimeBackground";
                    f21 = f21;
                    dd2Var = dd2Var2;
                    z17 = false;
                    c2 = 6;
                    f14 = M10;
                    f17 = f25;
                    c3 = 4;
                } else {
                    float lineWidth = (pd2Var2.ia - staticLayout.getLineWidth(0)) + M10;
                    bf9Var.getClass();
                    int b2 = wd2Var4.b();
                    int i16 = wd2Var4.d2;
                    if (i16 >= 0 && i16 != b2 && !pd2Var2.gc) {
                        pd2Var2.D0(i16, b2, z);
                    }
                    boolean z22 = pd2Var2.gc;
                    if (z22) {
                        b2 = pd2Var2.dc;
                    }
                    boolean z23 = (b2 & 4) != 0;
                    boolean z24 = (b2 & 8) != 0;
                    if (z22) {
                        int i17 = pd2Var2.ec;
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
                        wd2Var3 = wd2Var4;
                        f15 = lineWidth;
                        str = "paintChatTimeBackground";
                        dd2Var = dd2Var2;
                        c2 = 6;
                        i4 = i12;
                        boolean z25 = z20;
                        z17 = z21;
                        float f34 = M6;
                        c3 = 4;
                        pd2Var2.U0(canvas2, z19, z25, f21, f25, f33, f34, 1.0f - pd2Var2.fc, z2);
                        boolean z26 = z19;
                        boolean z27 = z23;
                        boolean z28 = z24;
                        pd2Var2.U0(canvas, z27, z28, f21, f25, f33, f34, pd2Var2.fc, z2);
                        f21 = f21;
                        f16 = f34;
                        z18 = z27;
                        f17 = f25;
                        if (!pd2Var2.W5.c4()) {
                            if (!z26 && !z25) {
                                pd2Var2.H1(canvas, f17, f33, f16, 1.0f - pd2Var2.fc, z2);
                            }
                            if (!z18 && !z28) {
                                pd2Var2.H1(canvas, f17, f33, f16, pd2Var2.fc, z2);
                            }
                        }
                    } else {
                        wd2Var3 = wd2Var4;
                        float f35 = M6;
                        f15 = lineWidth;
                        boolean z29 = z23;
                        str = "paintChatTimeBackground";
                        boolean z30 = z24;
                        dd2Var = dd2Var2;
                        c2 = 6;
                        c3 = 4;
                        i4 = i12;
                        z17 = false;
                        if (!pd2Var2.W5.c4() && !z29 && !z30) {
                            pd2Var2.H1(canvas, f25, i4, f35, 1.0f, z2);
                        }
                        pd2Var2 = this;
                        pd2Var2.U0(canvas, z29, z30, f21, f25, i4, f35, 1.0f, z2);
                        f21 = f21;
                        f16 = f35;
                        z18 = z29;
                        f17 = f25;
                    }
                    if (pd2Var2.W5.c4()) {
                        canvas2 = canvas;
                        pd2Var2.H1(canvas2, f17, i4, f16, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    wd2Var = wd2Var3;
                    wd2Var.d2 = wd2Var3.b();
                    if (z18 && z && pd2Var2.getParent() != null) {
                        ((View) pd2Var2.getParent()).invalidate();
                    }
                    f14 = f15;
                }
                canvas2.save();
                float f36 = f24 + f14;
                pd2Var2.fa = f36;
                float M11 = (f27 - nm.M(7.3f)) - staticLayout.getHeight();
                pd2Var2.ga = M11;
                canvas2.translate(f36, M11);
                r3(canvas);
                staticLayout.draw(canvas2);
                canvas2.restore();
                yle.N2.setAlpha(255);
                c6 = z17;
                z3 = z16;
            } else {
                wd2Var = wd2Var4;
                dd2Var = dd2Var2;
                str = "paintChatTimeBackground";
                c = 2;
                c2 = 6;
                c3 = 4;
                if (pd2Var2.W5.E4()) {
                    i3 = -nm.M(48.0f);
                    if (pd2Var2.k7) {
                        i3 -= nm.M(4.0f);
                    }
                } else {
                    if (pd2Var2.F7) {
                        i2 = pd2Var2.E2() ? pd2Var2.getCommentButtonHeight() : nm.M(43.0f);
                    } else {
                        i2 = 0;
                    }
                    i3 = -i2;
                }
                i4 = i3;
                if (pd2Var2.J2()) {
                    M = pd2Var2.getCompactNameTimeY();
                } else if (pd2Var2.I2()) {
                    M = pd2Var2.getCompactAfterTextTimeY();
                } else {
                    M = ((f21 - nm.M((pd2Var2.I || pd2Var2.H) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i4;
                }
                float f37 = -staticLayout.getLineLeft(0);
                if (pd2Var2.W5.e6()) {
                    bf9Var2.getClass();
                }
                if ((!qe2.T(pd2Var2.Wa) || pd2Var2.Wa.megagroup) && (pd2Var2.W5.k.flags & 1024) == 0 && pd2Var2.Sa == null && !wd2Var.G && !pd2Var2.w6 && !wd2Var.C) {
                    c4 = 0;
                    f5 = M;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f37;
                    bf9Var2.getClass();
                    int b3 = wd2Var.b();
                    int i18 = wd2Var.d2;
                    if (i18 >= 0 && i18 != b3 && !pd2Var2.gc) {
                        pd2Var2.D0(i18, b3, z);
                    }
                    boolean z31 = pd2Var2.gc;
                    if (z31) {
                        b3 = pd2Var2.dc;
                    }
                    boolean z32 = (b3 & 4) != 0;
                    boolean z33 = (b3 & 8) != 0;
                    if (z31) {
                        int i19 = pd2Var2.ec;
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
                        pd2Var2.U0(canvas2, z35, z5, f21, f39, f38, f23, 1.0f - pd2Var2.fc, z2);
                        boolean z36 = z5;
                        boolean z37 = z32;
                        boolean z38 = z33;
                        pd2Var2.U0(canvas, z37, z38, f21, f39, f38, f23, pd2Var2.fc, z2);
                        f21 = f21;
                        f6 = f23;
                        z4 = z37;
                        f17 = f39;
                        if (!pd2Var2.W5.c4()) {
                            if (!z35 && !z36) {
                                pd2Var2.H1(canvas, f17, f38, f6, 1.0f - pd2Var2.fc, z2);
                            }
                            if (!z4 && !z38) {
                                pd2Var2.H1(canvas, f17, f38, f6, pd2Var2.fc, z2);
                            }
                        }
                    } else {
                        c5 = 0;
                        boolean z39 = z32;
                        boolean z40 = z33;
                        f5 = M;
                        if (!pd2Var2.W5.c4() && !z39 && !z40) {
                            pd2Var2.H1(canvas, f17, i4, f23, 1.0f, z2);
                        }
                        pd2Var2 = this;
                        float f40 = f17;
                        pd2Var2.U0(canvas, z39, z40, f21, f40, i4, f23, 1.0f, z2);
                        f21 = f21;
                        f6 = f23;
                        z4 = z39;
                        f17 = f40;
                    }
                    if (pd2Var2.W5.c4()) {
                        canvas2 = canvas;
                        pd2Var2.H1(canvas2, f17, i4, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    wd2Var.d2 = wd2Var.b();
                    if (z4 && z && pd2Var2.getParent() != null) {
                        ((View) pd2Var2.getParent()).invalidate();
                    }
                    f37 = lineWidth2;
                    c4 = c5;
                }
                canvas2.save();
                if (wd2Var.U0 && wd2Var.N1 != 1.0f) {
                    if (wd2Var.V0 != null) {
                        canvas2.translate(f24 + f37, f5);
                        int alpha4 = yle.N2.getAlpha();
                        yle.N2.setAlpha((int) (alpha4 * wd2Var.N1));
                        wd2Var.V0.draw(canvas2);
                        yle.N2.setAlpha(alpha4);
                        wd2Var.W0.draw(canvas2);
                    } else {
                        int alpha5 = yle.N2.getAlpha();
                        canvas2.save();
                        canvas2.translate(wd2Var.j1 + f37, f5);
                        float f41 = alpha5;
                        yle.N2.setAlpha((int) ((1.0f - wd2Var.N1) * f41));
                        wd2Var.W0.draw(canvas2);
                        canvas2.restore();
                        canvas2.translate(f24 + f37, f5);
                        yle.N2.setAlpha((int) (f41 * wd2Var.N1));
                        staticLayout.draw(canvas2);
                        yle.N2.setAlpha(alpha5);
                    }
                } else {
                    float f42 = f24 + f37;
                    pd2Var2.fa = f42;
                    pd2Var2.ga = f5;
                    canvas2.translate(f42, f5);
                    r3(canvas);
                    staticLayout.draw(canvas2);
                }
                canvas2.restore();
                z3 = c4 == 1 ? 1 : 0;
                c6 = c4;
            }
            int i20 = i4;
            if (pd2Var2.W5.c4()) {
                int b4 = wd2Var.b();
                int i21 = wd2Var.d2;
                if (i21 >= 0 && i21 != b4 && !pd2Var2.gc) {
                    pd2Var2.D0(i21, b4, z);
                }
                if (pd2Var2.gc) {
                    b4 = pd2Var2.dc;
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
                if (pd2Var2.Gd != 0.0f) {
                    canvas2.save();
                    f10 = 0.0f;
                    canvas2.translate(0.0f, pd2Var2.Gd);
                    r15 = true;
                } else {
                    f10 = 0.0f;
                    r15 = c6;
                }
                if (pd2Var2.gc) {
                    int i22 = pd2Var2.ec;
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
                        wd2Var2 = wd2Var;
                        f8 = f10;
                        z6 = z12;
                        c7 = 7;
                        c8 = 1;
                        pd2Var2.B1(canvas2, z10, z7, z6, z14, f9, z3, i20, f21, pd2Var2.fc, true, z2);
                    } else {
                        f8 = f10;
                        wd2Var2 = wd2Var;
                        c7 = 7;
                        c8 = 1;
                        float f43 = i20;
                        pd2Var2.B1(canvas, z11, z43, z13, z15, f9, z3, f43, f21, 1.0f - pd2Var2.fc, false, z2);
                        z6 = z12;
                        pd2Var2.B1(canvas, z10, z7, z6, z14, f9, z3, f43, f21, pd2Var2.fc, false, z2);
                    }
                    pd2Var = this;
                    canvas2 = canvas;
                } else {
                    f8 = f10;
                    wd2Var2 = wd2Var;
                    c7 = 7;
                    c8 = 1;
                    canvas2 = canvas;
                    B1(canvas2, z8, z7, z6, z9, f9, z3, i20, f21, 1.0f, false, z2);
                    pd2Var = this;
                }
                if (r15 != false) {
                    canvas2.restore();
                }
                wd2Var2.d2 = wd2Var2.b();
                if (z && z6 && pd2Var.getParent() != null) {
                    ((View) pd2Var.getParent()).invalidate();
                }
            } else {
                pd2Var = pd2Var2;
                f8 = 0.0f;
                c7 = 7;
                c8 = 1;
            }
            canvas2.restore();
            if (pd2Var.Ja != null) {
                if (pd2Var.Ha == f8 || pd2Var.Ia == f8) {
                    pd2Var.y();
                }
                pd2Var.Na.rewind();
                RectF rectF2 = nm.P;
                dd2 dd2Var3 = dd2Var;
                rectF2.set(dd2Var3.O0, dd2Var3.P0, dd2Var3.v(), dd2Var3.w());
                int[] iArr2 = dd2Var3.a1;
                float f44 = iArr2[c6];
                float[] fArr = pd2Var.Oa;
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
                Path path = pd2Var.Na;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF2, fArr, direction);
                canvas2.save();
                canvas2.clipPath(pd2Var.Na);
                pd2Var.Na.rewind();
                rectF2.set(pd2Var.Ha - nm.M(12.0f), pd2Var.Ia - nm.M(8.0f), pd2Var.Ha + yle.F3.getIntrinsicWidth() + nm.M(14.0f) + pd2Var.Ja.getWidth() + nm.M(12.0f), pd2Var.Ia + pd2Var.Ja.getHeight() + nm.M(8.0f));
                pd2Var.Na.addRoundRect(rectF2, nm.M(32.0f), nm.M(32.0f), direction);
                canvas2.clipPath(pd2Var.Na, Region.Op.DIFFERENCE);
                if (pd2Var.Ca == null) {
                    kza kzaVar = pd2Var.Ma;
                    if (kzaVar == null) {
                        kzaVar = new kza();
                        pd2Var.Ma = kzaVar;
                    }
                    kzaVar.h(so2.p(-1, 82));
                    pd2Var.Ma.setBounds((int) dd2Var3.O0, (int) dd2Var3.P0, (int) dd2Var3.v(), (int) dd2Var3.w());
                    pd2Var.Ma.draw(canvas2);
                }
                pd2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, pd2Var.getWidth(), pd2Var.getHeight(), (int) (pd2Var.Ga * 255.0f), 31);
                int alpha6 = yle.c2.getAlpha();
                yle.c2.setAlpha((int) (alpha6 * 0.7f));
                canvas.drawRoundRect(rectF2, nm.M(32.0f), nm.M(32.0f), yle.c2);
                yle.c2.setAlpha(alpha6);
                canvas.translate(pd2Var.Ha + nm.M(4.0f), pd2Var.Ia);
                Drawable drawable = yle.F3;
                char c10 = c6;
                drawable.setBounds(c10, c10, drawable.getIntrinsicWidth(), yle.F3.getIntrinsicHeight());
                yle.F3.draw(canvas);
                canvas.translate(yle.F3.getIntrinsicWidth() + nm.M(6.0f), f8);
                pd2Var.Ja.draw(canvas);
                canvas.restore();
                if (pd2Var.t2 != null && dd2Var3.U0 && pd2Var.D2 == 0) {
                    int i23 = apa.U0;
                    if (i23 > c) {
                        M2 = nm.M(i23 - c9);
                        z3 = apa.U0 >= 10 ? c8 : c10;
                    } else {
                        M2 = nm.M(i23);
                    }
                    int M12 = (int) (dd2Var3.O0 + nm.M(9.0f));
                    int M13 = (int) (dd2Var3.P0 + nm.M(6.0f));
                    float M14 = M12 - nm.M(4.0f);
                    float M15 = M13 - nm.M(1.5f);
                    int M16 = nm.M(4.0f) + pd2Var.c2 + M12;
                    if (z3) {
                        f8 = 2.0f;
                    }
                    rectF.set(M14, M15, nm.M(f8) + M16, nm.M(1.5f) + pd2Var.t2.getHeight() + M13);
                    canvas.drawRoundRect(rectF, M2, M2, pd2Var.j2(str));
                    canvas.save();
                    canvas.translate(M12 + (z3 ? c9 : c10), M13);
                    pd2Var.t2.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean E2() {
        dc7 dc7Var;
        if (F2() && (dc7Var = this.W5) != null && !dc7Var.c4()) {
            return true;
        }
        return false;
    }

    public final boolean E3(boolean z) {
        wj7 wj7Var;
        pd2 pd2Var;
        if (this.W5.h3()) {
            Drawable s = this.X0.s();
            if (s instanceof hc9) {
                final hc9 hc9Var = (hc9) s;
                String F0 = this.W5.F0();
                TLRPC.TL_messages_stickerSet p0 = zz6.e0(this.g6).p0(F0);
                if (p0 == null) {
                    zz6.e0(this.g6).f1(F0, true, true);
                    return false;
                }
                int G0 = this.W5.G0();
                if ("🎰".equals(this.W5.F0())) {
                    if (G0 >= 0 && G0 <= 64) {
                        ixa ixaVar = (ixa) hc9Var;
                        if (ixaVar.W0 == null && !ixaVar.X0) {
                            int i = G0 - 1;
                            int T = ixa.T(i & 3);
                            int T2 = ixa.T((i >> 2) & 3);
                            int T3 = ixa.T(i >> 4);
                            if (T == 4 && T2 == 4 && T3 == 4) {
                                T = 5;
                                T3 = 5;
                                T2 = 5;
                            }
                            ixaVar.d1 = T;
                            ixaVar.e1 = T2;
                            ixaVar.f1 = T3;
                            dc7 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            ixaVar.X0 = true;
                            pd2Var = this;
                            Utilities.e.b(new da5(ixaVar, p0, i2, messageObject, pd2Var, z, (byte) 4));
                        } else {
                            pd2Var = this;
                        }
                        if (pd2Var.W5.b4()) {
                            hc9Var.O(Integer.MAX_VALUE, pd2Var.cc);
                        }
                        pd2Var.W5.n1 = false;
                    } else {
                        pd2Var = this;
                    }
                    if (hc9Var.o0 == null && !hc9Var.a1 && p0.documents.size() > 0) {
                        ixa ixaVar2 = (ixa) hc9Var;
                        if (ixaVar2.o0 == null && !ixaVar2.a1) {
                            ixaVar2.a1 = true;
                            Utilities.e.b(new xe7(ixaVar2, p0, pd2Var.getMessageObject().K1, pd2Var.getMessageObject(), pd2Var, (byte) 28));
                            return true;
                        }
                    }
                } else {
                    if (hc9Var.o0 == null && !hc9Var.a1 && p0.documents.size() > 0) {
                        TLRPC.Document document = p0.documents.get(0);
                        pg4.I(this.g6);
                        File M = pg4.M(document, null, true, true);
                        if (hc9Var.o0 == null && !hc9Var.a1) {
                            final String z2 = nm.z2(M, 0);
                            if (TextUtils.isEmpty(z2)) {
                                bu3.q(this.g6).a(pg4.t(null, document), this.W5, this);
                                pg4.I(this.g6).a0(document, p0, 1, 1);
                            } else {
                                hc9Var.a1 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final hc9 hc9Var2 = hc9Var;
                                                String str = z2;
                                                if (hc9Var2.Y0) {
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            hc9 hc9Var3 = hc9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    hc9Var3.a1 = false;
                                                                    if (!hc9Var3.X0 && hc9Var3.Y0) {
                                                                        hc9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    hc9Var3.g();
                                                                    hc9Var3.E();
                                                                    hc9Var3.t();
                                                                    return;
                                                                default:
                                                                    hc9Var3.X0 = false;
                                                                    if (!hc9Var3.a1 && hc9Var3.Y0) {
                                                                        hc9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                hc9Var2.W0 = RLottieNative.b(str, null, null, null);
                                                if (hc9Var2.W0 != null) {
                                                    i3 = hc9Var2.W0.a[0];
                                                }
                                                if (hc9Var2.W0 != null) {
                                                    int i4 = hc9Var2.W0.a[1];
                                                }
                                                nm.h3(new yl7(hc9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final hc9 hc9Var3 = hc9Var;
                                                hc9Var3.o0 = RLottieNative.b(z2, hc9Var3.e, null, null);
                                                nm.h3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        hc9 hc9Var32 = hc9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                hc9Var32.a1 = false;
                                                                if (!hc9Var32.X0 && hc9Var32.Y0) {
                                                                    hc9Var32.y(true);
                                                                    return;
                                                                }
                                                                hc9Var32.g();
                                                                hc9Var32.E();
                                                                hc9Var32.t();
                                                                return;
                                                            default:
                                                                hc9Var32.X0 = false;
                                                                if (!hc9Var32.a1 && hc9Var32.Y0) {
                                                                    hc9Var32.y(true);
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
                        bu3.q(this.g6).v(this);
                    }
                    if (G0 >= 0 && G0 < p0.documents.size()) {
                        if (!z && this.W5.b4() && (wj7Var = (wj7) mk7.w1(this.g6).G3.get(F0)) != null && wj7Var.b == G0) {
                            hc9Var.O(wj7Var.a, this.cc);
                        }
                        TLRPC.Document document2 = p0.documents.get(Math.max(G0, 0));
                        pg4.I(this.g6);
                        File M2 = pg4.M(document2, null, true, true);
                        if (hc9Var.W0 == null && !hc9Var.X0) {
                            final String z22 = nm.z2(M2, 0);
                            if (TextUtils.isEmpty(z22)) {
                                bu3.q(this.g6).a(pg4.t(null, document2), this.W5, this);
                                pg4.I(this.g6).a0(document2, p0, 1, 1);
                                this.W5.n1 = false;
                            } else {
                                if (z && hc9Var.U == null && hc9Var.V == null && hc9Var.T == null) {
                                    hc9Var.N = (byte) 2;
                                    hc9Var.Z0 = true;
                                }
                                hc9Var.X0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final hc9 hc9Var2 = hc9Var;
                                                String str = z22;
                                                if (hc9Var2.Y0) {
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            hc9 hc9Var32 = hc9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    hc9Var32.a1 = false;
                                                                    if (!hc9Var32.X0 && hc9Var32.Y0) {
                                                                        hc9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    hc9Var32.g();
                                                                    hc9Var32.E();
                                                                    hc9Var32.t();
                                                                    return;
                                                                default:
                                                                    hc9Var32.X0 = false;
                                                                    if (!hc9Var32.a1 && hc9Var32.Y0) {
                                                                        hc9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                hc9Var2.W0 = RLottieNative.b(str, null, null, null);
                                                if (hc9Var2.W0 != null) {
                                                    i3 = hc9Var2.W0.a[0];
                                                }
                                                if (hc9Var2.W0 != null) {
                                                    int i4 = hc9Var2.W0.a[1];
                                                }
                                                nm.h3(new yl7(hc9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final hc9 hc9Var3 = hc9Var;
                                                hc9Var3.o0 = RLottieNative.b(z22, hc9Var3.e, null, null);
                                                nm.h3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        hc9 hc9Var32 = hc9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                hc9Var32.a1 = false;
                                                                if (!hc9Var32.X0 && hc9Var32.Y0) {
                                                                    hc9Var32.y(true);
                                                                    return;
                                                                }
                                                                hc9Var32.g();
                                                                hc9Var32.E();
                                                                hc9Var32.t();
                                                                return;
                                                            default:
                                                                hc9Var32.X0 = false;
                                                                if (!hc9Var32.a1 && hc9Var32.Y0) {
                                                                    hc9Var32.y(true);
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
                        bu3.q(this.g6).v(this);
                        this.W5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean F(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.F7) {
            int x = (int) motionEvent.getX();
            int V1 = (int) V1(motionEvent);
            ub7 ub7Var = this.O;
            if (ub7Var != null) {
                int i = ub7Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof pd2)) {
                            pd2 pd2Var = (pd2) childAt;
                            if (pd2Var.F7 && pd2Var.N == this.N) {
                                int i3 = pd2Var.O.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - pd2Var.getLeft(), (V1(motionEvent) + getTop()) - pd2Var.getTop(), 0);
                                    boolean F = pd2Var.F(obtain);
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
                if (this.G7.contains(x, V1)) {
                    if (this.W5.D4()) {
                        this.O2[1] = 2;
                        this.H7 = true;
                        Drawable drawable2 = drawableArr[1];
                        if (drawable2 != null) {
                            drawable2.setHotspot(x, V1);
                            drawableArr[1].setState(this.Q2);
                        }
                        C2();
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.H7) {
                    id2 id2Var = this.Eb;
                    if (id2Var != null) {
                        if (this.A6) {
                            id2Var.f1(this);
                        } else {
                            id2Var.H0(this);
                        }
                    }
                    playSoundEffect(0);
                    Drawable drawable3 = drawableArr[1];
                    if (drawable3 != null) {
                        drawable3.setState(StateSet.NOTHING);
                    }
                    this.H7 = false;
                    C2();
                    return false;
                }
            } else if (motionEvent.getAction() == 2 && this.H7 && (drawable = drawableArr[1]) != null) {
                drawable.setHotspot(x, V1);
            }
        }
        return false;
    }

    public final void F0(boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.F0(boolean):void");
    }

    public final void F1(float f, float f2, Canvas canvas, boolean z) {
        int i;
        float f3;
        dc7 dc7Var = this.W5;
        if (dc7Var == null) {
            return;
        }
        if (this.me == null) {
            this.me = new mie(fj6.M0(2131742920, null), 14.0f, nm.o());
            this.pe = new Paint(1);
            Paint paint = new Paint(1);
            this.qe = paint;
            paint.setColor(-16777216);
            this.qe.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            ic9 ic9Var = new ic9(2131624314, nm.M(26.0f), nm.M(26.0f));
            this.ne = ic9Var;
            ic9Var.I(0);
            this.ne.F(true);
            this.ne.N(this);
        }
        if (dc7Var.c4()) {
            i = yle.Dc;
        } else {
            i = yle.lk;
        }
        int u0 = yle.u0(i, this.Dc);
        if (this.oe != u0) {
            this.oe = u0;
            ic9 ic9Var2 = this.ne;
            ic9Var2.d0 = true;
            ic9Var2.M(u0, "Artboard Outlines");
            this.ne.j();
            this.ne.R(0L);
        }
        float M = nm.M(28.0f);
        float M2 = nm.M(22.0f);
        float M3 = nm.M(8.0f) + M2 + nm.M(3.0f) + this.me.c + nm.M(12.0f);
        float f4 = this.y3;
        ac7 ac7Var = this.s3;
        if (ac7Var != null) {
            f3 = ac7Var.c;
        } else {
            f3 = M3;
        }
        float max = (Math.max(M3, f3) / 2.0f) + f4;
        float f5 = M3 / 2.0f;
        float f6 = M / 2.0f;
        RectF rectF = this.ke;
        rectF.set(max - f5, f - f6, f5 + max, f + f6);
        float a = this.re.a(0.04f);
        canvas.save();
        canvas.scale(a, a, max, f);
        if (z) {
            this.qe.setAlpha((int) (255.0f * f2));
            canvas.drawRoundRect(rectF, f6, f6, this.qe);
            canvas.restore();
            return;
        }
        this.pe.setColor(yle.q1(0.156f * f2, u0));
        canvas.drawRoundRect(rectF, f6, f6, this.pe);
        int M4 = (int) ((rectF.left + nm.M(8.0f)) - nm.M(2.0f));
        int M5 = (int) (f - nm.M(13.0f));
        this.ne.setBounds(M4, M5, nm.M(26.0f) + M4, nm.M(26.0f) + M5);
        this.ne.setAlpha((int) (Color.alpha(u0) * f2));
        this.ne.draw(canvas);
        this.me.c(rectF.left + nm.M(8.0f) + M2 + nm.M(3.0f), f, f2, u0, canvas);
        canvas.restore();
    }

    public final boolean F2() {
        dc7 dc7Var = this.W5;
        if (dc7Var != null) {
            dc7Var.getClass();
            return apa.B0;
        }
        return yle.h1(this.Dc);
    }

    public final void F3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            mq7 mq7Var = this.yd;
            wd2 wd2Var = this.Vb;
            if (mq7Var != null && mq7Var.h) {
                this.Gd = 0.0f;
            } else {
                float f = i2 + i4 + wd2Var.j0;
                this.Gd = f - ((int) f);
            }
            drawable.setBounds((int) (i + wd2Var.h0), (int) (i2 + wd2Var.k0), (int) (i + i3 + wd2Var.i0), (int) (i2 + i4 + wd2Var.j0));
            if (drawable == this.T6) {
                this.Q8.set(drawable.getBounds());
            }
        }
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            invalidate();
            B2();
        }
    }

    public final void G0() {
        int i;
        int i2;
        int i3 = this.d4;
        int i4 = this.g6;
        RadialProgress2 radialProgress2 = this.T0;
        if (i3 == 0) {
            this.d4 = 1;
            radialProgress2.n(false, 0.0f);
            dc7 dc7Var = this.W5;
            if (dc7Var != null && !dc7Var.Y2()) {
                this.W5.P = true;
            }
            byte b = this.P1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    B0(this.Q1);
                    pg4 I = pg4.I(i4);
                    TLRPC.Document document = this.Q1;
                    dc7 dc7Var2 = this.W5;
                    if (dc7.h6(dc7Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    I.a0(document, dc7Var2, 2, i2);
                    this.W5.l1 = false;
                }
            } else {
                pg4 I2 = pg4.I(i4);
                TLRPC.Document document2 = this.Q1;
                dc7 dc7Var3 = this.W5;
                if (dc7.h6(dc7Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                I2.a0(document2, dc7Var3, 2, i);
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
            pg4.I(i4).g(this.Q1);
            radialProgress2.j(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void G1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.G1(android.graphics.Canvas, int):void");
    }

    public final boolean G2() {
        dc7 dc7Var;
        int i;
        if (E2() && !this.H && (i = (dc7Var = this.W5).D) != 16 && i != 27 && !dc7Var.u3() && !this.W5.E4()) {
            dc7 dc7Var2 = this.W5;
            if (dc7Var2.G != null || dc7Var2.d1() != 0 || this.W5.k.post) {
                ub7 ub7Var = this.O;
                if (ub7Var == null || (ub7Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void G3() {
        this.E6 = true;
        this.F6 = 1000;
        this.H6 = System.currentTimeMillis();
        invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void H(boolean z) {
        boolean z2;
        byte b = this.P1;
        if (b != 3 && b != 5) {
            z2 = false;
        } else {
            z2 = true;
        }
        m4(true, z2, false);
    }

    public final void H0() {
        dc7 dc7Var = this.W5;
        if (dc7Var != null) {
            dc7Var.L0 = !dc7Var.L0;
            id2 id2Var = this.Eb;
            if (id2Var != null) {
                id2Var.s1(this, true);
            }
        }
    }

    public final void H1(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        boolean z2;
        float f5;
        float f6;
        double d;
        boolean z3;
        boolean z4;
        boolean z5;
        Drawable i2;
        float f7;
        float f8;
        float f9;
        boolean z6;
        boolean z7;
        String str;
        Drawable i22;
        float q;
        float f10;
        String str2;
        Drawable i23;
        if (f4 != 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f11 = (f4 * 0.5f) + 0.5f;
        float f12 = f * f4;
        this.R.getClass();
        int alpha = yle.N2.getAlpha();
        float k2 = k2(f2);
        StaticLayout staticLayout = this.Sa;
        wd2 wd2Var = this.Vb;
        float f13 = 0.0f;
        if (staticLayout == null && !wd2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = wd2Var.k1;
            if (z8) {
                f5 = this.ka;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = wd2Var.G;
            d = 1.0d;
            if (z9 && wd2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && wd2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && wd2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.lc || !wd2Var.o1) && z8 && !z3) {
                float f15 = wd2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = wd2Var.N1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            xb7 xb7Var = this.N;
            if (xb7Var != null) {
                wb7 wb7Var = xb7Var.m;
                if (wb7Var.j) {
                    f14 += wb7Var.g;
                }
            }
            if (wd2Var.x0) {
                f14 += this.ze;
            }
            boolean c4 = c4();
            dc7 dc7Var = this.W5;
            if (c4) {
                if (dc7Var.f6()) {
                    i2 = i2("drawableMsgStickerReplies");
                } else {
                    i2 = yle.V3;
                }
            } else if (!dc7Var.c4()) {
                if (z) {
                    i2 = yle.L3;
                } else {
                    i2 = yle.K3;
                }
            } else {
                i2 = i2("drawableMsgOutReplies");
            }
            float q2 = hh0.q(i2, f14, k2, yle.N2.getTextSize());
            if (z3) {
                f7 = wd2Var.N1 * f12;
            } else if (z4) {
                f7 = (1.0f - wd2Var.N1) * f12;
            } else {
                f7 = f12;
            }
            i2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, sh4.x(nm.M(3.0f) + q2, this.Ta, 2.0f, f14), i2.getBounds().centerY());
            }
            i2.draw(canvas);
            i2.setAlpha(255);
            if (wd2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = q2;
                    yle.N2.setAlpha((int) ((1.0d - wd2Var.N1) * alpha));
                    canvas.translate(f14 + f8 + nm.M(3.0f), k2);
                    wd2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = q2;
                }
                yle.N2.setAlpha((int) (alpha * f7));
            } else {
                f8 = q2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + nm.M(3.0f), k2);
            StaticLayout staticLayout2 = this.Sa;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = wd2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.Sa != null) {
                f13 = f8 + this.Ta + nm.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (wd2Var.G) {
                yle.N2.setAlpha(alpha);
            }
            wd2Var.K = f14;
        }
        if (this.Pa != null) {
            boolean z10 = wd2Var.k1;
            if (z10) {
                f10 = this.ka;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.lc || !wd2Var.o1) && z10) {
                float f18 = wd2Var.L;
                float f19 = wd2Var.N1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            xb7 xb7Var2 = this.N;
            if (xb7Var2 != null) {
                wb7 wb7Var2 = xb7Var2.m;
                if (wb7Var2.j) {
                    f17 += wb7Var2.g;
                }
            }
            if (wd2Var.x0) {
                f17 += this.ze;
            }
            boolean c42 = c4();
            dc7 dc7Var2 = this.W5;
            if (c42) {
                if (dc7Var2.f6()) {
                    i23 = i2("drawableMsgStickerViews");
                } else {
                    i23 = yle.U3;
                }
            } else if (!dc7Var2.c4()) {
                if (z) {
                    i23 = yle.H3;
                } else {
                    i23 = yle.G3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                i23 = i2(str2);
            }
            float q3 = hh0.q(i23, f17, nm.M(1.5f) + k2, yle.N2.getTextSize() - nm.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((nm.M(3.0f) + i23.getIntrinsicWidth()) + this.Qa) / 2.0f) + f17, i23.getBounds().centerY());
            }
            i23.setAlpha((int) (f12 * 255.0f));
            i23.draw(canvas);
            i23.setAlpha(255);
            if (wd2Var.g2 != null) {
                canvas.save();
                yle.N2.setAlpha((int) ((d - wd2Var.N1) * alpha));
                canvas.translate(f17 + q3 + nm.M(3.0f), k2);
                wd2Var.g2.draw(canvas);
                canvas.restore();
                yle.N2.setAlpha((int) (alpha * wd2Var.N1));
            }
            canvas.save();
            canvas.translate(f17 + q3 + nm.M(3.0f), k2);
            this.Pa.draw(canvas);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.Qa + q3 + nm.M(f6) + f13;
            if (wd2Var.g2 != null) {
                yle.N2.setAlpha(alpha);
            }
            wd2Var.M = f17;
        }
        boolean z11 = this.w6;
        if (!z11 && !wd2Var.C) {
            return;
        }
        boolean z12 = wd2Var.k1;
        if (z12) {
            f9 = this.ka;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = wd2Var.C;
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
        if (!this.lc && z12 && !z6) {
            float f21 = wd2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f22 = wd2Var.N1;
                f20 = (f20 * f22) + ((1.0f - f22) * f21);
            }
        }
        xb7 xb7Var3 = this.N;
        if (xb7Var3 != null) {
            wb7 wb7Var3 = xb7Var3.m;
            if (wb7Var3.j) {
                f20 += wb7Var3.g;
            }
        }
        if (wd2Var.x0) {
            f20 += this.ze;
        }
        boolean c43 = c4();
        dc7 dc7Var3 = this.W5;
        if (c43) {
            if (dc7Var3.f6()) {
                i22 = i2("drawableMsgStickerPinned");
            } else {
                i22 = yle.T3;
            }
        } else if (!dc7Var3.c4()) {
            if (z) {
                i22 = yle.P3;
            } else {
                i22 = yle.O3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            i22 = i2(str);
        }
        if (wd2Var.C) {
            boolean z14 = this.w6;
            float f23 = wd2Var.N1;
            float f24 = f12 * 255.0f;
            if (z14) {
                i22.setAlpha((int) (f24 * f23));
                q = hh0.q(i22, f20, k2, yle.N2.getTextSize() + nm.M(1.0f));
            } else {
                i22.setAlpha((int) ((1.0f - f23) * f24));
                q = hh0.q(i22, f20, k2, yle.N2.getTextSize() + nm.M(1.0f));
            }
        } else {
            i22.setAlpha((int) (f12 * 255.0f));
            q = hh0.q(i22, f20, k2, yle.N2.getTextSize() + nm.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (q / 2.0f) + f20, i22.getBounds().centerY());
        }
        i22.draw(canvas);
        i22.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        wd2Var.D = f20;
    }

    public final boolean H2() {
        if (p2() && this.H && this.O == null && !this.R9 && this.hd == 0) {
            return true;
        }
        return false;
    }

    public final void H3(byte[] bArr) {
        dc7 dc7Var = this.X5;
        if (dc7Var == null) {
            dc7Var = this.W5;
        }
        if (dc7Var == null) {
            this.u3 = null;
            return;
        }
        tb9 tb9Var = this.u3;
        if (tb9Var == null || !tb9Var.f || !Arrays.equals(tb9Var.g, bArr)) {
            this.u3 = new tb9(this, dc7Var.j1(), bArr);
        }
        this.E0 = true;
    }

    public final boolean I(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.W5.D == 12) {
            qd2 qd2Var = this.z2;
            if (qd2Var == null) {
                qd2Var = new qd2(this);
                this.z2 = qd2Var;
            }
            pd2 pd2Var = qd2Var.a;
            dc7 dc7Var = pd2Var.W5;
            int[] iArr = pd2Var.Q2;
            Drawable[] drawableArr = pd2Var.M2;
            if (dc7Var.D == 12) {
                int x = (int) motionEvent.getX();
                int V1 = (int) pd2Var.V1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = qd2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < qd2Var.g.size(); i++) {
                            kd2 kd2Var = (kd2) qd2Var.g.get(i);
                            float f = x;
                            float f2 = V1;
                            if (kd2Var.e.contains(f, f2)) {
                                m61 m61Var = kd2Var.f;
                                if (m61Var == null) {
                                    m61Var = new m61(pd2Var);
                                    kd2Var.f = m61Var;
                                }
                                m61Var.c(true);
                                qw9 qw9Var = kd2Var.g;
                                if (qw9Var != null) {
                                    qw9Var.setHotspot(f, f2);
                                    kd2Var.g.setState(iArr);
                                }
                                pd2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = V1;
                    if (pd2Var.y2.contains(f3, f4)) {
                        qd2Var.h = true;
                        pd2Var.sb.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        pd2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (qd2Var.h) {
                        if (pd2Var.Eb != null) {
                            ArrayList arrayList2 = qd2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                pd2Var.Eb.x1(pd2Var, ((kd2) qd2Var.g.get(0)).a);
                            } else {
                                pd2Var.Eb.x1(pd2Var, 5);
                            }
                        }
                        pd2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        qd2Var.h = false;
                        pd2Var.sb.c(false);
                        pd2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = qd2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < qd2Var.g.size(); i2++) {
                            kd2 kd2Var2 = (kd2) qd2Var.g.get(i2);
                            m61 m61Var2 = kd2Var2.f;
                            if (m61Var2 != null && m61Var2.i) {
                                id2 id2Var = pd2Var.Eb;
                                if (id2Var != null) {
                                    id2Var.x1(pd2Var, kd2Var2.a);
                                }
                                qw9 qw9Var2 = kd2Var2.g;
                                if (qw9Var2 != null) {
                                    qw9Var2.setState(StateSet.NOTHING);
                                }
                                kd2Var2.f.c(false);
                                pd2Var.playSoundEffect(0);
                                pd2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (qd2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, V1);
                        return false;
                    }
                    ArrayList arrayList4 = qd2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= qd2Var.g.size()) {
                                break;
                            }
                            kd2 kd2Var3 = (kd2) qd2Var.g.get(i3);
                            m61 m61Var3 = kd2Var3.f;
                            if (m61Var3 != null && m61Var3.i) {
                                qw9 qw9Var3 = kd2Var3.g;
                                if (qw9Var3 != null) {
                                    qw9Var3.setHotspot(x, V1);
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

    public final void I0(Canvas canvas, float f) {
        ArrayList arrayList;
        float f2;
        float f3;
        if (this.s3 == null) {
            return;
        }
        float f4 = this.z3;
        float f5 = this.y3;
        wd2 wd2Var = this.Vb;
        if (wd2Var.x0) {
            if (wd2Var.D0) {
                f4 -= getTranslationY();
                f3 = wd2Var.h0;
            } else if (wd2Var.t0) {
                float f6 = wd2Var.N1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (wd2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * wd2Var.s0);
            } else if (!dc7.f5(this.W5.k) || !TextUtils.isEmpty(this.W5.z)) {
                f3 = wd2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (wd2Var.b1) {
            float f11 = wd2Var.N1;
            if (f11 != 1.0f) {
                ac7 ac7Var = wd2Var.e1;
                if (ac7Var != null) {
                    arrayList = ac7Var.f;
                } else {
                    arrayList = null;
                }
                jn jnVar = wd2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (ac7Var != null) {
                    f2 = ac7Var.e;
                } else {
                    f2 = 0.0f;
                }
                J0(f8, f9, canvas, arrayList, jnVar, false, f12, f2, true);
                ac7 ac7Var2 = this.s3;
                if (ac7Var2 != null) {
                    arrayList2 = ac7Var2.f;
                }
                ArrayList arrayList3 = arrayList2;
                jn jnVar2 = this.mb;
                float f13 = f * wd2Var.N1;
                if (ac7Var2 != null) {
                    f10 = ac7Var2.e;
                }
                J0(f8, f9, canvas, arrayList3, jnVar2, true, f13, f10, true);
                return;
            }
        }
        ac7 ac7Var3 = this.s3;
        if (ac7Var3 != null) {
            arrayList2 = ac7Var3.f;
        }
        ArrayList arrayList4 = arrayList2;
        jn jnVar3 = this.mb;
        if (ac7Var3 != null) {
            f10 = ac7Var3.e;
        }
        J0(f8, f9, canvas, arrayList4, jnVar3, true, f, f10, true);
    }

    public final void I1(Canvas canvas, float f, Runnable runnable) {
        db7 db7Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.g5()) {
            RadialProgress2 radialProgress2 = this.T0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            bu6 bu6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((nm.Y1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * nm.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((nm.Y1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * nm.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = nm.P;
            rectF3.set(rectF2);
            rectF3.inset(-nm.M(1.0f), -nm.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (M2()) {
                db7Var = this.U6;
            } else {
                db7Var = this.T6;
            }
            bu6Var.B = db7Var;
            radialProgress2.j.B = db7Var;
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
                canvas2.scale(f4, f4, rectF2.centerX(), nm.V1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.e1 == null) {
                    ic9 ic9Var = new ic9(2131624022, nm.M(32.0f), nm.M(32.0f), true, null);
                    this.e1 = ic9Var;
                    ic9Var.N(this);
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
                    i2 = yle.u0(i3, this.Dc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.f1.setColor(i2);
                this.h1.setColor(i2);
                bu6Var.a(false);
                this.f1.setShader(bu6Var.d.getShader());
                this.h1.setShader(bu6Var.d.getShader());
                rectF3.set(this.e1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.f1);
                this.e1.m(canvas2, this.g1, 0L);
                canvas2.restore();
                canvas2.restore();
                this.h1.setAlpha((int) (255.0f * f3));
                this.h1.setStrokeWidth(nm.M(1.66f));
                RectF rectF4 = this.i4;
                rectF4.set(rectF2);
                rectF4.inset(nm.M(3.0f), nm.M(3.0f));
                z8a z8aVar = this.K4;
                canvas2.drawArc(rectF4, -90.0f, (1.0f - z8aVar.K) * (-360.0f), false, this.h1);
                are areVar = this.s5;
                if (areVar == null) {
                    areVar = new are();
                    this.s5 = areVar;
                }
                areVar.a((1.0f - z8aVar.K) * (-360.0f), f3, canvas, this.h1, rectF4);
                canvas2 = canvas;
            } else {
                ic9 ic9Var2 = this.e1;
                if (ic9Var2 != null) {
                    ic9Var2.y(true);
                    this.e1 = null;
                    if (this.s5 != null) {
                        this.s5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, nm.M((f * 1.5f) + 10.0f) * f, this.d1);
            canvas2.restore();
            if (this.c1 == null) {
                ed1 ed1Var = new ed1(3);
                this.c1 = ed1Var;
                z = false;
                ed1Var.g(-1, 0, 0);
                ed1 ed1Var2 = this.c1;
                ed1Var2.i = 14.0f;
                ed1Var2.e(10.0f);
                this.c1.a.setStrokeWidth(nm.O(1.5f));
                z2 = true;
                this.c1.f(1, false, false);
                this.c1.j = -nm.O(0.33f);
                this.c1.k = nm.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            ed1 ed1Var3 = this.c1;
            ed1Var3.i = f * 14.0f;
            ed1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - nm.M(10.0f), sin - nm.M(10.0f), nm.M(10.0f) + cos, nm.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, nm.M(10.0f) * f, paint);
            ed1 ed1Var4 = this.c1;
            if (nm.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            ed1Var4.d(z2);
            ed1 ed1Var5 = this.c1;
            ed1Var5.n = cos;
            ed1Var5.o = sin;
            ed1Var5.b(canvas2, f);
            canvas2.restore();
            return;
        }
        runnable.run();
    }

    public final boolean I2() {
        ArrayList arrayList;
        if (p2() && !G2() && this.N == null) {
            dc7 dc7Var = this.W5;
            int i = dc7Var.D;
            if ((i == 0 || i == 19) && !this.U1 && !this.W1 && !this.X1 && this.m0 == 0 && this.ha != null && this.R.p && !dc7Var.x2 && (arrayList = dc7Var.C2) != null && !arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void I3(CharacterStyle characterStyle) {
        int i;
        int i2;
        int i3;
        int i4;
        dc7 dc7Var = this.X5;
        if (dc7Var == null) {
            dc7Var = this.W5;
        }
        this.E0 = false;
        ArrayList arrayList = this.D4;
        if (dc7Var != null && dc7Var.k.message != null && characterStyle != null) {
            if (this.s3 != null && !TextUtils.isEmpty(dc7Var.z)) {
                CharSequence charSequence = dc7Var.z;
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
                            zb7 zb7Var = (zb7) this.s3.f.get(i6);
                            if (i4 >= zb7Var.n && i4 < zb7Var.r) {
                                this.D0 = i6;
                                this.E0 = false;
                                y3();
                                try {
                                    ed6 s3 = s3();
                                    s3.d(zb7Var.e, i4, 0.0f);
                                    zb7Var.e.getSelectionPath(i4, i3, s3);
                                    if (i3 >= zb7Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.s3.f.size(); i7++) {
                                            zb7 zb7Var2 = (zb7) this.s3.f.get(i7);
                                            int i8 = zb7Var2.r - zb7Var2.n;
                                            ed6 s32 = s3();
                                            s32.d(zb7Var2.e, 0, zb7Var2.w);
                                            zb7Var2.e.getSelectionPath(0, i3 - zb7Var2.n, s32);
                                            if (i3 < (zb7Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = dc7Var.v;
            if ((charSequence2 instanceof Spanned) && dc7Var.C2 != null) {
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
                    for (int i10 = 0; i10 < dc7Var.C2.size(); i10++) {
                        zb7 zb7Var3 = (zb7) dc7Var.C2.get(i10);
                        if (i2 >= zb7Var3.n && i2 < zb7Var3.r) {
                            this.D0 = i10;
                            this.E0 = false;
                            y3();
                            try {
                                ed6 s33 = s3();
                                s33.d(zb7Var3.e, i2, 0.0f);
                                zb7Var3.e.getSelectionPath(i2, i, s33);
                                if (i >= zb7Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < dc7Var.C2.size(); i11++) {
                                        zb7 zb7Var4 = (zb7) dc7Var.C2.get(i11);
                                        int i12 = zb7Var4.r - zb7Var4.n;
                                        ed6 s34 = s3();
                                        s34.d(zb7Var4.e, 0, zb7Var4.w);
                                        zb7Var4.e.getSelectionPath(0, i - zb7Var4.n, s34);
                                        if (i < (zb7Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                ug4.g(e2, true);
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
                y3();
                invalidate();
            }
        } else if (!arrayList.isEmpty()) {
            this.D0 = -1;
            this.E0 = false;
            y3();
            invalidate();
        }
    }

    public final void J0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.jn r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.J0(float, float, android.graphics.Canvas, java.util.ArrayList, jn, boolean, float, float, boolean):void");
    }

    public final void J1() {
        ymb ymbVar = this.e9;
        if (ymbVar != null) {
            try {
                ymbVar.e.b = -1L;
                View view = ymbVar.a;
                nn.release(view, ymbVar.C);
                nn.release(view, ymbVar.D);
                ymbVar.D = null;
                ymbVar.C = null;
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        this.e9 = null;
        this.g9 = null;
        this.h9 = null;
        this.i9 = null;
        this.j9 = false;
    }

    public final boolean J2() {
        if (this.W5 != null && this.N == null && !this.H5 && G2() && U2()) {
            return true;
        }
        return false;
    }

    public final void J3(int i) {
        dc7 dc7Var = this.X5;
        if (dc7Var == null) {
            dc7Var = this.W5;
        }
        if (dc7Var == null) {
            this.u3 = null;
            return;
        }
        tb9 tb9Var = this.u3;
        if (tb9Var == null || !tb9Var.e || tb9Var.c != (-i)) {
            this.u3 = new tb9(this, dc7Var.j1(), i);
        }
        this.E0 = true;
    }

    public final boolean K(MotionEvent motionEvent) {
        if (this.W5.M3()) {
            int x = (int) motionEvent.getX();
            int V1 = (int) V1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                float f2 = this.fa;
                if (f >= f2 && f <= f2 + this.ia) {
                    float f3 = V1;
                    float f4 = this.ga;
                    if (f3 >= f4 && f3 <= f4 + nm.M(20.0f)) {
                        this.p4 = true;
                        invalidate();
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.p4) {
                this.p4 = false;
                playSoundEffect(0);
                this.Eb.b1();
                invalidate();
                return true;
            }
        }
        return false;
    }

    public final void K0(Canvas canvas, float f) {
        mq7 mq7Var;
        dc7 dc7Var = this.W5;
        if (dc7Var != null && !dc7Var.E4()) {
            float f2 = this.x0;
            wd2 wd2Var = this.Vb;
            if (wd2Var.o2) {
                float f3 = wd2Var.q2;
                float f4 = wd2Var.N1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (wd2Var.N1 != 1.0f && wd2Var.H0 && ((mq7Var = this.yd) == null || !mq7Var.h)) {
                canvas.save();
                db7 db7Var = this.T6;
                if (db7Var != null) {
                    Rect bounds = db7Var.getBounds();
                    if (this.W5.c4() && !this.I6 && !this.I) {
                        canvas.clipRect(nm.M(4.0f) + bounds.left, nm.M(4.0f) + bounds.top, bounds.right - nm.M(10.0f), bounds.bottom - nm.M(4.0f));
                    } else {
                        canvas.clipRect(nm.M(4.0f) + bounds.left, nm.M(4.0f) + bounds.top, bounds.right - nm.M(4.0f), bounds.bottom - nm.M(4.0f));
                    }
                }
                J0(this.r0, f5, canvas, wd2Var.I0, wd2Var.P0, false, (1.0f - wd2Var.N1) * f, this.W5.y2, false);
                dc7 dc7Var2 = this.W5;
                J0(this.r0, f5, canvas, dc7Var2.C2, this.mb, true, f * wd2Var.N1, dc7Var2.y2, false);
                canvas.restore();
            } else {
                dc7 dc7Var3 = this.W5;
                J0(this.r0, f5, canvas, dc7Var3.C2, this.mb, true, f, dc7Var3.y2, false);
            }
        }
        if (a4()) {
            I0(canvas, f);
        }
    }

    public final wc2 K1() {
        wc2 wc2Var = this.Q4;
        if (wc2Var == null) {
            wc2 wc2Var2 = new wc2(this);
            this.Q4 = wc2Var2;
            return wc2Var2;
        }
        return wc2Var;
    }

    public final boolean K2(dc7 dc7Var) {
        int i = dc7.s1(this.W5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.g6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - dc7Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - dc7Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public final void K3(String str) {
        L3(false, -1, str, false);
    }

    public final boolean L(MotionEvent motionEvent) {
        float f;
        id2 id2Var;
        dc7 dc7Var = this.W5;
        if (dc7Var == null || dc7Var.Q0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.m0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float M = timeX - nm.M(f);
        float f3 = this.ia;
        if (this.W5.B0) {
            f2 = 1.0f - this.q4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - nm.M(2.0f);
        int timeY = ((int) getTimeY()) - nm.M(2.0f);
        RectF rectF = nm.P;
        rectF.set(M2, timeY, nm.M(16.0f) + M2 + this.ia, nm.M(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), V1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.o0 == null) {
                    this.o0 = new m61(this);
                }
                this.Vc = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.Vc = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.Vc && (id2Var = this.Eb) != null) {
                id2Var.e2(this);
            }
            this.Vc = false;
        } else if (motionEvent.getAction() == 3) {
            this.Vc = false;
        }
        m61 m61Var = this.o0;
        if (m61Var != null) {
            m61Var.c(this.Vc);
        }
        return this.Vc;
    }

    public final void L0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.L0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final sd2 L1() {
        sd2 sd2Var = this.b1;
        if (sd2Var == null) {
            sd2 sd2Var2 = new sd2(this);
            this.b1 = sd2Var2;
            return sd2Var2;
        }
        return sd2Var;
    }

    public final boolean L2() {
        ule uleVar = this.Dc;
        if (uleVar != null) {
            return uleVar.a();
        }
        return yle.I.o();
    }

    public final boolean L3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.L3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final boolean M(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.W1) {
            sd2 L1 = L1();
            pd2 pd2Var = L1.a;
            boolean z = pd2Var.W1;
            ArrayList arrayList = pd2Var.O5;
            ld6 ld6Var = pd2Var.A4;
            if (z) {
                int x = (int) motionEvent.getX();
                int V1 = (int) pd2Var.V1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (pd2Var.R1 && pd2Var.B1 && pd2Var.U3 != -1 && x >= (i2 = pd2Var.Q3) && x <= nm.M(48.0f) + i2 && V1 >= (i3 = pd2Var.R3) && V1 <= nm.M(48.0f) + i3 && pd2Var.T0.i.q != 4) {
                        pd2Var.V3 = true;
                        pd2Var.invalidate();
                        return true;
                    } else if (pd2Var.R1 && pd2Var.X0.G(x, V1)) {
                        L1.v = true;
                        return true;
                    } else if (pd2Var.s2 == null || V1 < pd2Var.b2) {
                        return false;
                    } else {
                        try {
                            int M = x - ((pd2Var.s0 + nm.M(10.0f)) + pd2Var.d2);
                            int i4 = V1 - pd2Var.b2;
                            int lineForVertical = pd2Var.s2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = pd2Var.s2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = pd2Var.s2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + pd2Var.s2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) pd2Var.W5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof w6f) && !w6f.h) || nm.E1()) {
                                return false;
                            }
                            pd6 pd6Var = pd2Var.x4;
                            if (pd6Var == null || pd6Var.i != clickableSpanArr[0]) {
                                ld6Var.l(pd6Var, true);
                                pd6 pd6Var2 = new pd6(clickableSpanArr[0], pd2Var.Dc, f, i4, 0);
                                pd2Var.x4 = pd6Var2;
                                if (pd2Var.W5.c4()) {
                                    i = yle.xc;
                                } else {
                                    i = yle.we;
                                }
                                pd6Var2.d(yle.u0(i, pd2Var.Dc));
                                pd2Var.B0 = -10;
                                pd2Var.B4 = 2;
                                try {
                                    ed6 b = pd2Var.x4.b();
                                    int[] f2 = f2(spannable, pd2Var.x4.i);
                                    b.d(pd2Var.s2, f2[0], 0.0f);
                                    pd2Var.s2.getSelectionPath(f2[0], f2[1], b);
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                                ld6Var.a(pd2Var.x4, 2);
                            }
                            pd2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (pd2Var.B4 != 2 && !L1.v && !pd2Var.V3) {
                        pd2Var.x3(2);
                        return false;
                    } else if (pd2Var.V3) {
                        pd2Var.V3 = false;
                        pd2Var.playSoundEffect(0);
                        pd2Var.F0(false);
                        pd2Var.invalidate();
                        return false;
                    } else {
                        pd6 pd6Var3 = pd2Var.x4;
                        if (pd6Var3 != null) {
                            CharacterStyle characterStyle = pd6Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                f21.u(pd2Var.getContext(), ((URLSpan) pd2Var.x4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(pd2Var);
                            }
                            pd2Var.x3(2);
                            return false;
                        }
                        L1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            sq0 sq0Var = (sq0) arrayList.get(i5);
                            if (hmd.c(sq0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                pd2Var.playSoundEffect(0);
                                pd2Var.Eb.P0(pd2Var, sq0Var.i);
                                pd2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        pd2Var.x3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean M0() {
        dc7 dc7Var;
        if (this.Ec && (dc7Var = this.W5) != null && dc7Var.c4() && yle.u0(yle.ob, this.Dc) != 0) {
            return true;
        }
        return false;
    }

    public final boolean M1(ld2 ld2Var, ed6 ed6Var, Layout layout, int i) {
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
                    ld2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (ld2Var.b != i) {
            return false;
        }
        ed6Var.rewind();
        int spanStart = spanned.getSpanStart(this.G4);
        int spanEnd = spanned.getSpanEnd(this.G4);
        ed6Var.c = true;
        ed6Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, ed6Var);
        ed6Var.a();
        this.E4.k();
        return true;
    }

    public boolean M2() {
        if (((isPressed() && this.J6) || ((!this.J6 && this.C6) || this.D6)) && !h4() && !x2()) {
            dc7 dc7Var = this.W5;
            if (dc7Var == null || !dc7Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void M3(float f, float f2, float f3, float f4) {
        dd2 dd2Var = this.X0;
        dd2Var.g0(f, f2, f3, f4);
        byte b = this.P1;
        if (b != 4 && b != 2) {
            return;
        }
        this.S3 = (int) (dd2Var.O0 + nm.M(8.0f));
        int M = (int) (dd2Var.P0 + nm.M(8.0f));
        this.T3 = M;
        int i = this.S3;
        int M2 = nm.M(24.0f) + this.T3;
        this.U0.o(i, M, nm.M(24.0f) + i, M2);
        this.Q3 = (int) oq1.x(dd2Var.Q0, nm.M(48.0f), 2.0f, f);
        int x = (int) oq1.x(dd2Var.R0, nm.M(48.0f), 2.0f, dd2Var.P0);
        this.R3 = x;
        int i2 = this.Q3;
        int i3 = this.R3;
        this.T0.o(i2, x, nm.M(48.0f) + i2, nm.M(48.0f) + i3);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.N():void");
    }

    public final boolean N0(android.graphics.Canvas r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.N0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final boolean N1(ld2 ld2Var, ed6 ed6Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (M1(ld2Var, ed6Var, ((zb7) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean N2() {
        if (!this.n1 && !this.E6 && !this.D6) {
            return false;
        }
        return true;
    }

    public final void N3(defpackage.dc7 r118, defpackage.xb7 r119, boolean r120, boolean r121, boolean r122, boolean r123) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.N3(dc7, xb7, boolean, boolean, boolean, boolean):void");
    }

    public final boolean O(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.O(android.view.MotionEvent):boolean");
    }

    public void O0(Canvas canvas) {
        if (!this.W5.O0 && this.ya != 1.0f) {
            dd2 dd2Var = this.X0;
            int[] iArr = dd2Var.a1;
            float f = iArr[0];
            float[] fArr = this.wa;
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
            this.va.rewind();
            RectF rectF = nm.P;
            rectF.set(dd2Var.O0, dd2Var.P0, dd2Var.v(), dd2Var.w());
            Path path = this.va;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, fArr, direction);
            canvas.save();
            canvas.clipPath(this.va);
            if (this.ya != 0.0f) {
                this.va.rewind();
                this.va.addCircle(this.za, this.Aa, this.Ba * this.ya, direction);
                canvas.clipPath(this.va, Region.Op.DIFFERENCE);
            }
            if (this.W5.C5()) {
                dd2Var.g(canvas);
            } else {
                float f5 = dd2Var.O0;
                float f6 = dd2Var.P0;
                float f7 = dd2Var.Q0;
                float f8 = dd2Var.R0;
                ImageReceiver imageReceiver = this.Y0;
                imageReceiver.g0(f5, f6, f7, f8);
                imageReceiver.q0(dd2Var.a1);
                imageReceiver.g(canvas);
            }
            P0(canvas);
            canvas.restore();
        }
    }

    public final int O1(int[] iArr, float f, float f2) {
        ac7 ac7Var;
        int i = -1;
        if (this.s3 != null) {
            float f3 = this.y3;
            if (f >= f3) {
                float f4 = this.z3;
                if (f2 >= f4 && f <= f3 + ac7Var.c) {
                    wd2 wd2Var = this.Vb;
                    if (f2 <= f4 + ac7Var.c(wd2Var)) {
                        float voiceHeaderShift = getVoiceHeaderShift();
                        float f5 = 0.0f;
                        if (voiceHeaderShift > 0.0f && f2 < (this.z3 + voiceHeaderShift) - nm.M(4.0f)) {
                            return -1;
                        }
                        float f6 = f2 - this.z3;
                        zb7 zb7Var = null;
                        int i2 = 0;
                        while (i2 < this.s3.f.size()) {
                            zb7 zb7Var2 = (zb7) this.s3.f.get(i2);
                            if (zb7Var != null && zb7Var2.s(this.s3.f, wd2Var) > f6) {
                                break;
                            }
                            i2++;
                            zb7Var = zb7Var2;
                        }
                        if (zb7Var != null && zb7Var.e != null) {
                            float f7 = this.y3;
                            if (zb7Var.o()) {
                                f5 = this.s3.e;
                            }
                            float f8 = f - (f7 - f5);
                            int lineForVertical = zb7Var.e.getLineForVertical((int) (f6 - (zb7Var.s(this.s3.f, wd2Var) + zb7Var.f)));
                            float lineLeft = zb7Var.e.getLineLeft(lineForVertical);
                            if (f8 >= lineLeft && f8 <= zb7Var.e.getLineWidth(lineForVertical) + lineLeft) {
                                int offsetForHorizontal = zb7Var.e.getOffsetForHorizontal(lineForVertical, f8) + zb7Var.n;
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

    public final boolean O2() {
        if (this.X5 != null) {
            return this.b6;
        }
        return this.J;
    }

    public void O3(dc7 dc7Var, xb7 xb7Var, boolean z, boolean z2, boolean z3) {
        P3(dc7Var, xb7Var, z, z2, z3, false);
    }

    public final boolean P(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.P(android.view.MotionEvent):boolean");
    }

    public void P0(Canvas canvas) {
        if (this.Ca == null) {
            return;
        }
        canvas.save();
        dd2 dd2Var = this.X0;
        canvas.translate(dd2Var.O0, dd2Var.P0);
        this.Ca.c(canvas, this, (int) dd2Var.Q0, (int) dd2Var.R0, dd2Var.getAlpha(), this.Fd);
        canvas.restore();
        invalidate();
    }

    public final void P1() {
        dc7 dc7Var = this.X5;
        if (dc7Var == null) {
            dc7Var = this.W5;
        }
        dc7 dc7Var2 = dc7Var;
        this.W5 = null;
        O3(dc7Var2, this.N, this.I, this.H, this.J);
    }

    public final boolean P2() {
        bxb bxbVar = this.gb;
        if (bxbVar != null) {
            return bxbVar.verified;
        }
        k2d k2dVar = this.eb;
        if (k2dVar != null && k2dVar.verified) {
            return true;
        }
        return false;
    }

    public void P3(dc7 dc7Var, xb7 xb7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.R0) {
            N3(dc7Var, xb7Var, z, z2, z3, z4);
            return;
        }
        this.X5 = dc7Var;
        this.Y5 = xb7Var;
        this.a6 = z;
        this.Z5 = z2;
        this.b6 = z3;
        this.c6 = z4;
    }

    public final int Q() {
        return pg4.I(this.g6).l(getFilename());
    }

    public final boolean Q0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        dc7 dc7Var;
        id2 id2Var;
        String str;
        boolean c = hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.g6;
        if (!c && !hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (hmd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                oha B = oha.B(i2);
                dc7 dc7Var2 = this.W5;
                if (dc7Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(dc7.E0(dc7Var2.k));
                    sb.append("_");
                    sb.append(dc7Var2.j1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) hmd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (id2Var = this.Eb) != null && id2Var.p1(this, 3) && TextUtils.equals(this.Eb.W0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            oha B2 = oha.B(i2);
            if (this.W5 != null && keyboardButtonProto != null) {
                if (hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(dc7.E0(dc7Var.k) + "_" + dc7Var.j1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
            }
        }
        return false;
    }

    public final boolean Q2(float f) {
        if (this.T6 != null) {
            int i = this.V6;
            if (f >= i && f <= i + this.W6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Q3(int i) {
        this.h = i;
    }

    public final boolean R(MotionEvent motionEvent) {
        qw9 qw9Var;
        pd2 pd2Var;
        id2 id2Var;
        bxb bxbVar;
        int i;
        bxb bxbVar2;
        if (this.R9 && this.C9 != null && (qw9Var = this.b3) != null && (this.Va != null || this.Wa != null)) {
            boolean contains = qw9Var.getBounds().contains((int) motionEvent.getX(), (int) V1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.c3 = contains;
                if (contains) {
                    this.b3.setHotspot((int) motionEvent.getX(), (int) V1(motionEvent));
                    this.b3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.c3 && (id2Var = this.Eb) != null) {
                    if (this.a7) {
                        k2d k2dVar = this.fb;
                        if (k2dVar != null && k2dVar.bot_inline_placeholder == null) {
                            id2Var.w0(this, k2dVar.id);
                        } else {
                            String p = faf.p(k2dVar);
                            id2 id2Var2 = this.Eb;
                            if (p == null) {
                                p = this.W5.k.via_bot_name;
                            }
                            id2Var2.d0(p);
                        }
                    } else {
                        k2d k2dVar2 = this.Va;
                        if (k2dVar2 != null) {
                            id2Var.W1(this, k2dVar2, motionEvent.getX(), V1(motionEvent));
                        } else {
                            bxb bxbVar3 = this.Wa;
                            if (bxbVar3 != null) {
                                zhc zhcVar = this.W5.k.fwd_from;
                                if (zhcVar != null) {
                                    int i2 = zhcVar.channel_post;
                                    bxbVar = this.gb;
                                    i = i2;
                                } else {
                                    bxbVar = bxbVar3;
                                    i = 0;
                                }
                                if (bxbVar != null) {
                                    bxbVar2 = bxbVar;
                                } else {
                                    bxbVar2 = bxbVar3;
                                }
                                pd2Var = this;
                                id2Var.b0(pd2Var, bxbVar2, i, this.k1, this.l1, false);
                                pd2Var.b3.setState(StateSet.NOTHING);
                                pd2Var.c3 = false;
                                return pd2Var.c3;
                            }
                        }
                    }
                }
                pd2Var = this;
                pd2Var.b3.setState(StateSet.NOTHING);
                pd2Var.c3 = false;
                return pd2Var.c3;
            }
            pd2Var = this;
            return pd2Var.c3;
        }
        this.c3 = false;
        return false;
    }

    public final void R0(float f, Canvas canvas, boolean z) {
        ac7 ac7Var;
        jn jnVar = this.mb;
        wd2 wd2Var = this.Vb;
        if (jnVar != null && (this.s3 != null || wd2Var.e1 != null)) {
            jnVar.a();
        }
        if (wd2Var.c1 && wd2Var.N1 != 1.0f && (ac7Var = this.s3) != null && wd2Var.e1 != null) {
            boolean z2 = this.je;
            boolean z3 = !z2;
            if (z2) {
                ac7Var = wd2Var.e1;
            }
            S0(canvas, ac7Var, z3, z, f);
        } else {
            if (wd2Var.b1) {
                float f2 = wd2Var.N1;
                if (f2 != 1.0f) {
                    S0(canvas, wd2Var.e1, false, z, (1.0f - f2) * f);
                    S0(canvas, this.s3, true, z, f * wd2Var.N1);
                }
            }
            S0(canvas, this.s3, true, z, f);
        }
        if (!z) {
            I0(canvas, f);
        }
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.k != null && dc7Var.h5()) {
            dc7 dc7Var2 = this.W5;
            if (!dc7Var2.k.voiceTranscriptionFinal && a1f.o(dc7Var2)) {
                invalidate();
            }
        }
    }

    public final ColorFilter R1(int i, int i2) {
        ColorFilter[] colorFilterArr = this.De;
        if (colorFilterArr == null) {
            this.Ee = new int[3];
            colorFilterArr = new ColorFilter[3];
            this.De = colorFilterArr;
        }
        if (i2 != this.Ee[i] || colorFilterArr[i] == null) {
            this.Ee[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.De[i];
    }

    public final void R3(int i, int i2) {
        db7 db7Var;
        this.O0 = i;
        this.P0 = i2;
        this.Pb = i2;
        if ((this.W5 != null && s2() && this.W5.f6()) || ((db7Var = this.T6) != null && db7Var.a != null)) {
            invalidate();
        }
    }

    public final boolean S(MotionEvent motionEvent) {
        id2 id2Var;
        k2d k2dVar;
        TLRPC.Document document;
        if (this.R9 && this.C9 != null && this.b3 != null && ((this.Va != null || this.Wa != null) && this.Za != null && this.cb != null)) {
            boolean contains = this.h3.getBounds().contains((int) motionEvent.getX(), (int) V1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.i3 = contains;
                if (contains) {
                    this.h3.setHotspot((int) motionEvent.getX(), (int) V1(motionEvent));
                    this.h3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.i3 && (id2Var = this.Eb) != null && (k2dVar = this.Va) != null) {
                    Drawable drawable = this.cb.f[0];
                    if (drawable instanceof cn) {
                        document = ((cn) drawable).e;
                    } else {
                        document = null;
                    }
                    id2Var.V0(this, k2dVar, document, this.bb);
                    B2();
                }
                this.h3.setState(StateSet.NOTHING);
                this.i3 = false;
            }
            return this.i3;
        }
        this.i3 = false;
        return false;
    }

    public final void S0(android.graphics.Canvas r45, defpackage.ac7 r46, boolean r47, boolean r48, float r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.S0(android.graphics.Canvas, ac7, boolean, boolean, float):void");
    }

    public final boolean S2() {
        if (this.X5 != null) {
            return this.c6;
        }
        return this.K;
    }

    public final void S3(CharSequence charSequence, int i, ii6 ii6Var, boolean z) {
        int min;
        int i2;
        CharSequence charSequence2 = this.i9;
        if (charSequence2 == null) {
            min = -1;
        } else {
            min = Math.min(ii6Var.g, charSequence2.length());
        }
        if (charSequence2 != null && (i2 = ii6Var.e) >= 0 && min > i2) {
            this.e9.j(charSequence, i, charSequence2.subSequence(ii6Var.e, min), Math.max(i2, Math.min(ii6Var.f, min)) - ii6Var.e, z);
            return;
        }
        ymb ymbVar = this.e9;
        ymbVar.getClass();
        ymbVar.j(charSequence, charSequence.length(), null, 0, z);
    }

    @Override
    public final void T(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.T(java.lang.String):void");
    }

    public final void T0(Canvas canvas) {
        dc7 dc7Var;
        float f;
        dc7 dc7Var2 = this.W5;
        if ((dc7Var2 == null || !dc7Var2.E4()) && (dc7Var = this.W5) != null && !dc7Var.B4()) {
            dc7 dc7Var3 = this.W5;
            if (dc7Var3.D != 27 && !dc7Var3.A4() && this.p1 != null) {
                if (this.q1 || this.r1) {
                    ub7 ub7Var = this.O;
                    if (ub7Var != null) {
                        int i = ub7Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    xb7 xb7Var = this.N;
                    if (xb7Var != null && xb7Var.d.size() > 1) {
                        f = (getTop() + this.N.m.f) - getTranslationY();
                    } else {
                        f = y + this.Vb.k0;
                    }
                    canvas.translate(this.i7 - getCompactSideMenuShift(), f + this.Gd);
                    this.p1.a(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean T2() {
        int i;
        dc7 dc7Var = this.W5;
        if (dc7Var != null && this.P1 == 3 && this.s3 != null && !this.z1 && this.N == null && dc7Var.h5()) {
            id2 id2Var = this.Eb;
            if (id2Var != null) {
                i = id2Var.y0();
            } else {
                i = 0;
            }
            if (i > 0 && getMeasuredHeight() >= i * 0.75f) {
                return true;
            }
        }
        return false;
    }

    public final void T3() {
        U3(getX(), this.Ob, getMeasuredWidth(), this.Pb);
    }

    public final boolean U(defpackage.dc7 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.U(dc7):boolean");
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
        wd2 wd2Var = this.Vb;
        bf9 bf9Var = this.R;
        if (z) {
            if (!this.W5.c4()) {
                aq7 aq7Var = yle.y3;
                if (c4()) {
                    u0 = yle.u0(yle.ed, this.Dc);
                } else {
                    if (z3) {
                        i = yle.zb;
                    } else {
                        i = yle.ed;
                    }
                    u0 = yle.u0(i, this.Dc);
                }
                aq7Var.a(u0);
                if (c4()) {
                    f7 = (getPhotoBottom() + this.z0) - nm.M(9.0f);
                } else {
                    if (!this.I && !this.H) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - nm.M(f6)) + f3;
                    if (this.lc && !E2()) {
                        if (this.M) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (bf9Var.i(wd2Var.N1) + nm.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.W5.r1) {
                    i2 = nm.M(11.0f);
                }
                hh0.s(aq7Var, f4 + i2, f7 - nm.M(12.0f));
                aq7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, aq7Var.getBounds().centerX(), aq7Var.getBounds().centerY());
                }
                aq7Var.draw(canvas);
                aq7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.W5.c4()) {
            if (!this.W5.r1) {
                i2 = nm.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (c4()) {
                M = (getPhotoBottom() + this.z0) - nm.M(21.5f);
            } else {
                if (!this.I && !this.H) {
                    f12 = 20.5f;
                }
                M = (f - nm.M(f12)) + f3;
                if (this.lc) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * bf9Var.i(wd2Var.N1);
                }
            }
            RectF rectF = this.i4;
            rectF.set(f11, M, nm.M(14.0f) + f11, nm.M(14.0f) + M);
            int alpha = yle.Z1.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            yle.Z1.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), yle.Z1);
            yle.Z1.setAlpha(alpha);
            Drawable i22 = i2("drawableMsgError");
            hh0.s(i22, f11 + nm.M(6.0f), M + nm.M(2.0f));
            i22.setAlpha(i3);
            i22.draw(canvas);
            i22.setAlpha(255);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final db7 U1(boolean z) {
        boolean z2;
        if (z) {
            ub7 ub7Var = this.O;
            if (ub7Var != null && (ub7Var.l & 8) == 0 && this.N.i && !this.M) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean c4 = this.W5.c4();
            boolean z3 = this.I6;
            if (c4) {
                if (!z3 && !this.M && !z2) {
                    this.T6 = t3("drawableMsgOut");
                } else {
                    this.T6 = t3("drawableMsgOutMedia");
                }
            } else if (!z3 && !this.M && !z2) {
                this.T6 = (db7) i2("drawableMsgIn");
            } else {
                this.T6 = (db7) i2("drawableMsgInMedia");
            }
        }
        this.T6.f();
        return this.T6;
    }

    public final boolean U2() {
        zhc zhcVar;
        ukc ukcVar;
        TLRPC.Message message;
        dc7 dc7Var = this.W5;
        if (!dc7Var.m2) {
            if (dc7.E0(dc7Var.k) != 489000 || (message = this.W5.k) == null || message.fwd_from == null) {
                if (!this.W5.E4() && !this.W5.J3()) {
                    if (!this.m6 || this.B6) {
                        TLRPC.Message message2 = this.W5.k;
                        if (message2 == null || (zhcVar = message2.fwd_from) == null || (ukcVar = zhcVar.from_id) == null || message2.via_bot_id == 0 || gj3.n(ukcVar) != gj3.n(this.W5.k.peer_id)) {
                            if (!G2()) {
                                if (!this.B6 || this.W5.D != 0) {
                                    if (!this.H && this.Q9 && this.l6) {
                                        if (this.W5.c4()) {
                                            if ((this.W5.N4() && this.W5.C3()) || this.W5.k2) {
                                                return true;
                                            }
                                        } else {
                                            return true;
                                        }
                                    }
                                    if (!this.W5.M3() || this.W5.k.fwd_from.from_id != null) {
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

    public final void U3(float f, float f2, int i, int i2) {
        this.Q.c(i, i2, f, f2 + this.c0 + this.j0 + this.l0);
    }

    public final void V0(Canvas canvas, float f) {
        int i;
        int i2;
        if (this.m9 == 3) {
            int M = nm.M(32.0f);
            if (this.v7 != null) {
                this.z9 -= nm.M(18.0f);
                M += nm.M(18.0f);
            }
            float f2 = this.y9;
            float f3 = this.z9 + M;
            RectF rectF = this.i4;
            rectF.set(f2, this.z9, nm.M(32.0f) + f2, f3);
            T3();
            float M2 = nm.M(16.0f);
            float M3 = nm.M(16.0f);
            int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i3 == 0 && this.p9) {
                i = 2;
            } else {
                i = 1;
            }
            canvas.drawRoundRect(rectF, M2, M3, g2(f, i));
            Drawable R0 = yle.R0("drawableCommentSticker");
            if (E2()) {
                Drawable drawable = this.Id;
                if (drawable == null) {
                    drawable = R0.getConstantState().newDrawable().mutate();
                    this.Id = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.Na, this.Dc), PorterDuff.Mode.SRC_IN));
                R0 = this.Id;
            }
            hh0.s(R0, this.y9 + nm.M(4.0f), this.z9 + nm.M(4.0f));
            if (i3 != 0) {
                R0.setAlpha((int) (f * 255.0f));
                R0.draw(canvas);
                R0.setAlpha(255);
            } else {
                R0.draw(canvas);
            }
            if (this.v7 != null) {
                TextPaint textPaint = yle.y2;
                if (E2()) {
                    i2 = yle.Na;
                } else {
                    i2 = yle.Id;
                }
                textPaint.setColor(yle.u0(i2, this.Dc));
                yle.y2.setAlpha((int) (f * 255.0f));
                wd2 wd2Var = this.Vb;
                if (wd2Var.V) {
                    if (wd2Var.W != null) {
                        canvas.save();
                        yle.y2.setAlpha((int) ((1.0d - wd2Var.N1) * 255.0d * f));
                        canvas.translate(this.y9 + ((nm.M(32.0f) - wd2Var.Y) / 2), this.z9 + nm.M(30.0f));
                        wd2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    yle.y2.setAlpha((int) (wd2Var.N1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.y9 + ((nm.M(32.0f) - this.D7) / 2), this.z9 + nm.M(30.0f));
                this.v7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final float V1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.c0) - this.j0) - this.l0;
    }

    public final boolean V2(dc7 dc7Var) {
        zhc zhcVar = dc7Var.k.fwd_from;
        if (zhcVar != null && zhcVar.saved_from_peer != null) {
            id2 id2Var = this.Eb;
            if (id2Var == null || id2Var.L()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean W(MotionEvent motionEvent) {
        byte b;
        ub7 ub7Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!F2() || this.W5.D == 16) && (((b = this.P1) != 5 && b != 1) || (ub7Var = this.O) == null || (ub7Var.l & 4) != 0)) {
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
                int V1 = (int) V1(motionEvent);
                int action = motionEvent.getAction();
                Drawable[] drawableArr = this.M2;
                if (action == 0) {
                    dc7 dc7Var = this.W5;
                    if (dc7Var.D == 16) {
                        boolean X4 = dc7Var.X4();
                        int i4 = this.Y3;
                        if (x >= i4) {
                            if (fj6.a0) {
                                M = 0;
                            } else {
                                M = this.j7 - nm.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!X4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= nm.M(i + 30) + i5 && V1 >= this.Z3 - nm.M(14.0f)) {
                                if (V1 <= nm.M(50.0f) + this.Z3) {
                                    this.f4 = true;
                                    this.O2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.Y3;
                                        if (fj6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.j7 - nm.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!X4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = nm.M(i2) + i7;
                                        Drawable[] drawableArr2 = yle.A4;
                                        int w = oq1.w(2, M3, drawableArr2[X4 ? 1 : 0]);
                                        int j = oq1.j(2, this.Z3, drawableArr2[X4 ? 1 : 0]);
                                        drawableArr[0].setBounds(w - nm.M(20.0f), j - nm.M(20.0f), nm.M(20.0f) + w, nm.M(20.0f) + j);
                                        drawableArr[0].setHotspot(x, V1);
                                        drawableArr[0].setState(this.Q2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.Y3 - nm.M(20.0f)) {
                        if (x <= nm.M(20.0f) + this.Y3 && V1 >= this.Z3 - nm.M(4.0f)) {
                            if (V1 <= nm.M(30.0f) + this.Z3) {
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
                        this.Eb.b2(this, this.Y3, this.Z3);
                        invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 2 && this.W5.D == 16 && this.f4 && (drawable = drawableArr[0]) != null) {
                    drawable.setHotspot(x, V1);
                }
            }
        }
        return false;
    }

    public final void W0(android.graphics.Canvas r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.W0(android.graphics.Canvas, float):void");
    }

    public final String W1(dc7 dc7Var) {
        if (this.H5) {
            return fj6.N0("PsaMessage_" + dc7Var.k.fwd_from.psa_type);
        }
        return fj6.M0(2131750483, null);
    }

    public final boolean W2(defpackage.dc7 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.W2(dc7):boolean");
    }

    public final void W3(float f, float f2, boolean z) {
        float f3;
        boolean z2;
        if (this.f != z) {
            this.f = z;
            N();
            if (z) {
                invalidate();
            }
        }
        dd2 dd2Var = this.X0;
        float f4 = f - dd2Var.P0;
        float measuredHeight = f2 - (getMeasuredHeight() - dd2Var.w());
        float f5 = dd2Var.R0;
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
        dd2Var.D1 = z2;
    }

    public final boolean X(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.X(android.view.MotionEvent):boolean");
    }

    public final void X0(Canvas canvas, float f, float f2, float f3) {
        this.Ke = false;
        if (p2() && G2() && this.C9 != null && f3 > 0.0f) {
            float M = nm.M(40.0f);
            float compactAvatarColumnWidth = f - getCompactAvatarColumnWidth();
            float height = ((this.C9.getHeight() / 2.0f) + f2) - nm.M(11.0f);
            this.Je.set(compactAvatarColumnWidth, height, compactAvatarColumnWidth + M, height + M);
            dd2 dd2Var = this.I7;
            float f4 = dd2Var.O0;
            float f5 = dd2Var.P0;
            float f6 = dd2Var.Q0;
            float f7 = dd2Var.R0;
            float alpha = dd2Var.getAlpha();
            boolean z = dd2Var.U0;
            dd2Var.t0(true, false);
            dd2Var.g0(compactAvatarColumnWidth, height, M, M);
            dd2Var.setAlpha(f3);
            dd2Var.g(canvas);
            dd2Var.g0(f4, f5, f6, f7);
            dd2Var.setAlpha(alpha);
            dd2Var.t0(z, false);
            this.Ke = true;
            float f8 = (M / 2.0f) + compactAvatarColumnWidth;
            if (this.Zc) {
                this.Zc = false;
                float f9 = this.bd;
                od2 od2Var = this.Q6;
                if (od2Var != null) {
                    od2Var.f.set(f8, f9, this.ad, height - nm.M(4.0f));
                    od2 od2Var2 = this.Q6;
                    RectF rectF = od2Var2.f;
                    Matrix matrix = od2Var2.j;
                    canvas.getMatrix(matrix);
                    matrix.mapRect(rectF);
                    this.Q6.g = this.Xc.getColor();
                    if (this.P6 != 511) {
                        return;
                    }
                }
                Path path = this.Yc;
                float f10 = this.ad;
                float M2 = nm.M(7.0f);
                path.rewind();
                path.moveTo(f8, height - nm.M(4.0f));
                path.lineTo(f8, f9 + M2);
                path.quadTo(f8, f9, M2 + f8, f9);
                path.lineTo(f10, f9);
                canvas.drawPath(this.Yc, this.Xc);
            }
        }
    }

    public final float X1(boolean z) {
        float f;
        tb9 tb9Var;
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
        if (!z && (tb9Var = this.u3) != null) {
            return (1.0f - tb9Var.k.f(false, 1.0f)) * f;
        }
        return f;
    }

    public final boolean X2() {
        if (this.X5 != null) {
            return this.a6;
        }
        return this.I;
    }

    public final void X3(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        xu9 xu9Var;
        wd2 wd2Var;
        zb7 zb7Var;
        dc7 dc7Var;
        this.od = i;
        this.qd = i2;
        this.rd = i3;
        this.O0 = i4;
        this.P0 = i5;
        this.td = f2;
        this.sd = f;
        this.Pb = i5;
        this.Qb = i6;
        this.Rb = i7;
        this.pd = i8;
        if ((!this.O5.isEmpty() || (this.s != null && (dc7Var = this.W5) != null && dc7Var.D == 27)) && this.Ob != f2) {
            invalidate();
        }
        this.Ob = f2;
        if (i3 != this.P0 || f != this.Q0) {
            this.Q0 = f;
            this.P0 = i3;
        }
        if (this.W5 != null && s2() && this.W5.f6()) {
            invalidate();
        }
        dc7 dc7Var2 = this.W5;
        if (dc7Var2 != null && dc7Var2.C2 != null) {
            int i11 = i - this.x0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.W5.C2.size();
                wd2Var = this.Vb;
                if (i12 >= size || ((zb7) this.W5.C2.get(i12)).s(this.W5.C2, wd2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.W5.C2.size()) {
                float s = ((zb7) this.W5.C2.get(i13)).s(this.W5.C2, wd2Var);
                float m = zb7Var.f + s + zb7Var.m(wd2Var) + zb7Var.h;
                float f3 = i11;
                if (A2(s, m, f3, i11 + i2)) {
                    if (i15 == -1) {
                        i15 = i13;
                    }
                    i14++;
                    i16 = i13;
                } else if (s > f3) {
                    break;
                }
                i13++;
            }
            if (this.H0 == i16 && this.I0 == i15 && this.J0 == i14) {
                if (this.mb != null) {
                    int i17 = 0;
                    while (true) {
                        if (i17 >= this.mb.a.size()) {
                            break;
                        }
                        in inVar = (in) this.mb.a.get(i17);
                        if (inVar != null && inVar.n) {
                            float y = (0.0f - getY()) - inVar.r;
                            float y2 = (this.h - getY()) - inVar.r;
                            Rect rect = inVar.e;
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
        dc7 dc7Var3 = this.W5;
        if (dc7Var3 != null && (xu9Var = dc7Var3.z2) != null) {
            ArrayList arrayList = xu9Var.g;
            int i18 = i - this.x0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                tt9 tt9Var = (tt9) arrayList.get(i21);
                if (tt9Var.W || tt9Var.X) {
                    float f4 = tt9Var.S;
                    float f5 = i18 + i2;
                    if (A2(f4, tt9Var.J() + f4, i18, f5)) {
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
                nd2 nd2Var = (nd2) arrayList2.get(i24);
                int i25 = nd2Var.b + this.Gb;
                if (A2(i25, i25 + nd2Var.c, this.od, i10 + this.qd)) {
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
        if (Math.abs(voiceHeaderShift - this.se) >= 0.5f) {
            this.se = voiceHeaderShift;
            invalidate();
        }
        if (this.q9) {
            if (Math.abs(this.B9 - Math.max(Math.min(nm.M(4.0f) + (-this.pd), this.z9 - nm.M(42.0f)), nm.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        bf9 bf9Var = this.R;
        int i26 = bf9Var.c;
        boolean A2 = A2(i26, i26 + bf9Var.m, this.od, i9 + this.qd);
        if (this.b5 != A2) {
            this.b5 = A2;
            invalidate();
        }
    }

    public final boolean Y(MotionEvent motionEvent) {
        go8 R1;
        id2 id2Var = this.Eb;
        if (id2Var == null) {
            R1 = null;
        } else {
            R1 = id2Var.R1();
        }
        go8 go8Var = R1;
        int i = 0;
        if (this.W5 != null) {
            dd2 dd2Var = this.X0;
            if (dd2Var.D() && go8Var != null && !this.W5.G4() && !this.W5.S2() && ((!dc7.Z4(this.W5.k) || this.N5) && !this.lc && !this.W5.V2() && ((!this.W5.i3() || dc7.H3(this.W5.k)) && !this.W5.C5()))) {
                dc7 dc7Var = this.W5;
                jza jzaVar = this.Ca;
                if (jzaVar != null) {
                    Integer num = (Integer) jzaVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return go8Var.b(motionEvent, this, dd2Var, dc7Var, i);
            }
        }
        return false;
    }

    public final void Y0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.Y0(android.graphics.Canvas):void");
    }

    public final boolean Y2() {
        if (this.X5 != null) {
            return this.Z5;
        }
        return this.H;
    }

    public final void Y3(int r22, defpackage.dc7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.Y3(int, dc7):void");
    }

    public final void Z() {
        qr8 qr8Var;
        qr8 qr8Var2;
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.g4()) {
            vd2 vd2Var = this.A2;
            if (vd2Var != null && (qr8Var2 = vd2Var.n) != null) {
                qr8Var2.c();
            }
            vd2 vd2Var2 = this.A2;
            if (vd2Var2 != null && (qr8Var = vd2Var2.m) != null) {
                qr8Var.c();
            }
        }
    }

    public final void Z0(Canvas canvas) {
        float f;
        float f2;
        pd2 pd2Var;
        Canvas canvas2;
        int i = 0;
        this.Zc = false;
        if (this.fd || this.gd) {
            ub7 ub7Var = this.O;
            if (ub7Var == null || (ub7Var.c == 0 && ub7Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                Te.setColor(compactHeaderColor);
                Ue.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                float f3 = 10.0f;
                if (this.L) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float compactHeaderTextShrink = (getCompactHeaderTextShrink() * 0.6f) + nm.M(f);
                if (p2() && this.H && !G2()) {
                    f2 = nm.M(2.0f);
                } else {
                    float O = nm.O(-0.5f);
                    if (p2()) {
                        i = nm.M(1.0f);
                    }
                    f2 = i + O;
                }
                float M = (compactHeaderTextShrink - f2) - nm.M(2.33f);
                if (this.id) {
                    if (this.L) {
                        f3 = 9.0f;
                    }
                    M = nm.M(f3) + this.jd;
                }
                float f4 = M;
                if (this.fd) {
                    pd2Var = this;
                    canvas2 = canvas;
                    pd2Var.b1(canvas2, this.cd, compactLeft, f4, compactHeaderColor);
                    f4 += nm.M(24.0f);
                } else {
                    pd2Var = this;
                    canvas2 = canvas;
                }
                if (pd2Var.gd) {
                    pd2Var.b1(canvas2, pd2Var.dd, compactLeft, f4, compactHeaderColor);
                }
            }
        }
    }

    public final String Z1(long j) {
        bxb O0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.g6;
        if (i > 0) {
            k2d b2 = mk7.w1(i2).b2(Long.valueOf(j));
            if (b2 != null) {
                return faf.r(b2);
            }
            return null;
        } else if (i < 0 && (O0 = mk7.w1(i2).O0(Long.valueOf(-j))) != null) {
            return O0.title;
        } else {
            return null;
        }
    }

    public final boolean Z2() {
        if (this.lc && this.mc) {
            return true;
        }
        return false;
    }

    public final void Z3() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (this.W5.c4()) {
            TextPaint textPaint = yle.i2;
            int i6 = yle.Qc;
            textPaint.setColor(yle.u0(i6, this.Dc));
            yle.r2.setColor(yle.u0(i6, this.Dc));
            yle.j2.setColor(yle.u0(i6, this.Dc));
            yle.k2.setColor(yle.u0(i6, this.Dc));
            yle.l2.setColor(yle.u0(i6, this.Dc));
            TextPaint textPaint2 = yle.r2;
            TextPaint textPaint3 = yle.T2;
            TextPaint textPaint4 = yle.U2;
            TextPaint textPaint5 = yle.i2;
            TextPaint textPaint6 = yle.j2;
            TextPaint textPaint7 = yle.k2;
            TextPaint textPaint8 = yle.l2;
            int u0 = yle.u0(yle.Sc, this.Dc);
            textPaint8.linkColor = u0;
            textPaint7.linkColor = u0;
            textPaint6.linkColor = u0;
            textPaint5.linkColor = u0;
            textPaint4.linkColor = u0;
            textPaint3.linkColor = u0;
            textPaint2.linkColor = u0;
        } else {
            TextPaint textPaint9 = yle.i2;
            int i7 = yle.Pc;
            textPaint9.setColor(yle.u0(i7, this.Dc));
            yle.r2.setColor(yle.u0(i7, this.Dc));
            yle.j2.setColor(yle.u0(i7, this.Dc));
            yle.k2.setColor(yle.u0(i7, this.Dc));
            yle.l2.setColor(yle.u0(i7, this.Dc));
            TextPaint textPaint10 = yle.r2;
            TextPaint textPaint11 = yle.T2;
            TextPaint textPaint12 = yle.U2;
            TextPaint textPaint13 = yle.i2;
            TextPaint textPaint14 = yle.j2;
            TextPaint textPaint15 = yle.k2;
            TextPaint textPaint16 = yle.l2;
            int u02 = yle.u0(yle.Rc, this.Dc);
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
            ed2 ed2Var = this.J4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.W5.c4()) {
                        int u03 = yle.u0(yle.hc, this.Dc);
                        int u04 = yle.u0(yle.ic, this.Dc);
                        int i8 = yle.kc;
                        ed2Var.f(u03, u04, yle.u0(i8, this.Dc), yle.u0(i8, this.Dc), yle.u0(yle.jc, this.Dc));
                    } else if (this.U1 && this.w8 != null) {
                        int b2 = yle.b(yle.u0(yle.fe, this.Dc), this.w8.h());
                        int b3 = yle.b(yle.u0(yle.ge, this.Dc), this.w8.h());
                        int i9 = yle.ie;
                        ed2Var.f(b2, b3, yle.b(yle.u0(i9, this.Dc), this.w8.h()), yle.b(yle.u0(i9, this.Dc), this.w8.h()), yle.b(yle.u0(yle.he, this.Dc), this.w8.h()));
                    } else {
                        int u05 = yle.u0(yle.fe, this.Dc);
                        int u06 = yle.u0(yle.ge, this.Dc);
                        int i10 = yle.ie;
                        ed2Var.f(u05, u06, yle.u0(i10, this.Dc), yle.u0(i10, this.Dc), yle.u0(yle.he, this.Dc));
                    }
                }
            } else {
                boolean c4 = this.W5.c4();
                z8a z8aVar = this.K4;
                if (c4) {
                    z8aVar.e(yle.u0(yle.lc, this.Dc), yle.u0(yle.nc, this.Dc), yle.u0(yle.mc, this.Dc));
                    int u07 = yle.u0(yle.hc, this.Dc);
                    int u08 = yle.u0(yle.ic, this.Dc);
                    int i11 = yle.kc;
                    ed2Var.f(u07, u08, yle.u0(i11, this.Dc), yle.u0(i11, this.Dc), yle.u0(yle.jc, this.Dc));
                } else if (this.U1 && this.w8 != null) {
                    z8aVar.e(yle.b(yle.u0(yle.je, this.Dc), this.w8.h()), yle.b(yle.u0(yle.le, this.Dc), this.w8.h()), yle.b(yle.u0(yle.ke, this.Dc), this.w8.h()));
                    int b4 = yle.b(yle.u0(yle.fe, this.Dc), this.w8.h());
                    int b5 = yle.b(yle.u0(yle.ge, this.Dc), this.w8.h());
                    int i12 = yle.ie;
                    ed2Var.f(b4, b5, yle.b(yle.u0(i12, this.Dc), this.w8.h()), yle.b(yle.u0(i12, this.Dc), this.w8.h()), yle.b(yle.u0(yle.he, this.Dc), this.w8.h()));
                } else if (E2()) {
                    int u09 = yle.u0(yle.je, this.Dc);
                    z8aVar.e(u09, yle.u0(yle.le, this.Dc), yle.q1(2.2f, u09));
                    int u010 = yle.u0(yle.fe, this.Dc);
                    int u011 = yle.u0(yle.ge, this.Dc);
                    int i13 = yle.ie;
                    ed2Var.f(u010, u011, yle.u0(i13, this.Dc), yle.u0(i13, this.Dc), yle.u0(yle.he, this.Dc));
                } else {
                    z8aVar.e(yle.u0(yle.je, this.Dc), yle.u0(yle.le, this.Dc), yle.u0(yle.ke, this.Dc));
                    int u012 = yle.u0(yle.fe, this.Dc);
                    int u013 = yle.u0(yle.ge, this.Dc);
                    int i14 = yle.ie;
                    ed2Var.f(u012, u013, yle.u0(i14, this.Dc), yle.u0(i14, this.Dc), yle.u0(yle.he, this.Dc));
                }
            }
        }
        dc7 dc7Var = this.W5;
        if (dc7Var.D == 5) {
            TextPaint textPaint17 = yle.N2;
            if (E2()) {
                if (this.W5.c4()) {
                    i4 = yle.dc;
                } else {
                    i4 = yle.Yd;
                }
            } else {
                i4 = yle.Tc;
            }
            int u014 = yle.u0(i4, this.Dc);
            boolean M2 = M2();
            dc7 dc7Var2 = this.W5;
            if (M2) {
                if (dc7Var2.c4()) {
                    i5 = yle.Yb;
                } else {
                    i5 = yle.Zd;
                }
            } else if (dc7Var2.c4()) {
                i5 = yle.dc;
            } else {
                i5 = yle.Yd;
            }
            textPaint17.setColor(so2.f(getVideoTranscriptionProgress(), u014, yle.u0(i5, this.Dc)));
        } else if (this.I6) {
            if (dc7Var.f6()) {
                TextPaint textPaint18 = yle.N2;
                if (F2()) {
                    i3 = yle.za;
                } else {
                    i3 = yle.Tc;
                }
                textPaint18.setColor(yle.u0(i3, this.Dc));
                return;
            }
            yle.N2.setColor(yle.u0(yle.Vd, this.Dc));
        } else if (dc7Var.c4()) {
            TextPaint textPaint19 = yle.N2;
            if (M2()) {
                i2 = yle.Yb;
            } else {
                i2 = yle.dc;
            }
            textPaint19.setColor(yle.u0(i2, this.Dc));
        } else {
            TextPaint textPaint20 = yle.N2;
            if (M2()) {
                i = yle.Zd;
            } else {
                i = yle.Yd;
            }
            textPaint20.setColor(yle.u0(i, this.Dc));
        }
    }

    @Override
    public final boolean a() {
        xb7 xb7Var = this.N;
        if ((xb7Var == null || !xb7Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final void a0(boolean z) {
        dc7 dc7Var;
        boolean z2;
        dc7 dc7Var2;
        byte[] bArr;
        vd2 vd2Var = this.A2;
        if (vd2Var != null && vd2Var.k != null && (dc7Var = this.W5) != null && dc7Var.g4()) {
            TLRPC.MessageMedia r1 = dc7.r1(this.W5);
            boolean z3 = false;
            if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) r1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            es8 es8Var = this.A2.k;
            if (z2) {
                oha B = oha.B(this.g6);
                if (this.W5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + dc7Var2.I1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            fo0 fo0Var = es8Var.f;
            if (fo0Var.f != z3) {
                fo0Var.a(z3, z);
            }
        }
    }

    public final float a2(boolean z) {
        int compactAvatarColumnDp;
        i63 i63Var;
        float f = this.ye;
        dc7 dc7Var = this.W5;
        if (dc7Var != null && !dc7Var.c4()) {
            if (z) {
                if (!this.q1) {
                    if (this.r1) {
                        i63Var = i63.i;
                    }
                } else {
                    i63Var = i63.g;
                }
                this.u1 = (int) Math.ceil(i63Var.getInterpolation(this.s1) * nm.M(35.0f));
                if (this.W5.D == 36) {
                    if (nm.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
                        this.u1 = 0;
                    }
                }
            }
            f += this.u1;
            if (E2()) {
                return f + getCompactSideMenuShift();
            }
            if (this.f7 && this.O != null) {
                if (q3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                return (nm.M(71 - compactAvatarColumnDp) * this.h7) + f;
            }
        }
        return f;
    }

    public final boolean a3() {
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.g5()) {
            return false;
        }
        return true;
    }

    public final boolean a4() {
        xb7 xb7Var;
        dc7 dc7Var = this.W5;
        if (dc7Var != null && !dc7Var.t1 && !dc7Var.E4()) {
            ub7 ub7Var = this.O;
            if ((ub7Var == null || ((xb7Var = this.N) != null && xb7Var.i && (ub7Var.l & 8) == 0)) && !this.Vb.x0) {
                if (!this.x || !dc7.f5(this.W5.k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void b(boolean z, boolean z2) {
        this.kb = z;
        if (z) {
            this.lb = z2;
        } else {
            this.lb = false;
        }
    }

    public final boolean b0(MotionEvent motionEvent) {
        id2 id2Var;
        if (!this.t9) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 1 && action != 3) {
            if (action == 2 && (id2Var = this.Eb) != null) {
                id2Var.j1(this, motionEvent.getX(), V1(motionEvent));
                return true;
            }
        } else {
            this.t9 = false;
            id2 id2Var2 = this.Eb;
            if (id2Var2 != null) {
                motionEvent.getX();
                V1(motionEvent);
                id2Var2.e1(this);
            }
        }
        return true;
    }

    public final void b1(Canvas canvas, jd2 jd2Var, float f, float f2, int i) {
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
        float lineLeft;
        StaticLayout staticLayout3;
        Paint.FontMetricsInt fontMetricsInt;
        int i3;
        Layout layout;
        float f6;
        od2 od2Var;
        boolean z2;
        StaticLayout staticLayout4;
        float f7 = f2;
        int M2 = nm.M(16.0f);
        boolean z3 = jd2Var.a;
        ImageReceiver imageReceiver = jd2Var.b;
        RectF rectF2 = jd2Var.d;
        if (!z3 && !this.id && p2() && G2() && this.C9 != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f7 -= nm.M(1.0f);
            f4 = 4.0f;
            f3 = 1.0f;
            float f8 = M2;
            rectF2.set(f - nm.M(4.0f), f7, (((f - nm.M(4.0f)) + jd2Var.q) - f8) - nm.M(6.0f), f8 + f7);
        } else {
            f3 = 1.0f;
            f4 = 4.0f;
            rectF2.set(f, f7, jd2Var.q + f, M2 + f7);
        }
        if (jd2Var.i != null && (staticLayout4 = jd2Var.h) != null) {
            rectF2.bottom += staticLayout4.getLineBaseline(1) - staticLayout4.getLineBaseline(0);
        }
        canvas.save();
        float a = jd2Var.e.a(0.02f);
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        if (!z3) {
            i2 = i;
        } else {
            i2 = jd2Var.p;
            if (i2 == 0) {
                i2 = yle.u0(yle.h8, this.Dc);
            }
        }
        if (this.Q6 != null) {
            q1 = yle.q1(0.15f, i);
        } else if (z3) {
            if (L2()) {
                f5 = 0.16f;
            } else {
                f5 = 0.11f;
            }
            q1 = yle.q1(f5, i2);
        } else {
            q1 = yle.q1(0.83f, yle.u0(yle.sd, this.Dc));
        }
        qw9 qw9Var = jd2Var.s;
        if (qw9Var == null) {
            jd2Var.t = q1;
            qw9 W = yle.W(q1, 12, 12);
            jd2Var.s = W;
            W.setCallback(this);
        } else if (jd2Var.t != q1) {
            jd2Var.t = q1;
            yle.G1(qw9Var, q1, true);
        }
        jd2Var.s.setBounds((int) (rectF2.left - nm.M(8.0f)), (int) (rectF2.top - nm.M(f4)), (int) (rectF2.right + nm.M(8.0f)), (int) (rectF2.bottom + nm.M(f4)));
        if (z3 || p3(2)) {
            jd2Var.s.draw(canvas);
        }
        if (!z3 && p3(2)) {
            id2 id2Var = this.Eb;
            if (id2Var != null && id2Var.p1(this, 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1(canvas, jd2Var, i, z2);
        }
        Drawable drawable = this.ld;
        if (drawable == null) {
            drawable = getContext().getResources().getDrawable(2131232347).mutate();
            this.ld = drawable;
        }
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(i2, mode));
        int intrinsicWidth = this.ld.getIntrinsicWidth();
        float f9 = M2;
        float f10 = f9 / 2.0f;
        float f11 = f + f10;
        int i4 = (int) (f11 - (intrinsicWidth / 2.0f));
        int i5 = (int) (((M2 - intrinsicHeight) / 2.0f) + f7);
        int i6 = i4 + intrinsicWidth;
        boolean z4 = z;
        int intrinsicHeight2 = i5 + this.ld.getIntrinsicHeight();
        this.ld.setBounds(i4, i5, i6, intrinsicHeight2);
        if (!z3 && (od2Var = this.Q6) != null) {
            od2Var.a.set(rectF2);
            od2 od2Var2 = this.Q6;
            rectF = rectF2;
            RectF rectF3 = od2Var2.a;
            Matrix matrix = od2Var2.j;
            canvas.getMatrix(matrix);
            matrix.mapRect(rectF3);
            if (!z4) {
                this.Q6.d.set(i4, i5, i6, intrinsicHeight2);
                od2 od2Var3 = this.Q6;
                RectF rectF4 = od2Var3.d;
                Matrix matrix2 = od2Var3.j;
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
            if (p3(16) && !z4) {
                this.ld.draw(canvas);
            }
        } else {
            Drawable drawable2 = this.Wc;
            if (drawable2 == null) {
                drawable2 = getContext().getResources().getDrawable(2131231118).mutate();
                this.Wc = drawable2;
            }
            drawable2.setColorFilter(new PorterDuffColorFilter(i2, mode));
            int M3 = nm.M(15.0f);
            int i7 = (int) (f11 - (M3 / 2.0f));
            int i8 = (int) (((M2 - M3) / 2.0f) + f7);
            this.Wc.setBounds(i7, i8, i7 + M3, M3 + i8);
            this.Wc.draw(canvas);
        }
        canvas.restore();
        if (z4) {
            float f13 = f7 + f10;
            if (this.Xc == null) {
                Paint paint = new Paint(1);
                this.Xc = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.Xc.setStrokeCap(Paint.Cap.ROUND);
                this.Xc.setStrokeJoin(Paint.Join.ROUND);
            }
            this.Xc.setStrokeWidth(nm.M(2.0f));
            boolean L2 = L2();
            Paint paint2 = this.Xc;
            int u0 = yle.u0(yle.z6, this.Dc);
            if (L2) {
                f6 = 0.45f;
            } else {
                f6 = 0.35f;
            }
            paint2.setColor(yle.q1(f6, u0));
            this.Zc = true;
            this.ad = f - nm.M(f4);
            this.bd = f13;
        }
        if (z4) {
            M = f;
        } else {
            M = f + f9 + nm.M(1.0f);
        }
        StaticLayout staticLayout5 = jd2Var.f;
        if (staticLayout5 != null) {
            staticLayout5.getPaint().setColor(i2);
            a1(canvas, jd2Var.f, M, f7);
            M += nm.M(f4) + T1(jd2Var.f);
        }
        if (jd2Var.o) {
            imageReceiver.g0(M, f7, f9, f9);
            imageReceiver.setAlpha(1.0f);
            if (z3 || p3(4)) {
                imageReceiver.g(canvas);
            }
            M += nm.M(f4) + M2;
        }
        if (jd2Var.g != null) {
            centerX = (T1(staticLayout) / 2.0f) + M;
        } else {
            centerX = rectF.centerX();
        }
        jd2Var.r = centerX;
        StaticLayout staticLayout6 = jd2Var.g;
        if (staticLayout6 != null) {
            if (z3) {
                staticLayout6.getPaint().setColor(i2);
            } else if (jd2Var.p != 0) {
                staticLayout6.getPaint().setColor(jd2Var.p);
            }
            if (!z3 && this.Q6 != null) {
                float height = ((M2 - jd2Var.g.getHeight()) / 2.0f) + f7;
                this.Q6.b.set(M, height, jd2Var.g.getLineWidth(0) + M, jd2Var.g.getHeight() + height);
                od2 od2Var4 = this.Q6;
                RectF rectF5 = od2Var4.b;
                Matrix matrix3 = od2Var4.j;
                canvas.getMatrix(matrix3);
                matrix3.mapRect(rectF5);
                this.Q6.h = jd2Var.g;
            }
            if (z3 || p3(4)) {
                a1(canvas, jd2Var.g, M, f7);
            }
            if (z3 || jd2Var.p != 0) {
                jd2Var.g.getPaint().setColor(i);
            }
            M += nm.M(f4) + T1(jd2Var.g);
        }
        if (jd2Var.h != null) {
            if (!z3 && this.Q6 != null) {
                float height2 = ((M2 - staticLayout2.getHeight()) / 2.0f) + f7;
                this.Q6.c.set(M, height2, jd2Var.h.getLineWidth(0) + M, jd2Var.h.getHeight() + height2);
                od2 od2Var5 = this.Q6;
                RectF rectF6 = od2Var5.c;
                Matrix matrix4 = od2Var5.j;
                canvas.getMatrix(matrix4);
                matrix4.mapRect(rectF6);
            }
            canvas.save();
            if (jd2Var.j) {
                lineLeft = jd2Var.l;
            } else {
                lineLeft = jd2Var.h.getLineLeft(0);
            }
            canvas.translate(M - lineLeft, (((((M2 - fontMetricsInt.descent) + i3) / 2.0f) - jd2Var.h.getPaint().getFontMetricsInt().ascent) - staticLayout3.getLineBaseline(0)) + f7);
            if (z3) {
                int color = jd2Var.h.getPaint().getColor();
                jd2Var.h.getPaint().setColor(i2);
                jd2Var.h.draw(canvas);
                jd2Var.h.getPaint().setColor(color);
            } else if (p3(8)) {
                jd2Var.h.getPaint().setColor(i);
                boolean z5 = jd2Var.j;
                AtomicReference atomicReference = this.md;
                ArrayList arrayList = this.Gc;
                if (z5 && jd2Var.h != null && jd2Var.m != null && !arrayList.isEmpty() && ((layout = (Layout) atomicReference.get()) == null || !layout.getText().toString().equals(jd2Var.h.getText().toString()) || layout.getWidth() != jd2Var.h.getWidth() || layout.getHeight() != jd2Var.h.getHeight())) {
                    CharSequence text = jd2Var.h.getText();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        int i9 = 0;
                        pke[] pkeVarArr = (pke[]) spanned.getSpans(0, spanned.length(), pke.class);
                        int length = pkeVarArr.length;
                        int i10 = 0;
                        while (i10 < length) {
                            pke pkeVar = pkeVarArr[i10];
                            if (pkeVar.b()) {
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i9), spanned.getSpanStart(pkeVar), spanned.getSpanEnd(pkeVar), spanned.getSpanFlags(pkeVar));
                                spannableStringBuilder.removeSpan(pkeVar);
                            }
                            i10++;
                            i9 = 0;
                        }
                    }
                    atomicReference.set(w(spannableStringBuilder, jd2Var.h.getPaint(), jd2Var.h.getWidth(), jd2Var.m, jd2Var.n));
                }
                kza.g(this, this.q0, i, -nm.M(2.0f), atomicReference, 0, jd2Var.h, arrayList, canvas, false);
                nn.drawAnimatedEmojis(canvas, jd2Var.h, this.nb, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, R1(2, i));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final ImageReceiver b2(int i) {
        TLRPC.PollAnswer pollAnswer;
        qr8 qr8Var;
        qr8 qr8Var2;
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.D == 17) {
            if (i == -2) {
                vd2 vd2Var = this.A2;
                if (vd2Var != null && (qr8Var2 = vd2Var.m) != null) {
                    return qr8Var2.b;
                }
                return null;
            } else if (i == -3) {
                vd2 vd2Var2 = this.A2;
                if (vd2Var2 != null && (qr8Var = vd2Var2.n) != null) {
                    return qr8Var.b;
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
                        nd2 nd2Var = (nd2) obj;
                        or8 or8Var = nd2Var.x;
                        if (or8Var != null && (pollAnswer = nd2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return or8Var.c;
                        }
                    }
                }
            }
        }
        xj5 xj5Var = this.d6;
        if (xj5Var != null) {
            ArrayList arrayList2 = xj5Var.c;
            vj5 vj5Var = xj5Var.b;
            if (vj5Var != null && i >= 0 && i < vj5Var.a.size()) {
                whc whcVar = (whc) xj5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((wj5) arrayList2.get(i3)).J == whcVar) {
                        return ((wj5) arrayList2.get(i3)).f;
                    }
                }
                return null;
            }
            return null;
        }
        return this.X0;
    }

    public final boolean b3() {
        dc7 dc7Var;
        if (this.g7 && (dc7Var = this.W5) != null && !dc7Var.c4() && this.O == null && !E2()) {
            return true;
        }
        return false;
    }

    public final boolean b4() {
        if (!F2()) {
            if ((this.N == null || (this.O.l & 4) != 0) && !this.U1) {
                dc7 dc7Var = this.W5;
                if (dc7Var != null) {
                    if (!dc7Var.k2 && !dc7Var.E4()) {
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

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        id2 id2Var = this.Eb;
        if (id2Var != null) {
            id2Var.d1(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0(MotionEvent motionEvent) {
        jd2 jd2Var;
        jd2 jd2Var2;
        jd2 jd2Var3;
        jd2 jd2Var4;
        id2 id2Var;
        int i;
        pd2 pd2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.fd && !this.gd) {
            if (this.Y7 != null && (id2Var = this.Eb) != null && id2Var.a0()) {
                float x = motionEvent.getX();
                float V1 = V1(motionEvent);
                boolean f6 = this.W5.f6();
                int i2 = this.c8;
                if (f6) {
                    i = Math.max(this.f8, this.h8) + i2;
                } else {
                    i = this.W6 + i2;
                }
                if (motionEvent.getAction() == 0) {
                    if (x >= this.c8 && x <= i) {
                        float f = this.d8;
                        if (V1 >= f && V1 <= f + this.e8) {
                            this.m8 = true;
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.q8 = x;
                            this.r8 = getY() + V1;
                            qw9 qw9Var = this.wb;
                            if (qw9Var != null) {
                                qw9Var.setHotspot(x, V1);
                                this.n8 = false;
                                this.o8 = true;
                                postDelayed(new xc2(this, (byte) 4), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            m61 m61Var = this.rb;
                            if (m61Var != null) {
                                m61Var.c(true);
                                this.ub = x;
                                this.vb = V1;
                            }
                            t();
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1) {
                        if (this.m8) {
                            m();
                            this.m8 = false;
                            qw9 qw9Var2 = this.wb;
                            if (qw9Var2 != null) {
                                if (!this.n8) {
                                    qw9Var2.setState(new int[]{16842919, 16842910});
                                    post(new xc2(this, (byte) 5));
                                } else {
                                    qw9Var2.setState(new int[0]);
                                }
                                this.n8 = false;
                                this.o8 = false;
                                invalidate();
                            }
                            m61 m61Var2 = this.rb;
                            if (m61Var2 != null) {
                                m61Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.jb;
                            id2 id2Var2 = this.Eb;
                            if (z) {
                                if (id2Var2 != null) {
                                    bxb bxbVar = this.gb;
                                    if (bxbVar != null) {
                                        id2Var2.b0(this, bxbVar, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                                        pd2Var = this;
                                    } else {
                                        pd2Var = this;
                                        k2d k2dVar = pd2Var.eb;
                                        if (k2dVar != null) {
                                            id2Var2.W1(pd2Var, k2dVar, pd2Var.k1, pd2Var.l1);
                                        } else if (pd2Var.hb != null) {
                                            id2Var2.Y0(pd2Var);
                                        }
                                    }
                                }
                            } else {
                                pd2Var = this;
                                if (id2Var2 != null && (pd2Var.W5.N2() || pd2Var.W5.s4() || pd2Var.U7 || ((message = pd2Var.W5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    pd2Var.Eb.H(pd2Var, pd2Var.W5.S1(), x, V1, false);
                                }
                            }
                        }
                    } else {
                        pd2Var = this;
                        if (motionEvent.getAction() == 3) {
                            pd2Var.m8 = false;
                            pd2Var.n8 = false;
                            qw9 qw9Var3 = pd2Var.wb;
                            if (qw9Var3 != null) {
                                qw9Var3.setState(new int[0]);
                            }
                            pd2Var.invalidate();
                            m61 m61Var3 = pd2Var.rb;
                            if (m61Var3 != null) {
                                m61Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= pd2Var.c8 && x <= i) {
                                float f2 = pd2Var.d8;
                                if (V1 >= f2 && V1 <= f2 + pd2Var.e8) {
                                    if (pd2Var.wb != null && pd2Var.o8) {
                                        if (Math.sqrt(Math.pow((pd2Var.getY() + V1) - pd2Var.r8, 2.0d) + Math.pow(x - pd2Var.q8, 2.0d)) > 0.75d) {
                                            pd2Var.o8 = false;
                                        }
                                    }
                                }
                            }
                            pd2Var.m8 = false;
                            pd2Var.n8 = false;
                            pd2Var.o8 = false;
                            qw9 qw9Var4 = pd2Var.wb;
                            if (qw9Var4 != null) {
                                qw9Var4.setState(new int[0]);
                            }
                            pd2Var.invalidate();
                            m61 m61Var4 = pd2Var.rb;
                            if (m61Var4 != null) {
                                m61Var4.c(false);
                            }
                        }
                    }
                    return pd2Var.m8;
                }
                pd2Var = this;
                return pd2Var.m8;
            }
        } else {
            float x2 = motionEvent.getX();
            float V12 = V1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.Eb != null) {
                    if (this.fd && (jd2Var4 = this.cd) != null && R2(jd2Var4, x2, V12)) {
                        jd2Var2 = this.cd;
                    } else if (this.gd && (jd2Var3 = this.dd) != null && R2(jd2Var3, x2, V12)) {
                        jd2Var2 = this.dd;
                    } else {
                        jd2Var2 = null;
                    }
                    if (jd2Var2 != null && (jd2Var2.a || this.Eb.a0())) {
                        this.kd = jd2Var2;
                        jd2Var2.e.c(true);
                        qw9 qw9Var5 = jd2Var2.s;
                        if (qw9Var5 != null) {
                            qw9Var5.setHotspot(x2, V12);
                            jd2Var2.s.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        t();
                        return true;
                    }
                }
            } else if (action == 1) {
                jd2 jd2Var5 = this.kd;
                if (jd2Var5 != null) {
                    m();
                    v3();
                    playSoundEffect(0);
                    if (jd2Var5.a) {
                        bxb bxbVar2 = this.gb;
                        if (bxbVar2 != null) {
                            this.Eb.b0(this, bxbVar2, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                            return true;
                        }
                        k2d k2dVar2 = this.eb;
                        id2 id2Var3 = this.Eb;
                        if (k2dVar2 != null) {
                            id2Var3.W1(this, k2dVar2, this.k1, this.l1);
                            return true;
                        }
                        id2Var3.Y0(this);
                        return true;
                    }
                    this.Eb.H(this, this.W5.S1(), x2, V12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    v3();
                } else if (action == 2 && (jd2Var = this.kd) != null && !R2(jd2Var, x2, V12)) {
                    m();
                    v3();
                }
                if (this.kd != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c1(Canvas canvas, jd2 jd2Var, int i, boolean z) {
        uh6 uh6Var;
        uh6 uh6Var2;
        uh6 uh6Var3;
        if (!z) {
            if (jd2Var.v && (uh6Var3 = jd2Var.u) != null) {
                uh6Var3.a();
            }
        } else if (!jd2Var.v && (uh6Var = jd2Var.u) != null) {
            uh6Var.c = -1L;
            uh6Var.b = -1L;
        }
        jd2Var.v = z;
        float[] fArr = jd2Var.w;
        RectF rectF = jd2Var.d;
        if (!z && ((uh6Var2 = jd2Var.u) == null || !uh6Var2.d())) {
            uh6 uh6Var4 = jd2Var.u;
            if (uh6Var4 != null) {
                uh6Var4.b = -1L;
                return;
            }
            return;
        }
        uh6 uh6Var5 = jd2Var.u;
        if (uh6Var5 == null) {
            uh6Var5 = new uh6();
            jd2Var.u = uh6Var5;
            uh6Var5.D = true;
            uh6Var5.t = 3.5f;
            uh6Var5.u = 0.5f;
        }
        uh6Var5.g(yle.q1(0.1f, i), yle.q1(0.3f, i), yle.q1(0.3f, i), yle.q1(1.25f, i));
        Arrays.fill(fArr, nm.M(12.0f));
        RectF rectF2 = nm.P;
        rectF2.set(rectF.left - nm.M(6.0f), rectF.top - nm.M(4.0f), rectF.right + nm.M(6.0f), rectF.bottom + nm.M(4.0f));
        jd2Var.u.e(rectF2);
        jd2Var.u.i(fArr);
        jd2Var.u.x.setStrokeWidth(nm.M(1.0f));
        jd2Var.u.draw(canvas);
        invalidate();
    }

    public final float c2(int i) {
        nd2 nd2Var;
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                int i2 = ((nd2) arrayList.get(i)).b;
                int i3 = this.Gb;
                float f = i2 + i3;
                wd2 wd2Var = this.Vb;
                if (wd2Var.w2) {
                    float f2 = wd2Var.N1;
                    f += ((1.0f - f2) * wd2Var.x2) + (i3 * f2);
                    if (this.W5.D5()) {
                        f -= this.Gb;
                    }
                }
                if (wd2Var.x0) {
                    f += wd2Var.k0;
                }
                return f + nd2Var.c + nm.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final boolean c4() {
        dc7 dc7Var;
        dc7 dc7Var2;
        byte b = this.ic;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!E2()) {
            if (!D4() && ((!this.I6 || ((this.s3 != null && !this.z1) || (!this.R.p && ((dc7Var2 = this.W5) == null || (!dc7Var2.Y2() && !this.W5.u4()))))) && ((dc7Var = this.W5) == null || dc7Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    @Override
    public final void computeScroll() {
        super.computeScroll();
        cl1 cl1Var = this.s;
        if (cl1Var != null) {
            cl1Var.b();
        }
    }

    @Override
    public final void d(RectF rectF) {
        RectF rectF2 = this.Be;
        if (rectF2 != null) {
            rectF.set(rectF2);
        } else {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public final boolean d0(MotionEvent motionEvent) {
        dc7 dc7Var = this.W5;
        if (dc7Var == null || dc7Var.z2 == null || dc7Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.l0 + this.x0;
        motionEvent.offsetLocation(-this.r0, -topicSeparatorTopPadding);
        xu9 xu9Var = this.W5.z2;
        id2 id2Var = this.Eb;
        xu9Var.E = this;
        xu9Var.F = id2Var;
        boolean L = xu9Var.L(motionEvent);
        motionEvent.offsetLocation(this.r0, topicSeparatorTopPadding);
        return L;
    }

    public final void d1(Canvas canvas, float f) {
        float f2;
        Paint paint;
        if (E2()) {
            f2 = Math.max(0.0f, f);
        } else {
            f2 = 0.0f;
        }
        this.Pe = f2;
        if (E2() && this.W5 != null && f > 0.0f) {
            if (this.Fe == null) {
                this.Fe = new Paint(1);
            }
            RectF rectF = nm.P;
            rectF.set(0.0f, getPaddingTop() - getCompactMessageSpacing(), getMeasuredWidth(), getMeasuredHeight());
            this.Fe.setColor(so2.l(yle.q1(0.83f, yle.u0(yle.sd, this.Dc)), yle.u0(yle.oa, this.Dc)));
            this.Fe.setAlpha((int) (paint.getAlpha() * f));
            canvas.drawRect(rectF, this.Fe);
        }
    }

    public final float d2(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                int i2 = ((nd2) arrayList.get(i)).b;
                int i3 = this.Gb;
                float f = i2 + i3;
                wd2 wd2Var = this.Vb;
                if (wd2Var.w2) {
                    float f2 = wd2Var.N1;
                    f += ((1.0f - f2) * wd2Var.x2) + (i3 * f2);
                    if (this.W5.D5()) {
                        f -= this.Gb;
                    }
                }
                if (wd2Var.x0) {
                    f += wd2Var.k0;
                }
                return f - nm.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final boolean d3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.d3():boolean");
    }

    public final void d4(int i, boolean z, boolean z2) {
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
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dc7 dc7Var;
        if (i == ex7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == ex7.n1) {
            setSpoilersSuppressed(true);
        } else if (i == ex7.G0) {
            k2d k2dVar = this.Va;
            if (k2dVar != null && k2dVar.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.W5);
            }
        } else if (i == ex7.r4) {
            invalidate();
        } else if (i == ex7.Z2 && (dc7Var = this.W5) != null) {
            TLRPC.MessageMedia messageMedia = dc7Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                O3(dc7Var, this.N, this.I, this.H, this.J);
            }
        }
    }

    @Override
    public final void e(Canvas canvas, float f) {
        if (this.Be == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.Ce.rewind();
        this.Ce.addRoundRect(this.Be, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.Ce);
        if (M0()) {
            canvas.save();
            canvas.translate(0.0f, getPaddingTop());
            N0(canvas, true, false);
            canvas.restore();
        }
        draw(canvas);
        canvas.restore();
    }

    public final boolean e0(int i, MotionEvent motionEvent) {
        int i2;
        kza kzaVar;
        int i3;
        int i4;
        ac7 ac7Var;
        ac7 ac7Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        xb7 xb7Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.W5.L2() && (xb7Var = this.N) != null && !xb7Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof pd2) {
                        pd2 pd2Var = (pd2) childAt;
                        xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
                        ub7 currentPosition = pd2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.N.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && pd2Var != this) {
                                motionEvent.offsetLocation(getLeft() - pd2Var.getLeft(), getTop() - pd2Var.getTop());
                                boolean e0 = pd2Var.e0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - pd2Var.getLeft()), -(getTop() - pd2Var.getTop()));
                                return e0;
                            }
                        }
                    }
                }
            }
            if (!this.V5) {
                int x = (int) motionEvent.getX();
                int V1 = (int) V1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                wd2 wd2Var = this.Vb;
                if (actionMasked == 0) {
                    int i11 = this.r0;
                    if (x >= i11 && V1 >= (i7 = this.x0)) {
                        dc7 dc7Var = this.W5;
                        if (x <= i11 + dc7Var.w2 && V1 <= dc7Var.m6(wd2Var) + i7) {
                            ArrayList arrayList = this.W5.C2;
                            for (int i12 = 0; i12 < arrayList.size() && ((zb7) arrayList.get(i12)).s(this.W5.C2, wd2Var) <= V1; i12++) {
                                zb7 zb7Var = (zb7) arrayList.get(i12);
                                if (zb7Var.o()) {
                                    i8 = (int) this.W5.y2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = zb7Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    kza kzaVar2 = (kza) obj;
                                    boolean z2 = z;
                                    if (kzaVar2.getBounds().contains((x - this.r0) + i8, (int) ((V1 - this.x0) - zb7Var.s(this.W5.C2, wd2Var)))) {
                                        this.U5 = kzaVar2;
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
                            float f3 = V1;
                            float f4 = this.z3;
                            if (f3 >= f4 && f <= f2 + ac7Var.c && f3 <= f4 + ac7Var.c(wd2Var)) {
                                ArrayList arrayList3 = this.s3.f;
                                for (int i14 = 0; i14 < arrayList3.size() && ((zb7) arrayList3.get(i14)).s(this.s3.f, wd2Var) <= f3; i14++) {
                                    zb7 zb7Var2 = (zb7) arrayList3.get(i14);
                                    if (zb7Var2.o()) {
                                        i6 = (int) this.s3.e;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = zb7Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        kza kzaVar3 = (kza) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (kzaVar3.getBounds().contains((int) ((f - this.y3) + i6), (int) ((f3 - this.z3) - zb7Var2.s(this.s3.f, wd2Var)))) {
                                            this.U5 = kzaVar3;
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
                            float f8 = V1;
                            float f9 = this.B5;
                            if (f8 > f9 && f6 <= f7 + ac7Var2.c && f8 <= f9 + ac7Var2.c(wd2Var)) {
                                ArrayList arrayList6 = this.w3.f;
                                for (int i16 = 0; i16 < arrayList6.size() && ((zb7) arrayList6.get(i16)).s(this.w3.f, wd2Var) <= f8; i16++) {
                                    zb7 zb7Var3 = (zb7) arrayList6.get(i16);
                                    if (zb7Var3.o()) {
                                        i5 = (int) this.w3.e;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = zb7Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        kza kzaVar4 = (kza) obj3;
                                        if (kzaVar4.getBounds().contains((int) ((f6 - this.A5) + i5), (int) ((f8 - this.B5) - zb7Var3.s(this.w3.f, wd2Var)))) {
                                            this.U5 = kzaVar4;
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
                    this.Ic.rewind();
                    ac7 ac7Var3 = this.w3;
                    if (ac7Var3 != null) {
                        ArrayList arrayList8 = ac7Var3.f;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            zb7 zb7Var4 = (zb7) obj4;
                            ArrayList arrayList9 = zb7Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((kza) obj5).getBounds();
                                this.Ic.addRect(bounds.left, zb7Var4.s(this.w3.f, wd2Var) + bounds.top, bounds.right, zb7Var4.s(this.w3.f, wd2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    ac7 ac7Var4 = this.s3;
                    if (ac7Var4 != null) {
                        ArrayList arrayList10 = ac7Var4.f;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            zb7 zb7Var5 = (zb7) obj6;
                            ArrayList arrayList11 = zb7Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((kza) obj7).getBounds();
                                this.Ic.addRect(bounds2.left, zb7Var5.s(this.s3.f, wd2Var) + bounds2.top, bounds2.right, zb7Var5.s(this.s3.f, wd2Var) + bounds2.bottom, Path.Direction.CW);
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
                                zb7 zb7Var6 = (zb7) obj8;
                                ArrayList arrayList13 = zb7Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((kza) obj9).getBounds();
                                    this.Ic.addRect(bounds3.left, zb7Var6.s(this.W5.C2, wd2Var) + bounds3.top, bounds3.right, zb7Var6.s(this.W5.C2, wd2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.Ic;
                    RectF rectF = this.i4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.V5 = true;
                    this.U5.q = new xc2(this, (byte) 11);
                    ac7 ac7Var5 = this.w3;
                    if (ac7Var5 != null) {
                        ArrayList arrayList14 = ac7Var5.f;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            zb7 zb7Var7 = (zb7) obj10;
                            if (zb7Var7.o()) {
                                i4 = (int) this.w3.e;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = zb7Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((kza) obj11).j((x - this.A5) + i4, (V1 - zb7Var7.s(this.w3.f, wd2Var)) - this.B5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    ac7 ac7Var6 = this.s3;
                    if (ac7Var6 != null) {
                        ArrayList arrayList16 = ac7Var6.f;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            zb7 zb7Var8 = (zb7) obj12;
                            if (zb7Var8.o()) {
                                i3 = (int) this.s3.e;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = zb7Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((kza) obj13).j((x - this.y3) + i3, (V1 - zb7Var8.s(this.s3.f, wd2Var)) - this.z3, sqrt, false);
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
                                zb7 zb7Var9 = (zb7) obj14;
                                if (zb7Var9.o()) {
                                    i2 = (int) this.W5.y2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = zb7Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((kza) obj15).j((x - this.r0) + i2, (V1 - zb7Var9.s(this.W5.C2, wd2Var)) - this.x0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof ch9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof pd2) {
                                pd2 pd2Var2 = (pd2) childAt2;
                                ArrayList arrayList20 = pd2Var2.Gc;
                                if (pd2Var2.getMessageObject() != null && pd2Var2.getMessageObject().S1() == getMessageObject().j1() && !arrayList20.isEmpty()) {
                                    ((kza) arrayList20.get(0)).q = new ac2(this, pd2Var2, (byte) 7);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((kza) obj16).j(kzaVar.getBounds().centerX(), kzaVar.getBounds().centerY(), sqrt, false);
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

    public final void e1(android.graphics.Canvas r52, boolean r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.e1(android.graphics.Canvas, boolean):void");
    }

    public final int e2(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((nd2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public final boolean e3() {
        dc7 dc7Var = this.W5;
        xu9 xu9Var = dc7Var.z2;
        if (dc7Var.D == 36 && xu9Var != null) {
            ArrayList arrayList = xu9Var.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof ew9)) {
                return true;
            }
        }
        return false;
    }

    public final void e4() {
        dd2 dd2Var = this.X0;
        f4((dd2Var.Q0 / 2.0f) + dd2Var.O0, (dd2Var.R0 / 2.0f) + dd2Var.P0);
    }

    @Override
    public final boolean f() {
        xb7 xb7Var = this.N;
        if (xb7Var != null && xb7Var.i) {
            ub7 ub7Var = this.O;
            if (ub7Var != null && (ub7Var.l & 4) != 0) {
                return this.H;
            }
            return true;
        }
        return this.H;
    }

    public final boolean f0(MotionEvent motionEvent) {
        int[] spokenWords = getSpokenWords();
        if (spokenWords != null && this.s3 != null && !this.je && !this.q1 && !h4()) {
            float x = motionEvent.getX();
            float V1 = V1(motionEvent);
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        this.Sc = -1;
                        return false;
                    }
                    if (this.Sc >= 0) {
                        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                        if (Math.abs(x - this.Tc) > scaledTouchSlop || Math.abs(V1 - this.Uc) > scaledTouchSlop) {
                            this.Sc = -1;
                            return false;
                        }
                        return true;
                    }
                    return false;
                }
                int i = this.Sc;
                if (i >= 0) {
                    this.Sc = -1;
                    if (O1(spokenWords, x, V1) == i) {
                        playSoundEffect(0);
                        dc7 dc7Var = this.W5;
                        if (dc7Var != null) {
                            long j = spokenWords[i + 2];
                            MediaController x2 = MediaController.x();
                            if (x2.H(dc7Var)) {
                                x2.g0(dc7Var, j);
                            } else if (this.U3 == 0) {
                                long j2 = dc7Var.f0;
                                if (j2 <= 0) {
                                    j2 = (long) (dc7Var.P0() * 1000.0d);
                                }
                                if (j2 > 0) {
                                    dc7Var.c0 = Utilities.l(((float) j) / ((float) j2));
                                }
                                F0(false);
                            }
                            invalidate();
                            return true;
                        }
                    }
                    return true;
                }
                return false;
            }
            int O1 = O1(spokenWords, x, V1);
            this.Sc = O1;
            this.Tc = x;
            this.Uc = V1;
            if (O1 < 0) {
                return false;
            }
            return true;
        }
        this.Sc = -1;
        return false;
    }

    public final void f1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.f1(android.graphics.Canvas):void");
    }

    public final boolean f3() {
        ew9 C4 = C4();
        if (C4 != null) {
            long j = this.Mc;
            long j2 = 0;
            if (j != 0) {
                k2g k2gVar = C4.j0;
                if (k2gVar != null) {
                    j2 = k2gVar.t;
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

    public final void f4(float f, float f2) {
        pd2 pd2Var;
        dd2 dd2Var = this.X0;
        this.Ba = (float) Math.sqrt(Math.pow(dd2Var.R0, 2.0d) + Math.pow(dd2Var.Q0, 2.0d));
        dc7 dc7Var = this.W5;
        if (!dc7Var.O0 && this.ya == 0.0f) {
            if (dc7Var.D == 3) {
                dc7Var.M1 = true;
                dc7Var.Q0 = true;
                pd2Var = this;
                pd2Var.N3(dc7Var, this.N, this.I, this.H, this.J, this.K);
                dc7 dc7Var2 = pd2Var.W5;
                dc7Var2.Q0 = false;
                dc7Var2.M1 = false;
                if (pd2Var.N != null) {
                    pd2Var.T0.n(false, 0.0f);
                }
            } else {
                pd2Var = this;
            }
            pd2Var.za = f;
            pd2Var.Aa = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(mvh.a(pd2Var.Ba * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(i63.j);
            duration.addUpdateListener(new jt1(pd2Var, (byte) 10));
            duration.addListener(new bd2(pd2Var, (byte) 0));
            duration.start();
        }
    }

    @Override
    public final void g(float f) {
        dc7 dc7Var = this.W5;
        if (dc7Var == null) {
            return;
        }
        dc7Var.b0 = f;
        MediaController.x().f0(this.W5, f);
        s4();
    }

    public final void g0() {
        byte b;
        dc7 dc7Var = this.W5;
        if (dc7Var != null) {
            TLRPC.MessageMedia s1 = dc7.s1(dc7Var.k);
            if ((s1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) s1).game_outcome != null && !this.U) {
                Drawable s = this.X0.s();
                if (s instanceof hc9) {
                    hc9 hc9Var = (hc9) s;
                    if ((hc9Var.o0 != null || hc9Var.a1) && !this.U && (b = hc9Var.N) != 1 && b == 2) {
                        if (!hc9Var.Z0) {
                            float p = hc9Var.p();
                            if (hc9Var.W0 != null) {
                                p = hc9Var.e0 / hc9Var.c1;
                            }
                            if (p <= 0.95f) {
                                return;
                            }
                        }
                        this.U = true;
                        id2 id2Var = this.Eb;
                        if (id2Var != null) {
                            id2Var.s1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void g1(Canvas canvas, float f) {
        if (!this.W5.E4() && !this.W5.U4() && !this.U1 && !this.W1 && !this.X1) {
            return;
        }
        L1().a(canvas, f);
    }

    public Paint g2(float f, int i) {
        return this.Q.b(f, i);
    }

    public final void g3(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        sy9 sy9Var = this.ra;
        if (sy9Var == null) {
            return;
        }
        sy9Var.f(getRoundVideoTimeline(), Math.max(0, i));
        sy9 sy9Var2 = this.ra;
        dd2 dd2Var = this.X0;
        sy9Var2.a(canvas, bitmap, bitmapShader, dd2Var.O0, dd2Var.P0, dd2Var.Q0, f, i2, i3);
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return new uc2(this);
    }

    public int getAdditionalPaddingHeight() {
        return this.Dd;
    }

    public CharSequence getAdminAccessibilityText() {
        StaticLayout staticLayout = this.H9;
        if (staticLayout == null || TextUtils.isEmpty(staticLayout.getText())) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.H9.getText());
        lo0[] lo0VarArr = (lo0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), lo0.class);
        for (int length = lo0VarArr.length - 1; length >= 0; length--) {
            int spanStart = spannableStringBuilder.getSpanStart(lo0VarArr[length]);
            int spanEnd = spannableStringBuilder.getSpanEnd(lo0VarArr[length]);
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
        if (this.Tb) {
            return this.Ub;
        }
        return super.getAlpha();
    }

    public defpackage.nn[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.getAnimatedEmojiSpans():nn[]");
    }

    public float getAnimationOffsetX() {
        return this.ze;
    }

    public ImageReceiver getAvatarImage() {
        if (this.M6) {
            return this.I7;
        }
        return null;
    }

    public wa7 getBackgroundDrawable() {
        return this.Fb;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        ub7 ub7Var = this.O;
        int i2 = 0;
        if (ub7Var != null) {
            int i3 = 4;
            if ((ub7Var.l & 4) == 0) {
                i = nm.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.O.l & 8) == 0) {
                dc7 dc7Var = this.W5;
                if (dc7Var != null && dc7Var.c4()) {
                    i3 = 3;
                }
                i += nm.M(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.M;
        if (!z || !this.L) {
            if (z) {
                i2 = nm.M(1.0f);
            } else {
                i2 = nm.M(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.m7) - i2) + i;
        if (!this.I6) {
            if (this.L) {
                backgroundDrawableTop += nm.M(1.0f);
            }
            if (this.M) {
                return nm.M(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        dc7 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.c4()) {
            boolean z = this.lc;
            int i3 = this.l7 - this.j7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * nm.M(9.0f)));
            }
            if (this.I6) {
                i2 = nm.M(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.lc) {
            if (!b3()) {
                if ((this.l6 || ((messageObject != null && (messageObject.k2 || messageObject.m2 || messageObject.k.guestchat_via_from != null)) || dc7.E0(messageObject.k) == 489000)) && this.M6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = nm.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * nm.M(6.0f)));
        } else {
            if (!b3()) {
                if ((this.l6 || ((messageObject != null && (messageObject.k2 || messageObject.m2 || messageObject.k.guestchat_via_from != null)) || dc7.E0(messageObject.k) == 489000)) && this.M6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int M = nm.M(f2);
            if (!this.I6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + nm.M(f) + M;
        }
        xb7 xb7Var = this.N;
        if (xb7Var != null && !xb7Var.i && (i = this.O.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.lc) {
            if (this.M) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * nm.M(6.0f)));
            }
        } else if (!this.I6 && this.M) {
            return nm.M(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int M;
        int i;
        int backgroundDrawableLeft;
        dc7 dc7Var;
        dc7 dc7Var2;
        int i2 = this.j7;
        if (this.lc) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * nm.M(3.0f)));
            if (this.M && (dc7Var2 = this.W5) != null && dc7Var2.c4()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * nm.M(6.0f)));
            }
            if (this.M && ((dc7Var = this.W5) == null || !dc7Var.c4())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * nm.M(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.I6) {
                M = 0;
            } else {
                M = nm.M(3.0f);
            }
            i = i2 - M;
            if (!this.I6 && this.M) {
                i -= nm.M(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        ub7 ub7Var = this.O;
        int i2 = 0;
        if (ub7Var != null && (ub7Var.l & 4) == 0) {
            i = 0 - nm.M(3.0f);
        } else {
            i = 0;
        }
        if (!this.L) {
            i2 = nm.M(1.0f);
        }
        int i3 = i + i2;
        if (!this.I6 && this.L) {
            return i3 - nm.M(1.0f);
        }
        return i3;
    }

    public int getBackgroundHeight() {
        return this.Pb;
    }

    public ImageReceiver getBlurredPhotoImage() {
        return this.Y0;
    }

    public int getBottomActionPadding() {
        wd2 wd2Var = this.Vb;
        if (wd2Var.E1) {
            return nm.Y1(wd2Var.N1, wd2Var.D1, this.h0);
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
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.c4()) {
            z = true;
        } else {
            z = false;
        }
        if (q3()) {
            if (this.O != null) {
                f2 = 73.0f;
            } else {
                dc7 dc7Var2 = this.W5;
                if (dc7Var2 != null && dc7Var2.k2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = nm.M(f2);
        } else {
            i = 0;
        }
        if (z && (U(this.W5) || this.O4)) {
            i2 = nm.M(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.O5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            dc7 dc7Var3 = this.W5;
            if (dc7Var3 != null && dc7Var3.c4()) {
                M = (getMeasuredWidth() - widthForButtons) - nm.M(10.0f);
            } else {
                int i4 = this.V6;
                if (!this.I6 && !this.M) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i4 + nm.M(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((sq0) arrayList.get(i6)).c * widthForButtons)) + M);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.W != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.W.j()) - nm.M(18.0f))) / 2);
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
        dc7 dc7Var = this.W5;
        if (dc7Var != null && !dc7Var.c4() && (U(this.W5) || this.O4)) {
            i = nm.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.O5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            dc7 dc7Var2 = this.W5;
            if (dc7Var2 != null && dc7Var2.c4()) {
                M = (getMeasuredWidth() - getWidthForButtons()) - nm.M(10.0f);
            } else {
                int i2 = this.V6;
                if (!this.I6 && !this.M) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i2 + nm.M(f);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                sq0 sq0Var = (sq0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (sq0Var.c * f2)) + M + ((int) (sq0Var.e * f2)));
            }
            backgroundDrawableRight = Math.max(backgroundDrawableRight, i3);
        }
        if (this.W != null) {
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.W.j() + getParentWidth()) + nm.M(18.0f))) / 2);
        }
        if (this.i0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public ac7 getCaptionLayout() {
        return this.s3;
    }

    public float getCaptionX() {
        wd2 wd2Var = this.Vb;
        if (wd2Var.x0) {
            if (wd2Var.D0) {
                this.y3 += wd2Var.h0;
            } else if (wd2Var.t0) {
                float f = this.y3;
                float f2 = wd2Var.N1;
                this.y3 = sh4.z(1.0f, f2, wd2Var.r0, f * f2);
            } else if (!dc7.f5(this.W5.k) || !TextUtils.isEmpty(this.W5.z)) {
                this.y3 += wd2Var.h0;
            }
        }
        return this.y3;
    }

    public float getCaptionY() {
        float f = this.z3;
        wd2 wd2Var = this.Vb;
        if (wd2Var.x0) {
            if (wd2Var.D0) {
                return f - getTranslationY();
            }
            if (wd2Var.t0) {
                float f2 = wd2Var.N1;
                return sh4.z(1.0f, f2, wd2Var.s0, f * f2);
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
        if (apa.U0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - nm.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean f6 = this.W5.f6();
        float f = this.ga;
        if (f6) {
            intrinsicHeight = i2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = yle.z3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactAvatarColumnDp() {
        if (p2()) {
            return 52;
        }
        return 0;
    }

    public int getCompactAvatarColumnWidth() {
        if (p2()) {
            return nm.M(52.0f);
        }
        return 0;
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (nm.S1()) {
            parentWidth = nm.S0();
        } else {
            parentWidth = getParentWidth();
        }
        return (((parentWidth - nm.M(24.0f)) - getCompactSideMenuWidth()) - getCompactAvatarColumnWidth()) - (getCompactWideInset() << 1);
    }

    public float getCompactForwardHintTop() {
        float f;
        jd2 jd2Var;
        if (this.fd && (jd2Var = this.cd) != null) {
            f = jd2Var.d.top;
        } else if (this.Ke && p2() && G2() && this.C9 != null) {
            f = this.Je.top;
        } else {
            return Float.NaN;
        }
        return f + this.c0 + this.j0 + this.l0;
    }

    public int getCompactLeft() {
        return getCompactAvatarColumnWidth() + nm.M(12.0f) + getCompactWideInset();
    }

    public int getCompactMessageSpacing() {
        ub7 ub7Var;
        int i;
        int i2;
        int i3;
        int i4 = 0;
        if (this.W5 == null || !F2() || ((ub7Var = this.O) != null && (ub7Var.l & 4) == 0)) {
            return 0;
        }
        if (!this.W5.c4() && !this.Ge) {
            i = nm.M(-1.0f);
        } else {
            i = 0;
        }
        if (E2() && this.W5.c3() && !this.He) {
            i2 = nm.M(8.0f);
        } else {
            i2 = 0;
        }
        if (E2() && !this.H && !this.Ge) {
            i3 = nm.M(5.33f);
        } else {
            i3 = 0;
        }
        int i5 = i + i3;
        if (this.Ie) {
            i2 /= 2;
        }
        int i6 = i5 + i2;
        if (this.W5.b3()) {
            i4 = nm.M(4.0f);
        }
        return i6 + i4;
    }

    public int getCompactRight() {
        return ((getMeasuredWidth() - nm.M(12.0f)) - getCompactSideMenuWidth()) - getCompactWideInset();
    }

    public int getCurrentBackgroundLeft() {
        db7 db7Var = this.T6;
        if (db7Var == null) {
            return 0;
        }
        int i = db7Var.getBounds().left;
        if (!this.W5.c4() && this.Vb.A0 != 1.0f) {
            boolean z = this.lc;
            if ((z || !this.I6) && !this.M) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * nm.M(6.0f)));
                }
                return i - nm.M(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        db7 db7Var = this.T6;
        if (db7Var == null) {
            return getWidth();
        }
        int i = db7Var.getBounds().right;
        if (this.W5.c4() && this.Vb.A0 != 1.0f && (((z = this.lc) || !this.I6) && !this.M)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * nm.M(6.0f)) + i);
            }
            return nm.M(6.0f) + i;
        }
        return i;
    }

    public bxb getCurrentChat() {
        return this.Wa;
    }

    public xb7 getCurrentMessagesGroup() {
        return this.N;
    }

    public ub7 getCurrentPosition() {
        return this.O;
    }

    public k2d getCurrentUser() {
        return this.Va;
    }

    public id2 getDelegate() {
        return this.Eb;
    }

    @Override
    public float getDeltaBottom() {
        return this.Vb.j0;
    }

    public float getDeltaLeft() {
        return this.Vb.h0;
    }

    public float getDeltaRight() {
        return this.Vb.i0;
    }

    public float getDeltaTop() {
        return this.Vb.k0;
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
        wd2 wd2Var = this.Vb;
        if (z) {
            Typeface typeface = nm.a;
            M2 = this.s0 - nm.M(10.0f);
        } else {
            if (this.X1) {
                Typeface typeface2 = nm.a;
                i = this.s0;
                M3 = nm.M(1.0f);
            } else if (this.W5.E4()) {
                Typeface typeface3 = nm.a;
                i = this.s0;
                M3 = nm.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.W5.c4()) {
                    f = getExtraTextX() + nm.M(12.0f) + this.V6;
                    if (this.W5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.f8, this.h8) + f) + nm.M(14.0f)) - nm.q.x);
                    }
                } else {
                    boolean z2 = this.I6;
                    int i3 = this.V6;
                    if (z2) {
                        M = nm.M(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.M) {
                            f3 = 18.0f;
                        }
                        M = nm.M(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + M;
                }
                M2 = (f + wd2Var.h0) - nm.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (wd2Var != null) {
            f2 = wd2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.W5.c4() && !this.I6 && !this.M) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int M4 = (int) (((f4 - nm.M(10 + i2)) - getExtraTextX()) - M2);
        float M5 = M2 + nm.M(10.0f);
        if (Math.abs(this.f2) > 1) {
            i4 = ((M4 - nm.M(20.0f)) - this.e2) - this.f2;
        }
        return M5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.b2;
        wd2 wd2Var = this.Vb;
        if (!wd2Var.u2) {
            f = (-wd2Var.k0) + wd2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.s2;
    }

    public ksb getEffect() {
        dc7 dc7Var;
        ub7 ub7Var = this.O;
        if ((ub7Var == null || ub7Var.h) && (dc7Var = this.W5) != null) {
            return dc7Var.Q0();
        }
        return null;
    }

    public ac7 getExplanationLayout() {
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
        boolean r2 = r2();
        bf9 bf9Var = this.R;
        if (r2) {
            if (bf9Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += nm.M(i + 2) + this.v0.r;
        }
        if (this.F7) {
            i2 += getCommentButtonHeight();
        }
        if (!bf9Var.p) {
            this.W5.getClass();
            return i2 + bf9Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = apa.U0;
        if (i >= 15) {
            return nm.M(2.0f);
        }
        if (i >= 11) {
            return nm.M(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!E2()) {
            if (!this.W5.c4() && ((!this.I6 || this.s3 != null) && (i = apa.U0) > 11)) {
                return nm.M((i - 11) / 1.5f);
            }
            if (!this.W5.c4() && this.mc && this.M6 && this.W5.D == 5) {
                return (int) ((nm.g3(this.f7, F2()) - nm.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        rd2 rd2Var = this.v0;
        if (rd2Var != null) {
            return rd2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        dc7 dc7Var = this.W5;
        if (dc7Var != null) {
            int i = dc7Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.k4;
                if (photoSize != null) {
                    return pg4.t(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.P1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return pg4.t(null, this.Q1);
                }
                TLRPC.PhotoSize photoSize2 = this.k4;
                if (photoSize2 != null) {
                    return pg4.t(null, photoSize2);
                }
            } else if (!dc7Var.E0) {
                if (dc7Var.y0 && !TextUtils.isEmpty(dc7Var.k.attachPath)) {
                    return this.W5.k.attachPath;
                }
                if (!this.W5.A4() || (b = this.P1) == 3 || b == 5) {
                    return this.W5.W0();
                }
            }
        }
        return null;
    }

    public int getForwardNameCenterX() {
        jd2 jd2Var;
        if (this.fd && (jd2Var = this.cd) != null) {
            return (int) jd2Var.r;
        }
        if (this.Ke && p2() && G2() && this.C9 != null) {
            return (int) this.Je.centerX();
        }
        k2d k2dVar = this.Va;
        if (k2dVar != null && k2dVar.id == 0) {
            return (int) this.I7.q();
        }
        return (int) (this.ba + this.M1);
    }

    public float getHighlightAlpha() {
        return X1(false);
    }

    public int getIconForCurrentState() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.getIconForCurrentState():int");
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
        dc7 dc7Var;
        dc7 dc7Var2;
        int i2;
        float f;
        int parentWidth;
        int compactAvatarColumnDp;
        ub7 ub7Var;
        if (E2() && this.N == null) {
            return getCompactContentWidth();
        }
        byte b = this.P1;
        if (b != 6 && b != 8 && (i2 = (dc7Var2 = this.W5).D) != 5) {
            xb7 xb7Var = this.N;
            int i3 = 0;
            if (xb7Var != null && !xb7Var.i) {
                if (nm.S1()) {
                    parentWidth = nm.S0();
                } else {
                    parentWidth = getParentWidth();
                }
                int i4 = 0;
                while (i3 < this.N.e.size()) {
                    if (((ub7) this.N.e.get(i3)).c != 0) {
                        break;
                    }
                    i4 = (int) (Math.ceil(((ub7Var.e + ub7Var.j) / 1000.0f) * parentWidth) + i4);
                    i3++;
                }
                if (this.f7) {
                    compactAvatarColumnDp = 71;
                } else if (q3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                return i4 - nm.M(compactAvatarColumnDp + 31);
            } else if (i2 == 19) {
                int i5 = dc7Var2.w2;
                int M3 = nm.q.x - nm.M(52.0f);
                if (this.M6) {
                    i3 = nm.M(48.0f);
                }
                return Math.max(i5, (int) ((M3 - i3) * 0.5f));
            } else {
                int i6 = this.j7;
                if (dc7Var2.o2 && dc7Var2.c4() && U(this.W5)) {
                    i6 -= nm.M(25.0f);
                }
                if (this.I6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                return i6 - nm.M(f);
            }
        }
        float f2 = 42.0f;
        if (nm.S1()) {
            min = nm.S0();
            if (this.f7) {
                f2 = 71.0f;
            } else if (!q3()) {
                f2 = getCompactAvatarColumnDp();
            }
            M = nm.M(f2);
        } else {
            min = Math.min(getParentWidth(), nm.q.y);
            if (this.f7) {
                f2 = 71.0f;
            } else if (!q3()) {
                f2 = getCompactAvatarColumnDp();
            }
            M = nm.M(f2);
        }
        int i7 = min - M;
        dc7 dc7Var3 = this.W5;
        if (dc7Var3 != null && dc7Var3.o2 && dc7Var3.c4() && U(this.W5)) {
            i7 -= nm.M(25.0f);
        }
        if (this.mc && ((dc7Var = this.W5) == null || !dc7Var.h5())) {
            i = i7 - (this.j7 - (nm.g3(this.f7, F2()) - nm.u));
            M2 = nm.M(57.0f);
        } else if (this.f7 && (this.W5.D == 5 || this.P1 == 6)) {
            return this.j7 - nm.M(57.0f);
        } else {
            i = i7 - this.j7;
            M2 = nm.M(57.0f);
        }
        return i - M2;
    }

    public int getMediaOffsetY() {
        wd2 wd2Var = this.Vb;
        if (wd2Var.c2) {
            return nm.Y1(wd2Var.N1, wd2Var.b2, this.a2);
        }
        return this.a2;
    }

    @Override
    public dc7 getMessageObject() {
        dc7 dc7Var = this.X5;
        if (dc7Var != null) {
            return dc7Var;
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
        float f = this.O9 + this.N9;
        int i2 = this.Z6;
        if (i2 > 0) {
            i = i2 - nm.M(32.0f);
        } else {
            i = this.D9;
        }
        return (int) (f + i + nm.M(2.0f) + (nm.M(20.0f) / 2));
    }

    public int getNameStatusY() {
        int height;
        float f = this.P9;
        StaticLayout staticLayout = this.C9;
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
        dc7 dc7Var = this.W5;
        if (dc7Var == null) {
            dc7Var = this.X5;
        }
        if (dc7Var != null && dc7Var.t1 && (i = this.O0) > 0) {
            return i;
        }
        return nm.q.x;
    }

    public float getPhotoBottom() {
        if (D4()) {
            float f = this.Oc;
            if (f > 0.0f) {
                return f;
            }
            return this.m7 - nm.M(5.0f);
        }
        xj5 xj5Var = this.d6;
        if (xj5Var != null) {
            return xj5Var.e + xj5Var.h;
        }
        return this.X0.w();
    }

    public ImageReceiver getPhotoImage() {
        return this.X0;
    }

    public ArrayList<nd2> getPollButtons() {
        return this.W4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().c4()) {
            return (nm.M(3.0f) + this.l7) - this.j7;
        }
        if (this.g7) {
            return nm.M(82.0f);
        }
        if (q3()) {
            return nm.M(59.0f);
        }
        return getCompactAvatarColumnWidth() + nm.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.j7) - nm.M(15.0f);
    }

    public dc7 getPrimaryMessageObject() {
        dc7 dc7Var;
        dc7 dc7Var2 = this.W5;
        if (dc7Var2 != null && this.N != null && dc7Var2.L2()) {
            dc7Var = this.N.c();
        } else {
            dc7Var = null;
        }
        if (dc7Var != null) {
            return dc7Var;
        }
        return this.W5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.T0;
    }

    public int getReactionHeight() {
        float f;
        if (E2()) {
            f = 30.0f;
        } else {
            f = 26.0f;
        }
        return nm.M(f);
    }

    public bf9 getReactionsLayout() {
        return this.R;
    }

    public int getRepliesCount() {
        xb7 xb7Var = this.N;
        if (xb7Var != null && !xb7Var.d.isEmpty()) {
            return ((dc7) this.N.d.get(0)).R1();
        }
        return this.W5.R1();
    }

    public ule getResourcesProvider() {
        return this.Dc;
    }

    public RectF getScrimBlockBounds() {
        return this.Be;
    }

    public z8a getSeekBarWaveform() {
        return this.K4;
    }

    public xia getServiceFill() {
        return this.Q;
    }

    public float getSideButtonStartX() {
        return this.y9;
    }

    public float getSideButtonStartY() {
        return this.z9;
    }

    @Override
    public float getSlidingOffsetX() {
        return this.ye;
    }

    public long getStarsPrice() {
        TLRPC.Message message;
        long j;
        TLRPC.Message message2;
        xb7 xb7Var = this.N;
        if (xb7Var != null) {
            ArrayList arrayList = xb7Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                dc7 dc7Var = (dc7) obj;
                if (dc7Var != null && (message2 = dc7Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        dc7 dc7Var2 = this.W5;
        if (dc7Var2 == null || (message = dc7Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        wd2 wd2Var = this.Vb;
        if (wd2Var.B1) {
            return nm.Y1(wd2Var.N1, wd2Var.A1, this.c0);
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
        wd2 wd2Var = this.Vb;
        if (wd2Var.k1) {
            i = nm.Y1(wd2Var.N1, wd2Var.j1, this.ka);
        } else {
            i = this.ka;
        }
        return i;
    }

    public float getTimeY() {
        int i;
        int i2 = 0;
        if (c4()) {
            if (this.F7) {
                i2 = E2() ? getCommentButtonHeight() : nm.M(41.3f);
            }
        } else if (this.W5.E4()) {
            i = -nm.M(48.0f);
            if (this.k7) {
                i -= nm.M(4.0f);
            }
            return k2(i);
        } else if (this.F7) {
            i2 = E2() ? getCommentButtonHeight() : nm.M(43.0f);
        }
        i = -i2;
        return k2(i);
    }

    public int getTopMediaOffset() {
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.D == 14) {
            return this.a2 + this.Gb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        wd2 wd2Var = this.Vb;
        if (wd2Var.x1) {
            return nm.Y1(wd2Var.N1, wd2Var.w1, this.j0);
        }
        return this.j0;
    }

    public wd2 getTransitionParams() {
        return this.Vb;
    }

    public float getVideoTranscriptionProgress() {
        dc7 dc7Var;
        wd2 wd2Var = this.Vb;
        if (wd2Var != null && (dc7Var = this.W5) != null && dc7Var.u4()) {
            boolean z = wd2Var.o1;
            boolean z2 = this.O6;
            if (z) {
                float f = wd2Var.N1;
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
        return this.Ob;
    }

    public float getVoiceHeaderTop() {
        return this.R3 - nm.M(10.0f);
    }

    public int getWidthForButtons() {
        wd2 wd2Var = this.Vb;
        if (wd2Var.Q1) {
            return nm.Y1(wd2Var.N1, wd2Var.R1, this.Q5);
        }
        return this.Q5;
    }

    public final boolean h0(MotionEvent motionEvent) {
        if (!this.A8 || this.E8 == null || this.tb == null || this.Eb == null) {
            return false;
        }
        float x = motionEvent.getX();
        float V1 = V1(motionEvent);
        int action = motionEvent.getAction();
        RectF rectF = this.zb;
        if (action == 0) {
            if (rectF.contains(x, V1)) {
                this.tb.c(true);
                qw9 qw9Var = this.D8;
                if (qw9Var != null) {
                    qw9Var.setHotspot(x, V1);
                    this.D8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.tb.i && !rectF.contains(x, V1)) {
                this.tb.c(false);
                qw9 qw9Var2 = this.D8;
                if (qw9Var2 != null) {
                    qw9Var2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.tb.i) {
                this.Eb.F(this);
            }
            this.tb.c(false);
            qw9 qw9Var3 = this.D8;
            if (qw9Var3 != null) {
                qw9Var3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.tb.c(false);
            qw9 qw9Var4 = this.D8;
            if (qw9Var4 != null) {
                qw9Var4.setState(new int[0]);
            }
        }
        return this.tb.i;
    }

    public final void h1(float r46, float r47, android.graphics.Canvas r48, java.util.ArrayList r49, float r50, boolean r51, float r52, boolean r53, boolean r54, boolean r55, boolean r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.h1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final int h2(int i) {
        return yle.u0(i, this.Dc);
    }

    public final void h3(int i, int i2) {
        ub7 ub7Var = this.O;
        float f = ub7Var.p;
        float f2 = ub7Var.r;
        this.Le = f - f2;
        this.Me = f2;
        this.Ne = (int) ub7Var.q;
        this.Oe = (int) ((i * ub7Var.s) / (i2 / 1000.0f));
    }

    public final boolean h4() {
        id2 id2Var;
        if (getCurrentMessagesGroup() == null && (id2Var = this.Eb) != null && id2Var.k2() != null && this.Eb.k2().y(this.W5)) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(float f) {
        dc7 dc7Var = this.W5;
        if (dc7Var == null) {
            return;
        }
        dc7Var.b0 = f;
        dc7Var.i0 = (int) (dc7Var.P0() * f);
        s4();
    }

    public final boolean i0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.i0(android.view.MotionEvent):boolean");
    }

    public final void i1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        dc7 dc7Var = this.W5;
        if (dc7Var != null && !dc7Var.E4()) {
            float f3 = this.x0;
            wd2 wd2Var = this.Vb;
            if (wd2Var.o2) {
                float f4 = wd2Var.q2;
                float f5 = wd2Var.N1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (wd2Var.N1 != 1.0f && wd2Var.H0) {
                canvas.save();
                db7 db7Var = this.T6;
                if (db7Var != null) {
                    Rect bounds = db7Var.getBounds();
                    if (this.W5.c4() && !this.I6 && !this.I) {
                        canvas.clipRect(nm.M(4.0f) + bounds.left, nm.M(4.0f) + bounds.top, bounds.right - nm.M(10.0f), bounds.bottom - nm.M(4.0f));
                    } else {
                        canvas.clipRect(nm.M(4.0f) + bounds.left, nm.M(4.0f) + bounds.top, bounds.right - nm.M(4.0f), bounds.bottom - nm.M(4.0f));
                    }
                }
                mq7 mq7Var = this.yd;
                if (mq7Var != null && mq7Var.h) {
                    dc7 dc7Var2 = this.W5;
                    h1(this.r0, f, canvas, dc7Var2.C2, dc7Var2.y2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    h1(this.r0, f, canvas, wd2Var.I0, wd2Var.O0, false, 1.0f - wd2Var.N1, true, false, false, false);
                    dc7 dc7Var3 = this.W5;
                    h1(this.r0, f, canvas, dc7Var3.C2, dc7Var3.y2, true, wd2Var.N1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = wd2Var.G1;
            if (z && this.T6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.y1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float z2 = sh4.z(1.0f, wd2Var.N1, this.W5.m6(wd2Var) * i2, f3);
                    float f6 = wd2Var.q2;
                    if (this.y1) {
                        i3 = 1;
                    }
                    f2 = z2;
                    f = f6 - ((this.W5.m6(wd2Var) * i3) * wd2Var.N1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = nm.P;
                rectF.set(this.T6.getBounds());
                if (this.W5.c4() && !this.I6 && !this.I) {
                    rectF.left += nm.M(4.0f);
                    M = rectF.right - nm.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += nm.M(4.0f);
                    M = rectF.right - nm.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = wd2Var.q2;
                canvas.clipRect(f7, f8, M, this.W5.m6(wd2Var) + f8 + nm.M(4.0f));
                dc7 dc7Var4 = this.W5;
                h1(this.r0, f, canvas, dc7Var4.C2, dc7Var4.y2, false, 1.0f - wd2Var.N1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.T6.getBounds());
                if (this.W5.c4() && !this.I6 && !this.I) {
                    rectF.left += nm.M(4.0f);
                    M2 = rectF.right - nm.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += nm.M(4.0f);
                    M2 = rectF.right - nm.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.x0, M2, nm.M(4.0f) + this.W5.m6(wd2Var) + i);
                dc7 dc7Var5 = this.W5;
                h1(this.r0, f2, canvas, dc7Var5.C2, dc7Var5.y2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            dc7 dc7Var6 = this.W5;
            h1(this.r0, f, canvas, dc7Var6.C2, dc7Var6.y2, true, 1.0f, true, false, false, false);
        }
    }

    public final Drawable i2(String str) {
        Drawable drawable;
        ule uleVar = this.Dc;
        if (uleVar != null) {
            drawable = uleVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return yle.R0(str);
    }

    public final int i3(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.i3(int):int");
    }

    @Override
    public void invalidate() {
        dc7 dc7Var;
        if (this.W5 != null) {
            Runnable runnable = this.Bd;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Cd;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate();
            if (!this.h6) {
                if (this.N != null) {
                    if (this.A4.a <= 0 && this.R.p && ((dc7Var = this.W5) == null || !dc7Var.t1)) {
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
            C2();
        }
    }

    @Override
    public final void j(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.W5.H0 = j;
        A0(j, j2);
        if (this.C1) {
            this.U0.n(true, min);
        } else {
            this.T0.n(true, min);
        }
        byte b = this.P1;
        if (b != 3 && b != 5) {
            if (this.c4 != 0) {
                if (this.d4 != 1) {
                    m4(false, false, false);
                }
            } else if (this.U3 != 1) {
                m4(false, false, false);
            }
        } else if (this.c4 != 0) {
            if (this.d4 != 1) {
                m4(false, false, false);
            }
        } else if (this.U3 != 4) {
            m4(false, false, false);
        }
    }

    public final boolean j0(MotionEvent motionEvent) {
        zje k2;
        boolean z;
        boolean z2;
        int M;
        int i;
        rd2 rd2Var;
        int M2;
        int extraTextX;
        int i2;
        xb7 xb7Var;
        id2 id2Var = this.Eb;
        if (id2Var != null && (k2 = id2Var.k2()) != null && (k2.a() || k2.d())) {
            ArrayList arrayList = this.W5.C2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            xu9 xu9Var = this.W5.z2;
            if (xu9Var != null && !xu9Var.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || o2() || z2) && ((this.n1 || this.N != null) && (this.N == null || this.Eb.J()))) {
                if (this.W5.L2() && (xb7Var = this.N) != null && !xb7Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof pd2) {
                                pd2 pd2Var = (pd2) childAt;
                                xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
                                ub7 currentPosition = pd2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.N.a && (currentPosition.l & z()) != 0 && (currentPosition.l & 1) != 0) {
                                    k2.c = (int) pd2Var.y3;
                                    k2.d = (int) pd2Var.z3;
                                    k2.b0(pd2Var);
                                    if (pd2Var == this) {
                                        return k2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - pd2Var.getLeft(), getTop() - pd2Var.getTop());
                                    boolean L = k2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - pd2Var.getLeft()), -(getTop() - pd2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    dc7 dc7Var = this.W5;
                    if (dc7Var != null && !dc7Var.t1 && (rd2Var = this.v0) != null && rd2Var.g != null && V1(motionEvent) >= this.u0) {
                        k2.r0 = false;
                        k2.t0 = true;
                        k2.v0 = false;
                        xb7 xb7Var2 = this.N;
                        if (xb7Var2 != null && !xb7Var2.i) {
                            i2 = (int) this.y3;
                        } else {
                            float f = 12.0f;
                            if (this.W5.c4()) {
                                int extraTextX2 = getExtraTextX() + nm.M(12.0f) + this.V6;
                                if (this.W5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (nm.M(14.0f) + (Math.max(this.f8, this.h8) + extraTextX2)) - nm.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.I6;
                                int i4 = this.V6;
                                if (z3) {
                                    M2 = nm.M(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.M) {
                                        f = 18.0f;
                                    }
                                    M2 = nm.M(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = M2 + extraTextX;
                            }
                        }
                        int M3 = ((int) (i2 + this.Vb.h0)) - nm.M(1.33f);
                        int i5 = this.u0;
                        k2.c = (nm.M(10.0f) + M3) - this.v0.o;
                        k2.d = nm.M(22.0f) + i5;
                    } else {
                        if (z2 && e3()) {
                            if (V1(motionEvent) < this.W5.z2.t() + this.x0) {
                                k2.r0 = false;
                                k2.t0 = false;
                                k2.v0 = true;
                                int i6 = this.r0;
                                int i7 = this.x0;
                                k2.c = i6;
                                k2.d = i7;
                            }
                        }
                        if (o2()) {
                            k2.r0 = false;
                            k2.t0 = false;
                            k2.v0 = false;
                            k2.c = (int) this.y3;
                            k2.d = (int) this.z3;
                        } else {
                            dc7 dc7Var2 = this.W5;
                            if (dc7Var2 != null && !dc7Var2.t1 && this.s2 != null && (!this.y1 ? V1(motionEvent) > this.b2 : V1(motionEvent) < this.x0)) {
                                k2.r0 = true;
                                k2.t0 = false;
                                k2.v0 = false;
                                if (this.W1) {
                                    i = this.s0 - nm.M(10.0f);
                                } else {
                                    boolean z4 = this.X1;
                                    int i8 = this.s0;
                                    if (z4) {
                                        M = nm.M(1.0f);
                                    } else {
                                        M = nm.M(1.0f);
                                    }
                                    i = M + i8;
                                }
                                int M4 = nm.M(10.0f) + i + this.d2;
                                int i9 = this.b2;
                                k2.c = M4;
                                k2.d = i9;
                            } else if (z2) {
                                k2.r0 = false;
                                k2.t0 = false;
                                k2.v0 = true;
                                int i10 = this.r0;
                                int i11 = this.x0;
                                k2.c = i10;
                                k2.d = i11;
                            } else {
                                k2.r0 = false;
                                k2.t0 = false;
                                k2.v0 = false;
                                int i12 = this.r0;
                                int i13 = this.x0;
                                k2.c = i12;
                                k2.d = i13;
                            }
                        }
                    }
                    k2.b0(this);
                    return k2.L(motionEvent);
                }
            }
        }
        return false;
    }

    public final void j1(android.graphics.Canvas r59, float r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.j1(android.graphics.Canvas, float):void");
    }

    public final Paint j2(String str) {
        Paint paint;
        ule uleVar = this.Dc;
        if (uleVar != null) {
            paint = uleVar.c(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return yle.W0(str);
    }

    public final void j3(boolean z) {
        int currentBackgroundLeft;
        float f;
        int M;
        int extraTextX;
        int i;
        float f2;
        int M2;
        int currentBackgroundLeft2;
        boolean c4 = this.W5.c4();
        int i2 = 0;
        wd2 wd2Var = this.Vb;
        if (c4) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.V6 + wd2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + nm.M(11.0f) + currentBackgroundLeft2;
            this.r0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.V6 + wd2Var.h0);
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
                M = nm.M(f);
            }
            extraTextX = currentBackgroundLeft + M + getExtraTextX();
            this.r0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.W1) {
            this.r0 = nm.M(11.0f) + extraTextX;
            int M3 = nm.M(14.0f) + this.Gb;
            this.x0 = M3;
            StaticLayout staticLayout = this.j2;
            if (staticLayout != null) {
                this.x0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.X1) {
            int M4 = nm.M(14.0f) + this.Gb;
            this.x0 = M4;
            StaticLayout staticLayout2 = this.j2;
            if (staticLayout2 != null) {
                this.x0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.W5.D == 19) {
            this.x0 = nm.M(6.0f) + this.Gb;
            if (!this.W5.b4()) {
                this.r0 = getCurrentBackgroundLeft();
            } else {
                this.r0 -= nm.M(4.0f);
            }
        } else {
            int M5 = nm.M(8.0f) + this.Gb;
            this.x0 = M5;
            dc7 dc7Var = this.W5;
            float f4 = 2.0f;
            if (dc7Var.D == 36) {
                if (this.z1 && this.s3 != null && e3()) {
                    this.x0 = y69.v(7.0f, this.s3.b(), this.x0);
                } else {
                    xu9 xu9Var = this.W5.z2;
                    if (xu9Var != null && xu9Var.X()) {
                        int i3 = this.x0;
                        if (this.Gb <= 0) {
                            f4 = -3.0f;
                        }
                        this.x0 = nm.M(f4) + i3;
                    }
                }
            } else {
                if (dc7Var.F2 && (i = apa.U0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += nm.M(f4);
                    this.x0 = M5;
                }
                if (this.W5.F2 && this.Gb > 0) {
                    this.x0 = nm.M(5.0f) + M5;
                }
            }
        }
        if (this.W5.E4()) {
            this.t0 = nm.M(14.0f) + this.x0;
        } else {
            boolean z2 = this.y1;
            int i4 = this.x0;
            if (z2) {
                this.t0 = nm.M(10.0f) + i4;
                this.x0 = y69.v(13.0f, this.Z1, this.x0);
                if (this.x2 && !this.X1 && !this.W5.J3()) {
                    this.x0 = nm.M(44.0f) + this.x0;
                }
            } else {
                this.t0 = nm.M(10.0f) + this.W5.m6(wd2Var) + i4;
            }
        }
        if (this.y1) {
            M2 = nm.M(10.0f) + this.W5.m6(wd2Var) + this.x0;
        } else {
            int i5 = this.t0 + this.Z1;
            if (this.x2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int M6 = nm.M(f2) + i5;
            if (this.Z1 <= 0) {
                f3 = -8.0f;
            }
            M2 = nm.M(f3) + M6;
        }
        this.u0 = M2;
        this.s0 = this.r0;
        if (this.W5.y2 != 0.0f && this.Y7 != null) {
            int M7 = this.j7 - nm.M(31.0f);
            dc7 dc7Var2 = this.W5;
            int i6 = M7 - dc7Var2.w2;
            if (!this.k7) {
                int i7 = this.ia;
                if (dc7Var2.c4()) {
                    i2 = 20;
                }
                i6 = nu8.C(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.r0 = (i6 - getExtraTimeX()) + this.r0;
            }
        }
    }

    @Override
    public final boolean k() {
        return this.lb;
    }

    public final boolean k0(MotionEvent motionEvent) {
        if (this.W5.E4() && this.W5.b1) {
            int x = (int) motionEvent.getX();
            int V1 = (int) V1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.n2 - nm.M(6.0f) && f <= this.n2 + this.l2 + nm.M(6.0f)) {
                    float f2 = V1;
                    if (f2 >= this.o2 - nm.M(2.0f) && f2 <= this.o2 + this.m2 + nm.M(2.0f)) {
                        m61 m61Var = this.q2;
                        if (m61Var != null) {
                            m61Var.c(true);
                        }
                        this.p2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.p2) {
                id2 id2Var = this.Eb;
                if (id2Var != null) {
                    id2Var.J1();
                }
                m61 m61Var2 = this.q2;
                if (m61Var2 != null) {
                    m61Var2.c(false);
                }
                playSoundEffect(0);
                this.p2 = false;
            }
        }
        return false;
    }

    public final void k1(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.k1(android.graphics.Canvas):void");
    }

    public final float k2(float f) {
        float f2;
        float f3;
        if (J2() && this.ha != null) {
            return getCompactNameTimeY();
        }
        if (I2() && this.ha != null) {
            return getCompactAfterTextTimeY();
        }
        if (c4() && this.P1 != 7) {
            return ((getPhotoBottom() + this.z0) - nm.M(7.3f)) - this.ha.getHeight();
        }
        int i = this.m7;
        if (!this.I && !this.H) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - nm.M(f2)) - this.ha.getHeight()) + f;
        boolean z = this.lc;
        wd2 wd2Var = this.Vb;
        if (z && !E2()) {
            if (this.M) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.R.i(wd2Var.N1) + nm.M(f3));
        }
        xb7 xb7Var = this.N;
        if (xb7Var != null) {
            wb7 wb7Var = xb7Var.m;
            float f4 = M + wb7Var.h;
            if (wb7Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (wd2Var.j0 - wd2Var.k0) + M;
    }

    public final void k4(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                nd2 nd2Var = (nd2) arrayList.get(i);
                if (this.Eb.m1(this, nd2Var.t, !nd2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long E0 = dc7.E0(this.W5.k);
                    int i2 = this.g6;
                    long M = qe2.M(mk7.w1(i2).O0(Long.valueOf(E0)), mk7.w1(i2).P0(E0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) dc7.r1(this.W5);
                    int i3 = this.g6;
                    dc7.p6(i3, M, tL_messageMediaToDo, nd2Var.t.id, !nd2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!nd2Var.i) {
                        TLObject f2 = mk7.w1(i2).f2(M);
                        nd2Var.y.n(f2);
                        nd2Var.z.S(f2, nd2Var.y, null);
                        nd2Var.q = new mie(gj3.l(f2), 12.0f, null);
                    }
                    this.n7[i].f(-1, !nd2Var.i, true);
                    if (this.E3 != null) {
                        if (!this.W5.c4() && dc7.E0(this.W5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.E3.t(fj6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(dc7.C0(tL_messageMediaToDo)), gj3.k(t9f.w0, this.W5.d1())), true, true);
                        } else {
                            this.E3.t(fj6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(dc7.C0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    nd2Var.i = !nd2Var.i;
                    invalidate();
                    return;
                }
                this.f5 = false;
            }
        }
    }

    @Override
    public final boolean l() {
        xb7 xb7Var = this.N;
        if (xb7Var != null && xb7Var.i) {
            ub7 ub7Var = this.O;
            if (ub7Var != null && (ub7Var.l & 8) != 0) {
                return this.I;
            }
            return true;
        }
        return this.I;
    }

    public final boolean l0(MotionEvent motionEvent) {
        vc2 vc2Var;
        qw9 qw9Var;
        if (this.O4 && ((!this.mc || getVideoTranscriptionProgress() > 0.0f || this.W2) && (vc2Var = this.P4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float V1 = V1(motionEvent);
            if (action != 1 && action != 3) {
                if (vc2Var.v.contains((int) x, (int) V1)) {
                    if (action == 0) {
                        vc2Var.A = true;
                    }
                    if (vc2Var.A && (qw9Var = vc2Var.q) != null) {
                        qw9Var.setHotspot(x, V1);
                        vc2Var.q.setState(a1f.P);
                        vc2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (vc2Var.A && action == 1) {
                vc2Var.t();
                return true;
            } else {
                vc2Var.A = false;
            }
        }
        return false;
    }

    public void l1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.l1(android.graphics.Canvas):void");
    }

    public final int l2(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.W4;
            if (i2 < arrayList.size()) {
                gvc gvcVar = ((nd2) arrayList.get(i2)).t;
                if (gvcVar != null && gvcVar.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void l4() {
        dc7 dc7Var;
        int i;
        boolean z;
        xu9 xu9Var;
        ArrayList arrayList;
        if (this.wd && (dc7Var = this.W5) != null) {
            boolean z2 = false;
            if (dc7Var.Y1) {
                i = cn.f();
            } else {
                i = 0;
            }
            ac7 ac7Var = this.s3;
            if (ac7Var != null && (arrayList = ac7Var.f) != null) {
                this.mb = nn.update(i, (View) this, false, this.mb, (ArrayList<zb7>) arrayList);
            } else {
                id2 id2Var = this.Eb;
                if (id2Var != null && id2Var.j()) {
                    z = false;
                } else {
                    z = true;
                }
                this.mb = nn.update(i, this, z, this.mb, this.W5.C2);
            }
            dc7 dc7Var2 = this.W5;
            if (dc7Var2.D == 36 && (xu9Var = dc7Var2.z2) != null) {
                id2 id2Var2 = this.Eb;
                if (id2Var2 == null || !id2Var2.j()) {
                    z2 = true;
                }
                xu9Var.v = z2;
                this.W5.z2.a0(i);
            }
        }
    }

    public final boolean m0(MotionEvent motionEvent) {
        boolean z;
        dc7 dc7Var;
        TLRPC.Message message;
        boolean z2 = this.je;
        m61 m61Var = this.re;
        if (z2 && this.s3 != null) {
            RectF rectF = this.ke;
            if (!rectF.isEmpty() && this.W5 != null && !this.q1 && !h4()) {
                float x = motionEvent.getX();
                float V1 = V1(motionEvent);
                if (x >= rectF.left - nm.M(6.0f) && x <= rectF.right + nm.M(6.0f) && V1 >= rectF.top - nm.M(8.0f) && V1 <= rectF.bottom + nm.M(8.0f)) {
                    z = true;
                } else {
                    z = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (z) {
                        this.le = true;
                        m61Var.c(true);
                        return true;
                    }
                } else if (this.le) {
                    if (motionEvent.getAction() == 2) {
                        if (!z) {
                            this.le = false;
                            m61Var.c(false);
                            return true;
                        }
                    } else {
                        this.le = false;
                        m61Var.c(false);
                        if (motionEvent.getAction() == 1 && z && (message = (dc7Var = this.W5).k) != null) {
                            message.voiceTranscriptionExpanded = true;
                            int i = this.g6;
                            cn7.c0(i).j2(dc7.E0(dc7Var.k), dc7Var.j1(), dc7Var.k);
                            ex7 f = ex7.f(i);
                            Boolean bool = Boolean.TRUE;
                            f.k(ex7.C1, dc7Var, null, null, bool, bool);
                        }
                    }
                    return true;
                }
                return false;
            }
        }
        if (this.le) {
            this.le = false;
            m61Var.c(false);
        }
        return false;
    }

    public final void m1(Canvas canvas, RectF rectF) {
        float f;
        this.H4.rewind();
        this.H4.addRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.H4);
        dd2 dd2Var = this.X0;
        float alpha = dd2Var.getAlpha();
        if (this.W5.t4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        dd2Var.setAlpha(f * alpha);
        dd2Var.g(canvas);
        dd2Var.setAlpha(alpha);
        canvas.restore();
        Paint j2 = j2("paintChatTimeBackground");
        int alpha2 = j2.getAlpha();
        j2.setAlpha((int) (alpha2 * this.r4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, j2);
        j2.setAlpha(alpha2);
    }

    public final int m2(int i) {
        if (E2() && this.P1 == 3 && getMeasuredWidth() != 0) {
            return nm.M(77.0f) + (getCompactRight() - i);
        }
        return Integer.MAX_VALUE;
    }

    public jza m3() {
        return jza.e(this);
    }

    public final void m4(boolean r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.m4(boolean, boolean, boolean):void");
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
        if (j == j2 && ((this.O != null || ((message = this.W5.k) != null && message.paid_message_stars > 0)) && oha.B(this.g6).I(this.W5.j1()) && ((i = this.U3) == 1 || (i == 4 && this.P1 == 5)))) {
            this.V0 = true;
            getIconForCurrentState();
            radialProgress2.setIcon(6, false, true);
        }
        long j3 = this.D1;
        if (j3 > 0 && Math.abs(j3 - j2) > 1048576) {
            this.D1 = j2;
        }
        A0(j, j2);
    }

    public final boolean n0() {
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.D == 17) {
            TLRPC.MessageMedia s1 = dc7.s1(dc7Var.k);
            if (s1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) s1).results.has_unread_votes;
            }
        }
        return false;
    }

    public boolean n1(Canvas canvas) {
        ad2 ad2Var;
        dc7 dc7Var;
        int i;
        rn l;
        int i2;
        boolean z;
        rn l2;
        File file;
        sy9 v4 = v4();
        if (v4 != null) {
            ad2Var = this.ua;
        } else {
            ad2Var = null;
        }
        dd2 dd2Var = this.X0;
        dd2Var.H1 = ad2Var;
        if (v4 != null && (l2 = dd2Var.l()) != null && (file = l2.K) != null) {
            pz9.b(this.W5.I0().id, file, new xc2(this, (byte) 6));
        }
        dc7 dc7Var2 = this.W5;
        boolean z2 = false;
        if (dc7Var2 != null && dc7Var2.R3() && (l = dd2Var.l()) != null && (i2 = l.d[4]) > 0) {
            float l3 = 1.0f - Utilities.l(((i2 - 90) - l.o()) / 500.0f);
            if (l3 > 0.0f) {
                if (l3 < 1.0f) {
                    z = dd2Var.g(canvas);
                } else {
                    z = true;
                }
                dd2Var.X0 = true;
                float alpha = dd2Var.getAlpha();
                dd2Var.setAlpha(l3 * alpha);
                dd2Var.g(canvas);
                dd2Var.setAlpha(alpha);
                dd2Var.X0 = false;
                return z;
            }
        }
        boolean g = dd2Var.g(canvas);
        if (this.P1 == 4 && this.N5 && (dc7Var = this.W5) != null && dc7.Z4(dc7Var.k) && !this.lc && !dc7.H3(this.W5.k) && !this.W5.R3() && !this.W5.C5() && !PhotoViewer.O0(this.W5)) {
            rn l4 = dd2Var.l();
            if (l4 != null) {
                CharSequence charSequence = this.W5.z;
                if (charSequence != null && charSequence.length() > 0) {
                    z2 = true;
                }
                dc7 dc7Var3 = this.W5;
                if (z2) {
                    i = 10;
                } else {
                    i = 30;
                }
                n92.b(this, canvas, this.g6, dc7Var3, l4, dd2Var, i);
                return g;
            }
            n92.g(this);
            return g;
        }
        n92.g(this);
        return g;
    }

    public final boolean n2() {
        if (!this.E9) {
            if (!this.G9 || !E2()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n3(dc7 dc7Var) {
        long j;
        k2d b2;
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
        ged gedVar;
        TLRPC.Message message;
        boolean z4;
        xb7 xb7Var;
        bxb O0;
        dc7 primaryMessageObject = getPrimaryMessageObject();
        long d1 = dc7Var.d1();
        boolean z5 = dc7Var.r1;
        int i4 = this.g6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                k2d b22 = mk7.w1(dc7Var.K1).b2(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (b22 == null) {
                    replace = null;
                } else {
                    replace = faf.r(b22);
                }
            } else {
                TLRPC.Message message2 = dc7Var.k;
                if (message2.post_author != null) {
                    if (this.q6 && dc7Var.d1() == dc7.E0(dc7Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = dc7Var.k.post_author.replace("\n", "");
                    }
                } else {
                    zhc zhcVar = message2.fwd_from;
                    if (zhcVar != null) {
                        String str2 = zhcVar.post_author;
                        if (str2 != null) {
                            replace = str2.replace("\n", "");
                        } else if (zhcVar.imported) {
                            int i5 = zhcVar.date;
                            if (i5 == message2.date) {
                                replace = fj6.M0(2131748862, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", fj6.D0().B0().format(date), fj6.D0().o0().format(date));
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + fj6.M0(2131748862, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!dc7Var.c4() && d1 > 0 && dc7Var.k.post && (b2 = mk7.w1(i4).b2(Long.valueOf(d1))) != null) {
                        replace = jx2.m(0, b2.first_name, b2.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (dc7.E0(dc7Var.k) < j && (O0 = mk7.w1(i4).O0(Long.valueOf(-dc7.E0(dc7Var.k)))) != null && O0.signature_profiles && (dc7Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.W5.D3()) {
            mk7.w1(i4).b2(Long.valueOf(d1));
        }
        boolean I2 = dc7Var.I2();
        if (!dc7Var.r1 && !dc7Var.k.edit_hide) {
            if (this.O != null && (xb7Var = this.N) != null && !xb7Var.d.isEmpty()) {
                this.Wb = false;
                I2 = ((dc7) this.N.d.get(0)).I2();
                if (!((dc7) this.N.d.get(0)).k.edit_hide) {
                    int size = this.N.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        dc7 dc7Var2 = (dc7) this.N.d.get(i6);
                        if ((dc7Var2.k.flags & 32768) != 0 || dc7Var2.m3()) {
                            this.Wb = true;
                            break;
                        }
                    }
                }
            } else {
                if ((dc7Var.k.flags & 32768) == 0 && !dc7Var.m3()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.Wb = z4;
            }
        } else {
            this.Wb = false;
        }
        dc7 dc7Var3 = this.W5;
        boolean z6 = this.Wb;
        xb7 xb7Var2 = this.N;
        if (xb7Var2 != null) {
            ArrayList arrayList = xb7Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                dc7 dc7Var4 = (dc7) arrayList.get(i7);
                if (dc7Var4 != null && (message = dc7Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = dc7Var.k.edit_date;
        }
        String i42 = i4(dc7Var3, dc7Var, z6, i);
        if (this.W5.k.video_processing_pending) {
            i42 = fj6.a0(null, null, 2131745375, i42);
        }
        if (replace != null) {
            TLRPC.Message message3 = dc7Var.k;
            if (message3.via_business_bot_id != j) {
                this.ma = sh4.q(i42, ", ");
            } else {
                zhc zhcVar2 = message3.fwd_from;
                if (zhcVar2 != null && zhcVar2.imported) {
                    this.ma = h50.i(" ", i42);
                } else {
                    this.ma = h50.i(", ", i42);
                }
            }
        } else {
            this.ma = i42;
        }
        TLRPC.MessageMedia s1 = dc7.s1(this.W5.k);
        if ((s1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) s1).game_outcome != null) {
            TLRPC.MessageMedia s12 = dc7.s1(this.W5.k);
            if ((s12 instanceof TLRPC.TL_messageMediaDice) && (gedVar = ((TLRPC.TL_messageMediaDice) s12).game_outcome) != null) {
                j5 = gedVar.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", l9b.S0(j5), "  ", this.ma);
            this.ma = concat;
            f = -0.33f;
            this.ma = l9b.a1(concat, 0.55f, nm.M(-0.33f), 1.05f);
        } else {
            f = -0.33f;
        }
        if (dc7.E0(this.W5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            this.ma = TextUtils.concat("⭐️", nm.p0((int) j2, 0), "  ", this.ma);
            to2[] to2VarArr = new to2[1];
            boolean F2 = F2();
            CharSequence charSequence2 = this.ma;
            if (F2) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            this.ma = l9b.g1(false, charSequence2, 0.8f, to2VarArr, f2, nm.M(f) - (F2 ? 1 : 0), 0.94f);
            if (to2VarArr[0] != null && F2() && !L2()) {
                to2VarArr[0].x = 0.9f;
            }
        }
        TLRPC.Message message4 = this.W5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.ma = TextUtils.concat(fj6.M0(2131748100, null), ", ", this.ma);
            } else if (i3 == 15724800) {
                this.ma = TextUtils.concat(fj6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.ma);
            } else if (i3 == 7862400) {
                this.ma = TextUtils.concat(fj6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.ma);
            } else if (i3 == 2592000) {
                this.ma = TextUtils.concat(fj6.M0(2131748116, null), ", ", this.ma);
            } else if (i3 == 1209600) {
                this.ma = TextUtils.concat(fj6.M0(2131748132, null), ", ", this.ma);
            } else if (i3 == 604800) {
                this.ma = TextUtils.concat(fj6.M0(2131748101, null), ", ", this.ma);
            } else if (i3 == 86400) {
                this.ma = TextUtils.concat(fj6.M0(2131748131, null), ", ", this.ma);
            } else {
                this.ma = TextUtils.concat(fj6.a0(null, null, 2131748102, Integer.valueOf(i3)), ", ", this.ma);
            }
        }
        TextPaint textPaint = yle.N2;
        CharSequence charSequence3 = this.ma;
        if (charSequence3 == null) {
            length = 0;
        } else {
            length = charSequence3.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence3, 0, length));
        this.ia = ceil;
        this.ja = ceil;
        dc7 dc7Var5 = this.W5;
        if ((dc7Var5.r1 && dc7Var5.k.date == 2147483646) || dc7Var5.w1) {
            this.ia = ceil - nm.M(8.0f);
        }
        id2 id2Var = this.Eb;
        if (id2Var != null && id2Var.N() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = dc7Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.Ra = fj6.S(null, Math.max(1, message5.views));
            this.Qa = (int) Math.ceil(yle.N2.measureText(S2));
            this.ia = (int) (this.Qa + (((yle.N2.getTextSize() - nm.M(2.0f)) * yle.G3.getIntrinsicWidth()) / yle.G3.getIntrinsicHeight()) + nm.M(10.0f) + this.ia);
        }
        if (dc7Var.D == 20) {
            fj6 D0 = fj6.D0();
            TLRPC.MessageMedia messageMedia = dc7Var.k.media;
            String a0 = fj6.a0(null, null, 2131746943, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.La = a0;
            this.Ka = (int) Math.ceil(yle.p2.measureText(a0));
        }
        if (this.l6 && this.q6 && ((!this.u6 || this.s6) && I2 && !E2())) {
            this.Ua = fj6.S(null, getRepliesCount());
            this.Ta = (int) Math.ceil(yle.N2.measureText(S));
            this.ia = (int) (this.Ta + (((yle.N2.getTextSize() - nm.M(2.0f)) * yle.K3.getIntrinsicWidth()) / yle.K3.getIntrinsicHeight()) + nm.M(10.0f) + this.ia);
        } else {
            this.Ua = null;
        }
        if (this.w6) {
            this.ia = y69.v(3.0f, yle.O3.getIntrinsicWidth(), this.ia);
        }
        if (dc7Var.r1) {
            if (dc7Var.A4()) {
                this.ia = nm.M(18.0f) + this.ia;
            } else if (dc7Var.B4() && dc7Var.k.peer_id.channel_id != j && !dc7Var.N4()) {
                this.ia = nm.M(18.0f) + this.ia;
            }
        }
        if (this.W5.e6()) {
            this.R.getClass();
        }
        ksb effect = getEffect();
        long j6 = this.m0;
        if (effect != null) {
            j3 = effect.id;
        } else {
            j3 = j;
        }
        if (j6 != j3) {
            if (this.p0 == null) {
                id2 id2Var2 = this.Eb;
                if (id2Var2 != null && id2Var2.j()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.p0 = new an(nm.M(14.0f), 23, this, z3);
            }
            if (this.n0 == this.W5.j1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.p0.g(oz3.g(effect.emoticon), z2);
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
            this.n0 = this.W5.j1();
        }
        if (this.m0 != j && !this.W5.w1) {
            this.ia = nm.M(18.0f) + this.ia;
        }
        if (replace != null) {
            int i8 = this.d7;
            if (i8 == 0) {
                i8 = nm.M(1000.0f);
                this.d7 = i8;
            }
            int i9 = i8 - this.ia;
            if (E2() && (i9 = Math.min(i9, Math.min(nm.M(72.0f), (getCompactContentWidth() - this.ia) - nm.M(160.0f)))) < nm.M(40.0f)) {
                int indexOf = TextUtils.indexOf(this.ma, h50.i(", ", i42));
                if (indexOf >= 0) {
                    int ceil2 = (int) Math.ceil(yle.N2.measureText(", "));
                    this.ma = new SpannableStringBuilder(this.ma).delete(indexOf, indexOf + 2);
                    this.ja -= ceil2;
                    this.ia -= ceil2;
                }
                i9 = 0;
            }
            if (dc7Var.c4()) {
                if (dc7Var.D == 5) {
                    M = nm.M(20.0f);
                } else {
                    M = nm.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = oz3.m(replace, yle.N2.getFontMetricsInt(), false, null, 0);
            int ceil3 = (int) Math.ceil(yle.N2.measureText(m, 0, m.length()));
            this.la = Math.min(ceil3, i9);
            if (ceil3 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, yle.N2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil3;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (dc7Var.k.via_business_bot_id != j) {
                spannableStringBuilder.append(this.ma);
                spannableStringBuilder.append(charSequence);
            } else {
                spannableStringBuilder.append(charSequence);
                spannableStringBuilder.append(this.ma);
            }
            this.ma = spannableStringBuilder;
            this.ja += i2;
            this.ia += i2;
            return;
        }
        this.la = 0;
    }

    public final void n4() {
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
        dc7 dc7Var = this.W5;
        int i9 = dc7Var.D;
        float f5 = 0.0f;
        wd2 wd2Var = this.Vb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.P1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.V1) {
                int i11 = this.V6;
                if (!dc7Var.c4()) {
                    f7 = 17.0f;
                }
                this.y3 = nm.M(f7) + i11 + this.x3;
                int i12 = this.y0 - this.A3;
                if (this.L) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - nm.M(f6)) - this.Z1) - nm.M(17.0f);
                if (this.F7 && this.m9 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.z3 = nm.V1(M, nm.M(9.0f) + this.Gb, o3());
            } else {
                if (this.lc) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.W5.c4()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.y3 = nm.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.V6;
                    if (!dc7Var.c4() && !this.I6 && !this.M) {
                        f7 = 17.0f;
                    }
                    this.y3 = nm.M(f7) + i13 + this.x3;
                }
                int i14 = this.y0 - this.A3;
                if (this.L) {
                    f6 = 9.0f;
                }
                int M3 = i14 - nm.M(f6);
                if (this.F7 && this.m9 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                bf9 bf9Var = this.R;
                if (!bf9Var.p) {
                    i6 = bf9Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.z3 = nm.V1(M, nm.M(9.0f) + this.Gb, o3());
            }
        } else {
            if (wd2Var.g0) {
                f2 = wd2Var.n0;
                f3 = wd2Var.o0;
                f = wd2Var.q0;
            } else {
                dd2 dd2Var = this.X0;
                float f8 = dd2Var.O0;
                float f9 = dd2Var.P0;
                f = dd2Var.R0;
                f2 = f8;
                f3 = f9;
            }
            this.y3 = f2 + nm.M(5.0f) + this.x3;
            if (E2()) {
                float compactLeft = getCompactLeft() - getExtraTextX();
                if (D2()) {
                    f4 = this.Me;
                } else if (this.N != null && this.O != null) {
                    f4 = getLeft();
                } else {
                    f4 = 0.0f;
                }
                this.y3 = compactLeft - f4;
            }
            M = f3 + f + nm.M(6.0f);
            float M4 = f + nm.M(6.0f);
            ac7 ac7Var = this.s3;
            if (ac7Var == null) {
                i = 0;
            } else {
                i = -ac7Var.b();
            }
            this.z3 = nm.V1(M4, i - nm.M(4.0f), o3()) + f3;
            z = false;
        }
        this.y3 += getExtraTextX();
        dc7 dc7Var2 = this.W5;
        if (dc7Var2 != null && (i2 = dc7Var2.D) != 0 && i2 != 24 && !dc7Var2.J3() && !this.W5.E4()) {
            if (z && r2()) {
                this.z3 -= (1.0f - o3()) * (nm.M(16.0f) + this.v0.r);
            }
            if (z) {
                rd2 rd2Var = this.v0;
                if (rd2Var != null) {
                    i4 = rd2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = nm.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            ac7 ac7Var2 = this.s3;
            if (ac7Var2 != null) {
                i10 = nm.M(4.0f) + ac7Var2.c(wd2Var);
            }
            this.u0 = (int) ((f10 + nm.Y1(o3(), i10, nm.M(6.0f))) - wd2Var.k0);
        }
        dc7 dc7Var3 = this.W5;
        if (dc7Var3 != null && dc7Var3.D == 17) {
            float f11 = this.z3;
            vd2 vd2Var = this.A2;
            if (vd2Var != null) {
                f5 = vd2Var.q;
            }
            this.z3 = f11 + f5;
        }
    }

    @Override
    public final boolean o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.o():boolean");
    }

    public final boolean o0(float f, int i) {
        bf9 bf9Var = this.R;
        if (!bf9Var.H) {
            return false;
        }
        float y = getY() + bf9Var.c;
        if (y <= f || (y + bf9Var.m) - nm.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void o1(Canvas canvas) {
        if (this.J8 && this.I8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                p1(canvas);
            } catch (Throwable th) {
                ug4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.J8 = false;
                long j = this.W5.I0().id;
                yo8.b.remove(Long.valueOf(j));
                yo8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.Eb != null) {
                    nm.h3(new xc2(this, (byte) 9));
                }
            }
        }
    }

    public final boolean o2() {
        if (this.s3 != null) {
            return true;
        }
        return false;
    }

    public final float o3() {
        wd2 wd2Var = this.Vb;
        boolean z = wd2Var.I1;
        boolean z2 = this.z1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return nm.V1(f2, f, wd2Var.N1);
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        pd2 pd2Var;
        float f;
        Integer num;
        float f2;
        qr8 qr8Var;
        qr8 qr8Var2;
        he0 he0Var;
        super.onAttachedToWindow();
        zia ziaVar = this.vd;
        if (ziaVar != null) {
            ziaVar.a();
            this.vd = null;
        }
        zia ziaVar2 = new zia(ex7.f(this.g6), this);
        ziaVar2.b(ex7.G0);
        ziaVar2.d(ex7.o1);
        ziaVar2.d(ex7.n1);
        ziaVar2.d(ex7.r4);
        ziaVar2.d(ex7.Z2);
        this.vd = ziaVar2;
        dc7 dc7Var = this.W5;
        if (dc7Var != null) {
            dc7Var.k1 = false;
            xu9 xu9Var = dc7Var.z2;
            if (xu9Var != null) {
                xu9Var.b(this);
            }
        }
        xu9 xu9Var2 = this.Vb.M0;
        if (xu9Var2 != null) {
            xu9Var2.b(this);
        }
        ud2 ud2Var = this.o3;
        if (ud2Var != null && (he0Var = ud2Var.b) != null) {
            he0Var.e();
        }
        vd2 vd2Var = this.A2;
        if (vd2Var != null && (qr8Var2 = vd2Var.m) != null) {
            qr8Var2.a();
        }
        vd2 vd2Var2 = this.A2;
        if (vd2Var2 != null && (qr8Var = vd2Var2.n) != null) {
            qr8Var.a();
        }
        ArrayList arrayList = this.W4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((nd2) obj).a();
        }
        dc7 dc7Var2 = this.X5;
        if (dc7Var2 != null) {
            dc7Var2.k1 = false;
            pd2Var = this;
            pd2Var.N3(dc7Var2, this.Y5, this.a6, this.Z5, this.b6, this.c6);
            pd2Var.X5 = null;
            pd2Var.Y5 = null;
        } else {
            pd2Var = this;
        }
        CheckBoxBase checkBoxBase = pd2Var.p1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = pd2Var.o1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        hwe hweVar = pd2Var.i0;
        if (hweVar != null) {
            hweVar.a();
        }
        CheckBoxBase checkBoxBase3 = pd2Var.X7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (pd2Var.n7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = pd2Var.n7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        pd2Var.R0 = true;
        float f3 = 0.0f;
        pd2Var.ze = 0.0f;
        pd2Var.ye = 0.0f;
        pd2Var.u1 = 0;
        pd2Var.A4();
        dd2 dd2Var = pd2Var.I7;
        dd2Var.n0((View) pd2Var.getParent());
        dd2Var.H();
        jd2 jd2Var = pd2Var.cd;
        if (jd2Var != null) {
            jd2Var.b.H();
        }
        jd2 jd2Var2 = pd2Var.dd;
        if (jd2Var2 != null) {
            jd2Var2.b.H();
        }
        pd2Var.N();
        dc7 dc7Var3 = pd2Var.W5;
        if (dc7Var3 != null) {
            pd2Var.setAvatar(dc7Var3);
        }
        byte b = pd2Var.P1;
        if (b == 4 && pd2Var.N5) {
            boolean H = MediaController.x().H(pd2Var.W5);
            pd2Var.I1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            pd2Var.K1 = f2;
            pd2Var.J1 = (byte) 0;
        } else {
            pd2Var.I1 = false;
            pd2Var.K1 = 0.0f;
            if ((b == 4 || b == 2) && pd2Var.E1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            pd2Var.H1 = f;
        }
        if (pd2Var.getDelegate() != null && pd2Var.getDelegate().k2() != null) {
            zje k2 = pd2Var.getDelegate().k2();
            k2.getClass();
            if (pd2Var.getMessageObject() != null && pd2Var.getMessageObject().j1() == k2.w) {
                k2.W = pd2Var;
            }
        }
        if (pd2Var.P1 == 5) {
            boolean H2 = MediaController.x().H(pd2Var.W5);
            wc2 K1 = pd2Var.K1();
            if (H2) {
                f3 = 1.0f;
            }
            K1.h = f3;
        }
        bf9 bf9Var = pd2Var.R;
        ArrayList arrayList2 = bf9Var.s;
        bf9Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((ye9) arrayList2.get(i3)).a();
        }
        i64 i64Var = pd2Var.ac;
        if (i64Var != null) {
            i64Var.a();
        }
        xj5 xj5Var = pd2Var.d6;
        if (xj5Var != null) {
            ArrayList arrayList3 = xj5Var.c;
            if (!xj5Var.C) {
                xj5Var.C = true;
                jza jzaVar = xj5Var.l;
                if (jzaVar != null) {
                    jzaVar.b(xj5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    wj5 wj5Var = (wj5) arrayList3.get(i4);
                    if (!wj5Var.R) {
                        wj5Var.R = true;
                        wj5Var.f.H();
                    }
                }
            }
        }
        pd2Var.q4();
        dc7 dc7Var4 = pd2Var.W5;
        if (dc7Var4 != null && dc7Var4.D == 20 && pd2Var.Ja != null) {
            pd2Var.invalidate();
        }
        an anVar = pd2Var.cb;
        if (anVar != null) {
            anVar.a();
        }
        an anVar2 = pd2Var.db;
        if (anVar2 != null) {
            anVar2.a();
        }
        jza jzaVar2 = pd2Var.Ca;
        if (jzaVar2 != null) {
            if (jzaVar2.i) {
                jza m3 = pd2Var.m3();
                pd2Var.Ca = m3;
                Integer num2 = pd2Var.Da;
                if (num2 != null) {
                    m3.k.put(pd2Var, num2);
                }
            } else {
                jzaVar2.a(pd2Var);
            }
        } else {
            dc7 dc7Var5 = pd2Var.W5;
            if (dc7Var5 != null && dc7Var5.E2()) {
                jza m32 = pd2Var.m3();
                pd2Var.Ca = m32;
                if (m32 != null && (num = pd2Var.Da) != null) {
                    m32.k.put(pd2Var, num);
                }
            }
        }
        cl1 cl1Var = pd2Var.s;
        if (cl1Var != null) {
            ArrayList arrayList4 = cl1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((bl1) arrayList4.get(i5)).a();
            }
        }
        mdb mdbVar = pd2Var.i1;
        if (mdbVar != null) {
            for (int i6 = 0; i6 < mdbVar.b; i6++) {
                mdbVar.c[i6].b(pd2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        td2 td2Var;
        he0 he0Var;
        yz2 yz2Var;
        qr8 qr8Var;
        qr8 qr8Var2;
        super.onDetachedFromWindow();
        n92.g(this);
        J1();
        zia ziaVar = this.vd;
        if (ziaVar != null) {
            ziaVar.a();
            this.vd = null;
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
        vd2 vd2Var = this.A2;
        if (vd2Var != null && (qr8Var2 = vd2Var.m) != null) {
            qr8Var2.b.J();
            qr8Var2.y.e();
        }
        vd2 vd2Var2 = this.A2;
        if (vd2Var2 != null && (qr8Var = vd2Var2.n) != null) {
            qr8Var.b.J();
            qr8Var.y.e();
        }
        vd2 vd2Var3 = this.A2;
        if (vd2Var3 != null && (yz2Var = vd2Var3.j) != null) {
            yz2Var.b();
            this.A2.j = null;
        }
        xu9 xu9Var = this.W5.z2;
        if (xu9Var != null) {
            xu9Var.f(this);
        }
        wd2 wd2Var = this.Vb;
        xu9 xu9Var2 = wd2Var.M0;
        if (xu9Var2 != null) {
            xu9Var2.f(this);
        }
        ArrayList arrayList = this.W4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((nd2) obj).b();
        }
        ud2 ud2Var = this.o3;
        if (ud2Var != null && (he0Var = ud2Var.b) != null) {
            he0Var.f();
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
        xj5 xj5Var = this.d6;
        if (xj5Var != null) {
            xj5Var.f();
        }
        this.I7.J();
        jd2 jd2Var = this.cd;
        if (jd2Var != null) {
            jd2Var.b.J();
        }
        jd2 jd2Var2 = this.dd;
        if (jd2Var2 != null) {
            jd2Var2.b.J();
        }
        hwe hweVar = this.i0;
        if (hweVar != null) {
            hweVar.b();
        }
        N();
        if (this.M3 && (td2Var = this.w0) != null && td2Var.d != null && td2Var.e != null) {
            zt5 z = zt5.z();
            String str = this.w0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.M3 = false;
        }
        mdb mdbVar = this.i1;
        if (mdbVar != null) {
            mdbVar.a(this);
        }
        bu3.q(this.g6).v(this);
        if (getDelegate() != null && getDelegate().k2() != null) {
            zje k2 = getDelegate().k2();
            k2.getClass();
            if (getMessageObject() != null && getMessageObject().j1() == k2.w) {
                k2.W = null;
            }
        }
        wd2Var.w0 = false;
        if (MediaController.x().H(this.W5)) {
            r60 r60Var = yle.X4;
            if (r60Var == null) {
                r60Var = new r60();
                yle.X4 = r60Var;
            }
            r60Var.i = null;
        }
        ValueAnimator valueAnimator = this.hc;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.hc.cancel();
        }
        this.R.p();
        this.gc = false;
        i64 i64Var = this.ac;
        if (i64Var != null) {
            i64Var.g();
        }
        an anVar = this.cb;
        if (anVar != null) {
            anVar.b();
        }
        an anVar2 = this.db;
        if (anVar2 != null) {
            anVar2.b();
        }
        jza jzaVar = this.Ca;
        if (jzaVar != null) {
            jzaVar.b(this);
        }
        cl1 cl1Var = this.s;
        if (cl1Var != null) {
            ArrayList arrayList2 = cl1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                bl1 bl1Var = (bl1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = bl1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].J();
                        i4++;
                    }
                }
            }
        }
        ej2.e().h(this.Ad);
    }

    @Override
    public void onDraw(Canvas canvas) {
        f1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        ew9 C4 = C4();
        int i = 0;
        if (C4 != null && motionEvent.isFromSource(8194)) {
            float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.l0 + this.x0;
            motionEvent.offsetLocation(-this.r0, -topicSeparatorTopPadding);
            Rect rect = C4.b;
            if (C4.j0 != null && C4.k0) {
                motionEvent.offsetLocation((-rect.left) + C4.p0, -rect.top);
                try {
                    if (motionEvent.getX() >= 0.0f && motionEvent.getX() < C4.v0() && motionEvent.getY() >= 0.0f && motionEvent.getY() < C4.o0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C4.j0.m(motionEvent, z);
                } finally {
                    motionEvent.offsetLocation(rect.left - C4.p0, rect.top);
                }
            }
            motionEvent.offsetLocation(this.r0, topicSeparatorTopPadding);
        }
        int x = (int) motionEvent.getX();
        int V1 = (int) V1(motionEvent);
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            while (true) {
                SparseArray sparseArray = this.kc;
                if (i >= sparseArray.size()) {
                    break;
                } else if (((Rect) sparseArray.valueAt(i)).contains(x, V1)) {
                    int keyAt = sparseArray.keyAt(i);
                    if (keyAt != this.yc) {
                        this.yc = keyAt;
                        A3(keyAt, 32768, null);
                    }
                    return true;
                } else {
                    i++;
                }
            }
        } else if (motionEvent.getAction() == 10) {
            this.yc = 0;
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean r28, int r29, int r30, int r31, int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        pd2 pd2Var;
        int i3;
        dc7 dc7Var = this.W5;
        boolean z = true;
        if (dc7Var != null && (dc7Var.J() || this.b4 != nm.q.y)) {
            this.F0 = true;
            dc7 dc7Var2 = this.W5;
            this.W5 = null;
            pd2Var = this;
            pd2Var.O3(dc7Var2, this.N, this.I, this.H, this.J);
            pd2Var.F0 = false;
        } else {
            pd2Var = this;
        }
        pd2Var.y4();
        int M = (((((pd2Var.c0 + pd2Var.j0) + pd2Var.l0) + pd2Var.y0) + pd2Var.A0) + pd2Var.h0) - nm.M(pd2Var.getCompactReactionsTrimDp());
        hw1 draftMessageMeasureController = pd2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null) {
            dc7 dc7Var3 = pd2Var.W5;
            int compactMessageSpacing = pd2Var.getCompactMessageSpacing();
            if (draftMessageMeasureController.a(dc7Var3)) {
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
                pd2Var.Dd = Math.max(0, i3 - M);
                pd2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
            }
        }
        i3 = M;
        pd2Var.Dd = Math.max(0, i3 - M);
        pd2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.S6) {
            dc7 dc7Var = this.W5;
            if (dc7Var != null && (charSequence2 = dc7Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.W5.v);
                return;
            }
            dc7 dc7Var2 = this.W5;
            if (dc7Var2 != null && (charSequence = dc7Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.W5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
        dc7 dc7Var = this.W5;
        if (dc7Var != null && imageReceiver == this.X0 && dc7Var.V2()) {
            this.Eb.S(this.W5);
        }
    }

    public final int p0() {
        return pg4.I(this.g6).n(getFilename());
    }

    public final void p1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.p1(android.graphics.Canvas):void");
    }

    public final boolean p2() {
        if (E2() && this.W5.z2()) {
            return true;
        }
        return false;
    }

    public final boolean p3(int i) {
        if ((this.P6 & i) != 0) {
            return true;
        }
        return false;
    }

    public final void p4() {
        bxb bxbVar;
        if (this.W5 != null) {
            int i = this.g6;
            mk7 w1 = mk7.w1(i);
            zhc zhcVar = this.W5.k.fwd_from;
            long e = t9f.h(i).e();
            if (zhcVar != null && (zhcVar.from_id instanceof hlc) && (dc7.E0(this.W5.k) == e || dc7.E0(this.W5.k) == 1271266957)) {
                this.Wa = mk7.w1(i).O0(Long.valueOf(zhcVar.from_id.channel_id));
                return;
            }
            if (zhcVar != null) {
                if (dc7.E0(this.W5.k) == 489000) {
                    long n = gj3.n(zhcVar.from_id);
                    if (n >= 0) {
                        this.Va = w1.b2(Long.valueOf(n));
                        return;
                    } else {
                        this.Wa = w1.O0(Long.valueOf(-n));
                        return;
                    }
                }
                ukc ukcVar = zhcVar.saved_from_peer;
                if (ukcVar != null) {
                    long j = ukcVar.user_id;
                    if (j != 0) {
                        if (!this.n6) {
                            ukc ukcVar2 = zhcVar.from_id;
                            if (ukcVar2 instanceof llc) {
                                this.Va = w1.b2(Long.valueOf(ukcVar2.user_id));
                                return;
                            }
                        }
                        this.Va = w1.b2(Long.valueOf(j));
                        return;
                    } else if (ukcVar.channel_id != 0) {
                        if (this.W5.x4()) {
                            ukc ukcVar3 = zhcVar.from_id;
                            if (ukcVar3 instanceof llc) {
                                this.Va = w1.b2(Long.valueOf(ukcVar3.user_id));
                                return;
                            }
                        }
                        this.Wa = w1.O0(Long.valueOf(zhcVar.saved_from_peer.channel_id));
                        return;
                    } else {
                        long j2 = ukcVar.chat_id;
                        if (j2 != 0) {
                            ukc ukcVar4 = zhcVar.from_id;
                            if (ukcVar4 instanceof llc) {
                                this.Va = w1.b2(Long.valueOf(ukcVar4.user_id));
                                return;
                            } else {
                                this.Wa = w1.O0(Long.valueOf(j2));
                                return;
                            }
                        }
                        return;
                    }
                } else if ((zhcVar.from_id instanceof llc) && (zhcVar.imported || dc7.E0(this.W5.k) == e)) {
                    this.Va = w1.b2(Long.valueOf(zhcVar.from_id.user_id));
                    return;
                }
            }
            if (zhcVar != null && !TextUtils.isEmpty(zhcVar.saved_from_name) && (zhcVar.imported || dc7.E0(this.W5.k) == e)) {
                k2d k2dVar = new k2d();
                this.Va = k2dVar;
                k2dVar.first_name = zhcVar.saved_from_name;
            } else if (zhcVar != null && !TextUtils.isEmpty(zhcVar.from_name) && (zhcVar.imported || dc7.E0(this.W5.k) == e)) {
                k2d k2dVar2 = new k2d();
                this.Va = k2dVar2;
                k2dVar2.first_name = zhcVar.from_name;
            } else {
                long E0 = dc7.E0(this.W5.k);
                long d1 = this.W5.d1();
                bxb bxbVar2 = null;
                if (gj3.y(d1)) {
                    bxbVar = w1.O0(Long.valueOf(-d1));
                } else {
                    bxbVar = null;
                }
                if (gj3.y(E0)) {
                    bxbVar2 = w1.O0(Long.valueOf(-E0));
                }
                if (gj3.B(dc7.E0(this.W5.k))) {
                    if (this.W5.c4()) {
                        this.Va = t9f.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat c1 = w1.c1(Integer.valueOf((int) (dc7.E0(this.W5.k) & 4294967295L)));
                    if (c1 != null) {
                        this.Va = w1.b2(Long.valueOf(c1.user_id));
                    }
                } else if (gj3.D(d1) && (!this.W5.k.post || (bxbVar != null && bxbVar.signature_profiles))) {
                    this.Va = w1.b2(Long.valueOf(d1));
                } else if (this.W5.k.post && bxbVar2 != null && !bxbVar2.signature_profiles) {
                    this.Wa = bxbVar2;
                } else if (gj3.y(d1)) {
                    this.Wa = bxbVar;
                } else {
                    TLRPC.Message message = this.W5.k;
                    if (message.post) {
                        this.Wa = w1.O0(Long.valueOf(message.peer_id.channel_id));
                    }
                }
            }
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        pd2 pd2Var;
        ArrayList arrayList;
        id2 id2Var = this.Eb;
        int i2 = 0;
        if (id2Var != null && id2Var.g2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                F0(false);
                return true;
            } else if (this.W5.D == 16) {
                this.Eb.b2(this, this.Y3, this.Z3);
                return true;
            } else {
                E0();
                return true;
            }
        }
        if (i == 2131296267) {
            G0();
        } else if (i == 2131296264) {
            id2 id2Var2 = this.Eb;
            if (id2Var2 != null) {
                if (this.W5.D == 16) {
                    id2Var2.z(this, 0.0f, 0.0f);
                } else {
                    id2Var2.b2(this, this.Y3, this.Z3);
                }
            }
        } else {
            if (i == 2131296265) {
                id2 id2Var3 = this.Eb;
                if (id2Var3 != null) {
                    bxb bxbVar = this.gb;
                    if (bxbVar != null) {
                        pd2Var = this;
                        id2Var3.b0(pd2Var, bxbVar, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                    } else {
                        pd2Var = this;
                        k2d k2dVar = pd2Var.eb;
                        if (k2dVar != null) {
                            id2Var3.W1(pd2Var, k2dVar, pd2Var.k1, pd2Var.l1);
                        } else if (pd2Var.hb != null) {
                            id2Var3.Y0(pd2Var);
                        }
                    }
                }
            } else {
                pd2Var = this;
                if (i == 2131296270) {
                    id2 id2Var4 = pd2Var.Eb;
                    if (id2Var4 != null) {
                        id2Var4.F(pd2Var);
                    }
                } else if (i == 2131296263 && pd2Var.Eb != null && (arrayList = pd2Var.W5.C2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        zb7 zb7Var = (zb7) obj;
                        if (zb7Var.R) {
                            pd2Var.Eb.t1(zb7Var);
                            break;
                        }
                    }
                }
            }
            if ((!dc7.f5(pd2Var.W5.k) || pd2Var.W5.u4() || (pd2Var.W5.W3() && MediaController.x().H(pd2Var.W5))) && pd2Var.L4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        pd2Var = this;
        if (!dc7.f5(pd2Var.W5.k)) {
        }
        return true;
    }

    public final void q0(Bitmap bitmap, boolean z) {
        boolean Z4 = dc7.Z4(this.W5.k);
        dd2 dd2Var = this.X0;
        if (Z4) {
            if (MediaController.x().H(this.W5)) {
                dd2Var.x0 = false;
                dd2Var.v0();
                return;
            }
            dd2Var.x0 = true;
            dd2Var.u0(false);
            return;
        }
        if (z) {
            dc7 dc7Var = MediaController.x().y0;
            if (dc7Var != null && dc7Var.u4()) {
                z = false;
            } else {
                z = true;
            }
        }
        dd2Var.x0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            dd2Var.c0 = null;
            dd2Var.e0 = null;
            dd2Var.f0 = null;
            dd2Var.g0 = null;
            dd2Var.d1.setShader(null);
            dd2Var.s0(bitmapDrawable);
            dd2Var.p1 = true;
            dd2Var.l1 = 0.0f;
            dd2Var.w0(dd2Var.q0);
        }
        if (z) {
            dd2Var.u0(false);
        } else {
            dd2Var.v0();
        }
    }

    public final void q1(Canvas canvas, int i) {
        int i2;
        ac7 ac7Var;
        dc7 dc7Var;
        id2 id2Var = this.Eb;
        int i3 = 0;
        if (id2Var != null) {
            if (!id2Var.p1(this, 1)) {
                this.G4 = null;
                ArrayList arrayList = this.F4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.F4.size(); i4++) {
                        ld2 ld2Var = (ld2) this.F4.get(i4);
                        if (!ld2Var.a.d()) {
                            ld2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle Y = this.Eb.Y(this);
                if (Y != this.G4) {
                    this.G4 = Y;
                    uh6 uh6Var = this.E4;
                    if (uh6Var != null) {
                        uh6Var.a();
                        this.E4 = null;
                    }
                    uh6 uh6Var2 = new uh6();
                    this.E4 = uh6Var2;
                    uh6Var2.D = true;
                    ed6 ed6Var = new ed6(true);
                    this.E4.l(ed6Var);
                    this.E4.j(5.0f);
                    ?? obj = new Object();
                    obj.a = this.E4;
                    obj.b = -3;
                    ArrayList arrayList2 = this.F4;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        this.F4 = arrayList2;
                    }
                    arrayList2.add(obj);
                    if (this.G4 != null && !M1(obj, ed6Var, this.s2, -2) && (((ac7Var = this.s3) == null || !N1(obj, ed6Var, ac7Var.f)) && (dc7Var = this.W5) != null)) {
                        N1(obj, ed6Var, dc7Var.C2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.F4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            dc7 dc7Var2 = this.W5;
            if (dc7Var2 != null && dc7Var2.c4()) {
                i2 = yle.xc;
            } else {
                i2 = yle.we;
            }
            int u0 = yle.u0(i2, this.Dc);
            while (i3 < this.F4.size()) {
                ld2 ld2Var2 = (ld2) this.F4.get(i3);
                if (ld2Var2.b == i) {
                    uh6 uh6Var3 = ld2Var2.a;
                    uh6Var3.g(yle.q1(0.85f, u0), yle.q1(2.0f, u0), yle.q1(3.5f, u0), yle.q1(6.0f, u0));
                    uh6Var3.draw(canvas);
                    invalidate();
                    if (uh6Var3.c()) {
                        this.F4.remove(i3);
                        i3--;
                    }
                }
                i3++;
            }
        }
    }

    public final boolean q2() {
        if (E2()) {
            dc7 dc7Var = this.W5;
            if (dc7Var.D != 27 && !dc7Var.E4() && !p2()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean q3() {
        dc7 dc7Var;
        if (!E2()) {
            if (!this.l6 || this.o6 || ((this.N6 && !this.r6) || (dc7Var = this.W5) == null || dc7Var.c4() || !this.W5.A5())) {
                dc7 dc7Var2 = this.W5;
                if (dc7Var2 == null || dc7.E0(dc7Var2.k) != 489000) {
                    dc7 dc7Var3 = this.W5;
                    if (dc7Var3 != null) {
                        if (dc7Var3.m2 || dc7Var3.k.guestchat_via_from != null) {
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

    public final void q4() {
        Window window;
        if (this.ac == null) {
            Activity X = nm.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                i64 i64Var = new i64(window, new ad2(this));
                this.ac = i64Var;
                if (this.R0) {
                    i64Var.a();
                }
            }
        }
        i64 i64Var2 = this.ac;
        if (i64Var2 != null) {
            i64Var2.k();
        }
    }

    public final void r1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.r1(android.graphics.Canvas):void");
    }

    public final boolean r2() {
        rd2 rd2Var = this.v0;
        if (rd2Var != null && rd2Var.b) {
            return true;
        }
        return false;
    }

    public final void r3(Canvas canvas) {
        od2 od2Var = this.Q6;
        if (od2Var != null && this.ha != null) {
            od2Var.e.set(-nm.M(4.0f), -nm.M(4.0f), nm.M(4.0f) + this.ia, nm.M(6.0f) + this.ha.getHeight());
            od2 od2Var2 = this.Q6;
            RectF rectF = od2Var2.e;
            Matrix matrix = od2Var2.j;
            canvas.getMatrix(matrix);
            matrix.mapRect(rectF);
        }
    }

    public final void r4(dc7 dc7Var) {
        boolean z;
        boolean z2;
        String D;
        int i = 0;
        this.J8 = false;
        if (dc7Var.D == 9 && this.P1 == 1 && !this.R1 && this.N == null && this.O == null) {
            TLRPC.Document I0 = dc7Var.I0();
            int i2 = this.g6;
            ks3 ks3Var = yo8.a;
            if (!mk7.w1(i2).r4.M0.f && I0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(I0.mime_type) || ((D = pg4.D(I0)) != null && D.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = I0.size;
                    if (j > 0 && j <= 2097152 && !yo8.c.containsKey(Long.valueOf(I0.id))) {
                        if (this.I8 == null) {
                            this.I8 = new wo8();
                        }
                        this.P8 = this.j7 - nm.M(11.0f);
                        to8 to8Var = (to8) yo8.b.get(Long.valueOf(I0.id));
                        if (to8Var != null) {
                            try {
                                this.N8 = this.I8.f(to8Var, this.P8);
                                z = true;
                            } catch (Throwable th) {
                                ug4.g(th, true);
                                long j2 = I0.id;
                                yo8.b.remove(Long.valueOf(j2));
                                yo8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.P8;
                            Paint paint = wo8.B;
                            this.N8 = Math.round((i3 * 7.0f) / 5.0f);
                            yo8.b(this.g6, dc7Var, new ac2(this, dc7Var, (byte) 5));
                            z = false;
                        }
                        this.L8 = z;
                        if (this.Gb == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.K8 = z2;
                        if (!z2) {
                            i = nm.M(6.0f);
                        }
                        this.Gb += this.N8 + i;
                        this.J8 = true;
                    }
                }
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

    public final int s0(dc7 dc7Var, xb7 xb7Var, boolean z) {
        xb7 xb7Var2 = xb7Var;
        dd2 dd2Var = this.X0;
        dd2Var.s0 = true;
        dd2 dd2Var2 = this.I7;
        dd2Var2.s0 = true;
        ImageReceiver imageReceiver = this.b8;
        imageReceiver.s0 = true;
        ImageReceiver imageReceiver2 = this.N7;
        imageReceiver2.s0 = true;
        int i = 0;
        if (xb7Var2 != null) {
            ArrayList arrayList = xb7Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != xb7Var2.f.size()) {
                    xb7Var2.a();
                }
                this.we = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    dc7 dc7Var2 = (dc7) arrayList.get(i);
                    ub7 e = xb7Var2.e(dc7Var2);
                    if (e != null && (e.l & 1) != 0) {
                        N3(dc7Var2, xb7Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.v3)) {
                            n4();
                            this.we = (int) (i2 + this.z3);
                            this.xe = this.s3;
                        }
                        i2 = this.y0 + this.A0 + i2;
                    }
                    i++;
                    xb7Var2 = xb7Var;
                }
                return i2;
            }
        }
        N3(dc7Var, xb7Var, false, false, false, false);
        dd2Var.s0 = false;
        dd2Var2.s0 = false;
        imageReceiver.s0 = false;
        imageReceiver2.s0 = false;
        n4();
        return this.y0 + this.A0;
    }

    public void s1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.lc;
        float f2 = 1.0f;
        bf9 bf9Var = this.R;
        if (z2) {
            bf9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.b5 && w2()) {
            if (bf9Var.a > 0.0f) {
                T3();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (bf9Var.a > 0.0f ? 1 : (bf9Var.a == 0.0f ? 0 : -1));
            wd2 wd2Var = this.Vb;
            if (i <= 0 && wd2Var.x0 && this.O == null && !this.lc) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + wd2Var.j0);
                bf9Var.A = 0.0f;
                bf9Var.B = false;
                if (wd2Var.h) {
                    f2 = wd2Var.N1;
                }
                bf9Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                bf9Var.A = 0.0f;
                bf9Var.B = false;
                if (wd2Var.h) {
                    f2 = wd2Var.N1;
                }
                bf9Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final boolean s2() {
        ule uleVar = this.Dc;
        if (uleVar != null) {
            return uleVar.g();
        }
        return yle.X.e();
    }

    public final ed6 s3() {
        ed6 ed6Var;
        ArrayList arrayList = this.C4;
        if (!arrayList.isEmpty()) {
            ed6Var = (ed6) arrayList.get(0);
            arrayList.remove(0);
        } else {
            ed6Var = new ed6(true);
        }
        ed6Var.reset();
        this.D4.add(ed6Var);
        return ed6Var;
    }

    public final void s4() {
        boolean z;
        String l0;
        double d;
        double d2;
        double d3;
        qr8 qr8Var;
        qr8 qr8Var2;
        dc7 dc7Var = this.W5;
        if (dc7Var != null) {
            gd2 gd2Var = this.Cc;
            if (gd2Var != null && gd2Var.rewindCount != 0 && gd2Var.rewindByBackSeek) {
                dc7Var.b0 = gd2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.W5.g4()) {
                vd2 vd2Var = this.A2;
                if (vd2Var != null && (qr8Var2 = vd2Var.m) != null) {
                    qr8Var2.p(true);
                }
                vd2 vd2Var2 = this.A2;
                if (vd2Var2 != null && (qr8Var = vd2Var2.n) != null) {
                    qr8Var.p(true);
                }
            }
            byte b = this.P1;
            ed2 ed2Var = this.J4;
            int i = 0;
            double d4 = 0.0d;
            if (b == 4) {
                if (ed2Var != null) {
                    ed2Var.a();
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
                rn l = this.X0.l();
                if (l != null) {
                    dc7 dc7Var2 = this.W5;
                    int i2 = l.d[4] / 1000;
                    dc7Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = dc7Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !dc7Var2.C5() && dc7.Z4(this.W5.k) && l.s()) {
                        this.Eb.c0(this.W5);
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
                    if (this.Eb != null && l.o() >= 3000) {
                        this.Eb.s0();
                    }
                }
                if (this.S4 != d3) {
                    String h0 = nm.h0((int) d3, false, false);
                    this.I3 = (int) Math.ceil(yle.w2.measureText(h0));
                    this.D3 = new StaticLayout(h0, yle.w2, this.I3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.S4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.lc;
            z8a z8aVar = this.K4;
            if (z3) {
                if (this.I4) {
                    if (!z8aVar.f) {
                        z8aVar.g(true, this.W5.b0);
                    }
                } else {
                    if (!ed2Var.e) {
                        ed2Var.g(this.W5.b0);
                        ed2Var.q = this.W5.g0;
                    }
                    ed2Var.a();
                }
                TLRPC.Document I0 = this.W5.I0();
                if (I0 != null) {
                    for (int i3 = 0; i3 < I0.attributes.size(); i3++) {
                        u0c u0cVar = I0.attributes.get(i3);
                        if (u0cVar instanceof b1c) {
                            d2 = u0cVar.duration;
                            break;
                        }
                    }
                }
                d2 = 0.0d;
                long j = this.nd;
                if (j >= 0) {
                    d2 = j;
                } else if (MediaController.x().H(this.W5)) {
                    d2 = Math.max(0.0d, d2 - this.W5.i0);
                }
                if (this.S4 != d2) {
                    this.S4 = d2;
                    String h02 = nm.h0((int) d2, true, false);
                    this.T4 = (int) Math.ceil(yle.N2.measureText(h02));
                    this.R4 = new StaticLayout(h02, yle.N2, this.T4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                float f = this.W5.b0;
                if (f != 0.0f) {
                    this.xc = f;
                    if (f > 0.9f) {
                        this.xc = 1.0f;
                    }
                }
                invalidate();
            } else if (this.Q1 != null) {
                if (this.I4) {
                    if (!z8aVar.f) {
                        z8aVar.g(true, this.W5.b0);
                    }
                    z = true;
                } else {
                    if (!ed2Var.e) {
                        ed2Var.g(this.W5.b0);
                        ed2Var.q = this.W5.g0;
                    }
                    ed2Var.i(this.W5);
                    z = false;
                }
                byte b2 = this.P1;
                if (b2 == 5) {
                    z = true;
                }
                if (b2 == 3) {
                    long j2 = this.nd;
                    if (j2 >= 0) {
                        d = j2;
                    } else if (!MediaController.x().H(this.W5)) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= this.Q1.attributes.size()) {
                                break;
                            }
                            u0c u0cVar2 = this.Q1.attributes.get(i4);
                            if (u0cVar2 instanceof TLRPC.TL_documentAttributeAudio) {
                                d4 = u0cVar2.duration;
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
                        String h03 = nm.h0((int) d, true, false);
                        this.T4 = (int) Math.ceil(yle.H2.measureText(h03));
                        this.R4 = new StaticLayout(h03, yle.H2, this.T4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double P0 = this.W5.P0();
                    if (MediaController.x().H(this.W5)) {
                        i = this.W5.i0;
                    }
                    double d5 = i;
                    if (this.S4 != d5) {
                        this.S4 = d5;
                        this.R4 = new StaticLayout(nm.l0(i, (int) P0), yle.H2, (int) Math.ceil(yle.H2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                    z2 = z;
                }
                if (z2) {
                    invalidate();
                }
            }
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
        if (this.Tb) {
            this.Ub = f;
            invalidate();
        } else {
            super.setAlpha(f);
        }
        ub7 ub7Var = this.O;
        if ((ub7Var != null && (ub7Var.c != 0 || ub7Var.a != 0)) || ((this.x && !dc7.f5(this.W5.k)) || this.Y7 == null || this.Z7 == null)) {
            ub7 ub7Var2 = this.O;
            if (ub7Var2 != null) {
                int i = ub7Var2.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return;
                }
            }
            this.R.getClass();
        }
        invalidate();
    }

    public void setAnimationOffsetX(float f) {
        if (this.ze != f) {
            this.ze = f;
            A4();
        }
    }

    public void setAvatar(dc7 dc7Var) {
        if (dc7Var != null) {
            if (!this.M6 && !q2() && !p2()) {
                this.Xa = null;
                return;
            }
            Drawable drawable = dc7Var.n2;
            dd2 dd2Var = this.I7;
            if (drawable != null) {
                dd2Var.e0(drawable);
                return;
            }
            k2d k2dVar = this.Va;
            sd0 sd0Var = this.J7;
            if (k2dVar != null) {
                TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                if (userProfilePhoto != null) {
                    this.Xa = userProfilePhoto.photo_small;
                } else {
                    this.Xa = null;
                }
                sd0Var.p(k2dVar);
                dd2Var.T(this.Va, sd0Var, null, tuh.e(360928), 1, false);
                return;
            }
            bxb bxbVar = this.Wa;
            if (bxbVar != null) {
                TLRPC.ChatPhoto chatPhoto = bxbVar.photo;
                if (chatPhoto != null) {
                    this.Xa = chatPhoto.photo_small;
                } else {
                    this.Xa = null;
                }
                if (bxbVar.signature_profiles && dc7.E0(dc7Var.k) != 1271266957) {
                    long n = gj3.n(dc7Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = dc7Var.K1;
                    if (i >= 0) {
                        k2d b2 = mk7.w1(i2).b2(Long.valueOf(n));
                        sd0Var.p(b2);
                        dd2Var.S(b2, sd0Var, null);
                        return;
                    }
                    bxb O0 = mk7.w1(i2).O0(Long.valueOf(-n));
                    sd0Var.o(O0);
                    dd2Var.S(O0, sd0Var, null);
                    return;
                }
                sd0Var.o(this.Wa);
                dd2Var.S(this.Wa, sd0Var, null);
            } else if (dc7Var.E4()) {
                TLRPC.Photo photo = dc7Var.V0;
                if (photo != null) {
                    dd2Var.b0(au5.i(pg4.y(photo.sizes, nm.M(50.0f), false, null, true), dc7Var.V0), "50_50", sd0Var, null, null, 0);
                }
            } else {
                this.Xa = null;
                sd0Var.j(dc7Var.d1(), null, null, null);
                dd2Var.b0(null, null, sd0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.setBackgroundTopY(boolean):void");
    }

    public void setCompactAfterOwn(boolean z) {
        this.Ge = z;
    }

    public void setCompactAfterService(boolean z) {
        this.He = z;
    }

    public void setCompactAfterUnread(boolean z) {
        this.Ie = z;
    }

    public void setDelegate(id2 id2Var) {
        this.Eb = id2Var;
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
        if (this.l9 != z) {
            this.l9 = z;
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
            t4();
            if (this.I4) {
                this.K4.o = M2();
            } else {
                this.J4.p = M2();
            }
            invalidate();
            if (getParent() != null) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setImageCoords(RectF rectF) {
        M3(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public void setInstantButtonPressed(boolean z) {
        m61 m61Var = this.K2;
        if (m61Var == null) {
            m61Var = new m61(this);
            this.K2 = m61Var;
        }
        this.J2 = z;
        m61Var.c(z);
    }

    public void setInvalidateListener(Runnable runnable) {
        this.Cd = runnable;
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

    public void setMessageObjectInternal(defpackage.dc7 r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.setMessageObjectInternal(dc7):void");
    }

    public void setOverrideInvalidate(Runnable runnable) {
        this.Bd = runnable;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        t4();
        if (this.I4) {
            this.K4.o = M2();
        } else {
            this.J4.p = M2();
        }
        invalidate();
    }

    public void setResourcesProvider(ule uleVar) {
        this.Dc = uleVar;
        this.Q.b = uleVar;
        RadialProgress2 radialProgress2 = this.T0;
        if (radialProgress2 != null) {
            radialProgress2.F = uleVar;
        }
        RadialProgress2 radialProgress22 = this.U0;
        if (radialProgress22 != null) {
            radialProgress22.F = uleVar;
        }
        ky9 ky9Var = this.j3;
        if (ky9Var != null) {
            ky9Var.n = uleVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.Be = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        sh4.b(this, z);
    }

    public void setScrimReaction(Integer num) {
        this.R.z = num;
    }

    public void setSelectedBackgroundProgress(float f) {
        this.Lb = f;
        invalidate();
    }

    public void setShowTopic(boolean z) {
        if (this.Jd != z) {
            this.Jd = z;
            B2();
            invalidate();
        }
    }

    public void setSlidingOffset(float f) {
        if (this.ye != f) {
            this.ye = f;
            A4();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Gc;
            if (i >= arrayList.size()) {
                break;
            }
            ((kza) arrayList.get(i)).invalidateSelf();
            i++;
        }
        ac7 ac7Var = this.s3;
        if (ac7Var != null && ac7Var.f != null) {
            for (int i2 = 0; i2 < this.s3.f.size(); i2++) {
                zb7 zb7Var = (zb7) this.s3.f.get(i2);
                for (int i3 = 0; i3 < zb7Var.y.size(); i3++) {
                    ((kza) zb7Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            for (int i4 = 0; i4 < getMessageObject().C2.size(); i4++) {
                zb7 zb7Var2 = (zb7) getMessageObject().C2.get(i4);
                for (int i5 = 0; i5 < zb7Var2.y.size(); i5++) {
                    ((kza) zb7Var2.y.get(i5)).invalidateSelf();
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

    public final void t0(pd2 pd2Var) {
        if (pd2Var == null) {
            return;
        }
        pd2Var.l6 = this.l6;
        pd2Var.y6 = this.y6;
        pd2Var.n6 = this.n6;
        pd2Var.o6 = this.o6;
        pd2Var.p6 = this.p6;
        pd2Var.q6 = this.q6;
        pd2Var.r6 = this.r6;
        pd2Var.s6 = this.s6;
        pd2Var.t6 = this.t6;
        pd2Var.u6 = this.u6;
        pd2Var.v6 = this.v6;
        pd2Var.w6 = this.w6;
        pd2Var.z6 = this.z6;
        pd2Var.A6 = this.A6;
        pd2Var.B6 = this.B6;
        pd2Var.e7 = this.e7;
        pd2Var.f7 = this.f7;
        pd2Var.g7 = this.g7;
        pd2Var.h7 = this.h7;
        pd2Var.i7 = this.i7;
    }

    public final boolean t1(Canvas canvas) {
        boolean z = this.lc;
        float f = 1.0f;
        bf9 bf9Var = this.R;
        if (z) {
            bf9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.b5 || !w2()) {
            return false;
        }
        if (bf9Var.a > 0.0f) {
            T3();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (bf9Var.a > 0.0f ? 1 : (bf9Var.a == 0.0f ? 0 : -1));
        wd2 wd2Var = this.Vb;
        if (i <= 0 && wd2Var.x0 && this.O == null && !this.lc) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + wd2Var.j0);
            if (wd2Var.h) {
                f = wd2Var.N1;
            }
            bf9Var.e(canvas, f);
            canvas.restore();
        } else {
            if (wd2Var.h) {
                f = wd2Var.N1;
            }
            bf9Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final boolean t2() {
        dc7 dc7Var = this.W5;
        if ((dc7Var != null && dc7Var.D2()) || this.S5) {
            return true;
        }
        return false;
    }

    public final db7 t3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        db7 db7Var = (db7) i2(str);
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.c4() && e3()) {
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
            ule uleVar = this.Dc;
            int i5 = q2g.c[0];
            if (uleVar != null) {
                i2 = uleVar.j(i5);
            } else {
                i2 = yle.dm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (uleVar != null) {
                    o = uleVar.a();
                } else {
                    o = yle.I.o();
                }
                int b = q2g.b(uleVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int s = yle.s(i3, b);
                if (r1 != 0) {
                    s = yle.s(s, yle.u0(yle.Mc, uleVar));
                }
                valueOf = Integer.valueOf(s);
            }
            if (valueOf != null) {
                db7[] db7VarArr = this.Pc;
                if (db7VarArr == null) {
                    db7VarArr = new db7[4];
                    this.Pc = db7VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (db7VarArr[i6] == null) {
                    db7VarArr[i6] = new db7(i, true, r1, this.Dc);
                }
                db7 db7Var2 = this.Pc[i6];
                db7Var2.w = valueOf;
                return db7Var2;
            }
        }
        return db7Var;
    }

    public final void t4() {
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

    public final boolean u() {
        if (this.W5.E2() && !this.W5.O0 && this.ya == 0.0f && this.Y0.m() != null) {
            return false;
        }
        return true;
    }

    public final void u0(pd2 pd2Var) {
        jza jzaVar;
        if (pd2Var != null && (jzaVar = pd2Var.Ca) != null) {
            int i = (Integer) jzaVar.k.get(pd2Var);
            if (i == null) {
                i = 0;
            }
            this.Da = i;
            jza jzaVar2 = this.Ca;
            if (jzaVar2 != null) {
                jzaVar2.k.put(this, i);
            }
        }
    }

    public final void u1(Canvas canvas, xu9 xu9Var, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (xu9Var != null && f > 0.0f && xu9Var.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.r0, this.x0);
            xu9Var.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final boolean u2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.u2():boolean");
    }

    public final void u3() {
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.C2 != null) {
            for (int i = 0; i < this.W5.C2.size(); i++) {
                zb7 zb7Var = (zb7) this.W5.C2.get(i);
                qw9 qw9Var = zb7Var.W;
                if (qw9Var != null) {
                    qw9Var.setCallback(this);
                    zb7Var.W.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.s3 != null) {
            for (int i2 = 0; i2 < this.s3.f.size(); i2++) {
                zb7 zb7Var2 = (zb7) this.s3.f.get(i2);
                qw9 qw9Var2 = zb7Var2.W;
                if (qw9Var2 != null) {
                    qw9Var2.setCallback(this);
                    zb7Var2.W.setState(StateSet.NOTHING);
                }
            }
        }
        if (E2()) {
            invalidate();
        }
    }

    public final void u4() {
        dc7 dc7Var;
        int i;
        float f;
        int compactAvatarColumnDp;
        float f2;
        int i2;
        if (!this.W5.e6()) {
            return;
        }
        bf9 bf9Var = this.R;
        if (!bf9Var.p) {
            ub7 ub7Var = this.O;
            if (ub7Var != null) {
                int i3 = ub7Var.l;
                if ((i3 & 8) == 0 || (i3 & 1) == 0) {
                    return;
                }
            }
            dc7 dc7Var2 = this.W5;
            int i4 = 0;
            if (dc7Var2.D != 19 && !dc7Var2.S2() && !this.W5.Y2()) {
                float f3 = 11.0f;
                if (this.W5.c4()) {
                    bf9Var.b = nm.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.lc) {
                    int M = nm.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.M) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    int M2 = nm.M(nm.Y1(getVideoTranscriptionProgress(), 0, i2)) + M;
                    bf9Var.b = M2;
                    bf9Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * nm.M(9.0f)));
                } else {
                    int M3 = nm.M((this.I6 || !this.M) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    bf9Var.b = M3;
                    if (this.I6) {
                        bf9Var.b = M3 - nm.M(9.0f);
                    }
                }
            } else if (this.W5.c4()) {
                bf9Var.b = (getMeasuredWidth() - bf9Var.o) - nm.M(16.0f);
            } else {
                bf9Var.b = getCurrentBackgroundLeft();
            }
            if (E2()) {
                float compactLeft = getCompactLeft();
                if (D2()) {
                    f2 = this.Me;
                } else if (this.N != null && this.O != null) {
                    f2 = getLeft();
                } else {
                    f2 = 0.0f;
                }
                bf9Var.b = (int) (compactLeft - f2);
            }
            if (!this.W5.c4() && this.O != null && !E2()) {
                float f4 = bf9Var.b;
                if (q3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                bf9Var.b = (int) (f4 - (nm.M(64 - compactAvatarColumnDp) * this.h7));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - nm.M(10 - getCompactReactionsTrimDp())) - bf9Var.m;
            bf9Var.c = backgroundDrawableBottom;
            if (this.F7) {
                if (E2()) {
                    i4 = getCommentButtonHeight();
                } else {
                    if (this.W5.D == 29 && o2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i4 = nm.M(f);
                }
            }
            int i5 = backgroundDrawableBottom - i4;
            bf9Var.c = i5;
            if (this.k7 && (!this.aa || !this.U1 || this.P1 != 3)) {
                bf9Var.c = i5 - nm.M(16.0f);
            }
            if (this.W5.D != 9 && !e3() && this.s3 != null && (((i = (dc7Var = this.W5).D) != 2 && i != 17 && (!dc7Var.b4() || !this.aa || this.R1)) || ((this.O != null && this.N != null) || this.W5.D == 29))) {
                bf9Var.c -= nm.M(14.0f);
            }
            bf9Var.c += bf9Var.k;
            if (E2()) {
                bf9Var.c -= nm.M(4.0f);
            }
        }
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.v():void");
    }

    public final void v0(pd2 pd2Var) {
        pd2Var.X3(this.od, this.qd, this.rd, this.sd, this.td, this.O0, this.P0, this.Qb, this.Rb, this.pd);
    }

    public final void v1(Canvas canvas) {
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
        dd2 dd2Var;
        float f12;
        Path path;
        cmi cmiVar;
        if (this.mc) {
            f = nm.M(4.0f);
        } else {
            f = 0.0f;
        }
        if (MediaController.x().H(this.W5) && MediaController.x().G()) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.uc) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f13 = this.oc;
        if (z) {
            if (f13 != 1.0f) {
                float f14 = f13 + 0.07272727f;
                this.oc = f14;
                if (f14 > 1.0f) {
                    this.oc = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f13 != 0.0f) {
            float f15 = f13 - 0.10666667f;
            this.oc = f15;
            if (f15 < 0.0f) {
                this.oc = 0.0f;
            } else {
                invalidate();
            }
        }
        float f16 = this.pc;
        if (z2) {
            if (f16 != 1.0f) {
                float f17 = f16 + 0.10666667f;
                this.pc = f17;
                if (f17 > 1.0f) {
                    this.pc = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f16 != 0.0f) {
            float f18 = f16 - 0.10666667f;
            this.pc = f18;
            if (f18 < 0.0f) {
                this.pc = 0.0f;
            } else {
                invalidate();
            }
        }
        if (z) {
            f2 = nm.H.getInterpolation(this.oc);
        } else {
            f2 = this.oc;
        }
        wd2 wd2Var = this.Vb;
        if (wd2Var.n2) {
            boolean z3 = this.mc;
            float f19 = wd2Var.N1;
            if (!z3) {
                f19 = 1.0f - f19;
            }
            f = nm.M(4.0f) * f19;
        }
        float M = (nm.M(16.0f) * f2) + f;
        sy9 v4 = v4();
        float O = nm.O(1.5f) + M;
        int i = (this.oc > 0.0f ? 1 : (this.oc == 0.0f ? 0 : -1));
        dd2 dd2Var2 = this.X0;
        if (i > 0) {
            float f20 = dd2Var2.Q0;
            float f21 = f20 / 2.0f;
            if (v4 != null) {
                c2 = 1;
                path = v4.e(dd2Var2.O0, dd2Var2.P0, f20);
            } else {
                c2 = 1;
                path = null;
            }
            cmi cmiVar2 = yle.mm;
            if (cmiVar2 == null) {
                ?? obj = new Object();
                f4 = 1.5f;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, so2.p(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                obj.b = radialGradient;
                Paint paint = new Paint();
                obj.c = paint;
                c = 0;
                obj.d = new Matrix();
                paint.setShader(radialGradient);
                yle.mm = obj;
                cmiVar = obj;
            } else {
                c = 0;
                f4 = 1.5f;
                cmiVar = cmiVar2;
            }
            float q = dd2Var2.q();
            float r = dd2Var2.r();
            float f22 = this.oc;
            f5 = 0.10666667f;
            Paint paint2 = (Paint) cmiVar.c;
            f7 = 2.0f;
            Matrix matrix = (Matrix) cmiVar.d;
            f3 = 0.0f;
            f6 = 1.0f;
            int i2 = ((int) q) + (((int) r) << 12) + (((int) f21) << 24);
            if (i2 != cmiVar.a) {
                cmiVar.a = i2;
                matrix.reset();
                float f23 = f21 / 100.0f;
                matrix.setTranslate(q, r);
                matrix.preScale(f23, f23);
                ((RadialGradient) cmiVar.b).setLocalMatrix(matrix);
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
        float O2 = nm.O(f4) + dd2Var2.O0 + M;
        float O3 = nm.O(f4) + dd2Var2.P0 + M;
        float v = (dd2Var2.v() - nm.O(f4)) - M;
        float w = (dd2Var2.w() - nm.O(f4)) - M;
        RectF rectF = this.i4;
        rectF.set(O2, O3, v, w);
        if (this.nc == f6 && (this.U1 || getVideoTranscriptionProgress() <= f3)) {
            alpha = -1;
        } else {
            alpha = yle.e2.getAlpha();
            Paint paint3 = yle.e2;
            float f24 = this.nc;
            if (!this.U1) {
                f8 = f6 - getVideoTranscriptionProgress();
            } else {
                f8 = f6;
            }
            paint3.setAlpha((int) (f24 * f8 * alpha));
        }
        fef fefVar = this.Bc;
        if (fefVar != null && fefVar.j) {
            float f25 = dd2Var2.O0;
            float f26 = dd2Var2.P0;
            fefVar.setBounds((int) f25, (int) f26, (int) (f25 + dd2Var2.Q0), (int) (f26 + dd2Var2.R0));
            this.Bc.draw(canvas);
        }
        int alpha2 = yle.e2.getAlpha();
        float strokeWidth = yle.e2.getStrokeWidth();
        if (this.nc == f6) {
            f9 = this.W5.b0;
        } else {
            f9 = this.xc;
        }
        if (f2 > f3) {
            float width = rectF.width() / f7;
            yle.e2.setStrokeWidth((0.5f * strokeWidth * this.oc) + strokeWidth);
            yle.e2.setAlpha((int) (alpha2 * this.oc * 0.3f));
            if (v4 != null) {
                float f27 = dd2Var2.O0;
                float f28 = dd2Var2.P0;
                float f29 = dd2Var2.Q0;
                ry9 ry9Var = v4.k;
                dd2Var = dd2Var2;
                ry9Var.a(v4.a.a, f27, f28, f29, O);
                canvas.drawPath(ry9Var.a, yle.e2);
            } else {
                dd2Var = dd2Var2;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, yle.e2);
            }
            yle.e2.setAlpha(alpha2);
            if (v4 != null) {
                ry9 ry9Var2 = v4.k;
                ry9Var2.a(v4.a.a, dd2Var.O0, dd2Var.P0, dd2Var.Q0, O);
                f10 = O;
                float[] fArr = ry9Var2.b;
                float floor = (f9 - ((float) Math.floor(f9))) * 512.0f;
                int i3 = (int) floor;
                float f30 = floor - i3;
                int i4 = (i3 + 384) % 512;
                int i5 = i4 << 1;
                float f31 = fArr[i5];
                int i6 = ((i4 + 1) % 512) << 1;
                float z4 = sh4.z(fArr[i6], f31, f30, f31);
                float[] fArr2 = this.ta;
                fArr2[c] = z4;
                float f32 = fArr[i5 + 1];
                float z5 = sh4.z(fArr[i6 + 1], f32, f30, f32);
                fArr2[c2] = z5;
                this.sc = z4;
                this.tc = z5;
            } else {
                f10 = O;
                double d = ((-360.0f) * f9) + 180.0f;
                double d2 = width;
                this.sc = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
                this.tc = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            }
            yle.g2.setColor(-1);
            Paint paint4 = yle.g2;
            float f33 = f6;
            float min = Math.min(f33, f2) * 255.0f;
            if (!this.U1) {
                f12 = f33 - getVideoTranscriptionProgress();
            } else {
                f12 = 1.0f;
            }
            paint4.setAlpha((int) (min * f12));
            canvas.drawCircle(this.sc, this.tc, (nm.M(3.0f) * this.pc) + (nm.M(5.0f) * f2) + nm.M(3.0f), yle.g2);
        } else {
            f10 = O;
        }
        float f34 = this.wc;
        if (f34 != f3) {
            float f35 = f34 - f5;
            this.wc = f35;
            if (f35 < f3) {
                f11 = f3;
                this.wc = f11;
            } else {
                f11 = f3;
                invalidate();
            }
        } else {
            f11 = f3;
        }
        if (this.wc != f11) {
            if (alpha == -1) {
                alpha = yle.e2.getAlpha();
            }
            float f36 = alpha2;
            yle.e2.setAlpha((int) ((1.0f - this.wc) * f36));
            w1(canvas, v4, f10, f9);
            yle.e2.setAlpha((int) (f36 * this.wc));
            w1(canvas, v4, f10, this.vc);
        } else {
            w1(canvas, v4, f10, f9);
        }
        if (alpha != -1) {
            yle.e2.setAlpha(alpha);
        }
        yle.e2.setStrokeWidth(strokeWidth);
    }

    public final boolean v2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd2.v2():boolean");
    }

    public final void v3() {
        jd2 jd2Var = this.kd;
        if (jd2Var != null) {
            qw9 qw9Var = jd2Var.s;
            if (qw9Var != null) {
                qw9Var.setState(StateSet.NOTHING);
            }
            this.kd.e.c(false);
            this.kd = null;
            invalidate();
        }
    }

    public final sy9 v4() {
        qz9 roundVideoTimeline;
        long j;
        int i;
        ry ryVar;
        if (!this.lc || (roundVideoTimeline = getRoundVideoTimeline()) == null) {
            return null;
        }
        if (this.ra == null) {
            this.ra = new sy9();
        }
        if (MediaController.x().H(this.W5) && (ryVar = MediaController.x().P0) != null && ryVar.d && (!this.W5.h5() || this.Zb.c >= 1.0f)) {
            j = MediaController.x().A(this.W5);
        } else {
            j = -1;
        }
        if (j < 0) {
            rn l = this.X0.l();
            if (l != null) {
                on onVar = l.n;
                if (onVar != null) {
                    i = onVar.e;
                } else {
                    i = -1;
                }
                j = i;
            } else {
                j = 0;
            }
        }
        this.ra.f(roundVideoTimeline, Math.max(0L, j));
        return this.ra;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        qw9 qw9Var;
        or8 or8Var;
        ar8 ar8Var;
        jd2 jd2Var;
        jd2 jd2Var2;
        jd2 jd2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.M2;
            if (drawable != drawableArr[0] && drawable != this.E3 && drawable != drawableArr[1]) {
                sd2 sd2Var = this.b1;
                if (sd2Var != null) {
                    qw9Var = sd2Var.x;
                } else {
                    qw9Var = null;
                }
                if (drawable == qw9Var || drawable == this.b3 || drawable == this.wb || ((drawable != null && (((jd2Var = this.cd) != null && drawable == jd2Var.s) || (((jd2Var2 = this.dd) != null && drawable == jd2Var2.s) || ((jd2Var3 = this.Md) != null && drawable == jd2Var3.s)))) || ((this.R != null && (drawable instanceof uo)) || (drawable instanceof uh6)))) {
                    return true;
                }
                vd2 vd2Var = this.A2;
                if (vd2Var == null || (ar8Var = vd2Var.l) == null || (drawable != ar8Var && drawable != ar8Var.a)) {
                    ArrayList arrayList = this.W4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        nd2 nd2Var = (nd2) obj;
                        if (nd2Var.w != drawable && ((or8Var = nd2Var.x) == null || (drawable != or8Var && drawable != or8Var.a && drawable != or8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void w0() {
        if (this.s7 == null) {
            this.s7 = new ImageReceiver[3];
            this.t7 = new sd0[3];
            this.u7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.s7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.s7[i].o0(nm.M(12.0f));
                    this.t7[i] = new sd0((ule) null);
                    this.t7[i].s(nm.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void w1(Canvas canvas, sy9 sy9Var, float f, float f2) {
        if (sy9Var == null) {
            Paint paint = yle.e2;
            canvas.drawArc(this.i4, -90.0f, f2 * 360.0f, false, paint);
            return;
        }
        Path path = this.sa;
        if (path == null) {
            path = new Path();
            this.sa = path;
        }
        Path path2 = path;
        dd2 dd2Var = this.X0;
        sy9Var.h(dd2Var.O0, dd2Var.P0, dd2Var.Q0, f, f2, path2);
        canvas.drawPath(this.sa, yle.e2);
    }

    public final boolean w2() {
        dc7 dc7Var = this.W5;
        if (dc7Var != null && dc7Var.e6()) {
            ub7 ub7Var = this.O;
            if (ub7Var != null) {
                int i = ub7Var.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return false;
                }
            }
            this.R.getClass();
            return true;
        }
        return false;
    }

    public final void w3() {
        qd2 qd2Var = this.z2;
        if (qd2Var != null) {
            qd2Var.h = false;
        }
        m61 m61Var = this.sb;
        if (m61Var != null) {
            m61Var.c(false);
        }
        Drawable drawable = this.M2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        qd2 qd2Var2 = this.z2;
        if (qd2Var2 != null && qd2Var2.g != null) {
            for (int i = 0; i < this.z2.g.size(); i++) {
                kd2 kd2Var = (kd2) this.z2.g.get(i);
                m61 m61Var2 = kd2Var.f;
                if (m61Var2 != null) {
                    m61Var2.c(false);
                }
                qw9 qw9Var = kd2Var.g;
                if (qw9Var != null) {
                    qw9Var.setState(StateSet.NOTHING);
                }
            }
        }
    }

    public final void w4(dc7 dc7Var) {
        String str;
        CharSequence concat;
        int i;
        if (dc7Var != null && dc7Var.C5()) {
            int i2 = 0;
            if (!dc7Var.y4()) {
                concat = null;
            } else {
                TLRPC.Message message = dc7Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (dc7Var.e3 == null) {
                        dc7Var.e3 = new SpannableString("v");
                        to2 to2Var = new to2(2131231993, 0);
                        to2Var.r = -nm.M(3.0f);
                        to2Var.I = nm.M(13.0f);
                        SpannableString spannableString = dc7Var.e3;
                        spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(dc7Var.e3, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(dc7Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = oq1.o(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (dc7Var.f3 == null) {
                        dc7Var.f3 = new SpannableString("p");
                        to2 to2Var2 = new to2(2131232580, 0);
                        to2Var2.r = nm.M(1.0f);
                        to2Var2.I = nm.M(13.0f);
                        SpannableString spannableString2 = dc7Var.f3;
                        spannableString2.setSpan(to2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(dc7Var.f3, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(yle.w2.measureText((String) charSequence));
                    this.I3 = ceil;
                    this.D3 = new StaticLayout(TextUtils.ellipsize(charSequence, yle.w2, ceil, TextUtils.TruncateAt.END), yle.w2, this.I3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = yle.x2;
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

    public final void x(int i, int i2, int i3) {
        int p1;
        boolean z;
        int i4;
        boolean z2;
        xu9 xu9Var;
        boolean z3;
        if (this.W5.E4()) {
            this.j7 = nm.M(31.0f) + i3;
        } else if (D4()) {
            this.j7 = nm.M(31.0f) + i3;
        } else {
            bf9 bf9Var = this.R;
            if (!bf9Var.p) {
                p1 = bf9Var.r;
            } else {
                p1 = this.W5.p1();
            }
            boolean z4 = false;
            if (!bf9Var.p) {
                if (i - p1 >= i2 && !this.W5.x2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.X1) {
                    this.y0 = nm.M(14.0f) + this.y0;
                }
            } else if ((this.y1 || ((!this.U1 || this.W5.E4()) && !r2() && !this.V1 && !this.W1 && !this.X1)) && i - p1 >= i2 && !this.W5.x2) {
                z = false;
            } else {
                z = true;
            }
            if (this.W5.U4()) {
                z = true;
            }
            if (bf9Var.p && (xu9Var = this.W5.z2) != null) {
                ArrayList arrayList = xu9Var.h;
                ArrayList arrayList2 = xu9Var.g;
                if (!arrayList2.isEmpty() && !xu9Var.d && !xu9Var.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((qt9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((tt9) h50.g(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            dc7 dc7Var = this.W5;
            if ((dc7Var.G2 && bf9Var.p) || ((dc7Var.K2 && bf9Var.p) || dc7Var.J3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (bf9Var.p && e3() && !TextUtils.isEmpty(this.W5.z) && !this.z1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!J2() && (!p2() || !this.H || G2())) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.y0 = nm.M(i4) + this.y0;
                    this.k7 = true;
                }
                int M = nm.M(31.0f) + Math.max(i3, p1);
                this.j7 = M;
                boolean c4 = this.W5.c4();
                int i6 = this.ia;
                if (c4) {
                    i6 += nm.M(17.0f);
                }
                this.j7 = zt6.e(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - p1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.j7 = nm.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.j7 = nm.M(31.0f) + Math.max(i3, p1 + i2);
                }
            }
            if (E2()) {
                this.j7 = nm.M(31.0f) + i;
            }
        }
    }

    public final int x0(int i, dc7 dc7Var) {
        TLRPC.Document I0;
        d5d d5dVar;
        boolean z;
        int i2;
        wc2 wc2Var;
        wc2 wc2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = dc7Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            I0 = messageMedia.document;
            this.Q1 = I0;
        } else if (dc7Var.D == 0) {
            TLRPC.MessageMedia s1 = dc7.s1(dc7Var.k);
            if (s1 == null) {
                d5dVar = null;
            } else {
                d5dVar = s1.webpage;
            }
            if (d5dVar == null) {
                I0 = null;
            } else {
                I0 = d5dVar.document;
            }
            this.Q1 = I0;
        } else {
            I0 = dc7Var.I0();
            this.Q1 = I0;
        }
        int i4 = 0;
        if (I0 != null) {
            double d = 0.0d;
            if (dc7.e5(I0)) {
                K1();
                this.P1 = (byte) 3;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.Q1.attributes.size()) {
                        break;
                    }
                    u0c u0cVar = this.Q1.attributes.get(i5);
                    if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                        d = u0cVar.duration;
                        break;
                    }
                    i5++;
                }
                Typeface typeface = nm.a;
                yle.H2.measureText("00:00");
                this.d7 = i3 - nm.M(18.0f);
                n3(dc7Var);
                int M = nm.M(174.0f) + this.ia;
                if (!this.U1) {
                    this.j7 = Math.min(i3, M + ((int) Math.ceil(yle.H2.measureText(nm.h0((int) d, true, false)))));
                }
                this.K4.m = dc7Var;
                return 0;
            } else if (dc7.Y4(this.Q1)) {
                this.P1 = (byte) 4;
                if (!dc7Var.C5()) {
                    s4();
                    String j0 = nm.j0(this.Q1.size, false, false);
                    this.l3 = (int) Math.ceil(yle.w2.measureText(j0));
                    this.k3 = new StaticLayout(j0, yle.w2, this.l3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (dc7.X3(this.Q1)) {
                K1();
                this.P1 = (byte) 5;
                int M2 = i3 - nm.M(92.0f);
                if (M2 < 0) {
                    M2 = nm.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(dc7Var.D1(true).replace('\n', ' '), yle.I2, i6 - nm.M(12.0f), truncateAt);
                wc2 wc2Var3 = this.Q4;
                TextPaint textPaint = yle.I2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                wc2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.Q4.d.getLineCount() > 0) {
                    this.Q4.e = -((int) Math.ceil(wc2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.Q4.d.getLineWidth(0);
                    if (nm.M(104.0f) + lineWidth > this.j7) {
                        this.j7 = nm.M(104.0f) + lineWidth;
                    }
                }
                this.Q4.f = new StaticLayout(TextUtils.ellipsize(dc7Var.B1(true).replace('\n', ' '), yle.J2, i6, truncateAt), yle.J2, i6, alignment, 1.0f, 0.0f, false);
                if (this.Q4.f.getLineCount() > 0) {
                    this.Q4.g = -((int) Math.ceil(wc2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.Q4.f.getLineWidth(0);
                    if (nm.M(104.0f) + lineWidth2 > this.j7) {
                        this.j7 = nm.M(104.0f) + lineWidth2;
                    }
                }
                while (true) {
                    if (i4 >= this.Q1.attributes.size()) {
                        break;
                    }
                    u0c u0cVar2 = this.Q1.attributes.get(i4);
                    if (u0cVar2 instanceof TLRPC.TL_documentAttributeAudio) {
                        d = u0cVar2.duration;
                        break;
                    }
                    i4++;
                }
                int i7 = (int) d;
                int ceil = (int) Math.ceil(yle.H2.measureText(nm.l0(i7, i7)));
                this.d7 = this.j7 - nm.M(28.0f);
                return ceil;
            } else if (dc7.G3(this.Q1, dc7Var.L2())) {
                this.P1 = (byte) 2;
                if (!dc7Var.C5()) {
                    String M0 = fj6.M0(2131753924, "AttachGif");
                    this.I3 = (int) Math.ceil(yle.w2.measureText(M0));
                    TextPaint textPaint2 = yle.w2;
                    int i8 = this.I3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.D3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = nm.j0(this.Q1.size, false, false);
                    this.l3 = (int) Math.ceil(yle.w2.measureText(j02));
                    this.k3 = new StaticLayout(j02, yle.w2, this.l3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.Q1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.Q1.mime_type.toLowerCase().startsWith("video/mp4"))) || dc7.k3(this.Q1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.R1 = z;
                if (!z) {
                    i3 += nm.M(30.0f);
                }
                int i9 = i3;
                this.P1 = (byte) 1;
                String D = pg4.D(this.Q1);
                if (D.length() == 0) {
                    D = fj6.M0(2131753928, "AttachDocument");
                }
                StaticLayout c = mab.c(D, yle.A2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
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
                int min = Math.min(i9 - nm.M(30.0f), (int) Math.ceil(yle.w2.measureText("000.0 mm / ".concat(nm.j0(this.Q1.size, false, false)))));
                this.I3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(nm.j0(this.Q1.size, false, false) + " " + pg4.C(this.Q1), yle.w2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.I3 < 0) {
                        this.I3 = nm.M(10.0f);
                    }
                    this.D3 = new StaticLayout(ellipsize2, yle.w2, this.I3 + nm.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                if (this.R1) {
                    this.k4 = pg4.y(dc7Var.p0, 320, false, null, false);
                    this.l4 = pg4.y(dc7Var.p0, 40, false, null, false);
                    if (this.W5.L3() || (bu3.q(this.g6).l() & 1) == 0) {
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
                        dd2 dd2Var = this.X0;
                        dd2Var.J0 = true;
                        dd2Var.K0 = true;
                    }
                    this.n4 = "86_86_b";
                    this.X0.X(au5.f(photoSize, dc7Var.n0), "86_86", au5.f(this.l4, dc7Var.n0), this.n4, this.m4, 0L, null, dc7Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void x1(Canvas canvas, Integer num, float f, boolean z) {
        ub7 ub7Var = this.O;
        if (ub7Var != null) {
            int i = ub7Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        bf9 bf9Var = this.R;
        bf9Var.getClass();
        bf9Var.A = f;
        bf9Var.B = z;
        bf9Var.d(canvas, this.Vb.N1, num);
    }

    public final boolean x2() {
        int selectionOverlayColor = getSelectionOverlayColor();
        if (selectionOverlayColor != 0 && selectionOverlayColor != -65536) {
            return true;
        }
        return false;
    }

    public final void x3(int i) {
        ld6 ld6Var;
        ld6 ld6Var2 = this.A4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < ld6Var2.a; i2++) {
                if (((Pair) ((ArrayList) ld6Var2.e).get(i2)).second == valueOf) {
                    ld6Var2.k(i2);
                }
            }
        } else {
            ld6Var2.e(true);
        }
        rd2 rd2Var = this.v0;
        if (rd2Var != null && (ld6Var = rd2Var.i) != null) {
            ld6Var.e(true);
        }
        this.w4 = null;
        rd2 rd2Var2 = this.v0;
        if (rd2Var2 != null) {
            rd2Var2.j = null;
        }
        if (this.x4 != null) {
            if (this.B4 == i || i == -1) {
                this.x4 = null;
                this.B4 = -1;
                this.Qc = false;
                this.Rc = false;
                invalidate();
            }
        }
    }

    public final void x4() {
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
        int i10 = -nm.M(i + 92);
        int m2 = m2(this.M4);
        wd2 wd2Var = this.Vb;
        boolean z = wd2Var.x0;
        ed2 ed2Var = this.J4;
        z8a z8aVar = this.K4;
        float f2 = 10.0f;
        if (z && ((b = this.P1) == 3 || b == 7)) {
            int min = Math.min(m2, this.j7);
            int min2 = Math.min(m2, (int) ((this.j7 - wd2Var.l0) + wd2Var.m0));
            int min3 = Math.min(m2, (int) ((this.j7 - wd2Var.h0) + wd2Var.i0));
            if (this.lc && !this.O6) {
                min3 = (int) ((getVideoTranscriptionProgress() * nm.M(8.0f)) + min3);
                min2 += nm.M(8.0f);
            }
            if (wd2Var.l0 == 0.0f && wd2Var.m0 == 0.0f) {
                min2 = min3;
            }
            if (z8aVar != null) {
                if (wd2Var.q1) {
                    int M = (min3 + i10) - ((int) (nm.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.U1) {
                        f2 = 0.0f;
                    }
                    int M2 = M - nm.M(f2);
                    int M3 = nm.M(30.0f);
                    int i11 = min + i10;
                    if (!this.O4) {
                        i8 = -nm.M(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i12 = i11 + i8;
                    int i13 = min2 + i10;
                    if (this.O4) {
                        i9 = -nm.M(34.0f);
                    } else {
                        i9 = 0;
                    }
                    z8aVar.h(M2, M3, i12, i13 + i9);
                } else {
                    int M4 = (min3 + i10) - ((int) (nm.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.U1) {
                        f2 = 0.0f;
                    }
                    z8aVar.h(M4 - nm.M(f2), nm.M(30.0f), (min + i10) - ((int) (nm.M(34.0f) * getUseTranscribeButtonProgress())), (min2 + i10) - ((int) (nm.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (ed2Var != null) {
                int useTranscribeButtonProgress = min3 - ((int) (getUseTranscribeButtonProgress() * nm.M(34.0f)));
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
                ed2Var.h(useTranscribeButtonProgress - nm.M(i6 + i7), nm.M(30.0f));
                return;
            }
            return;
        }
        int min4 = Math.min(m2, this.j7);
        if (z8aVar != null) {
            int i14 = i10 + min4;
            if (wd2Var.q1) {
                int M5 = i14 - ((int) (nm.M(34.0f) * getUseTranscribeButtonProgress()));
                if (this.U1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int M6 = M5 - nm.M(f);
                int M7 = nm.M(30.0f);
                if (!this.O4) {
                    i4 = -nm.M(34.0f);
                } else {
                    i4 = 0;
                }
                int i15 = i4 + i14;
                if (!this.U1) {
                    f2 = 0.0f;
                }
                int M8 = i15 - nm.M(f2);
                if (this.O4) {
                    i5 = -nm.M(34.0f);
                } else {
                    i5 = 0;
                }
                z8aVar.h(M6, M7, M8, i14 + i5);
            } else {
                int M9 = i14 - ((int) (nm.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.U1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - nm.M(f2);
                z8aVar.h(M10, nm.M(30.0f), M10, M10);
            }
        }
        if (ed2Var != null) {
            int useTranscribeButtonProgress2 = min4 - ((int) (getUseTranscribeButtonProgress() * nm.M(34.0f)));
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
            ed2Var.h(useTranscribeButtonProgress2 - nm.M(i2 + i3), nm.M(30.0f));
        }
    }

    public final void y() {
        StaticLayout staticLayout;
        if (this.W5.D == 20 && (staticLayout = this.Ja) != null) {
            dd2 dd2Var = this.X0;
            this.Ha = oq1.x(dd2Var.Q0, staticLayout.getWidth(), 2.0f, this.V6);
            this.Ia = oq1.x(dd2Var.R0, this.Ja.getHeight(), 2.0f, this.X6 + dd2Var.P0);
        }
    }

    public final void y1(qu1 qu1Var, Canvas canvas, int i, Integer num, float f) {
        ub7 ub7Var = this.O;
        if (ub7Var != null) {
            int i2 = ub7Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        bf9 bf9Var = this.R;
        bf9Var.getClass();
        bf9Var.A = f;
        bf9Var.f(qu1Var, canvas, i, num);
    }

    public final boolean y2() {
        ArrayList arrayList;
        ac7 ac7Var = this.s3;
        if (ac7Var != null && (arrayList = ac7Var.f) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((zb7) obj).y.isEmpty()) {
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
                if (!((zb7) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void y3() {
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

    public final void y4() {
        char c;
        int M;
        int extraTextX;
        int i;
        int M2;
        int i2;
        if (getDelegate() != null && getDelegate().k2() != null && getDelegate().k2().y(this.W5)) {
            zje k2 = getDelegate().k2();
            int i3 = 0;
            if (k2.q0) {
                c = 2;
            } else if (k2.s0) {
                c = 3;
            } else if (k2.u0) {
                c = 4;
            } else if (o2()) {
                c = 1;
            } else {
                c = 0;
            }
            if (c == 2) {
                if (this.W1) {
                    i2 = this.s0 - nm.M(10.0f);
                } else {
                    boolean z = this.X1;
                    int i4 = this.s0;
                    if (z) {
                        M2 = nm.M(1.0f);
                    } else {
                        M2 = nm.M(1.0f);
                    }
                    i2 = M2 + i4;
                }
                getDelegate().k2().c0(nm.M(10.0f) + i2 + this.d2, this.b2);
            } else if (c == 1) {
                n4();
                getDelegate().k2().c0((int) this.y3, (int) this.z3);
            } else if (c == 3) {
                xb7 xb7Var = this.N;
                if (xb7Var != null && !xb7Var.i) {
                    i = (int) this.y3;
                } else {
                    float f = 12.0f;
                    if (this.W5.c4()) {
                        i = getExtraTextX() + nm.M(12.0f) + this.V6;
                        if (this.W5.D == 19) {
                            i -= Math.max(0, (nm.M(14.0f) + (Math.max(this.f8, this.h8) + i)) - nm.q.x);
                        }
                    } else {
                        boolean z2 = this.I6;
                        int i5 = this.V6;
                        if (z2) {
                            M = nm.M(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.M) {
                                f = 18.0f;
                            }
                            M = nm.M(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = M + extraTextX;
                    }
                }
                int M3 = ((int) (i + this.Vb.h0)) - nm.M(1.33f);
                int i6 = this.u0;
                n4();
                zje k22 = getDelegate().k2();
                int M4 = nm.M(10.0f) + M3;
                rd2 rd2Var = this.v0;
                if (rd2Var != null) {
                    i3 = rd2Var.o;
                }
                k22.c0(M4 - i3, nm.M(22.0f) + i6);
            } else {
                getDelegate().k2().c0(this.r0, this.x0);
            }
        }
    }

    public final int z() {
        if (this.z1) {
            return 4;
        }
        return 8;
    }

    public final void z0() {
        float f;
        float f2;
        int i;
        int measureText;
        boolean z;
        if (this.x2) {
            C0(0);
        }
        if (this.x2 && this.u2 == null) {
            this.G2 = nm.M(33.0f);
            CharSequence charSequence = this.C2;
            if (charSequence == null) {
                byte b = this.B2;
                if (b == 12) {
                    charSequence = fj6.M0(2131747340, null);
                } else if (b == 1) {
                    charSequence = fj6.M0(2131747344, null);
                } else if (b == 29) {
                    charSequence = fj6.M0(2131747341, null);
                } else if (b == 13) {
                    charSequence = fj6.M0(2131745124, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = fj6.M0(2131747318, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = fj6.M0(2131747348, null);
                } else if (b == 10) {
                    charSequence = fj6.M0(2131747345, null);
                } else if (b == 2) {
                    charSequence = fj6.M0(2131747332, null);
                } else if (b == 3) {
                    charSequence = fj6.M0(2131747319, null);
                } else if (b == 5) {
                    charSequence = fj6.M0(2131742967, null);
                } else if (b == 6) {
                    charSequence = fj6.M0(2131747346, null);
                } else if (b == 7) {
                    charSequence = fj6.M0(2131747316, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = fj6.M0(2131742777, null);
                    } else if (b == 14) {
                        charSequence = fj6.M0(2131742969, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = fj6.M0(2131752861, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = fj6.M0(2131747321, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = fj6.M0(2131742952, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = fj6.M0(2131753301, null);
                        } else if (b == 20) {
                            charSequence = fj6.M0(2131747336, null);
                        } else if (b == 21) {
                            charSequence = fj6.M0(2131754183, null);
                        } else if (b == 23) {
                            charSequence = fj6.M0(2131747317, null);
                        } else if (b == 24) {
                            charSequence = fj6.M0(2131747339, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.Re;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.g6).getCurrentTime()) {
                                    charSequence = fj6.M0(2131747333, null);
                                    z = false;
                                } else {
                                    if (this.Re.sold_out) {
                                        charSequence = fj6.M0(2131747334, null);
                                    } else {
                                        charSequence = fj6.M0(2131747335, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new to2(2131231123, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = fj6.M0(2131747315, null);
                            }
                        } else if (b == 27) {
                            charSequence = fj6.M0(2131748722, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = fj6.M0(2131742968, null);
                        } else {
                            charSequence = fj6.M0(2131748835, null);
                        }
                    } else {
                        charSequence = fj6.M0(2131753571, null);
                    }
                } else {
                    e5d e5dVar = (e5d) dc7.s1(this.W5.k).webpage;
                    if (e5dVar != null && e5dVar.url.contains("voicechat=")) {
                        charSequence = fj6.M0(2131742776, null);
                    } else {
                        charSequence = fj6.M0(2131742777, null);
                    }
                }
            }
            if (this.W5.E4() && this.j7 < (measureText = (int) (yle.G2.measureText(charSequence, 0, charSequence.length()) + nm.M(75.0f)))) {
                this.j7 = measureText;
            }
            int M = this.j7 - nm.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, yle.G2, M, TextUtils.TruncateAt.END), yle.G2, nm.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            this.G2 = i2 - nm.M(f2);
            int M2 = nm.M(46.0f) + this.y0;
            this.y0 = M2;
            if (this.W5.D == 12) {
                this.y0 = nm.M(14.0f) + M2;
            }
            if (this.W5.E4()) {
                this.y0 = nm.M(2.0f) + this.y0;
            }
            StaticLayout staticLayout2 = this.u2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.G2 - Math.ceil(this.u2.getLineWidth(0)))) / 2;
                if (this.B2 == 0) {
                    i = nm.M(8.0f);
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

    public final void z1(Canvas canvas, boolean z) {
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
        xb7 xb7Var;
        if ((!this.l9 || z) && this.m9 != 0) {
            ub7 ub7Var = this.O;
            if (ub7Var == null || (xb7Var = this.N) == null || !xb7Var.i || ub7Var.h) {
                boolean c4 = this.W5.c4();
                wd2 wd2Var = this.Vb;
                if (c4) {
                    float M2 = wd2Var.l1 - nm.M(40.0f);
                    this.y9 = M2;
                    xb7 xb7Var2 = this.N;
                    if (xb7Var2 != null) {
                        this.y9 = (xb7Var2.m.e - this.ze) + M2;
                    }
                } else {
                    float M3 = nm.M(8.0f) + wd2Var.m1;
                    this.y9 = M3;
                    xb7 xb7Var3 = this.N;
                    if (xb7Var3 != null) {
                        this.y9 = (xb7Var3.m.g - this.ze) + M3;
                    }
                    if (E2()) {
                        this.y9 = Math.min(this.y9, getCompactRight() - nm.M(32.0f));
                    }
                }
                float f7 = 0.0f;
                if (this.m9 == 4) {
                    this.z9 = nm.M(6.0f);
                } else {
                    float M4 = (this.m7 + wd2Var.j0) - nm.M(41.0f);
                    this.z9 = M4;
                    dc7 dc7Var = this.W5;
                    if (dc7Var.D == 19 && dc7Var.w2 < this.ja) {
                        M4 -= nm.M(22.0f);
                        this.z9 = M4;
                    }
                    xb7 xb7Var4 = this.N;
                    if (xb7Var4 != null) {
                        wb7 wb7Var = xb7Var4.m;
                        float f8 = M4 + wb7Var.h;
                        this.z9 = f8;
                        if (wb7Var.j) {
                            this.z9 = f8 - getTranslationY();
                        }
                    }
                    if (this.W5.e6()) {
                        bf9 bf9Var = this.R;
                        bf9Var.getClass();
                        if (this.lc) {
                            this.z9 -= (1.0f - getVideoTranscriptionProgress()) * bf9Var.i(wd2Var.N1);
                        } else if (bf9Var.a > 0.0f) {
                            this.z9 -= bf9Var.i(wd2Var.N1);
                        }
                    }
                }
                if (this.m9 != 4) {
                    float M5 = ((this.m7 + wd2Var.j0) - nm.M(32.0f)) / 2.0f;
                    if (this.z9 < M5) {
                        this.z9 = M5;
                    }
                }
                if (this.W5.D == 19) {
                    if (this.m9 == 3 && this.v7 != null) {
                        f6 = nm.M(18.0f);
                        this.z9 = f6;
                    } else {
                        this.z9 = 0.0f;
                        f6 = 0.0f;
                    }
                    this.z9 = f6 + this.Gb;
                }
                if (!this.W5.c4() && this.lc && !this.U1) {
                    if (this.M6) {
                        M = (nm.g3(this.f7, F2()) - nm.u) * 0.7f;
                    } else {
                        M = nm.M(50.0f);
                    }
                    if (this.mc) {
                        f5 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f5 = 0.0f;
                    }
                    if (this.mc) {
                        f7 = nm.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (wd2Var.n2) {
                        boolean z2 = this.mc;
                        float f9 = wd2Var.N1;
                        if (!z2) {
                            f9 = 1.0f - f9;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f9 * M;
                        boolean z3 = this.mc;
                        float f10 = wd2Var.N1;
                        if (!z3) {
                            f10 = 1.0f - f10;
                        }
                        f7 = (1.0f - getVideoTranscriptionProgress()) * f10 * nm.M(28.0f);
                    }
                    this.y9 -= f5;
                    this.z9 -= f7;
                    if (E2()) {
                        float compactRight = getCompactRight() - nm.M(32.0f);
                        this.y9 = nm.V1(Math.min(this.X0.v() + nm.M(8.0f), compactRight), Math.min(this.y9 + f5, compactRight), getVideoTranscriptionProgress());
                    }
                }
                int i3 = 1;
                this.n9 = true;
                if (this.m9 == 3) {
                    if (!this.x || dc7.f5(this.W5.k)) {
                        V0(canvas, 1.0f);
                        return;
                    }
                    return;
                }
                float f11 = this.y9;
                float f12 = this.z9;
                float M6 = nm.M(32.0f) + f11;
                float f13 = this.z9;
                if (this.o9 == 5) {
                    f = 64.0f;
                } else {
                    f = 32.0f;
                }
                RectF rectF = this.i4;
                rectF.set(f11, f12, M6, f13 + nm.M(f));
                if (rectF.right >= getMeasuredWidth()) {
                    this.n9 = false;
                    return;
                }
                int i4 = (int) ((1.0f - this.y.e) * 255.0f);
                if (i4 != 255) {
                    float f14 = this.y9;
                    f2 = 32.0f;
                    i = -1;
                    c = 0;
                    i2 = canvas.saveLayerAlpha(f14, this.z9, nm.M(32.0f) + f14, this.z9 + nm.M(64.0f), i4);
                } else {
                    c = 0;
                    f2 = 32.0f;
                    i = -1;
                    i2 = -1;
                }
                T3();
                if (this.m9 == 4 && this.o9 == 5 && this.p9) {
                    Path path = this.u9;
                    if (path == null) {
                        this.u9 = new Path();
                    } else {
                        path.rewind();
                    }
                    Path path2 = this.v9;
                    if (path2 == null) {
                        this.v9 = new Path();
                    } else {
                        path2.rewind();
                    }
                    if (this.w9 == null) {
                        float[] fArr = new float[8];
                        this.w9 = fArr;
                        float M7 = nm.M(16.0f);
                        fArr[3] = M7;
                        fArr[2] = M7;
                        fArr[1] = M7;
                        fArr[c] = M7;
                    }
                    if (this.x9 == null) {
                        this.x9 = r2;
                        float M8 = nm.M(16.0f);
                        float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                    }
                    RectF rectF2 = nm.P;
                    float f15 = this.y9;
                    f3 = 16.0f;
                    f4 = 2.0f;
                    rectF2.set(f15, this.z9, nm.M(f2) + f15, this.z9 + nm.M(f2));
                    Path path3 = this.u9;
                    float[] fArr3 = this.w9;
                    Path.Direction direction = Path.Direction.CW;
                    path3.addRoundRect(rectF2, fArr3, direction);
                    rectF2.set(this.y9, this.z9 + nm.M(f2), this.y9 + nm.M(f2), this.z9 + nm.M(64.0f));
                    this.v9.addRoundRect(rectF2, this.x9, direction);
                    byte b = this.s9;
                    Path path4 = this.u9;
                    if (b == 4) {
                        canvas.drawPath(path4, g2(1.0f, 2));
                        canvas.drawPath(this.v9, g2(1.0f, 1));
                    } else {
                        canvas.drawPath(path4, g2(1.0f, 1));
                        canvas.drawPath(this.v9, g2(1.0f, 2));
                    }
                } else {
                    f3 = 16.0f;
                    f4 = 2.0f;
                    float M9 = nm.M(16.0f);
                    float M10 = nm.M(16.0f);
                    if (this.p9) {
                        i3 = 2;
                    }
                    canvas.drawRoundRect(rectF, M9, M10, g2(1.0f, i3));
                }
                byte b2 = this.m9;
                if (b2 == 2) {
                    Drawable i22 = i2("drawableGoIcon");
                    hh0.s(i22, (this.y9 + nm.M(f3)) - (i22.getIntrinsicWidth() / f4), (this.z9 + nm.M(f3)) - (i22.getIntrinsicHeight() / f4));
                    i22.draw(canvas);
                } else {
                    float f16 = this.y9;
                    if (b2 == 4) {
                        int M11 = (int) (f16 + nm.M(f3));
                        int M12 = (int) (this.z9 + nm.M(f3));
                        Drawable i23 = i2("drawableCloseIcon");
                        int intrinsicWidth = i23.getIntrinsicWidth() / 2;
                        int intrinsicHeight = i23.getIntrinsicHeight() / 2;
                        i23.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                        hh0.s(i23, this.y9 + nm.M(4.0f), this.z9 + nm.M(4.0f));
                        canvas.save();
                        canvas.scale(0.65f, 0.65f, i23.getBounds().centerX(), i23.getBounds().centerY());
                        i23.draw(canvas);
                        canvas.restore();
                        if (this.o9 == 5) {
                            Drawable i24 = i2("drawableMoreIcon");
                            int intrinsicWidth2 = i24.getIntrinsicWidth() / 2;
                            int intrinsicHeight2 = i24.getIntrinsicHeight() / 2;
                            i24.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                            hh0.s(i24, this.y9 + nm.M(4.0f), this.z9 + nm.M(34.0f));
                            i24.draw(canvas);
                        }
                    } else {
                        int M13 = (int) (f16 + nm.M(f3));
                        int M14 = (int) (this.z9 + nm.M(f3));
                        Drawable i25 = i2("drawableShareIcon");
                        int intrinsicWidth3 = i25.getIntrinsicWidth() / 2;
                        int intrinsicHeight3 = i25.getIntrinsicHeight() / 2;
                        i25.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                        hh0.s(i25, this.y9 + nm.M(4.0f), this.z9 + nm.M(4.0f));
                        i25.draw(canvas);
                    }
                }
                if (i2 != i) {
                    canvas.restoreToCount(i2);
                }
            }
        }
    }

    public final void z2(int i, int i2, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int i3 = i2 - i;
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                break;
            }
            zb7 zb7Var = (zb7) arrayList.get(i4);
            if (i >= zb7Var.n && i < zb7Var.r) {
                this.D0 = i4;
                y3();
                try {
                    ed6 s3 = s3();
                    s3.c = true;
                    s3.d(zb7Var.e, i, 0.0f);
                    zb7Var.e.getSelectionPath(i, i2, s3);
                    s3.a();
                    float f = zb7Var.w + zb7Var.h;
                    if (i2 >= zb7Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            zb7 zb7Var2 = (zb7) arrayList.get(i5);
                            int i6 = zb7Var2.r - zb7Var2.n;
                            ed6 s32 = s3();
                            s32.c = true;
                            float f2 = f + zb7Var2.f;
                            s32.d(zb7Var2.e, 0, f2);
                            f = f2 + zb7Var2.w + zb7Var2.h;
                            zb7Var2.e.getSelectionPath(0, i2 - zb7Var2.n, s32);
                            s32.a();
                            if (i2 < (zb7Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.E0) {
                        this.E6 = true;
                        this.F6 = 2500;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                invalidate();
            } else {
                i4++;
            }
        }
        this.p3 = -1;
        this.q3 = -1;
    }

    public final void z3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        xc2 xc2Var = this.Kc;
        nk4 nk4Var = this.w;
        nk4Var.w1(xc2Var);
        xc2 xc2Var2 = this.Lc;
        nk4Var.w1(xc2Var2);
        dc7 dc7Var = this.W5;
        if (dc7Var != null) {
            boolean isEmpty = TextUtils.isEmpty(dc7Var.z);
            dc7 dc7Var2 = this.W5;
            if (!isEmpty) {
                charSequence = dc7Var2.z;
            } else {
                charSequence = dc7Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = ht4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    ht4[] ht4VarArr = (ht4[]) spanned.getSpans(0, spanned.length(), ht4.class);
                    for (ht4 ht4Var : ht4VarArr) {
                        if (ht4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(ht4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(ht4Var.b.date));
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
                        nk4Var.w1(xc2Var2);
                        oc8 oc8Var = new oc8(nk4Var, xc2Var2, (byte) 25);
                        ((HashMap) nk4Var.a).put(xc2Var2, oc8Var);
                        if (j8 > 0) {
                            nm.i3(oc8Var, j8);
                        } else {
                            nm.h3(oc8Var);
                        }
                    }
                }
            }
        }
    }

    public final void z4(int i, int i2) {
        ArrayList arrayList;
        ac7 ac7Var = this.s3;
        wd2 wd2Var = this.Vb;
        if (ac7Var != null && (arrayList = ac7Var.f) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                zb7 zb7Var = (zb7) obj;
                ArrayList arrayList2 = zb7Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((kza) obj2).i((i - zb7Var.s(this.s3.f, wd2Var)) - this.y3, getWidth(), (i2 - zb7Var.s(this.s3.f, wd2Var)) - this.z3);
                }
            }
        }
        StaticLayout staticLayout = this.Z7;
        if (staticLayout != null) {
            float height = (-this.d8) - staticLayout.getHeight();
            ArrayList arrayList3 = this.Gc;
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                ((kza) obj3).i(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            ArrayList arrayList4 = getMessageObject().C2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                zb7 zb7Var2 = (zb7) obj4;
                ArrayList arrayList5 = zb7Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((kza) obj5).i((i - zb7Var2.s(getMessageObject().C2, wd2Var)) - this.x0, getWidth(), (i2 - zb7Var2.s(getMessageObject().C2, wd2Var)) - this.x0);
                }
            }
        }
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }

    @Override
    public final void V(float f, int i) {
    }

    @Override
    public void invalidate(int i, int i2, int i3, int i4) {
        if (this.W5 != null) {
            Runnable runnable = this.Bd;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Cd;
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
        db7 db7Var = this.T6;
        int i4 = this.O0;
        int i5 = this.P0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = nm.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.Q0;
                db7Var.p((int) (i + f), i3, i2, (int) f, this.Qb, this.Rb, this.H, (this.I && this.Vb.A0 == 1.0f) ? false : true);
                db7Var.u = t2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.Q0;
        db7Var.p((int) (i + f2), i3, i2, (int) f2, this.Qb, this.Rb, this.H, (this.I && this.Vb.A0 == 1.0f) ? false : true);
        db7Var.u = t2();
    }

    public pd2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
