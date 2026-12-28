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
public class od2 extends hh0 implements w6a, du5, yt3, jhe, uv7, kc4, cr5, f16 {
    public static final float[] Ee = new float[8];
    public static TextPaint Fe;
    public static TextPaint Ge;
    public static TextPaint He;
    public static TextPaint Ie;
    public static TextPaint Je;
    public int A0;
    public boolean A1;
    public ud2 A2;
    public int A3;
    public final hd6 A4;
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
    public d8b B8;
    public float B9;
    public final float[] Ba;
    public int Bb;
    public x97[] Bc;
    public ad6 Bd;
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
    public final sn Ce;
    public int D0;
    public long D1;
    public int D2;
    public StaticLayout D3;
    public final ArrayList D4;
    public int D5;
    public boolean D6;
    public int D7;
    public wu9 D8;
    public boolean D9;
    public int Da;
    public int Db;
    public boolean Dc;
    public final RectF Dd;
    public TL_stars.StarGift De;
    public boolean E0;
    public boolean E1;
    public int E2;
    public uo E3;
    public qh6 E4;
    public boolean E5;
    public boolean E6;
    public int E7;
    public qfe E8;
    public boolean E9;
    public String Ea;
    public boolean Eb;
    public int Ec;
    public Paint Ed;
    public boolean F0;
    public boolean F1;
    public int F2;
    public uo F3;
    public ArrayList F4;
    public String F5;
    public int F6;
    public boolean F7;
    public qfe F8;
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
    public final vd2 Hb;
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
    public final cd2 I7;
    public en8 I8;
    public StaticLayout I9;
    public qzc Ia;
    public boolean Ib;
    public Drawable Ic;
    public float Id;
    public boolean J;
    public int J0;
    public byte J1;
    public boolean J2;
    public qfe J3;
    public final dd2 J4;
    public int J5;
    public boolean J6;
    public final sd0 J7;
    public boolean J8;
    public int J9;
    public tub Ja;
    public boolean Jb;
    public Paint Jc;
    public float Jd;
    public boolean K;
    public int K0;
    public float K1;
    public l61 K2;
    public qfe K3;
    public final d7a K4;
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
    public qfe L3;
    public final u7 L4;
    public boolean L5;
    public boolean L6;
    public boolean L7;
    public boolean L8;
    public final StaticLayout[] L9;
    public String La;
    public final sn Lb;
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
    public h64 Mb;
    public float Mc;
    public int Md;
    public ra7 N;
    public boolean N0;
    public long N1;
    public final ld2[] N2;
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
    public ua7 Nd;
    public oa7 O;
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
    public final bd2 Ob;
    public id2 Oc;
    public boolean Od;
    public boolean P;
    public int P0;
    public byte P1;
    public final RectF P2;
    public boolean P3;
    public uc2 P4;
    public yc2 P5;
    public int P6;
    public Drawable[] P7;
    public int P8;
    public int P9;
    public an Pa;
    public int Pb;
    public id2 Pc;
    public boolean Pd;
    public final dha Q;
    public float Q0;
    public TLRPC.Document Q1;
    public final int[] Q2;
    public int Q3;
    public vc2 Q4;
    public int Q5;
    public nd2 Q6;
    public int[] Q7;
    public final Rect Q8;
    public int Q9;
    public an Qa;
    public int Qb;
    public CharSequence Qc;
    public long Qd;
    public final jd9 R;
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
    public qzc Ra;
    public float Rb;
    public boolean Rc;
    public long Rd;
    public final a55 S;
    public boolean S0;
    public bl2 S1;
    public SpannableStringBuilder S2;
    public int S3;
    public double S4;
    public boolean S5;
    public boolean S6;
    public Drawable S7;
    private final Path S8;
    public float S9;
    public qzc Sa;
    public boolean Sb;
    public boolean Sc;
    public long Sd;
    public final c55 T;
    public final RadialProgress2 T0;
    public int T1;
    public boolean T2;
    public int T3;
    public int T4;
    public int T5;
    public x97 T6;
    public int T7;
    public final float[] T8;
    public float T9;
    public tub Ta;
    public ValueAnimator Tb;
    public int Tc;
    public final RectF Td;
    public boolean U;
    public final RadialProgress2 U0;
    public boolean U1;
    public boolean U2;
    public int U3;
    public int U4;
    public pxa U5;
    public x97 U6;
    public boolean U7;
    public sn U8;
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
    public ad6 V8;
    public int V9;
    public String Va;
    public final bd2 Vb;
    public int Vc;
    public boolean Vd;
    public qfe W;
    public final int[] W0;
    public boolean W1;
    public boolean W2;
    public boolean W3;
    public final ArrayList W4;
    public xa7 W5;
    public int W6;
    public boolean W7;
    public qh6 W8;
    public int W9;
    public boolean Wa;
    public final SparseArray Wb;
    public id2 Wc;
    public final RectF Wd;
    public final cd2 X0;
    public boolean X1;
    public boolean X2;
    public boolean X3;
    public float X4;
    public xa7 X5;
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
    public ra7 Y5;
    public int Y6;
    public StaticLayout Y7;
    public boolean Y8;
    public int Y9;
    public boolean Ya;
    public boolean Yb;
    public final AtomicReference Yc;
    public qfe Yd;
    public ColorMatrixColorFilter Z0;
    public int Z1;
    public ed2 Z2;
    public int Z3;
    public int Z4;
    public boolean Z5;
    public int Z6;
    public StaticLayout Z7;
    public byte Z8;
    public CharSequence Z9;
    public jn Za;
    public float Zb;
    public long Zc;
    public pa9 Zd;
    public ad6 a0;
    public final sd0 a1;
    public int a2;
    public int a3;
    public int a4;
    public float a5;
    public boolean a6;
    public boolean a7;
    public final AtomicReference a8;
    public boolean a9;
    public boolean aa;
    public jn ab;
    public float ac;
    public int ad;
    public int ae;
    public CornerPathEffect b0;
    public rd2 b1;
    public int b2;
    public wu9 b3;
    public int b4;
    public boolean b5;
    public boolean b6;
    public a3f b7;
    public final ImageReceiver b8;
    public byte b9;
    public boolean ba;
    public jn bb;
    public float bc;
    public int bd;
    public Paint be;
    public int c0;
    public dd1 c1;
    public int c2;
    public boolean c3;
    public byte c4;
    public boolean c5;
    public boolean c6;
    public a3f c7;
    public int c8;
    public boolean c9;
    public Paint ca;
    public jn cb;
    public float cc;
    public int cd;
    public Paint ce;
    public long d0;
    public Paint d1;
    public int d2;
    public boolean d3;
    public int d4;
    public boolean d5;
    public vj5 d6;
    public int d7;
    public int d8;
    public boolean d9;
    Path da;
    public jn db;
    public long dc;
    public int dd;
    public final l61 de;
    public boolean e;
    public qfe e0;
    public pa9 e1;
    public int e2;
    public int e3;
    public boolean e4;
    public boolean e5;
    public AnimatorSet e6;
    public boolean e7;
    public float e8;
    public boolean e9;
    public yw9 ea;
    public l61 eb;
    public float ec;
    public float ed;
    public float ee;
    public boolean f;
    public ad6 f0;
    public Paint f1;
    public int f2;
    public wu9 f3;
    public boolean f4;
    public boolean f5;
    public final int f6;
    public boolean f7;
    public int f8;
    public byte f9;
    private Path fa;
    public l61 fb;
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
    public l61 gb;
    public boolean gc;
    public r60 gd;
    public Paint ge;
    public int h;
    public int h0;
    public Paint h1;
    public float h2;
    public wu9 h3;
    public final RectF h4;
    public boolean h5;
    public boolean h6;
    public float h7;
    public int h8;
    private Path h9;
    public final zc2 ha;
    public float hb;
    public float hc;
    public fha hd;
    public float he;
    public ete i0;
    public tbb i1;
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
    public final qw9 j3;
    public TLObject j4;
    public int j5;
    public byte[] j6;
    public int j7;
    public int j8;
    public float[] j9;
    public final float[] ja;
    public wu9 jb;
    public float jc;
    public boolean jd;
    public ua7 je;
    public inb k0;
    public float k1;
    public StaticLayout k2;
    public StaticLayout k3;
    public TLRPC.PhotoSize k4;
    public float k5;
    public byte[] k6;
    public boolean k7;
    public boolean k8;
    public float[] k9;
    public pxa ka;
    private Path kb;
    public int kc;
    public hp7 kd;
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
    public final w97 mc;
    public final wc2 md;
    public final qy1 me;
    public ua4 n;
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
    public jaf nc;
    public Runnable nd;
    public RectF ne;
    public l61 o0;
    public CheckBoxBase o1;
    public float o2;
    public td2 o3;
    public String o4;
    public int o5;
    public boolean o6;
    public ew5 o7;
    public boolean o8;
    public float o9;
    public float oa;
    public float ob;
    public fd2 oc;
    public Runnable od;
    private final Path oe;
    public an p0;
    public CheckBoxBase p1;
    public boolean p2;
    public int p3;
    public boolean p4;
    public ojc p5;
    public boolean p6;
    public qh6 p7;
    public sn p8;
    public StaticLayout p9;
    public oxa pa;
    public float pb;
    public wie pc;
    public int pd;
    public ColorFilter[] pe;
    public boolean q0;
    public boolean q1;
    public l61 q2;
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
    public hd2 rb;
    public final w37 rc;
    public boolean rd;
    public Paint re;
    public bl1 s;
    public int s0;
    public float s1;
    public StaticLayout s2;
    public ua7 s3;
    public long s4;
    public zne s5;
    public boolean s6;
    public ImageReceiver[] s7;
    public TLRPC.PhotoSize s8;
    public boolean s9;
    public float[] sa;
    public final q97 sb;
    public final ArrayList sc;
    public float sd;
    public boolean se;
    public int t0;
    public long t1;
    public StaticLayout t2;
    public ua7 t3;
    public long t4;
    public sn t5;
    public boolean t6;
    public sd0[] t7;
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
    public aa9 u3;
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
    public qd2 v0;
    public fe0 v1;
    public float v2;
    public CharSequence v3;
    public boolean v4;
    public int v5;
    public boolean v6;
    public StaticLayout v7;
    public ij9 v8;
    public final RectF v9;
    public float va;
    public int vb;
    public v37 vc;
    public boolean vd;
    public final RectF ve;
    public final mk4 w;
    public sd2 w0;
    public so2 w1;
    public float w2;
    public ua7 w3;
    public nn w4;
    public boolean w5;
    public boolean w6;
    public co w7;
    public ij9 w8;
    public l61 w9;
    public StaticLayout wa;
    public int wb;
    public final wc2 wc;
    public lnb wd;
    public boolean we;
    public boolean x;
    public int x0;
    public lt4 x1;
    public boolean x2;
    public int x3;
    public ld6 x4;
    public boolean x5;
    public boolean x6;
    public boolean x7;
    public ij9 x8;
    public RectF x9;
    public int xa;
    public int xb;
    public final wc2 xc;
    public int xd;
    public float xe;
    public final fo0 y;
    public int y0;
    public boolean y1;
    public RectF y2;
    public float y3;
    public ta7 y4;
    public float y5;
    public boolean y6;
    public int y7;
    public ij9 y8;
    public lo0 y9;
    public String ya;
    public float yb;
    public long yc;
    public id2 yd;
    public float ye;
    public int z0;
    public boolean z1;
    public pd2 z2;
    public float z3;
    public int z4;
    public int z5;
    public long z6;
    public int z7;
    public ij9 z8;
    public int z9;
    public pxa za;
    public boolean zb;
    public float zc;
    public StaticLayout zd;
    public int ze;

    public od2(Context context, int i, boolean z, w37 w37Var, wie wieVar) {
        super(context);
        boolean z2;
        this.f = true;
        this.w = new mk4((byte) 27);
        h63 h63Var = h63.h;
        this.y = new fo0(0, this, h63Var, 380L, false);
        dha dhaVar = new dha(null);
        this.Q = dhaVar;
        this.R = new jd9(this, dhaVar);
        this.S = new a55(this);
        this.T = new c55(this);
        this.G0 = new Rect();
        this.K0 = -1;
        this.L0 = -1;
        this.W0 = new int[4];
        this.M2 = new Drawable[2];
        this.N2 = new ld2[2];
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
        this.A4 = new hd6(this);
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
        this.ha = new zc2(this);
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
        this.Hb = new vd2(this);
        this.Lb = new sn(200L, this, h63.g);
        this.Ob = new bd2(this, (byte) 0);
        this.Vb = new bd2(this, (byte) 1);
        this.Wb = new SparseArray();
        this.kc = -1;
        this.mc = new w97();
        this.sc = new ArrayList();
        this.tc = new Stack();
        this.uc = new Path();
        this.wc = new wc2(this, (byte) 2);
        this.xc = new wc2(this, (byte) 3);
        this.Ec = -1;
        this.Hc = false;
        this.Kc = new Path();
        this.Yc = new AtomicReference();
        this.Zc = -1L;
        this.ld = false;
        this.md = new wc2(this, (byte) 0);
        this.vd = true;
        this.Cd = new Path();
        this.Dd = new RectF();
        this.Fd = new Path();
        this.Md = -1;
        this.Td = new RectF();
        this.Ud = new RectF();
        this.Wd = new RectF();
        this.de = new l61(this);
        this.he = 1.0f;
        this.me = new qy1(Float.class, "animationOffsetX", (byte) 1);
        this.oe = new Path();
        this.ve = new RectF();
        this.Ce = new sn(this, 0L, 240L, h63Var);
        this.g6 = i;
        this.pc = wieVar;
        dhaVar.b = wieVar;
        this.qc = z;
        this.rc = w37Var;
        if (w37Var == null) {
            this.rc = new w37(context, (byte) 26);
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
        cd2 cd2Var = new cd2(this);
        this.I7 = cd2Var;
        cd2Var.C1 = true;
        cd2Var.o0(nm.M(21.0f));
        this.J7 = new sd0((wie) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b8 = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.o0(nm.M(4.0f));
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.N7 = imageReceiver2;
        imageReceiver2.C1 = true;
        imageReceiver2.o0(nm.M(26.1f));
        this.f6 = au3.q(i).k();
        this.a1 = new sd0((wie) null);
        cd2 cd2Var2 = new cd2(this, this);
        this.X0 = cd2Var2;
        cd2Var2.C1 = true;
        cd2Var2.p0 = true;
        cd2Var2.k1 = this;
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.Y0 = imageReceiver3;
        imageReceiver3.C1 = true;
        imageReceiver3.p0 = true;
        this.T0 = new RadialProgress2(this, wieVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wieVar);
        this.U0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(nm.M(15.0f));
        dd2 dd2Var = new dd2(this, this);
        this.J4 = dd2Var;
        dd2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        sn snVar = new sn(125L, 600L, h63Var);
        obj.v = snVar;
        obj.w = 1.0f;
        sn snVar2 = new sn(150L, h63.f);
        obj.B = snVar2;
        obj.J = false;
        if (d7a.N == null) {
            d7a.N = new Paint(1);
            d7a.O = new Paint(1);
            Paint paint = d7a.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            d7a.O.setStyle(style);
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
        drawable2.n = wieVar;
        drawable2.j = this;
        this.j3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static StaticLayout O1(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3, int i4) {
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
        return t8b.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, nm.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static boolean P2(id2 id2Var, float f, float f2) {
        RectF rectF = id2Var.d;
        if (f >= rectF.left - nm.M(6.0f) && f <= rectF.right + nm.M(6.0f) && f2 >= rectF.top - nm.M(4.0f) && f2 <= rectF.bottom + nm.M(4.0f)) {
            return true;
        }
        return false;
    }

    public static int Q1(oa7 oa7Var) {
        int i = 0;
        if (oa7Var != null) {
            if ((oa7Var.l & 2) == 0) {
                i = nm.M(4.0f);
            }
            if ((oa7Var.l & 1) == 0) {
                return nm.M(4.0f) + i;
            }
        }
        return i;
    }

    public static int R1(StaticLayout staticLayout) {
        if (staticLayout.getLineCount() <= 0) {
            return 0;
        }
        return (int) Math.ceil(staticLayout.getLineWidth(0));
    }

    public static void S3(ed2 ed2Var, ua7 ua7Var, int i, boolean z) {
        StaticLayout staticLayout;
        if (ua7Var != null) {
            ArrayList arrayList = ua7Var.f;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    ed2Var.f(((ta7) arrayList.get(0)).e, z);
                    return;
                }
                ed2Var.b = aje.i2;
                CharSequence charSequence = ua7Var.a;
                if (charSequence == null) {
                    charSequence = "";
                }
                CharSequence charSequence2 = charSequence;
                if (i <= 0) {
                    Point point = nm.q;
                    i = Math.min(point.x, point.y);
                }
                int i2 = i;
                TextPaint textPaint = ed2Var.b;
                if (textPaint == null) {
                    textPaint = ed2Var.a;
                }
                TextPaint textPaint2 = textPaint;
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint2, i2).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
                } else {
                    staticLayout = new StaticLayout(charSequence2, textPaint2, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                ed2Var.f(staticLayout, z);
                return;
            }
        }
        ed2Var.f(null, z);
    }

    public static android.graphics.PointF W1(int r3, int r4, int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.W1(int, int, int, int):android.graphics.PointF");
    }

    public static void a1(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((nm.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static boolean a3(String str) {
        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_channel_direct".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_aicomposetone".equals(str)) {
            return false;
        }
        return true;
    }

    public static int[] d2(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        she sheVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof f3f) && (sheVar = ((f3f) characterStyle).a) != null && (messageEntity = sheVar.d) != null) {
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

    public static String e4(xa7 xa7Var, xa7 xa7Var2, boolean z, int i) {
        TLRPC.Message message;
        hfc hfcVar;
        if (!xa7Var.w1 && !xa7Var.D4() && !xa7.n4(xa7Var.k) && !xa7.q5(xa7Var.k)) {
            if (!xa7Var.r1 || xa7Var.k.date != 2147483646) {
                if (xa7Var.V != 0) {
                    return ki6.T(xa7Var.V) + ", " + ki6.D0().o0().format(xa7Var.V * 1000);
                } else if (xa7Var.k2) {
                    return ki6.T(xa7Var2.k.date) + ", " + ki6.D0().o0().format(xa7Var2.k.date * 1000);
                } else if (z) {
                    if (gj7.w1(xa7Var.K1).r4.l0.f) {
                        if (i == 0 && xa7Var.l3()) {
                            i = ConnectionsManager.getInstance(xa7Var.K1).getCurrentTime();
                        }
                        return ki6.L(i);
                    }
                    return ki6.M0(2131751133, null) + " " + ki6.D0().o0().format(xa7Var2.k.date * 1000);
                } else if (xa7Var.o2 && (hfcVar = (message = xa7Var.k).fwd_from) != null && ((hfcVar.date != 0 || hfcVar.saved_date != 0) && !(xa7.s1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    hfc hfcVar2 = xa7Var.k.fwd_from;
                    int i2 = hfcVar2.saved_date;
                    if (i2 == 0) {
                        i2 = hfcVar2.date;
                    }
                    return ki6.O(i2);
                } else {
                    return ki6.D0().o0().format(xa7Var2.k.date * 1000);
                }
            }
            return "";
        }
        return "";
    }

    public static SpannableStringBuilder f4(CharSequence charSequence) {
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
        xa7 xa7Var;
        qzc qzcVar = this.Ia;
        if (qzcVar != null) {
            return fj3.c(qzcVar);
        }
        if (this.Ja != null && (xa7Var = this.W5) != null && xa7.E0(xa7Var.k) != 1271266957 && this.Ja.signature_profiles) {
            long n = fj3.n(this.W5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.g6;
            if (i >= 0) {
                qzc b2 = gj7.w1(i2).b2(Long.valueOf(n));
                if (b2 != null) {
                    return fj3.c(b2);
                }
            } else {
                tub O0 = gj7.w1(i2).O0(Long.valueOf(-n));
                if (O0 != null) {
                    return fj3.c(O0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        qzc qzcVar = this.Ia;
        if (qzcVar != null) {
            return n6f.r(qzcVar);
        }
        tub tubVar = this.Ja;
        xa7 xa7Var = this.W5;
        if (tubVar != null) {
            if (xa7Var != null && xa7.E0(xa7Var.k) != 1271266957 && this.Ja.signature_profiles) {
                long n = fj3.n(this.W5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.g6;
                if (i >= 0) {
                    qzc b2 = gj7.w1(i2).b2(Long.valueOf(n));
                    if (b2 != null) {
                        return n6f.r(b2);
                    }
                } else {
                    tub O0 = gj7.w1(i2).O0(Long.valueOf(-n));
                    if (O0 != null) {
                        return O0.title;
                    }
                }
            }
            return this.Ja.title;
        } else if (xa7Var != null && xa7Var.D4()) {
            return this.W5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        xa7 xa7Var;
        qzc qzcVar = this.Ia;
        if (qzcVar != null) {
            Long h = n6f.h(qzcVar);
            qzc qzcVar2 = this.Ia;
            if (h != null) {
                TLRPC.EmojiStatus emojiStatus = qzcVar2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Oa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug;
                }
                return h;
            } else if (qzcVar2.premium) {
                return a.b.getDrawable(2131232322).mutate();
            } else {
                return null;
            }
        } else if (this.Ja != null && (xa7Var = this.W5) != null && xa7.E0(xa7Var.k) != 1271266957 && this.Ja.signature_profiles) {
            long n = fj3.n(this.W5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.g6;
            if (i >= 0) {
                qzc b2 = gj7.w1(i2).b2(Long.valueOf(n));
                if (b2 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = b2.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Oa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return n6f.h(b2);
            }
            tub O0 = gj7.w1(i2).O0(Long.valueOf(-n));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = O0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Oa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(fj3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (C2()) {
            return nm.M(24.0f);
        }
        if (Z3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return nm.M(f);
    }

    private static TextPaint getCompactAdminPaint() {
        TextPaint textPaint = Je;
        if (textPaint == null) {
            textPaint = new TextPaint(aje.O2);
            Je = textPaint;
        }
        textPaint.setTypeface(aje.O2.getTypeface());
        Je.setTextSize(aje.O2.getTextSize() - nm.M(1.5f));
        return Je;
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
        ta7 ta7Var = (ta7) h50.g(1, arrayList);
        StaticLayout staticLayout = ta7Var.e;
        if (staticLayout != null && staticLayout.getLineCount() != 0 && this.U9.getLineCount() != 0) {
            int lineCount = ta7Var.e.getLineCount() - 1;
            vd2 vd2Var = this.Hb;
            float r = ta7Var.r(arrayList, vd2Var) + this.x0 + ta7Var.f + vd2Var.k0;
            boolean z = this.k7;
            StaticLayout staticLayout2 = ta7Var.e;
            if (z) {
                lineBaseline = nm.M(2.0f) + staticLayout2.getLineBottom(lineCount);
            } else {
                lineBaseline = staticLayout2.getLineBaseline(lineCount) - this.U9.getLineBaseline(0);
            }
            return r + lineBaseline;
        }
        return (this.m7 - nm.M(7.5f)) - this.U9.getHeight();
    }

    private int getCompactHeaderAboveNameHeight() {
        if (this.Uc) {
            return 0;
        }
        return this.Tc;
    }

    private int getCompactHeaderColor() {
        return aje.u0(aje.z6, this.pc);
    }

    private static int getCompactHeaderTextShrink() {
        return nm.M(1.0f);
    }

    private int getCompactInShift() {
        if (C2()) {
            return (((getCompactAvatarColumnWidth() + nm.M(12.0f)) + getCompactWideInset()) - nm.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameLift() {
        if (n2()) {
            return nm.M(2.0f);
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (H2() && (i = this.V9) > 0) {
            return nm.M(8.0f) + i + getCompactPaidShift();
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.F9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.Na != 0) {
            compactLeft += nm.M(20.0f);
        }
        if (this.p9 != null) {
            compactLeft += this.q9;
        }
        if (this.Ma != null && this.Z6 <= 0) {
            compactLeft += nm.M(1.0f) + (nm.M(20.0f) - nm.M(2.0f));
        }
        if (this.u9 != null) {
            int i = 0;
            float lineWidth = this.u9.getLineWidth(0) + nm.M(8.0f);
            if (l2()) {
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
        float M = ((nm.M(f) + getCompactHeaderAboveNameHeight()) - getCompactNameLift()) + this.Hb.k0;
        StaticLayout staticLayout = this.p9;
        if (staticLayout != null && this.U9 != null && staticLayout.getLineCount() > 0 && this.U9.getLineCount() > 0) {
            M += this.p9.getLineBaseline(0) - this.U9.getLineBaseline(0);
        }
        ra7 ra7Var = this.N;
        if (ra7Var != null) {
            qa7 qa7Var = ra7Var.m;
            if (qa7Var.j) {
                return (qa7Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactPaidShift() {
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7.E0(xa7Var.k) < 0 && getStarsPrice() > 0) {
            return nm.M(2.0f);
        }
        return 0;
    }

    private int getCompactReactionsGap() {
        if (C2()) {
            return nm.M(6.0f);
        }
        return 0;
    }

    private int getCompactReactionsTrimDp() {
        if (C2() && this.W5 != null && this.N == null && !this.R.p && !this.F7) {
            return 1;
        }
        return 0;
    }

    private int getCompactSideButtonColumn() {
        xa7 xa7Var;
        if (this.Xb && this.Z8 != 0 && (xa7Var = this.W5) != null && xa7Var.g5()) {
            return nm.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (C2()) {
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
            if (B2()) {
                left = this.ye;
            } else {
                left = getLeft();
            }
            return compactContentWidth - left;
        }
        return getCompactRight();
    }

    private int getCompactWideInset() {
        if (C2()) {
            return this.W5.B0();
        }
        return 0;
    }

    private hw1 getDraftMessageMeasureController() {
        hd2 hd2Var = this.rb;
        if (hd2Var != null) {
            return hd2Var.R();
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

    private so2 getForwardVerifiedSpan() {
        so2 so2Var = this.w1;
        if (so2Var == null) {
            vo2 vo2Var = new vo2(getContext().getResources().getDrawable(2131232831).mutate(), getContext().getResources().getDrawable(2131232832).mutate());
            vo2Var.x = true;
            so2Var = new so2(0, vo2Var);
            this.w1 = so2Var;
            so2Var.d = false;
        }
        ((vo2) so2Var.c).b.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.u9, this.pc), PorterDuff.Mode.MULTIPLY));
        this.w1.c((int) (aje.R2.getTextSize() * 0.95f));
        return this.w1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.t1) {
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
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.c3()) {
            return 20;
        }
        return 16;
    }

    private float getNameAvatarOffset() {
        float f;
        if (D2()) {
            f = getNameAvatarCompactSize() + 5;
        } else {
            f = 32.33f;
        }
        return nm.M(f);
    }

    private int getNameHeight() {
        int i;
        xa7 xa7Var;
        if (this.F9 && !D2()) {
            if (this.u9 == null) {
                return nm.M(31.0f);
            }
            return nm.M(37.66f);
        }
        if (C2() && (xa7Var = this.W5) != null && xa7Var.a3()) {
            i = nm.M(2.0f);
        } else {
            i = 0;
        }
        return ((int) (aje.Q2.getTextSize() + nm.M(5.0f))) + i;
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        vd2 vd2Var = this.Hb;
        boolean z = vd2Var.S2;
        boolean z2 = this.F9;
        float f3 = 0.0f;
        if (z) {
            f = nm.X1(!z2, z2, vd2Var.N1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = aje.Q2.getTextSize() + nm.M(5.0f);
        if (this.u9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = nm.M(f2);
        if (!D2()) {
            f3 = f;
        }
        return nm.V1(textSize, M, f3);
    }

    private ArrayList<cic> getRecentRepliers() {
        vfc vfcVar;
        ra7 ra7Var = this.N;
        if (ra7Var != null && !ra7Var.d.isEmpty() && (vfcVar = ((xa7) this.N.d.get(0)).k.replies) != null) {
            return vfcVar.recent_repliers;
        }
        vfc vfcVar2 = this.W5.k.replies;
        if (vfcVar2 != null) {
            return vfcVar2.recent_repliers;
        }
        return null;
    }

    private xx9 getRoundVideoTimeline() {
        TLRPC.Document document;
        xa7 xa7Var = this.W5;
        if (xa7Var != null) {
            document = xa7Var.I0();
        } else {
            document = null;
        }
        if (document == null) {
            return null;
        }
        return this.W5.W1(wx9.a(document.id));
    }

    private int getSelectionOverlayColor() {
        int i;
        wie wieVar = this.pc;
        if (wieVar == null) {
            return 0;
        }
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.a4()) {
            i = aje.Jc;
        } else {
            i = aje.ma;
        }
        return wieVar.h(i);
    }

    private int[] getSpokenWords() {
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.k != null && xa7Var.g5() && !xa7Var.M2) {
            return xa7Var.k.voiceTranscriptionWords;
        }
        return null;
    }

    private float getUseTranscribeButtonProgress() {
        vd2 vd2Var = this.Hb;
        boolean z = vd2Var.q1;
        boolean z2 = this.O4;
        if (z) {
            float f = vd2Var.N1;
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
        xa7 xa7Var = this.W5;
        if (xa7Var != null && this.P1 == 3 && this.s3 != null && !this.z1 && this.N == null && xa7Var.g5()) {
            float c = this.s3.c(this.Hb) - nm.M(48.0f);
            if (c > 0.0f && R2()) {
                return emb.z(-this.bd, getVoiceHeaderTop(), c, 0.0f);
            }
        }
        return 0.0f;
    }

    public static boolean i3() {
        return crh.e(2);
    }

    public static StaticLayout j3(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder f4 = f4(charSequence);
        if (f4 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(f4, textPaint, i, truncateAt);
            int M = nm.M(2.0f) + Math.max(1, (int) Math.ceil(Math.max(textPaint.measureText(ellipsize, 0, ellipsize.length()), Layout.getDesiredWidth(ellipsize, textPaint))));
            return t8b.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    public static void k4() {
        if (Fe == null) {
            TextPaint textPaint = new TextPaint(1);
            Fe = textPaint;
            Ge = emb.i(textPaint, 1);
            TextPaint textPaint2 = new TextPaint(1);
            He = textPaint2;
            Ie = emb.i(textPaint2, 1);
        }
        float textSize = aje.i2.getTextSize() * 0.75f;
        Fe.setTextSize(textSize);
        Ge.setTextSize(textSize);
        He.setTextSize(aje.S2.getTextSize() - getCompactHeaderTextShrink());
        Ie.setTextSize(aje.T2.getTextSize() - getCompactHeaderTextShrink());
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

    public static jd2 y0(int i, String str, int i2, float f) {
        jd2 jd2Var = new jd2();
        jd2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, aje.G2, i2, TextUtils.TruncateAt.END), aje.G2, nm.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        jd2Var.d = staticLayout;
        jd2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            jd2Var.c = ((float) (jd2Var.b - Math.ceil(jd2Var.d.getLineWidth(0)))) / 2.0f;
            jd2Var.c -= (int) jd2Var.d.getLineLeft(0);
        }
        return jd2Var;
    }

    public static boolean y2(float f, float f2, float f3, float f4) {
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

    @Override
    public final void A(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.A(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final void A0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.A0(long, long):void");
    }

    public final void A1(Canvas canvas, ua7 ua7Var, Path path, boolean z, float f, float f2, float f3) {
        CornerPathEffect cornerPathEffect;
        float f4;
        int i;
        if (!path.isEmpty() && f2 > 0.0f) {
            RectF rectF = this.Dd;
            path.computeBounds(rectF, false);
            canvas.save();
            canvas.scale(f, f, rectF.centerX(), rectF.centerY());
            this.Ed.setColor(aje.q1(f2 * f3, this.Kd));
            Paint paint = this.Ed;
            if (z) {
                cornerPathEffect = ad6.c();
            } else {
                cornerPathEffect = null;
            }
            paint.setPathEffect(cornerPathEffect);
            canvas.drawPath(path, this.Ed);
            canvas.clipRect(rectF);
            canvas.clipPath(path);
            float f5 = 1.0f / f;
            canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
            ArrayList arrayList = ua7Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ta7 ta7Var = (ta7) obj;
                StaticLayout staticLayout = ta7Var.e;
                if (staticLayout != null) {
                    TextPaint paint2 = staticLayout.getPaint();
                    int color = paint2.getColor();
                    paint2.setColor(aje.q1(f3, ro2.f(f2, ro2.p(color, 255), this.Ld)));
                    canvas.save();
                    if (ta7Var.n()) {
                        float f6 = ua7Var.e;
                        if (ta7Var.M) {
                            i = nm.M(10.0f);
                        } else {
                            i = 0;
                        }
                        f4 = f6 - i;
                    } else {
                        f4 = 0.0f;
                    }
                    canvas.translate(-f4, ta7Var.r(ua7Var.f, this.Hb) + this.sd + ta7Var.f);
                    ta7Var.e.draw(canvas);
                    canvas.restore();
                    paint2.setColor(color);
                }
            }
            canvas.restore();
        }
    }

    public final void A2() {
        if (this.N != null && getParent() != null) {
            ((ViewGroup) getParent()).invalidate();
        }
        invalidate();
    }

    public final void A3(boolean z, boolean z2) {
        this.J6 = z;
        this.C6 = z2;
        p4();
        if (this.I4) {
            this.K4.o = K2();
        } else {
            this.J4.p = K2();
        }
        invalidate();
    }

    public final boolean B(MotionEvent motionEvent) {
        RectF rectF;
        hd2 hd2Var;
        wu9 wu9Var;
        boolean z = false;
        if (this.u9 != null && (rectF = this.x9) != null && (this.Ia != null || this.Ja != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) T1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.u9.getText());
                lo0[] lo0VarArr = (lo0[]) spannableString.getSpans(0, spannableString.length(), lo0.class);
                if (contains && lo0VarArr != null && lo0VarArr.length > 0) {
                    z = true;
                }
                this.d3 = z;
                if (z && (wu9Var = this.f3) != null) {
                    wu9Var.setHotspot((int) motionEvent.getX(), (int) T1(motionEvent));
                    this.f3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.d3 && (hd2Var = this.rb) != null) {
                    hd2Var.p(this);
                }
                wu9 wu9Var2 = this.f3;
                if (wu9Var2 != null) {
                    wu9Var2.setState(StateSet.NOTHING);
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
        long[] t = xt5.z().t(og4.D(document));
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
        Drawable g2;
        Drawable drawable;
        int u0;
        float f8;
        xa7 xa7Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.P1 != 7 || ((xa7Var = this.W5) != null && xa7Var.s4())) {
            photoBottom = getPhotoBottom() + this.z0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.R.i(this.Hb.N1) + nm.M(this.M ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - nm.M(8.5f);
        xa7 xa7Var2 = this.W5;
        float M4 = (xa7Var2 == null || !xa7Var2.X2()) ? 0.0f : nm.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            vo7 vo7Var = aje.y3;
            if (Z3()) {
                if (this.W5.e6()) {
                    f5 = 1.0f;
                    u0 = aje.u0(D2() ? aje.za : aje.Tc, this.pc);
                    int i2 = this.l7;
                    f8 = z5 ? 24.0f : 22.0f;
                    vo7Var.getClass();
                    f7 = 4.0f;
                    hh0.s(vo7Var, ((i2 - nm.M(f8)) - nm.M(12.0f)) + M4, (M3 - nm.M(12.0f)) + f2);
                    vo7Var.setAlpha((int) (this.q4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    u0 = aje.u0(aje.ed, this.pc);
                    int i3 = this.l7;
                    f8 = z5 ? 24.0f : 22.0f;
                    vo7Var.getClass();
                    hh0.s(vo7Var, ((i3 - nm.M(f8)) - nm.M(12.0f)) + M4, (M3 - nm.M(12.0f)) + f2);
                    vo7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                u0 = aje.u0(aje.yb, this.pc);
                vo7Var.getClass();
                f6 = 18.5f;
                hh0.s(vo7Var, (this.l7 - nm.M(18.5f)) - nm.M(12.0f), ((f3 - nm.M(8.5f)) - nm.M(12.0f)) + f2);
                vo7Var.setAlpha((int) (f10 * 255.0f));
            }
            vo7Var.a(u0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, vo7Var.getBounds().centerX(), vo7Var.getBounds().centerY());
            }
            vo7Var.draw(canvas);
            vo7Var.setAlpha(255);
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
            if (Z3()) {
                if (z6) {
                    canvas.save();
                }
                if (this.W5.e6()) {
                    drawable = g2("drawableMsgStickerCheck");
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
                        hh0.s(aje.z3, (this.l7 - nm.M(z5 ? 28.3f : 26.3f)) - aje.z3.getIntrinsicWidth(), (M3 - aje.z3.getIntrinsicHeight()) + f2);
                    } else {
                        hh0.s(aje.z3, (this.l7 - nm.M(z5 ? 23.5f : 21.5f)) - aje.z3.getIntrinsicWidth(), (M3 - aje.z3.getIntrinsicHeight()) + f2);
                    }
                    aje.z3.setAlpha((int) (this.q4 * 255.0f * f10));
                    drawable = aje.z3;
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
                    g2 = g2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    hh0.s(g2, ((this.l7 - nm.M(22.5f)) - g2.getIntrinsicWidth()) + M4, ((f3 - nm.M((this.I || this.H) ? 9.0f : 8.0f)) - g2.getIntrinsicHeight()) + f2);
                } else {
                    g2 = g2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    hh0.s(g2, ((this.l7 - nm.M(f6)) - g2.getIntrinsicWidth()) + M4, ((f3 - nm.M((this.I || this.H) ? 9.0f : 8.0f)) - g2.getIntrinsicHeight()) + f2);
                }
                g2.setAlpha((int) (f10 * 255.0f));
                if (z8) {
                    canvas.save();
                    canvas.scale(f9, f9, g2.getBounds().centerX(), g2.getBounds().centerY());
                }
                g2.draw(canvas);
                if (z8) {
                    canvas.restore();
                }
                if (z6) {
                    canvas.restore();
                }
                g2.setAlpha(255);
            }
        }
        if (z) {
            if (Z3()) {
                Drawable g22 = this.W5.e6() ? g2("drawableMsgStickerHalfCheck") : aje.A3;
                hh0.s(g22, ((this.l7 - nm.M(z5 ? 23.5f : 21.5f)) - g22.getIntrinsicWidth()) + M4, (M3 - g22.getIntrinsicHeight()) + f2);
                g22.setAlpha((int) (this.q4 * 255.0f * f10));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, g22.getBounds().centerX(), g22.getBounds().centerY());
                }
                g22.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                g22.setAlpha(255);
            } else {
                Drawable g23 = g2(z7 ? "drawableMsgOutHalfCheckSelected" : "drawableMsgOutHalfCheck");
                hh0.s(g23, (this.l7 - nm.M(18.0f)) - g23.getIntrinsicWidth(), ((f3 - nm.M((this.I || this.H) ? 9.0f : 8.0f)) - g23.getIntrinsicHeight()) + f2);
                g23.setAlpha((int) (f10 * 255.0f));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, g23.getBounds().centerX(), g23.getBounds().centerY());
                }
                g23.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                g23.setAlpha(255);
            }
        }
        if (z4) {
            boolean Z3 = Z3();
            int i4 = this.l7;
            if (Z3) {
                M = i4 - nm.M(34.5f);
                M2 = nm.M(26.5f);
            } else {
                M = i4 - nm.M(32.0f);
                if (!this.I && !this.H) {
                    f11 = 21.0f;
                }
                M2 = nm.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.i4;
            rectF.set((int) (M + M4), f12, nm.M(14.0f) + i, nm.M(14.0f) + f12);
            int alpha = aje.Z1.getAlpha();
            aje.Z1.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, nm.M(f5), nm.M(f5), aje.Z1);
            aje.Z1.setAlpha(alpha);
            hh0.s(aje.d4, nm.M(6.0f) + i, f12 + nm.M(2.0f));
            aje.d4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, aje.d4.getBounds().centerX(), aje.d4.getBounds().centerY());
            }
            aje.d4.draw(canvas);
            aje.d4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final boolean B2() {
        ra7 ra7Var;
        if (C2() && (ra7Var = this.N) != null && this.O != null && !ra7Var.b && !ra7Var.i) {
            return true;
        }
        return false;
    }

    public final void B3(boolean z, boolean z2, boolean z3) {
        xa7 xa7Var;
        if (z || !z3 || (xa7Var = this.W5) == null || !xa7Var.a0) {
            CheckBoxBase checkBoxBase = this.p1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.o1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            q97 q97Var = this.sb;
            float f = 0.0f;
            if (q97Var.e == z2) {
                if (q97Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    q97Var.d = f;
                    q97Var.f = false;
                    return;
                }
                return;
            }
            q97Var.e = z2;
            q97Var.f = z3;
            if (z3) {
                q97Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                q97Var.d = f;
            }
            q97Var.a();
            od2 od2Var = q97Var.m;
            if (od2Var != null) {
                od2Var.invalidate();
                if (od2Var.getParent() != null) {
                    ((ViewGroup) od2Var.getParent()).invalidate();
                }
            }
        }
    }

    public final boolean C(MotionEvent motionEvent) {
        hd2 hd2Var;
        if (this.u9 == null || (hd2Var = this.rb) == null || !hd2Var.c()) {
            return false;
        }
        boolean contains = this.v9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.w9 == null) {
            this.w9 = new l61(this);
        }
        if (motionEvent.getAction() == 0) {
            this.w9.c(contains);
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                this.w9.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.w9.i) {
                this.rb.O1(this);
            }
            this.w9.c(false);
        } else if (motionEvent.getAction() == 3) {
            this.w9.c(false);
        }
        return this.w9.i;
    }

    public final void C0(int i) {
        int i2;
        int u0;
        int i3;
        int i4;
        int i5;
        if (this.W5.T4()) {
            if (this.W5.b4()) {
                i5 = aje.Ib;
            } else {
                i5 = aje.vd;
            }
            u0 = aje.u0(i5, this.pc);
        } else {
            if (i == 0) {
                if (this.K5) {
                    if (this.W5.b4()) {
                        i3 = aje.Cb;
                    } else {
                        i3 = aje.id;
                    }
                    u0 = aje.u0(i3, this.pc);
                } else {
                    ij9 ij9Var = this.w8;
                    if (ij9Var != null) {
                        u0 = ij9Var.h();
                    } else {
                        ij9 ij9Var2 = this.y8;
                        if (ij9Var2 != null) {
                            u0 = ij9Var2.h();
                        }
                    }
                }
            }
            if (this.W5.b4()) {
                i2 = aje.Ib;
            } else {
                i2 = aje.vd;
            }
            u0 = aje.u0(i2, this.pc);
        }
        Drawable[] drawableArr = this.M2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            gd2 gd2Var = new gd2(this, i);
            ld2[] ld2VarArr = this.N2;
            ld2VarArr[i] = gd2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.W5.b4()) {
                i4 = aje.Ib;
            } else {
                i4 = aje.vd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{aje.u0(i4, this.pc) & 436207615}), null, ld2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            aje.G1(drawable, u0 & 436207615, true);
        }
        drawableArr[i].setVisible(true, false);
    }

    public void C1(float r18, android.graphics.Canvas r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.C1(float, android.graphics.Canvas, boolean):void");
    }

    public final boolean C2() {
        xa7 xa7Var;
        if (D2() && (xa7Var = this.W5) != null && !xa7Var.b4()) {
            return true;
        }
        return false;
    }

    public final boolean C3(boolean z) {
        ri7 ri7Var;
        od2 od2Var;
        if (this.W5.g3()) {
            Drawable s = this.X0.s();
            if (s instanceof oa9) {
                final oa9 oa9Var = (oa9) s;
                String F0 = this.W5.F0();
                TLRPC.TL_messages_stickerSet p0 = sy6.e0(this.g6).p0(F0);
                if (p0 == null) {
                    sy6.e0(this.g6).f1(F0, true, true);
                    return false;
                }
                int G0 = this.W5.G0();
                if ("🎰".equals(this.W5.F0())) {
                    if (G0 >= 0 && G0 <= 64) {
                        nva nvaVar = (nva) oa9Var;
                        if (nvaVar.W0 == null && !nvaVar.X0) {
                            int i = G0 - 1;
                            int T = nva.T(i & 3);
                            int T2 = nva.T((i >> 2) & 3);
                            int T3 = nva.T(i >> 4);
                            if (T == 4 && T2 == 4 && T3 == 4) {
                                T = 5;
                                T3 = 5;
                                T2 = 5;
                            }
                            nvaVar.d1 = T;
                            nvaVar.e1 = T2;
                            nvaVar.f1 = T3;
                            xa7 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            nvaVar.X0 = true;
                            od2Var = this;
                            Utilities.e.b(new ca5(nvaVar, p0, i2, messageObject, od2Var, z, (byte) 4));
                        } else {
                            od2Var = this;
                        }
                        if (od2Var.W5.a4()) {
                            oa9Var.O(Integer.MAX_VALUE, od2Var.Ob);
                        }
                        od2Var.W5.n1 = false;
                    } else {
                        od2Var = this;
                    }
                    if (oa9Var.o0 == null && !oa9Var.a1 && p0.documents.size() > 0) {
                        nva nvaVar2 = (nva) oa9Var;
                        if (nvaVar2.o0 == null && !nvaVar2.a1) {
                            nvaVar2.a1 = true;
                            Utilities.e.b(new qd7(nvaVar2, p0, od2Var.getMessageObject().K1, od2Var.getMessageObject(), od2Var, (byte) 28));
                            return true;
                        }
                    }
                } else {
                    if (oa9Var.o0 == null && !oa9Var.a1 && p0.documents.size() > 0) {
                        TLRPC.Document document = p0.documents.get(0);
                        og4.I(this.g6);
                        File M = og4.M(document, null, true, true);
                        if (oa9Var.o0 == null && !oa9Var.a1) {
                            final String z2 = nm.z2(M, 0);
                            if (TextUtils.isEmpty(z2)) {
                                au3.q(this.g6).a(og4.t(null, document), this.W5, this);
                                og4.I(this.g6).a0(document, p0, 1, 1);
                            } else {
                                oa9Var.a1 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final oa9 oa9Var2 = oa9Var;
                                                String str = z2;
                                                if (oa9Var2.Y0) {
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            oa9 oa9Var3 = oa9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    oa9Var3.a1 = false;
                                                                    if (!oa9Var3.X0 && oa9Var3.Y0) {
                                                                        oa9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    oa9Var3.g();
                                                                    oa9Var3.E();
                                                                    oa9Var3.t();
                                                                    return;
                                                                default:
                                                                    oa9Var3.X0 = false;
                                                                    if (!oa9Var3.a1 && oa9Var3.Y0) {
                                                                        oa9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                oa9Var2.W0 = RLottieNative.b(str, null, null, null);
                                                if (oa9Var2.W0 != null) {
                                                    i3 = oa9Var2.W0.a[0];
                                                }
                                                if (oa9Var2.W0 != null) {
                                                    int i4 = oa9Var2.W0.a[1];
                                                }
                                                nm.h3(new sk7(oa9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final oa9 oa9Var3 = oa9Var;
                                                oa9Var3.o0 = RLottieNative.b(z2, oa9Var3.e, null, null);
                                                nm.h3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        oa9 oa9Var32 = oa9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                oa9Var32.a1 = false;
                                                                if (!oa9Var32.X0 && oa9Var32.Y0) {
                                                                    oa9Var32.y(true);
                                                                    return;
                                                                }
                                                                oa9Var32.g();
                                                                oa9Var32.E();
                                                                oa9Var32.t();
                                                                return;
                                                            default:
                                                                oa9Var32.X0 = false;
                                                                if (!oa9Var32.a1 && oa9Var32.Y0) {
                                                                    oa9Var32.y(true);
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
                        au3.q(this.g6).v(this);
                    }
                    if (G0 >= 0 && G0 < p0.documents.size()) {
                        if (!z && this.W5.a4() && (ri7Var = (ri7) gj7.w1(this.g6).G3.get(F0)) != null && ri7Var.b == G0) {
                            oa9Var.O(ri7Var.a, this.Ob);
                        }
                        TLRPC.Document document2 = p0.documents.get(Math.max(G0, 0));
                        og4.I(this.g6);
                        File M2 = og4.M(document2, null, true, true);
                        if (oa9Var.W0 == null && !oa9Var.X0) {
                            final String z22 = nm.z2(M2, 0);
                            if (TextUtils.isEmpty(z22)) {
                                au3.q(this.g6).a(og4.t(null, document2), this.W5, this);
                                og4.I(this.g6).a0(document2, p0, 1, 1);
                                this.W5.n1 = false;
                            } else {
                                if (z && oa9Var.U == null && oa9Var.V == null && oa9Var.T == null) {
                                    oa9Var.N = (byte) 2;
                                    oa9Var.Z0 = true;
                                }
                                oa9Var.X0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final oa9 oa9Var2 = oa9Var;
                                                String str = z22;
                                                if (oa9Var2.Y0) {
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            oa9 oa9Var32 = oa9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    oa9Var32.a1 = false;
                                                                    if (!oa9Var32.X0 && oa9Var32.Y0) {
                                                                        oa9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    oa9Var32.g();
                                                                    oa9Var32.E();
                                                                    oa9Var32.t();
                                                                    return;
                                                                default:
                                                                    oa9Var32.X0 = false;
                                                                    if (!oa9Var32.a1 && oa9Var32.Y0) {
                                                                        oa9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                oa9Var2.W0 = RLottieNative.b(str, null, null, null);
                                                if (oa9Var2.W0 != null) {
                                                    i3 = oa9Var2.W0.a[0];
                                                }
                                                if (oa9Var2.W0 != null) {
                                                    int i4 = oa9Var2.W0.a[1];
                                                }
                                                nm.h3(new sk7(oa9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final oa9 oa9Var3 = oa9Var;
                                                oa9Var3.o0 = RLottieNative.b(z22, oa9Var3.e, null, null);
                                                nm.h3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        oa9 oa9Var32 = oa9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                oa9Var32.a1 = false;
                                                                if (!oa9Var32.X0 && oa9Var32.Y0) {
                                                                    oa9Var32.y(true);
                                                                    return;
                                                                }
                                                                oa9Var32.g();
                                                                oa9Var32.E();
                                                                oa9Var32.t();
                                                                return;
                                                            default:
                                                                oa9Var32.X0 = false;
                                                                if (!oa9Var32.a1 && oa9Var32.Y0) {
                                                                    oa9Var32.y(true);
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
                        au3.q(this.g6).v(this);
                        this.W5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean D(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.D(android.view.MotionEvent):boolean");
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
        this.Tb.setInterpolator(h63.f);
        this.Qb = i;
        this.Pb = i2;
        this.Tb.addUpdateListener(new e40(this, z, (byte) 2));
        this.Tb.addListener(new y7(this, z, (byte) 17));
        this.Sb = true;
        this.Tb.start();
    }

    public final void D1(Canvas canvas, float f, boolean z, float f2, StaticLayout staticLayout, float f3, boolean z2) {
        int i;
        float f4;
        vd2 vd2Var;
        cd2 cd2Var;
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
        od2 od2Var;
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
        vd2 vd2Var2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i6;
        Paint h2;
        float f11;
        float f12;
        int M3;
        boolean z16;
        float photoBottom;
        jd9 jd9Var;
        int i7;
        float f13;
        int i8;
        boolean z17;
        float f14;
        vd2 vd2Var3;
        float f15;
        float f16;
        boolean z18;
        int i9;
        boolean z19;
        boolean z20;
        boolean z21;
        xa7 xa7Var;
        xa7 xa7Var2;
        TextPaint textPaint;
        int i10;
        int i11;
        od2 od2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!od2Var2.aa || od2Var2.P) && od2Var2.Z3()) || staticLayout == null) {
            return;
        }
        xa7 xa7Var3 = od2Var2.W5;
        if ((!xa7Var3.Z || od2Var2.O == null) && (i = xa7Var3.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = aje.N2;
                if (od2Var2.C2()) {
                    i10 = od2Var2.W5.b4() ? aje.dc : aje.Yd;
                } else {
                    i10 = aje.Tc;
                }
                int u0 = aje.u0(i10, od2Var2.pc);
                boolean K2 = od2Var2.K2();
                xa7 xa7Var4 = od2Var2.W5;
                if (K2) {
                    i11 = xa7Var4.b4() ? aje.Yb : aje.Zd;
                } else {
                    i11 = xa7Var4.b4() ? aje.dc : aje.Yd;
                }
                textPaint2.setColor(ro2.f(od2Var2.getVideoTranscriptionProgress(), u0, aje.u0(i11, od2Var2.pc)));
            } else {
                boolean Z3 = od2Var2.Z3();
                xa7 xa7Var5 = od2Var2.W5;
                if (Z3) {
                    if (xa7Var5.e6()) {
                        aje.N2.setColor(aje.u0(od2Var2.D2() ? aje.za : aje.Tc, od2Var2.pc));
                    } else {
                        aje.N2.setColor(aje.u0(aje.Vd, od2Var2.pc));
                    }
                } else if (xa7Var5.b4()) {
                    aje.N2.setColor(aje.u0(z2 ? aje.Yb : aje.dc, od2Var2.pc));
                } else {
                    aje.N2.setColor(aje.u0(z2 ? aje.Zd : aje.Yd, od2Var2.pc));
                }
            }
            if (od2Var2.H2() || od2Var2.G2()) {
                aje.N2.setColor(aje.u0(z2 ? aje.Zd : aje.Yd, od2Var2.pc));
            }
            float f17 = od2Var2.getTransitionParams().M1 ? od2Var2.getTransitionParams().N1 * f : f;
            if (f17 != 1.0f) {
                aje.N2.setAlpha((int) (textPaint.getAlpha() * f17));
            }
            canvas2.save();
            if (od2Var2.M && !od2Var2.Z3() && !od2Var2.H2() && !od2Var2.G2()) {
                canvas2.translate(0.0f, nm.M(2.0f));
            }
            float f18 = od2Var2.m7;
            vd2 vd2Var4 = od2Var2.Hb;
            if (vd2Var4.x0) {
                f18 += vd2Var4.j0;
            }
            ra7 ra7Var = od2Var2.N;
            if (ra7Var == null || !ra7Var.m.j) {
                f4 = f2;
            } else {
                f18 -= od2Var2.getTranslationY();
                f4 = f2 + od2Var2.N.m.g;
            }
            float f19 = f18;
            float f20 = f4;
            if (od2Var2.M && od2Var2.Z3()) {
                f19 += nm.M(1.0f);
            }
            float f21 = f19;
            if (vd2Var4.x0) {
                float f22 = od2Var2.le;
                f4 += f22;
                f20 += f22;
            }
            float f23 = f4;
            boolean d6 = od2Var2.W5.d6();
            jd9 jd9Var2 = od2Var2.R;
            if (d6) {
                jd9Var2.getClass();
            }
            if (vd2Var4.U0) {
                f20 = g59.d(1.0f, vd2Var4.N1, vd2Var4.Z0, f20);
            }
            float f24 = f20;
            boolean Z32 = od2Var2.Z3();
            RectF rectF = od2Var2.i4;
            cd2 cd2Var2 = od2Var2.X0;
            if (Z32) {
                if (od2Var2.F7) {
                    i6 = od2Var2.C2() ? od2Var2.getCommentButtonHeight() : nm.M(41.3f);
                } else {
                    i6 = 0;
                }
                int i12 = -i6;
                if (od2Var2.W5.e6()) {
                    od2Var2.Q3();
                    h2 = od2Var2.e2(1.0f, 1);
                } else {
                    h2 = od2Var2.h2("paintChatTimeBackground");
                }
                int alpha = h2.getAlpha();
                float f25 = f17;
                aje.N2.setAlpha((int) (od2Var2.q4 * 255.0f * f25));
                xa7 xa7Var6 = od2Var2.W5;
                if (xa7Var6 == null || xa7Var6.D != 4) {
                    f11 = f23;
                    f12 = f25;
                } else {
                    float f26 = cd2Var2.F() ? 1.0f : cd2Var2.l1;
                    if (!cd2Var2.D()) {
                        f26 = 0.0f;
                    }
                    f11 = f23;
                    f12 = nm.V1(0.35f, 1.0f, f26);
                }
                xa7 xa7Var7 = od2Var2.W5;
                if (xa7Var7 != null && xa7Var7.B0) {
                    an anVar = od2Var2.p0;
                    f12 *= anVar == null ? 0.0f : anVar.e();
                }
                h2.setAlpha((int) emb.C(alpha, od2Var2.q4, f12, 0.6f));
                if (od2Var2.z4()) {
                    int M4 = nm.M(8.0f);
                    int i13 = fna.U0;
                    if (i13 > 2) {
                        i13 -= 2;
                    }
                    M3 = Math.min(M4, nm.M(i13));
                    z16 = fna.U0 >= 10;
                    c = 2;
                } else {
                    byte b = od2Var2.P1;
                    if (b != 7 && b != 6 && od2Var2.W5.D != 19) {
                        int[] iArr = cd2Var2.a1;
                        c = 2;
                        M3 = Math.min(nm.M(8.0f), Math.max(iArr[2], iArr[3]));
                        z16 = fna.U0 >= 10;
                    } else {
                        c = 2;
                        int M5 = nm.M(4.0f);
                        xa7 xa7Var8 = od2Var2.W5;
                        M3 = M5 + ((xa7Var8 == null || !xa7Var8.X2()) ? 0 : nm.M(8.0f));
                        z16 = false;
                    }
                }
                xa7 xa7Var9 = od2Var2.W5;
                float M6 = f11 + ((xa7Var9 == null || !xa7Var9.X2()) ? 0 : nm.M(-6.0f));
                if (od2Var2.m0 != 0) {
                    M6 -= nm.M(18.0f);
                }
                float M7 = M6 - nm.M(z16 ? 6.0f : 4.0f);
                xa7 xa7Var10 = od2Var2.W5;
                float M8 = (xa7Var10 == null || !xa7Var10.X2()) ? 0.0f : nm.M(2.0f);
                int i14 = M3;
                if (od2Var2.P1 != 7 || ((xa7Var2 = od2Var2.W5) != null && xa7Var2.s4())) {
                    photoBottom = od2Var2.getPhotoBottom() + od2Var2.z0;
                } else {
                    photoBottom = f21 - ((1.0f - od2Var2.getVideoTranscriptionProgress()) * (jd9Var2.i(vd2Var4.N1) + nm.M(od2Var2.M ? 4.0f : 5.0f)));
                }
                float f27 = photoBottom;
                float M9 = f27 - nm.M(23.0f);
                float max = Math.max(nm.M(17.0f), aje.N2.getTextSize() + nm.M(5.0f));
                if (od2Var2.P1 != 7 || od2Var2.C2() || od2Var2.getVideoTranscriptionProgress() != 0.0f || (((xa7Var = od2Var2.W5) != null && xa7Var.s4()) || !jd9Var2.p)) {
                    jd9Var = jd9Var2;
                    i7 = i14;
                } else {
                    max = nm.M(18.0f);
                    jd9Var = jd9Var2;
                    canvas2.translate(Math.min(cd2Var2.q() + nm.M(55.0f), (od2Var2.l7 - nm.M(18.0f)) - ((M8 * 2.0f) + (f3 + nm.M((z16 ? 12 : 8) + (od2Var2.W5.b4() ? 20 : 0))))) - M7, cd2Var2.w() - (M9 + max));
                    i7 = (int) (max / 2.0f);
                }
                float f28 = M7 - M8;
                float f29 = M8 + M7 + f3;
                int i15 = z16 ? 12 : 8;
                if (od2Var2.W5.b4()) {
                    f13 = max;
                    i8 = (od2Var2.W5.D == 19 ? 4 : 0) + 20;
                } else {
                    f13 = max;
                    i8 = 0;
                }
                rectF.set(f28, M9, f29 + nm.M(i15 + i8), M9 + f13);
                vj5 vj5Var = od2Var2.d6;
                if (vj5Var != null) {
                    vj5Var.c(canvas2, rectF, i7);
                } else if (!xa7.n4(od2Var2.W5.k)) {
                    if (od2Var2.W5.D2() && od2Var2.W5.D != 5) {
                        od2Var2.H4.rewind();
                        float f30 = i7;
                        od2Var2.H4.addRoundRect(rectF, f30, f30, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(od2Var2.H4);
                        ImageReceiver imageReceiver = od2Var2.W5.B5() ? cd2Var2 : od2Var2.Y0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.g(canvas2);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint h22 = od2Var2.h2("paintChatTimeBackground");
                        int alpha3 = h22.getAlpha();
                        h22.setAlpha((int) (alpha3 * od2Var2.r4 * 0.4f));
                        canvas2.drawRoundRect(rectF, f30, f30, h22);
                        h22.setAlpha(alpha3);
                    } else {
                        od2Var2.Q3();
                        float f31 = i7;
                        canvas2.drawRoundRect(rectF, f31, f31, h2);
                    }
                }
                h2.setAlpha(alpha);
                float f32 = -staticLayout.getLineLeft(0);
                xa7 xa7Var11 = od2Var2.W5;
                float M10 = f32 + ((xa7Var11 == null || !xa7Var11.X2()) ? 0 : nm.M(-6.0f));
                if (od2Var2.W5.d6()) {
                    jd9Var.getClass();
                }
                if ((!pe2.T(od2Var2.Ja) || od2Var2.Ja.megagroup) && (od2Var2.W5.k.flags & 1024) == 0 && od2Var2.Fa == null && !od2Var2.w6) {
                    i4 = i12;
                    vd2Var = vd2Var4;
                    str = "paintChatTimeBackground";
                    f21 = f21;
                    cd2Var = cd2Var2;
                    z17 = false;
                    c2 = 6;
                    f14 = M10;
                    f17 = f25;
                    c3 = 4;
                } else {
                    float lineWidth = (od2Var2.V9 - staticLayout.getLineWidth(0)) + M10;
                    jd9Var.getClass();
                    int b2 = vd2Var4.b();
                    int i16 = vd2Var4.d2;
                    if (i16 >= 0 && i16 != b2 && !od2Var2.Sb) {
                        od2Var2.D0(i16, b2, z);
                    }
                    boolean z22 = od2Var2.Sb;
                    if (z22) {
                        b2 = od2Var2.Pb;
                    }
                    boolean z23 = (b2 & 4) != 0;
                    boolean z24 = (b2 & 8) != 0;
                    if (z22) {
                        int i17 = od2Var2.Qb;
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
                        vd2Var3 = vd2Var4;
                        f15 = lineWidth;
                        str = "paintChatTimeBackground";
                        cd2Var = cd2Var2;
                        c2 = 6;
                        i4 = i12;
                        boolean z25 = z20;
                        z17 = z21;
                        float f34 = M6;
                        c3 = 4;
                        od2Var2.U0(canvas2, z19, z25, f21, f25, f33, f34, 1.0f - od2Var2.Rb, z2);
                        boolean z26 = z19;
                        boolean z27 = z23;
                        boolean z28 = z24;
                        od2Var2.U0(canvas, z27, z28, f21, f25, f33, f34, od2Var2.Rb, z2);
                        f21 = f21;
                        f16 = f34;
                        z18 = z27;
                        f17 = f25;
                        if (!od2Var2.W5.b4()) {
                            if (!z26 && !z25) {
                                od2Var2.G1(canvas, f17, f33, f16, 1.0f - od2Var2.Rb, z2);
                            }
                            if (!z18 && !z28) {
                                od2Var2.G1(canvas, f17, f33, f16, od2Var2.Rb, z2);
                            }
                        }
                    } else {
                        vd2Var3 = vd2Var4;
                        float f35 = M6;
                        f15 = lineWidth;
                        boolean z29 = z23;
                        str = "paintChatTimeBackground";
                        boolean z30 = z24;
                        cd2Var = cd2Var2;
                        c2 = 6;
                        c3 = 4;
                        i4 = i12;
                        z17 = false;
                        if (!od2Var2.W5.b4() && !z29 && !z30) {
                            od2Var2.G1(canvas, f25, i4, f35, 1.0f, z2);
                        }
                        od2Var2 = this;
                        od2Var2.U0(canvas, z29, z30, f21, f25, i4, f35, 1.0f, z2);
                        f21 = f21;
                        f16 = f35;
                        z18 = z29;
                        f17 = f25;
                    }
                    if (od2Var2.W5.b4()) {
                        canvas2 = canvas;
                        od2Var2.G1(canvas2, f17, i4, f16, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    vd2Var = vd2Var3;
                    vd2Var.d2 = vd2Var3.b();
                    if (z18 && z && od2Var2.getParent() != null) {
                        ((View) od2Var2.getParent()).invalidate();
                    }
                    f14 = f15;
                }
                canvas2.save();
                float f36 = f24 + f14;
                od2Var2.S9 = f36;
                float M11 = (f27 - nm.M(7.3f)) - staticLayout.getHeight();
                od2Var2.T9 = M11;
                canvas2.translate(f36, M11);
                p3(canvas);
                staticLayout.draw(canvas2);
                canvas2.restore();
                aje.N2.setAlpha(255);
                c6 = z17;
                z3 = z16;
            } else {
                vd2Var = vd2Var4;
                cd2Var = cd2Var2;
                str = "paintChatTimeBackground";
                c = 2;
                c2 = 6;
                c3 = 4;
                if (od2Var2.W5.D4()) {
                    i3 = -nm.M(48.0f);
                    if (od2Var2.k7) {
                        i3 -= nm.M(4.0f);
                    }
                } else {
                    if (od2Var2.F7) {
                        i2 = od2Var2.C2() ? od2Var2.getCommentButtonHeight() : nm.M(43.0f);
                    } else {
                        i2 = 0;
                    }
                    i3 = -i2;
                }
                i4 = i3;
                if (od2Var2.H2()) {
                    M = od2Var2.getCompactNameTimeY();
                } else if (od2Var2.G2()) {
                    M = od2Var2.getCompactAfterTextTimeY();
                } else {
                    M = ((f21 - nm.M((od2Var2.I || od2Var2.H) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i4;
                }
                float f37 = -staticLayout.getLineLeft(0);
                if (od2Var2.W5.d6()) {
                    jd9Var2.getClass();
                }
                if ((!pe2.T(od2Var2.Ja) || od2Var2.Ja.megagroup) && (od2Var2.W5.k.flags & 1024) == 0 && od2Var2.Fa == null && !vd2Var.G && !od2Var2.w6 && !vd2Var.C) {
                    c4 = 0;
                    f5 = M;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f37;
                    jd9Var2.getClass();
                    int b3 = vd2Var.b();
                    int i18 = vd2Var.d2;
                    if (i18 >= 0 && i18 != b3 && !od2Var2.Sb) {
                        od2Var2.D0(i18, b3, z);
                    }
                    boolean z31 = od2Var2.Sb;
                    if (z31) {
                        b3 = od2Var2.Pb;
                    }
                    boolean z32 = (b3 & 4) != 0;
                    boolean z33 = (b3 & 8) != 0;
                    if (z31) {
                        int i19 = od2Var2.Qb;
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
                        od2Var2.U0(canvas2, z35, z5, f21, f39, f38, f23, 1.0f - od2Var2.Rb, z2);
                        boolean z36 = z5;
                        boolean z37 = z32;
                        boolean z38 = z33;
                        od2Var2.U0(canvas, z37, z38, f21, f39, f38, f23, od2Var2.Rb, z2);
                        f21 = f21;
                        f6 = f23;
                        z4 = z37;
                        f17 = f39;
                        if (!od2Var2.W5.b4()) {
                            if (!z35 && !z36) {
                                od2Var2.G1(canvas, f17, f38, f6, 1.0f - od2Var2.Rb, z2);
                            }
                            if (!z4 && !z38) {
                                od2Var2.G1(canvas, f17, f38, f6, od2Var2.Rb, z2);
                            }
                        }
                    } else {
                        c5 = 0;
                        boolean z39 = z32;
                        boolean z40 = z33;
                        f5 = M;
                        if (!od2Var2.W5.b4() && !z39 && !z40) {
                            od2Var2.G1(canvas, f17, i4, f23, 1.0f, z2);
                        }
                        od2Var2 = this;
                        float f40 = f17;
                        od2Var2.U0(canvas, z39, z40, f21, f40, i4, f23, 1.0f, z2);
                        f21 = f21;
                        f6 = f23;
                        z4 = z39;
                        f17 = f40;
                    }
                    if (od2Var2.W5.b4()) {
                        canvas2 = canvas;
                        od2Var2.G1(canvas2, f17, i4, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    vd2Var.d2 = vd2Var.b();
                    if (z4 && z && od2Var2.getParent() != null) {
                        ((View) od2Var2.getParent()).invalidate();
                    }
                    f37 = lineWidth2;
                    c4 = c5;
                }
                canvas2.save();
                if (vd2Var.U0 && vd2Var.N1 != 1.0f) {
                    if (vd2Var.V0 != null) {
                        canvas2.translate(f24 + f37, f5);
                        int alpha4 = aje.N2.getAlpha();
                        aje.N2.setAlpha((int) (alpha4 * vd2Var.N1));
                        vd2Var.V0.draw(canvas2);
                        aje.N2.setAlpha(alpha4);
                        vd2Var.W0.draw(canvas2);
                    } else {
                        int alpha5 = aje.N2.getAlpha();
                        canvas2.save();
                        canvas2.translate(vd2Var.j1 + f37, f5);
                        float f41 = alpha5;
                        aje.N2.setAlpha((int) ((1.0f - vd2Var.N1) * f41));
                        vd2Var.W0.draw(canvas2);
                        canvas2.restore();
                        canvas2.translate(f24 + f37, f5);
                        aje.N2.setAlpha((int) (f41 * vd2Var.N1));
                        staticLayout.draw(canvas2);
                        aje.N2.setAlpha(alpha5);
                    }
                } else {
                    float f42 = f24 + f37;
                    od2Var2.S9 = f42;
                    od2Var2.T9 = f5;
                    canvas2.translate(f42, f5);
                    p3(canvas);
                    staticLayout.draw(canvas2);
                }
                canvas2.restore();
                z3 = c4 == 1 ? 1 : 0;
                c6 = c4;
            }
            int i20 = i4;
            if (od2Var2.W5.b4()) {
                int b4 = vd2Var.b();
                int i21 = vd2Var.d2;
                if (i21 >= 0 && i21 != b4 && !od2Var2.Sb) {
                    od2Var2.D0(i21, b4, z);
                }
                if (od2Var2.Sb) {
                    b4 = od2Var2.Pb;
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
                if (od2Var2.sd != 0.0f) {
                    canvas2.save();
                    f10 = 0.0f;
                    canvas2.translate(0.0f, od2Var2.sd);
                    r15 = true;
                } else {
                    f10 = 0.0f;
                    r15 = c6;
                }
                if (od2Var2.Sb) {
                    int i22 = od2Var2.Qb;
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
                        vd2Var2 = vd2Var;
                        f8 = f10;
                        z6 = z12;
                        c7 = 7;
                        c8 = 1;
                        od2Var2.B1(canvas2, z10, z7, z6, z14, f9, z3, i20, f21, od2Var2.Rb, true, z2);
                    } else {
                        f8 = f10;
                        vd2Var2 = vd2Var;
                        c7 = 7;
                        c8 = 1;
                        float f43 = i20;
                        od2Var2.B1(canvas, z11, z43, z13, z15, f9, z3, f43, f21, 1.0f - od2Var2.Rb, false, z2);
                        z6 = z12;
                        od2Var2.B1(canvas, z10, z7, z6, z14, f9, z3, f43, f21, od2Var2.Rb, false, z2);
                    }
                    od2Var = this;
                    canvas2 = canvas;
                } else {
                    f8 = f10;
                    vd2Var2 = vd2Var;
                    c7 = 7;
                    c8 = 1;
                    canvas2 = canvas;
                    B1(canvas2, z8, z7, z6, z9, f9, z3, i20, f21, 1.0f, false, z2);
                    od2Var = this;
                }
                if (r15 != false) {
                    canvas2.restore();
                }
                vd2Var2.d2 = vd2Var2.b();
                if (z && z6 && od2Var.getParent() != null) {
                    ((View) od2Var.getParent()).invalidate();
                }
            } else {
                od2Var = od2Var2;
                f8 = 0.0f;
                c7 = 7;
                c8 = 1;
            }
            canvas2.restore();
            if (od2Var.wa != null) {
                if (od2Var.ua == f8 || od2Var.va == f8) {
                    od2Var.y();
                }
                od2Var.Aa.rewind();
                RectF rectF2 = nm.P;
                cd2 cd2Var3 = cd2Var;
                rectF2.set(cd2Var3.O0, cd2Var3.P0, cd2Var3.v(), cd2Var3.w());
                int[] iArr2 = cd2Var3.a1;
                float f44 = iArr2[c6];
                float[] fArr = od2Var.Ba;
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
                Path path = od2Var.Aa;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF2, fArr, direction);
                canvas2.save();
                canvas2.clipPath(od2Var.Aa);
                od2Var.Aa.rewind();
                rectF2.set(od2Var.ua - nm.M(12.0f), od2Var.va - nm.M(8.0f), od2Var.ua + aje.F3.getIntrinsicWidth() + nm.M(14.0f) + od2Var.wa.getWidth() + nm.M(12.0f), od2Var.va + od2Var.wa.getHeight() + nm.M(8.0f));
                od2Var.Aa.addRoundRect(rectF2, nm.M(32.0f), nm.M(32.0f), direction);
                canvas2.clipPath(od2Var.Aa, Region.Op.DIFFERENCE);
                if (od2Var.pa == null) {
                    pxa pxaVar = od2Var.za;
                    if (pxaVar == null) {
                        pxaVar = new pxa();
                        od2Var.za = pxaVar;
                    }
                    pxaVar.h(ro2.p(-1, 82));
                    od2Var.za.setBounds((int) cd2Var3.O0, (int) cd2Var3.P0, (int) cd2Var3.v(), (int) cd2Var3.w());
                    od2Var.za.draw(canvas2);
                }
                od2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, od2Var.getWidth(), od2Var.getHeight(), (int) (od2Var.ta * 255.0f), 31);
                int alpha6 = aje.c2.getAlpha();
                aje.c2.setAlpha((int) (alpha6 * 0.7f));
                canvas.drawRoundRect(rectF2, nm.M(32.0f), nm.M(32.0f), aje.c2);
                aje.c2.setAlpha(alpha6);
                canvas.translate(od2Var.ua + nm.M(4.0f), od2Var.va);
                Drawable drawable = aje.F3;
                char c10 = c6;
                drawable.setBounds(c10, c10, drawable.getIntrinsicWidth(), aje.F3.getIntrinsicHeight());
                aje.F3.draw(canvas);
                canvas.translate(aje.F3.getIntrinsicWidth() + nm.M(6.0f), f8);
                od2Var.wa.draw(canvas);
                canvas.restore();
                if (od2Var.t2 != null && cd2Var3.U0 && od2Var.D2 == 0) {
                    int i23 = fna.U0;
                    if (i23 > c) {
                        M2 = nm.M(i23 - c9);
                        z3 = fna.U0 >= 10 ? c8 : c10;
                    } else {
                        M2 = nm.M(i23);
                    }
                    int M12 = (int) (cd2Var3.O0 + nm.M(9.0f));
                    int M13 = (int) (cd2Var3.P0 + nm.M(6.0f));
                    float M14 = M12 - nm.M(4.0f);
                    float M15 = M13 - nm.M(1.5f);
                    int M16 = nm.M(4.0f) + od2Var.c2 + M12;
                    if (z3) {
                        f8 = 2.0f;
                    }
                    rectF.set(M14, M15, nm.M(f8) + M16, nm.M(1.5f) + od2Var.t2.getHeight() + M13);
                    canvas.drawRoundRect(rectF, M2, M2, od2Var.h2(str));
                    canvas.save();
                    canvas.translate(M12 + (z3 ? c9 : c10), M13);
                    od2Var.t2.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean D2() {
        xa7 xa7Var = this.W5;
        if (xa7Var != null) {
            xa7Var.getClass();
            return fna.B0;
        }
        return aje.h1(this.pc);
    }

    public final void D3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            hp7 hp7Var = this.kd;
            vd2 vd2Var = this.Hb;
            if (hp7Var != null && hp7Var.h) {
                this.sd = 0.0f;
            } else {
                float f = i2 + i4 + vd2Var.j0;
                this.sd = f - ((int) f);
            }
            drawable.setBounds((int) (i + vd2Var.h0), (int) (i2 + vd2Var.k0), (int) (i + i3 + vd2Var.i0), (int) (i2 + i4 + vd2Var.j0));
            if (drawable == this.T6) {
                this.Q8.set(drawable.getBounds());
            }
        }
    }

    public final boolean E(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.E(android.view.MotionEvent):boolean");
    }

    public final void E0() {
        xa7 xa7Var;
        hd2 hd2Var;
        j2d j2dVar;
        qzc qzcVar;
        TLRPC.MessageMedia messageMedia;
        if (this.W5.D2() && !this.W5.B5()) {
            xa7 xa7Var2 = this.W5;
            if (!xa7Var2.O0) {
                if (this.rb != null && xa7Var2.B4()) {
                    this.rb.c1(this);
                    return;
                } else {
                    c4(this.k1, this.l1);
                    return;
                }
            }
        }
        xa7 xa7Var3 = this.W5;
        int i = xa7Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = xa7Var3.k;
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
                            this.rb.Y1(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !xa7Var3.X2()) {
            xa7 xa7Var4 = this.W5;
            int i3 = xa7Var4.D;
            if (i3 == 12) {
                long j = xa7.s1(xa7Var4.k).user_id;
                if (j != 0) {
                    qzcVar = gj7.w1(this.g6).b2(Long.valueOf(j));
                } else {
                    qzcVar = null;
                }
                this.rb.W1(this, qzcVar, this.k1, this.l1);
            } else if (i3 == 5) {
                if (this.U3 != -1) {
                    F0(false);
                } else if (MediaController.x().H(this.W5) && !MediaController.x().G()) {
                    MediaController.x().P(this.W5, true);
                } else {
                    this.rb.h2(this, this.W5);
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
                this.rb.s0(this, this.k1, this.l1, false);
            } else if (this.P1 != 4 && !xa7Var4.O2(true)) {
                xa7 xa7Var5 = this.W5;
                int i5 = xa7Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.P1;
                    if (b == 1) {
                        if (this.U3 == -1) {
                            this.rb.s0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (xa7Var5.a1 != null) {
                        hd2 hd2Var2 = this.rb;
                        if (hd2Var2 != null) {
                            hd2Var2.s0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.U3 == -1 && (j2dVar = xa7.s1(xa7Var5.k).webpage) != null) {
                            String str = j2dVar.embed_url;
                            if (str != null && str.length() != 0) {
                                this.rb.B1(this.W5, j2dVar.embed_url, j2dVar.site_name, j2dVar.description, j2dVar.url, j2dVar.embed_width, j2dVar.embed_height);
                                return;
                            } else {
                                e21.u(getContext(), j2dVar.url);
                                return;
                            }
                        }
                        return;
                    } else if (this.X1) {
                        if (this.U3 == -1) {
                            this.rb.s0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (Build.VERSION.SDK_INT >= 26 && (hd2Var = this.rb) != null) {
                        if (i5 == 16) {
                            hd2Var.z(this, 0.0f, 0.0f);
                            return;
                        } else {
                            hd2Var.b2(this, this.Y3, this.Z3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.rb.s0(this, this.k1, this.l1, false);
            } else if (this.U3 != -1 && (!this.C1 || (!this.N5 && (((xa7Var = this.W5) == null || !xa7Var.O2(true)) && (!fna.v0 || !this.F1))))) {
                if (this.C1) {
                    F0(true);
                    return;
                }
                int i6 = this.U3;
                if (i6 == 0 || i6 == 3) {
                    F0(false);
                }
            } else {
                this.rb.s0(this, this.k1, this.l1, false);
            }
        } else {
            int i7 = this.U3;
            if (i7 == -1) {
                this.rb.s0(this, this.k1, this.l1, false);
            } else if (i7 == 0) {
                F0(false);
            }
        }
    }

    public final void E1(float f, float f2, Canvas canvas, boolean z) {
        int i;
        float f3;
        xa7 xa7Var = this.W5;
        if (xa7Var == null) {
            return;
        }
        if (this.Yd == null) {
            this.Yd = new qfe(ki6.M0(2131742955, null), 14.0f, nm.o());
            this.be = new Paint(1);
            Paint paint = new Paint(1);
            this.ce = paint;
            paint.setColor(-16777216);
            this.ce.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            pa9 pa9Var = new pa9(2131624314, nm.M(26.0f), nm.M(26.0f));
            this.Zd = pa9Var;
            pa9Var.I(0);
            this.Zd.F(true);
            this.Zd.N(this);
        }
        if (xa7Var.b4()) {
            i = aje.Dc;
        } else {
            i = aje.lk;
        }
        int u0 = aje.u0(i, this.pc);
        if (this.ae != u0) {
            this.ae = u0;
            pa9 pa9Var2 = this.Zd;
            pa9Var2.d0 = true;
            pa9Var2.M(u0, "Artboard Outlines");
            this.Zd.j();
            this.Zd.R(0L);
        }
        float M = nm.M(28.0f);
        float M2 = nm.M(22.0f);
        float M3 = nm.M(8.0f) + M2 + nm.M(3.0f) + this.Yd.c + nm.M(12.0f);
        float f4 = this.y3;
        ua7 ua7Var = this.s3;
        if (ua7Var != null) {
            f3 = ua7Var.c;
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
        this.be.setColor(aje.q1(0.156f * f2, u0));
        canvas.drawRoundRect(rectF, f6, f6, this.be);
        int M4 = (int) ((rectF.left + nm.M(8.0f)) - nm.M(2.0f));
        int M5 = (int) (f - nm.M(13.0f));
        this.Zd.setBounds(M4, M5, nm.M(26.0f) + M4, nm.M(26.0f) + M5);
        this.Zd.setAlpha((int) (Color.alpha(u0) * f2));
        this.Zd.draw(canvas);
        this.Yd.c(rectF.left + nm.M(8.0f) + M2 + nm.M(3.0f), f, f2, u0, canvas);
        canvas.restore();
    }

    public final boolean E2() {
        xa7 xa7Var;
        int i;
        if (C2() && !this.H && (i = (xa7Var = this.W5).D) != 16 && i != 27 && !xa7Var.t3() && !this.W5.D4()) {
            xa7 xa7Var2 = this.W5;
            if (xa7Var2.G != null || xa7Var2.d1() != 0 || this.W5.k.post) {
                oa7 oa7Var = this.O;
                if (oa7Var == null || (oa7Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void E3() {
        this.E6 = true;
        this.F6 = 1000;
        this.H6 = System.currentTimeMillis();
        invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean F(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.F7) {
            int x = (int) motionEvent.getX();
            int T1 = (int) T1(motionEvent);
            oa7 oa7Var = this.O;
            if (oa7Var != null) {
                int i = oa7Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof od2)) {
                            od2 od2Var = (od2) childAt;
                            if (od2Var.F7 && od2Var.N == this.N) {
                                int i3 = od2Var.O.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - od2Var.getLeft(), (T1(motionEvent) + getTop()) - od2Var.getTop(), 0);
                                    boolean F = od2Var.F(obtain);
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
                if (this.G7.contains(x, T1)) {
                    if (this.W5.C4()) {
                        this.O2[1] = 2;
                        this.H7 = true;
                        Drawable drawable2 = drawableArr[1];
                        if (drawable2 != null) {
                            drawable2.setHotspot(x, T1);
                            drawableArr[1].setState(this.Q2);
                        }
                        A2();
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.H7) {
                    hd2 hd2Var = this.rb;
                    if (hd2Var != null) {
                        if (this.A6) {
                            hd2Var.f1(this);
                        } else {
                            hd2Var.H0(this);
                        }
                    }
                    playSoundEffect(0);
                    Drawable drawable3 = drawableArr[1];
                    if (drawable3 != null) {
                        drawable3.setState(StateSet.NOTHING);
                    }
                    this.H7 = false;
                    A2();
                    return false;
                }
            } else if (motionEvent.getAction() == 2 && this.H7 && (drawable = drawableArr[1]) != null) {
                drawable.setHotspot(x, T1);
            }
        }
        return false;
    }

    public final void F0(boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.F0(boolean):void");
    }

    public final void F1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.F1(android.graphics.Canvas, int):void");
    }

    public final boolean F2() {
        if (n2() && this.H && this.O == null && !this.E9 && this.Tc == 0) {
            return true;
        }
        return false;
    }

    public final void F3(byte[] bArr) {
        xa7 xa7Var = this.X5;
        if (xa7Var == null) {
            xa7Var = this.W5;
        }
        if (xa7Var == null) {
            this.u3 = null;
            return;
        }
        aa9 aa9Var = this.u3;
        if (aa9Var == null || !aa9Var.f || !Arrays.equals(aa9Var.g, bArr)) {
            this.u3 = new aa9(this, xa7Var.j1(), bArr);
        }
        this.E0 = true;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            invalidate();
            z2();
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
            xa7 xa7Var = this.W5;
            if (xa7Var != null && !xa7Var.X2()) {
                this.W5.P = true;
            }
            byte b = this.P1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    B0(this.Q1);
                    og4 I = og4.I(i4);
                    TLRPC.Document document = this.Q1;
                    xa7 xa7Var2 = this.W5;
                    if (xa7.g6(xa7Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    I.a0(document, xa7Var2, 2, i2);
                    this.W5.l1 = false;
                }
            } else {
                og4 I2 = og4.I(i4);
                TLRPC.Document document2 = this.Q1;
                xa7 xa7Var3 = this.W5;
                if (xa7.g6(xa7Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                I2.a0(document2, xa7Var3, 2, i);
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
            og4.I(i4).g(this.Q1);
            radialProgress2.j(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void G1(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        boolean z2;
        float f5;
        float f6;
        double d;
        boolean z3;
        boolean z4;
        boolean z5;
        Drawable g2;
        float f7;
        float f8;
        float f9;
        boolean z6;
        boolean z7;
        String str;
        Drawable g22;
        float q;
        float f10;
        String str2;
        Drawable g23;
        if (f4 != 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f11 = (f4 * 0.5f) + 0.5f;
        float f12 = f * f4;
        this.R.getClass();
        int alpha = aje.N2.getAlpha();
        float i2 = i2(f2);
        StaticLayout staticLayout = this.Fa;
        vd2 vd2Var = this.Hb;
        float f13 = 0.0f;
        if (staticLayout == null && !vd2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = vd2Var.k1;
            if (z8) {
                f5 = this.X9;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = vd2Var.G;
            d = 1.0d;
            if (z9 && vd2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && vd2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && vd2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.Xb || !vd2Var.o1) && z8 && !z3) {
                float f15 = vd2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = vd2Var.N1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            ra7 ra7Var = this.N;
            if (ra7Var != null) {
                qa7 qa7Var = ra7Var.m;
                if (qa7Var.j) {
                    f14 += qa7Var.g;
                }
            }
            if (vd2Var.x0) {
                f14 += this.le;
            }
            boolean Z3 = Z3();
            xa7 xa7Var = this.W5;
            if (Z3) {
                if (xa7Var.e6()) {
                    g2 = g2("drawableMsgStickerReplies");
                } else {
                    g2 = aje.V3;
                }
            } else if (!xa7Var.b4()) {
                if (z) {
                    g2 = aje.L3;
                } else {
                    g2 = aje.K3;
                }
            } else {
                g2 = g2("drawableMsgOutReplies");
            }
            float q2 = hh0.q(g2, f14, i2, aje.N2.getTextSize());
            if (z3) {
                f7 = vd2Var.N1 * f12;
            } else if (z4) {
                f7 = (1.0f - vd2Var.N1) * f12;
            } else {
                f7 = f12;
            }
            g2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, rh4.x(nm.M(3.0f) + q2, this.Ga, 2.0f, f14), g2.getBounds().centerY());
            }
            g2.draw(canvas);
            g2.setAlpha(255);
            if (vd2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = q2;
                    aje.N2.setAlpha((int) ((1.0d - vd2Var.N1) * alpha));
                    canvas.translate(f14 + f8 + nm.M(3.0f), i2);
                    vd2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = q2;
                }
                aje.N2.setAlpha((int) (alpha * f7));
            } else {
                f8 = q2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + nm.M(3.0f), i2);
            StaticLayout staticLayout2 = this.Fa;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = vd2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.Fa != null) {
                f13 = f8 + this.Ga + nm.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (vd2Var.G) {
                aje.N2.setAlpha(alpha);
            }
            vd2Var.K = f14;
        }
        if (this.Ca != null) {
            boolean z10 = vd2Var.k1;
            if (z10) {
                f10 = this.X9;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.Xb || !vd2Var.o1) && z10) {
                float f18 = vd2Var.L;
                float f19 = vd2Var.N1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            ra7 ra7Var2 = this.N;
            if (ra7Var2 != null) {
                qa7 qa7Var2 = ra7Var2.m;
                if (qa7Var2.j) {
                    f17 += qa7Var2.g;
                }
            }
            if (vd2Var.x0) {
                f17 += this.le;
            }
            boolean Z32 = Z3();
            xa7 xa7Var2 = this.W5;
            if (Z32) {
                if (xa7Var2.e6()) {
                    g23 = g2("drawableMsgStickerViews");
                } else {
                    g23 = aje.U3;
                }
            } else if (!xa7Var2.b4()) {
                if (z) {
                    g23 = aje.H3;
                } else {
                    g23 = aje.G3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                g23 = g2(str2);
            }
            float q3 = hh0.q(g23, f17, nm.M(1.5f) + i2, aje.N2.getTextSize() - nm.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((nm.M(3.0f) + g23.getIntrinsicWidth()) + this.Da) / 2.0f) + f17, g23.getBounds().centerY());
            }
            g23.setAlpha((int) (f12 * 255.0f));
            g23.draw(canvas);
            g23.setAlpha(255);
            if (vd2Var.g2 != null) {
                canvas.save();
                aje.N2.setAlpha((int) ((d - vd2Var.N1) * alpha));
                canvas.translate(f17 + q3 + nm.M(3.0f), i2);
                vd2Var.g2.draw(canvas);
                canvas.restore();
                aje.N2.setAlpha((int) (alpha * vd2Var.N1));
            }
            canvas.save();
            canvas.translate(f17 + q3 + nm.M(3.0f), i2);
            this.Ca.draw(canvas);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.Da + q3 + nm.M(f6) + f13;
            if (vd2Var.g2 != null) {
                aje.N2.setAlpha(alpha);
            }
            vd2Var.M = f17;
        }
        boolean z11 = this.w6;
        if (!z11 && !vd2Var.C) {
            return;
        }
        boolean z12 = vd2Var.k1;
        if (z12) {
            f9 = this.X9;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = vd2Var.C;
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
            float f21 = vd2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f22 = vd2Var.N1;
                f20 = (f20 * f22) + ((1.0f - f22) * f21);
            }
        }
        ra7 ra7Var3 = this.N;
        if (ra7Var3 != null) {
            qa7 qa7Var3 = ra7Var3.m;
            if (qa7Var3.j) {
                f20 += qa7Var3.g;
            }
        }
        if (vd2Var.x0) {
            f20 += this.le;
        }
        boolean Z33 = Z3();
        xa7 xa7Var3 = this.W5;
        if (Z33) {
            if (xa7Var3.e6()) {
                g22 = g2("drawableMsgStickerPinned");
            } else {
                g22 = aje.T3;
            }
        } else if (!xa7Var3.b4()) {
            if (z) {
                g22 = aje.P3;
            } else {
                g22 = aje.O3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            g22 = g2(str);
        }
        if (vd2Var.C) {
            boolean z14 = this.w6;
            float f23 = vd2Var.N1;
            float f24 = f12 * 255.0f;
            if (z14) {
                g22.setAlpha((int) (f24 * f23));
                q = hh0.q(g22, f20, i2, aje.N2.getTextSize() + nm.M(1.0f));
            } else {
                g22.setAlpha((int) ((1.0f - f23) * f24));
                q = hh0.q(g22, f20, i2, aje.N2.getTextSize() + nm.M(1.0f));
            }
        } else {
            g22.setAlpha((int) (f12 * 255.0f));
            q = hh0.q(g22, f20, i2, aje.N2.getTextSize() + nm.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (q / 2.0f) + f20, g22.getBounds().centerY());
        }
        g22.draw(canvas);
        g22.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        vd2Var.D = f20;
    }

    public final boolean G2() {
        ArrayList arrayList;
        if (n2() && !E2() && this.N == null) {
            xa7 xa7Var = this.W5;
            int i = xa7Var.D;
            if ((i == 0 || i == 19) && !this.U1 && !this.W1 && !this.X1 && this.m0 == 0 && this.U9 != null && this.R.p && !xa7Var.x2 && (arrayList = xa7Var.C2) != null && !arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void G3(CharacterStyle characterStyle) {
        int i;
        int i2;
        int i3;
        int i4;
        xa7 xa7Var = this.X5;
        if (xa7Var == null) {
            xa7Var = this.W5;
        }
        this.E0 = false;
        ArrayList arrayList = this.D4;
        if (xa7Var != null && xa7Var.k.message != null && characterStyle != null) {
            if (this.s3 != null && !TextUtils.isEmpty(xa7Var.z)) {
                CharSequence charSequence = xa7Var.z;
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
                            ta7 ta7Var = (ta7) this.s3.f.get(i6);
                            if (i4 >= ta7Var.n && i4 < ta7Var.r) {
                                this.D0 = i6;
                                this.E0 = false;
                                w3();
                                try {
                                    ad6 q3 = q3();
                                    q3.d(ta7Var.e, i4, 0.0f);
                                    ta7Var.e.getSelectionPath(i4, i3, q3);
                                    if (i3 >= ta7Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.s3.f.size(); i7++) {
                                            ta7 ta7Var2 = (ta7) this.s3.f.get(i7);
                                            int i8 = ta7Var2.r - ta7Var2.n;
                                            ad6 q32 = q3();
                                            q32.d(ta7Var2.e, 0, ta7Var2.w);
                                            ta7Var2.e.getSelectionPath(0, i3 - ta7Var2.n, q32);
                                            if (i3 < (ta7Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = xa7Var.v;
            if ((charSequence2 instanceof Spanned) && xa7Var.C2 != null) {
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
                    for (int i10 = 0; i10 < xa7Var.C2.size(); i10++) {
                        ta7 ta7Var3 = (ta7) xa7Var.C2.get(i10);
                        if (i2 >= ta7Var3.n && i2 < ta7Var3.r) {
                            this.D0 = i10;
                            this.E0 = false;
                            w3();
                            try {
                                ad6 q33 = q3();
                                q33.d(ta7Var3.e, i2, 0.0f);
                                ta7Var3.e.getSelectionPath(i2, i, q33);
                                if (i >= ta7Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < xa7Var.C2.size(); i11++) {
                                        ta7 ta7Var4 = (ta7) xa7Var.C2.get(i11);
                                        int i12 = ta7Var4.r - ta7Var4.n;
                                        ad6 q34 = q3();
                                        q34.d(ta7Var4.e, 0, ta7Var4.w);
                                        ta7Var4.e.getSelectionPath(0, i - ta7Var4.n, q34);
                                        if (i < (ta7Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                tg4.g(e2, true);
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
                w3();
                invalidate();
            }
        } else if (!arrayList.isEmpty()) {
            this.D0 = -1;
            this.E0 = false;
            w3();
            invalidate();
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
        i4(true, z2, false);
    }

    public final void H0() {
        xa7 xa7Var = this.W5;
        if (xa7Var != null) {
            xa7Var.L0 = !xa7Var.L0;
            hd2 hd2Var = this.rb;
            if (hd2Var != null) {
                hd2Var.s1(this, true);
            }
        }
    }

    public final void H1(Canvas canvas, float f, Runnable runnable) {
        x97 x97Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.f5()) {
            RadialProgress2 radialProgress2 = this.T0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            us6 us6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((nm.Y1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * nm.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((nm.Y1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * nm.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = nm.P;
            rectF3.set(rectF2);
            rectF3.inset(-nm.M(1.0f), -nm.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (K2()) {
                x97Var = this.U6;
            } else {
                x97Var = this.T6;
            }
            us6Var.B = x97Var;
            radialProgress2.j.B = x97Var;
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
                    pa9 pa9Var = new pa9(2131624022, nm.M(32.0f), nm.M(32.0f), true, null);
                    this.e1 = pa9Var;
                    pa9Var.N(this);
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
                    i2 = aje.u0(i3, this.pc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.f1.setColor(i2);
                this.h1.setColor(i2);
                us6Var.a(false);
                this.f1.setShader(us6Var.d.getShader());
                this.h1.setShader(us6Var.d.getShader());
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
                d7a d7aVar = this.K4;
                canvas2.drawArc(rectF4, -90.0f, (1.0f - d7aVar.K) * (-360.0f), false, this.h1);
                zne zneVar = this.s5;
                if (zneVar == null) {
                    zneVar = new zne();
                    this.s5 = zneVar;
                }
                zneVar.a((1.0f - d7aVar.K) * (-360.0f), f3, canvas, this.h1, rectF4);
                canvas2 = canvas;
            } else {
                pa9 pa9Var2 = this.e1;
                if (pa9Var2 != null) {
                    pa9Var2.y(true);
                    this.e1 = null;
                    if (this.s5 != null) {
                        this.s5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, nm.M((f * 1.5f) + 10.0f) * f, this.d1);
            canvas2.restore();
            if (this.c1 == null) {
                dd1 dd1Var = new dd1(3);
                this.c1 = dd1Var;
                z = false;
                dd1Var.g(-1, 0, 0);
                dd1 dd1Var2 = this.c1;
                dd1Var2.i = 14.0f;
                dd1Var2.e(10.0f);
                this.c1.a.setStrokeWidth(nm.O(1.5f));
                z2 = true;
                this.c1.f(1, false, false);
                this.c1.j = -nm.O(0.33f);
                this.c1.k = nm.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            dd1 dd1Var3 = this.c1;
            dd1Var3.i = f * 14.0f;
            dd1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - nm.M(10.0f), sin - nm.M(10.0f), nm.M(10.0f) + cos, nm.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, nm.M(10.0f) * f, paint);
            dd1 dd1Var4 = this.c1;
            if (nm.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            dd1Var4.d(z2);
            dd1 dd1Var5 = this.c1;
            dd1Var5.n = cos;
            dd1Var5.o = sin;
            dd1Var5.b(canvas2, f);
            canvas2.restore();
            return;
        }
        runnable.run();
    }

    public final boolean H2() {
        if (this.W5 != null && this.N == null && !this.H5 && E2() && S2()) {
            return true;
        }
        return false;
    }

    public final void H3(int i) {
        xa7 xa7Var = this.X5;
        if (xa7Var == null) {
            xa7Var = this.W5;
        }
        if (xa7Var == null) {
            this.u3 = null;
            return;
        }
        aa9 aa9Var = this.u3;
        if (aa9Var == null || !aa9Var.e || aa9Var.c != (-i)) {
            this.u3 = new aa9(this, xa7Var.j1(), i);
        }
        this.E0 = true;
    }

    public final boolean I(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.W5.D == 12) {
            pd2 pd2Var = this.z2;
            if (pd2Var == null) {
                pd2Var = new pd2(this);
                this.z2 = pd2Var;
            }
            od2 od2Var = pd2Var.a;
            xa7 xa7Var = od2Var.W5;
            int[] iArr = od2Var.Q2;
            Drawable[] drawableArr = od2Var.M2;
            if (xa7Var.D == 12) {
                int x = (int) motionEvent.getX();
                int T1 = (int) od2Var.T1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = pd2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < pd2Var.g.size(); i++) {
                            jd2 jd2Var = (jd2) pd2Var.g.get(i);
                            float f = x;
                            float f2 = T1;
                            if (jd2Var.e.contains(f, f2)) {
                                l61 l61Var = jd2Var.f;
                                if (l61Var == null) {
                                    l61Var = new l61(od2Var);
                                    jd2Var.f = l61Var;
                                }
                                l61Var.c(true);
                                wu9 wu9Var = jd2Var.g;
                                if (wu9Var != null) {
                                    wu9Var.setHotspot(f, f2);
                                    jd2Var.g.setState(iArr);
                                }
                                od2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = T1;
                    if (od2Var.y2.contains(f3, f4)) {
                        pd2Var.h = true;
                        od2Var.fb.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        od2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (pd2Var.h) {
                        if (od2Var.rb != null) {
                            ArrayList arrayList2 = pd2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                od2Var.rb.x1(od2Var, ((jd2) pd2Var.g.get(0)).a);
                            } else {
                                od2Var.rb.x1(od2Var, 5);
                            }
                        }
                        od2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        pd2Var.h = false;
                        od2Var.fb.c(false);
                        od2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = pd2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < pd2Var.g.size(); i2++) {
                            jd2 jd2Var2 = (jd2) pd2Var.g.get(i2);
                            l61 l61Var2 = jd2Var2.f;
                            if (l61Var2 != null && l61Var2.i) {
                                hd2 hd2Var = od2Var.rb;
                                if (hd2Var != null) {
                                    hd2Var.x1(od2Var, jd2Var2.a);
                                }
                                wu9 wu9Var2 = jd2Var2.g;
                                if (wu9Var2 != null) {
                                    wu9Var2.setState(StateSet.NOTHING);
                                }
                                jd2Var2.f.c(false);
                                od2Var.playSoundEffect(0);
                                od2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (pd2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, T1);
                        return false;
                    }
                    ArrayList arrayList4 = pd2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= pd2Var.g.size()) {
                                break;
                            }
                            jd2 jd2Var3 = (jd2) pd2Var.g.get(i3);
                            l61 l61Var3 = jd2Var3.f;
                            if (l61Var3 != null && l61Var3.i) {
                                wu9 wu9Var3 = jd2Var3.g;
                                if (wu9Var3 != null) {
                                    wu9Var3.setHotspot(x, T1);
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
        vd2 vd2Var = this.Hb;
        if (vd2Var.x0) {
            if (vd2Var.D0) {
                f4 -= getTranslationY();
                f3 = vd2Var.h0;
            } else if (vd2Var.t0) {
                float f6 = vd2Var.N1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (vd2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * vd2Var.s0);
            } else if (!xa7.e5(this.W5.k) || !TextUtils.isEmpty(this.W5.z)) {
                f3 = vd2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (vd2Var.b1) {
            float f11 = vd2Var.N1;
            if (f11 != 1.0f) {
                ua7 ua7Var = vd2Var.e1;
                if (ua7Var != null) {
                    arrayList = ua7Var.f;
                } else {
                    arrayList = null;
                }
                jn jnVar = vd2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (ua7Var != null) {
                    f2 = ua7Var.e;
                } else {
                    f2 = 0.0f;
                }
                J0(f8, f9, canvas, arrayList, jnVar, false, f12, f2, true);
                ua7 ua7Var2 = this.s3;
                if (ua7Var2 != null) {
                    arrayList2 = ua7Var2.f;
                }
                ArrayList arrayList3 = arrayList2;
                jn jnVar2 = this.Za;
                float f13 = f * vd2Var.N1;
                if (ua7Var2 != null) {
                    f10 = ua7Var2.e;
                }
                J0(f8, f9, canvas, arrayList3, jnVar2, true, f13, f10, true);
                return;
            }
        }
        ua7 ua7Var3 = this.s3;
        if (ua7Var3 != null) {
            arrayList2 = ua7Var3.f;
        }
        ArrayList arrayList4 = arrayList2;
        jn jnVar3 = this.Za;
        if (ua7Var3 != null) {
            f10 = ua7Var3.e;
        }
        J0(f8, f9, canvas, arrayList4, jnVar3, true, f, f10, true);
    }

    public final vc2 I1() {
        vc2 vc2Var = this.Q4;
        if (vc2Var == null) {
            vc2 vc2Var2 = new vc2(this);
            this.Q4 = vc2Var2;
            return vc2Var2;
        }
        return vc2Var;
    }

    public final boolean I2(xa7 xa7Var) {
        int i = xa7.s1(this.W5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.g6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - xa7Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - xa7Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public final void I3(String str) {
        J3(false, -1, str, false);
    }

    public final void J0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.jn r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.J0(float, float, android.graphics.Canvas, java.util.ArrayList, jn, boolean, float, float, boolean):void");
    }

    public final rd2 J1() {
        rd2 rd2Var = this.b1;
        if (rd2Var == null) {
            rd2 rd2Var2 = new rd2(this);
            this.b1 = rd2Var2;
            return rd2Var2;
        }
        return rd2Var;
    }

    public final boolean J2() {
        wie wieVar = this.pc;
        if (wieVar != null) {
            return wieVar.a();
        }
        return aje.I.o();
    }

    public final boolean J3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.J3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final boolean K(MotionEvent motionEvent) {
        if (this.W5.L3()) {
            int x = (int) motionEvent.getX();
            int T1 = (int) T1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                float f2 = this.S9;
                if (f >= f2 && f <= f2 + this.V9) {
                    float f3 = T1;
                    float f4 = this.T9;
                    if (f3 >= f4 && f3 <= f4 + nm.M(20.0f)) {
                        this.p4 = true;
                        invalidate();
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.p4) {
                this.p4 = false;
                playSoundEffect(0);
                this.rb.b1();
                invalidate();
                return true;
            }
        }
        return false;
    }

    public final void K0(Canvas canvas, float f) {
        hp7 hp7Var;
        xa7 xa7Var = this.W5;
        if (xa7Var != null && !xa7Var.D4()) {
            float f2 = this.x0;
            vd2 vd2Var = this.Hb;
            if (vd2Var.o2) {
                float f3 = vd2Var.q2;
                float f4 = vd2Var.N1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (vd2Var.N1 != 1.0f && vd2Var.H0 && ((hp7Var = this.kd) == null || !hp7Var.h)) {
                canvas.save();
                x97 x97Var = this.T6;
                if (x97Var != null) {
                    Rect bounds = x97Var.getBounds();
                    if (this.W5.b4() && !this.I6 && !this.I) {
                        canvas.clipRect(nm.M(4.0f) + bounds.left, nm.M(4.0f) + bounds.top, bounds.right - nm.M(10.0f), bounds.bottom - nm.M(4.0f));
                    } else {
                        canvas.clipRect(nm.M(4.0f) + bounds.left, nm.M(4.0f) + bounds.top, bounds.right - nm.M(4.0f), bounds.bottom - nm.M(4.0f));
                    }
                }
                J0(this.r0, f5, canvas, vd2Var.I0, vd2Var.P0, false, (1.0f - vd2Var.N1) * f, this.W5.y2, false);
                xa7 xa7Var2 = this.W5;
                J0(this.r0, f5, canvas, xa7Var2.C2, this.Za, true, f * vd2Var.N1, xa7Var2.y2, false);
                canvas.restore();
            } else {
                xa7 xa7Var3 = this.W5;
                J0(this.r0, f5, canvas, xa7Var3.C2, this.Za, true, f, xa7Var3.y2, false);
            }
        }
        if (X3()) {
            I0(canvas, f);
        }
    }

    public final boolean K1(kd2 kd2Var, ad6 ad6Var, Layout layout, int i) {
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
                    kd2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (kd2Var.b != i) {
            return false;
        }
        ad6Var.rewind();
        int spanStart = spanned.getSpanStart(this.G4);
        int spanEnd = spanned.getSpanEnd(this.G4);
        ad6Var.c = true;
        ad6Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, ad6Var);
        ad6Var.a();
        this.E4.l();
        return true;
    }

    public boolean K2() {
        if (((isPressed() && this.J6) || ((!this.J6 && this.C6) || this.D6)) && !d4() && !v2()) {
            xa7 xa7Var = this.W5;
            if (xa7Var == null || !xa7Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void K3(float f, float f2, float f3, float f4) {
        cd2 cd2Var = this.X0;
        cd2Var.g0(f, f2, f3, f4);
        byte b = this.P1;
        if (b != 4 && b != 2) {
            return;
        }
        this.S3 = (int) (cd2Var.O0 + nm.M(8.0f));
        int M = (int) (cd2Var.P0 + nm.M(8.0f));
        this.T3 = M;
        int i = this.S3;
        int M2 = nm.M(24.0f) + this.T3;
        this.U0.o(i, M, nm.M(24.0f) + i, M2);
        this.Q3 = (int) mq1.x(cd2Var.Q0, nm.M(48.0f), 2.0f, f);
        int x = (int) mq1.x(cd2Var.R0, nm.M(48.0f), 2.0f, cd2Var.P0);
        this.R3 = x;
        int i2 = this.Q3;
        int i3 = this.R3;
        this.T0.o(i2, x, nm.M(48.0f) + i2, nm.M(48.0f) + i3);
    }

    public final boolean L(MotionEvent motionEvent) {
        float f;
        hd2 hd2Var;
        xa7 xa7Var = this.W5;
        if (xa7Var == null || xa7Var.Q0() == null) {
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
        float f3 = this.V9;
        if (this.W5.B0) {
            f2 = 1.0f - this.q4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - nm.M(2.0f);
        int timeY = ((int) getTimeY()) - nm.M(2.0f);
        RectF rectF = nm.P;
        rectF.set(M2, timeY, nm.M(16.0f) + M2 + this.V9, nm.M(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), T1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.o0 == null) {
                    this.o0 = new l61(this);
                }
                this.Hc = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.Hc = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.Hc && (hd2Var = this.rb) != null) {
                hd2Var.e2(this);
            }
            this.Hc = false;
        } else if (motionEvent.getAction() == 3) {
            this.Hc = false;
        }
        l61 l61Var = this.o0;
        if (l61Var != null) {
            l61Var.c(this.Hc);
        }
        return this.Hc;
    }

    public final void L0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.L0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final boolean L1(kd2 kd2Var, ad6 ad6Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (K1(kd2Var, ad6Var, ((ta7) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean L2() {
        if (!this.n1 && !this.E6 && !this.D6) {
            return false;
        }
        return true;
    }

    public final void L3(defpackage.xa7 r118, defpackage.ra7 r119, boolean r120, boolean r121, boolean r122, boolean r123) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.L3(xa7, ra7, boolean, boolean, boolean, boolean):void");
    }

    public final boolean M(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.W1) {
            rd2 J1 = J1();
            od2 od2Var = J1.a;
            boolean z = od2Var.W1;
            ArrayList arrayList = od2Var.O5;
            hd6 hd6Var = od2Var.A4;
            if (z) {
                int x = (int) motionEvent.getX();
                int T1 = (int) od2Var.T1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (od2Var.R1 && od2Var.B1 && od2Var.U3 != -1 && x >= (i2 = od2Var.Q3) && x <= nm.M(48.0f) + i2 && T1 >= (i3 = od2Var.R3) && T1 <= nm.M(48.0f) + i3 && od2Var.T0.i.q != 4) {
                        od2Var.V3 = true;
                        od2Var.invalidate();
                        return true;
                    } else if (od2Var.R1 && od2Var.X0.G(x, T1)) {
                        J1.v = true;
                        return true;
                    } else if (od2Var.s2 == null || T1 < od2Var.b2) {
                        return false;
                    } else {
                        try {
                            int M = x - ((od2Var.s0 + nm.M(10.0f)) + od2Var.d2);
                            int i4 = T1 - od2Var.b2;
                            int lineForVertical = od2Var.s2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = od2Var.s2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = od2Var.s2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + od2Var.s2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) od2Var.W5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof e3f) && !e3f.h) || nm.E1()) {
                                return false;
                            }
                            ld6 ld6Var = od2Var.x4;
                            if (ld6Var == null || ld6Var.i != clickableSpanArr[0]) {
                                hd6Var.l(ld6Var, true);
                                ld6 ld6Var2 = new ld6(clickableSpanArr[0], od2Var.pc, f, i4, 0);
                                od2Var.x4 = ld6Var2;
                                if (od2Var.W5.b4()) {
                                    i = aje.xc;
                                } else {
                                    i = aje.we;
                                }
                                ld6Var2.d(aje.u0(i, od2Var.pc));
                                od2Var.B0 = -10;
                                od2Var.B4 = 2;
                                try {
                                    ad6 b = od2Var.x4.b();
                                    int[] d2 = d2(spannable, od2Var.x4.i);
                                    b.d(od2Var.s2, d2[0], 0.0f);
                                    od2Var.s2.getSelectionPath(d2[0], d2[1], b);
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                                hd6Var.a(od2Var.x4, 2);
                            }
                            od2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (od2Var.B4 != 2 && !J1.v && !od2Var.V3) {
                        od2Var.v3(2);
                        return false;
                    } else if (od2Var.V3) {
                        od2Var.V3 = false;
                        od2Var.playSoundEffect(0);
                        od2Var.F0(false);
                        od2Var.invalidate();
                        return false;
                    } else {
                        ld6 ld6Var3 = od2Var.x4;
                        if (ld6Var3 != null) {
                            CharacterStyle characterStyle = ld6Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                e21.u(od2Var.getContext(), ((URLSpan) od2Var.x4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(od2Var);
                            }
                            od2Var.v3(2);
                            return false;
                        }
                        J1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            sq0 sq0Var = (sq0) arrayList.get(i5);
                            if (njd.c(sq0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                od2Var.playSoundEffect(0);
                                od2Var.rb.P0(od2Var, sq0Var.i);
                                od2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        od2Var.v3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean M0() {
        xa7 xa7Var;
        if (this.qc && (xa7Var = this.W5) != null && xa7Var.b4() && aje.u0(aje.ob, this.pc) != 0) {
            return true;
        }
        return false;
    }

    public final int M1(int[] iArr, float f, float f2) {
        ua7 ua7Var;
        int i = -1;
        if (this.s3 != null) {
            float f3 = this.y3;
            if (f >= f3) {
                float f4 = this.z3;
                if (f2 >= f4 && f <= f3 + ua7Var.c) {
                    vd2 vd2Var = this.Hb;
                    if (f2 <= f4 + ua7Var.c(vd2Var)) {
                        float voiceHeaderShift = getVoiceHeaderShift();
                        float f5 = 0.0f;
                        if (voiceHeaderShift > 0.0f && f2 < (this.z3 + voiceHeaderShift) - nm.M(4.0f)) {
                            return -1;
                        }
                        float f6 = f2 - this.z3;
                        ta7 ta7Var = null;
                        int i2 = 0;
                        while (i2 < this.s3.f.size()) {
                            ta7 ta7Var2 = (ta7) this.s3.f.get(i2);
                            if (ta7Var != null && ta7Var2.r(this.s3.f, vd2Var) > f6) {
                                break;
                            }
                            i2++;
                            ta7Var = ta7Var2;
                        }
                        if (ta7Var != null && ta7Var.e != null) {
                            float f7 = this.y3;
                            if (ta7Var.n()) {
                                f5 = this.s3.e;
                            }
                            float f8 = f - (f7 - f5);
                            int lineForVertical = ta7Var.e.getLineForVertical((int) (f6 - (ta7Var.r(this.s3.f, vd2Var) + ta7Var.f)));
                            float lineLeft = ta7Var.e.getLineLeft(lineForVertical);
                            if (f8 >= lineLeft && f8 <= ta7Var.e.getLineWidth(lineForVertical) + lineLeft) {
                                int offsetForHorizontal = ta7Var.e.getOffsetForHorizontal(lineForVertical, f8) + ta7Var.n;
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

    public final boolean M2() {
        if (this.X5 != null) {
            return this.b6;
        }
        return this.J;
    }

    public void M3(xa7 xa7Var, ra7 ra7Var, boolean z, boolean z2, boolean z3) {
        N3(xa7Var, ra7Var, z, z2, z3, false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.N():void");
    }

    public final boolean N0(android.graphics.Canvas r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.N0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final void N1() {
        xa7 xa7Var = this.X5;
        if (xa7Var == null) {
            xa7Var = this.W5;
        }
        xa7 xa7Var2 = xa7Var;
        this.W5 = null;
        M3(xa7Var2, this.N, this.I, this.H, this.J);
    }

    public final boolean N2() {
        tub tubVar = this.Ta;
        if (tubVar != null) {
            return tubVar.verified;
        }
        qzc qzcVar = this.Ra;
        if (qzcVar != null && qzcVar.verified) {
            return true;
        }
        return false;
    }

    public void N3(xa7 xa7Var, ra7 ra7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.R0) {
            L3(xa7Var, ra7Var, z, z2, z3, z4);
            return;
        }
        this.X5 = xa7Var;
        this.Y5 = ra7Var;
        this.a6 = z;
        this.Z5 = z2;
        this.b6 = z3;
        this.c6 = z4;
    }

    public final boolean O(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.O(android.view.MotionEvent):boolean");
    }

    public void O0(Canvas canvas) {
        if (!this.W5.O0 && this.la != 1.0f) {
            cd2 cd2Var = this.X0;
            int[] iArr = cd2Var.a1;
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
            RectF rectF = nm.P;
            rectF.set(cd2Var.O0, cd2Var.P0, cd2Var.v(), cd2Var.w());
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
            if (this.W5.B5()) {
                cd2Var.g(canvas);
            } else {
                float f5 = cd2Var.O0;
                float f6 = cd2Var.P0;
                float f7 = cd2Var.Q0;
                float f8 = cd2Var.R0;
                ImageReceiver imageReceiver = this.Y0;
                imageReceiver.g0(f5, f6, f7, f8);
                imageReceiver.q0(cd2Var.a1);
                imageReceiver.g(canvas);
            }
            P0(canvas);
            canvas.restore();
        }
    }

    public final boolean O2(float f) {
        if (this.T6 != null) {
            int i = this.V6;
            if (f >= i && f <= i + this.W6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void O3(int i) {
        this.h = i;
    }

    public final boolean P(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.P(android.view.MotionEvent):boolean");
    }

    public void P0(Canvas canvas) {
        if (this.pa == null) {
            return;
        }
        canvas.save();
        cd2 cd2Var = this.X0;
        canvas.translate(cd2Var.O0, cd2Var.P0);
        this.pa.c(canvas, this, (int) cd2Var.Q0, (int) cd2Var.R0, cd2Var.getAlpha(), this.rd);
        canvas.restore();
        invalidate();
    }

    public final ColorFilter P1(int i, int i2) {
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

    public final void P3(int i, int i2) {
        x97 x97Var;
        this.O0 = i;
        this.P0 = i2;
        this.Bb = i2;
        if ((this.W5 != null && q2() && this.W5.e6()) || ((x97Var = this.T6) != null && x97Var.a != null)) {
            invalidate();
        }
    }

    public final int Q() {
        return og4.I(this.g6).l(getFilename());
    }

    public final boolean Q0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        xa7 xa7Var;
        hd2 hd2Var;
        String str;
        boolean c = njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.g6;
        if (!c && !njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (njd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                vfa B = vfa.B(i2);
                xa7 xa7Var2 = this.W5;
                if (xa7Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(xa7.E0(xa7Var2.k));
                    sb.append("_");
                    sb.append(xa7Var2.j1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) njd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (hd2Var = this.rb) != null && hd2Var.p1(this, 3) && TextUtils.equals(this.rb.W0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            vfa B2 = vfa.B(i2);
            if (this.W5 != null && keyboardButtonProto != null) {
                if (njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(xa7.E0(xa7Var.k) + "_" + xa7Var.j1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
            }
        }
        return false;
    }

    public final boolean Q2() {
        if (this.X5 != null) {
            return this.c6;
        }
        return this.K;
    }

    public final void Q3() {
        R3(getX(), this.Ab, getMeasuredWidth(), this.Bb);
    }

    public final boolean R(MotionEvent motionEvent) {
        wu9 wu9Var;
        od2 od2Var;
        hd2 hd2Var;
        tub tubVar;
        int i;
        tub tubVar2;
        if (this.E9 && this.p9 != null && (wu9Var = this.b3) != null && (this.Ia != null || this.Ja != null)) {
            boolean contains = wu9Var.getBounds().contains((int) motionEvent.getX(), (int) T1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.c3 = contains;
                if (contains) {
                    this.b3.setHotspot((int) motionEvent.getX(), (int) T1(motionEvent));
                    this.b3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.c3 && (hd2Var = this.rb) != null) {
                    if (this.a7) {
                        qzc qzcVar = this.Sa;
                        if (qzcVar != null && qzcVar.bot_inline_placeholder == null) {
                            hd2Var.w0(this, qzcVar.id);
                        } else {
                            String p = n6f.p(qzcVar);
                            hd2 hd2Var2 = this.rb;
                            if (p == null) {
                                p = this.W5.k.via_bot_name;
                            }
                            hd2Var2.e0(p);
                        }
                    } else {
                        qzc qzcVar2 = this.Ia;
                        if (qzcVar2 != null) {
                            hd2Var.W1(this, qzcVar2, motionEvent.getX(), T1(motionEvent));
                        } else {
                            tub tubVar3 = this.Ja;
                            if (tubVar3 != null) {
                                hfc hfcVar = this.W5.k.fwd_from;
                                if (hfcVar != null) {
                                    int i2 = hfcVar.channel_post;
                                    tubVar = this.Ta;
                                    i = i2;
                                } else {
                                    tubVar = tubVar3;
                                    i = 0;
                                }
                                if (tubVar != null) {
                                    tubVar2 = tubVar;
                                } else {
                                    tubVar2 = tubVar3;
                                }
                                od2Var = this;
                                hd2Var.c0(od2Var, tubVar2, i, this.k1, this.l1, false);
                                od2Var.b3.setState(StateSet.NOTHING);
                                od2Var.c3 = false;
                                return od2Var.c3;
                            }
                        }
                    }
                }
                od2Var = this;
                od2Var.b3.setState(StateSet.NOTHING);
                od2Var.c3 = false;
                return od2Var.c3;
            }
            od2Var = this;
            return od2Var.c3;
        }
        this.c3 = false;
        return false;
    }

    public final void R0(float f, Canvas canvas, boolean z) {
        ua7 ua7Var;
        jn jnVar = this.Za;
        vd2 vd2Var = this.Hb;
        if (jnVar != null && (this.s3 != null || vd2Var.e1 != null)) {
            jnVar.a();
        }
        if (vd2Var.c1 && vd2Var.N1 != 1.0f && (ua7Var = this.s3) != null && vd2Var.e1 != null) {
            boolean z2 = this.Vd;
            boolean z3 = !z2;
            if (z2) {
                ua7Var = vd2Var.e1;
            }
            S0(canvas, ua7Var, z3, z, f);
        } else {
            if (vd2Var.b1) {
                float f2 = vd2Var.N1;
                if (f2 != 1.0f) {
                    S0(canvas, vd2Var.e1, false, z, (1.0f - f2) * f);
                    S0(canvas, this.s3, true, z, f * vd2Var.N1);
                }
            }
            S0(canvas, this.s3, true, z, f);
        }
        if (!z) {
            I0(canvas, f);
        }
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.k != null && xa7Var.g5()) {
            xa7 xa7Var2 = this.W5;
            if (!xa7Var2.k.voiceTranscriptionFinal && xxe.o(xa7Var2)) {
                invalidate();
            }
        }
    }

    public final boolean R2() {
        int i;
        xa7 xa7Var = this.W5;
        if (xa7Var != null && this.P1 == 3 && this.s3 != null && !this.z1 && this.N == null && xa7Var.g5()) {
            hd2 hd2Var = this.rb;
            if (hd2Var != null) {
                i = hd2Var.y0();
            } else {
                i = 0;
            }
            if (i > 0 && getMeasuredHeight() >= i * 0.75f) {
                return true;
            }
        }
        return false;
    }

    public final void R3(float f, float f2, int i, int i2) {
        this.Q.c(i, i2, f, f2 + this.c0 + this.j0 + this.l0);
    }

    public final boolean S(MotionEvent motionEvent) {
        hd2 hd2Var;
        qzc qzcVar;
        TLRPC.Document document;
        if (this.E9 && this.p9 != null && this.b3 != null && ((this.Ia != null || this.Ja != null) && this.Ma != null && this.Pa != null)) {
            boolean contains = this.h3.getBounds().contains((int) motionEvent.getX(), (int) T1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.i3 = contains;
                if (contains) {
                    this.h3.setHotspot((int) motionEvent.getX(), (int) T1(motionEvent));
                    this.h3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.i3 && (hd2Var = this.rb) != null && (qzcVar = this.Ia) != null) {
                    Drawable drawable = this.Pa.f[0];
                    if (drawable instanceof cn) {
                        document = ((cn) drawable).e;
                    } else {
                        document = null;
                    }
                    hd2Var.V0(this, qzcVar, document, this.Oa);
                    z2();
                }
                this.h3.setState(StateSet.NOTHING);
                this.i3 = false;
            }
            return this.i3;
        }
        this.i3 = false;
        return false;
    }

    public final void S0(android.graphics.Canvas r45, defpackage.ua7 r46, boolean r47, boolean r48, float r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.S0(android.graphics.Canvas, ua7, boolean, boolean, float):void");
    }

    public final x97 S1(boolean z) {
        boolean z2;
        if (z) {
            oa7 oa7Var = this.O;
            if (oa7Var != null && (oa7Var.l & 8) == 0 && this.N.i && !this.M) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean b4 = this.W5.b4();
            boolean z3 = this.I6;
            if (b4) {
                if (!z3 && !this.M && !z2) {
                    this.T6 = r3("drawableMsgOut");
                } else {
                    this.T6 = r3("drawableMsgOutMedia");
                }
            } else if (!z3 && !this.M && !z2) {
                this.T6 = (x97) g2("drawableMsgIn");
            } else {
                this.T6 = (x97) g2("drawableMsgInMedia");
            }
        }
        this.T6.f();
        return this.T6;
    }

    public final boolean S2() {
        hfc hfcVar;
        cic cicVar;
        TLRPC.Message message;
        xa7 xa7Var = this.W5;
        if (!xa7Var.m2) {
            if (xa7.E0(xa7Var.k) != 489000 || (message = this.W5.k) == null || message.fwd_from == null) {
                if (!this.W5.D4() && !this.W5.I3()) {
                    if (!this.m6 || this.B6) {
                        TLRPC.Message message2 = this.W5.k;
                        if (message2 == null || (hfcVar = message2.fwd_from) == null || (cicVar = hfcVar.from_id) == null || message2.via_bot_id == 0 || fj3.n(cicVar) != fj3.n(this.W5.k.peer_id)) {
                            if (!E2()) {
                                if (!this.B6 || this.W5.D != 0) {
                                    if (!this.H && this.D9 && this.l6) {
                                        if (this.W5.b4()) {
                                            if ((this.W5.M4() && this.W5.B3()) || this.W5.k2) {
                                                return true;
                                            }
                                        } else {
                                            return true;
                                        }
                                    }
                                    if (!this.W5.L3() || this.W5.k.fwd_from.from_id != null) {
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
    public final void T(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.T(java.lang.String):void");
    }

    public final void T0(Canvas canvas) {
        xa7 xa7Var;
        float f;
        xa7 xa7Var2 = this.W5;
        if ((xa7Var2 == null || !xa7Var2.D4()) && (xa7Var = this.W5) != null && !xa7Var.A4()) {
            xa7 xa7Var3 = this.W5;
            if (xa7Var3.D != 27 && !xa7Var3.z4() && this.p1 != null) {
                if (this.q1 || this.r1) {
                    oa7 oa7Var = this.O;
                    if (oa7Var != null) {
                        int i = oa7Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    ra7 ra7Var = this.N;
                    if (ra7Var != null && ra7Var.d.size() > 1) {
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

    public final float T1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.c0) - this.j0) - this.l0;
    }

    public final boolean T2(xa7 xa7Var) {
        hfc hfcVar = xa7Var.k.fwd_from;
        if (hfcVar != null && hfcVar.saved_from_peer != null) {
            hd2 hd2Var = this.rb;
            if (hd2Var == null || hd2Var.L()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void T3(float f, float f2, boolean z) {
        float f3;
        boolean z2;
        if (this.f != z) {
            this.f = z;
            N();
            if (z) {
                invalidate();
            }
        }
        cd2 cd2Var = this.X0;
        float f4 = f - cd2Var.P0;
        float measuredHeight = f2 - (getMeasuredHeight() - cd2Var.w());
        float f5 = cd2Var.R0;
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
        cd2Var.D1 = z2;
    }

    public final boolean U(defpackage.xa7 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.U(xa7):boolean");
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
        vd2 vd2Var = this.Hb;
        jd9 jd9Var = this.R;
        if (z) {
            if (!this.W5.b4()) {
                vo7 vo7Var = aje.y3;
                if (Z3()) {
                    u0 = aje.u0(aje.ed, this.pc);
                } else {
                    if (z3) {
                        i = aje.zb;
                    } else {
                        i = aje.ed;
                    }
                    u0 = aje.u0(i, this.pc);
                }
                vo7Var.a(u0);
                if (Z3()) {
                    f7 = (getPhotoBottom() + this.z0) - nm.M(9.0f);
                } else {
                    if (!this.I && !this.H) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - nm.M(f6)) + f3;
                    if (this.Xb && !C2()) {
                        if (this.M) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (jd9Var.i(vd2Var.N1) + nm.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.W5.r1) {
                    i2 = nm.M(11.0f);
                }
                hh0.s(vo7Var, f4 + i2, f7 - nm.M(12.0f));
                vo7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, vo7Var.getBounds().centerX(), vo7Var.getBounds().centerY());
                }
                vo7Var.draw(canvas);
                vo7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.W5.b4()) {
            if (!this.W5.r1) {
                i2 = nm.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (Z3()) {
                M = (getPhotoBottom() + this.z0) - nm.M(21.5f);
            } else {
                if (!this.I && !this.H) {
                    f12 = 20.5f;
                }
                M = (f - nm.M(f12)) + f3;
                if (this.Xb) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * jd9Var.i(vd2Var.N1);
                }
            }
            RectF rectF = this.i4;
            rectF.set(f11, M, nm.M(14.0f) + f11, nm.M(14.0f) + M);
            int alpha = aje.Z1.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            aje.Z1.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), aje.Z1);
            aje.Z1.setAlpha(alpha);
            Drawable g2 = g2("drawableMsgError");
            hh0.s(g2, f11 + nm.M(6.0f), M + nm.M(2.0f));
            g2.setAlpha(i3);
            g2.draw(canvas);
            g2.setAlpha(255);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final String U1(xa7 xa7Var) {
        if (this.H5) {
            return ki6.N0("PsaMessage_" + xa7Var.k.fwd_from.psa_type);
        }
        return ki6.M0(2131750483, null);
    }

    public final boolean U2(defpackage.xa7 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.U2(xa7):boolean");
    }

    public final void U3(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        ft9 ft9Var;
        vd2 vd2Var;
        ta7 ta7Var;
        xa7 xa7Var;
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
        if ((!this.O5.isEmpty() || (this.s != null && (xa7Var = this.W5) != null && xa7Var.D == 27)) && this.Ab != f2) {
            invalidate();
        }
        this.Ab = f2;
        if (i3 != this.P0 || f != this.Q0) {
            this.Q0 = f;
            this.P0 = i3;
        }
        if (this.W5 != null && q2() && this.W5.e6()) {
            invalidate();
        }
        xa7 xa7Var2 = this.W5;
        if (xa7Var2 != null && xa7Var2.C2 != null) {
            int i11 = i - this.x0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.W5.C2.size();
                vd2Var = this.Hb;
                if (i12 >= size || ((ta7) this.W5.C2.get(i12)).r(this.W5.C2, vd2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.W5.C2.size()) {
                float r = ((ta7) this.W5.C2.get(i13)).r(this.W5.C2, vd2Var);
                float l = ta7Var.f + r + ta7Var.l(vd2Var) + ta7Var.h;
                float f3 = i11;
                if (y2(r, l, f3, i11 + i2)) {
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
                        in inVar = (in) this.Za.a.get(i17);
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
        xa7 xa7Var3 = this.W5;
        if (xa7Var3 != null && (ft9Var = xa7Var3.z2) != null) {
            ArrayList arrayList = ft9Var.g;
            int i18 = i - this.x0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                bs9 bs9Var = (bs9) arrayList.get(i21);
                if (bs9Var.W || bs9Var.X) {
                    float f4 = bs9Var.S;
                    float f5 = i18 + i2;
                    if (y2(f4, bs9Var.J() + f4, i18, f5)) {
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
                md2 md2Var = (md2) arrayList2.get(i24);
                int i25 = md2Var.b + this.tb;
                if (y2(i25, i25 + md2Var.c, this.ad, i10 + this.cd)) {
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
            if (Math.abs(this.o9 - Math.max(Math.min(nm.M(4.0f) + (-this.bd), this.m9 - nm.M(42.0f)), nm.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        jd9 jd9Var = this.R;
        int i26 = jd9Var.c;
        boolean y22 = y2(i26, i26 + jd9Var.m, this.ad, i9 + this.cd);
        if (this.b5 != y22) {
            this.b5 = y22;
            invalidate();
        }
    }

    public final boolean V(MotionEvent motionEvent) {
        byte b;
        oa7 oa7Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!D2() || this.W5.D == 16) && (((b = this.P1) != 5 && b != 1) || (oa7Var = this.O) == null || (oa7Var.l & 4) != 0)) {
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
                int T1 = (int) T1(motionEvent);
                int action = motionEvent.getAction();
                Drawable[] drawableArr = this.M2;
                if (action == 0) {
                    xa7 xa7Var = this.W5;
                    if (xa7Var.D == 16) {
                        boolean W4 = xa7Var.W4();
                        int i4 = this.Y3;
                        if (x >= i4) {
                            if (ki6.a0) {
                                M = 0;
                            } else {
                                M = this.j7 - nm.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!W4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= nm.M(i + 30) + i5 && T1 >= this.Z3 - nm.M(14.0f)) {
                                if (T1 <= nm.M(50.0f) + this.Z3) {
                                    this.f4 = true;
                                    this.O2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.Y3;
                                        if (ki6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.j7 - nm.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!W4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = nm.M(i2) + i7;
                                        Drawable[] drawableArr2 = aje.A4;
                                        int w = mq1.w(2, M3, drawableArr2[W4 ? 1 : 0]);
                                        int j = mq1.j(2, this.Z3, drawableArr2[W4 ? 1 : 0]);
                                        drawableArr[0].setBounds(w - nm.M(20.0f), j - nm.M(20.0f), nm.M(20.0f) + w, nm.M(20.0f) + j);
                                        drawableArr[0].setHotspot(x, T1);
                                        drawableArr[0].setState(this.Q2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.Y3 - nm.M(20.0f)) {
                        if (x <= nm.M(20.0f) + this.Y3 && T1 >= this.Z3 - nm.M(4.0f)) {
                            if (T1 <= nm.M(30.0f) + this.Z3) {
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
                        this.rb.b2(this, this.Y3, this.Z3);
                        invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 2 && this.W5.D == 16 && this.f4 && (drawable = drawableArr[0]) != null) {
                    drawable.setHotspot(x, T1);
                }
            }
        }
        return false;
    }

    public final void V0(Canvas canvas, float f) {
        int i;
        int i2;
        if (this.Z8 == 3) {
            int M = nm.M(32.0f);
            if (this.v7 != null) {
                this.m9 -= nm.M(18.0f);
                M += nm.M(18.0f);
            }
            float f2 = this.l9;
            float f3 = this.m9 + M;
            RectF rectF = this.i4;
            rectF.set(f2, this.m9, nm.M(32.0f) + f2, f3);
            Q3();
            float M2 = nm.M(16.0f);
            float M3 = nm.M(16.0f);
            int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i3 == 0 && this.c9) {
                i = 2;
            } else {
                i = 1;
            }
            canvas.drawRoundRect(rectF, M2, M3, e2(f, i));
            Drawable R0 = aje.R0("drawableCommentSticker");
            if (C2()) {
                Drawable drawable = this.ud;
                if (drawable == null) {
                    drawable = R0.getConstantState().newDrawable().mutate();
                    this.ud = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.Na, this.pc), PorterDuff.Mode.SRC_IN));
                R0 = this.ud;
            }
            hh0.s(R0, this.l9 + nm.M(4.0f), this.m9 + nm.M(4.0f));
            if (i3 != 0) {
                R0.setAlpha((int) (f * 255.0f));
                R0.draw(canvas);
                R0.setAlpha(255);
            } else {
                R0.draw(canvas);
            }
            if (this.v7 != null) {
                TextPaint textPaint = aje.y2;
                if (C2()) {
                    i2 = aje.Na;
                } else {
                    i2 = aje.Id;
                }
                textPaint.setColor(aje.u0(i2, this.pc));
                aje.y2.setAlpha((int) (f * 255.0f));
                vd2 vd2Var = this.Hb;
                if (vd2Var.V) {
                    if (vd2Var.W != null) {
                        canvas.save();
                        aje.y2.setAlpha((int) ((1.0d - vd2Var.N1) * 255.0d * f));
                        canvas.translate(this.l9 + ((nm.M(32.0f) - vd2Var.Y) / 2), this.m9 + nm.M(30.0f));
                        vd2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    aje.y2.setAlpha((int) (vd2Var.N1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.l9 + ((nm.M(32.0f) - this.D7) / 2), this.m9 + nm.M(30.0f));
                this.v7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final float V1(boolean z) {
        float f;
        aa9 aa9Var;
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
        if (!z && (aa9Var = this.u3) != null) {
            return (1.0f - aa9Var.k.f(false, 1.0f)) * f;
        }
        return f;
    }

    public final boolean V2() {
        if (this.X5 != null) {
            return this.a6;
        }
        return this.I;
    }

    public final void V3(int r22, defpackage.xa7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.V3(int, xa7):void");
    }

    public final boolean W(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.W(android.view.MotionEvent):boolean");
    }

    public final void W0(android.graphics.Canvas r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.W0(android.graphics.Canvas, float):void");
    }

    public final boolean W2() {
        if (this.X5 != null) {
            return this.Z5;
        }
        return this.H;
    }

    public final void W3() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (this.W5.b4()) {
            TextPaint textPaint = aje.i2;
            int i6 = aje.Qc;
            textPaint.setColor(aje.u0(i6, this.pc));
            aje.r2.setColor(aje.u0(i6, this.pc));
            aje.j2.setColor(aje.u0(i6, this.pc));
            aje.k2.setColor(aje.u0(i6, this.pc));
            aje.l2.setColor(aje.u0(i6, this.pc));
            TextPaint textPaint2 = aje.r2;
            TextPaint textPaint3 = aje.T2;
            TextPaint textPaint4 = aje.U2;
            TextPaint textPaint5 = aje.i2;
            TextPaint textPaint6 = aje.j2;
            TextPaint textPaint7 = aje.k2;
            TextPaint textPaint8 = aje.l2;
            int u0 = aje.u0(aje.Sc, this.pc);
            textPaint8.linkColor = u0;
            textPaint7.linkColor = u0;
            textPaint6.linkColor = u0;
            textPaint5.linkColor = u0;
            textPaint4.linkColor = u0;
            textPaint3.linkColor = u0;
            textPaint2.linkColor = u0;
        } else {
            TextPaint textPaint9 = aje.i2;
            int i7 = aje.Pc;
            textPaint9.setColor(aje.u0(i7, this.pc));
            aje.r2.setColor(aje.u0(i7, this.pc));
            aje.j2.setColor(aje.u0(i7, this.pc));
            aje.k2.setColor(aje.u0(i7, this.pc));
            aje.l2.setColor(aje.u0(i7, this.pc));
            TextPaint textPaint10 = aje.r2;
            TextPaint textPaint11 = aje.T2;
            TextPaint textPaint12 = aje.U2;
            TextPaint textPaint13 = aje.i2;
            TextPaint textPaint14 = aje.j2;
            TextPaint textPaint15 = aje.k2;
            TextPaint textPaint16 = aje.l2;
            int u02 = aje.u0(aje.Rc, this.pc);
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
            dd2 dd2Var = this.J4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.W5.b4()) {
                        int u03 = aje.u0(aje.hc, this.pc);
                        int u04 = aje.u0(aje.ic, this.pc);
                        int i8 = aje.kc;
                        dd2Var.f(u03, u04, aje.u0(i8, this.pc), aje.u0(i8, this.pc), aje.u0(aje.jc, this.pc));
                    } else if (this.U1 && this.w8 != null) {
                        int b2 = aje.b(aje.u0(aje.fe, this.pc), this.w8.h());
                        int b3 = aje.b(aje.u0(aje.ge, this.pc), this.w8.h());
                        int i9 = aje.ie;
                        dd2Var.f(b2, b3, aje.b(aje.u0(i9, this.pc), this.w8.h()), aje.b(aje.u0(i9, this.pc), this.w8.h()), aje.b(aje.u0(aje.he, this.pc), this.w8.h()));
                    } else {
                        int u05 = aje.u0(aje.fe, this.pc);
                        int u06 = aje.u0(aje.ge, this.pc);
                        int i10 = aje.ie;
                        dd2Var.f(u05, u06, aje.u0(i10, this.pc), aje.u0(i10, this.pc), aje.u0(aje.he, this.pc));
                    }
                }
            } else {
                boolean b4 = this.W5.b4();
                d7a d7aVar = this.K4;
                if (b4) {
                    d7aVar.e(aje.u0(aje.lc, this.pc), aje.u0(aje.nc, this.pc), aje.u0(aje.mc, this.pc));
                    int u07 = aje.u0(aje.hc, this.pc);
                    int u08 = aje.u0(aje.ic, this.pc);
                    int i11 = aje.kc;
                    dd2Var.f(u07, u08, aje.u0(i11, this.pc), aje.u0(i11, this.pc), aje.u0(aje.jc, this.pc));
                } else if (this.U1 && this.w8 != null) {
                    d7aVar.e(aje.b(aje.u0(aje.je, this.pc), this.w8.h()), aje.b(aje.u0(aje.le, this.pc), this.w8.h()), aje.b(aje.u0(aje.ke, this.pc), this.w8.h()));
                    int b5 = aje.b(aje.u0(aje.fe, this.pc), this.w8.h());
                    int b6 = aje.b(aje.u0(aje.ge, this.pc), this.w8.h());
                    int i12 = aje.ie;
                    dd2Var.f(b5, b6, aje.b(aje.u0(i12, this.pc), this.w8.h()), aje.b(aje.u0(i12, this.pc), this.w8.h()), aje.b(aje.u0(aje.he, this.pc), this.w8.h()));
                } else if (C2()) {
                    int u09 = aje.u0(aje.je, this.pc);
                    d7aVar.e(u09, aje.u0(aje.le, this.pc), aje.q1(2.2f, u09));
                    int u010 = aje.u0(aje.fe, this.pc);
                    int u011 = aje.u0(aje.ge, this.pc);
                    int i13 = aje.ie;
                    dd2Var.f(u010, u011, aje.u0(i13, this.pc), aje.u0(i13, this.pc), aje.u0(aje.he, this.pc));
                } else {
                    d7aVar.e(aje.u0(aje.je, this.pc), aje.u0(aje.le, this.pc), aje.u0(aje.ke, this.pc));
                    int u012 = aje.u0(aje.fe, this.pc);
                    int u013 = aje.u0(aje.ge, this.pc);
                    int i14 = aje.ie;
                    dd2Var.f(u012, u013, aje.u0(i14, this.pc), aje.u0(i14, this.pc), aje.u0(aje.he, this.pc));
                }
            }
        }
        xa7 xa7Var = this.W5;
        if (xa7Var.D == 5) {
            TextPaint textPaint17 = aje.N2;
            if (C2()) {
                if (this.W5.b4()) {
                    i4 = aje.dc;
                } else {
                    i4 = aje.Yd;
                }
            } else {
                i4 = aje.Tc;
            }
            int u014 = aje.u0(i4, this.pc);
            boolean K2 = K2();
            xa7 xa7Var2 = this.W5;
            if (K2) {
                if (xa7Var2.b4()) {
                    i5 = aje.Yb;
                } else {
                    i5 = aje.Zd;
                }
            } else if (xa7Var2.b4()) {
                i5 = aje.dc;
            } else {
                i5 = aje.Yd;
            }
            textPaint17.setColor(ro2.f(getVideoTranscriptionProgress(), u014, aje.u0(i5, this.pc)));
        } else if (this.I6) {
            if (xa7Var.e6()) {
                TextPaint textPaint18 = aje.N2;
                if (D2()) {
                    i3 = aje.za;
                } else {
                    i3 = aje.Tc;
                }
                textPaint18.setColor(aje.u0(i3, this.pc));
                return;
            }
            aje.N2.setColor(aje.u0(aje.Vd, this.pc));
        } else if (xa7Var.b4()) {
            TextPaint textPaint19 = aje.N2;
            if (K2()) {
                i2 = aje.Yb;
            } else {
                i2 = aje.dc;
            }
            textPaint19.setColor(aje.u0(i2, this.pc));
        } else {
            TextPaint textPaint20 = aje.N2;
            if (K2()) {
                i = aje.Zd;
            } else {
                i = aje.Yd;
            }
            textPaint20.setColor(aje.u0(i, this.pc));
        }
    }

    public final boolean X(MotionEvent motionEvent) {
        om8 Q1;
        hd2 hd2Var = this.rb;
        if (hd2Var == null) {
            Q1 = null;
        } else {
            Q1 = hd2Var.Q1();
        }
        om8 om8Var = Q1;
        int i = 0;
        if (this.W5 != null) {
            cd2 cd2Var = this.X0;
            if (cd2Var.D() && om8Var != null && !this.W5.F4() && !this.W5.R2() && ((!xa7.Y4(this.W5.k) || this.N5) && !this.Xb && !this.W5.U2() && ((!this.W5.h3() || xa7.G3(this.W5.k)) && !this.W5.B5()))) {
                xa7 xa7Var = this.W5;
                oxa oxaVar = this.pa;
                if (oxaVar != null) {
                    Integer num = (Integer) oxaVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return om8Var.b(motionEvent, this, cd2Var, xa7Var, i);
            }
        }
        return false;
    }

    public final void X0(Canvas canvas, float f, float f2, float f3) {
        this.we = false;
        if (n2() && E2() && this.p9 != null && f3 > 0.0f) {
            float M = nm.M(40.0f);
            float compactAvatarColumnWidth = f - getCompactAvatarColumnWidth();
            float height = ((this.p9.getHeight() / 2.0f) + f2) - nm.M(11.0f);
            this.ve.set(compactAvatarColumnWidth, height, compactAvatarColumnWidth + M, height + M);
            cd2 cd2Var = this.I7;
            float f4 = cd2Var.O0;
            float f5 = cd2Var.P0;
            float f6 = cd2Var.Q0;
            float f7 = cd2Var.R0;
            float alpha = cd2Var.getAlpha();
            boolean z = cd2Var.U0;
            cd2Var.t0(true, false);
            cd2Var.g0(compactAvatarColumnWidth, height, M, M);
            cd2Var.setAlpha(f3);
            cd2Var.g(canvas);
            cd2Var.g0(f4, f5, f6, f7);
            cd2Var.setAlpha(alpha);
            cd2Var.t0(z, false);
            this.we = true;
            float f8 = (M / 2.0f) + compactAvatarColumnWidth;
            if (this.Lc) {
                this.Lc = false;
                float f9 = this.Nc;
                nd2 nd2Var = this.Q6;
                if (nd2Var != null) {
                    nd2Var.f.set(f8, f9, this.Mc, height - nm.M(4.0f));
                    nd2 nd2Var2 = this.Q6;
                    RectF rectF = nd2Var2.f;
                    Matrix matrix = nd2Var2.j;
                    canvas.getMatrix(matrix);
                    matrix.mapRect(rectF);
                    this.Q6.g = this.Jc.getColor();
                    if (this.P6 != 511) {
                        return;
                    }
                }
                Path path = this.Kc;
                float f10 = this.Mc;
                float M2 = nm.M(7.0f);
                path.rewind();
                path.moveTo(f8, height - nm.M(4.0f));
                path.lineTo(f8, f9 + M2);
                path.quadTo(f8, f9, M2 + f8, f9);
                path.lineTo(f10, f9);
                canvas.drawPath(this.Kc, this.Jc);
            }
        }
    }

    public final String X1(long j) {
        tub O0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.g6;
        if (i > 0) {
            qzc b2 = gj7.w1(i2).b2(Long.valueOf(j));
            if (b2 != null) {
                return n6f.r(b2);
            }
            return null;
        } else if (i < 0 && (O0 = gj7.w1(i2).O0(Long.valueOf(-j))) != null) {
            return O0.title;
        } else {
            return null;
        }
    }

    public final boolean X2() {
        if (this.Xb && this.Yb) {
            return true;
        }
        return false;
    }

    public final boolean X3() {
        ra7 ra7Var;
        xa7 xa7Var = this.W5;
        if (xa7Var != null && !xa7Var.t1 && !xa7Var.D4()) {
            oa7 oa7Var = this.O;
            if ((oa7Var == null || ((ra7Var = this.N) != null && ra7Var.i && (oa7Var.l & 8) == 0)) && !this.Hb.x0) {
                if (!this.x || !xa7.e5(this.W5.k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void Y() {
        yp8 yp8Var;
        yp8 yp8Var2;
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.f4()) {
            ud2 ud2Var = this.A2;
            if (ud2Var != null && (yp8Var2 = ud2Var.n) != null) {
                yp8Var2.c();
            }
            ud2 ud2Var2 = this.A2;
            if (ud2Var2 != null && (yp8Var = ud2Var2.m) != null) {
                yp8Var.c();
            }
        }
    }

    public final void Y0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.Y0(android.graphics.Canvas):void");
    }

    public final float Y1(boolean z) {
        int compactAvatarColumnDp;
        h63 h63Var;
        float f = this.ke;
        xa7 xa7Var = this.W5;
        if (xa7Var != null && !xa7Var.b4()) {
            if (z) {
                if (!this.q1) {
                    if (this.r1) {
                        h63Var = h63.i;
                    }
                } else {
                    h63Var = h63.g;
                }
                this.u1 = (int) Math.ceil(h63Var.getInterpolation(this.s1) * nm.M(35.0f));
                if (this.W5.D == 36) {
                    if (nm.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
                        this.u1 = 0;
                    }
                }
            }
            f += this.u1;
            if (C2()) {
                return f + getCompactSideMenuShift();
            }
            if (this.f7 && this.O != null) {
                if (o3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                return (nm.M(71 - compactAvatarColumnDp) * this.h7) + f;
            }
        }
        return f;
    }

    public final boolean Y2() {
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.f5()) {
            return false;
        }
        return true;
    }

    public final boolean Y3() {
        if (!D2()) {
            if ((this.N == null || (this.O.l & 4) != 0) && !this.U1) {
                xa7 xa7Var = this.W5;
                if (xa7Var != null) {
                    if (!xa7Var.k2 && !xa7Var.D4()) {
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

    public final void Z(boolean z) {
        xa7 xa7Var;
        boolean z2;
        xa7 xa7Var2;
        byte[] bArr;
        ud2 ud2Var = this.A2;
        if (ud2Var != null && ud2Var.k != null && (xa7Var = this.W5) != null && xa7Var.f4()) {
            TLRPC.MessageMedia r1 = xa7.r1(this.W5);
            boolean z3 = false;
            if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) r1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            mq8 mq8Var = this.A2.k;
            if (z2) {
                vfa B = vfa.B(this.g6);
                if (this.W5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + xa7Var2.I1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            fo0 fo0Var = mq8Var.f;
            if (fo0Var.f != z3) {
                fo0Var.a(z3, z);
            }
        }
    }

    public final void Z0(Canvas canvas) {
        float f;
        float f2;
        od2 od2Var;
        Canvas canvas2;
        int i = 0;
        this.Lc = false;
        if (this.Rc || this.Sc) {
            oa7 oa7Var = this.O;
            if (oa7Var == null || (oa7Var.c == 0 && oa7Var.a == 0)) {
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
                float compactHeaderTextShrink = (getCompactHeaderTextShrink() * 0.6f) + nm.M(f);
                if (n2() && this.H && !E2()) {
                    f2 = nm.M(2.0f);
                } else {
                    float O = nm.O(-0.5f);
                    if (n2()) {
                        i = nm.M(1.0f);
                    }
                    f2 = i + O;
                }
                float M = (compactHeaderTextShrink - f2) - nm.M(2.33f);
                if (this.Uc) {
                    if (this.L) {
                        f3 = 9.0f;
                    }
                    M = nm.M(f3) + this.Vc;
                }
                float f4 = M;
                if (this.Rc) {
                    od2Var = this;
                    canvas2 = canvas;
                    od2Var.b1(canvas2, this.Oc, compactLeft, f4, compactHeaderColor);
                    f4 += nm.M(24.0f);
                } else {
                    od2Var = this;
                    canvas2 = canvas;
                }
                if (od2Var.Sc) {
                    od2Var.b1(canvas2, od2Var.Pc, compactLeft, f4, compactHeaderColor);
                }
            }
        }
    }

    public final ImageReceiver Z1(int i) {
        TLRPC.PollAnswer pollAnswer;
        yp8 yp8Var;
        yp8 yp8Var2;
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.D == 17) {
            if (i == -2) {
                ud2 ud2Var = this.A2;
                if (ud2Var != null && (yp8Var2 = ud2Var.m) != null) {
                    return yp8Var2.b;
                }
                return null;
            } else if (i == -3) {
                ud2 ud2Var2 = this.A2;
                if (ud2Var2 != null && (yp8Var = ud2Var2.n) != null) {
                    return yp8Var.b;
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
                        md2 md2Var = (md2) obj;
                        wp8 wp8Var = md2Var.x;
                        if (wp8Var != null && (pollAnswer = md2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return wp8Var.c;
                        }
                    }
                }
            }
        }
        vj5 vj5Var = this.d6;
        if (vj5Var != null) {
            ArrayList arrayList2 = vj5Var.c;
            tj5 tj5Var = vj5Var.b;
            if (tj5Var != null && i >= 0 && i < tj5Var.a.size()) {
                efc efcVar = (efc) vj5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((uj5) arrayList2.get(i3)).J == efcVar) {
                        return ((uj5) arrayList2.get(i3)).f;
                    }
                }
                return null;
            }
            return null;
        }
        return this.X0;
    }

    public final boolean Z2() {
        xa7 xa7Var;
        if (this.g7 && (xa7Var = this.W5) != null && !xa7Var.b4() && this.O == null && !C2()) {
            return true;
        }
        return false;
    }

    public final boolean Z3() {
        xa7 xa7Var;
        xa7 xa7Var2;
        byte b = this.Ub;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!C2()) {
            if (!z4() && ((!this.I6 || ((this.s3 != null && !this.z1) || (!this.R.p && ((xa7Var2 = this.W5) == null || (!xa7Var2.X2() && !this.W5.t4()))))) && ((xa7Var = this.W5) == null || xa7Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    @Override
    public final boolean a() {
        ra7 ra7Var = this.N;
        if ((ra7Var == null || !ra7Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final float a2(int i) {
        md2 md2Var;
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                int i2 = ((md2) arrayList.get(i)).b;
                int i3 = this.tb;
                float f = i2 + i3;
                vd2 vd2Var = this.Hb;
                if (vd2Var.w2) {
                    float f2 = vd2Var.N1;
                    f += ((1.0f - f2) * vd2Var.x2) + (i3 * f2);
                    if (this.W5.C5()) {
                        f -= this.tb;
                    }
                }
                if (vd2Var.x0) {
                    f += vd2Var.k0;
                }
                return f + md2Var.c + nm.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void a4(int i, boolean z, boolean z2) {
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
    public final void b(boolean z, boolean z2) {
        this.Xa = z;
        if (z) {
            this.Ya = z2;
        } else {
            this.Ya = false;
        }
    }

    public final boolean b0(MotionEvent motionEvent) {
        hd2 hd2Var;
        if (!this.g9) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 1 && action != 3) {
            if (action == 2 && (hd2Var = this.rb) != null) {
                hd2Var.j1(this, motionEvent.getX(), T1(motionEvent));
                return true;
            }
        } else {
            this.g9 = false;
            hd2 hd2Var2 = this.rb;
            if (hd2Var2 != null) {
                motionEvent.getX();
                T1(motionEvent);
                hd2Var2.e1(this);
            }
        }
        return true;
    }

    public final void b1(Canvas canvas, id2 id2Var, float f, float f2, int i) {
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
        nd2 nd2Var;
        boolean z2;
        StaticLayout staticLayout4;
        float f7 = f2;
        int M2 = nm.M(16.0f);
        boolean z3 = id2Var.a;
        ImageReceiver imageReceiver = id2Var.b;
        RectF rectF2 = id2Var.d;
        if (!z3 && !this.Uc && n2() && E2() && this.p9 != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f7 -= nm.M(1.0f);
            f4 = 4.0f;
            f3 = 1.0f;
            float f8 = M2;
            rectF2.set(f - nm.M(4.0f), f7, (((f - nm.M(4.0f)) + id2Var.q) - f8) - nm.M(6.0f), f8 + f7);
        } else {
            f3 = 1.0f;
            f4 = 4.0f;
            rectF2.set(f, f7, id2Var.q + f, M2 + f7);
        }
        if (id2Var.i != null && (staticLayout4 = id2Var.h) != null) {
            rectF2.bottom += staticLayout4.getLineBaseline(1) - staticLayout4.getLineBaseline(0);
        }
        canvas.save();
        float a = id2Var.e.a(0.02f);
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        if (!z3) {
            i2 = i;
        } else {
            i2 = id2Var.p;
            if (i2 == 0) {
                i2 = aje.u0(aje.h8, this.pc);
            }
        }
        if (this.Q6 != null) {
            q1 = aje.q1(0.15f, i);
        } else if (z3) {
            if (J2()) {
                f5 = 0.16f;
            } else {
                f5 = 0.11f;
            }
            q1 = aje.q1(f5, i2);
        } else {
            q1 = aje.q1(0.83f, aje.u0(aje.sd, this.pc));
        }
        wu9 wu9Var = id2Var.s;
        if (wu9Var == null) {
            id2Var.t = q1;
            wu9 W = aje.W(q1, 12, 12);
            id2Var.s = W;
            W.setCallback(this);
        } else if (id2Var.t != q1) {
            id2Var.t = q1;
            aje.G1(wu9Var, q1, true);
        }
        id2Var.s.setBounds((int) (rectF2.left - nm.M(8.0f)), (int) (rectF2.top - nm.M(f4)), (int) (rectF2.right + nm.M(8.0f)), (int) (rectF2.bottom + nm.M(f4)));
        if (z3 || n3(2)) {
            id2Var.s.draw(canvas);
        }
        if (!z3 && n3(2)) {
            hd2 hd2Var = this.rb;
            if (hd2Var != null && hd2Var.p1(this, 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1(canvas, id2Var, i, z2);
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
        if (!z3 && (nd2Var = this.Q6) != null) {
            nd2Var.a.set(rectF2);
            nd2 nd2Var2 = this.Q6;
            rectF = rectF2;
            RectF rectF3 = nd2Var2.a;
            Matrix matrix = nd2Var2.j;
            canvas.getMatrix(matrix);
            matrix.mapRect(rectF3);
            if (!z4) {
                this.Q6.d.set(i4, i5, i6, intrinsicHeight2);
                nd2 nd2Var3 = this.Q6;
                RectF rectF4 = nd2Var3.d;
                Matrix matrix2 = nd2Var3.j;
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
            if (n3(16) && !z4) {
                this.Xc.draw(canvas);
            }
        } else {
            Drawable drawable2 = this.Ic;
            if (drawable2 == null) {
                drawable2 = getContext().getResources().getDrawable(2131231118).mutate();
                this.Ic = drawable2;
            }
            drawable2.setColorFilter(new PorterDuffColorFilter(i2, mode));
            int M3 = nm.M(15.0f);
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
            this.Jc.setStrokeWidth(nm.M(2.0f));
            boolean J2 = J2();
            Paint paint2 = this.Jc;
            int u0 = aje.u0(aje.z6, this.pc);
            if (J2) {
                f6 = 0.45f;
            } else {
                f6 = 0.35f;
            }
            paint2.setColor(aje.q1(f6, u0));
            this.Lc = true;
            this.Mc = f - nm.M(f4);
            this.Nc = f13;
        }
        if (z4) {
            M = f;
        } else {
            M = f + f9 + nm.M(1.0f);
        }
        StaticLayout staticLayout5 = id2Var.f;
        if (staticLayout5 != null) {
            staticLayout5.getPaint().setColor(i2);
            a1(canvas, id2Var.f, M, f7);
            M += nm.M(f4) + R1(id2Var.f);
        }
        if (id2Var.o) {
            imageReceiver.g0(M, f7, f9, f9);
            imageReceiver.setAlpha(1.0f);
            if (z3 || n3(4)) {
                imageReceiver.g(canvas);
            }
            M += nm.M(f4) + M2;
        }
        if (id2Var.g != null) {
            centerX = (R1(staticLayout) / 2.0f) + M;
        } else {
            centerX = rectF.centerX();
        }
        id2Var.r = centerX;
        StaticLayout staticLayout6 = id2Var.g;
        if (staticLayout6 != null) {
            if (z3) {
                staticLayout6.getPaint().setColor(i2);
            } else if (id2Var.p != 0) {
                staticLayout6.getPaint().setColor(id2Var.p);
            }
            if (!z3 && this.Q6 != null) {
                float height = ((M2 - id2Var.g.getHeight()) / 2.0f) + f7;
                this.Q6.b.set(M, height, id2Var.g.getLineWidth(0) + M, id2Var.g.getHeight() + height);
                nd2 nd2Var4 = this.Q6;
                RectF rectF5 = nd2Var4.b;
                Matrix matrix3 = nd2Var4.j;
                canvas.getMatrix(matrix3);
                matrix3.mapRect(rectF5);
                this.Q6.h = id2Var.g;
            }
            if (z3 || n3(4)) {
                a1(canvas, id2Var.g, M, f7);
            }
            if (z3 || id2Var.p != 0) {
                id2Var.g.getPaint().setColor(i);
            }
            M += nm.M(f4) + R1(id2Var.g);
        }
        if (id2Var.h != null) {
            if (!z3 && this.Q6 != null) {
                float height2 = ((M2 - staticLayout2.getHeight()) / 2.0f) + f7;
                this.Q6.c.set(M, height2, id2Var.h.getLineWidth(0) + M, id2Var.h.getHeight() + height2);
                nd2 nd2Var5 = this.Q6;
                RectF rectF6 = nd2Var5.c;
                Matrix matrix4 = nd2Var5.j;
                canvas.getMatrix(matrix4);
                matrix4.mapRect(rectF6);
            }
            canvas.save();
            if (id2Var.j) {
                lineLeft = id2Var.l;
            } else {
                lineLeft = id2Var.h.getLineLeft(0);
            }
            canvas.translate(M - lineLeft, (((((M2 - fontMetricsInt.descent) + i3) / 2.0f) - id2Var.h.getPaint().getFontMetricsInt().ascent) - staticLayout3.getLineBaseline(0)) + f7);
            if (z3) {
                int color = id2Var.h.getPaint().getColor();
                id2Var.h.getPaint().setColor(i2);
                id2Var.h.draw(canvas);
                id2Var.h.getPaint().setColor(color);
            } else if (n3(8)) {
                id2Var.h.getPaint().setColor(i);
                boolean z5 = id2Var.j;
                AtomicReference atomicReference = this.Yc;
                ArrayList arrayList = this.sc;
                if (z5 && id2Var.h != null && id2Var.m != null && !arrayList.isEmpty() && ((layout = (Layout) atomicReference.get()) == null || !layout.getText().toString().equals(id2Var.h.getText().toString()) || layout.getWidth() != id2Var.h.getWidth() || layout.getHeight() != id2Var.h.getHeight())) {
                    CharSequence text = id2Var.h.getText();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        int i9 = 0;
                        the[] theVarArr = (the[]) spanned.getSpans(0, spanned.length(), the.class);
                        int length = theVarArr.length;
                        int i10 = 0;
                        while (i10 < length) {
                            the theVar = theVarArr[i10];
                            if (theVar.b()) {
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i9), spanned.getSpanStart(theVar), spanned.getSpanEnd(theVar), spanned.getSpanFlags(theVar));
                                spannableStringBuilder.removeSpan(theVar);
                            }
                            i10++;
                            i9 = 0;
                        }
                    }
                    atomicReference.set(w(spannableStringBuilder, id2Var.h.getPaint(), id2Var.h.getWidth(), id2Var.m, id2Var.n));
                }
                pxa.g(this, this.q0, i, -nm.M(2.0f), atomicReference, 0, id2Var.h, arrayList, canvas, false);
                nn.drawAnimatedEmojis(canvas, id2Var.h, this.ab, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, P1(2, i));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final float b2(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                int i2 = ((md2) arrayList.get(i)).b;
                int i3 = this.tb;
                float f = i2 + i3;
                vd2 vd2Var = this.Hb;
                if (vd2Var.w2) {
                    float f2 = vd2Var.N1;
                    f += ((1.0f - f2) * vd2Var.x2) + (i3 * f2);
                    if (this.W5.C5()) {
                        f -= this.tb;
                    }
                }
                if (vd2Var.x0) {
                    f += vd2Var.k0;
                }
                return f - nm.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final boolean b3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.b3():boolean");
    }

    public final void b4() {
        cd2 cd2Var = this.X0;
        c4((cd2Var.Q0 / 2.0f) + cd2Var.O0, (cd2Var.R0 / 2.0f) + cd2Var.P0);
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        hd2 hd2Var = this.rb;
        if (hd2Var != null) {
            hd2Var.d1(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0(MotionEvent motionEvent) {
        id2 id2Var;
        id2 id2Var2;
        id2 id2Var3;
        id2 id2Var4;
        hd2 hd2Var;
        int i;
        od2 od2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.Rc && !this.Sc) {
            if (this.Y7 != null && (hd2Var = this.rb) != null && hd2Var.b0()) {
                float x = motionEvent.getX();
                float T1 = T1(motionEvent);
                boolean e6 = this.W5.e6();
                int i2 = this.c8;
                if (e6) {
                    i = Math.max(this.f8, this.h8) + i2;
                } else {
                    i = this.W6 + i2;
                }
                if (motionEvent.getAction() == 0) {
                    if (x >= this.c8 && x <= i) {
                        float f = this.d8;
                        if (T1 >= f && T1 <= f + this.e8) {
                            this.m8 = true;
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.q8 = x;
                            this.r8 = getY() + T1;
                            wu9 wu9Var = this.jb;
                            if (wu9Var != null) {
                                wu9Var.setHotspot(x, T1);
                                this.n8 = false;
                                this.o8 = true;
                                postDelayed(new wc2(this, (byte) 4), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            l61 l61Var = this.eb;
                            if (l61Var != null) {
                                l61Var.c(true);
                                this.hb = x;
                                this.ib = T1;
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
                            wu9 wu9Var2 = this.jb;
                            if (wu9Var2 != null) {
                                if (!this.n8) {
                                    wu9Var2.setState(new int[]{16842919, 16842910});
                                    post(new wc2(this, (byte) 5));
                                } else {
                                    wu9Var2.setState(new int[0]);
                                }
                                this.n8 = false;
                                this.o8 = false;
                                invalidate();
                            }
                            l61 l61Var2 = this.eb;
                            if (l61Var2 != null) {
                                l61Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.Wa;
                            hd2 hd2Var2 = this.rb;
                            if (z) {
                                if (hd2Var2 != null) {
                                    tub tubVar = this.Ta;
                                    if (tubVar != null) {
                                        hd2Var2.c0(this, tubVar, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                                        od2Var = this;
                                    } else {
                                        od2Var = this;
                                        qzc qzcVar = od2Var.Ra;
                                        if (qzcVar != null) {
                                            hd2Var2.W1(od2Var, qzcVar, od2Var.k1, od2Var.l1);
                                        } else if (od2Var.Ua != null) {
                                            hd2Var2.Y0(od2Var);
                                        }
                                    }
                                }
                            } else {
                                od2Var = this;
                                if (hd2Var2 != null && (od2Var.W5.M2() || od2Var.W5.r4() || od2Var.U7 || ((message = od2Var.W5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    od2Var.rb.H(od2Var, od2Var.W5.S1(), x, T1, false);
                                }
                            }
                        }
                    } else {
                        od2Var = this;
                        if (motionEvent.getAction() == 3) {
                            od2Var.m8 = false;
                            od2Var.n8 = false;
                            wu9 wu9Var3 = od2Var.jb;
                            if (wu9Var3 != null) {
                                wu9Var3.setState(new int[0]);
                            }
                            od2Var.invalidate();
                            l61 l61Var3 = od2Var.eb;
                            if (l61Var3 != null) {
                                l61Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= od2Var.c8 && x <= i) {
                                float f2 = od2Var.d8;
                                if (T1 >= f2 && T1 <= f2 + od2Var.e8) {
                                    if (od2Var.jb != null && od2Var.o8) {
                                        if (Math.sqrt(Math.pow((od2Var.getY() + T1) - od2Var.r8, 2.0d) + Math.pow(x - od2Var.q8, 2.0d)) > 0.75d) {
                                            od2Var.o8 = false;
                                        }
                                    }
                                }
                            }
                            od2Var.m8 = false;
                            od2Var.n8 = false;
                            od2Var.o8 = false;
                            wu9 wu9Var4 = od2Var.jb;
                            if (wu9Var4 != null) {
                                wu9Var4.setState(new int[0]);
                            }
                            od2Var.invalidate();
                            l61 l61Var4 = od2Var.eb;
                            if (l61Var4 != null) {
                                l61Var4.c(false);
                            }
                        }
                    }
                    return od2Var.m8;
                }
                od2Var = this;
                return od2Var.m8;
            }
        } else {
            float x2 = motionEvent.getX();
            float T12 = T1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.rb != null) {
                    if (this.Rc && (id2Var4 = this.Oc) != null && P2(id2Var4, x2, T12)) {
                        id2Var2 = this.Oc;
                    } else if (this.Sc && (id2Var3 = this.Pc) != null && P2(id2Var3, x2, T12)) {
                        id2Var2 = this.Pc;
                    } else {
                        id2Var2 = null;
                    }
                    if (id2Var2 != null && (id2Var2.a || this.rb.b0())) {
                        this.Wc = id2Var2;
                        id2Var2.e.c(true);
                        wu9 wu9Var5 = id2Var2.s;
                        if (wu9Var5 != null) {
                            wu9Var5.setHotspot(x2, T12);
                            id2Var2.s.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        t();
                        return true;
                    }
                }
            } else if (action == 1) {
                id2 id2Var5 = this.Wc;
                if (id2Var5 != null) {
                    m();
                    t3();
                    playSoundEffect(0);
                    if (id2Var5.a) {
                        tub tubVar2 = this.Ta;
                        if (tubVar2 != null) {
                            this.rb.c0(this, tubVar2, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                            return true;
                        }
                        qzc qzcVar2 = this.Ra;
                        hd2 hd2Var3 = this.rb;
                        if (qzcVar2 != null) {
                            hd2Var3.W1(this, qzcVar2, this.k1, this.l1);
                            return true;
                        }
                        hd2Var3.Y0(this);
                        return true;
                    }
                    this.rb.H(this, this.W5.S1(), x2, T12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    t3();
                } else if (action == 2 && (id2Var = this.Wc) != null && !P2(id2Var, x2, T12)) {
                    m();
                    t3();
                }
                if (this.Wc != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c1(Canvas canvas, id2 id2Var, int i, boolean z) {
        qh6 qh6Var;
        qh6 qh6Var2;
        qh6 qh6Var3;
        if (!z) {
            if (id2Var.v && (qh6Var3 = id2Var.u) != null) {
                qh6Var3.a();
            }
        } else if (!id2Var.v && (qh6Var = id2Var.u) != null) {
            qh6Var.c = -1L;
            qh6Var.b = -1L;
        }
        id2Var.v = z;
        float[] fArr = id2Var.w;
        RectF rectF = id2Var.d;
        if (!z && ((qh6Var2 = id2Var.u) == null || !qh6Var2.d())) {
            qh6 qh6Var4 = id2Var.u;
            if (qh6Var4 != null) {
                qh6Var4.b = -1L;
                return;
            }
            return;
        }
        qh6 qh6Var5 = id2Var.u;
        if (qh6Var5 == null) {
            qh6Var5 = new qh6();
            id2Var.u = qh6Var5;
            qh6Var5.D = true;
            qh6Var5.t = 3.5f;
            qh6Var5.u = 0.5f;
        }
        qh6Var5.h(aje.q1(0.1f, i), aje.q1(0.3f, i), aje.q1(0.3f, i), aje.q1(1.25f, i));
        Arrays.fill(fArr, nm.M(12.0f));
        RectF rectF2 = nm.P;
        rectF2.set(rectF.left - nm.M(6.0f), rectF.top - nm.M(4.0f), rectF.right + nm.M(6.0f), rectF.bottom + nm.M(4.0f));
        id2Var.u.f(rectF2);
        id2Var.u.j(fArr);
        id2Var.u.x.setStrokeWidth(nm.M(1.0f));
        id2Var.u.draw(canvas);
        invalidate();
    }

    public final int c2(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((md2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public final boolean c3() {
        xa7 xa7Var = this.W5;
        ft9 ft9Var = xa7Var.z2;
        if (xa7Var.D == 36 && ft9Var != null) {
            ArrayList arrayList = ft9Var.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof ku9)) {
                return true;
            }
        }
        return false;
    }

    public final void c4(float f, float f2) {
        od2 od2Var;
        cd2 cd2Var = this.X0;
        this.oa = (float) Math.sqrt(Math.pow(cd2Var.R0, 2.0d) + Math.pow(cd2Var.Q0, 2.0d));
        xa7 xa7Var = this.W5;
        if (!xa7Var.O0 && this.la == 0.0f) {
            if (xa7Var.D == 3) {
                xa7Var.M1 = true;
                xa7Var.Q0 = true;
                od2Var = this;
                od2Var.L3(xa7Var, this.N, this.I, this.H, this.J, this.K);
                xa7 xa7Var2 = od2Var.W5;
                xa7Var2.Q0 = false;
                xa7Var2.M1 = false;
                if (od2Var.N != null) {
                    od2Var.T0.n(false, 0.0f);
                }
            } else {
                od2Var = this;
            }
            od2Var.ma = f;
            od2Var.na = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(trh.a(od2Var.oa * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(h63.j);
            duration.addUpdateListener(new ht1(od2Var, (byte) 10));
            duration.addListener(new ad2(od2Var, (byte) 0));
            duration.start();
        }
    }

    @Override
    public final void computeScroll() {
        super.computeScroll();
        bl1 bl1Var = this.s;
        if (bl1Var != null) {
            bl1Var.b();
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
        xa7 xa7Var = this.W5;
        if (xa7Var == null || xa7Var.z2 == null || xa7Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.l0 + this.x0;
        motionEvent.offsetLocation(-this.r0, -topicSeparatorTopPadding);
        ft9 ft9Var = this.W5.z2;
        hd2 hd2Var = this.rb;
        ft9Var.E = this;
        ft9Var.F = hd2Var;
        boolean L = ft9Var.L(motionEvent);
        motionEvent.offsetLocation(this.r0, topicSeparatorTopPadding);
        return L;
    }

    public final void d1(Canvas canvas, float f) {
        float f2;
        Paint paint;
        if (C2()) {
            f2 = Math.max(0.0f, f);
        } else {
            f2 = 0.0f;
        }
        this.Be = f2;
        if (C2() && this.W5 != null && f > 0.0f) {
            if (this.re == null) {
                this.re = new Paint(1);
            }
            RectF rectF = nm.P;
            rectF.set(0.0f, getPaddingTop() - getCompactMessageSpacing(), getMeasuredWidth(), getMeasuredHeight());
            this.re.setColor(ro2.l(aje.q1(0.83f, aje.u0(aje.sd, this.pc)), aje.u0(aje.oa, this.pc)));
            this.re.setAlpha((int) (paint.getAlpha() * f));
            canvas.drawRect(rectF, this.re);
        }
    }

    public final boolean d3() {
        ku9 y4 = y4();
        if (y4 != null) {
            long j = this.yc;
            long j2 = 0;
            if (j != 0) {
                qyf qyfVar = y4.j0;
                if (qyfVar != null) {
                    j2 = qyfVar.t;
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

    public final boolean d4() {
        hd2 hd2Var;
        if (getCurrentMessagesGroup() == null && (hd2Var = this.rb) != null && hd2Var.k2() != null && this.rb.k2().y(this.W5)) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xa7 xa7Var;
        if (i == yv7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == yv7.n1) {
            setSpoilersSuppressed(true);
        } else if (i == yv7.G0) {
            qzc qzcVar = this.Ia;
            if (qzcVar != null && qzcVar.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.W5);
            }
        } else if (i == yv7.r4) {
            invalidate();
        } else if (i == yv7.Z2 && (xa7Var = this.W5) != null) {
            TLRPC.MessageMedia messageMedia = xa7Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                M3(xa7Var, this.N, this.I, this.H, this.J);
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
        this.oe.addRoundRect(this.ne, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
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

    public final boolean e0(int i, MotionEvent motionEvent) {
        int i2;
        pxa pxaVar;
        int i3;
        int i4;
        ua7 ua7Var;
        ua7 ua7Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        ra7 ra7Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.W5.K2() && (ra7Var = this.N) != null && !ra7Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof od2) {
                        od2 od2Var = (od2) childAt;
                        ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
                        oa7 currentPosition = od2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.N.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && od2Var != this) {
                                motionEvent.offsetLocation(getLeft() - od2Var.getLeft(), getTop() - od2Var.getTop());
                                boolean e0 = od2Var.e0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - od2Var.getLeft()), -(getTop() - od2Var.getTop()));
                                return e0;
                            }
                        }
                    }
                }
            }
            if (!this.V5) {
                int x = (int) motionEvent.getX();
                int T1 = (int) T1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                vd2 vd2Var = this.Hb;
                if (actionMasked == 0) {
                    int i11 = this.r0;
                    if (x >= i11 && T1 >= (i7 = this.x0)) {
                        xa7 xa7Var = this.W5;
                        if (x <= i11 + xa7Var.w2 && T1 <= xa7Var.l6(vd2Var) + i7) {
                            ArrayList arrayList = this.W5.C2;
                            for (int i12 = 0; i12 < arrayList.size() && ((ta7) arrayList.get(i12)).r(this.W5.C2, vd2Var) <= T1; i12++) {
                                ta7 ta7Var = (ta7) arrayList.get(i12);
                                if (ta7Var.n()) {
                                    i8 = (int) this.W5.y2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = ta7Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    pxa pxaVar2 = (pxa) obj;
                                    boolean z2 = z;
                                    if (pxaVar2.getBounds().contains((x - this.r0) + i8, (int) ((T1 - this.x0) - ta7Var.r(this.W5.C2, vd2Var)))) {
                                        this.U5 = pxaVar2;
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
                            float f3 = T1;
                            float f4 = this.z3;
                            if (f3 >= f4 && f <= f2 + ua7Var.c && f3 <= f4 + ua7Var.c(vd2Var)) {
                                ArrayList arrayList3 = this.s3.f;
                                for (int i14 = 0; i14 < arrayList3.size() && ((ta7) arrayList3.get(i14)).r(this.s3.f, vd2Var) <= f3; i14++) {
                                    ta7 ta7Var2 = (ta7) arrayList3.get(i14);
                                    if (ta7Var2.n()) {
                                        i6 = (int) this.s3.e;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = ta7Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        pxa pxaVar3 = (pxa) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (pxaVar3.getBounds().contains((int) ((f - this.y3) + i6), (int) ((f3 - this.z3) - ta7Var2.r(this.s3.f, vd2Var)))) {
                                            this.U5 = pxaVar3;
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
                            float f8 = T1;
                            float f9 = this.B5;
                            if (f8 > f9 && f6 <= f7 + ua7Var2.c && f8 <= f9 + ua7Var2.c(vd2Var)) {
                                ArrayList arrayList6 = this.w3.f;
                                for (int i16 = 0; i16 < arrayList6.size() && ((ta7) arrayList6.get(i16)).r(this.w3.f, vd2Var) <= f8; i16++) {
                                    ta7 ta7Var3 = (ta7) arrayList6.get(i16);
                                    if (ta7Var3.n()) {
                                        i5 = (int) this.w3.e;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = ta7Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        pxa pxaVar4 = (pxa) obj3;
                                        if (pxaVar4.getBounds().contains((int) ((f6 - this.A5) + i5), (int) ((f8 - this.B5) - ta7Var3.r(this.w3.f, vd2Var)))) {
                                            this.U5 = pxaVar4;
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
                    ua7 ua7Var3 = this.w3;
                    if (ua7Var3 != null) {
                        ArrayList arrayList8 = ua7Var3.f;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            ta7 ta7Var4 = (ta7) obj4;
                            ArrayList arrayList9 = ta7Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((pxa) obj5).getBounds();
                                this.uc.addRect(bounds.left, ta7Var4.r(this.w3.f, vd2Var) + bounds.top, bounds.right, ta7Var4.r(this.w3.f, vd2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    ua7 ua7Var4 = this.s3;
                    if (ua7Var4 != null) {
                        ArrayList arrayList10 = ua7Var4.f;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            ta7 ta7Var5 = (ta7) obj6;
                            ArrayList arrayList11 = ta7Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((pxa) obj7).getBounds();
                                this.uc.addRect(bounds2.left, ta7Var5.r(this.s3.f, vd2Var) + bounds2.top, bounds2.right, ta7Var5.r(this.s3.f, vd2Var) + bounds2.bottom, Path.Direction.CW);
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
                                ta7 ta7Var6 = (ta7) obj8;
                                ArrayList arrayList13 = ta7Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((pxa) obj9).getBounds();
                                    this.uc.addRect(bounds3.left, ta7Var6.r(this.W5.C2, vd2Var) + bounds3.top, bounds3.right, ta7Var6.r(this.W5.C2, vd2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.uc;
                    RectF rectF = this.i4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.V5 = true;
                    this.U5.q = new wc2(this, (byte) 11);
                    ua7 ua7Var5 = this.w3;
                    if (ua7Var5 != null) {
                        ArrayList arrayList14 = ua7Var5.f;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            ta7 ta7Var7 = (ta7) obj10;
                            if (ta7Var7.n()) {
                                i4 = (int) this.w3.e;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = ta7Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((pxa) obj11).j((x - this.A5) + i4, (T1 - ta7Var7.r(this.w3.f, vd2Var)) - this.B5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    ua7 ua7Var6 = this.s3;
                    if (ua7Var6 != null) {
                        ArrayList arrayList16 = ua7Var6.f;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            ta7 ta7Var8 = (ta7) obj12;
                            if (ta7Var8.n()) {
                                i3 = (int) this.s3.e;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = ta7Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((pxa) obj13).j((x - this.y3) + i3, (T1 - ta7Var8.r(this.s3.f, vd2Var)) - this.z3, sqrt, false);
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
                                ta7 ta7Var9 = (ta7) obj14;
                                if (ta7Var9.n()) {
                                    i2 = (int) this.W5.y2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = ta7Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((pxa) obj15).j((x - this.r0) + i2, (T1 - ta7Var9.r(this.W5.C2, vd2Var)) - this.x0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof kf9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof od2) {
                                od2 od2Var2 = (od2) childAt2;
                                ArrayList arrayList20 = od2Var2.sc;
                                if (od2Var2.getMessageObject() != null && od2Var2.getMessageObject().S1() == getMessageObject().j1() && !arrayList20.isEmpty()) {
                                    ((pxa) arrayList20.get(0)).q = new zb2(this, od2Var2, (byte) 7);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((pxa) obj16).j(pxaVar.getBounds().centerX(), pxaVar.getBounds().centerY(), sqrt, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.e1(android.graphics.Canvas, boolean):void");
    }

    public Paint e2(float f, int i) {
        return this.Q.b(f, i);
    }

    public final void e3(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        yw9 yw9Var = this.ea;
        if (yw9Var == null) {
            return;
        }
        yw9Var.f(getRoundVideoTimeline(), Math.max(0, i));
        yw9 yw9Var2 = this.ea;
        cd2 cd2Var = this.X0;
        yw9Var2.a(canvas, bitmap, bitmapShader, cd2Var.O0, cd2Var.P0, cd2Var.Q0, f, i2, i3);
    }

    @Override
    public final boolean f() {
        ra7 ra7Var = this.N;
        if (ra7Var != null && ra7Var.i) {
            oa7 oa7Var = this.O;
            if (oa7Var != null && (oa7Var.l & 4) != 0) {
                return this.H;
            }
            return true;
        }
        return this.H;
    }

    public final boolean f0(MotionEvent motionEvent) {
        int[] spokenWords = getSpokenWords();
        if (spokenWords != null && this.s3 != null && !this.Vd && !this.q1 && !d4()) {
            float x = motionEvent.getX();
            float T1 = T1(motionEvent);
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        this.Ec = -1;
                        return false;
                    }
                    if (this.Ec >= 0) {
                        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                        if (Math.abs(x - this.Fc) > scaledTouchSlop || Math.abs(T1 - this.Gc) > scaledTouchSlop) {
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
                    if (M1(spokenWords, x, T1) == i) {
                        playSoundEffect(0);
                        xa7 xa7Var = this.W5;
                        if (xa7Var != null) {
                            long j = spokenWords[i + 2];
                            MediaController x2 = MediaController.x();
                            if (x2.H(xa7Var)) {
                                x2.g0(xa7Var, j);
                            } else if (this.U3 == 0) {
                                long j2 = xa7Var.f0;
                                if (j2 <= 0) {
                                    j2 = (long) (xa7Var.P0() * 1000.0d);
                                }
                                if (j2 > 0) {
                                    xa7Var.c0 = Utilities.l(((float) j) / ((float) j2));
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
            int M1 = M1(spokenWords, x, T1);
            this.Ec = M1;
            this.Fc = x;
            this.Gc = T1;
            if (M1 < 0) {
                return false;
            }
            return true;
        }
        this.Ec = -1;
        return false;
    }

    public final void f1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.f1(android.graphics.Canvas):void");
    }

    public final int f2(int i) {
        return aje.u0(i, this.pc);
    }

    public final void f3(int i, int i2) {
        oa7 oa7Var = this.O;
        float f = oa7Var.p;
        float f2 = oa7Var.r;
        this.xe = f - f2;
        this.ye = f2;
        this.ze = (int) oa7Var.q;
        this.Ae = (int) ((i * oa7Var.s) / (i2 / 1000.0f));
    }

    @Override
    public final void g(float f) {
        xa7 xa7Var = this.W5;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
        MediaController.x().f0(this.W5, f);
        o4();
    }

    public final void g0() {
        byte b;
        xa7 xa7Var = this.W5;
        if (xa7Var != null) {
            TLRPC.MessageMedia s1 = xa7.s1(xa7Var.k);
            if ((s1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) s1).game_outcome != null && !this.U) {
                Drawable s = this.X0.s();
                if (s instanceof oa9) {
                    oa9 oa9Var = (oa9) s;
                    if ((oa9Var.o0 != null || oa9Var.a1) && !this.U && (b = oa9Var.N) != 1 && b == 2) {
                        if (!oa9Var.Z0) {
                            float p = oa9Var.p();
                            if (oa9Var.W0 != null) {
                                p = oa9Var.e0 / oa9Var.c1;
                            }
                            if (p <= 0.95f) {
                                return;
                            }
                        }
                        this.U = true;
                        hd2 hd2Var = this.rb;
                        if (hd2Var != null) {
                            hd2Var.s1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void g1(Canvas canvas, float f) {
        if (!this.W5.D4() && !this.W5.T4() && !this.U1 && !this.W1 && !this.X1) {
            return;
        }
        J1().a(canvas, f);
    }

    public final Drawable g2(String str) {
        Drawable drawable;
        wie wieVar = this.pc;
        if (wieVar != null) {
            drawable = wieVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return aje.R0(str);
    }

    public final int g3(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.g3(int):int");
    }

    public final void g4(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                md2 md2Var = (md2) arrayList.get(i);
                if (this.rb.m1(this, md2Var.t, !md2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long E0 = xa7.E0(this.W5.k);
                    int i2 = this.g6;
                    long M = pe2.M(gj7.w1(i2).O0(Long.valueOf(E0)), gj7.w1(i2).P0(E0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) xa7.r1(this.W5);
                    int i3 = this.g6;
                    xa7.o6(i3, M, tL_messageMediaToDo, md2Var.t.id, !md2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!md2Var.i) {
                        TLObject f2 = gj7.w1(i2).f2(M);
                        md2Var.y.n(f2);
                        md2Var.z.S(f2, md2Var.y, null);
                        md2Var.q = new qfe(fj3.l(f2), 12.0f, null);
                    }
                    this.n7[i].f(-1, !md2Var.i, true);
                    if (this.E3 != null) {
                        if (!this.W5.b4() && xa7.E0(this.W5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.E3.t(ki6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(xa7.C0(tL_messageMediaToDo)), fj3.k(b6f.w0, this.W5.d1())), true, true);
                        } else {
                            this.E3.t(ki6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(xa7.C0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    md2Var.i = !md2Var.i;
                    invalidate();
                    return;
                }
                this.f5 = false;
            }
        }
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return new tc2(this);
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
        if (this.Fb) {
            return this.Gb;
        }
        return super.getAlpha();
    }

    public defpackage.nn[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.getAnimatedEmojiSpans():nn[]");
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

    public q97 getBackgroundDrawable() {
        return this.sb;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        oa7 oa7Var = this.O;
        int i2 = 0;
        if (oa7Var != null) {
            int i3 = 4;
            if ((oa7Var.l & 4) == 0) {
                i = nm.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.O.l & 8) == 0) {
                xa7 xa7Var = this.W5;
                if (xa7Var != null && xa7Var.b4()) {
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
        xa7 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.b4()) {
            boolean z = this.Xb;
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
        if (this.Xb) {
            if (!Z2()) {
                if ((this.l6 || ((messageObject != null && (messageObject.k2 || messageObject.m2 || messageObject.k.guestchat_via_from != null)) || xa7.E0(messageObject.k) == 489000)) && this.M6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = nm.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * nm.M(6.0f)));
        } else {
            if (!Z2()) {
                if ((this.l6 || ((messageObject != null && (messageObject.k2 || messageObject.m2 || messageObject.k.guestchat_via_from != null)) || xa7.E0(messageObject.k) == 489000)) && this.M6) {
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
        ra7 ra7Var = this.N;
        if (ra7Var != null && !ra7Var.i && (i = this.O.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.Xb) {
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
        xa7 xa7Var;
        xa7 xa7Var2;
        int i2 = this.j7;
        if (this.Xb) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * nm.M(3.0f)));
            if (this.M && (xa7Var2 = this.W5) != null && xa7Var2.b4()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * nm.M(6.0f)));
            }
            if (this.M && ((xa7Var = this.W5) == null || !xa7Var.b4())) {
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
        oa7 oa7Var = this.O;
        int i2 = 0;
        if (oa7Var != null && (oa7Var.l & 4) == 0) {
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
        return this.Bb;
    }

    public ImageReceiver getBlurredPhotoImage() {
        return this.Y0;
    }

    public int getBottomActionPadding() {
        vd2 vd2Var = this.Hb;
        if (vd2Var.E1) {
            return nm.Y1(vd2Var.N1, vd2Var.D1, this.h0);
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
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.b4()) {
            z = true;
        } else {
            z = false;
        }
        if (o3()) {
            if (this.O != null) {
                f2 = 73.0f;
            } else {
                xa7 xa7Var2 = this.W5;
                if (xa7Var2 != null && xa7Var2.k2) {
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
            xa7 xa7Var3 = this.W5;
            if (xa7Var3 != null && xa7Var3.b4()) {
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
        xa7 xa7Var = this.W5;
        if (xa7Var != null && !xa7Var.b4() && (U(this.W5) || this.O4)) {
            i = nm.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.O5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            xa7 xa7Var2 = this.W5;
            if (xa7Var2 != null && xa7Var2.b4()) {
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

    public ua7 getCaptionLayout() {
        return this.s3;
    }

    public float getCaptionX() {
        vd2 vd2Var = this.Hb;
        if (vd2Var.x0) {
            if (vd2Var.D0) {
                this.y3 += vd2Var.h0;
            } else if (vd2Var.t0) {
                float f = this.y3;
                float f2 = vd2Var.N1;
                this.y3 = rh4.z(1.0f, f2, vd2Var.r0, f * f2);
            } else if (!xa7.e5(this.W5.k) || !TextUtils.isEmpty(this.W5.z)) {
                this.y3 += vd2Var.h0;
            }
        }
        return this.y3;
    }

    public float getCaptionY() {
        float f = this.z3;
        vd2 vd2Var = this.Hb;
        if (vd2Var.x0) {
            if (vd2Var.D0) {
                return f - getTranslationY();
            }
            if (vd2Var.t0) {
                float f2 = vd2Var.N1;
                return rh4.z(1.0f, f2, vd2Var.s0, f * f2);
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
        if (fna.U0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - nm.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean e6 = this.W5.e6();
        float f = this.T9;
        if (e6) {
            intrinsicHeight = g2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = aje.z3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactAvatarColumnDp() {
        if (n2()) {
            return 52;
        }
        return 0;
    }

    public int getCompactAvatarColumnWidth() {
        if (n2()) {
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
        id2 id2Var;
        if (this.Rc && (id2Var = this.Oc) != null) {
            f = id2Var.d.top;
        } else if (this.we && n2() && E2() && this.p9 != null) {
            f = this.ve.top;
        } else {
            return Float.NaN;
        }
        return f + this.c0 + this.j0 + this.l0;
    }

    public int getCompactLeft() {
        return getCompactAvatarColumnWidth() + nm.M(12.0f) + getCompactWideInset();
    }

    public int getCompactMessageSpacing() {
        oa7 oa7Var;
        int i;
        int i2;
        int i3;
        int i4 = 0;
        if (this.W5 == null || !D2() || ((oa7Var = this.O) != null && (oa7Var.l & 4) == 0)) {
            return 0;
        }
        if (!this.W5.b4() && !this.se) {
            i = nm.M(-1.0f);
        } else {
            i = 0;
        }
        if (C2() && this.W5.b3() && !this.te) {
            i2 = nm.M(8.0f);
        } else {
            i2 = 0;
        }
        if (C2() && !this.H && !this.se) {
            i3 = nm.M(5.33f);
        } else {
            i3 = 0;
        }
        int i5 = i + i3;
        if (this.ue) {
            i2 /= 2;
        }
        int i6 = i5 + i2;
        if (this.W5.a3()) {
            i4 = nm.M(4.0f);
        }
        return i6 + i4;
    }

    public int getCompactRight() {
        return ((getMeasuredWidth() - nm.M(12.0f)) - getCompactSideMenuWidth()) - getCompactWideInset();
    }

    public int getCurrentBackgroundLeft() {
        x97 x97Var = this.T6;
        if (x97Var == null) {
            return 0;
        }
        int i = x97Var.getBounds().left;
        if (!this.W5.b4() && this.Hb.A0 != 1.0f) {
            boolean z = this.Xb;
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
        x97 x97Var = this.T6;
        if (x97Var == null) {
            return getWidth();
        }
        int i = x97Var.getBounds().right;
        if (this.W5.b4() && this.Hb.A0 != 1.0f && (((z = this.Xb) || !this.I6) && !this.M)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * nm.M(6.0f)) + i);
            }
            return nm.M(6.0f) + i;
        }
        return i;
    }

    public tub getCurrentChat() {
        return this.Ja;
    }

    public ra7 getCurrentMessagesGroup() {
        return this.N;
    }

    public oa7 getCurrentPosition() {
        return this.O;
    }

    public qzc getCurrentUser() {
        return this.Ia;
    }

    public hd2 getDelegate() {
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
        vd2 vd2Var = this.Hb;
        if (z) {
            Typeface typeface = nm.a;
            M2 = this.s0 - nm.M(10.0f);
        } else {
            if (this.X1) {
                Typeface typeface2 = nm.a;
                i = this.s0;
                M3 = nm.M(1.0f);
            } else if (this.W5.D4()) {
                Typeface typeface3 = nm.a;
                i = this.s0;
                M3 = nm.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.W5.b4()) {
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
                M2 = (f + vd2Var.h0) - nm.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (vd2Var != null) {
            f2 = vd2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.W5.b4() && !this.I6 && !this.M) {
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
        vd2 vd2Var = this.Hb;
        if (!vd2Var.u2) {
            f = (-vd2Var.k0) + vd2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.s2;
    }

    public cqb getEffect() {
        xa7 xa7Var;
        oa7 oa7Var = this.O;
        if ((oa7Var == null || oa7Var.h) && (xa7Var = this.W5) != null) {
            return xa7Var.Q0();
        }
        return null;
    }

    public ua7 getExplanationLayout() {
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
        boolean p2 = p2();
        jd9 jd9Var = this.R;
        if (p2) {
            if (jd9Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += nm.M(i + 2) + this.v0.r;
        }
        if (this.F7) {
            i2 += getCommentButtonHeight();
        }
        if (!jd9Var.p) {
            this.W5.getClass();
            return i2 + jd9Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = fna.U0;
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
        if (!C2()) {
            if (!this.W5.b4() && ((!this.I6 || this.s3 != null) && (i = fna.U0) > 11)) {
                return nm.M((i - 11) / 1.5f);
            }
            if (!this.W5.b4() && this.Yb && this.M6 && this.W5.D == 5) {
                return (int) ((nm.g3(this.f7, D2()) - nm.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        qd2 qd2Var = this.v0;
        if (qd2Var != null) {
            return qd2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        xa7 xa7Var = this.W5;
        if (xa7Var != null) {
            int i = xa7Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.k4;
                if (photoSize != null) {
                    return og4.t(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.P1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return og4.t(null, this.Q1);
                }
                TLRPC.PhotoSize photoSize2 = this.k4;
                if (photoSize2 != null) {
                    return og4.t(null, photoSize2);
                }
            } else if (!xa7Var.E0) {
                if (xa7Var.y0 && !TextUtils.isEmpty(xa7Var.k.attachPath)) {
                    return this.W5.k.attachPath;
                }
                if (!this.W5.z4() || (b = this.P1) == 3 || b == 5) {
                    return this.W5.W0();
                }
            }
        }
        return null;
    }

    public int getForwardNameCenterX() {
        id2 id2Var;
        if (this.Rc && (id2Var = this.Oc) != null) {
            return (int) id2Var.r;
        }
        if (this.we && n2() && E2() && this.p9 != null) {
            return (int) this.ve.centerX();
        }
        qzc qzcVar = this.Ia;
        if (qzcVar != null && qzcVar.id == 0) {
            return (int) this.I7.q();
        }
        return (int) (this.O9 + this.M1);
    }

    public float getHighlightAlpha() {
        return V1(false);
    }

    public int getIconForCurrentState() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.getIconForCurrentState():int");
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
        xa7 xa7Var;
        xa7 xa7Var2;
        int i2;
        float f;
        int parentWidth;
        int compactAvatarColumnDp;
        oa7 oa7Var;
        if (C2() && this.N == null) {
            return getCompactContentWidth();
        }
        byte b = this.P1;
        if (b != 6 && b != 8 && (i2 = (xa7Var2 = this.W5).D) != 5) {
            ra7 ra7Var = this.N;
            int i3 = 0;
            if (ra7Var != null && !ra7Var.i) {
                if (nm.S1()) {
                    parentWidth = nm.S0();
                } else {
                    parentWidth = getParentWidth();
                }
                int i4 = 0;
                while (i3 < this.N.e.size()) {
                    if (((oa7) this.N.e.get(i3)).c != 0) {
                        break;
                    }
                    i4 = (int) (Math.ceil(((oa7Var.e + oa7Var.j) / 1000.0f) * parentWidth) + i4);
                    i3++;
                }
                if (this.f7) {
                    compactAvatarColumnDp = 71;
                } else if (o3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                return i4 - nm.M(compactAvatarColumnDp + 31);
            } else if (i2 == 19) {
                int i5 = xa7Var2.w2;
                int M3 = nm.q.x - nm.M(52.0f);
                if (this.M6) {
                    i3 = nm.M(48.0f);
                }
                return Math.max(i5, (int) ((M3 - i3) * 0.5f));
            } else {
                int i6 = this.j7;
                if (xa7Var2.o2 && xa7Var2.b4() && U(this.W5)) {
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
            } else if (!o3()) {
                f2 = getCompactAvatarColumnDp();
            }
            M = nm.M(f2);
        } else {
            min = Math.min(getParentWidth(), nm.q.y);
            if (this.f7) {
                f2 = 71.0f;
            } else if (!o3()) {
                f2 = getCompactAvatarColumnDp();
            }
            M = nm.M(f2);
        }
        int i7 = min - M;
        xa7 xa7Var3 = this.W5;
        if (xa7Var3 != null && xa7Var3.o2 && xa7Var3.b4() && U(this.W5)) {
            i7 -= nm.M(25.0f);
        }
        if (this.Yb && ((xa7Var = this.W5) == null || !xa7Var.g5())) {
            i = i7 - (this.j7 - (nm.g3(this.f7, D2()) - nm.u));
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
        vd2 vd2Var = this.Hb;
        if (vd2Var.c2) {
            return nm.Y1(vd2Var.N1, vd2Var.b2, this.a2);
        }
        return this.a2;
    }

    @Override
    public xa7 getMessageObject() {
        xa7 xa7Var = this.X5;
        if (xa7Var != null) {
            return xa7Var;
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
            i = i2 - nm.M(32.0f);
        } else {
            i = this.q9;
        }
        return (int) (f + i + nm.M(2.0f) + (nm.M(20.0f) / 2));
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
        xa7 xa7Var = this.W5;
        if (xa7Var == null) {
            xa7Var = this.X5;
        }
        if (xa7Var != null && xa7Var.t1 && (i = this.O0) > 0) {
            return i;
        }
        return nm.q.x;
    }

    public float getPhotoBottom() {
        if (z4()) {
            float f = this.Ac;
            if (f > 0.0f) {
                return f;
            }
            return this.m7 - nm.M(5.0f);
        }
        vj5 vj5Var = this.d6;
        if (vj5Var != null) {
            return vj5Var.e + vj5Var.h;
        }
        return this.X0.w();
    }

    public ImageReceiver getPhotoImage() {
        return this.X0;
    }

    public ArrayList<md2> getPollButtons() {
        return this.W4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().b4()) {
            return (nm.M(3.0f) + this.l7) - this.j7;
        }
        if (this.g7) {
            return nm.M(82.0f);
        }
        if (o3()) {
            return nm.M(59.0f);
        }
        return getCompactAvatarColumnWidth() + nm.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.j7) - nm.M(15.0f);
    }

    public xa7 getPrimaryMessageObject() {
        xa7 xa7Var;
        xa7 xa7Var2 = this.W5;
        if (xa7Var2 != null && this.N != null && xa7Var2.K2()) {
            xa7Var = this.N.c();
        } else {
            xa7Var = null;
        }
        if (xa7Var != null) {
            return xa7Var;
        }
        return this.W5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.T0;
    }

    public int getReactionHeight() {
        float f;
        if (C2()) {
            f = 30.0f;
        } else {
            f = 26.0f;
        }
        return nm.M(f);
    }

    public jd9 getReactionsLayout() {
        return this.R;
    }

    public int getRepliesCount() {
        ra7 ra7Var = this.N;
        if (ra7Var != null && !ra7Var.d.isEmpty()) {
            return ((xa7) this.N.d.get(0)).R1();
        }
        return this.W5.R1();
    }

    public wie getResourcesProvider() {
        return this.pc;
    }

    public RectF getScrimBlockBounds() {
        return this.ne;
    }

    public d7a getSeekBarWaveform() {
        return this.K4;
    }

    public dha getServiceFill() {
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
        ra7 ra7Var = this.N;
        if (ra7Var != null) {
            ArrayList arrayList = ra7Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xa7 xa7Var = (xa7) obj;
                if (xa7Var != null && (message2 = xa7Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        xa7 xa7Var2 = this.W5;
        if (xa7Var2 == null || (message = xa7Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        vd2 vd2Var = this.Hb;
        if (vd2Var.B1) {
            return nm.Y1(vd2Var.N1, vd2Var.A1, this.c0);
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
        vd2 vd2Var = this.Hb;
        if (vd2Var.k1) {
            i = nm.Y1(vd2Var.N1, vd2Var.j1, this.X9);
        } else {
            i = this.X9;
        }
        return i;
    }

    public float getTimeY() {
        int i;
        int i2 = 0;
        if (Z3()) {
            if (this.F7) {
                i2 = C2() ? getCommentButtonHeight() : nm.M(41.3f);
            }
        } else if (this.W5.D4()) {
            i = -nm.M(48.0f);
            if (this.k7) {
                i -= nm.M(4.0f);
            }
            return i2(i);
        } else if (this.F7) {
            i2 = C2() ? getCommentButtonHeight() : nm.M(43.0f);
        }
        i = -i2;
        return i2(i);
    }

    public int getTopMediaOffset() {
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.D == 14) {
            return this.a2 + this.tb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        vd2 vd2Var = this.Hb;
        if (vd2Var.x1) {
            return nm.Y1(vd2Var.N1, vd2Var.w1, this.j0);
        }
        return this.j0;
    }

    public vd2 getTransitionParams() {
        return this.Hb;
    }

    public float getVideoTranscriptionProgress() {
        xa7 xa7Var;
        vd2 vd2Var = this.Hb;
        if (vd2Var != null && (xa7Var = this.W5) != null && xa7Var.t4()) {
            boolean z = vd2Var.o1;
            boolean z2 = this.O6;
            if (z) {
                float f = vd2Var.N1;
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
        return this.R3 - nm.M(10.0f);
    }

    public int getWidthForButtons() {
        vd2 vd2Var = this.Hb;
        if (vd2Var.Q1) {
            return nm.Y1(vd2Var.N1, vd2Var.R1, this.Q5);
        }
        return this.Q5;
    }

    public final boolean h0(MotionEvent motionEvent) {
        if (!this.A8 || this.E8 == null || this.gb == null || this.rb == null) {
            return false;
        }
        float x = motionEvent.getX();
        float T1 = T1(motionEvent);
        int action = motionEvent.getAction();
        RectF rectF = this.mb;
        if (action == 0) {
            if (rectF.contains(x, T1)) {
                this.gb.c(true);
                wu9 wu9Var = this.D8;
                if (wu9Var != null) {
                    wu9Var.setHotspot(x, T1);
                    this.D8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.gb.i && !rectF.contains(x, T1)) {
                this.gb.c(false);
                wu9 wu9Var2 = this.D8;
                if (wu9Var2 != null) {
                    wu9Var2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.gb.i) {
                this.rb.F(this);
            }
            this.gb.c(false);
            wu9 wu9Var3 = this.D8;
            if (wu9Var3 != null) {
                wu9Var3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.gb.c(false);
            wu9 wu9Var4 = this.D8;
            if (wu9Var4 != null) {
                wu9Var4.setState(new int[0]);
            }
        }
        return this.gb.i;
    }

    public final void h1(float r45, float r46, android.graphics.Canvas r47, java.util.ArrayList r48, float r49, boolean r50, float r51, boolean r52, boolean r53, boolean r54, boolean r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.h1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final Paint h2(String str) {
        Paint paint;
        wie wieVar = this.pc;
        if (wieVar != null) {
            paint = wieVar.c(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return aje.W0(str);
    }

    public final void h3(boolean z) {
        int currentBackgroundLeft;
        float f;
        int M;
        int extraTextX;
        int i;
        float f2;
        int M2;
        int currentBackgroundLeft2;
        boolean b4 = this.W5.b4();
        int i2 = 0;
        vd2 vd2Var = this.Hb;
        if (b4) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.V6 + vd2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + nm.M(11.0f) + currentBackgroundLeft2;
            this.r0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.V6 + vd2Var.h0);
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
            int M3 = nm.M(14.0f) + this.tb;
            this.x0 = M3;
            StaticLayout staticLayout = this.j2;
            if (staticLayout != null) {
                this.x0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.X1) {
            int M4 = nm.M(14.0f) + this.tb;
            this.x0 = M4;
            StaticLayout staticLayout2 = this.j2;
            if (staticLayout2 != null) {
                this.x0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.W5.D == 19) {
            this.x0 = nm.M(6.0f) + this.tb;
            if (!this.W5.a4()) {
                this.r0 = getCurrentBackgroundLeft();
            } else {
                this.r0 -= nm.M(4.0f);
            }
        } else {
            int M5 = nm.M(8.0f) + this.tb;
            this.x0 = M5;
            xa7 xa7Var = this.W5;
            float f4 = 2.0f;
            if (xa7Var.D == 36) {
                if (this.z1 && this.s3 != null && c3()) {
                    this.x0 = g59.v(7.0f, this.s3.b(), this.x0);
                } else {
                    ft9 ft9Var = this.W5.z2;
                    if (ft9Var != null && ft9Var.X()) {
                        int i3 = this.x0;
                        if (this.tb <= 0) {
                            f4 = -3.0f;
                        }
                        this.x0 = nm.M(f4) + i3;
                    }
                }
            } else {
                if (xa7Var.F2 && (i = fna.U0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += nm.M(f4);
                    this.x0 = M5;
                }
                if (this.W5.F2 && this.tb > 0) {
                    this.x0 = nm.M(5.0f) + M5;
                }
            }
        }
        if (this.W5.D4()) {
            this.t0 = nm.M(14.0f) + this.x0;
        } else {
            boolean z2 = this.y1;
            int i4 = this.x0;
            if (z2) {
                this.t0 = nm.M(10.0f) + i4;
                this.x0 = g59.v(13.0f, this.Z1, this.x0);
                if (this.x2 && !this.X1 && !this.W5.I3()) {
                    this.x0 = nm.M(44.0f) + this.x0;
                }
            } else {
                this.t0 = nm.M(10.0f) + this.W5.l6(vd2Var) + i4;
            }
        }
        if (this.y1) {
            M2 = nm.M(10.0f) + this.W5.l6(vd2Var) + this.x0;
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
            xa7 xa7Var2 = this.W5;
            int i6 = M7 - xa7Var2.w2;
            if (!this.k7) {
                int i7 = this.V9;
                if (xa7Var2.b4()) {
                    i2 = 20;
                }
                i6 = vs8.C(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.r0 = (i6 - getExtraTimeX()) + this.r0;
            }
        }
    }

    public final void h4() {
        xa7 xa7Var;
        int i;
        boolean z;
        ft9 ft9Var;
        ArrayList arrayList;
        if (this.id && (xa7Var = this.W5) != null) {
            boolean z2 = false;
            if (xa7Var.Y1) {
                i = cn.f();
            } else {
                i = 0;
            }
            ua7 ua7Var = this.s3;
            if (ua7Var != null && (arrayList = ua7Var.f) != null) {
                this.Za = nn.update(i, (View) this, false, this.Za, (ArrayList<ta7>) arrayList);
            } else {
                hd2 hd2Var = this.rb;
                if (hd2Var != null && hd2Var.j()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Za = nn.update(i, this, z, this.Za, this.W5.C2);
            }
            xa7 xa7Var2 = this.W5;
            if (xa7Var2.D == 36 && (ft9Var = xa7Var2.z2) != null) {
                hd2 hd2Var2 = this.rb;
                if (hd2Var2 == null || !hd2Var2.j()) {
                    z2 = true;
                }
                ft9Var.v = z2;
                this.W5.z2.a0(i);
            }
        }
    }

    @Override
    public final void i(float f) {
        xa7 xa7Var = this.W5;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
        xa7Var.i0 = (int) (xa7Var.P0() * f);
        o4();
    }

    public final boolean i0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.i0(android.view.MotionEvent):boolean");
    }

    public final void i1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        xa7 xa7Var = this.W5;
        if (xa7Var != null && !xa7Var.D4()) {
            float f3 = this.x0;
            vd2 vd2Var = this.Hb;
            if (vd2Var.o2) {
                float f4 = vd2Var.q2;
                float f5 = vd2Var.N1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (vd2Var.N1 != 1.0f && vd2Var.H0) {
                canvas.save();
                x97 x97Var = this.T6;
                if (x97Var != null) {
                    Rect bounds = x97Var.getBounds();
                    if (this.W5.b4() && !this.I6 && !this.I) {
                        canvas.clipRect(nm.M(4.0f) + bounds.left, nm.M(4.0f) + bounds.top, bounds.right - nm.M(10.0f), bounds.bottom - nm.M(4.0f));
                    } else {
                        canvas.clipRect(nm.M(4.0f) + bounds.left, nm.M(4.0f) + bounds.top, bounds.right - nm.M(4.0f), bounds.bottom - nm.M(4.0f));
                    }
                }
                hp7 hp7Var = this.kd;
                if (hp7Var != null && hp7Var.h) {
                    xa7 xa7Var2 = this.W5;
                    h1(this.r0, f, canvas, xa7Var2.C2, xa7Var2.y2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    h1(this.r0, f, canvas, vd2Var.I0, vd2Var.O0, false, 1.0f - vd2Var.N1, true, false, false, false);
                    xa7 xa7Var3 = this.W5;
                    h1(this.r0, f, canvas, xa7Var3.C2, xa7Var3.y2, true, vd2Var.N1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = vd2Var.G1;
            if (z && this.T6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.y1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float z2 = rh4.z(1.0f, vd2Var.N1, this.W5.l6(vd2Var) * i2, f3);
                    float f6 = vd2Var.q2;
                    if (this.y1) {
                        i3 = 1;
                    }
                    f2 = z2;
                    f = f6 - ((this.W5.l6(vd2Var) * i3) * vd2Var.N1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = nm.P;
                rectF.set(this.T6.getBounds());
                if (this.W5.b4() && !this.I6 && !this.I) {
                    rectF.left += nm.M(4.0f);
                    M = rectF.right - nm.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += nm.M(4.0f);
                    M = rectF.right - nm.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = vd2Var.q2;
                canvas.clipRect(f7, f8, M, this.W5.l6(vd2Var) + f8 + nm.M(4.0f));
                xa7 xa7Var4 = this.W5;
                h1(this.r0, f, canvas, xa7Var4.C2, xa7Var4.y2, false, 1.0f - vd2Var.N1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.T6.getBounds());
                if (this.W5.b4() && !this.I6 && !this.I) {
                    rectF.left += nm.M(4.0f);
                    M2 = rectF.right - nm.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += nm.M(4.0f);
                    M2 = rectF.right - nm.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.x0, M2, nm.M(4.0f) + this.W5.l6(vd2Var) + i);
                xa7 xa7Var5 = this.W5;
                h1(this.r0, f2, canvas, xa7Var5.C2, xa7Var5.y2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            xa7 xa7Var6 = this.W5;
            h1(this.r0, f, canvas, xa7Var6.C2, xa7Var6.y2, true, 1.0f, true, false, false, false);
        }
    }

    public final float i2(float f) {
        float f2;
        float f3;
        if (H2() && this.U9 != null) {
            return getCompactNameTimeY();
        }
        if (G2() && this.U9 != null) {
            return getCompactAfterTextTimeY();
        }
        if (Z3() && this.P1 != 7) {
            return ((getPhotoBottom() + this.z0) - nm.M(7.3f)) - this.U9.getHeight();
        }
        int i = this.m7;
        if (!this.I && !this.H) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - nm.M(f2)) - this.U9.getHeight()) + f;
        boolean z = this.Xb;
        vd2 vd2Var = this.Hb;
        if (z && !C2()) {
            if (this.M) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.R.i(vd2Var.N1) + nm.M(f3));
        }
        ra7 ra7Var = this.N;
        if (ra7Var != null) {
            qa7 qa7Var = ra7Var.m;
            float f4 = M + qa7Var.h;
            if (qa7Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (vd2Var.j0 - vd2Var.k0) + M;
    }

    public final void i4(boolean r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.i4(boolean, boolean, boolean):void");
    }

    @Override
    public void invalidate() {
        xa7 xa7Var;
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
                    if (this.A4.a <= 0 && this.R.p && ((xa7Var = this.W5) == null || !xa7Var.t1)) {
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
            A2();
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
                    i4(false, false, false);
                }
            } else if (this.U3 != 1) {
                i4(false, false, false);
            }
        } else if (this.c4 != 0) {
            if (this.d4 != 1) {
                i4(false, false, false);
            }
        } else if (this.U3 != 4) {
            i4(false, false, false);
        }
    }

    public final boolean j0(MotionEvent motionEvent) {
        dhe k2;
        boolean z;
        boolean z2;
        int M;
        int i;
        qd2 qd2Var;
        int M2;
        int extraTextX;
        int i2;
        ra7 ra7Var;
        hd2 hd2Var = this.rb;
        if (hd2Var != null && (k2 = hd2Var.k2()) != null && (k2.a() || k2.d())) {
            ArrayList arrayList = this.W5.C2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ft9 ft9Var = this.W5.z2;
            if (ft9Var != null && !ft9Var.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || m2() || z2) && ((this.n1 || this.N != null) && (this.N == null || this.rb.J()))) {
                if (this.W5.K2() && (ra7Var = this.N) != null && !ra7Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof od2) {
                                od2 od2Var = (od2) childAt;
                                ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
                                oa7 currentPosition = od2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.N.a && (currentPosition.l & z()) != 0 && (currentPosition.l & 1) != 0) {
                                    k2.c = (int) od2Var.y3;
                                    k2.d = (int) od2Var.z3;
                                    k2.a0(od2Var);
                                    if (od2Var == this) {
                                        return k2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - od2Var.getLeft(), getTop() - od2Var.getTop());
                                    boolean L = k2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - od2Var.getLeft()), -(getTop() - od2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    xa7 xa7Var = this.W5;
                    if (xa7Var != null && !xa7Var.t1 && (qd2Var = this.v0) != null && qd2Var.g != null && T1(motionEvent) >= this.u0) {
                        k2.r0 = false;
                        k2.t0 = true;
                        k2.v0 = false;
                        ra7 ra7Var2 = this.N;
                        if (ra7Var2 != null && !ra7Var2.i) {
                            i2 = (int) this.y3;
                        } else {
                            float f = 12.0f;
                            if (this.W5.b4()) {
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
                        int M3 = ((int) (i2 + this.Hb.h0)) - nm.M(1.33f);
                        int i5 = this.u0;
                        k2.c = (nm.M(10.0f) + M3) - this.v0.o;
                        k2.d = nm.M(22.0f) + i5;
                    } else {
                        if (z2 && c3()) {
                            if (T1(motionEvent) < this.W5.z2.t() + this.x0) {
                                k2.r0 = false;
                                k2.t0 = false;
                                k2.v0 = true;
                                int i6 = this.r0;
                                int i7 = this.x0;
                                k2.c = i6;
                                k2.d = i7;
                            }
                        }
                        if (m2()) {
                            k2.r0 = false;
                            k2.t0 = false;
                            k2.v0 = false;
                            k2.c = (int) this.y3;
                            k2.d = (int) this.z3;
                        } else {
                            xa7 xa7Var2 = this.W5;
                            if (xa7Var2 != null && !xa7Var2.t1 && this.s2 != null && (!this.y1 ? T1(motionEvent) > this.b2 : T1(motionEvent) < this.x0)) {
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
                    k2.a0(this);
                    return k2.L(motionEvent);
                }
            }
        }
        return false;
    }

    public final void j1(android.graphics.Canvas r59, float r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.j1(android.graphics.Canvas, float):void");
    }

    public final int j2(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.W4;
            if (i2 < arrayList.size()) {
                nsc nscVar = ((md2) arrayList.get(i2)).t;
                if (nscVar != null && nscVar.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void j4() {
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
        xa7 xa7Var = this.W5;
        int i9 = xa7Var.D;
        float f5 = 0.0f;
        vd2 vd2Var = this.Hb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.P1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.V1) {
                int i11 = this.V6;
                if (!xa7Var.b4()) {
                    f7 = 17.0f;
                }
                this.y3 = nm.M(f7) + i11 + this.x3;
                int i12 = this.y0 - this.A3;
                if (this.L) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - nm.M(f6)) - this.Z1) - nm.M(17.0f);
                if (this.F7 && this.Z8 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.z3 = nm.V1(M, nm.M(9.0f) + this.tb, m3());
            } else {
                if (this.Xb) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.W5.b4()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.y3 = nm.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.V6;
                    if (!xa7Var.b4() && !this.I6 && !this.M) {
                        f7 = 17.0f;
                    }
                    this.y3 = nm.M(f7) + i13 + this.x3;
                }
                int i14 = this.y0 - this.A3;
                if (this.L) {
                    f6 = 9.0f;
                }
                int M3 = i14 - nm.M(f6);
                if (this.F7 && this.Z8 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                jd9 jd9Var = this.R;
                if (!jd9Var.p) {
                    i6 = jd9Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.z3 = nm.V1(M, nm.M(9.0f) + this.tb, m3());
            }
        } else {
            if (vd2Var.g0) {
                f2 = vd2Var.n0;
                f3 = vd2Var.o0;
                f = vd2Var.q0;
            } else {
                cd2 cd2Var = this.X0;
                float f8 = cd2Var.O0;
                float f9 = cd2Var.P0;
                f = cd2Var.R0;
                f2 = f8;
                f3 = f9;
            }
            this.y3 = f2 + nm.M(5.0f) + this.x3;
            if (C2()) {
                float compactLeft = getCompactLeft() - getExtraTextX();
                if (B2()) {
                    f4 = this.ye;
                } else if (this.N != null && this.O != null) {
                    f4 = getLeft();
                } else {
                    f4 = 0.0f;
                }
                this.y3 = compactLeft - f4;
            }
            M = f3 + f + nm.M(6.0f);
            float M4 = f + nm.M(6.0f);
            ua7 ua7Var = this.s3;
            if (ua7Var == null) {
                i = 0;
            } else {
                i = -ua7Var.b();
            }
            this.z3 = nm.V1(M4, i - nm.M(4.0f), m3()) + f3;
            z = false;
        }
        this.y3 += getExtraTextX();
        xa7 xa7Var2 = this.W5;
        if (xa7Var2 != null && (i2 = xa7Var2.D) != 0 && i2 != 24 && !xa7Var2.I3() && !this.W5.D4()) {
            if (z && p2()) {
                this.z3 -= (1.0f - m3()) * (nm.M(16.0f) + this.v0.r);
            }
            if (z) {
                qd2 qd2Var = this.v0;
                if (qd2Var != null) {
                    i4 = qd2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = nm.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            ua7 ua7Var2 = this.s3;
            if (ua7Var2 != null) {
                i10 = nm.M(4.0f) + ua7Var2.c(vd2Var);
            }
            this.u0 = (int) ((f10 + nm.Y1(m3(), i10, nm.M(6.0f))) - vd2Var.k0);
        }
        xa7 xa7Var3 = this.W5;
        if (xa7Var3 != null && xa7Var3.D == 17) {
            float f11 = this.z3;
            ud2 ud2Var = this.A2;
            if (ud2Var != null) {
                f5 = ud2Var.q;
            }
            this.z3 = f11 + f5;
        }
    }

    @Override
    public final boolean k() {
        return this.Ya;
    }

    public final boolean k0(MotionEvent motionEvent) {
        if (this.W5.D4() && this.W5.b1) {
            int x = (int) motionEvent.getX();
            int T1 = (int) T1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.n2 - nm.M(6.0f) && f <= this.n2 + this.l2 + nm.M(6.0f)) {
                    float f2 = T1;
                    if (f2 >= this.o2 - nm.M(2.0f) && f2 <= this.o2 + this.m2 + nm.M(2.0f)) {
                        l61 l61Var = this.q2;
                        if (l61Var != null) {
                            l61Var.c(true);
                        }
                        this.p2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.p2) {
                hd2 hd2Var = this.rb;
                if (hd2Var != null) {
                    hd2Var.I1();
                }
                l61 l61Var2 = this.q2;
                if (l61Var2 != null) {
                    l61Var2.c(false);
                }
                playSoundEffect(0);
                this.p2 = false;
            }
        }
        return false;
    }

    public final void k1(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.k1(android.graphics.Canvas):void");
    }

    public final int k2(int i) {
        if (C2() && this.P1 == 3 && getMeasuredWidth() != 0) {
            return nm.M(77.0f) + (getCompactRight() - i);
        }
        return Integer.MAX_VALUE;
    }

    public oxa k3() {
        return oxa.e(this);
    }

    @Override
    public final boolean l() {
        ra7 ra7Var = this.N;
        if (ra7Var != null && ra7Var.i) {
            oa7 oa7Var = this.O;
            if (oa7Var != null && (oa7Var.l & 8) != 0) {
                return this.I;
            }
            return true;
        }
        return this.I;
    }

    public final boolean l0(MotionEvent motionEvent) {
        uc2 uc2Var;
        wu9 wu9Var;
        if (this.O4 && ((!this.Yb || getVideoTranscriptionProgress() > 0.0f || this.W2) && (uc2Var = this.P4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float T1 = T1(motionEvent);
            if (action != 1 && action != 3) {
                if (uc2Var.v.contains((int) x, (int) T1)) {
                    if (action == 0) {
                        uc2Var.A = true;
                    }
                    if (uc2Var.A && (wu9Var = uc2Var.q) != null) {
                        wu9Var.setHotspot(x, T1);
                        uc2Var.q.setState(xxe.P);
                        uc2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (uc2Var.A && action == 1) {
                uc2Var.t();
                return true;
            } else {
                uc2Var.A = false;
            }
        }
        return false;
    }

    public void l1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.l1(android.graphics.Canvas):void");
    }

    public final boolean l2() {
        if (!this.r9) {
            if (!this.t9 || !C2()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void l3(xa7 xa7Var) {
        long j;
        qzc b2;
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
        mbd mbdVar;
        TLRPC.Message message;
        boolean z4;
        ra7 ra7Var;
        tub O0;
        xa7 primaryMessageObject = getPrimaryMessageObject();
        long d1 = xa7Var.d1();
        boolean z5 = xa7Var.r1;
        int i4 = this.g6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                qzc b22 = gj7.w1(xa7Var.K1).b2(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (b22 == null) {
                    replace = null;
                } else {
                    replace = n6f.r(b22);
                }
            } else {
                TLRPC.Message message2 = xa7Var.k;
                if (message2.post_author != null) {
                    if (this.q6 && xa7Var.d1() == xa7.E0(xa7Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = xa7Var.k.post_author.replace("\n", "");
                    }
                } else {
                    hfc hfcVar = message2.fwd_from;
                    if (hfcVar != null) {
                        String str2 = hfcVar.post_author;
                        if (str2 != null) {
                            replace = str2.replace("\n", "");
                        } else if (hfcVar.imported) {
                            int i5 = hfcVar.date;
                            if (i5 == message2.date) {
                                replace = ki6.M0(2131748862, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", ki6.D0().B0().format(date), ki6.D0().o0().format(date));
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + ki6.M0(2131748862, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!xa7Var.b4() && d1 > 0 && xa7Var.k.post && (b2 = gj7.w1(i4).b2(Long.valueOf(d1))) != null) {
                        replace = hx2.m(0, b2.first_name, b2.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (xa7.E0(xa7Var.k) < j && (O0 = gj7.w1(i4).O0(Long.valueOf(-xa7.E0(xa7Var.k)))) != null && O0.signature_profiles && (xa7Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.W5.C3()) {
            gj7.w1(i4).b2(Long.valueOf(d1));
        }
        boolean H2 = xa7Var.H2();
        if (!xa7Var.r1 && !xa7Var.k.edit_hide) {
            if (this.O != null && (ra7Var = this.N) != null && !ra7Var.d.isEmpty()) {
                this.Ib = false;
                H2 = ((xa7) this.N.d.get(0)).H2();
                if (!((xa7) this.N.d.get(0)).k.edit_hide) {
                    int size = this.N.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        xa7 xa7Var2 = (xa7) this.N.d.get(i6);
                        if ((xa7Var2.k.flags & 32768) != 0 || xa7Var2.l3()) {
                            this.Ib = true;
                            break;
                        }
                    }
                }
            } else {
                if ((xa7Var.k.flags & 32768) == 0 && !xa7Var.l3()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.Ib = z4;
            }
        } else {
            this.Ib = false;
        }
        xa7 xa7Var3 = this.W5;
        boolean z6 = this.Ib;
        ra7 ra7Var2 = this.N;
        if (ra7Var2 != null) {
            ArrayList arrayList = ra7Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                xa7 xa7Var4 = (xa7) arrayList.get(i7);
                if (xa7Var4 != null && (message = xa7Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = xa7Var.k.edit_date;
        }
        String e4 = e4(xa7Var3, xa7Var, z6, i);
        if (this.W5.k.video_processing_pending) {
            e4 = ki6.a0(null, null, 2131745408, e4);
        }
        if (replace != null) {
            TLRPC.Message message3 = xa7Var.k;
            if (message3.via_business_bot_id != j) {
                this.Z9 = rh4.q(e4, ", ");
            } else {
                hfc hfcVar2 = message3.fwd_from;
                if (hfcVar2 != null && hfcVar2.imported) {
                    this.Z9 = h50.i(" ", e4);
                } else {
                    this.Z9 = h50.i(", ", e4);
                }
            }
        } else {
            this.Z9 = e4;
        }
        TLRPC.MessageMedia s1 = xa7.s1(this.W5.k);
        if ((s1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) s1).game_outcome != null) {
            TLRPC.MessageMedia s12 = xa7.s1(this.W5.k);
            if ((s12 instanceof TLRPC.TL_messageMediaDice) && (mbdVar = ((TLRPC.TL_messageMediaDice) s12).game_outcome) != null) {
                j5 = mbdVar.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", s7b.S0(j5), "  ", this.Z9);
            this.Z9 = concat;
            f = -0.33f;
            this.Z9 = s7b.a1(concat, 0.55f, nm.M(-0.33f), 1.05f);
        } else {
            f = -0.33f;
        }
        if (xa7.E0(this.W5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            this.Z9 = TextUtils.concat("⭐️", nm.p0((int) j2, 0), "  ", this.Z9);
            so2[] so2VarArr = new so2[1];
            boolean D2 = D2();
            CharSequence charSequence2 = this.Z9;
            if (D2) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            this.Z9 = s7b.g1(false, charSequence2, 0.8f, so2VarArr, f2, nm.M(f) - (D2 ? 1 : 0), 0.94f);
            if (so2VarArr[0] != null && D2() && !J2()) {
                so2VarArr[0].x = 0.9f;
            }
        }
        TLRPC.Message message4 = this.W5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.Z9 = TextUtils.concat(ki6.M0(2131748133, null), ", ", this.Z9);
            } else if (i3 == 15724800) {
                this.Z9 = TextUtils.concat(ki6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.Z9);
            } else if (i3 == 7862400) {
                this.Z9 = TextUtils.concat(ki6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.Z9);
            } else if (i3 == 2592000) {
                this.Z9 = TextUtils.concat(ki6.M0(2131748149, null), ", ", this.Z9);
            } else if (i3 == 1209600) {
                this.Z9 = TextUtils.concat(ki6.M0(2131748165, null), ", ", this.Z9);
            } else if (i3 == 604800) {
                this.Z9 = TextUtils.concat(ki6.M0(2131748134, null), ", ", this.Z9);
            } else if (i3 == 86400) {
                this.Z9 = TextUtils.concat(ki6.M0(2131748164, null), ", ", this.Z9);
            } else {
                this.Z9 = TextUtils.concat(ki6.a0(null, null, 2131748135, Integer.valueOf(i3)), ", ", this.Z9);
            }
        }
        TextPaint textPaint = aje.N2;
        CharSequence charSequence3 = this.Z9;
        if (charSequence3 == null) {
            length = 0;
        } else {
            length = charSequence3.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence3, 0, length));
        this.V9 = ceil;
        this.W9 = ceil;
        xa7 xa7Var5 = this.W5;
        if ((xa7Var5.r1 && xa7Var5.k.date == 2147483646) || xa7Var5.w1) {
            this.V9 = ceil - nm.M(8.0f);
        }
        hd2 hd2Var = this.rb;
        if (hd2Var != null && hd2Var.N() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = xa7Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.Ea = ki6.S(null, Math.max(1, message5.views));
            this.Da = (int) Math.ceil(aje.N2.measureText(S2));
            this.V9 = (int) (this.Da + (((aje.N2.getTextSize() - nm.M(2.0f)) * aje.G3.getIntrinsicWidth()) / aje.G3.getIntrinsicHeight()) + nm.M(10.0f) + this.V9);
        }
        if (xa7Var.D == 20) {
            ki6 D0 = ki6.D0();
            TLRPC.MessageMedia messageMedia = xa7Var.k.media;
            String a0 = ki6.a0(null, null, 2131746976, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.ya = a0;
            this.xa = (int) Math.ceil(aje.p2.measureText(a0));
        }
        if (this.l6 && this.q6 && ((!this.u6 || this.s6) && H2 && !C2())) {
            this.Ha = ki6.S(null, getRepliesCount());
            this.Ga = (int) Math.ceil(aje.N2.measureText(S));
            this.V9 = (int) (this.Ga + (((aje.N2.getTextSize() - nm.M(2.0f)) * aje.K3.getIntrinsicWidth()) / aje.K3.getIntrinsicHeight()) + nm.M(10.0f) + this.V9);
        } else {
            this.Ha = null;
        }
        if (this.w6) {
            this.V9 = g59.v(3.0f, aje.O3.getIntrinsicWidth(), this.V9);
        }
        if (xa7Var.r1) {
            if (xa7Var.z4()) {
                this.V9 = nm.M(18.0f) + this.V9;
            } else if (xa7Var.A4() && xa7Var.k.peer_id.channel_id != j && !xa7Var.M4()) {
                this.V9 = nm.M(18.0f) + this.V9;
            }
        }
        if (this.W5.d6()) {
            this.R.getClass();
        }
        cqb effect = getEffect();
        long j6 = this.m0;
        if (effect != null) {
            j3 = effect.id;
        } else {
            j3 = j;
        }
        if (j6 != j3) {
            if (this.p0 == null) {
                hd2 hd2Var2 = this.rb;
                if (hd2Var2 != null && hd2Var2.j()) {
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
                    this.p0.g(nz3.g(effect.emoticon), z2);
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
            this.V9 = nm.M(18.0f) + this.V9;
        }
        if (replace != null) {
            int i8 = this.d7;
            if (i8 == 0) {
                i8 = nm.M(1000.0f);
                this.d7 = i8;
            }
            int i9 = i8 - this.V9;
            if (C2() && (i9 = Math.min(i9, Math.min(nm.M(72.0f), (getCompactContentWidth() - this.V9) - nm.M(160.0f)))) < nm.M(40.0f)) {
                int indexOf = TextUtils.indexOf(this.Z9, h50.i(", ", e4));
                if (indexOf >= 0) {
                    int ceil2 = (int) Math.ceil(aje.N2.measureText(", "));
                    this.Z9 = new SpannableStringBuilder(this.Z9).delete(indexOf, indexOf + 2);
                    this.W9 -= ceil2;
                    this.V9 -= ceil2;
                }
                i9 = 0;
            }
            if (xa7Var.b4()) {
                if (xa7Var.D == 5) {
                    M = nm.M(20.0f);
                } else {
                    M = nm.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = nz3.m(replace, aje.N2.getFontMetricsInt(), false, null, 0);
            int ceil3 = (int) Math.ceil(aje.N2.measureText(m, 0, m.length()));
            this.Y9 = Math.min(ceil3, i9);
            if (ceil3 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, aje.N2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil3;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (xa7Var.k.via_business_bot_id != j) {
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

    public final void l4() {
        tub tubVar;
        if (this.W5 != null) {
            int i = this.g6;
            gj7 w1 = gj7.w1(i);
            hfc hfcVar = this.W5.k.fwd_from;
            long e = b6f.h(i).e();
            if (hfcVar != null && (hfcVar.from_id instanceof pic) && (xa7.E0(this.W5.k) == e || xa7.E0(this.W5.k) == 1271266957)) {
                this.Ja = gj7.w1(i).O0(Long.valueOf(hfcVar.from_id.channel_id));
                return;
            }
            if (hfcVar != null) {
                if (xa7.E0(this.W5.k) == 489000) {
                    long n = fj3.n(hfcVar.from_id);
                    if (n >= 0) {
                        this.Ia = w1.b2(Long.valueOf(n));
                        return;
                    } else {
                        this.Ja = w1.O0(Long.valueOf(-n));
                        return;
                    }
                }
                cic cicVar = hfcVar.saved_from_peer;
                if (cicVar != null) {
                    long j = cicVar.user_id;
                    if (j != 0) {
                        if (!this.n6) {
                            cic cicVar2 = hfcVar.from_id;
                            if (cicVar2 instanceof tic) {
                                this.Ia = w1.b2(Long.valueOf(cicVar2.user_id));
                                return;
                            }
                        }
                        this.Ia = w1.b2(Long.valueOf(j));
                        return;
                    } else if (cicVar.channel_id != 0) {
                        if (this.W5.w4()) {
                            cic cicVar3 = hfcVar.from_id;
                            if (cicVar3 instanceof tic) {
                                this.Ia = w1.b2(Long.valueOf(cicVar3.user_id));
                                return;
                            }
                        }
                        this.Ja = w1.O0(Long.valueOf(hfcVar.saved_from_peer.channel_id));
                        return;
                    } else {
                        long j2 = cicVar.chat_id;
                        if (j2 != 0) {
                            cic cicVar4 = hfcVar.from_id;
                            if (cicVar4 instanceof tic) {
                                this.Ia = w1.b2(Long.valueOf(cicVar4.user_id));
                                return;
                            } else {
                                this.Ja = w1.O0(Long.valueOf(j2));
                                return;
                            }
                        }
                        return;
                    }
                } else if ((hfcVar.from_id instanceof tic) && (hfcVar.imported || xa7.E0(this.W5.k) == e)) {
                    this.Ia = w1.b2(Long.valueOf(hfcVar.from_id.user_id));
                    return;
                }
            }
            if (hfcVar != null && !TextUtils.isEmpty(hfcVar.saved_from_name) && (hfcVar.imported || xa7.E0(this.W5.k) == e)) {
                qzc qzcVar = new qzc();
                this.Ia = qzcVar;
                qzcVar.first_name = hfcVar.saved_from_name;
            } else if (hfcVar != null && !TextUtils.isEmpty(hfcVar.from_name) && (hfcVar.imported || xa7.E0(this.W5.k) == e)) {
                qzc qzcVar2 = new qzc();
                this.Ia = qzcVar2;
                qzcVar2.first_name = hfcVar.from_name;
            } else {
                long E0 = xa7.E0(this.W5.k);
                long d1 = this.W5.d1();
                tub tubVar2 = null;
                if (fj3.y(d1)) {
                    tubVar = w1.O0(Long.valueOf(-d1));
                } else {
                    tubVar = null;
                }
                if (fj3.y(E0)) {
                    tubVar2 = w1.O0(Long.valueOf(-E0));
                }
                if (fj3.B(xa7.E0(this.W5.k))) {
                    if (this.W5.b4()) {
                        this.Ia = b6f.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat c1 = w1.c1(Integer.valueOf((int) (xa7.E0(this.W5.k) & 4294967295L)));
                    if (c1 != null) {
                        this.Ia = w1.b2(Long.valueOf(c1.user_id));
                    }
                } else if (fj3.D(d1) && (!this.W5.k.post || (tubVar != null && tubVar.signature_profiles))) {
                    this.Ia = w1.b2(Long.valueOf(d1));
                } else if (this.W5.k.post && tubVar2 != null && !tubVar2.signature_profiles) {
                    this.Ja = tubVar2;
                } else if (fj3.y(d1)) {
                    this.Ja = tubVar;
                } else {
                    TLRPC.Message message = this.W5.k;
                    if (message.post) {
                        this.Ja = w1.O0(Long.valueOf(message.peer_id.channel_id));
                    }
                }
            }
        }
    }

    public final boolean m0(MotionEvent motionEvent) {
        boolean z;
        xa7 xa7Var;
        TLRPC.Message message;
        boolean z2 = this.Vd;
        l61 l61Var = this.de;
        if (z2 && this.s3 != null) {
            RectF rectF = this.Wd;
            if (!rectF.isEmpty() && this.W5 != null && !this.q1 && !d4()) {
                float x = motionEvent.getX();
                float T1 = T1(motionEvent);
                if (x >= rectF.left - nm.M(6.0f) && x <= rectF.right + nm.M(6.0f) && T1 >= rectF.top - nm.M(8.0f) && T1 <= rectF.bottom + nm.M(8.0f)) {
                    z = true;
                } else {
                    z = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (z) {
                        this.Xd = true;
                        l61Var.c(true);
                        return true;
                    }
                } else if (this.Xd) {
                    if (motionEvent.getAction() == 2) {
                        if (!z) {
                            this.Xd = false;
                            l61Var.c(false);
                            return true;
                        }
                    } else {
                        this.Xd = false;
                        l61Var.c(false);
                        if (motionEvent.getAction() == 1 && z && (message = (xa7Var = this.W5).k) != null) {
                            message.voiceTranscriptionExpanded = true;
                            int i = this.g6;
                            xl7.b0(i).i2(xa7.E0(xa7Var.k), xa7Var.j1(), xa7Var.k);
                            yv7 f = yv7.f(i);
                            Boolean bool = Boolean.TRUE;
                            f.k(yv7.C1, xa7Var, null, null, bool, bool);
                        }
                    }
                    return true;
                }
                return false;
            }
        }
        if (this.Xd) {
            this.Xd = false;
            l61Var.c(false);
        }
        return false;
    }

    public final void m1(Canvas canvas, RectF rectF) {
        float f;
        this.H4.rewind();
        this.H4.addRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.H4);
        cd2 cd2Var = this.X0;
        float alpha = cd2Var.getAlpha();
        if (this.W5.s4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        cd2Var.setAlpha(f * alpha);
        cd2Var.g(canvas);
        cd2Var.setAlpha(alpha);
        canvas.restore();
        Paint h2 = h2("paintChatTimeBackground");
        int alpha2 = h2.getAlpha();
        h2.setAlpha((int) (alpha2 * this.r4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, h2);
        h2.setAlpha(alpha2);
    }

    public final boolean m2() {
        if (this.s3 != null) {
            return true;
        }
        return false;
    }

    public final float m3() {
        vd2 vd2Var = this.Hb;
        boolean z = vd2Var.I1;
        boolean z2 = this.z1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return nm.V1(f2, f, vd2Var.N1);
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    public final void m4() {
        Window window;
        if (this.Mb == null) {
            Activity X = nm.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                h64 h64Var = new h64(window, new zc2(this));
                this.Mb = h64Var;
                if (this.R0) {
                    h64Var.a();
                }
            }
        }
        h64 h64Var2 = this.Mb;
        if (h64Var2 != null) {
            h64Var2.k();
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
        if (j == j2 && ((this.O != null || ((message = this.W5.k) != null && message.paid_message_stars > 0)) && vfa.B(this.g6).I(this.W5.j1()) && ((i = this.U3) == 1 || (i == 4 && this.P1 == 5)))) {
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
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.D == 17) {
            TLRPC.MessageMedia s1 = xa7.s1(xa7Var.k);
            if (s1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) s1).results.has_unread_votes;
            }
        }
        return false;
    }

    public boolean n1(Canvas canvas) {
        zc2 zc2Var;
        xa7 xa7Var;
        int i;
        rn l;
        int i2;
        boolean z;
        rn l2;
        File file;
        yw9 r4 = r4();
        if (r4 != null) {
            zc2Var = this.ha;
        } else {
            zc2Var = null;
        }
        cd2 cd2Var = this.X0;
        cd2Var.H1 = zc2Var;
        if (r4 != null && (l2 = cd2Var.l()) != null && (file = l2.K) != null) {
            wx9.b(this.W5.I0().id, file, new wc2(this, (byte) 6));
        }
        xa7 xa7Var2 = this.W5;
        boolean z2 = false;
        if (xa7Var2 != null && xa7Var2.Q3() && (l = cd2Var.l()) != null && (i2 = l.d[4]) > 0) {
            float l3 = 1.0f - Utilities.l(((i2 - 90) - l.o()) / 500.0f);
            if (l3 > 0.0f) {
                if (l3 < 1.0f) {
                    z = cd2Var.g(canvas);
                } else {
                    z = true;
                }
                cd2Var.X0 = true;
                float alpha = cd2Var.getAlpha();
                cd2Var.setAlpha(l3 * alpha);
                cd2Var.g(canvas);
                cd2Var.setAlpha(alpha);
                cd2Var.X0 = false;
                return z;
            }
        }
        boolean g = cd2Var.g(canvas);
        if (this.P1 == 4 && this.N5 && (xa7Var = this.W5) != null && xa7.Y4(xa7Var.k) && !this.Xb && !xa7.G3(this.W5.k) && !this.W5.Q3() && !this.W5.B5() && !PhotoViewer.O0(this.W5)) {
            rn l4 = cd2Var.l();
            if (l4 != null) {
                CharSequence charSequence = this.W5.z;
                if (charSequence != null && charSequence.length() > 0) {
                    z2 = true;
                }
                xa7 xa7Var3 = this.W5;
                if (z2) {
                    i = 10;
                } else {
                    i = 30;
                }
                m92.a(this, canvas, this.g6, xa7Var3, l4, cd2Var, i);
                return g;
            }
            m92.e(this);
            return g;
        }
        m92.e(this);
        return g;
    }

    public final boolean n2() {
        if (C2() && this.W5.y2()) {
            return true;
        }
        return false;
    }

    public final boolean n3(int i) {
        if ((this.P6 & i) != 0) {
            return true;
        }
        return false;
    }

    public final void n4(xa7 xa7Var) {
        boolean z;
        boolean z2;
        String D;
        int i = 0;
        this.J8 = false;
        if (xa7Var.D == 9 && this.P1 == 1 && !this.R1 && this.N == null && this.O == null) {
            TLRPC.Document I0 = xa7Var.I0();
            int i2 = this.g6;
            js3 js3Var = gn8.a;
            if (!gj7.w1(i2).r4.L0.f && I0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(I0.mime_type) || ((D = og4.D(I0)) != null && D.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = I0.size;
                    if (j > 0 && j <= 2097152 && !gn8.c.containsKey(Long.valueOf(I0.id))) {
                        if (this.I8 == null) {
                            this.I8 = new en8();
                        }
                        this.P8 = this.j7 - nm.M(11.0f);
                        bn8 bn8Var = (bn8) gn8.b.get(Long.valueOf(I0.id));
                        if (bn8Var != null) {
                            try {
                                this.N8 = this.I8.f(bn8Var, this.P8);
                                z = true;
                            } catch (Throwable th) {
                                tg4.g(th, true);
                                long j2 = I0.id;
                                gn8.b.remove(Long.valueOf(j2));
                                gn8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.P8;
                            Paint paint = en8.B;
                            this.N8 = Math.round((i3 * 7.0f) / 5.0f);
                            gn8.b(this.g6, xa7Var, new zb2(this, xa7Var, (byte) 5));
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
                            i = nm.M(6.0f);
                        }
                        this.tb += this.N8 + i;
                        this.J8 = true;
                    }
                }
            }
        }
    }

    @Override
    public final boolean o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.o():boolean");
    }

    public final boolean o0(float f, int i) {
        jd9 jd9Var = this.R;
        if (!jd9Var.H) {
            return false;
        }
        float y = getY() + jd9Var.c;
        if (y <= f || (y + jd9Var.m) - nm.M(16.0f) >= i) {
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
                tg4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.J8 = false;
                long j = this.W5.I0().id;
                gn8.b.remove(Long.valueOf(j));
                gn8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.rb != null) {
                    nm.h3(new wc2(this, (byte) 9));
                }
            }
        }
    }

    public final boolean o2() {
        if (C2()) {
            xa7 xa7Var = this.W5;
            if (xa7Var.D != 27 && !xa7Var.D4() && !n2()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean o3() {
        xa7 xa7Var;
        if (!C2()) {
            if (!this.l6 || this.o6 || ((this.N6 && !this.r6) || (xa7Var = this.W5) == null || xa7Var.b4() || !this.W5.z5())) {
                xa7 xa7Var2 = this.W5;
                if (xa7Var2 == null || xa7.E0(xa7Var2.k) != 489000) {
                    xa7 xa7Var3 = this.W5;
                    if (xa7Var3 != null) {
                        if (xa7Var3.m2 || xa7Var3.k.guestchat_via_from != null) {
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

    public final void o4() {
        boolean z;
        String l0;
        double d;
        double d2;
        double d3;
        yp8 yp8Var;
        yp8 yp8Var2;
        xa7 xa7Var = this.W5;
        if (xa7Var != null) {
            fd2 fd2Var = this.oc;
            if (fd2Var != null && fd2Var.rewindCount != 0 && fd2Var.rewindByBackSeek) {
                xa7Var.b0 = fd2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.W5.f4()) {
                ud2 ud2Var = this.A2;
                if (ud2Var != null && (yp8Var2 = ud2Var.m) != null) {
                    yp8Var2.p(true);
                }
                ud2 ud2Var2 = this.A2;
                if (ud2Var2 != null && (yp8Var = ud2Var2.n) != null) {
                    yp8Var.p(true);
                }
            }
            byte b = this.P1;
            dd2 dd2Var = this.J4;
            int i = 0;
            double d4 = 0.0d;
            if (b == 4) {
                if (dd2Var != null) {
                    dd2Var.a();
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
                    xa7 xa7Var2 = this.W5;
                    int i2 = l.d[4] / 1000;
                    xa7Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = xa7Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !xa7Var2.B5() && xa7.Y4(this.W5.k) && l.s()) {
                        this.rb.d0(this.W5);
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
                        this.rb.t0();
                    }
                }
                if (this.S4 != d3) {
                    String h0 = nm.h0((int) d3, false, false);
                    this.I3 = (int) Math.ceil(aje.w2.measureText(h0));
                    this.D3 = new StaticLayout(h0, aje.w2, this.I3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.S4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Xb;
            d7a d7aVar = this.K4;
            if (z3) {
                if (this.I4) {
                    if (!d7aVar.f) {
                        d7aVar.g(true, this.W5.b0);
                    }
                } else {
                    if (!dd2Var.e) {
                        dd2Var.g(this.W5.b0);
                        dd2Var.q = this.W5.g0;
                    }
                    dd2Var.a();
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
                    String h02 = nm.h0((int) d2, true, false);
                    this.T4 = (int) Math.ceil(aje.N2.measureText(h02));
                    this.R4 = new StaticLayout(h02, aje.N2, this.T4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
                    if (!d7aVar.f) {
                        d7aVar.g(true, this.W5.b0);
                    }
                    z = true;
                } else {
                    if (!dd2Var.e) {
                        dd2Var.g(this.W5.b0);
                        dd2Var.q = this.W5.g0;
                    }
                    dd2Var.i(this.W5);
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
                        String h03 = nm.h0((int) d, true, false);
                        this.T4 = (int) Math.ceil(aje.H2.measureText(h03));
                        this.R4 = new StaticLayout(h03, aje.H2, this.T4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double P0 = this.W5.P0();
                    if (MediaController.x().H(this.W5)) {
                        i = this.W5.i0;
                    }
                    double d5 = i;
                    if (this.S4 != d5) {
                        this.S4 = d5;
                        this.R4 = new StaticLayout(nm.l0(i, (int) P0), aje.H2, (int) Math.ceil(aje.H2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                    z2 = z;
                }
                if (z2) {
                    invalidate();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        od2 od2Var;
        float f;
        Integer num;
        float f2;
        yp8 yp8Var;
        yp8 yp8Var2;
        he0 he0Var;
        super.onAttachedToWindow();
        fha fhaVar = this.hd;
        if (fhaVar != null) {
            fhaVar.a();
            this.hd = null;
        }
        fha fhaVar2 = new fha(yv7.f(this.g6), this);
        fhaVar2.b(yv7.G0);
        fhaVar2.d(yv7.o1);
        fhaVar2.d(yv7.n1);
        fhaVar2.d(yv7.r4);
        fhaVar2.d(yv7.Z2);
        this.hd = fhaVar2;
        xa7 xa7Var = this.W5;
        if (xa7Var != null) {
            xa7Var.k1 = false;
            ft9 ft9Var = xa7Var.z2;
            if (ft9Var != null) {
                ft9Var.b(this);
            }
        }
        ft9 ft9Var2 = this.Hb.M0;
        if (ft9Var2 != null) {
            ft9Var2.b(this);
        }
        td2 td2Var = this.o3;
        if (td2Var != null && (he0Var = td2Var.b) != null) {
            he0Var.e();
        }
        ud2 ud2Var = this.A2;
        if (ud2Var != null && (yp8Var2 = ud2Var.m) != null) {
            yp8Var2.a();
        }
        ud2 ud2Var2 = this.A2;
        if (ud2Var2 != null && (yp8Var = ud2Var2.n) != null) {
            yp8Var.a();
        }
        ArrayList arrayList = this.W4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((md2) obj).a();
        }
        xa7 xa7Var2 = this.X5;
        if (xa7Var2 != null) {
            xa7Var2.k1 = false;
            od2Var = this;
            od2Var.L3(xa7Var2, this.Y5, this.a6, this.Z5, this.b6, this.c6);
            od2Var.X5 = null;
            od2Var.Y5 = null;
        } else {
            od2Var = this;
        }
        CheckBoxBase checkBoxBase = od2Var.p1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = od2Var.o1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        ete eteVar = od2Var.i0;
        if (eteVar != null) {
            eteVar.a();
        }
        CheckBoxBase checkBoxBase3 = od2Var.X7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (od2Var.n7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = od2Var.n7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        od2Var.R0 = true;
        float f3 = 0.0f;
        od2Var.le = 0.0f;
        od2Var.ke = 0.0f;
        od2Var.u1 = 0;
        od2Var.w4();
        cd2 cd2Var = od2Var.I7;
        cd2Var.n0((View) od2Var.getParent());
        cd2Var.H();
        id2 id2Var = od2Var.Oc;
        if (id2Var != null) {
            id2Var.b.H();
        }
        id2 id2Var2 = od2Var.Pc;
        if (id2Var2 != null) {
            id2Var2.b.H();
        }
        od2Var.N();
        xa7 xa7Var3 = od2Var.W5;
        if (xa7Var3 != null) {
            od2Var.setAvatar(xa7Var3);
        }
        byte b = od2Var.P1;
        if (b == 4 && od2Var.N5) {
            boolean H = MediaController.x().H(od2Var.W5);
            od2Var.I1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            od2Var.K1 = f2;
            od2Var.J1 = (byte) 0;
        } else {
            od2Var.I1 = false;
            od2Var.K1 = 0.0f;
            if ((b == 4 || b == 2) && od2Var.E1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            od2Var.H1 = f;
        }
        if (od2Var.getDelegate() != null && od2Var.getDelegate().k2() != null) {
            dhe k2 = od2Var.getDelegate().k2();
            k2.getClass();
            if (od2Var.getMessageObject() != null && od2Var.getMessageObject().j1() == k2.w) {
                k2.W = od2Var;
            }
        }
        if (od2Var.P1 == 5) {
            boolean H2 = MediaController.x().H(od2Var.W5);
            vc2 I1 = od2Var.I1();
            if (H2) {
                f3 = 1.0f;
            }
            I1.h = f3;
        }
        jd9 jd9Var = od2Var.R;
        ArrayList arrayList2 = jd9Var.s;
        jd9Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((gd9) arrayList2.get(i3)).a();
        }
        h64 h64Var = od2Var.Mb;
        if (h64Var != null) {
            h64Var.a();
        }
        vj5 vj5Var = od2Var.d6;
        if (vj5Var != null) {
            ArrayList arrayList3 = vj5Var.c;
            if (!vj5Var.C) {
                vj5Var.C = true;
                oxa oxaVar = vj5Var.l;
                if (oxaVar != null) {
                    oxaVar.b(vj5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    uj5 uj5Var = (uj5) arrayList3.get(i4);
                    if (!uj5Var.R) {
                        uj5Var.R = true;
                        uj5Var.f.H();
                    }
                }
            }
        }
        od2Var.m4();
        xa7 xa7Var4 = od2Var.W5;
        if (xa7Var4 != null && xa7Var4.D == 20 && od2Var.wa != null) {
            od2Var.invalidate();
        }
        an anVar = od2Var.Pa;
        if (anVar != null) {
            anVar.a();
        }
        an anVar2 = od2Var.Qa;
        if (anVar2 != null) {
            anVar2.a();
        }
        oxa oxaVar2 = od2Var.pa;
        if (oxaVar2 != null) {
            if (oxaVar2.i) {
                oxa k3 = od2Var.k3();
                od2Var.pa = k3;
                Integer num2 = od2Var.qa;
                if (num2 != null) {
                    k3.k.put(od2Var, num2);
                }
            } else {
                oxaVar2.a(od2Var);
            }
        } else {
            xa7 xa7Var5 = od2Var.W5;
            if (xa7Var5 != null && xa7Var5.D2()) {
                oxa k32 = od2Var.k3();
                od2Var.pa = k32;
                if (k32 != null && (num = od2Var.qa) != null) {
                    k32.k.put(od2Var, num);
                }
            }
        }
        bl1 bl1Var = od2Var.s;
        if (bl1Var != null) {
            ArrayList arrayList4 = bl1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((al1) arrayList4.get(i5)).a();
            }
        }
        tbb tbbVar = od2Var.i1;
        if (tbbVar != null) {
            for (int i6 = 0; i6 < tbbVar.b; i6++) {
                tbbVar.c[i6].b(od2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        sd2 sd2Var;
        he0 he0Var;
        wz2 wz2Var;
        yp8 yp8Var;
        yp8 yp8Var2;
        super.onDetachedFromWindow();
        m92.e(this);
        fha fhaVar = this.hd;
        if (fhaVar != null) {
            fhaVar.a();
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
        ud2 ud2Var = this.A2;
        if (ud2Var != null && (yp8Var2 = ud2Var.m) != null) {
            yp8Var2.b.J();
            yp8Var2.y.e();
        }
        ud2 ud2Var2 = this.A2;
        if (ud2Var2 != null && (yp8Var = ud2Var2.n) != null) {
            yp8Var.b.J();
            yp8Var.y.e();
        }
        ud2 ud2Var3 = this.A2;
        if (ud2Var3 != null && (wz2Var = ud2Var3.j) != null) {
            wz2Var.b();
            this.A2.j = null;
        }
        ft9 ft9Var = this.W5.z2;
        if (ft9Var != null) {
            ft9Var.f(this);
        }
        vd2 vd2Var = this.Hb;
        ft9 ft9Var2 = vd2Var.M0;
        if (ft9Var2 != null) {
            ft9Var2.f(this);
        }
        ArrayList arrayList = this.W4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((md2) obj).b();
        }
        td2 td2Var = this.o3;
        if (td2Var != null && (he0Var = td2Var.b) != null) {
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
        vj5 vj5Var = this.d6;
        if (vj5Var != null) {
            vj5Var.f();
        }
        this.I7.J();
        id2 id2Var = this.Oc;
        if (id2Var != null) {
            id2Var.b.J();
        }
        id2 id2Var2 = this.Pc;
        if (id2Var2 != null) {
            id2Var2.b.J();
        }
        ete eteVar = this.i0;
        if (eteVar != null) {
            eteVar.b();
        }
        N();
        if (this.M3 && (sd2Var = this.w0) != null && sd2Var.d != null && sd2Var.e != null) {
            xt5 z = xt5.z();
            String str = this.w0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.M3 = false;
        }
        tbb tbbVar = this.i1;
        if (tbbVar != null) {
            tbbVar.a(this);
        }
        au3.q(this.g6).v(this);
        if (getDelegate() != null && getDelegate().k2() != null) {
            dhe k2 = getDelegate().k2();
            k2.getClass();
            if (getMessageObject() != null && getMessageObject().j1() == k2.w) {
                k2.W = null;
            }
        }
        vd2Var.w0 = false;
        if (MediaController.x().H(this.W5)) {
            r60 r60Var = aje.X4;
            if (r60Var == null) {
                r60Var = new r60();
                aje.X4 = r60Var;
            }
            r60Var.i = null;
        }
        ValueAnimator valueAnimator = this.Tb;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Tb.cancel();
        }
        this.R.p();
        this.Sb = false;
        h64 h64Var = this.Mb;
        if (h64Var != null) {
            h64Var.g();
        }
        an anVar = this.Pa;
        if (anVar != null) {
            anVar.b();
        }
        an anVar2 = this.Qa;
        if (anVar2 != null) {
            anVar2.b();
        }
        oxa oxaVar = this.pa;
        if (oxaVar != null) {
            oxaVar.b(this);
        }
        bl1 bl1Var = this.s;
        if (bl1Var != null) {
            ArrayList arrayList2 = bl1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                al1 al1Var = (al1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = al1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].J();
                        i4++;
                    }
                }
            }
        }
        dj2.e().h(this.md);
    }

    @Override
    public void onDraw(Canvas canvas) {
        f1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        ku9 y4 = y4();
        int i = 0;
        if (y4 != null && motionEvent.isFromSource(8194)) {
            float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.l0 + this.x0;
            motionEvent.offsetLocation(-this.r0, -topicSeparatorTopPadding);
            Rect rect = y4.b;
            if (y4.j0 != null && y4.k0) {
                motionEvent.offsetLocation((-rect.left) + y4.p0, -rect.top);
                try {
                    if (motionEvent.getX() >= 0.0f && motionEvent.getX() < y4.v0() && motionEvent.getY() >= 0.0f && motionEvent.getY() < y4.o0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    y4.j0.m(motionEvent, z);
                } finally {
                    motionEvent.offsetLocation(rect.left - y4.p0, rect.top);
                }
            }
            motionEvent.offsetLocation(this.r0, topicSeparatorTopPadding);
        }
        int x = (int) motionEvent.getX();
        int T1 = (int) T1(motionEvent);
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            while (true) {
                SparseArray sparseArray = this.Wb;
                if (i >= sparseArray.size()) {
                    break;
                } else if (((Rect) sparseArray.valueAt(i)).contains(x, T1)) {
                    int keyAt = sparseArray.keyAt(i);
                    if (keyAt != this.kc) {
                        this.kc = keyAt;
                        y3(keyAt, 32768, null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        od2 od2Var;
        int i3;
        xa7 xa7Var = this.W5;
        boolean z = true;
        if (xa7Var != null && (xa7Var.J() || this.b4 != nm.q.y)) {
            this.F0 = true;
            xa7 xa7Var2 = this.W5;
            this.W5 = null;
            od2Var = this;
            od2Var.M3(xa7Var2, this.N, this.I, this.H, this.J);
            od2Var.F0 = false;
        } else {
            od2Var = this;
        }
        od2Var.u4();
        int M = (((((od2Var.c0 + od2Var.j0) + od2Var.l0) + od2Var.y0) + od2Var.A0) + od2Var.h0) - nm.M(od2Var.getCompactReactionsTrimDp());
        hw1 draftMessageMeasureController = od2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null) {
            xa7 xa7Var3 = od2Var.W5;
            int compactMessageSpacing = od2Var.getCompactMessageSpacing();
            if (draftMessageMeasureController.a(xa7Var3)) {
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
                od2Var.pd = Math.max(0, i3 - M);
                od2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
            }
        }
        i3 = M;
        od2Var.pd = Math.max(0, i3 - M);
        od2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.S6) {
            xa7 xa7Var = this.W5;
            if (xa7Var != null && (charSequence2 = xa7Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.W5.v);
                return;
            }
            xa7 xa7Var2 = this.W5;
            if (xa7Var2 != null && (charSequence = xa7Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.W5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
        xa7 xa7Var = this.W5;
        if (xa7Var != null && imageReceiver == this.X0 && xa7Var.U2()) {
            this.rb.T(this.W5);
        }
    }

    public final int p0() {
        return og4.I(this.g6).n(getFilename());
    }

    public final void p1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.p1(android.graphics.Canvas):void");
    }

    public final boolean p2() {
        qd2 qd2Var = this.v0;
        if (qd2Var != null && qd2Var.b) {
            return true;
        }
        return false;
    }

    public final void p3(Canvas canvas) {
        nd2 nd2Var = this.Q6;
        if (nd2Var != null && this.U9 != null) {
            nd2Var.e.set(-nm.M(4.0f), -nm.M(4.0f), nm.M(4.0f) + this.V9, nm.M(6.0f) + this.U9.getHeight());
            nd2 nd2Var2 = this.Q6;
            RectF rectF = nd2Var2.e;
            Matrix matrix = nd2Var2.j;
            canvas.getMatrix(matrix);
            matrix.mapRect(rectF);
        }
    }

    public final void p4() {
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
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        od2 od2Var;
        ArrayList arrayList;
        hd2 hd2Var = this.rb;
        int i2 = 0;
        if (hd2Var != null && hd2Var.g2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                F0(false);
                return true;
            } else if (this.W5.D == 16) {
                this.rb.b2(this, this.Y3, this.Z3);
                return true;
            } else {
                E0();
                return true;
            }
        }
        if (i == 2131296267) {
            G0();
        } else if (i == 2131296264) {
            hd2 hd2Var2 = this.rb;
            if (hd2Var2 != null) {
                if (this.W5.D == 16) {
                    hd2Var2.z(this, 0.0f, 0.0f);
                } else {
                    hd2Var2.b2(this, this.Y3, this.Z3);
                }
            }
        } else {
            if (i == 2131296265) {
                hd2 hd2Var3 = this.rb;
                if (hd2Var3 != null) {
                    tub tubVar = this.Ta;
                    if (tubVar != null) {
                        od2Var = this;
                        hd2Var3.c0(od2Var, tubVar, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                    } else {
                        od2Var = this;
                        qzc qzcVar = od2Var.Ra;
                        if (qzcVar != null) {
                            hd2Var3.W1(od2Var, qzcVar, od2Var.k1, od2Var.l1);
                        } else if (od2Var.Ua != null) {
                            hd2Var3.Y0(od2Var);
                        }
                    }
                }
            } else {
                od2Var = this;
                if (i == 2131296270) {
                    hd2 hd2Var4 = od2Var.rb;
                    if (hd2Var4 != null) {
                        hd2Var4.F(od2Var);
                    }
                } else if (i == 2131296263 && od2Var.rb != null && (arrayList = od2Var.W5.C2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        ta7 ta7Var = (ta7) obj;
                        if (ta7Var.R) {
                            od2Var.rb.t1(ta7Var);
                            break;
                        }
                    }
                }
            }
            if ((!xa7.e5(od2Var.W5.k) || od2Var.W5.t4() || (od2Var.W5.V3() && MediaController.x().H(od2Var.W5))) && od2Var.L4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        od2Var = this;
        if (!xa7.e5(od2Var.W5.k)) {
        }
        return true;
    }

    public final void q0(Bitmap bitmap, boolean z) {
        boolean Y4 = xa7.Y4(this.W5.k);
        cd2 cd2Var = this.X0;
        if (Y4) {
            if (MediaController.x().H(this.W5)) {
                cd2Var.x0 = false;
                cd2Var.v0();
                return;
            }
            cd2Var.x0 = true;
            cd2Var.u0(false);
            return;
        }
        if (z) {
            xa7 xa7Var = MediaController.x().y0;
            if (xa7Var != null && xa7Var.t4()) {
                z = false;
            } else {
                z = true;
            }
        }
        cd2Var.x0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            cd2Var.c0 = null;
            cd2Var.e0 = null;
            cd2Var.f0 = null;
            cd2Var.g0 = null;
            cd2Var.d1.setShader(null);
            cd2Var.s0(bitmapDrawable);
            cd2Var.p1 = true;
            cd2Var.l1 = 0.0f;
            cd2Var.w0(cd2Var.q0);
        }
        if (z) {
            cd2Var.u0(false);
        } else {
            cd2Var.v0();
        }
    }

    public final void q1(Canvas canvas, int i) {
        int i2;
        ua7 ua7Var;
        xa7 xa7Var;
        hd2 hd2Var = this.rb;
        int i3 = 0;
        if (hd2Var != null) {
            if (!hd2Var.p1(this, 1)) {
                this.G4 = null;
                ArrayList arrayList = this.F4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.F4.size(); i4++) {
                        kd2 kd2Var = (kd2) this.F4.get(i4);
                        if (!kd2Var.a.d()) {
                            kd2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle Z = this.rb.Z(this);
                if (Z != this.G4) {
                    this.G4 = Z;
                    qh6 qh6Var = this.E4;
                    if (qh6Var != null) {
                        qh6Var.a();
                        this.E4 = null;
                    }
                    qh6 qh6Var2 = new qh6();
                    this.E4 = qh6Var2;
                    qh6Var2.D = true;
                    ad6 ad6Var = new ad6(true);
                    this.E4.m(ad6Var);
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
                    if (this.G4 != null && !K1(obj, ad6Var, this.s2, -2) && (((ua7Var = this.s3) == null || !L1(obj, ad6Var, ua7Var.f)) && (xa7Var = this.W5) != null)) {
                        L1(obj, ad6Var, xa7Var.C2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.F4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            xa7 xa7Var2 = this.W5;
            if (xa7Var2 != null && xa7Var2.b4()) {
                i2 = aje.xc;
            } else {
                i2 = aje.we;
            }
            int u0 = aje.u0(i2, this.pc);
            while (i3 < this.F4.size()) {
                kd2 kd2Var2 = (kd2) this.F4.get(i3);
                if (kd2Var2.b == i) {
                    qh6 qh6Var3 = kd2Var2.a;
                    qh6Var3.h(aje.q1(0.85f, u0), aje.q1(2.0f, u0), aje.q1(3.5f, u0), aje.q1(6.0f, u0));
                    qh6Var3.draw(canvas);
                    invalidate();
                    if (qh6Var3.c()) {
                        this.F4.remove(i3);
                        i3--;
                    }
                }
                i3++;
            }
        }
    }

    public final boolean q2() {
        wie wieVar = this.pc;
        if (wieVar != null) {
            return wieVar.g();
        }
        return aje.X.e();
    }

    public final ad6 q3() {
        ad6 ad6Var;
        ArrayList arrayList = this.C4;
        if (!arrayList.isEmpty()) {
            ad6Var = (ad6) arrayList.get(0);
            arrayList.remove(0);
        } else {
            ad6Var = new ad6(true);
        }
        ad6Var.reset();
        this.D4.add(ad6Var);
        return ad6Var;
    }

    public final void q4() {
        xa7 xa7Var;
        int i;
        float f;
        int compactAvatarColumnDp;
        float f2;
        int i2;
        if (!this.W5.d6()) {
            return;
        }
        jd9 jd9Var = this.R;
        if (!jd9Var.p) {
            oa7 oa7Var = this.O;
            if (oa7Var != null) {
                int i3 = oa7Var.l;
                if ((i3 & 8) == 0 || (i3 & 1) == 0) {
                    return;
                }
            }
            xa7 xa7Var2 = this.W5;
            int i4 = 0;
            if (xa7Var2.D != 19 && !xa7Var2.R2() && !this.W5.X2()) {
                float f3 = 11.0f;
                if (this.W5.b4()) {
                    jd9Var.b = nm.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Xb) {
                    int M = nm.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.M) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    int M2 = nm.M(nm.Y1(getVideoTranscriptionProgress(), 0, i2)) + M;
                    jd9Var.b = M2;
                    jd9Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * nm.M(9.0f)));
                } else {
                    int M3 = nm.M((this.I6 || !this.M) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    jd9Var.b = M3;
                    if (this.I6) {
                        jd9Var.b = M3 - nm.M(9.0f);
                    }
                }
            } else if (this.W5.b4()) {
                jd9Var.b = (getMeasuredWidth() - jd9Var.o) - nm.M(16.0f);
            } else {
                jd9Var.b = getCurrentBackgroundLeft();
            }
            if (C2()) {
                float compactLeft = getCompactLeft();
                if (B2()) {
                    f2 = this.ye;
                } else if (this.N != null && this.O != null) {
                    f2 = getLeft();
                } else {
                    f2 = 0.0f;
                }
                jd9Var.b = (int) (compactLeft - f2);
            }
            if (!this.W5.b4() && this.O != null && !C2()) {
                float f4 = jd9Var.b;
                if (o3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                jd9Var.b = (int) (f4 - (nm.M(64 - compactAvatarColumnDp) * this.h7));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - nm.M(10 - getCompactReactionsTrimDp())) - jd9Var.m;
            jd9Var.c = backgroundDrawableBottom;
            if (this.F7) {
                if (C2()) {
                    i4 = getCommentButtonHeight();
                } else {
                    if (this.W5.D == 29 && m2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i4 = nm.M(f);
                }
            }
            int i5 = backgroundDrawableBottom - i4;
            jd9Var.c = i5;
            if (this.k7 && (!this.N9 || !this.U1 || this.P1 != 3)) {
                jd9Var.c = i5 - nm.M(16.0f);
            }
            if (this.W5.D != 9 && !c3() && this.s3 != null && (((i = (xa7Var = this.W5).D) != 2 && i != 17 && (!xa7Var.a4() || !this.N9 || this.R1)) || ((this.O != null && this.N != null) || this.W5.D == 29))) {
                jd9Var.c -= nm.M(14.0f);
            }
            jd9Var.c += jd9Var.k;
            if (C2()) {
                jd9Var.c -= nm.M(4.0f);
            }
        }
    }

    public final void r1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.r1(android.graphics.Canvas):void");
    }

    public final boolean r2() {
        xa7 xa7Var = this.W5;
        if ((xa7Var != null && xa7Var.C2()) || this.S5) {
            return true;
        }
        return false;
    }

    public final x97 r3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        x97 x97Var = (x97) g2(str);
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.b4() && c3()) {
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
            wie wieVar = this.pc;
            int i5 = wyf.c[0];
            if (wieVar != null) {
                i2 = wieVar.j(i5);
            } else {
                i2 = aje.dm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (wieVar != null) {
                    o = wieVar.a();
                } else {
                    o = aje.I.o();
                }
                int b = wyf.b(wieVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int s = aje.s(i3, b);
                if (r1 != 0) {
                    s = aje.s(s, aje.u0(aje.Mc, wieVar));
                }
                valueOf = Integer.valueOf(s);
            }
            if (valueOf != null) {
                x97[] x97VarArr = this.Bc;
                if (x97VarArr == null) {
                    x97VarArr = new x97[4];
                    this.Bc = x97VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (x97VarArr[i6] == null) {
                    x97VarArr[i6] = new x97(i, true, r1, this.pc);
                }
                x97 x97Var2 = this.Bc[i6];
                x97Var2.w = valueOf;
                return x97Var2;
            }
        }
        return x97Var;
    }

    public final yw9 r4() {
        xx9 roundVideoTimeline;
        long j;
        int i;
        ry ryVar;
        if (!this.Xb || (roundVideoTimeline = getRoundVideoTimeline()) == null) {
            return null;
        }
        if (this.ea == null) {
            this.ea = new yw9();
        }
        if (MediaController.x().H(this.W5) && (ryVar = MediaController.x().P0) != null && ryVar.d && (!this.W5.g5() || this.Lb.c >= 1.0f)) {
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
        this.ea.f(roundVideoTimeline, Math.max(0L, j));
        return this.ea;
    }

    @Override
    public final void requestLayout() {
        if (this.F0) {
            return;
        }
        super.requestLayout();
    }

    public final int s0(xa7 xa7Var, ra7 ra7Var, boolean z) {
        ra7 ra7Var2 = ra7Var;
        cd2 cd2Var = this.X0;
        cd2Var.s0 = true;
        cd2 cd2Var2 = this.I7;
        cd2Var2.s0 = true;
        ImageReceiver imageReceiver = this.b8;
        imageReceiver.s0 = true;
        ImageReceiver imageReceiver2 = this.N7;
        imageReceiver2.s0 = true;
        int i = 0;
        if (ra7Var2 != null) {
            ArrayList arrayList = ra7Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != ra7Var2.f.size()) {
                    ra7Var2.a();
                }
                this.ie = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    xa7 xa7Var2 = (xa7) arrayList.get(i);
                    oa7 e = ra7Var2.e(xa7Var2);
                    if (e != null && (e.l & 1) != 0) {
                        L3(xa7Var2, ra7Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.v3)) {
                            j4();
                            this.ie = (int) (i2 + this.z3);
                            this.je = this.s3;
                        }
                        i2 = this.y0 + this.A0 + i2;
                    }
                    i++;
                    ra7Var2 = ra7Var;
                }
                return i2;
            }
        }
        L3(xa7Var, ra7Var, false, false, false, false);
        cd2Var.s0 = false;
        cd2Var2.s0 = false;
        imageReceiver.s0 = false;
        imageReceiver2.s0 = false;
        j4();
        return this.y0 + this.A0;
    }

    public void s1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Xb;
        float f2 = 1.0f;
        jd9 jd9Var = this.R;
        if (z2) {
            jd9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.b5 && u2()) {
            if (jd9Var.a > 0.0f) {
                Q3();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (jd9Var.a > 0.0f ? 1 : (jd9Var.a == 0.0f ? 0 : -1));
            vd2 vd2Var = this.Hb;
            if (i <= 0 && vd2Var.x0 && this.O == null && !this.Xb) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + vd2Var.j0);
                jd9Var.A = 0.0f;
                jd9Var.B = false;
                if (vd2Var.h) {
                    f2 = vd2Var.N1;
                }
                jd9Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                jd9Var.A = 0.0f;
                jd9Var.B = false;
                if (vd2Var.h) {
                    f2 = vd2Var.N1;
                }
                jd9Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final boolean s2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.s2():boolean");
    }

    public final void s3() {
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.C2 != null) {
            for (int i = 0; i < this.W5.C2.size(); i++) {
                ta7 ta7Var = (ta7) this.W5.C2.get(i);
                wu9 wu9Var = ta7Var.W;
                if (wu9Var != null) {
                    wu9Var.setCallback(this);
                    ta7Var.W.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.s3 != null) {
            for (int i2 = 0; i2 < this.s3.f.size(); i2++) {
                ta7 ta7Var2 = (ta7) this.s3.f.get(i2);
                wu9 wu9Var2 = ta7Var2.W;
                if (wu9Var2 != null) {
                    wu9Var2.setCallback(this);
                    ta7Var2.W.setState(StateSet.NOTHING);
                }
            }
        }
        if (C2()) {
            invalidate();
        }
    }

    public final void s4(xa7 xa7Var) {
        String str;
        CharSequence concat;
        int i;
        if (xa7Var != null && xa7Var.B5()) {
            int i2 = 0;
            if (!xa7Var.x4()) {
                concat = null;
            } else {
                TLRPC.Message message = xa7Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (xa7Var.d3 == null) {
                        xa7Var.d3 = new SpannableString("v");
                        so2 so2Var = new so2(2131231993, 0);
                        so2Var.r = -nm.M(3.0f);
                        so2Var.I = nm.M(13.0f);
                        SpannableString spannableString = xa7Var.d3;
                        spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(xa7Var.d3, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(xa7Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = mq1.o(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (xa7Var.e3 == null) {
                        xa7Var.e3 = new SpannableString("p");
                        so2 so2Var2 = new so2(2131232580, 0);
                        so2Var2.r = nm.M(1.0f);
                        so2Var2.I = nm.M(13.0f);
                        SpannableString spannableString2 = xa7Var.e3;
                        spannableString2.setSpan(so2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(xa7Var.e3, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(aje.w2.measureText((String) charSequence));
                    this.I3 = ceil;
                    this.D3 = new StaticLayout(TextUtils.ellipsize(charSequence, aje.w2, ceil, TextUtils.TruncateAt.END), aje.w2, this.I3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = aje.x2;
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
        oa7 oa7Var = this.O;
        if ((oa7Var != null && (oa7Var.c != 0 || oa7Var.a != 0)) || ((this.x && !xa7.e5(this.W5.k)) || this.Y7 == null || this.Z7 == null)) {
            oa7 oa7Var2 = this.O;
            if (oa7Var2 != null) {
                int i = oa7Var2.l;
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
            w4();
        }
    }

    public void setAvatar(xa7 xa7Var) {
        if (xa7Var != null) {
            if (!this.M6 && !o2() && !n2()) {
                this.Ka = null;
                return;
            }
            Drawable drawable = xa7Var.n2;
            cd2 cd2Var = this.I7;
            if (drawable != null) {
                cd2Var.e0(drawable);
                return;
            }
            qzc qzcVar = this.Ia;
            sd0 sd0Var = this.J7;
            if (qzcVar != null) {
                TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
                if (userProfilePhoto != null) {
                    this.Ka = userProfilePhoto.photo_small;
                } else {
                    this.Ka = null;
                }
                sd0Var.p(qzcVar);
                cd2Var.T(this.Ia, sd0Var, null, crh.e(360928), 1, false);
                return;
            }
            tub tubVar = this.Ja;
            if (tubVar != null) {
                TLRPC.ChatPhoto chatPhoto = tubVar.photo;
                if (chatPhoto != null) {
                    this.Ka = chatPhoto.photo_small;
                } else {
                    this.Ka = null;
                }
                if (tubVar.signature_profiles && xa7.E0(xa7Var.k) != 1271266957) {
                    long n = fj3.n(xa7Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = xa7Var.K1;
                    if (i >= 0) {
                        qzc b2 = gj7.w1(i2).b2(Long.valueOf(n));
                        sd0Var.p(b2);
                        cd2Var.S(b2, sd0Var, null);
                        return;
                    }
                    tub O0 = gj7.w1(i2).O0(Long.valueOf(-n));
                    sd0Var.o(O0);
                    cd2Var.S(O0, sd0Var, null);
                    return;
                }
                sd0Var.o(this.Ja);
                cd2Var.S(this.Ja, sd0Var, null);
            } else if (xa7Var.D4()) {
                TLRPC.Photo photo = xa7Var.V0;
                if (photo != null) {
                    cd2Var.b0(yt5.i(og4.y(photo.sizes, nm.M(50.0f), false, null, true), xa7Var.V0), "50_50", sd0Var, null, null, 0);
                }
            } else {
                this.Ka = null;
                sd0Var.j(xa7Var.d1(), null, null, null);
                cd2Var.b0(null, null, sd0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.setBackgroundTopY(boolean):void");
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

    public void setDelegate(hd2 hd2Var) {
        this.rb = hd2Var;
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
            p4();
            if (this.I4) {
                this.K4.o = K2();
            } else {
                this.J4.p = K2();
            }
            invalidate();
            if (getParent() != null) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setImageCoords(RectF rectF) {
        K3(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public void setInstantButtonPressed(boolean z) {
        l61 l61Var = this.K2;
        if (l61Var == null) {
            l61Var = new l61(this);
            this.K2 = l61Var;
        }
        this.J2 = z;
        l61Var.c(z);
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

    public void setMessageObjectInternal(defpackage.xa7 r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.setMessageObjectInternal(xa7):void");
    }

    public void setOverrideInvalidate(Runnable runnable) {
        this.nd = runnable;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        p4();
        if (this.I4) {
            this.K4.o = K2();
        } else {
            this.J4.p = K2();
        }
        invalidate();
    }

    public void setResourcesProvider(wie wieVar) {
        this.pc = wieVar;
        this.Q.b = wieVar;
        RadialProgress2 radialProgress2 = this.T0;
        if (radialProgress2 != null) {
            radialProgress2.F = wieVar;
        }
        RadialProgress2 radialProgress22 = this.U0;
        if (radialProgress22 != null) {
            radialProgress22.F = wieVar;
        }
        qw9 qw9Var = this.j3;
        if (qw9Var != null) {
            qw9Var.n = wieVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.ne = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        rh4.b(this, z);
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
            z2();
            invalidate();
        }
    }

    public void setSlidingOffset(float f) {
        if (this.ke != f) {
            this.ke = f;
            w4();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.sc;
            if (i >= arrayList.size()) {
                break;
            }
            ((pxa) arrayList.get(i)).invalidateSelf();
            i++;
        }
        ua7 ua7Var = this.s3;
        if (ua7Var != null && ua7Var.f != null) {
            for (int i2 = 0; i2 < this.s3.f.size(); i2++) {
                ta7 ta7Var = (ta7) this.s3.f.get(i2);
                for (int i3 = 0; i3 < ta7Var.y.size(); i3++) {
                    ((pxa) ta7Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            for (int i4 = 0; i4 < getMessageObject().C2.size(); i4++) {
                ta7 ta7Var2 = (ta7) getMessageObject().C2.get(i4);
                for (int i5 = 0; i5 < ta7Var2.y.size(); i5++) {
                    ((pxa) ta7Var2.y.get(i5)).invalidateSelf();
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

    public final void t0(od2 od2Var) {
        if (od2Var == null) {
            return;
        }
        od2Var.l6 = this.l6;
        od2Var.y6 = this.y6;
        od2Var.n6 = this.n6;
        od2Var.o6 = this.o6;
        od2Var.p6 = this.p6;
        od2Var.q6 = this.q6;
        od2Var.r6 = this.r6;
        od2Var.s6 = this.s6;
        od2Var.t6 = this.t6;
        od2Var.u6 = this.u6;
        od2Var.v6 = this.v6;
        od2Var.w6 = this.w6;
        od2Var.z6 = this.z6;
        od2Var.A6 = this.A6;
        od2Var.B6 = this.B6;
        od2Var.e7 = this.e7;
        od2Var.f7 = this.f7;
        od2Var.g7 = this.g7;
        od2Var.h7 = this.h7;
        od2Var.i7 = this.i7;
    }

    public final boolean t1(Canvas canvas) {
        boolean z = this.Xb;
        float f = 1.0f;
        jd9 jd9Var = this.R;
        if (z) {
            jd9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.b5 || !u2()) {
            return false;
        }
        if (jd9Var.a > 0.0f) {
            Q3();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (jd9Var.a > 0.0f ? 1 : (jd9Var.a == 0.0f ? 0 : -1));
        vd2 vd2Var = this.Hb;
        if (i <= 0 && vd2Var.x0 && this.O == null && !this.Xb) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + vd2Var.j0);
            if (vd2Var.h) {
                f = vd2Var.N1;
            }
            jd9Var.e(canvas, f);
            canvas.restore();
        } else {
            if (vd2Var.h) {
                f = vd2Var.N1;
            }
            jd9Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final boolean t2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.t2():boolean");
    }

    public final void t3() {
        id2 id2Var = this.Wc;
        if (id2Var != null) {
            wu9 wu9Var = id2Var.s;
            if (wu9Var != null) {
                wu9Var.setState(StateSet.NOTHING);
            }
            this.Wc.e.c(false);
            this.Wc = null;
            invalidate();
        }
    }

    public final void t4() {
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
        int k2 = k2(this.M4);
        vd2 vd2Var = this.Hb;
        boolean z = vd2Var.x0;
        dd2 dd2Var = this.J4;
        d7a d7aVar = this.K4;
        float f2 = 10.0f;
        if (z && ((b = this.P1) == 3 || b == 7)) {
            int min = Math.min(k2, this.j7);
            int min2 = Math.min(k2, (int) ((this.j7 - vd2Var.l0) + vd2Var.m0));
            int min3 = Math.min(k2, (int) ((this.j7 - vd2Var.h0) + vd2Var.i0));
            if (this.Xb && !this.O6) {
                min3 = (int) ((getVideoTranscriptionProgress() * nm.M(8.0f)) + min3);
                min2 += nm.M(8.0f);
            }
            if (vd2Var.l0 == 0.0f && vd2Var.m0 == 0.0f) {
                min2 = min3;
            }
            if (d7aVar != null) {
                if (vd2Var.q1) {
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
                    d7aVar.h(M2, M3, i12, i13 + i9);
                } else {
                    int M4 = (min3 + i10) - ((int) (nm.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.U1) {
                        f2 = 0.0f;
                    }
                    d7aVar.h(M4 - nm.M(f2), nm.M(30.0f), (min + i10) - ((int) (nm.M(34.0f) * getUseTranscribeButtonProgress())), (min2 + i10) - ((int) (nm.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (dd2Var != null) {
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
                dd2Var.h(useTranscribeButtonProgress - nm.M(i6 + i7), nm.M(30.0f));
                return;
            }
            return;
        }
        int min4 = Math.min(k2, this.j7);
        if (d7aVar != null) {
            int i14 = i10 + min4;
            if (vd2Var.q1) {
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
                d7aVar.h(M6, M7, M8, i14 + i5);
            } else {
                int M9 = i14 - ((int) (nm.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.U1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - nm.M(f2);
                d7aVar.h(M10, nm.M(30.0f), M10, M10);
            }
        }
        if (dd2Var != null) {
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
            dd2Var.h(useTranscribeButtonProgress2 - nm.M(i2 + i3), nm.M(30.0f));
        }
    }

    public final boolean u() {
        if (this.W5.D2() && !this.W5.O0 && this.la == 0.0f && this.Y0.m() != null) {
            return false;
        }
        return true;
    }

    public final void u0(od2 od2Var) {
        oxa oxaVar;
        if (od2Var != null && (oxaVar = od2Var.pa) != null) {
            int i = (Integer) oxaVar.k.get(od2Var);
            if (i == null) {
                i = 0;
            }
            this.qa = i;
            oxa oxaVar2 = this.pa;
            if (oxaVar2 != null) {
                oxaVar2.k.put(this, i);
            }
        }
    }

    public final void u1(Canvas canvas, ft9 ft9Var, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (ft9Var != null && f > 0.0f && ft9Var.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.r0, this.x0);
            ft9Var.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final boolean u2() {
        xa7 xa7Var = this.W5;
        if (xa7Var != null && xa7Var.d6()) {
            oa7 oa7Var = this.O;
            if (oa7Var != null) {
                int i = oa7Var.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return false;
                }
            }
            this.R.getClass();
            return true;
        }
        return false;
    }

    public final void u3() {
        pd2 pd2Var = this.z2;
        if (pd2Var != null) {
            pd2Var.h = false;
        }
        l61 l61Var = this.fb;
        if (l61Var != null) {
            l61Var.c(false);
        }
        Drawable drawable = this.M2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        pd2 pd2Var2 = this.z2;
        if (pd2Var2 != null && pd2Var2.g != null) {
            for (int i = 0; i < this.z2.g.size(); i++) {
                jd2 jd2Var = (jd2) this.z2.g.get(i);
                l61 l61Var2 = jd2Var.f;
                if (l61Var2 != null) {
                    l61Var2.c(false);
                }
                wu9 wu9Var = jd2Var.g;
                if (wu9Var != null) {
                    wu9Var.setState(StateSet.NOTHING);
                }
            }
        }
    }

    public final void u4() {
        char c;
        int M;
        int extraTextX;
        int i;
        int M2;
        int i2;
        if (getDelegate() != null && getDelegate().k2() != null && getDelegate().k2().y(this.W5)) {
            dhe k2 = getDelegate().k2();
            int i3 = 0;
            if (k2.q0) {
                c = 2;
            } else if (k2.s0) {
                c = 3;
            } else if (k2.u0) {
                c = 4;
            } else if (m2()) {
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
                getDelegate().k2().b0(nm.M(10.0f) + i2 + this.d2, this.b2);
            } else if (c == 1) {
                j4();
                getDelegate().k2().b0((int) this.y3, (int) this.z3);
            } else if (c == 3) {
                ra7 ra7Var = this.N;
                if (ra7Var != null && !ra7Var.i) {
                    i = (int) this.y3;
                } else {
                    float f = 12.0f;
                    if (this.W5.b4()) {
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
                int M3 = ((int) (i + this.Hb.h0)) - nm.M(1.33f);
                int i6 = this.u0;
                j4();
                dhe k22 = getDelegate().k2();
                int M4 = nm.M(10.0f) + M3;
                qd2 qd2Var = this.v0;
                if (qd2Var != null) {
                    i3 = qd2Var.o;
                }
                k22.b0(M4 - i3, nm.M(22.0f) + i6);
            } else {
                getDelegate().k2().b0(this.r0, this.x0);
            }
        }
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.v():void");
    }

    public final void v0(od2 od2Var) {
        od2Var.U3(this.ad, this.cd, this.dd, this.ed, this.fd, this.O0, this.P0, this.Cb, this.Db, this.bd);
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
        cd2 cd2Var;
        float f12;
        Path path;
        iii iiiVar;
        if (this.Yb) {
            f = nm.M(4.0f);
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
            f2 = nm.H.getInterpolation(this.ac);
        } else {
            f2 = this.ac;
        }
        vd2 vd2Var = this.Hb;
        if (vd2Var.n2) {
            boolean z3 = this.Yb;
            float f19 = vd2Var.N1;
            if (!z3) {
                f19 = 1.0f - f19;
            }
            f = nm.M(4.0f) * f19;
        }
        float M = (nm.M(16.0f) * f2) + f;
        yw9 r4 = r4();
        float O = nm.O(1.5f) + M;
        int i = (this.ac > 0.0f ? 1 : (this.ac == 0.0f ? 0 : -1));
        cd2 cd2Var2 = this.X0;
        if (i > 0) {
            float f20 = cd2Var2.Q0;
            float f21 = f20 / 2.0f;
            if (r4 != null) {
                c2 = 1;
                path = r4.e(cd2Var2.O0, cd2Var2.P0, f20);
            } else {
                c2 = 1;
                path = null;
            }
            iii iiiVar2 = aje.mm;
            if (iiiVar2 == null) {
                ?? obj = new Object();
                f4 = 1.5f;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, ro2.p(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                obj.b = radialGradient;
                Paint paint = new Paint();
                obj.c = paint;
                c = 0;
                obj.d = new Matrix();
                paint.setShader(radialGradient);
                aje.mm = obj;
                iiiVar = obj;
            } else {
                c = 0;
                f4 = 1.5f;
                iiiVar = iiiVar2;
            }
            float q = cd2Var2.q();
            float r = cd2Var2.r();
            float f22 = this.ac;
            f5 = 0.10666667f;
            Paint paint2 = (Paint) iiiVar.c;
            f7 = 2.0f;
            Matrix matrix = (Matrix) iiiVar.d;
            f3 = 0.0f;
            f6 = 1.0f;
            int i2 = ((int) q) + (((int) r) << 12) + (((int) f21) << 24);
            if (i2 != iiiVar.a) {
                iiiVar.a = i2;
                matrix.reset();
                float f23 = f21 / 100.0f;
                matrix.setTranslate(q, r);
                matrix.preScale(f23, f23);
                ((RadialGradient) iiiVar.b).setLocalMatrix(matrix);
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
        float O2 = nm.O(f4) + cd2Var2.O0 + M;
        float O3 = nm.O(f4) + cd2Var2.P0 + M;
        float v = (cd2Var2.v() - nm.O(f4)) - M;
        float w = (cd2Var2.w() - nm.O(f4)) - M;
        RectF rectF = this.i4;
        rectF.set(O2, O3, v, w);
        if (this.Zb == f6 && (this.U1 || getVideoTranscriptionProgress() <= f3)) {
            alpha = -1;
        } else {
            alpha = aje.e2.getAlpha();
            Paint paint3 = aje.e2;
            float f24 = this.Zb;
            if (!this.U1) {
                f8 = f6 - getVideoTranscriptionProgress();
            } else {
                f8 = f6;
            }
            paint3.setAlpha((int) (f24 * f8 * alpha));
        }
        jaf jafVar = this.nc;
        if (jafVar != null && jafVar.j) {
            float f25 = cd2Var2.O0;
            float f26 = cd2Var2.P0;
            jafVar.setBounds((int) f25, (int) f26, (int) (f25 + cd2Var2.Q0), (int) (f26 + cd2Var2.R0));
            this.nc.draw(canvas);
        }
        int alpha2 = aje.e2.getAlpha();
        float strokeWidth = aje.e2.getStrokeWidth();
        if (this.Zb == f6) {
            f9 = this.W5.b0;
        } else {
            f9 = this.jc;
        }
        if (f2 > f3) {
            float width = rectF.width() / f7;
            aje.e2.setStrokeWidth((0.5f * strokeWidth * this.ac) + strokeWidth);
            aje.e2.setAlpha((int) (alpha2 * this.ac * 0.3f));
            if (r4 != null) {
                float f27 = cd2Var2.O0;
                float f28 = cd2Var2.P0;
                float f29 = cd2Var2.Q0;
                xw9 xw9Var = r4.k;
                cd2Var = cd2Var2;
                xw9Var.a(r4.a.a, f27, f28, f29, O);
                canvas.drawPath(xw9Var.a, aje.e2);
            } else {
                cd2Var = cd2Var2;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, aje.e2);
            }
            aje.e2.setAlpha(alpha2);
            if (r4 != null) {
                xw9 xw9Var2 = r4.k;
                xw9Var2.a(r4.a.a, cd2Var.O0, cd2Var.P0, cd2Var.Q0, O);
                f10 = O;
                float[] fArr = xw9Var2.b;
                float floor = (f9 - ((float) Math.floor(f9))) * 512.0f;
                int i3 = (int) floor;
                float f30 = floor - i3;
                int i4 = (i3 + 384) % 512;
                int i5 = i4 << 1;
                float f31 = fArr[i5];
                int i6 = ((i4 + 1) % 512) << 1;
                float z4 = rh4.z(fArr[i6], f31, f30, f31);
                float[] fArr2 = this.ga;
                fArr2[c] = z4;
                float f32 = fArr[i5 + 1];
                float z5 = rh4.z(fArr[i6 + 1], f32, f30, f32);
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
            aje.g2.setColor(-1);
            Paint paint4 = aje.g2;
            float f33 = f6;
            float min = Math.min(f33, f2) * 255.0f;
            if (!this.U1) {
                f12 = f33 - getVideoTranscriptionProgress();
            } else {
                f12 = 1.0f;
            }
            paint4.setAlpha((int) (min * f12));
            canvas.drawCircle(this.ec, this.fc, (nm.M(3.0f) * this.bc) + (nm.M(5.0f) * f2) + nm.M(3.0f), aje.g2);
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
                alpha = aje.e2.getAlpha();
            }
            float f36 = alpha2;
            aje.e2.setAlpha((int) ((1.0f - this.ic) * f36));
            w1(canvas, r4, f10, f9);
            aje.e2.setAlpha((int) (f36 * this.ic));
            w1(canvas, r4, f10, this.hc);
        } else {
            w1(canvas, r4, f10, f9);
        }
        if (alpha != -1) {
            aje.e2.setAlpha(alpha);
        }
        aje.e2.setStrokeWidth(strokeWidth);
    }

    public final boolean v2() {
        int selectionOverlayColor = getSelectionOverlayColor();
        if (selectionOverlayColor != 0 && selectionOverlayColor != -65536) {
            return true;
        }
        return false;
    }

    public final void v3(int i) {
        hd6 hd6Var;
        hd6 hd6Var2 = this.A4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < hd6Var2.a; i2++) {
                if (((Pair) ((ArrayList) hd6Var2.e).get(i2)).second == valueOf) {
                    hd6Var2.k(i2);
                }
            }
        } else {
            hd6Var2.e(true);
        }
        qd2 qd2Var = this.v0;
        if (qd2Var != null && (hd6Var = qd2Var.i) != null) {
            hd6Var.e(true);
        }
        this.w4 = null;
        qd2 qd2Var2 = this.v0;
        if (qd2Var2 != null) {
            qd2Var2.j = null;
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

    public final void v4(int i, int i2) {
        ArrayList arrayList;
        ua7 ua7Var = this.s3;
        vd2 vd2Var = this.Hb;
        if (ua7Var != null && (arrayList = ua7Var.f) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ta7 ta7Var = (ta7) obj;
                ArrayList arrayList2 = ta7Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((pxa) obj2).i((i - ta7Var.r(this.s3.f, vd2Var)) - this.y3, getWidth(), (i2 - ta7Var.r(this.s3.f, vd2Var)) - this.z3);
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
                ((pxa) obj3).i(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            ArrayList arrayList4 = getMessageObject().C2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                ta7 ta7Var2 = (ta7) obj4;
                ArrayList arrayList5 = ta7Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((pxa) obj5).i((i - ta7Var2.r(getMessageObject().C2, vd2Var)) - this.x0, getWidth(), (i2 - ta7Var2.r(getMessageObject().C2, vd2Var)) - this.x0);
                }
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        wu9 wu9Var;
        wp8 wp8Var;
        ip8 ip8Var;
        id2 id2Var;
        id2 id2Var2;
        id2 id2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.M2;
            if (drawable != drawableArr[0] && drawable != this.E3 && drawable != drawableArr[1]) {
                rd2 rd2Var = this.b1;
                if (rd2Var != null) {
                    wu9Var = rd2Var.x;
                } else {
                    wu9Var = null;
                }
                if (drawable == wu9Var || drawable == this.b3 || drawable == this.jb || ((drawable != null && (((id2Var = this.Oc) != null && drawable == id2Var.s) || (((id2Var2 = this.Pc) != null && drawable == id2Var2.s) || ((id2Var3 = this.yd) != null && drawable == id2Var3.s)))) || ((this.R != null && (drawable instanceof uo)) || (drawable instanceof qh6)))) {
                    return true;
                }
                ud2 ud2Var = this.A2;
                if (ud2Var == null || (ip8Var = ud2Var.l) == null || (drawable != ip8Var && drawable != ip8Var.a)) {
                    ArrayList arrayList = this.W4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        md2 md2Var = (md2) obj;
                        if (md2Var.w != drawable && ((wp8Var = md2Var.x) == null || (drawable != wp8Var && drawable != wp8Var.a && drawable != wp8Var.b))) {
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
                    this.t7[i] = new sd0((wie) null);
                    this.t7[i].s(nm.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void w1(Canvas canvas, yw9 yw9Var, float f, float f2) {
        if (yw9Var == null) {
            Paint paint = aje.e2;
            canvas.drawArc(this.i4, -90.0f, f2 * 360.0f, false, paint);
            return;
        }
        Path path = this.fa;
        if (path == null) {
            path = new Path();
            this.fa = path;
        }
        Path path2 = path;
        cd2 cd2Var = this.X0;
        yw9Var.h(cd2Var.O0, cd2Var.P0, cd2Var.Q0, f, f2, path2);
        canvas.drawPath(this.fa, aje.e2);
    }

    public final boolean w2() {
        ArrayList arrayList;
        ua7 ua7Var = this.s3;
        if (ua7Var != null && (arrayList = ua7Var.f) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((ta7) obj).y.isEmpty()) {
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
                if (!((ta7) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void w3() {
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

    public void w4() {
        int compactAvatarColumnDp;
        xa7 xa7Var = this.W5;
        if (xa7Var == null) {
            return;
        }
        float f = this.ke + this.le;
        if (!xa7Var.b4() || this.W5.E2) {
            f += this.u1;
        }
        if (C2()) {
            f += getCompactSideMenuShift();
        } else if (this.f7 && !this.W5.b4() && this.O != null) {
            if (o3()) {
                compactAvatarColumnDp = 48;
            } else {
                compactAvatarColumnDp = getCompactAvatarColumnDp();
            }
            f += nm.M(71 - compactAvatarColumnDp) * this.h7;
        }
        setTranslationX(f);
    }

    public final void x(int i, int i2, int i3) {
        int p1;
        boolean z;
        int i4;
        boolean z2;
        ft9 ft9Var;
        boolean z3;
        if (this.W5.D4()) {
            this.j7 = nm.M(31.0f) + i3;
        } else if (z4()) {
            this.j7 = nm.M(31.0f) + i3;
        } else {
            jd9 jd9Var = this.R;
            if (!jd9Var.p) {
                p1 = jd9Var.r;
            } else {
                p1 = this.W5.p1();
            }
            boolean z4 = false;
            if (!jd9Var.p) {
                if (i - p1 >= i2 && !this.W5.x2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.X1) {
                    this.y0 = nm.M(14.0f) + this.y0;
                }
            } else if ((this.y1 || ((!this.U1 || this.W5.D4()) && !p2() && !this.V1 && !this.W1 && !this.X1)) && i - p1 >= i2 && !this.W5.x2) {
                z = false;
            } else {
                z = true;
            }
            if (this.W5.T4()) {
                z = true;
            }
            if (jd9Var.p && (ft9Var = this.W5.z2) != null) {
                ArrayList arrayList = ft9Var.h;
                ArrayList arrayList2 = ft9Var.g;
                if (!arrayList2.isEmpty() && !ft9Var.d && !ft9Var.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((yr9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((bs9) h50.g(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            xa7 xa7Var = this.W5;
            if ((xa7Var.G2 && jd9Var.p) || ((xa7Var.K2 && jd9Var.p) || xa7Var.I3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (jd9Var.p && c3() && !TextUtils.isEmpty(this.W5.z) && !this.z1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!H2() && (!n2() || !this.H || E2())) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.y0 = nm.M(i4) + this.y0;
                    this.k7 = true;
                }
                int M = nm.M(31.0f) + Math.max(i3, p1);
                this.j7 = M;
                boolean b4 = this.W5.b4();
                int i6 = this.V9;
                if (b4) {
                    i6 += nm.M(17.0f);
                }
                this.j7 = ss6.e(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - p1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.j7 = nm.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.j7 = nm.M(31.0f) + Math.max(i3, p1 + i2);
                }
            }
            if (C2()) {
                this.j7 = nm.M(31.0f) + i;
            }
        }
    }

    public final int x0(int i, xa7 xa7Var) {
        TLRPC.Document I0;
        j2d j2dVar;
        boolean z;
        int i2;
        vc2 vc2Var;
        vc2 vc2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = xa7Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            I0 = messageMedia.document;
            this.Q1 = I0;
        } else if (xa7Var.D == 0) {
            TLRPC.MessageMedia s1 = xa7.s1(xa7Var.k);
            if (s1 == null) {
                j2dVar = null;
            } else {
                j2dVar = s1.webpage;
            }
            if (j2dVar == null) {
                I0 = null;
            } else {
                I0 = j2dVar.document;
            }
            this.Q1 = I0;
        } else {
            I0 = xa7Var.I0();
            this.Q1 = I0;
        }
        int i4 = 0;
        if (I0 != null) {
            double d = 0.0d;
            if (xa7.d5(I0)) {
                I1();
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
                Typeface typeface = nm.a;
                aje.H2.measureText("00:00");
                this.d7 = i3 - nm.M(18.0f);
                l3(xa7Var);
                int M = nm.M(174.0f) + this.V9;
                if (!this.U1) {
                    this.j7 = Math.min(i3, M + ((int) Math.ceil(aje.H2.measureText(nm.h0((int) d, true, false)))));
                }
                this.K4.m = xa7Var;
                return 0;
            } else if (xa7.X4(this.Q1)) {
                this.P1 = (byte) 4;
                if (!xa7Var.B5()) {
                    o4();
                    String j0 = nm.j0(this.Q1.size, false, false);
                    this.l3 = (int) Math.ceil(aje.w2.measureText(j0));
                    this.k3 = new StaticLayout(j0, aje.w2, this.l3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (xa7.W3(this.Q1)) {
                I1();
                this.P1 = (byte) 5;
                int M2 = i3 - nm.M(92.0f);
                if (M2 < 0) {
                    M2 = nm.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(xa7Var.D1(true).replace('\n', ' '), aje.I2, i6 - nm.M(12.0f), truncateAt);
                vc2 vc2Var3 = this.Q4;
                TextPaint textPaint = aje.I2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                vc2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.Q4.d.getLineCount() > 0) {
                    this.Q4.e = -((int) Math.ceil(vc2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.Q4.d.getLineWidth(0);
                    if (nm.M(104.0f) + lineWidth > this.j7) {
                        this.j7 = nm.M(104.0f) + lineWidth;
                    }
                }
                this.Q4.f = new StaticLayout(TextUtils.ellipsize(xa7Var.B1(true).replace('\n', ' '), aje.J2, i6, truncateAt), aje.J2, i6, alignment, 1.0f, 0.0f, false);
                if (this.Q4.f.getLineCount() > 0) {
                    this.Q4.g = -((int) Math.ceil(vc2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.Q4.f.getLineWidth(0);
                    if (nm.M(104.0f) + lineWidth2 > this.j7) {
                        this.j7 = nm.M(104.0f) + lineWidth2;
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
                int ceil = (int) Math.ceil(aje.H2.measureText(nm.l0(i7, i7)));
                this.d7 = this.j7 - nm.M(28.0f);
                return ceil;
            } else if (xa7.F3(this.Q1, xa7Var.K2())) {
                this.P1 = (byte) 2;
                if (!xa7Var.B5()) {
                    String M0 = ki6.M0(2131753924, "AttachGif");
                    this.I3 = (int) Math.ceil(aje.w2.measureText(M0));
                    TextPaint textPaint2 = aje.w2;
                    int i8 = this.I3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.D3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = nm.j0(this.Q1.size, false, false);
                    this.l3 = (int) Math.ceil(aje.w2.measureText(j02));
                    this.k3 = new StaticLayout(j02, aje.w2, this.l3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.Q1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.Q1.mime_type.toLowerCase().startsWith("video/mp4"))) || xa7.j3(this.Q1)) {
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
                String D = og4.D(this.Q1);
                if (D.length() == 0) {
                    D = ki6.M0(2131753928, "AttachDocument");
                }
                StaticLayout c = t8b.c(D, aje.A2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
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
                int min = Math.min(i9 - nm.M(30.0f), (int) Math.ceil(aje.w2.measureText("000.0 mm / ".concat(nm.j0(this.Q1.size, false, false)))));
                this.I3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(nm.j0(this.Q1.size, false, false) + " " + og4.C(this.Q1), aje.w2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.I3 < 0) {
                        this.I3 = nm.M(10.0f);
                    }
                    this.D3 = new StaticLayout(ellipsize2, aje.w2, this.I3 + nm.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                if (this.R1) {
                    this.k4 = og4.y(xa7Var.p0, 320, false, null, false);
                    this.l4 = og4.y(xa7Var.p0, 40, false, null, false);
                    if (this.W5.K3() || (au3.q(this.g6).l() & 1) == 0) {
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
                        cd2 cd2Var = this.X0;
                        cd2Var.J0 = true;
                        cd2Var.K0 = true;
                    }
                    this.n4 = "86_86_b";
                    this.X0.X(yt5.f(photoSize, xa7Var.n0), "86_86", yt5.f(this.l4, xa7Var.n0), this.n4, this.m4, 0L, null, xa7Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void x1(Canvas canvas, Integer num, float f, boolean z) {
        oa7 oa7Var = this.O;
        if (oa7Var != null) {
            int i = oa7Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        jd9 jd9Var = this.R;
        jd9Var.getClass();
        jd9Var.A = f;
        jd9Var.B = z;
        jd9Var.d(canvas, this.Hb.N1, num);
    }

    public final void x2(int i, int i2, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int i3 = i2 - i;
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                break;
            }
            ta7 ta7Var = (ta7) arrayList.get(i4);
            if (i >= ta7Var.n && i < ta7Var.r) {
                this.D0 = i4;
                w3();
                try {
                    ad6 q3 = q3();
                    q3.c = true;
                    q3.d(ta7Var.e, i, 0.0f);
                    ta7Var.e.getSelectionPath(i, i2, q3);
                    q3.a();
                    float f = ta7Var.w + ta7Var.h;
                    if (i2 >= ta7Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            ta7 ta7Var2 = (ta7) arrayList.get(i5);
                            int i6 = ta7Var2.r - ta7Var2.n;
                            ad6 q32 = q3();
                            q32.c = true;
                            float f2 = f + ta7Var2.f;
                            q32.d(ta7Var2.e, 0, f2);
                            f = f2 + ta7Var2.w + ta7Var2.h;
                            ta7Var2.e.getSelectionPath(0, i2 - ta7Var2.n, q32);
                            q32.a();
                            if (i2 < (ta7Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.E0) {
                        this.E6 = true;
                        this.F6 = 2500;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                invalidate();
            } else {
                i4++;
            }
        }
        this.p3 = -1;
        this.q3 = -1;
    }

    public final void x3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        wc2 wc2Var = this.wc;
        mk4 mk4Var = this.w;
        mk4Var.r1(wc2Var);
        wc2 wc2Var2 = this.xc;
        mk4Var.r1(wc2Var2);
        xa7 xa7Var = this.W5;
        if (xa7Var != null) {
            boolean isEmpty = TextUtils.isEmpty(xa7Var.z);
            xa7 xa7Var2 = this.W5;
            if (!isEmpty) {
                charSequence = xa7Var2.z;
            } else {
                charSequence = xa7Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = gt4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    gt4[] gt4VarArr = (gt4[]) spanned.getSpans(0, spanned.length(), gt4.class);
                    for (gt4 gt4Var : gt4VarArr) {
                        if (gt4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(gt4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(gt4Var.b.date));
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
                        mk4Var.r1(wc2Var2);
                        nd8 nd8Var = new nd8(mk4Var, wc2Var2, (byte) 20);
                        ((HashMap) mk4Var.a).put(wc2Var2, nd8Var);
                        if (j8 > 0) {
                            nm.i3(nd8Var, j8);
                        } else {
                            nm.h3(nd8Var);
                        }
                    }
                }
            }
        }
    }

    public final void x4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od2.x4():void");
    }

    public final void y() {
        StaticLayout staticLayout;
        if (this.W5.D == 20 && (staticLayout = this.wa) != null) {
            cd2 cd2Var = this.X0;
            this.ua = mq1.x(cd2Var.Q0, staticLayout.getWidth(), 2.0f, this.V6);
            this.va = mq1.x(cd2Var.R0, this.wa.getHeight(), 2.0f, this.X6 + cd2Var.P0);
        }
    }

    public final void y1(pu1 pu1Var, Canvas canvas, int i, Integer num, float f) {
        oa7 oa7Var = this.O;
        if (oa7Var != null) {
            int i2 = oa7Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        jd9 jd9Var = this.R;
        jd9Var.getClass();
        jd9Var.A = f;
        jd9Var.f(pu1Var, canvas, i, num);
    }

    public final void y3(int i, int i2, String str) {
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

    public final ku9 y4() {
        if (this.W5 != null && c3()) {
            return (ku9) this.W5.z2.g.get(0);
        }
        return null;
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
                    charSequence = ki6.M0(2131747373, null);
                } else if (b == 1) {
                    charSequence = ki6.M0(2131747377, null);
                } else if (b == 29) {
                    charSequence = ki6.M0(2131747374, null);
                } else if (b == 13) {
                    charSequence = ki6.M0(2131745157, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = ki6.M0(2131747351, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = ki6.M0(2131747381, null);
                } else if (b == 10) {
                    charSequence = ki6.M0(2131747378, null);
                } else if (b == 2) {
                    charSequence = ki6.M0(2131747365, null);
                } else if (b == 3) {
                    charSequence = ki6.M0(2131747352, null);
                } else if (b == 5) {
                    charSequence = ki6.M0(2131743002, null);
                } else if (b == 6) {
                    charSequence = ki6.M0(2131747379, null);
                } else if (b == 7) {
                    charSequence = ki6.M0(2131747349, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = ki6.M0(2131742812, null);
                    } else if (b == 14) {
                        charSequence = ki6.M0(2131743004, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = ki6.M0(2131752861, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = ki6.M0(2131747354, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = ki6.M0(2131742987, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = ki6.M0(2131753301, null);
                        } else if (b == 20) {
                            charSequence = ki6.M0(2131747369, null);
                        } else if (b == 21) {
                            charSequence = ki6.M0(2131754183, null);
                        } else if (b == 23) {
                            charSequence = ki6.M0(2131747350, null);
                        } else if (b == 24) {
                            charSequence = ki6.M0(2131747372, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.De;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.g6).getCurrentTime()) {
                                    charSequence = ki6.M0(2131747366, null);
                                    z = false;
                                } else {
                                    if (this.De.sold_out) {
                                        charSequence = ki6.M0(2131747367, null);
                                    } else {
                                        charSequence = ki6.M0(2131747368, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new so2(2131231123, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = ki6.M0(2131747348, null);
                            }
                        } else if (b == 27) {
                            charSequence = ki6.M0(2131748722, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = ki6.M0(2131743003, null);
                        } else {
                            charSequence = ki6.M0(2131748835, null);
                        }
                    } else {
                        charSequence = ki6.M0(2131753571, null);
                    }
                } else {
                    k2d k2dVar = (k2d) xa7.s1(this.W5.k).webpage;
                    if (k2dVar != null && k2dVar.url.contains("voicechat=")) {
                        charSequence = ki6.M0(2131742811, null);
                    } else {
                        charSequence = ki6.M0(2131742812, null);
                    }
                }
            }
            if (this.W5.D4() && this.j7 < (measureText = (int) (aje.G2.measureText(charSequence, 0, charSequence.length()) + nm.M(75.0f)))) {
                this.j7 = measureText;
            }
            int M = this.j7 - nm.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, aje.G2, M, TextUtils.TruncateAt.END), aje.G2, nm.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            if (this.W5.D4()) {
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
        ra7 ra7Var;
        if ((!this.Y8 || z) && this.Z8 != 0) {
            oa7 oa7Var = this.O;
            if (oa7Var == null || (ra7Var = this.N) == null || !ra7Var.i || oa7Var.h) {
                boolean b4 = this.W5.b4();
                vd2 vd2Var = this.Hb;
                if (b4) {
                    float M2 = vd2Var.l1 - nm.M(40.0f);
                    this.l9 = M2;
                    ra7 ra7Var2 = this.N;
                    if (ra7Var2 != null) {
                        this.l9 = (ra7Var2.m.e - this.le) + M2;
                    }
                } else {
                    float M3 = nm.M(8.0f) + vd2Var.m1;
                    this.l9 = M3;
                    ra7 ra7Var3 = this.N;
                    if (ra7Var3 != null) {
                        this.l9 = (ra7Var3.m.g - this.le) + M3;
                    }
                    if (C2()) {
                        this.l9 = Math.min(this.l9, getCompactRight() - nm.M(32.0f));
                    }
                }
                float f7 = 0.0f;
                if (this.Z8 == 4) {
                    this.m9 = nm.M(6.0f);
                } else {
                    float M4 = (this.m7 + vd2Var.j0) - nm.M(41.0f);
                    this.m9 = M4;
                    xa7 xa7Var = this.W5;
                    if (xa7Var.D == 19 && xa7Var.w2 < this.W9) {
                        M4 -= nm.M(22.0f);
                        this.m9 = M4;
                    }
                    ra7 ra7Var4 = this.N;
                    if (ra7Var4 != null) {
                        qa7 qa7Var = ra7Var4.m;
                        float f8 = M4 + qa7Var.h;
                        this.m9 = f8;
                        if (qa7Var.j) {
                            this.m9 = f8 - getTranslationY();
                        }
                    }
                    if (this.W5.d6()) {
                        jd9 jd9Var = this.R;
                        jd9Var.getClass();
                        if (this.Xb) {
                            this.m9 -= (1.0f - getVideoTranscriptionProgress()) * jd9Var.i(vd2Var.N1);
                        } else if (jd9Var.a > 0.0f) {
                            this.m9 -= jd9Var.i(vd2Var.N1);
                        }
                    }
                }
                if (this.Z8 != 4) {
                    float M5 = ((this.m7 + vd2Var.j0) - nm.M(32.0f)) / 2.0f;
                    if (this.m9 < M5) {
                        this.m9 = M5;
                    }
                }
                if (this.W5.D == 19) {
                    if (this.Z8 == 3 && this.v7 != null) {
                        f6 = nm.M(18.0f);
                        this.m9 = f6;
                    } else {
                        this.m9 = 0.0f;
                        f6 = 0.0f;
                    }
                    this.m9 = f6 + this.tb;
                }
                if (!this.W5.b4() && this.Xb && !this.U1) {
                    if (this.M6) {
                        M = (nm.g3(this.f7, D2()) - nm.u) * 0.7f;
                    } else {
                        M = nm.M(50.0f);
                    }
                    if (this.Yb) {
                        f5 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f5 = 0.0f;
                    }
                    if (this.Yb) {
                        f7 = nm.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (vd2Var.n2) {
                        boolean z2 = this.Yb;
                        float f9 = vd2Var.N1;
                        if (!z2) {
                            f9 = 1.0f - f9;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f9 * M;
                        boolean z3 = this.Yb;
                        float f10 = vd2Var.N1;
                        if (!z3) {
                            f10 = 1.0f - f10;
                        }
                        f7 = (1.0f - getVideoTranscriptionProgress()) * f10 * nm.M(28.0f);
                    }
                    this.l9 -= f5;
                    this.m9 -= f7;
                    if (C2()) {
                        float compactRight = getCompactRight() - nm.M(32.0f);
                        this.l9 = nm.V1(Math.min(this.X0.v() + nm.M(8.0f), compactRight), Math.min(this.l9 + f5, compactRight), getVideoTranscriptionProgress());
                    }
                }
                int i3 = 1;
                this.a9 = true;
                if (this.Z8 == 3) {
                    if (!this.x || xa7.e5(this.W5.k)) {
                        V0(canvas, 1.0f);
                        return;
                    }
                    return;
                }
                float f11 = this.l9;
                float f12 = this.m9;
                float M6 = nm.M(32.0f) + f11;
                float f13 = this.m9;
                if (this.b9 == 5) {
                    f = 64.0f;
                } else {
                    f = 32.0f;
                }
                RectF rectF = this.i4;
                rectF.set(f11, f12, M6, f13 + nm.M(f));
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
                    i2 = canvas.saveLayerAlpha(f14, this.m9, nm.M(32.0f) + f14, this.m9 + nm.M(64.0f), i4);
                } else {
                    c = 0;
                    f2 = 32.0f;
                    i = -1;
                    i2 = -1;
                }
                Q3();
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
                        float M7 = nm.M(16.0f);
                        fArr[3] = M7;
                        fArr[2] = M7;
                        fArr[1] = M7;
                        fArr[c] = M7;
                    }
                    if (this.k9 == null) {
                        this.k9 = r2;
                        float M8 = nm.M(16.0f);
                        float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                    }
                    RectF rectF2 = nm.P;
                    float f15 = this.l9;
                    f3 = 16.0f;
                    f4 = 2.0f;
                    rectF2.set(f15, this.m9, nm.M(f2) + f15, this.m9 + nm.M(f2));
                    Path path3 = this.h9;
                    float[] fArr3 = this.j9;
                    Path.Direction direction = Path.Direction.CW;
                    path3.addRoundRect(rectF2, fArr3, direction);
                    rectF2.set(this.l9, this.m9 + nm.M(f2), this.l9 + nm.M(f2), this.m9 + nm.M(64.0f));
                    this.i9.addRoundRect(rectF2, this.k9, direction);
                    byte b = this.f9;
                    Path path4 = this.h9;
                    if (b == 4) {
                        canvas.drawPath(path4, e2(1.0f, 2));
                        canvas.drawPath(this.i9, e2(1.0f, 1));
                    } else {
                        canvas.drawPath(path4, e2(1.0f, 1));
                        canvas.drawPath(this.i9, e2(1.0f, 2));
                    }
                } else {
                    f3 = 16.0f;
                    f4 = 2.0f;
                    float M9 = nm.M(16.0f);
                    float M10 = nm.M(16.0f);
                    if (this.c9) {
                        i3 = 2;
                    }
                    canvas.drawRoundRect(rectF, M9, M10, e2(1.0f, i3));
                }
                byte b2 = this.Z8;
                if (b2 == 2) {
                    Drawable g2 = g2("drawableGoIcon");
                    hh0.s(g2, (this.l9 + nm.M(f3)) - (g2.getIntrinsicWidth() / f4), (this.m9 + nm.M(f3)) - (g2.getIntrinsicHeight() / f4));
                    g2.draw(canvas);
                } else {
                    float f16 = this.l9;
                    if (b2 == 4) {
                        int M11 = (int) (f16 + nm.M(f3));
                        int M12 = (int) (this.m9 + nm.M(f3));
                        Drawable g22 = g2("drawableCloseIcon");
                        int intrinsicWidth = g22.getIntrinsicWidth() / 2;
                        int intrinsicHeight = g22.getIntrinsicHeight() / 2;
                        g22.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                        hh0.s(g22, this.l9 + nm.M(4.0f), this.m9 + nm.M(4.0f));
                        canvas.save();
                        canvas.scale(0.65f, 0.65f, g22.getBounds().centerX(), g22.getBounds().centerY());
                        g22.draw(canvas);
                        canvas.restore();
                        if (this.b9 == 5) {
                            Drawable g23 = g2("drawableMoreIcon");
                            int intrinsicWidth2 = g23.getIntrinsicWidth() / 2;
                            int intrinsicHeight2 = g23.getIntrinsicHeight() / 2;
                            g23.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                            hh0.s(g23, this.l9 + nm.M(4.0f), this.m9 + nm.M(34.0f));
                            g23.draw(canvas);
                        }
                    } else {
                        int M13 = (int) (f16 + nm.M(f3));
                        int M14 = (int) (this.m9 + nm.M(f3));
                        Drawable g24 = g2("drawableShareIcon");
                        int intrinsicWidth3 = g24.getIntrinsicWidth() / 2;
                        int intrinsicHeight3 = g24.getIntrinsicHeight() / 2;
                        g24.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                        hh0.s(g24, this.l9 + nm.M(4.0f), this.m9 + nm.M(4.0f));
                        g24.draw(canvas);
                    }
                }
                if (i2 != i) {
                    canvas.restoreToCount(i2);
                }
            }
        }
    }

    public final void z2() {
        hd2 hd2Var = this.rb;
        if (hd2Var != null && hd2Var.j()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void z3(boolean z, boolean z2) {
        ra7 ra7Var;
        ra7 ra7Var2;
        int i;
        xa7 xa7Var;
        if (!z2 || (xa7Var = this.W5) == null || !xa7Var.a0) {
            if (z) {
                this.u3 = null;
                CheckBoxBase checkBoxBase = this.p1;
                wie wieVar = this.pc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, wieVar, this);
                    this.p1 = checkBoxBase2;
                    if (this.R0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.H != wieVar) {
                    checkBoxBase.H = wieVar;
                    checkBoxBase.b();
                }
                CheckBoxBase checkBoxBase3 = this.p1;
                if (D2()) {
                    i = aje.a7;
                } else {
                    i = -1;
                }
                checkBoxBase3.A = i;
            }
            if (z && (((ra7Var = this.N) != null && ra7Var.d.size() > 1) || ((ra7Var2 = this.Y5) != null && ra7Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase4 = this.o1;
                wie wieVar2 = this.pc;
                if (checkBoxBase4 == null) {
                    CheckBoxBase checkBoxBase5 = new CheckBoxBase(21, wieVar2, this);
                    this.o1 = checkBoxBase5;
                    if (!checkBoxBase5.y) {
                        checkBoxBase5.y = true;
                        checkBoxBase5.b();
                    }
                    if (this.R0) {
                        this.o1.l = true;
                    }
                } else if (checkBoxBase4.H != wieVar2) {
                    checkBoxBase4.H = wieVar2;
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

    public final boolean z4() {
        if (this.W5 != null && c3() && !C2()) {
            if ((TextUtils.isEmpty(this.W5.z) || this.z1) && this.R.p) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }

    @Override
    public final void a0(float f, int i) {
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
        x97 x97Var = this.T6;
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
                x97Var.p((int) (i + f), i3, i2, (int) f, this.Cb, this.Db, this.H, (this.I && this.Hb.A0 == 1.0f) ? false : true);
                x97Var.u = r2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.Q0;
        x97Var.p((int) (i + f2), i3, i2, (int) f2, this.Cb, this.Db, this.H, (this.I && this.Hb.A0 == 1.0f) ? false : true);
        x97Var.u = r2();
    }

    public od2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
