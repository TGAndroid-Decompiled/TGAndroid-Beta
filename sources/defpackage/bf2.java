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
public class bf2 extends ch0 implements ifa, uy5, zv3, r4c, r18, df4, tv5, x56 {
    public static final float[] ne = new float[8];
    public static TextPaint oe;
    public static TextPaint pe;
    public int A0;
    public boolean A1;
    public hf2 A2;
    public int A3;
    public final ji6 A4;
    public float A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public float A9;
    private Path Aa;
    public float Ab;
    public float Ac;
    public float Ad;
    public int B0;
    public boolean B1;
    public byte B2;
    public int B3;
    public int B4;
    public float B5;
    public boolean B6;
    public int B7;
    public qhb B8;
    public float B9;
    public final float[] Ba;
    public int Bb;
    public sf7[] Bc;
    public int Bd;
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
    public int Cd;
    public int D0;
    public long D1;
    public int D2;
    public StaticLayout D3;
    public final ArrayList D4;
    public int D5;
    public boolean D6;
    public int D7;
    public w2a D8;
    public boolean D9;
    public int Da;
    public int Db;
    public boolean Dc;
    public int Dd;
    public boolean E0;
    public boolean E1;
    public int E2;
    public jo E3;
    public um6 E4;
    public boolean E5;
    public boolean E6;
    public int E7;
    public y2c E8;
    public boolean E9;
    public String Ea;
    public boolean Eb;
    public int Ec;
    public sg7 Ed;
    public boolean F0;
    public boolean F1;
    public int F2;
    public jo F3;
    public ArrayList F4;
    public String F5;
    public int F6;
    public boolean F7;
    public y2c F8;
    public boolean F9;
    public StaticLayout Fa;
    public final boolean Fb;
    public float Fc;
    public boolean Fd;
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
    public boolean Gd;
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
    public final if2 Hb;
    public boolean Hc;
    public long Hd;
    public boolean I;
    public int I0;
    public boolean I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public int I5;
    public boolean I6;
    public final ImageReceiver I7;
    public gu8 I8;
    public StaticLayout I9;
    public TLRPC.User Ia;
    public boolean Ib;
    public we2 Ic;
    public long Id;
    public boolean J;
    public int J0;
    public byte J1;
    public boolean J2;
    public y2c J3;
    public final qe2 J4;
    public int J5;
    public boolean J6;
    public final ld0 J7;
    public boolean J8;
    public int J9;
    public TLRPC.Chat Ja;
    public boolean Jb;
    public we2 Jc;
    public long Jd;
    public boolean K;
    public int K0;
    public float K1;
    public v61 K2;
    public y2c K3;
    public final qfa K4;
    public boolean K5;
    public boolean K6;
    public boolean K7;
    public boolean K8;
    private Path K9;
    public TLRPC.FileLocation Ka;
    public boolean Kb;
    public boolean Kc;
    public final RectF Kd;
    public boolean L;
    public int L0;
    public int L1;
    public int L2;
    public y2c L3;
    public final w7 L4;
    public boolean L5;
    public boolean L6;
    public boolean L7;
    public boolean L8;
    public final StaticLayout[] L9;
    public String La;
    public final hn Lb;
    public boolean Lc;
    public final RectF Ld;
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
    public w84 Mb;
    public int Mc;
    public boolean Md;
    public pg7 N;
    public boolean N0;
    public long N1;
    public final ze2[] N2;
    public boolean N3;
    public int N4;
    public boolean N5;
    public boolean N6;
    public final ImageReceiver N7;
    public int N8;
    public boolean N9;
    public long Na;
    public boolean Nb;
    public we2 Nc;
    public final RectF Nd;
    public mg7 O;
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
    public final pe2 Ob;
    public Drawable Oc;
    public boolean Od;
    public boolean P;
    public int P0;
    public byte P1;
    public final RectF P2;
    public boolean P3;
    public je2 P4;
    public ne2 P5;
    public int P6;
    public Drawable[] P7;
    public int P8;
    public int P9;
    public pm Pa;
    public int Pb;
    public final AtomicReference Pc;
    public y2c Pd;
    public final xpa Q;
    public float Q0;
    public TLRPC.Document Q1;
    public final int[] Q2;
    public int Q3;
    public ke2 Q4;
    public int Q5;
    public le1 Q6;
    public int[] Q7;
    public final Rect Q8;
    public int Q9;
    public pm Qa;
    public int Qb;
    public long Qc;
    public bi9 Qd;
    public final wk9 R;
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
    public int Rc;
    public int Rd;
    public final z75 S;
    public boolean S0;
    public re3 S1;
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
    public int Sc;
    public Paint Sd;
    public final b85 T;
    public final RadialProgress2 T0;
    public int T1;
    public boolean T2;
    public int T3;
    public int T4;
    public int T5;
    public sf7 T6;
    public int T7;
    public final float[] T8;
    public float T9;
    public TLRPC.Chat Ta;
    public ValueAnimator Tb;
    public int Tc;
    public final v61 Td;
    public boolean U;
    public final RadialProgress2 U0;
    public boolean U1;
    public boolean U2;
    public int U3;
    public int U4;
    public b7b U5;
    public sf7 U6;
    public boolean U7;
    public hn U8;
    public StaticLayout U9;
    public String Ua;
    public byte Ub;
    public int Uc;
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
    public ci6 V8;
    public int V9;
    public String Va;
    public final pe2 Vb;
    public float Vc;
    public Paint Vd;
    public y2c W;
    public final int[] W0;
    public boolean W1;
    public boolean W2;
    public boolean W3;
    public final ArrayList W4;
    public ug7 W5;
    public int W6;
    public boolean W7;
    public um6 W8;
    public int W9;
    public boolean Wa;
    public final SparseArray Wb;
    public float Wc;
    public Paint Wd;
    public final im X0;
    public boolean X1;
    public boolean X2;
    public boolean X3;
    public float X4;
    public ug7 X5;
    public int X6;
    public CheckBoxBase X7;
    public ArrayList X8;
    public int X9;
    public boolean Xa;
    public boolean Xb;
    public i60 Xc;
    public float Xd;
    public final ImageReceiver Y0;
    public boolean Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public pg7 Y5;
    public int Y6;
    public StaticLayout Y7;
    public boolean Y8;
    public int Y9;
    public boolean Ya;
    public boolean Yb;
    public zpa Yc;
    public int Yd;
    public ColorMatrixColorFilter Z0;
    public int Z1;
    public re2 Z2;
    public int Z3;
    public int Z4;
    public boolean Z5;
    public int Z6;
    public StaticLayout Z7;
    public byte Z8;
    public CharSequence Z9;
    public ym Za;
    public float Zb;
    public boolean Zc;
    public sg7 Zd;
    public ci6 a0;
    public final ld0 a1;
    public int a2;
    public int a3;
    public int a4;
    public float a5;
    public boolean a6;
    public boolean a7;
    public final AtomicReference a8;
    public boolean a9;
    public boolean aa;
    public ym ab;
    public float ac;
    public boolean ad;
    public float ae;
    public CornerPathEffect b0;
    public ef2 b1;
    public int b2;
    public w2a b3;
    public int b4;
    public boolean b5;
    public boolean b6;
    public wqc b7;
    public final ImageReceiver b8;
    public byte b9;
    public boolean ba;
    public ym bb;
    public float bc;
    public ev7 bd;
    public float be;
    public int c0;
    public td1 c1;
    public int c2;
    public boolean c3;
    public byte c4;
    public boolean c5;
    public boolean c6;
    public wqc c7;
    public int c8;
    public boolean c9;
    public Paint ca;
    public ym cb;
    public float cc;
    public boolean cd;
    public final uz1 ce;
    public long d0;
    public Paint d1;
    public int d2;
    public boolean d3;
    public int d4;
    public boolean d5;
    public lo5 d6;
    public int d7;
    public int d8;
    public boolean d9;
    Path da;
    public ym db;
    public long dc;
    public final le2 dd;
    public RectF de;
    public boolean e;
    public y2c e0;
    public bi9 e1;
    public int e2;
    public int e3;
    public boolean e4;
    public boolean e5;
    public AnimatorSet e6;
    public boolean e7;
    public float e8;
    public boolean e9;
    public a5a ea;
    public v61 eb;
    public float ec;
    public Runnable ed;
    private final Path ee;
    public boolean f;
    public ci6 f0;
    public Paint f1;
    public int f2;
    public w2a f3;
    public boolean f4;
    public boolean f5;
    public final int f6;
    public boolean f7;
    public int f8;
    public byte f9;
    private Path fa;
    public v61 fb;
    public float fc;
    public Runnable fd;
    public ColorFilter[] fe;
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
    public v61 gb;
    public boolean gc;
    public int gd;
    public int[] ge;
    public int h;
    public int h0;
    public Paint h1;
    public float h2;
    public w2a h3;
    public final RectF h4;
    public boolean h5;
    public boolean h6;
    public float h7;
    public int h8;
    private Path h9;
    public final oe2 ha;
    public float hb;
    public float hc;
    public int hd;
    public Paint he;
    public vgc i0;
    public klb i1;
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
    public float ie;
    public int j0;
    public boolean j1;
    public StaticLayout j2;
    public final s4a j3;
    public TLObject j4;
    public int j5;
    public byte[] j6;
    public int j7;
    public int j8;
    public float[] j9;
    public final float[] ja;
    public w2a jb;
    public float jc;
    public float jd;
    public float je;
    public kxb k0;
    public float k1;
    public StaticLayout k2;
    public StaticLayout k3;
    public TLRPC.PhotoSize k4;
    public float k5;
    public byte[] k6;
    public boolean k7;
    public boolean k8;
    public float[] k9;
    public b7b ka;
    private Path kb;
    public int kc;
    public Paint kd;
    public int ke;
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
    public Drawable ld;
    public int le;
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
    public final rf7 mc;
    public boolean md;
    public TL_stars.StarGift me;
    public ld4 n;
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
    public iyc nc;
    public nxb nd;
    public v61 o0;
    public CheckBoxBase o1;
    public float o2;
    public gf2 o3;
    public String o4;
    public int o5;
    public boolean o6;
    public v06 o7;
    public boolean o8;
    public float o9;
    public float oa;
    public float ob;
    public se2 oc;
    public int od;
    public pm p0;
    public CheckBoxBase p1;
    public boolean p2;
    public int p3;
    public boolean p4;
    public TLRPC.Poll p5;
    public boolean p6;
    public um6 p7;
    public hn p8;
    public StaticLayout p9;
    public a7b pa;
    public float pb;
    public f6c pc;
    public we2 pd;
    public boolean q0;
    public boolean q1;
    public v61 q2;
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
    public StaticLayout qd;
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
    public ve2 rb;
    public final p97 rc;
    public String rd;
    public ul1 s;
    public int s0;
    public float s1;
    public StaticLayout s2;
    public sg7 s3;
    public long s4;
    public obc s5;
    public boolean s6;
    public ImageReceiver[] s7;
    public TLRPC.PhotoSize s8;
    public boolean s9;
    public float[] sa;
    public final kf7 sb;
    public final ArrayList sc;
    public ci6 sd;
    public int t0;
    public long t1;
    public StaticLayout t2;
    public sg7 t3;
    public long t4;
    public hn t5;
    public boolean t6;
    public ld0[] t7;
    public int t8;
    public boolean t9;
    public final float ta;
    public int tb;
    public final Stack tc;
    private final Path td;
    public int u0;
    public int u1;
    public StaticLayout u2;
    public mh9 u3;
    public boolean u4;
    public int u5;
    public boolean u6;
    public boolean[] u7;
    public Drawable u8;
    public StaticLayout u9;
    public float ua;
    public int ub;
    private final Path uc;
    public final RectF ud;
    public df2 v0;
    public ae0 v1;
    public float v2;
    public CharSequence v3;
    public boolean v4;
    public int v5;
    public boolean v6;
    public StaticLayout v7;
    public ar9 v8;
    public final RectF v9;
    public float va;
    public int vb;
    public yk2 vc;
    public Paint vd;
    public final kf8 w;
    public ff2 w0;
    public mq2 w1;
    public float w2;
    public sg7 w3;
    public cn w4;
    public boolean w5;
    public boolean w6;
    public rn w7;
    public ar9 w8;
    public v61 w9;
    public StaticLayout wa;
    public int wb;
    public final le2 wc;
    private final Path wd;
    public boolean x;
    public int x0;
    public mw4 x1;
    public boolean x2;
    public int x3;
    public ni6 x4;
    public boolean x5;
    public boolean x6;
    public boolean x7;
    public ar9 x8;
    public RectF x9;
    public int xa;
    public int xb;
    public final le2 xc;
    public float xd;
    public final fo0 y;
    public int y0;
    public boolean y1;
    public RectF y2;
    public float y3;
    public rg7 y4;
    public float y5;
    public boolean y6;
    public int y7;
    public ar9 y8;
    public lo0 y9;
    public String ya;
    public float yb;
    public long yc;
    public float yd;
    public int z0;
    public boolean z1;
    public cf2 z2;
    public float z3;
    public int z4;
    public int z5;
    public long z6;
    public int z7;
    public ar9 z8;
    public int z9;
    public b7b za;
    public boolean zb;
    public float zc;
    public float zd;

    public bf2(Context context, int i, boolean z, p97 p97Var, f6c f6cVar) {
        super(context);
        boolean z2;
        this.f = true;
        this.w = new kf8((byte) 6);
        i83 i83Var = i83.h;
        this.y = new fo0(0, this, i83Var, 380L, false);
        xpa xpaVar = new xpa(null);
        this.Q = xpaVar;
        this.R = new wk9(this, xpaVar);
        this.S = new z75(this);
        this.T = new b85(this);
        this.G0 = new Rect();
        this.K0 = -1;
        this.L0 = -1;
        this.W0 = new int[4];
        this.M2 = new Drawable[2];
        this.N2 = new ze2[2];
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
        this.A4 = new ji6(this);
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
        this.P6 = 255;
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
        this.ha = new oe2(this);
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
        this.Hb = new if2(this);
        this.Lb = new hn(200L, this, i83.g);
        this.Ob = new pe2(this, (byte) 0);
        this.Vb = new pe2(this, (byte) 1);
        this.Wb = new SparseArray();
        this.kc = -1;
        this.mc = new rf7();
        this.sc = new ArrayList();
        this.tc = new Stack();
        this.uc = new Path();
        this.wc = new le2(this, (byte) 2);
        this.xc = new le2(this, (byte) 3);
        this.Ec = -1;
        this.Hc = false;
        this.Pc = new AtomicReference();
        this.Qc = -1L;
        this.cd = false;
        this.dd = new le2(this, (byte) 0);
        this.md = true;
        this.td = new Path();
        this.ud = new RectF();
        this.wd = new Path();
        this.Dd = -1;
        this.Kd = new RectF();
        this.Ld = new RectF();
        this.Nd = new RectF();
        this.Td = new v61(this);
        this.Xd = 1.0f;
        this.ce = new uz1(Float.class, "animationOffsetX", (byte) 1);
        this.ee = new Path();
        this.g6 = i;
        this.pc = f6cVar;
        xpaVar.b = f6cVar;
        this.qc = z;
        this.rc = p97Var;
        if (p97Var == null) {
            this.rc = new p97(context, (byte) 23);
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
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.I7 = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.p0(cm.M(21.0f));
        this.J7 = new ld0((f6c) null);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.b8 = imageReceiver2;
        imageReceiver2.C1 = true;
        imageReceiver2.p0(cm.M(4.0f));
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.N7 = imageReceiver3;
        imageReceiver3.C1 = true;
        imageReceiver3.p0(cm.M(26.1f));
        this.f6 = bw3.q(i).k();
        this.a1 = new ld0((f6c) null);
        im imVar = new im(this, this, (byte) 3);
        this.X0 = imVar;
        imVar.C1 = true;
        imVar.p0 = true;
        imVar.k1 = this;
        ImageReceiver imageReceiver4 = new ImageReceiver(this);
        this.Y0 = imageReceiver4;
        imageReceiver4.C1 = true;
        imageReceiver4.p0 = true;
        this.T0 = new RadialProgress2(this, f6cVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, f6cVar);
        this.U0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(cm.M(15.0f));
        qe2 qe2Var = new qe2(this, this);
        this.J4 = qe2Var;
        qe2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        hn hnVar = new hn(125L, 600L, i83Var);
        obj.v = hnVar;
        obj.w = 1.0f;
        hn hnVar2 = new hn(150L, i83.f);
        obj.B = hnVar2;
        obj.J = false;
        if (qfa.N == null) {
            qfa.N = new Paint(1);
            qfa.O = new Paint(1);
            Paint paint = qfa.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            qfa.O.setStyle(style);
        }
        this.K4 = obj;
        obj.k = this;
        obj.n = this;
        hnVar2.a = this;
        hnVar.a = this;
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
        drawable2.n = f6cVar;
        drawable2.j = this;
        this.j3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static boolean G2(we2 we2Var, float f, float f2) {
        RectF rectF = we2Var.d;
        if (f >= rectF.left - cm.M(6.0f) && f <= rectF.right + cm.M(6.0f) && f2 >= rectF.top - cm.M(4.0f) && f2 <= rectF.bottom + cm.M(4.0f)) {
            return true;
        }
        return false;
    }

    public static void I3(re2 re2Var, sg7 sg7Var, int i, boolean z) {
        StaticLayout staticLayout;
        if (sg7Var != null) {
            ArrayList arrayList = sg7Var.f;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    re2Var.f(((rg7) arrayList.get(0)).e, z);
                    return;
                }
                re2Var.b = j6c.i2;
                CharSequence charSequence = sg7Var.a;
                if (charSequence == null) {
                    charSequence = "";
                }
                CharSequence charSequence2 = charSequence;
                if (i <= 0) {
                    Point point = cm.q;
                    i = Math.min(point.x, point.y);
                }
                int i2 = i;
                TextPaint textPaint = re2Var.b;
                if (textPaint == null) {
                    textPaint = re2Var.a;
                }
                TextPaint textPaint2 = textPaint;
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint2, i2).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
                } else {
                    staticLayout = new StaticLayout(charSequence2, textPaint2, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                re2Var.f(staticLayout, z);
                return;
            }
        }
        re2Var.f(null, z);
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
        return gib.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, cm.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static int M1(mg7 mg7Var) {
        int i = 0;
        if (mg7Var != null) {
            if ((mg7Var.l & 2) == 0) {
                i = cm.M(4.0f);
            }
            if ((mg7Var.l & 1) == 0) {
                return cm.M(4.0f) + i;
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

    public static boolean R2(String str) {
        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_channel_direct".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_aicomposetone".equals(str)) {
            return false;
        }
        return true;
    }

    public static android.graphics.PointF S1(int r3, int r4, int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.S1(int, int, int, int):android.graphics.PointF");
    }

    public static String U3(ug7 ug7Var, ug7 ug7Var2, boolean z, int i) {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!ug7Var.w1 && !ug7Var.v4() && !ug7.f4(ug7Var.k) && !ug7.i5(ug7Var.k)) {
            if (!ug7Var.r1 || ug7Var.k.date != 2147483646) {
                if (ug7Var.V != 0) {
                    return on6.T(ug7Var.V) + ", " + on6.D0().o0().format(ug7Var.V * 1000);
                } else if (ug7Var.j2) {
                    return on6.T(ug7Var2.k.date) + ", " + on6.D0().o0().format(ug7Var2.k.date * 1000);
                } else if (z) {
                    if (ep7.s1(ug7Var.K1).q4.i0.f) {
                        if (i == 0 && ug7Var.d3()) {
                            i = ConnectionsManager.getInstance(ug7Var.K1).getCurrentTime();
                        }
                        return on6.L(i);
                    }
                    return on6.M0(2131751169, null) + " " + on6.D0().o0().format(ug7Var2.k.date * 1000);
                } else if (ug7Var.n2 && (messageFwdHeader = (message = ug7Var.k).fwd_from) != null && ((messageFwdHeader.date != 0 || messageFwdHeader.saved_date != 0) && !(ug7.o1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = ug7Var.k.fwd_from;
                    int i2 = messageFwdHeader2.saved_date;
                    if (i2 == 0) {
                        i2 = messageFwdHeader2.date;
                    }
                    return on6.O(i2);
                } else {
                    return on6.D0().o0().format(ug7Var2.k.date * 1000);
                }
            }
            return "";
        }
        return "";
    }

    public static SpannableStringBuilder V3(CharSequence charSequence) {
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

    public static void X0(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((cm.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static int[] Z1(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        a5c a5cVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof brc) && (a5cVar = ((brc) characterStyle).a) != null && (messageEntity = a5cVar.d) != null) {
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

    public static boolean Z2() {
        return fk6.e(2);
    }

    public static StaticLayout a3(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder V3 = V3(charSequence);
        if (V3 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(V3, textPaint, i, truncateAt);
            int M = cm.M(2.0f) + Math.max(1, (int) Math.ceil(Math.max(textPaint.measureText(ellipsize, 0, ellipsize.length()), Layout.getDesiredWidth(ellipsize, textPaint))));
            return gib.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    private long getAuthorBotVerificationId() {
        ug7 ug7Var;
        TLRPC.User user = this.Ia;
        if (user != null) {
            return gl3.c(user);
        }
        if (this.Ja != null && (ug7Var = this.W5) != null && ug7.B0(ug7Var.k) != 1271266957 && this.Ja.signature_profiles) {
            long n = gl3.n(this.W5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.g6;
            if (i >= 0) {
                TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(n));
                if (X1 != null) {
                    return gl3.c(X1);
                }
            } else {
                TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    return gl3.c(M0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        TLRPC.User user = this.Ia;
        if (user != null) {
            return muc.r(user);
        }
        TLRPC.Chat chat = this.Ja;
        ug7 ug7Var = this.W5;
        if (chat != null) {
            if (ug7Var != null && ug7.B0(ug7Var.k) != 1271266957 && this.Ja.signature_profiles) {
                long n = gl3.n(this.W5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.g6;
                if (i >= 0) {
                    TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(n));
                    if (X1 != null) {
                        return muc.r(X1);
                    }
                } else {
                    TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-n));
                    if (M0 != null) {
                        return M0.title;
                    }
                }
            }
            return this.Ja.title;
        } else if (ug7Var != null && ug7Var.v4()) {
            return this.W5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        ug7 ug7Var;
        TLRPC.User user = this.Ia;
        if (user != null) {
            Long i = muc.i(user);
            TLRPC.User user2 = this.Ia;
            if (i != null) {
                TLRPC.EmojiStatus emojiStatus = user2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Oa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug;
                }
                return i;
            } else if (user2.premium) {
                return a.b.getDrawable(2131232321).mutate();
            } else {
                return null;
            }
        } else if (this.Ja != null && (ug7Var = this.W5) != null && ug7.B0(ug7Var.k) != 1271266957 && this.Ja.signature_profiles) {
            long n = gl3.n(this.W5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.g6;
            if (i2 >= 0) {
                TLRPC.User X1 = ep7.s1(i3).X1(Long.valueOf(n));
                if (X1 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = X1.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Oa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return muc.i(X1);
            }
            TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Oa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(gl3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (w2()) {
            return cm.M(24.0f);
        }
        if (P3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return cm.M(f);
    }

    private int getCompactHeaderColor() {
        return lq2.k(j6c.u0(j6c.Ma, this.pc), j6c.u0(j6c.oa, this.pc));
    }

    private int getCompactInShift() {
        if (w2()) {
            return (cm.M(16.0f) - cm.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (z2() && (i = this.V9) > 0) {
            return cm.M(6.0f) + i;
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.F9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.Na != 0) {
            compactLeft += cm.M(20.0f);
        }
        if (this.p9 != null) {
            compactLeft += this.q9;
        }
        if (this.Ma != null && this.Z6 <= 0) {
            compactLeft += cm.M(20.0f);
        }
        if (this.u9 != null) {
            int i = 0;
            float lineWidth = this.u9.getLineWidth(0) + cm.M(8.0f);
            if (this.r9) {
                i = cm.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + cm.M(6.0f);
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.L) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = cm.M(f) + this.Mc + this.Hb.k0;
        StaticLayout staticLayout = this.p9;
        if (staticLayout != null && this.U9 != null && staticLayout.getLineCount() > 0 && this.U9.getLineCount() > 0) {
            M += this.p9.getLineBaseline(0) - this.U9.getLineBaseline(0);
        }
        pg7 pg7Var = this.N;
        if (pg7Var != null) {
            og7 og7Var = pg7Var.m;
            if (og7Var.j) {
                return (og7Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactSideButtonColumn() {
        ug7 ug7Var;
        if (this.Xb && this.Z8 != 0 && (ug7Var = this.W5) != null && ug7Var.Y4()) {
            return cm.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (w2()) {
            return cm.M(71.0f) * this.h7;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.g7) {
            return cm.M(71.0f);
        }
        return 0;
    }

    private float getCompactTextRight() {
        float left;
        if (this.N != null && this.O != null) {
            float compactContentWidth = getCompactContentWidth() + getCompactLeft();
            if (v2()) {
                left = this.je;
            } else {
                left = getLeft();
            }
            return compactContentWidth - left;
        }
        return getCompactRight();
    }

    private jx1 getDraftMessageMeasureController() {
        ve2 ve2Var = this.rb;
        if (ve2Var != null) {
            return ve2Var.T();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.Z0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            cm.o2(colorMatrix, 0.9f);
            cm.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.Z0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private mq2 getForwardVerifiedSpan() {
        mq2 mq2Var = this.w1;
        if (mq2Var == null) {
            pq2 pq2Var = new pq2(getContext().getResources().getDrawable(2131232830).mutate(), getContext().getResources().getDrawable(2131232831).mutate());
            pq2Var.x = true;
            mq2Var = new mq2(0, pq2Var);
            this.w1 = mq2Var;
            mq2Var.d = false;
        }
        ((pq2) mq2Var.c).b.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.u9, this.pc), PorterDuff.Mode.MULTIPLY));
        this.w1.c((int) (j6c.R2.getTextSize() * 0.95f));
        return this.w1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.t1) {
            parentWidth = this.O0;
        }
        if (!cm.E && cm.R1()) {
            if (!cm.Q1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - cm.n1(parentWidth, 0, 0);
            }
            return parentWidth;
        }
        return parentWidth;
    }

    private float getNameAvatarOffset() {
        float f;
        if (x2()) {
            f = 21.0f;
        } else {
            f = 32.33f;
        }
        return cm.M(f);
    }

    private int getNameHeight() {
        if (this.F9 && !x2()) {
            if (this.u9 == null) {
                return cm.M(31.0f);
            }
            return cm.M(37.66f);
        }
        return (int) (j6c.Q2.getTextSize() + cm.M(5.0f));
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        if2 if2Var = this.Hb;
        boolean z = if2Var.Q2;
        boolean z2 = this.F9;
        float f3 = 0.0f;
        if (z) {
            f = cm.W1(!z2, z2, if2Var.L1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = j6c.Q2.getTextSize() + cm.M(5.0f);
        if (this.u9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = cm.M(f2);
        if (!x2()) {
            f3 = f;
        }
        return cm.U1(textSize, M, f3);
    }

    private ArrayList<TLRPC.Peer> getRecentRepliers() {
        TLRPC.MessageReplies messageReplies;
        pg7 pg7Var = this.N;
        if (pg7Var != null && !pg7Var.d.isEmpty() && (messageReplies = ((ug7) this.N.d.get(0)).k.replies) != null) {
            return messageReplies.recent_repliers;
        }
        TLRPC.MessageReplies messageReplies2 = this.W5.k.replies;
        if (messageReplies2 != null) {
            return messageReplies2.recent_repliers;
        }
        return null;
    }

    private z5a getRoundVideoTimeline() {
        TLRPC.Document document;
        ug7 ug7Var = this.W5;
        if (ug7Var != null) {
            document = ug7Var.F0();
        } else {
            document = null;
        }
        if (document == null) {
            return null;
        }
        return this.W5.R1(y5a.a(document.id));
    }

    private int getSelectionOverlayColor() {
        int i;
        f6c f6cVar = this.pc;
        if (f6cVar == null) {
            return 0;
        }
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.S3()) {
            i = j6c.Jc;
        } else {
            i = j6c.ma;
        }
        return f6cVar.i(i);
    }

    private int[] getSpokenWords() {
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.k != null && ug7Var.Y4() && !ug7Var.L2) {
            return ug7Var.k.voiceTranscriptionWords;
        }
        return null;
    }

    private float getUseTranscribeButtonProgress() {
        if2 if2Var = this.Hb;
        boolean z = if2Var.o1;
        boolean z2 = this.O4;
        if (z) {
            float f = if2Var.L1;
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
        ug7 ug7Var = this.W5;
        if (ug7Var != null && this.P1 == 3 && this.s3 != null && !this.z1 && this.N == null && ug7Var.Y4()) {
            float c = this.s3.c(this.Hb) - cm.M(48.0f);
            if (c > 0.0f && I2()) {
                return cyb.z(-this.Sc, getVoiceHeaderTop(), c, 0.0f);
            }
        }
        return 0.0f;
    }

    public static void o0(ImageReceiver imageReceiver) {
        Bitmap m;
        if (imageReceiver != null && (m = imageReceiver.m()) != null) {
            m.recycle();
            imageReceiver.f0(null);
        }
    }

    public static boolean s2(float f, float f2, float f3, float f4) {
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

    public static xe2 v0(int i, String str, int i2, float f) {
        xe2 xe2Var = new xe2();
        xe2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, j6c.G2, i2, TextUtils.TruncateAt.END), j6c.G2, cm.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        xe2Var.d = staticLayout;
        xe2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            xe2Var.c = ((float) (xe2Var.b - Math.ceil(xe2Var.d.getLineWidth(0)))) / 2.0f;
            xe2Var.c -= (int) xe2Var.d.getLineLeft(0);
        }
        return xe2Var;
    }

    public final boolean A(MotionEvent motionEvent) {
        RectF rectF;
        ve2 ve2Var;
        w2a w2aVar;
        boolean z = false;
        if (this.u9 != null && (rectF = this.x9) != null && (this.Ia != null || this.Ja != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.u9.getText());
                lo0[] lo0VarArr = (lo0[]) spannableString.getSpans(0, spannableString.length(), lo0.class);
                if (contains && lo0VarArr != null && lo0VarArr.length > 0) {
                    z = true;
                }
                this.d3 = z;
                if (z && (w2aVar = this.f3) != null) {
                    w2aVar.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.f3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.d3 && (ve2Var = this.rb) != null) {
                    ve2Var.m(this);
                }
                w2a w2aVar2 = this.f3;
                if (w2aVar2 != null) {
                    w2aVar2.setState(StateSet.NOTHING);
                }
                this.d3 = false;
            }
            return this.d3;
        }
        this.d3 = false;
        return false;
    }

    public final void A0(int i) {
        int i2;
        int u0;
        int i3;
        int i4;
        int i5;
        if (this.W5.L4()) {
            if (this.W5.T3()) {
                i5 = j6c.Ib;
            } else {
                i5 = j6c.vd;
            }
            u0 = j6c.u0(i5, this.pc);
        } else {
            if (i == 0) {
                if (this.K5) {
                    if (this.W5.T3()) {
                        i3 = j6c.Cb;
                    } else {
                        i3 = j6c.id;
                    }
                    u0 = j6c.u0(i3, this.pc);
                } else {
                    ar9 ar9Var = this.w8;
                    if (ar9Var != null) {
                        u0 = ar9Var.h();
                    } else {
                        ar9 ar9Var2 = this.y8;
                        if (ar9Var2 != null) {
                            u0 = ar9Var2.h();
                        }
                    }
                }
            }
            if (this.W5.T3()) {
                i2 = j6c.Ib;
            } else {
                i2 = j6c.vd;
            }
            u0 = j6c.u0(i2, this.pc);
        }
        Drawable[] drawableArr = this.M2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            te2 te2Var = new te2(this, i);
            ze2[] ze2VarArr = this.N2;
            ze2VarArr[i] = te2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.W5.T3()) {
                i4 = j6c.Ib;
            } else {
                i4 = j6c.vd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{j6c.u0(i4, this.pc) & 436207615}), null, ze2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            j6c.F1(drawable, u0 & 436207615, true);
        }
        drawableArr[i].setVisible(true, false);
    }

    public final void A1(Canvas canvas, float f, boolean z, float f2, StaticLayout staticLayout, float f3, boolean z2) {
        int i;
        float f4;
        if2 if2Var;
        im imVar;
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
        bf2 bf2Var;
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
        if2 if2Var2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i6;
        Paint d2;
        float f11;
        float f12;
        int M3;
        boolean z16;
        float photoBottom;
        wk9 wk9Var;
        int i7;
        float f13;
        int i8;
        boolean z17;
        float f14;
        if2 if2Var3;
        float f15;
        float f16;
        boolean z18;
        int i9;
        boolean z19;
        boolean z20;
        boolean z21;
        ug7 ug7Var;
        ug7 ug7Var2;
        TextPaint textPaint;
        int i10;
        int i11;
        bf2 bf2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!bf2Var2.aa || bf2Var2.P) && bf2Var2.P3()) || staticLayout == null) {
            return;
        }
        ug7 ug7Var3 = bf2Var2.W5;
        if ((!ug7Var3.Z || bf2Var2.O == null) && (i = ug7Var3.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = j6c.N2;
                if (bf2Var2.w2()) {
                    i10 = bf2Var2.W5.T3() ? j6c.dc : j6c.Yd;
                } else {
                    i10 = j6c.Tc;
                }
                int u0 = j6c.u0(i10, bf2Var2.pc);
                boolean B2 = bf2Var2.B2();
                ug7 ug7Var4 = bf2Var2.W5;
                if (B2) {
                    i11 = ug7Var4.T3() ? j6c.Yb : j6c.Zd;
                } else {
                    i11 = ug7Var4.T3() ? j6c.dc : j6c.Yd;
                }
                textPaint2.setColor(lq2.f(bf2Var2.getVideoTranscriptionProgress(), u0, j6c.u0(i11, bf2Var2.pc)));
            } else {
                boolean P3 = bf2Var2.P3();
                ug7 ug7Var5 = bf2Var2.W5;
                if (P3) {
                    if (ug7Var5.W5()) {
                        j6c.N2.setColor(j6c.u0(j6c.Tc, bf2Var2.pc));
                    } else {
                        j6c.N2.setColor(j6c.u0(j6c.Vd, bf2Var2.pc));
                    }
                } else if (ug7Var5.T3()) {
                    j6c.N2.setColor(j6c.u0(z2 ? j6c.Yb : j6c.dc, bf2Var2.pc));
                } else {
                    j6c.N2.setColor(j6c.u0(z2 ? j6c.Zd : j6c.Yd, bf2Var2.pc));
                }
            }
            if (bf2Var2.z2()) {
                j6c.N2.setColor(j6c.u0(z2 ? j6c.Xd : j6c.Wd, bf2Var2.pc));
            }
            float f17 = bf2Var2.getTransitionParams().K1 ? bf2Var2.getTransitionParams().L1 * f : f;
            if (f17 != 1.0f) {
                j6c.N2.setAlpha((int) (textPaint.getAlpha() * f17));
            }
            canvas2.save();
            if (bf2Var2.M && !bf2Var2.P3() && !bf2Var2.z2()) {
                canvas2.translate(0.0f, cm.M(2.0f));
            }
            float f18 = bf2Var2.m7;
            if2 if2Var4 = bf2Var2.Hb;
            if (if2Var4.x0) {
                f18 += if2Var4.j0;
            }
            pg7 pg7Var = bf2Var2.N;
            if (pg7Var == null || !pg7Var.m.j) {
                f4 = f2;
            } else {
                f18 -= bf2Var2.getTranslationY();
                f4 = f2 + bf2Var2.N.m.g;
            }
            float f19 = f18;
            float f20 = f4;
            if (bf2Var2.M && bf2Var2.P3()) {
                f19 += cm.M(1.0f);
            }
            float f21 = f19;
            if (if2Var4.x0) {
                float f22 = bf2Var2.be;
                f4 += f22;
                f20 += f22;
            }
            float f23 = f4;
            boolean V5 = bf2Var2.W5.V5();
            wk9 wk9Var2 = bf2Var2.R;
            if (V5) {
                wk9Var2.getClass();
            }
            if (if2Var4.U0) {
                f20 = le9.e(1.0f, if2Var4.L1, if2Var4.Z0, f20);
            }
            float f24 = f20;
            boolean P32 = bf2Var2.P3();
            RectF rectF = bf2Var2.i4;
            im imVar2 = bf2Var2.X0;
            if (P32) {
                if (bf2Var2.F7) {
                    i6 = bf2Var2.w2() ? bf2Var2.getCommentButtonHeight() : cm.M(41.3f);
                } else {
                    i6 = 0;
                }
                int i12 = -i6;
                if (bf2Var2.W5.W5()) {
                    bf2Var2.G3();
                    d2 = bf2Var2.a2(1.0f, 1);
                } else {
                    d2 = bf2Var2.d2("paintChatTimeBackground");
                }
                int alpha = d2.getAlpha();
                float f25 = f17;
                j6c.N2.setAlpha((int) (bf2Var2.q4 * 255.0f * f25));
                ug7 ug7Var6 = bf2Var2.W5;
                if (ug7Var6 == null || ug7Var6.D != 4) {
                    f11 = f23;
                    f12 = f25;
                } else {
                    float f26 = imVar2.F() ? 1.0f : imVar2.l1;
                    if (!imVar2.D()) {
                        f26 = 0.0f;
                    }
                    f11 = f23;
                    f12 = cm.U1(0.35f, 1.0f, f26);
                }
                ug7 ug7Var7 = bf2Var2.W5;
                if (ug7Var7 != null && ug7Var7.B0) {
                    pm pmVar = bf2Var2.p0;
                    f12 *= pmVar == null ? 0.0f : pmVar.e();
                }
                d2.setAlpha((int) cyb.C(alpha, bf2Var2.q4, f12, 0.6f));
                if (bf2Var2.o4()) {
                    int M4 = cm.M(8.0f);
                    int i13 = hwa.U0;
                    if (i13 > 2) {
                        i13 -= 2;
                    }
                    M3 = Math.min(M4, cm.M(i13));
                    z16 = hwa.U0 >= 10;
                    c = 2;
                } else {
                    byte b = bf2Var2.P1;
                    if (b != 7 && b != 6 && bf2Var2.W5.D != 19) {
                        int[] iArr = imVar2.a1;
                        c = 2;
                        M3 = Math.min(cm.M(8.0f), Math.max(iArr[2], iArr[3]));
                        z16 = hwa.U0 >= 10;
                    } else {
                        c = 2;
                        int M5 = cm.M(4.0f);
                        ug7 ug7Var8 = bf2Var2.W5;
                        M3 = M5 + ((ug7Var8 == null || !ug7Var8.R2()) ? 0 : cm.M(8.0f));
                        z16 = false;
                    }
                }
                ug7 ug7Var9 = bf2Var2.W5;
                float M6 = f11 + ((ug7Var9 == null || !ug7Var9.R2()) ? 0 : cm.M(-6.0f));
                if (bf2Var2.m0 != 0) {
                    M6 -= cm.M(18.0f);
                }
                float M7 = M6 - cm.M(z16 ? 6.0f : 4.0f);
                ug7 ug7Var10 = bf2Var2.W5;
                float M8 = (ug7Var10 == null || !ug7Var10.R2()) ? 0.0f : cm.M(2.0f);
                int i14 = M3;
                if (bf2Var2.P1 != 7 || ((ug7Var2 = bf2Var2.W5) != null && ug7Var2.k4())) {
                    photoBottom = bf2Var2.getPhotoBottom() + bf2Var2.z0;
                } else {
                    photoBottom = f21 - ((1.0f - bf2Var2.getVideoTranscriptionProgress()) * (wk9Var2.i(if2Var4.L1) + cm.M(bf2Var2.M ? 4.0f : 5.0f)));
                }
                float f27 = photoBottom;
                float M9 = f27 - cm.M(23.0f);
                float max = Math.max(cm.M(17.0f), j6c.N2.getTextSize() + cm.M(5.0f));
                if (bf2Var2.P1 != 7 || bf2Var2.w2() || bf2Var2.getVideoTranscriptionProgress() != 0.0f || (((ug7Var = bf2Var2.W5) != null && ug7Var.k4()) || !wk9Var2.p)) {
                    wk9Var = wk9Var2;
                    i7 = i14;
                } else {
                    max = cm.M(18.0f);
                    wk9Var = wk9Var2;
                    canvas2.translate(Math.min(imVar2.q() + cm.M(55.0f), (bf2Var2.l7 - cm.M(18.0f)) - ((M8 * 2.0f) + (f3 + cm.M((z16 ? 12 : 8) + (bf2Var2.W5.T3() ? 20 : 0))))) - M7, imVar2.w() - (M9 + max));
                    i7 = (int) (max / 2.0f);
                }
                float f28 = M7 - M8;
                float f29 = M8 + M7 + f3;
                int i15 = z16 ? 12 : 8;
                if (bf2Var2.W5.T3()) {
                    f13 = max;
                    i8 = (bf2Var2.W5.D == 19 ? 4 : 0) + 20;
                } else {
                    f13 = max;
                    i8 = 0;
                }
                rectF.set(f28, M9, f29 + cm.M(i15 + i8), M9 + f13);
                lo5 lo5Var = bf2Var2.d6;
                if (lo5Var != null) {
                    lo5Var.c(canvas2, rectF, i7);
                } else if (!ug7.f4(bf2Var2.W5.k)) {
                    if (bf2Var2.W5.x2() && bf2Var2.W5.D != 5) {
                        bf2Var2.H4.rewind();
                        float f30 = i7;
                        bf2Var2.H4.addRoundRect(rectF, f30, f30, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(bf2Var2.H4);
                        ImageReceiver imageReceiver = bf2Var2.W5.t5() ? imVar2 : bf2Var2.Y0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.g(canvas2);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint d22 = bf2Var2.d2("paintChatTimeBackground");
                        int alpha3 = d22.getAlpha();
                        d22.setAlpha((int) (alpha3 * bf2Var2.r4 * 0.4f));
                        canvas2.drawRoundRect(rectF, f30, f30, d22);
                        d22.setAlpha(alpha3);
                    } else {
                        bf2Var2.G3();
                        float f31 = i7;
                        canvas2.drawRoundRect(rectF, f31, f31, d2);
                    }
                }
                d2.setAlpha(alpha);
                float f32 = -staticLayout.getLineLeft(0);
                ug7 ug7Var11 = bf2Var2.W5;
                float M10 = f32 + ((ug7Var11 == null || !ug7Var11.R2()) ? 0 : cm.M(-6.0f));
                if (bf2Var2.W5.V5()) {
                    wk9Var.getClass();
                }
                if ((!dg2.T(bf2Var2.Ja) || bf2Var2.Ja.megagroup) && (bf2Var2.W5.k.flags & 1024) == 0 && bf2Var2.Fa == null && !bf2Var2.w6) {
                    i4 = i12;
                    if2Var = if2Var4;
                    str = "paintChatTimeBackground";
                    f21 = f21;
                    imVar = imVar2;
                    z17 = false;
                    c2 = 6;
                    f14 = M10;
                    f17 = f25;
                    c3 = 4;
                } else {
                    float lineWidth = (bf2Var2.V9 - staticLayout.getLineWidth(0)) + M10;
                    wk9Var.getClass();
                    int b2 = if2Var4.b();
                    int i16 = if2Var4.b2;
                    if (i16 >= 0 && i16 != b2 && !bf2Var2.Sb) {
                        bf2Var2.B0(i16, b2, z);
                    }
                    boolean z22 = bf2Var2.Sb;
                    if (z22) {
                        b2 = bf2Var2.Pb;
                    }
                    boolean z23 = (b2 & 4) != 0;
                    boolean z24 = (b2 & 8) != 0;
                    if (z22) {
                        int i17 = bf2Var2.Qb;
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
                        if2Var3 = if2Var4;
                        f15 = lineWidth;
                        str = "paintChatTimeBackground";
                        imVar = imVar2;
                        c2 = 6;
                        i4 = i12;
                        boolean z25 = z20;
                        z17 = z21;
                        float f34 = M6;
                        c3 = 4;
                        bf2Var2.S0(canvas2, z19, z25, f21, f25, f33, f34, 1.0f - bf2Var2.Rb, z2);
                        boolean z26 = z19;
                        boolean z27 = z23;
                        boolean z28 = z24;
                        bf2Var2.S0(canvas, z27, z28, f21, f25, f33, f34, bf2Var2.Rb, z2);
                        f21 = f21;
                        f16 = f34;
                        z18 = z27;
                        f17 = f25;
                        if (!bf2Var2.W5.T3()) {
                            if (!z26 && !z25) {
                                bf2Var2.C1(canvas, f17, f33, f16, 1.0f - bf2Var2.Rb, z2);
                            }
                            if (!z18 && !z28) {
                                bf2Var2.C1(canvas, f17, f33, f16, bf2Var2.Rb, z2);
                            }
                        }
                    } else {
                        if2Var3 = if2Var4;
                        float f35 = M6;
                        f15 = lineWidth;
                        boolean z29 = z23;
                        str = "paintChatTimeBackground";
                        boolean z30 = z24;
                        imVar = imVar2;
                        c2 = 6;
                        c3 = 4;
                        i4 = i12;
                        z17 = false;
                        if (!bf2Var2.W5.T3() && !z29 && !z30) {
                            bf2Var2.C1(canvas, f25, i4, f35, 1.0f, z2);
                        }
                        bf2Var2 = this;
                        bf2Var2.S0(canvas, z29, z30, f21, f25, i4, f35, 1.0f, z2);
                        f21 = f21;
                        f16 = f35;
                        z18 = z29;
                        f17 = f25;
                    }
                    if (bf2Var2.W5.T3()) {
                        canvas2 = canvas;
                        bf2Var2.C1(canvas2, f17, i4, f16, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    if2Var = if2Var3;
                    if2Var.b2 = if2Var3.b();
                    if (z18 && z && bf2Var2.getParent() != null) {
                        ((View) bf2Var2.getParent()).invalidate();
                    }
                    f14 = f15;
                }
                canvas2.save();
                float f36 = f24 + f14;
                bf2Var2.S9 = f36;
                float M11 = (f27 - cm.M(7.3f)) - staticLayout.getHeight();
                bf2Var2.T9 = M11;
                canvas2.translate(f36, M11);
                g3(canvas);
                staticLayout.draw(canvas2);
                canvas2.restore();
                j6c.N2.setAlpha(255);
                c6 = z17;
                z3 = z16;
            } else {
                if2Var = if2Var4;
                imVar = imVar2;
                str = "paintChatTimeBackground";
                c = 2;
                c2 = 6;
                c3 = 4;
                if (bf2Var2.W5.v4()) {
                    i3 = -cm.M(48.0f);
                    if (bf2Var2.k7) {
                        i3 -= cm.M(4.0f);
                    }
                } else {
                    if (bf2Var2.F7) {
                        i2 = bf2Var2.w2() ? bf2Var2.getCommentButtonHeight() : cm.M(43.0f);
                    } else {
                        i2 = 0;
                    }
                    i3 = -i2;
                }
                i4 = i3;
                if (bf2Var2.z2()) {
                    M = bf2Var2.getCompactNameTimeY();
                } else {
                    M = ((f21 - cm.M((bf2Var2.I || bf2Var2.H) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i4;
                }
                float f37 = -staticLayout.getLineLeft(0);
                if (bf2Var2.W5.V5()) {
                    wk9Var2.getClass();
                }
                if ((!dg2.T(bf2Var2.Ja) || bf2Var2.Ja.megagroup) && (bf2Var2.W5.k.flags & 1024) == 0 && bf2Var2.Fa == null && !if2Var.G && !bf2Var2.w6 && !if2Var.C) {
                    c4 = 0;
                    f5 = M;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f37;
                    wk9Var2.getClass();
                    int b3 = if2Var.b();
                    int i18 = if2Var.b2;
                    if (i18 >= 0 && i18 != b3 && !bf2Var2.Sb) {
                        bf2Var2.B0(i18, b3, z);
                    }
                    boolean z31 = bf2Var2.Sb;
                    if (z31) {
                        b3 = bf2Var2.Pb;
                    }
                    boolean z32 = (b3 & 4) != 0;
                    boolean z33 = (b3 & 8) != 0;
                    if (z31) {
                        int i19 = bf2Var2.Qb;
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
                        bf2Var2.S0(canvas2, z35, z5, f21, f39, f38, f23, 1.0f - bf2Var2.Rb, z2);
                        boolean z36 = z5;
                        boolean z37 = z32;
                        boolean z38 = z33;
                        bf2Var2.S0(canvas, z37, z38, f21, f39, f38, f23, bf2Var2.Rb, z2);
                        f21 = f21;
                        f6 = f23;
                        z4 = z37;
                        f17 = f39;
                        if (!bf2Var2.W5.T3()) {
                            if (!z35 && !z36) {
                                bf2Var2.C1(canvas, f17, f38, f6, 1.0f - bf2Var2.Rb, z2);
                            }
                            if (!z4 && !z38) {
                                bf2Var2.C1(canvas, f17, f38, f6, bf2Var2.Rb, z2);
                            }
                        }
                    } else {
                        c5 = 0;
                        boolean z39 = z32;
                        boolean z40 = z33;
                        f5 = M;
                        if (!bf2Var2.W5.T3() && !z39 && !z40) {
                            bf2Var2.C1(canvas, f17, i4, f23, 1.0f, z2);
                        }
                        bf2Var2 = this;
                        float f40 = f17;
                        bf2Var2.S0(canvas, z39, z40, f21, f40, i4, f23, 1.0f, z2);
                        f21 = f21;
                        f6 = f23;
                        z4 = z39;
                        f17 = f40;
                    }
                    if (bf2Var2.W5.T3()) {
                        canvas2 = canvas;
                        bf2Var2.C1(canvas2, f17, i4, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    if2Var.b2 = if2Var.b();
                    if (z4 && z && bf2Var2.getParent() != null) {
                        ((View) bf2Var2.getParent()).invalidate();
                    }
                    f37 = lineWidth2;
                    c4 = c5;
                }
                canvas2.save();
                if (if2Var.U0 && if2Var.L1 != 1.0f) {
                    if (if2Var.V0 != null) {
                        canvas2.translate(f24 + f37, f5);
                        int alpha4 = j6c.N2.getAlpha();
                        j6c.N2.setAlpha((int) (alpha4 * if2Var.L1));
                        if2Var.V0.draw(canvas2);
                        j6c.N2.setAlpha(alpha4);
                        if2Var.W0.draw(canvas2);
                    } else {
                        int alpha5 = j6c.N2.getAlpha();
                        canvas2.save();
                        canvas2.translate(if2Var.h1 + f37, f5);
                        float f41 = alpha5;
                        j6c.N2.setAlpha((int) ((1.0f - if2Var.L1) * f41));
                        if2Var.W0.draw(canvas2);
                        canvas2.restore();
                        canvas2.translate(f24 + f37, f5);
                        j6c.N2.setAlpha((int) (f41 * if2Var.L1));
                        staticLayout.draw(canvas2);
                        j6c.N2.setAlpha(alpha5);
                    }
                } else {
                    float f42 = f24 + f37;
                    bf2Var2.S9 = f42;
                    bf2Var2.T9 = f5;
                    canvas2.translate(f42, f5);
                    g3(canvas);
                    staticLayout.draw(canvas2);
                }
                canvas2.restore();
                z3 = c4 == 1 ? 1 : 0;
                c6 = c4;
            }
            int i20 = i4;
            if (bf2Var2.W5.T3()) {
                int b4 = if2Var.b();
                int i21 = if2Var.b2;
                if (i21 >= 0 && i21 != b4 && !bf2Var2.Sb) {
                    bf2Var2.B0(i21, b4, z);
                }
                if (bf2Var2.Sb) {
                    b4 = bf2Var2.Pb;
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
                if (bf2Var2.jd != 0.0f) {
                    canvas2.save();
                    f10 = 0.0f;
                    canvas2.translate(0.0f, bf2Var2.jd);
                    r15 = true;
                } else {
                    f10 = 0.0f;
                    r15 = c6;
                }
                if (bf2Var2.Sb) {
                    int i22 = bf2Var2.Qb;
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
                        if2Var2 = if2Var;
                        f8 = f10;
                        z6 = z12;
                        c7 = 7;
                        c8 = 1;
                        bf2Var2.y1(canvas2, z10, z7, z6, z14, f9, z3, i20, f21, bf2Var2.Rb, true, z2);
                    } else {
                        f8 = f10;
                        if2Var2 = if2Var;
                        c7 = 7;
                        c8 = 1;
                        float f43 = i20;
                        bf2Var2.y1(canvas, z11, z43, z13, z15, f9, z3, f43, f21, 1.0f - bf2Var2.Rb, false, z2);
                        z6 = z12;
                        bf2Var2.y1(canvas, z10, z7, z6, z14, f9, z3, f43, f21, bf2Var2.Rb, false, z2);
                    }
                    bf2Var = this;
                    canvas2 = canvas;
                } else {
                    f8 = f10;
                    if2Var2 = if2Var;
                    c7 = 7;
                    c8 = 1;
                    canvas2 = canvas;
                    y1(canvas2, z8, z7, z6, z9, f9, z3, i20, f21, 1.0f, false, z2);
                    bf2Var = this;
                }
                if (r15 != false) {
                    canvas2.restore();
                }
                if2Var2.b2 = if2Var2.b();
                if (z && z6 && bf2Var.getParent() != null) {
                    ((View) bf2Var.getParent()).invalidate();
                }
            } else {
                bf2Var = bf2Var2;
                f8 = 0.0f;
                c7 = 7;
                c8 = 1;
            }
            canvas2.restore();
            if (bf2Var.wa != null) {
                if (bf2Var.ua == f8 || bf2Var.va == f8) {
                    bf2Var.y();
                }
                bf2Var.Aa.rewind();
                RectF rectF2 = cm.P;
                im imVar3 = imVar;
                rectF2.set(imVar3.O0, imVar3.P0, imVar3.v(), imVar3.w());
                int[] iArr2 = imVar3.a1;
                float f44 = iArr2[c6];
                float[] fArr = bf2Var.Ba;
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
                Path path = bf2Var.Aa;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF2, fArr, direction);
                canvas2.save();
                canvas2.clipPath(bf2Var.Aa);
                bf2Var.Aa.rewind();
                rectF2.set(bf2Var.ua - cm.M(12.0f), bf2Var.va - cm.M(8.0f), bf2Var.ua + j6c.F3.getIntrinsicWidth() + cm.M(14.0f) + bf2Var.wa.getWidth() + cm.M(12.0f), bf2Var.va + bf2Var.wa.getHeight() + cm.M(8.0f));
                bf2Var.Aa.addRoundRect(rectF2, cm.M(32.0f), cm.M(32.0f), direction);
                canvas2.clipPath(bf2Var.Aa, Region.Op.DIFFERENCE);
                if (bf2Var.pa == null) {
                    b7b b7bVar = bf2Var.za;
                    if (b7bVar == null) {
                        b7bVar = new b7b();
                        bf2Var.za = b7bVar;
                    }
                    b7bVar.h(lq2.o(-1, 82));
                    bf2Var.za.setBounds((int) imVar3.O0, (int) imVar3.P0, (int) imVar3.v(), (int) imVar3.w());
                    bf2Var.za.draw(canvas2);
                }
                bf2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, bf2Var.getWidth(), bf2Var.getHeight(), (int) (bf2Var.ta * 255.0f), 31);
                int alpha6 = j6c.c2.getAlpha();
                j6c.c2.setAlpha((int) (alpha6 * 0.7f));
                canvas.drawRoundRect(rectF2, cm.M(32.0f), cm.M(32.0f), j6c.c2);
                j6c.c2.setAlpha(alpha6);
                canvas.translate(bf2Var.ua + cm.M(4.0f), bf2Var.va);
                Drawable drawable = j6c.F3;
                char c10 = c6;
                drawable.setBounds(c10, c10, drawable.getIntrinsicWidth(), j6c.F3.getIntrinsicHeight());
                j6c.F3.draw(canvas);
                canvas.translate(j6c.F3.getIntrinsicWidth() + cm.M(6.0f), f8);
                bf2Var.wa.draw(canvas);
                canvas.restore();
                if (bf2Var.t2 != null && imVar3.U0 && bf2Var.D2 == 0) {
                    int i23 = hwa.U0;
                    if (i23 > c) {
                        M2 = cm.M(i23 - c9);
                        z3 = hwa.U0 >= 10 ? c8 : c10;
                    } else {
                        M2 = cm.M(i23);
                    }
                    int M12 = (int) (imVar3.O0 + cm.M(9.0f));
                    int M13 = (int) (imVar3.P0 + cm.M(6.0f));
                    float M14 = M12 - cm.M(4.0f);
                    float M15 = M13 - cm.M(1.5f);
                    int M16 = cm.M(4.0f) + bf2Var.c2 + M12;
                    if (z3) {
                        f8 = 2.0f;
                    }
                    rectF.set(M14, M15, cm.M(f8) + M16, cm.M(1.5f) + bf2Var.t2.getHeight() + M13);
                    canvas.drawRoundRect(rectF, M2, M2, bf2Var.d2(str));
                    canvas.save();
                    canvas.translate(M12 + (z3 ? c9 : c10), M13);
                    bf2Var.t2.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean A2(ug7 ug7Var) {
        int i = ug7.o1(this.W5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.g6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - ug7Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - ug7Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean A3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.A3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final boolean B(MotionEvent motionEvent) {
        ve2 ve2Var;
        if (this.u9 == null || (ve2Var = this.rb) == null || !ve2Var.b()) {
            return false;
        }
        boolean contains = this.v9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.w9 == null) {
            this.w9 = new v61(this);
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

    public final void B0(int i, int i2, boolean z) {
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
        this.Tb.setInterpolator(i83.f);
        this.Qb = i;
        this.Pb = i2;
        this.Tb.addUpdateListener(new u30((byte) 2, this, z));
        this.Tb.addListener(new a8((byte) 17, this, z));
        this.Sb = true;
        this.Tb.start();
    }

    public final void B1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.B1(android.graphics.Canvas, int):void");
    }

    public boolean B2() {
        if (((isPressed() && this.J6) || ((!this.J6 && this.C6) || this.D6)) && !T3() && !p2()) {
            ug7 ug7Var = this.W5;
            if (ug7Var == null || !ug7Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B3(float f, float f2, float f3, float f4) {
        im imVar = this.X0;
        imVar.h0(f, f2, f3, f4);
        byte b = this.P1;
        if (b != 4 && b != 2) {
            return;
        }
        this.S3 = (int) (imVar.O0 + cm.M(8.0f));
        int M = (int) (imVar.P0 + cm.M(8.0f));
        this.T3 = M;
        int i = this.S3;
        int M2 = cm.M(24.0f) + this.T3;
        this.U0.o(i, M, cm.M(24.0f) + i, M2);
        this.Q3 = (int) fr1.x(imVar.Q0, cm.M(48.0f), 2.0f, f);
        int x = (int) fr1.x(imVar.R0, cm.M(48.0f), 2.0f, imVar.P0);
        this.R3 = x;
        int i2 = this.Q3;
        int i3 = this.R3;
        this.T0.o(i2, x, cm.M(48.0f) + i2, cm.M(48.0f) + i3);
    }

    public final boolean C(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.C(android.view.MotionEvent):boolean");
    }

    public final void C0() {
        ug7 ug7Var;
        ve2 ve2Var;
        TLRPC.WebPage webPage;
        TLRPC.User user;
        TLRPC.MessageMedia messageMedia;
        if (this.W5.x2() && !this.W5.t5()) {
            ug7 ug7Var2 = this.W5;
            if (!ug7Var2.O0) {
                if (this.rb != null && ug7Var2.t4()) {
                    this.rb.T0(this);
                    return;
                } else {
                    S3(this.k1, this.l1);
                    return;
                }
            }
        }
        ug7 ug7Var3 = this.W5;
        int i = ug7Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = ug7Var3.k;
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
                            this.rb.Q1(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !ug7Var3.R2()) {
            ug7 ug7Var4 = this.W5;
            int i3 = ug7Var4.D;
            if (i3 == 12) {
                long j = ug7.o1(ug7Var4.k).user_id;
                if (j != 0) {
                    user = ep7.s1(this.g6).X1(Long.valueOf(j));
                } else {
                    user = null;
                }
                this.rb.X(this, user, this.k1, this.l1);
            } else if (i3 == 5) {
                if (this.U3 != -1) {
                    D0(false);
                } else if (MediaController.x().H(this.W5) && !MediaController.x().G()) {
                    MediaController.x().P(this.W5, true);
                } else {
                    this.rb.c2(this, this.W5);
                }
            } else if (i3 == 8) {
                int i4 = this.U3;
                if (i4 != -1 && (i4 != 1 || !this.F1 || !this.N5)) {
                    if (i4 == 2 || i4 == 0) {
                        D0(false);
                        return;
                    }
                    return;
                }
                this.rb.o0(this, this.k1, this.l1, false);
            } else if (this.P1 != 4 && !ug7Var4.I2(true)) {
                ug7 ug7Var5 = this.W5;
                int i5 = ug7Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.P1;
                    if (b == 1) {
                        if (this.U3 == -1) {
                            this.rb.o0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (ug7Var5.a1 != null) {
                        ve2 ve2Var2 = this.rb;
                        if (ve2Var2 != null) {
                            ve2Var2.o0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.U3 == -1 && (webPage = ug7.o1(ug7Var5.k).webpage) != null) {
                            String str = webPage.embed_url;
                            if (str != null && str.length() != 0) {
                                this.rb.r1(this.W5, webPage.embed_url, webPage.site_name, webPage.description, webPage.url, webPage.embed_width, webPage.embed_height);
                                return;
                            } else {
                                l21.u(getContext(), webPage.url);
                                return;
                            }
                        }
                        return;
                    } else if (this.X1) {
                        if (this.U3 == -1) {
                            this.rb.o0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (Build.VERSION.SDK_INT >= 26 && (ve2Var = this.rb) != null) {
                        if (i5 == 16) {
                            ve2Var.v(this, 0.0f, 0.0f);
                            return;
                        } else {
                            ve2Var.W1(this, this.Y3, this.Z3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.rb.o0(this, this.k1, this.l1, false);
            } else if (this.U3 != -1 && (!this.C1 || (!this.N5 && (((ug7Var = this.W5) == null || !ug7Var.I2(true)) && (!hwa.w0 || !this.F1))))) {
                if (this.C1) {
                    D0(true);
                    return;
                }
                int i6 = this.U3;
                if (i6 == 0 || i6 == 3) {
                    D0(false);
                }
            } else {
                this.rb.o0(this, this.k1, this.l1, false);
            }
        } else {
            int i7 = this.U3;
            if (i7 == -1) {
                this.rb.o0(this, this.k1, this.l1, false);
            } else if (i7 == 0) {
                D0(false);
            }
        }
    }

    public final void C1(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        boolean z2;
        float f5;
        float f6;
        double d;
        boolean z3;
        boolean z4;
        boolean z5;
        Drawable c2;
        float f7;
        float f8;
        float f9;
        boolean z6;
        boolean z7;
        String str;
        Drawable c22;
        float q;
        float f10;
        String str2;
        Drawable c23;
        if (f4 != 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f11 = (f4 * 0.5f) + 0.5f;
        float f12 = f * f4;
        this.R.getClass();
        int alpha = j6c.N2.getAlpha();
        float e2 = e2(f2);
        StaticLayout staticLayout = this.Fa;
        if2 if2Var = this.Hb;
        float f13 = 0.0f;
        if (staticLayout == null && !if2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = if2Var.i1;
            if (z8) {
                f5 = this.X9;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = if2Var.G;
            d = 1.0d;
            if (z9 && if2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && if2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && if2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.Xb || !if2Var.m1) && z8 && !z3) {
                float f15 = if2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = if2Var.L1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            pg7 pg7Var = this.N;
            if (pg7Var != null) {
                og7 og7Var = pg7Var.m;
                if (og7Var.j) {
                    f14 += og7Var.g;
                }
            }
            if (if2Var.x0) {
                f14 += this.be;
            }
            boolean P3 = P3();
            ug7 ug7Var = this.W5;
            if (P3) {
                if (ug7Var.W5()) {
                    c2 = c2("drawableMsgStickerReplies");
                } else {
                    c2 = j6c.V3;
                }
            } else if (!ug7Var.T3()) {
                if (z) {
                    c2 = j6c.L3;
                } else {
                    c2 = j6c.K3;
                }
            } else {
                c2 = c2("drawableMsgOutReplies");
            }
            float q2 = ch0.q(c2, f14, e2, j6c.N2.getTextSize());
            if (z3) {
                f7 = if2Var.L1 * f12;
            } else if (z4) {
                f7 = (1.0f - if2Var.L1) * f12;
            } else {
                f7 = f12;
            }
            c2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, nk4.x(cm.M(3.0f) + q2, this.Ga, 2.0f, f14), c2.getBounds().centerY());
            }
            c2.draw(canvas);
            c2.setAlpha(255);
            if (if2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = q2;
                    j6c.N2.setAlpha((int) ((1.0d - if2Var.L1) * alpha));
                    canvas.translate(f14 + f8 + cm.M(3.0f), e2);
                    if2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = q2;
                }
                j6c.N2.setAlpha((int) (alpha * f7));
            } else {
                f8 = q2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + cm.M(3.0f), e2);
            StaticLayout staticLayout2 = this.Fa;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = if2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.Fa != null) {
                f13 = f8 + this.Ga + cm.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (if2Var.G) {
                j6c.N2.setAlpha(alpha);
            }
            if2Var.K = f14;
        }
        if (this.Ca != null) {
            boolean z10 = if2Var.i1;
            if (z10) {
                f10 = this.X9;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.Xb || !if2Var.m1) && z10) {
                float f18 = if2Var.L;
                float f19 = if2Var.L1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            pg7 pg7Var2 = this.N;
            if (pg7Var2 != null) {
                og7 og7Var2 = pg7Var2.m;
                if (og7Var2.j) {
                    f17 += og7Var2.g;
                }
            }
            if (if2Var.x0) {
                f17 += this.be;
            }
            boolean P32 = P3();
            ug7 ug7Var2 = this.W5;
            if (P32) {
                if (ug7Var2.W5()) {
                    c23 = c2("drawableMsgStickerViews");
                } else {
                    c23 = j6c.U3;
                }
            } else if (!ug7Var2.T3()) {
                if (z) {
                    c23 = j6c.H3;
                } else {
                    c23 = j6c.G3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                c23 = c2(str2);
            }
            float q3 = ch0.q(c23, f17, cm.M(1.5f) + e2, j6c.N2.getTextSize() - cm.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((cm.M(3.0f) + c23.getIntrinsicWidth()) + this.Da) / 2.0f) + f17, c23.getBounds().centerY());
            }
            c23.setAlpha((int) (f12 * 255.0f));
            c23.draw(canvas);
            c23.setAlpha(255);
            if (if2Var.e2 != null) {
                canvas.save();
                j6c.N2.setAlpha((int) ((d - if2Var.L1) * alpha));
                canvas.translate(f17 + q3 + cm.M(3.0f), e2);
                if2Var.e2.draw(canvas);
                canvas.restore();
                j6c.N2.setAlpha((int) (alpha * if2Var.L1));
            }
            canvas.save();
            canvas.translate(f17 + q3 + cm.M(3.0f), e2);
            this.Ca.draw(canvas);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.Da + q3 + cm.M(f6) + f13;
            if (if2Var.e2 != null) {
                j6c.N2.setAlpha(alpha);
            }
            if2Var.M = f17;
        }
        boolean z11 = this.w6;
        if (!z11 && !if2Var.C) {
            return;
        }
        boolean z12 = if2Var.i1;
        if (z12) {
            f9 = this.X9;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = if2Var.C;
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
            float f21 = if2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f22 = if2Var.L1;
                f20 = (f20 * f22) + ((1.0f - f22) * f21);
            }
        }
        pg7 pg7Var3 = this.N;
        if (pg7Var3 != null) {
            og7 og7Var3 = pg7Var3.m;
            if (og7Var3.j) {
                f20 += og7Var3.g;
            }
        }
        if (if2Var.x0) {
            f20 += this.be;
        }
        boolean P33 = P3();
        ug7 ug7Var3 = this.W5;
        if (P33) {
            if (ug7Var3.W5()) {
                c22 = c2("drawableMsgStickerPinned");
            } else {
                c22 = j6c.T3;
            }
        } else if (!ug7Var3.T3()) {
            if (z) {
                c22 = j6c.P3;
            } else {
                c22 = j6c.O3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            c22 = c2(str);
        }
        if (if2Var.C) {
            boolean z14 = this.w6;
            float f23 = if2Var.L1;
            float f24 = f12 * 255.0f;
            if (z14) {
                c22.setAlpha((int) (f24 * f23));
                q = ch0.q(c22, f20, e2, j6c.N2.getTextSize() + cm.M(1.0f));
            } else {
                c22.setAlpha((int) ((1.0f - f23) * f24));
                q = ch0.q(c22, f20, e2, j6c.N2.getTextSize() + cm.M(1.0f));
            }
        } else {
            c22.setAlpha((int) (f12 * 255.0f));
            q = ch0.q(c22, f20, e2, j6c.N2.getTextSize() + cm.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (q / 2.0f) + f20, c22.getBounds().centerY());
        }
        c22.draw(canvas);
        c22.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        if2Var.D = f20;
    }

    public final boolean C2() {
        if (!this.n1 && !this.E6 && !this.D6) {
            return false;
        }
        return true;
    }

    public final void C3(defpackage.ug7 r119, defpackage.pg7 r120, boolean r121, boolean r122, boolean r123, boolean r124) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.C3(ug7, pg7, boolean, boolean, boolean, boolean):void");
    }

    public final boolean D(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.D(android.view.MotionEvent):boolean");
    }

    public final void D0(boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.D0(boolean):void");
    }

    public final void D1(Canvas canvas, float f, Runnable runnable) {
        sf7 sf7Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.X4()) {
            RadialProgress2 radialProgress2 = this.T0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            py6 py6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((cm.X1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * cm.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((cm.X1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * cm.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = cm.P;
            rectF3.set(rectF2);
            rectF3.inset(-cm.M(1.0f), -cm.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (B2()) {
                sf7Var = this.U6;
            } else {
                sf7Var = this.T6;
            }
            py6Var.B = sf7Var;
            radialProgress2.j.B = sf7Var;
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
                canvas2.scale(f4, f4, rectF2.centerX(), cm.U1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.e1 == null) {
                    bi9 bi9Var = new bi9(2131624022, cm.M(32.0f), cm.M(32.0f), true, null);
                    this.e1 = bi9Var;
                    bi9Var.N(this);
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
                    i2 = j6c.u0(i3, this.pc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.f1.setColor(i2);
                this.h1.setColor(i2);
                py6Var.a(false);
                this.f1.setShader(py6Var.d.getShader());
                this.h1.setShader(py6Var.d.getShader());
                rectF3.set(this.e1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.f1);
                this.e1.m(canvas2, this.g1, 0L);
                canvas2.restore();
                canvas2.restore();
                this.h1.setAlpha((int) (255.0f * f3));
                this.h1.setStrokeWidth(cm.M(1.66f));
                RectF rectF4 = this.i4;
                rectF4.set(rectF2);
                rectF4.inset(cm.M(3.0f), cm.M(3.0f));
                qfa qfaVar = this.K4;
                canvas2.drawArc(rectF4, -90.0f, (1.0f - qfaVar.K) * (-360.0f), false, this.h1);
                obc obcVar = this.s5;
                if (obcVar == null) {
                    obcVar = new obc();
                    this.s5 = obcVar;
                }
                obcVar.a((1.0f - qfaVar.K) * (-360.0f), f3, canvas, this.h1, rectF4);
                canvas2 = canvas;
            } else {
                bi9 bi9Var2 = this.e1;
                if (bi9Var2 != null) {
                    bi9Var2.y(true);
                    this.e1 = null;
                    if (this.s5 != null) {
                        this.s5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, cm.M((f * 1.5f) + 10.0f) * f, this.d1);
            canvas2.restore();
            if (this.c1 == null) {
                td1 td1Var = new td1(3);
                this.c1 = td1Var;
                z = false;
                td1Var.g(-1, 0, 0);
                td1 td1Var2 = this.c1;
                td1Var2.i = 14.0f;
                td1Var2.e(10.0f);
                this.c1.a.setStrokeWidth(cm.O(1.5f));
                z2 = true;
                this.c1.f(1, false, false);
                this.c1.j = -cm.O(0.33f);
                this.c1.k = cm.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            td1 td1Var3 = this.c1;
            td1Var3.i = f * 14.0f;
            td1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - cm.M(10.0f), sin - cm.M(10.0f), cm.M(10.0f) + cos, cm.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, cm.M(10.0f) * f, paint);
            td1 td1Var4 = this.c1;
            if (cm.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            td1Var4.d(z2);
            td1 td1Var5 = this.c1;
            td1Var5.n = cos;
            td1Var5.o = sin;
            td1Var5.b(canvas2, f);
            canvas2.restore();
            return;
        }
        runnable.run();
    }

    public final boolean D2() {
        if (this.X5 != null) {
            return this.b6;
        }
        return this.J;
    }

    public void D3(ug7 ug7Var, pg7 pg7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.R0) {
            C3(ug7Var, pg7Var, z, z2, z3, z4);
            return;
        }
        this.X5 = ug7Var;
        this.Y5 = pg7Var;
        this.a6 = z;
        this.Z5 = z2;
        this.b6 = z3;
        this.c6 = z4;
    }

    public final void E0() {
        int i;
        int i2;
        int i3 = this.d4;
        int i4 = this.g6;
        RadialProgress2 radialProgress2 = this.T0;
        if (i3 == 0) {
            this.d4 = 1;
            radialProgress2.n(false, 0.0f);
            ug7 ug7Var = this.W5;
            if (ug7Var != null && !ug7Var.R2()) {
                this.W5.P = true;
            }
            byte b = this.P1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    y0(this.Q1);
                    kj4 H = kj4.H(i4);
                    TLRPC.Document document = this.Q1;
                    ug7 ug7Var2 = this.W5;
                    if (ug7.Y5(ug7Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    H.Z(document, ug7Var2, 2, i2);
                    this.W5.l1 = false;
                }
            } else {
                kj4 H2 = kj4.H(i4);
                TLRPC.Document document2 = this.Q1;
                ug7 ug7Var3 = this.W5;
                if (ug7.Y5(ug7Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                H2.Z(document2, ug7Var3, 2, i);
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
            kj4.H(i4).g(this.Q1);
            radialProgress2.j(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final ke2 E1() {
        ke2 ke2Var = this.Q4;
        if (ke2Var == null) {
            ke2 ke2Var2 = new ke2(this);
            this.Q4 = ke2Var2;
            return ke2Var2;
        }
        return ke2Var;
    }

    public final boolean E2() {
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

    public final void E3(int i) {
        this.h = i;
    }

    @Override
    public final void F(boolean z) {
        boolean z2;
        byte b = this.P1;
        if (b != 3 && b != 5) {
            z2 = false;
        } else {
            z2 = true;
        }
        Y3(true, z2, false);
    }

    public final void F0() {
        ug7 ug7Var = this.W5;
        if (ug7Var != null) {
            ug7Var.L0 = !ug7Var.L0;
            ve2 ve2Var = this.rb;
            if (ve2Var != null) {
                ve2Var.k1(this, true);
            }
        }
    }

    public final ef2 F1() {
        ef2 ef2Var = this.b1;
        if (ef2Var == null) {
            ef2 ef2Var2 = new ef2(this);
            this.b1 = ef2Var2;
            return ef2Var2;
        }
        return ef2Var;
    }

    public final boolean F2(float f) {
        if (this.T6 != null) {
            int i = this.V6;
            if (f >= i && f <= i + this.W6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void F3(int i, int i2) {
        sf7 sf7Var;
        this.O0 = i;
        this.P0 = i2;
        this.Bb = i2;
        if ((this.W5 != null && k2() && this.W5.W5()) || ((sf7Var = this.T6) != null && sf7Var.a != null)) {
            invalidate();
        }
    }

    public final boolean G(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.F7) {
            int x = (int) motionEvent.getX();
            int P1 = (int) P1(motionEvent);
            mg7 mg7Var = this.O;
            if (mg7Var != null) {
                int i = mg7Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof bf2)) {
                            bf2 bf2Var = (bf2) childAt;
                            if (bf2Var.F7 && bf2Var.N == this.N) {
                                int i3 = bf2Var.O.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - bf2Var.getLeft(), (P1(motionEvent) + getTop()) - bf2Var.getTop(), 0);
                                    boolean G = bf2Var.G(obtain);
                                    obtain.recycle();
                                    return G;
                                }
                            }
                        }
                    }
                }
            }
            int action = motionEvent.getAction();
            Drawable[] drawableArr = this.M2;
            if (action == 0) {
                if (this.G7.contains(x, P1)) {
                    if (this.W5.u4()) {
                        this.O2[1] = 2;
                        this.H7 = true;
                        Drawable drawable2 = drawableArr[1];
                        if (drawable2 != null) {
                            drawable2.setHotspot(x, P1);
                            drawableArr[1].setState(this.Q2);
                        }
                        u2();
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.H7) {
                    ve2 ve2Var = this.rb;
                    if (ve2Var != null) {
                        if (this.A6) {
                            ve2Var.Y0(this);
                        } else {
                            ve2Var.D0(this);
                        }
                    }
                    playSoundEffect(0);
                    Drawable drawable3 = drawableArr[1];
                    if (drawable3 != null) {
                        drawable3.setState(StateSet.NOTHING);
                    }
                    this.H7 = false;
                    u2();
                    return false;
                }
            } else if (motionEvent.getAction() == 2 && this.H7 && (drawable = drawableArr[1]) != null) {
                drawable.setHotspot(x, P1);
            }
        }
        return false;
    }

    public final void G0(Canvas canvas, float f) {
        ArrayList arrayList;
        float f2;
        float f3;
        if (this.s3 == null) {
            return;
        }
        float f4 = this.z3;
        float f5 = this.y3;
        if2 if2Var = this.Hb;
        if (if2Var.x0) {
            if (if2Var.D0) {
                f4 -= getTranslationY();
                f3 = if2Var.h0;
            } else if (if2Var.t0) {
                float f6 = if2Var.L1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (if2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * if2Var.s0);
            } else if (!ug7.W4(this.W5.k) || !TextUtils.isEmpty(this.W5.z)) {
                f3 = if2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (if2Var.b1) {
            float f11 = if2Var.L1;
            if (f11 != 1.0f) {
                sg7 sg7Var = if2Var.c1;
                if (sg7Var != null) {
                    arrayList = sg7Var.f;
                } else {
                    arrayList = null;
                }
                ym ymVar = if2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (sg7Var != null) {
                    f2 = sg7Var.e;
                } else {
                    f2 = 0.0f;
                }
                H0(f8, f9, canvas, arrayList, ymVar, false, f12, f2, true);
                sg7 sg7Var2 = this.s3;
                if (sg7Var2 != null) {
                    arrayList2 = sg7Var2.f;
                }
                ArrayList arrayList3 = arrayList2;
                ym ymVar2 = this.Za;
                float f13 = f * if2Var.L1;
                if (sg7Var2 != null) {
                    f10 = sg7Var2.e;
                }
                H0(f8, f9, canvas, arrayList3, ymVar2, true, f13, f10, true);
                return;
            }
        }
        sg7 sg7Var3 = this.s3;
        if (sg7Var3 != null) {
            arrayList2 = sg7Var3.f;
        }
        ArrayList arrayList4 = arrayList2;
        ym ymVar3 = this.Za;
        if (sg7Var3 != null) {
            f10 = sg7Var3.e;
        }
        H0(f8, f9, canvas, arrayList4, ymVar3, true, f, f10, true);
    }

    public final boolean G1(ye2 ye2Var, ci6 ci6Var, Layout layout, int i) {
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
                    ye2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (ye2Var.b != i) {
            return false;
        }
        ci6Var.rewind();
        int spanStart = spanned.getSpanStart(this.G4);
        int spanEnd = spanned.getSpanEnd(this.G4);
        ci6Var.c = true;
        ci6Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, ci6Var);
        ci6Var.a();
        this.E4.l();
        return true;
    }

    public final void G3() {
        H3(getX(), this.Ab, getMeasuredWidth(), this.Bb);
    }

    public final boolean H(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.W5.D == 12) {
            cf2 cf2Var = this.z2;
            if (cf2Var == null) {
                cf2Var = new cf2(this);
                this.z2 = cf2Var;
            }
            bf2 bf2Var = cf2Var.a;
            ug7 ug7Var = bf2Var.W5;
            int[] iArr = bf2Var.Q2;
            Drawable[] drawableArr = bf2Var.M2;
            if (ug7Var.D == 12) {
                int x = (int) motionEvent.getX();
                int P1 = (int) bf2Var.P1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = cf2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < cf2Var.g.size(); i++) {
                            xe2 xe2Var = (xe2) cf2Var.g.get(i);
                            float f = x;
                            float f2 = P1;
                            if (xe2Var.e.contains(f, f2)) {
                                v61 v61Var = xe2Var.f;
                                if (v61Var == null) {
                                    v61Var = new v61(bf2Var);
                                    xe2Var.f = v61Var;
                                }
                                v61Var.c(true);
                                w2a w2aVar = xe2Var.g;
                                if (w2aVar != null) {
                                    w2aVar.setHotspot(f, f2);
                                    xe2Var.g.setState(iArr);
                                }
                                bf2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = P1;
                    if (bf2Var.y2.contains(f3, f4)) {
                        cf2Var.h = true;
                        bf2Var.fb.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        bf2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (cf2Var.h) {
                        if (bf2Var.rb != null) {
                            ArrayList arrayList2 = cf2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                bf2Var.rb.p1(bf2Var, ((xe2) cf2Var.g.get(0)).a);
                            } else {
                                bf2Var.rb.p1(bf2Var, 5);
                            }
                        }
                        bf2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        cf2Var.h = false;
                        bf2Var.fb.c(false);
                        bf2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = cf2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < cf2Var.g.size(); i2++) {
                            xe2 xe2Var2 = (xe2) cf2Var.g.get(i2);
                            v61 v61Var2 = xe2Var2.f;
                            if (v61Var2 != null && v61Var2.i) {
                                ve2 ve2Var = bf2Var.rb;
                                if (ve2Var != null) {
                                    ve2Var.p1(bf2Var, xe2Var2.a);
                                }
                                w2a w2aVar2 = xe2Var2.g;
                                if (w2aVar2 != null) {
                                    w2aVar2.setState(StateSet.NOTHING);
                                }
                                xe2Var2.f.c(false);
                                bf2Var.playSoundEffect(0);
                                bf2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (cf2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, P1);
                        return false;
                    }
                    ArrayList arrayList4 = cf2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= cf2Var.g.size()) {
                                break;
                            }
                            xe2 xe2Var3 = (xe2) cf2Var.g.get(i3);
                            v61 v61Var3 = xe2Var3.f;
                            if (v61Var3 != null && v61Var3.i) {
                                w2a w2aVar3 = xe2Var3.g;
                                if (w2aVar3 != null) {
                                    w2aVar3.setHotspot(x, P1);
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

    public final void H0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.ym r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.H0(float, float, android.graphics.Canvas, java.util.ArrayList, ym, boolean, float, float, boolean):void");
    }

    public final boolean H1(ye2 ye2Var, ci6 ci6Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (G1(ye2Var, ci6Var, ((rg7) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean H2() {
        if (this.X5 != null) {
            return this.c6;
        }
        return this.K;
    }

    public final void H3(float f, float f2, int i, int i2) {
        this.Q.c(i, i2, f, f2 + this.c0 + this.j0 + this.l0);
    }

    public final boolean I(MotionEvent motionEvent) {
        if (this.W5.D3()) {
            int x = (int) motionEvent.getX();
            int P1 = (int) P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                float f2 = this.S9;
                if (f >= f2 && f <= f2 + this.V9) {
                    float f3 = P1;
                    float f4 = this.T9;
                    if (f3 >= f4 && f3 <= f4 + cm.M(20.0f)) {
                        this.p4 = true;
                        invalidate();
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.p4) {
                this.p4 = false;
                playSoundEffect(0);
                this.rb.S0();
                invalidate();
                return true;
            }
        }
        return false;
    }

    public final void I0(Canvas canvas, float f) {
        ev7 ev7Var;
        ug7 ug7Var = this.W5;
        if (ug7Var != null && !ug7Var.v4()) {
            float f2 = this.x0;
            if2 if2Var = this.Hb;
            if (if2Var.m2) {
                float f3 = if2Var.o2;
                float f4 = if2Var.L1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (if2Var.L1 != 1.0f && if2Var.H0 && ((ev7Var = this.bd) == null || !ev7Var.h)) {
                canvas.save();
                sf7 sf7Var = this.T6;
                if (sf7Var != null) {
                    Rect bounds = sf7Var.getBounds();
                    if (this.W5.T3() && !this.I6 && !this.I) {
                        canvas.clipRect(cm.M(4.0f) + bounds.left, cm.M(4.0f) + bounds.top, bounds.right - cm.M(10.0f), bounds.bottom - cm.M(4.0f));
                    } else {
                        canvas.clipRect(cm.M(4.0f) + bounds.left, cm.M(4.0f) + bounds.top, bounds.right - cm.M(4.0f), bounds.bottom - cm.M(4.0f));
                    }
                }
                H0(this.r0, f5, canvas, if2Var.I0, if2Var.P0, false, (1.0f - if2Var.L1) * f, this.W5.x2, false);
                ug7 ug7Var2 = this.W5;
                H0(this.r0, f5, canvas, ug7Var2.B2, this.Za, true, f * if2Var.L1, ug7Var2.x2, false);
                canvas.restore();
            } else {
                ug7 ug7Var3 = this.W5;
                H0(this.r0, f5, canvas, ug7Var3.B2, this.Za, true, f, ug7Var3.x2, false);
            }
        }
        if (N3()) {
            G0(canvas, f);
        }
    }

    public final int I1(int[] iArr, float f, float f2) {
        sg7 sg7Var;
        int i = -1;
        if (this.s3 != null) {
            float f3 = this.y3;
            if (f >= f3) {
                float f4 = this.z3;
                if (f2 >= f4 && f <= f3 + sg7Var.c) {
                    if2 if2Var = this.Hb;
                    if (f2 <= f4 + sg7Var.c(if2Var)) {
                        float voiceHeaderShift = getVoiceHeaderShift();
                        float f5 = 0.0f;
                        if (voiceHeaderShift > 0.0f && f2 < (this.z3 + voiceHeaderShift) - cm.M(4.0f)) {
                            return -1;
                        }
                        float f6 = f2 - this.z3;
                        rg7 rg7Var = null;
                        int i2 = 0;
                        while (i2 < this.s3.f.size()) {
                            rg7 rg7Var2 = (rg7) this.s3.f.get(i2);
                            if (rg7Var != null && rg7Var2.r(this.s3.f, if2Var) > f6) {
                                break;
                            }
                            i2++;
                            rg7Var = rg7Var2;
                        }
                        if (rg7Var != null && rg7Var.e != null) {
                            float f7 = this.y3;
                            if (rg7Var.n()) {
                                f5 = this.s3.e;
                            }
                            float f8 = f - (f7 - f5);
                            int lineForVertical = rg7Var.e.getLineForVertical((int) (f6 - (rg7Var.r(this.s3.f, if2Var) + rg7Var.f)));
                            float lineLeft = rg7Var.e.getLineLeft(lineForVertical);
                            if (f8 >= lineLeft && f8 <= rg7Var.e.getLineWidth(lineForVertical) + lineLeft) {
                                int offsetForHorizontal = rg7Var.e.getOffsetForHorizontal(lineForVertical, f8) + rg7Var.n;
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

    public final boolean I2() {
        int i;
        ug7 ug7Var = this.W5;
        if (ug7Var != null && this.P1 == 3 && this.s3 != null && !this.z1 && this.N == null && ug7Var.Y4()) {
            ve2 ve2Var = this.rb;
            if (ve2Var != null) {
                i = ve2Var.v0();
            } else {
                i = 0;
            }
            if (i > 0 && getMeasuredHeight() >= i * 0.75f) {
                return true;
            }
        }
        return false;
    }

    public final boolean J(MotionEvent motionEvent) {
        float f;
        ve2 ve2Var;
        ug7 ug7Var = this.W5;
        if (ug7Var == null || ug7Var.N0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.m0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float M = timeX - cm.M(f);
        float f3 = this.V9;
        if (this.W5.B0) {
            f2 = 1.0f - this.q4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - cm.M(2.0f);
        int timeY = ((int) getTimeY()) - cm.M(2.0f);
        RectF rectF = cm.P;
        rectF.set(M2, timeY, cm.M(16.0f) + M2 + this.V9, cm.M(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), P1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.o0 == null) {
                    this.o0 = new v61(this);
                }
                this.Hc = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.Hc = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.Hc && (ve2Var = this.rb) != null) {
                ve2Var.Y1(this);
            }
            this.Hc = false;
        } else if (motionEvent.getAction() == 3) {
            this.Hc = false;
        }
        v61 v61Var = this.o0;
        if (v61Var != null) {
            v61Var.c(this.Hc);
        }
        return this.Hc;
    }

    public final void J0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.J0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final void J1() {
        ug7 ug7Var = this.X5;
        if (ug7Var == null) {
            ug7Var = this.W5;
        }
        ug7 ug7Var2 = ug7Var;
        this.W5 = null;
        D3(ug7Var2, this.N, this.I, this.H, this.J, false);
    }

    public final boolean J2() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message;
        ug7 ug7Var = this.W5;
        if (!ug7Var.l2) {
            if (ug7.B0(ug7Var.k) != 489000 || (message = this.W5.k) == null || message.fwd_from == null) {
                if (!this.W5.v4() && !this.W5.A3()) {
                    if (!this.m6 || this.B6) {
                        TLRPC.Message message2 = this.W5.k;
                        if (message2 == null || (messageFwdHeader = message2.fwd_from) == null || (peer = messageFwdHeader.from_id) == null || message2.via_bot_id == 0 || gl3.n(peer) != gl3.n(this.W5.k.peer_id)) {
                            if (!y2()) {
                                if (!this.B6 || this.W5.D != 0) {
                                    if (!this.H && this.D9 && this.l6) {
                                        if (this.W5.T3()) {
                                            if ((this.W5.E4() && this.W5.t3()) || this.W5.j2) {
                                                return true;
                                            }
                                        } else {
                                            return true;
                                        }
                                    }
                                    if (!this.W5.D3() || this.W5.k.fwd_from.from_id != null) {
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

    public final void J3(float f, float f2, boolean z) {
        float f3;
        boolean z2;
        if (this.f != z) {
            this.f = z;
            M();
            if (z) {
                invalidate();
            }
        }
        im imVar = this.X0;
        float f4 = f - imVar.P0;
        float measuredHeight = f2 - (getMeasuredHeight() - imVar.w());
        float f5 = imVar.R0;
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
        imVar.D1 = z2;
    }

    public final boolean K(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.W1) {
            ef2 F1 = F1();
            bf2 bf2Var = F1.a;
            boolean z = bf2Var.W1;
            ArrayList arrayList = bf2Var.O5;
            ji6 ji6Var = bf2Var.A4;
            if (z) {
                int x = (int) motionEvent.getX();
                int P1 = (int) bf2Var.P1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (bf2Var.R1 && bf2Var.B1 && bf2Var.U3 != -1 && x >= (i2 = bf2Var.Q3) && x <= cm.M(48.0f) + i2 && P1 >= (i3 = bf2Var.R3) && P1 <= cm.M(48.0f) + i3 && bf2Var.T0.i.q != 4) {
                        bf2Var.V3 = true;
                        bf2Var.invalidate();
                        return true;
                    } else if (bf2Var.R1 && bf2Var.X0.G(x, P1)) {
                        F1.v = true;
                        return true;
                    } else if (bf2Var.s2 == null || P1 < bf2Var.b2) {
                        return false;
                    } else {
                        try {
                            int M = x - ((bf2Var.s0 + cm.M(10.0f)) + bf2Var.d2);
                            int i4 = P1 - bf2Var.b2;
                            int lineForVertical = bf2Var.s2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = bf2Var.s2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = bf2Var.s2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + bf2Var.s2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) bf2Var.W5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof arc) && !arc.h) || cm.D1()) {
                                return false;
                            }
                            ni6 ni6Var = bf2Var.x4;
                            if (ni6Var == null || ni6Var.i != clickableSpanArr[0]) {
                                ji6Var.l(ni6Var, true);
                                ni6 ni6Var2 = new ni6(clickableSpanArr[0], bf2Var.pc, f, i4, 0);
                                bf2Var.x4 = ni6Var2;
                                if (bf2Var.W5.T3()) {
                                    i = j6c.xc;
                                } else {
                                    i = j6c.we;
                                }
                                ni6Var2.d(j6c.u0(i, bf2Var.pc));
                                bf2Var.B0 = -10;
                                bf2Var.B4 = 2;
                                try {
                                    ci6 b = bf2Var.x4.b();
                                    int[] Z1 = Z1(spannable, bf2Var.x4.i);
                                    b.d(bf2Var.s2, Z1[0], 0.0f);
                                    bf2Var.s2.getSelectionPath(Z1[0], Z1[1], b);
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                                ji6Var.a(bf2Var.x4, 2);
                            }
                            bf2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (bf2Var.B4 != 2 && !F1.v && !bf2Var.V3) {
                        bf2Var.m3(2);
                        return false;
                    } else if (bf2Var.V3) {
                        bf2Var.V3 = false;
                        bf2Var.playSoundEffect(0);
                        bf2Var.D0(false);
                        bf2Var.invalidate();
                        return false;
                    } else {
                        ni6 ni6Var3 = bf2Var.x4;
                        if (ni6Var3 != null) {
                            CharacterStyle characterStyle = ni6Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                l21.u(bf2Var.getContext(), ((URLSpan) bf2Var.x4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(bf2Var);
                            }
                            bf2Var.m3(2);
                            return false;
                        }
                        F1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            vq0 vq0Var = (vq0) arrayList.get(i5);
                            if (nzb.c(vq0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                bf2Var.playSoundEffect(0);
                                bf2Var.rb.I0(bf2Var, vq0Var.i);
                                bf2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        bf2Var.m3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean K0() {
        ug7 ug7Var;
        if (this.qc && (ug7Var = this.W5) != null && ug7Var.T3() && j6c.u0(j6c.ob, this.pc) != 0) {
            return true;
        }
        return false;
    }

    public final boolean K2(ug7 ug7Var) {
        TLRPC.MessageFwdHeader messageFwdHeader = ug7Var.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
            ve2 ve2Var = this.rb;
            if (ve2Var == null || ve2Var.K()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void K3(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        d1a d1aVar;
        if2 if2Var;
        rg7 rg7Var;
        ug7 ug7Var;
        this.Rc = i;
        this.Tc = i2;
        this.Uc = i3;
        this.O0 = i4;
        this.P0 = i5;
        this.Wc = f2;
        this.Vc = f;
        this.Bb = i5;
        this.Cb = i6;
        this.Db = i7;
        this.Sc = i8;
        if ((!this.O5.isEmpty() || (this.s != null && (ug7Var = this.W5) != null && ug7Var.D == 27)) && this.Ab != f2) {
            invalidate();
        }
        this.Ab = f2;
        if (i3 != this.P0 || f != this.Q0) {
            this.Q0 = f;
            this.P0 = i3;
        }
        if (this.W5 != null && k2() && this.W5.W5()) {
            invalidate();
        }
        ug7 ug7Var2 = this.W5;
        if (ug7Var2 != null && ug7Var2.B2 != null) {
            int i11 = i - this.x0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.W5.B2.size();
                if2Var = this.Hb;
                if (i12 >= size || ((rg7) this.W5.B2.get(i12)).r(this.W5.B2, if2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.W5.B2.size()) {
                float r = ((rg7) this.W5.B2.get(i13)).r(this.W5.B2, if2Var);
                float l = rg7Var.f + r + rg7Var.l(if2Var) + rg7Var.h;
                float f3 = i11;
                if (s2(r, l, f3, i11 + i2)) {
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
                        xm xmVar = (xm) this.Za.a.get(i17);
                        if (xmVar != null && xmVar.n) {
                            float y = (0.0f - getY()) - xmVar.r;
                            float y2 = (this.h - getY()) - xmVar.r;
                            Rect rect = xmVar.e;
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
        ug7 ug7Var3 = this.W5;
        if (ug7Var3 != null && (d1aVar = ug7Var3.y2) != null) {
            ArrayList arrayList = d1aVar.g;
            int i18 = i - this.x0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                yz9 yz9Var = (yz9) arrayList.get(i21);
                if (yz9Var.W || yz9Var.X) {
                    float f4 = yz9Var.S;
                    float f5 = i18 + i2;
                    if (s2(f4, yz9Var.J() + f4, i18, f5)) {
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
                af2 af2Var = (af2) arrayList2.get(i24);
                int i25 = af2Var.b + this.tb;
                if (s2(i25, i25 + af2Var.c, this.Rc, i10 + this.Tc)) {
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
        if (Math.abs(voiceHeaderShift - this.Ud) >= 0.5f) {
            this.Ud = voiceHeaderShift;
            invalidate();
        }
        if (this.d9) {
            if (Math.abs(this.o9 - Math.max(Math.min(cm.M(4.0f) + (-this.Sc), this.m9 - cm.M(42.0f)), cm.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        wk9 wk9Var = this.R;
        int i26 = wk9Var.c;
        boolean s2 = s2(i26, i26 + wk9Var.m, this.Rc, i9 + this.Tc);
        if (this.b5 != s2) {
            this.b5 = s2;
            invalidate();
        }
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            invalidate();
            t2();
        }
    }

    public final boolean L0(android.graphics.Canvas r35, boolean r36, boolean r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.L0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final ColorFilter L1(int i, int i2) {
        ColorFilter[] colorFilterArr = this.fe;
        if (colorFilterArr == null) {
            this.ge = new int[3];
            colorFilterArr = new ColorFilter[3];
            this.fe = colorFilterArr;
        }
        if (i2 != this.ge[i] || colorFilterArr[i] == null) {
            this.ge[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.fe[i];
    }

    public final boolean L2(defpackage.ug7 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.L2(ug7):boolean");
    }

    public final void L3(int r21, defpackage.ug7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.L3(int, ug7):void");
    }

    public final void M() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.M():void");
    }

    public void M0(Canvas canvas) {
        if (!this.W5.O0 && this.la != 1.0f) {
            im imVar = this.X0;
            int[] iArr = imVar.a1;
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
            RectF rectF = cm.P;
            rectF.set(imVar.O0, imVar.P0, imVar.v(), imVar.w());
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
            if (this.W5.t5()) {
                imVar.g(canvas);
            } else {
                float f5 = imVar.O0;
                float f6 = imVar.P0;
                float f7 = imVar.Q0;
                float f8 = imVar.R0;
                ImageReceiver imageReceiver = this.Y0;
                imageReceiver.h0(f5, f6, f7, f8);
                imageReceiver.r0(imVar.a1);
                imageReceiver.g(canvas);
            }
            N0(canvas);
            canvas.restore();
        }
    }

    public final boolean M2() {
        if (this.X5 != null) {
            return this.a6;
        }
        return this.I;
    }

    public final void M3() {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.W5.T3()) {
            TextPaint textPaint = j6c.i2;
            int i5 = j6c.Qc;
            textPaint.setColor(j6c.u0(i5, this.pc));
            j6c.r2.setColor(j6c.u0(i5, this.pc));
            j6c.j2.setColor(j6c.u0(i5, this.pc));
            j6c.k2.setColor(j6c.u0(i5, this.pc));
            j6c.l2.setColor(j6c.u0(i5, this.pc));
            TextPaint textPaint2 = j6c.r2;
            TextPaint textPaint3 = j6c.T2;
            TextPaint textPaint4 = j6c.U2;
            TextPaint textPaint5 = j6c.i2;
            TextPaint textPaint6 = j6c.j2;
            TextPaint textPaint7 = j6c.k2;
            TextPaint textPaint8 = j6c.l2;
            int u0 = j6c.u0(j6c.Sc, this.pc);
            textPaint8.linkColor = u0;
            textPaint7.linkColor = u0;
            textPaint6.linkColor = u0;
            textPaint5.linkColor = u0;
            textPaint4.linkColor = u0;
            textPaint3.linkColor = u0;
            textPaint2.linkColor = u0;
        } else {
            TextPaint textPaint9 = j6c.i2;
            int i6 = j6c.Pc;
            textPaint9.setColor(j6c.u0(i6, this.pc));
            j6c.r2.setColor(j6c.u0(i6, this.pc));
            j6c.j2.setColor(j6c.u0(i6, this.pc));
            j6c.k2.setColor(j6c.u0(i6, this.pc));
            j6c.l2.setColor(j6c.u0(i6, this.pc));
            TextPaint textPaint10 = j6c.r2;
            TextPaint textPaint11 = j6c.T2;
            TextPaint textPaint12 = j6c.U2;
            TextPaint textPaint13 = j6c.i2;
            TextPaint textPaint14 = j6c.j2;
            TextPaint textPaint15 = j6c.k2;
            TextPaint textPaint16 = j6c.l2;
            int u02 = j6c.u0(j6c.Rc, this.pc);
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
            qe2 qe2Var = this.J4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.W5.T3()) {
                        int u03 = j6c.u0(j6c.hc, this.pc);
                        int u04 = j6c.u0(j6c.ic, this.pc);
                        int i7 = j6c.kc;
                        qe2Var.f(u03, u04, j6c.u0(i7, this.pc), j6c.u0(i7, this.pc), j6c.u0(j6c.jc, this.pc));
                    } else if (this.U1 && this.w8 != null) {
                        int b2 = j6c.b(j6c.u0(j6c.fe, this.pc), this.w8.h());
                        int b3 = j6c.b(j6c.u0(j6c.ge, this.pc), this.w8.h());
                        int i8 = j6c.ie;
                        qe2Var.f(b2, b3, j6c.b(j6c.u0(i8, this.pc), this.w8.h()), j6c.b(j6c.u0(i8, this.pc), this.w8.h()), j6c.b(j6c.u0(j6c.he, this.pc), this.w8.h()));
                    } else {
                        int u05 = j6c.u0(j6c.fe, this.pc);
                        int u06 = j6c.u0(j6c.ge, this.pc);
                        int i9 = j6c.ie;
                        qe2Var.f(u05, u06, j6c.u0(i9, this.pc), j6c.u0(i9, this.pc), j6c.u0(j6c.he, this.pc));
                    }
                }
            } else {
                boolean T3 = this.W5.T3();
                qfa qfaVar = this.K4;
                if (T3) {
                    int u07 = j6c.u0(j6c.lc, this.pc);
                    int u08 = j6c.u0(j6c.nc, this.pc);
                    int u09 = j6c.u0(j6c.mc, this.pc);
                    qfaVar.p = u07;
                    qfaVar.q = u08;
                    qfaVar.r = u09;
                    int u010 = j6c.u0(j6c.hc, this.pc);
                    int u011 = j6c.u0(j6c.ic, this.pc);
                    int i10 = j6c.kc;
                    qe2Var.f(u010, u011, j6c.u0(i10, this.pc), j6c.u0(i10, this.pc), j6c.u0(j6c.jc, this.pc));
                } else if (this.U1 && this.w8 != null) {
                    int b4 = j6c.b(j6c.u0(j6c.je, this.pc), this.w8.h());
                    int b5 = j6c.b(j6c.u0(j6c.le, this.pc), this.w8.h());
                    int b6 = j6c.b(j6c.u0(j6c.ke, this.pc), this.w8.h());
                    qfaVar.p = b4;
                    qfaVar.q = b5;
                    qfaVar.r = b6;
                    int b7 = j6c.b(j6c.u0(j6c.fe, this.pc), this.w8.h());
                    int b8 = j6c.b(j6c.u0(j6c.ge, this.pc), this.w8.h());
                    int i11 = j6c.ie;
                    qe2Var.f(b7, b8, j6c.b(j6c.u0(i11, this.pc), this.w8.h()), j6c.b(j6c.u0(i11, this.pc), this.w8.h()), j6c.b(j6c.u0(j6c.he, this.pc), this.w8.h()));
                } else {
                    int u012 = j6c.u0(j6c.je, this.pc);
                    int u013 = j6c.u0(j6c.le, this.pc);
                    int u014 = j6c.u0(j6c.ke, this.pc);
                    qfaVar.p = u012;
                    qfaVar.q = u013;
                    qfaVar.r = u014;
                    int u015 = j6c.u0(j6c.fe, this.pc);
                    int u016 = j6c.u0(j6c.ge, this.pc);
                    int i12 = j6c.ie;
                    qe2Var.f(u015, u016, j6c.u0(i12, this.pc), j6c.u0(i12, this.pc), j6c.u0(j6c.he, this.pc));
                }
            }
        }
        ug7 ug7Var = this.W5;
        if (ug7Var.D == 5) {
            TextPaint textPaint17 = j6c.N2;
            if (w2()) {
                if (this.W5.T3()) {
                    i3 = j6c.dc;
                } else {
                    i3 = j6c.Yd;
                }
            } else {
                i3 = j6c.Tc;
            }
            int u017 = j6c.u0(i3, this.pc);
            boolean B2 = B2();
            ug7 ug7Var2 = this.W5;
            if (B2) {
                if (ug7Var2.T3()) {
                    i4 = j6c.Yb;
                } else {
                    i4 = j6c.Zd;
                }
            } else if (ug7Var2.T3()) {
                i4 = j6c.dc;
            } else {
                i4 = j6c.Yd;
            }
            textPaint17.setColor(lq2.f(getVideoTranscriptionProgress(), u017, j6c.u0(i4, this.pc)));
        } else if (this.I6) {
            if (ug7Var.W5()) {
                j6c.N2.setColor(j6c.u0(j6c.Tc, this.pc));
            } else {
                j6c.N2.setColor(j6c.u0(j6c.Vd, this.pc));
            }
        } else if (ug7Var.T3()) {
            TextPaint textPaint18 = j6c.N2;
            if (B2()) {
                i2 = j6c.Yb;
            } else {
                i2 = j6c.dc;
            }
            textPaint18.setColor(j6c.u0(i2, this.pc));
        } else {
            TextPaint textPaint19 = j6c.N2;
            if (B2()) {
                i = j6c.Zd;
            } else {
                i = j6c.Yd;
            }
            textPaint19.setColor(j6c.u0(i, this.pc));
        }
    }

    public final boolean N(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.N(android.view.MotionEvent):boolean");
    }

    public void N0(Canvas canvas) {
        if (this.pa == null) {
            return;
        }
        canvas.save();
        im imVar = this.X0;
        canvas.translate(imVar.O0, imVar.P0);
        this.pa.c(canvas, this, (int) imVar.Q0, (int) imVar.R0, imVar.getAlpha(), this.id);
        canvas.restore();
        invalidate();
    }

    public final boolean N2() {
        if (this.X5 != null) {
            return this.Z5;
        }
        return this.H;
    }

    public final boolean N3() {
        pg7 pg7Var;
        ug7 ug7Var = this.W5;
        if (ug7Var != null && !ug7Var.t1 && !ug7Var.v4()) {
            mg7 mg7Var = this.O;
            if ((mg7Var == null || ((pg7Var = this.N) != null && pg7Var.i && (mg7Var.l & 8) == 0)) && !this.Hb.x0) {
                if (!this.x || !ug7.W4(this.W5.k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean O(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.O(android.view.MotionEvent):boolean");
    }

    public final boolean O0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        ug7 ug7Var;
        ve2 ve2Var;
        String str;
        boolean c = nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.g6;
        if (!c && !nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (nzb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                noa B = noa.B(i2);
                ug7 ug7Var2 = this.W5;
                if (ug7Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ug7.B0(ug7Var2.k));
                    sb.append("_");
                    sb.append(ug7Var2.f1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (ve2Var = this.rb) != null && ve2Var.j1(this, 3) && TextUtils.equals(this.rb.P0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            noa B2 = noa.B(i2);
            if (this.W5 != null && keyboardButtonProto != null) {
                if (nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(ug7.B0(ug7Var.k) + "_" + ug7Var.f1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
            }
        }
        return false;
    }

    public final sf7 O1(boolean z) {
        boolean z2;
        if (z) {
            mg7 mg7Var = this.O;
            if (mg7Var != null && (mg7Var.l & 8) == 0 && this.N.i && !this.M) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean T3 = this.W5.T3();
            boolean z3 = this.I6;
            if (T3) {
                if (!z3 && !this.M && !z2) {
                    this.T6 = i3("drawableMsgOut");
                } else {
                    this.T6 = i3("drawableMsgOutMedia");
                }
            } else if (!z3 && !this.M && !z2) {
                this.T6 = (sf7) c2("drawableMsgIn");
            } else {
                this.T6 = (sf7) c2("drawableMsgInMedia");
            }
        }
        this.T6.g();
        return this.T6;
    }

    public final boolean O2() {
        if (this.Xb && this.Yb) {
            return true;
        }
        return false;
    }

    public final boolean O3() {
        if (!x2()) {
            if ((this.N == null || (this.O.l & 4) != 0) && !this.U1) {
                ug7 ug7Var = this.W5;
                if (ug7Var != null) {
                    if (!ug7Var.j2 && !ug7Var.v4()) {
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

    public final boolean P() {
        return kj4.H(this.g6).l(getFilename());
    }

    public final void P0(float r8, android.graphics.Canvas r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.P0(float, android.graphics.Canvas, boolean):void");
    }

    public final float P1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.c0) - this.j0) - this.l0;
    }

    public final boolean P2() {
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.X4()) {
            return false;
        }
        return true;
    }

    public final boolean P3() {
        ug7 ug7Var;
        ug7 ug7Var2;
        byte b = this.Ub;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!w2()) {
            if (!o4() && ((!this.I6 || ((this.s3 != null && !this.z1) || (!this.R.p && ((ug7Var2 = this.W5) == null || (!ug7Var2.R2() && !this.W5.l4()))))) && ((ug7Var = this.W5) == null || ug7Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    public final boolean Q(MotionEvent motionEvent) {
        w2a w2aVar;
        bf2 bf2Var;
        ve2 ve2Var;
        TLRPC.Chat chat;
        int i;
        TLRPC.Chat chat2;
        if (this.E9 && this.p9 != null && (w2aVar = this.b3) != null && (this.Ia != null || this.Ja != null)) {
            boolean contains = w2aVar.getBounds().contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.c3 = contains;
                if (contains) {
                    this.b3.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.b3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.c3 && (ve2Var = this.rb) != null) {
                    if (this.a7) {
                        TLRPC.User user = this.Sa;
                        if (user != null && user.bot_inline_placeholder == null) {
                            ve2Var.t0(this, user.id);
                        } else {
                            String p = muc.p(user);
                            ve2 ve2Var2 = this.rb;
                            if (p == null) {
                                p = this.W5.k.via_bot_name;
                            }
                            ve2Var2.e0(p);
                        }
                    } else {
                        TLRPC.User user2 = this.Ia;
                        if (user2 != null) {
                            ve2Var.X(this, user2, motionEvent.getX(), P1(motionEvent));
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
                                bf2Var = this;
                                ve2Var.P1(bf2Var, chat2, i, this.k1, this.l1, false);
                                bf2Var.b3.setState(StateSet.NOTHING);
                                bf2Var.c3 = false;
                                return bf2Var.c3;
                            }
                        }
                    }
                }
                bf2Var = this;
                bf2Var.b3.setState(StateSet.NOTHING);
                bf2Var.c3 = false;
                return bf2Var.c3;
            }
            bf2Var = this;
            return bf2Var.c3;
        }
        this.c3 = false;
        return false;
    }

    public final void Q0(android.graphics.Canvas r47, defpackage.sg7 r48, boolean r49, boolean r50, float r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.Q0(android.graphics.Canvas, sg7, boolean, boolean, float):void");
    }

    public final String Q1(ug7 ug7Var) {
        if (this.H5) {
            return on6.N0("PsaMessage_" + ug7Var.k.fwd_from.psa_type);
        }
        return on6.M0(2131750519, null);
    }

    public final boolean Q2() {
        ug7 ug7Var;
        if (this.g7 && (ug7Var = this.W5) != null && !ug7Var.T3() && this.O == null && !w2()) {
            return true;
        }
        return false;
    }

    public final void Q3(int i, boolean z, boolean z2) {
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

    public final boolean R(MotionEvent motionEvent) {
        ve2 ve2Var;
        TLRPC.User user;
        TLRPC.Document document;
        if (this.E9 && this.p9 != null && this.b3 != null && ((this.Ia != null || this.Ja != null) && this.Ma != null && this.Pa != null)) {
            boolean contains = this.h3.getBounds().contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.i3 = contains;
                if (contains) {
                    this.h3.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.h3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.i3 && (ve2Var = this.rb) != null && (user = this.Ia) != null) {
                    Drawable drawable = this.Pa.f[0];
                    if (drawable instanceof rm) {
                        document = ((rm) drawable).e;
                    } else {
                        document = null;
                    }
                    ve2Var.y(this, user, document, this.Oa);
                    t2();
                }
                this.h3.setState(StateSet.NOTHING);
                this.i3 = false;
            }
            return this.i3;
        }
        this.i3 = false;
        return false;
    }

    public final void R0(Canvas canvas) {
        ug7 ug7Var;
        float f;
        ug7 ug7Var2 = this.W5;
        if ((ug7Var2 == null || !ug7Var2.v4()) && (ug7Var = this.W5) != null && !ug7Var.s4()) {
            ug7 ug7Var3 = this.W5;
            if (ug7Var3.D != 27 && !ug7Var3.r4() && this.p1 != null) {
                if (this.q1 || this.r1) {
                    mg7 mg7Var = this.O;
                    if (mg7Var != null) {
                        int i = mg7Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    pg7 pg7Var = this.N;
                    if (pg7Var != null && pg7Var.d.size() > 1) {
                        f = (getTop() + this.N.m.f) - getTranslationY();
                    } else {
                        f = y + this.Hb.k0;
                    }
                    canvas.translate(this.i7 - getCompactSideMenuShift(), f + this.jd);
                    this.p1.a(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final float R1(boolean z) {
        float f;
        mh9 mh9Var;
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
        if (!z && (mh9Var = this.u3) != null) {
            return (1.0f - mh9Var.k.e(false, 1.0f)) * f;
        }
        return f;
    }

    public final void R3() {
        im imVar = this.X0;
        S3((imVar.Q0 / 2.0f) + imVar.O0, (imVar.R0 / 2.0f) + imVar.P0);
    }

    @Override
    public final void S(java.lang.String r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.S(java.lang.String):void");
    }

    public final void S0(Canvas canvas, boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, boolean z3) {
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
        if2 if2Var = this.Hb;
        wk9 wk9Var = this.R;
        if (z) {
            if (!this.W5.T3()) {
                ru7 ru7Var = j6c.y3;
                if (P3()) {
                    u0 = j6c.u0(j6c.ed, this.pc);
                } else {
                    if (z3) {
                        i = j6c.zb;
                    } else {
                        i = j6c.ed;
                    }
                    u0 = j6c.u0(i, this.pc);
                }
                ru7Var.a(u0);
                if (P3()) {
                    f7 = (getPhotoBottom() + this.z0) - cm.M(9.0f);
                } else {
                    if (!this.I && !this.H) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - cm.M(f6)) + f3;
                    if (this.Xb && !w2()) {
                        if (this.M) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (wk9Var.i(if2Var.L1) + cm.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.W5.r1) {
                    i2 = cm.M(11.0f);
                }
                ch0.s(ru7Var, f4 + i2, f7 - cm.M(12.0f));
                ru7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, ru7Var.getBounds().centerX(), ru7Var.getBounds().centerY());
                }
                ru7Var.draw(canvas);
                ru7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.W5.T3()) {
            if (!this.W5.r1) {
                i2 = cm.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (P3()) {
                M = (getPhotoBottom() + this.z0) - cm.M(21.5f);
            } else {
                if (!this.I && !this.H) {
                    f12 = 20.5f;
                }
                M = (f - cm.M(f12)) + f3;
                if (this.Xb) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * wk9Var.i(if2Var.L1);
                }
            }
            RectF rectF = this.i4;
            rectF.set(f11, M, cm.M(14.0f) + f11, cm.M(14.0f) + M);
            int alpha = j6c.Z1.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            j6c.Z1.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), j6c.Z1);
            j6c.Z1.setAlpha(alpha);
            Drawable c2 = c2("drawableMsgError");
            ch0.s(c2, f11 + cm.M(6.0f), M + cm.M(2.0f));
            c2.setAlpha(i3);
            c2.draw(canvas);
            c2.setAlpha(255);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final boolean S2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.S2():boolean");
    }

    public final void S3(float f, float f2) {
        bf2 bf2Var;
        im imVar = this.X0;
        this.oa = (float) Math.sqrt(Math.pow(imVar.R0, 2.0d) + Math.pow(imVar.Q0, 2.0d));
        ug7 ug7Var = this.W5;
        if (!ug7Var.O0 && this.la == 0.0f) {
            if (ug7Var.D == 3) {
                ug7Var.M1 = true;
                ug7Var.Q0 = true;
                bf2Var = this;
                bf2Var.C3(ug7Var, this.N, this.I, this.H, this.J, this.K);
                ug7 ug7Var2 = bf2Var.W5;
                ug7Var2.Q0 = false;
                ug7Var2.M1 = false;
                if (bf2Var.N != null) {
                    bf2Var.T0.n(false, 0.0f);
                }
            } else {
                bf2Var = this;
            }
            bf2Var.ma = f;
            bf2Var.na = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(dff.a(bf2Var.oa * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(i83.j);
            duration.addUpdateListener(new h12(bf2Var, (byte) 9));
            duration.addListener(new ue2(bf2Var, (byte) 0));
            duration.start();
        }
    }

    public final boolean T(defpackage.ug7 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.T(ug7):boolean");
    }

    public final void T0(Canvas canvas, float f) {
        int i;
        int i2;
        if (this.Z8 == 3) {
            int M = cm.M(32.0f);
            if (this.v7 != null) {
                this.m9 -= cm.M(18.0f);
                M += cm.M(18.0f);
            }
            float f2 = this.l9;
            float f3 = this.m9 + M;
            RectF rectF = this.i4;
            rectF.set(f2, this.m9, cm.M(32.0f) + f2, f3);
            G3();
            float M2 = cm.M(16.0f);
            float M3 = cm.M(16.0f);
            int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i3 == 0 && this.c9) {
                i = 2;
            } else {
                i = 1;
            }
            canvas.drawRoundRect(rectF, M2, M3, a2(f, i));
            Drawable P0 = j6c.P0("drawableCommentSticker");
            if (w2()) {
                Drawable drawable = this.ld;
                if (drawable == null) {
                    drawable = P0.getConstantState().newDrawable().mutate();
                    this.ld = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.Na, this.pc), PorterDuff.Mode.SRC_IN));
                P0 = this.ld;
            }
            ch0.s(P0, this.l9 + cm.M(4.0f), this.m9 + cm.M(4.0f));
            if (i3 != 0) {
                P0.setAlpha((int) (f * 255.0f));
                P0.draw(canvas);
                P0.setAlpha(255);
            } else {
                P0.draw(canvas);
            }
            if (this.v7 != null) {
                TextPaint textPaint = j6c.y2;
                if (w2()) {
                    i2 = j6c.Na;
                } else {
                    i2 = j6c.Id;
                }
                textPaint.setColor(j6c.u0(i2, this.pc));
                j6c.y2.setAlpha((int) (f * 255.0f));
                if2 if2Var = this.Hb;
                if (if2Var.V) {
                    if (if2Var.W != null) {
                        canvas.save();
                        j6c.y2.setAlpha((int) ((1.0d - if2Var.L1) * 255.0d * f));
                        canvas.translate(this.l9 + ((cm.M(32.0f) - if2Var.Y) / 2), this.m9 + cm.M(30.0f));
                        if2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    j6c.y2.setAlpha((int) (if2Var.L1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.l9 + ((cm.M(32.0f) - this.D7) / 2), this.m9 + cm.M(30.0f));
                this.v7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final String T1(long j) {
        TLRPC.Chat M0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.g6;
        if (i > 0) {
            TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(j));
            if (X1 != null) {
                return muc.r(X1);
            }
            return null;
        } else if (i < 0 && (M0 = ep7.s1(i2).M0(Long.valueOf(-j))) != null) {
            return M0.title;
        } else {
            return null;
        }
    }

    public final boolean T2() {
        ug7 ug7Var = this.W5;
        d1a d1aVar = ug7Var.y2;
        if (ug7Var.D == 36 && d1aVar != null) {
            ArrayList arrayList = d1aVar.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof j2a)) {
                return true;
            }
        }
        return false;
    }

    public final boolean T3() {
        ve2 ve2Var;
        if (getCurrentMessagesGroup() == null && (ve2Var = this.rb) != null && ve2Var.e2() != null && this.rb.e2().y(this.W5)) {
            return true;
        }
        return false;
    }

    public final boolean U(MotionEvent motionEvent) {
        byte b;
        mg7 mg7Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!x2() || this.W5.D == 16) && (((b = this.P1) != 5 && b != 1) || (mg7Var = this.O) == null || (mg7Var.l & 4) != 0)) {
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
                int P1 = (int) P1(motionEvent);
                int action = motionEvent.getAction();
                Drawable[] drawableArr = this.M2;
                if (action == 0) {
                    ug7 ug7Var = this.W5;
                    if (ug7Var.D == 16) {
                        boolean O4 = ug7Var.O4();
                        int i4 = this.Y3;
                        if (x >= i4) {
                            if (on6.a0) {
                                M = 0;
                            } else {
                                M = this.j7 - cm.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!O4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= cm.M(i + 30) + i5 && P1 >= this.Z3 - cm.M(14.0f)) {
                                if (P1 <= cm.M(50.0f) + this.Z3) {
                                    this.f4 = true;
                                    this.O2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.Y3;
                                        if (on6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.j7 - cm.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!O4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = cm.M(i2) + i7;
                                        Drawable[] drawableArr2 = j6c.A4;
                                        int w = fr1.w(2, M3, drawableArr2[O4 ? 1 : 0]);
                                        int j = fr1.j(2, this.Z3, drawableArr2[O4 ? 1 : 0]);
                                        drawableArr[0].setBounds(w - cm.M(20.0f), j - cm.M(20.0f), cm.M(20.0f) + w, cm.M(20.0f) + j);
                                        drawableArr[0].setHotspot(x, P1);
                                        drawableArr[0].setState(this.Q2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.Y3 - cm.M(20.0f)) {
                        if (x <= cm.M(20.0f) + this.Y3 && P1 >= this.Z3 - cm.M(4.0f)) {
                            if (P1 <= cm.M(30.0f) + this.Z3) {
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
                        this.rb.W1(this, this.Y3, this.Z3);
                        invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 2 && this.W5.D == 16 && this.f4 && (drawable = drawableArr[0]) != null) {
                    drawable.setHotspot(x, P1);
                }
            }
        }
        return false;
    }

    public final void U0(android.graphics.Canvas r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.U0(android.graphics.Canvas, float):void");
    }

    public final float U1(boolean z) {
        i83 i83Var;
        float f = this.ae;
        ug7 ug7Var = this.W5;
        if (ug7Var != null && !ug7Var.T3()) {
            int i = 0;
            if (z) {
                if (!this.q1) {
                    if (this.r1) {
                        i83Var = i83.i;
                    }
                } else {
                    i83Var = i83.g;
                }
                this.u1 = (int) Math.ceil(i83Var.getInterpolation(this.s1) * cm.M(35.0f));
                if (this.W5.D == 36) {
                    if (cm.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
                        this.u1 = 0;
                    }
                }
            }
            f += this.u1;
            if (w2()) {
                return f + getCompactSideMenuShift();
            }
            if (this.f7 && this.O != null) {
                if (f3()) {
                    i = 48;
                }
                return (cm.M(71 - i) * this.h7) + f;
            }
        }
        return f;
    }

    public final boolean U2() {
        j2a n4 = n4();
        if (n4 != null) {
            long j = this.yc;
            long j2 = 0;
            if (j != 0) {
                mmd mmdVar = n4.j0;
                if (mmdVar != null) {
                    j2 = mmdVar.t;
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

    public final boolean V(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.V(android.view.MotionEvent):boolean");
    }

    public final void V0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.V0(android.graphics.Canvas):void");
    }

    public final ImageReceiver V1(int i) {
        TLRPC.PollAnswer pollAnswer;
        ax8 ax8Var;
        ax8 ax8Var2;
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.D == 17) {
            if (i == -2) {
                hf2 hf2Var = this.A2;
                if (hf2Var != null && (ax8Var2 = hf2Var.m) != null) {
                    return ax8Var2.b;
                }
                return null;
            } else if (i == -3) {
                hf2 hf2Var2 = this.A2;
                if (hf2Var2 != null && (ax8Var = hf2Var2.n) != null) {
                    return ax8Var.b;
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
                        af2 af2Var = (af2) obj;
                        yw8 yw8Var = af2Var.x;
                        if (yw8Var != null && (pollAnswer = af2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return yw8Var.c;
                        }
                    }
                }
            }
        }
        lo5 lo5Var = this.d6;
        if (lo5Var != null) {
            ArrayList arrayList2 = lo5Var.c;
            jo5 jo5Var = lo5Var.b;
            if (jo5Var != null && i >= 0 && i < jo5Var.a.size()) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) lo5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((ko5) arrayList2.get(i3)).J == messageExtendedMedia) {
                        return ((ko5) arrayList2.get(i3)).f;
                    }
                }
                return null;
            }
            return null;
        }
        return this.X0;
    }

    public final void V2(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        a5a a5aVar = this.ea;
        if (a5aVar == null) {
            return;
        }
        a5aVar.f(getRoundVideoTimeline(), Math.max(0, i));
        a5a a5aVar2 = this.ea;
        im imVar = this.X0;
        a5aVar2.a(canvas, bitmap, bitmapShader, imVar.O0, imVar.P0, imVar.Q0, f, i2, i3);
    }

    public final boolean W(MotionEvent motionEvent) {
        qt8 H1;
        ve2 ve2Var = this.rb;
        if (ve2Var == null) {
            H1 = null;
        } else {
            H1 = ve2Var.H1();
        }
        qt8 qt8Var = H1;
        int i = 0;
        if (this.W5 != null) {
            im imVar = this.X0;
            if (imVar.D() && qt8Var != null && !this.W5.x4() && !this.W5.L2() && ((!ug7.Q4(this.W5.k) || this.N5) && !this.Xb && !this.W5.O2() && ((!this.W5.Z2() || ug7.y3(this.W5.k)) && !this.W5.t5()))) {
                ug7 ug7Var = this.W5;
                a7b a7bVar = this.pa;
                if (a7bVar != null) {
                    Integer num = (Integer) a7bVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return qt8Var.b(motionEvent, this, imVar, ug7Var, i);
            }
        }
        return false;
    }

    public final void W0(Canvas canvas) {
        float f;
        bf2 bf2Var;
        Canvas canvas2;
        if (this.Kc || this.Lc) {
            mg7 mg7Var = this.O;
            if (mg7Var == null || (mg7Var.c == 0 && mg7Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                oe.setColor(compactHeaderColor);
                pe.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                if (this.L) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float M = cm.M(f);
                if (this.Kc) {
                    bf2Var = this;
                    canvas2 = canvas;
                    bf2Var.Y0(canvas2, this.Ic, compactLeft, M, compactHeaderColor);
                    M += cm.M(24.0f);
                } else {
                    bf2Var = this;
                    canvas2 = canvas;
                }
                if (bf2Var.Lc) {
                    bf2Var.Y0(canvas2, bf2Var.Jc, compactLeft, M, compactHeaderColor);
                }
            }
        }
    }

    public final float W1(int i) {
        af2 af2Var;
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                int i2 = ((af2) arrayList.get(i)).b;
                int i3 = this.tb;
                float f = i2 + i3;
                if2 if2Var = this.Hb;
                if (if2Var.u2) {
                    float f2 = if2Var.L1;
                    f += ((1.0f - f2) * if2Var.v2) + (i3 * f2);
                    if (this.W5.u5()) {
                        f -= this.tb;
                    }
                }
                if (if2Var.x0) {
                    f += if2Var.k0;
                }
                return f + af2Var.c + cm.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void W2(int i, int i2) {
        mg7 mg7Var = this.O;
        float f = mg7Var.p;
        float f2 = mg7Var.r;
        this.ie = f - f2;
        this.je = f2;
        this.ke = (int) mg7Var.q;
        this.le = (int) ((i * mg7Var.s) / (i2 / 1000.0f));
    }

    public final void W3(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                af2 af2Var = (af2) arrayList.get(i);
                if (this.rb.H0(this, af2Var.t, !af2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long B0 = ug7.B0(this.W5.k);
                    int i2 = this.g6;
                    long M = dg2.M(ep7.s1(i2).M0(Long.valueOf(B0)), ep7.s1(i2).N0(B0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) ug7.n1(this.W5);
                    int i3 = this.g6;
                    ug7.g6(i3, M, tL_messageMediaToDo, af2Var.t.id, !af2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!af2Var.i) {
                        TLObject b2 = ep7.s1(i2).b2(M);
                        af2Var.y.k(b2);
                        af2Var.z.T(b2, af2Var.y, null);
                        af2Var.q = new y2c(gl3.l(b2), 12.0f, null);
                    }
                    this.n7[i].f(-1, !af2Var.i, true);
                    if (this.E3 != null) {
                        if (!this.W5.T3() && ug7.B0(this.W5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.E3.t(on6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(ug7.z0(tL_messageMediaToDo)), gl3.k(ztc.w0, this.W5.a1())), true, true);
                        } else {
                            this.E3.t(on6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(ug7.z0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    af2Var.i = !af2Var.i;
                    invalidate();
                    return;
                }
                this.f5 = false;
            }
        }
    }

    public final void X() {
        ax8 ax8Var;
        ax8 ax8Var2;
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.X3()) {
            hf2 hf2Var = this.A2;
            if (hf2Var != null && (ax8Var2 = hf2Var.n) != null) {
                ax8Var2.c();
            }
            hf2 hf2Var2 = this.A2;
            if (hf2Var2 != null && (ax8Var = hf2Var2.m) != null) {
                ax8Var.c();
            }
        }
    }

    public final float X1(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                int i2 = ((af2) arrayList.get(i)).b;
                int i3 = this.tb;
                float f = i2 + i3;
                if2 if2Var = this.Hb;
                if (if2Var.u2) {
                    float f2 = if2Var.L1;
                    f += ((1.0f - f2) * if2Var.v2) + (i3 * f2);
                    if (this.W5.u5()) {
                        f -= this.tb;
                    }
                }
                if (if2Var.x0) {
                    f += if2Var.k0;
                }
                return f - cm.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final int X2(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.X2(int):int");
    }

    public final void X3() {
        ug7 ug7Var;
        int i;
        boolean z;
        d1a d1aVar;
        ArrayList arrayList;
        if (this.Zc && (ug7Var = this.W5) != null) {
            boolean z2 = false;
            if (ug7Var.X1) {
                i = rm.f();
            } else {
                i = 0;
            }
            sg7 sg7Var = this.s3;
            if (sg7Var != null && (arrayList = sg7Var.f) != null) {
                this.Za = cn.update(i, (View) this, false, this.Za, (ArrayList<rg7>) arrayList);
            } else {
                ve2 ve2Var = this.rb;
                if (ve2Var != null && ve2Var.i()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Za = cn.update(i, this, z, this.Za, this.W5.B2);
            }
            ug7 ug7Var2 = this.W5;
            if (ug7Var2.D == 36 && (d1aVar = ug7Var2.y2) != null) {
                ve2 ve2Var2 = this.rb;
                if (ve2Var2 == null || !ve2Var2.i()) {
                    z2 = true;
                }
                d1aVar.v = z2;
                this.W5.y2.a0(i);
            }
        }
    }

    public final void Y(boolean z) {
        ug7 ug7Var;
        boolean z2;
        ug7 ug7Var2;
        byte[] bArr;
        hf2 hf2Var = this.A2;
        if (hf2Var != null && hf2Var.k != null && (ug7Var = this.W5) != null && ug7Var.X3()) {
            TLRPC.MessageMedia n1 = ug7.n1(this.W5);
            boolean z3 = false;
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) n1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            ox8 ox8Var = this.A2.k;
            if (z2) {
                noa B = noa.B(this.g6);
                if (this.W5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + ug7Var2.E1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            fo0 fo0Var = ox8Var.f;
            if (fo0Var.f != z3) {
                fo0Var.a(z3, z);
            }
        }
    }

    public final void Y0(android.graphics.Canvas r21, defpackage.we2 r22, float r23, float r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.Y0(android.graphics.Canvas, we2, float, float, int):void");
    }

    public final int Y1(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((af2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public final void Y2(boolean z) {
        int currentBackgroundLeft;
        float f;
        int M;
        int extraTextX;
        int i;
        float f2;
        int M2;
        int currentBackgroundLeft2;
        boolean T3 = this.W5.T3();
        int i2 = 0;
        if2 if2Var = this.Hb;
        if (T3) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.V6 + if2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + cm.M(11.0f) + currentBackgroundLeft2;
            this.r0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.V6 + if2Var.h0);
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
                M = cm.M(f);
            }
            extraTextX = currentBackgroundLeft + M + getExtraTextX();
            this.r0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.W1) {
            this.r0 = cm.M(11.0f) + extraTextX;
            int M3 = cm.M(14.0f) + this.tb;
            this.x0 = M3;
            StaticLayout staticLayout = this.j2;
            if (staticLayout != null) {
                this.x0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.X1) {
            int M4 = cm.M(14.0f) + this.tb;
            this.x0 = M4;
            StaticLayout staticLayout2 = this.j2;
            if (staticLayout2 != null) {
                this.x0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.W5.D == 19) {
            this.x0 = cm.M(6.0f) + this.tb;
            if (!this.W5.S3()) {
                this.r0 = getCurrentBackgroundLeft();
            } else {
                this.r0 -= cm.M(4.0f);
            }
        } else {
            int M5 = cm.M(8.0f) + this.tb;
            this.x0 = M5;
            ug7 ug7Var = this.W5;
            float f4 = 2.0f;
            if (ug7Var.D == 36) {
                if (this.z1 && this.s3 != null && T2()) {
                    this.x0 = le9.w(7.0f, this.s3.b(), this.x0);
                } else {
                    d1a d1aVar = this.W5.y2;
                    if (d1aVar != null && d1aVar.X()) {
                        int i3 = this.x0;
                        if (this.tb <= 0) {
                            f4 = -3.0f;
                        }
                        this.x0 = cm.M(f4) + i3;
                    }
                }
            } else {
                if (ug7Var.E2 && (i = hwa.U0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += cm.M(f4);
                    this.x0 = M5;
                }
                if (this.W5.E2 && this.tb > 0) {
                    this.x0 = cm.M(5.0f) + M5;
                }
            }
        }
        if (this.W5.v4()) {
            this.t0 = cm.M(14.0f) + this.x0;
        } else {
            boolean z2 = this.y1;
            int i4 = this.x0;
            if (z2) {
                this.t0 = cm.M(10.0f) + i4;
                this.x0 = le9.w(13.0f, this.Z1, this.x0);
                if (this.x2 && !this.X1 && !this.W5.A3()) {
                    this.x0 = cm.M(44.0f) + this.x0;
                }
            } else {
                this.t0 = cm.M(10.0f) + this.W5.d6(if2Var) + i4;
            }
        }
        if (this.y1) {
            M2 = cm.M(10.0f) + this.W5.d6(if2Var) + this.x0;
        } else {
            int i5 = this.t0 + this.Z1;
            if (this.x2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int M6 = cm.M(f2) + i5;
            if (this.Z1 <= 0) {
                f3 = -8.0f;
            }
            M2 = cm.M(f3) + M6;
        }
        this.u0 = M2;
        this.s0 = this.r0;
        if (this.W5.x2 != 0.0f && this.Y7 != null) {
            int M7 = this.j7 - cm.M(31.0f);
            ug7 ug7Var2 = this.W5;
            int i6 = M7 - ug7Var2.v2;
            if (!this.k7) {
                int i7 = this.V9;
                if (ug7Var2.T3()) {
                    i2 = 20;
                }
                i6 = wz8.C(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.r0 = (i6 - getExtraTimeX()) + this.r0;
            }
        }
    }

    public final void Y3(boolean r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.Y3(boolean, boolean, boolean):void");
    }

    public final boolean Z(MotionEvent motionEvent) {
        we2 we2Var;
        we2 we2Var2;
        we2 we2Var3;
        we2 we2Var4;
        ve2 ve2Var;
        int i;
        bf2 bf2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.Kc && !this.Lc) {
            if (this.Y7 != null && (ve2Var = this.rb) != null && ve2Var.c0()) {
                float x = motionEvent.getX();
                float P1 = P1(motionEvent);
                boolean W5 = this.W5.W5();
                int i2 = this.c8;
                if (W5) {
                    i = Math.max(this.f8, this.h8) + i2;
                } else {
                    i = this.W6 + i2;
                }
                if (motionEvent.getAction() == 0) {
                    if (x >= this.c8 && x <= i) {
                        float f = this.d8;
                        if (P1 >= f && P1 <= f + this.e8) {
                            this.m8 = true;
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.q8 = x;
                            this.r8 = getY() + P1;
                            w2a w2aVar = this.jb;
                            if (w2aVar != null) {
                                w2aVar.setHotspot(x, P1);
                                this.n8 = false;
                                this.o8 = true;
                                postDelayed(new le2(this, (byte) 4), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            v61 v61Var = this.eb;
                            if (v61Var != null) {
                                v61Var.c(true);
                                this.hb = x;
                                this.ib = P1;
                            }
                            t();
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1) {
                        if (this.m8) {
                            o();
                            this.m8 = false;
                            w2a w2aVar2 = this.jb;
                            if (w2aVar2 != null) {
                                if (!this.n8) {
                                    w2aVar2.setState(new int[]{16842919, 16842910});
                                    post(new le2(this, (byte) 5));
                                } else {
                                    w2aVar2.setState(new int[0]);
                                }
                                this.n8 = false;
                                this.o8 = false;
                                invalidate();
                            }
                            v61 v61Var2 = this.eb;
                            if (v61Var2 != null) {
                                v61Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.Wa;
                            ve2 ve2Var2 = this.rb;
                            if (z) {
                                if (ve2Var2 != null) {
                                    TLRPC.Chat chat = this.Ta;
                                    if (chat != null) {
                                        ve2Var2.P1(this, chat, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                                        bf2Var = this;
                                    } else {
                                        bf2Var = this;
                                        TLRPC.User user = bf2Var.Ra;
                                        if (user != null) {
                                            ve2Var2.X(bf2Var, user, bf2Var.k1, bf2Var.l1);
                                        } else if (bf2Var.Ua != null) {
                                            ve2Var2.Q0(bf2Var);
                                        }
                                    }
                                }
                            } else {
                                bf2Var = this;
                                if (ve2Var2 != null && (bf2Var.W5.G2() || bf2Var.W5.j4() || bf2Var.U7 || ((message = bf2Var.W5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    bf2Var.rb.H(bf2Var, bf2Var.W5.O1(), x, P1, false);
                                }
                            }
                        }
                    } else {
                        bf2Var = this;
                        if (motionEvent.getAction() == 3) {
                            bf2Var.m8 = false;
                            bf2Var.n8 = false;
                            w2a w2aVar3 = bf2Var.jb;
                            if (w2aVar3 != null) {
                                w2aVar3.setState(new int[0]);
                            }
                            bf2Var.invalidate();
                            v61 v61Var3 = bf2Var.eb;
                            if (v61Var3 != null) {
                                v61Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= bf2Var.c8 && x <= i) {
                                float f2 = bf2Var.d8;
                                if (P1 >= f2 && P1 <= f2 + bf2Var.e8) {
                                    if (bf2Var.jb != null && bf2Var.o8) {
                                        if (Math.sqrt(Math.pow((bf2Var.getY() + P1) - bf2Var.r8, 2.0d) + Math.pow(x - bf2Var.q8, 2.0d)) > 0.75d) {
                                            bf2Var.o8 = false;
                                        }
                                    }
                                }
                            }
                            bf2Var.m8 = false;
                            bf2Var.n8 = false;
                            bf2Var.o8 = false;
                            w2a w2aVar4 = bf2Var.jb;
                            if (w2aVar4 != null) {
                                w2aVar4.setState(new int[0]);
                            }
                            bf2Var.invalidate();
                            v61 v61Var4 = bf2Var.eb;
                            if (v61Var4 != null) {
                                v61Var4.c(false);
                            }
                        }
                    }
                    return bf2Var.m8;
                }
                bf2Var = this;
                return bf2Var.m8;
            }
        } else {
            float x2 = motionEvent.getX();
            float P12 = P1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.rb != null) {
                    if (this.Kc && (we2Var4 = this.Ic) != null && G2(we2Var4, x2, P12)) {
                        we2Var2 = this.Ic;
                    } else if (this.Lc && (we2Var3 = this.Jc) != null && G2(we2Var3, x2, P12)) {
                        we2Var2 = this.Jc;
                    } else {
                        we2Var2 = null;
                    }
                    if (we2Var2 != null && (we2Var2.a || this.rb.c0())) {
                        this.Nc = we2Var2;
                        we2Var2.e.c(true);
                        w2a w2aVar5 = we2Var2.k;
                        if (w2aVar5 != null) {
                            w2aVar5.setHotspot(x2, P12);
                            we2Var2.k.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        t();
                        return true;
                    }
                }
            } else if (action == 1) {
                we2 we2Var5 = this.Nc;
                if (we2Var5 != null) {
                    o();
                    k3();
                    playSoundEffect(0);
                    if (we2Var5.a) {
                        TLRPC.Chat chat2 = this.Ta;
                        if (chat2 != null) {
                            this.rb.P1(this, chat2, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                            return true;
                        }
                        TLRPC.User user2 = this.Ra;
                        ve2 ve2Var3 = this.rb;
                        if (user2 != null) {
                            ve2Var3.X(this, user2, this.k1, this.l1);
                            return true;
                        }
                        ve2Var3.Q0(this);
                        return true;
                    }
                    this.rb.H(this, this.W5.O1(), x2, P12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    k3();
                } else if (action == 2 && (we2Var = this.Nc) != null && !G2(we2Var, x2, P12)) {
                    o();
                    k3();
                }
                if (this.Nc != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void Z0(Canvas canvas, we2 we2Var, int i, boolean z) {
        um6 um6Var;
        um6 um6Var2;
        um6 um6Var3;
        if (!z) {
            if (we2Var.n && (um6Var3 = we2Var.m) != null) {
                um6Var3.a();
            }
        } else if (!we2Var.n && (um6Var = we2Var.m) != null) {
            um6Var.c = -1L;
            um6Var.b = -1L;
        }
        we2Var.n = z;
        float[] fArr = we2Var.o;
        RectF rectF = we2Var.d;
        if (!z && ((um6Var2 = we2Var.m) == null || !um6Var2.d())) {
            um6 um6Var4 = we2Var.m;
            if (um6Var4 != null) {
                um6Var4.b = -1L;
                return;
            }
            return;
        }
        um6 um6Var5 = we2Var.m;
        if (um6Var5 == null) {
            um6Var5 = new um6();
            we2Var.m = um6Var5;
            um6Var5.D = true;
            um6Var5.t = 3.5f;
            um6Var5.u = 0.5f;
        }
        um6Var5.h(j6c.p1(0.1f, i), j6c.p1(0.3f, i), j6c.p1(0.3f, i), j6c.p1(1.25f, i));
        Arrays.fill(fArr, cm.M(6.0f));
        RectF rectF2 = cm.P;
        rectF2.set(rectF.left - cm.M(6.0f), rectF.top - cm.M(4.0f), rectF.right + cm.M(6.0f), rectF.bottom + cm.M(4.0f));
        we2Var.m.f(rectF2);
        we2Var.m.j(fArr);
        we2Var.m.x.setStrokeWidth(cm.M(1.0f));
        we2Var.m.draw(canvas);
        invalidate();
    }

    public final void Z3() {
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
        ug7 ug7Var = this.W5;
        int i9 = ug7Var.D;
        float f5 = 0.0f;
        if2 if2Var = this.Hb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.P1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.V1) {
                int i11 = this.V6;
                if (!ug7Var.T3()) {
                    f7 = 17.0f;
                }
                this.y3 = cm.M(f7) + i11 + this.x3;
                int i12 = this.y0 - this.A3;
                if (this.L) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - cm.M(f6)) - this.Z1) - cm.M(17.0f);
                if (this.F7 && this.Z8 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.z3 = cm.U1(M, cm.M(9.0f) + this.tb, d3());
            } else {
                if (this.Xb) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.W5.T3()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.y3 = cm.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.V6;
                    if (!ug7Var.T3() && !this.I6 && !this.M) {
                        f7 = 17.0f;
                    }
                    this.y3 = cm.M(f7) + i13 + this.x3;
                }
                int i14 = this.y0 - this.A3;
                if (this.L) {
                    f6 = 9.0f;
                }
                int M3 = i14 - cm.M(f6);
                if (this.F7 && this.Z8 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                wk9 wk9Var = this.R;
                if (!wk9Var.p) {
                    i6 = wk9Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.z3 = cm.U1(M, cm.M(9.0f) + this.tb, d3());
            }
        } else {
            if (if2Var.g0) {
                f2 = if2Var.n0;
                f3 = if2Var.o0;
                f = if2Var.q0;
            } else {
                im imVar = this.X0;
                float f8 = imVar.O0;
                float f9 = imVar.P0;
                f = imVar.R0;
                f2 = f8;
                f3 = f9;
            }
            this.y3 = f2 + cm.M(5.0f) + this.x3;
            if (w2()) {
                float compactLeft = getCompactLeft() - getExtraTextX();
                if (v2()) {
                    f4 = this.je;
                } else if (this.N != null && this.O != null) {
                    f4 = getLeft();
                } else {
                    f4 = 0.0f;
                }
                this.y3 = compactLeft - f4;
            }
            M = f3 + f + cm.M(6.0f);
            float M4 = f + cm.M(6.0f);
            sg7 sg7Var = this.s3;
            if (sg7Var == null) {
                i = 0;
            } else {
                i = -sg7Var.b();
            }
            this.z3 = cm.U1(M4, i - cm.M(4.0f), d3()) + f3;
            z = false;
        }
        this.y3 += getExtraTextX();
        ug7 ug7Var2 = this.W5;
        if (ug7Var2 != null && (i2 = ug7Var2.D) != 0 && i2 != 24 && !ug7Var2.A3() && !this.W5.v4()) {
            if (z && j2()) {
                this.z3 -= (1.0f - d3()) * (cm.M(16.0f) + this.v0.r);
            }
            if (z) {
                df2 df2Var = this.v0;
                if (df2Var != null) {
                    i4 = df2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = cm.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            sg7 sg7Var2 = this.s3;
            if (sg7Var2 != null) {
                i10 = cm.M(4.0f) + sg7Var2.c(if2Var);
            }
            this.u0 = (int) ((f10 + cm.X1(d3(), i10, cm.M(6.0f))) - if2Var.k0);
        }
        ug7 ug7Var3 = this.W5;
        if (ug7Var3 != null && ug7Var3.D == 17) {
            float f11 = this.z3;
            hf2 hf2Var = this.A2;
            if (hf2Var != null) {
                f5 = hf2Var.q;
            }
            this.z3 = f11 + f5;
        }
    }

    @Override
    public final boolean a() {
        pg7 pg7Var = this.N;
        if ((pg7Var == null || !pg7Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean a0(MotionEvent motionEvent) {
        ug7 ug7Var = this.W5;
        if (ug7Var == null || ug7Var.y2 == null || ug7Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.l0 + this.x0;
        motionEvent.offsetLocation(-this.r0, -topicSeparatorTopPadding);
        d1a d1aVar = this.W5.y2;
        ve2 ve2Var = this.rb;
        d1aVar.E = this;
        d1aVar.F = ve2Var;
        boolean L = d1aVar.L(motionEvent);
        motionEvent.offsetLocation(this.r0, topicSeparatorTopPadding);
        return L;
    }

    public final void a1(Canvas canvas, float f) {
        sg7 sg7Var;
        wk9 wk9Var;
        Paint paint;
        we2 we2Var;
        we2 we2Var2;
        if (w2() && this.W5 != null && f > 0.0f) {
            if (this.he == null) {
                this.he = new Paint(1);
            }
            float compactLeft = getCompactLeft();
            ArrayList arrayList = this.W5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                compactLeft = Math.max(compactLeft, this.r0 + this.W5.v2);
            }
            if (this.s3 != null) {
                compactLeft = Math.max(compactLeft, this.y3 + sg7Var.c);
            }
            if (this.R1) {
                im imVar = this.X0;
                if (imVar.U0) {
                    compactLeft = Math.max(compactLeft, imVar.v());
                }
            }
            if (this.E9 && this.p9 != null) {
                compactLeft = Math.max(compactLeft, getCompactLeft() + this.z9);
            }
            if (this.Kc && (we2Var2 = this.Ic) != null) {
                compactLeft = Math.max(compactLeft, we2Var2.d.right);
            }
            if (this.Lc && (we2Var = this.Jc) != null) {
                compactLeft = Math.max(compactLeft, we2Var.d.right);
            }
            if (!this.R.p) {
                compactLeft = Math.max(compactLeft, wk9Var.b + wk9Var.o);
            }
            if (this.W5.D != 0 && !this.R1) {
                compactLeft = Math.max(compactLeft, getBackgroundDrawableRight() - cm.M(10.0f));
            }
            if (this.U9 != null) {
                compactLeft = Math.max(compactLeft, this.X9 + this.V9);
            }
            float M = cm.M(8.0f);
            RectF rectF = cm.P;
            rectF.set(M, cm.M(2.0f) + getPaddingTop(), Math.min(compactLeft + M, getMeasuredWidth() - M), getMeasuredHeight() - cm.M(2.0f));
            this.he.setColor(j6c.u0(j6c.oa, this.pc));
            this.he.setAlpha((int) (paint.getAlpha() * f));
            float M2 = cm.M(hwa.U0);
            canvas.drawRoundRect(rectF, M2, M2, this.he);
        }
    }

    public Paint a2(float f, int i) {
        return this.Q.b(f, i);
    }

    public final void a4() {
        TLRPC.Chat chat;
        if (this.W5 != null) {
            int i = this.g6;
            ep7 s1 = ep7.s1(i);
            TLRPC.MessageFwdHeader messageFwdHeader = this.W5.k.fwd_from;
            long e = ztc.h(i).e();
            if (messageFwdHeader != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel) && (ug7.B0(this.W5.k) == e || ug7.B0(this.W5.k) == 1271266957)) {
                this.Ja = ep7.s1(i).M0(Long.valueOf(messageFwdHeader.from_id.channel_id));
                return;
            }
            if (messageFwdHeader != null) {
                if (ug7.B0(this.W5.k) == 489000) {
                    long n = gl3.n(messageFwdHeader.from_id);
                    if (n >= 0) {
                        this.Ia = s1.X1(Long.valueOf(n));
                        return;
                    } else {
                        this.Ja = s1.M0(Long.valueOf(-n));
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
                                this.Ia = s1.X1(Long.valueOf(peer2.user_id));
                                return;
                            }
                        }
                        this.Ia = s1.X1(Long.valueOf(j));
                        return;
                    } else if (peer.channel_id != 0) {
                        if (this.W5.o4()) {
                            TLRPC.Peer peer3 = messageFwdHeader.from_id;
                            if (peer3 instanceof TLRPC.TL_peerUser) {
                                this.Ia = s1.X1(Long.valueOf(peer3.user_id));
                                return;
                            }
                        }
                        this.Ja = s1.M0(Long.valueOf(messageFwdHeader.saved_from_peer.channel_id));
                        return;
                    } else {
                        long j2 = peer.chat_id;
                        if (j2 != 0) {
                            TLRPC.Peer peer4 = messageFwdHeader.from_id;
                            if (peer4 instanceof TLRPC.TL_peerUser) {
                                this.Ia = s1.X1(Long.valueOf(peer4.user_id));
                                return;
                            } else {
                                this.Ja = s1.M0(Long.valueOf(j2));
                                return;
                            }
                        }
                        return;
                    }
                } else if ((messageFwdHeader.from_id instanceof TLRPC.TL_peerUser) && (messageFwdHeader.imported || ug7.B0(this.W5.k) == e)) {
                    this.Ia = s1.X1(Long.valueOf(messageFwdHeader.from_id.user_id));
                    return;
                }
            }
            if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.saved_from_name) && (messageFwdHeader.imported || ug7.B0(this.W5.k) == e)) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                this.Ia = tL_user;
                tL_user.first_name = messageFwdHeader.saved_from_name;
            } else if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name) && (messageFwdHeader.imported || ug7.B0(this.W5.k) == e)) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                this.Ia = tL_user2;
                tL_user2.first_name = messageFwdHeader.from_name;
            } else {
                long B0 = ug7.B0(this.W5.k);
                long a1 = this.W5.a1();
                TLRPC.Chat chat2 = null;
                if (gl3.y(a1)) {
                    chat = s1.M0(Long.valueOf(-a1));
                } else {
                    chat = null;
                }
                if (gl3.y(B0)) {
                    chat2 = s1.M0(Long.valueOf(-B0));
                }
                if (gl3.B(ug7.B0(this.W5.k))) {
                    if (this.W5.T3()) {
                        this.Ia = ztc.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat a12 = s1.a1(Integer.valueOf((int) (ug7.B0(this.W5.k) & 4294967295L)));
                    if (a12 != null) {
                        this.Ia = s1.X1(Long.valueOf(a12.user_id));
                    }
                } else if (gl3.D(a1) && (!this.W5.k.post || (chat != null && chat.signature_profiles))) {
                    this.Ia = s1.X1(Long.valueOf(a1));
                } else if (this.W5.k.post && chat2 != null && !chat2.signature_profiles) {
                    this.Ja = chat2;
                } else if (gl3.y(a1)) {
                    this.Ja = chat;
                } else {
                    TLRPC.Message message = this.W5.k;
                    if (message.post) {
                        this.Ja = s1.M0(Long.valueOf(message.peer_id.channel_id));
                    }
                }
            }
        }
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

    public final boolean b0(int i, MotionEvent motionEvent) {
        int i2;
        b7b b7bVar;
        int i3;
        int i4;
        sg7 sg7Var;
        sg7 sg7Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        pg7 pg7Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.W5.E2() && (pg7Var = this.N) != null && !pg7Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof bf2) {
                        bf2 bf2Var = (bf2) childAt;
                        pg7 currentMessagesGroup = bf2Var.getCurrentMessagesGroup();
                        mg7 currentPosition = bf2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.N.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && bf2Var != this) {
                                motionEvent.offsetLocation(getLeft() - bf2Var.getLeft(), getTop() - bf2Var.getTop());
                                boolean b0 = bf2Var.b0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - bf2Var.getLeft()), -(getTop() - bf2Var.getTop()));
                                return b0;
                            }
                        }
                    }
                }
            }
            if (!this.V5) {
                int x = (int) motionEvent.getX();
                int P1 = (int) P1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if2 if2Var = this.Hb;
                if (actionMasked == 0) {
                    int i11 = this.r0;
                    if (x >= i11 && P1 >= (i7 = this.x0)) {
                        ug7 ug7Var = this.W5;
                        if (x <= i11 + ug7Var.v2 && P1 <= ug7Var.d6(if2Var) + i7) {
                            ArrayList arrayList = this.W5.B2;
                            for (int i12 = 0; i12 < arrayList.size() && ((rg7) arrayList.get(i12)).r(this.W5.B2, if2Var) <= P1; i12++) {
                                rg7 rg7Var = (rg7) arrayList.get(i12);
                                if (rg7Var.n()) {
                                    i8 = (int) this.W5.x2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = rg7Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    b7b b7bVar2 = (b7b) obj;
                                    boolean z2 = z;
                                    if (b7bVar2.getBounds().contains((x - this.r0) + i8, (int) ((P1 - this.x0) - rg7Var.r(this.W5.B2, if2Var)))) {
                                        this.U5 = b7bVar2;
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
                            float f3 = P1;
                            float f4 = this.z3;
                            if (f3 >= f4 && f <= f2 + sg7Var.c && f3 <= f4 + sg7Var.c(if2Var)) {
                                ArrayList arrayList3 = this.s3.f;
                                for (int i14 = 0; i14 < arrayList3.size() && ((rg7) arrayList3.get(i14)).r(this.s3.f, if2Var) <= f3; i14++) {
                                    rg7 rg7Var2 = (rg7) arrayList3.get(i14);
                                    if (rg7Var2.n()) {
                                        i6 = (int) this.s3.e;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = rg7Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        b7b b7bVar3 = (b7b) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (b7bVar3.getBounds().contains((int) ((f - this.y3) + i6), (int) ((f3 - this.z3) - rg7Var2.r(this.s3.f, if2Var)))) {
                                            this.U5 = b7bVar3;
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
                            float f8 = P1;
                            float f9 = this.B5;
                            if (f8 > f9 && f6 <= f7 + sg7Var2.c && f8 <= f9 + sg7Var2.c(if2Var)) {
                                ArrayList arrayList6 = this.w3.f;
                                for (int i16 = 0; i16 < arrayList6.size() && ((rg7) arrayList6.get(i16)).r(this.w3.f, if2Var) <= f8; i16++) {
                                    rg7 rg7Var3 = (rg7) arrayList6.get(i16);
                                    if (rg7Var3.n()) {
                                        i5 = (int) this.w3.e;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = rg7Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        b7b b7bVar4 = (b7b) obj3;
                                        if (b7bVar4.getBounds().contains((int) ((f6 - this.A5) + i5), (int) ((f8 - this.B5) - rg7Var3.r(this.w3.f, if2Var)))) {
                                            this.U5 = b7bVar4;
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
                    sg7 sg7Var3 = this.w3;
                    if (sg7Var3 != null) {
                        ArrayList arrayList8 = sg7Var3.f;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            rg7 rg7Var4 = (rg7) obj4;
                            ArrayList arrayList9 = rg7Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((b7b) obj5).getBounds();
                                this.uc.addRect(bounds.left, rg7Var4.r(this.w3.f, if2Var) + bounds.top, bounds.right, rg7Var4.r(this.w3.f, if2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    sg7 sg7Var4 = this.s3;
                    if (sg7Var4 != null) {
                        ArrayList arrayList10 = sg7Var4.f;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            rg7 rg7Var5 = (rg7) obj6;
                            ArrayList arrayList11 = rg7Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((b7b) obj7).getBounds();
                                this.uc.addRect(bounds2.left, rg7Var5.r(this.s3.f, if2Var) + bounds2.top, bounds2.right, rg7Var5.r(this.s3.f, if2Var) + bounds2.bottom, Path.Direction.CW);
                            }
                        }
                    } else {
                        ArrayList arrayList12 = this.W5.B2;
                        if (arrayList12 != null) {
                            int size8 = arrayList12.size();
                            int i22 = 0;
                            while (i22 < size8) {
                                Object obj8 = arrayList12.get(i22);
                                i22++;
                                rg7 rg7Var6 = (rg7) obj8;
                                ArrayList arrayList13 = rg7Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((b7b) obj9).getBounds();
                                    this.uc.addRect(bounds3.left, rg7Var6.r(this.W5.B2, if2Var) + bounds3.top, bounds3.right, rg7Var6.r(this.W5.B2, if2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.uc;
                    RectF rectF = this.i4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.V5 = true;
                    this.U5.q = new le2(this, (byte) 11);
                    sg7 sg7Var5 = this.w3;
                    if (sg7Var5 != null) {
                        ArrayList arrayList14 = sg7Var5.f;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            rg7 rg7Var7 = (rg7) obj10;
                            if (rg7Var7.n()) {
                                i4 = (int) this.w3.e;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = rg7Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((b7b) obj11).j((x - this.A5) + i4, (P1 - rg7Var7.r(this.w3.f, if2Var)) - this.B5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    sg7 sg7Var6 = this.s3;
                    if (sg7Var6 != null) {
                        ArrayList arrayList16 = sg7Var6.f;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            rg7 rg7Var8 = (rg7) obj12;
                            if (rg7Var8.n()) {
                                i3 = (int) this.s3.e;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = rg7Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((b7b) obj13).j((x - this.y3) + i3, (P1 - rg7Var8.r(this.s3.f, if2Var)) - this.z3, sqrt, false);
                                x = x;
                            }
                        }
                    } else {
                        ArrayList arrayList18 = this.W5.B2;
                        if (arrayList18 != null) {
                            int size14 = arrayList18.size();
                            int i28 = 0;
                            while (i28 < size14) {
                                Object obj14 = arrayList18.get(i28);
                                i28++;
                                rg7 rg7Var9 = (rg7) obj14;
                                if (rg7Var9.n()) {
                                    i2 = (int) this.W5.x2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = rg7Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((b7b) obj15).j((x - this.r0) + i2, (P1 - rg7Var9.r(this.W5.B2, if2Var)) - this.x0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof bn9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof bf2) {
                                bf2 bf2Var2 = (bf2) childAt2;
                                ArrayList arrayList20 = bf2Var2.sc;
                                if (bf2Var2.getMessageObject() != null && bf2Var2.getMessageObject().O1() == getMessageObject().f1() && !arrayList20.isEmpty()) {
                                    ((b7b) arrayList20.get(0)).q = new nd2(this, bf2Var2, (byte) 6);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((b7b) obj16).j(b7bVar.getBounds().centerX(), b7bVar.getBounds().centerY(), sqrt, false);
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

    public final void b1(android.graphics.Canvas r55, boolean r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.b1(android.graphics.Canvas, boolean):void");
    }

    public final int b2(int i) {
        return j6c.u0(i, this.pc);
    }

    public a7b b3() {
        return a7b.e(this);
    }

    public final void b4() {
        Window window;
        if (this.Mb == null) {
            Activity X = cm.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                w84 w84Var = new w84(window, new oe2(this));
                this.Mb = w84Var;
                if (this.R0) {
                    w84Var.a();
                }
            }
        }
        w84 w84Var2 = this.Mb;
        if (w84Var2 != null) {
            w84Var2.j();
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        ve2 ve2Var = this.rb;
        if (ve2Var != null) {
            ve2Var.U0(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0(MotionEvent motionEvent) {
        int[] spokenWords = getSpokenWords();
        if (spokenWords != null && this.s3 != null && !this.q1 && !T3()) {
            float x = motionEvent.getX();
            float P1 = P1(motionEvent);
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        this.Ec = -1;
                        return false;
                    }
                    if (this.Ec >= 0) {
                        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                        if (Math.abs(x - this.Fc) > scaledTouchSlop || Math.abs(P1 - this.Gc) > scaledTouchSlop) {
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
                    if (I1(spokenWords, x, P1) == i) {
                        playSoundEffect(0);
                        ug7 ug7Var = this.W5;
                        if (ug7Var != null) {
                            long j = spokenWords[i + 2];
                            MediaController x2 = MediaController.x();
                            if (x2.H(ug7Var)) {
                                x2.g0(ug7Var, j);
                            } else if (this.U3 == 0) {
                                long j2 = ug7Var.f0;
                                if (j2 <= 0) {
                                    j2 = (long) (ug7Var.M0() * 1000.0d);
                                }
                                if (j2 > 0) {
                                    ug7Var.c0 = Utilities.l(((float) j) / ((float) j2));
                                }
                                D0(false);
                            }
                            invalidate();
                            return true;
                        }
                    }
                    return true;
                }
                return false;
            }
            int I1 = I1(spokenWords, x, P1);
            this.Ec = I1;
            this.Fc = x;
            this.Gc = P1;
            if (I1 < 0) {
                return false;
            }
            return true;
        }
        this.Ec = -1;
        return false;
    }

    public final void c1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.c1(android.graphics.Canvas):void");
    }

    public final Drawable c2(String str) {
        Drawable drawable;
        f6c f6cVar = this.pc;
        if (f6cVar != null) {
            drawable = f6cVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return j6c.P0(str);
    }

    public final void c3(ug7 ug7Var) {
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
        pg7 pg7Var;
        TLRPC.Chat M0;
        ug7 primaryMessageObject = getPrimaryMessageObject();
        long a1 = ug7Var.a1();
        boolean z5 = ug7Var.r1;
        int i4 = this.g6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                TLRPC.User X12 = ep7.s1(ug7Var.K1).X1(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (X12 == null) {
                    replace = null;
                } else {
                    replace = muc.r(X12);
                }
            } else {
                TLRPC.Message message2 = ug7Var.k;
                if (message2.post_author != null) {
                    if (this.q6 && ug7Var.a1() == ug7.B0(ug7Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = ug7Var.k.post_author.replace("\n", "");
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
                                replace = on6.M0(2131748905, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", on6.D0().B0().format(date), on6.D0().o0().format(date));
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + on6.M0(2131748905, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!ug7Var.T3() && a1 > 0 && ug7Var.k.post && (X1 = ep7.s1(i4).X1(Long.valueOf(a1))) != null) {
                        replace = gz2.m(0, X1.first_name, X1.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (ug7.B0(ug7Var.k) < j && (M0 = ep7.s1(i4).M0(Long.valueOf(-ug7.B0(ug7Var.k)))) != null && M0.signature_profiles && (ug7Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.W5.u3()) {
            ep7.s1(i4).X1(Long.valueOf(a1));
        }
        boolean B2 = ug7Var.B2();
        if (!ug7Var.r1 && !ug7Var.k.edit_hide) {
            if (this.O != null && (pg7Var = this.N) != null && !pg7Var.d.isEmpty()) {
                this.Ib = false;
                B2 = ((ug7) this.N.d.get(0)).B2();
                if (!((ug7) this.N.d.get(0)).k.edit_hide) {
                    int size = this.N.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        ug7 ug7Var2 = (ug7) this.N.d.get(i6);
                        if ((ug7Var2.k.flags & 32768) != 0 || ug7Var2.d3()) {
                            this.Ib = true;
                            break;
                        }
                    }
                }
            } else {
                if ((ug7Var.k.flags & 32768) == 0 && !ug7Var.d3()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.Ib = z4;
            }
        } else {
            this.Ib = false;
        }
        ug7 ug7Var3 = this.W5;
        boolean z6 = this.Ib;
        pg7 pg7Var2 = this.N;
        if (pg7Var2 != null) {
            ArrayList arrayList = pg7Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                ug7 ug7Var4 = (ug7) arrayList.get(i7);
                if (ug7Var4 != null && (message = ug7Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = ug7Var.k.edit_date;
        }
        String U3 = U3(ug7Var3, ug7Var, z6, i);
        if (this.W5.k.video_processing_pending) {
            U3 = on6.a0(null, null, 2131745450, U3);
        }
        if (replace != null) {
            TLRPC.Message message3 = ug7Var.k;
            if (message3.via_business_bot_id != j) {
                this.Z9 = nk4.q(U3, ", ");
            } else {
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                if (messageFwdHeader2 != null && messageFwdHeader2.imported) {
                    this.Z9 = y40.i(" ", U3);
                } else {
                    this.Z9 = y40.i(", ", U3);
                }
            }
        } else {
            this.Z9 = U3;
        }
        TLRPC.MessageMedia o1 = ug7.o1(this.W5.k);
        if ((o1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) o1).game_outcome != null) {
            TLRPC.MessageMedia o12 = ug7.o1(this.W5.k);
            if ((o12 instanceof TLRPC.TL_messageMediaDice) && (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o12).game_outcome) != null) {
                j5 = tL_messages_emojiGameOutcome.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", fhb.S0(j5), "  ", this.Z9);
            this.Z9 = concat;
            this.Z9 = fhb.a1(concat, 0.55f, cm.M(-0.33f), 1.05f);
        }
        if (ug7.B0(this.W5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            CharSequence concat2 = TextUtils.concat("⭐️", cm.p0((int) j2, 0), "  ", this.Z9);
            this.Z9 = concat2;
            this.Z9 = fhb.g1(false, concat2, 0.8f, null, cm.M(-0.33f), 0.94f);
        }
        TLRPC.Message message4 = this.W5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.Z9 = TextUtils.concat(on6.M0(2131748176, null), ", ", this.Z9);
            } else if (i3 == 15724800) {
                this.Z9 = TextUtils.concat(on6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.Z9);
            } else if (i3 == 7862400) {
                this.Z9 = TextUtils.concat(on6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.Z9);
            } else if (i3 == 2592000) {
                this.Z9 = TextUtils.concat(on6.M0(2131748192, null), ", ", this.Z9);
            } else if (i3 == 1209600) {
                this.Z9 = TextUtils.concat(on6.M0(2131748208, null), ", ", this.Z9);
            } else if (i3 == 604800) {
                this.Z9 = TextUtils.concat(on6.M0(2131748177, null), ", ", this.Z9);
            } else if (i3 == 86400) {
                this.Z9 = TextUtils.concat(on6.M0(2131748207, null), ", ", this.Z9);
            } else {
                this.Z9 = TextUtils.concat(on6.a0(null, null, 2131748178, Integer.valueOf(i3)), ", ", this.Z9);
            }
        }
        TextPaint textPaint = j6c.N2;
        CharSequence charSequence2 = this.Z9;
        if (charSequence2 == null) {
            length = 0;
        } else {
            length = charSequence2.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence2, 0, length));
        this.V9 = ceil;
        this.W9 = ceil;
        ug7 ug7Var5 = this.W5;
        if ((ug7Var5.r1 && ug7Var5.k.date == 2147483646) || ug7Var5.w1) {
            this.V9 = ceil - cm.M(8.0f);
        }
        ve2 ve2Var = this.rb;
        if (ve2Var != null && ve2Var.P() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = ug7Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.Ea = on6.S(null, Math.max(1, message5.views));
            this.Da = (int) Math.ceil(j6c.N2.measureText(S2));
            this.V9 = (int) (this.Da + (((j6c.N2.getTextSize() - cm.M(2.0f)) * j6c.G3.getIntrinsicWidth()) / j6c.G3.getIntrinsicHeight()) + cm.M(10.0f) + this.V9);
        }
        if (ug7Var.D == 20) {
            on6 D0 = on6.D0();
            TLRPC.MessageMedia messageMedia = ug7Var.k.media;
            String a0 = on6.a0(null, null, 2131747017, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.ya = a0;
            this.xa = (int) Math.ceil(j6c.p2.measureText(a0));
        }
        if (this.l6 && this.q6 && ((!this.u6 || this.s6) && B2)) {
            this.Ha = on6.S(null, getRepliesCount());
            this.Ga = (int) Math.ceil(j6c.N2.measureText(S));
            this.V9 = (int) (this.Ga + (((j6c.N2.getTextSize() - cm.M(2.0f)) * j6c.K3.getIntrinsicWidth()) / j6c.K3.getIntrinsicHeight()) + cm.M(10.0f) + this.V9);
        } else {
            this.Ha = null;
        }
        if (this.w6) {
            this.V9 = le9.w(3.0f, j6c.O3.getIntrinsicWidth(), this.V9);
        }
        if (ug7Var.r1) {
            if (ug7Var.r4()) {
                this.V9 = cm.M(18.0f) + this.V9;
            } else if (ug7Var.s4() && ug7Var.k.peer_id.channel_id != j && !ug7Var.E4()) {
                this.V9 = cm.M(18.0f) + this.V9;
            }
        }
        if (this.W5.V5()) {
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
                ve2 ve2Var2 = this.rb;
                if (ve2Var2 != null && ve2Var2.i()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.p0 = new pm(cm.M(14.0f), 23, this, z3);
            }
            if (this.n0 == this.W5.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.p0.g(m14.g(effect.emoticon), z2);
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
            this.n0 = this.W5.f1();
        }
        if (this.m0 != j && !this.W5.w1) {
            this.V9 = cm.M(18.0f) + this.V9;
        }
        if (replace != null) {
            int i8 = this.d7;
            if (i8 == 0) {
                i8 = cm.M(1000.0f);
                this.d7 = i8;
            }
            int i9 = i8 - this.V9;
            if (ug7Var.T3()) {
                if (ug7Var.D == 5) {
                    M = cm.M(20.0f);
                } else {
                    M = cm.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = m14.m(replace, j6c.N2.getFontMetricsInt(), false, null, 0);
            int ceil2 = (int) Math.ceil(j6c.N2.measureText(m, 0, m.length()));
            this.Y9 = Math.min(ceil2, i9);
            if (ceil2 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, j6c.N2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil2;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (ug7Var.k.via_business_bot_id != j) {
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

    public final void c4(ug7 ug7Var) {
        boolean z;
        boolean z2;
        String C;
        int i = 0;
        this.J8 = false;
        if (ug7Var.D == 9 && this.P1 == 1 && !this.R1 && this.N == null && this.O == null) {
            TLRPC.Document F0 = ug7Var.F0();
            int i2 = this.g6;
            ju3 ju3Var = iu8.a;
            if (!ep7.s1(i2).q4.F0.f && F0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(F0.mime_type) || ((C = kj4.C(F0)) != null && C.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = F0.size;
                    if (j > 0 && j <= 2097152 && !iu8.c.containsKey(Long.valueOf(F0.id))) {
                        if (this.I8 == null) {
                            this.I8 = new gu8();
                        }
                        this.P8 = this.j7 - cm.M(11.0f);
                        du8 du8Var = (du8) iu8.b.get(Long.valueOf(F0.id));
                        if (du8Var != null) {
                            try {
                                this.N8 = this.I8.f(du8Var, this.P8);
                                z = true;
                            } catch (Throwable th) {
                                pj4.g(th, true);
                                long j2 = F0.id;
                                iu8.b.remove(Long.valueOf(j2));
                                iu8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.P8;
                            Paint paint = gu8.B;
                            this.N8 = Math.round((i3 * 7.0f) / 5.0f);
                            iu8.b(this.g6, ug7Var, new nd2(this, ug7Var, (byte) 4));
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
                            i = cm.M(6.0f);
                        }
                        this.tb += this.N8 + i;
                        this.J8 = true;
                    }
                }
            }
        }
    }

    @Override
    public final void computeScroll() {
        super.computeScroll();
        ul1 ul1Var = this.s;
        if (ul1Var != null) {
            ul1Var.b();
        }
    }

    @Override
    public final void d(RectF rectF) {
        RectF rectF2 = this.de;
        if (rectF2 != null) {
            rectF.set(rectF2);
        } else {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public final void d0() {
        byte b;
        ug7 ug7Var = this.W5;
        if (ug7Var != null) {
            TLRPC.MessageMedia o1 = ug7.o1(ug7Var.k);
            if ((o1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) o1).game_outcome != null && !this.U) {
                Drawable s = this.X0.s();
                if (s instanceof ai9) {
                    ai9 ai9Var = (ai9) s;
                    if ((ai9Var.o0 != null || ai9Var.a1) && !this.U && (b = ai9Var.N) != 1 && b == 2) {
                        if (!ai9Var.Z0) {
                            float p = ai9Var.p();
                            if (ai9Var.W0 != null) {
                                p = ai9Var.e0 / ai9Var.c1;
                            }
                            if (p <= 0.95f) {
                                return;
                            }
                        }
                        this.U = true;
                        ve2 ve2Var = this.rb;
                        if (ve2Var != null) {
                            ve2Var.k1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void d1(Canvas canvas, float f) {
        if (!this.W5.v4() && !this.W5.L4() && !this.U1 && !this.W1 && !this.X1) {
            return;
        }
        F1().a(canvas, f);
    }

    public final Paint d2(String str) {
        Paint paint;
        f6c f6cVar = this.pc;
        if (f6cVar != null) {
            paint = f6cVar.c(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return j6c.U0(str);
    }

    public final float d3() {
        if2 if2Var = this.Hb;
        boolean z = if2Var.G1;
        boolean z2 = this.z1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return cm.U1(f2, f, if2Var.L1);
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    public final void d4() {
        boolean z;
        String l0;
        double d;
        double d2;
        double d3;
        ax8 ax8Var;
        ax8 ax8Var2;
        ug7 ug7Var = this.W5;
        if (ug7Var != null) {
            se2 se2Var = this.oc;
            if (se2Var != null && se2Var.rewindCount != 0 && se2Var.rewindByBackSeek) {
                ug7Var.b0 = se2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.W5.X3()) {
                hf2 hf2Var = this.A2;
                if (hf2Var != null && (ax8Var2 = hf2Var.m) != null) {
                    ax8Var2.p(true);
                }
                hf2 hf2Var2 = this.A2;
                if (hf2Var2 != null && (ax8Var = hf2Var2.n) != null) {
                    ax8Var.p(true);
                }
            }
            byte b = this.P1;
            qe2 qe2Var = this.J4;
            int i = 0;
            double d4 = 0.0d;
            if (b == 4) {
                if (qe2Var != null) {
                    qe2Var.a();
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
                gn l = this.X0.l();
                if (l != null) {
                    ug7 ug7Var2 = this.W5;
                    int i2 = l.d[4] / 1000;
                    ug7Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = ug7Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !ug7Var2.t5() && ug7.Q4(this.W5.k) && l.s()) {
                        this.rb.d0(this.W5);
                    }
                } else {
                    d3 = 0.0d;
                }
                if (d3 == 0.0d) {
                    d3 = this.W5.M0();
                }
                if (MediaController.x().H(this.W5)) {
                    d3 -= this.W5.b0 * d3;
                } else if (l != null) {
                    if (d3 != 0.0d) {
                        d3 = Math.max(0.0d, d3 - (l.o() / 1000));
                    }
                    if (this.rb != null && l.o() >= 3000) {
                        this.rb.p0();
                    }
                }
                if (this.S4 != d3) {
                    String h0 = cm.h0((int) d3, false, false);
                    this.I3 = (int) Math.ceil(j6c.w2.measureText(h0));
                    this.D3 = new StaticLayout(h0, j6c.w2, this.I3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.S4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Xb;
            qfa qfaVar = this.K4;
            if (z3) {
                if (this.I4) {
                    if (!qfaVar.f) {
                        qfaVar.f(true, this.W5.b0);
                    }
                } else {
                    if (!qe2Var.e) {
                        qe2Var.g(this.W5.b0);
                        qe2Var.q = this.W5.g0;
                    }
                    qe2Var.a();
                }
                TLRPC.Document F0 = this.W5.F0();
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
                long j = this.Qc;
                if (j >= 0) {
                    d2 = j;
                } else if (MediaController.x().H(this.W5)) {
                    d2 = Math.max(0.0d, d2 - this.W5.i0);
                }
                if (this.S4 != d2) {
                    this.S4 = d2;
                    String h02 = cm.h0((int) d2, true, false);
                    this.T4 = (int) Math.ceil(j6c.N2.measureText(h02));
                    this.R4 = new StaticLayout(h02, j6c.N2, this.T4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
                    if (!qfaVar.f) {
                        qfaVar.f(true, this.W5.b0);
                    }
                    z = true;
                } else {
                    if (!qe2Var.e) {
                        qe2Var.g(this.W5.b0);
                        qe2Var.q = this.W5.g0;
                    }
                    qe2Var.i(this.W5);
                    z = false;
                }
                byte b2 = this.P1;
                if (b2 == 5) {
                    z = true;
                }
                if (b2 == 3) {
                    long j2 = this.Qc;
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
                        String h03 = cm.h0((int) d, true, false);
                        this.T4 = (int) Math.ceil(j6c.H2.measureText(h03));
                        this.R4 = new StaticLayout(h03, j6c.H2, this.T4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double M0 = this.W5.M0();
                    if (MediaController.x().H(this.W5)) {
                        i = this.W5.i0;
                    }
                    double d5 = i;
                    if (this.S4 != d5) {
                        this.S4 = d5;
                        this.R4 = new StaticLayout(cm.l0(i, (int) M0), j6c.H2, (int) Math.ceil(j6c.H2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ug7 ug7Var;
        if (i == v18.o1) {
            setSpoilersSuppressed(false);
        } else if (i == v18.n1) {
            setSpoilersSuppressed(true);
        } else if (i == v18.G0) {
            TLRPC.User user = this.Ia;
            if (user != null && user.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.W5);
            }
        } else if (i == v18.n4) {
            invalidate();
        } else if (i == v18.Z2 && (ug7Var = this.W5) != null) {
            TLRPC.MessageMedia messageMedia = ug7Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                D3(ug7Var, this.N, this.I, this.H, this.J, false);
            }
        }
    }

    @Override
    public final void e(float f) {
        ug7 ug7Var = this.W5;
        if (ug7Var == null) {
            return;
        }
        ug7Var.b0 = f;
        MediaController.x().f0(this.W5, f);
        d4();
    }

    public final boolean e0(MotionEvent motionEvent) {
        if (!this.A8 || this.E8 == null || this.gb == null || this.rb == null) {
            return false;
        }
        float x = motionEvent.getX();
        float P1 = P1(motionEvent);
        int action = motionEvent.getAction();
        RectF rectF = this.mb;
        if (action == 0) {
            if (rectF.contains(x, P1)) {
                this.gb.c(true);
                w2a w2aVar = this.D8;
                if (w2aVar != null) {
                    w2aVar.setHotspot(x, P1);
                    this.D8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.gb.i && !rectF.contains(x, P1)) {
                this.gb.c(false);
                w2a w2aVar2 = this.D8;
                if (w2aVar2 != null) {
                    w2aVar2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.gb.i) {
                this.rb.E(this);
            }
            this.gb.c(false);
            w2a w2aVar3 = this.D8;
            if (w2aVar3 != null) {
                w2aVar3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.gb.c(false);
            w2a w2aVar4 = this.D8;
            if (w2aVar4 != null) {
                w2aVar4.setState(new int[0]);
            }
        }
        return this.gb.i;
    }

    public final void e1(float r45, float r46, android.graphics.Canvas r47, java.util.ArrayList r48, float r49, boolean r50, float r51, boolean r52, boolean r53, boolean r54, boolean r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.e1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final float e2(float f) {
        float f2;
        float f3;
        if (z2() && this.U9 != null) {
            return getCompactNameTimeY();
        }
        if (P3() && this.P1 != 7) {
            return ((getPhotoBottom() + this.z0) - cm.M(7.3f)) - this.U9.getHeight();
        }
        int i = this.m7;
        if (!this.I && !this.H) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - cm.M(f2)) - this.U9.getHeight()) + f;
        boolean z = this.Xb;
        if2 if2Var = this.Hb;
        if (z && !w2()) {
            if (this.M) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.R.i(if2Var.L1) + cm.M(f3));
        }
        pg7 pg7Var = this.N;
        if (pg7Var != null) {
            og7 og7Var = pg7Var.m;
            float f4 = M + og7Var.h;
            if (og7Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (if2Var.j0 - if2Var.k0) + M;
    }

    public final boolean e3(int i) {
        if ((this.P6 & i) != 0) {
            return true;
        }
        return false;
    }

    public final void e4() {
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
    public final void f(Canvas canvas, float f) {
        if (this.de == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.ee.rewind();
        this.ee.addRoundRect(this.de, cm.M(8.0f), cm.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.ee);
        if (K0()) {
            canvas.save();
            canvas.translate(0.0f, getPaddingTop());
            L0(canvas, true, false);
            canvas.restore();
        }
        draw(canvas);
        canvas.restore();
    }

    public final boolean f0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.f0(android.view.MotionEvent):boolean");
    }

    public final void f1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        ug7 ug7Var = this.W5;
        if (ug7Var != null && !ug7Var.v4()) {
            float f3 = this.x0;
            if2 if2Var = this.Hb;
            if (if2Var.m2) {
                float f4 = if2Var.o2;
                float f5 = if2Var.L1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (if2Var.L1 != 1.0f && if2Var.H0) {
                canvas.save();
                sf7 sf7Var = this.T6;
                if (sf7Var != null) {
                    Rect bounds = sf7Var.getBounds();
                    if (this.W5.T3() && !this.I6 && !this.I) {
                        canvas.clipRect(cm.M(4.0f) + bounds.left, cm.M(4.0f) + bounds.top, bounds.right - cm.M(10.0f), bounds.bottom - cm.M(4.0f));
                    } else {
                        canvas.clipRect(cm.M(4.0f) + bounds.left, cm.M(4.0f) + bounds.top, bounds.right - cm.M(4.0f), bounds.bottom - cm.M(4.0f));
                    }
                }
                ev7 ev7Var = this.bd;
                if (ev7Var != null && ev7Var.h) {
                    ug7 ug7Var2 = this.W5;
                    e1(this.r0, f, canvas, ug7Var2.B2, ug7Var2.x2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    e1(this.r0, f, canvas, if2Var.I0, if2Var.O0, false, 1.0f - if2Var.L1, true, false, false, false);
                    ug7 ug7Var3 = this.W5;
                    e1(this.r0, f, canvas, ug7Var3.B2, ug7Var3.x2, true, if2Var.L1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = if2Var.E1;
            if (z && this.T6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.y1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float z2 = nk4.z(1.0f, if2Var.L1, this.W5.d6(if2Var) * i2, f3);
                    float f6 = if2Var.o2;
                    if (this.y1) {
                        i3 = 1;
                    }
                    f2 = z2;
                    f = f6 - ((this.W5.d6(if2Var) * i3) * if2Var.L1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = cm.P;
                rectF.set(this.T6.getBounds());
                if (this.W5.T3() && !this.I6 && !this.I) {
                    rectF.left += cm.M(4.0f);
                    M = rectF.right - cm.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += cm.M(4.0f);
                    M = rectF.right - cm.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = if2Var.o2;
                canvas.clipRect(f7, f8, M, this.W5.d6(if2Var) + f8 + cm.M(4.0f));
                ug7 ug7Var4 = this.W5;
                e1(this.r0, f, canvas, ug7Var4.B2, ug7Var4.x2, false, 1.0f - if2Var.L1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.T6.getBounds());
                if (this.W5.T3() && !this.I6 && !this.I) {
                    rectF.left += cm.M(4.0f);
                    M2 = rectF.right - cm.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += cm.M(4.0f);
                    M2 = rectF.right - cm.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.x0, M2, cm.M(4.0f) + this.W5.d6(if2Var) + i);
                ug7 ug7Var5 = this.W5;
                e1(this.r0, f2, canvas, ug7Var5.B2, ug7Var5.x2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            ug7 ug7Var6 = this.W5;
            e1(this.r0, f, canvas, ug7Var6.B2, ug7Var6.x2, true, 1.0f, true, false, false, false);
        }
    }

    public final int f2(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.W4;
            if (i2 < arrayList.size()) {
                TLRPC.TodoItem todoItem = ((af2) arrayList.get(i2)).t;
                if (todoItem != null && todoItem.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final boolean f3() {
        ug7 ug7Var;
        if (!w2()) {
            if (!this.l6 || this.o6 || ((this.N6 && !this.r6) || (ug7Var = this.W5) == null || ug7Var.T3() || !this.W5.r5())) {
                ug7 ug7Var2 = this.W5;
                if (ug7Var2 == null || ug7.B0(ug7Var2.k) != 489000) {
                    ug7 ug7Var3 = this.W5;
                    if (ug7Var3 != null) {
                        if (ug7Var3.l2 || ug7Var3.k.guestchat_via_from != null) {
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

    public final void f4() {
        ug7 ug7Var;
        int i;
        float f;
        int i2;
        float f2;
        int i3;
        if (!this.W5.V5()) {
            return;
        }
        wk9 wk9Var = this.R;
        if (!wk9Var.p) {
            mg7 mg7Var = this.O;
            if (mg7Var != null) {
                int i4 = mg7Var.l;
                if ((i4 & 8) == 0 || (i4 & 1) == 0) {
                    return;
                }
            }
            ug7 ug7Var2 = this.W5;
            int i5 = 0;
            if (ug7Var2.D != 19 && !ug7Var2.L2() && !this.W5.R2()) {
                float f3 = 11.0f;
                if (this.W5.T3()) {
                    wk9Var.b = cm.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Xb) {
                    int M = cm.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.M) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    int M2 = cm.M(cm.X1(getVideoTranscriptionProgress(), 0, i3)) + M;
                    wk9Var.b = M2;
                    wk9Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * cm.M(9.0f)));
                } else {
                    int M3 = cm.M((this.I6 || !this.M) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    wk9Var.b = M3;
                    if (this.I6) {
                        wk9Var.b = M3 - cm.M(9.0f);
                    }
                }
            } else if (this.W5.T3()) {
                wk9Var.b = (getMeasuredWidth() - wk9Var.o) - cm.M(16.0f);
            } else {
                wk9Var.b = getCurrentBackgroundLeft();
            }
            if (w2()) {
                float compactLeft = getCompactLeft();
                if (v2()) {
                    f2 = this.je;
                } else if (this.N != null && this.O != null) {
                    f2 = getLeft();
                } else {
                    f2 = 0.0f;
                }
                wk9Var.b = (int) (compactLeft - f2);
            }
            if (!this.W5.T3() && this.O != null && !w2()) {
                float f4 = wk9Var.b;
                if (f3()) {
                    i2 = 48;
                } else {
                    i2 = 0;
                }
                wk9Var.b = (int) (f4 - (cm.M(64 - i2) * this.h7));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - cm.M(10.0f)) - wk9Var.m;
            wk9Var.c = backgroundDrawableBottom;
            if (this.F7) {
                if (w2()) {
                    i5 = getCommentButtonHeight();
                } else {
                    if (this.W5.D == 29 && h2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i5 = cm.M(f);
                }
            }
            int i6 = backgroundDrawableBottom - i5;
            wk9Var.c = i6;
            if (this.k7 && (!this.N9 || !this.U1 || this.P1 != 3)) {
                wk9Var.c = i6 - cm.M(16.0f);
            }
            if (this.W5.D != 9 && !T2() && this.s3 != null && (((i = (ug7Var = this.W5).D) != 2 && i != 17 && (!ug7Var.S3() || !this.N9 || this.R1)) || ((this.O != null && this.N != null) || this.W5.D == 29))) {
                wk9Var.c -= cm.M(14.0f);
            }
            wk9Var.c += wk9Var.k;
        }
    }

    @Override
    public final void g(float f) {
        ug7 ug7Var = this.W5;
        if (ug7Var == null) {
            return;
        }
        ug7Var.b0 = f;
        ug7Var.i0 = (int) (ug7Var.M0() * f);
        d4();
    }

    public final boolean g0(MotionEvent motionEvent) {
        l4c e2;
        boolean z;
        boolean z2;
        int M;
        int i;
        df2 df2Var;
        int M2;
        int extraTextX;
        int i2;
        pg7 pg7Var;
        ve2 ve2Var = this.rb;
        if (ve2Var != null && (e2 = ve2Var.e2()) != null && (e2.a() || e2.d())) {
            ArrayList arrayList = this.W5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            d1a d1aVar = this.W5.y2;
            if (d1aVar != null && !d1aVar.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || h2() || z2) && ((this.n1 || this.N != null) && (this.N == null || this.rb.I()))) {
                if (this.W5.E2() && (pg7Var = this.N) != null && !pg7Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof bf2) {
                                bf2 bf2Var = (bf2) childAt;
                                pg7 currentMessagesGroup = bf2Var.getCurrentMessagesGroup();
                                mg7 currentPosition = bf2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.N.a && (currentPosition.l & z()) != 0 && (currentPosition.l & 1) != 0) {
                                    e2.c = (int) bf2Var.y3;
                                    e2.d = (int) bf2Var.z3;
                                    e2.a0(bf2Var);
                                    if (bf2Var == this) {
                                        return e2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - bf2Var.getLeft(), getTop() - bf2Var.getTop());
                                    boolean L = e2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - bf2Var.getLeft()), -(getTop() - bf2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    ug7 ug7Var = this.W5;
                    if (ug7Var != null && !ug7Var.t1 && (df2Var = this.v0) != null && df2Var.g != null && P1(motionEvent) >= this.u0) {
                        e2.r0 = false;
                        e2.t0 = true;
                        e2.v0 = false;
                        pg7 pg7Var2 = this.N;
                        if (pg7Var2 != null && !pg7Var2.i) {
                            i2 = (int) this.y3;
                        } else {
                            float f = 12.0f;
                            if (this.W5.T3()) {
                                int extraTextX2 = getExtraTextX() + cm.M(12.0f) + this.V6;
                                if (this.W5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (cm.M(14.0f) + (Math.max(this.f8, this.h8) + extraTextX2)) - cm.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.I6;
                                int i4 = this.V6;
                                if (z3) {
                                    M2 = cm.M(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.M) {
                                        f = 18.0f;
                                    }
                                    M2 = cm.M(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = M2 + extraTextX;
                            }
                        }
                        int M3 = ((int) (i2 + this.Hb.h0)) - cm.M(1.33f);
                        int i5 = this.u0;
                        e2.c = (cm.M(10.0f) + M3) - this.v0.o;
                        e2.d = cm.M(22.0f) + i5;
                    } else {
                        if (z2 && T2()) {
                            if (P1(motionEvent) < this.W5.y2.t() + this.x0) {
                                e2.r0 = false;
                                e2.t0 = false;
                                e2.v0 = true;
                                int i6 = this.r0;
                                int i7 = this.x0;
                                e2.c = i6;
                                e2.d = i7;
                            }
                        }
                        if (h2()) {
                            e2.r0 = false;
                            e2.t0 = false;
                            e2.v0 = false;
                            e2.c = (int) this.y3;
                            e2.d = (int) this.z3;
                        } else {
                            ug7 ug7Var2 = this.W5;
                            if (ug7Var2 != null && !ug7Var2.t1 && this.s2 != null && (!this.y1 ? P1(motionEvent) > this.b2 : P1(motionEvent) < this.x0)) {
                                e2.r0 = true;
                                e2.t0 = false;
                                e2.v0 = false;
                                if (this.W1) {
                                    i = this.s0 - cm.M(10.0f);
                                } else {
                                    boolean z4 = this.X1;
                                    int i8 = this.s0;
                                    if (z4) {
                                        M = cm.M(1.0f);
                                    } else {
                                        M = cm.M(1.0f);
                                    }
                                    i = M + i8;
                                }
                                int M4 = cm.M(10.0f) + i + this.d2;
                                int i9 = this.b2;
                                e2.c = M4;
                                e2.d = i9;
                            } else if (z2) {
                                e2.r0 = false;
                                e2.t0 = false;
                                e2.v0 = true;
                                int i10 = this.r0;
                                int i11 = this.x0;
                                e2.c = i10;
                                e2.d = i11;
                            } else {
                                e2.r0 = false;
                                e2.t0 = false;
                                e2.v0 = false;
                                int i12 = this.r0;
                                int i13 = this.x0;
                                e2.c = i12;
                                e2.d = i13;
                            }
                        }
                    }
                    e2.a0(this);
                    return e2.L(motionEvent);
                }
            }
        }
        return false;
    }

    public final void g1(android.graphics.Canvas r64, float r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.g1(android.graphics.Canvas, float):void");
    }

    public final int g2(int i) {
        if (w2() && this.P1 == 3 && getMeasuredWidth() != 0) {
            return cm.M(77.0f) + (getCompactRight() - i);
        }
        return Integer.MAX_VALUE;
    }

    public final void g3(Canvas canvas) {
        le1 le1Var = this.Q6;
        if (le1Var != null && this.U9 != null) {
            ((RectF) le1Var.e).set(-cm.M(4.0f), -cm.M(4.0f), cm.M(4.0f) + this.V9, cm.M(6.0f) + this.U9.getHeight());
            le1 le1Var2 = this.Q6;
            Matrix matrix = (Matrix) le1Var2.g;
            canvas.getMatrix(matrix);
            matrix.mapRect((RectF) le1Var2.e);
        }
    }

    public final a5a g4() {
        z5a roundVideoTimeline;
        long j;
        int i;
        iy iyVar;
        if (!this.Xb || (roundVideoTimeline = getRoundVideoTimeline()) == null) {
            return null;
        }
        if (this.ea == null) {
            this.ea = new a5a();
        }
        if (MediaController.x().H(this.W5) && (iyVar = MediaController.x().P0) != null && iyVar.d && (!this.W5.Y4() || this.Lb.c >= 1.0f)) {
            j = MediaController.x().A(this.W5);
        } else {
            j = -1;
        }
        if (j < 0) {
            gn l = this.X0.l();
            if (l != null) {
                dn dnVar = l.n;
                if (dnVar != null) {
                    i = dnVar.e;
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
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return new ie2(this);
    }

    public int getAdditionalPaddingHeight() {
        return this.gd;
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

    public defpackage.cn[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.getAnimatedEmojiSpans():cn[]");
    }

    public float getAnimationOffsetX() {
        return this.be;
    }

    public ImageReceiver getAvatarImage() {
        if (this.M6) {
            return this.I7;
        }
        return null;
    }

    public kf7 getBackgroundDrawable() {
        return this.sb;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        mg7 mg7Var = this.O;
        int i2 = 0;
        if (mg7Var != null) {
            int i3 = 4;
            if ((mg7Var.l & 4) == 0) {
                i = cm.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.O.l & 8) == 0) {
                ug7 ug7Var = this.W5;
                if (ug7Var != null && ug7Var.T3()) {
                    i3 = 3;
                }
                i += cm.M(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.M;
        if (!z || !this.L) {
            if (z) {
                i2 = cm.M(1.0f);
            } else {
                i2 = cm.M(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.m7) - i2) + i;
        if (!this.I6) {
            if (this.L) {
                backgroundDrawableTop += cm.M(1.0f);
            }
            if (this.M) {
                return cm.M(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        ug7 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.T3()) {
            boolean z = this.Xb;
            int i3 = this.l7 - this.j7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * cm.M(9.0f)));
            }
            if (this.I6) {
                i2 = cm.M(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.Xb) {
            if (!Q2()) {
                if ((this.l6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || ug7.B0(messageObject.k) == 489000)) && this.M6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = cm.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * cm.M(6.0f)));
        } else {
            if (!Q2()) {
                if ((this.l6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || ug7.B0(messageObject.k) == 489000)) && this.M6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int M = cm.M(f2);
            if (!this.I6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + cm.M(f) + M;
        }
        pg7 pg7Var = this.N;
        if (pg7Var != null && !pg7Var.i && (i = this.O.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.Xb) {
            if (this.M) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * cm.M(6.0f)));
            }
        } else if (!this.I6 && this.M) {
            return cm.M(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int M;
        int i;
        int backgroundDrawableLeft;
        ug7 ug7Var;
        ug7 ug7Var2;
        int i2 = this.j7;
        if (this.Xb) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * cm.M(3.0f)));
            if (this.M && (ug7Var2 = this.W5) != null && ug7Var2.T3()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * cm.M(6.0f)));
            }
            if (this.M && ((ug7Var = this.W5) == null || !ug7Var.T3())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * cm.M(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.I6) {
                M = 0;
            } else {
                M = cm.M(3.0f);
            }
            i = i2 - M;
            if (!this.I6 && this.M) {
                i -= cm.M(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        mg7 mg7Var = this.O;
        int i2 = 0;
        if (mg7Var != null && (mg7Var.l & 4) == 0) {
            i = 0 - cm.M(3.0f);
        } else {
            i = 0;
        }
        if (!this.L) {
            i2 = cm.M(1.0f);
        }
        int i3 = i + i2;
        if (!this.I6 && this.L) {
            return i3 - cm.M(1.0f);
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
        if2 if2Var = this.Hb;
        if (if2Var.C1) {
            return cm.X1(if2Var.L1, if2Var.B1, this.h0);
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
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.T3()) {
            z = true;
        } else {
            z = false;
        }
        if (f3()) {
            if (this.O != null) {
                f2 = 73.0f;
            } else {
                ug7 ug7Var2 = this.W5;
                if (ug7Var2 != null && ug7Var2.j2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = cm.M(f2);
        } else {
            i = 0;
        }
        if (z && (T(this.W5) || this.O4)) {
            i2 = cm.M(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.O5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            ug7 ug7Var3 = this.W5;
            if (ug7Var3 != null && ug7Var3.T3()) {
                M = (getMeasuredWidth() - widthForButtons) - cm.M(10.0f);
            } else {
                int i4 = this.V6;
                if (!this.I6 && !this.M) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i4 + cm.M(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((vq0) arrayList.get(i6)).c * widthForButtons)) + M);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.W != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.W.j()) - cm.M(18.0f))) / 2);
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
        ug7 ug7Var = this.W5;
        if (ug7Var != null && !ug7Var.T3() && (T(this.W5) || this.O4)) {
            i = cm.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.O5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            ug7 ug7Var2 = this.W5;
            if (ug7Var2 != null && ug7Var2.T3()) {
                M = (getMeasuredWidth() - getWidthForButtons()) - cm.M(10.0f);
            } else {
                int i2 = this.V6;
                if (!this.I6 && !this.M) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i2 + cm.M(f);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                vq0 vq0Var = (vq0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (vq0Var.c * f2)) + M + ((int) (vq0Var.e * f2)));
            }
            backgroundDrawableRight = Math.max(backgroundDrawableRight, i3);
        }
        if (this.W != null) {
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.W.j() + getParentWidth()) + cm.M(18.0f))) / 2);
        }
        if (this.i0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public sg7 getCaptionLayout() {
        return this.s3;
    }

    public float getCaptionX() {
        if2 if2Var = this.Hb;
        if (if2Var.x0) {
            if (if2Var.D0) {
                this.y3 += if2Var.h0;
            } else if (if2Var.t0) {
                float f = this.y3;
                float f2 = if2Var.L1;
                this.y3 = nk4.z(1.0f, f2, if2Var.r0, f * f2);
            } else if (!ug7.W4(this.W5.k) || !TextUtils.isEmpty(this.W5.z)) {
                this.y3 += if2Var.h0;
            }
        }
        return this.y3;
    }

    public float getCaptionY() {
        float f = this.z3;
        if2 if2Var = this.Hb;
        if (if2Var.x0) {
            if (if2Var.D0) {
                return f - getTranslationY();
            }
            if (if2Var.t0) {
                float f2 = if2Var.L1;
                return nk4.z(1.0f, f2, if2Var.s0, f * f2);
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
        if (hwa.U0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - cm.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean W5 = this.W5.W5();
        float f = this.T9;
        if (W5) {
            intrinsicHeight = c2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = j6c.z3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (cm.R1()) {
            parentWidth = cm.R0();
        } else {
            parentWidth = getParentWidth();
        }
        return (parentWidth - cm.M(32.0f)) - getCompactSideMenuWidth();
    }

    public int getCompactLeft() {
        return cm.M(16.0f);
    }

    public int getCompactRight() {
        return (getMeasuredWidth() - cm.M(16.0f)) - getCompactSideMenuWidth();
    }

    public int getCurrentBackgroundLeft() {
        sf7 sf7Var = this.T6;
        if (sf7Var == null) {
            return 0;
        }
        int i = sf7Var.getBounds().left;
        if (!this.W5.T3() && this.Hb.A0 != 1.0f) {
            boolean z = this.Xb;
            if ((z || !this.I6) && !this.M) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * cm.M(6.0f)));
                }
                return i - cm.M(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        sf7 sf7Var = this.T6;
        if (sf7Var == null) {
            return getWidth();
        }
        int i = sf7Var.getBounds().right;
        if (this.W5.T3() && this.Hb.A0 != 1.0f && (((z = this.Xb) || !this.I6) && !this.M)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * cm.M(6.0f)) + i);
            }
            return cm.M(6.0f) + i;
        }
        return i;
    }

    public TLRPC.Chat getCurrentChat() {
        return this.Ja;
    }

    public pg7 getCurrentMessagesGroup() {
        return this.N;
    }

    public mg7 getCurrentPosition() {
        return this.O;
    }

    public TLRPC.User getCurrentUser() {
        return this.Ia;
    }

    public ve2 getDelegate() {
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
        if2 if2Var = this.Hb;
        if (z) {
            Typeface typeface = cm.a;
            M2 = this.s0 - cm.M(10.0f);
        } else {
            if (this.X1) {
                Typeface typeface2 = cm.a;
                i = this.s0;
                M3 = cm.M(1.0f);
            } else if (this.W5.v4()) {
                Typeface typeface3 = cm.a;
                i = this.s0;
                M3 = cm.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.W5.T3()) {
                    f = getExtraTextX() + cm.M(12.0f) + this.V6;
                    if (this.W5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.f8, this.h8) + f) + cm.M(14.0f)) - cm.q.x);
                    }
                } else {
                    boolean z2 = this.I6;
                    int i3 = this.V6;
                    if (z2) {
                        M = cm.M(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.M) {
                            f3 = 18.0f;
                        }
                        M = cm.M(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + M;
                }
                M2 = (f + if2Var.h0) - cm.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (if2Var != null) {
            f2 = if2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.W5.T3() && !this.I6 && !this.M) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int M4 = (int) (((f4 - cm.M(10 + i2)) - getExtraTextX()) - M2);
        float M5 = M2 + cm.M(10.0f);
        if (Math.abs(this.f2) > 1) {
            i4 = ((M4 - cm.M(20.0f)) - this.e2) - this.f2;
        }
        return M5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.b2;
        if2 if2Var = this.Hb;
        if (!if2Var.s2) {
            f = (-if2Var.k0) + if2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.s2;
    }

    public TLRPC.TL_availableEffect getEffect() {
        ug7 ug7Var;
        mg7 mg7Var = this.O;
        if ((mg7Var == null || mg7Var.h) && (ug7Var = this.W5) != null) {
            return ug7Var.N0();
        }
        return null;
    }

    public sg7 getExplanationLayout() {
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
        boolean j2 = j2();
        wk9 wk9Var = this.R;
        if (j2) {
            if (wk9Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += cm.M(i + 2) + this.v0.r;
        }
        if (this.F7) {
            i2 += getCommentButtonHeight();
        }
        if (!wk9Var.p) {
            this.W5.getClass();
            return i2 + wk9Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = hwa.U0;
        if (i >= 15) {
            return cm.M(2.0f);
        }
        if (i >= 11) {
            return cm.M(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!w2()) {
            if (!this.W5.T3() && ((!this.I6 || this.s3 != null) && (i = hwa.U0) > 11)) {
                return cm.M((i - 11) / 1.5f);
            }
            if (!this.W5.T3() && this.Yb && this.M6 && this.W5.D == 5) {
                return (int) ((cm.e3(this.f7, x2()) - cm.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        df2 df2Var = this.v0;
        if (df2Var != null) {
            return df2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        ug7 ug7Var = this.W5;
        if (ug7Var != null) {
            int i = ug7Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.k4;
                if (photoSize != null) {
                    return kj4.s(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.P1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return kj4.s(null, this.Q1);
                }
                TLRPC.PhotoSize photoSize2 = this.k4;
                if (photoSize2 != null) {
                    return kj4.s(null, photoSize2);
                }
            } else if (!ug7Var.E0) {
                if (ug7Var.y0 && !TextUtils.isEmpty(ug7Var.k.attachPath)) {
                    return this.W5.k.attachPath;
                }
                if (!this.W5.r4() || (b = this.P1) == 3 || b == 5) {
                    return this.W5.T0();
                }
            }
        }
        return null;
    }

    public int getForwardNameCenterX() {
        TLRPC.User user = this.Ia;
        if (user != null && user.id == 0) {
            return (int) this.I7.q();
        }
        return (int) (this.O9 + this.M1);
    }

    public float getHighlightAlpha() {
        return R1(false);
    }

    public int getIconForCurrentState() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.getIconForCurrentState():int");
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
        ug7 ug7Var;
        ug7 ug7Var2;
        int i2;
        int i3;
        float f;
        int M3;
        int parentWidth;
        mg7 mg7Var;
        if (w2() && this.N == null) {
            return getCompactContentWidth();
        }
        byte b = this.P1;
        if (b != 6 && b != 8 && (i2 = (ug7Var2 = this.W5).D) != 5) {
            pg7 pg7Var = this.N;
            int i4 = 0;
            if (pg7Var != null && !pg7Var.i) {
                if (cm.R1()) {
                    parentWidth = cm.R0();
                } else {
                    parentWidth = getParentWidth();
                }
                i3 = 0;
                for (int i5 = 0; i5 < this.N.e.size(); i5++) {
                    if (((mg7) this.N.e.get(i5)).c != 0) {
                        break;
                    }
                    i3 = (int) (Math.ceil(((mg7Var.e + mg7Var.j) / 1000.0f) * parentWidth) + i3);
                }
                if (this.f7) {
                    i4 = 71;
                } else if (f3()) {
                    i4 = 48;
                }
                M3 = cm.M(i4 + 31);
            } else if (i2 == 19) {
                int i6 = ug7Var2.v2;
                int M4 = cm.q.x - cm.M(52.0f);
                if (this.M6) {
                    i4 = cm.M(48.0f);
                }
                return Math.max(i6, (int) ((M4 - i4) * 0.5f));
            } else {
                i3 = this.j7;
                if (ug7Var2.n2 && ug7Var2.T3() && T(this.W5)) {
                    i3 -= cm.M(25.0f);
                }
                if (this.I6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                M3 = cm.M(f);
            }
            return i3 - M3;
        }
        float f2 = 0.0f;
        if (cm.R1()) {
            min = cm.R0();
            if (this.f7) {
                f2 = 71.0f;
            } else if (f3()) {
                f2 = 42.0f;
            }
            M = cm.M(f2);
        } else {
            min = Math.min(getParentWidth(), cm.q.y);
            if (this.f7) {
                f2 = 71.0f;
            } else if (f3()) {
                f2 = 42.0f;
            }
            M = cm.M(f2);
        }
        int i7 = min - M;
        ug7 ug7Var3 = this.W5;
        if (ug7Var3 != null && ug7Var3.n2 && ug7Var3.T3() && T(this.W5)) {
            i7 -= cm.M(25.0f);
        }
        if (this.Yb && ((ug7Var = this.W5) == null || !ug7Var.Y4())) {
            i = i7 - (this.j7 - (cm.e3(this.f7, x2()) - cm.u));
            M2 = cm.M(57.0f);
        } else if (this.f7 && (this.W5.D == 5 || this.P1 == 6)) {
            return this.j7 - cm.M(57.0f);
        } else {
            i = i7 - this.j7;
            M2 = cm.M(57.0f);
        }
        return i - M2;
    }

    public int getMediaOffsetY() {
        if2 if2Var = this.Hb;
        if (if2Var.a2) {
            return cm.X1(if2Var.L1, if2Var.Z1, this.a2);
        }
        return this.a2;
    }

    @Override
    public ug7 getMessageObject() {
        ug7 ug7Var = this.X5;
        if (ug7Var != null) {
            return ug7Var;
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
            i = i2 - cm.M(32.0f);
        } else {
            i = this.q9;
        }
        return (int) (f + i + cm.M(2.0f) + (cm.M(20.0f) / 2));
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
        ug7 ug7Var = this.W5;
        if (ug7Var == null) {
            ug7Var = this.X5;
        }
        if (ug7Var != null && ug7Var.t1 && (i = this.O0) > 0) {
            return i;
        }
        return cm.q.x;
    }

    public float getPhotoBottom() {
        if (o4()) {
            float f = this.Ac;
            if (f > 0.0f) {
                return f;
            }
            return this.m7 - cm.M(5.0f);
        }
        lo5 lo5Var = this.d6;
        if (lo5Var != null) {
            return lo5Var.e + lo5Var.h;
        }
        return this.X0.w();
    }

    public ImageReceiver getPhotoImage() {
        return this.X0;
    }

    public ArrayList<af2> getPollButtons() {
        return this.W4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().T3()) {
            return (cm.M(3.0f) + this.l7) - this.j7;
        }
        if (this.g7) {
            return cm.M(82.0f);
        }
        if (f3()) {
            return cm.M(59.0f);
        }
        return cm.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.j7) - cm.M(15.0f);
    }

    public ug7 getPrimaryMessageObject() {
        ug7 ug7Var;
        ug7 ug7Var2 = this.W5;
        if (ug7Var2 != null && this.N != null && ug7Var2.E2()) {
            ug7Var = this.N.c();
        } else {
            ug7Var = null;
        }
        if (ug7Var != null) {
            return ug7Var;
        }
        return this.W5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.T0;
    }

    public wk9 getReactionsLayout() {
        return this.R;
    }

    public int getRepliesCount() {
        pg7 pg7Var = this.N;
        if (pg7Var != null && !pg7Var.d.isEmpty()) {
            return ((ug7) this.N.d.get(0)).N1();
        }
        return this.W5.N1();
    }

    public f6c getResourcesProvider() {
        return this.pc;
    }

    public RectF getScrimBlockBounds() {
        return this.de;
    }

    public qfa getSeekBarWaveform() {
        return this.K4;
    }

    public xpa getServiceFill() {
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
        return this.ae;
    }

    public long getStarsPrice() {
        TLRPC.Message message;
        long j;
        TLRPC.Message message2;
        pg7 pg7Var = this.N;
        if (pg7Var != null) {
            ArrayList arrayList = pg7Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ug7 ug7Var = (ug7) obj;
                if (ug7Var != null && (message2 = ug7Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        ug7 ug7Var2 = this.W5;
        if (ug7Var2 == null || (message = ug7Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        if2 if2Var = this.Hb;
        if (if2Var.z1) {
            return cm.X1(if2Var.L1, if2Var.y1, this.c0);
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
        if2 if2Var = this.Hb;
        if (if2Var.i1) {
            i = cm.X1(if2Var.L1, if2Var.h1, this.X9);
        } else {
            i = this.X9;
        }
        return i;
    }

    public float getTimeY() {
        int i;
        int i2 = 0;
        if (P3()) {
            if (this.F7) {
                i2 = w2() ? getCommentButtonHeight() : cm.M(41.3f);
            }
        } else if (this.W5.v4()) {
            i = -cm.M(48.0f);
            if (this.k7) {
                i -= cm.M(4.0f);
            }
            return e2(i);
        } else if (this.F7) {
            i2 = w2() ? getCommentButtonHeight() : cm.M(43.0f);
        }
        i = -i2;
        return e2(i);
    }

    public int getTopMediaOffset() {
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.D == 14) {
            return this.a2 + this.tb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        if2 if2Var = this.Hb;
        if (if2Var.v1) {
            return cm.X1(if2Var.L1, if2Var.u1, this.j0);
        }
        return this.j0;
    }

    public if2 getTransitionParams() {
        return this.Hb;
    }

    public float getVideoTranscriptionProgress() {
        ug7 ug7Var;
        if2 if2Var = this.Hb;
        if (if2Var != null && (ug7Var = this.W5) != null && ug7Var.l4()) {
            boolean z = if2Var.m1;
            boolean z2 = this.O6;
            if (z) {
                float f = if2Var.L1;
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
        return this.R3 - cm.M(10.0f);
    }

    public int getWidthForButtons() {
        if2 if2Var = this.Hb;
        if (if2Var.O1) {
            return cm.X1(if2Var.L1, if2Var.P1, this.Q5);
        }
        return this.Q5;
    }

    @Override
    public final boolean h() {
        pg7 pg7Var = this.N;
        if (pg7Var != null && pg7Var.i) {
            mg7 mg7Var = this.O;
            if (mg7Var != null && (mg7Var.l & 4) != 0) {
                return this.H;
            }
            return true;
        }
        return this.H;
    }

    public final boolean h0(MotionEvent motionEvent) {
        if (this.W5.v4() && this.W5.b1) {
            int x = (int) motionEvent.getX();
            int P1 = (int) P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.n2 - cm.M(6.0f) && f <= this.n2 + this.l2 + cm.M(6.0f)) {
                    float f2 = P1;
                    if (f2 >= this.o2 - cm.M(2.0f) && f2 <= this.o2 + this.m2 + cm.M(2.0f)) {
                        v61 v61Var = this.q2;
                        if (v61Var != null) {
                            v61Var.c(true);
                        }
                        this.p2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.p2) {
                ve2 ve2Var = this.rb;
                if (ve2Var != null) {
                    ve2Var.y1();
                }
                v61 v61Var2 = this.q2;
                if (v61Var2 != null) {
                    v61Var2.c(false);
                }
                playSoundEffect(0);
                this.p2 = false;
            }
        }
        return false;
    }

    public final void h1(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.h1(android.graphics.Canvas):void");
    }

    public final boolean h2() {
        if (this.s3 != null) {
            return true;
        }
        return false;
    }

    public final ci6 h3() {
        ci6 ci6Var;
        ArrayList arrayList = this.C4;
        if (!arrayList.isEmpty()) {
            ci6Var = (ci6) arrayList.get(0);
            arrayList.remove(0);
        } else {
            ci6Var = new ci6(true);
        }
        ci6Var.reset();
        this.D4.add(ci6Var);
        return ci6Var;
    }

    public final void h4(ug7 ug7Var) {
        String str;
        CharSequence concat;
        int i;
        if (ug7Var != null && ug7Var.t5()) {
            int i2 = 0;
            if (!ug7Var.p4()) {
                concat = null;
            } else {
                TLRPC.Message message = ug7Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (ug7Var.Z2 == null) {
                        ug7Var.Z2 = new SpannableString("v");
                        mq2 mq2Var = new mq2(2131231992, 0);
                        mq2Var.r = -cm.M(3.0f);
                        mq2Var.I = cm.M(13.0f);
                        SpannableString spannableString = ug7Var.Z2;
                        spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(ug7Var.Z2, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(ug7Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = fr1.o(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (ug7Var.a3 == null) {
                        ug7Var.a3 = new SpannableString("p");
                        mq2 mq2Var2 = new mq2(2131232579, 0);
                        mq2Var2.r = cm.M(1.0f);
                        mq2Var2.I = cm.M(13.0f);
                        SpannableString spannableString2 = ug7Var.a3;
                        spannableString2.setSpan(mq2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(ug7Var.a3, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(j6c.w2.measureText((String) charSequence));
                    this.I3 = ceil;
                    this.D3 = new StaticLayout(TextUtils.ellipsize(charSequence, j6c.w2, ceil, TextUtils.TruncateAt.END), j6c.w2, this.I3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = j6c.x2;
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
    public final void i(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.W5.H0 = j;
        x0(j, j2);
        if (this.C1) {
            this.U0.n(true, min);
        } else {
            this.T0.n(true, min);
        }
        byte b = this.P1;
        if (b != 3 && b != 5) {
            if (this.c4 != 0) {
                if (this.d4 != 1) {
                    Y3(false, false, false);
                }
            } else if (this.U3 != 1) {
                Y3(false, false, false);
            }
        } else if (this.c4 != 0) {
            if (this.d4 != 1) {
                Y3(false, false, false);
            }
        } else if (this.U3 != 4) {
            Y3(false, false, false);
        }
    }

    public final boolean i0(MotionEvent motionEvent) {
        je2 je2Var;
        w2a w2aVar;
        if (this.O4 && ((!this.Yb || getVideoTranscriptionProgress() > 0.0f || this.W2) && (je2Var = this.P4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float P1 = P1(motionEvent);
            if (action != 1 && action != 3) {
                if (je2Var.v.contains((int) x, (int) P1)) {
                    if (action == 0) {
                        je2Var.A = true;
                    }
                    if (je2Var.A && (w2aVar = je2Var.q) != null) {
                        w2aVar.setHotspot(x, P1);
                        je2Var.q.setState(nlc.O);
                        je2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (je2Var.A && action == 1) {
                je2Var.t();
                return true;
            } else {
                je2Var.A = false;
            }
        }
        return false;
    }

    public void i1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.i1(android.graphics.Canvas):void");
    }

    public final boolean i2() {
        if (w2()) {
            ug7 ug7Var = this.W5;
            if (ug7Var.D != 27 && !ug7Var.v4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final sf7 i3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        sf7 sf7Var = (sf7) c2(str);
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.T3() && T2()) {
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
            f6c f6cVar = this.pc;
            int i5 = smd.c[0];
            if (f6cVar != null) {
                i2 = f6cVar.k(i5);
            } else {
                i2 = j6c.dm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (f6cVar != null) {
                    o = f6cVar.a();
                } else {
                    o = j6c.I.o();
                }
                int b = smd.b(f6cVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int s = j6c.s(i3, b);
                if (r1 != 0) {
                    s = j6c.s(s, j6c.u0(j6c.Mc, f6cVar));
                }
                valueOf = Integer.valueOf(s);
            }
            if (valueOf != null) {
                sf7[] sf7VarArr = this.Bc;
                if (sf7VarArr == null) {
                    sf7VarArr = new sf7[4];
                    this.Bc = sf7VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (sf7VarArr[i6] == null) {
                    sf7VarArr[i6] = new sf7(i, true, r1, this.pc);
                }
                sf7 sf7Var2 = this.Bc[i6];
                sf7Var2.w = valueOf;
                return sf7Var2;
            }
        }
        return sf7Var;
    }

    public final void i4() {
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
        int i10 = -cm.M(i + 92);
        int g2 = g2(this.M4);
        if2 if2Var = this.Hb;
        boolean z = if2Var.x0;
        qe2 qe2Var = this.J4;
        qfa qfaVar = this.K4;
        float f2 = 10.0f;
        if (z && ((b = this.P1) == 3 || b == 7)) {
            int min = Math.min(g2, this.j7);
            int min2 = Math.min(g2, (int) ((this.j7 - if2Var.l0) + if2Var.m0));
            int min3 = Math.min(g2, (int) ((this.j7 - if2Var.h0) + if2Var.i0));
            if (this.Xb && !this.O6) {
                min3 = (int) ((getVideoTranscriptionProgress() * cm.M(8.0f)) + min3);
                min2 += cm.M(8.0f);
            }
            if (if2Var.l0 == 0.0f && if2Var.m0 == 0.0f) {
                min2 = min3;
            }
            if (qfaVar != null) {
                if (if2Var.o1) {
                    int M = (min3 + i10) - ((int) (cm.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.U1) {
                        f2 = 0.0f;
                    }
                    int M2 = M - cm.M(f2);
                    int M3 = cm.M(30.0f);
                    int i11 = min + i10;
                    if (!this.O4) {
                        i8 = -cm.M(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i12 = i11 + i8;
                    int i13 = min2 + i10;
                    if (this.O4) {
                        i9 = -cm.M(34.0f);
                    } else {
                        i9 = 0;
                    }
                    qfaVar.g(M2, M3, i12, i13 + i9);
                } else {
                    int M4 = (min3 + i10) - ((int) (cm.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.U1) {
                        f2 = 0.0f;
                    }
                    qfaVar.g(M4 - cm.M(f2), cm.M(30.0f), (min + i10) - ((int) (cm.M(34.0f) * getUseTranscribeButtonProgress())), (min2 + i10) - ((int) (cm.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (qe2Var != null) {
                int useTranscribeButtonProgress = min3 - ((int) (getUseTranscribeButtonProgress() * cm.M(34.0f)));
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
                qe2Var.h(useTranscribeButtonProgress - cm.M(i6 + i7), cm.M(30.0f));
                return;
            }
            return;
        }
        int min4 = Math.min(g2, this.j7);
        if (qfaVar != null) {
            int i14 = i10 + min4;
            if (if2Var.o1) {
                int M5 = i14 - ((int) (cm.M(34.0f) * getUseTranscribeButtonProgress()));
                if (this.U1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int M6 = M5 - cm.M(f);
                int M7 = cm.M(30.0f);
                if (!this.O4) {
                    i4 = -cm.M(34.0f);
                } else {
                    i4 = 0;
                }
                int i15 = i4 + i14;
                if (!this.U1) {
                    f2 = 0.0f;
                }
                int M8 = i15 - cm.M(f2);
                if (this.O4) {
                    i5 = -cm.M(34.0f);
                } else {
                    i5 = 0;
                }
                qfaVar.g(M6, M7, M8, i14 + i5);
            } else {
                int M9 = i14 - ((int) (cm.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.U1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - cm.M(f2);
                qfaVar.g(M10, cm.M(30.0f), M10, M10);
            }
        }
        if (qe2Var != null) {
            int useTranscribeButtonProgress2 = min4 - ((int) (getUseTranscribeButtonProgress() * cm.M(34.0f)));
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
            qe2Var.h(useTranscribeButtonProgress2 - cm.M(i2 + i3), cm.M(30.0f));
        }
    }

    @Override
    public void invalidate() {
        ug7 ug7Var;
        if (this.W5 != null) {
            Runnable runnable = this.ed;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.fd;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate();
            if (!this.h6) {
                if (this.N != null) {
                    if (this.A4.a <= 0 && this.R.p && ((ug7Var = this.W5) == null || !ug7Var.t1)) {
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
            u2();
        }
    }

    public final boolean j0(MotionEvent motionEvent) {
        boolean z;
        ug7 ug7Var;
        TLRPC.Message message;
        boolean z2 = this.Md;
        v61 v61Var = this.Td;
        if (z2 && this.s3 != null) {
            RectF rectF = this.Nd;
            if (!rectF.isEmpty() && this.W5 != null && !this.q1 && !T3()) {
                float x = motionEvent.getX();
                float P1 = P1(motionEvent);
                if (x >= rectF.left - cm.M(6.0f) && x <= rectF.right + cm.M(6.0f) && P1 >= rectF.top - cm.M(8.0f) && P1 <= rectF.bottom + cm.M(8.0f)) {
                    z = true;
                } else {
                    z = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (z) {
                        this.Od = true;
                        v61Var.c(true);
                        return true;
                    }
                } else if (this.Od) {
                    if (motionEvent.getAction() == 2) {
                        if (!z) {
                            this.Od = false;
                            v61Var.c(false);
                            return true;
                        }
                    } else {
                        this.Od = false;
                        v61Var.c(false);
                        if (motionEvent.getAction() == 1 && z && (message = (ug7Var = this.W5).k) != null) {
                            message.voiceTranscriptionExpanded = true;
                            int i = this.g6;
                            sr7.a0(i).h2(ug7.B0(ug7Var.k), ug7Var.f1(), ug7Var.k);
                            v18 f = v18.f(i);
                            Boolean bool = Boolean.TRUE;
                            f.k(v18.C1, ug7Var, null, null, bool, bool);
                        }
                    }
                    return true;
                }
                return false;
            }
        }
        if (this.Od) {
            this.Od = false;
            v61Var.c(false);
        }
        return false;
    }

    public final void j1(Canvas canvas, RectF rectF) {
        float f;
        this.H4.rewind();
        this.H4.addRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.H4);
        im imVar = this.X0;
        float alpha = imVar.getAlpha();
        if (this.W5.k4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        imVar.setAlpha(f * alpha);
        imVar.g(canvas);
        imVar.setAlpha(alpha);
        canvas.restore();
        Paint d2 = d2("paintChatTimeBackground");
        int alpha2 = d2.getAlpha();
        d2.setAlpha((int) (alpha2 * this.r4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, d2);
        d2.setAlpha(alpha2);
    }

    public final boolean j2() {
        df2 df2Var = this.v0;
        if (df2Var != null && df2Var.b) {
            return true;
        }
        return false;
    }

    public final void j3() {
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.B2 != null) {
            for (int i = 0; i < this.W5.B2.size(); i++) {
                rg7 rg7Var = (rg7) this.W5.B2.get(i);
                w2a w2aVar = rg7Var.W;
                if (w2aVar != null) {
                    w2aVar.setCallback(this);
                    rg7Var.W.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.s3 != null) {
            for (int i2 = 0; i2 < this.s3.f.size(); i2++) {
                rg7 rg7Var2 = (rg7) this.s3.f.get(i2);
                w2a w2aVar2 = rg7Var2.W;
                if (w2aVar2 != null) {
                    w2aVar2.setCallback(this);
                    rg7Var2.W.setState(StateSet.NOTHING);
                }
            }
        }
        if (w2()) {
            invalidate();
        }
    }

    public final void j4() {
        char c;
        int M;
        int extraTextX;
        int i;
        int M2;
        int i2;
        if (getDelegate() != null && getDelegate().e2() != null && getDelegate().e2().y(this.W5)) {
            l4c e2 = getDelegate().e2();
            int i3 = 0;
            if (e2.q0) {
                c = 2;
            } else if (e2.s0) {
                c = 3;
            } else if (e2.u0) {
                c = 4;
            } else if (h2()) {
                c = 1;
            } else {
                c = 0;
            }
            if (c == 2) {
                if (this.W1) {
                    i2 = this.s0 - cm.M(10.0f);
                } else {
                    boolean z = this.X1;
                    int i4 = this.s0;
                    if (z) {
                        M2 = cm.M(1.0f);
                    } else {
                        M2 = cm.M(1.0f);
                    }
                    i2 = M2 + i4;
                }
                getDelegate().e2().b0(cm.M(10.0f) + i2 + this.d2, this.b2);
            } else if (c == 1) {
                Z3();
                getDelegate().e2().b0((int) this.y3, (int) this.z3);
            } else if (c == 3) {
                pg7 pg7Var = this.N;
                if (pg7Var != null && !pg7Var.i) {
                    i = (int) this.y3;
                } else {
                    float f = 12.0f;
                    if (this.W5.T3()) {
                        i = getExtraTextX() + cm.M(12.0f) + this.V6;
                        if (this.W5.D == 19) {
                            i -= Math.max(0, (cm.M(14.0f) + (Math.max(this.f8, this.h8) + i)) - cm.q.x);
                        }
                    } else {
                        boolean z2 = this.I6;
                        int i5 = this.V6;
                        if (z2) {
                            M = cm.M(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.M) {
                                f = 18.0f;
                            }
                            M = cm.M(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = M + extraTextX;
                    }
                }
                int M3 = ((int) (i + this.Hb.h0)) - cm.M(1.33f);
                int i6 = this.u0;
                Z3();
                l4c e22 = getDelegate().e2();
                int M4 = cm.M(10.0f) + M3;
                df2 df2Var = this.v0;
                if (df2Var != null) {
                    i3 = df2Var.o;
                }
                e22.b0(M4 - i3, cm.M(22.0f) + i6);
            } else {
                getDelegate().e2().b0(this.r0, this.x0);
            }
        }
    }

    @Override
    public final boolean k() {
        return this.Ya;
    }

    public final boolean k0() {
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.D == 17) {
            TLRPC.MessageMedia o1 = ug7.o1(ug7Var.k);
            if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) o1).results.has_unread_votes;
            }
        }
        return false;
    }

    public boolean k1(Canvas canvas) {
        oe2 oe2Var;
        gn l;
        int i;
        boolean z;
        gn l2;
        File file;
        a5a g4 = g4();
        if (g4 != null) {
            oe2Var = this.ha;
        } else {
            oe2Var = null;
        }
        im imVar = this.X0;
        imVar.H1 = oe2Var;
        if (g4 != null && (l2 = imVar.l()) != null && (file = l2.K) != null) {
            y5a.b(this.W5.F0().id, file, new le2(this, (byte) 6));
        }
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.I3() && (l = imVar.l()) != null && (i = l.d[4]) > 0) {
            float l3 = 1.0f - Utilities.l(((i - 90) - l.o()) / 500.0f);
            if (l3 > 0.0f) {
                if (l3 < 1.0f) {
                    z = imVar.g(canvas);
                } else {
                    z = true;
                }
                imVar.X0 = true;
                float alpha = imVar.getAlpha();
                imVar.setAlpha(l3 * alpha);
                imVar.g(canvas);
                imVar.setAlpha(alpha);
                imVar.X0 = false;
                return z;
            }
        }
        return imVar.g(canvas);
    }

    public final boolean k2() {
        f6c f6cVar = this.pc;
        if (f6cVar != null) {
            return f6cVar.g();
        }
        return j6c.X.e();
    }

    public final void k3() {
        we2 we2Var = this.Nc;
        if (we2Var != null) {
            w2a w2aVar = we2Var.k;
            if (w2aVar != null) {
                w2aVar.setState(StateSet.NOTHING);
            }
            this.Nc.e.c(false);
            this.Nc = null;
            invalidate();
        }
    }

    public final void k4(int i, int i2) {
        ArrayList arrayList;
        sg7 sg7Var = this.s3;
        if2 if2Var = this.Hb;
        if (sg7Var != null && (arrayList = sg7Var.f) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                rg7 rg7Var = (rg7) obj;
                ArrayList arrayList2 = rg7Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((b7b) obj2).i((i - rg7Var.r(this.s3.f, if2Var)) - this.y3, getWidth(), (i2 - rg7Var.r(this.s3.f, if2Var)) - this.z3);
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
                ((b7b) obj3).i(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            ArrayList arrayList4 = getMessageObject().B2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                rg7 rg7Var2 = (rg7) obj4;
                ArrayList arrayList5 = rg7Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((b7b) obj5).i((i - rg7Var2.r(getMessageObject().B2, if2Var)) - this.x0, getWidth(), (i2 - rg7Var2.r(getMessageObject().B2, if2Var)) - this.x0);
                }
            }
        }
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
        ug7 ug7Var = this.W5;
        if (ug7Var != null && imageReceiver == this.X0 && ug7Var.O2()) {
            this.rb.U(this.W5);
        }
    }

    public final boolean l0(float f, int i) {
        wk9 wk9Var = this.R;
        if (!wk9Var.H) {
            return false;
        }
        float y = getY() + wk9Var.c;
        if (y <= f || (y + wk9Var.m) - cm.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void l1(Canvas canvas) {
        if (this.J8 && this.I8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                m1(canvas);
            } catch (Throwable th) {
                pj4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.J8 = false;
                long j = this.W5.F0().id;
                iu8.b.remove(Long.valueOf(j));
                iu8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.rb != null) {
                    cm.f3(new le2(this, (byte) 9));
                }
            }
        }
    }

    public final boolean l2() {
        ug7 ug7Var = this.W5;
        if ((ug7Var != null && ug7Var.w2()) || this.S5) {
            return true;
        }
        return false;
    }

    public final void l3() {
        cf2 cf2Var = this.z2;
        if (cf2Var != null) {
            cf2Var.h = false;
        }
        v61 v61Var = this.fb;
        if (v61Var != null) {
            v61Var.c(false);
        }
        Drawable drawable = this.M2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        cf2 cf2Var2 = this.z2;
        if (cf2Var2 != null && cf2Var2.g != null) {
            for (int i = 0; i < this.z2.g.size(); i++) {
                xe2 xe2Var = (xe2) this.z2.g.get(i);
                v61 v61Var2 = xe2Var.f;
                if (v61Var2 != null) {
                    v61Var2.c(false);
                }
                w2a w2aVar = xe2Var.g;
                if (w2aVar != null) {
                    w2aVar.setState(StateSet.NOTHING);
                }
            }
        }
    }

    public void l4() {
        int i;
        ug7 ug7Var = this.W5;
        if (ug7Var == null) {
            return;
        }
        float f = this.ae + this.be;
        if (!ug7Var.T3() || this.W5.D2) {
            f += this.u1;
        }
        if (w2()) {
            f += getCompactSideMenuShift();
        } else if (this.f7 && !this.W5.T3() && this.O != null) {
            if (f3()) {
                i = 48;
            } else {
                i = 0;
            }
            f += cm.M(71 - i) * this.h7;
        }
        setTranslationX(f);
    }

    @Override
    public final boolean m() {
        pg7 pg7Var = this.N;
        if (pg7Var != null && pg7Var.i) {
            mg7 mg7Var = this.O;
            if (mg7Var != null && (mg7Var.l & 8) != 0) {
                return this.I;
            }
            return true;
        }
        return this.I;
    }

    public final boolean m0() {
        dl4 dl4Var;
        kj4 H = kj4.H(this.g6);
        String filename = getFilename();
        if (filename == null || (dl4Var = (dl4) H.h.get(filename)) == null || !dl4Var.T) {
            return false;
        }
        dl4Var.T = false;
        return true;
    }

    public final void m1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.m1(android.graphics.Canvas):void");
    }

    public final boolean m2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.m2():boolean");
    }

    public final void m3(int i) {
        ji6 ji6Var;
        ji6 ji6Var2 = this.A4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < ji6Var2.a; i2++) {
                if (((Pair) ((ArrayList) ji6Var2.e).get(i2)).second == valueOf) {
                    ji6Var2.k(i2);
                }
            }
        } else {
            ji6Var2.e(true);
        }
        df2 df2Var = this.v0;
        if (df2Var != null && (ji6Var = df2Var.i) != null) {
            ji6Var.e(true);
        }
        this.w4 = null;
        df2 df2Var2 = this.v0;
        if (df2Var2 != null) {
            df2Var2.j = null;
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

    public final void m4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.m4():void");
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
        if (j == j2 && ((this.O != null || ((message = this.W5.k) != null && message.paid_message_stars > 0)) && noa.B(this.g6).I(this.W5.f1()) && ((i = this.U3) == 1 || (i == 4 && this.P1 == 5)))) {
            this.V0 = true;
            getIconForCurrentState();
            radialProgress2.setIcon(6, false, true);
        }
        long j3 = this.D1;
        if (j3 > 0 && Math.abs(j3 - j2) > 1048576) {
            this.D1 = j2;
        }
        x0(j, j2);
    }

    public final void n0(Bitmap bitmap, boolean z) {
        boolean Q4 = ug7.Q4(this.W5.k);
        im imVar = this.X0;
        if (Q4) {
            if (MediaController.x().H(this.W5)) {
                imVar.x0 = false;
                imVar.w0();
                return;
            }
            imVar.x0 = true;
            imVar.v0(false);
            return;
        }
        if (z) {
            ug7 ug7Var = MediaController.x().y0;
            if (ug7Var != null && ug7Var.l4()) {
                z = false;
            } else {
                z = true;
            }
        }
        imVar.x0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            imVar.c0 = null;
            imVar.e0 = null;
            imVar.f0 = null;
            imVar.g0 = null;
            imVar.d1.setShader(null);
            imVar.t0(bitmapDrawable);
            imVar.p1 = true;
            imVar.l1 = 0.0f;
            imVar.x0(imVar.q0);
        }
        if (z) {
            imVar.v0(false);
        } else {
            imVar.w0();
        }
    }

    public final void n1(Canvas canvas, int i) {
        int i2;
        sg7 sg7Var;
        ug7 ug7Var;
        ve2 ve2Var = this.rb;
        int i3 = 0;
        if (ve2Var != null) {
            if (!ve2Var.j1(this, 1)) {
                this.G4 = null;
                ArrayList arrayList = this.F4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.F4.size(); i4++) {
                        ye2 ye2Var = (ye2) this.F4.get(i4);
                        if (!ye2Var.a.d()) {
                            ye2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle a0 = this.rb.a0(this);
                if (a0 != this.G4) {
                    this.G4 = a0;
                    um6 um6Var = this.E4;
                    if (um6Var != null) {
                        um6Var.a();
                        this.E4 = null;
                    }
                    um6 um6Var2 = new um6();
                    this.E4 = um6Var2;
                    um6Var2.D = true;
                    ci6 ci6Var = new ci6(true);
                    this.E4.m(ci6Var);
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
                    if (this.G4 != null && !G1(obj, ci6Var, this.s2, -2) && (((sg7Var = this.s3) == null || !H1(obj, ci6Var, sg7Var.f)) && (ug7Var = this.W5) != null)) {
                        H1(obj, ci6Var, ug7Var.B2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.F4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            ug7 ug7Var2 = this.W5;
            if (ug7Var2 != null && ug7Var2.T3()) {
                i2 = j6c.xc;
            } else {
                i2 = j6c.we;
            }
            int u0 = j6c.u0(i2, this.pc);
            while (i3 < this.F4.size()) {
                ye2 ye2Var2 = (ye2) this.F4.get(i3);
                if (ye2Var2.b == i) {
                    um6 um6Var3 = ye2Var2.a;
                    um6Var3.h(j6c.p1(0.85f, u0), j6c.p1(2.0f, u0), j6c.p1(3.5f, u0), j6c.p1(6.0f, u0));
                    um6Var3.draw(canvas);
                    invalidate();
                    if (um6Var3.c()) {
                        this.F4.remove(i3);
                        i3--;
                    }
                }
                i3++;
            }
        }
    }

    public final boolean n2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.n2():boolean");
    }

    public final void n3() {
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

    public final j2a n4() {
        if (this.W5 != null && T2()) {
            return (j2a) this.W5.y2.g.get(0);
        }
        return null;
    }

    public final void o1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.o1(android.graphics.Canvas):void");
    }

    public final boolean o2() {
        ug7 ug7Var = this.W5;
        if (ug7Var != null && ug7Var.V5()) {
            mg7 mg7Var = this.O;
            if (mg7Var != null) {
                int i = mg7Var.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return false;
                }
            }
            this.R.getClass();
            return true;
        }
        return false;
    }

    public final void o3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        le2 le2Var = this.wc;
        kf8 kf8Var = this.w;
        kf8Var.z(le2Var);
        le2 le2Var2 = this.xc;
        kf8Var.z(le2Var2);
        ug7 ug7Var = this.W5;
        if (ug7Var != null) {
            boolean isEmpty = TextUtils.isEmpty(ug7Var.z);
            ug7 ug7Var2 = this.W5;
            if (!isEmpty) {
                charSequence = ug7Var2.z;
            } else {
                charSequence = ug7Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = hw4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    hw4[] hw4VarArr = (hw4[]) spanned.getSpans(0, spanned.length(), hw4.class);
                    for (hw4 hw4Var : hw4VarArr) {
                        if (hw4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(hw4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(hw4Var.b.date));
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
                        kf8Var.z(le2Var2);
                        ik8 ik8Var = new ik8(kf8Var, le2Var2, (byte) 20);
                        ((HashMap) kf8Var.b).put(le2Var2, ik8Var);
                        if (j8 > 0) {
                            cm.g3(ik8Var, j8);
                        } else {
                            cm.f3(ik8Var);
                        }
                    }
                }
            }
        }
    }

    public final boolean o4() {
        if (this.W5 != null && T2() && !w2()) {
            if ((TextUtils.isEmpty(this.W5.z) || this.z1) && this.R.p) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        bf2 bf2Var;
        float f;
        Integer num;
        float f2;
        ax8 ax8Var;
        ax8 ax8Var2;
        ce0 ce0Var;
        super.onAttachedToWindow();
        zpa zpaVar = this.Yc;
        if (zpaVar != null) {
            zpaVar.a();
            this.Yc = null;
        }
        zpa zpaVar2 = new zpa(v18.f(this.g6), this);
        zpaVar2.c(v18.G0);
        zpaVar2.f(v18.o1);
        zpaVar2.f(v18.n1);
        zpaVar2.f(v18.n4);
        zpaVar2.f(v18.Z2);
        this.Yc = zpaVar2;
        ug7 ug7Var = this.W5;
        if (ug7Var != null) {
            ug7Var.k1 = false;
            d1a d1aVar = ug7Var.y2;
            if (d1aVar != null) {
                d1aVar.b(this);
            }
        }
        d1a d1aVar2 = this.Hb.M0;
        if (d1aVar2 != null) {
            d1aVar2.b(this);
        }
        gf2 gf2Var = this.o3;
        if (gf2Var != null && (ce0Var = gf2Var.b) != null) {
            ce0Var.e();
        }
        hf2 hf2Var = this.A2;
        if (hf2Var != null && (ax8Var2 = hf2Var.m) != null) {
            ax8Var2.a();
        }
        hf2 hf2Var2 = this.A2;
        if (hf2Var2 != null && (ax8Var = hf2Var2.n) != null) {
            ax8Var.a();
        }
        ArrayList arrayList = this.W4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((af2) obj).a();
        }
        ug7 ug7Var2 = this.X5;
        if (ug7Var2 != null) {
            ug7Var2.k1 = false;
            bf2Var = this;
            bf2Var.C3(ug7Var2, this.Y5, this.a6, this.Z5, this.b6, this.c6);
            bf2Var.X5 = null;
            bf2Var.Y5 = null;
        } else {
            bf2Var = this;
        }
        CheckBoxBase checkBoxBase = bf2Var.p1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = bf2Var.o1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        vgc vgcVar = bf2Var.i0;
        if (vgcVar != null) {
            vgcVar.a();
        }
        CheckBoxBase checkBoxBase3 = bf2Var.X7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (bf2Var.n7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = bf2Var.n7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        bf2Var.R0 = true;
        float f3 = 0.0f;
        bf2Var.be = 0.0f;
        bf2Var.ae = 0.0f;
        bf2Var.u1 = 0;
        bf2Var.l4();
        ImageReceiver imageReceiver = bf2Var.I7;
        imageReceiver.o0((View) bf2Var.getParent());
        imageReceiver.H();
        we2 we2Var = bf2Var.Ic;
        if (we2Var != null) {
            we2Var.b.H();
        }
        we2 we2Var2 = bf2Var.Jc;
        if (we2Var2 != null) {
            we2Var2.b.H();
        }
        bf2Var.M();
        ug7 ug7Var3 = bf2Var.W5;
        if (ug7Var3 != null) {
            bf2Var.setAvatar(ug7Var3);
        }
        byte b = bf2Var.P1;
        if (b == 4 && bf2Var.N5) {
            boolean H = MediaController.x().H(bf2Var.W5);
            bf2Var.I1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            bf2Var.K1 = f2;
            bf2Var.J1 = (byte) 0;
        } else {
            bf2Var.I1 = false;
            bf2Var.K1 = 0.0f;
            if ((b == 4 || b == 2) && bf2Var.E1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            bf2Var.H1 = f;
        }
        if (bf2Var.getDelegate() != null && bf2Var.getDelegate().e2() != null) {
            l4c e2 = bf2Var.getDelegate().e2();
            e2.getClass();
            if (bf2Var.getMessageObject() != null && bf2Var.getMessageObject().f1() == e2.w) {
                e2.W = bf2Var;
            }
        }
        if (bf2Var.P1 == 5) {
            boolean H2 = MediaController.x().H(bf2Var.W5);
            ke2 E1 = bf2Var.E1();
            if (H2) {
                f3 = 1.0f;
            }
            E1.h = f3;
        }
        wk9 wk9Var = bf2Var.R;
        ArrayList arrayList2 = wk9Var.s;
        wk9Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((tk9) arrayList2.get(i3)).a();
        }
        w84 w84Var = bf2Var.Mb;
        if (w84Var != null) {
            w84Var.a();
        }
        lo5 lo5Var = bf2Var.d6;
        if (lo5Var != null) {
            ArrayList arrayList3 = lo5Var.c;
            if (!lo5Var.C) {
                lo5Var.C = true;
                a7b a7bVar = lo5Var.l;
                if (a7bVar != null) {
                    a7bVar.b(lo5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    ko5 ko5Var = (ko5) arrayList3.get(i4);
                    if (!ko5Var.R) {
                        ko5Var.R = true;
                        ko5Var.f.H();
                    }
                }
            }
        }
        bf2Var.b4();
        ug7 ug7Var4 = bf2Var.W5;
        if (ug7Var4 != null && ug7Var4.D == 20 && bf2Var.wa != null) {
            bf2Var.invalidate();
        }
        pm pmVar = bf2Var.Pa;
        if (pmVar != null) {
            pmVar.a();
        }
        pm pmVar2 = bf2Var.Qa;
        if (pmVar2 != null) {
            pmVar2.a();
        }
        a7b a7bVar2 = bf2Var.pa;
        if (a7bVar2 != null) {
            if (a7bVar2.i) {
                a7b b3 = bf2Var.b3();
                bf2Var.pa = b3;
                Integer num2 = bf2Var.qa;
                if (num2 != null) {
                    b3.k.put(bf2Var, num2);
                }
            } else {
                a7bVar2.a(bf2Var);
            }
        } else {
            ug7 ug7Var5 = bf2Var.W5;
            if (ug7Var5 != null && ug7Var5.x2()) {
                a7b b32 = bf2Var.b3();
                bf2Var.pa = b32;
                if (b32 != null && (num = bf2Var.qa) != null) {
                    b32.k.put(bf2Var, num);
                }
            }
        }
        ul1 ul1Var = bf2Var.s;
        if (ul1Var != null) {
            ArrayList arrayList4 = ul1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((tl1) arrayList4.get(i5)).a();
            }
        }
        klb klbVar = bf2Var.i1;
        if (klbVar != null) {
            for (int i6 = 0; i6 < klbVar.b; i6++) {
                klbVar.c[i6].b(bf2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ff2 ff2Var;
        ce0 ce0Var;
        x13 x13Var;
        ax8 ax8Var;
        ax8 ax8Var2;
        super.onDetachedFromWindow();
        zpa zpaVar = this.Yc;
        if (zpaVar != null) {
            zpaVar.a();
            this.Yc = null;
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
        hf2 hf2Var = this.A2;
        if (hf2Var != null && (ax8Var2 = hf2Var.m) != null) {
            ax8Var2.b.J();
            ax8Var2.y.e();
        }
        hf2 hf2Var2 = this.A2;
        if (hf2Var2 != null && (ax8Var = hf2Var2.n) != null) {
            ax8Var.b.J();
            ax8Var.y.e();
        }
        hf2 hf2Var3 = this.A2;
        if (hf2Var3 != null && (x13Var = hf2Var3.j) != null) {
            x13Var.b();
            this.A2.j = null;
        }
        d1a d1aVar = this.W5.y2;
        if (d1aVar != null) {
            d1aVar.f(this);
        }
        if2 if2Var = this.Hb;
        d1a d1aVar2 = if2Var.M0;
        if (d1aVar2 != null) {
            d1aVar2.f(this);
        }
        ArrayList arrayList = this.W4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((af2) obj).b();
        }
        gf2 gf2Var = this.o3;
        if (gf2Var != null && (ce0Var = gf2Var.b) != null) {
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
        lo5 lo5Var = this.d6;
        if (lo5Var != null) {
            lo5Var.f();
        }
        this.I7.J();
        we2 we2Var = this.Ic;
        if (we2Var != null) {
            we2Var.b.J();
        }
        we2 we2Var2 = this.Jc;
        if (we2Var2 != null) {
            we2Var2.b.J();
        }
        vgc vgcVar = this.i0;
        if (vgcVar != null) {
            vgcVar.b();
        }
        M();
        if (this.M3 && (ff2Var = this.w0) != null && ff2Var.d != null && ff2Var.e != null) {
            py5 z = py5.z();
            String str = this.w0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.M3 = false;
        }
        klb klbVar = this.i1;
        if (klbVar != null) {
            klbVar.a(this);
        }
        bw3.q(this.g6).v(this);
        if (getDelegate() != null && getDelegate().e2() != null) {
            l4c e2 = getDelegate().e2();
            e2.getClass();
            if (getMessageObject() != null && getMessageObject().f1() == e2.w) {
                e2.W = null;
            }
        }
        if2Var.w0 = false;
        if (MediaController.x().H(this.W5)) {
            i60 i60Var = j6c.X4;
            if (i60Var == null) {
                i60Var = new i60();
                j6c.X4 = i60Var;
            }
            i60Var.i = null;
        }
        ValueAnimator valueAnimator = this.Tb;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Tb.cancel();
        }
        this.R.p();
        this.Sb = false;
        w84 w84Var = this.Mb;
        if (w84Var != null) {
            w84Var.h();
        }
        pm pmVar = this.Pa;
        if (pmVar != null) {
            pmVar.b();
        }
        pm pmVar2 = this.Qa;
        if (pmVar2 != null) {
            pmVar2.b();
        }
        a7b a7bVar = this.pa;
        if (a7bVar != null) {
            a7bVar.b(this);
        }
        ul1 ul1Var = this.s;
        if (ul1Var != null) {
            ArrayList arrayList2 = ul1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                tl1 tl1Var = (tl1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = tl1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].J();
                        i4++;
                    }
                }
            }
        }
        wk2.e().h(this.dd);
    }

    @Override
    public void onDraw(Canvas canvas) {
        c1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        j2a n4 = n4();
        int i = 0;
        if (n4 != null && motionEvent.isFromSource(8194)) {
            float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.l0 + this.x0;
            motionEvent.offsetLocation(-this.r0, -topicSeparatorTopPadding);
            Rect rect = n4.b;
            if (n4.j0 != null && n4.k0) {
                motionEvent.offsetLocation((-rect.left) + n4.p0, -rect.top);
                try {
                    if (motionEvent.getX() >= 0.0f && motionEvent.getX() < n4.v0() && motionEvent.getY() >= 0.0f && motionEvent.getY() < n4.o0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    n4.j0.m(motionEvent, z);
                } finally {
                    motionEvent.offsetLocation(rect.left - n4.p0, rect.top);
                }
            }
            motionEvent.offsetLocation(this.r0, topicSeparatorTopPadding);
        }
        int x = (int) motionEvent.getX();
        int P1 = (int) P1(motionEvent);
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            while (true) {
                SparseArray sparseArray = this.Wb;
                if (i >= sparseArray.size()) {
                    break;
                } else if (((Rect) sparseArray.valueAt(i)).contains(x, P1)) {
                    int keyAt = sparseArray.keyAt(i);
                    if (keyAt != this.kc) {
                        this.kc = keyAt;
                        p3(keyAt, 32768, null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        bf2 bf2Var;
        int i3;
        ug7 ug7Var = this.W5;
        boolean z = true;
        if (ug7Var != null && (ug7Var.I() || this.b4 != cm.q.y)) {
            this.F0 = true;
            ug7 ug7Var2 = this.W5;
            this.W5 = null;
            bf2Var = this;
            bf2Var.D3(ug7Var2, this.N, this.I, this.H, this.J, false);
            bf2Var.F0 = false;
        } else {
            bf2Var = this;
        }
        bf2Var.j4();
        int i4 = bf2Var.c0 + bf2Var.j0 + bf2Var.l0 + bf2Var.y0 + bf2Var.A0 + bf2Var.h0;
        jx1 draftMessageMeasureController = bf2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null && draftMessageMeasureController.a(bf2Var.W5)) {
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
        bf2Var.gd = Math.max(0, i3 - i4);
        bf2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.S6) {
            ug7 ug7Var = this.W5;
            if (ug7Var != null && (charSequence2 = ug7Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.W5.v);
                return;
            }
            ug7 ug7Var2 = this.W5;
            if (ug7Var2 != null && (charSequence = ug7Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.W5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean p() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.p():boolean");
    }

    public final int p0(ug7 ug7Var, pg7 pg7Var, boolean z) {
        pg7 pg7Var2 = pg7Var;
        im imVar = this.X0;
        imVar.s0 = true;
        ImageReceiver imageReceiver = this.I7;
        imageReceiver.s0 = true;
        ImageReceiver imageReceiver2 = this.b8;
        imageReceiver2.s0 = true;
        ImageReceiver imageReceiver3 = this.N7;
        imageReceiver3.s0 = true;
        int i = 0;
        if (pg7Var2 != null) {
            ArrayList arrayList = pg7Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != pg7Var2.f.size()) {
                    pg7Var2.a();
                }
                this.Yd = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    ug7 ug7Var2 = (ug7) arrayList.get(i);
                    mg7 d = pg7Var2.d(ug7Var2);
                    if (d != null && (d.l & 1) != 0) {
                        C3(ug7Var2, pg7Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.v3)) {
                            Z3();
                            this.Yd = (int) (i2 + this.z3);
                            this.Zd = this.s3;
                        }
                        i2 = this.y0 + this.A0 + i2;
                    }
                    i++;
                    pg7Var2 = pg7Var;
                }
                return i2;
            }
        }
        C3(ug7Var, pg7Var, false, false, false, false);
        imVar.s0 = false;
        imageReceiver.s0 = false;
        imageReceiver2.s0 = false;
        imageReceiver3.s0 = false;
        Z3();
        return this.y0 + this.A0;
    }

    public void p1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Xb;
        float f2 = 1.0f;
        wk9 wk9Var = this.R;
        if (z2) {
            wk9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.b5 && o2()) {
            if (wk9Var.a > 0.0f) {
                G3();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = cm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (wk9Var.a > 0.0f ? 1 : (wk9Var.a == 0.0f ? 0 : -1));
            if2 if2Var = this.Hb;
            if (i <= 0 && if2Var.x0 && this.O == null && !this.Xb) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + if2Var.j0);
                wk9Var.A = 0.0f;
                wk9Var.B = false;
                if (if2Var.h) {
                    f2 = if2Var.L1;
                }
                wk9Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                wk9Var.A = 0.0f;
                wk9Var.B = false;
                if (if2Var.h) {
                    f2 = if2Var.L1;
                }
                wk9Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final boolean p2() {
        int selectionOverlayColor = getSelectionOverlayColor();
        if (selectionOverlayColor != 0 && selectionOverlayColor != -65536) {
            return true;
        }
        return false;
    }

    public final void p3(int i, int i2, String str) {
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
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        bf2 bf2Var;
        ArrayList arrayList;
        ve2 ve2Var = this.rb;
        int i2 = 0;
        if (ve2Var != null && ve2Var.b2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                D0(false);
                return true;
            } else if (this.W5.D == 16) {
                this.rb.W1(this, this.Y3, this.Z3);
                return true;
            } else {
                C0();
                return true;
            }
        }
        if (i == 2131296267) {
            E0();
        } else if (i == 2131296264) {
            ve2 ve2Var2 = this.rb;
            if (ve2Var2 != null) {
                if (this.W5.D == 16) {
                    ve2Var2.v(this, 0.0f, 0.0f);
                } else {
                    ve2Var2.W1(this, this.Y3, this.Z3);
                }
            }
        } else {
            if (i == 2131296265) {
                ve2 ve2Var3 = this.rb;
                if (ve2Var3 != null) {
                    TLRPC.Chat chat = this.Ta;
                    if (chat != null) {
                        bf2Var = this;
                        ve2Var3.P1(bf2Var, chat, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                    } else {
                        bf2Var = this;
                        TLRPC.User user = bf2Var.Ra;
                        if (user != null) {
                            ve2Var3.X(bf2Var, user, bf2Var.k1, bf2Var.l1);
                        } else if (bf2Var.Ua != null) {
                            ve2Var3.Q0(bf2Var);
                        }
                    }
                }
            } else {
                bf2Var = this;
                if (i == 2131296270) {
                    ve2 ve2Var4 = bf2Var.rb;
                    if (ve2Var4 != null) {
                        ve2Var4.E(bf2Var);
                    }
                } else if (i == 2131296263 && bf2Var.rb != null && (arrayList = bf2Var.W5.B2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        rg7 rg7Var = (rg7) obj;
                        if (rg7Var.R) {
                            bf2Var.rb.l1(rg7Var);
                            break;
                        }
                    }
                }
            }
            if ((!ug7.W4(bf2Var.W5.k) || bf2Var.W5.l4() || (bf2Var.W5.N3() && MediaController.x().H(bf2Var.W5))) && bf2Var.L4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        bf2Var = this;
        if (!ug7.W4(bf2Var.W5.k)) {
        }
        return true;
    }

    public final void q0(bf2 bf2Var) {
        if (bf2Var == null) {
            return;
        }
        bf2Var.l6 = this.l6;
        bf2Var.y6 = this.y6;
        bf2Var.n6 = this.n6;
        bf2Var.o6 = this.o6;
        bf2Var.p6 = this.p6;
        bf2Var.q6 = this.q6;
        bf2Var.r6 = this.r6;
        bf2Var.s6 = this.s6;
        bf2Var.t6 = this.t6;
        bf2Var.u6 = this.u6;
        bf2Var.v6 = this.v6;
        bf2Var.w6 = this.w6;
        bf2Var.z6 = this.z6;
        bf2Var.A6 = this.A6;
        bf2Var.B6 = this.B6;
        bf2Var.e7 = this.e7;
        bf2Var.f7 = this.f7;
        bf2Var.g7 = this.g7;
        bf2Var.h7 = this.h7;
        bf2Var.i7 = this.i7;
    }

    public final boolean q1(Canvas canvas) {
        boolean z = this.Xb;
        float f = 1.0f;
        wk9 wk9Var = this.R;
        if (z) {
            wk9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.b5 || !o2()) {
            return false;
        }
        if (wk9Var.a > 0.0f) {
            G3();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (wk9Var.a > 0.0f ? 1 : (wk9Var.a == 0.0f ? 0 : -1));
        if2 if2Var = this.Hb;
        if (i <= 0 && if2Var.x0 && this.O == null && !this.Xb) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + if2Var.j0);
            if (if2Var.h) {
                f = if2Var.L1;
            }
            wk9Var.e(canvas, f);
            canvas.restore();
        } else {
            if (if2Var.h) {
                f = if2Var.L1;
            }
            wk9Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final boolean q2() {
        ArrayList arrayList;
        sg7 sg7Var = this.s3;
        if (sg7Var != null && (arrayList = sg7Var.f) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((rg7) obj).y.isEmpty()) {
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
                if (!((rg7) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void q3(boolean z, boolean z2) {
        pg7 pg7Var;
        pg7 pg7Var2;
        ug7 ug7Var;
        if (!z2 || (ug7Var = this.W5) == null || !ug7Var.a0) {
            if (z) {
                this.u3 = null;
                CheckBoxBase checkBoxBase = this.p1;
                f6c f6cVar = this.pc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, f6cVar, this);
                    this.p1 = checkBoxBase2;
                    if (this.R0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.F != f6cVar) {
                    checkBoxBase.F = f6cVar;
                    checkBoxBase.b();
                }
            }
            if (z && (((pg7Var = this.N) != null && pg7Var.d.size() > 1) || ((pg7Var2 = this.Y5) != null && pg7Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase3 = this.o1;
                f6c f6cVar2 = this.pc;
                if (checkBoxBase3 == null) {
                    CheckBoxBase checkBoxBase4 = new CheckBoxBase(21, f6cVar2, this);
                    this.o1 = checkBoxBase4;
                    if (!checkBoxBase4.y) {
                        checkBoxBase4.y = true;
                        checkBoxBase4.b();
                    }
                    if (this.R0) {
                        this.o1.l = true;
                    }
                } else if (checkBoxBase3.F != f6cVar2) {
                    checkBoxBase3.F = f6cVar2;
                    checkBoxBase3.b();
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

    public final void r0(bf2 bf2Var) {
        a7b a7bVar;
        if (bf2Var != null && (a7bVar = bf2Var.pa) != null) {
            int i = (Integer) a7bVar.k.get(bf2Var);
            if (i == null) {
                i = 0;
            }
            this.qa = i;
            a7b a7bVar2 = this.pa;
            if (a7bVar2 != null) {
                a7bVar2.k.put(this, i);
            }
        }
    }

    public final void r1(Canvas canvas, d1a d1aVar, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (d1aVar != null && f > 0.0f && d1aVar.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.r0, this.x0);
            d1aVar.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final void r2(int i, int i2, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int i3 = i2 - i;
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                break;
            }
            rg7 rg7Var = (rg7) arrayList.get(i4);
            if (i >= rg7Var.n && i < rg7Var.r) {
                this.D0 = i4;
                n3();
                try {
                    ci6 h3 = h3();
                    h3.c = true;
                    h3.d(rg7Var.e, i, 0.0f);
                    rg7Var.e.getSelectionPath(i, i2, h3);
                    h3.a();
                    float f = rg7Var.w + rg7Var.h;
                    if (i2 >= rg7Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            rg7 rg7Var2 = (rg7) arrayList.get(i5);
                            int i6 = rg7Var2.r - rg7Var2.n;
                            ci6 h32 = h3();
                            h32.c = true;
                            float f2 = f + rg7Var2.f;
                            h32.d(rg7Var2.e, 0, f2);
                            f = f2 + rg7Var2.w + rg7Var2.h;
                            rg7Var2.e.getSelectionPath(0, i2 - rg7Var2.n, h32);
                            h32.a();
                            if (i2 < (rg7Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.E0) {
                        this.E6 = true;
                        this.F6 = 2500;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                invalidate();
            } else {
                i4++;
            }
        }
        this.p3 = -1;
        this.q3 = -1;
    }

    public final void r3(boolean z, boolean z2) {
        this.J6 = z;
        this.C6 = z2;
        e4();
        if (this.I4) {
            this.K4.o = B2();
        } else {
            this.J4.p = B2();
        }
        invalidate();
    }

    @Override
    public final void requestLayout() {
        if (this.F0) {
            return;
        }
        super.requestLayout();
    }

    public final void s0(bf2 bf2Var) {
        bf2Var.K3(this.Rc, this.Tc, this.Uc, this.Vc, this.Wc, this.O0, this.P0, this.Cb, this.Db, this.Sc);
    }

    public final void s1(Canvas canvas) {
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
        im imVar;
        float f12;
        Path path;
        i6g i6gVar;
        if (this.Yb) {
            f = cm.M(4.0f);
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
            f2 = cm.H.getInterpolation(this.ac);
        } else {
            f2 = this.ac;
        }
        if2 if2Var = this.Hb;
        if (if2Var.l2) {
            boolean z3 = this.Yb;
            float f19 = if2Var.L1;
            if (!z3) {
                f19 = 1.0f - f19;
            }
            f = cm.M(4.0f) * f19;
        }
        float M = (cm.M(16.0f) * f2) + f;
        a5a g4 = g4();
        float O = cm.O(1.5f) + M;
        int i = (this.ac > 0.0f ? 1 : (this.ac == 0.0f ? 0 : -1));
        im imVar2 = this.X0;
        if (i > 0) {
            float f20 = imVar2.Q0;
            float f21 = f20 / 2.0f;
            if (g4 != null) {
                c2 = 1;
                path = g4.e(imVar2.O0, imVar2.P0, f20);
            } else {
                c2 = 1;
                path = null;
            }
            i6g i6gVar2 = j6c.mm;
            if (i6gVar2 == null) {
                ?? obj = new Object();
                f4 = 1.5f;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, lq2.o(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                obj.b = radialGradient;
                Paint paint = new Paint();
                obj.c = paint;
                c = 0;
                obj.d = new Matrix();
                paint.setShader(radialGradient);
                j6c.mm = obj;
                i6gVar = obj;
            } else {
                c = 0;
                f4 = 1.5f;
                i6gVar = i6gVar2;
            }
            float q = imVar2.q();
            float r = imVar2.r();
            float f22 = this.ac;
            f5 = 0.10666667f;
            Paint paint2 = (Paint) i6gVar.c;
            f7 = 2.0f;
            Matrix matrix = (Matrix) i6gVar.d;
            f3 = 0.0f;
            f6 = 1.0f;
            int i2 = ((int) q) + (((int) r) << 12) + (((int) f21) << 24);
            if (i2 != i6gVar.a) {
                i6gVar.a = i2;
                matrix.reset();
                float f23 = f21 / 100.0f;
                matrix.setTranslate(q, r);
                matrix.preScale(f23, f23);
                ((RadialGradient) i6gVar.b).setLocalMatrix(matrix);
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
        float O2 = cm.O(f4) + imVar2.O0 + M;
        float O3 = cm.O(f4) + imVar2.P0 + M;
        float v = (imVar2.v() - cm.O(f4)) - M;
        float w = (imVar2.w() - cm.O(f4)) - M;
        RectF rectF = this.i4;
        rectF.set(O2, O3, v, w);
        if (this.Zb == f6 && (this.U1 || getVideoTranscriptionProgress() <= f3)) {
            alpha = -1;
        } else {
            alpha = j6c.e2.getAlpha();
            Paint paint3 = j6c.e2;
            float f24 = this.Zb;
            if (!this.U1) {
                f8 = f6 - getVideoTranscriptionProgress();
            } else {
                f8 = f6;
            }
            paint3.setAlpha((int) (f24 * f8 * alpha));
        }
        iyc iycVar = this.nc;
        if (iycVar != null && iycVar.j) {
            float f25 = imVar2.O0;
            float f26 = imVar2.P0;
            iycVar.setBounds((int) f25, (int) f26, (int) (f25 + imVar2.Q0), (int) (f26 + imVar2.R0));
            this.nc.draw(canvas);
        }
        int alpha2 = j6c.e2.getAlpha();
        float strokeWidth = j6c.e2.getStrokeWidth();
        if (this.Zb == f6) {
            f9 = this.W5.b0;
        } else {
            f9 = this.jc;
        }
        if (f2 > f3) {
            float width = rectF.width() / f7;
            j6c.e2.setStrokeWidth((0.5f * strokeWidth * this.ac) + strokeWidth);
            j6c.e2.setAlpha((int) (alpha2 * this.ac * 0.3f));
            if (g4 != null) {
                float f27 = imVar2.O0;
                float f28 = imVar2.P0;
                float f29 = imVar2.Q0;
                z4a z4aVar = g4.k;
                imVar = imVar2;
                z4aVar.a(g4.a.a, f27, f28, f29, O);
                canvas.drawPath(z4aVar.a, j6c.e2);
            } else {
                imVar = imVar2;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, j6c.e2);
            }
            j6c.e2.setAlpha(alpha2);
            if (g4 != null) {
                z4a z4aVar2 = g4.k;
                z4aVar2.a(g4.a.a, imVar.O0, imVar.P0, imVar.Q0, O);
                f10 = O;
                float[] fArr = z4aVar2.b;
                float floor = (f9 - ((float) Math.floor(f9))) * 512.0f;
                int i3 = (int) floor;
                float f30 = floor - i3;
                int i4 = (i3 + 384) % 512;
                int i5 = i4 << 1;
                float f31 = fArr[i5];
                int i6 = ((i4 + 1) % 512) << 1;
                float z4 = nk4.z(fArr[i6], f31, f30, f31);
                float[] fArr2 = this.ga;
                fArr2[c] = z4;
                float f32 = fArr[i5 + 1];
                float z5 = nk4.z(fArr[i6 + 1], f32, f30, f32);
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
            j6c.g2.setColor(-1);
            Paint paint4 = j6c.g2;
            float f33 = f6;
            float min = Math.min(f33, f2) * 255.0f;
            if (!this.U1) {
                f12 = f33 - getVideoTranscriptionProgress();
            } else {
                f12 = 1.0f;
            }
            paint4.setAlpha((int) (min * f12));
            canvas.drawCircle(this.ec, this.fc, (cm.M(3.0f) * this.bc) + (cm.M(5.0f) * f2) + cm.M(3.0f), j6c.g2);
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
                alpha = j6c.e2.getAlpha();
            }
            float f36 = alpha2;
            j6c.e2.setAlpha((int) ((1.0f - this.ic) * f36));
            t1(canvas, g4, f10, f9);
            j6c.e2.setAlpha((int) (f36 * this.ic));
            t1(canvas, g4, f10, this.hc);
        } else {
            t1(canvas, g4, f10, f9);
        }
        if (alpha != -1) {
            j6c.e2.setAlpha(alpha);
        }
        j6c.e2.setStrokeWidth(strokeWidth);
    }

    public final void s3(boolean z, boolean z2, boolean z3) {
        ug7 ug7Var;
        if (z || !z3 || (ug7Var = this.W5) == null || !ug7Var.a0) {
            CheckBoxBase checkBoxBase = this.p1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.o1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            kf7 kf7Var = this.sb;
            float f = 0.0f;
            if (kf7Var.e == z2) {
                if (kf7Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    kf7Var.d = f;
                    kf7Var.f = false;
                    return;
                }
                return;
            }
            kf7Var.e = z2;
            kf7Var.f = z3;
            if (z3) {
                kf7Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                kf7Var.d = f;
            }
            kf7Var.a();
            bf2 bf2Var = kf7Var.m;
            if (bf2Var != null) {
                bf2Var.invalidate();
                if (bf2Var.getParent() != null) {
                    ((ViewGroup) bf2Var.getParent()).invalidate();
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
        if (this.Fb) {
            this.Gb = f;
            invalidate();
        } else {
            super.setAlpha(f);
        }
        mg7 mg7Var = this.O;
        if ((mg7Var != null && (mg7Var.c != 0 || mg7Var.a != 0)) || ((this.x && !ug7.W4(this.W5.k)) || this.Y7 == null || this.Z7 == null)) {
            mg7 mg7Var2 = this.O;
            if (mg7Var2 != null) {
                int i = mg7Var2.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return;
                }
            }
            this.R.getClass();
        }
        invalidate();
    }

    public void setAnimationOffsetX(float f) {
        if (this.be != f) {
            this.be = f;
            l4();
        }
    }

    public void setAvatar(ug7 ug7Var) {
        if (ug7Var != null) {
            if (!this.M6 && !i2()) {
                this.Ka = null;
                return;
            }
            Drawable drawable = ug7Var.m2;
            ImageReceiver imageReceiver = this.I7;
            if (drawable != null) {
                imageReceiver.f0(drawable);
                return;
            }
            TLRPC.User user = this.Ia;
            ld0 ld0Var = this.J7;
            if (user != null) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                if (userProfilePhoto != null) {
                    this.Ka = userProfilePhoto.photo_small;
                } else {
                    this.Ka = null;
                }
                ld0Var.q(user);
                imageReceiver.U(this.Ia, ld0Var, null, fk6.e(360928), 1, false);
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
                if (chat.signature_profiles && ug7.B0(ug7Var.k) != 1271266957) {
                    long n = gl3.n(ug7Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = ug7Var.K1;
                    if (i >= 0) {
                        TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(n));
                        ld0Var.q(X1);
                        imageReceiver.T(X1, ld0Var, null);
                        return;
                    }
                    TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-n));
                    ld0Var.p(M0);
                    imageReceiver.T(M0, ld0Var, null);
                    return;
                }
                ld0Var.p(this.Ja);
                imageReceiver.T(this.Ja, ld0Var, null);
            } else if (ug7Var.v4()) {
                TLRPC.Photo photo = ug7Var.V0;
                if (photo != null) {
                    imageReceiver.c0(qy5.i(kj4.x(photo.sizes, cm.M(50.0f), false, null, true), ug7Var.V0), "50_50", ld0Var, null, null, 0);
                }
            } else {
                this.Ka = null;
                ld0Var.j(ug7Var.a1(), null, null, null);
                imageReceiver.c0(null, null, ld0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.setBackgroundTopY(boolean):void");
    }

    public void setDelegate(ve2 ve2Var) {
        this.rb = ve2Var;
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
            e4();
            if (this.I4) {
                this.K4.o = B2();
            } else {
                this.J4.p = B2();
            }
            invalidate();
            if (getParent() != null) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setImageCoords(RectF rectF) {
        B3(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public void setInstantButtonPressed(boolean z) {
        v61 v61Var = this.K2;
        if (v61Var == null) {
            v61Var = new v61(this);
            this.K2 = v61Var;
        }
        this.J2 = z;
        v61Var.c(z);
    }

    public void setInvalidateListener(Runnable runnable) {
        this.fd = runnable;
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

    public void setMessageObjectInternal(defpackage.ug7 r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.setMessageObjectInternal(ug7):void");
    }

    public void setOverrideInvalidate(Runnable runnable) {
        this.ed = runnable;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        e4();
        if (this.I4) {
            this.K4.o = B2();
        } else {
            this.J4.p = B2();
        }
        invalidate();
    }

    public void setResourcesProvider(f6c f6cVar) {
        this.pc = f6cVar;
        this.Q.b = f6cVar;
        RadialProgress2 radialProgress2 = this.T0;
        if (radialProgress2 != null) {
            radialProgress2.F = f6cVar;
        }
        RadialProgress2 radialProgress22 = this.U0;
        if (radialProgress22 != null) {
            radialProgress22.F = f6cVar;
        }
        s4a s4aVar = this.j3;
        if (s4aVar != null) {
            s4aVar.n = f6cVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.de = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        nk4.b(this, z);
    }

    public void setScrimReaction(Integer num) {
        this.R.z = num;
    }

    public void setSelectedBackgroundProgress(float f) {
        this.yb = f;
        invalidate();
    }

    public void setShowTopic(boolean z) {
        if (this.md != z) {
            this.md = z;
            t2();
            invalidate();
        }
    }

    public void setSlidingOffset(float f) {
        if (this.ae != f) {
            this.ae = f;
            l4();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.sc;
            if (i >= arrayList.size()) {
                break;
            }
            ((b7b) arrayList.get(i)).invalidateSelf();
            i++;
        }
        sg7 sg7Var = this.s3;
        if (sg7Var != null && sg7Var.f != null) {
            for (int i2 = 0; i2 < this.s3.f.size(); i2++) {
                rg7 rg7Var = (rg7) this.s3.f.get(i2);
                for (int i3 = 0; i3 < rg7Var.y.size(); i3++) {
                    ((b7b) rg7Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            for (int i4 = 0; i4 < getMessageObject().B2.size(); i4++) {
                rg7 rg7Var2 = (rg7) getMessageObject().B2.get(i4);
                for (int i5 = 0; i5 < rg7Var2.y.size(); i5++) {
                    ((b7b) rg7Var2.y.get(i5)).invalidateSelf();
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

    public final void t0() {
        if (this.s7 == null) {
            this.s7 = new ImageReceiver[3];
            this.t7 = new ld0[3];
            this.u7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.s7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.s7[i].p0(cm.M(12.0f));
                    this.t7[i] = new ld0((f6c) null);
                    this.t7[i].s(cm.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void t1(Canvas canvas, a5a a5aVar, float f, float f2) {
        if (a5aVar == null) {
            Paint paint = j6c.e2;
            canvas.drawArc(this.i4, -90.0f, f2 * 360.0f, false, paint);
            return;
        }
        Path path = this.fa;
        if (path == null) {
            path = new Path();
            this.fa = path;
        }
        Path path2 = path;
        im imVar = this.X0;
        a5aVar.h(imVar.O0, imVar.P0, imVar.Q0, f, f2, path2);
        canvas.drawPath(this.fa, j6c.e2);
    }

    public final void t2() {
        ve2 ve2Var = this.rb;
        if (ve2Var != null && ve2Var.i()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean t3(boolean z) {
        oo7 oo7Var;
        bf2 bf2Var;
        if (this.W5.Y2()) {
            Drawable s = this.X0.s();
            if (s instanceof ai9) {
                final ai9 ai9Var = (ai9) s;
                String C0 = this.W5.C0();
                TLRPC.TL_messages_stickerSet o0 = l47.d0(this.g6).o0(C0);
                if (o0 == null) {
                    l47.d0(this.g6).e1(C0, true, true);
                    return false;
                }
                int D0 = this.W5.D0();
                if ("🎰".equals(this.W5.C0())) {
                    if (D0 >= 0 && D0 <= 64) {
                        z4b z4bVar = (z4b) ai9Var;
                        if (z4bVar.W0 == null && !z4bVar.X0) {
                            int i = D0 - 1;
                            int T = z4b.T(i & 3);
                            int T2 = z4b.T((i >> 2) & 3);
                            int T3 = z4b.T(i >> 4);
                            if (T == 4 && T2 == 4 && T3 == 4) {
                                T = 5;
                                T3 = 5;
                                T2 = 5;
                            }
                            z4bVar.d1 = T;
                            z4bVar.e1 = T2;
                            z4bVar.f1 = T3;
                            ug7 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            z4bVar.X0 = true;
                            bf2Var = this;
                            Utilities.e.b(new dd5(z4bVar, o0, i2, messageObject, bf2Var, z, (byte) 5));
                        } else {
                            bf2Var = this;
                        }
                        if (bf2Var.W5.S3()) {
                            ai9Var.O(Integer.MAX_VALUE, bf2Var.Ob);
                        }
                        bf2Var.W5.n1 = false;
                    } else {
                        bf2Var = this;
                    }
                    if (ai9Var.o0 == null && !ai9Var.a1 && o0.documents.size() > 0) {
                        z4b z4bVar2 = (z4b) ai9Var;
                        if (z4bVar2.o0 == null && !z4bVar2.a1) {
                            z4bVar2.a1 = true;
                            Utilities.e.b(new tj7(z4bVar2, o0, bf2Var.getMessageObject().K1, bf2Var.getMessageObject(), bf2Var, (byte) 27));
                            return true;
                        }
                    }
                } else {
                    if (ai9Var.o0 == null && !ai9Var.a1 && o0.documents.size() > 0) {
                        TLRPC.Document document = o0.documents.get(0);
                        kj4.H(this.g6);
                        File L = kj4.L(document, null, true, true);
                        if (ai9Var.o0 == null && !ai9Var.a1) {
                            final String y2 = cm.y2(L, 0);
                            if (TextUtils.isEmpty(y2)) {
                                bw3.q(this.g6).a(kj4.s(null, document), this.W5, this);
                                kj4.H(this.g6).Z(document, o0, 1, 1);
                            } else {
                                ai9Var.a1 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final ai9 ai9Var2 = ai9Var;
                                                String str = y2;
                                                if (ai9Var2.Y0) {
                                                    cm.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            ai9 ai9Var3 = ai9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    ai9Var3.a1 = false;
                                                                    if (!ai9Var3.X0 && ai9Var3.Y0) {
                                                                        ai9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    ai9Var3.g();
                                                                    ai9Var3.E();
                                                                    ai9Var3.t();
                                                                    return;
                                                                default:
                                                                    ai9Var3.X0 = false;
                                                                    if (!ai9Var3.a1 && ai9Var3.Y0) {
                                                                        ai9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                ai9Var2.W0 = RLottieNative.b(str, null, null, null);
                                                if (ai9Var2.W0 != null) {
                                                    i3 = ai9Var2.W0.a[0];
                                                }
                                                if (ai9Var2.W0 != null) {
                                                    int i4 = ai9Var2.W0.a[1];
                                                }
                                                cm.f3(new do7(ai9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final ai9 ai9Var3 = ai9Var;
                                                ai9Var3.o0 = RLottieNative.b(y2, ai9Var3.e, null, null);
                                                cm.f3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        ai9 ai9Var32 = ai9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                ai9Var32.a1 = false;
                                                                if (!ai9Var32.X0 && ai9Var32.Y0) {
                                                                    ai9Var32.y(true);
                                                                    return;
                                                                }
                                                                ai9Var32.g();
                                                                ai9Var32.E();
                                                                ai9Var32.t();
                                                                return;
                                                            default:
                                                                ai9Var32.X0 = false;
                                                                if (!ai9Var32.a1 && ai9Var32.Y0) {
                                                                    ai9Var32.y(true);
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
                        bw3.q(this.g6).v(this);
                    }
                    if (D0 >= 0 && D0 < o0.documents.size()) {
                        if (!z && this.W5.S3() && (oo7Var = (oo7) ep7.s1(this.g6).G3.get(C0)) != null && oo7Var.b == D0) {
                            ai9Var.O(oo7Var.a, this.Ob);
                        }
                        TLRPC.Document document2 = o0.documents.get(Math.max(D0, 0));
                        kj4.H(this.g6);
                        File L2 = kj4.L(document2, null, true, true);
                        if (ai9Var.W0 == null && !ai9Var.X0) {
                            final String y22 = cm.y2(L2, 0);
                            if (TextUtils.isEmpty(y22)) {
                                bw3.q(this.g6).a(kj4.s(null, document2), this.W5, this);
                                kj4.H(this.g6).Z(document2, o0, 1, 1);
                                this.W5.n1 = false;
                            } else {
                                if (z && ai9Var.U == null && ai9Var.V == null && ai9Var.T == null) {
                                    ai9Var.N = (byte) 2;
                                    ai9Var.Z0 = true;
                                }
                                ai9Var.X0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final ai9 ai9Var2 = ai9Var;
                                                String str = y22;
                                                if (ai9Var2.Y0) {
                                                    cm.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            ai9 ai9Var32 = ai9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    ai9Var32.a1 = false;
                                                                    if (!ai9Var32.X0 && ai9Var32.Y0) {
                                                                        ai9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    ai9Var32.g();
                                                                    ai9Var32.E();
                                                                    ai9Var32.t();
                                                                    return;
                                                                default:
                                                                    ai9Var32.X0 = false;
                                                                    if (!ai9Var32.a1 && ai9Var32.Y0) {
                                                                        ai9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                ai9Var2.W0 = RLottieNative.b(str, null, null, null);
                                                if (ai9Var2.W0 != null) {
                                                    i3 = ai9Var2.W0.a[0];
                                                }
                                                if (ai9Var2.W0 != null) {
                                                    int i4 = ai9Var2.W0.a[1];
                                                }
                                                cm.f3(new do7(ai9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final ai9 ai9Var3 = ai9Var;
                                                ai9Var3.o0 = RLottieNative.b(y22, ai9Var3.e, null, null);
                                                cm.f3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        ai9 ai9Var32 = ai9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                ai9Var32.a1 = false;
                                                                if (!ai9Var32.X0 && ai9Var32.Y0) {
                                                                    ai9Var32.y(true);
                                                                    return;
                                                                }
                                                                ai9Var32.g();
                                                                ai9Var32.E();
                                                                ai9Var32.t();
                                                                return;
                                                            default:
                                                                ai9Var32.X0 = false;
                                                                if (!ai9Var32.a1 && ai9Var32.Y0) {
                                                                    ai9Var32.y(true);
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
                        bw3.q(this.g6).v(this);
                        this.W5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void u(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.u(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final int u0(int i, ug7 ug7Var) {
        TLRPC.Document F0;
        TLRPC.WebPage webPage;
        boolean z;
        int i2;
        ke2 ke2Var;
        ke2 ke2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = ug7Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            F0 = messageMedia.document;
            this.Q1 = F0;
        } else if (ug7Var.D == 0) {
            TLRPC.MessageMedia o1 = ug7.o1(ug7Var.k);
            if (o1 == null) {
                webPage = null;
            } else {
                webPage = o1.webpage;
            }
            if (webPage == null) {
                F0 = null;
            } else {
                F0 = webPage.document;
            }
            this.Q1 = F0;
        } else {
            F0 = ug7Var.F0();
            this.Q1 = F0;
        }
        int i4 = 0;
        if (F0 != null) {
            double d = 0.0d;
            if (ug7.V4(F0)) {
                E1();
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
                Typeface typeface = cm.a;
                j6c.H2.measureText("00:00");
                this.d7 = i3 - cm.M(18.0f);
                c3(ug7Var);
                int M = cm.M(174.0f) + this.V9;
                if (!this.U1) {
                    this.j7 = Math.min(i3, M + ((int) Math.ceil(j6c.H2.measureText(cm.h0((int) d, true, false)))));
                }
                this.K4.m = ug7Var;
                return 0;
            } else if (ug7.P4(this.Q1)) {
                this.P1 = (byte) 4;
                if (!ug7Var.t5()) {
                    d4();
                    String j0 = cm.j0(this.Q1.size, false, false);
                    this.l3 = (int) Math.ceil(j6c.w2.measureText(j0));
                    this.k3 = new StaticLayout(j0, j6c.w2, this.l3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (ug7.O3(this.Q1)) {
                E1();
                this.P1 = (byte) 5;
                int M2 = i3 - cm.M(92.0f);
                if (M2 < 0) {
                    M2 = cm.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(ug7Var.z1(true).replace('\n', ' '), j6c.I2, i6 - cm.M(12.0f), truncateAt);
                ke2 ke2Var3 = this.Q4;
                TextPaint textPaint = j6c.I2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                ke2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.Q4.d.getLineCount() > 0) {
                    this.Q4.e = -((int) Math.ceil(ke2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.Q4.d.getLineWidth(0);
                    if (cm.M(104.0f) + lineWidth > this.j7) {
                        this.j7 = cm.M(104.0f) + lineWidth;
                    }
                }
                this.Q4.f = new StaticLayout(TextUtils.ellipsize(ug7Var.x1(true).replace('\n', ' '), j6c.J2, i6, truncateAt), j6c.J2, i6, alignment, 1.0f, 0.0f, false);
                if (this.Q4.f.getLineCount() > 0) {
                    this.Q4.g = -((int) Math.ceil(ke2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.Q4.f.getLineWidth(0);
                    if (cm.M(104.0f) + lineWidth2 > this.j7) {
                        this.j7 = cm.M(104.0f) + lineWidth2;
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
                int ceil = (int) Math.ceil(j6c.H2.measureText(cm.l0(i7, i7)));
                this.d7 = this.j7 - cm.M(28.0f);
                return ceil;
            } else if (ug7.x3(this.Q1, ug7Var.E2())) {
                this.P1 = (byte) 2;
                if (!ug7Var.t5()) {
                    String M0 = on6.M0(2131753956, "AttachGif");
                    this.I3 = (int) Math.ceil(j6c.w2.measureText(M0));
                    TextPaint textPaint2 = j6c.w2;
                    int i8 = this.I3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.D3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = cm.j0(this.Q1.size, false, false);
                    this.l3 = (int) Math.ceil(j6c.w2.measureText(j02));
                    this.k3 = new StaticLayout(j02, j6c.w2, this.l3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.Q1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.Q1.mime_type.toLowerCase().startsWith("video/mp4"))) || ug7.b3(this.Q1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.R1 = z;
                if (!z) {
                    i3 += cm.M(30.0f);
                }
                int i9 = i3;
                this.P1 = (byte) 1;
                String C = kj4.C(this.Q1);
                if (C.length() == 0) {
                    C = on6.M0(2131753960, "AttachDocument");
                }
                StaticLayout c = gib.c(C, j6c.A2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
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
                int min = Math.min(i9 - cm.M(30.0f), (int) Math.ceil(j6c.w2.measureText("000.0 mm / ".concat(cm.j0(this.Q1.size, false, false)))));
                this.I3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(cm.j0(this.Q1.size, false, false) + " " + kj4.B(this.Q1), j6c.w2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.I3 < 0) {
                        this.I3 = cm.M(10.0f);
                    }
                    this.D3 = new StaticLayout(ellipsize2, j6c.w2, this.I3 + cm.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                if (this.R1) {
                    this.k4 = kj4.x(ug7Var.p0, 320, false, null, false);
                    this.l4 = kj4.x(ug7Var.p0, 40, false, null, false);
                    if (this.W5.C3() || (bw3.q(this.g6).l() & 1) == 0) {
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
                        im imVar = this.X0;
                        imVar.J0 = true;
                        imVar.K0 = true;
                    }
                    this.n4 = "86_86_b";
                    this.X0.Y(qy5.f(photoSize, ug7Var.n0), "86_86", qy5.f(this.l4, ug7Var.n0), this.n4, this.m4, 0L, null, ug7Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void u1(Canvas canvas, Integer num, float f, boolean z) {
        mg7 mg7Var = this.O;
        if (mg7Var != null) {
            int i = mg7Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        wk9 wk9Var = this.R;
        wk9Var.getClass();
        wk9Var.A = f;
        wk9Var.B = z;
        wk9Var.d(canvas, this.Hb.L1, num);
    }

    public final void u2() {
        if (this.N != null && getParent() != null) {
            ((ViewGroup) getParent()).invalidate();
        }
        invalidate();
    }

    public final void u3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            ev7 ev7Var = this.bd;
            if2 if2Var = this.Hb;
            if (ev7Var != null && ev7Var.h) {
                this.jd = 0.0f;
            } else {
                float f = i2 + i4 + if2Var.j0;
                this.jd = f - ((int) f);
            }
            drawable.setBounds((int) (i + if2Var.h0), (int) (i2 + if2Var.k0), (int) (i + i3 + if2Var.i0), (int) (i2 + i4 + if2Var.j0));
            if (drawable == this.T6) {
                this.Q8.set(drawable.getBounds());
            }
        }
    }

    public final boolean v() {
        if (this.W5.x2() && !this.W5.O0 && this.la == 0.0f && this.Y0.m() != null) {
            return false;
        }
        return true;
    }

    public final void v1(nv1 nv1Var, Canvas canvas, int i, Integer num, float f) {
        mg7 mg7Var = this.O;
        if (mg7Var != null) {
            int i2 = mg7Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        wk9 wk9Var = this.R;
        wk9Var.getClass();
        wk9Var.A = f;
        wk9Var.f(nv1Var, canvas, i, num);
    }

    public final boolean v2() {
        pg7 pg7Var;
        if (w2() && (pg7Var = this.N) != null && this.O != null && !pg7Var.b && !pg7Var.i) {
            return true;
        }
        return false;
    }

    public final void v3() {
        this.E6 = true;
        this.F6 = 1000;
        this.H6 = System.currentTimeMillis();
        invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        w2a w2aVar;
        yw8 yw8Var;
        kw8 kw8Var;
        we2 we2Var;
        we2 we2Var2;
        we2 we2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.M2;
            if (drawable != drawableArr[0] && drawable != this.E3 && drawable != drawableArr[1]) {
                ef2 ef2Var = this.b1;
                if (ef2Var != null) {
                    w2aVar = ef2Var.x;
                } else {
                    w2aVar = null;
                }
                if (drawable == w2aVar || drawable == this.b3 || drawable == this.jb || ((drawable != null && (((we2Var = this.Ic) != null && drawable == we2Var.k) || (((we2Var2 = this.Jc) != null && drawable == we2Var2.k) || ((we2Var3 = this.pd) != null && drawable == we2Var3.k)))) || ((this.R != null && (drawable instanceof jo)) || (drawable instanceof um6)))) {
                    return true;
                }
                hf2 hf2Var = this.A2;
                if (hf2Var == null || (kw8Var = hf2Var.l) == null || (drawable != kw8Var && drawable != kw8Var.a)) {
                    ArrayList arrayList = this.W4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        af2 af2Var = (af2) obj;
                        if (af2Var.w != drawable && ((yw8Var = af2Var.x) == null || (drawable != yw8Var && drawable != yw8Var.a && drawable != yw8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.w():void");
    }

    public final void w0() {
        float f;
        float f2;
        int i;
        int measureText;
        boolean z;
        if (this.x2) {
            A0(0);
        }
        if (this.x2 && this.u2 == null) {
            this.G2 = cm.M(33.0f);
            CharSequence charSequence = this.C2;
            if (charSequence == null) {
                byte b = this.B2;
                if (b == 12) {
                    charSequence = on6.M0(2131747414, null);
                } else if (b == 1) {
                    charSequence = on6.M0(2131747418, null);
                } else if (b == 29) {
                    charSequence = on6.M0(2131747415, null);
                } else if (b == 13) {
                    charSequence = on6.M0(2131745199, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = on6.M0(2131747392, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = on6.M0(2131747422, null);
                } else if (b == 10) {
                    charSequence = on6.M0(2131747419, null);
                } else if (b == 2) {
                    charSequence = on6.M0(2131747406, null);
                } else if (b == 3) {
                    charSequence = on6.M0(2131747393, null);
                } else if (b == 5) {
                    charSequence = on6.M0(2131743075, null);
                } else if (b == 6) {
                    charSequence = on6.M0(2131747420, null);
                } else if (b == 7) {
                    charSequence = on6.M0(2131747390, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = on6.M0(2131742885, null);
                    } else if (b == 14) {
                        charSequence = on6.M0(2131743077, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = on6.M0(2131752893, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = on6.M0(2131747395, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = on6.M0(2131743060, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = on6.M0(2131753333, null);
                        } else if (b == 20) {
                            charSequence = on6.M0(2131747410, null);
                        } else if (b == 21) {
                            charSequence = on6.M0(2131754215, null);
                        } else if (b == 23) {
                            charSequence = on6.M0(2131747391, null);
                        } else if (b == 24) {
                            charSequence = on6.M0(2131747413, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.me;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.g6).getCurrentTime()) {
                                    charSequence = on6.M0(2131747407, null);
                                    z = false;
                                } else {
                                    if (this.me.sold_out) {
                                        charSequence = on6.M0(2131747408, null);
                                    } else {
                                        charSequence = on6.M0(2131747409, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new mq2(2131231122, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = on6.M0(2131747389, null);
                            }
                        } else if (b == 27) {
                            charSequence = on6.M0(2131748765, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = on6.M0(2131743076, null);
                        } else {
                            charSequence = on6.M0(2131748878, null);
                        }
                    } else {
                        charSequence = on6.M0(2131753603, null);
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) ug7.o1(this.W5.k).webpage;
                    if (tL_webPage != null && tL_webPage.url.contains("voicechat=")) {
                        charSequence = on6.M0(2131742884, null);
                    } else {
                        charSequence = on6.M0(2131742885, null);
                    }
                }
            }
            if (this.W5.v4() && this.j7 < (measureText = (int) (j6c.G2.measureText(charSequence, 0, charSequence.length()) + cm.M(75.0f)))) {
                this.j7 = measureText;
            }
            int M = this.j7 - cm.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, j6c.G2, M, TextUtils.TruncateAt.END), j6c.G2, cm.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            this.G2 = i2 - cm.M(f2);
            int M2 = cm.M(46.0f) + this.y0;
            this.y0 = M2;
            if (this.W5.D == 12) {
                this.y0 = cm.M(14.0f) + M2;
            }
            if (this.W5.v4()) {
                this.y0 = cm.M(2.0f) + this.y0;
            }
            StaticLayout staticLayout2 = this.u2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.G2 - Math.ceil(this.u2.getLineWidth(0)))) / 2;
                if (this.B2 == 0) {
                    i = cm.M(8.0f);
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

    public final void w1(Canvas canvas, boolean z) {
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
        pg7 pg7Var;
        if ((!this.Y8 || z) && this.Z8 != 0) {
            mg7 mg7Var = this.O;
            if (mg7Var == null || (pg7Var = this.N) == null || !pg7Var.i || mg7Var.h) {
                boolean T3 = this.W5.T3();
                if2 if2Var = this.Hb;
                if (T3) {
                    float M2 = if2Var.j1 - cm.M(40.0f);
                    this.l9 = M2;
                    pg7 pg7Var2 = this.N;
                    if (pg7Var2 != null) {
                        this.l9 = (pg7Var2.m.e - this.be) + M2;
                    }
                } else {
                    float M3 = cm.M(8.0f) + if2Var.k1;
                    this.l9 = M3;
                    pg7 pg7Var3 = this.N;
                    if (pg7Var3 != null) {
                        this.l9 = (pg7Var3.m.g - this.be) + M3;
                    }
                    if (w2()) {
                        this.l9 = Math.min(this.l9, getCompactRight() - cm.M(32.0f));
                    }
                }
                float f7 = 0.0f;
                if (this.Z8 == 4) {
                    this.m9 = cm.M(6.0f);
                } else {
                    float M4 = (this.m7 + if2Var.j0) - cm.M(41.0f);
                    this.m9 = M4;
                    ug7 ug7Var = this.W5;
                    if (ug7Var.D == 19 && ug7Var.v2 < this.W9) {
                        M4 -= cm.M(22.0f);
                        this.m9 = M4;
                    }
                    pg7 pg7Var4 = this.N;
                    if (pg7Var4 != null) {
                        og7 og7Var = pg7Var4.m;
                        float f8 = M4 + og7Var.h;
                        this.m9 = f8;
                        if (og7Var.j) {
                            this.m9 = f8 - getTranslationY();
                        }
                    }
                    if (this.W5.V5()) {
                        wk9 wk9Var = this.R;
                        wk9Var.getClass();
                        if (this.Xb) {
                            this.m9 -= (1.0f - getVideoTranscriptionProgress()) * wk9Var.i(if2Var.L1);
                        } else if (wk9Var.a > 0.0f) {
                            this.m9 -= wk9Var.i(if2Var.L1);
                        }
                    }
                }
                if (this.Z8 != 4) {
                    float M5 = ((this.m7 + if2Var.j0) - cm.M(32.0f)) / 2.0f;
                    if (this.m9 < M5) {
                        this.m9 = M5;
                    }
                }
                if (this.W5.D == 19) {
                    if (this.Z8 == 3 && this.v7 != null) {
                        f6 = cm.M(18.0f);
                        this.m9 = f6;
                    } else {
                        this.m9 = 0.0f;
                        f6 = 0.0f;
                    }
                    this.m9 = f6 + this.tb;
                }
                if (!this.W5.T3() && this.Xb && !this.U1) {
                    if (this.M6) {
                        M = (cm.e3(this.f7, x2()) - cm.u) * 0.7f;
                    } else {
                        M = cm.M(50.0f);
                    }
                    if (this.Yb) {
                        f5 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f5 = 0.0f;
                    }
                    if (this.Yb) {
                        f7 = cm.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (if2Var.l2) {
                        boolean z2 = this.Yb;
                        float f9 = if2Var.L1;
                        if (!z2) {
                            f9 = 1.0f - f9;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f9 * M;
                        boolean z3 = this.Yb;
                        float f10 = if2Var.L1;
                        if (!z3) {
                            f10 = 1.0f - f10;
                        }
                        f7 = (1.0f - getVideoTranscriptionProgress()) * f10 * cm.M(28.0f);
                    }
                    this.l9 -= f5;
                    this.m9 -= f7;
                    if (w2()) {
                        float compactRight = getCompactRight() - cm.M(32.0f);
                        this.l9 = cm.U1(Math.min(this.X0.v() + cm.M(8.0f), compactRight), Math.min(this.l9 + f5, compactRight), getVideoTranscriptionProgress());
                    }
                }
                int i3 = 1;
                this.a9 = true;
                if (this.Z8 == 3) {
                    if (!this.x || ug7.W4(this.W5.k)) {
                        T0(canvas, 1.0f);
                        return;
                    }
                    return;
                }
                float f11 = this.l9;
                float f12 = this.m9;
                float M6 = cm.M(32.0f) + f11;
                float f13 = this.m9;
                if (this.b9 == 5) {
                    f = 64.0f;
                } else {
                    f = 32.0f;
                }
                RectF rectF = this.i4;
                rectF.set(f11, f12, M6, f13 + cm.M(f));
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
                    i2 = canvas.saveLayerAlpha(f14, this.m9, cm.M(32.0f) + f14, this.m9 + cm.M(64.0f), i4);
                } else {
                    c = 0;
                    f2 = 32.0f;
                    i = -1;
                    i2 = -1;
                }
                G3();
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
                        float M7 = cm.M(16.0f);
                        fArr[3] = M7;
                        fArr[2] = M7;
                        fArr[1] = M7;
                        fArr[c] = M7;
                    }
                    if (this.k9 == null) {
                        this.k9 = r2;
                        float M8 = cm.M(16.0f);
                        float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                    }
                    RectF rectF2 = cm.P;
                    float f15 = this.l9;
                    f3 = 16.0f;
                    f4 = 2.0f;
                    rectF2.set(f15, this.m9, cm.M(f2) + f15, this.m9 + cm.M(f2));
                    Path path3 = this.h9;
                    float[] fArr3 = this.j9;
                    Path.Direction direction = Path.Direction.CW;
                    path3.addRoundRect(rectF2, fArr3, direction);
                    rectF2.set(this.l9, this.m9 + cm.M(f2), this.l9 + cm.M(f2), this.m9 + cm.M(64.0f));
                    this.i9.addRoundRect(rectF2, this.k9, direction);
                    byte b = this.f9;
                    Path path4 = this.h9;
                    if (b == 4) {
                        canvas.drawPath(path4, a2(1.0f, 2));
                        canvas.drawPath(this.i9, a2(1.0f, 1));
                    } else {
                        canvas.drawPath(path4, a2(1.0f, 1));
                        canvas.drawPath(this.i9, a2(1.0f, 2));
                    }
                } else {
                    f3 = 16.0f;
                    f4 = 2.0f;
                    float M9 = cm.M(16.0f);
                    float M10 = cm.M(16.0f);
                    if (this.c9) {
                        i3 = 2;
                    }
                    canvas.drawRoundRect(rectF, M9, M10, a2(1.0f, i3));
                }
                byte b2 = this.Z8;
                if (b2 == 2) {
                    Drawable c2 = c2("drawableGoIcon");
                    ch0.s(c2, (this.l9 + cm.M(f3)) - (c2.getIntrinsicWidth() / f4), (this.m9 + cm.M(f3)) - (c2.getIntrinsicHeight() / f4));
                    c2.draw(canvas);
                } else {
                    float f16 = this.l9;
                    if (b2 == 4) {
                        int M11 = (int) (f16 + cm.M(f3));
                        int M12 = (int) (this.m9 + cm.M(f3));
                        Drawable c22 = c2("drawableCloseIcon");
                        int intrinsicWidth = c22.getIntrinsicWidth() / 2;
                        int intrinsicHeight = c22.getIntrinsicHeight() / 2;
                        c22.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                        ch0.s(c22, this.l9 + cm.M(4.0f), this.m9 + cm.M(4.0f));
                        canvas.save();
                        canvas.scale(0.65f, 0.65f, c22.getBounds().centerX(), c22.getBounds().centerY());
                        c22.draw(canvas);
                        canvas.restore();
                        if (this.b9 == 5) {
                            Drawable c23 = c2("drawableMoreIcon");
                            int intrinsicWidth2 = c23.getIntrinsicWidth() / 2;
                            int intrinsicHeight2 = c23.getIntrinsicHeight() / 2;
                            c23.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                            ch0.s(c23, this.l9 + cm.M(4.0f), this.m9 + cm.M(34.0f));
                            c23.draw(canvas);
                        }
                    } else {
                        int M13 = (int) (f16 + cm.M(f3));
                        int M14 = (int) (this.m9 + cm.M(f3));
                        Drawable c24 = c2("drawableShareIcon");
                        int intrinsicWidth3 = c24.getIntrinsicWidth() / 2;
                        int intrinsicHeight3 = c24.getIntrinsicHeight() / 2;
                        c24.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                        ch0.s(c24, this.l9 + cm.M(4.0f), this.m9 + cm.M(4.0f));
                        c24.draw(canvas);
                    }
                }
                if (i2 != i) {
                    canvas.restoreToCount(i2);
                }
            }
        }
    }

    public final boolean w2() {
        ug7 ug7Var;
        if (x2() && (ug7Var = this.W5) != null && !ug7Var.T3()) {
            return true;
        }
        return false;
    }

    public final void w3(byte[] bArr) {
        ug7 ug7Var = this.X5;
        if (ug7Var == null) {
            ug7Var = this.W5;
        }
        if (ug7Var == null) {
            this.u3 = null;
            return;
        }
        mh9 mh9Var = this.u3;
        if (mh9Var == null || !mh9Var.f || !Arrays.equals(mh9Var.g, bArr)) {
            this.u3 = new mh9(this, ug7Var.f1(), bArr);
        }
        this.E0 = true;
    }

    public final void x(int i, int i2, int i3) {
        int l1;
        boolean z;
        int i4;
        boolean z2;
        d1a d1aVar;
        boolean z3;
        if (this.W5.v4()) {
            this.j7 = cm.M(31.0f) + i3;
        } else if (o4()) {
            this.j7 = cm.M(31.0f) + i3;
        } else {
            wk9 wk9Var = this.R;
            if (!wk9Var.p) {
                l1 = wk9Var.r;
            } else {
                l1 = this.W5.l1();
            }
            boolean z4 = false;
            if (!wk9Var.p) {
                if (i - l1 >= i2 && !this.W5.w2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.X1) {
                    this.y0 = cm.M(14.0f) + this.y0;
                }
            } else if ((this.y1 || ((!this.U1 || this.W5.v4()) && !j2() && !this.V1 && !this.W1 && !this.X1)) && i - l1 >= i2 && !this.W5.w2) {
                z = false;
            } else {
                z = true;
            }
            if (this.W5.L4()) {
                z = true;
            }
            if (wk9Var.p && (d1aVar = this.W5.y2) != null) {
                ArrayList arrayList = d1aVar.h;
                ArrayList arrayList2 = d1aVar.g;
                if (!arrayList2.isEmpty() && !d1aVar.d && !d1aVar.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((vz9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((yz9) y40.g(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            ug7 ug7Var = this.W5;
            if ((ug7Var.F2 && wk9Var.p) || ((ug7Var.J2 && wk9Var.p) || ug7Var.A3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (wk9Var.p && T2() && !TextUtils.isEmpty(this.W5.z) && !this.z1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2()) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.y0 = cm.M(i4) + this.y0;
                    this.k7 = true;
                }
                int M = cm.M(31.0f) + Math.max(i3, l1);
                this.j7 = M;
                boolean T3 = this.W5.T3();
                int i6 = this.V9;
                if (T3) {
                    i6 += cm.M(17.0f);
                }
                this.j7 = ny6.c(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - l1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.j7 = cm.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.j7 = cm.M(31.0f) + Math.max(i3, l1 + i2);
                }
            }
            if (w2()) {
                this.j7 = cm.M(31.0f) + i;
            }
        }
    }

    public final void x0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.x0(long, long):void");
    }

    public final void x1(Canvas canvas, sg7 sg7Var, Path path, boolean z, float f, float f2, float f3) {
        CornerPathEffect cornerPathEffect;
        float f4;
        int i;
        if (!path.isEmpty() && f2 > 0.0f) {
            RectF rectF = this.ud;
            path.computeBounds(rectF, false);
            canvas.save();
            canvas.scale(f, f, rectF.centerX(), rectF.centerY());
            this.vd.setColor(j6c.p1(f2 * f3, this.Bd));
            Paint paint = this.vd;
            if (z) {
                cornerPathEffect = ci6.c();
            } else {
                cornerPathEffect = null;
            }
            paint.setPathEffect(cornerPathEffect);
            canvas.drawPath(path, this.vd);
            canvas.clipRect(rectF);
            canvas.clipPath(path);
            float f5 = 1.0f / f;
            canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
            ArrayList arrayList = sg7Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                rg7 rg7Var = (rg7) obj;
                StaticLayout staticLayout = rg7Var.e;
                if (staticLayout != null) {
                    TextPaint paint2 = staticLayout.getPaint();
                    int color = paint2.getColor();
                    paint2.setColor(j6c.p1(f3, lq2.f(f2, lq2.o(color, 255), this.Cd)));
                    canvas.save();
                    if (rg7Var.n()) {
                        float f6 = sg7Var.e;
                        if (rg7Var.M) {
                            i = cm.M(10.0f);
                        } else {
                            i = 0;
                        }
                        f4 = f6 - i;
                    } else {
                        f4 = 0.0f;
                    }
                    canvas.translate(-f4, rg7Var.r(sg7Var.f, this.Hb) + this.jd + rg7Var.f);
                    rg7Var.e.draw(canvas);
                    canvas.restore();
                    paint2.setColor(color);
                }
            }
            canvas.restore();
        }
    }

    public final boolean x2() {
        ug7 ug7Var = this.W5;
        if (ug7Var != null) {
            return ug7Var.U2();
        }
        return j6c.g1(this.pc);
    }

    public final void x3(CharacterStyle characterStyle) {
        int i;
        int i2;
        int i3;
        int i4;
        ug7 ug7Var = this.X5;
        if (ug7Var == null) {
            ug7Var = this.W5;
        }
        this.E0 = false;
        ArrayList arrayList = this.D4;
        if (ug7Var != null && ug7Var.k.message != null && characterStyle != null) {
            if (this.s3 != null && !TextUtils.isEmpty(ug7Var.z)) {
                CharSequence charSequence = ug7Var.z;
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
                            rg7 rg7Var = (rg7) this.s3.f.get(i6);
                            if (i4 >= rg7Var.n && i4 < rg7Var.r) {
                                this.D0 = i6;
                                this.E0 = false;
                                n3();
                                try {
                                    ci6 h3 = h3();
                                    h3.d(rg7Var.e, i4, 0.0f);
                                    rg7Var.e.getSelectionPath(i4, i3, h3);
                                    if (i3 >= rg7Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.s3.f.size(); i7++) {
                                            rg7 rg7Var2 = (rg7) this.s3.f.get(i7);
                                            int i8 = rg7Var2.r - rg7Var2.n;
                                            ci6 h32 = h3();
                                            h32.d(rg7Var2.e, 0, rg7Var2.w);
                                            rg7Var2.e.getSelectionPath(0, i3 - rg7Var2.n, h32);
                                            if (i3 < (rg7Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = ug7Var.v;
            if ((charSequence2 instanceof Spanned) && ug7Var.B2 != null) {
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
                    for (int i10 = 0; i10 < ug7Var.B2.size(); i10++) {
                        rg7 rg7Var3 = (rg7) ug7Var.B2.get(i10);
                        if (i2 >= rg7Var3.n && i2 < rg7Var3.r) {
                            this.D0 = i10;
                            this.E0 = false;
                            n3();
                            try {
                                ci6 h33 = h3();
                                h33.d(rg7Var3.e, i2, 0.0f);
                                rg7Var3.e.getSelectionPath(i2, i, h33);
                                if (i >= rg7Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < ug7Var.B2.size(); i11++) {
                                        rg7 rg7Var4 = (rg7) ug7Var.B2.get(i11);
                                        int i12 = rg7Var4.r - rg7Var4.n;
                                        ci6 h34 = h3();
                                        h34.d(rg7Var4.e, 0, rg7Var4.w);
                                        rg7Var4.e.getSelectionPath(0, i - rg7Var4.n, h34);
                                        if (i < (rg7Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                pj4.g(e2, true);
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
                n3();
                invalidate();
            }
        } else if (!arrayList.isEmpty()) {
            this.D0 = -1;
            this.E0 = false;
            n3();
            invalidate();
        }
    }

    public final void y() {
        StaticLayout staticLayout;
        if (this.W5.D == 20 && (staticLayout = this.wa) != null) {
            im imVar = this.X0;
            this.ua = fr1.x(imVar.Q0, staticLayout.getWidth(), 2.0f, this.V6);
            this.va = fr1.x(imVar.R0, this.wa.getHeight(), 2.0f, this.X6 + imVar.P0);
        }
    }

    public final void y0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = py5.z().t(kj4.C(document));
        if (t != null) {
            x0(t[0], t[1]);
        } else {
            x0(this.W5.H0, document.size);
        }
    }

    public final void y1(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, float f2, float f3, float f4, boolean z6, boolean z7) {
        float photoBottom;
        float f5;
        float f6;
        float f7;
        int M;
        int M2;
        int i;
        Drawable c2;
        Drawable drawable;
        int u0;
        float f8;
        ug7 ug7Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.P1 != 7 || ((ug7Var = this.W5) != null && ug7Var.k4())) {
            photoBottom = getPhotoBottom() + this.z0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.R.i(this.Hb.L1) + cm.M(this.M ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - cm.M(8.5f);
        ug7 ug7Var2 = this.W5;
        float M4 = (ug7Var2 == null || !ug7Var2.R2()) ? 0.0f : cm.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            ru7 ru7Var = j6c.y3;
            if (P3()) {
                if (this.W5.W5()) {
                    f5 = 1.0f;
                    u0 = j6c.u0(j6c.Tc, this.pc);
                    int i2 = this.l7;
                    f8 = z5 ? 24.0f : 22.0f;
                    ru7Var.getClass();
                    f7 = 4.0f;
                    ch0.s(ru7Var, ((i2 - cm.M(f8)) - cm.M(12.0f)) + M4, (M3 - cm.M(12.0f)) + f2);
                    ru7Var.setAlpha((int) (this.q4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    u0 = j6c.u0(j6c.ed, this.pc);
                    int i3 = this.l7;
                    f8 = z5 ? 24.0f : 22.0f;
                    ru7Var.getClass();
                    ch0.s(ru7Var, ((i3 - cm.M(f8)) - cm.M(12.0f)) + M4, (M3 - cm.M(12.0f)) + f2);
                    ru7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                u0 = j6c.u0(j6c.yb, this.pc);
                ru7Var.getClass();
                f6 = 18.5f;
                ch0.s(ru7Var, (this.l7 - cm.M(18.5f)) - cm.M(12.0f), ((f3 - cm.M(8.5f)) - cm.M(12.0f)) + f2);
                ru7Var.setAlpha((int) (f10 * 255.0f));
            }
            ru7Var.a(u0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, ru7Var.getBounds().centerX(), ru7Var.getBounds().centerY());
            }
            ru7Var.draw(canvas);
            ru7Var.setAlpha(255);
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
            if (P3()) {
                if (z6) {
                    canvas.save();
                }
                if (this.W5.W5()) {
                    drawable = c2("drawableMsgStickerCheck");
                    if (z) {
                        if (z6) {
                            canvas.translate(cm.M(4.8f) * (f5 - f4), 0.0f);
                        }
                        ch0.s(drawable, ((this.l7 - cm.M(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        ch0.s(drawable, ((this.l7 - cm.M(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.q4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * cm.M(4.8f), 0.0f);
                        }
                        ch0.s(j6c.z3, (this.l7 - cm.M(z5 ? 28.3f : 26.3f)) - j6c.z3.getIntrinsicWidth(), (M3 - j6c.z3.getIntrinsicHeight()) + f2);
                    } else {
                        ch0.s(j6c.z3, (this.l7 - cm.M(z5 ? 23.5f : 21.5f)) - j6c.z3.getIntrinsicWidth(), (M3 - j6c.z3.getIntrinsicHeight()) + f2);
                    }
                    j6c.z3.setAlpha((int) (this.q4 * 255.0f * f10));
                    drawable = j6c.z3;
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
                        canvas.translate((f5 - f4) * cm.M(f7), 0.0f);
                    }
                    c2 = c2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    ch0.s(c2, ((this.l7 - cm.M(22.5f)) - c2.getIntrinsicWidth()) + M4, ((f3 - cm.M((this.I || this.H) ? 9.0f : 8.0f)) - c2.getIntrinsicHeight()) + f2);
                } else {
                    c2 = c2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    ch0.s(c2, ((this.l7 - cm.M(f6)) - c2.getIntrinsicWidth()) + M4, ((f3 - cm.M((this.I || this.H) ? 9.0f : 8.0f)) - c2.getIntrinsicHeight()) + f2);
                }
                c2.setAlpha((int) (f10 * 255.0f));
                if (z8) {
                    canvas.save();
                    canvas.scale(f9, f9, c2.getBounds().centerX(), c2.getBounds().centerY());
                }
                c2.draw(canvas);
                if (z8) {
                    canvas.restore();
                }
                if (z6) {
                    canvas.restore();
                }
                c2.setAlpha(255);
            }
        }
        if (z) {
            if (P3()) {
                Drawable c22 = this.W5.W5() ? c2("drawableMsgStickerHalfCheck") : j6c.A3;
                ch0.s(c22, ((this.l7 - cm.M(z5 ? 23.5f : 21.5f)) - c22.getIntrinsicWidth()) + M4, (M3 - c22.getIntrinsicHeight()) + f2);
                c22.setAlpha((int) (this.q4 * 255.0f * f10));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, c22.getBounds().centerX(), c22.getBounds().centerY());
                }
                c22.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                c22.setAlpha(255);
            } else {
                Drawable c23 = c2(z7 ? "drawableMsgOutHalfCheckSelected" : "drawableMsgOutHalfCheck");
                ch0.s(c23, (this.l7 - cm.M(18.0f)) - c23.getIntrinsicWidth(), ((f3 - cm.M((this.I || this.H) ? 9.0f : 8.0f)) - c23.getIntrinsicHeight()) + f2);
                c23.setAlpha((int) (f10 * 255.0f));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, c23.getBounds().centerX(), c23.getBounds().centerY());
                }
                c23.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                c23.setAlpha(255);
            }
        }
        if (z4) {
            boolean P3 = P3();
            int i4 = this.l7;
            if (P3) {
                M = i4 - cm.M(34.5f);
                M2 = cm.M(26.5f);
            } else {
                M = i4 - cm.M(32.0f);
                if (!this.I && !this.H) {
                    f11 = 21.0f;
                }
                M2 = cm.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.i4;
            rectF.set((int) (M + M4), f12, cm.M(14.0f) + i, cm.M(14.0f) + f12);
            int alpha = j6c.Z1.getAlpha();
            j6c.Z1.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, cm.M(f5), cm.M(f5), j6c.Z1);
            j6c.Z1.setAlpha(alpha);
            ch0.s(j6c.d4, cm.M(6.0f) + i, f12 + cm.M(2.0f));
            j6c.d4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, j6c.d4.getBounds().centerX(), j6c.d4.getBounds().centerY());
            }
            j6c.d4.draw(canvas);
            j6c.d4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final boolean y2() {
        ug7 ug7Var;
        int i;
        if (w2() && !this.H && (i = (ug7Var = this.W5).D) != 16 && i != 27 && !ug7Var.l3() && !this.W5.v4()) {
            ug7 ug7Var2 = this.W5;
            if (ug7Var2.G != null || ug7Var2.a1() != 0 || this.W5.k.post) {
                mg7 mg7Var = this.O;
                if (mg7Var == null || (mg7Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void y3(int i) {
        ug7 ug7Var = this.X5;
        if (ug7Var == null) {
            ug7Var = this.W5;
        }
        if (ug7Var == null) {
            this.u3 = null;
            return;
        }
        mh9 mh9Var = this.u3;
        if (mh9Var == null || !mh9Var.e || mh9Var.c != (-i)) {
            this.u3 = new mh9(this, ug7Var.f1(), i);
        }
        this.E0 = true;
    }

    public final int z() {
        if (this.z1) {
            return 4;
        }
        return 8;
    }

    public void z1(float r18, android.graphics.Canvas r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.z1(float, android.graphics.Canvas, boolean):void");
    }

    public final boolean z2() {
        if (this.W5 != null && this.N == null && !this.H5 && y2() && J2()) {
            return true;
        }
        return false;
    }

    public final void z3(String str) {
        A3(false, -1, str, false);
    }

    @Override
    public final void E(int i, Drawable drawable) {
    }

    @Override
    public final void z0(float f, int i) {
    }

    @Override
    public void invalidate(int i, int i2, int i3, int i4) {
        if (this.W5 != null) {
            Runnable runnable = this.ed;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.fd;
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
        sf7 sf7Var = this.T6;
        int i4 = this.O0;
        int i5 = this.P0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = cm.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.Q0;
                sf7Var.q((int) (i + f), i3, i2, (int) f, this.Cb, this.Db, this.H, (this.I && this.Hb.A0 == 1.0f) ? false : true);
                sf7Var.u = l2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.Q0;
        sf7Var.q((int) (i + f2), i3, i2, (int) f2, this.Cb, this.Db, this.H, (this.I && this.Hb.A0 == 1.0f) ? false : true);
        sf7Var.u = l2();
    }

    public bf2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
