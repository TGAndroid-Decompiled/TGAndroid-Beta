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
public class vd2 extends rg0 implements n6a, bt5, us3, wub, zu7, ab4, cq5, vz5 {
    public static final float[] Kd = new float[8];
    public static TextPaint Ld;
    public static TextPaint Md;
    public boolean A0;
    public boolean A1;
    public int A2;
    public ho A3;
    public qg6 A4;
    public boolean A5;
    public boolean A6;
    public final Rect A7;
    public int A8;
    public float A9;
    public TLRPC.FileLocation Aa;
    public boolean Ab;
    public qd2 Ac;
    public RectF Ad;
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
    public final gn Bb;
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
    public um8 C8;
    public StaticLayout C9;
    public Object Ca;
    public o54 Cb;
    public final AtomicReference Cc;
    public ColorFilter[] Cd;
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
    public final jd2 Eb;
    public int Ec;
    public Paint Ed;
    public boolean F;
    public int F0;
    public byte F1;
    public boolean F2;
    public dtb F3;
    public final kd2 F4;
    public int F5;
    public boolean F6;
    public boolean F7;
    public boolean F8;
    public final StaticLayout[] F9;
    public om Fa;
    public int Fb;
    public int Fc;
    public float Fd;
    public boolean G;
    public int G0;
    public float G1;
    public e61 G2;
    public dtb G3;
    public final u6a G4;
    public boolean G5;
    public boolean G6;
    public boolean G7;
    public boolean G8;
    public int G9;
    public om Ga;
    public int Gb;
    public int Gc;
    public float Gd;
    public boolean H;
    public int H0;
    public int H1;
    public int H2;
    public dtb H3;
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
    public final td2[] J2;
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
    public ka7 K;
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
    public w50 Kc;
    public ha7 L;
    public int L0;
    public byte L1;
    public final RectF L2;
    public boolean L3;
    public dd2 L4;
    public hd2 L5;
    public int L6;
    public Drawable L7;
    public final RectF L8;
    public final float[] L9;
    public String La;
    public final jd2 Lb;
    public t7d Lc;
    public boolean M;
    public float M0;
    public TLRPC.Document M1;
    public final int[] M2;
    public int M3;
    public ed2 M4;
    public int M5;
    public boolean M6;
    public Drawable M7;
    private final Path M8;
    public float M9;
    public boolean Ma;
    public final SparseArray Mb;
    public boolean Mc;
    public final cd9 N;
    public boolean N0;
    public boolean N1;
    public float N2;
    public int N3;
    public StaticLayout N4;
    public boolean N5;
    public n97 N6;
    public int N7;
    public final float[] N8;
    public float N9;
    public boolean Na;
    public boolean Nb;
    public boolean Nc;
    public final g35 O;
    public boolean O0;
    public xo3 O1;
    public SpannableStringBuilder O2;
    public int O3;
    public double O4;
    public boolean O5;
    public n97 O6;
    public boolean O7;
    public gn O8;
    public StaticLayout O9;
    public boolean Oa;
    public boolean Ob;
    public uo7 Oc;
    public final i35 P;
    public final RadialProgress2 P0;
    public int P1;
    public boolean P2;
    public int P3;
    public int P4;
    public int P5;
    public int P6;
    public boolean P7;
    public yb6 P8;
    public int P9;
    public xm Pa;
    public float Pb;
    public boolean Pc;
    public boolean Q;
    public final RadialProgress2 Q0;
    public boolean Q1;
    public boolean Q2;
    public int Q3;
    public int Q4;
    public wxa Q5;
    public int Q6;
    public boolean Q7;
    public qg6 Q8;
    public int Q9;
    public xm Qa;
    public float Qb;
    public final fd2 Qc;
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
    public xm Ra;
    public float Rb;
    public Runnable Rc;
    public dtb S;
    public final int[] S0;
    public boolean S1;
    public boolean S2;
    public boolean S3;
    public final ArrayList S4;
    public pa7 S5;
    public int S6;
    public StaticLayout S7;
    public boolean S8;
    public int S9;
    public xm Sa;
    public float Sb;
    public Runnable Sc;
    public yb6 T;
    public final hm T0;
    public boolean T1;
    public boolean T2;
    public boolean T3;
    public float T4;
    public pa7 T5;
    public int T6;
    public StaticLayout T7;
    public byte T8;
    public CharSequence T9;
    public xm Ta;
    public long Tb;
    public int Tc;
    public CornerPathEffect U;
    public final ImageReceiver U0;
    public boolean U1;
    public int U2;
    public int U3;
    public int U4;
    public ka7 U5;
    public boolean U6;
    public final AtomicReference U7;
    public boolean U8;
    public boolean U9;
    public e61 Ua;
    public float Ub;
    public int Uc;
    public int V;
    public ColorMatrixColorFilter V0;
    public int V1;
    public ld2 V2;
    public int V3;
    public int V4;
    public boolean V5;
    public pgc V6;
    public final ImageReceiver V7;
    public byte V8;
    public boolean V9;
    public e61 Va;
    public float Vb;
    public boolean Vc;
    public long W;
    public final zc0 W0;
    public int W1;
    public int W2;
    public int W3;
    public float W4;
    public boolean W5;
    public pgc W6;
    public int W7;
    public boolean W8;
    public Paint W9;
    public e61 Wa;
    public boolean Wb;
    public float Wc;
    public yd2 X0;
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
    public Paint Xc;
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
    public Drawable Yc;
    public Paint Z0;
    public int Z1;
    public boolean Z2;
    public int Z3;
    public boolean Z4;
    public ti5 Z5;
    public boolean Z6;
    public int Z7;
    public byte Z8;
    public final float[] Z9;
    public pg0 Za;
    public float Zb;
    public boolean Zc;
    public dtb a0;
    public ia9 a1;
    public int a2;
    public int a3;
    public boolean a4;
    public boolean a5;
    public AnimatorSet a6;
    public boolean a7;
    public int a8;
    public boolean a9;
    public wxa aa;
    private Path ab;
    public int ac;
    public unb ad;
    public yb6 b0;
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
    public final m97 cc;
    public qd2 cd;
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
    public knc dc;
    public StaticLayout dd;
    public boolean e;
    public q6c e0;
    public dcb e1;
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
    public md2 ec;
    public String ed;
    public boolean f;
    public int f0;
    public boolean f1;
    public StaticLayout f2;
    public final hw9 f3;
    public TLObject f4;
    public int f5;
    public byte[] f6;
    public int f7;
    public boolean f8;
    public float f9;
    public vxa fa;
    public float fb;
    public iwb fc;
    public yb6 fd;
    public rnb g0;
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
    public pd2 hb;
    public final j37 hc;
    public final RectF hd;
    public long i0;
    public boolean i1;
    public float i2;
    public int i3;
    public BitmapDrawable i4;
    public boolean i5;
    public boolean i6;
    public bv5 i7;
    public boolean i8;
    public float i9;
    public float[] ia;
    public final f97 ib;
    public final ArrayList ic;
    public Paint id;
    public int j0;
    public boolean j1;
    public float j2;
    public boolean j3;
    public String j4;
    public float j5;
    public boolean j6;
    public qg6 j7;
    public gn j8;
    public StaticLayout j9;
    public final float ja;
    public int jb;
    public final Stack jc;
    public int jd;
    public e61 k0;
    public CheckBoxBase k1;
    public float k2;
    public ae2 k3;
    public String k4;
    public int k5;
    public boolean k6;
    public float k7;
    public float k8;
    public int k9;
    public float ka;
    public int kb;
    private final Path kc;
    public na7 kd;
    public om l0;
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
    public boolean ld;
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
    public final fd2 mc;
    public boolean md;
    public q94 n;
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
    public final fd2 nc;
    public long nd;
    public int o0;
    public float o1;
    public StaticLayout o2;
    public na7 o3;
    public long o4;
    public h1c o5;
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
    public na7 p3;
    public long p4;
    public gn p5;
    public boolean p6;
    public StaticLayout p7;
    public dj9 p8;
    public final RectF p9;
    public wxa pa;
    public boolean pb;
    public float pc;
    public long pd;
    public int q0;
    public int q1;
    public StaticLayout q2;
    public t99 q3;
    public boolean q4;
    public int q5;
    public boolean q6;
    public qn q7;
    public dj9 q8;
    public e61 q9;
    private Path qa;
    public float qb;
    public float qc;
    public final RectF qd;
    public boolean r;
    public xd2 r0;
    public od0 r1;
    public float r2;
    public CharSequence r3;
    public boolean r4;
    public int r5;
    public boolean r6;
    public boolean r7;
    public dj9 r8;
    public RectF r9;
    public final float[] ra;
    public int rb;
    public n97[] rc;
    public final RectF rd;
    public yk1 s;
    public zd2 s0;
    public wo2 s1;
    public float s2;
    public na7 s3;
    public bn s4;
    public boolean s5;
    public boolean s6;
    public int s7;
    public dj9 s8;
    public tn0 s9;
    public StaticLayout sa;
    public int sb;
    public boolean sc;
    public Paint sd;
    public int t0;
    public cs4 t1;
    public boolean t2;
    public int t3;
    public jc6 t4;
    public boolean t5;
    public boolean t6;
    public int t7;
    public dj9 t8;
    public int t9;
    public int ta;
    public int tb;
    public boolean tc;
    public Paint td;
    public int u0;
    public boolean u1;
    public RectF u2;
    public float u3;
    public ma7 u4;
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
    public wd2 v2;
    public float v3;
    public int v4;
    public int v5;
    public long v6;
    public int v7;
    public j8b v8;
    public float v9;
    public StaticLayout va;
    public final boolean vb;
    public qd2 vc;
    public int vd;
    public final om2 w;
    public int w0;
    public boolean w1;
    public be2 w2;
    public int w3;
    public final fc6 w4;
    public float w5;
    public boolean w6;
    public int w7;
    public int w8;
    public float w9;
    public int wa;
    public float wb;
    public qd2 wc;
    public na7 wd;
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
    public final ce2 xb;
    public boolean xc;
    public float xd;
    public final nn0 y;
    public int y0;
    public boolean y1;
    public CharSequence y2;
    public int y3;
    public final ArrayList y4;
    public int y5;
    public boolean y6;
    public int y7;
    public dtb y8;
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
    public dtb z8;
    public boolean z9;
    public TLRPC.Chat za;
    public boolean zb;
    public int zc;
    public final bz1 zd;

    public vd2(Context context, int i, boolean z, j37 j37Var, iwb iwbVar) {
        super(context);
        boolean z2;
        this.f = true;
        this.w = new om2((byte) 1);
        t63 t63Var = t63.h;
        this.y = new nn0(0, this, t63Var, 380L, false);
        this.N = new cd9(this);
        this.O = new g35(this);
        this.P = new i35(this);
        this.C0 = new Rect();
        this.G0 = -1;
        this.H0 = -1;
        this.S0 = new int[4];
        this.I2 = new Drawable[2];
        this.J2 = new td2[2];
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
        this.w4 = new fc6(this);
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
        this.xb = new ce2(this);
        this.Bb = new gn(200L, this, t63.g);
        this.Eb = new jd2(this, (byte) 0);
        this.Lb = new jd2(this, (byte) 1);
        this.Mb = new SparseArray();
        this.ac = -1;
        this.cc = new m97();
        this.ic = new ArrayList();
        this.jc = new Stack();
        this.kc = new Path();
        this.mc = new fd2(this, (byte) 11);
        this.nc = new fd2(this, (byte) 2);
        this.uc = false;
        this.Cc = new AtomicReference();
        this.Dc = -1L;
        this.Pc = false;
        this.Qc = new fd2(this, (byte) 0);
        this.Zc = true;
        this.gd = new Path();
        this.hd = new RectF();
        this.jd = -1;
        this.qd = new RectF();
        this.rd = new RectF();
        this.ud = 1.0f;
        this.zd = new bz1(Float.class, "animationOffsetX", (byte) 1);
        this.Bd = new Path();
        this.c6 = i;
        this.fc = iwbVar;
        this.gc = z;
        this.hc = j37Var;
        if (j37Var == null) {
            this.hc = new j37(context, (byte) 20);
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
        imageReceiver.q0(bm.M(21.0f));
        this.D7 = new zc0((iwb) null);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.V7 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.q0(bm.M(4.0f));
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.H7 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.q0(bm.M(26.1f));
        this.b6 = ws3.q(i).k();
        this.W0 = new zc0((iwb) null);
        hm hmVar = new hm(this, this, (byte) 3);
        this.T0 = hmVar;
        hmVar.A1 = true;
        hmVar.m0 = true;
        hmVar.h1 = this;
        ImageReceiver imageReceiver4 = new ImageReceiver(this);
        this.U0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.m0 = true;
        this.P0 = new RadialProgress2(this, iwbVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, iwbVar);
        this.Q0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(bm.M(15.0f));
        kd2 kd2Var = new kd2(this, this);
        this.F4 = kd2Var;
        kd2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        gn gnVar = new gn(125L, 600L, t63Var);
        obj.v = gnVar;
        obj.w = 1.0f;
        gn gnVar2 = new gn(150L, t63.f);
        obj.B = gnVar2;
        obj.J = false;
        if (u6a.N == null) {
            u6a.N = new Paint(1);
            u6a.O = new Paint(1);
            Paint paint = u6a.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            u6a.O.setStyle(style);
        }
        this.G4 = obj;
        obj.k = this;
        obj.n = this;
        gnVar2.a = this;
        gnVar.a = this;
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
        drawable2.n = iwbVar;
        drawable2.j = this;
        this.f3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static boolean D2(qd2 qd2Var, float f, float f2) {
        RectF rectF = qd2Var.d;
        if (f >= rectF.left - bm.M(6.0f) && f <= rectF.right + bm.M(6.0f) && f2 >= rectF.top - bm.M(4.0f) && f2 <= rectF.bottom + bm.M(4.0f)) {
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
        return z8b.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, bm.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static int L1(ha7 ha7Var) {
        int i = 0;
        if (ha7Var != null) {
            if ((ha7Var.l & 2) == 0) {
                i = bm.M(4.0f);
            }
            if ((ha7Var.l & 1) == 0) {
                return bm.M(4.0f) + i;
            }
        }
        return i;
    }

    public static String L3(pa7 pa7Var, pa7 pa7Var2, boolean z, int i) {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!pa7Var.w1 && !pa7Var.r4() && !pa7.b4(pa7Var.k) && !pa7.d5(pa7Var.k)) {
            if (!pa7Var.r1 || pa7Var.k.date != 2147483646) {
                if (pa7Var.V != 0) {
                    return kh6.T(pa7Var.V) + ", " + kh6.D0().o0().format(pa7Var.V * 1000);
                } else if (pa7Var.j2) {
                    return kh6.T(pa7Var2.k.date) + ", " + kh6.D0().o0().format(pa7Var2.k.date * 1000);
                } else if (z) {
                    if (xi7.s1(pa7Var.K1).n4.h0.f) {
                        if (i == 0 && pa7Var.Z2()) {
                            i = ConnectionsManager.getInstance(pa7Var.K1).getCurrentTime();
                        }
                        return kh6.L(i);
                    }
                    return kh6.M0(2131751168, null) + " " + kh6.D0().o0().format(pa7Var2.k.date * 1000);
                } else if (pa7Var.n2 && (messageFwdHeader = (message = pa7Var.k).fwd_from) != null && ((messageFwdHeader.date != 0 || messageFwdHeader.saved_date != 0) && !(pa7.o1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = pa7Var.k.fwd_from;
                    int i2 = messageFwdHeader2.saved_date;
                    if (i2 == 0) {
                        i2 = messageFwdHeader2.date;
                    }
                    return kh6.O(i2);
                } else {
                    return kh6.D0().o0().format(pa7Var2.k.date * 1000);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.R1(int, int, int, int):android.graphics.PointF");
    }

    public static boolean U2() {
        return be6.e(2);
    }

    public static StaticLayout V2(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder M3 = M3(charSequence);
        if (M3 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(M3, textPaint, i, truncateAt);
            int M = bm.M(2.0f) + Math.max(1, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())));
            return z8b.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    public static void X0(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((bm.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static int[] Y1(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        fvb fvbVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof ugc) && (fvbVar = ((ugc) characterStyle).a) != null && (messageEntity = fvbVar.d) != null) {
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
        pa7 pa7Var;
        TLRPC.User user = this.ya;
        if (user != null) {
            return gi3.c(user);
        }
        if (this.za != null && (pa7Var = this.S5) != null && pa7.B0(pa7Var.k) != 1271266957 && this.za.signature_profiles) {
            long n = gi3.n(this.S5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.c6;
            if (i >= 0) {
                TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(n));
                if (X1 != null) {
                    return gi3.c(X1);
                }
            } else {
                TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    return gi3.c(M0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        TLRPC.User user = this.ya;
        if (user != null) {
            return bkc.r(user);
        }
        TLRPC.Chat chat = this.za;
        pa7 pa7Var = this.S5;
        if (chat != null) {
            if (pa7Var != null && pa7.B0(pa7Var.k) != 1271266957 && this.za.signature_profiles) {
                long n = gi3.n(this.S5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.c6;
                if (i >= 0) {
                    TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(n));
                    if (X1 != null) {
                        return bkc.r(X1);
                    }
                } else {
                    TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-n));
                    if (M0 != null) {
                        return M0.title;
                    }
                }
            }
            return this.za.title;
        } else if (pa7Var != null && pa7Var.r4()) {
            return this.S5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        pa7 pa7Var;
        TLRPC.User user = this.ya;
        if (user != null) {
            Long i = bkc.i(user);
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
        } else if (this.za != null && (pa7Var = this.S5) != null && pa7.B0(pa7Var.k) != 1271266957 && this.za.signature_profiles) {
            long n = gi3.n(this.S5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.c6;
            if (i2 >= 0) {
                TLRPC.User X1 = xi7.s1(i3).X1(Long.valueOf(n));
                if (X1 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = X1.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Ea = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return bkc.i(X1);
            }
            TLRPC.Chat M0 = xi7.s1(i3).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ea = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(gi3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (t2()) {
            return bm.M(24.0f);
        }
        if (G3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return bm.M(f);
    }

    private int getCompactHeaderColor() {
        return vo2.k(nwb.w0(nwb.Sa, this.fc), nwb.w0(nwb.ua, this.fc));
    }

    private int getCompactInShift() {
        if (t2()) {
            return (bm.M(16.0f) - bm.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (w2() && (i = this.P9) > 0) {
            return bm.M(6.0f) + i;
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.z9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.Da != 0) {
            compactLeft += bm.M(20.0f);
        }
        if (this.j9 != null) {
            compactLeft += this.k9;
        }
        if (this.Ca != null && this.T6 <= 0) {
            compactLeft += bm.M(20.0f);
        }
        if (this.o9 != null) {
            int i = 0;
            float lineWidth = this.o9.getLineWidth(0) + bm.M(8.0f);
            if (this.l9) {
                i = bm.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + bm.M(6.0f);
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.I) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = bm.M(f) + this.zc + this.xb.k0;
        StaticLayout staticLayout = this.j9;
        if (staticLayout != null && this.O9 != null && staticLayout.getLineCount() > 0 && this.O9.getLineCount() > 0) {
            M += this.j9.getLineBaseline(0) - this.O9.getLineBaseline(0);
        }
        ka7 ka7Var = this.K;
        if (ka7Var != null) {
            ja7 ja7Var = ka7Var.m;
            if (ja7Var.j) {
                return (ja7Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactSideButtonColumn() {
        pa7 pa7Var;
        if (this.Nb && this.T8 != 0 && (pa7Var = this.S5) != null && pa7Var.T4()) {
            return bm.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (t2()) {
            return bm.M(71.0f) * this.b7;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.a7) {
            return bm.M(71.0f);
        }
        return 0;
    }

    private tw1 getDraftMessageMeasureController() {
        pd2 pd2Var = this.hb;
        if (pd2Var != null) {
            return pd2Var.R();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.V0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            bm.o2(colorMatrix, 0.9f);
            bm.i(colorMatrix, 0.6f);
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
        int w0 = nwb.w0(nwb.z9, this.fc);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
        zo2Var2.b.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.A9, this.fc), mode));
        this.s1.c((int) (nwb.X2.getTextSize() * 0.95f));
        return this.s1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        pa7 pa7Var = this.S5;
        if (pa7Var != null && pa7Var.t1) {
            parentWidth = this.K0;
        }
        if (!bm.E && bm.R1()) {
            if (!bm.Q1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - bm.n1(parentWidth, 0, 0);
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
        return bm.M(f);
    }

    private int getNameHeight() {
        if (this.z9 && !u2()) {
            if (this.o9 == null) {
                return bm.M(31.0f);
            }
            return bm.M(37.66f);
        }
        return (int) (nwb.W2.getTextSize() + bm.M(5.0f));
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        ce2 ce2Var = this.xb;
        boolean z = ce2Var.Q2;
        boolean z2 = this.z9;
        float f3 = 0.0f;
        if (z) {
            f = bm.W1(!z2, z2, ce2Var.L1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = nwb.W2.getTextSize() + bm.M(5.0f);
        if (this.o9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = bm.M(f2);
        if (!u2()) {
            f3 = f;
        }
        return bm.U1(textSize, M, f3);
    }

    private ArrayList<TLRPC.Peer> getRecentRepliers() {
        TLRPC.MessageReplies messageReplies;
        ka7 ka7Var = this.K;
        if (ka7Var != null && !ka7Var.d.isEmpty() && (messageReplies = ((pa7) this.K.d.get(0)).k.replies) != null) {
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
        iwb iwbVar = this.fc;
        if (iwbVar == null) {
            return 0;
        }
        pa7 pa7Var = this.S5;
        if (pa7Var != null && pa7Var.O3()) {
            i = nwb.Pc;
        } else {
            i = nwb.sa;
        }
        return iwbVar.j(i);
    }

    private float getUseTranscribeButtonProgress() {
        ce2 ce2Var = this.xb;
        boolean z = ce2Var.o1;
        boolean z2 = this.K4;
        if (z) {
            float f = ce2Var.L1;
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

    public static void o0(ImageReceiver imageReceiver) {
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

    public static rd2 v0(int i, String str, int i2, float f) {
        rd2 rd2Var = new rd2();
        rd2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, nwb.M2, i2, TextUtils.TruncateAt.END), nwb.M2, bm.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        rd2Var.d = staticLayout;
        rd2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            rd2Var.c = ((float) (rd2Var.b - Math.ceil(rd2Var.d.getLineWidth(0)))) / 2.0f;
            rd2Var.c -= (int) rd2Var.d.getLineLeft(0);
        }
        return rd2Var;
    }

    public static void z3(ld2 ld2Var, na7 na7Var, int i, boolean z) {
        StaticLayout staticLayout;
        if (na7Var != null) {
            ArrayList arrayList = na7Var.f;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    ld2Var.f(((ma7) arrayList.get(0)).e, z);
                    return;
                }
                ld2Var.b = nwb.o2;
                CharSequence charSequence = na7Var.a;
                if (charSequence == null) {
                    charSequence = "";
                }
                CharSequence charSequence2 = charSequence;
                if (i <= 0) {
                    Point point = bm.q;
                    i = Math.min(point.x, point.y);
                }
                int i2 = i;
                TextPaint textPaint = ld2Var.b;
                if (textPaint == null) {
                    textPaint = ld2Var.a;
                }
                TextPaint textPaint2 = textPaint;
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint2, i2).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
                } else {
                    staticLayout = new StaticLayout(charSequence2, textPaint2, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                ld2Var.f(staticLayout, z);
                return;
            }
        }
        ld2Var.f(null, z);
    }

    public final void A() {
        StaticLayout staticLayout;
        if (this.S5.D == 20 && (staticLayout = this.ma) != null) {
            hm hmVar = this.T0;
            this.ka = nq1.y(hmVar.N0, staticLayout.getWidth(), 2.0f, this.P6);
            this.la = nq1.y(hmVar.O0, this.ma.getHeight(), 2.0f, this.R6 + hmVar.M0);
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
                i5 = nwb.Ob;
            } else {
                i5 = nwb.Bd;
            }
            w0 = nwb.w0(i5, this.fc);
        } else {
            if (i == 0) {
                if (this.G5) {
                    if (this.S5.P3()) {
                        i3 = nwb.Ib;
                    } else {
                        i3 = nwb.od;
                    }
                    w0 = nwb.w0(i3, this.fc);
                } else {
                    dj9 dj9Var = this.q8;
                    if (dj9Var != null) {
                        w0 = dj9Var.h();
                    } else {
                        dj9 dj9Var2 = this.s8;
                        if (dj9Var2 != null) {
                            w0 = dj9Var2.h();
                        }
                    }
                }
            }
            if (this.S5.P3()) {
                i2 = nwb.Ob;
            } else {
                i2 = nwb.Bd;
            }
            w0 = nwb.w0(i2, this.fc);
        }
        Drawable[] drawableArr = this.I2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            nd2 nd2Var = new nd2(this, i);
            td2[] td2VarArr = this.J2;
            td2VarArr[i] = nd2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.S5.P3()) {
                i4 = nwb.Ob;
            } else {
                i4 = nwb.Bd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{nwb.w0(i4, this.fc) & 436207615}), null, td2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            nwb.H1(drawable, w0 & 436207615, true);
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
        ce2 ce2Var;
        int i7;
        float f6;
        boolean z4;
        float f7;
        boolean z5;
        int i8;
        vd2 vd2Var;
        String str;
        float f8;
        float M2;
        ce2 ce2Var2;
        boolean z6;
        float f9;
        int i9;
        ce2 ce2Var3;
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
        ce2 ce2Var4;
        float f14;
        float f15;
        boolean z15;
        int i13;
        boolean z16;
        pa7 pa7Var;
        TextPaint textPaint;
        int i14;
        int i15;
        vd2 vd2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!vd2Var2.U9 || vd2Var2.M) && vd2Var2.G3()) || staticLayout == null) {
            return;
        }
        pa7 pa7Var2 = vd2Var2.S5;
        if ((!pa7Var2.Z || vd2Var2.L == null) && (i = pa7Var2.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = nwb.T2;
                if (vd2Var2.t2()) {
                    i14 = vd2Var2.S5.P3() ? nwb.jc : nwb.ee;
                } else {
                    i14 = nwb.Zc;
                }
                int w0 = nwb.w0(i14, vd2Var2.fc);
                boolean y2 = vd2Var2.y2();
                pa7 pa7Var3 = vd2Var2.S5;
                if (y2) {
                    i15 = pa7Var3.P3() ? nwb.ec : nwb.fe;
                } else {
                    i15 = pa7Var3.P3() ? nwb.jc : nwb.ee;
                }
                textPaint2.setColor(vo2.f(vd2Var2.getVideoTranscriptionProgress(), w0, nwb.w0(i15, vd2Var2.fc)));
            } else {
                boolean G3 = vd2Var2.G3();
                pa7 pa7Var4 = vd2Var2.S5;
                if (G3) {
                    if (pa7Var4.Q5()) {
                        nwb.T2.setColor(nwb.w0(nwb.Zc, vd2Var2.fc));
                    } else {
                        nwb.T2.setColor(nwb.w0(nwb.be, vd2Var2.fc));
                    }
                } else if (pa7Var4.P3()) {
                    nwb.T2.setColor(nwb.w0(z2 ? nwb.ec : nwb.jc, vd2Var2.fc));
                } else {
                    nwb.T2.setColor(nwb.w0(z2 ? nwb.fe : nwb.ee, vd2Var2.fc));
                }
            }
            if (vd2Var2.w2()) {
                nwb.T2.setColor(nwb.w0(z2 ? nwb.de : nwb.ce, vd2Var2.fc));
            }
            float f16 = vd2Var2.getTransitionParams().K1 ? vd2Var2.getTransitionParams().L1 * f : f;
            if (f16 != 1.0f) {
                nwb.T2.setAlpha((int) (textPaint.getAlpha() * f16));
            }
            canvas2.save();
            if (vd2Var2.J && !vd2Var2.G3() && !vd2Var2.w2()) {
                canvas2.translate(0.0f, bm.M(2.0f));
            }
            float f17 = vd2Var2.g7;
            ce2 ce2Var5 = vd2Var2.xb;
            if (ce2Var5.x0) {
                f17 += ce2Var5.j0;
            }
            ka7 ka7Var = vd2Var2.K;
            if (ka7Var == null || !ka7Var.m.j) {
                f4 = f2;
            } else {
                f17 -= vd2Var2.getTranslationY();
                f4 = f2 + vd2Var2.K.m.g;
            }
            float f18 = f17;
            float f19 = f4;
            if (vd2Var2.J && vd2Var2.G3()) {
                f18 += bm.M(1.0f);
            }
            float f20 = f18;
            if (ce2Var5.x0) {
                float f21 = vd2Var2.yd;
                f4 += f21;
                f19 += f21;
            }
            float f22 = f4;
            boolean P5 = vd2Var2.S5.P5();
            cd9 cd9Var = vd2Var2.N;
            if (P5) {
                cd9Var.getClass();
            }
            if (ce2Var5.U0) {
                f19 = j07.B(1.0f, ce2Var5.L1, ce2Var5.Z0, f19);
            }
            float f23 = f19;
            boolean G32 = vd2Var2.G3();
            RectF rectF2 = vd2Var2.e4;
            hm hmVar = vd2Var2.T0;
            if (G32) {
                if (vd2Var2.z7) {
                    i10 = vd2Var2.t2() ? vd2Var2.getCommentButtonHeight() : bm.M(41.3f);
                } else {
                    i10 = 0;
                }
                int i16 = -i10;
                if (vd2Var2.S5.Q5()) {
                    b2 = vd2Var2.b2("paintChatActionBackground");
                } else {
                    b2 = vd2Var2.b2("paintChatTimeBackground");
                }
                int alpha = b2.getAlpha();
                float f24 = f16;
                nwb.T2.setAlpha((int) (vd2Var2.m4 * 255.0f * f24));
                pa7 pa7Var5 = vd2Var2.S5;
                if (pa7Var5 == null || pa7Var5.D != 4) {
                    f11 = f20;
                    f12 = f24;
                } else {
                    float f25 = hmVar.G() ? 1.0f : hmVar.i1;
                    if (!hmVar.E()) {
                        f25 = 0.0f;
                    }
                    f11 = f20;
                    f12 = bm.U1(0.35f, 1.0f, f25);
                }
                pa7 pa7Var6 = vd2Var2.S5;
                if (pa7Var6 != null && pa7Var6.B0) {
                    om omVar = vd2Var2.l0;
                    f12 *= omVar == null ? 0.0f : omVar.e();
                }
                b2.setAlpha((int) kwb.C(alpha, vd2Var2.m4, f12, 0.6f));
                if (vd2Var2.e4()) {
                    int M4 = bm.M(8.0f);
                    int i17 = bna.T0;
                    if (i17 > 2) {
                        i17 -= 2;
                    }
                    M3 = Math.min(M4, bm.M(i17));
                    z13 = bna.T0 >= 10;
                    i2 = 2;
                } else {
                    byte b = vd2Var2.L1;
                    if (b != 7 && b != 6 && vd2Var2.S5.D != 19) {
                        int[] iArr = hmVar.X0;
                        i2 = 2;
                        M3 = Math.min(bm.M(8.0f), Math.max(iArr[2], iArr[3]));
                        z13 = bna.T0 >= 10;
                    } else {
                        i2 = 2;
                        int M5 = bm.M(4.0f);
                        pa7 pa7Var7 = vd2Var2.S5;
                        M3 = M5 + ((pa7Var7 == null || !pa7Var7.N2()) ? 0 : bm.M(8.0f));
                        z13 = false;
                    }
                }
                pa7 pa7Var8 = vd2Var2.S5;
                float M6 = f22 + ((pa7Var8 == null || !pa7Var8.N2()) ? 0 : bm.M(-6.0f));
                if (vd2Var2.i0 != 0) {
                    M6 -= bm.M(18.0f);
                }
                float M7 = M6 - bm.M(z13 ? 6.0f : 4.0f);
                pa7 pa7Var9 = vd2Var2.S5;
                float M8 = (pa7Var9 == null || !pa7Var9.N2()) ? 0.0f : bm.M(2.0f);
                float f26 = f12;
                float f27 = M6;
                if (vd2Var2.L1 != 7 || ((pa7Var = vd2Var2.S5) != null && pa7Var.g4())) {
                    photoBottom = vd2Var2.getPhotoBottom() + vd2Var2.v0;
                } else {
                    photoBottom = f11 - ((1.0f - vd2Var2.getVideoTranscriptionProgress()) * (cd9Var.i(ce2Var5.L1) + bm.M(vd2Var2.J ? 4.0f : 5.0f)));
                }
                float f28 = photoBottom;
                float M9 = f28 - bm.M(23.0f);
                float max = Math.max(bm.M(17.0f), nwb.T2.getTextSize() + bm.M(5.0f));
                float f29 = M7 - M8;
                float f30 = M8 + M7 + f3;
                int i18 = z13 ? 12 : 8;
                if (vd2Var2.S5.P3()) {
                    i11 = i18;
                    i12 = (vd2Var2.S5.D == 19 ? 4 : 0) + 20;
                } else {
                    i11 = i18;
                    i12 = 0;
                }
                rectF2.set(f29, M9, f30 + bm.M(i11 + i12), M9 + max);
                ti5 ti5Var = vd2Var2.Z5;
                if (ti5Var != null) {
                    ti5Var.c(canvas2, rectF2, M3);
                } else if (!pa7.b4(vd2Var2.S5.k)) {
                    if (vd2Var2.S5.u2() && vd2Var2.S5.D != 5) {
                        vd2Var2.D4.rewind();
                        float f31 = M3;
                        vd2Var2.D4.addRoundRect(rectF2, f31, f31, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(vd2Var2.D4);
                        ImageReceiver imageReceiver = vd2Var2.S5.n5() ? hmVar : vd2Var2.U0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.h(canvas2, null);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint b22 = vd2Var2.b2("paintChatTimeBackground");
                        int alpha3 = b22.getAlpha();
                        b22.setAlpha((int) (alpha3 * vd2Var2.n4 * 0.4f));
                        canvas2.drawRoundRect(rectF2, f31, f31, b22);
                        b22.setAlpha(alpha3);
                    } else {
                        vd2Var2.x();
                        float f32 = M3;
                        canvas2.drawRoundRect(rectF2, f32, f32, b2);
                        if (b2 == vd2Var2.b2("paintChatActionBackground") && vd2Var2.h2()) {
                            int alpha4 = nwb.h2.getAlpha();
                            nwb.h2.setAlpha((int) (alpha4 * vd2Var2.m4 * f26));
                            canvas2.drawRoundRect(rectF2, f32, f32, nwb.h2);
                            nwb.h2.setAlpha(alpha4);
                        }
                    }
                }
                b2.setAlpha(alpha);
                float f33 = -staticLayout.getLineLeft(0);
                pa7 pa7Var10 = vd2Var2.S5;
                float M10 = f33 + ((pa7Var10 == null || !pa7Var10.N2()) ? 0 : bm.M(-6.0f));
                if (vd2Var2.S5.P5()) {
                    cd9Var.getClass();
                }
                if ((!we2.T(vd2Var2.za) || vd2Var2.za.megagroup) && (vd2Var2.S5.k.flags & 1024) == 0 && vd2Var2.va == null && !vd2Var2.s6) {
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
                    float lineWidth = (vd2Var2.P9 - staticLayout.getLineWidth(0)) + M10;
                    cd9Var.getClass();
                    int b3 = ce2Var5.b();
                    int i19 = ce2Var5.b2;
                    if (i19 >= 0 && i19 != b3 && !vd2Var2.Ib) {
                        vd2Var2.B0(i19, b3, z);
                    }
                    boolean z17 = vd2Var2.Ib;
                    if (z17) {
                        b3 = vd2Var2.Fb;
                    }
                    boolean z18 = (b3 & 4) != 0;
                    boolean z19 = (b3 & 8) != 0;
                    if (z17) {
                        int i20 = vd2Var2.Gb;
                        if ((i20 & 4) != 0) {
                            i13 = i20;
                            z16 = true;
                        } else {
                            i13 = i20;
                            z16 = false;
                        }
                        boolean z20 = (i13 & 8) != 0;
                        float f34 = i16;
                        ce2Var4 = ce2Var5;
                        f14 = lineWidth;
                        rectF = rectF2;
                        float f35 = f11;
                        c = 6;
                        c3 = 4;
                        z14 = false;
                        i5 = i16;
                        c2 = 7;
                        vd2Var2.S0(canvas2, z16, z20, f35, f24, f34, f27, 1.0f - vd2Var2.Hb, z2);
                        boolean z21 = z16;
                        boolean z22 = z20;
                        boolean z23 = z18;
                        boolean z24 = z19;
                        vd2Var2.S0(canvas, z23, z24, f35, f24, f34, f27, vd2Var2.Hb, z2);
                        f20 = f35;
                        f15 = f27;
                        z15 = z23;
                        f16 = f24;
                        if (!vd2Var2.S5.P3()) {
                            if (!z21 && !z22) {
                                vd2Var2.C1(canvas, f16, f34, f15, 1.0f - vd2Var2.Hb, z2);
                            }
                            if (!z15 && !z24) {
                                vd2Var2.C1(canvas, f16, f34, f15, vd2Var2.Hb, z2);
                            }
                        }
                    } else {
                        ce2Var4 = ce2Var5;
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
                        if (!vd2Var2.S5.P3() && !z25 && !z26) {
                            vd2Var2.C1(canvas, f24, i5, f27, 1.0f, z2);
                        }
                        vd2Var2 = this;
                        vd2Var2.S0(canvas, z25, z26, f36, f24, i5, f27, 1.0f, z2);
                        f20 = f36;
                        f15 = f27;
                        z15 = z25;
                        f16 = f24;
                    }
                    if (vd2Var2.S5.P3()) {
                        canvas2 = canvas;
                        vd2Var2.C1(canvas2, f16, i5, f15, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    ce2Var5 = ce2Var4;
                    ce2Var5.b2 = ce2Var4.b();
                    if (z15 && z && vd2Var2.getParent() != null) {
                        ((View) vd2Var2.getParent()).invalidate();
                    }
                    f13 = f14;
                }
                canvas2.save();
                float f37 = f23 + f13;
                vd2Var2.M9 = f37;
                float M11 = (f28 - bm.M(7.3f)) - staticLayout.getHeight();
                vd2Var2.N9 = M11;
                canvas2.translate(f37, M11);
                staticLayout.draw(canvas2);
                canvas2.restore();
                nwb.T2.setAlpha(255);
                z3 = z13;
                i8 = z14;
            } else {
                rectF = rectF2;
                i2 = 2;
                c = 6;
                c2 = 7;
                c3 = 4;
                if (vd2Var2.S5.r4()) {
                    i4 = -bm.M(48.0f);
                    if (vd2Var2.e7) {
                        i4 -= bm.M(4.0f);
                    }
                } else {
                    if (vd2Var2.z7) {
                        i3 = vd2Var2.t2() ? vd2Var2.getCommentButtonHeight() : bm.M(43.0f);
                    } else {
                        i3 = 0;
                    }
                    i4 = -i3;
                }
                i5 = i4;
                if (vd2Var2.w2()) {
                    M = vd2Var2.getCompactNameTimeY();
                } else {
                    M = ((f20 - bm.M((vd2Var2.F || vd2Var2.E) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i5;
                }
                float f38 = -staticLayout.getLineLeft(0);
                if (vd2Var2.S5.P5()) {
                    cd9Var.getClass();
                }
                if ((!we2.T(vd2Var2.za) || vd2Var2.za.megagroup) && (vd2Var2.S5.k.flags & 1024) == 0 && vd2Var2.va == null && !ce2Var5.G && !vd2Var2.s6 && !ce2Var5.C) {
                    i6 = 0;
                    f5 = M;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f38;
                    cd9Var.getClass();
                    int b4 = ce2Var5.b();
                    int i21 = ce2Var5.b2;
                    if (i21 >= 0 && i21 != b4 && !vd2Var2.Ib) {
                        vd2Var2.B0(i21, b4, z);
                    }
                    boolean z27 = vd2Var2.Ib;
                    if (z27) {
                        b4 = vd2Var2.Fb;
                    }
                    boolean z28 = (b4 & 4) != 0;
                    boolean z29 = (b4 & 8) != 0;
                    if (z27) {
                        int i22 = vd2Var2.Gb;
                        boolean z30 = (i22 & 4) != 0;
                        if ((i22 & 8) != 0) {
                            f7 = M;
                            z5 = true;
                        } else {
                            f7 = M;
                            z5 = false;
                        }
                        float f39 = i5;
                        ce2Var = ce2Var5;
                        i7 = 0;
                        f5 = f7;
                        float f40 = f16;
                        boolean z31 = z30;
                        vd2Var2.S0(canvas2, z31, z5, f20, f40, f39, f22, 1.0f - vd2Var2.Hb, z2);
                        boolean z32 = z5;
                        boolean z33 = z28;
                        boolean z34 = z29;
                        vd2Var2.S0(canvas, z33, z34, f20, f40, f39, f22, vd2Var2.Hb, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z33;
                        f16 = f40;
                        if (!vd2Var2.S5.P3()) {
                            if (!z31 && !z32) {
                                vd2Var2.C1(canvas, f16, f39, f6, 1.0f - vd2Var2.Hb, z2);
                            }
                            if (!z4 && !z34) {
                                vd2Var2.C1(canvas, f16, f39, f6, vd2Var2.Hb, z2);
                            }
                        }
                    } else {
                        ce2Var = ce2Var5;
                        i7 = 0;
                        boolean z35 = z28;
                        boolean z36 = z29;
                        f5 = M;
                        if (!vd2Var2.S5.P3() && !z35 && !z36) {
                            vd2Var2.C1(canvas, f16, i5, f22, 1.0f, z2);
                        }
                        vd2Var2 = this;
                        float f41 = f16;
                        vd2Var2.S0(canvas, z35, z36, f20, f41, i5, f22, 1.0f, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z35;
                        f16 = f41;
                    }
                    if (vd2Var2.S5.P3()) {
                        canvas2 = canvas;
                        vd2Var2.C1(canvas2, f16, i5, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    ce2Var5 = ce2Var;
                    ce2Var5.b2 = ce2Var.b();
                    if (z4 && z && vd2Var2.getParent() != null) {
                        ((View) vd2Var2.getParent()).invalidate();
                    }
                    f38 = lineWidth2;
                    i6 = i7;
                }
                canvas2.save();
                if (ce2Var5.U0 && ce2Var5.L1 != 1.0f) {
                    if (ce2Var5.V0 != null) {
                        canvas2.translate(f23 + f38, f5);
                        int alpha5 = nwb.T2.getAlpha();
                        nwb.T2.setAlpha((int) (alpha5 * ce2Var5.L1));
                        ce2Var5.V0.draw(canvas2);
                        nwb.T2.setAlpha(alpha5);
                        ce2Var5.W0.draw(canvas2);
                    } else {
                        int alpha6 = nwb.T2.getAlpha();
                        canvas2.save();
                        canvas2.translate(ce2Var5.h1 + f38, f5);
                        float f42 = alpha6;
                        nwb.T2.setAlpha((int) ((1.0f - ce2Var5.L1) * f42));
                        ce2Var5.W0.draw(canvas2);
                        canvas2.restore();
                        canvas2.translate(f23 + f38, f5);
                        nwb.T2.setAlpha((int) (f42 * ce2Var5.L1));
                        staticLayout.draw(canvas2);
                        nwb.T2.setAlpha(alpha6);
                    }
                } else {
                    float f43 = f23 + f38;
                    vd2Var2.M9 = f43;
                    vd2Var2.N9 = f5;
                    canvas2.translate(f43, f5);
                    staticLayout.draw(canvas2);
                }
                canvas2.restore();
                z3 = i6 == 1 ? 1 : 0;
                i8 = i6;
            }
            int i23 = i5;
            if (vd2Var2.S5.P3()) {
                int b5 = ce2Var5.b();
                int i24 = ce2Var5.b2;
                if (i24 >= 0 && i24 != b5 && !vd2Var2.Ib) {
                    vd2Var2.B0(i24, b5, z);
                }
                if (vd2Var2.Ib) {
                    b5 = vd2Var2.Fb;
                }
                int i25 = (b5 & 1) != 0 ? true : i8;
                int i26 = (b5 & 2) != 0 ? true : i8;
                if ((b5 & 4) != 0) {
                    ce2Var2 = ce2Var5;
                    z6 = true;
                } else {
                    ce2Var2 = ce2Var5;
                    z6 = i8;
                }
                boolean z37 = (b5 & 8) != 0 ? true : i8;
                if (vd2Var2.Wc != 0.0f) {
                    canvas2.save();
                    f9 = 0.0f;
                    canvas2.translate(0.0f, vd2Var2.Wc);
                    i9 = 1;
                } else {
                    f9 = 0.0f;
                    i9 = i8;
                }
                if (vd2Var2.Ib) {
                    int i27 = vd2Var2.Gb;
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
                        ce2Var3 = ce2Var2;
                        f8 = f9;
                        z6 = z9;
                        str = "paintChatTimeBackground";
                        vd2Var2.y1(canvas2, i25, z7, z6, z11, f10, z3, i23, f20, vd2Var2.Hb, true, z2);
                    } else {
                        ce2Var3 = ce2Var2;
                        f8 = f9;
                        boolean z39 = z7;
                        boolean z40 = i25;
                        str = "paintChatTimeBackground";
                        float f44 = i23;
                        vd2Var2.y1(canvas, z8, z38, z10, z12, f10, z3, f44, f20, 1.0f - vd2Var2.Hb, false, z2);
                        z6 = z9;
                        vd2Var2.y1(canvas, z40, z39, z6, z11, f10, z3, f44, f20, vd2Var2.Hb, false, z2);
                    }
                    vd2Var = this;
                    canvas2 = canvas;
                } else {
                    ce2Var3 = ce2Var2;
                    f8 = f9;
                    str = "paintChatTimeBackground";
                    canvas2 = canvas;
                    y1(canvas2, i25, i26, z6, z37, f16, z3, i23, f20, 1.0f, false, z2);
                    vd2Var = this;
                }
                if (i9 != 0) {
                    canvas2.restore();
                }
                ce2Var3.b2 = ce2Var3.b();
                if (z && z6 && vd2Var.getParent() != null) {
                    ((View) vd2Var.getParent()).invalidate();
                }
            } else {
                vd2Var = vd2Var2;
                str = "paintChatTimeBackground";
                f8 = 0.0f;
            }
            canvas2.restore();
            if (vd2Var.ma != null) {
                if (vd2Var.ka == f8 || vd2Var.la == f8) {
                    vd2Var.A();
                }
                vd2Var.qa.rewind();
                RectF rectF3 = bm.P;
                rectF3.set(hmVar.L0, hmVar.M0, hmVar.w(), hmVar.x());
                int[] iArr2 = hmVar.X0;
                float f45 = iArr2[i8];
                float[] fArr = vd2Var.ra;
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
                Path path = vd2Var.qa;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF3, fArr, direction);
                canvas2.save();
                canvas2.clipPath(vd2Var.qa);
                vd2Var.qa.rewind();
                rectF3.set(vd2Var.ka - bm.M(12.0f), vd2Var.la - bm.M(8.0f), vd2Var.ka + nwb.L3.getIntrinsicWidth() + bm.M(14.0f) + vd2Var.ma.getWidth() + bm.M(12.0f), vd2Var.la + vd2Var.ma.getHeight() + bm.M(8.0f));
                vd2Var.qa.addRoundRect(rectF3, bm.M(32.0f), bm.M(32.0f), direction);
                canvas2.clipPath(vd2Var.qa, Region.Op.DIFFERENCE);
                if (vd2Var.fa == null) {
                    wxa wxaVar = vd2Var.pa;
                    if (wxaVar == null) {
                        wxaVar = new wxa();
                        vd2Var.pa = wxaVar;
                    }
                    wxaVar.h(vo2.o(-1, 82));
                    vd2Var.pa.setBounds((int) hmVar.L0, (int) hmVar.M0, (int) hmVar.w(), (int) hmVar.x());
                    vd2Var.pa.draw(canvas2);
                }
                vd2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, vd2Var.getWidth(), vd2Var.getHeight(), (int) (vd2Var.ja * 255.0f), 31);
                int alpha7 = nwb.i2.getAlpha();
                nwb.i2.setAlpha((int) (alpha7 * 0.7f));
                canvas.drawRoundRect(rectF3, bm.M(32.0f), bm.M(32.0f), nwb.i2);
                nwb.i2.setAlpha(alpha7);
                canvas.translate(vd2Var.ka + bm.M(4.0f), vd2Var.la);
                Drawable drawable = nwb.L3;
                int i28 = i8;
                drawable.setBounds(i28, i28, drawable.getIntrinsicWidth(), nwb.L3.getIntrinsicHeight());
                nwb.L3.draw(canvas);
                canvas.translate(nwb.L3.getIntrinsicWidth() + bm.M(6.0f), f8);
                vd2Var.ma.draw(canvas);
                canvas.restore();
                if (vd2Var.p2 != null && hmVar.R0 && vd2Var.z2 == 0) {
                    int i29 = bna.T0;
                    int i30 = i2;
                    if (i29 > i30) {
                        M2 = bm.M(i29 - i30);
                        z3 = bna.T0 < 10 ? i28 : true;
                    } else {
                        M2 = bm.M(i29);
                    }
                    int M12 = (int) (hmVar.L0 + bm.M(9.0f));
                    int M13 = (int) (hmVar.M0 + bm.M(6.0f));
                    RectF rectF4 = rectF;
                    rectF4.set(M12 - bm.M(4.0f), M13 - bm.M(1.5f), bm.M(z3 ? 2.0f : f8) + bm.M(4.0f) + vd2Var.Y1 + M12, bm.M(1.5f) + vd2Var.p2.getHeight() + M13);
                    canvas.drawRoundRect(rectF4, M2, M2, vd2Var.b2(str));
                    canvas.save();
                    if (!z3) {
                        i30 = i28;
                    }
                    canvas.translate(M12 + i30, M13);
                    vd2Var.p2.draw(canvas);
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
            N();
            if (z) {
                invalidate();
            }
        }
        hm hmVar = this.T0;
        float f4 = f - hmVar.M0;
        float measuredHeight = f2 - (getMeasuredHeight() - hmVar.x());
        float f5 = hmVar.O0;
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
        hmVar.B1 = z2;
    }

    public final int B() {
        if (this.v1) {
            return 4;
        }
        return 8;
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
        this.Jb.setInterpolator(t63.f);
        this.Gb = i;
        this.Fb = i2;
        this.Jb.addUpdateListener(new l30((byte) 2, this, z));
        this.Jb.addListener(new a8((byte) 18, this, z));
        this.Ib = true;
        this.Jb.start();
    }

    public final void B1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.B1(android.graphics.Canvas, int):void");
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
        bt9 bt9Var;
        ce2 ce2Var;
        ma7 ma7Var;
        pa7 pa7Var;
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
        if ((!this.K5.isEmpty() || (this.s != null && (pa7Var = this.S5) != null && pa7Var.D == 27)) && this.qb != f2) {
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
        pa7 pa7Var2 = this.S5;
        if (pa7Var2 != null && pa7Var2.B2 != null) {
            int i11 = i - this.t0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.S5.B2.size();
                ce2Var = this.xb;
                if (i12 >= size || ((ma7) this.S5.B2.get(i12)).r(this.S5.B2, ce2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.S5.B2.size()) {
                float r = ((ma7) this.S5.B2.get(i13)).r(this.S5.B2, ce2Var);
                float l = ma7Var.f + r + ma7Var.l(ce2Var) + ma7Var.h;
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
                        wm wmVar = (wm) this.Pa.a.get(i17);
                        if (wmVar != null && wmVar.n) {
                            float y = (0.0f - getY()) - wmVar.r;
                            float y2 = (this.h - getY()) - wmVar.r;
                            Rect rect = wmVar.e;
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
        pa7 pa7Var3 = this.S5;
        if (pa7Var3 != null && (bt9Var = pa7Var3.y2) != null) {
            ArrayList arrayList = bt9Var.g;
            int i18 = i - this.t0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                xr9 xr9Var = (xr9) arrayList.get(i21);
                if (xr9Var.T || xr9Var.U) {
                    float f4 = xr9Var.P;
                    float f5 = i18 + i2;
                    if (p2(f4, xr9Var.J() + f4, i18, f5)) {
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
                ud2 ud2Var = (ud2) arrayList2.get(i24);
                int i25 = ud2Var.b + this.jb;
                if (p2(i25, i25 + ud2Var.c, this.Ec, i10 + this.Gc)) {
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
            if (Math.abs(this.i9 - Math.max(Math.min(bm.M(4.0f) + (-this.Fc), this.g9 - bm.M(42.0f)), bm.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        cd9 cd9Var = this.N;
        int i26 = cd9Var.c;
        boolean p2 = p2(i26, i26 + cd9Var.m, this.Ec, i9 + this.Gc);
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
        pa7 pa7Var;
        pd2 pd2Var;
        TLRPC.WebPage webPage;
        TLRPC.User user;
        TLRPC.MessageMedia messageMedia;
        if (this.S5.u2() && !this.S5.n5()) {
            pa7 pa7Var2 = this.S5;
            if (!pa7Var2.O0) {
                if (this.hb != null && pa7Var2.p4()) {
                    this.hb.W0(this);
                    return;
                } else {
                    J3(this.g1, this.h1);
                    return;
                }
            }
        }
        pa7 pa7Var3 = this.S5;
        int i = pa7Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = pa7Var3.k;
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
                            this.hb.V1(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !pa7Var3.N2()) {
            pa7 pa7Var4 = this.S5;
            int i3 = pa7Var4.D;
            if (i3 == 12) {
                long j = pa7.o1(pa7Var4.k).user_id;
                if (j != 0) {
                    user = xi7.s1(this.c6).X1(Long.valueOf(j));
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
                    this.hb.k2(this, this.S5);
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
                this.hb.q0(this, this.g1, this.h1, false);
            } else if (this.L1 != 4 && !pa7Var4.E2(true)) {
                pa7 pa7Var5 = this.S5;
                int i5 = pa7Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.L1;
                    if (b == 1) {
                        if (this.Q3 == -1) {
                            this.hb.q0(this, this.g1, this.h1, false);
                            return;
                        }
                        return;
                    } else if (pa7Var5.a1 != null) {
                        pd2 pd2Var2 = this.hb;
                        if (pd2Var2 != null) {
                            pd2Var2.q0(this, this.g1, this.h1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.Q3 == -1 && (webPage = pa7.o1(pa7Var5.k).webpage) != null) {
                            String str = webPage.embed_url;
                            if (str != null && str.length() != 0) {
                                this.hb.v1(this.S5, webPage.embed_url, webPage.site_name, webPage.description, webPage.url, webPage.embed_width, webPage.embed_height);
                                return;
                            } else {
                                v11.u(getContext(), webPage.url);
                                return;
                            }
                        }
                        return;
                    } else if (this.T1) {
                        if (this.Q3 == -1) {
                            this.hb.q0(this, this.g1, this.h1, false);
                            return;
                        }
                        return;
                    } else if (Build.VERSION.SDK_INT >= 26 && (pd2Var = this.hb) != null) {
                        if (i5 == 16) {
                            pd2Var.u(this, 0.0f, 0.0f);
                            return;
                        } else {
                            pd2Var.b2(this, this.U3, this.V3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.hb.q0(this, this.g1, this.h1, false);
            } else if (this.Q3 != -1 && (!this.y1 || (!this.J5 && (((pa7Var = this.S5) == null || !pa7Var.E2(true)) && (!bna.w0 || !this.B1))))) {
                if (this.y1) {
                    D0(true);
                    return;
                }
                int i6 = this.Q3;
                if (i6 == 0 || i6 == 3) {
                    D0(false);
                }
            } else {
                this.hb.q0(this, this.g1, this.h1, false);
            }
        } else {
            int i7 = this.Q3;
            if (i7 == -1) {
                this.hb.q0(this, this.g1, this.h1, false);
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
        float q;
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
        int alpha = nwb.T2.getAlpha();
        float c2 = c2(f2);
        StaticLayout staticLayout = this.va;
        ce2 ce2Var = this.xb;
        float f13 = 0.0f;
        if (staticLayout == null && !ce2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = ce2Var.i1;
            if (z8) {
                f5 = this.R9;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = ce2Var.G;
            d = 1.0d;
            if (z9 && ce2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && ce2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && ce2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.Nb || !ce2Var.m1) && z8 && !z3) {
                float f15 = ce2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = ce2Var.L1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            ka7 ka7Var = this.K;
            if (ka7Var != null) {
                ja7 ja7Var = ka7Var.m;
                if (ja7Var.j) {
                    f14 += ja7Var.g;
                }
            }
            if (ce2Var.x0) {
                f14 += this.yd;
            }
            boolean G3 = G3();
            pa7 pa7Var = this.S5;
            if (G3) {
                if (pa7Var.Q5()) {
                    a2 = a2("drawableMsgStickerReplies");
                } else {
                    a2 = nwb.b4;
                }
            } else if (!pa7Var.P3()) {
                if (z) {
                    a2 = nwb.R3;
                } else {
                    a2 = nwb.Q3;
                }
            } else {
                a2 = a2("drawableMsgOutReplies");
            }
            float q2 = rg0.q(a2, f14, c2, nwb.T2.getTextSize());
            if (z3) {
                f7 = ce2Var.L1 * f12;
            } else if (z4) {
                f7 = (1.0f - ce2Var.L1) * f12;
            } else {
                f7 = f12;
            }
            a2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, bh4.e(bm.M(3.0f) + q2, this.wa, 2.0f, f14), a2.getBounds().centerY());
            }
            a2.draw(canvas);
            a2.setAlpha(255);
            if (ce2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = q2;
                    nwb.T2.setAlpha((int) ((1.0d - ce2Var.L1) * alpha));
                    canvas.translate(f14 + f8 + bm.M(3.0f), c2);
                    ce2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = q2;
                }
                nwb.T2.setAlpha((int) (alpha * f7));
            } else {
                f8 = q2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + bm.M(3.0f), c2);
            StaticLayout staticLayout2 = this.va;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = ce2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.va != null) {
                f13 = f8 + this.wa + bm.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (ce2Var.G) {
                nwb.T2.setAlpha(alpha);
            }
            ce2Var.K = f14;
        }
        if (this.sa != null) {
            boolean z10 = ce2Var.i1;
            if (z10) {
                f10 = this.R9;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.Nb || !ce2Var.m1) && z10) {
                float f18 = ce2Var.L;
                float f19 = ce2Var.L1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            ka7 ka7Var2 = this.K;
            if (ka7Var2 != null) {
                ja7 ja7Var2 = ka7Var2.m;
                if (ja7Var2.j) {
                    f17 += ja7Var2.g;
                }
            }
            if (ce2Var.x0) {
                f17 += this.yd;
            }
            boolean G32 = G3();
            pa7 pa7Var2 = this.S5;
            if (G32) {
                if (pa7Var2.Q5()) {
                    a23 = a2("drawableMsgStickerViews");
                } else {
                    a23 = nwb.a4;
                }
            } else if (!pa7Var2.P3()) {
                if (z) {
                    a23 = nwb.N3;
                } else {
                    a23 = nwb.M3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                a23 = a2(str2);
            }
            float q3 = rg0.q(a23, f17, bm.M(1.5f) + c2, nwb.T2.getTextSize() - bm.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((bm.M(3.0f) + a23.getIntrinsicWidth()) + this.ta) / 2.0f) + f17, a23.getBounds().centerY());
            }
            a23.setAlpha((int) (f12 * 255.0f));
            a23.draw(canvas);
            a23.setAlpha(255);
            if (ce2Var.e2 != null) {
                canvas.save();
                nwb.T2.setAlpha((int) ((d - ce2Var.L1) * alpha));
                canvas.translate(f17 + q3 + bm.M(3.0f), c2);
                ce2Var.e2.draw(canvas);
                canvas.restore();
                nwb.T2.setAlpha((int) (alpha * ce2Var.L1));
            }
            canvas.save();
            canvas.translate(f17 + q3 + bm.M(3.0f), c2);
            this.sa.draw(canvas);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.ta + q3 + bm.M(f6) + f13;
            if (ce2Var.e2 != null) {
                nwb.T2.setAlpha(alpha);
            }
            ce2Var.M = f17;
        }
        boolean z11 = this.s6;
        if (!z11 && !ce2Var.C) {
            return;
        }
        boolean z12 = ce2Var.i1;
        if (z12) {
            f9 = this.R9;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = ce2Var.C;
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
            float f21 = ce2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f22 = ce2Var.L1;
                f20 = (f20 * f22) + ((1.0f - f22) * f21);
            }
        }
        ka7 ka7Var3 = this.K;
        if (ka7Var3 != null) {
            ja7 ja7Var3 = ka7Var3.m;
            if (ja7Var3.j) {
                f20 += ja7Var3.g;
            }
        }
        if (ce2Var.x0) {
            f20 += this.yd;
        }
        boolean G33 = G3();
        pa7 pa7Var3 = this.S5;
        if (G33) {
            if (pa7Var3.Q5()) {
                a22 = a2("drawableMsgStickerPinned");
            } else {
                a22 = nwb.Z3;
            }
        } else if (!pa7Var3.P3()) {
            if (z) {
                a22 = nwb.V3;
            } else {
                a22 = nwb.U3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            a22 = a2(str);
        }
        if (ce2Var.C) {
            boolean z14 = this.s6;
            float f23 = ce2Var.L1;
            float f24 = f12 * 255.0f;
            if (z14) {
                a22.setAlpha((int) (f24 * f23));
                q = rg0.q(a22, f20, c2, nwb.T2.getTextSize() + bm.M(1.0f));
            } else {
                a22.setAlpha((int) ((1.0f - f23) * f24));
                q = rg0.q(a22, f20, c2, nwb.T2.getTextSize() + bm.M(1.0f));
            }
        } else {
            a22.setAlpha((int) (f12 * 255.0f));
            q = rg0.q(a22, f20, c2, nwb.T2.getTextSize() + bm.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (q / 2.0f) + f20, a22.getBounds().centerY());
        }
        a22.draw(canvas);
        a22.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        ce2Var.D = f20;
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

    public final void C3(int r21, defpackage.pa7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.C3(int, pa7):void");
    }

    public final void D0(boolean z) {
        float f;
        pa7 pa7Var;
        pa7 pa7Var2;
        TLRPC.PhotoSize photoSize;
        String str;
        int i;
        RadialProgress2 radialProgress2;
        int i2;
        pa7 pa7Var3;
        if (this.hb != null && this.S5.p4() && this.S5.u2() && !this.S5.n5() && !this.S5.O0) {
            this.hb.W0(this);
            return;
        }
        pa7 pa7Var4 = this.S5;
        if (pa7Var4 != null && !pa7Var4.N2()) {
            this.S5.P = true;
        }
        int i3 = this.Q3;
        RadialProgress2 radialProgress22 = this.Q0;
        int i4 = this.c6;
        hm hmVar = this.T0;
        RadialProgress2 radialProgress23 = this.P0;
        if (i3 == 0 && (!this.y1 || z)) {
            byte b = this.L1;
            if (b != 3 && b != 5 && (b != 7 || (pa7Var3 = this.S5) == null || !pa7Var3.T4() || !this.S5.z0)) {
                if (z) {
                    radialProgress22.o(false, 0.0f);
                } else {
                    radialProgress23.o(false, 0.0f);
                }
                if (this.g4 != null && (hmVar.E() || this.h4 == null)) {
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
                if (pa7.S5(this.S5.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                pa7 pa7Var5 = this.S5;
                int i5 = pa7Var5.D;
                if (i5 != 1 && i5 != 20) {
                    if (i5 == 8) {
                        hf4.H(i4).Z(this.M1, this.S5, 2, 0);
                        if (this.S5.H0 > 0) {
                            y0(this.M1);
                        }
                        radialProgress2 = radialProgress23;
                    } else if (this.Nb) {
                        if (pa7Var5.l4()) {
                            hf4 H = hf4.H(i4);
                            TLRPC.Document F0 = this.S5.F0();
                            pa7 pa7Var6 = this.S5;
                            if (pa7.S5(pa7Var6.k)) {
                                i2 = 2;
                            } else {
                                i2 = 1;
                            }
                            H.Z(F0, pa7Var6, 2, i2);
                            radialProgress2 = radialProgress23;
                        } else {
                            pa7 pa7Var7 = this.S5;
                            pa7Var7.h0 = 2.0f;
                            TLRPC.Document F02 = pa7Var7.F0();
                            hmVar.r = true;
                            String str2 = str;
                            radialProgress2 = radialProgress23;
                            hmVar.Z(ws5.b(F02), null, ws5.f(photoSize, F02), str2, null, F02.size, null, this.S5, 0);
                        }
                        this.Ab = true;
                        invalidate();
                    } else {
                        radialProgress2 = radialProgress23;
                        if (i5 == 9) {
                            hf4.H(i4).Z(this.M1, this.S5, 2, 0);
                            if (this.S5.H0 > 0) {
                                y0(this.M1);
                            }
                        } else {
                            byte b2 = this.L1;
                            if (b2 == 4) {
                                hf4.H(i4).Z(this.M1, this.S5, 1, i);
                                pa7 pa7Var8 = this.S5;
                                if (pa7Var8.H0 > 0) {
                                    y0(pa7Var8.F0());
                                }
                            } else if (i5 == 0 && b2 != 0) {
                                if (b2 == 2) {
                                    hmVar.r = true;
                                    hmVar.Z(ws5.b(this.M1), null, ws5.c(this.g4, this.M1), this.k4, null, this.M1.size, null, this.S5, i);
                                    pa7 pa7Var9 = this.S5;
                                    pa7Var9.h0 = 2.0f;
                                    if (pa7Var9.H0 > 0) {
                                        y0(pa7Var9.F0());
                                    }
                                } else if (b2 == 1) {
                                    hf4.H(i4).Z(this.M1, this.S5, 2, 0);
                                } else if (b2 == 8) {
                                    hmVar.Z(ws5.b(this.M1), this.j4, ws5.c(this.g4, this.M1), "b1", null, 0L, "jpg", this.S5, 1);
                                }
                            } else {
                                hmVar.r = true;
                                hmVar.Z(ws5.f(this.g4, this.f4), this.j4, ws5.f(this.h4, this.f4), this.k4, this.i4, 0L, null, this.S5, 0);
                            }
                        }
                    }
                } else {
                    radialProgress2 = radialProgress23;
                    hmVar.r = true;
                    hmVar.Z(ws5.f(this.g4, this.f4), this.j4, ws5.f(this.h4, this.f4), this.k4, this.i4, this.g4.size, null, this.S5, i);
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
                hf4.H(i4).Z(this.M1, this.S5, 2, 0);
                this.S5.l1 = false;
            }
            if (this.hb.k2(this, this.S5)) {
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
            hmVar.r = false;
            byte b3 = this.L1;
            if (b3 != 3 && b3 != 5 && (b3 != 7 || (pa7Var2 = this.S5) == null || !pa7Var2.T4())) {
                if (this.S5.O3() && !this.y1 && (this.S5.o4() || this.S5.Z2())) {
                    if (radialProgress23.i.q != 6) {
                        this.hb.x1(this);
                        return;
                    }
                    return;
                }
                pa7 pa7Var10 = this.S5;
                pa7Var10.l1 = true;
                byte b4 = this.L1;
                if (b4 != 2 && b4 != 4 && b4 != 1 && b4 != 8) {
                    int i6 = pa7Var10.D;
                    if (i6 != 0 && i6 != 1 && i6 != 20 && i6 != 8 && i6 != 5) {
                        if (i6 == 9) {
                            hf4.H(i4).g(this.S5.F0());
                        }
                    } else {
                        vs5 z2 = vs5.z();
                        String str3 = hmVar.R;
                        if (str3 != null) {
                            z2.s.b(new zr5(z2, str3, (byte) 3));
                        }
                        hmVar.c();
                    }
                } else {
                    hf4.H(i4).g(this.M1);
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
            pa7 pa7Var11 = this.S5;
            if (pa7Var11 != null && pa7Var11.D == 23) {
                this.hb.q0(this, 0.0f, 0.0f, false);
            } else if (this.L1 == 7 && pa7Var11 != null && pa7Var11.T4()) {
                if (this.Z3 == 0) {
                    hf4.H(i4).Z(this.M1, this.S5, 2, 0);
                    this.S5.l1 = false;
                }
                if (this.hb.k2(this, this.S5)) {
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
                        pa7 pa7Var12 = MediaController.z().v0;
                        if (pa7Var12 == null || !pa7Var12.h4()) {
                            hmVar.u0 = true;
                            hmVar.w0(false);
                        }
                    } else {
                        hmVar.u0 = true;
                        hmVar.w0(false);
                    }
                    this.S5.h0 = 0.0f;
                    this.Q3 = -1;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    return;
                }
                radialProgress23.o(false, 0.0f);
                hf4.H(i4).Z(this.M1, this.S5, 2, 0);
                this.S5.l1 = false;
                this.Q3 = 4;
                radialProgress23.setIcon(getIconForCurrentState(), true, true);
                invalidate();
            }
        } else if (i3 != 3 && i3 != 0) {
            if (i3 == 4) {
                byte b6 = this.L1;
                if (b6 == 3 || b6 == 5 || (b6 == 7 && (pa7Var = this.S5) != null && pa7Var.T4())) {
                    if ((this.S5.O3() && (this.S5.o4() || this.S5.Z2())) || this.S5.n4()) {
                        pd2 pd2Var = this.hb;
                        if (pd2Var != null && radialProgress23.i.q != 6) {
                            pd2Var.x1(this);
                            return;
                        }
                        return;
                    }
                    this.S5.l1 = true;
                    hf4.H(i4).g(this.M1);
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
            pd2 pd2Var2 = this.hb;
            if (pd2Var2 != null) {
                pd2Var2.q0(this, f, f, false);
            }
        }
    }

    public final void D1(Canvas canvas, float f, Runnable runnable) {
        n97 n97Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        pa7 pa7Var = this.S5;
        if (pa7Var != null && pa7Var.S4()) {
            RadialProgress2 radialProgress2 = this.P0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            vr6 vr6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((bm.X1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * bm.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((bm.X1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * bm.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = bm.P;
            rectF3.set(rectF2);
            rectF3.inset(-bm.M(1.0f), -bm.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (y2()) {
                n97Var = this.O6;
            } else {
                n97Var = this.N6;
            }
            vr6Var.B = n97Var;
            radialProgress2.j.B = n97Var;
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
                canvas2.scale(f4, f4, rectF2.centerX(), bm.U1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.a1 == null) {
                    ia9 ia9Var = new ia9(2131624022, bm.M(32.0f), bm.M(32.0f), true, null);
                    this.a1 = ia9Var;
                    ia9Var.N(this);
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
                    i2 = nwb.w0(i3, this.fc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.b1.setColor(i2);
                this.d1.setColor(i2);
                vr6Var.a(false);
                this.b1.setShader(vr6Var.d.getShader());
                this.d1.setShader(vr6Var.d.getShader());
                rectF3.set(this.a1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.b1);
                this.a1.m(canvas, this.c1, false, 0L, 0);
                canvas.restore();
                canvas.restore();
                this.d1.setAlpha((int) (255.0f * f3));
                this.d1.setStrokeWidth(bm.M(1.66f));
                RectF rectF4 = this.e4;
                rectF4.set(rectF2);
                rectF4.inset(bm.M(3.0f), bm.M(3.0f));
                u6a u6aVar = this.G4;
                canvas.drawArc(rectF4, -90.0f, (1.0f - u6aVar.K) * (-360.0f), false, this.d1);
                h1c h1cVar = this.o5;
                if (h1cVar == null) {
                    h1cVar = new h1c();
                    this.o5 = h1cVar;
                }
                h1cVar.a((1.0f - u6aVar.K) * (-360.0f), f3, canvas, this.d1, rectF4);
                canvas2 = canvas;
            } else {
                ia9 ia9Var2 = this.a1;
                if (ia9Var2 != null) {
                    ia9Var2.y(true);
                    this.a1 = null;
                    if (this.o5 != null) {
                        this.o5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, bm.M((f * 1.5f) + 10.0f) * f, this.Z0);
            canvas2.restore();
            if (this.Y0 == null) {
                zc1 zc1Var = new zc1(3);
                this.Y0 = zc1Var;
                z = false;
                zc1Var.g(-1, 0, 0);
                zc1 zc1Var2 = this.Y0;
                zc1Var2.i = 14.0f;
                zc1Var2.e(10.0f);
                this.Y0.a.setStrokeWidth(bm.O(1.5f));
                z2 = true;
                this.Y0.f(1, false, false);
                this.Y0.j = -bm.O(0.33f);
                this.Y0.k = bm.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            zc1 zc1Var3 = this.Y0;
            zc1Var3.i = f * 14.0f;
            zc1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - bm.M(10.0f), sin - bm.M(10.0f), bm.M(10.0f) + cos, bm.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, bm.M(10.0f) * f, paint);
            zc1 zc1Var4 = this.Y0;
            if (bm.B(paint.getColor()) <= 0.8f) {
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

    public final void D3() {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.S5.P3()) {
            TextPaint textPaint = nwb.o2;
            int i5 = nwb.Wc;
            textPaint.setColor(nwb.w0(i5, this.fc));
            nwb.x2.setColor(nwb.w0(i5, this.fc));
            nwb.p2.setColor(nwb.w0(i5, this.fc));
            nwb.q2.setColor(nwb.w0(i5, this.fc));
            nwb.r2.setColor(nwb.w0(i5, this.fc));
            TextPaint textPaint2 = nwb.x2;
            TextPaint textPaint3 = nwb.Z2;
            TextPaint textPaint4 = nwb.a3;
            TextPaint textPaint5 = nwb.o2;
            TextPaint textPaint6 = nwb.p2;
            TextPaint textPaint7 = nwb.q2;
            TextPaint textPaint8 = nwb.r2;
            int w0 = nwb.w0(nwb.Yc, this.fc);
            textPaint8.linkColor = w0;
            textPaint7.linkColor = w0;
            textPaint6.linkColor = w0;
            textPaint5.linkColor = w0;
            textPaint4.linkColor = w0;
            textPaint3.linkColor = w0;
            textPaint2.linkColor = w0;
        } else {
            TextPaint textPaint9 = nwb.o2;
            int i6 = nwb.Vc;
            textPaint9.setColor(nwb.w0(i6, this.fc));
            nwb.x2.setColor(nwb.w0(i6, this.fc));
            nwb.p2.setColor(nwb.w0(i6, this.fc));
            nwb.q2.setColor(nwb.w0(i6, this.fc));
            nwb.r2.setColor(nwb.w0(i6, this.fc));
            TextPaint textPaint10 = nwb.x2;
            TextPaint textPaint11 = nwb.Z2;
            TextPaint textPaint12 = nwb.a3;
            TextPaint textPaint13 = nwb.o2;
            TextPaint textPaint14 = nwb.p2;
            TextPaint textPaint15 = nwb.q2;
            TextPaint textPaint16 = nwb.r2;
            int w02 = nwb.w0(nwb.Xc, this.fc);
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
            kd2 kd2Var = this.F4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.S5.P3()) {
                        int w03 = nwb.w0(nwb.nc, this.fc);
                        int w04 = nwb.w0(nwb.oc, this.fc);
                        int i7 = nwb.qc;
                        kd2Var.f(w03, w04, nwb.w0(i7, this.fc), nwb.w0(i7, this.fc), nwb.w0(nwb.pc, this.fc));
                    } else if (this.Q1 && this.q8 != null) {
                        int b2 = nwb.b(nwb.w0(nwb.le, this.fc), this.q8.h());
                        int b3 = nwb.b(nwb.w0(nwb.me, this.fc), this.q8.h());
                        int i8 = nwb.oe;
                        kd2Var.f(b2, b3, nwb.b(nwb.w0(i8, this.fc), this.q8.h()), nwb.b(nwb.w0(i8, this.fc), this.q8.h()), nwb.b(nwb.w0(nwb.ne, this.fc), this.q8.h()));
                    } else {
                        int w05 = nwb.w0(nwb.le, this.fc);
                        int w06 = nwb.w0(nwb.me, this.fc);
                        int i9 = nwb.oe;
                        kd2Var.f(w05, w06, nwb.w0(i9, this.fc), nwb.w0(i9, this.fc), nwb.w0(nwb.ne, this.fc));
                    }
                }
            } else {
                boolean P3 = this.S5.P3();
                u6a u6aVar = this.G4;
                if (P3) {
                    int w07 = nwb.w0(nwb.rc, this.fc);
                    int w08 = nwb.w0(nwb.tc, this.fc);
                    int w09 = nwb.w0(nwb.sc, this.fc);
                    u6aVar.p = w07;
                    u6aVar.q = w08;
                    u6aVar.r = w09;
                    int w010 = nwb.w0(nwb.nc, this.fc);
                    int w011 = nwb.w0(nwb.oc, this.fc);
                    int i10 = nwb.qc;
                    kd2Var.f(w010, w011, nwb.w0(i10, this.fc), nwb.w0(i10, this.fc), nwb.w0(nwb.pc, this.fc));
                } else if (this.Q1 && this.q8 != null) {
                    int b4 = nwb.b(nwb.w0(nwb.pe, this.fc), this.q8.h());
                    int b5 = nwb.b(nwb.w0(nwb.re, this.fc), this.q8.h());
                    int b6 = nwb.b(nwb.w0(nwb.qe, this.fc), this.q8.h());
                    u6aVar.p = b4;
                    u6aVar.q = b5;
                    u6aVar.r = b6;
                    int b7 = nwb.b(nwb.w0(nwb.le, this.fc), this.q8.h());
                    int b8 = nwb.b(nwb.w0(nwb.me, this.fc), this.q8.h());
                    int i11 = nwb.oe;
                    kd2Var.f(b7, b8, nwb.b(nwb.w0(i11, this.fc), this.q8.h()), nwb.b(nwb.w0(i11, this.fc), this.q8.h()), nwb.b(nwb.w0(nwb.ne, this.fc), this.q8.h()));
                } else {
                    int w012 = nwb.w0(nwb.pe, this.fc);
                    int w013 = nwb.w0(nwb.re, this.fc);
                    int w014 = nwb.w0(nwb.qe, this.fc);
                    u6aVar.p = w012;
                    u6aVar.q = w013;
                    u6aVar.r = w014;
                    int w015 = nwb.w0(nwb.le, this.fc);
                    int w016 = nwb.w0(nwb.me, this.fc);
                    int i12 = nwb.oe;
                    kd2Var.f(w015, w016, nwb.w0(i12, this.fc), nwb.w0(i12, this.fc), nwb.w0(nwb.ne, this.fc));
                }
            }
        }
        pa7 pa7Var = this.S5;
        if (pa7Var.D == 5) {
            TextPaint textPaint17 = nwb.T2;
            if (t2()) {
                if (this.S5.P3()) {
                    i3 = nwb.jc;
                } else {
                    i3 = nwb.ee;
                }
            } else {
                i3 = nwb.Zc;
            }
            int w017 = nwb.w0(i3, this.fc);
            boolean y2 = y2();
            pa7 pa7Var2 = this.S5;
            if (y2) {
                if (pa7Var2.P3()) {
                    i4 = nwb.ec;
                } else {
                    i4 = nwb.fe;
                }
            } else if (pa7Var2.P3()) {
                i4 = nwb.jc;
            } else {
                i4 = nwb.ee;
            }
            textPaint17.setColor(vo2.f(getVideoTranscriptionProgress(), w017, nwb.w0(i4, this.fc)));
        } else if (this.E6) {
            if (pa7Var.Q5()) {
                nwb.T2.setColor(nwb.w0(nwb.Zc, this.fc));
            } else {
                nwb.T2.setColor(nwb.w0(nwb.be, this.fc));
            }
        } else if (pa7Var.P3()) {
            TextPaint textPaint18 = nwb.T2;
            if (y2()) {
                i2 = nwb.ec;
            } else {
                i2 = nwb.jc;
            }
            textPaint18.setColor(nwb.w0(i2, this.fc));
        } else {
            TextPaint textPaint19 = nwb.T2;
            if (y2()) {
                i = nwb.fe;
            } else {
                i = nwb.ee;
            }
            textPaint19.setColor(nwb.w0(i, this.fc));
        }
    }

    public final boolean E(MotionEvent motionEvent) {
        RectF rectF;
        pd2 pd2Var;
        pg0 pg0Var;
        boolean z = false;
        if (this.o9 != null && (rectF = this.r9) != null && (this.ya != null || this.za != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) O1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.o9.getText());
                tn0[] tn0VarArr = (tn0[]) spannableString.getSpans(0, spannableString.length(), tn0.class);
                if (contains && tn0VarArr != null && tn0VarArr.length > 0) {
                    z = true;
                }
                this.Z2 = z;
                if (z && (pg0Var = this.b3) != null) {
                    pg0Var.setHotspot((int) motionEvent.getX(), (int) O1(motionEvent));
                    this.b3.setState(this.M2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.Z2 && (pd2Var = this.hb) != null) {
                    pd2Var.k(this);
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

    public final void E0() {
        int i;
        int i2;
        int i3 = this.Z3;
        int i4 = this.c6;
        RadialProgress2 radialProgress2 = this.P0;
        if (i3 == 0) {
            this.Z3 = 1;
            radialProgress2.o(false, 0.0f);
            pa7 pa7Var = this.S5;
            if (pa7Var != null && !pa7Var.N2()) {
                this.S5.P = true;
            }
            byte b = this.L1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    y0(this.M1);
                    hf4 H = hf4.H(i4);
                    TLRPC.Document document = this.M1;
                    pa7 pa7Var2 = this.S5;
                    if (pa7.S5(pa7Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    H.Z(document, pa7Var2, 2, i2);
                    this.S5.l1 = false;
                }
            } else {
                hf4 H2 = hf4.H(i4);
                TLRPC.Document document2 = this.M1;
                pa7 pa7Var3 = this.S5;
                if (pa7.S5(pa7Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                H2.Z(document2, pa7Var3, 2, i);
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
            hf4.H(i4).g(this.M1);
            radialProgress2.k(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final ed2 E1() {
        ed2 ed2Var = this.M4;
        if (ed2Var == null) {
            ed2 ed2Var2 = new ed2(this);
            this.M4 = ed2Var2;
            return ed2Var2;
        }
        return ed2Var;
    }

    public final boolean E2() {
        if (this.T5 != null) {
            return this.Y5;
        }
        return this.H;
    }

    public final boolean E3() {
        ka7 ka7Var;
        pa7 pa7Var = this.S5;
        if (pa7Var != null && !pa7Var.t1 && !pa7Var.r4()) {
            ha7 ha7Var = this.L;
            if ((ha7Var == null || ((ka7Var = this.K) != null && ka7Var.i && (ha7Var.l & 8) == 0)) && !this.xb.x0) {
                if (!this.x || !pa7.R4(this.S5.k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean F(MotionEvent motionEvent) {
        pd2 pd2Var;
        if (this.o9 == null || (pd2Var = this.hb) == null || !pd2Var.b()) {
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

    public final void F0() {
        pa7 pa7Var = this.S5;
        if (pa7Var != null) {
            pa7Var.L0 = !pa7Var.L0;
            pd2 pd2Var = this.hb;
            if (pd2Var != null) {
                pd2Var.o1(this, true);
            }
        }
    }

    public final yd2 F1() {
        yd2 yd2Var = this.X0;
        if (yd2Var == null) {
            yd2 yd2Var2 = new yd2(this);
            this.X0 = yd2Var2;
            return yd2Var2;
        }
        return yd2Var;
    }

    public final boolean F2() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message;
        pa7 pa7Var = this.S5;
        if (!pa7Var.l2) {
            if (pa7.B0(pa7Var.k) != 489000 || (message = this.S5.k) == null || message.fwd_from == null) {
                if (!this.S5.r4() && !this.S5.w3()) {
                    if (!this.i6 || this.x6) {
                        TLRPC.Message message2 = this.S5.k;
                        if (message2 == null || (messageFwdHeader = message2.fwd_from) == null || (peer = messageFwdHeader.from_id) == null || message2.via_bot_id == 0 || gi3.n(peer) != gi3.n(this.S5.k.peer_id)) {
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
                pa7 pa7Var = this.S5;
                if (pa7Var != null) {
                    if (!pa7Var.j2 && !pa7Var.r4()) {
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

    public final boolean G(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.G(android.view.MotionEvent):boolean");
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
        ce2 ce2Var = this.xb;
        if (ce2Var.x0) {
            if (ce2Var.D0) {
                f4 -= getTranslationY();
                f3 = ce2Var.h0;
            } else if (ce2Var.t0) {
                float f6 = ce2Var.L1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (ce2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * ce2Var.s0);
            } else if (!pa7.R4(this.S5.k) || !TextUtils.isEmpty(this.S5.z)) {
                f3 = ce2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (ce2Var.b1) {
            float f11 = ce2Var.L1;
            if (f11 != 1.0f) {
                na7 na7Var = ce2Var.c1;
                if (na7Var != null) {
                    arrayList = na7Var.f;
                } else {
                    arrayList = null;
                }
                xm xmVar = ce2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (na7Var != null) {
                    f2 = na7Var.e;
                } else {
                    f2 = 0.0f;
                }
                H0(f8, f9, canvas, arrayList, xmVar, false, f12, f2, true);
                na7 na7Var2 = this.o3;
                if (na7Var2 != null) {
                    arrayList2 = na7Var2.f;
                }
                ArrayList arrayList3 = arrayList2;
                xm xmVar2 = this.Pa;
                float f13 = f * ce2Var.L1;
                if (na7Var2 != null) {
                    f10 = na7Var2.e;
                }
                H0(f8, f9, canvas, arrayList3, xmVar2, true, f13, f10, true);
                return;
            }
        }
        na7 na7Var3 = this.o3;
        if (na7Var3 != null) {
            arrayList2 = na7Var3.f;
        }
        ArrayList arrayList4 = arrayList2;
        xm xmVar3 = this.Pa;
        if (na7Var3 != null) {
            f10 = na7Var3.e;
        }
        H0(f8, f9, canvas, arrayList4, xmVar3, true, f, f10, true);
    }

    public final boolean G1(sd2 sd2Var, yb6 yb6Var, Layout layout, int i) {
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
                    sd2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (sd2Var.b != i) {
            return false;
        }
        yb6Var.rewind();
        int spanStart = spanned.getSpanStart(this.C4);
        int spanEnd = spanned.getSpanEnd(this.C4);
        yb6Var.c = true;
        yb6Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, yb6Var);
        yb6Var.a();
        this.A4.k();
        return true;
    }

    public final boolean G2(pa7 pa7Var) {
        TLRPC.MessageFwdHeader messageFwdHeader = pa7Var.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
            pd2 pd2Var = this.hb;
            if (pd2Var == null || pd2Var.M()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean G3() {
        pa7 pa7Var;
        pa7 pa7Var2;
        byte b = this.Kb;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!t2()) {
            if (!e4() && ((!this.E6 || ((this.o3 != null && !this.v1) || (!this.N.p && ((pa7Var2 = this.S5) == null || (!pa7Var2.N2() && !this.S5.h4()))))) && ((pa7Var = this.S5) == null || pa7Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    public final boolean H(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.H(android.view.MotionEvent):boolean");
    }

    public final void H0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.xm r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.H0(float, float, android.graphics.Canvas, java.util.ArrayList, xm, boolean, float, float, boolean):void");
    }

    public final boolean H1(sd2 sd2Var, yb6 yb6Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (G1(sd2Var, yb6Var, ((ma7) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean H2(defpackage.pa7 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.H2(pa7):boolean");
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

    public final boolean I(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.z7) {
            int x = (int) motionEvent.getX();
            int O1 = (int) O1(motionEvent);
            ha7 ha7Var = this.L;
            if (ha7Var != null) {
                int i = ha7Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof vd2)) {
                            vd2 vd2Var = (vd2) childAt;
                            if (vd2Var.z7 && vd2Var.K == this.K) {
                                int i3 = vd2Var.L.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - vd2Var.getLeft(), (O1(motionEvent) + getTop()) - vd2Var.getTop(), 0);
                                    boolean I = vd2Var.I(obtain);
                                    obtain.recycle();
                                    return I;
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
                    pd2 pd2Var = this.hb;
                    if (pd2Var != null) {
                        if (this.w6) {
                            pd2Var.c1(this);
                        } else {
                            pd2Var.D0(this);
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

    public final void I0(Canvas canvas, float f) {
        uo7 uo7Var;
        pa7 pa7Var = this.S5;
        if (pa7Var != null && !pa7Var.r4()) {
            float f2 = this.t0;
            ce2 ce2Var = this.xb;
            if (ce2Var.m2) {
                float f3 = ce2Var.o2;
                float f4 = ce2Var.L1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (ce2Var.L1 != 1.0f && ce2Var.H0 && ((uo7Var = this.Oc) == null || !uo7Var.h)) {
                canvas.save();
                n97 n97Var = this.N6;
                if (n97Var != null) {
                    Rect bounds = n97Var.getBounds();
                    if (this.S5.P3() && !this.E6 && !this.F) {
                        canvas.clipRect(bm.M(4.0f) + bounds.left, bm.M(4.0f) + bounds.top, bounds.right - bm.M(10.0f), bounds.bottom - bm.M(4.0f));
                    } else {
                        canvas.clipRect(bm.M(4.0f) + bounds.left, bm.M(4.0f) + bounds.top, bounds.right - bm.M(4.0f), bounds.bottom - bm.M(4.0f));
                    }
                }
                H0(this.n0, f5, canvas, ce2Var.I0, ce2Var.P0, false, (1.0f - ce2Var.L1) * f, this.S5.x2, false);
                pa7 pa7Var2 = this.S5;
                H0(this.n0, f5, canvas, pa7Var2.B2, this.Pa, true, f * ce2Var.L1, pa7Var2.x2, false);
                canvas.restore();
            } else {
                pa7 pa7Var3 = this.S5;
                H0(this.n0, f5, canvas, pa7Var3.B2, this.Pa, true, f, pa7Var3.x2, false);
            }
        }
        if (E3()) {
            G0(canvas, f);
        }
    }

    public final void I1() {
        pa7 pa7Var = this.T5;
        if (pa7Var == null) {
            pa7Var = this.S5;
        }
        pa7 pa7Var2 = pa7Var;
        this.S5 = null;
        w3(pa7Var2, this.K, this.F, this.E, this.G, false);
    }

    public final boolean I2() {
        if (this.T5 != null) {
            return this.W5;
        }
        return this.F;
    }

    public final void I3() {
        hm hmVar = this.T0;
        J3((hmVar.N0 / 2.0f) + hmVar.L0, (hmVar.O0 / 2.0f) + hmVar.M0);
    }

    public final boolean J(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.S5.D == 12) {
            wd2 wd2Var = this.v2;
            if (wd2Var == null) {
                wd2Var = new wd2(this);
                this.v2 = wd2Var;
            }
            vd2 vd2Var = wd2Var.a;
            pa7 pa7Var = vd2Var.S5;
            int[] iArr = vd2Var.M2;
            Drawable[] drawableArr = vd2Var.I2;
            if (pa7Var.D == 12) {
                int x = (int) motionEvent.getX();
                int O1 = (int) vd2Var.O1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = wd2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < wd2Var.g.size(); i++) {
                            rd2 rd2Var = (rd2) wd2Var.g.get(i);
                            float f = x;
                            float f2 = O1;
                            if (rd2Var.e.contains(f, f2)) {
                                e61 e61Var = rd2Var.f;
                                if (e61Var == null) {
                                    e61Var = new e61(vd2Var);
                                    rd2Var.f = e61Var;
                                }
                                e61Var.c(true);
                                pg0 pg0Var = rd2Var.g;
                                if (pg0Var != null) {
                                    pg0Var.setHotspot(f, f2);
                                    rd2Var.g.setState(iArr);
                                }
                                vd2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = O1;
                    if (vd2Var.u2.contains(f3, f4)) {
                        wd2Var.h = true;
                        vd2Var.Va.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        vd2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (wd2Var.h) {
                        if (vd2Var.hb != null) {
                            ArrayList arrayList2 = wd2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                vd2Var.hb.t1(vd2Var, ((rd2) wd2Var.g.get(0)).a);
                            } else {
                                vd2Var.hb.t1(vd2Var, 5);
                            }
                        }
                        vd2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        wd2Var.h = false;
                        vd2Var.Va.c(false);
                        vd2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = wd2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < wd2Var.g.size(); i2++) {
                            rd2 rd2Var2 = (rd2) wd2Var.g.get(i2);
                            e61 e61Var2 = rd2Var2.f;
                            if (e61Var2 != null && e61Var2.i) {
                                pd2 pd2Var = vd2Var.hb;
                                if (pd2Var != null) {
                                    pd2Var.t1(vd2Var, rd2Var2.a);
                                }
                                pg0 pg0Var2 = rd2Var2.g;
                                if (pg0Var2 != null) {
                                    pg0Var2.setState(StateSet.NOTHING);
                                }
                                rd2Var2.f.c(false);
                                vd2Var.playSoundEffect(0);
                                vd2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (wd2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, O1);
                        return false;
                    }
                    ArrayList arrayList4 = wd2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= wd2Var.g.size()) {
                                break;
                            }
                            rd2 rd2Var3 = (rd2) wd2Var.g.get(i3);
                            e61 e61Var3 = rd2Var3.f;
                            if (e61Var3 != null && e61Var3.i) {
                                pg0 pg0Var3 = rd2Var3.g;
                                if (pg0Var3 != null) {
                                    pg0Var3.setHotspot(x, O1);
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

    public final void J0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.J0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final boolean J2() {
        if (this.T5 != null) {
            return this.V5;
        }
        return this.E;
    }

    public final void J3(float f, float f2) {
        vd2 vd2Var;
        hm hmVar = this.T0;
        this.ea = (float) Math.sqrt(Math.pow(hmVar.O0, 2.0d) + Math.pow(hmVar.N0, 2.0d));
        pa7 pa7Var = this.S5;
        if (!pa7Var.O0 && this.ba == 0.0f) {
            if (pa7Var.D == 3) {
                pa7Var.M1 = true;
                pa7Var.Q0 = true;
                vd2Var = this;
                vd2Var.v3(pa7Var, this.K, this.F, this.E, this.G, this.H);
                pa7 pa7Var2 = vd2Var.S5;
                pa7Var2.Q0 = false;
                pa7Var2.M1 = false;
                if (vd2Var.K != null) {
                    vd2Var.P0.o(false, 0.0f);
                }
            } else {
                vd2Var = this;
            }
            vd2Var.ca = f;
            vd2Var.da = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(r2f.a(vd2Var.ea * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(t63.j);
            duration.addUpdateListener(new eq1(vd2Var, (byte) 10));
            duration.addListener(new od2(vd2Var, (byte) 0));
            duration.start();
        }
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
        pa7 pa7Var = this.S5;
        if (pa7Var != null && imageReceiver == this.T0 && pa7Var.K2()) {
            this.hb.S(this.S5);
        }
    }

    public final boolean K0() {
        pa7 pa7Var;
        if (this.gc && (pa7Var = this.S5) != null && pa7Var.P3() && nwb.w0(nwb.ub, this.fc) != 0) {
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
        pd2 pd2Var;
        if (getCurrentMessagesGroup() == null && (pd2Var = this.hb) != null && pd2Var.m2() != null && this.hb.m2().y(this.S5)) {
            return true;
        }
        return false;
    }

    public final boolean L(MotionEvent motionEvent) {
        float f;
        pd2 pd2Var;
        pa7 pa7Var = this.S5;
        if (pa7Var == null || pa7Var.N0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.i0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float M = timeX - bm.M(f);
        float f3 = this.P9;
        if (this.S5.B0) {
            f2 = 1.0f - this.m4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - bm.M(2.0f);
        int timeY = ((int) getTimeY()) - bm.M(2.0f);
        RectF rectF = bm.P;
        rectF.set(M2, timeY, bm.M(16.0f) + M2 + this.P9, bm.M(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), O1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.k0 == null) {
                    this.k0 = new e61(this);
                }
                this.uc = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.uc = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.uc && (pd2Var = this.hb) != null) {
                pd2Var.f2(this);
            }
            this.uc = false;
        } else if (motionEvent.getAction() == 3) {
            this.uc = false;
        }
        e61 e61Var = this.k0;
        if (e61Var != null) {
            e61Var.c(this.uc);
        }
        return this.uc;
    }

    public final boolean L0(android.graphics.Canvas r44, boolean r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.L0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final boolean L2() {
        pa7 pa7Var = this.S5;
        if (pa7Var != null && pa7Var.S4()) {
            return false;
        }
        return true;
    }

    public final boolean M(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.S1) {
            yd2 F1 = F1();
            vd2 vd2Var = F1.a;
            boolean z = vd2Var.S1;
            ArrayList arrayList = vd2Var.K5;
            fc6 fc6Var = vd2Var.w4;
            if (z) {
                int x = (int) motionEvent.getX();
                int O1 = (int) vd2Var.O1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (vd2Var.N1 && vd2Var.x1 && vd2Var.Q3 != -1 && x >= (i2 = vd2Var.M3) && x <= bm.M(48.0f) + i2 && O1 >= (i3 = vd2Var.N3) && O1 <= bm.M(48.0f) + i3 && vd2Var.P0.i.q != 4) {
                        vd2Var.R3 = true;
                        vd2Var.invalidate();
                        return true;
                    } else if (vd2Var.N1 && vd2Var.T0.H(x, O1)) {
                        F1.v = true;
                        return true;
                    } else if (vd2Var.o2 == null || O1 < vd2Var.X1) {
                        return false;
                    } else {
                        try {
                            int M = x - ((vd2Var.o0 + bm.M(10.0f)) + vd2Var.Z1);
                            int i4 = O1 - vd2Var.X1;
                            int lineForVertical = vd2Var.o2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = vd2Var.o2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = vd2Var.o2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + vd2Var.o2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) vd2Var.S5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof tgc) && !tgc.h) || bm.D1()) {
                                return false;
                            }
                            jc6 jc6Var = vd2Var.t4;
                            if (jc6Var == null || jc6Var.i != clickableSpanArr[0]) {
                                fc6Var.l(jc6Var, true);
                                jc6 jc6Var2 = new jc6(clickableSpanArr[0], vd2Var.fc, f, i4, 0);
                                vd2Var.t4 = jc6Var2;
                                if (vd2Var.S5.P3()) {
                                    i = nwb.Dc;
                                } else {
                                    i = nwb.Ce;
                                }
                                jc6Var2.d(nwb.w0(i, vd2Var.fc));
                                vd2Var.x0 = -10;
                                vd2Var.x4 = 2;
                                try {
                                    yb6 b = vd2Var.t4.b();
                                    int[] Y1 = Y1(spannable, vd2Var.t4.i);
                                    b.d(vd2Var.o2, Y1[0], 0.0f);
                                    vd2Var.o2.getSelectionPath(Y1[0], Y1[1], b);
                                } catch (Exception e) {
                                    mf4.g(e, true);
                                }
                                fc6Var.a(vd2Var.t4, 2);
                            }
                            vd2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (vd2Var.x4 != 2 && !F1.v && !vd2Var.R3) {
                        vd2Var.f3(2);
                        return false;
                    } else if (vd2Var.R3) {
                        vd2Var.R3 = false;
                        vd2Var.playSoundEffect(0);
                        vd2Var.D0(false);
                        vd2Var.invalidate();
                        return false;
                    } else {
                        jc6 jc6Var3 = vd2Var.t4;
                        if (jc6Var3 != null) {
                            CharacterStyle characterStyle = jc6Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                v11.u(vd2Var.getContext(), ((URLSpan) vd2Var.t4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(vd2Var);
                            }
                            vd2Var.f3(2);
                            return false;
                        }
                        F1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            eq0 eq0Var = (eq0) arrayList.get(i5);
                            if (rpb.c(eq0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                vd2Var.playSoundEffect(0);
                                vd2Var.hb.J0(vd2Var, eq0Var.i);
                                vd2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        vd2Var.f3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void M0(Canvas canvas) {
        if (!this.S5.O0 && this.ba != 1.0f) {
            hm hmVar = this.T0;
            int[] iArr = hmVar.X0;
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
            RectF rectF = bm.P;
            rectF.set(hmVar.L0, hmVar.M0, hmVar.w(), hmVar.x());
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
                hmVar.h(canvas, null);
            } else {
                float f5 = hmVar.L0;
                float f6 = hmVar.M0;
                float f7 = hmVar.N0;
                float f8 = hmVar.O0;
                ImageReceiver imageReceiver = this.U0;
                imageReceiver.i0(f5, f6, f7, f8);
                imageReceiver.s0(hmVar.X0);
                imageReceiver.h(canvas, null);
            }
            N0(canvas);
            canvas.restore();
        }
    }

    public final boolean M2() {
        pa7 pa7Var;
        if (this.a7 && (pa7Var = this.S5) != null && !pa7Var.P3() && this.L == null && !t2()) {
            return true;
        }
        return false;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.N():void");
    }

    public void N0(Canvas canvas) {
        if (this.fa == null) {
            return;
        }
        canvas.save();
        hm hmVar = this.T0;
        canvas.translate(hmVar.L0, hmVar.M0);
        this.fa.c(canvas, this, (int) hmVar.N0, (int) hmVar.O0, hmVar.getAlpha(), this.Vc);
        canvas.restore();
        invalidate();
    }

    public final n97 N1(boolean z) {
        boolean z2;
        if (z) {
            ha7 ha7Var = this.L;
            if (ha7Var != null && (ha7Var.l & 8) == 0 && this.K.i && !this.J) {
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
                this.N6 = (n97) a2("drawableMsgIn");
            } else {
                this.N6 = (n97) a2("drawableMsgInMedia");
            }
        }
        this.N6.f();
        return this.N6;
    }

    public final void N3(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.S4;
            if (i < arrayList.size()) {
                ud2 ud2Var = (ud2) arrayList.get(i);
                if (this.hb.H0(this, ud2Var.t, !ud2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long B0 = pa7.B0(this.S5.k);
                    int i2 = this.c6;
                    long M = we2.M(xi7.s1(i2).M0(Long.valueOf(B0)), xi7.s1(i2).N0(B0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) pa7.n1(this.S5);
                    int i3 = this.c6;
                    pa7.a6(i3, M, tL_messageMediaToDo, ud2Var.t.id, !ud2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!ud2Var.i) {
                        TLObject b2 = xi7.s1(i2).b2(M);
                        ud2Var.y.k(b2);
                        ud2Var.z.U(b2, ud2Var.y, null);
                        ud2Var.q = new dtb(gi3.l(b2), 12.0f, null);
                    }
                    this.h7[i].f(-1, !ud2Var.i, true);
                    if (this.A3 != null) {
                        if (!this.S5.P3() && pa7.B0(this.S5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.A3.t(kh6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(pa7.z0(tL_messageMediaToDo)), gi3.k(njc.t0, this.S5.a1())), true, true);
                        } else {
                            this.A3.t(kh6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(pa7.z0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    ud2Var.i = !ud2Var.i;
                    invalidate();
                    return;
                }
                this.b5 = false;
            }
        }
    }

    @Override
    public final void O(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.O(java.lang.String):void");
    }

    public final boolean O0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        pa7 pa7Var;
        pd2 pd2Var;
        String str;
        boolean c = rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.c6;
        if (!c && !rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (rpb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                qfa B = qfa.B(i2);
                pa7 pa7Var2 = this.S5;
                if (pa7Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(pa7.B0(pa7Var2.k));
                    sb.append("_");
                    sb.append(pa7Var2.f1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rpb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (pd2Var = this.hb) != null && pd2Var.n1(this, 3) && TextUtils.equals(this.hb.N0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            qfa B2 = qfa.B(i2);
            if (this.S5 != null && keyboardButtonProto != null) {
                if (rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(pa7.B0(pa7Var.k) + "_" + pa7Var.f1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
            }
        }
        return false;
    }

    public final float O1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.V) - this.f0) - this.h0;
    }

    public final boolean O2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.O2():boolean");
    }

    public final void O3() {
        pa7 pa7Var;
        int i;
        boolean z;
        bt9 bt9Var;
        ArrayList arrayList;
        if (this.Mc && (pa7Var = this.S5) != null) {
            boolean z2 = false;
            if (pa7Var.X1) {
                i = qm.f();
            } else {
                i = 0;
            }
            na7 na7Var = this.o3;
            if (na7Var != null && (arrayList = na7Var.f) != null) {
                this.Pa = bn.update(i, (View) this, false, this.Pa, (ArrayList<ma7>) arrayList);
            } else {
                pd2 pd2Var = this.hb;
                if (pd2Var != null && pd2Var.f()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Pa = bn.update(i, this, z, this.Pa, this.S5.B2);
            }
            pa7 pa7Var2 = this.S5;
            if (pa7Var2.D == 36 && (bt9Var = pa7Var2.y2) != null) {
                pd2 pd2Var2 = this.hb;
                if (pd2Var2 == null || !pd2Var2.f()) {
                    z2 = true;
                }
                bt9Var.v = z2;
                this.S5.y2.a0(i);
            }
        }
    }

    public final boolean P(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.P(android.view.MotionEvent):boolean");
    }

    public final void P0(float r8, android.graphics.Canvas r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.P0(float, android.graphics.Canvas, boolean):void");
    }

    public final String P1(pa7 pa7Var) {
        if (this.D5) {
            return kh6.N0("PsaMessage_" + pa7Var.k.fwd_from.psa_type);
        }
        return kh6.M0(2131750518, null);
    }

    public final boolean P2() {
        pa7 pa7Var = this.S5;
        bt9 bt9Var = pa7Var.y2;
        if (pa7Var.D == 36 && bt9Var != null) {
            ArrayList arrayList = bt9Var.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof iu9)) {
                return true;
            }
        }
        return false;
    }

    public final void P3(boolean r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.P3(boolean, boolean, boolean):void");
    }

    public final boolean Q(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.Q(android.view.MotionEvent):boolean");
    }

    public final void Q0(android.graphics.Canvas r34, defpackage.na7 r35, boolean r36, boolean r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.Q0(android.graphics.Canvas, na7, boolean, boolean, float):void");
    }

    public final float Q1(boolean z) {
        float f;
        t99 t99Var;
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
        if (!z && (t99Var = this.q3) != null) {
            return (1.0f - t99Var.k.e(false, 1.0f)) * f;
        }
        return f;
    }

    public final boolean Q2() {
        iu9 d4 = d4();
        if (d4 != null) {
            long j = this.oc;
            long j2 = 0;
            if (j != 0) {
                dad dadVar = d4.g0;
                if (dadVar != null) {
                    j2 = dadVar.t;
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
        pa7 pa7Var = this.S5;
        int i9 = pa7Var.D;
        float f5 = 0.0f;
        ce2 ce2Var = this.xb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.L1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.R1) {
                int i11 = this.P6;
                if (!pa7Var.P3()) {
                    f7 = 17.0f;
                }
                this.u3 = bm.M(f7) + i11 + this.t3;
                int i12 = this.u0 - this.w3;
                if (this.I) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - bm.M(f6)) - this.V1) - bm.M(17.0f);
                if (this.z7 && this.T8 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.v3 = bm.U1(M, bm.M(9.0f) + this.jb, Y2());
            } else {
                if (this.Nb) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.S5.P3()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.u3 = bm.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.P6;
                    if (!pa7Var.P3() && !this.E6 && !this.J) {
                        f7 = 17.0f;
                    }
                    this.u3 = bm.M(f7) + i13 + this.t3;
                }
                int i14 = this.u0 - this.w3;
                if (this.I) {
                    f6 = 9.0f;
                }
                int M3 = i14 - bm.M(f6);
                if (this.z7 && this.T8 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                cd9 cd9Var = this.N;
                if (!cd9Var.p) {
                    i6 = cd9Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.v3 = bm.U1(M, bm.M(9.0f) + this.jb, Y2());
            }
        } else {
            if (ce2Var.g0) {
                f2 = ce2Var.n0;
                f3 = ce2Var.o0;
                f = ce2Var.q0;
            } else {
                hm hmVar = this.T0;
                float f8 = hmVar.L0;
                float f9 = hmVar.M0;
                f = hmVar.O0;
                f2 = f8;
                f3 = f9;
            }
            this.u3 = f2 + bm.M(5.0f) + this.t3;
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
            M = f3 + f + bm.M(6.0f);
            float M4 = f + bm.M(6.0f);
            na7 na7Var = this.o3;
            if (na7Var == null) {
                i = 0;
            } else {
                i = -na7Var.b();
            }
            this.v3 = bm.U1(M4, i - bm.M(4.0f), Y2()) + f3;
            z = false;
        }
        this.u3 += getExtraTextX();
        pa7 pa7Var2 = this.S5;
        if (pa7Var2 != null && (i2 = pa7Var2.D) != 0 && i2 != 24 && !pa7Var2.w3() && !this.S5.r4()) {
            if (z && g2()) {
                this.v3 -= (1.0f - Y2()) * (bm.M(16.0f) + this.r0.r);
            }
            if (z) {
                xd2 xd2Var = this.r0;
                if (xd2Var != null) {
                    i4 = xd2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = bm.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            na7 na7Var2 = this.o3;
            if (na7Var2 != null) {
                i10 = bm.M(4.0f) + na7Var2.c(ce2Var);
            }
            this.q0 = (int) ((f10 + bm.X1(Y2(), i10, bm.M(6.0f))) - ce2Var.k0);
        }
        pa7 pa7Var3 = this.S5;
        if (pa7Var3 != null && pa7Var3.D == 17) {
            float f11 = this.v3;
            be2 be2Var = this.w2;
            if (be2Var != null) {
                f5 = be2Var.q;
            }
            this.v3 = f11 + f5;
        }
    }

    public final boolean R() {
        return hf4.H(this.c6).l(getFilename());
    }

    public final void R0(Canvas canvas) {
        pa7 pa7Var;
        float f;
        pa7 pa7Var2 = this.S5;
        if ((pa7Var2 == null || !pa7Var2.r4()) && (pa7Var = this.S5) != null && !pa7Var.o4()) {
            pa7 pa7Var3 = this.S5;
            if (pa7Var3.D != 27 && !pa7Var3.n4() && this.l1 != null) {
                if (this.m1 || this.n1) {
                    ha7 ha7Var = this.L;
                    if (ha7Var != null) {
                        int i = ha7Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    ka7 ka7Var = this.K;
                    if (ka7Var != null && ka7Var.d.size() > 1) {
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
        ha7 ha7Var = this.L;
        float f = ha7Var.p;
        float f2 = ha7Var.r;
        this.Fd = f - f2;
        this.Gd = f2;
        this.Hd = (int) ha7Var.q;
        this.Id = (int) ((i * ha7Var.s) / (i2 / 1000.0f));
    }

    public final void R3() {
        TLRPC.Chat chat;
        if (this.S5 != null) {
            int i = this.c6;
            xi7 s1 = xi7.s1(i);
            TLRPC.MessageFwdHeader messageFwdHeader = this.S5.k.fwd_from;
            long e = njc.h(i).e();
            if (messageFwdHeader != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel) && (pa7.B0(this.S5.k) == e || pa7.B0(this.S5.k) == 1271266957)) {
                this.za = xi7.s1(i).M0(Long.valueOf(messageFwdHeader.from_id.channel_id));
                return;
            }
            if (messageFwdHeader != null) {
                if (pa7.B0(this.S5.k) == 489000) {
                    long n = gi3.n(messageFwdHeader.from_id);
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
                } else if ((messageFwdHeader.from_id instanceof TLRPC.TL_peerUser) && (messageFwdHeader.imported || pa7.B0(this.S5.k) == e)) {
                    this.ya = s1.X1(Long.valueOf(messageFwdHeader.from_id.user_id));
                    return;
                }
            }
            if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.saved_from_name) && (messageFwdHeader.imported || pa7.B0(this.S5.k) == e)) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                this.ya = tL_user;
                tL_user.first_name = messageFwdHeader.saved_from_name;
            } else if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name) && (messageFwdHeader.imported || pa7.B0(this.S5.k) == e)) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                this.ya = tL_user2;
                tL_user2.first_name = messageFwdHeader.from_name;
            } else {
                long B0 = pa7.B0(this.S5.k);
                long a1 = this.S5.a1();
                TLRPC.Chat chat2 = null;
                if (gi3.y(a1)) {
                    chat = s1.M0(Long.valueOf(-a1));
                } else {
                    chat = null;
                }
                if (gi3.y(B0)) {
                    chat2 = s1.M0(Long.valueOf(-B0));
                }
                if (gi3.B(pa7.B0(this.S5.k))) {
                    if (this.S5.P3()) {
                        this.ya = njc.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat a12 = s1.a1(Integer.valueOf((int) (pa7.B0(this.S5.k) & 4294967295L)));
                    if (a12 != null) {
                        this.ya = s1.X1(Long.valueOf(a12.user_id));
                    }
                } else if (gi3.D(a1) && (!this.S5.k.post || (chat != null && chat.signature_profiles))) {
                    this.ya = s1.X1(Long.valueOf(a1));
                } else if (this.S5.k.post && chat2 != null && !chat2.signature_profiles) {
                    this.za = chat2;
                } else if (gi3.y(a1)) {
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

    public final boolean S(MotionEvent motionEvent) {
        pg0 pg0Var;
        vd2 vd2Var;
        pd2 pd2Var;
        TLRPC.Chat chat;
        int i;
        TLRPC.Chat chat2;
        if (this.y9 && this.j9 != null && (pg0Var = this.X2) != null && (this.ya != null || this.za != null)) {
            boolean contains = pg0Var.getBounds().contains((int) motionEvent.getX(), (int) O1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.Y2 = contains;
                if (contains) {
                    this.X2.setHotspot((int) motionEvent.getX(), (int) O1(motionEvent));
                    this.X2.setState(this.M2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.Y2 && (pd2Var = this.hb) != null) {
                    if (this.U6) {
                        TLRPC.User user = this.Ia;
                        if (user != null && user.bot_inline_placeholder == null) {
                            pd2Var.u0(this, user.id);
                        } else {
                            String p = bkc.p(user);
                            pd2 pd2Var2 = this.hb;
                            if (p == null) {
                                p = this.S5.k.via_bot_name;
                            }
                            pd2Var2.g0(p);
                        }
                    } else {
                        TLRPC.User user2 = this.ya;
                        if (user2 != null) {
                            pd2Var.V(this, user2, motionEvent.getX(), O1(motionEvent));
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
                                vd2Var = this;
                                pd2Var.U1(vd2Var, chat2, i, this.g1, this.h1, false);
                                vd2Var.X2.setState(StateSet.NOTHING);
                                vd2Var.Y2 = false;
                                return vd2Var.Y2;
                            }
                        }
                    }
                }
                vd2Var = this;
                vd2Var.X2.setState(StateSet.NOTHING);
                vd2Var.Y2 = false;
                return vd2Var.Y2;
            }
            vd2Var = this;
            return vd2Var.Y2;
        }
        this.Y2 = false;
        return false;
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
        ce2 ce2Var = this.xb;
        cd9 cd9Var = this.N;
        if (z) {
            if (!this.S5.P3()) {
                go7 go7Var = nwb.E3;
                if (G3()) {
                    w0 = nwb.w0(nwb.kd, this.fc);
                } else {
                    if (z3) {
                        i = nwb.Fb;
                    } else {
                        i = nwb.kd;
                    }
                    w0 = nwb.w0(i, this.fc);
                }
                go7Var.a(w0);
                if (G3()) {
                    f7 = (getPhotoBottom() + this.v0) - bm.M(9.0f);
                } else {
                    if (!this.F && !this.E) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - bm.M(f6)) + f3;
                    if (this.Nb && !t2()) {
                        if (this.J) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (cd9Var.i(ce2Var.L1) + bm.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.S5.r1) {
                    i2 = bm.M(11.0f);
                }
                rg0.s(go7Var, f4 + i2, f7 - bm.M(12.0f));
                go7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, go7Var.getBounds().centerX(), go7Var.getBounds().centerY());
                }
                go7Var.draw(canvas);
                go7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.S5.P3()) {
            if (!this.S5.r1) {
                i2 = bm.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (G3()) {
                M = (getPhotoBottom() + this.v0) - bm.M(21.5f);
            } else {
                if (!this.F && !this.E) {
                    f12 = 20.5f;
                }
                M = (f - bm.M(f12)) + f3;
                if (this.Nb) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * cd9Var.i(ce2Var.L1);
                }
            }
            RectF rectF = this.e4;
            rectF.set(f11, M, bm.M(14.0f) + f11, bm.M(14.0f) + M);
            int alpha = nwb.b2.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            nwb.b2.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), nwb.b2);
            nwb.b2.setAlpha(alpha);
            Drawable a2 = a2("drawableMsgError");
            rg0.s(a2, f11 + bm.M(6.0f), M + bm.M(2.0f));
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
            TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(j));
            if (X1 != null) {
                return bkc.r(X1);
            }
            return null;
        } else if (i < 0 && (M0 = xi7.s1(i2).M0(Long.valueOf(-j))) != null) {
            return M0.title;
        } else {
            return null;
        }
    }

    public final int S2(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.S2(int):int");
    }

    public final void S3() {
        Window window;
        if (this.Cb == null) {
            Activity X = bm.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                o54 o54Var = new o54(window, new cf1(this, (byte) 24));
                this.Cb = o54Var;
                if (this.N0) {
                    o54Var.a();
                }
            }
        }
        o54 o54Var2 = this.Cb;
        if (o54Var2 != null) {
            o54Var2.i();
        }
    }

    public final boolean T(MotionEvent motionEvent) {
        pd2 pd2Var;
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
                if (motionEvent.getAction() == 1 && this.e3 && (pd2Var = this.hb) != null && (user = this.ya) != null) {
                    Drawable drawable = this.Fa.f[0];
                    if (drawable instanceof qm) {
                        document = ((qm) drawable).e;
                    } else {
                        document = null;
                    }
                    pd2Var.y(this, user, document, this.Ea);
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

    public final void T0(Canvas canvas, float f) {
        int i;
        if (this.T8 == 3) {
            int M = bm.M(32.0f);
            if (this.p7 != null) {
                this.g9 -= bm.M(18.0f);
                M += bm.M(18.0f);
            }
            float f2 = this.f9;
            float f3 = this.g9 + M;
            RectF rectF = this.e4;
            rectF.set(f2, this.g9, bm.M(32.0f) + f2, f3);
            x();
            int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            String str = "paintChatActionBackground";
            if (i2 != 0) {
                int alpha = b2("paintChatActionBackground").getAlpha();
                b2("paintChatActionBackground").setAlpha((int) (alpha * f));
                canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), b2("paintChatActionBackground"));
                b2("paintChatActionBackground").setAlpha(alpha);
            } else {
                float M2 = bm.M(16.0f);
                float M3 = bm.M(16.0f);
                if (this.W8) {
                    str = "paintChatActionBackgroundSelected";
                }
                canvas.drawRoundRect(rectF, M2, M3, b2(str));
            }
            if (h2()) {
                if (i2 != 0) {
                    int alpha2 = nwb.h2.getAlpha();
                    nwb.h2.setAlpha((int) (alpha2 * f));
                    canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), nwb.h2);
                    nwb.h2.setAlpha(alpha2);
                } else {
                    canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), nwb.h2);
                }
            }
            Drawable Q0 = nwb.Q0("drawableCommentSticker");
            if (t2()) {
                Drawable drawable = this.Yc;
                if (drawable == null) {
                    drawable = Q0.getConstantState().newDrawable().mutate();
                    this.Yc = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.Ta, this.fc), PorterDuff.Mode.SRC_IN));
                Q0 = this.Yc;
            }
            rg0.s(Q0, this.f9 + bm.M(4.0f), this.g9 + bm.M(4.0f));
            if (i2 != 0) {
                Q0.setAlpha((int) (f * 255.0f));
                Q0.draw(canvas);
                Q0.setAlpha(255);
            } else {
                Q0.draw(canvas);
            }
            if (this.p7 != null) {
                TextPaint textPaint = nwb.E2;
                if (t2()) {
                    i = nwb.Ta;
                } else {
                    i = nwb.Od;
                }
                textPaint.setColor(nwb.w0(i, this.fc));
                nwb.E2.setAlpha((int) (f * 255.0f));
                ce2 ce2Var = this.xb;
                if (ce2Var.V) {
                    if (ce2Var.W != null) {
                        canvas.save();
                        nwb.E2.setAlpha((int) ((1.0d - ce2Var.L1) * 255.0d * f));
                        canvas.translate(this.f9 + ((bm.M(32.0f) - ce2Var.Y) / 2), this.g9 + bm.M(30.0f));
                        ce2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    nwb.E2.setAlpha((int) (ce2Var.L1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.f9 + ((bm.M(32.0f) - this.x7) / 2), this.g9 + bm.M(30.0f));
                this.p7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final float T1(boolean z) {
        t63 t63Var;
        float f = this.xd;
        pa7 pa7Var = this.S5;
        if (pa7Var != null && !pa7Var.P3()) {
            int i = 0;
            if (z) {
                if (!this.m1) {
                    if (this.n1) {
                        t63Var = t63.i;
                    }
                } else {
                    t63Var = t63.g;
                }
                this.q1 = (int) Math.ceil(t63Var.getInterpolation(this.o1) * bm.M(35.0f));
                if (this.S5.D == 36) {
                    if (bm.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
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
                return (bm.M(71 - i) * this.b7) + f;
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
        ce2 ce2Var = this.xb;
        if (P3) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.P6 + ce2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + bm.M(11.0f) + currentBackgroundLeft2;
            this.n0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.P6 + ce2Var.h0);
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
                M = bm.M(f);
            }
            extraTextX = currentBackgroundLeft + M + getExtraTextX();
            this.n0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.S1) {
            this.n0 = bm.M(11.0f) + extraTextX;
            int M3 = bm.M(14.0f) + this.jb;
            this.t0 = M3;
            StaticLayout staticLayout = this.f2;
            if (staticLayout != null) {
                this.t0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.T1) {
            int M4 = bm.M(14.0f) + this.jb;
            this.t0 = M4;
            StaticLayout staticLayout2 = this.f2;
            if (staticLayout2 != null) {
                this.t0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.S5.D == 19) {
            this.t0 = bm.M(6.0f) + this.jb;
            if (!this.S5.O3()) {
                this.n0 = getCurrentBackgroundLeft();
            } else {
                this.n0 -= bm.M(4.0f);
            }
        } else {
            int M5 = bm.M(8.0f) + this.jb;
            this.t0 = M5;
            pa7 pa7Var = this.S5;
            float f4 = 2.0f;
            if (pa7Var.D == 36) {
                if (this.v1 && this.o3 != null && P2()) {
                    this.t0 = op9.w(7.0f, this.o3.b(), this.t0);
                } else {
                    bt9 bt9Var = this.S5.y2;
                    if (bt9Var != null && bt9Var.X()) {
                        int i3 = this.t0;
                        if (this.jb <= 0) {
                            f4 = -3.0f;
                        }
                        this.t0 = bm.M(f4) + i3;
                    }
                }
            } else {
                if (pa7Var.E2 && (i = bna.T0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += bm.M(f4);
                    this.t0 = M5;
                }
                if (this.S5.E2 && this.jb > 0) {
                    this.t0 = bm.M(5.0f) + M5;
                }
            }
        }
        if (this.S5.r4()) {
            this.p0 = bm.M(14.0f) + this.t0;
        } else {
            boolean z2 = this.u1;
            int i4 = this.t0;
            if (z2) {
                this.p0 = bm.M(10.0f) + i4;
                this.t0 = op9.w(13.0f, this.V1, this.t0);
                if (this.t2 && !this.T1 && !this.S5.w3()) {
                    this.t0 = bm.M(44.0f) + this.t0;
                }
            } else {
                this.p0 = bm.M(10.0f) + this.S5.X5(ce2Var) + i4;
            }
        }
        if (this.u1) {
            M2 = bm.M(10.0f) + this.S5.X5(ce2Var) + this.t0;
        } else {
            int i5 = this.p0 + this.V1;
            if (this.t2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int M6 = bm.M(f2) + i5;
            if (this.V1 <= 0) {
                f3 = -8.0f;
            }
            M2 = bm.M(f3) + M6;
        }
        this.q0 = M2;
        this.o0 = this.n0;
        if (this.S5.x2 != 0.0f && this.S7 != null) {
            int M7 = this.d7 - bm.M(31.0f);
            pa7 pa7Var2 = this.S5;
            int i6 = M7 - pa7Var2.v2;
            if (!this.e7) {
                int i7 = this.P9;
                if (pa7Var2.P3()) {
                    i2 = 20;
                }
                i6 = js8.D(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.n0 = (i6 - getExtraTimeX()) + this.n0;
            }
        }
    }

    public final void T3(pa7 pa7Var) {
        boolean z;
        boolean z2;
        String C;
        int i = 0;
        this.D8 = false;
        if (pa7Var.D == 9 && this.L1 == 1 && !this.N1 && this.K == null && this.L == null) {
            TLRPC.Document F0 = pa7Var.F0();
            int i2 = this.c6;
            er3 er3Var = wm8.a;
            if (!xi7.s1(i2).n4.G0.f && F0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(F0.mime_type) || ((C = hf4.C(F0)) != null && C.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = F0.size;
                    if (j > 0 && j <= 2097152 && !wm8.c.containsKey(Long.valueOf(F0.id))) {
                        if (this.C8 == null) {
                            this.C8 = new um8();
                        }
                        this.J8 = this.d7 - bm.M(11.0f);
                        rm8 rm8Var = (rm8) wm8.b.get(Long.valueOf(F0.id));
                        if (rm8Var != null) {
                            try {
                                this.H8 = this.C8.f(rm8Var, this.J8);
                                z = true;
                            } catch (Throwable th) {
                                mf4.g(th, true);
                                long j2 = F0.id;
                                wm8.b.remove(Long.valueOf(j2));
                                wm8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.J8;
                            Paint paint = um8.B;
                            this.H8 = Math.round((i3 * 7.0f) / 5.0f);
                            wm8.b(this.c6, pa7Var, new dc2(this, pa7Var, (byte) 5));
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
                            i = bm.M(6.0f);
                        }
                        this.jb += this.H8 + i;
                        this.D8 = true;
                    }
                }
            }
        }
    }

    public final boolean U(defpackage.pa7 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.U(pa7):boolean");
    }

    public final void U0(android.graphics.Canvas r38, float r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.U0(android.graphics.Canvas, float):void");
    }

    public final ImageReceiver U1(int i) {
        TLRPC.PollAnswer pollAnswer;
        np8 np8Var;
        np8 np8Var2;
        pa7 pa7Var = this.S5;
        if (pa7Var != null && pa7Var.D == 17) {
            if (i == -2) {
                be2 be2Var = this.w2;
                if (be2Var != null && (np8Var2 = be2Var.m) != null) {
                    return np8Var2.b;
                }
                return null;
            } else if (i == -3) {
                be2 be2Var2 = this.w2;
                if (be2Var2 != null && (np8Var = be2Var2.n) != null) {
                    return np8Var.b;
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
                        ud2 ud2Var = (ud2) obj;
                        lp8 lp8Var = ud2Var.x;
                        if (lp8Var != null && (pollAnswer = ud2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return lp8Var.c;
                        }
                    }
                }
            }
        }
        ti5 ti5Var = this.Z5;
        if (ti5Var != null) {
            ArrayList arrayList2 = ti5Var.c;
            ri5 ri5Var = ti5Var.b;
            if (ri5Var != null && i >= 0 && i < ri5Var.a.size()) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) ti5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((si5) arrayList2.get(i3)).G == messageExtendedMedia) {
                        return ((si5) arrayList2.get(i3)).f;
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
        np8 np8Var;
        np8 np8Var2;
        pa7 pa7Var = this.S5;
        if (pa7Var != null) {
            md2 md2Var = this.ec;
            if (md2Var != null && md2Var.rewindCount != 0 && md2Var.rewindByBackSeek) {
                pa7Var.b0 = md2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.S5.T3()) {
                be2 be2Var = this.w2;
                if (be2Var != null && (np8Var2 = be2Var.m) != null) {
                    np8Var2.p(true);
                }
                be2 be2Var2 = this.w2;
                if (be2Var2 != null && (np8Var = be2Var2.n) != null) {
                    np8Var.p(true);
                }
            }
            byte b = this.L1;
            kd2 kd2Var = this.F4;
            int i = 0;
            double d4 = 0.0d;
            if (b == 4) {
                if (kd2Var != null) {
                    kd2Var.a();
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
                fn m = this.T0.m();
                if (m != null) {
                    pa7 pa7Var2 = this.S5;
                    int i2 = m.d[4] / 1000;
                    pa7Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = pa7Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !pa7Var2.n5() && pa7.L4(this.S5.k) && m.s()) {
                        this.hb.d0(this.S5);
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
                        this.hb.r0();
                    }
                }
                if (this.O4 != d3) {
                    String h0 = bm.h0((int) d3, false, false);
                    this.E3 = (int) Math.ceil(nwb.C2.measureText(h0));
                    this.z3 = new StaticLayout(h0, nwb.C2, this.E3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.O4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Nb;
            u6a u6aVar = this.G4;
            if (z3) {
                if (this.E4) {
                    if (!u6aVar.f) {
                        u6aVar.f(true, this.S5.b0);
                    }
                } else {
                    if (!kd2Var.e) {
                        kd2Var.g(this.S5.b0);
                        kd2Var.q = this.S5.g0;
                    }
                    kd2Var.a();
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
                    String h02 = bm.h0((int) d2, true, false);
                    this.P4 = (int) Math.ceil(nwb.T2.measureText(h02));
                    this.N4 = new StaticLayout(h02, nwb.T2, this.P4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
                    if (!u6aVar.f) {
                        u6aVar.f(true, this.S5.b0);
                    }
                    z = true;
                } else {
                    if (!kd2Var.e) {
                        kd2Var.g(this.S5.b0);
                        kd2Var.q = this.S5.g0;
                    }
                    kd2Var.i(this.S5);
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
                        String h03 = bm.h0((int) d, true, false);
                        this.P4 = (int) Math.ceil(nwb.N2.measureText(h03));
                        this.N4 = new StaticLayout(h03, nwb.N2, this.P4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double M0 = this.S5.M0();
                    if (MediaController.z().H(this.S5)) {
                        i = this.S5.i0;
                    }
                    double d5 = i;
                    if (this.O4 != d5) {
                        this.O4 = d5;
                        this.N4 = new StaticLayout(bm.l0(i, (int) M0), nwb.N2, (int) Math.ceil(nwb.N2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
        byte b;
        ha7 ha7Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!u2() || this.S5.D == 16) && (((b = this.L1) != 5 && b != 1) || (ha7Var = this.L) == null || (ha7Var.l & 4) != 0)) {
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
                    pa7 pa7Var = this.S5;
                    if (pa7Var.D == 16) {
                        boolean J4 = pa7Var.J4();
                        int i4 = this.U3;
                        if (x >= i4) {
                            if (kh6.a0) {
                                M = 0;
                            } else {
                                M = this.d7 - bm.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!J4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= bm.M(i + 30) + i5 && O1 >= this.V3 - bm.M(14.0f)) {
                                if (O1 <= bm.M(50.0f) + this.V3) {
                                    this.b4 = true;
                                    this.K2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.U3;
                                        if (kh6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.d7 - bm.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!J4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = bm.M(i2) + i7;
                                        Drawable[] drawableArr2 = nwb.G4;
                                        int x2 = nq1.x(2, M3, drawableArr2[J4 ? 1 : 0]);
                                        int k = nq1.k(2, this.V3, drawableArr2[J4 ? 1 : 0]);
                                        drawableArr[0].setBounds(x2 - bm.M(20.0f), k - bm.M(20.0f), bm.M(20.0f) + x2, bm.M(20.0f) + k);
                                        drawableArr[0].setHotspot(x, O1);
                                        drawableArr[0].setState(this.M2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.U3 - bm.M(20.0f)) {
                        if (x <= bm.M(20.0f) + this.U3 && O1 >= this.V3 - bm.M(4.0f)) {
                            if (O1 <= bm.M(30.0f) + this.V3) {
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
                        this.hb.b2(this, this.U3, this.V3);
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

    public final void V0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.V0(android.graphics.Canvas):void");
    }

    public final float V1(int i) {
        ud2 ud2Var;
        if (i >= 0) {
            ArrayList arrayList = this.S4;
            if (i < arrayList.size()) {
                int i2 = ((ud2) arrayList.get(i)).b;
                int i3 = this.jb;
                float f = i2 + i3;
                ce2 ce2Var = this.xb;
                if (ce2Var.u2) {
                    float f2 = ce2Var.L1;
                    f += ((1.0f - f2) * ce2Var.v2) + (i3 * f2);
                    if (this.S5.o5()) {
                        f -= this.jb;
                    }
                }
                if (ce2Var.x0) {
                    f += ce2Var.k0;
                }
                return f + ud2Var.c + bm.M(13.0f);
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

    public final boolean W(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.W(android.view.MotionEvent):boolean");
    }

    public final void W0(Canvas canvas) {
        float f;
        vd2 vd2Var;
        Canvas canvas2;
        if (this.xc || this.yc) {
            ha7 ha7Var = this.L;
            if (ha7Var == null || (ha7Var.c == 0 && ha7Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                Ld.setColor(compactHeaderColor);
                Md.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                if (this.I) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float M = bm.M(f);
                if (this.xc) {
                    vd2Var = this;
                    canvas2 = canvas;
                    vd2Var.Y0(canvas2, this.vc, compactLeft, M, compactHeaderColor);
                    M += bm.M(24.0f);
                } else {
                    vd2Var = this;
                    canvas2 = canvas;
                }
                if (vd2Var.yc) {
                    vd2Var.Y0(canvas2, vd2Var.wc, compactLeft, M, compactHeaderColor);
                }
            }
        }
    }

    public final float W1(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.S4;
            if (i < arrayList.size()) {
                int i2 = ((ud2) arrayList.get(i)).b;
                int i3 = this.jb;
                float f = i2 + i3;
                ce2 ce2Var = this.xb;
                if (ce2Var.u2) {
                    float f2 = ce2Var.L1;
                    f += ((1.0f - f2) * ce2Var.v2) + (i3 * f2);
                    if (this.S5.o5()) {
                        f -= this.jb;
                    }
                }
                if (ce2Var.x0) {
                    f += ce2Var.k0;
                }
                return f - bm.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public vxa W2() {
        return vxa.e(this);
    }

    public final void W3() {
        pa7 pa7Var;
        int i;
        float f;
        int i2;
        float f2;
        int i3;
        if (!this.S5.P5()) {
            return;
        }
        cd9 cd9Var = this.N;
        if (!cd9Var.p) {
            ha7 ha7Var = this.L;
            if (ha7Var != null) {
                int i4 = ha7Var.l;
                if ((i4 & 8) == 0 || (i4 & 1) == 0) {
                    return;
                }
            }
            pa7 pa7Var2 = this.S5;
            int i5 = 0;
            if (pa7Var2.D != 19 && !pa7Var2.H2() && !this.S5.N2()) {
                float f3 = 11.0f;
                if (this.S5.P3()) {
                    cd9Var.b = bm.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Nb) {
                    int M = bm.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.J) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    int M2 = bm.M(bm.X1(getVideoTranscriptionProgress(), 0, i3)) + M;
                    cd9Var.b = M2;
                    cd9Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * bm.M(9.0f)));
                } else {
                    int M3 = bm.M((this.E6 || !this.J) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    cd9Var.b = M3;
                    if (this.E6) {
                        cd9Var.b = M3 - bm.M(9.0f);
                    }
                }
            } else if (this.S5.P3()) {
                cd9Var.b = (getMeasuredWidth() - cd9Var.o) - bm.M(16.0f);
            } else {
                cd9Var.b = getCurrentBackgroundLeft();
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
                cd9Var.b = (int) (compactLeft - f2);
            }
            if (!this.S5.P3() && this.L != null && !t2()) {
                float f4 = cd9Var.b;
                if (Z2()) {
                    i2 = 48;
                } else {
                    i2 = 0;
                }
                cd9Var.b = (int) (f4 - (bm.M(64 - i2) * this.b7));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - bm.M(10.0f)) - cd9Var.m;
            cd9Var.c = backgroundDrawableBottom;
            if (this.z7) {
                if (t2()) {
                    i5 = getCommentButtonHeight();
                } else {
                    if (this.S5.D == 29 && e2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i5 = bm.M(f);
                }
            }
            int i6 = backgroundDrawableBottom - i5;
            cd9Var.c = i6;
            if (this.e7 && (!this.H9 || !this.Q1 || this.L1 != 3)) {
                cd9Var.c = i6 - bm.M(16.0f);
            }
            if (this.S5.D != 9 && !P2() && this.o3 != null && (((i = (pa7Var = this.S5).D) != 2 && i != 17 && (!pa7Var.O3() || !this.H9 || this.N1)) || ((this.L != null && this.K != null) || this.S5.D == 29))) {
                cd9Var.c -= bm.M(14.0f);
            }
            cd9Var.c += cd9Var.k;
        }
    }

    public final boolean X(MotionEvent motionEvent) {
        em8 K1;
        pd2 pd2Var = this.hb;
        if (pd2Var == null) {
            K1 = null;
        } else {
            K1 = pd2Var.K1();
        }
        em8 em8Var = K1;
        int i = 0;
        if (this.S5 != null) {
            hm hmVar = this.T0;
            if (hmVar.E() && em8Var != null && !this.S5.t4() && !this.S5.H2() && ((!pa7.L4(this.S5.k) || this.J5) && !this.Nb && !this.S5.K2() && ((!this.S5.V2() || pa7.u3(this.S5.k)) && !this.S5.n5()))) {
                pa7 pa7Var = this.S5;
                vxa vxaVar = this.fa;
                if (vxaVar != null) {
                    Integer num = (Integer) vxaVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return em8Var.b(motionEvent, this, hmVar, pa7Var, i);
            }
        }
        return false;
    }

    public final int X1(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.S4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((ud2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public final void X2(pa7 pa7Var) {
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
        ka7 ka7Var;
        TLRPC.Chat M0;
        pa7 primaryMessageObject = getPrimaryMessageObject();
        long a1 = pa7Var.a1();
        boolean z5 = pa7Var.r1;
        int i4 = this.c6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                TLRPC.User X12 = xi7.s1(pa7Var.K1).X1(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (X12 == null) {
                    replace = null;
                } else {
                    replace = bkc.r(X12);
                }
            } else {
                TLRPC.Message message2 = pa7Var.k;
                if (message2.post_author != null) {
                    if (this.m6 && pa7Var.a1() == pa7.B0(pa7Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = pa7Var.k.post_author.replace("\n", "");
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
                                replace = kh6.M0(2131748958, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", kh6.D0().B0().format(date), kh6.D0().o0().format(date));
                                } catch (Exception e) {
                                    mf4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + kh6.M0(2131748958, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!pa7Var.P3() && a1 > 0 && pa7Var.k.post && (X1 = xi7.s1(i4).X1(Long.valueOf(a1))) != null) {
                        replace = sx2.m(0, X1.first_name, X1.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (pa7.B0(pa7Var.k) < j && (M0 = xi7.s1(i4).M0(Long.valueOf(-pa7.B0(pa7Var.k)))) != null && M0.signature_profiles && (pa7Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.S5.q3()) {
            xi7.s1(i4).X1(Long.valueOf(a1));
        }
        boolean y2 = pa7Var.y2();
        if (!pa7Var.r1 && !pa7Var.k.edit_hide) {
            if (this.L != null && (ka7Var = this.K) != null && !ka7Var.d.isEmpty()) {
                this.yb = false;
                y2 = ((pa7) this.K.d.get(0)).y2();
                if (!((pa7) this.K.d.get(0)).k.edit_hide) {
                    int size = this.K.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        pa7 pa7Var2 = (pa7) this.K.d.get(i6);
                        if ((pa7Var2.k.flags & 32768) != 0 || pa7Var2.Z2()) {
                            this.yb = true;
                            break;
                        }
                    }
                }
            } else {
                if ((pa7Var.k.flags & 32768) == 0 && !pa7Var.Z2()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.yb = z4;
            }
        } else {
            this.yb = false;
        }
        pa7 pa7Var3 = this.S5;
        boolean z6 = this.yb;
        ka7 ka7Var2 = this.K;
        if (ka7Var2 != null) {
            ArrayList arrayList = ka7Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                pa7 pa7Var4 = (pa7) arrayList.get(i7);
                if (pa7Var4 != null && (message = pa7Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = pa7Var.k.edit_date;
        }
        String L3 = L3(pa7Var3, pa7Var, z6, i);
        if (this.S5.k.video_processing_pending) {
            L3 = kh6.a0(null, null, 2131745510, L3);
        }
        if (replace != null) {
            TLRPC.Message message3 = pa7Var.k;
            if (message3.via_business_bot_id != j) {
                this.T9 = bh4.o(L3, ", ");
            } else {
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                if (messageFwdHeader2 != null && messageFwdHeader2.imported) {
                    this.T9 = k10.i(" ", L3);
                } else {
                    this.T9 = k10.i(", ", L3);
                }
            }
        } else {
            this.T9 = L3;
        }
        TLRPC.MessageMedia o1 = pa7.o1(this.S5.k);
        if ((o1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) o1).game_outcome != null) {
            TLRPC.MessageMedia o12 = pa7.o1(this.S5.k);
            if ((o12 instanceof TLRPC.TL_messageMediaDice) && (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o12).game_outcome) != null) {
                j5 = tL_messages_emojiGameOutcome.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", y7b.K0(j5), "  ", this.T9);
            this.T9 = concat;
            this.T9 = y7b.S0(concat, 0.55f, bm.M(-0.33f), 1.05f);
        }
        if (pa7.B0(this.S5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            CharSequence concat2 = TextUtils.concat("⭐️", bm.p0((int) j2, 0), "  ", this.T9);
            this.T9 = concat2;
            this.T9 = y7b.Y0(false, concat2, 0.8f, null, bm.M(-0.33f), 0.94f);
        }
        TLRPC.Message message4 = this.S5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.T9 = TextUtils.concat(kh6.M0(2131748229, null), ", ", this.T9);
            } else if (i3 == 15724800) {
                this.T9 = TextUtils.concat(kh6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.T9);
            } else if (i3 == 7862400) {
                this.T9 = TextUtils.concat(kh6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.T9);
            } else if (i3 == 2592000) {
                this.T9 = TextUtils.concat(kh6.M0(2131748245, null), ", ", this.T9);
            } else if (i3 == 1209600) {
                this.T9 = TextUtils.concat(kh6.M0(2131748261, null), ", ", this.T9);
            } else if (i3 == 604800) {
                this.T9 = TextUtils.concat(kh6.M0(2131748230, null), ", ", this.T9);
            } else if (i3 == 86400) {
                this.T9 = TextUtils.concat(kh6.M0(2131748260, null), ", ", this.T9);
            } else {
                this.T9 = TextUtils.concat(kh6.a0(null, null, 2131748231, Integer.valueOf(i3)), ", ", this.T9);
            }
        }
        TextPaint textPaint = nwb.T2;
        CharSequence charSequence2 = this.T9;
        if (charSequence2 == null) {
            length = 0;
        } else {
            length = charSequence2.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence2, 0, length));
        this.P9 = ceil;
        this.Q9 = ceil;
        pa7 pa7Var5 = this.S5;
        if ((pa7Var5.r1 && pa7Var5.k.date == 2147483646) || pa7Var5.w1) {
            this.P9 = ceil - bm.M(8.0f);
        }
        pd2 pd2Var = this.hb;
        if (pd2Var != null && pd2Var.N() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = pa7Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.ua = kh6.S(null, Math.max(1, message5.views));
            this.ta = (int) Math.ceil(nwb.T2.measureText(S2));
            this.P9 = (int) (this.ta + (((nwb.T2.getTextSize() - bm.M(2.0f)) * nwb.M3.getIntrinsicWidth()) / nwb.M3.getIntrinsicHeight()) + bm.M(10.0f) + this.P9);
        }
        if (pa7Var.D == 20) {
            kh6 D0 = kh6.D0();
            TLRPC.MessageMedia messageMedia = pa7Var.k.media;
            String a0 = kh6.a0(null, null, 2131747077, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.oa = a0;
            this.na = (int) Math.ceil(nwb.v2.measureText(a0));
        }
        if (this.h6 && this.m6 && ((!this.q6 || this.o6) && y2)) {
            this.xa = kh6.S(null, getRepliesCount());
            this.wa = (int) Math.ceil(nwb.T2.measureText(S));
            this.P9 = (int) (this.wa + (((nwb.T2.getTextSize() - bm.M(2.0f)) * nwb.Q3.getIntrinsicWidth()) / nwb.Q3.getIntrinsicHeight()) + bm.M(10.0f) + this.P9);
        } else {
            this.xa = null;
        }
        if (this.s6) {
            this.P9 = op9.w(3.0f, nwb.U3.getIntrinsicWidth(), this.P9);
        }
        if (pa7Var.r1) {
            if (pa7Var.n4()) {
                this.P9 = bm.M(18.0f) + this.P9;
            } else if (pa7Var.o4() && pa7Var.k.peer_id.channel_id != j && !pa7Var.A4()) {
                this.P9 = bm.M(18.0f) + this.P9;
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
                pd2 pd2Var2 = this.hb;
                if (pd2Var2 != null && pd2Var2.f()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.l0 = new om(bm.M(14.0f), 23, this, z3);
            }
            if (this.j0 == this.S5.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.l0.g(dy3.g(effect.emoticon), z2);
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
            this.P9 = bm.M(18.0f) + this.P9;
        }
        if (replace != null) {
            int i8 = this.X6;
            if (i8 == 0) {
                i8 = bm.M(1000.0f);
                this.X6 = i8;
            }
            int i9 = i8 - this.P9;
            if (pa7Var.P3()) {
                if (pa7Var.D == 5) {
                    M = bm.M(20.0f);
                } else {
                    M = bm.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = dy3.m(replace, nwb.T2.getFontMetricsInt(), false, null, 0);
            int ceil2 = (int) Math.ceil(nwb.T2.measureText(m, 0, m.length()));
            this.S9 = Math.min(ceil2, i9);
            if (ceil2 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, nwb.T2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil2;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (pa7Var.k.via_business_bot_id != j) {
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

    public final void X3(pa7 pa7Var) {
        String str;
        CharSequence concat;
        int i;
        if (pa7Var != null && pa7Var.n5()) {
            int i2 = 0;
            if (!pa7Var.l4()) {
                concat = null;
            } else {
                TLRPC.Message message = pa7Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (pa7Var.Y2 == null) {
                        pa7Var.Y2 = new SpannableString("v");
                        wo2 wo2Var = new wo2(2131231988, 0);
                        wo2Var.r = -bm.M(3.0f);
                        wo2Var.F = bm.M(13.0f);
                        SpannableString spannableString = pa7Var.Y2;
                        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(pa7Var.Y2, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(pa7Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = nq1.p(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (pa7Var.Z2 == null) {
                        pa7Var.Z2 = new SpannableString("p");
                        wo2 wo2Var2 = new wo2(2131232575, 0);
                        wo2Var2.r = bm.M(1.0f);
                        wo2Var2.F = bm.M(13.0f);
                        SpannableString spannableString2 = pa7Var.Z2;
                        spannableString2.setSpan(wo2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(pa7Var.Z2, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(nwb.C2.measureText((String) charSequence));
                    this.E3 = ceil;
                    this.z3 = new StaticLayout(TextUtils.ellipsize(charSequence, nwb.C2, ceil, TextUtils.TruncateAt.END), nwb.C2, this.E3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = nwb.D2;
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

    public final void Y() {
        np8 np8Var;
        np8 np8Var2;
        pa7 pa7Var = this.S5;
        if (pa7Var != null && pa7Var.T3()) {
            be2 be2Var = this.w2;
            if (be2Var != null && (np8Var2 = be2Var.n) != null) {
                np8Var2.c();
            }
            be2 be2Var2 = this.w2;
            if (be2Var2 != null && (np8Var = be2Var2.m) != null) {
                np8Var.c();
            }
        }
    }

    public final void Y0(Canvas canvas, qd2 qd2Var, float f, float f2, int i) {
        int i2;
        int intrinsicWidth;
        int intrinsicHeight;
        boolean z;
        int M = bm.M(16.0f);
        RectF rectF = qd2Var.d;
        ImageReceiver imageReceiver = qd2Var.b;
        boolean z2 = qd2Var.a;
        float f3 = M;
        rectF.set(f, f2, qd2Var.j + f, f2 + f3);
        canvas.save();
        float a = qd2Var.e.a(0.02f);
        RectF rectF2 = qd2Var.d;
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        int r1 = nwb.r1(0.15f, i);
        pg0 pg0Var = qd2Var.k;
        if (pg0Var == null) {
            qd2Var.l = r1;
            pg0 Y = nwb.Y(r1, 6, 6);
            qd2Var.k = Y;
            Y.setCallback(this);
        } else if (qd2Var.l != r1) {
            qd2Var.l = r1;
            nwb.H1(pg0Var, r1, true);
        }
        qd2Var.k.setBounds((int) (rectF2.left - bm.M(6.0f)), (int) (rectF2.top - bm.M(4.0f)), (int) (rectF2.right + bm.M(6.0f)), (int) (rectF2.bottom + bm.M(4.0f)));
        qd2Var.k.draw(canvas);
        if (!z2) {
            pd2 pd2Var = this.hb;
            if (pd2Var != null && pd2Var.n1(this, 0)) {
                z = true;
            } else {
                z = false;
            }
            Z0(canvas, qd2Var, i, z);
        }
        if (this.Bc == null) {
            this.Bc = getContext().getResources().getDrawable(2131232342).mutate();
        }
        if (z2) {
            i2 = nwb.w0(nwb.Fd, this.fc);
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
        float M2 = f + f3 + bm.M(6.0f);
        if (qd2Var.f != null) {
            Ld.setColor(i2);
            X0(canvas, qd2Var.f, M2, f2);
            Ld.setColor(i);
            M2 += bm.M(4.0f) + M1(qd2Var.f);
        }
        if (qd2Var.i) {
            imageReceiver.i0(M2, f2, f3, f3);
            imageReceiver.setAlpha(1.0f);
            imageReceiver.h(canvas, null);
            M2 += bm.M(5.0f) + M;
        }
        StaticLayout staticLayout = qd2Var.g;
        if (staticLayout != null) {
            if (z2) {
                staticLayout.getPaint().setColor(vo2.k(nwb.r1(0.7f, i2), nwb.w0(nwb.ua, this.fc)));
            }
            X0(canvas, qd2Var.g, M2, f2);
            if (z2) {
                qd2Var.g.getPaint().setColor(i);
            }
            M2 += bm.M(4.0f) + M1(qd2Var.g);
        }
        if (qd2Var.h != null) {
            canvas.save();
            canvas.translate(M2 - qd2Var.h.getLineLeft(0), ((M - qd2Var.h.getHeight()) / 2.0f) + f2);
            if (z2) {
                qd2Var.h.draw(canvas);
            } else {
                StaticLayout staticLayout2 = qd2Var.h;
                AtomicReference atomicReference = this.Cc;
                ArrayList arrayList = this.ic;
                wxa.g(this, this.m0, i, -bm.M(2.0f), atomicReference, 0, staticLayout2, arrayList, canvas, false);
                bn.drawAnimatedEmojis(canvas, qd2Var.h, this.Qa, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, K1(2, i));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final float Y2() {
        ce2 ce2Var = this.xb;
        boolean z = ce2Var.G1;
        boolean z2 = this.v1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return bm.U1(f2, f, ce2Var.L1);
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
        int i10 = -bm.M(i + 92);
        ce2 ce2Var = this.xb;
        boolean z = ce2Var.x0;
        kd2 kd2Var = this.F4;
        u6a u6aVar = this.G4;
        float f2 = 10.0f;
        if (z && ((b = this.L1) == 3 || b == 7)) {
            int i11 = this.d7;
            float f3 = i11;
            int i12 = (int) ((f3 - ce2Var.l0) + ce2Var.m0);
            int i13 = (int) ((f3 - ce2Var.h0) + ce2Var.i0);
            if (this.Nb && !this.K6) {
                i13 = (int) ((getVideoTranscriptionProgress() * bm.M(8.0f)) + i13);
                i12 += bm.M(8.0f);
            }
            if (ce2Var.l0 == 0.0f && ce2Var.m0 == 0.0f) {
                i12 = i13;
            }
            if (u6aVar != null) {
                if (ce2Var.o1) {
                    int M = (i13 + i10) - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.Q1) {
                        f2 = 0.0f;
                    }
                    int M2 = M - bm.M(f2);
                    int M3 = bm.M(30.0f);
                    int i14 = i11 + i10;
                    if (!this.K4) {
                        i8 = -bm.M(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i15 = i14 + i8;
                    int i16 = i12 + i10;
                    if (this.K4) {
                        i9 = -bm.M(34.0f);
                    } else {
                        i9 = 0;
                    }
                    u6aVar.g(M2, M3, i15, i16 + i9);
                } else {
                    int M4 = (i13 + i10) - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.Q1) {
                        f2 = 0.0f;
                    }
                    u6aVar.g(M4 - bm.M(f2), bm.M(30.0f), (i11 + i10) - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress())), (i12 + i10) - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (kd2Var != null) {
                int useTranscribeButtonProgress = i13 - ((int) (getUseTranscribeButtonProgress() * bm.M(34.0f)));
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
                kd2Var.h(useTranscribeButtonProgress - bm.M(i6 + i7), bm.M(30.0f));
                return;
            }
            return;
        }
        if (u6aVar != null) {
            boolean z2 = ce2Var.o1;
            int i17 = this.d7 + i10;
            if (z2) {
                int M5 = i17 - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress()));
                if (this.Q1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int M6 = M5 - bm.M(f);
                int M7 = bm.M(30.0f);
                int i18 = this.d7 + i10;
                if (!this.K4) {
                    i4 = -bm.M(34.0f);
                } else {
                    i4 = 0;
                }
                int i19 = i18 + i4;
                if (!this.Q1) {
                    f2 = 0.0f;
                }
                int M8 = i19 - bm.M(f2);
                int i20 = this.d7 + i10;
                if (this.K4) {
                    i5 = -bm.M(34.0f);
                } else {
                    i5 = 0;
                }
                u6aVar.g(M6, M7, M8, i20 + i5);
            } else {
                int M9 = i17 - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.Q1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - bm.M(f2);
                u6aVar.g(M10, bm.M(30.0f), M10, M10);
            }
        }
        if (kd2Var != null) {
            int useTranscribeButtonProgress2 = this.d7 - ((int) (getUseTranscribeButtonProgress() * bm.M(34.0f)));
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
            kd2Var.h(useTranscribeButtonProgress2 - bm.M(i2 + i3), bm.M(30.0f));
        }
    }

    public final void Z(boolean z) {
        pa7 pa7Var;
        boolean z2;
        pa7 pa7Var2;
        byte[] bArr;
        be2 be2Var = this.w2;
        if (be2Var != null && be2Var.k != null && (pa7Var = this.S5) != null && pa7Var.T3()) {
            TLRPC.MessageMedia n1 = pa7.n1(this.S5);
            boolean z3 = false;
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) n1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            bq8 bq8Var = this.w2.k;
            if (z2) {
                qfa B = qfa.B(this.c6);
                if (this.S5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + pa7Var2.E1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            nn0 nn0Var = bq8Var.f;
            if (nn0Var.f != z3) {
                nn0Var.a(z3, z);
            }
        }
    }

    public final void Z0(Canvas canvas, qd2 qd2Var, int i, boolean z) {
        qg6 qg6Var;
        qg6 qg6Var2;
        qg6 qg6Var3;
        if (!z) {
            if (qd2Var.n && (qg6Var3 = qd2Var.m) != null) {
                qg6Var3.a();
            }
        } else if (!qd2Var.n && (qg6Var = qd2Var.m) != null) {
            qg6Var.c = -1L;
            qg6Var.b = -1L;
        }
        qd2Var.n = z;
        float[] fArr = qd2Var.o;
        RectF rectF = qd2Var.d;
        if (!z && ((qg6Var2 = qd2Var.m) == null || !qg6Var2.d())) {
            qg6 qg6Var4 = qd2Var.m;
            if (qg6Var4 != null) {
                qg6Var4.b = -1L;
                return;
            }
            return;
        }
        qg6 qg6Var5 = qd2Var.m;
        if (qg6Var5 == null) {
            qg6Var5 = new qg6();
            qd2Var.m = qg6Var5;
            qg6Var5.D = true;
            qg6Var5.t = 3.5f;
            qg6Var5.u = 0.5f;
        }
        qg6Var5.g(nwb.r1(0.1f, i), nwb.r1(0.3f, i), nwb.r1(0.3f, i), nwb.r1(1.25f, i));
        Arrays.fill(fArr, bm.M(6.0f));
        RectF rectF2 = bm.P;
        rectF2.set(rectF.left - bm.M(6.0f), rectF.top - bm.M(4.0f), rectF.right + bm.M(6.0f), rectF.bottom + bm.M(4.0f));
        qd2Var.m.e(rectF2);
        qd2Var.m.i(fArr);
        qd2Var.m.x.setStrokeWidth(bm.M(1.0f));
        qd2Var.m.draw(canvas);
        invalidate();
    }

    public final int Z1(int i) {
        return nwb.w0(i, this.fc);
    }

    public final boolean Z2() {
        pa7 pa7Var;
        if (!t2()) {
            if (!this.h6 || this.k6 || ((this.J6 && !this.n6) || (pa7Var = this.S5) == null || pa7Var.P3() || !this.S5.l5())) {
                pa7 pa7Var2 = this.S5;
                if (pa7Var2 == null || pa7.B0(pa7Var2.k) != 489000) {
                    pa7 pa7Var3 = this.S5;
                    if (pa7Var3 != null) {
                        if (pa7Var3.l2 || pa7Var3.k.guestchat_via_from != null) {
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
        if (getDelegate() != null && getDelegate().m2() != null && getDelegate().m2().y(this.S5)) {
            qub m2 = getDelegate().m2();
            int i3 = 0;
            if (m2.q0) {
                c = 2;
            } else if (m2.s0) {
                c = 3;
            } else if (m2.u0) {
                c = 4;
            } else if (e2()) {
                c = 1;
            } else {
                c = 0;
            }
            if (c == 2) {
                if (this.S1) {
                    i2 = this.o0 - bm.M(10.0f);
                } else {
                    boolean z = this.T1;
                    int i4 = this.o0;
                    if (z) {
                        M2 = bm.M(1.0f);
                    } else {
                        M2 = bm.M(1.0f);
                    }
                    i2 = M2 + i4;
                }
                getDelegate().m2().b0(bm.M(10.0f) + i2 + this.Z1, this.X1);
            } else if (c == 1) {
                Q3();
                getDelegate().m2().b0((int) this.u3, (int) this.v3);
            } else if (c == 3) {
                ka7 ka7Var = this.K;
                if (ka7Var != null && !ka7Var.i) {
                    i = (int) this.u3;
                } else {
                    float f = 12.0f;
                    if (this.S5.P3()) {
                        i = getExtraTextX() + bm.M(12.0f) + this.P6;
                        if (this.S5.D == 19) {
                            i -= Math.max(0, (bm.M(14.0f) + (Math.max(this.Z7, this.b8) + i)) - bm.q.x);
                        }
                    } else {
                        boolean z2 = this.E6;
                        int i5 = this.P6;
                        if (z2) {
                            M = bm.M(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.J) {
                                f = 18.0f;
                            }
                            M = bm.M(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = M + extraTextX;
                    }
                }
                int M3 = ((int) (i + this.xb.h0)) - bm.M(1.33f);
                int i6 = this.q0;
                Q3();
                qub m22 = getDelegate().m2();
                int M4 = bm.M(10.0f) + M3;
                xd2 xd2Var = this.r0;
                if (xd2Var != null) {
                    i3 = xd2Var.o;
                }
                m22.b0(M4 - i3, bm.M(22.0f) + i6);
            } else {
                getDelegate().m2().b0(this.n0, this.t0);
            }
        }
    }

    @Override
    public final boolean a() {
        ka7 ka7Var = this.K;
        if ((ka7Var == null || !ka7Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final void a0(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.a0(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final void a1(Canvas canvas, float f) {
        na7 na7Var;
        cd9 cd9Var;
        Paint paint;
        qd2 qd2Var;
        qd2 qd2Var2;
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
                compactLeft = Math.max(compactLeft, this.u3 + na7Var.c);
            }
            if (this.N1) {
                hm hmVar = this.T0;
                if (hmVar.R0) {
                    compactLeft = Math.max(compactLeft, hmVar.w());
                }
            }
            if (this.y9 && this.j9 != null) {
                compactLeft = Math.max(compactLeft, getCompactLeft() + this.t9);
            }
            if (this.xc && (qd2Var2 = this.vc) != null) {
                compactLeft = Math.max(compactLeft, qd2Var2.d.right);
            }
            if (this.yc && (qd2Var = this.wc) != null) {
                compactLeft = Math.max(compactLeft, qd2Var.d.right);
            }
            if (!this.N.p) {
                compactLeft = Math.max(compactLeft, cd9Var.b + cd9Var.o);
            }
            if (this.S5.D != 0 && !this.N1) {
                compactLeft = Math.max(compactLeft, getBackgroundDrawableRight() - bm.M(10.0f));
            }
            if (this.O9 != null) {
                compactLeft = Math.max(compactLeft, this.R9 + this.P9);
            }
            float M = bm.M(8.0f);
            RectF rectF = bm.P;
            rectF.set(M, bm.M(2.0f) + getPaddingTop(), Math.min(compactLeft + M, getMeasuredWidth() - M), getMeasuredHeight() - bm.M(2.0f));
            this.Ed.setColor(nwb.w0(nwb.ua, this.fc));
            this.Ed.setAlpha((int) (paint.getAlpha() * f));
            float M2 = bm.M(bna.T0);
            canvas.drawRoundRect(rectF, M2, M2, this.Ed);
        }
    }

    public final Drawable a2(String str) {
        Drawable drawable;
        iwb iwbVar = this.fc;
        if (iwbVar != null) {
            drawable = iwbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return nwb.Q0(str);
    }

    public final yb6 a3() {
        yb6 yb6Var;
        ArrayList arrayList = this.y4;
        if (!arrayList.isEmpty()) {
            yb6Var = (yb6) arrayList.get(0);
            arrayList.remove(0);
        } else {
            yb6Var = new yb6(true);
        }
        yb6Var.reset();
        this.z4.add(yb6Var);
        return yb6Var;
    }

    public final void a4(int i, int i2) {
        ArrayList arrayList;
        na7 na7Var = this.o3;
        ce2 ce2Var = this.xb;
        if (na7Var != null && (arrayList = na7Var.f) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ma7 ma7Var = (ma7) obj;
                ArrayList arrayList2 = ma7Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((wxa) obj2).i((i - ma7Var.r(this.o3.f, ce2Var)) - this.u3, getWidth(), (i2 - ma7Var.r(this.o3.f, ce2Var)) - this.v3);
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
                ((wxa) obj3).i(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            ArrayList arrayList4 = getMessageObject().B2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                ma7 ma7Var2 = (ma7) obj4;
                ArrayList arrayList5 = ma7Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((wxa) obj5).i((i - ma7Var2.r(getMessageObject().B2, ce2Var)) - this.t0, getWidth(), (i2 - ma7Var2.r(getMessageObject().B2, ce2Var)) - this.t0);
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

    public final boolean b0(MotionEvent motionEvent) {
        qd2 qd2Var;
        qd2 qd2Var2;
        qd2 qd2Var3;
        qd2 qd2Var4;
        pd2 pd2Var;
        int i;
        vd2 vd2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.xc && !this.yc) {
            if (this.S7 != null && (pd2Var = this.hb) != null && pd2Var.c0()) {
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
                            pg0 pg0Var = this.Za;
                            if (pg0Var != null) {
                                pg0Var.setHotspot(x, O1);
                                this.h8 = false;
                                this.i8 = true;
                                postDelayed(new fd2(this, (byte) 3), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            e61 e61Var = this.Ua;
                            if (e61Var != null) {
                                e61Var.c(true);
                                this.Xa = x;
                                this.Ya = O1;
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
                                    post(new fd2(this, (byte) 4));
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
                            pd2 pd2Var2 = this.hb;
                            if (z) {
                                if (pd2Var2 != null) {
                                    TLRPC.Chat chat = this.Ja;
                                    if (chat != null) {
                                        pd2Var2.U1(this, chat, this.S5.k.fwd_from.channel_post, this.g1, this.h1, false);
                                        vd2Var = this;
                                    } else {
                                        vd2Var = this;
                                        TLRPC.User user = vd2Var.Ha;
                                        if (user != null) {
                                            pd2Var2.V(vd2Var, user, vd2Var.g1, vd2Var.h1);
                                        } else if (vd2Var.Ka != null) {
                                            pd2Var2.O0(vd2Var);
                                        }
                                    }
                                }
                            } else {
                                vd2Var = this;
                                if (pd2Var2 != null && (vd2Var.S5.C2() || vd2Var.S5.f4() || vd2Var.O7 || ((message = vd2Var.S5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    vd2Var.hb.G(vd2Var, vd2Var.S5.O1(), x, O1, false);
                                }
                            }
                        }
                    } else {
                        vd2Var = this;
                        if (motionEvent.getAction() == 3) {
                            vd2Var.g8 = false;
                            vd2Var.h8 = false;
                            pg0 pg0Var3 = vd2Var.Za;
                            if (pg0Var3 != null) {
                                pg0Var3.setState(new int[0]);
                            }
                            vd2Var.invalidate();
                            e61 e61Var3 = vd2Var.Ua;
                            if (e61Var3 != null) {
                                e61Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= vd2Var.W7 && x <= i) {
                                float f2 = vd2Var.X7;
                                if (O1 >= f2 && O1 <= f2 + vd2Var.Y7) {
                                    if (vd2Var.Za != null && vd2Var.i8) {
                                        if (Math.sqrt(Math.pow((vd2Var.getY() + O1) - vd2Var.l8, 2.0d) + Math.pow(x - vd2Var.k8, 2.0d)) > 0.75d) {
                                            vd2Var.i8 = false;
                                        }
                                    }
                                }
                            }
                            vd2Var.g8 = false;
                            vd2Var.h8 = false;
                            vd2Var.i8 = false;
                            pg0 pg0Var4 = vd2Var.Za;
                            if (pg0Var4 != null) {
                                pg0Var4.setState(new int[0]);
                            }
                            vd2Var.invalidate();
                            e61 e61Var4 = vd2Var.Ua;
                            if (e61Var4 != null) {
                                e61Var4.c(false);
                            }
                        }
                    }
                    return vd2Var.g8;
                }
                vd2Var = this;
                return vd2Var.g8;
            }
        } else {
            float x2 = motionEvent.getX();
            float O12 = O1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.hb != null) {
                    if (this.xc && (qd2Var4 = this.vc) != null && D2(qd2Var4, x2, O12)) {
                        qd2Var2 = this.vc;
                    } else if (this.yc && (qd2Var3 = this.wc) != null && D2(qd2Var3, x2, O12)) {
                        qd2Var2 = this.wc;
                    } else {
                        qd2Var2 = null;
                    }
                    if (qd2Var2 != null && (qd2Var2.a || this.hb.c0())) {
                        this.Ac = qd2Var2;
                        qd2Var2.e.c(true);
                        pg0 pg0Var5 = qd2Var2.k;
                        if (pg0Var5 != null) {
                            pg0Var5.setHotspot(x2, O12);
                            qd2Var2.k.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        u();
                        return true;
                    }
                }
            } else if (action == 1) {
                qd2 qd2Var5 = this.Ac;
                if (qd2Var5 != null) {
                    n();
                    d3();
                    playSoundEffect(0);
                    if (qd2Var5.a) {
                        TLRPC.Chat chat2 = this.Ja;
                        if (chat2 != null) {
                            this.hb.U1(this, chat2, this.S5.k.fwd_from.channel_post, this.g1, this.h1, false);
                            return true;
                        }
                        TLRPC.User user2 = this.Ha;
                        pd2 pd2Var3 = this.hb;
                        if (user2 != null) {
                            pd2Var3.V(this, user2, this.g1, this.h1);
                            return true;
                        }
                        pd2Var3.O0(this);
                        return true;
                    }
                    this.hb.G(this, this.S5.O1(), x2, O12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    d3();
                } else if (action == 2 && (qd2Var = this.Ac) != null && !D2(qd2Var, x2, O12)) {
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

    public final void b1(android.graphics.Canvas r46, boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.b1(android.graphics.Canvas, boolean):void");
    }

    public Paint b2(String str) {
        Paint paint;
        iwb iwbVar = this.fc;
        if (iwbVar != null) {
            paint = iwbVar.e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return nwb.U0(str);
    }

    public final n97 b3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        n97 n97Var = (n97) a2(str);
        pa7 pa7Var = this.S5;
        if (pa7Var != null && pa7Var.P3() && P2()) {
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
            iwb iwbVar = this.fc;
            int i5 = jad.c[0];
            if (iwbVar != null) {
                i2 = iwbVar.l(i5);
            } else {
                i2 = nwb.jm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (iwbVar != null) {
                    o = iwbVar.b();
                } else {
                    o = nwb.I.o();
                }
                int b = jad.b(iwbVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int v = nwb.v(i3, b);
                if (r1 != 0) {
                    v = nwb.v(v, nwb.w0(nwb.Sc, iwbVar));
                }
                valueOf = Integer.valueOf(v);
            }
            if (valueOf != null) {
                n97[] n97VarArr = this.rc;
                if (n97VarArr == null) {
                    n97VarArr = new n97[4];
                    this.rc = n97VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (n97VarArr[i6] == null) {
                    n97VarArr[i6] = new n97(i, true, r1, this.fc);
                }
                n97 n97Var2 = this.rc[i6];
                n97Var2.w = valueOf;
                return n97Var2;
            }
        }
        return n97Var;
    }

    public void b4() {
        int i;
        pa7 pa7Var = this.S5;
        if (pa7Var == null) {
            return;
        }
        float f = this.xd + this.yd;
        if (!pa7Var.P3() || this.S5.D2) {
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
            f += bm.M(71 - i) * this.b7;
        }
        setTranslationX(f);
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        pd2 pd2Var = this.hb;
        if (pd2Var != null) {
            pd2Var.X0(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0(MotionEvent motionEvent) {
        pa7 pa7Var = this.S5;
        if (pa7Var == null || pa7Var.y2 == null || pa7Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.h0 + this.t0;
        motionEvent.offsetLocation(-this.n0, -topicSeparatorTopPadding);
        bt9 bt9Var = this.S5.y2;
        pd2 pd2Var = this.hb;
        bt9Var.E = this;
        bt9Var.F = pd2Var;
        boolean L = bt9Var.L(motionEvent);
        motionEvent.offsetLocation(this.n0, topicSeparatorTopPadding);
        return L;
    }

    public final void c1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.c1(android.graphics.Canvas):void");
    }

    public final float c2(float f) {
        float f2;
        float f3;
        if (w2() && this.O9 != null) {
            return getCompactNameTimeY();
        }
        if (G3() && this.L1 != 7) {
            return ((getPhotoBottom() + this.v0) - bm.M(7.3f)) - this.O9.getHeight();
        }
        int i = this.g7;
        if (!this.F && !this.E) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - bm.M(f2)) - this.O9.getHeight()) + f;
        boolean z = this.Nb;
        ce2 ce2Var = this.xb;
        if (z && !t2()) {
            if (this.J) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.N.i(ce2Var.L1) + bm.M(f3));
        }
        ka7 ka7Var = this.K;
        if (ka7Var != null) {
            ja7 ja7Var = ka7Var.m;
            float f4 = M + ja7Var.h;
            if (ja7Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (ce2Var.j0 - ce2Var.k0) + M;
    }

    public final void c3() {
        pa7 pa7Var = this.S5;
        if (pa7Var != null && pa7Var.B2 != null) {
            for (int i = 0; i < this.S5.B2.size(); i++) {
                ma7 ma7Var = (ma7) this.S5.B2.get(i);
                pg0 pg0Var = ma7Var.T;
                if (pg0Var != null) {
                    pg0Var.setCallback(this);
                    ma7Var.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.o3 != null) {
            for (int i2 = 0; i2 < this.o3.f.size(); i2++) {
                ma7 ma7Var2 = (ma7) this.o3.f.get(i2);
                pg0 pg0Var2 = ma7Var2.T;
                if (pg0Var2 != null) {
                    pg0Var2.setCallback(this);
                    ma7Var2.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (t2()) {
            invalidate();
        }
    }

    public final void c4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.c4():void");
    }

    @Override
    public final void computeScroll() {
        super.computeScroll();
        yk1 yk1Var = this.s;
        if (yk1Var != null) {
            yk1Var.b();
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

    public final boolean d0(int i, MotionEvent motionEvent) {
        int i2;
        wxa wxaVar;
        int i3;
        int i4;
        na7 na7Var;
        na7 na7Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        ka7 ka7Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.S5.A2() && (ka7Var = this.K) != null && !ka7Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof vd2) {
                        vd2 vd2Var = (vd2) childAt;
                        ka7 currentMessagesGroup = vd2Var.getCurrentMessagesGroup();
                        ha7 currentPosition = vd2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.K.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && vd2Var != this) {
                                motionEvent.offsetLocation(getLeft() - vd2Var.getLeft(), getTop() - vd2Var.getTop());
                                boolean d0 = vd2Var.d0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - vd2Var.getLeft()), -(getTop() - vd2Var.getTop()));
                                return d0;
                            }
                        }
                    }
                }
            }
            if (!this.R5) {
                int x = (int) motionEvent.getX();
                int O1 = (int) O1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                ce2 ce2Var = this.xb;
                if (actionMasked == 0) {
                    int i11 = this.n0;
                    if (x >= i11 && O1 >= (i7 = this.t0)) {
                        pa7 pa7Var = this.S5;
                        if (x <= i11 + pa7Var.v2 && O1 <= pa7Var.X5(ce2Var) + i7) {
                            ArrayList arrayList = this.S5.B2;
                            for (int i12 = 0; i12 < arrayList.size() && ((ma7) arrayList.get(i12)).r(this.S5.B2, ce2Var) <= O1; i12++) {
                                ma7 ma7Var = (ma7) arrayList.get(i12);
                                if (ma7Var.n()) {
                                    i8 = (int) this.S5.x2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = ma7Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    wxa wxaVar2 = (wxa) obj;
                                    boolean z2 = z;
                                    if (wxaVar2.getBounds().contains((x - this.n0) + i8, (int) ((O1 - this.t0) - ma7Var.r(this.S5.B2, ce2Var)))) {
                                        this.Q5 = wxaVar2;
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
                            if (f3 >= f4 && f <= f2 + na7Var.c && f3 <= f4 + na7Var.c(ce2Var)) {
                                ArrayList arrayList3 = this.o3.f;
                                for (int i14 = 0; i14 < arrayList3.size() && ((ma7) arrayList3.get(i14)).r(this.o3.f, ce2Var) <= f3; i14++) {
                                    ma7 ma7Var2 = (ma7) arrayList3.get(i14);
                                    if (ma7Var2.n()) {
                                        i6 = (int) this.o3.e;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = ma7Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        wxa wxaVar3 = (wxa) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (wxaVar3.getBounds().contains((int) ((f - this.u3) + i6), (int) ((f3 - this.v3) - ma7Var2.r(this.o3.f, ce2Var)))) {
                                            this.Q5 = wxaVar3;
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
                            if (f8 > f9 && f6 <= f7 + na7Var2.c && f8 <= f9 + na7Var2.c(ce2Var)) {
                                ArrayList arrayList6 = this.s3.f;
                                for (int i16 = 0; i16 < arrayList6.size() && ((ma7) arrayList6.get(i16)).r(this.s3.f, ce2Var) <= f8; i16++) {
                                    ma7 ma7Var3 = (ma7) arrayList6.get(i16);
                                    if (ma7Var3.n()) {
                                        i5 = (int) this.s3.e;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = ma7Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        wxa wxaVar4 = (wxa) obj3;
                                        if (wxaVar4.getBounds().contains((int) ((f6 - this.w5) + i5), (int) ((f8 - this.x5) - ma7Var3.r(this.s3.f, ce2Var)))) {
                                            this.Q5 = wxaVar4;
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
                    na7 na7Var3 = this.s3;
                    if (na7Var3 != null) {
                        ArrayList arrayList8 = na7Var3.f;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            ma7 ma7Var4 = (ma7) obj4;
                            ArrayList arrayList9 = ma7Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((wxa) obj5).getBounds();
                                this.kc.addRect(bounds.left, ma7Var4.r(this.s3.f, ce2Var) + bounds.top, bounds.right, ma7Var4.r(this.s3.f, ce2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    na7 na7Var4 = this.o3;
                    if (na7Var4 != null) {
                        ArrayList arrayList10 = na7Var4.f;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            ma7 ma7Var5 = (ma7) obj6;
                            ArrayList arrayList11 = ma7Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((wxa) obj7).getBounds();
                                this.kc.addRect(bounds2.left, ma7Var5.r(this.o3.f, ce2Var) + bounds2.top, bounds2.right, ma7Var5.r(this.o3.f, ce2Var) + bounds2.bottom, Path.Direction.CW);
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
                                ma7 ma7Var6 = (ma7) obj8;
                                ArrayList arrayList13 = ma7Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((wxa) obj9).getBounds();
                                    this.kc.addRect(bounds3.left, ma7Var6.r(this.S5.B2, ce2Var) + bounds3.top, bounds3.right, ma7Var6.r(this.S5.B2, ce2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.kc;
                    RectF rectF = this.e4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.R5 = true;
                    this.Q5.q = new fd2(this, (byte) 9);
                    na7 na7Var5 = this.s3;
                    if (na7Var5 != null) {
                        ArrayList arrayList14 = na7Var5.f;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            ma7 ma7Var7 = (ma7) obj10;
                            if (ma7Var7.n()) {
                                i4 = (int) this.s3.e;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = ma7Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((wxa) obj11).j((x - this.w5) + i4, (O1 - ma7Var7.r(this.s3.f, ce2Var)) - this.x5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    na7 na7Var6 = this.o3;
                    if (na7Var6 != null) {
                        ArrayList arrayList16 = na7Var6.f;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            ma7 ma7Var8 = (ma7) obj12;
                            if (ma7Var8.n()) {
                                i3 = (int) this.o3.e;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = ma7Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((wxa) obj13).j((x - this.u3) + i3, (O1 - ma7Var8.r(this.o3.f, ce2Var)) - this.v3, sqrt, false);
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
                                ma7 ma7Var9 = (ma7) obj14;
                                if (ma7Var9.n()) {
                                    i2 = (int) this.S5.x2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = ma7Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((wxa) obj15).j((x - this.n0) + i2, (O1 - ma7Var9.r(this.S5.B2, ce2Var)) - this.t0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof hf9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof vd2) {
                                vd2 vd2Var2 = (vd2) childAt2;
                                ArrayList arrayList20 = vd2Var2.ic;
                                if (vd2Var2.getMessageObject() != null && vd2Var2.getMessageObject().O1() == getMessageObject().f1() && !arrayList20.isEmpty()) {
                                    ((wxa) arrayList20.get(0)).q = new dc2(this, vd2Var2, (byte) 7);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((wxa) obj16).j(wxaVar.getBounds().centerX(), wxaVar.getBounds().centerY(), sqrt, false);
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
                TLRPC.TodoItem todoItem = ((ud2) arrayList.get(i2)).t;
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
        qd2 qd2Var = this.Ac;
        if (qd2Var != null) {
            pg0 pg0Var = qd2Var.k;
            if (pg0Var != null) {
                pg0Var.setState(StateSet.NOTHING);
            }
            this.Ac.e.c(false);
            this.Ac = null;
            invalidate();
        }
    }

    public final iu9 d4() {
        if (this.S5 != null && P2()) {
            return (iu9) this.S5.y2.g.get(0);
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pa7 pa7Var;
        if (i == dv7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == dv7.n1) {
            setSpoilersSuppressed(true);
        } else if (i == dv7.G0) {
            TLRPC.User user = this.ya;
            if (user != null && user.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.S5);
            }
        } else if (i == dv7.n4) {
            invalidate();
        } else if (i == dv7.Z2 && (pa7Var = this.S5) != null) {
            TLRPC.MessageMedia messageMedia = pa7Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                w3(pa7Var, this.K, this.F, this.E, this.G, false);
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
        this.Bd.addRoundRect(this.Ad, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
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

    public final void e0() {
        byte b;
        pa7 pa7Var = this.S5;
        if (pa7Var != null) {
            TLRPC.MessageMedia o1 = pa7.o1(pa7Var.k);
            if ((o1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) o1).game_outcome != null && !this.Q) {
                Drawable t = this.T0.t();
                if (t instanceof ha9) {
                    ha9 ha9Var = (ha9) t;
                    if ((ha9Var.n0 != null || ha9Var.Z0) && !this.Q && (b = ha9Var.K) != 1 && b == 2) {
                        if (!ha9Var.Y0) {
                            float p = ha9Var.p();
                            if (ha9Var.V0 != null) {
                                p = ha9Var.b0 / ha9Var.b1;
                            }
                            if (p <= 0.95f) {
                                return;
                            }
                        }
                        this.Q = true;
                        pd2 pd2Var = this.hb;
                        if (pd2Var != null) {
                            pd2Var.o1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void e1(float r45, float r46, android.graphics.Canvas r47, java.util.ArrayList r48, float r49, boolean r50, float r51, boolean r52, boolean r53, boolean r54, boolean r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.e1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final boolean e2() {
        if (this.o3 != null) {
            return true;
        }
        return false;
    }

    public final void e3() {
        wd2 wd2Var = this.v2;
        if (wd2Var != null) {
            wd2Var.h = false;
        }
        e61 e61Var = this.Va;
        if (e61Var != null) {
            e61Var.c(false);
        }
        Drawable drawable = this.I2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        wd2 wd2Var2 = this.v2;
        if (wd2Var2 != null && wd2Var2.g != null) {
            for (int i = 0; i < this.v2.g.size(); i++) {
                rd2 rd2Var = (rd2) this.v2.g.get(i);
                e61 e61Var2 = rd2Var.f;
                if (e61Var2 != null) {
                    e61Var2.c(false);
                }
                pg0 pg0Var = rd2Var.g;
                if (pg0Var != null) {
                    pg0Var.setState(StateSet.NOTHING);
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
        pa7 pa7Var = this.S5;
        if (pa7Var == null) {
            return;
        }
        pa7Var.b0 = f;
        MediaController.z().k0(this.S5, f);
        U3();
    }

    public final boolean f0(MotionEvent motionEvent) {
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
                pg0 pg0Var = this.x8;
                if (pg0Var != null) {
                    pg0Var.setHotspot(x, O1);
                    this.x8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.Wa.i && !rectF.contains(x, O1)) {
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

    public final void f1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        pa7 pa7Var = this.S5;
        if (pa7Var != null && !pa7Var.r4()) {
            float f3 = this.t0;
            ce2 ce2Var = this.xb;
            if (ce2Var.m2) {
                float f4 = ce2Var.o2;
                float f5 = ce2Var.L1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (ce2Var.L1 != 1.0f && ce2Var.H0) {
                canvas.save();
                n97 n97Var = this.N6;
                if (n97Var != null) {
                    Rect bounds = n97Var.getBounds();
                    if (this.S5.P3() && !this.E6 && !this.F) {
                        canvas.clipRect(bm.M(4.0f) + bounds.left, bm.M(4.0f) + bounds.top, bounds.right - bm.M(10.0f), bounds.bottom - bm.M(4.0f));
                    } else {
                        canvas.clipRect(bm.M(4.0f) + bounds.left, bm.M(4.0f) + bounds.top, bounds.right - bm.M(4.0f), bounds.bottom - bm.M(4.0f));
                    }
                }
                uo7 uo7Var = this.Oc;
                if (uo7Var != null && uo7Var.h) {
                    pa7 pa7Var2 = this.S5;
                    e1(this.n0, f, canvas, pa7Var2.B2, pa7Var2.x2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    e1(this.n0, f, canvas, ce2Var.I0, ce2Var.O0, false, 1.0f - ce2Var.L1, true, false, false, false);
                    pa7 pa7Var3 = this.S5;
                    e1(this.n0, f, canvas, pa7Var3.B2, pa7Var3.x2, true, ce2Var.L1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = ce2Var.E1;
            if (z && this.N6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.u1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float A = bh4.A(1.0f, ce2Var.L1, this.S5.X5(ce2Var) * i2, f3);
                    float f6 = ce2Var.o2;
                    if (this.u1) {
                        i3 = 1;
                    }
                    f2 = A;
                    f = f6 - ((this.S5.X5(ce2Var) * i3) * ce2Var.L1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(this.N6.getBounds());
                if (this.S5.P3() && !this.E6 && !this.F) {
                    rectF.left += bm.M(4.0f);
                    M = rectF.right - bm.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += bm.M(4.0f);
                    M = rectF.right - bm.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = ce2Var.o2;
                canvas.clipRect(f7, f8, M, this.S5.X5(ce2Var) + f8 + bm.M(4.0f));
                pa7 pa7Var4 = this.S5;
                e1(this.n0, f, canvas, pa7Var4.B2, pa7Var4.x2, false, 1.0f - ce2Var.L1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.N6.getBounds());
                if (this.S5.P3() && !this.E6 && !this.F) {
                    rectF.left += bm.M(4.0f);
                    M2 = rectF.right - bm.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += bm.M(4.0f);
                    M2 = rectF.right - bm.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.t0, M2, bm.M(4.0f) + this.S5.X5(ce2Var) + i);
                pa7 pa7Var5 = this.S5;
                e1(this.n0, f2, canvas, pa7Var5.B2, pa7Var5.x2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            pa7 pa7Var6 = this.S5;
            e1(this.n0, f, canvas, pa7Var6.B2, pa7Var6.x2, true, 1.0f, true, false, false, false);
        }
    }

    public final boolean f2() {
        if (t2()) {
            pa7 pa7Var = this.S5;
            if (pa7Var.D != 27 && !pa7Var.r4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f3(int i) {
        fc6 fc6Var;
        fc6 fc6Var2 = this.w4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < fc6Var2.a; i2++) {
                if (((Pair) ((ArrayList) fc6Var2.e).get(i2)).second == valueOf) {
                    fc6Var2.k(i2);
                }
            }
        } else {
            fc6Var2.e(true);
        }
        xd2 xd2Var = this.r0;
        if (xd2Var != null && (fc6Var = xd2Var.i) != null) {
            fc6Var.e(true);
        }
        this.s4 = null;
        xd2 xd2Var2 = this.r0;
        if (xd2Var2 != null) {
            xd2Var2.j = null;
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
        pa7 pa7Var = this.S5;
        if (pa7Var == null) {
            return;
        }
        pa7Var.b0 = f;
        pa7Var.i0 = (int) (pa7Var.M0() * f);
        U3();
    }

    public final boolean g0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.g0(android.view.MotionEvent):boolean");
    }

    public final void g1(android.graphics.Canvas r63, float r64) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.g1(android.graphics.Canvas, float):void");
    }

    public final boolean g2() {
        xd2 xd2Var = this.r0;
        if (xd2Var != null && xd2Var.b) {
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
        return new cd2(this);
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
        tn0[] tn0VarArr = (tn0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), tn0.class);
        for (int length = tn0VarArr.length - 1; length >= 0; length--) {
            int spanStart = spannableStringBuilder.getSpanStart(tn0VarArr[length]);
            int spanEnd = spannableStringBuilder.getSpanEnd(tn0VarArr[length]);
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

    public defpackage.bn[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.getAnimatedEmojiSpans():bn[]");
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

    public f97 getBackgroundDrawable() {
        return this.ib;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        ha7 ha7Var = this.L;
        int i2 = 0;
        if (ha7Var != null) {
            int i3 = 4;
            if ((ha7Var.l & 4) == 0) {
                i = bm.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.L.l & 8) == 0) {
                pa7 pa7Var = this.S5;
                if (pa7Var != null && pa7Var.P3()) {
                    i3 = 3;
                }
                i += bm.M(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.J;
        if (!z || !this.I) {
            if (z) {
                i2 = bm.M(1.0f);
            } else {
                i2 = bm.M(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.g7) - i2) + i;
        if (!this.E6) {
            if (this.I) {
                backgroundDrawableTop += bm.M(1.0f);
            }
            if (this.J) {
                return bm.M(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        pa7 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.P3()) {
            boolean z = this.Nb;
            int i3 = this.f7 - this.d7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * bm.M(9.0f)));
            }
            if (this.E6) {
                i2 = bm.M(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.Nb) {
            if (!M2()) {
                if ((this.h6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || pa7.B0(messageObject.k) == 489000)) && this.I6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = bm.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * bm.M(6.0f)));
        } else {
            if (!M2()) {
                if ((this.h6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || pa7.B0(messageObject.k) == 489000)) && this.I6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int M = bm.M(f2);
            if (!this.E6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + bm.M(f) + M;
        }
        ka7 ka7Var = this.K;
        if (ka7Var != null && !ka7Var.i && (i = this.L.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.Nb) {
            if (this.J) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * bm.M(6.0f)));
            }
        } else if (!this.E6 && this.J) {
            return bm.M(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int M;
        int i;
        int backgroundDrawableLeft;
        pa7 pa7Var;
        pa7 pa7Var2;
        int i2 = this.d7;
        if (this.Nb) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * bm.M(3.0f)));
            if (this.J && (pa7Var2 = this.S5) != null && pa7Var2.P3()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * bm.M(6.0f)));
            }
            if (this.J && ((pa7Var = this.S5) == null || !pa7Var.P3())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * bm.M(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.E6) {
                M = 0;
            } else {
                M = bm.M(3.0f);
            }
            i = i2 - M;
            if (!this.E6 && this.J) {
                i -= bm.M(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        ha7 ha7Var = this.L;
        int i2 = 0;
        if (ha7Var != null && (ha7Var.l & 4) == 0) {
            i = 0 - bm.M(3.0f);
        } else {
            i = 0;
        }
        if (!this.I) {
            i2 = bm.M(1.0f);
        }
        int i3 = i + i2;
        if (!this.E6 && this.I) {
            return i3 - bm.M(1.0f);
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
        ce2 ce2Var = this.xb;
        if (ce2Var.C1) {
            return bm.X1(ce2Var.L1, ce2Var.B1, this.d0);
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
        pa7 pa7Var = this.S5;
        if (pa7Var != null && pa7Var.P3()) {
            z = true;
        } else {
            z = false;
        }
        if (Z2()) {
            if (this.L != null) {
                f2 = 73.0f;
            } else {
                pa7 pa7Var2 = this.S5;
                if (pa7Var2 != null && pa7Var2.j2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = bm.M(f2);
        } else {
            i = 0;
        }
        if (z && (U(this.S5) || this.K4)) {
            i2 = bm.M(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.K5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            pa7 pa7Var3 = this.S5;
            if (pa7Var3 != null && pa7Var3.P3()) {
                M = (getMeasuredWidth() - widthForButtons) - bm.M(10.0f);
            } else {
                int i4 = this.P6;
                if (!this.E6 && !this.J) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i4 + bm.M(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((eq0) arrayList.get(i6)).c * widthForButtons)) + M);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.S != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.S.j()) - bm.M(18.0f))) / 2);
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
        pa7 pa7Var = this.S5;
        if (pa7Var != null && !pa7Var.P3() && (U(this.S5) || this.K4)) {
            i = bm.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.K5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            pa7 pa7Var2 = this.S5;
            if (pa7Var2 != null && pa7Var2.P3()) {
                M = (getMeasuredWidth() - getWidthForButtons()) - bm.M(10.0f);
            } else {
                int i2 = this.P6;
                if (!this.E6 && !this.J) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i2 + bm.M(f);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                eq0 eq0Var = (eq0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (eq0Var.c * f2)) + M + ((int) (eq0Var.e * f2)));
            }
            backgroundDrawableRight = Math.max(backgroundDrawableRight, i3);
        }
        if (this.S != null) {
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.S.j() + getParentWidth()) + bm.M(18.0f))) / 2);
        }
        if (this.e0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public na7 getCaptionLayout() {
        return this.o3;
    }

    public float getCaptionX() {
        ce2 ce2Var = this.xb;
        if (ce2Var.x0) {
            if (ce2Var.D0) {
                this.u3 += ce2Var.h0;
            } else if (ce2Var.t0) {
                float f = this.u3;
                float f2 = ce2Var.L1;
                this.u3 = bh4.A(1.0f, f2, ce2Var.r0, f * f2);
            } else if (!pa7.R4(this.S5.k) || !TextUtils.isEmpty(this.S5.z)) {
                this.u3 += ce2Var.h0;
            }
        }
        return this.u3;
    }

    public float getCaptionY() {
        float f = this.v3;
        ce2 ce2Var = this.xb;
        if (ce2Var.x0) {
            if (ce2Var.D0) {
                return f - getTranslationY();
            }
            if (ce2Var.t0) {
                float f2 = ce2Var.L1;
                return bh4.A(1.0f, f2, ce2Var.s0, f * f2);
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
        if (bna.T0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - bm.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean Q5 = this.S5.Q5();
        float f = this.N9;
        if (Q5) {
            intrinsicHeight = a2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = nwb.F3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (bm.R1()) {
            parentWidth = bm.R0();
        } else {
            parentWidth = getParentWidth();
        }
        return (parentWidth - bm.M(32.0f)) - getCompactSideMenuWidth();
    }

    public int getCompactLeft() {
        return bm.M(16.0f);
    }

    public int getCompactRight() {
        return (getMeasuredWidth() - bm.M(16.0f)) - getCompactSideMenuWidth();
    }

    public int getCurrentBackgroundLeft() {
        n97 n97Var = this.N6;
        if (n97Var == null) {
            return 0;
        }
        int i = n97Var.getBounds().left;
        if (!this.S5.P3() && this.xb.A0 != 1.0f) {
            boolean z = this.Nb;
            if ((z || !this.E6) && !this.J) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * bm.M(6.0f)));
                }
                return i - bm.M(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        n97 n97Var = this.N6;
        if (n97Var == null) {
            return getWidth();
        }
        int i = n97Var.getBounds().right;
        if (this.S5.P3() && this.xb.A0 != 1.0f && (((z = this.Nb) || !this.E6) && !this.J)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * bm.M(6.0f)) + i);
            }
            return bm.M(6.0f) + i;
        }
        return i;
    }

    public TLRPC.Chat getCurrentChat() {
        return this.za;
    }

    public ka7 getCurrentMessagesGroup() {
        return this.K;
    }

    public ha7 getCurrentPosition() {
        return this.L;
    }

    public TLRPC.User getCurrentUser() {
        return this.ya;
    }

    public pd2 getDelegate() {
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
        ce2 ce2Var = this.xb;
        if (z) {
            Typeface typeface = bm.a;
            M2 = this.o0 - bm.M(10.0f);
        } else {
            if (this.T1) {
                Typeface typeface2 = bm.a;
                i = this.o0;
                M3 = bm.M(1.0f);
            } else if (this.S5.r4()) {
                Typeface typeface3 = bm.a;
                i = this.o0;
                M3 = bm.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.S5.P3()) {
                    f = getExtraTextX() + bm.M(12.0f) + this.P6;
                    if (this.S5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.Z7, this.b8) + f) + bm.M(14.0f)) - bm.q.x);
                    }
                } else {
                    boolean z2 = this.E6;
                    int i3 = this.P6;
                    if (z2) {
                        M = bm.M(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.J) {
                            f3 = 18.0f;
                        }
                        M = bm.M(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + M;
                }
                M2 = (f + ce2Var.h0) - bm.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (ce2Var != null) {
            f2 = ce2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.S5.P3() && !this.E6 && !this.J) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int M4 = (int) (((f4 - bm.M(10 + i2)) - getExtraTextX()) - M2);
        float M5 = M2 + bm.M(10.0f);
        if (Math.abs(this.b2) > 1) {
            i4 = ((M4 - bm.M(20.0f)) - this.a2) - this.b2;
        }
        return M5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.X1;
        ce2 ce2Var = this.xb;
        if (!ce2Var.s2) {
            f = (-ce2Var.k0) + ce2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.o2;
    }

    public TLRPC.TL_availableEffect getEffect() {
        pa7 pa7Var;
        ha7 ha7Var = this.L;
        if ((ha7Var == null || ha7Var.h) && (pa7Var = this.S5) != null) {
            return pa7Var.N0();
        }
        return null;
    }

    public na7 getExplanationLayout() {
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
        cd9 cd9Var = this.N;
        if (g2) {
            if (cd9Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += bm.M(i + 2) + this.r0.r;
        }
        if (this.z7) {
            i2 += getCommentButtonHeight();
        }
        if (!cd9Var.p) {
            this.S5.getClass();
            return i2 + cd9Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = bna.T0;
        if (i >= 15) {
            return bm.M(2.0f);
        }
        if (i >= 11) {
            return bm.M(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!t2()) {
            if (!this.S5.P3() && ((!this.E6 || this.o3 != null) && (i = bna.T0) > 11)) {
                return bm.M((i - 11) / 1.5f);
            }
            if (!this.S5.P3() && this.Ob && this.I6 && this.S5.D == 5) {
                return (int) ((bm.e3(this.Z6, u2()) - bm.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        xd2 xd2Var = this.r0;
        if (xd2Var != null) {
            return xd2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        pa7 pa7Var = this.S5;
        if (pa7Var != null) {
            int i = pa7Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.g4;
                if (photoSize != null) {
                    return hf4.s(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.L1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return hf4.s(null, this.M1);
                }
                TLRPC.PhotoSize photoSize2 = this.g4;
                if (photoSize2 != null) {
                    return hf4.s(null, photoSize2);
                }
            } else if (!pa7Var.E0) {
                if (pa7Var.y0 && !TextUtils.isEmpty(pa7Var.k.attachPath)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.getIconForCurrentState():int");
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
        pa7 pa7Var;
        pa7 pa7Var2;
        int i2;
        int i3;
        float f;
        int M3;
        int parentWidth;
        ha7 ha7Var;
        if (t2() && this.K == null) {
            return getCompactContentWidth();
        }
        byte b = this.L1;
        if (b != 6 && b != 8 && (i2 = (pa7Var2 = this.S5).D) != 5) {
            ka7 ka7Var = this.K;
            int i4 = 0;
            if (ka7Var != null && !ka7Var.i) {
                if (bm.R1()) {
                    parentWidth = bm.R0();
                } else {
                    parentWidth = getParentWidth();
                }
                i3 = 0;
                for (int i5 = 0; i5 < this.K.e.size(); i5++) {
                    if (((ha7) this.K.e.get(i5)).c != 0) {
                        break;
                    }
                    i3 = (int) (Math.ceil(((ha7Var.e + ha7Var.j) / 1000.0f) * parentWidth) + i3);
                }
                if (this.Z6) {
                    i4 = 71;
                } else if (Z2()) {
                    i4 = 48;
                }
                M3 = bm.M(i4 + 31);
            } else if (i2 == 19) {
                int i6 = pa7Var2.v2;
                int M4 = bm.q.x - bm.M(52.0f);
                if (this.I6) {
                    i4 = bm.M(48.0f);
                }
                return Math.max(i6, (int) ((M4 - i4) * 0.5f));
            } else {
                i3 = this.d7;
                if (pa7Var2.n2 && pa7Var2.P3() && U(this.S5)) {
                    i3 -= bm.M(25.0f);
                }
                if (this.E6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                M3 = bm.M(f);
            }
            return i3 - M3;
        }
        float f2 = 0.0f;
        if (bm.R1()) {
            min = bm.R0();
            if (this.Z6) {
                f2 = 71.0f;
            } else if (Z2()) {
                f2 = 42.0f;
            }
            M = bm.M(f2);
        } else {
            min = Math.min(getParentWidth(), bm.q.y);
            if (this.Z6) {
                f2 = 71.0f;
            } else if (Z2()) {
                f2 = 42.0f;
            }
            M = bm.M(f2);
        }
        int i7 = min - M;
        pa7 pa7Var3 = this.S5;
        if (pa7Var3 != null && pa7Var3.n2 && pa7Var3.P3() && U(this.S5)) {
            i7 -= bm.M(25.0f);
        }
        if (this.Ob && ((pa7Var = this.S5) == null || !pa7Var.T4())) {
            i = i7 - (this.d7 - (bm.e3(this.Z6, u2()) - bm.u));
            M2 = bm.M(57.0f);
        } else if (this.Z6 && (this.S5.D == 5 || this.L1 == 6)) {
            return this.d7 - bm.M(57.0f);
        } else {
            i = i7 - this.d7;
            M2 = bm.M(57.0f);
        }
        return i - M2;
    }

    public int getMediaOffsetY() {
        ce2 ce2Var = this.xb;
        if (ce2Var.a2) {
            return bm.X1(ce2Var.L1, ce2Var.Z1, this.W1);
        }
        return this.W1;
    }

    @Override
    public pa7 getMessageObject() {
        pa7 pa7Var = this.T5;
        if (pa7Var != null) {
            return pa7Var;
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
            i = i2 - bm.M(32.0f);
        } else {
            i = this.k9;
        }
        return (int) (f + i + bm.M(2.0f) + (bm.M(20.0f) / 2));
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
        pa7 pa7Var = this.S5;
        if (pa7Var == null) {
            pa7Var = this.T5;
        }
        if (pa7Var != null && pa7Var.t1 && (i = this.K0) > 0) {
            return i;
        }
        return bm.q.x;
    }

    public float getPhotoBottom() {
        if (e4()) {
            float f = this.qc;
            if (f > 0.0f) {
                return f;
            }
            return this.g7 - bm.M(5.0f);
        }
        ti5 ti5Var = this.Z5;
        if (ti5Var != null) {
            return ti5Var.e + ti5Var.h;
        }
        return this.T0.x();
    }

    public ImageReceiver getPhotoImage() {
        return this.T0;
    }

    public ArrayList<ud2> getPollButtons() {
        return this.S4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().P3()) {
            return (bm.M(3.0f) + this.f7) - this.d7;
        }
        if (this.a7) {
            return bm.M(82.0f);
        }
        if (Z2()) {
            return bm.M(59.0f);
        }
        return bm.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.d7) - bm.M(15.0f);
    }

    public pa7 getPrimaryMessageObject() {
        pa7 pa7Var;
        pa7 pa7Var2 = this.S5;
        if (pa7Var2 != null && this.K != null && pa7Var2.A2()) {
            pa7Var = this.K.c();
        } else {
            pa7Var = null;
        }
        if (pa7Var != null) {
            return pa7Var;
        }
        return this.S5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.P0;
    }

    public cd9 getReactionsLayout() {
        return this.N;
    }

    public int getRepliesCount() {
        ka7 ka7Var = this.K;
        if (ka7Var != null && !ka7Var.d.isEmpty()) {
            return ((pa7) this.K.d.get(0)).N1();
        }
        return this.S5.N1();
    }

    public iwb getResourcesProvider() {
        return this.fc;
    }

    public RectF getScrimBlockBounds() {
        return this.Ad;
    }

    public u6a getSeekBarWaveform() {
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
        ka7 ka7Var = this.K;
        if (ka7Var != null) {
            ArrayList arrayList = ka7Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                pa7 pa7Var = (pa7) obj;
                if (pa7Var != null && (message2 = pa7Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        pa7 pa7Var2 = this.S5;
        if (pa7Var2 == null || (message = pa7Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        ce2 ce2Var = this.xb;
        if (ce2Var.z1) {
            return bm.X1(ce2Var.L1, ce2Var.y1, this.V);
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
        ce2 ce2Var = this.xb;
        if (ce2Var.i1) {
            i = bm.X1(ce2Var.L1, ce2Var.h1, this.R9);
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
                i2 = t2() ? getCommentButtonHeight() : bm.M(41.3f);
            }
        } else if (this.S5.r4()) {
            i = -bm.M(48.0f);
            if (this.e7) {
                i -= bm.M(4.0f);
            }
            return c2(i);
        } else if (this.z7) {
            i2 = t2() ? getCommentButtonHeight() : bm.M(43.0f);
        }
        i = -i2;
        return c2(i);
    }

    public int getTopMediaOffset() {
        pa7 pa7Var = this.S5;
        if (pa7Var != null && pa7Var.D == 14) {
            return this.W1 + this.jb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        ce2 ce2Var = this.xb;
        if (ce2Var.v1) {
            return bm.X1(ce2Var.L1, ce2Var.u1, this.f0);
        }
        return this.f0;
    }

    public ce2 getTransitionParams() {
        return this.xb;
    }

    public float getVideoTranscriptionProgress() {
        pa7 pa7Var;
        ce2 ce2Var = this.xb;
        if (ce2Var != null && (pa7Var = this.S5) != null && pa7Var.h4()) {
            boolean z = ce2Var.m1;
            boolean z2 = this.K6;
            if (z) {
                float f = ce2Var.L1;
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
        ce2 ce2Var = this.xb;
        if (ce2Var.O1) {
            return bm.X1(ce2Var.L1, ce2Var.P1, this.M5);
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
        x0(j, j2);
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

    public final boolean h0(MotionEvent motionEvent) {
        qub m2;
        boolean z;
        boolean z2;
        int M;
        int i;
        xd2 xd2Var;
        int M2;
        int extraTextX;
        int i2;
        ka7 ka7Var;
        pd2 pd2Var = this.hb;
        if (pd2Var != null && (m2 = pd2Var.m2()) != null && (m2.a() || m2.d())) {
            ArrayList arrayList = this.S5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            bt9 bt9Var = this.S5.y2;
            if (bt9Var != null && !bt9Var.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || e2() || z2) && ((this.j1 || this.K != null) && (this.K == null || this.hb.J()))) {
                if (this.S5.A2() && (ka7Var = this.K) != null && !ka7Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof vd2) {
                                vd2 vd2Var = (vd2) childAt;
                                ka7 currentMessagesGroup = vd2Var.getCurrentMessagesGroup();
                                ha7 currentPosition = vd2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.K.a && (currentPosition.l & B()) != 0 && (currentPosition.l & 1) != 0) {
                                    m2.c = (int) vd2Var.u3;
                                    m2.d = (int) vd2Var.v3;
                                    m2.a0(vd2Var);
                                    if (vd2Var == this) {
                                        return m2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - vd2Var.getLeft(), getTop() - vd2Var.getTop());
                                    boolean L = m2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - vd2Var.getLeft()), -(getTop() - vd2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    pa7 pa7Var = this.S5;
                    if (pa7Var != null && !pa7Var.t1 && (xd2Var = this.r0) != null && xd2Var.g != null && O1(motionEvent) >= this.q0) {
                        m2.r0 = false;
                        m2.t0 = true;
                        m2.v0 = false;
                        ka7 ka7Var2 = this.K;
                        if (ka7Var2 != null && !ka7Var2.i) {
                            i2 = (int) this.u3;
                        } else {
                            float f = 12.0f;
                            if (this.S5.P3()) {
                                int extraTextX2 = getExtraTextX() + bm.M(12.0f) + this.P6;
                                if (this.S5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (bm.M(14.0f) + (Math.max(this.Z7, this.b8) + extraTextX2)) - bm.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.E6;
                                int i4 = this.P6;
                                if (z3) {
                                    M2 = bm.M(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.J) {
                                        f = 18.0f;
                                    }
                                    M2 = bm.M(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = M2 + extraTextX;
                            }
                        }
                        int M3 = ((int) (i2 + this.xb.h0)) - bm.M(1.33f);
                        int i5 = this.q0;
                        m2.c = (bm.M(10.0f) + M3) - this.r0.o;
                        m2.d = bm.M(22.0f) + i5;
                    } else {
                        if (z2 && P2()) {
                            if (O1(motionEvent) < this.S5.y2.t() + this.t0) {
                                m2.r0 = false;
                                m2.t0 = false;
                                m2.v0 = true;
                                int i6 = this.n0;
                                int i7 = this.t0;
                                m2.c = i6;
                                m2.d = i7;
                            }
                        }
                        if (e2()) {
                            m2.r0 = false;
                            m2.t0 = false;
                            m2.v0 = false;
                            m2.c = (int) this.u3;
                            m2.d = (int) this.v3;
                        } else {
                            pa7 pa7Var2 = this.S5;
                            if (pa7Var2 != null && !pa7Var2.t1 && this.o2 != null && (!this.u1 ? O1(motionEvent) > this.X1 : O1(motionEvent) < this.t0)) {
                                m2.r0 = true;
                                m2.t0 = false;
                                m2.v0 = false;
                                if (this.S1) {
                                    i = this.o0 - bm.M(10.0f);
                                } else {
                                    boolean z4 = this.T1;
                                    int i8 = this.o0;
                                    if (z4) {
                                        M = bm.M(1.0f);
                                    } else {
                                        M = bm.M(1.0f);
                                    }
                                    i = M + i8;
                                }
                                int M4 = bm.M(10.0f) + i + this.Z1;
                                int i9 = this.X1;
                                m2.c = M4;
                                m2.d = i9;
                            } else if (z2) {
                                m2.r0 = false;
                                m2.t0 = false;
                                m2.v0 = true;
                                int i10 = this.n0;
                                int i11 = this.t0;
                                m2.c = i10;
                                m2.d = i11;
                            } else {
                                m2.r0 = false;
                                m2.t0 = false;
                                m2.v0 = false;
                                int i12 = this.n0;
                                int i13 = this.t0;
                                m2.c = i12;
                                m2.d = i13;
                            }
                        }
                    }
                    m2.a0(this);
                    return m2.L(motionEvent);
                }
            }
        }
        return false;
    }

    public final void h1(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.h1(android.graphics.Canvas):void");
    }

    public final boolean h2() {
        iwb iwbVar = this.fc;
        if (iwbVar != null) {
            return iwbVar.h();
        }
        return nwb.d1();
    }

    public final void h3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        fd2 fd2Var = this.mc;
        om2 om2Var = this.w;
        om2Var.a(fd2Var);
        fd2 fd2Var2 = this.nc;
        om2Var.a(fd2Var2);
        pa7 pa7Var = this.S5;
        if (pa7Var != null) {
            boolean isEmpty = TextUtils.isEmpty(pa7Var.z);
            pa7 pa7Var2 = this.S5;
            if (!isEmpty) {
                charSequence = pa7Var2.z;
            } else {
                charSequence = pa7Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = xr4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    xr4[] xr4VarArr = (xr4[]) spanned.getSpans(0, spanned.length(), xr4.class);
                    for (xr4 xr4Var : xr4VarArr) {
                        if (xr4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(xr4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(xr4Var.b.date));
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
                        om2Var.a(fd2Var2);
                        kk8 kk8Var = new kk8(om2Var, fd2Var2, (byte) 6);
                        om2Var.a.put(fd2Var2, kk8Var);
                        if (j8 > 0) {
                            bm.g3(kk8Var, j8);
                        } else {
                            bm.f3(kk8Var);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean i() {
        ka7 ka7Var = this.K;
        if (ka7Var != null && ka7Var.i) {
            ha7 ha7Var = this.L;
            if (ha7Var != null && (ha7Var.l & 4) != 0) {
                return this.E;
            }
            return true;
        }
        return this.E;
    }

    public final boolean i0(MotionEvent motionEvent) {
        if (this.S5.r4() && this.S5.b1) {
            int x = (int) motionEvent.getX();
            int O1 = (int) O1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.j2 - bm.M(6.0f) && f <= this.j2 + this.h2 + bm.M(6.0f)) {
                    float f2 = O1;
                    if (f2 >= this.k2 - bm.M(2.0f) && f2 <= this.k2 + this.i2 + bm.M(2.0f)) {
                        e61 e61Var = this.m2;
                        if (e61Var != null) {
                            e61Var.c(true);
                        }
                        this.l2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.l2) {
                pd2 pd2Var = this.hb;
                if (pd2Var != null) {
                    pd2Var.B1();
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

    public void i1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.i1(android.graphics.Canvas):void");
    }

    public final boolean i2() {
        pa7 pa7Var = this.S5;
        if ((pa7Var != null && pa7Var.t2()) || this.O5) {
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
        pa7 pa7Var;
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
                    if (this.w4.a <= 0 && this.N.p && ((pa7Var = this.S5) == null || !pa7Var.t1)) {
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
        dd2 dd2Var;
        pg0 pg0Var;
        if (this.K4 && ((!this.Ob || getVideoTranscriptionProgress() > 0.0f || this.S2) && (dd2Var = this.L4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float O1 = O1(motionEvent);
            if (action != 1 && action != 3) {
                if (dd2Var.v.contains((int) x, (int) O1)) {
                    if (action == 0) {
                        dd2Var.A = true;
                    }
                    if (dd2Var.A && (pg0Var = dd2Var.q) != null) {
                        pg0Var.setHotspot(x, O1);
                        dd2Var.q.setState(gbc.O);
                        dd2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (dd2Var.A && action == 1) {
                dd2Var.t();
                return true;
            } else {
                dd2Var.A = false;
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
        hm hmVar = this.T0;
        float alpha = hmVar.getAlpha();
        if (this.S5.g4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        hmVar.setAlpha(f * alpha);
        hmVar.h(canvas, null);
        hmVar.setAlpha(alpha);
        canvas.restore();
        Paint b2 = b2("paintChatTimeBackground");
        int alpha2 = b2.getAlpha();
        b2.setAlpha((int) (alpha2 * this.n4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, b2);
        b2.setAlpha(alpha2);
    }

    public final boolean j2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.j2():boolean");
    }

    public final void j3(boolean z, boolean z2) {
        ka7 ka7Var;
        ka7 ka7Var2;
        pa7 pa7Var;
        if (!z2 || (pa7Var = this.S5) == null || !pa7Var.a0) {
            if (z) {
                this.q3 = null;
                CheckBoxBase checkBoxBase = this.l1;
                iwb iwbVar = this.fc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, iwbVar, this);
                    this.l1 = checkBoxBase2;
                    if (this.N0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.F != iwbVar) {
                    checkBoxBase.F = iwbVar;
                    checkBoxBase.b();
                }
            }
            if (z && (((ka7Var = this.K) != null && ka7Var.d.size() > 1) || ((ka7Var2 = this.U5) != null && ka7Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase3 = this.k1;
                iwb iwbVar2 = this.fc;
                if (checkBoxBase3 == null) {
                    CheckBoxBase checkBoxBase4 = new CheckBoxBase(21, iwbVar2, this);
                    this.k1 = checkBoxBase4;
                    if (!checkBoxBase4.y) {
                        checkBoxBase4.y = true;
                        checkBoxBase4.b();
                    }
                    if (this.N0) {
                        this.k1.l = true;
                    }
                } else if (checkBoxBase3.F != iwbVar2) {
                    checkBoxBase3.F = iwbVar2;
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

    public final boolean k0() {
        pa7 pa7Var = this.S5;
        if (pa7Var != null && pa7Var.D == 17) {
            TLRPC.MessageMedia o1 = pa7.o1(pa7Var.k);
            if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) o1).results.has_unread_votes;
            }
        }
        return false;
    }

    public boolean k1(Canvas canvas) {
        fn m;
        int i;
        boolean z;
        pa7 pa7Var = this.S5;
        hm hmVar = this.T0;
        if (pa7Var != null && pa7Var.E3() && (m = hmVar.m()) != null && (i = m.d[4]) > 0) {
            float l = 1.0f - Utilities.l(((i - 90) - m.o()) / 500.0f);
            if (l > 0.0f) {
                if (l < 1.0f) {
                    z = hmVar.h(canvas, null);
                } else {
                    z = true;
                }
                hmVar.U0 = true;
                float alpha = hmVar.getAlpha();
                hmVar.setAlpha(l * alpha);
                hmVar.h(canvas, null);
                hmVar.setAlpha(alpha);
                hmVar.U0 = false;
                return z;
            }
        }
        return hmVar.h(canvas, null);
    }

    public final boolean k2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.k2():boolean");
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
        ka7 ka7Var = this.K;
        if (ka7Var != null && ka7Var.i) {
            ha7 ha7Var = this.L;
            if (ha7Var != null && (ha7Var.l & 8) != 0) {
                return this.F;
            }
            return true;
        }
        return this.F;
    }

    public final boolean l0(float f, int i) {
        cd9 cd9Var = this.N;
        if (!cd9Var.H) {
            return false;
        }
        float y = getY() + cd9Var.c;
        if (y <= f || (y + cd9Var.m) - bm.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void l1(Canvas canvas) {
        if (this.D8 && this.C8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                m1(canvas);
            } catch (Throwable th) {
                mf4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.D8 = false;
                long j = this.S5.F0().id;
                wm8.b.remove(Long.valueOf(j));
                wm8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.hb != null) {
                    bm.f3(new fd2(this, (byte) 7));
                }
            }
        }
    }

    public final boolean l2() {
        pa7 pa7Var = this.S5;
        if (pa7Var != null && pa7Var.P5()) {
            ha7 ha7Var = this.L;
            if (ha7Var != null) {
                int i = ha7Var.l;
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
        pa7 pa7Var;
        if (z || !z3 || (pa7Var = this.S5) == null || !pa7Var.a0) {
            CheckBoxBase checkBoxBase = this.l1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.k1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            f97 f97Var = this.ib;
            float f = 0.0f;
            if (f97Var.e == z2) {
                if (f97Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    f97Var.d = f;
                    f97Var.f = false;
                    return;
                }
                return;
            }
            f97Var.e = z2;
            f97Var.f = z3;
            if (z3) {
                f97Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                f97Var.d = f;
            }
            f97Var.a();
            vd2 vd2Var = f97Var.m;
            if (vd2Var != null) {
                vd2Var.invalidate();
                if (vd2Var.getParent() != null) {
                    ((ViewGroup) vd2Var.getParent()).invalidate();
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
        if (j == j2 && ((this.L != null || ((message = this.S5.k) != null && message.paid_message_stars > 0)) && qfa.B(this.c6).I(this.S5.f1()) && ((i = this.Q3) == 1 || (i == 4 && this.L1 == 5)))) {
            this.R0 = true;
            getIconForCurrentState();
            radialProgress2.setIcon(6, false, true);
        }
        long j3 = this.z1;
        if (j3 > 0 && Math.abs(j3 - j2) > 1048576) {
            this.z1 = j2;
        }
        x0(j, j2);
    }

    public final boolean m0() {
        yg4 yg4Var;
        hf4 H = hf4.H(this.c6);
        String filename = getFilename();
        if (filename == null || (yg4Var = (yg4) H.h.get(filename)) == null || !yg4Var.T) {
            return false;
        }
        yg4Var.T = false;
        return true;
    }

    public final void m1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.m1(android.graphics.Canvas):void");
    }

    public final boolean m2() {
        int selectionOverlayColor = getSelectionOverlayColor();
        if (selectionOverlayColor != 0 && selectionOverlayColor != -65536) {
            return true;
        }
        return false;
    }

    public final boolean m3(boolean z) {
        hi7 hi7Var;
        vd2 vd2Var;
        if (this.S5.U2()) {
            Drawable t = this.T0.t();
            if (t instanceof ha9) {
                final ha9 ha9Var = (ha9) t;
                String C0 = this.S5.C0();
                TLRPC.TL_messages_stickerSet o0 = dy6.d0(this.c6).o0(C0);
                if (o0 == null) {
                    dy6.d0(this.c6).e1(C0, true, true);
                    return false;
                }
                int D0 = this.S5.D0();
                if ("🎰".equals(this.S5.C0())) {
                    if (D0 >= 0 && D0 <= 64) {
                        vva vvaVar = (vva) ha9Var;
                        if (vvaVar.V0 == null && !vvaVar.W0) {
                            int i = D0 - 1;
                            int T = vva.T(i & 3);
                            int T2 = vva.T((i >> 2) & 3);
                            int T3 = vva.T(i >> 4);
                            if (T == 4 && T2 == 4 && T3 == 4) {
                                T = 5;
                                T3 = 5;
                                T2 = 5;
                            }
                            vvaVar.c1 = T;
                            vvaVar.d1 = T2;
                            vvaVar.e1 = T3;
                            pa7 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            vvaVar.W0 = true;
                            vd2Var = this;
                            Utilities.e.b(new v75(vvaVar, o0, i2, messageObject, vd2Var, z, (byte) 5));
                        } else {
                            vd2Var = this;
                        }
                        if (vd2Var.S5.O3()) {
                            ha9Var.O(Integer.MAX_VALUE, vd2Var.Eb);
                        }
                        vd2Var.S5.n1 = false;
                    } else {
                        vd2Var = this;
                    }
                    if (ha9Var.n0 == null && !ha9Var.Z0 && o0.documents.size() > 0) {
                        vva vvaVar2 = (vva) ha9Var;
                        if (vvaVar2.n0 == null && !vvaVar2.Z0) {
                            vvaVar2.Z0 = true;
                            Utilities.e.b(new md7(vvaVar2, o0, vd2Var.getMessageObject().K1, vd2Var.getMessageObject(), vd2Var, (byte) 27));
                            return true;
                        }
                    }
                } else {
                    if (ha9Var.n0 == null && !ha9Var.Z0 && o0.documents.size() > 0) {
                        TLRPC.Document document = o0.documents.get(0);
                        hf4.H(this.c6);
                        File L = hf4.L(document, null, true, true);
                        if (ha9Var.n0 == null && !ha9Var.Z0) {
                            final String y2 = bm.y2(L, 0);
                            if (TextUtils.isEmpty(y2)) {
                                ws3.q(this.c6).a(hf4.s(null, document), this.S5, this);
                                hf4.H(this.c6).Z(document, o0, 1, 1);
                            } else {
                                ha9Var.Z0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final ha9 ha9Var2 = ha9Var;
                                                String str = y2;
                                                if (ha9Var2.X0) {
                                                    bm.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            ha9 ha9Var3 = ha9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    ha9Var3.Z0 = false;
                                                                    if (!ha9Var3.W0 && ha9Var3.X0) {
                                                                        ha9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    ha9Var3.g();
                                                                    ha9Var3.E();
                                                                    ha9Var3.t();
                                                                    return;
                                                                default:
                                                                    ha9Var3.W0 = false;
                                                                    if (!ha9Var3.Z0 && ha9Var3.X0) {
                                                                        ha9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                ha9Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (ha9Var2.V0 != null) {
                                                    i3 = ha9Var2.V0.a[0];
                                                }
                                                if (ha9Var2.V0 != null) {
                                                    int i4 = ha9Var2.V0.a[1];
                                                }
                                                bm.f3(new xh7(ha9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final ha9 ha9Var3 = ha9Var;
                                                ha9Var3.n0 = RLottieNative.b(y2, ha9Var3.e, null, null);
                                                bm.f3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        ha9 ha9Var32 = ha9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                ha9Var32.Z0 = false;
                                                                if (!ha9Var32.W0 && ha9Var32.X0) {
                                                                    ha9Var32.y(true);
                                                                    return;
                                                                }
                                                                ha9Var32.g();
                                                                ha9Var32.E();
                                                                ha9Var32.t();
                                                                return;
                                                            default:
                                                                ha9Var32.W0 = false;
                                                                if (!ha9Var32.Z0 && ha9Var32.X0) {
                                                                    ha9Var32.y(true);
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
                        ws3.q(this.c6).v(this);
                    }
                    if (D0 >= 0 && D0 < o0.documents.size()) {
                        if (!z && this.S5.O3() && (hi7Var = (hi7) xi7.s1(this.c6).D3.get(C0)) != null && hi7Var.b == D0) {
                            ha9Var.O(hi7Var.a, this.Eb);
                        }
                        TLRPC.Document document2 = o0.documents.get(Math.max(D0, 0));
                        hf4.H(this.c6);
                        File L2 = hf4.L(document2, null, true, true);
                        if (ha9Var.V0 == null && !ha9Var.W0) {
                            final String y22 = bm.y2(L2, 0);
                            if (TextUtils.isEmpty(y22)) {
                                ws3.q(this.c6).a(hf4.s(null, document2), this.S5, this);
                                hf4.H(this.c6).Z(document2, o0, 1, 1);
                                this.S5.n1 = false;
                            } else {
                                if (z && ha9Var.R == null && ha9Var.S == null && ha9Var.Q == null) {
                                    ha9Var.K = (byte) 2;
                                    ha9Var.Y0 = true;
                                }
                                ha9Var.W0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final ha9 ha9Var2 = ha9Var;
                                                String str = y22;
                                                if (ha9Var2.X0) {
                                                    bm.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            ha9 ha9Var32 = ha9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    ha9Var32.Z0 = false;
                                                                    if (!ha9Var32.W0 && ha9Var32.X0) {
                                                                        ha9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    ha9Var32.g();
                                                                    ha9Var32.E();
                                                                    ha9Var32.t();
                                                                    return;
                                                                default:
                                                                    ha9Var32.W0 = false;
                                                                    if (!ha9Var32.Z0 && ha9Var32.X0) {
                                                                        ha9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                ha9Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (ha9Var2.V0 != null) {
                                                    i3 = ha9Var2.V0.a[0];
                                                }
                                                if (ha9Var2.V0 != null) {
                                                    int i4 = ha9Var2.V0.a[1];
                                                }
                                                bm.f3(new xh7(ha9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final ha9 ha9Var3 = ha9Var;
                                                ha9Var3.n0 = RLottieNative.b(y22, ha9Var3.e, null, null);
                                                bm.f3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        ha9 ha9Var32 = ha9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                ha9Var32.Z0 = false;
                                                                if (!ha9Var32.W0 && ha9Var32.X0) {
                                                                    ha9Var32.y(true);
                                                                    return;
                                                                }
                                                                ha9Var32.g();
                                                                ha9Var32.E();
                                                                ha9Var32.t();
                                                                return;
                                                            default:
                                                                ha9Var32.W0 = false;
                                                                if (!ha9Var32.Z0 && ha9Var32.X0) {
                                                                    ha9Var32.y(true);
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
                        ws3.q(this.c6).v(this);
                        this.S5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void n0(Bitmap bitmap, boolean z) {
        boolean L4 = pa7.L4(this.S5.k);
        hm hmVar = this.T0;
        if (L4) {
            if (MediaController.z().H(this.S5)) {
                hmVar.u0 = false;
                hmVar.x0();
                return;
            }
            hmVar.u0 = true;
            hmVar.w0(false);
            return;
        }
        if (z) {
            pa7 pa7Var = MediaController.z().v0;
            if (pa7Var != null && pa7Var.h4()) {
                z = false;
            } else {
                z = true;
            }
        }
        hmVar.u0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            hmVar.Z = null;
            hmVar.b0 = null;
            hmVar.c0 = null;
            hmVar.d0 = null;
            hmVar.a1.setShader(null);
            hmVar.u0(bitmapDrawable);
            hmVar.n1 = true;
            hmVar.i1 = 0.0f;
            hmVar.y0(hmVar.n0);
        }
        if (z) {
            hmVar.w0(false);
        } else {
            hmVar.x0();
        }
    }

    public final void n1(Canvas canvas, int i) {
        int i2;
        na7 na7Var;
        pa7 pa7Var;
        pd2 pd2Var = this.hb;
        int i3 = 0;
        if (pd2Var != null) {
            if (!pd2Var.n1(this, 1)) {
                this.C4 = null;
                ArrayList arrayList = this.B4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.B4.size(); i4++) {
                        sd2 sd2Var = (sd2) this.B4.get(i4);
                        if (!sd2Var.a.d()) {
                            sd2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle Z = this.hb.Z(this);
                if (Z != this.C4) {
                    this.C4 = Z;
                    qg6 qg6Var = this.A4;
                    if (qg6Var != null) {
                        qg6Var.a();
                        this.A4 = null;
                    }
                    qg6 qg6Var2 = new qg6();
                    this.A4 = qg6Var2;
                    qg6Var2.D = true;
                    yb6 yb6Var = new yb6(true);
                    this.A4.l(yb6Var);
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
                    if (this.C4 != null && !G1(obj, yb6Var, this.o2, -2) && (((na7Var = this.o3) == null || !H1(obj, yb6Var, na7Var.f)) && (pa7Var = this.S5) != null)) {
                        H1(obj, yb6Var, pa7Var.B2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.B4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            pa7 pa7Var2 = this.S5;
            if (pa7Var2 != null && pa7Var2.P3()) {
                i2 = nwb.Dc;
            } else {
                i2 = nwb.Ce;
            }
            int w0 = nwb.w0(i2, this.fc);
            while (i3 < this.B4.size()) {
                sd2 sd2Var2 = (sd2) this.B4.get(i3);
                if (sd2Var2.b == i) {
                    qg6 qg6Var3 = sd2Var2.a;
                    qg6Var3.g(nwb.r1(0.85f, w0), nwb.r1(2.0f, w0), nwb.r1(3.5f, w0), nwb.r1(6.0f, w0));
                    qg6Var3.draw(canvas);
                    invalidate();
                    if (qg6Var3.c()) {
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
        na7 na7Var = this.o3;
        if (na7Var != null && (arrayList = na7Var.f) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((ma7) obj).y.isEmpty()) {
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
                if (!((ma7) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void n3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            uo7 uo7Var = this.Oc;
            ce2 ce2Var = this.xb;
            if (uo7Var != null && uo7Var.h) {
                this.Wc = 0.0f;
            } else {
                float f = i2 + i4 + ce2Var.j0;
                this.Wc = f - ((int) f);
            }
            drawable.setBounds((int) (i + ce2Var.h0), (int) (i2 + ce2Var.k0), (int) (i + i3 + ce2Var.i0), (int) (i2 + i4 + ce2Var.j0));
            if (drawable == this.N6) {
                this.K8.set(drawable.getBounds());
            }
        }
    }

    @Override
    public final void o() {
        invalidate();
    }

    public final void o1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.o1(android.graphics.Canvas):void");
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
            ma7 ma7Var = (ma7) arrayList.get(i4);
            if (i >= ma7Var.n && i < ma7Var.r) {
                this.z0 = i4;
                g3();
                try {
                    yb6 a3 = a3();
                    a3.c = true;
                    a3.d(ma7Var.e, i, 0.0f);
                    ma7Var.e.getSelectionPath(i, i2, a3);
                    a3.a();
                    float f = ma7Var.w + ma7Var.h;
                    if (i2 >= ma7Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            ma7 ma7Var2 = (ma7) arrayList.get(i5);
                            int i6 = ma7Var2.r - ma7Var2.n;
                            yb6 a32 = a3();
                            a32.c = true;
                            float f2 = f + ma7Var2.f;
                            a32.d(ma7Var2.e, 0, f2);
                            f = f2 + ma7Var2.w + ma7Var2.h;
                            ma7Var2.e.getSelectionPath(0, i2 - ma7Var2.n, a32);
                            a32.a();
                            if (i2 < (ma7Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.A0) {
                        this.A6 = true;
                        this.B6 = 2500;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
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
        vd2 vd2Var;
        float f;
        Integer num;
        float f2;
        np8 np8Var;
        np8 np8Var2;
        qd0 qd0Var;
        super.onAttachedToWindow();
        t7d t7dVar = this.Lc;
        if (t7dVar != null) {
            t7dVar.a();
            this.Lc = null;
        }
        t7d t7dVar2 = new t7d(dv7.f(this.c6), this);
        t7dVar2.b(dv7.G0);
        t7dVar2.c(dv7.o1);
        t7dVar2.c(dv7.n1);
        t7dVar2.c(dv7.n4);
        t7dVar2.c(dv7.Z2);
        this.Lc = t7dVar2;
        pa7 pa7Var = this.S5;
        if (pa7Var != null) {
            pa7Var.k1 = false;
            bt9 bt9Var = pa7Var.y2;
            if (bt9Var != null) {
                bt9Var.b(this);
            }
        }
        bt9 bt9Var2 = this.xb.M0;
        if (bt9Var2 != null) {
            bt9Var2.b(this);
        }
        ae2 ae2Var = this.k3;
        if (ae2Var != null && (qd0Var = ae2Var.b) != null) {
            qd0Var.e();
        }
        be2 be2Var = this.w2;
        if (be2Var != null && (np8Var2 = be2Var.m) != null) {
            np8Var2.a();
        }
        be2 be2Var2 = this.w2;
        if (be2Var2 != null && (np8Var = be2Var2.n) != null) {
            np8Var.a();
        }
        ArrayList arrayList = this.S4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ud2) obj).a();
        }
        pa7 pa7Var2 = this.T5;
        if (pa7Var2 != null) {
            pa7Var2.k1 = false;
            vd2Var = this;
            vd2Var.v3(pa7Var2, this.U5, this.W5, this.V5, this.X5, this.Y5);
            vd2Var.T5 = null;
            vd2Var.U5 = null;
        } else {
            vd2Var = this;
        }
        CheckBoxBase checkBoxBase = vd2Var.l1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = vd2Var.k1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        q6c q6cVar = vd2Var.e0;
        if (q6cVar != null) {
            q6cVar.a();
        }
        CheckBoxBase checkBoxBase3 = vd2Var.R7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (vd2Var.h7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = vd2Var.h7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        vd2Var.N0 = true;
        float f3 = 0.0f;
        vd2Var.yd = 0.0f;
        vd2Var.xd = 0.0f;
        vd2Var.q1 = 0;
        vd2Var.b4();
        ImageReceiver imageReceiver = vd2Var.C7;
        imageReceiver.p0((View) vd2Var.getParent());
        imageReceiver.I();
        qd2 qd2Var = vd2Var.vc;
        if (qd2Var != null) {
            qd2Var.b.I();
        }
        qd2 qd2Var2 = vd2Var.wc;
        if (qd2Var2 != null) {
            qd2Var2.b.I();
        }
        vd2Var.N();
        pa7 pa7Var3 = vd2Var.S5;
        if (pa7Var3 != null) {
            vd2Var.setAvatar(pa7Var3);
        }
        byte b = vd2Var.L1;
        if (b == 4 && vd2Var.J5) {
            boolean H = MediaController.z().H(vd2Var.S5);
            vd2Var.E1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            vd2Var.G1 = f2;
            vd2Var.F1 = (byte) 0;
        } else {
            vd2Var.E1 = false;
            vd2Var.G1 = 0.0f;
            if ((b == 4 || b == 2) && vd2Var.A1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            vd2Var.D1 = f;
        }
        if (vd2Var.getDelegate() != null && vd2Var.getDelegate().m2() != null) {
            qub m2 = vd2Var.getDelegate().m2();
            m2.getClass();
            if (vd2Var.getMessageObject() != null && vd2Var.getMessageObject().f1() == m2.w) {
                m2.W = vd2Var;
            }
        }
        if (vd2Var.L1 == 5) {
            boolean H2 = MediaController.z().H(vd2Var.S5);
            ed2 E1 = vd2Var.E1();
            if (H2) {
                f3 = 1.0f;
            }
            E1.h = f3;
        }
        cd9 cd9Var = vd2Var.N;
        ArrayList arrayList2 = cd9Var.s;
        cd9Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((zc9) arrayList2.get(i3)).a();
        }
        o54 o54Var = vd2Var.Cb;
        if (o54Var != null) {
            o54Var.a();
        }
        ti5 ti5Var = vd2Var.Z5;
        if (ti5Var != null) {
            ArrayList arrayList3 = ti5Var.c;
            if (!ti5Var.C) {
                ti5Var.C = true;
                vxa vxaVar = ti5Var.l;
                if (vxaVar != null) {
                    vxaVar.b(ti5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    si5 si5Var = (si5) arrayList3.get(i4);
                    if (!si5Var.O) {
                        si5Var.O = true;
                        si5Var.f.I();
                    }
                }
            }
        }
        vd2Var.S3();
        pa7 pa7Var4 = vd2Var.S5;
        if (pa7Var4 != null && pa7Var4.D == 20 && vd2Var.ma != null) {
            vd2Var.invalidate();
        }
        om omVar = vd2Var.Fa;
        if (omVar != null) {
            omVar.a();
        }
        om omVar2 = vd2Var.Ga;
        if (omVar2 != null) {
            omVar2.a();
        }
        vxa vxaVar2 = vd2Var.fa;
        if (vxaVar2 != null) {
            if (vxaVar2.i) {
                vxa W2 = vd2Var.W2();
                vd2Var.fa = W2;
                Integer num2 = vd2Var.ga;
                if (num2 != null) {
                    W2.k.put(vd2Var, num2);
                }
            } else {
                vxaVar2.a(vd2Var);
            }
        } else {
            pa7 pa7Var5 = vd2Var.S5;
            if (pa7Var5 != null && pa7Var5.u2()) {
                vxa W22 = vd2Var.W2();
                vd2Var.fa = W22;
                if (W22 != null && (num = vd2Var.ga) != null) {
                    W22.k.put(vd2Var, num);
                }
            }
        }
        yk1 yk1Var = vd2Var.s;
        if (yk1Var != null) {
            ArrayList arrayList4 = yk1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((xk1) arrayList4.get(i5)).a();
            }
        }
        dcb dcbVar = vd2Var.e1;
        if (dcbVar != null) {
            for (int i6 = 0; i6 < dcbVar.b; i6++) {
                dcbVar.c[i6].b(vd2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        zd2 zd2Var;
        qd0 qd0Var;
        i03 i03Var;
        np8 np8Var;
        np8 np8Var2;
        super.onDetachedFromWindow();
        t7d t7dVar = this.Lc;
        if (t7dVar != null) {
            t7dVar.a();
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
        be2 be2Var = this.w2;
        if (be2Var != null && (np8Var2 = be2Var.m) != null) {
            np8Var2.b.K();
            np8Var2.y.f();
        }
        be2 be2Var2 = this.w2;
        if (be2Var2 != null && (np8Var = be2Var2.n) != null) {
            np8Var.b.K();
            np8Var.y.f();
        }
        be2 be2Var3 = this.w2;
        if (be2Var3 != null && (i03Var = be2Var3.j) != null) {
            i03Var.b();
            this.w2.j = null;
        }
        bt9 bt9Var = this.S5.y2;
        if (bt9Var != null) {
            bt9Var.f(this);
        }
        ce2 ce2Var = this.xb;
        bt9 bt9Var2 = ce2Var.M0;
        if (bt9Var2 != null) {
            bt9Var2.f(this);
        }
        ArrayList arrayList = this.S4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ud2) obj).b();
        }
        ae2 ae2Var = this.k3;
        if (ae2Var != null && (qd0Var = ae2Var.b) != null) {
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
        ti5 ti5Var = this.Z5;
        if (ti5Var != null) {
            ti5Var.f();
        }
        this.C7.K();
        qd2 qd2Var = this.vc;
        if (qd2Var != null) {
            qd2Var.b.K();
        }
        qd2 qd2Var2 = this.wc;
        if (qd2Var2 != null) {
            qd2Var2.b.K();
        }
        q6c q6cVar = this.e0;
        if (q6cVar != null) {
            q6cVar.b();
        }
        N();
        if (this.I3 && (zd2Var = this.s0) != null && zd2Var.d != null && zd2Var.e != null) {
            vs5 z = vs5.z();
            String str = this.s0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.I3 = false;
        }
        dcb dcbVar = this.e1;
        if (dcbVar != null) {
            dcbVar.a(this);
        }
        ws3.q(this.c6).v(this);
        if (getDelegate() != null && getDelegate().m2() != null) {
            qub m2 = getDelegate().m2();
            m2.getClass();
            if (getMessageObject() != null && getMessageObject().f1() == m2.w) {
                m2.W = null;
            }
        }
        ce2Var.w0 = false;
        if (MediaController.z().H(this.S5)) {
            w50 w50Var = nwb.d5;
            if (w50Var == null) {
                w50Var = new w50();
                nwb.d5 = w50Var;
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
        o54 o54Var = this.Cb;
        if (o54Var != null) {
            o54Var.g();
        }
        om omVar = this.Fa;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = this.Ga;
        if (omVar2 != null) {
            omVar2.b();
        }
        vxa vxaVar = this.fa;
        if (vxaVar != null) {
            vxaVar.b(this);
        }
        yk1 yk1Var = this.s;
        if (yk1Var != null) {
            ArrayList arrayList2 = yk1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                xk1 xk1Var = (xk1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = xk1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].K();
                        i4++;
                    }
                }
            }
        }
        hj2.d().g(this.Qc);
    }

    @Override
    public void onDraw(Canvas canvas) {
        c1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        iu9 d4 = d4();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        vd2 vd2Var;
        int i3;
        pa7 pa7Var = this.S5;
        boolean z = true;
        if (pa7Var != null && (pa7Var.I() || this.X3 != bm.q.y)) {
            this.B0 = true;
            pa7 pa7Var2 = this.S5;
            this.S5 = null;
            vd2Var = this;
            vd2Var.w3(pa7Var2, this.K, this.F, this.E, this.G, false);
            vd2Var.B0 = false;
        } else {
            vd2Var = this;
        }
        vd2Var.Z3();
        int i4 = vd2Var.V + vd2Var.f0 + vd2Var.h0 + vd2Var.u0 + vd2Var.w0 + vd2Var.d0;
        tw1 draftMessageMeasureController = vd2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null && draftMessageMeasureController.a(vd2Var.S5)) {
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
        vd2Var.Tc = Math.max(0, i3 - i4);
        vd2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.M6) {
            pa7 pa7Var = this.S5;
            if (pa7Var != null && (charSequence2 = pa7Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.S5.v);
                return;
            }
            pa7 pa7Var2 = this.S5;
            if (pa7Var2 != null && (charSequence = pa7Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.S5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean p() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.p():boolean");
    }

    public final int p0(pa7 pa7Var, ka7 ka7Var, boolean z) {
        ka7 ka7Var2 = ka7Var;
        hm hmVar = this.T0;
        hmVar.p0 = true;
        ImageReceiver imageReceiver = this.C7;
        imageReceiver.p0 = true;
        ImageReceiver imageReceiver2 = this.V7;
        imageReceiver2.p0 = true;
        ImageReceiver imageReceiver3 = this.H7;
        imageReceiver3.p0 = true;
        int i = 0;
        if (ka7Var2 != null) {
            ArrayList arrayList = ka7Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != ka7Var2.f.size()) {
                    ka7Var2.a();
                }
                this.vd = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    pa7 pa7Var2 = (pa7) arrayList.get(i);
                    ha7 d = ka7Var2.d(pa7Var2);
                    if (d != null && (d.l & 1) != 0) {
                        v3(pa7Var2, ka7Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.r3)) {
                            Q3();
                            this.vd = (int) (i2 + this.v3);
                            this.wd = this.o3;
                        }
                        i2 = this.u0 + this.w0 + i2;
                    }
                    i++;
                    ka7Var2 = ka7Var;
                }
                return i2;
            }
        }
        v3(pa7Var, ka7Var, false, false, false, false);
        hmVar.p0 = false;
        imageReceiver.p0 = false;
        imageReceiver2.p0 = false;
        imageReceiver3.p0 = false;
        Q3();
        return this.u0 + this.w0;
    }

    public void p1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Nb;
        float f2 = 1.0f;
        cd9 cd9Var = this.N;
        if (z2) {
            cd9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.X4 && l2()) {
            if (cd9Var.a > 0.0f) {
                x();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (cd9Var.a > 0.0f ? 1 : (cd9Var.a == 0.0f ? 0 : -1));
            ce2 ce2Var = this.xb;
            if (i <= 0 && ce2Var.x0 && this.L == null && !this.Nb) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + ce2Var.j0);
                cd9Var.A = 0.0f;
                cd9Var.B = false;
                if (ce2Var.h) {
                    f2 = ce2Var.L1;
                }
                cd9Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                cd9Var.A = 0.0f;
                cd9Var.B = false;
                if (ce2Var.h) {
                    f2 = ce2Var.L1;
                }
                cd9Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final void p3(byte[] bArr) {
        pa7 pa7Var = this.T5;
        if (pa7Var == null) {
            pa7Var = this.S5;
        }
        if (pa7Var == null) {
            this.q3 = null;
            return;
        }
        t99 t99Var = this.q3;
        if (t99Var == null || !t99Var.f || !Arrays.equals(t99Var.g, bArr)) {
            this.q3 = new t99(this, pa7Var.f1(), bArr);
        }
        this.A0 = true;
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        vd2 vd2Var;
        ArrayList arrayList;
        pd2 pd2Var = this.hb;
        int i2 = 0;
        if (pd2Var != null && pd2Var.j2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                D0(false);
                return true;
            } else if (this.S5.D == 16) {
                this.hb.b2(this, this.U3, this.V3);
                return true;
            } else {
                C0();
                return true;
            }
        }
        if (i == 2131296267) {
            E0();
        } else if (i == 2131296264) {
            pd2 pd2Var2 = this.hb;
            if (pd2Var2 != null) {
                if (this.S5.D == 16) {
                    pd2Var2.u(this, 0.0f, 0.0f);
                } else {
                    pd2Var2.b2(this, this.U3, this.V3);
                }
            }
        } else {
            if (i == 2131296265) {
                pd2 pd2Var3 = this.hb;
                if (pd2Var3 != null) {
                    TLRPC.Chat chat = this.Ja;
                    if (chat != null) {
                        vd2Var = this;
                        pd2Var3.U1(vd2Var, chat, this.S5.k.fwd_from.channel_post, this.g1, this.h1, false);
                    } else {
                        vd2Var = this;
                        TLRPC.User user = vd2Var.Ha;
                        if (user != null) {
                            pd2Var3.V(vd2Var, user, vd2Var.g1, vd2Var.h1);
                        } else if (vd2Var.Ka != null) {
                            pd2Var3.O0(vd2Var);
                        }
                    }
                }
            } else {
                vd2Var = this;
                if (i == 2131296270) {
                    pd2 pd2Var4 = vd2Var.hb;
                    if (pd2Var4 != null) {
                        pd2Var4.F(vd2Var);
                    }
                } else if (i == 2131296263 && vd2Var.hb != null && (arrayList = vd2Var.S5.B2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        ma7 ma7Var = (ma7) obj;
                        if (ma7Var.O) {
                            vd2Var.hb.p1(ma7Var);
                            break;
                        }
                    }
                }
            }
            if ((!pa7.R4(vd2Var.S5.k) || vd2Var.S5.h4() || (vd2Var.S5.J3() && MediaController.z().H(vd2Var.S5))) && vd2Var.H4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        vd2Var = this;
        if (!pa7.R4(vd2Var.S5.k)) {
        }
        return true;
    }

    public final void q0(vd2 vd2Var) {
        if (vd2Var == null) {
            return;
        }
        vd2Var.h6 = this.h6;
        vd2Var.u6 = this.u6;
        vd2Var.j6 = this.j6;
        vd2Var.k6 = this.k6;
        vd2Var.l6 = this.l6;
        vd2Var.m6 = this.m6;
        vd2Var.n6 = this.n6;
        vd2Var.o6 = this.o6;
        vd2Var.p6 = this.p6;
        vd2Var.q6 = this.q6;
        vd2Var.r6 = this.r6;
        vd2Var.s6 = this.s6;
        vd2Var.v6 = this.v6;
        vd2Var.w6 = this.w6;
        vd2Var.x6 = this.x6;
        vd2Var.Y6 = this.Y6;
        vd2Var.Z6 = this.Z6;
        vd2Var.a7 = this.a7;
        vd2Var.b7 = this.b7;
        vd2Var.c7 = this.c7;
    }

    public final boolean q1(Canvas canvas) {
        boolean z = this.Nb;
        float f = 1.0f;
        cd9 cd9Var = this.N;
        if (z) {
            cd9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.X4 || !l2()) {
            return false;
        }
        if (cd9Var.a > 0.0f) {
            x();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (cd9Var.a > 0.0f ? 1 : (cd9Var.a == 0.0f ? 0 : -1));
        ce2 ce2Var = this.xb;
        if (i <= 0 && ce2Var.x0 && this.L == null && !this.Nb) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + ce2Var.j0);
            if (ce2Var.h) {
                f = ce2Var.L1;
            }
            cd9Var.e(canvas, f);
            canvas.restore();
        } else {
            if (ce2Var.h) {
                f = ce2Var.L1;
            }
            cd9Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final void q2() {
        pd2 pd2Var = this.hb;
        if (pd2Var != null && pd2Var.f()) {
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
        pa7 pa7Var = this.T5;
        if (pa7Var == null) {
            pa7Var = this.S5;
        }
        this.A0 = false;
        ArrayList arrayList = this.z4;
        if (pa7Var != null && pa7Var.k.message != null && characterStyle != null) {
            if (this.o3 != null && !TextUtils.isEmpty(pa7Var.z)) {
                CharSequence charSequence = pa7Var.z;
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
                            ma7 ma7Var = (ma7) this.o3.f.get(i6);
                            if (i4 >= ma7Var.n && i4 < ma7Var.r) {
                                this.z0 = i6;
                                this.A0 = false;
                                g3();
                                try {
                                    yb6 a3 = a3();
                                    a3.d(ma7Var.e, i4, 0.0f);
                                    ma7Var.e.getSelectionPath(i4, i3, a3);
                                    if (i3 >= ma7Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.o3.f.size(); i7++) {
                                            ma7 ma7Var2 = (ma7) this.o3.f.get(i7);
                                            int i8 = ma7Var2.r - ma7Var2.n;
                                            yb6 a32 = a3();
                                            a32.d(ma7Var2.e, 0, ma7Var2.w);
                                            ma7Var2.e.getSelectionPath(0, i3 - ma7Var2.n, a32);
                                            if (i3 < (ma7Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    mf4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = pa7Var.v;
            if ((charSequence2 instanceof Spanned) && pa7Var.B2 != null) {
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
                    for (int i10 = 0; i10 < pa7Var.B2.size(); i10++) {
                        ma7 ma7Var3 = (ma7) pa7Var.B2.get(i10);
                        if (i2 >= ma7Var3.n && i2 < ma7Var3.r) {
                            this.z0 = i10;
                            this.A0 = false;
                            g3();
                            try {
                                yb6 a33 = a3();
                                a33.d(ma7Var3.e, i2, 0.0f);
                                ma7Var3.e.getSelectionPath(i2, i, a33);
                                if (i >= ma7Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < pa7Var.B2.size(); i11++) {
                                        ma7 ma7Var4 = (ma7) pa7Var.B2.get(i11);
                                        int i12 = ma7Var4.r - ma7Var4.n;
                                        yb6 a34 = a3();
                                        a34.d(ma7Var4.e, 0, ma7Var4.w);
                                        ma7Var4.e.getSelectionPath(0, i - ma7Var4.n, a34);
                                        if (i < (ma7Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                mf4.g(e2, true);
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

    public final void r0(vd2 vd2Var) {
        vxa vxaVar;
        if (vd2Var != null && (vxaVar = vd2Var.fa) != null) {
            int i = (Integer) vxaVar.k.get(vd2Var);
            if (i == null) {
                i = 0;
            }
            this.ga = i;
            vxa vxaVar2 = this.fa;
            if (vxaVar2 != null) {
                vxaVar2.k.put(this, i);
            }
        }
    }

    public final void r1(Canvas canvas, bt9 bt9Var, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (bt9Var != null && f > 0.0f && bt9Var.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.n0, this.t0);
            bt9Var.i(canvas2, colorFilter);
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
        pa7 pa7Var = this.T5;
        if (pa7Var == null) {
            pa7Var = this.S5;
        }
        if (pa7Var == null) {
            this.q3 = null;
            return;
        }
        t99 t99Var = this.q3;
        if (t99Var == null || !t99Var.e || t99Var.c != (-i)) {
            this.q3 = new t99(this, pa7Var.f1(), i);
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

    public final void s0(vd2 vd2Var) {
        vd2Var.B3(this.Ec, this.Gc, this.Hc, this.Ic, this.Jc, this.K0, this.L0, this.sb, this.tb, this.Fc);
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
            f = bm.M(4.0f);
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
            f2 = bm.H.getInterpolation(this.Qb);
        } else {
            f2 = this.Qb;
        }
        ce2 ce2Var = this.xb;
        if (ce2Var.l2) {
            boolean z3 = this.Ob;
            float f17 = ce2Var.L1;
            if (!z3) {
                f17 = 1.0f - f17;
            }
            f = bm.M(4.0f) * f17;
        }
        float M = (bm.M(16.0f) * f2) + f;
        int i2 = (this.Qb > 0.0f ? 1 : (this.Qb == 0.0f ? 0 : -1));
        hm hmVar = this.T0;
        if (i2 > 0) {
            float f18 = hmVar.N0 / 2.0f;
            kv9 kv9Var = nwb.sm;
            if (kv9Var == null) {
                kv9Var = new kv9((byte) 1, false);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, vo2.o(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                kv9Var.b = radialGradient;
                Paint paint = new Paint();
                kv9Var.c = paint;
                kv9Var.d = new Matrix();
                paint.setShader(radialGradient);
                nwb.sm = kv9Var;
            }
            float r = hmVar.r();
            float s = hmVar.s();
            float f19 = this.Qb;
            Paint paint2 = (Paint) kv9Var.c;
            f5 = 255.0f;
            Matrix matrix = (Matrix) kv9Var.d;
            f3 = 2.0f;
            f4 = 0.10666667f;
            if (((int) r) + (((int) s) << 12) + (((int) f18) << 24) != 0) {
                matrix.reset();
                float f20 = f18 / 100.0f;
                matrix.setTranslate(r, s);
                matrix.preScale(f20, f20);
                ((RadialGradient) kv9Var.b).setLocalMatrix(matrix);
            }
            paint2.setAlpha((int) (f19 * 255.0f));
            canvas.drawCircle(r, s, f18, paint2);
        } else {
            f3 = 2.0f;
            f4 = 0.10666667f;
            f5 = 255.0f;
        }
        float O = bm.O(1.5f) + hmVar.L0 + M;
        float O2 = bm.O(1.5f) + hmVar.M0 + M;
        float w = (hmVar.w() - bm.O(1.5f)) - M;
        float x = (hmVar.x() - bm.O(1.5f)) - M;
        RectF rectF = this.e4;
        rectF.set(O, O2, w, x);
        if (this.Pb == 1.0f && (this.Q1 || getVideoTranscriptionProgress() <= 0.0f)) {
            i = -1;
        } else {
            int alpha = nwb.k2.getAlpha();
            Paint paint3 = nwb.k2;
            float f21 = this.Pb;
            if (!this.Q1) {
                f6 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f6 = 1.0f;
            }
            paint3.setAlpha((int) (f21 * f6 * alpha));
            i = alpha;
        }
        knc kncVar = this.dc;
        if (kncVar != null && kncVar.j) {
            float f22 = hmVar.L0;
            float f23 = hmVar.M0;
            kncVar.setBounds((int) f22, (int) f23, (int) (f22 + hmVar.N0), (int) (f23 + hmVar.O0));
            this.dc.draw(canvas);
        }
        int alpha2 = nwb.k2.getAlpha();
        float strokeWidth = nwb.k2.getStrokeWidth();
        if (this.Pb == 1.0f) {
            f7 = this.S5.b0;
        } else {
            f7 = this.Zb;
        }
        if (f2 > 0.0f) {
            float width = rectF.width() / f3;
            nwb.k2.setStrokeWidth((0.5f * strokeWidth * this.Qb) + strokeWidth);
            nwb.k2.setAlpha((int) (alpha2 * this.Qb * 0.3f));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, nwb.k2);
            nwb.k2.setAlpha(alpha2);
            double d = ((-360.0f) * f7) + 180.0f;
            f8 = 0.0f;
            float f24 = f2;
            double d2 = width;
            this.Ub = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
            this.Vb = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            nwb.m2.setColor(-1);
            Paint paint4 = nwb.m2;
            float min = Math.min(1.0f, f24) * f5;
            if (!this.Q1) {
                f10 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f10 = 1.0f;
            }
            paint4.setAlpha((int) (min * f10));
            canvas.drawCircle(this.Ub, this.Vb, (bm.M(3.0f) * this.Rb) + (bm.M(5.0f) * f24) + bm.M(3.0f), nwb.m2);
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
                i = nwb.k2.getAlpha();
            }
            float f27 = alpha2;
            nwb.k2.setAlpha((int) ((1.0f - this.Yb) * f27));
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, nwb.k2);
            nwb.k2.setAlpha((int) (f27 * this.Yb));
            canvas.drawArc(rectF, -90.0f, this.Xb * 360.0f, false, nwb.k2);
            i = i;
        } else {
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, nwb.k2);
        }
        if (i != -1) {
            nwb.k2.setAlpha(i);
        }
        nwb.k2.setStrokeWidth(strokeWidth);
    }

    public final boolean s2() {
        ka7 ka7Var;
        if (t2() && (ka7Var = this.K) != null && this.L != null && !ka7Var.b && !ka7Var.i) {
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
        ha7 ha7Var = this.L;
        if ((ha7Var != null && (ha7Var.c != 0 || ha7Var.a != 0)) || ((this.x && !pa7.R4(this.S5.k)) || this.S7 == null || this.T7 == null)) {
            ha7 ha7Var2 = this.L;
            if (ha7Var2 != null) {
                int i = ha7Var2.l;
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

    public void setAvatar(pa7 pa7Var) {
        if (pa7Var != null) {
            if (!this.I6 && !f2()) {
                this.Aa = null;
                return;
            }
            Drawable drawable = pa7Var.m2;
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
                imageReceiver.V(this.ya, zc0Var, null, be6.e(360928), 1, false);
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
                if (chat.signature_profiles && pa7.B0(pa7Var.k) != 1271266957) {
                    long n = gi3.n(pa7Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = pa7Var.K1;
                    if (i >= 0) {
                        TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(n));
                        zc0Var.q(X1);
                        imageReceiver.U(X1, zc0Var, null);
                        return;
                    }
                    TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-n));
                    zc0Var.p(M0);
                    imageReceiver.U(M0, zc0Var, null);
                    return;
                }
                zc0Var.p(this.za);
                imageReceiver.U(this.za, zc0Var, null);
            } else if (pa7Var.r4()) {
                TLRPC.Photo photo = pa7Var.V0;
                if (photo != null) {
                    imageReceiver.d0(ws5.i(hf4.x(photo.sizes, bm.M(50.0f), false, null, true), pa7Var.V0), "50_50", zc0Var, null, null, 0);
                }
            } else {
                this.Aa = null;
                zc0Var.j(pa7Var.a1(), null, null, null);
                imageReceiver.d0(null, null, zc0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.setBackgroundTopY(boolean):void");
    }

    public void setDelegate(pd2 pd2Var) {
        this.hb = pd2Var;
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
        e61 e61Var = this.G2;
        if (e61Var == null) {
            e61Var = new e61(this);
            this.G2 = e61Var;
        }
        this.F2 = z;
        e61Var.c(z);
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

    public void setMessageObjectInternal(defpackage.pa7 r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.setMessageObjectInternal(pa7):void");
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

    public void setResourcesProvider(iwb iwbVar) {
        this.fc = iwbVar;
        RadialProgress2 radialProgress2 = this.P0;
        if (radialProgress2 != null) {
            radialProgress2.F = iwbVar;
        }
        RadialProgress2 radialProgress22 = this.Q0;
        if (radialProgress22 != null) {
            radialProgress22.F = iwbVar;
        }
        hw9 hw9Var = this.f3;
        if (hw9Var != null) {
            hw9Var.n = iwbVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.Ad = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        bh4.a(this, z);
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
            ((wxa) arrayList.get(i)).invalidateSelf();
            i++;
        }
        na7 na7Var = this.o3;
        if (na7Var != null && na7Var.f != null) {
            for (int i2 = 0; i2 < this.o3.f.size(); i2++) {
                ma7 ma7Var = (ma7) this.o3.f.get(i2);
                for (int i3 = 0; i3 < ma7Var.y.size(); i3++) {
                    ((wxa) ma7Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            for (int i4 = 0; i4 < getMessageObject().B2.size(); i4++) {
                ma7 ma7Var2 = (ma7) getMessageObject().B2.get(i4);
                for (int i5 = 0; i5 < ma7Var2.y.size(); i5++) {
                    ((wxa) ma7Var2.y.get(i5)).invalidateSelf();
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
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0) {
            invalidate();
            q2();
        }
    }

    public final void t0() {
        if (this.m7 == null) {
            this.m7 = new ImageReceiver[3];
            this.n7 = new zc0[3];
            this.o7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.m7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.m7[i].q0(bm.M(12.0f));
                    this.n7[i] = new zc0((iwb) null);
                    this.n7[i].s(bm.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void t1(Canvas canvas, Integer num, float f, boolean z) {
        ha7 ha7Var = this.L;
        if (ha7Var != null) {
            int i = ha7Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        cd9 cd9Var = this.N;
        cd9Var.getClass();
        cd9Var.A = f;
        cd9Var.B = z;
        cd9Var.d(canvas, this.xb.L1, num);
    }

    public final boolean t2() {
        pa7 pa7Var;
        if (u2() && (pa7Var = this.S5) != null && !pa7Var.P3()) {
            return true;
        }
        return false;
    }

    public final boolean t3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.t3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final int u0(int i, pa7 pa7Var) {
        TLRPC.Document F0;
        TLRPC.WebPage webPage;
        boolean z;
        int i2;
        ed2 ed2Var;
        ed2 ed2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = pa7Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            F0 = messageMedia.document;
            this.M1 = F0;
        } else if (pa7Var.D == 0) {
            TLRPC.MessageMedia o1 = pa7.o1(pa7Var.k);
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
            F0 = pa7Var.F0();
            this.M1 = F0;
        }
        int i4 = 0;
        if (F0 != null) {
            double d = 0.0d;
            if (pa7.Q4(F0)) {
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
                Typeface typeface = bm.a;
                nwb.N2.measureText("00:00");
                this.X6 = i3 - bm.M(18.0f);
                X2(pa7Var);
                int M = bm.M(174.0f) + this.P9;
                if (!this.Q1) {
                    this.d7 = Math.min(i3, M + ((int) Math.ceil(nwb.N2.measureText(bm.h0((int) d, true, false)))));
                }
                this.G4.m = pa7Var;
                return 0;
            } else if (pa7.K4(this.M1)) {
                this.L1 = (byte) 4;
                if (!pa7Var.n5()) {
                    U3();
                    String j0 = bm.j0(this.M1.size, false, false);
                    this.h3 = (int) Math.ceil(nwb.C2.measureText(j0));
                    this.g3 = new StaticLayout(j0, nwb.C2, this.h3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (pa7.K3(this.M1)) {
                E1();
                this.L1 = (byte) 5;
                int M2 = i3 - bm.M(92.0f);
                if (M2 < 0) {
                    M2 = bm.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(pa7Var.z1(true).replace('\n', ' '), nwb.O2, i6 - bm.M(12.0f), truncateAt);
                ed2 ed2Var3 = this.M4;
                TextPaint textPaint = nwb.O2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                ed2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.M4.d.getLineCount() > 0) {
                    this.M4.e = -((int) Math.ceil(ed2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.M4.d.getLineWidth(0);
                    if (bm.M(104.0f) + lineWidth > this.d7) {
                        this.d7 = bm.M(104.0f) + lineWidth;
                    }
                }
                this.M4.f = new StaticLayout(TextUtils.ellipsize(pa7Var.x1(true).replace('\n', ' '), nwb.P2, i6, truncateAt), nwb.P2, i6, alignment, 1.0f, 0.0f, false);
                if (this.M4.f.getLineCount() > 0) {
                    this.M4.g = -((int) Math.ceil(ed2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.M4.f.getLineWidth(0);
                    if (bm.M(104.0f) + lineWidth2 > this.d7) {
                        this.d7 = bm.M(104.0f) + lineWidth2;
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
                int ceil = (int) Math.ceil(nwb.N2.measureText(bm.l0(i7, i7)));
                this.X6 = this.d7 - bm.M(28.0f);
                return ceil;
            } else if (pa7.t3(this.M1, pa7Var.A2())) {
                this.L1 = (byte) 2;
                if (!pa7Var.n5()) {
                    String M0 = kh6.M0(2131753956, "AttachGif");
                    this.E3 = (int) Math.ceil(nwb.C2.measureText(M0));
                    TextPaint textPaint2 = nwb.C2;
                    int i8 = this.E3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.z3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = bm.j0(this.M1.size, false, false);
                    this.h3 = (int) Math.ceil(nwb.C2.measureText(j02));
                    this.g3 = new StaticLayout(j02, nwb.C2, this.h3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.M1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.M1.mime_type.toLowerCase().startsWith("video/mp4"))) || pa7.X2(this.M1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.N1 = z;
                if (!z) {
                    i3 += bm.M(30.0f);
                }
                int i9 = i3;
                this.L1 = (byte) 1;
                String C = hf4.C(this.M1);
                if (C.length() == 0) {
                    C = kh6.M0(2131753960, "AttachDocument");
                }
                StaticLayout c = z8b.c(C, nwb.G2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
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
                int min = Math.min(i9 - bm.M(30.0f), (int) Math.ceil(nwb.C2.measureText("000.0 mm / ".concat(bm.j0(this.M1.size, false, false)))));
                this.E3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(bm.j0(this.M1.size, false, false) + " " + hf4.B(this.M1), nwb.C2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.E3 < 0) {
                        this.E3 = bm.M(10.0f);
                    }
                    this.z3 = new StaticLayout(ellipsize2, nwb.C2, this.E3 + bm.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                if (this.N1) {
                    this.g4 = hf4.x(pa7Var.p0, 320, false, null, false);
                    this.h4 = hf4.x(pa7Var.p0, 40, false, null, false);
                    if (this.S5.y3() || (ws3.q(this.c6).l() & 1) == 0) {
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
                        hm hmVar = this.T0;
                        hmVar.G0 = true;
                        hmVar.H0 = true;
                    }
                    this.j4 = "86_86_b";
                    this.T0.Z(ws5.f(photoSize, pa7Var.n0), "86_86", ws5.f(this.h4, pa7Var.n0), this.j4, this.i4, 0L, null, pa7Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void u1(yu1 yu1Var, Canvas canvas, int i, Integer num, float f) {
        ha7 ha7Var = this.L;
        if (ha7Var != null) {
            int i2 = ha7Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        cd9 cd9Var = this.N;
        cd9Var.getClass();
        cd9Var.A = f;
        cd9Var.f(yu1Var, canvas, i, num);
    }

    public final boolean u2() {
        pa7 pa7Var = this.S5;
        if (pa7Var != null) {
            return pa7Var.Q2();
        }
        return nwb.i1(this.fc);
    }

    public final void u3(float f, float f2, float f3, float f4) {
        hm hmVar = this.T0;
        hmVar.i0(f, f2, f3, f4);
        byte b = this.L1;
        if (b != 4 && b != 2) {
            return;
        }
        this.O3 = (int) (hmVar.L0 + bm.M(8.0f));
        int M = (int) (hmVar.M0 + bm.M(8.0f));
        this.P3 = M;
        int i = this.O3;
        int M2 = bm.M(24.0f) + this.P3;
        this.Q0.p(i, M, bm.M(24.0f) + i, M2);
        this.M3 = (int) nq1.y(hmVar.N0, bm.M(48.0f), 2.0f, f);
        int y = (int) nq1.y(hmVar.O0, bm.M(48.0f), 2.0f, hmVar.M0);
        this.N3 = y;
        int i2 = this.M3;
        int i3 = this.N3;
        this.P0.p(i2, y, bm.M(48.0f) + i2, bm.M(48.0f) + i3);
    }

    public final boolean v() {
        if (this.S5.u2() && !this.S5.O0 && this.ba == 0.0f && this.U0.n() != null) {
            return false;
        }
        return true;
    }

    public final void v1(Canvas canvas, RectF rectF, float f) {
        String str;
        x();
        if (this.W8) {
            str = "paintChatActionBackgroundSelected";
        } else {
            str = "paintChatActionBackground";
        }
        canvas.drawRoundRect(rectF, f, f, b2(str));
        if (h2()) {
            canvas.drawRoundRect(rectF, f, f, nwb.h2);
        }
    }

    public final boolean v2() {
        pa7 pa7Var;
        int i;
        if (t2() && !this.E && (i = (pa7Var = this.S5).D) != 16 && i != 27 && !pa7Var.h3() && !this.S5.r4()) {
            pa7 pa7Var2 = this.S5;
            if (pa7Var2.G != null || pa7Var2.a1() != 0 || this.S5.k.post) {
                ha7 ha7Var = this.L;
                if (ha7Var == null || (ha7Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void v3(defpackage.pa7 r116, defpackage.ka7 r117, boolean r118, boolean r119, boolean r120, boolean r121) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.v3(pa7, ka7, boolean, boolean, boolean, boolean):void");
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        pg0 pg0Var;
        lp8 lp8Var;
        xo8 xo8Var;
        qd2 qd2Var;
        qd2 qd2Var2;
        qd2 qd2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.I2;
            if (drawable != drawableArr[0] && drawable != this.A3 && drawable != drawableArr[1]) {
                yd2 yd2Var = this.X0;
                if (yd2Var != null) {
                    pg0Var = yd2Var.x;
                } else {
                    pg0Var = null;
                }
                if (drawable == pg0Var || drawable == this.X2 || drawable == this.Za || ((drawable != null && (((qd2Var = this.vc) != null && drawable == qd2Var.k) || (((qd2Var2 = this.wc) != null && drawable == qd2Var2.k) || ((qd2Var3 = this.cd) != null && drawable == qd2Var3.k)))) || ((this.N != null && (drawable instanceof ho)) || (drawable instanceof qg6)))) {
                    return true;
                }
                be2 be2Var = this.w2;
                if (be2Var == null || (xo8Var = be2Var.l) == null || (drawable != xo8Var && drawable != xo8Var.a)) {
                    ArrayList arrayList = this.S4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ud2 ud2Var = (ud2) obj;
                        if (ud2Var.w != drawable && ((lp8Var = ud2Var.x) == null || (drawable != lp8Var && drawable != lp8Var.a && drawable != lp8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.w():void");
    }

    public final void w0() {
        float f;
        float f2;
        int i;
        int measureText;
        boolean z;
        if (this.t2) {
            A0(0);
        }
        if (this.t2 && this.q2 == null) {
            this.C2 = bm.M(33.0f);
            CharSequence charSequence = this.y2;
            if (charSequence == null) {
                byte b = this.x2;
                if (b == 12) {
                    charSequence = kh6.M0(2131747474, null);
                } else if (b == 1) {
                    charSequence = kh6.M0(2131747478, null);
                } else if (b == 29) {
                    charSequence = kh6.M0(2131747475, null);
                } else if (b == 13) {
                    charSequence = kh6.M0(2131745265, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = kh6.M0(2131747452, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = kh6.M0(2131747482, null);
                } else if (b == 10) {
                    charSequence = kh6.M0(2131747479, null);
                } else if (b == 2) {
                    charSequence = kh6.M0(2131747466, null);
                } else if (b == 3) {
                    charSequence = kh6.M0(2131747453, null);
                } else if (b == 5) {
                    charSequence = kh6.M0(2131743141, null);
                } else if (b == 6) {
                    charSequence = kh6.M0(2131747480, null);
                } else if (b == 7) {
                    charSequence = kh6.M0(2131747450, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = kh6.M0(2131742952, null);
                    } else if (b == 14) {
                        charSequence = kh6.M0(2131743143, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = kh6.M0(2131752892, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = kh6.M0(2131747455, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = kh6.M0(2131743126, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = kh6.M0(2131753332, null);
                        } else if (b == 20) {
                            charSequence = kh6.M0(2131747470, null);
                        } else if (b == 21) {
                            charSequence = kh6.M0(2131754215, null);
                        } else if (b == 23) {
                            charSequence = kh6.M0(2131747451, null);
                        } else if (b == 24) {
                            charSequence = kh6.M0(2131747473, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.Jd;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.c6).getCurrentTime()) {
                                    charSequence = kh6.M0(2131747467, null);
                                    z = false;
                                } else {
                                    if (this.Jd.sold_out) {
                                        charSequence = kh6.M0(2131747468, null);
                                    } else {
                                        charSequence = kh6.M0(2131747469, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new wo2(2131231122, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = kh6.M0(2131747449, null);
                            }
                        } else if (b == 27) {
                            charSequence = kh6.M0(2131748818, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = kh6.M0(2131743142, null);
                        } else {
                            charSequence = kh6.M0(2131748931, null);
                        }
                    } else {
                        charSequence = kh6.M0(2131753602, null);
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) pa7.o1(this.S5.k).webpage;
                    if (tL_webPage != null && tL_webPage.url.contains("voicechat=")) {
                        charSequence = kh6.M0(2131742951, null);
                    } else {
                        charSequence = kh6.M0(2131742952, null);
                    }
                }
            }
            if (this.S5.r4() && this.d7 < (measureText = (int) (nwb.M2.measureText(charSequence, 0, charSequence.length()) + bm.M(75.0f)))) {
                this.d7 = measureText;
            }
            int M = this.d7 - bm.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, nwb.M2, M, TextUtils.TruncateAt.END), nwb.M2, bm.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            this.C2 = i2 - bm.M(f2);
            int M2 = bm.M(46.0f) + this.u0;
            this.u0 = M2;
            if (this.S5.D == 12) {
                this.u0 = bm.M(14.0f) + M2;
            }
            if (this.S5.r4()) {
                this.u0 = bm.M(2.0f) + this.u0;
            }
            StaticLayout staticLayout2 = this.q2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.C2 - Math.ceil(this.q2.getLineWidth(0)))) / 2;
                if (this.x2 == 0) {
                    i = bm.M(8.0f);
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

    public final void w1(Canvas canvas, boolean z) {
        float f;
        float f2;
        boolean z2;
        int i;
        float f3;
        float M;
        float f4;
        ka7 ka7Var;
        if ((!this.S8 || z) && this.T8 != 0) {
            ha7 ha7Var = this.L;
            if (ha7Var == null || (ka7Var = this.K) == null || !ka7Var.i || ha7Var.h) {
                boolean P3 = this.S5.P3();
                ce2 ce2Var = this.xb;
                if (P3) {
                    float M2 = ce2Var.j1 - bm.M(40.0f);
                    this.f9 = M2;
                    ka7 ka7Var2 = this.K;
                    if (ka7Var2 != null) {
                        this.f9 = (ka7Var2.m.e - this.yd) + M2;
                    }
                } else {
                    float M3 = bm.M(8.0f) + ce2Var.k1;
                    this.f9 = M3;
                    ka7 ka7Var3 = this.K;
                    if (ka7Var3 != null) {
                        this.f9 = (ka7Var3.m.g - this.yd) + M3;
                    }
                    if (t2()) {
                        this.f9 = Math.min(this.f9, getCompactRight() - bm.M(32.0f));
                    }
                }
                float f5 = 0.0f;
                if (this.T8 == 4) {
                    this.g9 = bm.M(6.0f);
                } else {
                    float M4 = (this.g7 + ce2Var.j0) - bm.M(41.0f);
                    this.g9 = M4;
                    pa7 pa7Var = this.S5;
                    if (pa7Var.D == 19 && pa7Var.v2 < this.Q9) {
                        M4 -= bm.M(22.0f);
                        this.g9 = M4;
                    }
                    ka7 ka7Var4 = this.K;
                    if (ka7Var4 != null) {
                        ja7 ja7Var = ka7Var4.m;
                        float f6 = M4 + ja7Var.h;
                        this.g9 = f6;
                        if (ja7Var.j) {
                            this.g9 = f6 - getTranslationY();
                        }
                    }
                    if (this.S5.P5()) {
                        cd9 cd9Var = this.N;
                        cd9Var.getClass();
                        if (this.Nb) {
                            this.g9 -= (1.0f - getVideoTranscriptionProgress()) * cd9Var.i(ce2Var.L1);
                        } else if (cd9Var.a > 0.0f) {
                            this.g9 -= cd9Var.i(ce2Var.L1);
                        }
                    }
                }
                if (this.T8 != 4) {
                    float M5 = ((this.g7 + ce2Var.j0) - bm.M(32.0f)) / 2.0f;
                    if (this.g9 < M5) {
                        this.g9 = M5;
                    }
                }
                if (this.S5.D == 19) {
                    if (this.T8 == 3 && this.p7 != null) {
                        this.g9 = bm.M(18.0f);
                    } else {
                        this.g9 = 0.0f;
                    }
                }
                if (!this.S5.P3() && this.Nb && !this.Q1) {
                    if (this.I6) {
                        M = (bm.e3(this.Z6, u2()) - bm.u) * 0.7f;
                    } else {
                        M = bm.M(50.0f);
                    }
                    if (this.Ob) {
                        f4 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f4 = 0.0f;
                    }
                    if (this.Ob) {
                        f5 = bm.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (ce2Var.l2) {
                        boolean z3 = this.Ob;
                        float f7 = ce2Var.L1;
                        if (!z3) {
                            f7 = 1.0f - f7;
                        }
                        f4 = (1.0f - getVideoTranscriptionProgress()) * f7 * M;
                        boolean z4 = this.Ob;
                        float f8 = ce2Var.L1;
                        if (!z4) {
                            f8 = 1.0f - f8;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f8 * bm.M(28.0f);
                    }
                    this.f9 -= f4;
                    this.g9 -= f5;
                    if (t2()) {
                        float compactRight = getCompactRight() - bm.M(32.0f);
                        this.f9 = bm.U1(Math.min(this.T0.w() + bm.M(8.0f), compactRight), Math.min(this.f9 + f4, compactRight), getVideoTranscriptionProgress());
                    }
                }
                this.U8 = true;
                if (this.T8 == 3) {
                    if (!this.x || pa7.R4(this.S5.k)) {
                        T0(canvas, 1.0f);
                        return;
                    }
                    return;
                }
                float f9 = this.f9;
                float f10 = this.g9;
                float M6 = bm.M(32.0f) + f9;
                float f11 = this.g9;
                if (this.V8 == 5) {
                    f = 64.0f;
                } else {
                    f = 32.0f;
                }
                RectF rectF = this.e4;
                rectF.set(f9, f10, M6, f11 + bm.M(f));
                if (rectF.right >= getMeasuredWidth()) {
                    this.U8 = false;
                    return;
                }
                int i2 = (int) ((1.0f - this.y.e) * 255.0f);
                if (i2 != 255) {
                    float f12 = this.f9;
                    f2 = 32.0f;
                    z2 = false;
                    i = canvas.saveLayerAlpha(f12, this.g9, bm.M(32.0f) + f12, this.g9 + bm.M(64.0f), i2);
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
                        float M7 = bm.M(16.0f);
                        fArr[3] = M7;
                        fArr[2] = M7;
                        fArr[1] = M7;
                        fArr[z5 ? 1 : 0] = M7;
                    } else {
                        f3 = 2.0f;
                    }
                    if (this.e9 == null) {
                        this.e9 = r3;
                        float M8 = bm.M(16.0f);
                        float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                    }
                    RectF rectF2 = bm.P;
                    float f13 = this.f9;
                    rectF2.set(f13, this.g9, bm.M(f2) + f13, this.g9 + bm.M(f2));
                    Path path3 = this.b9;
                    float[] fArr3 = this.d9;
                    Path.Direction direction = Path.Direction.CW;
                    path3.addRoundRect(rectF2, fArr3, direction);
                    rectF2.set(this.f9, this.g9 + bm.M(f2), this.f9 + bm.M(f2), this.g9 + bm.M(64.0f));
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
                    float M9 = bm.M(16.0f);
                    float M10 = bm.M(16.0f);
                    if (this.W8) {
                        str = "paintChatActionBackgroundSelected";
                    }
                    canvas.drawRoundRect(rectF, M9, M10, b2(str));
                }
                if (h2()) {
                    canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), nwb.h2);
                }
                byte b2 = this.T8;
                if (b2 == 2) {
                    Drawable a2 = a2("drawableGoIcon");
                    rg0.s(a2, (this.f9 + bm.M(16.0f)) - (a2.getIntrinsicWidth() / f3), (this.g9 + bm.M(16.0f)) - (a2.getIntrinsicHeight() / f3));
                    a2.draw(canvas);
                } else {
                    float f14 = this.f9;
                    if (b2 == 4) {
                        int M11 = (int) (f14 + bm.M(16.0f));
                        int M12 = (int) (this.g9 + bm.M(16.0f));
                        Drawable a22 = a2("drawableCloseIcon");
                        int intrinsicWidth = a22.getIntrinsicWidth() / 2;
                        int intrinsicHeight = a22.getIntrinsicHeight() / 2;
                        a22.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                        rg0.s(a22, this.f9 + bm.M(4.0f), this.g9 + bm.M(4.0f));
                        canvas.save();
                        canvas.scale(0.65f, 0.65f, a22.getBounds().centerX(), a22.getBounds().centerY());
                        a22.draw(canvas);
                        canvas.restore();
                        if (this.V8 == 5) {
                            Drawable a23 = a2("drawableMoreIcon");
                            int intrinsicWidth2 = a23.getIntrinsicWidth() / 2;
                            int intrinsicHeight2 = a23.getIntrinsicHeight() / 2;
                            a23.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                            rg0.s(a23, this.f9 + bm.M(4.0f), this.g9 + bm.M(34.0f));
                            a23.draw(canvas);
                        }
                    } else {
                        int M13 = (int) (f14 + bm.M(16.0f));
                        int M14 = (int) (this.g9 + bm.M(16.0f));
                        Drawable a24 = a2("drawableShareIcon");
                        int intrinsicWidth3 = a24.getIntrinsicWidth() / 2;
                        int intrinsicHeight3 = a24.getIntrinsicHeight() / 2;
                        a24.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                        rg0.s(a24, this.f9 + bm.M(4.0f), this.g9 + bm.M(4.0f));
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

    public void w3(pa7 pa7Var, ka7 ka7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.N0) {
            v3(pa7Var, ka7Var, z, z2, z3, z4);
            return;
        }
        this.T5 = pa7Var;
        this.U5 = ka7Var;
        this.W5 = z;
        this.V5 = z2;
        this.X5 = z3;
        this.Y5 = z4;
    }

    public final void x() {
        y(getX(), this.qb, getMeasuredWidth(), this.rb);
    }

    public final void x0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.x0(long, long):void");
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
        this.id.setColor(nwb.r1(f * 0.2f, i));
        this.id.setPathEffect(yb6.c());
        canvas.drawPath(path, this.id);
        canvas.restore();
    }

    public final boolean x2(pa7 pa7Var) {
        int i = pa7.o1(this.S5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.c6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - pa7Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - pa7Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public final void x3(int i) {
        this.h = i;
    }

    public final void y(float f, float f2, int i, int i2) {
        iwb iwbVar = this.fc;
        int i3 = this.V;
        if (iwbVar != null) {
            iwbVar.c(f, f2 + i3 + this.f0 + this.h0, i, i2);
        } else {
            nwb.q(f, f2 + i3 + this.f0 + this.h0, i, i2);
        }
    }

    public final void y0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = vs5.z().t(hf4.C(document));
        if (t != null) {
            x0(t[0], t[1]);
        } else {
            x0(this.S5.H0, document.size);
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
        Drawable a2;
        Drawable drawable;
        int w0;
        float f8;
        pa7 pa7Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.L1 != 7 || ((pa7Var = this.S5) != null && pa7Var.g4())) {
            photoBottom = getPhotoBottom() + this.v0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.N.i(this.xb.L1) + bm.M(this.J ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - bm.M(8.5f);
        pa7 pa7Var2 = this.S5;
        float M4 = (pa7Var2 == null || !pa7Var2.N2()) ? 0.0f : bm.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            go7 go7Var = nwb.E3;
            if (G3()) {
                if (this.S5.Q5()) {
                    f5 = 1.0f;
                    w0 = nwb.w0(nwb.Zc, this.fc);
                    int i2 = this.f7;
                    f8 = z5 ? 24.0f : 22.0f;
                    go7Var.getClass();
                    f7 = 4.0f;
                    rg0.s(go7Var, ((i2 - bm.M(f8)) - bm.M(12.0f)) + M4, (M3 - bm.M(12.0f)) + f2);
                    go7Var.setAlpha((int) (this.m4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    w0 = nwb.w0(nwb.kd, this.fc);
                    int i3 = this.f7;
                    f8 = z5 ? 24.0f : 22.0f;
                    go7Var.getClass();
                    rg0.s(go7Var, ((i3 - bm.M(f8)) - bm.M(12.0f)) + M4, (M3 - bm.M(12.0f)) + f2);
                    go7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                w0 = nwb.w0(nwb.Eb, this.fc);
                go7Var.getClass();
                f6 = 18.5f;
                rg0.s(go7Var, (this.f7 - bm.M(18.5f)) - bm.M(12.0f), ((f3 - bm.M(8.5f)) - bm.M(12.0f)) + f2);
                go7Var.setAlpha((int) (f10 * 255.0f));
            }
            go7Var.a(w0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, go7Var.getBounds().centerX(), go7Var.getBounds().centerY());
            }
            go7Var.draw(canvas);
            go7Var.setAlpha(255);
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
                            canvas.translate(bm.M(4.8f) * (f5 - f4), 0.0f);
                        }
                        rg0.s(drawable, ((this.f7 - bm.M(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        rg0.s(drawable, ((this.f7 - bm.M(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.m4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * bm.M(4.8f), 0.0f);
                        }
                        rg0.s(nwb.F3, (this.f7 - bm.M(z5 ? 28.3f : 26.3f)) - nwb.F3.getIntrinsicWidth(), (M3 - nwb.F3.getIntrinsicHeight()) + f2);
                    } else {
                        rg0.s(nwb.F3, (this.f7 - bm.M(z5 ? 23.5f : 21.5f)) - nwb.F3.getIntrinsicWidth(), (M3 - nwb.F3.getIntrinsicHeight()) + f2);
                    }
                    nwb.F3.setAlpha((int) (this.m4 * 255.0f * f10));
                    drawable = nwb.F3;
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
                        canvas.translate((f5 - f4) * bm.M(f7), 0.0f);
                    }
                    a2 = a2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    rg0.s(a2, ((this.f7 - bm.M(22.5f)) - a2.getIntrinsicWidth()) + M4, ((f3 - bm.M((this.F || this.E) ? 9.0f : 8.0f)) - a2.getIntrinsicHeight()) + f2);
                } else {
                    a2 = a2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    rg0.s(a2, ((this.f7 - bm.M(f6)) - a2.getIntrinsicWidth()) + M4, ((f3 - bm.M((this.F || this.E) ? 9.0f : 8.0f)) - a2.getIntrinsicHeight()) + f2);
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
                Drawable a22 = this.S5.Q5() ? a2("drawableMsgStickerHalfCheck") : nwb.G3;
                rg0.s(a22, ((this.f7 - bm.M(z5 ? 23.5f : 21.5f)) - a22.getIntrinsicWidth()) + M4, (M3 - a22.getIntrinsicHeight()) + f2);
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
                rg0.s(a23, (this.f7 - bm.M(18.0f)) - a23.getIntrinsicWidth(), ((f3 - bm.M((this.F || this.E) ? 9.0f : 8.0f)) - a23.getIntrinsicHeight()) + f2);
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
                M = i4 - bm.M(34.5f);
                M2 = bm.M(26.5f);
            } else {
                M = i4 - bm.M(32.0f);
                if (!this.F && !this.E) {
                    f11 = 21.0f;
                }
                M2 = bm.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.e4;
            rectF.set((int) (M + M4), f12, bm.M(14.0f) + i, bm.M(14.0f) + f12);
            int alpha = nwb.b2.getAlpha();
            nwb.b2.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, bm.M(f5), bm.M(f5), nwb.b2);
            nwb.b2.setAlpha(alpha);
            rg0.s(nwb.j4, bm.M(6.0f) + i, f12 + bm.M(2.0f));
            nwb.j4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, nwb.j4.getBounds().centerX(), nwb.j4.getBounds().centerY());
            }
            nwb.j4.draw(canvas);
            nwb.j4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public boolean y2() {
        if (((isPressed() && this.F6) || ((!this.F6 && this.y6) || this.z6)) && !K3() && !m2()) {
            pa7 pa7Var = this.S5;
            if (pa7Var == null || !pa7Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void y3(int i, int i2) {
        n97 n97Var;
        this.K0 = i;
        this.L0 = i2;
        this.rb = i2;
        if ((this.S5 != null && h2() && this.S5.Q5()) || ((n97Var = this.N6) != null && n97Var.a != null)) {
            invalidate();
        }
    }

    public final void z(int i, int i2, int i3) {
        int l1;
        boolean z;
        int i4;
        boolean z2;
        bt9 bt9Var;
        boolean z3;
        if (this.S5.r4()) {
            this.d7 = bm.M(31.0f) + i3;
        } else if (e4()) {
            this.d7 = bm.M(31.0f) + i3;
        } else {
            cd9 cd9Var = this.N;
            if (!cd9Var.p) {
                l1 = cd9Var.r;
            } else {
                l1 = this.S5.l1();
            }
            boolean z4 = false;
            if (!cd9Var.p) {
                if (i - l1 >= i2 && !this.S5.w2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.T1) {
                    this.u0 = bm.M(14.0f) + this.u0;
                }
            } else if ((this.u1 || ((!this.Q1 || this.S5.r4()) && !g2() && !this.R1 && !this.S1 && !this.T1)) && i - l1 >= i2 && !this.S5.w2) {
                z = false;
            } else {
                z = true;
            }
            if (this.S5.G4()) {
                z = true;
            }
            if (cd9Var.p && (bt9Var = this.S5.y2) != null) {
                ArrayList arrayList = bt9Var.h;
                ArrayList arrayList2 = bt9Var.g;
                if (!arrayList2.isEmpty() && !bt9Var.d && !bt9Var.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((ur9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((xr9) k10.g(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            pa7 pa7Var = this.S5;
            if ((pa7Var.F2 && cd9Var.p) || ((pa7Var.J2 && cd9Var.p) || pa7Var.w3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (cd9Var.p && P2() && !TextUtils.isEmpty(this.S5.z) && !this.v1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!w2()) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.u0 = bm.M(i4) + this.u0;
                    this.e7 = true;
                }
                int M = bm.M(31.0f) + Math.max(i3, l1);
                this.d7 = M;
                boolean P3 = this.S5.P3();
                int i6 = this.P9;
                if (P3) {
                    i6 += bm.M(17.0f);
                }
                this.d7 = j07.e(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - l1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.d7 = bm.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.d7 = bm.M(31.0f) + Math.max(i3, l1 + i2);
                }
            }
            if (t2()) {
                this.d7 = bm.M(31.0f) + i;
            }
        }
    }

    public void z1(float r16, android.graphics.Canvas r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.z1(float, android.graphics.Canvas, boolean):void");
    }

    public final boolean z2() {
        if (!this.j1 && !this.A6 && !this.z6) {
            return false;
        }
        return true;
    }

    @Override
    public final void D(float f, int i) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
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
        n97 n97Var = this.N6;
        int i4 = this.K0;
        int i5 = this.L0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = bm.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.M0;
                n97Var.p((int) (i + f), i3, i2, (int) f, this.sb, this.tb, this.E, (this.F && this.xb.A0 == 1.0f) ? false : true);
                n97Var.u = i2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.M0;
        n97Var.p((int) (i + f2), i3, i2, (int) f2, this.sb, this.tb, this.E, (this.F && this.xb.A0 == 1.0f) ? false : true);
        n97Var.u = i2();
    }

    public vd2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
