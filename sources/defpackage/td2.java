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
public class td2 extends rg0 implements h6a, at5, ss3, sub, nu7, za4, bq5, tz5 {
    public static final float[] Vd = new float[8];
    public static TextPaint Wd;
    public static TextPaint Xd;
    public boolean A0;
    public boolean A1;
    public int A2;
    public ho A3;
    public pg6 A4;
    public boolean A5;
    public boolean A6;
    public final Rect A7;
    public int A8;
    public float A9;
    public TLRPC.FileLocation Aa;
    public boolean Ab;
    public boolean Ac;
    public final RectF Ad;
    public boolean B0;
    public boolean B1;
    public int B2;
    public ho B3;
    public ArrayList B4;
    public String B5;
    public int B6;
    public boolean B7;
    public int B8;
    public float B9;
    public String Ba;
    public final fn Bb;
    public boolean Bc;
    public final RectF Bd;
    public final Rect C0;
    public byte C1;
    public int C2;
    public StaticLayout C3;
    public CharacterStyle C4;
    public TLRPC.Message C5;
    public float C6;
    public final ImageReceiver C7;
    public km8 C8;
    public StaticLayout C9;
    public Object Ca;
    public m54 Cb;
    public int Cc;
    public float Cd;
    public int D0;
    public float D1;
    public boolean D2;
    public long D3;
    private Path D4;
    public boolean D5;
    public long D6;
    public final zc0 D7;
    public boolean D8;
    public int D9;
    public long Da;
    public boolean Db;
    public od2 Dc;
    public Paint Dd;
    public boolean E;
    public int E0;
    public boolean E1;
    public boolean E2;
    public int E3;
    public boolean E4;
    public int E5;
    public boolean E6;
    public boolean E7;
    public boolean E8;
    private Path E9;
    public String Ea;
    public final hd2 Eb;
    public Drawable Ec;
    public Paint Ed;
    public boolean F;
    public int F0;
    public byte F1;
    public boolean F2;
    public ysb F3;
    public final id2 F4;
    public int F5;
    public boolean F6;
    public boolean F7;
    public boolean F8;
    public final StaticLayout[] F9;
    public nm Fa;
    public int Fb;
    public final AtomicReference Fc;
    public float Fd;
    public boolean G;
    public int G0;
    public float G1;
    public e61 G2;
    public ysb G3;
    public final o6a G4;
    public boolean G5;
    public boolean G6;
    public boolean G7;
    public boolean G8;
    public int G9;
    public nm Ga;
    public int Gb;
    public long Gc;
    public int Gd;
    public boolean H;
    public int H0;
    public int H1;
    public int H2;
    public ysb H3;
    public final w7 H4;
    public boolean H5;
    public boolean H6;
    public final ImageReceiver H7;
    public int H8;
    public boolean H9;
    public TLRPC.User Ha;
    public float Hb;
    public int Hc;
    public aa7 Hd;
    public boolean I;
    public boolean I0;
    public int I1;
    public final Drawable[] I2;
    public boolean I3;
    public int I4;
    public float I5;
    public boolean I6;
    public int I7;
    public int I8;
    public float I9;
    public TLRPC.User Ia;
    public boolean Ib;
    public int Ic;
    public float Id;
    public boolean J;
    public boolean J0;
    public long J1;
    public final rd2[] J2;
    public boolean J3;
    public int J4;
    public boolean J5;
    public boolean J6;
    public Drawable[] J7;
    public int J8;
    public int J9;
    public TLRPC.Chat Ja;
    public ValueAnimator Jb;
    public int Jc;
    public float Jd;
    public x97 K;
    public int K0;
    public long K1;
    public final int[] K2;
    public boolean K3;
    public boolean K4;
    public final ArrayList K5;
    public boolean K6;
    public int[] K7;
    public final Rect K8;
    public int K9;
    public String Ka;
    public byte Kb;
    public int Kc;
    public final xy1 Kd;
    public u97 L;
    public int L0;
    public byte L1;
    public final RectF L2;
    public boolean L3;
    public bd2 L4;
    public fd2 L5;
    public int L6;
    public Drawable L7;
    public final RectF L8;
    public final float[] L9;
    public String La;
    public final hd2 Lb;
    public float Lc;
    public RectF Ld;
    public boolean M;
    public float M0;
    public TLRPC.Document M1;
    public final int[] M2;
    public int M3;
    public cd2 M4;
    public int M5;
    public boolean M6;
    public Drawable M7;
    private final Path M8;
    public float M9;
    public boolean Ma;
    public final SparseArray Mb;
    public float Mc;
    private final Path Md;
    public final tc9 N;
    public boolean N0;
    public boolean N1;
    public float N2;
    public int N3;
    public StaticLayout N4;
    public boolean N5;
    public b97 N6;
    public int N7;
    public final float[] N8;
    public float N9;
    public boolean Na;
    public boolean Nb;
    public w50 Nc;
    public ColorFilter[] Nd;
    public final g35 O;
    public boolean O0;
    public wo3 O1;
    public SpannableStringBuilder O2;
    public int O3;
    public double O4;
    public boolean O5;
    public b97 O6;
    public boolean O7;
    public fn O8;
    public StaticLayout O9;
    public boolean Oa;
    public boolean Ob;
    public k7d Oc;
    public int[] Od;
    public final i35 P;
    public final RadialProgress2 P0;
    public int P1;
    public boolean P2;
    public int P3;
    public int P4;
    public int P5;
    public int P6;
    public boolean P7;
    public xb6 P8;
    public int P9;
    public wm Pa;
    public float Pb;
    public boolean Pc;
    public Paint Pd;
    public boolean Q;
    public final RadialProgress2 Q0;
    public boolean Q1;
    public boolean Q2;
    public int Q3;
    public int Q4;
    public qxa Q5;
    public int Q6;
    public boolean Q7;
    public pg6 Q8;
    public int Q9;
    public wm Qa;
    public float Qb;
    public boolean Qc;
    public float Qd;
    public long R;
    public boolean R0;
    public boolean R1;
    public long R2;
    public boolean R3;
    public final ArrayList R4;
    public boolean R5;
    public int R6;
    public CheckBoxBase R7;
    public ArrayList R8;
    public int R9;
    public wm Ra;
    public float Rb;
    public ho7 Rc;
    public float Rd;
    public ysb S;
    public final int[] S0;
    public boolean S1;
    public boolean S2;
    public boolean S3;
    public final ArrayList S4;
    public ca7 S5;
    public int S6;
    public StaticLayout S7;
    public boolean S8;
    public int S9;
    public wm Sa;
    public float Sb;
    public boolean Sc;
    public int Sd;
    public xb6 T;
    public final gm T0;
    public boolean T1;
    public boolean T2;
    public boolean T3;
    public float T4;
    public ca7 T5;
    public int T6;
    public StaticLayout T7;
    public byte T8;
    public CharSequence T9;
    public wm Ta;
    public long Tb;
    public final dd2 Tc;
    public int Td;
    public CornerPathEffect U;
    public final ImageReceiver U0;
    public boolean U1;
    public int U2;
    public int U3;
    public int U4;
    public x97 U5;
    public boolean U6;
    public final AtomicReference U7;
    public boolean U8;
    public boolean U9;
    public e61 Ua;
    public float Ub;
    public Runnable Uc;
    public TL_stars.StarGift Ud;
    public int V;
    public ColorMatrixColorFilter V0;
    public int V1;
    public jd2 V2;
    public int V3;
    public int V4;
    public boolean V5;
    public dgc V6;
    public final ImageReceiver V7;
    public byte V8;
    public boolean V9;
    public e61 Va;
    public float Vb;
    public Runnable Vc;
    public long W;
    public final zc0 W0;
    public int W1;
    public int W2;
    public int W3;
    public float W4;
    public boolean W5;
    public dgc W6;
    public int W7;
    public boolean W8;
    public Paint W9;
    public e61 Wa;
    public boolean Wb;
    public int Wc;
    public wd2 X0;
    public int X1;
    public pg0 X2;
    public int X3;
    public boolean X4;
    public boolean X5;
    public int X6;
    public int X7;
    public boolean X8;
    Path X9;
    public float Xa;
    public float Xb;
    public int Xc;
    public zc1 Y0;
    public int Y1;
    public boolean Y2;
    public byte Y3;
    public boolean Y4;
    public boolean Y5;
    public boolean Y6;
    public float Y7;
    public boolean Y8;
    private Path Y9;
    public float Ya;
    public float Yb;
    public boolean Yc;
    public Paint Z0;
    public int Z1;
    public boolean Z2;
    public int Z3;
    public boolean Z4;
    public si5 Z5;
    public boolean Z6;
    public int Z7;
    public byte Z8;
    public final float[] Z9;
    public pg0 Za;
    public float Zb;
    public float Zc;
    public ysb a0;
    public z99 a1;
    public int a2;
    public int a3;
    public boolean a4;
    public boolean a5;
    public AnimatorSet a6;
    public boolean a7;
    public int a8;
    public boolean a9;
    public qxa aa;
    private Path ab;
    public int ac;
    public Paint ad;
    public xb6 b0;
    public Paint b1;
    public int b2;
    public pg0 b3;
    public boolean b4;
    public boolean b5;
    public final int b6;
    public float b7;
    public int b8;
    private Path b9;
    public float ba;
    public final RectF bb;
    public boolean bc;
    public Drawable bd;
    public CornerPathEffect c0;
    public Paint c1;
    public float c2;
    public int c3;
    public boolean c4;
    public boolean c5;
    public final int c6;
    public int c7;
    public int c8;
    private Path c9;
    public float ca;
    public final RectF cb;
    public final a97 cc;
    public boolean cd;
    public int d0;
    public Paint d1;
    public float d2;
    public pg0 d3;
    public final RectF d4;
    public boolean d5;
    public boolean d6;
    public int d7;
    public int d8;
    public float[] d9;
    public float da;
    public int db;
    public zmc dc;
    public qnb dd;
    public boolean e;
    public k6c e0;
    public zbb e1;
    public int e2;
    public boolean e3;
    public final RectF e4;
    public boolean e5;
    public int e6;
    public boolean e7;
    public boolean e8;
    public float[] e9;
    public float ea;
    public float eb;
    public kd2 ec;
    public int ed;
    public boolean f;
    public int f0;
    public boolean f1;
    public StaticLayout f2;
    public final xv9 f3;
    public TLObject f4;
    public int f5;
    public byte[] f6;
    public int f7;
    public boolean f8;
    public float f9;
    public pxa fa;
    public float fb;
    public ewb fc;
    public od2 fd;
    public nnb g0;
    public float g1;
    public StaticLayout g2;
    public StaticLayout g3;
    public TLRPC.PhotoSize g4;
    public float g5;
    public byte[] g6;
    public int g7;
    public boolean g8;
    public float g9;
    public Integer ga;
    public int gb;
    public final boolean gc;
    public StaticLayout gd;
    public int h;
    public int h0;
    public float h1;
    public float h2;
    public int h3;
    public TLRPC.PhotoSize h4;
    public boolean h5;
    public boolean h6;
    public CheckBoxBase[] h7;
    public boolean h8;
    public float h9;
    private Path ha;
    public nd2 hb;
    public final x27 hc;
    public String hd;
    public long i0;
    public boolean i1;
    public float i2;
    public int i3;
    public BitmapDrawable i4;
    public boolean i5;
    public boolean i6;
    public av5 i7;
    public boolean i8;
    public float i9;
    public float[] ia;
    public final t87 ib;
    public final ArrayList ic;
    public xb6 id;
    public int j0;
    public boolean j1;
    public float j2;
    public boolean j3;
    public String j4;
    public float j5;
    public boolean j6;
    public pg6 j7;
    public fn j8;
    public StaticLayout j9;
    public final float ja;
    public int jb;
    public final Stack jc;
    private final Path jd;
    public e61 k0;
    public CheckBoxBase k1;
    public float k2;
    public yd2 k3;
    public String k4;
    public int k5;
    public boolean k6;
    public float k7;
    public float k8;
    public int k9;
    public float ka;
    public int kb;
    private final Path kc;
    public final RectF kd;
    public nm l0;
    public CheckBoxBase l1;
    public boolean l2;
    public int l3;
    public boolean l4;
    public TLRPC.Poll l5;
    public boolean l6;
    public long l7;
    public float l8;
    public boolean l9;
    public float la;
    public int lb;
    public jj2 lc;
    public Paint ld;
    public boolean m0;
    public boolean m1;
    public e61 m2;
    public int m3;
    public float m4;
    public ArrayList m5;
    public boolean m6;
    public ImageReceiver[] m7;
    public TLRPC.PhotoSize m8;
    public boolean m9;
    public StaticLayout ma;
    public int mb;
    public final dd2 mc;
    private final Path md;
    public p94 n;
    public int n0;
    public boolean n1;
    public StaticLayout n2;
    public int n3;
    public float n4;
    public int n5;
    public boolean n6;
    public zc0[] n7;
    public int n8;
    public boolean n9;
    public int na;
    public int nb;
    public final dd2 nc;
    public float nd;
    public int o0;
    public float o1;
    public StaticLayout o2;
    public aa7 o3;
    public long o4;
    public c1c o5;
    public boolean o6;
    public boolean[] o7;
    public Drawable o8;
    public StaticLayout o9;
    public String oa;
    public float ob;
    public long oc;
    public float od;
    public int p0;
    public long p1;
    public StaticLayout p2;
    public aa7 p3;
    public long p4;
    public fn p5;
    public boolean p6;
    public StaticLayout p7;
    public ui9 p8;
    public final RectF p9;
    public qxa pa;
    public boolean pb;
    public float pc;
    public float pd;
    public int q0;
    public int q1;
    public StaticLayout q2;
    public k99 q3;
    public boolean q4;
    public int q5;
    public boolean q6;
    public pn q7;
    public ui9 q8;
    public e61 q9;
    private Path qa;
    public float qb;
    public float qc;
    public float qd;
    public boolean r;
    public vd2 r0;
    public od0 r1;
    public float r2;
    public CharSequence r3;
    public boolean r4;
    public int r5;
    public boolean r6;
    public boolean r7;
    public ui9 r8;
    public RectF r9;
    public final float[] ra;
    public int rb;
    public b97[] rc;
    public int rd;
    public vk1 s;
    public xd2 s0;
    public wo2 s1;
    public float s2;
    public aa7 s3;
    public an s4;
    public boolean s5;
    public boolean s6;
    public int s7;
    public ui9 s8;
    public un0 s9;
    public StaticLayout sa;
    public int sb;
    public boolean sc;
    public int sd;
    public int t0;
    public as4 t1;
    public boolean t2;
    public int t3;
    public ic6 t4;
    public boolean t5;
    public boolean t6;
    public int t7;
    public ui9 t8;
    public int t9;
    public int ta;
    public int tb;
    public boolean tc;
    public int td;
    public int u0;
    public boolean u1;
    public RectF u2;
    public float u3;
    public z97 u4;
    public float u5;
    public boolean u6;
    public boolean u7;
    public boolean u8;
    public float u9;
    public String ua;
    public boolean ub;
    public int uc;
    public aa7 ud;
    public int v0;
    public boolean v1;
    public ud2 v2;
    public float v3;
    public int v4;
    public int v5;
    public long v6;
    public int v7;
    public e8b v8;
    public float v9;
    public StaticLayout va;
    public final boolean vb;
    public float vc;
    public boolean vd;
    public final om2 w;
    public int w0;
    public boolean w1;
    public zd2 w2;
    public int w3;
    public final ec6 w4;
    public float w5;
    public boolean w6;
    public int w7;
    public int w8;
    public float w9;
    public int wa;
    public float wb;
    public float wc;
    public boolean wd;
    public boolean x;
    public int x0;
    public boolean x1;
    public byte x2;
    public int x3;
    public int x4;
    public float x5;
    public boolean x6;
    public int x7;
    public pg0 x8;
    public boolean x9;
    public String xa;
    public final ae2 xb;
    public boolean xc;
    public long xd;
    public final on0 y;
    public int y0;
    public boolean y1;
    public CharSequence y2;
    public int y3;
    public final ArrayList y4;
    public int y5;
    public boolean y6;
    public int y7;
    public ysb y8;
    public boolean y9;
    public TLRPC.User ya;
    public boolean yb;
    public od2 yc;
    public long yd;
    public int z0;
    public long z1;
    public int z2;
    public StaticLayout z3;
    public final ArrayList z4;
    public int z5;
    public boolean z6;
    public boolean z7;
    public ysb z8;
    public boolean z9;
    public TLRPC.Chat za;
    public boolean zb;
    public od2 zc;
    public long zd;

    public td2(Context context, int i, boolean z, x27 x27Var, ewb ewbVar) {
        super(context);
        boolean z2;
        this.f = true;
        this.w = new om2((byte) 1);
        r63 r63Var = r63.h;
        this.y = new on0(0, this, r63Var, 380L, false);
        this.N = new tc9(this);
        this.O = new g35(this);
        this.P = new i35(this);
        this.C0 = new Rect();
        this.G0 = -1;
        this.H0 = -1;
        this.S0 = new int[4];
        this.I2 = new Drawable[2];
        this.J2 = new rd2[2];
        this.K2 = new int[2];
        this.L2 = new RectF();
        this.M2 = new int[]{16842910, 16842919};
        this.l3 = -1;
        this.m3 = -1;
        this.d4 = new RectF();
        this.e4 = new RectF();
        this.m4 = 1.0f;
        this.n4 = 1.0f;
        this.v4 = -1;
        this.w4 = new ec6(this);
        this.y4 = new ArrayList();
        this.z4 = new ArrayList();
        this.D4 = new Path();
        this.R4 = new ArrayList();
        this.S4 = new ArrayList();
        this.U4 = -1;
        this.V4 = -1;
        this.X4 = true;
        this.K5 = new ArrayList();
        this.e6 = -1;
        this.F6 = true;
        this.K6 = true;
        this.d7 = 100;
        this.A7 = new Rect();
        this.U7 = new AtomicReference();
        this.K8 = new Rect();
        this.L8 = new RectF();
        this.M8 = new Path();
        this.N8 = new float[8];
        this.p9 = new RectF();
        this.F9 = new StaticLayout[2];
        this.L9 = new float[2];
        this.U9 = true;
        this.Y9 = new Path();
        this.Z9 = new float[8];
        this.ja = 1.0f;
        this.qa = new Path();
        this.ra = new float[8];
        this.bb = new RectF();
        this.cb = new RectF();
        if (Build.VERSION.SDK_INT == 28) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.vb = z2;
        this.wb = 1.0f;
        this.xb = new ae2(this);
        this.Bb = new fn(200L, this, r63.g);
        this.Eb = new hd2(this, (byte) 0);
        this.Lb = new hd2(this, (byte) 1);
        this.Mb = new SparseArray();
        this.ac = -1;
        this.cc = new a97();
        this.ic = new ArrayList();
        this.jc = new Stack();
        this.kc = new Path();
        this.mc = new dd2(this, (byte) 11);
        this.nc = new dd2(this, (byte) 2);
        this.uc = -1;
        this.xc = false;
        this.Fc = new AtomicReference();
        this.Gc = -1L;
        this.Sc = false;
        this.Tc = new dd2(this, (byte) 0);
        this.cd = true;
        this.jd = new Path();
        this.kd = new RectF();
        this.md = new Path();
        this.td = -1;
        this.Ad = new RectF();
        this.Bd = new RectF();
        this.Fd = 1.0f;
        this.Kd = new xy1(Float.class, "animationOffsetX", (byte) 1);
        this.Md = new Path();
        this.c6 = i;
        this.fc = ewbVar;
        this.gc = z;
        this.hc = x27Var;
        if (x27Var == null) {
            this.hc = new x27(context, (byte) 20);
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
        this.ib = drawable;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.C7 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(am.M(21.0f));
        this.D7 = new zc0((ewb) null);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.V7 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.q0(am.M(4.0f));
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.H7 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.q0(am.M(26.1f));
        this.b6 = us3.q(i).k();
        this.W0 = new zc0((ewb) null);
        gm gmVar = new gm(this, this, (byte) 3);
        this.T0 = gmVar;
        gmVar.A1 = true;
        gmVar.m0 = true;
        gmVar.h1 = this;
        ImageReceiver imageReceiver4 = new ImageReceiver(this);
        this.U0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.m0 = true;
        this.P0 = new RadialProgress2(this, ewbVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, ewbVar);
        this.Q0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(am.M(15.0f));
        id2 id2Var = new id2(this, this);
        this.F4 = id2Var;
        id2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        fn fnVar = new fn(125L, 600L, r63Var);
        obj.v = fnVar;
        obj.w = 1.0f;
        fn fnVar2 = new fn(150L, r63.f);
        obj.B = fnVar2;
        obj.J = false;
        if (o6a.N == null) {
            o6a.N = new Paint(1);
            o6a.O = new Paint(1);
            Paint paint = o6a.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            o6a.O.setStyle(style);
        }
        this.G4 = obj;
        obj.k = this;
        obj.n = this;
        fnVar2.a = this;
        fnVar.a = this;
        this.H4 = new w7(this, (byte) 1);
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
        drawable2.n = ewbVar;
        drawable2.j = this;
        this.f3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static void D3(jd2 jd2Var, aa7 aa7Var, int i, boolean z) {
        StaticLayout staticLayout;
        if (aa7Var != null) {
            ArrayList arrayList = aa7Var.f;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    jd2Var.f(((z97) arrayList.get(0)).e, z);
                    return;
                }
                jd2Var.b = jwb.o2;
                CharSequence charSequence = aa7Var.a;
                if (charSequence == null) {
                    charSequence = "";
                }
                CharSequence charSequence2 = charSequence;
                if (i <= 0) {
                    Point point = am.q;
                    i = Math.min(point.x, point.y);
                }
                int i2 = i;
                TextPaint textPaint = jd2Var.b;
                if (textPaint == null) {
                    textPaint = jd2Var.a;
                }
                TextPaint textPaint2 = textPaint;
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint2, i2).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
                } else {
                    staticLayout = new StaticLayout(charSequence2, textPaint2, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                jd2Var.f(staticLayout, z);
                return;
            }
        }
        jd2Var.f(null, z);
    }

    public static boolean G2(od2 od2Var, float f, float f2) {
        RectF rectF = od2Var.d;
        if (f >= rectF.left - am.M(6.0f) && f <= rectF.right + am.M(6.0f) && f2 >= rectF.top - am.M(4.0f) && f2 <= rectF.bottom + am.M(4.0f)) {
            return true;
        }
        return false;
    }

    public static StaticLayout M1(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3, int i4) {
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
        return u8b.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, am.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static int O1(u97 u97Var) {
        int i = 0;
        if (u97Var != null) {
            if ((u97Var.l & 2) == 0) {
                i = am.M(4.0f);
            }
            if ((u97Var.l & 1) == 0) {
                return am.M(4.0f) + i;
            }
        }
        return i;
    }

    public static int P1(StaticLayout staticLayout) {
        if (staticLayout.getLineCount() <= 0) {
            return 0;
        }
        return (int) Math.ceil(staticLayout.getLineWidth(0));
    }

    public static String P3(ca7 ca7Var, ca7 ca7Var2, boolean z, int i) {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!ca7Var.w1 && !ca7Var.r4() && !ca7.b4(ca7Var.k) && !ca7.d5(ca7Var.k)) {
            if (!ca7Var.r1 || ca7Var.k.date != 2147483646) {
                if (ca7Var.V != 0) {
                    return jh6.T(ca7Var.V) + ", " + jh6.D0().o0().format(ca7Var.V * 1000);
                } else if (ca7Var.j2) {
                    return jh6.T(ca7Var2.k.date) + ", " + jh6.D0().o0().format(ca7Var2.k.date * 1000);
                } else if (z) {
                    if (li7.s1(ca7Var.K1).n4.h0.f) {
                        if (i == 0 && ca7Var.Z2()) {
                            i = ConnectionsManager.getInstance(ca7Var.K1).getCurrentTime();
                        }
                        return jh6.L(i);
                    }
                    return jh6.M0(2131751169, null) + " " + jh6.D0().o0().format(ca7Var2.k.date * 1000);
                } else if (ca7Var.n2 && (messageFwdHeader = (message = ca7Var.k).fwd_from) != null && ((messageFwdHeader.date != 0 || messageFwdHeader.saved_date != 0) && !(ca7.o1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = ca7Var.k.fwd_from;
                    int i2 = messageFwdHeader2.saved_date;
                    if (i2 == 0) {
                        i2 = messageFwdHeader2.date;
                    }
                    return jh6.O(i2);
                } else {
                    return jh6.D0().o0().format(ca7Var2.k.date * 1000);
                }
            }
            return "";
        }
        return "";
    }

    public static SpannableStringBuilder Q3(CharSequence charSequence) {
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

    public static boolean R2(String str) {
        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_channel_direct".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_aicomposetone".equals(str)) {
            return false;
        }
        return true;
    }

    public static android.graphics.PointF U1(int r3, int r4, int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.U1(int, int, int, int):android.graphics.PointF");
    }

    public static boolean Y2() {
        return ae6.e(2);
    }

    public static void Z0(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((am.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static StaticLayout Z2(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder Q3 = Q3(charSequence);
        if (Q3 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(Q3, textPaint, i, truncateAt);
            int M = am.M(2.0f) + Math.max(1, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())));
            return u8b.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    public static int[] b2(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        bvb bvbVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof igc) && (bvbVar = ((igc) characterStyle).a) != null && (messageEntity = bvbVar.d) != null) {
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
        ca7 ca7Var;
        TLRPC.User user = this.ya;
        if (user != null) {
            return fi3.c(user);
        }
        if (this.za != null && (ca7Var = this.S5) != null && ca7.B0(ca7Var.k) != 1271266957 && this.za.signature_profiles) {
            long n = fi3.n(this.S5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.c6;
            if (i >= 0) {
                TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(n));
                if (X1 != null) {
                    return fi3.c(X1);
                }
            } else {
                TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    return fi3.c(M0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        TLRPC.User user = this.ya;
        if (user != null) {
            return rjc.r(user);
        }
        TLRPC.Chat chat = this.za;
        ca7 ca7Var = this.S5;
        if (chat != null) {
            if (ca7Var != null && ca7.B0(ca7Var.k) != 1271266957 && this.za.signature_profiles) {
                long n = fi3.n(this.S5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.c6;
                if (i >= 0) {
                    TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(n));
                    if (X1 != null) {
                        return rjc.r(X1);
                    }
                } else {
                    TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-n));
                    if (M0 != null) {
                        return M0.title;
                    }
                }
            }
            return this.za.title;
        } else if (ca7Var != null && ca7Var.r4()) {
            return this.S5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        ca7 ca7Var;
        TLRPC.User user = this.ya;
        if (user != null) {
            Long i = rjc.i(user);
            TLRPC.User user2 = this.ya;
            if (i != null) {
                TLRPC.EmojiStatus emojiStatus = user2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ea = ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug;
                }
                return i;
            } else if (user2.premium) {
                return a.b.getDrawable(2131232317).mutate();
            } else {
                return null;
            }
        } else if (this.za != null && (ca7Var = this.S5) != null && ca7.B0(ca7Var.k) != 1271266957 && this.za.signature_profiles) {
            long n = fi3.n(this.S5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.c6;
            if (i2 >= 0) {
                TLRPC.User X1 = li7.s1(i3).X1(Long.valueOf(n));
                if (X1 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = X1.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Ea = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return rjc.i(X1);
            }
            TLRPC.Chat M0 = li7.s1(i3).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ea = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(fi3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (w2()) {
            return am.M(24.0f);
        }
        if (K3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return am.M(f);
    }

    private int getCompactHeaderColor() {
        return vo2.k(jwb.w0(jwb.Sa, this.fc), jwb.w0(jwb.ua, this.fc));
    }

    private int getCompactInShift() {
        if (w2()) {
            return (am.M(16.0f) - am.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (z2() && (i = this.P9) > 0) {
            return am.M(6.0f) + i;
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.z9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.Da != 0) {
            compactLeft += am.M(20.0f);
        }
        if (this.j9 != null) {
            compactLeft += this.k9;
        }
        if (this.Ca != null && this.T6 <= 0) {
            compactLeft += am.M(20.0f);
        }
        if (this.o9 != null) {
            int i = 0;
            float lineWidth = this.o9.getLineWidth(0) + am.M(8.0f);
            if (this.l9) {
                i = am.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + am.M(6.0f);
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.I) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = am.M(f) + this.Cc + this.xb.k0;
        StaticLayout staticLayout = this.j9;
        if (staticLayout != null && this.O9 != null && staticLayout.getLineCount() > 0 && this.O9.getLineCount() > 0) {
            M += this.j9.getLineBaseline(0) - this.O9.getLineBaseline(0);
        }
        x97 x97Var = this.K;
        if (x97Var != null) {
            w97 w97Var = x97Var.m;
            if (w97Var.j) {
                return (w97Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactSideButtonColumn() {
        ca7 ca7Var;
        if (this.Nb && this.T8 != 0 && (ca7Var = this.S5) != null && ca7Var.T4()) {
            return am.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (w2()) {
            return am.M(71.0f) * this.b7;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.a7) {
            return am.M(71.0f);
        }
        return 0;
    }

    private qw1 getDraftMessageMeasureController() {
        nd2 nd2Var = this.hb;
        if (nd2Var != null) {
            return nd2Var.R();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.V0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            am.o2(colorMatrix, 0.9f);
            am.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.V0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private wo2 getForwardVerifiedSpan() {
        wo2 wo2Var = this.s1;
        if (wo2Var == null) {
            zo2 zo2Var = new zo2(getContext().getResources().getDrawable(2131232826).mutate(), getContext().getResources().getDrawable(2131232827).mutate());
            zo2Var.x = true;
            wo2Var = new wo2(0, zo2Var);
            this.s1 = wo2Var;
            wo2Var.d = false;
        }
        zo2 zo2Var2 = (zo2) wo2Var.c;
        Drawable drawable = zo2Var2.a;
        int w0 = jwb.w0(jwb.z9, this.fc);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
        zo2Var2.b.setColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.A9, this.fc), mode));
        this.s1.c((int) (jwb.X2.getTextSize() * 0.95f));
        return this.s1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        ca7 ca7Var = this.S5;
        if (ca7Var != null && ca7Var.t1) {
            parentWidth = this.K0;
        }
        if (!am.E && am.R1()) {
            if (!am.Q1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - am.n1(parentWidth, 0, 0);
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
        return am.M(f);
    }

    private int getNameHeight() {
        if (this.z9 && !x2()) {
            if (this.o9 == null) {
                return am.M(31.0f);
            }
            return am.M(37.66f);
        }
        return (int) (jwb.W2.getTextSize() + am.M(5.0f));
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        ae2 ae2Var = this.xb;
        boolean z = ae2Var.Q2;
        boolean z2 = this.z9;
        float f3 = 0.0f;
        if (z) {
            f = am.W1(!z2, z2, ae2Var.L1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = jwb.W2.getTextSize() + am.M(5.0f);
        if (this.o9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = am.M(f2);
        if (!x2()) {
            f3 = f;
        }
        return am.U1(textSize, M, f3);
    }

    private ArrayList<TLRPC.Peer> getRecentRepliers() {
        TLRPC.MessageReplies messageReplies;
        x97 x97Var = this.K;
        if (x97Var != null && !x97Var.d.isEmpty() && (messageReplies = ((ca7) this.K.d.get(0)).k.replies) != null) {
            return messageReplies.recent_repliers;
        }
        TLRPC.MessageReplies messageReplies2 = this.S5.k.replies;
        if (messageReplies2 != null) {
            return messageReplies2.recent_repliers;
        }
        return null;
    }

    private int getSelectionOverlayColor() {
        int i;
        ewb ewbVar = this.fc;
        if (ewbVar == null) {
            return 0;
        }
        ca7 ca7Var = this.S5;
        if (ca7Var != null && ca7Var.O3()) {
            i = jwb.Pc;
        } else {
            i = jwb.sa;
        }
        return ewbVar.j(i);
    }

    private int[] getSpokenWords() {
        ca7 ca7Var = this.S5;
        if (ca7Var != null && ca7Var.k != null && ca7Var.T4() && !ca7Var.L2) {
            return ca7Var.k.voiceTranscriptionWords;
        }
        return null;
    }

    private float getUseTranscribeButtonProgress() {
        ae2 ae2Var = this.xb;
        boolean z = ae2Var.o1;
        boolean z2 = this.K4;
        if (z) {
            float f = ae2Var.L1;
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
        ca7 ca7Var = this.S5;
        if (ca7Var != null && this.L1 == 3 && this.o3 != null && !this.v1 && this.K == null && ca7Var.T4()) {
            float c = this.o3.c(this.xb) - am.M(48.0f);
            if (c > 0.0f && I2()) {
                return Math.max(0.0f, Math.min(c, (-this.Ic) - getVoiceHeaderTop()));
            }
        }
        return 0.0f;
    }

    public static void q0(ImageReceiver imageReceiver) {
        Bitmap n;
        if (imageReceiver != null && (n = imageReceiver.n()) != null) {
            n.recycle();
            imageReceiver.g0(null);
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

    public static pd2 x0(int i, String str, int i2, float f) {
        pd2 pd2Var = new pd2();
        pd2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, jwb.M2, i2, TextUtils.TruncateAt.END), jwb.M2, am.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        pd2Var.d = staticLayout;
        pd2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            pd2Var.c = ((float) (pd2Var.b - Math.ceil(pd2Var.d.getLineWidth(0)))) / 2.0f;
            pd2Var.c -= (int) pd2Var.d.getLineLeft(0);
        }
        return pd2Var;
    }

    public final void A() {
        StaticLayout staticLayout;
        if (this.S5.D == 20 && (staticLayout = this.ma) != null) {
            gm gmVar = this.T0;
            this.ka = kq1.y(gmVar.N0, staticLayout.getWidth(), 2.0f, this.P6);
            this.la = kq1.y(gmVar.O0, this.ma.getHeight(), 2.0f, this.R6 + gmVar.M0);
        }
    }

    public final void A0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.A0(long, long):void");
    }

    public final void A1(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, float f2, float f3, float f4, boolean z6, boolean z7) {
        float photoBottom;
        float f5;
        float f6;
        float f7;
        int M;
        int M2;
        int i;
        Drawable d2;
        Drawable drawable;
        int w0;
        float f8;
        ca7 ca7Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.L1 != 7 || ((ca7Var = this.S5) != null && ca7Var.g4())) {
            photoBottom = getPhotoBottom() + this.v0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.N.i(this.xb.L1) + am.M(this.J ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - am.M(8.5f);
        ca7 ca7Var2 = this.S5;
        float M4 = (ca7Var2 == null || !ca7Var2.N2()) ? 0.0f : am.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            tn7 tn7Var = jwb.E3;
            if (K3()) {
                if (this.S5.R5()) {
                    f5 = 1.0f;
                    w0 = jwb.w0(jwb.Zc, this.fc);
                    int i2 = this.f7;
                    f8 = z5 ? 24.0f : 22.0f;
                    tn7Var.getClass();
                    f7 = 4.0f;
                    rg0.t(tn7Var, ((i2 - am.M(f8)) - am.M(12.0f)) + M4, (M3 - am.M(12.0f)) + f2);
                    tn7Var.setAlpha((int) (this.m4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    w0 = jwb.w0(jwb.kd, this.fc);
                    int i3 = this.f7;
                    f8 = z5 ? 24.0f : 22.0f;
                    tn7Var.getClass();
                    rg0.t(tn7Var, ((i3 - am.M(f8)) - am.M(12.0f)) + M4, (M3 - am.M(12.0f)) + f2);
                    tn7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                w0 = jwb.w0(jwb.Eb, this.fc);
                tn7Var.getClass();
                f6 = 18.5f;
                rg0.t(tn7Var, (this.f7 - am.M(18.5f)) - am.M(12.0f), ((f3 - am.M(8.5f)) - am.M(12.0f)) + f2);
                tn7Var.setAlpha((int) (f10 * 255.0f));
            }
            tn7Var.a(w0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, tn7Var.getBounds().centerX(), tn7Var.getBounds().centerY());
            }
            tn7Var.draw(canvas);
            tn7Var.setAlpha(255);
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
            if (K3()) {
                if (z6) {
                    canvas.save();
                }
                if (this.S5.R5()) {
                    drawable = d2("drawableMsgStickerCheck");
                    if (z) {
                        if (z6) {
                            canvas.translate(am.M(4.8f) * (f5 - f4), 0.0f);
                        }
                        rg0.t(drawable, ((this.f7 - am.M(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        rg0.t(drawable, ((this.f7 - am.M(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.m4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * am.M(4.8f), 0.0f);
                        }
                        rg0.t(jwb.F3, (this.f7 - am.M(z5 ? 28.3f : 26.3f)) - jwb.F3.getIntrinsicWidth(), (M3 - jwb.F3.getIntrinsicHeight()) + f2);
                    } else {
                        rg0.t(jwb.F3, (this.f7 - am.M(z5 ? 23.5f : 21.5f)) - jwb.F3.getIntrinsicWidth(), (M3 - jwb.F3.getIntrinsicHeight()) + f2);
                    }
                    jwb.F3.setAlpha((int) (this.m4 * 255.0f * f10));
                    drawable = jwb.F3;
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
                        canvas.translate((f5 - f4) * am.M(f7), 0.0f);
                    }
                    d2 = d2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    rg0.t(d2, ((this.f7 - am.M(22.5f)) - d2.getIntrinsicWidth()) + M4, ((f3 - am.M((this.F || this.E) ? 9.0f : 8.0f)) - d2.getIntrinsicHeight()) + f2);
                } else {
                    d2 = d2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    rg0.t(d2, ((this.f7 - am.M(f6)) - d2.getIntrinsicWidth()) + M4, ((f3 - am.M((this.F || this.E) ? 9.0f : 8.0f)) - d2.getIntrinsicHeight()) + f2);
                }
                d2.setAlpha((int) (f10 * 255.0f));
                if (z8) {
                    canvas.save();
                    canvas.scale(f9, f9, d2.getBounds().centerX(), d2.getBounds().centerY());
                }
                d2.draw(canvas);
                if (z8) {
                    canvas.restore();
                }
                if (z6) {
                    canvas.restore();
                }
                d2.setAlpha(255);
            }
        }
        if (z) {
            if (K3()) {
                Drawable d22 = this.S5.R5() ? d2("drawableMsgStickerHalfCheck") : jwb.G3;
                rg0.t(d22, ((this.f7 - am.M(z5 ? 23.5f : 21.5f)) - d22.getIntrinsicWidth()) + M4, (M3 - d22.getIntrinsicHeight()) + f2);
                d22.setAlpha((int) (this.m4 * 255.0f * f10));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, d22.getBounds().centerX(), d22.getBounds().centerY());
                }
                d22.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                d22.setAlpha(255);
            } else {
                Drawable d23 = d2(z7 ? "drawableMsgOutHalfCheckSelected" : "drawableMsgOutHalfCheck");
                rg0.t(d23, (this.f7 - am.M(18.0f)) - d23.getIntrinsicWidth(), ((f3 - am.M((this.F || this.E) ? 9.0f : 8.0f)) - d23.getIntrinsicHeight()) + f2);
                d23.setAlpha((int) (f10 * 255.0f));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, d23.getBounds().centerX(), d23.getBounds().centerY());
                }
                d23.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                d23.setAlpha(255);
            }
        }
        if (z4) {
            boolean K3 = K3();
            int i4 = this.f7;
            if (K3) {
                M = i4 - am.M(34.5f);
                M2 = am.M(26.5f);
            } else {
                M = i4 - am.M(32.0f);
                if (!this.F && !this.E) {
                    f11 = 21.0f;
                }
                M2 = am.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.e4;
            rectF.set((int) (M + M4), f12, am.M(14.0f) + i, am.M(14.0f) + f12);
            int alpha = jwb.b2.getAlpha();
            jwb.b2.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, am.M(f5), am.M(f5), jwb.b2);
            jwb.b2.setAlpha(alpha);
            rg0.t(jwb.j4, am.M(6.0f) + i, f12 + am.M(2.0f));
            jwb.j4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, jwb.j4.getBounds().centerX(), jwb.j4.getBounds().centerY());
            }
            jwb.j4.draw(canvas);
            jwb.j4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final boolean A2(ca7 ca7Var) {
        int i = ca7.o1(this.S5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.c6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - ca7Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - ca7Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public void A3(ca7 ca7Var, x97 x97Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.N0) {
            z3(ca7Var, x97Var, z, z2, z3, z4);
            return;
        }
        this.T5 = ca7Var;
        this.U5 = x97Var;
        this.W5 = z;
        this.V5 = z2;
        this.X5 = z3;
        this.Y5 = z4;
    }

    public final int B() {
        if (this.v1) {
            return 4;
        }
        return 8;
    }

    public final void B0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = us5.z().t(gf4.C(document));
        if (t != null) {
            A0(t[0], t[1]);
        } else {
            A0(this.S5.H0, document.size);
        }
    }

    public void B1(float r16, android.graphics.Canvas r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.B1(float, android.graphics.Canvas, boolean):void");
    }

    public boolean B2() {
        if (((isPressed() && this.F6) || ((!this.F6 && this.y6) || this.z6)) && !O3() && !p2()) {
            ca7 ca7Var = this.S5;
            if (ca7Var == null || !ca7Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B3(int i) {
        this.h = i;
    }

    @Override
    public final void C(boolean z) {
        boolean z2;
        byte b = this.L1;
        if (b != 3 && b != 5) {
            z2 = false;
        } else {
            z2 = true;
        }
        T3(true, z2, false);
    }

    public final void C0(int i) {
        int i2;
        int w0;
        int i3;
        int i4;
        int i5;
        if (this.S5.G4()) {
            if (this.S5.P3()) {
                i5 = jwb.Ob;
            } else {
                i5 = jwb.Bd;
            }
            w0 = jwb.w0(i5, this.fc);
        } else {
            if (i == 0) {
                if (this.G5) {
                    if (this.S5.P3()) {
                        i3 = jwb.Ib;
                    } else {
                        i3 = jwb.od;
                    }
                    w0 = jwb.w0(i3, this.fc);
                } else {
                    ui9 ui9Var = this.q8;
                    if (ui9Var != null) {
                        w0 = ui9Var.h();
                    } else {
                        ui9 ui9Var2 = this.s8;
                        if (ui9Var2 != null) {
                            w0 = ui9Var2.h();
                        }
                    }
                }
            }
            if (this.S5.P3()) {
                i2 = jwb.Ob;
            } else {
                i2 = jwb.Bd;
            }
            w0 = jwb.w0(i2, this.fc);
        }
        Drawable[] drawableArr = this.I2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            ld2 ld2Var = new ld2(this, i);
            rd2[] rd2VarArr = this.J2;
            rd2VarArr[i] = ld2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.S5.P3()) {
                i4 = jwb.Ob;
            } else {
                i4 = jwb.Bd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{jwb.w0(i4, this.fc) & 436207615}), null, rd2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            jwb.H1(drawable, w0 & 436207615, true);
        }
        drawableArr[i].setVisible(true, false);
    }

    public final void C1(Canvas canvas, float f, boolean z, float f2, StaticLayout staticLayout, float f3, boolean z2) {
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
        ae2 ae2Var;
        int i7;
        float f6;
        boolean z4;
        float f7;
        boolean z5;
        int i8;
        td2 td2Var;
        String str;
        float f8;
        float M2;
        ae2 ae2Var2;
        boolean z6;
        float f9;
        int i9;
        ae2 ae2Var3;
        boolean z7;
        float f10;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        Paint e2;
        float f11;
        float f12;
        int M3;
        boolean z13;
        float photoBottom;
        int i11;
        int i12;
        float f13;
        boolean z14;
        ae2 ae2Var4;
        float f14;
        float f15;
        boolean z15;
        int i13;
        boolean z16;
        ca7 ca7Var;
        TextPaint textPaint;
        int i14;
        int i15;
        td2 td2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!td2Var2.U9 || td2Var2.M) && td2Var2.K3()) || staticLayout == null) {
            return;
        }
        ca7 ca7Var2 = td2Var2.S5;
        if ((!ca7Var2.Z || td2Var2.L == null) && (i = ca7Var2.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = jwb.T2;
                if (td2Var2.w2()) {
                    i14 = td2Var2.S5.P3() ? jwb.jc : jwb.ee;
                } else {
                    i14 = jwb.Zc;
                }
                int w0 = jwb.w0(i14, td2Var2.fc);
                boolean B2 = td2Var2.B2();
                ca7 ca7Var3 = td2Var2.S5;
                if (B2) {
                    i15 = ca7Var3.P3() ? jwb.ec : jwb.fe;
                } else {
                    i15 = ca7Var3.P3() ? jwb.jc : jwb.ee;
                }
                textPaint2.setColor(vo2.f(td2Var2.getVideoTranscriptionProgress(), w0, jwb.w0(i15, td2Var2.fc)));
            } else {
                boolean K3 = td2Var2.K3();
                ca7 ca7Var4 = td2Var2.S5;
                if (K3) {
                    if (ca7Var4.R5()) {
                        jwb.T2.setColor(jwb.w0(jwb.Zc, td2Var2.fc));
                    } else {
                        jwb.T2.setColor(jwb.w0(jwb.be, td2Var2.fc));
                    }
                } else if (ca7Var4.P3()) {
                    jwb.T2.setColor(jwb.w0(z2 ? jwb.ec : jwb.jc, td2Var2.fc));
                } else {
                    jwb.T2.setColor(jwb.w0(z2 ? jwb.fe : jwb.ee, td2Var2.fc));
                }
            }
            if (td2Var2.z2()) {
                jwb.T2.setColor(jwb.w0(z2 ? jwb.de : jwb.ce, td2Var2.fc));
            }
            float f16 = td2Var2.getTransitionParams().K1 ? td2Var2.getTransitionParams().L1 * f : f;
            if (f16 != 1.0f) {
                jwb.T2.setAlpha((int) (textPaint.getAlpha() * f16));
            }
            canvas2.save();
            if (td2Var2.J && !td2Var2.K3() && !td2Var2.z2()) {
                canvas2.translate(0.0f, am.M(2.0f));
            }
            float f17 = td2Var2.g7;
            ae2 ae2Var5 = td2Var2.xb;
            if (ae2Var5.x0) {
                f17 += ae2Var5.j0;
            }
            x97 x97Var = td2Var2.K;
            if (x97Var == null || !x97Var.m.j) {
                f4 = f2;
            } else {
                f17 -= td2Var2.getTranslationY();
                f4 = f2 + td2Var2.K.m.g;
            }
            float f18 = f17;
            float f19 = f4;
            if (td2Var2.J && td2Var2.K3()) {
                f18 += am.M(1.0f);
            }
            float f20 = f18;
            if (ae2Var5.x0) {
                float f21 = td2Var2.Jd;
                f4 += f21;
                f19 += f21;
            }
            float f22 = f4;
            boolean Q5 = td2Var2.S5.Q5();
            tc9 tc9Var = td2Var2.N;
            if (Q5) {
                tc9Var.getClass();
            }
            if (ae2Var5.U0) {
                f19 = xz6.B(1.0f, ae2Var5.L1, ae2Var5.Z0, f19);
            }
            float f23 = f19;
            boolean K32 = td2Var2.K3();
            RectF rectF2 = td2Var2.e4;
            gm gmVar = td2Var2.T0;
            if (K32) {
                if (td2Var2.z7) {
                    i10 = td2Var2.w2() ? td2Var2.getCommentButtonHeight() : am.M(41.3f);
                } else {
                    i10 = 0;
                }
                int i16 = -i10;
                if (td2Var2.S5.R5()) {
                    e2 = td2Var2.e2("paintChatActionBackground");
                } else {
                    e2 = td2Var2.e2("paintChatTimeBackground");
                }
                int alpha = e2.getAlpha();
                float f24 = f16;
                jwb.T2.setAlpha((int) (td2Var2.m4 * 255.0f * f24));
                ca7 ca7Var5 = td2Var2.S5;
                if (ca7Var5 == null || ca7Var5.D != 4) {
                    f11 = f20;
                    f12 = f24;
                } else {
                    float f25 = gmVar.G() ? 1.0f : gmVar.i1;
                    if (!gmVar.E()) {
                        f25 = 0.0f;
                    }
                    f11 = f20;
                    f12 = am.U1(0.35f, 1.0f, f25);
                }
                ca7 ca7Var6 = td2Var2.S5;
                if (ca7Var6 != null && ca7Var6.B0) {
                    nm nmVar = td2Var2.l0;
                    f12 *= nmVar == null ? 0.0f : nmVar.e();
                }
                e2.setAlpha((int) gwb.C(alpha, td2Var2.m4, f12, 0.6f));
                if (td2Var2.i4()) {
                    int M4 = am.M(8.0f);
                    int i17 = uma.T0;
                    if (i17 > 2) {
                        i17 -= 2;
                    }
                    M3 = Math.min(M4, am.M(i17));
                    z13 = uma.T0 >= 10;
                    i2 = 2;
                } else {
                    byte b = td2Var2.L1;
                    if (b != 7 && b != 6 && td2Var2.S5.D != 19) {
                        int[] iArr = gmVar.X0;
                        i2 = 2;
                        M3 = Math.min(am.M(8.0f), Math.max(iArr[2], iArr[3]));
                        z13 = uma.T0 >= 10;
                    } else {
                        i2 = 2;
                        int M5 = am.M(4.0f);
                        ca7 ca7Var7 = td2Var2.S5;
                        M3 = M5 + ((ca7Var7 == null || !ca7Var7.N2()) ? 0 : am.M(8.0f));
                        z13 = false;
                    }
                }
                ca7 ca7Var8 = td2Var2.S5;
                float M6 = f22 + ((ca7Var8 == null || !ca7Var8.N2()) ? 0 : am.M(-6.0f));
                if (td2Var2.i0 != 0) {
                    M6 -= am.M(18.0f);
                }
                float M7 = M6 - am.M(z13 ? 6.0f : 4.0f);
                ca7 ca7Var9 = td2Var2.S5;
                float M8 = (ca7Var9 == null || !ca7Var9.N2()) ? 0.0f : am.M(2.0f);
                float f26 = f12;
                float f27 = M6;
                if (td2Var2.L1 != 7 || ((ca7Var = td2Var2.S5) != null && ca7Var.g4())) {
                    photoBottom = td2Var2.getPhotoBottom() + td2Var2.v0;
                } else {
                    photoBottom = f11 - ((1.0f - td2Var2.getVideoTranscriptionProgress()) * (tc9Var.i(ae2Var5.L1) + am.M(td2Var2.J ? 4.0f : 5.0f)));
                }
                float f28 = photoBottom;
                float M9 = f28 - am.M(23.0f);
                float max = Math.max(am.M(17.0f), jwb.T2.getTextSize() + am.M(5.0f));
                float f29 = M7 - M8;
                float f30 = M8 + M7 + f3;
                int i18 = z13 ? 12 : 8;
                if (td2Var2.S5.P3()) {
                    i11 = i18;
                    i12 = (td2Var2.S5.D == 19 ? 4 : 0) + 20;
                } else {
                    i11 = i18;
                    i12 = 0;
                }
                rectF2.set(f29, M9, f30 + am.M(i11 + i12), M9 + max);
                si5 si5Var = td2Var2.Z5;
                if (si5Var != null) {
                    si5Var.c(canvas2, rectF2, M3);
                } else if (!ca7.b4(td2Var2.S5.k)) {
                    if (td2Var2.S5.u2() && td2Var2.S5.D != 5) {
                        td2Var2.D4.rewind();
                        float f31 = M3;
                        td2Var2.D4.addRoundRect(rectF2, f31, f31, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(td2Var2.D4);
                        ImageReceiver imageReceiver = td2Var2.S5.o5() ? gmVar : td2Var2.U0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.h(canvas2, null);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint e22 = td2Var2.e2("paintChatTimeBackground");
                        int alpha3 = e22.getAlpha();
                        e22.setAlpha((int) (alpha3 * td2Var2.n4 * 0.4f));
                        canvas2.drawRoundRect(rectF2, f31, f31, e22);
                        e22.setAlpha(alpha3);
                    } else {
                        td2Var2.x();
                        float f32 = M3;
                        canvas2.drawRoundRect(rectF2, f32, f32, e2);
                        if (e2 == td2Var2.e2("paintChatActionBackground") && td2Var2.k2()) {
                            int alpha4 = jwb.h2.getAlpha();
                            jwb.h2.setAlpha((int) (alpha4 * td2Var2.m4 * f26));
                            canvas2.drawRoundRect(rectF2, f32, f32, jwb.h2);
                            jwb.h2.setAlpha(alpha4);
                        }
                    }
                }
                e2.setAlpha(alpha);
                float f33 = -staticLayout.getLineLeft(0);
                ca7 ca7Var10 = td2Var2.S5;
                float M10 = f33 + ((ca7Var10 == null || !ca7Var10.N2()) ? 0 : am.M(-6.0f));
                if (td2Var2.S5.Q5()) {
                    tc9Var.getClass();
                }
                if ((!ve2.T(td2Var2.za) || td2Var2.za.megagroup) && (td2Var2.S5.k.flags & 1024) == 0 && td2Var2.va == null && !td2Var2.s6) {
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
                    float lineWidth = (td2Var2.P9 - staticLayout.getLineWidth(0)) + M10;
                    tc9Var.getClass();
                    int b2 = ae2Var5.b();
                    int i19 = ae2Var5.b2;
                    if (i19 >= 0 && i19 != b2 && !td2Var2.Ib) {
                        td2Var2.D0(i19, b2, z);
                    }
                    boolean z17 = td2Var2.Ib;
                    if (z17) {
                        b2 = td2Var2.Fb;
                    }
                    boolean z18 = (b2 & 4) != 0;
                    boolean z19 = (b2 & 8) != 0;
                    if (z17) {
                        int i20 = td2Var2.Gb;
                        if ((i20 & 4) != 0) {
                            i13 = i20;
                            z16 = true;
                        } else {
                            i13 = i20;
                            z16 = false;
                        }
                        boolean z20 = (i13 & 8) != 0;
                        float f34 = i16;
                        ae2Var4 = ae2Var5;
                        f14 = lineWidth;
                        rectF = rectF2;
                        float f35 = f11;
                        c = 6;
                        c3 = 4;
                        z14 = false;
                        i5 = i16;
                        c2 = 7;
                        td2Var2.U0(canvas2, z16, z20, f35, f24, f34, f27, 1.0f - td2Var2.Hb, z2);
                        boolean z21 = z16;
                        boolean z22 = z20;
                        boolean z23 = z18;
                        boolean z24 = z19;
                        td2Var2.U0(canvas, z23, z24, f35, f24, f34, f27, td2Var2.Hb, z2);
                        f20 = f35;
                        f15 = f27;
                        z15 = z23;
                        f16 = f24;
                        if (!td2Var2.S5.P3()) {
                            if (!z21 && !z22) {
                                td2Var2.E1(canvas, f16, f34, f15, 1.0f - td2Var2.Hb, z2);
                            }
                            if (!z15 && !z24) {
                                td2Var2.E1(canvas, f16, f34, f15, td2Var2.Hb, z2);
                            }
                        }
                    } else {
                        ae2Var4 = ae2Var5;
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
                        if (!td2Var2.S5.P3() && !z25 && !z26) {
                            td2Var2.E1(canvas, f24, i5, f27, 1.0f, z2);
                        }
                        td2Var2 = this;
                        td2Var2.U0(canvas, z25, z26, f36, f24, i5, f27, 1.0f, z2);
                        f20 = f36;
                        f15 = f27;
                        z15 = z25;
                        f16 = f24;
                    }
                    if (td2Var2.S5.P3()) {
                        canvas2 = canvas;
                        td2Var2.E1(canvas2, f16, i5, f15, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    ae2Var5 = ae2Var4;
                    ae2Var5.b2 = ae2Var4.b();
                    if (z15 && z && td2Var2.getParent() != null) {
                        ((View) td2Var2.getParent()).invalidate();
                    }
                    f13 = f14;
                }
                canvas2.save();
                float f37 = f23 + f13;
                td2Var2.M9 = f37;
                float M11 = (f28 - am.M(7.3f)) - staticLayout.getHeight();
                td2Var2.N9 = M11;
                canvas2.translate(f37, M11);
                staticLayout.draw(canvas2);
                canvas2.restore();
                jwb.T2.setAlpha(255);
                z3 = z13;
                i8 = z14;
            } else {
                rectF = rectF2;
                i2 = 2;
                c = 6;
                c2 = 7;
                c3 = 4;
                if (td2Var2.S5.r4()) {
                    i4 = -am.M(48.0f);
                    if (td2Var2.e7) {
                        i4 -= am.M(4.0f);
                    }
                } else {
                    if (td2Var2.z7) {
                        i3 = td2Var2.w2() ? td2Var2.getCommentButtonHeight() : am.M(43.0f);
                    } else {
                        i3 = 0;
                    }
                    i4 = -i3;
                }
                i5 = i4;
                if (td2Var2.z2()) {
                    M = td2Var2.getCompactNameTimeY();
                } else {
                    M = ((f20 - am.M((td2Var2.F || td2Var2.E) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i5;
                }
                float f38 = -staticLayout.getLineLeft(0);
                if (td2Var2.S5.Q5()) {
                    tc9Var.getClass();
                }
                if ((!ve2.T(td2Var2.za) || td2Var2.za.megagroup) && (td2Var2.S5.k.flags & 1024) == 0 && td2Var2.va == null && !ae2Var5.G && !td2Var2.s6 && !ae2Var5.C) {
                    i6 = 0;
                    f5 = M;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f38;
                    tc9Var.getClass();
                    int b3 = ae2Var5.b();
                    int i21 = ae2Var5.b2;
                    if (i21 >= 0 && i21 != b3 && !td2Var2.Ib) {
                        td2Var2.D0(i21, b3, z);
                    }
                    boolean z27 = td2Var2.Ib;
                    if (z27) {
                        b3 = td2Var2.Fb;
                    }
                    boolean z28 = (b3 & 4) != 0;
                    boolean z29 = (b3 & 8) != 0;
                    if (z27) {
                        int i22 = td2Var2.Gb;
                        boolean z30 = (i22 & 4) != 0;
                        if ((i22 & 8) != 0) {
                            f7 = M;
                            z5 = true;
                        } else {
                            f7 = M;
                            z5 = false;
                        }
                        float f39 = i5;
                        ae2Var = ae2Var5;
                        i7 = 0;
                        f5 = f7;
                        float f40 = f16;
                        boolean z31 = z30;
                        td2Var2.U0(canvas2, z31, z5, f20, f40, f39, f22, 1.0f - td2Var2.Hb, z2);
                        boolean z32 = z5;
                        boolean z33 = z28;
                        boolean z34 = z29;
                        td2Var2.U0(canvas, z33, z34, f20, f40, f39, f22, td2Var2.Hb, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z33;
                        f16 = f40;
                        if (!td2Var2.S5.P3()) {
                            if (!z31 && !z32) {
                                td2Var2.E1(canvas, f16, f39, f6, 1.0f - td2Var2.Hb, z2);
                            }
                            if (!z4 && !z34) {
                                td2Var2.E1(canvas, f16, f39, f6, td2Var2.Hb, z2);
                            }
                        }
                    } else {
                        ae2Var = ae2Var5;
                        i7 = 0;
                        boolean z35 = z28;
                        boolean z36 = z29;
                        f5 = M;
                        if (!td2Var2.S5.P3() && !z35 && !z36) {
                            td2Var2.E1(canvas, f16, i5, f22, 1.0f, z2);
                        }
                        td2Var2 = this;
                        float f41 = f16;
                        td2Var2.U0(canvas, z35, z36, f20, f41, i5, f22, 1.0f, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z35;
                        f16 = f41;
                    }
                    if (td2Var2.S5.P3()) {
                        canvas2 = canvas;
                        td2Var2.E1(canvas2, f16, i5, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    ae2Var5 = ae2Var;
                    ae2Var5.b2 = ae2Var.b();
                    if (z4 && z && td2Var2.getParent() != null) {
                        ((View) td2Var2.getParent()).invalidate();
                    }
                    f38 = lineWidth2;
                    i6 = i7;
                }
                canvas2.save();
                if (ae2Var5.U0 && ae2Var5.L1 != 1.0f) {
                    if (ae2Var5.V0 != null) {
                        canvas2.translate(f23 + f38, f5);
                        int alpha5 = jwb.T2.getAlpha();
                        jwb.T2.setAlpha((int) (alpha5 * ae2Var5.L1));
                        ae2Var5.V0.draw(canvas2);
                        jwb.T2.setAlpha(alpha5);
                        ae2Var5.W0.draw(canvas2);
                    } else {
                        int alpha6 = jwb.T2.getAlpha();
                        canvas2.save();
                        canvas2.translate(ae2Var5.h1 + f38, f5);
                        float f42 = alpha6;
                        jwb.T2.setAlpha((int) ((1.0f - ae2Var5.L1) * f42));
                        ae2Var5.W0.draw(canvas2);
                        canvas2.restore();
                        canvas2.translate(f23 + f38, f5);
                        jwb.T2.setAlpha((int) (f42 * ae2Var5.L1));
                        staticLayout.draw(canvas2);
                        jwb.T2.setAlpha(alpha6);
                    }
                } else {
                    float f43 = f23 + f38;
                    td2Var2.M9 = f43;
                    td2Var2.N9 = f5;
                    canvas2.translate(f43, f5);
                    staticLayout.draw(canvas2);
                }
                canvas2.restore();
                z3 = i6 == 1 ? 1 : 0;
                i8 = i6;
            }
            int i23 = i5;
            if (td2Var2.S5.P3()) {
                int b4 = ae2Var5.b();
                int i24 = ae2Var5.b2;
                if (i24 >= 0 && i24 != b4 && !td2Var2.Ib) {
                    td2Var2.D0(i24, b4, z);
                }
                if (td2Var2.Ib) {
                    b4 = td2Var2.Fb;
                }
                int i25 = (b4 & 1) != 0 ? true : i8;
                int i26 = (b4 & 2) != 0 ? true : i8;
                if ((b4 & 4) != 0) {
                    ae2Var2 = ae2Var5;
                    z6 = true;
                } else {
                    ae2Var2 = ae2Var5;
                    z6 = i8;
                }
                boolean z37 = (b4 & 8) != 0 ? true : i8;
                if (td2Var2.Zc != 0.0f) {
                    canvas2.save();
                    f9 = 0.0f;
                    canvas2.translate(0.0f, td2Var2.Zc);
                    i9 = 1;
                } else {
                    f9 = 0.0f;
                    i9 = i8;
                }
                if (td2Var2.Ib) {
                    int i27 = td2Var2.Gb;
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
                        ae2Var3 = ae2Var2;
                        f8 = f9;
                        z6 = z9;
                        str = "paintChatTimeBackground";
                        td2Var2.A1(canvas2, i25, z7, z6, z11, f10, z3, i23, f20, td2Var2.Hb, true, z2);
                    } else {
                        ae2Var3 = ae2Var2;
                        f8 = f9;
                        boolean z39 = z7;
                        boolean z40 = i25;
                        str = "paintChatTimeBackground";
                        float f44 = i23;
                        td2Var2.A1(canvas, z8, z38, z10, z12, f10, z3, f44, f20, 1.0f - td2Var2.Hb, false, z2);
                        z6 = z9;
                        td2Var2.A1(canvas, z40, z39, z6, z11, f10, z3, f44, f20, td2Var2.Hb, false, z2);
                    }
                    td2Var = this;
                    canvas2 = canvas;
                } else {
                    ae2Var3 = ae2Var2;
                    f8 = f9;
                    str = "paintChatTimeBackground";
                    canvas2 = canvas;
                    A1(canvas2, i25, i26, z6, z37, f16, z3, i23, f20, 1.0f, false, z2);
                    td2Var = this;
                }
                if (i9 != 0) {
                    canvas2.restore();
                }
                ae2Var3.b2 = ae2Var3.b();
                if (z && z6 && td2Var.getParent() != null) {
                    ((View) td2Var.getParent()).invalidate();
                }
            } else {
                td2Var = td2Var2;
                str = "paintChatTimeBackground";
                f8 = 0.0f;
            }
            canvas2.restore();
            if (td2Var.ma != null) {
                if (td2Var.ka == f8 || td2Var.la == f8) {
                    td2Var.A();
                }
                td2Var.qa.rewind();
                RectF rectF3 = am.P;
                rectF3.set(gmVar.L0, gmVar.M0, gmVar.w(), gmVar.x());
                int[] iArr2 = gmVar.X0;
                float f45 = iArr2[i8];
                float[] fArr = td2Var.ra;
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
                Path path = td2Var.qa;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF3, fArr, direction);
                canvas2.save();
                canvas2.clipPath(td2Var.qa);
                td2Var.qa.rewind();
                rectF3.set(td2Var.ka - am.M(12.0f), td2Var.la - am.M(8.0f), td2Var.ka + jwb.L3.getIntrinsicWidth() + am.M(14.0f) + td2Var.ma.getWidth() + am.M(12.0f), td2Var.la + td2Var.ma.getHeight() + am.M(8.0f));
                td2Var.qa.addRoundRect(rectF3, am.M(32.0f), am.M(32.0f), direction);
                canvas2.clipPath(td2Var.qa, Region.Op.DIFFERENCE);
                if (td2Var.fa == null) {
                    qxa qxaVar = td2Var.pa;
                    if (qxaVar == null) {
                        qxaVar = new qxa();
                        td2Var.pa = qxaVar;
                    }
                    qxaVar.h(vo2.o(-1, 82));
                    td2Var.pa.setBounds((int) gmVar.L0, (int) gmVar.M0, (int) gmVar.w(), (int) gmVar.x());
                    td2Var.pa.draw(canvas2);
                }
                td2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, td2Var.getWidth(), td2Var.getHeight(), (int) (td2Var.ja * 255.0f), 31);
                int alpha7 = jwb.i2.getAlpha();
                jwb.i2.setAlpha((int) (alpha7 * 0.7f));
                canvas.drawRoundRect(rectF3, am.M(32.0f), am.M(32.0f), jwb.i2);
                jwb.i2.setAlpha(alpha7);
                canvas.translate(td2Var.ka + am.M(4.0f), td2Var.la);
                Drawable drawable = jwb.L3;
                int i28 = i8;
                drawable.setBounds(i28, i28, drawable.getIntrinsicWidth(), jwb.L3.getIntrinsicHeight());
                jwb.L3.draw(canvas);
                canvas.translate(jwb.L3.getIntrinsicWidth() + am.M(6.0f), f8);
                td2Var.ma.draw(canvas);
                canvas.restore();
                if (td2Var.p2 != null && gmVar.R0 && td2Var.z2 == 0) {
                    int i29 = uma.T0;
                    int i30 = i2;
                    if (i29 > i30) {
                        M2 = am.M(i29 - i30);
                        z3 = uma.T0 < 10 ? i28 : true;
                    } else {
                        M2 = am.M(i29);
                    }
                    int M12 = (int) (gmVar.L0 + am.M(9.0f));
                    int M13 = (int) (gmVar.M0 + am.M(6.0f));
                    RectF rectF4 = rectF;
                    rectF4.set(M12 - am.M(4.0f), M13 - am.M(1.5f), am.M(z3 ? 2.0f : f8) + am.M(4.0f) + td2Var.Y1 + M12, am.M(1.5f) + td2Var.p2.getHeight() + M13);
                    canvas.drawRoundRect(rectF4, M2, M2, td2Var.e2(str));
                    canvas.save();
                    if (!z3) {
                        i30 = i28;
                    }
                    canvas.translate(M12 + i30, M13);
                    td2Var.p2.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean C2() {
        if (!this.j1 && !this.A6 && !this.z6) {
            return false;
        }
        return true;
    }

    public final void C3(int i, int i2) {
        b97 b97Var;
        this.K0 = i;
        this.L0 = i2;
        this.rb = i2;
        if ((this.S5 != null && k2() && this.S5.R5()) || ((b97Var = this.N6) != null && b97Var.a != null)) {
            invalidate();
        }
    }

    public final boolean D(MotionEvent motionEvent) {
        RectF rectF;
        nd2 nd2Var;
        pg0 pg0Var;
        boolean z = false;
        if (this.o9 != null && (rectF = this.r9) != null && (this.ya != null || this.za != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) R1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.o9.getText());
                un0[] un0VarArr = (un0[]) spannableString.getSpans(0, spannableString.length(), un0.class);
                if (contains && un0VarArr != null && un0VarArr.length > 0) {
                    z = true;
                }
                this.Z2 = z;
                if (z && (pg0Var = this.b3) != null) {
                    pg0Var.setHotspot((int) motionEvent.getX(), (int) R1(motionEvent));
                    this.b3.setState(this.M2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.Z2 && (nd2Var = this.hb) != null) {
                    nd2Var.k(this);
                }
                pg0 pg0Var2 = this.b3;
                if (pg0Var2 != null) {
                    pg0Var2.setState(StateSet.NOTHING);
                }
                this.Z2 = false;
            }
            return this.Z2;
        }
        this.Z2 = false;
        return false;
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
        if (this.xb.i && !z6) {
            return;
        }
        this.Hb = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Jb = ofFloat;
        if (z6) {
            ofFloat.setDuration(220L);
        } else {
            ofFloat.setDuration(150L);
        }
        this.Jb.setInterpolator(r63.f);
        this.Gb = i;
        this.Fb = i2;
        this.Jb.addUpdateListener(new k30((byte) 2, this, z));
        this.Jb.addListener(new a8((byte) 18, this, z));
        this.Ib = true;
        this.Jb.start();
    }

    public final void D1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.D1(android.graphics.Canvas, int):void");
    }

    public final boolean D2() {
        if (this.T5 != null) {
            return this.X5;
        }
        return this.G;
    }

    public final boolean E(MotionEvent motionEvent) {
        nd2 nd2Var;
        if (this.o9 == null || (nd2Var = this.hb) == null || !nd2Var.b()) {
            return false;
        }
        boolean contains = this.p9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.q9 == null) {
            this.q9 = new e61(this);
        }
        if (motionEvent.getAction() == 0) {
            this.q9.c(contains);
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                this.q9.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.q9.i) {
                this.hb.H1(this);
            }
            this.q9.c(false);
        } else if (motionEvent.getAction() == 3) {
            this.q9.c(false);
        }
        return this.q9.i;
    }

    public final void E0() {
        ca7 ca7Var;
        nd2 nd2Var;
        TLRPC.WebPage webPage;
        TLRPC.User user;
        TLRPC.MessageMedia messageMedia;
        if (this.S5.u2() && !this.S5.o5()) {
            ca7 ca7Var2 = this.S5;
            if (!ca7Var2.O0) {
                if (this.hb != null && ca7Var2.p4()) {
                    this.hb.X0(this);
                    return;
                } else {
                    N3(this.g1, this.h1);
                    return;
                }
            }
        }
        ca7 ca7Var3 = this.S5;
        int i = ca7Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = ca7Var3.k;
            if (message != null && (messageMedia = message.media) != null && !messageMedia.extended_media.isEmpty()) {
                TLRPC.ReplyMarkup replyMarkup = this.S5.k.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList.get(i2);
                        i2++;
                        Iterator<TL_keyboard.KeyboardInlineButton> it = keyboardInlineButtonRow.buttons.iterator();
                        if (it.hasNext()) {
                            this.hb.U1(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !ca7Var3.N2()) {
            ca7 ca7Var4 = this.S5;
            int i3 = ca7Var4.D;
            if (i3 == 12) {
                long j = ca7.o1(ca7Var4.k).user_id;
                if (j != 0) {
                    user = li7.s1(this.c6).X1(Long.valueOf(j));
                } else {
                    user = null;
                }
                this.hb.V(this, user, this.g1, this.h1);
            } else if (i3 == 5) {
                if (this.Q3 != -1) {
                    F0(false);
                } else if (MediaController.y().I(this.S5) && !MediaController.y().H()) {
                    MediaController.y().Q(this.S5, true);
                } else {
                    this.hb.j2(this, this.S5);
                }
            } else if (i3 == 8) {
                int i4 = this.Q3;
                if (i4 != -1 && (i4 != 1 || !this.B1 || !this.J5)) {
                    if (i4 == 2 || i4 == 0) {
                        F0(false);
                        return;
                    }
                    return;
                }
                this.hb.p0(this, this.g1, this.h1, false);
            } else if (this.L1 != 4 && !ca7Var4.E2(true)) {
                ca7 ca7Var5 = this.S5;
                int i5 = ca7Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.L1;
                    if (b == 1) {
                        if (this.Q3 == -1) {
                            this.hb.p0(this, this.g1, this.h1, false);
                            return;
                        }
                        return;
                    } else if (ca7Var5.a1 != null) {
                        nd2 nd2Var2 = this.hb;
                        if (nd2Var2 != null) {
                            nd2Var2.p0(this, this.g1, this.h1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.Q3 == -1 && (webPage = ca7.o1(ca7Var5.k).webpage) != null) {
                            String str = webPage.embed_url;
                            if (str != null && str.length() != 0) {
                                this.hb.w1(this.S5, webPage.embed_url, webPage.site_name, webPage.description, webPage.url, webPage.embed_width, webPage.embed_height);
                                return;
                            } else {
                                v11.u(getContext(), webPage.url);
                                return;
                            }
                        }
                        return;
                    } else if (this.T1) {
                        if (this.Q3 == -1) {
                            this.hb.p0(this, this.g1, this.h1, false);
                            return;
                        }
                        return;
                    } else if (Build.VERSION.SDK_INT >= 26 && (nd2Var = this.hb) != null) {
                        if (i5 == 16) {
                            nd2Var.u(this, 0.0f, 0.0f);
                            return;
                        } else {
                            nd2Var.a2(this, this.U3, this.V3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.hb.p0(this, this.g1, this.h1, false);
            } else if (this.Q3 != -1 && (!this.y1 || (!this.J5 && (((ca7Var = this.S5) == null || !ca7Var.E2(true)) && (!uma.w0 || !this.B1))))) {
                if (this.y1) {
                    F0(true);
                    return;
                }
                int i6 = this.Q3;
                if (i6 == 0 || i6 == 3) {
                    F0(false);
                }
            } else {
                this.hb.p0(this, this.g1, this.h1, false);
            }
        } else {
            int i7 = this.Q3;
            if (i7 == -1) {
                this.hb.p0(this, this.g1, this.h1, false);
            } else if (i7 == 0) {
                F0(false);
            }
        }
    }

    public final void E1(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        boolean z2;
        float f5;
        float f6;
        double d;
        boolean z3;
        boolean z4;
        boolean z5;
        Drawable d2;
        float f7;
        float f8;
        float f9;
        boolean z6;
        boolean z7;
        String str;
        Drawable d22;
        float r;
        float f10;
        String str2;
        Drawable d23;
        if (f4 != 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f11 = (f4 * 0.5f) + 0.5f;
        float f12 = f * f4;
        this.N.getClass();
        int alpha = jwb.T2.getAlpha();
        float f22 = f2(f2);
        StaticLayout staticLayout = this.va;
        ae2 ae2Var = this.xb;
        float f13 = 0.0f;
        if (staticLayout == null && !ae2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = ae2Var.i1;
            if (z8) {
                f5 = this.R9;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = ae2Var.G;
            d = 1.0d;
            if (z9 && ae2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && ae2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && ae2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.Nb || !ae2Var.m1) && z8 && !z3) {
                float f15 = ae2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = ae2Var.L1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            x97 x97Var = this.K;
            if (x97Var != null) {
                w97 w97Var = x97Var.m;
                if (w97Var.j) {
                    f14 += w97Var.g;
                }
            }
            if (ae2Var.x0) {
                f14 += this.Jd;
            }
            boolean K3 = K3();
            ca7 ca7Var = this.S5;
            if (K3) {
                if (ca7Var.R5()) {
                    d2 = d2("drawableMsgStickerReplies");
                } else {
                    d2 = jwb.b4;
                }
            } else if (!ca7Var.P3()) {
                if (z) {
                    d2 = jwb.R3;
                } else {
                    d2 = jwb.Q3;
                }
            } else {
                d2 = d2("drawableMsgOutReplies");
            }
            float r2 = rg0.r(d2, f14, f22, jwb.T2.getTextSize());
            if (z3) {
                f7 = ae2Var.L1 * f12;
            } else if (z4) {
                f7 = (1.0f - ae2Var.L1) * f12;
            } else {
                f7 = f12;
            }
            d2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, ah4.e(am.M(3.0f) + r2, this.wa, 2.0f, f14), d2.getBounds().centerY());
            }
            d2.draw(canvas);
            d2.setAlpha(255);
            if (ae2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = r2;
                    jwb.T2.setAlpha((int) ((1.0d - ae2Var.L1) * alpha));
                    canvas.translate(f14 + f8 + am.M(3.0f), f22);
                    ae2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = r2;
                }
                jwb.T2.setAlpha((int) (alpha * f7));
            } else {
                f8 = r2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + am.M(3.0f), f22);
            StaticLayout staticLayout2 = this.va;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = ae2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.va != null) {
                f13 = f8 + this.wa + am.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (ae2Var.G) {
                jwb.T2.setAlpha(alpha);
            }
            ae2Var.K = f14;
        }
        if (this.sa != null) {
            boolean z10 = ae2Var.i1;
            if (z10) {
                f10 = this.R9;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.Nb || !ae2Var.m1) && z10) {
                float f18 = ae2Var.L;
                float f19 = ae2Var.L1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            x97 x97Var2 = this.K;
            if (x97Var2 != null) {
                w97 w97Var2 = x97Var2.m;
                if (w97Var2.j) {
                    f17 += w97Var2.g;
                }
            }
            if (ae2Var.x0) {
                f17 += this.Jd;
            }
            boolean K32 = K3();
            ca7 ca7Var2 = this.S5;
            if (K32) {
                if (ca7Var2.R5()) {
                    d23 = d2("drawableMsgStickerViews");
                } else {
                    d23 = jwb.a4;
                }
            } else if (!ca7Var2.P3()) {
                if (z) {
                    d23 = jwb.N3;
                } else {
                    d23 = jwb.M3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                d23 = d2(str2);
            }
            float r3 = rg0.r(d23, f17, am.M(1.5f) + f22, jwb.T2.getTextSize() - am.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((am.M(3.0f) + d23.getIntrinsicWidth()) + this.ta) / 2.0f) + f17, d23.getBounds().centerY());
            }
            d23.setAlpha((int) (f12 * 255.0f));
            d23.draw(canvas);
            d23.setAlpha(255);
            if (ae2Var.e2 != null) {
                canvas.save();
                jwb.T2.setAlpha((int) ((d - ae2Var.L1) * alpha));
                canvas.translate(f17 + r3 + am.M(3.0f), f22);
                ae2Var.e2.draw(canvas);
                canvas.restore();
                jwb.T2.setAlpha((int) (alpha * ae2Var.L1));
            }
            canvas.save();
            canvas.translate(f17 + r3 + am.M(3.0f), f22);
            this.sa.draw(canvas);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.ta + r3 + am.M(f6) + f13;
            if (ae2Var.e2 != null) {
                jwb.T2.setAlpha(alpha);
            }
            ae2Var.M = f17;
        }
        boolean z11 = this.s6;
        if (!z11 && !ae2Var.C) {
            return;
        }
        boolean z12 = ae2Var.i1;
        if (z12) {
            f9 = this.R9;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = ae2Var.C;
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
        if (!this.Nb && z12 && !z6) {
            float f21 = ae2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f23 = ae2Var.L1;
                f20 = (f20 * f23) + ((1.0f - f23) * f21);
            }
        }
        x97 x97Var3 = this.K;
        if (x97Var3 != null) {
            w97 w97Var3 = x97Var3.m;
            if (w97Var3.j) {
                f20 += w97Var3.g;
            }
        }
        if (ae2Var.x0) {
            f20 += this.Jd;
        }
        boolean K33 = K3();
        ca7 ca7Var3 = this.S5;
        if (K33) {
            if (ca7Var3.R5()) {
                d22 = d2("drawableMsgStickerPinned");
            } else {
                d22 = jwb.Z3;
            }
        } else if (!ca7Var3.P3()) {
            if (z) {
                d22 = jwb.V3;
            } else {
                d22 = jwb.U3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            d22 = d2(str);
        }
        if (ae2Var.C) {
            boolean z14 = this.s6;
            float f24 = ae2Var.L1;
            float f25 = f12 * 255.0f;
            if (z14) {
                d22.setAlpha((int) (f25 * f24));
                r = rg0.r(d22, f20, f22, jwb.T2.getTextSize() + am.M(1.0f));
            } else {
                d22.setAlpha((int) ((1.0f - f24) * f25));
                r = rg0.r(d22, f20, f22, jwb.T2.getTextSize() + am.M(1.0f));
            }
        } else {
            d22.setAlpha((int) (f12 * 255.0f));
            r = rg0.r(d22, f20, f22, jwb.T2.getTextSize() + am.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (r / 2.0f) + f20, d22.getBounds().centerY());
        }
        d22.draw(canvas);
        d22.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        ae2Var.D = f20;
    }

    public final boolean E2() {
        TLRPC.Chat chat = this.Ja;
        if (chat != null) {
            return chat.verified;
        }
        TLRPC.User user = this.Ha;
        if (user != null && user.verified) {
            return true;
        }
        return false;
    }

    public final void E3(float f, float f2, boolean z) {
        float f3;
        boolean z2;
        if (this.f != z) {
            this.f = z;
            P();
            if (z) {
                invalidate();
            }
        }
        gm gmVar = this.T0;
        float f4 = f - gmVar.M0;
        float measuredHeight = f2 - (getMeasuredHeight() - gmVar.x());
        float f5 = gmVar.O0;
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
        gmVar.B1 = z2;
    }

    public final boolean F(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.F(android.view.MotionEvent):boolean");
    }

    public final void F0(boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.F0(boolean):void");
    }

    public final void F1(Canvas canvas, float f, Runnable runnable) {
        b97 b97Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        ca7 ca7Var = this.S5;
        if (ca7Var != null && ca7Var.S4()) {
            RadialProgress2 radialProgress2 = this.P0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            ur6 ur6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((am.X1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * am.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((am.X1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * am.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = am.P;
            rectF3.set(rectF2);
            rectF3.inset(-am.M(1.0f), -am.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (B2()) {
                b97Var = this.O6;
            } else {
                b97Var = this.N6;
            }
            ur6Var.B = b97Var;
            radialProgress2.j.B = b97Var;
            radialProgress2.I = f;
            runnable.run();
            if (this.Z0 == null) {
                Paint paint2 = new Paint(1);
                this.Z0 = paint2;
                f2 = 1.0f;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            } else {
                f2 = 1.0f;
            }
            if (f < f2) {
                canvas2.save();
                float f3 = f2 - f;
                float f4 = 0.7f * f3;
                canvas2.scale(f4, f4, rectF2.centerX(), am.U1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.a1 == null) {
                    z99 z99Var = new z99(2131624022, am.M(32.0f), am.M(32.0f), true, null);
                    this.a1 = z99Var;
                    z99Var.N(this);
                    this.a1.F(true);
                    this.a1.G(1);
                    this.a1.start();
                }
                this.a1.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                if (this.b1 == null) {
                    i = 1;
                    this.b1 = new Paint(1);
                } else {
                    i = 1;
                }
                if (this.c1 == null) {
                    Paint paint3 = new Paint(i);
                    this.c1 = paint3;
                    paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                if (this.d1 == null) {
                    Paint paint4 = new Paint(i);
                    this.d1 = paint4;
                    paint4.setStyle(Paint.Style.STROKE);
                }
                int i3 = radialProgress2.u;
                if (i3 >= 0) {
                    i2 = jwb.w0(i3, this.fc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.b1.setColor(i2);
                this.d1.setColor(i2);
                ur6Var.a(false);
                this.b1.setShader(ur6Var.d.getShader());
                this.d1.setShader(ur6Var.d.getShader());
                rectF3.set(this.a1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.b1);
                this.a1.m(canvas, this.c1, false, 0L, 0);
                canvas.restore();
                canvas.restore();
                this.d1.setAlpha((int) (255.0f * f3));
                this.d1.setStrokeWidth(am.M(1.66f));
                RectF rectF4 = this.e4;
                rectF4.set(rectF2);
                rectF4.inset(am.M(3.0f), am.M(3.0f));
                o6a o6aVar = this.G4;
                canvas.drawArc(rectF4, -90.0f, (1.0f - o6aVar.K) * (-360.0f), false, this.d1);
                c1c c1cVar = this.o5;
                if (c1cVar == null) {
                    c1cVar = new c1c();
                    this.o5 = c1cVar;
                }
                c1cVar.a((1.0f - o6aVar.K) * (-360.0f), f3, canvas, this.d1, rectF4);
                canvas2 = canvas;
            } else {
                z99 z99Var2 = this.a1;
                if (z99Var2 != null) {
                    z99Var2.y(true);
                    this.a1 = null;
                    if (this.o5 != null) {
                        this.o5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, am.M((f * 1.5f) + 10.0f) * f, this.Z0);
            canvas2.restore();
            if (this.Y0 == null) {
                zc1 zc1Var = new zc1(3);
                this.Y0 = zc1Var;
                z = false;
                zc1Var.g(-1, 0, 0);
                zc1 zc1Var2 = this.Y0;
                zc1Var2.i = 14.0f;
                zc1Var2.e(10.0f);
                this.Y0.a.setStrokeWidth(am.O(1.5f));
                z2 = true;
                this.Y0.f(1, false, false);
                this.Y0.j = -am.O(0.33f);
                this.Y0.k = am.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            zc1 zc1Var3 = this.Y0;
            zc1Var3.i = f * 14.0f;
            zc1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - am.M(10.0f), sin - am.M(10.0f), am.M(10.0f) + cos, am.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, am.M(10.0f) * f, paint);
            zc1 zc1Var4 = this.Y0;
            if (am.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            zc1Var4.d(z2);
            zc1 zc1Var5 = this.Y0;
            zc1Var5.n = cos;
            zc1Var5.o = sin;
            zc1Var5.b(canvas2, f);
            canvas2.restore();
            return;
        }
        runnable.run();
    }

    public final boolean F2(float f) {
        if (this.N6 != null) {
            int i = this.P6;
            if (f >= i && f <= i + this.Q6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void F3(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        us9 us9Var;
        ae2 ae2Var;
        z97 z97Var;
        ca7 ca7Var;
        this.Hc = i;
        this.Jc = i2;
        this.Kc = i3;
        this.K0 = i4;
        this.L0 = i5;
        this.Mc = f2;
        this.Lc = f;
        this.rb = i5;
        this.sb = i6;
        this.tb = i7;
        this.Ic = i8;
        if ((!this.K5.isEmpty() || (this.s != null && (ca7Var = this.S5) != null && ca7Var.D == 27)) && this.qb != f2) {
            invalidate();
        }
        this.qb = f2;
        if (i3 != this.L0 || f != this.M0) {
            this.M0 = f;
            this.L0 = i3;
        }
        if (this.S5 != null && k2() && this.S5.R5()) {
            invalidate();
        }
        ca7 ca7Var2 = this.S5;
        if (ca7Var2 != null && ca7Var2.B2 != null) {
            int i11 = i - this.t0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.S5.B2.size();
                ae2Var = this.xb;
                if (i12 >= size || ((z97) this.S5.B2.get(i12)).r(this.S5.B2, ae2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.S5.B2.size()) {
                float r = ((z97) this.S5.B2.get(i13)).r(this.S5.B2, ae2Var);
                float l = z97Var.f + r + z97Var.l(ae2Var) + z97Var.h;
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
            if (this.D0 == i16 && this.E0 == i15 && this.F0 == i14) {
                if (this.Pa != null) {
                    int i17 = 0;
                    while (true) {
                        if (i17 >= this.Pa.a.size()) {
                            break;
                        }
                        vm vmVar = (vm) this.Pa.a.get(i17);
                        if (vmVar != null && vmVar.n) {
                            float y = (0.0f - getY()) - vmVar.r;
                            float y2 = (this.h - getY()) - vmVar.r;
                            Rect rect = vmVar.e;
                            if (rect.bottom >= y && rect.top <= y2) {
                                invalidate();
                                break;
                            }
                        }
                        i17++;
                    }
                }
            } else {
                this.D0 = i16;
                this.E0 = i15;
                this.F0 = i14;
                invalidate();
            }
        }
        ca7 ca7Var3 = this.S5;
        if (ca7Var3 != null && (us9Var = ca7Var3.y2) != null) {
            ArrayList arrayList = us9Var.g;
            int i18 = i - this.t0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                qr9 qr9Var = (qr9) arrayList.get(i21);
                if (qr9Var.T || qr9Var.U) {
                    float f4 = qr9Var.P;
                    float f5 = i18 + i2;
                    if (s2(f4, qr9Var.J() + f4, i18, f5)) {
                        if (i19 == -1) {
                            i19 = i21;
                        }
                        i20 = i21;
                    } else if (f4 > f5) {
                        break;
                    }
                }
            }
            if (this.G0 != i19 || this.H0 != i20) {
                this.G0 = i19;
                this.H0 = i20;
                invalidate();
            }
        }
        ArrayList arrayList2 = this.S4;
        if (!arrayList2.isEmpty()) {
            int i22 = -1;
            int i23 = -1;
            for (int i24 = 0; i24 < arrayList2.size(); i24++) {
                sd2 sd2Var = (sd2) arrayList2.get(i24);
                int i25 = sd2Var.b + this.jb;
                if (s2(i25, i25 + sd2Var.c, this.Hc, i10 + this.Jc)) {
                    if (i23 == -1) {
                        i23 = i24;
                    }
                    i22 = i24;
                }
            }
            if (this.V4 != i22 || this.U4 != i23) {
                this.V4 = i22;
                this.U4 = i23;
                invalidate();
            }
        }
        float voiceHeaderShift = getVoiceHeaderShift();
        if (Math.abs(voiceHeaderShift - this.Cd) >= 0.5f) {
            this.Cd = voiceHeaderShift;
            invalidate();
        }
        if (this.X8) {
            if (Math.abs(this.i9 - Math.max(Math.min(am.M(4.0f) + (-this.Ic), this.g9 - am.M(42.0f)), am.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        tc9 tc9Var = this.N;
        int i26 = tc9Var.c;
        boolean s2 = s2(i26, i26 + tc9Var.m, this.Hc, i9 + this.Jc);
        if (this.X4 != s2) {
            this.X4 = s2;
            invalidate();
        }
    }

    public final boolean G(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.G(android.view.MotionEvent):boolean");
    }

    public final void G0() {
        int i;
        int i2;
        int i3 = this.Z3;
        int i4 = this.c6;
        RadialProgress2 radialProgress2 = this.P0;
        if (i3 == 0) {
            this.Z3 = 1;
            radialProgress2.o(false, 0.0f);
            ca7 ca7Var = this.S5;
            if (ca7Var != null && !ca7Var.N2()) {
                this.S5.P = true;
            }
            byte b = this.L1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    B0(this.M1);
                    gf4 H = gf4.H(i4);
                    TLRPC.Document document = this.M1;
                    ca7 ca7Var2 = this.S5;
                    if (ca7.T5(ca7Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    H.Z(document, ca7Var2, 2, i2);
                    this.S5.l1 = false;
                }
            } else {
                gf4 H2 = gf4.H(i4);
                TLRPC.Document document2 = this.M1;
                ca7 ca7Var3 = this.S5;
                if (ca7.T5(ca7Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                H2.Z(document2, ca7Var3, 2, i);
                this.S5.l1 = false;
            }
            radialProgress2.k(getMiniIconForCurrentState(), false, true);
            invalidate();
        } else if (i3 == 1) {
            byte b2 = this.L1;
            if ((b2 == 3 || b2 == 5 || b2 == 7) && MediaController.y().I(this.S5)) {
                MediaController.y().l(true, true, false, false);
            }
            this.Z3 = 0;
            this.S5.l1 = true;
            gf4.H(i4).g(this.M1);
            radialProgress2.k(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final cd2 G1() {
        cd2 cd2Var = this.M4;
        if (cd2Var == null) {
            cd2 cd2Var2 = new cd2(this);
            this.M4 = cd2Var2;
            return cd2Var2;
        }
        return cd2Var;
    }

    public final void G3(int r21, defpackage.ca7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.G3(int, ca7):void");
    }

    public final boolean H(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.z7) {
            int x = (int) motionEvent.getX();
            int R1 = (int) R1(motionEvent);
            u97 u97Var = this.L;
            if (u97Var != null) {
                int i = u97Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof td2)) {
                            td2 td2Var = (td2) childAt;
                            if (td2Var.z7 && td2Var.K == this.K) {
                                int i3 = td2Var.L.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - td2Var.getLeft(), (R1(motionEvent) + getTop()) - td2Var.getTop(), 0);
                                    boolean H = td2Var.H(obtain);
                                    obtain.recycle();
                                    return H;
                                }
                            }
                        }
                    }
                }
            }
            int action = motionEvent.getAction();
            Drawable[] drawableArr = this.I2;
            if (action == 0) {
                if (this.A7.contains(x, R1)) {
                    if (this.S5.q4()) {
                        this.K2[1] = 2;
                        this.B7 = true;
                        Drawable drawable2 = drawableArr[1];
                        if (drawable2 != null) {
                            drawable2.setHotspot(x, R1);
                            drawableArr[1].setState(this.M2);
                        }
                        u2();
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.B7) {
                    nd2 nd2Var = this.hb;
                    if (nd2Var != null) {
                        if (this.w6) {
                            nd2Var.d1(this);
                        } else {
                            nd2Var.C0(this);
                        }
                    }
                    playSoundEffect(0);
                    Drawable drawable3 = drawableArr[1];
                    if (drawable3 != null) {
                        drawable3.setState(StateSet.NOTHING);
                    }
                    this.B7 = false;
                    u2();
                    return false;
                }
            } else if (motionEvent.getAction() == 2 && this.B7 && (drawable = drawableArr[1]) != null) {
                drawable.setHotspot(x, R1);
            }
        }
        return false;
    }

    public final void H0() {
        ca7 ca7Var = this.S5;
        if (ca7Var != null) {
            ca7Var.L0 = !ca7Var.L0;
            nd2 nd2Var = this.hb;
            if (nd2Var != null) {
                nd2Var.p1(this, true);
            }
        }
    }

    public final wd2 H1() {
        wd2 wd2Var = this.X0;
        if (wd2Var == null) {
            wd2 wd2Var2 = new wd2(this);
            this.X0 = wd2Var2;
            return wd2Var2;
        }
        return wd2Var;
    }

    public final boolean H2() {
        if (this.T5 != null) {
            return this.Y5;
        }
        return this.H;
    }

    public final void H3() {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.S5.P3()) {
            TextPaint textPaint = jwb.o2;
            int i5 = jwb.Wc;
            textPaint.setColor(jwb.w0(i5, this.fc));
            jwb.x2.setColor(jwb.w0(i5, this.fc));
            jwb.p2.setColor(jwb.w0(i5, this.fc));
            jwb.q2.setColor(jwb.w0(i5, this.fc));
            jwb.r2.setColor(jwb.w0(i5, this.fc));
            TextPaint textPaint2 = jwb.x2;
            TextPaint textPaint3 = jwb.Z2;
            TextPaint textPaint4 = jwb.a3;
            TextPaint textPaint5 = jwb.o2;
            TextPaint textPaint6 = jwb.p2;
            TextPaint textPaint7 = jwb.q2;
            TextPaint textPaint8 = jwb.r2;
            int w0 = jwb.w0(jwb.Yc, this.fc);
            textPaint8.linkColor = w0;
            textPaint7.linkColor = w0;
            textPaint6.linkColor = w0;
            textPaint5.linkColor = w0;
            textPaint4.linkColor = w0;
            textPaint3.linkColor = w0;
            textPaint2.linkColor = w0;
        } else {
            TextPaint textPaint9 = jwb.o2;
            int i6 = jwb.Vc;
            textPaint9.setColor(jwb.w0(i6, this.fc));
            jwb.x2.setColor(jwb.w0(i6, this.fc));
            jwb.p2.setColor(jwb.w0(i6, this.fc));
            jwb.q2.setColor(jwb.w0(i6, this.fc));
            jwb.r2.setColor(jwb.w0(i6, this.fc));
            TextPaint textPaint10 = jwb.x2;
            TextPaint textPaint11 = jwb.Z2;
            TextPaint textPaint12 = jwb.a3;
            TextPaint textPaint13 = jwb.o2;
            TextPaint textPaint14 = jwb.p2;
            TextPaint textPaint15 = jwb.q2;
            TextPaint textPaint16 = jwb.r2;
            int w02 = jwb.w0(jwb.Xc, this.fc);
            textPaint16.linkColor = w02;
            textPaint15.linkColor = w02;
            textPaint14.linkColor = w02;
            textPaint13.linkColor = w02;
            textPaint12.linkColor = w02;
            textPaint11.linkColor = w02;
            textPaint10.linkColor = w02;
        }
        if (this.M1 != null) {
            byte b = this.L1;
            id2 id2Var = this.F4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.S5.P3()) {
                        int w03 = jwb.w0(jwb.nc, this.fc);
                        int w04 = jwb.w0(jwb.oc, this.fc);
                        int i7 = jwb.qc;
                        id2Var.f(w03, w04, jwb.w0(i7, this.fc), jwb.w0(i7, this.fc), jwb.w0(jwb.pc, this.fc));
                    } else if (this.Q1 && this.q8 != null) {
                        int b2 = jwb.b(jwb.w0(jwb.le, this.fc), this.q8.h());
                        int b3 = jwb.b(jwb.w0(jwb.me, this.fc), this.q8.h());
                        int i8 = jwb.oe;
                        id2Var.f(b2, b3, jwb.b(jwb.w0(i8, this.fc), this.q8.h()), jwb.b(jwb.w0(i8, this.fc), this.q8.h()), jwb.b(jwb.w0(jwb.ne, this.fc), this.q8.h()));
                    } else {
                        int w05 = jwb.w0(jwb.le, this.fc);
                        int w06 = jwb.w0(jwb.me, this.fc);
                        int i9 = jwb.oe;
                        id2Var.f(w05, w06, jwb.w0(i9, this.fc), jwb.w0(i9, this.fc), jwb.w0(jwb.ne, this.fc));
                    }
                }
            } else {
                boolean P3 = this.S5.P3();
                o6a o6aVar = this.G4;
                if (P3) {
                    int w07 = jwb.w0(jwb.rc, this.fc);
                    int w08 = jwb.w0(jwb.tc, this.fc);
                    int w09 = jwb.w0(jwb.sc, this.fc);
                    o6aVar.p = w07;
                    o6aVar.q = w08;
                    o6aVar.r = w09;
                    int w010 = jwb.w0(jwb.nc, this.fc);
                    int w011 = jwb.w0(jwb.oc, this.fc);
                    int i10 = jwb.qc;
                    id2Var.f(w010, w011, jwb.w0(i10, this.fc), jwb.w0(i10, this.fc), jwb.w0(jwb.pc, this.fc));
                } else if (this.Q1 && this.q8 != null) {
                    int b4 = jwb.b(jwb.w0(jwb.pe, this.fc), this.q8.h());
                    int b5 = jwb.b(jwb.w0(jwb.re, this.fc), this.q8.h());
                    int b6 = jwb.b(jwb.w0(jwb.qe, this.fc), this.q8.h());
                    o6aVar.p = b4;
                    o6aVar.q = b5;
                    o6aVar.r = b6;
                    int b7 = jwb.b(jwb.w0(jwb.le, this.fc), this.q8.h());
                    int b8 = jwb.b(jwb.w0(jwb.me, this.fc), this.q8.h());
                    int i11 = jwb.oe;
                    id2Var.f(b7, b8, jwb.b(jwb.w0(i11, this.fc), this.q8.h()), jwb.b(jwb.w0(i11, this.fc), this.q8.h()), jwb.b(jwb.w0(jwb.ne, this.fc), this.q8.h()));
                } else {
                    int w012 = jwb.w0(jwb.pe, this.fc);
                    int w013 = jwb.w0(jwb.re, this.fc);
                    int w014 = jwb.w0(jwb.qe, this.fc);
                    o6aVar.p = w012;
                    o6aVar.q = w013;
                    o6aVar.r = w014;
                    int w015 = jwb.w0(jwb.le, this.fc);
                    int w016 = jwb.w0(jwb.me, this.fc);
                    int i12 = jwb.oe;
                    id2Var.f(w015, w016, jwb.w0(i12, this.fc), jwb.w0(i12, this.fc), jwb.w0(jwb.ne, this.fc));
                }
            }
        }
        ca7 ca7Var = this.S5;
        if (ca7Var.D == 5) {
            TextPaint textPaint17 = jwb.T2;
            if (w2()) {
                if (this.S5.P3()) {
                    i3 = jwb.jc;
                } else {
                    i3 = jwb.ee;
                }
            } else {
                i3 = jwb.Zc;
            }
            int w017 = jwb.w0(i3, this.fc);
            boolean B2 = B2();
            ca7 ca7Var2 = this.S5;
            if (B2) {
                if (ca7Var2.P3()) {
                    i4 = jwb.ec;
                } else {
                    i4 = jwb.fe;
                }
            } else if (ca7Var2.P3()) {
                i4 = jwb.jc;
            } else {
                i4 = jwb.ee;
            }
            textPaint17.setColor(vo2.f(getVideoTranscriptionProgress(), w017, jwb.w0(i4, this.fc)));
        } else if (this.E6) {
            if (ca7Var.R5()) {
                jwb.T2.setColor(jwb.w0(jwb.Zc, this.fc));
            } else {
                jwb.T2.setColor(jwb.w0(jwb.be, this.fc));
            }
        } else if (ca7Var.P3()) {
            TextPaint textPaint18 = jwb.T2;
            if (B2()) {
                i2 = jwb.ec;
            } else {
                i2 = jwb.jc;
            }
            textPaint18.setColor(jwb.w0(i2, this.fc));
        } else {
            TextPaint textPaint19 = jwb.T2;
            if (B2()) {
                i = jwb.fe;
            } else {
                i = jwb.ee;
            }
            textPaint19.setColor(jwb.w0(i, this.fc));
        }
    }

    public final void I0(Canvas canvas, float f) {
        ArrayList arrayList;
        float f2;
        float f3;
        if (this.o3 == null) {
            return;
        }
        float f4 = this.v3;
        float f5 = this.u3;
        ae2 ae2Var = this.xb;
        if (ae2Var.x0) {
            if (ae2Var.D0) {
                f4 -= getTranslationY();
                f3 = ae2Var.h0;
            } else if (ae2Var.t0) {
                float f6 = ae2Var.L1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (ae2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * ae2Var.s0);
            } else if (!ca7.R4(this.S5.k) || !TextUtils.isEmpty(this.S5.z)) {
                f3 = ae2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (ae2Var.b1) {
            float f11 = ae2Var.L1;
            if (f11 != 1.0f) {
                aa7 aa7Var = ae2Var.c1;
                if (aa7Var != null) {
                    arrayList = aa7Var.f;
                } else {
                    arrayList = null;
                }
                wm wmVar = ae2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (aa7Var != null) {
                    f2 = aa7Var.e;
                } else {
                    f2 = 0.0f;
                }
                J0(f8, f9, canvas, arrayList, wmVar, false, f12, f2, true);
                aa7 aa7Var2 = this.o3;
                if (aa7Var2 != null) {
                    arrayList2 = aa7Var2.f;
                }
                ArrayList arrayList3 = arrayList2;
                wm wmVar2 = this.Pa;
                float f13 = f * ae2Var.L1;
                if (aa7Var2 != null) {
                    f10 = aa7Var2.e;
                }
                J0(f8, f9, canvas, arrayList3, wmVar2, true, f13, f10, true);
                return;
            }
        }
        aa7 aa7Var3 = this.o3;
        if (aa7Var3 != null) {
            arrayList2 = aa7Var3.f;
        }
        ArrayList arrayList4 = arrayList2;
        wm wmVar3 = this.Pa;
        if (aa7Var3 != null) {
            f10 = aa7Var3.e;
        }
        J0(f8, f9, canvas, arrayList4, wmVar3, true, f, f10, true);
    }

    public final boolean I1(qd2 qd2Var, xb6 xb6Var, Layout layout, int i) {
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
                } else if (characterStyleArr[i2] == this.C4) {
                    qd2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (qd2Var.b != i) {
            return false;
        }
        xb6Var.rewind();
        int spanStart = spanned.getSpanStart(this.C4);
        int spanEnd = spanned.getSpanEnd(this.C4);
        xb6Var.c = true;
        xb6Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, xb6Var);
        xb6Var.a();
        this.A4.k();
        return true;
    }

    public final boolean I2() {
        int i;
        ca7 ca7Var = this.S5;
        if (ca7Var != null && this.L1 == 3 && this.o3 != null && !this.v1 && this.K == null && ca7Var.T4()) {
            nd2 nd2Var = this.hb;
            if (nd2Var != null) {
                i = nd2Var.v0();
            } else {
                i = 0;
            }
            if (i > 0 && getMeasuredHeight() >= i * 0.75f) {
                return true;
            }
        }
        return false;
    }

    public final boolean I3() {
        x97 x97Var;
        ca7 ca7Var = this.S5;
        if (ca7Var != null && !ca7Var.t1 && !ca7Var.r4()) {
            u97 u97Var = this.L;
            if ((u97Var == null || ((x97Var = this.K) != null && x97Var.i && (u97Var.l & 8) == 0)) && !this.xb.x0) {
                if (!this.x || !ca7.R4(this.S5.k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean J(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.S5.D == 12) {
            ud2 ud2Var = this.v2;
            if (ud2Var == null) {
                ud2Var = new ud2(this);
                this.v2 = ud2Var;
            }
            td2 td2Var = ud2Var.a;
            ca7 ca7Var = td2Var.S5;
            int[] iArr = td2Var.M2;
            Drawable[] drawableArr = td2Var.I2;
            if (ca7Var.D == 12) {
                int x = (int) motionEvent.getX();
                int R1 = (int) td2Var.R1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = ud2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < ud2Var.g.size(); i++) {
                            pd2 pd2Var = (pd2) ud2Var.g.get(i);
                            float f = x;
                            float f2 = R1;
                            if (pd2Var.e.contains(f, f2)) {
                                e61 e61Var = pd2Var.f;
                                if (e61Var == null) {
                                    e61Var = new e61(td2Var);
                                    pd2Var.f = e61Var;
                                }
                                e61Var.c(true);
                                pg0 pg0Var = pd2Var.g;
                                if (pg0Var != null) {
                                    pg0Var.setHotspot(f, f2);
                                    pd2Var.g.setState(iArr);
                                }
                                td2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = R1;
                    if (td2Var.u2.contains(f3, f4)) {
                        ud2Var.h = true;
                        td2Var.Va.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        td2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (ud2Var.h) {
                        if (td2Var.hb != null) {
                            ArrayList arrayList2 = ud2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                td2Var.hb.u1(td2Var, ((pd2) ud2Var.g.get(0)).a);
                            } else {
                                td2Var.hb.u1(td2Var, 5);
                            }
                        }
                        td2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        ud2Var.h = false;
                        td2Var.Va.c(false);
                        td2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = ud2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < ud2Var.g.size(); i2++) {
                            pd2 pd2Var2 = (pd2) ud2Var.g.get(i2);
                            e61 e61Var2 = pd2Var2.f;
                            if (e61Var2 != null && e61Var2.i) {
                                nd2 nd2Var = td2Var.hb;
                                if (nd2Var != null) {
                                    nd2Var.u1(td2Var, pd2Var2.a);
                                }
                                pg0 pg0Var2 = pd2Var2.g;
                                if (pg0Var2 != null) {
                                    pg0Var2.setState(StateSet.NOTHING);
                                }
                                pd2Var2.f.c(false);
                                td2Var.playSoundEffect(0);
                                td2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (ud2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, R1);
                        return false;
                    }
                    ArrayList arrayList4 = ud2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= ud2Var.g.size()) {
                                break;
                            }
                            pd2 pd2Var3 = (pd2) ud2Var.g.get(i3);
                            e61 e61Var3 = pd2Var3.f;
                            if (e61Var3 != null && e61Var3.i) {
                                pg0 pg0Var3 = pd2Var3.g;
                                if (pg0Var3 != null) {
                                    pg0Var3.setHotspot(x, R1);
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

    public final void J0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.wm r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.J0(float, float, android.graphics.Canvas, java.util.ArrayList, wm, boolean, float, float, boolean):void");
    }

    public final boolean J1(qd2 qd2Var, xb6 xb6Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (I1(qd2Var, xb6Var, ((z97) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean J2() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message;
        ca7 ca7Var = this.S5;
        if (!ca7Var.l2) {
            if (ca7.B0(ca7Var.k) != 489000 || (message = this.S5.k) == null || message.fwd_from == null) {
                if (!this.S5.r4() && !this.S5.w3()) {
                    if (!this.i6 || this.x6) {
                        TLRPC.Message message2 = this.S5.k;
                        if (message2 == null || (messageFwdHeader = message2.fwd_from) == null || (peer = messageFwdHeader.from_id) == null || message2.via_bot_id == 0 || fi3.n(peer) != fi3.n(this.S5.k.peer_id)) {
                            if (!y2()) {
                                if (!this.x6 || this.S5.D != 0) {
                                    if (!this.E && this.x9 && this.h6) {
                                        if (this.S5.P3()) {
                                            if ((this.S5.A4() && this.S5.p3()) || this.S5.j2) {
                                                return true;
                                            }
                                        } else {
                                            return true;
                                        }
                                    }
                                    if (!this.S5.z3() || this.S5.k.fwd_from.from_id != null) {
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

    public final boolean J3() {
        if (!x2()) {
            if ((this.K == null || (this.L.l & 4) != 0) && !this.Q1) {
                ca7 ca7Var = this.S5;
                if (ca7Var != null) {
                    if (!ca7Var.j2 && !ca7Var.r4()) {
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
    public final void K(ImageReceiver imageReceiver) {
        ca7 ca7Var = this.S5;
        if (ca7Var != null && imageReceiver == this.T0 && ca7Var.K2()) {
            this.hb.S(this.S5);
        }
    }

    public final void K0(Canvas canvas, float f) {
        ho7 ho7Var;
        ca7 ca7Var = this.S5;
        if (ca7Var != null && !ca7Var.r4()) {
            float f2 = this.t0;
            ae2 ae2Var = this.xb;
            if (ae2Var.m2) {
                float f3 = ae2Var.o2;
                float f4 = ae2Var.L1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (ae2Var.L1 != 1.0f && ae2Var.H0 && ((ho7Var = this.Rc) == null || !ho7Var.h)) {
                canvas.save();
                b97 b97Var = this.N6;
                if (b97Var != null) {
                    Rect bounds = b97Var.getBounds();
                    if (this.S5.P3() && !this.E6 && !this.F) {
                        canvas.clipRect(am.M(4.0f) + bounds.left, am.M(4.0f) + bounds.top, bounds.right - am.M(10.0f), bounds.bottom - am.M(4.0f));
                    } else {
                        canvas.clipRect(am.M(4.0f) + bounds.left, am.M(4.0f) + bounds.top, bounds.right - am.M(4.0f), bounds.bottom - am.M(4.0f));
                    }
                }
                J0(this.n0, f5, canvas, ae2Var.I0, ae2Var.P0, false, (1.0f - ae2Var.L1) * f, this.S5.x2, false);
                ca7 ca7Var2 = this.S5;
                J0(this.n0, f5, canvas, ca7Var2.B2, this.Pa, true, f * ae2Var.L1, ca7Var2.x2, false);
                canvas.restore();
            } else {
                ca7 ca7Var3 = this.S5;
                J0(this.n0, f5, canvas, ca7Var3.B2, this.Pa, true, f, ca7Var3.x2, false);
            }
        }
        if (I3()) {
            I0(canvas, f);
        }
    }

    public final int K1(int[] iArr, float f, float f2) {
        aa7 aa7Var;
        int i = -1;
        if (this.o3 != null) {
            float f3 = this.u3;
            if (f >= f3) {
                float f4 = this.v3;
                if (f2 >= f4 && f <= f3 + aa7Var.c) {
                    ae2 ae2Var = this.xb;
                    if (f2 <= f4 + aa7Var.c(ae2Var)) {
                        float voiceHeaderShift = getVoiceHeaderShift();
                        float f5 = 0.0f;
                        if (voiceHeaderShift > 0.0f && f2 < (this.v3 + voiceHeaderShift) - am.M(4.0f)) {
                            return -1;
                        }
                        float f6 = f2 - this.v3;
                        z97 z97Var = null;
                        int i2 = 0;
                        while (i2 < this.o3.f.size()) {
                            z97 z97Var2 = (z97) this.o3.f.get(i2);
                            if (z97Var != null && z97Var2.r(this.o3.f, ae2Var) > f6) {
                                break;
                            }
                            i2++;
                            z97Var = z97Var2;
                        }
                        if (z97Var != null && z97Var.e != null) {
                            float f7 = this.u3;
                            if (z97Var.n()) {
                                f5 = this.o3.e;
                            }
                            float f8 = f - (f7 - f5);
                            int lineForVertical = z97Var.e.getLineForVertical((int) (f6 - (z97Var.r(this.o3.f, ae2Var) + z97Var.f)));
                            float lineLeft = z97Var.e.getLineLeft(lineForVertical);
                            if (f8 >= lineLeft && f8 <= z97Var.e.getLineWidth(lineForVertical) + lineLeft) {
                                int offsetForHorizontal = z97Var.e.getOffsetForHorizontal(lineForVertical, f8) + z97Var.n;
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

    public final boolean K2(ca7 ca7Var) {
        TLRPC.MessageFwdHeader messageFwdHeader = ca7Var.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
            nd2 nd2Var = this.hb;
            if (nd2Var == null || nd2Var.M()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean K3() {
        ca7 ca7Var;
        ca7 ca7Var2;
        byte b = this.Kb;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!w2()) {
            if (!i4() && ((!this.E6 || ((this.o3 != null && !this.v1) || (!this.N.p && ((ca7Var2 = this.S5) == null || (!ca7Var2.N2() && !this.S5.h4()))))) && ((ca7Var = this.S5) == null || ca7Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    public final boolean L(MotionEvent motionEvent) {
        if (this.S5.z3()) {
            int x = (int) motionEvent.getX();
            int R1 = (int) R1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                float f2 = this.M9;
                if (f >= f2 && f <= f2 + this.P9) {
                    float f3 = R1;
                    float f4 = this.N9;
                    if (f3 >= f4 && f3 <= f4 + am.M(20.0f)) {
                        this.l4 = true;
                        invalidate();
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.l4) {
                this.l4 = false;
                playSoundEffect(0);
                this.hb.T0();
                invalidate();
                return true;
            }
        }
        return false;
    }

    public final void L0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.L0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final void L1() {
        ca7 ca7Var = this.T5;
        if (ca7Var == null) {
            ca7Var = this.S5;
        }
        ca7 ca7Var2 = ca7Var;
        this.S5 = null;
        A3(ca7Var2, this.K, this.F, this.E, this.G, false);
    }

    public final boolean L2(defpackage.ca7 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.L2(ca7):boolean");
    }

    public final void L3(int i, boolean z, boolean z2) {
        float f;
        float f2 = 0.0f;
        if (i == -1 || i == 0) {
            if (this.t5 != z) {
                this.t5 = z;
                if (!z2) {
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    this.u5 = f;
                } else {
                    invalidate();
                }
            } else {
                return;
            }
        }
        if ((i != -1 && i != 1) || this.H5 == z) {
            return;
        }
        this.H5 = z;
        if (!z2) {
            if (z) {
                f2 = 1.0f;
            }
            this.I5 = f2;
            return;
        }
        setInvalidatesParent(true);
        invalidate();
    }

    public final boolean M(MotionEvent motionEvent) {
        float f;
        nd2 nd2Var;
        ca7 ca7Var = this.S5;
        if (ca7Var == null || ca7Var.N0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.i0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float M = timeX - am.M(f);
        float f3 = this.P9;
        if (this.S5.B0) {
            f2 = 1.0f - this.m4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - am.M(2.0f);
        int timeY = ((int) getTimeY()) - am.M(2.0f);
        RectF rectF = am.P;
        rectF.set(M2, timeY, am.M(16.0f) + M2 + this.P9, am.M(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), R1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.k0 == null) {
                    this.k0 = new e61(this);
                }
                this.xc = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.xc = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.xc && (nd2Var = this.hb) != null) {
                nd2Var.e2(this);
            }
            this.xc = false;
        } else if (motionEvent.getAction() == 3) {
            this.xc = false;
        }
        e61 e61Var = this.k0;
        if (e61Var != null) {
            e61Var.c(this.xc);
        }
        return this.xc;
    }

    public final boolean M0() {
        ca7 ca7Var;
        if (this.gc && (ca7Var = this.S5) != null && ca7Var.P3() && jwb.w0(jwb.ub, this.fc) != 0) {
            return true;
        }
        return false;
    }

    public final boolean M2() {
        if (this.T5 != null) {
            return this.W5;
        }
        return this.F;
    }

    public final void M3() {
        gm gmVar = this.T0;
        N3((gmVar.N0 / 2.0f) + gmVar.L0, (gmVar.O0 / 2.0f) + gmVar.M0);
    }

    public final boolean N(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.S1) {
            wd2 H1 = H1();
            td2 td2Var = H1.a;
            boolean z = td2Var.S1;
            ArrayList arrayList = td2Var.K5;
            ec6 ec6Var = td2Var.w4;
            if (z) {
                int x = (int) motionEvent.getX();
                int R1 = (int) td2Var.R1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (td2Var.N1 && td2Var.x1 && td2Var.Q3 != -1 && x >= (i2 = td2Var.M3) && x <= am.M(48.0f) + i2 && R1 >= (i3 = td2Var.N3) && R1 <= am.M(48.0f) + i3 && td2Var.P0.i.q != 4) {
                        td2Var.R3 = true;
                        td2Var.invalidate();
                        return true;
                    } else if (td2Var.N1 && td2Var.T0.H(x, R1)) {
                        H1.v = true;
                        return true;
                    } else if (td2Var.o2 == null || R1 < td2Var.X1) {
                        return false;
                    } else {
                        try {
                            int M = x - ((td2Var.o0 + am.M(10.0f)) + td2Var.Z1);
                            int i4 = R1 - td2Var.X1;
                            int lineForVertical = td2Var.o2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = td2Var.o2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = td2Var.o2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + td2Var.o2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) td2Var.S5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof hgc) && !hgc.h) || am.D1()) {
                                return false;
                            }
                            ic6 ic6Var = td2Var.t4;
                            if (ic6Var == null || ic6Var.i != clickableSpanArr[0]) {
                                ec6Var.l(ic6Var, true);
                                ic6 ic6Var2 = new ic6(clickableSpanArr[0], td2Var.fc, f, i4, 0);
                                td2Var.t4 = ic6Var2;
                                if (td2Var.S5.P3()) {
                                    i = jwb.Dc;
                                } else {
                                    i = jwb.Ce;
                                }
                                ic6Var2.d(jwb.w0(i, td2Var.fc));
                                td2Var.x0 = -10;
                                td2Var.x4 = 2;
                                try {
                                    xb6 b = td2Var.t4.b();
                                    int[] b2 = b2(spannable, td2Var.t4.i);
                                    b.d(td2Var.o2, b2[0], 0.0f);
                                    td2Var.o2.getSelectionPath(b2[0], b2[1], b);
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                }
                                ec6Var.a(td2Var.t4, 2);
                            }
                            td2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (td2Var.x4 != 2 && !H1.v && !td2Var.R3) {
                        td2Var.j3(2);
                        return false;
                    } else if (td2Var.R3) {
                        td2Var.R3 = false;
                        td2Var.playSoundEffect(0);
                        td2Var.F0(false);
                        td2Var.invalidate();
                        return false;
                    } else {
                        ic6 ic6Var3 = td2Var.t4;
                        if (ic6Var3 != null) {
                            CharacterStyle characterStyle = ic6Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                v11.u(td2Var.getContext(), ((URLSpan) td2Var.t4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(td2Var);
                            }
                            td2Var.j3(2);
                            return false;
                        }
                        H1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            fq0 fq0Var = (fq0) arrayList.get(i5);
                            if (npb.c(fq0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                td2Var.playSoundEffect(0);
                                td2Var.hb.I0(td2Var, fq0Var.i);
                                td2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        td2Var.j3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean N0(android.graphics.Canvas r44, boolean r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.N0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final ColorFilter N1(int i, int i2) {
        ColorFilter[] colorFilterArr = this.Nd;
        if (colorFilterArr == null) {
            this.Od = new int[3];
            colorFilterArr = new ColorFilter[3];
            this.Nd = colorFilterArr;
        }
        if (i2 != this.Od[i] || colorFilterArr[i] == null) {
            this.Od[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.Nd[i];
    }

    public final boolean N2() {
        if (this.T5 != null) {
            return this.V5;
        }
        return this.E;
    }

    public final void N3(float f, float f2) {
        td2 td2Var;
        gm gmVar = this.T0;
        this.ea = (float) Math.sqrt(Math.pow(gmVar.O0, 2.0d) + Math.pow(gmVar.N0, 2.0d));
        ca7 ca7Var = this.S5;
        if (!ca7Var.O0 && this.ba == 0.0f) {
            if (ca7Var.D == 3) {
                ca7Var.M1 = true;
                ca7Var.Q0 = true;
                td2Var = this;
                td2Var.z3(ca7Var, this.K, this.F, this.E, this.G, this.H);
                ca7 ca7Var2 = td2Var.S5;
                ca7Var2.Q0 = false;
                ca7Var2.M1 = false;
                if (td2Var.K != null) {
                    td2Var.P0.o(false, 0.0f);
                }
            } else {
                td2Var = this;
            }
            td2Var.ca = f;
            td2Var.da = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(i2f.a(td2Var.ea * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(r63.j);
            duration.addUpdateListener(new h02(td2Var, (byte) 8));
            duration.addListener(new md2(td2Var, (byte) 0));
            duration.start();
        }
    }

    @Override
    public final void O(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.O(java.lang.String):void");
    }

    public void O0(Canvas canvas) {
        if (!this.S5.O0 && this.ba != 1.0f) {
            gm gmVar = this.T0;
            int[] iArr = gmVar.X0;
            float f = iArr[0];
            float[] fArr = this.Z9;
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
            this.Y9.rewind();
            RectF rectF = am.P;
            rectF.set(gmVar.L0, gmVar.M0, gmVar.w(), gmVar.x());
            Path path = this.Y9;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, fArr, direction);
            canvas.save();
            canvas.clipPath(this.Y9);
            if (this.ba != 0.0f) {
                this.Y9.rewind();
                this.Y9.addCircle(this.ca, this.da, this.ea * this.ba, direction);
                canvas.clipPath(this.Y9, Region.Op.DIFFERENCE);
            }
            if (this.S5.o5()) {
                gmVar.h(canvas, null);
            } else {
                float f5 = gmVar.L0;
                float f6 = gmVar.M0;
                float f7 = gmVar.N0;
                float f8 = gmVar.O0;
                ImageReceiver imageReceiver = this.U0;
                imageReceiver.i0(f5, f6, f7, f8);
                imageReceiver.s0(gmVar.X0);
                imageReceiver.h(canvas, null);
            }
            P0(canvas);
            canvas.restore();
        }
    }

    public final boolean O2() {
        if (this.Nb && this.Ob) {
            return true;
        }
        return false;
    }

    public final boolean O3() {
        nd2 nd2Var;
        if (getCurrentMessagesGroup() == null && (nd2Var = this.hb) != null && nd2Var.l2() != null && this.hb.l2().y(this.S5)) {
            return true;
        }
        return false;
    }

    public final void P() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.P():void");
    }

    public void P0(Canvas canvas) {
        if (this.fa == null) {
            return;
        }
        canvas.save();
        gm gmVar = this.T0;
        canvas.translate(gmVar.L0, gmVar.M0);
        this.fa.c(canvas, this, (int) gmVar.N0, (int) gmVar.O0, gmVar.getAlpha(), this.Yc);
        canvas.restore();
        invalidate();
    }

    public final boolean P2() {
        ca7 ca7Var = this.S5;
        if (ca7Var != null && ca7Var.S4()) {
            return false;
        }
        return true;
    }

    public final boolean Q(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.Q(android.view.MotionEvent):boolean");
    }

    public final boolean Q0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        ca7 ca7Var;
        nd2 nd2Var;
        String str;
        boolean c = npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.c6;
        if (!c && !npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (npb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                ifa B = ifa.B(i2);
                ca7 ca7Var2 = this.S5;
                if (ca7Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ca7.B0(ca7Var2.k));
                    sb.append("_");
                    sb.append(ca7Var2.f1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (nd2Var = this.hb) != null && nd2Var.o1(this, 3) && TextUtils.equals(this.hb.O0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            ifa B2 = ifa.B(i2);
            if (this.S5 != null && keyboardButtonProto != null) {
                if (npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(ca7.B0(ca7Var.k) + "_" + ca7Var.f1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
            }
        }
        return false;
    }

    public final b97 Q1(boolean z) {
        boolean z2;
        if (z) {
            u97 u97Var = this.L;
            if (u97Var != null && (u97Var.l & 8) == 0 && this.K.i && !this.J) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean P3 = this.S5.P3();
            boolean z3 = this.E6;
            if (P3) {
                if (!z3 && !this.J && !z2) {
                    this.N6 = f3("drawableMsgOut");
                } else {
                    this.N6 = f3("drawableMsgOutMedia");
                }
            } else if (!z3 && !this.J && !z2) {
                this.N6 = (b97) d2("drawableMsgIn");
            } else {
                this.N6 = (b97) d2("drawableMsgInMedia");
            }
        }
        this.N6.f();
        return this.N6;
    }

    public final boolean Q2() {
        ca7 ca7Var;
        if (this.a7 && (ca7Var = this.S5) != null && !ca7Var.P3() && this.L == null && !w2()) {
            return true;
        }
        return false;
    }

    public final boolean R(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.R(android.view.MotionEvent):boolean");
    }

    public final void R0(float r8, android.graphics.Canvas r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.R0(float, android.graphics.Canvas, boolean):void");
    }

    public final float R1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.V) - this.f0) - this.h0;
    }

    public final void R3(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.S4;
            if (i < arrayList.size()) {
                sd2 sd2Var = (sd2) arrayList.get(i);
                if (this.hb.G0(this, sd2Var.t, !sd2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long B0 = ca7.B0(this.S5.k);
                    int i2 = this.c6;
                    long M = ve2.M(li7.s1(i2).M0(Long.valueOf(B0)), li7.s1(i2).N0(B0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) ca7.n1(this.S5);
                    int i3 = this.c6;
                    ca7.b6(i3, M, tL_messageMediaToDo, sd2Var.t.id, !sd2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!sd2Var.i) {
                        TLObject b2 = li7.s1(i2).b2(M);
                        sd2Var.y.k(b2);
                        sd2Var.z.U(b2, sd2Var.y, null);
                        sd2Var.q = new ysb(fi3.l(b2), 12.0f, null);
                    }
                    this.h7[i].f(-1, !sd2Var.i, true);
                    if (this.A3 != null) {
                        if (!this.S5.P3() && ca7.B0(this.S5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.A3.t(jh6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(ca7.z0(tL_messageMediaToDo)), fi3.k(djc.t0, this.S5.a1())), true, true);
                        } else {
                            this.A3.t(jh6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(ca7.z0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    sd2Var.i = !sd2Var.i;
                    invalidate();
                    return;
                }
                this.b5 = false;
            }
        }
    }

    public final boolean S() {
        return gf4.H(this.c6).l(getFilename());
    }

    public final void S0(android.graphics.Canvas r38, defpackage.aa7 r39, boolean r40, boolean r41, float r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.S0(android.graphics.Canvas, aa7, boolean, boolean, float):void");
    }

    public final String S1(ca7 ca7Var) {
        if (this.D5) {
            return jh6.N0("PsaMessage_" + ca7Var.k.fwd_from.psa_type);
        }
        return jh6.M0(2131750519, null);
    }

    public final boolean S2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.S2():boolean");
    }

    public final void S3() {
        ca7 ca7Var;
        int i;
        boolean z;
        us9 us9Var;
        ArrayList arrayList;
        if (this.Pc && (ca7Var = this.S5) != null) {
            boolean z2 = false;
            if (ca7Var.X1) {
                i = pm.f();
            } else {
                i = 0;
            }
            aa7 aa7Var = this.o3;
            if (aa7Var != null && (arrayList = aa7Var.f) != null) {
                this.Pa = an.update(i, (View) this, false, this.Pa, (ArrayList<z97>) arrayList);
            } else {
                nd2 nd2Var = this.hb;
                if (nd2Var != null && nd2Var.f()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Pa = an.update(i, this, z, this.Pa, this.S5.B2);
            }
            ca7 ca7Var2 = this.S5;
            if (ca7Var2.D == 36 && (us9Var = ca7Var2.y2) != null) {
                nd2 nd2Var2 = this.hb;
                if (nd2Var2 == null || !nd2Var2.f()) {
                    z2 = true;
                }
                us9Var.v = z2;
                this.S5.y2.a0(i);
            }
        }
    }

    public final boolean T(MotionEvent motionEvent) {
        pg0 pg0Var;
        td2 td2Var;
        nd2 nd2Var;
        TLRPC.Chat chat;
        int i;
        TLRPC.Chat chat2;
        if (this.y9 && this.j9 != null && (pg0Var = this.X2) != null && (this.ya != null || this.za != null)) {
            boolean contains = pg0Var.getBounds().contains((int) motionEvent.getX(), (int) R1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.Y2 = contains;
                if (contains) {
                    this.X2.setHotspot((int) motionEvent.getX(), (int) R1(motionEvent));
                    this.X2.setState(this.M2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.Y2 && (nd2Var = this.hb) != null) {
                    if (this.U6) {
                        TLRPC.User user = this.Ia;
                        if (user != null && user.bot_inline_placeholder == null) {
                            nd2Var.s0(this, user.id);
                        } else {
                            String p = rjc.p(user);
                            nd2 nd2Var2 = this.hb;
                            if (p == null) {
                                p = this.S5.k.via_bot_name;
                            }
                            nd2Var2.f0(p);
                        }
                    } else {
                        TLRPC.User user2 = this.ya;
                        if (user2 != null) {
                            nd2Var.V(this, user2, motionEvent.getX(), R1(motionEvent));
                        } else {
                            TLRPC.Chat chat3 = this.za;
                            if (chat3 != null) {
                                TLRPC.MessageFwdHeader messageFwdHeader = this.S5.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    int i2 = messageFwdHeader.channel_post;
                                    chat = this.Ja;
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
                                td2Var = this;
                                nd2Var.T1(td2Var, chat2, i, this.g1, this.h1, false);
                                td2Var.X2.setState(StateSet.NOTHING);
                                td2Var.Y2 = false;
                                return td2Var.Y2;
                            }
                        }
                    }
                }
                td2Var = this;
                td2Var.X2.setState(StateSet.NOTHING);
                td2Var.Y2 = false;
                return td2Var.Y2;
            }
            td2Var = this;
            return td2Var.Y2;
        }
        this.Y2 = false;
        return false;
    }

    public final void T0(Canvas canvas) {
        ca7 ca7Var;
        float f;
        ca7 ca7Var2 = this.S5;
        if ((ca7Var2 == null || !ca7Var2.r4()) && (ca7Var = this.S5) != null && !ca7Var.o4()) {
            ca7 ca7Var3 = this.S5;
            if (ca7Var3.D != 27 && !ca7Var3.n4() && this.l1 != null) {
                if (this.m1 || this.n1) {
                    u97 u97Var = this.L;
                    if (u97Var != null) {
                        int i = u97Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    x97 x97Var = this.K;
                    if (x97Var != null && x97Var.d.size() > 1) {
                        f = (getTop() + this.K.m.f) - getTranslationY();
                    } else {
                        f = y + this.xb.k0;
                    }
                    canvas.translate(this.c7 - getCompactSideMenuShift(), f + this.Zc);
                    this.l1.a(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final float T1(boolean z) {
        float f;
        k99 k99Var;
        float f2;
        if (!this.j1 && this.A6) {
            int i = this.B6;
            if (i >= 300) {
                f2 = 1.0f;
            } else {
                f2 = i / 300.0f;
            }
            f = f2 * 1.0f;
        } else {
            f = 1.0f;
        }
        if (!z && (k99Var = this.q3) != null) {
            return (1.0f - k99Var.k.e(false, 1.0f)) * f;
        }
        return f;
    }

    public final boolean T2() {
        ca7 ca7Var = this.S5;
        us9 us9Var = ca7Var.y2;
        if (ca7Var.D == 36 && us9Var != null) {
            ArrayList arrayList = us9Var.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof au9)) {
                return true;
            }
        }
        return false;
    }

    public final void T3(boolean r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.T3(boolean, boolean, boolean):void");
    }

    public final boolean U(MotionEvent motionEvent) {
        nd2 nd2Var;
        TLRPC.User user;
        TLRPC.Document document;
        if (this.y9 && this.j9 != null && this.X2 != null && ((this.ya != null || this.za != null) && this.Ca != null && this.Fa != null)) {
            boolean contains = this.d3.getBounds().contains((int) motionEvent.getX(), (int) R1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.e3 = contains;
                if (contains) {
                    this.d3.setHotspot((int) motionEvent.getX(), (int) R1(motionEvent));
                    this.d3.setState(this.M2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.e3 && (nd2Var = this.hb) != null && (user = this.ya) != null) {
                    Drawable drawable = this.Fa.f[0];
                    if (drawable instanceof pm) {
                        document = ((pm) drawable).e;
                    } else {
                        document = null;
                    }
                    nd2Var.y(this, user, document, this.Ea);
                    t2();
                }
                this.d3.setState(StateSet.NOTHING);
                this.e3 = false;
            }
            return this.e3;
        }
        this.e3 = false;
        return false;
    }

    public final void U0(Canvas canvas, boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, boolean z3) {
        boolean z4;
        float M;
        int i;
        int w0;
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
        ae2 ae2Var = this.xb;
        tc9 tc9Var = this.N;
        if (z) {
            if (!this.S5.P3()) {
                tn7 tn7Var = jwb.E3;
                if (K3()) {
                    w0 = jwb.w0(jwb.kd, this.fc);
                } else {
                    if (z3) {
                        i = jwb.Fb;
                    } else {
                        i = jwb.kd;
                    }
                    w0 = jwb.w0(i, this.fc);
                }
                tn7Var.a(w0);
                if (K3()) {
                    f7 = (getPhotoBottom() + this.v0) - am.M(9.0f);
                } else {
                    if (!this.F && !this.E) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - am.M(f6)) + f3;
                    if (this.Nb && !w2()) {
                        if (this.J) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (tc9Var.i(ae2Var.L1) + am.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.S5.r1) {
                    i2 = am.M(11.0f);
                }
                rg0.t(tn7Var, f4 + i2, f7 - am.M(12.0f));
                tn7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, tn7Var.getBounds().centerX(), tn7Var.getBounds().centerY());
                }
                tn7Var.draw(canvas);
                tn7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.S5.P3()) {
            if (!this.S5.r1) {
                i2 = am.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (K3()) {
                M = (getPhotoBottom() + this.v0) - am.M(21.5f);
            } else {
                if (!this.F && !this.E) {
                    f12 = 20.5f;
                }
                M = (f - am.M(f12)) + f3;
                if (this.Nb) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * tc9Var.i(ae2Var.L1);
                }
            }
            RectF rectF = this.e4;
            rectF.set(f11, M, am.M(14.0f) + f11, am.M(14.0f) + M);
            int alpha = jwb.b2.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            jwb.b2.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, am.M(1.0f), am.M(1.0f), jwb.b2);
            jwb.b2.setAlpha(alpha);
            Drawable d2 = d2("drawableMsgError");
            rg0.t(d2, f11 + am.M(6.0f), M + am.M(2.0f));
            d2.setAlpha(i3);
            d2.draw(canvas);
            d2.setAlpha(255);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final boolean U2() {
        au9 h4 = h4();
        if (h4 != null) {
            long j = this.oc;
            long j2 = 0;
            if (j != 0) {
                v9d v9dVar = h4.g0;
                if (v9dVar != null) {
                    j2 = v9dVar.t;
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

    public final void U3() {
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
        ca7 ca7Var = this.S5;
        int i9 = ca7Var.D;
        float f5 = 0.0f;
        ae2 ae2Var = this.xb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.L1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.R1) {
                int i11 = this.P6;
                if (!ca7Var.P3()) {
                    f7 = 17.0f;
                }
                this.u3 = am.M(f7) + i11 + this.t3;
                int i12 = this.u0 - this.w3;
                if (this.I) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - am.M(f6)) - this.V1) - am.M(17.0f);
                if (this.z7 && this.T8 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.v3 = am.U1(M, am.M(9.0f) + this.jb, c3());
            } else {
                if (this.Nb) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.S5.P3()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.u3 = am.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.P6;
                    if (!ca7Var.P3() && !this.E6 && !this.J) {
                        f7 = 17.0f;
                    }
                    this.u3 = am.M(f7) + i13 + this.t3;
                }
                int i14 = this.u0 - this.w3;
                if (this.I) {
                    f6 = 9.0f;
                }
                int M3 = i14 - am.M(f6);
                if (this.z7 && this.T8 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                tc9 tc9Var = this.N;
                if (!tc9Var.p) {
                    i6 = tc9Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.v3 = am.U1(M, am.M(9.0f) + this.jb, c3());
            }
        } else {
            if (ae2Var.g0) {
                f2 = ae2Var.n0;
                f3 = ae2Var.o0;
                f = ae2Var.q0;
            } else {
                gm gmVar = this.T0;
                float f8 = gmVar.L0;
                float f9 = gmVar.M0;
                f = gmVar.O0;
                f2 = f8;
                f3 = f9;
            }
            this.u3 = f2 + am.M(5.0f) + this.t3;
            if (w2()) {
                float compactLeft = getCompactLeft() - getExtraTextX();
                if (v2()) {
                    f4 = this.Rd;
                } else if (this.K != null && this.L != null) {
                    f4 = getLeft();
                } else {
                    f4 = 0.0f;
                }
                this.u3 = compactLeft - f4;
            }
            M = f3 + f + am.M(6.0f);
            float M4 = f + am.M(6.0f);
            aa7 aa7Var = this.o3;
            if (aa7Var == null) {
                i = 0;
            } else {
                i = -aa7Var.b();
            }
            this.v3 = am.U1(M4, i - am.M(4.0f), c3()) + f3;
            z = false;
        }
        this.u3 += getExtraTextX();
        ca7 ca7Var2 = this.S5;
        if (ca7Var2 != null && (i2 = ca7Var2.D) != 0 && i2 != 24 && !ca7Var2.w3() && !this.S5.r4()) {
            if (z && j2()) {
                this.v3 -= (1.0f - c3()) * (am.M(16.0f) + this.r0.r);
            }
            if (z) {
                vd2 vd2Var = this.r0;
                if (vd2Var != null) {
                    i4 = vd2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = am.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            aa7 aa7Var2 = this.o3;
            if (aa7Var2 != null) {
                i10 = am.M(4.0f) + aa7Var2.c(ae2Var);
            }
            this.q0 = (int) ((f10 + am.X1(c3(), i10, am.M(6.0f))) - ae2Var.k0);
        }
        ca7 ca7Var3 = this.S5;
        if (ca7Var3 != null && ca7Var3.D == 17) {
            float f11 = this.v3;
            zd2 zd2Var = this.w2;
            if (zd2Var != null) {
                f5 = zd2Var.q;
            }
            this.v3 = f11 + f5;
        }
    }

    public final boolean V(defpackage.ca7 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.V(ca7):boolean");
    }

    public final void V0(Canvas canvas, float f) {
        int i;
        if (this.T8 == 3) {
            int M = am.M(32.0f);
            if (this.p7 != null) {
                this.g9 -= am.M(18.0f);
                M += am.M(18.0f);
            }
            float f2 = this.f9;
            float f3 = this.g9 + M;
            RectF rectF = this.e4;
            rectF.set(f2, this.g9, am.M(32.0f) + f2, f3);
            x();
            int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            String str = "paintChatActionBackground";
            if (i2 != 0) {
                int alpha = e2("paintChatActionBackground").getAlpha();
                e2("paintChatActionBackground").setAlpha((int) (alpha * f));
                canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), e2("paintChatActionBackground"));
                e2("paintChatActionBackground").setAlpha(alpha);
            } else {
                float M2 = am.M(16.0f);
                float M3 = am.M(16.0f);
                if (this.W8) {
                    str = "paintChatActionBackgroundSelected";
                }
                canvas.drawRoundRect(rectF, M2, M3, e2(str));
            }
            if (k2()) {
                if (i2 != 0) {
                    int alpha2 = jwb.h2.getAlpha();
                    jwb.h2.setAlpha((int) (alpha2 * f));
                    canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), jwb.h2);
                    jwb.h2.setAlpha(alpha2);
                } else {
                    canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), jwb.h2);
                }
            }
            Drawable Q0 = jwb.Q0("drawableCommentSticker");
            if (w2()) {
                Drawable drawable = this.bd;
                if (drawable == null) {
                    drawable = Q0.getConstantState().newDrawable().mutate();
                    this.bd = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.Ta, this.fc), PorterDuff.Mode.SRC_IN));
                Q0 = this.bd;
            }
            rg0.t(Q0, this.f9 + am.M(4.0f), this.g9 + am.M(4.0f));
            if (i2 != 0) {
                Q0.setAlpha((int) (f * 255.0f));
                Q0.draw(canvas);
                Q0.setAlpha(255);
            } else {
                Q0.draw(canvas);
            }
            if (this.p7 != null) {
                TextPaint textPaint = jwb.E2;
                if (w2()) {
                    i = jwb.Ta;
                } else {
                    i = jwb.Od;
                }
                textPaint.setColor(jwb.w0(i, this.fc));
                jwb.E2.setAlpha((int) (f * 255.0f));
                ae2 ae2Var = this.xb;
                if (ae2Var.V) {
                    if (ae2Var.W != null) {
                        canvas.save();
                        jwb.E2.setAlpha((int) ((1.0d - ae2Var.L1) * 255.0d * f));
                        canvas.translate(this.f9 + ((am.M(32.0f) - ae2Var.Y) / 2), this.g9 + am.M(30.0f));
                        ae2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    jwb.E2.setAlpha((int) (ae2Var.L1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.f9 + ((am.M(32.0f) - this.x7) / 2), this.g9 + am.M(30.0f));
                this.p7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final String V1(long j) {
        TLRPC.Chat M0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.c6;
        if (i > 0) {
            TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(j));
            if (X1 != null) {
                return rjc.r(X1);
            }
            return null;
        } else if (i < 0 && (M0 = li7.s1(i2).M0(Long.valueOf(-j))) != null) {
            return M0.title;
        } else {
            return null;
        }
    }

    public final void V2(int i, int i2) {
        u97 u97Var = this.L;
        float f = u97Var.p;
        float f2 = u97Var.r;
        this.Qd = f - f2;
        this.Rd = f2;
        this.Sd = (int) u97Var.q;
        this.Td = (int) ((i * u97Var.s) / (i2 / 1000.0f));
    }

    public final void V3() {
        TLRPC.Chat chat;
        if (this.S5 != null) {
            int i = this.c6;
            li7 s1 = li7.s1(i);
            TLRPC.MessageFwdHeader messageFwdHeader = this.S5.k.fwd_from;
            long e = djc.h(i).e();
            if (messageFwdHeader != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel) && (ca7.B0(this.S5.k) == e || ca7.B0(this.S5.k) == 1271266957)) {
                this.za = li7.s1(i).M0(Long.valueOf(messageFwdHeader.from_id.channel_id));
                return;
            }
            if (messageFwdHeader != null) {
                if (ca7.B0(this.S5.k) == 489000) {
                    long n = fi3.n(messageFwdHeader.from_id);
                    if (n >= 0) {
                        this.ya = s1.X1(Long.valueOf(n));
                        return;
                    } else {
                        this.za = s1.M0(Long.valueOf(-n));
                        return;
                    }
                }
                TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                if (peer != null) {
                    long j = peer.user_id;
                    if (j != 0) {
                        if (!this.j6) {
                            TLRPC.Peer peer2 = messageFwdHeader.from_id;
                            if (peer2 instanceof TLRPC.TL_peerUser) {
                                this.ya = s1.X1(Long.valueOf(peer2.user_id));
                                return;
                            }
                        }
                        this.ya = s1.X1(Long.valueOf(j));
                        return;
                    } else if (peer.channel_id != 0) {
                        if (this.S5.k4()) {
                            TLRPC.Peer peer3 = messageFwdHeader.from_id;
                            if (peer3 instanceof TLRPC.TL_peerUser) {
                                this.ya = s1.X1(Long.valueOf(peer3.user_id));
                                return;
                            }
                        }
                        this.za = s1.M0(Long.valueOf(messageFwdHeader.saved_from_peer.channel_id));
                        return;
                    } else {
                        long j2 = peer.chat_id;
                        if (j2 != 0) {
                            TLRPC.Peer peer4 = messageFwdHeader.from_id;
                            if (peer4 instanceof TLRPC.TL_peerUser) {
                                this.ya = s1.X1(Long.valueOf(peer4.user_id));
                                return;
                            } else {
                                this.za = s1.M0(Long.valueOf(j2));
                                return;
                            }
                        }
                        return;
                    }
                } else if ((messageFwdHeader.from_id instanceof TLRPC.TL_peerUser) && (messageFwdHeader.imported || ca7.B0(this.S5.k) == e)) {
                    this.ya = s1.X1(Long.valueOf(messageFwdHeader.from_id.user_id));
                    return;
                }
            }
            if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.saved_from_name) && (messageFwdHeader.imported || ca7.B0(this.S5.k) == e)) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                this.ya = tL_user;
                tL_user.first_name = messageFwdHeader.saved_from_name;
            } else if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name) && (messageFwdHeader.imported || ca7.B0(this.S5.k) == e)) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                this.ya = tL_user2;
                tL_user2.first_name = messageFwdHeader.from_name;
            } else {
                long B0 = ca7.B0(this.S5.k);
                long a1 = this.S5.a1();
                TLRPC.Chat chat2 = null;
                if (fi3.y(a1)) {
                    chat = s1.M0(Long.valueOf(-a1));
                } else {
                    chat = null;
                }
                if (fi3.y(B0)) {
                    chat2 = s1.M0(Long.valueOf(-B0));
                }
                if (fi3.B(ca7.B0(this.S5.k))) {
                    if (this.S5.P3()) {
                        this.ya = djc.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat a12 = s1.a1(Integer.valueOf((int) (ca7.B0(this.S5.k) & 4294967295L)));
                    if (a12 != null) {
                        this.ya = s1.X1(Long.valueOf(a12.user_id));
                    }
                } else if (fi3.D(a1) && (!this.S5.k.post || (chat != null && chat.signature_profiles))) {
                    this.ya = s1.X1(Long.valueOf(a1));
                } else if (this.S5.k.post && chat2 != null && !chat2.signature_profiles) {
                    this.za = chat2;
                } else if (fi3.y(a1)) {
                    this.za = chat;
                } else {
                    TLRPC.Message message = this.S5.k;
                    if (message.post) {
                        this.za = s1.M0(Long.valueOf(message.peer_id.channel_id));
                    }
                }
            }
        }
    }

    public final boolean W(MotionEvent motionEvent) {
        byte b;
        u97 u97Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!x2() || this.S5.D == 16) && (((b = this.L1) != 5 && b != 1) || (u97Var = this.L) == null || (u97Var.l & 4) != 0)) {
            int i3 = this.S5.D;
            if (i3 == 16) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            if (!z) {
                if ((b == 1 || i3 == 12 || b == 5 || b == 4 || b == 2 || i3 == 8) && !this.S1 && !this.T1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                int x = (int) motionEvent.getX();
                int R1 = (int) R1(motionEvent);
                int action = motionEvent.getAction();
                Drawable[] drawableArr = this.I2;
                if (action == 0) {
                    ca7 ca7Var = this.S5;
                    if (ca7Var.D == 16) {
                        boolean J4 = ca7Var.J4();
                        int i4 = this.U3;
                        if (x >= i4) {
                            if (jh6.a0) {
                                M = 0;
                            } else {
                                M = this.d7 - am.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!J4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= am.M(i + 30) + i5 && R1 >= this.V3 - am.M(14.0f)) {
                                if (R1 <= am.M(50.0f) + this.V3) {
                                    this.b4 = true;
                                    this.K2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.U3;
                                        if (jh6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.d7 - am.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!J4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = am.M(i2) + i7;
                                        Drawable[] drawableArr2 = jwb.G4;
                                        int x2 = kq1.x(2, M3, drawableArr2[J4 ? 1 : 0]);
                                        int k = kq1.k(2, this.V3, drawableArr2[J4 ? 1 : 0]);
                                        drawableArr[0].setBounds(x2 - am.M(20.0f), k - am.M(20.0f), am.M(20.0f) + x2, am.M(20.0f) + k);
                                        drawableArr[0].setHotspot(x, R1);
                                        drawableArr[0].setState(this.M2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.U3 - am.M(20.0f)) {
                        if (x <= am.M(20.0f) + this.U3 && R1 >= this.V3 - am.M(4.0f)) {
                            if (R1 <= am.M(30.0f) + this.V3) {
                                this.b4 = true;
                                invalidate();
                                return true;
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (this.b4) {
                        if (this.S5.D == 16 && (drawable2 = drawableArr[0]) != null) {
                            drawable2.setState(StateSet.NOTHING);
                        }
                        this.b4 = false;
                        playSoundEffect(0);
                        this.hb.a2(this, this.U3, this.V3);
                        invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 2 && this.S5.D == 16 && this.b4 && (drawable = drawableArr[0]) != null) {
                    drawable.setHotspot(x, R1);
                }
            }
        }
        return false;
    }

    public final void W0(android.graphics.Canvas r38, float r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.W0(android.graphics.Canvas, float):void");
    }

    public final float W1(boolean z) {
        r63 r63Var;
        float f = this.Id;
        ca7 ca7Var = this.S5;
        if (ca7Var != null && !ca7Var.P3()) {
            int i = 0;
            if (z) {
                if (!this.m1) {
                    if (this.n1) {
                        r63Var = r63.i;
                    }
                } else {
                    r63Var = r63.g;
                }
                this.q1 = (int) Math.ceil(r63Var.getInterpolation(this.o1) * am.M(35.0f));
                if (this.S5.D == 36) {
                    if (am.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
                        this.q1 = 0;
                    }
                }
            }
            f += this.q1;
            if (w2()) {
                return f + getCompactSideMenuShift();
            }
            if (this.Z6 && this.L != null) {
                if (d3()) {
                    i = 48;
                }
                return (am.M(71 - i) * this.b7) + f;
            }
        }
        return f;
    }

    public final int W2(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.W2(int):int");
    }

    public final void W3() {
        Window window;
        if (this.Cb == null) {
            Activity X = am.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                m54 m54Var = new m54(window, new bf1(this, (byte) 24));
                this.Cb = m54Var;
                if (this.N0) {
                    m54Var.a();
                }
            }
        }
        m54 m54Var2 = this.Cb;
        if (m54Var2 != null) {
            m54Var2.i();
        }
    }

    public final boolean X(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.X(android.view.MotionEvent):boolean");
    }

    public final void X0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.X0(android.graphics.Canvas):void");
    }

    public final ImageReceiver X1(int i) {
        TLRPC.PollAnswer pollAnswer;
        dp8 dp8Var;
        dp8 dp8Var2;
        ca7 ca7Var = this.S5;
        if (ca7Var != null && ca7Var.D == 17) {
            if (i == -2) {
                zd2 zd2Var = this.w2;
                if (zd2Var != null && (dp8Var2 = zd2Var.m) != null) {
                    return dp8Var2.b;
                }
                return null;
            } else if (i == -3) {
                zd2 zd2Var2 = this.w2;
                if (zd2Var2 != null && (dp8Var = zd2Var2.n) != null) {
                    return dp8Var.b;
                }
                return null;
            } else {
                ArrayList arrayList = this.S4;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        sd2 sd2Var = (sd2) obj;
                        bp8 bp8Var = sd2Var.x;
                        if (bp8Var != null && (pollAnswer = sd2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return bp8Var.c;
                        }
                    }
                }
            }
        }
        si5 si5Var = this.Z5;
        if (si5Var != null) {
            ArrayList arrayList2 = si5Var.c;
            qi5 qi5Var = si5Var.b;
            if (qi5Var != null && i >= 0 && i < qi5Var.a.size()) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) si5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((ri5) arrayList2.get(i3)).G == messageExtendedMedia) {
                        return ((ri5) arrayList2.get(i3)).f;
                    }
                }
                return null;
            }
            return null;
        }
        return this.T0;
    }

    public final void X2(boolean z) {
        int currentBackgroundLeft;
        float f;
        int M;
        int extraTextX;
        int i;
        float f2;
        int M2;
        int currentBackgroundLeft2;
        boolean P3 = this.S5.P3();
        int i2 = 0;
        ae2 ae2Var = this.xb;
        if (P3) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.P6 + ae2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + am.M(11.0f) + currentBackgroundLeft2;
            this.n0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.P6 + ae2Var.h0);
            } else {
                currentBackgroundLeft = getCurrentBackgroundLeft();
            }
            if (this.S5.D == 19) {
                M = 0;
            } else {
                if (!this.E6 && this.J) {
                    f = 11.0f;
                } else {
                    f = 17.0f;
                }
                M = am.M(f);
            }
            extraTextX = currentBackgroundLeft + M + getExtraTextX();
            this.n0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.S1) {
            this.n0 = am.M(11.0f) + extraTextX;
            int M3 = am.M(14.0f) + this.jb;
            this.t0 = M3;
            StaticLayout staticLayout = this.f2;
            if (staticLayout != null) {
                this.t0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.T1) {
            int M4 = am.M(14.0f) + this.jb;
            this.t0 = M4;
            StaticLayout staticLayout2 = this.f2;
            if (staticLayout2 != null) {
                this.t0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.S5.D == 19) {
            this.t0 = am.M(6.0f) + this.jb;
            if (!this.S5.O3()) {
                this.n0 = getCurrentBackgroundLeft();
            } else {
                this.n0 -= am.M(4.0f);
            }
        } else {
            int M5 = am.M(8.0f) + this.jb;
            this.t0 = M5;
            ca7 ca7Var = this.S5;
            float f4 = 2.0f;
            if (ca7Var.D == 36) {
                if (this.v1 && this.o3 != null && T2()) {
                    this.t0 = gp9.w(7.0f, this.o3.b(), this.t0);
                } else {
                    us9 us9Var = this.S5.y2;
                    if (us9Var != null && us9Var.X()) {
                        int i3 = this.t0;
                        if (this.jb <= 0) {
                            f4 = -3.0f;
                        }
                        this.t0 = am.M(f4) + i3;
                    }
                }
            } else {
                if (ca7Var.E2 && (i = uma.T0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += am.M(f4);
                    this.t0 = M5;
                }
                if (this.S5.E2 && this.jb > 0) {
                    this.t0 = am.M(5.0f) + M5;
                }
            }
        }
        if (this.S5.r4()) {
            this.p0 = am.M(14.0f) + this.t0;
        } else {
            boolean z2 = this.u1;
            int i4 = this.t0;
            if (z2) {
                this.p0 = am.M(10.0f) + i4;
                this.t0 = gp9.w(13.0f, this.V1, this.t0);
                if (this.t2 && !this.T1 && !this.S5.w3()) {
                    this.t0 = am.M(44.0f) + this.t0;
                }
            } else {
                this.p0 = am.M(10.0f) + this.S5.Y5(ae2Var) + i4;
            }
        }
        if (this.u1) {
            M2 = am.M(10.0f) + this.S5.Y5(ae2Var) + this.t0;
        } else {
            int i5 = this.p0 + this.V1;
            if (this.t2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int M6 = am.M(f2) + i5;
            if (this.V1 <= 0) {
                f3 = -8.0f;
            }
            M2 = am.M(f3) + M6;
        }
        this.q0 = M2;
        this.o0 = this.n0;
        if (this.S5.x2 != 0.0f && this.S7 != null) {
            int M7 = this.d7 - am.M(31.0f);
            ca7 ca7Var2 = this.S5;
            int i6 = M7 - ca7Var2.v2;
            if (!this.e7) {
                int i7 = this.P9;
                if (ca7Var2.P3()) {
                    i2 = 20;
                }
                i6 = zr8.D(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.n0 = (i6 - getExtraTimeX()) + this.n0;
            }
        }
    }

    public final void X3(ca7 ca7Var) {
        boolean z;
        boolean z2;
        String C;
        int i = 0;
        this.D8 = false;
        if (ca7Var.D == 9 && this.L1 == 1 && !this.N1 && this.K == null && this.L == null) {
            TLRPC.Document F0 = ca7Var.F0();
            int i2 = this.c6;
            dr3 dr3Var = mm8.a;
            if (!li7.s1(i2).n4.F0.f && F0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(F0.mime_type) || ((C = gf4.C(F0)) != null && C.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = F0.size;
                    if (j > 0 && j <= 2097152 && !mm8.c.containsKey(Long.valueOf(F0.id))) {
                        if (this.C8 == null) {
                            this.C8 = new km8();
                        }
                        this.J8 = this.d7 - am.M(11.0f);
                        hm8 hm8Var = (hm8) mm8.b.get(Long.valueOf(F0.id));
                        if (hm8Var != null) {
                            try {
                                this.H8 = this.C8.f(hm8Var, this.J8);
                                z = true;
                            } catch (Throwable th) {
                                lf4.g(th, true);
                                long j2 = F0.id;
                                mm8.b.remove(Long.valueOf(j2));
                                mm8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.J8;
                            Paint paint = km8.B;
                            this.H8 = Math.round((i3 * 7.0f) / 5.0f);
                            mm8.b(this.c6, ca7Var, new bc2(this, ca7Var, (byte) 5));
                            z = false;
                        }
                        this.F8 = z;
                        if (this.jb == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.E8 = z2;
                        if (!z2) {
                            i = am.M(6.0f);
                        }
                        this.jb += this.H8 + i;
                        this.D8 = true;
                    }
                }
            }
        }
    }

    public final boolean Y(MotionEvent motionEvent) {
        ul8 J1;
        nd2 nd2Var = this.hb;
        if (nd2Var == null) {
            J1 = null;
        } else {
            J1 = nd2Var.J1();
        }
        ul8 ul8Var = J1;
        int i = 0;
        if (this.S5 != null) {
            gm gmVar = this.T0;
            if (gmVar.E() && ul8Var != null && !this.S5.t4() && !this.S5.H2() && ((!ca7.L4(this.S5.k) || this.J5) && !this.Nb && !this.S5.K2() && ((!this.S5.V2() || ca7.u3(this.S5.k)) && !this.S5.o5()))) {
                ca7 ca7Var = this.S5;
                pxa pxaVar = this.fa;
                if (pxaVar != null) {
                    Integer num = (Integer) pxaVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return ul8Var.b(motionEvent, this, gmVar, ca7Var, i);
            }
        }
        return false;
    }

    public final void Y0(Canvas canvas) {
        float f;
        td2 td2Var;
        Canvas canvas2;
        if (this.Ac || this.Bc) {
            u97 u97Var = this.L;
            if (u97Var == null || (u97Var.c == 0 && u97Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                Wd.setColor(compactHeaderColor);
                Xd.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                if (this.I) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float M = am.M(f);
                if (this.Ac) {
                    td2Var = this;
                    canvas2 = canvas;
                    td2Var.a1(canvas2, this.yc, compactLeft, M, compactHeaderColor);
                    M += am.M(24.0f);
                } else {
                    td2Var = this;
                    canvas2 = canvas;
                }
                if (td2Var.Bc) {
                    td2Var.a1(canvas2, td2Var.zc, compactLeft, M, compactHeaderColor);
                }
            }
        }
    }

    public final float Y1(int i) {
        sd2 sd2Var;
        if (i >= 0) {
            ArrayList arrayList = this.S4;
            if (i < arrayList.size()) {
                int i2 = ((sd2) arrayList.get(i)).b;
                int i3 = this.jb;
                float f = i2 + i3;
                ae2 ae2Var = this.xb;
                if (ae2Var.u2) {
                    float f2 = ae2Var.L1;
                    f += ((1.0f - f2) * ae2Var.v2) + (i3 * f2);
                    if (this.S5.p5()) {
                        f -= this.jb;
                    }
                }
                if (ae2Var.x0) {
                    f += ae2Var.k0;
                }
                return f + sd2Var.c + am.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void Y3() {
        boolean z;
        String l0;
        double d;
        double d2;
        double d3;
        dp8 dp8Var;
        dp8 dp8Var2;
        ca7 ca7Var = this.S5;
        if (ca7Var != null) {
            kd2 kd2Var = this.ec;
            if (kd2Var != null && kd2Var.rewindCount != 0 && kd2Var.rewindByBackSeek) {
                ca7Var.b0 = kd2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.S5.T3()) {
                zd2 zd2Var = this.w2;
                if (zd2Var != null && (dp8Var2 = zd2Var.m) != null) {
                    dp8Var2.p(true);
                }
                zd2 zd2Var2 = this.w2;
                if (zd2Var2 != null && (dp8Var = zd2Var2.n) != null) {
                    dp8Var.p(true);
                }
            }
            byte b = this.L1;
            id2 id2Var = this.F4;
            int i = 0;
            double d4 = 0.0d;
            if (b == 4) {
                if (id2Var != null) {
                    id2Var.a();
                }
                if (this.z3 != null) {
                    if (!PhotoViewer.N0(this.S5)) {
                        if (MediaController.y().w0 == this.S5) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                en m = this.T0.m();
                if (m != null) {
                    ca7 ca7Var2 = this.S5;
                    int i2 = m.d[4] / 1000;
                    ca7Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = ca7Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !ca7Var2.o5() && ca7.L4(this.S5.k) && m.s()) {
                        this.hb.c0(this.S5);
                    }
                } else {
                    d3 = 0.0d;
                }
                if (d3 == 0.0d) {
                    d3 = this.S5.M0();
                }
                if (MediaController.y().I(this.S5)) {
                    d3 -= this.S5.b0 * d3;
                } else if (m != null) {
                    if (d3 != 0.0d) {
                        d3 = Math.max(0.0d, d3 - (m.o() / 1000));
                    }
                    if (this.hb != null && m.o() >= 3000) {
                        this.hb.q0();
                    }
                }
                if (this.O4 != d3) {
                    String h0 = am.h0((int) d3, false, false);
                    this.E3 = (int) Math.ceil(jwb.C2.measureText(h0));
                    this.z3 = new StaticLayout(h0, jwb.C2, this.E3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.O4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Nb;
            o6a o6aVar = this.G4;
            if (z3) {
                if (this.E4) {
                    if (!o6aVar.f) {
                        o6aVar.f(true, this.S5.b0);
                    }
                } else {
                    if (!id2Var.e) {
                        id2Var.g(this.S5.b0);
                        id2Var.q = this.S5.g0;
                    }
                    id2Var.a();
                }
                TLRPC.Document F0 = this.S5.F0();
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
                long j = this.Gc;
                if (j >= 0) {
                    d2 = j;
                } else if (MediaController.y().I(this.S5)) {
                    d2 = Math.max(0.0d, d2 - this.S5.i0);
                }
                if (this.O4 != d2) {
                    this.O4 = d2;
                    String h02 = am.h0((int) d2, true, false);
                    this.P4 = (int) Math.ceil(jwb.T2.measureText(h02));
                    this.N4 = new StaticLayout(h02, jwb.T2, this.P4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                float f = this.S5.b0;
                if (f != 0.0f) {
                    this.Zb = f;
                    if (f > 0.9f) {
                        this.Zb = 1.0f;
                    }
                }
                invalidate();
            } else if (this.M1 != null) {
                if (this.E4) {
                    if (!o6aVar.f) {
                        o6aVar.f(true, this.S5.b0);
                    }
                    z = true;
                } else {
                    if (!id2Var.e) {
                        id2Var.g(this.S5.b0);
                        id2Var.q = this.S5.g0;
                    }
                    id2Var.i(this.S5);
                    z = false;
                }
                byte b2 = this.L1;
                if (b2 == 5) {
                    z = true;
                }
                if (b2 == 3) {
                    long j2 = this.Gc;
                    if (j2 >= 0) {
                        d = j2;
                    } else if (!MediaController.y().I(this.S5)) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= this.M1.attributes.size()) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute2 = this.M1.attributes.get(i4);
                            if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                                d4 = documentAttribute2.duration;
                                break;
                            }
                            i4++;
                        }
                        d = d4;
                    } else {
                        d = this.S5.i0;
                    }
                    if (this.O4 != d) {
                        this.O4 = d;
                        String h03 = am.h0((int) d, true, false);
                        this.P4 = (int) Math.ceil(jwb.N2.measureText(h03));
                        this.N4 = new StaticLayout(h03, jwb.N2, this.P4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double M0 = this.S5.M0();
                    if (MediaController.y().I(this.S5)) {
                        i = this.S5.i0;
                    }
                    double d5 = i;
                    if (this.O4 != d5) {
                        this.O4 = d5;
                        this.N4 = new StaticLayout(am.l0(i, (int) M0), jwb.N2, (int) Math.ceil(jwb.N2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                    z2 = z;
                }
                if (z2) {
                    invalidate();
                }
            }
        }
    }

    public final void Z() {
        dp8 dp8Var;
        dp8 dp8Var2;
        ca7 ca7Var = this.S5;
        if (ca7Var != null && ca7Var.T3()) {
            zd2 zd2Var = this.w2;
            if (zd2Var != null && (dp8Var2 = zd2Var.n) != null) {
                dp8Var2.c();
            }
            zd2 zd2Var2 = this.w2;
            if (zd2Var2 != null && (dp8Var = zd2Var2.m) != null) {
                dp8Var.c();
            }
        }
    }

    public final float Z1(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.S4;
            if (i < arrayList.size()) {
                int i2 = ((sd2) arrayList.get(i)).b;
                int i3 = this.jb;
                float f = i2 + i3;
                ae2 ae2Var = this.xb;
                if (ae2Var.u2) {
                    float f2 = ae2Var.L1;
                    f += ((1.0f - f2) * ae2Var.v2) + (i3 * f2);
                    if (this.S5.p5()) {
                        f -= this.jb;
                    }
                }
                if (ae2Var.x0) {
                    f += ae2Var.k0;
                }
                return f - am.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void Z3() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.R0) {
            return;
        }
        boolean z4 = true;
        if ((!this.z6 && !this.y6 && !isPressed()) || (this.N1 && this.T0.B())) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !this.R3) {
            z2 = false;
        } else {
            z2 = true;
        }
        RadialProgress2 radialProgress2 = this.P0;
        radialProgress2.n(z2, false);
        if (this.Y3 != 0) {
            if (!z && !this.T3) {
                z3 = false;
            } else {
                z3 = true;
            }
            radialProgress2.n(z3, true);
        }
        if (!z && !this.S3) {
            z4 = false;
        }
        this.Q0.n(z4, false);
    }

    @Override
    public final boolean a() {
        x97 x97Var = this.K;
        if ((x97Var == null || !x97Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final void a0(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.a0(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final void a1(Canvas canvas, od2 od2Var, float f, float f2, int i) {
        int i2;
        int intrinsicWidth;
        int intrinsicHeight;
        boolean z;
        int M = am.M(16.0f);
        RectF rectF = od2Var.d;
        ImageReceiver imageReceiver = od2Var.b;
        boolean z2 = od2Var.a;
        float f3 = M;
        rectF.set(f, f2, od2Var.j + f, f2 + f3);
        canvas.save();
        float a = od2Var.e.a(0.02f);
        RectF rectF2 = od2Var.d;
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        int r1 = jwb.r1(0.15f, i);
        pg0 pg0Var = od2Var.k;
        if (pg0Var == null) {
            od2Var.l = r1;
            pg0 Y = jwb.Y(r1, 6, 6);
            od2Var.k = Y;
            Y.setCallback(this);
        } else if (od2Var.l != r1) {
            od2Var.l = r1;
            jwb.H1(pg0Var, r1, true);
        }
        od2Var.k.setBounds((int) (rectF2.left - am.M(6.0f)), (int) (rectF2.top - am.M(4.0f)), (int) (rectF2.right + am.M(6.0f)), (int) (rectF2.bottom + am.M(4.0f)));
        od2Var.k.draw(canvas);
        if (!z2) {
            nd2 nd2Var = this.hb;
            if (nd2Var != null && nd2Var.o1(this, 0)) {
                z = true;
            } else {
                z = false;
            }
            b1(canvas, od2Var, i, z);
        }
        if (this.Ec == null) {
            this.Ec = getContext().getResources().getDrawable(2131232342).mutate();
        }
        if (z2) {
            i2 = jwb.w0(jwb.Fd, this.fc);
        } else {
            i2 = i;
        }
        this.Ec.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        int i3 = (int) (((M - intrinsicWidth) / 2.0f) + f);
        int i4 = (int) (((M - intrinsicHeight) / 2.0f) + f2);
        this.Ec.setBounds(i3, i4, this.Ec.getIntrinsicWidth() + i3, this.Ec.getIntrinsicHeight() + i4);
        canvas.save();
        if (!z2) {
            float f4 = f3 / 2.0f;
            canvas.scale(-1.0f, 1.0f, f + f4, f4 + f2);
        }
        this.Ec.draw(canvas);
        canvas.restore();
        float M2 = f + f3 + am.M(6.0f);
        if (od2Var.f != null) {
            Wd.setColor(i2);
            Z0(canvas, od2Var.f, M2, f2);
            Wd.setColor(i);
            M2 += am.M(4.0f) + P1(od2Var.f);
        }
        if (od2Var.i) {
            imageReceiver.i0(M2, f2, f3, f3);
            imageReceiver.setAlpha(1.0f);
            imageReceiver.h(canvas, null);
            M2 += am.M(5.0f) + M;
        }
        StaticLayout staticLayout = od2Var.g;
        if (staticLayout != null) {
            if (z2) {
                staticLayout.getPaint().setColor(vo2.k(jwb.r1(0.7f, i2), jwb.w0(jwb.ua, this.fc)));
            }
            Z0(canvas, od2Var.g, M2, f2);
            if (z2) {
                od2Var.g.getPaint().setColor(i);
            }
            M2 += am.M(4.0f) + P1(od2Var.g);
        }
        if (od2Var.h != null) {
            canvas.save();
            canvas.translate(M2 - od2Var.h.getLineLeft(0), ((M - od2Var.h.getHeight()) / 2.0f) + f2);
            if (z2) {
                od2Var.h.draw(canvas);
            } else {
                StaticLayout staticLayout2 = od2Var.h;
                AtomicReference atomicReference = this.Fc;
                ArrayList arrayList = this.ic;
                qxa.g(this, this.m0, i, -am.M(2.0f), atomicReference, 0, staticLayout2, arrayList, canvas, false);
                an.drawAnimatedEmojis(canvas, od2Var.h, this.Qa, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, N1(2, i));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final int a2(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.S4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((sd2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public pxa a3() {
        return pxa.e(this);
    }

    public final void a4() {
        ca7 ca7Var;
        int i;
        float f;
        int i2;
        float f2;
        int i3;
        if (!this.S5.Q5()) {
            return;
        }
        tc9 tc9Var = this.N;
        if (!tc9Var.p) {
            u97 u97Var = this.L;
            if (u97Var != null) {
                int i4 = u97Var.l;
                if ((i4 & 8) == 0 || (i4 & 1) == 0) {
                    return;
                }
            }
            ca7 ca7Var2 = this.S5;
            int i5 = 0;
            if (ca7Var2.D != 19 && !ca7Var2.H2() && !this.S5.N2()) {
                float f3 = 11.0f;
                if (this.S5.P3()) {
                    tc9Var.b = am.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Nb) {
                    int M = am.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.J) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    int M2 = am.M(am.X1(getVideoTranscriptionProgress(), 0, i3)) + M;
                    tc9Var.b = M2;
                    tc9Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * am.M(9.0f)));
                } else {
                    int M3 = am.M((this.E6 || !this.J) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    tc9Var.b = M3;
                    if (this.E6) {
                        tc9Var.b = M3 - am.M(9.0f);
                    }
                }
            } else if (this.S5.P3()) {
                tc9Var.b = (getMeasuredWidth() - tc9Var.o) - am.M(16.0f);
            } else {
                tc9Var.b = getCurrentBackgroundLeft();
            }
            if (w2()) {
                float compactLeft = getCompactLeft();
                if (v2()) {
                    f2 = this.Rd;
                } else if (this.K != null && this.L != null) {
                    f2 = getLeft();
                } else {
                    f2 = 0.0f;
                }
                tc9Var.b = (int) (compactLeft - f2);
            }
            if (!this.S5.P3() && this.L != null && !w2()) {
                float f4 = tc9Var.b;
                if (d3()) {
                    i2 = 48;
                } else {
                    i2 = 0;
                }
                tc9Var.b = (int) (f4 - (am.M(64 - i2) * this.b7));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - am.M(10.0f)) - tc9Var.m;
            tc9Var.c = backgroundDrawableBottom;
            if (this.z7) {
                if (w2()) {
                    i5 = getCommentButtonHeight();
                } else {
                    if (this.S5.D == 29 && h2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i5 = am.M(f);
                }
            }
            int i6 = backgroundDrawableBottom - i5;
            tc9Var.c = i6;
            if (this.e7 && (!this.H9 || !this.Q1 || this.L1 != 3)) {
                tc9Var.c = i6 - am.M(16.0f);
            }
            if (this.S5.D != 9 && !T2() && this.o3 != null && (((i = (ca7Var = this.S5).D) != 2 && i != 17 && (!ca7Var.O3() || !this.H9 || this.N1)) || ((this.L != null && this.K != null) || this.S5.D == 29))) {
                tc9Var.c -= am.M(14.0f);
            }
            tc9Var.c += tc9Var.k;
        }
    }

    @Override
    public final void b(boolean z, boolean z2) {
        this.Na = z;
        if (z) {
            this.Oa = z2;
        } else {
            this.Oa = false;
        }
    }

    public final void b0(boolean z) {
        ca7 ca7Var;
        boolean z2;
        ca7 ca7Var2;
        byte[] bArr;
        zd2 zd2Var = this.w2;
        if (zd2Var != null && zd2Var.k != null && (ca7Var = this.S5) != null && ca7Var.T3()) {
            TLRPC.MessageMedia n1 = ca7.n1(this.S5);
            boolean z3 = false;
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) n1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            rp8 rp8Var = this.w2.k;
            if (z2) {
                ifa B = ifa.B(this.c6);
                if (this.S5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + ca7Var2.E1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            on0 on0Var = rp8Var.f;
            if (on0Var.f != z3) {
                on0Var.a(z3, z);
            }
        }
    }

    public final void b1(Canvas canvas, od2 od2Var, int i, boolean z) {
        pg6 pg6Var;
        pg6 pg6Var2;
        pg6 pg6Var3;
        if (!z) {
            if (od2Var.n && (pg6Var3 = od2Var.m) != null) {
                pg6Var3.a();
            }
        } else if (!od2Var.n && (pg6Var = od2Var.m) != null) {
            pg6Var.c = -1L;
            pg6Var.b = -1L;
        }
        od2Var.n = z;
        float[] fArr = od2Var.o;
        RectF rectF = od2Var.d;
        if (!z && ((pg6Var2 = od2Var.m) == null || !pg6Var2.d())) {
            pg6 pg6Var4 = od2Var.m;
            if (pg6Var4 != null) {
                pg6Var4.b = -1L;
                return;
            }
            return;
        }
        pg6 pg6Var5 = od2Var.m;
        if (pg6Var5 == null) {
            pg6Var5 = new pg6();
            od2Var.m = pg6Var5;
            pg6Var5.D = true;
            pg6Var5.t = 3.5f;
            pg6Var5.u = 0.5f;
        }
        pg6Var5.g(jwb.r1(0.1f, i), jwb.r1(0.3f, i), jwb.r1(0.3f, i), jwb.r1(1.25f, i));
        Arrays.fill(fArr, am.M(6.0f));
        RectF rectF2 = am.P;
        rectF2.set(rectF.left - am.M(6.0f), rectF.top - am.M(4.0f), rectF.right + am.M(6.0f), rectF.bottom + am.M(4.0f));
        od2Var.m.e(rectF2);
        od2Var.m.i(fArr);
        od2Var.m.x.setStrokeWidth(am.M(1.0f));
        od2Var.m.draw(canvas);
        invalidate();
    }

    public final void b3(ca7 ca7Var) {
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
        x97 x97Var;
        TLRPC.Chat M0;
        ca7 primaryMessageObject = getPrimaryMessageObject();
        long a1 = ca7Var.a1();
        boolean z5 = ca7Var.r1;
        int i4 = this.c6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                TLRPC.User X12 = li7.s1(ca7Var.K1).X1(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (X12 == null) {
                    replace = null;
                } else {
                    replace = rjc.r(X12);
                }
            } else {
                TLRPC.Message message2 = ca7Var.k;
                if (message2.post_author != null) {
                    if (this.m6 && ca7Var.a1() == ca7.B0(ca7Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = ca7Var.k.post_author.replace("\n", "");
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
                                replace = jh6.M0(2131748950, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", jh6.D0().B0().format(date), jh6.D0().o0().format(date));
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + jh6.M0(2131748950, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!ca7Var.P3() && a1 > 0 && ca7Var.k.post && (X1 = li7.s1(i4).X1(Long.valueOf(a1))) != null) {
                        replace = px2.m(0, X1.first_name, X1.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (ca7.B0(ca7Var.k) < j && (M0 = li7.s1(i4).M0(Long.valueOf(-ca7.B0(ca7Var.k)))) != null && M0.signature_profiles && (ca7Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.S5.q3()) {
            li7.s1(i4).X1(Long.valueOf(a1));
        }
        boolean y2 = ca7Var.y2();
        if (!ca7Var.r1 && !ca7Var.k.edit_hide) {
            if (this.L != null && (x97Var = this.K) != null && !x97Var.d.isEmpty()) {
                this.yb = false;
                y2 = ((ca7) this.K.d.get(0)).y2();
                if (!((ca7) this.K.d.get(0)).k.edit_hide) {
                    int size = this.K.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        ca7 ca7Var2 = (ca7) this.K.d.get(i6);
                        if ((ca7Var2.k.flags & 32768) != 0 || ca7Var2.Z2()) {
                            this.yb = true;
                            break;
                        }
                    }
                }
            } else {
                if ((ca7Var.k.flags & 32768) == 0 && !ca7Var.Z2()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.yb = z4;
            }
        } else {
            this.yb = false;
        }
        ca7 ca7Var3 = this.S5;
        boolean z6 = this.yb;
        x97 x97Var2 = this.K;
        if (x97Var2 != null) {
            ArrayList arrayList = x97Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                ca7 ca7Var4 = (ca7) arrayList.get(i7);
                if (ca7Var4 != null && (message = ca7Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = ca7Var.k.edit_date;
        }
        String P3 = P3(ca7Var3, ca7Var, z6, i);
        if (this.S5.k.video_processing_pending) {
            P3 = jh6.a0(null, null, 2131745502, P3);
        }
        if (replace != null) {
            TLRPC.Message message3 = ca7Var.k;
            if (message3.via_business_bot_id != j) {
                this.T9 = ah4.o(P3, ", ");
            } else {
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                if (messageFwdHeader2 != null && messageFwdHeader2.imported) {
                    this.T9 = j10.i(" ", P3);
                } else {
                    this.T9 = j10.i(", ", P3);
                }
            }
        } else {
            this.T9 = P3;
        }
        TLRPC.MessageMedia o1 = ca7.o1(this.S5.k);
        if ((o1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) o1).game_outcome != null) {
            TLRPC.MessageMedia o12 = ca7.o1(this.S5.k);
            if ((o12 instanceof TLRPC.TL_messageMediaDice) && (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o12).game_outcome) != null) {
                j5 = tL_messages_emojiGameOutcome.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", t7b.L0(j5), "  ", this.T9);
            this.T9 = concat;
            this.T9 = t7b.T0(concat, 0.55f, am.M(-0.33f), 1.05f);
        }
        if (ca7.B0(this.S5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            CharSequence concat2 = TextUtils.concat("⭐️", am.p0((int) j2, 0), "  ", this.T9);
            this.T9 = concat2;
            this.T9 = t7b.Z0(false, concat2, 0.8f, null, am.M(-0.33f), 0.94f);
        }
        TLRPC.Message message4 = this.S5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.T9 = TextUtils.concat(jh6.M0(2131748221, null), ", ", this.T9);
            } else if (i3 == 15724800) {
                this.T9 = TextUtils.concat(jh6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.T9);
            } else if (i3 == 7862400) {
                this.T9 = TextUtils.concat(jh6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.T9);
            } else if (i3 == 2592000) {
                this.T9 = TextUtils.concat(jh6.M0(2131748237, null), ", ", this.T9);
            } else if (i3 == 1209600) {
                this.T9 = TextUtils.concat(jh6.M0(2131748253, null), ", ", this.T9);
            } else if (i3 == 604800) {
                this.T9 = TextUtils.concat(jh6.M0(2131748222, null), ", ", this.T9);
            } else if (i3 == 86400) {
                this.T9 = TextUtils.concat(jh6.M0(2131748252, null), ", ", this.T9);
            } else {
                this.T9 = TextUtils.concat(jh6.a0(null, null, 2131748223, Integer.valueOf(i3)), ", ", this.T9);
            }
        }
        TextPaint textPaint = jwb.T2;
        CharSequence charSequence2 = this.T9;
        if (charSequence2 == null) {
            length = 0;
        } else {
            length = charSequence2.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence2, 0, length));
        this.P9 = ceil;
        this.Q9 = ceil;
        ca7 ca7Var5 = this.S5;
        if ((ca7Var5.r1 && ca7Var5.k.date == 2147483646) || ca7Var5.w1) {
            this.P9 = ceil - am.M(8.0f);
        }
        nd2 nd2Var = this.hb;
        if (nd2Var != null && nd2Var.N() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = ca7Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.ua = jh6.S(null, Math.max(1, message5.views));
            this.ta = (int) Math.ceil(jwb.T2.measureText(S2));
            this.P9 = (int) (this.ta + (((jwb.T2.getTextSize() - am.M(2.0f)) * jwb.M3.getIntrinsicWidth()) / jwb.M3.getIntrinsicHeight()) + am.M(10.0f) + this.P9);
        }
        if (ca7Var.D == 20) {
            jh6 D0 = jh6.D0();
            TLRPC.MessageMedia messageMedia = ca7Var.k.media;
            String a0 = jh6.a0(null, null, 2131747069, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.oa = a0;
            this.na = (int) Math.ceil(jwb.v2.measureText(a0));
        }
        if (this.h6 && this.m6 && ((!this.q6 || this.o6) && y2)) {
            this.xa = jh6.S(null, getRepliesCount());
            this.wa = (int) Math.ceil(jwb.T2.measureText(S));
            this.P9 = (int) (this.wa + (((jwb.T2.getTextSize() - am.M(2.0f)) * jwb.Q3.getIntrinsicWidth()) / jwb.Q3.getIntrinsicHeight()) + am.M(10.0f) + this.P9);
        } else {
            this.xa = null;
        }
        if (this.s6) {
            this.P9 = gp9.w(3.0f, jwb.U3.getIntrinsicWidth(), this.P9);
        }
        if (ca7Var.r1) {
            if (ca7Var.n4()) {
                this.P9 = am.M(18.0f) + this.P9;
            } else if (ca7Var.o4() && ca7Var.k.peer_id.channel_id != j && !ca7Var.A4()) {
                this.P9 = am.M(18.0f) + this.P9;
            }
        }
        if (this.S5.Q5()) {
            this.N.getClass();
        }
        TLRPC.TL_availableEffect effect = getEffect();
        long j6 = this.i0;
        if (effect != null) {
            j3 = effect.id;
        } else {
            j3 = j;
        }
        if (j6 != j3) {
            if (this.l0 == null) {
                nd2 nd2Var2 = this.hb;
                if (nd2Var2 != null && nd2Var2.f()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.l0 = new nm(am.M(14.0f), 23, this, z3);
            }
            if (this.j0 == this.S5.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.l0.g(ay3.g(effect.emoticon), z2);
                } else if ((effect.flags & 1) != 0) {
                    this.l0.j(effect.static_icon_id, z2);
                }
            } else {
                this.l0.g(null, z2);
            }
            if (effect != null) {
                j4 = effect.id;
            } else {
                j4 = j;
            }
            this.i0 = j4;
            this.j0 = this.S5.f1();
        }
        if (this.i0 != j && !this.S5.w1) {
            this.P9 = am.M(18.0f) + this.P9;
        }
        if (replace != null) {
            int i8 = this.X6;
            if (i8 == 0) {
                i8 = am.M(1000.0f);
                this.X6 = i8;
            }
            int i9 = i8 - this.P9;
            if (ca7Var.P3()) {
                if (ca7Var.D == 5) {
                    M = am.M(20.0f);
                } else {
                    M = am.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = ay3.m(replace, jwb.T2.getFontMetricsInt(), false, null, 0);
            int ceil2 = (int) Math.ceil(jwb.T2.measureText(m, 0, m.length()));
            this.S9 = Math.min(ceil2, i9);
            if (ceil2 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, jwb.T2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil2;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (ca7Var.k.via_business_bot_id != j) {
                spannableStringBuilder.append(this.T9);
                spannableStringBuilder.append(charSequence);
            } else {
                spannableStringBuilder.append(charSequence);
                spannableStringBuilder.append(this.T9);
            }
            this.T9 = spannableStringBuilder;
            this.Q9 += i2;
            this.P9 += i2;
            return;
        }
        this.S9 = 0;
    }

    public final void b4(ca7 ca7Var) {
        String str;
        CharSequence concat;
        int i;
        if (ca7Var != null && ca7Var.o5()) {
            int i2 = 0;
            if (!ca7Var.l4()) {
                concat = null;
            } else {
                TLRPC.Message message = ca7Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (ca7Var.Y2 == null) {
                        ca7Var.Y2 = new SpannableString("v");
                        wo2 wo2Var = new wo2(2131231988, 0);
                        wo2Var.r = -am.M(3.0f);
                        wo2Var.F = am.M(13.0f);
                        SpannableString spannableString = ca7Var.Y2;
                        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(ca7Var.Y2, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(ca7Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = kq1.p(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (ca7Var.Z2 == null) {
                        ca7Var.Z2 = new SpannableString("p");
                        wo2 wo2Var2 = new wo2(2131232575, 0);
                        wo2Var2.r = am.M(1.0f);
                        wo2Var2.F = am.M(13.0f);
                        SpannableString spannableString2 = ca7Var.Z2;
                        spannableString2.setSpan(wo2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(ca7Var.Z2, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(jwb.C2.measureText((String) charSequence));
                    this.E3 = ceil;
                    this.z3 = new StaticLayout(TextUtils.ellipsize(charSequence, jwb.C2, ceil, TextUtils.TruncateAt.END), jwb.C2, this.E3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = jwb.D2;
                    if (getMeasuredWidth() > 0) {
                        i = getMeasuredWidth();
                    } else {
                        i = 9999;
                    }
                    StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.z3 = staticLayout;
                    if (staticLayout.getLineCount() > 0) {
                        i2 = (int) this.z3.getLineWidth(0);
                    }
                    this.E3 = i2;
                }
                invalidate();
            }
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        nd2 nd2Var = this.hb;
        if (nd2Var != null) {
            nd2Var.Y0(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0(MotionEvent motionEvent) {
        od2 od2Var;
        od2 od2Var2;
        od2 od2Var3;
        od2 od2Var4;
        nd2 nd2Var;
        int i;
        td2 td2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.Ac && !this.Bc) {
            if (this.S7 != null && (nd2Var = this.hb) != null && nd2Var.b0()) {
                float x = motionEvent.getX();
                float R1 = R1(motionEvent);
                boolean R5 = this.S5.R5();
                int i2 = this.W7;
                if (R5) {
                    i = Math.max(this.Z7, this.b8) + i2;
                } else {
                    i = this.Q6 + i2;
                }
                if (motionEvent.getAction() == 0) {
                    if (x >= this.W7 && x <= i) {
                        float f = this.X7;
                        if (R1 >= f && R1 <= f + this.Y7) {
                            this.g8 = true;
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.k8 = x;
                            this.l8 = getY() + R1;
                            pg0 pg0Var = this.Za;
                            if (pg0Var != null) {
                                pg0Var.setHotspot(x, R1);
                                this.h8 = false;
                                this.i8 = true;
                                postDelayed(new dd2(this, (byte) 3), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            e61 e61Var = this.Ua;
                            if (e61Var != null) {
                                e61Var.c(true);
                                this.Xa = x;
                                this.Ya = R1;
                            }
                            u();
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1) {
                        if (this.g8) {
                            n();
                            this.g8 = false;
                            pg0 pg0Var2 = this.Za;
                            if (pg0Var2 != null) {
                                if (!this.h8) {
                                    pg0Var2.setState(new int[]{16842919, 16842910});
                                    post(new dd2(this, (byte) 4));
                                } else {
                                    pg0Var2.setState(new int[0]);
                                }
                                this.h8 = false;
                                this.i8 = false;
                                invalidate();
                            }
                            e61 e61Var2 = this.Ua;
                            if (e61Var2 != null) {
                                e61Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.Ma;
                            nd2 nd2Var2 = this.hb;
                            if (z) {
                                if (nd2Var2 != null) {
                                    TLRPC.Chat chat = this.Ja;
                                    if (chat != null) {
                                        nd2Var2.T1(this, chat, this.S5.k.fwd_from.channel_post, this.g1, this.h1, false);
                                        td2Var = this;
                                    } else {
                                        td2Var = this;
                                        TLRPC.User user = td2Var.Ha;
                                        if (user != null) {
                                            nd2Var2.V(td2Var, user, td2Var.g1, td2Var.h1);
                                        } else if (td2Var.Ka != null) {
                                            nd2Var2.P0(td2Var);
                                        }
                                    }
                                }
                            } else {
                                td2Var = this;
                                if (nd2Var2 != null && (td2Var.S5.C2() || td2Var.S5.f4() || td2Var.O7 || ((message = td2Var.S5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    td2Var.hb.G(td2Var, td2Var.S5.O1(), x, R1, false);
                                }
                            }
                        }
                    } else {
                        td2Var = this;
                        if (motionEvent.getAction() == 3) {
                            td2Var.g8 = false;
                            td2Var.h8 = false;
                            pg0 pg0Var3 = td2Var.Za;
                            if (pg0Var3 != null) {
                                pg0Var3.setState(new int[0]);
                            }
                            td2Var.invalidate();
                            e61 e61Var3 = td2Var.Ua;
                            if (e61Var3 != null) {
                                e61Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= td2Var.W7 && x <= i) {
                                float f2 = td2Var.X7;
                                if (R1 >= f2 && R1 <= f2 + td2Var.Y7) {
                                    if (td2Var.Za != null && td2Var.i8) {
                                        if (Math.sqrt(Math.pow((td2Var.getY() + R1) - td2Var.l8, 2.0d) + Math.pow(x - td2Var.k8, 2.0d)) > 0.75d) {
                                            td2Var.i8 = false;
                                        }
                                    }
                                }
                            }
                            td2Var.g8 = false;
                            td2Var.h8 = false;
                            td2Var.i8 = false;
                            pg0 pg0Var4 = td2Var.Za;
                            if (pg0Var4 != null) {
                                pg0Var4.setState(new int[0]);
                            }
                            td2Var.invalidate();
                            e61 e61Var4 = td2Var.Ua;
                            if (e61Var4 != null) {
                                e61Var4.c(false);
                            }
                        }
                    }
                    return td2Var.g8;
                }
                td2Var = this;
                return td2Var.g8;
            }
        } else {
            float x2 = motionEvent.getX();
            float R12 = R1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.hb != null) {
                    if (this.Ac && (od2Var4 = this.yc) != null && G2(od2Var4, x2, R12)) {
                        od2Var2 = this.yc;
                    } else if (this.Bc && (od2Var3 = this.zc) != null && G2(od2Var3, x2, R12)) {
                        od2Var2 = this.zc;
                    } else {
                        od2Var2 = null;
                    }
                    if (od2Var2 != null && (od2Var2.a || this.hb.b0())) {
                        this.Dc = od2Var2;
                        od2Var2.e.c(true);
                        pg0 pg0Var5 = od2Var2.k;
                        if (pg0Var5 != null) {
                            pg0Var5.setHotspot(x2, R12);
                            od2Var2.k.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        u();
                        return true;
                    }
                }
            } else if (action == 1) {
                od2 od2Var5 = this.Dc;
                if (od2Var5 != null) {
                    n();
                    h3();
                    playSoundEffect(0);
                    if (od2Var5.a) {
                        TLRPC.Chat chat2 = this.Ja;
                        if (chat2 != null) {
                            this.hb.T1(this, chat2, this.S5.k.fwd_from.channel_post, this.g1, this.h1, false);
                            return true;
                        }
                        TLRPC.User user2 = this.Ha;
                        nd2 nd2Var3 = this.hb;
                        if (user2 != null) {
                            nd2Var3.V(this, user2, this.g1, this.h1);
                            return true;
                        }
                        nd2Var3.P0(this);
                        return true;
                    }
                    this.hb.G(this, this.S5.O1(), x2, R12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    h3();
                } else if (action == 2 && (od2Var = this.Dc) != null && !G2(od2Var, x2, R12)) {
                    n();
                    h3();
                }
                if (this.Dc != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c1(Canvas canvas, float f) {
        aa7 aa7Var;
        tc9 tc9Var;
        Paint paint;
        od2 od2Var;
        od2 od2Var2;
        if (w2() && this.S5 != null && f > 0.0f) {
            if (this.Pd == null) {
                this.Pd = new Paint(1);
            }
            float compactLeft = getCompactLeft();
            ArrayList arrayList = this.S5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                compactLeft = Math.max(compactLeft, this.n0 + this.S5.v2);
            }
            if (this.o3 != null) {
                compactLeft = Math.max(compactLeft, this.u3 + aa7Var.c);
            }
            if (this.N1) {
                gm gmVar = this.T0;
                if (gmVar.R0) {
                    compactLeft = Math.max(compactLeft, gmVar.w());
                }
            }
            if (this.y9 && this.j9 != null) {
                compactLeft = Math.max(compactLeft, getCompactLeft() + this.t9);
            }
            if (this.Ac && (od2Var2 = this.yc) != null) {
                compactLeft = Math.max(compactLeft, od2Var2.d.right);
            }
            if (this.Bc && (od2Var = this.zc) != null) {
                compactLeft = Math.max(compactLeft, od2Var.d.right);
            }
            if (!this.N.p) {
                compactLeft = Math.max(compactLeft, tc9Var.b + tc9Var.o);
            }
            if (this.S5.D != 0 && !this.N1) {
                compactLeft = Math.max(compactLeft, getBackgroundDrawableRight() - am.M(10.0f));
            }
            if (this.O9 != null) {
                compactLeft = Math.max(compactLeft, this.R9 + this.P9);
            }
            float M = am.M(8.0f);
            RectF rectF = am.P;
            rectF.set(M, am.M(2.0f) + getPaddingTop(), Math.min(compactLeft + M, getMeasuredWidth() - M), getMeasuredHeight() - am.M(2.0f));
            this.Pd.setColor(jwb.w0(jwb.ua, this.fc));
            this.Pd.setAlpha((int) (paint.getAlpha() * f));
            float M2 = am.M(uma.T0);
            canvas.drawRoundRect(rectF, M2, M2, this.Pd);
        }
    }

    public final int c2(int i) {
        return jwb.w0(i, this.fc);
    }

    public final float c3() {
        ae2 ae2Var = this.xb;
        boolean z = ae2Var.G1;
        boolean z2 = this.v1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return am.U1(f2, f, ae2Var.L1);
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    public final void c4() {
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
        if (this.Q1) {
            i = 10;
        } else {
            i = 0;
        }
        int i10 = -am.M(i + 92);
        ae2 ae2Var = this.xb;
        boolean z = ae2Var.x0;
        id2 id2Var = this.F4;
        o6a o6aVar = this.G4;
        float f2 = 10.0f;
        if (z && ((b = this.L1) == 3 || b == 7)) {
            int i11 = this.d7;
            float f3 = i11;
            int i12 = (int) ((f3 - ae2Var.l0) + ae2Var.m0);
            int i13 = (int) ((f3 - ae2Var.h0) + ae2Var.i0);
            if (this.Nb && !this.K6) {
                i13 = (int) ((getVideoTranscriptionProgress() * am.M(8.0f)) + i13);
                i12 += am.M(8.0f);
            }
            if (ae2Var.l0 == 0.0f && ae2Var.m0 == 0.0f) {
                i12 = i13;
            }
            if (o6aVar != null) {
                if (ae2Var.o1) {
                    int M = (i13 + i10) - ((int) (am.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.Q1) {
                        f2 = 0.0f;
                    }
                    int M2 = M - am.M(f2);
                    int M3 = am.M(30.0f);
                    int i14 = i11 + i10;
                    if (!this.K4) {
                        i8 = -am.M(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i15 = i14 + i8;
                    int i16 = i12 + i10;
                    if (this.K4) {
                        i9 = -am.M(34.0f);
                    } else {
                        i9 = 0;
                    }
                    o6aVar.g(M2, M3, i15, i16 + i9);
                } else {
                    int M4 = (i13 + i10) - ((int) (am.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.Q1) {
                        f2 = 0.0f;
                    }
                    o6aVar.g(M4 - am.M(f2), am.M(30.0f), (i11 + i10) - ((int) (am.M(34.0f) * getUseTranscribeButtonProgress())), (i12 + i10) - ((int) (am.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (id2Var != null) {
                int useTranscribeButtonProgress = i13 - ((int) (getUseTranscribeButtonProgress() * am.M(34.0f)));
                if (this.L1 == 5) {
                    i6 = 65;
                } else {
                    i6 = 72;
                }
                if (this.Q1) {
                    i7 = 20;
                } else {
                    i7 = 0;
                }
                id2Var.h(useTranscribeButtonProgress - am.M(i6 + i7), am.M(30.0f));
                return;
            }
            return;
        }
        if (o6aVar != null) {
            boolean z2 = ae2Var.o1;
            int i17 = this.d7 + i10;
            if (z2) {
                int M5 = i17 - ((int) (am.M(34.0f) * getUseTranscribeButtonProgress()));
                if (this.Q1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int M6 = M5 - am.M(f);
                int M7 = am.M(30.0f);
                int i18 = this.d7 + i10;
                if (!this.K4) {
                    i4 = -am.M(34.0f);
                } else {
                    i4 = 0;
                }
                int i19 = i18 + i4;
                if (!this.Q1) {
                    f2 = 0.0f;
                }
                int M8 = i19 - am.M(f2);
                int i20 = this.d7 + i10;
                if (this.K4) {
                    i5 = -am.M(34.0f);
                } else {
                    i5 = 0;
                }
                o6aVar.g(M6, M7, M8, i20 + i5);
            } else {
                int M9 = i17 - ((int) (am.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.Q1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - am.M(f2);
                o6aVar.g(M10, am.M(30.0f), M10, M10);
            }
        }
        if (id2Var != null) {
            int useTranscribeButtonProgress2 = this.d7 - ((int) (getUseTranscribeButtonProgress() * am.M(34.0f)));
            if (this.L1 == 5) {
                i2 = 65;
            } else {
                i2 = 72;
            }
            if (this.Q1) {
                i3 = 20;
            } else {
                i3 = 0;
            }
            id2Var.h(useTranscribeButtonProgress2 - am.M(i2 + i3), am.M(30.0f));
        }
    }

    @Override
    public final void computeScroll() {
        super.computeScroll();
        vk1 vk1Var = this.s;
        if (vk1Var != null) {
            vk1Var.b();
        }
    }

    @Override
    public final void d(RectF rectF) {
        RectF rectF2 = this.Ld;
        if (rectF2 != null) {
            rectF.set(rectF2);
        } else {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public final boolean d0(MotionEvent motionEvent) {
        ca7 ca7Var = this.S5;
        if (ca7Var == null || ca7Var.y2 == null || ca7Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.h0 + this.t0;
        motionEvent.offsetLocation(-this.n0, -topicSeparatorTopPadding);
        us9 us9Var = this.S5.y2;
        nd2 nd2Var = this.hb;
        us9Var.E = this;
        us9Var.F = nd2Var;
        boolean L = us9Var.L(motionEvent);
        motionEvent.offsetLocation(this.n0, topicSeparatorTopPadding);
        return L;
    }

    public final void d1(android.graphics.Canvas r46, boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.d1(android.graphics.Canvas, boolean):void");
    }

    public final Drawable d2(String str) {
        Drawable drawable;
        ewb ewbVar = this.fc;
        if (ewbVar != null) {
            drawable = ewbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return jwb.Q0(str);
    }

    public final boolean d3() {
        ca7 ca7Var;
        if (!w2()) {
            if (!this.h6 || this.k6 || ((this.J6 && !this.n6) || (ca7Var = this.S5) == null || ca7Var.P3() || !this.S5.m5())) {
                ca7 ca7Var2 = this.S5;
                if (ca7Var2 == null || ca7.B0(ca7Var2.k) != 489000) {
                    ca7 ca7Var3 = this.S5;
                    if (ca7Var3 != null) {
                        if (ca7Var3.l2 || ca7Var3.k.guestchat_via_from != null) {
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

    public final void d4() {
        char c;
        int M;
        int extraTextX;
        int i;
        int M2;
        int i2;
        if (getDelegate() != null && getDelegate().l2() != null && getDelegate().l2().y(this.S5)) {
            mub l2 = getDelegate().l2();
            int i3 = 0;
            if (l2.q0) {
                c = 2;
            } else if (l2.s0) {
                c = 3;
            } else if (l2.u0) {
                c = 4;
            } else if (h2()) {
                c = 1;
            } else {
                c = 0;
            }
            if (c == 2) {
                if (this.S1) {
                    i2 = this.o0 - am.M(10.0f);
                } else {
                    boolean z = this.T1;
                    int i4 = this.o0;
                    if (z) {
                        M2 = am.M(1.0f);
                    } else {
                        M2 = am.M(1.0f);
                    }
                    i2 = M2 + i4;
                }
                getDelegate().l2().b0(am.M(10.0f) + i2 + this.Z1, this.X1);
            } else if (c == 1) {
                U3();
                getDelegate().l2().b0((int) this.u3, (int) this.v3);
            } else if (c == 3) {
                x97 x97Var = this.K;
                if (x97Var != null && !x97Var.i) {
                    i = (int) this.u3;
                } else {
                    float f = 12.0f;
                    if (this.S5.P3()) {
                        i = getExtraTextX() + am.M(12.0f) + this.P6;
                        if (this.S5.D == 19) {
                            i -= Math.max(0, (am.M(14.0f) + (Math.max(this.Z7, this.b8) + i)) - am.q.x);
                        }
                    } else {
                        boolean z2 = this.E6;
                        int i5 = this.P6;
                        if (z2) {
                            M = am.M(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.J) {
                                f = 18.0f;
                            }
                            M = am.M(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = M + extraTextX;
                    }
                }
                int M3 = ((int) (i + this.xb.h0)) - am.M(1.33f);
                int i6 = this.q0;
                U3();
                mub l22 = getDelegate().l2();
                int M4 = am.M(10.0f) + M3;
                vd2 vd2Var = this.r0;
                if (vd2Var != null) {
                    i3 = vd2Var.o;
                }
                l22.b0(M4 - i3, am.M(22.0f) + i6);
            } else {
                getDelegate().l2().b0(this.n0, this.t0);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ca7 ca7Var;
        if (i == ru7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == ru7.n1) {
            setSpoilersSuppressed(true);
        } else if (i == ru7.G0) {
            TLRPC.User user = this.ya;
            if (user != null && user.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.S5);
            }
        } else if (i == ru7.n4) {
            invalidate();
        } else if (i == ru7.Z2 && (ca7Var = this.S5) != null) {
            TLRPC.MessageMedia messageMedia = ca7Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                A3(ca7Var, this.K, this.F, this.E, this.G, false);
            }
        }
    }

    @Override
    public final void e(Canvas canvas, float f) {
        if (this.Ld == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.Md.rewind();
        this.Md.addRoundRect(this.Ld, am.M(8.0f), am.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.Md);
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
        qxa qxaVar;
        int i3;
        int i4;
        aa7 aa7Var;
        aa7 aa7Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        x97 x97Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.S5.A2() && (x97Var = this.K) != null && !x97Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof td2) {
                        td2 td2Var = (td2) childAt;
                        x97 currentMessagesGroup = td2Var.getCurrentMessagesGroup();
                        u97 currentPosition = td2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.K.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && td2Var != this) {
                                motionEvent.offsetLocation(getLeft() - td2Var.getLeft(), getTop() - td2Var.getTop());
                                boolean e0 = td2Var.e0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - td2Var.getLeft()), -(getTop() - td2Var.getTop()));
                                return e0;
                            }
                        }
                    }
                }
            }
            if (!this.R5) {
                int x = (int) motionEvent.getX();
                int R1 = (int) R1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                ae2 ae2Var = this.xb;
                if (actionMasked == 0) {
                    int i11 = this.n0;
                    if (x >= i11 && R1 >= (i7 = this.t0)) {
                        ca7 ca7Var = this.S5;
                        if (x <= i11 + ca7Var.v2 && R1 <= ca7Var.Y5(ae2Var) + i7) {
                            ArrayList arrayList = this.S5.B2;
                            for (int i12 = 0; i12 < arrayList.size() && ((z97) arrayList.get(i12)).r(this.S5.B2, ae2Var) <= R1; i12++) {
                                z97 z97Var = (z97) arrayList.get(i12);
                                if (z97Var.n()) {
                                    i8 = (int) this.S5.x2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = z97Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    qxa qxaVar2 = (qxa) obj;
                                    boolean z2 = z;
                                    if (qxaVar2.getBounds().contains((x - this.n0) + i8, (int) ((R1 - this.t0) - z97Var.r(this.S5.B2, ae2Var)))) {
                                        this.Q5 = qxaVar2;
                                        return z2;
                                    }
                                    z = z2;
                                }
                            }
                        }
                    }
                    boolean z3 = z;
                    if (this.o3 != null) {
                        float f = x;
                        float f2 = this.u3;
                        if (f >= f2) {
                            float f3 = R1;
                            float f4 = this.v3;
                            if (f3 >= f4 && f <= f2 + aa7Var.c && f3 <= f4 + aa7Var.c(ae2Var)) {
                                ArrayList arrayList3 = this.o3.f;
                                for (int i14 = 0; i14 < arrayList3.size() && ((z97) arrayList3.get(i14)).r(this.o3.f, ae2Var) <= f3; i14++) {
                                    z97 z97Var2 = (z97) arrayList3.get(i14);
                                    if (z97Var2.n()) {
                                        i6 = (int) this.o3.e;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = z97Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        qxa qxaVar3 = (qxa) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (qxaVar3.getBounds().contains((int) ((f - this.u3) + i6), (int) ((f3 - this.v3) - z97Var2.r(this.o3.f, ae2Var)))) {
                                            this.Q5 = qxaVar3;
                                            return z3;
                                        }
                                        arrayList3 = arrayList5;
                                        f = f5;
                                    }
                                }
                            }
                        }
                    }
                    if (this.s3 != null) {
                        float f6 = x;
                        float f7 = this.w5;
                        if (f6 >= f7) {
                            float f8 = R1;
                            float f9 = this.x5;
                            if (f8 > f9 && f6 <= f7 + aa7Var2.c && f8 <= f9 + aa7Var2.c(ae2Var)) {
                                ArrayList arrayList6 = this.s3.f;
                                for (int i16 = 0; i16 < arrayList6.size() && ((z97) arrayList6.get(i16)).r(this.s3.f, ae2Var) <= f8; i16++) {
                                    z97 z97Var3 = (z97) arrayList6.get(i16);
                                    if (z97Var3.n()) {
                                        i5 = (int) this.s3.e;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = z97Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        qxa qxaVar4 = (qxa) obj3;
                                        if (qxaVar4.getBounds().contains((int) ((f6 - this.w5) + i5), (int) ((f8 - this.x5) - z97Var3.r(this.s3.f, ae2Var)))) {
                                            this.Q5 = qxaVar4;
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
                } else if (actionMasked == 1 && this.Q5 != null) {
                    playSoundEffect(0);
                    this.kc.rewind();
                    aa7 aa7Var3 = this.s3;
                    if (aa7Var3 != null) {
                        ArrayList arrayList8 = aa7Var3.f;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            z97 z97Var4 = (z97) obj4;
                            ArrayList arrayList9 = z97Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((qxa) obj5).getBounds();
                                this.kc.addRect(bounds.left, z97Var4.r(this.s3.f, ae2Var) + bounds.top, bounds.right, z97Var4.r(this.s3.f, ae2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    aa7 aa7Var4 = this.o3;
                    if (aa7Var4 != null) {
                        ArrayList arrayList10 = aa7Var4.f;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            z97 z97Var5 = (z97) obj6;
                            ArrayList arrayList11 = z97Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((qxa) obj7).getBounds();
                                this.kc.addRect(bounds2.left, z97Var5.r(this.o3.f, ae2Var) + bounds2.top, bounds2.right, z97Var5.r(this.o3.f, ae2Var) + bounds2.bottom, Path.Direction.CW);
                            }
                        }
                    } else {
                        ArrayList arrayList12 = this.S5.B2;
                        if (arrayList12 != null) {
                            int size8 = arrayList12.size();
                            int i22 = 0;
                            while (i22 < size8) {
                                Object obj8 = arrayList12.get(i22);
                                i22++;
                                z97 z97Var6 = (z97) obj8;
                                ArrayList arrayList13 = z97Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((qxa) obj9).getBounds();
                                    this.kc.addRect(bounds3.left, z97Var6.r(this.S5.B2, ae2Var) + bounds3.top, bounds3.right, z97Var6.r(this.S5.B2, ae2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.kc;
                    RectF rectF = this.e4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.R5 = true;
                    this.Q5.q = new dd2(this, (byte) 9);
                    aa7 aa7Var5 = this.s3;
                    if (aa7Var5 != null) {
                        ArrayList arrayList14 = aa7Var5.f;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            z97 z97Var7 = (z97) obj10;
                            if (z97Var7.n()) {
                                i4 = (int) this.s3.e;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = z97Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((qxa) obj11).j((x - this.w5) + i4, (R1 - z97Var7.r(this.s3.f, ae2Var)) - this.x5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    aa7 aa7Var6 = this.o3;
                    if (aa7Var6 != null) {
                        ArrayList arrayList16 = aa7Var6.f;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            z97 z97Var8 = (z97) obj12;
                            if (z97Var8.n()) {
                                i3 = (int) this.o3.e;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = z97Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((qxa) obj13).j((x - this.u3) + i3, (R1 - z97Var8.r(this.o3.f, ae2Var)) - this.v3, sqrt, false);
                                x = x;
                            }
                        }
                    } else {
                        ArrayList arrayList18 = this.S5.B2;
                        if (arrayList18 != null) {
                            int size14 = arrayList18.size();
                            int i28 = 0;
                            while (i28 < size14) {
                                Object obj14 = arrayList18.get(i28);
                                i28++;
                                z97 z97Var9 = (z97) obj14;
                                if (z97Var9.n()) {
                                    i2 = (int) this.S5.x2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = z97Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((qxa) obj15).j((x - this.n0) + i2, (R1 - z97Var9.r(this.S5.B2, ae2Var)) - this.t0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof ye9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof td2) {
                                td2 td2Var2 = (td2) childAt2;
                                ArrayList arrayList20 = td2Var2.ic;
                                if (td2Var2.getMessageObject() != null && td2Var2.getMessageObject().O1() == getMessageObject().f1() && !arrayList20.isEmpty()) {
                                    ((qxa) arrayList20.get(0)).q = new bc2(this, td2Var2, (byte) 7);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((qxa) obj16).j(qxaVar.getBounds().centerX(), qxaVar.getBounds().centerY(), sqrt, false);
                                    }
                                }
                            }
                        }
                    }
                    this.Q5 = null;
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final void e1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.e1(android.graphics.Canvas):void");
    }

    public Paint e2(String str) {
        Paint paint;
        ewb ewbVar = this.fc;
        if (ewbVar != null) {
            paint = ewbVar.e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return jwb.U0(str);
    }

    public final xb6 e3() {
        xb6 xb6Var;
        ArrayList arrayList = this.y4;
        if (!arrayList.isEmpty()) {
            xb6Var = (xb6) arrayList.get(0);
            arrayList.remove(0);
        } else {
            xb6Var = new xb6(true);
        }
        xb6Var.reset();
        this.z4.add(xb6Var);
        return xb6Var;
    }

    public final void e4(int i, int i2) {
        ArrayList arrayList;
        aa7 aa7Var = this.o3;
        ae2 ae2Var = this.xb;
        if (aa7Var != null && (arrayList = aa7Var.f) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                z97 z97Var = (z97) obj;
                ArrayList arrayList2 = z97Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((qxa) obj2).i((i - z97Var.r(this.o3.f, ae2Var)) - this.u3, getWidth(), (i2 - z97Var.r(this.o3.f, ae2Var)) - this.v3);
                }
            }
        }
        StaticLayout staticLayout = this.T7;
        if (staticLayout != null) {
            float height = (-this.X7) - staticLayout.getHeight();
            ArrayList arrayList3 = this.ic;
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                ((qxa) obj3).i(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            ArrayList arrayList4 = getMessageObject().B2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                z97 z97Var2 = (z97) obj4;
                ArrayList arrayList5 = z97Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((qxa) obj5).i((i - z97Var2.r(getMessageObject().B2, ae2Var)) - this.t0, getWidth(), (i2 - z97Var2.r(getMessageObject().B2, ae2Var)) - this.t0);
                }
            }
        }
    }

    @Override
    public final void f(float f) {
        ca7 ca7Var = this.S5;
        if (ca7Var == null) {
            return;
        }
        ca7Var.b0 = f;
        MediaController.y().g0(this.S5, f);
        Y3();
    }

    public final boolean f0(MotionEvent motionEvent) {
        int[] spokenWords = getSpokenWords();
        if (spokenWords != null && this.o3 != null && !this.m1 && !O3()) {
            float x = motionEvent.getX();
            float R1 = R1(motionEvent);
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        this.uc = -1;
                        return false;
                    }
                    if (this.uc >= 0) {
                        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                        if (Math.abs(x - this.vc) > scaledTouchSlop || Math.abs(R1 - this.wc) > scaledTouchSlop) {
                            this.uc = -1;
                            return false;
                        }
                        return true;
                    }
                    return false;
                }
                int i = this.uc;
                if (i >= 0) {
                    this.uc = -1;
                    if (K1(spokenWords, x, R1) == i) {
                        playSoundEffect(0);
                        ca7 ca7Var = this.S5;
                        if (ca7Var != null) {
                            long j = spokenWords[i + 2];
                            MediaController y = MediaController.y();
                            if (y.I(ca7Var)) {
                                y.h0(ca7Var, j);
                            } else if (this.Q3 == 0) {
                                long j2 = ca7Var.f0;
                                if (j2 <= 0) {
                                    j2 = (long) (ca7Var.M0() * 1000.0d);
                                }
                                if (j2 > 0) {
                                    ca7Var.c0 = Utilities.l(((float) j) / ((float) j2));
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
            int K1 = K1(spokenWords, x, R1);
            this.uc = K1;
            this.vc = x;
            this.wc = R1;
            if (K1 < 0) {
                return false;
            }
            return true;
        }
        this.uc = -1;
        return false;
    }

    public final void f1(Canvas canvas, float f) {
        if (!this.S5.r4() && !this.S5.G4() && !this.Q1 && !this.S1 && !this.T1) {
            return;
        }
        H1().a(canvas, f);
    }

    public final float f2(float f) {
        float f2;
        float f3;
        if (z2() && this.O9 != null) {
            return getCompactNameTimeY();
        }
        if (K3() && this.L1 != 7) {
            return ((getPhotoBottom() + this.v0) - am.M(7.3f)) - this.O9.getHeight();
        }
        int i = this.g7;
        if (!this.F && !this.E) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - am.M(f2)) - this.O9.getHeight()) + f;
        boolean z = this.Nb;
        ae2 ae2Var = this.xb;
        if (z && !w2()) {
            if (this.J) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.N.i(ae2Var.L1) + am.M(f3));
        }
        x97 x97Var = this.K;
        if (x97Var != null) {
            w97 w97Var = x97Var.m;
            float f4 = M + w97Var.h;
            if (w97Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (ae2Var.j0 - ae2Var.k0) + M;
    }

    public final b97 f3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        b97 b97Var = (b97) d2(str);
        ca7 ca7Var = this.S5;
        if (ca7Var != null && ca7Var.P3() && T2()) {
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
            ewb ewbVar = this.fc;
            int i5 = bad.c[0];
            if (ewbVar != null) {
                i2 = ewbVar.l(i5);
            } else {
                i2 = jwb.jm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (ewbVar != null) {
                    o = ewbVar.b();
                } else {
                    o = jwb.I.o();
                }
                int b = bad.b(ewbVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int v = jwb.v(i3, b);
                if (r1 != 0) {
                    v = jwb.v(v, jwb.w0(jwb.Sc, ewbVar));
                }
                valueOf = Integer.valueOf(v);
            }
            if (valueOf != null) {
                b97[] b97VarArr = this.rc;
                if (b97VarArr == null) {
                    b97VarArr = new b97[4];
                    this.rc = b97VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (b97VarArr[i6] == null) {
                    b97VarArr[i6] = new b97(i, true, r1, this.fc);
                }
                b97 b97Var2 = this.rc[i6];
                b97Var2.w = valueOf;
                return b97Var2;
            }
        }
        return b97Var;
    }

    public void f4() {
        int i;
        ca7 ca7Var = this.S5;
        if (ca7Var == null) {
            return;
        }
        float f = this.Id + this.Jd;
        if (!ca7Var.P3() || this.S5.D2) {
            f += this.q1;
        }
        if (w2()) {
            f += getCompactSideMenuShift();
        } else if (this.Z6 && !this.S5.P3() && this.L != null) {
            if (d3()) {
                i = 48;
            } else {
                i = 0;
            }
            f += am.M(71 - i) * this.b7;
        }
        setTranslationX(f);
    }

    @Override
    public final void g(float f) {
        ca7 ca7Var = this.S5;
        if (ca7Var == null) {
            return;
        }
        ca7Var.b0 = f;
        ca7Var.i0 = (int) (ca7Var.M0() * f);
        Y3();
    }

    public final void g0() {
        byte b;
        ca7 ca7Var = this.S5;
        if (ca7Var != null) {
            TLRPC.MessageMedia o1 = ca7.o1(ca7Var.k);
            if ((o1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) o1).game_outcome != null && !this.Q) {
                Drawable t = this.T0.t();
                if (t instanceof y99) {
                    y99 y99Var = (y99) t;
                    if ((y99Var.n0 != null || y99Var.Z0) && !this.Q && (b = y99Var.K) != 1 && b == 2) {
                        if (!y99Var.Y0) {
                            float p = y99Var.p();
                            if (y99Var.V0 != null) {
                                p = y99Var.b0 / y99Var.b1;
                            }
                            if (p <= 0.95f) {
                                return;
                            }
                        }
                        this.Q = true;
                        nd2 nd2Var = this.hb;
                        if (nd2Var != null) {
                            nd2Var.p1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void g1(float r45, float r46, android.graphics.Canvas r47, java.util.ArrayList r48, float r49, boolean r50, float r51, boolean r52, boolean r53, boolean r54, boolean r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.g1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final int g2(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.S4;
            if (i2 < arrayList.size()) {
                TLRPC.TodoItem todoItem = ((sd2) arrayList.get(i2)).t;
                if (todoItem != null && todoItem.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void g3() {
        ca7 ca7Var = this.S5;
        if (ca7Var != null && ca7Var.B2 != null) {
            for (int i = 0; i < this.S5.B2.size(); i++) {
                z97 z97Var = (z97) this.S5.B2.get(i);
                pg0 pg0Var = z97Var.T;
                if (pg0Var != null) {
                    pg0Var.setCallback(this);
                    z97Var.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.o3 != null) {
            for (int i2 = 0; i2 < this.o3.f.size(); i2++) {
                z97 z97Var2 = (z97) this.o3.f.get(i2);
                pg0 pg0Var2 = z97Var2.T;
                if (pg0Var2 != null) {
                    pg0Var2.setCallback(this);
                    z97Var2.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (w2()) {
            invalidate();
        }
    }

    public final void g4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.g4():void");
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return new ad2(this);
    }

    public int getAdditionalPaddingHeight() {
        return this.Wc;
    }

    public CharSequence getAdminAccessibilityText() {
        StaticLayout staticLayout = this.o9;
        if (staticLayout == null || TextUtils.isEmpty(staticLayout.getText())) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.o9.getText());
        un0[] un0VarArr = (un0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), un0.class);
        for (int length = un0VarArr.length - 1; length >= 0; length--) {
            int spanStart = spannableStringBuilder.getSpanStart(un0VarArr[length]);
            int spanEnd = spannableStringBuilder.getSpanEnd(un0VarArr[length]);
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
        if (this.vb) {
            return this.wb;
        }
        return super.getAlpha();
    }

    public defpackage.an[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.getAnimatedEmojiSpans():an[]");
    }

    public float getAnimationOffsetX() {
        return this.Jd;
    }

    public ImageReceiver getAvatarImage() {
        if (this.I6) {
            return this.C7;
        }
        return null;
    }

    public t87 getBackgroundDrawable() {
        return this.ib;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        u97 u97Var = this.L;
        int i2 = 0;
        if (u97Var != null) {
            int i3 = 4;
            if ((u97Var.l & 4) == 0) {
                i = am.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.L.l & 8) == 0) {
                ca7 ca7Var = this.S5;
                if (ca7Var != null && ca7Var.P3()) {
                    i3 = 3;
                }
                i += am.M(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.J;
        if (!z || !this.I) {
            if (z) {
                i2 = am.M(1.0f);
            } else {
                i2 = am.M(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.g7) - i2) + i;
        if (!this.E6) {
            if (this.I) {
                backgroundDrawableTop += am.M(1.0f);
            }
            if (this.J) {
                return am.M(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        ca7 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.P3()) {
            boolean z = this.Nb;
            int i3 = this.f7 - this.d7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * am.M(9.0f)));
            }
            if (this.E6) {
                i2 = am.M(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.Nb) {
            if (!Q2()) {
                if ((this.h6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || ca7.B0(messageObject.k) == 489000)) && this.I6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = am.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * am.M(6.0f)));
        } else {
            if (!Q2()) {
                if ((this.h6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || ca7.B0(messageObject.k) == 489000)) && this.I6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int M = am.M(f2);
            if (!this.E6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + am.M(f) + M;
        }
        x97 x97Var = this.K;
        if (x97Var != null && !x97Var.i && (i = this.L.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.Nb) {
            if (this.J) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * am.M(6.0f)));
            }
        } else if (!this.E6 && this.J) {
            return am.M(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int M;
        int i;
        int backgroundDrawableLeft;
        ca7 ca7Var;
        ca7 ca7Var2;
        int i2 = this.d7;
        if (this.Nb) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * am.M(3.0f)));
            if (this.J && (ca7Var2 = this.S5) != null && ca7Var2.P3()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * am.M(6.0f)));
            }
            if (this.J && ((ca7Var = this.S5) == null || !ca7Var.P3())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * am.M(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.E6) {
                M = 0;
            } else {
                M = am.M(3.0f);
            }
            i = i2 - M;
            if (!this.E6 && this.J) {
                i -= am.M(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        u97 u97Var = this.L;
        int i2 = 0;
        if (u97Var != null && (u97Var.l & 4) == 0) {
            i = 0 - am.M(3.0f);
        } else {
            i = 0;
        }
        if (!this.I) {
            i2 = am.M(1.0f);
        }
        int i3 = i + i2;
        if (!this.E6 && this.I) {
            return i3 - am.M(1.0f);
        }
        return i3;
    }

    public int getBackgroundHeight() {
        return this.rb;
    }

    public ImageReceiver getBlurredPhotoImage() {
        return this.U0;
    }

    public int getBottomActionPadding() {
        ae2 ae2Var = this.xb;
        if (ae2Var.C1) {
            return am.X1(ae2Var.L1, ae2Var.B1, this.d0);
        }
        return this.d0;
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
        ca7 ca7Var = this.S5;
        if (ca7Var != null && ca7Var.P3()) {
            z = true;
        } else {
            z = false;
        }
        if (d3()) {
            if (this.L != null) {
                f2 = 73.0f;
            } else {
                ca7 ca7Var2 = this.S5;
                if (ca7Var2 != null && ca7Var2.j2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = am.M(f2);
        } else {
            i = 0;
        }
        if (z && (V(this.S5) || this.K4)) {
            i2 = am.M(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.K5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            ca7 ca7Var3 = this.S5;
            if (ca7Var3 != null && ca7Var3.P3()) {
                M = (getMeasuredWidth() - widthForButtons) - am.M(10.0f);
            } else {
                int i4 = this.P6;
                if (!this.E6 && !this.J) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i4 + am.M(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((fq0) arrayList.get(i6)).c * widthForButtons)) + M);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.S != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.S.j()) - am.M(18.0f))) / 2);
        }
        if (this.e0 != null) {
            backgroundDrawableLeft = Math.min(this.c7 - ((int) getCompactSideMenuShift()), backgroundDrawableLeft);
        }
        return Math.max(0, backgroundDrawableLeft);
    }

    @Override
    public int getBoundsRight() {
        int i;
        float f;
        int M;
        ca7 ca7Var = this.S5;
        if (ca7Var != null && !ca7Var.P3() && (V(this.S5) || this.K4)) {
            i = am.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.K5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            ca7 ca7Var2 = this.S5;
            if (ca7Var2 != null && ca7Var2.P3()) {
                M = (getMeasuredWidth() - getWidthForButtons()) - am.M(10.0f);
            } else {
                int i2 = this.P6;
                if (!this.E6 && !this.J) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i2 + am.M(f);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                fq0 fq0Var = (fq0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (fq0Var.c * f2)) + M + ((int) (fq0Var.e * f2)));
            }
            backgroundDrawableRight = Math.max(backgroundDrawableRight, i3);
        }
        if (this.S != null) {
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.S.j() + getParentWidth()) + am.M(18.0f))) / 2);
        }
        if (this.e0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public aa7 getCaptionLayout() {
        return this.o3;
    }

    public float getCaptionX() {
        ae2 ae2Var = this.xb;
        if (ae2Var.x0) {
            if (ae2Var.D0) {
                this.u3 += ae2Var.h0;
            } else if (ae2Var.t0) {
                float f = this.u3;
                float f2 = ae2Var.L1;
                this.u3 = ah4.A(1.0f, f2, ae2Var.r0, f * f2);
            } else if (!ca7.R4(this.S5.k) || !TextUtils.isEmpty(this.S5.z)) {
                this.u3 += ae2Var.h0;
            }
        }
        return this.u3;
    }

    public float getCaptionY() {
        float f = this.v3;
        ae2 ae2Var = this.xb;
        if (ae2Var.x0) {
            if (ae2Var.D0) {
                return f - getTranslationY();
            }
            if (ae2Var.t0) {
                float f2 = ae2Var.L1;
                return ah4.A(1.0f, f2, ae2Var.s0, f * f2);
            }
        }
        return f;
    }

    @Override
    public float getCheckBoxTranslation() {
        return this.q1;
    }

    public int getChecksX() {
        float f;
        int i = this.f7;
        if (uma.T0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - am.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean R5 = this.S5.R5();
        float f = this.N9;
        if (R5) {
            intrinsicHeight = d2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = jwb.F3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (am.R1()) {
            parentWidth = am.R0();
        } else {
            parentWidth = getParentWidth();
        }
        return (parentWidth - am.M(32.0f)) - getCompactSideMenuWidth();
    }

    public int getCompactLeft() {
        return am.M(16.0f);
    }

    public int getCompactRight() {
        return (getMeasuredWidth() - am.M(16.0f)) - getCompactSideMenuWidth();
    }

    public int getCurrentBackgroundLeft() {
        b97 b97Var = this.N6;
        if (b97Var == null) {
            return 0;
        }
        int i = b97Var.getBounds().left;
        if (!this.S5.P3() && this.xb.A0 != 1.0f) {
            boolean z = this.Nb;
            if ((z || !this.E6) && !this.J) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * am.M(6.0f)));
                }
                return i - am.M(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        b97 b97Var = this.N6;
        if (b97Var == null) {
            return getWidth();
        }
        int i = b97Var.getBounds().right;
        if (this.S5.P3() && this.xb.A0 != 1.0f && (((z = this.Nb) || !this.E6) && !this.J)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * am.M(6.0f)) + i);
            }
            return am.M(6.0f) + i;
        }
        return i;
    }

    public TLRPC.Chat getCurrentChat() {
        return this.za;
    }

    public x97 getCurrentMessagesGroup() {
        return this.K;
    }

    public u97 getCurrentPosition() {
        return this.L;
    }

    public TLRPC.User getCurrentUser() {
        return this.ya;
    }

    public nd2 getDelegate() {
        return this.hb;
    }

    @Override
    public float getDeltaBottom() {
        return this.xb.j0;
    }

    public float getDeltaLeft() {
        return this.xb.h0;
    }

    public float getDeltaRight() {
        return this.xb.i0;
    }

    public float getDeltaTop() {
        return this.xb.k0;
    }

    public float getDescriptionLayoutX() {
        int M;
        int extraTextX;
        float f;
        float M2;
        int i;
        int M3;
        int i2;
        boolean z = this.S1;
        float f2 = 0.0f;
        ae2 ae2Var = this.xb;
        if (z) {
            Typeface typeface = am.a;
            M2 = this.o0 - am.M(10.0f);
        } else {
            if (this.T1) {
                Typeface typeface2 = am.a;
                i = this.o0;
                M3 = am.M(1.0f);
            } else if (this.S5.r4()) {
                Typeface typeface3 = am.a;
                i = this.o0;
                M3 = am.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.S5.P3()) {
                    f = getExtraTextX() + am.M(12.0f) + this.P6;
                    if (this.S5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.Z7, this.b8) + f) + am.M(14.0f)) - am.q.x);
                    }
                } else {
                    boolean z2 = this.E6;
                    int i3 = this.P6;
                    if (z2) {
                        M = am.M(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.J) {
                            f3 = 18.0f;
                        }
                        M = am.M(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + M;
                }
                M2 = (f + ae2Var.h0) - am.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (ae2Var != null) {
            f2 = ae2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.S5.P3() && !this.E6 && !this.J) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int M4 = (int) (((f4 - am.M(10 + i2)) - getExtraTextX()) - M2);
        float M5 = M2 + am.M(10.0f);
        if (Math.abs(this.b2) > 1) {
            i4 = ((M4 - am.M(20.0f)) - this.a2) - this.b2;
        }
        return M5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.X1;
        ae2 ae2Var = this.xb;
        if (!ae2Var.s2) {
            f = (-ae2Var.k0) + ae2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.o2;
    }

    public TLRPC.TL_availableEffect getEffect() {
        ca7 ca7Var;
        u97 u97Var = this.L;
        if ((u97Var == null || u97Var.h) && (ca7Var = this.S5) != null) {
            return ca7Var.N0();
        }
        return null;
    }

    public aa7 getExplanationLayout() {
        return this.s3;
    }

    public float getExplanationX() {
        return this.w5;
    }

    public float getExplanationY() {
        return this.x5;
    }

    public int getExtraInsetHeight() {
        int i;
        int i2 = this.y3;
        boolean j2 = j2();
        tc9 tc9Var = this.N;
        if (j2) {
            if (tc9Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += am.M(i + 2) + this.r0.r;
        }
        if (this.z7) {
            i2 += getCommentButtonHeight();
        }
        if (!tc9Var.p) {
            this.S5.getClass();
            return i2 + tc9Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = uma.T0;
        if (i >= 15) {
            return am.M(2.0f);
        }
        if (i >= 11) {
            return am.M(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!w2()) {
            if (!this.S5.P3() && ((!this.E6 || this.o3 != null) && (i = uma.T0) > 11)) {
                return am.M((i - 11) / 1.5f);
            }
            if (!this.S5.P3() && this.Ob && this.I6 && this.S5.D == 5) {
                return (int) ((am.e3(this.Z6, x2()) - am.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        vd2 vd2Var = this.r0;
        if (vd2Var != null) {
            return vd2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        ca7 ca7Var = this.S5;
        if (ca7Var != null) {
            int i = ca7Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.g4;
                if (photoSize != null) {
                    return gf4.s(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.L1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return gf4.s(null, this.M1);
                }
                TLRPC.PhotoSize photoSize2 = this.g4;
                if (photoSize2 != null) {
                    return gf4.s(null, photoSize2);
                }
            } else if (!ca7Var.E0) {
                if (ca7Var.y0 && !TextUtils.isEmpty(ca7Var.k.attachPath)) {
                    return this.S5.k.attachPath;
                }
                if (!this.S5.n4() || (b = this.L1) == 3 || b == 5) {
                    return this.S5.T0();
                }
            }
        }
        return null;
    }

    public int getForwardNameCenterX() {
        TLRPC.User user = this.ya;
        if (user != null && user.id == 0) {
            return (int) this.C7.r();
        }
        return (int) (this.I9 + this.I1);
    }

    public float getHighlightAlpha() {
        return T1(false);
    }

    public int getIconForCurrentState() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.getIconForCurrentState():int");
    }

    public float getLastTouchX() {
        return this.g1;
    }

    public float getLastTouchY() {
        return this.h1;
    }

    public int getLayoutHeight() {
        return this.g7;
    }

    public int getMaxNameWidth() {
        int min;
        int M;
        int i;
        int M2;
        ca7 ca7Var;
        ca7 ca7Var2;
        int i2;
        int i3;
        float f;
        int M3;
        int parentWidth;
        u97 u97Var;
        if (w2() && this.K == null) {
            return getCompactContentWidth();
        }
        byte b = this.L1;
        if (b != 6 && b != 8 && (i2 = (ca7Var2 = this.S5).D) != 5) {
            x97 x97Var = this.K;
            int i4 = 0;
            if (x97Var != null && !x97Var.i) {
                if (am.R1()) {
                    parentWidth = am.R0();
                } else {
                    parentWidth = getParentWidth();
                }
                i3 = 0;
                for (int i5 = 0; i5 < this.K.e.size(); i5++) {
                    if (((u97) this.K.e.get(i5)).c != 0) {
                        break;
                    }
                    i3 = (int) (Math.ceil(((u97Var.e + u97Var.j) / 1000.0f) * parentWidth) + i3);
                }
                if (this.Z6) {
                    i4 = 71;
                } else if (d3()) {
                    i4 = 48;
                }
                M3 = am.M(i4 + 31);
            } else if (i2 == 19) {
                int i6 = ca7Var2.v2;
                int M4 = am.q.x - am.M(52.0f);
                if (this.I6) {
                    i4 = am.M(48.0f);
                }
                return Math.max(i6, (int) ((M4 - i4) * 0.5f));
            } else {
                i3 = this.d7;
                if (ca7Var2.n2 && ca7Var2.P3() && V(this.S5)) {
                    i3 -= am.M(25.0f);
                }
                if (this.E6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                M3 = am.M(f);
            }
            return i3 - M3;
        }
        float f2 = 0.0f;
        if (am.R1()) {
            min = am.R0();
            if (this.Z6) {
                f2 = 71.0f;
            } else if (d3()) {
                f2 = 42.0f;
            }
            M = am.M(f2);
        } else {
            min = Math.min(getParentWidth(), am.q.y);
            if (this.Z6) {
                f2 = 71.0f;
            } else if (d3()) {
                f2 = 42.0f;
            }
            M = am.M(f2);
        }
        int i7 = min - M;
        ca7 ca7Var3 = this.S5;
        if (ca7Var3 != null && ca7Var3.n2 && ca7Var3.P3() && V(this.S5)) {
            i7 -= am.M(25.0f);
        }
        if (this.Ob && ((ca7Var = this.S5) == null || !ca7Var.T4())) {
            i = i7 - (this.d7 - (am.e3(this.Z6, x2()) - am.u));
            M2 = am.M(57.0f);
        } else if (this.Z6 && (this.S5.D == 5 || this.L1 == 6)) {
            return this.d7 - am.M(57.0f);
        } else {
            i = i7 - this.d7;
            M2 = am.M(57.0f);
        }
        return i - M2;
    }

    public int getMediaOffsetY() {
        ae2 ae2Var = this.xb;
        if (ae2Var.a2) {
            return am.X1(ae2Var.L1, ae2Var.Z1, this.W1);
        }
        return this.W1;
    }

    @Override
    public ca7 getMessageObject() {
        ca7 ca7Var = this.T5;
        if (ca7Var != null) {
            return ca7Var;
        }
        return this.S5;
    }

    public int getMiniIconForCurrentState() {
        int i = this.Z3;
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
        float f = this.v9 + this.u9;
        int i2 = this.T6;
        if (i2 > 0) {
            i = i2 - am.M(32.0f);
        } else {
            i = this.k9;
        }
        return (int) (f + i + am.M(2.0f) + (am.M(20.0f) / 2));
    }

    public int getNameStatusY() {
        int height;
        float f = this.w9;
        StaticLayout staticLayout = this.j9;
        if (staticLayout == null) {
            height = 0;
        } else {
            height = staticLayout.getHeight();
        }
        return (int) (f + (height / 2));
    }

    public int getNoSoundIconCenterX() {
        return this.H1;
    }

    @Override
    public int getObserverTag() {
        return this.b6;
    }

    public float getPaddingTopAnimated() {
        return getTopicSeparatorTopPadding() + this.V + this.h0;
    }

    public int getParentWidth() {
        int i;
        ca7 ca7Var = this.S5;
        if (ca7Var == null) {
            ca7Var = this.T5;
        }
        if (ca7Var != null && ca7Var.t1 && (i = this.K0) > 0) {
            return i;
        }
        return am.q.x;
    }

    public float getPhotoBottom() {
        if (i4()) {
            float f = this.qc;
            if (f > 0.0f) {
                return f;
            }
            return this.g7 - am.M(5.0f);
        }
        si5 si5Var = this.Z5;
        if (si5Var != null) {
            return si5Var.e + si5Var.h;
        }
        return this.T0.x();
    }

    public ImageReceiver getPhotoImage() {
        return this.T0;
    }

    public ArrayList<sd2> getPollButtons() {
        return this.S4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().P3()) {
            return (am.M(3.0f) + this.f7) - this.d7;
        }
        if (this.a7) {
            return am.M(82.0f);
        }
        if (d3()) {
            return am.M(59.0f);
        }
        return am.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.d7) - am.M(15.0f);
    }

    public ca7 getPrimaryMessageObject() {
        ca7 ca7Var;
        ca7 ca7Var2 = this.S5;
        if (ca7Var2 != null && this.K != null && ca7Var2.A2()) {
            ca7Var = this.K.c();
        } else {
            ca7Var = null;
        }
        if (ca7Var != null) {
            return ca7Var;
        }
        return this.S5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.P0;
    }

    public tc9 getReactionsLayout() {
        return this.N;
    }

    public int getRepliesCount() {
        x97 x97Var = this.K;
        if (x97Var != null && !x97Var.d.isEmpty()) {
            return ((ca7) this.K.d.get(0)).N1();
        }
        return this.S5.N1();
    }

    public ewb getResourcesProvider() {
        return this.fc;
    }

    public RectF getScrimBlockBounds() {
        return this.Ld;
    }

    public o6a getSeekBarWaveform() {
        return this.G4;
    }

    public float getSideButtonStartX() {
        return this.f9;
    }

    public float getSideButtonStartY() {
        return this.g9;
    }

    @Override
    public float getSlidingOffsetX() {
        return this.Id;
    }

    public long getStarsPrice() {
        TLRPC.Message message;
        long j;
        TLRPC.Message message2;
        x97 x97Var = this.K;
        if (x97Var != null) {
            ArrayList arrayList = x97Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ca7 ca7Var = (ca7) obj;
                if (ca7Var != null && (message2 = ca7Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        ca7 ca7Var2 = this.S5;
        if (ca7Var2 == null || (message = ca7Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        ae2 ae2Var = this.xb;
        if (ae2Var.z1) {
            return am.X1(ae2Var.L1, ae2Var.y1, this.V);
        }
        return this.V;
    }

    public TLRPC.Document getStreamingMedia() {
        byte b = this.L1;
        if (b != 4 && b != 7 && b != 2) {
            return null;
        }
        return this.M1;
    }

    public int getTextX() {
        return this.n0;
    }

    public int getTextY() {
        return this.t0;
    }

    public float getTimeAlpha() {
        return this.m4;
    }

    public float getTimeX() {
        int i;
        ae2 ae2Var = this.xb;
        if (ae2Var.i1) {
            i = am.X1(ae2Var.L1, ae2Var.h1, this.R9);
        } else {
            i = this.R9;
        }
        return i;
    }

    public float getTimeY() {
        int i;
        int i2 = 0;
        if (K3()) {
            if (this.z7) {
                i2 = w2() ? getCommentButtonHeight() : am.M(41.3f);
            }
        } else if (this.S5.r4()) {
            i = -am.M(48.0f);
            if (this.e7) {
                i -= am.M(4.0f);
            }
            return f2(i);
        } else if (this.z7) {
            i2 = w2() ? getCommentButtonHeight() : am.M(43.0f);
        }
        i = -i2;
        return f2(i);
    }

    public int getTopMediaOffset() {
        ca7 ca7Var = this.S5;
        if (ca7Var != null && ca7Var.D == 14) {
            return this.W1 + this.jb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        ae2 ae2Var = this.xb;
        if (ae2Var.v1) {
            return am.X1(ae2Var.L1, ae2Var.u1, this.f0);
        }
        return this.f0;
    }

    public ae2 getTransitionParams() {
        return this.xb;
    }

    public float getVideoTranscriptionProgress() {
        ca7 ca7Var;
        ae2 ae2Var = this.xb;
        if (ae2Var != null && (ca7Var = this.S5) != null && ca7Var.h4()) {
            boolean z = ae2Var.m1;
            boolean z2 = this.K6;
            if (z) {
                float f = ae2Var.L1;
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
        return this.qb;
    }

    public float getVoiceHeaderTop() {
        return this.N3 - am.M(10.0f);
    }

    public int getWidthForButtons() {
        ae2 ae2Var = this.xb;
        if (ae2Var.O1) {
            return am.X1(ae2Var.L1, ae2Var.P1, this.M5);
        }
        return this.M5;
    }

    @Override
    public final void h(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.S5.H0 = j;
        A0(j, j2);
        if (this.y1) {
            this.Q0.o(true, min);
        } else {
            this.P0.o(true, min);
        }
        byte b = this.L1;
        if (b != 3 && b != 5) {
            if (this.Y3 != 0) {
                if (this.Z3 != 1) {
                    T3(false, false, false);
                }
            } else if (this.Q3 != 1) {
                T3(false, false, false);
            }
        } else if (this.Y3 != 0) {
            if (this.Z3 != 1) {
                T3(false, false, false);
            }
        } else if (this.Q3 != 4) {
            T3(false, false, false);
        }
    }

    public final boolean h0(MotionEvent motionEvent) {
        if (!this.u8 || this.y8 == null || this.Wa == null || this.hb == null) {
            return false;
        }
        float x = motionEvent.getX();
        float R1 = R1(motionEvent);
        int action = motionEvent.getAction();
        RectF rectF = this.cb;
        if (action == 0) {
            if (rectF.contains(x, R1)) {
                this.Wa.c(true);
                pg0 pg0Var = this.x8;
                if (pg0Var != null) {
                    pg0Var.setHotspot(x, R1);
                    this.x8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.Wa.i && !rectF.contains(x, R1)) {
                this.Wa.c(false);
                pg0 pg0Var2 = this.x8;
                if (pg0Var2 != null) {
                    pg0Var2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.Wa.i) {
                this.hb.F(this);
            }
            this.Wa.c(false);
            pg0 pg0Var3 = this.x8;
            if (pg0Var3 != null) {
                pg0Var3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.Wa.c(false);
            pg0 pg0Var4 = this.x8;
            if (pg0Var4 != null) {
                pg0Var4.setState(new int[0]);
            }
        }
        return this.Wa.i;
    }

    public final void h1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        ca7 ca7Var = this.S5;
        if (ca7Var != null && !ca7Var.r4()) {
            float f3 = this.t0;
            ae2 ae2Var = this.xb;
            if (ae2Var.m2) {
                float f4 = ae2Var.o2;
                float f5 = ae2Var.L1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (ae2Var.L1 != 1.0f && ae2Var.H0) {
                canvas.save();
                b97 b97Var = this.N6;
                if (b97Var != null) {
                    Rect bounds = b97Var.getBounds();
                    if (this.S5.P3() && !this.E6 && !this.F) {
                        canvas.clipRect(am.M(4.0f) + bounds.left, am.M(4.0f) + bounds.top, bounds.right - am.M(10.0f), bounds.bottom - am.M(4.0f));
                    } else {
                        canvas.clipRect(am.M(4.0f) + bounds.left, am.M(4.0f) + bounds.top, bounds.right - am.M(4.0f), bounds.bottom - am.M(4.0f));
                    }
                }
                ho7 ho7Var = this.Rc;
                if (ho7Var != null && ho7Var.h) {
                    ca7 ca7Var2 = this.S5;
                    g1(this.n0, f, canvas, ca7Var2.B2, ca7Var2.x2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    g1(this.n0, f, canvas, ae2Var.I0, ae2Var.O0, false, 1.0f - ae2Var.L1, true, false, false, false);
                    ca7 ca7Var3 = this.S5;
                    g1(this.n0, f, canvas, ca7Var3.B2, ca7Var3.x2, true, ae2Var.L1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = ae2Var.E1;
            if (z && this.N6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.u1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float A = ah4.A(1.0f, ae2Var.L1, this.S5.Y5(ae2Var) * i2, f3);
                    float f6 = ae2Var.o2;
                    if (this.u1) {
                        i3 = 1;
                    }
                    f2 = A;
                    f = f6 - ((this.S5.Y5(ae2Var) * i3) * ae2Var.L1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = am.P;
                rectF.set(this.N6.getBounds());
                if (this.S5.P3() && !this.E6 && !this.F) {
                    rectF.left += am.M(4.0f);
                    M = rectF.right - am.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += am.M(4.0f);
                    M = rectF.right - am.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = ae2Var.o2;
                canvas.clipRect(f7, f8, M, this.S5.Y5(ae2Var) + f8 + am.M(4.0f));
                ca7 ca7Var4 = this.S5;
                g1(this.n0, f, canvas, ca7Var4.B2, ca7Var4.x2, false, 1.0f - ae2Var.L1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.N6.getBounds());
                if (this.S5.P3() && !this.E6 && !this.F) {
                    rectF.left += am.M(4.0f);
                    M2 = rectF.right - am.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += am.M(4.0f);
                    M2 = rectF.right - am.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.t0, M2, am.M(4.0f) + this.S5.Y5(ae2Var) + i);
                ca7 ca7Var5 = this.S5;
                g1(this.n0, f2, canvas, ca7Var5.B2, ca7Var5.x2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            ca7 ca7Var6 = this.S5;
            g1(this.n0, f, canvas, ca7Var6.B2, ca7Var6.x2, true, 1.0f, true, false, false, false);
        }
    }

    public final boolean h2() {
        if (this.o3 != null) {
            return true;
        }
        return false;
    }

    public final void h3() {
        od2 od2Var = this.Dc;
        if (od2Var != null) {
            pg0 pg0Var = od2Var.k;
            if (pg0Var != null) {
                pg0Var.setState(StateSet.NOTHING);
            }
            this.Dc.e.c(false);
            this.Dc = null;
            invalidate();
        }
    }

    public final au9 h4() {
        if (this.S5 != null && T2()) {
            return (au9) this.S5.y2.g.get(0);
        }
        return null;
    }

    @Override
    public final boolean i() {
        x97 x97Var = this.K;
        if (x97Var != null && x97Var.i) {
            u97 u97Var = this.L;
            if (u97Var != null && (u97Var.l & 4) != 0) {
                return this.E;
            }
            return true;
        }
        return this.E;
    }

    public final boolean i0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.i0(android.view.MotionEvent):boolean");
    }

    public final void i1(android.graphics.Canvas r63, float r64) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.i1(android.graphics.Canvas, float):void");
    }

    public final boolean i2() {
        if (w2()) {
            ca7 ca7Var = this.S5;
            if (ca7Var.D != 27 && !ca7Var.r4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i3() {
        ud2 ud2Var = this.v2;
        if (ud2Var != null) {
            ud2Var.h = false;
        }
        e61 e61Var = this.Va;
        if (e61Var != null) {
            e61Var.c(false);
        }
        Drawable drawable = this.I2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        ud2 ud2Var2 = this.v2;
        if (ud2Var2 != null && ud2Var2.g != null) {
            for (int i = 0; i < this.v2.g.size(); i++) {
                pd2 pd2Var = (pd2) this.v2.g.get(i);
                e61 e61Var2 = pd2Var.f;
                if (e61Var2 != null) {
                    e61Var2.c(false);
                }
                pg0 pg0Var = pd2Var.g;
                if (pg0Var != null) {
                    pg0Var.setState(StateSet.NOTHING);
                }
            }
        }
    }

    public final boolean i4() {
        if (this.S5 != null && T2() && !w2()) {
            if ((TextUtils.isEmpty(this.S5.z) || this.v1) && this.N.p) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public void invalidate() {
        ca7 ca7Var;
        if (this.S5 != null) {
            Runnable runnable = this.Uc;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Vc;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate();
            if (!this.d6) {
                if (this.K != null) {
                    if (this.w4.a <= 0 && this.N.p && ((ca7Var = this.S5) == null || !ca7Var.t1)) {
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
        if (this.K != null) {
            u2();
        }
    }

    public final boolean j0(MotionEvent motionEvent) {
        mub l2;
        boolean z;
        boolean z2;
        int M;
        int i;
        vd2 vd2Var;
        int M2;
        int extraTextX;
        int i2;
        x97 x97Var;
        nd2 nd2Var = this.hb;
        if (nd2Var != null && (l2 = nd2Var.l2()) != null && (l2.a() || l2.d())) {
            ArrayList arrayList = this.S5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            us9 us9Var = this.S5.y2;
            if (us9Var != null && !us9Var.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || h2() || z2) && ((this.j1 || this.K != null) && (this.K == null || this.hb.J()))) {
                if (this.S5.A2() && (x97Var = this.K) != null && !x97Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof td2) {
                                td2 td2Var = (td2) childAt;
                                x97 currentMessagesGroup = td2Var.getCurrentMessagesGroup();
                                u97 currentPosition = td2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.K.a && (currentPosition.l & B()) != 0 && (currentPosition.l & 1) != 0) {
                                    l2.c = (int) td2Var.u3;
                                    l2.d = (int) td2Var.v3;
                                    l2.a0(td2Var);
                                    if (td2Var == this) {
                                        return l2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - td2Var.getLeft(), getTop() - td2Var.getTop());
                                    boolean L = l2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - td2Var.getLeft()), -(getTop() - td2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    ca7 ca7Var = this.S5;
                    if (ca7Var != null && !ca7Var.t1 && (vd2Var = this.r0) != null && vd2Var.g != null && R1(motionEvent) >= this.q0) {
                        l2.r0 = false;
                        l2.t0 = true;
                        l2.v0 = false;
                        x97 x97Var2 = this.K;
                        if (x97Var2 != null && !x97Var2.i) {
                            i2 = (int) this.u3;
                        } else {
                            float f = 12.0f;
                            if (this.S5.P3()) {
                                int extraTextX2 = getExtraTextX() + am.M(12.0f) + this.P6;
                                if (this.S5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (am.M(14.0f) + (Math.max(this.Z7, this.b8) + extraTextX2)) - am.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.E6;
                                int i4 = this.P6;
                                if (z3) {
                                    M2 = am.M(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.J) {
                                        f = 18.0f;
                                    }
                                    M2 = am.M(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = M2 + extraTextX;
                            }
                        }
                        int M3 = ((int) (i2 + this.xb.h0)) - am.M(1.33f);
                        int i5 = this.q0;
                        l2.c = (am.M(10.0f) + M3) - this.r0.o;
                        l2.d = am.M(22.0f) + i5;
                    } else {
                        if (z2 && T2()) {
                            if (R1(motionEvent) < this.S5.y2.t() + this.t0) {
                                l2.r0 = false;
                                l2.t0 = false;
                                l2.v0 = true;
                                int i6 = this.n0;
                                int i7 = this.t0;
                                l2.c = i6;
                                l2.d = i7;
                            }
                        }
                        if (h2()) {
                            l2.r0 = false;
                            l2.t0 = false;
                            l2.v0 = false;
                            l2.c = (int) this.u3;
                            l2.d = (int) this.v3;
                        } else {
                            ca7 ca7Var2 = this.S5;
                            if (ca7Var2 != null && !ca7Var2.t1 && this.o2 != null && (!this.u1 ? R1(motionEvent) > this.X1 : R1(motionEvent) < this.t0)) {
                                l2.r0 = true;
                                l2.t0 = false;
                                l2.v0 = false;
                                if (this.S1) {
                                    i = this.o0 - am.M(10.0f);
                                } else {
                                    boolean z4 = this.T1;
                                    int i8 = this.o0;
                                    if (z4) {
                                        M = am.M(1.0f);
                                    } else {
                                        M = am.M(1.0f);
                                    }
                                    i = M + i8;
                                }
                                int M4 = am.M(10.0f) + i + this.Z1;
                                int i9 = this.X1;
                                l2.c = M4;
                                l2.d = i9;
                            } else if (z2) {
                                l2.r0 = false;
                                l2.t0 = false;
                                l2.v0 = true;
                                int i10 = this.n0;
                                int i11 = this.t0;
                                l2.c = i10;
                                l2.d = i11;
                            } else {
                                l2.r0 = false;
                                l2.t0 = false;
                                l2.v0 = false;
                                int i12 = this.n0;
                                int i13 = this.t0;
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

    public final void j1(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.j1(android.graphics.Canvas):void");
    }

    public final boolean j2() {
        vd2 vd2Var = this.r0;
        if (vd2Var != null && vd2Var.b) {
            return true;
        }
        return false;
    }

    public final void j3(int i) {
        ec6 ec6Var;
        ec6 ec6Var2 = this.w4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < ec6Var2.a; i2++) {
                if (((Pair) ((ArrayList) ec6Var2.e).get(i2)).second == valueOf) {
                    ec6Var2.k(i2);
                }
            }
        } else {
            ec6Var2.e(true);
        }
        vd2 vd2Var = this.r0;
        if (vd2Var != null && (ec6Var = vd2Var.i) != null) {
            ec6Var.e(true);
        }
        this.s4 = null;
        vd2 vd2Var2 = this.r0;
        if (vd2Var2 != null) {
            vd2Var2.j = null;
        }
        if (this.t4 != null) {
            if (this.x4 == i || i == -1) {
                this.t4 = null;
                this.x4 = -1;
                this.sc = false;
                this.tc = false;
                invalidate();
            }
        }
    }

    @Override
    public final boolean k() {
        return this.Oa;
    }

    public final boolean k0(MotionEvent motionEvent) {
        if (this.S5.r4() && this.S5.b1) {
            int x = (int) motionEvent.getX();
            int R1 = (int) R1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.j2 - am.M(6.0f) && f <= this.j2 + this.h2 + am.M(6.0f)) {
                    float f2 = R1;
                    if (f2 >= this.k2 - am.M(2.0f) && f2 <= this.k2 + this.i2 + am.M(2.0f)) {
                        e61 e61Var = this.m2;
                        if (e61Var != null) {
                            e61Var.c(true);
                        }
                        this.l2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.l2) {
                nd2 nd2Var = this.hb;
                if (nd2Var != null) {
                    nd2Var.C1();
                }
                e61 e61Var2 = this.m2;
                if (e61Var2 != null) {
                    e61Var2.c(false);
                }
                playSoundEffect(0);
                this.l2 = false;
            }
        }
        return false;
    }

    public void k1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.k1(android.graphics.Canvas):void");
    }

    public final boolean k2() {
        ewb ewbVar = this.fc;
        if (ewbVar != null) {
            return ewbVar.h();
        }
        return jwb.d1();
    }

    public final void k3() {
        if (this.q3 != null) {
            this.q3 = null;
        }
        ArrayList arrayList = this.z4;
        if (arrayList.isEmpty()) {
            return;
        }
        this.y4.addAll(arrayList);
        arrayList.clear();
    }

    @Override
    public final boolean l() {
        x97 x97Var = this.K;
        if (x97Var != null && x97Var.i) {
            u97 u97Var = this.L;
            if (u97Var != null && (u97Var.l & 8) != 0) {
                return this.F;
            }
            return true;
        }
        return this.F;
    }

    public final boolean l0(MotionEvent motionEvent) {
        bd2 bd2Var;
        pg0 pg0Var;
        if (this.K4 && ((!this.Ob || getVideoTranscriptionProgress() > 0.0f || this.S2) && (bd2Var = this.L4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float R1 = R1(motionEvent);
            if (action != 1 && action != 3) {
                if (bd2Var.v.contains((int) x, (int) R1)) {
                    if (action == 0) {
                        bd2Var.A = true;
                    }
                    if (bd2Var.A && (pg0Var = bd2Var.q) != null) {
                        pg0Var.setHotspot(x, R1);
                        bd2Var.q.setState(abc.O);
                        bd2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (bd2Var.A && action == 1) {
                bd2Var.t();
                return true;
            } else {
                bd2Var.A = false;
            }
        }
        return false;
    }

    public final void l1(Canvas canvas, RectF rectF) {
        float f;
        this.D4.rewind();
        this.D4.addRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.D4);
        gm gmVar = this.T0;
        float alpha = gmVar.getAlpha();
        if (this.S5.g4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        gmVar.setAlpha(f * alpha);
        gmVar.h(canvas, null);
        gmVar.setAlpha(alpha);
        canvas.restore();
        Paint e2 = e2("paintChatTimeBackground");
        int alpha2 = e2.getAlpha();
        e2.setAlpha((int) (alpha2 * this.n4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, e2);
        e2.setAlpha(alpha2);
    }

    public final boolean l2() {
        ca7 ca7Var = this.S5;
        if ((ca7Var != null && ca7Var.t2()) || this.O5) {
            return true;
        }
        return false;
    }

    public final void l3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        dd2 dd2Var = this.mc;
        om2 om2Var = this.w;
        om2Var.a(dd2Var);
        dd2 dd2Var2 = this.nc;
        om2Var.a(dd2Var2);
        ca7 ca7Var = this.S5;
        if (ca7Var != null) {
            boolean isEmpty = TextUtils.isEmpty(ca7Var.z);
            ca7 ca7Var2 = this.S5;
            if (!isEmpty) {
                charSequence = ca7Var2.z;
            } else {
                charSequence = ca7Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = vr4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    vr4[] vr4VarArr = (vr4[]) spanned.getSpans(0, spanned.length(), vr4.class);
                    for (vr4 vr4Var : vr4VarArr) {
                        if (vr4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(vr4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(vr4Var.b.date));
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
                        om2Var.a(dd2Var2);
                        bk8 bk8Var = new bk8(om2Var, dd2Var2, (byte) 6);
                        om2Var.a.put(dd2Var2, bk8Var);
                        if (j8 > 0) {
                            am.g3(bk8Var, j8);
                        } else {
                            am.f3(bk8Var);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void m(long j, long j2) {
        float min;
        int i;
        TLRPC.Message message;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.S5.H0 = j;
        RadialProgress2 radialProgress2 = this.P0;
        radialProgress2.o(true, min);
        if (j == j2 && ((this.L != null || ((message = this.S5.k) != null && message.paid_message_stars > 0)) && ifa.B(this.c6).I(this.S5.f1()) && ((i = this.Q3) == 1 || (i == 4 && this.L1 == 5)))) {
            this.R0 = true;
            getIconForCurrentState();
            radialProgress2.setIcon(6, false, true);
        }
        long j3 = this.z1;
        if (j3 > 0 && Math.abs(j3 - j2) > 1048576) {
            this.z1 = j2;
        }
        A0(j, j2);
    }

    public final boolean m0() {
        ca7 ca7Var = this.S5;
        if (ca7Var != null && ca7Var.D == 17) {
            TLRPC.MessageMedia o1 = ca7.o1(ca7Var.k);
            if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) o1).results.has_unread_votes;
            }
        }
        return false;
    }

    public boolean m1(Canvas canvas) {
        en m;
        int i;
        boolean z;
        ca7 ca7Var = this.S5;
        gm gmVar = this.T0;
        if (ca7Var != null && ca7Var.E3() && (m = gmVar.m()) != null && (i = m.d[4]) > 0) {
            float l = 1.0f - Utilities.l(((i - 90) - m.o()) / 500.0f);
            if (l > 0.0f) {
                if (l < 1.0f) {
                    z = gmVar.h(canvas, null);
                } else {
                    z = true;
                }
                gmVar.U0 = true;
                float alpha = gmVar.getAlpha();
                gmVar.setAlpha(l * alpha);
                gmVar.h(canvas, null);
                gmVar.setAlpha(alpha);
                gmVar.U0 = false;
                return z;
            }
        }
        return gmVar.h(canvas, null);
    }

    public final boolean m2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.m2():boolean");
    }

    public final void m3(int i, int i2, String str) {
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

    public final boolean n0(float f, int i) {
        tc9 tc9Var = this.N;
        if (!tc9Var.H) {
            return false;
        }
        float y = getY() + tc9Var.c;
        if (y <= f || (y + tc9Var.m) - am.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void n1(Canvas canvas) {
        if (this.D8 && this.C8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                o1(canvas);
            } catch (Throwable th) {
                lf4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.D8 = false;
                long j = this.S5.F0().id;
                mm8.b.remove(Long.valueOf(j));
                mm8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.hb != null) {
                    am.f3(new dd2(this, (byte) 7));
                }
            }
        }
    }

    public final boolean n2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.n2():boolean");
    }

    public final void n3(boolean z, boolean z2) {
        x97 x97Var;
        x97 x97Var2;
        ca7 ca7Var;
        if (!z2 || (ca7Var = this.S5) == null || !ca7Var.a0) {
            if (z) {
                this.q3 = null;
                CheckBoxBase checkBoxBase = this.l1;
                ewb ewbVar = this.fc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, ewbVar, this);
                    this.l1 = checkBoxBase2;
                    if (this.N0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.F != ewbVar) {
                    checkBoxBase.F = ewbVar;
                    checkBoxBase.b();
                }
            }
            if (z && (((x97Var = this.K) != null && x97Var.d.size() > 1) || ((x97Var2 = this.U5) != null && x97Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase3 = this.k1;
                ewb ewbVar2 = this.fc;
                if (checkBoxBase3 == null) {
                    CheckBoxBase checkBoxBase4 = new CheckBoxBase(21, ewbVar2, this);
                    this.k1 = checkBoxBase4;
                    if (!checkBoxBase4.y) {
                        checkBoxBase4.y = true;
                        checkBoxBase4.b();
                    }
                    if (this.N0) {
                        this.k1.l = true;
                    }
                } else if (checkBoxBase3.F != ewbVar2) {
                    checkBoxBase3.F = ewbVar2;
                    checkBoxBase3.b();
                }
            }
            float f = 0.0f;
            if (this.m1 == z) {
                if (z2 != this.n1 && !z2) {
                    if (z) {
                        f = 1.0f;
                    }
                    this.o1 = f;
                    invalidate();
                    return;
                }
                return;
            }
            this.n1 = z2;
            this.m1 = z;
            if (z2) {
                this.p1 = SystemClock.elapsedRealtime();
            } else {
                if (z) {
                    f = 1.0f;
                }
                this.o1 = f;
            }
            invalidate();
        }
    }

    @Override
    public final void o() {
        invalidate();
    }

    public final boolean o0() {
        xg4 xg4Var;
        gf4 H = gf4.H(this.c6);
        String filename = getFilename();
        if (filename == null || (xg4Var = (xg4) H.h.get(filename)) == null || !xg4Var.T) {
            return false;
        }
        xg4Var.T = false;
        return true;
    }

    public final void o1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.o1(android.graphics.Canvas):void");
    }

    public final boolean o2() {
        ca7 ca7Var = this.S5;
        if (ca7Var != null && ca7Var.Q5()) {
            u97 u97Var = this.L;
            if (u97Var != null) {
                int i = u97Var.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return false;
                }
            }
            this.N.getClass();
            return true;
        }
        return false;
    }

    public final void o3(boolean z, boolean z2) {
        this.F6 = z;
        this.y6 = z2;
        Z3();
        if (this.E4) {
            this.G4.o = B2();
        } else {
            this.F4.p = B2();
        }
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        td2 td2Var;
        float f;
        Integer num;
        float f2;
        dp8 dp8Var;
        dp8 dp8Var2;
        qd0 qd0Var;
        super.onAttachedToWindow();
        k7d k7dVar = this.Oc;
        if (k7dVar != null) {
            k7dVar.a();
            this.Oc = null;
        }
        k7d k7dVar2 = new k7d(ru7.f(this.c6), this);
        k7dVar2.b(ru7.G0);
        k7dVar2.c(ru7.o1);
        k7dVar2.c(ru7.n1);
        k7dVar2.c(ru7.n4);
        k7dVar2.c(ru7.Z2);
        this.Oc = k7dVar2;
        ca7 ca7Var = this.S5;
        if (ca7Var != null) {
            ca7Var.k1 = false;
            us9 us9Var = ca7Var.y2;
            if (us9Var != null) {
                us9Var.b(this);
            }
        }
        us9 us9Var2 = this.xb.M0;
        if (us9Var2 != null) {
            us9Var2.b(this);
        }
        yd2 yd2Var = this.k3;
        if (yd2Var != null && (qd0Var = yd2Var.b) != null) {
            qd0Var.e();
        }
        zd2 zd2Var = this.w2;
        if (zd2Var != null && (dp8Var2 = zd2Var.m) != null) {
            dp8Var2.a();
        }
        zd2 zd2Var2 = this.w2;
        if (zd2Var2 != null && (dp8Var = zd2Var2.n) != null) {
            dp8Var.a();
        }
        ArrayList arrayList = this.S4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sd2) obj).a();
        }
        ca7 ca7Var2 = this.T5;
        if (ca7Var2 != null) {
            ca7Var2.k1 = false;
            td2Var = this;
            td2Var.z3(ca7Var2, this.U5, this.W5, this.V5, this.X5, this.Y5);
            td2Var.T5 = null;
            td2Var.U5 = null;
        } else {
            td2Var = this;
        }
        CheckBoxBase checkBoxBase = td2Var.l1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = td2Var.k1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        k6c k6cVar = td2Var.e0;
        if (k6cVar != null) {
            k6cVar.a();
        }
        CheckBoxBase checkBoxBase3 = td2Var.R7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (td2Var.h7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = td2Var.h7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        td2Var.N0 = true;
        float f3 = 0.0f;
        td2Var.Jd = 0.0f;
        td2Var.Id = 0.0f;
        td2Var.q1 = 0;
        td2Var.f4();
        ImageReceiver imageReceiver = td2Var.C7;
        imageReceiver.p0((View) td2Var.getParent());
        imageReceiver.I();
        od2 od2Var = td2Var.yc;
        if (od2Var != null) {
            od2Var.b.I();
        }
        od2 od2Var2 = td2Var.zc;
        if (od2Var2 != null) {
            od2Var2.b.I();
        }
        td2Var.P();
        ca7 ca7Var3 = td2Var.S5;
        if (ca7Var3 != null) {
            td2Var.setAvatar(ca7Var3);
        }
        byte b = td2Var.L1;
        if (b == 4 && td2Var.J5) {
            boolean I = MediaController.y().I(td2Var.S5);
            td2Var.E1 = I;
            if (I) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            td2Var.G1 = f2;
            td2Var.F1 = (byte) 0;
        } else {
            td2Var.E1 = false;
            td2Var.G1 = 0.0f;
            if ((b == 4 || b == 2) && td2Var.A1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            td2Var.D1 = f;
        }
        if (td2Var.getDelegate() != null && td2Var.getDelegate().l2() != null) {
            mub l2 = td2Var.getDelegate().l2();
            l2.getClass();
            if (td2Var.getMessageObject() != null && td2Var.getMessageObject().f1() == l2.w) {
                l2.W = td2Var;
            }
        }
        if (td2Var.L1 == 5) {
            boolean I2 = MediaController.y().I(td2Var.S5);
            cd2 G1 = td2Var.G1();
            if (I2) {
                f3 = 1.0f;
            }
            G1.h = f3;
        }
        tc9 tc9Var = td2Var.N;
        ArrayList arrayList2 = tc9Var.s;
        tc9Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((qc9) arrayList2.get(i3)).a();
        }
        m54 m54Var = td2Var.Cb;
        if (m54Var != null) {
            m54Var.a();
        }
        si5 si5Var = td2Var.Z5;
        if (si5Var != null) {
            ArrayList arrayList3 = si5Var.c;
            if (!si5Var.C) {
                si5Var.C = true;
                pxa pxaVar = si5Var.l;
                if (pxaVar != null) {
                    pxaVar.b(si5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    ri5 ri5Var = (ri5) arrayList3.get(i4);
                    if (!ri5Var.O) {
                        ri5Var.O = true;
                        ri5Var.f.I();
                    }
                }
            }
        }
        td2Var.W3();
        ca7 ca7Var4 = td2Var.S5;
        if (ca7Var4 != null && ca7Var4.D == 20 && td2Var.ma != null) {
            td2Var.invalidate();
        }
        nm nmVar = td2Var.Fa;
        if (nmVar != null) {
            nmVar.a();
        }
        nm nmVar2 = td2Var.Ga;
        if (nmVar2 != null) {
            nmVar2.a();
        }
        pxa pxaVar2 = td2Var.fa;
        if (pxaVar2 != null) {
            if (pxaVar2.i) {
                pxa a3 = td2Var.a3();
                td2Var.fa = a3;
                Integer num2 = td2Var.ga;
                if (num2 != null) {
                    a3.k.put(td2Var, num2);
                }
            } else {
                pxaVar2.a(td2Var);
            }
        } else {
            ca7 ca7Var5 = td2Var.S5;
            if (ca7Var5 != null && ca7Var5.u2()) {
                pxa a32 = td2Var.a3();
                td2Var.fa = a32;
                if (a32 != null && (num = td2Var.ga) != null) {
                    a32.k.put(td2Var, num);
                }
            }
        }
        vk1 vk1Var = td2Var.s;
        if (vk1Var != null) {
            ArrayList arrayList4 = vk1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((uk1) arrayList4.get(i5)).a();
            }
        }
        zbb zbbVar = td2Var.e1;
        if (zbbVar != null) {
            for (int i6 = 0; i6 < zbbVar.b; i6++) {
                zbbVar.c[i6].b(td2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        xd2 xd2Var;
        qd0 qd0Var;
        f03 f03Var;
        dp8 dp8Var;
        dp8 dp8Var2;
        super.onDetachedFromWindow();
        k7d k7dVar = this.Oc;
        if (k7dVar != null) {
            k7dVar.a();
            this.Oc = null;
        }
        AnimatorSet animatorSet = this.a6;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.a6 = null;
            setScaleX(1.0f);
            setScaleY(1.0f);
            setRotation(0.0f);
        }
        CheckBoxBase checkBoxBase = this.l1;
        if (checkBoxBase != null) {
            checkBoxBase.l = false;
        }
        zd2 zd2Var = this.w2;
        if (zd2Var != null && (dp8Var2 = zd2Var.m) != null) {
            dp8Var2.b.K();
            dp8Var2.y.f();
        }
        zd2 zd2Var2 = this.w2;
        if (zd2Var2 != null && (dp8Var = zd2Var2.n) != null) {
            dp8Var.b.K();
            dp8Var.y.f();
        }
        zd2 zd2Var3 = this.w2;
        if (zd2Var3 != null && (f03Var = zd2Var3.j) != null) {
            f03Var.b();
            this.w2.j = null;
        }
        us9 us9Var = this.S5.y2;
        if (us9Var != null) {
            us9Var.f(this);
        }
        ae2 ae2Var = this.xb;
        us9 us9Var2 = ae2Var.M0;
        if (us9Var2 != null) {
            us9Var2.f(this);
        }
        ArrayList arrayList = this.S4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sd2) obj).b();
        }
        yd2 yd2Var = this.k3;
        if (yd2Var != null && (qd0Var = yd2Var.b) != null) {
            qd0Var.f();
        }
        CheckBoxBase checkBoxBase2 = this.k1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = false;
        }
        if (this.h7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = this.h7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = false;
                i2++;
            }
        }
        CheckBoxBase checkBoxBase3 = this.R7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = false;
        }
        this.N0 = false;
        si5 si5Var = this.Z5;
        if (si5Var != null) {
            si5Var.f();
        }
        this.C7.K();
        od2 od2Var = this.yc;
        if (od2Var != null) {
            od2Var.b.K();
        }
        od2 od2Var2 = this.zc;
        if (od2Var2 != null) {
            od2Var2.b.K();
        }
        k6c k6cVar = this.e0;
        if (k6cVar != null) {
            k6cVar.b();
        }
        P();
        if (this.I3 && (xd2Var = this.s0) != null && xd2Var.d != null && xd2Var.e != null) {
            us5 z = us5.z();
            String str = this.s0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.I3 = false;
        }
        zbb zbbVar = this.e1;
        if (zbbVar != null) {
            zbbVar.a(this);
        }
        us3.q(this.c6).v(this);
        if (getDelegate() != null && getDelegate().l2() != null) {
            mub l2 = getDelegate().l2();
            l2.getClass();
            if (getMessageObject() != null && getMessageObject().f1() == l2.w) {
                l2.W = null;
            }
        }
        ae2Var.w0 = false;
        if (MediaController.y().I(this.S5)) {
            w50 w50Var = jwb.d5;
            if (w50Var == null) {
                w50Var = new w50();
                jwb.d5 = w50Var;
            }
            w50Var.i = null;
        }
        ValueAnimator valueAnimator = this.Jb;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Jb.cancel();
        }
        this.N.p();
        this.Ib = false;
        m54 m54Var = this.Cb;
        if (m54Var != null) {
            m54Var.g();
        }
        nm nmVar = this.Fa;
        if (nmVar != null) {
            nmVar.b();
        }
        nm nmVar2 = this.Ga;
        if (nmVar2 != null) {
            nmVar2.b();
        }
        pxa pxaVar = this.fa;
        if (pxaVar != null) {
            pxaVar.b(this);
        }
        vk1 vk1Var = this.s;
        if (vk1Var != null) {
            ArrayList arrayList2 = vk1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                uk1 uk1Var = (uk1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = uk1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].K();
                        i4++;
                    }
                }
            }
        }
        hj2.d().g(this.Tc);
    }

    @Override
    public void onDraw(Canvas canvas) {
        e1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        au9 h4 = h4();
        int i = 0;
        if (h4 != null && motionEvent.isFromSource(8194)) {
            float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.h0 + this.t0;
            motionEvent.offsetLocation(-this.n0, -topicSeparatorTopPadding);
            Rect rect = h4.b;
            if (h4.g0 != null && h4.h0) {
                motionEvent.offsetLocation((-rect.left) + h4.m0, -rect.top);
                try {
                    if (motionEvent.getX() >= 0.0f && motionEvent.getX() < h4.v0() && motionEvent.getY() >= 0.0f && motionEvent.getY() < h4.l0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    h4.g0.m(motionEvent, z);
                } finally {
                    motionEvent.offsetLocation(rect.left - h4.m0, rect.top);
                }
            }
            motionEvent.offsetLocation(this.n0, topicSeparatorTopPadding);
        }
        int x = (int) motionEvent.getX();
        int R1 = (int) R1(motionEvent);
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            while (true) {
                SparseArray sparseArray = this.Mb;
                if (i >= sparseArray.size()) {
                    break;
                } else if (((Rect) sparseArray.valueAt(i)).contains(x, R1)) {
                    int keyAt = sparseArray.keyAt(i);
                    if (keyAt != this.ac) {
                        this.ac = keyAt;
                        m3(keyAt, 32768, null);
                    }
                    return true;
                } else {
                    i++;
                }
            }
        } else if (motionEvent.getAction() == 10) {
            this.ac = 0;
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean r28, int r29, int r30, int r31, int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        td2 td2Var;
        int i3;
        ca7 ca7Var = this.S5;
        boolean z = true;
        if (ca7Var != null && (ca7Var.I() || this.X3 != am.q.y)) {
            this.B0 = true;
            ca7 ca7Var2 = this.S5;
            this.S5 = null;
            td2Var = this;
            td2Var.A3(ca7Var2, this.K, this.F, this.E, this.G, false);
            td2Var.B0 = false;
        } else {
            td2Var = this;
        }
        td2Var.d4();
        int i4 = td2Var.V + td2Var.f0 + td2Var.h0 + td2Var.u0 + td2Var.w0 + td2Var.d0;
        qw1 draftMessageMeasureController = td2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null && draftMessageMeasureController.a(td2Var.S5)) {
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
        td2Var.Wc = Math.max(0, i3 - i4);
        td2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.M6) {
            ca7 ca7Var = this.S5;
            if (ca7Var != null && (charSequence2 = ca7Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.S5.v);
                return;
            }
            ca7 ca7Var2 = this.S5;
            if (ca7Var2 != null && (charSequence = ca7Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.S5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean p() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.p():boolean");
    }

    public final void p0(Bitmap bitmap, boolean z) {
        boolean L4 = ca7.L4(this.S5.k);
        gm gmVar = this.T0;
        if (L4) {
            if (MediaController.y().I(this.S5)) {
                gmVar.u0 = false;
                gmVar.x0();
                return;
            }
            gmVar.u0 = true;
            gmVar.w0(false);
            return;
        }
        if (z) {
            ca7 ca7Var = MediaController.y().v0;
            if (ca7Var != null && ca7Var.h4()) {
                z = false;
            } else {
                z = true;
            }
        }
        gmVar.u0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            gmVar.Z = null;
            gmVar.b0 = null;
            gmVar.c0 = null;
            gmVar.d0 = null;
            gmVar.a1.setShader(null);
            gmVar.u0(bitmapDrawable);
            gmVar.n1 = true;
            gmVar.i1 = 0.0f;
            gmVar.y0(gmVar.n0);
        }
        if (z) {
            gmVar.w0(false);
        } else {
            gmVar.x0();
        }
    }

    public final void p1(Canvas canvas, int i) {
        int i2;
        aa7 aa7Var;
        ca7 ca7Var;
        nd2 nd2Var = this.hb;
        int i3 = 0;
        if (nd2Var != null) {
            if (!nd2Var.o1(this, 1)) {
                this.C4 = null;
                ArrayList arrayList = this.B4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.B4.size(); i4++) {
                        qd2 qd2Var = (qd2) this.B4.get(i4);
                        if (!qd2Var.a.d()) {
                            qd2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle Z = this.hb.Z(this);
                if (Z != this.C4) {
                    this.C4 = Z;
                    pg6 pg6Var = this.A4;
                    if (pg6Var != null) {
                        pg6Var.a();
                        this.A4 = null;
                    }
                    pg6 pg6Var2 = new pg6();
                    this.A4 = pg6Var2;
                    pg6Var2.D = true;
                    xb6 xb6Var = new xb6(true);
                    this.A4.l(xb6Var);
                    this.A4.j(5.0f);
                    ?? obj = new Object();
                    obj.a = this.A4;
                    obj.b = -3;
                    ArrayList arrayList2 = this.B4;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        this.B4 = arrayList2;
                    }
                    arrayList2.add(obj);
                    if (this.C4 != null && !I1(obj, xb6Var, this.o2, -2) && (((aa7Var = this.o3) == null || !J1(obj, xb6Var, aa7Var.f)) && (ca7Var = this.S5) != null)) {
                        J1(obj, xb6Var, ca7Var.B2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.B4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            ca7 ca7Var2 = this.S5;
            if (ca7Var2 != null && ca7Var2.P3()) {
                i2 = jwb.Dc;
            } else {
                i2 = jwb.Ce;
            }
            int w0 = jwb.w0(i2, this.fc);
            while (i3 < this.B4.size()) {
                qd2 qd2Var2 = (qd2) this.B4.get(i3);
                if (qd2Var2.b == i) {
                    pg6 pg6Var3 = qd2Var2.a;
                    pg6Var3.g(jwb.r1(0.85f, w0), jwb.r1(2.0f, w0), jwb.r1(3.5f, w0), jwb.r1(6.0f, w0));
                    pg6Var3.draw(canvas);
                    invalidate();
                    if (pg6Var3.c()) {
                        this.B4.remove(i3);
                        i3--;
                    }
                }
                i3++;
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

    public final void p3(boolean z, boolean z2, boolean z3) {
        ca7 ca7Var;
        if (z || !z3 || (ca7Var = this.S5) == null || !ca7Var.a0) {
            CheckBoxBase checkBoxBase = this.l1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.k1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            t87 t87Var = this.ib;
            float f = 0.0f;
            if (t87Var.e == z2) {
                if (t87Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    t87Var.d = f;
                    t87Var.f = false;
                    return;
                }
                return;
            }
            t87Var.e = z2;
            t87Var.f = z3;
            if (z3) {
                t87Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                t87Var.d = f;
            }
            t87Var.a();
            td2 td2Var = t87Var.m;
            if (td2Var != null) {
                td2Var.invalidate();
                if (td2Var.getParent() != null) {
                    ((ViewGroup) td2Var.getParent()).invalidate();
                }
            }
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        td2 td2Var;
        ArrayList arrayList;
        nd2 nd2Var = this.hb;
        int i2 = 0;
        if (nd2Var != null && nd2Var.i2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                F0(false);
                return true;
            } else if (this.S5.D == 16) {
                this.hb.a2(this, this.U3, this.V3);
                return true;
            } else {
                E0();
                return true;
            }
        }
        if (i == 2131296267) {
            G0();
        } else if (i == 2131296264) {
            nd2 nd2Var2 = this.hb;
            if (nd2Var2 != null) {
                if (this.S5.D == 16) {
                    nd2Var2.u(this, 0.0f, 0.0f);
                } else {
                    nd2Var2.a2(this, this.U3, this.V3);
                }
            }
        } else {
            if (i == 2131296265) {
                nd2 nd2Var3 = this.hb;
                if (nd2Var3 != null) {
                    TLRPC.Chat chat = this.Ja;
                    if (chat != null) {
                        td2Var = this;
                        nd2Var3.T1(td2Var, chat, this.S5.k.fwd_from.channel_post, this.g1, this.h1, false);
                    } else {
                        td2Var = this;
                        TLRPC.User user = td2Var.Ha;
                        if (user != null) {
                            nd2Var3.V(td2Var, user, td2Var.g1, td2Var.h1);
                        } else if (td2Var.Ka != null) {
                            nd2Var3.P0(td2Var);
                        }
                    }
                }
            } else {
                td2Var = this;
                if (i == 2131296270) {
                    nd2 nd2Var4 = td2Var.hb;
                    if (nd2Var4 != null) {
                        nd2Var4.F(td2Var);
                    }
                } else if (i == 2131296263 && td2Var.hb != null && (arrayList = td2Var.S5.B2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        z97 z97Var = (z97) obj;
                        if (z97Var.O) {
                            td2Var.hb.q1(z97Var);
                            break;
                        }
                    }
                }
            }
            if ((!ca7.R4(td2Var.S5.k) || td2Var.S5.h4() || (td2Var.S5.J3() && MediaController.y().I(td2Var.S5))) && td2Var.H4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        td2Var = this;
        if (!ca7.R4(td2Var.S5.k)) {
        }
        return true;
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 0) {
            invalidate();
            t2();
        }
    }

    public final void q1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.q1(android.graphics.Canvas):void");
    }

    public final boolean q2() {
        ArrayList arrayList;
        aa7 aa7Var = this.o3;
        if (aa7Var != null && (arrayList = aa7Var.f) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((z97) obj).y.isEmpty()) {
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
                if (!((z97) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean q3(boolean z) {
        uh7 uh7Var;
        td2 td2Var;
        if (this.S5.U2()) {
            Drawable t = this.T0.t();
            if (t instanceof y99) {
                final y99 y99Var = (y99) t;
                String C0 = this.S5.C0();
                TLRPC.TL_messages_stickerSet o0 = rx6.d0(this.c6).o0(C0);
                if (o0 == null) {
                    rx6.d0(this.c6).e1(C0, true, true);
                    return false;
                }
                int D0 = this.S5.D0();
                if ("🎰".equals(this.S5.C0())) {
                    if (D0 >= 0 && D0 <= 64) {
                        pva pvaVar = (pva) y99Var;
                        if (pvaVar.V0 == null && !pvaVar.W0) {
                            int i = D0 - 1;
                            int T = pva.T(i & 3);
                            int T2 = pva.T((i >> 2) & 3);
                            int T3 = pva.T(i >> 4);
                            if (T == 4 && T2 == 4 && T3 == 4) {
                                T = 5;
                                T3 = 5;
                                T2 = 5;
                            }
                            pvaVar.c1 = T;
                            pvaVar.d1 = T2;
                            pvaVar.e1 = T3;
                            ca7 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            pvaVar.W0 = true;
                            td2Var = this;
                            Utilities.e.b(new u75(pvaVar, o0, i2, messageObject, td2Var, z, (byte) 5));
                        } else {
                            td2Var = this;
                        }
                        if (td2Var.S5.O3()) {
                            y99Var.O(Integer.MAX_VALUE, td2Var.Eb);
                        }
                        td2Var.S5.n1 = false;
                    } else {
                        td2Var = this;
                    }
                    if (y99Var.n0 == null && !y99Var.Z0 && o0.documents.size() > 0) {
                        pva pvaVar2 = (pva) y99Var;
                        if (pvaVar2.n0 == null && !pvaVar2.Z0) {
                            pvaVar2.Z0 = true;
                            Utilities.e.b(new ad7(pvaVar2, o0, td2Var.getMessageObject().K1, td2Var.getMessageObject(), td2Var, (byte) 27));
                            return true;
                        }
                    }
                } else {
                    if (y99Var.n0 == null && !y99Var.Z0 && o0.documents.size() > 0) {
                        TLRPC.Document document = o0.documents.get(0);
                        gf4.H(this.c6);
                        File L = gf4.L(document, null, true, true);
                        if (y99Var.n0 == null && !y99Var.Z0) {
                            final String y2 = am.y2(L, 0);
                            if (TextUtils.isEmpty(y2)) {
                                us3.q(this.c6).a(gf4.s(null, document), this.S5, this);
                                gf4.H(this.c6).Z(document, o0, 1, 1);
                            } else {
                                y99Var.Z0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final y99 y99Var2 = y99Var;
                                                String str = y2;
                                                if (y99Var2.X0) {
                                                    am.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            y99 y99Var3 = y99Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    y99Var3.Z0 = false;
                                                                    if (!y99Var3.W0 && y99Var3.X0) {
                                                                        y99Var3.y(true);
                                                                        return;
                                                                    }
                                                                    y99Var3.g();
                                                                    y99Var3.E();
                                                                    y99Var3.t();
                                                                    return;
                                                                default:
                                                                    y99Var3.W0 = false;
                                                                    if (!y99Var3.Z0 && y99Var3.X0) {
                                                                        y99Var3.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                y99Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (y99Var2.V0 != null) {
                                                    i3 = y99Var2.V0.a[0];
                                                }
                                                if (y99Var2.V0 != null) {
                                                    int i4 = y99Var2.V0.a[1];
                                                }
                                                am.f3(new jh7(y99Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final y99 y99Var3 = y99Var;
                                                y99Var3.n0 = RLottieNative.b(y2, y99Var3.e, null, null);
                                                am.f3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        y99 y99Var32 = y99Var3;
                                                        switch (b) {
                                                            case 0:
                                                                y99Var32.Z0 = false;
                                                                if (!y99Var32.W0 && y99Var32.X0) {
                                                                    y99Var32.y(true);
                                                                    return;
                                                                }
                                                                y99Var32.g();
                                                                y99Var32.E();
                                                                y99Var32.t();
                                                                return;
                                                            default:
                                                                y99Var32.W0 = false;
                                                                if (!y99Var32.Z0 && y99Var32.X0) {
                                                                    y99Var32.y(true);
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
                        us3.q(this.c6).v(this);
                    }
                    if (D0 >= 0 && D0 < o0.documents.size()) {
                        if (!z && this.S5.O3() && (uh7Var = (uh7) li7.s1(this.c6).D3.get(C0)) != null && uh7Var.b == D0) {
                            y99Var.O(uh7Var.a, this.Eb);
                        }
                        TLRPC.Document document2 = o0.documents.get(Math.max(D0, 0));
                        gf4.H(this.c6);
                        File L2 = gf4.L(document2, null, true, true);
                        if (y99Var.V0 == null && !y99Var.W0) {
                            final String y22 = am.y2(L2, 0);
                            if (TextUtils.isEmpty(y22)) {
                                us3.q(this.c6).a(gf4.s(null, document2), this.S5, this);
                                gf4.H(this.c6).Z(document2, o0, 1, 1);
                                this.S5.n1 = false;
                            } else {
                                if (z && y99Var.R == null && y99Var.S == null && y99Var.Q == null) {
                                    y99Var.K = (byte) 2;
                                    y99Var.Y0 = true;
                                }
                                y99Var.W0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final y99 y99Var2 = y99Var;
                                                String str = y22;
                                                if (y99Var2.X0) {
                                                    am.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            y99 y99Var32 = y99Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    y99Var32.Z0 = false;
                                                                    if (!y99Var32.W0 && y99Var32.X0) {
                                                                        y99Var32.y(true);
                                                                        return;
                                                                    }
                                                                    y99Var32.g();
                                                                    y99Var32.E();
                                                                    y99Var32.t();
                                                                    return;
                                                                default:
                                                                    y99Var32.W0 = false;
                                                                    if (!y99Var32.Z0 && y99Var32.X0) {
                                                                        y99Var32.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                y99Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (y99Var2.V0 != null) {
                                                    i3 = y99Var2.V0.a[0];
                                                }
                                                if (y99Var2.V0 != null) {
                                                    int i4 = y99Var2.V0.a[1];
                                                }
                                                am.f3(new jh7(y99Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final y99 y99Var3 = y99Var;
                                                y99Var3.n0 = RLottieNative.b(y22, y99Var3.e, null, null);
                                                am.f3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        y99 y99Var32 = y99Var3;
                                                        switch (b) {
                                                            case 0:
                                                                y99Var32.Z0 = false;
                                                                if (!y99Var32.W0 && y99Var32.X0) {
                                                                    y99Var32.y(true);
                                                                    return;
                                                                }
                                                                y99Var32.g();
                                                                y99Var32.E();
                                                                y99Var32.t();
                                                                return;
                                                            default:
                                                                y99Var32.W0 = false;
                                                                if (!y99Var32.Z0 && y99Var32.X0) {
                                                                    y99Var32.y(true);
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
                        us3.q(this.c6).v(this);
                        this.S5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int r0(ca7 ca7Var, x97 x97Var, boolean z) {
        x97 x97Var2 = x97Var;
        gm gmVar = this.T0;
        gmVar.p0 = true;
        ImageReceiver imageReceiver = this.C7;
        imageReceiver.p0 = true;
        ImageReceiver imageReceiver2 = this.V7;
        imageReceiver2.p0 = true;
        ImageReceiver imageReceiver3 = this.H7;
        imageReceiver3.p0 = true;
        int i = 0;
        if (x97Var2 != null) {
            ArrayList arrayList = x97Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != x97Var2.f.size()) {
                    x97Var2.a();
                }
                this.Gd = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    ca7 ca7Var2 = (ca7) arrayList.get(i);
                    u97 d = x97Var2.d(ca7Var2);
                    if (d != null && (d.l & 1) != 0) {
                        z3(ca7Var2, x97Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.r3)) {
                            U3();
                            this.Gd = (int) (i2 + this.v3);
                            this.Hd = this.o3;
                        }
                        i2 = this.u0 + this.w0 + i2;
                    }
                    i++;
                    x97Var2 = x97Var;
                }
                return i2;
            }
        }
        z3(ca7Var, x97Var, false, false, false, false);
        gmVar.p0 = false;
        imageReceiver.p0 = false;
        imageReceiver2.p0 = false;
        imageReceiver3.p0 = false;
        U3();
        return this.u0 + this.w0;
    }

    public void r1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Nb;
        float f2 = 1.0f;
        tc9 tc9Var = this.N;
        if (z2) {
            tc9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.X4 && o2()) {
            if (tc9Var.a > 0.0f) {
                x();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = am.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (tc9Var.a > 0.0f ? 1 : (tc9Var.a == 0.0f ? 0 : -1));
            ae2 ae2Var = this.xb;
            if (i <= 0 && ae2Var.x0 && this.L == null && !this.Nb) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + ae2Var.j0);
                tc9Var.A = 0.0f;
                tc9Var.B = false;
                if (ae2Var.h) {
                    f2 = ae2Var.L1;
                }
                tc9Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                tc9Var.A = 0.0f;
                tc9Var.B = false;
                if (ae2Var.h) {
                    f2 = ae2Var.L1;
                }
                tc9Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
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
            z97 z97Var = (z97) arrayList.get(i4);
            if (i >= z97Var.n && i < z97Var.r) {
                this.z0 = i4;
                k3();
                try {
                    xb6 e3 = e3();
                    e3.c = true;
                    e3.d(z97Var.e, i, 0.0f);
                    z97Var.e.getSelectionPath(i, i2, e3);
                    e3.a();
                    float f = z97Var.w + z97Var.h;
                    if (i2 >= z97Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            z97 z97Var2 = (z97) arrayList.get(i5);
                            int i6 = z97Var2.r - z97Var2.n;
                            xb6 e32 = e3();
                            e32.c = true;
                            float f2 = f + z97Var2.f;
                            e32.d(z97Var2.e, 0, f2);
                            f = f2 + z97Var2.w + z97Var2.h;
                            z97Var2.e.getSelectionPath(0, i2 - z97Var2.n, e32);
                            e32.a();
                            if (i2 < (z97Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.A0) {
                        this.A6 = true;
                        this.B6 = 2500;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                invalidate();
            } else {
                i4++;
            }
        }
        this.l3 = -1;
        this.m3 = -1;
    }

    public final void r3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            ho7 ho7Var = this.Rc;
            ae2 ae2Var = this.xb;
            if (ho7Var != null && ho7Var.h) {
                this.Zc = 0.0f;
            } else {
                float f = i2 + i4 + ae2Var.j0;
                this.Zc = f - ((int) f);
            }
            drawable.setBounds((int) (i + ae2Var.h0), (int) (i2 + ae2Var.k0), (int) (i + i3 + ae2Var.i0), (int) (i2 + i4 + ae2Var.j0));
            if (drawable == this.N6) {
                this.K8.set(drawable.getBounds());
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.B0) {
            return;
        }
        super.requestLayout();
    }

    public final void s0(td2 td2Var) {
        if (td2Var == null) {
            return;
        }
        td2Var.h6 = this.h6;
        td2Var.u6 = this.u6;
        td2Var.j6 = this.j6;
        td2Var.k6 = this.k6;
        td2Var.l6 = this.l6;
        td2Var.m6 = this.m6;
        td2Var.n6 = this.n6;
        td2Var.o6 = this.o6;
        td2Var.p6 = this.p6;
        td2Var.q6 = this.q6;
        td2Var.r6 = this.r6;
        td2Var.s6 = this.s6;
        td2Var.v6 = this.v6;
        td2Var.w6 = this.w6;
        td2Var.x6 = this.x6;
        td2Var.Y6 = this.Y6;
        td2Var.Z6 = this.Z6;
        td2Var.a7 = this.a7;
        td2Var.b7 = this.b7;
        td2Var.c7 = this.c7;
    }

    public final boolean s1(Canvas canvas) {
        boolean z = this.Nb;
        float f = 1.0f;
        tc9 tc9Var = this.N;
        if (z) {
            tc9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.X4 || !o2()) {
            return false;
        }
        if (tc9Var.a > 0.0f) {
            x();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (tc9Var.a > 0.0f ? 1 : (tc9Var.a == 0.0f ? 0 : -1));
        ae2 ae2Var = this.xb;
        if (i <= 0 && ae2Var.x0 && this.L == null && !this.Nb) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + ae2Var.j0);
            if (ae2Var.h) {
                f = ae2Var.L1;
            }
            tc9Var.e(canvas, f);
            canvas.restore();
        } else {
            if (ae2Var.h) {
                f = ae2Var.L1;
            }
            tc9Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final void s3() {
        this.A6 = true;
        this.B6 = 1000;
        this.D6 = System.currentTimeMillis();
        invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public void setAllowAssistant(boolean z) {
        this.M6 = z;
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
        if (this.vb) {
            this.wb = f;
            invalidate();
        } else {
            super.setAlpha(f);
        }
        u97 u97Var = this.L;
        if ((u97Var != null && (u97Var.c != 0 || u97Var.a != 0)) || ((this.x && !ca7.R4(this.S5.k)) || this.S7 == null || this.T7 == null)) {
            u97 u97Var2 = this.L;
            if (u97Var2 != null) {
                int i = u97Var2.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return;
                }
            }
            this.N.getClass();
        }
        invalidate();
    }

    public void setAnimationOffsetX(float f) {
        if (this.Jd != f) {
            this.Jd = f;
            f4();
        }
    }

    public void setAvatar(ca7 ca7Var) {
        if (ca7Var != null) {
            if (!this.I6 && !i2()) {
                this.Aa = null;
                return;
            }
            Drawable drawable = ca7Var.m2;
            ImageReceiver imageReceiver = this.C7;
            if (drawable != null) {
                imageReceiver.g0(drawable);
                return;
            }
            TLRPC.User user = this.ya;
            zc0 zc0Var = this.D7;
            if (user != null) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                if (userProfilePhoto != null) {
                    this.Aa = userProfilePhoto.photo_small;
                } else {
                    this.Aa = null;
                }
                zc0Var.q(user);
                imageReceiver.V(this.ya, zc0Var, null, ae6.e(360928), 1, false);
                return;
            }
            TLRPC.Chat chat = this.za;
            if (chat != null) {
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (chatPhoto != null) {
                    this.Aa = chatPhoto.photo_small;
                } else {
                    this.Aa = null;
                }
                if (chat.signature_profiles && ca7.B0(ca7Var.k) != 1271266957) {
                    long n = fi3.n(ca7Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = ca7Var.K1;
                    if (i >= 0) {
                        TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(n));
                        zc0Var.q(X1);
                        imageReceiver.U(X1, zc0Var, null);
                        return;
                    }
                    TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-n));
                    zc0Var.p(M0);
                    imageReceiver.U(M0, zc0Var, null);
                    return;
                }
                zc0Var.p(this.za);
                imageReceiver.U(this.za, zc0Var, null);
            } else if (ca7Var.r4()) {
                TLRPC.Photo photo = ca7Var.V0;
                if (photo != null) {
                    imageReceiver.d0(vs5.i(gf4.x(photo.sizes, am.M(50.0f), false, null, true), ca7Var.V0), "50_50", zc0Var, null, null, 0);
                }
            } else {
                this.Aa = null;
                zc0Var.j(ca7Var.a1(), null, null, null);
                imageReceiver.d0(null, null, zc0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.setBackgroundTopY(boolean):void");
    }

    public void setDelegate(nd2 nd2Var) {
        this.hb = nd2Var;
    }

    public void setDrawSelectionBackground(boolean z) {
        if (this.j1 != z) {
            this.j1 = z;
            invalidate();
        }
    }

    public void setEnterTransitionInProgress(boolean z) {
        this.x = z;
        invalidate();
    }

    public void setFullyDraw(boolean z) {
        this.J0 = z;
    }

    public void setHideSideButtonByQuickShare(boolean z) {
        if (this.S8 != z) {
            this.S8 = z;
            boolean z2 = this.d6;
            this.d6 = true;
            invalidate();
            this.d6 = z2;
        }
    }

    public void setHighlighted(boolean z) {
        if (this.z6 != z) {
            this.z6 = z;
            if (z) {
                this.q3 = null;
                this.A6 = false;
                this.B6 = 0;
            } else {
                this.D6 = System.currentTimeMillis();
                this.A6 = true;
                this.B6 = 300;
            }
            Z3();
            if (this.E4) {
                this.G4.o = B2();
            } else {
                this.F4.p = B2();
            }
            invalidate();
            if (getParent() != null) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setImageCoords(RectF rectF) {
        y3(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public void setInstantButtonPressed(boolean z) {
        e61 e61Var = this.G2;
        if (e61Var == null) {
            e61Var = new e61(this);
            this.G2 = e61Var;
        }
        this.F2 = z;
        e61Var.c(z);
    }

    public void setInvalidateListener(Runnable runnable) {
        this.Vc = runnable;
    }

    public void setInvalidateSpoilersParent(boolean z) {
        this.m0 = z;
    }

    public void setInvalidatesParent(boolean z) {
        this.d6 = z;
    }

    public void setIsUpdating(boolean z) {
        this.O0 = true;
    }

    public void setMessageObjectInternal(defpackage.ca7 r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.setMessageObjectInternal(ca7):void");
    }

    public void setOverrideInvalidate(Runnable runnable) {
        this.Uc = runnable;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        Z3();
        if (this.E4) {
            this.G4.o = B2();
        } else {
            this.F4.p = B2();
        }
        invalidate();
    }

    public void setResourcesProvider(ewb ewbVar) {
        this.fc = ewbVar;
        RadialProgress2 radialProgress2 = this.P0;
        if (radialProgress2 != null) {
            radialProgress2.F = ewbVar;
        }
        RadialProgress2 radialProgress22 = this.Q0;
        if (radialProgress22 != null) {
            radialProgress22.F = ewbVar;
        }
        xv9 xv9Var = this.f3;
        if (xv9Var != null) {
            xv9Var.n = ewbVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.Ld = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        ah4.a(this, z);
    }

    public void setScrimReaction(Integer num) {
        this.N.z = num;
    }

    public void setSelectedBackgroundProgress(float f) {
        this.ob = f;
        invalidate();
    }

    public void setShowTopic(boolean z) {
        if (this.cd != z) {
            this.cd = z;
            t2();
            invalidate();
        }
    }

    public void setSlidingOffset(float f) {
        if (this.Id != f) {
            this.Id = f;
            f4();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.ic;
            if (i >= arrayList.size()) {
                break;
            }
            ((qxa) arrayList.get(i)).invalidateSelf();
            i++;
        }
        aa7 aa7Var = this.o3;
        if (aa7Var != null && aa7Var.f != null) {
            for (int i2 = 0; i2 < this.o3.f.size(); i2++) {
                z97 z97Var = (z97) this.o3.f.get(i2);
                for (int i3 = 0; i3 < z97Var.y.size(); i3++) {
                    ((qxa) z97Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            for (int i4 = 0; i4 < getMessageObject().B2.size(); i4++) {
                z97 z97Var2 = (z97) getMessageObject().B2.get(i4);
                for (int i5 = 0; i5 < z97Var2.y.size(); i5++) {
                    ((qxa) z97Var2.y.get(i5)).invalidateSelf();
                }
            }
        }
    }

    public void setTimeAlpha(float f) {
        this.m4 = f;
    }

    @Override
    public void setTranslationX(float f) {
        super.setTranslationX(f);
    }

    public final void t0(td2 td2Var) {
        pxa pxaVar;
        if (td2Var != null && (pxaVar = td2Var.fa) != null) {
            int i = (Integer) pxaVar.k.get(td2Var);
            if (i == null) {
                i = 0;
            }
            this.ga = i;
            pxa pxaVar2 = this.fa;
            if (pxaVar2 != null) {
                pxaVar2.k.put(this, i);
            }
        }
    }

    public final void t1(Canvas canvas, us9 us9Var, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (us9Var != null && f > 0.0f && us9Var.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.n0, this.t0);
            us9Var.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final void t2() {
        nd2 nd2Var = this.hb;
        if (nd2Var != null && nd2Var.f()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void t3(byte[] bArr) {
        ca7 ca7Var = this.T5;
        if (ca7Var == null) {
            ca7Var = this.S5;
        }
        if (ca7Var == null) {
            this.q3 = null;
            return;
        }
        k99 k99Var = this.q3;
        if (k99Var == null || !k99Var.f || !Arrays.equals(k99Var.g, bArr)) {
            this.q3 = new k99(this, ca7Var.f1(), bArr);
        }
        this.A0 = true;
    }

    public final void u0(td2 td2Var) {
        td2Var.F3(this.Hc, this.Jc, this.Kc, this.Lc, this.Mc, this.K0, this.L0, this.sb, this.tb, this.Ic);
    }

    public final void u1(Canvas canvas) {
        float f;
        boolean z;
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
        if (this.Ob) {
            f = am.M(4.0f);
        } else {
            f = 0.0f;
        }
        boolean z2 = true;
        if (MediaController.y().I(this.S5) && MediaController.y().H()) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !this.Wb) {
            z2 = false;
        }
        float f11 = this.Qb;
        if (z) {
            if (f11 != 1.0f) {
                float f12 = f11 + 0.07272727f;
                this.Qb = f12;
                if (f12 > 1.0f) {
                    this.Qb = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f11 != 0.0f) {
            float f13 = f11 - 0.10666667f;
            this.Qb = f13;
            if (f13 < 0.0f) {
                this.Qb = 0.0f;
            } else {
                invalidate();
            }
        }
        float f14 = this.Rb;
        if (z2) {
            if (f14 != 1.0f) {
                float f15 = f14 + 0.10666667f;
                this.Rb = f15;
                if (f15 > 1.0f) {
                    this.Rb = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f14 != 0.0f) {
            float f16 = f14 - 0.10666667f;
            this.Rb = f16;
            if (f16 < 0.0f) {
                this.Rb = 0.0f;
            } else {
                invalidate();
            }
        }
        if (z) {
            f2 = am.H.getInterpolation(this.Qb);
        } else {
            f2 = this.Qb;
        }
        ae2 ae2Var = this.xb;
        if (ae2Var.l2) {
            boolean z3 = this.Ob;
            float f17 = ae2Var.L1;
            if (!z3) {
                f17 = 1.0f - f17;
            }
            f = am.M(4.0f) * f17;
        }
        float M = (am.M(16.0f) * f2) + f;
        int i2 = (this.Qb > 0.0f ? 1 : (this.Qb == 0.0f ? 0 : -1));
        gm gmVar = this.T0;
        if (i2 > 0) {
            float f18 = gmVar.N0 / 2.0f;
            op9 op9Var = jwb.sm;
            if (op9Var == null) {
                op9Var = new op9((byte) 2, false);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, vo2.o(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                op9Var.b = radialGradient;
                Paint paint = new Paint();
                op9Var.c = paint;
                op9Var.d = new Matrix();
                paint.setShader(radialGradient);
                jwb.sm = op9Var;
            }
            float r = gmVar.r();
            float s = gmVar.s();
            float f19 = this.Qb;
            Paint paint2 = (Paint) op9Var.c;
            f5 = 255.0f;
            Matrix matrix = (Matrix) op9Var.d;
            f3 = 2.0f;
            f4 = 0.10666667f;
            if (((int) r) + (((int) s) << 12) + (((int) f18) << 24) != 0) {
                matrix.reset();
                float f20 = f18 / 100.0f;
                matrix.setTranslate(r, s);
                matrix.preScale(f20, f20);
                ((RadialGradient) op9Var.b).setLocalMatrix(matrix);
            }
            paint2.setAlpha((int) (f19 * 255.0f));
            canvas.drawCircle(r, s, f18, paint2);
        } else {
            f3 = 2.0f;
            f4 = 0.10666667f;
            f5 = 255.0f;
        }
        float O = am.O(1.5f) + gmVar.L0 + M;
        float O2 = am.O(1.5f) + gmVar.M0 + M;
        float w = (gmVar.w() - am.O(1.5f)) - M;
        float x = (gmVar.x() - am.O(1.5f)) - M;
        RectF rectF = this.e4;
        rectF.set(O, O2, w, x);
        if (this.Pb == 1.0f && (this.Q1 || getVideoTranscriptionProgress() <= 0.0f)) {
            i = -1;
        } else {
            int alpha = jwb.k2.getAlpha();
            Paint paint3 = jwb.k2;
            float f21 = this.Pb;
            if (!this.Q1) {
                f6 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f6 = 1.0f;
            }
            paint3.setAlpha((int) (f21 * f6 * alpha));
            i = alpha;
        }
        zmc zmcVar = this.dc;
        if (zmcVar != null && zmcVar.j) {
            float f22 = gmVar.L0;
            float f23 = gmVar.M0;
            zmcVar.setBounds((int) f22, (int) f23, (int) (f22 + gmVar.N0), (int) (f23 + gmVar.O0));
            this.dc.draw(canvas);
        }
        int alpha2 = jwb.k2.getAlpha();
        float strokeWidth = jwb.k2.getStrokeWidth();
        if (this.Pb == 1.0f) {
            f7 = this.S5.b0;
        } else {
            f7 = this.Zb;
        }
        if (f2 > 0.0f) {
            float width = rectF.width() / f3;
            jwb.k2.setStrokeWidth((0.5f * strokeWidth * this.Qb) + strokeWidth);
            jwb.k2.setAlpha((int) (alpha2 * this.Qb * 0.3f));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, jwb.k2);
            jwb.k2.setAlpha(alpha2);
            double d = ((-360.0f) * f7) + 180.0f;
            f8 = 0.0f;
            float f24 = f2;
            double d2 = width;
            this.Ub = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
            this.Vb = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            jwb.m2.setColor(-1);
            Paint paint4 = jwb.m2;
            float min = Math.min(1.0f, f24) * f5;
            if (!this.Q1) {
                f10 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f10 = 1.0f;
            }
            paint4.setAlpha((int) (min * f10));
            canvas.drawCircle(this.Ub, this.Vb, (am.M(3.0f) * this.Rb) + (am.M(5.0f) * f24) + am.M(3.0f), jwb.m2);
        } else {
            f8 = 0.0f;
        }
        float f25 = this.Yb;
        if (f25 != f8) {
            float f26 = f25 - f4;
            this.Yb = f26;
            if (f26 < f8) {
                f9 = f8;
                this.Yb = f9;
            } else {
                f9 = f8;
                invalidate();
            }
        } else {
            f9 = f8;
        }
        if (this.Yb != f9) {
            if (i == -1) {
                i = jwb.k2.getAlpha();
            }
            float f27 = alpha2;
            jwb.k2.setAlpha((int) ((1.0f - this.Yb) * f27));
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, jwb.k2);
            jwb.k2.setAlpha((int) (f27 * this.Yb));
            canvas.drawArc(rectF, -90.0f, this.Xb * 360.0f, false, jwb.k2);
            i = i;
        } else {
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, jwb.k2);
        }
        if (i != -1) {
            jwb.k2.setAlpha(i);
        }
        jwb.k2.setStrokeWidth(strokeWidth);
    }

    public final void u2() {
        if (this.K != null && getParent() != null) {
            ((ViewGroup) getParent()).invalidate();
        }
        invalidate();
    }

    public final void u3(CharacterStyle characterStyle) {
        int i;
        int i2;
        int i3;
        int i4;
        ca7 ca7Var = this.T5;
        if (ca7Var == null) {
            ca7Var = this.S5;
        }
        this.A0 = false;
        ArrayList arrayList = this.z4;
        if (ca7Var != null && ca7Var.k.message != null && characterStyle != null) {
            if (this.o3 != null && !TextUtils.isEmpty(ca7Var.z)) {
                CharSequence charSequence = ca7Var.z;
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
                        for (int i6 = 0; i6 < this.o3.f.size(); i6++) {
                            z97 z97Var = (z97) this.o3.f.get(i6);
                            if (i4 >= z97Var.n && i4 < z97Var.r) {
                                this.z0 = i6;
                                this.A0 = false;
                                k3();
                                try {
                                    xb6 e3 = e3();
                                    e3.d(z97Var.e, i4, 0.0f);
                                    z97Var.e.getSelectionPath(i4, i3, e3);
                                    if (i3 >= z97Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.o3.f.size(); i7++) {
                                            z97 z97Var2 = (z97) this.o3.f.get(i7);
                                            int i8 = z97Var2.r - z97Var2.n;
                                            xb6 e32 = e3();
                                            e32.d(z97Var2.e, 0, z97Var2.w);
                                            z97Var2.e.getSelectionPath(0, i3 - z97Var2.n, e32);
                                            if (i3 < (z97Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = ca7Var.v;
            if ((charSequence2 instanceof Spanned) && ca7Var.B2 != null) {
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
                    for (int i10 = 0; i10 < ca7Var.B2.size(); i10++) {
                        z97 z97Var3 = (z97) ca7Var.B2.get(i10);
                        if (i2 >= z97Var3.n && i2 < z97Var3.r) {
                            this.z0 = i10;
                            this.A0 = false;
                            k3();
                            try {
                                xb6 e33 = e3();
                                e33.d(z97Var3.e, i2, 0.0f);
                                z97Var3.e.getSelectionPath(i2, i, e33);
                                if (i >= z97Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < ca7Var.B2.size(); i11++) {
                                        z97 z97Var4 = (z97) ca7Var.B2.get(i11);
                                        int i12 = z97Var4.r - z97Var4.n;
                                        xb6 e34 = e3();
                                        e34.d(z97Var4.e, 0, z97Var4.w);
                                        z97Var4.e.getSelectionPath(0, i - z97Var4.n, e34);
                                        if (i < (z97Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                lf4.g(e2, true);
                            }
                            invalidate();
                            return;
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.z0 = -1;
                this.A0 = false;
                k3();
                invalidate();
            }
        } else if (!arrayList.isEmpty()) {
            this.z0 = -1;
            this.A0 = false;
            k3();
            invalidate();
        }
    }

    public final boolean v() {
        if (this.S5.u2() && !this.S5.O0 && this.ba == 0.0f && this.U0.n() != null) {
            return false;
        }
        return true;
    }

    public final void v0() {
        if (this.m7 == null) {
            this.m7 = new ImageReceiver[3];
            this.n7 = new zc0[3];
            this.o7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.m7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.m7[i].q0(am.M(12.0f));
                    this.n7[i] = new zc0((ewb) null);
                    this.n7[i].s(am.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v1(Canvas canvas, Integer num, float f, boolean z) {
        u97 u97Var = this.L;
        if (u97Var != null) {
            int i = u97Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        tc9 tc9Var = this.N;
        tc9Var.getClass();
        tc9Var.A = f;
        tc9Var.B = z;
        tc9Var.d(canvas, this.xb.L1, num);
    }

    public final boolean v2() {
        x97 x97Var;
        if (w2() && (x97Var = this.K) != null && this.L != null && !x97Var.b && !x97Var.i) {
            return true;
        }
        return false;
    }

    public final void v3(int i) {
        ca7 ca7Var = this.T5;
        if (ca7Var == null) {
            ca7Var = this.S5;
        }
        if (ca7Var == null) {
            this.q3 = null;
            return;
        }
        k99 k99Var = this.q3;
        if (k99Var == null || !k99Var.e || k99Var.c != (-i)) {
            this.q3 = new k99(this, ca7Var.f1(), i);
        }
        this.A0 = true;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        pg0 pg0Var;
        bp8 bp8Var;
        no8 no8Var;
        od2 od2Var;
        od2 od2Var2;
        od2 od2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.I2;
            if (drawable != drawableArr[0] && drawable != this.A3 && drawable != drawableArr[1]) {
                wd2 wd2Var = this.X0;
                if (wd2Var != null) {
                    pg0Var = wd2Var.x;
                } else {
                    pg0Var = null;
                }
                if (drawable == pg0Var || drawable == this.X2 || drawable == this.Za || ((drawable != null && (((od2Var = this.yc) != null && drawable == od2Var.k) || (((od2Var2 = this.zc) != null && drawable == od2Var2.k) || ((od2Var3 = this.fd) != null && drawable == od2Var3.k)))) || ((this.N != null && (drawable instanceof ho)) || (drawable instanceof pg6)))) {
                    return true;
                }
                zd2 zd2Var = this.w2;
                if (zd2Var == null || (no8Var = zd2Var.l) == null || (drawable != no8Var && drawable != no8Var.a)) {
                    ArrayList arrayList = this.S4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        sd2 sd2Var = (sd2) obj;
                        if (sd2Var.w != drawable && ((bp8Var = sd2Var.x) == null || (drawable != bp8Var && drawable != bp8Var.a && drawable != bp8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.w():void");
    }

    public final int w0(int i, ca7 ca7Var) {
        TLRPC.Document F0;
        TLRPC.WebPage webPage;
        boolean z;
        int i2;
        cd2 cd2Var;
        cd2 cd2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = ca7Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            F0 = messageMedia.document;
            this.M1 = F0;
        } else if (ca7Var.D == 0) {
            TLRPC.MessageMedia o1 = ca7.o1(ca7Var.k);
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
            this.M1 = F0;
        } else {
            F0 = ca7Var.F0();
            this.M1 = F0;
        }
        int i4 = 0;
        if (F0 != null) {
            double d = 0.0d;
            if (ca7.Q4(F0)) {
                G1();
                this.L1 = (byte) 3;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.M1.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = this.M1.attributes.get(i5);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                        d = documentAttribute.duration;
                        break;
                    }
                    i5++;
                }
                Typeface typeface = am.a;
                jwb.N2.measureText("00:00");
                this.X6 = i3 - am.M(18.0f);
                b3(ca7Var);
                int M = am.M(174.0f) + this.P9;
                if (!this.Q1) {
                    this.d7 = Math.min(i3, M + ((int) Math.ceil(jwb.N2.measureText(am.h0((int) d, true, false)))));
                }
                this.G4.m = ca7Var;
                return 0;
            } else if (ca7.K4(this.M1)) {
                this.L1 = (byte) 4;
                if (!ca7Var.o5()) {
                    Y3();
                    String j0 = am.j0(this.M1.size, false, false);
                    this.h3 = (int) Math.ceil(jwb.C2.measureText(j0));
                    this.g3 = new StaticLayout(j0, jwb.C2, this.h3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (ca7.K3(this.M1)) {
                G1();
                this.L1 = (byte) 5;
                int M2 = i3 - am.M(92.0f);
                if (M2 < 0) {
                    M2 = am.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(ca7Var.z1(true).replace('\n', ' '), jwb.O2, i6 - am.M(12.0f), truncateAt);
                cd2 cd2Var3 = this.M4;
                TextPaint textPaint = jwb.O2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                cd2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.M4.d.getLineCount() > 0) {
                    this.M4.e = -((int) Math.ceil(cd2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.M4.d.getLineWidth(0);
                    if (am.M(104.0f) + lineWidth > this.d7) {
                        this.d7 = am.M(104.0f) + lineWidth;
                    }
                }
                this.M4.f = new StaticLayout(TextUtils.ellipsize(ca7Var.x1(true).replace('\n', ' '), jwb.P2, i6, truncateAt), jwb.P2, i6, alignment, 1.0f, 0.0f, false);
                if (this.M4.f.getLineCount() > 0) {
                    this.M4.g = -((int) Math.ceil(cd2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.M4.f.getLineWidth(0);
                    if (am.M(104.0f) + lineWidth2 > this.d7) {
                        this.d7 = am.M(104.0f) + lineWidth2;
                    }
                }
                while (true) {
                    if (i4 >= this.M1.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute2 = this.M1.attributes.get(i4);
                    if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                        d = documentAttribute2.duration;
                        break;
                    }
                    i4++;
                }
                int i7 = (int) d;
                int ceil = (int) Math.ceil(jwb.N2.measureText(am.l0(i7, i7)));
                this.X6 = this.d7 - am.M(28.0f);
                return ceil;
            } else if (ca7.t3(this.M1, ca7Var.A2())) {
                this.L1 = (byte) 2;
                if (!ca7Var.o5()) {
                    String M0 = jh6.M0(2131753956, "AttachGif");
                    this.E3 = (int) Math.ceil(jwb.C2.measureText(M0));
                    TextPaint textPaint2 = jwb.C2;
                    int i8 = this.E3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.z3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = am.j0(this.M1.size, false, false);
                    this.h3 = (int) Math.ceil(jwb.C2.measureText(j02));
                    this.g3 = new StaticLayout(j02, jwb.C2, this.h3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.M1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.M1.mime_type.toLowerCase().startsWith("video/mp4"))) || ca7.X2(this.M1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.N1 = z;
                if (!z) {
                    i3 += am.M(30.0f);
                }
                int i9 = i3;
                this.L1 = (byte) 1;
                String C = gf4.C(this.M1);
                if (C.length() == 0) {
                    C = jh6.M0(2131753960, "AttachDocument");
                }
                StaticLayout c = u8b.c(C, jwb.G2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
                this.g3 = c;
                this.i3 = Integer.MIN_VALUE;
                if (c != null && c.getLineCount() > 0) {
                    int i10 = 0;
                    for (int i11 = 0; i11 < this.g3.getLineCount(); i11++) {
                        i10 = Math.max(i10, (int) Math.ceil(this.g3.getLineWidth(i11)));
                        this.i3 = Math.max(this.i3, (int) Math.ceil(-this.g3.getLineLeft(i11)));
                    }
                    i2 = Math.min(i9, i10);
                } else {
                    this.i3 = 0;
                    i2 = i9;
                }
                int min = Math.min(i9 - am.M(30.0f), (int) Math.ceil(jwb.C2.measureText("000.0 mm / ".concat(am.j0(this.M1.size, false, false)))));
                this.E3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(am.j0(this.M1.size, false, false) + " " + gf4.B(this.M1), jwb.C2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.E3 < 0) {
                        this.E3 = am.M(10.0f);
                    }
                    this.z3 = new StaticLayout(ellipsize2, jwb.C2, this.E3 + am.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                if (this.N1) {
                    this.g4 = gf4.x(ca7Var.p0, 320, false, null, false);
                    this.h4 = gf4.x(ca7Var.p0, 40, false, null, false);
                    if (this.S5.y3() || (us3.q(this.c6).l() & 1) == 0) {
                        this.g4 = null;
                    }
                    TLRPC.PhotoSize photoSize2 = this.g4;
                    if (photoSize2 != null && photoSize2 != this.h4) {
                        BitmapDrawable bitmapDrawable = this.S5.I1;
                        if (bitmapDrawable != null) {
                            this.h4 = null;
                            this.i4 = bitmapDrawable;
                        }
                        photoSize = photoSize2;
                    } else {
                        this.g4 = null;
                        gm gmVar = this.T0;
                        gmVar.G0 = true;
                        gmVar.H0 = true;
                    }
                    this.j4 = "86_86_b";
                    this.T0.Z(vs5.f(photoSize, ca7Var.n0), "86_86", vs5.f(this.h4, ca7Var.n0), this.j4, this.i4, 0L, null, ca7Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void w1(vu1 vu1Var, Canvas canvas, int i, Integer num, float f) {
        u97 u97Var = this.L;
        if (u97Var != null) {
            int i2 = u97Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        tc9 tc9Var = this.N;
        tc9Var.getClass();
        tc9Var.A = f;
        tc9Var.f(vu1Var, canvas, i, num);
    }

    public final boolean w2() {
        ca7 ca7Var;
        if (x2() && (ca7Var = this.S5) != null && !ca7Var.P3()) {
            return true;
        }
        return false;
    }

    public final void w3(String str) {
        x3(false, -1, str, false);
    }

    public final void x() {
        y(getX(), this.qb, getMeasuredWidth(), this.rb);
    }

    public final void x1(Canvas canvas, RectF rectF, float f) {
        String str;
        x();
        if (this.W8) {
            str = "paintChatActionBackgroundSelected";
        } else {
            str = "paintChatActionBackground";
        }
        canvas.drawRoundRect(rectF, f, f, e2(str));
        if (k2()) {
            canvas.drawRoundRect(rectF, f, f, jwb.h2);
        }
    }

    public final boolean x2() {
        ca7 ca7Var = this.S5;
        if (ca7Var != null) {
            return ca7Var.Q2();
        }
        return jwb.i1(this.fc);
    }

    public final boolean x3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.x3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final void y(float f, float f2, int i, int i2) {
        ewb ewbVar = this.fc;
        int i3 = this.V;
        if (ewbVar != null) {
            ewbVar.c(f, f2 + i3 + this.f0 + this.h0, i, i2);
        } else {
            jwb.q(f, f2 + i3 + this.f0 + this.h0, i, i2);
        }
    }

    public final void y1(Canvas canvas, boolean z) {
        float f;
        float f2;
        boolean z2;
        int i;
        float f3;
        float M;
        float f4;
        float f5;
        x97 x97Var;
        if ((!this.S8 || z) && this.T8 != 0) {
            u97 u97Var = this.L;
            if (u97Var == null || (x97Var = this.K) == null || !x97Var.i || u97Var.h) {
                boolean P3 = this.S5.P3();
                ae2 ae2Var = this.xb;
                if (P3) {
                    float M2 = ae2Var.j1 - am.M(40.0f);
                    this.f9 = M2;
                    x97 x97Var2 = this.K;
                    if (x97Var2 != null) {
                        this.f9 = (x97Var2.m.e - this.Jd) + M2;
                    }
                } else {
                    float M3 = am.M(8.0f) + ae2Var.k1;
                    this.f9 = M3;
                    x97 x97Var3 = this.K;
                    if (x97Var3 != null) {
                        this.f9 = (x97Var3.m.g - this.Jd) + M3;
                    }
                    if (w2()) {
                        this.f9 = Math.min(this.f9, getCompactRight() - am.M(32.0f));
                    }
                }
                float f6 = 0.0f;
                if (this.T8 == 4) {
                    this.g9 = am.M(6.0f);
                } else {
                    float M4 = (this.g7 + ae2Var.j0) - am.M(41.0f);
                    this.g9 = M4;
                    ca7 ca7Var = this.S5;
                    if (ca7Var.D == 19 && ca7Var.v2 < this.Q9) {
                        M4 -= am.M(22.0f);
                        this.g9 = M4;
                    }
                    x97 x97Var4 = this.K;
                    if (x97Var4 != null) {
                        w97 w97Var = x97Var4.m;
                        float f7 = M4 + w97Var.h;
                        this.g9 = f7;
                        if (w97Var.j) {
                            this.g9 = f7 - getTranslationY();
                        }
                    }
                    if (this.S5.Q5()) {
                        tc9 tc9Var = this.N;
                        tc9Var.getClass();
                        if (this.Nb) {
                            this.g9 -= (1.0f - getVideoTranscriptionProgress()) * tc9Var.i(ae2Var.L1);
                        } else if (tc9Var.a > 0.0f) {
                            this.g9 -= tc9Var.i(ae2Var.L1);
                        }
                    }
                }
                if (this.T8 != 4) {
                    float M5 = ((this.g7 + ae2Var.j0) - am.M(32.0f)) / 2.0f;
                    if (this.g9 < M5) {
                        this.g9 = M5;
                    }
                }
                if (this.S5.D == 19) {
                    if (this.T8 == 3 && this.p7 != null) {
                        f5 = am.M(18.0f);
                        this.g9 = f5;
                    } else {
                        this.g9 = 0.0f;
                        f5 = 0.0f;
                    }
                    this.g9 = f5 + this.jb;
                }
                if (!this.S5.P3() && this.Nb && !this.Q1) {
                    if (this.I6) {
                        M = (am.e3(this.Z6, x2()) - am.u) * 0.7f;
                    } else {
                        M = am.M(50.0f);
                    }
                    if (this.Ob) {
                        f4 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f4 = 0.0f;
                    }
                    if (this.Ob) {
                        f6 = am.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (ae2Var.l2) {
                        boolean z3 = this.Ob;
                        float f8 = ae2Var.L1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        f4 = (1.0f - getVideoTranscriptionProgress()) * f8 * M;
                        boolean z4 = this.Ob;
                        float f9 = ae2Var.L1;
                        if (!z4) {
                            f9 = 1.0f - f9;
                        }
                        f6 = (1.0f - getVideoTranscriptionProgress()) * f9 * am.M(28.0f);
                    }
                    this.f9 -= f4;
                    this.g9 -= f6;
                    if (w2()) {
                        float compactRight = getCompactRight() - am.M(32.0f);
                        this.f9 = am.U1(Math.min(this.T0.w() + am.M(8.0f), compactRight), Math.min(this.f9 + f4, compactRight), getVideoTranscriptionProgress());
                    }
                }
                this.U8 = true;
                if (this.T8 == 3) {
                    if (!this.x || ca7.R4(this.S5.k)) {
                        V0(canvas, 1.0f);
                        return;
                    }
                    return;
                }
                float f10 = this.f9;
                float f11 = this.g9;
                float M6 = am.M(32.0f) + f10;
                float f12 = this.g9;
                if (this.V8 == 5) {
                    f = 64.0f;
                } else {
                    f = 32.0f;
                }
                RectF rectF = this.e4;
                rectF.set(f10, f11, M6, f12 + am.M(f));
                if (rectF.right >= getMeasuredWidth()) {
                    this.U8 = false;
                    return;
                }
                int i2 = (int) ((1.0f - this.y.e) * 255.0f);
                if (i2 != 255) {
                    float f13 = this.f9;
                    f2 = 32.0f;
                    z2 = false;
                    i = canvas.saveLayerAlpha(f13, this.g9, am.M(32.0f) + f13, this.g9 + am.M(64.0f), i2);
                } else {
                    f2 = 32.0f;
                    z2 = false;
                    i = -1;
                }
                x();
                String str = "paintChatActionBackground";
                if (this.T8 == 4 && this.V8 == 5 && this.W8) {
                    Path path = this.b9;
                    if (path == null) {
                        this.b9 = new Path();
                    } else {
                        path.rewind();
                    }
                    Path path2 = this.c9;
                    if (path2 == null) {
                        this.c9 = new Path();
                    } else {
                        path2.rewind();
                    }
                    boolean z5 = z2;
                    if (this.d9 == null) {
                        float[] fArr = new float[8];
                        this.d9 = fArr;
                        f3 = 2.0f;
                        float M7 = am.M(16.0f);
                        fArr[3] = M7;
                        fArr[2] = M7;
                        fArr[1] = M7;
                        fArr[z5 ? 1 : 0] = M7;
                    } else {
                        f3 = 2.0f;
                    }
                    if (this.e9 == null) {
                        this.e9 = r3;
                        float M8 = am.M(16.0f);
                        float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                    }
                    RectF rectF2 = am.P;
                    float f14 = this.f9;
                    rectF2.set(f14, this.g9, am.M(f2) + f14, this.g9 + am.M(f2));
                    Path path3 = this.b9;
                    float[] fArr3 = this.d9;
                    Path.Direction direction = Path.Direction.CW;
                    path3.addRoundRect(rectF2, fArr3, direction);
                    rectF2.set(this.f9, this.g9 + am.M(f2), this.f9 + am.M(f2), this.g9 + am.M(64.0f));
                    this.c9.addRoundRect(rectF2, this.e9, direction);
                    byte b = this.Z8;
                    Path path4 = this.b9;
                    if (b == 4) {
                        canvas.drawPath(path4, e2("paintChatActionBackgroundSelected"));
                        canvas.drawPath(this.c9, e2("paintChatActionBackground"));
                    } else {
                        canvas.drawPath(path4, e2("paintChatActionBackground"));
                        canvas.drawPath(this.c9, e2("paintChatActionBackgroundSelected"));
                    }
                } else {
                    f3 = 2.0f;
                    float M9 = am.M(16.0f);
                    float M10 = am.M(16.0f);
                    if (this.W8) {
                        str = "paintChatActionBackgroundSelected";
                    }
                    canvas.drawRoundRect(rectF, M9, M10, e2(str));
                }
                if (k2()) {
                    canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), jwb.h2);
                }
                byte b2 = this.T8;
                if (b2 == 2) {
                    Drawable d2 = d2("drawableGoIcon");
                    rg0.t(d2, (this.f9 + am.M(16.0f)) - (d2.getIntrinsicWidth() / f3), (this.g9 + am.M(16.0f)) - (d2.getIntrinsicHeight() / f3));
                    d2.draw(canvas);
                } else {
                    float f15 = this.f9;
                    if (b2 == 4) {
                        int M11 = (int) (f15 + am.M(16.0f));
                        int M12 = (int) (this.g9 + am.M(16.0f));
                        Drawable d22 = d2("drawableCloseIcon");
                        int intrinsicWidth = d22.getIntrinsicWidth() / 2;
                        int intrinsicHeight = d22.getIntrinsicHeight() / 2;
                        d22.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                        rg0.t(d22, this.f9 + am.M(4.0f), this.g9 + am.M(4.0f));
                        canvas.save();
                        canvas.scale(0.65f, 0.65f, d22.getBounds().centerX(), d22.getBounds().centerY());
                        d22.draw(canvas);
                        canvas.restore();
                        if (this.V8 == 5) {
                            Drawable d23 = d2("drawableMoreIcon");
                            int intrinsicWidth2 = d23.getIntrinsicWidth() / 2;
                            int intrinsicHeight2 = d23.getIntrinsicHeight() / 2;
                            d23.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                            rg0.t(d23, this.f9 + am.M(4.0f), this.g9 + am.M(34.0f));
                            d23.draw(canvas);
                        }
                    } else {
                        int M13 = (int) (f15 + am.M(16.0f));
                        int M14 = (int) (this.g9 + am.M(16.0f));
                        Drawable d24 = d2("drawableShareIcon");
                        int intrinsicWidth3 = d24.getIntrinsicWidth() / 2;
                        int intrinsicHeight3 = d24.getIntrinsicHeight() / 2;
                        d24.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                        rg0.t(d24, this.f9 + am.M(4.0f), this.g9 + am.M(4.0f));
                        d24.draw(canvas);
                    }
                }
                if (i != -1) {
                    canvas.restoreToCount(i);
                }
            }
        }
    }

    public final boolean y2() {
        ca7 ca7Var;
        int i;
        if (w2() && !this.E && (i = (ca7Var = this.S5).D) != 16 && i != 27 && !ca7Var.h3() && !this.S5.r4()) {
            ca7 ca7Var2 = this.S5;
            if (ca7Var2.G != null || ca7Var2.a1() != 0 || this.S5.k.post) {
                u97 u97Var = this.L;
                if (u97Var == null || (u97Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void y3(float f, float f2, float f3, float f4) {
        gm gmVar = this.T0;
        gmVar.i0(f, f2, f3, f4);
        byte b = this.L1;
        if (b != 4 && b != 2) {
            return;
        }
        this.O3 = (int) (gmVar.L0 + am.M(8.0f));
        int M = (int) (gmVar.M0 + am.M(8.0f));
        this.P3 = M;
        int i = this.O3;
        int M2 = am.M(24.0f) + this.P3;
        this.Q0.p(i, M, am.M(24.0f) + i, M2);
        this.M3 = (int) kq1.y(gmVar.N0, am.M(48.0f), 2.0f, f);
        int y = (int) kq1.y(gmVar.O0, am.M(48.0f), 2.0f, gmVar.M0);
        this.N3 = y;
        int i2 = this.M3;
        int i3 = this.N3;
        this.P0.p(i2, y, am.M(48.0f) + i2, am.M(48.0f) + i3);
    }

    public final void z(int i, int i2, int i3) {
        int l1;
        boolean z;
        int i4;
        boolean z2;
        us9 us9Var;
        boolean z3;
        if (this.S5.r4()) {
            this.d7 = am.M(31.0f) + i3;
        } else if (i4()) {
            this.d7 = am.M(31.0f) + i3;
        } else {
            tc9 tc9Var = this.N;
            if (!tc9Var.p) {
                l1 = tc9Var.r;
            } else {
                l1 = this.S5.l1();
            }
            boolean z4 = false;
            if (!tc9Var.p) {
                if (i - l1 >= i2 && !this.S5.w2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.T1) {
                    this.u0 = am.M(14.0f) + this.u0;
                }
            } else if ((this.u1 || ((!this.Q1 || this.S5.r4()) && !j2() && !this.R1 && !this.S1 && !this.T1)) && i - l1 >= i2 && !this.S5.w2) {
                z = false;
            } else {
                z = true;
            }
            if (this.S5.G4()) {
                z = true;
            }
            if (tc9Var.p && (us9Var = this.S5.y2) != null) {
                ArrayList arrayList = us9Var.h;
                ArrayList arrayList2 = us9Var.g;
                if (!arrayList2.isEmpty() && !us9Var.d && !us9Var.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((nr9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((qr9) j10.g(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            ca7 ca7Var = this.S5;
            if ((ca7Var.F2 && tc9Var.p) || ((ca7Var.J2 && tc9Var.p) || ca7Var.w3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (tc9Var.p && T2() && !TextUtils.isEmpty(this.S5.z) && !this.v1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2()) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.u0 = am.M(i4) + this.u0;
                    this.e7 = true;
                }
                int M = am.M(31.0f) + Math.max(i3, l1);
                this.d7 = M;
                boolean P3 = this.S5.P3();
                int i6 = this.P9;
                if (P3) {
                    i6 += am.M(17.0f);
                }
                this.d7 = xz6.e(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - l1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.d7 = am.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.d7 = am.M(31.0f) + Math.max(i3, l1 + i2);
                }
            }
            if (w2()) {
                this.d7 = am.M(31.0f) + i;
            }
        }
    }

    public final void z0() {
        float f;
        float f2;
        int i;
        int measureText;
        boolean z;
        if (this.t2) {
            C0(0);
        }
        if (this.t2 && this.q2 == null) {
            this.C2 = am.M(33.0f);
            CharSequence charSequence = this.y2;
            if (charSequence == null) {
                byte b = this.x2;
                if (b == 12) {
                    charSequence = jh6.M0(2131747466, null);
                } else if (b == 1) {
                    charSequence = jh6.M0(2131747470, null);
                } else if (b == 29) {
                    charSequence = jh6.M0(2131747467, null);
                } else if (b == 13) {
                    charSequence = jh6.M0(2131745251, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = jh6.M0(2131747444, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = jh6.M0(2131747474, null);
                } else if (b == 10) {
                    charSequence = jh6.M0(2131747471, null);
                } else if (b == 2) {
                    charSequence = jh6.M0(2131747458, null);
                } else if (b == 3) {
                    charSequence = jh6.M0(2131747445, null);
                } else if (b == 5) {
                    charSequence = jh6.M0(2131743127, null);
                } else if (b == 6) {
                    charSequence = jh6.M0(2131747472, null);
                } else if (b == 7) {
                    charSequence = jh6.M0(2131747442, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = jh6.M0(2131742938, null);
                    } else if (b == 14) {
                        charSequence = jh6.M0(2131743129, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = jh6.M0(2131752893, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = jh6.M0(2131747447, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = jh6.M0(2131743112, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = jh6.M0(2131753333, null);
                        } else if (b == 20) {
                            charSequence = jh6.M0(2131747462, null);
                        } else if (b == 21) {
                            charSequence = jh6.M0(2131754215, null);
                        } else if (b == 23) {
                            charSequence = jh6.M0(2131747443, null);
                        } else if (b == 24) {
                            charSequence = jh6.M0(2131747465, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.Ud;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.c6).getCurrentTime()) {
                                    charSequence = jh6.M0(2131747459, null);
                                    z = false;
                                } else {
                                    if (this.Ud.sold_out) {
                                        charSequence = jh6.M0(2131747460, null);
                                    } else {
                                        charSequence = jh6.M0(2131747461, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new wo2(2131231122, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = jh6.M0(2131747441, null);
                            }
                        } else if (b == 27) {
                            charSequence = jh6.M0(2131748810, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = jh6.M0(2131743128, null);
                        } else {
                            charSequence = jh6.M0(2131748923, null);
                        }
                    } else {
                        charSequence = jh6.M0(2131753603, null);
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) ca7.o1(this.S5.k).webpage;
                    if (tL_webPage != null && tL_webPage.url.contains("voicechat=")) {
                        charSequence = jh6.M0(2131742937, null);
                    } else {
                        charSequence = jh6.M0(2131742938, null);
                    }
                }
            }
            if (this.S5.r4() && this.d7 < (measureText = (int) (jwb.M2.measureText(charSequence, 0, charSequence.length()) + am.M(75.0f)))) {
                this.d7 = measureText;
            }
            int M = this.d7 - am.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, jwb.M2, M, TextUtils.TruncateAt.END), jwb.M2, am.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q2 = staticLayout;
            int lineCount = staticLayout.getLineCount();
            float f3 = 0.0f;
            if (lineCount > 0) {
                f = this.q2.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.r2 = f;
            if (this.q2.getLineCount() > 0) {
                f3 = this.q2.getLineLeft(0);
            }
            this.s2 = f3;
            int i2 = this.d7;
            byte b2 = this.x2;
            if (b2 != 82 && b2 != 81 && b2 != 80 && b2 != 84 && b2 != 83) {
                f2 = 34.0f;
            } else {
                f2 = 13.0f;
            }
            this.C2 = i2 - am.M(f2);
            int M2 = am.M(46.0f) + this.u0;
            this.u0 = M2;
            if (this.S5.D == 12) {
                this.u0 = am.M(14.0f) + M2;
            }
            if (this.S5.r4()) {
                this.u0 = am.M(2.0f) + this.u0;
            }
            StaticLayout staticLayout2 = this.q2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.C2 - Math.ceil(this.q2.getLineWidth(0)))) / 2;
                if (this.x2 == 0) {
                    i = am.M(8.0f);
                } else {
                    i = 0;
                }
                this.A2 = ceil + i;
                int lineLeft = (int) this.q2.getLineLeft(0);
                this.B2 = lineLeft;
                this.A2 += -lineLeft;
            }
        }
    }

    public final void z1(Canvas canvas, aa7 aa7Var, Path path, boolean z, float f, float f2, float f3) {
        CornerPathEffect cornerPathEffect;
        float f4;
        int i;
        if (!path.isEmpty() && f2 > 0.0f) {
            RectF rectF = this.kd;
            path.computeBounds(rectF, false);
            canvas.save();
            canvas.scale(f, f, rectF.centerX(), rectF.centerY());
            this.ld.setColor(jwb.r1(f2 * f3, this.rd));
            Paint paint = this.ld;
            if (z) {
                cornerPathEffect = xb6.c();
            } else {
                cornerPathEffect = null;
            }
            paint.setPathEffect(cornerPathEffect);
            canvas.drawPath(path, this.ld);
            canvas.clipRect(rectF);
            canvas.clipPath(path);
            float f5 = 1.0f / f;
            canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
            ArrayList arrayList = aa7Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                z97 z97Var = (z97) obj;
                StaticLayout staticLayout = z97Var.e;
                if (staticLayout != null) {
                    TextPaint paint2 = staticLayout.getPaint();
                    int color = paint2.getColor();
                    paint2.setColor(jwb.r1(f3, vo2.f(f2, vo2.o(color, 255), this.sd)));
                    canvas.save();
                    if (z97Var.n()) {
                        float f6 = aa7Var.e;
                        if (z97Var.J) {
                            i = am.M(10.0f);
                        } else {
                            i = 0;
                        }
                        f4 = f6 - i;
                    } else {
                        f4 = 0.0f;
                    }
                    canvas.translate(-f4, z97Var.r(aa7Var.f, this.xb) + this.Zc + z97Var.f);
                    z97Var.e.draw(canvas);
                    canvas.restore();
                    paint2.setColor(color);
                }
            }
            canvas.restore();
        }
    }

    public final boolean z2() {
        if (this.S5 != null && this.K == null && !this.D5 && y2() && J2()) {
            return true;
        }
        return false;
    }

    public final void z3(defpackage.ca7 r116, defpackage.x97 r117, boolean r118, boolean r119, boolean r120, boolean r121) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.z3(ca7, x97, boolean, boolean, boolean, boolean):void");
    }

    @Override
    public final void I(float f, int i) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }

    @Override
    public void invalidate(int i, int i2, int i3, int i4) {
        if (this.S5 != null) {
            Runnable runnable = this.Uc;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Vc;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate(i, i2, i3, i4);
            if (!this.d6 || getParent() == null) {
                return;
            }
            ((View) getParent()).invalidate(((int) getX()) + i, ((int) getY()) + i2, ((int) getX()) + i3, ((int) getY()) + i4);
        }
    }

    public void setBackgroundTopY(int i) {
        int i2;
        int i3;
        b97 b97Var = this.N6;
        int i4 = this.K0;
        int i5 = this.L0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = am.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.M0;
                b97Var.p((int) (i + f), i3, i2, (int) f, this.sb, this.tb, this.E, (this.F && this.xb.A0 == 1.0f) ? false : true);
                b97Var.u = l2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.M0;
        b97Var.p((int) (i + f2), i3, i2, (int) f2, this.sb, this.tb, this.E, (this.F && this.xb.A0 == 1.0f) ? false : true);
        b97Var.u = l2();
    }

    public td2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
