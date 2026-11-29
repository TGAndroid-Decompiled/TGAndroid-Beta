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
public class bd2 extends jg0 implements j1a, jp5, qr3, jpb, kp7, v94, jm5, aw5 {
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
    public eh8 A8;
    public StaticLayout A9;
    public Object Aa;
    public h44 Ab;
    public Drawable Ac;
    private final Path Ad;
    public boolean B0;
    public boolean B1;
    public int B2;
    public long B3;
    private Path B4;
    public boolean B5;
    public long B6;
    public final rc0 B7;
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
    public final qc2 Cb;
    public long Cc;
    public int[] Cd;
    public final Rect D0;
    public byte D1;
    public int D2;
    public qnb D3;
    public final rc2 D4;
    public int D5;
    public boolean D6;
    public boolean D7;
    public boolean D8;
    public final StaticLayout[] D9;
    public um Da;
    public int Db;
    public int Dc;
    public Paint Dd;
    public final fn0 E;
    public int E0;
    public float E1;
    public boolean E2;
    public qnb E3;
    public final q1a E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public boolean E8;
    public int E9;
    public um Ea;
    public int Eb;
    public int Ec;
    public float Ed;
    public boolean F;
    public int F0;
    public boolean F1;
    public boolean F2;
    public qnb F3;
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
    public v51 H2;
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
    public kc2 J4;
    public oc2 J5;
    public int J6;
    public Drawable J7;
    public final RectF J8;
    public final float[] J9;
    public String Ja;
    public final qc2 Jb;
    public o50 Jc;
    public boolean K;
    public boolean K0;
    public long K1;
    public final zc2[] K2;
    public int K3;
    public lc2 K4;
    public int K5;
    public boolean K6;
    public Drawable K7;
    private final Path K8;
    public float K9;
    public boolean Ka;
    public final SparseArray Kb;
    public nba Kc;
    public n67 L;
    public int L0;
    public long L1;
    public final int[] L2;
    public int L3;
    public StaticLayout L4;
    public boolean L5;
    public s57 L6;
    public int L7;
    public final float[] L8;
    public float L9;
    public boolean La;
    public boolean Lb;
    public boolean Lc;
    public k67 M;
    public int M0;
    public byte M1;
    public final RectF M2;
    public int M3;
    public double M4;
    public boolean M5;
    public s57 M6;
    public boolean M7;
    public mn M8;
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
    public d86 N8;
    public int N9;
    public dn Na;
    public float Nb;
    public zk7 Nc;
    public final m79 O;
    public boolean O0;
    public boolean O1;
    public float O2;
    public int O3;
    public int O4;
    public isa O5;
    public int O6;
    public boolean O7;
    public uc6 O8;
    public int O9;
    public dn Oa;
    public float Ob;
    public boolean Oc;
    public final wz4 P;
    public boolean P0;
    public wn3 P1;
    public SpannableStringBuilder P2;
    public boolean P3;
    public final ArrayList P4;
    public boolean P5;
    public int P6;
    public CheckBoxBase P7;
    public ArrayList P8;
    public int P9;
    public dn Pa;
    public float Pb;
    public final mc2 Pc;
    public final yz4 Q;
    public final RadialProgress2 Q0;
    public int Q1;
    public boolean Q2;
    public boolean Q3;
    public final ArrayList Q4;
    public s67 Q5;
    public int Q6;
    public StaticLayout Q7;
    public boolean Q8;
    public int Q9;
    public dn Qa;
    public float Qb;
    public Runnable Qc;
    public boolean R;
    public final RadialProgress2 R0;
    public boolean R1;
    public boolean R2;
    public boolean R3;
    public float R4;
    public s67 R5;
    public int R6;
    public StaticLayout R7;
    public byte R8;
    public CharSequence R9;
    public dn Ra;
    public long Rb;
    public Runnable Rc;
    public long S;
    public boolean S0;
    public boolean S1;
    public long S2;
    public int S3;
    public int S4;
    public n67 S5;
    public boolean S6;
    public final AtomicReference S7;
    public boolean S8;
    public boolean S9;
    public v51 Sa;
    public float Sb;
    public int Sc;
    public qnb T;
    public final int[] T0;
    public boolean T1;
    public boolean T2;
    public int T3;
    public int T4;
    public boolean T5;
    public bbc T6;
    public final ImageReceiver T7;
    public byte T8;
    public boolean T9;
    public v51 Ta;
    public float Tb;
    public int Tc;
    public d86 U;
    public final nm U0;
    public boolean U1;
    public int U2;
    public int U3;
    public float U4;
    public boolean U5;
    public bbc U6;
    public int U7;
    public boolean U8;
    public Paint U9;
    public v51 Ua;
    public boolean Ub;
    public boolean Uc;
    public CornerPathEffect V;
    public final ImageReceiver V0;
    public boolean V1;
    public hg0 V2;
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
    public final rc0 X0;
    public int X1;
    public boolean X2;
    public int X3;
    public boolean X4;
    public af5 X5;
    public boolean X6;
    public int X7;
    public byte X8;
    public final float[] X9;
    public hg0 Xa;
    public float Xb;
    public Drawable Xc;
    public ed2 Y0;
    public int Y1;
    public int Y2;
    public boolean Y3;
    public boolean Y4;
    public AnimatorSet Y5;
    public boolean Y6;
    public int Y7;
    public boolean Y8;
    public isa Y9;
    private Path Ya;
    public int Yb;
    public boolean Yc;
    public qc1 Z0;
    public int Z1;
    public hg0 Z2;
    public boolean Z3;
    public boolean Z4;
    public final int Z5;
    public float Z6;
    public int Z7;
    private Path Z8;
    public float Z9;
    public final RectF Za;
    public boolean Zb;
    public hib Zc;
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
    public final r57 ac;
    public int ad;
    public qnb b0;
    public q49 b1;
    public int b2;
    public hg0 b3;
    public final RectF b4;
    public boolean b5;
    public boolean b6;
    public int b7;
    public int b8;
    public float[] b9;
    public float ba;
    public int bb;
    public thc bc;
    public wc2 bd;
    public d86 c0;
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
    public sc2 cc;
    public StaticLayout cd;
    public CornerPathEffect d0;
    public Paint d1;
    public float d2;
    public final dr9 d3;
    public TLObject d4;
    public int d5;
    public byte[] d6;
    public int d7;
    public boolean d8;
    public float d9;
    public hsa da;
    public float db;
    public wqb dc;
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
    public d86 ed;
    public boolean f;
    public d1c f0;
    public o6b f1;
    public int f2;
    public int f3;
    public TLRPC.PhotoSize f4;
    public boolean f5;
    public boolean f6;
    public CheckBoxBase[] f7;
    public boolean f8;
    public float f9;
    private Path fa;
    public vc2 fb;
    public final oz6 fc;
    private final Path fd;
    public int g0;
    public boolean g1;
    public StaticLayout g2;
    public int g3;
    public BitmapDrawable g4;
    public boolean g5;
    public boolean g6;
    public jr5 g7;
    public boolean g8;
    public float g9;
    public float[] ga;
    public final k57 gb;
    public final ArrayList gc;
    public final RectF gd;
    public boolean h;
    public eib h0;
    public float h1;
    public StaticLayout h2;
    public boolean h3;
    public String h4;
    public float h5;
    public boolean h6;
    public uc6 h7;
    public mn h8;
    public StaticLayout h9;
    public final float ha;
    public int hb;
    public final Stack hc;
    public Paint hd;
    public int i0;
    public float i1;
    public float i2;
    public gd2 i3;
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
    public q67 jd;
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
    public nz6 kc;
    public boolean kd;
    public v51 l0;
    public CheckBoxBase l1;
    public float l2;
    public int l3;
    public float l4;
    public int l5;
    public boolean l6;
    public rc0[] l7;
    public int l8;
    public boolean l9;
    public int la;
    public int lb;
    public final mc2 lc;
    public boolean ld;
    public um m0;
    public CheckBoxBase m1;
    public boolean m2;
    public q67 m3;
    public long m4;
    public vvb m5;
    public boolean m6;
    public boolean[] m7;
    public Drawable m8;
    public StaticLayout m9;
    public String ma;
    public float mb;
    public final mc2 mc;
    public long md;
    public int n;
    public boolean n0;
    public boolean n1;
    public v51 n2;
    public q67 n3;
    public long n4;
    public mn n5;
    public boolean n6;
    public StaticLayout n7;
    public td9 n8;
    public final RectF n9;
    public isa na;
    public boolean nb;
    public long nc;
    public long nd;
    public int o0;
    public boolean o1;
    public StaticLayout o2;
    public b49 o3;
    public boolean o4;
    public int o5;
    public boolean o6;
    public rn o7;
    public td9 o8;
    public v51 o9;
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
    public td9 p8;
    public RectF p9;
    public final float[] pa;
    public int pb;
    public float pc;
    public final RectF pd;
    public int q0;
    public long q1;
    public StaticLayout q2;
    public q67 q3;
    public hn q4;
    public boolean q5;
    public boolean q6;
    public int q7;
    public td9 q8;
    public ln0 q9;
    public StaticLayout qa;
    public int qb;
    public s57[] qc;
    public final RectF qd;
    public k84 r;
    public int r0;
    public int r1;
    public StaticLayout r2;
    public int r3;
    public o86 r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public td9 r8;
    public int r9;
    public int ra;
    public int rb;
    public boolean rc;
    public Paint rd;
    public boolean s;
    public dd2 s0;
    public gd0 s1;
    public float s2;
    public float s3;
    public p67 s4;
    public float s5;
    public boolean s6;
    public boolean s7;
    public boolean s8;
    public float s9;
    public String sa;
    public boolean sb;
    public boolean sc;
    public Paint sd;
    public fd2 t0;
    public do2 t1;
    public float t2;
    public float t3;
    public int t4;
    public int t5;
    public long t6;
    public int t7;
    public s2b t8;
    public float t9;
    public StaticLayout ta;
    public final boolean tb;
    public boolean tc;
    public float td;
    public int u0;
    public vp4 u1;
    public boolean u2;
    public int u3;
    public final k86 u4;
    public float u5;
    public boolean u6;
    public int u7;
    public int u8;
    public float u9;
    public int ua;
    public float ub;
    public wc2 uc;
    public int ud;
    public int v0;
    public boolean v1;
    public RectF v2;
    public int v3;
    public int v4;
    public float v5;
    public boolean v6;
    public int v7;
    public hg0 v8;
    public boolean v9;
    public String va;
    public final id2 vb;
    public wc2 vc;
    public q67 vd;
    public mk1 w;
    public int w0;
    public boolean w1;
    public cd2 w2;
    public int w3;
    public final ArrayList w4;
    public int w5;
    public boolean w6;
    public int w7;
    public qnb w8;
    public boolean w9;
    public TLRPC.User wa;
    public boolean wb;
    public boolean wc;
    public float wd;
    public final tk3 x;
    public int x0;
    public boolean x1;
    public hd2 x2;
    public StaticLayout x3;
    public final ArrayList x4;
    public int x5;
    public boolean x6;
    public boolean x7;
    public qnb x8;
    public boolean x9;
    public TLRPC.Chat xa;
    public boolean xb;
    public boolean xc;
    public float xd;
    public boolean y;
    public int y0;
    public boolean y1;
    public byte y2;
    public io y3;
    public uc6 y4;
    public boolean y5;
    public boolean y6;
    public final Rect y7;
    public int y8;
    public float y9;
    public TLRPC.FileLocation ya;
    public boolean yb;
    public int yc;
    public final qy1 yd;
    public int z0;
    public boolean z1;
    public CharSequence z2;
    public io z3;
    public ArrayList z4;
    public String z5;
    public int z6;
    public boolean z7;
    public int z8;
    public float z9;
    public String za;
    public final mn zb;
    public wc2 zc;
    public RectF zd;

    public bd2(Context context, int i, boolean z, oz6 oz6Var, wqb wqbVar) {
        super(context);
        boolean z2;
        this.h = true;
        this.x = new tk3((byte) 29);
        r53 r53Var = r53.h;
        this.E = new fn0(0, this, r53Var, 380L, false);
        this.O = new m79(this);
        this.P = new wz4(this);
        this.Q = new yz4(this);
        this.D0 = new Rect();
        this.H0 = -1;
        this.I0 = -1;
        this.T0 = new int[4];
        this.J2 = new Drawable[2];
        this.K2 = new zc2[2];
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
        this.u4 = new k86(this);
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
        this.vb = new id2(this);
        this.zb = new mn(200L, this, r53.g);
        this.Cb = new qc2(this, (byte) 0);
        this.Jb = new qc2(this, (byte) 1);
        this.Kb = new SparseArray();
        this.Yb = -1;
        this.ac = new r57();
        this.gc = new ArrayList();
        this.hc = new Stack();
        this.ic = new Path();
        this.lc = new mc2(this, (byte) 11);
        this.mc = new mc2(this, (byte) 2);
        this.tc = false;
        this.Bc = new AtomicReference();
        this.Cc = -1L;
        this.Oc = false;
        this.Pc = new mc2(this, (byte) 0);
        this.Yc = true;
        this.fd = new Path();
        this.gd = new RectF();
        this.id = -1;
        this.pd = new RectF();
        this.qd = new RectF();
        this.td = 1.0f;
        this.yd = new qy1(Float.class, "animationOffsetX", (byte) 1);
        this.Ad = new Path();
        this.a6 = i;
        this.dc = wqbVar;
        this.ec = z;
        this.fc = oz6Var;
        if (oz6Var == null) {
            this.fc = new oz6(context, (byte) 20);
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
        imageReceiver.q0(hm.L(21.0f));
        this.B7 = new rc0((wqb) null);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.T7 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.q0(hm.L(4.0f));
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.F7 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.q0(hm.L(26.1f));
        this.Z5 = sr3.q(i).k();
        this.X0 = new rc0((wqb) null);
        nm nmVar = new nm(this, this, (byte) 3);
        this.U0 = nmVar;
        nmVar.A1 = true;
        nmVar.m0 = true;
        nmVar.h1 = this;
        ImageReceiver imageReceiver4 = new ImageReceiver(this);
        this.V0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.m0 = true;
        this.Q0 = new RadialProgress2(this, wqbVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wqbVar);
        this.R0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(hm.L(15.0f));
        rc2 rc2Var = new rc2(this, this);
        this.D4 = rc2Var;
        rc2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        mn mnVar = new mn(125L, 600L, r53Var);
        obj.v = mnVar;
        obj.w = 1.0f;
        mn mnVar2 = new mn(150L, r53.f);
        obj.B = mnVar2;
        obj.J = false;
        if (q1a.N == null) {
            q1a.N = new Paint(1);
            q1a.O = new Paint(1);
            Paint paint = q1a.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            q1a.O.setStyle(style);
        }
        this.E4 = obj;
        obj.k = this;
        obj.n = this;
        mnVar2.a = this;
        mnVar.a = this;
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
        drawable2.n = wqbVar;
        drawable2.j = this;
        this.d3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static boolean F2(wc2 wc2Var, float f, float f2) {
        RectF rectF = wc2Var.d;
        if (f >= rectF.left - hm.L(6.0f) && f <= rectF.right + hm.L(6.0f) && f2 >= rectF.top - hm.L(4.0f) && f2 <= rectF.bottom + hm.L(4.0f)) {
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
        return i3b.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, hm.L(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static int M1(k67 k67Var) {
        int i = 0;
        if (k67Var != null) {
            if ((k67Var.l & 2) == 0) {
                i = hm.L(4.0f);
            }
            if ((k67Var.l & 1) == 0) {
                return hm.L(4.0f) + i;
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

    public static String N3(s67 s67Var, s67 s67Var2, boolean z, int i) {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!s67Var.w1 && !s67Var.q4() && !s67.a4(s67Var.k) && !s67.c5(s67Var.k)) {
            if (!s67Var.r1 || s67Var.k.date != 2147483646) {
                if (s67Var.V != 0) {
                    return nd6.T(s67Var.V) + ", " + nd6.D0().o0().format(s67Var.V * 1000);
                } else if (s67Var.j2) {
                    return nd6.T(s67Var2.k.date) + ", " + nd6.D0().o0().format(s67Var2.k.date * 1000);
                } else if (z) {
                    if (ye7.t1(s67Var.K1).m4.f0.f) {
                        if (i == 0 && s67Var.Y2()) {
                            i = ConnectionsManager.getInstance(s67Var.K1).getCurrentTime();
                        }
                        return nd6.L(i);
                    }
                    return nd6.M0(2131751143, null) + " " + nd6.D0().o0().format(s67Var2.k.date * 1000);
                } else if (s67Var.n2 && (messageFwdHeader = (message = s67Var.k).fwd_from) != null && ((messageFwdHeader.date != 0 || messageFwdHeader.saved_date != 0) && !(s67.n1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = s67Var.k.fwd_from;
                    int i2 = messageFwdHeader2.saved_date;
                    if (i2 == 0) {
                        i2 = messageFwdHeader2.date;
                    }
                    return nd6.O(i2);
                } else {
                    return nd6.D0().o0().format(s67Var2.k.date * 1000);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.S1(int, int, int, int):android.graphics.PointF");
    }

    public static boolean W2() {
        return ga6.e(2);
    }

    public static StaticLayout X2(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder O3 = O3(charSequence);
        if (O3 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(O3, textPaint, i, truncateAt);
            int L = hm.L(2.0f) + Math.max(1, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())));
            return i3b.c(ellipsize, textPaint, L, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, L, 1, true);
        }
        return null;
    }

    public static void Y0(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((hm.L(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static int[] Z1(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        spb spbVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof gbc) && (spbVar = ((gbc) characterStyle).a) != null && (messageEntity = spbVar.d) != null) {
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
        s67 s67Var;
        TLRPC.User user = this.wa;
        if (user != null) {
            return fh3.c(user);
        }
        if (this.xa != null && (s67Var = this.Q5) != null && s67.B0(s67Var.k) != 1271266957 && this.xa.signature_profiles) {
            long n = fh3.n(this.Q5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.a6;
            if (i >= 0) {
                TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(n));
                if (Y1 != null) {
                    return fh3.c(Y1);
                }
            } else {
                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-n));
                if (N0 != null) {
                    return fh3.c(N0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        TLRPC.User user = this.wa;
        if (user != null) {
            return nec.r(user);
        }
        TLRPC.Chat chat = this.xa;
        s67 s67Var = this.Q5;
        if (chat != null) {
            if (s67Var != null && s67.B0(s67Var.k) != 1271266957 && this.xa.signature_profiles) {
                long n = fh3.n(this.Q5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.a6;
                if (i >= 0) {
                    TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(n));
                    if (Y1 != null) {
                        return nec.r(Y1);
                    }
                } else {
                    TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-n));
                    if (N0 != null) {
                        return N0.title;
                    }
                }
            }
            return this.xa.title;
        } else if (s67Var != null && s67Var.q4()) {
            return this.Q5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        s67 s67Var;
        TLRPC.User user = this.wa;
        if (user != null) {
            Long i = nec.i(user);
            TLRPC.User user2 = this.wa;
            if (i != null) {
                TLRPC.EmojiStatus emojiStatus = user2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ca = ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug;
                }
                return i;
            } else if (user2.premium) {
                return a.b.getDrawable(2131232313).mutate();
            } else {
                return null;
            }
        } else if (this.xa != null && (s67Var = this.Q5) != null && s67.B0(s67Var.k) != 1271266957 && this.xa.signature_profiles) {
            long n = fh3.n(this.Q5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.a6;
            if (i2 >= 0) {
                TLRPC.User Y1 = ye7.t1(i3).Y1(Long.valueOf(n));
                if (Y1 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = Y1.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Ca = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return nec.i(Y1);
            }
            TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-n));
            if (N0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = N0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ca = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(fh3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (v2()) {
            return hm.L(24.0f);
        }
        if (I3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return hm.L(f);
    }

    private int getCompactHeaderColor() {
        return co2.l(brb.v0(brb.Sa, this.dc), brb.v0(brb.ua, this.dc));
    }

    private int getCompactInShift() {
        if (v2()) {
            return (hm.L(16.0f) - hm.L(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (y2() && (i = this.N9) > 0) {
            return hm.L(6.0f) + i;
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.x9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.Ba != 0) {
            compactLeft += hm.L(20.0f);
        }
        if (this.h9 != null) {
            compactLeft += this.i9;
        }
        if (this.Aa != null && this.R6 <= 0) {
            compactLeft += hm.L(20.0f);
        }
        if (this.m9 != null) {
            int i = 0;
            float lineWidth = this.m9.getLineWidth(0) + hm.L(8.0f);
            if (this.j9) {
                i = hm.L(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + hm.L(6.0f);
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.J) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float L = hm.L(f) + this.yc + this.vb.k0;
        StaticLayout staticLayout = this.h9;
        if (staticLayout != null && this.M9 != null && staticLayout.getLineCount() > 0 && this.M9.getLineCount() > 0) {
            L += this.h9.getLineBaseline(0) - this.M9.getLineBaseline(0);
        }
        n67 n67Var = this.L;
        if (n67Var != null) {
            m67 m67Var = n67Var.m;
            if (m67Var.j) {
                return (m67Var.f - getTranslationY()) + L;
            }
        }
        return L;
    }

    private int getCompactSideButtonColumn() {
        s67 s67Var;
        if (this.Lb && this.R8 != 0 && (s67Var = this.Q5) != null && s67Var.S4()) {
            return hm.L(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (v2()) {
            return hm.L(71.0f) * this.Z6;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.Y6) {
            return hm.L(71.0f);
        }
        return 0;
    }

    private iw1 getDraftMessageMeasureController() {
        vc2 vc2Var = this.fb;
        if (vc2Var != null) {
            return vc2Var.S();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.W0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            hm.l2(colorMatrix, 0.9f);
            hm.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.W0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private do2 getForwardVerifiedSpan() {
        do2 do2Var = this.t1;
        if (do2Var == null) {
            go2 go2Var = new go2(getContext().getResources().getDrawable(2131232816).mutate(), getContext().getResources().getDrawable(2131232817).mutate());
            go2Var.x = true;
            do2Var = new do2(0, go2Var);
            this.t1 = do2Var;
            do2Var.d = false;
        }
        go2 go2Var2 = (go2) do2Var.c;
        Drawable drawable = go2Var2.a;
        int v0 = brb.v0(brb.z9, this.dc);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
        go2Var2.b.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.A9, this.dc), mode));
        this.t1.c((int) (brb.X2.getTextSize() * 0.95f));
        return this.t1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        s67 s67Var = this.Q5;
        if (s67Var != null && s67Var.t1) {
            parentWidth = this.L0;
        }
        if (!hm.E && hm.O1()) {
            if (!hm.N1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - hm.k1(parentWidth, 0, 0);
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
        return hm.L(f);
    }

    private int getNameHeight() {
        if (this.x9 && !w2()) {
            if (this.m9 == null) {
                return hm.L(31.0f);
            }
            return hm.L(37.66f);
        }
        return (int) (brb.W2.getTextSize() + hm.L(5.0f));
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        id2 id2Var = this.vb;
        boolean z = id2Var.Q2;
        boolean z2 = this.x9;
        float f3 = 0.0f;
        if (z) {
            f = hm.T1(!z2, z2, id2Var.L1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = brb.W2.getTextSize() + hm.L(5.0f);
        if (this.m9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float L = hm.L(f2);
        if (!w2()) {
            f3 = f;
        }
        return hm.R1(textSize, L, f3);
    }

    private ArrayList<TLRPC.Peer> getRecentRepliers() {
        TLRPC.MessageReplies messageReplies;
        n67 n67Var = this.L;
        if (n67Var != null && !n67Var.d.isEmpty() && (messageReplies = ((s67) this.L.d.get(0)).k.replies) != null) {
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
        wqb wqbVar = this.dc;
        if (wqbVar == null) {
            return 0;
        }
        s67 s67Var = this.Q5;
        if (s67Var != null && s67Var.N3()) {
            i = brb.Pc;
        } else {
            i = brb.sa;
        }
        return wqbVar.h(i);
    }

    private float getUseTranscribeButtonProgress() {
        id2 id2Var = this.vb;
        boolean z = id2Var.o1;
        boolean z2 = this.I4;
        if (z) {
            float f = id2Var.L1;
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

    public static xc2 x0(int i, String str, int i2, float f) {
        xc2 xc2Var = new xc2();
        xc2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, brb.M2, i2, TextUtils.TruncateAt.END), brb.M2, hm.L(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        xc2Var.d = staticLayout;
        xc2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            xc2Var.c = ((float) (xc2Var.b - Math.ceil(xc2Var.d.getLineWidth(0)))) / 2.0f;
            xc2Var.c -= (int) xc2Var.d.getLineLeft(0);
        }
        return xc2Var;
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
        long[] t = dp5.z().t(ad4.B(document));
        if (t != null) {
            z0(t[0], t[1]);
        } else {
            z0(this.Q5.H0, document.size);
        }
    }

    public void A1(float r16, android.graphics.Canvas r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.A1(float, android.graphics.Canvas, boolean):void");
    }

    public boolean A2() {
        if (((isPressed() && this.D6) || ((!this.D6 && this.w6) || this.x6)) && !M3() && !n2()) {
            s67 s67Var = this.Q5;
            if (s67Var == null || !s67Var.t1) {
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
    public final void B(int i, float f, float f2, w94 w94Var) {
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
                i5 = brb.Ob;
            } else {
                i5 = brb.Bd;
            }
            v0 = brb.v0(i5, this.dc);
        } else {
            if (i == 0) {
                if (this.E5) {
                    if (this.Q5.O3()) {
                        i3 = brb.Ib;
                    } else {
                        i3 = brb.od;
                    }
                    v0 = brb.v0(i3, this.dc);
                } else {
                    td9 td9Var = this.o8;
                    if (td9Var != null) {
                        v0 = td9Var.h();
                    } else {
                        td9 td9Var2 = this.q8;
                        if (td9Var2 != null) {
                            v0 = td9Var2.h();
                        }
                    }
                }
            }
            if (this.Q5.O3()) {
                i2 = brb.Ob;
            } else {
                i2 = brb.Bd;
            }
            v0 = brb.v0(i2, this.dc);
        }
        Drawable[] drawableArr = this.J2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            tc2 tc2Var = new tc2(this, i);
            zc2[] zc2VarArr = this.K2;
            zc2VarArr[i] = tc2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.Q5.O3()) {
                i4 = brb.Ob;
            } else {
                i4 = brb.Bd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{brb.v0(i4, this.dc) & 436207615}), null, zc2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            brb.F1(drawable, v0 & 436207615, true);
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
        float L;
        int i6;
        float f5;
        boolean z3;
        id2 id2Var;
        int i7;
        float f6;
        boolean z4;
        float f7;
        boolean z5;
        int i8;
        bd2 bd2Var;
        String str;
        float f8;
        float L2;
        id2 id2Var2;
        boolean z6;
        float f9;
        int i9;
        id2 id2Var3;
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
        int L3;
        boolean z13;
        float photoBottom;
        int i11;
        int i12;
        float f13;
        boolean z14;
        id2 id2Var4;
        float f14;
        float f15;
        boolean z15;
        int i13;
        boolean z16;
        s67 s67Var;
        TextPaint textPaint;
        int i14;
        int i15;
        bd2 bd2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!bd2Var2.S9 || bd2Var2.N) && bd2Var2.I3()) || staticLayout == null) {
            return;
        }
        s67 s67Var2 = bd2Var2.Q5;
        if ((!s67Var2.Z || bd2Var2.M == null) && (i = s67Var2.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = brb.T2;
                if (bd2Var2.v2()) {
                    i14 = bd2Var2.Q5.O3() ? brb.jc : brb.ee;
                } else {
                    i14 = brb.Zc;
                }
                int v0 = brb.v0(i14, bd2Var2.dc);
                boolean A2 = bd2Var2.A2();
                s67 s67Var3 = bd2Var2.Q5;
                if (A2) {
                    i15 = s67Var3.O3() ? brb.ec : brb.fe;
                } else {
                    i15 = s67Var3.O3() ? brb.jc : brb.ee;
                }
                textPaint2.setColor(co2.f(bd2Var2.getVideoTranscriptionProgress(), v0, brb.v0(i15, bd2Var2.dc)));
            } else {
                boolean I3 = bd2Var2.I3();
                s67 s67Var4 = bd2Var2.Q5;
                if (I3) {
                    if (s67Var4.O5()) {
                        brb.T2.setColor(brb.v0(brb.Zc, bd2Var2.dc));
                    } else {
                        brb.T2.setColor(brb.v0(brb.be, bd2Var2.dc));
                    }
                } else if (s67Var4.O3()) {
                    brb.T2.setColor(brb.v0(z2 ? brb.ec : brb.jc, bd2Var2.dc));
                } else {
                    brb.T2.setColor(brb.v0(z2 ? brb.fe : brb.ee, bd2Var2.dc));
                }
            }
            if (bd2Var2.y2()) {
                brb.T2.setColor(brb.v0(z2 ? brb.de : brb.ce, bd2Var2.dc));
            }
            float f16 = bd2Var2.getTransitionParams().K1 ? bd2Var2.getTransitionParams().L1 * f : f;
            if (f16 != 1.0f) {
                brb.T2.setAlpha((int) (textPaint.getAlpha() * f16));
            }
            canvas2.save();
            if (bd2Var2.K && !bd2Var2.I3() && !bd2Var2.y2()) {
                canvas2.translate(0.0f, hm.L(2.0f));
            }
            float f17 = bd2Var2.e7;
            id2 id2Var5 = bd2Var2.vb;
            if (id2Var5.x0) {
                f17 += id2Var5.j0;
            }
            n67 n67Var = bd2Var2.L;
            if (n67Var == null || !n67Var.m.j) {
                f4 = f2;
            } else {
                f17 -= bd2Var2.getTranslationY();
                f4 = f2 + bd2Var2.L.m.g;
            }
            float f18 = f17;
            float f19 = f4;
            if (bd2Var2.K && bd2Var2.I3()) {
                f18 += hm.L(1.0f);
            }
            float f20 = f18;
            if (id2Var5.x0) {
                float f21 = bd2Var2.xd;
                f4 += f21;
                f19 += f21;
            }
            float f22 = f4;
            boolean N5 = bd2Var2.Q5.N5();
            m79 m79Var = bd2Var2.O;
            if (N5) {
                m79Var.getClass();
            }
            if (id2Var5.U0) {
                f19 = ow6.B(1.0f, id2Var5.L1, id2Var5.Z0, f19);
            }
            float f23 = f19;
            boolean I32 = bd2Var2.I3();
            RectF rectF2 = bd2Var2.c4;
            nm nmVar = bd2Var2.U0;
            if (I32) {
                if (bd2Var2.x7) {
                    i10 = bd2Var2.v2() ? bd2Var2.getCommentButtonHeight() : hm.L(41.3f);
                } else {
                    i10 = 0;
                }
                int i16 = -i10;
                if (bd2Var2.Q5.O5()) {
                    c22 = bd2Var2.c2("paintChatActionBackground");
                } else {
                    c22 = bd2Var2.c2("paintChatTimeBackground");
                }
                int alpha = c22.getAlpha();
                float f24 = f16;
                brb.T2.setAlpha((int) (bd2Var2.k4 * 255.0f * f24));
                s67 s67Var5 = bd2Var2.Q5;
                if (s67Var5 == null || s67Var5.D != 4) {
                    f11 = f20;
                    f12 = f24;
                } else {
                    float f25 = nmVar.G() ? 1.0f : nmVar.i1;
                    if (!nmVar.E()) {
                        f25 = 0.0f;
                    }
                    f11 = f20;
                    f12 = hm.R1(0.35f, 1.0f, f25);
                }
                s67 s67Var6 = bd2Var2.Q5;
                if (s67Var6 != null && s67Var6.B0) {
                    um umVar = bd2Var2.m0;
                    f12 *= umVar == null ? 0.0f : umVar.e();
                }
                c22.setAlpha((int) yqb.C(alpha, bd2Var2.k4, f12, 0.6f));
                if (bd2Var2.g4()) {
                    int L4 = hm.L(8.0f);
                    int i17 = rha.U0;
                    if (i17 > 2) {
                        i17 -= 2;
                    }
                    L3 = Math.min(L4, hm.L(i17));
                    z13 = rha.U0 >= 10;
                    i2 = 2;
                } else {
                    byte b = bd2Var2.M1;
                    if (b != 7 && b != 6 && bd2Var2.Q5.D != 19) {
                        int[] iArr = nmVar.X0;
                        i2 = 2;
                        L3 = Math.min(hm.L(8.0f), Math.max(iArr[2], iArr[3]));
                        z13 = rha.U0 >= 10;
                    } else {
                        i2 = 2;
                        int L5 = hm.L(4.0f);
                        s67 s67Var7 = bd2Var2.Q5;
                        L3 = L5 + ((s67Var7 == null || !s67Var7.M2()) ? 0 : hm.L(8.0f));
                        z13 = false;
                    }
                }
                s67 s67Var8 = bd2Var2.Q5;
                float L6 = f22 + ((s67Var8 == null || !s67Var8.M2()) ? 0 : hm.L(-6.0f));
                if (bd2Var2.j0 != 0) {
                    L6 -= hm.L(18.0f);
                }
                float L7 = L6 - hm.L(z13 ? 6.0f : 4.0f);
                s67 s67Var9 = bd2Var2.Q5;
                float L8 = (s67Var9 == null || !s67Var9.M2()) ? 0.0f : hm.L(2.0f);
                float f26 = f12;
                float f27 = L6;
                if (bd2Var2.M1 != 7 || ((s67Var = bd2Var2.Q5) != null && s67Var.f4())) {
                    photoBottom = bd2Var2.getPhotoBottom() + bd2Var2.w0;
                } else {
                    photoBottom = f11 - ((1.0f - bd2Var2.getVideoTranscriptionProgress()) * (m79Var.i(id2Var5.L1) + hm.L(bd2Var2.K ? 4.0f : 5.0f)));
                }
                float f28 = photoBottom;
                float L9 = f28 - hm.L(23.0f);
                float max = Math.max(hm.L(17.0f), brb.T2.getTextSize() + hm.L(5.0f));
                float f29 = L7 - L8;
                float f30 = L8 + L7 + f3;
                int i18 = z13 ? 12 : 8;
                if (bd2Var2.Q5.O3()) {
                    i11 = i18;
                    i12 = (bd2Var2.Q5.D == 19 ? 4 : 0) + 20;
                } else {
                    i11 = i18;
                    i12 = 0;
                }
                rectF2.set(f29, L9, f30 + hm.L(i11 + i12), L9 + max);
                af5 af5Var = bd2Var2.X5;
                if (af5Var != null) {
                    af5Var.c(canvas2, rectF2, L3);
                } else if (!s67.a4(bd2Var2.Q5.k)) {
                    if (bd2Var2.Q5.t2() && bd2Var2.Q5.D != 5) {
                        bd2Var2.B4.rewind();
                        float f31 = L3;
                        bd2Var2.B4.addRoundRect(rectF2, f31, f31, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(bd2Var2.B4);
                        ImageReceiver imageReceiver = bd2Var2.Q5.l5() ? nmVar : bd2Var2.V0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.h(canvas2, null);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint c23 = bd2Var2.c2("paintChatTimeBackground");
                        int alpha3 = c23.getAlpha();
                        c23.setAlpha((int) (alpha3 * bd2Var2.l4 * 0.4f));
                        canvas2.drawRoundRect(rectF2, f31, f31, c23);
                        c23.setAlpha(alpha3);
                    } else {
                        bd2Var2.z();
                        float f32 = L3;
                        canvas2.drawRoundRect(rectF2, f32, f32, c22);
                        if (c22 == bd2Var2.c2("paintChatActionBackground") && bd2Var2.i2()) {
                            int alpha4 = brb.h2.getAlpha();
                            brb.h2.setAlpha((int) (alpha4 * bd2Var2.k4 * f26));
                            canvas2.drawRoundRect(rectF2, f32, f32, brb.h2);
                            brb.h2.setAlpha(alpha4);
                        }
                    }
                }
                c22.setAlpha(alpha);
                float f33 = -staticLayout.getLineLeft(0);
                s67 s67Var10 = bd2Var2.Q5;
                float L10 = f33 + ((s67Var10 == null || !s67Var10.M2()) ? 0 : hm.L(-6.0f));
                if (bd2Var2.Q5.N5()) {
                    m79Var.getClass();
                }
                if ((!de2.T(bd2Var2.xa) || bd2Var2.xa.megagroup) && (bd2Var2.Q5.k.flags & 1024) == 0 && bd2Var2.ta == null && !bd2Var2.q6) {
                    f13 = L10;
                    rectF = rectF2;
                    f16 = f24;
                    f20 = f11;
                    i5 = i16;
                    z14 = false;
                    c = 6;
                    c2 = 7;
                    c3 = 4;
                } else {
                    float lineWidth = (bd2Var2.N9 - staticLayout.getLineWidth(0)) + L10;
                    m79Var.getClass();
                    int b2 = id2Var5.b();
                    int i19 = id2Var5.b2;
                    if (i19 >= 0 && i19 != b2 && !bd2Var2.Gb) {
                        bd2Var2.C0(i19, b2, z);
                    }
                    boolean z17 = bd2Var2.Gb;
                    if (z17) {
                        b2 = bd2Var2.Db;
                    }
                    boolean z18 = (b2 & 4) != 0;
                    boolean z19 = (b2 & 8) != 0;
                    if (z17) {
                        int i20 = bd2Var2.Eb;
                        if ((i20 & 4) != 0) {
                            i13 = i20;
                            z16 = true;
                        } else {
                            i13 = i20;
                            z16 = false;
                        }
                        boolean z20 = (i13 & 8) != 0;
                        float f34 = i16;
                        id2Var4 = id2Var5;
                        f14 = lineWidth;
                        rectF = rectF2;
                        float f35 = f11;
                        c = 6;
                        c3 = 4;
                        z14 = false;
                        i5 = i16;
                        c2 = 7;
                        bd2Var2.T0(canvas2, z16, z20, f35, f24, f34, f27, 1.0f - bd2Var2.Fb, z2);
                        boolean z21 = z16;
                        boolean z22 = z20;
                        boolean z23 = z18;
                        boolean z24 = z19;
                        bd2Var2.T0(canvas, z23, z24, f35, f24, f34, f27, bd2Var2.Fb, z2);
                        f20 = f35;
                        f15 = f27;
                        z15 = z23;
                        f16 = f24;
                        if (!bd2Var2.Q5.O3()) {
                            if (!z21 && !z22) {
                                bd2Var2.D1(canvas, f16, f34, f15, 1.0f - bd2Var2.Fb, z2);
                            }
                            if (!z15 && !z24) {
                                bd2Var2.D1(canvas, f16, f34, f15, bd2Var2.Fb, z2);
                            }
                        }
                    } else {
                        id2Var4 = id2Var5;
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
                        if (!bd2Var2.Q5.O3() && !z25 && !z26) {
                            bd2Var2.D1(canvas, f24, i5, f27, 1.0f, z2);
                        }
                        bd2Var2 = this;
                        bd2Var2.T0(canvas, z25, z26, f36, f24, i5, f27, 1.0f, z2);
                        f20 = f36;
                        f15 = f27;
                        z15 = z25;
                        f16 = f24;
                    }
                    if (bd2Var2.Q5.O3()) {
                        canvas2 = canvas;
                        bd2Var2.D1(canvas2, f16, i5, f15, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    id2Var5 = id2Var4;
                    id2Var5.b2 = id2Var4.b();
                    if (z15 && z && bd2Var2.getParent() != null) {
                        ((View) bd2Var2.getParent()).invalidate();
                    }
                    f13 = f14;
                }
                canvas2.save();
                float f37 = f23 + f13;
                bd2Var2.K9 = f37;
                float L11 = (f28 - hm.L(7.3f)) - staticLayout.getHeight();
                bd2Var2.L9 = L11;
                canvas2.translate(f37, L11);
                isa.f(canvas2, staticLayout);
                canvas2.restore();
                brb.T2.setAlpha(255);
                z3 = z13;
                i8 = z14;
            } else {
                rectF = rectF2;
                i2 = 2;
                c = 6;
                c2 = 7;
                c3 = 4;
                if (bd2Var2.Q5.q4()) {
                    i4 = -hm.L(48.0f);
                    if (bd2Var2.c7) {
                        i4 -= hm.L(4.0f);
                    }
                } else {
                    if (bd2Var2.x7) {
                        i3 = bd2Var2.v2() ? bd2Var2.getCommentButtonHeight() : hm.L(43.0f);
                    } else {
                        i3 = 0;
                    }
                    i4 = -i3;
                }
                i5 = i4;
                if (bd2Var2.y2()) {
                    L = bd2Var2.getCompactNameTimeY();
                } else {
                    L = ((f20 - hm.L((bd2Var2.G || bd2Var2.F) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i5;
                }
                float f38 = -staticLayout.getLineLeft(0);
                if (bd2Var2.Q5.N5()) {
                    m79Var.getClass();
                }
                if ((!de2.T(bd2Var2.xa) || bd2Var2.xa.megagroup) && (bd2Var2.Q5.k.flags & 1024) == 0 && bd2Var2.ta == null && !id2Var5.G && !bd2Var2.q6 && !id2Var5.C) {
                    i6 = 0;
                    f5 = L;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f38;
                    m79Var.getClass();
                    int b3 = id2Var5.b();
                    int i21 = id2Var5.b2;
                    if (i21 >= 0 && i21 != b3 && !bd2Var2.Gb) {
                        bd2Var2.C0(i21, b3, z);
                    }
                    boolean z27 = bd2Var2.Gb;
                    if (z27) {
                        b3 = bd2Var2.Db;
                    }
                    boolean z28 = (b3 & 4) != 0;
                    boolean z29 = (b3 & 8) != 0;
                    if (z27) {
                        int i22 = bd2Var2.Eb;
                        boolean z30 = (i22 & 4) != 0;
                        if ((i22 & 8) != 0) {
                            f7 = L;
                            z5 = true;
                        } else {
                            f7 = L;
                            z5 = false;
                        }
                        float f39 = i5;
                        id2Var = id2Var5;
                        i7 = 0;
                        f5 = f7;
                        float f40 = f16;
                        boolean z31 = z30;
                        bd2Var2.T0(canvas2, z31, z5, f20, f40, f39, f22, 1.0f - bd2Var2.Fb, z2);
                        boolean z32 = z5;
                        boolean z33 = z28;
                        boolean z34 = z29;
                        bd2Var2.T0(canvas, z33, z34, f20, f40, f39, f22, bd2Var2.Fb, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z33;
                        f16 = f40;
                        if (!bd2Var2.Q5.O3()) {
                            if (!z31 && !z32) {
                                bd2Var2.D1(canvas, f16, f39, f6, 1.0f - bd2Var2.Fb, z2);
                            }
                            if (!z4 && !z34) {
                                bd2Var2.D1(canvas, f16, f39, f6, bd2Var2.Fb, z2);
                            }
                        }
                    } else {
                        id2Var = id2Var5;
                        i7 = 0;
                        boolean z35 = z28;
                        boolean z36 = z29;
                        f5 = L;
                        if (!bd2Var2.Q5.O3() && !z35 && !z36) {
                            bd2Var2.D1(canvas, f16, i5, f22, 1.0f, z2);
                        }
                        bd2Var2 = this;
                        float f41 = f16;
                        bd2Var2.T0(canvas, z35, z36, f20, f41, i5, f22, 1.0f, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z35;
                        f16 = f41;
                    }
                    if (bd2Var2.Q5.O3()) {
                        canvas2 = canvas;
                        bd2Var2.D1(canvas2, f16, i5, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    id2Var5 = id2Var;
                    id2Var5.b2 = id2Var.b();
                    if (z4 && z && bd2Var2.getParent() != null) {
                        ((View) bd2Var2.getParent()).invalidate();
                    }
                    f38 = lineWidth2;
                    i6 = i7;
                }
                canvas2.save();
                if (id2Var5.U0 && id2Var5.L1 != 1.0f) {
                    if (id2Var5.V0 != null) {
                        canvas2.translate(f23 + f38, f5);
                        int alpha5 = brb.T2.getAlpha();
                        brb.T2.setAlpha((int) (alpha5 * id2Var5.L1));
                        id2Var5.V0.draw(canvas2);
                        brb.T2.setAlpha(alpha5);
                        isa.f(canvas2, id2Var5.W0);
                    } else {
                        int alpha6 = brb.T2.getAlpha();
                        canvas2.save();
                        canvas2.translate(id2Var5.h1 + f38, f5);
                        float f42 = alpha6;
                        brb.T2.setAlpha((int) ((1.0f - id2Var5.L1) * f42));
                        isa.f(canvas2, id2Var5.W0);
                        canvas2.restore();
                        canvas2.translate(f23 + f38, f5);
                        brb.T2.setAlpha((int) (f42 * id2Var5.L1));
                        isa.f(canvas2, staticLayout);
                        brb.T2.setAlpha(alpha6);
                    }
                } else {
                    float f43 = f23 + f38;
                    bd2Var2.K9 = f43;
                    bd2Var2.L9 = f5;
                    canvas2.translate(f43, f5);
                    isa.f(canvas2, staticLayout);
                }
                canvas2.restore();
                z3 = i6 == 1 ? 1 : 0;
                i8 = i6;
            }
            int i23 = i5;
            if (bd2Var2.Q5.O3()) {
                int b4 = id2Var5.b();
                int i24 = id2Var5.b2;
                if (i24 >= 0 && i24 != b4 && !bd2Var2.Gb) {
                    bd2Var2.C0(i24, b4, z);
                }
                if (bd2Var2.Gb) {
                    b4 = bd2Var2.Db;
                }
                int i25 = (b4 & 1) != 0 ? true : i8;
                int i26 = (b4 & 2) != 0 ? true : i8;
                if ((b4 & 4) != 0) {
                    id2Var2 = id2Var5;
                    z6 = true;
                } else {
                    id2Var2 = id2Var5;
                    z6 = i8;
                }
                boolean z37 = (b4 & 8) != 0 ? true : i8;
                if (bd2Var2.Vc != 0.0f) {
                    canvas2.save();
                    f9 = 0.0f;
                    canvas2.translate(0.0f, bd2Var2.Vc);
                    i9 = 1;
                } else {
                    f9 = 0.0f;
                    i9 = i8;
                }
                if (bd2Var2.Gb) {
                    int i27 = bd2Var2.Eb;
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
                        id2Var3 = id2Var2;
                        f8 = f9;
                        z6 = z9;
                        str = "paintChatTimeBackground";
                        bd2Var2.z1(canvas2, i25, z7, z6, z11, f10, z3, i23, f20, bd2Var2.Fb, true, z2);
                    } else {
                        id2Var3 = id2Var2;
                        f8 = f9;
                        boolean z39 = z7;
                        boolean z40 = i25;
                        str = "paintChatTimeBackground";
                        float f44 = i23;
                        bd2Var2.z1(canvas, z8, z38, z10, z12, f10, z3, f44, f20, 1.0f - bd2Var2.Fb, false, z2);
                        z6 = z9;
                        bd2Var2.z1(canvas, z40, z39, z6, z11, f10, z3, f44, f20, bd2Var2.Fb, false, z2);
                    }
                    bd2Var = this;
                    canvas2 = canvas;
                } else {
                    id2Var3 = id2Var2;
                    f8 = f9;
                    str = "paintChatTimeBackground";
                    canvas2 = canvas;
                    z1(canvas2, i25, i26, z6, z37, f16, z3, i23, f20, 1.0f, false, z2);
                    bd2Var = this;
                }
                if (i9 != 0) {
                    canvas2.restore();
                }
                id2Var3.b2 = id2Var3.b();
                if (z && z6 && bd2Var.getParent() != null) {
                    ((View) bd2Var.getParent()).invalidate();
                }
            } else {
                bd2Var = bd2Var2;
                str = "paintChatTimeBackground";
                f8 = 0.0f;
            }
            canvas2.restore();
            if (bd2Var.ka != null) {
                if (bd2Var.ia == f8 || bd2Var.ja == f8) {
                    bd2Var.E();
                }
                bd2Var.oa.rewind();
                RectF rectF3 = hm.P;
                rectF3.set(nmVar.L0, nmVar.M0, nmVar.w(), nmVar.x());
                int[] iArr2 = nmVar.X0;
                float f45 = iArr2[i8];
                float[] fArr = bd2Var.pa;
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
                Path path = bd2Var.oa;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF3, fArr, direction);
                canvas2.save();
                canvas2.clipPath(bd2Var.oa);
                bd2Var.oa.rewind();
                rectF3.set(bd2Var.ia - hm.L(12.0f), bd2Var.ja - hm.L(8.0f), bd2Var.ia + brb.L3.getIntrinsicWidth() + hm.L(14.0f) + bd2Var.ka.getWidth() + hm.L(12.0f), bd2Var.ja + bd2Var.ka.getHeight() + hm.L(8.0f));
                bd2Var.oa.addRoundRect(rectF3, hm.L(32.0f), hm.L(32.0f), direction);
                canvas2.clipPath(bd2Var.oa, Region.Op.DIFFERENCE);
                if (bd2Var.da == null) {
                    isa isaVar = bd2Var.na;
                    if (isaVar == null) {
                        isaVar = new isa();
                        bd2Var.na = isaVar;
                    }
                    isaVar.h(co2.p(-1, 82));
                    bd2Var.na.setBounds((int) nmVar.L0, (int) nmVar.M0, (int) nmVar.w(), (int) nmVar.x());
                    bd2Var.na.draw(canvas2);
                }
                bd2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, bd2Var.getWidth(), bd2Var.getHeight(), (int) (bd2Var.ha * 255.0f), 31);
                int alpha7 = brb.i2.getAlpha();
                brb.i2.setAlpha((int) (alpha7 * 0.7f));
                canvas.drawRoundRect(rectF3, hm.L(32.0f), hm.L(32.0f), brb.i2);
                brb.i2.setAlpha(alpha7);
                canvas.translate(bd2Var.ia + hm.L(4.0f), bd2Var.ja);
                Drawable drawable = brb.L3;
                int i28 = i8;
                drawable.setBounds(i28, i28, drawable.getIntrinsicWidth(), brb.L3.getIntrinsicHeight());
                brb.L3.draw(canvas);
                canvas.translate(brb.L3.getIntrinsicWidth() + hm.L(6.0f), f8);
                isa.f(canvas, bd2Var.ka);
                canvas.restore();
                if (bd2Var.q2 != null && nmVar.R0 && bd2Var.A2 == 0) {
                    int i29 = rha.U0;
                    int i30 = i2;
                    if (i29 > i30) {
                        L2 = hm.L(i29 - i30);
                        z3 = rha.U0 < 10 ? i28 : true;
                    } else {
                        L2 = hm.L(i29);
                    }
                    int L12 = (int) (nmVar.L0 + hm.L(9.0f));
                    int L13 = (int) (nmVar.M0 + hm.L(6.0f));
                    RectF rectF4 = rectF;
                    rectF4.set(L12 - hm.L(4.0f), L13 - hm.L(1.5f), hm.L(z3 ? 2.0f : f8) + hm.L(4.0f) + bd2Var.Z1 + L12, hm.L(1.5f) + bd2Var.q2.getHeight() + L13);
                    canvas.drawRoundRect(rectF4, L2, L2, bd2Var.c2(str));
                    canvas.save();
                    if (!z3) {
                        i30 = i28;
                    }
                    canvas.translate(L12 + i30, L13);
                    isa.f(canvas, bd2Var.q2);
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
        s57 s57Var;
        this.L0 = i;
        this.M0 = i2;
        this.pb = i2;
        if ((this.Q5 != null && i2() && this.Q5.O5()) || ((s57Var = this.L6) != null && s57Var.a != null)) {
            invalidate();
        }
    }

    public final void C(float f, float f2, int i, int i2) {
        wqb wqbVar = this.dc;
        int i3 = this.W;
        if (wqbVar != null) {
            wqbVar.b(f, f2 + i3 + this.g0 + this.i0, i, i2);
        } else {
            brb.q(f, f2 + i3 + this.g0 + this.i0, i, i2);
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
        this.Hb.setInterpolator(r53.f);
        this.Eb = i;
        this.Db = i2;
        this.Hb.addUpdateListener(new d30((byte) 2, this, z));
        this.Hb.addListener(new y7((byte) 18, this, z));
        this.Gb = true;
        this.Hb.start();
    }

    public final void C1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.C1(android.graphics.Canvas, int):void");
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
        nm nmVar = this.U0;
        float f4 = f - nmVar.M0;
        float measuredHeight = f2 - (getMeasuredHeight() - nmVar.x());
        float f5 = nmVar.O0;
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
        nmVar.B1 = z2;
    }

    public final void D(int i, int i2, int i3) {
        int k1;
        boolean z;
        int i4;
        boolean z2;
        zn9 zn9Var;
        boolean z3;
        if (this.Q5.q4()) {
            this.b7 = hm.L(31.0f) + i3;
        } else if (g4()) {
            this.b7 = hm.L(31.0f) + i3;
        } else {
            m79 m79Var = this.O;
            if (!m79Var.p) {
                k1 = m79Var.r;
            } else {
                k1 = this.Q5.k1();
            }
            boolean z4 = false;
            if (!m79Var.p) {
                if (i - k1 >= i2 && !this.Q5.w2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.U1) {
                    this.v0 = hm.L(14.0f) + this.v0;
                }
            } else if ((this.v1 || ((!this.R1 || this.Q5.q4()) && !h2() && !this.S1 && !this.T1 && !this.U1)) && i - k1 >= i2 && !this.Q5.w2) {
                z = false;
            } else {
                z = true;
            }
            if (this.Q5.F4()) {
                z = true;
            }
            if (m79Var.p && (zn9Var = this.Q5.y2) != null) {
                ArrayList arrayList = zn9Var.h;
                ArrayList arrayList2 = zn9Var.g;
                if (!arrayList2.isEmpty() && !zn9Var.d && !zn9Var.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((sm9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((vm9) b10.g(1, arrayList2)).u();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            s67 s67Var = this.Q5;
            if ((s67Var.F2 && m79Var.p) || ((s67Var.J2 && m79Var.p) || s67Var.v3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (m79Var.p && R2() && !TextUtils.isEmpty(this.Q5.z) && !this.w1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!y2()) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.v0 = hm.L(i4) + this.v0;
                    this.c7 = true;
                }
                int L = hm.L(31.0f) + Math.max(i3, k1);
                this.b7 = L;
                boolean O3 = this.Q5.O3();
                int i6 = this.N9;
                if (O3) {
                    i6 += hm.L(17.0f);
                }
                this.b7 = ow6.e(31.0f, i6, L);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - k1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.b7 = hm.L(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.b7 = hm.L(31.0f) + Math.max(i3, k1 + i2);
                }
            }
            if (v2()) {
                this.b7 = hm.L(31.0f) + i;
            }
        }
    }

    public final void D0() {
        s67 s67Var;
        vc2 vc2Var;
        TLRPC.WebPage webPage;
        TLRPC.User user;
        TLRPC.MessageMedia messageMedia;
        if (this.Q5.t2() && !this.Q5.l5()) {
            s67 s67Var2 = this.Q5;
            if (!s67Var2.O0) {
                if (this.fb != null && s67Var2.o4()) {
                    this.fb.T0(this);
                    return;
                } else {
                    L3(this.h1, this.i1);
                    return;
                }
            }
        }
        s67 s67Var3 = this.Q5;
        int i = s67Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = s67Var3.k;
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
        } else if (i != 1 && !s67Var3.M2()) {
            s67 s67Var4 = this.Q5;
            int i3 = s67Var4.D;
            if (i3 == 12) {
                long j = s67.n1(s67Var4.k).user_id;
                if (j != 0) {
                    user = ye7.t1(this.a6).Y1(Long.valueOf(j));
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
            } else if (this.M1 != 4 && !s67Var4.D2(true)) {
                s67 s67Var5 = this.Q5;
                int i5 = s67Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.M1;
                    if (b == 1) {
                        if (this.O3 == -1) {
                            this.fb.q0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (s67Var5.a1 != null) {
                        vc2 vc2Var2 = this.fb;
                        if (vc2Var2 != null) {
                            vc2Var2.q0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.O3 == -1 && (webPage = s67.n1(s67Var5.k).webpage) != null) {
                            String str = webPage.embed_url;
                            if (str != null && str.length() != 0) {
                                this.fb.t1(this.Q5, webPage.embed_url, webPage.site_name, webPage.description, webPage.url, webPage.embed_width, webPage.embed_height);
                                return;
                            } else {
                                m11.u(getContext(), webPage.url);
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
                    } else if (Build.VERSION.SDK_INT >= 26 && (vc2Var = this.fb) != null) {
                        if (i5 == 16) {
                            vc2Var.u(this, 0.0f, 0.0f);
                            return;
                        } else {
                            vc2Var.a2(this, this.S3, this.T3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.fb.q0(this, this.h1, this.i1, false);
            } else if (this.O3 != -1 && (!this.z1 || (!this.H5 && (((s67Var = this.Q5) == null || !s67Var.D2(true)) && (!rha.x0 || !this.C1))))) {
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
        int alpha = brb.T2.getAlpha();
        float d2 = d2(f2);
        StaticLayout staticLayout = this.ta;
        id2 id2Var = this.vb;
        float f13 = 0.0f;
        if (staticLayout == null && !id2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = id2Var.i1;
            if (z8) {
                f5 = this.P9;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = id2Var.G;
            d = 1.0d;
            if (z9 && id2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && id2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && id2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.Lb || !id2Var.m1) && z8 && !z3) {
                float f15 = id2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = id2Var.L1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            n67 n67Var = this.L;
            if (n67Var != null) {
                m67 m67Var = n67Var.m;
                if (m67Var.j) {
                    f14 += m67Var.g;
                }
            }
            if (id2Var.x0) {
                f14 += this.xd;
            }
            boolean I3 = I3();
            s67 s67Var = this.Q5;
            if (I3) {
                if (s67Var.O5()) {
                    b2 = b2("drawableMsgStickerReplies");
                } else {
                    b2 = brb.b4;
                }
            } else if (!s67Var.O3()) {
                if (z) {
                    b2 = brb.R3;
                } else {
                    b2 = brb.Q3;
                }
            } else {
                b2 = b2("drawableMsgOutReplies");
            }
            float r2 = jg0.r(b2, f14, d2, brb.T2.getTextSize());
            if (z3) {
                f7 = id2Var.L1 * f12;
            } else if (z4) {
                f7 = (1.0f - id2Var.L1) * f12;
            } else {
                f7 = f12;
            }
            b2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, te4.e(hm.L(3.0f) + r2, this.ua, 2.0f, f14), b2.getBounds().centerY());
            }
            b2.draw(canvas);
            b2.setAlpha(255);
            if (id2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = r2;
                    brb.T2.setAlpha((int) ((1.0d - id2Var.L1) * alpha));
                    canvas.translate(f14 + f8 + hm.L(3.0f), d2);
                    id2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = r2;
                }
                brb.T2.setAlpha((int) (alpha * f7));
            } else {
                f8 = r2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + hm.L(3.0f), d2);
            StaticLayout staticLayout2 = this.ta;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = id2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.ta != null) {
                f13 = f8 + this.ua + hm.L(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (id2Var.G) {
                brb.T2.setAlpha(alpha);
            }
            id2Var.K = f14;
        }
        if (this.qa != null) {
            boolean z10 = id2Var.i1;
            if (z10) {
                f10 = this.P9;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.Lb || !id2Var.m1) && z10) {
                float f18 = id2Var.L;
                float f19 = id2Var.L1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            n67 n67Var2 = this.L;
            if (n67Var2 != null) {
                m67 m67Var2 = n67Var2.m;
                if (m67Var2.j) {
                    f17 += m67Var2.g;
                }
            }
            if (id2Var.x0) {
                f17 += this.xd;
            }
            boolean I32 = I3();
            s67 s67Var2 = this.Q5;
            if (I32) {
                if (s67Var2.O5()) {
                    b23 = b2("drawableMsgStickerViews");
                } else {
                    b23 = brb.a4;
                }
            } else if (!s67Var2.O3()) {
                if (z) {
                    b23 = brb.N3;
                } else {
                    b23 = brb.M3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                b23 = b2(str2);
            }
            float r3 = jg0.r(b23, f17, hm.L(1.5f) + d2, brb.T2.getTextSize() - hm.L(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((hm.L(3.0f) + b23.getIntrinsicWidth()) + this.ra) / 2.0f) + f17, b23.getBounds().centerY());
            }
            b23.setAlpha((int) (f12 * 255.0f));
            b23.draw(canvas);
            b23.setAlpha(255);
            if (id2Var.e2 != null) {
                canvas.save();
                brb.T2.setAlpha((int) ((d - id2Var.L1) * alpha));
                canvas.translate(f17 + r3 + hm.L(3.0f), d2);
                isa.f(canvas, id2Var.e2);
                canvas.restore();
                brb.T2.setAlpha((int) (alpha * id2Var.L1));
            }
            canvas.save();
            canvas.translate(f17 + r3 + hm.L(3.0f), d2);
            isa.f(canvas, this.qa);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.ra + r3 + hm.L(f6) + f13;
            if (id2Var.e2 != null) {
                brb.T2.setAlpha(alpha);
            }
            id2Var.M = f17;
        }
        boolean z11 = this.q6;
        if (!z11 && !id2Var.C) {
            return;
        }
        boolean z12 = id2Var.i1;
        if (z12) {
            f9 = this.P9;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = id2Var.C;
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
            float f21 = id2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f22 = id2Var.L1;
                f20 = (f20 * f22) + ((1.0f - f22) * f21);
            }
        }
        n67 n67Var3 = this.L;
        if (n67Var3 != null) {
            m67 m67Var3 = n67Var3.m;
            if (m67Var3.j) {
                f20 += m67Var3.g;
            }
        }
        if (id2Var.x0) {
            f20 += this.xd;
        }
        boolean I33 = I3();
        s67 s67Var3 = this.Q5;
        if (I33) {
            if (s67Var3.O5()) {
                b22 = b2("drawableMsgStickerPinned");
            } else {
                b22 = brb.Z3;
            }
        } else if (!s67Var3.O3()) {
            if (z) {
                b22 = brb.V3;
            } else {
                b22 = brb.U3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            b22 = b2(str);
        }
        if (id2Var.C) {
            boolean z14 = this.q6;
            float f23 = id2Var.L1;
            float f24 = f12 * 255.0f;
            if (z14) {
                b22.setAlpha((int) (f24 * f23));
                r = jg0.r(b22, f20, d2, brb.T2.getTextSize() + hm.L(1.0f));
            } else {
                b22.setAlpha((int) ((1.0f - f23) * f24));
                r = jg0.r(b22, f20, d2, brb.T2.getTextSize() + hm.L(1.0f));
            }
        } else {
            b22.setAlpha((int) (f12 * 255.0f));
            r = jg0.r(b22, f20, d2, brb.T2.getTextSize() + hm.L(1.0f));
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
        id2Var.D = f20;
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
        zn9 zn9Var;
        id2 id2Var;
        p67 p67Var;
        s67 s67Var;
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
        if ((!this.I5.isEmpty() || (this.w != null && (s67Var = this.Q5) != null && s67Var.D == 27)) && this.ob != f2) {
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
        s67 s67Var2 = this.Q5;
        if (s67Var2 != null && s67Var2.B2 != null) {
            int i11 = i - this.u0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.Q5.B2.size();
                id2Var = this.vb;
                if (i12 >= size || ((p67) this.Q5.B2.get(i12)).p(this.Q5.B2, id2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.Q5.B2.size()) {
                float p = ((p67) this.Q5.B2.get(i13)).p(this.Q5.B2, id2Var);
                float j = p67Var.f + p + p67Var.j(id2Var) + p67Var.h;
                float f3 = i11;
                if (q2(p, j, f3, i11 + i2)) {
                    if (i15 == -1) {
                        i15 = i13;
                    }
                    i14++;
                    i16 = i13;
                } else if (p > f3) {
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
                        cn cnVar = (cn) this.Na.a.get(i17);
                        if (cnVar != null && cnVar.n) {
                            float y = (0.0f - getY()) - cnVar.r;
                            float y2 = (this.n - getY()) - cnVar.r;
                            Rect rect = cnVar.e;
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
        s67 s67Var3 = this.Q5;
        if (s67Var3 != null && (zn9Var = s67Var3.y2) != null) {
            ArrayList arrayList = zn9Var.g;
            int i18 = i - this.u0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                vm9 vm9Var = (vm9) arrayList.get(i21);
                if (vm9Var.R || vm9Var.S) {
                    float f4 = vm9Var.N;
                    float f5 = i18 + i2;
                    if (q2(f4, vm9Var.H() + f4, i18, f5)) {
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
                ad2 ad2Var = (ad2) arrayList2.get(i24);
                int i25 = ad2Var.b + this.hb;
                if (q2(i25, i25 + ad2Var.c, this.Dc, i10 + this.Fc)) {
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
            if (Math.abs(this.g9 - Math.max(Math.min(hm.L(4.0f) + (-this.Ec), this.e9 - hm.L(42.0f)), hm.L(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        m79 m79Var = this.O;
        int i26 = m79Var.c;
        boolean q2 = q2(i26, i26 + m79Var.m, this.Dc, i9 + this.Fc);
        if (this.V4 != q2) {
            this.V4 = q2;
            invalidate();
        }
    }

    public final void E() {
        StaticLayout staticLayout;
        if (this.Q5.D == 20 && (staticLayout = this.ka) != null) {
            nm nmVar = this.U0;
            this.ia = bq1.z(nmVar.N0, staticLayout.getWidth(), 2.0f, this.N6);
            this.ja = bq1.z(nmVar.O0, this.ka.getHeight(), 2.0f, this.P6 + nmVar.M0);
        }
    }

    public final void E0(boolean z) {
        float f;
        s67 s67Var;
        s67 s67Var2;
        TLRPC.PhotoSize photoSize;
        String str;
        int i;
        RadialProgress2 radialProgress2;
        int i2;
        s67 s67Var3;
        if (this.fb != null && this.Q5.o4() && this.Q5.t2() && !this.Q5.l5() && !this.Q5.O0) {
            this.fb.T0(this);
            return;
        }
        s67 s67Var4 = this.Q5;
        if (s67Var4 != null && !s67Var4.M2()) {
            this.Q5.P = true;
        }
        int i3 = this.O3;
        RadialProgress2 radialProgress22 = this.R0;
        int i4 = this.a6;
        nm nmVar = this.U0;
        RadialProgress2 radialProgress23 = this.Q0;
        if (i3 == 0 && (!this.z1 || z)) {
            byte b = this.M1;
            if (b != 3 && b != 5 && (b != 7 || (s67Var3 = this.Q5) == null || !s67Var3.S4() || !this.Q5.z0)) {
                if (z) {
                    radialProgress22.o(false, 0.0f);
                } else {
                    radialProgress23.o(false, 0.0f);
                }
                if (this.e4 != null && (nmVar.E() || this.f4 == null)) {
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
                if (s67.Q5(this.Q5.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                s67 s67Var5 = this.Q5;
                int i5 = s67Var5.D;
                if (i5 != 1 && i5 != 20) {
                    if (i5 == 8) {
                        ad4.G(i4).X(this.N1, this.Q5, 2, 0);
                        if (this.Q5.H0 > 0) {
                            A0(this.N1);
                        }
                        radialProgress2 = radialProgress23;
                    } else if (this.Lb) {
                        if (s67Var5.k4()) {
                            ad4 G = ad4.G(i4);
                            TLRPC.Document F0 = this.Q5.F0();
                            s67 s67Var6 = this.Q5;
                            if (s67.Q5(s67Var6.k)) {
                                i2 = 2;
                            } else {
                                i2 = 1;
                            }
                            G.X(F0, s67Var6, 2, i2);
                            radialProgress2 = radialProgress23;
                        } else {
                            s67 s67Var7 = this.Q5;
                            s67Var7.h0 = 2.0f;
                            TLRPC.Document F02 = s67Var7.F0();
                            nmVar.r = true;
                            String str2 = str;
                            radialProgress2 = radialProgress23;
                            nmVar.Z(ep5.b(F02), null, ep5.f(photoSize, F02), str2, null, F02.size, null, this.Q5, 0);
                        }
                        this.yb = true;
                        invalidate();
                    } else {
                        radialProgress2 = radialProgress23;
                        if (i5 == 9) {
                            ad4.G(i4).X(this.N1, this.Q5, 2, 0);
                            if (this.Q5.H0 > 0) {
                                A0(this.N1);
                            }
                        } else {
                            byte b2 = this.M1;
                            if (b2 == 4) {
                                ad4.G(i4).X(this.N1, this.Q5, 1, i);
                                s67 s67Var8 = this.Q5;
                                if (s67Var8.H0 > 0) {
                                    A0(s67Var8.F0());
                                }
                            } else if (i5 == 0 && b2 != 0) {
                                if (b2 == 2) {
                                    nmVar.r = true;
                                    nmVar.Z(ep5.b(this.N1), null, ep5.c(this.e4, this.N1), this.i4, null, this.N1.size, null, this.Q5, i);
                                    s67 s67Var9 = this.Q5;
                                    s67Var9.h0 = 2.0f;
                                    if (s67Var9.H0 > 0) {
                                        A0(s67Var9.F0());
                                    }
                                } else if (b2 == 1) {
                                    ad4.G(i4).X(this.N1, this.Q5, 2, 0);
                                } else if (b2 == 8) {
                                    nmVar.Z(ep5.b(this.N1), this.h4, ep5.c(this.e4, this.N1), "b1", null, 0L, "jpg", this.Q5, 1);
                                }
                            } else {
                                nmVar.r = true;
                                nmVar.Z(ep5.f(this.e4, this.d4), this.h4, ep5.f(this.f4, this.d4), this.i4, this.g4, 0L, null, this.Q5, 0);
                            }
                        }
                    }
                } else {
                    radialProgress2 = radialProgress23;
                    nmVar.r = true;
                    nmVar.Z(ep5.f(this.e4, this.d4), this.h4, ep5.f(this.f4, this.d4), this.i4, this.g4, this.e4.size, null, this.Q5, i);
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
                ad4.G(i4).X(this.N1, this.Q5, 2, 0);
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
            nmVar.r = false;
            byte b3 = this.M1;
            if (b3 != 3 && b3 != 5 && (b3 != 7 || (s67Var2 = this.Q5) == null || !s67Var2.S4())) {
                if (this.Q5.N3() && !this.z1 && (this.Q5.n4() || this.Q5.Y2())) {
                    if (radialProgress23.i.q != 6) {
                        this.fb.v1(this);
                        return;
                    }
                    return;
                }
                s67 s67Var10 = this.Q5;
                s67Var10.l1 = true;
                byte b4 = this.M1;
                if (b4 != 2 && b4 != 4 && b4 != 1 && b4 != 8) {
                    int i6 = s67Var10.D;
                    if (i6 != 0 && i6 != 1 && i6 != 20 && i6 != 8 && i6 != 5) {
                        if (i6 == 9) {
                            ad4.G(i4).f(this.Q5.F0());
                        }
                    } else {
                        dp5 z2 = dp5.z();
                        String str3 = nmVar.R;
                        if (str3 != null) {
                            z2.s.c(new go5(z2, str3, (byte) 3));
                        }
                        nmVar.c();
                    }
                } else {
                    ad4.G(i4).f(this.N1);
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
            s67 s67Var11 = this.Q5;
            if (s67Var11 != null && s67Var11.D == 23) {
                this.fb.q0(this, 0.0f, 0.0f, false);
            } else if (this.M1 == 7 && s67Var11 != null && s67Var11.S4()) {
                if (this.X3 == 0) {
                    ad4.G(i4).X(this.N1, this.Q5, 2, 0);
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
                        s67 s67Var12 = MediaController.z().v0;
                        if (s67Var12 == null || !s67Var12.g4()) {
                            nmVar.u0 = true;
                            nmVar.w0(false);
                        }
                    } else {
                        nmVar.u0 = true;
                        nmVar.w0(false);
                    }
                    this.Q5.h0 = 0.0f;
                    this.O3 = -1;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    return;
                }
                radialProgress23.o(false, 0.0f);
                ad4.G(i4).X(this.N1, this.Q5, 2, 0);
                this.Q5.l1 = false;
                this.O3 = 4;
                radialProgress23.setIcon(getIconForCurrentState(), true, true);
                invalidate();
            }
        } else if (i3 != 3 && i3 != 0) {
            if (i3 == 4) {
                byte b6 = this.M1;
                if (b6 == 3 || b6 == 5 || (b6 == 7 && (s67Var = this.Q5) != null && s67Var.S4())) {
                    if ((this.Q5.N3() && (this.Q5.n4() || this.Q5.Y2())) || this.Q5.m4()) {
                        vc2 vc2Var = this.fb;
                        if (vc2Var != null && radialProgress23.i.q != 6) {
                            vc2Var.v1(this);
                            return;
                        }
                        return;
                    }
                    this.Q5.l1 = true;
                    ad4.G(i4).f(this.N1);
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
            vc2 vc2Var2 = this.fb;
            if (vc2Var2 != null) {
                vc2Var2.q0(this, f, f, false);
            }
        }
    }

    public final void E1(Canvas canvas, float f, Runnable runnable) {
        s57 s57Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        s67 s67Var = this.Q5;
        if (s67Var != null && s67Var.R4()) {
            RadialProgress2 radialProgress2 = this.Q0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            xn6 xn6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((hm.U1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * hm.L(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((hm.U1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * hm.L(22.6274f)) + rectF2.centerY();
            RectF rectF3 = hm.P;
            rectF3.set(rectF2);
            rectF3.inset(-hm.L(1.0f), -hm.L(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (A2()) {
                s57Var = this.M6;
            } else {
                s57Var = this.L6;
            }
            xn6Var.B = s57Var;
            radialProgress2.j.B = s57Var;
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
                canvas2.scale(f4, f4, rectF2.centerX(), hm.R1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.b1 == null) {
                    q49 q49Var = new q49(2131624022, hm.L(32.0f), hm.L(32.0f), true, null);
                    this.b1 = q49Var;
                    q49Var.M(this);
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
                    i2 = brb.v0(i3, this.dc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.c1.setColor(i2);
                this.e1.setColor(i2);
                xn6Var.a(false);
                this.c1.setShader(xn6Var.d.getShader());
                this.e1.setShader(xn6Var.d.getShader());
                rectF3.set(this.b1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.c1);
                this.b1.l(canvas, this.d1, false, 0L, 0);
                canvas.restore();
                canvas.restore();
                this.e1.setAlpha((int) (255.0f * f3));
                this.e1.setStrokeWidth(hm.L(1.66f));
                RectF rectF4 = this.c4;
                rectF4.set(rectF2);
                rectF4.inset(hm.L(3.0f), hm.L(3.0f));
                q1a q1aVar = this.E4;
                canvas.drawArc(rectF4, -90.0f, (1.0f - q1aVar.K) * (-360.0f), false, this.e1);
                vvb vvbVar = this.m5;
                if (vvbVar == null) {
                    vvbVar = new vvb();
                    this.m5 = vvbVar;
                }
                vvbVar.a((1.0f - q1aVar.K) * (-360.0f), f3, canvas, this.e1, rectF4);
                canvas2 = canvas;
            } else {
                q49 q49Var2 = this.b1;
                if (q49Var2 != null) {
                    q49Var2.x(true);
                    this.b1 = null;
                    if (this.m5 != null) {
                        this.m5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, hm.L((f * 1.5f) + 10.0f) * f, this.a1);
            canvas2.restore();
            if (this.Z0 == null) {
                qc1 qc1Var = new qc1(3);
                this.Z0 = qc1Var;
                z = false;
                qc1Var.g(-1, 0, 0);
                qc1 qc1Var2 = this.Z0;
                qc1Var2.i = 14.0f;
                qc1Var2.e(10.0f);
                this.Z0.a.setStrokeWidth(hm.N(1.5f));
                z2 = true;
                this.Z0.f(1, false, false);
                this.Z0.j = -hm.N(0.33f);
                this.Z0.k = hm.N(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            qc1 qc1Var3 = this.Z0;
            qc1Var3.i = f * 14.0f;
            qc1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - hm.L(10.0f), sin - hm.L(10.0f), hm.L(10.0f) + cos, hm.L(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, hm.L(10.0f) * f, paint);
            qc1 qc1Var4 = this.Z0;
            if (hm.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            qc1Var4.d(z2);
            qc1 qc1Var5 = this.Z0;
            qc1Var5.n = cos;
            qc1Var5.o = sin;
            qc1Var5.b(canvas2, f);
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

    public final void E3(int r21, defpackage.s67 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.E3(int, s67):void");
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
            s67 s67Var = this.Q5;
            if (s67Var != null && !s67Var.M2()) {
                this.Q5.P = true;
            }
            byte b = this.M1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    A0(this.N1);
                    ad4 G = ad4.G(i4);
                    TLRPC.Document document = this.N1;
                    s67 s67Var2 = this.Q5;
                    if (s67.Q5(s67Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    G.X(document, s67Var2, 2, i2);
                    this.Q5.l1 = false;
                }
            } else {
                ad4 G2 = ad4.G(i4);
                TLRPC.Document document2 = this.N1;
                s67 s67Var3 = this.Q5;
                if (s67.Q5(s67Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                G2.X(document2, s67Var3, 2, i);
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
            ad4.G(i4).f(this.N1);
            radialProgress2.k(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final lc2 F1() {
        lc2 lc2Var = this.K4;
        if (lc2Var == null) {
            lc2 lc2Var2 = new lc2(this);
            this.K4 = lc2Var2;
            return lc2Var2;
        }
        return lc2Var;
    }

    public final void F3() {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.Q5.O3()) {
            TextPaint textPaint = brb.o2;
            int i5 = brb.Wc;
            textPaint.setColor(brb.v0(i5, this.dc));
            brb.x2.setColor(brb.v0(i5, this.dc));
            brb.p2.setColor(brb.v0(i5, this.dc));
            brb.q2.setColor(brb.v0(i5, this.dc));
            brb.r2.setColor(brb.v0(i5, this.dc));
            TextPaint textPaint2 = brb.x2;
            TextPaint textPaint3 = brb.Z2;
            TextPaint textPaint4 = brb.a3;
            TextPaint textPaint5 = brb.o2;
            TextPaint textPaint6 = brb.p2;
            TextPaint textPaint7 = brb.q2;
            TextPaint textPaint8 = brb.r2;
            int v0 = brb.v0(brb.Yc, this.dc);
            textPaint8.linkColor = v0;
            textPaint7.linkColor = v0;
            textPaint6.linkColor = v0;
            textPaint5.linkColor = v0;
            textPaint4.linkColor = v0;
            textPaint3.linkColor = v0;
            textPaint2.linkColor = v0;
        } else {
            TextPaint textPaint9 = brb.o2;
            int i6 = brb.Vc;
            textPaint9.setColor(brb.v0(i6, this.dc));
            brb.x2.setColor(brb.v0(i6, this.dc));
            brb.p2.setColor(brb.v0(i6, this.dc));
            brb.q2.setColor(brb.v0(i6, this.dc));
            brb.r2.setColor(brb.v0(i6, this.dc));
            TextPaint textPaint10 = brb.x2;
            TextPaint textPaint11 = brb.Z2;
            TextPaint textPaint12 = brb.a3;
            TextPaint textPaint13 = brb.o2;
            TextPaint textPaint14 = brb.p2;
            TextPaint textPaint15 = brb.q2;
            TextPaint textPaint16 = brb.r2;
            int v02 = brb.v0(brb.Xc, this.dc);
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
            rc2 rc2Var = this.D4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.Q5.O3()) {
                        int v03 = brb.v0(brb.nc, this.dc);
                        int v04 = brb.v0(brb.oc, this.dc);
                        int i7 = brb.qc;
                        rc2Var.f(v03, v04, brb.v0(i7, this.dc), brb.v0(i7, this.dc), brb.v0(brb.pc, this.dc));
                    } else if (this.R1 && this.o8 != null) {
                        int b2 = brb.b(brb.v0(brb.le, this.dc), this.o8.h());
                        int b3 = brb.b(brb.v0(brb.me, this.dc), this.o8.h());
                        int i8 = brb.oe;
                        rc2Var.f(b2, b3, brb.b(brb.v0(i8, this.dc), this.o8.h()), brb.b(brb.v0(i8, this.dc), this.o8.h()), brb.b(brb.v0(brb.ne, this.dc), this.o8.h()));
                    } else {
                        int v05 = brb.v0(brb.le, this.dc);
                        int v06 = brb.v0(brb.me, this.dc);
                        int i9 = brb.oe;
                        rc2Var.f(v05, v06, brb.v0(i9, this.dc), brb.v0(i9, this.dc), brb.v0(brb.ne, this.dc));
                    }
                }
            } else {
                boolean O3 = this.Q5.O3();
                q1a q1aVar = this.E4;
                if (O3) {
                    int v07 = brb.v0(brb.rc, this.dc);
                    int v08 = brb.v0(brb.tc, this.dc);
                    int v09 = brb.v0(brb.sc, this.dc);
                    q1aVar.p = v07;
                    q1aVar.q = v08;
                    q1aVar.r = v09;
                    int v010 = brb.v0(brb.nc, this.dc);
                    int v011 = brb.v0(brb.oc, this.dc);
                    int i10 = brb.qc;
                    rc2Var.f(v010, v011, brb.v0(i10, this.dc), brb.v0(i10, this.dc), brb.v0(brb.pc, this.dc));
                } else if (this.R1 && this.o8 != null) {
                    int b4 = brb.b(brb.v0(brb.pe, this.dc), this.o8.h());
                    int b5 = brb.b(brb.v0(brb.re, this.dc), this.o8.h());
                    int b6 = brb.b(brb.v0(brb.qe, this.dc), this.o8.h());
                    q1aVar.p = b4;
                    q1aVar.q = b5;
                    q1aVar.r = b6;
                    int b7 = brb.b(brb.v0(brb.le, this.dc), this.o8.h());
                    int b8 = brb.b(brb.v0(brb.me, this.dc), this.o8.h());
                    int i11 = brb.oe;
                    rc2Var.f(b7, b8, brb.b(brb.v0(i11, this.dc), this.o8.h()), brb.b(brb.v0(i11, this.dc), this.o8.h()), brb.b(brb.v0(brb.ne, this.dc), this.o8.h()));
                } else {
                    int v012 = brb.v0(brb.pe, this.dc);
                    int v013 = brb.v0(brb.re, this.dc);
                    int v014 = brb.v0(brb.qe, this.dc);
                    q1aVar.p = v012;
                    q1aVar.q = v013;
                    q1aVar.r = v014;
                    int v015 = brb.v0(brb.le, this.dc);
                    int v016 = brb.v0(brb.me, this.dc);
                    int i12 = brb.oe;
                    rc2Var.f(v015, v016, brb.v0(i12, this.dc), brb.v0(i12, this.dc), brb.v0(brb.ne, this.dc));
                }
            }
        }
        s67 s67Var = this.Q5;
        if (s67Var.D == 5) {
            TextPaint textPaint17 = brb.T2;
            if (v2()) {
                if (this.Q5.O3()) {
                    i3 = brb.jc;
                } else {
                    i3 = brb.ee;
                }
            } else {
                i3 = brb.Zc;
            }
            int v017 = brb.v0(i3, this.dc);
            boolean A2 = A2();
            s67 s67Var2 = this.Q5;
            if (A2) {
                if (s67Var2.O3()) {
                    i4 = brb.ec;
                } else {
                    i4 = brb.fe;
                }
            } else if (s67Var2.O3()) {
                i4 = brb.jc;
            } else {
                i4 = brb.ee;
            }
            textPaint17.setColor(co2.f(getVideoTranscriptionProgress(), v017, brb.v0(i4, this.dc)));
        } else if (this.C6) {
            if (s67Var.O5()) {
                brb.T2.setColor(brb.v0(brb.Zc, this.dc));
            } else {
                brb.T2.setColor(brb.v0(brb.be, this.dc));
            }
        } else if (s67Var.O3()) {
            TextPaint textPaint18 = brb.T2;
            if (A2()) {
                i2 = brb.ec;
            } else {
                i2 = brb.jc;
            }
            textPaint18.setColor(brb.v0(i2, this.dc));
        } else {
            TextPaint textPaint19 = brb.T2;
            if (A2()) {
                i = brb.fe;
            } else {
                i = brb.ee;
            }
            textPaint19.setColor(brb.v0(i, this.dc));
        }
    }

    public final void G0() {
        s67 s67Var = this.Q5;
        if (s67Var != null) {
            s67Var.L0 = !s67Var.L0;
            vc2 vc2Var = this.fb;
            if (vc2Var != null) {
                vc2Var.l1(this, true);
            }
        }
    }

    public final ed2 G1() {
        ed2 ed2Var = this.Y0;
        if (ed2Var == null) {
            ed2 ed2Var2 = new ed2(this);
            this.Y0 = ed2Var2;
            return ed2Var2;
        }
        return ed2Var;
    }

    public final boolean G2() {
        if (this.R5 != null) {
            return this.W5;
        }
        return this.I;
    }

    public final boolean G3() {
        n67 n67Var;
        s67 s67Var = this.Q5;
        if (s67Var != null && !s67Var.t1 && !s67Var.q4()) {
            k67 k67Var = this.M;
            if ((k67Var == null || ((n67Var = this.L) != null && n67Var.i && (k67Var.l & 8) == 0)) && !this.vb.x0) {
                if (!this.y || !s67.Q4(this.Q5.k)) {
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
        vc2 vc2Var;
        hg0 hg0Var;
        boolean z = false;
        if (this.m9 != null && (rectF = this.p9) != null && (this.wa != null || this.xa != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.m9.getText());
                ln0[] ln0VarArr = (ln0[]) spannableString.getSpans(0, spannableString.length(), ln0.class);
                if (contains && ln0VarArr != null && ln0VarArr.length > 0) {
                    z = true;
                }
                this.X2 = z;
                if (z && (hg0Var = this.Z2) != null) {
                    hg0Var.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.Z2.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.X2 && (vc2Var = this.fb) != null) {
                    vc2Var.k(this);
                }
                hg0 hg0Var2 = this.Z2;
                if (hg0Var2 != null) {
                    hg0Var2.setState(StateSet.NOTHING);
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
        id2 id2Var = this.vb;
        if (id2Var.x0) {
            if (id2Var.D0) {
                f4 -= getTranslationY();
                f3 = id2Var.h0;
            } else if (id2Var.t0) {
                float f6 = id2Var.L1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (id2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * id2Var.s0);
            } else if (!s67.Q4(this.Q5.k) || !TextUtils.isEmpty(this.Q5.z)) {
                f3 = id2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (id2Var.b1) {
            float f11 = id2Var.L1;
            if (f11 != 1.0f) {
                q67 q67Var = id2Var.c1;
                if (q67Var != null) {
                    arrayList = q67Var.e;
                } else {
                    arrayList = null;
                }
                dn dnVar = id2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (q67Var != null) {
                    f2 = q67Var.d;
                } else {
                    f2 = 0.0f;
                }
                I0(f8, f9, canvas, arrayList, dnVar, false, f12, f2, true);
                q67 q67Var2 = this.m3;
                if (q67Var2 != null) {
                    arrayList2 = q67Var2.e;
                }
                ArrayList arrayList3 = arrayList2;
                dn dnVar2 = this.Na;
                float f13 = f * id2Var.L1;
                if (q67Var2 != null) {
                    f10 = q67Var2.d;
                }
                I0(f8, f9, canvas, arrayList3, dnVar2, true, f13, f10, true);
                return;
            }
        }
        q67 q67Var3 = this.m3;
        if (q67Var3 != null) {
            arrayList2 = q67Var3.e;
        }
        ArrayList arrayList4 = arrayList2;
        dn dnVar3 = this.Na;
        if (q67Var3 != null) {
            f10 = q67Var3.d;
        }
        I0(f8, f9, canvas, arrayList4, dnVar3, true, f, f10, true);
    }

    public final boolean H1(yc2 yc2Var, d86 d86Var, Layout layout, int i) {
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
                    yc2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (yc2Var.b != i) {
            return false;
        }
        d86Var.rewind();
        int spanStart = spanned.getSpanStart(this.A4);
        int spanEnd = spanned.getSpanEnd(this.A4);
        d86Var.c = true;
        d86Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, d86Var);
        d86Var.a();
        this.y4.k();
        return true;
    }

    public final boolean H2() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message;
        s67 s67Var = this.Q5;
        if (!s67Var.l2) {
            if (s67.B0(s67Var.k) != 489000 || (message = this.Q5.k) == null || message.fwd_from == null) {
                if (!this.Q5.q4() && !this.Q5.v3()) {
                    if (!this.g6 || this.v6) {
                        TLRPC.Message message2 = this.Q5.k;
                        if (message2 == null || (messageFwdHeader = message2.fwd_from) == null || (peer = messageFwdHeader.from_id) == null || message2.via_bot_id == 0 || fh3.n(peer) != fh3.n(this.Q5.k.peer_id)) {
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
                s67 s67Var = this.Q5;
                if (s67Var != null) {
                    if (!s67Var.j2 && !s67Var.q4()) {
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
        vc2 vc2Var;
        if (this.m9 == null || (vc2Var = this.fb) == null || !vc2Var.b()) {
            return false;
        }
        boolean contains = this.n9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.o9 == null) {
            this.o9 = new v51(this);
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

    public final void I0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.dn r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.I0(float, float, android.graphics.Canvas, java.util.ArrayList, dn, boolean, float, float, boolean):void");
    }

    public final boolean I1(yc2 yc2Var, d86 d86Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (H1(yc2Var, d86Var, ((p67) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean I2(s67 s67Var) {
        TLRPC.MessageFwdHeader messageFwdHeader = s67Var.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
            vc2 vc2Var = this.fb;
            if (vc2Var == null || vc2Var.M()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean I3() {
        s67 s67Var;
        s67 s67Var2;
        byte b = this.Ib;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!v2()) {
            if (!g4() && ((!this.C6 || ((this.m3 != null && !this.w1) || (!this.O.p && ((s67Var2 = this.Q5) == null || (!s67Var2.M2() && !this.Q5.g4()))))) && ((s67Var = this.Q5) == null || s67Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    public final boolean J(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.J(android.view.MotionEvent):boolean");
    }

    public final void J0(Canvas canvas, float f) {
        zk7 zk7Var;
        s67 s67Var = this.Q5;
        if (s67Var != null && !s67Var.q4()) {
            float f2 = this.u0;
            id2 id2Var = this.vb;
            if (id2Var.m2) {
                float f3 = id2Var.o2;
                float f4 = id2Var.L1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (id2Var.L1 != 1.0f && id2Var.H0 && ((zk7Var = this.Nc) == null || !zk7Var.h)) {
                canvas.save();
                s57 s57Var = this.L6;
                if (s57Var != null) {
                    Rect bounds = s57Var.getBounds();
                    if (this.Q5.O3() && !this.C6 && !this.G) {
                        canvas.clipRect(hm.L(4.0f) + bounds.left, hm.L(4.0f) + bounds.top, bounds.right - hm.L(10.0f), bounds.bottom - hm.L(4.0f));
                    } else {
                        canvas.clipRect(hm.L(4.0f) + bounds.left, hm.L(4.0f) + bounds.top, bounds.right - hm.L(4.0f), bounds.bottom - hm.L(4.0f));
                    }
                }
                I0(this.o0, f5, canvas, id2Var.I0, id2Var.P0, false, (1.0f - id2Var.L1) * f, this.Q5.x2, false);
                s67 s67Var2 = this.Q5;
                I0(this.o0, f5, canvas, s67Var2.B2, this.Na, true, f * id2Var.L1, s67Var2.x2, false);
                canvas.restore();
            } else {
                s67 s67Var3 = this.Q5;
                I0(this.o0, f5, canvas, s67Var3.B2, this.Na, true, f, s67Var3.x2, false);
            }
        }
        if (G3()) {
            H0(canvas, f);
        }
    }

    public final void J1() {
        s67 s67Var = this.R5;
        if (s67Var == null) {
            s67Var = this.Q5;
        }
        s67 s67Var2 = s67Var;
        this.Q5 = null;
        z3(s67Var2, this.L, this.G, this.F, this.H, false);
    }

    public final boolean J2(defpackage.s67 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.J2(s67):boolean");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.K(android.view.MotionEvent):boolean");
    }

    public final void K0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.K0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final boolean K2() {
        if (this.R5 != null) {
            return this.U5;
        }
        return this.G;
    }

    public final void K3() {
        nm nmVar = this.U0;
        L3((nmVar.N0 / 2.0f) + nmVar.L0, (nmVar.O0 / 2.0f) + nmVar.M0);
    }

    public final boolean L(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.x7) {
            int x = (int) motionEvent.getX();
            int P1 = (int) P1(motionEvent);
            k67 k67Var = this.M;
            if (k67Var != null) {
                int i = k67Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof bd2)) {
                            bd2 bd2Var = (bd2) childAt;
                            if (bd2Var.x7 && bd2Var.L == this.L) {
                                int i3 = bd2Var.M.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - bd2Var.getLeft(), (P1(motionEvent) + getTop()) - bd2Var.getTop(), 0);
                                    boolean L = bd2Var.L(obtain);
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
                    vc2 vc2Var = this.fb;
                    if (vc2Var != null) {
                        if (this.u6) {
                            vc2Var.Z0(this);
                        } else {
                            vc2Var.C0(this);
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
        s67 s67Var;
        if (this.ec && (s67Var = this.Q5) != null && s67Var.O3() && brb.v0(brb.ub, this.dc) != 0) {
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
        bd2 bd2Var;
        nm nmVar = this.U0;
        this.ca = (float) Math.sqrt(Math.pow(nmVar.O0, 2.0d) + Math.pow(nmVar.N0, 2.0d));
        s67 s67Var = this.Q5;
        if (!s67Var.O0 && this.Z9 == 0.0f) {
            if (s67Var.D == 3) {
                s67Var.M1 = true;
                s67Var.Q0 = true;
                bd2Var = this;
                bd2Var.y3(s67Var, this.L, this.G, this.F, this.H, this.I);
                s67 s67Var2 = bd2Var.Q5;
                s67Var2.Q0 = false;
                s67Var2.M1 = false;
                if (bd2Var.L != null) {
                    bd2Var.Q0.o(false, 0.0f);
                }
            } else {
                bd2Var = this;
            }
            bd2Var.aa = f;
            bd2Var.ba = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(owe.a(bd2Var.ca * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(r53.j);
            duration.addUpdateListener(new ft1(bd2Var, (byte) 7));
            duration.addListener(new uc2(bd2Var, (byte) 0));
            duration.start();
        }
    }

    public final boolean M(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.Q5.D == 12) {
            cd2 cd2Var = this.w2;
            if (cd2Var == null) {
                cd2Var = new cd2(this);
                this.w2 = cd2Var;
            }
            bd2 bd2Var = cd2Var.a;
            s67 s67Var = bd2Var.Q5;
            int[] iArr = bd2Var.N2;
            Drawable[] drawableArr = bd2Var.J2;
            if (s67Var.D == 12) {
                int x = (int) motionEvent.getX();
                int P1 = (int) bd2Var.P1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = cd2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < cd2Var.g.size(); i++) {
                            xc2 xc2Var = (xc2) cd2Var.g.get(i);
                            float f = x;
                            float f2 = P1;
                            if (xc2Var.e.contains(f, f2)) {
                                v51 v51Var = xc2Var.f;
                                if (v51Var == null) {
                                    v51Var = new v51(bd2Var);
                                    xc2Var.f = v51Var;
                                }
                                v51Var.c(true);
                                hg0 hg0Var = xc2Var.g;
                                if (hg0Var != null) {
                                    hg0Var.setHotspot(f, f2);
                                    xc2Var.g.setState(iArr);
                                }
                                bd2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = P1;
                    if (bd2Var.v2.contains(f3, f4)) {
                        cd2Var.h = true;
                        bd2Var.Ta.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        bd2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (cd2Var.h) {
                        if (bd2Var.fb != null) {
                            ArrayList arrayList2 = cd2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                bd2Var.fb.q1(bd2Var, ((xc2) cd2Var.g.get(0)).a);
                            } else {
                                bd2Var.fb.q1(bd2Var, 5);
                            }
                        }
                        bd2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        cd2Var.h = false;
                        bd2Var.Ta.c(false);
                        bd2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = cd2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < cd2Var.g.size(); i2++) {
                            xc2 xc2Var2 = (xc2) cd2Var.g.get(i2);
                            v51 v51Var2 = xc2Var2.f;
                            if (v51Var2 != null && v51Var2.i) {
                                vc2 vc2Var = bd2Var.fb;
                                if (vc2Var != null) {
                                    vc2Var.q1(bd2Var, xc2Var2.a);
                                }
                                hg0 hg0Var2 = xc2Var2.g;
                                if (hg0Var2 != null) {
                                    hg0Var2.setState(StateSet.NOTHING);
                                }
                                xc2Var2.f.c(false);
                                bd2Var.playSoundEffect(0);
                                bd2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (cd2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, P1);
                        return false;
                    }
                    ArrayList arrayList4 = cd2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= cd2Var.g.size()) {
                                break;
                            }
                            xc2 xc2Var3 = (xc2) cd2Var.g.get(i3);
                            v51 v51Var3 = xc2Var3.f;
                            if (v51Var3 != null && v51Var3.i) {
                                hg0 hg0Var3 = xc2Var3.g;
                                if (hg0Var3 != null) {
                                    hg0Var3.setHotspot(x, P1);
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

    public final boolean M0(android.graphics.Canvas r44, boolean r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.M0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final boolean M2() {
        if (this.Lb && this.Mb) {
            return true;
        }
        return false;
    }

    public final boolean M3() {
        vc2 vc2Var;
        if (getCurrentMessagesGroup() == null && (vc2Var = this.fb) != null && vc2Var.l2() != null && this.fb.l2().y(this.Q5)) {
            return true;
        }
        return false;
    }

    @Override
    public final void N(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.N(java.lang.String):void");
    }

    public void N0(Canvas canvas) {
        if (!this.Q5.O0 && this.Z9 != 1.0f) {
            nm nmVar = this.U0;
            int[] iArr = nmVar.X0;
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
            RectF rectF = hm.P;
            rectF.set(nmVar.L0, nmVar.M0, nmVar.w(), nmVar.x());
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
                nmVar.h(canvas, null);
            } else {
                float f5 = nmVar.L0;
                float f6 = nmVar.M0;
                float f7 = nmVar.N0;
                float f8 = nmVar.O0;
                ImageReceiver imageReceiver = this.V0;
                imageReceiver.i0(f5, f6, f7, f8);
                imageReceiver.s0(nmVar.X0);
                imageReceiver.h(canvas, null);
            }
            O0(canvas);
            canvas.restore();
        }
    }

    public final boolean N2() {
        s67 s67Var = this.Q5;
        if (s67Var != null && s67Var.R4()) {
            return false;
        }
        return true;
    }

    public final boolean O(MotionEvent motionEvent) {
        float f;
        vc2 vc2Var;
        s67 s67Var = this.Q5;
        if (s67Var == null || s67Var.M0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.j0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float L = timeX - hm.L(f);
        float f3 = this.N9;
        if (this.Q5.B0) {
            f2 = 1.0f - this.k4;
        }
        int L2 = ((int) ((f3 * f2) + L)) - hm.L(2.0f);
        int timeY = ((int) getTimeY()) - hm.L(2.0f);
        RectF rectF = hm.P;
        rectF.set(L2, timeY, hm.L(16.0f) + L2 + this.N9, hm.L(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), P1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.l0 == null) {
                    this.l0 = new v51(this);
                }
                this.tc = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.tc = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.tc && (vc2Var = this.fb) != null) {
                vc2Var.e2(this);
            }
            this.tc = false;
        } else if (motionEvent.getAction() == 3) {
            this.tc = false;
        }
        v51 v51Var = this.l0;
        if (v51Var != null) {
            v51Var.c(this.tc);
        }
        return this.tc;
    }

    public void O0(Canvas canvas) {
        if (this.da == null) {
            return;
        }
        canvas.save();
        nm nmVar = this.U0;
        canvas.translate(nmVar.L0, nmVar.M0);
        this.da.c(canvas, this, (int) nmVar.N0, (int) nmVar.O0, nmVar.getAlpha(), this.Uc);
        canvas.restore();
        invalidate();
    }

    public final s57 O1(boolean z) {
        boolean z2;
        if (z) {
            k67 k67Var = this.M;
            if (k67Var != null && (k67Var.l & 8) == 0 && this.L.i && !this.K) {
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
                this.L6 = (s57) b2("drawableMsgIn");
            } else {
                this.L6 = (s57) b2("drawableMsgInMedia");
            }
        }
        this.L6.f();
        return this.L6;
    }

    public final boolean O2() {
        s67 s67Var;
        if (this.Y6 && (s67Var = this.Q5) != null && !s67Var.O3() && this.M == null && !v2()) {
            return true;
        }
        return false;
    }

    public final boolean P(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.T1) {
            ed2 G1 = G1();
            bd2 bd2Var = G1.a;
            boolean z = bd2Var.T1;
            ArrayList arrayList = bd2Var.I5;
            k86 k86Var = bd2Var.u4;
            if (z) {
                int x = (int) motionEvent.getX();
                int P1 = (int) bd2Var.P1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (bd2Var.O1 && bd2Var.y1 && bd2Var.O3 != -1 && x >= (i2 = bd2Var.K3) && x <= hm.L(48.0f) + i2 && P1 >= (i3 = bd2Var.L3) && P1 <= hm.L(48.0f) + i3 && bd2Var.Q0.i.q != 4) {
                        bd2Var.P3 = true;
                        bd2Var.invalidate();
                        return true;
                    } else if (bd2Var.O1 && bd2Var.U0.H(x, P1)) {
                        G1.v = true;
                        return true;
                    } else if (bd2Var.p2 == null || P1 < bd2Var.Y1) {
                        return false;
                    } else {
                        try {
                            int L = x - ((bd2Var.p0 + hm.L(10.0f)) + bd2Var.a2);
                            int i4 = P1 - bd2Var.Y1;
                            int lineForVertical = bd2Var.p2.getLineForVertical(i4);
                            float f = L;
                            int offsetForHorizontal = bd2Var.p2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = bd2Var.p2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + bd2Var.p2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) bd2Var.Q5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof fbc) && !fbc.h) || hm.A1()) {
                                return false;
                            }
                            o86 o86Var = bd2Var.r4;
                            if (o86Var == null || o86Var.i != clickableSpanArr[0]) {
                                k86Var.l(o86Var, true);
                                o86 o86Var2 = new o86(clickableSpanArr[0], bd2Var.dc, f, i4, 0);
                                bd2Var.r4 = o86Var2;
                                if (bd2Var.Q5.O3()) {
                                    i = brb.Dc;
                                } else {
                                    i = brb.Ce;
                                }
                                o86Var2.d(brb.v0(i, bd2Var.dc));
                                bd2Var.y0 = -10;
                                bd2Var.v4 = 2;
                                try {
                                    d86 b = bd2Var.r4.b();
                                    int[] Z1 = Z1(spannable, bd2Var.r4.i);
                                    b.d(bd2Var.p2, Z1[0], 0.0f);
                                    bd2Var.p2.getSelectionPath(Z1[0], Z1[1], b);
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                                k86Var.a(bd2Var.r4, 2);
                            }
                            bd2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (bd2Var.v4 != 2 && !G1.v && !bd2Var.P3) {
                        bd2Var.i3(2);
                        return false;
                    } else if (bd2Var.P3) {
                        bd2Var.P3 = false;
                        bd2Var.playSoundEffect(0);
                        bd2Var.E0(false);
                        bd2Var.invalidate();
                        return false;
                    } else {
                        o86 o86Var3 = bd2Var.r4;
                        if (o86Var3 != null) {
                            CharacterStyle characterStyle = o86Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                m11.u(bd2Var.getContext(), ((URLSpan) bd2Var.r4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(bd2Var);
                            }
                            bd2Var.i3(2);
                            return false;
                        }
                        G1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            wp0 wp0Var = (wp0) arrayList.get(i5);
                            if (ekb.c(wp0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                bd2Var.playSoundEffect(0);
                                bd2Var.fb.I0(bd2Var, wp0Var.i);
                                bd2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        bd2Var.i3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean P0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        s67 s67Var;
        vc2 vc2Var;
        String str;
        boolean c = ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.a6;
        if (!c && !ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (ekb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                jaa B = jaa.B(i2);
                s67 s67Var2 = this.Q5;
                if (s67Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(s67.B0(s67Var2.k));
                    sb.append("_");
                    sb.append(s67Var2.e1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (vc2Var = this.fb) != null && vc2Var.k1(this, 3) && TextUtils.equals(this.fb.M0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            jaa B2 = jaa.B(i2);
            if (this.Q5 != null && keyboardButtonProto != null) {
                if (ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(s67.B0(s67Var.k) + "_" + s67Var.e1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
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
                ad2 ad2Var = (ad2) arrayList.get(i);
                if (this.fb.G0(this, ad2Var.t, !ad2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long B0 = s67.B0(this.Q5.k);
                    int i2 = this.a6;
                    long M = de2.M(ye7.t1(i2).N0(Long.valueOf(B0)), ye7.t1(i2).O0(B0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) s67.m1(this.Q5);
                    int i3 = this.a6;
                    s67.Y5(i3, M, tL_messageMediaToDo, ad2Var.t.id, !ad2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!ad2Var.i) {
                        TLObject c2 = ye7.t1(i2).c2(M);
                        ad2Var.y.k(c2);
                        ad2Var.z.U(c2, ad2Var.y, null);
                        ad2Var.q = new qnb(fh3.l(c2), 12.0f, null);
                    }
                    this.f7[i].f(-1, !ad2Var.i, true);
                    if (this.y3 != null) {
                        if (!this.Q5.O3() && s67.B0(this.Q5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.y3.t(nd6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(s67.z0(tL_messageMediaToDo)), fh3.k(aec.t0, this.Q5.Z0())), true, true);
                        } else {
                            this.y3.t(nd6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(s67.z0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    ad2Var.i = !ad2Var.i;
                    invalidate();
                    return;
                }
                this.Z4 = false;
            }
        }
    }

    public final void Q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.Q():void");
    }

    public final void Q0(float r8, android.graphics.Canvas r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.Q0(float, android.graphics.Canvas, boolean):void");
    }

    public final String Q1(s67 s67Var) {
        if (this.B5) {
            return nd6.N0("PsaMessage_" + s67Var.k.fwd_from.psa_type);
        }
        return nd6.M0(2131750493, null);
    }

    public final boolean Q2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.Q2():boolean");
    }

    public final void Q3() {
        s67 s67Var;
        int i;
        boolean z;
        zn9 zn9Var;
        ArrayList arrayList;
        if (this.Lc && (s67Var = this.Q5) != null) {
            boolean z2 = false;
            if (s67Var.X1) {
                i = wm.f();
            } else {
                i = 0;
            }
            q67 q67Var = this.m3;
            if (q67Var != null && (arrayList = q67Var.e) != null) {
                this.Na = hn.update(i, (View) this, false, this.Na, (ArrayList<p67>) arrayList);
            } else {
                vc2 vc2Var = this.fb;
                if (vc2Var != null && vc2Var.h()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Na = hn.update(i, this, z, this.Na, this.Q5.B2);
            }
            s67 s67Var2 = this.Q5;
            if (s67Var2.D == 36 && (zn9Var = s67Var2.y2) != null) {
                vc2 vc2Var2 = this.fb;
                if (vc2Var2 == null || !vc2Var2.h()) {
                    z2 = true;
                }
                zn9Var.v = z2;
                this.Q5.y2.a0(i);
            }
        }
    }

    public final boolean R(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.R(android.view.MotionEvent):boolean");
    }

    public final void R0(android.graphics.Canvas r34, defpackage.q67 r35, boolean r36, boolean r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.R0(android.graphics.Canvas, q67, boolean, boolean, float):void");
    }

    public final float R1(boolean z) {
        float f;
        b49 b49Var;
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
        if (!z && (b49Var = this.o3) != null) {
            return (1.0f - b49Var.k.e(false, 1.0f)) * f;
        }
        return f;
    }

    public final boolean R2() {
        s67 s67Var = this.Q5;
        zn9 zn9Var = s67Var.y2;
        if (s67Var.D == 36 && zn9Var != null) {
            ArrayList arrayList = zn9Var.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof fp9)) {
                return true;
            }
        }
        return false;
    }

    public final void R3(boolean r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.R3(boolean, boolean, boolean):void");
    }

    public final boolean S(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.S(android.view.MotionEvent):boolean");
    }

    public final void S0(Canvas canvas) {
        s67 s67Var;
        float f;
        s67 s67Var2 = this.Q5;
        if ((s67Var2 == null || !s67Var2.q4()) && (s67Var = this.Q5) != null && !s67Var.n4()) {
            s67 s67Var3 = this.Q5;
            if (s67Var3.D != 27 && !s67Var3.m4() && this.m1 != null) {
                if (this.n1 || this.o1) {
                    k67 k67Var = this.M;
                    if (k67Var != null) {
                        int i = k67Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    n67 n67Var = this.L;
                    if (n67Var != null && n67Var.d.size() > 1) {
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
        fp9 f4 = f4();
        if (f4 != null) {
            long j = this.nc;
            long j2 = 0;
            if (j != 0) {
                d4d d4dVar = f4.e0;
                if (d4dVar != null) {
                    j2 = d4dVar.t;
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
        float L;
        int i;
        float f4;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        s67 s67Var = this.Q5;
        int i9 = s67Var.D;
        float f5 = 0.0f;
        id2 id2Var = this.vb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.M1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.S1) {
                int i11 = this.N6;
                if (!s67Var.O3()) {
                    f7 = 17.0f;
                }
                this.s3 = hm.L(f7) + i11 + this.r3;
                int i12 = this.v0 - this.u3;
                if (this.J) {
                    f6 = 9.0f;
                }
                int L2 = ((i12 - hm.L(f6)) - this.W1) - hm.L(17.0f);
                if (this.x7 && this.R8 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                L = L2 - i8;
                this.t3 = hm.R1(L, hm.L(9.0f) + this.hb, a3());
            } else {
                if (this.Lb) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.Q5.O3()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.s3 = hm.L(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.N6;
                    if (!s67Var.O3() && !this.C6 && !this.K) {
                        f7 = 17.0f;
                    }
                    this.s3 = hm.L(f7) + i13 + this.r3;
                }
                int i14 = this.v0 - this.u3;
                if (this.J) {
                    f6 = 9.0f;
                }
                int L3 = i14 - hm.L(f6);
                if (this.x7 && this.R8 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = L3 - i5;
                m79 m79Var = this.O;
                if (!m79Var.p) {
                    i6 = m79Var.n;
                } else {
                    i6 = 0;
                }
                L = i15 - i6;
                this.t3 = hm.R1(L, hm.L(9.0f) + this.hb, a3());
            }
        } else {
            if (id2Var.g0) {
                f2 = id2Var.n0;
                f3 = id2Var.o0;
                f = id2Var.q0;
            } else {
                nm nmVar = this.U0;
                float f8 = nmVar.L0;
                float f9 = nmVar.M0;
                f = nmVar.O0;
                f2 = f8;
                f3 = f9;
            }
            this.s3 = f2 + hm.L(5.0f) + this.r3;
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
            L = f3 + f + hm.L(6.0f);
            float L4 = f + hm.L(6.0f);
            q67 q67Var = this.m3;
            if (q67Var == null) {
                i = 0;
            } else {
                i = -q67Var.b();
            }
            this.t3 = hm.R1(L4, i - hm.L(4.0f), a3()) + f3;
            z = false;
        }
        this.s3 += getExtraTextX();
        s67 s67Var2 = this.Q5;
        if (s67Var2 != null && (i2 = s67Var2.D) != 0 && i2 != 24 && !s67Var2.v3() && !this.Q5.q4()) {
            if (z && h2()) {
                this.t3 -= (1.0f - a3()) * (hm.L(16.0f) + this.s0.r);
            }
            if (z) {
                dd2 dd2Var = this.s0;
                if (dd2Var != null) {
                    i4 = dd2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = hm.L(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = L - i3;
            q67 q67Var2 = this.m3;
            if (q67Var2 != null) {
                i10 = hm.L(4.0f) + q67Var2.c(id2Var);
            }
            this.r0 = (int) ((f10 + hm.U1(a3(), i10, hm.L(6.0f))) - id2Var.k0);
        }
        s67 s67Var3 = this.Q5;
        if (s67Var3 != null && s67Var3.D == 17) {
            float f11 = this.t3;
            hd2 hd2Var = this.x2;
            if (hd2Var != null) {
                f5 = hd2Var.q;
            }
            this.t3 = f11 + f5;
        }
    }

    public final boolean T() {
        return ad4.G(this.a6).k(getFilename());
    }

    public final void T0(Canvas canvas, boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, boolean z3) {
        boolean z4;
        float L;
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
        id2 id2Var = this.vb;
        m79 m79Var = this.O;
        if (z) {
            if (!this.Q5.O3()) {
                lk7 lk7Var = brb.E3;
                if (I3()) {
                    v0 = brb.v0(brb.kd, this.dc);
                } else {
                    if (z3) {
                        i = brb.Fb;
                    } else {
                        i = brb.kd;
                    }
                    v0 = brb.v0(i, this.dc);
                }
                lk7Var.a(v0);
                if (I3()) {
                    f7 = (getPhotoBottom() + this.w0) - hm.L(9.0f);
                } else {
                    if (!this.G && !this.F) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float L2 = (f - hm.L(f6)) + f3;
                    if (this.Lb && !v2()) {
                        if (this.K) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = L2 - ((1.0f - getVideoTranscriptionProgress()) * (m79Var.i(id2Var.L1) + hm.L(f8)));
                    } else {
                        f7 = L2;
                    }
                }
                if (!this.Q5.r1) {
                    i2 = hm.L(11.0f);
                }
                jg0.u(lk7Var, f4 + i2, f7 - hm.L(12.0f));
                lk7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, lk7Var.getBounds().centerX(), lk7Var.getBounds().centerY());
                }
                lk7Var.draw(canvas);
                lk7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.Q5.O3()) {
            if (!this.Q5.r1) {
                i2 = hm.L(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (I3()) {
                L = (getPhotoBottom() + this.w0) - hm.L(21.5f);
            } else {
                if (!this.G && !this.F) {
                    f12 = 20.5f;
                }
                L = (f - hm.L(f12)) + f3;
                if (this.Lb) {
                    L -= (1.0f - getVideoTranscriptionProgress()) * m79Var.i(id2Var.L1);
                }
            }
            RectF rectF = this.c4;
            rectF.set(f11, L, hm.L(14.0f) + f11, hm.L(14.0f) + L);
            int alpha = brb.b2.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            brb.b2.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, hm.L(1.0f), hm.L(1.0f), brb.b2);
            brb.b2.setAlpha(alpha);
            Drawable b2 = b2("drawableMsgError");
            jg0.u(b2, f11 + hm.L(6.0f), L + hm.L(2.0f));
            b2.setAlpha(i3);
            b2.draw(canvas);
            b2.setAlpha(255);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final String T1(long j) {
        TLRPC.Chat N0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a6;
        if (i > 0) {
            TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(j));
            if (Y1 != null) {
                return nec.r(Y1);
            }
            return null;
        } else if (i < 0 && (N0 = ye7.t1(i2).N0(Long.valueOf(-j))) != null) {
            return N0.title;
        } else {
            return null;
        }
    }

    public final void T2(int i, int i2) {
        k67 k67Var = this.M;
        float f = k67Var.p;
        float f2 = k67Var.r;
        this.Ed = f - f2;
        this.Fd = f2;
        this.Gd = (int) k67Var.q;
        this.Hd = (int) ((i * k67Var.s) / (i2 / 1000.0f));
    }

    public final void T3() {
        TLRPC.Chat chat;
        if (this.Q5 != null) {
            int i = this.a6;
            ye7 t1 = ye7.t1(i);
            TLRPC.MessageFwdHeader messageFwdHeader = this.Q5.k.fwd_from;
            long e = aec.h(i).e();
            if (messageFwdHeader != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel) && (s67.B0(this.Q5.k) == e || s67.B0(this.Q5.k) == 1271266957)) {
                this.xa = ye7.t1(i).N0(Long.valueOf(messageFwdHeader.from_id.channel_id));
                return;
            }
            if (messageFwdHeader != null) {
                if (s67.B0(this.Q5.k) == 489000) {
                    long n = fh3.n(messageFwdHeader.from_id);
                    if (n >= 0) {
                        this.wa = t1.Y1(Long.valueOf(n));
                        return;
                    } else {
                        this.xa = t1.N0(Long.valueOf(-n));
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
                                this.wa = t1.Y1(Long.valueOf(peer2.user_id));
                                return;
                            }
                        }
                        this.wa = t1.Y1(Long.valueOf(j));
                        return;
                    } else if (peer.channel_id != 0) {
                        if (this.Q5.j4()) {
                            TLRPC.Peer peer3 = messageFwdHeader.from_id;
                            if (peer3 instanceof TLRPC.TL_peerUser) {
                                this.wa = t1.Y1(Long.valueOf(peer3.user_id));
                                return;
                            }
                        }
                        this.xa = t1.N0(Long.valueOf(messageFwdHeader.saved_from_peer.channel_id));
                        return;
                    } else {
                        long j2 = peer.chat_id;
                        if (j2 != 0) {
                            TLRPC.Peer peer4 = messageFwdHeader.from_id;
                            if (peer4 instanceof TLRPC.TL_peerUser) {
                                this.wa = t1.Y1(Long.valueOf(peer4.user_id));
                                return;
                            } else {
                                this.xa = t1.N0(Long.valueOf(j2));
                                return;
                            }
                        }
                        return;
                    }
                } else if ((messageFwdHeader.from_id instanceof TLRPC.TL_peerUser) && (messageFwdHeader.imported || s67.B0(this.Q5.k) == e)) {
                    this.wa = t1.Y1(Long.valueOf(messageFwdHeader.from_id.user_id));
                    return;
                }
            }
            if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.saved_from_name) && (messageFwdHeader.imported || s67.B0(this.Q5.k) == e)) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                this.wa = tL_user;
                tL_user.first_name = messageFwdHeader.saved_from_name;
            } else if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name) && (messageFwdHeader.imported || s67.B0(this.Q5.k) == e)) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                this.wa = tL_user2;
                tL_user2.first_name = messageFwdHeader.from_name;
            } else {
                long B0 = s67.B0(this.Q5.k);
                long Z0 = this.Q5.Z0();
                TLRPC.Chat chat2 = null;
                if (fh3.y(Z0)) {
                    chat = t1.N0(Long.valueOf(-Z0));
                } else {
                    chat = null;
                }
                if (fh3.y(B0)) {
                    chat2 = t1.N0(Long.valueOf(-B0));
                }
                if (fh3.B(s67.B0(this.Q5.k))) {
                    if (this.Q5.O3()) {
                        this.wa = aec.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat b1 = t1.b1(Integer.valueOf((int) (s67.B0(this.Q5.k) & 4294967295L)));
                    if (b1 != null) {
                        this.wa = t1.Y1(Long.valueOf(b1.user_id));
                    }
                } else if (fh3.D(Z0) && (!this.Q5.k.post || (chat != null && chat.signature_profiles))) {
                    this.wa = t1.Y1(Long.valueOf(Z0));
                } else if (this.Q5.k.post && chat2 != null && !chat2.signature_profiles) {
                    this.xa = chat2;
                } else if (fh3.y(Z0)) {
                    this.xa = chat;
                } else {
                    TLRPC.Message message = this.Q5.k;
                    if (message.post) {
                        this.xa = t1.N0(Long.valueOf(message.peer_id.channel_id));
                    }
                }
            }
        }
    }

    public final boolean U(MotionEvent motionEvent) {
        hg0 hg0Var;
        bd2 bd2Var;
        vc2 vc2Var;
        TLRPC.Chat chat;
        int i;
        TLRPC.Chat chat2;
        if (this.w9 && this.h9 != null && (hg0Var = this.V2) != null && (this.wa != null || this.xa != null)) {
            boolean contains = hg0Var.getBounds().contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.W2 = contains;
                if (contains) {
                    this.V2.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.V2.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.W2 && (vc2Var = this.fb) != null) {
                    if (this.S6) {
                        TLRPC.User user = this.Ga;
                        if (user != null && user.bot_inline_placeholder == null) {
                            vc2Var.u0(this, user.id);
                        } else {
                            String p = nec.p(user);
                            vc2 vc2Var2 = this.fb;
                            if (p == null) {
                                p = this.Q5.k.via_bot_name;
                            }
                            vc2Var2.g0(p);
                        }
                    } else {
                        TLRPC.User user2 = this.wa;
                        if (user2 != null) {
                            vc2Var.W(this, user2, motionEvent.getX(), P1(motionEvent));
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
                                bd2Var = this;
                                vc2Var.T1(bd2Var, chat2, i, this.h1, this.i1, false);
                                bd2Var.V2.setState(StateSet.NOTHING);
                                bd2Var.W2 = false;
                                return bd2Var.W2;
                            }
                        }
                    }
                }
                bd2Var = this;
                bd2Var.V2.setState(StateSet.NOTHING);
                bd2Var.W2 = false;
                return bd2Var.W2;
            }
            bd2Var = this;
            return bd2Var.W2;
        }
        this.W2 = false;
        return false;
    }

    public final void U0(Canvas canvas, float f) {
        int i;
        if (this.R8 == 3) {
            int L = hm.L(32.0f);
            if (this.n7 != null) {
                this.e9 -= hm.L(18.0f);
                L += hm.L(18.0f);
            }
            float f2 = this.d9;
            float f3 = this.e9 + L;
            RectF rectF = this.c4;
            rectF.set(f2, this.e9, hm.L(32.0f) + f2, f3);
            z();
            int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            String str = "paintChatActionBackground";
            if (i2 != 0) {
                int alpha = c2("paintChatActionBackground").getAlpha();
                c2("paintChatActionBackground").setAlpha((int) (alpha * f));
                canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), c2("paintChatActionBackground"));
                c2("paintChatActionBackground").setAlpha(alpha);
            } else {
                float L2 = hm.L(16.0f);
                float L3 = hm.L(16.0f);
                if (this.U8) {
                    str = "paintChatActionBackgroundSelected";
                }
                canvas.drawRoundRect(rectF, L2, L3, c2(str));
            }
            if (i2()) {
                if (i2 != 0) {
                    int alpha2 = brb.h2.getAlpha();
                    brb.h2.setAlpha((int) (alpha2 * f));
                    canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), brb.h2);
                    brb.h2.setAlpha(alpha2);
                } else {
                    canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), brb.h2);
                }
            }
            Drawable P0 = brb.P0("drawableCommentSticker");
            if (v2()) {
                Drawable drawable = this.Xc;
                if (drawable == null) {
                    drawable = P0.getConstantState().newDrawable().mutate();
                    this.Xc = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.Ta, this.dc), PorterDuff.Mode.SRC_IN));
                P0 = this.Xc;
            }
            jg0.u(P0, this.d9 + hm.L(4.0f), this.e9 + hm.L(4.0f));
            if (i2 != 0) {
                P0.setAlpha((int) (f * 255.0f));
                P0.draw(canvas);
                P0.setAlpha(255);
            } else {
                P0.draw(canvas);
            }
            if (this.n7 != null) {
                TextPaint textPaint = brb.E2;
                if (v2()) {
                    i = brb.Ta;
                } else {
                    i = brb.Od;
                }
                textPaint.setColor(brb.v0(i, this.dc));
                brb.E2.setAlpha((int) (f * 255.0f));
                id2 id2Var = this.vb;
                if (id2Var.V) {
                    if (id2Var.W != null) {
                        canvas.save();
                        brb.E2.setAlpha((int) ((1.0d - id2Var.L1) * 255.0d * f));
                        canvas.translate(this.d9 + ((hm.L(32.0f) - id2Var.Y) / 2), this.e9 + hm.L(30.0f));
                        id2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    brb.E2.setAlpha((int) (id2Var.L1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.d9 + ((hm.L(32.0f) - this.v7) / 2), this.e9 + hm.L(30.0f));
                this.n7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final float U1(boolean z) {
        r53 r53Var;
        float f = this.wd;
        s67 s67Var = this.Q5;
        if (s67Var != null && !s67Var.O3()) {
            int i = 0;
            if (z) {
                if (!this.n1) {
                    if (this.o1) {
                        r53Var = r53.i;
                    }
                } else {
                    r53Var = r53.g;
                }
                this.r1 = (int) Math.ceil(r53Var.getInterpolation(this.p1) * hm.L(35.0f));
                if (this.Q5.D == 36) {
                    if (hm.L(35.0f) + getCurrentBackgroundRight() > getWidth()) {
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
                return (hm.L(71 - i) * this.Z6) + f;
            }
        }
        return f;
    }

    public final int U2(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.U2(int):int");
    }

    public final void U3() {
        Window window;
        if (this.Ab == null) {
            Activity W = hm.W(getContext());
            if (W == null) {
                window = null;
            } else {
                window = W.getWindow();
            }
            if (window != null) {
                h44 h44Var = new h44(window, new yc1(this, (byte) 26));
                this.Ab = h44Var;
                if (this.O0) {
                    h44Var.a();
                }
            }
        }
        h44 h44Var2 = this.Ab;
        if (h44Var2 != null) {
            h44Var2.i();
        }
    }

    public final boolean V(MotionEvent motionEvent) {
        vc2 vc2Var;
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
                if (motionEvent.getAction() == 1 && this.c3 && (vc2Var = this.fb) != null && (user = this.wa) != null) {
                    Drawable drawable = this.Da.f[0];
                    if (drawable instanceof wm) {
                        document = ((wm) drawable).e;
                    } else {
                        document = null;
                    }
                    vc2Var.z(this, user, document, this.Ca);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.V0(android.graphics.Canvas, float):void");
    }

    public final ImageReceiver V1(int i) {
        TLRPC.PollAnswer pollAnswer;
        yj8 yj8Var;
        yj8 yj8Var2;
        s67 s67Var = this.Q5;
        if (s67Var != null && s67Var.D == 17) {
            if (i == -2) {
                hd2 hd2Var = this.x2;
                if (hd2Var != null && (yj8Var2 = hd2Var.m) != null) {
                    return yj8Var2.b;
                }
                return null;
            } else if (i == -3) {
                hd2 hd2Var2 = this.x2;
                if (hd2Var2 != null && (yj8Var = hd2Var2.n) != null) {
                    return yj8Var.b;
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
                        ad2 ad2Var = (ad2) obj;
                        wj8 wj8Var = ad2Var.x;
                        if (wj8Var != null && (pollAnswer = ad2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return wj8Var.c;
                        }
                    }
                }
            }
        }
        af5 af5Var = this.X5;
        if (af5Var != null) {
            ArrayList arrayList2 = af5Var.c;
            ye5 ye5Var = af5Var.b;
            if (ye5Var != null && i >= 0 && i < ye5Var.a.size()) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) af5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((ze5) arrayList2.get(i3)).G == messageExtendedMedia) {
                        return ((ze5) arrayList2.get(i3)).f;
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
        int L;
        int extraTextX;
        int i;
        float f2;
        int L2;
        int currentBackgroundLeft2;
        boolean O3 = this.Q5.O3();
        int i2 = 0;
        id2 id2Var = this.vb;
        if (O3) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.N6 + id2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + hm.L(11.0f) + currentBackgroundLeft2;
            this.o0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.N6 + id2Var.h0);
            } else {
                currentBackgroundLeft = getCurrentBackgroundLeft();
            }
            if (this.Q5.D == 19) {
                L = 0;
            } else {
                if (!this.C6 && this.K) {
                    f = 11.0f;
                } else {
                    f = 17.0f;
                }
                L = hm.L(f);
            }
            extraTextX = currentBackgroundLeft + L + getExtraTextX();
            this.o0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.T1) {
            this.o0 = hm.L(11.0f) + extraTextX;
            int L3 = hm.L(14.0f) + this.hb;
            this.u0 = L3;
            StaticLayout staticLayout = this.g2;
            if (staticLayout != null) {
                this.u0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + L3;
            }
        } else if (this.U1) {
            int L4 = hm.L(14.0f) + this.hb;
            this.u0 = L4;
            StaticLayout staticLayout2 = this.g2;
            if (staticLayout2 != null) {
                this.u0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + L4;
            }
        } else if (this.Q5.D == 19) {
            this.u0 = hm.L(6.0f) + this.hb;
            if (!this.Q5.N3()) {
                this.o0 = getCurrentBackgroundLeft();
            } else {
                this.o0 -= hm.L(4.0f);
            }
        } else {
            int L5 = hm.L(8.0f) + this.hb;
            this.u0 = L5;
            s67 s67Var = this.Q5;
            float f4 = 2.0f;
            if (s67Var.D == 36) {
                if (this.w1 && this.m3 != null && R2()) {
                    this.u0 = mk9.w(7.0f, this.m3.b(), this.u0);
                } else {
                    zn9 zn9Var = this.Q5.y2;
                    if (zn9Var != null && zn9Var.X()) {
                        int i3 = this.u0;
                        if (this.hb <= 0) {
                            f4 = -3.0f;
                        }
                        this.u0 = hm.L(f4) + i3;
                    }
                }
            } else {
                if (s67Var.E2 && (i = rha.U0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    L5 += hm.L(f4);
                    this.u0 = L5;
                }
                if (this.Q5.E2 && this.hb > 0) {
                    this.u0 = hm.L(5.0f) + L5;
                }
            }
        }
        if (this.Q5.q4()) {
            this.q0 = hm.L(14.0f) + this.u0;
        } else {
            boolean z2 = this.v1;
            int i4 = this.u0;
            if (z2) {
                this.q0 = hm.L(10.0f) + i4;
                this.u0 = mk9.w(13.0f, this.W1, this.u0);
                if (this.u2 && !this.U1 && !this.Q5.v3()) {
                    this.u0 = hm.L(44.0f) + this.u0;
                }
            } else {
                this.q0 = hm.L(10.0f) + this.Q5.V5(id2Var) + i4;
            }
        }
        if (this.v1) {
            L2 = hm.L(10.0f) + this.Q5.V5(id2Var) + this.u0;
        } else {
            int i5 = this.q0 + this.W1;
            if (this.u2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int L6 = hm.L(f2) + i5;
            if (this.W1 <= 0) {
                f3 = -8.0f;
            }
            L2 = hm.L(f3) + L6;
        }
        this.r0 = L2;
        this.p0 = this.o0;
        if (this.Q5.x2 != 0.0f && this.Q7 != null) {
            int L7 = this.b7 - hm.L(31.0f);
            s67 s67Var2 = this.Q5;
            int i6 = L7 - s67Var2.v2;
            if (!this.c7) {
                int i7 = this.N9;
                if (s67Var2.O3()) {
                    i2 = 20;
                }
                i6 = um8.B(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.o0 = (i6 - getExtraTimeX()) + this.o0;
            }
        }
    }

    public final void V3(s67 s67Var) {
        boolean z;
        boolean z2;
        String B;
        int i = 0;
        this.B8 = false;
        if (s67Var.D == 9 && this.M1 == 1 && !this.O1 && this.L == null && this.M == null) {
            TLRPC.Document F0 = s67Var.F0();
            int i2 = this.a6;
            bq3 bq3Var = gh8.a;
            if (!ye7.t1(i2).m4.D0.f && F0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(F0.mime_type) || ((B = ad4.B(F0)) != null && B.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = F0.size;
                    if (j > 0 && j <= 2097152 && !gh8.c.containsKey(Long.valueOf(F0.id))) {
                        if (this.A8 == null) {
                            this.A8 = new eh8();
                        }
                        this.H8 = this.b7 - hm.L(11.0f);
                        bh8 bh8Var = (bh8) gh8.b.get(Long.valueOf(F0.id));
                        if (bh8Var != null) {
                            try {
                                this.F8 = this.A8.f(bh8Var, this.H8);
                                z = true;
                            } catch (Throwable th) {
                                fd4.g(th, true);
                                long j2 = F0.id;
                                gh8.b.remove(Long.valueOf(j2));
                                gh8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.H8;
                            Paint paint = eh8.B;
                            this.F8 = Math.round((i3 * 7.0f) / 5.0f);
                            e3(s67Var);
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
                            i = hm.L(6.0f);
                        }
                        this.hb += this.F8 + i;
                        this.B8 = true;
                    }
                }
            }
        }
    }

    public final boolean W(defpackage.s67 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.W(s67):boolean");
    }

    public final void W0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.W0(android.graphics.Canvas):void");
    }

    public final float W1(int i) {
        ad2 ad2Var;
        if (i >= 0) {
            ArrayList arrayList = this.Q4;
            if (i < arrayList.size()) {
                int i2 = ((ad2) arrayList.get(i)).b;
                int i3 = this.hb;
                float f = i2 + i3;
                id2 id2Var = this.vb;
                if (id2Var.u2) {
                    float f2 = id2Var.L1;
                    f += ((1.0f - f2) * id2Var.v2) + (i3 * f2);
                    if (this.Q5.m5()) {
                        f -= this.hb;
                    }
                }
                if (id2Var.x0) {
                    f += id2Var.k0;
                }
                return f + ad2Var.c + hm.L(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void W3() {
        boolean z;
        String k0;
        double d;
        double d2;
        double d3;
        yj8 yj8Var;
        yj8 yj8Var2;
        s67 s67Var = this.Q5;
        if (s67Var != null) {
            sc2 sc2Var = this.cc;
            if (sc2Var != null && sc2Var.rewindCount != 0 && sc2Var.rewindByBackSeek) {
                s67Var.b0 = sc2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.Q5.S3()) {
                hd2 hd2Var = this.x2;
                if (hd2Var != null && (yj8Var2 = hd2Var.m) != null) {
                    yj8Var2.p(true);
                }
                hd2 hd2Var2 = this.x2;
                if (hd2Var2 != null && (yj8Var = hd2Var2.n) != null) {
                    yj8Var.p(true);
                }
            }
            byte b = this.M1;
            rc2 rc2Var = this.D4;
            double d4 = 0.0d;
            int i = 0;
            if (b == 4) {
                if (rc2Var != null) {
                    rc2Var.a();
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
                ln m = this.U0.m();
                if (m != null) {
                    s67 s67Var2 = this.Q5;
                    int i2 = m.d[4] / 1000;
                    s67Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = s67Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !s67Var2.l5() && s67.K4(this.Q5.k) && m.s()) {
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
                    String g0 = hm.g0((int) d3, false, false);
                    this.C3 = (int) Math.ceil(brb.C2.measureText(g0));
                    this.x3 = new StaticLayout(g0, brb.C2, this.C3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.M4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Lb;
            q1a q1aVar = this.E4;
            if (z3) {
                if (this.C4) {
                    if (!q1aVar.f) {
                        q1aVar.f(true, this.Q5.b0);
                    }
                } else {
                    if (!rc2Var.e) {
                        rc2Var.g(this.Q5.b0);
                        rc2Var.q = this.Q5.g0;
                    }
                    rc2Var.a();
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
                    String g02 = hm.g0((int) d2, true, false);
                    this.N4 = (int) Math.ceil(brb.T2.measureText(g02));
                    this.L4 = new StaticLayout(g02, brb.T2, this.N4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
                    if (!q1aVar.f) {
                        q1aVar.f(true, this.Q5.b0);
                    }
                    z = true;
                } else {
                    if (!rc2Var.e) {
                        rc2Var.g(this.Q5.b0);
                        rc2Var.q = this.Q5.g0;
                    }
                    rc2Var.i(this.Q5);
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
                        String g03 = hm.g0((int) d, true, false);
                        this.N4 = (int) Math.ceil(brb.N2.measureText(g03));
                        this.L4 = new StaticLayout(g03, brb.N2, this.N4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double L0 = this.Q5.L0();
                    if (MediaController.z().H(this.Q5)) {
                        i = this.Q5.i0;
                    }
                    double d5 = i;
                    if (this.M4 != d5) {
                        this.M4 = d5;
                        this.L4 = new StaticLayout(hm.k0(i, (int) L0), brb.N2, (int) Math.ceil(brb.N2.measureText(k0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
        bd2 bd2Var;
        Canvas canvas2;
        if (this.wc || this.xc) {
            k67 k67Var = this.M;
            if (k67Var == null || (k67Var.c == 0 && k67Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                Kd.setColor(compactHeaderColor);
                Ld.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                if (this.J) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float L = hm.L(f);
                if (this.wc) {
                    bd2Var = this;
                    canvas2 = canvas;
                    bd2Var.Z0(canvas2, this.uc, compactLeft, L, compactHeaderColor);
                    L += hm.L(24.0f);
                } else {
                    bd2Var = this;
                    canvas2 = canvas;
                }
                if (bd2Var.xc) {
                    bd2Var.Z0(canvas2, bd2Var.vc, compactLeft, L, compactHeaderColor);
                }
            }
        }
    }

    public final float X1(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.Q4;
            if (i < arrayList.size()) {
                int i2 = ((ad2) arrayList.get(i)).b;
                int i3 = this.hb;
                float f = i2 + i3;
                id2 id2Var = this.vb;
                if (id2Var.u2) {
                    float f2 = id2Var.L1;
                    f += ((1.0f - f2) * id2Var.v2) + (i3 * f2);
                    if (this.Q5.m5()) {
                        f -= this.hb;
                    }
                }
                if (id2Var.x0) {
                    f += id2Var.k0;
                }
                return f - hm.L(13.0f);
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
        k67 k67Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int L;
        int i;
        int L2;
        int i2;
        if ((!w2() || this.Q5.D == 16) && (((b = this.M1) != 5 && b != 1) || (k67Var = this.M) == null || (k67Var.l & 4) != 0)) {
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
                    s67 s67Var = this.Q5;
                    if (s67Var.D == 16) {
                        boolean I4 = s67Var.I4();
                        int i4 = this.S3;
                        if (x >= i4) {
                            if (nd6.a0) {
                                L = 0;
                            } else {
                                L = this.b7 - hm.L(70.0f);
                            }
                            int i5 = i4 + L;
                            if (!I4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= hm.L(i + 30) + i5 && P1 >= this.T3 - hm.L(14.0f)) {
                                if (P1 <= hm.L(50.0f) + this.T3) {
                                    this.Z3 = true;
                                    this.L2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.S3;
                                        if (nd6.a0) {
                                            L2 = 0;
                                        } else {
                                            L2 = this.b7 - hm.L(70.0f);
                                        }
                                        int i7 = i6 + L2;
                                        if (!I4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int L3 = hm.L(i2) + i7;
                                        Drawable[] drawableArr2 = brb.G4;
                                        int w = bq1.w(2, L3, drawableArr2[I4 ? 1 : 0]);
                                        int i8 = bq1.i(2, this.T3, drawableArr2[I4 ? 1 : 0]);
                                        drawableArr[0].setBounds(w - hm.L(20.0f), i8 - hm.L(20.0f), hm.L(20.0f) + w, hm.L(20.0f) + i8);
                                        drawableArr[0].setHotspot(x, P1);
                                        drawableArr[0].setState(this.N2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.S3 - hm.L(20.0f)) {
                        if (x <= hm.L(20.0f) + this.S3 && P1 >= this.T3 - hm.L(4.0f)) {
                            if (P1 <= hm.L(30.0f) + this.T3) {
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
                TLRPC.PollAnswer pollAnswer = ((ad2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public hsa Y2() {
        return hsa.e(this);
    }

    public final void Y3() {
        s67 s67Var;
        int i;
        float f;
        int i2;
        float f2;
        int i3;
        if (!this.Q5.N5()) {
            return;
        }
        m79 m79Var = this.O;
        if (!m79Var.p) {
            k67 k67Var = this.M;
            if (k67Var != null) {
                int i4 = k67Var.l;
                if ((i4 & 8) == 0 || (i4 & 1) == 0) {
                    return;
                }
            }
            s67 s67Var2 = this.Q5;
            int i5 = 0;
            if (s67Var2.D != 19 && !s67Var2.G2() && !this.Q5.M2()) {
                float f3 = 11.0f;
                if (this.Q5.O3()) {
                    m79Var.b = hm.L(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Lb) {
                    int L = hm.L(11.0f) + getCurrentBackgroundLeft();
                    if (!this.K) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    int L2 = hm.L(hm.U1(getVideoTranscriptionProgress(), 0, i3)) + L;
                    m79Var.b = L2;
                    m79Var.b = L2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * hm.L(9.0f)));
                } else {
                    int L3 = hm.L((this.C6 || !this.K) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    m79Var.b = L3;
                    if (this.C6) {
                        m79Var.b = L3 - hm.L(9.0f);
                    }
                }
            } else if (this.Q5.O3()) {
                m79Var.b = (getMeasuredWidth() - m79Var.o) - hm.L(16.0f);
            } else {
                m79Var.b = getCurrentBackgroundLeft();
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
                m79Var.b = (int) (compactLeft - f2);
            }
            if (!this.Q5.O3() && this.M != null && !v2()) {
                float f4 = m79Var.b;
                if (b3()) {
                    i2 = 48;
                } else {
                    i2 = 0;
                }
                m79Var.b = (int) (f4 - (hm.L(64 - i2) * this.Z6));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - hm.L(10.0f)) - m79Var.m;
            m79Var.c = backgroundDrawableBottom;
            if (this.x7) {
                if (v2()) {
                    i5 = getCommentButtonHeight();
                } else {
                    if (this.Q5.D == 29 && f2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i5 = hm.L(f);
                }
            }
            int i6 = backgroundDrawableBottom - i5;
            m79Var.c = i6;
            if (this.c7 && (!this.F9 || !this.R1 || this.M1 != 3)) {
                m79Var.c = i6 - hm.L(16.0f);
            }
            if (this.Q5.D != 9 && !R2() && this.m3 != null && (((i = (s67Var = this.Q5).D) != 2 && i != 17 && (!s67Var.N3() || !this.F9 || this.O1)) || ((this.M != null && this.L != null) || this.Q5.D == 29))) {
                m79Var.c -= hm.L(14.0f);
            }
            m79Var.c += m79Var.k;
        }
    }

    public final boolean Z(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.Z(android.view.MotionEvent):boolean");
    }

    public final void Z0(Canvas canvas, wc2 wc2Var, float f, float f2, int i) {
        int i2;
        int intrinsicWidth;
        int intrinsicHeight;
        boolean z;
        int L = hm.L(16.0f);
        RectF rectF = wc2Var.d;
        ImageReceiver imageReceiver = wc2Var.b;
        boolean z2 = wc2Var.a;
        float f3 = L;
        rectF.set(f, f2, wc2Var.j + f, f2 + f3);
        canvas.save();
        float a = wc2Var.e.a(0.02f);
        RectF rectF2 = wc2Var.d;
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        int p1 = brb.p1(0.15f, i);
        hg0 hg0Var = wc2Var.k;
        if (hg0Var == null) {
            wc2Var.l = p1;
            hg0 Y = brb.Y(p1, 6, 6);
            wc2Var.k = Y;
            Y.setCallback(this);
        } else if (wc2Var.l != p1) {
            wc2Var.l = p1;
            brb.F1(hg0Var, p1, true);
        }
        wc2Var.k.setBounds((int) (rectF2.left - hm.L(6.0f)), (int) (rectF2.top - hm.L(4.0f)), (int) (rectF2.right + hm.L(6.0f)), (int) (rectF2.bottom + hm.L(4.0f)));
        wc2Var.k.draw(canvas);
        if (!z2) {
            vc2 vc2Var = this.fb;
            if (vc2Var != null && vc2Var.k1(this, 0)) {
                z = true;
            } else {
                z = false;
            }
            a1(canvas, wc2Var, i, z);
        }
        if (this.Ac == null) {
            this.Ac = getContext().getResources().getDrawable(2131232338).mutate();
        }
        if (z2) {
            i2 = brb.v0(brb.Fd, this.dc);
        } else {
            i2 = i;
        }
        this.Ac.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        int i3 = (int) (((L - intrinsicWidth) / 2.0f) + f);
        int i4 = (int) (((L - intrinsicHeight) / 2.0f) + f2);
        this.Ac.setBounds(i3, i4, this.Ac.getIntrinsicWidth() + i3, this.Ac.getIntrinsicHeight() + i4);
        canvas.save();
        if (!z2) {
            float f4 = f3 / 2.0f;
            canvas.scale(-1.0f, 1.0f, f + f4, f4 + f2);
        }
        this.Ac.draw(canvas);
        canvas.restore();
        float L2 = f + f3 + hm.L(6.0f);
        if (wc2Var.f != null) {
            Kd.setColor(i2);
            Y0(canvas, wc2Var.f, L2, f2);
            Kd.setColor(i);
            L2 += hm.L(4.0f) + N1(wc2Var.f);
        }
        if (wc2Var.i) {
            imageReceiver.i0(L2, f2, f3, f3);
            imageReceiver.setAlpha(1.0f);
            imageReceiver.h(canvas, null);
            L2 += hm.L(5.0f) + L;
        }
        StaticLayout staticLayout = wc2Var.g;
        if (staticLayout != null) {
            if (z2) {
                staticLayout.getPaint().setColor(co2.l(brb.p1(0.7f, i2), brb.v0(brb.ua, this.dc)));
            }
            Y0(canvas, wc2Var.g, L2, f2);
            if (z2) {
                wc2Var.g.getPaint().setColor(i);
            }
            L2 += hm.L(4.0f) + N1(wc2Var.g);
        }
        if (wc2Var.h != null) {
            canvas.save();
            canvas.translate(L2 - wc2Var.h.getLineLeft(0), ((L - wc2Var.h.getHeight()) / 2.0f) + f2);
            if (z2) {
                wc2Var.h.draw(canvas);
            } else {
                StaticLayout staticLayout2 = wc2Var.h;
                AtomicReference atomicReference = this.Bc;
                ArrayList arrayList = this.gc;
                isa.g(this, this.n0, i, -hm.L(2.0f), atomicReference, 0, staticLayout2, arrayList, canvas, false);
                hn.drawAnimatedEmojis(canvas, wc2Var.h, this.Oa, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, L1(2, i));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final void Z2(s67 s67Var) {
        long j;
        TLRPC.User Y1;
        String replace;
        String str;
        int i;
        long j2;
        int length;
        boolean z;
        long j3;
        int i2;
        int L;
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
        n67 n67Var;
        TLRPC.Chat N0;
        s67 primaryMessageObject = getPrimaryMessageObject();
        long Z0 = s67Var.Z0();
        boolean z5 = s67Var.r1;
        int i4 = this.a6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                TLRPC.User Y12 = ye7.t1(s67Var.K1).Y1(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (Y12 == null) {
                    replace = null;
                } else {
                    replace = nec.r(Y12);
                }
            } else {
                TLRPC.Message message2 = s67Var.k;
                if (message2.post_author != null) {
                    if (this.k6 && s67Var.Z0() == s67.B0(s67Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = s67Var.k.post_author.replace("\n", "");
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
                                replace = nd6.M0(2131748942, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", nd6.D0().B0().format(date), nd6.D0().o0().format(date));
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + nd6.M0(2131748942, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!s67Var.O3() && Z0 > 0 && s67Var.k.post && (Y1 = ye7.t1(i4).Y1(Long.valueOf(Z0))) != null) {
                        replace = rw2.m(0, Y1.first_name, Y1.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (s67.B0(s67Var.k) < j && (N0 = ye7.t1(i4).N0(Long.valueOf(-s67.B0(s67Var.k)))) != null && N0.signature_profiles && (s67Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.Q5.p3()) {
            ye7.t1(i4).Y1(Long.valueOf(Z0));
        }
        boolean x2 = s67Var.x2();
        if (!s67Var.r1 && !s67Var.k.edit_hide) {
            if (this.M != null && (n67Var = this.L) != null && !n67Var.d.isEmpty()) {
                this.wb = false;
                x2 = ((s67) this.L.d.get(0)).x2();
                if (!((s67) this.L.d.get(0)).k.edit_hide) {
                    int size = this.L.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        s67 s67Var2 = (s67) this.L.d.get(i6);
                        if ((s67Var2.k.flags & 32768) != 0 || s67Var2.Y2()) {
                            this.wb = true;
                            break;
                        }
                    }
                }
            } else {
                if ((s67Var.k.flags & 32768) == 0 && !s67Var.Y2()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.wb = z4;
            }
        } else {
            this.wb = false;
        }
        s67 s67Var3 = this.Q5;
        boolean z6 = this.wb;
        n67 n67Var2 = this.L;
        if (n67Var2 != null) {
            ArrayList arrayList = n67Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                s67 s67Var4 = (s67) arrayList.get(i7);
                if (s67Var4 != null && (message = s67Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = s67Var.k.edit_date;
        }
        String N3 = N3(s67Var3, s67Var, z6, i);
        if (this.Q5.k.video_processing_pending) {
            N3 = nd6.a0(null, null, 2131745542, N3);
        }
        if (replace != null) {
            TLRPC.Message message3 = s67Var.k;
            if (message3.via_business_bot_id != j) {
                this.R9 = te4.o(N3, ", ");
            } else {
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                if (messageFwdHeader2 != null && messageFwdHeader2.imported) {
                    this.R9 = b10.i(" ", N3);
                } else {
                    this.R9 = b10.i(", ", N3);
                }
            }
        } else {
            this.R9 = N3;
        }
        TLRPC.MessageMedia n1 = s67.n1(this.Q5.k);
        if ((n1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) n1).game_outcome != null) {
            TLRPC.MessageMedia n12 = s67.n1(this.Q5.k);
            if ((n12 instanceof TLRPC.TL_messageMediaDice) && (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) n12).game_outcome) != null) {
                j5 = tL_messages_emojiGameOutcome.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", h2b.K0(j5), "  ", this.R9);
            this.R9 = concat;
            this.R9 = h2b.S0(concat, 0.55f, hm.L(-0.33f), 1.05f);
        }
        if (s67.B0(this.Q5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            CharSequence concat2 = TextUtils.concat("⭐️", hm.o0((int) j2, 0), "  ", this.R9);
            this.R9 = concat2;
            this.R9 = h2b.Y0(false, concat2, 0.8f, null, hm.L(-0.33f), 0.94f);
        }
        TLRPC.Message message4 = this.Q5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.R9 = TextUtils.concat(nd6.M0(2131748216, null), ", ", this.R9);
            } else if (i3 == 15724800) {
                this.R9 = TextUtils.concat(nd6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.R9);
            } else if (i3 == 7862400) {
                this.R9 = TextUtils.concat(nd6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.R9);
            } else if (i3 == 2592000) {
                this.R9 = TextUtils.concat(nd6.M0(2131748232, null), ", ", this.R9);
            } else if (i3 == 1209600) {
                this.R9 = TextUtils.concat(nd6.M0(2131748248, null), ", ", this.R9);
            } else if (i3 == 604800) {
                this.R9 = TextUtils.concat(nd6.M0(2131748217, null), ", ", this.R9);
            } else if (i3 == 86400) {
                this.R9 = TextUtils.concat(nd6.M0(2131748247, null), ", ", this.R9);
            } else {
                this.R9 = TextUtils.concat(nd6.a0(null, null, 2131748218, Integer.valueOf(i3)), ", ", this.R9);
            }
        }
        TextPaint textPaint = brb.T2;
        CharSequence charSequence2 = this.R9;
        if (charSequence2 == null) {
            length = 0;
        } else {
            length = charSequence2.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence2, 0, length));
        this.N9 = ceil;
        this.O9 = ceil;
        s67 s67Var5 = this.Q5;
        if ((s67Var5.r1 && s67Var5.k.date == 2147483646) || s67Var5.w1) {
            this.N9 = ceil - hm.L(8.0f);
        }
        vc2 vc2Var = this.fb;
        if (vc2Var != null && vc2Var.N() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = s67Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.sa = nd6.S(null, Math.max(1, message5.views));
            this.ra = (int) Math.ceil(brb.T2.measureText(S2));
            this.N9 = (int) (this.ra + (((brb.T2.getTextSize() - hm.L(2.0f)) * brb.M3.getIntrinsicWidth()) / brb.M3.getIntrinsicHeight()) + hm.L(10.0f) + this.N9);
        }
        if (s67Var.D == 20) {
            nd6 D0 = nd6.D0();
            TLRPC.MessageMedia messageMedia = s67Var.k.media;
            String a0 = nd6.a0(null, null, 2131747106, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.ma = a0;
            this.la = (int) Math.ceil(brb.v2.measureText(a0));
        }
        if (this.f6 && this.k6 && ((!this.o6 || this.m6) && x2)) {
            this.va = nd6.S(null, getRepliesCount());
            this.ua = (int) Math.ceil(brb.T2.measureText(S));
            this.N9 = (int) (this.ua + (((brb.T2.getTextSize() - hm.L(2.0f)) * brb.Q3.getIntrinsicWidth()) / brb.Q3.getIntrinsicHeight()) + hm.L(10.0f) + this.N9);
        } else {
            this.va = null;
        }
        if (this.q6) {
            this.N9 = mk9.w(3.0f, brb.U3.getIntrinsicWidth(), this.N9);
        }
        if (s67Var.r1) {
            if (s67Var.m4()) {
                this.N9 = hm.L(18.0f) + this.N9;
            } else if (s67Var.n4() && s67Var.k.peer_id.channel_id != j && !s67Var.z4()) {
                this.N9 = hm.L(18.0f) + this.N9;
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
                vc2 vc2Var2 = this.fb;
                if (vc2Var2 != null && vc2Var2.h()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.m0 = new um(hm.L(14.0f), 23, this, z3);
            }
            if (this.k0 == this.Q5.e1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.m0.g(uw3.g(effect.emoticon), z2);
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
            this.N9 = hm.L(18.0f) + this.N9;
        }
        if (replace != null) {
            int i8 = this.V6;
            if (i8 == 0) {
                i8 = hm.L(1000.0f);
                this.V6 = i8;
            }
            int i9 = i8 - this.N9;
            if (s67Var.O3()) {
                if (s67Var.D == 5) {
                    L = hm.L(20.0f);
                } else {
                    L = hm.L(96.0f);
                }
                i9 -= L;
            }
            CharSequence m = uw3.m(replace, brb.T2.getFontMetricsInt(), false, null, 0);
            int ceil2 = (int) Math.ceil(brb.T2.measureText(m, 0, m.length()));
            this.Q9 = Math.min(ceil2, i9);
            if (ceil2 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, brb.T2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil2;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (s67Var.k.via_business_bot_id != j) {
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

    public final void Z3(s67 s67Var) {
        String str;
        CharSequence concat;
        int i;
        if (s67Var != null && s67Var.l5()) {
            int i2 = 0;
            if (!s67Var.k4()) {
                concat = null;
            } else {
                TLRPC.Message message = s67Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (s67Var.Y2 == null) {
                        s67Var.Y2 = new SpannableString("v");
                        do2 do2Var = new do2(2131231984, 0);
                        do2Var.r = -hm.L(3.0f);
                        do2Var.F = hm.L(13.0f);
                        SpannableString spannableString = s67Var.Y2;
                        spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(s67Var.Y2, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(s67Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = bq1.n(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (s67Var.Z2 == null) {
                        s67Var.Z2 = new SpannableString("p");
                        do2 do2Var2 = new do2(2131232566, 0);
                        do2Var2.r = hm.L(1.0f);
                        do2Var2.F = hm.L(13.0f);
                        SpannableString spannableString2 = s67Var.Z2;
                        spannableString2.setSpan(do2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(s67Var.Z2, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(brb.C2.measureText((String) charSequence));
                    this.C3 = ceil;
                    this.x3 = new StaticLayout(TextUtils.ellipsize(charSequence, brb.C2, ceil, TextUtils.TruncateAt.END), brb.C2, this.C3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = brb.D2;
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
        n67 n67Var = this.L;
        if ((n67Var == null || !n67Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean a0(MotionEvent motionEvent) {
        og8 J1;
        vc2 vc2Var = this.fb;
        if (vc2Var == null) {
            J1 = null;
        } else {
            J1 = vc2Var.J1();
        }
        og8 og8Var = J1;
        int i = 0;
        if (this.Q5 != null) {
            nm nmVar = this.U0;
            if (nmVar.E() && og8Var != null && !this.Q5.s4() && !this.Q5.G2() && ((!s67.K4(this.Q5.k) || this.H5) && !this.Lb && !this.Q5.J2() && ((!this.Q5.U2() || s67.t3(this.Q5.k)) && !this.Q5.l5()))) {
                s67 s67Var = this.Q5;
                hsa hsaVar = this.da;
                if (hsaVar != null) {
                    Integer num = (Integer) hsaVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return og8Var.b(motionEvent, this, nmVar, s67Var, i);
            }
        }
        return false;
    }

    public final void a1(Canvas canvas, wc2 wc2Var, int i, boolean z) {
        uc6 uc6Var;
        uc6 uc6Var2;
        uc6 uc6Var3;
        if (!z) {
            if (wc2Var.n && (uc6Var3 = wc2Var.m) != null) {
                uc6Var3.a();
            }
        } else if (!wc2Var.n && (uc6Var = wc2Var.m) != null) {
            uc6Var.c = -1L;
            uc6Var.b = -1L;
        }
        wc2Var.n = z;
        float[] fArr = wc2Var.o;
        RectF rectF = wc2Var.d;
        if (!z && ((uc6Var2 = wc2Var.m) == null || !uc6Var2.d())) {
            uc6 uc6Var4 = wc2Var.m;
            if (uc6Var4 != null) {
                uc6Var4.b = -1L;
                return;
            }
            return;
        }
        uc6 uc6Var5 = wc2Var.m;
        if (uc6Var5 == null) {
            uc6Var5 = new uc6();
            wc2Var.m = uc6Var5;
            uc6Var5.D = true;
            uc6Var5.t = 3.5f;
            uc6Var5.u = 0.5f;
        }
        uc6Var5.g(brb.p1(0.1f, i), brb.p1(0.3f, i), brb.p1(0.3f, i), brb.p1(1.25f, i));
        Arrays.fill(fArr, hm.L(6.0f));
        RectF rectF2 = hm.P;
        rectF2.set(rectF.left - hm.L(6.0f), rectF.top - hm.L(4.0f), rectF.right + hm.L(6.0f), rectF.bottom + hm.L(4.0f));
        wc2Var.m.e(rectF2);
        wc2Var.m.i(fArr);
        wc2Var.m.x.setStrokeWidth(hm.L(1.0f));
        wc2Var.m.draw(canvas);
        invalidate();
    }

    public final int a2(int i) {
        return brb.v0(i, this.dc);
    }

    public final float a3() {
        id2 id2Var = this.vb;
        boolean z = id2Var.G1;
        boolean z2 = this.w1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return hm.R1(f2, f, id2Var.L1);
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
        int i10 = -hm.L(i + 92);
        id2 id2Var = this.vb;
        boolean z = id2Var.x0;
        rc2 rc2Var = this.D4;
        q1a q1aVar = this.E4;
        float f2 = 10.0f;
        if (z && ((b = this.M1) == 3 || b == 7)) {
            int i11 = this.b7;
            float f3 = i11;
            int i12 = (int) ((f3 - id2Var.l0) + id2Var.m0);
            int i13 = (int) ((f3 - id2Var.h0) + id2Var.i0);
            if (this.Lb && !this.I6) {
                i13 = (int) ((getVideoTranscriptionProgress() * hm.L(8.0f)) + i13);
                i12 += hm.L(8.0f);
            }
            if (id2Var.l0 == 0.0f && id2Var.m0 == 0.0f) {
                i12 = i13;
            }
            if (q1aVar != null) {
                if (id2Var.o1) {
                    int L = (i13 + i10) - ((int) (hm.L(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f2 = 0.0f;
                    }
                    int L2 = L - hm.L(f2);
                    int L3 = hm.L(30.0f);
                    int i14 = i11 + i10;
                    if (!this.I4) {
                        i8 = -hm.L(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i15 = i14 + i8;
                    int i16 = i12 + i10;
                    if (this.I4) {
                        i9 = -hm.L(34.0f);
                    } else {
                        i9 = 0;
                    }
                    q1aVar.g(L2, L3, i15, i16 + i9);
                } else {
                    int L4 = (i13 + i10) - ((int) (hm.L(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f2 = 0.0f;
                    }
                    q1aVar.g(L4 - hm.L(f2), hm.L(30.0f), (i11 + i10) - ((int) (hm.L(34.0f) * getUseTranscribeButtonProgress())), (i12 + i10) - ((int) (hm.L(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (rc2Var != null) {
                int useTranscribeButtonProgress = i13 - ((int) (getUseTranscribeButtonProgress() * hm.L(34.0f)));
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
                rc2Var.h(useTranscribeButtonProgress - hm.L(i6 + i7), hm.L(30.0f));
                return;
            }
            return;
        }
        if (q1aVar != null) {
            boolean z2 = id2Var.o1;
            int i17 = this.b7 + i10;
            if (z2) {
                int L5 = i17 - ((int) (hm.L(34.0f) * getUseTranscribeButtonProgress()));
                if (this.R1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int L6 = L5 - hm.L(f);
                int L7 = hm.L(30.0f);
                int i18 = this.b7 + i10;
                if (!this.I4) {
                    i4 = -hm.L(34.0f);
                } else {
                    i4 = 0;
                }
                int i19 = i18 + i4;
                if (!this.R1) {
                    f2 = 0.0f;
                }
                int L8 = i19 - hm.L(f2);
                int i20 = this.b7 + i10;
                if (this.I4) {
                    i5 = -hm.L(34.0f);
                } else {
                    i5 = 0;
                }
                q1aVar.g(L6, L7, L8, i20 + i5);
            } else {
                int L9 = i17 - ((int) (hm.L(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.R1) {
                    f2 = 0.0f;
                }
                int L10 = L9 - hm.L(f2);
                q1aVar.g(L10, hm.L(30.0f), L10, L10);
            }
        }
        if (rc2Var != null) {
            int useTranscribeButtonProgress2 = this.b7 - ((int) (getUseTranscribeButtonProgress() * hm.L(34.0f)));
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
            rc2Var.h(useTranscribeButtonProgress2 - hm.L(i2 + i3), hm.L(30.0f));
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
        yj8 yj8Var;
        yj8 yj8Var2;
        s67 s67Var = this.Q5;
        if (s67Var != null && s67Var.S3()) {
            hd2 hd2Var = this.x2;
            if (hd2Var != null && (yj8Var2 = hd2Var.n) != null) {
                yj8Var2.c();
            }
            hd2 hd2Var2 = this.x2;
            if (hd2Var2 != null && (yj8Var = hd2Var2.m) != null) {
                yj8Var.c();
            }
        }
    }

    public final void b1(Canvas canvas, float f) {
        q67 q67Var;
        m79 m79Var;
        Paint paint;
        wc2 wc2Var;
        wc2 wc2Var2;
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
                compactLeft = Math.max(compactLeft, this.s3 + q67Var.c);
            }
            if (this.O1) {
                nm nmVar = this.U0;
                if (nmVar.R0) {
                    compactLeft = Math.max(compactLeft, nmVar.w());
                }
            }
            if (this.w9 && this.h9 != null) {
                compactLeft = Math.max(compactLeft, getCompactLeft() + this.r9);
            }
            if (this.wc && (wc2Var2 = this.uc) != null) {
                compactLeft = Math.max(compactLeft, wc2Var2.d.right);
            }
            if (this.xc && (wc2Var = this.vc) != null) {
                compactLeft = Math.max(compactLeft, wc2Var.d.right);
            }
            if (!this.O.p) {
                compactLeft = Math.max(compactLeft, m79Var.b + m79Var.o);
            }
            if (this.Q5.D != 0 && !this.O1) {
                compactLeft = Math.max(compactLeft, getBackgroundDrawableRight() - hm.L(10.0f));
            }
            if (this.M9 != null) {
                compactLeft = Math.max(compactLeft, this.P9 + this.N9);
            }
            float L = hm.L(8.0f);
            RectF rectF = hm.P;
            rectF.set(L, hm.L(2.0f) + getPaddingTop(), Math.min(compactLeft + L, getMeasuredWidth() - L), getMeasuredHeight() - hm.L(2.0f));
            this.Dd.setColor(brb.v0(brb.ua, this.dc));
            this.Dd.setAlpha((int) (paint.getAlpha() * f));
            float L2 = hm.L(rha.U0);
            canvas.drawRoundRect(rectF, L2, L2, this.Dd);
        }
    }

    public final Drawable b2(String str) {
        Drawable drawable;
        wqb wqbVar = this.dc;
        if (wqbVar != null) {
            drawable = wqbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return brb.P0(str);
    }

    public final boolean b3() {
        s67 s67Var;
        if (!v2()) {
            if (!this.f6 || this.i6 || ((this.H6 && !this.l6) || (s67Var = this.Q5) == null || s67Var.O3() || !this.Q5.j5())) {
                s67 s67Var2 = this.Q5;
                if (s67Var2 == null || s67.B0(s67Var2.k) != 489000) {
                    s67 s67Var3 = this.Q5;
                    if (s67Var3 != null) {
                        if (s67Var3.l2 || s67Var3.k.guestchat_via_from != null) {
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
        int L;
        int extraTextX;
        int i;
        int L2;
        int i2;
        if (getDelegate() != null && getDelegate().l2() != null && getDelegate().l2().y(this.Q5)) {
            dpb l2 = getDelegate().l2();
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
                    i2 = this.p0 - hm.L(10.0f);
                } else {
                    boolean z = this.U1;
                    int i4 = this.p0;
                    if (z) {
                        L2 = hm.L(1.0f);
                    } else {
                        L2 = hm.L(1.0f);
                    }
                    i2 = L2 + i4;
                }
                getDelegate().l2().b0(hm.L(10.0f) + i2 + this.a2, this.Y1);
            } else if (c == 1) {
                S3();
                getDelegate().l2().b0((int) this.s3, (int) this.t3);
            } else if (c == 3) {
                n67 n67Var = this.L;
                if (n67Var != null && !n67Var.i) {
                    i = (int) this.s3;
                } else {
                    float f = 12.0f;
                    if (this.Q5.O3()) {
                        i = getExtraTextX() + hm.L(12.0f) + this.N6;
                        if (this.Q5.D == 19) {
                            i -= Math.max(0, (hm.L(14.0f) + (Math.max(this.X7, this.Z7) + i)) - hm.q.x);
                        }
                    } else {
                        boolean z2 = this.C6;
                        int i5 = this.N6;
                        if (z2) {
                            L = hm.L(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.K) {
                                f = 18.0f;
                            }
                            L = hm.L(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = L + extraTextX;
                    }
                }
                int L3 = ((int) (i + this.vb.h0)) - hm.L(1.33f);
                int i6 = this.r0;
                S3();
                dpb l22 = getDelegate().l2();
                int L4 = hm.L(10.0f) + L3;
                dd2 dd2Var = this.s0;
                if (dd2Var != null) {
                    i3 = dd2Var.o;
                }
                l22.b0(L4 - i3, hm.L(22.0f) + i6);
            } else {
                getDelegate().l2().b0(this.o0, this.u0);
            }
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        vc2 vc2Var = this.fb;
        if (vc2Var != null) {
            vc2Var.U0(this, reactionCount, z, f, f2);
        }
    }

    public final void c0(boolean z) {
        s67 s67Var;
        boolean z2;
        s67 s67Var2;
        byte[] bArr;
        hd2 hd2Var = this.x2;
        if (hd2Var != null && hd2Var.k != null && (s67Var = this.Q5) != null && s67Var.S3()) {
            TLRPC.MessageMedia m1 = s67.m1(this.Q5);
            boolean z3 = false;
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) m1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            mk8 mk8Var = this.x2.k;
            if (z2) {
                jaa B = jaa.B(this.a6);
                if (this.Q5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + s67Var2.D1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            fn0 fn0Var = mk8Var.f;
            if (fn0Var.f != z3) {
                fn0Var.a(z3, z);
            }
        }
    }

    public final void c1(android.graphics.Canvas r46, boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.c1(android.graphics.Canvas, boolean):void");
    }

    public Paint c2(String str) {
        Paint paint;
        wqb wqbVar = this.dc;
        if (wqbVar != null) {
            paint = wqbVar.d(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return brb.T0(str);
    }

    public final d86 c3() {
        d86 d86Var;
        ArrayList arrayList = this.w4;
        if (!arrayList.isEmpty()) {
            d86Var = (d86) arrayList.get(0);
            arrayList.remove(0);
        } else {
            d86Var = new d86(true);
        }
        d86Var.reset();
        this.x4.add(d86Var);
        return d86Var;
    }

    public final void c4(int i, int i2) {
        ArrayList arrayList;
        q67 q67Var = this.m3;
        id2 id2Var = this.vb;
        if (q67Var != null && (arrayList = q67Var.e) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                p67 p67Var = (p67) obj;
                ArrayList arrayList2 = p67Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((isa) obj2).i((i - p67Var.p(this.m3.e, id2Var)) - this.s3, getWidth(), (i2 - p67Var.p(this.m3.e, id2Var)) - this.t3);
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
                ((isa) obj3).i(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            ArrayList arrayList4 = getMessageObject().B2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                p67 p67Var2 = (p67) obj4;
                ArrayList arrayList5 = p67Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((isa) obj5).i((i - p67Var2.p(getMessageObject().B2, id2Var)) - this.u0, getWidth(), (i2 - p67Var2.p(getMessageObject().B2, id2Var)) - this.u0);
                }
            }
        }
    }

    @Override
    public final void computeScroll() {
        super.computeScroll();
        mk1 mk1Var = this.w;
        if (mk1Var != null) {
            mk1Var.b();
        }
    }

    public final boolean d0(MotionEvent motionEvent) {
        wc2 wc2Var;
        wc2 wc2Var2;
        wc2 wc2Var3;
        wc2 wc2Var4;
        vc2 vc2Var;
        int i;
        bd2 bd2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.wc && !this.xc) {
            if (this.Q7 != null && (vc2Var = this.fb) != null && vc2Var.c0()) {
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
                            hg0 hg0Var = this.Xa;
                            if (hg0Var != null) {
                                hg0Var.setHotspot(x, P1);
                                this.f8 = false;
                                this.g8 = true;
                                postDelayed(new mc2(this, (byte) 3), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            v51 v51Var = this.Sa;
                            if (v51Var != null) {
                                v51Var.c(true);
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
                            hg0 hg0Var2 = this.Xa;
                            if (hg0Var2 != null) {
                                if (!this.f8) {
                                    hg0Var2.setState(new int[]{16842919, 16842910});
                                    post(new mc2(this, (byte) 4));
                                } else {
                                    hg0Var2.setState(new int[0]);
                                }
                                this.f8 = false;
                                this.g8 = false;
                                invalidate();
                            }
                            v51 v51Var2 = this.Sa;
                            if (v51Var2 != null) {
                                v51Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.Ka;
                            vc2 vc2Var2 = this.fb;
                            if (z) {
                                if (vc2Var2 != null) {
                                    TLRPC.Chat chat = this.Ha;
                                    if (chat != null) {
                                        vc2Var2.T1(this, chat, this.Q5.k.fwd_from.channel_post, this.h1, this.i1, false);
                                        bd2Var = this;
                                    } else {
                                        bd2Var = this;
                                        TLRPC.User user = bd2Var.Fa;
                                        if (user != null) {
                                            vc2Var2.W(bd2Var, user, bd2Var.h1, bd2Var.i1);
                                        } else if (bd2Var.Ia != null) {
                                            vc2Var2.N0(bd2Var);
                                        }
                                    }
                                }
                            } else {
                                bd2Var = this;
                                if (vc2Var2 != null && (bd2Var.Q5.B2() || bd2Var.Q5.e4() || bd2Var.M7 || ((message = bd2Var.Q5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    bd2Var.fb.H(bd2Var, bd2Var.Q5.N1(), x, P1, false);
                                }
                            }
                        }
                    } else {
                        bd2Var = this;
                        if (motionEvent.getAction() == 3) {
                            bd2Var.e8 = false;
                            bd2Var.f8 = false;
                            hg0 hg0Var3 = bd2Var.Xa;
                            if (hg0Var3 != null) {
                                hg0Var3.setState(new int[0]);
                            }
                            bd2Var.invalidate();
                            v51 v51Var3 = bd2Var.Sa;
                            if (v51Var3 != null) {
                                v51Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= bd2Var.U7 && x <= i) {
                                float f2 = bd2Var.V7;
                                if (P1 >= f2 && P1 <= f2 + bd2Var.W7) {
                                    if (bd2Var.Xa != null && bd2Var.g8) {
                                        if (Math.sqrt(Math.pow((bd2Var.getY() + P1) - bd2Var.j8, 2.0d) + Math.pow(x - bd2Var.i8, 2.0d)) > 0.75d) {
                                            bd2Var.g8 = false;
                                        }
                                    }
                                }
                            }
                            bd2Var.e8 = false;
                            bd2Var.f8 = false;
                            bd2Var.g8 = false;
                            hg0 hg0Var4 = bd2Var.Xa;
                            if (hg0Var4 != null) {
                                hg0Var4.setState(new int[0]);
                            }
                            bd2Var.invalidate();
                            v51 v51Var4 = bd2Var.Sa;
                            if (v51Var4 != null) {
                                v51Var4.c(false);
                            }
                        }
                    }
                    return bd2Var.e8;
                }
                bd2Var = this;
                return bd2Var.e8;
            }
        } else {
            float x2 = motionEvent.getX();
            float P12 = P1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.fb != null) {
                    if (this.wc && (wc2Var4 = this.uc) != null && F2(wc2Var4, x2, P12)) {
                        wc2Var2 = this.uc;
                    } else if (this.xc && (wc2Var3 = this.vc) != null && F2(wc2Var3, x2, P12)) {
                        wc2Var2 = this.vc;
                    } else {
                        wc2Var2 = null;
                    }
                    if (wc2Var2 != null && (wc2Var2.a || this.fb.c0())) {
                        this.zc = wc2Var2;
                        wc2Var2.e.c(true);
                        hg0 hg0Var5 = wc2Var2.k;
                        if (hg0Var5 != null) {
                            hg0Var5.setHotspot(x2, P12);
                            wc2Var2.k.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        v();
                        return true;
                    }
                }
            } else if (action == 1) {
                wc2 wc2Var5 = this.zc;
                if (wc2Var5 != null) {
                    o();
                    g3();
                    playSoundEffect(0);
                    if (wc2Var5.a) {
                        TLRPC.Chat chat2 = this.Ha;
                        if (chat2 != null) {
                            this.fb.T1(this, chat2, this.Q5.k.fwd_from.channel_post, this.h1, this.i1, false);
                            return true;
                        }
                        TLRPC.User user2 = this.Fa;
                        vc2 vc2Var3 = this.fb;
                        if (user2 != null) {
                            vc2Var3.W(this, user2, this.h1, this.i1);
                            return true;
                        }
                        vc2Var3.N0(this);
                        return true;
                    }
                    this.fb.H(this, this.Q5.N1(), x2, P12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    g3();
                } else if (action == 2 && (wc2Var = this.zc) != null && !F2(wc2Var, x2, P12)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.d1(android.graphics.Canvas):void");
    }

    public final float d2(float f) {
        float f2;
        float f3;
        if (y2() && this.M9 != null) {
            return getCompactNameTimeY();
        }
        if (I3() && this.M1 != 7) {
            return ((getPhotoBottom() + this.w0) - hm.L(7.3f)) - this.M9.getHeight();
        }
        int i = this.e7;
        if (!this.G && !this.F) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float L = ((i - hm.L(f2)) - this.M9.getHeight()) + f;
        boolean z = this.Lb;
        id2 id2Var = this.vb;
        if (z && !v2()) {
            if (this.K) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            L -= (1.0f - getVideoTranscriptionProgress()) * (this.O.i(id2Var.L1) + hm.L(f3));
        }
        n67 n67Var = this.L;
        if (n67Var != null) {
            m67 m67Var = n67Var.m;
            float f4 = L + m67Var.h;
            if (m67Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (id2Var.j0 - id2Var.k0) + L;
    }

    public final s57 d3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        s57 s57Var = (s57) b2(str);
        s67 s67Var = this.Q5;
        if (s67Var != null && s67Var.O3() && R2()) {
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
            wqb wqbVar = this.dc;
            int i5 = k4d.c[0];
            if (wqbVar != null) {
                i2 = wqbVar.j(i5);
            } else {
                i2 = brb.lm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (wqbVar != null) {
                    o = wqbVar.a();
                } else {
                    o = brb.I.o();
                }
                int b = k4d.b(wqbVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int v = brb.v(i3, b);
                if (r1 != 0) {
                    v = brb.v(v, brb.v0(brb.Sc, wqbVar));
                }
                valueOf = Integer.valueOf(v);
            }
            if (valueOf != null) {
                s57[] s57VarArr = this.qc;
                if (s57VarArr == null) {
                    s57VarArr = new s57[4];
                    this.qc = s57VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (s57VarArr[i6] == null) {
                    s57VarArr[i6] = new s57(i, true, r1, this.dc);
                }
                s57 s57Var2 = this.qc[i6];
                s57Var2.w = valueOf;
                return s57Var2;
            }
        }
        return s57Var;
    }

    public void d4() {
        int i;
        s67 s67Var = this.Q5;
        if (s67Var == null) {
            return;
        }
        float f = this.wd + this.xd;
        if (!s67Var.O3() || this.Q5.D2) {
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
            f += hm.L(71 - i) * this.Z6;
        }
        setTranslationX(f);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s67 s67Var;
        if (i == op7.m1) {
            setSpoilersSuppressed(false);
        } else if (i == op7.l1) {
            setSpoilersSuppressed(true);
        } else if (i == op7.E0) {
            TLRPC.User user = this.wa;
            if (user != null && user.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.Q5);
            }
        } else if (i == op7.l4) {
            invalidate();
        } else if (i == op7.X2 && (s67Var = this.Q5) != null) {
            TLRPC.MessageMedia messageMedia = s67Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                z3(s67Var, this.L, this.G, this.F, this.H, false);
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
        s67 s67Var = this.Q5;
        if (s67Var == null || s67Var.y2 == null || s67Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.i0 + this.u0;
        motionEvent.offsetLocation(-this.o0, -topicSeparatorTopPadding);
        zn9 zn9Var = this.Q5.y2;
        vc2 vc2Var = this.fb;
        zn9Var.E = this;
        zn9Var.F = vc2Var;
        boolean L = zn9Var.L(motionEvent);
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
                TLRPC.TodoItem todoItem = ((ad2) arrayList.get(i2)).t;
                if (todoItem != null && todoItem.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void e3(s67 s67Var) {
        final int i = this.a6;
        hb2 hb2Var = new hb2(this, s67Var, (byte) 6);
        bq3 bq3Var = gh8.a;
        TLRPC.Document F0 = s67Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (!ye7.t1(i).m4.D0.f && gh8.b.get(Long.valueOf(j)) == null && !gh8.c.containsKey(Long.valueOf(j))) {
                HashMap hashMap = gh8.d;
                ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j));
                if (arrayList != null) {
                    arrayList.add(hb2Var);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(hb2Var);
                hashMap.put(Long.valueOf(j), arrayList2);
                final TLRPC.Message message = s67Var.k;
                final String language = nd6.D0().y.getLanguage();
                final float f = hm.p;
                bq3 bq3Var2 = gh8.a;
                if (bq3Var2 == null) {
                    bq3Var2 = new bq3("pkpass", true);
                    gh8.a = bq3Var2;
                }
                bq3Var2.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh8.run():void");
                    }
                });
            }
        }
    }

    public final void e4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.e4():void");
    }

    @Override
    public final void f(Canvas canvas, float f) {
        if (this.zd == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.Ad.rewind();
        this.Ad.addRoundRect(this.zd, hm.L(8.0f), hm.L(8.0f), Path.Direction.CW);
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
        isa isaVar;
        int i3;
        int i4;
        q67 q67Var;
        q67 q67Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        n67 n67Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.Q5.z2() && (n67Var = this.L) != null && !n67Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof bd2) {
                        bd2 bd2Var = (bd2) childAt;
                        n67 currentMessagesGroup = bd2Var.getCurrentMessagesGroup();
                        k67 currentPosition = bd2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.L.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && bd2Var != this) {
                                motionEvent.offsetLocation(getLeft() - bd2Var.getLeft(), getTop() - bd2Var.getTop());
                                boolean f0 = bd2Var.f0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - bd2Var.getLeft()), -(getTop() - bd2Var.getTop()));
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
                id2 id2Var = this.vb;
                if (actionMasked == 0) {
                    int i11 = this.o0;
                    if (x >= i11 && P1 >= (i7 = this.u0)) {
                        s67 s67Var = this.Q5;
                        if (x <= i11 + s67Var.v2 && P1 <= s67Var.V5(id2Var) + i7) {
                            ArrayList arrayList = this.Q5.B2;
                            for (int i12 = 0; i12 < arrayList.size() && ((p67) arrayList.get(i12)).p(this.Q5.B2, id2Var) <= P1; i12++) {
                                p67 p67Var = (p67) arrayList.get(i12);
                                if (p67Var.l()) {
                                    i8 = (int) this.Q5.x2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = p67Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    isa isaVar2 = (isa) obj;
                                    boolean z2 = z;
                                    if (isaVar2.getBounds().contains((x - this.o0) + i8, (int) ((P1 - this.u0) - p67Var.p(this.Q5.B2, id2Var)))) {
                                        this.O5 = isaVar2;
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
                            if (f3 >= f4 && f <= f2 + q67Var.c && f3 <= f4 + q67Var.c(id2Var)) {
                                ArrayList arrayList3 = this.m3.e;
                                for (int i14 = 0; i14 < arrayList3.size() && ((p67) arrayList3.get(i14)).p(this.m3.e, id2Var) <= f3; i14++) {
                                    p67 p67Var2 = (p67) arrayList3.get(i14);
                                    if (p67Var2.l()) {
                                        i6 = (int) this.m3.d;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = p67Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        isa isaVar3 = (isa) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (isaVar3.getBounds().contains((int) ((f - this.s3) + i6), (int) ((f3 - this.t3) - p67Var2.p(this.m3.e, id2Var)))) {
                                            this.O5 = isaVar3;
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
                            if (f8 > f9 && f6 <= f7 + q67Var2.c && f8 <= f9 + q67Var2.c(id2Var)) {
                                ArrayList arrayList6 = this.q3.e;
                                for (int i16 = 0; i16 < arrayList6.size() && ((p67) arrayList6.get(i16)).p(this.q3.e, id2Var) <= f8; i16++) {
                                    p67 p67Var3 = (p67) arrayList6.get(i16);
                                    if (p67Var3.l()) {
                                        i5 = (int) this.q3.d;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = p67Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        isa isaVar4 = (isa) obj3;
                                        if (isaVar4.getBounds().contains((int) ((f6 - this.u5) + i5), (int) ((f8 - this.v5) - p67Var3.p(this.q3.e, id2Var)))) {
                                            this.O5 = isaVar4;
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
                    q67 q67Var3 = this.q3;
                    if (q67Var3 != null) {
                        ArrayList arrayList8 = q67Var3.e;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            p67 p67Var4 = (p67) obj4;
                            ArrayList arrayList9 = p67Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((isa) obj5).getBounds();
                                this.ic.addRect(bounds.left, p67Var4.p(this.q3.e, id2Var) + bounds.top, bounds.right, p67Var4.p(this.q3.e, id2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    q67 q67Var4 = this.m3;
                    if (q67Var4 != null) {
                        ArrayList arrayList10 = q67Var4.e;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            p67 p67Var5 = (p67) obj6;
                            ArrayList arrayList11 = p67Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((isa) obj7).getBounds();
                                this.ic.addRect(bounds2.left, p67Var5.p(this.m3.e, id2Var) + bounds2.top, bounds2.right, p67Var5.p(this.m3.e, id2Var) + bounds2.bottom, Path.Direction.CW);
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
                                p67 p67Var6 = (p67) obj8;
                                ArrayList arrayList13 = p67Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((isa) obj9).getBounds();
                                    this.ic.addRect(bounds3.left, p67Var6.p(this.Q5.B2, id2Var) + bounds3.top, bounds3.right, p67Var6.p(this.Q5.B2, id2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.ic;
                    RectF rectF = this.c4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.P5 = true;
                    this.O5.q = new mc2(this, (byte) 9);
                    q67 q67Var5 = this.q3;
                    if (q67Var5 != null) {
                        ArrayList arrayList14 = q67Var5.e;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            p67 p67Var7 = (p67) obj10;
                            if (p67Var7.l()) {
                                i4 = (int) this.q3.d;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = p67Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((isa) obj11).j((x - this.u5) + i4, (P1 - p67Var7.p(this.q3.e, id2Var)) - this.v5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    q67 q67Var6 = this.m3;
                    if (q67Var6 != null) {
                        ArrayList arrayList16 = q67Var6.e;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            p67 p67Var8 = (p67) obj12;
                            if (p67Var8.l()) {
                                i3 = (int) this.m3.d;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = p67Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((isa) obj13).j((x - this.s3) + i3, (P1 - p67Var8.p(this.m3.e, id2Var)) - this.t3, sqrt, false);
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
                                p67 p67Var9 = (p67) obj14;
                                if (p67Var9.l()) {
                                    i2 = (int) this.Q5.x2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = p67Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((isa) obj15).j((x - this.o0) + i2, (P1 - p67Var9.p(this.Q5.B2, id2Var)) - this.u0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof u99) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof bd2) {
                                bd2 bd2Var2 = (bd2) childAt2;
                                ArrayList arrayList20 = bd2Var2.gc;
                                if (bd2Var2.getMessageObject() != null && bd2Var2.getMessageObject().N1() == getMessageObject().e1() && !arrayList20.isEmpty()) {
                                    ((isa) arrayList20.get(0)).q = new hb2(this, bd2Var2, (byte) 8);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((isa) obj16).j(isaVar.getBounds().centerX(), isaVar.getBounds().centerY(), sqrt, false);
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

    public final void f1(float r43, float r44, android.graphics.Canvas r45, java.util.ArrayList r46, float r47, boolean r48, float r49, boolean r50, boolean r51, boolean r52, boolean r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.f1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final boolean f2() {
        if (this.m3 != null) {
            return true;
        }
        return false;
    }

    public final void f3() {
        s67 s67Var = this.Q5;
        if (s67Var != null && s67Var.B2 != null) {
            for (int i = 0; i < this.Q5.B2.size(); i++) {
                p67 p67Var = (p67) this.Q5.B2.get(i);
                hg0 hg0Var = p67Var.T;
                if (hg0Var != null) {
                    hg0Var.setCallback(this);
                    p67Var.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.m3 != null) {
            for (int i2 = 0; i2 < this.m3.e.size(); i2++) {
                p67 p67Var2 = (p67) this.m3.e.get(i2);
                hg0 hg0Var2 = p67Var2.T;
                if (hg0Var2 != null) {
                    hg0Var2.setCallback(this);
                    p67Var2.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (v2()) {
            invalidate();
        }
    }

    public final fp9 f4() {
        if (this.Q5 != null && R2()) {
            return (fp9) this.Q5.y2.g.get(0);
        }
        return null;
    }

    @Override
    public final void g(float f) {
        s67 s67Var = this.Q5;
        if (s67Var == null) {
            return;
        }
        s67Var.b0 = f;
        MediaController.z().k0(this.Q5, f);
        W3();
    }

    public final void g0() {
        byte b;
        s67 s67Var = this.Q5;
        if (s67Var != null) {
            TLRPC.MessageMedia n1 = s67.n1(s67Var.k);
            if ((n1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) n1).game_outcome != null && !this.R) {
                Drawable t = this.U0.t();
                if (t instanceof p49) {
                    p49 p49Var = (p49) t;
                    if ((p49Var.n0 != null || p49Var.Z0) && !this.R && (b = p49Var.K) != 1 && b == 2) {
                        if (!p49Var.Y0) {
                            float o = p49Var.o();
                            if (p49Var.V0 != null) {
                                o = p49Var.b0 / p49Var.b1;
                            }
                            if (o <= 0.95f) {
                                return;
                            }
                        }
                        this.R = true;
                        vc2 vc2Var = this.fb;
                        if (vc2Var != null) {
                            vc2Var.l1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void g1(Canvas canvas) {
        float f;
        float f2;
        float L;
        float L2;
        int i;
        int i2;
        Canvas canvas2;
        s67 s67Var = this.Q5;
        if (s67Var != null && !s67Var.q4()) {
            float f3 = this.u0;
            id2 id2Var = this.vb;
            if (id2Var.m2) {
                float f4 = id2Var.o2;
                float f5 = id2Var.L1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (id2Var.L1 != 1.0f && id2Var.H0) {
                canvas.save();
                s57 s57Var = this.L6;
                if (s57Var != null) {
                    Rect bounds = s57Var.getBounds();
                    if (this.Q5.O3() && !this.C6 && !this.G) {
                        canvas.clipRect(hm.L(4.0f) + bounds.left, hm.L(4.0f) + bounds.top, bounds.right - hm.L(10.0f), bounds.bottom - hm.L(4.0f));
                    } else {
                        canvas.clipRect(hm.L(4.0f) + bounds.left, hm.L(4.0f) + bounds.top, bounds.right - hm.L(4.0f), bounds.bottom - hm.L(4.0f));
                    }
                }
                zk7 zk7Var = this.Nc;
                if (zk7Var != null && zk7Var.h) {
                    s67 s67Var2 = this.Q5;
                    f1(this.o0, f, canvas, s67Var2.B2, s67Var2.x2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    f1(this.o0, f, canvas, id2Var.I0, id2Var.O0, false, 1.0f - id2Var.L1, true, false, false, false);
                    s67 s67Var3 = this.Q5;
                    f1(this.o0, f, canvas, s67Var3.B2, s67Var3.x2, true, id2Var.L1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = id2Var.E1;
            if (z && this.L6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.v1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float A = te4.A(1.0f, id2Var.L1, this.Q5.V5(id2Var) * i2, f3);
                    float f6 = id2Var.o2;
                    if (this.v1) {
                        i3 = 1;
                    }
                    f2 = A;
                    f = f6 - ((this.Q5.V5(id2Var) * i3) * id2Var.L1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = hm.P;
                rectF.set(this.L6.getBounds());
                if (this.Q5.O3() && !this.C6 && !this.G) {
                    rectF.left += hm.L(4.0f);
                    L = rectF.right - hm.L(10.0f);
                    rectF.right = L;
                } else {
                    rectF.left += hm.L(4.0f);
                    L = rectF.right - hm.L(4.0f);
                    rectF.right = L;
                }
                float f7 = rectF.left;
                float f8 = id2Var.o2;
                canvas.clipRect(f7, f8, L, this.Q5.V5(id2Var) + f8 + hm.L(4.0f));
                s67 s67Var4 = this.Q5;
                f1(this.o0, f, canvas, s67Var4.B2, s67Var4.x2, false, 1.0f - id2Var.L1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.L6.getBounds());
                if (this.Q5.O3() && !this.C6 && !this.G) {
                    rectF.left += hm.L(4.0f);
                    L2 = rectF.right - hm.L(10.0f);
                    rectF.right = L2;
                } else {
                    rectF.left += hm.L(4.0f);
                    L2 = rectF.right - hm.L(4.0f);
                    rectF.right = L2;
                }
                canvas.clipRect(rectF.left, this.u0, L2, hm.L(4.0f) + this.Q5.V5(id2Var) + i);
                s67 s67Var5 = this.Q5;
                f1(this.o0, f2, canvas, s67Var5.B2, s67Var5.x2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            s67 s67Var6 = this.Q5;
            f1(this.o0, f, canvas, s67Var6.B2, s67Var6.x2, true, 1.0f, true, false, false, false);
        }
    }

    public final boolean g2() {
        if (v2()) {
            s67 s67Var = this.Q5;
            if (s67Var.D != 27 && !s67Var.q4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g3() {
        wc2 wc2Var = this.zc;
        if (wc2Var != null) {
            hg0 hg0Var = wc2Var.k;
            if (hg0Var != null) {
                hg0Var.setState(StateSet.NOTHING);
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
        return new jc2(this);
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
        ln0[] ln0VarArr = (ln0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ln0.class);
        for (int length = ln0VarArr.length - 1; length >= 0; length--) {
            int spanStart = spannableStringBuilder.getSpanStart(ln0VarArr[length]);
            int spanEnd = spannableStringBuilder.getSpanEnd(ln0VarArr[length]);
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

    public defpackage.hn[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.getAnimatedEmojiSpans():hn[]");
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

    public k57 getBackgroundDrawable() {
        return this.gb;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        k67 k67Var = this.M;
        int i2 = 0;
        if (k67Var != null) {
            int i3 = 4;
            if ((k67Var.l & 4) == 0) {
                i = hm.L(3.0f);
            } else {
                i = 0;
            }
            if ((this.M.l & 8) == 0) {
                s67 s67Var = this.Q5;
                if (s67Var != null && s67Var.O3()) {
                    i3 = 3;
                }
                i += hm.L(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.K;
        if (!z || !this.J) {
            if (z) {
                i2 = hm.L(1.0f);
            } else {
                i2 = hm.L(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.e7) - i2) + i;
        if (!this.C6) {
            if (this.J) {
                backgroundDrawableTop += hm.L(1.0f);
            }
            if (this.K) {
                return hm.L(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        s67 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.O3()) {
            boolean z = this.Lb;
            int i3 = this.d7 - this.b7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * hm.L(9.0f)));
            }
            if (this.C6) {
                i2 = hm.L(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.Lb) {
            if (!O2()) {
                if ((this.f6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || s67.B0(messageObject.k) == 489000)) && this.G6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = hm.L(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * hm.L(6.0f)));
        } else {
            if (!O2()) {
                if ((this.f6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || s67.B0(messageObject.k) == 489000)) && this.G6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int L = hm.L(f2);
            if (!this.C6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + hm.L(f) + L;
        }
        n67 n67Var = this.L;
        if (n67Var != null && !n67Var.i && (i = this.M.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.Lb) {
            if (this.K) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * hm.L(6.0f)));
            }
        } else if (!this.C6 && this.K) {
            return hm.L(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int L;
        int i;
        int backgroundDrawableLeft;
        s67 s67Var;
        s67 s67Var2;
        int i2 = this.b7;
        if (this.Lb) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * hm.L(3.0f)));
            if (this.K && (s67Var2 = this.Q5) != null && s67Var2.O3()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * hm.L(6.0f)));
            }
            if (this.K && ((s67Var = this.Q5) == null || !s67Var.O3())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * hm.L(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.C6) {
                L = 0;
            } else {
                L = hm.L(3.0f);
            }
            i = i2 - L;
            if (!this.C6 && this.K) {
                i -= hm.L(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        k67 k67Var = this.M;
        int i2 = 0;
        if (k67Var != null && (k67Var.l & 4) == 0) {
            i = 0 - hm.L(3.0f);
        } else {
            i = 0;
        }
        if (!this.J) {
            i2 = hm.L(1.0f);
        }
        int i3 = i + i2;
        if (!this.C6 && this.J) {
            return i3 - hm.L(1.0f);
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
        id2 id2Var = this.vb;
        if (id2Var.C1) {
            return hm.U1(id2Var.L1, id2Var.B1, this.e0);
        }
        return this.e0;
    }

    @Override
    public int getBoundsLeft() {
        boolean z;
        int i;
        int i2;
        float f;
        int L;
        int i3;
        float f2;
        s67 s67Var = this.Q5;
        if (s67Var != null && s67Var.O3()) {
            z = true;
        } else {
            z = false;
        }
        if (b3()) {
            if (this.M != null) {
                f2 = 73.0f;
            } else {
                s67 s67Var2 = this.Q5;
                if (s67Var2 != null && s67Var2.j2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = hm.L(f2);
        } else {
            i = 0;
        }
        if (z && (W(this.Q5) || this.I4)) {
            i2 = hm.L(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.I5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            s67 s67Var3 = this.Q5;
            if (s67Var3 != null && s67Var3.O3()) {
                L = (getMeasuredWidth() - widthForButtons) - hm.L(10.0f);
            } else {
                int i4 = this.N6;
                if (!this.C6 && !this.K) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                L = i4 + hm.L(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((wp0) arrayList.get(i6)).c * widthForButtons)) + L);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.T != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.T.j()) - hm.L(18.0f))) / 2);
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
        int L;
        s67 s67Var = this.Q5;
        if (s67Var != null && !s67Var.O3() && (W(this.Q5) || this.I4)) {
            i = hm.L(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.I5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            s67 s67Var2 = this.Q5;
            if (s67Var2 != null && s67Var2.O3()) {
                L = (getMeasuredWidth() - getWidthForButtons()) - hm.L(10.0f);
            } else {
                int i2 = this.N6;
                if (!this.C6 && !this.K) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                L = i2 + hm.L(f);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                wp0 wp0Var = (wp0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (wp0Var.c * f2)) + L + ((int) (wp0Var.e * f2)));
            }
            backgroundDrawableRight = Math.max(backgroundDrawableRight, i3);
        }
        if (this.T != null) {
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.T.j() + getParentWidth()) + hm.L(18.0f))) / 2);
        }
        if (this.f0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public q67 getCaptionLayout() {
        return this.m3;
    }

    public float getCaptionX() {
        id2 id2Var = this.vb;
        if (id2Var.x0) {
            if (id2Var.D0) {
                this.s3 += id2Var.h0;
            } else if (id2Var.t0) {
                float f = this.s3;
                float f2 = id2Var.L1;
                this.s3 = te4.A(1.0f, f2, id2Var.r0, f * f2);
            } else if (!s67.Q4(this.Q5.k) || !TextUtils.isEmpty(this.Q5.z)) {
                this.s3 += id2Var.h0;
            }
        }
        return this.s3;
    }

    public float getCaptionY() {
        float f = this.t3;
        id2 id2Var = this.vb;
        if (id2Var.x0) {
            if (id2Var.D0) {
                return f - getTranslationY();
            }
            if (id2Var.t0) {
                float f2 = id2Var.L1;
                return te4.A(1.0f, f2, id2Var.s0, f * f2);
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
        if (rha.U0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - hm.L(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean O5 = this.Q5.O5();
        float f = this.L9;
        if (O5) {
            intrinsicHeight = b2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = brb.F3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (hm.O1()) {
            parentWidth = hm.P0();
        } else {
            parentWidth = getParentWidth();
        }
        return (parentWidth - hm.L(32.0f)) - getCompactSideMenuWidth();
    }

    public int getCompactLeft() {
        return hm.L(16.0f);
    }

    public int getCompactRight() {
        return (getMeasuredWidth() - hm.L(16.0f)) - getCompactSideMenuWidth();
    }

    public int getCurrentBackgroundLeft() {
        s57 s57Var = this.L6;
        if (s57Var == null) {
            return 0;
        }
        int i = s57Var.getBounds().left;
        if (!this.Q5.O3() && this.vb.A0 != 1.0f) {
            boolean z = this.Lb;
            if ((z || !this.C6) && !this.K) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * hm.L(6.0f)));
                }
                return i - hm.L(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        s57 s57Var = this.L6;
        if (s57Var == null) {
            return getWidth();
        }
        int i = s57Var.getBounds().right;
        if (this.Q5.O3() && this.vb.A0 != 1.0f && (((z = this.Lb) || !this.C6) && !this.K)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * hm.L(6.0f)) + i);
            }
            return hm.L(6.0f) + i;
        }
        return i;
    }

    public TLRPC.Chat getCurrentChat() {
        return this.xa;
    }

    public n67 getCurrentMessagesGroup() {
        return this.L;
    }

    public k67 getCurrentPosition() {
        return this.M;
    }

    public TLRPC.User getCurrentUser() {
        return this.wa;
    }

    public vc2 getDelegate() {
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
        int L;
        int extraTextX;
        float f;
        float L2;
        int i;
        int L3;
        int i2;
        boolean z = this.T1;
        float f2 = 0.0f;
        id2 id2Var = this.vb;
        if (z) {
            Typeface typeface = hm.a;
            L2 = this.p0 - hm.L(10.0f);
        } else {
            if (this.U1) {
                Typeface typeface2 = hm.a;
                i = this.p0;
                L3 = hm.L(1.0f);
            } else if (this.Q5.q4()) {
                Typeface typeface3 = hm.a;
                i = this.p0;
                L3 = hm.L(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.Q5.O3()) {
                    f = getExtraTextX() + hm.L(12.0f) + this.N6;
                    if (this.Q5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.X7, this.Z7) + f) + hm.L(14.0f)) - hm.q.x);
                    }
                } else {
                    boolean z2 = this.C6;
                    int i3 = this.N6;
                    if (z2) {
                        L = hm.L(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.K) {
                            f3 = 18.0f;
                        }
                        L = hm.L(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + L;
                }
                L2 = (f + id2Var.h0) - hm.L(1.33f);
            }
            L2 = L3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (id2Var != null) {
            f2 = id2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.Q5.O3() && !this.C6 && !this.K) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int L4 = (int) (((f4 - hm.L(10 + i2)) - getExtraTextX()) - L2);
        float L5 = L2 + hm.L(10.0f);
        if (Math.abs(this.c2) > 1) {
            i4 = ((L4 - hm.L(20.0f)) - this.b2) - this.c2;
        }
        return L5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.Y1;
        id2 id2Var = this.vb;
        if (!id2Var.s2) {
            f = (-id2Var.k0) + id2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.p2;
    }

    public TLRPC.TL_availableEffect getEffect() {
        s67 s67Var;
        k67 k67Var = this.M;
        if ((k67Var == null || k67Var.h) && (s67Var = this.Q5) != null) {
            return s67Var.M0();
        }
        return null;
    }

    public q67 getExplanationLayout() {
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
        m79 m79Var = this.O;
        if (h2) {
            if (m79Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += hm.L(i + 2) + this.s0.r;
        }
        if (this.x7) {
            i2 += getCommentButtonHeight();
        }
        if (!m79Var.p) {
            this.Q5.getClass();
            return i2 + m79Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = rha.U0;
        if (i >= 15) {
            return hm.L(2.0f);
        }
        if (i >= 11) {
            return hm.L(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!v2()) {
            if (!this.Q5.O3() && ((!this.C6 || this.m3 != null) && (i = rha.U0) > 11)) {
                return hm.L((i - 11) / 1.5f);
            }
            if (!this.Q5.O3() && this.Mb && this.G6 && this.Q5.D == 5) {
                return (int) ((hm.b3(this.X6, w2()) - hm.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        dd2 dd2Var = this.s0;
        if (dd2Var != null) {
            return dd2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        s67 s67Var = this.Q5;
        if (s67Var != null) {
            int i = s67Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.e4;
                if (photoSize != null) {
                    return ad4.r(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.M1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return ad4.r(null, this.N1);
                }
                TLRPC.PhotoSize photoSize2 = this.e4;
                if (photoSize2 != null) {
                    return ad4.r(null, photoSize2);
                }
            } else if (!s67Var.E0) {
                if (s67Var.y0 && !TextUtils.isEmpty(s67Var.k.attachPath)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.getIconForCurrentState():int");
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
        int L;
        int i;
        int L2;
        s67 s67Var;
        s67 s67Var2;
        int i2;
        int i3;
        float f;
        int L3;
        int parentWidth;
        k67 k67Var;
        if (v2() && this.L == null) {
            return getCompactContentWidth();
        }
        byte b = this.M1;
        if (b != 6 && b != 8 && (i2 = (s67Var2 = this.Q5).D) != 5) {
            n67 n67Var = this.L;
            int i4 = 0;
            if (n67Var != null && !n67Var.i) {
                if (hm.O1()) {
                    parentWidth = hm.P0();
                } else {
                    parentWidth = getParentWidth();
                }
                i3 = 0;
                for (int i5 = 0; i5 < this.L.e.size(); i5++) {
                    if (((k67) this.L.e.get(i5)).c != 0) {
                        break;
                    }
                    i3 = (int) (Math.ceil(((k67Var.e + k67Var.j) / 1000.0f) * parentWidth) + i3);
                }
                if (this.X6) {
                    i4 = 71;
                } else if (b3()) {
                    i4 = 48;
                }
                L3 = hm.L(i4 + 31);
            } else if (i2 == 19) {
                int i6 = s67Var2.v2;
                int L4 = hm.q.x - hm.L(52.0f);
                if (this.G6) {
                    i4 = hm.L(48.0f);
                }
                return Math.max(i6, (int) ((L4 - i4) * 0.5f));
            } else {
                i3 = this.b7;
                if (s67Var2.n2 && s67Var2.O3() && W(this.Q5)) {
                    i3 -= hm.L(25.0f);
                }
                if (this.C6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                L3 = hm.L(f);
            }
            return i3 - L3;
        }
        float f2 = 0.0f;
        if (hm.O1()) {
            min = hm.P0();
            if (this.X6) {
                f2 = 71.0f;
            } else if (b3()) {
                f2 = 42.0f;
            }
            L = hm.L(f2);
        } else {
            min = Math.min(getParentWidth(), hm.q.y);
            if (this.X6) {
                f2 = 71.0f;
            } else if (b3()) {
                f2 = 42.0f;
            }
            L = hm.L(f2);
        }
        int i7 = min - L;
        s67 s67Var3 = this.Q5;
        if (s67Var3 != null && s67Var3.n2 && s67Var3.O3() && W(this.Q5)) {
            i7 -= hm.L(25.0f);
        }
        if (this.Mb && ((s67Var = this.Q5) == null || !s67Var.S4())) {
            i = i7 - (this.b7 - (hm.b3(this.X6, w2()) - hm.u));
            L2 = hm.L(57.0f);
        } else if (this.X6 && (this.Q5.D == 5 || this.M1 == 6)) {
            return this.b7 - hm.L(57.0f);
        } else {
            i = i7 - this.b7;
            L2 = hm.L(57.0f);
        }
        return i - L2;
    }

    public int getMediaOffsetY() {
        id2 id2Var = this.vb;
        if (id2Var.a2) {
            return hm.U1(id2Var.L1, id2Var.Z1, this.X1);
        }
        return this.X1;
    }

    @Override
    public s67 getMessageObject() {
        s67 s67Var = this.R5;
        if (s67Var != null) {
            return s67Var;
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
            i = i2 - hm.L(32.0f);
        } else {
            i = this.i9;
        }
        return (int) (f + i + hm.L(2.0f) + (hm.L(20.0f) / 2));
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
        s67 s67Var = this.Q5;
        if (s67Var == null) {
            s67Var = this.R5;
        }
        if (s67Var != null && s67Var.t1 && (i = this.L0) > 0) {
            return i;
        }
        return hm.q.x;
    }

    public float getPhotoBottom() {
        if (g4()) {
            float f = this.pc;
            if (f > 0.0f) {
                return f;
            }
            return this.e7 - hm.L(5.0f);
        }
        af5 af5Var = this.X5;
        if (af5Var != null) {
            return af5Var.e + af5Var.h;
        }
        return this.U0.x();
    }

    public ImageReceiver getPhotoImage() {
        return this.U0;
    }

    public ArrayList<ad2> getPollButtons() {
        return this.Q4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().O3()) {
            return (hm.L(3.0f) + this.d7) - this.b7;
        }
        if (this.Y6) {
            return hm.L(82.0f);
        }
        if (b3()) {
            return hm.L(59.0f);
        }
        return hm.L(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.b7) - hm.L(15.0f);
    }

    public s67 getPrimaryMessageObject() {
        s67 s67Var;
        s67 s67Var2 = this.Q5;
        if (s67Var2 != null && this.L != null && s67Var2.z2()) {
            s67Var = this.L.c();
        } else {
            s67Var = null;
        }
        if (s67Var != null) {
            return s67Var;
        }
        return this.Q5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.Q0;
    }

    public m79 getReactionsLayout() {
        return this.O;
    }

    public int getRepliesCount() {
        n67 n67Var = this.L;
        if (n67Var != null && !n67Var.d.isEmpty()) {
            return ((s67) this.L.d.get(0)).M1();
        }
        return this.Q5.M1();
    }

    public wqb getResourcesProvider() {
        return this.dc;
    }

    public RectF getScrimBlockBounds() {
        return this.zd;
    }

    public q1a getSeekBarWaveform() {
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
        n67 n67Var = this.L;
        if (n67Var != null) {
            ArrayList arrayList = n67Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                s67 s67Var = (s67) obj;
                if (s67Var != null && (message2 = s67Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        s67 s67Var2 = this.Q5;
        if (s67Var2 == null || (message = s67Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        id2 id2Var = this.vb;
        if (id2Var.z1) {
            return hm.U1(id2Var.L1, id2Var.y1, this.W);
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
        id2 id2Var = this.vb;
        if (id2Var.i1) {
            i = hm.U1(id2Var.L1, id2Var.h1, this.P9);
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
                i2 = v2() ? getCommentButtonHeight() : hm.L(41.3f);
            }
        } else if (this.Q5.q4()) {
            i = -hm.L(48.0f);
            if (this.c7) {
                i -= hm.L(4.0f);
            }
            return d2(i);
        } else if (this.x7) {
            i2 = v2() ? getCommentButtonHeight() : hm.L(43.0f);
        }
        i = -i2;
        return d2(i);
    }

    public int getTopMediaOffset() {
        s67 s67Var = this.Q5;
        if (s67Var != null && s67Var.D == 14) {
            return this.X1 + this.hb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        id2 id2Var = this.vb;
        if (id2Var.v1) {
            return hm.U1(id2Var.L1, id2Var.u1, this.g0);
        }
        return this.g0;
    }

    public id2 getTransitionParams() {
        return this.vb;
    }

    public float getVideoTranscriptionProgress() {
        s67 s67Var;
        id2 id2Var = this.vb;
        if (id2Var != null && (s67Var = this.Q5) != null && s67Var.g4()) {
            boolean z = id2Var.m1;
            boolean z2 = this.I6;
            if (z) {
                float f = id2Var.L1;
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
        id2 id2Var = this.vb;
        if (id2Var.O1) {
            return hm.U1(id2Var.L1, id2Var.P1, this.K5);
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
                hg0 hg0Var = this.v8;
                if (hg0Var != null) {
                    hg0Var.setHotspot(x, P1);
                    this.v8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.Ua.i && !rectF.contains(x, P1)) {
                this.Ua.c(false);
                hg0 hg0Var2 = this.v8;
                if (hg0Var2 != null) {
                    hg0Var2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.Ua.i) {
                this.fb.G(this);
            }
            this.Ua.c(false);
            hg0 hg0Var3 = this.v8;
            if (hg0Var3 != null) {
                hg0Var3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.Ua.c(false);
            hg0 hg0Var4 = this.v8;
            if (hg0Var4 != null) {
                hg0Var4.setState(new int[0]);
            }
        }
        return this.Ua.i;
    }

    public final void h1(android.graphics.Canvas r63, float r64) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.h1(android.graphics.Canvas, float):void");
    }

    public final boolean h2() {
        dd2 dd2Var = this.s0;
        if (dd2Var != null && dd2Var.b) {
            return true;
        }
        return false;
    }

    public final void h3() {
        cd2 cd2Var = this.w2;
        if (cd2Var != null) {
            cd2Var.h = false;
        }
        v51 v51Var = this.Ta;
        if (v51Var != null) {
            v51Var.c(false);
        }
        Drawable drawable = this.J2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        cd2 cd2Var2 = this.w2;
        if (cd2Var2 != null && cd2Var2.g != null) {
            for (int i = 0; i < this.w2.g.size(); i++) {
                xc2 xc2Var = (xc2) this.w2.g.get(i);
                v51 v51Var2 = xc2Var.f;
                if (v51Var2 != null) {
                    v51Var2.c(false);
                }
                hg0 hg0Var = xc2Var.g;
                if (hg0Var != null) {
                    hg0Var.setState(StateSet.NOTHING);
                }
            }
        }
    }

    @Override
    public final void i(float f) {
        s67 s67Var = this.Q5;
        if (s67Var == null) {
            return;
        }
        s67Var.b0 = f;
        s67Var.i0 = (int) (s67Var.L0() * f);
        W3();
    }

    public final boolean i0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.i0(android.view.MotionEvent):boolean");
    }

    public final void i1(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.i1(android.graphics.Canvas):void");
    }

    public final boolean i2() {
        wqb wqbVar = this.dc;
        if (wqbVar != null) {
            return wqbVar.g();
        }
        return brb.b1();
    }

    public final void i3(int i) {
        k86 k86Var;
        k86 k86Var2 = this.u4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < k86Var2.a; i2++) {
                if (((Pair) ((ArrayList) k86Var2.e).get(i2)).second == valueOf) {
                    k86Var2.k(i2);
                }
            }
        } else {
            k86Var2.e(true);
        }
        dd2 dd2Var = this.s0;
        if (dd2Var != null && (k86Var = dd2Var.i) != null) {
            k86Var.e(true);
        }
        this.q4 = null;
        dd2 dd2Var2 = this.s0;
        if (dd2Var2 != null) {
            dd2Var2.j = null;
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
        vc2 vc2Var;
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
            if (this.jc && (vc2Var = this.fb) != null) {
                vc2Var.d();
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
        n67 n67Var = this.L;
        if (n67Var != null && n67Var.i) {
            k67 k67Var = this.M;
            if (k67Var != null && (k67Var.l & 4) != 0) {
                return this.F;
            }
            return true;
        }
        return this.F;
    }

    public final boolean j0(MotionEvent motionEvent) {
        dpb l2;
        boolean z;
        boolean z2;
        int L;
        int i;
        dd2 dd2Var;
        int L2;
        int extraTextX;
        int i2;
        n67 n67Var;
        vc2 vc2Var = this.fb;
        if (vc2Var != null && (l2 = vc2Var.l2()) != null && (l2.a() || l2.d())) {
            ArrayList arrayList = this.Q5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            zn9 zn9Var = this.Q5.y2;
            if (zn9Var != null && !zn9Var.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || f2() || z2) && ((this.k1 || this.L != null) && (this.L == null || this.fb.K()))) {
                if (this.Q5.z2() && (n67Var = this.L) != null && !n67Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof bd2) {
                                bd2 bd2Var = (bd2) childAt;
                                n67 currentMessagesGroup = bd2Var.getCurrentMessagesGroup();
                                k67 currentPosition = bd2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.L.a && (currentPosition.l & F()) != 0 && (currentPosition.l & 1) != 0) {
                                    l2.c = (int) bd2Var.s3;
                                    l2.d = (int) bd2Var.t3;
                                    l2.a0(bd2Var);
                                    if (bd2Var == this) {
                                        return l2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - bd2Var.getLeft(), getTop() - bd2Var.getTop());
                                    boolean L3 = l2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - bd2Var.getLeft()), -(getTop() - bd2Var.getTop()));
                                    return L3;
                                }
                            }
                        }
                    }
                } else {
                    s67 s67Var = this.Q5;
                    if (s67Var != null && !s67Var.t1 && (dd2Var = this.s0) != null && dd2Var.g != null && P1(motionEvent) >= this.r0) {
                        l2.r0 = false;
                        l2.t0 = true;
                        l2.v0 = false;
                        n67 n67Var2 = this.L;
                        if (n67Var2 != null && !n67Var2.i) {
                            i2 = (int) this.s3;
                        } else {
                            float f = 12.0f;
                            if (this.Q5.O3()) {
                                int extraTextX2 = getExtraTextX() + hm.L(12.0f) + this.N6;
                                if (this.Q5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (hm.L(14.0f) + (Math.max(this.X7, this.Z7) + extraTextX2)) - hm.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.C6;
                                int i4 = this.N6;
                                if (z3) {
                                    L2 = hm.L(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.K) {
                                        f = 18.0f;
                                    }
                                    L2 = hm.L(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = L2 + extraTextX;
                            }
                        }
                        int L4 = ((int) (i2 + this.vb.h0)) - hm.L(1.33f);
                        int i5 = this.r0;
                        l2.c = (hm.L(10.0f) + L4) - this.s0.o;
                        l2.d = hm.L(22.0f) + i5;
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
                            s67 s67Var2 = this.Q5;
                            if (s67Var2 != null && !s67Var2.t1 && this.p2 != null && (!this.v1 ? P1(motionEvent) > this.Y1 : P1(motionEvent) < this.u0)) {
                                l2.r0 = true;
                                l2.t0 = false;
                                l2.v0 = false;
                                if (this.T1) {
                                    i = this.p0 - hm.L(10.0f);
                                } else {
                                    boolean z4 = this.U1;
                                    int i8 = this.p0;
                                    if (z4) {
                                        L = hm.L(1.0f);
                                    } else {
                                        L = hm.L(1.0f);
                                    }
                                    i = L + i8;
                                }
                                int L5 = hm.L(10.0f) + i + this.a2;
                                int i9 = this.Y1;
                                l2.c = L5;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.j1(android.graphics.Canvas):void");
    }

    public final boolean j2() {
        s67 s67Var = this.Q5;
        if ((s67Var != null && s67Var.s2()) || this.M5) {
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
                if (f >= this.k2 - hm.L(6.0f) && f <= this.k2 + this.i2 + hm.L(6.0f)) {
                    float f2 = P1;
                    if (f2 >= this.l2 - hm.L(2.0f) && f2 <= this.l2 + this.j2 + hm.L(2.0f)) {
                        v51 v51Var = this.n2;
                        if (v51Var != null) {
                            v51Var.c(true);
                        }
                        this.m2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.m2) {
                vc2 vc2Var = this.fb;
                if (vc2Var != null) {
                    vc2Var.z1();
                }
                v51 v51Var2 = this.n2;
                if (v51Var2 != null) {
                    v51Var2.c(false);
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
        nm nmVar = this.U0;
        float alpha = nmVar.getAlpha();
        if (this.Q5.f4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        nmVar.setAlpha(f * alpha);
        nmVar.h(canvas, null);
        nmVar.setAlpha(alpha);
        canvas.restore();
        Paint c2 = c2("paintChatTimeBackground");
        int alpha2 = c2.getAlpha();
        c2.setAlpha((int) (alpha2 * this.l4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, c2);
        c2.setAlpha(alpha2);
    }

    public final boolean k2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.k2():boolean");
    }

    public final void k3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        mc2 mc2Var = this.lc;
        tk3 tk3Var = this.x;
        tk3Var.q(mc2Var);
        mc2 mc2Var2 = this.mc;
        tk3Var.q(mc2Var2);
        s67 s67Var = this.Q5;
        if (s67Var != null) {
            boolean isEmpty = TextUtils.isEmpty(s67Var.z);
            s67 s67Var2 = this.Q5;
            if (!isEmpty) {
                charSequence = s67Var2.z;
            } else {
                charSequence = s67Var2.v;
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
                        tk3Var.q(mc2Var2);
                        h78 h78Var = new h78(tk3Var, mc2Var2, (byte) 18);
                        ((HashMap) tk3Var.b).put(mc2Var2, h78Var);
                        if (j8 > 0) {
                            hm.d3(h78Var, j8);
                        } else {
                            hm.c3(h78Var);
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
        if (j == j2 && ((this.M != null || ((message = this.Q5.k) != null && message.paid_message_stars > 0)) && jaa.B(this.a6).I(this.Q5.e1()) && ((i = this.O3) == 1 || (i == 4 && this.M1 == 5)))) {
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
        kc2 kc2Var;
        hg0 hg0Var;
        if (this.I4 && ((!this.Mb || getVideoTranscriptionProgress() > 0.0f || this.T2) && (kc2Var = this.J4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float P1 = P1(motionEvent);
            if (action != 1 && action != 3) {
                if (kc2Var.v.contains((int) x, (int) P1)) {
                    if (action == 0) {
                        kc2Var.A = true;
                    }
                    if (kc2Var.A && (hg0Var = kc2Var.q) != null) {
                        hg0Var.setHotspot(x, P1);
                        kc2Var.q.setState(v5c.O);
                        kc2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (kc2Var.A && action == 1) {
                kc2Var.q();
                return true;
            } else {
                kc2Var.A = false;
            }
        }
        return false;
    }

    public boolean l1(Canvas canvas) {
        ln m;
        int i;
        boolean z;
        s67 s67Var = this.Q5;
        nm nmVar = this.U0;
        if (s67Var != null && s67Var.D3() && (m = nmVar.m()) != null && (i = m.d[4]) > 0) {
            float l = 1.0f - Utilities.l(((i - 90) - m.o()) / 500.0f);
            if (l > 0.0f) {
                if (l < 1.0f) {
                    z = nmVar.h(canvas, null);
                } else {
                    z = true;
                }
                nmVar.U0 = true;
                float alpha = nmVar.getAlpha();
                nmVar.setAlpha(l * alpha);
                nmVar.h(canvas, null);
                nmVar.setAlpha(alpha);
                nmVar.U0 = false;
                return z;
            }
        }
        return nmVar.h(canvas, null);
    }

    public final boolean l2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.l2():boolean");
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
        s67 s67Var = this.Q5;
        if (s67Var != null && s67Var.D == 17) {
            TLRPC.MessageMedia n1 = s67.n1(s67Var.k);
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
                fd4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.B8 = false;
                long j = this.Q5.F0().id;
                gh8.b.remove(Long.valueOf(j));
                gh8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.fb != null) {
                    hm.c3(new mc2(this, (byte) 7));
                }
            }
        }
    }

    public final boolean m2() {
        s67 s67Var = this.Q5;
        if (s67Var != null && s67Var.N5()) {
            k67 k67Var = this.M;
            if (k67Var != null) {
                int i = k67Var.l;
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
        n67 n67Var;
        n67 n67Var2;
        s67 s67Var;
        if (!z2 || (s67Var = this.Q5) == null || !s67Var.a0) {
            if (z) {
                this.o3 = null;
                CheckBoxBase checkBoxBase = this.m1;
                wqb wqbVar = this.dc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, wqbVar, this);
                    this.m1 = checkBoxBase2;
                    if (this.O0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.F != wqbVar) {
                    checkBoxBase.F = wqbVar;
                    checkBoxBase.b();
                }
            }
            if (z && (((n67Var = this.L) != null && n67Var.d.size() > 1) || ((n67Var2 = this.S5) != null && n67Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase3 = this.l1;
                wqb wqbVar2 = this.dc;
                if (checkBoxBase3 == null) {
                    CheckBoxBase checkBoxBase4 = new CheckBoxBase(21, wqbVar2, this);
                    this.l1 = checkBoxBase4;
                    if (!checkBoxBase4.y) {
                        checkBoxBase4.y = true;
                        checkBoxBase4.b();
                    }
                    if (this.O0) {
                        this.l1.l = true;
                    }
                } else if (checkBoxBase3.F != wqbVar2) {
                    checkBoxBase3.F = wqbVar2;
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
        n67 n67Var = this.L;
        if (n67Var != null && n67Var.i) {
            k67 k67Var = this.M;
            if (k67Var != null && (k67Var.l & 8) != 0) {
                return this.G;
            }
            return true;
        }
        return this.G;
    }

    public final boolean n0(float f, int i) {
        m79 m79Var = this.O;
        if (!m79Var.H) {
            return false;
        }
        float y = getY() + m79Var.c;
        if (y <= f || (y + m79Var.m) - hm.L(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void n1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.n1(android.graphics.Canvas):void");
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
        qe4 qe4Var;
        ad4 G = ad4.G(this.a6);
        String filename = getFilename();
        if (filename == null || (qe4Var = (qe4) G.h.get(filename)) == null || !qe4Var.T) {
            return false;
        }
        qe4Var.T = false;
        return true;
    }

    public final void o1(Canvas canvas, int i) {
        int i2;
        q67 q67Var;
        s67 s67Var;
        vc2 vc2Var = this.fb;
        int i3 = 0;
        if (vc2Var != null) {
            if (!vc2Var.k1(this, 1)) {
                this.A4 = null;
                ArrayList arrayList = this.z4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.z4.size(); i4++) {
                        yc2 yc2Var = (yc2) this.z4.get(i4);
                        if (!yc2Var.a.d()) {
                            yc2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle a0 = this.fb.a0(this);
                if (a0 != this.A4) {
                    this.A4 = a0;
                    uc6 uc6Var = this.y4;
                    if (uc6Var != null) {
                        uc6Var.a();
                        this.y4 = null;
                    }
                    uc6 uc6Var2 = new uc6();
                    this.y4 = uc6Var2;
                    uc6Var2.D = true;
                    d86 d86Var = new d86(true);
                    this.y4.l(d86Var);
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
                    if (this.A4 != null && !H1(obj, d86Var, this.p2, -2) && (((q67Var = this.m3) == null || !I1(obj, d86Var, q67Var.e)) && (s67Var = this.Q5) != null)) {
                        I1(obj, d86Var, s67Var.B2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.z4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            s67 s67Var2 = this.Q5;
            if (s67Var2 != null && s67Var2.O3()) {
                i2 = brb.Dc;
            } else {
                i2 = brb.Ce;
            }
            int v0 = brb.v0(i2, this.dc);
            while (i3 < this.z4.size()) {
                yc2 yc2Var2 = (yc2) this.z4.get(i3);
                if (yc2Var2.b == i) {
                    uc6 uc6Var3 = yc2Var2.a;
                    uc6Var3.g(brb.p1(0.85f, v0), brb.p1(2.0f, v0), brb.p1(3.5f, v0), brb.p1(6.0f, v0));
                    uc6Var3.draw(canvas);
                    invalidate();
                    if (uc6Var3.c()) {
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
        q67 q67Var = this.m3;
        if (q67Var != null && (arrayList = q67Var.e) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((p67) obj).y.isEmpty()) {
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
                if (!((p67) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void o3(boolean z, boolean z2, boolean z3) {
        s67 s67Var;
        if (z || !z3 || (s67Var = this.Q5) == null || !s67Var.a0) {
            CheckBoxBase checkBoxBase = this.m1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.l1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            k57 k57Var = this.gb;
            float f = 0.0f;
            if (k57Var.e == z2) {
                if (k57Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    k57Var.d = f;
                    k57Var.f = false;
                    return;
                }
                return;
            }
            k57Var.e = z2;
            k57Var.f = z3;
            if (z3) {
                k57Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                k57Var.d = f;
            }
            k57Var.a();
            bd2 bd2Var = k57Var.m;
            if (bd2Var != null) {
                bd2Var.invalidate();
                if (bd2Var.getParent() != null) {
                    ((ViewGroup) bd2Var.getParent()).invalidate();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        bd2 bd2Var;
        float f;
        float f2;
        yj8 yj8Var;
        yj8 yj8Var2;
        id0 id0Var;
        super.onAttachedToWindow();
        nba nbaVar = this.Kc;
        if (nbaVar != null) {
            nbaVar.a();
            this.Kc = null;
        }
        nba nbaVar2 = new nba(op7.f(this.a6), this);
        nbaVar2.b(op7.E0);
        nbaVar2.e(op7.m1);
        nbaVar2.e(op7.l1);
        nbaVar2.e(op7.l4);
        nbaVar2.e(op7.X2);
        this.Kc = nbaVar2;
        s67 s67Var = this.Q5;
        if (s67Var != null) {
            s67Var.k1 = false;
            zn9 zn9Var = s67Var.y2;
            if (zn9Var != null) {
                zn9Var.b(this);
            }
        }
        zn9 zn9Var2 = this.vb.M0;
        if (zn9Var2 != null) {
            zn9Var2.b(this);
        }
        gd2 gd2Var = this.i3;
        if (gd2Var != null && (id0Var = gd2Var.b) != null) {
            id0Var.e();
        }
        hd2 hd2Var = this.x2;
        if (hd2Var != null && (yj8Var2 = hd2Var.m) != null) {
            yj8Var2.a();
        }
        hd2 hd2Var2 = this.x2;
        if (hd2Var2 != null && (yj8Var = hd2Var2.n) != null) {
            yj8Var.a();
        }
        ArrayList arrayList = this.Q4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ad2) obj).a();
        }
        s67 s67Var2 = this.R5;
        if (s67Var2 != null) {
            s67Var2.k1 = false;
            bd2Var = this;
            bd2Var.y3(s67Var2, this.S5, this.U5, this.T5, this.V5, this.W5);
            bd2Var.R5 = null;
            bd2Var.S5 = null;
        } else {
            bd2Var = this;
        }
        CheckBoxBase checkBoxBase = bd2Var.m1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = bd2Var.l1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        d1c d1cVar = bd2Var.f0;
        if (d1cVar != null) {
            d1cVar.a();
        }
        CheckBoxBase checkBoxBase3 = bd2Var.P7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (bd2Var.f7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = bd2Var.f7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        bd2Var.O0 = true;
        float f3 = 0.0f;
        bd2Var.xd = 0.0f;
        bd2Var.wd = 0.0f;
        bd2Var.r1 = 0;
        bd2Var.d4();
        ImageReceiver imageReceiver = bd2Var.A7;
        imageReceiver.p0((View) bd2Var.getParent());
        imageReceiver.I();
        wc2 wc2Var = bd2Var.uc;
        if (wc2Var != null) {
            wc2Var.b.I();
        }
        wc2 wc2Var2 = bd2Var.vc;
        if (wc2Var2 != null) {
            wc2Var2.b.I();
        }
        bd2Var.Q();
        s67 s67Var3 = bd2Var.Q5;
        if (s67Var3 != null) {
            bd2Var.setAvatar(s67Var3);
        }
        byte b = bd2Var.M1;
        if (b == 4 && bd2Var.H5) {
            boolean H = MediaController.z().H(bd2Var.Q5);
            bd2Var.F1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            bd2Var.H1 = f2;
            bd2Var.G1 = (byte) 0;
        } else {
            bd2Var.F1 = false;
            bd2Var.H1 = 0.0f;
            if ((b == 4 || b == 2) && bd2Var.B1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            bd2Var.E1 = f;
        }
        if (bd2Var.getDelegate() != null && bd2Var.getDelegate().l2() != null) {
            dpb l2 = bd2Var.getDelegate().l2();
            l2.getClass();
            if (bd2Var.getMessageObject() != null && bd2Var.getMessageObject().e1() == l2.w) {
                l2.W = bd2Var;
            }
        }
        if (bd2Var.M1 == 5) {
            boolean H2 = MediaController.z().H(bd2Var.Q5);
            lc2 F1 = bd2Var.F1();
            if (H2) {
                f3 = 1.0f;
            }
            F1.h = f3;
        }
        m79 m79Var = bd2Var.O;
        ArrayList arrayList2 = m79Var.s;
        m79Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((j79) arrayList2.get(i3)).a();
        }
        h44 h44Var = bd2Var.Ab;
        if (h44Var != null) {
            h44Var.a();
        }
        af5 af5Var = bd2Var.X5;
        if (af5Var != null) {
            ArrayList arrayList3 = af5Var.c;
            if (!af5Var.C) {
                af5Var.C = true;
                hsa hsaVar = af5Var.l;
                if (hsaVar != null) {
                    hsaVar.b(af5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    ze5 ze5Var = (ze5) arrayList3.get(i4);
                    if (!ze5Var.O) {
                        ze5Var.O = true;
                        ze5Var.f.I();
                    }
                }
            }
        }
        bd2Var.U3();
        s67 s67Var4 = bd2Var.Q5;
        if (s67Var4 != null && s67Var4.D == 20 && bd2Var.ka != null) {
            bd2Var.invalidate();
        }
        um umVar = bd2Var.Da;
        if (umVar != null) {
            umVar.a();
        }
        um umVar2 = bd2Var.Ea;
        if (umVar2 != null) {
            umVar2.a();
        }
        hsa hsaVar2 = bd2Var.da;
        if (hsaVar2 != null) {
            if (hsaVar2.i) {
                hsa Y2 = bd2Var.Y2();
                bd2Var.da = Y2;
                Integer num = bd2Var.ea;
                if (num != null) {
                    Y2.k.put(bd2Var, num);
                }
            } else {
                hsaVar2.a(bd2Var);
            }
        }
        mk1 mk1Var = bd2Var.w;
        if (mk1Var != null) {
            ArrayList arrayList4 = mk1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((lk1) arrayList4.get(i5)).a();
            }
        }
        o6b o6bVar = bd2Var.f1;
        if (o6bVar != null) {
            for (int i6 = 0; i6 < o6bVar.b; i6++) {
                o6bVar.c[i6].b(bd2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        fd2 fd2Var;
        id0 id0Var;
        hz2 hz2Var;
        yj8 yj8Var;
        yj8 yj8Var2;
        super.onDetachedFromWindow();
        nba nbaVar = this.Kc;
        if (nbaVar != null) {
            nbaVar.a();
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
        hd2 hd2Var = this.x2;
        if (hd2Var != null && (yj8Var2 = hd2Var.m) != null) {
            yj8Var2.b.K();
            yj8Var2.y.f();
        }
        hd2 hd2Var2 = this.x2;
        if (hd2Var2 != null && (yj8Var = hd2Var2.n) != null) {
            yj8Var.b.K();
            yj8Var.y.f();
        }
        hd2 hd2Var3 = this.x2;
        if (hd2Var3 != null && (hz2Var = hd2Var3.j) != null) {
            hz2Var.b();
            this.x2.j = null;
        }
        zn9 zn9Var = this.Q5.y2;
        if (zn9Var != null) {
            zn9Var.f(this);
        }
        id2 id2Var = this.vb;
        zn9 zn9Var2 = id2Var.M0;
        if (zn9Var2 != null) {
            zn9Var2.f(this);
        }
        ArrayList arrayList = this.Q4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ad2) obj).b();
        }
        gd2 gd2Var = this.i3;
        if (gd2Var != null && (id0Var = gd2Var.b) != null) {
            id0Var.f();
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
        af5 af5Var = this.X5;
        if (af5Var != null) {
            af5Var.f();
        }
        this.A7.K();
        wc2 wc2Var = this.uc;
        if (wc2Var != null) {
            wc2Var.b.K();
        }
        wc2 wc2Var2 = this.vc;
        if (wc2Var2 != null) {
            wc2Var2.b.K();
        }
        d1c d1cVar = this.f0;
        if (d1cVar != null) {
            d1cVar.b();
        }
        Q();
        if (this.G3 && (fd2Var = this.t0) != null && fd2Var.d != null && fd2Var.e != null) {
            dp5 z = dp5.z();
            String str = this.t0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.G3 = false;
        }
        o6b o6bVar = this.f1;
        if (o6bVar != null) {
            o6bVar.a(this);
        }
        sr3.q(this.a6).v(this);
        if (getDelegate() != null && getDelegate().l2() != null) {
            dpb l2 = getDelegate().l2();
            l2.getClass();
            if (getMessageObject() != null && getMessageObject().e1() == l2.w) {
                l2.W = null;
            }
        }
        id2Var.w0 = false;
        if (MediaController.z().H(this.Q5)) {
            o50 o50Var = brb.d5;
            if (o50Var == null) {
                o50Var = new o50();
                brb.d5 = o50Var;
            }
            o50Var.i = null;
        }
        ValueAnimator valueAnimator = this.Hb;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Hb.cancel();
        }
        this.O.p();
        this.Gb = false;
        h44 h44Var = this.Ab;
        if (h44Var != null) {
            h44Var.g();
        }
        um umVar = this.Da;
        if (umVar != null) {
            umVar.b();
        }
        um umVar2 = this.Ea;
        if (umVar2 != null) {
            umVar2.b();
        }
        hsa hsaVar = this.da;
        if (hsaVar != null) {
            hsaVar.b(this);
        }
        mk1 mk1Var = this.w;
        if (mk1Var != null) {
            ArrayList arrayList2 = mk1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                lk1 lk1Var = (lk1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = lk1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].K();
                        i4++;
                    }
                }
            }
        }
        qi2.d().g(this.Pc);
    }

    @Override
    public void onDraw(Canvas canvas) {
        d1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        fp9 f4 = f4();
        int i = 0;
        if (f4 != null && motionEvent.isFromSource(8194)) {
            float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.i0 + this.u0;
            motionEvent.offsetLocation(-this.o0, -topicSeparatorTopPadding);
            Rect rect = f4.b;
            if (f4.e0 != null && f4.f0) {
                motionEvent.offsetLocation((-rect.left) + f4.k0, -rect.top);
                try {
                    if (motionEvent.getX() >= 0.0f && motionEvent.getX() < f4.t0() && motionEvent.getY() >= 0.0f && motionEvent.getY() < f4.j0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    f4.e0.m(motionEvent, z);
                } finally {
                    motionEvent.offsetLocation(rect.left - f4.k0, rect.top);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        bd2 bd2Var;
        int i3;
        s67 s67Var = this.Q5;
        boolean z = true;
        if (s67Var != null && (s67Var.I() || this.V3 != hm.q.y)) {
            this.C0 = true;
            s67 s67Var2 = this.Q5;
            this.Q5 = null;
            bd2Var = this;
            bd2Var.z3(s67Var2, this.L, this.G, this.F, this.H, false);
            bd2Var.C0 = false;
        } else {
            bd2Var = this;
        }
        bd2Var.b4();
        int i4 = bd2Var.W + bd2Var.g0 + bd2Var.i0 + bd2Var.v0 + bd2Var.x0 + bd2Var.e0;
        iw1 draftMessageMeasureController = bd2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null && draftMessageMeasureController.a(bd2Var.Q5)) {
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
        bd2Var.Sc = Math.max(0, i3 - i4);
        bd2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.K6) {
            s67 s67Var = this.Q5;
            if (s67Var != null && (charSequence2 = s67Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.Q5.v);
                return;
            }
            s67 s67Var2 = this.Q5;
            if (s67Var2 != null && (charSequence = s67Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.Q5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void p() {
        vc2 vc2Var;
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
            if (this.jc && (vc2Var = this.fb) != null) {
                vc2Var.d();
            }
        }
    }

    public final void p0(Bitmap bitmap, boolean z) {
        boolean K4 = s67.K4(this.Q5.k);
        nm nmVar = this.U0;
        if (K4) {
            if (MediaController.z().H(this.Q5)) {
                nmVar.u0 = false;
                nmVar.x0();
                return;
            }
            nmVar.u0 = true;
            nmVar.w0(false);
            return;
        }
        if (z) {
            s67 s67Var = MediaController.z().v0;
            if (s67Var != null && s67Var.g4()) {
                z = false;
            } else {
                z = true;
            }
        }
        nmVar.u0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            nmVar.Z = null;
            nmVar.b0 = null;
            nmVar.c0 = null;
            nmVar.d0 = null;
            nmVar.a1.setShader(null);
            nmVar.u0(bitmapDrawable);
            nmVar.n1 = true;
            nmVar.i1 = 0.0f;
            nmVar.y0(nmVar.n0);
        }
        if (z) {
            nmVar.w0(false);
        } else {
            nmVar.x0();
        }
    }

    public final void p1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.p1(android.graphics.Canvas):void");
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
            p67 p67Var = (p67) arrayList.get(i4);
            if (i >= p67Var.n && i < p67Var.r) {
                this.A0 = i4;
                j3();
                try {
                    d86 c3 = c3();
                    c3.c = true;
                    c3.d(p67Var.e, i, 0.0f);
                    p67Var.e.getSelectionPath(i, i2, c3);
                    c3.a();
                    float f = p67Var.w + p67Var.h;
                    if (i2 >= p67Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            p67 p67Var2 = (p67) arrayList.get(i5);
                            int i6 = p67Var2.r - p67Var2.n;
                            d86 c32 = c3();
                            c32.c = true;
                            float f2 = f + p67Var2.f;
                            c32.d(p67Var2.e, 0, f2);
                            f = f2 + p67Var2.w + p67Var2.h;
                            p67Var2.e.getSelectionPath(0, i2 - p67Var2.n, c32);
                            c32.a();
                            if (i2 < (p67Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.B0) {
                        this.y6 = true;
                        this.z6 = 2500;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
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
        ie7 ie7Var;
        bd2 bd2Var;
        if (this.Q5.T2()) {
            Drawable t = this.U0.t();
            if (t instanceof p49) {
                final p49 p49Var = (p49) t;
                String C0 = this.Q5.C0();
                TLRPC.TL_messages_stickerSet o0 = iu6.d0(this.a6).o0(C0);
                if (o0 == null) {
                    iu6.d0(this.a6).e1(C0, true, true);
                    return false;
                }
                int D0 = this.Q5.D0();
                if ("🎰".equals(this.Q5.C0())) {
                    if (D0 >= 0 && D0 <= 64) {
                        hqa hqaVar = (hqa) p49Var;
                        if (hqaVar.V0 == null && !hqaVar.W0) {
                            int i = D0 - 1;
                            int S = hqa.S(i & 3);
                            int S2 = hqa.S((i >> 2) & 3);
                            int S3 = hqa.S(i >> 4);
                            if (S == 4 && S2 == 4 && S3 == 4) {
                                S = 5;
                                S3 = 5;
                                S2 = 5;
                            }
                            hqaVar.c1 = S;
                            hqaVar.d1 = S2;
                            hqaVar.e1 = S3;
                            s67 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            hqaVar.W0 = true;
                            bd2Var = this;
                            Utilities.e.c(new j45(hqaVar, o0, i2, messageObject, bd2Var, z, (byte) 5));
                        } else {
                            bd2Var = this;
                        }
                        if (bd2Var.Q5.N3()) {
                            p49Var.N(Integer.MAX_VALUE, bd2Var.Cb);
                        }
                        bd2Var.Q5.n1 = false;
                    } else {
                        bd2Var = this;
                    }
                    if (p49Var.n0 == null && !p49Var.Z0 && o0.documents.size() > 0) {
                        hqa hqaVar2 = (hqa) p49Var;
                        if (hqaVar2.n0 == null && !hqaVar2.Z0) {
                            hqaVar2.Z0 = true;
                            Utilities.e.c(new o97(hqaVar2, o0, bd2Var.getMessageObject().K1, bd2Var.getMessageObject(), bd2Var, (byte) 26));
                            return true;
                        }
                    }
                } else {
                    if (p49Var.n0 == null && !p49Var.Z0 && o0.documents.size() > 0) {
                        TLRPC.Document document = o0.documents.get(0);
                        ad4.G(this.a6);
                        File J = ad4.J(document, null, true, true);
                        if (p49Var.n0 == null && !p49Var.Z0) {
                            final String v2 = hm.v2(J, 0);
                            if (TextUtils.isEmpty(v2)) {
                                sr3.q(this.a6).a(ad4.r(null, document), this.Q5, this);
                                ad4.G(this.a6).X(document, o0, 1, 1);
                            } else {
                                p49Var.Z0 = true;
                                Utilities.e.c(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final p49 p49Var2 = p49Var;
                                                String str = v2;
                                                if (p49Var2.X0) {
                                                    hm.c3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            p49 p49Var3 = p49Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    p49Var3.Z0 = false;
                                                                    if (!p49Var3.W0 && p49Var3.X0) {
                                                                        p49Var3.x(true);
                                                                        return;
                                                                    }
                                                                    p49Var3.g();
                                                                    p49Var3.D();
                                                                    p49Var3.s();
                                                                    return;
                                                                default:
                                                                    p49Var3.W0 = false;
                                                                    if (!p49Var3.Z0 && p49Var3.X0) {
                                                                        p49Var3.x(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                p49Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (p49Var2.V0 != null) {
                                                    i3 = p49Var2.V0.a[0];
                                                }
                                                if (p49Var2.V0 != null) {
                                                    int i4 = p49Var2.V0.a[1];
                                                }
                                                hm.c3(new rg7(p49Var2, i3, (byte) 12));
                                                return;
                                            default:
                                                final p49 p49Var3 = p49Var;
                                                p49Var3.n0 = RLottieNative.b(v2, p49Var3.e, null, null);
                                                hm.c3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        p49 p49Var32 = p49Var3;
                                                        switch (b) {
                                                            case 0:
                                                                p49Var32.Z0 = false;
                                                                if (!p49Var32.W0 && p49Var32.X0) {
                                                                    p49Var32.x(true);
                                                                    return;
                                                                }
                                                                p49Var32.g();
                                                                p49Var32.D();
                                                                p49Var32.s();
                                                                return;
                                                            default:
                                                                p49Var32.W0 = false;
                                                                if (!p49Var32.Z0 && p49Var32.X0) {
                                                                    p49Var32.x(true);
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
                        sr3.q(this.a6).v(this);
                    }
                    if (D0 >= 0 && D0 < o0.documents.size()) {
                        if (!z && this.Q5.N3() && (ie7Var = (ie7) ye7.t1(this.a6).B3.get(C0)) != null && ie7Var.b == D0) {
                            p49Var.N(ie7Var.a, this.Cb);
                        }
                        TLRPC.Document document2 = o0.documents.get(Math.max(D0, 0));
                        ad4.G(this.a6);
                        File J2 = ad4.J(document2, null, true, true);
                        if (p49Var.V0 == null && !p49Var.W0) {
                            final String v22 = hm.v2(J2, 0);
                            if (TextUtils.isEmpty(v22)) {
                                sr3.q(this.a6).a(ad4.r(null, document2), this.Q5, this);
                                ad4.G(this.a6).X(document2, o0, 1, 1);
                                this.Q5.n1 = false;
                            } else {
                                if (z && p49Var.R == null && p49Var.S == null && p49Var.Q == null) {
                                    p49Var.K = (byte) 2;
                                    p49Var.Y0 = true;
                                }
                                p49Var.W0 = true;
                                Utilities.e.c(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final p49 p49Var2 = p49Var;
                                                String str = v22;
                                                if (p49Var2.X0) {
                                                    hm.c3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            p49 p49Var32 = p49Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    p49Var32.Z0 = false;
                                                                    if (!p49Var32.W0 && p49Var32.X0) {
                                                                        p49Var32.x(true);
                                                                        return;
                                                                    }
                                                                    p49Var32.g();
                                                                    p49Var32.D();
                                                                    p49Var32.s();
                                                                    return;
                                                                default:
                                                                    p49Var32.W0 = false;
                                                                    if (!p49Var32.Z0 && p49Var32.X0) {
                                                                        p49Var32.x(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                p49Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (p49Var2.V0 != null) {
                                                    i3 = p49Var2.V0.a[0];
                                                }
                                                if (p49Var2.V0 != null) {
                                                    int i4 = p49Var2.V0.a[1];
                                                }
                                                hm.c3(new rg7(p49Var2, i3, (byte) 12));
                                                return;
                                            default:
                                                final p49 p49Var3 = p49Var;
                                                p49Var3.n0 = RLottieNative.b(v22, p49Var3.e, null, null);
                                                hm.c3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        p49 p49Var32 = p49Var3;
                                                        switch (b) {
                                                            case 0:
                                                                p49Var32.Z0 = false;
                                                                if (!p49Var32.W0 && p49Var32.X0) {
                                                                    p49Var32.x(true);
                                                                    return;
                                                                }
                                                                p49Var32.g();
                                                                p49Var32.D();
                                                                p49Var32.s();
                                                                return;
                                                            default:
                                                                p49Var32.W0 = false;
                                                                if (!p49Var32.Z0 && p49Var32.X0) {
                                                                    p49Var32.x(true);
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
                        sr3.q(this.a6).v(this);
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
        bd2 bd2Var;
        ArrayList arrayList;
        vc2 vc2Var = this.fb;
        int i2 = 0;
        if (vc2Var != null && vc2Var.i2(i)) {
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
            vc2 vc2Var2 = this.fb;
            if (vc2Var2 != null) {
                if (this.Q5.D == 16) {
                    vc2Var2.u(this, 0.0f, 0.0f);
                } else {
                    vc2Var2.a2(this, this.S3, this.T3);
                }
            }
        } else {
            if (i == 2131296265) {
                vc2 vc2Var3 = this.fb;
                if (vc2Var3 != null) {
                    TLRPC.Chat chat = this.Ha;
                    if (chat != null) {
                        bd2Var = this;
                        vc2Var3.T1(bd2Var, chat, this.Q5.k.fwd_from.channel_post, this.h1, this.i1, false);
                    } else {
                        bd2Var = this;
                        TLRPC.User user = bd2Var.Fa;
                        if (user != null) {
                            vc2Var3.W(bd2Var, user, bd2Var.h1, bd2Var.i1);
                        } else if (bd2Var.Ia != null) {
                            vc2Var3.N0(bd2Var);
                        }
                    }
                }
            } else {
                bd2Var = this;
                if (i == 2131296270) {
                    vc2 vc2Var4 = bd2Var.fb;
                    if (vc2Var4 != null) {
                        vc2Var4.G(bd2Var);
                    }
                } else if (i == 2131296263 && bd2Var.fb != null && (arrayList = bd2Var.Q5.B2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        p67 p67Var = (p67) obj;
                        if (p67Var.O) {
                            bd2Var.fb.n1(p67Var);
                            break;
                        }
                    }
                }
            }
            if ((!s67.Q4(bd2Var.Q5.k) || bd2Var.Q5.g4() || (bd2Var.Q5.I3() && MediaController.z().H(bd2Var.Q5))) && bd2Var.F4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        bd2Var = this;
        if (!s67.Q4(bd2Var.Q5.k)) {
        }
        return true;
    }

    @Override
    public final boolean q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.q():boolean");
    }

    public void q1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Lb;
        float f2 = 1.0f;
        m79 m79Var = this.O;
        if (z2) {
            m79Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.V4 && m2()) {
            if (m79Var.a > 0.0f) {
                z();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = hm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (m79Var.a > 0.0f ? 1 : (m79Var.a == 0.0f ? 0 : -1));
            id2 id2Var = this.vb;
            if (i <= 0 && id2Var.x0 && this.M == null && !this.Lb) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + id2Var.j0);
                m79Var.A = 0.0f;
                m79Var.B = false;
                if (id2Var.h) {
                    f2 = id2Var.L1;
                }
                m79Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                m79Var.A = 0.0f;
                m79Var.B = false;
                if (id2Var.h) {
                    f2 = id2Var.L1;
                }
                m79Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final void q3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            zk7 zk7Var = this.Nc;
            id2 id2Var = this.vb;
            if (zk7Var != null && zk7Var.h) {
                this.Vc = 0.0f;
            } else {
                float f = i2 + i4 + id2Var.j0;
                this.Vc = f - ((int) f);
            }
            drawable.setBounds((int) (i + id2Var.h0), (int) (i2 + id2Var.k0), (int) (i + i3 + id2Var.i0), (int) (i2 + i4 + id2Var.j0));
            if (drawable == this.L6) {
                this.I8.set(drawable.getBounds());
            }
        }
    }

    public final int r0(s67 s67Var, n67 n67Var, boolean z) {
        n67 n67Var2 = n67Var;
        nm nmVar = this.U0;
        nmVar.p0 = true;
        ImageReceiver imageReceiver = this.A7;
        imageReceiver.p0 = true;
        ImageReceiver imageReceiver2 = this.T7;
        imageReceiver2.p0 = true;
        ImageReceiver imageReceiver3 = this.F7;
        imageReceiver3.p0 = true;
        int i = 0;
        if (n67Var2 != null) {
            ArrayList arrayList = n67Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != n67Var2.f.size()) {
                    n67Var2.a();
                }
                this.ud = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    s67 s67Var2 = (s67) arrayList.get(i);
                    k67 d = n67Var2.d(s67Var2);
                    if (d != null && (d.l & 1) != 0) {
                        y3(s67Var2, n67Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.p3)) {
                            S3();
                            this.ud = (int) (i2 + this.t3);
                            this.vd = this.m3;
                        }
                        i2 = this.v0 + this.x0 + i2;
                    }
                    i++;
                    n67Var2 = n67Var;
                }
                return i2;
            }
        }
        y3(s67Var, n67Var, false, false, false, false);
        nmVar.p0 = false;
        imageReceiver.p0 = false;
        imageReceiver2.p0 = false;
        imageReceiver3.p0 = false;
        S3();
        return this.v0 + this.x0;
    }

    public final boolean r1(Canvas canvas) {
        boolean z = this.Lb;
        float f = 1.0f;
        m79 m79Var = this.O;
        if (z) {
            m79Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.V4 || !m2()) {
            return false;
        }
        if (m79Var.a > 0.0f) {
            z();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (m79Var.a > 0.0f ? 1 : (m79Var.a == 0.0f ? 0 : -1));
        id2 id2Var = this.vb;
        if (i <= 0 && id2Var.x0 && this.M == null && !this.Lb) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + id2Var.j0);
            if (id2Var.h) {
                f = id2Var.L1;
            }
            m79Var.e(canvas, f);
            canvas.restore();
        } else {
            if (id2Var.h) {
                f = id2Var.L1;
            }
            m79Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final void r2() {
        vc2 vc2Var = this.fb;
        if (vc2Var != null && vc2Var.h()) {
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

    public final void s0(bd2 bd2Var) {
        if (bd2Var == null) {
            return;
        }
        bd2Var.f6 = this.f6;
        bd2Var.s6 = this.s6;
        bd2Var.h6 = this.h6;
        bd2Var.i6 = this.i6;
        bd2Var.j6 = this.j6;
        bd2Var.k6 = this.k6;
        bd2Var.l6 = this.l6;
        bd2Var.m6 = this.m6;
        bd2Var.n6 = this.n6;
        bd2Var.o6 = this.o6;
        bd2Var.p6 = this.p6;
        bd2Var.q6 = this.q6;
        bd2Var.t6 = this.t6;
        bd2Var.u6 = this.u6;
        bd2Var.v6 = this.v6;
        bd2Var.W6 = this.W6;
        bd2Var.X6 = this.X6;
        bd2Var.Y6 = this.Y6;
        bd2Var.Z6 = this.Z6;
        bd2Var.a7 = this.a7;
    }

    public final void s1(Canvas canvas, zn9 zn9Var, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (zn9Var != null && f > 0.0f && zn9Var.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.o0, this.u0);
            zn9Var.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final boolean s2() {
        if (this.u4.a <= 0 && this.O.p) {
            s67 s67Var = this.Q5;
            if (s67Var == null || !s67Var.t1) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void s3(byte[] bArr) {
        s67 s67Var = this.R5;
        if (s67Var == null) {
            s67Var = this.Q5;
        }
        if (s67Var == null) {
            this.o3 = null;
            return;
        }
        b49 b49Var = this.o3;
        if (b49Var == null || !b49Var.f || !Arrays.equals(b49Var.g, bArr)) {
            this.o3 = new b49(this, s67Var.e1(), bArr);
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
        k67 k67Var = this.M;
        if ((k67Var != null && (k67Var.c != 0 || k67Var.a != 0)) || ((this.y && !s67.Q4(this.Q5.k)) || this.Q7 == null || this.R7 == null)) {
            k67 k67Var2 = this.M;
            if (k67Var2 != null) {
                int i = k67Var2.l;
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

    public void setAvatar(s67 s67Var) {
        if (s67Var != null) {
            if (!this.G6 && !g2()) {
                this.ya = null;
                return;
            }
            Drawable drawable = s67Var.m2;
            ImageReceiver imageReceiver = this.A7;
            if (drawable != null) {
                imageReceiver.g0(drawable);
                return;
            }
            TLRPC.User user = this.wa;
            rc0 rc0Var = this.B7;
            if (user != null) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                if (userProfilePhoto != null) {
                    this.ya = userProfilePhoto.photo_small;
                } else {
                    this.ya = null;
                }
                rc0Var.q(user);
                imageReceiver.V(this.wa, rc0Var, null, ga6.e(360928), 1, false);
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
                if (chat.signature_profiles && s67.B0(s67Var.k) != 1271266957) {
                    long n = fh3.n(s67Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = s67Var.K1;
                    if (i >= 0) {
                        TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(n));
                        rc0Var.q(Y1);
                        imageReceiver.U(Y1, rc0Var, null);
                        return;
                    }
                    TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-n));
                    rc0Var.p(N0);
                    imageReceiver.U(N0, rc0Var, null);
                    return;
                }
                rc0Var.p(this.xa);
                imageReceiver.U(this.xa, rc0Var, null);
            } else if (s67Var.q4()) {
                TLRPC.Photo photo = s67Var.V0;
                if (photo != null) {
                    imageReceiver.d0(ep5.i(ad4.w(photo.sizes, hm.L(50.0f), false, null, true), s67Var.V0), "50_50", rc0Var, null, null, 0);
                }
            } else {
                this.ya = null;
                rc0Var.j(s67Var.Z0(), null, null, null);
                imageReceiver.d0(null, null, rc0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.setBackgroundTopY(boolean):void");
    }

    public void setDelegate(vc2 vc2Var) {
        this.fb = vc2Var;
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
        v51 v51Var = this.H2;
        if (v51Var == null) {
            v51Var = new v51(this);
            this.H2 = v51Var;
        }
        this.G2 = z;
        v51Var.c(z);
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

    public void setMessageObjectInternal(defpackage.s67 r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.setMessageObjectInternal(s67):void");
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

    public void setResourcesProvider(wqb wqbVar) {
        this.dc = wqbVar;
        RadialProgress2 radialProgress2 = this.Q0;
        if (radialProgress2 != null) {
            radialProgress2.F = wqbVar;
        }
        RadialProgress2 radialProgress22 = this.R0;
        if (radialProgress22 != null) {
            radialProgress22.F = wqbVar;
        }
        dr9 dr9Var = this.d3;
        if (dr9Var != null) {
            dr9Var.n = wqbVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.zd = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        te4.a(this, z);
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
            ((isa) arrayList.get(i)).invalidateSelf();
            i++;
        }
        q67 q67Var = this.m3;
        if (q67Var != null && q67Var.e != null) {
            for (int i2 = 0; i2 < this.m3.e.size(); i2++) {
                p67 p67Var = (p67) this.m3.e.get(i2);
                for (int i3 = 0; i3 < p67Var.y.size(); i3++) {
                    ((isa) p67Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            for (int i4 = 0; i4 < getMessageObject().B2.size(); i4++) {
                p67 p67Var2 = (p67) getMessageObject().B2.get(i4);
                for (int i5 = 0; i5 < p67Var2.y.size(); i5++) {
                    ((isa) p67Var2.y.get(i5)).invalidateSelf();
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
        s67 s67Var = this.Q5;
        if (s67Var != null && imageReceiver == this.U0 && s67Var.J2()) {
            this.fb.T(this.Q5);
        }
    }

    public final void t0(bd2 bd2Var) {
        hsa hsaVar;
        if (bd2Var != null && (hsaVar = bd2Var.da) != null) {
            int i = (Integer) hsaVar.k.get(bd2Var);
            if (i == null) {
                i = 0;
            }
            this.ea = i;
            hsa hsaVar2 = this.da;
            if (hsaVar2 != null) {
                hsaVar2.k.put(this, i);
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
            f = hm.L(4.0f);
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
            f2 = hm.H.getInterpolation(this.Ob);
        } else {
            f2 = this.Ob;
        }
        id2 id2Var = this.vb;
        if (id2Var.l2) {
            boolean z3 = this.Mb;
            float f17 = id2Var.L1;
            if (!z3) {
                f17 = 1.0f - f17;
            }
            f = hm.L(4.0f) * f17;
        }
        float L = (hm.L(16.0f) * f2) + f;
        int i2 = (this.Ob > 0.0f ? 1 : (this.Ob == 0.0f ? 0 : -1));
        nm nmVar = this.U0;
        if (i2 > 0) {
            float f18 = nmVar.N0 / 2.0f;
            gq9 gq9Var = brb.um;
            if (gq9Var == null) {
                gq9Var = new gq9((byte) 1, false);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, co2.p(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                gq9Var.b = radialGradient;
                Paint paint = new Paint();
                gq9Var.c = paint;
                gq9Var.d = new Matrix();
                paint.setShader(radialGradient);
                brb.um = gq9Var;
            }
            float r = nmVar.r();
            float s = nmVar.s();
            float f19 = this.Ob;
            Paint paint2 = (Paint) gq9Var.c;
            f5 = 255.0f;
            Matrix matrix = (Matrix) gq9Var.d;
            f3 = 2.0f;
            f4 = 0.10666667f;
            if (((int) r) + (((int) s) << 12) + (((int) f18) << 24) != 0) {
                matrix.reset();
                float f20 = f18 / 100.0f;
                matrix.setTranslate(r, s);
                matrix.preScale(f20, f20);
                ((RadialGradient) gq9Var.b).setLocalMatrix(matrix);
            }
            paint2.setAlpha((int) (f19 * 255.0f));
            canvas.drawCircle(r, s, f18, paint2);
        } else {
            f3 = 2.0f;
            f4 = 0.10666667f;
            f5 = 255.0f;
        }
        float N = hm.N(1.5f) + nmVar.L0 + L;
        float N2 = hm.N(1.5f) + nmVar.M0 + L;
        float w = (nmVar.w() - hm.N(1.5f)) - L;
        float x = (nmVar.x() - hm.N(1.5f)) - L;
        RectF rectF = this.c4;
        rectF.set(N, N2, w, x);
        if (this.Nb == 1.0f && (this.R1 || getVideoTranscriptionProgress() <= 0.0f)) {
            i = -1;
        } else {
            int alpha = brb.k2.getAlpha();
            Paint paint3 = brb.k2;
            float f21 = this.Nb;
            if (!this.R1) {
                f6 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f6 = 1.0f;
            }
            paint3.setAlpha((int) (f21 * f6 * alpha));
            i = alpha;
        }
        thc thcVar = this.bc;
        if (thcVar != null && thcVar.j) {
            float f22 = nmVar.L0;
            float f23 = nmVar.M0;
            thcVar.setBounds((int) f22, (int) f23, (int) (f22 + nmVar.N0), (int) (f23 + nmVar.O0));
            this.bc.draw(canvas);
        }
        int alpha2 = brb.k2.getAlpha();
        float strokeWidth = brb.k2.getStrokeWidth();
        if (this.Nb == 1.0f) {
            f7 = this.Q5.b0;
        } else {
            f7 = this.Xb;
        }
        if (f2 > 0.0f) {
            float width = rectF.width() / f3;
            brb.k2.setStrokeWidth((0.5f * strokeWidth * this.Ob) + strokeWidth);
            brb.k2.setAlpha((int) (alpha2 * this.Ob * 0.3f));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, brb.k2);
            brb.k2.setAlpha(alpha2);
            double d = ((-360.0f) * f7) + 180.0f;
            f8 = 0.0f;
            float f24 = f2;
            double d2 = width;
            this.Sb = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
            this.Tb = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            brb.m2.setColor(-1);
            Paint paint4 = brb.m2;
            float min = Math.min(1.0f, f24) * f5;
            if (!this.R1) {
                f10 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f10 = 1.0f;
            }
            paint4.setAlpha((int) (min * f10));
            canvas.drawCircle(this.Sb, this.Tb, (hm.L(3.0f) * this.Pb) + (hm.L(5.0f) * f24) + hm.L(3.0f), brb.m2);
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
                i = brb.k2.getAlpha();
            }
            float f27 = alpha2;
            brb.k2.setAlpha((int) ((1.0f - this.Wb) * f27));
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, brb.k2);
            brb.k2.setAlpha((int) (f27 * this.Wb));
            canvas.drawArc(rectF, -90.0f, this.Vb * 360.0f, false, brb.k2);
            i = i;
        } else {
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, brb.k2);
        }
        if (i != -1) {
            brb.k2.setAlpha(i);
        }
        brb.k2.setStrokeWidth(strokeWidth);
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
        s67 s67Var = this.R5;
        if (s67Var == null) {
            s67Var = this.Q5;
        }
        this.B0 = false;
        ArrayList arrayList = this.x4;
        if (s67Var != null && s67Var.k.message != null && characterStyle != null) {
            if (this.m3 != null && !TextUtils.isEmpty(s67Var.z)) {
                CharSequence charSequence = s67Var.z;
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
                            p67 p67Var = (p67) this.m3.e.get(i6);
                            if (i4 >= p67Var.n && i4 < p67Var.r) {
                                this.A0 = i6;
                                this.B0 = false;
                                j3();
                                try {
                                    d86 c3 = c3();
                                    c3.d(p67Var.e, i4, 0.0f);
                                    p67Var.e.getSelectionPath(i4, i3, c3);
                                    if (i3 >= p67Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.m3.e.size(); i7++) {
                                            p67 p67Var2 = (p67) this.m3.e.get(i7);
                                            int i8 = p67Var2.r - p67Var2.n;
                                            d86 c32 = c3();
                                            c32.d(p67Var2.e, 0, p67Var2.w);
                                            p67Var2.e.getSelectionPath(0, i3 - p67Var2.n, c32);
                                            if (i3 < (p67Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = s67Var.v;
            if ((charSequence2 instanceof Spanned) && s67Var.B2 != null) {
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
                    for (int i10 = 0; i10 < s67Var.B2.size(); i10++) {
                        p67 p67Var3 = (p67) s67Var.B2.get(i10);
                        if (i2 >= p67Var3.n && i2 < p67Var3.r) {
                            this.A0 = i10;
                            this.B0 = false;
                            j3();
                            try {
                                d86 c33 = c3();
                                c33.d(p67Var3.e, i2, 0.0f);
                                p67Var3.e.getSelectionPath(i2, i, c33);
                                if (i >= p67Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < s67Var.B2.size(); i11++) {
                                        p67 p67Var4 = (p67) s67Var.B2.get(i11);
                                        int i12 = p67Var4.r - p67Var4.n;
                                        d86 c34 = c3();
                                        c34.d(p67Var4.e, 0, p67Var4.w);
                                        p67Var4.e.getSelectionPath(0, i - p67Var4.n, c34);
                                        if (i < (p67Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                fd4.g(e2, true);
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

    public final void u0(bd2 bd2Var) {
        bd2Var.D3(this.Dc, this.Fc, this.Gc, this.Hc, this.Ic, this.L0, this.M0, this.qb, this.rb, this.Ec);
    }

    public final void u1(Canvas canvas, Integer num, float f, boolean z) {
        k67 k67Var = this.M;
        if (k67Var != null) {
            int i = k67Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        m79 m79Var = this.O;
        m79Var.getClass();
        m79Var.A = f;
        m79Var.B = z;
        m79Var.d(canvas, this.vb.L1, num);
    }

    public final boolean u2() {
        n67 n67Var;
        if (v2() && (n67Var = this.L) != null && this.M != null && !n67Var.b && !n67Var.i) {
            return true;
        }
        return false;
    }

    public final void u3(int i) {
        s67 s67Var = this.R5;
        if (s67Var == null) {
            s67Var = this.Q5;
        }
        if (s67Var == null) {
            this.o3 = null;
            return;
        }
        b49 b49Var = this.o3;
        if (b49Var == null || !b49Var.e || b49Var.c != (-i)) {
            this.o3 = new b49(this, s67Var.e1(), i);
        }
        this.B0 = true;
    }

    public final void v0() {
        if (this.k7 == null) {
            this.k7 = new ImageReceiver[3];
            this.l7 = new rc0[3];
            this.m7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.k7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.k7[i].q0(hm.L(12.0f));
                    this.l7[i] = new rc0((wqb) null);
                    this.l7[i].s(hm.L(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v1(nu1 nu1Var, Canvas canvas, int i, Integer num, float f) {
        k67 k67Var = this.M;
        if (k67Var != null) {
            int i2 = k67Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        m79 m79Var = this.O;
        m79Var.getClass();
        m79Var.A = f;
        m79Var.f(nu1Var, canvas, i, num);
    }

    public final boolean v2() {
        s67 s67Var;
        if (w2() && (s67Var = this.Q5) != null && !s67Var.O3()) {
            return true;
        }
        return false;
    }

    public final void v3(String str) {
        w3(false, -1, str, false);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        hg0 hg0Var;
        wj8 wj8Var;
        ij8 ij8Var;
        wc2 wc2Var;
        wc2 wc2Var2;
        wc2 wc2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.J2;
            if (drawable != drawableArr[0] && drawable != this.y3 && drawable != drawableArr[1]) {
                ed2 ed2Var = this.Y0;
                if (ed2Var != null) {
                    hg0Var = ed2Var.x;
                } else {
                    hg0Var = null;
                }
                if (drawable == hg0Var || drawable == this.V2 || drawable == this.Xa || ((drawable != null && (((wc2Var = this.uc) != null && drawable == wc2Var.k) || (((wc2Var2 = this.vc) != null && drawable == wc2Var2.k) || ((wc2Var3 = this.bd) != null && drawable == wc2Var3.k)))) || ((this.O != null && (drawable instanceof io)) || (drawable instanceof uc6)))) {
                    return true;
                }
                hd2 hd2Var = this.x2;
                if (hd2Var == null || (ij8Var = hd2Var.l) == null || (drawable != ij8Var && drawable != ij8Var.a)) {
                    ArrayList arrayList = this.Q4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ad2 ad2Var = (ad2) obj;
                        if (ad2Var.w != drawable && ((wj8Var = ad2Var.x) == null || (drawable != wj8Var && drawable != wj8Var.a && drawable != wj8Var.b))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.w(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final int w0(int i, s67 s67Var) {
        TLRPC.Document F0;
        TLRPC.WebPage webPage;
        boolean z;
        int i2;
        lc2 lc2Var;
        lc2 lc2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = s67Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            F0 = messageMedia.document;
            this.N1 = F0;
        } else if (s67Var.D == 0) {
            TLRPC.MessageMedia n1 = s67.n1(s67Var.k);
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
            F0 = s67Var.F0();
            this.N1 = F0;
        }
        int i4 = 0;
        if (F0 != null) {
            double d = 0.0d;
            if (s67.P4(F0)) {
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
                Typeface typeface = hm.a;
                brb.N2.measureText("00:00");
                this.V6 = i3 - hm.L(18.0f);
                Z2(s67Var);
                int L = hm.L(174.0f) + this.N9;
                if (!this.R1) {
                    this.b7 = Math.min(i3, L + ((int) Math.ceil(brb.N2.measureText(hm.g0((int) d, true, false)))));
                }
                this.E4.m = s67Var;
                return 0;
            } else if (s67.J4(this.N1)) {
                this.M1 = (byte) 4;
                if (!s67Var.l5()) {
                    W3();
                    String i0 = hm.i0(this.N1.size, false, false);
                    this.f3 = (int) Math.ceil(brb.C2.measureText(i0));
                    this.e3 = new StaticLayout(i0, brb.C2, this.f3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (s67.J3(this.N1)) {
                F1();
                this.M1 = (byte) 5;
                int L2 = i3 - hm.L(92.0f);
                if (L2 < 0) {
                    L2 = hm.L(100.0f);
                }
                int i6 = L2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(s67Var.y1(true).replace('\n', ' '), brb.O2, i6 - hm.L(12.0f), truncateAt);
                lc2 lc2Var3 = this.K4;
                TextPaint textPaint = brb.O2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                lc2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.K4.d.getLineCount() > 0) {
                    this.K4.e = -((int) Math.ceil(lc2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.K4.d.getLineWidth(0);
                    if (hm.L(104.0f) + lineWidth > this.b7) {
                        this.b7 = hm.L(104.0f) + lineWidth;
                    }
                }
                this.K4.f = new StaticLayout(TextUtils.ellipsize(s67Var.w1(true).replace('\n', ' '), brb.P2, i6, truncateAt), brb.P2, i6, alignment, 1.0f, 0.0f, false);
                if (this.K4.f.getLineCount() > 0) {
                    this.K4.g = -((int) Math.ceil(lc2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.K4.f.getLineWidth(0);
                    if (hm.L(104.0f) + lineWidth2 > this.b7) {
                        this.b7 = hm.L(104.0f) + lineWidth2;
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
                int ceil = (int) Math.ceil(brb.N2.measureText(hm.k0(i7, i7)));
                this.V6 = this.b7 - hm.L(28.0f);
                return ceil;
            } else if (s67.s3(this.N1, s67Var.z2())) {
                this.M1 = (byte) 2;
                if (!s67Var.l5()) {
                    String M0 = nd6.M0(2131753932, "AttachGif");
                    this.C3 = (int) Math.ceil(brb.C2.measureText(M0));
                    TextPaint textPaint2 = brb.C2;
                    int i8 = this.C3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.x3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String i02 = hm.i0(this.N1.size, false, false);
                    this.f3 = (int) Math.ceil(brb.C2.measureText(i02));
                    this.e3 = new StaticLayout(i02, brb.C2, this.f3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.N1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.N1.mime_type.toLowerCase().startsWith("video/mp4"))) || s67.W2(this.N1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.O1 = z;
                if (!z) {
                    i3 += hm.L(30.0f);
                }
                int i9 = i3;
                this.M1 = (byte) 1;
                String B = ad4.B(this.N1);
                if (B.length() == 0) {
                    B = nd6.M0(2131753936, "AttachDocument");
                }
                StaticLayout c = i3b.c(B, brb.G2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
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
                int min = Math.min(i9 - hm.L(30.0f), (int) Math.ceil(brb.C2.measureText("000.0 mm / ".concat(hm.i0(this.N1.size, false, false)))));
                this.C3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(hm.i0(this.N1.size, false, false) + " " + ad4.A(this.N1), brb.C2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.C3 < 0) {
                        this.C3 = hm.L(10.0f);
                    }
                    this.x3 = new StaticLayout(ellipsize2, brb.C2, this.C3 + hm.L(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                if (this.O1) {
                    this.e4 = ad4.w(s67Var.p0, 320, false, null, false);
                    this.f4 = ad4.w(s67Var.p0, 40, false, null, false);
                    if (this.Q5.x3() || (sr3.q(this.a6).l() & 1) == 0) {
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
                        nm nmVar = this.U0;
                        nmVar.G0 = true;
                        nmVar.H0 = true;
                    }
                    this.h4 = "86_86_b";
                    this.U0.Z(ep5.f(photoSize, s67Var.n0), "86_86", ep5.f(this.f4, s67Var.n0), this.h4, this.g4, 0L, null, s67Var, 1);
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
            canvas.drawRoundRect(rectF, f, f, brb.h2);
        }
    }

    public final boolean w2() {
        s67 s67Var = this.Q5;
        if (s67Var != null) {
            return s67Var.P2();
        }
        return brb.g1(this.dc);
    }

    public final boolean w3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.w3(boolean, int, java.lang.String, boolean):boolean");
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
        float L;
        float f4;
        n67 n67Var;
        if ((!this.Q8 || z) && this.R8 != 0) {
            k67 k67Var = this.M;
            if (k67Var == null || (n67Var = this.L) == null || !n67Var.i || k67Var.h) {
                boolean O3 = this.Q5.O3();
                id2 id2Var = this.vb;
                if (O3) {
                    float L2 = id2Var.j1 - hm.L(40.0f);
                    this.d9 = L2;
                    n67 n67Var2 = this.L;
                    if (n67Var2 != null) {
                        this.d9 = (n67Var2.m.e - this.xd) + L2;
                    }
                } else {
                    float L3 = hm.L(8.0f) + id2Var.k1;
                    this.d9 = L3;
                    n67 n67Var3 = this.L;
                    if (n67Var3 != null) {
                        this.d9 = (n67Var3.m.g - this.xd) + L3;
                    }
                    if (v2()) {
                        this.d9 = Math.min(this.d9, getCompactRight() - hm.L(32.0f));
                    }
                }
                float f5 = 0.0f;
                if (this.R8 == 4) {
                    this.e9 = hm.L(6.0f);
                } else {
                    float L4 = (this.e7 + id2Var.j0) - hm.L(41.0f);
                    this.e9 = L4;
                    s67 s67Var = this.Q5;
                    if (s67Var.D == 19 && s67Var.v2 < this.O9) {
                        L4 -= hm.L(22.0f);
                        this.e9 = L4;
                    }
                    n67 n67Var4 = this.L;
                    if (n67Var4 != null) {
                        m67 m67Var = n67Var4.m;
                        float f6 = L4 + m67Var.h;
                        this.e9 = f6;
                        if (m67Var.j) {
                            this.e9 = f6 - getTranslationY();
                        }
                    }
                    if (this.Q5.N5()) {
                        m79 m79Var = this.O;
                        m79Var.getClass();
                        if (this.Lb) {
                            this.e9 -= (1.0f - getVideoTranscriptionProgress()) * m79Var.i(id2Var.L1);
                        } else if (m79Var.a > 0.0f) {
                            this.e9 -= m79Var.i(id2Var.L1);
                        }
                    }
                }
                if (this.R8 != 4) {
                    float L5 = ((this.e7 + id2Var.j0) - hm.L(32.0f)) / 2.0f;
                    if (this.e9 < L5) {
                        this.e9 = L5;
                    }
                }
                if (this.Q5.D == 19) {
                    if (this.R8 == 3 && this.n7 != null) {
                        this.e9 = hm.L(18.0f);
                    } else {
                        this.e9 = 0.0f;
                    }
                }
                if (!this.Q5.O3() && this.Lb && !this.R1) {
                    if (this.G6) {
                        L = (hm.b3(this.X6, w2()) - hm.u) * 0.7f;
                    } else {
                        L = hm.L(50.0f);
                    }
                    if (this.Mb) {
                        f4 = (1.0f - getVideoTranscriptionProgress()) * L;
                    } else {
                        f4 = 0.0f;
                    }
                    if (this.Mb) {
                        f5 = hm.L(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (id2Var.l2) {
                        boolean z3 = this.Mb;
                        float f7 = id2Var.L1;
                        if (!z3) {
                            f7 = 1.0f - f7;
                        }
                        f4 = (1.0f - getVideoTranscriptionProgress()) * f7 * L;
                        boolean z4 = this.Mb;
                        float f8 = id2Var.L1;
                        if (!z4) {
                            f8 = 1.0f - f8;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f8 * hm.L(28.0f);
                    }
                    this.d9 -= f4;
                    this.e9 -= f5;
                    if (v2()) {
                        float compactRight = getCompactRight() - hm.L(32.0f);
                        this.d9 = hm.R1(Math.min(this.U0.w() + hm.L(8.0f), compactRight), Math.min(this.d9 + f4, compactRight), getVideoTranscriptionProgress());
                    }
                }
                this.S8 = true;
                if (this.R8 == 3) {
                    if (!this.y || s67.Q4(this.Q5.k)) {
                        U0(canvas, 1.0f);
                    }
                } else if (!rpa.l0) {
                    float f9 = this.d9;
                    float f10 = this.e9;
                    float L6 = hm.L(32.0f) + f9;
                    float f11 = this.e9;
                    if (this.T8 == 5) {
                        f = 64.0f;
                    } else {
                        f = 32.0f;
                    }
                    RectF rectF = this.c4;
                    rectF.set(f9, f10, L6, f11 + hm.L(f));
                    if (rectF.right >= getMeasuredWidth()) {
                        this.S8 = false;
                        return;
                    }
                    int i2 = (int) ((1.0f - this.E.e) * 255.0f);
                    if (i2 != 255) {
                        float f12 = this.d9;
                        f2 = 32.0f;
                        z2 = false;
                        i = canvas.saveLayerAlpha(f12, this.e9, hm.L(32.0f) + f12, this.e9 + hm.L(64.0f), i2);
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
                            float L7 = hm.L(16.0f);
                            fArr[3] = L7;
                            fArr[2] = L7;
                            fArr[1] = L7;
                            fArr[z5 ? 1 : 0] = L7;
                        } else {
                            f3 = 2.0f;
                        }
                        if (this.c9 == null) {
                            this.c9 = r3;
                            float L8 = hm.L(16.0f);
                            float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, L8, L8, L8, L8};
                        }
                        RectF rectF2 = hm.P;
                        float f13 = this.d9;
                        rectF2.set(f13, this.e9, hm.L(f2) + f13, this.e9 + hm.L(f2));
                        Path path3 = this.Z8;
                        float[] fArr3 = this.b9;
                        Path.Direction direction = Path.Direction.CW;
                        path3.addRoundRect(rectF2, fArr3, direction);
                        rectF2.set(this.d9, this.e9 + hm.L(f2), this.d9 + hm.L(f2), this.e9 + hm.L(64.0f));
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
                        float L9 = hm.L(16.0f);
                        float L10 = hm.L(16.0f);
                        if (this.U8) {
                            str = "paintChatActionBackgroundSelected";
                        }
                        canvas.drawRoundRect(rectF, L9, L10, c2(str));
                    }
                    if (i2()) {
                        canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), brb.h2);
                    }
                    byte b2 = this.R8;
                    if (b2 == 2) {
                        Drawable b22 = b2("drawableGoIcon");
                        jg0.u(b22, (this.d9 + hm.L(16.0f)) - (b22.getIntrinsicWidth() / f3), (this.e9 + hm.L(16.0f)) - (b22.getIntrinsicHeight() / f3));
                        b22.draw(canvas);
                    } else {
                        float f14 = this.d9;
                        if (b2 == 4) {
                            int L11 = (int) (f14 + hm.L(16.0f));
                            int L12 = (int) (this.e9 + hm.L(16.0f));
                            Drawable b23 = b2("drawableCloseIcon");
                            int intrinsicWidth = b23.getIntrinsicWidth() / 2;
                            int intrinsicHeight = b23.getIntrinsicHeight() / 2;
                            b23.setBounds(L11 - intrinsicWidth, L12 - intrinsicHeight, intrinsicWidth + L11, intrinsicHeight + L12);
                            jg0.u(b23, this.d9 + hm.L(4.0f), this.e9 + hm.L(4.0f));
                            canvas.save();
                            canvas.scale(0.65f, 0.65f, b23.getBounds().centerX(), b23.getBounds().centerY());
                            b23.draw(canvas);
                            canvas.restore();
                            if (this.T8 == 5) {
                                Drawable b24 = b2("drawableMoreIcon");
                                int intrinsicWidth2 = b24.getIntrinsicWidth() / 2;
                                int intrinsicHeight2 = b24.getIntrinsicHeight() / 2;
                                b24.setBounds(L11 - intrinsicWidth2, L12 - intrinsicHeight2, L11 + intrinsicWidth2, L12 + intrinsicHeight2);
                                jg0.u(b24, this.d9 + hm.L(4.0f), this.e9 + hm.L(34.0f));
                                b24.draw(canvas);
                            }
                        } else {
                            int L13 = (int) (f14 + hm.L(16.0f));
                            int L14 = (int) (this.e9 + hm.L(16.0f));
                            Drawable b25 = b2("drawableShareIcon");
                            int intrinsicWidth3 = b25.getIntrinsicWidth() / 2;
                            int intrinsicHeight3 = b25.getIntrinsicHeight() / 2;
                            b25.setBounds(L13 - intrinsicWidth3, L14 - intrinsicHeight3, L13 + intrinsicWidth3, L14 + intrinsicHeight3);
                            jg0.u(b25, this.d9 + hm.L(4.0f), this.e9 + hm.L(4.0f));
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
        s67 s67Var;
        int i;
        if (v2() && !this.F && (i = (s67Var = this.Q5).D) != 16 && i != 27 && !s67Var.g3() && !this.Q5.q4()) {
            s67 s67Var2 = this.Q5;
            if (s67Var2.G != null || s67Var2.Z0() != 0 || this.Q5.k.post) {
                k67 k67Var = this.M;
                if (k67Var == null || (k67Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void x3(float f, float f2, float f3, float f4) {
        nm nmVar = this.U0;
        nmVar.i0(f, f2, f3, f4);
        byte b = this.M1;
        if (b != 4 && b != 2) {
            return;
        }
        this.M3 = (int) (nmVar.L0 + hm.L(8.0f));
        int L = (int) (nmVar.M0 + hm.L(8.0f));
        this.N3 = L;
        int i = this.M3;
        int L2 = hm.L(24.0f) + this.N3;
        this.R0.p(i, L, hm.L(24.0f) + i, L2);
        this.K3 = (int) bq1.z(nmVar.N0, hm.L(48.0f), 2.0f, f);
        int z = (int) bq1.z(nmVar.O0, hm.L(48.0f), 2.0f, nmVar.M0);
        this.L3 = z;
        int i2 = this.K3;
        int i3 = this.L3;
        this.Q0.p(i2, z, hm.L(48.0f) + i2, hm.L(48.0f) + i3);
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.y():void");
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
            this.D2 = hm.L(33.0f);
            CharSequence charSequence = this.z2;
            if (charSequence == null) {
                byte b = this.y2;
                if (b == 12) {
                    charSequence = nd6.M0(2131747503, null);
                } else if (b == 1) {
                    charSequence = nd6.M0(2131747507, null);
                } else if (b == 29) {
                    charSequence = nd6.M0(2131747504, null);
                } else if (b == 13) {
                    charSequence = nd6.M0(2131745297, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = nd6.M0(2131747481, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = nd6.M0(2131747511, null);
                } else if (b == 10) {
                    charSequence = nd6.M0(2131747508, null);
                } else if (b == 2) {
                    charSequence = nd6.M0(2131747495, null);
                } else if (b == 3) {
                    charSequence = nd6.M0(2131747482, null);
                } else if (b == 5) {
                    charSequence = nd6.M0(2131743176, null);
                } else if (b == 6) {
                    charSequence = nd6.M0(2131747509, null);
                } else if (b == 7) {
                    charSequence = nd6.M0(2131747479, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = nd6.M0(2131742987, null);
                    } else if (b == 14) {
                        charSequence = nd6.M0(2131743178, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = nd6.M0(2131752867, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = nd6.M0(2131747484, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = nd6.M0(2131743161, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = nd6.M0(2131753307, null);
                        } else if (b == 20) {
                            charSequence = nd6.M0(2131747499, null);
                        } else if (b == 21) {
                            charSequence = nd6.M0(2131754191, null);
                        } else if (b == 23) {
                            charSequence = nd6.M0(2131747480, null);
                        } else if (b == 24) {
                            charSequence = nd6.M0(2131747502, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.Id;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.a6).getCurrentTime()) {
                                    charSequence = nd6.M0(2131747496, null);
                                    z = false;
                                } else {
                                    if (this.Id.sold_out) {
                                        charSequence = nd6.M0(2131747497, null);
                                    } else {
                                        charSequence = nd6.M0(2131747498, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new do2(2131231120, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = nd6.M0(2131747478, null);
                            }
                        } else if (b == 27) {
                            charSequence = nd6.M0(2131748802, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = nd6.M0(2131743177, null);
                        } else {
                            charSequence = nd6.M0(2131748915, null);
                        }
                    } else {
                        charSequence = nd6.M0(2131753577, null);
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) s67.n1(this.Q5.k).webpage;
                    if (tL_webPage != null && tL_webPage.url.contains("voicechat=")) {
                        charSequence = nd6.M0(2131742986, null);
                    } else {
                        charSequence = nd6.M0(2131742987, null);
                    }
                }
            }
            if (this.Q5.q4() && this.b7 < (measureText = (int) (brb.M2.measureText(charSequence, 0, charSequence.length()) + hm.L(75.0f)))) {
                this.b7 = measureText;
            }
            int L = this.b7 - hm.L(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, brb.M2, L, TextUtils.TruncateAt.END), brb.M2, hm.L(2.0f) + L, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            this.D2 = i2 - hm.L(f2);
            int L2 = hm.L(46.0f) + this.v0;
            this.v0 = L2;
            if (this.Q5.D == 12) {
                this.v0 = hm.L(14.0f) + L2;
            }
            if (this.Q5.q4()) {
                this.v0 = hm.L(2.0f) + this.v0;
            }
            StaticLayout staticLayout2 = this.r2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.D2 - Math.ceil(this.r2.getLineWidth(0)))) / 2;
                if (this.y2 == 0) {
                    i = hm.L(8.0f);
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
        this.hd.setColor(brb.p1(f * 0.2f, i));
        this.hd.setPathEffect(d86.c());
        canvas.drawPath(path, this.hd);
        canvas.restore();
    }

    public final boolean y2() {
        if (this.Q5 != null && this.L == null && !this.B5 && x2() && H2()) {
            return true;
        }
        return false;
    }

    public final void y3(defpackage.s67 r116, defpackage.n67 r117, boolean r118, boolean r119, boolean r120, boolean r121) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.y3(s67, n67, boolean, boolean, boolean, boolean):void");
    }

    public final void z() {
        C(getX(), this.ob, getMeasuredWidth(), this.pb);
    }

    public final void z0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd2.z0(long, long):void");
    }

    public final void z1(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, float f2, float f3, float f4, boolean z6, boolean z7) {
        float photoBottom;
        float f5;
        float f6;
        float f7;
        int L;
        int L2;
        int i;
        Drawable b2;
        Drawable drawable;
        int v0;
        float f8;
        s67 s67Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.M1 != 7 || ((s67Var = this.Q5) != null && s67Var.f4())) {
            photoBottom = getPhotoBottom() + this.w0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.O.i(this.vb.L1) + hm.L(this.K ? 4.0f : 5.0f)));
        }
        float L3 = photoBottom - hm.L(8.5f);
        s67 s67Var2 = this.Q5;
        float L4 = (s67Var2 == null || !s67Var2.M2()) ? 0.0f : hm.L(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            lk7 lk7Var = brb.E3;
            if (I3()) {
                if (this.Q5.O5()) {
                    f5 = 1.0f;
                    v0 = brb.v0(brb.Zc, this.dc);
                    int i2 = this.d7;
                    f8 = z5 ? 24.0f : 22.0f;
                    lk7Var.getClass();
                    f7 = 4.0f;
                    jg0.u(lk7Var, ((i2 - hm.L(f8)) - hm.L(12.0f)) + L4, (L3 - hm.L(12.0f)) + f2);
                    lk7Var.setAlpha((int) (this.k4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    v0 = brb.v0(brb.kd, this.dc);
                    int i3 = this.d7;
                    f8 = z5 ? 24.0f : 22.0f;
                    lk7Var.getClass();
                    jg0.u(lk7Var, ((i3 - hm.L(f8)) - hm.L(12.0f)) + L4, (L3 - hm.L(12.0f)) + f2);
                    lk7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                v0 = brb.v0(brb.Eb, this.dc);
                lk7Var.getClass();
                f6 = 18.5f;
                jg0.u(lk7Var, (this.d7 - hm.L(18.5f)) - hm.L(12.0f), ((f3 - hm.L(8.5f)) - hm.L(12.0f)) + f2);
                lk7Var.setAlpha((int) (f10 * 255.0f));
            }
            lk7Var.a(v0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, lk7Var.getBounds().centerX(), lk7Var.getBounds().centerY());
            }
            lk7Var.draw(canvas);
            lk7Var.setAlpha(255);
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
                            canvas.translate(hm.L(4.8f) * (f5 - f4), 0.0f);
                        }
                        jg0.u(drawable, ((this.d7 - hm.L(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + L4, (L3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        jg0.u(drawable, ((this.d7 - hm.L(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + L4, (L3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.k4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * hm.L(4.8f), 0.0f);
                        }
                        jg0.u(brb.F3, (this.d7 - hm.L(z5 ? 28.3f : 26.3f)) - brb.F3.getIntrinsicWidth(), (L3 - brb.F3.getIntrinsicHeight()) + f2);
                    } else {
                        jg0.u(brb.F3, (this.d7 - hm.L(z5 ? 23.5f : 21.5f)) - brb.F3.getIntrinsicWidth(), (L3 - brb.F3.getIntrinsicHeight()) + f2);
                    }
                    brb.F3.setAlpha((int) (this.k4 * 255.0f * f10));
                    drawable = brb.F3;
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
                        canvas.translate((f5 - f4) * hm.L(f7), 0.0f);
                    }
                    b2 = b2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    jg0.u(b2, ((this.d7 - hm.L(22.5f)) - b2.getIntrinsicWidth()) + L4, ((f3 - hm.L((this.G || this.F) ? 9.0f : 8.0f)) - b2.getIntrinsicHeight()) + f2);
                } else {
                    b2 = b2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    jg0.u(b2, ((this.d7 - hm.L(f6)) - b2.getIntrinsicWidth()) + L4, ((f3 - hm.L((this.G || this.F) ? 9.0f : 8.0f)) - b2.getIntrinsicHeight()) + f2);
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
                Drawable b22 = this.Q5.O5() ? b2("drawableMsgStickerHalfCheck") : brb.G3;
                jg0.u(b22, ((this.d7 - hm.L(z5 ? 23.5f : 21.5f)) - b22.getIntrinsicWidth()) + L4, (L3 - b22.getIntrinsicHeight()) + f2);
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
                jg0.u(b23, (this.d7 - hm.L(18.0f)) - b23.getIntrinsicWidth(), ((f3 - hm.L((this.G || this.F) ? 9.0f : 8.0f)) - b23.getIntrinsicHeight()) + f2);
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
                L = i4 - hm.L(34.5f);
                L2 = hm.L(26.5f);
            } else {
                L = i4 - hm.L(32.0f);
                if (!this.G && !this.F) {
                    f11 = 21.0f;
                }
                L2 = hm.L(f11);
            }
            float f12 = (f3 - L2) + f2;
            RectF rectF = this.c4;
            rectF.set((int) (L + L4), f12, hm.L(14.0f) + i, hm.L(14.0f) + f12);
            int alpha = brb.b2.getAlpha();
            brb.b2.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, hm.L(f5), hm.L(f5), brb.b2);
            brb.b2.setAlpha(alpha);
            jg0.u(brb.j4, hm.L(6.0f) + i, f12 + hm.L(2.0f));
            brb.j4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, brb.j4.getBounds().centerX(), brb.j4.getBounds().centerY());
            }
            brb.j4.draw(canvas);
            brb.j4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final boolean z2(s67 s67Var) {
        int i = s67.n1(this.Q5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.a6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - s67Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - s67Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public void z3(s67 s67Var, n67 n67Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.O0) {
            y3(s67Var, n67Var, z, z2, z3, z4);
            return;
        }
        this.R5 = s67Var;
        this.S5 = n67Var;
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
        vc2 vc2Var;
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
            if (!this.jc || (vc2Var = this.fb) == null) {
                return;
            }
            vc2Var.d();
        }
    }

    public void setBackgroundTopY(int i) {
        int i2;
        int i3;
        s57 s57Var = this.L6;
        int i4 = this.L0;
        int i5 = this.M0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = hm.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.N0;
                s57Var.p((int) (i + f), i3, i2, (int) f, this.qb, this.rb, this.F, (this.G && this.vb.A0 == 1.0f) ? false : true);
                s57Var.u = j2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.N0;
        s57Var.p((int) (i + f2), i3, i2, (int) f2, this.qb, this.rb, this.F, (this.G && this.vb.A0 == 1.0f) ? false : true);
        s57Var.u = j2();
    }

    public bd2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
