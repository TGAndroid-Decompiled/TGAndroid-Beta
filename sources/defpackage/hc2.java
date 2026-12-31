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
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.PhotoViewer;
public class hc2 extends bh0 implements q2a, xq5, js3, hte, ss7, ka4, yn5, vx5 {
    public static final float[] Se = new float[8];
    public static TextPaint Te;
    public static TextPaint Ue;
    public static TextPaint Ve;
    public static TextPaint We;
    public static TextPaint Xe;
    public int A0;
    public boolean A1;
    public mc2 A2;
    public int A3;
    public final x96 A4;
    public float A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public float A9;
    public float Aa;
    public int Ab;
    public final b77 Ac;
    public final pb2 Ad;
    public final qx1 Ae;
    public int B0;
    public boolean B1;
    public byte B2;
    public int B3;
    public int B4;
    public float B5;
    public boolean B6;
    public int B7;
    public y2b B8;
    public float B9;
    public float Ba;
    public float Bb;
    public imf Bc;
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
    public rsa Ca;
    public float Cb;
    public yb2 Cc;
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
    public rq9 D8;
    public int D9;
    public Integer Da;
    public int Db;
    public wue Dc;
    public int Dd;
    public ColorFilter[] De;
    public boolean E0;
    public boolean E1;
    public int E2;
    public wo E3;
    public ge6 E4;
    public boolean E5;
    public boolean E6;
    public int E7;
    public ore E8;
    public boolean E9;
    private Path Ea;
    public ac2 Eb;
    public final boolean Ec;
    public int Ed;
    public int[] Ee;
    public boolean F0;
    public boolean F1;
    public int F2;
    public wo F3;
    public ArrayList F4;
    public String F5;
    public int F6;
    public boolean F7;
    public ore F8;
    public boolean F9;
    public float[] Fa;
    public final v67 Fb;
    public final f17 Fc;
    public boolean Fd;
    public Paint Fe;
    public final Rect G0;
    public byte G1;
    public int G2;
    public StaticLayout G3;
    public CharacterStyle G4;
    public fac G5;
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
    public final vb2 I7;
    public ck8 I8;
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
    public ore J3;
    public final wb2 J4;
    public int J5;
    public boolean J6;
    public final nd0 J7;
    public boolean J8;
    public a61 J9;
    public StaticLayout Ja;
    public int Jb;
    public e17 Jc;
    public boolean Jd;
    public final RectF Je;
    public boolean K;
    public int K0;
    public float K1;
    public a61 K2;
    public ore K3;
    public final y2a K4;
    public boolean K5;
    public boolean K6;
    public boolean K7;
    public boolean K8;
    public RectF K9;
    public int Ka;
    public int Kb;
    public final pb2 Kc;
    public iib Kd;
    public boolean Ke;
    public boolean L;
    public int L0;
    public int L1;
    public int L2;
    public ore L3;
    public final w7 L4;
    public boolean L5;
    public boolean L6;
    public boolean L7;
    public boolean L8;
    public fo0 L9;
    public String La;
    public float Lb;
    public final pb2 Lc;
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
    public ssa Ma;
    public boolean Mb;
    public long Mc;
    public bc2 Md;
    public float Me;
    public u77 N;
    public boolean N0;
    public long N1;
    public final ec2[] N2;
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
    public r77 O;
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
    public nb2 P4;
    public rb2 P5;
    public int P6;
    public Drawable[] P7;
    public int P8;
    public float P9;
    public StaticLayout Pa;
    public int Pb;
    public c77[] Pc;
    public q96 Pd;
    public float Pe;
    public final qca Q;
    public float Q0;
    public TLRPC.Document Q1;
    public final int[] Q2;
    public int Q3;
    public ob2 Q4;
    public int Q5;
    public gc2 Q6;
    public int[] Q7;
    public final Rect Q8;
    public boolean Q9;
    public int Qa;
    public int Qb;
    public boolean Qc;
    private final Path Qd;
    public final un Qe;
    public final q99 R;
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
    public fwc Re;
    public final h25 S;
    public boolean S0;
    public oh2 S1;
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
    public final j25 T;
    public final RadialProgress2 T0;
    public int T1;
    public boolean T2;
    public int T3;
    public int T4;
    public int T5;
    public c77 T6;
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
    public ssa U5;
    public c77 U6;
    public boolean U7;
    public un U8;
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
    public q96 V8;
    public StaticLayout V9;
    public s8d Va;
    public final nc2 Vb;
    public boolean Vc;
    public float Vd;
    public ore W;
    public final int[] W0;
    public boolean W1;
    public boolean W2;
    public boolean W3;
    public final ArrayList W4;
    public z77 W5;
    public int W6;
    public boolean W7;
    public ge6 W8;
    public int W9;
    public iqb Wa;
    public boolean Wb;
    public Drawable Wc;
    public float Wd;
    public final vb2 X0;
    public boolean X1;
    public boolean X2;
    public boolean X3;
    public float X4;
    public z77 X5;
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
    public u77 Y5;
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
    public xb2 Z2;
    public int Z3;
    public int Z4;
    public boolean Z5;
    public int Z6;
    public StaticLayout Z7;
    public float Z8;
    public int Z9;
    public Object Za;
    public final un Zb;
    public boolean Zc;
    public int Zd;
    public q96 a0;
    public final nd0 a1;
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
    public k44 ac;
    public float ad;
    public int ae;
    public CornerPathEffect b0;
    public kc2 b1;
    public int b2;
    public rq9 b3;
    public int b4;
    public boolean b5;
    public boolean b6;
    public xef b7;
    public final ImageReceiver b8;
    public float b9;
    public float ba;
    public String bb;
    public boolean bc;
    public float bd;
    public x77 be;
    public int c0;
    public pc1 c1;
    public int c2;
    public boolean c3;
    public byte c4;
    public boolean c5;
    public boolean c6;
    public xef c7;
    public int c8;
    public boolean c9;
    public int ca;
    public cn cb;
    public final ub2 cc;
    public bc2 cd;
    public boolean ce;
    public long d0;
    public Paint d1;
    public int d2;
    public boolean d3;
    public int d4;
    public boolean d5;
    public yg5 d6;
    public int d7;
    public int d8;
    public Paint d9;
    public int da;
    public cn db;
    public int dc;
    public bc2 dd;
    public boolean de;
    public boolean e;
    public ore e0;
    public a79 e1;
    public int e2;
    public int e3;
    public boolean e4;
    public boolean e5;
    public AnimatorSet e6;
    public boolean e7;
    public float e8;
    public pfb e9;
    public final float[] ea;
    public s8d eb;
    public int ec;
    public CharSequence ed;
    public long ee;
    public boolean f;
    public q96 f0;
    public Paint f1;
    public int f2;
    public rq9 f3;
    public boolean f4;
    public boolean f5;
    public final int f6;
    public boolean f7;
    public int f8;
    public TextPaint f9;
    public float fa;
    public s8d fb;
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
    public ue6 g9;
    public float ga;
    public iqb gb;
    public boolean gc;
    public boolean gd;
    public long ge;
    public int h;
    public int h0;
    public Paint h1;
    public float h2;
    public rq9 h3;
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
    public d5f i0;
    public l6b i1;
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
    public final ls9 j3;
    public TLObject j4;
    public int j5;
    public byte[] j6;
    public int j7;
    public int j8;
    public boolean j9;
    public int ja;
    public boolean jb;
    public final ub2 jc;
    public int jd;
    public boolean je;
    public fib k0;
    public float k1;
    public StaticLayout k2;
    public StaticLayout k3;
    public TLRPC.PhotoSize k4;
    public float k5;
    public byte[] k6;
    public boolean k7;
    public boolean k8;
    public z77 k9;
    public int ka;
    public boolean kb;
    public final SparseArray kc;
    public bc2 kd;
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
    public ln mb;
    public boolean mc;
    public final AtomicReference md;
    public ore me;
    public u84 n;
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
    public ln nb;
    public float nc;
    public long nd;
    public a79 ne;
    public a61 o0;
    public CheckBoxBase o1;
    public float o2;
    public mo6 o3;
    public String o4;
    public int o5;
    public boolean o6;
    public ws5 o7;
    public boolean o8;
    public byte o9;
    public boolean oa;
    public ln ob;
    public float oc;
    public int od;
    public int oe;
    public cn p0;
    public CheckBoxBase p1;
    public boolean p2;
    public int p3;
    public boolean p4;
    public soc p5;
    public boolean p6;
    public ge6 p7;
    public un p8;
    public boolean p9;
    public Paint pa;
    public ln pb;
    public float pc;
    public int pd;
    public Paint pe;
    public boolean q0;
    public boolean q1;
    public a61 q2;
    public int q3;
    public float q4;
    public ArrayList q5;
    public boolean q6;
    public float q7;
    public float q8;
    public boolean q9;
    Path qa;
    public ln qb;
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
    public ts9 ra;
    public a61 rb;
    public long rc;
    public int rd;
    public final a61 re;
    public jk1 s;
    public int s0;
    public float s1;
    public StaticLayout s2;
    public x77 s3;
    public long s4;
    public xze s5;
    public boolean s6;
    public ImageReceiver[] s7;
    public TLRPC.PhotoSize s8;
    public byte s9;
    private Path sa;
    public a61 sb;
    public float sc;
    public float sd;
    public float se;
    public int t0;
    public long t1;
    public StaticLayout t2;
    public x77 t3;
    public long t4;
    public un t5;
    public boolean t6;
    public nd0[] t7;
    public int t8;
    public boolean t9;
    public final float[] ta;
    public a61 tb;
    public float tc;
    public float td;
    public Paint te;
    public int u0;
    public int u1;
    public StaticLayout u2;
    public l69 u3;
    public boolean u4;
    public int u5;
    public boolean u6;
    public boolean[] u7;
    public Drawable u8;
    private Path u9;
    public final sb2 ua;
    public float ub;
    public boolean uc;
    public m60 ud;
    public Paint ue;
    public jc2 v0;
    public ae0 v1;
    public float v2;
    public CharSequence v3;
    public boolean v4;
    public int v5;
    public boolean v6;
    public StaticLayout v7;
    public pf9 v8;
    private Path v9;
    private Path va;
    public float vb;
    public float vc;
    public r7g vd;
    public float ve;
    public final le9 w;
    public lc2 w0;
    public fn2 w1;
    public float w2;
    public x77 w3;
    public pn w4;
    public boolean w5;
    public boolean w6;
    public fo w7;
    public pf9 w8;
    public float[] w9;
    public final float[] wa;
    public rq9 wb;
    public float wc;
    public boolean wd;
    public int we;
    public boolean x;
    public int x0;
    public yq4 x1;
    public boolean x2;
    public int x3;
    public ba6 x4;
    public boolean x5;
    public boolean x6;
    public boolean x7;
    public pf9 x8;
    public float[] x9;
    public ssa xa;
    private Path xb;
    public float xc;
    public boolean xd;
    public x77 xe;
    public final zn0 y;
    public int y0;
    public boolean y1;
    public RectF y2;
    public float y3;
    public w77 y4;
    public float y5;
    public boolean y6;
    public int y7;
    public pf9 y8;
    public float y9;
    public float ya;
    public final RectF yb;
    public int yc;
    public gm7 yd;
    public float ye;
    public int z0;
    public boolean z1;
    public ic2 z2;
    public float z3;
    public int z4;
    public int z5;
    public long z6;
    public int z7;
    public pf9 z8;
    public float z9;
    public float za;
    public final RectF zb;
    public boolean zc;
    public boolean zd;
    public float ze;

    public hc2(Context context, int i, boolean z, f17 f17Var, wue wueVar) {
        super(context);
        boolean z2;
        this.f = true;
        this.w = new le9((byte) 2);
        t43 t43Var = t43.h;
        this.y = new zn0(0, this, t43Var, 380L, false);
        qca qcaVar = new qca(null);
        this.Q = qcaVar;
        this.R = new q99(this, qcaVar);
        this.S = new h25(this);
        this.T = new j25(this);
        this.G0 = new Rect();
        this.K0 = -1;
        this.L0 = -1;
        this.W0 = new int[4];
        this.M2 = new Drawable[2];
        this.N2 = new ec2[2];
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
        this.A4 = new x96(this);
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
        this.ua = new sb2(this);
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
        this.Vb = new nc2(this);
        this.Zb = new un(200L, this, t43.g);
        this.cc = new ub2(this, (byte) 0);
        this.jc = new ub2(this, (byte) 1);
        this.kc = new SparseArray();
        this.yc = -1;
        this.Ac = new b77();
        this.Gc = new ArrayList();
        this.Hc = new Stack();
        this.Ic = new Path();
        this.Kc = new pb2(this, (byte) 2);
        this.Lc = new pb2(this, (byte) 3);
        this.Sc = -1;
        this.Vc = false;
        this.Yc = new Path();
        this.md = new AtomicReference();
        this.nd = -1L;
        this.zd = false;
        this.Ad = new pb2(this, (byte) 0);
        this.Jd = true;
        this.Qd = new Path();
        this.Rd = new RectF();
        this.Td = new Path();
        this.ae = -1;
        this.he = new RectF();
        this.ie = new RectF();
        this.ke = new RectF();
        this.re = new a61(this);
        this.ve = 1.0f;
        this.Ae = new qx1(Float.class, "animationOffsetX", (byte) 1);
        this.Ce = new Path();
        this.Je = new RectF();
        this.Qe = new un(this, 0L, 240L, t43Var);
        this.g6 = i;
        this.Dc = wueVar;
        qcaVar.b = wueVar;
        this.Ec = z;
        this.Fc = f17Var;
        if (f17Var == null) {
            this.Fc = new f17(context, (byte) 28);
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
        vb2 vb2Var = new vb2(this);
        this.I7 = vb2Var;
        vb2Var.C1 = true;
        vb2Var.o0(pm.M(21.0f));
        this.J7 = new nd0((wue) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b8 = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.o0(pm.M(4.0f));
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.N7 = imageReceiver2;
        imageReceiver2.C1 = true;
        imageReceiver2.o0(pm.M(26.1f));
        this.f6 = ls3.q(i).k();
        this.a1 = new nd0((wue) null);
        vb2 vb2Var2 = new vb2(this, this);
        this.X0 = vb2Var2;
        vb2Var2.C1 = true;
        vb2Var2.p0 = true;
        vb2Var2.k1 = this;
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.Y0 = imageReceiver3;
        imageReceiver3.C1 = true;
        imageReceiver3.p0 = true;
        this.T0 = new RadialProgress2(this, wueVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wueVar);
        this.U0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(pm.M(15.0f));
        wb2 wb2Var = new wb2(this, this);
        this.J4 = wb2Var;
        wb2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        un unVar = new un(125L, 600L, t43Var);
        obj.v = unVar;
        obj.w = 1.0f;
        un unVar2 = new un(150L, t43.f);
        obj.B = unVar2;
        obj.J = false;
        if (y2a.N == null) {
            y2a.N = new Paint(1);
            y2a.O = new Paint(1);
            Paint paint = y2a.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            y2a.O.setStyle(style);
        }
        this.K4 = obj;
        obj.k = this;
        obj.n = this;
        unVar2.a = this;
        unVar.a = this;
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
        drawable2.n = wueVar;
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
        return o3b.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, pm.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static boolean R2(bc2 bc2Var, float f, float f2) {
        RectF rectF = bc2Var.d;
        if (f >= rectF.left - pm.M(6.0f) && f <= rectF.right + pm.M(6.0f) && f2 >= rectF.top - pm.M(4.0f) && f2 <= rectF.bottom + pm.M(4.0f)) {
            return true;
        }
        return false;
    }

    public static int S1(r77 r77Var) {
        int i = 0;
        if (r77Var != null) {
            if ((r77Var.l & 2) == 0) {
                i = pm.M(4.0f);
            }
            if ((r77Var.l & 1) == 0) {
                return pm.M(4.0f) + i;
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

    public static void V3(xb2 xb2Var, x77 x77Var, int i, boolean z) {
        StaticLayout staticLayout;
        if (x77Var != null) {
            ArrayList arrayList = x77Var.f;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    xb2Var.m(((w77) arrayList.get(0)).e, z);
                    return;
                }
                xb2Var.b = ave.i2;
                CharSequence charSequence = x77Var.a;
                if (charSequence == null) {
                    charSequence = "";
                }
                CharSequence charSequence2 = charSequence;
                if (i <= 0) {
                    Point point = pm.q;
                    i = Math.min(point.x, point.y);
                }
                int i2 = i;
                TextPaint textPaint = xb2Var.b;
                if (textPaint == null) {
                    textPaint = xb2Var.a;
                }
                TextPaint textPaint2 = textPaint;
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint2, i2).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
                } else {
                    staticLayout = new StaticLayout(charSequence2, textPaint2, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                xb2Var.m(staticLayout, z);
                return;
            }
        }
        xb2Var.m(null, z);
    }

    public static android.graphics.PointF Y1(int r3, int r4, int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.Y1(int, int, int, int):android.graphics.PointF");
    }

    public static void a1(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((pm.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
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
        qte qteVar;
        fec fecVar;
        if ((characterStyle instanceof cff) && (qteVar = ((cff) characterStyle).a) != null && (fecVar = qteVar.d) != null) {
            i = fecVar.offset;
            i2 = fecVar.length + i;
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

    public static CharSequence g4(TLRPC.TL_textWithEntities tL_textWithEntities, z77 z77Var) {
        String str = tL_textWithEntities.text;
        if (str == null) {
            str = "";
        }
        CharSequence valueOf = SpannableStringBuilder.valueOf(str);
        try {
            z77.b(valueOf, tL_textWithEntities.entities, z77Var.c4(), true, false, false, 0);
            valueOf = wx3.m(valueOf, ave.i2.getFontMetricsInt(), false, null, 0);
            return z77.Q5(valueOf, tL_textWithEntities.entities, ave.i2.getFontMetricsInt(), false);
        } catch (Exception e) {
            qe4.g(e, true);
            return valueOf;
        }
    }

    private long getAuthorBotVerificationId() {
        z77 z77Var;
        s8d s8dVar = this.Va;
        if (s8dVar != null) {
            return nth.c(s8dVar);
        }
        if (this.Wa != null && (z77Var = this.W5) != null && z77.E0(z77Var.k) != 1271266957 && this.Wa.signature_profiles) {
            long n = nth.n(this.W5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.g6;
            if (i >= 0) {
                s8d b2 = gg7.w1(i2).b2(Long.valueOf(n));
                if (b2 != null) {
                    return nth.c(b2);
                }
            } else {
                iqb O0 = gg7.w1(i2).O0(Long.valueOf(-n));
                if (O0 != null) {
                    return nth.c(O0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        s8d s8dVar = this.Va;
        if (s8dVar != null) {
            return iif.r(s8dVar);
        }
        iqb iqbVar = this.Wa;
        z77 z77Var = this.W5;
        if (iqbVar != null) {
            if (z77Var != null && z77.E0(z77Var.k) != 1271266957 && this.Wa.signature_profiles) {
                long n = nth.n(this.W5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.g6;
                if (i >= 0) {
                    s8d b2 = gg7.w1(i2).b2(Long.valueOf(n));
                    if (b2 != null) {
                        return iif.r(b2);
                    }
                } else {
                    iqb O0 = gg7.w1(i2).O0(Long.valueOf(-n));
                    if (O0 != null) {
                        return O0.title;
                    }
                }
            }
            return this.Wa.title;
        } else if (z77Var != null && z77Var.E4()) {
            return this.W5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        z77 z77Var;
        s8d s8dVar = this.Va;
        if (s8dVar != null) {
            Long i = iif.i(s8dVar);
            s8d s8dVar2 = this.Va;
            if (i != null) {
                rwb rwbVar = s8dVar2.emoji_status;
                if (rwbVar instanceof twb) {
                    this.bb = ((twb) rwbVar).slug;
                }
                return i;
            } else if (s8dVar2.premium) {
                return a.b.getDrawable(2131232322).mutate();
            } else {
                return null;
            }
        } else if (this.Wa != null && (z77Var = this.W5) != null && z77.E0(z77Var.k) != 1271266957 && this.Wa.signature_profiles) {
            long n = nth.n(this.W5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.g6;
            if (i2 >= 0) {
                s8d b2 = gg7.w1(i3).b2(Long.valueOf(n));
                if (b2 != null) {
                    rwb rwbVar2 = b2.emoji_status;
                    if (rwbVar2 instanceof twb) {
                        this.bb = ((twb) rwbVar2).slug;
                    }
                }
                return iif.i(b2);
            }
            iqb O0 = gg7.w1(i3).O0(Long.valueOf(-n));
            if (O0 != null) {
                rwb rwbVar3 = O0.emoji_status;
                if (rwbVar3 instanceof twb) {
                    this.bb = ((twb) rwbVar3).slug;
                }
                return Long.valueOf(nth.f(rwbVar3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (E2()) {
            return pm.M(24.0f);
        }
        if (c4()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return pm.M(f);
    }

    private static TextPaint getCompactAdminPaint() {
        TextPaint textPaint = Xe;
        if (textPaint == null) {
            textPaint = new TextPaint(ave.O2);
            Xe = textPaint;
        }
        textPaint.setTypeface(ave.O2.getTypeface());
        Xe.setTextSize(ave.O2.getTextSize() - pm.M(1.5f));
        return Xe;
    }

    private float getCompactAfterTextTimeX() {
        int M;
        int compactLeft = getCompactLeft();
        if (this.k7) {
            M = 0;
        } else {
            M = this.W5.v2 + pm.M(6.0f);
        }
        return compactLeft + M;
    }

    private float getCompactAfterTextTimeY() {
        int lineBaseline;
        ArrayList arrayList = this.W5.C2;
        w77 w77Var = (w77) c50.g(1, arrayList);
        StaticLayout staticLayout = w77Var.e;
        if (staticLayout != null && staticLayout.getLineCount() != 0 && this.ha.getLineCount() != 0) {
            int lineCount = w77Var.e.getLineCount() - 1;
            nc2 nc2Var = this.Vb;
            float t = w77Var.t(arrayList, nc2Var) + this.x0 + w77Var.f + nc2Var.k0;
            boolean z = this.k7;
            StaticLayout staticLayout2 = w77Var.e;
            if (z) {
                lineBaseline = pm.M(2.0f) + staticLayout2.getLineBottom(lineCount);
            } else {
                lineBaseline = staticLayout2.getLineBaseline(lineCount) - this.ha.getLineBaseline(0);
            }
            return t + lineBaseline;
        }
        return (this.m7 - pm.M(7.5f)) - this.ha.getHeight();
    }

    private int getCompactHeaderAboveNameHeight() {
        if (this.id) {
            return 0;
        }
        return this.hd;
    }

    private int getCompactHeaderColor() {
        return ave.u0(ave.z6, this.Dc);
    }

    private static int getCompactHeaderTextShrink() {
        return pm.M(1.0f);
    }

    private int getCompactInShift() {
        if (E2()) {
            return (((getCompactAvatarColumnWidth() + pm.M(12.0f)) + getCompactWideInset()) - pm.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameLift() {
        if (p2()) {
            return pm.M(2.0f);
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (J2() && (i = this.ia) > 0) {
            return pm.M(8.0f) + i + getCompactPaidShift();
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.S9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.ab != 0) {
            compactLeft += pm.M(20.0f);
        }
        if (this.C9 != null) {
            compactLeft += this.D9;
        }
        if (this.Za != null && this.Z6 <= 0) {
            compactLeft += pm.M(1.0f) + (pm.M(20.0f) - pm.M(2.0f));
        }
        if (this.H9 != null) {
            int i = 0;
            float lineWidth = this.H9.getLineWidth(0) + pm.M(8.0f);
            if (n2()) {
                i = pm.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + pm.M(8.0f) + getCompactPaidShift();
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.L) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = ((pm.M(f) + getCompactHeaderAboveNameHeight()) - getCompactNameLift()) + this.Vb.k0;
        StaticLayout staticLayout = this.C9;
        if (staticLayout != null && this.ha != null && staticLayout.getLineCount() > 0 && this.ha.getLineCount() > 0) {
            M += this.C9.getLineBaseline(0) - this.ha.getLineBaseline(0);
        }
        u77 u77Var = this.N;
        if (u77Var != null) {
            t77 t77Var = u77Var.m;
            if (t77Var.j) {
                return (t77Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactPaidShift() {
        z77 z77Var = this.W5;
        if (z77Var != null && z77.E0(z77Var.k) < 0 && getStarsPrice() > 0) {
            return pm.M(2.0f);
        }
        return 0;
    }

    private int getCompactReactionsGap() {
        if (E2()) {
            return pm.M(6.0f);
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
        z77 z77Var;
        if (this.lc && this.m9 != 0 && (z77Var = this.W5) != null && z77Var.h5()) {
            return pm.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (E2()) {
            return pm.M(71.0f) * this.h7;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.g7) {
            return pm.M(71.0f);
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

    private fv1 getDraftMessageMeasureController() {
        ac2 ac2Var = this.Eb;
        if (ac2Var != null) {
            return ac2Var.R();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.Z0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            pm.p2(colorMatrix, 0.9f);
            pm.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.Z0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private fn2 getForwardVerifiedSpan() {
        fn2 fn2Var = this.w1;
        if (fn2Var == null) {
            in2 in2Var = new in2(getContext().getResources().getDrawable(2131232831).mutate(), getContext().getResources().getDrawable(2131232832).mutate());
            in2Var.x = true;
            fn2Var = new fn2(0, in2Var);
            this.w1 = fn2Var;
            fn2Var.d = false;
        }
        ((in2) fn2Var.c).b.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.u9, this.Dc), PorterDuff.Mode.MULTIPLY));
        this.w1.c((int) (ave.R2.getTextSize() * 0.95f));
        return this.w1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.t1) {
            parentWidth = this.O0;
        }
        if (!pm.E && pm.S1()) {
            if (!pm.R1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - pm.o1(parentWidth, 0, 0);
            }
            return parentWidth;
        }
        return parentWidth;
    }

    private int getNameAvatarCompactSize() {
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.d3()) {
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
        return pm.M(f);
    }

    private int getNameHeight() {
        int i;
        z77 z77Var;
        if (this.S9 && !F2()) {
            if (this.H9 == null) {
                return pm.M(31.0f);
            }
            return pm.M(37.66f);
        }
        if (E2() && (z77Var = this.W5) != null && z77Var.b3()) {
            i = pm.M(2.0f);
        } else {
            i = 0;
        }
        return ((int) (ave.Q2.getTextSize() + pm.M(5.0f))) + i;
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        nc2 nc2Var = this.Vb;
        boolean z = nc2Var.S2;
        boolean z2 = this.S9;
        float f3 = 0.0f;
        if (z) {
            f = pm.X1(!z2, z2, nc2Var.N1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = ave.Q2.getTextSize() + pm.M(5.0f);
        if (this.H9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = pm.M(f2);
        if (!F2()) {
            f3 = f;
        }
        return pm.V1(textSize, M, f3);
    }

    private ArrayList<bnc> getRecentRepliers() {
        fhc fhcVar;
        u77 u77Var = this.N;
        if (u77Var != null && !u77Var.d.isEmpty() && (fhcVar = ((z77) this.N.d.get(0)).k.replies) != null) {
            return fhcVar.recent_repliers;
        }
        fhc fhcVar2 = this.W5.k.replies;
        if (fhcVar2 != null) {
            return fhcVar2.recent_repliers;
        }
        return null;
    }

    private st9 getRoundVideoTimeline() {
        TLRPC.Document document;
        z77 z77Var = this.W5;
        if (z77Var != null) {
            document = z77Var.I0();
        } else {
            document = null;
        }
        if (document == null) {
            return null;
        }
        return this.W5.W1(rt9.a(document.id));
    }

    private int getSelectionOverlayColor() {
        int i;
        wue wueVar = this.Dc;
        if (wueVar == null) {
            return 0;
        }
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.b4()) {
            i = ave.Jc;
        } else {
            i = ave.ma;
        }
        return wueVar.h(i);
    }

    private int[] getSpokenWords() {
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.k != null && z77Var.h5() && !z77Var.M2) {
            return z77Var.k.voiceTranscriptionWords;
        }
        return null;
    }

    private float getUseTranscribeButtonProgress() {
        nc2 nc2Var = this.Vb;
        boolean z = nc2Var.q1;
        boolean z2 = this.O4;
        if (z) {
            float f = nc2Var.N1;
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
        z77 z77Var = this.W5;
        if (z77Var != null && this.P1 == 3 && this.s3 != null && !this.z1 && this.N == null && z77Var.h5()) {
            float c = this.s3.c(this.Vb) - pm.M(48.0f);
            if (c > 0.0f && T2()) {
                return loa.z(-this.pd, getVoiceHeaderTop(), c, 0.0f);
            }
        }
        return 0.0f;
    }

    public static String i4(z77 z77Var, z77 z77Var2, boolean z, int i) {
        fac facVar;
        jfc jfcVar;
        if (!z77Var.w1 && !z77Var.E4() && !z77.o4(z77Var.k) && !z77.r5(z77Var.k)) {
            if (!z77Var.r1 || z77Var.k.date != 2147483646) {
                if (z77Var.V != 0) {
                    return rf6.T(z77Var.V) + ", " + rf6.D0().o0().format(z77Var.V * 1000);
                } else if (z77Var.k2) {
                    return rf6.T(z77Var2.k.date) + ", " + rf6.D0().o0().format(z77Var2.k.date * 1000);
                } else if (z) {
                    if (gg7.w1(z77Var.K1).r4.m0.f) {
                        if (i == 0 && z77Var.m3()) {
                            i = ConnectionsManager.getInstance(z77Var.K1).getCurrentTime();
                        }
                        return rf6.L(i);
                    }
                    return rf6.M0(2131751133, null) + " " + rf6.D0().o0().format(z77Var2.k.date * 1000);
                } else if (z77Var.o2 && (jfcVar = (facVar = z77Var.k).fwd_from) != null && ((jfcVar.date != 0 || jfcVar.saved_date != 0) && !(z77.s1(facVar) instanceof qgc))) {
                    jfc jfcVar2 = z77Var.k.fwd_from;
                    int i2 = jfcVar2.saved_date;
                    if (i2 == 0) {
                        i2 = jfcVar2.date;
                    }
                    return rf6.O(i2);
                } else {
                    return rf6.D0().o0().format(z77Var2.k.date * 1000);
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
        return a3i.e(2);
    }

    public static StaticLayout l3(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder j4 = j4(charSequence);
        if (j4 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(j4, textPaint, i, truncateAt);
            int M = pm.M(2.0f) + Math.max(1, (int) Math.ceil(Math.max(textPaint.measureText(ellipsize, 0, ellipsize.length()), Layout.getDesiredWidth(ellipsize, textPaint))));
            return o3b.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    public static void o4() {
        if (Te == null) {
            TextPaint textPaint = new TextPaint(1);
            Te = textPaint;
            Ue = loa.j(textPaint, 1);
            TextPaint textPaint2 = new TextPaint(1);
            Ve = textPaint2;
            We = loa.j(textPaint2, 1);
        }
        float textSize = ave.i2.getTextSize() * 0.75f;
        Te.setTextSize(textSize);
        Ue.setTextSize(textSize);
        Ve.setTextSize(ave.S2.getTextSize() - getCompactHeaderTextShrink());
        We.setTextSize(ave.T2.getTextSize() - getCompactHeaderTextShrink());
    }

    public static void p0(ImageReceiver imageReceiver) {
        Bitmap m;
        if (imageReceiver != null && (m = imageReceiver.m()) != null) {
            m.recycle();
            imageReceiver.e0(null);
        }
    }

    public static StaticLayout v(SpannableStringBuilder spannableStringBuilder, TextPaint textPaint, int i, int[] iArr, int[] iArr2) {
        return StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, i).setIndents(iArr, iArr2).setMaxLines(2).setBreakStrategy(0).setHyphenationFrequency(0).setEllipsize(TextUtils.TruncateAt.END).setIncludePad(false).build();
    }

    public static cc2 x0(int i, String str, int i2, float f) {
        cc2 cc2Var = new cc2();
        cc2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, ave.G2, i2, TextUtils.TruncateAt.END), ave.G2, pm.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        cc2Var.d = staticLayout;
        cc2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            cc2Var.c = ((float) (cc2Var.b - Math.ceil(cc2Var.d.getLineWidth(0)))) / 2.0f;
            cc2Var.c -= (int) cc2Var.d.getLineLeft(0);
        }
        return cc2Var;
    }

    public final boolean A(MotionEvent motionEvent) {
        ac2 ac2Var;
        if (this.H9 == null || (ac2Var = this.Eb) == null || !ac2Var.c()) {
            return false;
        }
        boolean contains = this.I9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.J9 == null) {
            this.J9 = new a61(this);
        }
        if (motionEvent.getAction() == 0) {
            this.J9.c(contains);
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                this.J9.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.J9.i) {
                this.Eb.J1(this);
            }
            this.J9.c(false);
        } else if (motionEvent.getAction() == 3) {
            this.J9.c(false);
        }
        return this.J9.i;
    }

    public final void A0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = sq5.z().t(le4.D(document));
        if (t != null) {
            z0(t[0], t[1]);
        } else {
            z0(this.W5.H0, document.size);
        }
    }

    public final void A1(Canvas canvas, x77 x77Var, Path path, boolean z, float f, float f2, float f3) {
        CornerPathEffect cornerPathEffect;
        float f4;
        int i;
        if (!path.isEmpty() && f2 > 0.0f) {
            RectF rectF = this.Rd;
            path.computeBounds(rectF, false);
            canvas.save();
            canvas.scale(f, f, rectF.centerX(), rectF.centerY());
            this.Sd.setColor(ave.q1(f2 * f3, this.Yd));
            Paint paint = this.Sd;
            if (z) {
                cornerPathEffect = q96.c();
            } else {
                cornerPathEffect = null;
            }
            paint.setPathEffect(cornerPathEffect);
            canvas.drawPath(path, this.Sd);
            canvas.clipRect(rectF);
            canvas.clipPath(path);
            float f5 = 1.0f / f;
            canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
            ArrayList arrayList = x77Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                w77 w77Var = (w77) obj;
                StaticLayout staticLayout = w77Var.e;
                if (staticLayout != null) {
                    TextPaint paint2 = staticLayout.getPaint();
                    int color = paint2.getColor();
                    paint2.setColor(ave.q1(f3, en2.f(f2, en2.p(color, 255), this.Zd)));
                    canvas.save();
                    if (w77Var.p()) {
                        float f6 = x77Var.e;
                        if (w77Var.M) {
                            i = pm.M(10.0f);
                        } else {
                            i = 0;
                        }
                        f4 = f6 - i;
                    } else {
                        f4 = 0.0f;
                    }
                    canvas.translate(-f4, w77Var.t(x77Var.f, this.Vb) + this.Gd + w77Var.f);
                    w77Var.e.draw(canvas);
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
        z77 z77Var = this.W5;
        if (z77Var == null) {
            return;
        }
        float f = this.ye + this.ze;
        if (!z77Var.c4() || this.W5.E2) {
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
            f += pm.M(71 - compactAvatarColumnDp) * this.h7;
        }
        setTranslationX(f);
    }

    public final boolean B(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.B(android.view.MotionEvent):boolean");
    }

    public final void B0(int i) {
        int i2;
        int u0;
        int i3;
        int i4;
        int i5;
        if (this.W5.U4()) {
            if (this.W5.c4()) {
                i5 = ave.Ib;
            } else {
                i5 = ave.vd;
            }
            u0 = ave.u0(i5, this.Dc);
        } else {
            if (i == 0) {
                if (this.K5) {
                    if (this.W5.c4()) {
                        i3 = ave.Cb;
                    } else {
                        i3 = ave.id;
                    }
                    u0 = ave.u0(i3, this.Dc);
                } else {
                    pf9 pf9Var = this.w8;
                    if (pf9Var != null) {
                        u0 = pf9Var.h();
                    } else {
                        pf9 pf9Var2 = this.y8;
                        if (pf9Var2 != null) {
                            u0 = pf9Var2.h();
                        }
                    }
                }
            }
            if (this.W5.c4()) {
                i2 = ave.Ib;
            } else {
                i2 = ave.vd;
            }
            u0 = ave.u0(i2, this.Dc);
        }
        Drawable[] drawableArr = this.M2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            zb2 zb2Var = new zb2(this, i);
            ec2[] ec2VarArr = this.N2;
            ec2VarArr[i] = zb2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.W5.c4()) {
                i4 = ave.Ib;
            } else {
                i4 = ave.vd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{ave.u0(i4, this.Dc) & 436207615}), null, ec2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            ave.G1(drawable, u0 & 436207615, true);
        }
        drawableArr[i].setVisible(true, false);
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
        z77 z77Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.P1 != 7 || ((z77Var = this.W5) != null && z77Var.t4())) {
            photoBottom = getPhotoBottom() + this.z0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.R.i(this.Vb.N1) + pm.M(this.M ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - pm.M(8.5f);
        z77 z77Var2 = this.W5;
        float M4 = (z77Var2 == null || !z77Var2.Y2()) ? 0.0f : pm.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            ul7 ul7Var = ave.y3;
            if (c4()) {
                if (this.W5.f6()) {
                    f5 = 1.0f;
                    u0 = ave.u0(F2() ? ave.za : ave.Tc, this.Dc);
                    int i3 = this.l7;
                    f8 = z5 ? 24.0f : 22.0f;
                    ul7Var.getClass();
                    f7 = 4.0f;
                    bh0.r(ul7Var, ((i3 - pm.M(f8)) - pm.M(12.0f)) + M4, (M3 - pm.M(12.0f)) + f2);
                    ul7Var.setAlpha((int) (this.q4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    u0 = ave.u0(ave.ed, this.Dc);
                    int i4 = this.l7;
                    f8 = z5 ? 24.0f : 22.0f;
                    ul7Var.getClass();
                    bh0.r(ul7Var, ((i4 - pm.M(f8)) - pm.M(12.0f)) + M4, (M3 - pm.M(12.0f)) + f2);
                    ul7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                u0 = ave.u0(ave.yb, this.Dc);
                ul7Var.getClass();
                f6 = 18.5f;
                bh0.r(ul7Var, (this.l7 - pm.M(18.5f)) - pm.M(12.0f), ((f3 - pm.M(8.5f)) - pm.M(12.0f)) + f2);
                ul7Var.setAlpha((int) (f10 * 255.0f));
            }
            ul7Var.a(u0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, ul7Var.getBounds().centerX(), ul7Var.getBounds().centerY());
            }
            ul7Var.draw(canvas);
            ul7Var.setAlpha(255);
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
                            canvas.translate(pm.M(4.8f) * (f5 - f4), 0.0f);
                        }
                        bh0.r(drawable, ((this.l7 - pm.M(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        bh0.r(drawable, ((this.l7 - pm.M(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.q4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * pm.M(4.8f), 0.0f);
                        }
                        bh0.r(ave.z3, (this.l7 - pm.M(z5 ? 28.3f : 26.3f)) - ave.z3.getIntrinsicWidth(), (M3 - ave.z3.getIntrinsicHeight()) + f2);
                    } else {
                        bh0.r(ave.z3, (this.l7 - pm.M(z5 ? 23.5f : 21.5f)) - ave.z3.getIntrinsicWidth(), (M3 - ave.z3.getIntrinsicHeight()) + f2);
                    }
                    ave.z3.setAlpha((int) (this.q4 * 255.0f * f10));
                    drawable = ave.z3;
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
                        canvas.translate((f5 - f4) * pm.M(f7), 0.0f);
                    }
                    i2 = i2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    bh0.r(i2, ((this.l7 - pm.M(22.5f)) - i2.getIntrinsicWidth()) + M4, ((f3 - pm.M((this.I || this.H) ? 9.0f : 8.0f)) - i2.getIntrinsicHeight()) + f2);
                } else {
                    i2 = i2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    bh0.r(i2, ((this.l7 - pm.M(f6)) - i2.getIntrinsicWidth()) + M4, ((f3 - pm.M((this.I || this.H) ? 9.0f : 8.0f)) - i2.getIntrinsicHeight()) + f2);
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
                Drawable i22 = this.W5.f6() ? i2("drawableMsgStickerHalfCheck") : ave.A3;
                bh0.r(i22, ((this.l7 - pm.M(z5 ? 23.5f : 21.5f)) - i22.getIntrinsicWidth()) + M4, (M3 - i22.getIntrinsicHeight()) + f2);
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
                bh0.r(i23, (this.l7 - pm.M(18.0f)) - i23.getIntrinsicWidth(), ((f3 - pm.M((this.I || this.H) ? 9.0f : 8.0f)) - i23.getIntrinsicHeight()) + f2);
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
                M = i5 - pm.M(34.5f);
                M2 = pm.M(26.5f);
            } else {
                M = i5 - pm.M(32.0f);
                if (!this.I && !this.H) {
                    f11 = 21.0f;
                }
                M2 = pm.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.i4;
            rectF.set((int) (M + M4), f12, pm.M(14.0f) + i, pm.M(14.0f) + f12);
            int alpha = ave.Z1.getAlpha();
            ave.Z1.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, pm.M(f5), pm.M(f5), ave.Z1);
            ave.Z1.setAlpha(alpha);
            bh0.r(ave.d4, pm.M(6.0f) + i, f12 + pm.M(2.0f));
            ave.d4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, ave.d4.getBounds().centerX(), ave.d4.getBounds().centerY());
            }
            ave.d4.draw(canvas);
            ave.d4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final void B2() {
        ac2 ac2Var = this.Eb;
        if (ac2Var != null && ac2Var.i()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void B3(boolean z, boolean z2) {
        u77 u77Var;
        u77 u77Var2;
        int i;
        z77 z77Var;
        if (!z2 || (z77Var = this.W5) == null || !z77Var.a0) {
            if (z) {
                this.u3 = null;
                CheckBoxBase checkBoxBase = this.p1;
                wue wueVar = this.Dc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, wueVar, this);
                    this.p1 = checkBoxBase2;
                    if (this.R0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.H != wueVar) {
                    checkBoxBase.H = wueVar;
                    checkBoxBase.b();
                }
                CheckBoxBase checkBoxBase3 = this.p1;
                if (F2()) {
                    i = ave.a7;
                } else {
                    i = -1;
                }
                checkBoxBase3.A = i;
            }
            if (z && (((u77Var = this.N) != null && u77Var.d.size() > 1) || ((u77Var2 = this.Y5) != null && u77Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase4 = this.o1;
                wue wueVar2 = this.Dc;
                if (checkBoxBase4 == null) {
                    CheckBoxBase checkBoxBase5 = new CheckBoxBase(21, wueVar2, this);
                    this.o1 = checkBoxBase5;
                    if (!checkBoxBase5.y) {
                        checkBoxBase5.y = true;
                        checkBoxBase5.b();
                    }
                    if (this.R0) {
                        this.o1.l = true;
                    }
                } else if (checkBoxBase4.H != wueVar2) {
                    checkBoxBase4.H = wueVar2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.B4():void");
    }

    public final boolean C(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.C(android.view.MotionEvent):boolean");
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
        this.hc.setInterpolator(t43.f);
        this.ec = i;
        this.dc = i2;
        this.hc.addUpdateListener(new z30(this, z, (byte) 2));
        this.hc.addListener(new a8(this, z, (byte) 17));
        this.gc = true;
        this.hc.start();
    }

    public final boolean C1(Canvas canvas, StaticLayout staticLayout) {
        boolean z;
        ue6 ue6Var;
        int i;
        float f;
        z77 z77Var = this.W5;
        if (z77Var != null && this.k9 != z77Var) {
            try {
                if (z77Var.l2() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = null;
                if (z) {
                    ue6Var = (ue6) gg7.w1(this.g6).o4.N.get(ecf.I(z77Var));
                } else {
                    ue6Var = null;
                }
                if (this.e9 == null) {
                    if (ue6Var != null && ue6Var.h != null && ue6Var.c != null) {
                        TextPaint textPaint = this.f9;
                        if (textPaint == null) {
                            textPaint = new TextPaint(1);
                            this.f9 = textPaint;
                        }
                        textPaint.set(ave.i2);
                        this.e9 = new pfb(this, this.f9);
                        if (z77Var.c4()) {
                            i = ave.Sc;
                        } else {
                            i = ave.Rc;
                        }
                        int u0 = ave.u0(i, this.Dc);
                        this.e9.e.g(ave.q1(0.05f, u0), ave.q1(0.15f, u0), ave.q1(0.1f, u0), ave.q1(0.3f, u0));
                        pfb pfbVar = this.e9;
                        pfbVar.g.setPathEffect(new CornerPathEffect(pm.M(5.0f)));
                        pfbVar.J = null;
                        pfb pfbVar2 = this.e9;
                        if (z77Var.R1 >= 4) {
                            f = -1.0f;
                        } else {
                            f = 0.0f;
                        }
                        pfbVar2.m = f;
                        pfbVar2.n = 1.0f;
                        pfbVar2.p = true;
                        pfbVar2.k(staticLayout.getWidth());
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = ue6Var.h;
                        this.h9 = tL_textWithEntities2;
                        this.i9 = g4(tL_textWithEntities2, z77Var);
                        this.j9 = false;
                        if (ue6Var.d <= 0 && ue6Var.e >= 0) {
                            S3("", 0, ue6Var, false);
                            this.g9 = null;
                        } else {
                            S3(g4(ue6Var.c, z77Var), ue6Var.d, ue6Var, false);
                            this.g9 = ue6Var;
                        }
                    }
                }
                this.f9.setColor(ave.i2.getColor());
                this.f9.linkColor = ave.i2.linkColor;
                this.e9.k(staticLayout.getWidth());
                if (ue6Var != null && ue6Var != this.g9 && ue6Var.h == this.h9) {
                    this.g9 = ue6Var;
                    S3(g4(ue6Var.c, z77Var), ue6Var.d, ue6Var, true);
                } else if (!z && !this.j9) {
                    fac facVar = z77Var.k;
                    if (facVar != null) {
                        tL_textWithEntities = facVar.translatedText;
                    }
                    if (z77Var.M2 && tL_textWithEntities != null) {
                        this.j9 = true;
                        pfb pfbVar3 = this.e9;
                        CharSequence g4 = g4(tL_textWithEntities, z77Var);
                        pfbVar3.getClass();
                        pfbVar3.j(g4, g4.length(), null, 0, true);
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
                qe4.g(e, true);
                this.k9 = z77Var;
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

    public final fq9 C4() {
        if (this.W5 != null && e3()) {
            return (fq9) this.W5.z2.g.get(0);
        }
        return null;
    }

    public final boolean D(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.F7) {
            int x = (int) motionEvent.getX();
            int V1 = (int) V1(motionEvent);
            r77 r77Var = this.O;
            if (r77Var != null) {
                int i = r77Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof hc2)) {
                            hc2 hc2Var = (hc2) childAt;
                            if (hc2Var.F7 && hc2Var.N == this.N) {
                                int i3 = hc2Var.O.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - hc2Var.getLeft(), (V1(motionEvent) + getTop()) - hc2Var.getTop(), 0);
                                    boolean D = hc2Var.D(obtain);
                                    obtain.recycle();
                                    return D;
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
                    ac2 ac2Var = this.Eb;
                    if (ac2Var != null) {
                        if (this.A6) {
                            ac2Var.Z0(this);
                        } else {
                            ac2Var.F0(this);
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

    public final void D0() {
        z77 z77Var;
        ac2 ac2Var;
        tcd tcdVar;
        s8d s8dVar;
        mfc mfcVar;
        if (this.W5.E2() && !this.W5.C5()) {
            z77 z77Var2 = this.W5;
            if (!z77Var2.O0) {
                if (this.Eb != null && z77Var2.C4()) {
                    this.Eb.X0(this);
                    return;
                } else {
                    f4(this.k1, this.l1);
                    return;
                }
            }
        }
        z77 z77Var3 = this.W5;
        int i = z77Var3.D;
        int i2 = 0;
        if (i == 20) {
            fac facVar = z77Var3.k;
            if (facVar != null && (mfcVar = facVar.media) != null && !mfcVar.extended_media.isEmpty()) {
                TLRPC.ReplyMarkup replyMarkup = this.W5.k.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList.get(i2);
                        i2++;
                        Iterator<TL_keyboard.KeyboardInlineButton> it = keyboardInlineButtonRow.buttons.iterator();
                        if (it.hasNext()) {
                            this.Eb.T1(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !z77Var3.Y2()) {
            z77 z77Var4 = this.W5;
            int i3 = z77Var4.D;
            if (i3 == 12) {
                long j = z77.s1(z77Var4.k).user_id;
                if (j != 0) {
                    s8dVar = gg7.w1(this.g6).b2(Long.valueOf(j));
                } else {
                    s8dVar = null;
                }
                this.Eb.Q1(this, s8dVar, this.k1, this.l1);
            } else if (i3 == 5) {
                if (this.U3 != -1) {
                    E0(false);
                } else if (MediaController.x().H(this.W5) && !MediaController.x().G()) {
                    MediaController.x().P(this.W5, true);
                } else {
                    this.Eb.g2(this, this.W5);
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
                this.Eb.r0(this, this.k1, this.l1, false);
            } else if (this.P1 != 4 && !z77Var4.P2(true)) {
                z77 z77Var5 = this.W5;
                int i5 = z77Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.P1;
                    if (b == 1) {
                        if (this.U3 == -1) {
                            this.Eb.r0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (z77Var5.a1 != null) {
                        ac2 ac2Var2 = this.Eb;
                        if (ac2Var2 != null) {
                            ac2Var2.r0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.U3 == -1 && (tcdVar = z77.s1(z77Var5.k).webpage) != null) {
                            String str = tcdVar.embed_url;
                            if (str != null && str.length() != 0) {
                                this.Eb.u1(this.W5, tcdVar.embed_url, tcdVar.site_name, tcdVar.description, tcdVar.url, tcdVar.embed_width, tcdVar.embed_height);
                                return;
                            } else {
                                j4h.u(getContext(), tcdVar.url);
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
                    } else if (Build.VERSION.SDK_INT >= 26 && (ac2Var = this.Eb) != null) {
                        if (i5 == 16) {
                            ac2Var.w(this, 0.0f, 0.0f);
                            return;
                        } else {
                            ac2Var.X1(this, this.Y3, this.Z3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.Eb.r0(this, this.k1, this.l1, false);
            } else if (this.U3 != -1 && (!this.C1 || (!this.N5 && (((z77Var = this.W5) == null || !z77Var.P2(true)) && (!oia.v0 || !this.F1))))) {
                if (this.C1) {
                    E0(true);
                    return;
                }
                int i6 = this.U3;
                if (i6 == 0 || i6 == 3) {
                    E0(false);
                }
            } else {
                this.Eb.r0(this, this.k1, this.l1, false);
            }
        } else {
            int i7 = this.U3;
            if (i7 == -1) {
                this.Eb.r0(this, this.k1, this.l1, false);
            } else if (i7 == 0) {
                E0(false);
            }
        }
    }

    public void D1(float r18, android.graphics.Canvas r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.D1(float, android.graphics.Canvas, boolean):void");
    }

    public final boolean D2() {
        u77 u77Var;
        if (E2() && (u77Var = this.N) != null && this.O != null && !u77Var.b && !u77Var.i) {
            return true;
        }
        return false;
    }

    public final void D3(boolean z, boolean z2, boolean z3) {
        z77 z77Var;
        if (z || !z3 || (z77Var = this.W5) == null || !z77Var.a0) {
            CheckBoxBase checkBoxBase = this.p1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.o1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            v67 v67Var = this.Fb;
            float f = 0.0f;
            if (v67Var.e == z2) {
                if (v67Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    v67Var.d = f;
                    v67Var.f = false;
                    return;
                }
                return;
            }
            v67Var.e = z2;
            v67Var.f = z3;
            if (z3) {
                v67Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                v67Var.d = f;
            }
            v67Var.a();
            hc2 hc2Var = v67Var.m;
            if (hc2Var != null) {
                hc2Var.invalidate();
                if (hc2Var.getParent() != null) {
                    ((ViewGroup) hc2Var.getParent()).invalidate();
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

    public final boolean E(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.W5.D == 12) {
            ic2 ic2Var = this.z2;
            if (ic2Var == null) {
                ic2Var = new ic2(this);
                this.z2 = ic2Var;
            }
            hc2 hc2Var = ic2Var.a;
            z77 z77Var = hc2Var.W5;
            int[] iArr = hc2Var.Q2;
            Drawable[] drawableArr = hc2Var.M2;
            if (z77Var.D == 12) {
                int x = (int) motionEvent.getX();
                int V1 = (int) hc2Var.V1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = ic2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < ic2Var.g.size(); i++) {
                            cc2 cc2Var = (cc2) ic2Var.g.get(i);
                            float f = x;
                            float f2 = V1;
                            if (cc2Var.e.contains(f, f2)) {
                                a61 a61Var = cc2Var.f;
                                if (a61Var == null) {
                                    a61Var = new a61(hc2Var);
                                    cc2Var.f = a61Var;
                                }
                                a61Var.c(true);
                                rq9 rq9Var = cc2Var.g;
                                if (rq9Var != null) {
                                    rq9Var.setHotspot(f, f2);
                                    cc2Var.g.setState(iArr);
                                }
                                hc2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = V1;
                    if (hc2Var.y2.contains(f3, f4)) {
                        ic2Var.h = true;
                        hc2Var.sb.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        hc2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (ic2Var.h) {
                        if (hc2Var.Eb != null) {
                            ArrayList arrayList2 = ic2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                hc2Var.Eb.q1(hc2Var, ((cc2) ic2Var.g.get(0)).a);
                            } else {
                                hc2Var.Eb.q1(hc2Var, 5);
                            }
                        }
                        hc2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        ic2Var.h = false;
                        hc2Var.sb.c(false);
                        hc2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = ic2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < ic2Var.g.size(); i2++) {
                            cc2 cc2Var2 = (cc2) ic2Var.g.get(i2);
                            a61 a61Var2 = cc2Var2.f;
                            if (a61Var2 != null && a61Var2.i) {
                                ac2 ac2Var = hc2Var.Eb;
                                if (ac2Var != null) {
                                    ac2Var.q1(hc2Var, cc2Var2.a);
                                }
                                rq9 rq9Var2 = cc2Var2.g;
                                if (rq9Var2 != null) {
                                    rq9Var2.setState(StateSet.NOTHING);
                                }
                                cc2Var2.f.c(false);
                                hc2Var.playSoundEffect(0);
                                hc2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (ic2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, V1);
                        return false;
                    }
                    ArrayList arrayList4 = ic2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= ic2Var.g.size()) {
                                break;
                            }
                            cc2 cc2Var3 = (cc2) ic2Var.g.get(i3);
                            a61 a61Var3 = cc2Var3.f;
                            if (a61Var3 != null && a61Var3.i) {
                                rq9 rq9Var3 = cc2Var3.g;
                                if (rq9Var3 != null) {
                                    rq9Var3.setHotspot(x, V1);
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

    public final void E0(boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.E0(boolean):void");
    }

    public final void E1(Canvas canvas, float f, boolean z, float f2, StaticLayout staticLayout, float f3, boolean z2) {
        int i;
        float f4;
        nc2 nc2Var;
        vb2 vb2Var;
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
        hc2 hc2Var;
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
        nc2 nc2Var2;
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
        q99 q99Var;
        int i7;
        float f13;
        int i8;
        boolean z17;
        float f14;
        nc2 nc2Var3;
        float f15;
        float f16;
        boolean z18;
        int i9;
        boolean z19;
        boolean z20;
        boolean z21;
        z77 z77Var;
        z77 z77Var2;
        TextPaint textPaint;
        int i10;
        int i11;
        hc2 hc2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!hc2Var2.na || hc2Var2.P) && hc2Var2.c4()) || staticLayout == null) {
            return;
        }
        z77 z77Var3 = hc2Var2.W5;
        if ((!z77Var3.Z || hc2Var2.O == null) && (i = z77Var3.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = ave.N2;
                if (hc2Var2.E2()) {
                    i10 = hc2Var2.W5.c4() ? ave.dc : ave.Yd;
                } else {
                    i10 = ave.Tc;
                }
                int u0 = ave.u0(i10, hc2Var2.Dc);
                boolean M22 = hc2Var2.M2();
                z77 z77Var4 = hc2Var2.W5;
                if (M22) {
                    i11 = z77Var4.c4() ? ave.Yb : ave.Zd;
                } else {
                    i11 = z77Var4.c4() ? ave.dc : ave.Yd;
                }
                textPaint2.setColor(en2.f(hc2Var2.getVideoTranscriptionProgress(), u0, ave.u0(i11, hc2Var2.Dc)));
            } else {
                boolean c42 = hc2Var2.c4();
                z77 z77Var5 = hc2Var2.W5;
                if (c42) {
                    if (z77Var5.f6()) {
                        ave.N2.setColor(ave.u0(hc2Var2.F2() ? ave.za : ave.Tc, hc2Var2.Dc));
                    } else {
                        ave.N2.setColor(ave.u0(ave.Vd, hc2Var2.Dc));
                    }
                } else if (z77Var5.c4()) {
                    ave.N2.setColor(ave.u0(z2 ? ave.Yb : ave.dc, hc2Var2.Dc));
                } else {
                    ave.N2.setColor(ave.u0(z2 ? ave.Zd : ave.Yd, hc2Var2.Dc));
                }
            }
            if (hc2Var2.J2() || hc2Var2.I2()) {
                ave.N2.setColor(ave.u0(z2 ? ave.Zd : ave.Yd, hc2Var2.Dc));
            }
            float f17 = hc2Var2.getTransitionParams().M1 ? hc2Var2.getTransitionParams().N1 * f : f;
            if (f17 != 1.0f) {
                ave.N2.setAlpha((int) (textPaint.getAlpha() * f17));
            }
            canvas2.save();
            if (hc2Var2.M && !hc2Var2.c4() && !hc2Var2.J2() && !hc2Var2.I2()) {
                canvas2.translate(0.0f, pm.M(2.0f));
            }
            float f18 = hc2Var2.m7;
            nc2 nc2Var4 = hc2Var2.Vb;
            if (nc2Var4.x0) {
                f18 += nc2Var4.j0;
            }
            u77 u77Var = hc2Var2.N;
            if (u77Var == null || !u77Var.m.j) {
                f4 = f2;
            } else {
                f18 -= hc2Var2.getTranslationY();
                f4 = f2 + hc2Var2.N.m.g;
            }
            float f19 = f18;
            float f20 = f4;
            if (hc2Var2.M && hc2Var2.c4()) {
                f19 += pm.M(1.0f);
            }
            float f21 = f19;
            if (nc2Var4.x0) {
                float f22 = hc2Var2.ze;
                f4 += f22;
                f20 += f22;
            }
            float f23 = f4;
            boolean e6 = hc2Var2.W5.e6();
            q99 q99Var2 = hc2Var2.R;
            if (e6) {
                q99Var2.getClass();
            }
            if (nc2Var4.U0) {
                f20 = dd8.u(1.0f, nc2Var4.N1, nc2Var4.Z0, f20);
            }
            float f24 = f20;
            boolean c43 = hc2Var2.c4();
            RectF rectF = hc2Var2.i4;
            vb2 vb2Var2 = hc2Var2.X0;
            if (c43) {
                if (hc2Var2.F7) {
                    i6 = hc2Var2.E2() ? hc2Var2.getCommentButtonHeight() : pm.M(41.3f);
                } else {
                    i6 = 0;
                }
                int i12 = -i6;
                if (hc2Var2.W5.f6()) {
                    hc2Var2.T3();
                    j2 = hc2Var2.g2(1.0f, 1);
                } else {
                    j2 = hc2Var2.j2("paintChatTimeBackground");
                }
                int alpha = j2.getAlpha();
                float f25 = f17;
                ave.N2.setAlpha((int) (hc2Var2.q4 * 255.0f * f25));
                z77 z77Var6 = hc2Var2.W5;
                if (z77Var6 == null || z77Var6.D != 4) {
                    f11 = f23;
                    f12 = f25;
                } else {
                    float f26 = vb2Var2.F() ? 1.0f : vb2Var2.l1;
                    if (!vb2Var2.D()) {
                        f26 = 0.0f;
                    }
                    f11 = f23;
                    f12 = pm.V1(0.35f, 1.0f, f26);
                }
                z77 z77Var7 = hc2Var2.W5;
                if (z77Var7 != null && z77Var7.B0) {
                    cn cnVar = hc2Var2.p0;
                    f12 *= cnVar == null ? 0.0f : cnVar.e();
                }
                j2.setAlpha((int) loa.C(alpha, hc2Var2.q4, f12, 0.6f));
                if (hc2Var2.D4()) {
                    int M4 = pm.M(8.0f);
                    int i13 = oia.U0;
                    if (i13 > 2) {
                        i13 -= 2;
                    }
                    M3 = Math.min(M4, pm.M(i13));
                    z16 = oia.U0 >= 10;
                    c = 2;
                } else {
                    byte b = hc2Var2.P1;
                    if (b != 7 && b != 6 && hc2Var2.W5.D != 19) {
                        int[] iArr = vb2Var2.a1;
                        c = 2;
                        M3 = Math.min(pm.M(8.0f), Math.max(iArr[2], iArr[3]));
                        z16 = oia.U0 >= 10;
                    } else {
                        c = 2;
                        int M5 = pm.M(4.0f);
                        z77 z77Var8 = hc2Var2.W5;
                        M3 = M5 + ((z77Var8 == null || !z77Var8.Y2()) ? 0 : pm.M(8.0f));
                        z16 = false;
                    }
                }
                z77 z77Var9 = hc2Var2.W5;
                float M6 = f11 + ((z77Var9 == null || !z77Var9.Y2()) ? 0 : pm.M(-6.0f));
                if (hc2Var2.m0 != 0) {
                    M6 -= pm.M(18.0f);
                }
                float M7 = M6 - pm.M(z16 ? 6.0f : 4.0f);
                z77 z77Var10 = hc2Var2.W5;
                float M8 = (z77Var10 == null || !z77Var10.Y2()) ? 0.0f : pm.M(2.0f);
                int i14 = M3;
                if (hc2Var2.P1 != 7 || ((z77Var2 = hc2Var2.W5) != null && z77Var2.t4())) {
                    photoBottom = hc2Var2.getPhotoBottom() + hc2Var2.z0;
                } else {
                    photoBottom = f21 - ((1.0f - hc2Var2.getVideoTranscriptionProgress()) * (q99Var2.i(nc2Var4.N1) + pm.M(hc2Var2.M ? 4.0f : 5.0f)));
                }
                float f27 = photoBottom;
                float M9 = f27 - pm.M(23.0f);
                float max = Math.max(pm.M(17.0f), ave.N2.getTextSize() + pm.M(5.0f));
                if (hc2Var2.P1 != 7 || hc2Var2.E2() || hc2Var2.getVideoTranscriptionProgress() != 0.0f || (((z77Var = hc2Var2.W5) != null && z77Var.t4()) || !q99Var2.p)) {
                    q99Var = q99Var2;
                    i7 = i14;
                } else {
                    max = pm.M(18.0f);
                    q99Var = q99Var2;
                    canvas2.translate(Math.min(vb2Var2.q() + pm.M(55.0f), (hc2Var2.l7 - pm.M(18.0f)) - ((M8 * 2.0f) + (f3 + pm.M((z16 ? 12 : 8) + (hc2Var2.W5.c4() ? 20 : 0))))) - M7, vb2Var2.w() - (M9 + max));
                    i7 = (int) (max / 2.0f);
                }
                float f28 = M7 - M8;
                float f29 = M8 + M7 + f3;
                int i15 = z16 ? 12 : 8;
                if (hc2Var2.W5.c4()) {
                    f13 = max;
                    i8 = (hc2Var2.W5.D == 19 ? 4 : 0) + 20;
                } else {
                    f13 = max;
                    i8 = 0;
                }
                rectF.set(f28, M9, f29 + pm.M(i15 + i8), M9 + f13);
                yg5 yg5Var = hc2Var2.d6;
                if (yg5Var != null) {
                    yg5Var.c(canvas2, rectF, i7);
                } else if (!z77.o4(hc2Var2.W5.k)) {
                    if (hc2Var2.W5.E2() && hc2Var2.W5.D != 5) {
                        hc2Var2.H4.rewind();
                        float f30 = i7;
                        hc2Var2.H4.addRoundRect(rectF, f30, f30, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(hc2Var2.H4);
                        ImageReceiver imageReceiver = hc2Var2.W5.C5() ? vb2Var2 : hc2Var2.Y0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.g(canvas2);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint j22 = hc2Var2.j2("paintChatTimeBackground");
                        int alpha3 = j22.getAlpha();
                        j22.setAlpha((int) (alpha3 * hc2Var2.r4 * 0.4f));
                        canvas2.drawRoundRect(rectF, f30, f30, j22);
                        j22.setAlpha(alpha3);
                    } else {
                        hc2Var2.T3();
                        float f31 = i7;
                        canvas2.drawRoundRect(rectF, f31, f31, j2);
                    }
                }
                j2.setAlpha(alpha);
                float f32 = -staticLayout.getLineLeft(0);
                z77 z77Var11 = hc2Var2.W5;
                float M10 = f32 + ((z77Var11 == null || !z77Var11.Y2()) ? 0 : pm.M(-6.0f));
                if (hc2Var2.W5.e6()) {
                    q99Var.getClass();
                }
                if ((!gd2.T(hc2Var2.Wa) || hc2Var2.Wa.megagroup) && (hc2Var2.W5.k.flags & 1024) == 0 && hc2Var2.Sa == null && !hc2Var2.w6) {
                    i4 = i12;
                    nc2Var = nc2Var4;
                    str = "paintChatTimeBackground";
                    f21 = f21;
                    vb2Var = vb2Var2;
                    z17 = false;
                    c2 = 6;
                    f14 = M10;
                    f17 = f25;
                    c3 = 4;
                } else {
                    float lineWidth = (hc2Var2.ia - staticLayout.getLineWidth(0)) + M10;
                    q99Var.getClass();
                    int b2 = nc2Var4.b();
                    int i16 = nc2Var4.d2;
                    if (i16 >= 0 && i16 != b2 && !hc2Var2.gc) {
                        hc2Var2.C0(i16, b2, z);
                    }
                    boolean z22 = hc2Var2.gc;
                    if (z22) {
                        b2 = hc2Var2.dc;
                    }
                    boolean z23 = (b2 & 4) != 0;
                    boolean z24 = (b2 & 8) != 0;
                    if (z22) {
                        int i17 = hc2Var2.ec;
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
                        nc2Var3 = nc2Var4;
                        f15 = lineWidth;
                        str = "paintChatTimeBackground";
                        vb2Var = vb2Var2;
                        c2 = 6;
                        i4 = i12;
                        boolean z25 = z20;
                        z17 = z21;
                        float f34 = M6;
                        c3 = 4;
                        hc2Var2.U0(canvas2, z19, z25, f21, f25, f33, f34, 1.0f - hc2Var2.fc, z2);
                        boolean z26 = z19;
                        boolean z27 = z23;
                        boolean z28 = z24;
                        hc2Var2.U0(canvas, z27, z28, f21, f25, f33, f34, hc2Var2.fc, z2);
                        f21 = f21;
                        f16 = f34;
                        z18 = z27;
                        f17 = f25;
                        if (!hc2Var2.W5.c4()) {
                            if (!z26 && !z25) {
                                hc2Var2.H1(canvas, f17, f33, f16, 1.0f - hc2Var2.fc, z2);
                            }
                            if (!z18 && !z28) {
                                hc2Var2.H1(canvas, f17, f33, f16, hc2Var2.fc, z2);
                            }
                        }
                    } else {
                        nc2Var3 = nc2Var4;
                        float f35 = M6;
                        f15 = lineWidth;
                        boolean z29 = z23;
                        str = "paintChatTimeBackground";
                        boolean z30 = z24;
                        vb2Var = vb2Var2;
                        c2 = 6;
                        c3 = 4;
                        i4 = i12;
                        z17 = false;
                        if (!hc2Var2.W5.c4() && !z29 && !z30) {
                            hc2Var2.H1(canvas, f25, i4, f35, 1.0f, z2);
                        }
                        hc2Var2 = this;
                        hc2Var2.U0(canvas, z29, z30, f21, f25, i4, f35, 1.0f, z2);
                        f21 = f21;
                        f16 = f35;
                        z18 = z29;
                        f17 = f25;
                    }
                    if (hc2Var2.W5.c4()) {
                        canvas2 = canvas;
                        hc2Var2.H1(canvas2, f17, i4, f16, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    nc2Var = nc2Var3;
                    nc2Var.d2 = nc2Var3.b();
                    if (z18 && z && hc2Var2.getParent() != null) {
                        ((View) hc2Var2.getParent()).invalidate();
                    }
                    f14 = f15;
                }
                canvas2.save();
                float f36 = f24 + f14;
                hc2Var2.fa = f36;
                float M11 = (f27 - pm.M(7.3f)) - staticLayout.getHeight();
                hc2Var2.ga = M11;
                canvas2.translate(f36, M11);
                r3(canvas);
                staticLayout.draw(canvas2);
                canvas2.restore();
                ave.N2.setAlpha(255);
                c6 = z17;
                z3 = z16;
            } else {
                nc2Var = nc2Var4;
                vb2Var = vb2Var2;
                str = "paintChatTimeBackground";
                c = 2;
                c2 = 6;
                c3 = 4;
                if (hc2Var2.W5.E4()) {
                    i3 = -pm.M(48.0f);
                    if (hc2Var2.k7) {
                        i3 -= pm.M(4.0f);
                    }
                } else {
                    if (hc2Var2.F7) {
                        i2 = hc2Var2.E2() ? hc2Var2.getCommentButtonHeight() : pm.M(43.0f);
                    } else {
                        i2 = 0;
                    }
                    i3 = -i2;
                }
                i4 = i3;
                if (hc2Var2.J2()) {
                    M = hc2Var2.getCompactNameTimeY();
                } else if (hc2Var2.I2()) {
                    M = hc2Var2.getCompactAfterTextTimeY();
                } else {
                    M = ((f21 - pm.M((hc2Var2.I || hc2Var2.H) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i4;
                }
                float f37 = -staticLayout.getLineLeft(0);
                if (hc2Var2.W5.e6()) {
                    q99Var2.getClass();
                }
                if ((!gd2.T(hc2Var2.Wa) || hc2Var2.Wa.megagroup) && (hc2Var2.W5.k.flags & 1024) == 0 && hc2Var2.Sa == null && !nc2Var.G && !hc2Var2.w6 && !nc2Var.C) {
                    c4 = 0;
                    f5 = M;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f37;
                    q99Var2.getClass();
                    int b3 = nc2Var.b();
                    int i18 = nc2Var.d2;
                    if (i18 >= 0 && i18 != b3 && !hc2Var2.gc) {
                        hc2Var2.C0(i18, b3, z);
                    }
                    boolean z31 = hc2Var2.gc;
                    if (z31) {
                        b3 = hc2Var2.dc;
                    }
                    boolean z32 = (b3 & 4) != 0;
                    boolean z33 = (b3 & 8) != 0;
                    if (z31) {
                        int i19 = hc2Var2.ec;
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
                        hc2Var2.U0(canvas2, z35, z5, f21, f39, f38, f23, 1.0f - hc2Var2.fc, z2);
                        boolean z36 = z5;
                        boolean z37 = z32;
                        boolean z38 = z33;
                        hc2Var2.U0(canvas, z37, z38, f21, f39, f38, f23, hc2Var2.fc, z2);
                        f21 = f21;
                        f6 = f23;
                        z4 = z37;
                        f17 = f39;
                        if (!hc2Var2.W5.c4()) {
                            if (!z35 && !z36) {
                                hc2Var2.H1(canvas, f17, f38, f6, 1.0f - hc2Var2.fc, z2);
                            }
                            if (!z4 && !z38) {
                                hc2Var2.H1(canvas, f17, f38, f6, hc2Var2.fc, z2);
                            }
                        }
                    } else {
                        c5 = 0;
                        boolean z39 = z32;
                        boolean z40 = z33;
                        f5 = M;
                        if (!hc2Var2.W5.c4() && !z39 && !z40) {
                            hc2Var2.H1(canvas, f17, i4, f23, 1.0f, z2);
                        }
                        hc2Var2 = this;
                        float f40 = f17;
                        hc2Var2.U0(canvas, z39, z40, f21, f40, i4, f23, 1.0f, z2);
                        f21 = f21;
                        f6 = f23;
                        z4 = z39;
                        f17 = f40;
                    }
                    if (hc2Var2.W5.c4()) {
                        canvas2 = canvas;
                        hc2Var2.H1(canvas2, f17, i4, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    nc2Var.d2 = nc2Var.b();
                    if (z4 && z && hc2Var2.getParent() != null) {
                        ((View) hc2Var2.getParent()).invalidate();
                    }
                    f37 = lineWidth2;
                    c4 = c5;
                }
                canvas2.save();
                if (nc2Var.U0 && nc2Var.N1 != 1.0f) {
                    if (nc2Var.V0 != null) {
                        canvas2.translate(f24 + f37, f5);
                        int alpha4 = ave.N2.getAlpha();
                        ave.N2.setAlpha((int) (alpha4 * nc2Var.N1));
                        nc2Var.V0.draw(canvas2);
                        ave.N2.setAlpha(alpha4);
                        nc2Var.W0.draw(canvas2);
                    } else {
                        int alpha5 = ave.N2.getAlpha();
                        canvas2.save();
                        canvas2.translate(nc2Var.j1 + f37, f5);
                        float f41 = alpha5;
                        ave.N2.setAlpha((int) ((1.0f - nc2Var.N1) * f41));
                        nc2Var.W0.draw(canvas2);
                        canvas2.restore();
                        canvas2.translate(f24 + f37, f5);
                        ave.N2.setAlpha((int) (f41 * nc2Var.N1));
                        staticLayout.draw(canvas2);
                        ave.N2.setAlpha(alpha5);
                    }
                } else {
                    float f42 = f24 + f37;
                    hc2Var2.fa = f42;
                    hc2Var2.ga = f5;
                    canvas2.translate(f42, f5);
                    r3(canvas);
                    staticLayout.draw(canvas2);
                }
                canvas2.restore();
                z3 = c4 == 1 ? 1 : 0;
                c6 = c4;
            }
            int i20 = i4;
            if (hc2Var2.W5.c4()) {
                int b4 = nc2Var.b();
                int i21 = nc2Var.d2;
                if (i21 >= 0 && i21 != b4 && !hc2Var2.gc) {
                    hc2Var2.C0(i21, b4, z);
                }
                if (hc2Var2.gc) {
                    b4 = hc2Var2.dc;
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
                if (hc2Var2.Gd != 0.0f) {
                    canvas2.save();
                    f10 = 0.0f;
                    canvas2.translate(0.0f, hc2Var2.Gd);
                    r15 = true;
                } else {
                    f10 = 0.0f;
                    r15 = c6;
                }
                if (hc2Var2.gc) {
                    int i22 = hc2Var2.ec;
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
                        nc2Var2 = nc2Var;
                        f8 = f10;
                        z6 = z12;
                        c7 = 7;
                        c8 = 1;
                        hc2Var2.B1(canvas2, z10, z7, z6, z14, f9, z3, i20, f21, hc2Var2.fc, true, z2);
                    } else {
                        f8 = f10;
                        nc2Var2 = nc2Var;
                        c7 = 7;
                        c8 = 1;
                        float f43 = i20;
                        hc2Var2.B1(canvas, z11, z43, z13, z15, f9, z3, f43, f21, 1.0f - hc2Var2.fc, false, z2);
                        z6 = z12;
                        hc2Var2.B1(canvas, z10, z7, z6, z14, f9, z3, f43, f21, hc2Var2.fc, false, z2);
                    }
                    hc2Var = this;
                    canvas2 = canvas;
                } else {
                    f8 = f10;
                    nc2Var2 = nc2Var;
                    c7 = 7;
                    c8 = 1;
                    canvas2 = canvas;
                    B1(canvas2, z8, z7, z6, z9, f9, z3, i20, f21, 1.0f, false, z2);
                    hc2Var = this;
                }
                if (r15 != false) {
                    canvas2.restore();
                }
                nc2Var2.d2 = nc2Var2.b();
                if (z && z6 && hc2Var.getParent() != null) {
                    ((View) hc2Var.getParent()).invalidate();
                }
            } else {
                hc2Var = hc2Var2;
                f8 = 0.0f;
                c7 = 7;
                c8 = 1;
            }
            canvas2.restore();
            if (hc2Var.Ja != null) {
                if (hc2Var.Ha == f8 || hc2Var.Ia == f8) {
                    hc2Var.x();
                }
                hc2Var.Na.rewind();
                RectF rectF2 = pm.P;
                vb2 vb2Var3 = vb2Var;
                rectF2.set(vb2Var3.O0, vb2Var3.P0, vb2Var3.v(), vb2Var3.w());
                int[] iArr2 = vb2Var3.a1;
                float f44 = iArr2[c6];
                float[] fArr = hc2Var.Oa;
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
                Path path = hc2Var.Na;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF2, fArr, direction);
                canvas2.save();
                canvas2.clipPath(hc2Var.Na);
                hc2Var.Na.rewind();
                rectF2.set(hc2Var.Ha - pm.M(12.0f), hc2Var.Ia - pm.M(8.0f), hc2Var.Ha + ave.F3.getIntrinsicWidth() + pm.M(14.0f) + hc2Var.Ja.getWidth() + pm.M(12.0f), hc2Var.Ia + hc2Var.Ja.getHeight() + pm.M(8.0f));
                hc2Var.Na.addRoundRect(rectF2, pm.M(32.0f), pm.M(32.0f), direction);
                canvas2.clipPath(hc2Var.Na, Region.Op.DIFFERENCE);
                if (hc2Var.Ca == null) {
                    ssa ssaVar = hc2Var.Ma;
                    if (ssaVar == null) {
                        ssaVar = new ssa();
                        hc2Var.Ma = ssaVar;
                    }
                    ssaVar.h(en2.p(-1, 82));
                    hc2Var.Ma.setBounds((int) vb2Var3.O0, (int) vb2Var3.P0, (int) vb2Var3.v(), (int) vb2Var3.w());
                    hc2Var.Ma.draw(canvas2);
                }
                hc2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, hc2Var.getWidth(), hc2Var.getHeight(), (int) (hc2Var.Ga * 255.0f), 31);
                int alpha6 = ave.c2.getAlpha();
                ave.c2.setAlpha((int) (alpha6 * 0.7f));
                canvas.drawRoundRect(rectF2, pm.M(32.0f), pm.M(32.0f), ave.c2);
                ave.c2.setAlpha(alpha6);
                canvas.translate(hc2Var.Ha + pm.M(4.0f), hc2Var.Ia);
                Drawable drawable = ave.F3;
                char c10 = c6;
                drawable.setBounds(c10, c10, drawable.getIntrinsicWidth(), ave.F3.getIntrinsicHeight());
                ave.F3.draw(canvas);
                canvas.translate(ave.F3.getIntrinsicWidth() + pm.M(6.0f), f8);
                hc2Var.Ja.draw(canvas);
                canvas.restore();
                if (hc2Var.t2 != null && vb2Var3.U0 && hc2Var.D2 == 0) {
                    int i23 = oia.U0;
                    if (i23 > c) {
                        M2 = pm.M(i23 - c9);
                        z3 = oia.U0 >= 10 ? c8 : c10;
                    } else {
                        M2 = pm.M(i23);
                    }
                    int M12 = (int) (vb2Var3.O0 + pm.M(9.0f));
                    int M13 = (int) (vb2Var3.P0 + pm.M(6.0f));
                    float M14 = M12 - pm.M(4.0f);
                    float M15 = M13 - pm.M(1.5f);
                    int M16 = pm.M(4.0f) + hc2Var.c2 + M12;
                    if (z3) {
                        f8 = 2.0f;
                    }
                    rectF.set(M14, M15, pm.M(f8) + M16, pm.M(1.5f) + hc2Var.t2.getHeight() + M13);
                    canvas.drawRoundRect(rectF, M2, M2, hc2Var.j2(str));
                    canvas.save();
                    canvas.translate(M12 + (z3 ? c9 : c10), M13);
                    hc2Var.t2.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean E2() {
        z77 z77Var;
        if (F2() && (z77Var = this.W5) != null && !z77Var.c4()) {
            return true;
        }
        return false;
    }

    public final boolean E3(boolean z) {
        qf7 qf7Var;
        hc2 hc2Var;
        if (this.W5.h3()) {
            Drawable s = this.X0.s();
            if (s instanceof z69) {
                final z69 z69Var = (z69) s;
                String F0 = this.W5.F0();
                dpd p0 = cw6.e0(this.g6).p0(F0);
                if (p0 == null) {
                    cw6.e0(this.g6).f1(F0, true, true);
                    return false;
                }
                int G0 = this.W5.G0();
                if ("🎰".equals(this.W5.F0())) {
                    if (G0 >= 0 && G0 <= 64) {
                        qqa qqaVar = (qqa) z69Var;
                        if (qqaVar.W0 == null && !qqaVar.X0) {
                            int i = G0 - 1;
                            int T = qqa.T(i & 3);
                            int T2 = qqa.T((i >> 2) & 3);
                            int T3 = qqa.T(i >> 4);
                            if (T == 4 && T2 == 4 && T3 == 4) {
                                T = 5;
                                T3 = 5;
                                T2 = 5;
                            }
                            qqaVar.d1 = T;
                            qqaVar.e1 = T2;
                            qqaVar.f1 = T3;
                            z77 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            qqaVar.X0 = true;
                            hc2Var = this;
                            Utilities.e.b(new j75(qqaVar, p0, i2, messageObject, hc2Var, z, (byte) 4));
                        } else {
                            hc2Var = this;
                        }
                        if (hc2Var.W5.b4()) {
                            z69Var.O(Integer.MAX_VALUE, hc2Var.cc);
                        }
                        hc2Var.W5.n1 = false;
                    } else {
                        hc2Var = this;
                    }
                    if (z69Var.o0 == null && !z69Var.a1 && p0.documents.size() > 0) {
                        qqa qqaVar2 = (qqa) z69Var;
                        if (qqaVar2.o0 == null && !qqaVar2.a1) {
                            qqaVar2.a1 = true;
                            Utilities.e.b(new ua7(qqaVar2, p0, hc2Var.getMessageObject().K1, hc2Var.getMessageObject(), hc2Var, (byte) 28));
                            return true;
                        }
                    }
                } else {
                    if (z69Var.o0 == null && !z69Var.a1 && p0.documents.size() > 0) {
                        TLRPC.Document document = p0.documents.get(0);
                        le4.I(this.g6);
                        File M = le4.M(document, null, true, true);
                        if (z69Var.o0 == null && !z69Var.a1) {
                            final String z2 = pm.z2(M, 0);
                            if (TextUtils.isEmpty(z2)) {
                                ls3.q(this.g6).a(le4.t(null, document), this.W5, this);
                                le4.I(this.g6).a0(document, p0, 1, 1);
                            } else {
                                z69Var.a1 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final z69 z69Var2 = z69Var;
                                                String str = z2;
                                                if (z69Var2.Y0) {
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            z69 z69Var3 = z69Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    z69Var3.a1 = false;
                                                                    if (!z69Var3.X0 && z69Var3.Y0) {
                                                                        z69Var3.y(true);
                                                                        return;
                                                                    }
                                                                    z69Var3.g();
                                                                    z69Var3.E();
                                                                    z69Var3.t();
                                                                    return;
                                                                default:
                                                                    z69Var3.X0 = false;
                                                                    if (!z69Var3.a1 && z69Var3.Y0) {
                                                                        z69Var3.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                z69Var2.W0 = RLottieNative.b(str, null, null, null);
                                                if (z69Var2.W0 != null) {
                                                    i3 = z69Var2.W0.a[0];
                                                }
                                                if (z69Var2.W0 != null) {
                                                    int i4 = z69Var2.W0.a[1];
                                                }
                                                pm.h3(new uh7(z69Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final z69 z69Var3 = z69Var;
                                                z69Var3.o0 = RLottieNative.b(z2, z69Var3.e, null, null);
                                                pm.h3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        z69 z69Var32 = z69Var3;
                                                        switch (b) {
                                                            case 0:
                                                                z69Var32.a1 = false;
                                                                if (!z69Var32.X0 && z69Var32.Y0) {
                                                                    z69Var32.y(true);
                                                                    return;
                                                                }
                                                                z69Var32.g();
                                                                z69Var32.E();
                                                                z69Var32.t();
                                                                return;
                                                            default:
                                                                z69Var32.X0 = false;
                                                                if (!z69Var32.a1 && z69Var32.Y0) {
                                                                    z69Var32.y(true);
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
                        ls3.q(this.g6).v(this);
                    }
                    if (G0 >= 0 && G0 < p0.documents.size()) {
                        if (!z && this.W5.b4() && (qf7Var = (qf7) gg7.w1(this.g6).G3.get(F0)) != null && qf7Var.b == G0) {
                            z69Var.O(qf7Var.a, this.cc);
                        }
                        TLRPC.Document document2 = p0.documents.get(Math.max(G0, 0));
                        le4.I(this.g6);
                        File M2 = le4.M(document2, null, true, true);
                        if (z69Var.W0 == null && !z69Var.X0) {
                            final String z22 = pm.z2(M2, 0);
                            if (TextUtils.isEmpty(z22)) {
                                ls3.q(this.g6).a(le4.t(null, document2), this.W5, this);
                                le4.I(this.g6).a0(document2, p0, 1, 1);
                                this.W5.n1 = false;
                            } else {
                                if (z && z69Var.U == null && z69Var.V == null && z69Var.T == null) {
                                    z69Var.N = (byte) 2;
                                    z69Var.Z0 = true;
                                }
                                z69Var.X0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final z69 z69Var2 = z69Var;
                                                String str = z22;
                                                if (z69Var2.Y0) {
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            z69 z69Var32 = z69Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    z69Var32.a1 = false;
                                                                    if (!z69Var32.X0 && z69Var32.Y0) {
                                                                        z69Var32.y(true);
                                                                        return;
                                                                    }
                                                                    z69Var32.g();
                                                                    z69Var32.E();
                                                                    z69Var32.t();
                                                                    return;
                                                                default:
                                                                    z69Var32.X0 = false;
                                                                    if (!z69Var32.a1 && z69Var32.Y0) {
                                                                        z69Var32.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                z69Var2.W0 = RLottieNative.b(str, null, null, null);
                                                if (z69Var2.W0 != null) {
                                                    i3 = z69Var2.W0.a[0];
                                                }
                                                if (z69Var2.W0 != null) {
                                                    int i4 = z69Var2.W0.a[1];
                                                }
                                                pm.h3(new uh7(z69Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final z69 z69Var3 = z69Var;
                                                z69Var3.o0 = RLottieNative.b(z22, z69Var3.e, null, null);
                                                pm.h3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        z69 z69Var32 = z69Var3;
                                                        switch (b) {
                                                            case 0:
                                                                z69Var32.a1 = false;
                                                                if (!z69Var32.X0 && z69Var32.Y0) {
                                                                    z69Var32.y(true);
                                                                    return;
                                                                }
                                                                z69Var32.g();
                                                                z69Var32.E();
                                                                z69Var32.t();
                                                                return;
                                                            default:
                                                                z69Var32.X0 = false;
                                                                if (!z69Var32.a1 && z69Var32.Y0) {
                                                                    z69Var32.y(true);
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
                        ls3.q(this.g6).v(this);
                        this.W5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean F(MotionEvent motionEvent) {
        if (this.W5.M3()) {
            int x = (int) motionEvent.getX();
            int V1 = (int) V1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                float f2 = this.fa;
                if (f >= f2 && f <= f2 + this.ia) {
                    float f3 = V1;
                    float f4 = this.ga;
                    if (f3 >= f4 && f3 <= f4 + pm.M(20.0f)) {
                        this.p4 = true;
                        invalidate();
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.p4) {
                this.p4 = false;
                playSoundEffect(0);
                this.Eb.W0();
                invalidate();
                return true;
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
            z77 z77Var = this.W5;
            if (z77Var != null && !z77Var.Y2()) {
                this.W5.P = true;
            }
            byte b = this.P1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    A0(this.Q1);
                    le4 I = le4.I(i4);
                    TLRPC.Document document = this.Q1;
                    z77 z77Var2 = this.W5;
                    if (z77.h6(z77Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    I.a0(document, z77Var2, 2, i2);
                    this.W5.l1 = false;
                }
            } else {
                le4 I2 = le4.I(i4);
                TLRPC.Document document2 = this.Q1;
                z77 z77Var3 = this.W5;
                if (z77.h6(z77Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                I2.a0(document2, z77Var3, 2, i);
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
            le4.I(i4).g(this.Q1);
            radialProgress2.j(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void F1(float f, float f2, Canvas canvas, boolean z) {
        int i;
        float f3;
        z77 z77Var = this.W5;
        if (z77Var == null) {
            return;
        }
        if (this.me == null) {
            this.me = new ore(rf6.M0(2131742918, null), 14.0f, pm.o());
            this.pe = new Paint(1);
            Paint paint = new Paint(1);
            this.qe = paint;
            paint.setColor(-16777216);
            this.qe.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            a79 a79Var = new a79(2131624314, pm.M(26.0f), pm.M(26.0f));
            this.ne = a79Var;
            a79Var.I(0);
            this.ne.F(true);
            this.ne.N(this);
        }
        if (z77Var.c4()) {
            i = ave.Dc;
        } else {
            i = ave.lk;
        }
        int u0 = ave.u0(i, this.Dc);
        if (this.oe != u0) {
            this.oe = u0;
            a79 a79Var2 = this.ne;
            a79Var2.d0 = true;
            a79Var2.M(u0, "Artboard Outlines");
            this.ne.j();
            this.ne.R(0L);
        }
        float M = pm.M(28.0f);
        float M2 = pm.M(22.0f);
        float M3 = pm.M(8.0f) + M2 + pm.M(3.0f) + this.me.c + pm.M(12.0f);
        float f4 = this.y3;
        x77 x77Var = this.s3;
        if (x77Var != null) {
            f3 = x77Var.c;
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
        this.pe.setColor(ave.q1(0.156f * f2, u0));
        canvas.drawRoundRect(rectF, f6, f6, this.pe);
        int M4 = (int) ((rectF.left + pm.M(8.0f)) - pm.M(2.0f));
        int M5 = (int) (f - pm.M(13.0f));
        this.ne.setBounds(M4, M5, pm.M(26.0f) + M4, pm.M(26.0f) + M5);
        this.ne.setAlpha((int) (Color.alpha(u0) * f2));
        this.ne.draw(canvas);
        this.me.c(rectF.left + pm.M(8.0f) + M2 + pm.M(3.0f), f, f2, u0, canvas);
        canvas.restore();
    }

    public final boolean F2() {
        z77 z77Var = this.W5;
        if (z77Var != null) {
            z77Var.getClass();
            return oia.B0;
        }
        return ave.h1(this.Dc);
    }

    public final void F3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            gm7 gm7Var = this.yd;
            nc2 nc2Var = this.Vb;
            if (gm7Var != null && gm7Var.h) {
                this.Gd = 0.0f;
            } else {
                float f = i2 + i4 + nc2Var.j0;
                this.Gd = f - ((int) f);
            }
            drawable.setBounds((int) (i + nc2Var.h0), (int) (i2 + nc2Var.k0), (int) (i + i3 + nc2Var.i0), (int) (i2 + i4 + nc2Var.j0));
            if (drawable == this.T6) {
                this.Q8.set(drawable.getBounds());
            }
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
        m4(true, z2, false);
    }

    public final void G1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.G1(android.graphics.Canvas, int):void");
    }

    public final boolean G2() {
        z77 z77Var;
        int i;
        if (E2() && !this.H && (i = (z77Var = this.W5).D) != 16 && i != 27 && !z77Var.u3() && !this.W5.E4()) {
            z77 z77Var2 = this.W5;
            if (z77Var2.G != null || z77Var2.d1() != 0 || this.W5.k.post) {
                r77 r77Var = this.O;
                if (r77Var == null || (r77Var.l & 4) != 0) {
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

    public final boolean H(MotionEvent motionEvent) {
        float f;
        ac2 ac2Var;
        z77 z77Var = this.W5;
        if (z77Var == null || z77Var.Q0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.m0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float M = timeX - pm.M(f);
        float f3 = this.ia;
        if (this.W5.B0) {
            f2 = 1.0f - this.q4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - pm.M(2.0f);
        int timeY = ((int) getTimeY()) - pm.M(2.0f);
        RectF rectF = pm.P;
        rectF.set(M2, timeY, pm.M(16.0f) + M2 + this.ia, pm.M(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), V1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.o0 == null) {
                    this.o0 = new a61(this);
                }
                this.Vc = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.Vc = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.Vc && (ac2Var = this.Eb) != null) {
                ac2Var.a2(this);
            }
            this.Vc = false;
        } else if (motionEvent.getAction() == 3) {
            this.Vc = false;
        }
        a61 a61Var = this.o0;
        if (a61Var != null) {
            a61Var.c(this.Vc);
        }
        return this.Vc;
    }

    public final void H0() {
        z77 z77Var = this.W5;
        if (z77Var != null) {
            z77Var.L0 = !z77Var.L0;
            ac2 ac2Var = this.Eb;
            if (ac2Var != null) {
                ac2Var.m1(this, true);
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
        float p;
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
        int alpha = ave.N2.getAlpha();
        float k2 = k2(f2);
        StaticLayout staticLayout = this.Sa;
        nc2 nc2Var = this.Vb;
        float f13 = 0.0f;
        if (staticLayout == null && !nc2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = nc2Var.k1;
            if (z8) {
                f5 = this.ka;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = nc2Var.G;
            d = 1.0d;
            if (z9 && nc2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && nc2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && nc2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.lc || !nc2Var.o1) && z8 && !z3) {
                float f15 = nc2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = nc2Var.N1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            u77 u77Var = this.N;
            if (u77Var != null) {
                t77 t77Var = u77Var.m;
                if (t77Var.j) {
                    f14 += t77Var.g;
                }
            }
            if (nc2Var.x0) {
                f14 += this.ze;
            }
            boolean c4 = c4();
            z77 z77Var = this.W5;
            if (c4) {
                if (z77Var.f6()) {
                    i2 = i2("drawableMsgStickerReplies");
                } else {
                    i2 = ave.V3;
                }
            } else if (!z77Var.c4()) {
                if (z) {
                    i2 = ave.L3;
                } else {
                    i2 = ave.K3;
                }
            } else {
                i2 = i2("drawableMsgOutReplies");
            }
            float p2 = bh0.p(i2, f14, k2, ave.N2.getTextSize());
            if (z3) {
                f7 = nc2Var.N1 * f12;
            } else if (z4) {
                f7 = (1.0f - nc2Var.N1) * f12;
            } else {
                f7 = f12;
            }
            i2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, of4.y(pm.M(3.0f) + p2, this.Ta, 2.0f, f14), i2.getBounds().centerY());
            }
            i2.draw(canvas);
            i2.setAlpha(255);
            if (nc2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = p2;
                    ave.N2.setAlpha((int) ((1.0d - nc2Var.N1) * alpha));
                    canvas.translate(f14 + f8 + pm.M(3.0f), k2);
                    nc2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = p2;
                }
                ave.N2.setAlpha((int) (alpha * f7));
            } else {
                f8 = p2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + pm.M(3.0f), k2);
            StaticLayout staticLayout2 = this.Sa;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = nc2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.Sa != null) {
                f13 = f8 + this.Ta + pm.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (nc2Var.G) {
                ave.N2.setAlpha(alpha);
            }
            nc2Var.K = f14;
        }
        if (this.Pa != null) {
            boolean z10 = nc2Var.k1;
            if (z10) {
                f10 = this.ka;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.lc || !nc2Var.o1) && z10) {
                float f18 = nc2Var.L;
                float f19 = nc2Var.N1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            u77 u77Var2 = this.N;
            if (u77Var2 != null) {
                t77 t77Var2 = u77Var2.m;
                if (t77Var2.j) {
                    f17 += t77Var2.g;
                }
            }
            if (nc2Var.x0) {
                f17 += this.ze;
            }
            boolean c42 = c4();
            z77 z77Var2 = this.W5;
            if (c42) {
                if (z77Var2.f6()) {
                    i23 = i2("drawableMsgStickerViews");
                } else {
                    i23 = ave.U3;
                }
            } else if (!z77Var2.c4()) {
                if (z) {
                    i23 = ave.H3;
                } else {
                    i23 = ave.G3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                i23 = i2(str2);
            }
            float p3 = bh0.p(i23, f17, pm.M(1.5f) + k2, ave.N2.getTextSize() - pm.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((pm.M(3.0f) + i23.getIntrinsicWidth()) + this.Qa) / 2.0f) + f17, i23.getBounds().centerY());
            }
            i23.setAlpha((int) (f12 * 255.0f));
            i23.draw(canvas);
            i23.setAlpha(255);
            if (nc2Var.g2 != null) {
                canvas.save();
                ave.N2.setAlpha((int) ((d - nc2Var.N1) * alpha));
                canvas.translate(f17 + p3 + pm.M(3.0f), k2);
                nc2Var.g2.draw(canvas);
                canvas.restore();
                ave.N2.setAlpha((int) (alpha * nc2Var.N1));
            }
            canvas.save();
            canvas.translate(f17 + p3 + pm.M(3.0f), k2);
            this.Pa.draw(canvas);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.Qa + p3 + pm.M(f6) + f13;
            if (nc2Var.g2 != null) {
                ave.N2.setAlpha(alpha);
            }
            nc2Var.M = f17;
        }
        boolean z11 = this.w6;
        if (!z11 && !nc2Var.C) {
            return;
        }
        boolean z12 = nc2Var.k1;
        if (z12) {
            f9 = this.ka;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = nc2Var.C;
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
            float f21 = nc2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f22 = nc2Var.N1;
                f20 = (f20 * f22) + ((1.0f - f22) * f21);
            }
        }
        u77 u77Var3 = this.N;
        if (u77Var3 != null) {
            t77 t77Var3 = u77Var3.m;
            if (t77Var3.j) {
                f20 += t77Var3.g;
            }
        }
        if (nc2Var.x0) {
            f20 += this.ze;
        }
        boolean c43 = c4();
        z77 z77Var3 = this.W5;
        if (c43) {
            if (z77Var3.f6()) {
                i22 = i2("drawableMsgStickerPinned");
            } else {
                i22 = ave.T3;
            }
        } else if (!z77Var3.c4()) {
            if (z) {
                i22 = ave.P3;
            } else {
                i22 = ave.O3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            i22 = i2(str);
        }
        if (nc2Var.C) {
            boolean z14 = this.w6;
            float f23 = nc2Var.N1;
            float f24 = f12 * 255.0f;
            if (z14) {
                i22.setAlpha((int) (f24 * f23));
                p = bh0.p(i22, f20, k2, ave.N2.getTextSize() + pm.M(1.0f));
            } else {
                i22.setAlpha((int) ((1.0f - f23) * f24));
                p = bh0.p(i22, f20, k2, ave.N2.getTextSize() + pm.M(1.0f));
            }
        } else {
            i22.setAlpha((int) (f12 * 255.0f));
            p = bh0.p(i22, f20, k2, ave.N2.getTextSize() + pm.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (p / 2.0f) + f20, i22.getBounds().centerY());
        }
        i22.draw(canvas);
        i22.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        nc2Var.D = f20;
    }

    public final boolean H2() {
        if (p2() && this.H && this.O == null && !this.R9 && this.hd == 0) {
            return true;
        }
        return false;
    }

    public final void H3(byte[] bArr) {
        z77 z77Var = this.X5;
        if (z77Var == null) {
            z77Var = this.W5;
        }
        if (z77Var == null) {
            this.u3 = null;
            return;
        }
        l69 l69Var = this.u3;
        if (l69Var == null || !l69Var.f || !Arrays.equals(l69Var.g, bArr)) {
            this.u3 = new l69(this, z77Var.j1(), bArr);
        }
        this.E0 = true;
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
        z77 z77Var = this.W5;
        if (z77Var != null && imageReceiver == this.X0 && z77Var.V2()) {
            this.Eb.S(this.W5);
        }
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
        nc2 nc2Var = this.Vb;
        if (nc2Var.x0) {
            if (nc2Var.D0) {
                f4 -= getTranslationY();
                f3 = nc2Var.h0;
            } else if (nc2Var.t0) {
                float f6 = nc2Var.N1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (nc2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * nc2Var.s0);
            } else if (!z77.f5(this.W5.k) || !TextUtils.isEmpty(this.W5.z)) {
                f3 = nc2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (nc2Var.b1) {
            float f11 = nc2Var.N1;
            if (f11 != 1.0f) {
                x77 x77Var = nc2Var.e1;
                if (x77Var != null) {
                    arrayList = x77Var.f;
                } else {
                    arrayList = null;
                }
                ln lnVar = nc2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (x77Var != null) {
                    f2 = x77Var.e;
                } else {
                    f2 = 0.0f;
                }
                J0(f8, f9, canvas, arrayList, lnVar, false, f12, f2, true);
                x77 x77Var2 = this.s3;
                if (x77Var2 != null) {
                    arrayList2 = x77Var2.f;
                }
                ArrayList arrayList3 = arrayList2;
                ln lnVar2 = this.mb;
                float f13 = f * nc2Var.N1;
                if (x77Var2 != null) {
                    f10 = x77Var2.e;
                }
                J0(f8, f9, canvas, arrayList3, lnVar2, true, f13, f10, true);
                return;
            }
        }
        x77 x77Var3 = this.s3;
        if (x77Var3 != null) {
            arrayList2 = x77Var3.f;
        }
        ArrayList arrayList4 = arrayList2;
        ln lnVar3 = this.mb;
        if (x77Var3 != null) {
            f10 = x77Var3.e;
        }
        J0(f8, f9, canvas, arrayList4, lnVar3, true, f, f10, true);
    }

    public final void I1(Canvas canvas, float f, Runnable runnable) {
        c77 c77Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.g5()) {
            RadialProgress2 radialProgress2 = this.T0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            fq6 fq6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((pm.Y1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * pm.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((pm.Y1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * pm.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = pm.P;
            rectF3.set(rectF2);
            rectF3.inset(-pm.M(1.0f), -pm.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (M2()) {
                c77Var = this.U6;
            } else {
                c77Var = this.T6;
            }
            fq6Var.B = c77Var;
            radialProgress2.j.B = c77Var;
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
                canvas2.scale(f4, f4, rectF2.centerX(), pm.V1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.e1 == null) {
                    a79 a79Var = new a79(2131624022, pm.M(32.0f), pm.M(32.0f), true, null);
                    this.e1 = a79Var;
                    a79Var.N(this);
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
                    i2 = ave.u0(i3, this.Dc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.f1.setColor(i2);
                this.h1.setColor(i2);
                fq6Var.a(false);
                this.f1.setShader(fq6Var.d.getShader());
                this.h1.setShader(fq6Var.d.getShader());
                rectF3.set(this.e1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.f1);
                this.e1.m(canvas2, this.g1, 0L);
                canvas2.restore();
                canvas2.restore();
                this.h1.setAlpha((int) (255.0f * f3));
                this.h1.setStrokeWidth(pm.M(1.66f));
                RectF rectF4 = this.i4;
                rectF4.set(rectF2);
                rectF4.inset(pm.M(3.0f), pm.M(3.0f));
                y2a y2aVar = this.K4;
                canvas2.drawArc(rectF4, -90.0f, (1.0f - y2aVar.K) * (-360.0f), false, this.h1);
                xze xzeVar = this.s5;
                if (xzeVar == null) {
                    xzeVar = new xze();
                    this.s5 = xzeVar;
                }
                xzeVar.a((1.0f - y2aVar.K) * (-360.0f), f3, canvas, this.h1, rectF4);
                canvas2 = canvas;
            } else {
                a79 a79Var2 = this.e1;
                if (a79Var2 != null) {
                    a79Var2.y(true);
                    this.e1 = null;
                    if (this.s5 != null) {
                        this.s5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, pm.M((f * 1.5f) + 10.0f) * f, this.d1);
            canvas2.restore();
            if (this.c1 == null) {
                pc1 pc1Var = new pc1(3);
                this.c1 = pc1Var;
                z = false;
                pc1Var.g(-1, 0, 0);
                pc1 pc1Var2 = this.c1;
                pc1Var2.i = 14.0f;
                pc1Var2.e(10.0f);
                this.c1.a.setStrokeWidth(pm.O(1.5f));
                z2 = true;
                this.c1.f(1, false, false);
                this.c1.j = -pm.O(0.33f);
                this.c1.k = pm.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            pc1 pc1Var3 = this.c1;
            pc1Var3.i = f * 14.0f;
            pc1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - pm.M(10.0f), sin - pm.M(10.0f), pm.M(10.0f) + cos, pm.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, pm.M(10.0f) * f, paint);
            pc1 pc1Var4 = this.c1;
            if (pm.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            pc1Var4.d(z2);
            pc1 pc1Var5 = this.c1;
            pc1Var5.n = cos;
            pc1Var5.o = sin;
            pc1Var5.b(canvas2, f);
            canvas2.restore();
            return;
        }
        runnable.run();
    }

    public final boolean I2() {
        ArrayList arrayList;
        if (p2() && !G2() && this.N == null) {
            z77 z77Var = this.W5;
            int i = z77Var.D;
            if ((i == 0 || i == 19) && !this.U1 && !this.W1 && !this.X1 && this.m0 == 0 && this.ha != null && this.R.p && !z77Var.x2 && (arrayList = z77Var.C2) != null && !arrayList.isEmpty()) {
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
        z77 z77Var = this.X5;
        if (z77Var == null) {
            z77Var = this.W5;
        }
        this.E0 = false;
        ArrayList arrayList = this.D4;
        if (z77Var != null && z77Var.k.message != null && characterStyle != null) {
            if (this.s3 != null && !TextUtils.isEmpty(z77Var.z)) {
                CharSequence charSequence = z77Var.z;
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
                            w77 w77Var = (w77) this.s3.f.get(i6);
                            if (i4 >= w77Var.n && i4 < w77Var.r) {
                                this.D0 = i6;
                                this.E0 = false;
                                y3();
                                try {
                                    q96 s3 = s3();
                                    s3.d(w77Var.e, i4, 0.0f);
                                    w77Var.e.getSelectionPath(i4, i3, s3);
                                    if (i3 >= w77Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.s3.f.size(); i7++) {
                                            w77 w77Var2 = (w77) this.s3.f.get(i7);
                                            int i8 = w77Var2.r - w77Var2.n;
                                            q96 s32 = s3();
                                            s32.d(w77Var2.e, 0, w77Var2.w);
                                            w77Var2.e.getSelectionPath(0, i3 - w77Var2.n, s32);
                                            if (i3 < (w77Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = z77Var.v;
            if ((charSequence2 instanceof Spanned) && z77Var.C2 != null) {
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
                    for (int i10 = 0; i10 < z77Var.C2.size(); i10++) {
                        w77 w77Var3 = (w77) z77Var.C2.get(i10);
                        if (i2 >= w77Var3.n && i2 < w77Var3.r) {
                            this.D0 = i10;
                            this.E0 = false;
                            y3();
                            try {
                                q96 s33 = s3();
                                s33.d(w77Var3.e, i2, 0.0f);
                                w77Var3.e.getSelectionPath(i2, i, s33);
                                if (i >= w77Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < z77Var.C2.size(); i11++) {
                                        w77 w77Var4 = (w77) z77Var.C2.get(i11);
                                        int i12 = w77Var4.r - w77Var4.n;
                                        q96 s34 = s3();
                                        s34.d(w77Var4.e, 0, w77Var4.w);
                                        w77Var4.e.getSelectionPath(0, i - w77Var4.n, s34);
                                        if (i < (w77Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                qe4.g(e2, true);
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

    public final boolean J(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.W1) {
            kc2 L1 = L1();
            hc2 hc2Var = L1.a;
            boolean z = hc2Var.W1;
            ArrayList arrayList = hc2Var.O5;
            x96 x96Var = hc2Var.A4;
            if (z) {
                int x = (int) motionEvent.getX();
                int V1 = (int) hc2Var.V1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (hc2Var.R1 && hc2Var.B1 && hc2Var.U3 != -1 && x >= (i2 = hc2Var.Q3) && x <= pm.M(48.0f) + i2 && V1 >= (i3 = hc2Var.R3) && V1 <= pm.M(48.0f) + i3 && hc2Var.T0.i.q != 4) {
                        hc2Var.V3 = true;
                        hc2Var.invalidate();
                        return true;
                    } else if (hc2Var.R1 && hc2Var.X0.G(x, V1)) {
                        L1.v = true;
                        return true;
                    } else if (hc2Var.s2 == null || V1 < hc2Var.b2) {
                        return false;
                    } else {
                        try {
                            int M = x - ((hc2Var.s0 + pm.M(10.0f)) + hc2Var.d2);
                            int i4 = V1 - hc2Var.b2;
                            int lineForVertical = hc2Var.s2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = hc2Var.s2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = hc2Var.s2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + hc2Var.s2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) hc2Var.W5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof bff) && !bff.h) || pm.E1()) {
                                return false;
                            }
                            ba6 ba6Var = hc2Var.x4;
                            if (ba6Var == null || ba6Var.i != clickableSpanArr[0]) {
                                x96Var.l(ba6Var, true);
                                ba6 ba6Var2 = new ba6(clickableSpanArr[0], hc2Var.Dc, f, i4, 0);
                                hc2Var.x4 = ba6Var2;
                                if (hc2Var.W5.c4()) {
                                    i = ave.xc;
                                } else {
                                    i = ave.we;
                                }
                                ba6Var2.d(ave.u0(i, hc2Var.Dc));
                                hc2Var.B0 = -10;
                                hc2Var.B4 = 2;
                                try {
                                    q96 b = hc2Var.x4.b();
                                    int[] f2 = f2(spannable, hc2Var.x4.i);
                                    b.d(hc2Var.s2, f2[0], 0.0f);
                                    hc2Var.s2.getSelectionPath(f2[0], f2[1], b);
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                                x96Var.a(hc2Var.x4, 2);
                            }
                            hc2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (hc2Var.B4 != 2 && !L1.v && !hc2Var.V3) {
                        hc2Var.x3(2);
                        return false;
                    } else if (hc2Var.V3) {
                        hc2Var.V3 = false;
                        hc2Var.playSoundEffect(0);
                        hc2Var.E0(false);
                        hc2Var.invalidate();
                        return false;
                    } else {
                        ba6 ba6Var3 = hc2Var.x4;
                        if (ba6Var3 != null) {
                            CharacterStyle characterStyle = ba6Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                j4h.u(hc2Var.getContext(), ((URLSpan) hc2Var.x4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(hc2Var);
                            }
                            hc2Var.x3(2);
                            return false;
                        }
                        L1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            kq0 kq0Var = (kq0) arrayList.get(i5);
                            if (jvd.c(kq0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                hc2Var.playSoundEffect(0);
                                hc2Var.Eb.L0(hc2Var, kq0Var.i);
                                hc2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        hc2Var.x3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void J0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.ln r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.J0(float, float, android.graphics.Canvas, java.util.ArrayList, ln, boolean, float, float, boolean):void");
    }

    public final void J1() {
        pfb pfbVar = this.e9;
        if (pfbVar != null) {
            try {
                pfbVar.e.b = -1L;
                View view = pfbVar.a;
                pn.release(view, pfbVar.C);
                pn.release(view, pfbVar.D);
                pfbVar.D = null;
                pfbVar.C = null;
            } catch (Exception e) {
                qe4.g(e, true);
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
        z77 z77Var = this.X5;
        if (z77Var == null) {
            z77Var = this.W5;
        }
        if (z77Var == null) {
            this.u3 = null;
            return;
        }
        l69 l69Var = this.u3;
        if (l69Var == null || !l69Var.e || l69Var.c != (-i)) {
            this.u3 = new l69(this, z77Var.j1(), i);
        }
        this.E0 = true;
    }

    public final void K() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.K():void");
    }

    public final void K0(Canvas canvas, float f) {
        gm7 gm7Var;
        z77 z77Var = this.W5;
        if (z77Var != null && !z77Var.E4()) {
            float f2 = this.x0;
            nc2 nc2Var = this.Vb;
            if (nc2Var.o2) {
                float f3 = nc2Var.q2;
                float f4 = nc2Var.N1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (nc2Var.N1 != 1.0f && nc2Var.H0 && ((gm7Var = this.yd) == null || !gm7Var.h)) {
                canvas.save();
                c77 c77Var = this.T6;
                if (c77Var != null) {
                    Rect bounds = c77Var.getBounds();
                    if (this.W5.c4() && !this.I6 && !this.I) {
                        canvas.clipRect(pm.M(4.0f) + bounds.left, pm.M(4.0f) + bounds.top, bounds.right - pm.M(10.0f), bounds.bottom - pm.M(4.0f));
                    } else {
                        canvas.clipRect(pm.M(4.0f) + bounds.left, pm.M(4.0f) + bounds.top, bounds.right - pm.M(4.0f), bounds.bottom - pm.M(4.0f));
                    }
                }
                J0(this.r0, f5, canvas, nc2Var.I0, nc2Var.P0, false, (1.0f - nc2Var.N1) * f, this.W5.y2, false);
                z77 z77Var2 = this.W5;
                J0(this.r0, f5, canvas, z77Var2.C2, this.mb, true, f * nc2Var.N1, z77Var2.y2, false);
                canvas.restore();
            } else {
                z77 z77Var3 = this.W5;
                J0(this.r0, f5, canvas, z77Var3.C2, this.mb, true, f, z77Var3.y2, false);
            }
        }
        if (a4()) {
            I0(canvas, f);
        }
    }

    public final ob2 K1() {
        ob2 ob2Var = this.Q4;
        if (ob2Var == null) {
            ob2 ob2Var2 = new ob2(this);
            this.Q4 = ob2Var2;
            return ob2Var2;
        }
        return ob2Var;
    }

    public final boolean K2(z77 z77Var) {
        int i = z77.s1(this.W5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.g6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - z77Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - z77Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public final void K3(String str) {
        L3(false, -1, str, false);
    }

    public final boolean L(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.L(android.view.MotionEvent):boolean");
    }

    public final void L0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.L0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final kc2 L1() {
        kc2 kc2Var = this.b1;
        if (kc2Var == null) {
            kc2 kc2Var2 = new kc2(this);
            this.b1 = kc2Var2;
            return kc2Var2;
        }
        return kc2Var;
    }

    public final boolean L2() {
        wue wueVar = this.Dc;
        if (wueVar != null) {
            return wueVar.a();
        }
        return ave.I.o();
    }

    public final boolean L3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.L3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final boolean M(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.M(android.view.MotionEvent):boolean");
    }

    public final boolean M0() {
        z77 z77Var;
        if (this.Ec && (z77Var = this.W5) != null && z77Var.c4() && ave.u0(ave.ob, this.Dc) != 0) {
            return true;
        }
        return false;
    }

    public final boolean M1(dc2 dc2Var, q96 q96Var, Layout layout, int i) {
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
                    dc2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (dc2Var.b != i) {
            return false;
        }
        q96Var.rewind();
        int spanStart = spanned.getSpanStart(this.G4);
        int spanEnd = spanned.getSpanEnd(this.G4);
        q96Var.c = true;
        q96Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, q96Var);
        q96Var.a();
        this.E4.k();
        return true;
    }

    public boolean M2() {
        if (((isPressed() && this.J6) || ((!this.J6 && this.C6) || this.D6)) && !h4() && !x2()) {
            z77 z77Var = this.W5;
            if (z77Var == null || !z77Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void M3(float f, float f2, float f3, float f4) {
        vb2 vb2Var = this.X0;
        vb2Var.g0(f, f2, f3, f4);
        byte b = this.P1;
        if (b != 4 && b != 2) {
            return;
        }
        this.S3 = (int) (vb2Var.O0 + pm.M(8.0f));
        int M = (int) (vb2Var.P0 + pm.M(8.0f));
        this.T3 = M;
        int i = this.S3;
        int M2 = pm.M(24.0f) + this.T3;
        this.U0.o(i, M, pm.M(24.0f) + i, M2);
        this.Q3 = (int) vp1.x(vb2Var.Q0, pm.M(48.0f), 2.0f, f);
        int x = (int) vp1.x(vb2Var.R0, pm.M(48.0f), 2.0f, vb2Var.P0);
        this.R3 = x;
        int i2 = this.Q3;
        int i3 = this.R3;
        this.T0.o(i2, x, pm.M(48.0f) + i2, pm.M(48.0f) + i3);
    }

    public final int N() {
        return le4.I(this.g6).l(getFilename());
    }

    public final boolean N0(android.graphics.Canvas r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.N0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final boolean N1(dc2 dc2Var, q96 q96Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (M1(dc2Var, q96Var, ((w77) arrayList.get(i)).e, i)) {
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

    public final void N3(defpackage.z77 r110, defpackage.u77 r111, boolean r112, boolean r113, boolean r114, boolean r115) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.N3(z77, u77, boolean, boolean, boolean, boolean):void");
    }

    public final boolean O(MotionEvent motionEvent) {
        rq9 rq9Var;
        hc2 hc2Var;
        ac2 ac2Var;
        iqb iqbVar;
        int i;
        iqb iqbVar2;
        if (this.R9 && this.C9 != null && (rq9Var = this.b3) != null && (this.Va != null || this.Wa != null)) {
            boolean contains = rq9Var.getBounds().contains((int) motionEvent.getX(), (int) V1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.c3 = contains;
                if (contains) {
                    this.b3.setHotspot((int) motionEvent.getX(), (int) V1(motionEvent));
                    this.b3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.c3 && (ac2Var = this.Eb) != null) {
                    if (this.a7) {
                        s8d s8dVar = this.fb;
                        if (s8dVar != null && s8dVar.bot_inline_placeholder == null) {
                            ac2Var.v0(this, s8dVar.id);
                        } else {
                            String p = iif.p(s8dVar);
                            ac2 ac2Var2 = this.Eb;
                            if (p == null) {
                                p = this.W5.k.via_bot_name;
                            }
                            ac2Var2.e0(p);
                        }
                    } else {
                        s8d s8dVar2 = this.Va;
                        if (s8dVar2 != null) {
                            ac2Var.Q1(this, s8dVar2, motionEvent.getX(), V1(motionEvent));
                        } else {
                            iqb iqbVar3 = this.Wa;
                            if (iqbVar3 != null) {
                                jfc jfcVar = this.W5.k.fwd_from;
                                if (jfcVar != null) {
                                    int i2 = jfcVar.channel_post;
                                    iqbVar = this.gb;
                                    i = i2;
                                } else {
                                    iqbVar = iqbVar3;
                                    i = 0;
                                }
                                if (iqbVar != null) {
                                    iqbVar2 = iqbVar;
                                } else {
                                    iqbVar2 = iqbVar3;
                                }
                                hc2Var = this;
                                ac2Var.c0(hc2Var, iqbVar2, i, this.k1, this.l1, false);
                                hc2Var.b3.setState(StateSet.NOTHING);
                                hc2Var.c3 = false;
                                return hc2Var.c3;
                            }
                        }
                    }
                }
                hc2Var = this;
                hc2Var.b3.setState(StateSet.NOTHING);
                hc2Var.c3 = false;
                return hc2Var.c3;
            }
            hc2Var = this;
            return hc2Var.c3;
        }
        this.c3 = false;
        return false;
    }

    public void O0(Canvas canvas) {
        if (!this.W5.O0 && this.ya != 1.0f) {
            vb2 vb2Var = this.X0;
            int[] iArr = vb2Var.a1;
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
            RectF rectF = pm.P;
            rectF.set(vb2Var.O0, vb2Var.P0, vb2Var.v(), vb2Var.w());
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
                vb2Var.g(canvas);
            } else {
                float f5 = vb2Var.O0;
                float f6 = vb2Var.P0;
                float f7 = vb2Var.Q0;
                float f8 = vb2Var.R0;
                ImageReceiver imageReceiver = this.Y0;
                imageReceiver.g0(f5, f6, f7, f8);
                imageReceiver.q0(vb2Var.a1);
                imageReceiver.g(canvas);
            }
            P0(canvas);
            canvas.restore();
        }
    }

    public final int O1(int[] iArr, float f, float f2) {
        x77 x77Var;
        int i = -1;
        if (this.s3 != null) {
            float f3 = this.y3;
            if (f >= f3) {
                float f4 = this.z3;
                if (f2 >= f4 && f <= f3 + x77Var.c) {
                    nc2 nc2Var = this.Vb;
                    if (f2 <= f4 + x77Var.c(nc2Var)) {
                        float voiceHeaderShift = getVoiceHeaderShift();
                        float f5 = 0.0f;
                        if (voiceHeaderShift > 0.0f && f2 < (this.z3 + voiceHeaderShift) - pm.M(4.0f)) {
                            return -1;
                        }
                        float f6 = f2 - this.z3;
                        w77 w77Var = null;
                        int i2 = 0;
                        while (i2 < this.s3.f.size()) {
                            w77 w77Var2 = (w77) this.s3.f.get(i2);
                            if (w77Var != null && w77Var2.t(this.s3.f, nc2Var) > f6) {
                                break;
                            }
                            i2++;
                            w77Var = w77Var2;
                        }
                        if (w77Var != null && w77Var.e != null) {
                            float f7 = this.y3;
                            if (w77Var.p()) {
                                f5 = this.s3.e;
                            }
                            float f8 = f - (f7 - f5);
                            int lineForVertical = w77Var.e.getLineForVertical((int) (f6 - (w77Var.t(this.s3.f, nc2Var) + w77Var.f)));
                            float lineLeft = w77Var.e.getLineLeft(lineForVertical);
                            if (f8 >= lineLeft && f8 <= w77Var.e.getLineWidth(lineForVertical) + lineLeft) {
                                int offsetForHorizontal = w77Var.e.getOffsetForHorizontal(lineForVertical, f8) + w77Var.n;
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

    public void O3(z77 z77Var, u77 u77Var, boolean z, boolean z2, boolean z3) {
        P3(z77Var, u77Var, z, z2, z3, false);
    }

    public final boolean P(MotionEvent motionEvent) {
        ac2 ac2Var;
        s8d s8dVar;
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
                if (motionEvent.getAction() == 1 && this.i3 && (ac2Var = this.Eb) != null && (s8dVar = this.Va) != null) {
                    Drawable drawable = this.cb.f[0];
                    if (drawable instanceof en) {
                        document = ((en) drawable).e;
                    } else {
                        document = null;
                    }
                    ac2Var.R0(this, s8dVar, document, this.bb);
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

    public void P0(Canvas canvas) {
        if (this.Ca == null) {
            return;
        }
        canvas.save();
        vb2 vb2Var = this.X0;
        canvas.translate(vb2Var.O0, vb2Var.P0);
        this.Ca.c(canvas, this, (int) vb2Var.Q0, (int) vb2Var.R0, vb2Var.getAlpha(), this.Fd);
        canvas.restore();
        invalidate();
    }

    public final void P1() {
        z77 z77Var = this.X5;
        if (z77Var == null) {
            z77Var = this.W5;
        }
        z77 z77Var2 = z77Var;
        this.W5 = null;
        O3(z77Var2, this.N, this.I, this.H, this.J);
    }

    public final boolean P2() {
        iqb iqbVar = this.gb;
        if (iqbVar != null) {
            return iqbVar.verified;
        }
        s8d s8dVar = this.eb;
        if (s8dVar != null && s8dVar.verified) {
            return true;
        }
        return false;
    }

    public void P3(z77 z77Var, u77 u77Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.R0) {
            N3(z77Var, u77Var, z, z2, z3, z4);
            return;
        }
        this.X5 = z77Var;
        this.Y5 = u77Var;
        this.a6 = z;
        this.Z5 = z2;
        this.b6 = z3;
        this.c6 = z4;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            invalidate();
            B2();
        }
    }

    public final boolean Q0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        z77 z77Var;
        ac2 ac2Var;
        String str;
        boolean c = jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.g6;
        if (!c && !jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (jvd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                hba B = hba.B(i2);
                z77 z77Var2 = this.W5;
                if (z77Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(z77.E0(z77Var2.k));
                    sb.append("_");
                    sb.append(z77Var2.j1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (ac2Var = this.Eb) != null && ac2Var.j1(this, 3) && TextUtils.equals(this.Eb.S0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            hba B2 = hba.B(i2);
            if (this.W5 != null && keyboardButtonProto != null) {
                if (jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(z77.E0(z77Var.k) + "_" + z77Var.j1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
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

    public final boolean R(defpackage.z77 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.R(z77):boolean");
    }

    public final void R0(float f, Canvas canvas, boolean z) {
        x77 x77Var;
        ln lnVar = this.mb;
        nc2 nc2Var = this.Vb;
        if (lnVar != null && (this.s3 != null || nc2Var.e1 != null)) {
            lnVar.a();
        }
        if (nc2Var.c1 && nc2Var.N1 != 1.0f && (x77Var = this.s3) != null && nc2Var.e1 != null) {
            boolean z2 = this.je;
            boolean z3 = !z2;
            if (z2) {
                x77Var = nc2Var.e1;
            }
            S0(canvas, x77Var, z3, z, f);
        } else {
            if (nc2Var.b1) {
                float f2 = nc2Var.N1;
                if (f2 != 1.0f) {
                    S0(canvas, nc2Var.e1, false, z, (1.0f - f2) * f);
                    S0(canvas, this.s3, true, z, f * nc2Var.N1);
                }
            }
            S0(canvas, this.s3, true, z, f);
        }
        if (!z) {
            I0(canvas, f);
        }
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.k != null && z77Var.h5()) {
            z77 z77Var2 = this.W5;
            if (!z77Var2.k.voiceTranscriptionFinal && k9f.o(z77Var2)) {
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
        c77 c77Var;
        this.O0 = i;
        this.P0 = i2;
        this.Pb = i2;
        if ((this.W5 != null && s2() && this.W5.f6()) || ((c77Var = this.T6) != null && c77Var.a != null)) {
            invalidate();
        }
    }

    @Override
    public final void S(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.S(java.lang.String):void");
    }

    public final void S0(android.graphics.Canvas r45, defpackage.x77 r46, boolean r47, boolean r48, float r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.S0(android.graphics.Canvas, x77, boolean, boolean, float):void");
    }

    public final boolean S2() {
        if (this.X5 != null) {
            return this.c6;
        }
        return this.K;
    }

    public final void S3(CharSequence charSequence, int i, ue6 ue6Var, boolean z) {
        int min;
        int i2;
        CharSequence charSequence2 = this.i9;
        if (charSequence2 == null) {
            min = -1;
        } else {
            min = Math.min(ue6Var.g, charSequence2.length());
        }
        if (charSequence2 != null && (i2 = ue6Var.e) >= 0 && min > i2) {
            this.e9.j(charSequence, i, charSequence2.subSequence(ue6Var.e, min), Math.max(i2, Math.min(ue6Var.f, min)) - ue6Var.e, z);
            return;
        }
        pfb pfbVar = this.e9;
        pfbVar.getClass();
        pfbVar.j(charSequence, charSequence.length(), null, 0, z);
    }

    @Override
    public final void T(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.T(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final void T0(Canvas canvas) {
        z77 z77Var;
        float f;
        z77 z77Var2 = this.W5;
        if ((z77Var2 == null || !z77Var2.E4()) && (z77Var = this.W5) != null && !z77Var.B4()) {
            z77 z77Var3 = this.W5;
            if (z77Var3.D != 27 && !z77Var3.A4() && this.p1 != null) {
                if (this.q1 || this.r1) {
                    r77 r77Var = this.O;
                    if (r77Var != null) {
                        int i = r77Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    u77 u77Var = this.N;
                    if (u77Var != null && u77Var.d.size() > 1) {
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
        z77 z77Var = this.W5;
        if (z77Var != null && this.P1 == 3 && this.s3 != null && !this.z1 && this.N == null && z77Var.h5()) {
            ac2 ac2Var = this.Eb;
            if (ac2Var != null) {
                i = ac2Var.x0();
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

    public final boolean U(MotionEvent motionEvent) {
        byte b;
        r77 r77Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!F2() || this.W5.D == 16) && (((b = this.P1) != 5 && b != 1) || (r77Var = this.O) == null || (r77Var.l & 4) != 0)) {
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
                    z77 z77Var = this.W5;
                    if (z77Var.D == 16) {
                        boolean X4 = z77Var.X4();
                        int i4 = this.Y3;
                        if (x >= i4) {
                            if (rf6.a0) {
                                M = 0;
                            } else {
                                M = this.j7 - pm.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!X4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= pm.M(i + 30) + i5 && V1 >= this.Z3 - pm.M(14.0f)) {
                                if (V1 <= pm.M(50.0f) + this.Z3) {
                                    this.f4 = true;
                                    this.O2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.Y3;
                                        if (rf6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.j7 - pm.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!X4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = pm.M(i2) + i7;
                                        Drawable[] drawableArr2 = ave.A4;
                                        int w = vp1.w(2, M3, drawableArr2[X4 ? 1 : 0]);
                                        int j = vp1.j(2, this.Z3, drawableArr2[X4 ? 1 : 0]);
                                        drawableArr[0].setBounds(w - pm.M(20.0f), j - pm.M(20.0f), pm.M(20.0f) + w, pm.M(20.0f) + j);
                                        drawableArr[0].setHotspot(x, V1);
                                        drawableArr[0].setState(this.Q2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.Y3 - pm.M(20.0f)) {
                        if (x <= pm.M(20.0f) + this.Y3 && V1 >= this.Z3 - pm.M(4.0f)) {
                            if (V1 <= pm.M(30.0f) + this.Z3) {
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
                        this.Eb.X1(this, this.Y3, this.Z3);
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
        nc2 nc2Var = this.Vb;
        q99 q99Var = this.R;
        if (z) {
            if (!this.W5.c4()) {
                ul7 ul7Var = ave.y3;
                if (c4()) {
                    u0 = ave.u0(ave.ed, this.Dc);
                } else {
                    if (z3) {
                        i = ave.zb;
                    } else {
                        i = ave.ed;
                    }
                    u0 = ave.u0(i, this.Dc);
                }
                ul7Var.a(u0);
                if (c4()) {
                    f7 = (getPhotoBottom() + this.z0) - pm.M(9.0f);
                } else {
                    if (!this.I && !this.H) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - pm.M(f6)) + f3;
                    if (this.lc && !E2()) {
                        if (this.M) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (q99Var.i(nc2Var.N1) + pm.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.W5.r1) {
                    i2 = pm.M(11.0f);
                }
                bh0.r(ul7Var, f4 + i2, f7 - pm.M(12.0f));
                ul7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, ul7Var.getBounds().centerX(), ul7Var.getBounds().centerY());
                }
                ul7Var.draw(canvas);
                ul7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.W5.c4()) {
            if (!this.W5.r1) {
                i2 = pm.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (c4()) {
                M = (getPhotoBottom() + this.z0) - pm.M(21.5f);
            } else {
                if (!this.I && !this.H) {
                    f12 = 20.5f;
                }
                M = (f - pm.M(f12)) + f3;
                if (this.lc) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * q99Var.i(nc2Var.N1);
                }
            }
            RectF rectF = this.i4;
            rectF.set(f11, M, pm.M(14.0f) + f11, pm.M(14.0f) + M);
            int alpha = ave.Z1.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            ave.Z1.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, pm.M(1.0f), pm.M(1.0f), ave.Z1);
            ave.Z1.setAlpha(alpha);
            Drawable i22 = i2("drawableMsgError");
            bh0.r(i22, f11 + pm.M(6.0f), M + pm.M(2.0f));
            i22.setAlpha(i3);
            i22.draw(canvas);
            i22.setAlpha(255);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final c77 U1(boolean z) {
        boolean z2;
        if (z) {
            r77 r77Var = this.O;
            if (r77Var != null && (r77Var.l & 8) == 0 && this.N.i && !this.M) {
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
                this.T6 = (c77) i2("drawableMsgIn");
            } else {
                this.T6 = (c77) i2("drawableMsgInMedia");
            }
        }
        this.T6.f();
        return this.T6;
    }

    public final boolean U2() {
        jfc jfcVar;
        bnc bncVar;
        fac facVar;
        z77 z77Var = this.W5;
        if (!z77Var.m2) {
            if (z77.E0(z77Var.k) != 489000 || (facVar = this.W5.k) == null || facVar.fwd_from == null) {
                if (!this.W5.E4() && !this.W5.J3()) {
                    if (!this.m6 || this.B6) {
                        fac facVar2 = this.W5.k;
                        if (facVar2 == null || (jfcVar = facVar2.fwd_from) == null || (bncVar = jfcVar.from_id) == null || facVar2.via_bot_id == 0 || nth.n(bncVar) != nth.n(this.W5.k.peer_id)) {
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

    public final boolean V(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.V(android.view.MotionEvent):boolean");
    }

    public final void V0(Canvas canvas, float f) {
        int i;
        int i2;
        if (this.m9 == 3) {
            int M = pm.M(32.0f);
            if (this.v7 != null) {
                this.z9 -= pm.M(18.0f);
                M += pm.M(18.0f);
            }
            float f2 = this.y9;
            float f3 = this.z9 + M;
            RectF rectF = this.i4;
            rectF.set(f2, this.z9, pm.M(32.0f) + f2, f3);
            T3();
            float M2 = pm.M(16.0f);
            float M3 = pm.M(16.0f);
            int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i3 == 0 && this.p9) {
                i = 2;
            } else {
                i = 1;
            }
            canvas.drawRoundRect(rectF, M2, M3, g2(f, i));
            Drawable R0 = ave.R0("drawableCommentSticker");
            if (E2()) {
                Drawable drawable = this.Id;
                if (drawable == null) {
                    drawable = R0.getConstantState().newDrawable().mutate();
                    this.Id = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.Na, this.Dc), PorterDuff.Mode.SRC_IN));
                R0 = this.Id;
            }
            bh0.r(R0, this.y9 + pm.M(4.0f), this.z9 + pm.M(4.0f));
            if (i3 != 0) {
                R0.setAlpha((int) (f * 255.0f));
                R0.draw(canvas);
                R0.setAlpha(255);
            } else {
                R0.draw(canvas);
            }
            if (this.v7 != null) {
                TextPaint textPaint = ave.y2;
                if (E2()) {
                    i2 = ave.Na;
                } else {
                    i2 = ave.Id;
                }
                textPaint.setColor(ave.u0(i2, this.Dc));
                ave.y2.setAlpha((int) (f * 255.0f));
                nc2 nc2Var = this.Vb;
                if (nc2Var.V) {
                    if (nc2Var.W != null) {
                        canvas.save();
                        ave.y2.setAlpha((int) ((1.0d - nc2Var.N1) * 255.0d * f));
                        canvas.translate(this.y9 + ((pm.M(32.0f) - nc2Var.Y) / 2), this.z9 + pm.M(30.0f));
                        nc2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    ave.y2.setAlpha((int) (nc2Var.N1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.y9 + ((pm.M(32.0f) - this.D7) / 2), this.z9 + pm.M(30.0f));
                this.v7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final float V1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.c0) - this.j0) - this.l0;
    }

    public final boolean V2(z77 z77Var) {
        jfc jfcVar = z77Var.k.fwd_from;
        if (jfcVar != null && jfcVar.saved_from_peer != null) {
            ac2 ac2Var = this.Eb;
            if (ac2Var == null || ac2Var.K()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean W(MotionEvent motionEvent) {
        mj8 L1;
        ac2 ac2Var = this.Eb;
        if (ac2Var == null) {
            L1 = null;
        } else {
            L1 = ac2Var.L1();
        }
        mj8 mj8Var = L1;
        int i = 0;
        if (this.W5 != null) {
            vb2 vb2Var = this.X0;
            if (vb2Var.D() && mj8Var != null && !this.W5.G4() && !this.W5.S2() && ((!z77.Z4(this.W5.k) || this.N5) && !this.lc && !this.W5.V2() && ((!this.W5.i3() || z77.H3(this.W5.k)) && !this.W5.C5()))) {
                z77 z77Var = this.W5;
                rsa rsaVar = this.Ca;
                if (rsaVar != null) {
                    Integer num = (Integer) rsaVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return mj8Var.b(motionEvent, this, vb2Var, z77Var, i);
            }
        }
        return false;
    }

    public final void W0(android.graphics.Canvas r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.W0(android.graphics.Canvas, float):void");
    }

    public final String W1(z77 z77Var) {
        if (this.H5) {
            return rf6.N0("PsaMessage_" + z77Var.k.fwd_from.psa_type);
        }
        return rf6.M0(2131750483, null);
    }

    public final boolean W2(defpackage.z77 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.W2(z77):boolean");
    }

    public final void W3(float f, float f2, boolean z) {
        float f3;
        boolean z2;
        if (this.f != z) {
            this.f = z;
            K();
            if (z) {
                invalidate();
            }
        }
        vb2 vb2Var = this.X0;
        float f4 = f - vb2Var.P0;
        float measuredHeight = f2 - (getMeasuredHeight() - vb2Var.w());
        float f5 = vb2Var.R0;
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
        vb2Var.D1 = z2;
    }

    public final void X() {
        wm8 wm8Var;
        wm8 wm8Var2;
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.g4()) {
            mc2 mc2Var = this.A2;
            if (mc2Var != null && (wm8Var2 = mc2Var.n) != null) {
                wm8Var2.c();
            }
            mc2 mc2Var2 = this.A2;
            if (mc2Var2 != null && (wm8Var = mc2Var2.m) != null) {
                wm8Var.c();
            }
        }
    }

    public final void X0(Canvas canvas, float f, float f2, float f3) {
        this.Ke = false;
        if (p2() && G2() && this.C9 != null && f3 > 0.0f) {
            float M = pm.M(40.0f);
            float compactAvatarColumnWidth = f - getCompactAvatarColumnWidth();
            float height = ((this.C9.getHeight() / 2.0f) + f2) - pm.M(11.0f);
            this.Je.set(compactAvatarColumnWidth, height, compactAvatarColumnWidth + M, height + M);
            vb2 vb2Var = this.I7;
            float f4 = vb2Var.O0;
            float f5 = vb2Var.P0;
            float f6 = vb2Var.Q0;
            float f7 = vb2Var.R0;
            float alpha = vb2Var.getAlpha();
            boolean z = vb2Var.U0;
            vb2Var.t0(true, false);
            vb2Var.g0(compactAvatarColumnWidth, height, M, M);
            vb2Var.setAlpha(f3);
            vb2Var.g(canvas);
            vb2Var.g0(f4, f5, f6, f7);
            vb2Var.setAlpha(alpha);
            vb2Var.t0(z, false);
            this.Ke = true;
            float f8 = (M / 2.0f) + compactAvatarColumnWidth;
            if (this.Zc) {
                this.Zc = false;
                float f9 = this.bd;
                gc2 gc2Var = this.Q6;
                if (gc2Var != null) {
                    gc2Var.f.set(f8, f9, this.ad, height - pm.M(4.0f));
                    gc2 gc2Var2 = this.Q6;
                    RectF rectF = gc2Var2.f;
                    Matrix matrix = gc2Var2.j;
                    canvas.getMatrix(matrix);
                    matrix.mapRect(rectF);
                    this.Q6.g = this.Xc.getColor();
                    if (this.P6 != 511) {
                        return;
                    }
                }
                Path path = this.Yc;
                float f10 = this.ad;
                float M2 = pm.M(7.0f);
                path.rewind();
                path.moveTo(f8, height - pm.M(4.0f));
                path.lineTo(f8, f9 + M2);
                path.quadTo(f8, f9, M2 + f8, f9);
                path.lineTo(f10, f9);
                canvas.drawPath(this.Yc, this.Xc);
            }
        }
    }

    public final float X1(boolean z) {
        float f;
        l69 l69Var;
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
        if (!z && (l69Var = this.u3) != null) {
            return (1.0f - l69Var.k.f(false, 1.0f)) * f;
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
        fp9 fp9Var;
        nc2 nc2Var;
        w77 w77Var;
        z77 z77Var;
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
        if ((!this.O5.isEmpty() || (this.s != null && (z77Var = this.W5) != null && z77Var.D == 27)) && this.Ob != f2) {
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
        z77 z77Var2 = this.W5;
        if (z77Var2 != null && z77Var2.C2 != null) {
            int i11 = i - this.x0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.W5.C2.size();
                nc2Var = this.Vb;
                if (i12 >= size || ((w77) this.W5.C2.get(i12)).t(this.W5.C2, nc2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.W5.C2.size()) {
                float t = ((w77) this.W5.C2.get(i13)).t(this.W5.C2, nc2Var);
                float n = w77Var.f + t + w77Var.n(nc2Var) + w77Var.h;
                float f3 = i11;
                if (A2(t, n, f3, i11 + i2)) {
                    if (i15 == -1) {
                        i15 = i13;
                    }
                    i14++;
                    i16 = i13;
                } else if (t > f3) {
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
                        kn knVar = (kn) this.mb.a.get(i17);
                        if (knVar != null && knVar.n) {
                            float y = (0.0f - getY()) - knVar.r;
                            float y2 = (this.h - getY()) - knVar.r;
                            Rect rect = knVar.e;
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
        z77 z77Var3 = this.W5;
        if (z77Var3 != null && (fp9Var = z77Var3.z2) != null) {
            ArrayList arrayList = fp9Var.g;
            int i18 = i - this.x0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                bo9 bo9Var = (bo9) arrayList.get(i21);
                if (bo9Var.W || bo9Var.X) {
                    float f4 = bo9Var.S;
                    float f5 = i18 + i2;
                    if (A2(f4, bo9Var.J() + f4, i18, f5)) {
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
                fc2 fc2Var = (fc2) arrayList2.get(i24);
                int i25 = fc2Var.b + this.Gb;
                if (A2(i25, i25 + fc2Var.c, this.od, i10 + this.qd)) {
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
            if (Math.abs(this.B9 - Math.max(Math.min(pm.M(4.0f) + (-this.pd), this.z9 - pm.M(42.0f)), pm.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        q99 q99Var = this.R;
        int i26 = q99Var.c;
        boolean A2 = A2(i26, i26 + q99Var.m, this.od, i9 + this.qd);
        if (this.b5 != A2) {
            this.b5 = A2;
            invalidate();
        }
    }

    public final void Y(boolean z) {
        z77 z77Var;
        boolean z2;
        z77 z77Var2;
        byte[] bArr;
        mc2 mc2Var = this.A2;
        if (mc2Var != null && mc2Var.k != null && (z77Var = this.W5) != null && z77Var.g4()) {
            mfc r1 = z77.r1(this.W5);
            boolean z3 = false;
            if (r1 instanceof hgc) {
                z2 = ((hgc) r1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            jn8 jn8Var = this.A2.k;
            if (z2) {
                hba B = hba.B(this.g6);
                if (this.W5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + z77Var2.I1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            zn0 zn0Var = jn8Var.f;
            if (zn0Var.f != z3) {
                zn0Var.a(z3, z);
            }
        }
    }

    public final void Y0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.Y0(android.graphics.Canvas):void");
    }

    public final boolean Y2() {
        if (this.X5 != null) {
            return this.Z5;
        }
        return this.H;
    }

    public final void Y3(int r22, defpackage.z77 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.Y3(int, z77):void");
    }

    public final boolean Z(MotionEvent motionEvent) {
        ac2 ac2Var;
        if (!this.t9) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 1 && action != 3) {
            if (action == 2 && (ac2Var = this.Eb) != null) {
                ac2Var.d1(this, motionEvent.getX(), V1(motionEvent));
                return true;
            }
        } else {
            this.t9 = false;
            ac2 ac2Var2 = this.Eb;
            if (ac2Var2 != null) {
                motionEvent.getX();
                V1(motionEvent);
                ac2Var2.Y0(this);
            }
        }
        return true;
    }

    public final void Z0(Canvas canvas) {
        float f;
        float f2;
        hc2 hc2Var;
        Canvas canvas2;
        int i = 0;
        this.Zc = false;
        if (this.fd || this.gd) {
            r77 r77Var = this.O;
            if (r77Var == null || (r77Var.c == 0 && r77Var.a == 0)) {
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
                float compactHeaderTextShrink = (getCompactHeaderTextShrink() * 0.6f) + pm.M(f);
                if (p2() && this.H && !G2()) {
                    f2 = pm.M(2.0f);
                } else {
                    float O = pm.O(-0.5f);
                    if (p2()) {
                        i = pm.M(1.0f);
                    }
                    f2 = i + O;
                }
                float M = (compactHeaderTextShrink - f2) - pm.M(2.33f);
                if (this.id) {
                    if (this.L) {
                        f3 = 9.0f;
                    }
                    M = pm.M(f3) + this.jd;
                }
                float f4 = M;
                if (this.fd) {
                    hc2Var = this;
                    canvas2 = canvas;
                    hc2Var.b1(canvas2, this.cd, compactLeft, f4, compactHeaderColor);
                    f4 += pm.M(24.0f);
                } else {
                    hc2Var = this;
                    canvas2 = canvas;
                }
                if (hc2Var.gd) {
                    hc2Var.b1(canvas2, hc2Var.dd, compactLeft, f4, compactHeaderColor);
                }
            }
        }
    }

    public final String Z1(long j) {
        iqb O0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.g6;
        if (i > 0) {
            s8d b2 = gg7.w1(i2).b2(Long.valueOf(j));
            if (b2 != null) {
                return iif.r(b2);
            }
            return null;
        } else if (i < 0 && (O0 = gg7.w1(i2).O0(Long.valueOf(-j))) != null) {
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
            TextPaint textPaint = ave.i2;
            int i6 = ave.Qc;
            textPaint.setColor(ave.u0(i6, this.Dc));
            ave.r2.setColor(ave.u0(i6, this.Dc));
            ave.j2.setColor(ave.u0(i6, this.Dc));
            ave.k2.setColor(ave.u0(i6, this.Dc));
            ave.l2.setColor(ave.u0(i6, this.Dc));
            TextPaint textPaint2 = ave.r2;
            TextPaint textPaint3 = ave.T2;
            TextPaint textPaint4 = ave.U2;
            TextPaint textPaint5 = ave.i2;
            TextPaint textPaint6 = ave.j2;
            TextPaint textPaint7 = ave.k2;
            TextPaint textPaint8 = ave.l2;
            int u0 = ave.u0(ave.Sc, this.Dc);
            textPaint8.linkColor = u0;
            textPaint7.linkColor = u0;
            textPaint6.linkColor = u0;
            textPaint5.linkColor = u0;
            textPaint4.linkColor = u0;
            textPaint3.linkColor = u0;
            textPaint2.linkColor = u0;
        } else {
            TextPaint textPaint9 = ave.i2;
            int i7 = ave.Pc;
            textPaint9.setColor(ave.u0(i7, this.Dc));
            ave.r2.setColor(ave.u0(i7, this.Dc));
            ave.j2.setColor(ave.u0(i7, this.Dc));
            ave.k2.setColor(ave.u0(i7, this.Dc));
            ave.l2.setColor(ave.u0(i7, this.Dc));
            TextPaint textPaint10 = ave.r2;
            TextPaint textPaint11 = ave.T2;
            TextPaint textPaint12 = ave.U2;
            TextPaint textPaint13 = ave.i2;
            TextPaint textPaint14 = ave.j2;
            TextPaint textPaint15 = ave.k2;
            TextPaint textPaint16 = ave.l2;
            int u02 = ave.u0(ave.Rc, this.Dc);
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
            wb2 wb2Var = this.J4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.W5.c4()) {
                        int u03 = ave.u0(ave.hc, this.Dc);
                        int u04 = ave.u0(ave.ic, this.Dc);
                        int i8 = ave.kc;
                        wb2Var.f(u03, u04, ave.u0(i8, this.Dc), ave.u0(i8, this.Dc), ave.u0(ave.jc, this.Dc));
                    } else if (this.U1 && this.w8 != null) {
                        int b2 = ave.b(ave.u0(ave.fe, this.Dc), this.w8.h());
                        int b3 = ave.b(ave.u0(ave.ge, this.Dc), this.w8.h());
                        int i9 = ave.ie;
                        wb2Var.f(b2, b3, ave.b(ave.u0(i9, this.Dc), this.w8.h()), ave.b(ave.u0(i9, this.Dc), this.w8.h()), ave.b(ave.u0(ave.he, this.Dc), this.w8.h()));
                    } else {
                        int u05 = ave.u0(ave.fe, this.Dc);
                        int u06 = ave.u0(ave.ge, this.Dc);
                        int i10 = ave.ie;
                        wb2Var.f(u05, u06, ave.u0(i10, this.Dc), ave.u0(i10, this.Dc), ave.u0(ave.he, this.Dc));
                    }
                }
            } else {
                boolean c4 = this.W5.c4();
                y2a y2aVar = this.K4;
                if (c4) {
                    y2aVar.e(ave.u0(ave.lc, this.Dc), ave.u0(ave.nc, this.Dc), ave.u0(ave.mc, this.Dc));
                    int u07 = ave.u0(ave.hc, this.Dc);
                    int u08 = ave.u0(ave.ic, this.Dc);
                    int i11 = ave.kc;
                    wb2Var.f(u07, u08, ave.u0(i11, this.Dc), ave.u0(i11, this.Dc), ave.u0(ave.jc, this.Dc));
                } else if (this.U1 && this.w8 != null) {
                    y2aVar.e(ave.b(ave.u0(ave.je, this.Dc), this.w8.h()), ave.b(ave.u0(ave.le, this.Dc), this.w8.h()), ave.b(ave.u0(ave.ke, this.Dc), this.w8.h()));
                    int b4 = ave.b(ave.u0(ave.fe, this.Dc), this.w8.h());
                    int b5 = ave.b(ave.u0(ave.ge, this.Dc), this.w8.h());
                    int i12 = ave.ie;
                    wb2Var.f(b4, b5, ave.b(ave.u0(i12, this.Dc), this.w8.h()), ave.b(ave.u0(i12, this.Dc), this.w8.h()), ave.b(ave.u0(ave.he, this.Dc), this.w8.h()));
                } else if (E2()) {
                    int u09 = ave.u0(ave.je, this.Dc);
                    y2aVar.e(u09, ave.u0(ave.le, this.Dc), ave.q1(2.2f, u09));
                    int u010 = ave.u0(ave.fe, this.Dc);
                    int u011 = ave.u0(ave.ge, this.Dc);
                    int i13 = ave.ie;
                    wb2Var.f(u010, u011, ave.u0(i13, this.Dc), ave.u0(i13, this.Dc), ave.u0(ave.he, this.Dc));
                } else {
                    y2aVar.e(ave.u0(ave.je, this.Dc), ave.u0(ave.le, this.Dc), ave.u0(ave.ke, this.Dc));
                    int u012 = ave.u0(ave.fe, this.Dc);
                    int u013 = ave.u0(ave.ge, this.Dc);
                    int i14 = ave.ie;
                    wb2Var.f(u012, u013, ave.u0(i14, this.Dc), ave.u0(i14, this.Dc), ave.u0(ave.he, this.Dc));
                }
            }
        }
        z77 z77Var = this.W5;
        if (z77Var.D == 5) {
            TextPaint textPaint17 = ave.N2;
            if (E2()) {
                if (this.W5.c4()) {
                    i4 = ave.dc;
                } else {
                    i4 = ave.Yd;
                }
            } else {
                i4 = ave.Tc;
            }
            int u014 = ave.u0(i4, this.Dc);
            boolean M2 = M2();
            z77 z77Var2 = this.W5;
            if (M2) {
                if (z77Var2.c4()) {
                    i5 = ave.Yb;
                } else {
                    i5 = ave.Zd;
                }
            } else if (z77Var2.c4()) {
                i5 = ave.dc;
            } else {
                i5 = ave.Yd;
            }
            textPaint17.setColor(en2.f(getVideoTranscriptionProgress(), u014, ave.u0(i5, this.Dc)));
        } else if (this.I6) {
            if (z77Var.f6()) {
                TextPaint textPaint18 = ave.N2;
                if (F2()) {
                    i3 = ave.za;
                } else {
                    i3 = ave.Tc;
                }
                textPaint18.setColor(ave.u0(i3, this.Dc));
                return;
            }
            ave.N2.setColor(ave.u0(ave.Vd, this.Dc));
        } else if (z77Var.c4()) {
            TextPaint textPaint19 = ave.N2;
            if (M2()) {
                i2 = ave.Yb;
            } else {
                i2 = ave.dc;
            }
            textPaint19.setColor(ave.u0(i2, this.Dc));
        } else {
            TextPaint textPaint20 = ave.N2;
            if (M2()) {
                i = ave.Zd;
            } else {
                i = ave.Yd;
            }
            textPaint20.setColor(ave.u0(i, this.Dc));
        }
    }

    @Override
    public final boolean a() {
        u77 u77Var = this.N;
        if ((u77Var == null || !u77Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean a0(MotionEvent motionEvent) {
        bc2 bc2Var;
        bc2 bc2Var2;
        bc2 bc2Var3;
        bc2 bc2Var4;
        ac2 ac2Var;
        int i;
        hc2 hc2Var;
        fac facVar;
        ihc ihcVar;
        if (!this.fd && !this.gd) {
            if (this.Y7 != null && (ac2Var = this.Eb) != null && ac2Var.b0()) {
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
                            rq9 rq9Var = this.wb;
                            if (rq9Var != null) {
                                rq9Var.setHotspot(x, V1);
                                this.n8 = false;
                                this.o8 = true;
                                postDelayed(new pb2(this, (byte) 4), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            a61 a61Var = this.rb;
                            if (a61Var != null) {
                                a61Var.c(true);
                                this.ub = x;
                                this.vb = V1;
                            }
                            s();
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1) {
                        if (this.m8) {
                            n();
                            this.m8 = false;
                            rq9 rq9Var2 = this.wb;
                            if (rq9Var2 != null) {
                                if (!this.n8) {
                                    rq9Var2.setState(new int[]{16842919, 16842910});
                                    post(new pb2(this, (byte) 5));
                                } else {
                                    rq9Var2.setState(new int[0]);
                                }
                                this.n8 = false;
                                this.o8 = false;
                                invalidate();
                            }
                            a61 a61Var2 = this.rb;
                            if (a61Var2 != null) {
                                a61Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.jb;
                            ac2 ac2Var2 = this.Eb;
                            if (z) {
                                if (ac2Var2 != null) {
                                    iqb iqbVar = this.gb;
                                    if (iqbVar != null) {
                                        ac2Var2.c0(this, iqbVar, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                                        hc2Var = this;
                                    } else {
                                        hc2Var = this;
                                        s8d s8dVar = hc2Var.eb;
                                        if (s8dVar != null) {
                                            ac2Var2.Q1(hc2Var, s8dVar, hc2Var.k1, hc2Var.l1);
                                        } else if (hc2Var.hb != null) {
                                            ac2Var2.U0(hc2Var);
                                        }
                                    }
                                }
                            } else {
                                hc2Var = this;
                                if (ac2Var2 != null && (hc2Var.W5.N2() || hc2Var.W5.s4() || hc2Var.U7 || ((facVar = hc2Var.W5.k) != null && (ihcVar = facVar.reply_to) != null && ihcVar.reply_from != null))) {
                                    hc2Var.Eb.G(hc2Var, hc2Var.W5.S1(), x, V1, false);
                                }
                            }
                        }
                    } else {
                        hc2Var = this;
                        if (motionEvent.getAction() == 3) {
                            hc2Var.m8 = false;
                            hc2Var.n8 = false;
                            rq9 rq9Var3 = hc2Var.wb;
                            if (rq9Var3 != null) {
                                rq9Var3.setState(new int[0]);
                            }
                            hc2Var.invalidate();
                            a61 a61Var3 = hc2Var.rb;
                            if (a61Var3 != null) {
                                a61Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= hc2Var.c8 && x <= i) {
                                float f2 = hc2Var.d8;
                                if (V1 >= f2 && V1 <= f2 + hc2Var.e8) {
                                    if (hc2Var.wb != null && hc2Var.o8) {
                                        if (Math.sqrt(Math.pow((hc2Var.getY() + V1) - hc2Var.r8, 2.0d) + Math.pow(x - hc2Var.q8, 2.0d)) > 0.75d) {
                                            hc2Var.o8 = false;
                                        }
                                    }
                                }
                            }
                            hc2Var.m8 = false;
                            hc2Var.n8 = false;
                            hc2Var.o8 = false;
                            rq9 rq9Var4 = hc2Var.wb;
                            if (rq9Var4 != null) {
                                rq9Var4.setState(new int[0]);
                            }
                            hc2Var.invalidate();
                            a61 a61Var4 = hc2Var.rb;
                            if (a61Var4 != null) {
                                a61Var4.c(false);
                            }
                        }
                    }
                    return hc2Var.m8;
                }
                hc2Var = this;
                return hc2Var.m8;
            }
        } else {
            float x2 = motionEvent.getX();
            float V12 = V1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.Eb != null) {
                    if (this.fd && (bc2Var4 = this.cd) != null && R2(bc2Var4, x2, V12)) {
                        bc2Var2 = this.cd;
                    } else if (this.gd && (bc2Var3 = this.dd) != null && R2(bc2Var3, x2, V12)) {
                        bc2Var2 = this.dd;
                    } else {
                        bc2Var2 = null;
                    }
                    if (bc2Var2 != null && (bc2Var2.a || this.Eb.b0())) {
                        this.kd = bc2Var2;
                        bc2Var2.e.c(true);
                        rq9 rq9Var5 = bc2Var2.s;
                        if (rq9Var5 != null) {
                            rq9Var5.setHotspot(x2, V12);
                            bc2Var2.s.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        s();
                        return true;
                    }
                }
            } else if (action == 1) {
                bc2 bc2Var5 = this.kd;
                if (bc2Var5 != null) {
                    n();
                    v3();
                    playSoundEffect(0);
                    if (bc2Var5.a) {
                        iqb iqbVar2 = this.gb;
                        if (iqbVar2 != null) {
                            this.Eb.c0(this, iqbVar2, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                            return true;
                        }
                        s8d s8dVar2 = this.eb;
                        ac2 ac2Var3 = this.Eb;
                        if (s8dVar2 != null) {
                            ac2Var3.Q1(this, s8dVar2, this.k1, this.l1);
                            return true;
                        }
                        ac2Var3.U0(this);
                        return true;
                    }
                    this.Eb.G(this, this.W5.S1(), x2, V12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    v3();
                } else if (action == 2 && (bc2Var = this.kd) != null && !R2(bc2Var, x2, V12)) {
                    n();
                    v3();
                }
                if (this.kd != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final float a2(boolean z) {
        int compactAvatarColumnDp;
        t43 t43Var;
        float f = this.ye;
        z77 z77Var = this.W5;
        if (z77Var != null && !z77Var.c4()) {
            if (z) {
                if (!this.q1) {
                    if (this.r1) {
                        t43Var = t43.i;
                    }
                } else {
                    t43Var = t43.g;
                }
                this.u1 = (int) Math.ceil(t43Var.getInterpolation(this.s1) * pm.M(35.0f));
                if (this.W5.D == 36) {
                    if (pm.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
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
                return (pm.M(71 - compactAvatarColumnDp) * this.h7) + f;
            }
        }
        return f;
    }

    public final boolean a3() {
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.g5()) {
            return false;
        }
        return true;
    }

    public final boolean a4() {
        u77 u77Var;
        z77 z77Var = this.W5;
        if (z77Var != null && !z77Var.t1 && !z77Var.E4()) {
            r77 r77Var = this.O;
            if ((r77Var == null || ((u77Var = this.N) != null && u77Var.i && (r77Var.l & 8) == 0)) && !this.Vb.x0) {
                if (!this.x || !z77.f5(this.W5.k)) {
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
        z77 z77Var = this.W5;
        if (z77Var == null || z77Var.z2 == null || z77Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.l0 + this.x0;
        motionEvent.offsetLocation(-this.r0, -topicSeparatorTopPadding);
        fp9 fp9Var = this.W5.z2;
        ac2 ac2Var = this.Eb;
        fp9Var.E = this;
        fp9Var.F = ac2Var;
        boolean L = fp9Var.L(motionEvent);
        motionEvent.offsetLocation(this.r0, topicSeparatorTopPadding);
        return L;
    }

    public final void b1(Canvas canvas, bc2 bc2Var, float f, float f2, int i) {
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
        gc2 gc2Var;
        boolean z2;
        StaticLayout staticLayout4;
        float f7 = f2;
        int M2 = pm.M(16.0f);
        boolean z3 = bc2Var.a;
        ImageReceiver imageReceiver = bc2Var.b;
        RectF rectF2 = bc2Var.d;
        if (!z3 && !this.id && p2() && G2() && this.C9 != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f7 -= pm.M(1.0f);
            f4 = 4.0f;
            f3 = 1.0f;
            float f8 = M2;
            rectF2.set(f - pm.M(4.0f), f7, (((f - pm.M(4.0f)) + bc2Var.q) - f8) - pm.M(6.0f), f8 + f7);
        } else {
            f3 = 1.0f;
            f4 = 4.0f;
            rectF2.set(f, f7, bc2Var.q + f, M2 + f7);
        }
        if (bc2Var.i != null && (staticLayout4 = bc2Var.h) != null) {
            rectF2.bottom += staticLayout4.getLineBaseline(1) - staticLayout4.getLineBaseline(0);
        }
        canvas.save();
        float a = bc2Var.e.a(0.02f);
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        if (!z3) {
            i2 = i;
        } else {
            i2 = bc2Var.p;
            if (i2 == 0) {
                i2 = ave.u0(ave.h8, this.Dc);
            }
        }
        if (this.Q6 != null) {
            q1 = ave.q1(0.15f, i);
        } else if (z3) {
            if (L2()) {
                f5 = 0.16f;
            } else {
                f5 = 0.11f;
            }
            q1 = ave.q1(f5, i2);
        } else {
            q1 = ave.q1(0.83f, ave.u0(ave.sd, this.Dc));
        }
        rq9 rq9Var = bc2Var.s;
        if (rq9Var == null) {
            bc2Var.t = q1;
            rq9 W = ave.W(q1, 12, 12);
            bc2Var.s = W;
            W.setCallback(this);
        } else if (bc2Var.t != q1) {
            bc2Var.t = q1;
            ave.G1(rq9Var, q1, true);
        }
        bc2Var.s.setBounds((int) (rectF2.left - pm.M(8.0f)), (int) (rectF2.top - pm.M(f4)), (int) (rectF2.right + pm.M(8.0f)), (int) (rectF2.bottom + pm.M(f4)));
        if (z3 || p3(2)) {
            bc2Var.s.draw(canvas);
        }
        if (!z3 && p3(2)) {
            ac2 ac2Var = this.Eb;
            if (ac2Var != null && ac2Var.j1(this, 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1(canvas, bc2Var, i, z2);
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
        if (!z3 && (gc2Var = this.Q6) != null) {
            gc2Var.a.set(rectF2);
            gc2 gc2Var2 = this.Q6;
            rectF = rectF2;
            RectF rectF3 = gc2Var2.a;
            Matrix matrix = gc2Var2.j;
            canvas.getMatrix(matrix);
            matrix.mapRect(rectF3);
            if (!z4) {
                this.Q6.d.set(i4, i5, i6, intrinsicHeight2);
                gc2 gc2Var3 = this.Q6;
                RectF rectF4 = gc2Var3.d;
                Matrix matrix2 = gc2Var3.j;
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
            int M3 = pm.M(15.0f);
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
            this.Xc.setStrokeWidth(pm.M(2.0f));
            boolean L2 = L2();
            Paint paint2 = this.Xc;
            int u0 = ave.u0(ave.z6, this.Dc);
            if (L2) {
                f6 = 0.45f;
            } else {
                f6 = 0.35f;
            }
            paint2.setColor(ave.q1(f6, u0));
            this.Zc = true;
            this.ad = f - pm.M(f4);
            this.bd = f13;
        }
        if (z4) {
            M = f;
        } else {
            M = f + f9 + pm.M(1.0f);
        }
        StaticLayout staticLayout5 = bc2Var.f;
        if (staticLayout5 != null) {
            staticLayout5.getPaint().setColor(i2);
            a1(canvas, bc2Var.f, M, f7);
            M += pm.M(f4) + T1(bc2Var.f);
        }
        if (bc2Var.o) {
            imageReceiver.g0(M, f7, f9, f9);
            imageReceiver.setAlpha(1.0f);
            if (z3 || p3(4)) {
                imageReceiver.g(canvas);
            }
            M += pm.M(f4) + M2;
        }
        if (bc2Var.g != null) {
            centerX = (T1(staticLayout) / 2.0f) + M;
        } else {
            centerX = rectF.centerX();
        }
        bc2Var.r = centerX;
        StaticLayout staticLayout6 = bc2Var.g;
        if (staticLayout6 != null) {
            if (z3) {
                staticLayout6.getPaint().setColor(i2);
            } else if (bc2Var.p != 0) {
                staticLayout6.getPaint().setColor(bc2Var.p);
            }
            if (!z3 && this.Q6 != null) {
                float height = ((M2 - bc2Var.g.getHeight()) / 2.0f) + f7;
                this.Q6.b.set(M, height, bc2Var.g.getLineWidth(0) + M, bc2Var.g.getHeight() + height);
                gc2 gc2Var4 = this.Q6;
                RectF rectF5 = gc2Var4.b;
                Matrix matrix3 = gc2Var4.j;
                canvas.getMatrix(matrix3);
                matrix3.mapRect(rectF5);
                this.Q6.h = bc2Var.g;
            }
            if (z3 || p3(4)) {
                a1(canvas, bc2Var.g, M, f7);
            }
            if (z3 || bc2Var.p != 0) {
                bc2Var.g.getPaint().setColor(i);
            }
            M += pm.M(f4) + T1(bc2Var.g);
        }
        if (bc2Var.h != null) {
            if (!z3 && this.Q6 != null) {
                float height2 = ((M2 - staticLayout2.getHeight()) / 2.0f) + f7;
                this.Q6.c.set(M, height2, bc2Var.h.getLineWidth(0) + M, bc2Var.h.getHeight() + height2);
                gc2 gc2Var5 = this.Q6;
                RectF rectF6 = gc2Var5.c;
                Matrix matrix4 = gc2Var5.j;
                canvas.getMatrix(matrix4);
                matrix4.mapRect(rectF6);
            }
            canvas.save();
            if (bc2Var.j) {
                lineLeft = bc2Var.l;
            } else {
                lineLeft = bc2Var.h.getLineLeft(0);
            }
            canvas.translate(M - lineLeft, (((((M2 - fontMetricsInt.descent) + i3) / 2.0f) - bc2Var.h.getPaint().getFontMetricsInt().ascent) - staticLayout3.getLineBaseline(0)) + f7);
            if (z3) {
                int color = bc2Var.h.getPaint().getColor();
                bc2Var.h.getPaint().setColor(i2);
                bc2Var.h.draw(canvas);
                bc2Var.h.getPaint().setColor(color);
            } else if (p3(8)) {
                bc2Var.h.getPaint().setColor(i);
                boolean z5 = bc2Var.j;
                AtomicReference atomicReference = this.md;
                ArrayList arrayList = this.Gc;
                if (z5 && bc2Var.h != null && bc2Var.m != null && !arrayList.isEmpty() && ((layout = (Layout) atomicReference.get()) == null || !layout.getText().toString().equals(bc2Var.h.getText().toString()) || layout.getWidth() != bc2Var.h.getWidth() || layout.getHeight() != bc2Var.h.getHeight())) {
                    CharSequence text = bc2Var.h.getText();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        int i9 = 0;
                        rte[] rteVarArr = (rte[]) spanned.getSpans(0, spanned.length(), rte.class);
                        int length = rteVarArr.length;
                        int i10 = 0;
                        while (i10 < length) {
                            rte rteVar = rteVarArr[i10];
                            if (rteVar.b()) {
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i9), spanned.getSpanStart(rteVar), spanned.getSpanEnd(rteVar), spanned.getSpanFlags(rteVar));
                                spannableStringBuilder.removeSpan(rteVar);
                            }
                            i10++;
                            i9 = 0;
                        }
                    }
                    atomicReference.set(v(spannableStringBuilder, bc2Var.h.getPaint(), bc2Var.h.getWidth(), bc2Var.m, bc2Var.n));
                }
                ssa.g(this, this.q0, i, -pm.M(2.0f), atomicReference, 0, bc2Var.h, arrayList, canvas, false);
                pn.drawAnimatedEmojis(canvas, bc2Var.h, this.nb, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, R1(2, i));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final ImageReceiver b2(int i) {
        toc tocVar;
        wm8 wm8Var;
        wm8 wm8Var2;
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.D == 17) {
            if (i == -2) {
                mc2 mc2Var = this.A2;
                if (mc2Var != null && (wm8Var2 = mc2Var.m) != null) {
                    return wm8Var2.b;
                }
                return null;
            } else if (i == -3) {
                mc2 mc2Var2 = this.A2;
                if (mc2Var2 != null && (wm8Var = mc2Var2.n) != null) {
                    return wm8Var.b;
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
                        fc2 fc2Var = (fc2) obj;
                        um8 um8Var = fc2Var.x;
                        if (um8Var != null && (tocVar = fc2Var.s) != null && tocVar.unshuffled_index == i) {
                            return um8Var.c;
                        }
                    }
                }
            }
        }
        yg5 yg5Var = this.d6;
        if (yg5Var != null) {
            ArrayList arrayList2 = yg5Var.c;
            wg5 wg5Var = yg5Var.b;
            if (wg5Var != null && i >= 0 && i < wg5Var.a.size()) {
                gfc gfcVar = (gfc) yg5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((xg5) arrayList2.get(i3)).J == gfcVar) {
                        return ((xg5) arrayList2.get(i3)).f;
                    }
                }
                return null;
            }
            return null;
        }
        return this.X0;
    }

    public final boolean b3() {
        z77 z77Var;
        if (this.g7 && (z77Var = this.W5) != null && !z77Var.c4() && this.O == null && !E2()) {
            return true;
        }
        return false;
    }

    public final boolean b4() {
        if (!F2()) {
            if ((this.N == null || (this.O.l & 4) != 0) && !this.U1) {
                z77 z77Var = this.W5;
                if (z77Var != null) {
                    if (!z77Var.k2 && !z77Var.E4()) {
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
    public final void c(RectF rectF) {
        RectF rectF2 = this.Be;
        if (rectF2 != null) {
            rectF.set(rectF2);
        } else {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public final boolean c0(int i, MotionEvent motionEvent) {
        int i2;
        ssa ssaVar;
        int i3;
        int i4;
        x77 x77Var;
        x77 x77Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        u77 u77Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.W5.L2() && (u77Var = this.N) != null && !u77Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof hc2) {
                        hc2 hc2Var = (hc2) childAt;
                        u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
                        r77 currentPosition = hc2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.N.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && hc2Var != this) {
                                motionEvent.offsetLocation(getLeft() - hc2Var.getLeft(), getTop() - hc2Var.getTop());
                                boolean c0 = hc2Var.c0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - hc2Var.getLeft()), -(getTop() - hc2Var.getTop()));
                                return c0;
                            }
                        }
                    }
                }
            }
            if (!this.V5) {
                int x = (int) motionEvent.getX();
                int V1 = (int) V1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                nc2 nc2Var = this.Vb;
                if (actionMasked == 0) {
                    int i11 = this.r0;
                    if (x >= i11 && V1 >= (i7 = this.x0)) {
                        z77 z77Var = this.W5;
                        if (x <= i11 + z77Var.w2 && V1 <= z77Var.m6(nc2Var) + i7) {
                            ArrayList arrayList = this.W5.C2;
                            for (int i12 = 0; i12 < arrayList.size() && ((w77) arrayList.get(i12)).t(this.W5.C2, nc2Var) <= V1; i12++) {
                                w77 w77Var = (w77) arrayList.get(i12);
                                if (w77Var.p()) {
                                    i8 = (int) this.W5.y2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = w77Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    ssa ssaVar2 = (ssa) obj;
                                    boolean z2 = z;
                                    if (ssaVar2.getBounds().contains((x - this.r0) + i8, (int) ((V1 - this.x0) - w77Var.t(this.W5.C2, nc2Var)))) {
                                        this.U5 = ssaVar2;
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
                            if (f3 >= f4 && f <= f2 + x77Var.c && f3 <= f4 + x77Var.c(nc2Var)) {
                                ArrayList arrayList3 = this.s3.f;
                                for (int i14 = 0; i14 < arrayList3.size() && ((w77) arrayList3.get(i14)).t(this.s3.f, nc2Var) <= f3; i14++) {
                                    w77 w77Var2 = (w77) arrayList3.get(i14);
                                    if (w77Var2.p()) {
                                        i6 = (int) this.s3.e;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = w77Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        ssa ssaVar3 = (ssa) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (ssaVar3.getBounds().contains((int) ((f - this.y3) + i6), (int) ((f3 - this.z3) - w77Var2.t(this.s3.f, nc2Var)))) {
                                            this.U5 = ssaVar3;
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
                            if (f8 > f9 && f6 <= f7 + x77Var2.c && f8 <= f9 + x77Var2.c(nc2Var)) {
                                ArrayList arrayList6 = this.w3.f;
                                for (int i16 = 0; i16 < arrayList6.size() && ((w77) arrayList6.get(i16)).t(this.w3.f, nc2Var) <= f8; i16++) {
                                    w77 w77Var3 = (w77) arrayList6.get(i16);
                                    if (w77Var3.p()) {
                                        i5 = (int) this.w3.e;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = w77Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        ssa ssaVar4 = (ssa) obj3;
                                        if (ssaVar4.getBounds().contains((int) ((f6 - this.A5) + i5), (int) ((f8 - this.B5) - w77Var3.t(this.w3.f, nc2Var)))) {
                                            this.U5 = ssaVar4;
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
                    x77 x77Var3 = this.w3;
                    if (x77Var3 != null) {
                        ArrayList arrayList8 = x77Var3.f;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            w77 w77Var4 = (w77) obj4;
                            ArrayList arrayList9 = w77Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((ssa) obj5).getBounds();
                                this.Ic.addRect(bounds.left, w77Var4.t(this.w3.f, nc2Var) + bounds.top, bounds.right, w77Var4.t(this.w3.f, nc2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    x77 x77Var4 = this.s3;
                    if (x77Var4 != null) {
                        ArrayList arrayList10 = x77Var4.f;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            w77 w77Var5 = (w77) obj6;
                            ArrayList arrayList11 = w77Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((ssa) obj7).getBounds();
                                this.Ic.addRect(bounds2.left, w77Var5.t(this.s3.f, nc2Var) + bounds2.top, bounds2.right, w77Var5.t(this.s3.f, nc2Var) + bounds2.bottom, Path.Direction.CW);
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
                                w77 w77Var6 = (w77) obj8;
                                ArrayList arrayList13 = w77Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((ssa) obj9).getBounds();
                                    this.Ic.addRect(bounds3.left, w77Var6.t(this.W5.C2, nc2Var) + bounds3.top, bounds3.right, w77Var6.t(this.W5.C2, nc2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.Ic;
                    RectF rectF = this.i4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.V5 = true;
                    this.U5.q = new pb2(this, (byte) 11);
                    x77 x77Var5 = this.w3;
                    if (x77Var5 != null) {
                        ArrayList arrayList14 = x77Var5.f;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            w77 w77Var7 = (w77) obj10;
                            if (w77Var7.p()) {
                                i4 = (int) this.w3.e;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = w77Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((ssa) obj11).j((x - this.A5) + i4, (V1 - w77Var7.t(this.w3.f, nc2Var)) - this.B5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    x77 x77Var6 = this.s3;
                    if (x77Var6 != null) {
                        ArrayList arrayList16 = x77Var6.f;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            w77 w77Var8 = (w77) obj12;
                            if (w77Var8.p()) {
                                i3 = (int) this.s3.e;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = w77Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((ssa) obj13).j((x - this.y3) + i3, (V1 - w77Var8.t(this.s3.f, nc2Var)) - this.z3, sqrt, false);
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
                                w77 w77Var9 = (w77) obj14;
                                if (w77Var9.p()) {
                                    i2 = (int) this.W5.y2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = w77Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((ssa) obj15).j((x - this.r0) + i2, (V1 - w77Var9.t(this.W5.C2, nc2Var)) - this.x0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof rb9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof hc2) {
                                hc2 hc2Var2 = (hc2) childAt2;
                                ArrayList arrayList20 = hc2Var2.Gc;
                                if (hc2Var2.getMessageObject() != null && hc2Var2.getMessageObject().S1() == getMessageObject().j1() && !arrayList20.isEmpty()) {
                                    ((ssa) arrayList20.get(0)).q = new sa2(this, hc2Var2, (byte) 7);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((ssa) obj16).j(ssaVar.getBounds().centerX(), ssaVar.getBounds().centerY(), sqrt, false);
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

    public final void c1(Canvas canvas, bc2 bc2Var, int i, boolean z) {
        ge6 ge6Var;
        ge6 ge6Var2;
        ge6 ge6Var3;
        if (!z) {
            if (bc2Var.v && (ge6Var3 = bc2Var.u) != null) {
                ge6Var3.a();
            }
        } else if (!bc2Var.v && (ge6Var = bc2Var.u) != null) {
            ge6Var.c = -1L;
            ge6Var.b = -1L;
        }
        bc2Var.v = z;
        float[] fArr = bc2Var.w;
        RectF rectF = bc2Var.d;
        if (!z && ((ge6Var2 = bc2Var.u) == null || !ge6Var2.d())) {
            ge6 ge6Var4 = bc2Var.u;
            if (ge6Var4 != null) {
                ge6Var4.b = -1L;
                return;
            }
            return;
        }
        ge6 ge6Var5 = bc2Var.u;
        if (ge6Var5 == null) {
            ge6Var5 = new ge6();
            bc2Var.u = ge6Var5;
            ge6Var5.D = true;
            ge6Var5.t = 3.5f;
            ge6Var5.u = 0.5f;
        }
        ge6Var5.g(ave.q1(0.1f, i), ave.q1(0.3f, i), ave.q1(0.3f, i), ave.q1(1.25f, i));
        Arrays.fill(fArr, pm.M(12.0f));
        RectF rectF2 = pm.P;
        rectF2.set(rectF.left - pm.M(6.0f), rectF.top - pm.M(4.0f), rectF.right + pm.M(6.0f), rectF.bottom + pm.M(4.0f));
        bc2Var.u.e(rectF2);
        bc2Var.u.i(fArr);
        bc2Var.u.x.setStrokeWidth(pm.M(1.0f));
        bc2Var.u.draw(canvas);
        invalidate();
    }

    public final float c2(int i) {
        fc2 fc2Var;
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                int i2 = ((fc2) arrayList.get(i)).b;
                int i3 = this.Gb;
                float f = i2 + i3;
                nc2 nc2Var = this.Vb;
                if (nc2Var.w2) {
                    float f2 = nc2Var.N1;
                    f += ((1.0f - f2) * nc2Var.x2) + (i3 * f2);
                    if (this.W5.D5()) {
                        f -= this.Gb;
                    }
                }
                if (nc2Var.x0) {
                    f += nc2Var.k0;
                }
                return f + fc2Var.c + pm.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final boolean c4() {
        z77 z77Var;
        z77 z77Var2;
        byte b = this.ic;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!E2()) {
            if (!D4() && ((!this.I6 || ((this.s3 != null && !this.z1) || (!this.R.p && ((z77Var2 = this.W5) == null || (!z77Var2.Y2() && !this.W5.u4()))))) && ((z77Var = this.W5) == null || z77Var.D != 29))) {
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
        jk1 jk1Var = this.s;
        if (jk1Var != null) {
            jk1Var.b();
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        if (this.Be == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.Ce.rewind();
        this.Ce.addRoundRect(this.Be, pm.M(8.0f), pm.M(8.0f), Path.Direction.CW);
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

    public final boolean d0(MotionEvent motionEvent) {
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
                        z77 z77Var = this.W5;
                        if (z77Var != null) {
                            long j = spokenWords[i + 2];
                            MediaController x2 = MediaController.x();
                            if (x2.H(z77Var)) {
                                x2.g0(z77Var, j);
                            } else if (this.U3 == 0) {
                                long j2 = z77Var.f0;
                                if (j2 <= 0) {
                                    j2 = (long) (z77Var.P0() * 1000.0d);
                                }
                                if (j2 > 0) {
                                    z77Var.c0 = Utilities.l(((float) j) / ((float) j2));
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
            RectF rectF = pm.P;
            rectF.set(0.0f, getPaddingTop() - getCompactMessageSpacing(), getMeasuredWidth(), getMeasuredHeight());
            this.Fe.setColor(en2.l(ave.q1(0.83f, ave.u0(ave.sd, this.Dc)), ave.u0(ave.oa, this.Dc)));
            this.Fe.setAlpha((int) (paint.getAlpha() * f));
            canvas.drawRect(rectF, this.Fe);
        }
    }

    public final float d2(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                int i2 = ((fc2) arrayList.get(i)).b;
                int i3 = this.Gb;
                float f = i2 + i3;
                nc2 nc2Var = this.Vb;
                if (nc2Var.w2) {
                    float f2 = nc2Var.N1;
                    f += ((1.0f - f2) * nc2Var.x2) + (i3 * f2);
                    if (this.W5.D5()) {
                        f -= this.Gb;
                    }
                }
                if (nc2Var.x0) {
                    f += nc2Var.k0;
                }
                return f - pm.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final boolean d3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.d3():boolean");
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
        z77 z77Var;
        if (i == ws7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == ws7.n1) {
            setSpoilersSuppressed(true);
        } else if (i == ws7.G0) {
            s8d s8dVar = this.Va;
            if (s8dVar != null && s8dVar.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.W5);
            }
        } else if (i == ws7.r4) {
            invalidate();
        } else if (i == ws7.Z2 && (z77Var = this.W5) != null) {
            mfc mfcVar = z77Var.k.media;
            if ((mfcVar instanceof agc) || (mfcVar instanceof bgc)) {
                O3(z77Var, this.N, this.I, this.H, this.J);
            }
        }
    }

    @Override
    public final boolean e() {
        u77 u77Var = this.N;
        if (u77Var != null && u77Var.i) {
            r77 r77Var = this.O;
            if (r77Var != null && (r77Var.l & 4) != 0) {
                return this.H;
            }
            return true;
        }
        return this.H;
    }

    public final void e0() {
        byte b;
        z77 z77Var = this.W5;
        if (z77Var != null) {
            mfc s1 = z77.s1(z77Var.k);
            if ((s1 instanceof pfc) && ((pfc) s1).game_outcome != null && !this.U) {
                Drawable s = this.X0.s();
                if (s instanceof z69) {
                    z69 z69Var = (z69) s;
                    if ((z69Var.o0 != null || z69Var.a1) && !this.U && (b = z69Var.N) != 1 && b == 2) {
                        if (!z69Var.Z0) {
                            float p = z69Var.p();
                            if (z69Var.W0 != null) {
                                p = z69Var.e0 / z69Var.c1;
                            }
                            if (p <= 0.95f) {
                                return;
                            }
                        }
                        this.U = true;
                        ac2 ac2Var = this.Eb;
                        if (ac2Var != null) {
                            ac2Var.m1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void e1(android.graphics.Canvas r52, boolean r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.e1(android.graphics.Canvas, boolean):void");
    }

    public final int e2(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                toc tocVar = ((fc2) arrayList.get(i)).s;
                if (tocVar != null && Arrays.equals(tocVar.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public final boolean e3() {
        z77 z77Var = this.W5;
        fp9 fp9Var = z77Var.z2;
        if (z77Var.D == 36 && fp9Var != null) {
            ArrayList arrayList = fp9Var.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof fq9)) {
                return true;
            }
        }
        return false;
    }

    public final void e4() {
        vb2 vb2Var = this.X0;
        f4((vb2Var.Q0 / 2.0f) + vb2Var.O0, (vb2Var.R0 / 2.0f) + vb2Var.P0);
    }

    public final boolean f0(MotionEvent motionEvent) {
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
                rq9 rq9Var = this.D8;
                if (rq9Var != null) {
                    rq9Var.setHotspot(x, V1);
                    this.D8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.tb.i && !rectF.contains(x, V1)) {
                this.tb.c(false);
                rq9 rq9Var2 = this.D8;
                if (rq9Var2 != null) {
                    rq9Var2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.tb.i) {
                this.Eb.D(this);
            }
            this.tb.c(false);
            rq9 rq9Var3 = this.D8;
            if (rq9Var3 != null) {
                rq9Var3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.tb.c(false);
            rq9 rq9Var4 = this.D8;
            if (rq9Var4 != null) {
                rq9Var4.setState(new int[0]);
            }
        }
        return this.tb.i;
    }

    public final void f1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.f1(android.graphics.Canvas):void");
    }

    public final boolean f3() {
        fq9 C4 = C4();
        if (C4 != null) {
            long j = this.Mc;
            long j2 = 0;
            if (j != 0) {
                bag bagVar = C4.j0;
                if (bagVar != null) {
                    j2 = bagVar.t;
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
        hc2 hc2Var;
        vb2 vb2Var = this.X0;
        this.Ba = (float) Math.sqrt(Math.pow(vb2Var.R0, 2.0d) + Math.pow(vb2Var.Q0, 2.0d));
        z77 z77Var = this.W5;
        if (!z77Var.O0 && this.ya == 0.0f) {
            if (z77Var.D == 3) {
                z77Var.M1 = true;
                z77Var.Q0 = true;
                hc2Var = this;
                hc2Var.N3(z77Var, this.N, this.I, this.H, this.J, this.K);
                z77 z77Var2 = hc2Var.W5;
                z77Var2.Q0 = false;
                z77Var2.M1 = false;
                if (hc2Var.N != null) {
                    hc2Var.T0.n(false, 0.0f);
                }
            } else {
                hc2Var = this;
            }
            hc2Var.za = f;
            hc2Var.Aa = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(o3i.a(hc2Var.Ba * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(t43.j);
            duration.addUpdateListener(new ls1(hc2Var, (byte) 10));
            duration.addListener(new tb2(hc2Var, (byte) 0));
            duration.start();
        }
    }

    @Override
    public final void g(float f) {
        z77 z77Var = this.W5;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.x().f0(this.W5, f);
        s4();
    }

    public final boolean g0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.g0(android.view.MotionEvent):boolean");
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
        ts9 ts9Var = this.ra;
        if (ts9Var == null) {
            return;
        }
        ts9Var.f(getRoundVideoTimeline(), Math.max(0, i));
        ts9 ts9Var2 = this.ra;
        vb2 vb2Var = this.X0;
        ts9Var2.a(canvas, bitmap, bitmapShader, vb2Var.O0, vb2Var.P0, vb2Var.Q0, f, i2, i3);
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return new mb2(this);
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
        fo0[] fo0VarArr = (fo0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fo0.class);
        for (int length = fo0VarArr.length - 1; length >= 0; length--) {
            int spanStart = spannableStringBuilder.getSpanStart(fo0VarArr[length]);
            int spanEnd = spannableStringBuilder.getSpanEnd(fo0VarArr[length]);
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

    public defpackage.pn[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.getAnimatedEmojiSpans():pn[]");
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

    public v67 getBackgroundDrawable() {
        return this.Fb;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        r77 r77Var = this.O;
        int i2 = 0;
        if (r77Var != null) {
            int i3 = 4;
            if ((r77Var.l & 4) == 0) {
                i = pm.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.O.l & 8) == 0) {
                z77 z77Var = this.W5;
                if (z77Var != null && z77Var.c4()) {
                    i3 = 3;
                }
                i += pm.M(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.M;
        if (!z || !this.L) {
            if (z) {
                i2 = pm.M(1.0f);
            } else {
                i2 = pm.M(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.m7) - i2) + i;
        if (!this.I6) {
            if (this.L) {
                backgroundDrawableTop += pm.M(1.0f);
            }
            if (this.M) {
                return pm.M(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        z77 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.c4()) {
            boolean z = this.lc;
            int i3 = this.l7 - this.j7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * pm.M(9.0f)));
            }
            if (this.I6) {
                i2 = pm.M(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.lc) {
            if (!b3()) {
                if ((this.l6 || ((messageObject != null && (messageObject.k2 || messageObject.m2 || messageObject.k.guestchat_via_from != null)) || z77.E0(messageObject.k) == 489000)) && this.M6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = pm.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * pm.M(6.0f)));
        } else {
            if (!b3()) {
                if ((this.l6 || ((messageObject != null && (messageObject.k2 || messageObject.m2 || messageObject.k.guestchat_via_from != null)) || z77.E0(messageObject.k) == 489000)) && this.M6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int M = pm.M(f2);
            if (!this.I6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + pm.M(f) + M;
        }
        u77 u77Var = this.N;
        if (u77Var != null && !u77Var.i && (i = this.O.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.lc) {
            if (this.M) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * pm.M(6.0f)));
            }
        } else if (!this.I6 && this.M) {
            return pm.M(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int M;
        int i;
        int backgroundDrawableLeft;
        z77 z77Var;
        z77 z77Var2;
        int i2 = this.j7;
        if (this.lc) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * pm.M(3.0f)));
            if (this.M && (z77Var2 = this.W5) != null && z77Var2.c4()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * pm.M(6.0f)));
            }
            if (this.M && ((z77Var = this.W5) == null || !z77Var.c4())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * pm.M(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.I6) {
                M = 0;
            } else {
                M = pm.M(3.0f);
            }
            i = i2 - M;
            if (!this.I6 && this.M) {
                i -= pm.M(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        r77 r77Var = this.O;
        int i2 = 0;
        if (r77Var != null && (r77Var.l & 4) == 0) {
            i = 0 - pm.M(3.0f);
        } else {
            i = 0;
        }
        if (!this.L) {
            i2 = pm.M(1.0f);
        }
        int i3 = i + i2;
        if (!this.I6 && this.L) {
            return i3 - pm.M(1.0f);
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
        nc2 nc2Var = this.Vb;
        if (nc2Var.E1) {
            return pm.Y1(nc2Var.N1, nc2Var.D1, this.h0);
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
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.c4()) {
            z = true;
        } else {
            z = false;
        }
        if (q3()) {
            if (this.O != null) {
                f2 = 73.0f;
            } else {
                z77 z77Var2 = this.W5;
                if (z77Var2 != null && z77Var2.k2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = pm.M(f2);
        } else {
            i = 0;
        }
        if (z && (R(this.W5) || this.O4)) {
            i2 = pm.M(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.O5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            z77 z77Var3 = this.W5;
            if (z77Var3 != null && z77Var3.c4()) {
                M = (getMeasuredWidth() - widthForButtons) - pm.M(10.0f);
            } else {
                int i4 = this.V6;
                if (!this.I6 && !this.M) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i4 + pm.M(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((kq0) arrayList.get(i6)).c * widthForButtons)) + M);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.W != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.W.j()) - pm.M(18.0f))) / 2);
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
        z77 z77Var = this.W5;
        if (z77Var != null && !z77Var.c4() && (R(this.W5) || this.O4)) {
            i = pm.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.O5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            z77 z77Var2 = this.W5;
            if (z77Var2 != null && z77Var2.c4()) {
                M = (getMeasuredWidth() - getWidthForButtons()) - pm.M(10.0f);
            } else {
                int i2 = this.V6;
                if (!this.I6 && !this.M) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i2 + pm.M(f);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                kq0 kq0Var = (kq0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (kq0Var.c * f2)) + M + ((int) (kq0Var.e * f2)));
            }
            backgroundDrawableRight = Math.max(backgroundDrawableRight, i3);
        }
        if (this.W != null) {
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.W.j() + getParentWidth()) + pm.M(18.0f))) / 2);
        }
        if (this.i0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public x77 getCaptionLayout() {
        return this.s3;
    }

    public float getCaptionX() {
        nc2 nc2Var = this.Vb;
        if (nc2Var.x0) {
            if (nc2Var.D0) {
                this.y3 += nc2Var.h0;
            } else if (nc2Var.t0) {
                float f = this.y3;
                float f2 = nc2Var.N1;
                this.y3 = of4.A(1.0f, f2, nc2Var.r0, f * f2);
            } else if (!z77.f5(this.W5.k) || !TextUtils.isEmpty(this.W5.z)) {
                this.y3 += nc2Var.h0;
            }
        }
        return this.y3;
    }

    public float getCaptionY() {
        float f = this.z3;
        nc2 nc2Var = this.Vb;
        if (nc2Var.x0) {
            if (nc2Var.D0) {
                return f - getTranslationY();
            }
            if (nc2Var.t0) {
                float f2 = nc2Var.N1;
                return of4.A(1.0f, f2, nc2Var.s0, f * f2);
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
        if (oia.U0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - pm.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean f6 = this.W5.f6();
        float f = this.ga;
        if (f6) {
            intrinsicHeight = i2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = ave.z3.getIntrinsicHeight();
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
            return pm.M(52.0f);
        }
        return 0;
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (pm.S1()) {
            parentWidth = pm.S0();
        } else {
            parentWidth = getParentWidth();
        }
        return (((parentWidth - pm.M(24.0f)) - getCompactSideMenuWidth()) - getCompactAvatarColumnWidth()) - (getCompactWideInset() << 1);
    }

    public float getCompactForwardHintTop() {
        float f;
        bc2 bc2Var;
        if (this.fd && (bc2Var = this.cd) != null) {
            f = bc2Var.d.top;
        } else if (this.Ke && p2() && G2() && this.C9 != null) {
            f = this.Je.top;
        } else {
            return Float.NaN;
        }
        return f + this.c0 + this.j0 + this.l0;
    }

    public int getCompactLeft() {
        return getCompactAvatarColumnWidth() + pm.M(12.0f) + getCompactWideInset();
    }

    public int getCompactMessageSpacing() {
        r77 r77Var;
        int i;
        int i2;
        int i3;
        int i4 = 0;
        if (this.W5 == null || !F2() || ((r77Var = this.O) != null && (r77Var.l & 4) == 0)) {
            return 0;
        }
        if (!this.W5.c4() && !this.Ge) {
            i = pm.M(-1.0f);
        } else {
            i = 0;
        }
        if (E2() && this.W5.c3() && !this.He) {
            i2 = pm.M(8.0f);
        } else {
            i2 = 0;
        }
        if (E2() && !this.H && !this.Ge) {
            i3 = pm.M(5.33f);
        } else {
            i3 = 0;
        }
        int i5 = i + i3;
        if (this.Ie) {
            i2 /= 2;
        }
        int i6 = i5 + i2;
        if (this.W5.b3()) {
            i4 = pm.M(4.0f);
        }
        return i6 + i4;
    }

    public int getCompactRight() {
        return ((getMeasuredWidth() - pm.M(12.0f)) - getCompactSideMenuWidth()) - getCompactWideInset();
    }

    public int getCurrentBackgroundLeft() {
        c77 c77Var = this.T6;
        if (c77Var == null) {
            return 0;
        }
        int i = c77Var.getBounds().left;
        if (!this.W5.c4() && this.Vb.A0 != 1.0f) {
            boolean z = this.lc;
            if ((z || !this.I6) && !this.M) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * pm.M(6.0f)));
                }
                return i - pm.M(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        c77 c77Var = this.T6;
        if (c77Var == null) {
            return getWidth();
        }
        int i = c77Var.getBounds().right;
        if (this.W5.c4() && this.Vb.A0 != 1.0f && (((z = this.lc) || !this.I6) && !this.M)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * pm.M(6.0f)) + i);
            }
            return pm.M(6.0f) + i;
        }
        return i;
    }

    public iqb getCurrentChat() {
        return this.Wa;
    }

    public u77 getCurrentMessagesGroup() {
        return this.N;
    }

    public r77 getCurrentPosition() {
        return this.O;
    }

    public s8d getCurrentUser() {
        return this.Va;
    }

    public ac2 getDelegate() {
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
        nc2 nc2Var = this.Vb;
        if (z) {
            Typeface typeface = pm.a;
            M2 = this.s0 - pm.M(10.0f);
        } else {
            if (this.X1) {
                Typeface typeface2 = pm.a;
                i = this.s0;
                M3 = pm.M(1.0f);
            } else if (this.W5.E4()) {
                Typeface typeface3 = pm.a;
                i = this.s0;
                M3 = pm.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.W5.c4()) {
                    f = getExtraTextX() + pm.M(12.0f) + this.V6;
                    if (this.W5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.f8, this.h8) + f) + pm.M(14.0f)) - pm.q.x);
                    }
                } else {
                    boolean z2 = this.I6;
                    int i3 = this.V6;
                    if (z2) {
                        M = pm.M(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.M) {
                            f3 = 18.0f;
                        }
                        M = pm.M(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + M;
                }
                M2 = (f + nc2Var.h0) - pm.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (nc2Var != null) {
            f2 = nc2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.W5.c4() && !this.I6 && !this.M) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int M4 = (int) (((f4 - pm.M(10 + i2)) - getExtraTextX()) - M2);
        float M5 = M2 + pm.M(10.0f);
        if (Math.abs(this.f2) > 1) {
            i4 = ((M4 - pm.M(20.0f)) - this.e2) - this.f2;
        }
        return M5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.b2;
        nc2 nc2Var = this.Vb;
        if (!nc2Var.u2) {
            f = (-nc2Var.k0) + nc2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.s2;
    }

    public alb getEffect() {
        z77 z77Var;
        r77 r77Var = this.O;
        if ((r77Var == null || r77Var.h) && (z77Var = this.W5) != null) {
            return z77Var.Q0();
        }
        return null;
    }

    public x77 getExplanationLayout() {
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
        q99 q99Var = this.R;
        if (r2) {
            if (q99Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += pm.M(i + 2) + this.v0.r;
        }
        if (this.F7) {
            i2 += getCommentButtonHeight();
        }
        if (!q99Var.p) {
            this.W5.getClass();
            return i2 + q99Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = oia.U0;
        if (i >= 15) {
            return pm.M(2.0f);
        }
        if (i >= 11) {
            return pm.M(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!E2()) {
            if (!this.W5.c4() && ((!this.I6 || this.s3 != null) && (i = oia.U0) > 11)) {
                return pm.M((i - 11) / 1.5f);
            }
            if (!this.W5.c4() && this.mc && this.M6 && this.W5.D == 5) {
                return (int) ((pm.g3(this.f7, F2()) - pm.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        jc2 jc2Var = this.v0;
        if (jc2Var != null) {
            return jc2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        z77 z77Var = this.W5;
        if (z77Var != null) {
            int i = z77Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.k4;
                if (photoSize != null) {
                    return le4.t(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.P1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return le4.t(null, this.Q1);
                }
                TLRPC.PhotoSize photoSize2 = this.k4;
                if (photoSize2 != null) {
                    return le4.t(null, photoSize2);
                }
            } else if (!z77Var.E0) {
                if (z77Var.y0 && !TextUtils.isEmpty(z77Var.k.attachPath)) {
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
        bc2 bc2Var;
        if (this.fd && (bc2Var = this.cd) != null) {
            return (int) bc2Var.r;
        }
        if (this.Ke && p2() && G2() && this.C9 != null) {
            return (int) this.Je.centerX();
        }
        s8d s8dVar = this.Va;
        if (s8dVar != null && s8dVar.id == 0) {
            return (int) this.I7.q();
        }
        return (int) (this.ba + this.M1);
    }

    public float getHighlightAlpha() {
        return X1(false);
    }

    public int getIconForCurrentState() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.getIconForCurrentState():int");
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
        z77 z77Var;
        z77 z77Var2;
        int i2;
        float f;
        int parentWidth;
        int compactAvatarColumnDp;
        r77 r77Var;
        if (E2() && this.N == null) {
            return getCompactContentWidth();
        }
        byte b = this.P1;
        if (b != 6 && b != 8 && (i2 = (z77Var2 = this.W5).D) != 5) {
            u77 u77Var = this.N;
            int i3 = 0;
            if (u77Var != null && !u77Var.i) {
                if (pm.S1()) {
                    parentWidth = pm.S0();
                } else {
                    parentWidth = getParentWidth();
                }
                int i4 = 0;
                while (i3 < this.N.e.size()) {
                    if (((r77) this.N.e.get(i3)).c != 0) {
                        break;
                    }
                    i4 = (int) (Math.ceil(((r77Var.e + r77Var.j) / 1000.0f) * parentWidth) + i4);
                    i3++;
                }
                if (this.f7) {
                    compactAvatarColumnDp = 71;
                } else if (q3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                return i4 - pm.M(compactAvatarColumnDp + 31);
            } else if (i2 == 19) {
                int i5 = z77Var2.w2;
                int M3 = pm.q.x - pm.M(52.0f);
                if (this.M6) {
                    i3 = pm.M(48.0f);
                }
                return Math.max(i5, (int) ((M3 - i3) * 0.5f));
            } else {
                int i6 = this.j7;
                if (z77Var2.o2 && z77Var2.c4() && R(this.W5)) {
                    i6 -= pm.M(25.0f);
                }
                if (this.I6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                return i6 - pm.M(f);
            }
        }
        float f2 = 42.0f;
        if (pm.S1()) {
            min = pm.S0();
            if (this.f7) {
                f2 = 71.0f;
            } else if (!q3()) {
                f2 = getCompactAvatarColumnDp();
            }
            M = pm.M(f2);
        } else {
            min = Math.min(getParentWidth(), pm.q.y);
            if (this.f7) {
                f2 = 71.0f;
            } else if (!q3()) {
                f2 = getCompactAvatarColumnDp();
            }
            M = pm.M(f2);
        }
        int i7 = min - M;
        z77 z77Var3 = this.W5;
        if (z77Var3 != null && z77Var3.o2 && z77Var3.c4() && R(this.W5)) {
            i7 -= pm.M(25.0f);
        }
        if (this.mc && ((z77Var = this.W5) == null || !z77Var.h5())) {
            i = i7 - (this.j7 - (pm.g3(this.f7, F2()) - pm.u));
            M2 = pm.M(57.0f);
        } else if (this.f7 && (this.W5.D == 5 || this.P1 == 6)) {
            return this.j7 - pm.M(57.0f);
        } else {
            i = i7 - this.j7;
            M2 = pm.M(57.0f);
        }
        return i - M2;
    }

    public int getMediaOffsetY() {
        nc2 nc2Var = this.Vb;
        if (nc2Var.c2) {
            return pm.Y1(nc2Var.N1, nc2Var.b2, this.a2);
        }
        return this.a2;
    }

    @Override
    public z77 getMessageObject() {
        z77 z77Var = this.X5;
        if (z77Var != null) {
            return z77Var;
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
            i = i2 - pm.M(32.0f);
        } else {
            i = this.D9;
        }
        return (int) (f + i + pm.M(2.0f) + (pm.M(20.0f) / 2));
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
        z77 z77Var = this.W5;
        if (z77Var == null) {
            z77Var = this.X5;
        }
        if (z77Var != null && z77Var.t1 && (i = this.O0) > 0) {
            return i;
        }
        return pm.q.x;
    }

    public float getPhotoBottom() {
        if (D4()) {
            float f = this.Oc;
            if (f > 0.0f) {
                return f;
            }
            return this.m7 - pm.M(5.0f);
        }
        yg5 yg5Var = this.d6;
        if (yg5Var != null) {
            return yg5Var.e + yg5Var.h;
        }
        return this.X0.w();
    }

    public ImageReceiver getPhotoImage() {
        return this.X0;
    }

    public ArrayList<fc2> getPollButtons() {
        return this.W4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().c4()) {
            return (pm.M(3.0f) + this.l7) - this.j7;
        }
        if (this.g7) {
            return pm.M(82.0f);
        }
        if (q3()) {
            return pm.M(59.0f);
        }
        return getCompactAvatarColumnWidth() + pm.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.j7) - pm.M(15.0f);
    }

    public z77 getPrimaryMessageObject() {
        z77 z77Var;
        z77 z77Var2 = this.W5;
        if (z77Var2 != null && this.N != null && z77Var2.L2()) {
            z77Var = this.N.c();
        } else {
            z77Var = null;
        }
        if (z77Var != null) {
            return z77Var;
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
        return pm.M(f);
    }

    public q99 getReactionsLayout() {
        return this.R;
    }

    public int getRepliesCount() {
        u77 u77Var = this.N;
        if (u77Var != null && !u77Var.d.isEmpty()) {
            return ((z77) this.N.d.get(0)).R1();
        }
        return this.W5.R1();
    }

    public wue getResourcesProvider() {
        return this.Dc;
    }

    public RectF getScrimBlockBounds() {
        return this.Be;
    }

    public y2a getSeekBarWaveform() {
        return this.K4;
    }

    public qca getServiceFill() {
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
        fac facVar;
        long j;
        fac facVar2;
        u77 u77Var = this.N;
        if (u77Var != null) {
            ArrayList arrayList = u77Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                z77 z77Var = (z77) obj;
                if (z77Var != null && (facVar2 = z77Var.k) != null) {
                    j = facVar2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        z77 z77Var2 = this.W5;
        if (z77Var2 == null || (facVar = z77Var2.k) == null) {
            return 0L;
        }
        return facVar.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        nc2 nc2Var = this.Vb;
        if (nc2Var.B1) {
            return pm.Y1(nc2Var.N1, nc2Var.A1, this.c0);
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
        nc2 nc2Var = this.Vb;
        if (nc2Var.k1) {
            i = pm.Y1(nc2Var.N1, nc2Var.j1, this.ka);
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
                i2 = E2() ? getCommentButtonHeight() : pm.M(41.3f);
            }
        } else if (this.W5.E4()) {
            i = -pm.M(48.0f);
            if (this.k7) {
                i -= pm.M(4.0f);
            }
            return k2(i);
        } else if (this.F7) {
            i2 = E2() ? getCommentButtonHeight() : pm.M(43.0f);
        }
        i = -i2;
        return k2(i);
    }

    public int getTopMediaOffset() {
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.D == 14) {
            return this.a2 + this.Gb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        nc2 nc2Var = this.Vb;
        if (nc2Var.x1) {
            return pm.Y1(nc2Var.N1, nc2Var.w1, this.j0);
        }
        return this.j0;
    }

    public nc2 getTransitionParams() {
        return this.Vb;
    }

    public float getVideoTranscriptionProgress() {
        z77 z77Var;
        nc2 nc2Var = this.Vb;
        if (nc2Var != null && (z77Var = this.W5) != null && z77Var.u4()) {
            boolean z = nc2Var.o1;
            boolean z2 = this.O6;
            if (z) {
                float f = nc2Var.N1;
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
        return this.R3 - pm.M(10.0f);
    }

    public int getWidthForButtons() {
        nc2 nc2Var = this.Vb;
        if (nc2Var.Q1) {
            return pm.Y1(nc2Var.N1, nc2Var.R1, this.Q5);
        }
        return this.Q5;
    }

    @Override
    public final void h(float f) {
        z77 z77Var = this.W5;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        z77Var.i0 = (int) (z77Var.P0() * f);
        s4();
    }

    public final boolean h0(MotionEvent motionEvent) {
        bte j2;
        boolean z;
        boolean z2;
        int M;
        int i;
        jc2 jc2Var;
        int M2;
        int extraTextX;
        int i2;
        u77 u77Var;
        ac2 ac2Var = this.Eb;
        if (ac2Var != null && (j2 = ac2Var.j2()) != null && (j2.a() || j2.d())) {
            ArrayList arrayList = this.W5.C2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            fp9 fp9Var = this.W5.z2;
            if (fp9Var != null && !fp9Var.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || o2() || z2) && ((this.n1 || this.N != null) && (this.N == null || this.Eb.H()))) {
                if (this.W5.L2() && (u77Var = this.N) != null && !u77Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof hc2) {
                                hc2 hc2Var = (hc2) childAt;
                                u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
                                r77 currentPosition = hc2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.N.a && (currentPosition.l & y()) != 0 && (currentPosition.l & 1) != 0) {
                                    j2.c = (int) hc2Var.y3;
                                    j2.d = (int) hc2Var.z3;
                                    j2.b0(hc2Var);
                                    if (hc2Var == this) {
                                        return j2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - hc2Var.getLeft(), getTop() - hc2Var.getTop());
                                    boolean L = j2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - hc2Var.getLeft()), -(getTop() - hc2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    z77 z77Var = this.W5;
                    if (z77Var != null && !z77Var.t1 && (jc2Var = this.v0) != null && jc2Var.g != null && V1(motionEvent) >= this.u0) {
                        j2.r0 = false;
                        j2.t0 = true;
                        j2.v0 = false;
                        u77 u77Var2 = this.N;
                        if (u77Var2 != null && !u77Var2.i) {
                            i2 = (int) this.y3;
                        } else {
                            float f = 12.0f;
                            if (this.W5.c4()) {
                                int extraTextX2 = getExtraTextX() + pm.M(12.0f) + this.V6;
                                if (this.W5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (pm.M(14.0f) + (Math.max(this.f8, this.h8) + extraTextX2)) - pm.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.I6;
                                int i4 = this.V6;
                                if (z3) {
                                    M2 = pm.M(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.M) {
                                        f = 18.0f;
                                    }
                                    M2 = pm.M(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = M2 + extraTextX;
                            }
                        }
                        int M3 = ((int) (i2 + this.Vb.h0)) - pm.M(1.33f);
                        int i5 = this.u0;
                        j2.c = (pm.M(10.0f) + M3) - this.v0.o;
                        j2.d = pm.M(22.0f) + i5;
                    } else {
                        if (z2 && e3()) {
                            if (V1(motionEvent) < this.W5.z2.t() + this.x0) {
                                j2.r0 = false;
                                j2.t0 = false;
                                j2.v0 = true;
                                int i6 = this.r0;
                                int i7 = this.x0;
                                j2.c = i6;
                                j2.d = i7;
                            }
                        }
                        if (o2()) {
                            j2.r0 = false;
                            j2.t0 = false;
                            j2.v0 = false;
                            j2.c = (int) this.y3;
                            j2.d = (int) this.z3;
                        } else {
                            z77 z77Var2 = this.W5;
                            if (z77Var2 != null && !z77Var2.t1 && this.s2 != null && (!this.y1 ? V1(motionEvent) > this.b2 : V1(motionEvent) < this.x0)) {
                                j2.r0 = true;
                                j2.t0 = false;
                                j2.v0 = false;
                                if (this.W1) {
                                    i = this.s0 - pm.M(10.0f);
                                } else {
                                    boolean z4 = this.X1;
                                    int i8 = this.s0;
                                    if (z4) {
                                        M = pm.M(1.0f);
                                    } else {
                                        M = pm.M(1.0f);
                                    }
                                    i = M + i8;
                                }
                                int M4 = pm.M(10.0f) + i + this.d2;
                                int i9 = this.b2;
                                j2.c = M4;
                                j2.d = i9;
                            } else if (z2) {
                                j2.r0 = false;
                                j2.t0 = false;
                                j2.v0 = true;
                                int i10 = this.r0;
                                int i11 = this.x0;
                                j2.c = i10;
                                j2.d = i11;
                            } else {
                                j2.r0 = false;
                                j2.t0 = false;
                                j2.v0 = false;
                                int i12 = this.r0;
                                int i13 = this.x0;
                                j2.c = i12;
                                j2.d = i13;
                            }
                        }
                    }
                    j2.b0(this);
                    return j2.L(motionEvent);
                }
            }
        }
        return false;
    }

    public final void h1(float r46, float r47, android.graphics.Canvas r48, java.util.ArrayList r49, float r50, boolean r51, float r52, boolean r53, boolean r54, boolean r55, boolean r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.h1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final int h2(int i) {
        return ave.u0(i, this.Dc);
    }

    public final void h3(int i, int i2) {
        r77 r77Var = this.O;
        float f = r77Var.p;
        float f2 = r77Var.r;
        this.Le = f - f2;
        this.Me = f2;
        this.Ne = (int) r77Var.q;
        this.Oe = (int) ((i * r77Var.s) / (i2 / 1000.0f));
    }

    public final boolean h4() {
        ac2 ac2Var;
        if (getCurrentMessagesGroup() == null && (ac2Var = this.Eb) != null && ac2Var.j2() != null && this.Eb.j2().y(this.W5)) {
            return true;
        }
        return false;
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

    public final boolean i0(MotionEvent motionEvent) {
        if (this.W5.E4() && this.W5.b1) {
            int x = (int) motionEvent.getX();
            int V1 = (int) V1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.n2 - pm.M(6.0f) && f <= this.n2 + this.l2 + pm.M(6.0f)) {
                    float f2 = V1;
                    if (f2 >= this.o2 - pm.M(2.0f) && f2 <= this.o2 + this.m2 + pm.M(2.0f)) {
                        a61 a61Var = this.q2;
                        if (a61Var != null) {
                            a61Var.c(true);
                        }
                        this.p2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.p2) {
                ac2 ac2Var = this.Eb;
                if (ac2Var != null) {
                    ac2Var.E1();
                }
                a61 a61Var2 = this.q2;
                if (a61Var2 != null) {
                    a61Var2.c(false);
                }
                playSoundEffect(0);
                this.p2 = false;
            }
        }
        return false;
    }

    public final void i1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        z77 z77Var = this.W5;
        if (z77Var != null && !z77Var.E4()) {
            float f3 = this.x0;
            nc2 nc2Var = this.Vb;
            if (nc2Var.o2) {
                float f4 = nc2Var.q2;
                float f5 = nc2Var.N1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (nc2Var.N1 != 1.0f && nc2Var.H0) {
                canvas.save();
                c77 c77Var = this.T6;
                if (c77Var != null) {
                    Rect bounds = c77Var.getBounds();
                    if (this.W5.c4() && !this.I6 && !this.I) {
                        canvas.clipRect(pm.M(4.0f) + bounds.left, pm.M(4.0f) + bounds.top, bounds.right - pm.M(10.0f), bounds.bottom - pm.M(4.0f));
                    } else {
                        canvas.clipRect(pm.M(4.0f) + bounds.left, pm.M(4.0f) + bounds.top, bounds.right - pm.M(4.0f), bounds.bottom - pm.M(4.0f));
                    }
                }
                gm7 gm7Var = this.yd;
                if (gm7Var != null && gm7Var.h) {
                    z77 z77Var2 = this.W5;
                    h1(this.r0, f, canvas, z77Var2.C2, z77Var2.y2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    h1(this.r0, f, canvas, nc2Var.I0, nc2Var.O0, false, 1.0f - nc2Var.N1, true, false, false, false);
                    z77 z77Var3 = this.W5;
                    h1(this.r0, f, canvas, z77Var3.C2, z77Var3.y2, true, nc2Var.N1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = nc2Var.G1;
            if (z && this.T6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.y1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float A = of4.A(1.0f, nc2Var.N1, this.W5.m6(nc2Var) * i2, f3);
                    float f6 = nc2Var.q2;
                    if (this.y1) {
                        i3 = 1;
                    }
                    f2 = A;
                    f = f6 - ((this.W5.m6(nc2Var) * i3) * nc2Var.N1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = pm.P;
                rectF.set(this.T6.getBounds());
                if (this.W5.c4() && !this.I6 && !this.I) {
                    rectF.left += pm.M(4.0f);
                    M = rectF.right - pm.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += pm.M(4.0f);
                    M = rectF.right - pm.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = nc2Var.q2;
                canvas.clipRect(f7, f8, M, this.W5.m6(nc2Var) + f8 + pm.M(4.0f));
                z77 z77Var4 = this.W5;
                h1(this.r0, f, canvas, z77Var4.C2, z77Var4.y2, false, 1.0f - nc2Var.N1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.T6.getBounds());
                if (this.W5.c4() && !this.I6 && !this.I) {
                    rectF.left += pm.M(4.0f);
                    M2 = rectF.right - pm.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += pm.M(4.0f);
                    M2 = rectF.right - pm.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.x0, M2, pm.M(4.0f) + this.W5.m6(nc2Var) + i);
                z77 z77Var5 = this.W5;
                h1(this.r0, f2, canvas, z77Var5.C2, z77Var5.y2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            z77 z77Var6 = this.W5;
            h1(this.r0, f, canvas, z77Var6.C2, z77Var6.y2, true, 1.0f, true, false, false, false);
        }
    }

    public final Drawable i2(String str) {
        Drawable drawable;
        wue wueVar = this.Dc;
        if (wueVar != null) {
            drawable = wueVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return ave.R0(str);
    }

    public final int i3(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.i3(int):int");
    }

    @Override
    public void invalidate() {
        z77 z77Var;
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
                    if (this.A4.a <= 0 && this.R.p && ((z77Var = this.W5) == null || !z77Var.t1)) {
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
    public final boolean j() {
        return this.lb;
    }

    public final boolean j0(MotionEvent motionEvent) {
        nb2 nb2Var;
        rq9 rq9Var;
        if (this.O4 && ((!this.mc || getVideoTranscriptionProgress() > 0.0f || this.W2) && (nb2Var = this.P4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float V1 = V1(motionEvent);
            if (action != 1 && action != 3) {
                if (nb2Var.v.contains((int) x, (int) V1)) {
                    if (action == 0) {
                        nb2Var.A = true;
                    }
                    if (nb2Var.A && (rq9Var = nb2Var.q) != null) {
                        rq9Var.setHotspot(x, V1);
                        nb2Var.q.setState(k9f.P);
                        nb2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (nb2Var.A && action == 1) {
                nb2Var.t();
                return true;
            } else {
                nb2Var.A = false;
            }
        }
        return false;
    }

    public final void j1(android.graphics.Canvas r59, float r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.j1(android.graphics.Canvas, float):void");
    }

    public final Paint j2(String str) {
        Paint paint;
        wue wueVar = this.Dc;
        if (wueVar != null) {
            paint = wueVar.c(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return ave.W0(str);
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
        nc2 nc2Var = this.Vb;
        if (c4) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.V6 + nc2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + pm.M(11.0f) + currentBackgroundLeft2;
            this.r0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.V6 + nc2Var.h0);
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
                M = pm.M(f);
            }
            extraTextX = currentBackgroundLeft + M + getExtraTextX();
            this.r0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.W1) {
            this.r0 = pm.M(11.0f) + extraTextX;
            int M3 = pm.M(14.0f) + this.Gb;
            this.x0 = M3;
            StaticLayout staticLayout = this.j2;
            if (staticLayout != null) {
                this.x0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.X1) {
            int M4 = pm.M(14.0f) + this.Gb;
            this.x0 = M4;
            StaticLayout staticLayout2 = this.j2;
            if (staticLayout2 != null) {
                this.x0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.W5.D == 19) {
            this.x0 = pm.M(6.0f) + this.Gb;
            if (!this.W5.b4()) {
                this.r0 = getCurrentBackgroundLeft();
            } else {
                this.r0 -= pm.M(4.0f);
            }
        } else {
            int M5 = pm.M(8.0f) + this.Gb;
            this.x0 = M5;
            z77 z77Var = this.W5;
            float f4 = 2.0f;
            if (z77Var.D == 36) {
                if (this.z1 && this.s3 != null && e3()) {
                    this.x0 = dd8.v(7.0f, this.s3.b(), this.x0);
                } else {
                    fp9 fp9Var = this.W5.z2;
                    if (fp9Var != null && fp9Var.X()) {
                        int i3 = this.x0;
                        if (this.Gb <= 0) {
                            f4 = -3.0f;
                        }
                        this.x0 = pm.M(f4) + i3;
                    }
                }
            } else {
                if (z77Var.F2 && (i = oia.U0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += pm.M(f4);
                    this.x0 = M5;
                }
                if (this.W5.F2 && this.Gb > 0) {
                    this.x0 = pm.M(5.0f) + M5;
                }
            }
        }
        if (this.W5.E4()) {
            this.t0 = pm.M(14.0f) + this.x0;
        } else {
            boolean z2 = this.y1;
            int i4 = this.x0;
            if (z2) {
                this.t0 = pm.M(10.0f) + i4;
                this.x0 = dd8.v(13.0f, this.Z1, this.x0);
                if (this.x2 && !this.X1 && !this.W5.J3()) {
                    this.x0 = pm.M(44.0f) + this.x0;
                }
            } else {
                this.t0 = pm.M(10.0f) + this.W5.m6(nc2Var) + i4;
            }
        }
        if (this.y1) {
            M2 = pm.M(10.0f) + this.W5.m6(nc2Var) + this.x0;
        } else {
            int i5 = this.t0 + this.Z1;
            if (this.x2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int M6 = pm.M(f2) + i5;
            if (this.Z1 <= 0) {
                f3 = -8.0f;
            }
            M2 = pm.M(f3) + M6;
        }
        this.u0 = M2;
        this.s0 = this.r0;
        if (this.W5.y2 != 0.0f && this.Y7 != null) {
            int M7 = this.j7 - pm.M(31.0f);
            z77 z77Var2 = this.W5;
            int i6 = M7 - z77Var2.w2;
            if (!this.k7) {
                int i7 = this.ia;
                if (z77Var2.c4()) {
                    i2 = 20;
                }
                i6 = qp8.C(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.r0 = (i6 - getExtraTimeX()) + this.r0;
            }
        }
    }

    @Override
    public final boolean k() {
        u77 u77Var = this.N;
        if (u77Var != null && u77Var.i) {
            r77 r77Var = this.O;
            if (r77Var != null && (r77Var.l & 8) != 0) {
                return this.I;
            }
            return true;
        }
        return this.I;
    }

    public final boolean k0(MotionEvent motionEvent) {
        boolean z;
        z77 z77Var;
        fac facVar;
        boolean z2 = this.je;
        a61 a61Var = this.re;
        if (z2 && this.s3 != null) {
            RectF rectF = this.ke;
            if (!rectF.isEmpty() && this.W5 != null && !this.q1 && !h4()) {
                float x = motionEvent.getX();
                float V1 = V1(motionEvent);
                if (x >= rectF.left - pm.M(6.0f) && x <= rectF.right + pm.M(6.0f) && V1 >= rectF.top - pm.M(8.0f) && V1 <= rectF.bottom + pm.M(8.0f)) {
                    z = true;
                } else {
                    z = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (z) {
                        this.le = true;
                        a61Var.c(true);
                        return true;
                    }
                } else if (this.le) {
                    if (motionEvent.getAction() == 2) {
                        if (!z) {
                            this.le = false;
                            a61Var.c(false);
                            return true;
                        }
                    } else {
                        this.le = false;
                        a61Var.c(false);
                        if (motionEvent.getAction() == 1 && z && (facVar = (z77Var = this.W5).k) != null) {
                            facVar.voiceTranscriptionExpanded = true;
                            int i = this.g6;
                            wi7.c0(i).j2(z77.E0(z77Var.k), z77Var.j1(), z77Var.k);
                            ws7 f = ws7.f(i);
                            Boolean bool = Boolean.TRUE;
                            f.k(ws7.C1, z77Var, null, null, bool, bool);
                        }
                    }
                    return true;
                }
                return false;
            }
        }
        if (this.le) {
            this.le = false;
            a61Var.c(false);
        }
        return false;
    }

    public final void k1(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.k1(android.graphics.Canvas):void");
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
            return ((getPhotoBottom() + this.z0) - pm.M(7.3f)) - this.ha.getHeight();
        }
        int i = this.m7;
        if (!this.I && !this.H) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - pm.M(f2)) - this.ha.getHeight()) + f;
        boolean z = this.lc;
        nc2 nc2Var = this.Vb;
        if (z && !E2()) {
            if (this.M) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.R.i(nc2Var.N1) + pm.M(f3));
        }
        u77 u77Var = this.N;
        if (u77Var != null) {
            t77 t77Var = u77Var.m;
            float f4 = M + t77Var.h;
            if (t77Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (nc2Var.j0 - nc2Var.k0) + M;
    }

    public final void k4(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                fc2 fc2Var = (fc2) arrayList.get(i);
                if (this.Eb.g1(this, fc2Var.t, !fc2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long E0 = z77.E0(this.W5.k);
                    int i2 = this.g6;
                    long M = gd2.M(gg7.w1(i2).O0(Long.valueOf(E0)), gg7.w1(i2).P0(E0), true);
                    kgc kgcVar = (kgc) z77.r1(this.W5);
                    int i3 = this.g6;
                    z77.p6(i3, M, kgcVar, fc2Var.t.id, !fc2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!fc2Var.i) {
                        TLObject f2 = gg7.w1(i2).f2(M);
                        fc2Var.y.n(f2);
                        fc2Var.z.S(f2, fc2Var.y, null);
                        fc2Var.q = new ore(nth.l(f2), 12.0f, null);
                    }
                    this.n7[i].f(-1, !fc2Var.i, true);
                    if (this.E3 != null) {
                        if (!this.W5.c4() && z77.E0(this.W5.k) >= 0 && !kgcVar.todo.others_can_complete) {
                            this.E3.t(rf6.K("TodoCompletedBy", kgcVar.todo.list.size(), ',', Integer.valueOf(z77.C0(kgcVar)), nth.k(zhf.w0, this.W5.d1())), true, true);
                        } else {
                            this.E3.t(rf6.K("TodoCompleted", kgcVar.todo.list.size(), ',', Integer.valueOf(z77.C0(kgcVar))), true, true);
                        }
                    }
                    fc2Var.i = !fc2Var.i;
                    invalidate();
                    return;
                }
                this.f5 = false;
            }
        }
    }

    @Override
    public final void l(rqc rqcVar, boolean z, float f, float f2) {
        ac2 ac2Var = this.Eb;
        if (ac2Var != null) {
            ac2Var.o(this, rqcVar, z, f, f2);
        }
    }

    public final boolean l0() {
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.D == 17) {
            mfc s1 = z77.s1(z77Var.k);
            if (s1 instanceof hgc) {
                return ((hgc) s1).results.has_unread_votes;
            }
        }
        return false;
    }

    public void l1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.l1(android.graphics.Canvas):void");
    }

    public final int l2(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.W4;
            if (i2 < arrayList.size()) {
                p1d p1dVar = ((fc2) arrayList.get(i2)).t;
                if (p1dVar != null && p1dVar.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void l4() {
        z77 z77Var;
        int i;
        boolean z;
        fp9 fp9Var;
        ArrayList arrayList;
        if (this.wd && (z77Var = this.W5) != null) {
            boolean z2 = false;
            if (z77Var.Y1) {
                i = en.f();
            } else {
                i = 0;
            }
            x77 x77Var = this.s3;
            if (x77Var != null && (arrayList = x77Var.f) != null) {
                this.mb = pn.update(i, (View) this, false, this.mb, (ArrayList<w77>) arrayList);
            } else {
                ac2 ac2Var = this.Eb;
                if (ac2Var != null && ac2Var.i()) {
                    z = false;
                } else {
                    z = true;
                }
                this.mb = pn.update(i, this, z, this.mb, this.W5.C2);
            }
            z77 z77Var2 = this.W5;
            if (z77Var2.D == 36 && (fp9Var = z77Var2.z2) != null) {
                ac2 ac2Var2 = this.Eb;
                if (ac2Var2 == null || !ac2Var2.i()) {
                    z2 = true;
                }
                fp9Var.v = z2;
                this.W5.z2.a0(i);
            }
        }
    }

    @Override
    public final void m(long j, long j2) {
        float min;
        int i;
        fac facVar;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.W5.H0 = j;
        RadialProgress2 radialProgress2 = this.T0;
        radialProgress2.n(true, min);
        if (j == j2 && ((this.O != null || ((facVar = this.W5.k) != null && facVar.paid_message_stars > 0)) && hba.B(this.g6).I(this.W5.j1()) && ((i = this.U3) == 1 || (i == 4 && this.P1 == 5)))) {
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

    public final boolean m0(float f, int i) {
        q99 q99Var = this.R;
        if (!q99Var.H) {
            return false;
        }
        float y = getY() + q99Var.c;
        if (y <= f || (y + q99Var.m) - pm.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void m1(Canvas canvas, RectF rectF) {
        float f;
        this.H4.rewind();
        this.H4.addRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.H4);
        vb2 vb2Var = this.X0;
        float alpha = vb2Var.getAlpha();
        if (this.W5.t4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        vb2Var.setAlpha(f * alpha);
        vb2Var.g(canvas);
        vb2Var.setAlpha(alpha);
        canvas.restore();
        Paint j2 = j2("paintChatTimeBackground");
        int alpha2 = j2.getAlpha();
        j2.setAlpha((int) (alpha2 * this.r4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, j2);
        j2.setAlpha(alpha2);
    }

    public final int m2(int i) {
        if (E2() && this.P1 == 3 && getMeasuredWidth() != 0) {
            return pm.M(77.0f) + (getCompactRight() - i);
        }
        return Integer.MAX_VALUE;
    }

    public rsa m3() {
        return rsa.e(this);
    }

    public final void m4(boolean r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.m4(boolean, boolean, boolean):void");
    }

    public final int n0() {
        return le4.I(this.g6).n(getFilename());
    }

    public boolean n1(Canvas canvas) {
        sb2 sb2Var;
        z77 z77Var;
        int i;
        tn l;
        int i2;
        boolean z;
        tn l2;
        File file;
        ts9 v4 = v4();
        if (v4 != null) {
            sb2Var = this.ua;
        } else {
            sb2Var = null;
        }
        vb2 vb2Var = this.X0;
        vb2Var.H1 = sb2Var;
        if (v4 != null && (l2 = vb2Var.l()) != null && (file = l2.K) != null) {
            rt9.b(this.W5.I0().id, file, new pb2(this, (byte) 6));
        }
        z77 z77Var2 = this.W5;
        boolean z2 = false;
        if (z77Var2 != null && z77Var2.R3() && (l = vb2Var.l()) != null && (i2 = l.d[4]) > 0) {
            float l3 = 1.0f - Utilities.l(((i2 - 90) - l.o()) / 500.0f);
            if (l3 > 0.0f) {
                if (l3 < 1.0f) {
                    z = vb2Var.g(canvas);
                } else {
                    z = true;
                }
                vb2Var.X0 = true;
                float alpha = vb2Var.getAlpha();
                vb2Var.setAlpha(l3 * alpha);
                vb2Var.g(canvas);
                vb2Var.setAlpha(alpha);
                vb2Var.X0 = false;
                return z;
            }
        }
        boolean g = vb2Var.g(canvas);
        if (this.P1 == 4 && this.N5 && (z77Var = this.W5) != null && z77.Z4(z77Var.k) && !this.lc && !z77.H3(this.W5.k) && !this.W5.R3() && !this.W5.C5() && !PhotoViewer.N0(this.W5)) {
            tn l4 = vb2Var.l();
            if (l4 != null) {
                CharSequence charSequence = this.W5.z;
                if (charSequence != null && charSequence.length() > 0) {
                    z2 = true;
                }
                z77 z77Var3 = this.W5;
                if (z2) {
                    i = 10;
                } else {
                    i = 30;
                }
                g82.b(this, canvas, this.g6, z77Var3, l4, vb2Var, i);
                return g;
            }
            g82.g(this);
            return g;
        }
        g82.g(this);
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

    public final void n3(z77 z77Var) {
        long j;
        s8d b2;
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
        nmd nmdVar;
        fac facVar;
        boolean z4;
        u77 u77Var;
        iqb O0;
        z77 primaryMessageObject = getPrimaryMessageObject();
        long d1 = z77Var.d1();
        boolean z5 = z77Var.r1;
        int i4 = this.g6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                s8d b22 = gg7.w1(z77Var.K1).b2(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (b22 == null) {
                    replace = null;
                } else {
                    replace = iif.r(b22);
                }
            } else {
                fac facVar2 = z77Var.k;
                if (facVar2.post_author != null) {
                    if (this.q6 && z77Var.d1() == z77.E0(z77Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = z77Var.k.post_author.replace("\n", "");
                    }
                } else {
                    jfc jfcVar = facVar2.fwd_from;
                    if (jfcVar != null) {
                        String str2 = jfcVar.post_author;
                        if (str2 != null) {
                            replace = str2.replace("\n", "");
                        } else if (jfcVar.imported) {
                            int i5 = jfcVar.date;
                            if (i5 == facVar2.date) {
                                replace = rf6.M0(2131748862, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", rf6.D0().B0().format(date), rf6.D0().o0().format(date));
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + rf6.M0(2131748862, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!z77Var.c4() && d1 > 0 && z77Var.k.post && (b2 = gg7.w1(i4).b2(Long.valueOf(d1))) != null) {
                        replace = uv2.m(0, b2.first_name, b2.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (z77.E0(z77Var.k) < j && (O0 = gg7.w1(i4).O0(Long.valueOf(-z77.E0(z77Var.k)))) != null && O0.signature_profiles && (z77Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.W5.D3()) {
            gg7.w1(i4).b2(Long.valueOf(d1));
        }
        boolean I2 = z77Var.I2();
        if (!z77Var.r1 && !z77Var.k.edit_hide) {
            if (this.O != null && (u77Var = this.N) != null && !u77Var.d.isEmpty()) {
                this.Wb = false;
                I2 = ((z77) this.N.d.get(0)).I2();
                if (!((z77) this.N.d.get(0)).k.edit_hide) {
                    int size = this.N.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        z77 z77Var2 = (z77) this.N.d.get(i6);
                        if ((z77Var2.k.flags & 32768) != 0 || z77Var2.m3()) {
                            this.Wb = true;
                            break;
                        }
                    }
                }
            } else {
                if ((z77Var.k.flags & 32768) == 0 && !z77Var.m3()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.Wb = z4;
            }
        } else {
            this.Wb = false;
        }
        z77 z77Var3 = this.W5;
        boolean z6 = this.Wb;
        u77 u77Var2 = this.N;
        if (u77Var2 != null) {
            ArrayList arrayList = u77Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                z77 z77Var4 = (z77) arrayList.get(i7);
                if (z77Var4 != null && (facVar = z77Var4.k) != null) {
                    i = Math.max(i, facVar.edit_date);
                }
            }
        } else {
            i = z77Var.k.edit_date;
        }
        String i42 = i4(z77Var3, z77Var, z6, i);
        if (this.W5.k.video_processing_pending) {
            i42 = rf6.a0(null, null, 2131745375, i42);
        }
        if (replace != null) {
            fac facVar3 = z77Var.k;
            if (facVar3.via_business_bot_id != j) {
                this.ma = of4.r(i42, ", ");
            } else {
                jfc jfcVar2 = facVar3.fwd_from;
                if (jfcVar2 != null && jfcVar2.imported) {
                    this.ma = c50.i(" ", i42);
                } else {
                    this.ma = c50.i(", ", i42);
                }
            }
        } else {
            this.ma = i42;
        }
        mfc s1 = z77.s1(this.W5.k);
        if ((s1 instanceof pfc) && ((pfc) s1).game_outcome != null) {
            mfc s12 = z77.s1(this.W5.k);
            if ((s12 instanceof pfc) && (nmdVar = ((pfc) s12).game_outcome) != null) {
                j5 = nmdVar.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", n2b.S0(j5), "  ", this.ma);
            this.ma = concat;
            f = -0.33f;
            this.ma = n2b.a1(concat, 0.55f, pm.M(-0.33f), 1.05f);
        } else {
            f = -0.33f;
        }
        if (z77.E0(this.W5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            this.ma = TextUtils.concat("⭐️", pm.p0((int) j2, 0), "  ", this.ma);
            fn2[] fn2VarArr = new fn2[1];
            boolean F2 = F2();
            CharSequence charSequence2 = this.ma;
            if (F2) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            this.ma = n2b.g1(false, charSequence2, 0.8f, fn2VarArr, f2, pm.M(f) - (F2 ? 1 : 0), 0.94f);
            if (fn2VarArr[0] != null && F2() && !L2()) {
                fn2VarArr[0].x = 0.9f;
            }
        }
        fac facVar4 = this.W5.k;
        if (facVar4 != null && (i3 = facVar4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.ma = TextUtils.concat(rf6.M0(2131748100, null), ", ", this.ma);
            } else if (i3 == 15724800) {
                this.ma = TextUtils.concat(rf6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.ma);
            } else if (i3 == 7862400) {
                this.ma = TextUtils.concat(rf6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.ma);
            } else if (i3 == 2592000) {
                this.ma = TextUtils.concat(rf6.M0(2131748116, null), ", ", this.ma);
            } else if (i3 == 1209600) {
                this.ma = TextUtils.concat(rf6.M0(2131748132, null), ", ", this.ma);
            } else if (i3 == 604800) {
                this.ma = TextUtils.concat(rf6.M0(2131748101, null), ", ", this.ma);
            } else if (i3 == 86400) {
                this.ma = TextUtils.concat(rf6.M0(2131748131, null), ", ", this.ma);
            } else {
                this.ma = TextUtils.concat(rf6.a0(null, null, 2131748102, Integer.valueOf(i3)), ", ", this.ma);
            }
        }
        TextPaint textPaint = ave.N2;
        CharSequence charSequence3 = this.ma;
        if (charSequence3 == null) {
            length = 0;
        } else {
            length = charSequence3.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence3, 0, length));
        this.ia = ceil;
        this.ja = ceil;
        z77 z77Var5 = this.W5;
        if ((z77Var5.r1 && z77Var5.k.date == 2147483646) || z77Var5.w1) {
            this.ia = ceil - pm.M(8.0f);
        }
        ac2 ac2Var = this.Eb;
        if (ac2Var != null && ac2Var.M() == 9) {
            z = true;
        } else {
            z = false;
        }
        fac facVar5 = z77Var.k;
        if ((facVar5.flags & 1024) != 0 && !z) {
            this.Ra = rf6.S(null, Math.max(1, facVar5.views));
            this.Qa = (int) Math.ceil(ave.N2.measureText(S2));
            this.ia = (int) (this.Qa + (((ave.N2.getTextSize() - pm.M(2.0f)) * ave.G3.getIntrinsicWidth()) / ave.G3.getIntrinsicHeight()) + pm.M(10.0f) + this.ia);
        }
        if (z77Var.D == 20) {
            rf6 D0 = rf6.D0();
            mfc mfcVar = z77Var.k.media;
            String a0 = rf6.a0(null, null, 2131746943, D0.p(mfcVar.total_amount, mfcVar.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.La = a0;
            this.Ka = (int) Math.ceil(ave.p2.measureText(a0));
        }
        if (this.l6 && this.q6 && ((!this.u6 || this.s6) && I2 && !E2())) {
            this.Ua = rf6.S(null, getRepliesCount());
            this.Ta = (int) Math.ceil(ave.N2.measureText(S));
            this.ia = (int) (this.Ta + (((ave.N2.getTextSize() - pm.M(2.0f)) * ave.K3.getIntrinsicWidth()) / ave.K3.getIntrinsicHeight()) + pm.M(10.0f) + this.ia);
        } else {
            this.Ua = null;
        }
        if (this.w6) {
            this.ia = dd8.v(3.0f, ave.O3.getIntrinsicWidth(), this.ia);
        }
        if (z77Var.r1) {
            if (z77Var.A4()) {
                this.ia = pm.M(18.0f) + this.ia;
            } else if (z77Var.B4() && z77Var.k.peer_id.channel_id != j && !z77Var.N4()) {
                this.ia = pm.M(18.0f) + this.ia;
            }
        }
        if (this.W5.e6()) {
            this.R.getClass();
        }
        alb effect = getEffect();
        long j6 = this.m0;
        if (effect != null) {
            j3 = effect.id;
        } else {
            j3 = j;
        }
        if (j6 != j3) {
            if (this.p0 == null) {
                ac2 ac2Var2 = this.Eb;
                if (ac2Var2 != null && ac2Var2.i()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.p0 = new cn(pm.M(14.0f), 23, this, z3);
            }
            if (this.n0 == this.W5.j1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.p0.g(wx3.g(effect.emoticon), z2);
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
            this.ia = pm.M(18.0f) + this.ia;
        }
        if (replace != null) {
            int i8 = this.d7;
            if (i8 == 0) {
                i8 = pm.M(1000.0f);
                this.d7 = i8;
            }
            int i9 = i8 - this.ia;
            if (E2() && (i9 = Math.min(i9, Math.min(pm.M(72.0f), (getCompactContentWidth() - this.ia) - pm.M(160.0f)))) < pm.M(40.0f)) {
                int indexOf = TextUtils.indexOf(this.ma, c50.i(", ", i42));
                if (indexOf >= 0) {
                    int ceil2 = (int) Math.ceil(ave.N2.measureText(", "));
                    this.ma = new SpannableStringBuilder(this.ma).delete(indexOf, indexOf + 2);
                    this.ja -= ceil2;
                    this.ia -= ceil2;
                }
                i9 = 0;
            }
            if (z77Var.c4()) {
                if (z77Var.D == 5) {
                    M = pm.M(20.0f);
                } else {
                    M = pm.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = wx3.m(replace, ave.N2.getFontMetricsInt(), false, null, 0);
            int ceil3 = (int) Math.ceil(ave.N2.measureText(m, 0, m.length()));
            this.la = Math.min(ceil3, i9);
            if (ceil3 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, ave.N2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil3;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (z77Var.k.via_business_bot_id != j) {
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
        z77 z77Var = this.W5;
        int i9 = z77Var.D;
        float f5 = 0.0f;
        nc2 nc2Var = this.Vb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.P1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.V1) {
                int i11 = this.V6;
                if (!z77Var.c4()) {
                    f7 = 17.0f;
                }
                this.y3 = pm.M(f7) + i11 + this.x3;
                int i12 = this.y0 - this.A3;
                if (this.L) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - pm.M(f6)) - this.Z1) - pm.M(17.0f);
                if (this.F7 && this.m9 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.z3 = pm.V1(M, pm.M(9.0f) + this.Gb, o3());
            } else {
                if (this.lc) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.W5.c4()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.y3 = pm.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.V6;
                    if (!z77Var.c4() && !this.I6 && !this.M) {
                        f7 = 17.0f;
                    }
                    this.y3 = pm.M(f7) + i13 + this.x3;
                }
                int i14 = this.y0 - this.A3;
                if (this.L) {
                    f6 = 9.0f;
                }
                int M3 = i14 - pm.M(f6);
                if (this.F7 && this.m9 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                q99 q99Var = this.R;
                if (!q99Var.p) {
                    i6 = q99Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.z3 = pm.V1(M, pm.M(9.0f) + this.Gb, o3());
            }
        } else {
            if (nc2Var.g0) {
                f2 = nc2Var.n0;
                f3 = nc2Var.o0;
                f = nc2Var.q0;
            } else {
                vb2 vb2Var = this.X0;
                float f8 = vb2Var.O0;
                float f9 = vb2Var.P0;
                f = vb2Var.R0;
                f2 = f8;
                f3 = f9;
            }
            this.y3 = f2 + pm.M(5.0f) + this.x3;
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
            M = f3 + f + pm.M(6.0f);
            float M4 = f + pm.M(6.0f);
            x77 x77Var = this.s3;
            if (x77Var == null) {
                i = 0;
            } else {
                i = -x77Var.b();
            }
            this.z3 = pm.V1(M4, i - pm.M(4.0f), o3()) + f3;
            z = false;
        }
        this.y3 += getExtraTextX();
        z77 z77Var2 = this.W5;
        if (z77Var2 != null && (i2 = z77Var2.D) != 0 && i2 != 24 && !z77Var2.J3() && !this.W5.E4()) {
            if (z && r2()) {
                this.z3 -= (1.0f - o3()) * (pm.M(16.0f) + this.v0.r);
            }
            if (z) {
                jc2 jc2Var = this.v0;
                if (jc2Var != null) {
                    i4 = jc2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = pm.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            x77 x77Var2 = this.s3;
            if (x77Var2 != null) {
                i10 = pm.M(4.0f) + x77Var2.c(nc2Var);
            }
            this.u0 = (int) ((f10 + pm.Y1(o3(), i10, pm.M(6.0f))) - nc2Var.k0);
        }
        z77 z77Var3 = this.W5;
        if (z77Var3 != null && z77Var3.D == 17) {
            float f11 = this.z3;
            mc2 mc2Var = this.A2;
            if (mc2Var != null) {
                f5 = mc2Var.q;
            }
            this.z3 = f11 + f5;
        }
    }

    @Override
    public final boolean o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.o():boolean");
    }

    public final void o0(Bitmap bitmap, boolean z) {
        boolean Z4 = z77.Z4(this.W5.k);
        vb2 vb2Var = this.X0;
        if (Z4) {
            if (MediaController.x().H(this.W5)) {
                vb2Var.x0 = false;
                vb2Var.v0();
                return;
            }
            vb2Var.x0 = true;
            vb2Var.u0(false);
            return;
        }
        if (z) {
            z77 z77Var = MediaController.x().y0;
            if (z77Var != null && z77Var.u4()) {
                z = false;
            } else {
                z = true;
            }
        }
        vb2Var.x0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            vb2Var.c0 = null;
            vb2Var.e0 = null;
            vb2Var.f0 = null;
            vb2Var.g0 = null;
            vb2Var.d1.setShader(null);
            vb2Var.s0(bitmapDrawable);
            vb2Var.p1 = true;
            vb2Var.l1 = 0.0f;
            vb2Var.w0(vb2Var.q0);
        }
        if (z) {
            vb2Var.u0(false);
        } else {
            vb2Var.v0();
        }
    }

    public final void o1(Canvas canvas) {
        if (this.J8 && this.I8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                p1(canvas);
            } catch (Throwable th) {
                qe4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.J8 = false;
                long j = this.W5.I0().id;
                ek8.b.remove(Long.valueOf(j));
                ek8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.Eb != null) {
                    pm.h3(new pb2(this, (byte) 9));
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
        nc2 nc2Var = this.Vb;
        boolean z = nc2Var.I1;
        boolean z2 = this.z1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return pm.V1(f2, f, nc2Var.N1);
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        hc2 hc2Var;
        float f;
        Integer num;
        float f2;
        wm8 wm8Var;
        wm8 wm8Var2;
        ce0 ce0Var;
        super.onAttachedToWindow();
        r7g r7gVar = this.vd;
        if (r7gVar != null) {
            r7gVar.a();
            this.vd = null;
        }
        r7g r7gVar2 = new r7g(ws7.f(this.g6), this);
        r7gVar2.b(ws7.G0);
        r7gVar2.d(ws7.o1);
        r7gVar2.d(ws7.n1);
        r7gVar2.d(ws7.r4);
        r7gVar2.d(ws7.Z2);
        this.vd = r7gVar2;
        z77 z77Var = this.W5;
        if (z77Var != null) {
            z77Var.k1 = false;
            fp9 fp9Var = z77Var.z2;
            if (fp9Var != null) {
                fp9Var.b(this);
            }
        }
        fp9 fp9Var2 = this.Vb.M0;
        if (fp9Var2 != null) {
            fp9Var2.b(this);
        }
        mo6 mo6Var = this.o3;
        if (mo6Var != null && (ce0Var = (ce0) mo6Var.d) != null) {
            ce0Var.e();
        }
        mc2 mc2Var = this.A2;
        if (mc2Var != null && (wm8Var2 = mc2Var.m) != null) {
            wm8Var2.a();
        }
        mc2 mc2Var2 = this.A2;
        if (mc2Var2 != null && (wm8Var = mc2Var2.n) != null) {
            wm8Var.a();
        }
        ArrayList arrayList = this.W4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fc2) obj).a();
        }
        z77 z77Var2 = this.X5;
        if (z77Var2 != null) {
            z77Var2.k1 = false;
            hc2Var = this;
            hc2Var.N3(z77Var2, this.Y5, this.a6, this.Z5, this.b6, this.c6);
            hc2Var.X5 = null;
            hc2Var.Y5 = null;
        } else {
            hc2Var = this;
        }
        CheckBoxBase checkBoxBase = hc2Var.p1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = hc2Var.o1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        d5f d5fVar = hc2Var.i0;
        if (d5fVar != null) {
            d5fVar.a();
        }
        CheckBoxBase checkBoxBase3 = hc2Var.X7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (hc2Var.n7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = hc2Var.n7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        hc2Var.R0 = true;
        float f3 = 0.0f;
        hc2Var.ze = 0.0f;
        hc2Var.ye = 0.0f;
        hc2Var.u1 = 0;
        hc2Var.A4();
        vb2 vb2Var = hc2Var.I7;
        vb2Var.n0((View) hc2Var.getParent());
        vb2Var.H();
        bc2 bc2Var = hc2Var.cd;
        if (bc2Var != null) {
            bc2Var.b.H();
        }
        bc2 bc2Var2 = hc2Var.dd;
        if (bc2Var2 != null) {
            bc2Var2.b.H();
        }
        hc2Var.K();
        z77 z77Var3 = hc2Var.W5;
        if (z77Var3 != null) {
            hc2Var.setAvatar(z77Var3);
        }
        byte b = hc2Var.P1;
        if (b == 4 && hc2Var.N5) {
            boolean H = MediaController.x().H(hc2Var.W5);
            hc2Var.I1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            hc2Var.K1 = f2;
            hc2Var.J1 = (byte) 0;
        } else {
            hc2Var.I1 = false;
            hc2Var.K1 = 0.0f;
            if ((b == 4 || b == 2) && hc2Var.E1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            hc2Var.H1 = f;
        }
        if (hc2Var.getDelegate() != null && hc2Var.getDelegate().j2() != null) {
            bte j2 = hc2Var.getDelegate().j2();
            j2.getClass();
            if (hc2Var.getMessageObject() != null && hc2Var.getMessageObject().j1() == j2.w) {
                j2.W = hc2Var;
            }
        }
        if (hc2Var.P1 == 5) {
            boolean H2 = MediaController.x().H(hc2Var.W5);
            ob2 K1 = hc2Var.K1();
            if (H2) {
                f3 = 1.0f;
            }
            K1.h = f3;
        }
        q99 q99Var = hc2Var.R;
        ArrayList arrayList2 = q99Var.s;
        q99Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((n99) arrayList2.get(i3)).a();
        }
        k44 k44Var = hc2Var.ac;
        if (k44Var != null) {
            k44Var.a();
        }
        yg5 yg5Var = hc2Var.d6;
        if (yg5Var != null) {
            ArrayList arrayList3 = yg5Var.c;
            if (!yg5Var.C) {
                yg5Var.C = true;
                rsa rsaVar = yg5Var.l;
                if (rsaVar != null) {
                    rsaVar.b(yg5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    xg5 xg5Var = (xg5) arrayList3.get(i4);
                    if (!xg5Var.R) {
                        xg5Var.R = true;
                        xg5Var.f.H();
                    }
                }
            }
        }
        hc2Var.q4();
        z77 z77Var4 = hc2Var.W5;
        if (z77Var4 != null && z77Var4.D == 20 && hc2Var.Ja != null) {
            hc2Var.invalidate();
        }
        cn cnVar = hc2Var.cb;
        if (cnVar != null) {
            cnVar.a();
        }
        cn cnVar2 = hc2Var.db;
        if (cnVar2 != null) {
            cnVar2.a();
        }
        rsa rsaVar2 = hc2Var.Ca;
        if (rsaVar2 != null) {
            if (rsaVar2.i) {
                rsa m3 = hc2Var.m3();
                hc2Var.Ca = m3;
                Integer num2 = hc2Var.Da;
                if (num2 != null) {
                    m3.k.put(hc2Var, num2);
                }
            } else {
                rsaVar2.a(hc2Var);
            }
        } else {
            z77 z77Var5 = hc2Var.W5;
            if (z77Var5 != null && z77Var5.E2()) {
                rsa m32 = hc2Var.m3();
                hc2Var.Ca = m32;
                if (m32 != null && (num = hc2Var.Da) != null) {
                    m32.k.put(hc2Var, num);
                }
            }
        }
        jk1 jk1Var = hc2Var.s;
        if (jk1Var != null) {
            ArrayList arrayList4 = jk1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((ik1) arrayList4.get(i5)).a();
            }
        }
        l6b l6bVar = hc2Var.i1;
        if (l6bVar != null) {
            for (int i6 = 0; i6 < l6bVar.b; i6++) {
                l6bVar.c[i6].b(hc2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        lc2 lc2Var;
        ce0 ce0Var;
        jy2 jy2Var;
        wm8 wm8Var;
        wm8 wm8Var2;
        super.onDetachedFromWindow();
        g82.g(this);
        J1();
        r7g r7gVar = this.vd;
        if (r7gVar != null) {
            r7gVar.a();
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
        mc2 mc2Var = this.A2;
        if (mc2Var != null && (wm8Var2 = mc2Var.m) != null) {
            wm8Var2.b.J();
            wm8Var2.y.e();
        }
        mc2 mc2Var2 = this.A2;
        if (mc2Var2 != null && (wm8Var = mc2Var2.n) != null) {
            wm8Var.b.J();
            wm8Var.y.e();
        }
        mc2 mc2Var3 = this.A2;
        if (mc2Var3 != null && (jy2Var = mc2Var3.j) != null) {
            jy2Var.b();
            this.A2.j = null;
        }
        fp9 fp9Var = this.W5.z2;
        if (fp9Var != null) {
            fp9Var.f(this);
        }
        nc2 nc2Var = this.Vb;
        fp9 fp9Var2 = nc2Var.M0;
        if (fp9Var2 != null) {
            fp9Var2.f(this);
        }
        ArrayList arrayList = this.W4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fc2) obj).b();
        }
        mo6 mo6Var = this.o3;
        if (mo6Var != null && (ce0Var = (ce0) mo6Var.d) != null) {
            ce0Var.f();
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
        yg5 yg5Var = this.d6;
        if (yg5Var != null) {
            yg5Var.f();
        }
        this.I7.J();
        bc2 bc2Var = this.cd;
        if (bc2Var != null) {
            bc2Var.b.J();
        }
        bc2 bc2Var2 = this.dd;
        if (bc2Var2 != null) {
            bc2Var2.b.J();
        }
        d5f d5fVar = this.i0;
        if (d5fVar != null) {
            d5fVar.b();
        }
        K();
        if (this.M3 && (lc2Var = this.w0) != null && lc2Var.a != null && ((o6g) lc2Var.f) != null) {
            sq5 z = sq5.z();
            String str = this.w0.a;
            if (str != null) {
                z.A.remove(str);
            }
            this.M3 = false;
        }
        l6b l6bVar = this.i1;
        if (l6bVar != null) {
            l6bVar.a(this);
        }
        ls3.q(this.g6).v(this);
        if (getDelegate() != null && getDelegate().j2() != null) {
            bte j2 = getDelegate().j2();
            j2.getClass();
            if (getMessageObject() != null && getMessageObject().j1() == j2.w) {
                j2.W = null;
            }
        }
        nc2Var.w0 = false;
        if (MediaController.x().H(this.W5)) {
            m60 m60Var = ave.X4;
            if (m60Var == null) {
                m60Var = new m60();
                ave.X4 = m60Var;
            }
            m60Var.i = null;
        }
        ValueAnimator valueAnimator = this.hc;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.hc.cancel();
        }
        this.R.p();
        this.gc = false;
        k44 k44Var = this.ac;
        if (k44Var != null) {
            k44Var.g();
        }
        cn cnVar = this.cb;
        if (cnVar != null) {
            cnVar.b();
        }
        cn cnVar2 = this.db;
        if (cnVar2 != null) {
            cnVar2.b();
        }
        rsa rsaVar = this.Ca;
        if (rsaVar != null) {
            rsaVar.b(this);
        }
        jk1 jk1Var = this.s;
        if (jk1Var != null) {
            ArrayList arrayList2 = jk1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                ik1 ik1Var = (ik1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = ik1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].J();
                        i4++;
                    }
                }
            }
        }
        sh2.e().h(this.Ad);
    }

    @Override
    public void onDraw(Canvas canvas) {
        f1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        fq9 C4 = C4();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        hc2 hc2Var;
        int i3;
        z77 z77Var = this.W5;
        boolean z = true;
        if (z77Var != null && (z77Var.J() || this.b4 != pm.q.y)) {
            this.F0 = true;
            z77 z77Var2 = this.W5;
            this.W5 = null;
            hc2Var = this;
            hc2Var.O3(z77Var2, this.N, this.I, this.H, this.J);
            hc2Var.F0 = false;
        } else {
            hc2Var = this;
        }
        hc2Var.y4();
        int M = (((((hc2Var.c0 + hc2Var.j0) + hc2Var.l0) + hc2Var.y0) + hc2Var.A0) + hc2Var.h0) - pm.M(hc2Var.getCompactReactionsTrimDp());
        fv1 draftMessageMeasureController = hc2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null) {
            z77 z77Var3 = hc2Var.W5;
            int compactMessageSpacing = hc2Var.getCompactMessageSpacing();
            if (draftMessageMeasureController.a(z77Var3)) {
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
                hc2Var.Dd = Math.max(0, i3 - M);
                hc2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
            }
        }
        i3 = M;
        hc2Var.Dd = Math.max(0, i3 - M);
        hc2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.S6) {
            z77 z77Var = this.W5;
            if (z77Var != null && (charSequence2 = z77Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.W5.v);
                return;
            }
            z77 z77Var2 = this.W5;
            if (z77Var2 != null && (charSequence = z77Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.W5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.p1(android.graphics.Canvas):void");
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
        iqb iqbVar;
        if (this.W5 != null) {
            int i = this.g6;
            gg7 w1 = gg7.w1(i);
            jfc jfcVar = this.W5.k.fwd_from;
            long e = zhf.h(i).e();
            if (jfcVar != null && (jfcVar.from_id instanceof snc) && (z77.E0(this.W5.k) == e || z77.E0(this.W5.k) == 1271266957)) {
                this.Wa = gg7.w1(i).O0(Long.valueOf(jfcVar.from_id.channel_id));
                return;
            }
            if (jfcVar != null) {
                if (z77.E0(this.W5.k) == 489000) {
                    long n = nth.n(jfcVar.from_id);
                    if (n >= 0) {
                        this.Va = w1.b2(Long.valueOf(n));
                        return;
                    } else {
                        this.Wa = w1.O0(Long.valueOf(-n));
                        return;
                    }
                }
                bnc bncVar = jfcVar.saved_from_peer;
                if (bncVar != null) {
                    long j = bncVar.user_id;
                    if (j != 0) {
                        if (!this.n6) {
                            bnc bncVar2 = jfcVar.from_id;
                            if (bncVar2 instanceof wnc) {
                                this.Va = w1.b2(Long.valueOf(bncVar2.user_id));
                                return;
                            }
                        }
                        this.Va = w1.b2(Long.valueOf(j));
                        return;
                    } else if (bncVar.channel_id != 0) {
                        if (this.W5.x4()) {
                            bnc bncVar3 = jfcVar.from_id;
                            if (bncVar3 instanceof wnc) {
                                this.Va = w1.b2(Long.valueOf(bncVar3.user_id));
                                return;
                            }
                        }
                        this.Wa = w1.O0(Long.valueOf(jfcVar.saved_from_peer.channel_id));
                        return;
                    } else {
                        long j2 = bncVar.chat_id;
                        if (j2 != 0) {
                            bnc bncVar4 = jfcVar.from_id;
                            if (bncVar4 instanceof wnc) {
                                this.Va = w1.b2(Long.valueOf(bncVar4.user_id));
                                return;
                            } else {
                                this.Wa = w1.O0(Long.valueOf(j2));
                                return;
                            }
                        }
                        return;
                    }
                } else if ((jfcVar.from_id instanceof wnc) && (jfcVar.imported || z77.E0(this.W5.k) == e)) {
                    this.Va = w1.b2(Long.valueOf(jfcVar.from_id.user_id));
                    return;
                }
            }
            if (jfcVar != null && !TextUtils.isEmpty(jfcVar.saved_from_name) && (jfcVar.imported || z77.E0(this.W5.k) == e)) {
                s8d s8dVar = new s8d();
                this.Va = s8dVar;
                s8dVar.first_name = jfcVar.saved_from_name;
            } else if (jfcVar != null && !TextUtils.isEmpty(jfcVar.from_name) && (jfcVar.imported || z77.E0(this.W5.k) == e)) {
                s8d s8dVar2 = new s8d();
                this.Va = s8dVar2;
                s8dVar2.first_name = jfcVar.from_name;
            } else {
                long E0 = z77.E0(this.W5.k);
                long d1 = this.W5.d1();
                iqb iqbVar2 = null;
                if (nth.y(d1)) {
                    iqbVar = w1.O0(Long.valueOf(-d1));
                } else {
                    iqbVar = null;
                }
                if (nth.y(E0)) {
                    iqbVar2 = w1.O0(Long.valueOf(-E0));
                }
                if (nth.B(z77.E0(this.W5.k))) {
                    if (this.W5.c4()) {
                        this.Va = zhf.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat c1 = w1.c1(Integer.valueOf((int) (z77.E0(this.W5.k) & 4294967295L)));
                    if (c1 != null) {
                        this.Va = w1.b2(Long.valueOf(c1.user_id));
                    }
                } else if (nth.D(d1) && (!this.W5.k.post || (iqbVar != null && iqbVar.signature_profiles))) {
                    this.Va = w1.b2(Long.valueOf(d1));
                } else if (this.W5.k.post && iqbVar2 != null && !iqbVar2.signature_profiles) {
                    this.Wa = iqbVar2;
                } else if (nth.y(d1)) {
                    this.Wa = iqbVar;
                } else {
                    fac facVar = this.W5.k;
                    if (facVar.post) {
                        this.Wa = w1.O0(Long.valueOf(facVar.peer_id.channel_id));
                    }
                }
            }
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        hc2 hc2Var;
        ArrayList arrayList;
        ac2 ac2Var = this.Eb;
        int i2 = 0;
        if (ac2Var != null && ac2Var.d2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                E0(false);
                return true;
            } else if (this.W5.D == 16) {
                this.Eb.X1(this, this.Y3, this.Z3);
                return true;
            } else {
                D0();
                return true;
            }
        }
        if (i == 2131296267) {
            F0();
        } else if (i == 2131296264) {
            ac2 ac2Var2 = this.Eb;
            if (ac2Var2 != null) {
                if (this.W5.D == 16) {
                    ac2Var2.w(this, 0.0f, 0.0f);
                } else {
                    ac2Var2.X1(this, this.Y3, this.Z3);
                }
            }
        } else {
            if (i == 2131296265) {
                ac2 ac2Var3 = this.Eb;
                if (ac2Var3 != null) {
                    iqb iqbVar = this.gb;
                    if (iqbVar != null) {
                        hc2Var = this;
                        ac2Var3.c0(hc2Var, iqbVar, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                    } else {
                        hc2Var = this;
                        s8d s8dVar = hc2Var.eb;
                        if (s8dVar != null) {
                            ac2Var3.Q1(hc2Var, s8dVar, hc2Var.k1, hc2Var.l1);
                        } else if (hc2Var.hb != null) {
                            ac2Var3.U0(hc2Var);
                        }
                    }
                }
            } else {
                hc2Var = this;
                if (i == 2131296270) {
                    ac2 ac2Var4 = hc2Var.Eb;
                    if (ac2Var4 != null) {
                        ac2Var4.D(hc2Var);
                    }
                } else if (i == 2131296263 && hc2Var.Eb != null && (arrayList = hc2Var.W5.C2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        w77 w77Var = (w77) obj;
                        if (w77Var.R) {
                            hc2Var.Eb.n1(w77Var);
                            break;
                        }
                    }
                }
            }
            if ((!z77.f5(hc2Var.W5.k) || hc2Var.W5.u4() || (hc2Var.W5.W3() && MediaController.x().H(hc2Var.W5))) && hc2Var.L4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        hc2Var = this;
        if (!z77.f5(hc2Var.W5.k)) {
        }
        return true;
    }

    public final int q0(z77 z77Var, u77 u77Var, boolean z) {
        u77 u77Var2 = u77Var;
        vb2 vb2Var = this.X0;
        vb2Var.s0 = true;
        vb2 vb2Var2 = this.I7;
        vb2Var2.s0 = true;
        ImageReceiver imageReceiver = this.b8;
        imageReceiver.s0 = true;
        ImageReceiver imageReceiver2 = this.N7;
        imageReceiver2.s0 = true;
        int i = 0;
        if (u77Var2 != null) {
            ArrayList arrayList = u77Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != u77Var2.f.size()) {
                    u77Var2.a();
                }
                this.we = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    z77 z77Var2 = (z77) arrayList.get(i);
                    r77 e = u77Var2.e(z77Var2);
                    if (e != null && (e.l & 1) != 0) {
                        N3(z77Var2, u77Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.v3)) {
                            n4();
                            this.we = (int) (i2 + this.z3);
                            this.xe = this.s3;
                        }
                        i2 = this.y0 + this.A0 + i2;
                    }
                    i++;
                    u77Var2 = u77Var;
                }
                return i2;
            }
        }
        N3(z77Var, u77Var, false, false, false, false);
        vb2Var.s0 = false;
        vb2Var2.s0 = false;
        imageReceiver.s0 = false;
        imageReceiver2.s0 = false;
        n4();
        return this.y0 + this.A0;
    }

    public final void q1(Canvas canvas, int i) {
        int i2;
        x77 x77Var;
        z77 z77Var;
        ac2 ac2Var = this.Eb;
        int i3 = 0;
        if (ac2Var != null) {
            if (!ac2Var.j1(this, 1)) {
                this.G4 = null;
                ArrayList arrayList = this.F4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.F4.size(); i4++) {
                        dc2 dc2Var = (dc2) this.F4.get(i4);
                        if (!dc2Var.a.d()) {
                            dc2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle Y = this.Eb.Y(this);
                if (Y != this.G4) {
                    this.G4 = Y;
                    ge6 ge6Var = this.E4;
                    if (ge6Var != null) {
                        ge6Var.a();
                        this.E4 = null;
                    }
                    ge6 ge6Var2 = new ge6();
                    this.E4 = ge6Var2;
                    ge6Var2.D = true;
                    q96 q96Var = new q96(true);
                    this.E4.l(q96Var);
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
                    if (this.G4 != null && !M1(obj, q96Var, this.s2, -2) && (((x77Var = this.s3) == null || !N1(obj, q96Var, x77Var.f)) && (z77Var = this.W5) != null)) {
                        N1(obj, q96Var, z77Var.C2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.F4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            z77 z77Var2 = this.W5;
            if (z77Var2 != null && z77Var2.c4()) {
                i2 = ave.xc;
            } else {
                i2 = ave.we;
            }
            int u0 = ave.u0(i2, this.Dc);
            while (i3 < this.F4.size()) {
                dc2 dc2Var2 = (dc2) this.F4.get(i3);
                if (dc2Var2.b == i) {
                    ge6 ge6Var3 = dc2Var2.a;
                    ge6Var3.g(ave.q1(0.85f, u0), ave.q1(2.0f, u0), ave.q1(3.5f, u0), ave.q1(6.0f, u0));
                    ge6Var3.draw(canvas);
                    invalidate();
                    if (ge6Var3.c()) {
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
            z77 z77Var = this.W5;
            if (z77Var.D != 27 && !z77Var.E4() && !p2()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean q3() {
        z77 z77Var;
        if (!E2()) {
            if (!this.l6 || this.o6 || ((this.N6 && !this.r6) || (z77Var = this.W5) == null || z77Var.c4() || !this.W5.A5())) {
                z77 z77Var2 = this.W5;
                if (z77Var2 == null || z77.E0(z77Var2.k) != 489000) {
                    z77 z77Var3 = this.W5;
                    if (z77Var3 != null) {
                        if (z77Var3.m2 || z77Var3.k.guestchat_via_from != null) {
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
            Activity X = pm.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                k44 k44Var = new k44(window, new sb2(this));
                this.ac = k44Var;
                if (this.R0) {
                    k44Var.a();
                }
            }
        }
        k44 k44Var2 = this.ac;
        if (k44Var2 != null) {
            k44Var2.j();
        }
    }

    public final void r0(hc2 hc2Var) {
        if (hc2Var == null) {
            return;
        }
        hc2Var.l6 = this.l6;
        hc2Var.y6 = this.y6;
        hc2Var.n6 = this.n6;
        hc2Var.o6 = this.o6;
        hc2Var.p6 = this.p6;
        hc2Var.q6 = this.q6;
        hc2Var.r6 = this.r6;
        hc2Var.s6 = this.s6;
        hc2Var.t6 = this.t6;
        hc2Var.u6 = this.u6;
        hc2Var.v6 = this.v6;
        hc2Var.w6 = this.w6;
        hc2Var.z6 = this.z6;
        hc2Var.A6 = this.A6;
        hc2Var.B6 = this.B6;
        hc2Var.e7 = this.e7;
        hc2Var.f7 = this.f7;
        hc2Var.g7 = this.g7;
        hc2Var.h7 = this.h7;
        hc2Var.i7 = this.i7;
    }

    public final void r1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.r1(android.graphics.Canvas):void");
    }

    public final boolean r2() {
        jc2 jc2Var = this.v0;
        if (jc2Var != null && jc2Var.b) {
            return true;
        }
        return false;
    }

    public final void r3(Canvas canvas) {
        gc2 gc2Var = this.Q6;
        if (gc2Var != null && this.ha != null) {
            gc2Var.e.set(-pm.M(4.0f), -pm.M(4.0f), pm.M(4.0f) + this.ia, pm.M(6.0f) + this.ha.getHeight());
            gc2 gc2Var2 = this.Q6;
            RectF rectF = gc2Var2.e;
            Matrix matrix = gc2Var2.j;
            canvas.getMatrix(matrix);
            matrix.mapRect(rectF);
        }
    }

    public final void r4(z77 z77Var) {
        boolean z;
        boolean z2;
        String D;
        int i = 0;
        this.J8 = false;
        if (z77Var.D == 9 && this.P1 == 1 && !this.R1 && this.N == null && this.O == null) {
            TLRPC.Document I0 = z77Var.I0();
            int i2 = this.g6;
            uq3 uq3Var = ek8.a;
            if (!gg7.w1(i2).r4.M0.f && I0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(I0.mime_type) || ((D = le4.D(I0)) != null && D.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = I0.size;
                    if (j > 0 && j <= 2097152 && !ek8.c.containsKey(Long.valueOf(I0.id))) {
                        if (this.I8 == null) {
                            this.I8 = new ck8();
                        }
                        this.P8 = this.j7 - pm.M(11.0f);
                        zj8 zj8Var = (zj8) ek8.b.get(Long.valueOf(I0.id));
                        if (zj8Var != null) {
                            try {
                                this.N8 = this.I8.f(zj8Var, this.P8);
                                z = true;
                            } catch (Throwable th) {
                                qe4.g(th, true);
                                long j2 = I0.id;
                                ek8.b.remove(Long.valueOf(j2));
                                ek8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.P8;
                            Paint paint = ck8.B;
                            this.N8 = Math.round((i3 * 7.0f) / 5.0f);
                            ek8.b(this.g6, z77Var, new sa2(this, z77Var, (byte) 5));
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
                            i = pm.M(6.0f);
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

    public final void s0(hc2 hc2Var) {
        rsa rsaVar;
        if (hc2Var != null && (rsaVar = hc2Var.Ca) != null) {
            int i = (Integer) rsaVar.k.get(hc2Var);
            if (i == null) {
                i = 0;
            }
            this.Da = i;
            rsa rsaVar2 = this.Ca;
            if (rsaVar2 != null) {
                rsaVar2.k.put(this, i);
            }
        }
    }

    public void s1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.lc;
        float f2 = 1.0f;
        q99 q99Var = this.R;
        if (z2) {
            q99Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.b5 && w2()) {
            if (q99Var.a > 0.0f) {
                T3();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (q99Var.a > 0.0f ? 1 : (q99Var.a == 0.0f ? 0 : -1));
            nc2 nc2Var = this.Vb;
            if (i <= 0 && nc2Var.x0 && this.O == null && !this.lc) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + nc2Var.j0);
                q99Var.A = 0.0f;
                q99Var.B = false;
                if (nc2Var.h) {
                    f2 = nc2Var.N1;
                }
                q99Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                q99Var.A = 0.0f;
                q99Var.B = false;
                if (nc2Var.h) {
                    f2 = nc2Var.N1;
                }
                q99Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final boolean s2() {
        wue wueVar = this.Dc;
        if (wueVar != null) {
            return wueVar.g();
        }
        return ave.X.e();
    }

    public final q96 s3() {
        q96 q96Var;
        ArrayList arrayList = this.C4;
        if (!arrayList.isEmpty()) {
            q96Var = (q96) arrayList.get(0);
            arrayList.remove(0);
        } else {
            q96Var = new q96(true);
        }
        q96Var.reset();
        this.D4.add(q96Var);
        return q96Var;
    }

    public final void s4() {
        boolean z;
        String l0;
        double d;
        double d2;
        double d3;
        wm8 wm8Var;
        wm8 wm8Var2;
        z77 z77Var = this.W5;
        if (z77Var != null) {
            yb2 yb2Var = this.Cc;
            if (yb2Var != null && yb2Var.rewindCount != 0 && yb2Var.rewindByBackSeek) {
                z77Var.b0 = yb2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.W5.g4()) {
                mc2 mc2Var = this.A2;
                if (mc2Var != null && (wm8Var2 = mc2Var.m) != null) {
                    wm8Var2.p(true);
                }
                mc2 mc2Var2 = this.A2;
                if (mc2Var2 != null && (wm8Var = mc2Var2.n) != null) {
                    wm8Var.p(true);
                }
            }
            byte b = this.P1;
            wb2 wb2Var = this.J4;
            int i = 0;
            double d4 = 0.0d;
            if (b == 4) {
                if (wb2Var != null) {
                    wb2Var.a();
                }
                if (this.D3 != null) {
                    if (!PhotoViewer.N0(this.W5)) {
                        if (MediaController.x().z0 == this.W5) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                tn l = this.X0.l();
                if (l != null) {
                    z77 z77Var2 = this.W5;
                    int i2 = l.d[4] / 1000;
                    z77Var2.j0 = i2;
                    d3 = i2;
                    fac facVar = z77Var2.k;
                    if (facVar.ttl > 0 && facVar.destroyTime == 0 && !z77Var2.C5() && z77.Z4(this.W5.k) && l.s()) {
                        this.Eb.d0(this.W5);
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
                    String h0 = pm.h0((int) d3, false, false);
                    this.I3 = (int) Math.ceil(ave.w2.measureText(h0));
                    this.D3 = new StaticLayout(h0, ave.w2, this.I3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.S4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.lc;
            y2a y2aVar = this.K4;
            if (z3) {
                if (this.I4) {
                    if (!y2aVar.f) {
                        y2aVar.g(true, this.W5.b0);
                    }
                } else {
                    if (!wb2Var.e) {
                        wb2Var.g(this.W5.b0);
                        wb2Var.q = this.W5.g0;
                    }
                    wb2Var.a();
                }
                TLRPC.Document I0 = this.W5.I0();
                if (I0 != null) {
                    for (int i3 = 0; i3 < I0.attributes.size(); i3++) {
                        jvb jvbVar = I0.attributes.get(i3);
                        if (jvbVar instanceof qvb) {
                            d2 = jvbVar.duration;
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
                    String h02 = pm.h0((int) d2, true, false);
                    this.T4 = (int) Math.ceil(ave.N2.measureText(h02));
                    this.R4 = new StaticLayout(h02, ave.N2, this.T4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
                    if (!y2aVar.f) {
                        y2aVar.g(true, this.W5.b0);
                    }
                    z = true;
                } else {
                    if (!wb2Var.e) {
                        wb2Var.g(this.W5.b0);
                        wb2Var.q = this.W5.g0;
                    }
                    wb2Var.i(this.W5);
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
                            jvb jvbVar2 = this.Q1.attributes.get(i4);
                            if (jvbVar2 instanceof TLRPC.TL_documentAttributeAudio) {
                                d4 = jvbVar2.duration;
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
                        String h03 = pm.h0((int) d, true, false);
                        this.T4 = (int) Math.ceil(ave.H2.measureText(h03));
                        this.R4 = new StaticLayout(h03, ave.H2, this.T4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double P0 = this.W5.P0();
                    if (MediaController.x().H(this.W5)) {
                        i = this.W5.i0;
                    }
                    double d5 = i;
                    if (this.S4 != d5) {
                        this.S4 = d5;
                        this.R4 = new StaticLayout(pm.l0(i, (int) P0), ave.H2, (int) Math.ceil(ave.H2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
        r77 r77Var = this.O;
        if ((r77Var != null && (r77Var.c != 0 || r77Var.a != 0)) || ((this.x && !z77.f5(this.W5.k)) || this.Y7 == null || this.Z7 == null)) {
            r77 r77Var2 = this.O;
            if (r77Var2 != null) {
                int i = r77Var2.l;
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

    public void setAvatar(z77 z77Var) {
        if (z77Var != null) {
            if (!this.M6 && !q2() && !p2()) {
                this.Xa = null;
                return;
            }
            Drawable drawable = z77Var.n2;
            vb2 vb2Var = this.I7;
            if (drawable != null) {
                vb2Var.e0(drawable);
                return;
            }
            s8d s8dVar = this.Va;
            nd0 nd0Var = this.J7;
            if (s8dVar != null) {
                q9d q9dVar = s8dVar.photo;
                if (q9dVar != null) {
                    this.Xa = q9dVar.photo_small;
                } else {
                    this.Xa = null;
                }
                nd0Var.p(s8dVar);
                vb2Var.T(this.Va, nd0Var, null, a3i.e(360928), 1, false);
                return;
            }
            iqb iqbVar = this.Wa;
            if (iqbVar != null) {
                wsb wsbVar = iqbVar.photo;
                if (wsbVar != null) {
                    this.Xa = wsbVar.photo_small;
                } else {
                    this.Xa = null;
                }
                if (iqbVar.signature_profiles && z77.E0(z77Var.k) != 1271266957) {
                    long n = nth.n(z77Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = z77Var.K1;
                    if (i >= 0) {
                        s8d b2 = gg7.w1(i2).b2(Long.valueOf(n));
                        nd0Var.p(b2);
                        vb2Var.S(b2, nd0Var, null);
                        return;
                    }
                    iqb O0 = gg7.w1(i2).O0(Long.valueOf(-n));
                    nd0Var.o(O0);
                    vb2Var.S(O0, nd0Var, null);
                    return;
                }
                nd0Var.o(this.Wa);
                vb2Var.S(this.Wa, nd0Var, null);
            } else if (z77Var.E4()) {
                TLRPC.Photo photo = z77Var.V0;
                if (photo != null) {
                    vb2Var.b0(tq5.j(le4.y(photo.sizes, pm.M(50.0f), false, null, true), z77Var.V0), "50_50", nd0Var, null, null, 0);
                }
            } else {
                this.Xa = null;
                nd0Var.j(z77Var.d1(), null, null, null);
                vb2Var.b0(null, null, nd0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.setBackgroundTopY(boolean):void");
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

    public void setDelegate(ac2 ac2Var) {
        this.Eb = ac2Var;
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
        a61 a61Var = this.K2;
        if (a61Var == null) {
            a61Var = new a61(this);
            this.K2 = a61Var;
        }
        this.J2 = z;
        a61Var.c(z);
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

    public void setMessageObjectInternal(defpackage.z77 r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.setMessageObjectInternal(z77):void");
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

    public void setResourcesProvider(wue wueVar) {
        this.Dc = wueVar;
        this.Q.b = wueVar;
        RadialProgress2 radialProgress2 = this.T0;
        if (radialProgress2 != null) {
            radialProgress2.F = wueVar;
        }
        RadialProgress2 radialProgress22 = this.U0;
        if (radialProgress22 != null) {
            radialProgress22.F = wueVar;
        }
        ls9 ls9Var = this.j3;
        if (ls9Var != null) {
            ls9Var.n = wueVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.Be = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        of4.a(this, z);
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
            ((ssa) arrayList.get(i)).invalidateSelf();
            i++;
        }
        x77 x77Var = this.s3;
        if (x77Var != null && x77Var.f != null) {
            for (int i2 = 0; i2 < this.s3.f.size(); i2++) {
                w77 w77Var = (w77) this.s3.f.get(i2);
                for (int i3 = 0; i3 < w77Var.y.size(); i3++) {
                    ((ssa) w77Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            for (int i4 = 0; i4 < getMessageObject().C2.size(); i4++) {
                w77 w77Var2 = (w77) getMessageObject().C2.get(i4);
                for (int i5 = 0; i5 < w77Var2.y.size(); i5++) {
                    ((ssa) w77Var2.y.get(i5)).invalidateSelf();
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
        if (this.W5.E2() && !this.W5.O0 && this.ya == 0.0f && this.Y0.m() != null) {
            return false;
        }
        return true;
    }

    public final boolean t1(Canvas canvas) {
        boolean z = this.lc;
        float f = 1.0f;
        q99 q99Var = this.R;
        if (z) {
            q99Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.b5 || !w2()) {
            return false;
        }
        if (q99Var.a > 0.0f) {
            T3();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (q99Var.a > 0.0f ? 1 : (q99Var.a == 0.0f ? 0 : -1));
        nc2 nc2Var = this.Vb;
        if (i <= 0 && nc2Var.x0 && this.O == null && !this.lc) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + nc2Var.j0);
            if (nc2Var.h) {
                f = nc2Var.N1;
            }
            q99Var.e(canvas, f);
            canvas.restore();
        } else {
            if (nc2Var.h) {
                f = nc2Var.N1;
            }
            q99Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final boolean t2() {
        z77 z77Var = this.W5;
        if ((z77Var != null && z77Var.D2()) || this.S5) {
            return true;
        }
        return false;
    }

    public final c77 t3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        c77 c77Var = (c77) i2(str);
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.c4() && e3()) {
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
            wue wueVar = this.Dc;
            int i5 = hag.c[0];
            if (wueVar != null) {
                i2 = wueVar.j(i5);
            } else {
                i2 = ave.dm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (wueVar != null) {
                    o = wueVar.a();
                } else {
                    o = ave.I.o();
                }
                int b = hag.b(wueVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int s = ave.s(i3, b);
                if (r1 != 0) {
                    s = ave.s(s, ave.u0(ave.Mc, wueVar));
                }
                valueOf = Integer.valueOf(s);
            }
            if (valueOf != null) {
                c77[] c77VarArr = this.Pc;
                if (c77VarArr == null) {
                    c77VarArr = new c77[4];
                    this.Pc = c77VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (c77VarArr[i6] == null) {
                    c77VarArr[i6] = new c77(i, true, r1, this.Dc);
                }
                c77 c77Var2 = this.Pc[i6];
                c77Var2.w = valueOf;
                return c77Var2;
            }
        }
        return c77Var;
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

    public final void u() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.u():void");
    }

    public final void u0(hc2 hc2Var) {
        hc2Var.X3(this.od, this.qd, this.rd, this.sd, this.td, this.O0, this.P0, this.Qb, this.Rb, this.pd);
    }

    public final void u1(Canvas canvas, fp9 fp9Var, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (fp9Var != null && f > 0.0f && fp9Var.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.r0, this.x0);
            fp9Var.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final boolean u2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.u2():boolean");
    }

    public final void u3() {
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.C2 != null) {
            for (int i = 0; i < this.W5.C2.size(); i++) {
                w77 w77Var = (w77) this.W5.C2.get(i);
                rq9 rq9Var = w77Var.W;
                if (rq9Var != null) {
                    rq9Var.setCallback(this);
                    w77Var.W.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.s3 != null) {
            for (int i2 = 0; i2 < this.s3.f.size(); i2++) {
                w77 w77Var2 = (w77) this.s3.f.get(i2);
                rq9 rq9Var2 = w77Var2.W;
                if (rq9Var2 != null) {
                    rq9Var2.setCallback(this);
                    w77Var2.W.setState(StateSet.NOTHING);
                }
            }
        }
        if (E2()) {
            invalidate();
        }
    }

    public final void u4() {
        z77 z77Var;
        int i;
        float f;
        int compactAvatarColumnDp;
        float f2;
        int i2;
        if (!this.W5.e6()) {
            return;
        }
        q99 q99Var = this.R;
        if (!q99Var.p) {
            r77 r77Var = this.O;
            if (r77Var != null) {
                int i3 = r77Var.l;
                if ((i3 & 8) == 0 || (i3 & 1) == 0) {
                    return;
                }
            }
            z77 z77Var2 = this.W5;
            int i4 = 0;
            if (z77Var2.D != 19 && !z77Var2.S2() && !this.W5.Y2()) {
                float f3 = 11.0f;
                if (this.W5.c4()) {
                    q99Var.b = pm.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.lc) {
                    int M = pm.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.M) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    int M2 = pm.M(pm.Y1(getVideoTranscriptionProgress(), 0, i2)) + M;
                    q99Var.b = M2;
                    q99Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * pm.M(9.0f)));
                } else {
                    int M3 = pm.M((this.I6 || !this.M) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    q99Var.b = M3;
                    if (this.I6) {
                        q99Var.b = M3 - pm.M(9.0f);
                    }
                }
            } else if (this.W5.c4()) {
                q99Var.b = (getMeasuredWidth() - q99Var.o) - pm.M(16.0f);
            } else {
                q99Var.b = getCurrentBackgroundLeft();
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
                q99Var.b = (int) (compactLeft - f2);
            }
            if (!this.W5.c4() && this.O != null && !E2()) {
                float f4 = q99Var.b;
                if (q3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                q99Var.b = (int) (f4 - (pm.M(64 - compactAvatarColumnDp) * this.h7));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - pm.M(10 - getCompactReactionsTrimDp())) - q99Var.m;
            q99Var.c = backgroundDrawableBottom;
            if (this.F7) {
                if (E2()) {
                    i4 = getCommentButtonHeight();
                } else {
                    if (this.W5.D == 29 && o2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i4 = pm.M(f);
                }
            }
            int i5 = backgroundDrawableBottom - i4;
            q99Var.c = i5;
            if (this.k7 && (!this.aa || !this.U1 || this.P1 != 3)) {
                q99Var.c = i5 - pm.M(16.0f);
            }
            if (this.W5.D != 9 && !e3() && this.s3 != null && (((i = (z77Var = this.W5).D) != 2 && i != 17 && (!z77Var.b4() || !this.aa || this.R1)) || ((this.O != null && this.N != null) || this.W5.D == 29))) {
                q99Var.c -= pm.M(14.0f);
            }
            q99Var.c += q99Var.k;
            if (E2()) {
                q99Var.c -= pm.M(4.0f);
            }
        }
    }

    public final void v0() {
        if (this.s7 == null) {
            this.s7 = new ImageReceiver[3];
            this.t7 = new nd0[3];
            this.u7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.s7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.s7[i].o0(pm.M(12.0f));
                    this.t7[i] = new nd0((wue) null);
                    this.t7[i].s(pm.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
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
        vb2 vb2Var;
        float f12;
        Path path;
        nti ntiVar;
        if (this.mc) {
            f = pm.M(4.0f);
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
            f2 = pm.H.getInterpolation(this.oc);
        } else {
            f2 = this.oc;
        }
        nc2 nc2Var = this.Vb;
        if (nc2Var.n2) {
            boolean z3 = this.mc;
            float f19 = nc2Var.N1;
            if (!z3) {
                f19 = 1.0f - f19;
            }
            f = pm.M(4.0f) * f19;
        }
        float M = (pm.M(16.0f) * f2) + f;
        ts9 v4 = v4();
        float O = pm.O(1.5f) + M;
        int i = (this.oc > 0.0f ? 1 : (this.oc == 0.0f ? 0 : -1));
        vb2 vb2Var2 = this.X0;
        if (i > 0) {
            float f20 = vb2Var2.Q0;
            float f21 = f20 / 2.0f;
            if (v4 != null) {
                c2 = 1;
                path = v4.e(vb2Var2.O0, vb2Var2.P0, f20);
            } else {
                c2 = 1;
                path = null;
            }
            nti ntiVar2 = ave.mm;
            if (ntiVar2 == null) {
                ?? obj = new Object();
                f4 = 1.5f;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, en2.p(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                obj.b = radialGradient;
                Paint paint = new Paint();
                obj.c = paint;
                c = 0;
                obj.d = new Matrix();
                paint.setShader(radialGradient);
                ave.mm = obj;
                ntiVar = obj;
            } else {
                c = 0;
                f4 = 1.5f;
                ntiVar = ntiVar2;
            }
            float q = vb2Var2.q();
            float r = vb2Var2.r();
            float f22 = this.oc;
            f5 = 0.10666667f;
            Paint paint2 = (Paint) ntiVar.c;
            f7 = 2.0f;
            Matrix matrix = (Matrix) ntiVar.d;
            f3 = 0.0f;
            f6 = 1.0f;
            int i2 = ((int) q) + (((int) r) << 12) + (((int) f21) << 24);
            if (i2 != ntiVar.a) {
                ntiVar.a = i2;
                matrix.reset();
                float f23 = f21 / 100.0f;
                matrix.setTranslate(q, r);
                matrix.preScale(f23, f23);
                ((RadialGradient) ntiVar.b).setLocalMatrix(matrix);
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
        float O2 = pm.O(f4) + vb2Var2.O0 + M;
        float O3 = pm.O(f4) + vb2Var2.P0 + M;
        float v = (vb2Var2.v() - pm.O(f4)) - M;
        float w = (vb2Var2.w() - pm.O(f4)) - M;
        RectF rectF = this.i4;
        rectF.set(O2, O3, v, w);
        if (this.nc == f6 && (this.U1 || getVideoTranscriptionProgress() <= f3)) {
            alpha = -1;
        } else {
            alpha = ave.e2.getAlpha();
            Paint paint3 = ave.e2;
            float f24 = this.nc;
            if (!this.U1) {
                f8 = f6 - getVideoTranscriptionProgress();
            } else {
                f8 = f6;
            }
            paint3.setAlpha((int) (f24 * f8 * alpha));
        }
        imf imfVar = this.Bc;
        if (imfVar != null && imfVar.j) {
            float f25 = vb2Var2.O0;
            float f26 = vb2Var2.P0;
            imfVar.setBounds((int) f25, (int) f26, (int) (f25 + vb2Var2.Q0), (int) (f26 + vb2Var2.R0));
            this.Bc.draw(canvas);
        }
        int alpha2 = ave.e2.getAlpha();
        float strokeWidth = ave.e2.getStrokeWidth();
        if (this.nc == f6) {
            f9 = this.W5.b0;
        } else {
            f9 = this.xc;
        }
        if (f2 > f3) {
            float width = rectF.width() / f7;
            ave.e2.setStrokeWidth((0.5f * strokeWidth * this.oc) + strokeWidth);
            ave.e2.setAlpha((int) (alpha2 * this.oc * 0.3f));
            if (v4 != null) {
                float f27 = vb2Var2.O0;
                float f28 = vb2Var2.P0;
                float f29 = vb2Var2.Q0;
                ss9 ss9Var = v4.k;
                vb2Var = vb2Var2;
                ss9Var.a(v4.a.a, f27, f28, f29, O);
                canvas.drawPath(ss9Var.a, ave.e2);
            } else {
                vb2Var = vb2Var2;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, ave.e2);
            }
            ave.e2.setAlpha(alpha2);
            if (v4 != null) {
                ss9 ss9Var2 = v4.k;
                ss9Var2.a(v4.a.a, vb2Var.O0, vb2Var.P0, vb2Var.Q0, O);
                f10 = O;
                float[] fArr = ss9Var2.b;
                float floor = (f9 - ((float) Math.floor(f9))) * 512.0f;
                int i3 = (int) floor;
                float f30 = floor - i3;
                int i4 = (i3 + 384) % 512;
                int i5 = i4 << 1;
                float f31 = fArr[i5];
                int i6 = ((i4 + 1) % 512) << 1;
                float A = of4.A(fArr[i6], f31, f30, f31);
                float[] fArr2 = this.ta;
                fArr2[c] = A;
                float f32 = fArr[i5 + 1];
                float A2 = of4.A(fArr[i6 + 1], f32, f30, f32);
                fArr2[c2] = A2;
                this.sc = A;
                this.tc = A2;
            } else {
                f10 = O;
                double d = ((-360.0f) * f9) + 180.0f;
                double d2 = width;
                this.sc = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
                this.tc = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            }
            ave.g2.setColor(-1);
            Paint paint4 = ave.g2;
            float f33 = f6;
            float min = Math.min(f33, f2) * 255.0f;
            if (!this.U1) {
                f12 = f33 - getVideoTranscriptionProgress();
            } else {
                f12 = 1.0f;
            }
            paint4.setAlpha((int) (min * f12));
            canvas.drawCircle(this.sc, this.tc, (pm.M(3.0f) * this.pc) + (pm.M(5.0f) * f2) + pm.M(3.0f), ave.g2);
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
                alpha = ave.e2.getAlpha();
            }
            float f36 = alpha2;
            ave.e2.setAlpha((int) ((1.0f - this.wc) * f36));
            w1(canvas, v4, f10, f9);
            ave.e2.setAlpha((int) (f36 * this.wc));
            w1(canvas, v4, f10, this.vc);
        } else {
            w1(canvas, v4, f10, f9);
        }
        if (alpha != -1) {
            ave.e2.setAlpha(alpha);
        }
        ave.e2.setStrokeWidth(strokeWidth);
    }

    public final boolean v2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.v2():boolean");
    }

    public final void v3() {
        bc2 bc2Var = this.kd;
        if (bc2Var != null) {
            rq9 rq9Var = bc2Var.s;
            if (rq9Var != null) {
                rq9Var.setState(StateSet.NOTHING);
            }
            this.kd.e.c(false);
            this.kd = null;
            invalidate();
        }
    }

    public final ts9 v4() {
        st9 roundVideoTimeline;
        long j;
        int i;
        ny nyVar;
        if (!this.lc || (roundVideoTimeline = getRoundVideoTimeline()) == null) {
            return null;
        }
        if (this.ra == null) {
            this.ra = new ts9();
        }
        if (MediaController.x().H(this.W5) && (nyVar = MediaController.x().P0) != null && nyVar.d && (!this.W5.h5() || this.Zb.c >= 1.0f)) {
            j = MediaController.x().A(this.W5);
        } else {
            j = -1;
        }
        if (j < 0) {
            tn l = this.X0.l();
            if (l != null) {
                qn qnVar = l.n;
                if (qnVar != null) {
                    i = qnVar.e;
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
        rq9 rq9Var;
        um8 um8Var;
        gm8 gm8Var;
        bc2 bc2Var;
        bc2 bc2Var2;
        bc2 bc2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.M2;
            if (drawable != drawableArr[0] && drawable != this.E3 && drawable != drawableArr[1]) {
                kc2 kc2Var = this.b1;
                if (kc2Var != null) {
                    rq9Var = kc2Var.x;
                } else {
                    rq9Var = null;
                }
                if (drawable == rq9Var || drawable == this.b3 || drawable == this.wb || ((drawable != null && (((bc2Var = this.cd) != null && drawable == bc2Var.s) || (((bc2Var2 = this.dd) != null && drawable == bc2Var2.s) || ((bc2Var3 = this.Md) != null && drawable == bc2Var3.s)))) || ((this.R != null && (drawable instanceof wo)) || (drawable instanceof ge6)))) {
                    return true;
                }
                mc2 mc2Var = this.A2;
                if (mc2Var == null || (gm8Var = mc2Var.l) == null || (drawable != gm8Var && drawable != gm8Var.a)) {
                    ArrayList arrayList = this.W4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        fc2 fc2Var = (fc2) obj;
                        if (fc2Var.w != drawable && ((um8Var = fc2Var.x) == null || (drawable != um8Var && drawable != um8Var.a && drawable != um8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void w(int i, int i2, int i3) {
        int p1;
        boolean z;
        int i4;
        boolean z2;
        fp9 fp9Var;
        boolean z3;
        if (this.W5.E4()) {
            this.j7 = pm.M(31.0f) + i3;
        } else if (D4()) {
            this.j7 = pm.M(31.0f) + i3;
        } else {
            q99 q99Var = this.R;
            if (!q99Var.p) {
                p1 = q99Var.r;
            } else {
                p1 = this.W5.p1();
            }
            boolean z4 = false;
            if (!q99Var.p) {
                if (i - p1 >= i2 && !this.W5.x2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.X1) {
                    this.y0 = pm.M(14.0f) + this.y0;
                }
            } else if ((this.y1 || ((!this.U1 || this.W5.E4()) && !r2() && !this.V1 && !this.W1 && !this.X1)) && i - p1 >= i2 && !this.W5.x2) {
                z = false;
            } else {
                z = true;
            }
            if (this.W5.U4()) {
                z = true;
            }
            if (q99Var.p && (fp9Var = this.W5.z2) != null) {
                ArrayList arrayList = fp9Var.h;
                ArrayList arrayList2 = fp9Var.g;
                if (!arrayList2.isEmpty() && !fp9Var.d && !fp9Var.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((yn9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((bo9) c50.g(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            z77 z77Var = this.W5;
            if ((z77Var.G2 && q99Var.p) || ((z77Var.K2 && q99Var.p) || z77Var.J3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (q99Var.p && e3() && !TextUtils.isEmpty(this.W5.z) && !this.z1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!J2() && (!p2() || !this.H || G2())) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.y0 = pm.M(i4) + this.y0;
                    this.k7 = true;
                }
                int M = pm.M(31.0f) + Math.max(i3, p1);
                this.j7 = M;
                boolean c4 = this.W5.c4();
                int i6 = this.ia;
                if (c4) {
                    i6 += pm.M(17.0f);
                }
                this.j7 = zo6.f(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - p1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.j7 = pm.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.j7 = pm.M(31.0f) + Math.max(i3, p1 + i2);
                }
            }
            if (E2()) {
                this.j7 = pm.M(31.0f) + i;
            }
        }
    }

    public final int w0(int i, z77 z77Var) {
        TLRPC.Document I0;
        tcd tcdVar;
        boolean z;
        int i2;
        ob2 ob2Var;
        ob2 ob2Var2;
        int i3 = i;
        mfc mfcVar = z77Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (mfcVar != null) {
            I0 = mfcVar.document;
            this.Q1 = I0;
        } else if (z77Var.D == 0) {
            mfc s1 = z77.s1(z77Var.k);
            if (s1 == null) {
                tcdVar = null;
            } else {
                tcdVar = s1.webpage;
            }
            if (tcdVar == null) {
                I0 = null;
            } else {
                I0 = tcdVar.document;
            }
            this.Q1 = I0;
        } else {
            I0 = z77Var.I0();
            this.Q1 = I0;
        }
        int i4 = 0;
        if (I0 != null) {
            double d = 0.0d;
            if (z77.e5(I0)) {
                K1();
                this.P1 = (byte) 3;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.Q1.attributes.size()) {
                        break;
                    }
                    jvb jvbVar = this.Q1.attributes.get(i5);
                    if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                        d = jvbVar.duration;
                        break;
                    }
                    i5++;
                }
                Typeface typeface = pm.a;
                ave.H2.measureText("00:00");
                this.d7 = i3 - pm.M(18.0f);
                n3(z77Var);
                int M = pm.M(174.0f) + this.ia;
                if (!this.U1) {
                    this.j7 = Math.min(i3, M + ((int) Math.ceil(ave.H2.measureText(pm.h0((int) d, true, false)))));
                }
                this.K4.m = z77Var;
                return 0;
            } else if (z77.Y4(this.Q1)) {
                this.P1 = (byte) 4;
                if (!z77Var.C5()) {
                    s4();
                    String j0 = pm.j0(this.Q1.size, false, false);
                    this.l3 = (int) Math.ceil(ave.w2.measureText(j0));
                    this.k3 = new StaticLayout(j0, ave.w2, this.l3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (z77.X3(this.Q1)) {
                K1();
                this.P1 = (byte) 5;
                int M2 = i3 - pm.M(92.0f);
                if (M2 < 0) {
                    M2 = pm.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(z77Var.D1(true).replace('\n', ' '), ave.I2, i6 - pm.M(12.0f), truncateAt);
                ob2 ob2Var3 = this.Q4;
                TextPaint textPaint = ave.I2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                ob2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.Q4.d.getLineCount() > 0) {
                    this.Q4.e = -((int) Math.ceil(ob2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.Q4.d.getLineWidth(0);
                    if (pm.M(104.0f) + lineWidth > this.j7) {
                        this.j7 = pm.M(104.0f) + lineWidth;
                    }
                }
                this.Q4.f = new StaticLayout(TextUtils.ellipsize(z77Var.B1(true).replace('\n', ' '), ave.J2, i6, truncateAt), ave.J2, i6, alignment, 1.0f, 0.0f, false);
                if (this.Q4.f.getLineCount() > 0) {
                    this.Q4.g = -((int) Math.ceil(ob2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.Q4.f.getLineWidth(0);
                    if (pm.M(104.0f) + lineWidth2 > this.j7) {
                        this.j7 = pm.M(104.0f) + lineWidth2;
                    }
                }
                while (true) {
                    if (i4 >= this.Q1.attributes.size()) {
                        break;
                    }
                    jvb jvbVar2 = this.Q1.attributes.get(i4);
                    if (jvbVar2 instanceof TLRPC.TL_documentAttributeAudio) {
                        d = jvbVar2.duration;
                        break;
                    }
                    i4++;
                }
                int i7 = (int) d;
                int ceil = (int) Math.ceil(ave.H2.measureText(pm.l0(i7, i7)));
                this.d7 = this.j7 - pm.M(28.0f);
                return ceil;
            } else if (z77.G3(this.Q1, z77Var.L2())) {
                this.P1 = (byte) 2;
                if (!z77Var.C5()) {
                    String M0 = rf6.M0(2131753924, "AttachGif");
                    this.I3 = (int) Math.ceil(ave.w2.measureText(M0));
                    TextPaint textPaint2 = ave.w2;
                    int i8 = this.I3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.D3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = pm.j0(this.Q1.size, false, false);
                    this.l3 = (int) Math.ceil(ave.w2.measureText(j02));
                    this.k3 = new StaticLayout(j02, ave.w2, this.l3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.Q1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.Q1.mime_type.toLowerCase().startsWith("video/mp4"))) || z77.k3(this.Q1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.R1 = z;
                if (!z) {
                    i3 += pm.M(30.0f);
                }
                int i9 = i3;
                this.P1 = (byte) 1;
                String D = le4.D(this.Q1);
                if (D.length() == 0) {
                    D = rf6.M0(2131753928, "AttachDocument");
                }
                StaticLayout c = o3b.c(D, ave.A2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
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
                int min = Math.min(i9 - pm.M(30.0f), (int) Math.ceil(ave.w2.measureText("000.0 mm / ".concat(pm.j0(this.Q1.size, false, false)))));
                this.I3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(pm.j0(this.Q1.size, false, false) + " " + le4.C(this.Q1), ave.w2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.I3 < 0) {
                        this.I3 = pm.M(10.0f);
                    }
                    this.D3 = new StaticLayout(ellipsize2, ave.w2, this.I3 + pm.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                if (this.R1) {
                    this.k4 = le4.y(z77Var.p0, 320, false, null, false);
                    this.l4 = le4.y(z77Var.p0, 40, false, null, false);
                    if (this.W5.L3() || (ls3.q(this.g6).l() & 1) == 0) {
                        this.k4 = null;
                    }
                    TLRPC.PhotoSize photoSize2 = this.k4;
                    vb2 vb2Var = this.X0;
                    if (photoSize2 != null && photoSize2 != this.l4) {
                        BitmapDrawable bitmapDrawable = this.W5.I1;
                        if (bitmapDrawable != null) {
                            this.l4 = null;
                            this.m4 = bitmapDrawable;
                        }
                        photoSize = photoSize2;
                    } else {
                        this.k4 = null;
                        vb2Var.J0 = true;
                        vb2Var.K0 = true;
                    }
                    this.n4 = "86_86_b";
                    vb2Var.X(tq5.f(photoSize, z77Var.n0), "86_86", tq5.f(this.l4, z77Var.n0), this.n4, this.m4, 0L, null, z77Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void w1(Canvas canvas, ts9 ts9Var, float f, float f2) {
        if (ts9Var == null) {
            Paint paint = ave.e2;
            canvas.drawArc(this.i4, -90.0f, f2 * 360.0f, false, paint);
            return;
        }
        Path path = this.sa;
        if (path == null) {
            path = new Path();
            this.sa = path;
        }
        Path path2 = path;
        vb2 vb2Var = this.X0;
        ts9Var.h(vb2Var.O0, vb2Var.P0, vb2Var.Q0, f, f2, path2);
        canvas.drawPath(this.sa, ave.e2);
    }

    public final boolean w2() {
        z77 z77Var = this.W5;
        if (z77Var != null && z77Var.e6()) {
            r77 r77Var = this.O;
            if (r77Var != null) {
                int i = r77Var.l;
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
        ic2 ic2Var = this.z2;
        if (ic2Var != null) {
            ic2Var.h = false;
        }
        a61 a61Var = this.sb;
        if (a61Var != null) {
            a61Var.c(false);
        }
        Drawable drawable = this.M2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        ic2 ic2Var2 = this.z2;
        if (ic2Var2 != null && ic2Var2.g != null) {
            for (int i = 0; i < this.z2.g.size(); i++) {
                cc2 cc2Var = (cc2) this.z2.g.get(i);
                a61 a61Var2 = cc2Var.f;
                if (a61Var2 != null) {
                    a61Var2.c(false);
                }
                rq9 rq9Var = cc2Var.g;
                if (rq9Var != null) {
                    rq9Var.setState(StateSet.NOTHING);
                }
            }
        }
    }

    public final void w4(z77 z77Var) {
        String str;
        CharSequence concat;
        int i;
        if (z77Var != null && z77Var.C5()) {
            int i2 = 0;
            if (!z77Var.y4()) {
                concat = null;
            } else {
                fac facVar = z77Var.k;
                int i3 = facVar.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (z77Var.e3 == null) {
                        z77Var.e3 = new SpannableString("v");
                        fn2 fn2Var = new fn2(2131231993, 0);
                        fn2Var.r = -pm.M(3.0f);
                        fn2Var.I = pm.M(13.0f);
                        SpannableString spannableString = z77Var.e3;
                        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(z77Var.e3, "1");
                } else {
                    int i4 = facVar.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(z77Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = vp1.o(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (z77Var.f3 == null) {
                        z77Var.f3 = new SpannableString("p");
                        fn2 fn2Var2 = new fn2(2131232580, 0);
                        fn2Var2.r = pm.M(1.0f);
                        fn2Var2.I = pm.M(13.0f);
                        SpannableString spannableString2 = z77Var.f3;
                        spannableString2.setSpan(fn2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(z77Var.f3, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(ave.w2.measureText((String) charSequence));
                    this.I3 = ceil;
                    this.D3 = new StaticLayout(TextUtils.ellipsize(charSequence, ave.w2, ceil, TextUtils.TruncateAt.END), ave.w2, this.I3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = ave.x2;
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

    public final void x() {
        StaticLayout staticLayout;
        if (this.W5.D == 20 && (staticLayout = this.Ja) != null) {
            vb2 vb2Var = this.X0;
            this.Ha = vp1.x(vb2Var.Q0, staticLayout.getWidth(), 2.0f, this.V6);
            this.Ia = vp1.x(vb2Var.R0, this.Ja.getHeight(), 2.0f, this.X6 + vb2Var.P0);
        }
    }

    public final void x1(Canvas canvas, Integer num, float f, boolean z) {
        r77 r77Var = this.O;
        if (r77Var != null) {
            int i = r77Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        q99 q99Var = this.R;
        q99Var.getClass();
        q99Var.A = f;
        q99Var.B = z;
        q99Var.d(canvas, this.Vb.N1, num);
    }

    public final boolean x2() {
        int selectionOverlayColor = getSelectionOverlayColor();
        if (selectionOverlayColor != 0 && selectionOverlayColor != -65536) {
            return true;
        }
        return false;
    }

    public final void x3(int i) {
        x96 x96Var;
        x96 x96Var2 = this.A4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < x96Var2.a; i2++) {
                if (((Pair) ((ArrayList) x96Var2.e).get(i2)).second == valueOf) {
                    x96Var2.k(i2);
                }
            }
        } else {
            x96Var2.e(true);
        }
        jc2 jc2Var = this.v0;
        if (jc2Var != null && (x96Var = jc2Var.i) != null) {
            x96Var.e(true);
        }
        this.w4 = null;
        jc2 jc2Var2 = this.v0;
        if (jc2Var2 != null) {
            jc2Var2.j = null;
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
        int i10 = -pm.M(i + 92);
        int m2 = m2(this.M4);
        nc2 nc2Var = this.Vb;
        boolean z = nc2Var.x0;
        wb2 wb2Var = this.J4;
        y2a y2aVar = this.K4;
        float f2 = 10.0f;
        if (z && ((b = this.P1) == 3 || b == 7)) {
            int min = Math.min(m2, this.j7);
            int min2 = Math.min(m2, (int) ((this.j7 - nc2Var.l0) + nc2Var.m0));
            int min3 = Math.min(m2, (int) ((this.j7 - nc2Var.h0) + nc2Var.i0));
            if (this.lc && !this.O6) {
                min3 = (int) ((getVideoTranscriptionProgress() * pm.M(8.0f)) + min3);
                min2 += pm.M(8.0f);
            }
            if (nc2Var.l0 == 0.0f && nc2Var.m0 == 0.0f) {
                min2 = min3;
            }
            if (y2aVar != null) {
                if (nc2Var.q1) {
                    int M = (min3 + i10) - ((int) (pm.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.U1) {
                        f2 = 0.0f;
                    }
                    int M2 = M - pm.M(f2);
                    int M3 = pm.M(30.0f);
                    int i11 = min + i10;
                    if (!this.O4) {
                        i8 = -pm.M(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i12 = i11 + i8;
                    int i13 = min2 + i10;
                    if (this.O4) {
                        i9 = -pm.M(34.0f);
                    } else {
                        i9 = 0;
                    }
                    y2aVar.h(M2, M3, i12, i13 + i9);
                } else {
                    int M4 = (min3 + i10) - ((int) (pm.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.U1) {
                        f2 = 0.0f;
                    }
                    y2aVar.h(M4 - pm.M(f2), pm.M(30.0f), (min + i10) - ((int) (pm.M(34.0f) * getUseTranscribeButtonProgress())), (min2 + i10) - ((int) (pm.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (wb2Var != null) {
                int useTranscribeButtonProgress = min3 - ((int) (getUseTranscribeButtonProgress() * pm.M(34.0f)));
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
                wb2Var.h(useTranscribeButtonProgress - pm.M(i6 + i7), pm.M(30.0f));
                return;
            }
            return;
        }
        int min4 = Math.min(m2, this.j7);
        if (y2aVar != null) {
            int i14 = i10 + min4;
            if (nc2Var.q1) {
                int M5 = i14 - ((int) (pm.M(34.0f) * getUseTranscribeButtonProgress()));
                if (this.U1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int M6 = M5 - pm.M(f);
                int M7 = pm.M(30.0f);
                if (!this.O4) {
                    i4 = -pm.M(34.0f);
                } else {
                    i4 = 0;
                }
                int i15 = i4 + i14;
                if (!this.U1) {
                    f2 = 0.0f;
                }
                int M8 = i15 - pm.M(f2);
                if (this.O4) {
                    i5 = -pm.M(34.0f);
                } else {
                    i5 = 0;
                }
                y2aVar.h(M6, M7, M8, i14 + i5);
            } else {
                int M9 = i14 - ((int) (pm.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.U1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - pm.M(f2);
                y2aVar.h(M10, pm.M(30.0f), M10, M10);
            }
        }
        if (wb2Var != null) {
            int useTranscribeButtonProgress2 = min4 - ((int) (getUseTranscribeButtonProgress() * pm.M(34.0f)));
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
            wb2Var.h(useTranscribeButtonProgress2 - pm.M(i2 + i3), pm.M(30.0f));
        }
    }

    public final int y() {
        if (this.z1) {
            return 4;
        }
        return 8;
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
            this.G2 = pm.M(33.0f);
            CharSequence charSequence = this.C2;
            if (charSequence == null) {
                byte b = this.B2;
                if (b == 12) {
                    charSequence = rf6.M0(2131747340, null);
                } else if (b == 1) {
                    charSequence = rf6.M0(2131747344, null);
                } else if (b == 29) {
                    charSequence = rf6.M0(2131747341, null);
                } else if (b == 13) {
                    charSequence = rf6.M0(2131745124, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = rf6.M0(2131747318, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = rf6.M0(2131747348, null);
                } else if (b == 10) {
                    charSequence = rf6.M0(2131747345, null);
                } else if (b == 2) {
                    charSequence = rf6.M0(2131747332, null);
                } else if (b == 3) {
                    charSequence = rf6.M0(2131747319, null);
                } else if (b == 5) {
                    charSequence = rf6.M0(2131742965, null);
                } else if (b == 6) {
                    charSequence = rf6.M0(2131747346, null);
                } else if (b == 7) {
                    charSequence = rf6.M0(2131747316, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = rf6.M0(2131742775, null);
                    } else if (b == 14) {
                        charSequence = rf6.M0(2131742967, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = rf6.M0(2131752861, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = rf6.M0(2131747321, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = rf6.M0(2131742950, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = rf6.M0(2131753301, null);
                        } else if (b == 20) {
                            charSequence = rf6.M0(2131747336, null);
                        } else if (b == 21) {
                            charSequence = rf6.M0(2131754183, null);
                        } else if (b == 23) {
                            charSequence = rf6.M0(2131747317, null);
                        } else if (b == 24) {
                            charSequence = rf6.M0(2131747339, null);
                        } else if (b == 26) {
                            fwc fwcVar = this.Re;
                            if (fwcVar != null) {
                                if (fwcVar.auction_start_date > ConnectionsManager.getInstance(this.g6).getCurrentTime()) {
                                    charSequence = rf6.M0(2131747333, null);
                                    z = false;
                                } else {
                                    if (this.Re.sold_out) {
                                        charSequence = rf6.M0(2131747334, null);
                                    } else {
                                        charSequence = rf6.M0(2131747335, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new fn2(2131231123, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = rf6.M0(2131747315, null);
                            }
                        } else if (b == 27) {
                            charSequence = rf6.M0(2131748722, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = rf6.M0(2131742966, null);
                        } else {
                            charSequence = rf6.M0(2131748835, null);
                        }
                    } else {
                        charSequence = rf6.M0(2131753571, null);
                    }
                } else {
                    edd eddVar = (edd) z77.s1(this.W5.k).webpage;
                    if (eddVar != null && eddVar.url.contains("voicechat=")) {
                        charSequence = rf6.M0(2131742774, null);
                    } else {
                        charSequence = rf6.M0(2131742775, null);
                    }
                }
            }
            if (this.W5.E4() && this.j7 < (measureText = (int) (ave.G2.measureText(charSequence, 0, charSequence.length()) + pm.M(75.0f)))) {
                this.j7 = measureText;
            }
            int M = this.j7 - pm.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, ave.G2, M, TextUtils.TruncateAt.END), ave.G2, pm.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            this.G2 = i2 - pm.M(f2);
            int M2 = pm.M(46.0f) + this.y0;
            this.y0 = M2;
            if (this.W5.D == 12) {
                this.y0 = pm.M(14.0f) + M2;
            }
            if (this.W5.E4()) {
                this.y0 = pm.M(2.0f) + this.y0;
            }
            StaticLayout staticLayout2 = this.u2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.G2 - Math.ceil(this.u2.getLineWidth(0)))) / 2;
                if (this.B2 == 0) {
                    i = pm.M(8.0f);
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

    public final void y1(st1 st1Var, Canvas canvas, int i, Integer num, float f) {
        r77 r77Var = this.O;
        if (r77Var != null) {
            int i2 = r77Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        q99 q99Var = this.R;
        q99Var.getClass();
        q99Var.A = f;
        q99Var.f(st1Var, canvas, i, num);
    }

    public final boolean y2() {
        ArrayList arrayList;
        x77 x77Var = this.s3;
        if (x77Var != null && (arrayList = x77Var.f) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((w77) obj).y.isEmpty()) {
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
                if (!((w77) obj2).y.isEmpty()) {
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
        if (getDelegate() != null && getDelegate().j2() != null && getDelegate().j2().y(this.W5)) {
            bte j2 = getDelegate().j2();
            int i3 = 0;
            if (j2.q0) {
                c = 2;
            } else if (j2.s0) {
                c = 3;
            } else if (j2.u0) {
                c = 4;
            } else if (o2()) {
                c = 1;
            } else {
                c = 0;
            }
            if (c == 2) {
                if (this.W1) {
                    i2 = this.s0 - pm.M(10.0f);
                } else {
                    boolean z = this.X1;
                    int i4 = this.s0;
                    if (z) {
                        M2 = pm.M(1.0f);
                    } else {
                        M2 = pm.M(1.0f);
                    }
                    i2 = M2 + i4;
                }
                getDelegate().j2().c0(pm.M(10.0f) + i2 + this.d2, this.b2);
            } else if (c == 1) {
                n4();
                getDelegate().j2().c0((int) this.y3, (int) this.z3);
            } else if (c == 3) {
                u77 u77Var = this.N;
                if (u77Var != null && !u77Var.i) {
                    i = (int) this.y3;
                } else {
                    float f = 12.0f;
                    if (this.W5.c4()) {
                        i = getExtraTextX() + pm.M(12.0f) + this.V6;
                        if (this.W5.D == 19) {
                            i -= Math.max(0, (pm.M(14.0f) + (Math.max(this.f8, this.h8) + i)) - pm.q.x);
                        }
                    } else {
                        boolean z2 = this.I6;
                        int i5 = this.V6;
                        if (z2) {
                            M = pm.M(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.M) {
                                f = 18.0f;
                            }
                            M = pm.M(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = M + extraTextX;
                    }
                }
                int M3 = ((int) (i + this.Vb.h0)) - pm.M(1.33f);
                int i6 = this.u0;
                n4();
                bte j22 = getDelegate().j2();
                int M4 = pm.M(10.0f) + M3;
                jc2 jc2Var = this.v0;
                if (jc2Var != null) {
                    i3 = jc2Var.o;
                }
                j22.c0(M4 - i3, pm.M(22.0f) + i6);
            } else {
                getDelegate().j2().c0(this.r0, this.x0);
            }
        }
    }

    public final boolean z(MotionEvent motionEvent) {
        RectF rectF;
        ac2 ac2Var;
        rq9 rq9Var;
        boolean z = false;
        if (this.H9 != null && (rectF = this.K9) != null && (this.Va != null || this.Wa != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) V1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.H9.getText());
                fo0[] fo0VarArr = (fo0[]) spannableString.getSpans(0, spannableString.length(), fo0.class);
                if (contains && fo0VarArr != null && fo0VarArr.length > 0) {
                    z = true;
                }
                this.d3 = z;
                if (z && (rq9Var = this.f3) != null) {
                    rq9Var.setHotspot((int) motionEvent.getX(), (int) V1(motionEvent));
                    this.f3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.d3 && (ac2Var = this.Eb) != null) {
                    ac2Var.q(this);
                }
                rq9 rq9Var2 = this.f3;
                if (rq9Var2 != null) {
                    rq9Var2.setState(StateSet.NOTHING);
                }
                this.d3 = false;
            }
            return this.d3;
        }
        this.d3 = false;
        return false;
    }

    public final void z0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.z0(long, long):void");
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
        u77 u77Var;
        if ((!this.l9 || z) && this.m9 != 0) {
            r77 r77Var = this.O;
            if (r77Var == null || (u77Var = this.N) == null || !u77Var.i || r77Var.h) {
                boolean c4 = this.W5.c4();
                nc2 nc2Var = this.Vb;
                if (c4) {
                    float M2 = nc2Var.l1 - pm.M(40.0f);
                    this.y9 = M2;
                    u77 u77Var2 = this.N;
                    if (u77Var2 != null) {
                        this.y9 = (u77Var2.m.e - this.ze) + M2;
                    }
                } else {
                    float M3 = pm.M(8.0f) + nc2Var.m1;
                    this.y9 = M3;
                    u77 u77Var3 = this.N;
                    if (u77Var3 != null) {
                        this.y9 = (u77Var3.m.g - this.ze) + M3;
                    }
                    if (E2()) {
                        this.y9 = Math.min(this.y9, getCompactRight() - pm.M(32.0f));
                    }
                }
                float f7 = 0.0f;
                if (this.m9 == 4) {
                    this.z9 = pm.M(6.0f);
                } else {
                    float M4 = (this.m7 + nc2Var.j0) - pm.M(41.0f);
                    this.z9 = M4;
                    z77 z77Var = this.W5;
                    if (z77Var.D == 19 && z77Var.w2 < this.ja) {
                        M4 -= pm.M(22.0f);
                        this.z9 = M4;
                    }
                    u77 u77Var4 = this.N;
                    if (u77Var4 != null) {
                        t77 t77Var = u77Var4.m;
                        float f8 = M4 + t77Var.h;
                        this.z9 = f8;
                        if (t77Var.j) {
                            this.z9 = f8 - getTranslationY();
                        }
                    }
                    if (this.W5.e6()) {
                        q99 q99Var = this.R;
                        q99Var.getClass();
                        if (this.lc) {
                            this.z9 -= (1.0f - getVideoTranscriptionProgress()) * q99Var.i(nc2Var.N1);
                        } else if (q99Var.a > 0.0f) {
                            this.z9 -= q99Var.i(nc2Var.N1);
                        }
                    }
                }
                if (this.m9 != 4) {
                    float M5 = ((this.m7 + nc2Var.j0) - pm.M(32.0f)) / 2.0f;
                    if (this.z9 < M5) {
                        this.z9 = M5;
                    }
                }
                if (this.W5.D == 19) {
                    if (this.m9 == 3 && this.v7 != null) {
                        f6 = pm.M(18.0f);
                        this.z9 = f6;
                    } else {
                        this.z9 = 0.0f;
                        f6 = 0.0f;
                    }
                    this.z9 = f6 + this.Gb;
                }
                if (!this.W5.c4() && this.lc && !this.U1) {
                    if (this.M6) {
                        M = (pm.g3(this.f7, F2()) - pm.u) * 0.7f;
                    } else {
                        M = pm.M(50.0f);
                    }
                    if (this.mc) {
                        f5 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f5 = 0.0f;
                    }
                    if (this.mc) {
                        f7 = pm.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (nc2Var.n2) {
                        boolean z2 = this.mc;
                        float f9 = nc2Var.N1;
                        if (!z2) {
                            f9 = 1.0f - f9;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f9 * M;
                        boolean z3 = this.mc;
                        float f10 = nc2Var.N1;
                        if (!z3) {
                            f10 = 1.0f - f10;
                        }
                        f7 = (1.0f - getVideoTranscriptionProgress()) * f10 * pm.M(28.0f);
                    }
                    this.y9 -= f5;
                    this.z9 -= f7;
                    if (E2()) {
                        float compactRight = getCompactRight() - pm.M(32.0f);
                        this.y9 = pm.V1(Math.min(this.X0.v() + pm.M(8.0f), compactRight), Math.min(this.y9 + f5, compactRight), getVideoTranscriptionProgress());
                    }
                }
                int i3 = 1;
                this.n9 = true;
                if (this.m9 == 3) {
                    if (!this.x || z77.f5(this.W5.k)) {
                        V0(canvas, 1.0f);
                        return;
                    }
                    return;
                }
                float f11 = this.y9;
                float f12 = this.z9;
                float M6 = pm.M(32.0f) + f11;
                float f13 = this.z9;
                if (this.o9 == 5) {
                    f = 64.0f;
                } else {
                    f = 32.0f;
                }
                RectF rectF = this.i4;
                rectF.set(f11, f12, M6, f13 + pm.M(f));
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
                    i2 = canvas.saveLayerAlpha(f14, this.z9, pm.M(32.0f) + f14, this.z9 + pm.M(64.0f), i4);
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
                        float M7 = pm.M(16.0f);
                        fArr[3] = M7;
                        fArr[2] = M7;
                        fArr[1] = M7;
                        fArr[c] = M7;
                    }
                    if (this.x9 == null) {
                        this.x9 = r2;
                        float M8 = pm.M(16.0f);
                        float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                    }
                    RectF rectF2 = pm.P;
                    float f15 = this.y9;
                    f3 = 16.0f;
                    f4 = 2.0f;
                    rectF2.set(f15, this.z9, pm.M(f2) + f15, this.z9 + pm.M(f2));
                    Path path3 = this.u9;
                    float[] fArr3 = this.w9;
                    Path.Direction direction = Path.Direction.CW;
                    path3.addRoundRect(rectF2, fArr3, direction);
                    rectF2.set(this.y9, this.z9 + pm.M(f2), this.y9 + pm.M(f2), this.z9 + pm.M(64.0f));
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
                    float M9 = pm.M(16.0f);
                    float M10 = pm.M(16.0f);
                    if (this.p9) {
                        i3 = 2;
                    }
                    canvas.drawRoundRect(rectF, M9, M10, g2(1.0f, i3));
                }
                byte b2 = this.m9;
                if (b2 == 2) {
                    Drawable i22 = i2("drawableGoIcon");
                    bh0.r(i22, (this.y9 + pm.M(f3)) - (i22.getIntrinsicWidth() / f4), (this.z9 + pm.M(f3)) - (i22.getIntrinsicHeight() / f4));
                    i22.draw(canvas);
                } else {
                    float f16 = this.y9;
                    if (b2 == 4) {
                        int M11 = (int) (f16 + pm.M(f3));
                        int M12 = (int) (this.z9 + pm.M(f3));
                        Drawable i23 = i2("drawableCloseIcon");
                        int intrinsicWidth = i23.getIntrinsicWidth() / 2;
                        int intrinsicHeight = i23.getIntrinsicHeight() / 2;
                        i23.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                        bh0.r(i23, this.y9 + pm.M(4.0f), this.z9 + pm.M(4.0f));
                        canvas.save();
                        canvas.scale(0.65f, 0.65f, i23.getBounds().centerX(), i23.getBounds().centerY());
                        i23.draw(canvas);
                        canvas.restore();
                        if (this.o9 == 5) {
                            Drawable i24 = i2("drawableMoreIcon");
                            int intrinsicWidth2 = i24.getIntrinsicWidth() / 2;
                            int intrinsicHeight2 = i24.getIntrinsicHeight() / 2;
                            i24.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                            bh0.r(i24, this.y9 + pm.M(4.0f), this.z9 + pm.M(34.0f));
                            i24.draw(canvas);
                        }
                    } else {
                        int M13 = (int) (f16 + pm.M(f3));
                        int M14 = (int) (this.z9 + pm.M(f3));
                        Drawable i25 = i2("drawableShareIcon");
                        int intrinsicWidth3 = i25.getIntrinsicWidth() / 2;
                        int intrinsicHeight3 = i25.getIntrinsicHeight() / 2;
                        i25.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                        bh0.r(i25, this.y9 + pm.M(4.0f), this.z9 + pm.M(4.0f));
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
            w77 w77Var = (w77) arrayList.get(i4);
            if (i >= w77Var.n && i < w77Var.r) {
                this.D0 = i4;
                y3();
                try {
                    q96 s3 = s3();
                    s3.c = true;
                    s3.d(w77Var.e, i, 0.0f);
                    w77Var.e.getSelectionPath(i, i2, s3);
                    s3.a();
                    float f = w77Var.w + w77Var.h;
                    if (i2 >= w77Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            w77 w77Var2 = (w77) arrayList.get(i5);
                            int i6 = w77Var2.r - w77Var2.n;
                            q96 s32 = s3();
                            s32.c = true;
                            float f2 = f + w77Var2.f;
                            s32.d(w77Var2.e, 0, f2);
                            f = f2 + w77Var2.w + w77Var2.h;
                            w77Var2.e.getSelectionPath(0, i2 - w77Var2.n, s32);
                            s32.a();
                            if (i2 < (w77Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.E0) {
                        this.E6 = true;
                        this.F6 = 2500;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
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
        pb2 pb2Var = this.Kc;
        le9 le9Var = this.w;
        le9Var.a(pb2Var);
        pb2 pb2Var2 = this.Lc;
        le9Var.a(pb2Var2);
        z77 z77Var = this.W5;
        if (z77Var != null) {
            boolean isEmpty = TextUtils.isEmpty(z77Var.z);
            z77 z77Var2 = this.W5;
            if (!isEmpty) {
                charSequence = z77Var2.z;
            } else {
                charSequence = z77Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = tq4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    tq4[] tq4VarArr = (tq4[]) spanned.getSpans(0, spanned.length(), tq4.class);
                    for (tq4 tq4Var : tq4VarArr) {
                        if (tq4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(tq4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(tq4Var.b.date));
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
                        le9Var.a(pb2Var2);
                        y78 y78Var = new y78(le9Var, pb2Var2, (byte) 25);
                        le9Var.a.put(pb2Var2, y78Var);
                        if (j8 > 0) {
                            pm.i3(y78Var, j8);
                        } else {
                            pm.h3(y78Var);
                        }
                    }
                }
            }
        }
    }

    public final void z4(int i, int i2) {
        ArrayList arrayList;
        x77 x77Var = this.s3;
        nc2 nc2Var = this.Vb;
        if (x77Var != null && (arrayList = x77Var.f) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                w77 w77Var = (w77) obj;
                ArrayList arrayList2 = w77Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((ssa) obj2).i((i - w77Var.t(this.s3.f, nc2Var)) - this.y3, getWidth(), (i2 - w77Var.t(this.s3.f, nc2Var)) - this.z3);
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
                ((ssa) obj3).i(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            ArrayList arrayList4 = getMessageObject().C2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                w77 w77Var2 = (w77) obj4;
                ArrayList arrayList5 = w77Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((ssa) obj5).i((i - w77Var2.t(getMessageObject().C2, nc2Var)) - this.x0, getWidth(), (i2 - w77Var2.t(getMessageObject().C2, nc2Var)) - this.x0);
                }
            }
        }
    }

    @Override
    public final void G0(float f, int i) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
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
        c77 c77Var = this.T6;
        int i4 = this.O0;
        int i5 = this.P0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = pm.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.Q0;
                c77Var.p((int) (i + f), i3, i2, (int) f, this.Qb, this.Rb, this.H, (this.I && this.Vb.A0 == 1.0f) ? false : true);
                c77Var.u = t2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.Q0;
        c77Var.p((int) (i + f2), i3, i2, (int) f2, this.Qb, this.Rb, this.H, (this.I && this.Vb.A0 == 1.0f) ? false : true);
        c77Var.u = t2();
    }

    public hc2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
