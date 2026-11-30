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
public class ec2 extends jf0 implements b1a, no5, tq3, xob, ap7, b94, ol5, fv5 {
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
    public vg8 A8;
    public StaticLayout A9;
    public Object Aa;
    public l34 Ab;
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
    public final tb2 Cb;
    public long Cc;
    public int[] Cd;
    public final Rect D0;
    public byte D1;
    public int D2;
    public enb D3;
    public final ub2 D4;
    public int D5;
    public boolean D6;
    public boolean D7;
    public boolean D8;
    public final StaticLayout[] D9;
    public tl Da;
    public int Db;
    public int Dc;
    public Paint Dd;
    public final fm0 E;
    public int E0;
    public float E1;
    public boolean E2;
    public enb E3;
    public final i1a E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public boolean E8;
    public int E9;
    public tl Ea;
    public int Eb;
    public int Ec;
    public float Ed;
    public boolean F;
    public int F0;
    public boolean F1;
    public boolean F2;
    public enb F3;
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
    public nb2 J4;
    public rb2 J5;
    public int J6;
    public Drawable J7;
    public final RectF J8;
    public final float[] J9;
    public String Ja;
    public final tb2 Jb;
    public o40 Jc;
    public boolean K;
    public boolean K0;
    public long K1;
    public final cc2[] K2;
    public int K3;
    public ob2 K4;
    public int K5;
    public boolean K6;
    public Drawable K7;
    private final Path K8;
    public float K9;
    public boolean Ka;
    public final SparseArray Kb;
    public hba Kc;
    public t57 L;
    public int L0;
    public long L1;
    public final int[] L2;
    public int L3;
    public StaticLayout L4;
    public boolean L5;
    public y47 L6;
    public int L7;
    public final float[] L8;
    public float L9;
    public boolean La;
    public boolean Lb;
    public boolean Lc;
    public q57 M;
    public int M0;
    public byte M1;
    public final RectF M2;
    public int M3;
    public double M4;
    public boolean M5;
    public y47 M6;
    public boolean M7;
    public lm M8;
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
    public i76 N8;
    public int N9;
    public cm Na;
    public float Nb;
    public ek7 Nc;
    public final f79 O;
    public boolean O0;
    public boolean O1;
    public float O2;
    public int O3;
    public int O4;
    public zra O5;
    public int O6;
    public boolean O7;
    public zb6 O8;
    public int O9;
    public cm Oa;
    public float Ob;
    public boolean Oc;
    public final az4 P;
    public boolean P0;
    public zm3 P1;
    public SpannableStringBuilder P2;
    public boolean P3;
    public final ArrayList P4;
    public boolean P5;
    public int P6;
    public CheckBoxBase P7;
    public ArrayList P8;
    public int P9;
    public cm Pa;
    public float Pb;
    public final pb2 Pc;
    public final cz4 Q;
    public final RadialProgress2 Q0;
    public int Q1;
    public boolean Q2;
    public boolean Q3;
    public final ArrayList Q4;
    public y57 Q5;
    public int Q6;
    public StaticLayout Q7;
    public boolean Q8;
    public int Q9;
    public cm Qa;
    public float Qb;
    public Runnable Qc;
    public boolean R;
    public final RadialProgress2 R0;
    public boolean R1;
    public boolean R2;
    public boolean R3;
    public float R4;
    public y57 R5;
    public int R6;
    public StaticLayout R7;
    public byte R8;
    public CharSequence R9;
    public cm Ra;
    public long Rb;
    public Runnable Rc;
    public long S;
    public boolean S0;
    public boolean S1;
    public long S2;
    public int S3;
    public int S4;
    public t57 S5;
    public boolean S6;
    public final AtomicReference S7;
    public boolean S8;
    public boolean S9;
    public w41 Sa;
    public float Sb;
    public int Sc;
    public enb T;
    public final int[] T0;
    public boolean T1;
    public boolean T2;
    public int T3;
    public int T4;
    public boolean T5;
    public qac T6;
    public final ImageReceiver T7;
    public byte T8;
    public boolean T9;
    public w41 Ta;
    public float Tb;
    public int Tc;
    public i76 U;
    public final ml U0;
    public boolean U1;
    public int U2;
    public int U3;
    public float U4;
    public boolean U5;
    public qac U6;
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
    public fe5 X5;
    public boolean X6;
    public int X7;
    public byte X8;
    public final float[] X9;
    public hf0 Xa;
    public float Xb;
    public Drawable Xc;
    public hc2 Y0;
    public int Y1;
    public int Y2;
    public boolean Y3;
    public boolean Y4;
    public AnimatorSet Y5;
    public boolean Y6;
    public int Y7;
    public boolean Y8;
    public zra Y9;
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
    public xhb Zc;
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
    public final x47 ac;
    public int ad;
    public enb b0;
    public j49 b1;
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
    public ihc bc;
    public zb2 bd;
    public i76 c0;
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
    public vb2 cc;
    public StaticLayout cd;
    public CornerPathEffect d0;
    public Paint d1;
    public float d2;
    public final tq9 d3;
    public TLObject d4;
    public int d5;
    public byte[] d6;
    public int d7;
    public boolean d8;
    public float d9;
    public yra da;
    public float db;
    public kqb dc;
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
    public i76 ed;
    public boolean f;
    public s0c f0;
    public h6b f1;
    public int f2;
    public int f3;
    public TLRPC.PhotoSize f4;
    public boolean f5;
    public boolean f6;
    public CheckBoxBase[] f7;
    public boolean f8;
    public float f9;
    private Path fa;
    public yb2 fb;
    public final vy6 fc;
    private final Path fd;
    public int g0;
    public boolean g1;
    public StaticLayout g2;
    public int g3;
    public BitmapDrawable g4;
    public boolean g5;
    public boolean g6;
    public nq5 g7;
    public boolean g8;
    public float g9;
    public float[] ga;
    public final q47 gb;
    public final ArrayList gc;
    public final RectF gd;
    public boolean h;
    public uhb h0;
    public float h1;
    public StaticLayout h2;
    public boolean h3;
    public String h4;
    public float h5;
    public boolean h6;
    public zb6 h7;
    public lm h8;
    public StaticLayout h9;
    public final float ha;
    public int hb;
    public final Stack hc;
    public Paint hd;
    public int i0;
    public float i1;
    public float i2;
    public jc2 i3;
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
    public w57 jd;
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
    public th2 kc;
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
    public final pb2 lc;
    public boolean ld;
    public tl m0;
    public CheckBoxBase m1;
    public boolean m2;
    public w57 m3;
    public long m4;
    public jvb m5;
    public boolean m6;
    public boolean[] m7;
    public Drawable m8;
    public StaticLayout m9;
    public String ma;
    public float mb;
    public final pb2 mc;
    public long md;
    public int n;
    public boolean n0;
    public boolean n1;
    public w41 n2;
    public w57 n3;
    public long n4;
    public lm n5;
    public boolean n6;
    public StaticLayout n7;
    public id9 n8;
    public final RectF n9;
    public zra na;
    public boolean nb;
    public long nc;
    public long nd;
    public int o0;
    public boolean o1;
    public StaticLayout o2;
    public u39 o3;
    public boolean o4;
    public int o5;
    public boolean o6;
    public qm o7;
    public id9 o8;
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
    public id9 p8;
    public RectF p9;
    public final float[] pa;
    public int pb;
    public float pc;
    public final RectF pd;
    public int q0;
    public long q1;
    public StaticLayout q2;
    public w57 q3;
    public gm q4;
    public boolean q5;
    public boolean q6;
    public int q7;
    public id9 q8;
    public lm0 q9;
    public StaticLayout qa;
    public int qb;
    public y47[] qc;
    public final RectF qd;
    public q74 r;
    public int r0;
    public int r1;
    public StaticLayout r2;
    public int r3;
    public t76 r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public id9 r8;
    public int r9;
    public int ra;
    public int rb;
    public boolean rc;
    public Paint rd;
    public boolean s;
    public gc2 s0;
    public gc0 s1;
    public float s2;
    public float s3;
    public v57 s4;
    public float s5;
    public boolean s6;
    public boolean s7;
    public boolean s8;
    public float s9;
    public String sa;
    public boolean sb;
    public boolean sc;
    public Paint sd;
    public ic2 t0;
    public fn2 t1;
    public float t2;
    public float t3;
    public int t4;
    public int t5;
    public long t6;
    public int t7;
    public m2b t8;
    public float t9;
    public StaticLayout ta;
    public final boolean tb;
    public boolean tc;
    public float td;
    public int u0;
    public qp4 u1;
    public boolean u2;
    public int u3;
    public final p76 u4;
    public float u5;
    public boolean u6;
    public int u7;
    public int u8;
    public float u9;
    public int ua;
    public float ub;
    public zb2 uc;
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
    public final lc2 vb;
    public zb2 vc;
    public w57 vd;
    public oj1 w;
    public int w0;
    public boolean w1;
    public fc2 w2;
    public int w3;
    public final ArrayList w4;
    public int w5;
    public boolean w6;
    public int w7;
    public enb w8;
    public boolean w9;
    public TLRPC.User wa;
    public boolean wb;
    public boolean wc;
    public float wd;
    public final gc9 x;
    public int x0;
    public boolean x1;
    public kc2 x2;
    public StaticLayout x3;
    public final ArrayList x4;
    public int x5;
    public boolean x6;
    public boolean x7;
    public enb x8;
    public boolean x9;
    public TLRPC.Chat xa;
    public boolean xb;
    public boolean xc;
    public float xd;
    public boolean y;
    public int y0;
    public boolean y1;
    public byte y2;
    public gn y3;
    public zb6 y4;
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
    public gn z3;
    public ArrayList z4;
    public String z5;
    public int z6;
    public boolean z7;
    public int z8;
    public float z9;
    public String za;
    public final lm zb;
    public zb2 zc;
    public RectF zd;

    public ec2(Context context, int i, boolean z, vy6 vy6Var, kqb kqbVar) {
        super(context);
        boolean z2;
        this.h = true;
        this.x = new gc9((byte) 2);
        t43 t43Var = t43.h;
        this.E = new fm0(0, this, t43Var, 380L, false);
        this.O = new f79(this);
        this.P = new az4(this);
        this.Q = new cz4(this);
        this.D0 = new Rect();
        this.H0 = -1;
        this.I0 = -1;
        this.T0 = new int[4];
        this.J2 = new Drawable[2];
        this.K2 = new cc2[2];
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
        this.u4 = new p76(this);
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
        this.vb = new lc2(this);
        this.zb = new lm(200L, this, t43.g);
        this.Cb = new tb2(this, (byte) 0);
        this.Jb = new tb2(this, (byte) 1);
        this.Kb = new SparseArray();
        this.Yb = -1;
        this.ac = new x47();
        this.gc = new ArrayList();
        this.hc = new Stack();
        this.ic = new Path();
        this.lc = new pb2(this, (byte) 11);
        this.mc = new pb2(this, (byte) 2);
        this.tc = false;
        this.Bc = new AtomicReference();
        this.Cc = -1L;
        this.Oc = false;
        this.Pc = new pb2(this, (byte) 0);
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
        this.dc = kqbVar;
        this.ec = z;
        this.fc = vy6Var;
        if (vy6Var == null) {
            this.fc = new vy6(context, (byte) 20);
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
        imageReceiver.q0(gl.M(21.0f));
        this.B7 = new rb0((kqb) null);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.T7 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.q0(gl.M(4.0f));
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.F7 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.q0(gl.M(26.1f));
        this.Z5 = vq3.q(i).k();
        this.X0 = new rb0((kqb) null);
        ml mlVar = new ml(this, this, (byte) 3);
        this.U0 = mlVar;
        mlVar.A1 = true;
        mlVar.m0 = true;
        mlVar.h1 = this;
        ImageReceiver imageReceiver4 = new ImageReceiver(this);
        this.V0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.m0 = true;
        this.Q0 = new RadialProgress2(this, kqbVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, kqbVar);
        this.R0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(gl.M(15.0f));
        ub2 ub2Var = new ub2(this, this);
        this.D4 = ub2Var;
        ub2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        lm lmVar = new lm(125L, 600L, t43Var);
        obj.v = lmVar;
        obj.w = 1.0f;
        lm lmVar2 = new lm(150L, t43.f);
        obj.B = lmVar2;
        obj.J = false;
        if (i1a.N == null) {
            i1a.N = new Paint(1);
            i1a.O = new Paint(1);
            Paint paint = i1a.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            i1a.O.setStyle(style);
        }
        this.E4 = obj;
        obj.k = this;
        obj.n = this;
        lmVar2.a = this;
        lmVar.a = this;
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
        drawable2.n = kqbVar;
        drawable2.j = this;
        this.d3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static boolean F2(zb2 zb2Var, float f, float f2) {
        RectF rectF = zb2Var.d;
        if (f >= rectF.left - gl.M(6.0f) && f <= rectF.right + gl.M(6.0f) && f2 >= rectF.top - gl.M(4.0f) && f2 <= rectF.bottom + gl.M(4.0f)) {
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
        return c3b.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, gl.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static int M1(q57 q57Var) {
        int i = 0;
        if (q57Var != null) {
            if ((q57Var.l & 2) == 0) {
                i = gl.M(4.0f);
            }
            if ((q57Var.l & 1) == 0) {
                return gl.M(4.0f) + i;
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

    public static String N3(y57 y57Var, y57 y57Var2, boolean z, int i) {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!y57Var.w1 && !y57Var.q4() && !y57.a4(y57Var.k) && !y57.c5(y57Var.k)) {
            if (!y57Var.r1 || y57Var.k.date != 2147483646) {
                if (y57Var.V != 0) {
                    return sc6.T(y57Var.V) + ", " + sc6.D0().o0().format(y57Var.V * 1000);
                } else if (y57Var.j2) {
                    return sc6.T(y57Var2.k.date) + ", " + sc6.D0().o0().format(y57Var2.k.date * 1000);
                } else if (z) {
                    if (ce7.s1(y57Var.K1).l4.f0.f) {
                        if (i == 0 && y57Var.Y2()) {
                            i = ConnectionsManager.getInstance(y57Var.K1).getCurrentTime();
                        }
                        return sc6.L(i);
                    }
                    return sc6.M0(2131751167, null) + " " + sc6.D0().o0().format(y57Var2.k.date * 1000);
                } else if (y57Var.n2 && (messageFwdHeader = (message = y57Var.k).fwd_from) != null && ((messageFwdHeader.date != 0 || messageFwdHeader.saved_date != 0) && !(y57.n1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = y57Var.k.fwd_from;
                    int i2 = messageFwdHeader2.saved_date;
                    if (i2 == 0) {
                        i2 = messageFwdHeader2.date;
                    }
                    return sc6.O(i2);
                } else {
                    return sc6.D0().o0().format(y57Var2.k.date * 1000);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.S1(int, int, int, int):android.graphics.PointF");
    }

    public static boolean W2() {
        return l96.e(2);
    }

    public static StaticLayout X2(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder O3 = O3(charSequence);
        if (O3 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(O3, textPaint, i, truncateAt);
            int M = gl.M(2.0f) + Math.max(1, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())));
            return c3b.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    public static void Y0(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((gl.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static int[] Z1(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        hpb hpbVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof vac) && (hpbVar = ((vac) characterStyle).a) != null && (messageEntity = hpbVar.d) != null) {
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
        y57 y57Var;
        TLRPC.User user = this.wa;
        if (user != null) {
            return fg3.c(user);
        }
        if (this.xa != null && (y57Var = this.Q5) != null && y57.B0(y57Var.k) != 1271266957 && this.xa.signature_profiles) {
            long n = fg3.n(this.Q5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.a6;
            if (i >= 0) {
                TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(n));
                if (X1 != null) {
                    return fg3.c(X1);
                }
            } else {
                TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    return fg3.c(M0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        TLRPC.User user = this.wa;
        if (user != null) {
            return cec.r(user);
        }
        TLRPC.Chat chat = this.xa;
        y57 y57Var = this.Q5;
        if (chat != null) {
            if (y57Var != null && y57.B0(y57Var.k) != 1271266957 && this.xa.signature_profiles) {
                long n = fg3.n(this.Q5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.a6;
                if (i >= 0) {
                    TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(n));
                    if (X1 != null) {
                        return cec.r(X1);
                    }
                } else {
                    TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-n));
                    if (M0 != null) {
                        return M0.title;
                    }
                }
            }
            return this.xa.title;
        } else if (y57Var != null && y57Var.q4()) {
            return this.Q5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        y57 y57Var;
        TLRPC.User user = this.wa;
        if (user != null) {
            Long i = cec.i(user);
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
        } else if (this.xa != null && (y57Var = this.Q5) != null && y57.B0(y57Var.k) != 1271266957 && this.xa.signature_profiles) {
            long n = fg3.n(this.Q5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.a6;
            if (i2 >= 0) {
                TLRPC.User X1 = ce7.s1(i3).X1(Long.valueOf(n));
                if (X1 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = X1.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Ca = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return cec.i(X1);
            }
            TLRPC.Chat M0 = ce7.s1(i3).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ca = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(fg3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (v2()) {
            return gl.M(24.0f);
        }
        if (I3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return gl.M(f);
    }

    private int getCompactHeaderColor() {
        return en2.k(pqb.v0(pqb.Sa, this.dc), pqb.v0(pqb.ua, this.dc));
    }

    private int getCompactInShift() {
        if (v2()) {
            return (gl.M(16.0f) - gl.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (y2() && (i = this.N9) > 0) {
            return gl.M(6.0f) + i;
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.x9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.Ba != 0) {
            compactLeft += gl.M(20.0f);
        }
        if (this.h9 != null) {
            compactLeft += this.i9;
        }
        if (this.Aa != null && this.R6 <= 0) {
            compactLeft += gl.M(20.0f);
        }
        if (this.m9 != null) {
            int i = 0;
            float lineWidth = this.m9.getLineWidth(0) + gl.M(8.0f);
            if (this.j9) {
                i = gl.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + gl.M(6.0f);
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.J) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = gl.M(f) + this.yc + this.vb.k0;
        StaticLayout staticLayout = this.h9;
        if (staticLayout != null && this.M9 != null && staticLayout.getLineCount() > 0 && this.M9.getLineCount() > 0) {
            M += this.h9.getLineBaseline(0) - this.M9.getLineBaseline(0);
        }
        t57 t57Var = this.L;
        if (t57Var != null) {
            s57 s57Var = t57Var.m;
            if (s57Var.j) {
                return (s57Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactSideButtonColumn() {
        y57 y57Var;
        if (this.Lb && this.R8 != 0 && (y57Var = this.Q5) != null && y57Var.S4()) {
            return gl.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (v2()) {
            return gl.M(71.0f) * this.Z6;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.Y6) {
            return gl.M(71.0f);
        }
        return 0;
    }

    private lv1 getDraftMessageMeasureController() {
        yb2 yb2Var = this.fb;
        if (yb2Var != null) {
            return yb2Var.S();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.W0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            gl.m2(colorMatrix, 0.9f);
            gl.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.W0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private fn2 getForwardVerifiedSpan() {
        fn2 fn2Var = this.t1;
        if (fn2Var == null) {
            in2 in2Var = new in2(getContext().getResources().getDrawable(2131232818).mutate(), getContext().getResources().getDrawable(2131232819).mutate());
            in2Var.x = true;
            fn2Var = new fn2(0, in2Var);
            this.t1 = fn2Var;
            fn2Var.d = false;
        }
        in2 in2Var2 = (in2) fn2Var.c;
        Drawable drawable = in2Var2.a;
        int v0 = pqb.v0(pqb.z9, this.dc);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
        in2Var2.b.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.A9, this.dc), mode));
        this.t1.c((int) (pqb.X2.getTextSize() * 0.95f));
        return this.t1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        y57 y57Var = this.Q5;
        if (y57Var != null && y57Var.t1) {
            parentWidth = this.L0;
        }
        if (!gl.E && gl.P1()) {
            if (!gl.O1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - gl.l1(parentWidth, 0, 0);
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
        return gl.M(f);
    }

    private int getNameHeight() {
        if (this.x9 && !w2()) {
            if (this.m9 == null) {
                return gl.M(31.0f);
            }
            return gl.M(37.66f);
        }
        return (int) (pqb.W2.getTextSize() + gl.M(5.0f));
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        lc2 lc2Var = this.vb;
        boolean z = lc2Var.Q2;
        boolean z2 = this.x9;
        float f3 = 0.0f;
        if (z) {
            f = gl.U1(!z2, z2, lc2Var.L1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = pqb.W2.getTextSize() + gl.M(5.0f);
        if (this.m9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = gl.M(f2);
        if (!w2()) {
            f3 = f;
        }
        return gl.S1(textSize, M, f3);
    }

    private ArrayList<TLRPC.Peer> getRecentRepliers() {
        TLRPC.MessageReplies messageReplies;
        t57 t57Var = this.L;
        if (t57Var != null && !t57Var.d.isEmpty() && (messageReplies = ((y57) this.L.d.get(0)).k.replies) != null) {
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
        kqb kqbVar = this.dc;
        if (kqbVar == null) {
            return 0;
        }
        y57 y57Var = this.Q5;
        if (y57Var != null && y57Var.N3()) {
            i = pqb.Pc;
        } else {
            i = pqb.sa;
        }
        return kqbVar.h(i);
    }

    private float getUseTranscribeButtonProgress() {
        lc2 lc2Var = this.vb;
        boolean z = lc2Var.o1;
        boolean z2 = this.I4;
        if (z) {
            float f = lc2Var.L1;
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

    public static ac2 x0(int i, String str, int i2, float f) {
        ac2 ac2Var = new ac2();
        ac2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, pqb.M2, i2, TextUtils.TruncateAt.END), pqb.M2, gl.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        ac2Var.d = staticLayout;
        ac2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            ac2Var.c = ((float) (ac2Var.b - Math.ceil(ac2Var.d.getLineWidth(0)))) / 2.0f;
            ac2Var.c -= (int) ac2Var.d.getLineLeft(0);
        }
        return ac2Var;
    }

    public final void A() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.A():void");
    }

    public final void A0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = ho5.z().t(tc4.C(document));
        if (t != null) {
            z0(t[0], t[1]);
        } else {
            z0(this.Q5.H0, document.size);
        }
    }

    public void A1(float r16, android.graphics.Canvas r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.A1(float, android.graphics.Canvas, boolean):void");
    }

    public boolean A2() {
        if (((isPressed() && this.D6) || ((!this.D6 && this.w6) || this.x6)) && !M3() && !n2()) {
            y57 y57Var = this.Q5;
            if (y57Var == null || !y57Var.t1) {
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
    public final void B(boolean z) {
        boolean z2;
        byte b = this.M1;
        if (b != 3 && b != 5) {
            z2 = false;
        } else {
            z2 = true;
        }
        R3(true, z2, false);
    }

    public final void B0(int i) {
        int i2;
        int v0;
        int i3;
        int i4;
        int i5;
        if (this.Q5.F4()) {
            if (this.Q5.O3()) {
                i5 = pqb.Ob;
            } else {
                i5 = pqb.Bd;
            }
            v0 = pqb.v0(i5, this.dc);
        } else {
            if (i == 0) {
                if (this.E5) {
                    if (this.Q5.O3()) {
                        i3 = pqb.Ib;
                    } else {
                        i3 = pqb.od;
                    }
                    v0 = pqb.v0(i3, this.dc);
                } else {
                    id9 id9Var = this.o8;
                    if (id9Var != null) {
                        v0 = id9Var.h();
                    } else {
                        id9 id9Var2 = this.q8;
                        if (id9Var2 != null) {
                            v0 = id9Var2.h();
                        }
                    }
                }
            }
            if (this.Q5.O3()) {
                i2 = pqb.Ob;
            } else {
                i2 = pqb.Bd;
            }
            v0 = pqb.v0(i2, this.dc);
        }
        Drawable[] drawableArr = this.J2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            wb2 wb2Var = new wb2(this, i);
            cc2[] cc2VarArr = this.K2;
            cc2VarArr[i] = wb2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.Q5.O3()) {
                i4 = pqb.Ob;
            } else {
                i4 = pqb.Bd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{pqb.v0(i4, this.dc) & 436207615}), null, cc2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            pqb.F1(drawable, v0 & 436207615, true);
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
        lc2 lc2Var;
        int i7;
        float f6;
        boolean z4;
        float f7;
        boolean z5;
        int i8;
        ec2 ec2Var;
        String str;
        float f8;
        float M2;
        lc2 lc2Var2;
        boolean z6;
        float f9;
        int i9;
        lc2 lc2Var3;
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
        lc2 lc2Var4;
        float f14;
        float f15;
        boolean z15;
        int i13;
        boolean z16;
        y57 y57Var;
        TextPaint textPaint;
        int i14;
        int i15;
        ec2 ec2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!ec2Var2.S9 || ec2Var2.N) && ec2Var2.I3()) || staticLayout == null) {
            return;
        }
        y57 y57Var2 = ec2Var2.Q5;
        if ((!y57Var2.Z || ec2Var2.M == null) && (i = y57Var2.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = pqb.T2;
                if (ec2Var2.v2()) {
                    i14 = ec2Var2.Q5.O3() ? pqb.jc : pqb.ee;
                } else {
                    i14 = pqb.Zc;
                }
                int v0 = pqb.v0(i14, ec2Var2.dc);
                boolean A2 = ec2Var2.A2();
                y57 y57Var3 = ec2Var2.Q5;
                if (A2) {
                    i15 = y57Var3.O3() ? pqb.ec : pqb.fe;
                } else {
                    i15 = y57Var3.O3() ? pqb.jc : pqb.ee;
                }
                textPaint2.setColor(en2.f(ec2Var2.getVideoTranscriptionProgress(), v0, pqb.v0(i15, ec2Var2.dc)));
            } else {
                boolean I3 = ec2Var2.I3();
                y57 y57Var4 = ec2Var2.Q5;
                if (I3) {
                    if (y57Var4.O5()) {
                        pqb.T2.setColor(pqb.v0(pqb.Zc, ec2Var2.dc));
                    } else {
                        pqb.T2.setColor(pqb.v0(pqb.be, ec2Var2.dc));
                    }
                } else if (y57Var4.O3()) {
                    pqb.T2.setColor(pqb.v0(z2 ? pqb.ec : pqb.jc, ec2Var2.dc));
                } else {
                    pqb.T2.setColor(pqb.v0(z2 ? pqb.fe : pqb.ee, ec2Var2.dc));
                }
            }
            if (ec2Var2.y2()) {
                pqb.T2.setColor(pqb.v0(z2 ? pqb.de : pqb.ce, ec2Var2.dc));
            }
            float f16 = ec2Var2.getTransitionParams().K1 ? ec2Var2.getTransitionParams().L1 * f : f;
            if (f16 != 1.0f) {
                pqb.T2.setAlpha((int) (textPaint.getAlpha() * f16));
            }
            canvas2.save();
            if (ec2Var2.K && !ec2Var2.I3() && !ec2Var2.y2()) {
                canvas2.translate(0.0f, gl.M(2.0f));
            }
            float f17 = ec2Var2.e7;
            lc2 lc2Var5 = ec2Var2.vb;
            if (lc2Var5.x0) {
                f17 += lc2Var5.j0;
            }
            t57 t57Var = ec2Var2.L;
            if (t57Var == null || !t57Var.m.j) {
                f4 = f2;
            } else {
                f17 -= ec2Var2.getTranslationY();
                f4 = f2 + ec2Var2.L.m.g;
            }
            float f18 = f17;
            float f19 = f4;
            if (ec2Var2.K && ec2Var2.I3()) {
                f18 += gl.M(1.0f);
            }
            float f20 = f18;
            if (lc2Var5.x0) {
                float f21 = ec2Var2.xd;
                f4 += f21;
                f19 += f21;
            }
            float f22 = f4;
            boolean N5 = ec2Var2.Q5.N5();
            f79 f79Var = ec2Var2.O;
            if (N5) {
                f79Var.getClass();
            }
            if (lc2Var5.U0) {
                f19 = uv6.B(1.0f, lc2Var5.L1, lc2Var5.Z0, f19);
            }
            float f23 = f19;
            boolean I32 = ec2Var2.I3();
            RectF rectF2 = ec2Var2.c4;
            ml mlVar = ec2Var2.U0;
            if (I32) {
                if (ec2Var2.x7) {
                    i10 = ec2Var2.v2() ? ec2Var2.getCommentButtonHeight() : gl.M(41.3f);
                } else {
                    i10 = 0;
                }
                int i16 = -i10;
                if (ec2Var2.Q5.O5()) {
                    c22 = ec2Var2.c2("paintChatActionBackground");
                } else {
                    c22 = ec2Var2.c2("paintChatTimeBackground");
                }
                int alpha = c22.getAlpha();
                float f24 = f16;
                pqb.T2.setAlpha((int) (ec2Var2.k4 * 255.0f * f24));
                y57 y57Var5 = ec2Var2.Q5;
                if (y57Var5 == null || y57Var5.D != 4) {
                    f11 = f20;
                    f12 = f24;
                } else {
                    float f25 = mlVar.G() ? 1.0f : mlVar.i1;
                    if (!mlVar.E()) {
                        f25 = 0.0f;
                    }
                    f11 = f20;
                    f12 = gl.S1(0.35f, 1.0f, f25);
                }
                y57 y57Var6 = ec2Var2.Q5;
                if (y57Var6 != null && y57Var6.B0) {
                    tl tlVar = ec2Var2.m0;
                    f12 *= tlVar == null ? 0.0f : tlVar.e();
                }
                c22.setAlpha((int) mqb.C(alpha, ec2Var2.k4, f12, 0.6f));
                if (ec2Var2.g4()) {
                    int M4 = gl.M(8.0f);
                    int i17 = kha.U0;
                    if (i17 > 2) {
                        i17 -= 2;
                    }
                    M3 = Math.min(M4, gl.M(i17));
                    z13 = kha.U0 >= 10;
                    i2 = 2;
                } else {
                    byte b = ec2Var2.M1;
                    if (b != 7 && b != 6 && ec2Var2.Q5.D != 19) {
                        int[] iArr = mlVar.X0;
                        i2 = 2;
                        M3 = Math.min(gl.M(8.0f), Math.max(iArr[2], iArr[3]));
                        z13 = kha.U0 >= 10;
                    } else {
                        i2 = 2;
                        int M5 = gl.M(4.0f);
                        y57 y57Var7 = ec2Var2.Q5;
                        M3 = M5 + ((y57Var7 == null || !y57Var7.M2()) ? 0 : gl.M(8.0f));
                        z13 = false;
                    }
                }
                y57 y57Var8 = ec2Var2.Q5;
                float M6 = f22 + ((y57Var8 == null || !y57Var8.M2()) ? 0 : gl.M(-6.0f));
                if (ec2Var2.j0 != 0) {
                    M6 -= gl.M(18.0f);
                }
                float M7 = M6 - gl.M(z13 ? 6.0f : 4.0f);
                y57 y57Var9 = ec2Var2.Q5;
                float M8 = (y57Var9 == null || !y57Var9.M2()) ? 0.0f : gl.M(2.0f);
                float f26 = f12;
                float f27 = M6;
                if (ec2Var2.M1 != 7 || ((y57Var = ec2Var2.Q5) != null && y57Var.f4())) {
                    photoBottom = ec2Var2.getPhotoBottom() + ec2Var2.w0;
                } else {
                    photoBottom = f11 - ((1.0f - ec2Var2.getVideoTranscriptionProgress()) * (f79Var.i(lc2Var5.L1) + gl.M(ec2Var2.K ? 4.0f : 5.0f)));
                }
                float f28 = photoBottom;
                float M9 = f28 - gl.M(23.0f);
                float max = Math.max(gl.M(17.0f), pqb.T2.getTextSize() + gl.M(5.0f));
                float f29 = M7 - M8;
                float f30 = M8 + M7 + f3;
                int i18 = z13 ? 12 : 8;
                if (ec2Var2.Q5.O3()) {
                    i11 = i18;
                    i12 = (ec2Var2.Q5.D == 19 ? 4 : 0) + 20;
                } else {
                    i11 = i18;
                    i12 = 0;
                }
                rectF2.set(f29, M9, f30 + gl.M(i11 + i12), M9 + max);
                fe5 fe5Var = ec2Var2.X5;
                if (fe5Var != null) {
                    fe5Var.c(canvas2, rectF2, M3);
                } else if (!y57.a4(ec2Var2.Q5.k)) {
                    if (ec2Var2.Q5.t2() && ec2Var2.Q5.D != 5) {
                        ec2Var2.B4.rewind();
                        float f31 = M3;
                        ec2Var2.B4.addRoundRect(rectF2, f31, f31, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(ec2Var2.B4);
                        ImageReceiver imageReceiver = ec2Var2.Q5.l5() ? mlVar : ec2Var2.V0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.h(canvas2, null);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint c23 = ec2Var2.c2("paintChatTimeBackground");
                        int alpha3 = c23.getAlpha();
                        c23.setAlpha((int) (alpha3 * ec2Var2.l4 * 0.4f));
                        canvas2.drawRoundRect(rectF2, f31, f31, c23);
                        c23.setAlpha(alpha3);
                    } else {
                        ec2Var2.C();
                        float f32 = M3;
                        canvas2.drawRoundRect(rectF2, f32, f32, c22);
                        if (c22 == ec2Var2.c2("paintChatActionBackground") && ec2Var2.i2()) {
                            int alpha4 = pqb.h2.getAlpha();
                            pqb.h2.setAlpha((int) (alpha4 * ec2Var2.k4 * f26));
                            canvas2.drawRoundRect(rectF2, f32, f32, pqb.h2);
                            pqb.h2.setAlpha(alpha4);
                        }
                    }
                }
                c22.setAlpha(alpha);
                float f33 = -staticLayout.getLineLeft(0);
                y57 y57Var10 = ec2Var2.Q5;
                float M10 = f33 + ((y57Var10 == null || !y57Var10.M2()) ? 0 : gl.M(-6.0f));
                if (ec2Var2.Q5.N5()) {
                    f79Var.getClass();
                }
                if ((!fd2.T(ec2Var2.xa) || ec2Var2.xa.megagroup) && (ec2Var2.Q5.k.flags & 1024) == 0 && ec2Var2.ta == null && !ec2Var2.q6) {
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
                    float lineWidth = (ec2Var2.N9 - staticLayout.getLineWidth(0)) + M10;
                    f79Var.getClass();
                    int b2 = lc2Var5.b();
                    int i19 = lc2Var5.b2;
                    if (i19 >= 0 && i19 != b2 && !ec2Var2.Gb) {
                        ec2Var2.C0(i19, b2, z);
                    }
                    boolean z17 = ec2Var2.Gb;
                    if (z17) {
                        b2 = ec2Var2.Db;
                    }
                    boolean z18 = (b2 & 4) != 0;
                    boolean z19 = (b2 & 8) != 0;
                    if (z17) {
                        int i20 = ec2Var2.Eb;
                        if ((i20 & 4) != 0) {
                            i13 = i20;
                            z16 = true;
                        } else {
                            i13 = i20;
                            z16 = false;
                        }
                        boolean z20 = (i13 & 8) != 0;
                        float f34 = i16;
                        lc2Var4 = lc2Var5;
                        f14 = lineWidth;
                        rectF = rectF2;
                        float f35 = f11;
                        c = 6;
                        c3 = 4;
                        z14 = false;
                        i5 = i16;
                        c2 = 7;
                        ec2Var2.T0(canvas2, z16, z20, f35, f24, f34, f27, 1.0f - ec2Var2.Fb, z2);
                        boolean z21 = z16;
                        boolean z22 = z20;
                        boolean z23 = z18;
                        boolean z24 = z19;
                        ec2Var2.T0(canvas, z23, z24, f35, f24, f34, f27, ec2Var2.Fb, z2);
                        f20 = f35;
                        f15 = f27;
                        z15 = z23;
                        f16 = f24;
                        if (!ec2Var2.Q5.O3()) {
                            if (!z21 && !z22) {
                                ec2Var2.D1(canvas, f16, f34, f15, 1.0f - ec2Var2.Fb, z2);
                            }
                            if (!z15 && !z24) {
                                ec2Var2.D1(canvas, f16, f34, f15, ec2Var2.Fb, z2);
                            }
                        }
                    } else {
                        lc2Var4 = lc2Var5;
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
                        if (!ec2Var2.Q5.O3() && !z25 && !z26) {
                            ec2Var2.D1(canvas, f24, i5, f27, 1.0f, z2);
                        }
                        ec2Var2 = this;
                        ec2Var2.T0(canvas, z25, z26, f36, f24, i5, f27, 1.0f, z2);
                        f20 = f36;
                        f15 = f27;
                        z15 = z25;
                        f16 = f24;
                    }
                    if (ec2Var2.Q5.O3()) {
                        canvas2 = canvas;
                        ec2Var2.D1(canvas2, f16, i5, f15, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    lc2Var5 = lc2Var4;
                    lc2Var5.b2 = lc2Var4.b();
                    if (z15 && z && ec2Var2.getParent() != null) {
                        ((View) ec2Var2.getParent()).invalidate();
                    }
                    f13 = f14;
                }
                canvas2.save();
                float f37 = f23 + f13;
                ec2Var2.K9 = f37;
                float M11 = (f28 - gl.M(7.3f)) - staticLayout.getHeight();
                ec2Var2.L9 = M11;
                canvas2.translate(f37, M11);
                zra.g(canvas2, staticLayout);
                canvas2.restore();
                pqb.T2.setAlpha(255);
                z3 = z13;
                i8 = z14;
            } else {
                rectF = rectF2;
                i2 = 2;
                c = 6;
                c2 = 7;
                c3 = 4;
                if (ec2Var2.Q5.q4()) {
                    i4 = -gl.M(48.0f);
                    if (ec2Var2.c7) {
                        i4 -= gl.M(4.0f);
                    }
                } else {
                    if (ec2Var2.x7) {
                        i3 = ec2Var2.v2() ? ec2Var2.getCommentButtonHeight() : gl.M(43.0f);
                    } else {
                        i3 = 0;
                    }
                    i4 = -i3;
                }
                i5 = i4;
                if (ec2Var2.y2()) {
                    M = ec2Var2.getCompactNameTimeY();
                } else {
                    M = ((f20 - gl.M((ec2Var2.G || ec2Var2.F) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i5;
                }
                float f38 = -staticLayout.getLineLeft(0);
                if (ec2Var2.Q5.N5()) {
                    f79Var.getClass();
                }
                if ((!fd2.T(ec2Var2.xa) || ec2Var2.xa.megagroup) && (ec2Var2.Q5.k.flags & 1024) == 0 && ec2Var2.ta == null && !lc2Var5.G && !ec2Var2.q6 && !lc2Var5.C) {
                    i6 = 0;
                    f5 = M;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f38;
                    f79Var.getClass();
                    int b3 = lc2Var5.b();
                    int i21 = lc2Var5.b2;
                    if (i21 >= 0 && i21 != b3 && !ec2Var2.Gb) {
                        ec2Var2.C0(i21, b3, z);
                    }
                    boolean z27 = ec2Var2.Gb;
                    if (z27) {
                        b3 = ec2Var2.Db;
                    }
                    boolean z28 = (b3 & 4) != 0;
                    boolean z29 = (b3 & 8) != 0;
                    if (z27) {
                        int i22 = ec2Var2.Eb;
                        boolean z30 = (i22 & 4) != 0;
                        if ((i22 & 8) != 0) {
                            f7 = M;
                            z5 = true;
                        } else {
                            f7 = M;
                            z5 = false;
                        }
                        float f39 = i5;
                        lc2Var = lc2Var5;
                        i7 = 0;
                        f5 = f7;
                        float f40 = f16;
                        boolean z31 = z30;
                        ec2Var2.T0(canvas2, z31, z5, f20, f40, f39, f22, 1.0f - ec2Var2.Fb, z2);
                        boolean z32 = z5;
                        boolean z33 = z28;
                        boolean z34 = z29;
                        ec2Var2.T0(canvas, z33, z34, f20, f40, f39, f22, ec2Var2.Fb, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z33;
                        f16 = f40;
                        if (!ec2Var2.Q5.O3()) {
                            if (!z31 && !z32) {
                                ec2Var2.D1(canvas, f16, f39, f6, 1.0f - ec2Var2.Fb, z2);
                            }
                            if (!z4 && !z34) {
                                ec2Var2.D1(canvas, f16, f39, f6, ec2Var2.Fb, z2);
                            }
                        }
                    } else {
                        lc2Var = lc2Var5;
                        i7 = 0;
                        boolean z35 = z28;
                        boolean z36 = z29;
                        f5 = M;
                        if (!ec2Var2.Q5.O3() && !z35 && !z36) {
                            ec2Var2.D1(canvas, f16, i5, f22, 1.0f, z2);
                        }
                        ec2Var2 = this;
                        float f41 = f16;
                        ec2Var2.T0(canvas, z35, z36, f20, f41, i5, f22, 1.0f, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z35;
                        f16 = f41;
                    }
                    if (ec2Var2.Q5.O3()) {
                        canvas2 = canvas;
                        ec2Var2.D1(canvas2, f16, i5, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    lc2Var5 = lc2Var;
                    lc2Var5.b2 = lc2Var.b();
                    if (z4 && z && ec2Var2.getParent() != null) {
                        ((View) ec2Var2.getParent()).invalidate();
                    }
                    f38 = lineWidth2;
                    i6 = i7;
                }
                canvas2.save();
                if (lc2Var5.U0 && lc2Var5.L1 != 1.0f) {
                    if (lc2Var5.V0 != null) {
                        canvas2.translate(f23 + f38, f5);
                        int alpha5 = pqb.T2.getAlpha();
                        pqb.T2.setAlpha((int) (alpha5 * lc2Var5.L1));
                        lc2Var5.V0.draw(canvas2);
                        pqb.T2.setAlpha(alpha5);
                        zra.g(canvas2, lc2Var5.W0);
                    } else {
                        int alpha6 = pqb.T2.getAlpha();
                        canvas2.save();
                        canvas2.translate(lc2Var5.h1 + f38, f5);
                        float f42 = alpha6;
                        pqb.T2.setAlpha((int) ((1.0f - lc2Var5.L1) * f42));
                        zra.g(canvas2, lc2Var5.W0);
                        canvas2.restore();
                        canvas2.translate(f23 + f38, f5);
                        pqb.T2.setAlpha((int) (f42 * lc2Var5.L1));
                        zra.g(canvas2, staticLayout);
                        pqb.T2.setAlpha(alpha6);
                    }
                } else {
                    float f43 = f23 + f38;
                    ec2Var2.K9 = f43;
                    ec2Var2.L9 = f5;
                    canvas2.translate(f43, f5);
                    zra.g(canvas2, staticLayout);
                }
                canvas2.restore();
                z3 = i6 == 1 ? 1 : 0;
                i8 = i6;
            }
            int i23 = i5;
            if (ec2Var2.Q5.O3()) {
                int b4 = lc2Var5.b();
                int i24 = lc2Var5.b2;
                if (i24 >= 0 && i24 != b4 && !ec2Var2.Gb) {
                    ec2Var2.C0(i24, b4, z);
                }
                if (ec2Var2.Gb) {
                    b4 = ec2Var2.Db;
                }
                int i25 = (b4 & 1) != 0 ? true : i8;
                int i26 = (b4 & 2) != 0 ? true : i8;
                if ((b4 & 4) != 0) {
                    lc2Var2 = lc2Var5;
                    z6 = true;
                } else {
                    lc2Var2 = lc2Var5;
                    z6 = i8;
                }
                boolean z37 = (b4 & 8) != 0 ? true : i8;
                if (ec2Var2.Vc != 0.0f) {
                    canvas2.save();
                    f9 = 0.0f;
                    canvas2.translate(0.0f, ec2Var2.Vc);
                    i9 = 1;
                } else {
                    f9 = 0.0f;
                    i9 = i8;
                }
                if (ec2Var2.Gb) {
                    int i27 = ec2Var2.Eb;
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
                        lc2Var3 = lc2Var2;
                        f8 = f9;
                        z6 = z9;
                        str = "paintChatTimeBackground";
                        ec2Var2.z1(canvas2, i25, z7, z6, z11, f10, z3, i23, f20, ec2Var2.Fb, true, z2);
                    } else {
                        lc2Var3 = lc2Var2;
                        f8 = f9;
                        boolean z39 = z7;
                        boolean z40 = i25;
                        str = "paintChatTimeBackground";
                        float f44 = i23;
                        ec2Var2.z1(canvas, z8, z38, z10, z12, f10, z3, f44, f20, 1.0f - ec2Var2.Fb, false, z2);
                        z6 = z9;
                        ec2Var2.z1(canvas, z40, z39, z6, z11, f10, z3, f44, f20, ec2Var2.Fb, false, z2);
                    }
                    ec2Var = this;
                    canvas2 = canvas;
                } else {
                    lc2Var3 = lc2Var2;
                    f8 = f9;
                    str = "paintChatTimeBackground";
                    canvas2 = canvas;
                    z1(canvas2, i25, i26, z6, z37, f16, z3, i23, f20, 1.0f, false, z2);
                    ec2Var = this;
                }
                if (i9 != 0) {
                    canvas2.restore();
                }
                lc2Var3.b2 = lc2Var3.b();
                if (z && z6 && ec2Var.getParent() != null) {
                    ((View) ec2Var.getParent()).invalidate();
                }
            } else {
                ec2Var = ec2Var2;
                str = "paintChatTimeBackground";
                f8 = 0.0f;
            }
            canvas2.restore();
            if (ec2Var.ka != null) {
                if (ec2Var.ia == f8 || ec2Var.ja == f8) {
                    ec2Var.F();
                }
                ec2Var.oa.rewind();
                RectF rectF3 = gl.P;
                rectF3.set(mlVar.L0, mlVar.M0, mlVar.w(), mlVar.x());
                int[] iArr2 = mlVar.X0;
                float f45 = iArr2[i8];
                float[] fArr = ec2Var.pa;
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
                Path path = ec2Var.oa;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF3, fArr, direction);
                canvas2.save();
                canvas2.clipPath(ec2Var.oa);
                ec2Var.oa.rewind();
                rectF3.set(ec2Var.ia - gl.M(12.0f), ec2Var.ja - gl.M(8.0f), ec2Var.ia + pqb.L3.getIntrinsicWidth() + gl.M(14.0f) + ec2Var.ka.getWidth() + gl.M(12.0f), ec2Var.ja + ec2Var.ka.getHeight() + gl.M(8.0f));
                ec2Var.oa.addRoundRect(rectF3, gl.M(32.0f), gl.M(32.0f), direction);
                canvas2.clipPath(ec2Var.oa, Region.Op.DIFFERENCE);
                if (ec2Var.da == null) {
                    zra zraVar = ec2Var.na;
                    if (zraVar == null) {
                        zraVar = new zra();
                        ec2Var.na = zraVar;
                    }
                    zraVar.i(en2.o(-1, 82));
                    ec2Var.na.setBounds((int) mlVar.L0, (int) mlVar.M0, (int) mlVar.w(), (int) mlVar.x());
                    ec2Var.na.draw(canvas2);
                }
                ec2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, ec2Var.getWidth(), ec2Var.getHeight(), (int) (ec2Var.ha * 255.0f), 31);
                int alpha7 = pqb.i2.getAlpha();
                pqb.i2.setAlpha((int) (alpha7 * 0.7f));
                canvas.drawRoundRect(rectF3, gl.M(32.0f), gl.M(32.0f), pqb.i2);
                pqb.i2.setAlpha(alpha7);
                canvas.translate(ec2Var.ia + gl.M(4.0f), ec2Var.ja);
                Drawable drawable = pqb.L3;
                int i28 = i8;
                drawable.setBounds(i28, i28, drawable.getIntrinsicWidth(), pqb.L3.getIntrinsicHeight());
                pqb.L3.draw(canvas);
                canvas.translate(pqb.L3.getIntrinsicWidth() + gl.M(6.0f), f8);
                zra.g(canvas, ec2Var.ka);
                canvas.restore();
                if (ec2Var.q2 != null && mlVar.R0 && ec2Var.A2 == 0) {
                    int i29 = kha.U0;
                    int i30 = i2;
                    if (i29 > i30) {
                        M2 = gl.M(i29 - i30);
                        z3 = kha.U0 < 10 ? i28 : true;
                    } else {
                        M2 = gl.M(i29);
                    }
                    int M12 = (int) (mlVar.L0 + gl.M(9.0f));
                    int M13 = (int) (mlVar.M0 + gl.M(6.0f));
                    RectF rectF4 = rectF;
                    rectF4.set(M12 - gl.M(4.0f), M13 - gl.M(1.5f), gl.M(z3 ? 2.0f : f8) + gl.M(4.0f) + ec2Var.Z1 + M12, gl.M(1.5f) + ec2Var.q2.getHeight() + M13);
                    canvas.drawRoundRect(rectF4, M2, M2, ec2Var.c2(str));
                    canvas.save();
                    if (!z3) {
                        i30 = i28;
                    }
                    canvas.translate(M12 + i30, M13);
                    zra.g(canvas, ec2Var.q2);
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
        y47 y47Var;
        this.L0 = i;
        this.M0 = i2;
        this.pb = i2;
        if ((this.Q5 != null && i2() && this.Q5.O5()) || ((y47Var = this.L6) != null && y47Var.a != null)) {
            invalidate();
        }
    }

    public final void C() {
        D(getX(), this.ob, getMeasuredWidth(), this.pb);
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
        this.Hb.setInterpolator(t43.f);
        this.Eb = i;
        this.Db = i2;
        this.Hb.addUpdateListener(new d20((byte) 2, this, z));
        this.Hb.addListener(new y7((byte) 18, this, z));
        this.Gb = true;
        this.Hb.start();
    }

    public final void C1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.C1(android.graphics.Canvas, int):void");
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
        ml mlVar = this.U0;
        float f4 = f - mlVar.M0;
        float measuredHeight = f2 - (getMeasuredHeight() - mlVar.x());
        float f5 = mlVar.O0;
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
        mlVar.B1 = z2;
    }

    public final void D(float f, float f2, int i, int i2) {
        kqb kqbVar = this.dc;
        int i3 = this.W;
        if (kqbVar != null) {
            kqbVar.b(f, f2 + i3 + this.g0 + this.i0, i, i2);
        } else {
            pqb.q(f, f2 + i3 + this.g0 + this.i0, i, i2);
        }
    }

    public final void D0() {
        y57 y57Var;
        yb2 yb2Var;
        TLRPC.WebPage webPage;
        TLRPC.User user;
        TLRPC.MessageMedia messageMedia;
        if (this.Q5.t2() && !this.Q5.l5()) {
            y57 y57Var2 = this.Q5;
            if (!y57Var2.O0) {
                if (this.fb != null && y57Var2.o4()) {
                    this.fb.U0(this);
                    return;
                } else {
                    L3(this.h1, this.i1);
                    return;
                }
            }
        }
        y57 y57Var3 = this.Q5;
        int i = y57Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = y57Var3.k;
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
        } else if (i != 1 && !y57Var3.M2()) {
            y57 y57Var4 = this.Q5;
            int i3 = y57Var4.D;
            if (i3 == 12) {
                long j = y57.n1(y57Var4.k).user_id;
                if (j != 0) {
                    user = ce7.s1(this.a6).X1(Long.valueOf(j));
                } else {
                    user = null;
                }
                this.fb.W(this, user, this.h1, this.i1);
            } else if (i3 == 5) {
                if (this.O3 != -1) {
                    E0(false);
                } else if (MediaController.z().H(this.Q5) && !MediaController.z().G()) {
                    MediaController.z().V(this.Q5, true);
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
            } else if (this.M1 != 4 && !y57Var4.D2(true)) {
                y57 y57Var5 = this.Q5;
                int i5 = y57Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.M1;
                    if (b == 1) {
                        if (this.O3 == -1) {
                            this.fb.q0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (y57Var5.a1 != null) {
                        yb2 yb2Var2 = this.fb;
                        if (yb2Var2 != null) {
                            yb2Var2.q0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.O3 == -1 && (webPage = y57.n1(y57Var5.k).webpage) != null) {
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
                    } else if (Build.VERSION.SDK_INT >= 26 && (yb2Var = this.fb) != null) {
                        if (i5 == 16) {
                            yb2Var.v(this, 0.0f, 0.0f);
                            return;
                        } else {
                            yb2Var.a2(this, this.S3, this.T3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.fb.q0(this, this.h1, this.i1, false);
            } else if (this.O3 != -1 && (!this.z1 || (!this.H5 && (((y57Var = this.Q5) == null || !y57Var.D2(true)) && (!kha.x0 || !this.C1))))) {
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
        float s;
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
        int alpha = pqb.T2.getAlpha();
        float d2 = d2(f2);
        StaticLayout staticLayout = this.ta;
        lc2 lc2Var = this.vb;
        float f13 = 0.0f;
        if (staticLayout == null && !lc2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = lc2Var.i1;
            if (z8) {
                f5 = this.P9;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = lc2Var.G;
            d = 1.0d;
            if (z9 && lc2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && lc2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && lc2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.Lb || !lc2Var.m1) && z8 && !z3) {
                float f15 = lc2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = lc2Var.L1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            t57 t57Var = this.L;
            if (t57Var != null) {
                s57 s57Var = t57Var.m;
                if (s57Var.j) {
                    f14 += s57Var.g;
                }
            }
            if (lc2Var.x0) {
                f14 += this.xd;
            }
            boolean I3 = I3();
            y57 y57Var = this.Q5;
            if (I3) {
                if (y57Var.O5()) {
                    b2 = b2("drawableMsgStickerReplies");
                } else {
                    b2 = pqb.b4;
                }
            } else if (!y57Var.O3()) {
                if (z) {
                    b2 = pqb.R3;
                } else {
                    b2 = pqb.Q3;
                }
            } else {
                b2 = b2("drawableMsgOutReplies");
            }
            float s2 = jf0.s(b2, f14, d2, pqb.T2.getTextSize());
            if (z3) {
                f7 = lc2Var.L1 * f12;
            } else if (z4) {
                f7 = (1.0f - lc2Var.L1) * f12;
            } else {
                f7 = f12;
            }
            b2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, me4.e(gl.M(3.0f) + s2, this.ua, 2.0f, f14), b2.getBounds().centerY());
            }
            b2.draw(canvas);
            b2.setAlpha(255);
            if (lc2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = s2;
                    pqb.T2.setAlpha((int) ((1.0d - lc2Var.L1) * alpha));
                    canvas.translate(f14 + f8 + gl.M(3.0f), d2);
                    lc2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = s2;
                }
                pqb.T2.setAlpha((int) (alpha * f7));
            } else {
                f8 = s2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + gl.M(3.0f), d2);
            StaticLayout staticLayout2 = this.ta;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = lc2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.ta != null) {
                f13 = f8 + this.ua + gl.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (lc2Var.G) {
                pqb.T2.setAlpha(alpha);
            }
            lc2Var.K = f14;
        }
        if (this.qa != null) {
            boolean z10 = lc2Var.i1;
            if (z10) {
                f10 = this.P9;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.Lb || !lc2Var.m1) && z10) {
                float f18 = lc2Var.L;
                float f19 = lc2Var.L1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            t57 t57Var2 = this.L;
            if (t57Var2 != null) {
                s57 s57Var2 = t57Var2.m;
                if (s57Var2.j) {
                    f17 += s57Var2.g;
                }
            }
            if (lc2Var.x0) {
                f17 += this.xd;
            }
            boolean I32 = I3();
            y57 y57Var2 = this.Q5;
            if (I32) {
                if (y57Var2.O5()) {
                    b23 = b2("drawableMsgStickerViews");
                } else {
                    b23 = pqb.a4;
                }
            } else if (!y57Var2.O3()) {
                if (z) {
                    b23 = pqb.N3;
                } else {
                    b23 = pqb.M3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                b23 = b2(str2);
            }
            float s3 = jf0.s(b23, f17, gl.M(1.5f) + d2, pqb.T2.getTextSize() - gl.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((gl.M(3.0f) + b23.getIntrinsicWidth()) + this.ra) / 2.0f) + f17, b23.getBounds().centerY());
            }
            b23.setAlpha((int) (f12 * 255.0f));
            b23.draw(canvas);
            b23.setAlpha(255);
            if (lc2Var.e2 != null) {
                canvas.save();
                pqb.T2.setAlpha((int) ((d - lc2Var.L1) * alpha));
                canvas.translate(f17 + s3 + gl.M(3.0f), d2);
                zra.g(canvas, lc2Var.e2);
                canvas.restore();
                pqb.T2.setAlpha((int) (alpha * lc2Var.L1));
            }
            canvas.save();
            canvas.translate(f17 + s3 + gl.M(3.0f), d2);
            zra.g(canvas, this.qa);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.ra + s3 + gl.M(f6) + f13;
            if (lc2Var.e2 != null) {
                pqb.T2.setAlpha(alpha);
            }
            lc2Var.M = f17;
        }
        boolean z11 = this.q6;
        if (!z11 && !lc2Var.C) {
            return;
        }
        boolean z12 = lc2Var.i1;
        if (z12) {
            f9 = this.P9;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = lc2Var.C;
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
            float f21 = lc2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f22 = lc2Var.L1;
                f20 = (f20 * f22) + ((1.0f - f22) * f21);
            }
        }
        t57 t57Var3 = this.L;
        if (t57Var3 != null) {
            s57 s57Var3 = t57Var3.m;
            if (s57Var3.j) {
                f20 += s57Var3.g;
            }
        }
        if (lc2Var.x0) {
            f20 += this.xd;
        }
        boolean I33 = I3();
        y57 y57Var3 = this.Q5;
        if (I33) {
            if (y57Var3.O5()) {
                b22 = b2("drawableMsgStickerPinned");
            } else {
                b22 = pqb.Z3;
            }
        } else if (!y57Var3.O3()) {
            if (z) {
                b22 = pqb.V3;
            } else {
                b22 = pqb.U3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            b22 = b2(str);
        }
        if (lc2Var.C) {
            boolean z14 = this.q6;
            float f23 = lc2Var.L1;
            float f24 = f12 * 255.0f;
            if (z14) {
                b22.setAlpha((int) (f24 * f23));
                s = jf0.s(b22, f20, d2, pqb.T2.getTextSize() + gl.M(1.0f));
            } else {
                b22.setAlpha((int) ((1.0f - f23) * f24));
                s = jf0.s(b22, f20, d2, pqb.T2.getTextSize() + gl.M(1.0f));
            }
        } else {
            b22.setAlpha((int) (f12 * 255.0f));
            s = jf0.s(b22, f20, d2, pqb.T2.getTextSize() + gl.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (s / 2.0f) + f20, b22.getBounds().centerY());
        }
        b22.draw(canvas);
        b22.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        lc2Var.D = f20;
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
        pn9 pn9Var;
        lc2 lc2Var;
        v57 v57Var;
        y57 y57Var;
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
        if ((!this.I5.isEmpty() || (this.w != null && (y57Var = this.Q5) != null && y57Var.D == 27)) && this.ob != f2) {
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
        y57 y57Var2 = this.Q5;
        if (y57Var2 != null && y57Var2.B2 != null) {
            int i11 = i - this.u0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.Q5.B2.size();
                lc2Var = this.vb;
                if (i12 >= size || ((v57) this.Q5.B2.get(i12)).p(this.Q5.B2, lc2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.Q5.B2.size()) {
                float p = ((v57) this.Q5.B2.get(i13)).p(this.Q5.B2, lc2Var);
                float j = v57Var.f + p + v57Var.j(lc2Var) + v57Var.h;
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
                        bm bmVar = (bm) this.Na.a.get(i17);
                        if (bmVar != null && bmVar.n) {
                            float y = (0.0f - getY()) - bmVar.r;
                            float y2 = (this.n - getY()) - bmVar.r;
                            Rect rect = bmVar.e;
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
        y57 y57Var3 = this.Q5;
        if (y57Var3 != null && (pn9Var = y57Var3.y2) != null) {
            ArrayList arrayList = pn9Var.g;
            int i18 = i - this.u0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                lm9 lm9Var = (lm9) arrayList.get(i21);
                if (lm9Var.R || lm9Var.S) {
                    float f4 = lm9Var.N;
                    float f5 = i18 + i2;
                    if (q2(f4, lm9Var.H() + f4, i18, f5)) {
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
                dc2 dc2Var = (dc2) arrayList2.get(i24);
                int i25 = dc2Var.b + this.hb;
                if (q2(i25, i25 + dc2Var.c, this.Dc, i10 + this.Fc)) {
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
            if (Math.abs(this.g9 - Math.max(Math.min(gl.M(4.0f) + (-this.Ec), this.e9 - gl.M(42.0f)), gl.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        f79 f79Var = this.O;
        int i26 = f79Var.c;
        boolean q2 = q2(i26, i26 + f79Var.m, this.Dc, i9 + this.Fc);
        if (this.V4 != q2) {
            this.V4 = q2;
            invalidate();
        }
    }

    public final void E(int i, int i2, int i3) {
        int k1;
        boolean z;
        int i4;
        boolean z2;
        pn9 pn9Var;
        boolean z3;
        if (this.Q5.q4()) {
            this.b7 = gl.M(31.0f) + i3;
        } else if (g4()) {
            this.b7 = gl.M(31.0f) + i3;
        } else {
            f79 f79Var = this.O;
            if (!f79Var.p) {
                k1 = f79Var.r;
            } else {
                k1 = this.Q5.k1();
            }
            boolean z4 = false;
            if (!f79Var.p) {
                if (i - k1 >= i2 && !this.Q5.w2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.U1) {
                    this.v0 = gl.M(14.0f) + this.v0;
                }
            } else if ((this.v1 || ((!this.R1 || this.Q5.q4()) && !h2() && !this.S1 && !this.T1 && !this.U1)) && i - k1 >= i2 && !this.Q5.w2) {
                z = false;
            } else {
                z = true;
            }
            if (this.Q5.F4()) {
                z = true;
            }
            if (f79Var.p && (pn9Var = this.Q5.y2) != null) {
                ArrayList arrayList = pn9Var.h;
                ArrayList arrayList2 = pn9Var.g;
                if (!arrayList2.isEmpty() && !pn9Var.d && !pn9Var.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((im9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((lm9) b00.g(1, arrayList2)).u();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            y57 y57Var = this.Q5;
            if ((y57Var.F2 && f79Var.p) || ((y57Var.J2 && f79Var.p) || y57Var.v3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (f79Var.p && R2() && !TextUtils.isEmpty(this.Q5.z) && !this.w1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!y2()) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.v0 = gl.M(i4) + this.v0;
                    this.c7 = true;
                }
                int M = gl.M(31.0f) + Math.max(i3, k1);
                this.b7 = M;
                boolean O3 = this.Q5.O3();
                int i6 = this.N9;
                if (O3) {
                    i6 += gl.M(17.0f);
                }
                this.b7 = uv6.e(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - k1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.b7 = gl.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.b7 = gl.M(31.0f) + Math.max(i3, k1 + i2);
                }
            }
            if (v2()) {
                this.b7 = gl.M(31.0f) + i;
            }
        }
    }

    public final void E0(boolean z) {
        float f;
        y57 y57Var;
        y57 y57Var2;
        TLRPC.PhotoSize photoSize;
        String str;
        int i;
        RadialProgress2 radialProgress2;
        int i2;
        y57 y57Var3;
        if (this.fb != null && this.Q5.o4() && this.Q5.t2() && !this.Q5.l5() && !this.Q5.O0) {
            this.fb.U0(this);
            return;
        }
        y57 y57Var4 = this.Q5;
        if (y57Var4 != null && !y57Var4.M2()) {
            this.Q5.P = true;
        }
        int i3 = this.O3;
        RadialProgress2 radialProgress22 = this.R0;
        int i4 = this.a6;
        ml mlVar = this.U0;
        RadialProgress2 radialProgress23 = this.Q0;
        if (i3 == 0 && (!this.z1 || z)) {
            byte b = this.M1;
            if (b != 3 && b != 5 && (b != 7 || (y57Var3 = this.Q5) == null || !y57Var3.S4() || !this.Q5.z0)) {
                if (z) {
                    radialProgress22.o(false, 0.0f);
                } else {
                    radialProgress23.o(false, 0.0f);
                }
                if (this.e4 != null && (mlVar.E() || this.f4 == null)) {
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
                if (y57.Q5(this.Q5.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                y57 y57Var5 = this.Q5;
                int i5 = y57Var5.D;
                if (i5 != 1 && i5 != 20) {
                    if (i5 == 8) {
                        tc4.H(i4).Y(this.N1, this.Q5, 2, 0);
                        if (this.Q5.H0 > 0) {
                            A0(this.N1);
                        }
                        radialProgress2 = radialProgress23;
                    } else if (this.Lb) {
                        if (y57Var5.k4()) {
                            tc4 H = tc4.H(i4);
                            TLRPC.Document F0 = this.Q5.F0();
                            y57 y57Var6 = this.Q5;
                            if (y57.Q5(y57Var6.k)) {
                                i2 = 2;
                            } else {
                                i2 = 1;
                            }
                            H.Y(F0, y57Var6, 2, i2);
                            radialProgress2 = radialProgress23;
                        } else {
                            y57 y57Var7 = this.Q5;
                            y57Var7.h0 = 2.0f;
                            TLRPC.Document F02 = y57Var7.F0();
                            mlVar.r = true;
                            String str2 = str;
                            radialProgress2 = radialProgress23;
                            mlVar.Z(io5.b(F02), null, io5.f(photoSize, F02), str2, null, F02.size, null, this.Q5, 0);
                        }
                        this.yb = true;
                        invalidate();
                    } else {
                        radialProgress2 = radialProgress23;
                        if (i5 == 9) {
                            tc4.H(i4).Y(this.N1, this.Q5, 2, 0);
                            if (this.Q5.H0 > 0) {
                                A0(this.N1);
                            }
                        } else {
                            byte b2 = this.M1;
                            if (b2 == 4) {
                                tc4.H(i4).Y(this.N1, this.Q5, 1, i);
                                y57 y57Var8 = this.Q5;
                                if (y57Var8.H0 > 0) {
                                    A0(y57Var8.F0());
                                }
                            } else if (i5 == 0 && b2 != 0) {
                                if (b2 == 2) {
                                    mlVar.r = true;
                                    mlVar.Z(io5.b(this.N1), null, io5.c(this.e4, this.N1), this.i4, null, this.N1.size, null, this.Q5, i);
                                    y57 y57Var9 = this.Q5;
                                    y57Var9.h0 = 2.0f;
                                    if (y57Var9.H0 > 0) {
                                        A0(y57Var9.F0());
                                    }
                                } else if (b2 == 1) {
                                    tc4.H(i4).Y(this.N1, this.Q5, 2, 0);
                                } else if (b2 == 8) {
                                    mlVar.Z(io5.b(this.N1), this.h4, io5.c(this.e4, this.N1), "b1", null, 0L, "jpg", this.Q5, 1);
                                }
                            } else {
                                mlVar.r = true;
                                mlVar.Z(io5.f(this.e4, this.d4), this.h4, io5.f(this.f4, this.d4), this.i4, this.g4, 0L, null, this.Q5, 0);
                            }
                        }
                    }
                } else {
                    radialProgress2 = radialProgress23;
                    mlVar.r = true;
                    mlVar.Z(io5.f(this.e4, this.d4), this.h4, io5.f(this.f4, this.d4), this.i4, this.g4, this.e4.size, null, this.Q5, i);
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
                tc4.H(i4).Y(this.N1, this.Q5, 2, 0);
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
            mlVar.r = false;
            byte b3 = this.M1;
            if (b3 != 3 && b3 != 5 && (b3 != 7 || (y57Var2 = this.Q5) == null || !y57Var2.S4())) {
                if (this.Q5.N3() && !this.z1 && (this.Q5.n4() || this.Q5.Y2())) {
                    if (radialProgress23.i.q != 6) {
                        this.fb.v1(this);
                        return;
                    }
                    return;
                }
                y57 y57Var10 = this.Q5;
                y57Var10.l1 = true;
                byte b4 = this.M1;
                if (b4 != 2 && b4 != 4 && b4 != 1 && b4 != 8) {
                    int i6 = y57Var10.D;
                    if (i6 != 0 && i6 != 1 && i6 != 20 && i6 != 8 && i6 != 5) {
                        if (i6 == 9) {
                            tc4.H(i4).g(this.Q5.F0());
                        }
                    } else {
                        ho5 z2 = ho5.z();
                        String str3 = mlVar.R;
                        if (str3 != null) {
                            z2.s.c(new ln5(z2, str3, (byte) 3));
                        }
                        mlVar.c();
                    }
                } else {
                    tc4.H(i4).g(this.N1);
                }
                this.O3 = 0;
                if (z) {
                    radialProgress22.setIcon(2, false, true);
                } else {
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                }
                invalidate();
            } else if (MediaController.z().V(this.Q5, true)) {
                this.O3 = 0;
                radialProgress23.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (i3 == 2) {
            y57 y57Var11 = this.Q5;
            if (y57Var11 != null && y57Var11.D == 23) {
                this.fb.q0(this, 0.0f, 0.0f, false);
            } else if (this.M1 == 7 && y57Var11 != null && y57Var11.S4()) {
                if (this.X3 == 0) {
                    tc4.H(i4).Y(this.N1, this.Q5, 2, 0);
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
                        y57 y57Var12 = MediaController.z().v0;
                        if (y57Var12 == null || !y57Var12.g4()) {
                            mlVar.u0 = true;
                            mlVar.w0(false);
                        }
                    } else {
                        mlVar.u0 = true;
                        mlVar.w0(false);
                    }
                    this.Q5.h0 = 0.0f;
                    this.O3 = -1;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    return;
                }
                radialProgress23.o(false, 0.0f);
                tc4.H(i4).Y(this.N1, this.Q5, 2, 0);
                this.Q5.l1 = false;
                this.O3 = 4;
                radialProgress23.setIcon(getIconForCurrentState(), true, true);
                invalidate();
            }
        } else if (i3 != 3 && i3 != 0) {
            if (i3 == 4) {
                byte b6 = this.M1;
                if (b6 == 3 || b6 == 5 || (b6 == 7 && (y57Var = this.Q5) != null && y57Var.S4())) {
                    if ((this.Q5.N3() && (this.Q5.n4() || this.Q5.Y2())) || this.Q5.m4()) {
                        yb2 yb2Var = this.fb;
                        if (yb2Var != null && radialProgress23.i.q != 6) {
                            yb2Var.v1(this);
                            return;
                        }
                        return;
                    }
                    this.Q5.l1 = true;
                    tc4.H(i4).g(this.N1);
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
            yb2 yb2Var2 = this.fb;
            if (yb2Var2 != null) {
                yb2Var2.q0(this, f, f, false);
            }
        }
    }

    public final void E1(Canvas canvas, float f, Runnable runnable) {
        y47 y47Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        y57 y57Var = this.Q5;
        if (y57Var != null && y57Var.R4()) {
            RadialProgress2 radialProgress2 = this.Q0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            dn6 dn6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((gl.V1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * gl.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((gl.V1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * gl.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = gl.P;
            rectF3.set(rectF2);
            rectF3.inset(-gl.M(1.0f), -gl.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (A2()) {
                y47Var = this.M6;
            } else {
                y47Var = this.L6;
            }
            dn6Var.B = y47Var;
            radialProgress2.j.B = y47Var;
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
                canvas2.scale(f4, f4, rectF2.centerX(), gl.S1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.b1 == null) {
                    j49 j49Var = new j49(2131624022, gl.M(32.0f), gl.M(32.0f), true, null);
                    this.b1 = j49Var;
                    j49Var.M(this);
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
                    i2 = pqb.v0(i3, this.dc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.c1.setColor(i2);
                this.e1.setColor(i2);
                dn6Var.a(false);
                this.c1.setShader(dn6Var.d.getShader());
                this.e1.setShader(dn6Var.d.getShader());
                rectF3.set(this.b1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.c1);
                this.b1.l(canvas, this.d1, false, 0L, 0);
                canvas.restore();
                canvas.restore();
                this.e1.setAlpha((int) (255.0f * f3));
                this.e1.setStrokeWidth(gl.M(1.66f));
                RectF rectF4 = this.c4;
                rectF4.set(rectF2);
                rectF4.inset(gl.M(3.0f), gl.M(3.0f));
                i1a i1aVar = this.E4;
                canvas.drawArc(rectF4, -90.0f, (1.0f - i1aVar.K) * (-360.0f), false, this.e1);
                jvb jvbVar = this.m5;
                if (jvbVar == null) {
                    jvbVar = new jvb();
                    this.m5 = jvbVar;
                }
                jvbVar.a((1.0f - i1aVar.K) * (-360.0f), f3, canvas, this.e1, rectF4);
                canvas2 = canvas;
            } else {
                j49 j49Var2 = this.b1;
                if (j49Var2 != null) {
                    j49Var2.x(true);
                    this.b1 = null;
                    if (this.m5 != null) {
                        this.m5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, gl.M((f * 1.5f) + 10.0f) * f, this.a1);
            canvas2.restore();
            if (this.Z0 == null) {
                rb1 rb1Var = new rb1(3);
                this.Z0 = rb1Var;
                z = false;
                rb1Var.g(-1, 0, 0);
                rb1 rb1Var2 = this.Z0;
                rb1Var2.i = 14.0f;
                rb1Var2.e(10.0f);
                this.Z0.a.setStrokeWidth(gl.O(1.5f));
                z2 = true;
                this.Z0.f(1, false, false);
                this.Z0.j = -gl.O(0.33f);
                this.Z0.k = gl.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            rb1 rb1Var3 = this.Z0;
            rb1Var3.i = f * 14.0f;
            rb1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - gl.M(10.0f), sin - gl.M(10.0f), gl.M(10.0f) + cos, gl.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, gl.M(10.0f) * f, paint);
            rb1 rb1Var4 = this.Z0;
            if (gl.B(paint.getColor()) <= 0.8f) {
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

    public final void E3(int r21, defpackage.y57 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.E3(int, y57):void");
    }

    public final void F() {
        StaticLayout staticLayout;
        if (this.Q5.D == 20 && (staticLayout = this.ka) != null) {
            ml mlVar = this.U0;
            this.ia = dp1.z(mlVar.N0, staticLayout.getWidth(), 2.0f, this.N6);
            this.ja = dp1.z(mlVar.O0, this.ka.getHeight(), 2.0f, this.P6 + mlVar.M0);
        }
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
            y57 y57Var = this.Q5;
            if (y57Var != null && !y57Var.M2()) {
                this.Q5.P = true;
            }
            byte b = this.M1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    A0(this.N1);
                    tc4 H = tc4.H(i4);
                    TLRPC.Document document = this.N1;
                    y57 y57Var2 = this.Q5;
                    if (y57.Q5(y57Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    H.Y(document, y57Var2, 2, i2);
                    this.Q5.l1 = false;
                }
            } else {
                tc4 H2 = tc4.H(i4);
                TLRPC.Document document2 = this.N1;
                y57 y57Var3 = this.Q5;
                if (y57.Q5(y57Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                H2.Y(document2, y57Var3, 2, i);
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
            tc4.H(i4).g(this.N1);
            radialProgress2.k(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final ob2 F1() {
        ob2 ob2Var = this.K4;
        if (ob2Var == null) {
            ob2 ob2Var2 = new ob2(this);
            this.K4 = ob2Var2;
            return ob2Var2;
        }
        return ob2Var;
    }

    public final void F3() {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.Q5.O3()) {
            TextPaint textPaint = pqb.o2;
            int i5 = pqb.Wc;
            textPaint.setColor(pqb.v0(i5, this.dc));
            pqb.x2.setColor(pqb.v0(i5, this.dc));
            pqb.p2.setColor(pqb.v0(i5, this.dc));
            pqb.q2.setColor(pqb.v0(i5, this.dc));
            pqb.r2.setColor(pqb.v0(i5, this.dc));
            TextPaint textPaint2 = pqb.x2;
            TextPaint textPaint3 = pqb.Z2;
            TextPaint textPaint4 = pqb.a3;
            TextPaint textPaint5 = pqb.o2;
            TextPaint textPaint6 = pqb.p2;
            TextPaint textPaint7 = pqb.q2;
            TextPaint textPaint8 = pqb.r2;
            int v0 = pqb.v0(pqb.Yc, this.dc);
            textPaint8.linkColor = v0;
            textPaint7.linkColor = v0;
            textPaint6.linkColor = v0;
            textPaint5.linkColor = v0;
            textPaint4.linkColor = v0;
            textPaint3.linkColor = v0;
            textPaint2.linkColor = v0;
        } else {
            TextPaint textPaint9 = pqb.o2;
            int i6 = pqb.Vc;
            textPaint9.setColor(pqb.v0(i6, this.dc));
            pqb.x2.setColor(pqb.v0(i6, this.dc));
            pqb.p2.setColor(pqb.v0(i6, this.dc));
            pqb.q2.setColor(pqb.v0(i6, this.dc));
            pqb.r2.setColor(pqb.v0(i6, this.dc));
            TextPaint textPaint10 = pqb.x2;
            TextPaint textPaint11 = pqb.Z2;
            TextPaint textPaint12 = pqb.a3;
            TextPaint textPaint13 = pqb.o2;
            TextPaint textPaint14 = pqb.p2;
            TextPaint textPaint15 = pqb.q2;
            TextPaint textPaint16 = pqb.r2;
            int v02 = pqb.v0(pqb.Xc, this.dc);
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
            ub2 ub2Var = this.D4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.Q5.O3()) {
                        int v03 = pqb.v0(pqb.nc, this.dc);
                        int v04 = pqb.v0(pqb.oc, this.dc);
                        int i7 = pqb.qc;
                        ub2Var.f(v03, v04, pqb.v0(i7, this.dc), pqb.v0(i7, this.dc), pqb.v0(pqb.pc, this.dc));
                    } else if (this.R1 && this.o8 != null) {
                        int b2 = pqb.b(pqb.v0(pqb.le, this.dc), this.o8.h());
                        int b3 = pqb.b(pqb.v0(pqb.me, this.dc), this.o8.h());
                        int i8 = pqb.oe;
                        ub2Var.f(b2, b3, pqb.b(pqb.v0(i8, this.dc), this.o8.h()), pqb.b(pqb.v0(i8, this.dc), this.o8.h()), pqb.b(pqb.v0(pqb.ne, this.dc), this.o8.h()));
                    } else {
                        int v05 = pqb.v0(pqb.le, this.dc);
                        int v06 = pqb.v0(pqb.me, this.dc);
                        int i9 = pqb.oe;
                        ub2Var.f(v05, v06, pqb.v0(i9, this.dc), pqb.v0(i9, this.dc), pqb.v0(pqb.ne, this.dc));
                    }
                }
            } else {
                boolean O3 = this.Q5.O3();
                i1a i1aVar = this.E4;
                if (O3) {
                    int v07 = pqb.v0(pqb.rc, this.dc);
                    int v08 = pqb.v0(pqb.tc, this.dc);
                    int v09 = pqb.v0(pqb.sc, this.dc);
                    i1aVar.p = v07;
                    i1aVar.q = v08;
                    i1aVar.r = v09;
                    int v010 = pqb.v0(pqb.nc, this.dc);
                    int v011 = pqb.v0(pqb.oc, this.dc);
                    int i10 = pqb.qc;
                    ub2Var.f(v010, v011, pqb.v0(i10, this.dc), pqb.v0(i10, this.dc), pqb.v0(pqb.pc, this.dc));
                } else if (this.R1 && this.o8 != null) {
                    int b4 = pqb.b(pqb.v0(pqb.pe, this.dc), this.o8.h());
                    int b5 = pqb.b(pqb.v0(pqb.re, this.dc), this.o8.h());
                    int b6 = pqb.b(pqb.v0(pqb.qe, this.dc), this.o8.h());
                    i1aVar.p = b4;
                    i1aVar.q = b5;
                    i1aVar.r = b6;
                    int b7 = pqb.b(pqb.v0(pqb.le, this.dc), this.o8.h());
                    int b8 = pqb.b(pqb.v0(pqb.me, this.dc), this.o8.h());
                    int i11 = pqb.oe;
                    ub2Var.f(b7, b8, pqb.b(pqb.v0(i11, this.dc), this.o8.h()), pqb.b(pqb.v0(i11, this.dc), this.o8.h()), pqb.b(pqb.v0(pqb.ne, this.dc), this.o8.h()));
                } else {
                    int v012 = pqb.v0(pqb.pe, this.dc);
                    int v013 = pqb.v0(pqb.re, this.dc);
                    int v014 = pqb.v0(pqb.qe, this.dc);
                    i1aVar.p = v012;
                    i1aVar.q = v013;
                    i1aVar.r = v014;
                    int v015 = pqb.v0(pqb.le, this.dc);
                    int v016 = pqb.v0(pqb.me, this.dc);
                    int i12 = pqb.oe;
                    ub2Var.f(v015, v016, pqb.v0(i12, this.dc), pqb.v0(i12, this.dc), pqb.v0(pqb.ne, this.dc));
                }
            }
        }
        y57 y57Var = this.Q5;
        if (y57Var.D == 5) {
            TextPaint textPaint17 = pqb.T2;
            if (v2()) {
                if (this.Q5.O3()) {
                    i3 = pqb.jc;
                } else {
                    i3 = pqb.ee;
                }
            } else {
                i3 = pqb.Zc;
            }
            int v017 = pqb.v0(i3, this.dc);
            boolean A2 = A2();
            y57 y57Var2 = this.Q5;
            if (A2) {
                if (y57Var2.O3()) {
                    i4 = pqb.ec;
                } else {
                    i4 = pqb.fe;
                }
            } else if (y57Var2.O3()) {
                i4 = pqb.jc;
            } else {
                i4 = pqb.ee;
            }
            textPaint17.setColor(en2.f(getVideoTranscriptionProgress(), v017, pqb.v0(i4, this.dc)));
        } else if (this.C6) {
            if (y57Var.O5()) {
                pqb.T2.setColor(pqb.v0(pqb.Zc, this.dc));
            } else {
                pqb.T2.setColor(pqb.v0(pqb.be, this.dc));
            }
        } else if (y57Var.O3()) {
            TextPaint textPaint18 = pqb.T2;
            if (A2()) {
                i2 = pqb.ec;
            } else {
                i2 = pqb.jc;
            }
            textPaint18.setColor(pqb.v0(i2, this.dc));
        } else {
            TextPaint textPaint19 = pqb.T2;
            if (A2()) {
                i = pqb.fe;
            } else {
                i = pqb.ee;
            }
            textPaint19.setColor(pqb.v0(i, this.dc));
        }
    }

    public final int G() {
        if (this.w1) {
            return 4;
        }
        return 8;
    }

    public final void G0() {
        y57 y57Var = this.Q5;
        if (y57Var != null) {
            y57Var.L0 = !y57Var.L0;
            yb2 yb2Var = this.fb;
            if (yb2Var != null) {
                yb2Var.l1(this, true);
            }
        }
    }

    public final hc2 G1() {
        hc2 hc2Var = this.Y0;
        if (hc2Var == null) {
            hc2 hc2Var2 = new hc2(this);
            this.Y0 = hc2Var2;
            return hc2Var2;
        }
        return hc2Var;
    }

    public final boolean G2() {
        if (this.R5 != null) {
            return this.W5;
        }
        return this.I;
    }

    public final boolean G3() {
        t57 t57Var;
        y57 y57Var = this.Q5;
        if (y57Var != null && !y57Var.t1 && !y57Var.q4()) {
            q57 q57Var = this.M;
            if ((q57Var == null || ((t57Var = this.L) != null && t57Var.i && (q57Var.l & 8) == 0)) && !this.vb.x0) {
                if (!this.y || !y57.Q4(this.Q5.k)) {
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
        yb2 yb2Var;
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
                if (motionEvent.getAction() == 1 && this.X2 && (yb2Var = this.fb) != null) {
                    yb2Var.l(this);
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
        lc2 lc2Var = this.vb;
        if (lc2Var.x0) {
            if (lc2Var.D0) {
                f4 -= getTranslationY();
                f3 = lc2Var.h0;
            } else if (lc2Var.t0) {
                float f6 = lc2Var.L1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (lc2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * lc2Var.s0);
            } else if (!y57.Q4(this.Q5.k) || !TextUtils.isEmpty(this.Q5.z)) {
                f3 = lc2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (lc2Var.b1) {
            float f11 = lc2Var.L1;
            if (f11 != 1.0f) {
                w57 w57Var = lc2Var.c1;
                if (w57Var != null) {
                    arrayList = w57Var.e;
                } else {
                    arrayList = null;
                }
                cm cmVar = lc2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (w57Var != null) {
                    f2 = w57Var.d;
                } else {
                    f2 = 0.0f;
                }
                I0(f8, f9, canvas, arrayList, cmVar, false, f12, f2, true);
                w57 w57Var2 = this.m3;
                if (w57Var2 != null) {
                    arrayList2 = w57Var2.e;
                }
                ArrayList arrayList3 = arrayList2;
                cm cmVar2 = this.Na;
                float f13 = f * lc2Var.L1;
                if (w57Var2 != null) {
                    f10 = w57Var2.d;
                }
                I0(f8, f9, canvas, arrayList3, cmVar2, true, f13, f10, true);
                return;
            }
        }
        w57 w57Var3 = this.m3;
        if (w57Var3 != null) {
            arrayList2 = w57Var3.e;
        }
        ArrayList arrayList4 = arrayList2;
        cm cmVar3 = this.Na;
        if (w57Var3 != null) {
            f10 = w57Var3.d;
        }
        I0(f8, f9, canvas, arrayList4, cmVar3, true, f, f10, true);
    }

    public final boolean H1(bc2 bc2Var, i76 i76Var, Layout layout, int i) {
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
                    bc2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (bc2Var.b != i) {
            return false;
        }
        i76Var.rewind();
        int spanStart = spanned.getSpanStart(this.A4);
        int spanEnd = spanned.getSpanEnd(this.A4);
        i76Var.c = true;
        i76Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, i76Var);
        i76Var.a();
        this.y4.k();
        return true;
    }

    public final boolean H2() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message;
        y57 y57Var = this.Q5;
        if (!y57Var.l2) {
            if (y57.B0(y57Var.k) != 489000 || (message = this.Q5.k) == null || message.fwd_from == null) {
                if (!this.Q5.q4() && !this.Q5.v3()) {
                    if (!this.g6 || this.v6) {
                        TLRPC.Message message2 = this.Q5.k;
                        if (message2 == null || (messageFwdHeader = message2.fwd_from) == null || (peer = messageFwdHeader.from_id) == null || message2.via_bot_id == 0 || fg3.n(peer) != fg3.n(this.Q5.k.peer_id)) {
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
                y57 y57Var = this.Q5;
                if (y57Var != null) {
                    if (!y57Var.j2 && !y57Var.q4()) {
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
        yb2 yb2Var;
        if (this.m9 == null || (yb2Var = this.fb) == null || !yb2Var.b()) {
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

    public final void I0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.cm r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.I0(float, float, android.graphics.Canvas, java.util.ArrayList, cm, boolean, float, float, boolean):void");
    }

    public final boolean I1(bc2 bc2Var, i76 i76Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (H1(bc2Var, i76Var, ((v57) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean I2(y57 y57Var) {
        TLRPC.MessageFwdHeader messageFwdHeader = y57Var.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
            yb2 yb2Var = this.fb;
            if (yb2Var == null || yb2Var.M()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean I3() {
        y57 y57Var;
        y57 y57Var2;
        byte b = this.Ib;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!v2()) {
            if (!g4() && ((!this.C6 || ((this.m3 != null && !this.w1) || (!this.O.p && ((y57Var2 = this.Q5) == null || (!y57Var2.M2() && !this.Q5.g4()))))) && ((y57Var = this.Q5) == null || y57Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    public final boolean J(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.J(android.view.MotionEvent):boolean");
    }

    public final void J0(Canvas canvas, float f) {
        ek7 ek7Var;
        y57 y57Var = this.Q5;
        if (y57Var != null && !y57Var.q4()) {
            float f2 = this.u0;
            lc2 lc2Var = this.vb;
            if (lc2Var.m2) {
                float f3 = lc2Var.o2;
                float f4 = lc2Var.L1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (lc2Var.L1 != 1.0f && lc2Var.H0 && ((ek7Var = this.Nc) == null || !ek7Var.h)) {
                canvas.save();
                y47 y47Var = this.L6;
                if (y47Var != null) {
                    Rect bounds = y47Var.getBounds();
                    if (this.Q5.O3() && !this.C6 && !this.G) {
                        canvas.clipRect(gl.M(4.0f) + bounds.left, gl.M(4.0f) + bounds.top, bounds.right - gl.M(10.0f), bounds.bottom - gl.M(4.0f));
                    } else {
                        canvas.clipRect(gl.M(4.0f) + bounds.left, gl.M(4.0f) + bounds.top, bounds.right - gl.M(4.0f), bounds.bottom - gl.M(4.0f));
                    }
                }
                I0(this.o0, f5, canvas, lc2Var.I0, lc2Var.P0, false, (1.0f - lc2Var.L1) * f, this.Q5.x2, false);
                y57 y57Var2 = this.Q5;
                I0(this.o0, f5, canvas, y57Var2.B2, this.Na, true, f * lc2Var.L1, y57Var2.x2, false);
                canvas.restore();
            } else {
                y57 y57Var3 = this.Q5;
                I0(this.o0, f5, canvas, y57Var3.B2, this.Na, true, f, y57Var3.x2, false);
            }
        }
        if (G3()) {
            H0(canvas, f);
        }
    }

    public final void J1() {
        y57 y57Var = this.R5;
        if (y57Var == null) {
            y57Var = this.Q5;
        }
        y57 y57Var2 = y57Var;
        this.Q5 = null;
        z3(y57Var2, this.L, this.G, this.F, this.H, false);
    }

    public final boolean J2(defpackage.y57 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.J2(y57):boolean");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.K(android.view.MotionEvent):boolean");
    }

    public final void K0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.K0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final boolean K2() {
        if (this.R5 != null) {
            return this.U5;
        }
        return this.G;
    }

    public final void K3() {
        ml mlVar = this.U0;
        L3((mlVar.N0 / 2.0f) + mlVar.L0, (mlVar.O0 / 2.0f) + mlVar.M0);
    }

    public final boolean L(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.x7) {
            int x = (int) motionEvent.getX();
            int P1 = (int) P1(motionEvent);
            q57 q57Var = this.M;
            if (q57Var != null) {
                int i = q57Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof ec2)) {
                            ec2 ec2Var = (ec2) childAt;
                            if (ec2Var.x7 && ec2Var.L == this.L) {
                                int i3 = ec2Var.M.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - ec2Var.getLeft(), (P1(motionEvent) + getTop()) - ec2Var.getTop(), 0);
                                    boolean L = ec2Var.L(obtain);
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
                    yb2 yb2Var = this.fb;
                    if (yb2Var != null) {
                        if (this.u6) {
                            yb2Var.a1(this);
                        } else {
                            yb2Var.C0(this);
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
        y57 y57Var;
        if (this.ec && (y57Var = this.Q5) != null && y57Var.O3() && pqb.v0(pqb.ub, this.dc) != 0) {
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
        ec2 ec2Var;
        ml mlVar = this.U0;
        this.ca = (float) Math.sqrt(Math.pow(mlVar.O0, 2.0d) + Math.pow(mlVar.N0, 2.0d));
        y57 y57Var = this.Q5;
        if (!y57Var.O0 && this.Z9 == 0.0f) {
            if (y57Var.D == 3) {
                y57Var.M1 = true;
                y57Var.Q0 = true;
                ec2Var = this;
                ec2Var.y3(y57Var, this.L, this.G, this.F, this.H, this.I);
                y57 y57Var2 = ec2Var.Q5;
                y57Var2.Q0 = false;
                y57Var2.M1 = false;
                if (ec2Var.L != null) {
                    ec2Var.Q0.o(false, 0.0f);
                }
            } else {
                ec2Var = this;
            }
            ec2Var.aa = f;
            ec2Var.ba = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(bwe.a(ec2Var.ca * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(t43.j);
            duration.addUpdateListener(new dz1(ec2Var, (byte) 6));
            duration.addListener(new xb2(ec2Var, (byte) 0));
            duration.start();
        }
    }

    @Override
    public final void M(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.M(java.lang.String):void");
    }

    public final boolean M0(android.graphics.Canvas r44, boolean r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.M0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final boolean M2() {
        if (this.Lb && this.Mb) {
            return true;
        }
        return false;
    }

    public final boolean M3() {
        yb2 yb2Var;
        if (getCurrentMessagesGroup() == null && (yb2Var = this.fb) != null && yb2Var.l2() != null && this.fb.l2().y(this.Q5)) {
            return true;
        }
        return false;
    }

    public final boolean N(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.Q5.D == 12) {
            fc2 fc2Var = this.w2;
            if (fc2Var == null) {
                fc2Var = new fc2(this);
                this.w2 = fc2Var;
            }
            ec2 ec2Var = fc2Var.a;
            y57 y57Var = ec2Var.Q5;
            int[] iArr = ec2Var.N2;
            Drawable[] drawableArr = ec2Var.J2;
            if (y57Var.D == 12) {
                int x = (int) motionEvent.getX();
                int P1 = (int) ec2Var.P1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = fc2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < fc2Var.g.size(); i++) {
                            ac2 ac2Var = (ac2) fc2Var.g.get(i);
                            float f = x;
                            float f2 = P1;
                            if (ac2Var.e.contains(f, f2)) {
                                w41 w41Var = ac2Var.f;
                                if (w41Var == null) {
                                    w41Var = new w41(ec2Var);
                                    ac2Var.f = w41Var;
                                }
                                w41Var.c(true);
                                hf0 hf0Var = ac2Var.g;
                                if (hf0Var != null) {
                                    hf0Var.setHotspot(f, f2);
                                    ac2Var.g.setState(iArr);
                                }
                                ec2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = P1;
                    if (ec2Var.v2.contains(f3, f4)) {
                        fc2Var.h = true;
                        ec2Var.Ta.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        ec2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (fc2Var.h) {
                        if (ec2Var.fb != null) {
                            ArrayList arrayList2 = fc2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                ec2Var.fb.q1(ec2Var, ((ac2) fc2Var.g.get(0)).a);
                            } else {
                                ec2Var.fb.q1(ec2Var, 5);
                            }
                        }
                        ec2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        fc2Var.h = false;
                        ec2Var.Ta.c(false);
                        ec2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = fc2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < fc2Var.g.size(); i2++) {
                            ac2 ac2Var2 = (ac2) fc2Var.g.get(i2);
                            w41 w41Var2 = ac2Var2.f;
                            if (w41Var2 != null && w41Var2.i) {
                                yb2 yb2Var = ec2Var.fb;
                                if (yb2Var != null) {
                                    yb2Var.q1(ec2Var, ac2Var2.a);
                                }
                                hf0 hf0Var2 = ac2Var2.g;
                                if (hf0Var2 != null) {
                                    hf0Var2.setState(StateSet.NOTHING);
                                }
                                ac2Var2.f.c(false);
                                ec2Var.playSoundEffect(0);
                                ec2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (fc2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, P1);
                        return false;
                    }
                    ArrayList arrayList4 = fc2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= fc2Var.g.size()) {
                                break;
                            }
                            ac2 ac2Var3 = (ac2) fc2Var.g.get(i3);
                            w41 w41Var3 = ac2Var3.f;
                            if (w41Var3 != null && w41Var3.i) {
                                hf0 hf0Var3 = ac2Var3.g;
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
            ml mlVar = this.U0;
            int[] iArr = mlVar.X0;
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
            RectF rectF = gl.P;
            rectF.set(mlVar.L0, mlVar.M0, mlVar.w(), mlVar.x());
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
                mlVar.h(canvas, null);
            } else {
                float f5 = mlVar.L0;
                float f6 = mlVar.M0;
                float f7 = mlVar.N0;
                float f8 = mlVar.O0;
                ImageReceiver imageReceiver = this.V0;
                imageReceiver.i0(f5, f6, f7, f8);
                imageReceiver.s0(mlVar.X0);
                imageReceiver.h(canvas, null);
            }
            O0(canvas);
            canvas.restore();
        }
    }

    public final boolean N2() {
        y57 y57Var = this.Q5;
        if (y57Var != null && y57Var.R4()) {
            return false;
        }
        return true;
    }

    public final boolean O(MotionEvent motionEvent) {
        float f;
        yb2 yb2Var;
        y57 y57Var = this.Q5;
        if (y57Var == null || y57Var.M0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.j0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float M = timeX - gl.M(f);
        float f3 = this.N9;
        if (this.Q5.B0) {
            f2 = 1.0f - this.k4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - gl.M(2.0f);
        int timeY = ((int) getTimeY()) - gl.M(2.0f);
        RectF rectF = gl.P;
        rectF.set(M2, timeY, gl.M(16.0f) + M2 + this.N9, gl.M(16.0f) + timeY);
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
            if (this.tc && (yb2Var = this.fb) != null) {
                yb2Var.e2(this);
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
        ml mlVar = this.U0;
        canvas.translate(mlVar.L0, mlVar.M0);
        this.da.c(canvas, this, (int) mlVar.N0, (int) mlVar.O0, mlVar.getAlpha(), this.Uc);
        canvas.restore();
        invalidate();
    }

    public final y47 O1(boolean z) {
        boolean z2;
        if (z) {
            q57 q57Var = this.M;
            if (q57Var != null && (q57Var.l & 8) == 0 && this.L.i && !this.K) {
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
                this.L6 = (y47) b2("drawableMsgIn");
            } else {
                this.L6 = (y47) b2("drawableMsgInMedia");
            }
        }
        this.L6.f();
        return this.L6;
    }

    public final boolean O2() {
        y57 y57Var;
        if (this.Y6 && (y57Var = this.Q5) != null && !y57Var.O3() && this.M == null && !v2()) {
            return true;
        }
        return false;
    }

    public final boolean P(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.T1) {
            hc2 G1 = G1();
            ec2 ec2Var = G1.a;
            boolean z = ec2Var.T1;
            ArrayList arrayList = ec2Var.I5;
            p76 p76Var = ec2Var.u4;
            if (z) {
                int x = (int) motionEvent.getX();
                int P1 = (int) ec2Var.P1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (ec2Var.O1 && ec2Var.y1 && ec2Var.O3 != -1 && x >= (i2 = ec2Var.K3) && x <= gl.M(48.0f) + i2 && P1 >= (i3 = ec2Var.L3) && P1 <= gl.M(48.0f) + i3 && ec2Var.Q0.i.q != 4) {
                        ec2Var.P3 = true;
                        ec2Var.invalidate();
                        return true;
                    } else if (ec2Var.O1 && ec2Var.U0.H(x, P1)) {
                        G1.v = true;
                        return true;
                    } else if (ec2Var.p2 == null || P1 < ec2Var.Y1) {
                        return false;
                    } else {
                        try {
                            int M = x - ((ec2Var.p0 + gl.M(10.0f)) + ec2Var.a2);
                            int i4 = P1 - ec2Var.Y1;
                            int lineForVertical = ec2Var.p2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = ec2Var.p2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = ec2Var.p2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + ec2Var.p2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) ec2Var.Q5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof uac) && !uac.h) || gl.B1()) {
                                return false;
                            }
                            t76 t76Var = ec2Var.r4;
                            if (t76Var == null || t76Var.i != clickableSpanArr[0]) {
                                p76Var.l(t76Var, true);
                                t76 t76Var2 = new t76(clickableSpanArr[0], ec2Var.dc, f, i4, 0);
                                ec2Var.r4 = t76Var2;
                                if (ec2Var.Q5.O3()) {
                                    i = pqb.Dc;
                                } else {
                                    i = pqb.Ce;
                                }
                                t76Var2.d(pqb.v0(i, ec2Var.dc));
                                ec2Var.y0 = -10;
                                ec2Var.v4 = 2;
                                try {
                                    i76 b = ec2Var.r4.b();
                                    int[] Z1 = Z1(spannable, ec2Var.r4.i);
                                    b.d(ec2Var.p2, Z1[0], 0.0f);
                                    ec2Var.p2.getSelectionPath(Z1[0], Z1[1], b);
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                }
                                p76Var.a(ec2Var.r4, 2);
                            }
                            ec2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (ec2Var.v4 != 2 && !G1.v && !ec2Var.P3) {
                        ec2Var.i3(2);
                        return false;
                    } else if (ec2Var.P3) {
                        ec2Var.P3 = false;
                        ec2Var.playSoundEffect(0);
                        ec2Var.E0(false);
                        ec2Var.invalidate();
                        return false;
                    } else {
                        t76 t76Var3 = ec2Var.r4;
                        if (t76Var3 != null) {
                            CharacterStyle characterStyle = t76Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                n01.u(ec2Var.getContext(), ((URLSpan) ec2Var.r4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(ec2Var);
                            }
                            ec2Var.i3(2);
                            return false;
                        }
                        G1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            wo0 wo0Var = (wo0) arrayList.get(i5);
                            if (ujb.c(wo0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                ec2Var.playSoundEffect(0);
                                ec2Var.fb.I0(ec2Var, wo0Var.i);
                                ec2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        ec2Var.i3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean P0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        y57 y57Var;
        yb2 yb2Var;
        String str;
        boolean c = ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.a6;
        if (!c && !ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (ujb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                eaa B = eaa.B(i2);
                y57 y57Var2 = this.Q5;
                if (y57Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(y57.B0(y57Var2.k));
                    sb.append("_");
                    sb.append(y57Var2.e1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ujb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (yb2Var = this.fb) != null && yb2Var.k1(this, 3) && TextUtils.equals(this.fb.M0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            eaa B2 = eaa.B(i2);
            if (this.Q5 != null && keyboardButtonProto != null) {
                if (ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(y57.B0(y57Var.k) + "_" + y57Var.e1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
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
                dc2 dc2Var = (dc2) arrayList.get(i);
                if (this.fb.G0(this, dc2Var.t, !dc2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long B0 = y57.B0(this.Q5.k);
                    int i2 = this.a6;
                    long M = fd2.M(ce7.s1(i2).M0(Long.valueOf(B0)), ce7.s1(i2).N0(B0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) y57.m1(this.Q5);
                    int i3 = this.a6;
                    y57.Y5(i3, M, tL_messageMediaToDo, dc2Var.t.id, !dc2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!dc2Var.i) {
                        TLObject b2 = ce7.s1(i2).b2(M);
                        dc2Var.y.k(b2);
                        dc2Var.z.U(b2, dc2Var.y, null);
                        dc2Var.q = new enb(fg3.l(b2), 12.0f, null);
                    }
                    this.f7[i].f(-1, !dc2Var.i, true);
                    if (this.y3 != null) {
                        if (!this.Q5.O3() && y57.B0(this.Q5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.y3.t(sc6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(y57.z0(tL_messageMediaToDo)), fg3.k(pdc.t0, this.Q5.Z0())), true, true);
                        } else {
                            this.y3.t(sc6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(y57.z0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    dc2Var.i = !dc2Var.i;
                    invalidate();
                    return;
                }
                this.Z4 = false;
            }
        }
    }

    public final void Q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.Q():void");
    }

    public final void Q0(float r8, android.graphics.Canvas r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.Q0(float, android.graphics.Canvas, boolean):void");
    }

    public final String Q1(y57 y57Var) {
        if (this.B5) {
            return sc6.N0("PsaMessage_" + y57Var.k.fwd_from.psa_type);
        }
        return sc6.M0(2131750517, null);
    }

    public final boolean Q2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.Q2():boolean");
    }

    public final void Q3() {
        y57 y57Var;
        int i;
        boolean z;
        pn9 pn9Var;
        ArrayList arrayList;
        if (this.Lc && (y57Var = this.Q5) != null) {
            boolean z2 = false;
            if (y57Var.X1) {
                i = vl.f();
            } else {
                i = 0;
            }
            w57 w57Var = this.m3;
            if (w57Var != null && (arrayList = w57Var.e) != null) {
                this.Na = gm.update(i, (View) this, false, this.Na, (ArrayList<v57>) arrayList);
            } else {
                yb2 yb2Var = this.fb;
                if (yb2Var != null && yb2Var.h()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Na = gm.update(i, this, z, this.Na, this.Q5.B2);
            }
            y57 y57Var2 = this.Q5;
            if (y57Var2.D == 36 && (pn9Var = y57Var2.y2) != null) {
                yb2 yb2Var2 = this.fb;
                if (yb2Var2 == null || !yb2Var2.h()) {
                    z2 = true;
                }
                pn9Var.v = z2;
                this.Q5.y2.a0(i);
            }
        }
    }

    public final boolean R(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.R(android.view.MotionEvent):boolean");
    }

    public final void R0(android.graphics.Canvas r34, defpackage.w57 r35, boolean r36, boolean r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.R0(android.graphics.Canvas, w57, boolean, boolean, float):void");
    }

    public final float R1(boolean z) {
        float f;
        u39 u39Var;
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
        if (!z && (u39Var = this.o3) != null) {
            return (1.0f - u39Var.k.e(false, 1.0f)) * f;
        }
        return f;
    }

    public final boolean R2() {
        y57 y57Var = this.Q5;
        pn9 pn9Var = y57Var.y2;
        if (y57Var.D == 36 && pn9Var != null) {
            ArrayList arrayList = pn9Var.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof vo9)) {
                return true;
            }
        }
        return false;
    }

    public final void R3(boolean r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.R3(boolean, boolean, boolean):void");
    }

    public final boolean S(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.S(android.view.MotionEvent):boolean");
    }

    public final void S0(Canvas canvas) {
        y57 y57Var;
        float f;
        y57 y57Var2 = this.Q5;
        if ((y57Var2 == null || !y57Var2.q4()) && (y57Var = this.Q5) != null && !y57Var.n4()) {
            y57 y57Var3 = this.Q5;
            if (y57Var3.D != 27 && !y57Var3.m4() && this.m1 != null) {
                if (this.n1 || this.o1) {
                    q57 q57Var = this.M;
                    if (q57Var != null) {
                        int i = q57Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    t57 t57Var = this.L;
                    if (t57Var != null && t57Var.d.size() > 1) {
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
        vo9 f4 = f4();
        if (f4 != null) {
            long j = this.nc;
            long j2 = 0;
            if (j != 0) {
                s3d s3dVar = f4.e0;
                if (s3dVar != null) {
                    j2 = s3dVar.t;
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
        y57 y57Var = this.Q5;
        int i9 = y57Var.D;
        float f5 = 0.0f;
        lc2 lc2Var = this.vb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.M1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.S1) {
                int i11 = this.N6;
                if (!y57Var.O3()) {
                    f7 = 17.0f;
                }
                this.s3 = gl.M(f7) + i11 + this.r3;
                int i12 = this.v0 - this.u3;
                if (this.J) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - gl.M(f6)) - this.W1) - gl.M(17.0f);
                if (this.x7 && this.R8 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.t3 = gl.S1(M, gl.M(9.0f) + this.hb, a3());
            } else {
                if (this.Lb) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.Q5.O3()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.s3 = gl.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.N6;
                    if (!y57Var.O3() && !this.C6 && !this.K) {
                        f7 = 17.0f;
                    }
                    this.s3 = gl.M(f7) + i13 + this.r3;
                }
                int i14 = this.v0 - this.u3;
                if (this.J) {
                    f6 = 9.0f;
                }
                int M3 = i14 - gl.M(f6);
                if (this.x7 && this.R8 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                f79 f79Var = this.O;
                if (!f79Var.p) {
                    i6 = f79Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.t3 = gl.S1(M, gl.M(9.0f) + this.hb, a3());
            }
        } else {
            if (lc2Var.g0) {
                f2 = lc2Var.n0;
                f3 = lc2Var.o0;
                f = lc2Var.q0;
            } else {
                ml mlVar = this.U0;
                float f8 = mlVar.L0;
                float f9 = mlVar.M0;
                f = mlVar.O0;
                f2 = f8;
                f3 = f9;
            }
            this.s3 = f2 + gl.M(5.0f) + this.r3;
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
            M = f3 + f + gl.M(6.0f);
            float M4 = f + gl.M(6.0f);
            w57 w57Var = this.m3;
            if (w57Var == null) {
                i = 0;
            } else {
                i = -w57Var.b();
            }
            this.t3 = gl.S1(M4, i - gl.M(4.0f), a3()) + f3;
            z = false;
        }
        this.s3 += getExtraTextX();
        y57 y57Var2 = this.Q5;
        if (y57Var2 != null && (i2 = y57Var2.D) != 0 && i2 != 24 && !y57Var2.v3() && !this.Q5.q4()) {
            if (z && h2()) {
                this.t3 -= (1.0f - a3()) * (gl.M(16.0f) + this.s0.r);
            }
            if (z) {
                gc2 gc2Var = this.s0;
                if (gc2Var != null) {
                    i4 = gc2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = gl.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            w57 w57Var2 = this.m3;
            if (w57Var2 != null) {
                i10 = gl.M(4.0f) + w57Var2.c(lc2Var);
            }
            this.r0 = (int) ((f10 + gl.V1(a3(), i10, gl.M(6.0f))) - lc2Var.k0);
        }
        y57 y57Var3 = this.Q5;
        if (y57Var3 != null && y57Var3.D == 17) {
            float f11 = this.t3;
            kc2 kc2Var = this.x2;
            if (kc2Var != null) {
                f5 = kc2Var.q;
            }
            this.t3 = f11 + f5;
        }
    }

    public final boolean T() {
        return tc4.H(this.a6).l(getFilename());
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
        lc2 lc2Var = this.vb;
        f79 f79Var = this.O;
        if (z) {
            if (!this.Q5.O3()) {
                qj7 qj7Var = pqb.E3;
                if (I3()) {
                    v0 = pqb.v0(pqb.kd, this.dc);
                } else {
                    if (z3) {
                        i = pqb.Fb;
                    } else {
                        i = pqb.kd;
                    }
                    v0 = pqb.v0(i, this.dc);
                }
                qj7Var.a(v0);
                if (I3()) {
                    f7 = (getPhotoBottom() + this.w0) - gl.M(9.0f);
                } else {
                    if (!this.G && !this.F) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - gl.M(f6)) + f3;
                    if (this.Lb && !v2()) {
                        if (this.K) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (f79Var.i(lc2Var.L1) + gl.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.Q5.r1) {
                    i2 = gl.M(11.0f);
                }
                jf0.w(qj7Var, f4 + i2, f7 - gl.M(12.0f));
                qj7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, qj7Var.getBounds().centerX(), qj7Var.getBounds().centerY());
                }
                qj7Var.draw(canvas);
                qj7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.Q5.O3()) {
            if (!this.Q5.r1) {
                i2 = gl.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (I3()) {
                M = (getPhotoBottom() + this.w0) - gl.M(21.5f);
            } else {
                if (!this.G && !this.F) {
                    f12 = 20.5f;
                }
                M = (f - gl.M(f12)) + f3;
                if (this.Lb) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * f79Var.i(lc2Var.L1);
                }
            }
            RectF rectF = this.c4;
            rectF.set(f11, M, gl.M(14.0f) + f11, gl.M(14.0f) + M);
            int alpha = pqb.b2.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            pqb.b2.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, gl.M(1.0f), gl.M(1.0f), pqb.b2);
            pqb.b2.setAlpha(alpha);
            Drawable b2 = b2("drawableMsgError");
            jf0.w(b2, f11 + gl.M(6.0f), M + gl.M(2.0f));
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
            TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(j));
            if (X1 != null) {
                return cec.r(X1);
            }
            return null;
        } else if (i < 0 && (M0 = ce7.s1(i2).M0(Long.valueOf(-j))) != null) {
            return M0.title;
        } else {
            return null;
        }
    }

    public final void T2(int i, int i2) {
        q57 q57Var = this.M;
        float f = q57Var.p;
        float f2 = q57Var.r;
        this.Ed = f - f2;
        this.Fd = f2;
        this.Gd = (int) q57Var.q;
        this.Hd = (int) ((i * q57Var.s) / (i2 / 1000.0f));
    }

    public final void T3() {
        TLRPC.Chat chat;
        if (this.Q5 != null) {
            int i = this.a6;
            ce7 s1 = ce7.s1(i);
            TLRPC.MessageFwdHeader messageFwdHeader = this.Q5.k.fwd_from;
            long e = pdc.h(i).e();
            if (messageFwdHeader != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel) && (y57.B0(this.Q5.k) == e || y57.B0(this.Q5.k) == 1271266957)) {
                this.xa = ce7.s1(i).M0(Long.valueOf(messageFwdHeader.from_id.channel_id));
                return;
            }
            if (messageFwdHeader != null) {
                if (y57.B0(this.Q5.k) == 489000) {
                    long n = fg3.n(messageFwdHeader.from_id);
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
                } else if ((messageFwdHeader.from_id instanceof TLRPC.TL_peerUser) && (messageFwdHeader.imported || y57.B0(this.Q5.k) == e)) {
                    this.wa = s1.X1(Long.valueOf(messageFwdHeader.from_id.user_id));
                    return;
                }
            }
            if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.saved_from_name) && (messageFwdHeader.imported || y57.B0(this.Q5.k) == e)) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                this.wa = tL_user;
                tL_user.first_name = messageFwdHeader.saved_from_name;
            } else if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name) && (messageFwdHeader.imported || y57.B0(this.Q5.k) == e)) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                this.wa = tL_user2;
                tL_user2.first_name = messageFwdHeader.from_name;
            } else {
                long B0 = y57.B0(this.Q5.k);
                long Z0 = this.Q5.Z0();
                TLRPC.Chat chat2 = null;
                if (fg3.y(Z0)) {
                    chat = s1.M0(Long.valueOf(-Z0));
                } else {
                    chat = null;
                }
                if (fg3.y(B0)) {
                    chat2 = s1.M0(Long.valueOf(-B0));
                }
                if (fg3.B(y57.B0(this.Q5.k))) {
                    if (this.Q5.O3()) {
                        this.wa = pdc.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat a1 = s1.a1(Integer.valueOf((int) (y57.B0(this.Q5.k) & 4294967295L)));
                    if (a1 != null) {
                        this.wa = s1.X1(Long.valueOf(a1.user_id));
                    }
                } else if (fg3.D(Z0) && (!this.Q5.k.post || (chat != null && chat.signature_profiles))) {
                    this.wa = s1.X1(Long.valueOf(Z0));
                } else if (this.Q5.k.post && chat2 != null && !chat2.signature_profiles) {
                    this.xa = chat2;
                } else if (fg3.y(Z0)) {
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
        ec2 ec2Var;
        yb2 yb2Var;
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
                if (motionEvent.getAction() == 1 && this.W2 && (yb2Var = this.fb) != null) {
                    if (this.S6) {
                        TLRPC.User user = this.Ga;
                        if (user != null && user.bot_inline_placeholder == null) {
                            yb2Var.u0(this, user.id);
                        } else {
                            String p = cec.p(user);
                            yb2 yb2Var2 = this.fb;
                            if (p == null) {
                                p = this.Q5.k.via_bot_name;
                            }
                            yb2Var2.g0(p);
                        }
                    } else {
                        TLRPC.User user2 = this.wa;
                        if (user2 != null) {
                            yb2Var.W(this, user2, motionEvent.getX(), P1(motionEvent));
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
                                ec2Var = this;
                                yb2Var.T1(ec2Var, chat2, i, this.h1, this.i1, false);
                                ec2Var.V2.setState(StateSet.NOTHING);
                                ec2Var.W2 = false;
                                return ec2Var.W2;
                            }
                        }
                    }
                }
                ec2Var = this;
                ec2Var.V2.setState(StateSet.NOTHING);
                ec2Var.W2 = false;
                return ec2Var.W2;
            }
            ec2Var = this;
            return ec2Var.W2;
        }
        this.W2 = false;
        return false;
    }

    public final void U0(Canvas canvas, float f) {
        int i;
        if (this.R8 == 3) {
            int M = gl.M(32.0f);
            if (this.n7 != null) {
                this.e9 -= gl.M(18.0f);
                M += gl.M(18.0f);
            }
            float f2 = this.d9;
            float f3 = this.e9 + M;
            RectF rectF = this.c4;
            rectF.set(f2, this.e9, gl.M(32.0f) + f2, f3);
            C();
            int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            String str = "paintChatActionBackground";
            if (i2 != 0) {
                int alpha = c2("paintChatActionBackground").getAlpha();
                c2("paintChatActionBackground").setAlpha((int) (alpha * f));
                canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), c2("paintChatActionBackground"));
                c2("paintChatActionBackground").setAlpha(alpha);
            } else {
                float M2 = gl.M(16.0f);
                float M3 = gl.M(16.0f);
                if (this.U8) {
                    str = "paintChatActionBackgroundSelected";
                }
                canvas.drawRoundRect(rectF, M2, M3, c2(str));
            }
            if (i2()) {
                if (i2 != 0) {
                    int alpha2 = pqb.h2.getAlpha();
                    pqb.h2.setAlpha((int) (alpha2 * f));
                    canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), pqb.h2);
                    pqb.h2.setAlpha(alpha2);
                } else {
                    canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), pqb.h2);
                }
            }
            Drawable P0 = pqb.P0("drawableCommentSticker");
            if (v2()) {
                Drawable drawable = this.Xc;
                if (drawable == null) {
                    drawable = P0.getConstantState().newDrawable().mutate();
                    this.Xc = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.Ta, this.dc), PorterDuff.Mode.SRC_IN));
                P0 = this.Xc;
            }
            jf0.w(P0, this.d9 + gl.M(4.0f), this.e9 + gl.M(4.0f));
            if (i2 != 0) {
                P0.setAlpha((int) (f * 255.0f));
                P0.draw(canvas);
                P0.setAlpha(255);
            } else {
                P0.draw(canvas);
            }
            if (this.n7 != null) {
                TextPaint textPaint = pqb.E2;
                if (v2()) {
                    i = pqb.Ta;
                } else {
                    i = pqb.Od;
                }
                textPaint.setColor(pqb.v0(i, this.dc));
                pqb.E2.setAlpha((int) (f * 255.0f));
                lc2 lc2Var = this.vb;
                if (lc2Var.V) {
                    if (lc2Var.W != null) {
                        canvas.save();
                        pqb.E2.setAlpha((int) ((1.0d - lc2Var.L1) * 255.0d * f));
                        canvas.translate(this.d9 + ((gl.M(32.0f) - lc2Var.Y) / 2), this.e9 + gl.M(30.0f));
                        lc2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    pqb.E2.setAlpha((int) (lc2Var.L1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.d9 + ((gl.M(32.0f) - this.v7) / 2), this.e9 + gl.M(30.0f));
                this.n7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final float U1(boolean z) {
        t43 t43Var;
        float f = this.wd;
        y57 y57Var = this.Q5;
        if (y57Var != null && !y57Var.O3()) {
            int i = 0;
            if (z) {
                if (!this.n1) {
                    if (this.o1) {
                        t43Var = t43.i;
                    }
                } else {
                    t43Var = t43.g;
                }
                this.r1 = (int) Math.ceil(t43Var.getInterpolation(this.p1) * gl.M(35.0f));
                if (this.Q5.D == 36) {
                    if (gl.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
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
                return (gl.M(71 - i) * this.Z6) + f;
            }
        }
        return f;
    }

    public final int U2(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.U2(int):int");
    }

    public final void U3() {
        Window window;
        if (this.Ab == null) {
            Activity X = gl.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                l34 l34Var = new l34(window, new td1(this, (byte) 24));
                this.Ab = l34Var;
                if (this.O0) {
                    l34Var.a();
                }
            }
        }
        l34 l34Var2 = this.Ab;
        if (l34Var2 != null) {
            l34Var2.i();
        }
    }

    public final boolean V(MotionEvent motionEvent) {
        yb2 yb2Var;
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
                if (motionEvent.getAction() == 1 && this.c3 && (yb2Var = this.fb) != null && (user = this.wa) != null) {
                    Drawable drawable = this.Da.f[0];
                    if (drawable instanceof vl) {
                        document = ((vl) drawable).e;
                    } else {
                        document = null;
                    }
                    yb2Var.z(this, user, document, this.Ca);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.V0(android.graphics.Canvas, float):void");
    }

    public final ImageReceiver V1(int i) {
        TLRPC.PollAnswer pollAnswer;
        oj8 oj8Var;
        oj8 oj8Var2;
        y57 y57Var = this.Q5;
        if (y57Var != null && y57Var.D == 17) {
            if (i == -2) {
                kc2 kc2Var = this.x2;
                if (kc2Var != null && (oj8Var2 = kc2Var.m) != null) {
                    return oj8Var2.b;
                }
                return null;
            } else if (i == -3) {
                kc2 kc2Var2 = this.x2;
                if (kc2Var2 != null && (oj8Var = kc2Var2.n) != null) {
                    return oj8Var.b;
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
                        dc2 dc2Var = (dc2) obj;
                        mj8 mj8Var = dc2Var.x;
                        if (mj8Var != null && (pollAnswer = dc2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return mj8Var.c;
                        }
                    }
                }
            }
        }
        fe5 fe5Var = this.X5;
        if (fe5Var != null) {
            ArrayList arrayList2 = fe5Var.c;
            de5 de5Var = fe5Var.b;
            if (de5Var != null && i >= 0 && i < de5Var.a.size()) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) fe5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((ee5) arrayList2.get(i3)).G == messageExtendedMedia) {
                        return ((ee5) arrayList2.get(i3)).f;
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
        lc2 lc2Var = this.vb;
        if (O3) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.N6 + lc2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + gl.M(11.0f) + currentBackgroundLeft2;
            this.o0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.N6 + lc2Var.h0);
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
                M = gl.M(f);
            }
            extraTextX = currentBackgroundLeft + M + getExtraTextX();
            this.o0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.T1) {
            this.o0 = gl.M(11.0f) + extraTextX;
            int M3 = gl.M(14.0f) + this.hb;
            this.u0 = M3;
            StaticLayout staticLayout = this.g2;
            if (staticLayout != null) {
                this.u0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.U1) {
            int M4 = gl.M(14.0f) + this.hb;
            this.u0 = M4;
            StaticLayout staticLayout2 = this.g2;
            if (staticLayout2 != null) {
                this.u0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.Q5.D == 19) {
            this.u0 = gl.M(6.0f) + this.hb;
            if (!this.Q5.N3()) {
                this.o0 = getCurrentBackgroundLeft();
            } else {
                this.o0 -= gl.M(4.0f);
            }
        } else {
            int M5 = gl.M(8.0f) + this.hb;
            this.u0 = M5;
            y57 y57Var = this.Q5;
            float f4 = 2.0f;
            if (y57Var.D == 36) {
                if (this.w1 && this.m3 != null && R2()) {
                    this.u0 = ck9.w(7.0f, this.m3.b(), this.u0);
                } else {
                    pn9 pn9Var = this.Q5.y2;
                    if (pn9Var != null && pn9Var.X()) {
                        int i3 = this.u0;
                        if (this.hb <= 0) {
                            f4 = -3.0f;
                        }
                        this.u0 = gl.M(f4) + i3;
                    }
                }
            } else {
                if (y57Var.E2 && (i = kha.U0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += gl.M(f4);
                    this.u0 = M5;
                }
                if (this.Q5.E2 && this.hb > 0) {
                    this.u0 = gl.M(5.0f) + M5;
                }
            }
        }
        if (this.Q5.q4()) {
            this.q0 = gl.M(14.0f) + this.u0;
        } else {
            boolean z2 = this.v1;
            int i4 = this.u0;
            if (z2) {
                this.q0 = gl.M(10.0f) + i4;
                this.u0 = ck9.w(13.0f, this.W1, this.u0);
                if (this.u2 && !this.U1 && !this.Q5.v3()) {
                    this.u0 = gl.M(44.0f) + this.u0;
                }
            } else {
                this.q0 = gl.M(10.0f) + this.Q5.V5(lc2Var) + i4;
            }
        }
        if (this.v1) {
            M2 = gl.M(10.0f) + this.Q5.V5(lc2Var) + this.u0;
        } else {
            int i5 = this.q0 + this.W1;
            if (this.u2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int M6 = gl.M(f2) + i5;
            if (this.W1 <= 0) {
                f3 = -8.0f;
            }
            M2 = gl.M(f3) + M6;
        }
        this.r0 = M2;
        this.p0 = this.o0;
        if (this.Q5.x2 != 0.0f && this.Q7 != null) {
            int M7 = this.b7 - gl.M(31.0f);
            y57 y57Var2 = this.Q5;
            int i6 = M7 - y57Var2.v2;
            if (!this.c7) {
                int i7 = this.N9;
                if (y57Var2.O3()) {
                    i2 = 20;
                }
                i6 = km8.B(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.o0 = (i6 - getExtraTimeX()) + this.o0;
            }
        }
    }

    public final void V3(y57 y57Var) {
        boolean z;
        boolean z2;
        String C;
        int i = 0;
        this.B8 = false;
        if (y57Var.D == 9 && this.M1 == 1 && !this.O1 && this.L == null && this.M == null) {
            TLRPC.Document F0 = y57Var.F0();
            int i2 = this.a6;
            ep3 ep3Var = xg8.a;
            if (!ce7.s1(i2).l4.D0.f && F0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(F0.mime_type) || ((C = tc4.C(F0)) != null && C.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = F0.size;
                    if (j > 0 && j <= 2097152 && !xg8.c.containsKey(Long.valueOf(F0.id))) {
                        if (this.A8 == null) {
                            this.A8 = new vg8();
                        }
                        this.H8 = this.b7 - gl.M(11.0f);
                        sg8 sg8Var = (sg8) xg8.b.get(Long.valueOf(F0.id));
                        if (sg8Var != null) {
                            try {
                                this.F8 = this.A8.f(sg8Var, this.H8);
                                z = true;
                            } catch (Throwable th) {
                                yc4.g(th, true);
                                long j2 = F0.id;
                                xg8.b.remove(Long.valueOf(j2));
                                xg8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.H8;
                            Paint paint = vg8.B;
                            this.F8 = Math.round((i3 * 7.0f) / 5.0f);
                            e3(y57Var);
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
                            i = gl.M(6.0f);
                        }
                        this.hb += this.F8 + i;
                        this.B8 = true;
                    }
                }
            }
        }
    }

    public final boolean W(defpackage.y57 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.W(y57):boolean");
    }

    public final void W0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.W0(android.graphics.Canvas):void");
    }

    public final float W1(int i) {
        dc2 dc2Var;
        if (i >= 0) {
            ArrayList arrayList = this.Q4;
            if (i < arrayList.size()) {
                int i2 = ((dc2) arrayList.get(i)).b;
                int i3 = this.hb;
                float f = i2 + i3;
                lc2 lc2Var = this.vb;
                if (lc2Var.u2) {
                    float f2 = lc2Var.L1;
                    f += ((1.0f - f2) * lc2Var.v2) + (i3 * f2);
                    if (this.Q5.m5()) {
                        f -= this.hb;
                    }
                }
                if (lc2Var.x0) {
                    f += lc2Var.k0;
                }
                return f + dc2Var.c + gl.M(13.0f);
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
        oj8 oj8Var;
        oj8 oj8Var2;
        y57 y57Var = this.Q5;
        if (y57Var != null) {
            vb2 vb2Var = this.cc;
            if (vb2Var != null && vb2Var.rewindCount != 0 && vb2Var.rewindByBackSeek) {
                y57Var.b0 = vb2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.Q5.S3()) {
                kc2 kc2Var = this.x2;
                if (kc2Var != null && (oj8Var2 = kc2Var.m) != null) {
                    oj8Var2.p(true);
                }
                kc2 kc2Var2 = this.x2;
                if (kc2Var2 != null && (oj8Var = kc2Var2.n) != null) {
                    oj8Var.p(true);
                }
            }
            byte b = this.M1;
            ub2 ub2Var = this.D4;
            double d4 = 0.0d;
            int i = 0;
            if (b == 4) {
                if (ub2Var != null) {
                    ub2Var.a();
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
                km m = this.U0.m();
                if (m != null) {
                    y57 y57Var2 = this.Q5;
                    int i2 = m.d[4] / 1000;
                    y57Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = y57Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !y57Var2.l5() && y57.K4(this.Q5.k) && m.s()) {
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
                    String h0 = gl.h0((int) d3, false, false);
                    this.C3 = (int) Math.ceil(pqb.C2.measureText(h0));
                    this.x3 = new StaticLayout(h0, pqb.C2, this.C3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.M4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Lb;
            i1a i1aVar = this.E4;
            if (z3) {
                if (this.C4) {
                    if (!i1aVar.f) {
                        i1aVar.f(true, this.Q5.b0);
                    }
                } else {
                    if (!ub2Var.e) {
                        ub2Var.g(this.Q5.b0);
                        ub2Var.q = this.Q5.g0;
                    }
                    ub2Var.a();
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
                    String h02 = gl.h0((int) d2, true, false);
                    this.N4 = (int) Math.ceil(pqb.T2.measureText(h02));
                    this.L4 = new StaticLayout(h02, pqb.T2, this.N4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
                    if (!i1aVar.f) {
                        i1aVar.f(true, this.Q5.b0);
                    }
                    z = true;
                } else {
                    if (!ub2Var.e) {
                        ub2Var.g(this.Q5.b0);
                        ub2Var.q = this.Q5.g0;
                    }
                    ub2Var.i(this.Q5);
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
                        String h03 = gl.h0((int) d, true, false);
                        this.N4 = (int) Math.ceil(pqb.N2.measureText(h03));
                        this.L4 = new StaticLayout(h03, pqb.N2, this.N4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double L0 = this.Q5.L0();
                    if (MediaController.z().H(this.Q5)) {
                        i = this.Q5.i0;
                    }
                    double d5 = i;
                    if (this.M4 != d5) {
                        this.M4 = d5;
                        this.L4 = new StaticLayout(gl.l0(i, (int) L0), pqb.N2, (int) Math.ceil(pqb.N2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                    z2 = z;
                }
                if (z2) {
                    invalidate();
                }
            }
        }
    }

    public final boolean X(MotionEvent motionEvent) {
        byte b;
        q57 q57Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!w2() || this.Q5.D == 16) && (((b = this.M1) != 5 && b != 1) || (q57Var = this.M) == null || (q57Var.l & 4) != 0)) {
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
                    y57 y57Var = this.Q5;
                    if (y57Var.D == 16) {
                        boolean I4 = y57Var.I4();
                        int i4 = this.S3;
                        if (x >= i4) {
                            if (sc6.a0) {
                                M = 0;
                            } else {
                                M = this.b7 - gl.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!I4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= gl.M(i + 30) + i5 && P1 >= this.T3 - gl.M(14.0f)) {
                                if (P1 <= gl.M(50.0f) + this.T3) {
                                    this.Z3 = true;
                                    this.L2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.S3;
                                        if (sc6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.b7 - gl.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!I4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = gl.M(i2) + i7;
                                        Drawable[] drawableArr2 = pqb.G4;
                                        int w = dp1.w(2, M3, drawableArr2[I4 ? 1 : 0]);
                                        int i8 = dp1.i(2, this.T3, drawableArr2[I4 ? 1 : 0]);
                                        drawableArr[0].setBounds(w - gl.M(20.0f), i8 - gl.M(20.0f), gl.M(20.0f) + w, gl.M(20.0f) + i8);
                                        drawableArr[0].setHotspot(x, P1);
                                        drawableArr[0].setState(this.N2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.S3 - gl.M(20.0f)) {
                        if (x <= gl.M(20.0f) + this.S3 && P1 >= this.T3 - gl.M(4.0f)) {
                            if (P1 <= gl.M(30.0f) + this.T3) {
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

    public final void X0(Canvas canvas) {
        float f;
        ec2 ec2Var;
        Canvas canvas2;
        if (this.wc || this.xc) {
            q57 q57Var = this.M;
            if (q57Var == null || (q57Var.c == 0 && q57Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                Kd.setColor(compactHeaderColor);
                Ld.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                if (this.J) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float M = gl.M(f);
                if (this.wc) {
                    ec2Var = this;
                    canvas2 = canvas;
                    ec2Var.Z0(canvas2, this.uc, compactLeft, M, compactHeaderColor);
                    M += gl.M(24.0f);
                } else {
                    ec2Var = this;
                    canvas2 = canvas;
                }
                if (ec2Var.xc) {
                    ec2Var.Z0(canvas2, ec2Var.vc, compactLeft, M, compactHeaderColor);
                }
            }
        }
    }

    public final float X1(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.Q4;
            if (i < arrayList.size()) {
                int i2 = ((dc2) arrayList.get(i)).b;
                int i3 = this.hb;
                float f = i2 + i3;
                lc2 lc2Var = this.vb;
                if (lc2Var.u2) {
                    float f2 = lc2Var.L1;
                    f += ((1.0f - f2) * lc2Var.v2) + (i3 * f2);
                    if (this.Q5.m5()) {
                        f -= this.hb;
                    }
                }
                if (lc2Var.x0) {
                    f += lc2Var.k0;
                }
                return f - gl.M(13.0f);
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

    public final boolean Y(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.Y(android.view.MotionEvent):boolean");
    }

    public final int Y1(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((dc2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public yra Y2() {
        return yra.e(this);
    }

    public final void Y3() {
        y57 y57Var;
        int i;
        float f;
        int i2;
        float f2;
        int i3;
        if (!this.Q5.N5()) {
            return;
        }
        f79 f79Var = this.O;
        if (!f79Var.p) {
            q57 q57Var = this.M;
            if (q57Var != null) {
                int i4 = q57Var.l;
                if ((i4 & 8) == 0 || (i4 & 1) == 0) {
                    return;
                }
            }
            y57 y57Var2 = this.Q5;
            int i5 = 0;
            if (y57Var2.D != 19 && !y57Var2.G2() && !this.Q5.M2()) {
                float f3 = 11.0f;
                if (this.Q5.O3()) {
                    f79Var.b = gl.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Lb) {
                    int M = gl.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.K) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    int M2 = gl.M(gl.V1(getVideoTranscriptionProgress(), 0, i3)) + M;
                    f79Var.b = M2;
                    f79Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * gl.M(9.0f)));
                } else {
                    int M3 = gl.M((this.C6 || !this.K) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    f79Var.b = M3;
                    if (this.C6) {
                        f79Var.b = M3 - gl.M(9.0f);
                    }
                }
            } else if (this.Q5.O3()) {
                f79Var.b = (getMeasuredWidth() - f79Var.o) - gl.M(16.0f);
            } else {
                f79Var.b = getCurrentBackgroundLeft();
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
                f79Var.b = (int) (compactLeft - f2);
            }
            if (!this.Q5.O3() && this.M != null && !v2()) {
                float f4 = f79Var.b;
                if (b3()) {
                    i2 = 48;
                } else {
                    i2 = 0;
                }
                f79Var.b = (int) (f4 - (gl.M(64 - i2) * this.Z6));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - gl.M(10.0f)) - f79Var.m;
            f79Var.c = backgroundDrawableBottom;
            if (this.x7) {
                if (v2()) {
                    i5 = getCommentButtonHeight();
                } else {
                    if (this.Q5.D == 29 && f2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i5 = gl.M(f);
                }
            }
            int i6 = backgroundDrawableBottom - i5;
            f79Var.c = i6;
            if (this.c7 && (!this.F9 || !this.R1 || this.M1 != 3)) {
                f79Var.c = i6 - gl.M(16.0f);
            }
            if (this.Q5.D != 9 && !R2() && this.m3 != null && (((i = (y57Var = this.Q5).D) != 2 && i != 17 && (!y57Var.N3() || !this.F9 || this.O1)) || ((this.M != null && this.L != null) || this.Q5.D == 29))) {
                f79Var.c -= gl.M(14.0f);
            }
            f79Var.c += f79Var.k;
        }
    }

    public final boolean Z(MotionEvent motionEvent) {
        fg8 J1;
        yb2 yb2Var = this.fb;
        if (yb2Var == null) {
            J1 = null;
        } else {
            J1 = yb2Var.J1();
        }
        fg8 fg8Var = J1;
        int i = 0;
        if (this.Q5 != null) {
            ml mlVar = this.U0;
            if (mlVar.E() && fg8Var != null && !this.Q5.s4() && !this.Q5.G2() && ((!y57.K4(this.Q5.k) || this.H5) && !this.Lb && !this.Q5.J2() && ((!this.Q5.U2() || y57.t3(this.Q5.k)) && !this.Q5.l5()))) {
                y57 y57Var = this.Q5;
                yra yraVar = this.da;
                if (yraVar != null) {
                    Integer num = (Integer) yraVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return fg8Var.b(motionEvent, this, mlVar, y57Var, i);
            }
        }
        return false;
    }

    public final void Z0(Canvas canvas, zb2 zb2Var, float f, float f2, int i) {
        int i2;
        int intrinsicWidth;
        int intrinsicHeight;
        boolean z;
        int M = gl.M(16.0f);
        RectF rectF = zb2Var.d;
        ImageReceiver imageReceiver = zb2Var.b;
        boolean z2 = zb2Var.a;
        float f3 = M;
        rectF.set(f, f2, zb2Var.j + f, f2 + f3);
        canvas.save();
        float a = zb2Var.e.a(0.02f);
        RectF rectF2 = zb2Var.d;
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        int p1 = pqb.p1(0.15f, i);
        hf0 hf0Var = zb2Var.k;
        if (hf0Var == null) {
            zb2Var.l = p1;
            hf0 Y = pqb.Y(p1, 6, 6);
            zb2Var.k = Y;
            Y.setCallback(this);
        } else if (zb2Var.l != p1) {
            zb2Var.l = p1;
            pqb.F1(hf0Var, p1, true);
        }
        zb2Var.k.setBounds((int) (rectF2.left - gl.M(6.0f)), (int) (rectF2.top - gl.M(4.0f)), (int) (rectF2.right + gl.M(6.0f)), (int) (rectF2.bottom + gl.M(4.0f)));
        zb2Var.k.draw(canvas);
        if (!z2) {
            yb2 yb2Var = this.fb;
            if (yb2Var != null && yb2Var.k1(this, 0)) {
                z = true;
            } else {
                z = false;
            }
            a1(canvas, zb2Var, i, z);
        }
        if (this.Ac == null) {
            this.Ac = getContext().getResources().getDrawable(2131232340).mutate();
        }
        if (z2) {
            i2 = pqb.v0(pqb.Fd, this.dc);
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
        float M2 = f + f3 + gl.M(6.0f);
        if (zb2Var.f != null) {
            Kd.setColor(i2);
            Y0(canvas, zb2Var.f, M2, f2);
            Kd.setColor(i);
            M2 += gl.M(4.0f) + N1(zb2Var.f);
        }
        if (zb2Var.i) {
            imageReceiver.i0(M2, f2, f3, f3);
            imageReceiver.setAlpha(1.0f);
            imageReceiver.h(canvas, null);
            M2 += gl.M(5.0f) + M;
        }
        StaticLayout staticLayout = zb2Var.g;
        if (staticLayout != null) {
            if (z2) {
                staticLayout.getPaint().setColor(en2.k(pqb.p1(0.7f, i2), pqb.v0(pqb.ua, this.dc)));
            }
            Y0(canvas, zb2Var.g, M2, f2);
            if (z2) {
                zb2Var.g.getPaint().setColor(i);
            }
            M2 += gl.M(4.0f) + N1(zb2Var.g);
        }
        if (zb2Var.h != null) {
            canvas.save();
            canvas.translate(M2 - zb2Var.h.getLineLeft(0), ((M - zb2Var.h.getHeight()) / 2.0f) + f2);
            if (z2) {
                zb2Var.h.draw(canvas);
            } else {
                StaticLayout staticLayout2 = zb2Var.h;
                AtomicReference atomicReference = this.Bc;
                ArrayList arrayList = this.gc;
                zra.h(this, this.n0, i, -gl.M(2.0f), atomicReference, 0, staticLayout2, arrayList, canvas, false);
                gm.drawAnimatedEmojis(canvas, zb2Var.h, this.Oa, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, L1(2, i));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final void Z2(y57 y57Var) {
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
        t57 t57Var;
        TLRPC.Chat M0;
        y57 primaryMessageObject = getPrimaryMessageObject();
        long Z0 = y57Var.Z0();
        boolean z5 = y57Var.r1;
        int i4 = this.a6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                TLRPC.User X12 = ce7.s1(y57Var.K1).X1(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (X12 == null) {
                    replace = null;
                } else {
                    replace = cec.r(X12);
                }
            } else {
                TLRPC.Message message2 = y57Var.k;
                if (message2.post_author != null) {
                    if (this.k6 && y57Var.Z0() == y57.B0(y57Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = y57Var.k.post_author.replace("\n", "");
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
                                replace = sc6.M0(2131748966, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", sc6.D0().B0().format(date), sc6.D0().o0().format(date));
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + sc6.M0(2131748966, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!y57Var.O3() && Z0 > 0 && y57Var.k.post && (X1 = ce7.s1(i4).X1(Long.valueOf(Z0))) != null) {
                        replace = uv2.m(0, X1.first_name, X1.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (y57.B0(y57Var.k) < j && (M0 = ce7.s1(i4).M0(Long.valueOf(-y57.B0(y57Var.k)))) != null && M0.signature_profiles && (y57Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.Q5.p3()) {
            ce7.s1(i4).X1(Long.valueOf(Z0));
        }
        boolean x2 = y57Var.x2();
        if (!y57Var.r1 && !y57Var.k.edit_hide) {
            if (this.M != null && (t57Var = this.L) != null && !t57Var.d.isEmpty()) {
                this.wb = false;
                x2 = ((y57) this.L.d.get(0)).x2();
                if (!((y57) this.L.d.get(0)).k.edit_hide) {
                    int size = this.L.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        y57 y57Var2 = (y57) this.L.d.get(i6);
                        if ((y57Var2.k.flags & 32768) != 0 || y57Var2.Y2()) {
                            this.wb = true;
                            break;
                        }
                    }
                }
            } else {
                if ((y57Var.k.flags & 32768) == 0 && !y57Var.Y2()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.wb = z4;
            }
        } else {
            this.wb = false;
        }
        y57 y57Var3 = this.Q5;
        boolean z6 = this.wb;
        t57 t57Var2 = this.L;
        if (t57Var2 != null) {
            ArrayList arrayList = t57Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                y57 y57Var4 = (y57) arrayList.get(i7);
                if (y57Var4 != null && (message = y57Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = y57Var.k.edit_date;
        }
        String N3 = N3(y57Var3, y57Var, z6, i);
        if (this.Q5.k.video_processing_pending) {
            N3 = sc6.a0(null, null, 2131745566, N3);
        }
        if (replace != null) {
            TLRPC.Message message3 = y57Var.k;
            if (message3.via_business_bot_id != j) {
                this.R9 = me4.o(N3, ", ");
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
        TLRPC.MessageMedia n1 = y57.n1(this.Q5.k);
        if ((n1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) n1).game_outcome != null) {
            TLRPC.MessageMedia n12 = y57.n1(this.Q5.k);
            if ((n12 instanceof TLRPC.TL_messageMediaDice) && (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) n12).game_outcome) != null) {
                j5 = tL_messages_emojiGameOutcome.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", b2b.J0(j5), "  ", this.R9);
            this.R9 = concat;
            this.R9 = b2b.R0(concat, 0.55f, gl.M(-0.33f), 1.05f);
        }
        if (y57.B0(this.Q5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            CharSequence concat2 = TextUtils.concat("⭐️", gl.p0((int) j2, 0), "  ", this.R9);
            this.R9 = concat2;
            this.R9 = b2b.X0(false, concat2, 0.8f, null, gl.M(-0.33f), 0.94f);
        }
        TLRPC.Message message4 = this.Q5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.R9 = TextUtils.concat(sc6.M0(2131748240, null), ", ", this.R9);
            } else if (i3 == 15724800) {
                this.R9 = TextUtils.concat(sc6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.R9);
            } else if (i3 == 7862400) {
                this.R9 = TextUtils.concat(sc6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.R9);
            } else if (i3 == 2592000) {
                this.R9 = TextUtils.concat(sc6.M0(2131748256, null), ", ", this.R9);
            } else if (i3 == 1209600) {
                this.R9 = TextUtils.concat(sc6.M0(2131748272, null), ", ", this.R9);
            } else if (i3 == 604800) {
                this.R9 = TextUtils.concat(sc6.M0(2131748241, null), ", ", this.R9);
            } else if (i3 == 86400) {
                this.R9 = TextUtils.concat(sc6.M0(2131748271, null), ", ", this.R9);
            } else {
                this.R9 = TextUtils.concat(sc6.a0(null, null, 2131748242, Integer.valueOf(i3)), ", ", this.R9);
            }
        }
        TextPaint textPaint = pqb.T2;
        CharSequence charSequence2 = this.R9;
        if (charSequence2 == null) {
            length = 0;
        } else {
            length = charSequence2.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence2, 0, length));
        this.N9 = ceil;
        this.O9 = ceil;
        y57 y57Var5 = this.Q5;
        if ((y57Var5.r1 && y57Var5.k.date == 2147483646) || y57Var5.w1) {
            this.N9 = ceil - gl.M(8.0f);
        }
        yb2 yb2Var = this.fb;
        if (yb2Var != null && yb2Var.N() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = y57Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.sa = sc6.S(null, Math.max(1, message5.views));
            this.ra = (int) Math.ceil(pqb.T2.measureText(S2));
            this.N9 = (int) (this.ra + (((pqb.T2.getTextSize() - gl.M(2.0f)) * pqb.M3.getIntrinsicWidth()) / pqb.M3.getIntrinsicHeight()) + gl.M(10.0f) + this.N9);
        }
        if (y57Var.D == 20) {
            sc6 D0 = sc6.D0();
            TLRPC.MessageMedia messageMedia = y57Var.k.media;
            String a0 = sc6.a0(null, null, 2131747130, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.ma = a0;
            this.la = (int) Math.ceil(pqb.v2.measureText(a0));
        }
        if (this.f6 && this.k6 && ((!this.o6 || this.m6) && x2)) {
            this.va = sc6.S(null, getRepliesCount());
            this.ua = (int) Math.ceil(pqb.T2.measureText(S));
            this.N9 = (int) (this.ua + (((pqb.T2.getTextSize() - gl.M(2.0f)) * pqb.Q3.getIntrinsicWidth()) / pqb.Q3.getIntrinsicHeight()) + gl.M(10.0f) + this.N9);
        } else {
            this.va = null;
        }
        if (this.q6) {
            this.N9 = ck9.w(3.0f, pqb.U3.getIntrinsicWidth(), this.N9);
        }
        if (y57Var.r1) {
            if (y57Var.m4()) {
                this.N9 = gl.M(18.0f) + this.N9;
            } else if (y57Var.n4() && y57Var.k.peer_id.channel_id != j && !y57Var.z4()) {
                this.N9 = gl.M(18.0f) + this.N9;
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
                yb2 yb2Var2 = this.fb;
                if (yb2Var2 != null && yb2Var2.h()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.m0 = new tl(gl.M(14.0f), 23, this, z3);
            }
            if (this.k0 == this.Q5.e1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.m0.g(yv3.g(effect.emoticon), z2);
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
            this.N9 = gl.M(18.0f) + this.N9;
        }
        if (replace != null) {
            int i8 = this.V6;
            if (i8 == 0) {
                i8 = gl.M(1000.0f);
                this.V6 = i8;
            }
            int i9 = i8 - this.N9;
            if (y57Var.O3()) {
                if (y57Var.D == 5) {
                    M = gl.M(20.0f);
                } else {
                    M = gl.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = yv3.m(replace, pqb.T2.getFontMetricsInt(), false, null, 0);
            int ceil2 = (int) Math.ceil(pqb.T2.measureText(m, 0, m.length()));
            this.Q9 = Math.min(ceil2, i9);
            if (ceil2 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, pqb.T2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil2;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (y57Var.k.via_business_bot_id != j) {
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

    public final void Z3(y57 y57Var) {
        String str;
        CharSequence concat;
        int i;
        if (y57Var != null && y57Var.l5()) {
            int i2 = 0;
            if (!y57Var.k4()) {
                concat = null;
            } else {
                TLRPC.Message message = y57Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (y57Var.Y2 == null) {
                        y57Var.Y2 = new SpannableString("v");
                        fn2 fn2Var = new fn2(2131231986, 0);
                        fn2Var.r = -gl.M(3.0f);
                        fn2Var.F = gl.M(13.0f);
                        SpannableString spannableString = y57Var.Y2;
                        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(y57Var.Y2, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(y57Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = dp1.n(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (y57Var.Z2 == null) {
                        y57Var.Z2 = new SpannableString("p");
                        fn2 fn2Var2 = new fn2(2131232568, 0);
                        fn2Var2.r = gl.M(1.0f);
                        fn2Var2.F = gl.M(13.0f);
                        SpannableString spannableString2 = y57Var.Z2;
                        spannableString2.setSpan(fn2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(y57Var.Z2, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(pqb.C2.measureText((String) charSequence));
                    this.C3 = ceil;
                    this.x3 = new StaticLayout(TextUtils.ellipsize(charSequence, pqb.C2, ceil, TextUtils.TruncateAt.END), pqb.C2, this.C3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = pqb.D2;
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
        t57 t57Var = this.L;
        if ((t57Var == null || !t57Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final void a0() {
        oj8 oj8Var;
        oj8 oj8Var2;
        y57 y57Var = this.Q5;
        if (y57Var != null && y57Var.S3()) {
            kc2 kc2Var = this.x2;
            if (kc2Var != null && (oj8Var2 = kc2Var.n) != null) {
                oj8Var2.c();
            }
            kc2 kc2Var2 = this.x2;
            if (kc2Var2 != null && (oj8Var = kc2Var2.m) != null) {
                oj8Var.c();
            }
        }
    }

    public final void a1(Canvas canvas, zb2 zb2Var, int i, boolean z) {
        zb6 zb6Var;
        zb6 zb6Var2;
        zb6 zb6Var3;
        if (!z) {
            if (zb2Var.n && (zb6Var3 = zb2Var.m) != null) {
                zb6Var3.a();
            }
        } else if (!zb2Var.n && (zb6Var = zb2Var.m) != null) {
            zb6Var.c = -1L;
            zb6Var.b = -1L;
        }
        zb2Var.n = z;
        float[] fArr = zb2Var.o;
        RectF rectF = zb2Var.d;
        if (!z && ((zb6Var2 = zb2Var.m) == null || !zb6Var2.d())) {
            zb6 zb6Var4 = zb2Var.m;
            if (zb6Var4 != null) {
                zb6Var4.b = -1L;
                return;
            }
            return;
        }
        zb6 zb6Var5 = zb2Var.m;
        if (zb6Var5 == null) {
            zb6Var5 = new zb6();
            zb2Var.m = zb6Var5;
            zb6Var5.D = true;
            zb6Var5.t = 3.5f;
            zb6Var5.u = 0.5f;
        }
        zb6Var5.g(pqb.p1(0.1f, i), pqb.p1(0.3f, i), pqb.p1(0.3f, i), pqb.p1(1.25f, i));
        Arrays.fill(fArr, gl.M(6.0f));
        RectF rectF2 = gl.P;
        rectF2.set(rectF.left - gl.M(6.0f), rectF.top - gl.M(4.0f), rectF.right + gl.M(6.0f), rectF.bottom + gl.M(4.0f));
        zb2Var.m.e(rectF2);
        zb2Var.m.i(fArr);
        zb2Var.m.x.setStrokeWidth(gl.M(1.0f));
        zb2Var.m.draw(canvas);
        invalidate();
    }

    public final int a2(int i) {
        return pqb.v0(i, this.dc);
    }

    public final float a3() {
        lc2 lc2Var = this.vb;
        boolean z = lc2Var.G1;
        boolean z2 = this.w1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return gl.S1(f2, f, lc2Var.L1);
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
        int i10 = -gl.M(i + 92);
        lc2 lc2Var = this.vb;
        boolean z = lc2Var.x0;
        ub2 ub2Var = this.D4;
        i1a i1aVar = this.E4;
        float f2 = 10.0f;
        if (z && ((b = this.M1) == 3 || b == 7)) {
            int i11 = this.b7;
            float f3 = i11;
            int i12 = (int) ((f3 - lc2Var.l0) + lc2Var.m0);
            int i13 = (int) ((f3 - lc2Var.h0) + lc2Var.i0);
            if (this.Lb && !this.I6) {
                i13 = (int) ((getVideoTranscriptionProgress() * gl.M(8.0f)) + i13);
                i12 += gl.M(8.0f);
            }
            if (lc2Var.l0 == 0.0f && lc2Var.m0 == 0.0f) {
                i12 = i13;
            }
            if (i1aVar != null) {
                if (lc2Var.o1) {
                    int M = (i13 + i10) - ((int) (gl.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f2 = 0.0f;
                    }
                    int M2 = M - gl.M(f2);
                    int M3 = gl.M(30.0f);
                    int i14 = i11 + i10;
                    if (!this.I4) {
                        i8 = -gl.M(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i15 = i14 + i8;
                    int i16 = i12 + i10;
                    if (this.I4) {
                        i9 = -gl.M(34.0f);
                    } else {
                        i9 = 0;
                    }
                    i1aVar.g(M2, M3, i15, i16 + i9);
                } else {
                    int M4 = (i13 + i10) - ((int) (gl.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f2 = 0.0f;
                    }
                    i1aVar.g(M4 - gl.M(f2), gl.M(30.0f), (i11 + i10) - ((int) (gl.M(34.0f) * getUseTranscribeButtonProgress())), (i12 + i10) - ((int) (gl.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (ub2Var != null) {
                int useTranscribeButtonProgress = i13 - ((int) (getUseTranscribeButtonProgress() * gl.M(34.0f)));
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
                ub2Var.h(useTranscribeButtonProgress - gl.M(i6 + i7), gl.M(30.0f));
                return;
            }
            return;
        }
        if (i1aVar != null) {
            boolean z2 = lc2Var.o1;
            int i17 = this.b7 + i10;
            if (z2) {
                int M5 = i17 - ((int) (gl.M(34.0f) * getUseTranscribeButtonProgress()));
                if (this.R1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int M6 = M5 - gl.M(f);
                int M7 = gl.M(30.0f);
                int i18 = this.b7 + i10;
                if (!this.I4) {
                    i4 = -gl.M(34.0f);
                } else {
                    i4 = 0;
                }
                int i19 = i18 + i4;
                if (!this.R1) {
                    f2 = 0.0f;
                }
                int M8 = i19 - gl.M(f2);
                int i20 = this.b7 + i10;
                if (this.I4) {
                    i5 = -gl.M(34.0f);
                } else {
                    i5 = 0;
                }
                i1aVar.g(M6, M7, M8, i20 + i5);
            } else {
                int M9 = i17 - ((int) (gl.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.R1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - gl.M(f2);
                i1aVar.g(M10, gl.M(30.0f), M10, M10);
            }
        }
        if (ub2Var != null) {
            int useTranscribeButtonProgress2 = this.b7 - ((int) (getUseTranscribeButtonProgress() * gl.M(34.0f)));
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
            ub2Var.h(useTranscribeButtonProgress2 - gl.M(i2 + i3), gl.M(30.0f));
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

    public final void b0(boolean z) {
        y57 y57Var;
        boolean z2;
        y57 y57Var2;
        byte[] bArr;
        kc2 kc2Var = this.x2;
        if (kc2Var != null && kc2Var.k != null && (y57Var = this.Q5) != null && y57Var.S3()) {
            TLRPC.MessageMedia m1 = y57.m1(this.Q5);
            boolean z3 = false;
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) m1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            ck8 ck8Var = this.x2.k;
            if (z2) {
                eaa B = eaa.B(this.a6);
                if (this.Q5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + y57Var2.D1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            fm0 fm0Var = ck8Var.f;
            if (fm0Var.f != z3) {
                fm0Var.a(z3, z);
            }
        }
    }

    public final void b1(Canvas canvas, float f) {
        w57 w57Var;
        f79 f79Var;
        Paint paint;
        zb2 zb2Var;
        zb2 zb2Var2;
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
                compactLeft = Math.max(compactLeft, this.s3 + w57Var.c);
            }
            if (this.O1) {
                ml mlVar = this.U0;
                if (mlVar.R0) {
                    compactLeft = Math.max(compactLeft, mlVar.w());
                }
            }
            if (this.w9 && this.h9 != null) {
                compactLeft = Math.max(compactLeft, getCompactLeft() + this.r9);
            }
            if (this.wc && (zb2Var2 = this.uc) != null) {
                compactLeft = Math.max(compactLeft, zb2Var2.d.right);
            }
            if (this.xc && (zb2Var = this.vc) != null) {
                compactLeft = Math.max(compactLeft, zb2Var.d.right);
            }
            if (!this.O.p) {
                compactLeft = Math.max(compactLeft, f79Var.b + f79Var.o);
            }
            if (this.Q5.D != 0 && !this.O1) {
                compactLeft = Math.max(compactLeft, getBackgroundDrawableRight() - gl.M(10.0f));
            }
            if (this.M9 != null) {
                compactLeft = Math.max(compactLeft, this.P9 + this.N9);
            }
            float M = gl.M(8.0f);
            RectF rectF = gl.P;
            rectF.set(M, gl.M(2.0f) + getPaddingTop(), Math.min(compactLeft + M, getMeasuredWidth() - M), getMeasuredHeight() - gl.M(2.0f));
            this.Dd.setColor(pqb.v0(pqb.ua, this.dc));
            this.Dd.setAlpha((int) (paint.getAlpha() * f));
            float M2 = gl.M(kha.U0);
            canvas.drawRoundRect(rectF, M2, M2, this.Dd);
        }
    }

    public final Drawable b2(String str) {
        Drawable drawable;
        kqb kqbVar = this.dc;
        if (kqbVar != null) {
            drawable = kqbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return pqb.P0(str);
    }

    public final boolean b3() {
        y57 y57Var;
        if (!v2()) {
            if (!this.f6 || this.i6 || ((this.H6 && !this.l6) || (y57Var = this.Q5) == null || y57Var.O3() || !this.Q5.j5())) {
                y57 y57Var2 = this.Q5;
                if (y57Var2 == null || y57.B0(y57Var2.k) != 489000) {
                    y57 y57Var3 = this.Q5;
                    if (y57Var3 != null) {
                        if (y57Var3.l2 || y57Var3.k.guestchat_via_from != null) {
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
            rob l2 = getDelegate().l2();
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
                    i2 = this.p0 - gl.M(10.0f);
                } else {
                    boolean z = this.U1;
                    int i4 = this.p0;
                    if (z) {
                        M2 = gl.M(1.0f);
                    } else {
                        M2 = gl.M(1.0f);
                    }
                    i2 = M2 + i4;
                }
                getDelegate().l2().b0(gl.M(10.0f) + i2 + this.a2, this.Y1);
            } else if (c == 1) {
                S3();
                getDelegate().l2().b0((int) this.s3, (int) this.t3);
            } else if (c == 3) {
                t57 t57Var = this.L;
                if (t57Var != null && !t57Var.i) {
                    i = (int) this.s3;
                } else {
                    float f = 12.0f;
                    if (this.Q5.O3()) {
                        i = getExtraTextX() + gl.M(12.0f) + this.N6;
                        if (this.Q5.D == 19) {
                            i -= Math.max(0, (gl.M(14.0f) + (Math.max(this.X7, this.Z7) + i)) - gl.q.x);
                        }
                    } else {
                        boolean z2 = this.C6;
                        int i5 = this.N6;
                        if (z2) {
                            M = gl.M(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.K) {
                                f = 18.0f;
                            }
                            M = gl.M(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = M + extraTextX;
                    }
                }
                int M3 = ((int) (i + this.vb.h0)) - gl.M(1.33f);
                int i6 = this.r0;
                S3();
                rob l22 = getDelegate().l2();
                int M4 = gl.M(10.0f) + M3;
                gc2 gc2Var = this.s0;
                if (gc2Var != null) {
                    i3 = gc2Var.o;
                }
                l22.b0(M4 - i3, gl.M(22.0f) + i6);
            } else {
                getDelegate().l2().b0(this.o0, this.u0);
            }
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        yb2 yb2Var = this.fb;
        if (yb2Var != null) {
            yb2Var.V0(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0(MotionEvent motionEvent) {
        zb2 zb2Var;
        zb2 zb2Var2;
        zb2 zb2Var3;
        zb2 zb2Var4;
        yb2 yb2Var;
        int i;
        ec2 ec2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.wc && !this.xc) {
            if (this.Q7 != null && (yb2Var = this.fb) != null && yb2Var.c0()) {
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
                                postDelayed(new pb2(this, (byte) 3), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            w41 w41Var = this.Sa;
                            if (w41Var != null) {
                                w41Var.c(true);
                                this.Va = x;
                                this.Wa = P1;
                            }
                            x();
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
                                    post(new pb2(this, (byte) 4));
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
                            yb2 yb2Var2 = this.fb;
                            if (z) {
                                if (yb2Var2 != null) {
                                    TLRPC.Chat chat = this.Ha;
                                    if (chat != null) {
                                        yb2Var2.T1(this, chat, this.Q5.k.fwd_from.channel_post, this.h1, this.i1, false);
                                        ec2Var = this;
                                    } else {
                                        ec2Var = this;
                                        TLRPC.User user = ec2Var.Fa;
                                        if (user != null) {
                                            yb2Var2.W(ec2Var, user, ec2Var.h1, ec2Var.i1);
                                        } else if (ec2Var.Ia != null) {
                                            yb2Var2.N0(ec2Var);
                                        }
                                    }
                                }
                            } else {
                                ec2Var = this;
                                if (yb2Var2 != null && (ec2Var.Q5.B2() || ec2Var.Q5.e4() || ec2Var.M7 || ((message = ec2Var.Q5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    ec2Var.fb.H(ec2Var, ec2Var.Q5.N1(), x, P1, false);
                                }
                            }
                        }
                    } else {
                        ec2Var = this;
                        if (motionEvent.getAction() == 3) {
                            ec2Var.e8 = false;
                            ec2Var.f8 = false;
                            hf0 hf0Var3 = ec2Var.Xa;
                            if (hf0Var3 != null) {
                                hf0Var3.setState(new int[0]);
                            }
                            ec2Var.invalidate();
                            w41 w41Var3 = ec2Var.Sa;
                            if (w41Var3 != null) {
                                w41Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= ec2Var.U7 && x <= i) {
                                float f2 = ec2Var.V7;
                                if (P1 >= f2 && P1 <= f2 + ec2Var.W7) {
                                    if (ec2Var.Xa != null && ec2Var.g8) {
                                        if (Math.sqrt(Math.pow((ec2Var.getY() + P1) - ec2Var.j8, 2.0d) + Math.pow(x - ec2Var.i8, 2.0d)) > 0.75d) {
                                            ec2Var.g8 = false;
                                        }
                                    }
                                }
                            }
                            ec2Var.e8 = false;
                            ec2Var.f8 = false;
                            ec2Var.g8 = false;
                            hf0 hf0Var4 = ec2Var.Xa;
                            if (hf0Var4 != null) {
                                hf0Var4.setState(new int[0]);
                            }
                            ec2Var.invalidate();
                            w41 w41Var4 = ec2Var.Sa;
                            if (w41Var4 != null) {
                                w41Var4.c(false);
                            }
                        }
                    }
                    return ec2Var.e8;
                }
                ec2Var = this;
                return ec2Var.e8;
            }
        } else {
            float x2 = motionEvent.getX();
            float P12 = P1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.fb != null) {
                    if (this.wc && (zb2Var4 = this.uc) != null && F2(zb2Var4, x2, P12)) {
                        zb2Var2 = this.uc;
                    } else if (this.xc && (zb2Var3 = this.vc) != null && F2(zb2Var3, x2, P12)) {
                        zb2Var2 = this.vc;
                    } else {
                        zb2Var2 = null;
                    }
                    if (zb2Var2 != null && (zb2Var2.a || this.fb.c0())) {
                        this.zc = zb2Var2;
                        zb2Var2.e.c(true);
                        hf0 hf0Var5 = zb2Var2.k;
                        if (hf0Var5 != null) {
                            hf0Var5.setHotspot(x2, P12);
                            zb2Var2.k.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        x();
                        return true;
                    }
                }
            } else if (action == 1) {
                zb2 zb2Var5 = this.zc;
                if (zb2Var5 != null) {
                    o();
                    g3();
                    playSoundEffect(0);
                    if (zb2Var5.a) {
                        TLRPC.Chat chat2 = this.Ha;
                        if (chat2 != null) {
                            this.fb.T1(this, chat2, this.Q5.k.fwd_from.channel_post, this.h1, this.i1, false);
                            return true;
                        }
                        TLRPC.User user2 = this.Fa;
                        yb2 yb2Var3 = this.fb;
                        if (user2 != null) {
                            yb2Var3.W(this, user2, this.h1, this.i1);
                            return true;
                        }
                        yb2Var3.N0(this);
                        return true;
                    }
                    this.fb.H(this, this.Q5.N1(), x2, P12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    g3();
                } else if (action == 2 && (zb2Var = this.zc) != null && !F2(zb2Var, x2, P12)) {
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

    public final void c1(android.graphics.Canvas r46, boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.c1(android.graphics.Canvas, boolean):void");
    }

    public Paint c2(String str) {
        Paint paint;
        kqb kqbVar = this.dc;
        if (kqbVar != null) {
            paint = kqbVar.d(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return pqb.T0(str);
    }

    public final i76 c3() {
        i76 i76Var;
        ArrayList arrayList = this.w4;
        if (!arrayList.isEmpty()) {
            i76Var = (i76) arrayList.get(0);
            arrayList.remove(0);
        } else {
            i76Var = new i76(true);
        }
        i76Var.reset();
        this.x4.add(i76Var);
        return i76Var;
    }

    public final void c4(int i, int i2) {
        ArrayList arrayList;
        w57 w57Var = this.m3;
        lc2 lc2Var = this.vb;
        if (w57Var != null && (arrayList = w57Var.e) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                v57 v57Var = (v57) obj;
                ArrayList arrayList2 = v57Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((zra) obj2).j((i - v57Var.p(this.m3.e, lc2Var)) - this.s3, getWidth(), (i2 - v57Var.p(this.m3.e, lc2Var)) - this.t3);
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
                ((zra) obj3).j(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            ArrayList arrayList4 = getMessageObject().B2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                v57 v57Var2 = (v57) obj4;
                ArrayList arrayList5 = v57Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((zra) obj5).j((i - v57Var2.p(getMessageObject().B2, lc2Var)) - this.u0, getWidth(), (i2 - v57Var2.p(getMessageObject().B2, lc2Var)) - this.u0);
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
        y57 y57Var = this.Q5;
        if (y57Var == null || y57Var.y2 == null || y57Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.i0 + this.u0;
        motionEvent.offsetLocation(-this.o0, -topicSeparatorTopPadding);
        pn9 pn9Var = this.Q5.y2;
        yb2 yb2Var = this.fb;
        pn9Var.E = this;
        pn9Var.F = yb2Var;
        boolean L = pn9Var.L(motionEvent);
        motionEvent.offsetLocation(this.o0, topicSeparatorTopPadding);
        return L;
    }

    public final void d1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.d1(android.graphics.Canvas):void");
    }

    public final float d2(float f) {
        float f2;
        float f3;
        if (y2() && this.M9 != null) {
            return getCompactNameTimeY();
        }
        if (I3() && this.M1 != 7) {
            return ((getPhotoBottom() + this.w0) - gl.M(7.3f)) - this.M9.getHeight();
        }
        int i = this.e7;
        if (!this.G && !this.F) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - gl.M(f2)) - this.M9.getHeight()) + f;
        boolean z = this.Lb;
        lc2 lc2Var = this.vb;
        if (z && !v2()) {
            if (this.K) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.O.i(lc2Var.L1) + gl.M(f3));
        }
        t57 t57Var = this.L;
        if (t57Var != null) {
            s57 s57Var = t57Var.m;
            float f4 = M + s57Var.h;
            if (s57Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (lc2Var.j0 - lc2Var.k0) + M;
    }

    public final y47 d3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        y47 y47Var = (y47) b2(str);
        y57 y57Var = this.Q5;
        if (y57Var != null && y57Var.O3() && R2()) {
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
            kqb kqbVar = this.dc;
            int i5 = z3d.c[0];
            if (kqbVar != null) {
                i2 = kqbVar.j(i5);
            } else {
                i2 = pqb.lm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (kqbVar != null) {
                    o = kqbVar.a();
                } else {
                    o = pqb.I.o();
                }
                int b = z3d.b(kqbVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int v = pqb.v(i3, b);
                if (r1 != 0) {
                    v = pqb.v(v, pqb.v0(pqb.Sc, kqbVar));
                }
                valueOf = Integer.valueOf(v);
            }
            if (valueOf != null) {
                y47[] y47VarArr = this.qc;
                if (y47VarArr == null) {
                    y47VarArr = new y47[4];
                    this.qc = y47VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (y47VarArr[i6] == null) {
                    y47VarArr[i6] = new y47(i, true, r1, this.dc);
                }
                y47 y47Var2 = this.qc[i6];
                y47Var2.w = valueOf;
                return y47Var2;
            }
        }
        return y47Var;
    }

    public void d4() {
        int i;
        y57 y57Var = this.Q5;
        if (y57Var == null) {
            return;
        }
        float f = this.wd + this.xd;
        if (!y57Var.O3() || this.Q5.D2) {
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
            f += gl.M(71 - i) * this.Z6;
        }
        setTranslationX(f);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        y57 y57Var;
        if (i == ep7.m1) {
            setSpoilersSuppressed(false);
        } else if (i == ep7.l1) {
            setSpoilersSuppressed(true);
        } else if (i == ep7.E0) {
            TLRPC.User user = this.wa;
            if (user != null && user.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.Q5);
            }
        } else if (i == ep7.l4) {
            invalidate();
        } else if (i == ep7.Y2 && (y57Var = this.Q5) != null) {
            TLRPC.MessageMedia messageMedia = y57Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                z3(y57Var, this.L, this.G, this.F, this.H, false);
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

    public final boolean e0(int i, MotionEvent motionEvent) {
        int i2;
        zra zraVar;
        int i3;
        int i4;
        w57 w57Var;
        w57 w57Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        t57 t57Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.Q5.z2() && (t57Var = this.L) != null && !t57Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof ec2) {
                        ec2 ec2Var = (ec2) childAt;
                        t57 currentMessagesGroup = ec2Var.getCurrentMessagesGroup();
                        q57 currentPosition = ec2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.L.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && ec2Var != this) {
                                motionEvent.offsetLocation(getLeft() - ec2Var.getLeft(), getTop() - ec2Var.getTop());
                                boolean e0 = ec2Var.e0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - ec2Var.getLeft()), -(getTop() - ec2Var.getTop()));
                                return e0;
                            }
                        }
                    }
                }
            }
            if (!this.P5) {
                int x = (int) motionEvent.getX();
                int P1 = (int) P1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                lc2 lc2Var = this.vb;
                if (actionMasked == 0) {
                    int i11 = this.o0;
                    if (x >= i11 && P1 >= (i7 = this.u0)) {
                        y57 y57Var = this.Q5;
                        if (x <= i11 + y57Var.v2 && P1 <= y57Var.V5(lc2Var) + i7) {
                            ArrayList arrayList = this.Q5.B2;
                            for (int i12 = 0; i12 < arrayList.size() && ((v57) arrayList.get(i12)).p(this.Q5.B2, lc2Var) <= P1; i12++) {
                                v57 v57Var = (v57) arrayList.get(i12);
                                if (v57Var.l()) {
                                    i8 = (int) this.Q5.x2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = v57Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    zra zraVar2 = (zra) obj;
                                    boolean z2 = z;
                                    if (zraVar2.getBounds().contains((x - this.o0) + i8, (int) ((P1 - this.u0) - v57Var.p(this.Q5.B2, lc2Var)))) {
                                        this.O5 = zraVar2;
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
                            if (f3 >= f4 && f <= f2 + w57Var.c && f3 <= f4 + w57Var.c(lc2Var)) {
                                ArrayList arrayList3 = this.m3.e;
                                for (int i14 = 0; i14 < arrayList3.size() && ((v57) arrayList3.get(i14)).p(this.m3.e, lc2Var) <= f3; i14++) {
                                    v57 v57Var2 = (v57) arrayList3.get(i14);
                                    if (v57Var2.l()) {
                                        i6 = (int) this.m3.d;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = v57Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        zra zraVar3 = (zra) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (zraVar3.getBounds().contains((int) ((f - this.s3) + i6), (int) ((f3 - this.t3) - v57Var2.p(this.m3.e, lc2Var)))) {
                                            this.O5 = zraVar3;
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
                            if (f8 > f9 && f6 <= f7 + w57Var2.c && f8 <= f9 + w57Var2.c(lc2Var)) {
                                ArrayList arrayList6 = this.q3.e;
                                for (int i16 = 0; i16 < arrayList6.size() && ((v57) arrayList6.get(i16)).p(this.q3.e, lc2Var) <= f8; i16++) {
                                    v57 v57Var3 = (v57) arrayList6.get(i16);
                                    if (v57Var3.l()) {
                                        i5 = (int) this.q3.d;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = v57Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        zra zraVar4 = (zra) obj3;
                                        if (zraVar4.getBounds().contains((int) ((f6 - this.u5) + i5), (int) ((f8 - this.v5) - v57Var3.p(this.q3.e, lc2Var)))) {
                                            this.O5 = zraVar4;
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
                    w57 w57Var3 = this.q3;
                    if (w57Var3 != null) {
                        ArrayList arrayList8 = w57Var3.e;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            v57 v57Var4 = (v57) obj4;
                            ArrayList arrayList9 = v57Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((zra) obj5).getBounds();
                                this.ic.addRect(bounds.left, v57Var4.p(this.q3.e, lc2Var) + bounds.top, bounds.right, v57Var4.p(this.q3.e, lc2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    w57 w57Var4 = this.m3;
                    if (w57Var4 != null) {
                        ArrayList arrayList10 = w57Var4.e;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            v57 v57Var5 = (v57) obj6;
                            ArrayList arrayList11 = v57Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((zra) obj7).getBounds();
                                this.ic.addRect(bounds2.left, v57Var5.p(this.m3.e, lc2Var) + bounds2.top, bounds2.right, v57Var5.p(this.m3.e, lc2Var) + bounds2.bottom, Path.Direction.CW);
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
                                v57 v57Var6 = (v57) obj8;
                                ArrayList arrayList13 = v57Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((zra) obj9).getBounds();
                                    this.ic.addRect(bounds3.left, v57Var6.p(this.Q5.B2, lc2Var) + bounds3.top, bounds3.right, v57Var6.p(this.Q5.B2, lc2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.ic;
                    RectF rectF = this.c4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.P5 = true;
                    this.O5.q = new pb2(this, (byte) 9);
                    w57 w57Var5 = this.q3;
                    if (w57Var5 != null) {
                        ArrayList arrayList14 = w57Var5.e;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            v57 v57Var7 = (v57) obj10;
                            if (v57Var7.l()) {
                                i4 = (int) this.q3.d;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = v57Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((zra) obj11).k((x - this.u5) + i4, (P1 - v57Var7.p(this.q3.e, lc2Var)) - this.v5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    w57 w57Var6 = this.m3;
                    if (w57Var6 != null) {
                        ArrayList arrayList16 = w57Var6.e;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            v57 v57Var8 = (v57) obj12;
                            if (v57Var8.l()) {
                                i3 = (int) this.m3.d;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = v57Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((zra) obj13).k((x - this.s3) + i3, (P1 - v57Var8.p(this.m3.e, lc2Var)) - this.t3, sqrt, false);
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
                                v57 v57Var9 = (v57) obj14;
                                if (v57Var9.l()) {
                                    i2 = (int) this.Q5.x2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = v57Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((zra) obj15).k((x - this.o0) + i2, (P1 - v57Var9.p(this.Q5.B2, lc2Var)) - this.u0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof l99) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof ec2) {
                                ec2 ec2Var2 = (ec2) childAt2;
                                ArrayList arrayList20 = ec2Var2.gc;
                                if (ec2Var2.getMessageObject() != null && ec2Var2.getMessageObject().N1() == getMessageObject().e1() && !arrayList20.isEmpty()) {
                                    ((zra) arrayList20.get(0)).q = new la2(this, ec2Var2, (byte) 7);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((zra) obj16).k(zraVar.getBounds().centerX(), zraVar.getBounds().centerY(), sqrt, false);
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
                TLRPC.TodoItem todoItem = ((dc2) arrayList.get(i2)).t;
                if (todoItem != null && todoItem.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void e3(y57 y57Var) {
        final int i = this.a6;
        la2 la2Var = new la2(this, y57Var, (byte) 5);
        ep3 ep3Var = xg8.a;
        TLRPC.Document F0 = y57Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (!ce7.s1(i).l4.D0.f && xg8.b.get(Long.valueOf(j)) == null && !xg8.c.containsKey(Long.valueOf(j))) {
                HashMap hashMap = xg8.d;
                ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j));
                if (arrayList != null) {
                    arrayList.add(la2Var);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(la2Var);
                hashMap.put(Long.valueOf(j), arrayList2);
                final TLRPC.Message message = y57Var.k;
                final String language = sc6.D0().y.getLanguage();
                final float f = gl.p;
                ep3 ep3Var2 = xg8.a;
                if (ep3Var2 == null) {
                    ep3Var2 = new ep3("pkpass", true);
                    xg8.a = ep3Var2;
                }
                ep3Var2.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg8.run():void");
                    }
                });
            }
        }
    }

    public final void e4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.e4():void");
    }

    @Override
    public final void f(Canvas canvas, float f) {
        if (this.zd == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.Ad.rewind();
        this.Ad.addRoundRect(this.zd, gl.M(8.0f), gl.M(8.0f), Path.Direction.CW);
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

    public final void f0() {
        byte b;
        y57 y57Var = this.Q5;
        if (y57Var != null) {
            TLRPC.MessageMedia n1 = y57.n1(y57Var.k);
            if ((n1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) n1).game_outcome != null && !this.R) {
                Drawable t = this.U0.t();
                if (t instanceof i49) {
                    i49 i49Var = (i49) t;
                    if ((i49Var.n0 != null || i49Var.Z0) && !this.R && (b = i49Var.K) != 1 && b == 2) {
                        if (!i49Var.Y0) {
                            float o = i49Var.o();
                            if (i49Var.V0 != null) {
                                o = i49Var.b0 / i49Var.b1;
                            }
                            if (o <= 0.95f) {
                                return;
                            }
                        }
                        this.R = true;
                        yb2 yb2Var = this.fb;
                        if (yb2Var != null) {
                            yb2Var.l1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void f1(float r45, float r46, android.graphics.Canvas r47, java.util.ArrayList r48, float r49, boolean r50, float r51, boolean r52, boolean r53, boolean r54, boolean r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.f1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final boolean f2() {
        if (this.m3 != null) {
            return true;
        }
        return false;
    }

    public final void f3() {
        y57 y57Var = this.Q5;
        if (y57Var != null && y57Var.B2 != null) {
            for (int i = 0; i < this.Q5.B2.size(); i++) {
                v57 v57Var = (v57) this.Q5.B2.get(i);
                hf0 hf0Var = v57Var.T;
                if (hf0Var != null) {
                    hf0Var.setCallback(this);
                    v57Var.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.m3 != null) {
            for (int i2 = 0; i2 < this.m3.e.size(); i2++) {
                v57 v57Var2 = (v57) this.m3.e.get(i2);
                hf0 hf0Var2 = v57Var2.T;
                if (hf0Var2 != null) {
                    hf0Var2.setCallback(this);
                    v57Var2.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (v2()) {
            invalidate();
        }
    }

    public final vo9 f4() {
        if (this.Q5 != null && R2()) {
            return (vo9) this.Q5.y2.g.get(0);
        }
        return null;
    }

    @Override
    public final void g(float f) {
        y57 y57Var = this.Q5;
        if (y57Var == null) {
            return;
        }
        y57Var.b0 = f;
        MediaController.z().l0(this.Q5, f);
        W3();
    }

    public final boolean g0(MotionEvent motionEvent) {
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

    public final void g1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        y57 y57Var = this.Q5;
        if (y57Var != null && !y57Var.q4()) {
            float f3 = this.u0;
            lc2 lc2Var = this.vb;
            if (lc2Var.m2) {
                float f4 = lc2Var.o2;
                float f5 = lc2Var.L1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (lc2Var.L1 != 1.0f && lc2Var.H0) {
                canvas.save();
                y47 y47Var = this.L6;
                if (y47Var != null) {
                    Rect bounds = y47Var.getBounds();
                    if (this.Q5.O3() && !this.C6 && !this.G) {
                        canvas.clipRect(gl.M(4.0f) + bounds.left, gl.M(4.0f) + bounds.top, bounds.right - gl.M(10.0f), bounds.bottom - gl.M(4.0f));
                    } else {
                        canvas.clipRect(gl.M(4.0f) + bounds.left, gl.M(4.0f) + bounds.top, bounds.right - gl.M(4.0f), bounds.bottom - gl.M(4.0f));
                    }
                }
                ek7 ek7Var = this.Nc;
                if (ek7Var != null && ek7Var.h) {
                    y57 y57Var2 = this.Q5;
                    f1(this.o0, f, canvas, y57Var2.B2, y57Var2.x2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    f1(this.o0, f, canvas, lc2Var.I0, lc2Var.O0, false, 1.0f - lc2Var.L1, true, false, false, false);
                    y57 y57Var3 = this.Q5;
                    f1(this.o0, f, canvas, y57Var3.B2, y57Var3.x2, true, lc2Var.L1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = lc2Var.E1;
            if (z && this.L6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.v1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float A = me4.A(1.0f, lc2Var.L1, this.Q5.V5(lc2Var) * i2, f3);
                    float f6 = lc2Var.o2;
                    if (this.v1) {
                        i3 = 1;
                    }
                    f2 = A;
                    f = f6 - ((this.Q5.V5(lc2Var) * i3) * lc2Var.L1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = gl.P;
                rectF.set(this.L6.getBounds());
                if (this.Q5.O3() && !this.C6 && !this.G) {
                    rectF.left += gl.M(4.0f);
                    M = rectF.right - gl.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += gl.M(4.0f);
                    M = rectF.right - gl.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = lc2Var.o2;
                canvas.clipRect(f7, f8, M, this.Q5.V5(lc2Var) + f8 + gl.M(4.0f));
                y57 y57Var4 = this.Q5;
                f1(this.o0, f, canvas, y57Var4.B2, y57Var4.x2, false, 1.0f - lc2Var.L1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.L6.getBounds());
                if (this.Q5.O3() && !this.C6 && !this.G) {
                    rectF.left += gl.M(4.0f);
                    M2 = rectF.right - gl.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += gl.M(4.0f);
                    M2 = rectF.right - gl.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.u0, M2, gl.M(4.0f) + this.Q5.V5(lc2Var) + i);
                y57 y57Var5 = this.Q5;
                f1(this.o0, f2, canvas, y57Var5.B2, y57Var5.x2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            y57 y57Var6 = this.Q5;
            f1(this.o0, f, canvas, y57Var6.B2, y57Var6.x2, true, 1.0f, true, false, false, false);
        }
    }

    public final boolean g2() {
        if (v2()) {
            y57 y57Var = this.Q5;
            if (y57Var.D != 27 && !y57Var.q4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g3() {
        zb2 zb2Var = this.zc;
        if (zb2Var != null) {
            hf0 hf0Var = zb2Var.k;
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
        return new mb2(this);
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

    public defpackage.gm[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.getAnimatedEmojiSpans():gm[]");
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

    public q47 getBackgroundDrawable() {
        return this.gb;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        q57 q57Var = this.M;
        int i2 = 0;
        if (q57Var != null) {
            int i3 = 4;
            if ((q57Var.l & 4) == 0) {
                i = gl.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.M.l & 8) == 0) {
                y57 y57Var = this.Q5;
                if (y57Var != null && y57Var.O3()) {
                    i3 = 3;
                }
                i += gl.M(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.K;
        if (!z || !this.J) {
            if (z) {
                i2 = gl.M(1.0f);
            } else {
                i2 = gl.M(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.e7) - i2) + i;
        if (!this.C6) {
            if (this.J) {
                backgroundDrawableTop += gl.M(1.0f);
            }
            if (this.K) {
                return gl.M(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        y57 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.O3()) {
            boolean z = this.Lb;
            int i3 = this.d7 - this.b7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * gl.M(9.0f)));
            }
            if (this.C6) {
                i2 = gl.M(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.Lb) {
            if (!O2()) {
                if ((this.f6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || y57.B0(messageObject.k) == 489000)) && this.G6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = gl.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * gl.M(6.0f)));
        } else {
            if (!O2()) {
                if ((this.f6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || y57.B0(messageObject.k) == 489000)) && this.G6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int M = gl.M(f2);
            if (!this.C6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + gl.M(f) + M;
        }
        t57 t57Var = this.L;
        if (t57Var != null && !t57Var.i && (i = this.M.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.Lb) {
            if (this.K) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * gl.M(6.0f)));
            }
        } else if (!this.C6 && this.K) {
            return gl.M(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int M;
        int i;
        int backgroundDrawableLeft;
        y57 y57Var;
        y57 y57Var2;
        int i2 = this.b7;
        if (this.Lb) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * gl.M(3.0f)));
            if (this.K && (y57Var2 = this.Q5) != null && y57Var2.O3()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * gl.M(6.0f)));
            }
            if (this.K && ((y57Var = this.Q5) == null || !y57Var.O3())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * gl.M(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.C6) {
                M = 0;
            } else {
                M = gl.M(3.0f);
            }
            i = i2 - M;
            if (!this.C6 && this.K) {
                i -= gl.M(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        q57 q57Var = this.M;
        int i2 = 0;
        if (q57Var != null && (q57Var.l & 4) == 0) {
            i = 0 - gl.M(3.0f);
        } else {
            i = 0;
        }
        if (!this.J) {
            i2 = gl.M(1.0f);
        }
        int i3 = i + i2;
        if (!this.C6 && this.J) {
            return i3 - gl.M(1.0f);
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
        lc2 lc2Var = this.vb;
        if (lc2Var.C1) {
            return gl.V1(lc2Var.L1, lc2Var.B1, this.e0);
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
        y57 y57Var = this.Q5;
        if (y57Var != null && y57Var.O3()) {
            z = true;
        } else {
            z = false;
        }
        if (b3()) {
            if (this.M != null) {
                f2 = 73.0f;
            } else {
                y57 y57Var2 = this.Q5;
                if (y57Var2 != null && y57Var2.j2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = gl.M(f2);
        } else {
            i = 0;
        }
        if (z && (W(this.Q5) || this.I4)) {
            i2 = gl.M(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.I5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            y57 y57Var3 = this.Q5;
            if (y57Var3 != null && y57Var3.O3()) {
                M = (getMeasuredWidth() - widthForButtons) - gl.M(10.0f);
            } else {
                int i4 = this.N6;
                if (!this.C6 && !this.K) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i4 + gl.M(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((wo0) arrayList.get(i6)).c * widthForButtons)) + M);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.T != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.T.j()) - gl.M(18.0f))) / 2);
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
        y57 y57Var = this.Q5;
        if (y57Var != null && !y57Var.O3() && (W(this.Q5) || this.I4)) {
            i = gl.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.I5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            y57 y57Var2 = this.Q5;
            if (y57Var2 != null && y57Var2.O3()) {
                M = (getMeasuredWidth() - getWidthForButtons()) - gl.M(10.0f);
            } else {
                int i2 = this.N6;
                if (!this.C6 && !this.K) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i2 + gl.M(f);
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
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.T.j() + getParentWidth()) + gl.M(18.0f))) / 2);
        }
        if (this.f0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public w57 getCaptionLayout() {
        return this.m3;
    }

    public float getCaptionX() {
        lc2 lc2Var = this.vb;
        if (lc2Var.x0) {
            if (lc2Var.D0) {
                this.s3 += lc2Var.h0;
            } else if (lc2Var.t0) {
                float f = this.s3;
                float f2 = lc2Var.L1;
                this.s3 = me4.A(1.0f, f2, lc2Var.r0, f * f2);
            } else if (!y57.Q4(this.Q5.k) || !TextUtils.isEmpty(this.Q5.z)) {
                this.s3 += lc2Var.h0;
            }
        }
        return this.s3;
    }

    public float getCaptionY() {
        float f = this.t3;
        lc2 lc2Var = this.vb;
        if (lc2Var.x0) {
            if (lc2Var.D0) {
                return f - getTranslationY();
            }
            if (lc2Var.t0) {
                float f2 = lc2Var.L1;
                return me4.A(1.0f, f2, lc2Var.s0, f * f2);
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
        if (kha.U0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - gl.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean O5 = this.Q5.O5();
        float f = this.L9;
        if (O5) {
            intrinsicHeight = b2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = pqb.F3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (gl.P1()) {
            parentWidth = gl.Q0();
        } else {
            parentWidth = getParentWidth();
        }
        return (parentWidth - gl.M(32.0f)) - getCompactSideMenuWidth();
    }

    public int getCompactLeft() {
        return gl.M(16.0f);
    }

    public int getCompactRight() {
        return (getMeasuredWidth() - gl.M(16.0f)) - getCompactSideMenuWidth();
    }

    public int getCurrentBackgroundLeft() {
        y47 y47Var = this.L6;
        if (y47Var == null) {
            return 0;
        }
        int i = y47Var.getBounds().left;
        if (!this.Q5.O3() && this.vb.A0 != 1.0f) {
            boolean z = this.Lb;
            if ((z || !this.C6) && !this.K) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * gl.M(6.0f)));
                }
                return i - gl.M(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        y47 y47Var = this.L6;
        if (y47Var == null) {
            return getWidth();
        }
        int i = y47Var.getBounds().right;
        if (this.Q5.O3() && this.vb.A0 != 1.0f && (((z = this.Lb) || !this.C6) && !this.K)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * gl.M(6.0f)) + i);
            }
            return gl.M(6.0f) + i;
        }
        return i;
    }

    public TLRPC.Chat getCurrentChat() {
        return this.xa;
    }

    public t57 getCurrentMessagesGroup() {
        return this.L;
    }

    public q57 getCurrentPosition() {
        return this.M;
    }

    public TLRPC.User getCurrentUser() {
        return this.wa;
    }

    public yb2 getDelegate() {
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
        lc2 lc2Var = this.vb;
        if (z) {
            Typeface typeface = gl.a;
            M2 = this.p0 - gl.M(10.0f);
        } else {
            if (this.U1) {
                Typeface typeface2 = gl.a;
                i = this.p0;
                M3 = gl.M(1.0f);
            } else if (this.Q5.q4()) {
                Typeface typeface3 = gl.a;
                i = this.p0;
                M3 = gl.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.Q5.O3()) {
                    f = getExtraTextX() + gl.M(12.0f) + this.N6;
                    if (this.Q5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.X7, this.Z7) + f) + gl.M(14.0f)) - gl.q.x);
                    }
                } else {
                    boolean z2 = this.C6;
                    int i3 = this.N6;
                    if (z2) {
                        M = gl.M(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.K) {
                            f3 = 18.0f;
                        }
                        M = gl.M(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + M;
                }
                M2 = (f + lc2Var.h0) - gl.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (lc2Var != null) {
            f2 = lc2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.Q5.O3() && !this.C6 && !this.K) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int M4 = (int) (((f4 - gl.M(10 + i2)) - getExtraTextX()) - M2);
        float M5 = M2 + gl.M(10.0f);
        if (Math.abs(this.c2) > 1) {
            i4 = ((M4 - gl.M(20.0f)) - this.b2) - this.c2;
        }
        return M5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.Y1;
        lc2 lc2Var = this.vb;
        if (!lc2Var.s2) {
            f = (-lc2Var.k0) + lc2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.p2;
    }

    public TLRPC.TL_availableEffect getEffect() {
        y57 y57Var;
        q57 q57Var = this.M;
        if ((q57Var == null || q57Var.h) && (y57Var = this.Q5) != null) {
            return y57Var.M0();
        }
        return null;
    }

    public w57 getExplanationLayout() {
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
        f79 f79Var = this.O;
        if (h2) {
            if (f79Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += gl.M(i + 2) + this.s0.r;
        }
        if (this.x7) {
            i2 += getCommentButtonHeight();
        }
        if (!f79Var.p) {
            this.Q5.getClass();
            return i2 + f79Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = kha.U0;
        if (i >= 15) {
            return gl.M(2.0f);
        }
        if (i >= 11) {
            return gl.M(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!v2()) {
            if (!this.Q5.O3() && ((!this.C6 || this.m3 != null) && (i = kha.U0) > 11)) {
                return gl.M((i - 11) / 1.5f);
            }
            if (!this.Q5.O3() && this.Mb && this.G6 && this.Q5.D == 5) {
                return (int) ((gl.c3(this.X6, w2()) - gl.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        gc2 gc2Var = this.s0;
        if (gc2Var != null) {
            return gc2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        y57 y57Var = this.Q5;
        if (y57Var != null) {
            int i = y57Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.e4;
                if (photoSize != null) {
                    return tc4.s(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.M1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return tc4.s(null, this.N1);
                }
                TLRPC.PhotoSize photoSize2 = this.e4;
                if (photoSize2 != null) {
                    return tc4.s(null, photoSize2);
                }
            } else if (!y57Var.E0) {
                if (y57Var.y0 && !TextUtils.isEmpty(y57Var.k.attachPath)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.getIconForCurrentState():int");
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
        y57 y57Var;
        y57 y57Var2;
        int i2;
        int i3;
        float f;
        int M3;
        int parentWidth;
        q57 q57Var;
        if (v2() && this.L == null) {
            return getCompactContentWidth();
        }
        byte b = this.M1;
        if (b != 6 && b != 8 && (i2 = (y57Var2 = this.Q5).D) != 5) {
            t57 t57Var = this.L;
            int i4 = 0;
            if (t57Var != null && !t57Var.i) {
                if (gl.P1()) {
                    parentWidth = gl.Q0();
                } else {
                    parentWidth = getParentWidth();
                }
                i3 = 0;
                for (int i5 = 0; i5 < this.L.e.size(); i5++) {
                    if (((q57) this.L.e.get(i5)).c != 0) {
                        break;
                    }
                    i3 = (int) (Math.ceil(((q57Var.e + q57Var.j) / 1000.0f) * parentWidth) + i3);
                }
                if (this.X6) {
                    i4 = 71;
                } else if (b3()) {
                    i4 = 48;
                }
                M3 = gl.M(i4 + 31);
            } else if (i2 == 19) {
                int i6 = y57Var2.v2;
                int M4 = gl.q.x - gl.M(52.0f);
                if (this.G6) {
                    i4 = gl.M(48.0f);
                }
                return Math.max(i6, (int) ((M4 - i4) * 0.5f));
            } else {
                i3 = this.b7;
                if (y57Var2.n2 && y57Var2.O3() && W(this.Q5)) {
                    i3 -= gl.M(25.0f);
                }
                if (this.C6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                M3 = gl.M(f);
            }
            return i3 - M3;
        }
        float f2 = 0.0f;
        if (gl.P1()) {
            min = gl.Q0();
            if (this.X6) {
                f2 = 71.0f;
            } else if (b3()) {
                f2 = 42.0f;
            }
            M = gl.M(f2);
        } else {
            min = Math.min(getParentWidth(), gl.q.y);
            if (this.X6) {
                f2 = 71.0f;
            } else if (b3()) {
                f2 = 42.0f;
            }
            M = gl.M(f2);
        }
        int i7 = min - M;
        y57 y57Var3 = this.Q5;
        if (y57Var3 != null && y57Var3.n2 && y57Var3.O3() && W(this.Q5)) {
            i7 -= gl.M(25.0f);
        }
        if (this.Mb && ((y57Var = this.Q5) == null || !y57Var.S4())) {
            i = i7 - (this.b7 - (gl.c3(this.X6, w2()) - gl.u));
            M2 = gl.M(57.0f);
        } else if (this.X6 && (this.Q5.D == 5 || this.M1 == 6)) {
            return this.b7 - gl.M(57.0f);
        } else {
            i = i7 - this.b7;
            M2 = gl.M(57.0f);
        }
        return i - M2;
    }

    public int getMediaOffsetY() {
        lc2 lc2Var = this.vb;
        if (lc2Var.a2) {
            return gl.V1(lc2Var.L1, lc2Var.Z1, this.X1);
        }
        return this.X1;
    }

    @Override
    public y57 getMessageObject() {
        y57 y57Var = this.R5;
        if (y57Var != null) {
            return y57Var;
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
            i = i2 - gl.M(32.0f);
        } else {
            i = this.i9;
        }
        return (int) (f + i + gl.M(2.0f) + (gl.M(20.0f) / 2));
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
        y57 y57Var = this.Q5;
        if (y57Var == null) {
            y57Var = this.R5;
        }
        if (y57Var != null && y57Var.t1 && (i = this.L0) > 0) {
            return i;
        }
        return gl.q.x;
    }

    public float getPhotoBottom() {
        if (g4()) {
            float f = this.pc;
            if (f > 0.0f) {
                return f;
            }
            return this.e7 - gl.M(5.0f);
        }
        fe5 fe5Var = this.X5;
        if (fe5Var != null) {
            return fe5Var.e + fe5Var.h;
        }
        return this.U0.x();
    }

    public ImageReceiver getPhotoImage() {
        return this.U0;
    }

    public ArrayList<dc2> getPollButtons() {
        return this.Q4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().O3()) {
            return (gl.M(3.0f) + this.d7) - this.b7;
        }
        if (this.Y6) {
            return gl.M(82.0f);
        }
        if (b3()) {
            return gl.M(59.0f);
        }
        return gl.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.b7) - gl.M(15.0f);
    }

    public y57 getPrimaryMessageObject() {
        y57 y57Var;
        y57 y57Var2 = this.Q5;
        if (y57Var2 != null && this.L != null && y57Var2.z2()) {
            y57Var = this.L.c();
        } else {
            y57Var = null;
        }
        if (y57Var != null) {
            return y57Var;
        }
        return this.Q5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.Q0;
    }

    public f79 getReactionsLayout() {
        return this.O;
    }

    public int getRepliesCount() {
        t57 t57Var = this.L;
        if (t57Var != null && !t57Var.d.isEmpty()) {
            return ((y57) this.L.d.get(0)).M1();
        }
        return this.Q5.M1();
    }

    public kqb getResourcesProvider() {
        return this.dc;
    }

    public RectF getScrimBlockBounds() {
        return this.zd;
    }

    public i1a getSeekBarWaveform() {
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
        t57 t57Var = this.L;
        if (t57Var != null) {
            ArrayList arrayList = t57Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y57 y57Var = (y57) obj;
                if (y57Var != null && (message2 = y57Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        y57 y57Var2 = this.Q5;
        if (y57Var2 == null || (message = y57Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        lc2 lc2Var = this.vb;
        if (lc2Var.z1) {
            return gl.V1(lc2Var.L1, lc2Var.y1, this.W);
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
        lc2 lc2Var = this.vb;
        if (lc2Var.i1) {
            i = gl.V1(lc2Var.L1, lc2Var.h1, this.P9);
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
                i2 = v2() ? getCommentButtonHeight() : gl.M(41.3f);
            }
        } else if (this.Q5.q4()) {
            i = -gl.M(48.0f);
            if (this.c7) {
                i -= gl.M(4.0f);
            }
            return d2(i);
        } else if (this.x7) {
            i2 = v2() ? getCommentButtonHeight() : gl.M(43.0f);
        }
        i = -i2;
        return d2(i);
    }

    public int getTopMediaOffset() {
        y57 y57Var = this.Q5;
        if (y57Var != null && y57Var.D == 14) {
            return this.X1 + this.hb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        lc2 lc2Var = this.vb;
        if (lc2Var.v1) {
            return gl.V1(lc2Var.L1, lc2Var.u1, this.g0);
        }
        return this.g0;
    }

    public lc2 getTransitionParams() {
        return this.vb;
    }

    public float getVideoTranscriptionProgress() {
        y57 y57Var;
        lc2 lc2Var = this.vb;
        if (lc2Var != null && (y57Var = this.Q5) != null && y57Var.g4()) {
            boolean z = lc2Var.m1;
            boolean z2 = this.I6;
            if (z) {
                float f = lc2Var.L1;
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
        lc2 lc2Var = this.vb;
        if (lc2Var.O1) {
            return gl.V1(lc2Var.L1, lc2Var.P1, this.K5);
        }
        return this.K5;
    }

    @Override
    public final void h(float f) {
        y57 y57Var = this.Q5;
        if (y57Var == null) {
            return;
        }
        y57Var.b0 = f;
        y57Var.i0 = (int) (y57Var.L0() * f);
        W3();
    }

    public final boolean h0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.h0(android.view.MotionEvent):boolean");
    }

    public final void h1(android.graphics.Canvas r63, float r64) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.h1(android.graphics.Canvas, float):void");
    }

    public final boolean h2() {
        gc2 gc2Var = this.s0;
        if (gc2Var != null && gc2Var.b) {
            return true;
        }
        return false;
    }

    public final void h3() {
        fc2 fc2Var = this.w2;
        if (fc2Var != null) {
            fc2Var.h = false;
        }
        w41 w41Var = this.Ta;
        if (w41Var != null) {
            w41Var.c(false);
        }
        Drawable drawable = this.J2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        fc2 fc2Var2 = this.w2;
        if (fc2Var2 != null && fc2Var2.g != null) {
            for (int i = 0; i < this.w2.g.size(); i++) {
                ac2 ac2Var = (ac2) this.w2.g.get(i);
                w41 w41Var2 = ac2Var.f;
                if (w41Var2 != null) {
                    w41Var2.c(false);
                }
                hf0 hf0Var = ac2Var.g;
                if (hf0Var != null) {
                    hf0Var.setState(StateSet.NOTHING);
                }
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

    public final boolean i0(MotionEvent motionEvent) {
        rob l2;
        boolean z;
        boolean z2;
        int M;
        int i;
        gc2 gc2Var;
        int M2;
        int extraTextX;
        int i2;
        t57 t57Var;
        yb2 yb2Var = this.fb;
        if (yb2Var != null && (l2 = yb2Var.l2()) != null && (l2.a() || l2.d())) {
            ArrayList arrayList = this.Q5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            pn9 pn9Var = this.Q5.y2;
            if (pn9Var != null && !pn9Var.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || f2() || z2) && ((this.k1 || this.L != null) && (this.L == null || this.fb.K()))) {
                if (this.Q5.z2() && (t57Var = this.L) != null && !t57Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof ec2) {
                                ec2 ec2Var = (ec2) childAt;
                                t57 currentMessagesGroup = ec2Var.getCurrentMessagesGroup();
                                q57 currentPosition = ec2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.L.a && (currentPosition.l & G()) != 0 && (currentPosition.l & 1) != 0) {
                                    l2.c = (int) ec2Var.s3;
                                    l2.d = (int) ec2Var.t3;
                                    l2.a0(ec2Var);
                                    if (ec2Var == this) {
                                        return l2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - ec2Var.getLeft(), getTop() - ec2Var.getTop());
                                    boolean L = l2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - ec2Var.getLeft()), -(getTop() - ec2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    y57 y57Var = this.Q5;
                    if (y57Var != null && !y57Var.t1 && (gc2Var = this.s0) != null && gc2Var.g != null && P1(motionEvent) >= this.r0) {
                        l2.r0 = false;
                        l2.t0 = true;
                        l2.v0 = false;
                        t57 t57Var2 = this.L;
                        if (t57Var2 != null && !t57Var2.i) {
                            i2 = (int) this.s3;
                        } else {
                            float f = 12.0f;
                            if (this.Q5.O3()) {
                                int extraTextX2 = getExtraTextX() + gl.M(12.0f) + this.N6;
                                if (this.Q5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (gl.M(14.0f) + (Math.max(this.X7, this.Z7) + extraTextX2)) - gl.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.C6;
                                int i4 = this.N6;
                                if (z3) {
                                    M2 = gl.M(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.K) {
                                        f = 18.0f;
                                    }
                                    M2 = gl.M(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = M2 + extraTextX;
                            }
                        }
                        int M3 = ((int) (i2 + this.vb.h0)) - gl.M(1.33f);
                        int i5 = this.r0;
                        l2.c = (gl.M(10.0f) + M3) - this.s0.o;
                        l2.d = gl.M(22.0f) + i5;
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
                            y57 y57Var2 = this.Q5;
                            if (y57Var2 != null && !y57Var2.t1 && this.p2 != null && (!this.v1 ? P1(motionEvent) > this.Y1 : P1(motionEvent) < this.u0)) {
                                l2.r0 = true;
                                l2.t0 = false;
                                l2.v0 = false;
                                if (this.T1) {
                                    i = this.p0 - gl.M(10.0f);
                                } else {
                                    boolean z4 = this.U1;
                                    int i8 = this.p0;
                                    if (z4) {
                                        M = gl.M(1.0f);
                                    } else {
                                        M = gl.M(1.0f);
                                    }
                                    i = M + i8;
                                }
                                int M4 = gl.M(10.0f) + i + this.a2;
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

    public final void i1(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.i1(android.graphics.Canvas):void");
    }

    public final boolean i2() {
        kqb kqbVar = this.dc;
        if (kqbVar != null) {
            return kqbVar.g();
        }
        return pqb.b1();
    }

    public final void i3(int i) {
        p76 p76Var;
        p76 p76Var2 = this.u4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < p76Var2.a; i2++) {
                if (((Pair) ((ArrayList) p76Var2.e).get(i2)).second == valueOf) {
                    p76Var2.k(i2);
                }
            }
        } else {
            p76Var2.e(true);
        }
        gc2 gc2Var = this.s0;
        if (gc2Var != null && (p76Var = gc2Var.i) != null) {
            p76Var.e(true);
        }
        this.q4 = null;
        gc2 gc2Var2 = this.s0;
        if (gc2Var2 != null) {
            gc2Var2.j = null;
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
        yb2 yb2Var;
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
            if (this.jc && (yb2Var = this.fb) != null) {
                yb2Var.d();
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
        t57 t57Var = this.L;
        if (t57Var != null && t57Var.i) {
            q57 q57Var = this.M;
            if (q57Var != null && (q57Var.l & 4) != 0) {
                return this.F;
            }
            return true;
        }
        return this.F;
    }

    public final boolean j0(MotionEvent motionEvent) {
        if (this.Q5.q4() && this.Q5.b1) {
            int x = (int) motionEvent.getX();
            int P1 = (int) P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.k2 - gl.M(6.0f) && f <= this.k2 + this.i2 + gl.M(6.0f)) {
                    float f2 = P1;
                    if (f2 >= this.l2 - gl.M(2.0f) && f2 <= this.l2 + this.j2 + gl.M(2.0f)) {
                        w41 w41Var = this.n2;
                        if (w41Var != null) {
                            w41Var.c(true);
                        }
                        this.m2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.m2) {
                yb2 yb2Var = this.fb;
                if (yb2Var != null) {
                    yb2Var.z1();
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

    public void j1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.j1(android.graphics.Canvas):void");
    }

    public final boolean j2() {
        y57 y57Var = this.Q5;
        if ((y57Var != null && y57Var.s2()) || this.M5) {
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
        nb2 nb2Var;
        hf0 hf0Var;
        if (this.I4 && ((!this.Mb || getVideoTranscriptionProgress() > 0.0f || this.T2) && (nb2Var = this.J4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float P1 = P1(motionEvent);
            if (action != 1 && action != 3) {
                if (nb2Var.v.contains((int) x, (int) P1)) {
                    if (action == 0) {
                        nb2Var.A = true;
                    }
                    if (nb2Var.A && (hf0Var = nb2Var.q) != null) {
                        hf0Var.setHotspot(x, P1);
                        nb2Var.q.setState(l5c.O);
                        nb2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (nb2Var.A && action == 1) {
                nb2Var.q();
                return true;
            } else {
                nb2Var.A = false;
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
        ml mlVar = this.U0;
        float alpha = mlVar.getAlpha();
        if (this.Q5.f4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        mlVar.setAlpha(f * alpha);
        mlVar.h(canvas, null);
        mlVar.setAlpha(alpha);
        canvas.restore();
        Paint c2 = c2("paintChatTimeBackground");
        int alpha2 = c2.getAlpha();
        c2.setAlpha((int) (alpha2 * this.l4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, c2);
        c2.setAlpha(alpha2);
    }

    public final boolean k2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.k2():boolean");
    }

    public final void k3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        pb2 pb2Var = this.lc;
        gc9 gc9Var = this.x;
        gc9Var.a(pb2Var);
        pb2 pb2Var2 = this.mc;
        gc9Var.a(pb2Var2);
        y57 y57Var = this.Q5;
        if (y57Var != null) {
            boolean isEmpty = TextUtils.isEmpty(y57Var.z);
            y57 y57Var2 = this.Q5;
            if (!isEmpty) {
                charSequence = y57Var2.z;
            } else {
                charSequence = y57Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = lp4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    lp4[] lp4VarArr = (lp4[]) spanned.getSpans(0, spanned.length(), lp4.class);
                    for (lp4 lp4Var : lp4VarArr) {
                        if (lp4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(lp4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(lp4Var.b.date));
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
                        gc9Var.a(pb2Var2);
                        b48 b48Var = new b48(gc9Var, pb2Var2, (byte) 21);
                        gc9Var.a.put(pb2Var2, b48Var);
                        if (j8 > 0) {
                            gl.e3(b48Var, j8);
                        } else {
                            gl.d3(b48Var);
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
        if (j == j2 && ((this.M != null || ((message = this.Q5.k) != null && message.paid_message_stars > 0)) && eaa.B(this.a6).I(this.Q5.e1()) && ((i = this.O3) == 1 || (i == 4 && this.M1 == 5)))) {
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

    public final boolean l0() {
        y57 y57Var = this.Q5;
        if (y57Var != null && y57Var.D == 17) {
            TLRPC.MessageMedia n1 = y57.n1(y57Var.k);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) n1).results.has_unread_votes;
            }
        }
        return false;
    }

    public boolean l1(Canvas canvas) {
        km m;
        int i;
        boolean z;
        y57 y57Var = this.Q5;
        ml mlVar = this.U0;
        if (y57Var != null && y57Var.D3() && (m = mlVar.m()) != null && (i = m.d[4]) > 0) {
            float l = 1.0f - Utilities.l(((i - 90) - m.o()) / 500.0f);
            if (l > 0.0f) {
                if (l < 1.0f) {
                    z = mlVar.h(canvas, null);
                } else {
                    z = true;
                }
                mlVar.U0 = true;
                float alpha = mlVar.getAlpha();
                mlVar.setAlpha(l * alpha);
                mlVar.h(canvas, null);
                mlVar.setAlpha(alpha);
                mlVar.U0 = false;
                return z;
            }
        }
        return mlVar.h(canvas, null);
    }

    public final boolean l2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.l2():boolean");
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

    public final boolean m0(float f, int i) {
        f79 f79Var = this.O;
        if (!f79Var.H) {
            return false;
        }
        float y = getY() + f79Var.c;
        if (y <= f || (y + f79Var.m) - gl.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void m1(Canvas canvas) {
        if (this.B8 && this.A8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                n1(canvas);
            } catch (Throwable th) {
                yc4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.B8 = false;
                long j = this.Q5.F0().id;
                xg8.b.remove(Long.valueOf(j));
                xg8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.fb != null) {
                    gl.d3(new pb2(this, (byte) 7));
                }
            }
        }
    }

    public final boolean m2() {
        y57 y57Var = this.Q5;
        if (y57Var != null && y57Var.N5()) {
            q57 q57Var = this.M;
            if (q57Var != null) {
                int i = q57Var.l;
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
        t57 t57Var;
        t57 t57Var2;
        y57 y57Var;
        if (!z2 || (y57Var = this.Q5) == null || !y57Var.a0) {
            if (z) {
                this.o3 = null;
                CheckBoxBase checkBoxBase = this.m1;
                kqb kqbVar = this.dc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, kqbVar, this);
                    this.m1 = checkBoxBase2;
                    if (this.O0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.F != kqbVar) {
                    checkBoxBase.F = kqbVar;
                    checkBoxBase.b();
                }
            }
            if (z && (((t57Var = this.L) != null && t57Var.d.size() > 1) || ((t57Var2 = this.S5) != null && t57Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase3 = this.l1;
                kqb kqbVar2 = this.dc;
                if (checkBoxBase3 == null) {
                    CheckBoxBase checkBoxBase4 = new CheckBoxBase(21, kqbVar2, this);
                    this.l1 = checkBoxBase4;
                    if (!checkBoxBase4.y) {
                        checkBoxBase4.y = true;
                        checkBoxBase4.b();
                    }
                    if (this.O0) {
                        this.l1.l = true;
                    }
                } else if (checkBoxBase3.F != kqbVar2) {
                    checkBoxBase3.F = kqbVar2;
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
        t57 t57Var = this.L;
        if (t57Var != null && t57Var.i) {
            q57 q57Var = this.M;
            if (q57Var != null && (q57Var.l & 8) != 0) {
                return this.G;
            }
            return true;
        }
        return this.G;
    }

    public final boolean n0() {
        je4 je4Var;
        tc4 H = tc4.H(this.a6);
        String filename = getFilename();
        if (filename == null || (je4Var = (je4) H.h.get(filename)) == null || !je4Var.T) {
            return false;
        }
        je4Var.T = false;
        return true;
    }

    public final void n1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.n1(android.graphics.Canvas):void");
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

    public final void o0(Bitmap bitmap, boolean z) {
        boolean K4 = y57.K4(this.Q5.k);
        ml mlVar = this.U0;
        if (K4) {
            if (MediaController.z().H(this.Q5)) {
                mlVar.u0 = false;
                mlVar.x0();
                return;
            }
            mlVar.u0 = true;
            mlVar.w0(false);
            return;
        }
        if (z) {
            y57 y57Var = MediaController.z().v0;
            if (y57Var != null && y57Var.g4()) {
                z = false;
            } else {
                z = true;
            }
        }
        mlVar.u0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            mlVar.Z = null;
            mlVar.b0 = null;
            mlVar.c0 = null;
            mlVar.d0 = null;
            mlVar.a1.setShader(null);
            mlVar.u0(bitmapDrawable);
            mlVar.n1 = true;
            mlVar.i1 = 0.0f;
            mlVar.y0(mlVar.n0);
        }
        if (z) {
            mlVar.w0(false);
        } else {
            mlVar.x0();
        }
    }

    public final void o1(Canvas canvas, int i) {
        int i2;
        w57 w57Var;
        y57 y57Var;
        yb2 yb2Var = this.fb;
        int i3 = 0;
        if (yb2Var != null) {
            if (!yb2Var.k1(this, 1)) {
                this.A4 = null;
                ArrayList arrayList = this.z4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.z4.size(); i4++) {
                        bc2 bc2Var = (bc2) this.z4.get(i4);
                        if (!bc2Var.a.d()) {
                            bc2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle a0 = this.fb.a0(this);
                if (a0 != this.A4) {
                    this.A4 = a0;
                    zb6 zb6Var = this.y4;
                    if (zb6Var != null) {
                        zb6Var.a();
                        this.y4 = null;
                    }
                    zb6 zb6Var2 = new zb6();
                    this.y4 = zb6Var2;
                    zb6Var2.D = true;
                    i76 i76Var = new i76(true);
                    this.y4.l(i76Var);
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
                    if (this.A4 != null && !H1(obj, i76Var, this.p2, -2) && (((w57Var = this.m3) == null || !I1(obj, i76Var, w57Var.e)) && (y57Var = this.Q5) != null)) {
                        I1(obj, i76Var, y57Var.B2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.z4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            y57 y57Var2 = this.Q5;
            if (y57Var2 != null && y57Var2.O3()) {
                i2 = pqb.Dc;
            } else {
                i2 = pqb.Ce;
            }
            int v0 = pqb.v0(i2, this.dc);
            while (i3 < this.z4.size()) {
                bc2 bc2Var2 = (bc2) this.z4.get(i3);
                if (bc2Var2.b == i) {
                    zb6 zb6Var3 = bc2Var2.a;
                    zb6Var3.g(pqb.p1(0.85f, v0), pqb.p1(2.0f, v0), pqb.p1(3.5f, v0), pqb.p1(6.0f, v0));
                    zb6Var3.draw(canvas);
                    invalidate();
                    if (zb6Var3.c()) {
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
        w57 w57Var = this.m3;
        if (w57Var != null && (arrayList = w57Var.e) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((v57) obj).y.isEmpty()) {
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
                if (!((v57) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void o3(boolean z, boolean z2, boolean z3) {
        y57 y57Var;
        if (z || !z3 || (y57Var = this.Q5) == null || !y57Var.a0) {
            CheckBoxBase checkBoxBase = this.m1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.l1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            q47 q47Var = this.gb;
            float f = 0.0f;
            if (q47Var.e == z2) {
                if (q47Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    q47Var.d = f;
                    q47Var.f = false;
                    return;
                }
                return;
            }
            q47Var.e = z2;
            q47Var.f = z3;
            if (z3) {
                q47Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                q47Var.d = f;
            }
            q47Var.a();
            ec2 ec2Var = q47Var.m;
            if (ec2Var != null) {
                ec2Var.invalidate();
                if (ec2Var.getParent() != null) {
                    ((ViewGroup) ec2Var.getParent()).invalidate();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        ec2 ec2Var;
        float f;
        float f2;
        oj8 oj8Var;
        oj8 oj8Var2;
        ic0 ic0Var;
        super.onAttachedToWindow();
        hba hbaVar = this.Kc;
        if (hbaVar != null) {
            hbaVar.a();
            this.Kc = null;
        }
        hba hbaVar2 = new hba(ep7.f(this.a6), this);
        hbaVar2.b(ep7.E0);
        hbaVar2.e(ep7.m1);
        hbaVar2.e(ep7.l1);
        hbaVar2.e(ep7.l4);
        hbaVar2.e(ep7.Y2);
        this.Kc = hbaVar2;
        y57 y57Var = this.Q5;
        if (y57Var != null) {
            y57Var.k1 = false;
            pn9 pn9Var = y57Var.y2;
            if (pn9Var != null) {
                pn9Var.b(this);
            }
        }
        pn9 pn9Var2 = this.vb.M0;
        if (pn9Var2 != null) {
            pn9Var2.b(this);
        }
        jc2 jc2Var = this.i3;
        if (jc2Var != null && (ic0Var = jc2Var.b) != null) {
            ic0Var.e();
        }
        kc2 kc2Var = this.x2;
        if (kc2Var != null && (oj8Var2 = kc2Var.m) != null) {
            oj8Var2.a();
        }
        kc2 kc2Var2 = this.x2;
        if (kc2Var2 != null && (oj8Var = kc2Var2.n) != null) {
            oj8Var.a();
        }
        ArrayList arrayList = this.Q4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dc2) obj).a();
        }
        y57 y57Var2 = this.R5;
        if (y57Var2 != null) {
            y57Var2.k1 = false;
            ec2Var = this;
            ec2Var.y3(y57Var2, this.S5, this.U5, this.T5, this.V5, this.W5);
            ec2Var.R5 = null;
            ec2Var.S5 = null;
        } else {
            ec2Var = this;
        }
        CheckBoxBase checkBoxBase = ec2Var.m1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = ec2Var.l1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        s0c s0cVar = ec2Var.f0;
        if (s0cVar != null) {
            s0cVar.a();
        }
        CheckBoxBase checkBoxBase3 = ec2Var.P7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (ec2Var.f7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = ec2Var.f7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        ec2Var.O0 = true;
        float f3 = 0.0f;
        ec2Var.xd = 0.0f;
        ec2Var.wd = 0.0f;
        ec2Var.r1 = 0;
        ec2Var.d4();
        ImageReceiver imageReceiver = ec2Var.A7;
        imageReceiver.p0((View) ec2Var.getParent());
        imageReceiver.I();
        zb2 zb2Var = ec2Var.uc;
        if (zb2Var != null) {
            zb2Var.b.I();
        }
        zb2 zb2Var2 = ec2Var.vc;
        if (zb2Var2 != null) {
            zb2Var2.b.I();
        }
        ec2Var.Q();
        y57 y57Var3 = ec2Var.Q5;
        if (y57Var3 != null) {
            ec2Var.setAvatar(y57Var3);
        }
        byte b = ec2Var.M1;
        if (b == 4 && ec2Var.H5) {
            boolean H = MediaController.z().H(ec2Var.Q5);
            ec2Var.F1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            ec2Var.H1 = f2;
            ec2Var.G1 = (byte) 0;
        } else {
            ec2Var.F1 = false;
            ec2Var.H1 = 0.0f;
            if ((b == 4 || b == 2) && ec2Var.B1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ec2Var.E1 = f;
        }
        if (ec2Var.getDelegate() != null && ec2Var.getDelegate().l2() != null) {
            rob l2 = ec2Var.getDelegate().l2();
            l2.getClass();
            if (ec2Var.getMessageObject() != null && ec2Var.getMessageObject().e1() == l2.w) {
                l2.W = ec2Var;
            }
        }
        if (ec2Var.M1 == 5) {
            boolean H2 = MediaController.z().H(ec2Var.Q5);
            ob2 F1 = ec2Var.F1();
            if (H2) {
                f3 = 1.0f;
            }
            F1.h = f3;
        }
        f79 f79Var = ec2Var.O;
        ArrayList arrayList2 = f79Var.s;
        f79Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((c79) arrayList2.get(i3)).a();
        }
        l34 l34Var = ec2Var.Ab;
        if (l34Var != null) {
            l34Var.a();
        }
        fe5 fe5Var = ec2Var.X5;
        if (fe5Var != null) {
            ArrayList arrayList3 = fe5Var.c;
            if (!fe5Var.C) {
                fe5Var.C = true;
                yra yraVar = fe5Var.l;
                if (yraVar != null) {
                    yraVar.b(fe5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    ee5 ee5Var = (ee5) arrayList3.get(i4);
                    if (!ee5Var.O) {
                        ee5Var.O = true;
                        ee5Var.f.I();
                    }
                }
            }
        }
        ec2Var.U3();
        y57 y57Var4 = ec2Var.Q5;
        if (y57Var4 != null && y57Var4.D == 20 && ec2Var.ka != null) {
            ec2Var.invalidate();
        }
        tl tlVar = ec2Var.Da;
        if (tlVar != null) {
            tlVar.a();
        }
        tl tlVar2 = ec2Var.Ea;
        if (tlVar2 != null) {
            tlVar2.a();
        }
        yra yraVar2 = ec2Var.da;
        if (yraVar2 != null) {
            if (yraVar2.i) {
                yra Y2 = ec2Var.Y2();
                ec2Var.da = Y2;
                Integer num = ec2Var.ea;
                if (num != null) {
                    Y2.k.put(ec2Var, num);
                }
            } else {
                yraVar2.a(ec2Var);
            }
        }
        oj1 oj1Var = ec2Var.w;
        if (oj1Var != null) {
            ArrayList arrayList4 = oj1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((nj1) arrayList4.get(i5)).a();
            }
        }
        h6b h6bVar = ec2Var.f1;
        if (h6bVar != null) {
            for (int i6 = 0; i6 < h6bVar.b; i6++) {
                h6bVar.c[i6].b(ec2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ic2 ic2Var;
        ic0 ic0Var;
        ky2 ky2Var;
        oj8 oj8Var;
        oj8 oj8Var2;
        super.onDetachedFromWindow();
        hba hbaVar = this.Kc;
        if (hbaVar != null) {
            hbaVar.a();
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
        kc2 kc2Var = this.x2;
        if (kc2Var != null && (oj8Var2 = kc2Var.m) != null) {
            oj8Var2.b.K();
            oj8Var2.y.f();
        }
        kc2 kc2Var2 = this.x2;
        if (kc2Var2 != null && (oj8Var = kc2Var2.n) != null) {
            oj8Var.b.K();
            oj8Var.y.f();
        }
        kc2 kc2Var3 = this.x2;
        if (kc2Var3 != null && (ky2Var = kc2Var3.j) != null) {
            ky2Var.b();
            this.x2.j = null;
        }
        pn9 pn9Var = this.Q5.y2;
        if (pn9Var != null) {
            pn9Var.f(this);
        }
        lc2 lc2Var = this.vb;
        pn9 pn9Var2 = lc2Var.M0;
        if (pn9Var2 != null) {
            pn9Var2.f(this);
        }
        ArrayList arrayList = this.Q4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dc2) obj).b();
        }
        jc2 jc2Var = this.i3;
        if (jc2Var != null && (ic0Var = jc2Var.b) != null) {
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
        fe5 fe5Var = this.X5;
        if (fe5Var != null) {
            fe5Var.f();
        }
        this.A7.K();
        zb2 zb2Var = this.uc;
        if (zb2Var != null) {
            zb2Var.b.K();
        }
        zb2 zb2Var2 = this.vc;
        if (zb2Var2 != null) {
            zb2Var2.b.K();
        }
        s0c s0cVar = this.f0;
        if (s0cVar != null) {
            s0cVar.b();
        }
        Q();
        if (this.G3 && (ic2Var = this.t0) != null && ic2Var.d != null && ic2Var.e != null) {
            ho5 z = ho5.z();
            String str = this.t0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.G3 = false;
        }
        h6b h6bVar = this.f1;
        if (h6bVar != null) {
            h6bVar.a(this);
        }
        vq3.q(this.a6).v(this);
        if (getDelegate() != null && getDelegate().l2() != null) {
            rob l2 = getDelegate().l2();
            l2.getClass();
            if (getMessageObject() != null && getMessageObject().e1() == l2.w) {
                l2.W = null;
            }
        }
        lc2Var.w0 = false;
        if (MediaController.z().H(this.Q5)) {
            o40 o40Var = pqb.d5;
            if (o40Var == null) {
                o40Var = new o40();
                pqb.d5 = o40Var;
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
        l34 l34Var = this.Ab;
        if (l34Var != null) {
            l34Var.g();
        }
        tl tlVar = this.Da;
        if (tlVar != null) {
            tlVar.b();
        }
        tl tlVar2 = this.Ea;
        if (tlVar2 != null) {
            tlVar2.b();
        }
        yra yraVar = this.da;
        if (yraVar != null) {
            yraVar.b(this);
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
        rh2.d().g(this.Pc);
    }

    @Override
    public void onDraw(Canvas canvas) {
        d1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        vo9 f4 = f4();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        ec2 ec2Var;
        int i3;
        y57 y57Var = this.Q5;
        boolean z = true;
        if (y57Var != null && (y57Var.I() || this.V3 != gl.q.y)) {
            this.C0 = true;
            y57 y57Var2 = this.Q5;
            this.Q5 = null;
            ec2Var = this;
            ec2Var.z3(y57Var2, this.L, this.G, this.F, this.H, false);
            ec2Var.C0 = false;
        } else {
            ec2Var = this;
        }
        ec2Var.b4();
        int i4 = ec2Var.W + ec2Var.g0 + ec2Var.i0 + ec2Var.v0 + ec2Var.x0 + ec2Var.e0;
        lv1 draftMessageMeasureController = ec2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null && draftMessageMeasureController.a(ec2Var.Q5)) {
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
        ec2Var.Sc = Math.max(0, i3 - i4);
        ec2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.K6) {
            y57 y57Var = this.Q5;
            if (y57Var != null && (charSequence2 = y57Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.Q5.v);
                return;
            }
            y57 y57Var2 = this.Q5;
            if (y57Var2 != null && (charSequence = y57Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.Q5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void p() {
        yb2 yb2Var;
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
            if (this.jc && (yb2Var = this.fb) != null) {
                yb2Var.d();
            }
        }
    }

    public final void p1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.p1(android.graphics.Canvas):void");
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
            v57 v57Var = (v57) arrayList.get(i4);
            if (i >= v57Var.n && i < v57Var.r) {
                this.A0 = i4;
                j3();
                try {
                    i76 c3 = c3();
                    c3.c = true;
                    c3.d(v57Var.e, i, 0.0f);
                    v57Var.e.getSelectionPath(i, i2, c3);
                    c3.a();
                    float f = v57Var.w + v57Var.h;
                    if (i2 >= v57Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            v57 v57Var2 = (v57) arrayList.get(i5);
                            int i6 = v57Var2.r - v57Var2.n;
                            i76 c32 = c3();
                            c32.c = true;
                            float f2 = f + v57Var2.f;
                            c32.d(v57Var2.e, 0, f2);
                            f = f2 + v57Var2.w + v57Var2.h;
                            v57Var2.e.getSelectionPath(0, i2 - v57Var2.n, c32);
                            c32.a();
                            if (i2 < (v57Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.B0) {
                        this.y6 = true;
                        this.z6 = 2500;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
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
        md7 md7Var;
        ec2 ec2Var;
        if (this.Q5.T2()) {
            Drawable t = this.U0.t();
            if (t instanceof i49) {
                final i49 i49Var = (i49) t;
                String C0 = this.Q5.C0();
                TLRPC.TL_messages_stickerSet o0 = ot6.d0(this.a6).o0(C0);
                if (o0 == null) {
                    ot6.d0(this.a6).e1(C0, true, true);
                    return false;
                }
                int D0 = this.Q5.D0();
                if ("🎰".equals(this.Q5.C0())) {
                    if (D0 >= 0 && D0 <= 64) {
                        ypa ypaVar = (ypa) i49Var;
                        if (ypaVar.V0 == null && !ypaVar.W0) {
                            int i = D0 - 1;
                            int S = ypa.S(i & 3);
                            int S2 = ypa.S((i >> 2) & 3);
                            int S3 = ypa.S(i >> 4);
                            if (S == 4 && S2 == 4 && S3 == 4) {
                                S = 5;
                                S3 = 5;
                                S2 = 5;
                            }
                            ypaVar.c1 = S;
                            ypaVar.d1 = S2;
                            ypaVar.e1 = S3;
                            y57 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            ypaVar.W0 = true;
                            ec2Var = this;
                            Utilities.e.c(new n35(ypaVar, o0, i2, messageObject, ec2Var, z, (byte) 5));
                        } else {
                            ec2Var = this;
                        }
                        if (ec2Var.Q5.N3()) {
                            i49Var.N(Integer.MAX_VALUE, ec2Var.Cb);
                        }
                        ec2Var.Q5.n1 = false;
                    } else {
                        ec2Var = this;
                    }
                    if (i49Var.n0 == null && !i49Var.Z0 && o0.documents.size() > 0) {
                        ypa ypaVar2 = (ypa) i49Var;
                        if (ypaVar2.n0 == null && !ypaVar2.Z0) {
                            ypaVar2.Z0 = true;
                            Utilities.e.c(new s87(ypaVar2, o0, ec2Var.getMessageObject().K1, ec2Var.getMessageObject(), ec2Var, (byte) 25));
                            return true;
                        }
                    }
                } else {
                    if (i49Var.n0 == null && !i49Var.Z0 && o0.documents.size() > 0) {
                        TLRPC.Document document = o0.documents.get(0);
                        tc4.H(this.a6);
                        File K = tc4.K(document, null, true, true);
                        if (i49Var.n0 == null && !i49Var.Z0) {
                            final String w2 = gl.w2(K, 0);
                            if (TextUtils.isEmpty(w2)) {
                                vq3.q(this.a6).a(tc4.s(null, document), this.Q5, this);
                                tc4.H(this.a6).Y(document, o0, 1, 1);
                            } else {
                                i49Var.Z0 = true;
                                Utilities.e.c(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final i49 i49Var2 = i49Var;
                                                String str = w2;
                                                if (i49Var2.X0) {
                                                    gl.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            i49 i49Var3 = i49Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    i49Var3.Z0 = false;
                                                                    if (!i49Var3.W0 && i49Var3.X0) {
                                                                        i49Var3.x(true);
                                                                        return;
                                                                    }
                                                                    i49Var3.g();
                                                                    i49Var3.D();
                                                                    i49Var3.s();
                                                                    return;
                                                                default:
                                                                    i49Var3.W0 = false;
                                                                    if (!i49Var3.Z0 && i49Var3.X0) {
                                                                        i49Var3.x(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                i49Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (i49Var2.V0 != null) {
                                                    i3 = i49Var2.V0.a[0];
                                                }
                                                if (i49Var2.V0 != null) {
                                                    int i4 = i49Var2.V0.a[1];
                                                }
                                                gl.d3(new vf7(i49Var2, i3, (byte) 13));
                                                return;
                                            default:
                                                final i49 i49Var3 = i49Var;
                                                i49Var3.n0 = RLottieNative.b(w2, i49Var3.e, null, null);
                                                gl.d3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        i49 i49Var32 = i49Var3;
                                                        switch (b) {
                                                            case 0:
                                                                i49Var32.Z0 = false;
                                                                if (!i49Var32.W0 && i49Var32.X0) {
                                                                    i49Var32.x(true);
                                                                    return;
                                                                }
                                                                i49Var32.g();
                                                                i49Var32.D();
                                                                i49Var32.s();
                                                                return;
                                                            default:
                                                                i49Var32.W0 = false;
                                                                if (!i49Var32.Z0 && i49Var32.X0) {
                                                                    i49Var32.x(true);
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
                        vq3.q(this.a6).v(this);
                    }
                    if (D0 >= 0 && D0 < o0.documents.size()) {
                        if (!z && this.Q5.N3() && (md7Var = (md7) ce7.s1(this.a6).B3.get(C0)) != null && md7Var.b == D0) {
                            i49Var.N(md7Var.a, this.Cb);
                        }
                        TLRPC.Document document2 = o0.documents.get(Math.max(D0, 0));
                        tc4.H(this.a6);
                        File K2 = tc4.K(document2, null, true, true);
                        if (i49Var.V0 == null && !i49Var.W0) {
                            final String w22 = gl.w2(K2, 0);
                            if (TextUtils.isEmpty(w22)) {
                                vq3.q(this.a6).a(tc4.s(null, document2), this.Q5, this);
                                tc4.H(this.a6).Y(document2, o0, 1, 1);
                                this.Q5.n1 = false;
                            } else {
                                if (z && i49Var.R == null && i49Var.S == null && i49Var.Q == null) {
                                    i49Var.K = (byte) 2;
                                    i49Var.Y0 = true;
                                }
                                i49Var.W0 = true;
                                Utilities.e.c(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final i49 i49Var2 = i49Var;
                                                String str = w22;
                                                if (i49Var2.X0) {
                                                    gl.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            i49 i49Var32 = i49Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    i49Var32.Z0 = false;
                                                                    if (!i49Var32.W0 && i49Var32.X0) {
                                                                        i49Var32.x(true);
                                                                        return;
                                                                    }
                                                                    i49Var32.g();
                                                                    i49Var32.D();
                                                                    i49Var32.s();
                                                                    return;
                                                                default:
                                                                    i49Var32.W0 = false;
                                                                    if (!i49Var32.Z0 && i49Var32.X0) {
                                                                        i49Var32.x(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                i49Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (i49Var2.V0 != null) {
                                                    i3 = i49Var2.V0.a[0];
                                                }
                                                if (i49Var2.V0 != null) {
                                                    int i4 = i49Var2.V0.a[1];
                                                }
                                                gl.d3(new vf7(i49Var2, i3, (byte) 13));
                                                return;
                                            default:
                                                final i49 i49Var3 = i49Var;
                                                i49Var3.n0 = RLottieNative.b(w22, i49Var3.e, null, null);
                                                gl.d3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        i49 i49Var32 = i49Var3;
                                                        switch (b) {
                                                            case 0:
                                                                i49Var32.Z0 = false;
                                                                if (!i49Var32.W0 && i49Var32.X0) {
                                                                    i49Var32.x(true);
                                                                    return;
                                                                }
                                                                i49Var32.g();
                                                                i49Var32.D();
                                                                i49Var32.s();
                                                                return;
                                                            default:
                                                                i49Var32.W0 = false;
                                                                if (!i49Var32.Z0 && i49Var32.X0) {
                                                                    i49Var32.x(true);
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
                        vq3.q(this.a6).v(this);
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
        ec2 ec2Var;
        ArrayList arrayList;
        yb2 yb2Var = this.fb;
        int i2 = 0;
        if (yb2Var != null && yb2Var.i2(i)) {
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
            yb2 yb2Var2 = this.fb;
            if (yb2Var2 != null) {
                if (this.Q5.D == 16) {
                    yb2Var2.v(this, 0.0f, 0.0f);
                } else {
                    yb2Var2.a2(this, this.S3, this.T3);
                }
            }
        } else {
            if (i == 2131296265) {
                yb2 yb2Var3 = this.fb;
                if (yb2Var3 != null) {
                    TLRPC.Chat chat = this.Ha;
                    if (chat != null) {
                        ec2Var = this;
                        yb2Var3.T1(ec2Var, chat, this.Q5.k.fwd_from.channel_post, this.h1, this.i1, false);
                    } else {
                        ec2Var = this;
                        TLRPC.User user = ec2Var.Fa;
                        if (user != null) {
                            yb2Var3.W(ec2Var, user, ec2Var.h1, ec2Var.i1);
                        } else if (ec2Var.Ia != null) {
                            yb2Var3.N0(ec2Var);
                        }
                    }
                }
            } else {
                ec2Var = this;
                if (i == 2131296270) {
                    yb2 yb2Var4 = ec2Var.fb;
                    if (yb2Var4 != null) {
                        yb2Var4.G(ec2Var);
                    }
                } else if (i == 2131296263 && ec2Var.fb != null && (arrayList = ec2Var.Q5.B2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        v57 v57Var = (v57) obj;
                        if (v57Var.O) {
                            ec2Var.fb.n1(v57Var);
                            break;
                        }
                    }
                }
            }
            if ((!y57.Q4(ec2Var.Q5.k) || ec2Var.Q5.g4() || (ec2Var.Q5.I3() && MediaController.z().H(ec2Var.Q5))) && ec2Var.F4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        ec2Var = this;
        if (!y57.Q4(ec2Var.Q5.k)) {
        }
        return true;
    }

    @Override
    public final boolean q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.q():boolean");
    }

    public final int q0(y57 y57Var, t57 t57Var, boolean z) {
        t57 t57Var2 = t57Var;
        ml mlVar = this.U0;
        mlVar.p0 = true;
        ImageReceiver imageReceiver = this.A7;
        imageReceiver.p0 = true;
        ImageReceiver imageReceiver2 = this.T7;
        imageReceiver2.p0 = true;
        ImageReceiver imageReceiver3 = this.F7;
        imageReceiver3.p0 = true;
        int i = 0;
        if (t57Var2 != null) {
            ArrayList arrayList = t57Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != t57Var2.f.size()) {
                    t57Var2.a();
                }
                this.ud = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    y57 y57Var2 = (y57) arrayList.get(i);
                    q57 d = t57Var2.d(y57Var2);
                    if (d != null && (d.l & 1) != 0) {
                        y3(y57Var2, t57Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.p3)) {
                            S3();
                            this.ud = (int) (i2 + this.t3);
                            this.vd = this.m3;
                        }
                        i2 = this.v0 + this.x0 + i2;
                    }
                    i++;
                    t57Var2 = t57Var;
                }
                return i2;
            }
        }
        y3(y57Var, t57Var, false, false, false, false);
        mlVar.p0 = false;
        imageReceiver.p0 = false;
        imageReceiver2.p0 = false;
        imageReceiver3.p0 = false;
        S3();
        return this.v0 + this.x0;
    }

    public void q1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Lb;
        float f2 = 1.0f;
        f79 f79Var = this.O;
        if (z2) {
            f79Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.V4 && m2()) {
            if (f79Var.a > 0.0f) {
                C();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (f79Var.a > 0.0f ? 1 : (f79Var.a == 0.0f ? 0 : -1));
            lc2 lc2Var = this.vb;
            if (i <= 0 && lc2Var.x0 && this.M == null && !this.Lb) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + lc2Var.j0);
                f79Var.A = 0.0f;
                f79Var.B = false;
                if (lc2Var.h) {
                    f2 = lc2Var.L1;
                }
                f79Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                f79Var.A = 0.0f;
                f79Var.B = false;
                if (lc2Var.h) {
                    f2 = lc2Var.L1;
                }
                f79Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final void q3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            ek7 ek7Var = this.Nc;
            lc2 lc2Var = this.vb;
            if (ek7Var != null && ek7Var.h) {
                this.Vc = 0.0f;
            } else {
                float f = i2 + i4 + lc2Var.j0;
                this.Vc = f - ((int) f);
            }
            drawable.setBounds((int) (i + lc2Var.h0), (int) (i2 + lc2Var.k0), (int) (i + i3 + lc2Var.i0), (int) (i2 + i4 + lc2Var.j0));
            if (drawable == this.L6) {
                this.I8.set(drawable.getBounds());
            }
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        y57 y57Var = this.Q5;
        if (y57Var != null && imageReceiver == this.U0 && y57Var.J2()) {
            this.fb.T(this.Q5);
        }
    }

    public final void r0(ec2 ec2Var) {
        if (ec2Var == null) {
            return;
        }
        ec2Var.f6 = this.f6;
        ec2Var.s6 = this.s6;
        ec2Var.h6 = this.h6;
        ec2Var.i6 = this.i6;
        ec2Var.j6 = this.j6;
        ec2Var.k6 = this.k6;
        ec2Var.l6 = this.l6;
        ec2Var.m6 = this.m6;
        ec2Var.n6 = this.n6;
        ec2Var.o6 = this.o6;
        ec2Var.p6 = this.p6;
        ec2Var.q6 = this.q6;
        ec2Var.t6 = this.t6;
        ec2Var.u6 = this.u6;
        ec2Var.v6 = this.v6;
        ec2Var.W6 = this.W6;
        ec2Var.X6 = this.X6;
        ec2Var.Y6 = this.Y6;
        ec2Var.Z6 = this.Z6;
        ec2Var.a7 = this.a7;
    }

    public final boolean r1(Canvas canvas) {
        boolean z = this.Lb;
        float f = 1.0f;
        f79 f79Var = this.O;
        if (z) {
            f79Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.V4 || !m2()) {
            return false;
        }
        if (f79Var.a > 0.0f) {
            C();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (f79Var.a > 0.0f ? 1 : (f79Var.a == 0.0f ? 0 : -1));
        lc2 lc2Var = this.vb;
        if (i <= 0 && lc2Var.x0 && this.M == null && !this.Lb) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + lc2Var.j0);
            if (lc2Var.h) {
                f = lc2Var.L1;
            }
            f79Var.e(canvas, f);
            canvas.restore();
        } else {
            if (lc2Var.h) {
                f = lc2Var.L1;
            }
            f79Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final void r2() {
        yb2 yb2Var = this.fb;
        if (yb2Var != null && yb2Var.h()) {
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

    public final void s0(ec2 ec2Var) {
        yra yraVar;
        if (ec2Var != null && (yraVar = ec2Var.da) != null) {
            int i = (Integer) yraVar.k.get(ec2Var);
            if (i == null) {
                i = 0;
            }
            this.ea = i;
            yra yraVar2 = this.da;
            if (yraVar2 != null) {
                yraVar2.k.put(this, i);
            }
        }
    }

    public final void s1(Canvas canvas, pn9 pn9Var, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (pn9Var != null && f > 0.0f && pn9Var.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.o0, this.u0);
            pn9Var.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final boolean s2() {
        if (this.u4.a <= 0 && this.O.p) {
            y57 y57Var = this.Q5;
            if (y57Var == null || !y57Var.t1) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void s3(byte[] bArr) {
        y57 y57Var = this.R5;
        if (y57Var == null) {
            y57Var = this.Q5;
        }
        if (y57Var == null) {
            this.o3 = null;
            return;
        }
        u39 u39Var = this.o3;
        if (u39Var == null || !u39Var.f || !Arrays.equals(u39Var.g, bArr)) {
            this.o3 = new u39(this, y57Var.e1(), bArr);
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
        q57 q57Var = this.M;
        if ((q57Var != null && (q57Var.c != 0 || q57Var.a != 0)) || ((this.y && !y57.Q4(this.Q5.k)) || this.Q7 == null || this.R7 == null)) {
            q57 q57Var2 = this.M;
            if (q57Var2 != null) {
                int i = q57Var2.l;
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

    public void setAvatar(y57 y57Var) {
        if (y57Var != null) {
            if (!this.G6 && !g2()) {
                this.ya = null;
                return;
            }
            Drawable drawable = y57Var.m2;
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
                imageReceiver.V(this.wa, rb0Var, null, l96.e(360928), 1, false);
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
                if (chat.signature_profiles && y57.B0(y57Var.k) != 1271266957) {
                    long n = fg3.n(y57Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = y57Var.K1;
                    if (i >= 0) {
                        TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(n));
                        rb0Var.q(X1);
                        imageReceiver.U(X1, rb0Var, null);
                        return;
                    }
                    TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-n));
                    rb0Var.p(M0);
                    imageReceiver.U(M0, rb0Var, null);
                    return;
                }
                rb0Var.p(this.xa);
                imageReceiver.U(this.xa, rb0Var, null);
            } else if (y57Var.q4()) {
                TLRPC.Photo photo = y57Var.V0;
                if (photo != null) {
                    imageReceiver.d0(io5.i(tc4.x(photo.sizes, gl.M(50.0f), false, null, true), y57Var.V0), "50_50", rb0Var, null, null, 0);
                }
            } else {
                this.ya = null;
                rb0Var.j(y57Var.Z0(), null, null, null);
                imageReceiver.d0(null, null, rb0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.setBackgroundTopY(boolean):void");
    }

    public void setDelegate(yb2 yb2Var) {
        this.fb = yb2Var;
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

    public void setMessageObjectInternal(defpackage.y57 r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.setMessageObjectInternal(y57):void");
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

    public void setResourcesProvider(kqb kqbVar) {
        this.dc = kqbVar;
        RadialProgress2 radialProgress2 = this.Q0;
        if (radialProgress2 != null) {
            radialProgress2.F = kqbVar;
        }
        RadialProgress2 radialProgress22 = this.R0;
        if (radialProgress22 != null) {
            radialProgress22.F = kqbVar;
        }
        tq9 tq9Var = this.d3;
        if (tq9Var != null) {
            tq9Var.n = kqbVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.zd = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        me4.a(this, z);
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
            ((zra) arrayList.get(i)).invalidateSelf();
            i++;
        }
        w57 w57Var = this.m3;
        if (w57Var != null && w57Var.e != null) {
            for (int i2 = 0; i2 < this.m3.e.size(); i2++) {
                v57 v57Var = (v57) this.m3.e.get(i2);
                for (int i3 = 0; i3 < v57Var.y.size(); i3++) {
                    ((zra) v57Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            for (int i4 = 0; i4 < getMessageObject().B2.size(); i4++) {
                v57 v57Var2 = (v57) getMessageObject().B2.get(i4);
                for (int i5 = 0; i5 < v57Var2.y.size(); i5++) {
                    ((zra) v57Var2.y.get(i5)).invalidateSelf();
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
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 0) {
            invalidate();
            r2();
        }
    }

    public final void t0(ec2 ec2Var) {
        ec2Var.D3(this.Dc, this.Fc, this.Gc, this.Hc, this.Ic, this.L0, this.M0, this.qb, this.rb, this.Ec);
    }

    public final void t1(Canvas canvas) {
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
        if (this.Mb) {
            f = gl.M(4.0f);
        } else {
            f = 0.0f;
        }
        boolean z2 = true;
        if (MediaController.z().H(this.Q5) && MediaController.z().G()) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !this.Ub) {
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
            f2 = gl.H.getInterpolation(this.Ob);
        } else {
            f2 = this.Ob;
        }
        lc2 lc2Var = this.vb;
        if (lc2Var.l2) {
            boolean z3 = this.Mb;
            float f17 = lc2Var.L1;
            if (!z3) {
                f17 = 1.0f - f17;
            }
            f = gl.M(4.0f) * f17;
        }
        float M = (gl.M(16.0f) * f2) + f;
        int i2 = (this.Ob > 0.0f ? 1 : (this.Ob == 0.0f ? 0 : -1));
        ml mlVar = this.U0;
        if (i2 > 0) {
            float f18 = mlVar.N0 / 2.0f;
            uq9 uq9Var = pqb.um;
            if (uq9Var == null) {
                uq9Var = new uq9((byte) 0, false);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, en2.o(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                uq9Var.b = radialGradient;
                Paint paint = new Paint();
                uq9Var.c = paint;
                uq9Var.d = new Matrix();
                paint.setShader(radialGradient);
                pqb.um = uq9Var;
            }
            float r = mlVar.r();
            float s = mlVar.s();
            float f19 = this.Ob;
            Paint paint2 = (Paint) uq9Var.c;
            f5 = 255.0f;
            Matrix matrix = (Matrix) uq9Var.d;
            f3 = 2.0f;
            f4 = 0.10666667f;
            if (((int) r) + (((int) s) << 12) + (((int) f18) << 24) != 0) {
                matrix.reset();
                float f20 = f18 / 100.0f;
                matrix.setTranslate(r, s);
                matrix.preScale(f20, f20);
                ((RadialGradient) uq9Var.b).setLocalMatrix(matrix);
            }
            paint2.setAlpha((int) (f19 * 255.0f));
            canvas.drawCircle(r, s, f18, paint2);
        } else {
            f3 = 2.0f;
            f4 = 0.10666667f;
            f5 = 255.0f;
        }
        float O = gl.O(1.5f) + mlVar.L0 + M;
        float O2 = gl.O(1.5f) + mlVar.M0 + M;
        float w = (mlVar.w() - gl.O(1.5f)) - M;
        float x = (mlVar.x() - gl.O(1.5f)) - M;
        RectF rectF = this.c4;
        rectF.set(O, O2, w, x);
        if (this.Nb == 1.0f && (this.R1 || getVideoTranscriptionProgress() <= 0.0f)) {
            i = -1;
        } else {
            int alpha = pqb.k2.getAlpha();
            Paint paint3 = pqb.k2;
            float f21 = this.Nb;
            if (!this.R1) {
                f6 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f6 = 1.0f;
            }
            paint3.setAlpha((int) (f21 * f6 * alpha));
            i = alpha;
        }
        ihc ihcVar = this.bc;
        if (ihcVar != null && ihcVar.j) {
            float f22 = mlVar.L0;
            float f23 = mlVar.M0;
            ihcVar.setBounds((int) f22, (int) f23, (int) (f22 + mlVar.N0), (int) (f23 + mlVar.O0));
            this.bc.draw(canvas);
        }
        int alpha2 = pqb.k2.getAlpha();
        float strokeWidth = pqb.k2.getStrokeWidth();
        if (this.Nb == 1.0f) {
            f7 = this.Q5.b0;
        } else {
            f7 = this.Xb;
        }
        if (f2 > 0.0f) {
            float width = rectF.width() / f3;
            pqb.k2.setStrokeWidth((0.5f * strokeWidth * this.Ob) + strokeWidth);
            pqb.k2.setAlpha((int) (alpha2 * this.Ob * 0.3f));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, pqb.k2);
            pqb.k2.setAlpha(alpha2);
            double d = ((-360.0f) * f7) + 180.0f;
            f8 = 0.0f;
            float f24 = f2;
            double d2 = width;
            this.Sb = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
            this.Tb = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            pqb.m2.setColor(-1);
            Paint paint4 = pqb.m2;
            float min = Math.min(1.0f, f24) * f5;
            if (!this.R1) {
                f10 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f10 = 1.0f;
            }
            paint4.setAlpha((int) (min * f10));
            canvas.drawCircle(this.Sb, this.Tb, (gl.M(3.0f) * this.Pb) + (gl.M(5.0f) * f24) + gl.M(3.0f), pqb.m2);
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
                i = pqb.k2.getAlpha();
            }
            float f27 = alpha2;
            pqb.k2.setAlpha((int) ((1.0f - this.Wb) * f27));
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, pqb.k2);
            pqb.k2.setAlpha((int) (f27 * this.Wb));
            canvas.drawArc(rectF, -90.0f, this.Vb * 360.0f, false, pqb.k2);
            i = i;
        } else {
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, pqb.k2);
        }
        if (i != -1) {
            pqb.k2.setAlpha(i);
        }
        pqb.k2.setStrokeWidth(strokeWidth);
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
        y57 y57Var = this.R5;
        if (y57Var == null) {
            y57Var = this.Q5;
        }
        this.B0 = false;
        ArrayList arrayList = this.x4;
        if (y57Var != null && y57Var.k.message != null && characterStyle != null) {
            if (this.m3 != null && !TextUtils.isEmpty(y57Var.z)) {
                CharSequence charSequence = y57Var.z;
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
                            v57 v57Var = (v57) this.m3.e.get(i6);
                            if (i4 >= v57Var.n && i4 < v57Var.r) {
                                this.A0 = i6;
                                this.B0 = false;
                                j3();
                                try {
                                    i76 c3 = c3();
                                    c3.d(v57Var.e, i4, 0.0f);
                                    v57Var.e.getSelectionPath(i4, i3, c3);
                                    if (i3 >= v57Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.m3.e.size(); i7++) {
                                            v57 v57Var2 = (v57) this.m3.e.get(i7);
                                            int i8 = v57Var2.r - v57Var2.n;
                                            i76 c32 = c3();
                                            c32.d(v57Var2.e, 0, v57Var2.w);
                                            v57Var2.e.getSelectionPath(0, i3 - v57Var2.n, c32);
                                            if (i3 < (v57Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = y57Var.v;
            if ((charSequence2 instanceof Spanned) && y57Var.B2 != null) {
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
                    for (int i10 = 0; i10 < y57Var.B2.size(); i10++) {
                        v57 v57Var3 = (v57) y57Var.B2.get(i10);
                        if (i2 >= v57Var3.n && i2 < v57Var3.r) {
                            this.A0 = i10;
                            this.B0 = false;
                            j3();
                            try {
                                i76 c33 = c3();
                                c33.d(v57Var3.e, i2, 0.0f);
                                v57Var3.e.getSelectionPath(i2, i, c33);
                                if (i >= v57Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < y57Var.B2.size(); i11++) {
                                        v57 v57Var4 = (v57) y57Var.B2.get(i11);
                                        int i12 = v57Var4.r - v57Var4.n;
                                        i76 c34 = c3();
                                        c34.d(v57Var4.e, 0, v57Var4.w);
                                        v57Var4.e.getSelectionPath(0, i - v57Var4.n, c34);
                                        if (i < (v57Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                yc4.g(e2, true);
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

    public final void u0() {
        if (this.k7 == null) {
            this.k7 = new ImageReceiver[3];
            this.l7 = new rb0[3];
            this.m7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.k7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.k7[i].q0(gl.M(12.0f));
                    this.l7[i] = new rb0((kqb) null);
                    this.l7[i].s(gl.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void u1(Canvas canvas, Integer num, float f, boolean z) {
        q57 q57Var = this.M;
        if (q57Var != null) {
            int i = q57Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        f79 f79Var = this.O;
        f79Var.getClass();
        f79Var.A = f;
        f79Var.B = z;
        f79Var.d(canvas, this.vb.L1, num);
    }

    public final boolean u2() {
        t57 t57Var;
        if (v2() && (t57Var = this.L) != null && this.M != null && !t57Var.b && !t57Var.i) {
            return true;
        }
        return false;
    }

    public final void u3(int i) {
        y57 y57Var = this.R5;
        if (y57Var == null) {
            y57Var = this.Q5;
        }
        if (y57Var == null) {
            this.o3 = null;
            return;
        }
        u39 u39Var = this.o3;
        if (u39Var == null || !u39Var.e || u39Var.c != (-i)) {
            this.o3 = new u39(this, y57Var.e1(), i);
        }
        this.B0 = true;
    }

    @Override
    public final void v(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.v(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final void v1(qt1 qt1Var, Canvas canvas, int i, Integer num, float f) {
        q57 q57Var = this.M;
        if (q57Var != null) {
            int i2 = q57Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        f79 f79Var = this.O;
        f79Var.getClass();
        f79Var.A = f;
        f79Var.f(qt1Var, canvas, i, num);
    }

    public final boolean v2() {
        y57 y57Var;
        if (w2() && (y57Var = this.Q5) != null && !y57Var.O3()) {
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
        mj8 mj8Var;
        yi8 yi8Var;
        zb2 zb2Var;
        zb2 zb2Var2;
        zb2 zb2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.J2;
            if (drawable != drawableArr[0] && drawable != this.y3 && drawable != drawableArr[1]) {
                hc2 hc2Var = this.Y0;
                if (hc2Var != null) {
                    hf0Var = hc2Var.x;
                } else {
                    hf0Var = null;
                }
                if (drawable == hf0Var || drawable == this.V2 || drawable == this.Xa || ((drawable != null && (((zb2Var = this.uc) != null && drawable == zb2Var.k) || (((zb2Var2 = this.vc) != null && drawable == zb2Var2.k) || ((zb2Var3 = this.bd) != null && drawable == zb2Var3.k)))) || ((this.O != null && (drawable instanceof gn)) || (drawable instanceof zb6)))) {
                    return true;
                }
                kc2 kc2Var = this.x2;
                if (kc2Var == null || (yi8Var = kc2Var.l) == null || (drawable != yi8Var && drawable != yi8Var.a)) {
                    ArrayList arrayList = this.Q4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        dc2 dc2Var = (dc2) obj;
                        if (dc2Var.w != drawable && ((mj8Var = dc2Var.x) == null || (drawable != mj8Var && drawable != mj8Var.a && drawable != mj8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final int w0(int i, y57 y57Var) {
        TLRPC.Document F0;
        TLRPC.WebPage webPage;
        boolean z;
        int i2;
        ob2 ob2Var;
        ob2 ob2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = y57Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            F0 = messageMedia.document;
            this.N1 = F0;
        } else if (y57Var.D == 0) {
            TLRPC.MessageMedia n1 = y57.n1(y57Var.k);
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
            F0 = y57Var.F0();
            this.N1 = F0;
        }
        int i4 = 0;
        if (F0 != null) {
            double d = 0.0d;
            if (y57.P4(F0)) {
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
                Typeface typeface = gl.a;
                pqb.N2.measureText("00:00");
                this.V6 = i3 - gl.M(18.0f);
                Z2(y57Var);
                int M = gl.M(174.0f) + this.N9;
                if (!this.R1) {
                    this.b7 = Math.min(i3, M + ((int) Math.ceil(pqb.N2.measureText(gl.h0((int) d, true, false)))));
                }
                this.E4.m = y57Var;
                return 0;
            } else if (y57.J4(this.N1)) {
                this.M1 = (byte) 4;
                if (!y57Var.l5()) {
                    W3();
                    String j0 = gl.j0(this.N1.size, false, false);
                    this.f3 = (int) Math.ceil(pqb.C2.measureText(j0));
                    this.e3 = new StaticLayout(j0, pqb.C2, this.f3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (y57.J3(this.N1)) {
                F1();
                this.M1 = (byte) 5;
                int M2 = i3 - gl.M(92.0f);
                if (M2 < 0) {
                    M2 = gl.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(y57Var.y1(true).replace('\n', ' '), pqb.O2, i6 - gl.M(12.0f), truncateAt);
                ob2 ob2Var3 = this.K4;
                TextPaint textPaint = pqb.O2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                ob2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.K4.d.getLineCount() > 0) {
                    this.K4.e = -((int) Math.ceil(ob2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.K4.d.getLineWidth(0);
                    if (gl.M(104.0f) + lineWidth > this.b7) {
                        this.b7 = gl.M(104.0f) + lineWidth;
                    }
                }
                this.K4.f = new StaticLayout(TextUtils.ellipsize(y57Var.w1(true).replace('\n', ' '), pqb.P2, i6, truncateAt), pqb.P2, i6, alignment, 1.0f, 0.0f, false);
                if (this.K4.f.getLineCount() > 0) {
                    this.K4.g = -((int) Math.ceil(ob2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.K4.f.getLineWidth(0);
                    if (gl.M(104.0f) + lineWidth2 > this.b7) {
                        this.b7 = gl.M(104.0f) + lineWidth2;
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
                int ceil = (int) Math.ceil(pqb.N2.measureText(gl.l0(i7, i7)));
                this.V6 = this.b7 - gl.M(28.0f);
                return ceil;
            } else if (y57.s3(this.N1, y57Var.z2())) {
                this.M1 = (byte) 2;
                if (!y57Var.l5()) {
                    String M0 = sc6.M0(2131753956, "AttachGif");
                    this.C3 = (int) Math.ceil(pqb.C2.measureText(M0));
                    TextPaint textPaint2 = pqb.C2;
                    int i8 = this.C3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.x3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = gl.j0(this.N1.size, false, false);
                    this.f3 = (int) Math.ceil(pqb.C2.measureText(j02));
                    this.e3 = new StaticLayout(j02, pqb.C2, this.f3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.N1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.N1.mime_type.toLowerCase().startsWith("video/mp4"))) || y57.W2(this.N1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.O1 = z;
                if (!z) {
                    i3 += gl.M(30.0f);
                }
                int i9 = i3;
                this.M1 = (byte) 1;
                String C = tc4.C(this.N1);
                if (C.length() == 0) {
                    C = sc6.M0(2131753960, "AttachDocument");
                }
                StaticLayout c = c3b.c(C, pqb.G2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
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
                int min = Math.min(i9 - gl.M(30.0f), (int) Math.ceil(pqb.C2.measureText("000.0 mm / ".concat(gl.j0(this.N1.size, false, false)))));
                this.C3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(gl.j0(this.N1.size, false, false) + " " + tc4.B(this.N1), pqb.C2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.C3 < 0) {
                        this.C3 = gl.M(10.0f);
                    }
                    this.x3 = new StaticLayout(ellipsize2, pqb.C2, this.C3 + gl.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                if (this.O1) {
                    this.e4 = tc4.x(y57Var.p0, 320, false, null, false);
                    this.f4 = tc4.x(y57Var.p0, 40, false, null, false);
                    if (this.Q5.x3() || (vq3.q(this.a6).l() & 1) == 0) {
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
                        ml mlVar = this.U0;
                        mlVar.G0 = true;
                        mlVar.H0 = true;
                    }
                    this.h4 = "86_86_b";
                    this.U0.Z(io5.f(photoSize, y57Var.n0), "86_86", io5.f(this.f4, y57Var.n0), this.h4, this.g4, 0L, null, y57Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void w1(Canvas canvas, RectF rectF, float f) {
        String str;
        C();
        if (this.U8) {
            str = "paintChatActionBackgroundSelected";
        } else {
            str = "paintChatActionBackground";
        }
        canvas.drawRoundRect(rectF, f, f, c2(str));
        if (i2()) {
            canvas.drawRoundRect(rectF, f, f, pqb.h2);
        }
    }

    public final boolean w2() {
        y57 y57Var = this.Q5;
        if (y57Var != null) {
            return y57Var.P2();
        }
        return pqb.g1(this.dc);
    }

    public final boolean w3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.w3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final void x1(Canvas canvas, boolean z) {
        float f;
        float f2;
        boolean z2;
        int i;
        float f3;
        float M;
        float f4;
        t57 t57Var;
        if ((!this.Q8 || z) && this.R8 != 0) {
            q57 q57Var = this.M;
            if (q57Var == null || (t57Var = this.L) == null || !t57Var.i || q57Var.h) {
                boolean O3 = this.Q5.O3();
                lc2 lc2Var = this.vb;
                if (O3) {
                    float M2 = lc2Var.j1 - gl.M(40.0f);
                    this.d9 = M2;
                    t57 t57Var2 = this.L;
                    if (t57Var2 != null) {
                        this.d9 = (t57Var2.m.e - this.xd) + M2;
                    }
                } else {
                    float M3 = gl.M(8.0f) + lc2Var.k1;
                    this.d9 = M3;
                    t57 t57Var3 = this.L;
                    if (t57Var3 != null) {
                        this.d9 = (t57Var3.m.g - this.xd) + M3;
                    }
                    if (v2()) {
                        this.d9 = Math.min(this.d9, getCompactRight() - gl.M(32.0f));
                    }
                }
                float f5 = 0.0f;
                if (this.R8 == 4) {
                    this.e9 = gl.M(6.0f);
                } else {
                    float M4 = (this.e7 + lc2Var.j0) - gl.M(41.0f);
                    this.e9 = M4;
                    y57 y57Var = this.Q5;
                    if (y57Var.D == 19 && y57Var.v2 < this.O9) {
                        M4 -= gl.M(22.0f);
                        this.e9 = M4;
                    }
                    t57 t57Var4 = this.L;
                    if (t57Var4 != null) {
                        s57 s57Var = t57Var4.m;
                        float f6 = M4 + s57Var.h;
                        this.e9 = f6;
                        if (s57Var.j) {
                            this.e9 = f6 - getTranslationY();
                        }
                    }
                    if (this.Q5.N5()) {
                        f79 f79Var = this.O;
                        f79Var.getClass();
                        if (this.Lb) {
                            this.e9 -= (1.0f - getVideoTranscriptionProgress()) * f79Var.i(lc2Var.L1);
                        } else if (f79Var.a > 0.0f) {
                            this.e9 -= f79Var.i(lc2Var.L1);
                        }
                    }
                }
                if (this.R8 != 4) {
                    float M5 = ((this.e7 + lc2Var.j0) - gl.M(32.0f)) / 2.0f;
                    if (this.e9 < M5) {
                        this.e9 = M5;
                    }
                }
                if (this.Q5.D == 19) {
                    if (this.R8 == 3 && this.n7 != null) {
                        this.e9 = gl.M(18.0f);
                    } else {
                        this.e9 = 0.0f;
                    }
                }
                if (!this.Q5.O3() && this.Lb && !this.R1) {
                    if (this.G6) {
                        M = (gl.c3(this.X6, w2()) - gl.u) * 0.7f;
                    } else {
                        M = gl.M(50.0f);
                    }
                    if (this.Mb) {
                        f4 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f4 = 0.0f;
                    }
                    if (this.Mb) {
                        f5 = gl.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (lc2Var.l2) {
                        boolean z3 = this.Mb;
                        float f7 = lc2Var.L1;
                        if (!z3) {
                            f7 = 1.0f - f7;
                        }
                        f4 = (1.0f - getVideoTranscriptionProgress()) * f7 * M;
                        boolean z4 = this.Mb;
                        float f8 = lc2Var.L1;
                        if (!z4) {
                            f8 = 1.0f - f8;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f8 * gl.M(28.0f);
                    }
                    this.d9 -= f4;
                    this.e9 -= f5;
                    if (v2()) {
                        float compactRight = getCompactRight() - gl.M(32.0f);
                        this.d9 = gl.S1(Math.min(this.U0.w() + gl.M(8.0f), compactRight), Math.min(this.d9 + f4, compactRight), getVideoTranscriptionProgress());
                    }
                }
                this.S8 = true;
                if (this.R8 == 3) {
                    if (!this.y || y57.Q4(this.Q5.k)) {
                        U0(canvas, 1.0f);
                    }
                } else if (!jpa.f0) {
                    float f9 = this.d9;
                    float f10 = this.e9;
                    float M6 = gl.M(32.0f) + f9;
                    float f11 = this.e9;
                    if (this.T8 == 5) {
                        f = 64.0f;
                    } else {
                        f = 32.0f;
                    }
                    RectF rectF = this.c4;
                    rectF.set(f9, f10, M6, f11 + gl.M(f));
                    if (rectF.right >= getMeasuredWidth()) {
                        this.S8 = false;
                        return;
                    }
                    int i2 = (int) ((1.0f - this.E.e) * 255.0f);
                    if (i2 != 255) {
                        float f12 = this.d9;
                        f2 = 32.0f;
                        z2 = false;
                        i = canvas.saveLayerAlpha(f12, this.e9, gl.M(32.0f) + f12, this.e9 + gl.M(64.0f), i2);
                    } else {
                        f2 = 32.0f;
                        z2 = false;
                        i = -1;
                    }
                    C();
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
                            float M7 = gl.M(16.0f);
                            fArr[3] = M7;
                            fArr[2] = M7;
                            fArr[1] = M7;
                            fArr[z5 ? 1 : 0] = M7;
                        } else {
                            f3 = 2.0f;
                        }
                        if (this.c9 == null) {
                            this.c9 = r3;
                            float M8 = gl.M(16.0f);
                            float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                        }
                        RectF rectF2 = gl.P;
                        float f13 = this.d9;
                        rectF2.set(f13, this.e9, gl.M(f2) + f13, this.e9 + gl.M(f2));
                        Path path3 = this.Z8;
                        float[] fArr3 = this.b9;
                        Path.Direction direction = Path.Direction.CW;
                        path3.addRoundRect(rectF2, fArr3, direction);
                        rectF2.set(this.d9, this.e9 + gl.M(f2), this.d9 + gl.M(f2), this.e9 + gl.M(64.0f));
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
                        float M9 = gl.M(16.0f);
                        float M10 = gl.M(16.0f);
                        if (this.U8) {
                            str = "paintChatActionBackgroundSelected";
                        }
                        canvas.drawRoundRect(rectF, M9, M10, c2(str));
                    }
                    if (i2()) {
                        canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), pqb.h2);
                    }
                    byte b2 = this.R8;
                    if (b2 == 2) {
                        Drawable b22 = b2("drawableGoIcon");
                        jf0.w(b22, (this.d9 + gl.M(16.0f)) - (b22.getIntrinsicWidth() / f3), (this.e9 + gl.M(16.0f)) - (b22.getIntrinsicHeight() / f3));
                        b22.draw(canvas);
                    } else {
                        float f14 = this.d9;
                        if (b2 == 4) {
                            int M11 = (int) (f14 + gl.M(16.0f));
                            int M12 = (int) (this.e9 + gl.M(16.0f));
                            Drawable b23 = b2("drawableCloseIcon");
                            int intrinsicWidth = b23.getIntrinsicWidth() / 2;
                            int intrinsicHeight = b23.getIntrinsicHeight() / 2;
                            b23.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                            jf0.w(b23, this.d9 + gl.M(4.0f), this.e9 + gl.M(4.0f));
                            canvas.save();
                            canvas.scale(0.65f, 0.65f, b23.getBounds().centerX(), b23.getBounds().centerY());
                            b23.draw(canvas);
                            canvas.restore();
                            if (this.T8 == 5) {
                                Drawable b24 = b2("drawableMoreIcon");
                                int intrinsicWidth2 = b24.getIntrinsicWidth() / 2;
                                int intrinsicHeight2 = b24.getIntrinsicHeight() / 2;
                                b24.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                                jf0.w(b24, this.d9 + gl.M(4.0f), this.e9 + gl.M(34.0f));
                                b24.draw(canvas);
                            }
                        } else {
                            int M13 = (int) (f14 + gl.M(16.0f));
                            int M14 = (int) (this.e9 + gl.M(16.0f));
                            Drawable b25 = b2("drawableShareIcon");
                            int intrinsicWidth3 = b25.getIntrinsicWidth() / 2;
                            int intrinsicHeight3 = b25.getIntrinsicHeight() / 2;
                            b25.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                            jf0.w(b25, this.d9 + gl.M(4.0f), this.e9 + gl.M(4.0f));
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
        y57 y57Var;
        int i;
        if (v2() && !this.F && (i = (y57Var = this.Q5).D) != 16 && i != 27 && !y57Var.g3() && !this.Q5.q4()) {
            y57 y57Var2 = this.Q5;
            if (y57Var2.G != null || y57Var2.Z0() != 0 || this.Q5.k.post) {
                q57 q57Var = this.M;
                if (q57Var == null || (q57Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void x3(float f, float f2, float f3, float f4) {
        ml mlVar = this.U0;
        mlVar.i0(f, f2, f3, f4);
        byte b = this.M1;
        if (b != 4 && b != 2) {
            return;
        }
        this.M3 = (int) (mlVar.L0 + gl.M(8.0f));
        int M = (int) (mlVar.M0 + gl.M(8.0f));
        this.N3 = M;
        int i = this.M3;
        int M2 = gl.M(24.0f) + this.N3;
        this.R0.p(i, M, gl.M(24.0f) + i, M2);
        this.K3 = (int) dp1.z(mlVar.N0, gl.M(48.0f), 2.0f, f);
        int z = (int) dp1.z(mlVar.O0, gl.M(48.0f), 2.0f, mlVar.M0);
        this.L3 = z;
        int i2 = this.K3;
        int i3 = this.L3;
        this.Q0.p(i2, z, gl.M(48.0f) + i2, gl.M(48.0f) + i3);
    }

    public final boolean y() {
        if (this.Q5.t2() && !this.Q5.O0 && this.Z9 == 0.0f && this.V0.n() != null) {
            return false;
        }
        return true;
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
            this.D2 = gl.M(33.0f);
            CharSequence charSequence = this.z2;
            if (charSequence == null) {
                byte b = this.y2;
                if (b == 12) {
                    charSequence = sc6.M0(2131747527, null);
                } else if (b == 1) {
                    charSequence = sc6.M0(2131747531, null);
                } else if (b == 29) {
                    charSequence = sc6.M0(2131747528, null);
                } else if (b == 13) {
                    charSequence = sc6.M0(2131745321, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = sc6.M0(2131747505, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = sc6.M0(2131747535, null);
                } else if (b == 10) {
                    charSequence = sc6.M0(2131747532, null);
                } else if (b == 2) {
                    charSequence = sc6.M0(2131747519, null);
                } else if (b == 3) {
                    charSequence = sc6.M0(2131747506, null);
                } else if (b == 5) {
                    charSequence = sc6.M0(2131743200, null);
                } else if (b == 6) {
                    charSequence = sc6.M0(2131747533, null);
                } else if (b == 7) {
                    charSequence = sc6.M0(2131747503, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = sc6.M0(2131743011, null);
                    } else if (b == 14) {
                        charSequence = sc6.M0(2131743202, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = sc6.M0(2131752891, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = sc6.M0(2131747508, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = sc6.M0(2131743185, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = sc6.M0(2131753331, null);
                        } else if (b == 20) {
                            charSequence = sc6.M0(2131747523, null);
                        } else if (b == 21) {
                            charSequence = sc6.M0(2131754215, null);
                        } else if (b == 23) {
                            charSequence = sc6.M0(2131747504, null);
                        } else if (b == 24) {
                            charSequence = sc6.M0(2131747526, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.Id;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.a6).getCurrentTime()) {
                                    charSequence = sc6.M0(2131747520, null);
                                    z = false;
                                } else {
                                    if (this.Id.sold_out) {
                                        charSequence = sc6.M0(2131747521, null);
                                    } else {
                                        charSequence = sc6.M0(2131747522, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new fn2(2131231122, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = sc6.M0(2131747502, null);
                            }
                        } else if (b == 27) {
                            charSequence = sc6.M0(2131748826, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = sc6.M0(2131743201, null);
                        } else {
                            charSequence = sc6.M0(2131748939, null);
                        }
                    } else {
                        charSequence = sc6.M0(2131753601, null);
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) y57.n1(this.Q5.k).webpage;
                    if (tL_webPage != null && tL_webPage.url.contains("voicechat=")) {
                        charSequence = sc6.M0(2131743010, null);
                    } else {
                        charSequence = sc6.M0(2131743011, null);
                    }
                }
            }
            if (this.Q5.q4() && this.b7 < (measureText = (int) (pqb.M2.measureText(charSequence, 0, charSequence.length()) + gl.M(75.0f)))) {
                this.b7 = measureText;
            }
            int M = this.b7 - gl.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, pqb.M2, M, TextUtils.TruncateAt.END), pqb.M2, gl.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            this.D2 = i2 - gl.M(f2);
            int M2 = gl.M(46.0f) + this.v0;
            this.v0 = M2;
            if (this.Q5.D == 12) {
                this.v0 = gl.M(14.0f) + M2;
            }
            if (this.Q5.q4()) {
                this.v0 = gl.M(2.0f) + this.v0;
            }
            StaticLayout staticLayout2 = this.r2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.D2 - Math.ceil(this.r2.getLineWidth(0)))) / 2;
                if (this.y2 == 0) {
                    i = gl.M(8.0f);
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
        this.hd.setColor(pqb.p1(f * 0.2f, i));
        this.hd.setPathEffect(i76.c());
        canvas.drawPath(path, this.hd);
        canvas.restore();
    }

    public final boolean y2() {
        if (this.Q5 != null && this.L == null && !this.B5 && x2() && H2()) {
            return true;
        }
        return false;
    }

    public final void y3(defpackage.y57 r116, defpackage.t57 r117, boolean r118, boolean r119, boolean r120, boolean r121) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.y3(y57, t57, boolean, boolean, boolean, boolean):void");
    }

    public final void z0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.z0(long, long):void");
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
        y57 y57Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.M1 != 7 || ((y57Var = this.Q5) != null && y57Var.f4())) {
            photoBottom = getPhotoBottom() + this.w0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.O.i(this.vb.L1) + gl.M(this.K ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - gl.M(8.5f);
        y57 y57Var2 = this.Q5;
        float M4 = (y57Var2 == null || !y57Var2.M2()) ? 0.0f : gl.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            qj7 qj7Var = pqb.E3;
            if (I3()) {
                if (this.Q5.O5()) {
                    f5 = 1.0f;
                    v0 = pqb.v0(pqb.Zc, this.dc);
                    int i2 = this.d7;
                    f8 = z5 ? 24.0f : 22.0f;
                    qj7Var.getClass();
                    f7 = 4.0f;
                    jf0.w(qj7Var, ((i2 - gl.M(f8)) - gl.M(12.0f)) + M4, (M3 - gl.M(12.0f)) + f2);
                    qj7Var.setAlpha((int) (this.k4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    v0 = pqb.v0(pqb.kd, this.dc);
                    int i3 = this.d7;
                    f8 = z5 ? 24.0f : 22.0f;
                    qj7Var.getClass();
                    jf0.w(qj7Var, ((i3 - gl.M(f8)) - gl.M(12.0f)) + M4, (M3 - gl.M(12.0f)) + f2);
                    qj7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                v0 = pqb.v0(pqb.Eb, this.dc);
                qj7Var.getClass();
                f6 = 18.5f;
                jf0.w(qj7Var, (this.d7 - gl.M(18.5f)) - gl.M(12.0f), ((f3 - gl.M(8.5f)) - gl.M(12.0f)) + f2);
                qj7Var.setAlpha((int) (f10 * 255.0f));
            }
            qj7Var.a(v0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, qj7Var.getBounds().centerX(), qj7Var.getBounds().centerY());
            }
            qj7Var.draw(canvas);
            qj7Var.setAlpha(255);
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
                            canvas.translate(gl.M(4.8f) * (f5 - f4), 0.0f);
                        }
                        jf0.w(drawable, ((this.d7 - gl.M(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        jf0.w(drawable, ((this.d7 - gl.M(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.k4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * gl.M(4.8f), 0.0f);
                        }
                        jf0.w(pqb.F3, (this.d7 - gl.M(z5 ? 28.3f : 26.3f)) - pqb.F3.getIntrinsicWidth(), (M3 - pqb.F3.getIntrinsicHeight()) + f2);
                    } else {
                        jf0.w(pqb.F3, (this.d7 - gl.M(z5 ? 23.5f : 21.5f)) - pqb.F3.getIntrinsicWidth(), (M3 - pqb.F3.getIntrinsicHeight()) + f2);
                    }
                    pqb.F3.setAlpha((int) (this.k4 * 255.0f * f10));
                    drawable = pqb.F3;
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
                        canvas.translate((f5 - f4) * gl.M(f7), 0.0f);
                    }
                    b2 = b2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    jf0.w(b2, ((this.d7 - gl.M(22.5f)) - b2.getIntrinsicWidth()) + M4, ((f3 - gl.M((this.G || this.F) ? 9.0f : 8.0f)) - b2.getIntrinsicHeight()) + f2);
                } else {
                    b2 = b2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    jf0.w(b2, ((this.d7 - gl.M(f6)) - b2.getIntrinsicWidth()) + M4, ((f3 - gl.M((this.G || this.F) ? 9.0f : 8.0f)) - b2.getIntrinsicHeight()) + f2);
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
                Drawable b22 = this.Q5.O5() ? b2("drawableMsgStickerHalfCheck") : pqb.G3;
                jf0.w(b22, ((this.d7 - gl.M(z5 ? 23.5f : 21.5f)) - b22.getIntrinsicWidth()) + M4, (M3 - b22.getIntrinsicHeight()) + f2);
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
                jf0.w(b23, (this.d7 - gl.M(18.0f)) - b23.getIntrinsicWidth(), ((f3 - gl.M((this.G || this.F) ? 9.0f : 8.0f)) - b23.getIntrinsicHeight()) + f2);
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
                M = i4 - gl.M(34.5f);
                M2 = gl.M(26.5f);
            } else {
                M = i4 - gl.M(32.0f);
                if (!this.G && !this.F) {
                    f11 = 21.0f;
                }
                M2 = gl.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.c4;
            rectF.set((int) (M + M4), f12, gl.M(14.0f) + i, gl.M(14.0f) + f12);
            int alpha = pqb.b2.getAlpha();
            pqb.b2.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, gl.M(f5), gl.M(f5), pqb.b2);
            pqb.b2.setAlpha(alpha);
            jf0.w(pqb.j4, gl.M(6.0f) + i, f12 + gl.M(2.0f));
            pqb.j4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, pqb.j4.getBounds().centerX(), pqb.j4.getBounds().centerY());
            }
            pqb.j4.draw(canvas);
            pqb.j4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final boolean z2(y57 y57Var) {
        int i = y57.n1(this.Q5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.a6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - y57Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - y57Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public void z3(y57 y57Var, t57 t57Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.O0) {
            y3(y57Var, t57Var, z, z2, z3, z4);
            return;
        }
        this.R5 = y57Var;
        this.S5 = t57Var;
        this.U5 = z;
        this.T5 = z2;
        this.V5 = z3;
        this.W5 = z4;
    }

    @Override
    public final void v0(float f, int i) {
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }

    @Override
    public void invalidate(int i, int i2, int i3, int i4) {
        yb2 yb2Var;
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
            if (!this.jc || (yb2Var = this.fb) == null) {
                return;
            }
            yb2Var.d();
        }
    }

    public void setBackgroundTopY(int i) {
        int i2;
        int i3;
        y47 y47Var = this.L6;
        int i4 = this.L0;
        int i5 = this.M0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = gl.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.N0;
                y47Var.p((int) (i + f), i3, i2, (int) f, this.qb, this.rb, this.F, (this.G && this.vb.A0 == 1.0f) ? false : true);
                y47Var.u = j2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.N0;
        y47Var.p((int) (i + f2), i3, i2, (int) f2, this.qb, this.rb, this.F, (this.G && this.vb.A0 == 1.0f) ? false : true);
        y47Var.u = j2();
    }

    public ec2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
