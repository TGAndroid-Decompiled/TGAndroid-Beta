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
public class qd2 extends mg0 implements t5a, xr5, qs3, aub, ut7, wa4, yo5, ry5 {
    public static final float[] Kd = new float[8];
    public static TextPaint Ld;
    public static TextPaint Md;
    public boolean A0;
    public boolean A1;
    public int A2;
    public zn A3;
    public lf6 A4;
    public boolean A5;
    public boolean A6;
    public final Rect A7;
    public int A8;
    public float A9;
    public TLRPC.FileLocation Aa;
    public boolean Ab;
    public ld2 Ac;
    public RectF Ad;
    public boolean B0;
    public boolean B1;
    public int B2;
    public zn B3;
    public ArrayList B4;
    public String B5;
    public int B6;
    public boolean B7;
    public int B8;
    public float B9;
    public String Ba;
    public final zm Bb;
    public Drawable Bc;
    private final Path Bd;
    public final Rect C0;
    public byte C1;
    public int C2;
    public StaticLayout C3;
    public CharacterStyle C4;
    public TLRPC.Message C5;
    public float C6;
    public final ImageReceiver C7;
    public nl8 C8;
    public StaticLayout C9;
    public Object Ca;
    public k54 Cb;
    public final AtomicReference Cc;
    public ColorFilter[] Cd;
    public int D0;
    public float D1;
    public boolean D2;
    public long D3;
    private Path D4;
    public boolean D5;
    public long D6;
    public final uc0 D7;
    public boolean D8;
    public int D9;
    public long Da;
    public boolean Db;
    public long Dc;
    public int[] Dd;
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
    public final ed2 Eb;
    public int Ec;
    public Paint Ed;
    public boolean F;
    public int F0;
    public byte F1;
    public boolean F2;
    public hsb F3;
    public final fd2 F4;
    public int F5;
    public boolean F6;
    public boolean F7;
    public boolean F8;
    public final StaticLayout[] F9;
    public hm Fa;
    public int Fb;
    public int Fc;
    public float Fd;
    public boolean G;
    public int G0;
    public float G1;
    public z51 G2;
    public hsb G3;
    public final a6a G4;
    public boolean G5;
    public boolean G6;
    public boolean G7;
    public boolean G8;
    public int G9;
    public hm Ga;
    public int Gb;
    public int Gc;
    public float Gd;
    public boolean H;
    public int H0;
    public int H1;
    public int H2;
    public hsb H3;
    public final w7 H4;
    public boolean H5;
    public boolean H6;
    public final ImageReceiver H7;
    public int H8;
    public boolean H9;
    public TLRPC.User Ha;
    public float Hb;
    public int Hc;
    public int Hd;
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
    public float Ic;
    public int Id;
    public boolean J;
    public boolean J0;
    public long J1;
    public final od2[] J2;
    public boolean J3;
    public int J4;
    public boolean J5;
    public boolean J6;
    public Drawable[] J7;
    public int J8;
    public int J9;
    public TLRPC.Chat Ja;
    public ValueAnimator Jb;
    public float Jc;
    public TL_stars.StarGift Jd;
    public f97 K;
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
    public r50 Kc;
    public c97 L;
    public int L0;
    public byte L1;
    public final RectF L2;
    public boolean L3;
    public yc2 L4;
    public cd2 L5;
    public int L6;
    public Drawable L7;
    public final RectF L8;
    public final float[] L9;
    public String La;
    public final ed2 Lb;
    public zfa Lc;
    public boolean M;
    public float M0;
    public TLRPC.Document M1;
    public final int[] M2;
    public int M3;
    public zc2 M4;
    public int M5;
    public boolean M6;
    public Drawable M7;
    private final Path M8;
    public float M9;
    public boolean Ma;
    public final SparseArray Mb;
    public boolean Mc;
    public final xb9 N;
    public boolean N0;
    public boolean N1;
    public float N2;
    public int N3;
    public StaticLayout N4;
    public boolean N5;
    public j87 N6;
    public int N7;
    public final float[] N8;
    public float N9;
    public boolean Na;
    public boolean Nb;
    public boolean Nc;
    public final b25 O;
    public boolean O0;
    public uo3 O1;
    public SpannableStringBuilder O2;
    public int O3;
    public double O4;
    public boolean O5;
    public j87 O6;
    public boolean O7;
    public zm O8;
    public StaticLayout O9;
    public boolean Oa;
    public boolean Ob;
    public nn7 Oc;
    public final d25 P;
    public final RadialProgress2 P0;
    public int P1;
    public boolean P2;
    public int P3;
    public int P4;
    public int P5;
    public int P6;
    public boolean P7;
    public ta6 P8;
    public int P9;
    public qm Pa;
    public float Pb;
    public boolean Pc;
    public boolean Q;
    public final RadialProgress2 Q0;
    public boolean Q1;
    public boolean Q2;
    public int Q3;
    public int Q4;
    public axa Q5;
    public int Q6;
    public boolean Q7;
    public lf6 Q8;
    public int Q9;
    public qm Qa;
    public float Qb;
    public final ad2 Qc;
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
    public qm Ra;
    public float Rb;
    public Runnable Rc;
    public hsb S;
    public final int[] S0;
    public boolean S1;
    public boolean S2;
    public boolean S3;
    public final ArrayList S4;
    public k97 S5;
    public int S6;
    public StaticLayout S7;
    public boolean S8;
    public int S9;
    public qm Sa;
    public float Sb;
    public Runnable Sc;
    public ta6 T;
    public final am T0;
    public boolean T1;
    public boolean T2;
    public boolean T3;
    public float T4;
    public k97 T5;
    public int T6;
    public StaticLayout T7;
    public byte T8;
    public CharSequence T9;
    public qm Ta;
    public long Tb;
    public int Tc;
    public CornerPathEffect U;
    public final ImageReceiver U0;
    public boolean U1;
    public int U2;
    public int U3;
    public int U4;
    public f97 U5;
    public boolean U6;
    public final AtomicReference U7;
    public boolean U8;
    public boolean U9;
    public z51 Ua;
    public float Ub;
    public int Uc;
    public int V;
    public ColorMatrixColorFilter V0;
    public int V1;
    public gd2 V2;
    public int V3;
    public int V4;
    public boolean V5;
    public vfc V6;
    public final ImageReceiver V7;
    public byte V8;
    public boolean V9;
    public z51 Va;
    public float Vb;
    public boolean Vc;
    public long W;
    public final uc0 W0;
    public int W1;
    public int W2;
    public int W3;
    public float W4;
    public boolean W5;
    public vfc W6;
    public int W7;
    public boolean W8;
    public Paint W9;
    public z51 Wa;
    public boolean Wb;
    public float Wc;
    public td2 X0;
    public int X1;
    public kg0 X2;
    public int X3;
    public boolean X4;
    public boolean X5;
    public int X6;
    public int X7;
    public boolean X8;
    Path X9;
    public float Xa;
    public float Xb;
    public Paint Xc;
    public uc1 Y0;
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
    public Drawable Yc;
    public Paint Z0;
    public int Z1;
    public boolean Z2;
    public int Z3;
    public boolean Z4;
    public ph5 Z5;
    public boolean Z6;
    public int Z7;
    public byte Z8;
    public final float[] Z9;
    public kg0 Za;
    public float Zb;
    public boolean Zc;
    public hsb a0;
    public d99 a1;
    public int a2;
    public int a3;
    public boolean a4;
    public boolean a5;
    public AnimatorSet a6;
    public boolean a7;
    public int a8;
    public boolean a9;
    public axa aa;
    private Path ab;
    public int ac;
    public ymb ad;
    public ta6 b0;
    public Paint b1;
    public int b2;
    public kg0 b3;
    public boolean b4;
    public boolean b5;
    public final int b6;
    public float b7;
    public int b8;
    private Path b9;
    public float ba;
    public final RectF bb;
    public boolean bc;
    public int bd;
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
    public final i87 cc;
    public ld2 cd;
    public int d0;
    public Paint d1;
    public float d2;
    public kg0 d3;
    public final RectF d4;
    public boolean d5;
    public boolean d6;
    public int d7;
    public int d8;
    public float[] d9;
    public float da;
    public int db;
    public omc dc;
    public StaticLayout dd;
    public boolean e;
    public w5c e0;
    public ibb e1;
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
    public hd2 ec;
    public String ed;
    public boolean f;
    public int f0;
    public boolean f1;
    public StaticLayout f2;
    public final lv9 f3;
    public TLObject f4;
    public int f5;
    public byte[] f6;
    public int f7;
    public boolean f8;
    public float f9;
    public zwa fa;
    public float fb;
    public nvb fc;
    public ta6 fd;
    public vmb g0;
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
    private final Path gd;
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
    public kd2 hb;
    public final f27 hc;
    public final RectF hd;
    public long i0;
    public boolean i1;
    public float i2;
    public int i3;
    public BitmapDrawable i4;
    public boolean i5;
    public boolean i6;
    public xt5 i7;
    public boolean i8;
    public float i9;
    public float[] ia;
    public final b87 ib;
    public final ArrayList ic;
    public Paint id;
    public int j0;
    public boolean j1;
    public float j2;
    public boolean j3;
    public String j4;
    public float j5;
    public boolean j6;
    public lf6 j7;
    public zm j8;
    public StaticLayout j9;
    public final float ja;
    public int jb;
    public final Stack jc;
    public int jd;
    public z51 k0;
    public CheckBoxBase k1;
    public float k2;
    public vd2 k3;
    public String k4;
    public int k5;
    public boolean k6;
    public float k7;
    public float k8;
    public int k9;
    public float ka;
    public int kb;
    private final Path kc;
    public i97 kd;
    public hm l0;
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
    public fj2 lc;
    public boolean ld;
    public boolean m0;
    public boolean m1;
    public z51 m2;
    public int m3;
    public float m4;
    public ArrayList m5;
    public boolean m6;
    public ImageReceiver[] m7;
    public TLRPC.PhotoSize m8;
    public boolean m9;
    public StaticLayout ma;
    public int mb;
    public final ad2 mc;
    public boolean md;
    public m94 n;
    public int n0;
    public boolean n1;
    public StaticLayout n2;
    public int n3;
    public float n4;
    public int n5;
    public boolean n6;
    public uc0[] n7;
    public int n8;
    public boolean n9;
    public int na;
    public int nb;
    public final ad2 nc;
    public long nd;
    public int o0;
    public float o1;
    public StaticLayout o2;
    public i97 o3;
    public long o4;
    public n0c o5;
    public boolean o6;
    public boolean[] o7;
    public Drawable o8;
    public StaticLayout o9;
    public String oa;
    public float ob;
    public long oc;
    public long od;
    public int p0;
    public long p1;
    public StaticLayout p2;
    public i97 p3;
    public long p4;
    public zm p5;
    public boolean p6;
    public StaticLayout p7;
    public ai9 p8;
    public final RectF p9;
    public axa pa;
    public boolean pb;
    public float pc;
    public long pd;
    public int q0;
    public int q1;
    public StaticLayout q2;
    public o89 q3;
    public boolean q4;
    public int q5;
    public boolean q6;
    public jn q7;
    public ai9 q8;
    public z51 q9;
    private Path qa;
    public float qb;
    public float qc;
    public final RectF qd;
    public boolean r;
    public sd2 r0;
    public jd0 r1;
    public float r2;
    public CharSequence r3;
    public boolean r4;
    public int r5;
    public boolean r6;
    public boolean r7;
    public ai9 r8;
    public RectF r9;
    public final float[] ra;
    public int rb;
    public j87[] rc;
    public final RectF rd;
    public tk1 s;
    public ud2 s0;
    public ro2 s1;
    public float s2;
    public i97 s3;
    public um s4;
    public boolean s5;
    public boolean s6;
    public int s7;
    public ai9 s8;
    public on0 s9;
    public StaticLayout sa;
    public int sb;
    public boolean sc;
    public Paint sd;
    public int t0;
    public wr4 t1;
    public boolean t2;
    public int t3;
    public eb6 t4;
    public boolean t5;
    public boolean t6;
    public int t7;
    public ai9 t8;
    public int t9;
    public int ta;
    public int tb;
    public boolean tc;
    public Paint td;
    public int u0;
    public boolean u1;
    public RectF u2;
    public float u3;
    public h97 u4;
    public float u5;
    public boolean u6;
    public boolean u7;
    public boolean u8;
    public float u9;
    public String ua;
    public boolean ub;
    public boolean uc;
    public float ud;
    public int v0;
    public boolean v1;
    public rd2 v2;
    public float v3;
    public int v4;
    public int v5;
    public long v6;
    public int v7;
    public n7b v8;
    public float v9;
    public StaticLayout va;
    public final boolean vb;
    public ld2 vc;
    public int vd;
    public final kt4 w;
    public int w0;
    public boolean w1;
    public wd2 w2;
    public int w3;
    public final ab6 w4;
    public float w5;
    public boolean w6;
    public int w7;
    public int w8;
    public float w9;
    public int wa;
    public float wb;
    public ld2 wc;
    public i97 wd;
    public boolean x;
    public int x0;
    public boolean x1;
    public byte x2;
    public int x3;
    public int x4;
    public float x5;
    public boolean x6;
    public int x7;
    public kg0 x8;
    public boolean x9;
    public String xa;
    public final xd2 xb;
    public boolean xc;
    public float xd;
    public final in0 y;
    public int y0;
    public boolean y1;
    public CharSequence y2;
    public int y3;
    public final ArrayList y4;
    public int y5;
    public boolean y6;
    public int y7;
    public hsb y8;
    public boolean y9;
    public TLRPC.User ya;
    public boolean yb;
    public boolean yc;
    public float yd;
    public int z0;
    public long z1;
    public int z2;
    public StaticLayout z3;
    public final ArrayList z4;
    public int z5;
    public boolean z6;
    public boolean z7;
    public hsb z8;
    public boolean z9;
    public TLRPC.Chat za;
    public boolean zb;
    public int zc;
    public final wy1 zd;

    public qd2(Context context, int i, boolean z, f27 f27Var, nvb nvbVar) {
        super(context);
        boolean z2;
        this.f = true;
        this.w = new kt4((byte) 26);
        n63 n63Var = n63.h;
        this.y = new in0(0, this, n63Var, 380L, false);
        this.N = new xb9(this);
        this.O = new b25(this);
        this.P = new d25(this);
        this.C0 = new Rect();
        this.G0 = -1;
        this.H0 = -1;
        this.S0 = new int[4];
        this.I2 = new Drawable[2];
        this.J2 = new od2[2];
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
        this.w4 = new ab6(this);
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
        this.xb = new xd2(this);
        this.Bb = new zm(200L, this, n63.g);
        this.Eb = new ed2(this, (byte) 0);
        this.Lb = new ed2(this, (byte) 1);
        this.Mb = new SparseArray();
        this.ac = -1;
        this.cc = new i87();
        this.ic = new ArrayList();
        this.jc = new Stack();
        this.kc = new Path();
        this.mc = new ad2(this, (byte) 11);
        this.nc = new ad2(this, (byte) 2);
        this.uc = false;
        this.Cc = new AtomicReference();
        this.Dc = -1L;
        this.Pc = false;
        this.Qc = new ad2(this, (byte) 0);
        this.Zc = true;
        this.gd = new Path();
        this.hd = new RectF();
        this.jd = -1;
        this.qd = new RectF();
        this.rd = new RectF();
        this.ud = 1.0f;
        this.zd = new wy1(Float.class, "animationOffsetX", (byte) 1);
        this.Bd = new Path();
        this.c6 = i;
        this.fc = nvbVar;
        this.gc = z;
        this.hc = f27Var;
        if (f27Var == null) {
            this.hc = new f27(context, (byte) 20);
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
        imageReceiver.q0(ul.M(21.0f));
        this.D7 = new uc0((nvb) null);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.V7 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.q0(ul.M(4.0f));
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.H7 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.q0(ul.M(26.1f));
        this.b6 = ss3.q(i).k();
        this.W0 = new uc0((nvb) null);
        am amVar = new am(this, this, (byte) 3);
        this.T0 = amVar;
        amVar.A1 = true;
        amVar.m0 = true;
        amVar.h1 = this;
        ImageReceiver imageReceiver4 = new ImageReceiver(this);
        this.U0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.m0 = true;
        this.P0 = new RadialProgress2(this, nvbVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, nvbVar);
        this.Q0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(ul.M(15.0f));
        fd2 fd2Var = new fd2(this, this);
        this.F4 = fd2Var;
        fd2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        zm zmVar = new zm(125L, 600L, n63Var);
        obj.v = zmVar;
        obj.w = 1.0f;
        zm zmVar2 = new zm(150L, n63.f);
        obj.B = zmVar2;
        obj.J = false;
        if (a6a.N == null) {
            a6a.N = new Paint(1);
            a6a.O = new Paint(1);
            Paint paint = a6a.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            a6a.O.setStyle(style);
        }
        this.G4 = obj;
        obj.k = this;
        obj.n = this;
        zmVar2.a = this;
        zmVar.a = this;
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
        drawable2.n = nvbVar;
        drawable2.j = this;
        this.f3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static boolean D2(ld2 ld2Var, float f, float f2) {
        RectF rectF = ld2Var.d;
        if (f >= rectF.left - ul.M(6.0f) && f <= rectF.right + ul.M(6.0f) && f2 >= rectF.top - ul.M(4.0f) && f2 <= rectF.bottom + ul.M(4.0f)) {
            return true;
        }
        return false;
    }

    public static StaticLayout J1(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3, int i4) {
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
        return d8b.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, ul.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static int L1(c97 c97Var) {
        int i = 0;
        if (c97Var != null) {
            if ((c97Var.l & 2) == 0) {
                i = ul.M(4.0f);
            }
            if ((c97Var.l & 1) == 0) {
                return ul.M(4.0f) + i;
            }
        }
        return i;
    }

    public static String L3(k97 k97Var, k97 k97Var2, boolean z, int i) {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!k97Var.w1 && !k97Var.r4() && !k97.b4(k97Var.k) && !k97.d5(k97Var.k)) {
            if (!k97Var.r1 || k97Var.k.date != 2147483646) {
                if (k97Var.V != 0) {
                    return fg6.T(k97Var.V) + ", " + fg6.D0().o0().format(k97Var.V * 1000);
                } else if (k97Var.j2) {
                    return fg6.T(k97Var2.k.date) + ", " + fg6.D0().o0().format(k97Var2.k.date * 1000);
                } else if (z) {
                    if (qh7.s1(k97Var.K1).n4.h0.f) {
                        if (i == 0 && k97Var.Z2()) {
                            i = ConnectionsManager.getInstance(k97Var.K1).getCurrentTime();
                        }
                        return fg6.L(i);
                    }
                    return fg6.M0(2131751168, null) + " " + fg6.D0().o0().format(k97Var2.k.date * 1000);
                } else if (k97Var.n2 && (messageFwdHeader = (message = k97Var.k).fwd_from) != null && ((messageFwdHeader.date != 0 || messageFwdHeader.saved_date != 0) && !(k97.o1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = k97Var.k.fwd_from;
                    int i2 = messageFwdHeader2.saved_date;
                    if (i2 == 0) {
                        i2 = messageFwdHeader2.date;
                    }
                    return fg6.O(i2);
                } else {
                    return fg6.D0().o0().format(k97Var2.k.date * 1000);
                }
            }
            return "";
        }
        return "";
    }

    public static int M1(StaticLayout staticLayout) {
        if (staticLayout.getLineCount() <= 0) {
            return 0;
        }
        return (int) Math.ceil(staticLayout.getLineWidth(0));
    }

    public static SpannableStringBuilder M3(CharSequence charSequence) {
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

    public static boolean N2(String str) {
        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_channel_direct".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_aicomposetone".equals(str)) {
            return false;
        }
        return true;
    }

    public static android.graphics.PointF R1(int r3, int r4, int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.R1(int, int, int, int):android.graphics.PointF");
    }

    public static boolean U2() {
        return wc6.e(2);
    }

    public static StaticLayout V2(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder M3 = M3(charSequence);
        if (M3 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(M3, textPaint, i, truncateAt);
            int M = ul.M(2.0f) + Math.max(1, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())));
            return d8b.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    public static void X0(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((ul.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static int[] Y1(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        jub jubVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof agc) && (jubVar = ((agc) characterStyle).a) != null && (messageEntity = jubVar.d) != null) {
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
        k97 k97Var;
        TLRPC.User user = this.ya;
        if (user != null) {
            return ai3.c(user);
        }
        if (this.za != null && (k97Var = this.S5) != null && k97.B0(k97Var.k) != 1271266957 && this.za.signature_profiles) {
            long n = ai3.n(this.S5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.c6;
            if (i >= 0) {
                TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(n));
                if (X1 != null) {
                    return ai3.c(X1);
                }
            } else {
                TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    return ai3.c(M0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        TLRPC.User user = this.ya;
        if (user != null) {
            return ijc.r(user);
        }
        TLRPC.Chat chat = this.za;
        k97 k97Var = this.S5;
        if (chat != null) {
            if (k97Var != null && k97.B0(k97Var.k) != 1271266957 && this.za.signature_profiles) {
                long n = ai3.n(this.S5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.c6;
                if (i >= 0) {
                    TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(n));
                    if (X1 != null) {
                        return ijc.r(X1);
                    }
                } else {
                    TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-n));
                    if (M0 != null) {
                        return M0.title;
                    }
                }
            }
            return this.za.title;
        } else if (k97Var != null && k97Var.r4()) {
            return this.S5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        k97 k97Var;
        TLRPC.User user = this.ya;
        if (user != null) {
            Long i = ijc.i(user);
            TLRPC.User user2 = this.ya;
            if (i != null) {
                TLRPC.EmojiStatus emojiStatus = user2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ea = ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug;
                }
                return i;
            } else if (user2.premium) {
                return a.b.getDrawable(2131232315).mutate();
            } else {
                return null;
            }
        } else if (this.za != null && (k97Var = this.S5) != null && k97.B0(k97Var.k) != 1271266957 && this.za.signature_profiles) {
            long n = ai3.n(this.S5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.c6;
            if (i2 >= 0) {
                TLRPC.User X1 = qh7.s1(i3).X1(Long.valueOf(n));
                if (X1 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = X1.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Ea = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return ijc.i(X1);
            }
            TLRPC.Chat M0 = qh7.s1(i3).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ea = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(ai3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (t2()) {
            return ul.M(24.0f);
        }
        if (G3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return ul.M(f);
    }

    private int getCompactHeaderColor() {
        return qo2.k(svb.w0(svb.Sa, this.fc), svb.w0(svb.ua, this.fc));
    }

    private int getCompactInShift() {
        if (t2()) {
            return (ul.M(16.0f) - ul.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (w2() && (i = this.P9) > 0) {
            return ul.M(6.0f) + i;
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.z9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.Da != 0) {
            compactLeft += ul.M(20.0f);
        }
        if (this.j9 != null) {
            compactLeft += this.k9;
        }
        if (this.Ca != null && this.T6 <= 0) {
            compactLeft += ul.M(20.0f);
        }
        if (this.o9 != null) {
            int i = 0;
            float lineWidth = this.o9.getLineWidth(0) + ul.M(8.0f);
            if (this.l9) {
                i = ul.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + ul.M(6.0f);
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.I) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = ul.M(f) + this.zc + this.xb.k0;
        StaticLayout staticLayout = this.j9;
        if (staticLayout != null && this.O9 != null && staticLayout.getLineCount() > 0 && this.O9.getLineCount() > 0) {
            M += this.j9.getLineBaseline(0) - this.O9.getLineBaseline(0);
        }
        f97 f97Var = this.K;
        if (f97Var != null) {
            e97 e97Var = f97Var.m;
            if (e97Var.j) {
                return (e97Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactSideButtonColumn() {
        k97 k97Var;
        if (this.Nb && this.T8 != 0 && (k97Var = this.S5) != null && k97Var.T4()) {
            return ul.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (t2()) {
            return ul.M(71.0f) * this.b7;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.a7) {
            return ul.M(71.0f);
        }
        return 0;
    }

    private pw1 getDraftMessageMeasureController() {
        kd2 kd2Var = this.hb;
        if (kd2Var != null) {
            return kd2Var.R();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.V0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            ul.n2(colorMatrix, 0.9f);
            ul.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.V0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private ro2 getForwardVerifiedSpan() {
        ro2 ro2Var = this.s1;
        if (ro2Var == null) {
            uo2 uo2Var = new uo2(getContext().getResources().getDrawable(2131232823).mutate(), getContext().getResources().getDrawable(2131232824).mutate());
            uo2Var.x = true;
            ro2Var = new ro2(0, uo2Var);
            this.s1 = ro2Var;
            ro2Var.d = false;
        }
        uo2 uo2Var2 = (uo2) ro2Var.c;
        Drawable drawable = uo2Var2.a;
        int w0 = svb.w0(svb.z9, this.fc);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
        uo2Var2.b.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.A9, this.fc), mode));
        this.s1.c((int) (svb.X2.getTextSize() * 0.95f));
        return this.s1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        k97 k97Var = this.S5;
        if (k97Var != null && k97Var.t1) {
            parentWidth = this.K0;
        }
        if (!ul.E && ul.Q1()) {
            if (!ul.P1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - ul.m1(parentWidth, 0, 0);
            }
            return parentWidth;
        }
        return parentWidth;
    }

    private float getNameAvatarOffset() {
        float f;
        if (u2()) {
            f = 21.0f;
        } else {
            f = 32.33f;
        }
        return ul.M(f);
    }

    private int getNameHeight() {
        if (this.z9 && !u2()) {
            if (this.o9 == null) {
                return ul.M(31.0f);
            }
            return ul.M(37.66f);
        }
        return (int) (svb.W2.getTextSize() + ul.M(5.0f));
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        xd2 xd2Var = this.xb;
        boolean z = xd2Var.Q2;
        boolean z2 = this.z9;
        float f3 = 0.0f;
        if (z) {
            f = ul.V1(!z2, z2, xd2Var.L1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = svb.W2.getTextSize() + ul.M(5.0f);
        if (this.o9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = ul.M(f2);
        if (!u2()) {
            f3 = f;
        }
        return ul.T1(textSize, M, f3);
    }

    private ArrayList<TLRPC.Peer> getRecentRepliers() {
        TLRPC.MessageReplies messageReplies;
        f97 f97Var = this.K;
        if (f97Var != null && !f97Var.d.isEmpty() && (messageReplies = ((k97) this.K.d.get(0)).k.replies) != null) {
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
        nvb nvbVar = this.fc;
        if (nvbVar == null) {
            return 0;
        }
        k97 k97Var = this.S5;
        if (k97Var != null && k97Var.O3()) {
            i = svb.Pc;
        } else {
            i = svb.sa;
        }
        return nvbVar.j(i);
    }

    private float getUseTranscribeButtonProgress() {
        xd2 xd2Var = this.xb;
        boolean z = xd2Var.o1;
        boolean z2 = this.K4;
        if (z) {
            float f = xd2Var.L1;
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

    public static void p0(ImageReceiver imageReceiver) {
        Bitmap n;
        if (imageReceiver != null && (n = imageReceiver.n()) != null) {
            n.recycle();
            imageReceiver.g0(null);
        }
    }

    public static boolean p2(float f, float f2, float f3, float f4) {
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

    public static md2 w0(int i, String str, int i2, float f) {
        md2 md2Var = new md2();
        md2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, svb.M2, i2, TextUtils.TruncateAt.END), svb.M2, ul.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        md2Var.d = staticLayout;
        md2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            md2Var.c = ((float) (md2Var.b - Math.ceil(md2Var.d.getLineWidth(0)))) / 2.0f;
            md2Var.c -= (int) md2Var.d.getLineLeft(0);
        }
        return md2Var;
    }

    public static void z3(gd2 gd2Var, i97 i97Var, int i, boolean z) {
        StaticLayout staticLayout;
        if (i97Var != null) {
            ArrayList arrayList = i97Var.f;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    gd2Var.f(((h97) arrayList.get(0)).e, z);
                    return;
                }
                gd2Var.b = svb.o2;
                CharSequence charSequence = i97Var.a;
                if (charSequence == null) {
                    charSequence = "";
                }
                CharSequence charSequence2 = charSequence;
                if (i <= 0) {
                    Point point = ul.q;
                    i = Math.min(point.x, point.y);
                }
                int i2 = i;
                TextPaint textPaint = gd2Var.b;
                if (textPaint == null) {
                    textPaint = gd2Var.a;
                }
                TextPaint textPaint2 = textPaint;
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint2, i2).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
                } else {
                    staticLayout = new StaticLayout(charSequence2, textPaint2, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                gd2Var.f(staticLayout, z);
                return;
            }
        }
        gd2Var.f(null, z);
    }

    public final void A(float f, float f2, int i, int i2) {
        nvb nvbVar = this.fc;
        int i3 = this.V;
        if (nvbVar != null) {
            nvbVar.c(f, f2 + i3 + this.f0 + this.h0, i, i2);
        } else {
            svb.q(f, f2 + i3 + this.f0 + this.h0, i, i2);
        }
    }

    public final void A0(int i) {
        int i2;
        int w0;
        int i3;
        int i4;
        int i5;
        if (this.S5.G4()) {
            if (this.S5.P3()) {
                i5 = svb.Ob;
            } else {
                i5 = svb.Bd;
            }
            w0 = svb.w0(i5, this.fc);
        } else {
            if (i == 0) {
                if (this.G5) {
                    if (this.S5.P3()) {
                        i3 = svb.Ib;
                    } else {
                        i3 = svb.od;
                    }
                    w0 = svb.w0(i3, this.fc);
                } else {
                    ai9 ai9Var = this.q8;
                    if (ai9Var != null) {
                        w0 = ai9Var.h();
                    } else {
                        ai9 ai9Var2 = this.s8;
                        if (ai9Var2 != null) {
                            w0 = ai9Var2.h();
                        }
                    }
                }
            }
            if (this.S5.P3()) {
                i2 = svb.Ob;
            } else {
                i2 = svb.Bd;
            }
            w0 = svb.w0(i2, this.fc);
        }
        Drawable[] drawableArr = this.I2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            id2 id2Var = new id2(this, i);
            od2[] od2VarArr = this.J2;
            od2VarArr[i] = id2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.S5.P3()) {
                i4 = svb.Ob;
            } else {
                i4 = svb.Bd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{svb.w0(i4, this.fc) & 436207615}), null, od2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            svb.H1(drawable, w0 & 436207615, true);
        }
        drawableArr[i].setVisible(true, false);
    }

    public final void A1(Canvas canvas, float f, boolean z, float f2, StaticLayout staticLayout, float f3, boolean z2) {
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
        xd2 xd2Var;
        int i7;
        float f6;
        boolean z4;
        float f7;
        boolean z5;
        int i8;
        qd2 qd2Var;
        String str;
        float f8;
        float M2;
        xd2 xd2Var2;
        boolean z6;
        float f9;
        int i9;
        xd2 xd2Var3;
        boolean z7;
        float f10;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        Paint b2;
        float f11;
        float f12;
        int M3;
        boolean z13;
        float photoBottom;
        int i11;
        int i12;
        float f13;
        boolean z14;
        xd2 xd2Var4;
        float f14;
        float f15;
        boolean z15;
        int i13;
        boolean z16;
        k97 k97Var;
        TextPaint textPaint;
        int i14;
        int i15;
        qd2 qd2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!qd2Var2.U9 || qd2Var2.M) && qd2Var2.G3()) || staticLayout == null) {
            return;
        }
        k97 k97Var2 = qd2Var2.S5;
        if ((!k97Var2.Z || qd2Var2.L == null) && (i = k97Var2.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = svb.T2;
                if (qd2Var2.t2()) {
                    i14 = qd2Var2.S5.P3() ? svb.jc : svb.ee;
                } else {
                    i14 = svb.Zc;
                }
                int w0 = svb.w0(i14, qd2Var2.fc);
                boolean y2 = qd2Var2.y2();
                k97 k97Var3 = qd2Var2.S5;
                if (y2) {
                    i15 = k97Var3.P3() ? svb.ec : svb.fe;
                } else {
                    i15 = k97Var3.P3() ? svb.jc : svb.ee;
                }
                textPaint2.setColor(qo2.f(qd2Var2.getVideoTranscriptionProgress(), w0, svb.w0(i15, qd2Var2.fc)));
            } else {
                boolean G3 = qd2Var2.G3();
                k97 k97Var4 = qd2Var2.S5;
                if (G3) {
                    if (k97Var4.Q5()) {
                        svb.T2.setColor(svb.w0(svb.Zc, qd2Var2.fc));
                    } else {
                        svb.T2.setColor(svb.w0(svb.be, qd2Var2.fc));
                    }
                } else if (k97Var4.P3()) {
                    svb.T2.setColor(svb.w0(z2 ? svb.ec : svb.jc, qd2Var2.fc));
                } else {
                    svb.T2.setColor(svb.w0(z2 ? svb.fe : svb.ee, qd2Var2.fc));
                }
            }
            if (qd2Var2.w2()) {
                svb.T2.setColor(svb.w0(z2 ? svb.de : svb.ce, qd2Var2.fc));
            }
            float f16 = qd2Var2.getTransitionParams().K1 ? qd2Var2.getTransitionParams().L1 * f : f;
            if (f16 != 1.0f) {
                svb.T2.setAlpha((int) (textPaint.getAlpha() * f16));
            }
            canvas2.save();
            if (qd2Var2.J && !qd2Var2.G3() && !qd2Var2.w2()) {
                canvas2.translate(0.0f, ul.M(2.0f));
            }
            float f17 = qd2Var2.g7;
            xd2 xd2Var5 = qd2Var2.xb;
            if (xd2Var5.x0) {
                f17 += xd2Var5.j0;
            }
            f97 f97Var = qd2Var2.K;
            if (f97Var == null || !f97Var.m.j) {
                f4 = f2;
            } else {
                f17 -= qd2Var2.getTranslationY();
                f4 = f2 + qd2Var2.K.m.g;
            }
            float f18 = f17;
            float f19 = f4;
            if (qd2Var2.J && qd2Var2.G3()) {
                f18 += ul.M(1.0f);
            }
            float f20 = f18;
            if (xd2Var5.x0) {
                float f21 = qd2Var2.yd;
                f4 += f21;
                f19 += f21;
            }
            float f22 = f4;
            boolean P5 = qd2Var2.S5.P5();
            xb9 xb9Var = qd2Var2.N;
            if (P5) {
                xb9Var.getClass();
            }
            if (xd2Var5.U0) {
                f19 = ez6.B(1.0f, xd2Var5.L1, xd2Var5.Z0, f19);
            }
            float f23 = f19;
            boolean G32 = qd2Var2.G3();
            RectF rectF2 = qd2Var2.e4;
            am amVar = qd2Var2.T0;
            if (G32) {
                if (qd2Var2.z7) {
                    i10 = qd2Var2.t2() ? qd2Var2.getCommentButtonHeight() : ul.M(41.3f);
                } else {
                    i10 = 0;
                }
                int i16 = -i10;
                if (qd2Var2.S5.Q5()) {
                    b2 = qd2Var2.b2("paintChatActionBackground");
                } else {
                    b2 = qd2Var2.b2("paintChatTimeBackground");
                }
                int alpha = b2.getAlpha();
                float f24 = f16;
                svb.T2.setAlpha((int) (qd2Var2.m4 * 255.0f * f24));
                k97 k97Var5 = qd2Var2.S5;
                if (k97Var5 == null || k97Var5.D != 4) {
                    f11 = f20;
                    f12 = f24;
                } else {
                    float f25 = amVar.G() ? 1.0f : amVar.i1;
                    if (!amVar.E()) {
                        f25 = 0.0f;
                    }
                    f11 = f20;
                    f12 = ul.T1(0.35f, 1.0f, f25);
                }
                k97 k97Var6 = qd2Var2.S5;
                if (k97Var6 != null && k97Var6.B0) {
                    hm hmVar = qd2Var2.l0;
                    f12 *= hmVar == null ? 0.0f : hmVar.e();
                }
                b2.setAlpha((int) pvb.C(alpha, qd2Var2.m4, f12, 0.6f));
                if (qd2Var2.e4()) {
                    int M4 = ul.M(8.0f);
                    int i17 = fma.T0;
                    if (i17 > 2) {
                        i17 -= 2;
                    }
                    M3 = Math.min(M4, ul.M(i17));
                    z13 = fma.T0 >= 10;
                    i2 = 2;
                } else {
                    byte b = qd2Var2.L1;
                    if (b != 7 && b != 6 && qd2Var2.S5.D != 19) {
                        int[] iArr = amVar.X0;
                        i2 = 2;
                        M3 = Math.min(ul.M(8.0f), Math.max(iArr[2], iArr[3]));
                        z13 = fma.T0 >= 10;
                    } else {
                        i2 = 2;
                        int M5 = ul.M(4.0f);
                        k97 k97Var7 = qd2Var2.S5;
                        M3 = M5 + ((k97Var7 == null || !k97Var7.N2()) ? 0 : ul.M(8.0f));
                        z13 = false;
                    }
                }
                k97 k97Var8 = qd2Var2.S5;
                float M6 = f22 + ((k97Var8 == null || !k97Var8.N2()) ? 0 : ul.M(-6.0f));
                if (qd2Var2.i0 != 0) {
                    M6 -= ul.M(18.0f);
                }
                float M7 = M6 - ul.M(z13 ? 6.0f : 4.0f);
                k97 k97Var9 = qd2Var2.S5;
                float M8 = (k97Var9 == null || !k97Var9.N2()) ? 0.0f : ul.M(2.0f);
                float f26 = f12;
                float f27 = M6;
                if (qd2Var2.L1 != 7 || ((k97Var = qd2Var2.S5) != null && k97Var.g4())) {
                    photoBottom = qd2Var2.getPhotoBottom() + qd2Var2.v0;
                } else {
                    photoBottom = f11 - ((1.0f - qd2Var2.getVideoTranscriptionProgress()) * (xb9Var.i(xd2Var5.L1) + ul.M(qd2Var2.J ? 4.0f : 5.0f)));
                }
                float f28 = photoBottom;
                float M9 = f28 - ul.M(23.0f);
                float max = Math.max(ul.M(17.0f), svb.T2.getTextSize() + ul.M(5.0f));
                float f29 = M7 - M8;
                float f30 = M8 + M7 + f3;
                int i18 = z13 ? 12 : 8;
                if (qd2Var2.S5.P3()) {
                    i11 = i18;
                    i12 = (qd2Var2.S5.D == 19 ? 4 : 0) + 20;
                } else {
                    i11 = i18;
                    i12 = 0;
                }
                rectF2.set(f29, M9, f30 + ul.M(i11 + i12), M9 + max);
                ph5 ph5Var = qd2Var2.Z5;
                if (ph5Var != null) {
                    ph5Var.c(canvas2, rectF2, M3);
                } else if (!k97.b4(qd2Var2.S5.k)) {
                    if (qd2Var2.S5.u2() && qd2Var2.S5.D != 5) {
                        qd2Var2.D4.rewind();
                        float f31 = M3;
                        qd2Var2.D4.addRoundRect(rectF2, f31, f31, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(qd2Var2.D4);
                        ImageReceiver imageReceiver = qd2Var2.S5.n5() ? amVar : qd2Var2.U0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.h(canvas2, null);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint b22 = qd2Var2.b2("paintChatTimeBackground");
                        int alpha3 = b22.getAlpha();
                        b22.setAlpha((int) (alpha3 * qd2Var2.n4 * 0.4f));
                        canvas2.drawRoundRect(rectF2, f31, f31, b22);
                        b22.setAlpha(alpha3);
                    } else {
                        qd2Var2.z();
                        float f32 = M3;
                        canvas2.drawRoundRect(rectF2, f32, f32, b2);
                        if (b2 == qd2Var2.b2("paintChatActionBackground") && qd2Var2.h2()) {
                            int alpha4 = svb.h2.getAlpha();
                            svb.h2.setAlpha((int) (alpha4 * qd2Var2.m4 * f26));
                            canvas2.drawRoundRect(rectF2, f32, f32, svb.h2);
                            svb.h2.setAlpha(alpha4);
                        }
                    }
                }
                b2.setAlpha(alpha);
                float f33 = -staticLayout.getLineLeft(0);
                k97 k97Var10 = qd2Var2.S5;
                float M10 = f33 + ((k97Var10 == null || !k97Var10.N2()) ? 0 : ul.M(-6.0f));
                if (qd2Var2.S5.P5()) {
                    xb9Var.getClass();
                }
                if ((!se2.T(qd2Var2.za) || qd2Var2.za.megagroup) && (qd2Var2.S5.k.flags & 1024) == 0 && qd2Var2.va == null && !qd2Var2.s6) {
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
                    float lineWidth = (qd2Var2.P9 - staticLayout.getLineWidth(0)) + M10;
                    xb9Var.getClass();
                    int b3 = xd2Var5.b();
                    int i19 = xd2Var5.b2;
                    if (i19 >= 0 && i19 != b3 && !qd2Var2.Ib) {
                        qd2Var2.B0(i19, b3, z);
                    }
                    boolean z17 = qd2Var2.Ib;
                    if (z17) {
                        b3 = qd2Var2.Fb;
                    }
                    boolean z18 = (b3 & 4) != 0;
                    boolean z19 = (b3 & 8) != 0;
                    if (z17) {
                        int i20 = qd2Var2.Gb;
                        if ((i20 & 4) != 0) {
                            i13 = i20;
                            z16 = true;
                        } else {
                            i13 = i20;
                            z16 = false;
                        }
                        boolean z20 = (i13 & 8) != 0;
                        float f34 = i16;
                        xd2Var4 = xd2Var5;
                        f14 = lineWidth;
                        rectF = rectF2;
                        float f35 = f11;
                        c = 6;
                        c3 = 4;
                        z14 = false;
                        i5 = i16;
                        c2 = 7;
                        qd2Var2.S0(canvas2, z16, z20, f35, f24, f34, f27, 1.0f - qd2Var2.Hb, z2);
                        boolean z21 = z16;
                        boolean z22 = z20;
                        boolean z23 = z18;
                        boolean z24 = z19;
                        qd2Var2.S0(canvas, z23, z24, f35, f24, f34, f27, qd2Var2.Hb, z2);
                        f20 = f35;
                        f15 = f27;
                        z15 = z23;
                        f16 = f24;
                        if (!qd2Var2.S5.P3()) {
                            if (!z21 && !z22) {
                                qd2Var2.C1(canvas, f16, f34, f15, 1.0f - qd2Var2.Hb, z2);
                            }
                            if (!z15 && !z24) {
                                qd2Var2.C1(canvas, f16, f34, f15, qd2Var2.Hb, z2);
                            }
                        }
                    } else {
                        xd2Var4 = xd2Var5;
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
                        if (!qd2Var2.S5.P3() && !z25 && !z26) {
                            qd2Var2.C1(canvas, f24, i5, f27, 1.0f, z2);
                        }
                        qd2Var2 = this;
                        qd2Var2.S0(canvas, z25, z26, f36, f24, i5, f27, 1.0f, z2);
                        f20 = f36;
                        f15 = f27;
                        z15 = z25;
                        f16 = f24;
                    }
                    if (qd2Var2.S5.P3()) {
                        canvas2 = canvas;
                        qd2Var2.C1(canvas2, f16, i5, f15, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    xd2Var5 = xd2Var4;
                    xd2Var5.b2 = xd2Var4.b();
                    if (z15 && z && qd2Var2.getParent() != null) {
                        ((View) qd2Var2.getParent()).invalidate();
                    }
                    f13 = f14;
                }
                canvas2.save();
                float f37 = f23 + f13;
                qd2Var2.M9 = f37;
                float M11 = (f28 - ul.M(7.3f)) - staticLayout.getHeight();
                qd2Var2.N9 = M11;
                canvas2.translate(f37, M11);
                staticLayout.draw(canvas2);
                canvas2.restore();
                svb.T2.setAlpha(255);
                z3 = z13;
                i8 = z14;
            } else {
                rectF = rectF2;
                i2 = 2;
                c = 6;
                c2 = 7;
                c3 = 4;
                if (qd2Var2.S5.r4()) {
                    i4 = -ul.M(48.0f);
                    if (qd2Var2.e7) {
                        i4 -= ul.M(4.0f);
                    }
                } else {
                    if (qd2Var2.z7) {
                        i3 = qd2Var2.t2() ? qd2Var2.getCommentButtonHeight() : ul.M(43.0f);
                    } else {
                        i3 = 0;
                    }
                    i4 = -i3;
                }
                i5 = i4;
                if (qd2Var2.w2()) {
                    M = qd2Var2.getCompactNameTimeY();
                } else {
                    M = ((f20 - ul.M((qd2Var2.F || qd2Var2.E) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i5;
                }
                float f38 = -staticLayout.getLineLeft(0);
                if (qd2Var2.S5.P5()) {
                    xb9Var.getClass();
                }
                if ((!se2.T(qd2Var2.za) || qd2Var2.za.megagroup) && (qd2Var2.S5.k.flags & 1024) == 0 && qd2Var2.va == null && !xd2Var5.G && !qd2Var2.s6 && !xd2Var5.C) {
                    i6 = 0;
                    f5 = M;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f38;
                    xb9Var.getClass();
                    int b4 = xd2Var5.b();
                    int i21 = xd2Var5.b2;
                    if (i21 >= 0 && i21 != b4 && !qd2Var2.Ib) {
                        qd2Var2.B0(i21, b4, z);
                    }
                    boolean z27 = qd2Var2.Ib;
                    if (z27) {
                        b4 = qd2Var2.Fb;
                    }
                    boolean z28 = (b4 & 4) != 0;
                    boolean z29 = (b4 & 8) != 0;
                    if (z27) {
                        int i22 = qd2Var2.Gb;
                        boolean z30 = (i22 & 4) != 0;
                        if ((i22 & 8) != 0) {
                            f7 = M;
                            z5 = true;
                        } else {
                            f7 = M;
                            z5 = false;
                        }
                        float f39 = i5;
                        xd2Var = xd2Var5;
                        i7 = 0;
                        f5 = f7;
                        float f40 = f16;
                        boolean z31 = z30;
                        qd2Var2.S0(canvas2, z31, z5, f20, f40, f39, f22, 1.0f - qd2Var2.Hb, z2);
                        boolean z32 = z5;
                        boolean z33 = z28;
                        boolean z34 = z29;
                        qd2Var2.S0(canvas, z33, z34, f20, f40, f39, f22, qd2Var2.Hb, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z33;
                        f16 = f40;
                        if (!qd2Var2.S5.P3()) {
                            if (!z31 && !z32) {
                                qd2Var2.C1(canvas, f16, f39, f6, 1.0f - qd2Var2.Hb, z2);
                            }
                            if (!z4 && !z34) {
                                qd2Var2.C1(canvas, f16, f39, f6, qd2Var2.Hb, z2);
                            }
                        }
                    } else {
                        xd2Var = xd2Var5;
                        i7 = 0;
                        boolean z35 = z28;
                        boolean z36 = z29;
                        f5 = M;
                        if (!qd2Var2.S5.P3() && !z35 && !z36) {
                            qd2Var2.C1(canvas, f16, i5, f22, 1.0f, z2);
                        }
                        qd2Var2 = this;
                        float f41 = f16;
                        qd2Var2.S0(canvas, z35, z36, f20, f41, i5, f22, 1.0f, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z35;
                        f16 = f41;
                    }
                    if (qd2Var2.S5.P3()) {
                        canvas2 = canvas;
                        qd2Var2.C1(canvas2, f16, i5, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    xd2Var5 = xd2Var;
                    xd2Var5.b2 = xd2Var.b();
                    if (z4 && z && qd2Var2.getParent() != null) {
                        ((View) qd2Var2.getParent()).invalidate();
                    }
                    f38 = lineWidth2;
                    i6 = i7;
                }
                canvas2.save();
                if (xd2Var5.U0 && xd2Var5.L1 != 1.0f) {
                    if (xd2Var5.V0 != null) {
                        canvas2.translate(f23 + f38, f5);
                        int alpha5 = svb.T2.getAlpha();
                        svb.T2.setAlpha((int) (alpha5 * xd2Var5.L1));
                        xd2Var5.V0.draw(canvas2);
                        svb.T2.setAlpha(alpha5);
                        xd2Var5.W0.draw(canvas2);
                    } else {
                        int alpha6 = svb.T2.getAlpha();
                        canvas2.save();
                        canvas2.translate(xd2Var5.h1 + f38, f5);
                        float f42 = alpha6;
                        svb.T2.setAlpha((int) ((1.0f - xd2Var5.L1) * f42));
                        xd2Var5.W0.draw(canvas2);
                        canvas2.restore();
                        canvas2.translate(f23 + f38, f5);
                        svb.T2.setAlpha((int) (f42 * xd2Var5.L1));
                        staticLayout.draw(canvas2);
                        svb.T2.setAlpha(alpha6);
                    }
                } else {
                    float f43 = f23 + f38;
                    qd2Var2.M9 = f43;
                    qd2Var2.N9 = f5;
                    canvas2.translate(f43, f5);
                    staticLayout.draw(canvas2);
                }
                canvas2.restore();
                z3 = i6 == 1 ? 1 : 0;
                i8 = i6;
            }
            int i23 = i5;
            if (qd2Var2.S5.P3()) {
                int b5 = xd2Var5.b();
                int i24 = xd2Var5.b2;
                if (i24 >= 0 && i24 != b5 && !qd2Var2.Ib) {
                    qd2Var2.B0(i24, b5, z);
                }
                if (qd2Var2.Ib) {
                    b5 = qd2Var2.Fb;
                }
                int i25 = (b5 & 1) != 0 ? true : i8;
                int i26 = (b5 & 2) != 0 ? true : i8;
                if ((b5 & 4) != 0) {
                    xd2Var2 = xd2Var5;
                    z6 = true;
                } else {
                    xd2Var2 = xd2Var5;
                    z6 = i8;
                }
                boolean z37 = (b5 & 8) != 0 ? true : i8;
                if (qd2Var2.Wc != 0.0f) {
                    canvas2.save();
                    f9 = 0.0f;
                    canvas2.translate(0.0f, qd2Var2.Wc);
                    i9 = 1;
                } else {
                    f9 = 0.0f;
                    i9 = i8;
                }
                if (qd2Var2.Ib) {
                    int i27 = qd2Var2.Gb;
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
                        xd2Var3 = xd2Var2;
                        f8 = f9;
                        z6 = z9;
                        str = "paintChatTimeBackground";
                        qd2Var2.y1(canvas2, i25, z7, z6, z11, f10, z3, i23, f20, qd2Var2.Hb, true, z2);
                    } else {
                        xd2Var3 = xd2Var2;
                        f8 = f9;
                        boolean z39 = z7;
                        boolean z40 = i25;
                        str = "paintChatTimeBackground";
                        float f44 = i23;
                        qd2Var2.y1(canvas, z8, z38, z10, z12, f10, z3, f44, f20, 1.0f - qd2Var2.Hb, false, z2);
                        z6 = z9;
                        qd2Var2.y1(canvas, z40, z39, z6, z11, f10, z3, f44, f20, qd2Var2.Hb, false, z2);
                    }
                    qd2Var = this;
                    canvas2 = canvas;
                } else {
                    xd2Var3 = xd2Var2;
                    f8 = f9;
                    str = "paintChatTimeBackground";
                    canvas2 = canvas;
                    y1(canvas2, i25, i26, z6, z37, f16, z3, i23, f20, 1.0f, false, z2);
                    qd2Var = this;
                }
                if (i9 != 0) {
                    canvas2.restore();
                }
                xd2Var3.b2 = xd2Var3.b();
                if (z && z6 && qd2Var.getParent() != null) {
                    ((View) qd2Var.getParent()).invalidate();
                }
            } else {
                qd2Var = qd2Var2;
                str = "paintChatTimeBackground";
                f8 = 0.0f;
            }
            canvas2.restore();
            if (qd2Var.ma != null) {
                if (qd2Var.ka == f8 || qd2Var.la == f8) {
                    qd2Var.E();
                }
                qd2Var.qa.rewind();
                RectF rectF3 = ul.P;
                rectF3.set(amVar.L0, amVar.M0, amVar.w(), amVar.x());
                int[] iArr2 = amVar.X0;
                float f45 = iArr2[i8];
                float[] fArr = qd2Var.ra;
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
                Path path = qd2Var.qa;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF3, fArr, direction);
                canvas2.save();
                canvas2.clipPath(qd2Var.qa);
                qd2Var.qa.rewind();
                rectF3.set(qd2Var.ka - ul.M(12.0f), qd2Var.la - ul.M(8.0f), qd2Var.ka + svb.L3.getIntrinsicWidth() + ul.M(14.0f) + qd2Var.ma.getWidth() + ul.M(12.0f), qd2Var.la + qd2Var.ma.getHeight() + ul.M(8.0f));
                qd2Var.qa.addRoundRect(rectF3, ul.M(32.0f), ul.M(32.0f), direction);
                canvas2.clipPath(qd2Var.qa, Region.Op.DIFFERENCE);
                if (qd2Var.fa == null) {
                    axa axaVar = qd2Var.pa;
                    if (axaVar == null) {
                        axaVar = new axa();
                        qd2Var.pa = axaVar;
                    }
                    axaVar.h(qo2.o(-1, 82));
                    qd2Var.pa.setBounds((int) amVar.L0, (int) amVar.M0, (int) amVar.w(), (int) amVar.x());
                    qd2Var.pa.draw(canvas2);
                }
                qd2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, qd2Var.getWidth(), qd2Var.getHeight(), (int) (qd2Var.ja * 255.0f), 31);
                int alpha7 = svb.i2.getAlpha();
                svb.i2.setAlpha((int) (alpha7 * 0.7f));
                canvas.drawRoundRect(rectF3, ul.M(32.0f), ul.M(32.0f), svb.i2);
                svb.i2.setAlpha(alpha7);
                canvas.translate(qd2Var.ka + ul.M(4.0f), qd2Var.la);
                Drawable drawable = svb.L3;
                int i28 = i8;
                drawable.setBounds(i28, i28, drawable.getIntrinsicWidth(), svb.L3.getIntrinsicHeight());
                svb.L3.draw(canvas);
                canvas.translate(svb.L3.getIntrinsicWidth() + ul.M(6.0f), f8);
                qd2Var.ma.draw(canvas);
                canvas.restore();
                if (qd2Var.p2 != null && amVar.R0 && qd2Var.z2 == 0) {
                    int i29 = fma.T0;
                    int i30 = i2;
                    if (i29 > i30) {
                        M2 = ul.M(i29 - i30);
                        z3 = fma.T0 < 10 ? i28 : true;
                    } else {
                        M2 = ul.M(i29);
                    }
                    int M12 = (int) (amVar.L0 + ul.M(9.0f));
                    int M13 = (int) (amVar.M0 + ul.M(6.0f));
                    RectF rectF4 = rectF;
                    rectF4.set(M12 - ul.M(4.0f), M13 - ul.M(1.5f), ul.M(z3 ? 2.0f : f8) + ul.M(4.0f) + qd2Var.Y1 + M12, ul.M(1.5f) + qd2Var.p2.getHeight() + M13);
                    canvas.drawRoundRect(rectF4, M2, M2, qd2Var.b2(str));
                    canvas.save();
                    if (!z3) {
                        i30 = i28;
                    }
                    canvas.translate(M12 + i30, M13);
                    qd2Var.p2.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean A2() {
        if (this.T5 != null) {
            return this.X5;
        }
        return this.G;
    }

    public final void A3(float f, float f2, boolean z) {
        float f3;
        boolean z2;
        if (this.f != z) {
            this.f = z;
            Q();
            if (z) {
                invalidate();
            }
        }
        am amVar = this.T0;
        float f4 = f - amVar.M0;
        float measuredHeight = f2 - (getMeasuredHeight() - amVar.x());
        float f5 = amVar.O0;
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
        amVar.B1 = z2;
    }

    public final void B(int i, int i2, int i3) {
        int l1;
        boolean z;
        int i4;
        boolean z2;
        gs9 gs9Var;
        boolean z3;
        if (this.S5.r4()) {
            this.d7 = ul.M(31.0f) + i3;
        } else if (e4()) {
            this.d7 = ul.M(31.0f) + i3;
        } else {
            xb9 xb9Var = this.N;
            if (!xb9Var.p) {
                l1 = xb9Var.r;
            } else {
                l1 = this.S5.l1();
            }
            boolean z4 = false;
            if (!xb9Var.p) {
                if (i - l1 >= i2 && !this.S5.w2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.T1) {
                    this.u0 = ul.M(14.0f) + this.u0;
                }
            } else if ((this.u1 || ((!this.Q1 || this.S5.r4()) && !g2() && !this.R1 && !this.S1 && !this.T1)) && i - l1 >= i2 && !this.S5.w2) {
                z = false;
            } else {
                z = true;
            }
            if (this.S5.G4()) {
                z = true;
            }
            if (xb9Var.p && (gs9Var = this.S5.y2) != null) {
                ArrayList arrayList = gs9Var.h;
                ArrayList arrayList2 = gs9Var.g;
                if (!arrayList2.isEmpty() && !gs9Var.d && !gs9Var.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((zq9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((cr9) f10.g(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            k97 k97Var = this.S5;
            if ((k97Var.F2 && xb9Var.p) || ((k97Var.J2 && xb9Var.p) || k97Var.w3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (xb9Var.p && P2() && !TextUtils.isEmpty(this.S5.z) && !this.v1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!w2()) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.u0 = ul.M(i4) + this.u0;
                    this.e7 = true;
                }
                int M = ul.M(31.0f) + Math.max(i3, l1);
                this.d7 = M;
                boolean P3 = this.S5.P3();
                int i6 = this.P9;
                if (P3) {
                    i6 += ul.M(17.0f);
                }
                this.d7 = ez6.e(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - l1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.d7 = ul.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.d7 = ul.M(31.0f) + Math.max(i3, l1 + i2);
                }
            }
            if (t2()) {
                this.d7 = ul.M(31.0f) + i;
            }
        }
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
        this.Jb.setInterpolator(n63.f);
        this.Gb = i;
        this.Fb = i2;
        this.Jb.addUpdateListener(new g30((byte) 2, this, z));
        this.Jb.addListener(new a8((byte) 18, this, z));
        this.Ib = true;
        this.Jb.start();
    }

    public final void B1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.B1(android.graphics.Canvas, int):void");
    }

    public final boolean B2() {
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

    public final void B3(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        gs9 gs9Var;
        xd2 xd2Var;
        h97 h97Var;
        k97 k97Var;
        this.Ec = i;
        this.Gc = i2;
        this.Hc = i3;
        this.K0 = i4;
        this.L0 = i5;
        this.Jc = f2;
        this.Ic = f;
        this.rb = i5;
        this.sb = i6;
        this.tb = i7;
        this.Fc = i8;
        if ((!this.K5.isEmpty() || (this.s != null && (k97Var = this.S5) != null && k97Var.D == 27)) && this.qb != f2) {
            invalidate();
        }
        this.qb = f2;
        if (i3 != this.L0 || f != this.M0) {
            this.M0 = f;
            this.L0 = i3;
        }
        if (this.S5 != null && h2() && this.S5.Q5()) {
            invalidate();
        }
        k97 k97Var2 = this.S5;
        if (k97Var2 != null && k97Var2.B2 != null) {
            int i11 = i - this.t0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.S5.B2.size();
                xd2Var = this.xb;
                if (i12 >= size || ((h97) this.S5.B2.get(i12)).r(this.S5.B2, xd2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.S5.B2.size()) {
                float r = ((h97) this.S5.B2.get(i13)).r(this.S5.B2, xd2Var);
                float l = h97Var.f + r + h97Var.l(xd2Var) + h97Var.h;
                float f3 = i11;
                if (p2(r, l, f3, i11 + i2)) {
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
                        pm pmVar = (pm) this.Pa.a.get(i17);
                        if (pmVar != null && pmVar.n) {
                            float y = (0.0f - getY()) - pmVar.r;
                            float y2 = (this.h - getY()) - pmVar.r;
                            Rect rect = pmVar.e;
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
        k97 k97Var3 = this.S5;
        if (k97Var3 != null && (gs9Var = k97Var3.y2) != null) {
            ArrayList arrayList = gs9Var.g;
            int i18 = i - this.t0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                cr9 cr9Var = (cr9) arrayList.get(i21);
                if (cr9Var.T || cr9Var.U) {
                    float f4 = cr9Var.P;
                    float f5 = i18 + i2;
                    if (p2(f4, cr9Var.J() + f4, i18, f5)) {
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
                pd2 pd2Var = (pd2) arrayList2.get(i24);
                int i25 = pd2Var.b + this.jb;
                if (p2(i25, i25 + pd2Var.c, this.Ec, i10 + this.Gc)) {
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
        if (this.X8) {
            if (Math.abs(this.i9 - Math.max(Math.min(ul.M(4.0f) + (-this.Fc), this.g9 - ul.M(42.0f)), ul.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        xb9 xb9Var = this.N;
        int i26 = xb9Var.c;
        boolean p2 = p2(i26, i26 + xb9Var.m, this.Ec, i9 + this.Gc);
        if (this.X4 != p2) {
            this.X4 = p2;
            invalidate();
        }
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
        P3(true, z2, false);
    }

    public final void C0() {
        k97 k97Var;
        kd2 kd2Var;
        TLRPC.WebPage webPage;
        TLRPC.User user;
        TLRPC.MessageMedia messageMedia;
        if (this.S5.u2() && !this.S5.n5()) {
            k97 k97Var2 = this.S5;
            if (!k97Var2.O0) {
                if (this.hb != null && k97Var2.p4()) {
                    this.hb.W0(this);
                    return;
                } else {
                    J3(this.g1, this.h1);
                    return;
                }
            }
        }
        k97 k97Var3 = this.S5;
        int i = k97Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = k97Var3.k;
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
                            this.hb.T1(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !k97Var3.N2()) {
            k97 k97Var4 = this.S5;
            int i3 = k97Var4.D;
            if (i3 == 12) {
                long j = k97.o1(k97Var4.k).user_id;
                if (j != 0) {
                    user = qh7.s1(this.c6).X1(Long.valueOf(j));
                } else {
                    user = null;
                }
                this.hb.V(this, user, this.g1, this.h1);
            } else if (i3 == 5) {
                if (this.Q3 != -1) {
                    D0(false);
                } else if (MediaController.z().H(this.S5) && !MediaController.z().G()) {
                    MediaController.z().U(this.S5, true);
                } else {
                    this.hb.i2(this, this.S5);
                }
            } else if (i3 == 8) {
                int i4 = this.Q3;
                if (i4 != -1 && (i4 != 1 || !this.B1 || !this.J5)) {
                    if (i4 == 2 || i4 == 0) {
                        D0(false);
                        return;
                    }
                    return;
                }
                this.hb.p0(this, this.g1, this.h1, false);
            } else if (this.L1 != 4 && !k97Var4.E2(true)) {
                k97 k97Var5 = this.S5;
                int i5 = k97Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.L1;
                    if (b == 1) {
                        if (this.Q3 == -1) {
                            this.hb.p0(this, this.g1, this.h1, false);
                            return;
                        }
                        return;
                    } else if (k97Var5.a1 != null) {
                        kd2 kd2Var2 = this.hb;
                        if (kd2Var2 != null) {
                            kd2Var2.p0(this, this.g1, this.h1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.Q3 == -1 && (webPage = k97.o1(k97Var5.k).webpage) != null) {
                            String str = webPage.embed_url;
                            if (str != null && str.length() != 0) {
                                this.hb.v1(this.S5, webPage.embed_url, webPage.site_name, webPage.description, webPage.url, webPage.embed_width, webPage.embed_height);
                                return;
                            } else {
                                q11.u(getContext(), webPage.url);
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
                    } else if (Build.VERSION.SDK_INT >= 26 && (kd2Var = this.hb) != null) {
                        if (i5 == 16) {
                            kd2Var.u(this, 0.0f, 0.0f);
                            return;
                        } else {
                            kd2Var.Z1(this, this.U3, this.V3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.hb.p0(this, this.g1, this.h1, false);
            } else if (this.Q3 != -1 && (!this.y1 || (!this.J5 && (((k97Var = this.S5) == null || !k97Var.E2(true)) && (!fma.w0 || !this.B1))))) {
                if (this.y1) {
                    D0(true);
                    return;
                }
                int i6 = this.Q3;
                if (i6 == 0 || i6 == 3) {
                    D0(false);
                }
            } else {
                this.hb.p0(this, this.g1, this.h1, false);
            }
        } else {
            int i7 = this.Q3;
            if (i7 == -1) {
                this.hb.p0(this, this.g1, this.h1, false);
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
        Drawable a2;
        float f7;
        float f8;
        float f9;
        boolean z6;
        boolean z7;
        String str;
        Drawable a22;
        float r;
        float f10;
        String str2;
        Drawable a23;
        if (f4 != 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f11 = (f4 * 0.5f) + 0.5f;
        float f12 = f * f4;
        this.N.getClass();
        int alpha = svb.T2.getAlpha();
        float c2 = c2(f2);
        StaticLayout staticLayout = this.va;
        xd2 xd2Var = this.xb;
        float f13 = 0.0f;
        if (staticLayout == null && !xd2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = xd2Var.i1;
            if (z8) {
                f5 = this.R9;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = xd2Var.G;
            d = 1.0d;
            if (z9 && xd2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && xd2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && xd2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.Nb || !xd2Var.m1) && z8 && !z3) {
                float f15 = xd2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = xd2Var.L1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            f97 f97Var = this.K;
            if (f97Var != null) {
                e97 e97Var = f97Var.m;
                if (e97Var.j) {
                    f14 += e97Var.g;
                }
            }
            if (xd2Var.x0) {
                f14 += this.yd;
            }
            boolean G3 = G3();
            k97 k97Var = this.S5;
            if (G3) {
                if (k97Var.Q5()) {
                    a2 = a2("drawableMsgStickerReplies");
                } else {
                    a2 = svb.b4;
                }
            } else if (!k97Var.P3()) {
                if (z) {
                    a2 = svb.R3;
                } else {
                    a2 = svb.Q3;
                }
            } else {
                a2 = a2("drawableMsgOutReplies");
            }
            float r2 = mg0.r(a2, f14, c2, svb.T2.getTextSize());
            if (z3) {
                f7 = xd2Var.L1 * f12;
            } else if (z4) {
                f7 = (1.0f - xd2Var.L1) * f12;
            } else {
                f7 = f12;
            }
            a2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, xg4.e(ul.M(3.0f) + r2, this.wa, 2.0f, f14), a2.getBounds().centerY());
            }
            a2.draw(canvas);
            a2.setAlpha(255);
            if (xd2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = r2;
                    svb.T2.setAlpha((int) ((1.0d - xd2Var.L1) * alpha));
                    canvas.translate(f14 + f8 + ul.M(3.0f), c2);
                    xd2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = r2;
                }
                svb.T2.setAlpha((int) (alpha * f7));
            } else {
                f8 = r2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + ul.M(3.0f), c2);
            StaticLayout staticLayout2 = this.va;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = xd2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.va != null) {
                f13 = f8 + this.wa + ul.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (xd2Var.G) {
                svb.T2.setAlpha(alpha);
            }
            xd2Var.K = f14;
        }
        if (this.sa != null) {
            boolean z10 = xd2Var.i1;
            if (z10) {
                f10 = this.R9;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.Nb || !xd2Var.m1) && z10) {
                float f18 = xd2Var.L;
                float f19 = xd2Var.L1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            f97 f97Var2 = this.K;
            if (f97Var2 != null) {
                e97 e97Var2 = f97Var2.m;
                if (e97Var2.j) {
                    f17 += e97Var2.g;
                }
            }
            if (xd2Var.x0) {
                f17 += this.yd;
            }
            boolean G32 = G3();
            k97 k97Var2 = this.S5;
            if (G32) {
                if (k97Var2.Q5()) {
                    a23 = a2("drawableMsgStickerViews");
                } else {
                    a23 = svb.a4;
                }
            } else if (!k97Var2.P3()) {
                if (z) {
                    a23 = svb.N3;
                } else {
                    a23 = svb.M3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                a23 = a2(str2);
            }
            float r3 = mg0.r(a23, f17, ul.M(1.5f) + c2, svb.T2.getTextSize() - ul.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((ul.M(3.0f) + a23.getIntrinsicWidth()) + this.ta) / 2.0f) + f17, a23.getBounds().centerY());
            }
            a23.setAlpha((int) (f12 * 255.0f));
            a23.draw(canvas);
            a23.setAlpha(255);
            if (xd2Var.e2 != null) {
                canvas.save();
                svb.T2.setAlpha((int) ((d - xd2Var.L1) * alpha));
                canvas.translate(f17 + r3 + ul.M(3.0f), c2);
                xd2Var.e2.draw(canvas);
                canvas.restore();
                svb.T2.setAlpha((int) (alpha * xd2Var.L1));
            }
            canvas.save();
            canvas.translate(f17 + r3 + ul.M(3.0f), c2);
            this.sa.draw(canvas);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.ta + r3 + ul.M(f6) + f13;
            if (xd2Var.e2 != null) {
                svb.T2.setAlpha(alpha);
            }
            xd2Var.M = f17;
        }
        boolean z11 = this.s6;
        if (!z11 && !xd2Var.C) {
            return;
        }
        boolean z12 = xd2Var.i1;
        if (z12) {
            f9 = this.R9;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = xd2Var.C;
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
            float f21 = xd2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f22 = xd2Var.L1;
                f20 = (f20 * f22) + ((1.0f - f22) * f21);
            }
        }
        f97 f97Var3 = this.K;
        if (f97Var3 != null) {
            e97 e97Var3 = f97Var3.m;
            if (e97Var3.j) {
                f20 += e97Var3.g;
            }
        }
        if (xd2Var.x0) {
            f20 += this.yd;
        }
        boolean G33 = G3();
        k97 k97Var3 = this.S5;
        if (G33) {
            if (k97Var3.Q5()) {
                a22 = a2("drawableMsgStickerPinned");
            } else {
                a22 = svb.Z3;
            }
        } else if (!k97Var3.P3()) {
            if (z) {
                a22 = svb.V3;
            } else {
                a22 = svb.U3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            a22 = a2(str);
        }
        if (xd2Var.C) {
            boolean z14 = this.s6;
            float f23 = xd2Var.L1;
            float f24 = f12 * 255.0f;
            if (z14) {
                a22.setAlpha((int) (f24 * f23));
                r = mg0.r(a22, f20, c2, svb.T2.getTextSize() + ul.M(1.0f));
            } else {
                a22.setAlpha((int) ((1.0f - f23) * f24));
                r = mg0.r(a22, f20, c2, svb.T2.getTextSize() + ul.M(1.0f));
            }
        } else {
            a22.setAlpha((int) (f12 * 255.0f));
            r = mg0.r(a22, f20, c2, svb.T2.getTextSize() + ul.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (r / 2.0f) + f20, a22.getBounds().centerY());
        }
        a22.draw(canvas);
        a22.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        xd2Var.D = f20;
    }

    public final boolean C2(float f) {
        if (this.N6 != null) {
            int i = this.P6;
            if (f >= i && f <= i + this.Q6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void C3(int r21, defpackage.k97 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.C3(int, k97):void");
    }

    public final void D0(boolean z) {
        float f;
        k97 k97Var;
        k97 k97Var2;
        TLRPC.PhotoSize photoSize;
        String str;
        int i;
        RadialProgress2 radialProgress2;
        int i2;
        k97 k97Var3;
        if (this.hb != null && this.S5.p4() && this.S5.u2() && !this.S5.n5() && !this.S5.O0) {
            this.hb.W0(this);
            return;
        }
        k97 k97Var4 = this.S5;
        if (k97Var4 != null && !k97Var4.N2()) {
            this.S5.P = true;
        }
        int i3 = this.Q3;
        RadialProgress2 radialProgress22 = this.Q0;
        int i4 = this.c6;
        am amVar = this.T0;
        RadialProgress2 radialProgress23 = this.P0;
        if (i3 == 0 && (!this.y1 || z)) {
            byte b = this.L1;
            if (b != 3 && b != 5 && (b != 7 || (k97Var3 = this.S5) == null || !k97Var3.T4() || !this.S5.z0)) {
                if (z) {
                    radialProgress22.o(false, 0.0f);
                } else {
                    radialProgress23.o(false, 0.0f);
                }
                if (this.g4 != null && (amVar.E() || this.h4 == null)) {
                    photoSize = this.g4;
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !"s".equals(photoSize.type)) {
                        str = this.j4;
                    } else {
                        str = this.k4;
                    }
                } else {
                    photoSize = this.h4;
                    str = this.k4;
                }
                if (k97.S5(this.S5.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                k97 k97Var5 = this.S5;
                int i5 = k97Var5.D;
                if (i5 != 1 && i5 != 20) {
                    if (i5 == 8) {
                        df4.H(i4).Z(this.M1, this.S5, 2, 0);
                        if (this.S5.H0 > 0) {
                            z0(this.M1);
                        }
                        radialProgress2 = radialProgress23;
                    } else if (this.Nb) {
                        if (k97Var5.l4()) {
                            df4 H = df4.H(i4);
                            TLRPC.Document F0 = this.S5.F0();
                            k97 k97Var6 = this.S5;
                            if (k97.S5(k97Var6.k)) {
                                i2 = 2;
                            } else {
                                i2 = 1;
                            }
                            H.Z(F0, k97Var6, 2, i2);
                            radialProgress2 = radialProgress23;
                        } else {
                            k97 k97Var7 = this.S5;
                            k97Var7.h0 = 2.0f;
                            TLRPC.Document F02 = k97Var7.F0();
                            amVar.r = true;
                            String str2 = str;
                            radialProgress2 = radialProgress23;
                            amVar.Z(sr5.b(F02), null, sr5.f(photoSize, F02), str2, null, F02.size, null, this.S5, 0);
                        }
                        this.Ab = true;
                        invalidate();
                    } else {
                        radialProgress2 = radialProgress23;
                        if (i5 == 9) {
                            df4.H(i4).Z(this.M1, this.S5, 2, 0);
                            if (this.S5.H0 > 0) {
                                z0(this.M1);
                            }
                        } else {
                            byte b2 = this.L1;
                            if (b2 == 4) {
                                df4.H(i4).Z(this.M1, this.S5, 1, i);
                                k97 k97Var8 = this.S5;
                                if (k97Var8.H0 > 0) {
                                    z0(k97Var8.F0());
                                }
                            } else if (i5 == 0 && b2 != 0) {
                                if (b2 == 2) {
                                    amVar.r = true;
                                    amVar.Z(sr5.b(this.M1), null, sr5.c(this.g4, this.M1), this.k4, null, this.M1.size, null, this.S5, i);
                                    k97 k97Var9 = this.S5;
                                    k97Var9.h0 = 2.0f;
                                    if (k97Var9.H0 > 0) {
                                        z0(k97Var9.F0());
                                    }
                                } else if (b2 == 1) {
                                    df4.H(i4).Z(this.M1, this.S5, 2, 0);
                                } else if (b2 == 8) {
                                    amVar.Z(sr5.b(this.M1), this.j4, sr5.c(this.g4, this.M1), "b1", null, 0L, "jpg", this.S5, 1);
                                }
                            } else {
                                amVar.r = true;
                                amVar.Z(sr5.f(this.g4, this.f4), this.j4, sr5.f(this.h4, this.f4), this.k4, this.i4, 0L, null, this.S5, 0);
                            }
                        }
                    }
                } else {
                    radialProgress2 = radialProgress23;
                    amVar.r = true;
                    amVar.Z(sr5.f(this.g4, this.f4), this.j4, sr5.f(this.h4, this.f4), this.k4, this.i4, this.g4.size, null, this.S5, i);
                }
                this.S5.l1 = false;
                this.Q3 = 1;
                if (z) {
                    radialProgress22.setIcon(14, false, true);
                } else {
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                }
                invalidate();
                return;
            }
            if (this.Z3 == 0) {
                df4.H(i4).Z(this.M1, this.S5, 2, 0);
                this.S5.l1 = false;
            }
            if (this.hb.i2(this, this.S5)) {
                if (this.Y3 == 2 && this.Z3 != 1) {
                    this.Z3 = 1;
                    radialProgress23.o(false, 0.0f);
                    radialProgress23.k(getMiniIconForCurrentState(), false, true);
                }
                U3();
                this.Q3 = 1;
                radialProgress23.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (i3 == 1 && (!this.y1 || z)) {
            amVar.r = false;
            byte b3 = this.L1;
            if (b3 != 3 && b3 != 5 && (b3 != 7 || (k97Var2 = this.S5) == null || !k97Var2.T4())) {
                if (this.S5.O3() && !this.y1 && (this.S5.o4() || this.S5.Z2())) {
                    if (radialProgress23.i.q != 6) {
                        this.hb.x1(this);
                        return;
                    }
                    return;
                }
                k97 k97Var10 = this.S5;
                k97Var10.l1 = true;
                byte b4 = this.L1;
                if (b4 != 2 && b4 != 4 && b4 != 1 && b4 != 8) {
                    int i6 = k97Var10.D;
                    if (i6 != 0 && i6 != 1 && i6 != 20 && i6 != 8 && i6 != 5) {
                        if (i6 == 9) {
                            df4.H(i4).g(this.S5.F0());
                        }
                    } else {
                        rr5 z2 = rr5.z();
                        String str3 = amVar.R;
                        if (str3 != null) {
                            z2.s.b(new vq5(z2, str3, (byte) 3));
                        }
                        amVar.c();
                    }
                } else {
                    df4.H(i4).g(this.M1);
                }
                this.Q3 = 0;
                if (z) {
                    radialProgress22.setIcon(2, false, true);
                } else {
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                }
                invalidate();
            } else if (MediaController.z().U(this.S5, true)) {
                this.Q3 = 0;
                radialProgress23.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (i3 == 2) {
            k97 k97Var11 = this.S5;
            if (k97Var11 != null && k97Var11.D == 23) {
                this.hb.p0(this, 0.0f, 0.0f, false);
            } else if (this.L1 == 7 && k97Var11 != null && k97Var11.T4()) {
                if (this.Z3 == 0) {
                    df4.H(i4).Z(this.M1, this.S5, 2, 0);
                    this.S5.l1 = false;
                }
                if (this.hb.i2(this, this.S5)) {
                    if (this.Y3 == 2 && this.Z3 != 1) {
                        this.Z3 = 1;
                        radialProgress23.o(false, 0.0f);
                        radialProgress23.k(getMiniIconForCurrentState(), false, true);
                    }
                    U3();
                    this.Q3 = 1;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
                if (this.Nb) {
                    this.Ab = true;
                    invalidate();
                }
            } else {
                byte b5 = this.L1;
                if (b5 != 3 && b5 != 5) {
                    if (this.Nb) {
                        k97 k97Var12 = MediaController.z().v0;
                        if (k97Var12 == null || !k97Var12.h4()) {
                            amVar.u0 = true;
                            amVar.w0(false);
                        }
                    } else {
                        amVar.u0 = true;
                        amVar.w0(false);
                    }
                    this.S5.h0 = 0.0f;
                    this.Q3 = -1;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    return;
                }
                radialProgress23.o(false, 0.0f);
                df4.H(i4).Z(this.M1, this.S5, 2, 0);
                this.S5.l1 = false;
                this.Q3 = 4;
                radialProgress23.setIcon(getIconForCurrentState(), true, true);
                invalidate();
            }
        } else if (i3 != 3 && i3 != 0) {
            if (i3 == 4) {
                byte b6 = this.L1;
                if (b6 == 3 || b6 == 5 || (b6 == 7 && (k97Var = this.S5) != null && k97Var.T4())) {
                    if ((this.S5.O3() && (this.S5.o4() || this.S5.Z2())) || this.S5.n4()) {
                        kd2 kd2Var = this.hb;
                        if (kd2Var != null && radialProgress23.i.q != 6) {
                            kd2Var.x1(this);
                            return;
                        }
                        return;
                    }
                    this.S5.l1 = true;
                    df4.H(i4).g(this.M1);
                    this.Q3 = 2;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
            }
        } else {
            if (this.Y3 == 2 && this.Z3 != 1) {
                this.Z3 = 1;
                f = 0.0f;
                radialProgress23.o(false, 0.0f);
                radialProgress23.k(getMiniIconForCurrentState(), false, true);
            } else {
                f = 0.0f;
            }
            kd2 kd2Var2 = this.hb;
            if (kd2Var2 != null) {
                kd2Var2.p0(this, f, f, false);
            }
        }
    }

    public final void D1(Canvas canvas, float f, Runnable runnable) {
        j87 j87Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        k97 k97Var = this.S5;
        if (k97Var != null && k97Var.S4()) {
            RadialProgress2 radialProgress2 = this.P0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            oq6 oq6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((ul.W1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * ul.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((ul.W1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * ul.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = ul.P;
            rectF3.set(rectF2);
            rectF3.inset(-ul.M(1.0f), -ul.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (y2()) {
                j87Var = this.O6;
            } else {
                j87Var = this.N6;
            }
            oq6Var.B = j87Var;
            radialProgress2.j.B = j87Var;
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
                canvas2.scale(f4, f4, rectF2.centerX(), ul.T1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.a1 == null) {
                    d99 d99Var = new d99(2131624022, ul.M(32.0f), ul.M(32.0f), true, null);
                    this.a1 = d99Var;
                    d99Var.N(this);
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
                    i2 = svb.w0(i3, this.fc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.b1.setColor(i2);
                this.d1.setColor(i2);
                oq6Var.a(false);
                this.b1.setShader(oq6Var.d.getShader());
                this.d1.setShader(oq6Var.d.getShader());
                rectF3.set(this.a1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.b1);
                this.a1.m(canvas, this.c1, false, 0L, 0);
                canvas.restore();
                canvas.restore();
                this.d1.setAlpha((int) (255.0f * f3));
                this.d1.setStrokeWidth(ul.M(1.66f));
                RectF rectF4 = this.e4;
                rectF4.set(rectF2);
                rectF4.inset(ul.M(3.0f), ul.M(3.0f));
                a6a a6aVar = this.G4;
                canvas.drawArc(rectF4, -90.0f, (1.0f - a6aVar.K) * (-360.0f), false, this.d1);
                n0c n0cVar = this.o5;
                if (n0cVar == null) {
                    n0cVar = new n0c();
                    this.o5 = n0cVar;
                }
                n0cVar.a((1.0f - a6aVar.K) * (-360.0f), f3, canvas, this.d1, rectF4);
                canvas2 = canvas;
            } else {
                d99 d99Var2 = this.a1;
                if (d99Var2 != null) {
                    d99Var2.y(true);
                    this.a1 = null;
                    if (this.o5 != null) {
                        this.o5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, ul.M((f * 1.5f) + 10.0f) * f, this.Z0);
            canvas2.restore();
            if (this.Y0 == null) {
                uc1 uc1Var = new uc1(3);
                this.Y0 = uc1Var;
                z = false;
                uc1Var.g(-1, 0, 0);
                uc1 uc1Var2 = this.Y0;
                uc1Var2.i = 14.0f;
                uc1Var2.e(10.0f);
                this.Y0.a.setStrokeWidth(ul.O(1.5f));
                z2 = true;
                this.Y0.f(1, false, false);
                this.Y0.j = -ul.O(0.33f);
                this.Y0.k = ul.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            uc1 uc1Var3 = this.Y0;
            uc1Var3.i = f * 14.0f;
            uc1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - ul.M(10.0f), sin - ul.M(10.0f), ul.M(10.0f) + cos, ul.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, ul.M(10.0f) * f, paint);
            uc1 uc1Var4 = this.Y0;
            if (ul.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            uc1Var4.d(z2);
            uc1 uc1Var5 = this.Y0;
            uc1Var5.n = cos;
            uc1Var5.o = sin;
            uc1Var5.b(canvas2, f);
            canvas2.restore();
            return;
        }
        runnable.run();
    }

    public final void D3() {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.S5.P3()) {
            TextPaint textPaint = svb.o2;
            int i5 = svb.Wc;
            textPaint.setColor(svb.w0(i5, this.fc));
            svb.x2.setColor(svb.w0(i5, this.fc));
            svb.p2.setColor(svb.w0(i5, this.fc));
            svb.q2.setColor(svb.w0(i5, this.fc));
            svb.r2.setColor(svb.w0(i5, this.fc));
            TextPaint textPaint2 = svb.x2;
            TextPaint textPaint3 = svb.Z2;
            TextPaint textPaint4 = svb.a3;
            TextPaint textPaint5 = svb.o2;
            TextPaint textPaint6 = svb.p2;
            TextPaint textPaint7 = svb.q2;
            TextPaint textPaint8 = svb.r2;
            int w0 = svb.w0(svb.Yc, this.fc);
            textPaint8.linkColor = w0;
            textPaint7.linkColor = w0;
            textPaint6.linkColor = w0;
            textPaint5.linkColor = w0;
            textPaint4.linkColor = w0;
            textPaint3.linkColor = w0;
            textPaint2.linkColor = w0;
        } else {
            TextPaint textPaint9 = svb.o2;
            int i6 = svb.Vc;
            textPaint9.setColor(svb.w0(i6, this.fc));
            svb.x2.setColor(svb.w0(i6, this.fc));
            svb.p2.setColor(svb.w0(i6, this.fc));
            svb.q2.setColor(svb.w0(i6, this.fc));
            svb.r2.setColor(svb.w0(i6, this.fc));
            TextPaint textPaint10 = svb.x2;
            TextPaint textPaint11 = svb.Z2;
            TextPaint textPaint12 = svb.a3;
            TextPaint textPaint13 = svb.o2;
            TextPaint textPaint14 = svb.p2;
            TextPaint textPaint15 = svb.q2;
            TextPaint textPaint16 = svb.r2;
            int w02 = svb.w0(svb.Xc, this.fc);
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
            fd2 fd2Var = this.F4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.S5.P3()) {
                        int w03 = svb.w0(svb.nc, this.fc);
                        int w04 = svb.w0(svb.oc, this.fc);
                        int i7 = svb.qc;
                        fd2Var.f(w03, w04, svb.w0(i7, this.fc), svb.w0(i7, this.fc), svb.w0(svb.pc, this.fc));
                    } else if (this.Q1 && this.q8 != null) {
                        int b2 = svb.b(svb.w0(svb.le, this.fc), this.q8.h());
                        int b3 = svb.b(svb.w0(svb.me, this.fc), this.q8.h());
                        int i8 = svb.oe;
                        fd2Var.f(b2, b3, svb.b(svb.w0(i8, this.fc), this.q8.h()), svb.b(svb.w0(i8, this.fc), this.q8.h()), svb.b(svb.w0(svb.ne, this.fc), this.q8.h()));
                    } else {
                        int w05 = svb.w0(svb.le, this.fc);
                        int w06 = svb.w0(svb.me, this.fc);
                        int i9 = svb.oe;
                        fd2Var.f(w05, w06, svb.w0(i9, this.fc), svb.w0(i9, this.fc), svb.w0(svb.ne, this.fc));
                    }
                }
            } else {
                boolean P3 = this.S5.P3();
                a6a a6aVar = this.G4;
                if (P3) {
                    int w07 = svb.w0(svb.rc, this.fc);
                    int w08 = svb.w0(svb.tc, this.fc);
                    int w09 = svb.w0(svb.sc, this.fc);
                    a6aVar.p = w07;
                    a6aVar.q = w08;
                    a6aVar.r = w09;
                    int w010 = svb.w0(svb.nc, this.fc);
                    int w011 = svb.w0(svb.oc, this.fc);
                    int i10 = svb.qc;
                    fd2Var.f(w010, w011, svb.w0(i10, this.fc), svb.w0(i10, this.fc), svb.w0(svb.pc, this.fc));
                } else if (this.Q1 && this.q8 != null) {
                    int b4 = svb.b(svb.w0(svb.pe, this.fc), this.q8.h());
                    int b5 = svb.b(svb.w0(svb.re, this.fc), this.q8.h());
                    int b6 = svb.b(svb.w0(svb.qe, this.fc), this.q8.h());
                    a6aVar.p = b4;
                    a6aVar.q = b5;
                    a6aVar.r = b6;
                    int b7 = svb.b(svb.w0(svb.le, this.fc), this.q8.h());
                    int b8 = svb.b(svb.w0(svb.me, this.fc), this.q8.h());
                    int i11 = svb.oe;
                    fd2Var.f(b7, b8, svb.b(svb.w0(i11, this.fc), this.q8.h()), svb.b(svb.w0(i11, this.fc), this.q8.h()), svb.b(svb.w0(svb.ne, this.fc), this.q8.h()));
                } else {
                    int w012 = svb.w0(svb.pe, this.fc);
                    int w013 = svb.w0(svb.re, this.fc);
                    int w014 = svb.w0(svb.qe, this.fc);
                    a6aVar.p = w012;
                    a6aVar.q = w013;
                    a6aVar.r = w014;
                    int w015 = svb.w0(svb.le, this.fc);
                    int w016 = svb.w0(svb.me, this.fc);
                    int i12 = svb.oe;
                    fd2Var.f(w015, w016, svb.w0(i12, this.fc), svb.w0(i12, this.fc), svb.w0(svb.ne, this.fc));
                }
            }
        }
        k97 k97Var = this.S5;
        if (k97Var.D == 5) {
            TextPaint textPaint17 = svb.T2;
            if (t2()) {
                if (this.S5.P3()) {
                    i3 = svb.jc;
                } else {
                    i3 = svb.ee;
                }
            } else {
                i3 = svb.Zc;
            }
            int w017 = svb.w0(i3, this.fc);
            boolean y2 = y2();
            k97 k97Var2 = this.S5;
            if (y2) {
                if (k97Var2.P3()) {
                    i4 = svb.ec;
                } else {
                    i4 = svb.fe;
                }
            } else if (k97Var2.P3()) {
                i4 = svb.jc;
            } else {
                i4 = svb.ee;
            }
            textPaint17.setColor(qo2.f(getVideoTranscriptionProgress(), w017, svb.w0(i4, this.fc)));
        } else if (this.E6) {
            if (k97Var.Q5()) {
                svb.T2.setColor(svb.w0(svb.Zc, this.fc));
            } else {
                svb.T2.setColor(svb.w0(svb.be, this.fc));
            }
        } else if (k97Var.P3()) {
            TextPaint textPaint18 = svb.T2;
            if (y2()) {
                i2 = svb.ec;
            } else {
                i2 = svb.jc;
            }
            textPaint18.setColor(svb.w0(i2, this.fc));
        } else {
            TextPaint textPaint19 = svb.T2;
            if (y2()) {
                i = svb.fe;
            } else {
                i = svb.ee;
            }
            textPaint19.setColor(svb.w0(i, this.fc));
        }
    }

    public final void E() {
        StaticLayout staticLayout;
        if (this.S5.D == 20 && (staticLayout = this.ma) != null) {
            am amVar = this.T0;
            this.ka = iq1.y(amVar.N0, staticLayout.getWidth(), 2.0f, this.P6);
            this.la = iq1.y(amVar.O0, this.ma.getHeight(), 2.0f, this.R6 + amVar.M0);
        }
    }

    public final void E0() {
        int i;
        int i2;
        int i3 = this.Z3;
        int i4 = this.c6;
        RadialProgress2 radialProgress2 = this.P0;
        if (i3 == 0) {
            this.Z3 = 1;
            radialProgress2.o(false, 0.0f);
            k97 k97Var = this.S5;
            if (k97Var != null && !k97Var.N2()) {
                this.S5.P = true;
            }
            byte b = this.L1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    z0(this.M1);
                    df4 H = df4.H(i4);
                    TLRPC.Document document = this.M1;
                    k97 k97Var2 = this.S5;
                    if (k97.S5(k97Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    H.Z(document, k97Var2, 2, i2);
                    this.S5.l1 = false;
                }
            } else {
                df4 H2 = df4.H(i4);
                TLRPC.Document document2 = this.M1;
                k97 k97Var3 = this.S5;
                if (k97.S5(k97Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                H2.Z(document2, k97Var3, 2, i);
                this.S5.l1 = false;
            }
            radialProgress2.k(getMiniIconForCurrentState(), false, true);
            invalidate();
        } else if (i3 == 1) {
            byte b2 = this.L1;
            if ((b2 == 3 || b2 == 5 || b2 == 7) && MediaController.z().H(this.S5)) {
                MediaController.z().m(true, true, false, false);
            }
            this.Z3 = 0;
            this.S5.l1 = true;
            df4.H(i4).g(this.M1);
            radialProgress2.k(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final zc2 E1() {
        zc2 zc2Var = this.M4;
        if (zc2Var == null) {
            zc2 zc2Var2 = new zc2(this);
            this.M4 = zc2Var2;
            return zc2Var2;
        }
        return zc2Var;
    }

    public final boolean E2() {
        if (this.T5 != null) {
            return this.Y5;
        }
        return this.H;
    }

    public final boolean E3() {
        f97 f97Var;
        k97 k97Var = this.S5;
        if (k97Var != null && !k97Var.t1 && !k97Var.r4()) {
            c97 c97Var = this.L;
            if ((c97Var == null || ((f97Var = this.K) != null && f97Var.i && (c97Var.l & 8) == 0)) && !this.xb.x0) {
                if (!this.x || !k97.R4(this.S5.k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int F() {
        if (this.v1) {
            return 4;
        }
        return 8;
    }

    public final void F0() {
        k97 k97Var = this.S5;
        if (k97Var != null) {
            k97Var.L0 = !k97Var.L0;
            kd2 kd2Var = this.hb;
            if (kd2Var != null) {
                kd2Var.o1(this, true);
            }
        }
    }

    public final td2 F1() {
        td2 td2Var = this.X0;
        if (td2Var == null) {
            td2 td2Var2 = new td2(this);
            this.X0 = td2Var2;
            return td2Var2;
        }
        return td2Var;
    }

    public final boolean F2() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message;
        k97 k97Var = this.S5;
        if (!k97Var.l2) {
            if (k97.B0(k97Var.k) != 489000 || (message = this.S5.k) == null || message.fwd_from == null) {
                if (!this.S5.r4() && !this.S5.w3()) {
                    if (!this.i6 || this.x6) {
                        TLRPC.Message message2 = this.S5.k;
                        if (message2 == null || (messageFwdHeader = message2.fwd_from) == null || (peer = messageFwdHeader.from_id) == null || message2.via_bot_id == 0 || ai3.n(peer) != ai3.n(this.S5.k.peer_id)) {
                            if (!v2()) {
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

    public final boolean F3() {
        if (!u2()) {
            if ((this.K == null || (this.L.l & 4) != 0) && !this.Q1) {
                k97 k97Var = this.S5;
                if (k97Var != null) {
                    if (!k97Var.j2 && !k97Var.r4()) {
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

    public final boolean G(MotionEvent motionEvent) {
        RectF rectF;
        kd2 kd2Var;
        kg0 kg0Var;
        boolean z = false;
        if (this.o9 != null && (rectF = this.r9) != null && (this.ya != null || this.za != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) O1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.o9.getText());
                on0[] on0VarArr = (on0[]) spannableString.getSpans(0, spannableString.length(), on0.class);
                if (contains && on0VarArr != null && on0VarArr.length > 0) {
                    z = true;
                }
                this.Z2 = z;
                if (z && (kg0Var = this.b3) != null) {
                    kg0Var.setHotspot((int) motionEvent.getX(), (int) O1(motionEvent));
                    this.b3.setState(this.M2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.Z2 && (kd2Var = this.hb) != null) {
                    kd2Var.k(this);
                }
                kg0 kg0Var2 = this.b3;
                if (kg0Var2 != null) {
                    kg0Var2.setState(StateSet.NOTHING);
                }
                this.Z2 = false;
            }
            return this.Z2;
        }
        this.Z2 = false;
        return false;
    }

    public final void G0(Canvas canvas, float f) {
        ArrayList arrayList;
        float f2;
        float f3;
        if (this.o3 == null) {
            return;
        }
        float f4 = this.v3;
        float f5 = this.u3;
        xd2 xd2Var = this.xb;
        if (xd2Var.x0) {
            if (xd2Var.D0) {
                f4 -= getTranslationY();
                f3 = xd2Var.h0;
            } else if (xd2Var.t0) {
                float f6 = xd2Var.L1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (xd2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * xd2Var.s0);
            } else if (!k97.R4(this.S5.k) || !TextUtils.isEmpty(this.S5.z)) {
                f3 = xd2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (xd2Var.b1) {
            float f11 = xd2Var.L1;
            if (f11 != 1.0f) {
                i97 i97Var = xd2Var.c1;
                if (i97Var != null) {
                    arrayList = i97Var.f;
                } else {
                    arrayList = null;
                }
                qm qmVar = xd2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (i97Var != null) {
                    f2 = i97Var.e;
                } else {
                    f2 = 0.0f;
                }
                H0(f8, f9, canvas, arrayList, qmVar, false, f12, f2, true);
                i97 i97Var2 = this.o3;
                if (i97Var2 != null) {
                    arrayList2 = i97Var2.f;
                }
                ArrayList arrayList3 = arrayList2;
                qm qmVar2 = this.Pa;
                float f13 = f * xd2Var.L1;
                if (i97Var2 != null) {
                    f10 = i97Var2.e;
                }
                H0(f8, f9, canvas, arrayList3, qmVar2, true, f13, f10, true);
                return;
            }
        }
        i97 i97Var3 = this.o3;
        if (i97Var3 != null) {
            arrayList2 = i97Var3.f;
        }
        ArrayList arrayList4 = arrayList2;
        qm qmVar3 = this.Pa;
        if (i97Var3 != null) {
            f10 = i97Var3.e;
        }
        H0(f8, f9, canvas, arrayList4, qmVar3, true, f, f10, true);
    }

    public final boolean G1(nd2 nd2Var, ta6 ta6Var, Layout layout, int i) {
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
                    nd2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (nd2Var.b != i) {
            return false;
        }
        ta6Var.rewind();
        int spanStart = spanned.getSpanStart(this.C4);
        int spanEnd = spanned.getSpanEnd(this.C4);
        ta6Var.c = true;
        ta6Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, ta6Var);
        ta6Var.a();
        this.A4.k();
        return true;
    }

    public final boolean G2(k97 k97Var) {
        TLRPC.MessageFwdHeader messageFwdHeader = k97Var.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
            kd2 kd2Var = this.hb;
            if (kd2Var == null || kd2Var.L()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean G3() {
        k97 k97Var;
        k97 k97Var2;
        byte b = this.Kb;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!t2()) {
            if (!e4() && ((!this.E6 || ((this.o3 != null && !this.v1) || (!this.N.p && ((k97Var2 = this.S5) == null || (!k97Var2.N2() && !this.S5.h4()))))) && ((k97Var = this.S5) == null || k97Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    public final boolean H(MotionEvent motionEvent) {
        kd2 kd2Var;
        if (this.o9 == null || (kd2Var = this.hb) == null || !kd2Var.b()) {
            return false;
        }
        boolean contains = this.p9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.q9 == null) {
            this.q9 = new z51(this);
        }
        if (motionEvent.getAction() == 0) {
            this.q9.c(contains);
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                this.q9.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.q9.i) {
                this.hb.F1(this);
            }
            this.q9.c(false);
        } else if (motionEvent.getAction() == 3) {
            this.q9.c(false);
        }
        return this.q9.i;
    }

    public final void H0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.qm r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.H0(float, float, android.graphics.Canvas, java.util.ArrayList, qm, boolean, float, float, boolean):void");
    }

    public final boolean H1(nd2 nd2Var, ta6 ta6Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (G1(nd2Var, ta6Var, ((h97) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean H2(defpackage.k97 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.H2(k97):boolean");
    }

    public final void H3(int i, boolean z, boolean z2) {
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

    public final boolean I(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.I(android.view.MotionEvent):boolean");
    }

    public final void I0(Canvas canvas, float f) {
        nn7 nn7Var;
        k97 k97Var = this.S5;
        if (k97Var != null && !k97Var.r4()) {
            float f2 = this.t0;
            xd2 xd2Var = this.xb;
            if (xd2Var.m2) {
                float f3 = xd2Var.o2;
                float f4 = xd2Var.L1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (xd2Var.L1 != 1.0f && xd2Var.H0 && ((nn7Var = this.Oc) == null || !nn7Var.h)) {
                canvas.save();
                j87 j87Var = this.N6;
                if (j87Var != null) {
                    Rect bounds = j87Var.getBounds();
                    if (this.S5.P3() && !this.E6 && !this.F) {
                        canvas.clipRect(ul.M(4.0f) + bounds.left, ul.M(4.0f) + bounds.top, bounds.right - ul.M(10.0f), bounds.bottom - ul.M(4.0f));
                    } else {
                        canvas.clipRect(ul.M(4.0f) + bounds.left, ul.M(4.0f) + bounds.top, bounds.right - ul.M(4.0f), bounds.bottom - ul.M(4.0f));
                    }
                }
                H0(this.n0, f5, canvas, xd2Var.I0, xd2Var.P0, false, (1.0f - xd2Var.L1) * f, this.S5.x2, false);
                k97 k97Var2 = this.S5;
                H0(this.n0, f5, canvas, k97Var2.B2, this.Pa, true, f * xd2Var.L1, k97Var2.x2, false);
                canvas.restore();
            } else {
                k97 k97Var3 = this.S5;
                H0(this.n0, f5, canvas, k97Var3.B2, this.Pa, true, f, k97Var3.x2, false);
            }
        }
        if (E3()) {
            G0(canvas, f);
        }
    }

    public final void I1() {
        k97 k97Var = this.T5;
        if (k97Var == null) {
            k97Var = this.S5;
        }
        k97 k97Var2 = k97Var;
        this.S5 = null;
        w3(k97Var2, this.K, this.F, this.E, this.G, false);
    }

    public final boolean I2() {
        if (this.T5 != null) {
            return this.W5;
        }
        return this.F;
    }

    public final void I3() {
        am amVar = this.T0;
        J3((amVar.N0 / 2.0f) + amVar.L0, (amVar.O0 / 2.0f) + amVar.M0);
    }

    public final void J0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.J0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final boolean J2() {
        if (this.T5 != null) {
            return this.V5;
        }
        return this.E;
    }

    public final void J3(float f, float f2) {
        qd2 qd2Var;
        am amVar = this.T0;
        this.ea = (float) Math.sqrt(Math.pow(amVar.O0, 2.0d) + Math.pow(amVar.N0, 2.0d));
        k97 k97Var = this.S5;
        if (!k97Var.O0 && this.ba == 0.0f) {
            if (k97Var.D == 3) {
                k97Var.M1 = true;
                k97Var.Q0 = true;
                qd2Var = this;
                qd2Var.v3(k97Var, this.K, this.F, this.E, this.G, this.H);
                k97 k97Var2 = qd2Var.S5;
                k97Var2.Q0 = false;
                k97Var2.M1 = false;
                if (qd2Var.K != null) {
                    qd2Var.P0.o(false, 0.0f);
                }
            } else {
                qd2Var = this;
            }
            qd2Var.ca = f;
            qd2Var.da = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(t1f.a(qd2Var.ea * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(n63.j);
            duration.addUpdateListener(new lt1(qd2Var, (byte) 9));
            duration.addListener(new jd2(qd2Var, (byte) 0));
            duration.start();
        }
    }

    public final boolean K(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.K(android.view.MotionEvent):boolean");
    }

    public final boolean K0() {
        k97 k97Var;
        if (this.gc && (k97Var = this.S5) != null && k97Var.P3() && svb.w0(svb.ub, this.fc) != 0) {
            return true;
        }
        return false;
    }

    public final ColorFilter K1(int i, int i2) {
        ColorFilter[] colorFilterArr = this.Cd;
        if (colorFilterArr == null) {
            this.Dd = new int[3];
            colorFilterArr = new ColorFilter[3];
            this.Cd = colorFilterArr;
        }
        if (i2 != this.Dd[i] || colorFilterArr[i] == null) {
            this.Dd[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.Cd[i];
    }

    public final boolean K2() {
        if (this.Nb && this.Ob) {
            return true;
        }
        return false;
    }

    public final boolean K3() {
        kd2 kd2Var;
        if (getCurrentMessagesGroup() == null && (kd2Var = this.hb) != null && kd2Var.k2() != null && this.hb.k2().y(this.S5)) {
            return true;
        }
        return false;
    }

    public final boolean L(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.z7) {
            int x = (int) motionEvent.getX();
            int O1 = (int) O1(motionEvent);
            c97 c97Var = this.L;
            if (c97Var != null) {
                int i = c97Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof qd2)) {
                            qd2 qd2Var = (qd2) childAt;
                            if (qd2Var.z7 && qd2Var.K == this.K) {
                                int i3 = qd2Var.L.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - qd2Var.getLeft(), (O1(motionEvent) + getTop()) - qd2Var.getTop(), 0);
                                    boolean L = qd2Var.L(obtain);
                                    obtain.recycle();
                                    return L;
                                }
                            }
                        }
                    }
                }
            }
            int action = motionEvent.getAction();
            Drawable[] drawableArr = this.I2;
            if (action == 0) {
                if (this.A7.contains(x, O1)) {
                    if (this.S5.q4()) {
                        this.K2[1] = 2;
                        this.B7 = true;
                        Drawable drawable2 = drawableArr[1];
                        if (drawable2 != null) {
                            drawable2.setHotspot(x, O1);
                            drawableArr[1].setState(this.M2);
                        }
                        r2();
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.B7) {
                    kd2 kd2Var = this.hb;
                    if (kd2Var != null) {
                        if (this.w6) {
                            kd2Var.c1(this);
                        } else {
                            kd2Var.B0(this);
                        }
                    }
                    playSoundEffect(0);
                    Drawable drawable3 = drawableArr[1];
                    if (drawable3 != null) {
                        drawable3.setState(StateSet.NOTHING);
                    }
                    this.B7 = false;
                    r2();
                    return false;
                }
            } else if (motionEvent.getAction() == 2 && this.B7 && (drawable = drawableArr[1]) != null) {
                drawable.setHotspot(x, O1);
            }
        }
        return false;
    }

    public final boolean L0(android.graphics.Canvas r44, boolean r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.L0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final boolean L2() {
        k97 k97Var = this.S5;
        if (k97Var != null && k97Var.S4()) {
            return false;
        }
        return true;
    }

    public final boolean M(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.S5.D == 12) {
            rd2 rd2Var = this.v2;
            if (rd2Var == null) {
                rd2Var = new rd2(this);
                this.v2 = rd2Var;
            }
            qd2 qd2Var = rd2Var.a;
            k97 k97Var = qd2Var.S5;
            int[] iArr = qd2Var.M2;
            Drawable[] drawableArr = qd2Var.I2;
            if (k97Var.D == 12) {
                int x = (int) motionEvent.getX();
                int O1 = (int) qd2Var.O1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = rd2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < rd2Var.g.size(); i++) {
                            md2 md2Var = (md2) rd2Var.g.get(i);
                            float f = x;
                            float f2 = O1;
                            if (md2Var.e.contains(f, f2)) {
                                z51 z51Var = md2Var.f;
                                if (z51Var == null) {
                                    z51Var = new z51(qd2Var);
                                    md2Var.f = z51Var;
                                }
                                z51Var.c(true);
                                kg0 kg0Var = md2Var.g;
                                if (kg0Var != null) {
                                    kg0Var.setHotspot(f, f2);
                                    md2Var.g.setState(iArr);
                                }
                                qd2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = O1;
                    if (qd2Var.u2.contains(f3, f4)) {
                        rd2Var.h = true;
                        qd2Var.Va.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        qd2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (rd2Var.h) {
                        if (qd2Var.hb != null) {
                            ArrayList arrayList2 = rd2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                qd2Var.hb.t1(qd2Var, ((md2) rd2Var.g.get(0)).a);
                            } else {
                                qd2Var.hb.t1(qd2Var, 5);
                            }
                        }
                        qd2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        rd2Var.h = false;
                        qd2Var.Va.c(false);
                        qd2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = rd2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < rd2Var.g.size(); i2++) {
                            md2 md2Var2 = (md2) rd2Var.g.get(i2);
                            z51 z51Var2 = md2Var2.f;
                            if (z51Var2 != null && z51Var2.i) {
                                kd2 kd2Var = qd2Var.hb;
                                if (kd2Var != null) {
                                    kd2Var.t1(qd2Var, md2Var2.a);
                                }
                                kg0 kg0Var2 = md2Var2.g;
                                if (kg0Var2 != null) {
                                    kg0Var2.setState(StateSet.NOTHING);
                                }
                                md2Var2.f.c(false);
                                qd2Var.playSoundEffect(0);
                                qd2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (rd2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, O1);
                        return false;
                    }
                    ArrayList arrayList4 = rd2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= rd2Var.g.size()) {
                                break;
                            }
                            md2 md2Var3 = (md2) rd2Var.g.get(i3);
                            z51 z51Var3 = md2Var3.f;
                            if (z51Var3 != null && z51Var3.i) {
                                kg0 kg0Var3 = md2Var3.g;
                                if (kg0Var3 != null) {
                                    kg0Var3.setHotspot(x, O1);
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

    public void M0(Canvas canvas) {
        if (!this.S5.O0 && this.ba != 1.0f) {
            am amVar = this.T0;
            int[] iArr = amVar.X0;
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
            RectF rectF = ul.P;
            rectF.set(amVar.L0, amVar.M0, amVar.w(), amVar.x());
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
            if (this.S5.n5()) {
                amVar.h(canvas, null);
            } else {
                float f5 = amVar.L0;
                float f6 = amVar.M0;
                float f7 = amVar.N0;
                float f8 = amVar.O0;
                ImageReceiver imageReceiver = this.U0;
                imageReceiver.i0(f5, f6, f7, f8);
                imageReceiver.s0(amVar.X0);
                imageReceiver.h(canvas, null);
            }
            N0(canvas);
            canvas.restore();
        }
    }

    public final boolean M2() {
        k97 k97Var;
        if (this.a7 && (k97Var = this.S5) != null && !k97Var.P3() && this.L == null && !t2()) {
            return true;
        }
        return false;
    }

    public final boolean N(MotionEvent motionEvent) {
        float f;
        kd2 kd2Var;
        k97 k97Var = this.S5;
        if (k97Var == null || k97Var.N0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.i0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float M = timeX - ul.M(f);
        float f3 = this.P9;
        if (this.S5.B0) {
            f2 = 1.0f - this.m4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - ul.M(2.0f);
        int timeY = ((int) getTimeY()) - ul.M(2.0f);
        RectF rectF = ul.P;
        rectF.set(M2, timeY, ul.M(16.0f) + M2 + this.P9, ul.M(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), O1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.k0 == null) {
                    this.k0 = new z51(this);
                }
                this.uc = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.uc = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.uc && (kd2Var = this.hb) != null) {
                kd2Var.d2(this);
            }
            this.uc = false;
        } else if (motionEvent.getAction() == 3) {
            this.uc = false;
        }
        z51 z51Var = this.k0;
        if (z51Var != null) {
            z51Var.c(this.uc);
        }
        return this.uc;
    }

    public void N0(Canvas canvas) {
        if (this.fa == null) {
            return;
        }
        canvas.save();
        am amVar = this.T0;
        canvas.translate(amVar.L0, amVar.M0);
        this.fa.c(canvas, this, (int) amVar.N0, (int) amVar.O0, amVar.getAlpha(), this.Vc);
        canvas.restore();
        invalidate();
    }

    public final j87 N1(boolean z) {
        boolean z2;
        if (z) {
            c97 c97Var = this.L;
            if (c97Var != null && (c97Var.l & 8) == 0 && this.K.i && !this.J) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean P3 = this.S5.P3();
            boolean z3 = this.E6;
            if (P3) {
                if (!z3 && !this.J && !z2) {
                    this.N6 = b3("drawableMsgOut");
                } else {
                    this.N6 = b3("drawableMsgOutMedia");
                }
            } else if (!z3 && !this.J && !z2) {
                this.N6 = (j87) a2("drawableMsgIn");
            } else {
                this.N6 = (j87) a2("drawableMsgInMedia");
            }
        }
        this.N6.f();
        return this.N6;
    }

    public final void N3(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.S4;
            if (i < arrayList.size()) {
                pd2 pd2Var = (pd2) arrayList.get(i);
                if (this.hb.F0(this, pd2Var.t, !pd2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long B0 = k97.B0(this.S5.k);
                    int i2 = this.c6;
                    long M = se2.M(qh7.s1(i2).M0(Long.valueOf(B0)), qh7.s1(i2).N0(B0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) k97.n1(this.S5);
                    int i3 = this.c6;
                    k97.a6(i3, M, tL_messageMediaToDo, pd2Var.t.id, !pd2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!pd2Var.i) {
                        TLObject b2 = qh7.s1(i2).b2(M);
                        pd2Var.y.k(b2);
                        pd2Var.z.U(b2, pd2Var.y, null);
                        pd2Var.q = new hsb(ai3.l(b2), 12.0f, null);
                    }
                    this.h7[i].f(-1, !pd2Var.i, true);
                    if (this.A3 != null) {
                        if (!this.S5.P3() && k97.B0(this.S5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.A3.t(fg6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(k97.z0(tL_messageMediaToDo)), ai3.k(uic.t0, this.S5.a1())), true, true);
                        } else {
                            this.A3.t(fg6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(k97.z0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    pd2Var.i = !pd2Var.i;
                    invalidate();
                    return;
                }
                this.b5 = false;
            }
        }
    }

    @Override
    public final void O(java.lang.String r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.O(java.lang.String):void");
    }

    public final boolean O0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        k97 k97Var;
        kd2 kd2Var;
        String str;
        boolean c = vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.c6;
        if (!c && !vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (vob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                vea B = vea.B(i2);
                k97 k97Var2 = this.S5;
                if (k97Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(k97.B0(k97Var2.k));
                    sb.append("_");
                    sb.append(k97Var2.f1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (kd2Var = this.hb) != null && kd2Var.n1(this, 3) && TextUtils.equals(this.hb.N0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            vea B2 = vea.B(i2);
            if (this.S5 != null && keyboardButtonProto != null) {
                if (vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(k97.B0(k97Var.k) + "_" + k97Var.f1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
            }
        }
        return false;
    }

    public final float O1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.V) - this.f0) - this.h0;
    }

    public final boolean O2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.O2():boolean");
    }

    public final void O3() {
        k97 k97Var;
        int i;
        boolean z;
        gs9 gs9Var;
        ArrayList arrayList;
        if (this.Mc && (k97Var = this.S5) != null) {
            boolean z2 = false;
            if (k97Var.X1) {
                i = jm.f();
            } else {
                i = 0;
            }
            i97 i97Var = this.o3;
            if (i97Var != null && (arrayList = i97Var.f) != null) {
                this.Pa = um.update(i, (View) this, false, this.Pa, (ArrayList<h97>) arrayList);
            } else {
                kd2 kd2Var = this.hb;
                if (kd2Var != null && kd2Var.f()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Pa = um.update(i, this, z, this.Pa, this.S5.B2);
            }
            k97 k97Var2 = this.S5;
            if (k97Var2.D == 36 && (gs9Var = k97Var2.y2) != null) {
                kd2 kd2Var2 = this.hb;
                if (kd2Var2 == null || !kd2Var2.f()) {
                    z2 = true;
                }
                gs9Var.v = z2;
                this.S5.y2.a0(i);
            }
        }
    }

    public final boolean P(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.S1) {
            td2 F1 = F1();
            qd2 qd2Var = F1.a;
            boolean z = qd2Var.S1;
            ArrayList arrayList = qd2Var.K5;
            ab6 ab6Var = qd2Var.w4;
            if (z) {
                int x = (int) motionEvent.getX();
                int O1 = (int) qd2Var.O1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (qd2Var.N1 && qd2Var.x1 && qd2Var.Q3 != -1 && x >= (i2 = qd2Var.M3) && x <= ul.M(48.0f) + i2 && O1 >= (i3 = qd2Var.N3) && O1 <= ul.M(48.0f) + i3 && qd2Var.P0.i.q != 4) {
                        qd2Var.R3 = true;
                        qd2Var.invalidate();
                        return true;
                    } else if (qd2Var.N1 && qd2Var.T0.H(x, O1)) {
                        F1.v = true;
                        return true;
                    } else if (qd2Var.o2 == null || O1 < qd2Var.X1) {
                        return false;
                    } else {
                        try {
                            int M = x - ((qd2Var.o0 + ul.M(10.0f)) + qd2Var.Z1);
                            int i4 = O1 - qd2Var.X1;
                            int lineForVertical = qd2Var.o2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = qd2Var.o2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = qd2Var.o2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + qd2Var.o2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) qd2Var.S5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof zfc) && !zfc.h) || ul.C1()) {
                                return false;
                            }
                            eb6 eb6Var = qd2Var.t4;
                            if (eb6Var == null || eb6Var.i != clickableSpanArr[0]) {
                                ab6Var.l(eb6Var, true);
                                eb6 eb6Var2 = new eb6(clickableSpanArr[0], qd2Var.fc, f, i4, 0);
                                qd2Var.t4 = eb6Var2;
                                if (qd2Var.S5.P3()) {
                                    i = svb.Dc;
                                } else {
                                    i = svb.Ce;
                                }
                                eb6Var2.d(svb.w0(i, qd2Var.fc));
                                qd2Var.x0 = -10;
                                qd2Var.x4 = 2;
                                try {
                                    ta6 b = qd2Var.t4.b();
                                    int[] Y1 = Y1(spannable, qd2Var.t4.i);
                                    b.d(qd2Var.o2, Y1[0], 0.0f);
                                    qd2Var.o2.getSelectionPath(Y1[0], Y1[1], b);
                                } catch (Exception e) {
                                    if4.g(e, true);
                                }
                                ab6Var.a(qd2Var.t4, 2);
                            }
                            qd2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            if4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (qd2Var.x4 != 2 && !F1.v && !qd2Var.R3) {
                        qd2Var.f3(2);
                        return false;
                    } else if (qd2Var.R3) {
                        qd2Var.R3 = false;
                        qd2Var.playSoundEffect(0);
                        qd2Var.D0(false);
                        qd2Var.invalidate();
                        return false;
                    } else {
                        eb6 eb6Var3 = qd2Var.t4;
                        if (eb6Var3 != null) {
                            CharacterStyle characterStyle = eb6Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                q11.u(qd2Var.getContext(), ((URLSpan) qd2Var.t4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(qd2Var);
                            }
                            qd2Var.f3(2);
                            return false;
                        }
                        F1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            zp0 zp0Var = (zp0) arrayList.get(i5);
                            if (vob.c(zp0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                qd2Var.playSoundEffect(0);
                                qd2Var.hb.H0(qd2Var, zp0Var.i);
                                qd2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        qd2Var.f3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void P0(float r8, android.graphics.Canvas r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.P0(float, android.graphics.Canvas, boolean):void");
    }

    public final String P1(k97 k97Var) {
        if (this.D5) {
            return fg6.N0("PsaMessage_" + k97Var.k.fwd_from.psa_type);
        }
        return fg6.M0(2131750518, null);
    }

    public final boolean P2() {
        k97 k97Var = this.S5;
        gs9 gs9Var = k97Var.y2;
        if (k97Var.D == 36 && gs9Var != null) {
            ArrayList arrayList = gs9Var.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof nt9)) {
                return true;
            }
        }
        return false;
    }

    public final void P3(boolean r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.P3(boolean, boolean, boolean):void");
    }

    public final void Q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.Q():void");
    }

    public final void Q0(android.graphics.Canvas r34, defpackage.i97 r35, boolean r36, boolean r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.Q0(android.graphics.Canvas, i97, boolean, boolean, float):void");
    }

    public final float Q1(boolean z) {
        float f;
        o89 o89Var;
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
        if (!z && (o89Var = this.q3) != null) {
            return (1.0f - o89Var.k.e(false, 1.0f)) * f;
        }
        return f;
    }

    public final boolean Q2() {
        nt9 d4 = d4();
        if (d4 != null) {
            long j = this.oc;
            long j2 = 0;
            if (j != 0) {
                k9d k9dVar = d4.g0;
                if (k9dVar != null) {
                    j2 = k9dVar.t;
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

    public final void Q3() {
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
        k97 k97Var = this.S5;
        int i9 = k97Var.D;
        float f5 = 0.0f;
        xd2 xd2Var = this.xb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.L1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.R1) {
                int i11 = this.P6;
                if (!k97Var.P3()) {
                    f7 = 17.0f;
                }
                this.u3 = ul.M(f7) + i11 + this.t3;
                int i12 = this.u0 - this.w3;
                if (this.I) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - ul.M(f6)) - this.V1) - ul.M(17.0f);
                if (this.z7 && this.T8 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.v3 = ul.T1(M, ul.M(9.0f) + this.jb, Y2());
            } else {
                if (this.Nb) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.S5.P3()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.u3 = ul.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.P6;
                    if (!k97Var.P3() && !this.E6 && !this.J) {
                        f7 = 17.0f;
                    }
                    this.u3 = ul.M(f7) + i13 + this.t3;
                }
                int i14 = this.u0 - this.w3;
                if (this.I) {
                    f6 = 9.0f;
                }
                int M3 = i14 - ul.M(f6);
                if (this.z7 && this.T8 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                xb9 xb9Var = this.N;
                if (!xb9Var.p) {
                    i6 = xb9Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.v3 = ul.T1(M, ul.M(9.0f) + this.jb, Y2());
            }
        } else {
            if (xd2Var.g0) {
                f2 = xd2Var.n0;
                f3 = xd2Var.o0;
                f = xd2Var.q0;
            } else {
                am amVar = this.T0;
                float f8 = amVar.L0;
                float f9 = amVar.M0;
                f = amVar.O0;
                f2 = f8;
                f3 = f9;
            }
            this.u3 = f2 + ul.M(5.0f) + this.t3;
            if (t2()) {
                float compactLeft = getCompactLeft() - getExtraTextX();
                if (s2()) {
                    f4 = this.Gd;
                } else if (this.K != null && this.L != null) {
                    f4 = getLeft();
                } else {
                    f4 = 0.0f;
                }
                this.u3 = compactLeft - f4;
            }
            M = f3 + f + ul.M(6.0f);
            float M4 = f + ul.M(6.0f);
            i97 i97Var = this.o3;
            if (i97Var == null) {
                i = 0;
            } else {
                i = -i97Var.b();
            }
            this.v3 = ul.T1(M4, i - ul.M(4.0f), Y2()) + f3;
            z = false;
        }
        this.u3 += getExtraTextX();
        k97 k97Var2 = this.S5;
        if (k97Var2 != null && (i2 = k97Var2.D) != 0 && i2 != 24 && !k97Var2.w3() && !this.S5.r4()) {
            if (z && g2()) {
                this.v3 -= (1.0f - Y2()) * (ul.M(16.0f) + this.r0.r);
            }
            if (z) {
                sd2 sd2Var = this.r0;
                if (sd2Var != null) {
                    i4 = sd2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = ul.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            i97 i97Var2 = this.o3;
            if (i97Var2 != null) {
                i10 = ul.M(4.0f) + i97Var2.c(xd2Var);
            }
            this.q0 = (int) ((f10 + ul.W1(Y2(), i10, ul.M(6.0f))) - xd2Var.k0);
        }
        k97 k97Var3 = this.S5;
        if (k97Var3 != null && k97Var3.D == 17) {
            float f11 = this.v3;
            wd2 wd2Var = this.w2;
            if (wd2Var != null) {
                f5 = wd2Var.q;
            }
            this.v3 = f11 + f5;
        }
    }

    public final boolean R(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.R(android.view.MotionEvent):boolean");
    }

    public final void R0(Canvas canvas) {
        k97 k97Var;
        float f;
        k97 k97Var2 = this.S5;
        if ((k97Var2 == null || !k97Var2.r4()) && (k97Var = this.S5) != null && !k97Var.o4()) {
            k97 k97Var3 = this.S5;
            if (k97Var3.D != 27 && !k97Var3.n4() && this.l1 != null) {
                if (this.m1 || this.n1) {
                    c97 c97Var = this.L;
                    if (c97Var != null) {
                        int i = c97Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    f97 f97Var = this.K;
                    if (f97Var != null && f97Var.d.size() > 1) {
                        f = (getTop() + this.K.m.f) - getTranslationY();
                    } else {
                        f = y + this.xb.k0;
                    }
                    canvas.translate(this.c7 - getCompactSideMenuShift(), f + this.Wc);
                    this.l1.a(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final void R2(int i, int i2) {
        c97 c97Var = this.L;
        float f = c97Var.p;
        float f2 = c97Var.r;
        this.Fd = f - f2;
        this.Gd = f2;
        this.Hd = (int) c97Var.q;
        this.Id = (int) ((i * c97Var.s) / (i2 / 1000.0f));
    }

    public final void R3() {
        TLRPC.Chat chat;
        if (this.S5 != null) {
            int i = this.c6;
            qh7 s1 = qh7.s1(i);
            TLRPC.MessageFwdHeader messageFwdHeader = this.S5.k.fwd_from;
            long e = uic.h(i).e();
            if (messageFwdHeader != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel) && (k97.B0(this.S5.k) == e || k97.B0(this.S5.k) == 1271266957)) {
                this.za = qh7.s1(i).M0(Long.valueOf(messageFwdHeader.from_id.channel_id));
                return;
            }
            if (messageFwdHeader != null) {
                if (k97.B0(this.S5.k) == 489000) {
                    long n = ai3.n(messageFwdHeader.from_id);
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
                } else if ((messageFwdHeader.from_id instanceof TLRPC.TL_peerUser) && (messageFwdHeader.imported || k97.B0(this.S5.k) == e)) {
                    this.ya = s1.X1(Long.valueOf(messageFwdHeader.from_id.user_id));
                    return;
                }
            }
            if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.saved_from_name) && (messageFwdHeader.imported || k97.B0(this.S5.k) == e)) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                this.ya = tL_user;
                tL_user.first_name = messageFwdHeader.saved_from_name;
            } else if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name) && (messageFwdHeader.imported || k97.B0(this.S5.k) == e)) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                this.ya = tL_user2;
                tL_user2.first_name = messageFwdHeader.from_name;
            } else {
                long B0 = k97.B0(this.S5.k);
                long a1 = this.S5.a1();
                TLRPC.Chat chat2 = null;
                if (ai3.y(a1)) {
                    chat = s1.M0(Long.valueOf(-a1));
                } else {
                    chat = null;
                }
                if (ai3.y(B0)) {
                    chat2 = s1.M0(Long.valueOf(-B0));
                }
                if (ai3.B(k97.B0(this.S5.k))) {
                    if (this.S5.P3()) {
                        this.ya = uic.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat a12 = s1.a1(Integer.valueOf((int) (k97.B0(this.S5.k) & 4294967295L)));
                    if (a12 != null) {
                        this.ya = s1.X1(Long.valueOf(a12.user_id));
                    }
                } else if (ai3.D(a1) && (!this.S5.k.post || (chat != null && chat.signature_profiles))) {
                    this.ya = s1.X1(Long.valueOf(a1));
                } else if (this.S5.k.post && chat2 != null && !chat2.signature_profiles) {
                    this.za = chat2;
                } else if (ai3.y(a1)) {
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

    public final boolean S(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.S(android.view.MotionEvent):boolean");
    }

    public final void S0(Canvas canvas, boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, boolean z3) {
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
        xd2 xd2Var = this.xb;
        xb9 xb9Var = this.N;
        if (z) {
            if (!this.S5.P3()) {
                an7 an7Var = svb.E3;
                if (G3()) {
                    w0 = svb.w0(svb.kd, this.fc);
                } else {
                    if (z3) {
                        i = svb.Fb;
                    } else {
                        i = svb.kd;
                    }
                    w0 = svb.w0(i, this.fc);
                }
                an7Var.a(w0);
                if (G3()) {
                    f7 = (getPhotoBottom() + this.v0) - ul.M(9.0f);
                } else {
                    if (!this.F && !this.E) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - ul.M(f6)) + f3;
                    if (this.Nb && !t2()) {
                        if (this.J) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (xb9Var.i(xd2Var.L1) + ul.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.S5.r1) {
                    i2 = ul.M(11.0f);
                }
                mg0.u(an7Var, f4 + i2, f7 - ul.M(12.0f));
                an7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, an7Var.getBounds().centerX(), an7Var.getBounds().centerY());
                }
                an7Var.draw(canvas);
                an7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.S5.P3()) {
            if (!this.S5.r1) {
                i2 = ul.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (G3()) {
                M = (getPhotoBottom() + this.v0) - ul.M(21.5f);
            } else {
                if (!this.F && !this.E) {
                    f12 = 20.5f;
                }
                M = (f - ul.M(f12)) + f3;
                if (this.Nb) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * xb9Var.i(xd2Var.L1);
                }
            }
            RectF rectF = this.e4;
            rectF.set(f11, M, ul.M(14.0f) + f11, ul.M(14.0f) + M);
            int alpha = svb.b2.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            svb.b2.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, ul.M(1.0f), ul.M(1.0f), svb.b2);
            svb.b2.setAlpha(alpha);
            Drawable a2 = a2("drawableMsgError");
            mg0.u(a2, f11 + ul.M(6.0f), M + ul.M(2.0f));
            a2.setAlpha(i3);
            a2.draw(canvas);
            a2.setAlpha(255);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final String S1(long j) {
        TLRPC.Chat M0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.c6;
        if (i > 0) {
            TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(j));
            if (X1 != null) {
                return ijc.r(X1);
            }
            return null;
        } else if (i < 0 && (M0 = qh7.s1(i2).M0(Long.valueOf(-j))) != null) {
            return M0.title;
        } else {
            return null;
        }
    }

    public final int S2(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.S2(int):int");
    }

    public final void S3() {
        Window window;
        if (this.Cb == null) {
            Activity X = ul.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                k54 k54Var = new k54(window, new gf1(this, (byte) 23));
                this.Cb = k54Var;
                if (this.N0) {
                    k54Var.a();
                }
            }
        }
        k54 k54Var2 = this.Cb;
        if (k54Var2 != null) {
            k54Var2.i();
        }
    }

    public final boolean T() {
        return df4.H(this.c6).l(getFilename());
    }

    public final void T0(Canvas canvas, float f) {
        int i;
        if (this.T8 == 3) {
            int M = ul.M(32.0f);
            if (this.p7 != null) {
                this.g9 -= ul.M(18.0f);
                M += ul.M(18.0f);
            }
            float f2 = this.f9;
            float f3 = this.g9 + M;
            RectF rectF = this.e4;
            rectF.set(f2, this.g9, ul.M(32.0f) + f2, f3);
            z();
            int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            String str = "paintChatActionBackground";
            if (i2 != 0) {
                int alpha = b2("paintChatActionBackground").getAlpha();
                b2("paintChatActionBackground").setAlpha((int) (alpha * f));
                canvas.drawRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), b2("paintChatActionBackground"));
                b2("paintChatActionBackground").setAlpha(alpha);
            } else {
                float M2 = ul.M(16.0f);
                float M3 = ul.M(16.0f);
                if (this.W8) {
                    str = "paintChatActionBackgroundSelected";
                }
                canvas.drawRoundRect(rectF, M2, M3, b2(str));
            }
            if (h2()) {
                if (i2 != 0) {
                    int alpha2 = svb.h2.getAlpha();
                    svb.h2.setAlpha((int) (alpha2 * f));
                    canvas.drawRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), svb.h2);
                    svb.h2.setAlpha(alpha2);
                } else {
                    canvas.drawRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), svb.h2);
                }
            }
            Drawable Q0 = svb.Q0("drawableCommentSticker");
            if (t2()) {
                Drawable drawable = this.Yc;
                if (drawable == null) {
                    drawable = Q0.getConstantState().newDrawable().mutate();
                    this.Yc = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.Ta, this.fc), PorterDuff.Mode.SRC_IN));
                Q0 = this.Yc;
            }
            mg0.u(Q0, this.f9 + ul.M(4.0f), this.g9 + ul.M(4.0f));
            if (i2 != 0) {
                Q0.setAlpha((int) (f * 255.0f));
                Q0.draw(canvas);
                Q0.setAlpha(255);
            } else {
                Q0.draw(canvas);
            }
            if (this.p7 != null) {
                TextPaint textPaint = svb.E2;
                if (t2()) {
                    i = svb.Ta;
                } else {
                    i = svb.Od;
                }
                textPaint.setColor(svb.w0(i, this.fc));
                svb.E2.setAlpha((int) (f * 255.0f));
                xd2 xd2Var = this.xb;
                if (xd2Var.V) {
                    if (xd2Var.W != null) {
                        canvas.save();
                        svb.E2.setAlpha((int) ((1.0d - xd2Var.L1) * 255.0d * f));
                        canvas.translate(this.f9 + ((ul.M(32.0f) - xd2Var.Y) / 2), this.g9 + ul.M(30.0f));
                        xd2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    svb.E2.setAlpha((int) (xd2Var.L1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.f9 + ((ul.M(32.0f) - this.x7) / 2), this.g9 + ul.M(30.0f));
                this.p7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final float T1(boolean z) {
        n63 n63Var;
        float f = this.xd;
        k97 k97Var = this.S5;
        if (k97Var != null && !k97Var.P3()) {
            int i = 0;
            if (z) {
                if (!this.m1) {
                    if (this.n1) {
                        n63Var = n63.i;
                    }
                } else {
                    n63Var = n63.g;
                }
                this.q1 = (int) Math.ceil(n63Var.getInterpolation(this.o1) * ul.M(35.0f));
                if (this.S5.D == 36) {
                    if (ul.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
                        this.q1 = 0;
                    }
                }
            }
            f += this.q1;
            if (t2()) {
                return f + getCompactSideMenuShift();
            }
            if (this.Z6 && this.L != null) {
                if (Z2()) {
                    i = 48;
                }
                return (ul.M(71 - i) * this.b7) + f;
            }
        }
        return f;
    }

    public final void T2(boolean z) {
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
        xd2 xd2Var = this.xb;
        if (P3) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.P6 + xd2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + ul.M(11.0f) + currentBackgroundLeft2;
            this.n0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.P6 + xd2Var.h0);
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
                M = ul.M(f);
            }
            extraTextX = currentBackgroundLeft + M + getExtraTextX();
            this.n0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.S1) {
            this.n0 = ul.M(11.0f) + extraTextX;
            int M3 = ul.M(14.0f) + this.jb;
            this.t0 = M3;
            StaticLayout staticLayout = this.f2;
            if (staticLayout != null) {
                this.t0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.T1) {
            int M4 = ul.M(14.0f) + this.jb;
            this.t0 = M4;
            StaticLayout staticLayout2 = this.f2;
            if (staticLayout2 != null) {
                this.t0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.S5.D == 19) {
            this.t0 = ul.M(6.0f) + this.jb;
            if (!this.S5.O3()) {
                this.n0 = getCurrentBackgroundLeft();
            } else {
                this.n0 -= ul.M(4.0f);
            }
        } else {
            int M5 = ul.M(8.0f) + this.jb;
            this.t0 = M5;
            k97 k97Var = this.S5;
            float f4 = 2.0f;
            if (k97Var.D == 36) {
                if (this.v1 && this.o3 != null && P2()) {
                    this.t0 = to9.w(7.0f, this.o3.b(), this.t0);
                } else {
                    gs9 gs9Var = this.S5.y2;
                    if (gs9Var != null && gs9Var.X()) {
                        int i3 = this.t0;
                        if (this.jb <= 0) {
                            f4 = -3.0f;
                        }
                        this.t0 = ul.M(f4) + i3;
                    }
                }
            } else {
                if (k97Var.E2 && (i = fma.T0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += ul.M(f4);
                    this.t0 = M5;
                }
                if (this.S5.E2 && this.jb > 0) {
                    this.t0 = ul.M(5.0f) + M5;
                }
            }
        }
        if (this.S5.r4()) {
            this.p0 = ul.M(14.0f) + this.t0;
        } else {
            boolean z2 = this.u1;
            int i4 = this.t0;
            if (z2) {
                this.p0 = ul.M(10.0f) + i4;
                this.t0 = to9.w(13.0f, this.V1, this.t0);
                if (this.t2 && !this.T1 && !this.S5.w3()) {
                    this.t0 = ul.M(44.0f) + this.t0;
                }
            } else {
                this.p0 = ul.M(10.0f) + this.S5.X5(xd2Var) + i4;
            }
        }
        if (this.u1) {
            M2 = ul.M(10.0f) + this.S5.X5(xd2Var) + this.t0;
        } else {
            int i5 = this.p0 + this.V1;
            if (this.t2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int M6 = ul.M(f2) + i5;
            if (this.V1 <= 0) {
                f3 = -8.0f;
            }
            M2 = ul.M(f3) + M6;
        }
        this.q0 = M2;
        this.o0 = this.n0;
        if (this.S5.x2 != 0.0f && this.S7 != null) {
            int M7 = this.d7 - ul.M(31.0f);
            k97 k97Var2 = this.S5;
            int i6 = M7 - k97Var2.v2;
            if (!this.e7) {
                int i7 = this.P9;
                if (k97Var2.P3()) {
                    i2 = 20;
                }
                i6 = er8.D(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.n0 = (i6 - getExtraTimeX()) + this.n0;
            }
        }
    }

    public final void T3(k97 k97Var) {
        boolean z;
        boolean z2;
        String C;
        int i = 0;
        this.D8 = false;
        if (k97Var.D == 9 && this.L1 == 1 && !this.N1 && this.K == null && this.L == null) {
            TLRPC.Document F0 = k97Var.F0();
            int i2 = this.c6;
            br3 br3Var = pl8.a;
            if (!qh7.s1(i2).n4.G0.f && F0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(F0.mime_type) || ((C = df4.C(F0)) != null && C.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = F0.size;
                    if (j > 0 && j <= 2097152 && !pl8.c.containsKey(Long.valueOf(F0.id))) {
                        if (this.C8 == null) {
                            this.C8 = new nl8();
                        }
                        this.J8 = this.d7 - ul.M(11.0f);
                        kl8 kl8Var = (kl8) pl8.b.get(Long.valueOf(F0.id));
                        if (kl8Var != null) {
                            try {
                                this.H8 = this.C8.f(kl8Var, this.J8);
                                z = true;
                            } catch (Throwable th) {
                                if4.g(th, true);
                                long j2 = F0.id;
                                pl8.b.remove(Long.valueOf(j2));
                                pl8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.J8;
                            Paint paint = nl8.B;
                            this.H8 = Math.round((i3 * 7.0f) / 5.0f);
                            pl8.b(this.c6, k97Var, new cc2(this, k97Var, (byte) 4));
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
                            i = ul.M(6.0f);
                        }
                        this.jb += this.H8 + i;
                        this.D8 = true;
                    }
                }
            }
        }
    }

    public final boolean U(MotionEvent motionEvent) {
        kg0 kg0Var;
        qd2 qd2Var;
        kd2 kd2Var;
        TLRPC.Chat chat;
        int i;
        TLRPC.Chat chat2;
        if (this.y9 && this.j9 != null && (kg0Var = this.X2) != null && (this.ya != null || this.za != null)) {
            boolean contains = kg0Var.getBounds().contains((int) motionEvent.getX(), (int) O1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.Y2 = contains;
                if (contains) {
                    this.X2.setHotspot((int) motionEvent.getX(), (int) O1(motionEvent));
                    this.X2.setState(this.M2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.Y2 && (kd2Var = this.hb) != null) {
                    if (this.U6) {
                        TLRPC.User user = this.Ia;
                        if (user != null && user.bot_inline_placeholder == null) {
                            kd2Var.t0(this, user.id);
                        } else {
                            String p = ijc.p(user);
                            kd2 kd2Var2 = this.hb;
                            if (p == null) {
                                p = this.S5.k.via_bot_name;
                            }
                            kd2Var2.f0(p);
                        }
                    } else {
                        TLRPC.User user2 = this.ya;
                        if (user2 != null) {
                            kd2Var.V(this, user2, motionEvent.getX(), O1(motionEvent));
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
                                qd2Var = this;
                                kd2Var.S1(qd2Var, chat2, i, this.g1, this.h1, false);
                                qd2Var.X2.setState(StateSet.NOTHING);
                                qd2Var.Y2 = false;
                                return qd2Var.Y2;
                            }
                        }
                    }
                }
                qd2Var = this;
                qd2Var.X2.setState(StateSet.NOTHING);
                qd2Var.Y2 = false;
                return qd2Var.Y2;
            }
            qd2Var = this;
            return qd2Var.Y2;
        }
        this.Y2 = false;
        return false;
    }

    public final void U0(android.graphics.Canvas r38, float r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.U0(android.graphics.Canvas, float):void");
    }

    public final ImageReceiver U1(int i) {
        TLRPC.PollAnswer pollAnswer;
        go8 go8Var;
        go8 go8Var2;
        k97 k97Var = this.S5;
        if (k97Var != null && k97Var.D == 17) {
            if (i == -2) {
                wd2 wd2Var = this.w2;
                if (wd2Var != null && (go8Var2 = wd2Var.m) != null) {
                    return go8Var2.b;
                }
                return null;
            } else if (i == -3) {
                wd2 wd2Var2 = this.w2;
                if (wd2Var2 != null && (go8Var = wd2Var2.n) != null) {
                    return go8Var.b;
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
                        pd2 pd2Var = (pd2) obj;
                        eo8 eo8Var = pd2Var.x;
                        if (eo8Var != null && (pollAnswer = pd2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return eo8Var.c;
                        }
                    }
                }
            }
        }
        ph5 ph5Var = this.Z5;
        if (ph5Var != null) {
            ArrayList arrayList2 = ph5Var.c;
            nh5 nh5Var = ph5Var.b;
            if (nh5Var != null && i >= 0 && i < nh5Var.a.size()) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) ph5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((oh5) arrayList2.get(i3)).G == messageExtendedMedia) {
                        return ((oh5) arrayList2.get(i3)).f;
                    }
                }
                return null;
            }
            return null;
        }
        return this.T0;
    }

    public final void U3() {
        boolean z;
        String l0;
        double d;
        double d2;
        double d3;
        go8 go8Var;
        go8 go8Var2;
        k97 k97Var = this.S5;
        if (k97Var != null) {
            hd2 hd2Var = this.ec;
            if (hd2Var != null && hd2Var.rewindCount != 0 && hd2Var.rewindByBackSeek) {
                k97Var.b0 = hd2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.S5.T3()) {
                wd2 wd2Var = this.w2;
                if (wd2Var != null && (go8Var2 = wd2Var.m) != null) {
                    go8Var2.p(true);
                }
                wd2 wd2Var2 = this.w2;
                if (wd2Var2 != null && (go8Var = wd2Var2.n) != null) {
                    go8Var.p(true);
                }
            }
            byte b = this.L1;
            fd2 fd2Var = this.F4;
            int i = 0;
            double d4 = 0.0d;
            if (b == 4) {
                if (fd2Var != null) {
                    fd2Var.a();
                }
                if (this.z3 != null) {
                    if (!PhotoViewer.N0(this.S5)) {
                        if (MediaController.z().w0 == this.S5) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                ym m = this.T0.m();
                if (m != null) {
                    k97 k97Var2 = this.S5;
                    int i2 = m.d[4] / 1000;
                    k97Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = k97Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !k97Var2.n5() && k97.L4(this.S5.k) && m.s()) {
                        this.hb.c0(this.S5);
                    }
                } else {
                    d3 = 0.0d;
                }
                if (d3 == 0.0d) {
                    d3 = this.S5.M0();
                }
                if (MediaController.z().H(this.S5)) {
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
                    String h0 = ul.h0((int) d3, false, false);
                    this.E3 = (int) Math.ceil(svb.C2.measureText(h0));
                    this.z3 = new StaticLayout(h0, svb.C2, this.E3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.O4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Nb;
            a6a a6aVar = this.G4;
            if (z3) {
                if (this.E4) {
                    if (!a6aVar.f) {
                        a6aVar.f(true, this.S5.b0);
                    }
                } else {
                    if (!fd2Var.e) {
                        fd2Var.g(this.S5.b0);
                        fd2Var.q = this.S5.g0;
                    }
                    fd2Var.a();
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
                long j = this.Dc;
                if (j >= 0) {
                    d2 = j;
                } else if (MediaController.z().H(this.S5)) {
                    d2 = Math.max(0.0d, d2 - this.S5.i0);
                }
                if (this.O4 != d2) {
                    this.O4 = d2;
                    String h02 = ul.h0((int) d2, true, false);
                    this.P4 = (int) Math.ceil(svb.T2.measureText(h02));
                    this.N4 = new StaticLayout(h02, svb.T2, this.P4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
                    if (!a6aVar.f) {
                        a6aVar.f(true, this.S5.b0);
                    }
                    z = true;
                } else {
                    if (!fd2Var.e) {
                        fd2Var.g(this.S5.b0);
                        fd2Var.q = this.S5.g0;
                    }
                    fd2Var.i(this.S5);
                    z = false;
                }
                byte b2 = this.L1;
                if (b2 == 5) {
                    z = true;
                }
                if (b2 == 3) {
                    long j2 = this.Dc;
                    if (j2 >= 0) {
                        d = j2;
                    } else if (!MediaController.z().H(this.S5)) {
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
                        String h03 = ul.h0((int) d, true, false);
                        this.P4 = (int) Math.ceil(svb.N2.measureText(h03));
                        this.N4 = new StaticLayout(h03, svb.N2, this.P4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double M0 = this.S5.M0();
                    if (MediaController.z().H(this.S5)) {
                        i = this.S5.i0;
                    }
                    double d5 = i;
                    if (this.O4 != d5) {
                        this.O4 = d5;
                        this.N4 = new StaticLayout(ul.l0(i, (int) M0), svb.N2, (int) Math.ceil(svb.N2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                    z2 = z;
                }
                if (z2) {
                    invalidate();
                }
            }
        }
    }

    public final boolean V(MotionEvent motionEvent) {
        kd2 kd2Var;
        TLRPC.User user;
        TLRPC.Document document;
        if (this.y9 && this.j9 != null && this.X2 != null && ((this.ya != null || this.za != null) && this.Ca != null && this.Fa != null)) {
            boolean contains = this.d3.getBounds().contains((int) motionEvent.getX(), (int) O1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.e3 = contains;
                if (contains) {
                    this.d3.setHotspot((int) motionEvent.getX(), (int) O1(motionEvent));
                    this.d3.setState(this.M2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.e3 && (kd2Var = this.hb) != null && (user = this.ya) != null) {
                    Drawable drawable = this.Fa.f[0];
                    if (drawable instanceof jm) {
                        document = ((jm) drawable).e;
                    } else {
                        document = null;
                    }
                    kd2Var.z(this, user, document, this.Ea);
                    q2();
                }
                this.d3.setState(StateSet.NOTHING);
                this.e3 = false;
            }
            return this.e3;
        }
        this.e3 = false;
        return false;
    }

    public final void V0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.V0(android.graphics.Canvas):void");
    }

    public final float V1(int i) {
        pd2 pd2Var;
        if (i >= 0) {
            ArrayList arrayList = this.S4;
            if (i < arrayList.size()) {
                int i2 = ((pd2) arrayList.get(i)).b;
                int i3 = this.jb;
                float f = i2 + i3;
                xd2 xd2Var = this.xb;
                if (xd2Var.u2) {
                    float f2 = xd2Var.L1;
                    f += ((1.0f - f2) * xd2Var.v2) + (i3 * f2);
                    if (this.S5.o5()) {
                        f -= this.jb;
                    }
                }
                if (xd2Var.x0) {
                    f += xd2Var.k0;
                }
                return f + pd2Var.c + ul.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void V3() {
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

    public final boolean W(defpackage.k97 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.W(k97):boolean");
    }

    public final void W0(Canvas canvas) {
        float f;
        qd2 qd2Var;
        Canvas canvas2;
        if (this.xc || this.yc) {
            c97 c97Var = this.L;
            if (c97Var == null || (c97Var.c == 0 && c97Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                Ld.setColor(compactHeaderColor);
                Md.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                if (this.I) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float M = ul.M(f);
                if (this.xc) {
                    qd2Var = this;
                    canvas2 = canvas;
                    qd2Var.Y0(canvas2, this.vc, compactLeft, M, compactHeaderColor);
                    M += ul.M(24.0f);
                } else {
                    qd2Var = this;
                    canvas2 = canvas;
                }
                if (qd2Var.yc) {
                    qd2Var.Y0(canvas2, qd2Var.wc, compactLeft, M, compactHeaderColor);
                }
            }
        }
    }

    public final float W1(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.S4;
            if (i < arrayList.size()) {
                int i2 = ((pd2) arrayList.get(i)).b;
                int i3 = this.jb;
                float f = i2 + i3;
                xd2 xd2Var = this.xb;
                if (xd2Var.u2) {
                    float f2 = xd2Var.L1;
                    f += ((1.0f - f2) * xd2Var.v2) + (i3 * f2);
                    if (this.S5.o5()) {
                        f -= this.jb;
                    }
                }
                if (xd2Var.x0) {
                    f += xd2Var.k0;
                }
                return f - ul.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public zwa W2() {
        return zwa.e(this);
    }

    public final void W3() {
        k97 k97Var;
        int i;
        float f;
        int i2;
        float f2;
        int i3;
        if (!this.S5.P5()) {
            return;
        }
        xb9 xb9Var = this.N;
        if (!xb9Var.p) {
            c97 c97Var = this.L;
            if (c97Var != null) {
                int i4 = c97Var.l;
                if ((i4 & 8) == 0 || (i4 & 1) == 0) {
                    return;
                }
            }
            k97 k97Var2 = this.S5;
            int i5 = 0;
            if (k97Var2.D != 19 && !k97Var2.H2() && !this.S5.N2()) {
                float f3 = 11.0f;
                if (this.S5.P3()) {
                    xb9Var.b = ul.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Nb) {
                    int M = ul.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.J) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    int M2 = ul.M(ul.W1(getVideoTranscriptionProgress(), 0, i3)) + M;
                    xb9Var.b = M2;
                    xb9Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * ul.M(9.0f)));
                } else {
                    int M3 = ul.M((this.E6 || !this.J) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    xb9Var.b = M3;
                    if (this.E6) {
                        xb9Var.b = M3 - ul.M(9.0f);
                    }
                }
            } else if (this.S5.P3()) {
                xb9Var.b = (getMeasuredWidth() - xb9Var.o) - ul.M(16.0f);
            } else {
                xb9Var.b = getCurrentBackgroundLeft();
            }
            if (t2()) {
                float compactLeft = getCompactLeft();
                if (s2()) {
                    f2 = this.Gd;
                } else if (this.K != null && this.L != null) {
                    f2 = getLeft();
                } else {
                    f2 = 0.0f;
                }
                xb9Var.b = (int) (compactLeft - f2);
            }
            if (!this.S5.P3() && this.L != null && !t2()) {
                float f4 = xb9Var.b;
                if (Z2()) {
                    i2 = 48;
                } else {
                    i2 = 0;
                }
                xb9Var.b = (int) (f4 - (ul.M(64 - i2) * this.b7));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - ul.M(10.0f)) - xb9Var.m;
            xb9Var.c = backgroundDrawableBottom;
            if (this.z7) {
                if (t2()) {
                    i5 = getCommentButtonHeight();
                } else {
                    if (this.S5.D == 29 && e2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i5 = ul.M(f);
                }
            }
            int i6 = backgroundDrawableBottom - i5;
            xb9Var.c = i6;
            if (this.e7 && (!this.H9 || !this.Q1 || this.L1 != 3)) {
                xb9Var.c = i6 - ul.M(16.0f);
            }
            if (this.S5.D != 9 && !P2() && this.o3 != null && (((i = (k97Var = this.S5).D) != 2 && i != 17 && (!k97Var.O3() || !this.H9 || this.N1)) || ((this.L != null && this.K != null) || this.S5.D == 29))) {
                xb9Var.c -= ul.M(14.0f);
            }
            xb9Var.c += xb9Var.k;
        }
    }

    public final boolean X(MotionEvent motionEvent) {
        byte b;
        c97 c97Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!u2() || this.S5.D == 16) && (((b = this.L1) != 5 && b != 1) || (c97Var = this.L) == null || (c97Var.l & 4) != 0)) {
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
                int O1 = (int) O1(motionEvent);
                int action = motionEvent.getAction();
                Drawable[] drawableArr = this.I2;
                if (action == 0) {
                    k97 k97Var = this.S5;
                    if (k97Var.D == 16) {
                        boolean J4 = k97Var.J4();
                        int i4 = this.U3;
                        if (x >= i4) {
                            if (fg6.a0) {
                                M = 0;
                            } else {
                                M = this.d7 - ul.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!J4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= ul.M(i + 30) + i5 && O1 >= this.V3 - ul.M(14.0f)) {
                                if (O1 <= ul.M(50.0f) + this.V3) {
                                    this.b4 = true;
                                    this.K2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.U3;
                                        if (fg6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.d7 - ul.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!J4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = ul.M(i2) + i7;
                                        Drawable[] drawableArr2 = svb.G4;
                                        int x2 = iq1.x(2, M3, drawableArr2[J4 ? 1 : 0]);
                                        int k = iq1.k(2, this.V3, drawableArr2[J4 ? 1 : 0]);
                                        drawableArr[0].setBounds(x2 - ul.M(20.0f), k - ul.M(20.0f), ul.M(20.0f) + x2, ul.M(20.0f) + k);
                                        drawableArr[0].setHotspot(x, O1);
                                        drawableArr[0].setState(this.M2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.U3 - ul.M(20.0f)) {
                        if (x <= ul.M(20.0f) + this.U3 && O1 >= this.V3 - ul.M(4.0f)) {
                            if (O1 <= ul.M(30.0f) + this.V3) {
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
                        this.hb.Z1(this, this.U3, this.V3);
                        invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 2 && this.S5.D == 16 && this.b4 && (drawable = drawableArr[0]) != null) {
                    drawable.setHotspot(x, O1);
                }
            }
        }
        return false;
    }

    public final int X1(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.S4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((pd2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public final void X2(k97 k97Var) {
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
        f97 f97Var;
        TLRPC.Chat M0;
        k97 primaryMessageObject = getPrimaryMessageObject();
        long a1 = k97Var.a1();
        boolean z5 = k97Var.r1;
        int i4 = this.c6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                TLRPC.User X12 = qh7.s1(k97Var.K1).X1(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (X12 == null) {
                    replace = null;
                } else {
                    replace = ijc.r(X12);
                }
            } else {
                TLRPC.Message message2 = k97Var.k;
                if (message2.post_author != null) {
                    if (this.m6 && k97Var.a1() == k97.B0(k97Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = k97Var.k.post_author.replace("\n", "");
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
                                replace = fg6.M0(2131748967, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", fg6.D0().B0().format(date), fg6.D0().o0().format(date));
                                } catch (Exception e) {
                                    if4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + fg6.M0(2131748967, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!k97Var.P3() && a1 > 0 && k97Var.k.post && (X1 = qh7.s1(i4).X1(Long.valueOf(a1))) != null) {
                        replace = nx2.m(0, X1.first_name, X1.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (k97.B0(k97Var.k) < j && (M0 = qh7.s1(i4).M0(Long.valueOf(-k97.B0(k97Var.k)))) != null && M0.signature_profiles && (k97Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.S5.q3()) {
            qh7.s1(i4).X1(Long.valueOf(a1));
        }
        boolean y2 = k97Var.y2();
        if (!k97Var.r1 && !k97Var.k.edit_hide) {
            if (this.L != null && (f97Var = this.K) != null && !f97Var.d.isEmpty()) {
                this.yb = false;
                y2 = ((k97) this.K.d.get(0)).y2();
                if (!((k97) this.K.d.get(0)).k.edit_hide) {
                    int size = this.K.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        k97 k97Var2 = (k97) this.K.d.get(i6);
                        if ((k97Var2.k.flags & 32768) != 0 || k97Var2.Z2()) {
                            this.yb = true;
                            break;
                        }
                    }
                }
            } else {
                if ((k97Var.k.flags & 32768) == 0 && !k97Var.Z2()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.yb = z4;
            }
        } else {
            this.yb = false;
        }
        k97 k97Var3 = this.S5;
        boolean z6 = this.yb;
        f97 f97Var2 = this.K;
        if (f97Var2 != null) {
            ArrayList arrayList = f97Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                k97 k97Var4 = (k97) arrayList.get(i7);
                if (k97Var4 != null && (message = k97Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = k97Var.k.edit_date;
        }
        String L3 = L3(k97Var3, k97Var, z6, i);
        if (this.S5.k.video_processing_pending) {
            L3 = fg6.a0(null, null, 2131745519, L3);
        }
        if (replace != null) {
            TLRPC.Message message3 = k97Var.k;
            if (message3.via_business_bot_id != j) {
                this.T9 = xg4.o(L3, ", ");
            } else {
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                if (messageFwdHeader2 != null && messageFwdHeader2.imported) {
                    this.T9 = f10.i(" ", L3);
                } else {
                    this.T9 = f10.i(", ", L3);
                }
            }
        } else {
            this.T9 = L3;
        }
        TLRPC.MessageMedia o1 = k97.o1(this.S5.k);
        if ((o1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) o1).game_outcome != null) {
            TLRPC.MessageMedia o12 = k97.o1(this.S5.k);
            if ((o12 instanceof TLRPC.TL_messageMediaDice) && (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o12).game_outcome) != null) {
                j5 = tL_messages_emojiGameOutcome.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", c7b.K0(j5), "  ", this.T9);
            this.T9 = concat;
            this.T9 = c7b.S0(concat, 0.55f, ul.M(-0.33f), 1.05f);
        }
        if (k97.B0(this.S5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            CharSequence concat2 = TextUtils.concat("⭐️", ul.p0((int) j2, 0), "  ", this.T9);
            this.T9 = concat2;
            this.T9 = c7b.Y0(false, concat2, 0.8f, null, ul.M(-0.33f), 0.94f);
        }
        TLRPC.Message message4 = this.S5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.T9 = TextUtils.concat(fg6.M0(2131748238, null), ", ", this.T9);
            } else if (i3 == 15724800) {
                this.T9 = TextUtils.concat(fg6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.T9);
            } else if (i3 == 7862400) {
                this.T9 = TextUtils.concat(fg6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.T9);
            } else if (i3 == 2592000) {
                this.T9 = TextUtils.concat(fg6.M0(2131748254, null), ", ", this.T9);
            } else if (i3 == 1209600) {
                this.T9 = TextUtils.concat(fg6.M0(2131748270, null), ", ", this.T9);
            } else if (i3 == 604800) {
                this.T9 = TextUtils.concat(fg6.M0(2131748239, null), ", ", this.T9);
            } else if (i3 == 86400) {
                this.T9 = TextUtils.concat(fg6.M0(2131748269, null), ", ", this.T9);
            } else {
                this.T9 = TextUtils.concat(fg6.a0(null, null, 2131748240, Integer.valueOf(i3)), ", ", this.T9);
            }
        }
        TextPaint textPaint = svb.T2;
        CharSequence charSequence2 = this.T9;
        if (charSequence2 == null) {
            length = 0;
        } else {
            length = charSequence2.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence2, 0, length));
        this.P9 = ceil;
        this.Q9 = ceil;
        k97 k97Var5 = this.S5;
        if ((k97Var5.r1 && k97Var5.k.date == 2147483646) || k97Var5.w1) {
            this.P9 = ceil - ul.M(8.0f);
        }
        kd2 kd2Var = this.hb;
        if (kd2Var != null && kd2Var.M() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = k97Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.ua = fg6.S(null, Math.max(1, message5.views));
            this.ta = (int) Math.ceil(svb.T2.measureText(S2));
            this.P9 = (int) (this.ta + (((svb.T2.getTextSize() - ul.M(2.0f)) * svb.M3.getIntrinsicWidth()) / svb.M3.getIntrinsicHeight()) + ul.M(10.0f) + this.P9);
        }
        if (k97Var.D == 20) {
            fg6 D0 = fg6.D0();
            TLRPC.MessageMedia messageMedia = k97Var.k.media;
            String a0 = fg6.a0(null, null, 2131747086, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.oa = a0;
            this.na = (int) Math.ceil(svb.v2.measureText(a0));
        }
        if (this.h6 && this.m6 && ((!this.q6 || this.o6) && y2)) {
            this.xa = fg6.S(null, getRepliesCount());
            this.wa = (int) Math.ceil(svb.T2.measureText(S));
            this.P9 = (int) (this.wa + (((svb.T2.getTextSize() - ul.M(2.0f)) * svb.Q3.getIntrinsicWidth()) / svb.Q3.getIntrinsicHeight()) + ul.M(10.0f) + this.P9);
        } else {
            this.xa = null;
        }
        if (this.s6) {
            this.P9 = to9.w(3.0f, svb.U3.getIntrinsicWidth(), this.P9);
        }
        if (k97Var.r1) {
            if (k97Var.n4()) {
                this.P9 = ul.M(18.0f) + this.P9;
            } else if (k97Var.o4() && k97Var.k.peer_id.channel_id != j && !k97Var.A4()) {
                this.P9 = ul.M(18.0f) + this.P9;
            }
        }
        if (this.S5.P5()) {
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
                kd2 kd2Var2 = this.hb;
                if (kd2Var2 != null && kd2Var2.f()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.l0 = new hm(ul.M(14.0f), 23, this, z3);
            }
            if (this.j0 == this.S5.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.l0.g(yx3.g(effect.emoticon), z2);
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
            this.P9 = ul.M(18.0f) + this.P9;
        }
        if (replace != null) {
            int i8 = this.X6;
            if (i8 == 0) {
                i8 = ul.M(1000.0f);
                this.X6 = i8;
            }
            int i9 = i8 - this.P9;
            if (k97Var.P3()) {
                if (k97Var.D == 5) {
                    M = ul.M(20.0f);
                } else {
                    M = ul.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = yx3.m(replace, svb.T2.getFontMetricsInt(), false, null, 0);
            int ceil2 = (int) Math.ceil(svb.T2.measureText(m, 0, m.length()));
            this.S9 = Math.min(ceil2, i9);
            if (ceil2 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, svb.T2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil2;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (k97Var.k.via_business_bot_id != j) {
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

    public final void X3(k97 k97Var) {
        String str;
        CharSequence concat;
        int i;
        if (k97Var != null && k97Var.n5()) {
            int i2 = 0;
            if (!k97Var.l4()) {
                concat = null;
            } else {
                TLRPC.Message message = k97Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (k97Var.Y2 == null) {
                        k97Var.Y2 = new SpannableString("v");
                        ro2 ro2Var = new ro2(2131231986, 0);
                        ro2Var.r = -ul.M(3.0f);
                        ro2Var.F = ul.M(13.0f);
                        SpannableString spannableString = k97Var.Y2;
                        spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(k97Var.Y2, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(k97Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = iq1.p(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (k97Var.Z2 == null) {
                        k97Var.Z2 = new SpannableString("p");
                        ro2 ro2Var2 = new ro2(2131232573, 0);
                        ro2Var2.r = ul.M(1.0f);
                        ro2Var2.F = ul.M(13.0f);
                        SpannableString spannableString2 = k97Var.Z2;
                        spannableString2.setSpan(ro2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(k97Var.Z2, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(svb.C2.measureText((String) charSequence));
                    this.E3 = ceil;
                    this.z3 = new StaticLayout(TextUtils.ellipsize(charSequence, svb.C2, ceil, TextUtils.TruncateAt.END), svb.C2, this.E3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = svb.D2;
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

    public final boolean Y(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.Y(android.view.MotionEvent):boolean");
    }

    public final void Y0(Canvas canvas, ld2 ld2Var, float f, float f2, int i) {
        int i2;
        int intrinsicWidth;
        int intrinsicHeight;
        boolean z;
        int M = ul.M(16.0f);
        RectF rectF = ld2Var.d;
        ImageReceiver imageReceiver = ld2Var.b;
        boolean z2 = ld2Var.a;
        float f3 = M;
        rectF.set(f, f2, ld2Var.j + f, f2 + f3);
        canvas.save();
        float a = ld2Var.e.a(0.02f);
        RectF rectF2 = ld2Var.d;
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        int r1 = svb.r1(0.15f, i);
        kg0 kg0Var = ld2Var.k;
        if (kg0Var == null) {
            ld2Var.l = r1;
            kg0 Y = svb.Y(r1, 6, 6);
            ld2Var.k = Y;
            Y.setCallback(this);
        } else if (ld2Var.l != r1) {
            ld2Var.l = r1;
            svb.H1(kg0Var, r1, true);
        }
        ld2Var.k.setBounds((int) (rectF2.left - ul.M(6.0f)), (int) (rectF2.top - ul.M(4.0f)), (int) (rectF2.right + ul.M(6.0f)), (int) (rectF2.bottom + ul.M(4.0f)));
        ld2Var.k.draw(canvas);
        if (!z2) {
            kd2 kd2Var = this.hb;
            if (kd2Var != null && kd2Var.n1(this, 0)) {
                z = true;
            } else {
                z = false;
            }
            Z0(canvas, ld2Var, i, z);
        }
        if (this.Bc == null) {
            this.Bc = getContext().getResources().getDrawable(2131232340).mutate();
        }
        if (z2) {
            i2 = svb.w0(svb.Fd, this.fc);
        } else {
            i2 = i;
        }
        this.Bc.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        int i3 = (int) (((M - intrinsicWidth) / 2.0f) + f);
        int i4 = (int) (((M - intrinsicHeight) / 2.0f) + f2);
        this.Bc.setBounds(i3, i4, this.Bc.getIntrinsicWidth() + i3, this.Bc.getIntrinsicHeight() + i4);
        canvas.save();
        if (!z2) {
            float f4 = f3 / 2.0f;
            canvas.scale(-1.0f, 1.0f, f + f4, f4 + f2);
        }
        this.Bc.draw(canvas);
        canvas.restore();
        float M2 = f + f3 + ul.M(6.0f);
        if (ld2Var.f != null) {
            Ld.setColor(i2);
            X0(canvas, ld2Var.f, M2, f2);
            Ld.setColor(i);
            M2 += ul.M(4.0f) + M1(ld2Var.f);
        }
        if (ld2Var.i) {
            imageReceiver.i0(M2, f2, f3, f3);
            imageReceiver.setAlpha(1.0f);
            imageReceiver.h(canvas, null);
            M2 += ul.M(5.0f) + M;
        }
        StaticLayout staticLayout = ld2Var.g;
        if (staticLayout != null) {
            if (z2) {
                staticLayout.getPaint().setColor(qo2.k(svb.r1(0.7f, i2), svb.w0(svb.ua, this.fc)));
            }
            X0(canvas, ld2Var.g, M2, f2);
            if (z2) {
                ld2Var.g.getPaint().setColor(i);
            }
            M2 += ul.M(4.0f) + M1(ld2Var.g);
        }
        if (ld2Var.h != null) {
            canvas.save();
            canvas.translate(M2 - ld2Var.h.getLineLeft(0), ((M - ld2Var.h.getHeight()) / 2.0f) + f2);
            if (z2) {
                ld2Var.h.draw(canvas);
            } else {
                StaticLayout staticLayout2 = ld2Var.h;
                AtomicReference atomicReference = this.Cc;
                ArrayList arrayList = this.ic;
                axa.g(this, this.m0, i, -ul.M(2.0f), atomicReference, 0, staticLayout2, arrayList, canvas, false);
                um.drawAnimatedEmojis(canvas, ld2Var.h, this.Qa, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, K1(2, i));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final float Y2() {
        xd2 xd2Var = this.xb;
        boolean z = xd2Var.G1;
        boolean z2 = this.v1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return ul.T1(f2, f, xd2Var.L1);
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    public final void Y3() {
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
        int i10 = -ul.M(i + 92);
        xd2 xd2Var = this.xb;
        boolean z = xd2Var.x0;
        fd2 fd2Var = this.F4;
        a6a a6aVar = this.G4;
        float f2 = 10.0f;
        if (z && ((b = this.L1) == 3 || b == 7)) {
            int i11 = this.d7;
            float f3 = i11;
            int i12 = (int) ((f3 - xd2Var.l0) + xd2Var.m0);
            int i13 = (int) ((f3 - xd2Var.h0) + xd2Var.i0);
            if (this.Nb && !this.K6) {
                i13 = (int) ((getVideoTranscriptionProgress() * ul.M(8.0f)) + i13);
                i12 += ul.M(8.0f);
            }
            if (xd2Var.l0 == 0.0f && xd2Var.m0 == 0.0f) {
                i12 = i13;
            }
            if (a6aVar != null) {
                if (xd2Var.o1) {
                    int M = (i13 + i10) - ((int) (ul.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.Q1) {
                        f2 = 0.0f;
                    }
                    int M2 = M - ul.M(f2);
                    int M3 = ul.M(30.0f);
                    int i14 = i11 + i10;
                    if (!this.K4) {
                        i8 = -ul.M(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i15 = i14 + i8;
                    int i16 = i12 + i10;
                    if (this.K4) {
                        i9 = -ul.M(34.0f);
                    } else {
                        i9 = 0;
                    }
                    a6aVar.g(M2, M3, i15, i16 + i9);
                } else {
                    int M4 = (i13 + i10) - ((int) (ul.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.Q1) {
                        f2 = 0.0f;
                    }
                    a6aVar.g(M4 - ul.M(f2), ul.M(30.0f), (i11 + i10) - ((int) (ul.M(34.0f) * getUseTranscribeButtonProgress())), (i12 + i10) - ((int) (ul.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (fd2Var != null) {
                int useTranscribeButtonProgress = i13 - ((int) (getUseTranscribeButtonProgress() * ul.M(34.0f)));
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
                fd2Var.h(useTranscribeButtonProgress - ul.M(i6 + i7), ul.M(30.0f));
                return;
            }
            return;
        }
        if (a6aVar != null) {
            boolean z2 = xd2Var.o1;
            int i17 = this.d7 + i10;
            if (z2) {
                int M5 = i17 - ((int) (ul.M(34.0f) * getUseTranscribeButtonProgress()));
                if (this.Q1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int M6 = M5 - ul.M(f);
                int M7 = ul.M(30.0f);
                int i18 = this.d7 + i10;
                if (!this.K4) {
                    i4 = -ul.M(34.0f);
                } else {
                    i4 = 0;
                }
                int i19 = i18 + i4;
                if (!this.Q1) {
                    f2 = 0.0f;
                }
                int M8 = i19 - ul.M(f2);
                int i20 = this.d7 + i10;
                if (this.K4) {
                    i5 = -ul.M(34.0f);
                } else {
                    i5 = 0;
                }
                a6aVar.g(M6, M7, M8, i20 + i5);
            } else {
                int M9 = i17 - ((int) (ul.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.Q1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - ul.M(f2);
                a6aVar.g(M10, ul.M(30.0f), M10, M10);
            }
        }
        if (fd2Var != null) {
            int useTranscribeButtonProgress2 = this.d7 - ((int) (getUseTranscribeButtonProgress() * ul.M(34.0f)));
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
            fd2Var.h(useTranscribeButtonProgress2 - ul.M(i2 + i3), ul.M(30.0f));
        }
    }

    public final boolean Z(MotionEvent motionEvent) {
        xk8 I1;
        kd2 kd2Var = this.hb;
        if (kd2Var == null) {
            I1 = null;
        } else {
            I1 = kd2Var.I1();
        }
        xk8 xk8Var = I1;
        int i = 0;
        if (this.S5 != null) {
            am amVar = this.T0;
            if (amVar.E() && xk8Var != null && !this.S5.t4() && !this.S5.H2() && ((!k97.L4(this.S5.k) || this.J5) && !this.Nb && !this.S5.K2() && ((!this.S5.V2() || k97.u3(this.S5.k)) && !this.S5.n5()))) {
                k97 k97Var = this.S5;
                zwa zwaVar = this.fa;
                if (zwaVar != null) {
                    Integer num = (Integer) zwaVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return xk8Var.b(motionEvent, this, amVar, k97Var, i);
            }
        }
        return false;
    }

    public final void Z0(Canvas canvas, ld2 ld2Var, int i, boolean z) {
        lf6 lf6Var;
        lf6 lf6Var2;
        lf6 lf6Var3;
        if (!z) {
            if (ld2Var.n && (lf6Var3 = ld2Var.m) != null) {
                lf6Var3.a();
            }
        } else if (!ld2Var.n && (lf6Var = ld2Var.m) != null) {
            lf6Var.c = -1L;
            lf6Var.b = -1L;
        }
        ld2Var.n = z;
        float[] fArr = ld2Var.o;
        RectF rectF = ld2Var.d;
        if (!z && ((lf6Var2 = ld2Var.m) == null || !lf6Var2.d())) {
            lf6 lf6Var4 = ld2Var.m;
            if (lf6Var4 != null) {
                lf6Var4.b = -1L;
                return;
            }
            return;
        }
        lf6 lf6Var5 = ld2Var.m;
        if (lf6Var5 == null) {
            lf6Var5 = new lf6();
            ld2Var.m = lf6Var5;
            lf6Var5.D = true;
            lf6Var5.t = 3.5f;
            lf6Var5.u = 0.5f;
        }
        lf6Var5.g(svb.r1(0.1f, i), svb.r1(0.3f, i), svb.r1(0.3f, i), svb.r1(1.25f, i));
        Arrays.fill(fArr, ul.M(6.0f));
        RectF rectF2 = ul.P;
        rectF2.set(rectF.left - ul.M(6.0f), rectF.top - ul.M(4.0f), rectF.right + ul.M(6.0f), rectF.bottom + ul.M(4.0f));
        ld2Var.m.e(rectF2);
        ld2Var.m.i(fArr);
        ld2Var.m.x.setStrokeWidth(ul.M(1.0f));
        ld2Var.m.draw(canvas);
        invalidate();
    }

    public final int Z1(int i) {
        return svb.w0(i, this.fc);
    }

    public final boolean Z2() {
        k97 k97Var;
        if (!t2()) {
            if (!this.h6 || this.k6 || ((this.J6 && !this.n6) || (k97Var = this.S5) == null || k97Var.P3() || !this.S5.l5())) {
                k97 k97Var2 = this.S5;
                if (k97Var2 == null || k97.B0(k97Var2.k) != 489000) {
                    k97 k97Var3 = this.S5;
                    if (k97Var3 != null) {
                        if (k97Var3.l2 || k97Var3.k.guestchat_via_from != null) {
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

    public final void Z3() {
        char c;
        int M;
        int extraTextX;
        int i;
        int M2;
        int i2;
        if (getDelegate() != null && getDelegate().k2() != null && getDelegate().k2().y(this.S5)) {
            utb k2 = getDelegate().k2();
            int i3 = 0;
            if (k2.q0) {
                c = 2;
            } else if (k2.s0) {
                c = 3;
            } else if (k2.u0) {
                c = 4;
            } else if (e2()) {
                c = 1;
            } else {
                c = 0;
            }
            if (c == 2) {
                if (this.S1) {
                    i2 = this.o0 - ul.M(10.0f);
                } else {
                    boolean z = this.T1;
                    int i4 = this.o0;
                    if (z) {
                        M2 = ul.M(1.0f);
                    } else {
                        M2 = ul.M(1.0f);
                    }
                    i2 = M2 + i4;
                }
                getDelegate().k2().b0(ul.M(10.0f) + i2 + this.Z1, this.X1);
            } else if (c == 1) {
                Q3();
                getDelegate().k2().b0((int) this.u3, (int) this.v3);
            } else if (c == 3) {
                f97 f97Var = this.K;
                if (f97Var != null && !f97Var.i) {
                    i = (int) this.u3;
                } else {
                    float f = 12.0f;
                    if (this.S5.P3()) {
                        i = getExtraTextX() + ul.M(12.0f) + this.P6;
                        if (this.S5.D == 19) {
                            i -= Math.max(0, (ul.M(14.0f) + (Math.max(this.Z7, this.b8) + i)) - ul.q.x);
                        }
                    } else {
                        boolean z2 = this.E6;
                        int i5 = this.P6;
                        if (z2) {
                            M = ul.M(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.J) {
                                f = 18.0f;
                            }
                            M = ul.M(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = M + extraTextX;
                    }
                }
                int M3 = ((int) (i + this.xb.h0)) - ul.M(1.33f);
                int i6 = this.q0;
                Q3();
                utb k22 = getDelegate().k2();
                int M4 = ul.M(10.0f) + M3;
                sd2 sd2Var = this.r0;
                if (sd2Var != null) {
                    i3 = sd2Var.o;
                }
                k22.b0(M4 - i3, ul.M(22.0f) + i6);
            } else {
                getDelegate().k2().b0(this.n0, this.t0);
            }
        }
    }

    @Override
    public final boolean a() {
        f97 f97Var = this.K;
        if ((f97Var == null || !f97Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final void a0() {
        go8 go8Var;
        go8 go8Var2;
        k97 k97Var = this.S5;
        if (k97Var != null && k97Var.T3()) {
            wd2 wd2Var = this.w2;
            if (wd2Var != null && (go8Var2 = wd2Var.n) != null) {
                go8Var2.c();
            }
            wd2 wd2Var2 = this.w2;
            if (wd2Var2 != null && (go8Var = wd2Var2.m) != null) {
                go8Var.c();
            }
        }
    }

    public final void a1(Canvas canvas, float f) {
        i97 i97Var;
        xb9 xb9Var;
        Paint paint;
        ld2 ld2Var;
        ld2 ld2Var2;
        if (t2() && this.S5 != null && f > 0.0f) {
            if (this.Ed == null) {
                this.Ed = new Paint(1);
            }
            float compactLeft = getCompactLeft();
            ArrayList arrayList = this.S5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                compactLeft = Math.max(compactLeft, this.n0 + this.S5.v2);
            }
            if (this.o3 != null) {
                compactLeft = Math.max(compactLeft, this.u3 + i97Var.c);
            }
            if (this.N1) {
                am amVar = this.T0;
                if (amVar.R0) {
                    compactLeft = Math.max(compactLeft, amVar.w());
                }
            }
            if (this.y9 && this.j9 != null) {
                compactLeft = Math.max(compactLeft, getCompactLeft() + this.t9);
            }
            if (this.xc && (ld2Var2 = this.vc) != null) {
                compactLeft = Math.max(compactLeft, ld2Var2.d.right);
            }
            if (this.yc && (ld2Var = this.wc) != null) {
                compactLeft = Math.max(compactLeft, ld2Var.d.right);
            }
            if (!this.N.p) {
                compactLeft = Math.max(compactLeft, xb9Var.b + xb9Var.o);
            }
            if (this.S5.D != 0 && !this.N1) {
                compactLeft = Math.max(compactLeft, getBackgroundDrawableRight() - ul.M(10.0f));
            }
            if (this.O9 != null) {
                compactLeft = Math.max(compactLeft, this.R9 + this.P9);
            }
            float M = ul.M(8.0f);
            RectF rectF = ul.P;
            rectF.set(M, ul.M(2.0f) + getPaddingTop(), Math.min(compactLeft + M, getMeasuredWidth() - M), getMeasuredHeight() - ul.M(2.0f));
            this.Ed.setColor(svb.w0(svb.ua, this.fc));
            this.Ed.setAlpha((int) (paint.getAlpha() * f));
            float M2 = ul.M(fma.T0);
            canvas.drawRoundRect(rectF, M2, M2, this.Ed);
        }
    }

    public final Drawable a2(String str) {
        Drawable drawable;
        nvb nvbVar = this.fc;
        if (nvbVar != null) {
            drawable = nvbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return svb.Q0(str);
    }

    public final ta6 a3() {
        ta6 ta6Var;
        ArrayList arrayList = this.y4;
        if (!arrayList.isEmpty()) {
            ta6Var = (ta6) arrayList.get(0);
            arrayList.remove(0);
        } else {
            ta6Var = new ta6(true);
        }
        ta6Var.reset();
        this.z4.add(ta6Var);
        return ta6Var;
    }

    public final void a4(int i, int i2) {
        ArrayList arrayList;
        i97 i97Var = this.o3;
        xd2 xd2Var = this.xb;
        if (i97Var != null && (arrayList = i97Var.f) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                h97 h97Var = (h97) obj;
                ArrayList arrayList2 = h97Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((axa) obj2).i((i - h97Var.r(this.o3.f, xd2Var)) - this.u3, getWidth(), (i2 - h97Var.r(this.o3.f, xd2Var)) - this.v3);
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
                ((axa) obj3).i(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            ArrayList arrayList4 = getMessageObject().B2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                h97 h97Var2 = (h97) obj4;
                ArrayList arrayList5 = h97Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((axa) obj5).i((i - h97Var2.r(getMessageObject().B2, xd2Var)) - this.t0, getWidth(), (i2 - h97Var2.r(getMessageObject().B2, xd2Var)) - this.t0);
                }
            }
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
        k97 k97Var;
        boolean z2;
        k97 k97Var2;
        byte[] bArr;
        wd2 wd2Var = this.w2;
        if (wd2Var != null && wd2Var.k != null && (k97Var = this.S5) != null && k97Var.T3()) {
            TLRPC.MessageMedia n1 = k97.n1(this.S5);
            boolean z3 = false;
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) n1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            uo8 uo8Var = this.w2.k;
            if (z2) {
                vea B = vea.B(this.c6);
                if (this.S5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + k97Var2.E1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            in0 in0Var = uo8Var.f;
            if (in0Var.f != z3) {
                in0Var.a(z3, z);
            }
        }
    }

    public final void b1(android.graphics.Canvas r46, boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.b1(android.graphics.Canvas, boolean):void");
    }

    public Paint b2(String str) {
        Paint paint;
        nvb nvbVar = this.fc;
        if (nvbVar != null) {
            paint = nvbVar.e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return svb.U0(str);
    }

    public final j87 b3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        j87 j87Var = (j87) a2(str);
        k97 k97Var = this.S5;
        if (k97Var != null && k97Var.P3() && P2()) {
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
            nvb nvbVar = this.fc;
            int i5 = q9d.c[0];
            if (nvbVar != null) {
                i2 = nvbVar.l(i5);
            } else {
                i2 = svb.jm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (nvbVar != null) {
                    o = nvbVar.b();
                } else {
                    o = svb.I.o();
                }
                int b = q9d.b(nvbVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int v = svb.v(i3, b);
                if (r1 != 0) {
                    v = svb.v(v, svb.w0(svb.Sc, nvbVar));
                }
                valueOf = Integer.valueOf(v);
            }
            if (valueOf != null) {
                j87[] j87VarArr = this.rc;
                if (j87VarArr == null) {
                    j87VarArr = new j87[4];
                    this.rc = j87VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (j87VarArr[i6] == null) {
                    j87VarArr[i6] = new j87(i, true, r1, this.fc);
                }
                j87 j87Var2 = this.rc[i6];
                j87Var2.w = valueOf;
                return j87Var2;
            }
        }
        return j87Var;
    }

    public void b4() {
        int i;
        k97 k97Var = this.S5;
        if (k97Var == null) {
            return;
        }
        float f = this.xd + this.yd;
        if (!k97Var.P3() || this.S5.D2) {
            f += this.q1;
        }
        if (t2()) {
            f += getCompactSideMenuShift();
        } else if (this.Z6 && !this.S5.P3() && this.L != null) {
            if (Z2()) {
                i = 48;
            } else {
                i = 0;
            }
            f += ul.M(71 - i) * this.b7;
        }
        setTranslationX(f);
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        kd2 kd2Var = this.hb;
        if (kd2Var != null) {
            kd2Var.X0(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0(MotionEvent motionEvent) {
        ld2 ld2Var;
        ld2 ld2Var2;
        ld2 ld2Var3;
        ld2 ld2Var4;
        kd2 kd2Var;
        int i;
        qd2 qd2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.xc && !this.yc) {
            if (this.S7 != null && (kd2Var = this.hb) != null && kd2Var.b0()) {
                float x = motionEvent.getX();
                float O1 = O1(motionEvent);
                boolean Q5 = this.S5.Q5();
                int i2 = this.W7;
                if (Q5) {
                    i = Math.max(this.Z7, this.b8) + i2;
                } else {
                    i = this.Q6 + i2;
                }
                if (motionEvent.getAction() == 0) {
                    if (x >= this.W7 && x <= i) {
                        float f = this.X7;
                        if (O1 >= f && O1 <= f + this.Y7) {
                            this.g8 = true;
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.k8 = x;
                            this.l8 = getY() + O1;
                            kg0 kg0Var = this.Za;
                            if (kg0Var != null) {
                                kg0Var.setHotspot(x, O1);
                                this.h8 = false;
                                this.i8 = true;
                                postDelayed(new ad2(this, (byte) 3), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            z51 z51Var = this.Ua;
                            if (z51Var != null) {
                                z51Var.c(true);
                                this.Xa = x;
                                this.Ya = O1;
                            }
                            v();
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1) {
                        if (this.g8) {
                            n();
                            this.g8 = false;
                            kg0 kg0Var2 = this.Za;
                            if (kg0Var2 != null) {
                                if (!this.h8) {
                                    kg0Var2.setState(new int[]{16842919, 16842910});
                                    post(new ad2(this, (byte) 4));
                                } else {
                                    kg0Var2.setState(new int[0]);
                                }
                                this.h8 = false;
                                this.i8 = false;
                                invalidate();
                            }
                            z51 z51Var2 = this.Ua;
                            if (z51Var2 != null) {
                                z51Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.Ma;
                            kd2 kd2Var2 = this.hb;
                            if (z) {
                                if (kd2Var2 != null) {
                                    TLRPC.Chat chat = this.Ja;
                                    if (chat != null) {
                                        kd2Var2.S1(this, chat, this.S5.k.fwd_from.channel_post, this.g1, this.h1, false);
                                        qd2Var = this;
                                    } else {
                                        qd2Var = this;
                                        TLRPC.User user = qd2Var.Ha;
                                        if (user != null) {
                                            kd2Var2.V(qd2Var, user, qd2Var.g1, qd2Var.h1);
                                        } else if (qd2Var.Ka != null) {
                                            kd2Var2.O0(qd2Var);
                                        }
                                    }
                                }
                            } else {
                                qd2Var = this;
                                if (kd2Var2 != null && (qd2Var.S5.C2() || qd2Var.S5.f4() || qd2Var.O7 || ((message = qd2Var.S5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    qd2Var.hb.H(qd2Var, qd2Var.S5.O1(), x, O1, false);
                                }
                            }
                        }
                    } else {
                        qd2Var = this;
                        if (motionEvent.getAction() == 3) {
                            qd2Var.g8 = false;
                            qd2Var.h8 = false;
                            kg0 kg0Var3 = qd2Var.Za;
                            if (kg0Var3 != null) {
                                kg0Var3.setState(new int[0]);
                            }
                            qd2Var.invalidate();
                            z51 z51Var3 = qd2Var.Ua;
                            if (z51Var3 != null) {
                                z51Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= qd2Var.W7 && x <= i) {
                                float f2 = qd2Var.X7;
                                if (O1 >= f2 && O1 <= f2 + qd2Var.Y7) {
                                    if (qd2Var.Za != null && qd2Var.i8) {
                                        if (Math.sqrt(Math.pow((qd2Var.getY() + O1) - qd2Var.l8, 2.0d) + Math.pow(x - qd2Var.k8, 2.0d)) > 0.75d) {
                                            qd2Var.i8 = false;
                                        }
                                    }
                                }
                            }
                            qd2Var.g8 = false;
                            qd2Var.h8 = false;
                            qd2Var.i8 = false;
                            kg0 kg0Var4 = qd2Var.Za;
                            if (kg0Var4 != null) {
                                kg0Var4.setState(new int[0]);
                            }
                            qd2Var.invalidate();
                            z51 z51Var4 = qd2Var.Ua;
                            if (z51Var4 != null) {
                                z51Var4.c(false);
                            }
                        }
                    }
                    return qd2Var.g8;
                }
                qd2Var = this;
                return qd2Var.g8;
            }
        } else {
            float x2 = motionEvent.getX();
            float O12 = O1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.hb != null) {
                    if (this.xc && (ld2Var4 = this.vc) != null && D2(ld2Var4, x2, O12)) {
                        ld2Var2 = this.vc;
                    } else if (this.yc && (ld2Var3 = this.wc) != null && D2(ld2Var3, x2, O12)) {
                        ld2Var2 = this.wc;
                    } else {
                        ld2Var2 = null;
                    }
                    if (ld2Var2 != null && (ld2Var2.a || this.hb.b0())) {
                        this.Ac = ld2Var2;
                        ld2Var2.e.c(true);
                        kg0 kg0Var5 = ld2Var2.k;
                        if (kg0Var5 != null) {
                            kg0Var5.setHotspot(x2, O12);
                            ld2Var2.k.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        v();
                        return true;
                    }
                }
            } else if (action == 1) {
                ld2 ld2Var5 = this.Ac;
                if (ld2Var5 != null) {
                    n();
                    d3();
                    playSoundEffect(0);
                    if (ld2Var5.a) {
                        TLRPC.Chat chat2 = this.Ja;
                        if (chat2 != null) {
                            this.hb.S1(this, chat2, this.S5.k.fwd_from.channel_post, this.g1, this.h1, false);
                            return true;
                        }
                        TLRPC.User user2 = this.Ha;
                        kd2 kd2Var3 = this.hb;
                        if (user2 != null) {
                            kd2Var3.V(this, user2, this.g1, this.h1);
                            return true;
                        }
                        kd2Var3.O0(this);
                        return true;
                    }
                    this.hb.H(this, this.S5.O1(), x2, O12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    d3();
                } else if (action == 2 && (ld2Var = this.Ac) != null && !D2(ld2Var, x2, O12)) {
                    n();
                    d3();
                }
                if (this.Ac != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.c1(android.graphics.Canvas):void");
    }

    public final float c2(float f) {
        float f2;
        float f3;
        if (w2() && this.O9 != null) {
            return getCompactNameTimeY();
        }
        if (G3() && this.L1 != 7) {
            return ((getPhotoBottom() + this.v0) - ul.M(7.3f)) - this.O9.getHeight();
        }
        int i = this.g7;
        if (!this.F && !this.E) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - ul.M(f2)) - this.O9.getHeight()) + f;
        boolean z = this.Nb;
        xd2 xd2Var = this.xb;
        if (z && !t2()) {
            if (this.J) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.N.i(xd2Var.L1) + ul.M(f3));
        }
        f97 f97Var = this.K;
        if (f97Var != null) {
            e97 e97Var = f97Var.m;
            float f4 = M + e97Var.h;
            if (e97Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (xd2Var.j0 - xd2Var.k0) + M;
    }

    public final void c3() {
        k97 k97Var = this.S5;
        if (k97Var != null && k97Var.B2 != null) {
            for (int i = 0; i < this.S5.B2.size(); i++) {
                h97 h97Var = (h97) this.S5.B2.get(i);
                kg0 kg0Var = h97Var.T;
                if (kg0Var != null) {
                    kg0Var.setCallback(this);
                    h97Var.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.o3 != null) {
            for (int i2 = 0; i2 < this.o3.f.size(); i2++) {
                h97 h97Var2 = (h97) this.o3.f.get(i2);
                kg0 kg0Var2 = h97Var2.T;
                if (kg0Var2 != null) {
                    kg0Var2.setCallback(this);
                    h97Var2.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (t2()) {
            invalidate();
        }
    }

    public final void c4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.c4():void");
    }

    @Override
    public final void computeScroll() {
        super.computeScroll();
        tk1 tk1Var = this.s;
        if (tk1Var != null) {
            tk1Var.b();
        }
    }

    @Override
    public final void d(RectF rectF) {
        RectF rectF2 = this.Ad;
        if (rectF2 != null) {
            rectF.set(rectF2);
        } else {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public final boolean d0(MotionEvent motionEvent) {
        k97 k97Var = this.S5;
        if (k97Var == null || k97Var.y2 == null || k97Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.h0 + this.t0;
        motionEvent.offsetLocation(-this.n0, -topicSeparatorTopPadding);
        gs9 gs9Var = this.S5.y2;
        kd2 kd2Var = this.hb;
        gs9Var.E = this;
        gs9Var.F = kd2Var;
        boolean L = gs9Var.L(motionEvent);
        motionEvent.offsetLocation(this.n0, topicSeparatorTopPadding);
        return L;
    }

    public final void d1(Canvas canvas, float f) {
        if (!this.S5.r4() && !this.S5.G4() && !this.Q1 && !this.S1 && !this.T1) {
            return;
        }
        F1().a(canvas, f);
    }

    public final int d2(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.S4;
            if (i2 < arrayList.size()) {
                TLRPC.TodoItem todoItem = ((pd2) arrayList.get(i2)).t;
                if (todoItem != null && todoItem.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void d3() {
        ld2 ld2Var = this.Ac;
        if (ld2Var != null) {
            kg0 kg0Var = ld2Var.k;
            if (kg0Var != null) {
                kg0Var.setState(StateSet.NOTHING);
            }
            this.Ac.e.c(false);
            this.Ac = null;
            invalidate();
        }
    }

    public final nt9 d4() {
        if (this.S5 != null && P2()) {
            return (nt9) this.S5.y2.g.get(0);
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k97 k97Var;
        if (i == yt7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == yt7.n1) {
            setSpoilersSuppressed(true);
        } else if (i == yt7.G0) {
            TLRPC.User user = this.ya;
            if (user != null && user.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.S5);
            }
        } else if (i == yt7.n4) {
            invalidate();
        } else if (i == yt7.Z2 && (k97Var = this.S5) != null) {
            TLRPC.MessageMedia messageMedia = k97Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                w3(k97Var, this.K, this.F, this.E, this.G, false);
            }
        }
    }

    @Override
    public final void e(Canvas canvas, float f) {
        if (this.Ad == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.Bd.rewind();
        this.Bd.addRoundRect(this.Ad, ul.M(8.0f), ul.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.Bd);
        if (K0()) {
            canvas.save();
            canvas.translate(0.0f, getPaddingTop());
            L0(canvas, true, false);
            canvas.restore();
        }
        draw(canvas);
        canvas.restore();
    }

    public final boolean e0(int i, MotionEvent motionEvent) {
        int i2;
        axa axaVar;
        int i3;
        int i4;
        i97 i97Var;
        i97 i97Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        f97 f97Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.S5.A2() && (f97Var = this.K) != null && !f97Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof qd2) {
                        qd2 qd2Var = (qd2) childAt;
                        f97 currentMessagesGroup = qd2Var.getCurrentMessagesGroup();
                        c97 currentPosition = qd2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.K.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && qd2Var != this) {
                                motionEvent.offsetLocation(getLeft() - qd2Var.getLeft(), getTop() - qd2Var.getTop());
                                boolean e0 = qd2Var.e0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - qd2Var.getLeft()), -(getTop() - qd2Var.getTop()));
                                return e0;
                            }
                        }
                    }
                }
            }
            if (!this.R5) {
                int x = (int) motionEvent.getX();
                int O1 = (int) O1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                xd2 xd2Var = this.xb;
                if (actionMasked == 0) {
                    int i11 = this.n0;
                    if (x >= i11 && O1 >= (i7 = this.t0)) {
                        k97 k97Var = this.S5;
                        if (x <= i11 + k97Var.v2 && O1 <= k97Var.X5(xd2Var) + i7) {
                            ArrayList arrayList = this.S5.B2;
                            for (int i12 = 0; i12 < arrayList.size() && ((h97) arrayList.get(i12)).r(this.S5.B2, xd2Var) <= O1; i12++) {
                                h97 h97Var = (h97) arrayList.get(i12);
                                if (h97Var.n()) {
                                    i8 = (int) this.S5.x2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = h97Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    axa axaVar2 = (axa) obj;
                                    boolean z2 = z;
                                    if (axaVar2.getBounds().contains((x - this.n0) + i8, (int) ((O1 - this.t0) - h97Var.r(this.S5.B2, xd2Var)))) {
                                        this.Q5 = axaVar2;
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
                            float f3 = O1;
                            float f4 = this.v3;
                            if (f3 >= f4 && f <= f2 + i97Var.c && f3 <= f4 + i97Var.c(xd2Var)) {
                                ArrayList arrayList3 = this.o3.f;
                                for (int i14 = 0; i14 < arrayList3.size() && ((h97) arrayList3.get(i14)).r(this.o3.f, xd2Var) <= f3; i14++) {
                                    h97 h97Var2 = (h97) arrayList3.get(i14);
                                    if (h97Var2.n()) {
                                        i6 = (int) this.o3.e;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = h97Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        axa axaVar3 = (axa) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (axaVar3.getBounds().contains((int) ((f - this.u3) + i6), (int) ((f3 - this.v3) - h97Var2.r(this.o3.f, xd2Var)))) {
                                            this.Q5 = axaVar3;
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
                            float f8 = O1;
                            float f9 = this.x5;
                            if (f8 > f9 && f6 <= f7 + i97Var2.c && f8 <= f9 + i97Var2.c(xd2Var)) {
                                ArrayList arrayList6 = this.s3.f;
                                for (int i16 = 0; i16 < arrayList6.size() && ((h97) arrayList6.get(i16)).r(this.s3.f, xd2Var) <= f8; i16++) {
                                    h97 h97Var3 = (h97) arrayList6.get(i16);
                                    if (h97Var3.n()) {
                                        i5 = (int) this.s3.e;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = h97Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        axa axaVar4 = (axa) obj3;
                                        if (axaVar4.getBounds().contains((int) ((f6 - this.w5) + i5), (int) ((f8 - this.x5) - h97Var3.r(this.s3.f, xd2Var)))) {
                                            this.Q5 = axaVar4;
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
                    i97 i97Var3 = this.s3;
                    if (i97Var3 != null) {
                        ArrayList arrayList8 = i97Var3.f;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            h97 h97Var4 = (h97) obj4;
                            ArrayList arrayList9 = h97Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((axa) obj5).getBounds();
                                this.kc.addRect(bounds.left, h97Var4.r(this.s3.f, xd2Var) + bounds.top, bounds.right, h97Var4.r(this.s3.f, xd2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    i97 i97Var4 = this.o3;
                    if (i97Var4 != null) {
                        ArrayList arrayList10 = i97Var4.f;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            h97 h97Var5 = (h97) obj6;
                            ArrayList arrayList11 = h97Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((axa) obj7).getBounds();
                                this.kc.addRect(bounds2.left, h97Var5.r(this.o3.f, xd2Var) + bounds2.top, bounds2.right, h97Var5.r(this.o3.f, xd2Var) + bounds2.bottom, Path.Direction.CW);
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
                                h97 h97Var6 = (h97) obj8;
                                ArrayList arrayList13 = h97Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((axa) obj9).getBounds();
                                    this.kc.addRect(bounds3.left, h97Var6.r(this.S5.B2, xd2Var) + bounds3.top, bounds3.right, h97Var6.r(this.S5.B2, xd2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.kc;
                    RectF rectF = this.e4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.R5 = true;
                    this.Q5.q = new ad2(this, (byte) 9);
                    i97 i97Var5 = this.s3;
                    if (i97Var5 != null) {
                        ArrayList arrayList14 = i97Var5.f;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            h97 h97Var7 = (h97) obj10;
                            if (h97Var7.n()) {
                                i4 = (int) this.s3.e;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = h97Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((axa) obj11).j((x - this.w5) + i4, (O1 - h97Var7.r(this.s3.f, xd2Var)) - this.x5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    i97 i97Var6 = this.o3;
                    if (i97Var6 != null) {
                        ArrayList arrayList16 = i97Var6.f;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            h97 h97Var8 = (h97) obj12;
                            if (h97Var8.n()) {
                                i3 = (int) this.o3.e;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = h97Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((axa) obj13).j((x - this.u3) + i3, (O1 - h97Var8.r(this.o3.f, xd2Var)) - this.v3, sqrt, false);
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
                                h97 h97Var9 = (h97) obj14;
                                if (h97Var9.n()) {
                                    i2 = (int) this.S5.x2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = h97Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((axa) obj15).j((x - this.n0) + i2, (O1 - h97Var9.r(this.S5.B2, xd2Var)) - this.t0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof ce9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof qd2) {
                                qd2 qd2Var2 = (qd2) childAt2;
                                ArrayList arrayList20 = qd2Var2.ic;
                                if (qd2Var2.getMessageObject() != null && qd2Var2.getMessageObject().O1() == getMessageObject().f1() && !arrayList20.isEmpty()) {
                                    ((axa) arrayList20.get(0)).q = new cc2(this, qd2Var2, (byte) 6);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((axa) obj16).j(axaVar.getBounds().centerX(), axaVar.getBounds().centerY(), sqrt, false);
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

    public final void e1(float r45, float r46, android.graphics.Canvas r47, java.util.ArrayList r48, float r49, boolean r50, float r51, boolean r52, boolean r53, boolean r54, boolean r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.e1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final boolean e2() {
        if (this.o3 != null) {
            return true;
        }
        return false;
    }

    public final void e3() {
        rd2 rd2Var = this.v2;
        if (rd2Var != null) {
            rd2Var.h = false;
        }
        z51 z51Var = this.Va;
        if (z51Var != null) {
            z51Var.c(false);
        }
        Drawable drawable = this.I2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        rd2 rd2Var2 = this.v2;
        if (rd2Var2 != null && rd2Var2.g != null) {
            for (int i = 0; i < this.v2.g.size(); i++) {
                md2 md2Var = (md2) this.v2.g.get(i);
                z51 z51Var2 = md2Var.f;
                if (z51Var2 != null) {
                    z51Var2.c(false);
                }
                kg0 kg0Var = md2Var.g;
                if (kg0Var != null) {
                    kg0Var.setState(StateSet.NOTHING);
                }
            }
        }
    }

    public final boolean e4() {
        if (this.S5 != null && P2() && !t2()) {
            if ((TextUtils.isEmpty(this.S5.z) || this.v1) && this.N.p) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void f(float f) {
        k97 k97Var = this.S5;
        if (k97Var == null) {
            return;
        }
        k97Var.b0 = f;
        MediaController.z().k0(this.S5, f);
        U3();
    }

    public final void f0() {
        byte b;
        k97 k97Var = this.S5;
        if (k97Var != null) {
            TLRPC.MessageMedia o1 = k97.o1(k97Var.k);
            if ((o1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) o1).game_outcome != null && !this.Q) {
                Drawable t = this.T0.t();
                if (t instanceof c99) {
                    c99 c99Var = (c99) t;
                    if ((c99Var.n0 != null || c99Var.Z0) && !this.Q && (b = c99Var.K) != 1 && b == 2) {
                        if (!c99Var.Y0) {
                            float p = c99Var.p();
                            if (c99Var.V0 != null) {
                                p = c99Var.b0 / c99Var.b1;
                            }
                            if (p <= 0.95f) {
                                return;
                            }
                        }
                        this.Q = true;
                        kd2 kd2Var = this.hb;
                        if (kd2Var != null) {
                            kd2Var.o1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void f1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        k97 k97Var = this.S5;
        if (k97Var != null && !k97Var.r4()) {
            float f3 = this.t0;
            xd2 xd2Var = this.xb;
            if (xd2Var.m2) {
                float f4 = xd2Var.o2;
                float f5 = xd2Var.L1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (xd2Var.L1 != 1.0f && xd2Var.H0) {
                canvas.save();
                j87 j87Var = this.N6;
                if (j87Var != null) {
                    Rect bounds = j87Var.getBounds();
                    if (this.S5.P3() && !this.E6 && !this.F) {
                        canvas.clipRect(ul.M(4.0f) + bounds.left, ul.M(4.0f) + bounds.top, bounds.right - ul.M(10.0f), bounds.bottom - ul.M(4.0f));
                    } else {
                        canvas.clipRect(ul.M(4.0f) + bounds.left, ul.M(4.0f) + bounds.top, bounds.right - ul.M(4.0f), bounds.bottom - ul.M(4.0f));
                    }
                }
                nn7 nn7Var = this.Oc;
                if (nn7Var != null && nn7Var.h) {
                    k97 k97Var2 = this.S5;
                    e1(this.n0, f, canvas, k97Var2.B2, k97Var2.x2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    e1(this.n0, f, canvas, xd2Var.I0, xd2Var.O0, false, 1.0f - xd2Var.L1, true, false, false, false);
                    k97 k97Var3 = this.S5;
                    e1(this.n0, f, canvas, k97Var3.B2, k97Var3.x2, true, xd2Var.L1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = xd2Var.E1;
            if (z && this.N6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.u1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float A = xg4.A(1.0f, xd2Var.L1, this.S5.X5(xd2Var) * i2, f3);
                    float f6 = xd2Var.o2;
                    if (this.u1) {
                        i3 = 1;
                    }
                    f2 = A;
                    f = f6 - ((this.S5.X5(xd2Var) * i3) * xd2Var.L1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = ul.P;
                rectF.set(this.N6.getBounds());
                if (this.S5.P3() && !this.E6 && !this.F) {
                    rectF.left += ul.M(4.0f);
                    M = rectF.right - ul.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += ul.M(4.0f);
                    M = rectF.right - ul.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = xd2Var.o2;
                canvas.clipRect(f7, f8, M, this.S5.X5(xd2Var) + f8 + ul.M(4.0f));
                k97 k97Var4 = this.S5;
                e1(this.n0, f, canvas, k97Var4.B2, k97Var4.x2, false, 1.0f - xd2Var.L1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.N6.getBounds());
                if (this.S5.P3() && !this.E6 && !this.F) {
                    rectF.left += ul.M(4.0f);
                    M2 = rectF.right - ul.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += ul.M(4.0f);
                    M2 = rectF.right - ul.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.t0, M2, ul.M(4.0f) + this.S5.X5(xd2Var) + i);
                k97 k97Var5 = this.S5;
                e1(this.n0, f2, canvas, k97Var5.B2, k97Var5.x2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            k97 k97Var6 = this.S5;
            e1(this.n0, f, canvas, k97Var6.B2, k97Var6.x2, true, 1.0f, true, false, false, false);
        }
    }

    public final boolean f2() {
        if (t2()) {
            k97 k97Var = this.S5;
            if (k97Var.D != 27 && !k97Var.r4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f3(int i) {
        ab6 ab6Var;
        ab6 ab6Var2 = this.w4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < ab6Var2.a; i2++) {
                if (((Pair) ((ArrayList) ab6Var2.e).get(i2)).second == valueOf) {
                    ab6Var2.k(i2);
                }
            }
        } else {
            ab6Var2.e(true);
        }
        sd2 sd2Var = this.r0;
        if (sd2Var != null && (ab6Var = sd2Var.i) != null) {
            ab6Var.e(true);
        }
        this.s4 = null;
        sd2 sd2Var2 = this.r0;
        if (sd2Var2 != null) {
            sd2Var2.j = null;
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
    public final void g(float f) {
        k97 k97Var = this.S5;
        if (k97Var == null) {
            return;
        }
        k97Var.b0 = f;
        k97Var.i0 = (int) (k97Var.M0() * f);
        U3();
    }

    public final boolean g0(MotionEvent motionEvent) {
        if (!this.u8 || this.y8 == null || this.Wa == null || this.hb == null) {
            return false;
        }
        float x = motionEvent.getX();
        float O1 = O1(motionEvent);
        int action = motionEvent.getAction();
        RectF rectF = this.cb;
        if (action == 0) {
            if (rectF.contains(x, O1)) {
                this.Wa.c(true);
                kg0 kg0Var = this.x8;
                if (kg0Var != null) {
                    kg0Var.setHotspot(x, O1);
                    this.x8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.Wa.i && !rectF.contains(x, O1)) {
                this.Wa.c(false);
                kg0 kg0Var2 = this.x8;
                if (kg0Var2 != null) {
                    kg0Var2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.Wa.i) {
                this.hb.G(this);
            }
            this.Wa.c(false);
            kg0 kg0Var3 = this.x8;
            if (kg0Var3 != null) {
                kg0Var3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.Wa.c(false);
            kg0 kg0Var4 = this.x8;
            if (kg0Var4 != null) {
                kg0Var4.setState(new int[0]);
            }
        }
        return this.Wa.i;
    }

    public final void g1(android.graphics.Canvas r63, float r64) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.g1(android.graphics.Canvas, float):void");
    }

    public final boolean g2() {
        sd2 sd2Var = this.r0;
        if (sd2Var != null && sd2Var.b) {
            return true;
        }
        return false;
    }

    public final void g3() {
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
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return new xc2(this);
    }

    public int getAdditionalPaddingHeight() {
        return this.Tc;
    }

    public CharSequence getAdminAccessibilityText() {
        StaticLayout staticLayout = this.o9;
        if (staticLayout == null || TextUtils.isEmpty(staticLayout.getText())) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.o9.getText());
        on0[] on0VarArr = (on0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), on0.class);
        for (int length = on0VarArr.length - 1; length >= 0; length--) {
            int spanStart = spannableStringBuilder.getSpanStart(on0VarArr[length]);
            int spanEnd = spannableStringBuilder.getSpanEnd(on0VarArr[length]);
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

    public defpackage.um[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.getAnimatedEmojiSpans():um[]");
    }

    public float getAnimationOffsetX() {
        return this.yd;
    }

    public ImageReceiver getAvatarImage() {
        if (this.I6) {
            return this.C7;
        }
        return null;
    }

    public b87 getBackgroundDrawable() {
        return this.ib;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        c97 c97Var = this.L;
        int i2 = 0;
        if (c97Var != null) {
            int i3 = 4;
            if ((c97Var.l & 4) == 0) {
                i = ul.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.L.l & 8) == 0) {
                k97 k97Var = this.S5;
                if (k97Var != null && k97Var.P3()) {
                    i3 = 3;
                }
                i += ul.M(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.J;
        if (!z || !this.I) {
            if (z) {
                i2 = ul.M(1.0f);
            } else {
                i2 = ul.M(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.g7) - i2) + i;
        if (!this.E6) {
            if (this.I) {
                backgroundDrawableTop += ul.M(1.0f);
            }
            if (this.J) {
                return ul.M(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        k97 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.P3()) {
            boolean z = this.Nb;
            int i3 = this.f7 - this.d7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * ul.M(9.0f)));
            }
            if (this.E6) {
                i2 = ul.M(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.Nb) {
            if (!M2()) {
                if ((this.h6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || k97.B0(messageObject.k) == 489000)) && this.I6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = ul.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * ul.M(6.0f)));
        } else {
            if (!M2()) {
                if ((this.h6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || k97.B0(messageObject.k) == 489000)) && this.I6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int M = ul.M(f2);
            if (!this.E6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + ul.M(f) + M;
        }
        f97 f97Var = this.K;
        if (f97Var != null && !f97Var.i && (i = this.L.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.Nb) {
            if (this.J) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * ul.M(6.0f)));
            }
        } else if (!this.E6 && this.J) {
            return ul.M(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int M;
        int i;
        int backgroundDrawableLeft;
        k97 k97Var;
        k97 k97Var2;
        int i2 = this.d7;
        if (this.Nb) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * ul.M(3.0f)));
            if (this.J && (k97Var2 = this.S5) != null && k97Var2.P3()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * ul.M(6.0f)));
            }
            if (this.J && ((k97Var = this.S5) == null || !k97Var.P3())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * ul.M(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.E6) {
                M = 0;
            } else {
                M = ul.M(3.0f);
            }
            i = i2 - M;
            if (!this.E6 && this.J) {
                i -= ul.M(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        c97 c97Var = this.L;
        int i2 = 0;
        if (c97Var != null && (c97Var.l & 4) == 0) {
            i = 0 - ul.M(3.0f);
        } else {
            i = 0;
        }
        if (!this.I) {
            i2 = ul.M(1.0f);
        }
        int i3 = i + i2;
        if (!this.E6 && this.I) {
            return i3 - ul.M(1.0f);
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
        xd2 xd2Var = this.xb;
        if (xd2Var.C1) {
            return ul.W1(xd2Var.L1, xd2Var.B1, this.d0);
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
        k97 k97Var = this.S5;
        if (k97Var != null && k97Var.P3()) {
            z = true;
        } else {
            z = false;
        }
        if (Z2()) {
            if (this.L != null) {
                f2 = 73.0f;
            } else {
                k97 k97Var2 = this.S5;
                if (k97Var2 != null && k97Var2.j2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = ul.M(f2);
        } else {
            i = 0;
        }
        if (z && (W(this.S5) || this.K4)) {
            i2 = ul.M(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.K5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            k97 k97Var3 = this.S5;
            if (k97Var3 != null && k97Var3.P3()) {
                M = (getMeasuredWidth() - widthForButtons) - ul.M(10.0f);
            } else {
                int i4 = this.P6;
                if (!this.E6 && !this.J) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i4 + ul.M(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((zp0) arrayList.get(i6)).c * widthForButtons)) + M);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.S != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.S.j()) - ul.M(18.0f))) / 2);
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
        k97 k97Var = this.S5;
        if (k97Var != null && !k97Var.P3() && (W(this.S5) || this.K4)) {
            i = ul.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.K5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            k97 k97Var2 = this.S5;
            if (k97Var2 != null && k97Var2.P3()) {
                M = (getMeasuredWidth() - getWidthForButtons()) - ul.M(10.0f);
            } else {
                int i2 = this.P6;
                if (!this.E6 && !this.J) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i2 + ul.M(f);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                zp0 zp0Var = (zp0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (zp0Var.c * f2)) + M + ((int) (zp0Var.e * f2)));
            }
            backgroundDrawableRight = Math.max(backgroundDrawableRight, i3);
        }
        if (this.S != null) {
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.S.j() + getParentWidth()) + ul.M(18.0f))) / 2);
        }
        if (this.e0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public i97 getCaptionLayout() {
        return this.o3;
    }

    public float getCaptionX() {
        xd2 xd2Var = this.xb;
        if (xd2Var.x0) {
            if (xd2Var.D0) {
                this.u3 += xd2Var.h0;
            } else if (xd2Var.t0) {
                float f = this.u3;
                float f2 = xd2Var.L1;
                this.u3 = xg4.A(1.0f, f2, xd2Var.r0, f * f2);
            } else if (!k97.R4(this.S5.k) || !TextUtils.isEmpty(this.S5.z)) {
                this.u3 += xd2Var.h0;
            }
        }
        return this.u3;
    }

    public float getCaptionY() {
        float f = this.v3;
        xd2 xd2Var = this.xb;
        if (xd2Var.x0) {
            if (xd2Var.D0) {
                return f - getTranslationY();
            }
            if (xd2Var.t0) {
                float f2 = xd2Var.L1;
                return xg4.A(1.0f, f2, xd2Var.s0, f * f2);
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
        if (fma.T0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - ul.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean Q5 = this.S5.Q5();
        float f = this.N9;
        if (Q5) {
            intrinsicHeight = a2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = svb.F3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (ul.Q1()) {
            parentWidth = ul.Q0();
        } else {
            parentWidth = getParentWidth();
        }
        return (parentWidth - ul.M(32.0f)) - getCompactSideMenuWidth();
    }

    public int getCompactLeft() {
        return ul.M(16.0f);
    }

    public int getCompactRight() {
        return (getMeasuredWidth() - ul.M(16.0f)) - getCompactSideMenuWidth();
    }

    public int getCurrentBackgroundLeft() {
        j87 j87Var = this.N6;
        if (j87Var == null) {
            return 0;
        }
        int i = j87Var.getBounds().left;
        if (!this.S5.P3() && this.xb.A0 != 1.0f) {
            boolean z = this.Nb;
            if ((z || !this.E6) && !this.J) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * ul.M(6.0f)));
                }
                return i - ul.M(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        j87 j87Var = this.N6;
        if (j87Var == null) {
            return getWidth();
        }
        int i = j87Var.getBounds().right;
        if (this.S5.P3() && this.xb.A0 != 1.0f && (((z = this.Nb) || !this.E6) && !this.J)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * ul.M(6.0f)) + i);
            }
            return ul.M(6.0f) + i;
        }
        return i;
    }

    public TLRPC.Chat getCurrentChat() {
        return this.za;
    }

    public f97 getCurrentMessagesGroup() {
        return this.K;
    }

    public c97 getCurrentPosition() {
        return this.L;
    }

    public TLRPC.User getCurrentUser() {
        return this.ya;
    }

    public kd2 getDelegate() {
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
        xd2 xd2Var = this.xb;
        if (z) {
            Typeface typeface = ul.a;
            M2 = this.o0 - ul.M(10.0f);
        } else {
            if (this.T1) {
                Typeface typeface2 = ul.a;
                i = this.o0;
                M3 = ul.M(1.0f);
            } else if (this.S5.r4()) {
                Typeface typeface3 = ul.a;
                i = this.o0;
                M3 = ul.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.S5.P3()) {
                    f = getExtraTextX() + ul.M(12.0f) + this.P6;
                    if (this.S5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.Z7, this.b8) + f) + ul.M(14.0f)) - ul.q.x);
                    }
                } else {
                    boolean z2 = this.E6;
                    int i3 = this.P6;
                    if (z2) {
                        M = ul.M(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.J) {
                            f3 = 18.0f;
                        }
                        M = ul.M(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + M;
                }
                M2 = (f + xd2Var.h0) - ul.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (xd2Var != null) {
            f2 = xd2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.S5.P3() && !this.E6 && !this.J) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int M4 = (int) (((f4 - ul.M(10 + i2)) - getExtraTextX()) - M2);
        float M5 = M2 + ul.M(10.0f);
        if (Math.abs(this.b2) > 1) {
            i4 = ((M4 - ul.M(20.0f)) - this.a2) - this.b2;
        }
        return M5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.X1;
        xd2 xd2Var = this.xb;
        if (!xd2Var.s2) {
            f = (-xd2Var.k0) + xd2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.o2;
    }

    public TLRPC.TL_availableEffect getEffect() {
        k97 k97Var;
        c97 c97Var = this.L;
        if ((c97Var == null || c97Var.h) && (k97Var = this.S5) != null) {
            return k97Var.N0();
        }
        return null;
    }

    public i97 getExplanationLayout() {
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
        boolean g2 = g2();
        xb9 xb9Var = this.N;
        if (g2) {
            if (xb9Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += ul.M(i + 2) + this.r0.r;
        }
        if (this.z7) {
            i2 += getCommentButtonHeight();
        }
        if (!xb9Var.p) {
            this.S5.getClass();
            return i2 + xb9Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = fma.T0;
        if (i >= 15) {
            return ul.M(2.0f);
        }
        if (i >= 11) {
            return ul.M(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!t2()) {
            if (!this.S5.P3() && ((!this.E6 || this.o3 != null) && (i = fma.T0) > 11)) {
                return ul.M((i - 11) / 1.5f);
            }
            if (!this.S5.P3() && this.Ob && this.I6 && this.S5.D == 5) {
                return (int) ((ul.d3(this.Z6, u2()) - ul.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        sd2 sd2Var = this.r0;
        if (sd2Var != null) {
            return sd2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        k97 k97Var = this.S5;
        if (k97Var != null) {
            int i = k97Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.g4;
                if (photoSize != null) {
                    return df4.s(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.L1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return df4.s(null, this.M1);
                }
                TLRPC.PhotoSize photoSize2 = this.g4;
                if (photoSize2 != null) {
                    return df4.s(null, photoSize2);
                }
            } else if (!k97Var.E0) {
                if (k97Var.y0 && !TextUtils.isEmpty(k97Var.k.attachPath)) {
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
        return Q1(false);
    }

    public int getIconForCurrentState() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.getIconForCurrentState():int");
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
        k97 k97Var;
        k97 k97Var2;
        int i2;
        int i3;
        float f;
        int M3;
        int parentWidth;
        c97 c97Var;
        if (t2() && this.K == null) {
            return getCompactContentWidth();
        }
        byte b = this.L1;
        if (b != 6 && b != 8 && (i2 = (k97Var2 = this.S5).D) != 5) {
            f97 f97Var = this.K;
            int i4 = 0;
            if (f97Var != null && !f97Var.i) {
                if (ul.Q1()) {
                    parentWidth = ul.Q0();
                } else {
                    parentWidth = getParentWidth();
                }
                i3 = 0;
                for (int i5 = 0; i5 < this.K.e.size(); i5++) {
                    if (((c97) this.K.e.get(i5)).c != 0) {
                        break;
                    }
                    i3 = (int) (Math.ceil(((c97Var.e + c97Var.j) / 1000.0f) * parentWidth) + i3);
                }
                if (this.Z6) {
                    i4 = 71;
                } else if (Z2()) {
                    i4 = 48;
                }
                M3 = ul.M(i4 + 31);
            } else if (i2 == 19) {
                int i6 = k97Var2.v2;
                int M4 = ul.q.x - ul.M(52.0f);
                if (this.I6) {
                    i4 = ul.M(48.0f);
                }
                return Math.max(i6, (int) ((M4 - i4) * 0.5f));
            } else {
                i3 = this.d7;
                if (k97Var2.n2 && k97Var2.P3() && W(this.S5)) {
                    i3 -= ul.M(25.0f);
                }
                if (this.E6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                M3 = ul.M(f);
            }
            return i3 - M3;
        }
        float f2 = 0.0f;
        if (ul.Q1()) {
            min = ul.Q0();
            if (this.Z6) {
                f2 = 71.0f;
            } else if (Z2()) {
                f2 = 42.0f;
            }
            M = ul.M(f2);
        } else {
            min = Math.min(getParentWidth(), ul.q.y);
            if (this.Z6) {
                f2 = 71.0f;
            } else if (Z2()) {
                f2 = 42.0f;
            }
            M = ul.M(f2);
        }
        int i7 = min - M;
        k97 k97Var3 = this.S5;
        if (k97Var3 != null && k97Var3.n2 && k97Var3.P3() && W(this.S5)) {
            i7 -= ul.M(25.0f);
        }
        if (this.Ob && ((k97Var = this.S5) == null || !k97Var.T4())) {
            i = i7 - (this.d7 - (ul.d3(this.Z6, u2()) - ul.u));
            M2 = ul.M(57.0f);
        } else if (this.Z6 && (this.S5.D == 5 || this.L1 == 6)) {
            return this.d7 - ul.M(57.0f);
        } else {
            i = i7 - this.d7;
            M2 = ul.M(57.0f);
        }
        return i - M2;
    }

    public int getMediaOffsetY() {
        xd2 xd2Var = this.xb;
        if (xd2Var.a2) {
            return ul.W1(xd2Var.L1, xd2Var.Z1, this.W1);
        }
        return this.W1;
    }

    @Override
    public k97 getMessageObject() {
        k97 k97Var = this.T5;
        if (k97Var != null) {
            return k97Var;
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
            i = i2 - ul.M(32.0f);
        } else {
            i = this.k9;
        }
        return (int) (f + i + ul.M(2.0f) + (ul.M(20.0f) / 2));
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
        k97 k97Var = this.S5;
        if (k97Var == null) {
            k97Var = this.T5;
        }
        if (k97Var != null && k97Var.t1 && (i = this.K0) > 0) {
            return i;
        }
        return ul.q.x;
    }

    public float getPhotoBottom() {
        if (e4()) {
            float f = this.qc;
            if (f > 0.0f) {
                return f;
            }
            return this.g7 - ul.M(5.0f);
        }
        ph5 ph5Var = this.Z5;
        if (ph5Var != null) {
            return ph5Var.e + ph5Var.h;
        }
        return this.T0.x();
    }

    public ImageReceiver getPhotoImage() {
        return this.T0;
    }

    public ArrayList<pd2> getPollButtons() {
        return this.S4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().P3()) {
            return (ul.M(3.0f) + this.f7) - this.d7;
        }
        if (this.a7) {
            return ul.M(82.0f);
        }
        if (Z2()) {
            return ul.M(59.0f);
        }
        return ul.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.d7) - ul.M(15.0f);
    }

    public k97 getPrimaryMessageObject() {
        k97 k97Var;
        k97 k97Var2 = this.S5;
        if (k97Var2 != null && this.K != null && k97Var2.A2()) {
            k97Var = this.K.c();
        } else {
            k97Var = null;
        }
        if (k97Var != null) {
            return k97Var;
        }
        return this.S5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.P0;
    }

    public xb9 getReactionsLayout() {
        return this.N;
    }

    public int getRepliesCount() {
        f97 f97Var = this.K;
        if (f97Var != null && !f97Var.d.isEmpty()) {
            return ((k97) this.K.d.get(0)).N1();
        }
        return this.S5.N1();
    }

    public nvb getResourcesProvider() {
        return this.fc;
    }

    public RectF getScrimBlockBounds() {
        return this.Ad;
    }

    public a6a getSeekBarWaveform() {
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
        return this.xd;
    }

    public long getStarsPrice() {
        TLRPC.Message message;
        long j;
        TLRPC.Message message2;
        f97 f97Var = this.K;
        if (f97Var != null) {
            ArrayList arrayList = f97Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                k97 k97Var = (k97) obj;
                if (k97Var != null && (message2 = k97Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        k97 k97Var2 = this.S5;
        if (k97Var2 == null || (message = k97Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        xd2 xd2Var = this.xb;
        if (xd2Var.z1) {
            return ul.W1(xd2Var.L1, xd2Var.y1, this.V);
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
        xd2 xd2Var = this.xb;
        if (xd2Var.i1) {
            i = ul.W1(xd2Var.L1, xd2Var.h1, this.R9);
        } else {
            i = this.R9;
        }
        return i;
    }

    public float getTimeY() {
        int i;
        int i2 = 0;
        if (G3()) {
            if (this.z7) {
                i2 = t2() ? getCommentButtonHeight() : ul.M(41.3f);
            }
        } else if (this.S5.r4()) {
            i = -ul.M(48.0f);
            if (this.e7) {
                i -= ul.M(4.0f);
            }
            return c2(i);
        } else if (this.z7) {
            i2 = t2() ? getCommentButtonHeight() : ul.M(43.0f);
        }
        i = -i2;
        return c2(i);
    }

    public int getTopMediaOffset() {
        k97 k97Var = this.S5;
        if (k97Var != null && k97Var.D == 14) {
            return this.W1 + this.jb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        xd2 xd2Var = this.xb;
        if (xd2Var.v1) {
            return ul.W1(xd2Var.L1, xd2Var.u1, this.f0);
        }
        return this.f0;
    }

    public xd2 getTransitionParams() {
        return this.xb;
    }

    public float getVideoTranscriptionProgress() {
        k97 k97Var;
        xd2 xd2Var = this.xb;
        if (xd2Var != null && (k97Var = this.S5) != null && k97Var.h4()) {
            boolean z = xd2Var.m1;
            boolean z2 = this.K6;
            if (z) {
                float f = xd2Var.L1;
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

    public int getWidthForButtons() {
        xd2 xd2Var = this.xb;
        if (xd2Var.O1) {
            return ul.W1(xd2Var.L1, xd2Var.P1, this.M5);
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
        y0(j, j2);
        if (this.y1) {
            this.Q0.o(true, min);
        } else {
            this.P0.o(true, min);
        }
        byte b = this.L1;
        if (b != 3 && b != 5) {
            if (this.Y3 != 0) {
                if (this.Z3 != 1) {
                    P3(false, false, false);
                }
            } else if (this.Q3 != 1) {
                P3(false, false, false);
            }
        } else if (this.Y3 != 0) {
            if (this.Z3 != 1) {
                P3(false, false, false);
            }
        } else if (this.Q3 != 4) {
            P3(false, false, false);
        }
    }

    public final boolean h0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.h0(android.view.MotionEvent):boolean");
    }

    public final void h1(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.h1(android.graphics.Canvas):void");
    }

    public final boolean h2() {
        nvb nvbVar = this.fc;
        if (nvbVar != null) {
            return nvbVar.h();
        }
        return svb.d1();
    }

    public final void h3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        ad2 ad2Var = this.mc;
        kt4 kt4Var = this.w;
        kt4Var.w(ad2Var);
        ad2 ad2Var2 = this.nc;
        kt4Var.w(ad2Var2);
        k97 k97Var = this.S5;
        if (k97Var != null) {
            boolean isEmpty = TextUtils.isEmpty(k97Var.z);
            k97 k97Var2 = this.S5;
            if (!isEmpty) {
                charSequence = k97Var2.z;
            } else {
                charSequence = k97Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = rr4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    rr4[] rr4VarArr = (rr4[]) spanned.getSpans(0, spanned.length(), rr4.class);
                    for (rr4 rr4Var : rr4VarArr) {
                        if (rr4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(rr4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(rr4Var.b.date));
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
                        kt4Var.w(ad2Var2);
                        yo8 yo8Var = new yo8(kt4Var, ad2Var2, (byte) 3);
                        ((HashMap) kt4Var.b).put(ad2Var2, yo8Var);
                        if (j8 > 0) {
                            ul.f3(yo8Var, j8);
                        } else {
                            ul.e3(yo8Var);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean i() {
        f97 f97Var = this.K;
        if (f97Var != null && f97Var.i) {
            c97 c97Var = this.L;
            if (c97Var != null && (c97Var.l & 4) != 0) {
                return this.E;
            }
            return true;
        }
        return this.E;
    }

    public final boolean i0(MotionEvent motionEvent) {
        utb k2;
        boolean z;
        boolean z2;
        int M;
        int i;
        sd2 sd2Var;
        int M2;
        int extraTextX;
        int i2;
        f97 f97Var;
        kd2 kd2Var = this.hb;
        if (kd2Var != null && (k2 = kd2Var.k2()) != null && (k2.a() || k2.d())) {
            ArrayList arrayList = this.S5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            gs9 gs9Var = this.S5.y2;
            if (gs9Var != null && !gs9Var.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || e2() || z2) && ((this.j1 || this.K != null) && (this.K == null || this.hb.J()))) {
                if (this.S5.A2() && (f97Var = this.K) != null && !f97Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof qd2) {
                                qd2 qd2Var = (qd2) childAt;
                                f97 currentMessagesGroup = qd2Var.getCurrentMessagesGroup();
                                c97 currentPosition = qd2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.K.a && (currentPosition.l & F()) != 0 && (currentPosition.l & 1) != 0) {
                                    k2.c = (int) qd2Var.u3;
                                    k2.d = (int) qd2Var.v3;
                                    k2.a0(qd2Var);
                                    if (qd2Var == this) {
                                        return k2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - qd2Var.getLeft(), getTop() - qd2Var.getTop());
                                    boolean L = k2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - qd2Var.getLeft()), -(getTop() - qd2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    k97 k97Var = this.S5;
                    if (k97Var != null && !k97Var.t1 && (sd2Var = this.r0) != null && sd2Var.g != null && O1(motionEvent) >= this.q0) {
                        k2.r0 = false;
                        k2.t0 = true;
                        k2.v0 = false;
                        f97 f97Var2 = this.K;
                        if (f97Var2 != null && !f97Var2.i) {
                            i2 = (int) this.u3;
                        } else {
                            float f = 12.0f;
                            if (this.S5.P3()) {
                                int extraTextX2 = getExtraTextX() + ul.M(12.0f) + this.P6;
                                if (this.S5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (ul.M(14.0f) + (Math.max(this.Z7, this.b8) + extraTextX2)) - ul.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.E6;
                                int i4 = this.P6;
                                if (z3) {
                                    M2 = ul.M(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.J) {
                                        f = 18.0f;
                                    }
                                    M2 = ul.M(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = M2 + extraTextX;
                            }
                        }
                        int M3 = ((int) (i2 + this.xb.h0)) - ul.M(1.33f);
                        int i5 = this.q0;
                        k2.c = (ul.M(10.0f) + M3) - this.r0.o;
                        k2.d = ul.M(22.0f) + i5;
                    } else {
                        if (z2 && P2()) {
                            if (O1(motionEvent) < this.S5.y2.t() + this.t0) {
                                k2.r0 = false;
                                k2.t0 = false;
                                k2.v0 = true;
                                int i6 = this.n0;
                                int i7 = this.t0;
                                k2.c = i6;
                                k2.d = i7;
                            }
                        }
                        if (e2()) {
                            k2.r0 = false;
                            k2.t0 = false;
                            k2.v0 = false;
                            k2.c = (int) this.u3;
                            k2.d = (int) this.v3;
                        } else {
                            k97 k97Var2 = this.S5;
                            if (k97Var2 != null && !k97Var2.t1 && this.o2 != null && (!this.u1 ? O1(motionEvent) > this.X1 : O1(motionEvent) < this.t0)) {
                                k2.r0 = true;
                                k2.t0 = false;
                                k2.v0 = false;
                                if (this.S1) {
                                    i = this.o0 - ul.M(10.0f);
                                } else {
                                    boolean z4 = this.T1;
                                    int i8 = this.o0;
                                    if (z4) {
                                        M = ul.M(1.0f);
                                    } else {
                                        M = ul.M(1.0f);
                                    }
                                    i = M + i8;
                                }
                                int M4 = ul.M(10.0f) + i + this.Z1;
                                int i9 = this.X1;
                                k2.c = M4;
                                k2.d = i9;
                            } else if (z2) {
                                k2.r0 = false;
                                k2.t0 = false;
                                k2.v0 = true;
                                int i10 = this.n0;
                                int i11 = this.t0;
                                k2.c = i10;
                                k2.d = i11;
                            } else {
                                k2.r0 = false;
                                k2.t0 = false;
                                k2.v0 = false;
                                int i12 = this.n0;
                                int i13 = this.t0;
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

    public void i1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.i1(android.graphics.Canvas):void");
    }

    public final boolean i2() {
        k97 k97Var = this.S5;
        if ((k97Var != null && k97Var.t2()) || this.O5) {
            return true;
        }
        return false;
    }

    public final void i3(int i, int i2, String str) {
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
    public void invalidate() {
        k97 k97Var;
        if (this.S5 != null) {
            Runnable runnable = this.Rc;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Sc;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate();
            if (!this.d6) {
                if (this.K != null) {
                    if (this.w4.a <= 0 && this.N.p && ((k97Var = this.S5) == null || !k97Var.t1)) {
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
            r2();
        }
    }

    public final boolean j0(MotionEvent motionEvent) {
        if (this.S5.r4() && this.S5.b1) {
            int x = (int) motionEvent.getX();
            int O1 = (int) O1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.j2 - ul.M(6.0f) && f <= this.j2 + this.h2 + ul.M(6.0f)) {
                    float f2 = O1;
                    if (f2 >= this.k2 - ul.M(2.0f) && f2 <= this.k2 + this.i2 + ul.M(2.0f)) {
                        z51 z51Var = this.m2;
                        if (z51Var != null) {
                            z51Var.c(true);
                        }
                        this.l2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.l2) {
                kd2 kd2Var = this.hb;
                if (kd2Var != null) {
                    kd2Var.B1();
                }
                z51 z51Var2 = this.m2;
                if (z51Var2 != null) {
                    z51Var2.c(false);
                }
                playSoundEffect(0);
                this.l2 = false;
            }
        }
        return false;
    }

    public final void j1(Canvas canvas, RectF rectF) {
        float f;
        this.D4.rewind();
        this.D4.addRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.D4);
        am amVar = this.T0;
        float alpha = amVar.getAlpha();
        if (this.S5.g4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        amVar.setAlpha(f * alpha);
        amVar.h(canvas, null);
        amVar.setAlpha(alpha);
        canvas.restore();
        Paint b2 = b2("paintChatTimeBackground");
        int alpha2 = b2.getAlpha();
        b2.setAlpha((int) (alpha2 * this.n4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, b2);
        b2.setAlpha(alpha2);
    }

    public final boolean j2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.j2():boolean");
    }

    public final void j3(boolean z, boolean z2) {
        f97 f97Var;
        f97 f97Var2;
        k97 k97Var;
        if (!z2 || (k97Var = this.S5) == null || !k97Var.a0) {
            if (z) {
                this.q3 = null;
                CheckBoxBase checkBoxBase = this.l1;
                nvb nvbVar = this.fc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, nvbVar, this);
                    this.l1 = checkBoxBase2;
                    if (this.N0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.F != nvbVar) {
                    checkBoxBase.F = nvbVar;
                    checkBoxBase.b();
                }
            }
            if (z && (((f97Var = this.K) != null && f97Var.d.size() > 1) || ((f97Var2 = this.U5) != null && f97Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase3 = this.k1;
                nvb nvbVar2 = this.fc;
                if (checkBoxBase3 == null) {
                    CheckBoxBase checkBoxBase4 = new CheckBoxBase(21, nvbVar2, this);
                    this.k1 = checkBoxBase4;
                    if (!checkBoxBase4.y) {
                        checkBoxBase4.y = true;
                        checkBoxBase4.b();
                    }
                    if (this.N0) {
                        this.k1.l = true;
                    }
                } else if (checkBoxBase3.F != nvbVar2) {
                    checkBoxBase3.F = nvbVar2;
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
    public final boolean k() {
        return this.Oa;
    }

    public final boolean k0(MotionEvent motionEvent) {
        yc2 yc2Var;
        kg0 kg0Var;
        if (this.K4 && ((!this.Ob || getVideoTranscriptionProgress() > 0.0f || this.S2) && (yc2Var = this.L4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float O1 = O1(motionEvent);
            if (action != 1 && action != 3) {
                if (yc2Var.v.contains((int) x, (int) O1)) {
                    if (action == 0) {
                        yc2Var.A = true;
                    }
                    if (yc2Var.A && (kg0Var = yc2Var.q) != null) {
                        kg0Var.setHotspot(x, O1);
                        yc2Var.q.setState(mac.O);
                        yc2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (yc2Var.A && action == 1) {
                yc2Var.t();
                return true;
            } else {
                yc2Var.A = false;
            }
        }
        return false;
    }

    public boolean k1(Canvas canvas) {
        ym m;
        int i;
        boolean z;
        k97 k97Var = this.S5;
        am amVar = this.T0;
        if (k97Var != null && k97Var.E3() && (m = amVar.m()) != null && (i = m.d[4]) > 0) {
            float l = 1.0f - Utilities.l(((i - 90) - m.o()) / 500.0f);
            if (l > 0.0f) {
                if (l < 1.0f) {
                    z = amVar.h(canvas, null);
                } else {
                    z = true;
                }
                amVar.U0 = true;
                float alpha = amVar.getAlpha();
                amVar.setAlpha(l * alpha);
                amVar.h(canvas, null);
                amVar.setAlpha(alpha);
                amVar.U0 = false;
                return z;
            }
        }
        return amVar.h(canvas, null);
    }

    public final boolean k2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.k2():boolean");
    }

    public final void k3(boolean z, boolean z2) {
        this.F6 = z;
        this.y6 = z2;
        V3();
        if (this.E4) {
            this.G4.o = y2();
        } else {
            this.F4.p = y2();
        }
        invalidate();
    }

    @Override
    public final boolean l() {
        f97 f97Var = this.K;
        if (f97Var != null && f97Var.i) {
            c97 c97Var = this.L;
            if (c97Var != null && (c97Var.l & 8) != 0) {
                return this.F;
            }
            return true;
        }
        return this.F;
    }

    public final boolean l0() {
        k97 k97Var = this.S5;
        if (k97Var != null && k97Var.D == 17) {
            TLRPC.MessageMedia o1 = k97.o1(k97Var.k);
            if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) o1).results.has_unread_votes;
            }
        }
        return false;
    }

    public final void l1(Canvas canvas) {
        if (this.D8 && this.C8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                m1(canvas);
            } catch (Throwable th) {
                if4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.D8 = false;
                long j = this.S5.F0().id;
                pl8.b.remove(Long.valueOf(j));
                pl8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.hb != null) {
                    ul.e3(new ad2(this, (byte) 7));
                }
            }
        }
    }

    public final boolean l2() {
        k97 k97Var = this.S5;
        if (k97Var != null && k97Var.P5()) {
            c97 c97Var = this.L;
            if (c97Var != null) {
                int i = c97Var.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return false;
                }
            }
            this.N.getClass();
            return true;
        }
        return false;
    }

    public final void l3(boolean z, boolean z2, boolean z3) {
        k97 k97Var;
        if (z || !z3 || (k97Var = this.S5) == null || !k97Var.a0) {
            CheckBoxBase checkBoxBase = this.l1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.k1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            b87 b87Var = this.ib;
            float f = 0.0f;
            if (b87Var.e == z2) {
                if (b87Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    b87Var.d = f;
                    b87Var.f = false;
                    return;
                }
                return;
            }
            b87Var.e = z2;
            b87Var.f = z3;
            if (z3) {
                b87Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                b87Var.d = f;
            }
            b87Var.a();
            qd2 qd2Var = b87Var.m;
            if (qd2Var != null) {
                qd2Var.invalidate();
                if (qd2Var.getParent() != null) {
                    ((ViewGroup) qd2Var.getParent()).invalidate();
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
        if (j == j2 && ((this.L != null || ((message = this.S5.k) != null && message.paid_message_stars > 0)) && vea.B(this.c6).I(this.S5.f1()) && ((i = this.Q3) == 1 || (i == 4 && this.L1 == 5)))) {
            this.R0 = true;
            getIconForCurrentState();
            radialProgress2.setIcon(6, false, true);
        }
        long j3 = this.z1;
        if (j3 > 0 && Math.abs(j3 - j2) > 1048576) {
            this.z1 = j2;
        }
        y0(j, j2);
    }

    public final boolean m0(float f, int i) {
        xb9 xb9Var = this.N;
        if (!xb9Var.H) {
            return false;
        }
        float y = getY() + xb9Var.c;
        if (y <= f || (y + xb9Var.m) - ul.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void m1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.m1(android.graphics.Canvas):void");
    }

    public final boolean m2() {
        int selectionOverlayColor = getSelectionOverlayColor();
        if (selectionOverlayColor != 0 && selectionOverlayColor != -65536) {
            return true;
        }
        return false;
    }

    public final boolean m3(boolean z) {
        ah7 ah7Var;
        qd2 qd2Var;
        if (this.S5.U2()) {
            Drawable t = this.T0.t();
            if (t instanceof c99) {
                final c99 c99Var = (c99) t;
                String C0 = this.S5.C0();
                TLRPC.TL_messages_stickerSet o0 = yw6.d0(this.c6).o0(C0);
                if (o0 == null) {
                    yw6.d0(this.c6).e1(C0, true, true);
                    return false;
                }
                int D0 = this.S5.D0();
                if ("🎰".equals(this.S5.C0())) {
                    if (D0 >= 0 && D0 <= 64) {
                        yua yuaVar = (yua) c99Var;
                        if (yuaVar.V0 == null && !yuaVar.W0) {
                            int i = D0 - 1;
                            int T = yua.T(i & 3);
                            int T2 = yua.T((i >> 2) & 3);
                            int T3 = yua.T(i >> 4);
                            if (T == 4 && T2 == 4 && T3 == 4) {
                                T = 5;
                                T3 = 5;
                                T2 = 5;
                            }
                            yuaVar.c1 = T;
                            yuaVar.d1 = T2;
                            yuaVar.e1 = T3;
                            k97 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            yuaVar.W0 = true;
                            qd2Var = this;
                            Utilities.e.b(new p65(yuaVar, o0, i2, messageObject, qd2Var, z, (byte) 5));
                        } else {
                            qd2Var = this;
                        }
                        if (qd2Var.S5.O3()) {
                            c99Var.O(Integer.MAX_VALUE, qd2Var.Eb);
                        }
                        qd2Var.S5.n1 = false;
                    } else {
                        qd2Var = this;
                    }
                    if (c99Var.n0 == null && !c99Var.Z0 && o0.documents.size() > 0) {
                        yua yuaVar2 = (yua) c99Var;
                        if (yuaVar2.n0 == null && !yuaVar2.Z0) {
                            yuaVar2.Z0 = true;
                            Utilities.e.b(new hc7(yuaVar2, o0, qd2Var.getMessageObject().K1, qd2Var.getMessageObject(), qd2Var, (byte) 27));
                            return true;
                        }
                    }
                } else {
                    if (c99Var.n0 == null && !c99Var.Z0 && o0.documents.size() > 0) {
                        TLRPC.Document document = o0.documents.get(0);
                        df4.H(this.c6);
                        File L = df4.L(document, null, true, true);
                        if (c99Var.n0 == null && !c99Var.Z0) {
                            final String x2 = ul.x2(L, 0);
                            if (TextUtils.isEmpty(x2)) {
                                ss3.q(this.c6).a(df4.s(null, document), this.S5, this);
                                df4.H(this.c6).Z(document, o0, 1, 1);
                            } else {
                                c99Var.Z0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final c99 c99Var2 = c99Var;
                                                String str = x2;
                                                if (c99Var2.X0) {
                                                    ul.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            c99 c99Var3 = c99Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    c99Var3.Z0 = false;
                                                                    if (!c99Var3.W0 && c99Var3.X0) {
                                                                        c99Var3.y(true);
                                                                        return;
                                                                    }
                                                                    c99Var3.g();
                                                                    c99Var3.E();
                                                                    c99Var3.t();
                                                                    return;
                                                                default:
                                                                    c99Var3.W0 = false;
                                                                    if (!c99Var3.Z0 && c99Var3.X0) {
                                                                        c99Var3.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                c99Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (c99Var2.V0 != null) {
                                                    i3 = c99Var2.V0.a[0];
                                                }
                                                if (c99Var2.V0 != null) {
                                                    int i4 = c99Var2.V0.a[1];
                                                }
                                                ul.e3(new ej7(c99Var2, i3, (byte) 15));
                                                return;
                                            default:
                                                final c99 c99Var3 = c99Var;
                                                c99Var3.n0 = RLottieNative.b(x2, c99Var3.e, null, null);
                                                ul.e3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        c99 c99Var32 = c99Var3;
                                                        switch (b) {
                                                            case 0:
                                                                c99Var32.Z0 = false;
                                                                if (!c99Var32.W0 && c99Var32.X0) {
                                                                    c99Var32.y(true);
                                                                    return;
                                                                }
                                                                c99Var32.g();
                                                                c99Var32.E();
                                                                c99Var32.t();
                                                                return;
                                                            default:
                                                                c99Var32.W0 = false;
                                                                if (!c99Var32.Z0 && c99Var32.X0) {
                                                                    c99Var32.y(true);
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
                        ss3.q(this.c6).v(this);
                    }
                    if (D0 >= 0 && D0 < o0.documents.size()) {
                        if (!z && this.S5.O3() && (ah7Var = (ah7) qh7.s1(this.c6).D3.get(C0)) != null && ah7Var.b == D0) {
                            c99Var.O(ah7Var.a, this.Eb);
                        }
                        TLRPC.Document document2 = o0.documents.get(Math.max(D0, 0));
                        df4.H(this.c6);
                        File L2 = df4.L(document2, null, true, true);
                        if (c99Var.V0 == null && !c99Var.W0) {
                            final String x22 = ul.x2(L2, 0);
                            if (TextUtils.isEmpty(x22)) {
                                ss3.q(this.c6).a(df4.s(null, document2), this.S5, this);
                                df4.H(this.c6).Z(document2, o0, 1, 1);
                                this.S5.n1 = false;
                            } else {
                                if (z && c99Var.R == null && c99Var.S == null && c99Var.Q == null) {
                                    c99Var.K = (byte) 2;
                                    c99Var.Y0 = true;
                                }
                                c99Var.W0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final c99 c99Var2 = c99Var;
                                                String str = x22;
                                                if (c99Var2.X0) {
                                                    ul.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            c99 c99Var32 = c99Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    c99Var32.Z0 = false;
                                                                    if (!c99Var32.W0 && c99Var32.X0) {
                                                                        c99Var32.y(true);
                                                                        return;
                                                                    }
                                                                    c99Var32.g();
                                                                    c99Var32.E();
                                                                    c99Var32.t();
                                                                    return;
                                                                default:
                                                                    c99Var32.W0 = false;
                                                                    if (!c99Var32.Z0 && c99Var32.X0) {
                                                                        c99Var32.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                c99Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (c99Var2.V0 != null) {
                                                    i3 = c99Var2.V0.a[0];
                                                }
                                                if (c99Var2.V0 != null) {
                                                    int i4 = c99Var2.V0.a[1];
                                                }
                                                ul.e3(new ej7(c99Var2, i3, (byte) 15));
                                                return;
                                            default:
                                                final c99 c99Var3 = c99Var;
                                                c99Var3.n0 = RLottieNative.b(x22, c99Var3.e, null, null);
                                                ul.e3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        c99 c99Var32 = c99Var3;
                                                        switch (b) {
                                                            case 0:
                                                                c99Var32.Z0 = false;
                                                                if (!c99Var32.W0 && c99Var32.X0) {
                                                                    c99Var32.y(true);
                                                                    return;
                                                                }
                                                                c99Var32.g();
                                                                c99Var32.E();
                                                                c99Var32.t();
                                                                return;
                                                            default:
                                                                c99Var32.W0 = false;
                                                                if (!c99Var32.Z0 && c99Var32.X0) {
                                                                    c99Var32.y(true);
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
                        ss3.q(this.c6).v(this);
                        this.S5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean n0() {
        ug4 ug4Var;
        df4 H = df4.H(this.c6);
        String filename = getFilename();
        if (filename == null || (ug4Var = (ug4) H.h.get(filename)) == null || !ug4Var.T) {
            return false;
        }
        ug4Var.T = false;
        return true;
    }

    public final void n1(Canvas canvas, int i) {
        int i2;
        i97 i97Var;
        k97 k97Var;
        kd2 kd2Var = this.hb;
        int i3 = 0;
        if (kd2Var != null) {
            if (!kd2Var.n1(this, 1)) {
                this.C4 = null;
                ArrayList arrayList = this.B4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.B4.size(); i4++) {
                        nd2 nd2Var = (nd2) this.B4.get(i4);
                        if (!nd2Var.a.d()) {
                            nd2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle Z = this.hb.Z(this);
                if (Z != this.C4) {
                    this.C4 = Z;
                    lf6 lf6Var = this.A4;
                    if (lf6Var != null) {
                        lf6Var.a();
                        this.A4 = null;
                    }
                    lf6 lf6Var2 = new lf6();
                    this.A4 = lf6Var2;
                    lf6Var2.D = true;
                    ta6 ta6Var = new ta6(true);
                    this.A4.l(ta6Var);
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
                    if (this.C4 != null && !G1(obj, ta6Var, this.o2, -2) && (((i97Var = this.o3) == null || !H1(obj, ta6Var, i97Var.f)) && (k97Var = this.S5) != null)) {
                        H1(obj, ta6Var, k97Var.B2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.B4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            k97 k97Var2 = this.S5;
            if (k97Var2 != null && k97Var2.P3()) {
                i2 = svb.Dc;
            } else {
                i2 = svb.Ce;
            }
            int w0 = svb.w0(i2, this.fc);
            while (i3 < this.B4.size()) {
                nd2 nd2Var2 = (nd2) this.B4.get(i3);
                if (nd2Var2.b == i) {
                    lf6 lf6Var3 = nd2Var2.a;
                    lf6Var3.g(svb.r1(0.85f, w0), svb.r1(2.0f, w0), svb.r1(3.5f, w0), svb.r1(6.0f, w0));
                    lf6Var3.draw(canvas);
                    invalidate();
                    if (lf6Var3.c()) {
                        this.B4.remove(i3);
                        i3--;
                    }
                }
                i3++;
            }
        }
    }

    public final boolean n2() {
        ArrayList arrayList;
        i97 i97Var = this.o3;
        if (i97Var != null && (arrayList = i97Var.f) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((h97) obj).y.isEmpty()) {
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
                if (!((h97) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void n3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            nn7 nn7Var = this.Oc;
            xd2 xd2Var = this.xb;
            if (nn7Var != null && nn7Var.h) {
                this.Wc = 0.0f;
            } else {
                float f = i2 + i4 + xd2Var.j0;
                this.Wc = f - ((int) f);
            }
            drawable.setBounds((int) (i + xd2Var.h0), (int) (i2 + xd2Var.k0), (int) (i + i3 + xd2Var.i0), (int) (i2 + i4 + xd2Var.j0));
            if (drawable == this.N6) {
                this.K8.set(drawable.getBounds());
            }
        }
    }

    @Override
    public final void o() {
        invalidate();
    }

    public final void o0(Bitmap bitmap, boolean z) {
        boolean L4 = k97.L4(this.S5.k);
        am amVar = this.T0;
        if (L4) {
            if (MediaController.z().H(this.S5)) {
                amVar.u0 = false;
                amVar.x0();
                return;
            }
            amVar.u0 = true;
            amVar.w0(false);
            return;
        }
        if (z) {
            k97 k97Var = MediaController.z().v0;
            if (k97Var != null && k97Var.h4()) {
                z = false;
            } else {
                z = true;
            }
        }
        amVar.u0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            amVar.Z = null;
            amVar.b0 = null;
            amVar.c0 = null;
            amVar.d0 = null;
            amVar.a1.setShader(null);
            amVar.u0(bitmapDrawable);
            amVar.n1 = true;
            amVar.i1 = 0.0f;
            amVar.y0(amVar.n0);
        }
        if (z) {
            amVar.w0(false);
        } else {
            amVar.x0();
        }
    }

    public final void o1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.o1(android.graphics.Canvas):void");
    }

    public final void o2(int i, int i2, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int i3 = i2 - i;
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                break;
            }
            h97 h97Var = (h97) arrayList.get(i4);
            if (i >= h97Var.n && i < h97Var.r) {
                this.z0 = i4;
                g3();
                try {
                    ta6 a3 = a3();
                    a3.c = true;
                    a3.d(h97Var.e, i, 0.0f);
                    h97Var.e.getSelectionPath(i, i2, a3);
                    a3.a();
                    float f = h97Var.w + h97Var.h;
                    if (i2 >= h97Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            h97 h97Var2 = (h97) arrayList.get(i5);
                            int i6 = h97Var2.r - h97Var2.n;
                            ta6 a32 = a3();
                            a32.c = true;
                            float f2 = f + h97Var2.f;
                            a32.d(h97Var2.e, 0, f2);
                            f = f2 + h97Var2.w + h97Var2.h;
                            h97Var2.e.getSelectionPath(0, i2 - h97Var2.n, a32);
                            a32.a();
                            if (i2 < (h97Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.A0) {
                        this.A6 = true;
                        this.B6 = 2500;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
                invalidate();
            } else {
                i4++;
            }
        }
        this.l3 = -1;
        this.m3 = -1;
    }

    public final void o3() {
        this.A6 = true;
        this.B6 = 1000;
        this.D6 = System.currentTimeMillis();
        invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        qd2 qd2Var;
        float f;
        Integer num;
        float f2;
        go8 go8Var;
        go8 go8Var2;
        ld0 ld0Var;
        super.onAttachedToWindow();
        zfa zfaVar = this.Lc;
        if (zfaVar != null) {
            zfaVar.a();
            this.Lc = null;
        }
        zfa zfaVar2 = new zfa(yt7.f(this.c6), this);
        zfaVar2.b(yt7.G0);
        zfaVar2.e(yt7.o1);
        zfaVar2.e(yt7.n1);
        zfaVar2.e(yt7.n4);
        zfaVar2.e(yt7.Z2);
        this.Lc = zfaVar2;
        k97 k97Var = this.S5;
        if (k97Var != null) {
            k97Var.k1 = false;
            gs9 gs9Var = k97Var.y2;
            if (gs9Var != null) {
                gs9Var.b(this);
            }
        }
        gs9 gs9Var2 = this.xb.M0;
        if (gs9Var2 != null) {
            gs9Var2.b(this);
        }
        vd2 vd2Var = this.k3;
        if (vd2Var != null && (ld0Var = vd2Var.b) != null) {
            ld0Var.e();
        }
        wd2 wd2Var = this.w2;
        if (wd2Var != null && (go8Var2 = wd2Var.m) != null) {
            go8Var2.a();
        }
        wd2 wd2Var2 = this.w2;
        if (wd2Var2 != null && (go8Var = wd2Var2.n) != null) {
            go8Var.a();
        }
        ArrayList arrayList = this.S4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pd2) obj).a();
        }
        k97 k97Var2 = this.T5;
        if (k97Var2 != null) {
            k97Var2.k1 = false;
            qd2Var = this;
            qd2Var.v3(k97Var2, this.U5, this.W5, this.V5, this.X5, this.Y5);
            qd2Var.T5 = null;
            qd2Var.U5 = null;
        } else {
            qd2Var = this;
        }
        CheckBoxBase checkBoxBase = qd2Var.l1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = qd2Var.k1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        w5c w5cVar = qd2Var.e0;
        if (w5cVar != null) {
            w5cVar.a();
        }
        CheckBoxBase checkBoxBase3 = qd2Var.R7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (qd2Var.h7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = qd2Var.h7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        qd2Var.N0 = true;
        float f3 = 0.0f;
        qd2Var.yd = 0.0f;
        qd2Var.xd = 0.0f;
        qd2Var.q1 = 0;
        qd2Var.b4();
        ImageReceiver imageReceiver = qd2Var.C7;
        imageReceiver.p0((View) qd2Var.getParent());
        imageReceiver.I();
        ld2 ld2Var = qd2Var.vc;
        if (ld2Var != null) {
            ld2Var.b.I();
        }
        ld2 ld2Var2 = qd2Var.wc;
        if (ld2Var2 != null) {
            ld2Var2.b.I();
        }
        qd2Var.Q();
        k97 k97Var3 = qd2Var.S5;
        if (k97Var3 != null) {
            qd2Var.setAvatar(k97Var3);
        }
        byte b = qd2Var.L1;
        if (b == 4 && qd2Var.J5) {
            boolean H = MediaController.z().H(qd2Var.S5);
            qd2Var.E1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            qd2Var.G1 = f2;
            qd2Var.F1 = (byte) 0;
        } else {
            qd2Var.E1 = false;
            qd2Var.G1 = 0.0f;
            if ((b == 4 || b == 2) && qd2Var.A1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            qd2Var.D1 = f;
        }
        if (qd2Var.getDelegate() != null && qd2Var.getDelegate().k2() != null) {
            utb k2 = qd2Var.getDelegate().k2();
            k2.getClass();
            if (qd2Var.getMessageObject() != null && qd2Var.getMessageObject().f1() == k2.w) {
                k2.W = qd2Var;
            }
        }
        if (qd2Var.L1 == 5) {
            boolean H2 = MediaController.z().H(qd2Var.S5);
            zc2 E1 = qd2Var.E1();
            if (H2) {
                f3 = 1.0f;
            }
            E1.h = f3;
        }
        xb9 xb9Var = qd2Var.N;
        ArrayList arrayList2 = xb9Var.s;
        xb9Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((ub9) arrayList2.get(i3)).a();
        }
        k54 k54Var = qd2Var.Cb;
        if (k54Var != null) {
            k54Var.a();
        }
        ph5 ph5Var = qd2Var.Z5;
        if (ph5Var != null) {
            ArrayList arrayList3 = ph5Var.c;
            if (!ph5Var.C) {
                ph5Var.C = true;
                zwa zwaVar = ph5Var.l;
                if (zwaVar != null) {
                    zwaVar.b(ph5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    oh5 oh5Var = (oh5) arrayList3.get(i4);
                    if (!oh5Var.O) {
                        oh5Var.O = true;
                        oh5Var.f.I();
                    }
                }
            }
        }
        qd2Var.S3();
        k97 k97Var4 = qd2Var.S5;
        if (k97Var4 != null && k97Var4.D == 20 && qd2Var.ma != null) {
            qd2Var.invalidate();
        }
        hm hmVar = qd2Var.Fa;
        if (hmVar != null) {
            hmVar.a();
        }
        hm hmVar2 = qd2Var.Ga;
        if (hmVar2 != null) {
            hmVar2.a();
        }
        zwa zwaVar2 = qd2Var.fa;
        if (zwaVar2 != null) {
            if (zwaVar2.i) {
                zwa W2 = qd2Var.W2();
                qd2Var.fa = W2;
                Integer num2 = qd2Var.ga;
                if (num2 != null) {
                    W2.k.put(qd2Var, num2);
                }
            } else {
                zwaVar2.a(qd2Var);
            }
        } else {
            k97 k97Var5 = qd2Var.S5;
            if (k97Var5 != null && k97Var5.u2()) {
                zwa W22 = qd2Var.W2();
                qd2Var.fa = W22;
                if (W22 != null && (num = qd2Var.ga) != null) {
                    W22.k.put(qd2Var, num);
                }
            }
        }
        tk1 tk1Var = qd2Var.s;
        if (tk1Var != null) {
            ArrayList arrayList4 = tk1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((sk1) arrayList4.get(i5)).a();
            }
        }
        ibb ibbVar = qd2Var.e1;
        if (ibbVar != null) {
            for (int i6 = 0; i6 < ibbVar.b; i6++) {
                ibbVar.c[i6].b(qd2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ud2 ud2Var;
        ld0 ld0Var;
        d03 d03Var;
        go8 go8Var;
        go8 go8Var2;
        super.onDetachedFromWindow();
        zfa zfaVar = this.Lc;
        if (zfaVar != null) {
            zfaVar.a();
            this.Lc = null;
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
        wd2 wd2Var = this.w2;
        if (wd2Var != null && (go8Var2 = wd2Var.m) != null) {
            go8Var2.b.K();
            go8Var2.y.f();
        }
        wd2 wd2Var2 = this.w2;
        if (wd2Var2 != null && (go8Var = wd2Var2.n) != null) {
            go8Var.b.K();
            go8Var.y.f();
        }
        wd2 wd2Var3 = this.w2;
        if (wd2Var3 != null && (d03Var = wd2Var3.j) != null) {
            d03Var.b();
            this.w2.j = null;
        }
        gs9 gs9Var = this.S5.y2;
        if (gs9Var != null) {
            gs9Var.f(this);
        }
        xd2 xd2Var = this.xb;
        gs9 gs9Var2 = xd2Var.M0;
        if (gs9Var2 != null) {
            gs9Var2.f(this);
        }
        ArrayList arrayList = this.S4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pd2) obj).b();
        }
        vd2 vd2Var = this.k3;
        if (vd2Var != null && (ld0Var = vd2Var.b) != null) {
            ld0Var.f();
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
        ph5 ph5Var = this.Z5;
        if (ph5Var != null) {
            ph5Var.f();
        }
        this.C7.K();
        ld2 ld2Var = this.vc;
        if (ld2Var != null) {
            ld2Var.b.K();
        }
        ld2 ld2Var2 = this.wc;
        if (ld2Var2 != null) {
            ld2Var2.b.K();
        }
        w5c w5cVar = this.e0;
        if (w5cVar != null) {
            w5cVar.b();
        }
        Q();
        if (this.I3 && (ud2Var = this.s0) != null && ud2Var.d != null && ud2Var.e != null) {
            rr5 z = rr5.z();
            String str = this.s0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.I3 = false;
        }
        ibb ibbVar = this.e1;
        if (ibbVar != null) {
            ibbVar.a(this);
        }
        ss3.q(this.c6).v(this);
        if (getDelegate() != null && getDelegate().k2() != null) {
            utb k2 = getDelegate().k2();
            k2.getClass();
            if (getMessageObject() != null && getMessageObject().f1() == k2.w) {
                k2.W = null;
            }
        }
        xd2Var.w0 = false;
        if (MediaController.z().H(this.S5)) {
            r50 r50Var = svb.d5;
            if (r50Var == null) {
                r50Var = new r50();
                svb.d5 = r50Var;
            }
            r50Var.i = null;
        }
        ValueAnimator valueAnimator = this.Jb;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Jb.cancel();
        }
        this.N.p();
        this.Ib = false;
        k54 k54Var = this.Cb;
        if (k54Var != null) {
            k54Var.g();
        }
        hm hmVar = this.Fa;
        if (hmVar != null) {
            hmVar.b();
        }
        hm hmVar2 = this.Ga;
        if (hmVar2 != null) {
            hmVar2.b();
        }
        zwa zwaVar = this.fa;
        if (zwaVar != null) {
            zwaVar.b(this);
        }
        tk1 tk1Var = this.s;
        if (tk1Var != null) {
            ArrayList arrayList2 = tk1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                sk1 sk1Var = (sk1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = sk1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].K();
                        i4++;
                    }
                }
            }
        }
        dj2.d().g(this.Qc);
    }

    @Override
    public void onDraw(Canvas canvas) {
        c1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        nt9 d4 = d4();
        int i = 0;
        if (d4 != null && motionEvent.isFromSource(8194)) {
            float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.h0 + this.t0;
            motionEvent.offsetLocation(-this.n0, -topicSeparatorTopPadding);
            Rect rect = d4.b;
            if (d4.g0 != null && d4.h0) {
                motionEvent.offsetLocation((-rect.left) + d4.m0, -rect.top);
                try {
                    if (motionEvent.getX() >= 0.0f && motionEvent.getX() < d4.v0() && motionEvent.getY() >= 0.0f && motionEvent.getY() < d4.l0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    d4.g0.m(motionEvent, z);
                } finally {
                    motionEvent.offsetLocation(rect.left - d4.m0, rect.top);
                }
            }
            motionEvent.offsetLocation(this.n0, topicSeparatorTopPadding);
        }
        int x = (int) motionEvent.getX();
        int O1 = (int) O1(motionEvent);
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            while (true) {
                SparseArray sparseArray = this.Mb;
                if (i >= sparseArray.size()) {
                    break;
                } else if (((Rect) sparseArray.valueAt(i)).contains(x, O1)) {
                    int keyAt = sparseArray.keyAt(i);
                    if (keyAt != this.ac) {
                        this.ac = keyAt;
                        i3(keyAt, 32768, null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        qd2 qd2Var;
        int i3;
        k97 k97Var = this.S5;
        boolean z = true;
        if (k97Var != null && (k97Var.I() || this.X3 != ul.q.y)) {
            this.B0 = true;
            k97 k97Var2 = this.S5;
            this.S5 = null;
            qd2Var = this;
            qd2Var.w3(k97Var2, this.K, this.F, this.E, this.G, false);
            qd2Var.B0 = false;
        } else {
            qd2Var = this;
        }
        qd2Var.Z3();
        int i4 = qd2Var.V + qd2Var.f0 + qd2Var.h0 + qd2Var.u0 + qd2Var.w0 + qd2Var.d0;
        pw1 draftMessageMeasureController = qd2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null && draftMessageMeasureController.a(qd2Var.S5)) {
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
        qd2Var.Tc = Math.max(0, i3 - i4);
        qd2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.M6) {
            k97 k97Var = this.S5;
            if (k97Var != null && (charSequence2 = k97Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.S5.v);
                return;
            }
            k97 k97Var2 = this.S5;
            if (k97Var2 != null && (charSequence = k97Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.S5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean p() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.p():boolean");
    }

    public void p1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Nb;
        float f2 = 1.0f;
        xb9 xb9Var = this.N;
        if (z2) {
            xb9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.X4 && l2()) {
            if (xb9Var.a > 0.0f) {
                z();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = ul.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (xb9Var.a > 0.0f ? 1 : (xb9Var.a == 0.0f ? 0 : -1));
            xd2 xd2Var = this.xb;
            if (i <= 0 && xd2Var.x0 && this.L == null && !this.Nb) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + xd2Var.j0);
                xb9Var.A = 0.0f;
                xb9Var.B = false;
                if (xd2Var.h) {
                    f2 = xd2Var.L1;
                }
                xb9Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                xb9Var.A = 0.0f;
                xb9Var.B = false;
                if (xd2Var.h) {
                    f2 = xd2Var.L1;
                }
                xb9Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final void p3(byte[] bArr) {
        k97 k97Var = this.T5;
        if (k97Var == null) {
            k97Var = this.S5;
        }
        if (k97Var == null) {
            this.q3 = null;
            return;
        }
        o89 o89Var = this.q3;
        if (o89Var == null || !o89Var.f || !Arrays.equals(o89Var.g, bArr)) {
            this.q3 = new o89(this, k97Var.f1(), bArr);
        }
        this.A0 = true;
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        qd2 qd2Var;
        ArrayList arrayList;
        kd2 kd2Var = this.hb;
        int i2 = 0;
        if (kd2Var != null && kd2Var.h2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                D0(false);
                return true;
            } else if (this.S5.D == 16) {
                this.hb.Z1(this, this.U3, this.V3);
                return true;
            } else {
                C0();
                return true;
            }
        }
        if (i == 2131296267) {
            E0();
        } else if (i == 2131296264) {
            kd2 kd2Var2 = this.hb;
            if (kd2Var2 != null) {
                if (this.S5.D == 16) {
                    kd2Var2.u(this, 0.0f, 0.0f);
                } else {
                    kd2Var2.Z1(this, this.U3, this.V3);
                }
            }
        } else {
            if (i == 2131296265) {
                kd2 kd2Var3 = this.hb;
                if (kd2Var3 != null) {
                    TLRPC.Chat chat = this.Ja;
                    if (chat != null) {
                        qd2Var = this;
                        kd2Var3.S1(qd2Var, chat, this.S5.k.fwd_from.channel_post, this.g1, this.h1, false);
                    } else {
                        qd2Var = this;
                        TLRPC.User user = qd2Var.Ha;
                        if (user != null) {
                            kd2Var3.V(qd2Var, user, qd2Var.g1, qd2Var.h1);
                        } else if (qd2Var.Ka != null) {
                            kd2Var3.O0(qd2Var);
                        }
                    }
                }
            } else {
                qd2Var = this;
                if (i == 2131296270) {
                    kd2 kd2Var4 = qd2Var.hb;
                    if (kd2Var4 != null) {
                        kd2Var4.G(qd2Var);
                    }
                } else if (i == 2131296263 && qd2Var.hb != null && (arrayList = qd2Var.S5.B2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        h97 h97Var = (h97) obj;
                        if (h97Var.O) {
                            qd2Var.hb.p1(h97Var);
                            break;
                        }
                    }
                }
            }
            if ((!k97.R4(qd2Var.S5.k) || qd2Var.S5.h4() || (qd2Var.S5.J3() && MediaController.z().H(qd2Var.S5))) && qd2Var.H4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        qd2Var = this;
        if (!k97.R4(qd2Var.S5.k)) {
        }
        return true;
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            invalidate();
            q2();
        }
    }

    public final int q0(k97 k97Var, f97 f97Var, boolean z) {
        f97 f97Var2 = f97Var;
        am amVar = this.T0;
        amVar.p0 = true;
        ImageReceiver imageReceiver = this.C7;
        imageReceiver.p0 = true;
        ImageReceiver imageReceiver2 = this.V7;
        imageReceiver2.p0 = true;
        ImageReceiver imageReceiver3 = this.H7;
        imageReceiver3.p0 = true;
        int i = 0;
        if (f97Var2 != null) {
            ArrayList arrayList = f97Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != f97Var2.f.size()) {
                    f97Var2.a();
                }
                this.vd = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    k97 k97Var2 = (k97) arrayList.get(i);
                    c97 d = f97Var2.d(k97Var2);
                    if (d != null && (d.l & 1) != 0) {
                        v3(k97Var2, f97Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.r3)) {
                            Q3();
                            this.vd = (int) (i2 + this.v3);
                            this.wd = this.o3;
                        }
                        i2 = this.u0 + this.w0 + i2;
                    }
                    i++;
                    f97Var2 = f97Var;
                }
                return i2;
            }
        }
        v3(k97Var, f97Var, false, false, false, false);
        amVar.p0 = false;
        imageReceiver.p0 = false;
        imageReceiver2.p0 = false;
        imageReceiver3.p0 = false;
        Q3();
        return this.u0 + this.w0;
    }

    public final boolean q1(Canvas canvas) {
        boolean z = this.Nb;
        float f = 1.0f;
        xb9 xb9Var = this.N;
        if (z) {
            xb9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.X4 || !l2()) {
            return false;
        }
        if (xb9Var.a > 0.0f) {
            z();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (xb9Var.a > 0.0f ? 1 : (xb9Var.a == 0.0f ? 0 : -1));
        xd2 xd2Var = this.xb;
        if (i <= 0 && xd2Var.x0 && this.L == null && !this.Nb) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + xd2Var.j0);
            if (xd2Var.h) {
                f = xd2Var.L1;
            }
            xb9Var.e(canvas, f);
            canvas.restore();
        } else {
            if (xd2Var.h) {
                f = xd2Var.L1;
            }
            xb9Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final void q2() {
        kd2 kd2Var = this.hb;
        if (kd2Var != null && kd2Var.f()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void q3(CharacterStyle characterStyle) {
        int i;
        int i2;
        int i3;
        int i4;
        k97 k97Var = this.T5;
        if (k97Var == null) {
            k97Var = this.S5;
        }
        this.A0 = false;
        ArrayList arrayList = this.z4;
        if (k97Var != null && k97Var.k.message != null && characterStyle != null) {
            if (this.o3 != null && !TextUtils.isEmpty(k97Var.z)) {
                CharSequence charSequence = k97Var.z;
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
                            h97 h97Var = (h97) this.o3.f.get(i6);
                            if (i4 >= h97Var.n && i4 < h97Var.r) {
                                this.z0 = i6;
                                this.A0 = false;
                                g3();
                                try {
                                    ta6 a3 = a3();
                                    a3.d(h97Var.e, i4, 0.0f);
                                    h97Var.e.getSelectionPath(i4, i3, a3);
                                    if (i3 >= h97Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.o3.f.size(); i7++) {
                                            h97 h97Var2 = (h97) this.o3.f.get(i7);
                                            int i8 = h97Var2.r - h97Var2.n;
                                            ta6 a32 = a3();
                                            a32.d(h97Var2.e, 0, h97Var2.w);
                                            h97Var2.e.getSelectionPath(0, i3 - h97Var2.n, a32);
                                            if (i3 < (h97Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    if4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = k97Var.v;
            if ((charSequence2 instanceof Spanned) && k97Var.B2 != null) {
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
                    for (int i10 = 0; i10 < k97Var.B2.size(); i10++) {
                        h97 h97Var3 = (h97) k97Var.B2.get(i10);
                        if (i2 >= h97Var3.n && i2 < h97Var3.r) {
                            this.z0 = i10;
                            this.A0 = false;
                            g3();
                            try {
                                ta6 a33 = a3();
                                a33.d(h97Var3.e, i2, 0.0f);
                                h97Var3.e.getSelectionPath(i2, i, a33);
                                if (i >= h97Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < k97Var.B2.size(); i11++) {
                                        h97 h97Var4 = (h97) k97Var.B2.get(i11);
                                        int i12 = h97Var4.r - h97Var4.n;
                                        ta6 a34 = a3();
                                        a34.d(h97Var4.e, 0, h97Var4.w);
                                        h97Var4.e.getSelectionPath(0, i - h97Var4.n, a34);
                                        if (i < (h97Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                if4.g(e2, true);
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
                g3();
                invalidate();
            }
        } else if (!arrayList.isEmpty()) {
            this.z0 = -1;
            this.A0 = false;
            g3();
            invalidate();
        }
    }

    public final void r0(qd2 qd2Var) {
        if (qd2Var == null) {
            return;
        }
        qd2Var.h6 = this.h6;
        qd2Var.u6 = this.u6;
        qd2Var.j6 = this.j6;
        qd2Var.k6 = this.k6;
        qd2Var.l6 = this.l6;
        qd2Var.m6 = this.m6;
        qd2Var.n6 = this.n6;
        qd2Var.o6 = this.o6;
        qd2Var.p6 = this.p6;
        qd2Var.q6 = this.q6;
        qd2Var.r6 = this.r6;
        qd2Var.s6 = this.s6;
        qd2Var.v6 = this.v6;
        qd2Var.w6 = this.w6;
        qd2Var.x6 = this.x6;
        qd2Var.Y6 = this.Y6;
        qd2Var.Z6 = this.Z6;
        qd2Var.a7 = this.a7;
        qd2Var.b7 = this.b7;
        qd2Var.c7 = this.c7;
    }

    public final void r1(Canvas canvas, gs9 gs9Var, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (gs9Var != null && f > 0.0f && gs9Var.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.n0, this.t0);
            gs9Var.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final void r2() {
        if (this.K != null && getParent() != null) {
            ((ViewGroup) getParent()).invalidate();
        }
        invalidate();
    }

    public final void r3(int i) {
        k97 k97Var = this.T5;
        if (k97Var == null) {
            k97Var = this.S5;
        }
        if (k97Var == null) {
            this.q3 = null;
            return;
        }
        o89 o89Var = this.q3;
        if (o89Var == null || !o89Var.e || o89Var.c != (-i)) {
            this.q3 = new o89(this, k97Var.f1(), i);
        }
        this.A0 = true;
    }

    @Override
    public final void requestLayout() {
        if (this.B0) {
            return;
        }
        super.requestLayout();
    }

    public final void s0(qd2 qd2Var) {
        zwa zwaVar;
        if (qd2Var != null && (zwaVar = qd2Var.fa) != null) {
            int i = (Integer) zwaVar.k.get(qd2Var);
            if (i == null) {
                i = 0;
            }
            this.ga = i;
            zwa zwaVar2 = this.fa;
            if (zwaVar2 != null) {
                zwaVar2.k.put(this, i);
            }
        }
    }

    public final void s1(Canvas canvas) {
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
        if (this.Ob) {
            f = ul.M(4.0f);
        } else {
            f = 0.0f;
        }
        if (MediaController.z().H(this.S5) && MediaController.z().G()) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.Wb) {
            z2 = true;
        } else {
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
            f2 = ul.H.getInterpolation(this.Qb);
        } else {
            f2 = this.Qb;
        }
        xd2 xd2Var = this.xb;
        if (xd2Var.l2) {
            boolean z3 = this.Ob;
            float f17 = xd2Var.L1;
            if (!z3) {
                f17 = 1.0f - f17;
            }
            f = ul.M(4.0f) * f17;
        }
        float M = (ul.M(16.0f) * f2) + f;
        int i2 = (this.Qb > 0.0f ? 1 : (this.Qb == 0.0f ? 0 : -1));
        am amVar = this.T0;
        if (i2 > 0) {
            float f18 = amVar.N0 / 2.0f;
            ou9 ou9Var = svb.sm;
            if (ou9Var == null) {
                ou9Var = new ou9((byte) 1, false);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, qo2.o(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                ou9Var.b = radialGradient;
                Paint paint = new Paint();
                ou9Var.c = paint;
                ou9Var.d = new Matrix();
                paint.setShader(radialGradient);
                svb.sm = ou9Var;
            }
            float r = amVar.r();
            float s = amVar.s();
            float f19 = this.Qb;
            Paint paint2 = (Paint) ou9Var.c;
            f5 = 255.0f;
            Matrix matrix = (Matrix) ou9Var.d;
            f3 = 2.0f;
            f4 = 0.10666667f;
            if (((int) r) + (((int) s) << 12) + (((int) f18) << 24) != 0) {
                matrix.reset();
                float f20 = f18 / 100.0f;
                matrix.setTranslate(r, s);
                matrix.preScale(f20, f20);
                ((RadialGradient) ou9Var.b).setLocalMatrix(matrix);
            }
            paint2.setAlpha((int) (f19 * 255.0f));
            canvas.drawCircle(r, s, f18, paint2);
        } else {
            f3 = 2.0f;
            f4 = 0.10666667f;
            f5 = 255.0f;
        }
        float O = ul.O(1.5f) + amVar.L0 + M;
        float O2 = ul.O(1.5f) + amVar.M0 + M;
        float w = (amVar.w() - ul.O(1.5f)) - M;
        float x = (amVar.x() - ul.O(1.5f)) - M;
        RectF rectF = this.e4;
        rectF.set(O, O2, w, x);
        if (this.Pb == 1.0f && (this.Q1 || getVideoTranscriptionProgress() <= 0.0f)) {
            i = -1;
        } else {
            int alpha = svb.k2.getAlpha();
            Paint paint3 = svb.k2;
            float f21 = this.Pb;
            if (!this.Q1) {
                f6 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f6 = 1.0f;
            }
            paint3.setAlpha((int) (f21 * f6 * alpha));
            i = alpha;
        }
        omc omcVar = this.dc;
        if (omcVar != null && omcVar.j) {
            float f22 = amVar.L0;
            float f23 = amVar.M0;
            omcVar.setBounds((int) f22, (int) f23, (int) (f22 + amVar.N0), (int) (f23 + amVar.O0));
            this.dc.draw(canvas);
        }
        int alpha2 = svb.k2.getAlpha();
        float strokeWidth = svb.k2.getStrokeWidth();
        if (this.Pb == 1.0f) {
            f7 = this.S5.b0;
        } else {
            f7 = this.Zb;
        }
        if (f2 > 0.0f) {
            float width = rectF.width() / f3;
            svb.k2.setStrokeWidth((0.5f * strokeWidth * this.Qb) + strokeWidth);
            svb.k2.setAlpha((int) (alpha2 * this.Qb * 0.3f));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, svb.k2);
            svb.k2.setAlpha(alpha2);
            double d = ((-360.0f) * f7) + 180.0f;
            f8 = 0.0f;
            float f24 = f2;
            double d2 = width;
            this.Ub = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
            this.Vb = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            svb.m2.setColor(-1);
            Paint paint4 = svb.m2;
            float min = Math.min(1.0f, f24) * f5;
            if (!this.Q1) {
                f10 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f10 = 1.0f;
            }
            paint4.setAlpha((int) (min * f10));
            canvas.drawCircle(this.Ub, this.Vb, (ul.M(3.0f) * this.Rb) + (ul.M(5.0f) * f24) + ul.M(3.0f), svb.m2);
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
                i = svb.k2.getAlpha();
            }
            float f27 = alpha2;
            svb.k2.setAlpha((int) ((1.0f - this.Yb) * f27));
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, svb.k2);
            svb.k2.setAlpha((int) (f27 * this.Yb));
            canvas.drawArc(rectF, -90.0f, this.Xb * 360.0f, false, svb.k2);
            i = i;
        } else {
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, svb.k2);
        }
        if (i != -1) {
            svb.k2.setAlpha(i);
        }
        svb.k2.setStrokeWidth(strokeWidth);
    }

    public final boolean s2() {
        f97 f97Var;
        if (t2() && (f97Var = this.K) != null && this.L != null && !f97Var.b && !f97Var.i) {
            return true;
        }
        return false;
    }

    public final void s3(String str) {
        t3(false, -1, str, false);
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
        c97 c97Var = this.L;
        if ((c97Var != null && (c97Var.c != 0 || c97Var.a != 0)) || ((this.x && !k97.R4(this.S5.k)) || this.S7 == null || this.T7 == null)) {
            c97 c97Var2 = this.L;
            if (c97Var2 != null) {
                int i = c97Var2.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return;
                }
            }
            this.N.getClass();
        }
        invalidate();
    }

    public void setAnimationOffsetX(float f) {
        if (this.yd != f) {
            this.yd = f;
            b4();
        }
    }

    public void setAvatar(k97 k97Var) {
        if (k97Var != null) {
            if (!this.I6 && !f2()) {
                this.Aa = null;
                return;
            }
            Drawable drawable = k97Var.m2;
            ImageReceiver imageReceiver = this.C7;
            if (drawable != null) {
                imageReceiver.g0(drawable);
                return;
            }
            TLRPC.User user = this.ya;
            uc0 uc0Var = this.D7;
            if (user != null) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                if (userProfilePhoto != null) {
                    this.Aa = userProfilePhoto.photo_small;
                } else {
                    this.Aa = null;
                }
                uc0Var.q(user);
                imageReceiver.V(this.ya, uc0Var, null, wc6.e(360928), 1, false);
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
                if (chat.signature_profiles && k97.B0(k97Var.k) != 1271266957) {
                    long n = ai3.n(k97Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = k97Var.K1;
                    if (i >= 0) {
                        TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(n));
                        uc0Var.q(X1);
                        imageReceiver.U(X1, uc0Var, null);
                        return;
                    }
                    TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-n));
                    uc0Var.p(M0);
                    imageReceiver.U(M0, uc0Var, null);
                    return;
                }
                uc0Var.p(this.za);
                imageReceiver.U(this.za, uc0Var, null);
            } else if (k97Var.r4()) {
                TLRPC.Photo photo = k97Var.V0;
                if (photo != null) {
                    imageReceiver.d0(sr5.i(df4.x(photo.sizes, ul.M(50.0f), false, null, true), k97Var.V0), "50_50", uc0Var, null, null, 0);
                }
            } else {
                this.Aa = null;
                uc0Var.j(k97Var.a1(), null, null, null);
                imageReceiver.d0(null, null, uc0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.setBackgroundTopY(boolean):void");
    }

    public void setDelegate(kd2 kd2Var) {
        this.hb = kd2Var;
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
            V3();
            if (this.E4) {
                this.G4.o = y2();
            } else {
                this.F4.p = y2();
            }
            invalidate();
            if (getParent() != null) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setImageCoords(RectF rectF) {
        u3(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public void setInstantButtonPressed(boolean z) {
        z51 z51Var = this.G2;
        if (z51Var == null) {
            z51Var = new z51(this);
            this.G2 = z51Var;
        }
        this.F2 = z;
        z51Var.c(z);
    }

    public void setInvalidateListener(Runnable runnable) {
        this.Sc = runnable;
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

    public void setMessageObjectInternal(defpackage.k97 r68) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.setMessageObjectInternal(k97):void");
    }

    public void setOverrideInvalidate(Runnable runnable) {
        this.Rc = runnable;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        V3();
        if (this.E4) {
            this.G4.o = y2();
        } else {
            this.F4.p = y2();
        }
        invalidate();
    }

    public void setResourcesProvider(nvb nvbVar) {
        this.fc = nvbVar;
        RadialProgress2 radialProgress2 = this.P0;
        if (radialProgress2 != null) {
            radialProgress2.F = nvbVar;
        }
        RadialProgress2 radialProgress22 = this.Q0;
        if (radialProgress22 != null) {
            radialProgress22.F = nvbVar;
        }
        lv9 lv9Var = this.f3;
        if (lv9Var != null) {
            lv9Var.n = nvbVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.Ad = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        xg4.a(this, z);
    }

    public void setScrimReaction(Integer num) {
        this.N.z = num;
    }

    public void setSelectedBackgroundProgress(float f) {
        this.ob = f;
        invalidate();
    }

    public void setShowTopic(boolean z) {
        if (this.Zc != z) {
            this.Zc = z;
            q2();
            invalidate();
        }
    }

    public void setSlidingOffset(float f) {
        if (this.xd != f) {
            this.xd = f;
            b4();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.ic;
            if (i >= arrayList.size()) {
                break;
            }
            ((axa) arrayList.get(i)).invalidateSelf();
            i++;
        }
        i97 i97Var = this.o3;
        if (i97Var != null && i97Var.f != null) {
            for (int i2 = 0; i2 < this.o3.f.size(); i2++) {
                h97 h97Var = (h97) this.o3.f.get(i2);
                for (int i3 = 0; i3 < h97Var.y.size(); i3++) {
                    ((axa) h97Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            for (int i4 = 0; i4 < getMessageObject().B2.size(); i4++) {
                h97 h97Var2 = (h97) getMessageObject().B2.get(i4);
                for (int i5 = 0; i5 < h97Var2.y.size(); i5++) {
                    ((axa) h97Var2.y.get(i5)).invalidateSelf();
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

    @Override
    public final void t(ImageReceiver imageReceiver) {
        k97 k97Var = this.S5;
        if (k97Var != null && imageReceiver == this.T0 && k97Var.K2()) {
            this.hb.S(this.S5);
        }
    }

    public final void t0(qd2 qd2Var) {
        qd2Var.B3(this.Ec, this.Gc, this.Hc, this.Ic, this.Jc, this.K0, this.L0, this.sb, this.tb, this.Fc);
    }

    public final void t1(Canvas canvas, Integer num, float f, boolean z) {
        c97 c97Var = this.L;
        if (c97Var != null) {
            int i = c97Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        xb9 xb9Var = this.N;
        xb9Var.getClass();
        xb9Var.A = f;
        xb9Var.B = z;
        xb9Var.d(canvas, this.xb.L1, num);
    }

    public final boolean t2() {
        k97 k97Var;
        if (u2() && (k97Var = this.S5) != null && !k97Var.P3()) {
            return true;
        }
        return false;
    }

    public final boolean t3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.t3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final void u0() {
        if (this.m7 == null) {
            this.m7 = new ImageReceiver[3];
            this.n7 = new uc0[3];
            this.o7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.m7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.m7[i].q0(ul.M(12.0f));
                    this.n7[i] = new uc0((nvb) null);
                    this.n7[i].s(ul.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void u1(uu1 uu1Var, Canvas canvas, int i, Integer num, float f) {
        c97 c97Var = this.L;
        if (c97Var != null) {
            int i2 = c97Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        xb9 xb9Var = this.N;
        xb9Var.getClass();
        xb9Var.A = f;
        xb9Var.f(uu1Var, canvas, i, num);
    }

    public final boolean u2() {
        k97 k97Var = this.S5;
        if (k97Var != null) {
            return k97Var.Q2();
        }
        return svb.i1(this.fc);
    }

    public final void u3(float f, float f2, float f3, float f4) {
        am amVar = this.T0;
        amVar.i0(f, f2, f3, f4);
        byte b = this.L1;
        if (b != 4 && b != 2) {
            return;
        }
        this.O3 = (int) (amVar.L0 + ul.M(8.0f));
        int M = (int) (amVar.M0 + ul.M(8.0f));
        this.P3 = M;
        int i = this.O3;
        int M2 = ul.M(24.0f) + this.P3;
        this.Q0.p(i, M, ul.M(24.0f) + i, M2);
        this.M3 = (int) iq1.y(amVar.N0, ul.M(48.0f), 2.0f, f);
        int y = (int) iq1.y(amVar.O0, ul.M(48.0f), 2.0f, amVar.M0);
        this.N3 = y;
        int i2 = this.M3;
        int i3 = this.N3;
        this.P0.p(i2, y, ul.M(48.0f) + i2, ul.M(48.0f) + i3);
    }

    public final int v0(int i, k97 k97Var) {
        TLRPC.Document F0;
        TLRPC.WebPage webPage;
        boolean z;
        int i2;
        zc2 zc2Var;
        zc2 zc2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = k97Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            F0 = messageMedia.document;
            this.M1 = F0;
        } else if (k97Var.D == 0) {
            TLRPC.MessageMedia o1 = k97.o1(k97Var.k);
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
            F0 = k97Var.F0();
            this.M1 = F0;
        }
        int i4 = 0;
        if (F0 != null) {
            double d = 0.0d;
            if (k97.Q4(F0)) {
                E1();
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
                Typeface typeface = ul.a;
                svb.N2.measureText("00:00");
                this.X6 = i3 - ul.M(18.0f);
                X2(k97Var);
                int M = ul.M(174.0f) + this.P9;
                if (!this.Q1) {
                    this.d7 = Math.min(i3, M + ((int) Math.ceil(svb.N2.measureText(ul.h0((int) d, true, false)))));
                }
                this.G4.m = k97Var;
                return 0;
            } else if (k97.K4(this.M1)) {
                this.L1 = (byte) 4;
                if (!k97Var.n5()) {
                    U3();
                    String j0 = ul.j0(this.M1.size, false, false);
                    this.h3 = (int) Math.ceil(svb.C2.measureText(j0));
                    this.g3 = new StaticLayout(j0, svb.C2, this.h3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (k97.K3(this.M1)) {
                E1();
                this.L1 = (byte) 5;
                int M2 = i3 - ul.M(92.0f);
                if (M2 < 0) {
                    M2 = ul.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(k97Var.z1(true).replace('\n', ' '), svb.O2, i6 - ul.M(12.0f), truncateAt);
                zc2 zc2Var3 = this.M4;
                TextPaint textPaint = svb.O2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                zc2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.M4.d.getLineCount() > 0) {
                    this.M4.e = -((int) Math.ceil(zc2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.M4.d.getLineWidth(0);
                    if (ul.M(104.0f) + lineWidth > this.d7) {
                        this.d7 = ul.M(104.0f) + lineWidth;
                    }
                }
                this.M4.f = new StaticLayout(TextUtils.ellipsize(k97Var.x1(true).replace('\n', ' '), svb.P2, i6, truncateAt), svb.P2, i6, alignment, 1.0f, 0.0f, false);
                if (this.M4.f.getLineCount() > 0) {
                    this.M4.g = -((int) Math.ceil(zc2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.M4.f.getLineWidth(0);
                    if (ul.M(104.0f) + lineWidth2 > this.d7) {
                        this.d7 = ul.M(104.0f) + lineWidth2;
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
                int ceil = (int) Math.ceil(svb.N2.measureText(ul.l0(i7, i7)));
                this.X6 = this.d7 - ul.M(28.0f);
                return ceil;
            } else if (k97.t3(this.M1, k97Var.A2())) {
                this.L1 = (byte) 2;
                if (!k97Var.n5()) {
                    String M0 = fg6.M0(2131753956, "AttachGif");
                    this.E3 = (int) Math.ceil(svb.C2.measureText(M0));
                    TextPaint textPaint2 = svb.C2;
                    int i8 = this.E3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.z3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = ul.j0(this.M1.size, false, false);
                    this.h3 = (int) Math.ceil(svb.C2.measureText(j02));
                    this.g3 = new StaticLayout(j02, svb.C2, this.h3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.M1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.M1.mime_type.toLowerCase().startsWith("video/mp4"))) || k97.X2(this.M1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.N1 = z;
                if (!z) {
                    i3 += ul.M(30.0f);
                }
                int i9 = i3;
                this.L1 = (byte) 1;
                String C = df4.C(this.M1);
                if (C.length() == 0) {
                    C = fg6.M0(2131753960, "AttachDocument");
                }
                StaticLayout c = d8b.c(C, svb.G2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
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
                int min = Math.min(i9 - ul.M(30.0f), (int) Math.ceil(svb.C2.measureText("000.0 mm / ".concat(ul.j0(this.M1.size, false, false)))));
                this.E3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(ul.j0(this.M1.size, false, false) + " " + df4.B(this.M1), svb.C2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.E3 < 0) {
                        this.E3 = ul.M(10.0f);
                    }
                    this.z3 = new StaticLayout(ellipsize2, svb.C2, this.E3 + ul.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    if4.g(e, true);
                }
                if (this.N1) {
                    this.g4 = df4.x(k97Var.p0, 320, false, null, false);
                    this.h4 = df4.x(k97Var.p0, 40, false, null, false);
                    if (this.S5.y3() || (ss3.q(this.c6).l() & 1) == 0) {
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
                        am amVar = this.T0;
                        amVar.G0 = true;
                        amVar.H0 = true;
                    }
                    this.j4 = "86_86_b";
                    this.T0.Z(sr5.f(photoSize, k97Var.n0), "86_86", sr5.f(this.h4, k97Var.n0), this.j4, this.i4, 0L, null, k97Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void v1(Canvas canvas, RectF rectF, float f) {
        String str;
        z();
        if (this.W8) {
            str = "paintChatActionBackgroundSelected";
        } else {
            str = "paintChatActionBackground";
        }
        canvas.drawRoundRect(rectF, f, f, b2(str));
        if (h2()) {
            canvas.drawRoundRect(rectF, f, f, svb.h2);
        }
    }

    public final boolean v2() {
        k97 k97Var;
        int i;
        if (t2() && !this.E && (i = (k97Var = this.S5).D) != 16 && i != 27 && !k97Var.h3() && !this.S5.r4()) {
            k97 k97Var2 = this.S5;
            if (k97Var2.G != null || k97Var2.a1() != 0 || this.S5.k.post) {
                c97 c97Var = this.L;
                if (c97Var == null || (c97Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void v3(defpackage.k97 r116, defpackage.f97 r117, boolean r118, boolean r119, boolean r120, boolean r121) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.v3(k97, f97, boolean, boolean, boolean, boolean):void");
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        kg0 kg0Var;
        eo8 eo8Var;
        qn8 qn8Var;
        ld2 ld2Var;
        ld2 ld2Var2;
        ld2 ld2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.I2;
            if (drawable != drawableArr[0] && drawable != this.A3 && drawable != drawableArr[1]) {
                td2 td2Var = this.X0;
                if (td2Var != null) {
                    kg0Var = td2Var.x;
                } else {
                    kg0Var = null;
                }
                if (drawable == kg0Var || drawable == this.X2 || drawable == this.Za || ((drawable != null && (((ld2Var = this.vc) != null && drawable == ld2Var.k) || (((ld2Var2 = this.wc) != null && drawable == ld2Var2.k) || ((ld2Var3 = this.cd) != null && drawable == ld2Var3.k)))) || ((this.N != null && (drawable instanceof zn)) || (drawable instanceof lf6)))) {
                    return true;
                }
                wd2 wd2Var = this.w2;
                if (wd2Var == null || (qn8Var = wd2Var.l) == null || (drawable != qn8Var && drawable != qn8Var.a)) {
                    ArrayList arrayList = this.S4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        pd2 pd2Var = (pd2) obj;
                        if (pd2Var.w != drawable && ((eo8Var = pd2Var.x) == null || (drawable != eo8Var && drawable != eo8Var.a && drawable != eo8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean w() {
        if (this.S5.u2() && !this.S5.O0 && this.ba == 0.0f && this.U0.n() != null) {
            return false;
        }
        return true;
    }

    public final void w1(Canvas canvas, boolean z) {
        float f;
        float f2;
        boolean z2;
        int i;
        float f3;
        float M;
        float f4;
        f97 f97Var;
        if ((!this.S8 || z) && this.T8 != 0) {
            c97 c97Var = this.L;
            if (c97Var == null || (f97Var = this.K) == null || !f97Var.i || c97Var.h) {
                boolean P3 = this.S5.P3();
                xd2 xd2Var = this.xb;
                if (P3) {
                    float M2 = xd2Var.j1 - ul.M(40.0f);
                    this.f9 = M2;
                    f97 f97Var2 = this.K;
                    if (f97Var2 != null) {
                        this.f9 = (f97Var2.m.e - this.yd) + M2;
                    }
                } else {
                    float M3 = ul.M(8.0f) + xd2Var.k1;
                    this.f9 = M3;
                    f97 f97Var3 = this.K;
                    if (f97Var3 != null) {
                        this.f9 = (f97Var3.m.g - this.yd) + M3;
                    }
                    if (t2()) {
                        this.f9 = Math.min(this.f9, getCompactRight() - ul.M(32.0f));
                    }
                }
                float f5 = 0.0f;
                if (this.T8 == 4) {
                    this.g9 = ul.M(6.0f);
                } else {
                    float M4 = (this.g7 + xd2Var.j0) - ul.M(41.0f);
                    this.g9 = M4;
                    k97 k97Var = this.S5;
                    if (k97Var.D == 19 && k97Var.v2 < this.Q9) {
                        M4 -= ul.M(22.0f);
                        this.g9 = M4;
                    }
                    f97 f97Var4 = this.K;
                    if (f97Var4 != null) {
                        e97 e97Var = f97Var4.m;
                        float f6 = M4 + e97Var.h;
                        this.g9 = f6;
                        if (e97Var.j) {
                            this.g9 = f6 - getTranslationY();
                        }
                    }
                    if (this.S5.P5()) {
                        xb9 xb9Var = this.N;
                        xb9Var.getClass();
                        if (this.Nb) {
                            this.g9 -= (1.0f - getVideoTranscriptionProgress()) * xb9Var.i(xd2Var.L1);
                        } else if (xb9Var.a > 0.0f) {
                            this.g9 -= xb9Var.i(xd2Var.L1);
                        }
                    }
                }
                if (this.T8 != 4) {
                    float M5 = ((this.g7 + xd2Var.j0) - ul.M(32.0f)) / 2.0f;
                    if (this.g9 < M5) {
                        this.g9 = M5;
                    }
                }
                if (this.S5.D == 19) {
                    if (this.T8 == 3 && this.p7 != null) {
                        this.g9 = ul.M(18.0f);
                    } else {
                        this.g9 = 0.0f;
                    }
                }
                if (!this.S5.P3() && this.Nb && !this.Q1) {
                    if (this.I6) {
                        M = (ul.d3(this.Z6, u2()) - ul.u) * 0.7f;
                    } else {
                        M = ul.M(50.0f);
                    }
                    if (this.Ob) {
                        f4 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f4 = 0.0f;
                    }
                    if (this.Ob) {
                        f5 = ul.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (xd2Var.l2) {
                        boolean z3 = this.Ob;
                        float f7 = xd2Var.L1;
                        if (!z3) {
                            f7 = 1.0f - f7;
                        }
                        f4 = (1.0f - getVideoTranscriptionProgress()) * f7 * M;
                        boolean z4 = this.Ob;
                        float f8 = xd2Var.L1;
                        if (!z4) {
                            f8 = 1.0f - f8;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f8 * ul.M(28.0f);
                    }
                    this.f9 -= f4;
                    this.g9 -= f5;
                    if (t2()) {
                        float compactRight = getCompactRight() - ul.M(32.0f);
                        this.f9 = ul.T1(Math.min(this.T0.w() + ul.M(8.0f), compactRight), Math.min(this.f9 + f4, compactRight), getVideoTranscriptionProgress());
                    }
                }
                this.U8 = true;
                if (this.T8 == 3) {
                    if (!this.x || k97.R4(this.S5.k)) {
                        T0(canvas, 1.0f);
                        return;
                    }
                    return;
                }
                float f9 = this.f9;
                float f10 = this.g9;
                float M6 = ul.M(32.0f) + f9;
                float f11 = this.g9;
                if (this.V8 == 5) {
                    f = 64.0f;
                } else {
                    f = 32.0f;
                }
                RectF rectF = this.e4;
                rectF.set(f9, f10, M6, f11 + ul.M(f));
                if (rectF.right >= getMeasuredWidth()) {
                    this.U8 = false;
                    return;
                }
                int i2 = (int) ((1.0f - this.y.e) * 255.0f);
                if (i2 != 255) {
                    float f12 = this.f9;
                    f2 = 32.0f;
                    z2 = false;
                    i = canvas.saveLayerAlpha(f12, this.g9, ul.M(32.0f) + f12, this.g9 + ul.M(64.0f), i2);
                } else {
                    f2 = 32.0f;
                    z2 = false;
                    i = -1;
                }
                z();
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
                        float M7 = ul.M(16.0f);
                        fArr[3] = M7;
                        fArr[2] = M7;
                        fArr[1] = M7;
                        fArr[z5 ? 1 : 0] = M7;
                    } else {
                        f3 = 2.0f;
                    }
                    if (this.e9 == null) {
                        this.e9 = r3;
                        float M8 = ul.M(16.0f);
                        float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                    }
                    RectF rectF2 = ul.P;
                    float f13 = this.f9;
                    rectF2.set(f13, this.g9, ul.M(f2) + f13, this.g9 + ul.M(f2));
                    Path path3 = this.b9;
                    float[] fArr3 = this.d9;
                    Path.Direction direction = Path.Direction.CW;
                    path3.addRoundRect(rectF2, fArr3, direction);
                    rectF2.set(this.f9, this.g9 + ul.M(f2), this.f9 + ul.M(f2), this.g9 + ul.M(64.0f));
                    this.c9.addRoundRect(rectF2, this.e9, direction);
                    byte b = this.Z8;
                    Path path4 = this.b9;
                    if (b == 4) {
                        canvas.drawPath(path4, b2("paintChatActionBackgroundSelected"));
                        canvas.drawPath(this.c9, b2("paintChatActionBackground"));
                    } else {
                        canvas.drawPath(path4, b2("paintChatActionBackground"));
                        canvas.drawPath(this.c9, b2("paintChatActionBackgroundSelected"));
                    }
                } else {
                    f3 = 2.0f;
                    float M9 = ul.M(16.0f);
                    float M10 = ul.M(16.0f);
                    if (this.W8) {
                        str = "paintChatActionBackgroundSelected";
                    }
                    canvas.drawRoundRect(rectF, M9, M10, b2(str));
                }
                if (h2()) {
                    canvas.drawRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), svb.h2);
                }
                byte b2 = this.T8;
                if (b2 == 2) {
                    Drawable a2 = a2("drawableGoIcon");
                    mg0.u(a2, (this.f9 + ul.M(16.0f)) - (a2.getIntrinsicWidth() / f3), (this.g9 + ul.M(16.0f)) - (a2.getIntrinsicHeight() / f3));
                    a2.draw(canvas);
                } else {
                    float f14 = this.f9;
                    if (b2 == 4) {
                        int M11 = (int) (f14 + ul.M(16.0f));
                        int M12 = (int) (this.g9 + ul.M(16.0f));
                        Drawable a22 = a2("drawableCloseIcon");
                        int intrinsicWidth = a22.getIntrinsicWidth() / 2;
                        int intrinsicHeight = a22.getIntrinsicHeight() / 2;
                        a22.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                        mg0.u(a22, this.f9 + ul.M(4.0f), this.g9 + ul.M(4.0f));
                        canvas.save();
                        canvas.scale(0.65f, 0.65f, a22.getBounds().centerX(), a22.getBounds().centerY());
                        a22.draw(canvas);
                        canvas.restore();
                        if (this.V8 == 5) {
                            Drawable a23 = a2("drawableMoreIcon");
                            int intrinsicWidth2 = a23.getIntrinsicWidth() / 2;
                            int intrinsicHeight2 = a23.getIntrinsicHeight() / 2;
                            a23.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                            mg0.u(a23, this.f9 + ul.M(4.0f), this.g9 + ul.M(34.0f));
                            a23.draw(canvas);
                        }
                    } else {
                        int M13 = (int) (f14 + ul.M(16.0f));
                        int M14 = (int) (this.g9 + ul.M(16.0f));
                        Drawable a24 = a2("drawableShareIcon");
                        int intrinsicWidth3 = a24.getIntrinsicWidth() / 2;
                        int intrinsicHeight3 = a24.getIntrinsicHeight() / 2;
                        a24.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                        mg0.u(a24, this.f9 + ul.M(4.0f), this.g9 + ul.M(4.0f));
                        a24.draw(canvas);
                    }
                }
                if (i != -1) {
                    canvas.restoreToCount(i);
                }
            }
        }
    }

    public final boolean w2() {
        if (this.S5 != null && this.K == null && !this.D5 && v2() && F2()) {
            return true;
        }
        return false;
    }

    public void w3(k97 k97Var, f97 f97Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.N0) {
            v3(k97Var, f97Var, z, z2, z3, z4);
            return;
        }
        this.T5 = k97Var;
        this.U5 = f97Var;
        this.W5 = z;
        this.V5 = z2;
        this.X5 = z3;
        this.Y5 = z4;
    }

    public final void x() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.x():void");
    }

    public final void x0() {
        float f;
        float f2;
        int i;
        int measureText;
        boolean z;
        if (this.t2) {
            A0(0);
        }
        if (this.t2 && this.q2 == null) {
            this.C2 = ul.M(33.0f);
            CharSequence charSequence = this.y2;
            if (charSequence == null) {
                byte b = this.x2;
                if (b == 12) {
                    charSequence = fg6.M0(2131747483, null);
                } else if (b == 1) {
                    charSequence = fg6.M0(2131747487, null);
                } else if (b == 29) {
                    charSequence = fg6.M0(2131747484, null);
                } else if (b == 13) {
                    charSequence = fg6.M0(2131745274, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = fg6.M0(2131747461, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = fg6.M0(2131747491, null);
                } else if (b == 10) {
                    charSequence = fg6.M0(2131747488, null);
                } else if (b == 2) {
                    charSequence = fg6.M0(2131747475, null);
                } else if (b == 3) {
                    charSequence = fg6.M0(2131747462, null);
                } else if (b == 5) {
                    charSequence = fg6.M0(2131743150, null);
                } else if (b == 6) {
                    charSequence = fg6.M0(2131747489, null);
                } else if (b == 7) {
                    charSequence = fg6.M0(2131747459, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = fg6.M0(2131742961, null);
                    } else if (b == 14) {
                        charSequence = fg6.M0(2131743152, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = fg6.M0(2131752892, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = fg6.M0(2131747464, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = fg6.M0(2131743135, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = fg6.M0(2131753332, null);
                        } else if (b == 20) {
                            charSequence = fg6.M0(2131747479, null);
                        } else if (b == 21) {
                            charSequence = fg6.M0(2131754215, null);
                        } else if (b == 23) {
                            charSequence = fg6.M0(2131747460, null);
                        } else if (b == 24) {
                            charSequence = fg6.M0(2131747482, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.Jd;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.c6).getCurrentTime()) {
                                    charSequence = fg6.M0(2131747476, null);
                                    z = false;
                                } else {
                                    if (this.Jd.sold_out) {
                                        charSequence = fg6.M0(2131747477, null);
                                    } else {
                                        charSequence = fg6.M0(2131747478, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new ro2(2131231122, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = fg6.M0(2131747458, null);
                            }
                        } else if (b == 27) {
                            charSequence = fg6.M0(2131748827, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = fg6.M0(2131743151, null);
                        } else {
                            charSequence = fg6.M0(2131748940, null);
                        }
                    } else {
                        charSequence = fg6.M0(2131753602, null);
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) k97.o1(this.S5.k).webpage;
                    if (tL_webPage != null && tL_webPage.url.contains("voicechat=")) {
                        charSequence = fg6.M0(2131742960, null);
                    } else {
                        charSequence = fg6.M0(2131742961, null);
                    }
                }
            }
            if (this.S5.r4() && this.d7 < (measureText = (int) (svb.M2.measureText(charSequence, 0, charSequence.length()) + ul.M(75.0f)))) {
                this.d7 = measureText;
            }
            int M = this.d7 - ul.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, svb.M2, M, TextUtils.TruncateAt.END), svb.M2, ul.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            this.C2 = i2 - ul.M(f2);
            int M2 = ul.M(46.0f) + this.u0;
            this.u0 = M2;
            if (this.S5.D == 12) {
                this.u0 = ul.M(14.0f) + M2;
            }
            if (this.S5.r4()) {
                this.u0 = ul.M(2.0f) + this.u0;
            }
            StaticLayout staticLayout2 = this.q2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.C2 - Math.ceil(this.q2.getLineWidth(0)))) / 2;
                if (this.x2 == 0) {
                    i = ul.M(8.0f);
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

    public final void x1(Canvas canvas, Path path, float f, int i) {
        if (f <= 0.0f) {
            return;
        }
        RectF rectF = this.hd;
        path.computeBounds(rectF, false);
        float f2 = (0.25f * f) + 0.75f;
        canvas.save();
        canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
        this.id.setColor(svb.r1(f * 0.2f, i));
        this.id.setPathEffect(ta6.c());
        canvas.drawPath(path, this.id);
        canvas.restore();
    }

    public final boolean x2(k97 k97Var) {
        int i = k97.o1(this.S5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.c6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - k97Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - k97Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public final void x3(int i) {
        this.h = i;
    }

    @Override
    public final void y(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.y(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final void y0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.y0(long, long):void");
    }

    public final void y1(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, float f2, float f3, float f4, boolean z6, boolean z7) {
        float photoBottom;
        float f5;
        float f6;
        float f7;
        int M;
        int M2;
        int i;
        Drawable a2;
        Drawable drawable;
        int w0;
        float f8;
        k97 k97Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.L1 != 7 || ((k97Var = this.S5) != null && k97Var.g4())) {
            photoBottom = getPhotoBottom() + this.v0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.N.i(this.xb.L1) + ul.M(this.J ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - ul.M(8.5f);
        k97 k97Var2 = this.S5;
        float M4 = (k97Var2 == null || !k97Var2.N2()) ? 0.0f : ul.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            an7 an7Var = svb.E3;
            if (G3()) {
                if (this.S5.Q5()) {
                    f5 = 1.0f;
                    w0 = svb.w0(svb.Zc, this.fc);
                    int i2 = this.f7;
                    f8 = z5 ? 24.0f : 22.0f;
                    an7Var.getClass();
                    f7 = 4.0f;
                    mg0.u(an7Var, ((i2 - ul.M(f8)) - ul.M(12.0f)) + M4, (M3 - ul.M(12.0f)) + f2);
                    an7Var.setAlpha((int) (this.m4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    w0 = svb.w0(svb.kd, this.fc);
                    int i3 = this.f7;
                    f8 = z5 ? 24.0f : 22.0f;
                    an7Var.getClass();
                    mg0.u(an7Var, ((i3 - ul.M(f8)) - ul.M(12.0f)) + M4, (M3 - ul.M(12.0f)) + f2);
                    an7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                w0 = svb.w0(svb.Eb, this.fc);
                an7Var.getClass();
                f6 = 18.5f;
                mg0.u(an7Var, (this.f7 - ul.M(18.5f)) - ul.M(12.0f), ((f3 - ul.M(8.5f)) - ul.M(12.0f)) + f2);
                an7Var.setAlpha((int) (f10 * 255.0f));
            }
            an7Var.a(w0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, an7Var.getBounds().centerX(), an7Var.getBounds().centerY());
            }
            an7Var.draw(canvas);
            an7Var.setAlpha(255);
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
            if (G3()) {
                if (z6) {
                    canvas.save();
                }
                if (this.S5.Q5()) {
                    drawable = a2("drawableMsgStickerCheck");
                    if (z) {
                        if (z6) {
                            canvas.translate(ul.M(4.8f) * (f5 - f4), 0.0f);
                        }
                        mg0.u(drawable, ((this.f7 - ul.M(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        mg0.u(drawable, ((this.f7 - ul.M(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.m4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * ul.M(4.8f), 0.0f);
                        }
                        mg0.u(svb.F3, (this.f7 - ul.M(z5 ? 28.3f : 26.3f)) - svb.F3.getIntrinsicWidth(), (M3 - svb.F3.getIntrinsicHeight()) + f2);
                    } else {
                        mg0.u(svb.F3, (this.f7 - ul.M(z5 ? 23.5f : 21.5f)) - svb.F3.getIntrinsicWidth(), (M3 - svb.F3.getIntrinsicHeight()) + f2);
                    }
                    svb.F3.setAlpha((int) (this.m4 * 255.0f * f10));
                    drawable = svb.F3;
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
                        canvas.translate((f5 - f4) * ul.M(f7), 0.0f);
                    }
                    a2 = a2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    mg0.u(a2, ((this.f7 - ul.M(22.5f)) - a2.getIntrinsicWidth()) + M4, ((f3 - ul.M((this.F || this.E) ? 9.0f : 8.0f)) - a2.getIntrinsicHeight()) + f2);
                } else {
                    a2 = a2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    mg0.u(a2, ((this.f7 - ul.M(f6)) - a2.getIntrinsicWidth()) + M4, ((f3 - ul.M((this.F || this.E) ? 9.0f : 8.0f)) - a2.getIntrinsicHeight()) + f2);
                }
                a2.setAlpha((int) (f10 * 255.0f));
                if (z8) {
                    canvas.save();
                    canvas.scale(f9, f9, a2.getBounds().centerX(), a2.getBounds().centerY());
                }
                a2.draw(canvas);
                if (z8) {
                    canvas.restore();
                }
                if (z6) {
                    canvas.restore();
                }
                a2.setAlpha(255);
            }
        }
        if (z) {
            if (G3()) {
                Drawable a22 = this.S5.Q5() ? a2("drawableMsgStickerHalfCheck") : svb.G3;
                mg0.u(a22, ((this.f7 - ul.M(z5 ? 23.5f : 21.5f)) - a22.getIntrinsicWidth()) + M4, (M3 - a22.getIntrinsicHeight()) + f2);
                a22.setAlpha((int) (this.m4 * 255.0f * f10));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, a22.getBounds().centerX(), a22.getBounds().centerY());
                }
                a22.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                a22.setAlpha(255);
            } else {
                Drawable a23 = a2(z7 ? "drawableMsgOutHalfCheckSelected" : "drawableMsgOutHalfCheck");
                mg0.u(a23, (this.f7 - ul.M(18.0f)) - a23.getIntrinsicWidth(), ((f3 - ul.M((this.F || this.E) ? 9.0f : 8.0f)) - a23.getIntrinsicHeight()) + f2);
                a23.setAlpha((int) (f10 * 255.0f));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, a23.getBounds().centerX(), a23.getBounds().centerY());
                }
                a23.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                a23.setAlpha(255);
            }
        }
        if (z4) {
            boolean G3 = G3();
            int i4 = this.f7;
            if (G3) {
                M = i4 - ul.M(34.5f);
                M2 = ul.M(26.5f);
            } else {
                M = i4 - ul.M(32.0f);
                if (!this.F && !this.E) {
                    f11 = 21.0f;
                }
                M2 = ul.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.e4;
            rectF.set((int) (M + M4), f12, ul.M(14.0f) + i, ul.M(14.0f) + f12);
            int alpha = svb.b2.getAlpha();
            svb.b2.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, ul.M(f5), ul.M(f5), svb.b2);
            svb.b2.setAlpha(alpha);
            mg0.u(svb.j4, ul.M(6.0f) + i, f12 + ul.M(2.0f));
            svb.j4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, svb.j4.getBounds().centerX(), svb.j4.getBounds().centerY());
            }
            svb.j4.draw(canvas);
            svb.j4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public boolean y2() {
        if (((isPressed() && this.F6) || ((!this.F6 && this.y6) || this.z6)) && !K3() && !m2()) {
            k97 k97Var = this.S5;
            if (k97Var == null || !k97Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void y3(int i, int i2) {
        j87 j87Var;
        this.K0 = i;
        this.L0 = i2;
        this.rb = i2;
        if ((this.S5 != null && h2() && this.S5.Q5()) || ((j87Var = this.N6) != null && j87Var.a != null)) {
            invalidate();
        }
    }

    public final void z() {
        A(getX(), this.qb, getMeasuredWidth(), this.rb);
    }

    public final void z0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = rr5.z().t(df4.C(document));
        if (t != null) {
            y0(t[0], t[1]);
        } else {
            y0(this.S5.H0, document.size);
        }
    }

    public void z1(float r16, android.graphics.Canvas r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.z1(float, android.graphics.Canvas, boolean):void");
    }

    public final boolean z2() {
        if (!this.j1 && !this.A6 && !this.z6) {
            return false;
        }
        return true;
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }

    @Override
    public final void J(float f, int i) {
    }

    @Override
    public void invalidate(int i, int i2, int i3, int i4) {
        if (this.S5 != null) {
            Runnable runnable = this.Rc;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Sc;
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
        j87 j87Var = this.N6;
        int i4 = this.K0;
        int i5 = this.L0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = ul.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.M0;
                j87Var.p((int) (i + f), i3, i2, (int) f, this.sb, this.tb, this.E, (this.F && this.xb.A0 == 1.0f) ? false : true);
                j87Var.u = i2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.M0;
        j87Var.p((int) (i + f2), i3, i2, (int) f2, this.sb, this.tb, this.E, (this.F && this.xb.A0 == 1.0f) ? false : true);
        j87Var.u = i2();
    }

    public qd2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
