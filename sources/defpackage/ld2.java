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
public class ld2 extends hg0 implements j5a, qr5, ms3, ttb, nt7, sa4, so5, my5 {
    public static final float[] Md = new float[8];
    public static TextPaint Nd;
    public static TextPaint Od;
    public int A0;
    public long A1;
    public int A2;
    public StaticLayout A3;
    public final ArrayList A4;
    public int A5;
    public boolean A6;
    public boolean A7;
    public asb A8;
    public boolean A9;
    public TLRPC.Chat Aa;
    public boolean Ab;
    public boolean Ac;
    public float Ad;
    public boolean B0;
    public boolean B1;
    public int B2;
    public un B3;
    public gf6 B4;
    public boolean B5;
    public boolean B6;
    public final Rect B7;
    public int B8;
    public float B9;
    public TLRPC.FileLocation Ba;
    public boolean Bb;
    public int Bc;
    public final ry1 Bd;
    public boolean C0;
    public boolean C1;
    public int C2;
    public un C3;
    public ArrayList C4;
    public String C5;
    public int C6;
    public boolean C7;
    public int C8;
    public float C9;
    public String Ca;
    public final um Cb;
    public gd2 Cc;
    public RectF Cd;
    public final Rect D0;
    public byte D1;
    public int D2;
    public StaticLayout D3;
    public CharacterStyle D4;
    public TLRPC.Message D5;
    public float D6;
    public final ImageReceiver D7;
    public gl8 D8;
    public StaticLayout D9;
    public Object Da;
    public g54 Db;
    public Drawable Dc;
    private final Path Dd;
    public final dn0 E;
    public int E0;
    public float E1;
    public boolean E2;
    public long E3;
    private Path E4;
    public boolean E5;
    public long E6;
    public final pc0 E7;
    public boolean E8;
    public int E9;
    public long Ea;
    public boolean Eb;
    public final AtomicReference Ec;
    public ColorFilter[] Ed;
    public boolean F;
    public int F0;
    public boolean F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public int F5;
    public boolean F6;
    public boolean F7;
    public boolean F8;
    private Path F9;
    public String Fa;
    public final zc2 Fb;
    public long Fc;
    public int[] Fd;
    public boolean G;
    public int G0;
    public byte G1;
    public boolean G2;
    public asb G3;
    public final ad2 G4;
    public int G5;
    public boolean G6;
    public boolean G7;
    public boolean G8;
    public final StaticLayout[] G9;
    public cm Ga;
    public int Gb;
    public int Gc;
    public Paint Gd;
    public boolean H;
    public int H0;
    public float H1;
    public u51 H2;
    public asb H3;
    public final q5a H4;
    public boolean H5;
    public boolean H6;
    public boolean H7;
    public boolean H8;
    public int H9;
    public cm Ha;
    public int Hb;
    public int Hc;
    public float Hd;
    public boolean I;
    public int I0;
    public int I1;
    public int I2;
    public asb I3;
    public final v7 I4;
    public boolean I5;
    public boolean I6;
    public final ImageReceiver I7;
    public int I8;
    public boolean I9;
    public TLRPC.User Ia;
    public float Ib;
    public int Ic;
    public float Id;
    public boolean J;
    public boolean J0;
    public int J1;
    public final Drawable[] J2;
    public boolean J3;
    public int J4;
    public float J5;
    public boolean J6;
    public int J7;
    public int J8;
    public float J9;
    public TLRPC.User Ja;
    public boolean Jb;
    public int Jc;
    public int Jd;
    public boolean K;
    public boolean K0;
    public long K1;
    public final jd2[] K2;
    public boolean K3;
    public int K4;
    public boolean K5;
    public boolean K6;
    public Drawable[] K7;
    public int K8;
    public int K9;
    public TLRPC.Chat Ka;
    public ValueAnimator Kb;
    public float Kc;
    public int Kd;
    public z87 L;
    public int L0;
    public long L1;
    public final int[] L2;
    public boolean L3;
    public boolean L4;
    public final ArrayList L5;
    public boolean L6;
    public int[] L7;
    public final Rect L8;
    public int L9;
    public String La;
    public byte Lb;
    public float Lc;
    public TL_stars.StarGift Ld;
    public w87 M;
    public int M0;
    public byte M1;
    public final RectF M2;
    public boolean M3;
    public tc2 M4;
    public xc2 M5;
    public int M6;
    public Drawable M7;
    public final RectF M8;
    public final float[] M9;
    public String Ma;
    public final zc2 Mb;
    public m50 Mc;
    public boolean N;
    public float N0;
    public TLRPC.Document N1;
    public final int[] N2;
    public int N3;
    public uc2 N4;
    public int N5;
    public boolean N6;
    public Drawable N7;
    private final Path N8;
    public float N9;
    public boolean Na;
    public final SparseArray Nb;
    public ofa Nc;
    public final ob9 O;
    public boolean O0;
    public boolean O1;
    public float O2;
    public int O3;
    public StaticLayout O4;
    public boolean O5;
    public d87 O6;
    public int O7;
    public final float[] O8;
    public float O9;
    public boolean Oa;
    public boolean Ob;
    public boolean Oc;
    public final v15 P;
    public boolean P0;
    public oo3 P1;
    public SpannableStringBuilder P2;
    public int P3;
    public double P4;
    public boolean P5;
    public d87 P6;
    public boolean P7;
    public um P8;
    public StaticLayout P9;
    public boolean Pa;
    public boolean Pb;
    public boolean Pc;
    public final x15 Q;
    public final RadialProgress2 Q0;
    public int Q1;
    public boolean Q2;
    public int Q3;
    public int Q4;
    public int Q5;
    public int Q6;
    public boolean Q7;
    public oa6 Q8;
    public int Q9;
    public lm Qa;
    public float Qb;
    public hn7 Qc;
    public boolean R;
    public final RadialProgress2 R0;
    public boolean R1;
    public boolean R2;
    public int R3;
    public int R4;
    public swa R5;
    public int R6;
    public boolean R7;
    public gf6 R8;
    public int R9;
    public lm Ra;
    public float Rb;
    public boolean Rc;
    public long S;
    public boolean S0;
    public boolean S1;
    public long S2;
    public boolean S3;
    public final ArrayList S4;
    public boolean S5;
    public int S6;
    public CheckBoxBase S7;
    public ArrayList S8;
    public int S9;
    public lm Sa;
    public float Sb;
    public final vc2 Sc;
    public asb T;
    public final int[] T0;
    public boolean T1;
    public boolean T2;
    public boolean T3;
    public final ArrayList T4;
    public e97 T5;
    public int T6;
    public StaticLayout T7;
    public boolean T8;
    public int T9;
    public lm Ta;
    public float Tb;
    public Runnable Tc;
    public oa6 U;
    public final vl U0;
    public boolean U1;
    public boolean U2;
    public boolean U3;
    public float U4;
    public e97 U5;
    public int U6;
    public StaticLayout U7;
    public byte U8;
    public CharSequence U9;
    public lm Ua;
    public long Ub;
    public Runnable Uc;
    public CornerPathEffect V;
    public final ImageReceiver V0;
    public boolean V1;
    public int V2;
    public int V3;
    public int V4;
    public z87 V5;
    public boolean V6;
    public final AtomicReference V7;
    public boolean V8;
    public boolean V9;
    public u51 Va;
    public float Vb;
    public int Vc;
    public int W;
    public ColorMatrixColorFilter W0;
    public int W1;
    public bd2 W2;
    public int W3;
    public int W4;
    public boolean W5;
    public ofc W6;
    public final ImageReceiver W7;
    public byte W8;
    public boolean W9;
    public u51 Wa;
    public float Wb;
    public int Wc;
    public final pc0 X0;
    public int X1;
    public int X2;
    public int X3;
    public float X4;
    public boolean X5;
    public ofc X6;
    public int X7;
    public boolean X8;
    public Paint X9;
    public u51 Xa;
    public boolean Xb;
    public boolean Xc;
    public od2 Y0;
    public int Y1;
    public fg0 Y2;
    public int Y3;
    public boolean Y4;
    public boolean Y5;
    public int Y6;
    public int Y7;
    public boolean Y8;
    Path Y9;
    public float Ya;
    public float Yb;
    public float Yc;
    public pc1 Z0;
    public int Z1;
    public boolean Z2;
    public byte Z3;
    public boolean Z4;
    public boolean Z5;
    public boolean Z6;
    public float Z7;
    public boolean Z8;
    private Path Z9;
    public float Za;
    public float Zb;
    public Paint Zc;
    public long a0;
    public Paint a1;
    public int a2;
    public boolean a3;
    public int a4;
    public boolean a5;
    public jh5 a6;
    public boolean a7;
    public int a8;
    public byte a9;
    public final float[] aa;
    public fg0 ab;
    public float ac;
    public Drawable ad;
    public asb b0;
    public u89 b1;
    public int b2;
    public int b3;
    public boolean b4;
    public boolean b5;
    public AnimatorSet b6;
    public boolean b7;
    public int b8;
    public boolean b9;
    public swa ba;
    private Path bb;
    public int bc;
    public boolean bd;
    public oa6 c0;
    public Paint c1;
    public int c2;
    public fg0 c3;
    public boolean c4;
    public boolean c5;
    public final int c6;
    public float c7;
    public int c8;
    private Path c9;
    public float ca;
    public final RectF cb;
    public boolean cc;
    public qmb cd;
    public CornerPathEffect d0;
    public Paint d1;
    public float d2;
    public int d3;
    public boolean d4;
    public boolean d5;
    public final int d6;
    public int d7;
    public int d8;
    private Path d9;
    public float da;
    public final RectF db;
    public final c87 dc;
    public int dd;
    public int e0;
    public Paint e1;
    public float e2;
    public fg0 e3;
    public final RectF e4;
    public boolean e5;
    public boolean e6;
    public int e7;
    public int e8;
    public float[] e9;
    public float ea;
    public int eb;
    public hmc ec;
    public gd2 ed;
    public boolean f;
    public p5c f0;
    public zab f1;
    public int f2;
    public boolean f3;
    public final RectF f4;
    public boolean f5;
    public int f6;
    public boolean f7;
    public boolean f8;
    public float[] f9;
    public float fa;
    public float fb;
    public cd2 fc;
    public StaticLayout fd;
    public int g0;
    public boolean g1;
    public StaticLayout g2;
    public final av9 g3;
    public TLObject g4;
    public int g5;
    public byte[] g6;
    public int g7;
    public boolean g8;
    public float g9;
    public rwa ga;
    public float gb;
    public hvb gc;
    public String gd;
    public boolean h;
    public nmb h0;
    public float h1;
    public StaticLayout h2;
    public StaticLayout h3;
    public TLRPC.PhotoSize h4;
    public float h5;
    public byte[] h6;
    public int h7;
    public boolean h8;
    public float h9;
    public Integer ha;
    public int hb;
    public final boolean hc;
    public oa6 hd;
    public int i0;
    public float i1;
    public float i2;
    public int i3;
    public TLRPC.PhotoSize i4;
    public boolean i5;
    public boolean i6;
    public CheckBoxBase[] i7;
    public boolean i8;
    public float i9;
    private Path ia;
    public fd2 ib;
    public final z17 ic;
    private final Path id;
    public long j0;
    public boolean j1;
    public float j2;
    public int j3;
    public BitmapDrawable j4;
    public boolean j5;
    public boolean j6;
    public qt5 j7;
    public boolean j8;
    public float j9;
    public float[] ja;
    public final v77 jb;
    public final ArrayList jc;
    public final RectF jd;
    public int k0;
    public boolean k1;
    public float k2;
    public boolean k3;
    public String k4;
    public float k5;
    public boolean k6;
    public gf6 k7;
    public um k8;
    public StaticLayout k9;
    public final float ka;
    public int kb;
    public final Stack kc;
    public Paint kd;
    public u51 l0;
    public CheckBoxBase l1;
    public float l2;
    public qd2 l3;
    public String l4;
    public int l5;
    public boolean l6;
    public float l7;
    public float l8;
    public int l9;
    public float la;
    public int lb;
    private final Path lc;
    public int ld;
    public cm m0;
    public CheckBoxBase m1;
    public boolean m2;
    public int m3;
    public boolean m4;
    public TLRPC.Poll m5;
    public boolean m6;
    public long m7;
    public float m8;
    public boolean m9;
    public float ma;
    public int mb;
    public boolean mc;
    public c97 md;
    public int n;
    public boolean n0;
    public boolean n1;
    public u51 n2;
    public int n3;
    public float n4;
    public ArrayList n5;
    public boolean n6;
    public ImageReceiver[] n7;
    public TLRPC.PhotoSize n8;
    public boolean n9;
    public StaticLayout na;
    public int nb;
    public aj2 nc;
    public boolean nd;
    public int o0;
    public boolean o1;
    public StaticLayout o2;
    public int o3;
    public float o4;
    public int o5;
    public boolean o6;
    public pc0[] o7;
    public int o8;
    public boolean o9;
    public int oa;
    public int ob;
    public final vc2 oc;
    public boolean od;
    public int p0;
    public float p1;
    public StaticLayout p2;
    public c97 p3;
    public long p4;
    public g0c p5;
    public boolean p6;
    public boolean[] p7;
    public Drawable p8;
    public StaticLayout p9;
    public String pa;
    public float pb;
    public final vc2 pc;
    public long pd;
    public int q0;
    public long q1;
    public StaticLayout q2;
    public c97 q3;
    public long q4;
    public um q5;
    public boolean q6;
    public StaticLayout q7;
    public ph9 q8;
    public final RectF q9;
    public swa qa;
    public boolean qb;
    public long qc;
    public long qd;
    public i94 r;
    public int r0;
    public int r1;
    public StaticLayout r2;
    public f89 r3;
    public boolean r4;
    public int r5;
    public boolean r6;
    public en r7;
    public ph9 r8;
    public u51 r9;
    private Path ra;
    public float rb;
    public float rc;
    public long rd;
    public boolean s;
    public nd2 s0;
    public ed0 s1;
    public float s2;
    public CharSequence s3;
    public boolean s4;
    public int s5;
    public boolean s6;
    public boolean s7;
    public ph9 s8;
    public RectF s9;
    public final float[] sa;
    public int sb;
    public float sc;
    public final RectF sd;
    public pd2 t0;
    public no2 t1;
    public float t2;
    public c97 t3;
    public pm t4;
    public boolean t5;
    public boolean t6;
    public int t7;
    public ph9 t8;
    public jn0 t9;
    public StaticLayout ta;
    public int tb;
    public d87[] tc;
    public final RectF td;
    public int u0;
    public ur4 u1;
    public boolean u2;
    public int u3;
    public za6 u4;
    public boolean u5;
    public boolean u6;
    public int u7;
    public ph9 u8;
    public int u9;
    public int ua;
    public int ub;
    public boolean uc;
    public Paint ud;
    public int v0;
    public boolean v1;
    public RectF v2;
    public float v3;
    public b97 v4;
    public float v5;
    public boolean v6;
    public boolean v7;
    public boolean v8;
    public float v9;
    public String va;
    public boolean vb;
    public boolean vc;
    public Paint vd;
    public nk1 w;
    public int w0;
    public boolean w1;
    public md2 w2;
    public float w3;
    public int w4;
    public int w5;
    public long w6;
    public int w7;
    public e7b w8;
    public float w9;
    public StaticLayout wa;
    public final boolean wb;
    public boolean wc;
    public float wd;
    public final vp8 x;
    public int x0;
    public boolean x1;
    public rd2 x2;
    public int x3;
    public final va6 x4;
    public float x5;
    public boolean x6;
    public int x7;
    public int x8;
    public float x9;
    public int xa;
    public float xb;
    public gd2 xc;
    public int xd;
    public boolean y;
    public int y0;
    public boolean y1;
    public byte y2;
    public int y3;
    public int y4;
    public float y5;
    public boolean y6;
    public int y7;
    public fg0 y8;
    public boolean y9;
    public String ya;
    public final sd2 yb;
    public gd2 yc;
    public c97 yd;
    public int z0;
    public boolean z1;
    public CharSequence z2;
    public int z3;
    public final ArrayList z4;
    public int z5;
    public boolean z6;
    public int z7;
    public asb z8;
    public boolean z9;
    public TLRPC.User za;
    public boolean zb;
    public boolean zc;
    public float zd;

    public ld2(Context context, int i, boolean z, z17 z17Var, hvb hvbVar) {
        super(context);
        boolean z2;
        this.h = true;
        this.x = new vp8((byte) 0);
        j63 j63Var = j63.h;
        this.E = new dn0(0, this, j63Var, 380L, false);
        this.O = new ob9(this);
        this.P = new v15(this);
        this.Q = new x15(this);
        this.D0 = new Rect();
        this.H0 = -1;
        this.I0 = -1;
        this.T0 = new int[4];
        this.J2 = new Drawable[2];
        this.K2 = new jd2[2];
        this.L2 = new int[2];
        this.M2 = new RectF();
        this.N2 = new int[]{16842910, 16842919};
        this.m3 = -1;
        this.n3 = -1;
        this.e4 = new RectF();
        this.f4 = new RectF();
        this.n4 = 1.0f;
        this.o4 = 1.0f;
        this.w4 = -1;
        this.x4 = new va6(this);
        this.z4 = new ArrayList();
        this.A4 = new ArrayList();
        this.E4 = new Path();
        this.S4 = new ArrayList();
        this.T4 = new ArrayList();
        this.V4 = -1;
        this.W4 = -1;
        this.Y4 = true;
        this.L5 = new ArrayList();
        this.f6 = -1;
        this.G6 = true;
        this.L6 = true;
        this.e7 = 100;
        this.B7 = new Rect();
        this.V7 = new AtomicReference();
        this.L8 = new Rect();
        this.M8 = new RectF();
        this.N8 = new Path();
        this.O8 = new float[8];
        this.q9 = new RectF();
        this.G9 = new StaticLayout[2];
        this.M9 = new float[2];
        this.V9 = true;
        this.Z9 = new Path();
        this.aa = new float[8];
        this.ka = 1.0f;
        this.ra = new Path();
        this.sa = new float[8];
        this.cb = new RectF();
        this.db = new RectF();
        if (Build.VERSION.SDK_INT == 28) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.wb = z2;
        this.xb = 1.0f;
        this.yb = new sd2(this);
        this.Cb = new um(200L, this, j63.g);
        this.Fb = new zc2(this, (byte) 0);
        this.Mb = new zc2(this, (byte) 1);
        this.Nb = new SparseArray();
        this.bc = -1;
        this.dc = new c87();
        this.jc = new ArrayList();
        this.kc = new Stack();
        this.lc = new Path();
        this.oc = new vc2(this, (byte) 11);
        this.pc = new vc2(this, (byte) 2);
        this.wc = false;
        this.Ec = new AtomicReference();
        this.Fc = -1L;
        this.Rc = false;
        this.Sc = new vc2(this, (byte) 0);
        this.bd = true;
        this.id = new Path();
        this.jd = new RectF();
        this.ld = -1;
        this.sd = new RectF();
        this.td = new RectF();
        this.wd = 1.0f;
        this.Bd = new ry1(Float.class, "animationOffsetX", (byte) 1);
        this.Dd = new Path();
        this.d6 = i;
        this.gc = hvbVar;
        this.hc = z;
        this.ic = z17Var;
        if (z17Var == null) {
            this.ic = new z17(context, (byte) 20);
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
        this.jb = drawable;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.D7 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(pl.M(21.0f));
        this.E7 = new pc0((hvb) null);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.W7 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.q0(pl.M(4.0f));
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.I7 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.q0(pl.M(26.1f));
        this.c6 = os3.q(i).k();
        this.X0 = new pc0((hvb) null);
        vl vlVar = new vl(this, this, (byte) 3);
        this.U0 = vlVar;
        vlVar.A1 = true;
        vlVar.m0 = true;
        vlVar.h1 = this;
        ImageReceiver imageReceiver4 = new ImageReceiver(this);
        this.V0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.m0 = true;
        this.Q0 = new RadialProgress2(this, hvbVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, hvbVar);
        this.R0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(pl.M(15.0f));
        ad2 ad2Var = new ad2(this, this);
        this.G4 = ad2Var;
        ad2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        um umVar = new um(125L, 600L, j63Var);
        obj.v = umVar;
        obj.w = 1.0f;
        um umVar2 = new um(150L, j63.f);
        obj.B = umVar2;
        obj.J = false;
        if (q5a.N == null) {
            q5a.N = new Paint(1);
            q5a.O = new Paint(1);
            Paint paint = q5a.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            q5a.O.setStyle(style);
        }
        this.H4 = obj;
        obj.k = this;
        obj.n = this;
        umVar2.a = this;
        umVar.a = this;
        this.I4 = new v7(this, (byte) 1);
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
        drawable2.n = hvbVar;
        drawable2.j = this;
        this.g3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static void C3(bd2 bd2Var, c97 c97Var, int i, boolean z) {
        StaticLayout staticLayout;
        if (c97Var != null) {
            ArrayList arrayList = c97Var.f;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    bd2Var.f(((b97) arrayList.get(0)).e, z);
                    return;
                }
                bd2Var.b = lvb.o2;
                CharSequence charSequence = c97Var.a;
                if (charSequence == null) {
                    charSequence = "";
                }
                CharSequence charSequence2 = charSequence;
                if (i <= 0) {
                    Point point = pl.q;
                    i = Math.min(point.x, point.y);
                }
                int i2 = i;
                TextPaint textPaint = bd2Var.b;
                if (textPaint == null) {
                    textPaint = bd2Var.a;
                }
                TextPaint textPaint2 = textPaint;
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint2, i2).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
                } else {
                    staticLayout = new StaticLayout(charSequence2, textPaint2, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                bd2Var.f(staticLayout, z);
                return;
            }
        }
        bd2Var.f(null, z);
    }

    public static boolean F2(gd2 gd2Var, float f, float f2) {
        RectF rectF = gd2Var.d;
        if (f >= rectF.left - pl.M(6.0f) && f <= rectF.right + pl.M(6.0f) && f2 >= rectF.top - pl.M(4.0f) && f2 <= rectF.bottom + pl.M(4.0f)) {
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
        return u7b.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, pl.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static int M1(w87 w87Var) {
        int i = 0;
        if (w87Var != null) {
            if ((w87Var.l & 2) == 0) {
                i = pl.M(4.0f);
            }
            if ((w87Var.l & 1) == 0) {
                return pl.M(4.0f) + i;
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

    public static String O3(e97 e97Var, e97 e97Var2, boolean z, int i) {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!e97Var.w1 && !e97Var.r4() && !e97.b4(e97Var.k) && !e97.d5(e97Var.k)) {
            if (!e97Var.r1 || e97Var.k.date != 2147483646) {
                if (e97Var.V != 0) {
                    return ag6.T(e97Var.V) + ", " + ag6.D0().o0().format(e97Var.V * 1000);
                } else if (e97Var.j2) {
                    return ag6.T(e97Var2.k.date) + ", " + ag6.D0().o0().format(e97Var2.k.date * 1000);
                } else if (z) {
                    if (kh7.s1(e97Var.K1).n4.h0.f) {
                        if (i == 0 && e97Var.Z2()) {
                            i = ConnectionsManager.getInstance(e97Var.K1).getCurrentTime();
                        }
                        return ag6.L(i);
                    }
                    return ag6.M0(2131751167, null) + " " + ag6.D0().o0().format(e97Var2.k.date * 1000);
                } else if (e97Var.n2 && (messageFwdHeader = (message = e97Var.k).fwd_from) != null && ((messageFwdHeader.date != 0 || messageFwdHeader.saved_date != 0) && !(e97.o1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = e97Var.k.fwd_from;
                    int i2 = messageFwdHeader2.saved_date;
                    if (i2 == 0) {
                        i2 = messageFwdHeader2.date;
                    }
                    return ag6.O(i2);
                } else {
                    return ag6.D0().o0().format(e97Var2.k.date * 1000);
                }
            }
            return "";
        }
        return "";
    }

    public static boolean P2(String str) {
        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_channel_direct".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_aicomposetone".equals(str)) {
            return false;
        }
        return true;
    }

    public static SpannableStringBuilder P3(CharSequence charSequence) {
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

    public static android.graphics.PointF S1(int r3, int r4, int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.S1(int, int, int, int):android.graphics.PointF");
    }

    public static boolean W2() {
        return rc6.e(2);
    }

    public static StaticLayout X2(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder P3 = P3(charSequence);
        if (P3 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(P3, textPaint, i, truncateAt);
            int M = pl.M(2.0f) + Math.max(1, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())));
            return u7b.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    public static void Y0(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((pl.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static int[] Z1(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        cub cubVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof tfc) && (cubVar = ((tfc) characterStyle).a) != null && (messageEntity = cubVar.d) != null) {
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
        e97 e97Var;
        TLRPC.User user = this.za;
        if (user != null) {
            return uh3.c(user);
        }
        if (this.Aa != null && (e97Var = this.T5) != null && e97.B0(e97Var.k) != 1271266957 && this.Aa.signature_profiles) {
            long n = uh3.n(this.T5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.d6;
            if (i >= 0) {
                TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(n));
                if (X1 != null) {
                    return uh3.c(X1);
                }
            } else {
                TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    return uh3.c(M0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        TLRPC.User user = this.za;
        if (user != null) {
            return bjc.r(user);
        }
        TLRPC.Chat chat = this.Aa;
        e97 e97Var = this.T5;
        if (chat != null) {
            if (e97Var != null && e97.B0(e97Var.k) != 1271266957 && this.Aa.signature_profiles) {
                long n = uh3.n(this.T5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.d6;
                if (i >= 0) {
                    TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(n));
                    if (X1 != null) {
                        return bjc.r(X1);
                    }
                } else {
                    TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-n));
                    if (M0 != null) {
                        return M0.title;
                    }
                }
            }
            return this.Aa.title;
        } else if (e97Var != null && e97Var.r4()) {
            return this.T5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        e97 e97Var;
        TLRPC.User user = this.za;
        if (user != null) {
            Long i = bjc.i(user);
            TLRPC.User user2 = this.za;
            if (i != null) {
                TLRPC.EmojiStatus emojiStatus = user2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Fa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug;
                }
                return i;
            } else if (user2.premium) {
                return a.b.getDrawable(2131232315).mutate();
            } else {
                return null;
            }
        } else if (this.Aa != null && (e97Var = this.T5) != null && e97.B0(e97Var.k) != 1271266957 && this.Aa.signature_profiles) {
            long n = uh3.n(this.T5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.d6;
            if (i2 >= 0) {
                TLRPC.User X1 = kh7.s1(i3).X1(Long.valueOf(n));
                if (X1 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = X1.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Fa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return bjc.i(X1);
            }
            TLRPC.Chat M0 = kh7.s1(i3).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Fa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(uh3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (v2()) {
            return pl.M(24.0f);
        }
        if (J3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return pl.M(f);
    }

    private int getCompactHeaderColor() {
        return mo2.k(lvb.v0(lvb.Sa, this.gc), lvb.v0(lvb.ua, this.gc));
    }

    private int getCompactInShift() {
        if (v2()) {
            return (pl.M(16.0f) - pl.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (y2() && (i = this.Q9) > 0) {
            return pl.M(6.0f) + i;
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.A9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.Ea != 0) {
            compactLeft += pl.M(20.0f);
        }
        if (this.k9 != null) {
            compactLeft += this.l9;
        }
        if (this.Da != null && this.U6 <= 0) {
            compactLeft += pl.M(20.0f);
        }
        if (this.p9 != null) {
            int i = 0;
            float lineWidth = this.p9.getLineWidth(0) + pl.M(8.0f);
            if (this.m9) {
                i = pl.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + pl.M(6.0f);
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.J) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = pl.M(f) + this.Bc + this.yb.k0;
        StaticLayout staticLayout = this.k9;
        if (staticLayout != null && this.P9 != null && staticLayout.getLineCount() > 0 && this.P9.getLineCount() > 0) {
            M += this.k9.getLineBaseline(0) - this.P9.getLineBaseline(0);
        }
        z87 z87Var = this.L;
        if (z87Var != null) {
            y87 y87Var = z87Var.m;
            if (y87Var.j) {
                return (y87Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactSideButtonColumn() {
        e97 e97Var;
        if (this.Ob && this.U8 != 0 && (e97Var = this.T5) != null && e97Var.T4()) {
            return pl.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (v2()) {
            return pl.M(71.0f) * this.c7;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.b7) {
            return pl.M(71.0f);
        }
        return 0;
    }

    private kw1 getDraftMessageMeasureController() {
        fd2 fd2Var = this.ib;
        if (fd2Var != null) {
            return fd2Var.S();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.W0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            pl.n2(colorMatrix, 0.9f);
            pl.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.W0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private no2 getForwardVerifiedSpan() {
        no2 no2Var = this.t1;
        if (no2Var == null) {
            qo2 qo2Var = new qo2(getContext().getResources().getDrawable(2131232823).mutate(), getContext().getResources().getDrawable(2131232824).mutate());
            qo2Var.x = true;
            no2Var = new no2(0, qo2Var);
            this.t1 = no2Var;
            no2Var.d = false;
        }
        qo2 qo2Var2 = (qo2) no2Var.c;
        Drawable drawable = qo2Var2.a;
        int v0 = lvb.v0(lvb.z9, this.gc);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
        qo2Var2.b.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.A9, this.gc), mode));
        this.t1.c((int) (lvb.X2.getTextSize() * 0.95f));
        return this.t1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        e97 e97Var = this.T5;
        if (e97Var != null && e97Var.t1) {
            parentWidth = this.L0;
        }
        if (!pl.E && pl.Q1()) {
            if (!pl.P1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - pl.m1(parentWidth, 0, 0);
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
        return pl.M(f);
    }

    private int getNameHeight() {
        if (this.A9 && !w2()) {
            if (this.p9 == null) {
                return pl.M(31.0f);
            }
            return pl.M(37.66f);
        }
        return (int) (lvb.W2.getTextSize() + pl.M(5.0f));
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        sd2 sd2Var = this.yb;
        boolean z = sd2Var.Q2;
        boolean z2 = this.A9;
        float f3 = 0.0f;
        if (z) {
            f = pl.V1(!z2, z2, sd2Var.L1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = lvb.W2.getTextSize() + pl.M(5.0f);
        if (this.p9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = pl.M(f2);
        if (!w2()) {
            f3 = f;
        }
        return pl.T1(textSize, M, f3);
    }

    private ArrayList<TLRPC.Peer> getRecentRepliers() {
        TLRPC.MessageReplies messageReplies;
        z87 z87Var = this.L;
        if (z87Var != null && !z87Var.d.isEmpty() && (messageReplies = ((e97) this.L.d.get(0)).k.replies) != null) {
            return messageReplies.recent_repliers;
        }
        TLRPC.MessageReplies messageReplies2 = this.T5.k.replies;
        if (messageReplies2 != null) {
            return messageReplies2.recent_repliers;
        }
        return null;
    }

    private int getSelectionOverlayColor() {
        int i;
        hvb hvbVar = this.gc;
        if (hvbVar == null) {
            return 0;
        }
        e97 e97Var = this.T5;
        if (e97Var != null && e97Var.O3()) {
            i = lvb.Pc;
        } else {
            i = lvb.sa;
        }
        return hvbVar.i(i);
    }

    private float getUseTranscribeButtonProgress() {
        sd2 sd2Var = this.yb;
        boolean z = sd2Var.o1;
        boolean z2 = this.L4;
        if (z) {
            float f = sd2Var.L1;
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

    public static hd2 w0(int i, String str, int i2, float f) {
        hd2 hd2Var = new hd2();
        hd2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, lvb.M2, i2, TextUtils.TruncateAt.END), lvb.M2, pl.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        hd2Var.d = staticLayout;
        hd2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            hd2Var.c = ((float) (hd2Var.b - Math.ceil(hd2Var.d.getLineWidth(0)))) / 2.0f;
            hd2Var.c -= (int) hd2Var.d.getLineLeft(0);
        }
        return hd2Var;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            invalidate();
            r2();
        }
    }

    public final void A0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = kr5.z().t(ze4.C(document));
        if (t != null) {
            y0(t[0], t[1]);
        } else {
            y0(this.T5.H0, document.size);
        }
    }

    public void A1(float r16, android.graphics.Canvas r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.A1(float, android.graphics.Canvas, boolean):void");
    }

    public boolean A2() {
        if (((isPressed() && this.G6) || ((!this.G6 && this.z6) || this.A6)) && !N3() && !n2()) {
            e97 e97Var = this.T5;
            if (e97Var == null || !e97Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void A3(int i) {
        this.n = i;
    }

    public final void B() {
        StaticLayout staticLayout;
        if (this.T5.D == 20 && (staticLayout = this.na) != null) {
            vl vlVar = this.U0;
            this.la = cq1.y(vlVar.N0, staticLayout.getWidth(), 2.0f, this.Q6);
            this.ma = cq1.y(vlVar.O0, this.na.getHeight(), 2.0f, this.S6 + vlVar.M0);
        }
    }

    public final void B0(int i) {
        int i2;
        int v0;
        int i3;
        int i4;
        int i5;
        if (this.T5.G4()) {
            if (this.T5.P3()) {
                i5 = lvb.Ob;
            } else {
                i5 = lvb.Bd;
            }
            v0 = lvb.v0(i5, this.gc);
        } else {
            if (i == 0) {
                if (this.H5) {
                    if (this.T5.P3()) {
                        i3 = lvb.Ib;
                    } else {
                        i3 = lvb.od;
                    }
                    v0 = lvb.v0(i3, this.gc);
                } else {
                    ph9 ph9Var = this.r8;
                    if (ph9Var != null) {
                        v0 = ph9Var.h();
                    } else {
                        ph9 ph9Var2 = this.t8;
                        if (ph9Var2 != null) {
                            v0 = ph9Var2.h();
                        }
                    }
                }
            }
            if (this.T5.P3()) {
                i2 = lvb.Ob;
            } else {
                i2 = lvb.Bd;
            }
            v0 = lvb.v0(i2, this.gc);
        }
        Drawable[] drawableArr = this.J2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            dd2 dd2Var = new dd2(this, i);
            jd2[] jd2VarArr = this.K2;
            jd2VarArr[i] = dd2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.T5.P3()) {
                i4 = lvb.Ob;
            } else {
                i4 = lvb.Bd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{lvb.v0(i4, this.gc) & 436207615}), null, jd2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            lvb.F1(drawable, v0 & 436207615, true);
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
        sd2 sd2Var;
        int i7;
        float f6;
        boolean z4;
        float f7;
        boolean z5;
        int i8;
        ld2 ld2Var;
        String str;
        float f8;
        float M2;
        sd2 sd2Var2;
        boolean z6;
        float f9;
        int i9;
        sd2 sd2Var3;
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
        sd2 sd2Var4;
        float f14;
        float f15;
        boolean z15;
        int i13;
        boolean z16;
        e97 e97Var;
        TextPaint textPaint;
        int i14;
        int i15;
        ld2 ld2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!ld2Var2.V9 || ld2Var2.N) && ld2Var2.J3()) || staticLayout == null) {
            return;
        }
        e97 e97Var2 = ld2Var2.T5;
        if ((!e97Var2.Z || ld2Var2.M == null) && (i = e97Var2.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = lvb.T2;
                if (ld2Var2.v2()) {
                    i14 = ld2Var2.T5.P3() ? lvb.jc : lvb.ee;
                } else {
                    i14 = lvb.Zc;
                }
                int v0 = lvb.v0(i14, ld2Var2.gc);
                boolean A2 = ld2Var2.A2();
                e97 e97Var3 = ld2Var2.T5;
                if (A2) {
                    i15 = e97Var3.P3() ? lvb.ec : lvb.fe;
                } else {
                    i15 = e97Var3.P3() ? lvb.jc : lvb.ee;
                }
                textPaint2.setColor(mo2.f(ld2Var2.getVideoTranscriptionProgress(), v0, lvb.v0(i15, ld2Var2.gc)));
            } else {
                boolean J3 = ld2Var2.J3();
                e97 e97Var4 = ld2Var2.T5;
                if (J3) {
                    if (e97Var4.Q5()) {
                        lvb.T2.setColor(lvb.v0(lvb.Zc, ld2Var2.gc));
                    } else {
                        lvb.T2.setColor(lvb.v0(lvb.be, ld2Var2.gc));
                    }
                } else if (e97Var4.P3()) {
                    lvb.T2.setColor(lvb.v0(z2 ? lvb.ec : lvb.jc, ld2Var2.gc));
                } else {
                    lvb.T2.setColor(lvb.v0(z2 ? lvb.fe : lvb.ee, ld2Var2.gc));
                }
            }
            if (ld2Var2.y2()) {
                lvb.T2.setColor(lvb.v0(z2 ? lvb.de : lvb.ce, ld2Var2.gc));
            }
            float f16 = ld2Var2.getTransitionParams().K1 ? ld2Var2.getTransitionParams().L1 * f : f;
            if (f16 != 1.0f) {
                lvb.T2.setAlpha((int) (textPaint.getAlpha() * f16));
            }
            canvas2.save();
            if (ld2Var2.K && !ld2Var2.J3() && !ld2Var2.y2()) {
                canvas2.translate(0.0f, pl.M(2.0f));
            }
            float f17 = ld2Var2.h7;
            sd2 sd2Var5 = ld2Var2.yb;
            if (sd2Var5.x0) {
                f17 += sd2Var5.j0;
            }
            z87 z87Var = ld2Var2.L;
            if (z87Var == null || !z87Var.m.j) {
                f4 = f2;
            } else {
                f17 -= ld2Var2.getTranslationY();
                f4 = f2 + ld2Var2.L.m.g;
            }
            float f18 = f17;
            float f19 = f4;
            if (ld2Var2.K && ld2Var2.J3()) {
                f18 += pl.M(1.0f);
            }
            float f20 = f18;
            if (sd2Var5.x0) {
                float f21 = ld2Var2.Ad;
                f4 += f21;
                f19 += f21;
            }
            float f22 = f4;
            boolean P5 = ld2Var2.T5.P5();
            ob9 ob9Var = ld2Var2.O;
            if (P5) {
                ob9Var.getClass();
            }
            if (sd2Var5.U0) {
                f19 = wx6.B(1.0f, sd2Var5.L1, sd2Var5.Z0, f19);
            }
            float f23 = f19;
            boolean J32 = ld2Var2.J3();
            RectF rectF2 = ld2Var2.f4;
            vl vlVar = ld2Var2.U0;
            if (J32) {
                if (ld2Var2.A7) {
                    i10 = ld2Var2.v2() ? ld2Var2.getCommentButtonHeight() : pl.M(41.3f);
                } else {
                    i10 = 0;
                }
                int i16 = -i10;
                if (ld2Var2.T5.Q5()) {
                    c22 = ld2Var2.c2("paintChatActionBackground");
                } else {
                    c22 = ld2Var2.c2("paintChatTimeBackground");
                }
                int alpha = c22.getAlpha();
                float f24 = f16;
                lvb.T2.setAlpha((int) (ld2Var2.n4 * 255.0f * f24));
                e97 e97Var5 = ld2Var2.T5;
                if (e97Var5 == null || e97Var5.D != 4) {
                    f11 = f20;
                    f12 = f24;
                } else {
                    float f25 = vlVar.G() ? 1.0f : vlVar.i1;
                    if (!vlVar.E()) {
                        f25 = 0.0f;
                    }
                    f11 = f20;
                    f12 = pl.T1(0.35f, 1.0f, f25);
                }
                e97 e97Var6 = ld2Var2.T5;
                if (e97Var6 != null && e97Var6.B0) {
                    cm cmVar = ld2Var2.m0;
                    f12 *= cmVar == null ? 0.0f : cmVar.e();
                }
                c22.setAlpha((int) wub.C(alpha, ld2Var2.n4, f12, 0.6f));
                if (ld2Var2.h4()) {
                    int M4 = pl.M(8.0f);
                    int i17 = tla.T0;
                    if (i17 > 2) {
                        i17 -= 2;
                    }
                    M3 = Math.min(M4, pl.M(i17));
                    z13 = tla.T0 >= 10;
                    i2 = 2;
                } else {
                    byte b = ld2Var2.M1;
                    if (b != 7 && b != 6 && ld2Var2.T5.D != 19) {
                        int[] iArr = vlVar.X0;
                        i2 = 2;
                        M3 = Math.min(pl.M(8.0f), Math.max(iArr[2], iArr[3]));
                        z13 = tla.T0 >= 10;
                    } else {
                        i2 = 2;
                        int M5 = pl.M(4.0f);
                        e97 e97Var7 = ld2Var2.T5;
                        M3 = M5 + ((e97Var7 == null || !e97Var7.N2()) ? 0 : pl.M(8.0f));
                        z13 = false;
                    }
                }
                e97 e97Var8 = ld2Var2.T5;
                float M6 = f22 + ((e97Var8 == null || !e97Var8.N2()) ? 0 : pl.M(-6.0f));
                if (ld2Var2.j0 != 0) {
                    M6 -= pl.M(18.0f);
                }
                float M7 = M6 - pl.M(z13 ? 6.0f : 4.0f);
                e97 e97Var9 = ld2Var2.T5;
                float M8 = (e97Var9 == null || !e97Var9.N2()) ? 0.0f : pl.M(2.0f);
                float f26 = f12;
                float f27 = M6;
                if (ld2Var2.M1 != 7 || ((e97Var = ld2Var2.T5) != null && e97Var.g4())) {
                    photoBottom = ld2Var2.getPhotoBottom() + ld2Var2.w0;
                } else {
                    photoBottom = f11 - ((1.0f - ld2Var2.getVideoTranscriptionProgress()) * (ob9Var.i(sd2Var5.L1) + pl.M(ld2Var2.K ? 4.0f : 5.0f)));
                }
                float f28 = photoBottom;
                float M9 = f28 - pl.M(23.0f);
                float max = Math.max(pl.M(17.0f), lvb.T2.getTextSize() + pl.M(5.0f));
                float f29 = M7 - M8;
                float f30 = M8 + M7 + f3;
                int i18 = z13 ? 12 : 8;
                if (ld2Var2.T5.P3()) {
                    i11 = i18;
                    i12 = (ld2Var2.T5.D == 19 ? 4 : 0) + 20;
                } else {
                    i11 = i18;
                    i12 = 0;
                }
                rectF2.set(f29, M9, f30 + pl.M(i11 + i12), M9 + max);
                jh5 jh5Var = ld2Var2.a6;
                if (jh5Var != null) {
                    jh5Var.c(canvas2, rectF2, M3);
                } else if (!e97.b4(ld2Var2.T5.k)) {
                    if (ld2Var2.T5.u2() && ld2Var2.T5.D != 5) {
                        ld2Var2.E4.rewind();
                        float f31 = M3;
                        ld2Var2.E4.addRoundRect(rectF2, f31, f31, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(ld2Var2.E4);
                        ImageReceiver imageReceiver = ld2Var2.T5.n5() ? vlVar : ld2Var2.V0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.h(canvas2, null);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint c23 = ld2Var2.c2("paintChatTimeBackground");
                        int alpha3 = c23.getAlpha();
                        c23.setAlpha((int) (alpha3 * ld2Var2.o4 * 0.4f));
                        canvas2.drawRoundRect(rectF2, f31, f31, c23);
                        c23.setAlpha(alpha3);
                    } else {
                        ld2Var2.x();
                        float f32 = M3;
                        canvas2.drawRoundRect(rectF2, f32, f32, c22);
                        if (c22 == ld2Var2.c2("paintChatActionBackground") && ld2Var2.i2()) {
                            int alpha4 = lvb.h2.getAlpha();
                            lvb.h2.setAlpha((int) (alpha4 * ld2Var2.n4 * f26));
                            canvas2.drawRoundRect(rectF2, f32, f32, lvb.h2);
                            lvb.h2.setAlpha(alpha4);
                        }
                    }
                }
                c22.setAlpha(alpha);
                float f33 = -staticLayout.getLineLeft(0);
                e97 e97Var10 = ld2Var2.T5;
                float M10 = f33 + ((e97Var10 == null || !e97Var10.N2()) ? 0 : pl.M(-6.0f));
                if (ld2Var2.T5.P5()) {
                    ob9Var.getClass();
                }
                if ((!ne2.T(ld2Var2.Aa) || ld2Var2.Aa.megagroup) && (ld2Var2.T5.k.flags & 1024) == 0 && ld2Var2.wa == null && !ld2Var2.t6) {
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
                    float lineWidth = (ld2Var2.Q9 - staticLayout.getLineWidth(0)) + M10;
                    ob9Var.getClass();
                    int b2 = sd2Var5.b();
                    int i19 = sd2Var5.b2;
                    if (i19 >= 0 && i19 != b2 && !ld2Var2.Jb) {
                        ld2Var2.C0(i19, b2, z);
                    }
                    boolean z17 = ld2Var2.Jb;
                    if (z17) {
                        b2 = ld2Var2.Gb;
                    }
                    boolean z18 = (b2 & 4) != 0;
                    boolean z19 = (b2 & 8) != 0;
                    if (z17) {
                        int i20 = ld2Var2.Hb;
                        if ((i20 & 4) != 0) {
                            i13 = i20;
                            z16 = true;
                        } else {
                            i13 = i20;
                            z16 = false;
                        }
                        boolean z20 = (i13 & 8) != 0;
                        float f34 = i16;
                        sd2Var4 = sd2Var5;
                        f14 = lineWidth;
                        rectF = rectF2;
                        float f35 = f11;
                        c = 6;
                        c3 = 4;
                        z14 = false;
                        i5 = i16;
                        c2 = 7;
                        ld2Var2.T0(canvas2, z16, z20, f35, f24, f34, f27, 1.0f - ld2Var2.Ib, z2);
                        boolean z21 = z16;
                        boolean z22 = z20;
                        boolean z23 = z18;
                        boolean z24 = z19;
                        ld2Var2.T0(canvas, z23, z24, f35, f24, f34, f27, ld2Var2.Ib, z2);
                        f20 = f35;
                        f15 = f27;
                        z15 = z23;
                        f16 = f24;
                        if (!ld2Var2.T5.P3()) {
                            if (!z21 && !z22) {
                                ld2Var2.D1(canvas, f16, f34, f15, 1.0f - ld2Var2.Ib, z2);
                            }
                            if (!z15 && !z24) {
                                ld2Var2.D1(canvas, f16, f34, f15, ld2Var2.Ib, z2);
                            }
                        }
                    } else {
                        sd2Var4 = sd2Var5;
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
                        if (!ld2Var2.T5.P3() && !z25 && !z26) {
                            ld2Var2.D1(canvas, f24, i5, f27, 1.0f, z2);
                        }
                        ld2Var2 = this;
                        ld2Var2.T0(canvas, z25, z26, f36, f24, i5, f27, 1.0f, z2);
                        f20 = f36;
                        f15 = f27;
                        z15 = z25;
                        f16 = f24;
                    }
                    if (ld2Var2.T5.P3()) {
                        canvas2 = canvas;
                        ld2Var2.D1(canvas2, f16, i5, f15, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    sd2Var5 = sd2Var4;
                    sd2Var5.b2 = sd2Var4.b();
                    if (z15 && z && ld2Var2.getParent() != null) {
                        ((View) ld2Var2.getParent()).invalidate();
                    }
                    f13 = f14;
                }
                canvas2.save();
                float f37 = f23 + f13;
                ld2Var2.N9 = f37;
                float M11 = (f28 - pl.M(7.3f)) - staticLayout.getHeight();
                ld2Var2.O9 = M11;
                canvas2.translate(f37, M11);
                swa.g(canvas2, staticLayout);
                canvas2.restore();
                lvb.T2.setAlpha(255);
                z3 = z13;
                i8 = z14;
            } else {
                rectF = rectF2;
                i2 = 2;
                c = 6;
                c2 = 7;
                c3 = 4;
                if (ld2Var2.T5.r4()) {
                    i4 = -pl.M(48.0f);
                    if (ld2Var2.f7) {
                        i4 -= pl.M(4.0f);
                    }
                } else {
                    if (ld2Var2.A7) {
                        i3 = ld2Var2.v2() ? ld2Var2.getCommentButtonHeight() : pl.M(43.0f);
                    } else {
                        i3 = 0;
                    }
                    i4 = -i3;
                }
                i5 = i4;
                if (ld2Var2.y2()) {
                    M = ld2Var2.getCompactNameTimeY();
                } else {
                    M = ((f20 - pl.M((ld2Var2.G || ld2Var2.F) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i5;
                }
                float f38 = -staticLayout.getLineLeft(0);
                if (ld2Var2.T5.P5()) {
                    ob9Var.getClass();
                }
                if ((!ne2.T(ld2Var2.Aa) || ld2Var2.Aa.megagroup) && (ld2Var2.T5.k.flags & 1024) == 0 && ld2Var2.wa == null && !sd2Var5.G && !ld2Var2.t6 && !sd2Var5.C) {
                    i6 = 0;
                    f5 = M;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f38;
                    ob9Var.getClass();
                    int b3 = sd2Var5.b();
                    int i21 = sd2Var5.b2;
                    if (i21 >= 0 && i21 != b3 && !ld2Var2.Jb) {
                        ld2Var2.C0(i21, b3, z);
                    }
                    boolean z27 = ld2Var2.Jb;
                    if (z27) {
                        b3 = ld2Var2.Gb;
                    }
                    boolean z28 = (b3 & 4) != 0;
                    boolean z29 = (b3 & 8) != 0;
                    if (z27) {
                        int i22 = ld2Var2.Hb;
                        boolean z30 = (i22 & 4) != 0;
                        if ((i22 & 8) != 0) {
                            f7 = M;
                            z5 = true;
                        } else {
                            f7 = M;
                            z5 = false;
                        }
                        float f39 = i5;
                        sd2Var = sd2Var5;
                        i7 = 0;
                        f5 = f7;
                        float f40 = f16;
                        boolean z31 = z30;
                        ld2Var2.T0(canvas2, z31, z5, f20, f40, f39, f22, 1.0f - ld2Var2.Ib, z2);
                        boolean z32 = z5;
                        boolean z33 = z28;
                        boolean z34 = z29;
                        ld2Var2.T0(canvas, z33, z34, f20, f40, f39, f22, ld2Var2.Ib, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z33;
                        f16 = f40;
                        if (!ld2Var2.T5.P3()) {
                            if (!z31 && !z32) {
                                ld2Var2.D1(canvas, f16, f39, f6, 1.0f - ld2Var2.Ib, z2);
                            }
                            if (!z4 && !z34) {
                                ld2Var2.D1(canvas, f16, f39, f6, ld2Var2.Ib, z2);
                            }
                        }
                    } else {
                        sd2Var = sd2Var5;
                        i7 = 0;
                        boolean z35 = z28;
                        boolean z36 = z29;
                        f5 = M;
                        if (!ld2Var2.T5.P3() && !z35 && !z36) {
                            ld2Var2.D1(canvas, f16, i5, f22, 1.0f, z2);
                        }
                        ld2Var2 = this;
                        float f41 = f16;
                        ld2Var2.T0(canvas, z35, z36, f20, f41, i5, f22, 1.0f, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z35;
                        f16 = f41;
                    }
                    if (ld2Var2.T5.P3()) {
                        canvas2 = canvas;
                        ld2Var2.D1(canvas2, f16, i5, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    sd2Var5 = sd2Var;
                    sd2Var5.b2 = sd2Var.b();
                    if (z4 && z && ld2Var2.getParent() != null) {
                        ((View) ld2Var2.getParent()).invalidate();
                    }
                    f38 = lineWidth2;
                    i6 = i7;
                }
                canvas2.save();
                if (sd2Var5.U0 && sd2Var5.L1 != 1.0f) {
                    if (sd2Var5.V0 != null) {
                        canvas2.translate(f23 + f38, f5);
                        int alpha5 = lvb.T2.getAlpha();
                        lvb.T2.setAlpha((int) (alpha5 * sd2Var5.L1));
                        sd2Var5.V0.draw(canvas2);
                        lvb.T2.setAlpha(alpha5);
                        swa.g(canvas2, sd2Var5.W0);
                    } else {
                        int alpha6 = lvb.T2.getAlpha();
                        canvas2.save();
                        canvas2.translate(sd2Var5.h1 + f38, f5);
                        float f42 = alpha6;
                        lvb.T2.setAlpha((int) ((1.0f - sd2Var5.L1) * f42));
                        swa.g(canvas2, sd2Var5.W0);
                        canvas2.restore();
                        canvas2.translate(f23 + f38, f5);
                        lvb.T2.setAlpha((int) (f42 * sd2Var5.L1));
                        swa.g(canvas2, staticLayout);
                        lvb.T2.setAlpha(alpha6);
                    }
                } else {
                    float f43 = f23 + f38;
                    ld2Var2.N9 = f43;
                    ld2Var2.O9 = f5;
                    canvas2.translate(f43, f5);
                    swa.g(canvas2, staticLayout);
                }
                canvas2.restore();
                z3 = i6 == 1 ? 1 : 0;
                i8 = i6;
            }
            int i23 = i5;
            if (ld2Var2.T5.P3()) {
                int b4 = sd2Var5.b();
                int i24 = sd2Var5.b2;
                if (i24 >= 0 && i24 != b4 && !ld2Var2.Jb) {
                    ld2Var2.C0(i24, b4, z);
                }
                if (ld2Var2.Jb) {
                    b4 = ld2Var2.Gb;
                }
                int i25 = (b4 & 1) != 0 ? true : i8;
                int i26 = (b4 & 2) != 0 ? true : i8;
                if ((b4 & 4) != 0) {
                    sd2Var2 = sd2Var5;
                    z6 = true;
                } else {
                    sd2Var2 = sd2Var5;
                    z6 = i8;
                }
                boolean z37 = (b4 & 8) != 0 ? true : i8;
                if (ld2Var2.Yc != 0.0f) {
                    canvas2.save();
                    f9 = 0.0f;
                    canvas2.translate(0.0f, ld2Var2.Yc);
                    i9 = 1;
                } else {
                    f9 = 0.0f;
                    i9 = i8;
                }
                if (ld2Var2.Jb) {
                    int i27 = ld2Var2.Hb;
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
                        sd2Var3 = sd2Var2;
                        f8 = f9;
                        z6 = z9;
                        str = "paintChatTimeBackground";
                        ld2Var2.z1(canvas2, i25, z7, z6, z11, f10, z3, i23, f20, ld2Var2.Ib, true, z2);
                    } else {
                        sd2Var3 = sd2Var2;
                        f8 = f9;
                        boolean z39 = z7;
                        boolean z40 = i25;
                        str = "paintChatTimeBackground";
                        float f44 = i23;
                        ld2Var2.z1(canvas, z8, z38, z10, z12, f10, z3, f44, f20, 1.0f - ld2Var2.Ib, false, z2);
                        z6 = z9;
                        ld2Var2.z1(canvas, z40, z39, z6, z11, f10, z3, f44, f20, ld2Var2.Ib, false, z2);
                    }
                    ld2Var = this;
                    canvas2 = canvas;
                } else {
                    sd2Var3 = sd2Var2;
                    f8 = f9;
                    str = "paintChatTimeBackground";
                    canvas2 = canvas;
                    z1(canvas2, i25, i26, z6, z37, f16, z3, i23, f20, 1.0f, false, z2);
                    ld2Var = this;
                }
                if (i9 != 0) {
                    canvas2.restore();
                }
                sd2Var3.b2 = sd2Var3.b();
                if (z && z6 && ld2Var.getParent() != null) {
                    ((View) ld2Var.getParent()).invalidate();
                }
            } else {
                ld2Var = ld2Var2;
                str = "paintChatTimeBackground";
                f8 = 0.0f;
            }
            canvas2.restore();
            if (ld2Var.na != null) {
                if (ld2Var.la == f8 || ld2Var.ma == f8) {
                    ld2Var.B();
                }
                ld2Var.ra.rewind();
                RectF rectF3 = pl.P;
                rectF3.set(vlVar.L0, vlVar.M0, vlVar.w(), vlVar.x());
                int[] iArr2 = vlVar.X0;
                float f45 = iArr2[i8];
                float[] fArr = ld2Var.sa;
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
                Path path = ld2Var.ra;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF3, fArr, direction);
                canvas2.save();
                canvas2.clipPath(ld2Var.ra);
                ld2Var.ra.rewind();
                rectF3.set(ld2Var.la - pl.M(12.0f), ld2Var.ma - pl.M(8.0f), ld2Var.la + lvb.L3.getIntrinsicWidth() + pl.M(14.0f) + ld2Var.na.getWidth() + pl.M(12.0f), ld2Var.ma + ld2Var.na.getHeight() + pl.M(8.0f));
                ld2Var.ra.addRoundRect(rectF3, pl.M(32.0f), pl.M(32.0f), direction);
                canvas2.clipPath(ld2Var.ra, Region.Op.DIFFERENCE);
                if (ld2Var.ga == null) {
                    swa swaVar = ld2Var.qa;
                    if (swaVar == null) {
                        swaVar = new swa();
                        ld2Var.qa = swaVar;
                    }
                    swaVar.i(mo2.o(-1, 82));
                    ld2Var.qa.setBounds((int) vlVar.L0, (int) vlVar.M0, (int) vlVar.w(), (int) vlVar.x());
                    ld2Var.qa.draw(canvas2);
                }
                ld2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, ld2Var.getWidth(), ld2Var.getHeight(), (int) (ld2Var.ka * 255.0f), 31);
                int alpha7 = lvb.i2.getAlpha();
                lvb.i2.setAlpha((int) (alpha7 * 0.7f));
                canvas.drawRoundRect(rectF3, pl.M(32.0f), pl.M(32.0f), lvb.i2);
                lvb.i2.setAlpha(alpha7);
                canvas.translate(ld2Var.la + pl.M(4.0f), ld2Var.ma);
                Drawable drawable = lvb.L3;
                int i28 = i8;
                drawable.setBounds(i28, i28, drawable.getIntrinsicWidth(), lvb.L3.getIntrinsicHeight());
                lvb.L3.draw(canvas);
                canvas.translate(lvb.L3.getIntrinsicWidth() + pl.M(6.0f), f8);
                swa.g(canvas, ld2Var.na);
                canvas.restore();
                if (ld2Var.q2 != null && vlVar.R0 && ld2Var.A2 == 0) {
                    int i29 = tla.T0;
                    int i30 = i2;
                    if (i29 > i30) {
                        M2 = pl.M(i29 - i30);
                        z3 = tla.T0 < 10 ? i28 : true;
                    } else {
                        M2 = pl.M(i29);
                    }
                    int M12 = (int) (vlVar.L0 + pl.M(9.0f));
                    int M13 = (int) (vlVar.M0 + pl.M(6.0f));
                    RectF rectF4 = rectF;
                    rectF4.set(M12 - pl.M(4.0f), M13 - pl.M(1.5f), pl.M(z3 ? 2.0f : f8) + pl.M(4.0f) + ld2Var.Z1 + M12, pl.M(1.5f) + ld2Var.q2.getHeight() + M13);
                    canvas.drawRoundRect(rectF4, M2, M2, ld2Var.c2(str));
                    canvas.save();
                    if (!z3) {
                        i30 = i28;
                    }
                    canvas.translate(M12 + i30, M13);
                    swa.g(canvas, ld2Var.q2);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean B2() {
        if (!this.k1 && !this.B6 && !this.A6) {
            return false;
        }
        return true;
    }

    public final void B3(int i, int i2) {
        d87 d87Var;
        this.L0 = i;
        this.M0 = i2;
        this.sb = i2;
        if ((this.T5 != null && i2() && this.T5.Q5()) || ((d87Var = this.O6) != null && d87Var.a != null)) {
            invalidate();
        }
    }

    @Override
    public final void C(boolean z) {
        boolean z2;
        byte b = this.M1;
        if (b != 3 && b != 5) {
            z2 = false;
        } else {
            z2 = true;
        }
        S3(true, z2, false);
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
        if (this.yb.i && !z6) {
            return;
        }
        this.Ib = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Kb = ofFloat;
        if (z6) {
            ofFloat.setDuration(220L);
        } else {
            ofFloat.setDuration(150L);
        }
        this.Kb.setInterpolator(j63.f);
        this.Hb = i;
        this.Gb = i2;
        this.Kb.addUpdateListener(new b30((byte) 2, this, z));
        this.Kb.addListener(new z7((byte) 18, this, z));
        this.Jb = true;
        this.Kb.start();
    }

    public final void C1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.C1(android.graphics.Canvas, int):void");
    }

    public final boolean C2() {
        if (this.U5 != null) {
            return this.Y5;
        }
        return this.H;
    }

    public final int D() {
        if (this.w1) {
            return 4;
        }
        return 8;
    }

    public final void D0() {
        e97 e97Var;
        fd2 fd2Var;
        TLRPC.WebPage webPage;
        TLRPC.User user;
        TLRPC.MessageMedia messageMedia;
        if (this.T5.u2() && !this.T5.n5()) {
            e97 e97Var2 = this.T5;
            if (!e97Var2.O0) {
                if (this.ib != null && e97Var2.p4()) {
                    this.ib.T0(this);
                    return;
                } else {
                    M3(this.h1, this.i1);
                    return;
                }
            }
        }
        e97 e97Var3 = this.T5;
        int i = e97Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = e97Var3.k;
            if (message != null && (messageMedia = message.media) != null && !messageMedia.extended_media.isEmpty()) {
                TLRPC.ReplyMarkup replyMarkup = this.T5.k.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList.get(i2);
                        i2++;
                        Iterator<TL_keyboard.KeyboardInlineButton> it = keyboardInlineButtonRow.buttons.iterator();
                        if (it.hasNext()) {
                            this.ib.V1(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !e97Var3.N2()) {
            e97 e97Var4 = this.T5;
            int i3 = e97Var4.D;
            if (i3 == 12) {
                long j = e97.o1(e97Var4.k).user_id;
                if (j != 0) {
                    user = kh7.s1(this.d6).X1(Long.valueOf(j));
                } else {
                    user = null;
                }
                this.ib.W(this, user, this.h1, this.i1);
            } else if (i3 == 5) {
                if (this.R3 != -1) {
                    E0(false);
                } else if (MediaController.z().H(this.T5) && !MediaController.z().G()) {
                    MediaController.z().U(this.T5, true);
                } else {
                    this.ib.l2(this, this.T5);
                }
            } else if (i3 == 8) {
                int i4 = this.R3;
                if (i4 != -1 && (i4 != 1 || !this.C1 || !this.K5)) {
                    if (i4 == 2 || i4 == 0) {
                        E0(false);
                        return;
                    }
                    return;
                }
                this.ib.q0(this, this.h1, this.i1, false);
            } else if (this.M1 != 4 && !e97Var4.E2(true)) {
                e97 e97Var5 = this.T5;
                int i5 = e97Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.M1;
                    if (b == 1) {
                        if (this.R3 == -1) {
                            this.ib.q0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (e97Var5.a1 != null) {
                        fd2 fd2Var2 = this.ib;
                        if (fd2Var2 != null) {
                            fd2Var2.q0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.R3 == -1 && (webPage = e97.o1(e97Var5.k).webpage) != null) {
                            String str = webPage.embed_url;
                            if (str != null && str.length() != 0) {
                                this.ib.u1(this.T5, webPage.embed_url, webPage.site_name, webPage.description, webPage.url, webPage.embed_width, webPage.embed_height);
                                return;
                            } else {
                                l11.u(getContext(), webPage.url);
                                return;
                            }
                        }
                        return;
                    } else if (this.U1) {
                        if (this.R3 == -1) {
                            this.ib.q0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (Build.VERSION.SDK_INT >= 26 && (fd2Var = this.ib) != null) {
                        if (i5 == 16) {
                            fd2Var.u(this, 0.0f, 0.0f);
                            return;
                        } else {
                            fd2Var.b2(this, this.V3, this.W3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.ib.q0(this, this.h1, this.i1, false);
            } else if (this.R3 != -1 && (!this.z1 || (!this.K5 && (((e97Var = this.T5) == null || !e97Var.E2(true)) && (!tla.w0 || !this.C1))))) {
                if (this.z1) {
                    E0(true);
                    return;
                }
                int i6 = this.R3;
                if (i6 == 0 || i6 == 3) {
                    E0(false);
                }
            } else {
                this.ib.q0(this, this.h1, this.i1, false);
            }
        } else {
            int i7 = this.R3;
            if (i7 == -1) {
                this.ib.q0(this, this.h1, this.i1, false);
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
        int alpha = lvb.T2.getAlpha();
        float d2 = d2(f2);
        StaticLayout staticLayout = this.wa;
        sd2 sd2Var = this.yb;
        float f13 = 0.0f;
        if (staticLayout == null && !sd2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = sd2Var.i1;
            if (z8) {
                f5 = this.S9;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = sd2Var.G;
            d = 1.0d;
            if (z9 && sd2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && sd2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && sd2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.Ob || !sd2Var.m1) && z8 && !z3) {
                float f15 = sd2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = sd2Var.L1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            z87 z87Var = this.L;
            if (z87Var != null) {
                y87 y87Var = z87Var.m;
                if (y87Var.j) {
                    f14 += y87Var.g;
                }
            }
            if (sd2Var.x0) {
                f14 += this.Ad;
            }
            boolean J3 = J3();
            e97 e97Var = this.T5;
            if (J3) {
                if (e97Var.Q5()) {
                    b2 = b2("drawableMsgStickerReplies");
                } else {
                    b2 = lvb.b4;
                }
            } else if (!e97Var.P3()) {
                if (z) {
                    b2 = lvb.R3;
                } else {
                    b2 = lvb.Q3;
                }
            } else {
                b2 = b2("drawableMsgOutReplies");
            }
            float r2 = hg0.r(b2, f14, d2, lvb.T2.getTextSize());
            if (z3) {
                f7 = sd2Var.L1 * f12;
            } else if (z4) {
                f7 = (1.0f - sd2Var.L1) * f12;
            } else {
                f7 = f12;
            }
            b2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, tg4.e(pl.M(3.0f) + r2, this.xa, 2.0f, f14), b2.getBounds().centerY());
            }
            b2.draw(canvas);
            b2.setAlpha(255);
            if (sd2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = r2;
                    lvb.T2.setAlpha((int) ((1.0d - sd2Var.L1) * alpha));
                    canvas.translate(f14 + f8 + pl.M(3.0f), d2);
                    sd2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = r2;
                }
                lvb.T2.setAlpha((int) (alpha * f7));
            } else {
                f8 = r2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + pl.M(3.0f), d2);
            StaticLayout staticLayout2 = this.wa;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = sd2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.wa != null) {
                f13 = f8 + this.xa + pl.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (sd2Var.G) {
                lvb.T2.setAlpha(alpha);
            }
            sd2Var.K = f14;
        }
        if (this.ta != null) {
            boolean z10 = sd2Var.i1;
            if (z10) {
                f10 = this.S9;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.Ob || !sd2Var.m1) && z10) {
                float f18 = sd2Var.L;
                float f19 = sd2Var.L1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            z87 z87Var2 = this.L;
            if (z87Var2 != null) {
                y87 y87Var2 = z87Var2.m;
                if (y87Var2.j) {
                    f17 += y87Var2.g;
                }
            }
            if (sd2Var.x0) {
                f17 += this.Ad;
            }
            boolean J32 = J3();
            e97 e97Var2 = this.T5;
            if (J32) {
                if (e97Var2.Q5()) {
                    b23 = b2("drawableMsgStickerViews");
                } else {
                    b23 = lvb.a4;
                }
            } else if (!e97Var2.P3()) {
                if (z) {
                    b23 = lvb.N3;
                } else {
                    b23 = lvb.M3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                b23 = b2(str2);
            }
            float r3 = hg0.r(b23, f17, pl.M(1.5f) + d2, lvb.T2.getTextSize() - pl.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((pl.M(3.0f) + b23.getIntrinsicWidth()) + this.ua) / 2.0f) + f17, b23.getBounds().centerY());
            }
            b23.setAlpha((int) (f12 * 255.0f));
            b23.draw(canvas);
            b23.setAlpha(255);
            if (sd2Var.e2 != null) {
                canvas.save();
                lvb.T2.setAlpha((int) ((d - sd2Var.L1) * alpha));
                canvas.translate(f17 + r3 + pl.M(3.0f), d2);
                swa.g(canvas, sd2Var.e2);
                canvas.restore();
                lvb.T2.setAlpha((int) (alpha * sd2Var.L1));
            }
            canvas.save();
            canvas.translate(f17 + r3 + pl.M(3.0f), d2);
            swa.g(canvas, this.ta);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.ua + r3 + pl.M(f6) + f13;
            if (sd2Var.e2 != null) {
                lvb.T2.setAlpha(alpha);
            }
            sd2Var.M = f17;
        }
        boolean z11 = this.t6;
        if (!z11 && !sd2Var.C) {
            return;
        }
        boolean z12 = sd2Var.i1;
        if (z12) {
            f9 = this.S9;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = sd2Var.C;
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
        if (!this.Ob && z12 && !z6) {
            float f21 = sd2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f22 = sd2Var.L1;
                f20 = (f20 * f22) + ((1.0f - f22) * f21);
            }
        }
        z87 z87Var3 = this.L;
        if (z87Var3 != null) {
            y87 y87Var3 = z87Var3.m;
            if (y87Var3.j) {
                f20 += y87Var3.g;
            }
        }
        if (sd2Var.x0) {
            f20 += this.Ad;
        }
        boolean J33 = J3();
        e97 e97Var3 = this.T5;
        if (J33) {
            if (e97Var3.Q5()) {
                b22 = b2("drawableMsgStickerPinned");
            } else {
                b22 = lvb.Z3;
            }
        } else if (!e97Var3.P3()) {
            if (z) {
                b22 = lvb.V3;
            } else {
                b22 = lvb.U3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            b22 = b2(str);
        }
        if (sd2Var.C) {
            boolean z14 = this.t6;
            float f23 = sd2Var.L1;
            float f24 = f12 * 255.0f;
            if (z14) {
                b22.setAlpha((int) (f24 * f23));
                r = hg0.r(b22, f20, d2, lvb.T2.getTextSize() + pl.M(1.0f));
            } else {
                b22.setAlpha((int) ((1.0f - f23) * f24));
                r = hg0.r(b22, f20, d2, lvb.T2.getTextSize() + pl.M(1.0f));
            }
        } else {
            b22.setAlpha((int) (f12 * 255.0f));
            r = hg0.r(b22, f20, d2, lvb.T2.getTextSize() + pl.M(1.0f));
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
        sd2Var.D = f20;
    }

    public final boolean D2() {
        TLRPC.Chat chat = this.Ka;
        if (chat != null) {
            return chat.verified;
        }
        TLRPC.User user = this.Ia;
        if (user != null && user.verified) {
            return true;
        }
        return false;
    }

    public final void D3(float f, float f2, boolean z) {
        float f3;
        boolean z2;
        if (this.h != z) {
            this.h = z;
            P();
            if (z) {
                invalidate();
            }
        }
        vl vlVar = this.U0;
        float f4 = f - vlVar.M0;
        float measuredHeight = f2 - (getMeasuredHeight() - vlVar.x());
        float f5 = vlVar.O0;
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
        vlVar.B1 = z2;
    }

    public final boolean E(MotionEvent motionEvent) {
        RectF rectF;
        fd2 fd2Var;
        fg0 fg0Var;
        boolean z = false;
        if (this.p9 != null && (rectF = this.s9) != null && (this.za != null || this.Aa != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.p9.getText());
                jn0[] jn0VarArr = (jn0[]) spannableString.getSpans(0, spannableString.length(), jn0.class);
                if (contains && jn0VarArr != null && jn0VarArr.length > 0) {
                    z = true;
                }
                this.a3 = z;
                if (z && (fg0Var = this.c3) != null) {
                    fg0Var.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.c3.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.a3 && (fd2Var = this.ib) != null) {
                    fd2Var.l(this);
                }
                fg0 fg0Var2 = this.c3;
                if (fg0Var2 != null) {
                    fg0Var2.setState(StateSet.NOTHING);
                }
                this.a3 = false;
            }
            return this.a3;
        }
        this.a3 = false;
        return false;
    }

    public final void E0(boolean z) {
        float f;
        e97 e97Var;
        e97 e97Var2;
        TLRPC.PhotoSize photoSize;
        String str;
        int i;
        RadialProgress2 radialProgress2;
        int i2;
        e97 e97Var3;
        if (this.ib != null && this.T5.p4() && this.T5.u2() && !this.T5.n5() && !this.T5.O0) {
            this.ib.T0(this);
            return;
        }
        e97 e97Var4 = this.T5;
        if (e97Var4 != null && !e97Var4.N2()) {
            this.T5.P = true;
        }
        int i3 = this.R3;
        RadialProgress2 radialProgress22 = this.R0;
        int i4 = this.d6;
        vl vlVar = this.U0;
        RadialProgress2 radialProgress23 = this.Q0;
        if (i3 == 0 && (!this.z1 || z)) {
            byte b = this.M1;
            if (b != 3 && b != 5 && (b != 7 || (e97Var3 = this.T5) == null || !e97Var3.T4() || !this.T5.z0)) {
                if (z) {
                    radialProgress22.o(false, 0.0f);
                } else {
                    radialProgress23.o(false, 0.0f);
                }
                if (this.h4 != null && (vlVar.E() || this.i4 == null)) {
                    photoSize = this.h4;
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !"s".equals(photoSize.type)) {
                        str = this.k4;
                    } else {
                        str = this.l4;
                    }
                } else {
                    photoSize = this.i4;
                    str = this.l4;
                }
                if (e97.S5(this.T5.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                e97 e97Var5 = this.T5;
                int i5 = e97Var5.D;
                if (i5 != 1 && i5 != 20) {
                    if (i5 == 8) {
                        ze4.H(i4).Z(this.N1, this.T5, 2, 0);
                        if (this.T5.H0 > 0) {
                            A0(this.N1);
                        }
                        radialProgress2 = radialProgress23;
                    } else if (this.Ob) {
                        if (e97Var5.l4()) {
                            ze4 H = ze4.H(i4);
                            TLRPC.Document F0 = this.T5.F0();
                            e97 e97Var6 = this.T5;
                            if (e97.S5(e97Var6.k)) {
                                i2 = 2;
                            } else {
                                i2 = 1;
                            }
                            H.Z(F0, e97Var6, 2, i2);
                            radialProgress2 = radialProgress23;
                        } else {
                            e97 e97Var7 = this.T5;
                            e97Var7.h0 = 2.0f;
                            TLRPC.Document F02 = e97Var7.F0();
                            vlVar.r = true;
                            String str2 = str;
                            radialProgress2 = radialProgress23;
                            vlVar.Z(lr5.b(F02), null, lr5.f(photoSize, F02), str2, null, F02.size, null, this.T5, 0);
                        }
                        this.Bb = true;
                        invalidate();
                    } else {
                        radialProgress2 = radialProgress23;
                        if (i5 == 9) {
                            ze4.H(i4).Z(this.N1, this.T5, 2, 0);
                            if (this.T5.H0 > 0) {
                                A0(this.N1);
                            }
                        } else {
                            byte b2 = this.M1;
                            if (b2 == 4) {
                                ze4.H(i4).Z(this.N1, this.T5, 1, i);
                                e97 e97Var8 = this.T5;
                                if (e97Var8.H0 > 0) {
                                    A0(e97Var8.F0());
                                }
                            } else if (i5 == 0 && b2 != 0) {
                                if (b2 == 2) {
                                    vlVar.r = true;
                                    vlVar.Z(lr5.b(this.N1), null, lr5.c(this.h4, this.N1), this.l4, null, this.N1.size, null, this.T5, i);
                                    e97 e97Var9 = this.T5;
                                    e97Var9.h0 = 2.0f;
                                    if (e97Var9.H0 > 0) {
                                        A0(e97Var9.F0());
                                    }
                                } else if (b2 == 1) {
                                    ze4.H(i4).Z(this.N1, this.T5, 2, 0);
                                } else if (b2 == 8) {
                                    vlVar.Z(lr5.b(this.N1), this.k4, lr5.c(this.h4, this.N1), "b1", null, 0L, "jpg", this.T5, 1);
                                }
                            } else {
                                vlVar.r = true;
                                vlVar.Z(lr5.f(this.h4, this.g4), this.k4, lr5.f(this.i4, this.g4), this.l4, this.j4, 0L, null, this.T5, 0);
                            }
                        }
                    }
                } else {
                    radialProgress2 = radialProgress23;
                    vlVar.r = true;
                    vlVar.Z(lr5.f(this.h4, this.g4), this.k4, lr5.f(this.i4, this.g4), this.l4, this.j4, this.h4.size, null, this.T5, i);
                }
                this.T5.l1 = false;
                this.R3 = 1;
                if (z) {
                    radialProgress22.setIcon(14, false, true);
                } else {
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                }
                invalidate();
                return;
            }
            if (this.a4 == 0) {
                ze4.H(i4).Z(this.N1, this.T5, 2, 0);
                this.T5.l1 = false;
            }
            if (this.ib.l2(this, this.T5)) {
                if (this.Z3 == 2 && this.a4 != 1) {
                    this.a4 = 1;
                    radialProgress23.o(false, 0.0f);
                    radialProgress23.k(getMiniIconForCurrentState(), false, true);
                }
                X3();
                this.R3 = 1;
                radialProgress23.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (i3 == 1 && (!this.z1 || z)) {
            vlVar.r = false;
            byte b3 = this.M1;
            if (b3 != 3 && b3 != 5 && (b3 != 7 || (e97Var2 = this.T5) == null || !e97Var2.T4())) {
                if (this.T5.O3() && !this.z1 && (this.T5.o4() || this.T5.Z2())) {
                    if (radialProgress23.i.q != 6) {
                        this.ib.w1(this);
                        return;
                    }
                    return;
                }
                e97 e97Var10 = this.T5;
                e97Var10.l1 = true;
                byte b4 = this.M1;
                if (b4 != 2 && b4 != 4 && b4 != 1 && b4 != 8) {
                    int i6 = e97Var10.D;
                    if (i6 != 0 && i6 != 1 && i6 != 20 && i6 != 8 && i6 != 5) {
                        if (i6 == 9) {
                            ze4.H(i4).g(this.T5.F0());
                        }
                    } else {
                        kr5 z2 = kr5.z();
                        String str3 = vlVar.R;
                        if (str3 != null) {
                            z2.s.b(new oq5(z2, str3, (byte) 3));
                        }
                        vlVar.c();
                    }
                } else {
                    ze4.H(i4).g(this.N1);
                }
                this.R3 = 0;
                if (z) {
                    radialProgress22.setIcon(2, false, true);
                } else {
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                }
                invalidate();
            } else if (MediaController.z().U(this.T5, true)) {
                this.R3 = 0;
                radialProgress23.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (i3 == 2) {
            e97 e97Var11 = this.T5;
            if (e97Var11 != null && e97Var11.D == 23) {
                this.ib.q0(this, 0.0f, 0.0f, false);
            } else if (this.M1 == 7 && e97Var11 != null && e97Var11.T4()) {
                if (this.a4 == 0) {
                    ze4.H(i4).Z(this.N1, this.T5, 2, 0);
                    this.T5.l1 = false;
                }
                if (this.ib.l2(this, this.T5)) {
                    if (this.Z3 == 2 && this.a4 != 1) {
                        this.a4 = 1;
                        radialProgress23.o(false, 0.0f);
                        radialProgress23.k(getMiniIconForCurrentState(), false, true);
                    }
                    X3();
                    this.R3 = 1;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
                if (this.Ob) {
                    this.Bb = true;
                    invalidate();
                }
            } else {
                byte b5 = this.M1;
                if (b5 != 3 && b5 != 5) {
                    if (this.Ob) {
                        e97 e97Var12 = MediaController.z().v0;
                        if (e97Var12 == null || !e97Var12.h4()) {
                            vlVar.u0 = true;
                            vlVar.w0(false);
                        }
                    } else {
                        vlVar.u0 = true;
                        vlVar.w0(false);
                    }
                    this.T5.h0 = 0.0f;
                    this.R3 = -1;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    return;
                }
                radialProgress23.o(false, 0.0f);
                ze4.H(i4).Z(this.N1, this.T5, 2, 0);
                this.T5.l1 = false;
                this.R3 = 4;
                radialProgress23.setIcon(getIconForCurrentState(), true, true);
                invalidate();
            }
        } else if (i3 != 3 && i3 != 0) {
            if (i3 == 4) {
                byte b6 = this.M1;
                if (b6 == 3 || b6 == 5 || (b6 == 7 && (e97Var = this.T5) != null && e97Var.T4())) {
                    if ((this.T5.O3() && (this.T5.o4() || this.T5.Z2())) || this.T5.n4()) {
                        fd2 fd2Var = this.ib;
                        if (fd2Var != null && radialProgress23.i.q != 6) {
                            fd2Var.w1(this);
                            return;
                        }
                        return;
                    }
                    this.T5.l1 = true;
                    ze4.H(i4).g(this.N1);
                    this.R3 = 2;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
            }
        } else {
            if (this.Z3 == 2 && this.a4 != 1) {
                this.a4 = 1;
                f = 0.0f;
                radialProgress23.o(false, 0.0f);
                radialProgress23.k(getMiniIconForCurrentState(), false, true);
            } else {
                f = 0.0f;
            }
            fd2 fd2Var2 = this.ib;
            if (fd2Var2 != null) {
                fd2Var2.q0(this, f, f, false);
            }
        }
    }

    public final void E1(Canvas canvas, float f, Runnable runnable) {
        d87 d87Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        e97 e97Var = this.T5;
        if (e97Var != null && e97Var.S4()) {
            RadialProgress2 radialProgress2 = this.Q0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            iq6 iq6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((pl.W1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * pl.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((pl.W1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * pl.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = pl.P;
            rectF3.set(rectF2);
            rectF3.inset(-pl.M(1.0f), -pl.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (A2()) {
                d87Var = this.P6;
            } else {
                d87Var = this.O6;
            }
            iq6Var.B = d87Var;
            radialProgress2.j.B = d87Var;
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
                canvas2.scale(f4, f4, rectF2.centerX(), pl.T1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.b1 == null) {
                    u89 u89Var = new u89(2131624022, pl.M(32.0f), pl.M(32.0f), true, null);
                    this.b1 = u89Var;
                    u89Var.N(this);
                    this.b1.F(true);
                    this.b1.G(1);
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
                    i2 = lvb.v0(i3, this.gc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.c1.setColor(i2);
                this.e1.setColor(i2);
                iq6Var.a(false);
                this.c1.setShader(iq6Var.d.getShader());
                this.e1.setShader(iq6Var.d.getShader());
                rectF3.set(this.b1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.c1);
                this.b1.m(canvas, this.d1, false, 0L, 0);
                canvas.restore();
                canvas.restore();
                this.e1.setAlpha((int) (255.0f * f3));
                this.e1.setStrokeWidth(pl.M(1.66f));
                RectF rectF4 = this.f4;
                rectF4.set(rectF2);
                rectF4.inset(pl.M(3.0f), pl.M(3.0f));
                q5a q5aVar = this.H4;
                canvas.drawArc(rectF4, -90.0f, (1.0f - q5aVar.K) * (-360.0f), false, this.e1);
                g0c g0cVar = this.p5;
                if (g0cVar == null) {
                    g0cVar = new g0c();
                    this.p5 = g0cVar;
                }
                g0cVar.a((1.0f - q5aVar.K) * (-360.0f), f3, canvas, this.e1, rectF4);
                canvas2 = canvas;
            } else {
                u89 u89Var2 = this.b1;
                if (u89Var2 != null) {
                    u89Var2.y(true);
                    this.b1 = null;
                    if (this.p5 != null) {
                        this.p5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, pl.M((f * 1.5f) + 10.0f) * f, this.a1);
            canvas2.restore();
            if (this.Z0 == null) {
                pc1 pc1Var = new pc1(3);
                this.Z0 = pc1Var;
                z = false;
                pc1Var.g(-1, 0, 0);
                pc1 pc1Var2 = this.Z0;
                pc1Var2.i = 14.0f;
                pc1Var2.e(10.0f);
                this.Z0.a.setStrokeWidth(pl.O(1.5f));
                z2 = true;
                this.Z0.f(1, false, false);
                this.Z0.j = -pl.O(0.33f);
                this.Z0.k = pl.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            pc1 pc1Var3 = this.Z0;
            pc1Var3.i = f * 14.0f;
            pc1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - pl.M(10.0f), sin - pl.M(10.0f), pl.M(10.0f) + cos, pl.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, pl.M(10.0f) * f, paint);
            pc1 pc1Var4 = this.Z0;
            if (pl.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            pc1Var4.d(z2);
            pc1 pc1Var5 = this.Z0;
            pc1Var5.n = cos;
            pc1Var5.o = sin;
            pc1Var5.b(canvas2, f);
            canvas2.restore();
            return;
        }
        runnable.run();
    }

    public final boolean E2(float f) {
        if (this.O6 != null) {
            int i = this.Q6;
            if (f >= i && f <= i + this.R6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void E3(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        vr9 vr9Var;
        sd2 sd2Var;
        b97 b97Var;
        e97 e97Var;
        this.Gc = i;
        this.Ic = i2;
        this.Jc = i3;
        this.L0 = i4;
        this.M0 = i5;
        this.Lc = f2;
        this.Kc = f;
        this.sb = i5;
        this.tb = i6;
        this.ub = i7;
        this.Hc = i8;
        if ((!this.L5.isEmpty() || (this.w != null && (e97Var = this.T5) != null && e97Var.D == 27)) && this.rb != f2) {
            invalidate();
        }
        this.rb = f2;
        if (i3 != this.M0 || f != this.N0) {
            this.N0 = f;
            this.M0 = i3;
        }
        if (this.T5 != null && i2() && this.T5.Q5()) {
            invalidate();
        }
        e97 e97Var2 = this.T5;
        if (e97Var2 != null && e97Var2.B2 != null) {
            int i11 = i - this.u0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.T5.B2.size();
                sd2Var = this.yb;
                if (i12 >= size || ((b97) this.T5.B2.get(i12)).r(this.T5.B2, sd2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.T5.B2.size()) {
                float r = ((b97) this.T5.B2.get(i13)).r(this.T5.B2, sd2Var);
                float l = b97Var.f + r + b97Var.l(sd2Var) + b97Var.h;
                float f3 = i11;
                if (q2(r, l, f3, i11 + i2)) {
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
            if (this.E0 == i16 && this.F0 == i15 && this.G0 == i14) {
                if (this.Qa != null) {
                    int i17 = 0;
                    while (true) {
                        if (i17 >= this.Qa.a.size()) {
                            break;
                        }
                        km kmVar = (km) this.Qa.a.get(i17);
                        if (kmVar != null && kmVar.n) {
                            float y = (0.0f - getY()) - kmVar.r;
                            float y2 = (this.n - getY()) - kmVar.r;
                            Rect rect = kmVar.e;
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
        e97 e97Var3 = this.T5;
        if (e97Var3 != null && (vr9Var = e97Var3.y2) != null) {
            ArrayList arrayList = vr9Var.g;
            int i18 = i - this.u0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                rq9 rq9Var = (rq9) arrayList.get(i21);
                if (rq9Var.T || rq9Var.U) {
                    float f4 = rq9Var.P;
                    float f5 = i18 + i2;
                    if (q2(f4, rq9Var.J() + f4, i18, f5)) {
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
        ArrayList arrayList2 = this.T4;
        if (!arrayList2.isEmpty()) {
            int i22 = -1;
            int i23 = -1;
            for (int i24 = 0; i24 < arrayList2.size(); i24++) {
                kd2 kd2Var = (kd2) arrayList2.get(i24);
                int i25 = kd2Var.b + this.kb;
                if (q2(i25, i25 + kd2Var.c, this.Gc, i10 + this.Ic)) {
                    if (i23 == -1) {
                        i23 = i24;
                    }
                    i22 = i24;
                }
            }
            if (this.W4 != i22 || this.V4 != i23) {
                this.W4 = i22;
                this.V4 = i23;
                invalidate();
            }
        }
        if (this.Y8) {
            if (Math.abs(this.j9 - Math.max(Math.min(pl.M(4.0f) + (-this.Hc), this.h9 - pl.M(42.0f)), pl.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        ob9 ob9Var = this.O;
        int i26 = ob9Var.c;
        boolean q2 = q2(i26, i26 + ob9Var.m, this.Gc, i9 + this.Ic);
        if (this.Y4 != q2) {
            this.Y4 = q2;
            invalidate();
        }
    }

    public final boolean F(MotionEvent motionEvent) {
        fd2 fd2Var;
        if (this.p9 == null || (fd2Var = this.ib) == null || !fd2Var.b()) {
            return false;
        }
        boolean contains = this.q9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.r9 == null) {
            this.r9 = new u51(this);
        }
        if (motionEvent.getAction() == 0) {
            this.r9.c(contains);
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                this.r9.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.r9.i) {
                this.ib.H1(this);
            }
            this.r9.c(false);
        } else if (motionEvent.getAction() == 3) {
            this.r9.c(false);
        }
        return this.r9.i;
    }

    public final void F0() {
        int i;
        int i2;
        int i3 = this.a4;
        int i4 = this.d6;
        RadialProgress2 radialProgress2 = this.Q0;
        if (i3 == 0) {
            this.a4 = 1;
            radialProgress2.o(false, 0.0f);
            e97 e97Var = this.T5;
            if (e97Var != null && !e97Var.N2()) {
                this.T5.P = true;
            }
            byte b = this.M1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    A0(this.N1);
                    ze4 H = ze4.H(i4);
                    TLRPC.Document document = this.N1;
                    e97 e97Var2 = this.T5;
                    if (e97.S5(e97Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    H.Z(document, e97Var2, 2, i2);
                    this.T5.l1 = false;
                }
            } else {
                ze4 H2 = ze4.H(i4);
                TLRPC.Document document2 = this.N1;
                e97 e97Var3 = this.T5;
                if (e97.S5(e97Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                H2.Z(document2, e97Var3, 2, i);
                this.T5.l1 = false;
            }
            radialProgress2.k(getMiniIconForCurrentState(), false, true);
            invalidate();
        } else if (i3 == 1) {
            byte b2 = this.M1;
            if ((b2 == 3 || b2 == 5 || b2 == 7) && MediaController.z().H(this.T5)) {
                MediaController.z().m(true, true, false, false);
            }
            this.a4 = 0;
            this.T5.l1 = true;
            ze4.H(i4).g(this.N1);
            radialProgress2.k(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final uc2 F1() {
        uc2 uc2Var = this.N4;
        if (uc2Var == null) {
            uc2 uc2Var2 = new uc2(this);
            this.N4 = uc2Var2;
            return uc2Var2;
        }
        return uc2Var;
    }

    public final void F3(int r21, defpackage.e97 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.F3(int, e97):void");
    }

    public final boolean G(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.G(android.view.MotionEvent):boolean");
    }

    public final void G0() {
        e97 e97Var = this.T5;
        if (e97Var != null) {
            e97Var.L0 = !e97Var.L0;
            fd2 fd2Var = this.ib;
            if (fd2Var != null) {
                fd2Var.m1(this, true);
            }
        }
    }

    public final od2 G1() {
        od2 od2Var = this.Y0;
        if (od2Var == null) {
            od2 od2Var2 = new od2(this);
            this.Y0 = od2Var2;
            return od2Var2;
        }
        return od2Var;
    }

    public final boolean G2() {
        if (this.U5 != null) {
            return this.Z5;
        }
        return this.I;
    }

    public final void G3() {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.T5.P3()) {
            TextPaint textPaint = lvb.o2;
            int i5 = lvb.Wc;
            textPaint.setColor(lvb.v0(i5, this.gc));
            lvb.x2.setColor(lvb.v0(i5, this.gc));
            lvb.p2.setColor(lvb.v0(i5, this.gc));
            lvb.q2.setColor(lvb.v0(i5, this.gc));
            lvb.r2.setColor(lvb.v0(i5, this.gc));
            TextPaint textPaint2 = lvb.x2;
            TextPaint textPaint3 = lvb.Z2;
            TextPaint textPaint4 = lvb.a3;
            TextPaint textPaint5 = lvb.o2;
            TextPaint textPaint6 = lvb.p2;
            TextPaint textPaint7 = lvb.q2;
            TextPaint textPaint8 = lvb.r2;
            int v0 = lvb.v0(lvb.Yc, this.gc);
            textPaint8.linkColor = v0;
            textPaint7.linkColor = v0;
            textPaint6.linkColor = v0;
            textPaint5.linkColor = v0;
            textPaint4.linkColor = v0;
            textPaint3.linkColor = v0;
            textPaint2.linkColor = v0;
        } else {
            TextPaint textPaint9 = lvb.o2;
            int i6 = lvb.Vc;
            textPaint9.setColor(lvb.v0(i6, this.gc));
            lvb.x2.setColor(lvb.v0(i6, this.gc));
            lvb.p2.setColor(lvb.v0(i6, this.gc));
            lvb.q2.setColor(lvb.v0(i6, this.gc));
            lvb.r2.setColor(lvb.v0(i6, this.gc));
            TextPaint textPaint10 = lvb.x2;
            TextPaint textPaint11 = lvb.Z2;
            TextPaint textPaint12 = lvb.a3;
            TextPaint textPaint13 = lvb.o2;
            TextPaint textPaint14 = lvb.p2;
            TextPaint textPaint15 = lvb.q2;
            TextPaint textPaint16 = lvb.r2;
            int v02 = lvb.v0(lvb.Xc, this.gc);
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
            ad2 ad2Var = this.G4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.T5.P3()) {
                        int v03 = lvb.v0(lvb.nc, this.gc);
                        int v04 = lvb.v0(lvb.oc, this.gc);
                        int i7 = lvb.qc;
                        ad2Var.f(v03, v04, lvb.v0(i7, this.gc), lvb.v0(i7, this.gc), lvb.v0(lvb.pc, this.gc));
                    } else if (this.R1 && this.r8 != null) {
                        int b2 = lvb.b(lvb.v0(lvb.le, this.gc), this.r8.h());
                        int b3 = lvb.b(lvb.v0(lvb.me, this.gc), this.r8.h());
                        int i8 = lvb.oe;
                        ad2Var.f(b2, b3, lvb.b(lvb.v0(i8, this.gc), this.r8.h()), lvb.b(lvb.v0(i8, this.gc), this.r8.h()), lvb.b(lvb.v0(lvb.ne, this.gc), this.r8.h()));
                    } else {
                        int v05 = lvb.v0(lvb.le, this.gc);
                        int v06 = lvb.v0(lvb.me, this.gc);
                        int i9 = lvb.oe;
                        ad2Var.f(v05, v06, lvb.v0(i9, this.gc), lvb.v0(i9, this.gc), lvb.v0(lvb.ne, this.gc));
                    }
                }
            } else {
                boolean P3 = this.T5.P3();
                q5a q5aVar = this.H4;
                if (P3) {
                    int v07 = lvb.v0(lvb.rc, this.gc);
                    int v08 = lvb.v0(lvb.tc, this.gc);
                    int v09 = lvb.v0(lvb.sc, this.gc);
                    q5aVar.p = v07;
                    q5aVar.q = v08;
                    q5aVar.r = v09;
                    int v010 = lvb.v0(lvb.nc, this.gc);
                    int v011 = lvb.v0(lvb.oc, this.gc);
                    int i10 = lvb.qc;
                    ad2Var.f(v010, v011, lvb.v0(i10, this.gc), lvb.v0(i10, this.gc), lvb.v0(lvb.pc, this.gc));
                } else if (this.R1 && this.r8 != null) {
                    int b4 = lvb.b(lvb.v0(lvb.pe, this.gc), this.r8.h());
                    int b5 = lvb.b(lvb.v0(lvb.re, this.gc), this.r8.h());
                    int b6 = lvb.b(lvb.v0(lvb.qe, this.gc), this.r8.h());
                    q5aVar.p = b4;
                    q5aVar.q = b5;
                    q5aVar.r = b6;
                    int b7 = lvb.b(lvb.v0(lvb.le, this.gc), this.r8.h());
                    int b8 = lvb.b(lvb.v0(lvb.me, this.gc), this.r8.h());
                    int i11 = lvb.oe;
                    ad2Var.f(b7, b8, lvb.b(lvb.v0(i11, this.gc), this.r8.h()), lvb.b(lvb.v0(i11, this.gc), this.r8.h()), lvb.b(lvb.v0(lvb.ne, this.gc), this.r8.h()));
                } else {
                    int v012 = lvb.v0(lvb.pe, this.gc);
                    int v013 = lvb.v0(lvb.re, this.gc);
                    int v014 = lvb.v0(lvb.qe, this.gc);
                    q5aVar.p = v012;
                    q5aVar.q = v013;
                    q5aVar.r = v014;
                    int v015 = lvb.v0(lvb.le, this.gc);
                    int v016 = lvb.v0(lvb.me, this.gc);
                    int i12 = lvb.oe;
                    ad2Var.f(v015, v016, lvb.v0(i12, this.gc), lvb.v0(i12, this.gc), lvb.v0(lvb.ne, this.gc));
                }
            }
        }
        e97 e97Var = this.T5;
        if (e97Var.D == 5) {
            TextPaint textPaint17 = lvb.T2;
            if (v2()) {
                if (this.T5.P3()) {
                    i3 = lvb.jc;
                } else {
                    i3 = lvb.ee;
                }
            } else {
                i3 = lvb.Zc;
            }
            int v017 = lvb.v0(i3, this.gc);
            boolean A2 = A2();
            e97 e97Var2 = this.T5;
            if (A2) {
                if (e97Var2.P3()) {
                    i4 = lvb.ec;
                } else {
                    i4 = lvb.fe;
                }
            } else if (e97Var2.P3()) {
                i4 = lvb.jc;
            } else {
                i4 = lvb.ee;
            }
            textPaint17.setColor(mo2.f(getVideoTranscriptionProgress(), v017, lvb.v0(i4, this.gc)));
        } else if (this.F6) {
            if (e97Var.Q5()) {
                lvb.T2.setColor(lvb.v0(lvb.Zc, this.gc));
            } else {
                lvb.T2.setColor(lvb.v0(lvb.be, this.gc));
            }
        } else if (e97Var.P3()) {
            TextPaint textPaint18 = lvb.T2;
            if (A2()) {
                i2 = lvb.ec;
            } else {
                i2 = lvb.jc;
            }
            textPaint18.setColor(lvb.v0(i2, this.gc));
        } else {
            TextPaint textPaint19 = lvb.T2;
            if (A2()) {
                i = lvb.fe;
            } else {
                i = lvb.ee;
            }
            textPaint19.setColor(lvb.v0(i, this.gc));
        }
    }

    public final boolean H(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.H(android.view.MotionEvent):boolean");
    }

    public final void H0(Canvas canvas, float f) {
        ArrayList arrayList;
        float f2;
        float f3;
        if (this.p3 == null) {
            return;
        }
        float f4 = this.w3;
        float f5 = this.v3;
        sd2 sd2Var = this.yb;
        if (sd2Var.x0) {
            if (sd2Var.D0) {
                f4 -= getTranslationY();
                f3 = sd2Var.h0;
            } else if (sd2Var.t0) {
                float f6 = sd2Var.L1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (sd2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * sd2Var.s0);
            } else if (!e97.R4(this.T5.k) || !TextUtils.isEmpty(this.T5.z)) {
                f3 = sd2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (sd2Var.b1) {
            float f11 = sd2Var.L1;
            if (f11 != 1.0f) {
                c97 c97Var = sd2Var.c1;
                if (c97Var != null) {
                    arrayList = c97Var.f;
                } else {
                    arrayList = null;
                }
                lm lmVar = sd2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (c97Var != null) {
                    f2 = c97Var.e;
                } else {
                    f2 = 0.0f;
                }
                I0(f8, f9, canvas, arrayList, lmVar, false, f12, f2, true);
                c97 c97Var2 = this.p3;
                if (c97Var2 != null) {
                    arrayList2 = c97Var2.f;
                }
                ArrayList arrayList3 = arrayList2;
                lm lmVar2 = this.Qa;
                float f13 = f * sd2Var.L1;
                if (c97Var2 != null) {
                    f10 = c97Var2.e;
                }
                I0(f8, f9, canvas, arrayList3, lmVar2, true, f13, f10, true);
                return;
            }
        }
        c97 c97Var3 = this.p3;
        if (c97Var3 != null) {
            arrayList2 = c97Var3.f;
        }
        ArrayList arrayList4 = arrayList2;
        lm lmVar3 = this.Qa;
        if (c97Var3 != null) {
            f10 = c97Var3.e;
        }
        I0(f8, f9, canvas, arrayList4, lmVar3, true, f, f10, true);
    }

    public final boolean H1(id2 id2Var, oa6 oa6Var, Layout layout, int i) {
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
                } else if (characterStyleArr[i2] == this.D4) {
                    id2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (id2Var.b != i) {
            return false;
        }
        oa6Var.rewind();
        int spanStart = spanned.getSpanStart(this.D4);
        int spanEnd = spanned.getSpanEnd(this.D4);
        oa6Var.c = true;
        oa6Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, oa6Var);
        oa6Var.a();
        this.B4.k();
        return true;
    }

    public final boolean H2() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message;
        e97 e97Var = this.T5;
        if (!e97Var.l2) {
            if (e97.B0(e97Var.k) != 489000 || (message = this.T5.k) == null || message.fwd_from == null) {
                if (!this.T5.r4() && !this.T5.w3()) {
                    if (!this.j6 || this.y6) {
                        TLRPC.Message message2 = this.T5.k;
                        if (message2 == null || (messageFwdHeader = message2.fwd_from) == null || (peer = messageFwdHeader.from_id) == null || message2.via_bot_id == 0 || uh3.n(peer) != uh3.n(this.T5.k.peer_id)) {
                            if (!x2()) {
                                if (!this.y6 || this.T5.D != 0) {
                                    if (!this.F && this.y9 && this.i6) {
                                        if (this.T5.P3()) {
                                            if ((this.T5.A4() && this.T5.p3()) || this.T5.j2) {
                                                return true;
                                            }
                                        } else {
                                            return true;
                                        }
                                    }
                                    if (!this.T5.z3() || this.T5.k.fwd_from.from_id != null) {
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
        z87 z87Var;
        e97 e97Var = this.T5;
        if (e97Var != null && !e97Var.t1 && !e97Var.r4()) {
            w87 w87Var = this.M;
            if ((w87Var == null || ((z87Var = this.L) != null && z87Var.i && (w87Var.l & 8) == 0)) && !this.yb.x0) {
                if (!this.y || !e97.R4(this.T5.k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean I(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.A7) {
            int x = (int) motionEvent.getX();
            int P1 = (int) P1(motionEvent);
            w87 w87Var = this.M;
            if (w87Var != null) {
                int i = w87Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof ld2)) {
                            ld2 ld2Var = (ld2) childAt;
                            if (ld2Var.A7 && ld2Var.L == this.L) {
                                int i3 = ld2Var.M.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - ld2Var.getLeft(), (P1(motionEvent) + getTop()) - ld2Var.getTop(), 0);
                                    boolean I = ld2Var.I(obtain);
                                    obtain.recycle();
                                    return I;
                                }
                            }
                        }
                    }
                }
            }
            int action = motionEvent.getAction();
            Drawable[] drawableArr = this.J2;
            if (action == 0) {
                if (this.B7.contains(x, P1)) {
                    if (this.T5.q4()) {
                        this.L2[1] = 2;
                        this.C7 = true;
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
                if (this.C7) {
                    fd2 fd2Var = this.ib;
                    if (fd2Var != null) {
                        if (this.x6) {
                            fd2Var.Z0(this);
                        } else {
                            fd2Var.D0(this);
                        }
                    }
                    playSoundEffect(0);
                    Drawable drawable3 = drawableArr[1];
                    if (drawable3 != null) {
                        drawable3.setState(StateSet.NOTHING);
                    }
                    this.C7 = false;
                    t2();
                    return false;
                }
            } else if (motionEvent.getAction() == 2 && this.C7 && (drawable = drawableArr[1]) != null) {
                drawable.setHotspot(x, P1);
            }
        }
        return false;
    }

    public final void I0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.lm r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.I0(float, float, android.graphics.Canvas, java.util.ArrayList, lm, boolean, float, float, boolean):void");
    }

    public final boolean I1(id2 id2Var, oa6 oa6Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (H1(id2Var, oa6Var, ((b97) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean I2(e97 e97Var) {
        TLRPC.MessageFwdHeader messageFwdHeader = e97Var.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
            fd2 fd2Var = this.ib;
            if (fd2Var == null || fd2Var.N()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean I3() {
        if (!w2()) {
            if ((this.L == null || (this.M.l & 4) != 0) && !this.R1) {
                e97 e97Var = this.T5;
                if (e97Var != null) {
                    if (!e97Var.j2 && !e97Var.r4()) {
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

    public final void J0(Canvas canvas, float f) {
        hn7 hn7Var;
        e97 e97Var = this.T5;
        if (e97Var != null && !e97Var.r4()) {
            float f2 = this.u0;
            sd2 sd2Var = this.yb;
            if (sd2Var.m2) {
                float f3 = sd2Var.o2;
                float f4 = sd2Var.L1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (sd2Var.L1 != 1.0f && sd2Var.H0 && ((hn7Var = this.Qc) == null || !hn7Var.h)) {
                canvas.save();
                d87 d87Var = this.O6;
                if (d87Var != null) {
                    Rect bounds = d87Var.getBounds();
                    if (this.T5.P3() && !this.F6 && !this.G) {
                        canvas.clipRect(pl.M(4.0f) + bounds.left, pl.M(4.0f) + bounds.top, bounds.right - pl.M(10.0f), bounds.bottom - pl.M(4.0f));
                    } else {
                        canvas.clipRect(pl.M(4.0f) + bounds.left, pl.M(4.0f) + bounds.top, bounds.right - pl.M(4.0f), bounds.bottom - pl.M(4.0f));
                    }
                }
                I0(this.o0, f5, canvas, sd2Var.I0, sd2Var.P0, false, (1.0f - sd2Var.L1) * f, this.T5.x2, false);
                e97 e97Var2 = this.T5;
                I0(this.o0, f5, canvas, e97Var2.B2, this.Qa, true, f * sd2Var.L1, e97Var2.x2, false);
                canvas.restore();
            } else {
                e97 e97Var3 = this.T5;
                I0(this.o0, f5, canvas, e97Var3.B2, this.Qa, true, f, e97Var3.x2, false);
            }
        }
        if (H3()) {
            H0(canvas, f);
        }
    }

    public final void J1() {
        e97 e97Var = this.U5;
        if (e97Var == null) {
            e97Var = this.T5;
        }
        e97 e97Var2 = e97Var;
        this.T5 = null;
        z3(e97Var2, this.L, this.G, this.F, this.H, false);
    }

    public final boolean J2(defpackage.e97 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.J2(e97):boolean");
    }

    public final boolean J3() {
        e97 e97Var;
        e97 e97Var2;
        byte b = this.Lb;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!v2()) {
            if (!h4() && ((!this.F6 || ((this.p3 != null && !this.w1) || (!this.O.p && ((e97Var2 = this.T5) == null || (!e97Var2.N2() && !this.T5.h4()))))) && ((e97Var = this.T5) == null || e97Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    public final boolean K(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.T5.D == 12) {
            md2 md2Var = this.w2;
            if (md2Var == null) {
                md2Var = new md2(this);
                this.w2 = md2Var;
            }
            ld2 ld2Var = md2Var.a;
            e97 e97Var = ld2Var.T5;
            int[] iArr = ld2Var.N2;
            Drawable[] drawableArr = ld2Var.J2;
            if (e97Var.D == 12) {
                int x = (int) motionEvent.getX();
                int P1 = (int) ld2Var.P1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = md2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < md2Var.g.size(); i++) {
                            hd2 hd2Var = (hd2) md2Var.g.get(i);
                            float f = x;
                            float f2 = P1;
                            if (hd2Var.e.contains(f, f2)) {
                                u51 u51Var = hd2Var.f;
                                if (u51Var == null) {
                                    u51Var = new u51(ld2Var);
                                    hd2Var.f = u51Var;
                                }
                                u51Var.c(true);
                                fg0 fg0Var = hd2Var.g;
                                if (fg0Var != null) {
                                    fg0Var.setHotspot(f, f2);
                                    hd2Var.g.setState(iArr);
                                }
                                ld2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = P1;
                    if (ld2Var.v2.contains(f3, f4)) {
                        md2Var.h = true;
                        ld2Var.Wa.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        ld2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (md2Var.h) {
                        if (ld2Var.ib != null) {
                            ArrayList arrayList2 = md2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                ld2Var.ib.r1(ld2Var, ((hd2) md2Var.g.get(0)).a);
                            } else {
                                ld2Var.ib.r1(ld2Var, 5);
                            }
                        }
                        ld2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        md2Var.h = false;
                        ld2Var.Wa.c(false);
                        ld2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = md2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < md2Var.g.size(); i2++) {
                            hd2 hd2Var2 = (hd2) md2Var.g.get(i2);
                            u51 u51Var2 = hd2Var2.f;
                            if (u51Var2 != null && u51Var2.i) {
                                fd2 fd2Var = ld2Var.ib;
                                if (fd2Var != null) {
                                    fd2Var.r1(ld2Var, hd2Var2.a);
                                }
                                fg0 fg0Var2 = hd2Var2.g;
                                if (fg0Var2 != null) {
                                    fg0Var2.setState(StateSet.NOTHING);
                                }
                                hd2Var2.f.c(false);
                                ld2Var.playSoundEffect(0);
                                ld2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (md2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, P1);
                        return false;
                    }
                    ArrayList arrayList4 = md2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= md2Var.g.size()) {
                                break;
                            }
                            hd2 hd2Var3 = (hd2) md2Var.g.get(i3);
                            u51 u51Var3 = hd2Var3.f;
                            if (u51Var3 != null && u51Var3.i) {
                                fg0 fg0Var3 = hd2Var3.g;
                                if (fg0Var3 != null) {
                                    fg0Var3.setHotspot(x, P1);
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

    public final void K0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.K0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final boolean K2() {
        if (this.U5 != null) {
            return this.X5;
        }
        return this.G;
    }

    public final void K3(int i, boolean z, boolean z2) {
        float f;
        float f2 = 0.0f;
        if (i == -1 || i == 0) {
            if (this.u5 != z) {
                this.u5 = z;
                if (!z2) {
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    this.v5 = f;
                } else {
                    invalidate();
                }
            } else {
                return;
            }
        }
        if ((i != -1 && i != 1) || this.I5 == z) {
            return;
        }
        this.I5 = z;
        if (!z2) {
            if (z) {
                f2 = 1.0f;
            }
            this.J5 = f2;
            return;
        }
        setInvalidatesParent(true);
        invalidate();
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        e97 e97Var = this.T5;
        if (e97Var != null && imageReceiver == this.U0 && e97Var.K2()) {
            this.ib.T(this.T5);
        }
    }

    public final boolean L0() {
        e97 e97Var;
        if (this.hc && (e97Var = this.T5) != null && e97Var.P3() && lvb.v0(lvb.ub, this.gc) != 0) {
            return true;
        }
        return false;
    }

    public final ColorFilter L1(int i, int i2) {
        ColorFilter[] colorFilterArr = this.Ed;
        if (colorFilterArr == null) {
            this.Fd = new int[3];
            colorFilterArr = new ColorFilter[3];
            this.Ed = colorFilterArr;
        }
        if (i2 != this.Fd[i] || colorFilterArr[i] == null) {
            this.Fd[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.Ed[i];
    }

    public final boolean L2() {
        if (this.U5 != null) {
            return this.W5;
        }
        return this.F;
    }

    public final void L3() {
        vl vlVar = this.U0;
        M3((vlVar.N0 / 2.0f) + vlVar.L0, (vlVar.O0 / 2.0f) + vlVar.M0);
    }

    public final boolean M(MotionEvent motionEvent) {
        float f;
        fd2 fd2Var;
        e97 e97Var = this.T5;
        if (e97Var == null || e97Var.N0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.j0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float M = timeX - pl.M(f);
        float f3 = this.Q9;
        if (this.T5.B0) {
            f2 = 1.0f - this.n4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - pl.M(2.0f);
        int timeY = ((int) getTimeY()) - pl.M(2.0f);
        RectF rectF = pl.P;
        rectF.set(M2, timeY, pl.M(16.0f) + M2 + this.Q9, pl.M(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), P1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.l0 == null) {
                    this.l0 = new u51(this);
                }
                this.wc = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.wc = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.wc && (fd2Var = this.ib) != null) {
                fd2Var.g2(this);
            }
            this.wc = false;
        } else if (motionEvent.getAction() == 3) {
            this.wc = false;
        }
        u51 u51Var = this.l0;
        if (u51Var != null) {
            u51Var.c(this.wc);
        }
        return this.wc;
    }

    public final boolean M0(android.graphics.Canvas r44, boolean r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.M0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final boolean M2() {
        if (this.Ob && this.Pb) {
            return true;
        }
        return false;
    }

    public final void M3(float f, float f2) {
        ld2 ld2Var;
        vl vlVar = this.U0;
        this.fa = (float) Math.sqrt(Math.pow(vlVar.O0, 2.0d) + Math.pow(vlVar.N0, 2.0d));
        e97 e97Var = this.T5;
        if (!e97Var.O0 && this.ca == 0.0f) {
            if (e97Var.D == 3) {
                e97Var.M1 = true;
                e97Var.Q0 = true;
                ld2Var = this;
                ld2Var.y3(e97Var, this.L, this.G, this.F, this.H, this.I);
                e97 e97Var2 = ld2Var.T5;
                e97Var2.Q0 = false;
                e97Var2.M1 = false;
                if (ld2Var.L != null) {
                    ld2Var.Q0.o(false, 0.0f);
                }
            } else {
                ld2Var = this;
            }
            ld2Var.da = f;
            ld2Var.ea = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(p1f.a(ld2Var.fa * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(j63.j);
            duration.addUpdateListener(new gt1(ld2Var, (byte) 9));
            duration.addListener(new ed2(ld2Var, (byte) 0));
            duration.start();
        }
    }

    public final boolean N(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.T1) {
            od2 G1 = G1();
            ld2 ld2Var = G1.a;
            boolean z = ld2Var.T1;
            ArrayList arrayList = ld2Var.L5;
            va6 va6Var = ld2Var.x4;
            if (z) {
                int x = (int) motionEvent.getX();
                int P1 = (int) ld2Var.P1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (ld2Var.O1 && ld2Var.y1 && ld2Var.R3 != -1 && x >= (i2 = ld2Var.N3) && x <= pl.M(48.0f) + i2 && P1 >= (i3 = ld2Var.O3) && P1 <= pl.M(48.0f) + i3 && ld2Var.Q0.i.q != 4) {
                        ld2Var.S3 = true;
                        ld2Var.invalidate();
                        return true;
                    } else if (ld2Var.O1 && ld2Var.U0.H(x, P1)) {
                        G1.v = true;
                        return true;
                    } else if (ld2Var.p2 == null || P1 < ld2Var.Y1) {
                        return false;
                    } else {
                        try {
                            int M = x - ((ld2Var.p0 + pl.M(10.0f)) + ld2Var.a2);
                            int i4 = P1 - ld2Var.Y1;
                            int lineForVertical = ld2Var.p2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = ld2Var.p2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = ld2Var.p2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + ld2Var.p2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) ld2Var.T5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof sfc) && !sfc.h) || pl.C1()) {
                                return false;
                            }
                            za6 za6Var = ld2Var.u4;
                            if (za6Var == null || za6Var.i != clickableSpanArr[0]) {
                                va6Var.l(za6Var, true);
                                za6 za6Var2 = new za6(clickableSpanArr[0], ld2Var.gc, f, i4, 0);
                                ld2Var.u4 = za6Var2;
                                if (ld2Var.T5.P3()) {
                                    i = lvb.Dc;
                                } else {
                                    i = lvb.Ce;
                                }
                                za6Var2.d(lvb.v0(i, ld2Var.gc));
                                ld2Var.y0 = -10;
                                ld2Var.y4 = 2;
                                try {
                                    oa6 b = ld2Var.u4.b();
                                    int[] Z1 = Z1(spannable, ld2Var.u4.i);
                                    b.d(ld2Var.p2, Z1[0], 0.0f);
                                    ld2Var.p2.getSelectionPath(Z1[0], Z1[1], b);
                                } catch (Exception e) {
                                    ef4.g(e, true);
                                }
                                va6Var.a(ld2Var.u4, 2);
                            }
                            ld2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            ef4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (ld2Var.y4 != 2 && !G1.v && !ld2Var.S3) {
                        ld2Var.i3(2);
                        return false;
                    } else if (ld2Var.S3) {
                        ld2Var.S3 = false;
                        ld2Var.playSoundEffect(0);
                        ld2Var.E0(false);
                        ld2Var.invalidate();
                        return false;
                    } else {
                        za6 za6Var3 = ld2Var.u4;
                        if (za6Var3 != null) {
                            CharacterStyle characterStyle = za6Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                l11.u(ld2Var.getContext(), ((URLSpan) ld2Var.u4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(ld2Var);
                            }
                            ld2Var.i3(2);
                            return false;
                        }
                        G1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            up0 up0Var = (up0) arrayList.get(i5);
                            if (nob.c(up0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                ld2Var.playSoundEffect(0);
                                ld2Var.ib.J0(ld2Var, up0Var.i);
                                ld2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        ld2Var.i3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void N0(Canvas canvas) {
        if (!this.T5.O0 && this.ca != 1.0f) {
            vl vlVar = this.U0;
            int[] iArr = vlVar.X0;
            float f = iArr[0];
            float[] fArr = this.aa;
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
            this.Z9.rewind();
            RectF rectF = pl.P;
            rectF.set(vlVar.L0, vlVar.M0, vlVar.w(), vlVar.x());
            Path path = this.Z9;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, fArr, direction);
            canvas.save();
            canvas.clipPath(this.Z9);
            if (this.ca != 0.0f) {
                this.Z9.rewind();
                this.Z9.addCircle(this.da, this.ea, this.fa * this.ca, direction);
                canvas.clipPath(this.Z9, Region.Op.DIFFERENCE);
            }
            if (this.T5.n5()) {
                vlVar.h(canvas, null);
            } else {
                float f5 = vlVar.L0;
                float f6 = vlVar.M0;
                float f7 = vlVar.N0;
                float f8 = vlVar.O0;
                ImageReceiver imageReceiver = this.V0;
                imageReceiver.i0(f5, f6, f7, f8);
                imageReceiver.s0(vlVar.X0);
                imageReceiver.h(canvas, null);
            }
            O0(canvas);
            canvas.restore();
        }
    }

    public final boolean N2() {
        e97 e97Var = this.T5;
        if (e97Var != null && e97Var.S4()) {
            return false;
        }
        return true;
    }

    public final boolean N3() {
        fd2 fd2Var;
        if (getCurrentMessagesGroup() == null && (fd2Var = this.ib) != null && fd2Var.n2() != null && this.ib.n2().y(this.T5)) {
            return true;
        }
        return false;
    }

    @Override
    public final void O(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.O(java.lang.String):void");
    }

    public void O0(Canvas canvas) {
        if (this.ga == null) {
            return;
        }
        canvas.save();
        vl vlVar = this.U0;
        canvas.translate(vlVar.L0, vlVar.M0);
        this.ga.c(canvas, this, (int) vlVar.N0, (int) vlVar.O0, vlVar.getAlpha(), this.Xc);
        canvas.restore();
        invalidate();
    }

    public final d87 O1(boolean z) {
        boolean z2;
        if (z) {
            w87 w87Var = this.M;
            if (w87Var != null && (w87Var.l & 8) == 0 && this.L.i && !this.K) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean P3 = this.T5.P3();
            boolean z3 = this.F6;
            if (P3) {
                if (!z3 && !this.K && !z2) {
                    this.O6 = d3("drawableMsgOut");
                } else {
                    this.O6 = d3("drawableMsgOutMedia");
                }
            } else if (!z3 && !this.K && !z2) {
                this.O6 = (d87) b2("drawableMsgIn");
            } else {
                this.O6 = (d87) b2("drawableMsgInMedia");
            }
        }
        this.O6.f();
        return this.O6;
    }

    public final boolean O2() {
        e97 e97Var;
        if (this.b7 && (e97Var = this.T5) != null && !e97Var.P3() && this.M == null && !v2()) {
            return true;
        }
        return false;
    }

    public final void P() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.P():void");
    }

    public final boolean P0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        e97 e97Var;
        fd2 fd2Var;
        String str;
        boolean c = nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.d6;
        if (!c && !nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (nob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                kea B = kea.B(i2);
                e97 e97Var2 = this.T5;
                if (e97Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(e97.B0(e97Var2.k));
                    sb.append("_");
                    sb.append(e97Var2.f1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (fd2Var = this.ib) != null && fd2Var.l1(this, 3) && TextUtils.equals(this.ib.N0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            kea B2 = kea.B(i2);
            if (this.T5 != null && keyboardButtonProto != null) {
                if (nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(e97.B0(e97Var.k) + "_" + e97Var.f1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
            }
        }
        return false;
    }

    public final float P1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.W) - this.g0) - this.i0;
    }

    public final boolean Q(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.Q(android.view.MotionEvent):boolean");
    }

    public final void Q0(float r8, android.graphics.Canvas r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.Q0(float, android.graphics.Canvas, boolean):void");
    }

    public final String Q1(e97 e97Var) {
        if (this.E5) {
            return ag6.N0("PsaMessage_" + e97Var.k.fwd_from.psa_type);
        }
        return ag6.M0(2131750517, null);
    }

    public final boolean Q2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.Q2():boolean");
    }

    public final void Q3(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.T4;
            if (i < arrayList.size()) {
                kd2 kd2Var = (kd2) arrayList.get(i);
                if (this.ib.H0(this, kd2Var.t, !kd2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long B0 = e97.B0(this.T5.k);
                    int i2 = this.d6;
                    long M = ne2.M(kh7.s1(i2).M0(Long.valueOf(B0)), kh7.s1(i2).N0(B0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) e97.n1(this.T5);
                    int i3 = this.d6;
                    e97.a6(i3, M, tL_messageMediaToDo, kd2Var.t.id, !kd2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!kd2Var.i) {
                        TLObject b2 = kh7.s1(i2).b2(M);
                        kd2Var.y.k(b2);
                        kd2Var.z.U(b2, kd2Var.y, null);
                        kd2Var.q = new asb(uh3.l(b2), 12.0f, null);
                    }
                    this.i7[i].f(-1, !kd2Var.i, true);
                    if (this.B3 != null) {
                        if (!this.T5.P3() && e97.B0(this.T5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.B3.t(ag6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(e97.z0(tL_messageMediaToDo)), uh3.k(nic.t0, this.T5.a1())), true, true);
                        } else {
                            this.B3.t(ag6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(e97.z0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    kd2Var.i = !kd2Var.i;
                    invalidate();
                    return;
                }
                this.c5 = false;
            }
        }
    }

    public final boolean R(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.R(android.view.MotionEvent):boolean");
    }

    public final void R0(android.graphics.Canvas r34, defpackage.c97 r35, boolean r36, boolean r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.R0(android.graphics.Canvas, c97, boolean, boolean, float):void");
    }

    public final float R1(boolean z) {
        float f;
        f89 f89Var;
        float f2;
        if (!this.k1 && this.B6) {
            int i = this.C6;
            if (i >= 300) {
                f2 = 1.0f;
            } else {
                f2 = i / 300.0f;
            }
            f = f2 * 1.0f;
        } else {
            f = 1.0f;
        }
        if (!z && (f89Var = this.r3) != null) {
            return (1.0f - f89Var.k.e(false, 1.0f)) * f;
        }
        return f;
    }

    public final boolean R2() {
        e97 e97Var = this.T5;
        vr9 vr9Var = e97Var.y2;
        if (e97Var.D == 36 && vr9Var != null) {
            ArrayList arrayList = vr9Var.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof ct9)) {
                return true;
            }
        }
        return false;
    }

    public final void R3() {
        e97 e97Var;
        int i;
        boolean z;
        vr9 vr9Var;
        ArrayList arrayList;
        if (this.Oc && (e97Var = this.T5) != null) {
            boolean z2 = false;
            if (e97Var.X1) {
                i = em.f();
            } else {
                i = 0;
            }
            c97 c97Var = this.p3;
            if (c97Var != null && (arrayList = c97Var.f) != null) {
                this.Qa = pm.update(i, (View) this, false, this.Qa, (ArrayList<b97>) arrayList);
            } else {
                fd2 fd2Var = this.ib;
                if (fd2Var != null && fd2Var.g()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Qa = pm.update(i, this, z, this.Qa, this.T5.B2);
            }
            e97 e97Var2 = this.T5;
            if (e97Var2.D == 36 && (vr9Var = e97Var2.y2) != null) {
                fd2 fd2Var2 = this.ib;
                if (fd2Var2 == null || !fd2Var2.g()) {
                    z2 = true;
                }
                vr9Var.v = z2;
                this.T5.y2.a0(i);
            }
        }
    }

    public final boolean S() {
        return ze4.H(this.d6).l(getFilename());
    }

    public final void S0(Canvas canvas) {
        e97 e97Var;
        float f;
        e97 e97Var2 = this.T5;
        if ((e97Var2 == null || !e97Var2.r4()) && (e97Var = this.T5) != null && !e97Var.o4()) {
            e97 e97Var3 = this.T5;
            if (e97Var3.D != 27 && !e97Var3.n4() && this.m1 != null) {
                if (this.n1 || this.o1) {
                    w87 w87Var = this.M;
                    if (w87Var != null) {
                        int i = w87Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    z87 z87Var = this.L;
                    if (z87Var != null && z87Var.d.size() > 1) {
                        f = (getTop() + this.L.m.f) - getTranslationY();
                    } else {
                        f = y + this.yb.k0;
                    }
                    canvas.translate(this.d7 - getCompactSideMenuShift(), f + this.Yc);
                    this.m1.a(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean S2() {
        ct9 g4 = g4();
        if (g4 != null) {
            long j = this.qc;
            long j2 = 0;
            if (j != 0) {
                e9d e9dVar = g4.g0;
                if (e9dVar != null) {
                    j2 = e9dVar.t;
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

    public final void S3(boolean r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.S3(boolean, boolean, boolean):void");
    }

    public final boolean T(MotionEvent motionEvent) {
        fg0 fg0Var;
        ld2 ld2Var;
        fd2 fd2Var;
        TLRPC.Chat chat;
        int i;
        TLRPC.Chat chat2;
        if (this.z9 && this.k9 != null && (fg0Var = this.Y2) != null && (this.za != null || this.Aa != null)) {
            boolean contains = fg0Var.getBounds().contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.Z2 = contains;
                if (contains) {
                    this.Y2.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.Y2.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.Z2 && (fd2Var = this.ib) != null) {
                    if (this.V6) {
                        TLRPC.User user = this.Ja;
                        if (user != null && user.bot_inline_placeholder == null) {
                            fd2Var.t0(this, user.id);
                        } else {
                            String p = bjc.p(user);
                            fd2 fd2Var2 = this.ib;
                            if (p == null) {
                                p = this.T5.k.via_bot_name;
                            }
                            fd2Var2.g0(p);
                        }
                    } else {
                        TLRPC.User user2 = this.za;
                        if (user2 != null) {
                            fd2Var.W(this, user2, motionEvent.getX(), P1(motionEvent));
                        } else {
                            TLRPC.Chat chat3 = this.Aa;
                            if (chat3 != null) {
                                TLRPC.MessageFwdHeader messageFwdHeader = this.T5.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    int i2 = messageFwdHeader.channel_post;
                                    chat = this.Ka;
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
                                ld2Var = this;
                                fd2Var.U1(ld2Var, chat2, i, this.h1, this.i1, false);
                                ld2Var.Y2.setState(StateSet.NOTHING);
                                ld2Var.Z2 = false;
                                return ld2Var.Z2;
                            }
                        }
                    }
                }
                ld2Var = this;
                ld2Var.Y2.setState(StateSet.NOTHING);
                ld2Var.Z2 = false;
                return ld2Var.Z2;
            }
            ld2Var = this;
            return ld2Var.Z2;
        }
        this.Z2 = false;
        return false;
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
        sd2 sd2Var = this.yb;
        ob9 ob9Var = this.O;
        if (z) {
            if (!this.T5.P3()) {
                um7 um7Var = lvb.E3;
                if (J3()) {
                    v0 = lvb.v0(lvb.kd, this.gc);
                } else {
                    if (z3) {
                        i = lvb.Fb;
                    } else {
                        i = lvb.kd;
                    }
                    v0 = lvb.v0(i, this.gc);
                }
                um7Var.a(v0);
                if (J3()) {
                    f7 = (getPhotoBottom() + this.w0) - pl.M(9.0f);
                } else {
                    if (!this.G && !this.F) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - pl.M(f6)) + f3;
                    if (this.Ob && !v2()) {
                        if (this.K) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (ob9Var.i(sd2Var.L1) + pl.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.T5.r1) {
                    i2 = pl.M(11.0f);
                }
                hg0.t(um7Var, f4 + i2, f7 - pl.M(12.0f));
                um7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, um7Var.getBounds().centerX(), um7Var.getBounds().centerY());
                }
                um7Var.draw(canvas);
                um7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.T5.P3()) {
            if (!this.T5.r1) {
                i2 = pl.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (J3()) {
                M = (getPhotoBottom() + this.w0) - pl.M(21.5f);
            } else {
                if (!this.G && !this.F) {
                    f12 = 20.5f;
                }
                M = (f - pl.M(f12)) + f3;
                if (this.Ob) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * ob9Var.i(sd2Var.L1);
                }
            }
            RectF rectF = this.f4;
            rectF.set(f11, M, pl.M(14.0f) + f11, pl.M(14.0f) + M);
            int alpha = lvb.b2.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            lvb.b2.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, pl.M(1.0f), pl.M(1.0f), lvb.b2);
            lvb.b2.setAlpha(alpha);
            Drawable b2 = b2("drawableMsgError");
            hg0.t(b2, f11 + pl.M(6.0f), M + pl.M(2.0f));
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
        int i2 = this.d6;
        if (i > 0) {
            TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(j));
            if (X1 != null) {
                return bjc.r(X1);
            }
            return null;
        } else if (i < 0 && (M0 = kh7.s1(i2).M0(Long.valueOf(-j))) != null) {
            return M0.title;
        } else {
            return null;
        }
    }

    public final void T2(int i, int i2) {
        w87 w87Var = this.M;
        float f = w87Var.p;
        float f2 = w87Var.r;
        this.Hd = f - f2;
        this.Id = f2;
        this.Jd = (int) w87Var.q;
        this.Kd = (int) ((i * w87Var.s) / (i2 / 1000.0f));
    }

    public final void T3() {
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
        e97 e97Var = this.T5;
        int i9 = e97Var.D;
        float f5 = 0.0f;
        sd2 sd2Var = this.yb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.M1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.S1) {
                int i11 = this.Q6;
                if (!e97Var.P3()) {
                    f7 = 17.0f;
                }
                this.v3 = pl.M(f7) + i11 + this.u3;
                int i12 = this.v0 - this.x3;
                if (this.J) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - pl.M(f6)) - this.W1) - pl.M(17.0f);
                if (this.A7 && this.U8 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.w3 = pl.T1(M, pl.M(9.0f) + this.kb, a3());
            } else {
                if (this.Ob) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.T5.P3()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.v3 = pl.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.Q6;
                    if (!e97Var.P3() && !this.F6 && !this.K) {
                        f7 = 17.0f;
                    }
                    this.v3 = pl.M(f7) + i13 + this.u3;
                }
                int i14 = this.v0 - this.x3;
                if (this.J) {
                    f6 = 9.0f;
                }
                int M3 = i14 - pl.M(f6);
                if (this.A7 && this.U8 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                ob9 ob9Var = this.O;
                if (!ob9Var.p) {
                    i6 = ob9Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.w3 = pl.T1(M, pl.M(9.0f) + this.kb, a3());
            }
        } else {
            if (sd2Var.g0) {
                f2 = sd2Var.n0;
                f3 = sd2Var.o0;
                f = sd2Var.q0;
            } else {
                vl vlVar = this.U0;
                float f8 = vlVar.L0;
                float f9 = vlVar.M0;
                f = vlVar.O0;
                f2 = f8;
                f3 = f9;
            }
            this.v3 = f2 + pl.M(5.0f) + this.u3;
            if (v2()) {
                float compactLeft = getCompactLeft() - getExtraTextX();
                if (u2()) {
                    f4 = this.Id;
                } else if (this.L != null && this.M != null) {
                    f4 = getLeft();
                } else {
                    f4 = 0.0f;
                }
                this.v3 = compactLeft - f4;
            }
            M = f3 + f + pl.M(6.0f);
            float M4 = f + pl.M(6.0f);
            c97 c97Var = this.p3;
            if (c97Var == null) {
                i = 0;
            } else {
                i = -c97Var.b();
            }
            this.w3 = pl.T1(M4, i - pl.M(4.0f), a3()) + f3;
            z = false;
        }
        this.v3 += getExtraTextX();
        e97 e97Var2 = this.T5;
        if (e97Var2 != null && (i2 = e97Var2.D) != 0 && i2 != 24 && !e97Var2.w3() && !this.T5.r4()) {
            if (z && h2()) {
                this.w3 -= (1.0f - a3()) * (pl.M(16.0f) + this.s0.r);
            }
            if (z) {
                nd2 nd2Var = this.s0;
                if (nd2Var != null) {
                    i4 = nd2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = pl.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            c97 c97Var2 = this.p3;
            if (c97Var2 != null) {
                i10 = pl.M(4.0f) + c97Var2.c(sd2Var);
            }
            this.r0 = (int) ((f10 + pl.W1(a3(), i10, pl.M(6.0f))) - sd2Var.k0);
        }
        e97 e97Var3 = this.T5;
        if (e97Var3 != null && e97Var3.D == 17) {
            float f11 = this.w3;
            rd2 rd2Var = this.x2;
            if (rd2Var != null) {
                f5 = rd2Var.q;
            }
            this.w3 = f11 + f5;
        }
    }

    public final boolean U(MotionEvent motionEvent) {
        fd2 fd2Var;
        TLRPC.User user;
        TLRPC.Document document;
        if (this.z9 && this.k9 != null && this.Y2 != null && ((this.za != null || this.Aa != null) && this.Da != null && this.Ga != null)) {
            boolean contains = this.e3.getBounds().contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.f3 = contains;
                if (contains) {
                    this.e3.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.e3.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.f3 && (fd2Var = this.ib) != null && (user = this.za) != null) {
                    Drawable drawable = this.Ga.f[0];
                    if (drawable instanceof em) {
                        document = ((em) drawable).e;
                    } else {
                        document = null;
                    }
                    fd2Var.z(this, user, document, this.Fa);
                    r2();
                }
                this.e3.setState(StateSet.NOTHING);
                this.f3 = false;
            }
            return this.f3;
        }
        this.f3 = false;
        return false;
    }

    public final void U0(Canvas canvas, float f) {
        int i;
        if (this.U8 == 3) {
            int M = pl.M(32.0f);
            if (this.q7 != null) {
                this.h9 -= pl.M(18.0f);
                M += pl.M(18.0f);
            }
            float f2 = this.g9;
            float f3 = this.h9 + M;
            RectF rectF = this.f4;
            rectF.set(f2, this.h9, pl.M(32.0f) + f2, f3);
            x();
            int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            String str = "paintChatActionBackground";
            if (i2 != 0) {
                int alpha = c2("paintChatActionBackground").getAlpha();
                c2("paintChatActionBackground").setAlpha((int) (alpha * f));
                canvas.drawRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), c2("paintChatActionBackground"));
                c2("paintChatActionBackground").setAlpha(alpha);
            } else {
                float M2 = pl.M(16.0f);
                float M3 = pl.M(16.0f);
                if (this.X8) {
                    str = "paintChatActionBackgroundSelected";
                }
                canvas.drawRoundRect(rectF, M2, M3, c2(str));
            }
            if (i2()) {
                if (i2 != 0) {
                    int alpha2 = lvb.h2.getAlpha();
                    lvb.h2.setAlpha((int) (alpha2 * f));
                    canvas.drawRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), lvb.h2);
                    lvb.h2.setAlpha(alpha2);
                } else {
                    canvas.drawRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), lvb.h2);
                }
            }
            Drawable P0 = lvb.P0("drawableCommentSticker");
            if (v2()) {
                Drawable drawable = this.ad;
                if (drawable == null) {
                    drawable = P0.getConstantState().newDrawable().mutate();
                    this.ad = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.Ta, this.gc), PorterDuff.Mode.SRC_IN));
                P0 = this.ad;
            }
            hg0.t(P0, this.g9 + pl.M(4.0f), this.h9 + pl.M(4.0f));
            if (i2 != 0) {
                P0.setAlpha((int) (f * 255.0f));
                P0.draw(canvas);
                P0.setAlpha(255);
            } else {
                P0.draw(canvas);
            }
            if (this.q7 != null) {
                TextPaint textPaint = lvb.E2;
                if (v2()) {
                    i = lvb.Ta;
                } else {
                    i = lvb.Od;
                }
                textPaint.setColor(lvb.v0(i, this.gc));
                lvb.E2.setAlpha((int) (f * 255.0f));
                sd2 sd2Var = this.yb;
                if (sd2Var.V) {
                    if (sd2Var.W != null) {
                        canvas.save();
                        lvb.E2.setAlpha((int) ((1.0d - sd2Var.L1) * 255.0d * f));
                        canvas.translate(this.g9 + ((pl.M(32.0f) - sd2Var.Y) / 2), this.h9 + pl.M(30.0f));
                        sd2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    lvb.E2.setAlpha((int) (sd2Var.L1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.g9 + ((pl.M(32.0f) - this.y7) / 2), this.h9 + pl.M(30.0f));
                this.q7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final float U1(boolean z) {
        j63 j63Var;
        float f = this.zd;
        e97 e97Var = this.T5;
        if (e97Var != null && !e97Var.P3()) {
            int i = 0;
            if (z) {
                if (!this.n1) {
                    if (this.o1) {
                        j63Var = j63.i;
                    }
                } else {
                    j63Var = j63.g;
                }
                this.r1 = (int) Math.ceil(j63Var.getInterpolation(this.p1) * pl.M(35.0f));
                if (this.T5.D == 36) {
                    if (pl.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
                        this.r1 = 0;
                    }
                }
            }
            f += this.r1;
            if (v2()) {
                return f + getCompactSideMenuShift();
            }
            if (this.a7 && this.M != null) {
                if (b3()) {
                    i = 48;
                }
                return (pl.M(71 - i) * this.c7) + f;
            }
        }
        return f;
    }

    public final int U2(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.U2(int):int");
    }

    public final void U3() {
        TLRPC.Chat chat;
        if (this.T5 != null) {
            int i = this.d6;
            kh7 s1 = kh7.s1(i);
            TLRPC.MessageFwdHeader messageFwdHeader = this.T5.k.fwd_from;
            long e = nic.h(i).e();
            if (messageFwdHeader != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel) && (e97.B0(this.T5.k) == e || e97.B0(this.T5.k) == 1271266957)) {
                this.Aa = kh7.s1(i).M0(Long.valueOf(messageFwdHeader.from_id.channel_id));
                return;
            }
            if (messageFwdHeader != null) {
                if (e97.B0(this.T5.k) == 489000) {
                    long n = uh3.n(messageFwdHeader.from_id);
                    if (n >= 0) {
                        this.za = s1.X1(Long.valueOf(n));
                        return;
                    } else {
                        this.Aa = s1.M0(Long.valueOf(-n));
                        return;
                    }
                }
                TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                if (peer != null) {
                    long j = peer.user_id;
                    if (j != 0) {
                        if (!this.k6) {
                            TLRPC.Peer peer2 = messageFwdHeader.from_id;
                            if (peer2 instanceof TLRPC.TL_peerUser) {
                                this.za = s1.X1(Long.valueOf(peer2.user_id));
                                return;
                            }
                        }
                        this.za = s1.X1(Long.valueOf(j));
                        return;
                    } else if (peer.channel_id != 0) {
                        if (this.T5.k4()) {
                            TLRPC.Peer peer3 = messageFwdHeader.from_id;
                            if (peer3 instanceof TLRPC.TL_peerUser) {
                                this.za = s1.X1(Long.valueOf(peer3.user_id));
                                return;
                            }
                        }
                        this.Aa = s1.M0(Long.valueOf(messageFwdHeader.saved_from_peer.channel_id));
                        return;
                    } else {
                        long j2 = peer.chat_id;
                        if (j2 != 0) {
                            TLRPC.Peer peer4 = messageFwdHeader.from_id;
                            if (peer4 instanceof TLRPC.TL_peerUser) {
                                this.za = s1.X1(Long.valueOf(peer4.user_id));
                                return;
                            } else {
                                this.Aa = s1.M0(Long.valueOf(j2));
                                return;
                            }
                        }
                        return;
                    }
                } else if ((messageFwdHeader.from_id instanceof TLRPC.TL_peerUser) && (messageFwdHeader.imported || e97.B0(this.T5.k) == e)) {
                    this.za = s1.X1(Long.valueOf(messageFwdHeader.from_id.user_id));
                    return;
                }
            }
            if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.saved_from_name) && (messageFwdHeader.imported || e97.B0(this.T5.k) == e)) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                this.za = tL_user;
                tL_user.first_name = messageFwdHeader.saved_from_name;
            } else if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name) && (messageFwdHeader.imported || e97.B0(this.T5.k) == e)) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                this.za = tL_user2;
                tL_user2.first_name = messageFwdHeader.from_name;
            } else {
                long B0 = e97.B0(this.T5.k);
                long a1 = this.T5.a1();
                TLRPC.Chat chat2 = null;
                if (uh3.y(a1)) {
                    chat = s1.M0(Long.valueOf(-a1));
                } else {
                    chat = null;
                }
                if (uh3.y(B0)) {
                    chat2 = s1.M0(Long.valueOf(-B0));
                }
                if (uh3.B(e97.B0(this.T5.k))) {
                    if (this.T5.P3()) {
                        this.za = nic.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat a12 = s1.a1(Integer.valueOf((int) (e97.B0(this.T5.k) & 4294967295L)));
                    if (a12 != null) {
                        this.za = s1.X1(Long.valueOf(a12.user_id));
                    }
                } else if (uh3.D(a1) && (!this.T5.k.post || (chat != null && chat.signature_profiles))) {
                    this.za = s1.X1(Long.valueOf(a1));
                } else if (this.T5.k.post && chat2 != null && !chat2.signature_profiles) {
                    this.Aa = chat2;
                } else if (uh3.y(a1)) {
                    this.Aa = chat;
                } else {
                    TLRPC.Message message = this.T5.k;
                    if (message.post) {
                        this.Aa = s1.M0(Long.valueOf(message.peer_id.channel_id));
                    }
                }
            }
        }
    }

    public final boolean V(defpackage.e97 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.V(e97):boolean");
    }

    public final void V0(android.graphics.Canvas r38, float r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.V0(android.graphics.Canvas, float):void");
    }

    public final ImageReceiver V1(int i) {
        TLRPC.PollAnswer pollAnswer;
        zn8 zn8Var;
        zn8 zn8Var2;
        e97 e97Var = this.T5;
        if (e97Var != null && e97Var.D == 17) {
            if (i == -2) {
                rd2 rd2Var = this.x2;
                if (rd2Var != null && (zn8Var2 = rd2Var.m) != null) {
                    return zn8Var2.b;
                }
                return null;
            } else if (i == -3) {
                rd2 rd2Var2 = this.x2;
                if (rd2Var2 != null && (zn8Var = rd2Var2.n) != null) {
                    return zn8Var.b;
                }
                return null;
            } else {
                ArrayList arrayList = this.T4;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        kd2 kd2Var = (kd2) obj;
                        xn8 xn8Var = kd2Var.x;
                        if (xn8Var != null && (pollAnswer = kd2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return xn8Var.c;
                        }
                    }
                }
            }
        }
        jh5 jh5Var = this.a6;
        if (jh5Var != null) {
            ArrayList arrayList2 = jh5Var.c;
            hh5 hh5Var = jh5Var.b;
            if (hh5Var != null && i >= 0 && i < hh5Var.a.size()) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) jh5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((ih5) arrayList2.get(i3)).G == messageExtendedMedia) {
                        return ((ih5) arrayList2.get(i3)).f;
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
        boolean P3 = this.T5.P3();
        int i2 = 0;
        sd2 sd2Var = this.yb;
        if (P3) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.Q6 + sd2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + pl.M(11.0f) + currentBackgroundLeft2;
            this.o0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.Q6 + sd2Var.h0);
            } else {
                currentBackgroundLeft = getCurrentBackgroundLeft();
            }
            if (this.T5.D == 19) {
                M = 0;
            } else {
                if (!this.F6 && this.K) {
                    f = 11.0f;
                } else {
                    f = 17.0f;
                }
                M = pl.M(f);
            }
            extraTextX = currentBackgroundLeft + M + getExtraTextX();
            this.o0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.T1) {
            this.o0 = pl.M(11.0f) + extraTextX;
            int M3 = pl.M(14.0f) + this.kb;
            this.u0 = M3;
            StaticLayout staticLayout = this.g2;
            if (staticLayout != null) {
                this.u0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.U1) {
            int M4 = pl.M(14.0f) + this.kb;
            this.u0 = M4;
            StaticLayout staticLayout2 = this.g2;
            if (staticLayout2 != null) {
                this.u0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.T5.D == 19) {
            this.u0 = pl.M(6.0f) + this.kb;
            if (!this.T5.O3()) {
                this.o0 = getCurrentBackgroundLeft();
            } else {
                this.o0 -= pl.M(4.0f);
            }
        } else {
            int M5 = pl.M(8.0f) + this.kb;
            this.u0 = M5;
            e97 e97Var = this.T5;
            float f4 = 2.0f;
            if (e97Var.D == 36) {
                if (this.w1 && this.p3 != null && R2()) {
                    this.u0 = io9.v(7.0f, this.p3.b(), this.u0);
                } else {
                    vr9 vr9Var = this.T5.y2;
                    if (vr9Var != null && vr9Var.X()) {
                        int i3 = this.u0;
                        if (this.kb <= 0) {
                            f4 = -3.0f;
                        }
                        this.u0 = pl.M(f4) + i3;
                    }
                }
            } else {
                if (e97Var.E2 && (i = tla.T0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += pl.M(f4);
                    this.u0 = M5;
                }
                if (this.T5.E2 && this.kb > 0) {
                    this.u0 = pl.M(5.0f) + M5;
                }
            }
        }
        if (this.T5.r4()) {
            this.q0 = pl.M(14.0f) + this.u0;
        } else {
            boolean z2 = this.v1;
            int i4 = this.u0;
            if (z2) {
                this.q0 = pl.M(10.0f) + i4;
                this.u0 = io9.v(13.0f, this.W1, this.u0);
                if (this.u2 && !this.U1 && !this.T5.w3()) {
                    this.u0 = pl.M(44.0f) + this.u0;
                }
            } else {
                this.q0 = pl.M(10.0f) + this.T5.X5(sd2Var) + i4;
            }
        }
        if (this.v1) {
            M2 = pl.M(10.0f) + this.T5.X5(sd2Var) + this.u0;
        } else {
            int i5 = this.q0 + this.W1;
            if (this.u2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int M6 = pl.M(f2) + i5;
            if (this.W1 <= 0) {
                f3 = -8.0f;
            }
            M2 = pl.M(f3) + M6;
        }
        this.r0 = M2;
        this.p0 = this.o0;
        if (this.T5.x2 != 0.0f && this.T7 != null) {
            int M7 = this.e7 - pl.M(31.0f);
            e97 e97Var2 = this.T5;
            int i6 = M7 - e97Var2.v2;
            if (!this.f7) {
                int i7 = this.Q9;
                if (e97Var2.P3()) {
                    i2 = 20;
                }
                i6 = xq8.B(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.o0 = (i6 - getExtraTimeX()) + this.o0;
            }
        }
    }

    public final void V3() {
        Window window;
        if (this.Db == null) {
            Activity X = pl.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                g54 g54Var = new g54(window, new se1(this, (byte) 24));
                this.Db = g54Var;
                if (this.O0) {
                    g54Var.a();
                }
            }
        }
        g54 g54Var2 = this.Db;
        if (g54Var2 != null) {
            g54Var2.i();
        }
    }

    public final boolean W(MotionEvent motionEvent) {
        byte b;
        w87 w87Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!w2() || this.T5.D == 16) && (((b = this.M1) != 5 && b != 1) || (w87Var = this.M) == null || (w87Var.l & 4) != 0)) {
            int i3 = this.T5.D;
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
                    e97 e97Var = this.T5;
                    if (e97Var.D == 16) {
                        boolean J4 = e97Var.J4();
                        int i4 = this.V3;
                        if (x >= i4) {
                            if (ag6.a0) {
                                M = 0;
                            } else {
                                M = this.e7 - pl.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!J4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= pl.M(i + 30) + i5 && P1 >= this.W3 - pl.M(14.0f)) {
                                if (P1 <= pl.M(50.0f) + this.W3) {
                                    this.c4 = true;
                                    this.L2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.V3;
                                        if (ag6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.e7 - pl.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!J4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = pl.M(i2) + i7;
                                        Drawable[] drawableArr2 = lvb.G4;
                                        int x2 = cq1.x(2, M3, drawableArr2[J4 ? 1 : 0]);
                                        int j = cq1.j(2, this.W3, drawableArr2[J4 ? 1 : 0]);
                                        drawableArr[0].setBounds(x2 - pl.M(20.0f), j - pl.M(20.0f), pl.M(20.0f) + x2, pl.M(20.0f) + j);
                                        drawableArr[0].setHotspot(x, P1);
                                        drawableArr[0].setState(this.N2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.V3 - pl.M(20.0f)) {
                        if (x <= pl.M(20.0f) + this.V3 && P1 >= this.W3 - pl.M(4.0f)) {
                            if (P1 <= pl.M(30.0f) + this.W3) {
                                this.c4 = true;
                                invalidate();
                                return true;
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (this.c4) {
                        if (this.T5.D == 16 && (drawable2 = drawableArr[0]) != null) {
                            drawable2.setState(StateSet.NOTHING);
                        }
                        this.c4 = false;
                        playSoundEffect(0);
                        this.ib.b2(this, this.V3, this.W3);
                        invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 2 && this.T5.D == 16 && this.c4 && (drawable = drawableArr[0]) != null) {
                    drawable.setHotspot(x, P1);
                }
            }
        }
        return false;
    }

    public final void W0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.W0(android.graphics.Canvas):void");
    }

    public final float W1(int i) {
        kd2 kd2Var;
        if (i >= 0) {
            ArrayList arrayList = this.T4;
            if (i < arrayList.size()) {
                int i2 = ((kd2) arrayList.get(i)).b;
                int i3 = this.kb;
                float f = i2 + i3;
                sd2 sd2Var = this.yb;
                if (sd2Var.u2) {
                    float f2 = sd2Var.L1;
                    f += ((1.0f - f2) * sd2Var.v2) + (i3 * f2);
                    if (this.T5.o5()) {
                        f -= this.kb;
                    }
                }
                if (sd2Var.x0) {
                    f += sd2Var.k0;
                }
                return f + kd2Var.c + pl.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void W3(e97 e97Var) {
        boolean z;
        boolean z2;
        String C;
        int i = 0;
        this.E8 = false;
        if (e97Var.D == 9 && this.M1 == 1 && !this.O1 && this.L == null && this.M == null) {
            TLRPC.Document F0 = e97Var.F0();
            int i2 = this.d6;
            wq3 wq3Var = il8.a;
            if (!kh7.s1(i2).n4.G0.f && F0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(F0.mime_type) || ((C = ze4.C(F0)) != null && C.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = F0.size;
                    if (j > 0 && j <= 2097152 && !il8.c.containsKey(Long.valueOf(F0.id))) {
                        if (this.D8 == null) {
                            this.D8 = new gl8();
                        }
                        this.K8 = this.e7 - pl.M(11.0f);
                        dl8 dl8Var = (dl8) il8.b.get(Long.valueOf(F0.id));
                        if (dl8Var != null) {
                            try {
                                this.I8 = this.D8.f(dl8Var, this.K8);
                                z = true;
                            } catch (Throwable th) {
                                ef4.g(th, true);
                                long j2 = F0.id;
                                il8.b.remove(Long.valueOf(j2));
                                il8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.K8;
                            Paint paint = gl8.B;
                            this.I8 = Math.round((i3 * 7.0f) / 5.0f);
                            e3(e97Var);
                            z = false;
                        }
                        this.G8 = z;
                        if (this.kb == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.F8 = z2;
                        if (!z2) {
                            i = pl.M(6.0f);
                        }
                        this.kb += this.I8 + i;
                        this.E8 = true;
                    }
                }
            }
        }
    }

    public final boolean X(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.X(android.view.MotionEvent):boolean");
    }

    public final void X0(Canvas canvas) {
        float f;
        ld2 ld2Var;
        Canvas canvas2;
        if (this.zc || this.Ac) {
            w87 w87Var = this.M;
            if (w87Var == null || (w87Var.c == 0 && w87Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                Nd.setColor(compactHeaderColor);
                Od.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                if (this.J) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float M = pl.M(f);
                if (this.zc) {
                    ld2Var = this;
                    canvas2 = canvas;
                    ld2Var.Z0(canvas2, this.xc, compactLeft, M, compactHeaderColor);
                    M += pl.M(24.0f);
                } else {
                    ld2Var = this;
                    canvas2 = canvas;
                }
                if (ld2Var.Ac) {
                    ld2Var.Z0(canvas2, ld2Var.yc, compactLeft, M, compactHeaderColor);
                }
            }
        }
    }

    public final float X1(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.T4;
            if (i < arrayList.size()) {
                int i2 = ((kd2) arrayList.get(i)).b;
                int i3 = this.kb;
                float f = i2 + i3;
                sd2 sd2Var = this.yb;
                if (sd2Var.u2) {
                    float f2 = sd2Var.L1;
                    f += ((1.0f - f2) * sd2Var.v2) + (i3 * f2);
                    if (this.T5.o5()) {
                        f -= this.kb;
                    }
                }
                if (sd2Var.x0) {
                    f += sd2Var.k0;
                }
                return f - pl.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void X3() {
        boolean z;
        String l0;
        double d;
        double d2;
        double d3;
        zn8 zn8Var;
        zn8 zn8Var2;
        e97 e97Var = this.T5;
        if (e97Var != null) {
            cd2 cd2Var = this.fc;
            if (cd2Var != null && cd2Var.rewindCount != 0 && cd2Var.rewindByBackSeek) {
                e97Var.b0 = cd2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.T5.T3()) {
                rd2 rd2Var = this.x2;
                if (rd2Var != null && (zn8Var2 = rd2Var.m) != null) {
                    zn8Var2.p(true);
                }
                rd2 rd2Var2 = this.x2;
                if (rd2Var2 != null && (zn8Var = rd2Var2.n) != null) {
                    zn8Var.p(true);
                }
            }
            byte b = this.M1;
            ad2 ad2Var = this.G4;
            int i = 0;
            double d4 = 0.0d;
            if (b == 4) {
                if (ad2Var != null) {
                    ad2Var.a();
                }
                if (this.A3 != null) {
                    if (!PhotoViewer.N0(this.T5)) {
                        if (MediaController.z().w0 == this.T5) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                tm m = this.U0.m();
                if (m != null) {
                    e97 e97Var2 = this.T5;
                    int i2 = m.d[4] / 1000;
                    e97Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = e97Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !e97Var2.n5() && e97.L4(this.T5.k) && m.s()) {
                        this.ib.d0(this.T5);
                    }
                } else {
                    d3 = 0.0d;
                }
                if (d3 == 0.0d) {
                    d3 = this.T5.M0();
                }
                if (MediaController.z().H(this.T5)) {
                    d3 -= this.T5.b0 * d3;
                } else if (m != null) {
                    if (d3 != 0.0d) {
                        d3 = Math.max(0.0d, d3 - (m.o() / 1000));
                    }
                    if (this.ib != null && m.o() >= 3000) {
                        this.ib.r0();
                    }
                }
                if (this.P4 != d3) {
                    String h0 = pl.h0((int) d3, false, false);
                    this.F3 = (int) Math.ceil(lvb.C2.measureText(h0));
                    this.A3 = new StaticLayout(h0, lvb.C2, this.F3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.P4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Ob;
            q5a q5aVar = this.H4;
            if (z3) {
                if (this.F4) {
                    if (!q5aVar.f) {
                        q5aVar.f(true, this.T5.b0);
                    }
                } else {
                    if (!ad2Var.e) {
                        ad2Var.g(this.T5.b0);
                        ad2Var.q = this.T5.g0;
                    }
                    ad2Var.a();
                }
                TLRPC.Document F0 = this.T5.F0();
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
                long j = this.Fc;
                if (j >= 0) {
                    d2 = j;
                } else if (MediaController.z().H(this.T5)) {
                    d2 = Math.max(0.0d, d2 - this.T5.i0);
                }
                if (this.P4 != d2) {
                    this.P4 = d2;
                    String h02 = pl.h0((int) d2, true, false);
                    this.Q4 = (int) Math.ceil(lvb.T2.measureText(h02));
                    this.O4 = new StaticLayout(h02, lvb.T2, this.Q4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                float f = this.T5.b0;
                if (f != 0.0f) {
                    this.ac = f;
                    if (f > 0.9f) {
                        this.ac = 1.0f;
                    }
                }
                invalidate();
            } else if (this.N1 != null) {
                if (this.F4) {
                    if (!q5aVar.f) {
                        q5aVar.f(true, this.T5.b0);
                    }
                    z = true;
                } else {
                    if (!ad2Var.e) {
                        ad2Var.g(this.T5.b0);
                        ad2Var.q = this.T5.g0;
                    }
                    ad2Var.i(this.T5);
                    z = false;
                }
                byte b2 = this.M1;
                if (b2 == 5) {
                    z = true;
                }
                if (b2 == 3) {
                    long j2 = this.Fc;
                    if (j2 >= 0) {
                        d = j2;
                    } else if (!MediaController.z().H(this.T5)) {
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
                        d = this.T5.i0;
                    }
                    if (this.P4 != d) {
                        this.P4 = d;
                        String h03 = pl.h0((int) d, true, false);
                        this.Q4 = (int) Math.ceil(lvb.N2.measureText(h03));
                        this.O4 = new StaticLayout(h03, lvb.N2, this.Q4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double M0 = this.T5.M0();
                    if (MediaController.z().H(this.T5)) {
                        i = this.T5.i0;
                    }
                    double d5 = i;
                    if (this.P4 != d5) {
                        this.P4 = d5;
                        this.O4 = new StaticLayout(pl.l0(i, (int) M0), lvb.N2, (int) Math.ceil(lvb.N2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                    z2 = z;
                }
                if (z2) {
                    invalidate();
                }
            }
        }
    }

    public final boolean Y(MotionEvent motionEvent) {
        qk8 K1;
        fd2 fd2Var = this.ib;
        if (fd2Var == null) {
            K1 = null;
        } else {
            K1 = fd2Var.K1();
        }
        qk8 qk8Var = K1;
        int i = 0;
        if (this.T5 != null) {
            vl vlVar = this.U0;
            if (vlVar.E() && qk8Var != null && !this.T5.t4() && !this.T5.H2() && ((!e97.L4(this.T5.k) || this.K5) && !this.Ob && !this.T5.K2() && ((!this.T5.V2() || e97.u3(this.T5.k)) && !this.T5.n5()))) {
                e97 e97Var = this.T5;
                rwa rwaVar = this.ga;
                if (rwaVar != null) {
                    Integer num = (Integer) rwaVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return qk8Var.b(motionEvent, this, vlVar, e97Var, i);
            }
        }
        return false;
    }

    public final int Y1(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.T4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((kd2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public rwa Y2() {
        return rwa.e(this);
    }

    public final void Y3() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.S0) {
            return;
        }
        boolean z4 = true;
        if ((!this.A6 && !this.z6 && !isPressed()) || (this.O1 && this.U0.B())) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !this.S3) {
            z2 = false;
        } else {
            z2 = true;
        }
        RadialProgress2 radialProgress2 = this.Q0;
        radialProgress2.n(z2, false);
        if (this.Z3 != 0) {
            if (!z && !this.U3) {
                z3 = false;
            } else {
                z3 = true;
            }
            radialProgress2.n(z3, true);
        }
        if (!z && !this.T3) {
            z4 = false;
        }
        this.R0.n(z4, false);
    }

    public final void Z() {
        zn8 zn8Var;
        zn8 zn8Var2;
        e97 e97Var = this.T5;
        if (e97Var != null && e97Var.T3()) {
            rd2 rd2Var = this.x2;
            if (rd2Var != null && (zn8Var2 = rd2Var.n) != null) {
                zn8Var2.c();
            }
            rd2 rd2Var2 = this.x2;
            if (rd2Var2 != null && (zn8Var = rd2Var2.m) != null) {
                zn8Var.c();
            }
        }
    }

    public final void Z0(Canvas canvas, gd2 gd2Var, float f, float f2, int i) {
        int i2;
        int intrinsicWidth;
        int intrinsicHeight;
        boolean z;
        int M = pl.M(16.0f);
        RectF rectF = gd2Var.d;
        ImageReceiver imageReceiver = gd2Var.b;
        boolean z2 = gd2Var.a;
        float f3 = M;
        rectF.set(f, f2, gd2Var.j + f, f2 + f3);
        canvas.save();
        float a = gd2Var.e.a(0.02f);
        RectF rectF2 = gd2Var.d;
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        int p1 = lvb.p1(0.15f, i);
        fg0 fg0Var = gd2Var.k;
        if (fg0Var == null) {
            gd2Var.l = p1;
            fg0 Y = lvb.Y(p1, 6, 6);
            gd2Var.k = Y;
            Y.setCallback(this);
        } else if (gd2Var.l != p1) {
            gd2Var.l = p1;
            lvb.F1(fg0Var, p1, true);
        }
        gd2Var.k.setBounds((int) (rectF2.left - pl.M(6.0f)), (int) (rectF2.top - pl.M(4.0f)), (int) (rectF2.right + pl.M(6.0f)), (int) (rectF2.bottom + pl.M(4.0f)));
        gd2Var.k.draw(canvas);
        if (!z2) {
            fd2 fd2Var = this.ib;
            if (fd2Var != null && fd2Var.l1(this, 0)) {
                z = true;
            } else {
                z = false;
            }
            a1(canvas, gd2Var, i, z);
        }
        if (this.Dc == null) {
            this.Dc = getContext().getResources().getDrawable(2131232340).mutate();
        }
        if (z2) {
            i2 = lvb.v0(lvb.Fd, this.gc);
        } else {
            i2 = i;
        }
        this.Dc.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        int i3 = (int) (((M - intrinsicWidth) / 2.0f) + f);
        int i4 = (int) (((M - intrinsicHeight) / 2.0f) + f2);
        this.Dc.setBounds(i3, i4, this.Dc.getIntrinsicWidth() + i3, this.Dc.getIntrinsicHeight() + i4);
        canvas.save();
        if (!z2) {
            float f4 = f3 / 2.0f;
            canvas.scale(-1.0f, 1.0f, f + f4, f4 + f2);
        }
        this.Dc.draw(canvas);
        canvas.restore();
        float M2 = f + f3 + pl.M(6.0f);
        if (gd2Var.f != null) {
            Nd.setColor(i2);
            Y0(canvas, gd2Var.f, M2, f2);
            Nd.setColor(i);
            M2 += pl.M(4.0f) + N1(gd2Var.f);
        }
        if (gd2Var.i) {
            imageReceiver.i0(M2, f2, f3, f3);
            imageReceiver.setAlpha(1.0f);
            imageReceiver.h(canvas, null);
            M2 += pl.M(5.0f) + M;
        }
        StaticLayout staticLayout = gd2Var.g;
        if (staticLayout != null) {
            if (z2) {
                staticLayout.getPaint().setColor(mo2.k(lvb.p1(0.7f, i2), lvb.v0(lvb.ua, this.gc)));
            }
            Y0(canvas, gd2Var.g, M2, f2);
            if (z2) {
                gd2Var.g.getPaint().setColor(i);
            }
            M2 += pl.M(4.0f) + N1(gd2Var.g);
        }
        if (gd2Var.h != null) {
            canvas.save();
            canvas.translate(M2 - gd2Var.h.getLineLeft(0), ((M - gd2Var.h.getHeight()) / 2.0f) + f2);
            if (z2) {
                gd2Var.h.draw(canvas);
            } else {
                StaticLayout staticLayout2 = gd2Var.h;
                AtomicReference atomicReference = this.Ec;
                ArrayList arrayList = this.jc;
                swa.h(this, this.n0, i, -pl.M(2.0f), atomicReference, 0, staticLayout2, arrayList, canvas, false);
                pm.drawAnimatedEmojis(canvas, gd2Var.h, this.Ra, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, L1(2, i));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final void Z2(e97 e97Var) {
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
        z87 z87Var;
        TLRPC.Chat M0;
        e97 primaryMessageObject = getPrimaryMessageObject();
        long a1 = e97Var.a1();
        boolean z5 = e97Var.r1;
        int i4 = this.d6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                TLRPC.User X12 = kh7.s1(e97Var.K1).X1(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (X12 == null) {
                    replace = null;
                } else {
                    replace = bjc.r(X12);
                }
            } else {
                TLRPC.Message message2 = e97Var.k;
                if (message2.post_author != null) {
                    if (this.n6 && e97Var.a1() == e97.B0(e97Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = e97Var.k.post_author.replace("\n", "");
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
                                replace = ag6.M0(2131748966, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", ag6.D0().B0().format(date), ag6.D0().o0().format(date));
                                } catch (Exception e) {
                                    ef4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + ag6.M0(2131748966, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!e97Var.P3() && a1 > 0 && e97Var.k.post && (X1 = kh7.s1(i4).X1(Long.valueOf(a1))) != null) {
                        replace = ix2.m(0, X1.first_name, X1.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (e97.B0(e97Var.k) < j && (M0 = kh7.s1(i4).M0(Long.valueOf(-e97.B0(e97Var.k)))) != null && M0.signature_profiles && (e97Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.T5.q3()) {
            kh7.s1(i4).X1(Long.valueOf(a1));
        }
        boolean y2 = e97Var.y2();
        if (!e97Var.r1 && !e97Var.k.edit_hide) {
            if (this.M != null && (z87Var = this.L) != null && !z87Var.d.isEmpty()) {
                this.zb = false;
                y2 = ((e97) this.L.d.get(0)).y2();
                if (!((e97) this.L.d.get(0)).k.edit_hide) {
                    int size = this.L.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        e97 e97Var2 = (e97) this.L.d.get(i6);
                        if ((e97Var2.k.flags & 32768) != 0 || e97Var2.Z2()) {
                            this.zb = true;
                            break;
                        }
                    }
                }
            } else {
                if ((e97Var.k.flags & 32768) == 0 && !e97Var.Z2()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.zb = z4;
            }
        } else {
            this.zb = false;
        }
        e97 e97Var3 = this.T5;
        boolean z6 = this.zb;
        z87 z87Var2 = this.L;
        if (z87Var2 != null) {
            ArrayList arrayList = z87Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                e97 e97Var4 = (e97) arrayList.get(i7);
                if (e97Var4 != null && (message = e97Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = e97Var.k.edit_date;
        }
        String O3 = O3(e97Var3, e97Var, z6, i);
        if (this.T5.k.video_processing_pending) {
            O3 = ag6.a0(null, null, 2131745518, O3);
        }
        if (replace != null) {
            TLRPC.Message message3 = e97Var.k;
            if (message3.via_business_bot_id != j) {
                this.U9 = tg4.p(O3, ", ");
            } else {
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                if (messageFwdHeader2 != null && messageFwdHeader2.imported) {
                    this.U9 = a10.i(" ", O3);
                } else {
                    this.U9 = a10.i(", ", O3);
                }
            }
        } else {
            this.U9 = O3;
        }
        TLRPC.MessageMedia o1 = e97.o1(this.T5.k);
        if ((o1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) o1).game_outcome != null) {
            TLRPC.MessageMedia o12 = e97.o1(this.T5.k);
            if ((o12 instanceof TLRPC.TL_messageMediaDice) && (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o12).game_outcome) != null) {
                j5 = tL_messages_emojiGameOutcome.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", t6b.K0(j5), "  ", this.U9);
            this.U9 = concat;
            this.U9 = t6b.S0(concat, 0.55f, pl.M(-0.33f), 1.05f);
        }
        if (e97.B0(this.T5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            CharSequence concat2 = TextUtils.concat("⭐️", pl.p0((int) j2, 0), "  ", this.U9);
            this.U9 = concat2;
            this.U9 = t6b.Y0(false, concat2, 0.8f, null, pl.M(-0.33f), 0.94f);
        }
        TLRPC.Message message4 = this.T5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.U9 = TextUtils.concat(ag6.M0(2131748237, null), ", ", this.U9);
            } else if (i3 == 15724800) {
                this.U9 = TextUtils.concat(ag6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.U9);
            } else if (i3 == 7862400) {
                this.U9 = TextUtils.concat(ag6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.U9);
            } else if (i3 == 2592000) {
                this.U9 = TextUtils.concat(ag6.M0(2131748253, null), ", ", this.U9);
            } else if (i3 == 1209600) {
                this.U9 = TextUtils.concat(ag6.M0(2131748269, null), ", ", this.U9);
            } else if (i3 == 604800) {
                this.U9 = TextUtils.concat(ag6.M0(2131748238, null), ", ", this.U9);
            } else if (i3 == 86400) {
                this.U9 = TextUtils.concat(ag6.M0(2131748268, null), ", ", this.U9);
            } else {
                this.U9 = TextUtils.concat(ag6.a0(null, null, 2131748239, Integer.valueOf(i3)), ", ", this.U9);
            }
        }
        TextPaint textPaint = lvb.T2;
        CharSequence charSequence2 = this.U9;
        if (charSequence2 == null) {
            length = 0;
        } else {
            length = charSequence2.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence2, 0, length));
        this.Q9 = ceil;
        this.R9 = ceil;
        e97 e97Var5 = this.T5;
        if ((e97Var5.r1 && e97Var5.k.date == 2147483646) || e97Var5.w1) {
            this.Q9 = ceil - pl.M(8.0f);
        }
        fd2 fd2Var = this.ib;
        if (fd2Var != null && fd2Var.O() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = e97Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.va = ag6.S(null, Math.max(1, message5.views));
            this.ua = (int) Math.ceil(lvb.T2.measureText(S2));
            this.Q9 = (int) (this.ua + (((lvb.T2.getTextSize() - pl.M(2.0f)) * lvb.M3.getIntrinsicWidth()) / lvb.M3.getIntrinsicHeight()) + pl.M(10.0f) + this.Q9);
        }
        if (e97Var.D == 20) {
            ag6 D0 = ag6.D0();
            TLRPC.MessageMedia messageMedia = e97Var.k.media;
            String a0 = ag6.a0(null, null, 2131747085, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.pa = a0;
            this.oa = (int) Math.ceil(lvb.v2.measureText(a0));
        }
        if (this.i6 && this.n6 && ((!this.r6 || this.p6) && y2)) {
            this.ya = ag6.S(null, getRepliesCount());
            this.xa = (int) Math.ceil(lvb.T2.measureText(S));
            this.Q9 = (int) (this.xa + (((lvb.T2.getTextSize() - pl.M(2.0f)) * lvb.Q3.getIntrinsicWidth()) / lvb.Q3.getIntrinsicHeight()) + pl.M(10.0f) + this.Q9);
        } else {
            this.ya = null;
        }
        if (this.t6) {
            this.Q9 = io9.v(3.0f, lvb.U3.getIntrinsicWidth(), this.Q9);
        }
        if (e97Var.r1) {
            if (e97Var.n4()) {
                this.Q9 = pl.M(18.0f) + this.Q9;
            } else if (e97Var.o4() && e97Var.k.peer_id.channel_id != j && !e97Var.A4()) {
                this.Q9 = pl.M(18.0f) + this.Q9;
            }
        }
        if (this.T5.P5()) {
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
                fd2 fd2Var2 = this.ib;
                if (fd2Var2 != null && fd2Var2.g()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.m0 = new cm(pl.M(14.0f), 23, this, z3);
            }
            if (this.k0 == this.T5.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.m0.g(ux3.g(effect.emoticon), z2);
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
            this.k0 = this.T5.f1();
        }
        if (this.j0 != j && !this.T5.w1) {
            this.Q9 = pl.M(18.0f) + this.Q9;
        }
        if (replace != null) {
            int i8 = this.Y6;
            if (i8 == 0) {
                i8 = pl.M(1000.0f);
                this.Y6 = i8;
            }
            int i9 = i8 - this.Q9;
            if (e97Var.P3()) {
                if (e97Var.D == 5) {
                    M = pl.M(20.0f);
                } else {
                    M = pl.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = ux3.m(replace, lvb.T2.getFontMetricsInt(), false, null, 0);
            int ceil2 = (int) Math.ceil(lvb.T2.measureText(m, 0, m.length()));
            this.T9 = Math.min(ceil2, i9);
            if (ceil2 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, lvb.T2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil2;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (e97Var.k.via_business_bot_id != j) {
                spannableStringBuilder.append(this.U9);
                spannableStringBuilder.append(charSequence);
            } else {
                spannableStringBuilder.append(charSequence);
                spannableStringBuilder.append(this.U9);
            }
            this.U9 = spannableStringBuilder;
            this.R9 += i2;
            this.Q9 += i2;
            return;
        }
        this.T9 = 0;
    }

    public final void Z3() {
        e97 e97Var;
        int i;
        float f;
        int i2;
        float f2;
        int i3;
        if (!this.T5.P5()) {
            return;
        }
        ob9 ob9Var = this.O;
        if (!ob9Var.p) {
            w87 w87Var = this.M;
            if (w87Var != null) {
                int i4 = w87Var.l;
                if ((i4 & 8) == 0 || (i4 & 1) == 0) {
                    return;
                }
            }
            e97 e97Var2 = this.T5;
            int i5 = 0;
            if (e97Var2.D != 19 && !e97Var2.H2() && !this.T5.N2()) {
                float f3 = 11.0f;
                if (this.T5.P3()) {
                    ob9Var.b = pl.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Ob) {
                    int M = pl.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.K) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    int M2 = pl.M(pl.W1(getVideoTranscriptionProgress(), 0, i3)) + M;
                    ob9Var.b = M2;
                    ob9Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * pl.M(9.0f)));
                } else {
                    int M3 = pl.M((this.F6 || !this.K) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    ob9Var.b = M3;
                    if (this.F6) {
                        ob9Var.b = M3 - pl.M(9.0f);
                    }
                }
            } else if (this.T5.P3()) {
                ob9Var.b = (getMeasuredWidth() - ob9Var.o) - pl.M(16.0f);
            } else {
                ob9Var.b = getCurrentBackgroundLeft();
            }
            if (v2()) {
                float compactLeft = getCompactLeft();
                if (u2()) {
                    f2 = this.Id;
                } else if (this.L != null && this.M != null) {
                    f2 = getLeft();
                } else {
                    f2 = 0.0f;
                }
                ob9Var.b = (int) (compactLeft - f2);
            }
            if (!this.T5.P3() && this.M != null && !v2()) {
                float f4 = ob9Var.b;
                if (b3()) {
                    i2 = 48;
                } else {
                    i2 = 0;
                }
                ob9Var.b = (int) (f4 - (pl.M(64 - i2) * this.c7));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - pl.M(10.0f)) - ob9Var.m;
            ob9Var.c = backgroundDrawableBottom;
            if (this.A7) {
                if (v2()) {
                    i5 = getCommentButtonHeight();
                } else {
                    if (this.T5.D == 29 && f2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i5 = pl.M(f);
                }
            }
            int i6 = backgroundDrawableBottom - i5;
            ob9Var.c = i6;
            if (this.f7 && (!this.I9 || !this.R1 || this.M1 != 3)) {
                ob9Var.c = i6 - pl.M(16.0f);
            }
            if (this.T5.D != 9 && !R2() && this.p3 != null && (((i = (e97Var = this.T5).D) != 2 && i != 17 && (!e97Var.O3() || !this.I9 || this.O1)) || ((this.M != null && this.L != null) || this.T5.D == 29))) {
                ob9Var.c -= pl.M(14.0f);
            }
            ob9Var.c += ob9Var.k;
        }
    }

    @Override
    public final boolean a() {
        z87 z87Var = this.L;
        if ((z87Var == null || !z87Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final void a0(boolean z) {
        e97 e97Var;
        boolean z2;
        e97 e97Var2;
        byte[] bArr;
        rd2 rd2Var = this.x2;
        if (rd2Var != null && rd2Var.k != null && (e97Var = this.T5) != null && e97Var.T3()) {
            TLRPC.MessageMedia n1 = e97.n1(this.T5);
            boolean z3 = false;
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) n1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            no8 no8Var = this.x2.k;
            if (z2) {
                kea B = kea.B(this.d6);
                if (this.T5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + e97Var2.E1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            dn0 dn0Var = no8Var.f;
            if (dn0Var.f != z3) {
                dn0Var.a(z3, z);
            }
        }
    }

    public final void a1(Canvas canvas, gd2 gd2Var, int i, boolean z) {
        gf6 gf6Var;
        gf6 gf6Var2;
        gf6 gf6Var3;
        if (!z) {
            if (gd2Var.n && (gf6Var3 = gd2Var.m) != null) {
                gf6Var3.a();
            }
        } else if (!gd2Var.n && (gf6Var = gd2Var.m) != null) {
            gf6Var.c = -1L;
            gf6Var.b = -1L;
        }
        gd2Var.n = z;
        float[] fArr = gd2Var.o;
        RectF rectF = gd2Var.d;
        if (!z && ((gf6Var2 = gd2Var.m) == null || !gf6Var2.d())) {
            gf6 gf6Var4 = gd2Var.m;
            if (gf6Var4 != null) {
                gf6Var4.b = -1L;
                return;
            }
            return;
        }
        gf6 gf6Var5 = gd2Var.m;
        if (gf6Var5 == null) {
            gf6Var5 = new gf6();
            gd2Var.m = gf6Var5;
            gf6Var5.D = true;
            gf6Var5.t = 3.5f;
            gf6Var5.u = 0.5f;
        }
        gf6Var5.g(lvb.p1(0.1f, i), lvb.p1(0.3f, i), lvb.p1(0.3f, i), lvb.p1(1.25f, i));
        Arrays.fill(fArr, pl.M(6.0f));
        RectF rectF2 = pl.P;
        rectF2.set(rectF.left - pl.M(6.0f), rectF.top - pl.M(4.0f), rectF.right + pl.M(6.0f), rectF.bottom + pl.M(4.0f));
        gd2Var.m.e(rectF2);
        gd2Var.m.i(fArr);
        gd2Var.m.x.setStrokeWidth(pl.M(1.0f));
        gd2Var.m.draw(canvas);
        invalidate();
    }

    public final int a2(int i) {
        return lvb.v0(i, this.gc);
    }

    public final float a3() {
        sd2 sd2Var = this.yb;
        boolean z = sd2Var.G1;
        boolean z2 = this.w1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return pl.T1(f2, f, sd2Var.L1);
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    public final void a4(e97 e97Var) {
        String str;
        CharSequence concat;
        int i;
        if (e97Var != null && e97Var.n5()) {
            int i2 = 0;
            if (!e97Var.l4()) {
                concat = null;
            } else {
                TLRPC.Message message = e97Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (e97Var.Y2 == null) {
                        e97Var.Y2 = new SpannableString("v");
                        no2 no2Var = new no2(2131231986, 0);
                        no2Var.r = -pl.M(3.0f);
                        no2Var.F = pl.M(13.0f);
                        SpannableString spannableString = e97Var.Y2;
                        spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(e97Var.Y2, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(e97Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = cq1.o(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (e97Var.Z2 == null) {
                        e97Var.Z2 = new SpannableString("p");
                        no2 no2Var2 = new no2(2131232573, 0);
                        no2Var2.r = pl.M(1.0f);
                        no2Var2.F = pl.M(13.0f);
                        SpannableString spannableString2 = e97Var.Z2;
                        spannableString2.setSpan(no2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(e97Var.Z2, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(lvb.C2.measureText((String) charSequence));
                    this.F3 = ceil;
                    this.A3 = new StaticLayout(TextUtils.ellipsize(charSequence, lvb.C2, ceil, TextUtils.TruncateAt.END), lvb.C2, this.F3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = lvb.D2;
                    if (getMeasuredWidth() > 0) {
                        i = getMeasuredWidth();
                    } else {
                        i = 9999;
                    }
                    StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.A3 = staticLayout;
                    if (staticLayout.getLineCount() > 0) {
                        i2 = (int) this.A3.getLineWidth(0);
                    }
                    this.F3 = i2;
                }
                invalidate();
            }
        }
    }

    @Override
    public final void b(boolean z, boolean z2) {
        this.Oa = z;
        if (z) {
            this.Pa = z2;
        } else {
            this.Pa = false;
        }
    }

    @Override
    public final void b0(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.b0(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final void b1(Canvas canvas, float f) {
        c97 c97Var;
        ob9 ob9Var;
        Paint paint;
        gd2 gd2Var;
        gd2 gd2Var2;
        if (v2() && this.T5 != null && f > 0.0f) {
            if (this.Gd == null) {
                this.Gd = new Paint(1);
            }
            float compactLeft = getCompactLeft();
            ArrayList arrayList = this.T5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                compactLeft = Math.max(compactLeft, this.o0 + this.T5.v2);
            }
            if (this.p3 != null) {
                compactLeft = Math.max(compactLeft, this.v3 + c97Var.c);
            }
            if (this.O1) {
                vl vlVar = this.U0;
                if (vlVar.R0) {
                    compactLeft = Math.max(compactLeft, vlVar.w());
                }
            }
            if (this.z9 && this.k9 != null) {
                compactLeft = Math.max(compactLeft, getCompactLeft() + this.u9);
            }
            if (this.zc && (gd2Var2 = this.xc) != null) {
                compactLeft = Math.max(compactLeft, gd2Var2.d.right);
            }
            if (this.Ac && (gd2Var = this.yc) != null) {
                compactLeft = Math.max(compactLeft, gd2Var.d.right);
            }
            if (!this.O.p) {
                compactLeft = Math.max(compactLeft, ob9Var.b + ob9Var.o);
            }
            if (this.T5.D != 0 && !this.O1) {
                compactLeft = Math.max(compactLeft, getBackgroundDrawableRight() - pl.M(10.0f));
            }
            if (this.P9 != null) {
                compactLeft = Math.max(compactLeft, this.S9 + this.Q9);
            }
            float M = pl.M(8.0f);
            RectF rectF = pl.P;
            rectF.set(M, pl.M(2.0f) + getPaddingTop(), Math.min(compactLeft + M, getMeasuredWidth() - M), getMeasuredHeight() - pl.M(2.0f));
            this.Gd.setColor(lvb.v0(lvb.ua, this.gc));
            this.Gd.setAlpha((int) (paint.getAlpha() * f));
            float M2 = pl.M(tla.T0);
            canvas.drawRoundRect(rectF, M2, M2, this.Gd);
        }
    }

    public final Drawable b2(String str) {
        Drawable drawable;
        hvb hvbVar = this.gc;
        if (hvbVar != null) {
            drawable = hvbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return lvb.P0(str);
    }

    public final boolean b3() {
        e97 e97Var;
        if (!v2()) {
            if (!this.i6 || this.l6 || ((this.K6 && !this.o6) || (e97Var = this.T5) == null || e97Var.P3() || !this.T5.l5())) {
                e97 e97Var2 = this.T5;
                if (e97Var2 == null || e97.B0(e97Var2.k) != 489000) {
                    e97 e97Var3 = this.T5;
                    if (e97Var3 != null) {
                        if (e97Var3.l2 || e97Var3.k.guestchat_via_from != null) {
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
        int i10 = -pl.M(i + 92);
        sd2 sd2Var = this.yb;
        boolean z = sd2Var.x0;
        ad2 ad2Var = this.G4;
        q5a q5aVar = this.H4;
        float f2 = 10.0f;
        if (z && ((b = this.M1) == 3 || b == 7)) {
            int i11 = this.e7;
            float f3 = i11;
            int i12 = (int) ((f3 - sd2Var.l0) + sd2Var.m0);
            int i13 = (int) ((f3 - sd2Var.h0) + sd2Var.i0);
            if (this.Ob && !this.L6) {
                i13 = (int) ((getVideoTranscriptionProgress() * pl.M(8.0f)) + i13);
                i12 += pl.M(8.0f);
            }
            if (sd2Var.l0 == 0.0f && sd2Var.m0 == 0.0f) {
                i12 = i13;
            }
            if (q5aVar != null) {
                if (sd2Var.o1) {
                    int M = (i13 + i10) - ((int) (pl.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f2 = 0.0f;
                    }
                    int M2 = M - pl.M(f2);
                    int M3 = pl.M(30.0f);
                    int i14 = i11 + i10;
                    if (!this.L4) {
                        i8 = -pl.M(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i15 = i14 + i8;
                    int i16 = i12 + i10;
                    if (this.L4) {
                        i9 = -pl.M(34.0f);
                    } else {
                        i9 = 0;
                    }
                    q5aVar.g(M2, M3, i15, i16 + i9);
                } else {
                    int M4 = (i13 + i10) - ((int) (pl.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f2 = 0.0f;
                    }
                    q5aVar.g(M4 - pl.M(f2), pl.M(30.0f), (i11 + i10) - ((int) (pl.M(34.0f) * getUseTranscribeButtonProgress())), (i12 + i10) - ((int) (pl.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (ad2Var != null) {
                int useTranscribeButtonProgress = i13 - ((int) (getUseTranscribeButtonProgress() * pl.M(34.0f)));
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
                ad2Var.h(useTranscribeButtonProgress - pl.M(i6 + i7), pl.M(30.0f));
                return;
            }
            return;
        }
        if (q5aVar != null) {
            boolean z2 = sd2Var.o1;
            int i17 = this.e7 + i10;
            if (z2) {
                int M5 = i17 - ((int) (pl.M(34.0f) * getUseTranscribeButtonProgress()));
                if (this.R1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int M6 = M5 - pl.M(f);
                int M7 = pl.M(30.0f);
                int i18 = this.e7 + i10;
                if (!this.L4) {
                    i4 = -pl.M(34.0f);
                } else {
                    i4 = 0;
                }
                int i19 = i18 + i4;
                if (!this.R1) {
                    f2 = 0.0f;
                }
                int M8 = i19 - pl.M(f2);
                int i20 = this.e7 + i10;
                if (this.L4) {
                    i5 = -pl.M(34.0f);
                } else {
                    i5 = 0;
                }
                q5aVar.g(M6, M7, M8, i20 + i5);
            } else {
                int M9 = i17 - ((int) (pl.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.R1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - pl.M(f2);
                q5aVar.g(M10, pl.M(30.0f), M10, M10);
            }
        }
        if (ad2Var != null) {
            int useTranscribeButtonProgress2 = this.e7 - ((int) (getUseTranscribeButtonProgress() * pl.M(34.0f)));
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
            ad2Var.h(useTranscribeButtonProgress2 - pl.M(i2 + i3), pl.M(30.0f));
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        fd2 fd2Var = this.ib;
        if (fd2Var != null) {
            fd2Var.U0(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0(MotionEvent motionEvent) {
        gd2 gd2Var;
        gd2 gd2Var2;
        gd2 gd2Var3;
        gd2 gd2Var4;
        fd2 fd2Var;
        int i;
        ld2 ld2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.zc && !this.Ac) {
            if (this.T7 != null && (fd2Var = this.ib) != null && fd2Var.c0()) {
                float x = motionEvent.getX();
                float P1 = P1(motionEvent);
                boolean Q5 = this.T5.Q5();
                int i2 = this.X7;
                if (Q5) {
                    i = Math.max(this.a8, this.c8) + i2;
                } else {
                    i = this.R6 + i2;
                }
                if (motionEvent.getAction() == 0) {
                    if (x >= this.X7 && x <= i) {
                        float f = this.Y7;
                        if (P1 >= f && P1 <= f + this.Z7) {
                            this.h8 = true;
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.l8 = x;
                            this.m8 = getY() + P1;
                            fg0 fg0Var = this.ab;
                            if (fg0Var != null) {
                                fg0Var.setHotspot(x, P1);
                                this.i8 = false;
                                this.j8 = true;
                                postDelayed(new vc2(this, (byte) 3), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            u51 u51Var = this.Va;
                            if (u51Var != null) {
                                u51Var.c(true);
                                this.Ya = x;
                                this.Za = P1;
                            }
                            u();
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1) {
                        if (this.h8) {
                            o();
                            this.h8 = false;
                            fg0 fg0Var2 = this.ab;
                            if (fg0Var2 != null) {
                                if (!this.i8) {
                                    fg0Var2.setState(new int[]{16842919, 16842910});
                                    post(new vc2(this, (byte) 4));
                                } else {
                                    fg0Var2.setState(new int[0]);
                                }
                                this.i8 = false;
                                this.j8 = false;
                                invalidate();
                            }
                            u51 u51Var2 = this.Va;
                            if (u51Var2 != null) {
                                u51Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.Na;
                            fd2 fd2Var2 = this.ib;
                            if (z) {
                                if (fd2Var2 != null) {
                                    TLRPC.Chat chat = this.Ka;
                                    if (chat != null) {
                                        fd2Var2.U1(this, chat, this.T5.k.fwd_from.channel_post, this.h1, this.i1, false);
                                        ld2Var = this;
                                    } else {
                                        ld2Var = this;
                                        TLRPC.User user = ld2Var.Ia;
                                        if (user != null) {
                                            fd2Var2.W(ld2Var, user, ld2Var.h1, ld2Var.i1);
                                        } else if (ld2Var.La != null) {
                                            fd2Var2.O0(ld2Var);
                                        }
                                    }
                                }
                            } else {
                                ld2Var = this;
                                if (fd2Var2 != null && (ld2Var.T5.C2() || ld2Var.T5.f4() || ld2Var.P7 || ((message = ld2Var.T5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    ld2Var.ib.H(ld2Var, ld2Var.T5.O1(), x, P1, false);
                                }
                            }
                        }
                    } else {
                        ld2Var = this;
                        if (motionEvent.getAction() == 3) {
                            ld2Var.h8 = false;
                            ld2Var.i8 = false;
                            fg0 fg0Var3 = ld2Var.ab;
                            if (fg0Var3 != null) {
                                fg0Var3.setState(new int[0]);
                            }
                            ld2Var.invalidate();
                            u51 u51Var3 = ld2Var.Va;
                            if (u51Var3 != null) {
                                u51Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= ld2Var.X7 && x <= i) {
                                float f2 = ld2Var.Y7;
                                if (P1 >= f2 && P1 <= f2 + ld2Var.Z7) {
                                    if (ld2Var.ab != null && ld2Var.j8) {
                                        if (Math.sqrt(Math.pow((ld2Var.getY() + P1) - ld2Var.m8, 2.0d) + Math.pow(x - ld2Var.l8, 2.0d)) > 0.75d) {
                                            ld2Var.j8 = false;
                                        }
                                    }
                                }
                            }
                            ld2Var.h8 = false;
                            ld2Var.i8 = false;
                            ld2Var.j8 = false;
                            fg0 fg0Var4 = ld2Var.ab;
                            if (fg0Var4 != null) {
                                fg0Var4.setState(new int[0]);
                            }
                            ld2Var.invalidate();
                            u51 u51Var4 = ld2Var.Va;
                            if (u51Var4 != null) {
                                u51Var4.c(false);
                            }
                        }
                    }
                    return ld2Var.h8;
                }
                ld2Var = this;
                return ld2Var.h8;
            }
        } else {
            float x2 = motionEvent.getX();
            float P12 = P1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.ib != null) {
                    if (this.zc && (gd2Var4 = this.xc) != null && F2(gd2Var4, x2, P12)) {
                        gd2Var2 = this.xc;
                    } else if (this.Ac && (gd2Var3 = this.yc) != null && F2(gd2Var3, x2, P12)) {
                        gd2Var2 = this.yc;
                    } else {
                        gd2Var2 = null;
                    }
                    if (gd2Var2 != null && (gd2Var2.a || this.ib.c0())) {
                        this.Cc = gd2Var2;
                        gd2Var2.e.c(true);
                        fg0 fg0Var5 = gd2Var2.k;
                        if (fg0Var5 != null) {
                            fg0Var5.setHotspot(x2, P12);
                            gd2Var2.k.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        u();
                        return true;
                    }
                }
            } else if (action == 1) {
                gd2 gd2Var5 = this.Cc;
                if (gd2Var5 != null) {
                    o();
                    g3();
                    playSoundEffect(0);
                    if (gd2Var5.a) {
                        TLRPC.Chat chat2 = this.Ka;
                        if (chat2 != null) {
                            this.ib.U1(this, chat2, this.T5.k.fwd_from.channel_post, this.h1, this.i1, false);
                            return true;
                        }
                        TLRPC.User user2 = this.Ia;
                        fd2 fd2Var3 = this.ib;
                        if (user2 != null) {
                            fd2Var3.W(this, user2, this.h1, this.i1);
                            return true;
                        }
                        fd2Var3.O0(this);
                        return true;
                    }
                    this.ib.H(this, this.T5.O1(), x2, P12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    g3();
                } else if (action == 2 && (gd2Var = this.Cc) != null && !F2(gd2Var, x2, P12)) {
                    o();
                    g3();
                }
                if (this.Cc != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c1(android.graphics.Canvas r46, boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.c1(android.graphics.Canvas, boolean):void");
    }

    public Paint c2(String str) {
        Paint paint;
        hvb hvbVar = this.gc;
        if (hvbVar != null) {
            paint = hvbVar.e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return lvb.T0(str);
    }

    public final oa6 c3() {
        oa6 oa6Var;
        ArrayList arrayList = this.z4;
        if (!arrayList.isEmpty()) {
            oa6Var = (oa6) arrayList.get(0);
            arrayList.remove(0);
        } else {
            oa6Var = new oa6(true);
        }
        oa6Var.reset();
        this.A4.add(oa6Var);
        return oa6Var;
    }

    public final void c4() {
        char c;
        int M;
        int extraTextX;
        int i;
        int M2;
        int i2;
        if (getDelegate() != null && getDelegate().n2() != null && getDelegate().n2().y(this.T5)) {
            ntb n2 = getDelegate().n2();
            int i3 = 0;
            if (n2.q0) {
                c = 2;
            } else if (n2.s0) {
                c = 3;
            } else if (n2.u0) {
                c = 4;
            } else if (f2()) {
                c = 1;
            } else {
                c = 0;
            }
            if (c == 2) {
                if (this.T1) {
                    i2 = this.p0 - pl.M(10.0f);
                } else {
                    boolean z = this.U1;
                    int i4 = this.p0;
                    if (z) {
                        M2 = pl.M(1.0f);
                    } else {
                        M2 = pl.M(1.0f);
                    }
                    i2 = M2 + i4;
                }
                getDelegate().n2().b0(pl.M(10.0f) + i2 + this.a2, this.Y1);
            } else if (c == 1) {
                T3();
                getDelegate().n2().b0((int) this.v3, (int) this.w3);
            } else if (c == 3) {
                z87 z87Var = this.L;
                if (z87Var != null && !z87Var.i) {
                    i = (int) this.v3;
                } else {
                    float f = 12.0f;
                    if (this.T5.P3()) {
                        i = getExtraTextX() + pl.M(12.0f) + this.Q6;
                        if (this.T5.D == 19) {
                            i -= Math.max(0, (pl.M(14.0f) + (Math.max(this.a8, this.c8) + i)) - pl.q.x);
                        }
                    } else {
                        boolean z2 = this.F6;
                        int i5 = this.Q6;
                        if (z2) {
                            M = pl.M(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.K) {
                                f = 18.0f;
                            }
                            M = pl.M(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = M + extraTextX;
                    }
                }
                int M3 = ((int) (i + this.yb.h0)) - pl.M(1.33f);
                int i6 = this.r0;
                T3();
                ntb n22 = getDelegate().n2();
                int M4 = pl.M(10.0f) + M3;
                nd2 nd2Var = this.s0;
                if (nd2Var != null) {
                    i3 = nd2Var.o;
                }
                n22.b0(M4 - i3, pl.M(22.0f) + i6);
            } else {
                getDelegate().n2().b0(this.o0, this.u0);
            }
        }
    }

    @Override
    public final void computeScroll() {
        super.computeScroll();
        nk1 nk1Var = this.w;
        if (nk1Var != null) {
            nk1Var.b();
        }
    }

    public final boolean d0(MotionEvent motionEvent) {
        e97 e97Var = this.T5;
        if (e97Var == null || e97Var.y2 == null || e97Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.i0 + this.u0;
        motionEvent.offsetLocation(-this.o0, -topicSeparatorTopPadding);
        vr9 vr9Var = this.T5.y2;
        fd2 fd2Var = this.ib;
        vr9Var.E = this;
        vr9Var.F = fd2Var;
        boolean L = vr9Var.L(motionEvent);
        motionEvent.offsetLocation(this.o0, topicSeparatorTopPadding);
        return L;
    }

    public final void d1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.d1(android.graphics.Canvas):void");
    }

    public final float d2(float f) {
        float f2;
        float f3;
        if (y2() && this.P9 != null) {
            return getCompactNameTimeY();
        }
        if (J3() && this.M1 != 7) {
            return ((getPhotoBottom() + this.w0) - pl.M(7.3f)) - this.P9.getHeight();
        }
        int i = this.h7;
        if (!this.G && !this.F) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - pl.M(f2)) - this.P9.getHeight()) + f;
        boolean z = this.Ob;
        sd2 sd2Var = this.yb;
        if (z && !v2()) {
            if (this.K) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.O.i(sd2Var.L1) + pl.M(f3));
        }
        z87 z87Var = this.L;
        if (z87Var != null) {
            y87 y87Var = z87Var.m;
            float f4 = M + y87Var.h;
            if (y87Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (sd2Var.j0 - sd2Var.k0) + M;
    }

    public final d87 d3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        d87 d87Var = (d87) b2(str);
        e97 e97Var = this.T5;
        if (e97Var != null && e97Var.P3() && R2()) {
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
            hvb hvbVar = this.gc;
            int i5 = k9d.c[0];
            if (hvbVar != null) {
                i2 = hvbVar.k(i5);
            } else {
                i2 = lvb.lm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (hvbVar != null) {
                    o = hvbVar.b();
                } else {
                    o = lvb.I.o();
                }
                int b = k9d.b(hvbVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int v = lvb.v(i3, b);
                if (r1 != 0) {
                    v = lvb.v(v, lvb.v0(lvb.Sc, hvbVar));
                }
                valueOf = Integer.valueOf(v);
            }
            if (valueOf != null) {
                d87[] d87VarArr = this.tc;
                if (d87VarArr == null) {
                    d87VarArr = new d87[4];
                    this.tc = d87VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (d87VarArr[i6] == null) {
                    d87VarArr[i6] = new d87(i, true, r1, this.gc);
                }
                d87 d87Var2 = this.tc[i6];
                d87Var2.w = valueOf;
                return d87Var2;
            }
        }
        return d87Var;
    }

    public final void d4(int i, int i2) {
        ArrayList arrayList;
        c97 c97Var = this.p3;
        sd2 sd2Var = this.yb;
        if (c97Var != null && (arrayList = c97Var.f) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                b97 b97Var = (b97) obj;
                ArrayList arrayList2 = b97Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((swa) obj2).j((i - b97Var.r(this.p3.f, sd2Var)) - this.v3, getWidth(), (i2 - b97Var.r(this.p3.f, sd2Var)) - this.w3);
                }
            }
        }
        StaticLayout staticLayout = this.U7;
        if (staticLayout != null) {
            float height = (-this.Y7) - staticLayout.getHeight();
            ArrayList arrayList3 = this.jc;
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                ((swa) obj3).j(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            ArrayList arrayList4 = getMessageObject().B2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                b97 b97Var2 = (b97) obj4;
                ArrayList arrayList5 = b97Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((swa) obj5).j((i - b97Var2.r(getMessageObject().B2, sd2Var)) - this.u0, getWidth(), (i2 - b97Var2.r(getMessageObject().B2, sd2Var)) - this.u0);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e97 e97Var;
        if (i == rt7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == rt7.n1) {
            setSpoilersSuppressed(true);
        } else if (i == rt7.G0) {
            TLRPC.User user = this.za;
            if (user != null && user.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.T5);
            }
        } else if (i == rt7.n4) {
            invalidate();
        } else if (i == rt7.Z2 && (e97Var = this.T5) != null) {
            TLRPC.MessageMedia messageMedia = e97Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                z3(e97Var, this.L, this.G, this.F, this.H, false);
            }
        }
    }

    @Override
    public final void e(RectF rectF) {
        RectF rectF2 = this.Cd;
        if (rectF2 != null) {
            rectF.set(rectF2);
        } else {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public final boolean e0(int i, MotionEvent motionEvent) {
        int i2;
        swa swaVar;
        int i3;
        int i4;
        c97 c97Var;
        c97 c97Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        z87 z87Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.T5.A2() && (z87Var = this.L) != null && !z87Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof ld2) {
                        ld2 ld2Var = (ld2) childAt;
                        z87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
                        w87 currentPosition = ld2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.L.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && ld2Var != this) {
                                motionEvent.offsetLocation(getLeft() - ld2Var.getLeft(), getTop() - ld2Var.getTop());
                                boolean e0 = ld2Var.e0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - ld2Var.getLeft()), -(getTop() - ld2Var.getTop()));
                                return e0;
                            }
                        }
                    }
                }
            }
            if (!this.S5) {
                int x = (int) motionEvent.getX();
                int P1 = (int) P1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                sd2 sd2Var = this.yb;
                if (actionMasked == 0) {
                    int i11 = this.o0;
                    if (x >= i11 && P1 >= (i7 = this.u0)) {
                        e97 e97Var = this.T5;
                        if (x <= i11 + e97Var.v2 && P1 <= e97Var.X5(sd2Var) + i7) {
                            ArrayList arrayList = this.T5.B2;
                            for (int i12 = 0; i12 < arrayList.size() && ((b97) arrayList.get(i12)).r(this.T5.B2, sd2Var) <= P1; i12++) {
                                b97 b97Var = (b97) arrayList.get(i12);
                                if (b97Var.n()) {
                                    i8 = (int) this.T5.x2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = b97Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    swa swaVar2 = (swa) obj;
                                    boolean z2 = z;
                                    if (swaVar2.getBounds().contains((x - this.o0) + i8, (int) ((P1 - this.u0) - b97Var.r(this.T5.B2, sd2Var)))) {
                                        this.R5 = swaVar2;
                                        return z2;
                                    }
                                    z = z2;
                                }
                            }
                        }
                    }
                    boolean z3 = z;
                    if (this.p3 != null) {
                        float f = x;
                        float f2 = this.v3;
                        if (f >= f2) {
                            float f3 = P1;
                            float f4 = this.w3;
                            if (f3 >= f4 && f <= f2 + c97Var.c && f3 <= f4 + c97Var.c(sd2Var)) {
                                ArrayList arrayList3 = this.p3.f;
                                for (int i14 = 0; i14 < arrayList3.size() && ((b97) arrayList3.get(i14)).r(this.p3.f, sd2Var) <= f3; i14++) {
                                    b97 b97Var2 = (b97) arrayList3.get(i14);
                                    if (b97Var2.n()) {
                                        i6 = (int) this.p3.e;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = b97Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        swa swaVar3 = (swa) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (swaVar3.getBounds().contains((int) ((f - this.v3) + i6), (int) ((f3 - this.w3) - b97Var2.r(this.p3.f, sd2Var)))) {
                                            this.R5 = swaVar3;
                                            return z3;
                                        }
                                        arrayList3 = arrayList5;
                                        f = f5;
                                    }
                                }
                            }
                        }
                    }
                    if (this.t3 != null) {
                        float f6 = x;
                        float f7 = this.x5;
                        if (f6 >= f7) {
                            float f8 = P1;
                            float f9 = this.y5;
                            if (f8 > f9 && f6 <= f7 + c97Var2.c && f8 <= f9 + c97Var2.c(sd2Var)) {
                                ArrayList arrayList6 = this.t3.f;
                                for (int i16 = 0; i16 < arrayList6.size() && ((b97) arrayList6.get(i16)).r(this.t3.f, sd2Var) <= f8; i16++) {
                                    b97 b97Var3 = (b97) arrayList6.get(i16);
                                    if (b97Var3.n()) {
                                        i5 = (int) this.t3.e;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = b97Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        swa swaVar4 = (swa) obj3;
                                        if (swaVar4.getBounds().contains((int) ((f6 - this.x5) + i5), (int) ((f8 - this.y5) - b97Var3.r(this.t3.f, sd2Var)))) {
                                            this.R5 = swaVar4;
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
                } else if (actionMasked == 1 && this.R5 != null) {
                    playSoundEffect(0);
                    this.lc.rewind();
                    c97 c97Var3 = this.t3;
                    if (c97Var3 != null) {
                        ArrayList arrayList8 = c97Var3.f;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            b97 b97Var4 = (b97) obj4;
                            ArrayList arrayList9 = b97Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((swa) obj5).getBounds();
                                this.lc.addRect(bounds.left, b97Var4.r(this.t3.f, sd2Var) + bounds.top, bounds.right, b97Var4.r(this.t3.f, sd2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    c97 c97Var4 = this.p3;
                    if (c97Var4 != null) {
                        ArrayList arrayList10 = c97Var4.f;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            b97 b97Var5 = (b97) obj6;
                            ArrayList arrayList11 = b97Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((swa) obj7).getBounds();
                                this.lc.addRect(bounds2.left, b97Var5.r(this.p3.f, sd2Var) + bounds2.top, bounds2.right, b97Var5.r(this.p3.f, sd2Var) + bounds2.bottom, Path.Direction.CW);
                            }
                        }
                    } else {
                        ArrayList arrayList12 = this.T5.B2;
                        if (arrayList12 != null) {
                            int size8 = arrayList12.size();
                            int i22 = 0;
                            while (i22 < size8) {
                                Object obj8 = arrayList12.get(i22);
                                i22++;
                                b97 b97Var6 = (b97) obj8;
                                ArrayList arrayList13 = b97Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((swa) obj9).getBounds();
                                    this.lc.addRect(bounds3.left, b97Var6.r(this.T5.B2, sd2Var) + bounds3.top, bounds3.right, b97Var6.r(this.T5.B2, sd2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.lc;
                    RectF rectF = this.f4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.S5 = true;
                    this.R5.q = new vc2(this, (byte) 9);
                    c97 c97Var5 = this.t3;
                    if (c97Var5 != null) {
                        ArrayList arrayList14 = c97Var5.f;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            b97 b97Var7 = (b97) obj10;
                            if (b97Var7.n()) {
                                i4 = (int) this.t3.e;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = b97Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((swa) obj11).k((x - this.x5) + i4, (P1 - b97Var7.r(this.t3.f, sd2Var)) - this.y5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    c97 c97Var6 = this.p3;
                    if (c97Var6 != null) {
                        ArrayList arrayList16 = c97Var6.f;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            b97 b97Var8 = (b97) obj12;
                            if (b97Var8.n()) {
                                i3 = (int) this.p3.e;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = b97Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((swa) obj13).k((x - this.v3) + i3, (P1 - b97Var8.r(this.p3.f, sd2Var)) - this.w3, sqrt, false);
                                x = x;
                            }
                        }
                    } else {
                        ArrayList arrayList18 = this.T5.B2;
                        if (arrayList18 != null) {
                            int size14 = arrayList18.size();
                            int i28 = 0;
                            while (i28 < size14) {
                                Object obj14 = arrayList18.get(i28);
                                i28++;
                                b97 b97Var9 = (b97) obj14;
                                if (b97Var9.n()) {
                                    i2 = (int) this.T5.x2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = b97Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((swa) obj15).k((x - this.o0) + i2, (P1 - b97Var9.r(this.T5.B2, sd2Var)) - this.u0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof td9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof ld2) {
                                ld2 ld2Var2 = (ld2) childAt2;
                                ArrayList arrayList20 = ld2Var2.jc;
                                if (ld2Var2.getMessageObject() != null && ld2Var2.getMessageObject().O1() == getMessageObject().f1() && !arrayList20.isEmpty()) {
                                    ((swa) arrayList20.get(0)).q = new xb2(this, ld2Var2, (byte) 6);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((swa) obj16).k(swaVar.getBounds().centerX(), swaVar.getBounds().centerY(), sqrt, false);
                                    }
                                }
                            }
                        }
                    }
                    this.R5 = null;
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
        if (!this.T5.r4() && !this.T5.G4() && !this.R1 && !this.T1 && !this.U1) {
            return;
        }
        G1().a(canvas, f);
    }

    public final int e2(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.T4;
            if (i2 < arrayList.size()) {
                TLRPC.TodoItem todoItem = ((kd2) arrayList.get(i2)).t;
                if (todoItem != null && todoItem.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void e3(e97 e97Var) {
        final int i = this.d6;
        xb2 xb2Var = new xb2(this, e97Var, (byte) 4);
        wq3 wq3Var = il8.a;
        TLRPC.Document F0 = e97Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (!kh7.s1(i).n4.G0.f && il8.b.get(Long.valueOf(j)) == null && !il8.c.containsKey(Long.valueOf(j))) {
                HashMap hashMap = il8.d;
                ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j));
                if (arrayList != null) {
                    arrayList.add(xb2Var);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(xb2Var);
                hashMap.put(Long.valueOf(j), arrayList2);
                final TLRPC.Message message = e97Var.k;
                final String language = ag6.D0().y.getLanguage();
                final float f = pl.p;
                wq3 wq3Var2 = il8.a;
                if (wq3Var2 == null) {
                    wq3Var2 = new wq3("pkpass", true);
                    il8.a = wq3Var2;
                }
                wq3Var2.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl8.run():void");
                    }
                });
            }
        }
    }

    public void e4() {
        int i;
        e97 e97Var = this.T5;
        if (e97Var == null) {
            return;
        }
        float f = this.zd + this.Ad;
        if (!e97Var.P3() || this.T5.D2) {
            f += this.r1;
        }
        if (v2()) {
            f += getCompactSideMenuShift();
        } else if (this.a7 && !this.T5.P3() && this.M != null) {
            if (b3()) {
                i = 48;
            } else {
                i = 0;
            }
            f += pl.M(71 - i) * this.c7;
        }
        setTranslationX(f);
    }

    @Override
    public final void f(Canvas canvas, float f) {
        if (this.Cd == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.Dd.rewind();
        this.Dd.addRoundRect(this.Cd, pl.M(8.0f), pl.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.Dd);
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
        e97 e97Var = this.T5;
        if (e97Var != null) {
            TLRPC.MessageMedia o1 = e97.o1(e97Var.k);
            if ((o1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) o1).game_outcome != null && !this.R) {
                Drawable t = this.U0.t();
                if (t instanceof t89) {
                    t89 t89Var = (t89) t;
                    if ((t89Var.n0 != null || t89Var.Z0) && !this.R && (b = t89Var.K) != 1 && b == 2) {
                        if (!t89Var.Y0) {
                            float p = t89Var.p();
                            if (t89Var.V0 != null) {
                                p = t89Var.b0 / t89Var.b1;
                            }
                            if (p <= 0.95f) {
                                return;
                            }
                        }
                        this.R = true;
                        fd2 fd2Var = this.ib;
                        if (fd2Var != null) {
                            fd2Var.m1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void f1(float r45, float r46, android.graphics.Canvas r47, java.util.ArrayList r48, float r49, boolean r50, float r51, boolean r52, boolean r53, boolean r54, boolean r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.f1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final boolean f2() {
        if (this.p3 != null) {
            return true;
        }
        return false;
    }

    public final void f3() {
        e97 e97Var = this.T5;
        if (e97Var != null && e97Var.B2 != null) {
            for (int i = 0; i < this.T5.B2.size(); i++) {
                b97 b97Var = (b97) this.T5.B2.get(i);
                fg0 fg0Var = b97Var.T;
                if (fg0Var != null) {
                    fg0Var.setCallback(this);
                    b97Var.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.p3 != null) {
            for (int i2 = 0; i2 < this.p3.f.size(); i2++) {
                b97 b97Var2 = (b97) this.p3.f.get(i2);
                fg0 fg0Var2 = b97Var2.T;
                if (fg0Var2 != null) {
                    fg0Var2.setCallback(this);
                    b97Var2.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (v2()) {
            invalidate();
        }
    }

    public final void f4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.f4():void");
    }

    @Override
    public final void g(float f) {
        e97 e97Var = this.T5;
        if (e97Var == null) {
            return;
        }
        e97Var.b0 = f;
        MediaController.z().k0(this.T5, f);
        X3();
    }

    public final boolean g0(MotionEvent motionEvent) {
        if (!this.v8 || this.z8 == null || this.Xa == null || this.ib == null) {
            return false;
        }
        float x = motionEvent.getX();
        float P1 = P1(motionEvent);
        int action = motionEvent.getAction();
        RectF rectF = this.db;
        if (action == 0) {
            if (rectF.contains(x, P1)) {
                this.Xa.c(true);
                fg0 fg0Var = this.y8;
                if (fg0Var != null) {
                    fg0Var.setHotspot(x, P1);
                    this.y8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.Xa.i && !rectF.contains(x, P1)) {
                this.Xa.c(false);
                fg0 fg0Var2 = this.y8;
                if (fg0Var2 != null) {
                    fg0Var2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.Xa.i) {
                this.ib.G(this);
            }
            this.Xa.c(false);
            fg0 fg0Var3 = this.y8;
            if (fg0Var3 != null) {
                fg0Var3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.Xa.c(false);
            fg0 fg0Var4 = this.y8;
            if (fg0Var4 != null) {
                fg0Var4.setState(new int[0]);
            }
        }
        return this.Xa.i;
    }

    public final void g1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        e97 e97Var = this.T5;
        if (e97Var != null && !e97Var.r4()) {
            float f3 = this.u0;
            sd2 sd2Var = this.yb;
            if (sd2Var.m2) {
                float f4 = sd2Var.o2;
                float f5 = sd2Var.L1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (sd2Var.L1 != 1.0f && sd2Var.H0) {
                canvas.save();
                d87 d87Var = this.O6;
                if (d87Var != null) {
                    Rect bounds = d87Var.getBounds();
                    if (this.T5.P3() && !this.F6 && !this.G) {
                        canvas.clipRect(pl.M(4.0f) + bounds.left, pl.M(4.0f) + bounds.top, bounds.right - pl.M(10.0f), bounds.bottom - pl.M(4.0f));
                    } else {
                        canvas.clipRect(pl.M(4.0f) + bounds.left, pl.M(4.0f) + bounds.top, bounds.right - pl.M(4.0f), bounds.bottom - pl.M(4.0f));
                    }
                }
                hn7 hn7Var = this.Qc;
                if (hn7Var != null && hn7Var.h) {
                    e97 e97Var2 = this.T5;
                    f1(this.o0, f, canvas, e97Var2.B2, e97Var2.x2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    f1(this.o0, f, canvas, sd2Var.I0, sd2Var.O0, false, 1.0f - sd2Var.L1, true, false, false, false);
                    e97 e97Var3 = this.T5;
                    f1(this.o0, f, canvas, e97Var3.B2, e97Var3.x2, true, sd2Var.L1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = sd2Var.E1;
            if (z && this.O6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.v1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float A = tg4.A(1.0f, sd2Var.L1, this.T5.X5(sd2Var) * i2, f3);
                    float f6 = sd2Var.o2;
                    if (this.v1) {
                        i3 = 1;
                    }
                    f2 = A;
                    f = f6 - ((this.T5.X5(sd2Var) * i3) * sd2Var.L1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = pl.P;
                rectF.set(this.O6.getBounds());
                if (this.T5.P3() && !this.F6 && !this.G) {
                    rectF.left += pl.M(4.0f);
                    M = rectF.right - pl.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += pl.M(4.0f);
                    M = rectF.right - pl.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = sd2Var.o2;
                canvas.clipRect(f7, f8, M, this.T5.X5(sd2Var) + f8 + pl.M(4.0f));
                e97 e97Var4 = this.T5;
                f1(this.o0, f, canvas, e97Var4.B2, e97Var4.x2, false, 1.0f - sd2Var.L1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.O6.getBounds());
                if (this.T5.P3() && !this.F6 && !this.G) {
                    rectF.left += pl.M(4.0f);
                    M2 = rectF.right - pl.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += pl.M(4.0f);
                    M2 = rectF.right - pl.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.u0, M2, pl.M(4.0f) + this.T5.X5(sd2Var) + i);
                e97 e97Var5 = this.T5;
                f1(this.o0, f2, canvas, e97Var5.B2, e97Var5.x2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            e97 e97Var6 = this.T5;
            f1(this.o0, f, canvas, e97Var6.B2, e97Var6.x2, true, 1.0f, true, false, false, false);
        }
    }

    public final boolean g2() {
        if (v2()) {
            e97 e97Var = this.T5;
            if (e97Var.D != 27 && !e97Var.r4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g3() {
        gd2 gd2Var = this.Cc;
        if (gd2Var != null) {
            fg0 fg0Var = gd2Var.k;
            if (fg0Var != null) {
                fg0Var.setState(StateSet.NOTHING);
            }
            this.Cc.e.c(false);
            this.Cc = null;
            invalidate();
        }
    }

    public final ct9 g4() {
        if (this.T5 != null && R2()) {
            return (ct9) this.T5.y2.g.get(0);
        }
        return null;
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return new sc2(this);
    }

    public int getAdditionalPaddingHeight() {
        return this.Vc;
    }

    public CharSequence getAdminAccessibilityText() {
        StaticLayout staticLayout = this.p9;
        if (staticLayout == null || TextUtils.isEmpty(staticLayout.getText())) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.p9.getText());
        jn0[] jn0VarArr = (jn0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), jn0.class);
        for (int length = jn0VarArr.length - 1; length >= 0; length--) {
            int spanStart = spannableStringBuilder.getSpanStart(jn0VarArr[length]);
            int spanEnd = spannableStringBuilder.getSpanEnd(jn0VarArr[length]);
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
        if (this.wb) {
            return this.xb;
        }
        return super.getAlpha();
    }

    public defpackage.pm[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.getAnimatedEmojiSpans():pm[]");
    }

    public float getAnimationOffsetX() {
        return this.Ad;
    }

    public ImageReceiver getAvatarImage() {
        if (this.J6) {
            return this.D7;
        }
        return null;
    }

    public v77 getBackgroundDrawable() {
        return this.jb;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        w87 w87Var = this.M;
        int i2 = 0;
        if (w87Var != null) {
            int i3 = 4;
            if ((w87Var.l & 4) == 0) {
                i = pl.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.M.l & 8) == 0) {
                e97 e97Var = this.T5;
                if (e97Var != null && e97Var.P3()) {
                    i3 = 3;
                }
                i += pl.M(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.K;
        if (!z || !this.J) {
            if (z) {
                i2 = pl.M(1.0f);
            } else {
                i2 = pl.M(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.h7) - i2) + i;
        if (!this.F6) {
            if (this.J) {
                backgroundDrawableTop += pl.M(1.0f);
            }
            if (this.K) {
                return pl.M(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        e97 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.P3()) {
            boolean z = this.Ob;
            int i3 = this.g7 - this.e7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * pl.M(9.0f)));
            }
            if (this.F6) {
                i2 = pl.M(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.Ob) {
            if (!O2()) {
                if ((this.i6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || e97.B0(messageObject.k) == 489000)) && this.J6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = pl.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * pl.M(6.0f)));
        } else {
            if (!O2()) {
                if ((this.i6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || e97.B0(messageObject.k) == 489000)) && this.J6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int M = pl.M(f2);
            if (!this.F6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + pl.M(f) + M;
        }
        z87 z87Var = this.L;
        if (z87Var != null && !z87Var.i && (i = this.M.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.Ob) {
            if (this.K) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * pl.M(6.0f)));
            }
        } else if (!this.F6 && this.K) {
            return pl.M(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int M;
        int i;
        int backgroundDrawableLeft;
        e97 e97Var;
        e97 e97Var2;
        int i2 = this.e7;
        if (this.Ob) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * pl.M(3.0f)));
            if (this.K && (e97Var2 = this.T5) != null && e97Var2.P3()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * pl.M(6.0f)));
            }
            if (this.K && ((e97Var = this.T5) == null || !e97Var.P3())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * pl.M(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.F6) {
                M = 0;
            } else {
                M = pl.M(3.0f);
            }
            i = i2 - M;
            if (!this.F6 && this.K) {
                i -= pl.M(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        w87 w87Var = this.M;
        int i2 = 0;
        if (w87Var != null && (w87Var.l & 4) == 0) {
            i = 0 - pl.M(3.0f);
        } else {
            i = 0;
        }
        if (!this.J) {
            i2 = pl.M(1.0f);
        }
        int i3 = i + i2;
        if (!this.F6 && this.J) {
            return i3 - pl.M(1.0f);
        }
        return i3;
    }

    public int getBackgroundHeight() {
        return this.sb;
    }

    public ImageReceiver getBlurredPhotoImage() {
        return this.V0;
    }

    public int getBottomActionPadding() {
        sd2 sd2Var = this.yb;
        if (sd2Var.C1) {
            return pl.W1(sd2Var.L1, sd2Var.B1, this.e0);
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
        e97 e97Var = this.T5;
        if (e97Var != null && e97Var.P3()) {
            z = true;
        } else {
            z = false;
        }
        if (b3()) {
            if (this.M != null) {
                f2 = 73.0f;
            } else {
                e97 e97Var2 = this.T5;
                if (e97Var2 != null && e97Var2.j2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = pl.M(f2);
        } else {
            i = 0;
        }
        if (z && (V(this.T5) || this.L4)) {
            i2 = pl.M(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.L5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            e97 e97Var3 = this.T5;
            if (e97Var3 != null && e97Var3.P3()) {
                M = (getMeasuredWidth() - widthForButtons) - pl.M(10.0f);
            } else {
                int i4 = this.Q6;
                if (!this.F6 && !this.K) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i4 + pl.M(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((up0) arrayList.get(i6)).c * widthForButtons)) + M);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.T != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.T.j()) - pl.M(18.0f))) / 2);
        }
        if (this.f0 != null) {
            backgroundDrawableLeft = Math.min(this.d7 - ((int) getCompactSideMenuShift()), backgroundDrawableLeft);
        }
        return Math.max(0, backgroundDrawableLeft);
    }

    @Override
    public int getBoundsRight() {
        int i;
        float f;
        int M;
        e97 e97Var = this.T5;
        if (e97Var != null && !e97Var.P3() && (V(this.T5) || this.L4)) {
            i = pl.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.L5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            e97 e97Var2 = this.T5;
            if (e97Var2 != null && e97Var2.P3()) {
                M = (getMeasuredWidth() - getWidthForButtons()) - pl.M(10.0f);
            } else {
                int i2 = this.Q6;
                if (!this.F6 && !this.K) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i2 + pl.M(f);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                up0 up0Var = (up0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (up0Var.c * f2)) + M + ((int) (up0Var.e * f2)));
            }
            backgroundDrawableRight = Math.max(backgroundDrawableRight, i3);
        }
        if (this.T != null) {
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.T.j() + getParentWidth()) + pl.M(18.0f))) / 2);
        }
        if (this.f0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public c97 getCaptionLayout() {
        return this.p3;
    }

    public float getCaptionX() {
        sd2 sd2Var = this.yb;
        if (sd2Var.x0) {
            if (sd2Var.D0) {
                this.v3 += sd2Var.h0;
            } else if (sd2Var.t0) {
                float f = this.v3;
                float f2 = sd2Var.L1;
                this.v3 = tg4.A(1.0f, f2, sd2Var.r0, f * f2);
            } else if (!e97.R4(this.T5.k) || !TextUtils.isEmpty(this.T5.z)) {
                this.v3 += sd2Var.h0;
            }
        }
        return this.v3;
    }

    public float getCaptionY() {
        float f = this.w3;
        sd2 sd2Var = this.yb;
        if (sd2Var.x0) {
            if (sd2Var.D0) {
                return f - getTranslationY();
            }
            if (sd2Var.t0) {
                float f2 = sd2Var.L1;
                return tg4.A(1.0f, f2, sd2Var.s0, f * f2);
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
        int i = this.g7;
        if (tla.T0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - pl.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean Q5 = this.T5.Q5();
        float f = this.O9;
        if (Q5) {
            intrinsicHeight = b2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = lvb.F3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (pl.Q1()) {
            parentWidth = pl.Q0();
        } else {
            parentWidth = getParentWidth();
        }
        return (parentWidth - pl.M(32.0f)) - getCompactSideMenuWidth();
    }

    public int getCompactLeft() {
        return pl.M(16.0f);
    }

    public int getCompactRight() {
        return (getMeasuredWidth() - pl.M(16.0f)) - getCompactSideMenuWidth();
    }

    public int getCurrentBackgroundLeft() {
        d87 d87Var = this.O6;
        if (d87Var == null) {
            return 0;
        }
        int i = d87Var.getBounds().left;
        if (!this.T5.P3() && this.yb.A0 != 1.0f) {
            boolean z = this.Ob;
            if ((z || !this.F6) && !this.K) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * pl.M(6.0f)));
                }
                return i - pl.M(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        d87 d87Var = this.O6;
        if (d87Var == null) {
            return getWidth();
        }
        int i = d87Var.getBounds().right;
        if (this.T5.P3() && this.yb.A0 != 1.0f && (((z = this.Ob) || !this.F6) && !this.K)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * pl.M(6.0f)) + i);
            }
            return pl.M(6.0f) + i;
        }
        return i;
    }

    public TLRPC.Chat getCurrentChat() {
        return this.Aa;
    }

    public z87 getCurrentMessagesGroup() {
        return this.L;
    }

    public w87 getCurrentPosition() {
        return this.M;
    }

    public TLRPC.User getCurrentUser() {
        return this.za;
    }

    public fd2 getDelegate() {
        return this.ib;
    }

    @Override
    public float getDeltaBottom() {
        return this.yb.j0;
    }

    public float getDeltaLeft() {
        return this.yb.h0;
    }

    public float getDeltaRight() {
        return this.yb.i0;
    }

    public float getDeltaTop() {
        return this.yb.k0;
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
        sd2 sd2Var = this.yb;
        if (z) {
            Typeface typeface = pl.a;
            M2 = this.p0 - pl.M(10.0f);
        } else {
            if (this.U1) {
                Typeface typeface2 = pl.a;
                i = this.p0;
                M3 = pl.M(1.0f);
            } else if (this.T5.r4()) {
                Typeface typeface3 = pl.a;
                i = this.p0;
                M3 = pl.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.T5.P3()) {
                    f = getExtraTextX() + pl.M(12.0f) + this.Q6;
                    if (this.T5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.a8, this.c8) + f) + pl.M(14.0f)) - pl.q.x);
                    }
                } else {
                    boolean z2 = this.F6;
                    int i3 = this.Q6;
                    if (z2) {
                        M = pl.M(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.K) {
                            f3 = 18.0f;
                        }
                        M = pl.M(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + M;
                }
                M2 = (f + sd2Var.h0) - pl.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (sd2Var != null) {
            f2 = sd2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.T5.P3() && !this.F6 && !this.K) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int M4 = (int) (((f4 - pl.M(10 + i2)) - getExtraTextX()) - M2);
        float M5 = M2 + pl.M(10.0f);
        if (Math.abs(this.c2) > 1) {
            i4 = ((M4 - pl.M(20.0f)) - this.b2) - this.c2;
        }
        return M5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.Y1;
        sd2 sd2Var = this.yb;
        if (!sd2Var.s2) {
            f = (-sd2Var.k0) + sd2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.p2;
    }

    public TLRPC.TL_availableEffect getEffect() {
        e97 e97Var;
        w87 w87Var = this.M;
        if ((w87Var == null || w87Var.h) && (e97Var = this.T5) != null) {
            return e97Var.N0();
        }
        return null;
    }

    public c97 getExplanationLayout() {
        return this.t3;
    }

    public float getExplanationX() {
        return this.x5;
    }

    public float getExplanationY() {
        return this.y5;
    }

    public int getExtraInsetHeight() {
        int i;
        int i2 = this.z3;
        boolean h2 = h2();
        ob9 ob9Var = this.O;
        if (h2) {
            if (ob9Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += pl.M(i + 2) + this.s0.r;
        }
        if (this.A7) {
            i2 += getCommentButtonHeight();
        }
        if (!ob9Var.p) {
            this.T5.getClass();
            return i2 + ob9Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = tla.T0;
        if (i >= 15) {
            return pl.M(2.0f);
        }
        if (i >= 11) {
            return pl.M(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!v2()) {
            if (!this.T5.P3() && ((!this.F6 || this.p3 != null) && (i = tla.T0) > 11)) {
                return pl.M((i - 11) / 1.5f);
            }
            if (!this.T5.P3() && this.Pb && this.J6 && this.T5.D == 5) {
                return (int) ((pl.d3(this.a7, w2()) - pl.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        nd2 nd2Var = this.s0;
        if (nd2Var != null) {
            return nd2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        e97 e97Var = this.T5;
        if (e97Var != null) {
            int i = e97Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.h4;
                if (photoSize != null) {
                    return ze4.s(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.M1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return ze4.s(null, this.N1);
                }
                TLRPC.PhotoSize photoSize2 = this.h4;
                if (photoSize2 != null) {
                    return ze4.s(null, photoSize2);
                }
            } else if (!e97Var.E0) {
                if (e97Var.y0 && !TextUtils.isEmpty(e97Var.k.attachPath)) {
                    return this.T5.k.attachPath;
                }
                if (!this.T5.n4() || (b = this.M1) == 3 || b == 5) {
                    return this.T5.T0();
                }
            }
        }
        return null;
    }

    public int getForwardNameCenterX() {
        TLRPC.User user = this.za;
        if (user != null && user.id == 0) {
            return (int) this.D7.r();
        }
        return (int) (this.J9 + this.J1);
    }

    public float getHighlightAlpha() {
        return R1(false);
    }

    public int getIconForCurrentState() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.getIconForCurrentState():int");
    }

    public float getLastTouchX() {
        return this.h1;
    }

    public float getLastTouchY() {
        return this.i1;
    }

    public int getLayoutHeight() {
        return this.h7;
    }

    public int getMaxNameWidth() {
        int min;
        int M;
        int i;
        int M2;
        e97 e97Var;
        e97 e97Var2;
        int i2;
        int i3;
        float f;
        int M3;
        int parentWidth;
        w87 w87Var;
        if (v2() && this.L == null) {
            return getCompactContentWidth();
        }
        byte b = this.M1;
        if (b != 6 && b != 8 && (i2 = (e97Var2 = this.T5).D) != 5) {
            z87 z87Var = this.L;
            int i4 = 0;
            if (z87Var != null && !z87Var.i) {
                if (pl.Q1()) {
                    parentWidth = pl.Q0();
                } else {
                    parentWidth = getParentWidth();
                }
                i3 = 0;
                for (int i5 = 0; i5 < this.L.e.size(); i5++) {
                    if (((w87) this.L.e.get(i5)).c != 0) {
                        break;
                    }
                    i3 = (int) (Math.ceil(((w87Var.e + w87Var.j) / 1000.0f) * parentWidth) + i3);
                }
                if (this.a7) {
                    i4 = 71;
                } else if (b3()) {
                    i4 = 48;
                }
                M3 = pl.M(i4 + 31);
            } else if (i2 == 19) {
                int i6 = e97Var2.v2;
                int M4 = pl.q.x - pl.M(52.0f);
                if (this.J6) {
                    i4 = pl.M(48.0f);
                }
                return Math.max(i6, (int) ((M4 - i4) * 0.5f));
            } else {
                i3 = this.e7;
                if (e97Var2.n2 && e97Var2.P3() && V(this.T5)) {
                    i3 -= pl.M(25.0f);
                }
                if (this.F6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                M3 = pl.M(f);
            }
            return i3 - M3;
        }
        float f2 = 0.0f;
        if (pl.Q1()) {
            min = pl.Q0();
            if (this.a7) {
                f2 = 71.0f;
            } else if (b3()) {
                f2 = 42.0f;
            }
            M = pl.M(f2);
        } else {
            min = Math.min(getParentWidth(), pl.q.y);
            if (this.a7) {
                f2 = 71.0f;
            } else if (b3()) {
                f2 = 42.0f;
            }
            M = pl.M(f2);
        }
        int i7 = min - M;
        e97 e97Var3 = this.T5;
        if (e97Var3 != null && e97Var3.n2 && e97Var3.P3() && V(this.T5)) {
            i7 -= pl.M(25.0f);
        }
        if (this.Pb && ((e97Var = this.T5) == null || !e97Var.T4())) {
            i = i7 - (this.e7 - (pl.d3(this.a7, w2()) - pl.u));
            M2 = pl.M(57.0f);
        } else if (this.a7 && (this.T5.D == 5 || this.M1 == 6)) {
            return this.e7 - pl.M(57.0f);
        } else {
            i = i7 - this.e7;
            M2 = pl.M(57.0f);
        }
        return i - M2;
    }

    public int getMediaOffsetY() {
        sd2 sd2Var = this.yb;
        if (sd2Var.a2) {
            return pl.W1(sd2Var.L1, sd2Var.Z1, this.X1);
        }
        return this.X1;
    }

    @Override
    public e97 getMessageObject() {
        e97 e97Var = this.U5;
        if (e97Var != null) {
            return e97Var;
        }
        return this.T5;
    }

    public int getMiniIconForCurrentState() {
        int i = this.a4;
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
        float f = this.w9 + this.v9;
        int i2 = this.U6;
        if (i2 > 0) {
            i = i2 - pl.M(32.0f);
        } else {
            i = this.l9;
        }
        return (int) (f + i + pl.M(2.0f) + (pl.M(20.0f) / 2));
    }

    public int getNameStatusY() {
        int height;
        float f = this.x9;
        StaticLayout staticLayout = this.k9;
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
        return this.c6;
    }

    public float getPaddingTopAnimated() {
        return getTopicSeparatorTopPadding() + this.W + this.i0;
    }

    public int getParentWidth() {
        int i;
        e97 e97Var = this.T5;
        if (e97Var == null) {
            e97Var = this.U5;
        }
        if (e97Var != null && e97Var.t1 && (i = this.L0) > 0) {
            return i;
        }
        return pl.q.x;
    }

    public float getPhotoBottom() {
        if (h4()) {
            float f = this.sc;
            if (f > 0.0f) {
                return f;
            }
            return this.h7 - pl.M(5.0f);
        }
        jh5 jh5Var = this.a6;
        if (jh5Var != null) {
            return jh5Var.e + jh5Var.h;
        }
        return this.U0.x();
    }

    public ImageReceiver getPhotoImage() {
        return this.U0;
    }

    public ArrayList<kd2> getPollButtons() {
        return this.T4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().P3()) {
            return (pl.M(3.0f) + this.g7) - this.e7;
        }
        if (this.b7) {
            return pl.M(82.0f);
        }
        if (b3()) {
            return pl.M(59.0f);
        }
        return pl.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.e7) - pl.M(15.0f);
    }

    public e97 getPrimaryMessageObject() {
        e97 e97Var;
        e97 e97Var2 = this.T5;
        if (e97Var2 != null && this.L != null && e97Var2.A2()) {
            e97Var = this.L.c();
        } else {
            e97Var = null;
        }
        if (e97Var != null) {
            return e97Var;
        }
        return this.T5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.Q0;
    }

    public ob9 getReactionsLayout() {
        return this.O;
    }

    public int getRepliesCount() {
        z87 z87Var = this.L;
        if (z87Var != null && !z87Var.d.isEmpty()) {
            return ((e97) this.L.d.get(0)).N1();
        }
        return this.T5.N1();
    }

    public hvb getResourcesProvider() {
        return this.gc;
    }

    public RectF getScrimBlockBounds() {
        return this.Cd;
    }

    public q5a getSeekBarWaveform() {
        return this.H4;
    }

    public float getSideButtonStartX() {
        return this.g9;
    }

    public float getSideButtonStartY() {
        return this.h9;
    }

    @Override
    public float getSlidingOffsetX() {
        return this.zd;
    }

    public long getStarsPrice() {
        TLRPC.Message message;
        long j;
        TLRPC.Message message2;
        z87 z87Var = this.L;
        if (z87Var != null) {
            ArrayList arrayList = z87Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e97 e97Var = (e97) obj;
                if (e97Var != null && (message2 = e97Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        e97 e97Var2 = this.T5;
        if (e97Var2 == null || (message = e97Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        sd2 sd2Var = this.yb;
        if (sd2Var.z1) {
            return pl.W1(sd2Var.L1, sd2Var.y1, this.W);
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
        return this.n4;
    }

    public float getTimeX() {
        int i;
        sd2 sd2Var = this.yb;
        if (sd2Var.i1) {
            i = pl.W1(sd2Var.L1, sd2Var.h1, this.S9);
        } else {
            i = this.S9;
        }
        return i;
    }

    public float getTimeY() {
        int i;
        int i2 = 0;
        if (J3()) {
            if (this.A7) {
                i2 = v2() ? getCommentButtonHeight() : pl.M(41.3f);
            }
        } else if (this.T5.r4()) {
            i = -pl.M(48.0f);
            if (this.f7) {
                i -= pl.M(4.0f);
            }
            return d2(i);
        } else if (this.A7) {
            i2 = v2() ? getCommentButtonHeight() : pl.M(43.0f);
        }
        i = -i2;
        return d2(i);
    }

    public int getTopMediaOffset() {
        e97 e97Var = this.T5;
        if (e97Var != null && e97Var.D == 14) {
            return this.X1 + this.kb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        sd2 sd2Var = this.yb;
        if (sd2Var.v1) {
            return pl.W1(sd2Var.L1, sd2Var.u1, this.g0);
        }
        return this.g0;
    }

    public sd2 getTransitionParams() {
        return this.yb;
    }

    public float getVideoTranscriptionProgress() {
        e97 e97Var;
        sd2 sd2Var = this.yb;
        if (sd2Var != null && (e97Var = this.T5) != null && e97Var.h4()) {
            boolean z = sd2Var.m1;
            boolean z2 = this.L6;
            if (z) {
                float f = sd2Var.L1;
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
        return this.rb;
    }

    public int getWidthForButtons() {
        sd2 sd2Var = this.yb;
        if (sd2Var.O1) {
            return pl.W1(sd2Var.L1, sd2Var.P1, this.N5);
        }
        return this.N5;
    }

    @Override
    public final void h(float f) {
        e97 e97Var = this.T5;
        if (e97Var == null) {
            return;
        }
        e97Var.b0 = f;
        e97Var.i0 = (int) (e97Var.M0() * f);
        X3();
    }

    public final boolean h0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.h0(android.view.MotionEvent):boolean");
    }

    public final void h1(android.graphics.Canvas r63, float r64) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.h1(android.graphics.Canvas, float):void");
    }

    public final boolean h2() {
        nd2 nd2Var = this.s0;
        if (nd2Var != null && nd2Var.b) {
            return true;
        }
        return false;
    }

    public final void h3() {
        md2 md2Var = this.w2;
        if (md2Var != null) {
            md2Var.h = false;
        }
        u51 u51Var = this.Wa;
        if (u51Var != null) {
            u51Var.c(false);
        }
        Drawable drawable = this.J2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        md2 md2Var2 = this.w2;
        if (md2Var2 != null && md2Var2.g != null) {
            for (int i = 0; i < this.w2.g.size(); i++) {
                hd2 hd2Var = (hd2) this.w2.g.get(i);
                u51 u51Var2 = hd2Var.f;
                if (u51Var2 != null) {
                    u51Var2.c(false);
                }
                fg0 fg0Var = hd2Var.g;
                if (fg0Var != null) {
                    fg0Var.setState(StateSet.NOTHING);
                }
            }
        }
    }

    public final boolean h4() {
        if (this.T5 != null && R2() && !v2()) {
            if ((TextUtils.isEmpty(this.T5.z) || this.w1) && this.O.p) {
                return true;
            }
            return false;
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
        this.T5.H0 = j;
        y0(j, j2);
        if (this.z1) {
            this.R0.o(true, min);
        } else {
            this.Q0.o(true, min);
        }
        byte b = this.M1;
        if (b != 3 && b != 5) {
            if (this.Z3 != 0) {
                if (this.a4 != 1) {
                    S3(false, false, false);
                }
            } else if (this.R3 != 1) {
                S3(false, false, false);
            }
        } else if (this.Z3 != 0) {
            if (this.a4 != 1) {
                S3(false, false, false);
            }
        } else if (this.R3 != 4) {
            S3(false, false, false);
        }
    }

    public final boolean i0(MotionEvent motionEvent) {
        ntb n2;
        boolean z;
        boolean z2;
        int M;
        int i;
        nd2 nd2Var;
        int M2;
        int extraTextX;
        int i2;
        z87 z87Var;
        fd2 fd2Var = this.ib;
        if (fd2Var != null && (n2 = fd2Var.n2()) != null && (n2.a() || n2.d())) {
            ArrayList arrayList = this.T5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            vr9 vr9Var = this.T5.y2;
            if (vr9Var != null && !vr9Var.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || f2() || z2) && ((this.k1 || this.L != null) && (this.L == null || this.ib.K()))) {
                if (this.T5.A2() && (z87Var = this.L) != null && !z87Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof ld2) {
                                ld2 ld2Var = (ld2) childAt;
                                z87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
                                w87 currentPosition = ld2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.L.a && (currentPosition.l & D()) != 0 && (currentPosition.l & 1) != 0) {
                                    n2.c = (int) ld2Var.v3;
                                    n2.d = (int) ld2Var.w3;
                                    n2.a0(ld2Var);
                                    if (ld2Var == this) {
                                        return n2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - ld2Var.getLeft(), getTop() - ld2Var.getTop());
                                    boolean L = n2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - ld2Var.getLeft()), -(getTop() - ld2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    e97 e97Var = this.T5;
                    if (e97Var != null && !e97Var.t1 && (nd2Var = this.s0) != null && nd2Var.g != null && P1(motionEvent) >= this.r0) {
                        n2.r0 = false;
                        n2.t0 = true;
                        n2.v0 = false;
                        z87 z87Var2 = this.L;
                        if (z87Var2 != null && !z87Var2.i) {
                            i2 = (int) this.v3;
                        } else {
                            float f = 12.0f;
                            if (this.T5.P3()) {
                                int extraTextX2 = getExtraTextX() + pl.M(12.0f) + this.Q6;
                                if (this.T5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (pl.M(14.0f) + (Math.max(this.a8, this.c8) + extraTextX2)) - pl.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.F6;
                                int i4 = this.Q6;
                                if (z3) {
                                    M2 = pl.M(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.K) {
                                        f = 18.0f;
                                    }
                                    M2 = pl.M(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = M2 + extraTextX;
                            }
                        }
                        int M3 = ((int) (i2 + this.yb.h0)) - pl.M(1.33f);
                        int i5 = this.r0;
                        n2.c = (pl.M(10.0f) + M3) - this.s0.o;
                        n2.d = pl.M(22.0f) + i5;
                    } else {
                        if (z2 && R2()) {
                            if (P1(motionEvent) < this.T5.y2.t() + this.u0) {
                                n2.r0 = false;
                                n2.t0 = false;
                                n2.v0 = true;
                                int i6 = this.o0;
                                int i7 = this.u0;
                                n2.c = i6;
                                n2.d = i7;
                            }
                        }
                        if (f2()) {
                            n2.r0 = false;
                            n2.t0 = false;
                            n2.v0 = false;
                            n2.c = (int) this.v3;
                            n2.d = (int) this.w3;
                        } else {
                            e97 e97Var2 = this.T5;
                            if (e97Var2 != null && !e97Var2.t1 && this.p2 != null && (!this.v1 ? P1(motionEvent) > this.Y1 : P1(motionEvent) < this.u0)) {
                                n2.r0 = true;
                                n2.t0 = false;
                                n2.v0 = false;
                                if (this.T1) {
                                    i = this.p0 - pl.M(10.0f);
                                } else {
                                    boolean z4 = this.U1;
                                    int i8 = this.p0;
                                    if (z4) {
                                        M = pl.M(1.0f);
                                    } else {
                                        M = pl.M(1.0f);
                                    }
                                    i = M + i8;
                                }
                                int M4 = pl.M(10.0f) + i + this.a2;
                                int i9 = this.Y1;
                                n2.c = M4;
                                n2.d = i9;
                            } else if (z2) {
                                n2.r0 = false;
                                n2.t0 = false;
                                n2.v0 = true;
                                int i10 = this.o0;
                                int i11 = this.u0;
                                n2.c = i10;
                                n2.d = i11;
                            } else {
                                n2.r0 = false;
                                n2.t0 = false;
                                n2.v0 = false;
                                int i12 = this.o0;
                                int i13 = this.u0;
                                n2.c = i12;
                                n2.d = i13;
                            }
                        }
                    }
                    n2.a0(this);
                    return n2.L(motionEvent);
                }
            }
        }
        return false;
    }

    public final void i1(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.i1(android.graphics.Canvas):void");
    }

    public final boolean i2() {
        hvb hvbVar = this.gc;
        if (hvbVar != null) {
            return hvbVar.h();
        }
        return lvb.b1();
    }

    public final void i3(int i) {
        va6 va6Var;
        va6 va6Var2 = this.x4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < va6Var2.a; i2++) {
                if (((Pair) ((ArrayList) va6Var2.e).get(i2)).second == valueOf) {
                    va6Var2.k(i2);
                }
            }
        } else {
            va6Var2.e(true);
        }
        nd2 nd2Var = this.s0;
        if (nd2Var != null && (va6Var = nd2Var.i) != null) {
            va6Var.e(true);
        }
        this.t4 = null;
        nd2 nd2Var2 = this.s0;
        if (nd2Var2 != null) {
            nd2Var2.j = null;
        }
        if (this.u4 != null) {
            if (this.y4 == i || i == -1) {
                this.u4 = null;
                this.y4 = -1;
                this.uc = false;
                this.vc = false;
                invalidate();
            }
        }
    }

    @Override
    public void invalidate() {
        fd2 fd2Var;
        if (this.T5 != null) {
            Runnable runnable = this.e;
            if (runnable != null) {
                runnable.run();
            }
            Runnable runnable2 = this.Tc;
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            Runnable runnable3 = this.Uc;
            if (runnable3 != null) {
                runnable3.run();
            }
            super.invalidate();
            if ((this.e6 || (this.L != null && s2())) && getParent() != null) {
                View view = (View) getParent();
                if (view.getParent() != null) {
                    view.invalidate();
                    ((View) view.getParent()).invalidate();
                }
            }
            if (this.mc && (fd2Var = this.ib) != null) {
                fd2Var.d();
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
        z87 z87Var = this.L;
        if (z87Var != null && z87Var.i) {
            w87 w87Var = this.M;
            if (w87Var != null && (w87Var.l & 4) != 0) {
                return this.F;
            }
            return true;
        }
        return this.F;
    }

    public final boolean j0(MotionEvent motionEvent) {
        if (this.T5.r4() && this.T5.b1) {
            int x = (int) motionEvent.getX();
            int P1 = (int) P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.k2 - pl.M(6.0f) && f <= this.k2 + this.i2 + pl.M(6.0f)) {
                    float f2 = P1;
                    if (f2 >= this.l2 - pl.M(2.0f) && f2 <= this.l2 + this.j2 + pl.M(2.0f)) {
                        u51 u51Var = this.n2;
                        if (u51Var != null) {
                            u51Var.c(true);
                        }
                        this.m2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.m2) {
                fd2 fd2Var = this.ib;
                if (fd2Var != null) {
                    fd2Var.A1();
                }
                u51 u51Var2 = this.n2;
                if (u51Var2 != null) {
                    u51Var2.c(false);
                }
                playSoundEffect(0);
                this.m2 = false;
            }
        }
        return false;
    }

    public void j1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.j1(android.graphics.Canvas):void");
    }

    public final boolean j2() {
        e97 e97Var = this.T5;
        if ((e97Var != null && e97Var.t2()) || this.P5) {
            return true;
        }
        return false;
    }

    public final void j3() {
        if (this.r3 != null) {
            this.r3 = null;
        }
        ArrayList arrayList = this.A4;
        if (arrayList.isEmpty()) {
            return;
        }
        this.z4.addAll(arrayList);
        arrayList.clear();
    }

    public final boolean k0(MotionEvent motionEvent) {
        tc2 tc2Var;
        fg0 fg0Var;
        if (this.L4 && ((!this.Pb || getVideoTranscriptionProgress() > 0.0f || this.T2) && (tc2Var = this.M4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float P1 = P1(motionEvent);
            if (action != 1 && action != 3) {
                if (tc2Var.v.contains((int) x, (int) P1)) {
                    if (action == 0) {
                        tc2Var.A = true;
                    }
                    if (tc2Var.A && (fg0Var = tc2Var.q) != null) {
                        fg0Var.setHotspot(x, P1);
                        tc2Var.q.setState(gac.O);
                        tc2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (tc2Var.A && action == 1) {
                tc2Var.t();
                return true;
            } else {
                tc2Var.A = false;
            }
        }
        return false;
    }

    public final void k1(Canvas canvas, RectF rectF) {
        float f;
        this.E4.rewind();
        this.E4.addRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.E4);
        vl vlVar = this.U0;
        float alpha = vlVar.getAlpha();
        if (this.T5.g4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        vlVar.setAlpha(f * alpha);
        vlVar.h(canvas, null);
        vlVar.setAlpha(alpha);
        canvas.restore();
        Paint c2 = c2("paintChatTimeBackground");
        int alpha2 = c2.getAlpha();
        c2.setAlpha((int) (alpha2 * this.o4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, c2);
        c2.setAlpha(alpha2);
    }

    public final boolean k2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.k2():boolean");
    }

    public final void k3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        vc2 vc2Var = this.oc;
        vp8 vp8Var = this.x;
        vp8Var.Z(vc2Var);
        vc2 vc2Var2 = this.pc;
        vp8Var.Z(vc2Var2);
        e97 e97Var = this.T5;
        if (e97Var != null) {
            boolean isEmpty = TextUtils.isEmpty(e97Var.z);
            e97 e97Var2 = this.T5;
            if (!isEmpty) {
                charSequence = e97Var2.z;
            } else {
                charSequence = e97Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = pr4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    pr4[] pr4VarArr = (pr4[]) spanned.getSpans(0, spanned.length(), pr4.class);
                    for (pr4 pr4Var : pr4VarArr) {
                        if (pr4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(pr4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(pr4Var.b.date));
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
                        vp8Var.Z(vc2Var2);
                        ro8 ro8Var = new ro8(vp8Var, vc2Var2, (byte) 3);
                        ((HashMap) vp8Var.b).put(vc2Var2, ro8Var);
                        if (j8 > 0) {
                            pl.f3(ro8Var, j8);
                        } else {
                            pl.e3(ro8Var);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean l() {
        return this.Pa;
    }

    public final boolean l0() {
        e97 e97Var = this.T5;
        if (e97Var != null && e97Var.D == 17) {
            TLRPC.MessageMedia o1 = e97.o1(e97Var.k);
            if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) o1).results.has_unread_votes;
            }
        }
        return false;
    }

    public boolean l1(Canvas canvas) {
        tm m;
        int i;
        boolean z;
        e97 e97Var = this.T5;
        vl vlVar = this.U0;
        if (e97Var != null && e97Var.E3() && (m = vlVar.m()) != null && (i = m.d[4]) > 0) {
            float l = 1.0f - Utilities.l(((i - 90) - m.o()) / 500.0f);
            if (l > 0.0f) {
                if (l < 1.0f) {
                    z = vlVar.h(canvas, null);
                } else {
                    z = true;
                }
                vlVar.U0 = true;
                float alpha = vlVar.getAlpha();
                vlVar.setAlpha(l * alpha);
                vlVar.h(canvas, null);
                vlVar.setAlpha(alpha);
                vlVar.U0 = false;
                return z;
            }
        }
        return vlVar.h(canvas, null);
    }

    public final boolean l2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.l2():boolean");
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
    public final void m(long j, long j2) {
        float min;
        int i;
        TLRPC.Message message;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.T5.H0 = j;
        RadialProgress2 radialProgress2 = this.Q0;
        radialProgress2.o(true, min);
        if (j == j2 && ((this.M != null || ((message = this.T5.k) != null && message.paid_message_stars > 0)) && kea.B(this.d6).I(this.T5.f1()) && ((i = this.R3) == 1 || (i == 4 && this.M1 == 5)))) {
            this.S0 = true;
            getIconForCurrentState();
            radialProgress2.setIcon(6, false, true);
        }
        long j3 = this.A1;
        if (j3 > 0 && Math.abs(j3 - j2) > 1048576) {
            this.A1 = j2;
        }
        y0(j, j2);
    }

    public final boolean m0(float f, int i) {
        ob9 ob9Var = this.O;
        if (!ob9Var.H) {
            return false;
        }
        float y = getY() + ob9Var.c;
        if (y <= f || (y + ob9Var.m) - pl.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void m1(Canvas canvas) {
        if (this.E8 && this.D8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                n1(canvas);
            } catch (Throwable th) {
                ef4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.E8 = false;
                long j = this.T5.F0().id;
                il8.b.remove(Long.valueOf(j));
                il8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.ib != null) {
                    pl.e3(new vc2(this, (byte) 7));
                }
            }
        }
    }

    public final boolean m2() {
        e97 e97Var = this.T5;
        if (e97Var != null && e97Var.P5()) {
            w87 w87Var = this.M;
            if (w87Var != null) {
                int i = w87Var.l;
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
        z87 z87Var;
        z87 z87Var2;
        e97 e97Var;
        if (!z2 || (e97Var = this.T5) == null || !e97Var.a0) {
            if (z) {
                this.r3 = null;
                CheckBoxBase checkBoxBase = this.m1;
                hvb hvbVar = this.gc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, hvbVar, this);
                    this.m1 = checkBoxBase2;
                    if (this.O0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.F != hvbVar) {
                    checkBoxBase.F = hvbVar;
                    checkBoxBase.b();
                }
            }
            if (z && (((z87Var = this.L) != null && z87Var.d.size() > 1) || ((z87Var2 = this.V5) != null && z87Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase3 = this.l1;
                hvb hvbVar2 = this.gc;
                if (checkBoxBase3 == null) {
                    CheckBoxBase checkBoxBase4 = new CheckBoxBase(21, hvbVar2, this);
                    this.l1 = checkBoxBase4;
                    if (!checkBoxBase4.y) {
                        checkBoxBase4.y = true;
                        checkBoxBase4.b();
                    }
                    if (this.O0) {
                        this.l1.l = true;
                    }
                } else if (checkBoxBase3.F != hvbVar2) {
                    checkBoxBase3.F = hvbVar2;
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
        z87 z87Var = this.L;
        if (z87Var != null && z87Var.i) {
            w87 w87Var = this.M;
            if (w87Var != null && (w87Var.l & 8) != 0) {
                return this.G;
            }
            return true;
        }
        return this.G;
    }

    public final boolean n0() {
        qg4 qg4Var;
        ze4 H = ze4.H(this.d6);
        String filename = getFilename();
        if (filename == null || (qg4Var = (qg4) H.h.get(filename)) == null || !qg4Var.T) {
            return false;
        }
        qg4Var.T = false;
        return true;
    }

    public final void n1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.n1(android.graphics.Canvas):void");
    }

    public final boolean n2() {
        int selectionOverlayColor = getSelectionOverlayColor();
        if (selectionOverlayColor != 0 && selectionOverlayColor != -65536) {
            return true;
        }
        return false;
    }

    public final void n3(boolean z, boolean z2) {
        this.G6 = z;
        this.z6 = z2;
        Y3();
        if (this.F4) {
            this.H4.o = A2();
        } else {
            this.G4.p = A2();
        }
        invalidate();
    }

    public final void o0(Bitmap bitmap, boolean z) {
        boolean L4 = e97.L4(this.T5.k);
        vl vlVar = this.U0;
        if (L4) {
            if (MediaController.z().H(this.T5)) {
                vlVar.u0 = false;
                vlVar.x0();
                return;
            }
            vlVar.u0 = true;
            vlVar.w0(false);
            return;
        }
        if (z) {
            e97 e97Var = MediaController.z().v0;
            if (e97Var != null && e97Var.h4()) {
                z = false;
            } else {
                z = true;
            }
        }
        vlVar.u0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            vlVar.Z = null;
            vlVar.b0 = null;
            vlVar.c0 = null;
            vlVar.d0 = null;
            vlVar.a1.setShader(null);
            vlVar.u0(bitmapDrawable);
            vlVar.n1 = true;
            vlVar.i1 = 0.0f;
            vlVar.y0(vlVar.n0);
        }
        if (z) {
            vlVar.w0(false);
        } else {
            vlVar.x0();
        }
    }

    public final void o1(Canvas canvas, int i) {
        int i2;
        c97 c97Var;
        e97 e97Var;
        fd2 fd2Var = this.ib;
        int i3 = 0;
        if (fd2Var != null) {
            if (!fd2Var.l1(this, 1)) {
                this.D4 = null;
                ArrayList arrayList = this.C4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.C4.size(); i4++) {
                        id2 id2Var = (id2) this.C4.get(i4);
                        if (!id2Var.a.d()) {
                            id2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle a0 = this.ib.a0(this);
                if (a0 != this.D4) {
                    this.D4 = a0;
                    gf6 gf6Var = this.B4;
                    if (gf6Var != null) {
                        gf6Var.a();
                        this.B4 = null;
                    }
                    gf6 gf6Var2 = new gf6();
                    this.B4 = gf6Var2;
                    gf6Var2.D = true;
                    oa6 oa6Var = new oa6(true);
                    this.B4.l(oa6Var);
                    this.B4.j(5.0f);
                    ?? obj = new Object();
                    obj.a = this.B4;
                    obj.b = -3;
                    ArrayList arrayList2 = this.C4;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        this.C4 = arrayList2;
                    }
                    arrayList2.add(obj);
                    if (this.D4 != null && !H1(obj, oa6Var, this.p2, -2) && (((c97Var = this.p3) == null || !I1(obj, oa6Var, c97Var.f)) && (e97Var = this.T5) != null)) {
                        I1(obj, oa6Var, e97Var.B2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.C4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            e97 e97Var2 = this.T5;
            if (e97Var2 != null && e97Var2.P3()) {
                i2 = lvb.Dc;
            } else {
                i2 = lvb.Ce;
            }
            int v0 = lvb.v0(i2, this.gc);
            while (i3 < this.C4.size()) {
                id2 id2Var2 = (id2) this.C4.get(i3);
                if (id2Var2.b == i) {
                    gf6 gf6Var3 = id2Var2.a;
                    gf6Var3.g(lvb.p1(0.85f, v0), lvb.p1(2.0f, v0), lvb.p1(3.5f, v0), lvb.p1(6.0f, v0));
                    gf6Var3.draw(canvas);
                    invalidate();
                    if (gf6Var3.c()) {
                        this.C4.remove(i3);
                        i3--;
                    }
                }
                i3++;
            }
        }
    }

    public final boolean o2() {
        ArrayList arrayList;
        c97 c97Var = this.p3;
        if (c97Var != null && (arrayList = c97Var.f) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((b97) obj).y.isEmpty()) {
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
                if (!((b97) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void o3(boolean z, boolean z2, boolean z3) {
        e97 e97Var;
        if (z || !z3 || (e97Var = this.T5) == null || !e97Var.a0) {
            CheckBoxBase checkBoxBase = this.m1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.l1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            v77 v77Var = this.jb;
            float f = 0.0f;
            if (v77Var.e == z2) {
                if (v77Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    v77Var.d = f;
                    v77Var.f = false;
                    return;
                }
                return;
            }
            v77Var.e = z2;
            v77Var.f = z3;
            if (z3) {
                v77Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                v77Var.d = f;
            }
            v77Var.a();
            ld2 ld2Var = v77Var.m;
            if (ld2Var != null) {
                ld2Var.invalidate();
                if (ld2Var.getParent() != null) {
                    ((ViewGroup) ld2Var.getParent()).invalidate();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        ld2 ld2Var;
        float f;
        Integer num;
        float f2;
        zn8 zn8Var;
        zn8 zn8Var2;
        gd0 gd0Var;
        super.onAttachedToWindow();
        ofa ofaVar = this.Nc;
        if (ofaVar != null) {
            ofaVar.a();
            this.Nc = null;
        }
        ofa ofaVar2 = new ofa(rt7.f(this.d6), this);
        ofaVar2.b(rt7.G0);
        ofaVar2.e(rt7.o1);
        ofaVar2.e(rt7.n1);
        ofaVar2.e(rt7.n4);
        ofaVar2.e(rt7.Z2);
        this.Nc = ofaVar2;
        e97 e97Var = this.T5;
        if (e97Var != null) {
            e97Var.k1 = false;
            vr9 vr9Var = e97Var.y2;
            if (vr9Var != null) {
                vr9Var.b(this);
            }
        }
        vr9 vr9Var2 = this.yb.M0;
        if (vr9Var2 != null) {
            vr9Var2.b(this);
        }
        qd2 qd2Var = this.l3;
        if (qd2Var != null && (gd0Var = qd2Var.b) != null) {
            gd0Var.e();
        }
        rd2 rd2Var = this.x2;
        if (rd2Var != null && (zn8Var2 = rd2Var.m) != null) {
            zn8Var2.a();
        }
        rd2 rd2Var2 = this.x2;
        if (rd2Var2 != null && (zn8Var = rd2Var2.n) != null) {
            zn8Var.a();
        }
        ArrayList arrayList = this.T4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((kd2) obj).a();
        }
        e97 e97Var2 = this.U5;
        if (e97Var2 != null) {
            e97Var2.k1 = false;
            ld2Var = this;
            ld2Var.y3(e97Var2, this.V5, this.X5, this.W5, this.Y5, this.Z5);
            ld2Var.U5 = null;
            ld2Var.V5 = null;
        } else {
            ld2Var = this;
        }
        CheckBoxBase checkBoxBase = ld2Var.m1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = ld2Var.l1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        p5c p5cVar = ld2Var.f0;
        if (p5cVar != null) {
            p5cVar.a();
        }
        CheckBoxBase checkBoxBase3 = ld2Var.S7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (ld2Var.i7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = ld2Var.i7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        ld2Var.O0 = true;
        float f3 = 0.0f;
        ld2Var.Ad = 0.0f;
        ld2Var.zd = 0.0f;
        ld2Var.r1 = 0;
        ld2Var.e4();
        ImageReceiver imageReceiver = ld2Var.D7;
        imageReceiver.p0((View) ld2Var.getParent());
        imageReceiver.I();
        gd2 gd2Var = ld2Var.xc;
        if (gd2Var != null) {
            gd2Var.b.I();
        }
        gd2 gd2Var2 = ld2Var.yc;
        if (gd2Var2 != null) {
            gd2Var2.b.I();
        }
        ld2Var.P();
        e97 e97Var3 = ld2Var.T5;
        if (e97Var3 != null) {
            ld2Var.setAvatar(e97Var3);
        }
        byte b = ld2Var.M1;
        if (b == 4 && ld2Var.K5) {
            boolean H = MediaController.z().H(ld2Var.T5);
            ld2Var.F1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            ld2Var.H1 = f2;
            ld2Var.G1 = (byte) 0;
        } else {
            ld2Var.F1 = false;
            ld2Var.H1 = 0.0f;
            if ((b == 4 || b == 2) && ld2Var.B1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ld2Var.E1 = f;
        }
        if (ld2Var.getDelegate() != null && ld2Var.getDelegate().n2() != null) {
            ntb n2 = ld2Var.getDelegate().n2();
            n2.getClass();
            if (ld2Var.getMessageObject() != null && ld2Var.getMessageObject().f1() == n2.w) {
                n2.W = ld2Var;
            }
        }
        if (ld2Var.M1 == 5) {
            boolean H2 = MediaController.z().H(ld2Var.T5);
            uc2 F1 = ld2Var.F1();
            if (H2) {
                f3 = 1.0f;
            }
            F1.h = f3;
        }
        ob9 ob9Var = ld2Var.O;
        ArrayList arrayList2 = ob9Var.s;
        ob9Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((lb9) arrayList2.get(i3)).a();
        }
        g54 g54Var = ld2Var.Db;
        if (g54Var != null) {
            g54Var.a();
        }
        jh5 jh5Var = ld2Var.a6;
        if (jh5Var != null) {
            ArrayList arrayList3 = jh5Var.c;
            if (!jh5Var.C) {
                jh5Var.C = true;
                rwa rwaVar = jh5Var.l;
                if (rwaVar != null) {
                    rwaVar.b(jh5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    ih5 ih5Var = (ih5) arrayList3.get(i4);
                    if (!ih5Var.O) {
                        ih5Var.O = true;
                        ih5Var.f.I();
                    }
                }
            }
        }
        ld2Var.V3();
        e97 e97Var4 = ld2Var.T5;
        if (e97Var4 != null && e97Var4.D == 20 && ld2Var.na != null) {
            ld2Var.invalidate();
        }
        cm cmVar = ld2Var.Ga;
        if (cmVar != null) {
            cmVar.a();
        }
        cm cmVar2 = ld2Var.Ha;
        if (cmVar2 != null) {
            cmVar2.a();
        }
        rwa rwaVar2 = ld2Var.ga;
        if (rwaVar2 != null) {
            if (rwaVar2.i) {
                rwa Y2 = ld2Var.Y2();
                ld2Var.ga = Y2;
                Integer num2 = ld2Var.ha;
                if (num2 != null) {
                    Y2.k.put(ld2Var, num2);
                }
            } else {
                rwaVar2.a(ld2Var);
            }
        } else {
            e97 e97Var5 = ld2Var.T5;
            if (e97Var5 != null && e97Var5.u2()) {
                rwa Y22 = ld2Var.Y2();
                ld2Var.ga = Y22;
                if (Y22 != null && (num = ld2Var.ha) != null) {
                    Y22.k.put(ld2Var, num);
                }
            }
        }
        nk1 nk1Var = ld2Var.w;
        if (nk1Var != null) {
            ArrayList arrayList4 = nk1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((mk1) arrayList4.get(i5)).a();
            }
        }
        zab zabVar = ld2Var.f1;
        if (zabVar != null) {
            for (int i6 = 0; i6 < zabVar.b; i6++) {
                zabVar.c[i6].b(ld2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        pd2 pd2Var;
        gd0 gd0Var;
        yz2 yz2Var;
        zn8 zn8Var;
        zn8 zn8Var2;
        super.onDetachedFromWindow();
        ofa ofaVar = this.Nc;
        if (ofaVar != null) {
            ofaVar.a();
            this.Nc = null;
        }
        AnimatorSet animatorSet = this.b6;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.b6 = null;
            setScaleX(1.0f);
            setScaleY(1.0f);
            setRotation(0.0f);
        }
        CheckBoxBase checkBoxBase = this.m1;
        if (checkBoxBase != null) {
            checkBoxBase.l = false;
        }
        rd2 rd2Var = this.x2;
        if (rd2Var != null && (zn8Var2 = rd2Var.m) != null) {
            zn8Var2.b.K();
            zn8Var2.y.f();
        }
        rd2 rd2Var2 = this.x2;
        if (rd2Var2 != null && (zn8Var = rd2Var2.n) != null) {
            zn8Var.b.K();
            zn8Var.y.f();
        }
        rd2 rd2Var3 = this.x2;
        if (rd2Var3 != null && (yz2Var = rd2Var3.j) != null) {
            yz2Var.b();
            this.x2.j = null;
        }
        vr9 vr9Var = this.T5.y2;
        if (vr9Var != null) {
            vr9Var.f(this);
        }
        sd2 sd2Var = this.yb;
        vr9 vr9Var2 = sd2Var.M0;
        if (vr9Var2 != null) {
            vr9Var2.f(this);
        }
        ArrayList arrayList = this.T4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((kd2) obj).b();
        }
        qd2 qd2Var = this.l3;
        if (qd2Var != null && (gd0Var = qd2Var.b) != null) {
            gd0Var.f();
        }
        CheckBoxBase checkBoxBase2 = this.l1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = false;
        }
        if (this.i7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = this.i7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = false;
                i2++;
            }
        }
        CheckBoxBase checkBoxBase3 = this.S7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = false;
        }
        this.O0 = false;
        jh5 jh5Var = this.a6;
        if (jh5Var != null) {
            jh5Var.f();
        }
        this.D7.K();
        gd2 gd2Var = this.xc;
        if (gd2Var != null) {
            gd2Var.b.K();
        }
        gd2 gd2Var2 = this.yc;
        if (gd2Var2 != null) {
            gd2Var2.b.K();
        }
        p5c p5cVar = this.f0;
        if (p5cVar != null) {
            p5cVar.b();
        }
        P();
        if (this.J3 && (pd2Var = this.t0) != null && pd2Var.d != null && pd2Var.e != null) {
            kr5 z = kr5.z();
            String str = this.t0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.J3 = false;
        }
        zab zabVar = this.f1;
        if (zabVar != null) {
            zabVar.a(this);
        }
        os3.q(this.d6).v(this);
        if (getDelegate() != null && getDelegate().n2() != null) {
            ntb n2 = getDelegate().n2();
            n2.getClass();
            if (getMessageObject() != null && getMessageObject().f1() == n2.w) {
                n2.W = null;
            }
        }
        sd2Var.w0 = false;
        if (MediaController.z().H(this.T5)) {
            m50 m50Var = lvb.d5;
            if (m50Var == null) {
                m50Var = new m50();
                lvb.d5 = m50Var;
            }
            m50Var.i = null;
        }
        ValueAnimator valueAnimator = this.Kb;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Kb.cancel();
        }
        this.O.p();
        this.Jb = false;
        g54 g54Var = this.Db;
        if (g54Var != null) {
            g54Var.g();
        }
        cm cmVar = this.Ga;
        if (cmVar != null) {
            cmVar.b();
        }
        cm cmVar2 = this.Ha;
        if (cmVar2 != null) {
            cmVar2.b();
        }
        rwa rwaVar = this.ga;
        if (rwaVar != null) {
            rwaVar.b(this);
        }
        nk1 nk1Var = this.w;
        if (nk1Var != null) {
            ArrayList arrayList2 = nk1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                mk1 mk1Var = (mk1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = mk1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].K();
                        i4++;
                    }
                }
            }
        }
        yi2.d().g(this.Sc);
    }

    @Override
    public void onDraw(Canvas canvas) {
        d1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        ct9 g4 = g4();
        int i = 0;
        if (g4 != null && motionEvent.isFromSource(8194)) {
            float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.i0 + this.u0;
            motionEvent.offsetLocation(-this.o0, -topicSeparatorTopPadding);
            Rect rect = g4.b;
            if (g4.g0 != null && g4.h0) {
                motionEvent.offsetLocation((-rect.left) + g4.m0, -rect.top);
                try {
                    if (motionEvent.getX() >= 0.0f && motionEvent.getX() < g4.v0() && motionEvent.getY() >= 0.0f && motionEvent.getY() < g4.l0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    g4.g0.m(motionEvent, z);
                } finally {
                    motionEvent.offsetLocation(rect.left - g4.m0, rect.top);
                }
            }
            motionEvent.offsetLocation(this.o0, topicSeparatorTopPadding);
        }
        int x = (int) motionEvent.getX();
        int P1 = (int) P1(motionEvent);
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            while (true) {
                SparseArray sparseArray = this.Nb;
                if (i >= sparseArray.size()) {
                    break;
                } else if (((Rect) sparseArray.valueAt(i)).contains(x, P1)) {
                    int keyAt = sparseArray.keyAt(i);
                    if (keyAt != this.bc) {
                        this.bc = keyAt;
                        l3(keyAt, 32768, null);
                    }
                    return true;
                } else {
                    i++;
                }
            }
        } else if (motionEvent.getAction() == 10) {
            this.bc = 0;
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean r28, int r29, int r30, int r31, int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        ld2 ld2Var;
        int i3;
        e97 e97Var = this.T5;
        boolean z = true;
        if (e97Var != null && (e97Var.I() || this.Y3 != pl.q.y)) {
            this.C0 = true;
            e97 e97Var2 = this.T5;
            this.T5 = null;
            ld2Var = this;
            ld2Var.z3(e97Var2, this.L, this.G, this.F, this.H, false);
            ld2Var.C0 = false;
        } else {
            ld2Var = this;
        }
        ld2Var.c4();
        int i4 = ld2Var.W + ld2Var.g0 + ld2Var.i0 + ld2Var.v0 + ld2Var.x0 + ld2Var.e0;
        kw1 draftMessageMeasureController = ld2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null && draftMessageMeasureController.a(ld2Var.T5)) {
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
        ld2Var.Vc = Math.max(0, i3 - i4);
        ld2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.N6) {
            e97 e97Var = this.T5;
            if (e97Var != null && (charSequence2 = e97Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.T5.v);
                return;
            }
            e97 e97Var2 = this.T5;
            if (e97Var2 != null && (charSequence = e97Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.T5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void p() {
        fd2 fd2Var;
        if (this.T5 != null) {
            Runnable runnable = this.Tc;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Uc;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate();
            if ((this.e6 || (this.L != null && s2())) && getParent() != null) {
                View view = (View) getParent();
                if (view.getParent() != null) {
                    view.invalidate();
                    ((View) view.getParent()).invalidate();
                }
            }
            if (this.mc && (fd2Var = this.ib) != null) {
                fd2Var.d();
            }
        }
    }

    public final void p1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.p1(android.graphics.Canvas):void");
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
            b97 b97Var = (b97) arrayList.get(i4);
            if (i >= b97Var.n && i < b97Var.r) {
                this.A0 = i4;
                j3();
                try {
                    oa6 c3 = c3();
                    c3.c = true;
                    c3.d(b97Var.e, i, 0.0f);
                    b97Var.e.getSelectionPath(i, i2, c3);
                    c3.a();
                    float f = b97Var.w + b97Var.h;
                    if (i2 >= b97Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            b97 b97Var2 = (b97) arrayList.get(i5);
                            int i6 = b97Var2.r - b97Var2.n;
                            oa6 c32 = c3();
                            c32.c = true;
                            float f2 = f + b97Var2.f;
                            c32.d(b97Var2.e, 0, f2);
                            f = f2 + b97Var2.w + b97Var2.h;
                            b97Var2.e.getSelectionPath(0, i2 - b97Var2.n, c32);
                            c32.a();
                            if (i2 < (b97Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.B0) {
                        this.B6 = true;
                        this.C6 = 2500;
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                invalidate();
            } else {
                i4++;
            }
        }
        this.m3 = -1;
        this.n3 = -1;
    }

    public final boolean p3(boolean z) {
        ug7 ug7Var;
        ld2 ld2Var;
        if (this.T5.U2()) {
            Drawable t = this.U0.t();
            if (t instanceof t89) {
                final t89 t89Var = (t89) t;
                String C0 = this.T5.C0();
                TLRPC.TL_messages_stickerSet o0 = sw6.d0(this.d6).o0(C0);
                if (o0 == null) {
                    sw6.d0(this.d6).e1(C0, true, true);
                    return false;
                }
                int D0 = this.T5.D0();
                if ("🎰".equals(this.T5.C0())) {
                    if (D0 >= 0 && D0 <= 64) {
                        qua quaVar = (qua) t89Var;
                        if (quaVar.V0 == null && !quaVar.W0) {
                            int i = D0 - 1;
                            int T = qua.T(i & 3);
                            int T2 = qua.T((i >> 2) & 3);
                            int T3 = qua.T(i >> 4);
                            if (T == 4 && T2 == 4 && T3 == 4) {
                                T = 5;
                                T3 = 5;
                                T2 = 5;
                            }
                            quaVar.c1 = T;
                            quaVar.d1 = T2;
                            quaVar.e1 = T3;
                            e97 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            quaVar.W0 = true;
                            ld2Var = this;
                            Utilities.e.b(new j65(quaVar, o0, i2, messageObject, ld2Var, z, (byte) 5));
                        } else {
                            ld2Var = this;
                        }
                        if (ld2Var.T5.O3()) {
                            t89Var.O(Integer.MAX_VALUE, ld2Var.Fb);
                        }
                        ld2Var.T5.n1 = false;
                    } else {
                        ld2Var = this;
                    }
                    if (t89Var.n0 == null && !t89Var.Z0 && o0.documents.size() > 0) {
                        qua quaVar2 = (qua) t89Var;
                        if (quaVar2.n0 == null && !quaVar2.Z0) {
                            quaVar2.Z0 = true;
                            Utilities.e.b(new zb7(quaVar2, o0, ld2Var.getMessageObject().K1, ld2Var.getMessageObject(), ld2Var, (byte) 27));
                            return true;
                        }
                    }
                } else {
                    if (t89Var.n0 == null && !t89Var.Z0 && o0.documents.size() > 0) {
                        TLRPC.Document document = o0.documents.get(0);
                        ze4.H(this.d6);
                        File L = ze4.L(document, null, true, true);
                        if (t89Var.n0 == null && !t89Var.Z0) {
                            final String x2 = pl.x2(L, 0);
                            if (TextUtils.isEmpty(x2)) {
                                os3.q(this.d6).a(ze4.s(null, document), this.T5, this);
                                ze4.H(this.d6).Z(document, o0, 1, 1);
                            } else {
                                t89Var.Z0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final t89 t89Var2 = t89Var;
                                                String str = x2;
                                                if (t89Var2.X0) {
                                                    pl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            t89 t89Var3 = t89Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    t89Var3.Z0 = false;
                                                                    if (!t89Var3.W0 && t89Var3.X0) {
                                                                        t89Var3.y(true);
                                                                        return;
                                                                    }
                                                                    t89Var3.g();
                                                                    t89Var3.E();
                                                                    t89Var3.t();
                                                                    return;
                                                                default:
                                                                    t89Var3.W0 = false;
                                                                    if (!t89Var3.Z0 && t89Var3.X0) {
                                                                        t89Var3.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                t89Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (t89Var2.V0 != null) {
                                                    i3 = t89Var2.V0.a[0];
                                                }
                                                if (t89Var2.V0 != null) {
                                                    int i4 = t89Var2.V0.a[1];
                                                }
                                                pl.e3(new yi7(t89Var2, i3, (byte) 15));
                                                return;
                                            default:
                                                final t89 t89Var3 = t89Var;
                                                t89Var3.n0 = RLottieNative.b(x2, t89Var3.e, null, null);
                                                pl.e3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        t89 t89Var32 = t89Var3;
                                                        switch (b) {
                                                            case 0:
                                                                t89Var32.Z0 = false;
                                                                if (!t89Var32.W0 && t89Var32.X0) {
                                                                    t89Var32.y(true);
                                                                    return;
                                                                }
                                                                t89Var32.g();
                                                                t89Var32.E();
                                                                t89Var32.t();
                                                                return;
                                                            default:
                                                                t89Var32.W0 = false;
                                                                if (!t89Var32.Z0 && t89Var32.X0) {
                                                                    t89Var32.y(true);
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
                        os3.q(this.d6).v(this);
                    }
                    if (D0 >= 0 && D0 < o0.documents.size()) {
                        if (!z && this.T5.O3() && (ug7Var = (ug7) kh7.s1(this.d6).D3.get(C0)) != null && ug7Var.b == D0) {
                            t89Var.O(ug7Var.a, this.Fb);
                        }
                        TLRPC.Document document2 = o0.documents.get(Math.max(D0, 0));
                        ze4.H(this.d6);
                        File L2 = ze4.L(document2, null, true, true);
                        if (t89Var.V0 == null && !t89Var.W0) {
                            final String x22 = pl.x2(L2, 0);
                            if (TextUtils.isEmpty(x22)) {
                                os3.q(this.d6).a(ze4.s(null, document2), this.T5, this);
                                ze4.H(this.d6).Z(document2, o0, 1, 1);
                                this.T5.n1 = false;
                            } else {
                                if (z && t89Var.R == null && t89Var.S == null && t89Var.Q == null) {
                                    t89Var.K = (byte) 2;
                                    t89Var.Y0 = true;
                                }
                                t89Var.W0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final t89 t89Var2 = t89Var;
                                                String str = x22;
                                                if (t89Var2.X0) {
                                                    pl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            t89 t89Var32 = t89Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    t89Var32.Z0 = false;
                                                                    if (!t89Var32.W0 && t89Var32.X0) {
                                                                        t89Var32.y(true);
                                                                        return;
                                                                    }
                                                                    t89Var32.g();
                                                                    t89Var32.E();
                                                                    t89Var32.t();
                                                                    return;
                                                                default:
                                                                    t89Var32.W0 = false;
                                                                    if (!t89Var32.Z0 && t89Var32.X0) {
                                                                        t89Var32.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                t89Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (t89Var2.V0 != null) {
                                                    i3 = t89Var2.V0.a[0];
                                                }
                                                if (t89Var2.V0 != null) {
                                                    int i4 = t89Var2.V0.a[1];
                                                }
                                                pl.e3(new yi7(t89Var2, i3, (byte) 15));
                                                return;
                                            default:
                                                final t89 t89Var3 = t89Var;
                                                t89Var3.n0 = RLottieNative.b(x22, t89Var3.e, null, null);
                                                pl.e3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        t89 t89Var32 = t89Var3;
                                                        switch (b) {
                                                            case 0:
                                                                t89Var32.Z0 = false;
                                                                if (!t89Var32.W0 && t89Var32.X0) {
                                                                    t89Var32.y(true);
                                                                    return;
                                                                }
                                                                t89Var32.g();
                                                                t89Var32.E();
                                                                t89Var32.t();
                                                                return;
                                                            default:
                                                                t89Var32.W0 = false;
                                                                if (!t89Var32.Z0 && t89Var32.X0) {
                                                                    t89Var32.y(true);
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
                        os3.q(this.d6).v(this);
                        this.T5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        ld2 ld2Var;
        ArrayList arrayList;
        fd2 fd2Var = this.ib;
        int i2 = 0;
        if (fd2Var != null && fd2Var.k2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                E0(false);
                return true;
            } else if (this.T5.D == 16) {
                this.ib.b2(this, this.V3, this.W3);
                return true;
            } else {
                D0();
                return true;
            }
        }
        if (i == 2131296267) {
            F0();
        } else if (i == 2131296264) {
            fd2 fd2Var2 = this.ib;
            if (fd2Var2 != null) {
                if (this.T5.D == 16) {
                    fd2Var2.u(this, 0.0f, 0.0f);
                } else {
                    fd2Var2.b2(this, this.V3, this.W3);
                }
            }
        } else {
            if (i == 2131296265) {
                fd2 fd2Var3 = this.ib;
                if (fd2Var3 != null) {
                    TLRPC.Chat chat = this.Ka;
                    if (chat != null) {
                        ld2Var = this;
                        fd2Var3.U1(ld2Var, chat, this.T5.k.fwd_from.channel_post, this.h1, this.i1, false);
                    } else {
                        ld2Var = this;
                        TLRPC.User user = ld2Var.Ia;
                        if (user != null) {
                            fd2Var3.W(ld2Var, user, ld2Var.h1, ld2Var.i1);
                        } else if (ld2Var.La != null) {
                            fd2Var3.O0(ld2Var);
                        }
                    }
                }
            } else {
                ld2Var = this;
                if (i == 2131296270) {
                    fd2 fd2Var4 = ld2Var.ib;
                    if (fd2Var4 != null) {
                        fd2Var4.G(ld2Var);
                    }
                } else if (i == 2131296263 && ld2Var.ib != null && (arrayList = ld2Var.T5.B2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        b97 b97Var = (b97) obj;
                        if (b97Var.O) {
                            ld2Var.ib.o1(b97Var);
                            break;
                        }
                    }
                }
            }
            if ((!e97.R4(ld2Var.T5.k) || ld2Var.T5.h4() || (ld2Var.T5.J3() && MediaController.z().H(ld2Var.T5))) && ld2Var.I4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        ld2Var = this;
        if (!e97.R4(ld2Var.T5.k)) {
        }
        return true;
    }

    @Override
    public final boolean q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.q():boolean");
    }

    public final int q0(e97 e97Var, z87 z87Var, boolean z) {
        z87 z87Var2 = z87Var;
        vl vlVar = this.U0;
        vlVar.p0 = true;
        ImageReceiver imageReceiver = this.D7;
        imageReceiver.p0 = true;
        ImageReceiver imageReceiver2 = this.W7;
        imageReceiver2.p0 = true;
        ImageReceiver imageReceiver3 = this.I7;
        imageReceiver3.p0 = true;
        int i = 0;
        if (z87Var2 != null) {
            ArrayList arrayList = z87Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != z87Var2.f.size()) {
                    z87Var2.a();
                }
                this.xd = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    e97 e97Var2 = (e97) arrayList.get(i);
                    w87 d = z87Var2.d(e97Var2);
                    if (d != null && (d.l & 1) != 0) {
                        y3(e97Var2, z87Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.s3)) {
                            T3();
                            this.xd = (int) (i2 + this.w3);
                            this.yd = this.p3;
                        }
                        i2 = this.v0 + this.x0 + i2;
                    }
                    i++;
                    z87Var2 = z87Var;
                }
                return i2;
            }
        }
        y3(e97Var, z87Var, false, false, false, false);
        vlVar.p0 = false;
        imageReceiver.p0 = false;
        imageReceiver2.p0 = false;
        imageReceiver3.p0 = false;
        T3();
        return this.v0 + this.x0;
    }

    public void q1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Ob;
        float f2 = 1.0f;
        ob9 ob9Var = this.O;
        if (z2) {
            ob9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.Y4 && m2()) {
            if (ob9Var.a > 0.0f) {
                x();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (ob9Var.a > 0.0f ? 1 : (ob9Var.a == 0.0f ? 0 : -1));
            sd2 sd2Var = this.yb;
            if (i <= 0 && sd2Var.x0 && this.M == null && !this.Ob) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + sd2Var.j0);
                ob9Var.A = 0.0f;
                ob9Var.B = false;
                if (sd2Var.h) {
                    f2 = sd2Var.L1;
                }
                ob9Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                ob9Var.A = 0.0f;
                ob9Var.B = false;
                if (sd2Var.h) {
                    f2 = sd2Var.L1;
                }
                ob9Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final void q3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            hn7 hn7Var = this.Qc;
            sd2 sd2Var = this.yb;
            if (hn7Var != null && hn7Var.h) {
                this.Yc = 0.0f;
            } else {
                float f = i2 + i4 + sd2Var.j0;
                this.Yc = f - ((int) f);
            }
            drawable.setBounds((int) (i + sd2Var.h0), (int) (i2 + sd2Var.k0), (int) (i + i3 + sd2Var.i0), (int) (i2 + i4 + sd2Var.j0));
            if (drawable == this.O6) {
                this.L8.set(drawable.getBounds());
            }
        }
    }

    public final void r0(ld2 ld2Var) {
        if (ld2Var == null) {
            return;
        }
        ld2Var.i6 = this.i6;
        ld2Var.v6 = this.v6;
        ld2Var.k6 = this.k6;
        ld2Var.l6 = this.l6;
        ld2Var.m6 = this.m6;
        ld2Var.n6 = this.n6;
        ld2Var.o6 = this.o6;
        ld2Var.p6 = this.p6;
        ld2Var.q6 = this.q6;
        ld2Var.r6 = this.r6;
        ld2Var.s6 = this.s6;
        ld2Var.t6 = this.t6;
        ld2Var.w6 = this.w6;
        ld2Var.x6 = this.x6;
        ld2Var.y6 = this.y6;
        ld2Var.Z6 = this.Z6;
        ld2Var.a7 = this.a7;
        ld2Var.b7 = this.b7;
        ld2Var.c7 = this.c7;
        ld2Var.d7 = this.d7;
    }

    public final boolean r1(Canvas canvas) {
        boolean z = this.Ob;
        float f = 1.0f;
        ob9 ob9Var = this.O;
        if (z) {
            ob9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.Y4 || !m2()) {
            return false;
        }
        if (ob9Var.a > 0.0f) {
            x();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (ob9Var.a > 0.0f ? 1 : (ob9Var.a == 0.0f ? 0 : -1));
        sd2 sd2Var = this.yb;
        if (i <= 0 && sd2Var.x0 && this.M == null && !this.Ob) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + sd2Var.j0);
            if (sd2Var.h) {
                f = sd2Var.L1;
            }
            ob9Var.e(canvas, f);
            canvas.restore();
        } else {
            if (sd2Var.h) {
                f = sd2Var.L1;
            }
            ob9Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final void r2() {
        fd2 fd2Var = this.ib;
        if (fd2Var != null && fd2Var.g()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void r3() {
        this.B6 = true;
        this.C6 = 1000;
        this.E6 = System.currentTimeMillis();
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

    public final void s0(ld2 ld2Var) {
        rwa rwaVar;
        if (ld2Var != null && (rwaVar = ld2Var.ga) != null) {
            int i = (Integer) rwaVar.k.get(ld2Var);
            if (i == null) {
                i = 0;
            }
            this.ha = i;
            rwa rwaVar2 = this.ga;
            if (rwaVar2 != null) {
                rwaVar2.k.put(this, i);
            }
        }
    }

    public final void s1(Canvas canvas, vr9 vr9Var, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (vr9Var != null && f > 0.0f && vr9Var.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.o0, this.u0);
            vr9Var.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final boolean s2() {
        if (this.x4.a <= 0 && this.O.p) {
            e97 e97Var = this.T5;
            if (e97Var == null || !e97Var.t1) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void s3(byte[] bArr) {
        e97 e97Var = this.U5;
        if (e97Var == null) {
            e97Var = this.T5;
        }
        if (e97Var == null) {
            this.r3 = null;
            return;
        }
        f89 f89Var = this.r3;
        if (f89Var == null || !f89Var.f || !Arrays.equals(f89Var.g, bArr)) {
            this.r3 = new f89(this, e97Var.f1(), bArr);
        }
        this.B0 = true;
    }

    public void setAllowAssistant(boolean z) {
        this.N6 = z;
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
        if (this.wb) {
            this.xb = f;
            invalidate();
        } else {
            super.setAlpha(f);
        }
        w87 w87Var = this.M;
        if ((w87Var != null && (w87Var.c != 0 || w87Var.a != 0)) || ((this.y && !e97.R4(this.T5.k)) || this.T7 == null || this.U7 == null)) {
            w87 w87Var2 = this.M;
            if (w87Var2 != null) {
                int i = w87Var2.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return;
                }
            }
            this.O.getClass();
        }
        invalidate();
    }

    public void setAnimationOffsetX(float f) {
        if (this.Ad != f) {
            this.Ad = f;
            e4();
        }
    }

    public void setAvatar(e97 e97Var) {
        if (e97Var != null) {
            if (!this.J6 && !g2()) {
                this.Ba = null;
                return;
            }
            Drawable drawable = e97Var.m2;
            ImageReceiver imageReceiver = this.D7;
            if (drawable != null) {
                imageReceiver.g0(drawable);
                return;
            }
            TLRPC.User user = this.za;
            pc0 pc0Var = this.E7;
            if (user != null) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                if (userProfilePhoto != null) {
                    this.Ba = userProfilePhoto.photo_small;
                } else {
                    this.Ba = null;
                }
                pc0Var.q(user);
                imageReceiver.V(this.za, pc0Var, null, rc6.e(360928), 1, false);
                return;
            }
            TLRPC.Chat chat = this.Aa;
            if (chat != null) {
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (chatPhoto != null) {
                    this.Ba = chatPhoto.photo_small;
                } else {
                    this.Ba = null;
                }
                if (chat.signature_profiles && e97.B0(e97Var.k) != 1271266957) {
                    long n = uh3.n(e97Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = e97Var.K1;
                    if (i >= 0) {
                        TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(n));
                        pc0Var.q(X1);
                        imageReceiver.U(X1, pc0Var, null);
                        return;
                    }
                    TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-n));
                    pc0Var.p(M0);
                    imageReceiver.U(M0, pc0Var, null);
                    return;
                }
                pc0Var.p(this.Aa);
                imageReceiver.U(this.Aa, pc0Var, null);
            } else if (e97Var.r4()) {
                TLRPC.Photo photo = e97Var.V0;
                if (photo != null) {
                    imageReceiver.d0(lr5.i(ze4.x(photo.sizes, pl.M(50.0f), false, null, true), e97Var.V0), "50_50", pc0Var, null, null, 0);
                }
            } else {
                this.Ba = null;
                pc0Var.j(e97Var.a1(), null, null, null);
                imageReceiver.d0(null, null, pc0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.setBackgroundTopY(boolean):void");
    }

    public void setDelegate(fd2 fd2Var) {
        this.ib = fd2Var;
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
        if (this.T8 != z) {
            this.T8 = z;
            boolean z2 = this.e6;
            this.e6 = true;
            invalidate();
            this.e6 = z2;
        }
    }

    public void setHighlighted(boolean z) {
        if (this.A6 != z) {
            this.A6 = z;
            if (z) {
                this.r3 = null;
                this.B6 = false;
                this.C6 = 0;
            } else {
                this.E6 = System.currentTimeMillis();
                this.B6 = true;
                this.C6 = 300;
            }
            Y3();
            if (this.F4) {
                this.H4.o = A2();
            } else {
                this.G4.p = A2();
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
        u51 u51Var = this.H2;
        if (u51Var == null) {
            u51Var = new u51(this);
            this.H2 = u51Var;
        }
        this.G2 = z;
        u51Var.c(z);
    }

    public void setInvalidateListener(Runnable runnable) {
        this.Uc = runnable;
    }

    public void setInvalidateSpoilersParent(boolean z) {
        this.n0 = z;
    }

    public void setInvalidatesParent(boolean z) {
        this.e6 = z;
    }

    public void setIsUpdating(boolean z) {
        this.P0 = true;
    }

    public void setMessageObjectInternal(defpackage.e97 r68) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.setMessageObjectInternal(e97):void");
    }

    public void setOverrideInvalidate(Runnable runnable) {
        this.Tc = runnable;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        Y3();
        if (this.F4) {
            this.H4.o = A2();
        } else {
            this.G4.p = A2();
        }
        invalidate();
    }

    public void setResourcesProvider(hvb hvbVar) {
        this.gc = hvbVar;
        RadialProgress2 radialProgress2 = this.Q0;
        if (radialProgress2 != null) {
            radialProgress2.F = hvbVar;
        }
        RadialProgress2 radialProgress22 = this.R0;
        if (radialProgress22 != null) {
            radialProgress22.F = hvbVar;
        }
        av9 av9Var = this.g3;
        if (av9Var != null) {
            av9Var.n = hvbVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.Cd = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        tg4.a(this, z);
    }

    public void setScrimReaction(Integer num) {
        this.O.z = num;
    }

    public void setSelectedBackgroundProgress(float f) {
        this.pb = f;
        invalidate();
    }

    public void setShowTopic(boolean z) {
        if (this.bd != z) {
            this.bd = z;
            r2();
            invalidate();
        }
    }

    public void setSlidingOffset(float f) {
        if (this.zd != f) {
            this.zd = f;
            e4();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.jc;
            if (i >= arrayList.size()) {
                break;
            }
            ((swa) arrayList.get(i)).invalidateSelf();
            i++;
        }
        c97 c97Var = this.p3;
        if (c97Var != null && c97Var.f != null) {
            for (int i2 = 0; i2 < this.p3.f.size(); i2++) {
                b97 b97Var = (b97) this.p3.f.get(i2);
                for (int i3 = 0; i3 < b97Var.y.size(); i3++) {
                    ((swa) b97Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            for (int i4 = 0; i4 < getMessageObject().B2.size(); i4++) {
                b97 b97Var2 = (b97) getMessageObject().B2.get(i4);
                for (int i5 = 0; i5 < b97Var2.y.size(); i5++) {
                    ((swa) b97Var2.y.get(i5)).invalidateSelf();
                }
            }
        }
    }

    public void setTimeAlpha(float f) {
        this.n4 = f;
    }

    @Override
    public void setTranslationX(float f) {
        super.setTranslationX(f);
    }

    public final void t0(ld2 ld2Var) {
        ld2Var.E3(this.Gc, this.Ic, this.Jc, this.Kc, this.Lc, this.L0, this.M0, this.tb, this.ub, this.Hc);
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
        if (this.Pb) {
            f = pl.M(4.0f);
        } else {
            f = 0.0f;
        }
        if (MediaController.z().H(this.T5) && MediaController.z().G()) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.Xb) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f11 = this.Rb;
        if (z) {
            if (f11 != 1.0f) {
                float f12 = f11 + 0.07272727f;
                this.Rb = f12;
                if (f12 > 1.0f) {
                    this.Rb = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f11 != 0.0f) {
            float f13 = f11 - 0.10666667f;
            this.Rb = f13;
            if (f13 < 0.0f) {
                this.Rb = 0.0f;
            } else {
                invalidate();
            }
        }
        float f14 = this.Sb;
        if (z2) {
            if (f14 != 1.0f) {
                float f15 = f14 + 0.10666667f;
                this.Sb = f15;
                if (f15 > 1.0f) {
                    this.Sb = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f14 != 0.0f) {
            float f16 = f14 - 0.10666667f;
            this.Sb = f16;
            if (f16 < 0.0f) {
                this.Sb = 0.0f;
            } else {
                invalidate();
            }
        }
        if (z) {
            f2 = pl.H.getInterpolation(this.Rb);
        } else {
            f2 = this.Rb;
        }
        sd2 sd2Var = this.yb;
        if (sd2Var.l2) {
            boolean z3 = this.Pb;
            float f17 = sd2Var.L1;
            if (!z3) {
                f17 = 1.0f - f17;
            }
            f = pl.M(4.0f) * f17;
        }
        float M = (pl.M(16.0f) * f2) + f;
        int i2 = (this.Rb > 0.0f ? 1 : (this.Rb == 0.0f ? 0 : -1));
        vl vlVar = this.U0;
        if (i2 > 0) {
            float f18 = vlVar.N0 / 2.0f;
            du9 du9Var = lvb.um;
            if (du9Var == null) {
                du9Var = new du9((byte) 1, false);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, mo2.o(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                du9Var.b = radialGradient;
                Paint paint = new Paint();
                du9Var.c = paint;
                du9Var.d = new Matrix();
                paint.setShader(radialGradient);
                lvb.um = du9Var;
            }
            float r = vlVar.r();
            float s = vlVar.s();
            float f19 = this.Rb;
            Paint paint2 = (Paint) du9Var.c;
            f5 = 255.0f;
            Matrix matrix = (Matrix) du9Var.d;
            f3 = 2.0f;
            f4 = 0.10666667f;
            if (((int) r) + (((int) s) << 12) + (((int) f18) << 24) != 0) {
                matrix.reset();
                float f20 = f18 / 100.0f;
                matrix.setTranslate(r, s);
                matrix.preScale(f20, f20);
                ((RadialGradient) du9Var.b).setLocalMatrix(matrix);
            }
            paint2.setAlpha((int) (f19 * 255.0f));
            canvas.drawCircle(r, s, f18, paint2);
        } else {
            f3 = 2.0f;
            f4 = 0.10666667f;
            f5 = 255.0f;
        }
        float O = pl.O(1.5f) + vlVar.L0 + M;
        float O2 = pl.O(1.5f) + vlVar.M0 + M;
        float w = (vlVar.w() - pl.O(1.5f)) - M;
        float x = (vlVar.x() - pl.O(1.5f)) - M;
        RectF rectF = this.f4;
        rectF.set(O, O2, w, x);
        if (this.Qb == 1.0f && (this.R1 || getVideoTranscriptionProgress() <= 0.0f)) {
            i = -1;
        } else {
            int alpha = lvb.k2.getAlpha();
            Paint paint3 = lvb.k2;
            float f21 = this.Qb;
            if (!this.R1) {
                f6 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f6 = 1.0f;
            }
            paint3.setAlpha((int) (f21 * f6 * alpha));
            i = alpha;
        }
        hmc hmcVar = this.ec;
        if (hmcVar != null && hmcVar.j) {
            float f22 = vlVar.L0;
            float f23 = vlVar.M0;
            hmcVar.setBounds((int) f22, (int) f23, (int) (f22 + vlVar.N0), (int) (f23 + vlVar.O0));
            this.ec.draw(canvas);
        }
        int alpha2 = lvb.k2.getAlpha();
        float strokeWidth = lvb.k2.getStrokeWidth();
        if (this.Qb == 1.0f) {
            f7 = this.T5.b0;
        } else {
            f7 = this.ac;
        }
        if (f2 > 0.0f) {
            float width = rectF.width() / f3;
            lvb.k2.setStrokeWidth((0.5f * strokeWidth * this.Rb) + strokeWidth);
            lvb.k2.setAlpha((int) (alpha2 * this.Rb * 0.3f));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, lvb.k2);
            lvb.k2.setAlpha(alpha2);
            double d = ((-360.0f) * f7) + 180.0f;
            f8 = 0.0f;
            float f24 = f2;
            double d2 = width;
            this.Vb = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
            this.Wb = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            lvb.m2.setColor(-1);
            Paint paint4 = lvb.m2;
            float min = Math.min(1.0f, f24) * f5;
            if (!this.R1) {
                f10 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f10 = 1.0f;
            }
            paint4.setAlpha((int) (min * f10));
            canvas.drawCircle(this.Vb, this.Wb, (pl.M(3.0f) * this.Sb) + (pl.M(5.0f) * f24) + pl.M(3.0f), lvb.m2);
        } else {
            f8 = 0.0f;
        }
        float f25 = this.Zb;
        if (f25 != f8) {
            float f26 = f25 - f4;
            this.Zb = f26;
            if (f26 < f8) {
                f9 = f8;
                this.Zb = f9;
            } else {
                f9 = f8;
                invalidate();
            }
        } else {
            f9 = f8;
        }
        if (this.Zb != f9) {
            if (i == -1) {
                i = lvb.k2.getAlpha();
            }
            float f27 = alpha2;
            lvb.k2.setAlpha((int) ((1.0f - this.Zb) * f27));
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, lvb.k2);
            lvb.k2.setAlpha((int) (f27 * this.Zb));
            canvas.drawArc(rectF, -90.0f, this.Yb * 360.0f, false, lvb.k2);
            i = i;
        } else {
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, lvb.k2);
        }
        if (i != -1) {
            lvb.k2.setAlpha(i);
        }
        lvb.k2.setStrokeWidth(strokeWidth);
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
        e97 e97Var = this.U5;
        if (e97Var == null) {
            e97Var = this.T5;
        }
        this.B0 = false;
        ArrayList arrayList = this.A4;
        if (e97Var != null && e97Var.k.message != null && characterStyle != null) {
            if (this.p3 != null && !TextUtils.isEmpty(e97Var.z)) {
                CharSequence charSequence = e97Var.z;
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
                        for (int i6 = 0; i6 < this.p3.f.size(); i6++) {
                            b97 b97Var = (b97) this.p3.f.get(i6);
                            if (i4 >= b97Var.n && i4 < b97Var.r) {
                                this.A0 = i6;
                                this.B0 = false;
                                j3();
                                try {
                                    oa6 c3 = c3();
                                    c3.d(b97Var.e, i4, 0.0f);
                                    b97Var.e.getSelectionPath(i4, i3, c3);
                                    if (i3 >= b97Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.p3.f.size(); i7++) {
                                            b97 b97Var2 = (b97) this.p3.f.get(i7);
                                            int i8 = b97Var2.r - b97Var2.n;
                                            oa6 c32 = c3();
                                            c32.d(b97Var2.e, 0, b97Var2.w);
                                            b97Var2.e.getSelectionPath(0, i3 - b97Var2.n, c32);
                                            if (i3 < (b97Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    ef4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = e97Var.v;
            if ((charSequence2 instanceof Spanned) && e97Var.B2 != null) {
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
                    for (int i10 = 0; i10 < e97Var.B2.size(); i10++) {
                        b97 b97Var3 = (b97) e97Var.B2.get(i10);
                        if (i2 >= b97Var3.n && i2 < b97Var3.r) {
                            this.A0 = i10;
                            this.B0 = false;
                            j3();
                            try {
                                oa6 c33 = c3();
                                c33.d(b97Var3.e, i2, 0.0f);
                                b97Var3.e.getSelectionPath(i2, i, c33);
                                if (i >= b97Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < e97Var.B2.size(); i11++) {
                                        b97 b97Var4 = (b97) e97Var.B2.get(i11);
                                        int i12 = b97Var4.r - b97Var4.n;
                                        oa6 c34 = c3();
                                        c34.d(b97Var4.e, 0, b97Var4.w);
                                        b97Var4.e.getSelectionPath(0, i - b97Var4.n, c34);
                                        if (i < (b97Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                ef4.g(e2, true);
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
        if (this.n7 == null) {
            this.n7 = new ImageReceiver[3];
            this.o7 = new pc0[3];
            this.p7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.n7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.n7[i].q0(pl.M(12.0f));
                    this.o7[i] = new pc0((hvb) null);
                    this.o7[i].s(pl.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void u1(Canvas canvas, Integer num, float f, boolean z) {
        w87 w87Var = this.M;
        if (w87Var != null) {
            int i = w87Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        ob9 ob9Var = this.O;
        ob9Var.getClass();
        ob9Var.A = f;
        ob9Var.B = z;
        ob9Var.d(canvas, this.yb.L1, num);
    }

    public final boolean u2() {
        z87 z87Var;
        if (v2() && (z87Var = this.L) != null && this.M != null && !z87Var.b && !z87Var.i) {
            return true;
        }
        return false;
    }

    public final void u3(int i) {
        e97 e97Var = this.U5;
        if (e97Var == null) {
            e97Var = this.T5;
        }
        if (e97Var == null) {
            this.r3 = null;
            return;
        }
        f89 f89Var = this.r3;
        if (f89Var == null || !f89Var.e || f89Var.c != (-i)) {
            this.r3 = new f89(this, e97Var.f1(), i);
        }
        this.B0 = true;
    }

    public final boolean v() {
        if (this.T5.u2() && !this.T5.O0 && this.ca == 0.0f && this.V0.n() != null) {
            return false;
        }
        return true;
    }

    public final int v0(int i, e97 e97Var) {
        TLRPC.Document F0;
        TLRPC.WebPage webPage;
        boolean z;
        int i2;
        uc2 uc2Var;
        uc2 uc2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = e97Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            F0 = messageMedia.document;
            this.N1 = F0;
        } else if (e97Var.D == 0) {
            TLRPC.MessageMedia o1 = e97.o1(e97Var.k);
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
            this.N1 = F0;
        } else {
            F0 = e97Var.F0();
            this.N1 = F0;
        }
        int i4 = 0;
        if (F0 != null) {
            double d = 0.0d;
            if (e97.Q4(F0)) {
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
                Typeface typeface = pl.a;
                lvb.N2.measureText("00:00");
                this.Y6 = i3 - pl.M(18.0f);
                Z2(e97Var);
                int M = pl.M(174.0f) + this.Q9;
                if (!this.R1) {
                    this.e7 = Math.min(i3, M + ((int) Math.ceil(lvb.N2.measureText(pl.h0((int) d, true, false)))));
                }
                this.H4.m = e97Var;
                return 0;
            } else if (e97.K4(this.N1)) {
                this.M1 = (byte) 4;
                if (!e97Var.n5()) {
                    X3();
                    String j0 = pl.j0(this.N1.size, false, false);
                    this.i3 = (int) Math.ceil(lvb.C2.measureText(j0));
                    this.h3 = new StaticLayout(j0, lvb.C2, this.i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (e97.K3(this.N1)) {
                F1();
                this.M1 = (byte) 5;
                int M2 = i3 - pl.M(92.0f);
                if (M2 < 0) {
                    M2 = pl.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(e97Var.z1(true).replace('\n', ' '), lvb.O2, i6 - pl.M(12.0f), truncateAt);
                uc2 uc2Var3 = this.N4;
                TextPaint textPaint = lvb.O2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                uc2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.N4.d.getLineCount() > 0) {
                    this.N4.e = -((int) Math.ceil(uc2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.N4.d.getLineWidth(0);
                    if (pl.M(104.0f) + lineWidth > this.e7) {
                        this.e7 = pl.M(104.0f) + lineWidth;
                    }
                }
                this.N4.f = new StaticLayout(TextUtils.ellipsize(e97Var.x1(true).replace('\n', ' '), lvb.P2, i6, truncateAt), lvb.P2, i6, alignment, 1.0f, 0.0f, false);
                if (this.N4.f.getLineCount() > 0) {
                    this.N4.g = -((int) Math.ceil(uc2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.N4.f.getLineWidth(0);
                    if (pl.M(104.0f) + lineWidth2 > this.e7) {
                        this.e7 = pl.M(104.0f) + lineWidth2;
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
                int ceil = (int) Math.ceil(lvb.N2.measureText(pl.l0(i7, i7)));
                this.Y6 = this.e7 - pl.M(28.0f);
                return ceil;
            } else if (e97.t3(this.N1, e97Var.A2())) {
                this.M1 = (byte) 2;
                if (!e97Var.n5()) {
                    String M0 = ag6.M0(2131753956, "AttachGif");
                    this.F3 = (int) Math.ceil(lvb.C2.measureText(M0));
                    TextPaint textPaint2 = lvb.C2;
                    int i8 = this.F3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.A3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = pl.j0(this.N1.size, false, false);
                    this.i3 = (int) Math.ceil(lvb.C2.measureText(j02));
                    this.h3 = new StaticLayout(j02, lvb.C2, this.i3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.N1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.N1.mime_type.toLowerCase().startsWith("video/mp4"))) || e97.X2(this.N1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.O1 = z;
                if (!z) {
                    i3 += pl.M(30.0f);
                }
                int i9 = i3;
                this.M1 = (byte) 1;
                String C = ze4.C(this.N1);
                if (C.length() == 0) {
                    C = ag6.M0(2131753960, "AttachDocument");
                }
                StaticLayout c = u7b.c(C, lvb.G2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
                this.h3 = c;
                this.j3 = Integer.MIN_VALUE;
                if (c != null && c.getLineCount() > 0) {
                    int i10 = 0;
                    for (int i11 = 0; i11 < this.h3.getLineCount(); i11++) {
                        i10 = Math.max(i10, (int) Math.ceil(this.h3.getLineWidth(i11)));
                        this.j3 = Math.max(this.j3, (int) Math.ceil(-this.h3.getLineLeft(i11)));
                    }
                    i2 = Math.min(i9, i10);
                } else {
                    this.j3 = 0;
                    i2 = i9;
                }
                int min = Math.min(i9 - pl.M(30.0f), (int) Math.ceil(lvb.C2.measureText("000.0 mm / ".concat(pl.j0(this.N1.size, false, false)))));
                this.F3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(pl.j0(this.N1.size, false, false) + " " + ze4.B(this.N1), lvb.C2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.F3 < 0) {
                        this.F3 = pl.M(10.0f);
                    }
                    this.A3 = new StaticLayout(ellipsize2, lvb.C2, this.F3 + pl.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                if (this.O1) {
                    this.h4 = ze4.x(e97Var.p0, 320, false, null, false);
                    this.i4 = ze4.x(e97Var.p0, 40, false, null, false);
                    if (this.T5.y3() || (os3.q(this.d6).l() & 1) == 0) {
                        this.h4 = null;
                    }
                    TLRPC.PhotoSize photoSize2 = this.h4;
                    if (photoSize2 != null && photoSize2 != this.i4) {
                        BitmapDrawable bitmapDrawable = this.T5.I1;
                        if (bitmapDrawable != null) {
                            this.i4 = null;
                            this.j4 = bitmapDrawable;
                        }
                        photoSize = photoSize2;
                    } else {
                        this.h4 = null;
                        vl vlVar = this.U0;
                        vlVar.G0 = true;
                        vlVar.H0 = true;
                    }
                    this.k4 = "86_86_b";
                    this.U0.Z(lr5.f(photoSize, e97Var.n0), "86_86", lr5.f(this.i4, e97Var.n0), this.k4, this.j4, 0L, null, e97Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void v1(pu1 pu1Var, Canvas canvas, int i, Integer num, float f) {
        w87 w87Var = this.M;
        if (w87Var != null) {
            int i2 = w87Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        ob9 ob9Var = this.O;
        ob9Var.getClass();
        ob9Var.A = f;
        ob9Var.f(pu1Var, canvas, i, num);
    }

    public final boolean v2() {
        e97 e97Var;
        if (w2() && (e97Var = this.T5) != null && !e97Var.P3()) {
            return true;
        }
        return false;
    }

    public final void v3(String str) {
        w3(false, -1, str, false);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        fg0 fg0Var;
        xn8 xn8Var;
        jn8 jn8Var;
        gd2 gd2Var;
        gd2 gd2Var2;
        gd2 gd2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.J2;
            if (drawable != drawableArr[0] && drawable != this.B3 && drawable != drawableArr[1]) {
                od2 od2Var = this.Y0;
                if (od2Var != null) {
                    fg0Var = od2Var.x;
                } else {
                    fg0Var = null;
                }
                if (drawable == fg0Var || drawable == this.Y2 || drawable == this.ab || ((drawable != null && (((gd2Var = this.xc) != null && drawable == gd2Var.k) || (((gd2Var2 = this.yc) != null && drawable == gd2Var2.k) || ((gd2Var3 = this.ed) != null && drawable == gd2Var3.k)))) || ((this.O != null && (drawable instanceof un)) || (drawable instanceof gf6)))) {
                    return true;
                }
                rd2 rd2Var = this.x2;
                if (rd2Var == null || (jn8Var = rd2Var.l) == null || (drawable != jn8Var && drawable != jn8Var.a)) {
                    ArrayList arrayList = this.T4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        kd2 kd2Var = (kd2) obj;
                        if (kd2Var.w != drawable && ((xn8Var = kd2Var.x) == null || (drawable != xn8Var && drawable != xn8Var.a && drawable != xn8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.w():void");
    }

    public final void w1(Canvas canvas, RectF rectF, float f) {
        String str;
        x();
        if (this.X8) {
            str = "paintChatActionBackgroundSelected";
        } else {
            str = "paintChatActionBackground";
        }
        canvas.drawRoundRect(rectF, f, f, c2(str));
        if (i2()) {
            canvas.drawRoundRect(rectF, f, f, lvb.h2);
        }
    }

    public final boolean w2() {
        e97 e97Var = this.T5;
        if (e97Var != null) {
            return e97Var.Q2();
        }
        return lvb.g1(this.gc);
    }

    public final boolean w3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.w3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final void x() {
        y(getX(), this.rb, getMeasuredWidth(), this.sb);
    }

    public final void x0() {
        float f;
        float f2;
        int i;
        int measureText;
        boolean z;
        if (this.u2) {
            B0(0);
        }
        if (this.u2 && this.r2 == null) {
            this.D2 = pl.M(33.0f);
            CharSequence charSequence = this.z2;
            if (charSequence == null) {
                byte b = this.y2;
                if (b == 12) {
                    charSequence = ag6.M0(2131747482, null);
                } else if (b == 1) {
                    charSequence = ag6.M0(2131747486, null);
                } else if (b == 29) {
                    charSequence = ag6.M0(2131747483, null);
                } else if (b == 13) {
                    charSequence = ag6.M0(2131745273, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = ag6.M0(2131747460, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = ag6.M0(2131747490, null);
                } else if (b == 10) {
                    charSequence = ag6.M0(2131747487, null);
                } else if (b == 2) {
                    charSequence = ag6.M0(2131747474, null);
                } else if (b == 3) {
                    charSequence = ag6.M0(2131747461, null);
                } else if (b == 5) {
                    charSequence = ag6.M0(2131743149, null);
                } else if (b == 6) {
                    charSequence = ag6.M0(2131747488, null);
                } else if (b == 7) {
                    charSequence = ag6.M0(2131747458, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = ag6.M0(2131742960, null);
                    } else if (b == 14) {
                        charSequence = ag6.M0(2131743151, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = ag6.M0(2131752891, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = ag6.M0(2131747463, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = ag6.M0(2131743134, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = ag6.M0(2131753331, null);
                        } else if (b == 20) {
                            charSequence = ag6.M0(2131747478, null);
                        } else if (b == 21) {
                            charSequence = ag6.M0(2131754215, null);
                        } else if (b == 23) {
                            charSequence = ag6.M0(2131747459, null);
                        } else if (b == 24) {
                            charSequence = ag6.M0(2131747481, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.Ld;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.d6).getCurrentTime()) {
                                    charSequence = ag6.M0(2131747475, null);
                                    z = false;
                                } else {
                                    if (this.Ld.sold_out) {
                                        charSequence = ag6.M0(2131747476, null);
                                    } else {
                                        charSequence = ag6.M0(2131747477, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new no2(2131231122, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = ag6.M0(2131747457, null);
                            }
                        } else if (b == 27) {
                            charSequence = ag6.M0(2131748826, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = ag6.M0(2131743150, null);
                        } else {
                            charSequence = ag6.M0(2131748939, null);
                        }
                    } else {
                        charSequence = ag6.M0(2131753601, null);
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) e97.o1(this.T5.k).webpage;
                    if (tL_webPage != null && tL_webPage.url.contains("voicechat=")) {
                        charSequence = ag6.M0(2131742959, null);
                    } else {
                        charSequence = ag6.M0(2131742960, null);
                    }
                }
            }
            if (this.T5.r4() && this.e7 < (measureText = (int) (lvb.M2.measureText(charSequence, 0, charSequence.length()) + pl.M(75.0f)))) {
                this.e7 = measureText;
            }
            int M = this.e7 - pl.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, lvb.M2, M, TextUtils.TruncateAt.END), lvb.M2, pl.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            int i2 = this.e7;
            byte b2 = this.y2;
            if (b2 != 82 && b2 != 81 && b2 != 80 && b2 != 84 && b2 != 83) {
                f2 = 34.0f;
            } else {
                f2 = 13.0f;
            }
            this.D2 = i2 - pl.M(f2);
            int M2 = pl.M(46.0f) + this.v0;
            this.v0 = M2;
            if (this.T5.D == 12) {
                this.v0 = pl.M(14.0f) + M2;
            }
            if (this.T5.r4()) {
                this.v0 = pl.M(2.0f) + this.v0;
            }
            StaticLayout staticLayout2 = this.r2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.D2 - Math.ceil(this.r2.getLineWidth(0)))) / 2;
                if (this.y2 == 0) {
                    i = pl.M(8.0f);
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

    public final void x1(Canvas canvas, boolean z) {
        float f;
        float f2;
        boolean z2;
        int i;
        float f3;
        float M;
        float f4;
        z87 z87Var;
        if ((!this.T8 || z) && this.U8 != 0) {
            w87 w87Var = this.M;
            if (w87Var == null || (z87Var = this.L) == null || !z87Var.i || w87Var.h) {
                boolean P3 = this.T5.P3();
                sd2 sd2Var = this.yb;
                if (P3) {
                    float M2 = sd2Var.j1 - pl.M(40.0f);
                    this.g9 = M2;
                    z87 z87Var2 = this.L;
                    if (z87Var2 != null) {
                        this.g9 = (z87Var2.m.e - this.Ad) + M2;
                    }
                } else {
                    float M3 = pl.M(8.0f) + sd2Var.k1;
                    this.g9 = M3;
                    z87 z87Var3 = this.L;
                    if (z87Var3 != null) {
                        this.g9 = (z87Var3.m.g - this.Ad) + M3;
                    }
                    if (v2()) {
                        this.g9 = Math.min(this.g9, getCompactRight() - pl.M(32.0f));
                    }
                }
                float f5 = 0.0f;
                if (this.U8 == 4) {
                    this.h9 = pl.M(6.0f);
                } else {
                    float M4 = (this.h7 + sd2Var.j0) - pl.M(41.0f);
                    this.h9 = M4;
                    e97 e97Var = this.T5;
                    if (e97Var.D == 19 && e97Var.v2 < this.R9) {
                        M4 -= pl.M(22.0f);
                        this.h9 = M4;
                    }
                    z87 z87Var4 = this.L;
                    if (z87Var4 != null) {
                        y87 y87Var = z87Var4.m;
                        float f6 = M4 + y87Var.h;
                        this.h9 = f6;
                        if (y87Var.j) {
                            this.h9 = f6 - getTranslationY();
                        }
                    }
                    if (this.T5.P5()) {
                        ob9 ob9Var = this.O;
                        ob9Var.getClass();
                        if (this.Ob) {
                            this.h9 -= (1.0f - getVideoTranscriptionProgress()) * ob9Var.i(sd2Var.L1);
                        } else if (ob9Var.a > 0.0f) {
                            this.h9 -= ob9Var.i(sd2Var.L1);
                        }
                    }
                }
                if (this.U8 != 4) {
                    float M5 = ((this.h7 + sd2Var.j0) - pl.M(32.0f)) / 2.0f;
                    if (this.h9 < M5) {
                        this.h9 = M5;
                    }
                }
                if (this.T5.D == 19) {
                    if (this.U8 == 3 && this.q7 != null) {
                        this.h9 = pl.M(18.0f);
                    } else {
                        this.h9 = 0.0f;
                    }
                }
                if (!this.T5.P3() && this.Ob && !this.R1) {
                    if (this.J6) {
                        M = (pl.d3(this.a7, w2()) - pl.u) * 0.7f;
                    } else {
                        M = pl.M(50.0f);
                    }
                    if (this.Pb) {
                        f4 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f4 = 0.0f;
                    }
                    if (this.Pb) {
                        f5 = pl.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (sd2Var.l2) {
                        boolean z3 = this.Pb;
                        float f7 = sd2Var.L1;
                        if (!z3) {
                            f7 = 1.0f - f7;
                        }
                        f4 = (1.0f - getVideoTranscriptionProgress()) * f7 * M;
                        boolean z4 = this.Pb;
                        float f8 = sd2Var.L1;
                        if (!z4) {
                            f8 = 1.0f - f8;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f8 * pl.M(28.0f);
                    }
                    this.g9 -= f4;
                    this.h9 -= f5;
                    if (v2()) {
                        float compactRight = getCompactRight() - pl.M(32.0f);
                        this.g9 = pl.T1(Math.min(this.U0.w() + pl.M(8.0f), compactRight), Math.min(this.g9 + f4, compactRight), getVideoTranscriptionProgress());
                    }
                }
                this.V8 = true;
                if (this.U8 == 3) {
                    if (!this.y || e97.R4(this.T5.k)) {
                        U0(canvas, 1.0f);
                    }
                } else if (!bua.p0) {
                    float f9 = this.g9;
                    float f10 = this.h9;
                    float M6 = pl.M(32.0f) + f9;
                    float f11 = this.h9;
                    if (this.W8 == 5) {
                        f = 64.0f;
                    } else {
                        f = 32.0f;
                    }
                    RectF rectF = this.f4;
                    rectF.set(f9, f10, M6, f11 + pl.M(f));
                    if (rectF.right >= getMeasuredWidth()) {
                        this.V8 = false;
                        return;
                    }
                    int i2 = (int) ((1.0f - this.E.e) * 255.0f);
                    if (i2 != 255) {
                        float f12 = this.g9;
                        f2 = 32.0f;
                        z2 = false;
                        i = canvas.saveLayerAlpha(f12, this.h9, pl.M(32.0f) + f12, this.h9 + pl.M(64.0f), i2);
                    } else {
                        f2 = 32.0f;
                        z2 = false;
                        i = -1;
                    }
                    x();
                    String str = "paintChatActionBackground";
                    if (this.U8 == 4 && this.W8 == 5 && this.X8) {
                        Path path = this.c9;
                        if (path == null) {
                            this.c9 = new Path();
                        } else {
                            path.rewind();
                        }
                        Path path2 = this.d9;
                        if (path2 == null) {
                            this.d9 = new Path();
                        } else {
                            path2.rewind();
                        }
                        boolean z5 = z2;
                        if (this.e9 == null) {
                            float[] fArr = new float[8];
                            this.e9 = fArr;
                            f3 = 2.0f;
                            float M7 = pl.M(16.0f);
                            fArr[3] = M7;
                            fArr[2] = M7;
                            fArr[1] = M7;
                            fArr[z5 ? 1 : 0] = M7;
                        } else {
                            f3 = 2.0f;
                        }
                        if (this.f9 == null) {
                            this.f9 = r3;
                            float M8 = pl.M(16.0f);
                            float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                        }
                        RectF rectF2 = pl.P;
                        float f13 = this.g9;
                        rectF2.set(f13, this.h9, pl.M(f2) + f13, this.h9 + pl.M(f2));
                        Path path3 = this.c9;
                        float[] fArr3 = this.e9;
                        Path.Direction direction = Path.Direction.CW;
                        path3.addRoundRect(rectF2, fArr3, direction);
                        rectF2.set(this.g9, this.h9 + pl.M(f2), this.g9 + pl.M(f2), this.h9 + pl.M(64.0f));
                        this.d9.addRoundRect(rectF2, this.f9, direction);
                        byte b = this.a9;
                        Path path4 = this.c9;
                        if (b == 4) {
                            canvas.drawPath(path4, c2("paintChatActionBackgroundSelected"));
                            canvas.drawPath(this.d9, c2("paintChatActionBackground"));
                        } else {
                            canvas.drawPath(path4, c2("paintChatActionBackground"));
                            canvas.drawPath(this.d9, c2("paintChatActionBackgroundSelected"));
                        }
                    } else {
                        f3 = 2.0f;
                        float M9 = pl.M(16.0f);
                        float M10 = pl.M(16.0f);
                        if (this.X8) {
                            str = "paintChatActionBackgroundSelected";
                        }
                        canvas.drawRoundRect(rectF, M9, M10, c2(str));
                    }
                    if (i2()) {
                        canvas.drawRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), lvb.h2);
                    }
                    byte b2 = this.U8;
                    if (b2 == 2) {
                        Drawable b22 = b2("drawableGoIcon");
                        hg0.t(b22, (this.g9 + pl.M(16.0f)) - (b22.getIntrinsicWidth() / f3), (this.h9 + pl.M(16.0f)) - (b22.getIntrinsicHeight() / f3));
                        b22.draw(canvas);
                    } else {
                        float f14 = this.g9;
                        if (b2 == 4) {
                            int M11 = (int) (f14 + pl.M(16.0f));
                            int M12 = (int) (this.h9 + pl.M(16.0f));
                            Drawable b23 = b2("drawableCloseIcon");
                            int intrinsicWidth = b23.getIntrinsicWidth() / 2;
                            int intrinsicHeight = b23.getIntrinsicHeight() / 2;
                            b23.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                            hg0.t(b23, this.g9 + pl.M(4.0f), this.h9 + pl.M(4.0f));
                            canvas.save();
                            canvas.scale(0.65f, 0.65f, b23.getBounds().centerX(), b23.getBounds().centerY());
                            b23.draw(canvas);
                            canvas.restore();
                            if (this.W8 == 5) {
                                Drawable b24 = b2("drawableMoreIcon");
                                int intrinsicWidth2 = b24.getIntrinsicWidth() / 2;
                                int intrinsicHeight2 = b24.getIntrinsicHeight() / 2;
                                b24.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                                hg0.t(b24, this.g9 + pl.M(4.0f), this.h9 + pl.M(34.0f));
                                b24.draw(canvas);
                            }
                        } else {
                            int M13 = (int) (f14 + pl.M(16.0f));
                            int M14 = (int) (this.h9 + pl.M(16.0f));
                            Drawable b25 = b2("drawableShareIcon");
                            int intrinsicWidth3 = b25.getIntrinsicWidth() / 2;
                            int intrinsicHeight3 = b25.getIntrinsicHeight() / 2;
                            b25.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                            hg0.t(b25, this.g9 + pl.M(4.0f), this.h9 + pl.M(4.0f));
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
        e97 e97Var;
        int i;
        if (v2() && !this.F && (i = (e97Var = this.T5).D) != 16 && i != 27 && !e97Var.h3() && !this.T5.r4()) {
            e97 e97Var2 = this.T5;
            if (e97Var2.G != null || e97Var2.a1() != 0 || this.T5.k.post) {
                w87 w87Var = this.M;
                if (w87Var == null || (w87Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void x3(float f, float f2, float f3, float f4) {
        vl vlVar = this.U0;
        vlVar.i0(f, f2, f3, f4);
        byte b = this.M1;
        if (b != 4 && b != 2) {
            return;
        }
        this.P3 = (int) (vlVar.L0 + pl.M(8.0f));
        int M = (int) (vlVar.M0 + pl.M(8.0f));
        this.Q3 = M;
        int i = this.P3;
        int M2 = pl.M(24.0f) + this.Q3;
        this.R0.p(i, M, pl.M(24.0f) + i, M2);
        this.N3 = (int) cq1.y(vlVar.N0, pl.M(48.0f), 2.0f, f);
        int y = (int) cq1.y(vlVar.O0, pl.M(48.0f), 2.0f, vlVar.M0);
        this.O3 = y;
        int i2 = this.N3;
        int i3 = this.O3;
        this.Q0.p(i2, y, pl.M(48.0f) + i2, pl.M(48.0f) + i3);
    }

    public final void y(float f, float f2, int i, int i2) {
        hvb hvbVar = this.gc;
        int i3 = this.W;
        if (hvbVar != null) {
            hvbVar.c(f, f2 + i3 + this.g0 + this.i0, i, i2);
        } else {
            lvb.q(f, f2 + i3 + this.g0 + this.i0, i, i2);
        }
    }

    public final void y0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.y0(long, long):void");
    }

    public final void y1(Canvas canvas, Path path, float f, int i) {
        if (f <= 0.0f) {
            return;
        }
        RectF rectF = this.jd;
        path.computeBounds(rectF, false);
        float f2 = (0.25f * f) + 0.75f;
        canvas.save();
        canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
        this.kd.setColor(lvb.p1(f * 0.2f, i));
        this.kd.setPathEffect(oa6.c());
        canvas.drawPath(path, this.kd);
        canvas.restore();
    }

    public final boolean y2() {
        if (this.T5 != null && this.L == null && !this.E5 && x2() && H2()) {
            return true;
        }
        return false;
    }

    public final void y3(defpackage.e97 r116, defpackage.z87 r117, boolean r118, boolean r119, boolean r120, boolean r121) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld2.y3(e97, z87, boolean, boolean, boolean, boolean):void");
    }

    public final void z(int i, int i2, int i3) {
        int l1;
        boolean z;
        int i4;
        boolean z2;
        vr9 vr9Var;
        boolean z3;
        if (this.T5.r4()) {
            this.e7 = pl.M(31.0f) + i3;
        } else if (h4()) {
            this.e7 = pl.M(31.0f) + i3;
        } else {
            ob9 ob9Var = this.O;
            if (!ob9Var.p) {
                l1 = ob9Var.r;
            } else {
                l1 = this.T5.l1();
            }
            boolean z4 = false;
            if (!ob9Var.p) {
                if (i - l1 >= i2 && !this.T5.w2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.U1) {
                    this.v0 = pl.M(14.0f) + this.v0;
                }
            } else if ((this.v1 || ((!this.R1 || this.T5.r4()) && !h2() && !this.S1 && !this.T1 && !this.U1)) && i - l1 >= i2 && !this.T5.w2) {
                z = false;
            } else {
                z = true;
            }
            if (this.T5.G4()) {
                z = true;
            }
            if (ob9Var.p && (vr9Var = this.T5.y2) != null) {
                ArrayList arrayList = vr9Var.h;
                ArrayList arrayList2 = vr9Var.g;
                if (!arrayList2.isEmpty() && !vr9Var.d && !vr9Var.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((oq9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((rq9) a10.g(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            e97 e97Var = this.T5;
            if ((e97Var.F2 && ob9Var.p) || ((e97Var.J2 && ob9Var.p) || e97Var.w3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (ob9Var.p && R2() && !TextUtils.isEmpty(this.T5.z) && !this.w1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!y2()) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.v0 = pl.M(i4) + this.v0;
                    this.f7 = true;
                }
                int M = pl.M(31.0f) + Math.max(i3, l1);
                this.e7 = M;
                boolean P3 = this.T5.P3();
                int i6 = this.Q9;
                if (P3) {
                    i6 += pl.M(17.0f);
                }
                this.e7 = wx6.e(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - l1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.e7 = pl.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.e7 = pl.M(31.0f) + Math.max(i3, l1 + i2);
                }
            }
            if (v2()) {
                this.e7 = pl.M(31.0f) + i;
            }
        }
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
        e97 e97Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.M1 != 7 || ((e97Var = this.T5) != null && e97Var.g4())) {
            photoBottom = getPhotoBottom() + this.w0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.O.i(this.yb.L1) + pl.M(this.K ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - pl.M(8.5f);
        e97 e97Var2 = this.T5;
        float M4 = (e97Var2 == null || !e97Var2.N2()) ? 0.0f : pl.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            um7 um7Var = lvb.E3;
            if (J3()) {
                if (this.T5.Q5()) {
                    f5 = 1.0f;
                    v0 = lvb.v0(lvb.Zc, this.gc);
                    int i2 = this.g7;
                    f8 = z5 ? 24.0f : 22.0f;
                    um7Var.getClass();
                    f7 = 4.0f;
                    hg0.t(um7Var, ((i2 - pl.M(f8)) - pl.M(12.0f)) + M4, (M3 - pl.M(12.0f)) + f2);
                    um7Var.setAlpha((int) (this.n4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    v0 = lvb.v0(lvb.kd, this.gc);
                    int i3 = this.g7;
                    f8 = z5 ? 24.0f : 22.0f;
                    um7Var.getClass();
                    hg0.t(um7Var, ((i3 - pl.M(f8)) - pl.M(12.0f)) + M4, (M3 - pl.M(12.0f)) + f2);
                    um7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                v0 = lvb.v0(lvb.Eb, this.gc);
                um7Var.getClass();
                f6 = 18.5f;
                hg0.t(um7Var, (this.g7 - pl.M(18.5f)) - pl.M(12.0f), ((f3 - pl.M(8.5f)) - pl.M(12.0f)) + f2);
                um7Var.setAlpha((int) (f10 * 255.0f));
            }
            um7Var.a(v0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, um7Var.getBounds().centerX(), um7Var.getBounds().centerY());
            }
            um7Var.draw(canvas);
            um7Var.setAlpha(255);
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
            if (J3()) {
                if (z6) {
                    canvas.save();
                }
                if (this.T5.Q5()) {
                    drawable = b2("drawableMsgStickerCheck");
                    if (z) {
                        if (z6) {
                            canvas.translate(pl.M(4.8f) * (f5 - f4), 0.0f);
                        }
                        hg0.t(drawable, ((this.g7 - pl.M(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        hg0.t(drawable, ((this.g7 - pl.M(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.n4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * pl.M(4.8f), 0.0f);
                        }
                        hg0.t(lvb.F3, (this.g7 - pl.M(z5 ? 28.3f : 26.3f)) - lvb.F3.getIntrinsicWidth(), (M3 - lvb.F3.getIntrinsicHeight()) + f2);
                    } else {
                        hg0.t(lvb.F3, (this.g7 - pl.M(z5 ? 23.5f : 21.5f)) - lvb.F3.getIntrinsicWidth(), (M3 - lvb.F3.getIntrinsicHeight()) + f2);
                    }
                    lvb.F3.setAlpha((int) (this.n4 * 255.0f * f10));
                    drawable = lvb.F3;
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
                        canvas.translate((f5 - f4) * pl.M(f7), 0.0f);
                    }
                    b2 = b2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    hg0.t(b2, ((this.g7 - pl.M(22.5f)) - b2.getIntrinsicWidth()) + M4, ((f3 - pl.M((this.G || this.F) ? 9.0f : 8.0f)) - b2.getIntrinsicHeight()) + f2);
                } else {
                    b2 = b2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    hg0.t(b2, ((this.g7 - pl.M(f6)) - b2.getIntrinsicWidth()) + M4, ((f3 - pl.M((this.G || this.F) ? 9.0f : 8.0f)) - b2.getIntrinsicHeight()) + f2);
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
            if (J3()) {
                Drawable b22 = this.T5.Q5() ? b2("drawableMsgStickerHalfCheck") : lvb.G3;
                hg0.t(b22, ((this.g7 - pl.M(z5 ? 23.5f : 21.5f)) - b22.getIntrinsicWidth()) + M4, (M3 - b22.getIntrinsicHeight()) + f2);
                b22.setAlpha((int) (this.n4 * 255.0f * f10));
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
                hg0.t(b23, (this.g7 - pl.M(18.0f)) - b23.getIntrinsicWidth(), ((f3 - pl.M((this.G || this.F) ? 9.0f : 8.0f)) - b23.getIntrinsicHeight()) + f2);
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
            boolean J3 = J3();
            int i4 = this.g7;
            if (J3) {
                M = i4 - pl.M(34.5f);
                M2 = pl.M(26.5f);
            } else {
                M = i4 - pl.M(32.0f);
                if (!this.G && !this.F) {
                    f11 = 21.0f;
                }
                M2 = pl.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.f4;
            rectF.set((int) (M + M4), f12, pl.M(14.0f) + i, pl.M(14.0f) + f12);
            int alpha = lvb.b2.getAlpha();
            lvb.b2.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, pl.M(f5), pl.M(f5), lvb.b2);
            lvb.b2.setAlpha(alpha);
            hg0.t(lvb.j4, pl.M(6.0f) + i, f12 + pl.M(2.0f));
            lvb.j4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, lvb.j4.getBounds().centerX(), lvb.j4.getBounds().centerY());
            }
            lvb.j4.draw(canvas);
            lvb.j4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final boolean z2(e97 e97Var) {
        int i = e97.o1(this.T5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.d6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - e97Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - e97Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public void z3(e97 e97Var, z87 z87Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.O0) {
            y3(e97Var, z87Var, z, z2, z3, z4);
            return;
        }
        this.U5 = e97Var;
        this.V5 = z87Var;
        this.X5 = z;
        this.W5 = z2;
        this.Y5 = z3;
        this.Z5 = z4;
    }

    @Override
    public final void J(float f, int i) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }

    @Override
    public void invalidate(int i, int i2, int i3, int i4) {
        fd2 fd2Var;
        if (this.T5 != null) {
            Runnable runnable = this.Tc;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Uc;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate(i, i2, i3, i4);
            if (this.e6 && getParent() != null) {
                ((View) getParent()).invalidate(((int) getX()) + i, ((int) getY()) + i2, ((int) getX()) + i3, ((int) getY()) + i4);
            }
            if (!this.mc || (fd2Var = this.ib) == null) {
                return;
            }
            fd2Var.d();
        }
    }

    public void setBackgroundTopY(int i) {
        int i2;
        int i3;
        d87 d87Var = this.O6;
        int i4 = this.L0;
        int i5 = this.M0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = pl.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.N0;
                d87Var.p((int) (i + f), i3, i2, (int) f, this.tb, this.ub, this.F, (this.G && this.yb.A0 == 1.0f) ? false : true);
                d87Var.u = j2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.N0;
        d87Var.p((int) (i + f2), i3, i2, (int) f2, this.tb, this.ub, this.F, (this.G && this.yb.A0 == 1.0f) ? false : true);
        d87Var.u = j2();
    }

    public ld2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
