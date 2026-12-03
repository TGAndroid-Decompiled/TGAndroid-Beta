package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ImageSpan;
import android.text.style.URLSpan;
import android.util.Pair;
import android.util.Property;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Comparator$CC;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
import org.telegram.ui.p;
public class cw1 extends e implements as7, ml3, sg6, t42, m02, xn4, uu5, ta4 {
    public static int Hd = 22;
    public static float Id = 1.4f;
    public static int Jd = 10;
    public static Pattern Kd;
    public static Pattern Ld;
    public static Pattern Md;
    public static final int[] Nd = {es7.x, es7.y, es7.z, es7.A, es7.Z, es7.C0, es7.t0, es7.W0, es7.e1, es7.T1, es7.F, es7.s, es7.U, es7.E0, es7.F0, es7.C4, es7.h3, es7.s4, es7.K};
    public static boolean Od = false;
    public static final Rect Pd = new Rect();
    public xr1 A0;
    public int A1;
    public gk5 A2;
    public boolean A3;
    public int A4;
    public p87 A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public boolean A9;
    public fg2 Aa;
    public int Ab;
    public long Ac;
    public final dn0 Ad;
    public zr1 B0;
    public int B1;
    public gk5 B2;
    public boolean B3;
    public int B4;
    public p87 B5;
    public int B6;
    public int B7;
    public boolean B8;
    public float B9;
    public aw1 Ba;
    public boolean Bb;
    public final jn1 Bc;
    public final prf Bd;
    public as1 C0;
    public u31 C1;
    public gk5 C2;
    public boolean C3;
    public int C4;
    public u87 C5;
    public int C6;
    public boolean C7;
    public String C8;
    public float C9;
    public cw1 Ca;
    public sz0 Cb;
    public int Cc;
    public final Rect Cd;
    public lu1 D0;
    public at1 D1;
    public gk5 D2;
    public TLRPC.User D3;
    public wm1 D4;
    public rv1 D5;
    public int D6;
    public boolean D7;
    public String D8;
    public VelocityTracker D9;
    public aw1 Da;
    public zc4 Db;
    public boolean Dc;
    public final List Dd;
    public mr1 E;
    public ts1 E0;
    public ls1 E1;
    public md2 E2;
    public TLRPC.Chat E3;
    public final SparseArray E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public u87 E8;
    public boolean E9;
    public r02 Ea;
    public hea Eb;
    public Pattern Ec;
    public boolean Ed;
    public final be9 F;
    public boolean F0;
    public js1 F1;
    public int F2;
    public ga9 F3;
    public final ArrayList F4;
    public u87 F5;
    public final ArrayList F6;
    public int F7;
    public u87 F8;
    public boolean F9;
    public final wd2 Fa;
    public boolean Fb;
    public u87 Fc;
    public dm8 Fd;
    public final be9 G;
    public oa6 G0;
    public byte G1;
    public int G2;
    public boolean G3;
    public int G4;
    public int G5;
    public final SparseArray[] G6;
    public int G7;
    public int G8;
    public ut1 G9;
    public TLRPC.TL_channels_sendAsPeers Ga;
    public int Gb;
    public zm1 Gc;
    public final Rect Gd;
    public final vs3 H;
    public TextView H0;
    public boolean H1;
    public gk5 H2;
    public boolean H3;
    public boolean H4;
    public u87 H5;
    public final SparseArray H6;
    public boolean H7;
    public boolean H8;
    public boolean H9;
    public TL_account.resolvedBusinessChatLinks Ha;
    public int Hb;
    public ArrayList Hc;
    public final int I;
    public dy0 I0;
    public ri5 I1;
    public gk5 I2;
    public String I3;
    public boolean I4;
    public boolean I5;
    public final SparseArray I6;
    public jn1 I7;
    public boolean I8;
    public float I9;
    public boolean Ia;
    public boolean Ib;
    public final bj2 Ic;
    public final c35 J;
    public RadialProgressView J0;
    public qd J1;
    public gk5 J2;
    public String J3;
    public int J4;
    public boolean J5;
    public final HashMap J6;
    public String J7;
    public String J8;
    public hs1 J9;
    public boolean Ja;
    public boolean Jb;
    public final lw1 Jc;
    public final c35 K;
    public int K0;
    public gk5 K1;
    public atc K2;
    public int K3;
    public final ArrayList K4;
    public boolean K5;
    public final SparseArray K6;
    public boolean K7;
    public rs1 K8;
    public md2 K9;
    public float Ka;
    public bm6 Kb;
    public boolean Kc;
    public jm0 L;
    public int L0;
    public gk5 L1;
    public View L2;
    public int L3;
    public final HashMap L4;
    public boolean L5;
    public final bm6 L6;
    public boolean L7;
    public md2 L8;
    public mm4 L9;
    public final bt0 La;
    public bm6 Lb;
    public boolean Lc;
    public jm0 M;
    public int M0;
    public gk5 M1;
    public ot1 M2;
    public int M3;
    public u87 M4;
    public int M5;
    public final ArrayList M6;
    public int M7;
    public vx M8;
    public boolean M9;
    public final et1 Ma;
    public boolean Mb;
    public boolean Mc;
    public final d35 N;
    public int N0;
    public gk5 N1;
    public z81 N2;
    public UndoView N3;
    public int N4;
    public boolean N5;
    public final SparseArray N6;
    public int N7;
    public TextureView N8;
    public boolean N9;
    public int Na;
    public boolean Nb;
    public long Nc;
    public jm0 O;
    public int O0;
    public gk5 O1;
    public mj8 O2;
    public nt1 O3;
    public int O4;
    public TLRPC.PhotoSize O5;
    public final bm6 O6;
    public int O7;
    public boolean O8;
    public ValueAnimator O9;
    public int Oa;
    public Paint Ob;
    public boolean Oc;
    public qd P;
    public Drawable P0;
    public gk5 P1;
    public boolean P2;
    public u31 P3;
    public final ArrayList P4;
    public TLRPC.PhotoSize P5;
    public final bm6 P6;
    public int P7;
    private Path P8;
    public ValueAnimator P9;
    public jn1 Pa;
    public long Pb;
    public boolean Pc;
    public boolean Q;
    public Drawable Q0;
    public au1 Q1;
    public final bf0[] Q2;
    public boolean Q3;
    public jn1 Q4;
    public TLObject Q5;
    public final int[] Q6;
    public int Q7;
    public final jn1 Q8;
    public boolean Q9;
    public boolean Qa;
    public it1 Qb;
    public boolean Qc;
    public FrameLayout R;
    public Drawable R0;
    public float R1;
    public final bw1[] R2;
    public int R3;
    public boolean R4;
    public int R5;
    public final int[] R6;
    public int R7;
    public final y25 R8;
    public float R9;
    public boolean Ra;
    public boolean Rb;
    public boolean Rc;
    public z81 S;
    public boolean S0;
    public TL_stories.TL_premium_boostsStatus S1;
    public final ura[] S2;
    public boolean S3;
    public boolean S4;
    public boolean S5;
    public final int[] S6;
    public int S7;
    public jm0 S8;
    public float S9;
    public long Sa;
    public boolean Sb;
    public boolean Sc;
    public rs1 T;
    public int T0;
    public yh1 T1;
    public final qv1[] T2;
    public g54 T3;
    public boolean T4;
    public boolean T5;
    public final int[] T6;
    public boolean T7;
    public Bitmap T8;
    public int T9;
    public int Ta;
    public boolean Tb;
    public TextView Tc;
    public pb2 U;
    public final Set U0;
    public boolean U1;
    public NumberTextView U2;
    public boolean U3;
    public byte U4;
    public TLRPC.PhotoSize U5;
    public final boolean[] U6;
    public int U7;
    public BitmapShader U8;
    public int U9;
    public int Ua;
    public ArrayList Ub;
    public boolean Uc;
    public View V;
    public final Set V0;
    public mz V1;
    public int V2;
    public u87 V3;
    public ArrayList V4;
    public TLRPC.PhotoSize V5;
    public final boolean[] V6;
    public boolean V7;
    public Paint V8;
    public float V9;
    public xs1 Va;
    public ValueAnimator Vb;
    public boolean Vc;
    public FrameLayout W;
    public AnimatorSet W0;
    public ImageView W1;
    public final AnimatorSet[] W2;
    public boolean W3;
    public int W4;
    public TLObject W5;
    public final boolean[] W6;
    public int W7;
    public Matrix W8;
    public float W9;
    public zs1 Wa;
    public boolean Wb;
    public ty Wc;
    public FrameLayout X;
    public boolean X0;
    public gs1 X1;
    public boolean X2;
    public u87 X3;
    public HashMap X4;
    public int X5;
    public boolean X6;
    public boolean X7;
    public Paint X8;
    public float X9;
    public boolean Xa;
    public Boolean Xb;
    public int Xc;
    public final n1d Y;
    public gk5 Y0;
    public e51 Y1;
    public ImageView Y2;
    public u87 Y3;
    public final SparseArray Y4;
    public TLRPC.WebPage Y5;
    public boolean Y6;
    public boolean Y7;
    public final Paint Y8;
    public float Y9;
    public float Ya;
    public boolean Yb;
    public TLRPC.DraftMessage Yc;
    public l02 Z;
    public gk5 Z0;
    public k7 Z1;
    public RadialProgressView Z2;
    public hd Z3;
    public int Z4;
    public ArrayList Z5;
    public boolean Z6;
    public boolean Z7;
    public float Z8;
    public float Z9;
    public int Za;
    public final int[] Zb;
    public boolean Zc;
    public int a;
    public os1 a0;
    public gk5 a1;
    public TextView a2;
    public ImageView a3;
    public su a4;
    public final int[] a5;
    public String a6;
    public boolean a7;
    public int a8;
    public boolean a9;
    public TLRPC.Document aa;
    public int ab;
    public md2 ac;
    public ValueAnimator ad;
    public boolean b;
    public ps1 b0;
    public y02 b1;
    public boolean b2;
    public AnimatorSet b3;
    public eh7 b4;
    public int b5;
    public qv4 b6;
    public int b7;
    public boolean b8;
    public View b9;
    public boolean ba;
    public p17 bb;
    public md2 bc;
    public ar1 bd;
    public boolean c;
    public hd c0;
    public boolean c1;
    public TextView c2;
    public FrameLayout c3;
    public u02 c4;
    public boolean c5;
    public TLRPC.ChatInvite c6;
    public int c7;
    public u87 c8;
    public float c9;
    public boolean ca;
    public ValueAnimator cb;
    public int cc;
    public boolean cd;
    public boolean d;
    public int d0;
    public ss1 d1;
    public TextView d2;
    public ws1 d3;
    public int d4;
    public int d5;
    public no1 d6;
    public long d7;
    public u87 d8;
    public float d9;
    public long da;
    public float db;
    public boolean dc;
    public int dd;
    public TLRPC.Chat e;
    public p7 e0;
    public dw1 e1;
    public bt1 e2;
    public TextView e3;
    public TL_account.TL_businessChatLink e4;
    public int e5;
    public final LongSparseIntArray e6;
    public boolean e7;
    public int e8;
    public Integer e9;
    public int ea;
    public mt1 eb;
    public int ec;
    public int ed;
    public TLRPC.User f;
    public ps2 f0;
    public FrameLayout f1;
    public TextView f2;
    public TextView f3;
    public String f4;
    public boolean f5;
    public boolean f6;
    public long f7;
    public boolean f8;
    public int f9;
    public int fa;
    public final vt1 fb;
    public HashMap fc;
    public int fd;
    public q6 g0;
    public LinearLayout g1;
    public j7c g2;
    public rs1 g3;
    public int g4;
    public boolean g5;
    public boolean g6;
    public final ArrayList g7;
    public boolean g8;
    public boolean g9;
    public int ga;
    public final bu1 gb;
    public jn1 gc;
    public int gd;
    public TLRPC.EncryptedChat h;
    public p7 h0;
    public ob2 h1;
    public w41 h2;
    public ImageView h3;
    public int h4;
    public AnimatorSet h5;
    public long h6;
    public final Paint h7;
    public long h8;
    public AnimatorSet h9;
    public int ha;
    public ArrayList hb;
    public byte hc;
    public int hd;
    public p7 i0;
    public yq1 i1;
    public oa6 i2;
    public ImageView i3;
    public boolean i4;
    public final SparseIntArray i5;
    public boolean i6;
    public final Paint i7;
    public String i8;
    public m8 i9;
    public boolean ia;
    public final nq1 ib;
    public qd ic;
    public boolean id;
    public r7 j0;
    public n69 j1;
    public ImageView j2;
    public vn j3;
    public String j4;
    public final SparseIntArray j5;
    public boolean j6;
    public final ColorMatrix j7;
    public Integer j8;
    public boolean j9;
    public boolean ja;
    public final sq1 jb;
    public int jc;
    public long jd;
    public r7 k0;
    public r51 k1;
    public lp0 k2;
    public vn k3;
    public byte[] k4;
    public boolean k5;
    public boolean k6;
    public final s77 k7;
    public byte[] k8;
    public int k9;
    public boolean ka;
    public final lr1 kb;
    public int kc;
    public TLRPC.TL_messages_discussionMessage kd;
    public r7 l0;
    public zoc l1;
    public TextView l2;
    public vn l3;
    public String l4;
    public boolean l5;
    public long l6;
    public final t77 l7;
    public int l8;
    public int l9;
    public v77 la;
    public final nv1 lb;
    public boolean lc;
    public TLRPC.messages_Messages ld;
    public r7 m0;
    public qu1 m1;
    public is1 m2;
    public fs1 m3;
    public u87 m4;
    public boolean m5;
    public Long m6;
    public long m7;
    public int m8;
    public a8[] m9;
    public float ma;
    public final jn1 mb;
    public boolean mc;
    public boolean md;
    public boolean n;
    public l6c n0;
    public w92 n1;
    public FrameLayout n2;
    public es1 n3;
    public u87 n4;
    public boolean n5;
    public int n6;
    public int n7;
    public mz n8;
    public a8 n9;
    public float na;
    public final jn1 nb;
    public boolean nc;
    public tv1 nd;
    public p7 o0;
    public final ArrayList o1;
    public is1 o2;
    public fm1 o3;
    public boolean o4;
    public boolean o5;
    public final SparseArray[] o6;
    public int o7;
    public String o8;
    public final ms1 o9;
    public re2 oa;
    public boolean ob;
    public int oc;
    public mv1 od;
    public r7 p0;
    public sr1 p1;
    public FrameLayout p2;
    public short p3;
    public ArrayList p4;
    public boolean p5;
    public final SparseArray[] p6;
    public final Matrix p7;
    public me2 p8;
    public mu1 p9;
    public Animator pa;
    public boolean pb;
    public int pc;
    public e1b pd;
    public q6 q0;
    public vn q1;
    public TextView q2;
    public r q3;
    public u87 q4;
    public long q5;
    public final SparseArray[] q6;
    public LinearGradient q7;
    public boolean q8;
    public us1 q9;
    public boolean qa;
    public long qb;
    public int qc;
    public boolean qd;
    public long r;
    public boolean r0;
    public wo1 r1;
    public mn4 r2;
    public View r3;
    public TLRPC.TL_forumTopic r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public boolean r8;
    public int r9;
    public boolean ra;
    public u00 rb;
    public CharacterStyle rc;
    public boolean rd;
    public final HashMap s;
    public RadialProgressView s0;
    public wkb s1;
    public t8b s2;
    public boolean s3;
    public long s4;
    public boolean s5;
    public int s6;
    public int s7;
    public TLRPC.ChatFull s8;
    public int s9;
    public cw1 sa;
    public boolean sb;
    public String sc;
    public float sd;
    public p7 t0;
    public p7 t1;
    public gk5 t2;
    public boolean t3;
    public int t4;
    public boolean t5;
    public int t6;
    public final Paint t7;
    public TLRPC.UserFull t8;
    public int t9;
    public float ta;
    public boolean tb;
    public k11 tc;
    public float td;
    public p7 u0;
    public p7 u1;
    public gk5 u2;
    public boolean u3;
    public TLRPC.Chat u4;
    public u87 u5;
    public int u6;
    public final Matrix u7;
    public ey8 u8;
    public boolean u9;
    public AnimatorSet ua;
    public boolean ub;
    public boolean uc;
    public final dn0 ud;
    public p7 v0;
    public p7 v1;
    public gk5 v2;
    public AnimatorSet v3;
    public boolean v4;
    public u87 v5;
    public int v6;
    public LinearGradient v7;
    public vx8 v8;
    public boolean v9;
    public final ws1 va;
    public u87 vb;
    public mz vc;
    public final dn0 vd;
    public final py w;
    public p7 w0;
    public p7 w1;
    public boolean w2;
    public ValueAnimator w3;
    public boolean w4;
    public p87 w5;
    public int w6;
    public boolean w7;
    public final bm6 w8;
    public ru1 w9;
    public t69 wa;
    public boolean wb;
    public boolean wc;
    public final dn0 wd;
    public mr1 x;
    public ClippingImageView x0;
    public fe2 x1;
    public gk5 x2;
    public float x3;
    public boolean x4;
    public y87 x5;
    public int x6;
    public boolean x7;
    public String x8;
    public View x9;
    public nf2 xa;
    public boolean xb;
    public boolean xc;
    public final dn0 xd;
    public mr1 y;
    public ftb y0;
    public x02 y1;
    public boolean y2;
    public boolean y3;
    public boolean y4;
    public fb7 y5;
    public int y6;
    public byte y7;
    public long y8;
    public boolean y9;
    public v3a ya;
    public int yb;
    public final RectF yc;
    public final dn0 yd;
    public if9 z0;
    public boolean z1;
    public gk5 z2;
    public boolean z3;
    public boolean z4;
    public u87 z5;
    public final ArrayList z6;
    public boolean z7;
    public String z8;
    public boolean z9;
    public boolean za;
    public int zb;
    public qd zc;
    public final dn0 zd;

    public cw1(Bundle bundle) {
        super(bundle);
        jm0 jm0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new py(this, new jn1(this, (byte) 4), (byte) 1);
        be9 be9Var = new be9(0, false);
        this.F = be9Var;
        be9 be9Var2 = new be9(0, false);
        this.G = be9Var2;
        this.Y = new n1d();
        this.K0 = wtb.Ji;
        this.T0 = -1;
        this.U0 = Collections.newSetFromMap(new WeakHashMap());
        this.V0 = Collections.newSetFromMap(new WeakHashMap());
        this.o1 = new ArrayList();
        this.Q2 = new bf0[2];
        this.R2 = new bw1[2];
        this.S2 = new ura[2];
        this.T2 = new qv1[2];
        this.W2 = new AnimatorSet[2];
        this.X2 = false;
        this.p3 = (short) 500;
        this.e4 = null;
        this.h4 = -1;
        this.o4 = true;
        this.E4 = new SparseArray();
        this.F4 = new ArrayList();
        this.K4 = new ArrayList();
        this.L4 = new HashMap();
        this.N4 = -1;
        this.O4 = 0;
        this.P4 = new ArrayList(10);
        this.V4 = new ArrayList();
        this.X4 = new HashMap();
        this.Y4 = new SparseArray();
        this.a5 = new int[1];
        this.i5 = new SparseIntArray();
        this.j5 = new SparseIntArray();
        this.r5 = true;
        this.t5 = true;
        this.I5 = true;
        this.L5 = true;
        this.e6 = new LongSparseIntArray();
        this.n6 = 1;
        this.o6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.p6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.q6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.z6 = new ArrayList();
        this.A6 = true;
        this.C6 = Integer.MIN_VALUE;
        this.F6 = new ArrayList();
        this.G6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.H6 = new SparseArray();
        this.I6 = new SparseArray();
        this.J6 = new HashMap();
        this.K6 = new SparseArray();
        this.L6 = new bm6();
        this.M6 = new ArrayList();
        this.N6 = new SparseArray();
        this.O6 = new bm6();
        this.P6 = new bm6();
        this.Q6 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.R6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.S6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.T6 = new int[2];
        this.U6 = new boolean[2];
        this.V6 = new boolean[2];
        this.W6 = new boolean[]{true, true};
        this.Y6 = true;
        this.Z6 = true;
        this.c7 = 0;
        this.g7 = new ArrayList();
        this.h7 = new Paint(1);
        this.i7 = new Paint(1);
        this.j7 = new ColorMatrix();
        this.k7 = new s77();
        this.l7 = new t77(0, false, false, new od(this, (byte) 2));
        this.p7 = new Matrix();
        Paint paint = new Paint(1);
        this.t7 = paint;
        this.u7 = new Matrix();
        this.F7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(1.0f));
        this.Q7 = Integer.MAX_VALUE;
        this.R7 = -1;
        this.Z7 = true;
        this.e8 = Integer.MAX_VALUE;
        this.l8 = -1;
        this.m8 = -10000;
        this.w8 = new bm6();
        this.Q8 = new jn1(this, (byte) 9);
        y25 y25Var = new y25();
        this.R8 = y25Var;
        this.S8 = new jm0(y25Var, y25Var, y25Var);
        this.Y8 = new Paint(1);
        this.Z8 = 0.0f;
        this.c9 = 1.0f;
        this.d9 = 0.0f;
        this.j9 = true;
        this.o9 = new ms1(this);
        this.M9 = true;
        this.va = new ws1(this, (byte) 0);
        this.Fa = new wd2(this);
        this.La = new bt0(this, (byte) 2);
        this.Ma = new et1(this);
        this.Oa = -1;
        this.fb = new vt1(this);
        this.gb = new bu1(this);
        this.ib = new nq1(this);
        this.jb = new sq1(this);
        this.kb = new lr1(this);
        this.lb = new nv1(this);
        this.mb = new jn1(this, (byte) 13);
        this.nb = new jn1(this, (byte) 16);
        this.zb = Integer.MIN_VALUE;
        this.Zb = new int[2];
        this.yc = new RectF();
        this.Bc = new jn1(this, (byte) 19);
        this.Ic = new bj2((byte) 11);
        this.Jc = new Object();
        this.cd = false;
        k63 k63Var = k63.h;
        this.ud = new dn0(0, this, k63Var, 320L, false);
        this.vd = new dn0(1, this, k63Var, 520L, false);
        this.wd = new dn0(2, this, k63Var, 520L, false);
        this.xd = new dn0(3, this, k63Var, 320L, false);
        this.yd = new dn0(4, this, k63Var, 320L, false);
        this.zd = new dn0(5, this, k63Var, 320L, false);
        this.Ad = new dn0(6, this, k63Var, 320L, false);
        this.Bd = new prf(new jn1(this, (byte) 22));
        Rect rect = new Rect();
        this.Cd = rect;
        this.Dd = Collections.singletonList(rect);
        this.Gd = new Rect();
        ?? obj = new Object();
        this.N = obj;
        if (Build.VERSION.SDK_INT >= 31 && mka.f()) {
            vs3 vs3Var = new vs3(false);
            this.H = vs3Var;
            this.I = Math.max(0, pl.M(48.0f) - Math.min(pl.n, pl.m));
            c35 c35Var = new c35(obj);
            this.K = c35Var;
            c35Var.d = vs3Var;
            c35Var.e = -3;
            c35Var.f = obj;
            jm0 jm0Var2 = new jm0(c35Var, c35Var, c35Var);
            this.M = jm0Var2;
            jm0Var2.k = true;
            if (hc6.e(262144)) {
                c35 c35Var2 = new c35(obj);
                this.J = c35Var2;
                c35Var2.d = vs3Var;
                c35Var2.e = -2;
                c35Var2.f = obj;
                jm0Var = new jm0(c35Var2, c35Var2, c35Var2);
                this.L = jm0Var;
                jm0Var.k = true;
            } else {
                this.J = null;
                jm0Var = this.M;
                this.L = jm0Var;
            }
        } else {
            this.H = null;
            this.I = 0;
            this.J = null;
            this.K = null;
            jm0Var = new jm0(obj, obj, obj);
            this.L = jm0Var;
            this.M = new jm0(obj, obj, obj);
        }
        jm0 jm0Var3 = new jm0(obj, obj, obj);
        this.O = jm0Var3;
        jm0Var3.g = be9Var;
        jm0Var.g = be9Var;
        this.M.g = be9Var;
        this.S8.g = new be9(0, false);
        this.O.f = be9Var2;
        this.L.f = be9Var2;
        this.M.f = be9Var2;
        this.S8.f = be9Var2;
    }

    public static void E6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, qf6.M0(2131746154, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, qf6.M0(2131744903, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qf6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new zdc(pl.p1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(qf6.M0(2131748093, null));
            spannableStringBuilder3.setSpan(new zdc(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || pl.X0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(qf6.M0(2131744074, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new qsb(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(qf6.M0(2131743528, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new qsb(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, qf6.M0(2131751701, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, qf6.M0(2131750542, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, qf6.M0(2131746051, null));
    }

    public static int K3(cw1 cw1Var) {
        return cw1Var.currentAccount;
    }

    public static Integer K6(ArrayList arrayList, int i, int[] iArr) {
        if (arrayList.isEmpty()) {
            return 0;
        }
        Integer num = (Integer) arrayList.get(0);
        if (i >= num.intValue()) {
            iArr[0] = 0;
            return num;
        }
        int size = arrayList.size();
        int i2 = size - 1;
        Integer num2 = (Integer) arrayList.get(i2);
        if (i <= num2.intValue()) {
            iArr[0] = i2;
            return num2;
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            i4 = (i3 + size) / 2;
            Integer num3 = (Integer) arrayList.get(i4);
            if (num3.intValue() == i) {
                iArr[0] = i4;
                return num3;
            } else if (i < num3.intValue()) {
                if (i4 > 0) {
                    int i5 = i4 - 1;
                    Integer num4 = (Integer) arrayList.get(i5);
                    if (i > num4.intValue()) {
                        iArr[0] = i5;
                        return num4;
                    }
                }
                i3 = i4 + 1;
            } else if (i4 > 0 && i < ((Integer) arrayList.get(i4 - 1)).intValue()) {
                iArr[0] = i4;
                return num3;
            } else {
                size = i4;
            }
        }
        iArr[0] = i4;
        return (Integer) arrayList.get(i4);
    }

    public static TLRPC.TL_message O5(TLRPC.Message message) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = message.id;
        tL_message.from_id = message.from_id;
        tL_message.from_boosts_applied = message.from_boosts_applied;
        tL_message.peer_id = message.peer_id;
        tL_message.saved_peer_id = message.saved_peer_id;
        tL_message.date = message.date;
        tL_message.expire_date = message.expire_date;
        tL_message.action = message.action;
        tL_message.message = message.message;
        tL_message.flags = message.flags;
        tL_message.flags2 = message.flags2;
        tL_message.mentioned = message.mentioned;
        tL_message.media_unread = message.media_unread;
        tL_message.out = message.out;
        tL_message.unread = message.unread;
        tL_message.entities = message.entities;
        tL_message.via_bot_name = message.via_bot_name;
        tL_message.reply_markup = message.reply_markup;
        tL_message.views = message.views;
        tL_message.forwards = message.forwards;
        tL_message.replies = message.replies;
        tL_message.edit_date = message.edit_date;
        tL_message.silent = message.silent;
        tL_message.post = message.post;
        tL_message.from_scheduled = message.from_scheduled;
        tL_message.legacy = message.legacy;
        tL_message.edit_hide = message.edit_hide;
        tL_message.pinned = message.pinned;
        tL_message.fwd_from = message.fwd_from;
        tL_message.via_bot_id = message.via_bot_id;
        tL_message.via_business_bot_id = message.via_business_bot_id;
        tL_message.reply_to = message.reply_to;
        tL_message.post_author = message.post_author;
        tL_message.grouped_id = message.grouped_id;
        tL_message.reactions = message.reactions;
        tL_message.restriction_reason = message.restriction_reason;
        tL_message.ttl_period = message.ttl_period;
        tL_message.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
        tL_message.effect = message.effect;
        tL_message.noforwards = message.noforwards;
        tL_message.invert_media = message.invert_media;
        tL_message.offline = message.offline;
        tL_message.factcheck = message.factcheck;
        tL_message.send_state = message.send_state;
        tL_message.fwd_msg_id = message.fwd_msg_id;
        tL_message.params = message.params;
        tL_message.random_id = message.random_id;
        tL_message.local_id = message.local_id;
        tL_message.dialog_id = message.dialog_id;
        tL_message.ttl = message.ttl;
        tL_message.destroyTime = message.destroyTime;
        tL_message.destroyTimeMillis = message.destroyTimeMillis;
        tL_message.layer = message.layer;
        tL_message.seq_in = message.seq_in;
        tL_message.seq_out = message.seq_out;
        tL_message.with_my_score = message.with_my_score;
        tL_message.replyMessage = message.replyMessage;
        tL_message.reqId = message.reqId;
        tL_message.realId = message.realId;
        tL_message.stickerVerified = message.stickerVerified;
        tL_message.isThreadMessage = message.isThreadMessage;
        tL_message.voiceTranscription = message.voiceTranscription;
        tL_message.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
        tL_message.voiceTranscriptionRated = message.voiceTranscriptionRated;
        tL_message.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
        tL_message.voiceTranscriptionForce = message.voiceTranscriptionForce;
        tL_message.voiceTranscriptionId = message.voiceTranscriptionId;
        tL_message.premiumEffectWasPlayed = message.premiumEffectWasPlayed;
        tL_message.originalLanguage = message.originalLanguage;
        tL_message.translatedToLanguage = message.translatedToLanguage;
        tL_message.translatedText = message.translatedText;
        tL_message.replyStory = message.replyStory;
        tL_message.quick_reply_shortcut = message.quick_reply_shortcut;
        return tL_message;
    }

    public static boolean S7(String str) {
        if (!str.startsWith("https://") && !str.startsWith("@") && !str.startsWith("#") && !str.startsWith("$") && !str.startsWith("video?")) {
            return false;
        }
        return true;
    }

    public static ArrayList V5(ArrayList arrayList, boolean z, CharSequence charSequence) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            cda cdaVar = (cda) arrayList.get(i);
            String str = cdaVar.c;
            if (str == null) {
                if (cdaVar.a != null) {
                    try {
                        File r0 = pl.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(cdaVar.a);
                        FileOutputStream fileOutputStream = new FileOutputStream(r0);
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int read = openInputStream.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                            fileOutputStream.flush();
                        }
                        openInputStream.close();
                        fileOutputStream.close();
                        str = r0.getAbsolutePath();
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair O0 = pl.O0(str2);
                ms6 ms6Var = new ms6(0, str2, ((Integer) O0.first).intValue(), cdaVar.o, 0, 0);
                ms6Var.m(O0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    ms6Var.a = charSequence;
                }
                arrayList2.add(ms6Var);
            }
        }
        return arrayList2;
    }

    public static CharSequence W6(u87 u87Var, p87 p87Var, int[] iArr) {
        if (u87Var != null) {
            String E1 = ah7.s1(u87Var.K1).E1(u87Var.k.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                return E1;
            }
            if (u87Var.T4() && !s8c.o(u87Var)) {
                return u87Var.j2();
            }
            CharSequence charSequence = u87Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (p87Var != null) {
                ArrayList arrayList = p87Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    u87 u87Var2 = (u87) arrayList.get(i);
                    CharSequence charSequence3 = u87Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = u87Var2.f1();
                            }
                            charSequence2 = charSequence3;
                        }
                    }
                }
                return charSequence2;
            }
        }
        return null;
    }

    public static SpannableStringBuilder Y6(long j, u87 u87Var, boolean z) {
        TLRPC.Chat M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long a1 = u87Var.a1();
            int i = u87Var.K1;
            if (j != a1) {
                int i2 = (a1 > 0L ? 1 : (a1 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(a1));
                    if (X1 != null) {
                        spannableStringBuilder.append((CharSequence) jx2.m(0, X1.first_name, X1.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (M0 = ah7.s1(i).M0(Long.valueOf(-a1))) != null) {
                    spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                }
            }
        }
        String E1 = ah7.s1(u87Var.K1).E1(u87Var.k.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            spannableStringBuilder.append((CharSequence) E1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = u87Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(u87Var.v);
        return spannableStringBuilder;
    }

    public static FrameLayout Z5(Activity activity, stb stbVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(pl.M(48.0f));
        frameLayout.setPadding(pl.M(14.0f), pl.M(4.0f), pl.M(14.0f), pl.M(4.0f));
        xb xbVar = new xb(activity, (byte) 17);
        int i2 = 3;
        xbVar.setMaxLines(3);
        xbVar.setGravity(3);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        uub.X(xbVar, wtb.E8, stbVar);
        xbVar.setTextSize(1, i);
        xbVar.setMaxWidth(pl.M(170.0f));
        xbVar.setText(charSequence);
        if (qf6.a0) {
            i2 = 5;
        }
        frameLayout.addView(xbVar, sye.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static cw1 fa(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new cw1(bundle);
    }

    public static cw1 ga(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new cw1(bundle);
    }

    public final void A4(u87 u87Var, u87 u87Var2) {
        long E1 = u87Var.E1();
        if (E1 != 0) {
            bm6 bm6Var = this.O6;
            ArrayList arrayList = (ArrayList) bm6Var.f(E1);
            if (arrayList == null) {
                arrayList = en4.s(bm6Var, E1);
            }
            arrayList.add(u87Var);
            if (u87Var2 != null) {
                arrayList.remove(u87Var2);
            }
        }
    }

    public final void A5() {
        FrameLayout frameLayout = this.f1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.U.getInputBubbleHeight() + c + pl.M(9.0f)) * (-0.5f));
        }
    }

    public final void A6(Canvas canvas) {
        float f;
        r7 o7 = o7();
        if (o7 == null) {
            return;
        }
        View view = (View) o7.getParent();
        float x = this.actionBar.getX();
        l6c l6cVar = this.n0;
        if (l6cVar != null) {
            f = l6cVar.getProgress() * this.n0.getContentWidth();
        } else {
            f = 0.0f;
        }
        float x2 = (o7.getX() + (view.getX() + (x - f))) - this.n0.getX();
        float y = (o7.getY() + (view.getY() + this.actionBar.getY())) - this.n0.getY();
        Paint paint = this.Ob;
        if (paint == null) {
            paint = new Paint(1);
            this.Ob = paint;
        }
        paint.setColor(wtb.p1(this.n0.getProgress(), getThemedColor(wtb.d6)));
        canvas.drawCircle((o7.getWidth() / 2.0f) + x2, (o7.getHeight() / 2.0f) + y, pl.M(23.0f), this.Ob);
        canvas.save();
        canvas.translate(x2, y);
        o7.draw(canvas);
        canvas.restore();
    }

    public final boolean A7() {
        ru1 ru1Var = this.w9;
        if (ru1Var != null && ru1Var.w()) {
            return true;
        }
        return false;
    }

    public final void A8(Long l, Boolean bool) {
        int i;
        int i2;
        if (l.longValue() != c()) {
            this.Pb = SystemClock.uptimeMillis();
            this.H7 = bool.booleanValue();
            if (l.longValue() == 0) {
                nb(c());
            } else if (c() == 0) {
                nb(l.longValue());
            } else {
                this.F7 = -1;
            }
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            kb();
            this.x5 = null;
            this.M7 = 0;
            this.C7 = false;
            this.D7 = true;
            this.Z7 = true;
            this.a8 = 0;
            this.c8 = null;
            this.z6.clear();
            this.s4 = l.longValue();
            TLRPC.TL_forumTopic f = getMessagesController().j4.f(-a(), l.longValue());
            if (l.longValue() != 0 && f != null) {
                int i3 = f.read_inbox_max_id;
                this.A4 = i3;
                this.B4 = f.read_outbox_max_id;
                this.C4 = Math.max(1, i3);
                getMessagesController().j4.k(this.l6, vh3.n(f.from_id));
            } else {
                this.r4 = null;
                this.p4 = null;
                this.m4 = null;
                this.F5 = null;
                this.A4 = 0;
                this.B4 = 0;
                this.C4 = 0;
                this.s4 = 0L;
                this.t4 = 0;
                this.u4 = null;
                this.x4 = false;
                this.v4 = false;
            }
            N6();
            wd(true);
            this.p1.n(true);
            this.p1.b();
            this.g2.setCurrentTopic(l.longValue());
            zd(true);
            Oc(true);
            getMessagesController().Y4(-a(), c());
            F7(true);
            D7(true);
            os1 os1Var = this.a0;
            if (os1Var != null) {
                os1Var.M0(false);
                this.a0.x2(true);
            }
            H4(true, true);
            if (f != null) {
                i = f.unread_reactions_count;
            } else {
                i = 0;
            }
            this.A1 = i;
            if (f != null) {
                i2 = f.unread_poll_votes_count;
            } else {
                i2 = 0;
            }
            this.B1 = i2;
            jd(false);
            id(false);
            Ad();
            tv1 tv1Var = this.nd;
            if (tv1Var != null && this.actionBar.o0) {
                tv1Var.k(null);
            }
        }
    }

    public final void A9(int i, Boolean bool, TLRPC.WebPage webPage, TL_account.getWebPagePreview getwebpagepreview) {
        u87 u87Var;
        u87 u87Var2;
        if (this.ec != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.Y5 = webPage;
            String str = getwebpagepreview.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.Y5 = null;
                y87 y87Var = this.x5;
                if (y87Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.a0.getFieldText();
                    u87 u87Var3 = this.F5;
                    if (u87Var3 == this.m4) {
                        u87Var2 = null;
                    } else {
                        u87Var2 = u87Var3;
                    }
                    y87Var.e(i2, null, fieldText, u87Var2, this.D5, this.H5);
                }
                D6();
                return;
            }
            boolean z = webPage instanceof TLRPC.TL_webPagePending;
            if (z) {
                this.a6 = str;
            }
            if (this.h != null && z) {
                webPage.url = str;
            }
            y87 y87Var2 = this.x5;
            if (y87Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.a0.getFieldText();
                u87 u87Var4 = this.F5;
                if (u87Var4 == this.m4) {
                    u87Var = null;
                } else {
                    u87Var = u87Var4;
                }
                y87Var2.e(i3, null, fieldText2, u87Var, this.D5, this.H5);
            }
            fc(true, this.Y5, false);
            return;
        }
        this.Y5 = null;
        D6();
    }

    public final void Aa(TLRPC.Chat chat) {
        boolean z;
        gk5 gk5Var = this.K1;
        if (gk5Var != null && gk5Var.W) {
            gk5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        gk5 gk5Var2 = this.L1;
        if (gk5Var2 != null && gk5Var2.W) {
            gk5Var2.f(true);
            z = true;
        }
        if (z) {
            pl.f3(new lk1(this, chat, (byte) 15), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.zd.a(true, true);
            r7 r7Var = this.j0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = this.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            ps2 ps2Var = this.f0;
            if (ps2Var != null) {
                ps2Var.b(false);
            }
            r7 r7Var2 = this.k0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(0);
            }
            r7 r7Var3 = this.p0;
            if (r7Var3 != null && this.ja) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = this.q0;
            if (q6Var2 != null && this.ka) {
                q6Var2.e(8);
            }
            r7 r7Var4 = this.l0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = this.m0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
            this.r0 = true;
            nd(0, 0, -1);
            Oc(false);
            ImageView imageView = this.h3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.i3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        r7 r7Var6 = this.k0;
        if (r7Var6 != null) {
            this.cd = true;
            this.k5 = false;
            r7Var6.G(false);
            this.cd = false;
        }
        vb(chat, null);
        gd(0, true);
    }

    public final void Ab(ClipData clipData, boolean z, int i) {
        int i2 = 0;
        if (this.H5 != null) {
            while (i2 < clipData.getItemCount()) {
                Uri uri = clipData.getItemAt(i2).getUri();
                if (uri != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(uri);
                    Fb(i, arrayList, z);
                }
                i2++;
            }
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i2 < clipData.getItemCount()) {
            Uri uri2 = clipData.getItemAt(i2).getUri();
            if (uri2 != null) {
                arrayList2.add(uri2);
            }
            i2++;
        }
        Fb(i, arrayList2, z);
    }

    public final void Ac(float f) {
        View view = this.x9;
        if (view instanceof md2) {
            ((md2) view).setSlidingOffset(f);
        } else if (view instanceof fm1) {
            ((fm1) view).setWalletSlidingOffset(f);
        }
    }

    public final void Ad() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        p7 p7Var = this.w0;
        if (p7Var != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && oe2.i(this.currentAccount, chat, this.r4) && (tL_forumTopic = this.r4) != null && !tL_forumTopic.closed) {
                i = 0;
            } else {
                i = 8;
            }
            p7Var.e(i);
        }
    }

    public final void B4() {
        if (getParentLayout() == null) {
            return;
        }
        de0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.l6, this.Ua, this.Ta);
    }

    public final void B5() {
        int i;
        float f = this.Ad.e;
        ri5 ri5Var = this.I1;
        int i2 = 8;
        if (ri5Var != null) {
            ri5Var.setAlpha(f);
            ri5 ri5Var2 = this.I1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            ri5Var2.setVisibility(i);
        }
        su suVar = this.a4;
        if (suVar != null) {
            float f2 = 1.0f - f;
            suVar.setAlpha(f2);
            su suVar2 = this.a4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            suVar2.setVisibility(i2);
        }
    }

    public final void B6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        u87 u87Var = this.H5;
        if (u87Var != null && (message = u87Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final void B7() {
        aw3 editField;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (aVar.B()) {
                this.Bd.s(5, false, true);
                this.actionBar.A();
            } else {
                return;
            }
        }
        this.s6 = 0;
        this.v6 = 0;
        this.t6 = 0;
        this.x6 = 0;
        this.y6 = 0;
        this.w6 = 0;
        os1 os1Var = this.a0;
        if (os1Var != null && (editField = os1Var.getEditField()) != null) {
            if (this.a0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        ru1 ru1Var = this.w9;
        if (ru1Var != null) {
            ru1Var.e(true);
            SparseArray sparseArray = this.w9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        ut1 ut1Var = this.G9;
        if (ut1Var != null) {
            pl.r(ut1Var.I);
            ut1Var.a();
        }
        os1 os1Var2 = this.a0;
        if (os1Var2 != null) {
            os1Var2.b0 = false;
        }
        this.H9 = false;
        if (this.Qb != null) {
            J7();
        }
    }

    public final void B8(int i) {
        this.actionBar.setSubtitle(qf6.G(i, "messages", new Object[0]));
    }

    public final void B9(CharSequence charSequence, ah7 ah7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        iec[] iecVarArr;
        if (this.X5 != 0) {
            getConnectionsManager().cancelRequest(this.X5, true);
            this.X5 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = pl.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (iecVarArr = (iec[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), iec.class)) != null && iecVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (iec iecVar : iecVarArr) {
                    arrayList.add(iecVar.getURL());
                }
            }
            if (arrayList != null && this.Z5 != null && arrayList.size() == this.Z5.size()) {
                boolean z3 = true;
                for (int i = 0; i < arrayList.size(); i++) {
                    if (!TextUtils.equals((CharSequence) arrayList.get(i), (CharSequence) this.Z5.get(i))) {
                        z3 = false;
                    }
                }
                if (z3 && !z2) {
                    return;
                }
            }
            this.Z5 = arrayList;
        } catch (Exception e) {
            ve4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                pl.e3(new no1(this, (byte) 1));
                return;
            }
        }
        if (arrayList == null) {
            pl.e3(new no1(this, (byte) 0));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && ah7Var.B2 == 2) {
            pl.e3(new in1(this, ah7Var, charSequence, z));
            return;
        }
        TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
        if (str instanceof String) {
            charSequence2 = str;
            getwebpagepreview.message = charSequence2;
        } else {
            charSequence2 = str.toString();
            getwebpagepreview.message = charSequence2;
        }
        TLRPC.WebPage webPage = this.Y5;
        if (webPage == null || !charSequence2.equals(webPage.displayedText)) {
            int i2 = this.ec + 1;
            this.ec = i2;
            oo1 oo1Var = new oo1(this, i2, getwebpagepreview, (byte) 0);
            HashMap hashMap = this.fc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.fc = hashMap;
            }
            TLRPC.WebPage webPage2 = (TLRPC.WebPage) hashMap.get(getwebpagepreview.message);
            if (webPage2 != null) {
                oo1Var.a(Boolean.TRUE, webPage2);
                return;
            }
            p pVar = new p(this, getwebpagepreview, oo1Var, (byte) 6);
            if (this.X5 != 0) {
                getConnectionsManager().cancelRequest(this.X5, true);
            }
            this.X5 = getConnectionsManager().sendRequestTyped(getwebpagepreview, new qc((byte) 0), new hg2(this, pVar, (byte) 6));
            getConnectionsManager().bindRequestToGuid(this.X5, this.classGuid);
        }
    }

    public final void Ba(String str) {
        boolean z;
        boolean z2;
        String str2;
        int i;
        r7 r7Var;
        int i2;
        gk5 gk5Var = this.K1;
        if (gk5Var != null && gk5Var.W) {
            gk5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        gk5 gk5Var2 = this.L1;
        if (gk5Var2 != null && gk5Var2.W) {
            gk5Var2.f(true);
            z = true;
        }
        if (z) {
            pl.f3(new jm1(this, str, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.zd.a(true, true);
            r7 r7Var2 = this.j0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            q6 q6Var = this.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            ps2 ps2Var = this.f0;
            if (ps2Var != null) {
                ps2Var.b(false);
            }
            if ((this.s4 == 0 || (i2 = this.g4) == 3 || i2 == 8) && (r7Var = this.k0) != null) {
                r7Var.setVisibility(0);
            }
            r7 r7Var3 = this.p0;
            if (r7Var3 != null && this.ja) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = this.q0;
            if (q6Var2 != null && this.ka) {
                q6Var2.e(8);
            }
            r7 r7Var4 = this.l0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = this.m0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
            this.r0 = true;
            nd(0, 0, -1);
            Oc(false);
        }
        if ((this.s4 == 0 || this.x4 || (i = this.g4) == 3 || i == 8) && !mhc.B(this.f)) {
            if (str == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.k5 = z2;
            r7 r7Var6 = this.k0;
            if (r7Var6 != null) {
                r7Var6.G(z2);
            }
        }
        r7 r7Var7 = this.k0;
        if (r7Var7 != null) {
            r7Var7.P(str, false);
        }
        iw6 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.I3 = str2;
        mediaDataController.a2(str2, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, !TextUtils.isEmpty(str), this.F3);
        gd(0, true);
    }

    public final void Bb(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (r5()) {
            if (!TextUtils.isEmpty(str)) {
                bda b = bda.b(str, this.l6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = X6();
                b.O = j;
                b.L = z2;
                b.Q = 0L;
                b.R = j7();
                b.T = this.y5;
                dda.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                bda g = bda.g((TLRPC.User) obj, this.l6, null, null, null, null, z, i, 0);
                g.K = X6();
                g.O = j2;
                g.L = z2;
                g.Q = 0L;
                g.R = j7();
                g.T = this.y5;
                getSendMessagesHelper().q0(g);
                j2 = 0;
            }
            E4();
        }
    }

    public final void Bc(u87 u87Var, boolean z) {
        TL_iv.RichMessage richMessage;
        if (u87Var != null && getParentActivity() != null) {
            nf2 nf2Var = this.xa;
            if (nf2Var != null && nf2Var.d()) {
                this.xa.setHiddenByScroll(true);
            }
            if (this.k0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.o0) {
                    aVar.r(true);
                    this.a0.O1();
                }
            }
            TLRPC.Message message = u87Var.k;
            if (message != null && (richMessage = message.rich_message) != null) {
                hm9 hm9Var = new hm9(richMessage);
                hm9Var.K = this;
                hm9Var.r = u87Var;
                presentFragment(hm9Var);
                return;
            }
            this.X1.getAdapter().g0 = false;
            this.a0.setVisibility(0);
            ac(true, null, u87Var, null, null, true, 0, null, false, 0L, null, true);
            Oc(false);
            if (!z) {
                Z4();
            } else {
                this.y5 = fb7.b(u87Var.k.suggested_post);
            }
            this.a0.F1(false, false, true);
            gd(0, true);
            Gd(false);
            if (!z && !u87Var.r1 && !u87.b4(u87Var.k) && this.g4 != 9) {
                TLRPC.TL_messages_getMessageEditData tL_messages_getMessageEditData = new TLRPC.TL_messages_getMessageEditData();
                tL_messages_getMessageEditData.peer = getMessagesController().j1(this.l6);
                tL_messages_getMessageEditData.id = u87Var.f1();
                this.G5 = getConnectionsManager().sendRequest(tL_messages_getMessageEditData, new ao1(this, (byte) 1));
                return;
            }
            os1 os1Var = this.a0;
            ey1 ey1Var = os1Var.u2;
            if (ey1Var != null) {
                ey1Var.setEnabled(true);
                os1Var.u2.h(false);
            }
        }
    }

    public final void Bd() {
        TLRPC.TL_forumTopic tL_forumTopic;
        sr1 sr1Var = this.p1;
        if (sr1Var != null && (tL_forumTopic = this.r4) != null) {
            sr1Var.setTitle(tL_forumTopic.title);
        }
        Cd();
    }

    @Override
    public final psa C() {
        return this.m1;
    }

    public final void C4(u87 u87Var, boolean z) {
        D4(u87Var, z, true);
    }

    public final void C5() {
        if (this.m1 == null) {
            return;
        }
        this.sd = K4(false);
        this.td = K4(true);
        this.U.setInputBubbleHeight(this.sd);
        ed();
        Nc();
        y5();
        v5();
        A5();
        z5();
    }

    public final l6c C6() {
        long c;
        boolean z;
        if (this.n0 == null && getParentActivity() != null && this.m1 != null) {
            l6c l6cVar = new l6c(getParentActivity(), this.currentAccount, a(), this.Da, new dt1(this));
            this.n0 = l6cVar;
            this.m1.addView(l6cVar, sye.c(-1.0f, -1));
        }
        l6c l6cVar2 = this.n0;
        if (l6cVar2 != null) {
            if (c8()) {
                c = e7();
            } else {
                c = c();
            }
            l6cVar2.setCurrentTopic(c);
            l6c l6cVar3 = this.n0;
            if (this.j0 != null) {
                z = true;
            } else {
                z = false;
            }
            l6cVar3.setMenuAvailable(z);
        }
        return this.n0;
    }

    public final void C7() {
        if (getUserConfig().p()) {
            c41.b0(this).c(qf6.M0(2131754481, null)).j();
            getMessagesController().n0(true);
            ab(this.v5);
            cb(this.v5);
            return;
        }
        showDialog(new dq8((e) this, 3, true));
    }

    public final void C8(int i) {
        if (i != 0) {
            pl.e3(new xm1(this, i, (byte) 7));
        } else {
            this.actionBar.setSubtitle(qf6.M0(2131747910, null));
        }
    }

    public final void C9(int i, u87 u87Var) {
        if (i == 1) {
            TLRPC.TL_contacts_acceptContact tL_contacts_acceptContact = new TLRPC.TL_contacts_acceptContact();
            tL_contacts_acceptContact.id = getMessagesController().q1(this.f);
            getConnectionsManager().sendRequest(tL_contacts_acceptContact, new ao1(this, (byte) 2));
            return;
        }
        bda g = bda.g(getUserConfig().f(), this.l6, u87Var, this.m4, null, null, true, 0, 0);
        g.K = X6();
        dda.B(this.currentAccount).q0(g);
        if (this.g4 == 0) {
            da(false);
        }
        D7(false);
    }

    public final void Ca(TLRPC.User user) {
        boolean z;
        gk5 gk5Var = this.K1;
        if (gk5Var != null && gk5Var.W) {
            gk5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        gk5 gk5Var2 = this.L1;
        if (gk5Var2 != null && gk5Var2.W) {
            gk5Var2.f(true);
            z = true;
        }
        if (z) {
            pl.f3(new lo1(this, user, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.zd.a(true, true);
            r7 r7Var = this.j0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = this.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            ps2 ps2Var = this.f0;
            if (ps2Var != null) {
                ps2Var.b(false);
            }
            r7 r7Var2 = this.k0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(0);
            }
            r7 r7Var3 = this.p0;
            if (r7Var3 != null && this.ja) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = this.q0;
            if (q6Var2 != null && this.ka) {
                q6Var2.e(8);
            }
            r7 r7Var4 = this.l0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = this.m0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
            this.r0 = true;
            nd(0, 0, -1);
            Oc(false);
            ImageView imageView = this.h3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.i3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        r7 r7Var6 = this.k0;
        if (r7Var6 != null) {
            this.cd = true;
            this.k5 = false;
            r7Var6.G(false);
            this.cd = false;
        }
        vb(null, user);
        gd(0, true);
    }

    public final void Cb(int i, ArrayList arrayList, boolean z, boolean z2) {
        String str;
        String str2;
        int i2 = 0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ms6 ms6Var = (ms6) obj;
                ?? obj2 = new Object();
                if (!ms6Var.b && (str2 = ms6Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = ms6Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = ms6Var.c;
                obj2.f = ms6Var.g;
                obj2.p = ms6Var.d();
                obj2.o = ms6Var.b;
                obj2.q = ms6Var.i();
                obj2.z = ms6Var.m;
                obj2.A = ms6Var.P;
                CharSequence charSequence = ms6Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = ms6Var.n;
                obj2.j = ms6Var.r;
                obj2.h = ms6Var.x;
                obj2.k = ms6Var.s;
                obj2.r = ms6Var.L;
                obj2.x = ms6Var.c();
                arrayList2.add(obj2);
                ms6Var.e();
            }
            F6(((cda) arrayList2.get(0)).d, ((cda) arrayList2.get(0)).i);
            dda.W(getAccountInstance(), arrayList2, this.l6, this.F5, this.m4, null, this.D5, z2, true, null, null, z, i, 0, ((cda) arrayList2.get(0)).t, null, X6(), 0L, false, 0L, j7(), this.y5, null, false);
            E4();
            os1 os1Var = this.a0;
            if (os1Var != null) {
                os1Var.setFieldText("");
            }
        }
        if (i != 0) {
            int i4 = this.h4;
            if (i4 == -1) {
                this.h4 = 0;
            } else {
                i2 = i4;
            }
            this.h4 = arrayList.size() + i2;
            md(true);
        }
    }

    public final void Cc() {
        mm4 mm4Var = this.L9;
        if (mm4Var != null && !mm4Var.c) {
            mm4Var.c(false);
            try {
                this.L9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Cd() {
        sr1 sr1Var;
        sr1 sr1Var2;
        if (mhc.w(this.f) && (sr1Var2 = this.p1) != null) {
            sr1Var2.getAvatarImageView().setVisibility(0);
            this.p1.b();
        } else if (this.r4 != null && (sr1Var = this.p1) != null) {
            sr1Var.getAvatarImageView().setVisibility(0);
            lr4.q(this.p1.getAvatarImageView(), this.r4, true, true, this.Da);
        }
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        boolean z;
        int i2;
        int i3;
        if (i == 0) {
            ha();
            return;
        }
        boolean z2 = true;
        int i4 = 4;
        int i5 = 0;
        if (i == 1) {
            View view = this.V;
            if (view != null) {
                view.setAlpha(f);
                View view2 = this.V;
                if (f > 0.0f) {
                    i4 = 0;
                }
                view2.setVisibility(i4);
            }
        } else if (i == 2) {
            ha();
            E5();
            dm8 dm8Var = this.Fd;
            if (dm8Var != null) {
                dm8Var.setAnimatedVisibility(this.wd.e);
            }
        } else {
            int i6 = 8;
            if (i == 3) {
                dn0 dn0Var = this.xd;
                float f3 = 1.0f - dn0Var.e;
                this.b1.setAlpha(f3);
                y02 y02Var = this.b1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                y02Var.setVisibility(i3);
                float f4 = 1.0f - dn0Var.e;
                j7c j7cVar = this.g2;
                if (j7cVar != null) {
                    j7cVar.setAlpha(f4);
                    j7c j7cVar2 = this.g2;
                    if (f4 <= 0.0f) {
                        i5 = 8;
                    }
                    j7cVar2.setVisibility(i5);
                }
            } else if (i == 4) {
                hd hdVar = this.Z3;
                dn0 dn0Var2 = this.yd;
                if (hdVar != null) {
                    float f5 = dn0Var2.e;
                    hdVar.setAlpha(f5);
                    hd hdVar2 = this.Z3;
                    if (f5 > 0.0f) {
                        i6 = 0;
                    }
                    hdVar2.setVisibility(i6);
                }
                if (dn0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                l02 l02Var = this.Z;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                l02Var.setVisibility(i2);
                x5();
                if (dn0Var2.e >= 1.0f) {
                    z2 = false;
                }
                xr1 xr1Var = this.A0;
                if (z2) {
                    i4 = 0;
                }
                xr1Var.setVisibility(i4);
                E5();
                H5();
                G5();
                this.glassEngine.g();
            } else if (i == 5) {
                w5();
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.setSearchFactor(f);
                }
            } else if (i == 6) {
                B5();
            }
        }
    }

    public final void D4(defpackage.u87 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.D4(u87, boolean, boolean):void");
    }

    public final void D5() {
        int i;
        cw1 cw1Var = this.Ca;
        if (cw1Var != null) {
            cw1Var.D5();
        }
        int M = pl.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pl.m + ((int) s7(pl.M(7.0f)));
        at1 at1Var = this.D1;
        if (at1Var != null) {
            i = pl.M(at1Var.F * 35.0f);
        } else {
            i = 0;
        }
        int M2 = pl.M(U6() * 43.0f) + M + i;
        int M3 = pl.M(60.0f) + ((int) this.w.d());
        su suVar = this.a4;
        if (suVar != null) {
            suVar.setPadding(0, M2, 0, M3);
        }
        ri5 ri5Var = this.I1;
        if (ri5Var != null) {
            ri5Var.e.setPadding(0, M2, 0, M3);
            ri5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        hd hdVar = this.Z3;
        if (hdVar != null) {
            l02 l02Var = (l02) hdVar.b;
            l02Var.setFadeZoneTop(M2);
            l02Var.setFadeZoneBottom(M3);
        }
        mn4 mn4Var = this.r2;
        if (mn4Var != null) {
            mn4Var.setTranslationY(M2);
        }
        t8b t8bVar = this.s2;
        if (t8bVar != null) {
            t8bVar.a.setTranslationY(((M2 - M3) / 2.0f) + pl.M(32.0f));
        }
    }

    public final void D6() {
        w87 w87Var;
        fb7 fb7Var = this.y5;
        if (fb7Var != null) {
            ec(fb7Var);
            return;
        }
        TLRPC.WebPage webPage = this.Y5;
        if (webPage != null) {
            fc(true, webPage, false);
            return;
        }
        rv1 rv1Var = this.D5;
        u87 u87Var = this.F5;
        if (rv1Var != null) {
            dc(u87Var, rv1Var);
        } else if (u87Var != null && u87Var != this.m4) {
            cc(u87Var);
        } else {
            y87 y87Var = this.x5;
            if (y87Var != null && (w87Var = y87Var.b) != null) {
                bc(w87Var.e);
                return;
            }
            u87 u87Var2 = this.H5;
            if (u87Var2 != null) {
                ac(true, null, u87Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                fc(false, null, true);
            }
        }
    }

    public final void D7(boolean z) {
        ac(false, null, null, null, null, true, 0, null, false, 0L, null, z);
    }

    public final void D8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                tL_messages_getHistory.peer = getMessagesController().j1(this.l6);
                tL_messages_getHistory.offset_date = this.O7 + 86400;
                tL_messages_getHistory.limit = 1;
                getConnectionsManager().sendRequest(tL_messages_getHistory, new yl(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(qf6.M0(2131747910, null));
        }
    }

    public final void D9() {
        this.Aa = null;
        this.A0.setOnInterceptTouchListener(null);
        Ib(this.m1, true);
        rg2.e(this.currentAccount).a.clear();
    }

    public final void Da(dy5 dy5Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) dy5Var.F;
        fe2 fe2Var = new fe2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new o17(this, dy5Var, (byte) 13), getResourceProvider());
        fe2Var.e(this.l6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(fe2Var.f);
        dy5Var.y0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final lg2 Db(u87 u87Var) {
        if (u87Var != null && !u87Var.O3() && u87Var.l4() && u87Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(u87Var.f1(), this.l6);
            u87Var.I0 = true;
            if (u87Var.P3() || (!u87Var.g4() && !u87Var.S4())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(u87Var);
                bd(arrayList, true);
            }
            return new lg2(this, T, u87Var, (byte) 14);
        }
        return null;
    }

    public final void Dc() {
        long j;
        mz mzVar = this.n8;
        if (mzVar != null) {
            pl.r(mzVar);
        }
        mz mzVar2 = new mz(this, (byte) 7);
        this.n8 = mzVar2;
        if (this.i8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        pl.f3(mzVar2, j);
    }

    public final void Dd() {
        boolean z;
        int i;
        float f;
        org.telegram.ui.ActionBar.a aVar;
        if (this.m0 == null) {
            return;
        }
        int i2 = 0;
        if (k8() && !this.r0 && ((aVar = this.actionBar) == null || !aVar.B())) {
            z = true;
        } else {
            z = false;
        }
        r7 r7Var = this.m0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        r7Var.setVisibility(i);
        r7 r7Var2 = this.j0;
        if (r7Var2 != null && (r7Var2.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = this.j0.getLayoutParams();
            if (!z) {
                i2 = pl.M(48.0f);
            }
            if (layoutParams.width != i2) {
                layoutParams.width = i2;
                this.j0.setLayoutParams(layoutParams);
            }
            r7 r7Var3 = this.j0;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            r7Var3.setAlpha(f);
            this.j0.setClickable(!z);
        }
        ud();
    }

    @Override
    public final List E() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (oe2.T(this.e)) {
            arrayList.add(new wn4(qf6.M0(2131751569, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = qf6.M0(2131751566, null);
                } else {
                    M0 = qf6.M0(2131751567, null);
                }
            } else {
                M0 = qf6.M0(2131751568, null);
            }
            arrayList.add(new wn4(qf6.a0(null, null, 2131751565, M0), new no1(this, (byte) 5)));
            arrayList.add(new wn4(qf6.M0(2131751564, null), new no1(this, (byte) 6)));
        }
        if (this.f == null) {
            arrayList.add(new wn4(qf6.M0(2131751574, null)));
            arrayList.add(new wn4(qf6.M0(2131751573, null), 0.0f, 255.0f, new dn("", (byte) 6)));
            arrayList.add(new wn4(qf6.M0(2131751572, null), 1.0f, 10.0f, new t20(this)));
        }
        return arrayList;
    }

    public final void E4() {
        this.y5 = null;
        if (this.s4 == 0 || this.x4) {
            if (this.x4) {
                this.F5 = this.m4;
            } else {
                this.F5 = null;
            }
            this.D5 = null;
            os1 os1Var = this.a0;
            if (os1Var != null) {
                os1Var.X1(null, null, null);
            }
        }
        D7(false);
        if (this.g4 == 0) {
            getMediaDataController().F(this.l6, this.s4, true);
        }
    }

    public final void E5() {
        int i;
        float f = (1.0f - this.yd.e) * (1.0f - this.wd.e);
        this.y1.setTranslationX((1.0f - f) * pl.M(80.0f));
        this.y1.setAlpha(f);
        x02 x02Var = this.y1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        x02Var.setVisibility(i);
    }

    public final void E7(boolean z) {
        if (this.m3.getTag() != null && !this.s3) {
            if (!this.y3 || this.u3) {
                this.m3.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.v3 = animatorSet;
                    animatorSet.setDuration(150L);
                    this.v3.playTogether(ObjectAnimator.ofFloat(this.m3, View.ALPHA, 0.0f));
                    this.v3.addListener(new br1(this, (byte) 5));
                    this.v3.setStartDelay(this.p3);
                    this.v3.start();
                } else {
                    AnimatorSet animatorSet2 = this.v3;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                        this.v3 = null;
                    }
                    this.m3.setAlpha(0.0f);
                }
                this.p3 = (short) 500;
            }
        }
    }

    public final de2 E8(Context context) {
        fe2 fe2Var = new fe2(context, this.currentAccount, this.j0.getPopupLayout().getSwipeBack(), false, new ur1(this), getResourceProvider());
        this.x1 = fe2Var;
        fe2Var.e(this.l6, c(), null);
        return this.x1.f;
    }

    public final void E9() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = ah7.s1(this.currentAccount).Z3;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = e21.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    gm1 gm1Var = new gm1(this, (byte) 12);
                    gm1 gm1Var2 = new gm1(this, (byte) 13);
                    Pattern pattern = rj.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String x2 = pl.x2(null, 2131624038);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new gj((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(dmb.e(pl.M(320.0f), pl.M(127.17949f), x2)));
                    frameLayout.addView(view, sye.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.W = frameLayout;
                    qdVar.P0 = 0.3974359f;
                    qdVar.S = qf6.M0(2131749327, null);
                    qdVar.U = pl.U2(qf6.M0(2131749328, null));
                    alertDialog$Builder.j(qf6.M0(2131749329, null), gm1Var);
                    alertDialog$Builder.g(qf6.M0(2131752562, null), gm1Var2);
                    showDialog(qdVar);
                }
            }
        }
    }

    public final void Ea(long j) {
        int i = 0;
        if (j < 0) {
            if (j == a()) {
                this.p1.e(true, false);
            } else if (getMessagesController().n2(j)) {
                showDialog(new oq2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new cw1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.p1.e(true, false);
                return;
            }
            e f0 = ps0.f0(this.currentAccount, j);
            if (f0 != null) {
                presentFragment(f0);
                return;
            }
            Bundle k = x07.k(j, "user_id");
            if (this.h != null && j == this.f.id) {
                k.putLong("dialog_id", this.l6);
            }
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            TLRPC.User user = this.f;
            if (user != null && user.id == j) {
                i = 1;
            }
            profileActivity.y3(i);
            presentFragment(profileActivity);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", j);
            bundle2.putBoolean("my_profile", true);
            presentFragment(new ProfileActivity(bundle2, null));
        }
    }

    public final hn1 Eb(u87 u87Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (u87Var != null && !u87Var.O3() && u87Var.l4()) {
            TLRPC.Message message = u87Var.k;
            if (message.destroyTime == 0 && (i = message.ttl) > 0) {
                if (z) {
                    if (i != Integer.MAX_VALUE) {
                        z2 = true;
                        i2 = i;
                    } else {
                        i2 = 0;
                        z2 = false;
                    }
                    message.destroyTime = getConnectionsManager().getCurrentTime() + i2;
                    if (this.h != null) {
                        getMessagesController().x3(this.l6, i2, u87Var.k.random_id);
                        return null;
                    }
                    getMessagesController().y3(this.l6, u87Var.f1(), null, i2, 0L, z2);
                    return null;
                }
                return new hn1(this, u87Var, (byte) 7);
            }
        }
        return null;
    }

    public final void Ec(int i) {
        int i2;
        boolean z;
        if (!this.ob && (i2 = i - this.D0.K) >= 0) {
            ArrayList arrayList = this.M6;
            if (i2 < arrayList.size()) {
                u87 u87Var = (u87) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.o6;
                if (sparseArrayArr[0].get(u87Var.f1(), null) == null && sparseArrayArr[1].get(u87Var.f1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (u87) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (u87) sparseArrayArr[1].valueAt(i4));
                }
                mc9 mc9Var = this.A0;
                ?? obj = new Object();
                obj.d = this;
                obj.b = z;
                obj.c = sparseArray;
                if (!mc9Var.c2) {
                    mc9Var.l2 = new int[2];
                    mc9Var.v1(mc9Var, true);
                    mc9Var.g2 = obj;
                    mc9Var.c2 = true;
                    mc9Var.f2 = i;
                    mc9Var.e2 = i;
                }
            }
        }
    }

    public final void Ed() {
        int i;
        p7 p7Var = this.o0;
        if (p7Var == null) {
            return;
        }
        if (getMessagesController().l4.y(a()) && getMessagesController().l4.s(a())) {
            i = 0;
        } else {
            i = 8;
        }
        p7Var.e(i);
    }

    @Override
    public final boolean F() {
        return false;
    }

    public final void F4(u87 u87Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
        String M0 = qf6.M0(2131689472, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.j(qf6.M0(2131747545, null), null);
        if (u87Var.D == 3) {
            qdVar.U = qf6.M0(2131747896, null);
        } else {
            qdVar.U = qf6.a0("NoHandleAppInstalled", null, 2131747923, u87Var.F0().mime_type);
        }
        showDialog(qdVar);
    }

    public final void F5() {
        cw1 cw1Var = this.Ca;
        if (cw1Var != null) {
            cw1Var.F5();
        }
        float f = 0.0f;
        if (!this.ob) {
            f = pl.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float s7 = s7(pl.M(7.0f)) + f;
        if (this.g2 != null) {
            s7 += t7(f7c.a);
        }
        if (this.D1 != null) {
            s7 += pl.M(35.0f) * this.D1.F;
        }
        this.Z.setFadeZoneTop((int) ((U6() * pl.M(43.0f)) + s7));
    }

    public final void F6(CharSequence charSequence, ArrayList arrayList) {
        if (this.H5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            u87 u87Var = this.H5;
            if (!isEmpty) {
                u87Var.y1 = charSequence;
                u87Var.z1 = arrayList;
            } else if (u87Var.G3()) {
                u87 u87Var2 = this.H5;
                u87Var2.y1 = "";
                u87Var2.z1 = new ArrayList();
            } else {
                os1 os1Var = this.a0;
                if (os1Var != null) {
                    this.H5.y1 = os1Var.getFieldText();
                    u87 u87Var3 = this.H5;
                    if (u87Var3.y1 == null && !TextUtils.isEmpty(u87Var3.k.message)) {
                        this.H5.y1 = "";
                    }
                }
            }
        }
    }

    public final void F7(boolean z) {
        if (this.n3.getTag() != null && !this.t3) {
            if (!this.z3 || this.u3) {
                this.n3.setTag(null);
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x3, 0.0f);
                    this.w3 = ofFloat;
                    ofFloat.setDuration(150L);
                    this.w3.addUpdateListener(new tm1(this, (byte) 0));
                    this.w3.addListener(new br1(this, (byte) 7));
                    this.w3.setStartDelay(this.p3);
                    this.w3.start();
                } else {
                    ValueAnimator valueAnimator = this.w3;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.w3 = null;
                    }
                    this.x3 = 0.0f;
                    Tc();
                }
                this.p3 = (short) 500;
            }
        }
    }

    public final void F8() {
        if (ah7.s1(this.currentAccount).p2(this.l6, c(), null)) {
            yd(true);
            pl.f3(new bq1(this, (byte) 4), 150L);
            this.j0.U(null, null);
            if (getParentActivity() != null) {
                c41.z(this, 4, 0, this.Da).j();
                return;
            }
            return;
        }
        View view = this.t1.j;
        if (view instanceof a8) {
            ((a8) view).b();
        }
    }

    public final void F9(TLRPC.TL_game tL_game, u87 u87Var, String str, long j) {
        nc(tL_game, u87Var, str, false, j);
        SharedPreferences.Editor edit = ah7.s1(this.currentAccount).Z3.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Fa(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = dda.q(1, str);
            PhotoViewer.r0().T1(null, this, this.Da);
            ArrayList arrayList = new ArrayList();
            ms6 ms6Var = new ms6(0, str, 0, true, 0, 0);
            ms6Var.a = charSequence;
            arrayList.add(ms6Var);
            if (PhotoViewer.r0().V0()) {
                PhotoViewer.r0().z(false, false);
            }
            PhotoViewer.r0().o1(arrayList, 0, 0, false, new wt1(this, q, arrayList), this);
            return;
        }
        F6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.l6;
        u87 u87Var = this.F5;
        u87 u87Var2 = this.m4;
        dda.a0(0, 0, j, 0L, 0L, j7(), accountInstance, this.D5, u87Var, u87Var2, this.H5, this.y5, X6(), null, null, str, null, null, null, null, true, false, false);
        E4();
    }

    public final void Fb(int i, ArrayList arrayList, boolean z) {
        String str;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Uri uri = (Uri) arrayList.get(i2);
            String uri2 = uri.toString();
            if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
                try {
                    String str2 = uri2.split("/1/")[1];
                    int indexOf = str2.indexOf("/ACTUAL");
                    if (indexOf != -1) {
                        uri = Uri.parse(URLDecoder.decode(str2.substring(0, indexOf), "UTF-8"));
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
            if (!e21.b) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(uri);
                arrayList4 = arrayList5;
            } else {
                String T0 = pl.T0(uri);
                if (T0 == null) {
                    String uri3 = uri.toString();
                    String q = MediaController.q(-1L, uri, "file");
                    if (q == null) {
                        Ub();
                    } else {
                        str = uri3;
                        T0 = q;
                    }
                } else {
                    str = T0;
                }
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    arrayList3 = new ArrayList();
                }
                ArrayList arrayList6 = arrayList2;
                ArrayList arrayList7 = arrayList3;
                arrayList6.add(T0);
                arrayList7.add(str);
                arrayList2 = arrayList6;
                arrayList3 = arrayList7;
            }
        }
        if (arrayList2 == null && arrayList4 == null) {
            return;
        }
        G6();
        dda.U(i, this.l6, 0L, 0L, 0L, getAccountInstance(), this.D5, null, this.F5, this.m4, this.H5, null, null, X6(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        D7(false);
    }

    public final void Fc() {
        pl.e0(this.A0, new sa((byte) 2, this, R7()));
    }

    public final void Fd(ric ricVar) {
        int i;
        int i2;
        xr1 xr1Var = this.A0;
        if (xr1Var != null) {
            if (!this.R4 && this.c8 != null) {
                int childCount = xr1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i3);
                    if (childAt instanceof md2) {
                        u87 messageObject = ((md2) childAt).getMessageObject();
                        u87 u87Var = this.c8;
                        if (messageObject == u87Var) {
                            ArrayList arrayList = this.M6;
                            if (arrayList.indexOf(u87Var) >= 0) {
                                i = arrayList.indexOf(this.c8) + this.D0.K;
                                i2 = h7(childAt);
                            }
                        }
                    }
                    i3++;
                }
            }
            i = -1;
            i2 = 0;
            int childCount2 = this.A0.getChildCount();
            os1 os1Var = this.a0;
            if (os1Var != null) {
                os1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.A0.getChildAt(i4);
                if (childAt2 instanceof md2) {
                    md2 md2Var = (md2) childAt2;
                    u87 messageObject2 = md2Var.getMessageObject();
                    if (((Boolean) ricVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        md2Var.z3(messageObject2, md2Var.getCurrentMessagesGroup(), md2Var.K2(), md2Var.L2(), md2Var.C2(), md2Var.G2());
                        lu1 lu1Var = this.D0;
                        this.A0.getClass();
                        lu1Var.L(RecyclerView.S(md2Var));
                    }
                }
            }
            if (i != -1) {
                this.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final void G(float f, int i) {
        if (i == 2 && f == 0.0f) {
            dm8 dm8Var = this.Fd;
            if (dm8Var != null) {
                this.m1.removeView(dm8Var);
                this.Fd = null;
            }
            os1 os1Var = this.a0;
            if (os1Var != null) {
                os1Var.n1();
            }
        }
    }

    public final void G4() {
        long j;
        re2 re2Var = this.oa;
        if (re2Var != null) {
            if (this.x4) {
                if (re2Var.I != null) {
                    if (getParentLayout() != null) {
                        de0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.r4, this.l6, this.Ua, this.Ta);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.oa.I;
                    long j2 = this.l6;
                    int i = this.Ta;
                    int i2 = this.Ua;
                    if (getParentLayout() != null) {
                        de0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.oa.a);
                    bundle.putInt("dialog_filter_id", this.oa.b);
                    bundle.putBoolean("pulled", true);
                    cw1 h = lr4.h(this, -this.l6, this.oa.I, 0, bundle);
                    h.qa = true;
                    Od = true;
                    presentFragment(h, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = re2Var.H;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                B4();
                re2 re2Var2 = this.oa;
                TLRPC.Chat chat3 = re2Var2.H;
                long j4 = re2Var2.a0;
                int i3 = re2Var2.a;
                int i4 = re2Var2.b;
                if (getParentLayout() != null) {
                    de0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
                }
                Bundle bundle2 = new Bundle();
                TLRPC.Chat chat4 = this.oa.H;
                if (chat4 != null) {
                    j3 = chat4.id;
                }
                bundle2.putLong("chat_id", j3);
                bundle2.putInt("dialog_folder_id", this.oa.a);
                bundle2.putInt("dialog_filter_id", this.oa.b);
                bundle2.putBoolean("pulled", true);
                ah7.s1(this.currentAccount).Z3.edit().remove("diditem" + this.oa.a0).apply();
                cw1 cw1Var = new cw1(bundle2);
                ArrayList arrayList = this.Ub;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.Ub;
                    cw1Var.Ub = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                cw1Var.qa = true;
                Od = true;
                presentFragment(cw1Var, true);
            }
        }
    }

    public final void G5() {
        if (this.b1 != null) {
            this.b1.setPadding(pl.M(7.0f) + ((int) ((1.0f - U6()) * (1.0f - this.yd.e) * n7())), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
        }
    }

    public final void G6() {
        CharSequence charSequence;
        os1 os1Var = this.a0;
        if (os1Var != null) {
            charSequence = os1Var.getFieldText();
        } else {
            charSequence = null;
        }
        F6(charSequence, null);
    }

    public final void G7(boolean z) {
        if (!z) {
            gk5 gk5Var = this.B2;
            if (gk5Var != null) {
                gk5Var.f(true);
            }
            gk5 gk5Var2 = this.v2;
            if (gk5Var2 != null) {
                gk5Var2.f(true);
            }
            gk5 gk5Var3 = this.x2;
            if (gk5Var3 != null) {
                gk5Var3.f(true);
            }
        }
        gk5 gk5Var4 = this.A2;
        if (gk5Var4 != null) {
            gk5Var4.f(true);
        }
        gk5 gk5Var5 = this.z2;
        if (gk5Var5 != null) {
            gk5Var5.f(true);
        }
        gk5 gk5Var6 = this.I2;
        if (gk5Var6 != null) {
            gk5Var6.f(true);
        }
        gk5 gk5Var7 = this.J2;
        if (gk5Var7 != null) {
            gk5Var7.f(true);
        }
        gk5 gk5Var8 = this.C2;
        if (gk5Var8 != null) {
            gk5Var8.f(true);
        }
        gk5 gk5Var9 = this.D2;
        if (gk5Var9 != null) {
            gk5Var9.f(true);
        }
        atc atcVar = this.K2;
        if (atcVar != null) {
            atcVar.f(true);
        }
        gk5 gk5Var10 = this.Y0;
        if (gk5Var10 != null) {
            gk5Var10.f(true);
        }
        gk5 gk5Var11 = this.a1;
        if (gk5Var11 != null) {
            gk5Var11.f(true);
        }
        gk5 gk5Var12 = this.Z0;
        if (gk5Var12 != null) {
            gk5Var12.f(true);
        }
    }

    public final void G8() {
        if (this.m3.getAlpha() != 0.0f && !this.actionBar.B() && !b8()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.m3.getCustomDate() * 1000);
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            calendar.clear();
            calendar.set(i, i2, i3);
            l8((int) (calendar.getTime().getTime() / 1000));
        }
    }

    public final void G9(int i) {
        this.actionBar.getActionBarMenuOnItemClick().b(i);
    }

    public final void Ga() {
        this.g6 = true;
        this.fragmentBeginToShow = true;
        this.ua = null;
        this.m1.invalidate();
        this.m1.setSkipBackgroundDrawing(false);
        this.ra = false;
        this.fragmentView.setAlpha(1.0f);
        this.p1.setTranslationY(0.0f);
        this.p1.getAvatarImageView().setScaleX(1.0f);
        this.p1.getAvatarImageView().setScaleY(1.0f);
        this.p1.getAvatarImageView().setAlpha(1.0f);
    }

    public final void Gb(u87 u87Var, md2 md2Var, int i, boolean z) {
        boolean z2;
        p87 u7 = u7(u87Var);
        boolean z3 = false;
        if (u7 != null) {
            ArrayList arrayList = u7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.o6[i].indexOfKey(((u87) arrayList.get(i2)).f1()) < 0) {
                        break;
                    }
                    i2++;
                } else {
                    u7 = null;
                    break;
                }
            }
        }
        if (u7 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        md2Var.setDrawSelectionBackground(z2);
        if (u7 == null) {
            z3 = true;
        }
        md2Var.o3(true, z3, z);
    }

    public final void Gc(boolean z) {
        if (!getMessagesController().p2(this.l6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.l6, c(), true);
                return;
            }
            ly0 C = rj.C(this.l6, c(), this.Da, this);
            boolean X7 = X7();
            C.g0 = X7;
            C.h = X7;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.l6, c(), false);
        if (!z) {
            c41.z(this, 4, 0, this.Da).j();
        }
    }

    public final void Gd(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.Gd(boolean):void");
    }

    public final void H4(boolean z, boolean z2) {
        long j;
        TLRPC.DraftMessage T;
        Long l;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j2;
        u87 u87Var;
        TLRPC.TL_forumTopic f;
        TLRPC.Message message2;
        u87 u87Var2;
        String str;
        int Y;
        TLRPC.SuggestedPost suggestedPost;
        long j3;
        int i;
        long j4;
        Paint.FontMetricsInt fontMetricsInt;
        pm pmVar;
        TLRPC.InputReplyTo inputReplyTo;
        long j5;
        TLRPC.Message message3;
        Pair pair;
        Long l2;
        TLRPC.DraftMessage draftMessage;
        if (this.a0 != null) {
            int i2 = this.g4;
            int i3 = 8;
            if (i2 == 0 || i2 == 8 || (i2 == 3 && getUserConfig().e() == e7())) {
                long j6 = 0;
                if (this.g4 == 8) {
                    if (oe2.p0(this.e)) {
                        if (this.s4 == 0 && oe2.A(this.currentAccount, this.e, 24)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                rv1 rv1Var = null;
                rv1 rv1Var2 = null;
                rv1Var = null;
                rv1Var = null;
                rv1Var = null;
                if (U7()) {
                    bm6 bm6Var = (bm6) getMediaDataController().u1.f(this.l6);
                    if (bm6Var != null && bm6Var.m() > 0) {
                        pair = new Pair(Long.valueOf(bm6Var.j(0)), bm6Var.n(0));
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        l2 = (Long) pair.first;
                        draftMessage = (TLRPC.DraftMessage) pair.second;
                    } else {
                        l2 = null;
                        draftMessage = null;
                    }
                    T = draftMessage;
                    l = l2;
                } else {
                    iw6 mediaDataController = getMediaDataController();
                    long j7 = this.l6;
                    if (this.g4 == 3) {
                        j = 0;
                    } else {
                        j = this.s4;
                    }
                    T = mediaDataController.T(j7, j);
                    l = null;
                }
                os1 os1Var = this.a0;
                if (T != null) {
                    richMessage = T.rich_message;
                } else {
                    richMessage = null;
                }
                os1Var.setRichDraftPreview(richMessage);
                dw6 U = iw6.d0(this.currentAccount).U(this.l6, c());
                if (T != null && (inputReplyTo = T.reply_to) != null && inputReplyTo.reply_to_msg_id != 0) {
                    iw6 mediaDataController2 = getMediaDataController();
                    long j8 = this.l6;
                    if (l != null) {
                        j5 = l.longValue();
                    } else {
                        j5 = this.s4;
                    }
                    bm6 bm6Var2 = (bm6) mediaDataController2.v1.f(j8);
                    if (bm6Var2 == null) {
                        message3 = null;
                    } else {
                        message3 = (TLRPC.Message) bm6Var2.f(j5);
                    }
                    message = message3;
                } else {
                    message = null;
                }
                if ((!z2 || T == null) && this.a0.getFieldText() != null && (this.g4 != 0 || getUserConfig().e() != a() || T == null || this.Xc >= T.date)) {
                    if (z && T == null) {
                        this.a0.setFieldText("");
                        this.a0.setEffectId(0L);
                        D7(true);
                    }
                } else if (U != null) {
                    this.a0.setVoiceDraft(U);
                } else if (T != null) {
                    this.Xc = T.date;
                    os1 os1Var2 = this.a0;
                    os1Var2.M3 = null;
                    os1Var2.N3 = !T.no_webpage;
                    boolean isEmpty = T.entities.isEmpty();
                    ?? r11 = T.message;
                    if (!isEmpty) {
                        r11 = SpannableStringBuilder.valueOf(r11);
                        Collections.sort(T.entities, iw6.g2);
                        int i4 = 0;
                        while (i4 < T.entities.size()) {
                            TLRPC.MessageEntity messageEntity = T.entities.get(i4);
                            if (!(messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName)) {
                                if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                                    j3 = j6;
                                    i = i3;
                                    j4 = ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id;
                                } else {
                                    j3 = j6;
                                    i = i3;
                                    if (!(messageEntity instanceof TLRPC.TL_messageEntityCode) && !(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                                        if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                            ?? obj = new Object();
                                            obj.a |= 1;
                                            qsb qsbVar = new qsb(obj, 0);
                                            int i5 = messageEntity.offset;
                                            iw6.f(qsbVar, i5, messageEntity.length + i5, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                            ?? obj2 = new Object();
                                            obj2.a |= 2;
                                            qsb qsbVar2 = new qsb(obj2, 0);
                                            int i6 = messageEntity.offset;
                                            iw6.f(qsbVar2, i6, messageEntity.length + i6, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                            ?? obj3 = new Object();
                                            obj3.a |= i;
                                            qsb qsbVar3 = new qsb(obj3, 0);
                                            int i7 = messageEntity.offset;
                                            iw6.f(qsbVar3, i7, messageEntity.length + i7, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                            ?? obj4 = new Object();
                                            obj4.a |= 16;
                                            qsb qsbVar4 = new qsb(obj4, 0);
                                            int i8 = messageEntity.offset;
                                            iw6.f(qsbVar4, i8, messageEntity.length + i8, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                            iec iecVar = new iec(messageEntity.url, null);
                                            int i9 = messageEntity.offset;
                                            r11.setSpan(iecVar, i9, messageEntity.length + i9, 33);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                            ?? obj5 = new Object();
                                            obj5.a |= 256;
                                            qsb qsbVar5 = new qsb(obj5, 0);
                                            int i10 = messageEntity.offset;
                                            iw6.f(qsbVar5, i10, messageEntity.length + i10, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
                                            int i11 = messageEntity.offset;
                                            b79.e(r11, i11, messageEntity.length + i11, messageEntity.collapsed);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                            try {
                                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                                            } catch (Exception e) {
                                                ve4.g(e, false);
                                                fontMetricsInt = null;
                                            }
                                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                            if (tL_messageEntityCustomEmoji.document != null) {
                                                pmVar = new pm(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                            } else {
                                                pmVar = new pm(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                            }
                                            int i12 = messageEntity.offset;
                                            r11.setSpan(pmVar, i12, messageEntity.length + i12, 33);
                                        }
                                    } else {
                                        ?? obj6 = new Object();
                                        obj6.a |= 4;
                                        qsb qsbVar6 = new qsb(obj6, 0);
                                        int i13 = messageEntity.offset;
                                        iw6.f(qsbVar6, i13, messageEntity.length + i13, r11, true);
                                    }
                                    i4++;
                                    i3 = i;
                                    j6 = j3;
                                }
                            } else {
                                j3 = j6;
                                i = i3;
                                j4 = ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id;
                            }
                            if (messageEntity.offset + messageEntity.length < r11.length() && r11.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            jec jecVar = new jec(String.valueOf(j4), 3, null);
                            int i14 = messageEntity.offset;
                            r11.setSpan(jecVar, i14, messageEntity.length + i14, 33);
                            i4++;
                            i3 = i;
                            j6 = j3;
                        }
                    }
                    j2 = j6;
                    this.a0.P1(r11, true);
                    if (getArguments().getBoolean("hasUrl", false)) {
                        this.a0.setSelection(T.message.indexOf(10) + 1);
                        pl.f3(new bq1(this, (byte) 1), 700L);
                    }
                    this.a0.setEffectId(T.effect);
                    if (T != null && (suggestedPost = T.suggested_post) != null) {
                        fb7 b = fb7.b(suggestedPost);
                        this.y5 = b;
                        ec(b);
                    }
                    u87Var = this.F5;
                    if (u87Var != null || this.m4 == u87Var) {
                        if (message == null && ((u87Var2 = this.m4) == null || u87Var2.f1() != message.id)) {
                            u87 u87Var3 = new u87(this.currentAccount, message, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.F5 = u87Var3;
                            TLRPC.InputReplyTo inputReplyTo2 = T.reply_to;
                            if (inputReplyTo2 != null) {
                                int i15 = inputReplyTo2.flags;
                                if ((i15 & 4) != 0 || inputReplyTo2.quote_rich != null) {
                                    ArrayList<TL_iv.RichText> arrayList = inputReplyTo2.quote_rich;
                                    int i16 = -1;
                                    if (arrayList != null) {
                                        int i17 = inputReplyTo2.quote_offset;
                                        if (!arrayList.isEmpty()) {
                                            u87.B0(u87Var3.k);
                                            ?? obj7 = new Object();
                                            obj7.a = u87Var3;
                                            obj7.b = -1;
                                            obj7.c = -1;
                                            obj7.d = -1;
                                            obj7.m = true;
                                            obj7.e(i17, arrayList);
                                            rv1Var2 = obj7;
                                        }
                                        this.D5 = rv1Var2;
                                    } else {
                                        String str2 = inputReplyTo2.quote_text;
                                        if ((i15 & 16) != 0) {
                                            i16 = inputReplyTo2.quote_offset;
                                        }
                                        TLRPC.Message message4 = u87Var3.k;
                                        if (message4 != null && (str = message4.message) != null && str2 != null && (Y = u87.Y(i16, str, str2)) >= 0) {
                                            u87.B0(u87Var3.k);
                                            rv1Var = new rv1(Y, str2.length() + Y, u87Var3);
                                        }
                                        this.D5 = rv1Var;
                                    }
                                }
                            }
                            h5(false);
                            rv1 rv1Var3 = this.D5;
                            u87 u87Var4 = this.F5;
                            if (rv1Var3 != null) {
                                dc(u87Var4, rv1Var3);
                            } else {
                                cc(u87Var4);
                            }
                            Oc(false);
                            return;
                        } else if (l == null && l.longValue() != j2 && this.e != null && (f = getMessagesController().j4.f(this.e.id, l.longValue())) != null && (message2 = f.topicStartMessage) != null) {
                            u87 u87Var5 = new u87(this.currentAccount, message2, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.F5 = u87Var5;
                            u87Var5.j1 = f;
                            cc(u87Var5);
                            Oc(false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                j2 = 0;
                if (T != null) {
                    fb7 b2 = fb7.b(suggestedPost);
                    this.y5 = b2;
                    ec(b2);
                }
                u87Var = this.F5;
                if (u87Var != null) {
                }
                if (message == null) {
                }
                if (l == null) {
                }
            }
        }
    }

    public final void H5() {
        float f = this.V9;
        at1 at1Var = this.D1;
        if (at1Var != null) {
            at1Var.setTranslationY(f);
            f += pl.M(35.0f) * this.D1.F;
        }
        ls1 ls1Var = this.E1;
        if (ls1Var != null) {
            ls1Var.setTranslationY(f);
        }
        float U6 = (U6() * pl.M(43.0f)) + f;
        j7c j7cVar = this.g2;
        f7c f7cVar = f7c.a;
        if (j7cVar != null) {
            j7cVar.setSideMenuBackgroundMarginTop((U6() * s7(pl.M(7.0f))) + U6);
            float t7 = t7(f7cVar);
            float a = ure.a(this.yd.e);
            float U62 = U6();
            U6 += ure.a(Math.min(yze.a(ure.a(a), 0.0f, 1.0f), yze.a(ure.a(U62), 0.0f, 1.0f))) * t7;
        }
        y02 y02Var = this.b1;
        if (y02Var != null) {
            y02Var.setTranslationY((U6 - pl.M(5.0f)) - (U6() * t7(f7cVar)));
        }
    }

    public final void H6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.s8 != null && !oe2.r0(chat) && !this.e.creator) {
            TLRPC.ChatFull chatFull = this.s8;
            long j = chatFull.inviterId;
            if (j != 0) {
                this.r = j;
                return;
            }
            TLRPC.ChatParticipants chatParticipants = chatFull.participants;
            if (chatParticipants != null) {
                TLRPC.ChatParticipant chatParticipant = chatParticipants.self_participant;
                if (chatParticipant != null) {
                    this.r = chatParticipant.inviter_id;
                    return;
                }
                long e = getUserConfig().e();
                int size = this.s8.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant2 = this.s8.participants.participants.get(i);
                    if (chatParticipant2.user_id == e) {
                        this.r = chatParticipant2.inviter_id;
                        return;
                    }
                }
            }
            if (z && this.r == 0) {
                getMessagesController().E(this.e.id, false);
            }
        }
    }

    public final void H7() {
        ValueAnimator valueAnimator = this.Vb;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        fm1 fm1Var = this.o3;
        if (fm1Var != null && fm1Var.getTag() != null) {
            this.o3.setTag(null);
            fm1 fm1Var2 = this.o3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new pm1(this, fm1Var2, (byte) 1));
            ofFloat.addListener(new v5(this, fm1Var2, (byte) 7));
            ofFloat.setDuration(150L);
            this.Vb = ofFloat;
            ofFloat.start();
        }
    }

    public final void H8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        dda.B(this.currentAccount).t0(tL_document, str, this.l6, this.F5, this.m4, null, this.D5, null, z, i, 0, false, obj, X6(), 0L, j7(), this.y5);
    }

    public final void H9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.l6;
        aw1 aw1Var = this.Da;
        int i4 = ob2.M;
        ly0 ly0Var = new ly0(1, (stb) aw1Var, (Context) parentActivity, false);
        ly0Var.I(wtb.h5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624078, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pl.M(80.0f);
        int i5 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i5, aw1Var));
        qub M2 = uub.M(i5);
        imageView.setBackground(K);
        uub.j(imageView, K, M2, null, aw1Var);
        linearLayout.addView((View) imageView, sye.t(80, 80, 1, 0, 16, 0, 16));
        boolean N3 = ah7.s1(i3).N3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        int i6 = wtb.j5;
        uub.X(textView, i6, aw1Var);
        textView.setTextSize(1, 20.0f);
        if (N3) {
            i = 2131746752;
        } else {
            i = 2131746753;
        }
        textView.setText(qf6.M0(i, null));
        linearLayout.addView(textView, sye.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        uub.X(textView2, i6, aw1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = mhc.k(ah7.s1(i3).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (N3) {
            i2 = 2131746750;
        } else {
            i2 = 2131746751;
        }
        ep9.q(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, sye.t(-1, -2, 1, 12, 9, 12, 19));
        if (!N3) {
            up8 up8Var = new up8(aw1Var, parentActivity, true);
            up8Var.setOnClickListener(new zg(ly0Var, (byte) 4));
            up8Var.c(qf6.M0(2131746754, null), false, false);
            linearLayout.addView(up8Var, sye.t(-1, 48, 1, 0, 0, 0, 4));
        }
        ly0Var.N = linearLayout;
        ly0Var.show();
    }

    public final void Ha(long j, boolean z) {
        if (this.g2 != null && mhc.w(this.f)) {
            this.g2.setAllTopicsHidden(true);
        }
        this.e6.put(j, 1);
        i6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 0, new xo1(this, j, z), new vo0(this, j, (byte) 2));
        this.D0.J(false);
    }

    public final void Hb(TLRPC.ChatTheme chatTheme) {
        boolean z;
        boolean z2;
        if (this.Da != null && this.Ba == null) {
            zub c = zub.c(chatTheme);
            rg2 e = rg2.e(this.currentAccount);
            e.q(this.l6, zub.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                i14 g = e.g(c);
                if (g == null) {
                    g = new i14(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.k();
                    g.m(this.currentAccount);
                }
                i14 i14Var = g;
                aw1 aw1Var = this.Da;
                TLRPC.WallPaper wallPaper = aw1Var.g;
                if (this.h6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                aw1Var.q(i14Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                gm1 gm1Var = new gm1(this, (byte) 22);
                String str = c.b;
                if (c.b()) {
                    gm1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    i14 i14Var2 = (i14) e.e.get(str);
                    if (i14Var2 != null) {
                        i14Var2.k();
                        gm1Var.onComplete(i14Var2);
                    } else {
                        gm1Var.onComplete(null);
                    }
                } else {
                    e.o(new pg2(c, gm1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.l6);
            aw1 aw1Var2 = this.Da;
            i14 i14Var3 = aw1Var2.f;
            if (this.h6 != 0) {
                z = true;
            } else {
                z = false;
            }
            aw1Var2.q(i14Var3, c2, z, null, false);
        }
    }

    public final void Hc(p7 p7Var, boolean z) {
        Set set;
        if (p7Var != null) {
            if (z) {
                set = this.V0;
            } else {
                set = this.U0;
            }
            set.add(p7Var);
        }
    }

    @Override
    public final void I(final ms6 ms6Var, final pkc pkcVar, final boolean z, final int i, final boolean z2, long j) {
        if (ms6Var == null) {
            return;
        }
        this.vd.a(false, true);
        u87 u87Var = this.H5;
        if (u87Var != null && u87Var.q5() && !oe2.z(this.currentAccount, 24, u87.B0(this.H5.k))) {
            fb7 fb7Var = this.y5;
            if (fb7Var == null) {
                fb7Var = fb7.b(this.H5.k.suggested_post);
            }
            if (!c3b.R(this.currentAccount, fb7Var.a)) {
                vc(fb7Var);
                return;
            }
        }
        if (pkcVar != null && pkcVar.s) {
            jn1 jn1Var = new jn1(this, (byte) 15);
            this.I7 = jn1Var;
            pl.f3(jn1Var, 3000L);
        }
        F6(ms6Var.a, ms6Var.n);
        rj.Y(this.currentAccount, a(), 1, new qic() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                cw1 cw1Var = cw1.this;
                u87 u87Var2 = cw1Var.H5;
                ms6 ms6Var2 = ms6Var;
                pkc pkcVar2 = pkcVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (u87Var2 != null && u87Var2.q5()) {
                    fb7 fb7Var2 = cw1Var.y5;
                    if (fb7Var2 == null) {
                        fb7Var2 = fb7.b(cw1Var.H5.k.suggested_post);
                    }
                    fb7 fb7Var3 = fb7Var2;
                    if (ms6Var2.b) {
                        k5 accountInstance = cw1Var.getAccountInstance();
                        String str = ms6Var2.I;
                        String str2 = ms6Var2.g;
                        TLRPC.Photo photo = ms6Var2.e;
                        long j2 = cw1Var.l6;
                        u87 u87Var3 = cw1Var.H5;
                        u87 u87Var4 = cw1Var.m4;
                        rv1 rv1Var = cw1Var.D5;
                        ArrayList arrayList = ms6Var2.n;
                        int i3 = ms6Var2.x;
                        boolean z5 = ms6Var2.M;
                        CharSequence charSequence = ms6Var2.a;
                        dda.a0(i3, i2, j2, ms6Var2.y, l.longValue(), cw1Var.j7(), accountInstance, rv1Var, u87Var3, u87Var4, null, fb7Var3, cw1Var.X6(), pkcVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (ms6Var2.h != null) {
                        dda.Y(cw1Var.getAccountInstance(), ms6Var2.h, ms6Var2.c, null, cw1Var.l6, cw1Var.H5, cw1Var.m4, cw1Var.D5, ms6Var2.n, ms6Var2.r, null, ms6Var2.x, null, pkcVar2, z3, i2, z4, ms6Var2.a, cw1Var.X6(), ms6Var2.y, l.longValue(), cw1Var.j7(), fb7Var3);
                    } else if (ms6Var2.I != null) {
                        dda.Y(cw1Var.getAccountInstance(), ms6Var2.I, ms6Var2.c, null, cw1Var.l6, cw1Var.H5, cw1Var.m4, cw1Var.D5, ms6Var2.n, ms6Var2.r, null, ms6Var2.x, null, pkcVar2, z3, i2, z4, ms6Var2.a, cw1Var.X6(), ms6Var2.y, l.longValue(), cw1Var.j7(), fb7Var3);
                    }
                } else if (ms6Var2.b) {
                    k5 accountInstance2 = cw1Var.getAccountInstance();
                    String str3 = ms6Var2.I;
                    String str4 = ms6Var2.g;
                    TLRPC.Photo photo2 = ms6Var2.e;
                    long j3 = cw1Var.l6;
                    u87 u87Var5 = cw1Var.F5;
                    u87 u87Var6 = cw1Var.m4;
                    rv1 rv1Var2 = cw1Var.D5;
                    ArrayList arrayList2 = ms6Var2.n;
                    int i4 = ms6Var2.x;
                    u87 u87Var7 = cw1Var.H5;
                    boolean z6 = ms6Var2.M;
                    CharSequence charSequence2 = ms6Var2.a;
                    dda.a0(i4, i2, j3, ms6Var2.y, l.longValue(), cw1Var.j7(), accountInstance2, rv1Var2, u87Var5, u87Var6, u87Var7, cw1Var.y5, cw1Var.X6(), pkcVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (ms6Var2.h != null) {
                    dda.Y(cw1Var.getAccountInstance(), ms6Var2.h, ms6Var2.c, null, cw1Var.l6, cw1Var.F5, cw1Var.m4, cw1Var.D5, ms6Var2.n, ms6Var2.r, null, ms6Var2.x, cw1Var.H5, pkcVar2, z3, i2, z4, ms6Var2.a, cw1Var.X6(), ms6Var2.y, l.longValue(), cw1Var.j7(), cw1Var.y5);
                } else if (ms6Var2.I != null) {
                    dda.Y(cw1Var.getAccountInstance(), ms6Var2.I, ms6Var2.c, null, cw1Var.l6, cw1Var.F5, cw1Var.m4, cw1Var.D5, ms6Var2.n, ms6Var2.r, null, ms6Var2.x, cw1Var.H5, pkcVar2, z3, i2, z4, ms6Var2.a, cw1Var.X6(), ms6Var2.y, l.longValue(), cw1Var.j7(), cw1Var.y5);
                }
                cw1Var.E4();
            }
        }, j);
    }

    public final boolean I4() {
        if (!oe2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!mhc.w(user) || !user.bot_forum_sidebar) {
                if (!mhc.w(this.f) && !oe2.a(this.e)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void I5() {
        ArrayList arrayList;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i;
        u87 u87Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.N6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            bm6 bm6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= size) {
                    break;
                }
                u87 u87Var2 = (u87) sparseArray.valueAt(i3);
                if (u87Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(u87Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = u87Var2.C.k.fwd_from) != null && u87.C1(messageFwdHeader.saved_from_peer) == this.l6 && (i = u87Var2.C.k.fwd_from.channel_post) != 0 && (u87Var = (u87) this.G6[i2].get(i)) != null && (messageReplies = u87Var.k.replies) != null) {
                        messageReplies.replies++;
                        u87Var.k1 = true;
                        TLRPC.Message message = u87Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (u87.C1(u87Var.k.replies.recent_repliers.get(i4)) == u87.C1(peer)) {
                                u87Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        u87Var.k.replies.recent_repliers.add(i2, peer);
                        if (!u87Var2.O3()) {
                            u87Var.k.replies.max_id = u87Var2.f1();
                        }
                        pj7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int f1 = u87Var.f1();
                        TLRPC.MessageReplies messageReplies2 = u87Var.k.replies;
                        messagesStorage.a.b(new lh7(messagesStorage, f1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (u87Var.A2()) {
                            p87 p87Var = (p87) this.P6.f(u87Var.d1());
                            if (p87Var != null) {
                                ArrayList arrayList4 = p87Var.d;
                                if (bm6Var == null) {
                                    bm6Var = new bm6();
                                }
                                bm6Var.k(p87Var.a, p87Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((u87) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.D0 != null && (indexOf = arrayList.indexOf(u87Var)) >= 0) {
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(Integer.valueOf(indexOf + this.D0.K));
                        }
                    }
                }
                i3++;
                i2 = 0;
            }
            if (arrayList2 != null) {
                int size4 = arrayList2.size();
                for (int i6 = 0; i6 < size4; i6++) {
                    sparseArray.remove(((Integer) arrayList2.get(i6)).intValue());
                }
            }
            if (this.D0 != null) {
                if (bm6Var != null) {
                    int m = bm6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        p87 p87Var2 = (p87) bm6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((u87) a10.g(1, p87Var2.d));
                        if (indexOf2 >= 0) {
                            lu1 lu1Var = this.D0;
                            if (!lu1Var.O) {
                                lu1Var.m(indexOf2 + lu1Var.K, p87Var2.d.size());
                            }
                        }
                    }
                }
                if (arrayList3 != null && !this.D0.O) {
                    int size5 = arrayList3.size();
                    for (int i8 = 0; i8 < size5; i8++) {
                        this.D0.g(((Integer) arrayList3.get(i8)).intValue());
                    }
                }
            }
        }
    }

    public final void I6(defpackage.u87 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.I6(u87, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final boolean I7(boolean z) {
        ot1 ot1Var;
        ot1 ot1Var2 = this.M2;
        if (ot1Var2 == null || ot1Var2.getTag() != null) {
            return false;
        }
        y02 y02Var = this.b1;
        if (y02Var != null && (ot1Var = this.M2) != null) {
            y02Var.j(ot1Var, false, z);
        }
        int i = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = this.W2;
            if (i < animatorSetArr.length) {
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[i] = null;
                }
                i++;
            } else {
                this.P2 = false;
                this.M2.setTag(1);
                return true;
            }
        }
    }

    public final void I8(int i, View view) {
        pm pmVar;
        TLRPC.User user;
        char c;
        rs1 rs1Var;
        rs1 rs1Var2;
        if (i != 0) {
            q57 adapter = this.X1.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.X1.getAdapter().J(i2);
            int i3 = this.X1.getAdapter().Y;
            int i4 = this.X1.getAdapter().Z;
            if (this.X1.getAdapter().G != null && i2 == 1) {
                this.a0.x1(i3, i4, this.X1.getAdapter().G + "@" + oe2.K(this.e, false) + " ", false);
            } else if (this.X1.getAdapter().G != null && i2 == 0) {
                this.a0.x1(i3, i4, a10.k(new StringBuilder(), this.X1.getAdapter().G, " "), false);
            } else if (J instanceof k69) {
                if (!getUserConfig().p()) {
                    showDialog(new dq8(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                k69 k69Var = (k69) J;
                rj.X(this.currentAccount, this.l6, Math.max(1, k69Var.a()), new y0(this, k69Var, (byte) 17));
            } else {
                q87 q87Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.g4 != 0 || !q5(view)) {
                        if (view instanceof o8b) {
                            q87Var = ((o8b) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        rj.X(this.currentAccount, a(), 1, new gv0(this, tL_document, u87.U(tL_document), this.X1.getAdapter().L(i2), q87Var, (byte) 3));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.C3 && (rs1Var2 = this.g3) != null && rs1Var2.getVisibility() == 0) {
                        vb(chat, null);
                        return;
                    }
                    String K = oe2.K(chat, false);
                    if (K != null) {
                        this.a0.x1(i3, i4, en4.x("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.C3 && (rs1Var = this.g3) != null && rs1Var.getVisibility() == 0) {
                        vb(null, user2);
                    } else if (mhc.p(user2) != null) {
                        this.a0.x1(i3, i4, "@" + mhc.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(en4.o(mhc.k(user2, false), " "));
                        spannableString.setSpan(new jec(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.a0.x1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof n57) {
                    if (this.X1.getAdapter().K != null && this.g4 != 1) {
                        n57 n57Var = (n57) J;
                        bda b = bda.b(n57Var.a, this.l6, this.F5, this.m4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = X6();
                        b.X = n57Var.b;
                        b.R = j7();
                        b.T = this.y5;
                        getSendMessagesHelper().q0(b);
                        this.a0.setFieldText("");
                        D7(false);
                    }
                } else if (J instanceof String) {
                    if (this.X1.getAdapter().K != null) {
                        if (this.g4 == 1) {
                            rj.I(getParentActivity(), this.l6, new g11(this, (String) J, (byte) 12), this.Da);
                            return;
                        } else if (!q5(view)) {
                            rj.X(this.currentAccount, this.l6, 1, new y0(this, (String) J, (byte) 18));
                            return;
                        } else {
                            return;
                        }
                    }
                    this.a0.x1(i3, i4, J + " ", false);
                } else if (J instanceof TLRPC.BotInlineResult) {
                    if (this.a0.getFieldText() != null) {
                        if (this.g4 == 1 || !q5(view)) {
                            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                            if (this.h != null) {
                                if ((botInlineResult.send_message instanceof TLRPC.TL_botInlineMessageMediaAuto) && "game".equals(botInlineResult.type)) {
                                    c = 1;
                                } else if (botInlineResult.send_message instanceof TLRPC.TL_botInlineMessageMediaInvoice) {
                                    c = 2;
                                } else {
                                    c = 0;
                                }
                                if (c != 0) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                                    String M0 = qf6.M0(2131745309, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M0;
                                    if (c == 1) {
                                        qdVar.U = qf6.M0(2131750428, null);
                                    } else {
                                        qdVar.U = qf6.M0(2131748849, null);
                                    }
                                    alertDialog$Builder.g(qf6.M0(2131747545, null), null);
                                    showDialog(qdVar);
                                    return;
                                }
                            }
                            if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                                ArrayList arrayList = new ArrayList(this.X1.getAdapter().S);
                                this.hb = arrayList;
                                PhotoViewer.r0().T1(null, this, this.Da);
                                PhotoViewer.r0().o1(arrayList, this.X1.getAdapter().M(i2), 3, false, this.ib, this);
                                return;
                            }
                            rj.X(this.currentAccount, a(), 1, new y0(this, botInlineResult, (byte) 19));
                        }
                    }
                } else if (J instanceof TLRPC.TL_inlineBotWebView) {
                    lk1 lk1Var = new lk1(this, (TLRPC.TL_inlineBotWebView) J, (byte) 8);
                    if (this.Yb) {
                        lk1Var.run();
                    } else {
                        w3d.a(getParentActivity(), new y0(this, lk1Var, (byte) 23), null);
                    }
                } else if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = (TLRPC.TL_inlineBotSwitchPM) J;
                    gs1 gs1Var = this.X1;
                    if (gs1Var != null && (user = gs1Var.getAdapter().x0) != null) {
                        this.a0.setFieldText("");
                        long j = this.l6;
                        if (j == user.id) {
                            this.y8 = j;
                            getMessagesController().N4(tL_inlineBotSwitchPM.start_param, this.f);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        bundle.putString("inline_query", tL_inlineBotSwitchPM.start_param);
                        bundle.putLong("inline_return", this.l6);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new cw1(bundle));
                        }
                    }
                } else if (J instanceof ew6) {
                    String str = ((ew6) J).a;
                    os1 os1Var = this.a0;
                    os1Var.a0();
                    os1Var.V0.d(str);
                    if (str != null && str.startsWith("animated_")) {
                        try {
                            try {
                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                ve4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = em.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(u87.U(e2));
                            if (e2 != null) {
                                pmVar = new pm(e2, fontMetricsInt);
                            } else {
                                pmVar = new pm(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(pmVar, 0, spannableString2.length(), 33);
                            this.a0.x1(i3, i4, spannableString2, false);
                        } catch (Exception unused) {
                            this.a0.x1(i3, i4, str, true);
                        }
                    } else {
                        this.a0.x1(i3, i4, str, true);
                    }
                    this.X1.o(false);
                }
            }
        }
    }

    public final void I9(long j) {
        if (c3b.v(this.currentAccount, false).m().amount < j) {
            new v4b(getParentActivity(), getResourceProvider(), j, 13, vh3.s(a()), new no1(this, (byte) 2), a()).show();
        } else {
            new w4b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Ia() {
        if (this.V4.size() != 1 || this.n4 == null || ((Integer) this.V4.get(0)).intValue() != this.n4.f1()) {
            return false;
        }
        return true;
    }

    public final void Ib(View view, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Ib(viewGroup.getChildAt(i), z);
            }
        }
        if (view != this.A0 && view != this.m1) {
            view.setEnabled(z);
        }
    }

    public final void Ic(u87 u87Var) {
        if (u87Var == null) {
            return;
        }
        u31 u31Var = this.P3;
        if (u31Var != null) {
            u31Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.v5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(u87Var.f1()));
        int i = this.e5;
        getNotificationCenter().k(es7.t0, Long.valueOf(this.l6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.e5 - 1), Boolean.valueOf(this.g5));
        this.P3 = c41.B(this, false, new ft6(this, arrayList2, arrayList, i, (byte) 11), new hn1(this, u87Var, (byte) 2), this.Da).j();
    }

    public final int J4(int i) {
        u87 messageObject;
        int i2;
        int height = this.A0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View Y0 = this.A0.Y0(i);
            if (Y0 == null) {
                break;
            }
            if (Y0 instanceof md2) {
                md2 md2Var = (md2) Y0;
                messageObject = md2Var.getMessageObject();
                i2 = md2Var.getAdditionalPaddingHeight();
            } else if (Y0 instanceof fm1) {
                messageObject = ((fm1) Y0).getMessageObject();
                i2 = 0;
            } else {
                continue;
                i++;
            }
            if (messageObject != null) {
                long d1 = messageObject.d1();
                boolean O3 = messageObject.O3();
                if (j != 0 && j != d1) {
                    break;
                }
                height = Math.min(height, Y0.getTop());
                i3 = Math.max(i3, Y0.getBottom() - i2);
                if (!O3) {
                    continue;
                } else if (d1 == 0) {
                    break;
                } else {
                    j = d1;
                }
            } else {
                continue;
            }
            i++;
        }
        return Math.max(0, i3 - height);
    }

    public final void J5(boolean z) {
        boolean z2;
        Ya();
        if (this.wb) {
            this.wb = false;
            this.xb = false;
            as1 as1Var = this.C0;
            if (as1Var != null) {
                as1Var.G = true;
            }
        }
        this.M6.clear();
        this.J6.clear();
        this.K6.clear();
        this.z6.clear();
        this.P6.b();
        this.y4 = false;
        lu1 lu1Var = this.D0;
        if (lu1Var != null) {
            if (lu1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            rc(z2);
        }
        xr1 xr1Var = this.A0;
        if (xr1Var != null) {
            xr1Var.setEmptyView(null);
        }
        for (int i = 0; i < 2; i++) {
            this.G6[i].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr = this.R6;
            int[] iArr2 = this.Q6;
            if (encryptedChat == null) {
                iArr2[i] = Integer.MAX_VALUE;
                iArr[i] = Integer.MIN_VALUE;
            } else {
                iArr2[i] = Integer.MIN_VALUE;
                iArr[i] = Integer.MAX_VALUE;
            }
            this.S6[i] = Integer.MIN_VALUE;
            this.T6[i] = 0;
            this.U6[i] = false;
            this.V6[i] = false;
            this.W6[i] = true;
        }
        if (z) {
            this.Z7 = true;
            this.Z6 = true;
            this.Y6 = true;
            this.b8 = false;
        }
        this.l5 = false;
        this.M7 = 0;
        this.L7 = false;
        this.c7 = 0;
        this.c8 = null;
        this.W7 = 0;
        this.X7 = false;
        this.T7 = false;
        lu1 lu1Var2 = this.D0;
        if (lu1Var2 != null && !lu1Var2.O) {
            lu1Var2.J(false);
        }
    }

    public final int J6() {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        int i3;
        int i4;
        int i5;
        int M;
        int i6;
        int i7;
        float f;
        int i8;
        int i9;
        float min;
        TLRPC.PhotoSize photoSize;
        int i10;
        int i11;
        ArrayList arrayList3 = this.M6;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int indexOf = arrayList3.indexOf(this.c8);
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        HashSet hashSet = new HashSet();
        boolean z = false;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = -1;
        while (i12 < arrayList3.size()) {
            u87 u87Var = (u87) arrayList3.get(i12);
            Integer num = u87Var.a3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = u87Var.D;
                if (i16 == 0) {
                    int Y5 = u87Var.Y5();
                    if ((u87.o1(u87Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (u87.o1(u87Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = pl.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = Y5 + i11;
                    if (u87Var.e4()) {
                        i10 = pl.M(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = pl.Z0(z);
                    } else if (i16 == 2) {
                        i10 = pl.M(72.0f);
                    } else if (i16 == 12) {
                        i10 = pl.M(71.0f);
                    } else if (i16 == 9) {
                        i10 = pl.M(100.0f);
                    } else if (i16 == 4) {
                        i10 = pl.M(114.0f);
                    } else if (i16 == 14) {
                        i10 = pl.M(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = pl.M(234.0f);
                                } else if (i16 == 5) {
                                    i10 = pl.u;
                                } else if (i16 == 19) {
                                    i6 = pl.M(30.0f) + u87Var.Y5();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (pl.Q1()) {
                                        min = pl.Q0() * 0.7f;
                                    } else {
                                        Point point = pl.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int M2 = pl.M(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > pl.Z0(z2)) {
                                        i17 = pl.Z0(z2);
                                    }
                                    if (M2 > pl.Z0(z2)) {
                                        M2 = pl.Z0(z2);
                                    }
                                    ArrayList arrayList8 = u87Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) u87Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = pl.M(100.0f);
                                        }
                                        if (i18 <= M2) {
                                            if (i18 < pl.M(120.0f)) {
                                                M2 = pl.M(120.0f);
                                            } else {
                                                M2 = i18;
                                            }
                                        }
                                    }
                                    i6 = pl.M(14.0f) + M2;
                                } else {
                                    i4 = i13;
                                    Point point2 = pl.q;
                                    float f2 = point2.y * 0.4f;
                                    if (pl.Q1()) {
                                        i7 = pl.Q0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document F0 = u87Var.F0();
                                    if (F0 != null) {
                                        int size = F0.attributes.size();
                                        f = f3;
                                        int i19 = 0;
                                        while (true) {
                                            i5 = i14;
                                            if (i19 >= size) {
                                                break;
                                            }
                                            TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i19);
                                            int i20 = i19;
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                i9 = documentAttribute.w;
                                                i8 = documentAttribute.h;
                                                break;
                                            }
                                            i19 = i20 + 1;
                                            i14 = i5;
                                        }
                                    } else {
                                        f = f3;
                                        i5 = i14;
                                    }
                                    i8 = 0;
                                    i9 = 0;
                                    if (i9 == 0) {
                                        i8 = (int) f2;
                                        i9 = pl.M(100.0f) + i8;
                                    }
                                    float f4 = i8;
                                    if (f4 > f2) {
                                        i9 = (int) ((f2 / f4) * i9);
                                        i8 = (int) f2;
                                    }
                                    float f5 = i9;
                                    if (f5 > f) {
                                        i8 = (int) ((f / f5) * i8);
                                    }
                                    i6 = pl.M(14.0f) + i8;
                                    u87Var.a3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                M = pl.M(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            M = pl.M(30.0f);
                        }
                        i6 = M;
                        u87Var.a3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                u87Var.a3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (u87Var.r4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (u87Var.B2()) {
                if (!hashSet.contains(Long.valueOf(u87Var.d1()))) {
                    hashSet.add(Long.valueOf(u87Var.d1()));
                } else {
                    i13 = i4;
                    i14 = i5;
                    i12++;
                    z = false;
                }
            }
            i14 = i5 + 1;
            i13 = i4 + i6;
            i12++;
            z = false;
        }
        int size2 = arrayList6.size();
        if (indexOf >= 0) {
            i = 1;
        } else {
            i = 0;
        }
        if (size2 - i <= 0) {
            return 0;
        }
        hashSet.clear();
        int i21 = 0;
        while (indexOf >= 0) {
            u87 u87Var2 = (u87) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (u87Var2.B2()) {
                if (!hashSet.contains(Long.valueOf(u87Var2.d1()))) {
                    hashSet.add(Long.valueOf(u87Var2.d1()));
                }
                if (u87Var2.r4() && !u87Var2.B2() && u87Var2 != this.c8) {
                    i3 = i21;
                    int i22 = 0;
                    int i23 = -1;
                    int i24 = -1;
                    int i25 = -1;
                    int i26 = -1;
                    int i27 = -1;
                    int i28 = -1;
                    while (i22 < arrayList6.size()) {
                        int intValue2 = ((Integer) arrayList6.get(i22)).intValue();
                        int i29 = intValue;
                        if (intValue2 >= indexOf && (i24 == -1 || i24 > intValue2)) {
                            i26 = ((Integer) arrayList5.get(i22)).intValue();
                            i25 = ((Integer) arrayList7.get(i22)).intValue();
                            i24 = intValue2;
                        }
                        if (intValue2 <= indexOf && (i23 == -1 || i23 < intValue2)) {
                            i27 = ((Integer) arrayList5.get(i22)).intValue();
                            i28 = ((Integer) arrayList7.get(i22)).intValue();
                            i23 = intValue2;
                        }
                        i22++;
                        intValue = i29;
                    }
                    int i30 = intValue;
                    int i31 = -1;
                    if (i24 != -1) {
                        if (Math.abs(i24 - indexOf) > this.Cc + 1 && Math.abs(i25 - i3) > this.Cc + 1 && Math.abs(i26 - (i15 + i30)) > pl.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Cc + 1 && Math.abs(i28 - i3) > this.Cc + 1 && Math.abs(i27 - i15) > pl.q.y)) {
                        return indexOf;
                    }
                } else {
                    i3 = i21;
                }
                indexOf--;
                i21 = i3;
            }
            i21--;
            i15 -= intValue;
            if (u87Var2.r4()) {
            }
            i3 = i21;
            indexOf--;
            i21 = i3;
        }
        hashSet.clear();
        int i32 = 0;
        int i33 = 0;
        int i34 = 0;
        while (i34 < arrayList3.size()) {
            u87 u87Var3 = (u87) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!u87Var3.B2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(u87Var3.d1()))) {
                hashSet.add(Long.valueOf(u87Var3.d1()));
                i32++;
            }
            if (!u87Var3.r4() && !u87Var3.B2() && u87Var3 != this.c8) {
                arrayList = arrayList4;
                int i35 = 0;
                int i36 = -1;
                int i37 = -1;
                int i38 = -1;
                int i39 = -1;
                int i40 = -1;
                int i41 = -1;
                while (i35 < arrayList6.size()) {
                    int intValue4 = ((Integer) arrayList6.get(i35)).intValue();
                    ArrayList arrayList9 = arrayList3;
                    if (intValue4 >= i34 && (i39 == -1 || i39 > intValue4)) {
                        i41 = ((Integer) arrayList5.get(i35)).intValue();
                        i40 = ((Integer) arrayList7.get(i35)).intValue();
                        i39 = intValue4;
                    }
                    if (intValue4 <= i34 && (i36 == -1 || i36 < intValue4)) {
                        i37 = ((Integer) arrayList5.get(i35)).intValue();
                        i38 = ((Integer) arrayList7.get(i35)).intValue();
                        i36 = intValue4;
                    }
                    i35++;
                    arrayList3 = arrayList9;
                }
                arrayList2 = arrayList3;
                if (i39 != -1) {
                    if (Math.abs(i39 - i34) >= this.Cc + 1 && Math.abs(i40 - i32) >= this.Cc + 1 && Math.abs(i41 - (intValue3 + i33)) > pl.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Cc + 1 && Math.abs(i38 - i32) >= this.Cc + 1 && Math.abs(i37 - i33) > pl.q.y)) {
                    return i34;
                }
            } else {
                arrayList = arrayList4;
                arrayList2 = arrayList3;
            }
            i34++;
            arrayList4 = arrayList;
            arrayList3 = arrayList2;
        }
        return -1;
    }

    public final void J7() {
        it1 it1Var = this.Qb;
        if (it1Var == null) {
            return;
        }
        this.Qb = null;
        it1Var.b();
        if (it1Var.getReactionsWindow() != null && it1Var.getReactionsWindow().a != null) {
            it1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        it1Var.animate().alpha(0.01f).translationY(-pl.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new lk1(this, it1Var, (byte) 19)).setDuration(180L).start();
    }

    public final void J8(int i) {
        if (this.g4 == 7) {
            Object E = this.b4.E(i);
            if (i == 0) {
                this.b4.getClass();
            }
            if (E instanceof u87) {
                ua((u87) E);
            }
        } else if (this.F3 != null) {
            if (i >= 0 && i < getMediaDataController().Z0.size()) {
                u87 u87Var = (u87) getMediaDataController().Z0.get(i);
                this.G3 = false;
                Kb(false, true, false);
                iw6 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.Z0.size()) {
                        mediaDataController.f1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                nd(getMediaDataController().e0(), getMediaDataController().f1, getMediaDataController().k0());
                pl.e3(new hn1(this, u87Var, (byte) 1));
            }
        } else {
            iw6 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.Z0;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.f1 = i;
                u87 u87Var2 = (u87) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(es7.H0, Integer.valueOf(i2), Integer.valueOf(u87Var2.f1()), Integer.valueOf(mediaDataController2.e0()), Long.valueOf(u87.B0(u87Var2.k)), Integer.valueOf(mediaDataController2.f1), Integer.valueOf(mediaDataController2.k0()), Boolean.TRUE);
            }
            mc(false);
        }
    }

    public final void J9(long j) {
        if (c3b.v(this.currentAccount, false).m().amount < j) {
            new v4b(getParentActivity(), getResourceProvider(), j, 13, vh3.s(a()), new no1(this, (byte) 2), a()).show();
        } else {
            new w4b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ja() {
        md2 md2Var;
        this.wd.a(false, true);
        dm8 dm8Var = this.Fd;
        if (dm8Var != null && (md2Var = dm8Var.n) != null && md2Var.getDelegate() != null) {
            dm8Var.n.getDelegate().l1(dm8Var.n, false);
        }
        os1 os1Var = this.a0;
        if (os1Var != null) {
            os1Var.F1(true, true, false);
            this.a0.x7 = null;
        }
    }

    public final void Jb(boolean z) {
        Kb(z, false, true);
    }

    public final void Jc() {
        boolean b8 = b8();
        SparseArray[] sparseArrayArr = this.o6;
        if (!b8) {
            if (this.actionBar.B() && this.q1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.q1.c(qf6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        ts1 ts1Var = this.E0;
        if (size == 0) {
            ts1Var.setText(qf6.M0(2131745925, null));
            this.E0.setAlpha(0.5f);
            this.E0.setEnabled(false);
            return;
        }
        ts1Var.setText(qf6.a0(null, null, 2131745926, qf6.G(size, "messages", new Object[0])));
        this.E0.setAlpha(1.0f);
        this.E0.setEnabled(true);
    }

    public final float K4(boolean z) {
        float f;
        float f2;
        float f3;
        os1 os1Var = this.a0;
        float f4 = 0.0f;
        if (os1Var != null) {
            if (z) {
                f = os1Var.Q7;
            } else {
                f = os1Var.P7;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, pl.M(44.0f));
        float M = pl.M(44.0f);
        dn0 dn0Var = this.wd;
        prf prfVar = this.Bd;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(prfVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(prfVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (dn0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) prfVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = dn0Var.e;
            f3 = f5;
        }
        if (!this.ob && !isInPreviewMode()) {
            return pl.T1(Math.max(pl.T1(M, max, f3) * f2, pl.M(44.0f)), -pl.M(7.0f), f4);
        }
        return pl.T1(M, max, f3) * f2;
    }

    public final void K5(boolean z, TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong) {
        TLRPC.User user;
        int[] iArr = this.R6;
        if (z) {
            if (e21.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.Z6);
                sb.append(" minMessage=");
                sb.append(iArr[0]);
                sb.append(" topMessage=");
                a10.q(tL_updates_channelDifferenceTooLong.dialog.top_message, sb);
            }
            TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
            int i = dialog.top_message;
            int i2 = iArr[0];
            if (i > i2) {
                this.W7 = Math.max(i2 + 1, dialog.read_inbox_max_id);
            }
            this.W6[0] = false;
            this.X6 = false;
            lu1 lu1Var = this.D0;
            if (lu1Var != null && lu1Var.G < 0) {
                lu1Var.i(0);
            }
            TLRPC.Dialog dialog2 = tL_updates_channelDifferenceTooLong.dialog;
            int i3 = dialog2.unread_count;
            this.B6 = i3;
            this.D6 = dialog2.unread_mentions_count;
            if (this.C6 != i3) {
                x02 x02Var = this.y1;
                if (x02Var != null) {
                    x02Var.c(1, i3, this.f6);
                }
                this.C6 = this.B6;
                dd();
            }
            int i4 = this.D6;
            int i5 = tL_updates_channelDifferenceTooLong.dialog.unread_mentions_count;
            if (i4 != i5) {
                this.D6 = i5;
                if (i5 <= 0) {
                    this.D6 = 0;
                    this.E6 = true;
                    lc(false);
                } else {
                    x02 x02Var2 = this.y1;
                    if (x02Var2 != null) {
                        x02Var2.c(2, i5, true);
                    }
                    lc(true);
                }
            }
            m5(false);
            return;
        }
        this.M6.clear();
        this.z6.clear();
        this.J6.clear();
        this.K6.clear();
        this.P6.b();
        this.y4 = false;
        for (int i6 = 1; i6 >= 0; i6--) {
            this.G6[i6].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr2 = this.Q6;
            if (encryptedChat == null) {
                iArr2[i6] = Integer.MAX_VALUE;
                iArr[i6] = Integer.MIN_VALUE;
            } else {
                iArr2[i6] = Integer.MIN_VALUE;
                iArr[i6] = Integer.MAX_VALUE;
            }
            this.S6[i6] = Integer.MIN_VALUE;
            this.T6[i6] = 0;
            this.o6[i6].clear();
            this.p6[i6].clear();
            this.q6[i6].clear();
        }
        B7();
        gd(0, true);
        if (this.E8 != null) {
            this.E8 = null;
            os1 os1Var = this.a0;
            if (os1Var != null) {
                os1Var.J1(null, true, false);
            }
        }
        if (this.R != null) {
            rc(false);
            U5(false);
            this.A0.setEmptyView(this.f1);
        }
        lu1 lu1Var2 = this.D0;
        if (lu1Var2 != null) {
            lu1Var2.J(false);
        }
        if (this.h == null && (user = this.f) != null && user.bot && this.x8 == null) {
            this.x8 = "";
            Oc(false);
        }
    }

    public final void K7() {
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.d(0, true);
        }
        u31 u31Var = this.P3;
        if (u31Var != null) {
            u31Var.c(0L, false);
        }
        nt1 nt1Var = this.O3;
        if (nt1Var != null) {
            nt1Var.d(0, true);
        }
    }

    public final void K8(boolean[] zArr, Context context) {
        u87 u87Var;
        u87 u87Var2 = this.F5;
        if (u87Var2 == null || !u87.d3(u87Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.hc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.l6;
                fb7 fb7Var = this.y5;
                if (fb7Var == null) {
                    fb7Var = fb7.a();
                }
                new eb7(context, i, j, fb7Var, this, getResourceProvider(), 0, new im1(this, (byte) 3)).show();
            } else if (b == 1 && (u87Var = this.H5) != null) {
                if (u87Var.q5() && !z) {
                    fb7 fb7Var2 = this.y5;
                    if (fb7Var2 == null) {
                        fb7Var2 = fb7.a();
                    }
                    vc(fb7Var2);
                } else if (this.H5.t() && this.G5 == 0) {
                    if (this.Y1 == null) {
                        S5();
                    }
                    this.Y1.U0(-1, this.H5);
                    ma();
                } else {
                    k(this.H5.f1(), 0, true, 0, true, 0);
                }
            } else if (this.x5 != null) {
                if (b == 2) {
                    if (!vh3.B(this.l6) && !this.x5.u && this.g4 != 5) {
                        boolean z2 = mka.a;
                        SharedPreferences.Editor edit = ah7.e1().edit();
                        mka.O = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        ra(0);
                        return;
                    }
                    u87 u87Var3 = this.F5;
                    if (u87Var3 != null) {
                        k(u87Var3.f1(), 0, true, 0, true, 0);
                    }
                } else if (b == 3) {
                    boolean z3 = mka.a;
                    SharedPreferences.Editor edit2 = ah7.e1().edit();
                    mka.N = true;
                    edit2.putBoolean("forwardingOptionsHintShown", true);
                    edit2.apply();
                    ra(1);
                } else if (b == 4) {
                    ra(2);
                }
            }
        }
    }

    public final void K9(String str) {
        Uri parse = Uri.parse(str);
        kf5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Ka(md2 md2Var) {
        dm8 dm8Var;
        if (this.wd.f && (dm8Var = this.Fd) != null && dm8Var.n == md2Var) {
            Editable text = dm8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().n4.U.f()) {
                dda B = dda.B(this.currentAccount);
                u87 messageObject = md2Var.getMessageObject();
                fm8 attachedMedia = this.Fd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia n1 = u87.n1(messageObject);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        long B0 = u87.B0(messageObject.k);
                        messageObject.f1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) n1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Y(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof jm8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((jm8) attachedMedia).c);
                            dda.W(B.getAccountInstance(), arrayList, B0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof pm8) {
                            pm8 pm8Var = (pm8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) pm8Var.b, null, null, null, false, false, pm8Var.c);
                        } else if (attachedMedia instanceof mm8) {
                            tL_inputPollAnswer.input_media = yyb.h(((mm8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof km8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((km8) attachedMedia).b;
                            tL_inputMediaWebPage.optional = true;
                            tL_inputPollAnswer.input_media = tL_inputMediaWebPage;
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else {
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        }
                    }
                }
                Ja();
                return;
            }
            pl.B3(this.Fd.a);
        }
    }

    public final void Kb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.Kb(boolean, boolean, boolean):void");
    }

    public final void Kc() {
        Drawable r0;
        qu1 qu1Var = this.m1;
        if (qu1Var != null && this.Ba == null) {
            if (this.Da.h == null || qu1Var.getBackgroundImage() == null) {
                if (this.m1.getBackgroundImage() == null || pl.Q1()) {
                    if (T7()) {
                        r0 = this.m1.getCompactBackground();
                    } else {
                        r0 = wtb.r0();
                    }
                    qu1 qu1Var2 = this.m1;
                    if (!T7()) {
                        int i = wtb.a;
                    }
                    qu1Var2.W(r0);
                }
            }
        }
    }

    @Override
    public final boolean L() {
        return this.B8;
    }

    public final boolean L4(u87 u87Var) {
        if (!Z7()) {
            TLRPC.Message message = u87Var.k;
            if ((message == null || !message.noforwards) && !u87Var.g4() && !u87Var.S4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void L5(boolean z) {
        for (int i = 1; i >= 0; i--) {
            this.o6[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        B7();
        gd(0, true);
        Gd(z);
        td();
    }

    public final hg0 L6(int i, boolean z) {
        u87 messageObject;
        xr1 xr1Var = this.A0;
        if (xr1Var != null) {
            int childCount = xr1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.A0.getChildAt(i2);
                if (childAt instanceof md2) {
                    messageObject = ((md2) childAt).getMessageObject();
                } else if (childAt instanceof fm1) {
                    messageObject = ((fm1) childAt).getMessageObject();
                } else {
                    continue;
                }
                if (messageObject != null && messageObject.f1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.R9 - this.T9) - pl.M(4.0f) || childAt.getY() > this.A0.getMeasuredHeight() - this.ab) {
                            return null;
                        }
                    }
                    return (hg0) childAt;
                }
            }
            return null;
        }
        return null;
    }

    public final void L7() {
        boolean z;
        nd(0, 0, -1);
        getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
        if (TextUtils.isEmpty(this.I3) && this.F3 == null) {
            z = false;
        } else {
            z = true;
        }
        this.H3 = z;
        this.r0 = z;
        Oc(false);
        qd();
    }

    public final void L8() {
        u87 u87Var;
        u87 u87Var2;
        w87 w87Var;
        ArrayList arrayList;
        String a0;
        this.y5 = null;
        byte b = this.hc;
        if (b == 2) {
            this.D5 = null;
            this.F5 = null;
            y87 y87Var = this.x5;
            if (y87Var != null) {
                y87Var.f(null, null, this.l6, null);
            }
            D6();
        } else if (b == 3) {
            y87 y87Var2 = this.x5;
            if (y87Var2 != null && !y87Var2.c() && (w87Var = this.x5.b) != null && (arrayList = w87Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    u87 u87Var3 = (u87) this.x5.b.e.get(i);
                    if (j == 0) {
                        j2 = u87.B0(u87Var3.k);
                        j = u87Var3.a1();
                    } else if (j != u87Var3.a1()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                qd qdVar = alertDialog$Builder.a;
                qdVar.J0 = true;
                if (j2 > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                    if (X1 != null) {
                        a0 = qf6.a0("CancelForwardPrivate", null, 2131752556, qf6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), jx2.m(0, X1.first_name, X1.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (M0 != null) {
                        a0 = qf6.a0("CancelForwardChat", null, 2131752557, qf6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), M0.title);
                    } else {
                        return;
                    }
                }
                qdVar.U = pl.U2(a0);
                qdVar.S = qf6.G(this.x5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(qf6.M0(2131752555, null), new gm1(this, (byte) 2));
                alertDialog$Builder.g(qf6.M0(2131745056, null), new gm1(this, (byte) 3));
                showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.Y5 = null;
            y87 y87Var3 = this.x5;
            if (y87Var3 != null) {
                int i2 = this.currentAccount;
                u87 u87Var4 = this.F5;
                if (u87Var4 == this.m4) {
                    u87Var2 = null;
                } else {
                    u87Var2 = u87Var4;
                }
                y87Var3.e(i2, null, null, u87Var2, this.D5, this.H5);
            }
            os1 os1Var = this.a0;
            os1Var.M3 = null;
            os1Var.N3 = false;
            B6();
            D6();
        } else {
            if (oe2.c0(this.e) && !this.x4 && (u87Var = this.F5) != null) {
                long c2 = u87.c2(this.currentAccount, u87Var.k, true, false);
                if (c2 != 0) {
                    getMediaDataController().F(this.l6, c2, false);
                }
            }
            ac(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void L9(dy5 dy5Var) {
        if (this.Fc == null) {
            return;
        }
        dy5Var.v();
        Y9(this.Fc, false, true);
        l11.t(getParentActivity(), Uri.parse(this.Fc.T0), true, false, false, null, null, false, ah7.s1(this.currentAccount).n4.K2.f, false, false);
    }

    public final void La(md2 md2Var) {
        cm8 cm8Var;
        int i;
        if (this.a0 != null) {
            dn0 dn0Var = this.wd;
            if (!dn0Var.f && md2Var.getMessageObject() != null) {
                qu1 qu1Var = this.m1;
                RectF rectF = pl.P;
                zoc.c(md2Var, qu1Var, rectF);
                Rect rect = pl.Q;
                sd2 sd2Var = md2Var.x2;
                if (sd2Var != null && (cm8Var = sd2Var.l) != null && sd2Var.s) {
                    rect.set(cm8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.m1.getMeasuredHeight() - this.A0.getPaddingBottom()) + this.sd) - pl.M(2.0f)));
                    u87 messageObject = md2Var.getMessageObject();
                    if (this.Fd == null) {
                        this.Fd = new dm8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.m1.indexOfChild(this.A0);
                        qu1 qu1Var2 = this.m1;
                        dm8 dm8Var = this.Fd;
                        if (indexOfChild >= 0) {
                            qu1Var2.addView(dm8Var, indexOfChild + 1, sye.g());
                        } else {
                            qu1Var2.addView(dm8Var, sye.g());
                        }
                    }
                    if (messageObject.P3()) {
                        if (md2Var.A2()) {
                            i = wtb.ec;
                        } else {
                            i = wtb.jc;
                        }
                        this.T0 = i;
                    } else {
                        if (md2Var.A2()) {
                            i = wtb.fe;
                        } else {
                            i = wtb.ee;
                        }
                        this.T0 = i;
                    }
                    this.Fd.setColor(getThemedColor(i));
                    this.Fd.setCellToWatch(md2Var);
                    ((dn0) this.Fd.b.b).a(false, false);
                    this.Fd.setAnimatedVisibility(dn0Var.e);
                    this.Fd.b.setOnClickListener(new ov7(new no1(this, (byte) 10), (byte) 19));
                    dm8 dm8Var2 = this.Fd;
                    dm8Var2.s = new no1(this, (byte) 11);
                    pz pzVar = dm8Var2.a;
                    pzVar.setOnKeyListener(new w6(this, (byte) 1));
                    pzVar.setOnEditorActionListener(new j(this, (byte) 5));
                    this.a0.x7 = pzVar;
                    pl.f3(new fj7(this, measuredHeight, pzVar, (byte) 12), 100L);
                    dn0Var.a(true, true);
                }
            }
        }
    }

    public final void Lb(int i, int i2, String str) {
        this.e8 = i;
        this.g8 = true;
        this.h8 = 0L;
        this.i8 = str;
        this.l8 = i2;
        this.f8 = true;
    }

    public final void Lc() {
        TLRPC.User user;
        boolean z;
        if (this.j0 != null && (user = this.f) != null && this.h == null && user.bot) {
            bm6 bm6Var = this.w8;
            boolean z2 = false;
            if (bm6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < bm6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) bm6Var.n(i);
                    for (int i2 = 0; i2 < botInfo.commands.size(); i2++) {
                        TLRPC.BotCommand botCommand = botInfo.commands.get(i2);
                        if (botCommand.command.toLowerCase().equals("help")) {
                            z3 = true;
                        } else if (botCommand.command.toLowerCase().equals("settings")) {
                            z = true;
                        }
                        if (!z || !z3) {
                        }
                    }
                }
                z2 = z3;
            } else {
                z = false;
            }
            r7 r7Var = this.j0;
            if (z2) {
                r7Var.S(30);
            } else {
                r7Var.u(30);
            }
            r7 r7Var2 = this.j0;
            if (z) {
                r7Var2.S(31);
            } else {
                r7Var2.u(31);
            }
        }
    }

    public final boolean M4() {
        if (!a8() && !getMessagesController().B2(a())) {
            if ((!getMessagesController().v2(a()) || this.x4) && getMessagesController().M1(a()) <= 0 && this.h == null) {
                ss1 ss1Var = this.d1;
                if (ss1Var == null || ss1Var.getVisibility() != 0) {
                    if (!j8() || this.x4) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void M5(boolean z) {
        this.j9 = z;
        m8 m8Var = this.i9;
        if (m8Var != null) {
            m8Var.dismiss();
        }
        if (!z) {
            ValueAnimator valueAnimator = this.ad;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.ad.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.ad = ofFloat;
            ofFloat.addUpdateListener(new tm1(this, (byte) 4));
            this.ad.setDuration(150L);
            this.ad.start();
        }
    }

    public final fm1 M6(TL_wallet.walletTransaction wallettransaction) {
        if (this.A0 != null && this.D0 != null) {
            for (int i = 0; i < this.A0.getChildCount(); i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof fm1) {
                    fm1 fm1Var = (fm1) childAt;
                    if (c.T(fm1Var.getMessageObject(), wallettransaction)) {
                        return fm1Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.T((u87) arrayList.get(i2), wallettransaction)) {
                    this.A0.G0();
                    this.C0.g1(this.D0.K + i2, 0);
                    return null;
                } else {
                    i2++;
                }
            }
        }
        return null;
    }

    public final void M7(int i) {
        vs3 vs3Var;
        if (Build.VERSION.SDK_INT >= 31 && (vs3Var = this.H) != null) {
            if (a0e.a(i, 4)) {
                p25 e = this.glassEngine.e();
                float M = pl.M(48.0f);
                float M2 = pl.M(48.0f);
                int i2 = 0;
                while (i2 < e.b) {
                    RectF rectF = (RectF) e.a.get(i2);
                    rectF.inset(-M, -M2);
                    if (rectF.isEmpty()) {
                        e.d(i2);
                    } else {
                        i2++;
                    }
                }
                e.b(this.A0.getY(), this.A0.getWidth(), this.A0.getY() + this.A0.getHeight());
                vs3Var.h(e);
            }
            qu1 qu1Var = this.m1;
            vs3Var.e(qu1Var.A0, qu1Var.getWidth(), this.m1.getHeight());
        }
    }

    public final void M8(defpackage.qs1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.M8(qs1, boolean[]):void");
    }

    public final boolean M9() {
        u87 u87Var = this.Fc;
        if (u87Var == null) {
            return false;
        }
        if (pl.g(u87Var.T0)) {
            new c41(n21.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void Ma(hg0 hg0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        u87 messageObject;
        boolean z;
        boolean z2;
        TLRPC.Message message;
        ga9 d = ga9.d(reactionCount.reaction);
        if (hg0Var instanceof md2) {
            messageObject = ((md2) hg0Var).getPrimaryMessageObject();
        } else if (hg0Var instanceof fm1) {
            messageObject = ((fm1) hg0Var).getMessageObject();
        } else {
            return;
        }
        u87 u87Var = messageObject;
        wb(hg0Var, u87Var, null, null, f, f2, d, false, false, false, false);
        if (u87Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (u87Var.k != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z & z2) {
            boolean z3 = this.D0.O;
            if (z3) {
                u87 u87Var2 = (u87) this.G6[0].get(u87Var.f1());
                if (u87Var2 != null && (message = u87Var2.k) != null) {
                    message.reactions = u87Var.k.reactions;
                }
            } else if (!z3 && this.F3 != null) {
                Sc(false);
            }
        }
        if (this.D0.O && !u87Var.w2(this.F3)) {
            p87 u7 = u7(u87Var);
            if (u7 != null) {
                ArrayList arrayList = u7.d;
                for (int i = 0; i < arrayList.size(); i++) {
                    getMediaDataController().Q1(((u87) arrayList.get(i)).f1());
                }
            } else {
                getMediaDataController().Q1(u87Var.f1());
            }
            eh7 eh7Var = this.b4;
            if (eh7Var != null) {
                eh7Var.f();
            }
            Sc(true);
        }
    }

    public final void Mb(long j) {
        this.s4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new u87(this.currentAccount, tL_message, false, false);
    }

    public final void Mc(cr0 cr0Var) {
        String charSequence;
        if (ah7.s1(this.currentAccount).l4.r()) {
            CharSequence text = cr0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            jye.b(charSequence, new qe(this, cr0Var, text, (byte) 10), new se1(cr0Var, (byte) 5), false);
            return;
        }
        cr0Var.setClickable(false);
    }

    @Override
    public final long N() {
        return this.d7;
    }

    public final boolean N4() {
        if (this.h == null) {
            ss1 ss1Var = this.d1;
            if (ss1Var == null || ss1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long N5(u87 u87Var) {
        if (this.g4 == 3) {
            return 0L;
        }
        if (oe2.c0(this.e) && !this.x4 && u87Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = u87Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return u87.c2(this.currentAccount, u87Var.k, oe2.c0(this.e), false);
        }
        return this.s4;
    }

    public final void N6() {
        TLRPC.User X1;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        qd qdVar;
        if (this.C7) {
            return;
        }
        this.C7 = true;
        mz mzVar = new mz(this, (byte) 22);
        ah7 messagesController = getMessagesController();
        long j = this.l6;
        no1 no1Var = new no1(this, (byte) 7);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(-j));
            if (M0 != null) {
                arrayList = M0.restriction_reason;
            }
            arrayList = null;
        } else {
            if (i >= 0 && (X1 = messagesController.X1(Long.valueOf(j))) != null) {
                arrayList = X1.restriction_reason;
            }
            arrayList = null;
        }
        if (messagesController.I2(arrayList) && !messagesController.N4.contains(Long.valueOf(j))) {
            Context parentActivity = getParentActivity();
            if (parentActivity == null) {
                parentActivity = pl.X(LaunchActivity.H1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.H1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                qdVar = null;
            } else {
                qdVar = new qd(3, null, parentActivity);
            }
            if (qdVar != null) {
                qdVar.q(200L);
            }
            messagesController.R0(new hw5(messagesController, qdVar, this, no1Var, j, mzVar));
            return;
        }
        mzVar.run();
    }

    public final void N7() {
        if (!this.ca) {
            this.ca = true;
            qu1 qu1Var = this.m1;
            if (qu1Var != null) {
                qu1Var.invalidate();
            }
            xr1 xr1Var = this.A0;
            if (xr1Var != null) {
                xr1Var.invalidate();
            }
        }
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(t7(f7c.c) + this.U.getInputBubbleHeight() + this.w.d() + pl.M(16.0f));
        }
        H5();
    }

    public final void N8() {
        ik5.h.a();
        showDialog(new i15(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void N9() {
        if (pl.g(this.Fc.W0)) {
            new c41(n21.a(getParentActivity()), this.resourceProvider).i(qf6.M0(2131743831, null)).j();
        }
    }

    public final void Na(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.Na(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Nb(View view) {
        View view2 = this.b9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof fm1)) {
                ((fm1) view2).setInvalidateWithParent(null);
            }
            this.b9 = view;
            if (view instanceof fm1) {
                ((fm1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void Nc() {
        if (this.g2 == null) {
            return;
        }
        float d = this.w.d();
        this.g2.setSideMenuBackgroundMarginBottom(((this.U.getInputBubbleHeight() + pl.M(9.0f)) - pl.M(5.0f)) + d);
    }

    public final boolean O4(u87 u87Var) {
        if (this.g4 != 8) {
            if (u87Var != null) {
                if (oe2.c0(this.e)) {
                    TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.e.id, u87.c2(this.currentAccount, u87Var.k, true, false));
                    if (this.g4 == 8 || (f != null && (!f.closed || oe2.i(this.currentAccount, this.e, f)))) {
                        return true;
                    }
                    return false;
                } else if (!oe2.p0(this.e) || !oe2.A(this.currentAccount, this.e, 24) || u87.v1(u87Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean O6() {
        boolean z;
        p87 currentMessagesGroup;
        int childCount = this.A0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof md2) && (currentMessagesGroup = ((md2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.M6.indexOf((u87) a10.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        lu1 lu1Var = this.D0;
                        lu1Var.m(indexOf + lu1Var.K, currentMessagesGroup.d.size());
                        this.A0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!pl.Q1()) {
            return true;
        }
        if (pl.P1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new ee0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        so5 so5Var = this.parentLayout;
        if (so5Var != null && !so5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new ee0(z));
        return false;
    }

    public final void O7() {
        boolean z;
        Rect rect;
        if (this.m1 != null) {
            if (this.Gb <= 0 && this.Hb <= 0) {
                z = false;
            } else {
                z = true;
            }
            py pyVar = this.w;
            float c = pyVar.c();
            bjc bjcVar = pyVar.b;
            int max = (int) Math.max(0.0f, (c * bjcVar.a) - pl.M(29.0f));
            qu1 qu1Var = this.m1;
            jsa jsaVar = qu1Var.M;
            Rect rect2 = this.Gd;
            if (jsaVar != null) {
                rect2.set(0, 0, qu1Var.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                this.m1.M.setClipBounds(rect2);
            }
            if (this.A0 != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                rect2.offset(0, -this.A0.getTop());
                xr1 xr1Var = this.A0;
                if (xr1Var.d1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                xr1Var.setClipBounds(rect);
            }
            if (this.Z != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(pyVar.w, pyVar.c() * bjcVar.a) - pl.M(29.0f))));
                l02 l02Var = this.Z;
                if (z) {
                    rect2 = null;
                }
                l02Var.setClipBounds(rect2);
            }
        }
    }

    public final void O8() {
        if (this.g4 == 0 && getMessagesController().n4.i3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void O9() {
        if (pl.g(this.Fc.X0)) {
            new c41(n21.a(getParentActivity()), this.resourceProvider).i(qf6.M0(2131743831, null)).j();
        }
    }

    public final void Oa(int i, String str, CharacterStyle characterStyle, md2 md2Var, boolean z) {
        boolean z2;
        psb psbVar;
        boolean z3;
        boolean z4 = false;
        try {
            String K0 = pl.K0(str, false);
            if ((this.h == null || getMessagesController().B2 == 1) && getMessagesController().n4.L3.f.contains(K0)) {
                dda sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                tL_messages_requestUrlAuth.url = str;
                tL_messages_requestUrlAuth.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_requestUrlAuth, new xh2(sendMessagesHelper, tL_messages_requestUrlAuth, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (!z && !pl.F3(str)) {
            if (i == 0) {
                l11.s(getParentActivity(), Uri.parse(str), true, true, Z9(md2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                l11.s(parentActivity, parse, z4, true, Z9(md2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                l11.s(parentActivity2, parse2, z4, true, Z9(md2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                rj.o0(this, str, true, true, false, false, Z9(md2Var, characterStyle), null, this.Da);
            }
        } else {
            if ((characterStyle instanceof iec) && (psbVar = ((iec) characterStyle).a) != null && (psbVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            rj.o0(this, str, true, true, true, z2, Z9(md2Var, characterStyle), null, this.Da);
        }
    }

    public final void Ob(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.r4 = tL_forumTopic;
        this.p4 = arrayList;
        u87 u87Var = (u87) a10.g(1, arrayList);
        this.m4 = u87Var;
        this.F5 = u87Var;
        this.A4 = i2;
        this.B4 = i3;
        this.C4 = Math.max(1, i2);
        this.s4 = this.m4.f1();
        this.t4 = i;
        this.u4 = chat;
        if (tL_forumTopic != null) {
            z = true;
        } else {
            z = false;
        }
        this.x4 = z;
        u87 u87Var2 = this.F5;
        TLRPC.MessageFwdHeader messageFwdHeader = u87Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v4 = z2;
        if (z) {
            u87Var2.p = true;
        }
        hd();
        zd(false);
        Oc(false);
    }

    public final void Oc(boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.Oc(boolean):void");
    }

    public final void P4(final boolean z, final boolean z2, final boolean z3) {
        TLRPC.TL_channels_editChannelNews tL_channels_editChannelNews;
        if (!this.tb && Y7()) {
            this.tb = true;
            if (z2) {
                this.ub = true;
            }
            this.E0.setEnabled(false);
            Wb(true, true);
            final long j = this.e.id;
            if (z2) {
                TLRPC.TL_channels_leaveChannel tL_channels_leaveChannel = new TLRPC.TL_channels_leaveChannel();
                tL_channels_leaveChannel.channel = getMessagesController().h1(j);
                tL_channels_editChannelNews = tL_channels_leaveChannel;
            } else {
                TLRPC.TL_channels_editChannelNews tL_channels_editChannelNews2 = new TLRPC.TL_channels_editChannelNews();
                tL_channels_editChannelNews2.channel = getMessagesController().h1(j);
                tL_channels_editChannelNews2.news = z;
                tL_channels_editChannelNews = tL_channels_editChannelNews2;
            }
            final TLRPC.TL_channels_editChannelNews tL_channels_editChannelNews3 = tL_channels_editChannelNews;
            getConnectionsManager().sendRequest(tL_channels_editChannelNews3, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    boolean z4;
                    boolean z5;
                    final boolean z6 = z2;
                    if (z6 && tL_error != null && "USER_NOT_PARTICIPANT".equals(tL_error.text)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z7 = tLObject instanceof TLRPC.Updates;
                    final cw1 cw1Var = cw1.this;
                    final boolean z8 = z4;
                    final long j2 = j;
                    final boolean z9 = z;
                    if (z7) {
                        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                        ArrayList<TLRPC.Chat> arrayList = updates.chats;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            TLRPC.Chat chat = arrayList.get(i);
                            i++;
                            TLRPC.Chat chat2 = chat;
                            if (chat2.id == j2) {
                                if (z9 && !z6) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                chat2.in_news = z5;
                                if (z6) {
                                    chat2.left = true;
                                }
                            }
                        }
                        cw1Var.getMessagesController().Z3(updates, false);
                    }
                    final boolean z10 = z3;
                    final TLObject tLObject2 = tL_channels_editChannelNews3;
                    pl.e3(new Runnable() {
                        @Override
                        public final void run() {
                            cw1.this.o8(z8, tL_error, tLObject, j2, z9, z6, z10, tLObject2);
                        }
                    });
                }
            });
        }
    }

    public final void P5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.P5():void");
    }

    public final void P6(ArrayList arrayList, boolean z, boolean z2, boolean z3, int i, long j) {
        boolean z4;
        if (!arrayList.isEmpty() && r5()) {
            boolean z5 = false;
            if (i != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (this.g4 == 1) {
                z5 = true;
            }
            if (z4 == z5) {
                this.N9 = true;
                lu1 lu1Var = this.D0;
                if (lu1Var != null) {
                    lu1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.l6, z, z2, z3, i, 0, this.m4, -1, j, j7(), this.y5);
            rj.q0(p0, this.Da, this);
            if (p0 != 0) {
                pl.e3(new jn1(this, (byte) 14));
            }
        }
    }

    public final void P7() {
        this.Qa = true;
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void P8(Context context, TLRPC.TL_error tL_error) {
        boolean z;
        ah7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.l6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (oe2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = h06.p1;
            h06.z0(context, this, c41.b0(this), z);
        }
        Wb(false, true);
    }

    public final void P9(final defpackage.sh5[] r20, final defpackage.dy5 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.P9(sh5[], dy5):void");
    }

    public final void Pa(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r13, org.telegram.tgnet.TLRPC.messages_Messages r14, final int r15, final defpackage.u87 r16, final org.telegram.tgnet.TLRPC.TL_messages_getDiscussionMessage r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, final defpackage.u87 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.Pa(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, u87, org.telegram.tgnet.TLRPC$TL_messages_getDiscussionMessage, org.telegram.tgnet.TLRPC$Chat, int, u87):void");
    }

    public final void Pb(ViewGroup viewGroup) {
        if (this.j0 != null && !this.inPreviewMode && !this.ob && this.Ca == null && (this.fragmentView instanceof FrameLayout)) {
            c35 c35Var = this.K;
            if (c35Var != null) {
                c35 c35Var2 = this.J;
                if (c35Var2 == null) {
                    c35Var2 = c35Var;
                }
                a35 a35Var = new a35(c35Var2, c35Var);
                jm0 jm0Var = new jm0(a35Var, a35Var, a35Var);
                jm0Var.k = true;
                jm0Var.j = S6();
                jm0Var.h = this.l1;
                jm0Var.i = viewGroup;
                jm0Var.g = this.F;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.X0 = jm0Var;
                aVar.Y0 = a35Var;
            }
            this.actionBar.setMenuRise(pl.M(8.0f));
            this.j0.setSubMenuOverlayProvider(new mm1(this, (byte) 0));
        }
    }

    public final void Pc() {
        Oc(false);
    }

    public final SpannableStringBuilder Q4(boolean z) {
        int i;
        int i2;
        float f;
        if (!z) {
            i = 2131752494;
        } else if (this.e.in_news) {
            i = 2131752489;
        } else {
            i = 2131752491;
        }
        if (!z) {
            i2 = 2131232461;
        } else if (getMessagesController().p2(this.l6, 0L, null)) {
            i2 = 2131232460;
        } else {
            i2 = 2131232464;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!z || !this.e.in_news) {
            spannableStringBuilder.append((CharSequence) "￼ ");
            no2 no2Var = new no2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            no2Var.c(pl.M(f));
            spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) qf6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            no2 no2Var2 = new no2(2131232458, 2);
            no2Var2.c(pl.M(18.0f));
            spannableStringBuilder.setSpan(no2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void Q5() {
        if (this.f2 == null && getParentActivity() != null) {
            f6();
            if (this.b1 != null) {
                TextView textView = new TextView(getParentActivity());
                this.f2 = textView;
                textView.setGravity(17);
                this.f2.setTextSize(1, 14.0f);
                this.f2.setTypeface(pl.o());
                TextView textView2 = this.f2;
                int i = wtb.Fi;
                uub.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new no2(2131232497, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) qf6.M0(2131745229, null));
                this.f2.setText(spannableStringBuilder);
                TextView textView3 = this.f2;
                int p1 = wtb.p1(0.1f, getThemedColor(i));
                int M = pl.M(3.0f);
                uub.R(textView3, wtb.W(pl.M(15.0f), p1, M, M, M, M), null, uub.K(0.1f, i), getResourceProvider());
                this.f2.setOnClickListener(new om1(this, (byte) 15));
                d5f.b(this.f2, 0.04f, 1.5f);
                this.b1.addView(this.f2, sye.r(-1, 36, 83));
                this.b1.i(12, this.f2);
                this.b1.h(this.f2);
            }
        }
    }

    public final d9d Q6(d9d d9dVar) {
        e51 e51Var;
        t8d p8dVar;
        if (d9dVar != null && (e51Var = this.Y1) != null && ((e51Var.isShowing() && !this.Y1.N) || this.Y1.D1)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                p8dVar = new s8d(d9dVar);
            } else if (i >= 30) {
                p8dVar = new r8d(d9dVar);
            } else if (i >= 29) {
                p8dVar = new q8d(d9dVar);
            } else {
                p8dVar = new p8d(d9dVar);
            }
            p8dVar.c(8, gu5.e);
            p8dVar.i(8, false);
            return p8dVar.b();
        }
        return d9dVar;
    }

    public final void Q7() {
        TLRPC.User user;
        boolean z;
        if (a() != getUserConfig().e() && !getUserConfig().p() && (user = this.f) != null && user.contact_require_premium) {
            boolean isEmpty = this.M6.isEmpty();
            if (getMessagesController().P2(a()) != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEmpty != z) {
                getMessagesController().k2(this.classGuid, a());
            }
        }
    }

    public final void Q8(Context context) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        jm0 jm0Var;
        a35 a35Var;
        zl0 k;
        boolean z3;
        y02 y02Var;
        boolean z4;
        String str;
        if (getParentActivity() != null && this.ma == 0.0f) {
            if (this.g4 == 3) {
                Bundle bundle = new Bundle();
                long e7 = e7();
                if (e7 >= 0) {
                    bundle.putLong("user_id", e7);
                } else {
                    bundle.putLong("chat_id", -e7);
                }
                presentFragment(new cw1(bundle));
                return;
            }
            boolean z5 = false;
            if (b8()) {
                ArrayList arrayList = new ArrayList();
                int i5 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.o6;
                    if (i5 >= sparseArrayArr[0].size()) {
                        break;
                    }
                    arrayList.add(Integer.valueOf(sparseArrayArr[0].keyAt(i5)));
                    i5++;
                }
                Wb(true, true);
                byte[] bArr = this.k4;
                String str2 = this.l4;
                im1 im1Var = new im1(this, (byte) 0);
                int i6 = yg9.r1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    yg9.y0(currentAccount, parentActivity, a, false, false, arrayList, c41.b0(this), getResourceProvider(), bArr, str2, im1Var);
                }
            } else if (this.g4 == 2) {
                finishFragment();
                mu1 mu1Var = this.p9;
                if (this.E0.getTag() == null) {
                    z5 = true;
                }
                mu1Var.b(true, z5);
            } else {
                TLRPC.User user = this.f;
                if (user != null) {
                    if (user.id == 489000) {
                        Gc(true);
                        return;
                    } else if (this.n) {
                        if (user.bot) {
                            String str3 = this.x8;
                            this.x8 = null;
                            getMessagesController().u5(new jm1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                        String M0 = qf6.M0(2131754050, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.U = M0;
                        alertDialog$Builder.j(qf6.M0(2131747545, null), new gm1(this, (byte) 4));
                        qdVar.S = qf6.M0(2131689472, null);
                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                        showDialog(qdVar);
                        return;
                    }
                }
                if (mhc.B(user)) {
                    Gc(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.x8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().N4(this.x8, this.f);
                    } else {
                        getSendMessagesHelper().q0(bda.b("/start", this.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.x8 = null;
                    Oc(false);
                    return;
                }
                if (oe2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.tb) {
                            if (oe2.r0(chat) && (!Y7() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    Wb(true, true);
                                    ah7 s1 = ah7.s1(this.currentAccount);
                                    long j = this.e.id;
                                    TLRPC.User f = ygc.h(this.currentAccount).f();
                                    mz mzVar = new mz(this, (byte) 5);
                                    g11 g11Var = new g11(this, context, (byte) 11);
                                    if (Y7() && this.sb) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    s1.j(j, f, 0, null, null, true, mzVar, g11Var, null, z4);
                                    return;
                                }
                                no1 no1Var = this.d6;
                                if (no1Var != null) {
                                    pl.r(no1Var);
                                    this.d6 = null;
                                }
                                if (Y7() && this.sb) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                Wb(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new km1(this, z3, (byte) 0), null, null, z3);
                                es7.e().k(es7.L4, new Object[0]);
                                k7 k7Var = this.Z1;
                                if (k7Var != null && (y02Var = this.b1) != null && y02Var.d(k7Var) && this.c2.getVisibility() != 8 && this.c2.getTag(2131296587) != null) {
                                    ah7.s1(this.currentAccount).Z3.edit().putInt("dialog_bar_vis3" + this.l6, 3).commit();
                                    getNotificationCenter().k(es7.Q0, Long.valueOf(this.l6));
                                    return;
                                }
                                return;
                            } else if (Y7()) {
                                if (Y7() && !this.tb && getParentActivity() != null) {
                                    boolean z6 = this.e.in_news;
                                    boolean p2 = getMessagesController().p2(this.l6, 0L, null);
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(this.l6);
                                    if (dialog != null && dialog.folder_id == 1) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    u00 u00Var = this.rb;
                                    if (u00Var == null || !((kra) u00Var.d).e(u00Var)) {
                                        u00 u00Var2 = this.rb;
                                        if (u00Var2 == null) {
                                            kra simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                c35 c35Var = this.K;
                                                if (c35Var != null) {
                                                    c35 c35Var2 = this.J;
                                                    if (c35Var2 == null) {
                                                        c35Var2 = c35Var;
                                                    }
                                                    a35 a35Var2 = new a35(c35Var2, c35Var);
                                                    jm0Var = new jm0(a35Var2, a35Var2, a35Var2);
                                                    jm0Var.k = true;
                                                    jm0Var.j = S6();
                                                    zoc zocVar = this.l1;
                                                    cw1 cw1Var = this.Ca;
                                                    if (cw1Var == null) {
                                                        cw1Var = this;
                                                    }
                                                    qu1 qu1Var = cw1Var.m1;
                                                    jm0Var.h = zocVar;
                                                    jm0Var.i = qu1Var;
                                                    jm0Var.g = this.F;
                                                    a35Var = a35Var2;
                                                } else {
                                                    jm0Var = this.M;
                                                    a35Var = null;
                                                }
                                                jm0 jm0Var2 = jm0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = h0e.k(this.Da);
                                                }
                                                u00 u00Var3 = new u00(this.d1, new ys1(this), simpleMenuOverlay, jm0Var2, a35Var, k, this.x, this.Da);
                                                this.rb = u00Var3;
                                                u00Var2 = u00Var3;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) u00Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z6) {
                                            if (p2) {
                                                i3 = 2131232270;
                                                i4 = 2131752303;
                                            } else {
                                                i3 = 2131231515;
                                                i4 = 2131752381;
                                            }
                                            u00Var2.f(i3, qf6.M0(i4, null), false, new km1(this, p2, (byte) 2));
                                        }
                                        if (z6) {
                                            u00Var2.f(2131232029, qf6.M0(2131752496, null), false, new jn1(this, (byte) 5));
                                            u00Var2.f(2131232203, qf6.M0(2131752275, null), true, new jn1(this, (byte) 6));
                                        } else {
                                            if (z2) {
                                                i = 2131232417;
                                                i2 = 2131743554;
                                            } else {
                                                i = 2131232059;
                                                i2 = 2131754157;
                                            }
                                            u00Var2.f(i, qf6.M0(i2, null), false, new km1(this, z2, (byte) 3));
                                            u00Var2.f(2131232098, qf6.M0(2131752276, null), true, new jn1(this, (byte) 7));
                                        }
                                        ss1 ss1Var = (ss1) u00Var2.b;
                                        kra kraVar = (kra) u00Var2.d;
                                        if (!kraVar.e(u00Var2) && ss1Var.getContainer().isAttachedToWindow() && ss1Var.getContainer().getWidth() != 0) {
                                            u00Var2.w = null;
                                            kraVar.setOnClosed(new ts0(u00Var2, (byte) 28));
                                            kraVar.f(u00Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else {
                                Gc(true);
                                return;
                            }
                        }
                        return;
                    }
                }
                TLRPC.ChatFull chatFull = this.s8;
                if (chatFull != null && chatFull.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                TLRPC.Chat chat2 = this.e;
                TLRPC.User user3 = this.f;
                if (this.h != null) {
                    z5 = true;
                }
                rj.r(this, false, chat2, user3, z5, true, false, z, new gm1(this, (byte) 5));
            }
        }
    }

    public final void Q9() {
        if (this.Fc == null) {
            return;
        }
        sh5[] sh5VarArr = {sh5.U0(getParentActivity(), this, this.resourceProvider, new y0(this, sh5VarArr, (byte) 20))};
    }

    public final void Qa(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.Qa(java.util.ArrayList, boolean):void");
    }

    public final void Qb() {
        pl.C3(5.0f, this.A0, null);
        wx0.APP_ERROR.a();
        os1 os1Var = this.a0;
        for (int i = 0; i < os1Var.getChildCount(); i++) {
            pl.C3(5.0f, os1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            pl.C3(5.0f, actionBar.getChildAt(i2), null);
        }
    }

    public final void Qc() {
        float f;
        int i;
        y21 y21Var;
        bt1 bt1Var;
        os1 os1Var;
        if (this.ca && this.A0 != null) {
            float f2 = 0.0f;
            if (this.Oa <= 0 || this.db != 0.0f) {
                float s7 = s7(pl.M(7.0f));
                if (this.Bb) {
                    f = pl.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(s7, f);
                at1 at1Var = this.D1;
                if (at1Var != null) {
                    i = pl.M(at1Var.F * 35.0f);
                } else {
                    i = 0;
                }
                float U6 = (U6() * pl.M(43.0f)) + max + i;
                float f3 = this.R9;
                this.S9 = U6;
                this.R9 = t7(f7c.a) + pl.M(4.0f) + this.U9 + U6;
                if (this.actionBar.getVisibility() == 0 || this.Ca != null) {
                    this.R9 += this.actionBar.getMeasuredHeight();
                }
                this.T9 = 0;
                this.R9 = this.R9 + this.Za + this.V9;
                if (this.db != 0.0f && (os1Var = this.a0) != null && os1Var.getVisibility() == 0) {
                    float f4 = this.R9;
                    float measuredHeight = this.db * (this.a0.getMeasuredHeight() - pl.M(44.0f));
                    this.R9 = f4 - measuredHeight;
                    f2 = measuredHeight;
                }
                fm1 fm1Var = this.o3;
                if (fm1Var != null) {
                    fm1Var.setTranslationY(((this.A0.getTranslationY() + this.R9) + this.Z9) - pl.M(30.0f));
                    float f5 = this.R9;
                    float f6 = this.Z9;
                    this.R9 = f5 + f6;
                    this.T9 = (int) (this.T9 + f6);
                }
                fs1 fs1Var = this.m3;
                if (fs1Var != null) {
                    fs1Var.setTranslationY((((this.A0.getTranslationY() - f2) + this.R9) + this.X9) - pl.M(4.0f));
                }
                Tc();
                xr1 xr1Var = this.A0;
                if (xr1Var != null && this.C0 != null && this.D0 != null) {
                    int paddingTop = xr1Var.getPaddingTop();
                    int paddingBottom = this.A0.getPaddingBottom();
                    z5();
                    if (this.A0.getPaddingTop() != paddingTop || this.A0.getPaddingBottom() != paddingBottom) {
                        P7();
                    }
                    this.A0.setTopGlowOffset((int) ((this.R9 - this.T9) - pl.M(4.0f)));
                    if (f3 != this.R9 && this.yb == 0) {
                        int childCount = this.A0.getChildCount();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= childCount) {
                                break;
                            }
                            View childAt = this.A0.getChildAt(i2);
                            this.A0.getClass();
                            if (RecyclerView.S(childAt) == this.D0.b() - 1) {
                                float f7 = this.R9;
                                if (childAt.getTop() > f7) {
                                    this.A0.scrollBy(0, (int) (childAt.getTop() - f7));
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (!j8() && !this.R4 && this.yb == 0 && this.c8 != null && this.A0 != null && ((bt1Var = this.e2) == null || bt1Var.getVisibility() != 0)) {
                        this.A0.scrollBy(0, (int) (f3 - this.R9));
                    }
                }
                this.ca = false;
                u31 u31Var = u31.x;
                if (u31Var != null && (y21Var = u31Var.e) != null) {
                    y21Var.updatePosition();
                }
                z5();
            }
        }
    }

    public final void R4(boolean z) {
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        TLRPC.User user2;
        boolean z2;
        final boolean z3;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        int i2;
        TLRPC.EncryptedChat encryptedChat = this.h;
        boolean z4 = true;
        int i3 = 8;
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.g4 != 0 || this.s4 != 0 || (chatFull = this.s8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (mhc.z(user) || (this.h == null && ((userFull = this.t8) == null || userFull.ttl_period == 0)))))) {
            p7 p7Var = this.e0;
            if (p7Var != null) {
                p7Var.e(8);
            }
            sr1 sr1Var = this.p1;
            if (sr1Var != null) {
                sr1Var.a.a(false, z);
            }
        } else {
            p7 p7Var2 = this.e0;
            if (p7Var2 != null) {
                p7Var2.e(0);
            }
            sr1 sr1Var2 = this.p1;
            if (sr1Var2 != null) {
                sr1Var2.a.a(true, z);
            }
        }
        p7 p7Var3 = this.v0;
        if (p7Var3 != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && chat.forum) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            p7Var3.e(i2);
        }
        sr1 sr1Var3 = this.p1;
        if (sr1Var3 != null) {
            TLRPC.Chat chat2 = this.e;
            if ((chat2 != null && chat2.linked_community_id != 0) || ((user2 = this.f) != null && user2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            sr1Var3.setCommunityItemVisible(z2);
            final sr1 sr1Var4 = this.p1;
            TLRPC.Chat chat3 = this.e;
            if (chat3 != null && (chat3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = sr1Var4.F;
            ImageView imageView2 = sr1Var4.E;
            if (imageView2 != null && imageView != null) {
                sr1Var4.n0 = z3;
                float f9 = 1.1f;
                float f10 = 1.0f;
                if (!z) {
                    int i4 = 4;
                    if (z3) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    imageView2.setVisibility(i);
                    if (z3) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    imageView2.setAlpha(f5);
                    if (z3) {
                        f6 = 1.1f;
                    } else {
                        f6 = 0.0f;
                    }
                    imageView2.setScaleX(f6);
                    if (!z3) {
                        f9 = 0.0f;
                    }
                    imageView2.setScaleY(f9);
                    if (z3) {
                        i4 = 0;
                    }
                    imageView.setVisibility(i4);
                    if (z3) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    imageView.setAlpha(f7);
                    if (z3) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.0f;
                    }
                    imageView.setScaleX(f8);
                    if (!z3) {
                        f10 = 0.0f;
                    }
                    imageView.setScaleY(f10);
                } else {
                    if (z3) {
                        imageView2.setVisibility(0);
                        imageView.setVisibility(0);
                    }
                    ViewPropertyAnimator animate = imageView2.animate();
                    if (z3) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z3) {
                        f2 = 1.1f;
                    } else {
                        f2 = 0.0f;
                    }
                    ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                    if (!z3) {
                        f9 = 0.0f;
                    }
                    scaleX.scaleY(f9).withEndAction(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r3) {
                                case 0:
                                    boolean z5 = z3;
                                    sr1 sr1Var5 = sr1Var4;
                                    if (!z5) {
                                        sr1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        sr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    sr1 sr1Var6 = sr1Var4;
                                    if (!z6) {
                                        sr1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        sr1Var6.getClass();
                                        return;
                                    }
                            }
                        }
                    }).start();
                    ViewPropertyAnimator animate2 = imageView.animate();
                    if (z3) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    ViewPropertyAnimator alpha2 = animate2.alpha(f3);
                    if (z3) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
                    if (!z3) {
                        f10 = 0.0f;
                    }
                    scaleX2.scaleY(f10).withEndAction(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r3) {
                                case 0:
                                    boolean z5 = z3;
                                    sr1 sr1Var5 = sr1Var4;
                                    if (!z5) {
                                        sr1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        sr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    sr1 sr1Var6 = sr1Var4;
                                    if (!z6) {
                                        sr1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        sr1Var6.getClass();
                                        return;
                                    }
                            }
                        }
                    }).start();
                }
            }
            TLRPC.EncryptedChat encryptedChat2 = this.h;
            if (encryptedChat2 != null) {
                this.p1.g(encryptedChat2.ttl, z);
            } else {
                TLRPC.UserFull userFull2 = this.t8;
                if (userFull2 != null) {
                    this.p1.g(userFull2.ttl_period, z);
                } else {
                    TLRPC.ChatFull chatFull3 = this.s8;
                    if (chatFull3 != null) {
                        this.p1.g(chatFull3.ttl_period, z);
                    }
                }
            }
        }
        if (this.u0 != null && (chatFull2 = this.s8) != null) {
            if (!chatFull2.can_delete_channel && oe2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || oe2.t0(chat4)) {
                    z4 = false;
                }
            }
            p7 p7Var4 = this.u0;
            if (z4) {
                i3 = 0;
            }
            p7Var4.e(i3);
        }
        s();
    }

    public final void R5() {
        if (this.b1 != null && this.k2 == null && getParentActivity() != null) {
            lp0 lp0Var = new lp0(getParentActivity(), this.Da);
            this.k2 = lp0Var;
            this.b1.addView(lp0Var, sye.o(-1, -2));
            this.b1.i(10, this.k2);
            this.b1.h(this.k2);
        }
    }

    public final ArrayList R6() {
        lu1 lu1Var = this.D0;
        if (lu1Var != null) {
            return lu1Var.Q;
        }
        return null;
    }

    public final boolean R7() {
        if (this.g2 != null && this.s4 == 0) {
            return true;
        }
        return false;
    }

    public final void R8(ArrayList arrayList, long j, wz9 wz9Var, boolean z, int i) {
        if (z) {
            dda.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            pl.f3(new vo0(this, j, (byte) 5), 400L);
            wz9Var.dismiss();
        }
    }

    public final void R9(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        qq8 qq8Var = new qq8(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            qq8Var.u2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        bf0 bf0Var = new bf0(getParentActivity());
        cm cmVar = new cm(pl.M(160.0f), 4, bf0Var, false);
        bf0Var.setImageDrawable(cmVar);
        bf0Var.addOnAttachStateChangeListener(new hq1(cmVar, (byte) 0));
        cmVar.j(j, false);
        qq8Var.v2 = true;
        qq8Var.s2 = bf0Var;
        showDialog(qq8Var);
    }

    public final void Ra(View view, float f, float f2, boolean z) {
        u87 u87Var;
        int i;
        int i2;
        if (view instanceof md2) {
            md2 md2Var = (md2) view;
            u87Var = md2Var.getMessageObject();
            md2Var.h1 = f;
            md2Var.i1 = f2;
            l77 l77Var = md2Var.jb;
            float f3 = md2Var.i1;
            l77Var.h = md2Var.getTranslationX() + f;
            l77Var.i = f3;
            l77Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof fm1) {
            u87Var = ((fm1) view).getMessageObject();
        } else {
            u87Var = null;
        }
        int Z6 = Z6(u87Var);
        if ((u87Var == null || ((i2 = u87Var.D) != 30 && i2 != 18 && i2 != 25)) && Z6 >= 2 && Z6 != 20 && Z6 != 21) {
            if (u87Var == null || ((i = u87Var.D) != 27 && i != 30 && !u87Var.X4() && !u87Var.r4() && !u87.d3(u87Var.k))) {
                D4(u87Var, z, true);
                Jc();
                Gd(false);
            }
        }
    }

    public final void Rb() {
        u87 u87Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.o6;
            if (u87Var == null && sparseArrayArr[i].size() != 0) {
                u87Var = (u87) this.G6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        if (getParentActivity() != null && u87Var != null && ((u87.R4(u87Var.k) || u87Var.h4()) && u87Var.F0() != null)) {
            TLRPC.Document F0 = u87Var.F0();
            qe4.H(this.currentAccount);
            File L = qe4.L(F0, null, false, true);
            TLRPC.Message message = u87Var.k;
            if (message != null && message.attachPath != null && (L == null || !L.exists())) {
                L = new File(u87Var.k.attachPath);
            }
            if (L != null && L.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!u87.L4(u87Var.k) && !u87Var.h4()) {
                    intent.setType(u87Var.u1());
                } else {
                    intent.setType("video/mp4");
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    try {
                        Activity parentActivity = getParentActivity();
                        StringBuilder sb = new StringBuilder();
                        a.d();
                        sb.append("org.telegram.messenger.beta");
                        sb.append(".provider");
                        intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity, sb.toString(), L));
                        intent.setFlags(1);
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(L));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131745172, null)), 500);
            }
        }
        B7();
        gd(0, true);
        Gd(false);
        td();
    }

    public final void Rc() {
        FrameLayout frameLayout;
        os1 os1Var;
        ux1 ux1Var;
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 29 && (frameLayout = this.W) != null) {
            int width = frameLayout.getWidth();
            int height = this.W.getHeight();
            Rect rect = this.Cd;
            if (width > 0 && height > 0 && (os1Var = this.a0) != null && os1Var.getVisibility() == 0 && this.a0.getAlpha() > 0.0f && (ux1Var = this.a0.p2) != null && ux1Var.getVisibility() == 0) {
                View audioVideoButtonContainer = this.a0.getAudioVideoButtonContainer();
                View sendButtonInternal = this.a0.getSendButtonInternal();
                if (audioVideoButtonContainer != null && audioVideoButtonContainer.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (sendButtonInternal != null && sendButtonInternal.getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z || z2) {
                    FrameLayout frameLayout2 = this.a0.p2;
                    int i = 0;
                    while (frameLayout2 != null && frameLayout2 != this.W) {
                        i += Math.round(frameLayout2.getTranslationY()) + frameLayout2.getTop();
                        ViewParent parent = frameLayout2.getParent();
                        if (parent instanceof View) {
                            frameLayout2 = (View) parent;
                        } else {
                            frameLayout2 = null;
                        }
                    }
                    if (frameLayout2 == this.W) {
                        int M = pl.M(44.0f);
                        if (z2 && (sendButtonInternal instanceof d02)) {
                            M = Math.max(M, ((d02) sendButtonInternal).l());
                        }
                        int d = a10.d(4.0f, (width - (width - this.a0.getRight())) - M, 0);
                        int d2 = a10.d(4.0f, i, 0);
                        int min = Math.min(height, pl.M(4.0f) + this.a0.p2.getHeight() + i);
                        if (min > d2 && width > d) {
                            if (!this.Ed || rect.left != d || rect.top != d2 || rect.right != width || rect.bottom != min) {
                                rect.set(d, d2, width, min);
                                this.W.setSystemGestureExclusionRects(this.Dd);
                                this.Ed = true;
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            if (this.Ed) {
                rect.setEmpty();
                this.W.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
                this.Ed = false;
            }
        }
    }

    public final void S4() {
        if (this.ob) {
            return;
        }
        if (b8()) {
            pl.W2(getParentActivity(), this.classGuid);
        } else {
            pl.X2(getParentActivity(), this.classGuid);
        }
    }

    public final void S5() {
        if (getParentActivity() != null && getParentActivity() != null && this.Y1 == null) {
            e51 e51Var = new e51(this, getParentActivity(), this, this.Da, (byte) 1);
            this.Y1 = e51Var;
            e51Var.a1 = a();
            e51 e51Var2 = this.Y1;
            e51Var2.o1 = true;
            e51Var2.d3 = new tt1(this);
        }
    }

    public final f25 S6() {
        cw1 cw1Var = this.Ca;
        if (cw1Var != null) {
            return cw1Var.S6();
        }
        return this.glassEngine;
    }

    public final void S8(sv0 sv0Var, String str) {
        if (ah7.s1(this.currentAccount).R2(true)) {
            sv0Var.run();
            l11.o(getParentActivity(), str, false, null);
            return;
        }
        rj.l0(getParentActivity(), this.Da, str, true, new po1((byte) 0, sv0Var, this, str));
    }

    public final void S9(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        c3b v = c3b.v(this.currentAccount, false);
        if (l.longValue() > 0 && bool.booleanValue()) {
            z = true;
        }
        v.h0(j, j2, z, true);
    }

    public final void Sa(int i) {
        boolean z;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        boolean z2 = false;
        byte b = 1;
        if (i == 0) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                return;
            }
            try {
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File r0 = pl.r0(null, false);
                if (r0 != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Activity parentActivity = getParentActivity();
                        a.d();
                        intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", r0));
                        intent.addFlags(2);
                        intent.addFlags(1);
                    } else {
                        intent.putExtra("output", Uri.fromFile(r0));
                    }
                    this.o8 = r0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
                return;
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        try {
            if (i == 1) {
                Activity parentActivity2 = getParentActivity();
                if (Build.VERSION.SDK_INT >= 33) {
                    if (parentActivity2.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                        return;
                    }
                } else if (parentActivity2.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    return;
                }
                if (oe2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                wc8 wc8Var = new wc8(0, z, true, this);
                if (this.g4 == 9) {
                    wc8Var.J = (byte) 1;
                    wc8Var.K = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !oe2.N(chat) && this.e.slowmode_enabled) {
                        wc8Var.J = (byte) 10;
                        wc8Var.K = true;
                    } else {
                        if (this.H5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        wc8Var.J = b;
                        wc8Var.K = z2;
                    }
                }
                wc8Var.Y = new ls9(this, (byte) 17);
                presentFragment(wc8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File t0 = pl.t0(false);
                    if (t0 != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Activity parentActivity3 = getParentActivity();
                            a.d();
                            intent2.putExtra("output", FileProvider.c(parentActivity3, "org.telegram.messenger.beta.provider", t0));
                            intent2.addFlags(2);
                            intent2.addFlags(1);
                        } else {
                            intent2.putExtra("output", Uri.fromFile(t0));
                        }
                        intent2.putExtra("android.intent.extra.sizeLimit", 2097152000L);
                        this.o8 = t0.getAbsolutePath();
                    }
                    startActivityForResult(intent2, 2);
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void Sb(int i, u87 u87Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
        String M0 = qf6.M0(2131745133, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                qdVar.U = qf6.M0(2131754054, null);
            } else {
                String k = zzb.k(new StringBuilder("+"), getUserConfig().f().phone, fc8.g());
                TLRPC.User user2 = this.f;
                qdVar.U = pl.U2(qf6.a0("AreYouSureShareMyContactInfoUser", null, 2131754052, k, jx2.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            qdVar.U = qf6.M0(2131754055, null);
        }
        alertDialog$Builder.j(qf6.M0(2131745174, null), new kf(this, i, u87Var, (byte) 3));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        showDialog(qdVar);
    }

    public final void Sc(boolean z) {
        bm6 bm6Var;
        ArrayList arrayList;
        boolean z2;
        lu1 lu1Var;
        lu1 lu1Var2;
        p87 p87Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        u87 u87Var;
        ArrayList arrayList2 = new ArrayList(iw6.d0(this.currentAccount).Z0);
        if (this.Lb == null) {
            this.Lb = new bm6();
        }
        bm6 bm6Var2 = this.Kb;
        if (bm6Var2 == null) {
            this.Kb = new bm6();
        } else {
            bm6Var2.b();
        }
        this.D0.Q.clear();
        this.Lb.b();
        bm6 bm6Var3 = null;
        bm6 bm6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            bm6Var = this.P6;
            arrayList = this.M6;
            z2 = true;
            if (i >= size) {
                break;
            }
            u87 u87Var2 = (u87) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    u87Var = (u87) arrayList.get(i2);
                    if (u87.B0(u87Var.k) == u87.B0(u87Var2.k) && u87Var.f1() == u87Var2.f1()) {
                        break;
                    }
                    i2++;
                } else {
                    u87Var = null;
                    break;
                }
            }
            if (u87Var2.m1 == 0) {
                if (u87Var == null) {
                    u87Var2.K(true);
                } else {
                    u87Var2.z0 = u87Var.z0;
                    u87Var2.y0 = u87Var.y0;
                }
            }
            if (u87Var != null) {
                u87Var2.n2 = u87Var.n2;
                if (this.D0.O && u87Var2.m1 != 0) {
                    u87Var.N(u87Var2);
                } else {
                    u87Var2.N(u87Var);
                }
            } else if (u87Var2.m1 == 0) {
                int i3 = Jd;
                Jd = i3 + 1;
                u87Var2.m1 = i3;
            }
            u87Var2.W2 = null;
            TLRPC.Message message2 = u87Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            u87Var2.P3();
            if (u87Var2.A2()) {
                p87 p87Var2 = (p87) bm6Var.f(u87Var2.e1());
                if (p87Var2 == null) {
                    p87Var2 = new p87();
                    p87Var2.n = this.pb;
                    long d1 = u87Var2.d1();
                    p87Var2.a = d1;
                    bm6Var.k(d1, p87Var2);
                } else if (bm6Var3 == null || bm6Var3.h(u87Var2.d1()) < 0) {
                    if (bm6Var4 == null) {
                        bm6Var4 = new bm6();
                    }
                    bm6Var4.k(u87Var2.d1(), p87Var2);
                }
                ArrayList arrayList3 = p87Var2.d;
                if (bm6Var3 == null) {
                    bm6Var3 = new bm6();
                }
                bm6Var3.k(p87Var2.a, p87Var2);
                if (p87Var2.d(u87Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((u87) arrayList3.get(i4)).f1() != u87Var2.f1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(u87Var2);
                            break;
                        }
                    }
                }
            } else if (u87Var2.e1() != 0) {
                u87Var2.k.grouped_id = 0L;
                u87Var2.e = 0L;
            }
            this.D0.Q.add(u87Var2);
            this.Lb.k(u87Var2.f1(), u87Var2);
            i++;
        }
        if (bm6Var3 != null) {
            for (int i5 = 0; i5 < bm6Var3.m(); i5++) {
                p87 p87Var3 = (p87) bm6Var3.n(i5);
                Collections.sort(p87Var3.d, new ta((byte) 20));
                p87Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.F3 != null && TextUtils.isEmpty(this.I3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                u87 u87Var3 = (u87) arrayList.get(i6);
                if (u87Var3 != null && (message = u87Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= u87Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.F3.f(u87Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(u87Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            u87 u87Var4 = (u87) arrayList4.get(i8);
            if (!this.Lb.d(u87Var4.f1())) {
                u87Var4.W2 = null;
                TLRPC.Message message3 = u87Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.D0.Q.add(u87Var4);
                this.Lb.k(u87Var4.f1(), u87Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.D0.Q.size();
            lu1Var = this.D0;
            if (i9 >= size2) {
                break;
            }
            u87 u87Var5 = (u87) lu1Var.Q.get(i9);
            if (u87Var5.A2() && (p87Var = (p87) bm6Var.f(u87Var5.d1())) != null) {
                ArrayList arrayList5 = p87Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    u87 u87Var6 = (u87) arrayList5.get(size3);
                    if (u87Var6 != u87Var5 && !this.Lb.d(u87Var6.f1())) {
                        this.D0.Q.add(i9, u87Var6);
                        this.Lb.k(u87Var6.f1(), u87Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(lu1Var.Q, new ta((byte) 21));
        u87 u87Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.D0.Q.size();
            lu1Var2 = this.D0;
            if (i10 >= size4) {
                break;
            }
            u87 u87Var8 = (u87) lu1Var2.Q.get(i10);
            if (this.pb && u87Var8 != null && i10 == 0) {
                Va(i10, u87Var8);
                i10++;
            }
            if (!this.pb && u87Var7 != null && u87Var8.X != u87Var7.X) {
                Va(i10, u87Var7);
                i10++;
            }
            bm6 bm6Var5 = this.Kb;
            int i11 = u87Var8.X;
            ArrayList arrayList6 = (ArrayList) bm6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = en4.s(this.Kb, i11);
            }
            arrayList6.add(u87Var8);
            if (this.pb && u87Var7 != null && i11 != u87Var7.X) {
                Va(i10, u87Var8);
                i10++;
            }
            if (!this.pb && i10 >= this.D0.Q.size() - 1) {
                Va(this.D0.Q.size(), u87Var8);
                i10++;
            }
            i10++;
            u87Var7 = u87Var8;
        }
        lu1Var2.P = iw6.d0(this.currentAccount).Z1();
        if (z) {
            this.D0.O();
            this.D0.J(true);
            if (this.D0.O ? getMediaDataController().M0 == 0 || !this.D0.Q.isEmpty() : !this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                z2 = false;
            }
            rc(z2);
            if (this.A0 != null) {
                U5(false);
                if (this.D0.O ? getMediaDataController().M0 != 0 || !this.D0.Q.isEmpty() : this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                    this.f1.setVisibility(8);
                    this.A0.setEmptyView(null);
                    return;
                }
                this.A0.setEmptyView(this.f1);
                xr1 xr1Var = this.A0;
                xr1Var.O0(xr1Var.D1());
            }
        }
    }

    public final void T4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.T4():void");
    }

    public final void T5(u87 u87Var, p87 p87Var, boolean z) {
        jn1 jn1Var;
        if (u87Var == null) {
            SparseArray[] sparseArrayArr = this.o6;
            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 0) {
                return;
            }
        }
        TLRPC.User user = this.f;
        TLRPC.Chat chat = this.e;
        TLRPC.EncryptedChat encryptedChat = this.h;
        TLRPC.ChatFull chatFull = this.s8;
        long j = this.d7;
        int c = (int) c();
        int i = this.g4;
        jn1 jn1Var2 = new jn1(this, (byte) 20);
        if (z) {
            jn1Var = new jn1(this, (byte) 21);
        } else {
            jn1Var = null;
        }
        jn1 jn1Var3 = jn1Var;
        rj.y(this, user, chat, encryptedChat, chatFull, j, u87Var, this.o6, p87Var, c, i, null, jn1Var2, jn1Var3, this.Da);
    }

    public final p87 T6(long j) {
        return (p87) this.P6.f(j);
    }

    public final boolean T7() {
        if (!mka.C0 && !this.Mb) {
            return false;
        }
        return true;
    }

    public final void T8(sv0 sv0Var, String str) {
        if (ah7.s1(this.currentAccount).R2(false)) {
            sv0Var.run();
            getParentActivity();
            l11.p(str);
            return;
        }
        rj.l0(getParentActivity(), this.Da, str, false, new po1((byte) 1, sv0Var, this, str));
    }

    public final void T9(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = qf6.M0(2131746005, null);
        if (oe2.p0(this.e)) {
            i = 2131746009;
        } else {
            i = 2131746010;
        }
        SpannableStringBuilder U2 = pl.U2(qf6.a0(null, null, i, vh3.s(j)));
        if (l.longValue() > 0) {
            str = qf6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        rj.f0(parentActivity, M0, U2, str, qf6.M0(2131751774, null), new mo1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void Ta(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.Ta(int):void");
    }

    public final boolean Tb() {
        if (U7() && this.F5 == null && this.H5 == null) {
            if (this.g4 != 8 && U7() && this.e != null) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.e.id, 1L);
                if (this.g4 != 8) {
                    if (f != null) {
                        if (f.closed && !oe2.i(this.currentAccount, this.e, f)) {
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void Tc() {
        int i;
        es1 es1Var = this.n3;
        if (es1Var == null) {
            return;
        }
        es1Var.setTranslationX(n7() / 2.0f);
        this.n3.setTranslationY((((this.A0.getTranslationY() + this.R9) + this.Y9) - pl.M(4.0f)) + pl.M(28.0f));
        float i2 = Utilities.i(pl.z1(this.Y9, -this.n3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.n3.setAlpha(this.x3 * i2);
        es1 es1Var2 = this.n3;
        if (this.x3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        es1Var2.setVisibility(i);
        float T1 = pl.T1(0.5f, 1.0f, i2);
        this.n3.setScaleX(T1);
        this.n3.setScaleY(T1);
    }

    public final void U4(int i, View view, boolean z) {
        int i2;
        if (view != null) {
            float f = ((float[]) this.Bd.b)[i];
            float f2 = (1.0f - this.wd.e) * (1.0f - this.ud.e) * f;
            view.setAlpha(f2);
            if (z) {
                if (f2 > 0.0f) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                if (view.getVisibility() != i2) {
                    view.setVisibility(i2);
                }
            }
        }
    }

    public final void U5(boolean z) {
        TLRPC.User user;
        TL_account.TL_businessIntro tL_businessIntro;
        TLRPC.User user2;
        TLRPC.Chat chat;
        Paint paint;
        int i;
        TL_account.TL_businessIntro tL_businessIntro2;
        if ((this.f1 == null || z) && getParentActivity() != null) {
            FrameLayout frameLayout = this.f1;
            if (frameLayout == null) {
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                this.f1 = frameLayout2;
                frameLayout2.setVisibility(4);
                this.m1.addView(this.f1, 3, sye.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.f1.setTranslationX(n7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.D0.O) {
                TextView textView = new TextView(getParentActivity());
                this.q2 = textView;
                textView.setText(qf6.M0(2131747928, null));
                this.q2.setTextSize(1, 14.0f);
                this.q2.setGravity(17);
                uub.X(this.q2, wtb.Zc, getResourceProvider());
                this.q2.setBackground(new uz9(this.q2, this.m1, pl.M(6.0f), getThemedPaint("paintChatActionBackground")));
                this.q2.setTypeface(pl.o());
                this.q2.setPadding(pl.M(10.0f), pl.M(2.0f), pl.M(10.0f), pl.M(3.0f));
                this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (a8()) {
                n69 n69Var = new n69(getParentActivity(), this.g4, this.s4, this.f4, getResourceProvider());
                this.j1 = n69Var;
                int M = pl.M(24.0f);
                n69 n69Var2 = this.j1;
                qu1 qu1Var = this.m1;
                Paint themedPaint = getThemedPaint("paintChatActionBackground");
                int i3 = wtb.a;
                n69Var.setBackground(new uz9(n69Var2, qu1Var, M, themedPaint));
                this.f1.addView(this.j1, sye.e(-2, -2, 17));
                this.l1.d(this.j1, this.m1, new pn0((byte) 23), false);
            } else if (this.g4 == 6) {
                Activity parentActivity = getParentActivity();
                TL_account.TL_businessChatLink tL_businessChatLink = this.e4;
                stb resourceProvider = getResourceProvider();
                ?? linearLayout = new LinearLayout(parentActivity);
                linearLayout.setOrientation(1);
                int i4 = wtb.Zc;
                wtb.v0(i4, resourceProvider);
                wtb.u0(i4);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231101);
                linearLayout.addView(imageView, sye.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                uub.X(textView2, i4, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(pl.M(208.0f));
                textView2.setText(pl.U2(qf6.M0(2131752675, null)));
                linearLayout.addView(textView2, sye.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                uub.X(textView3, i4, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(pl.M(208.0f));
                String str2 = tL_businessChatLink.link;
                q51[] q51VarArr = q51.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(wtb.Z(503316480, 503316480, 5, 5));
                textView3.setPadding(pl.M(7.0f), 0, pl.M(7.0f), 0);
                textView3.setOnClickListener(new t(tL_businessChatLink, this, (byte) 26));
                linearLayout.addView(textView3, sye.t(-2, -2, 49, 17, 0, 17, 17));
                this.k1 = linearLayout;
                linearLayout.setBackground(new uz9(this.k1, this.m1, pl.M(24.0f), getThemedPaint("paintChatActionBackground")));
                this.f1.addView(this.k1, sye.e(-2, -2, 17));
            } else if ((this.aa != null && this.f != null && !this.n) || (this.t8 != null && a() != getUserConfig().e() && ((this.t8.contact_require_premium && !getUserConfig().p()) || this.t8.send_paid_messages_stars > c3b.v(this.currentAccount, false).m().amount))) {
                this.h1 = new wq1(this, getParentActivity(), this.currentAccount, this.aa, this.Da);
                Vc();
                this.h1.setListener(new gm1(this, (byte) 0));
                LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                this.g1 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g1.setGravity(17);
                this.g1.addView(this.h1, sye.e(-2, -2, 17));
                this.f1.addView(this.g1, sye.e(-1, -2, 17));
                TLRPC.UserFull userFull = this.t8;
                if (userFull != null && (tL_businessIntro2 = userFull.business_intro) != null) {
                    this.h1.c(tL_businessIntro2.title, tL_businessIntro2.description);
                    this.h1.setSticker(this.t8.business_intro.sticker);
                }
                Uc();
            } else if (this.h == null) {
                if (this.x4 && this.g4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    qu1 qu1Var2 = this.m1;
                    aw1 aw1Var = this.Da;
                    LinearLayout linearLayout3 = new LinearLayout(parentActivity2);
                    int M2 = pl.M(18.0f);
                    if (aw1Var != null) {
                        paint = aw1Var.e("paintChatActionBackground");
                    } else {
                        paint = null;
                    }
                    if (paint == null) {
                        paint = wtb.T0("paintChatActionBackground");
                    }
                    int i5 = wtb.a;
                    linearLayout3.setBackground(new uz9(linearLayout3, qu1Var2, M2, paint));
                    linearLayout3.setPadding(pl.M(16.0f), pl.M(12.0f), pl.M(16.0f), pl.M(12.0f));
                    linearLayout3.setOrientation(1);
                    bf0 bf0Var = new bf0(parentActivity2);
                    if (wtb.g1(aw1Var)) {
                        i = wtb.Ja;
                    } else {
                        i = wtb.Zc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    op8.v(textView4, 1, 15.0f);
                    uub.X(textView4, i, aw1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(pl.M(210.0f));
                    textView4.setText(qf6.M0(2131754257, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    uub.X(textView5, i, aw1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(pl.M(160.0f));
                    textView5.setText(qf6.M0(2131743660, null));
                    linearLayout3.addView(bf0Var, sye.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout3.addView(textView4, sye.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout3.addView(textView5, sye.r(-2, -2, 1));
                    TLRPC.Document V = iw6.d0(ygc.t0).V("🥳");
                    if (V != null) {
                        cmb d = nr3.d(V.thumbs, wtb.c7, 0.2f, false);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        bf0Var.o(er5.b(V), null, "tgs", d, null);
                    }
                    this.f1.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!j8() && this.g4 == 0 && (((user2 = this.f) != null && user2.self) || ((chat = this.e) != null && chat.creator && !oe2.V(chat)))) {
                    Activity parentActivity3 = getParentActivity();
                    qu1 qu1Var3 = this.m1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    w92 w92Var = new w92(parentActivity3, qu1Var3, i2, this.Da);
                    this.n1 = w92Var;
                    this.f1.addView(w92Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.n1.setStatusText(pl.U2(qf6.M0(2131749184, null)));
                    }
                } else {
                    if (j8() && this.g4 == 0) {
                        str = this.v4 ? qf6.M0(2131747944, null) : qf6.M0(2131747886, null);
                    } else if (this.g4 == 1) {
                        str = qf6.M0(2131747879, null);
                    } else {
                        TLRPC.User user3 = this.f;
                        if (user3 != null) {
                            long j = user3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && ah7.K2(user3)) {
                                str = qf6.M0(2131749295, null);
                            }
                        }
                        if (this.g4 != 8 && ((user = this.f) == null || user.self || user.deleted || this.n)) {
                            str = qf6.M0(2131747911, null);
                        }
                    }
                    if (str == null) {
                        this.h1 = new xq1(this, getParentActivity(), this.currentAccount, this.aa, this.Da);
                        Vc();
                        this.h1.setListener(new gm1(this, (byte) 1));
                        TLRPC.UserFull userFull2 = this.t8;
                        if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null) {
                            this.h1.c(tL_businessIntro.title, tL_businessIntro.description);
                            this.h1.setSticker(this.t8.business_intro.sticker);
                        }
                        LinearLayout linearLayout4 = new LinearLayout(getParentActivity());
                        this.g1 = linearLayout4;
                        linearLayout4.setOrientation(1);
                        this.g1.setGravity(17);
                        this.g1.addView(this.h1, sye.e(-2, -2, 17));
                        this.f1.addView(this.g1, sye.e(-1, -2, 17));
                        Uc();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.q2 = textView6;
                    textView6.setText(str);
                    this.q2.setTextSize(1, 14.0f);
                    this.q2.setGravity(17);
                    uub.X(this.q2, wtb.Zc, getResourceProvider());
                    this.q2.setBackground(new uz9(this.q2, this.m1, pl.M(30.0f), getThemedPaint("paintChatActionBackground")));
                    this.q2.setTypeface(pl.o());
                    this.q2.setPadding(pl.M(9.0f), pl.M(2.0f), pl.M(9.0f), pl.M(3.0f));
                    this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.n1 = new w92(getParentActivity(), this.m1, 0, this.Da);
                int i6 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                w92 w92Var2 = this.n1;
                TLRPC.User user4 = this.f;
                if (i6 == 0) {
                    w92Var2.setStatusText(qf6.a0(null, null, 2131751090, mhc.k(user4, true)));
                } else {
                    w92Var2.setStatusText(qf6.a0(null, null, 2131751091, mhc.k(user4, true)));
                }
                this.f1.addView(this.n1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final float U6() {
        cw1 cw1Var = this.Ca;
        if (cw1Var != null) {
            this = cw1Var;
        }
        ls1 ls1Var = this.E1;
        if (ls1Var == null) {
            return 0.0f;
        }
        return ls1Var.b;
    }

    public final boolean U7() {
        if (!oe2.c0(this.e) || this.x4) {
            if (oe2.p0(this.e) && c() == 0 && !this.i4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void U8(java.lang.String r9, defpackage.u87 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.U8(java.lang.String, u87, boolean):void");
    }

    public final void U9(long j, long j2) {
        c3b.v(this.currentAccount, false).z(j, j2, new un1(this, j, j2, (byte) 0));
    }

    public final boolean Ua(TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline) {
        if (this.y8 != 0 && !tL_inlineButtonTypeSwitchInline.same_peer && this.parentLayout != null) {
            String str = "@" + this.f.username + " " + tL_inlineButtonTypeSwitchInline.query;
            if (this.y8 == this.l6) {
                this.y8 = 0L;
                this.a0.setFieldText(str);
                return true;
            }
            getMediaDataController().U1(this.y8, 0L, str, null, null, null, null, 0L, false, false, null);
            if (this.parentLayout.getFragmentStack().size() > 1) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if ((eVar instanceof cw1) && ((cw1) eVar).l6 == this.y8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = vh3.B(this.y8);
                long j = this.y8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = vh3.D(j);
                    long j2 = this.y8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                B4();
                presentFragment(new cw1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final void Ub() {
        if (getParentActivity() == null) {
            return;
        }
        c41.b0(this).t(qf6.M0(2131743472, null), this.Da).j();
    }

    public final void Uc() {
        boolean z;
        int i;
        int indexOf;
        TL_account.TL_businessIntro tL_businessIntro;
        TLRPC.UserFull userFull;
        if (a() != getUserConfig().e() && (userFull = this.t8) != null && userFull.business_intro != null && ((!userFull.contact_require_premium || getUserConfig().p()) && this.t8.send_paid_messages_stars <= 0)) {
            z = true;
        } else {
            z = false;
        }
        if (this.g1 != null) {
            if (z && this.i1 == null) {
                yq1 yq1Var = new yq1(this, getResourceProvider(), getParentActivity());
                this.i1 = yq1Var;
                d5f.b(yq1Var, 0.02f, 1.2f);
                this.i1.setOnClickListener(new om1(this, (byte) 14));
            }
            yq1 yq1Var2 = this.i1;
            if (yq1Var2 != null) {
                if (!z) {
                    yq1Var2.setVisibility(8);
                    return;
                }
                yq1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.t8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.t8.business_intro.title)) {
                    i = 2131749247;
                } else {
                    i = 2131749248;
                }
                String a0 = qf6.a0(null, null, i, mhc.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    rx8 rx8Var = new rx8(a0.substring(indexOf2, indexOf));
                    if (rx8Var.c != -1) {
                        rx8Var.c = -1;
                        rx8Var.invalidateSelf();
                    }
                    rx8Var.a(503316480);
                    rx8Var.setBounds(0, 0, rx8Var.getIntrinsicWidth(), pl.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(rx8Var), indexOf2, indexOf, 33);
                }
                this.i1.setCustomText(spannableStringBuilder);
                this.i1.setOverrideTextMaxWidth(gk5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.i1.getParent() != null && (!z || this.i1.getParent() != this.g1)) {
                    ((ViewGroup) this.i1.getParent()).removeView(this.i1);
                }
                if (z) {
                    ViewParent parent = this.i1.getParent();
                    LinearLayout linearLayout = this.g1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.i1, sye.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
            }
        }
    }

    public final boolean V4() {
        boolean z;
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && chatFull.boosts_unrestrict > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            pl.v1(getParentActivity().getCurrentFocus());
            k86.i1(this, this.S1, this.T1, this.l6, false);
        }
        return z;
    }

    public final int V6(u87 u87Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        md2 md2Var = this.K9;
        if (md2Var == null) {
            md2 md2Var2 = new md2(getParentActivity(), this.currentAccount, true, this.bb, this.Da);
            this.K9 = md2Var2;
            md2Var = md2Var2;
        }
        if (this.e == null && !mhc.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        md2Var.i6 = z2;
        md2 md2Var3 = this.K9;
        int i = this.g4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        md2Var3.k6 = z3;
        if (i == 3 && this.ob) {
            z4 = true;
        } else {
            z4 = false;
        }
        md2Var3.l6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        md2Var3.m6 = z5;
        if (oe2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        md2Var3.n6 = z6;
        this.K9.Z6 = R7();
        this.K9.a7 = e8();
        this.K9.b7 = d8();
        return this.K9.r0(u87Var, (p87) this.P6.f(u87Var.d1()), z);
    }

    public final boolean V7() {
        return mhc.w(this.f);
    }

    public final void V8(String str) {
        o.c(str, this.currentAccount, this.m1, null, this.Da);
    }

    public final void V9(ArrayList arrayList) {
        j7c j7cVar;
        if (arrayList != null && (j7cVar = this.g2) != null && j7cVar.U) {
            for (int i = 0; i < arrayList.size(); i++) {
                u87 u87Var = (u87) arrayList.get(i);
                if (u87Var != null && u87Var.D == 36) {
                    TLRPC.MessageMedia o1 = u87.o1(u87Var.k);
                    ConcurrentHashMap concurrentHashMap = c7d.a;
                    if (o1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!u87Var.U2) {
                            u87Var.U2 = true;
                            u87Var.n0(null);
                        }
                    }
                }
                if (u87Var != null && u87Var.Q2() && !u87Var.P3() && u87Var.d1() != 0 && !u87Var.U2) {
                    u87Var.U2 = true;
                    u87Var.n0(null);
                }
            }
        }
    }

    public final void Va(int i, u87 u87Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = qf6.u(u87Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(u87Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        u87 u87Var2 = new u87(this.currentAccount, tL_message, false, false);
        u87Var2.D = 10;
        u87Var2.U = 1;
        u87Var2.l0 = true;
        u87Var2.m1 = r7(u87Var.X);
        this.D0.Q.add(i, u87Var2);
    }

    public final void Vb(md2 md2Var) {
        if (getParentActivity() != null && md2Var != null && md2Var.P9 != null && md2Var.getPrimaryMessageObject() != null && md2Var.getPrimaryMessageObject().k != null && md2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().a4.getBoolean("bizbothint", false)) {
            getMessagesController().a4.edit().putBoolean("bizbothint", true).apply();
            if (!this.Jb) {
                this.Jb = true;
                if (this.O1 != null) {
                    return;
                }
                gk5 gk5Var = new gk5(getParentActivity(), 3);
                gk5Var.q(true);
                gk5Var.L = Layout.Alignment.ALIGN_NORMAL;
                gk5Var.d = -1L;
                gk5Var.U = true;
                gk5Var.e = true;
                gk5Var.j(true);
                gk5Var.r(8.0f);
                this.O1 = gk5Var;
                gk5Var.u(pl.U2(qf6.M0(2131748341, null)));
                this.O1.l(this.L);
                gk5 gk5Var2 = this.O1;
                gk5Var2.h = gk5.a(gk5Var2.getText(), this.O1.getTextPaint());
                this.m1.addView(this.O1, sye.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.m1.post(new lk1(this, md2Var, (byte) 5));
            }
        }
    }

    public final void Vc() {
        boolean z;
        int i;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        String a0;
        if (this.h1 == null) {
            return;
        }
        String str = null;
        if (oe2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().u1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !oe2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = qf6.a0(null, null, 2131743986, vh3.s(-j2), qf6.E(j, ','));
                } else {
                    a0 = qf6.a0(null, null, 2131743969, vh3.s(-j2));
                }
                SpannableStringBuilder S2 = pl.S2(f5b.U0(a0, 1.0f, null));
                if (i2 > 0) {
                    str = qf6.M0(2131748215, null);
                }
                this.h1.b(true, true, S2, str, new View.OnClickListener(this) {
                    public final cw1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r4;
                        long j3 = j;
                        cw1 cw1Var = this.b;
                        switch (b) {
                            case 0:
                                cw1Var.I9(j3);
                                return;
                            default:
                                cw1Var.J9(j3);
                                return;
                        }
                    }
                });
                return;
            }
            this.h1.b(false, false, null, null, null);
        } else if (a() != getUserConfig().e()) {
            TLRPC.UserFull userFull = this.t8;
            if (userFull != null) {
                if (userFull.contact_require_premium) {
                    ob2 ob2Var = this.h1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().N3()) {
                        i = 2131748324;
                    } else {
                        i = 2131748325;
                    }
                    ob2Var.b(z2, false, pl.U2(qf6.a0(null, null, i, vh3.s(this.l6))), qf6.M0(2131748281, null), new w10((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    ob2 ob2Var2 = this.h1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ob2Var2.b(z, false, pl.S2(f5b.U0(qf6.a0(null, null, 2131748323, vh3.s(this.l6), qf6.E(this.t8.send_paid_messages_stars, ',')), 1.0f, null)), qf6.M0(2131748215, null), new View.OnClickListener(this) {
                        public final cw1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r4;
                            long j32 = j3;
                            cw1 cw1Var = this.b;
                            switch (b) {
                                case 0:
                                    cw1Var.I9(j32);
                                    return;
                                default:
                                    cw1Var.J9(j32);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
            this.h1.b(false, false, null, null, null);
        } else {
            this.h1.b(false, false, null, null, null);
        }
    }

    public final void W4() {
        md2 md2Var;
        au1 au1Var;
        int i;
        if (!this.Kc && this.U3 && this.A0.H && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof md2) {
                        md2Var = (md2) childAt;
                        if (md2Var.getMessageObject() != null && md2Var.getMessageObject().k != null && md2Var.getMessageObject().k.video_processing_pending) {
                            if (md2Var.getCurrentPosition() != null) {
                                if (md2Var.getMessageObject() != null && (md2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = md2Var.getCurrentPosition().l;
                                    if (md2Var.getMessageObject().P3()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            md2Var.getLocationInWindow(iArr);
                            float timeY = md2Var.getTimeY() + iArr[1];
                            if (timeY >= pl.M(240.0f) && timeY <= (pl.q.y - pl.M(25.0f)) - pl.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    md2Var = null;
                    break;
                }
            }
            if (md2Var != null) {
                this.Kc = true;
                au1 au1Var2 = new au1(this, getParentActivity());
                au1Var2.q(true);
                au1Var2.L = Layout.Alignment.ALIGN_CENTER;
                au1Var2.d = 3500L;
                au1Var2.U = true;
                au1Var2.e = true;
                au1Var2.h = pl.M(150.0f);
                au1Var2.r(8.0f);
                this.Q1 = au1Var2;
                au1Var2.u(qf6.M0(2131743237, null));
                this.Q1.l(this.L);
                this.m1.addView(this.Q1, sye.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                md2Var.getLocationInWindow(iArr);
                this.R1 = md2Var.getTimeY() + iArr[1];
                this.Q1.setTranslationY(((-au1Var.getTop()) - pl.M(120.0f)) + this.R1);
                this.Q1.p(0.0f, (md2Var.Q9 / 2.0f) + (-pl.M(16.0f)) + iArr[0] + md2Var.S9);
                this.Q1.w();
                return;
            }
            pl.r(new mz(this, (byte) 13));
            pl.f3(new mz(this, (byte) 13), 2000L);
        }
    }

    public final void W5() {
        if (this.X3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.g4;
        if (i == 3) {
            tL_message.message = qf6.M0(2131745607, null);
        } else if (i == 9) {
            tL_message.message = qf6.M0(2131742435, null);
        } else {
            tL_message.message = qf6.M0(2131752644, null);
        }
        tL_message.id = 0;
        u87 u87Var = new u87(this.currentAccount, tL_message, false, false);
        this.X3 = u87Var;
        u87Var.D = 10;
        u87Var.U = 1;
    }

    public final boolean W7() {
        if (this.g4 == 1) {
            return true;
        }
        return false;
    }

    public final void W8(String str) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", jx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void W9() {
        this.R4 = true;
        if (this.E6) {
            pj7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new l40(messagesStorage, c(), this.l6, new fo1(this, (byte) 1), (byte) 11));
            return;
        }
        pj7 messagesStorage2 = getMessagesStorage();
        TLRPC.TL_messages_getUnreadMentions tL_messages_getUnreadMentions = new TLRPC.TL_messages_getUnreadMentions();
        tL_messages_getUnreadMentions.peer = getMessagesController().j1(this.l6);
        tL_messages_getUnreadMentions.limit = 1;
        if (this.x4) {
            tL_messages_getUnreadMentions.top_msg_id = (int) this.s4;
            tL_messages_getUnreadMentions.flags |= 1;
        }
        tL_messages_getUnreadMentions.add_offset = this.D6 - 1;
        getConnectionsManager().sendRequest(tL_messages_getUnreadMentions, new yl(this, messagesStorage2, (byte) 15));
    }

    public final void Wa(Bundle bundle, u87 u87Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && oe2.V(chat) && !oe2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().M0(Long.valueOf(this.e.linked_monoforum_id)) != null && !oe2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                ah7 messagesController = getMessagesController();
                TLRPC.Chat chat3 = this.e;
                long j = chat3.id;
                long j2 = chat3.linked_monoforum_id;
                ConcurrentHashMap concurrentHashMap = messagesController.f;
                concurrentHashMap.put(Long.valueOf(j), Long.valueOf(j2));
                concurrentHashMap.put(Long.valueOf(j2), Long.valueOf(j));
                bundle.putLong("reply_to_channel_direct", -this.e.linked_monoforum_id);
                return;
            }
        }
        TLRPC.Message message = u87Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = vh3.n(peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final void Wb(boolean z, boolean z2) {
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        View view;
        int i3;
        if (this.J0 != null && Y7()) {
            TLRPC.Chat chat = this.e;
            if (!chat.in_news && oe2.r0(chat)) {
                i3 = wtb.Ji;
            } else {
                i3 = wtb.Fi;
            }
            this.K0 = i3;
            this.J0.setProgressColor(getThemedColor(i3));
        }
        Object tag = this.J0.getTag();
        if (z) {
            if (tag != null) {
                return;
            }
        } else if (tag == null) {
            return;
        }
        AnimatorSet animatorSet = this.W0;
        Integer num = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.W0 = null;
        }
        RadialProgressView radialProgressView = this.J0;
        if (z) {
            num = 1;
        }
        radialProgressView.setTag(num);
        int i4 = 0;
        float f8 = 0.1f;
        if (z2) {
            this.W0 = new AnimatorSet();
            if (z) {
                this.J0.setVisibility(0);
                AnimatorSet animatorSet2 = this.W0;
                ts1 ts1Var = this.E0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ts1Var, property, 0.1f);
                ts1 ts1Var2 = this.E0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ts1Var2, property2, 0.1f);
                ts1 ts1Var3 = this.E0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(ts1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.J0, property, 1.0f), ObjectAnimator.ofFloat(this.J0, property2, 1.0f), ObjectAnimator.ofFloat(this.J0, property3, 1.0f));
                this.W0.setStartDelay(200L);
            } else {
                if (this.F0) {
                    view = this.G0;
                } else {
                    view = this.E0;
                }
                view.setVisibility(0);
                AnimatorSet animatorSet3 = this.W0;
                RadialProgressView radialProgressView2 = this.J0;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(radialProgressView2, property4, 0.1f);
                RadialProgressView radialProgressView3 = this.J0;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(radialProgressView3, property5, 0.1f);
                RadialProgressView radialProgressView4 = this.J0;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(radialProgressView4, property6, 0.0f), ObjectAnimator.ofFloat(view, property4, 1.0f), ObjectAnimator.ofFloat(view, property5, 1.0f), ObjectAnimator.ofFloat(view, property6, 1.0f));
            }
            this.W0.addListener(new y7((byte) 14, this, z));
            this.W0.setDuration(150L);
            this.W0.start();
            return;
        }
        RadialProgressView radialProgressView5 = this.J0;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        radialProgressView5.setVisibility(i);
        RadialProgressView radialProgressView6 = this.J0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.1f;
        }
        radialProgressView6.setScaleX(f);
        RadialProgressView radialProgressView7 = this.J0;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.1f;
        }
        radialProgressView7.setScaleY(f2);
        this.J0.setAlpha(1.0f);
        ts1 ts1Var4 = this.E0;
        if (!z && !this.F0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        ts1Var4.setVisibility(i2);
        oa6 oa6Var = this.G0;
        if (z || !this.F0) {
            i4 = 4;
        }
        oa6Var.setVisibility(i4);
        ts1 ts1Var5 = this.E0;
        if (!z && !this.F0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        ts1Var5.setScaleX(f3);
        oa6 oa6Var2 = this.G0;
        if (!z && this.F0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        oa6Var2.setScaleX(f4);
        ts1 ts1Var6 = this.E0;
        if (!z && !this.F0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        ts1Var6.setScaleY(f5);
        oa6 oa6Var3 = this.G0;
        if (!z && this.F0) {
            f8 = 1.0f;
        }
        oa6Var3.setScaleY(f8);
        ts1 ts1Var7 = this.E0;
        if (!z && !this.F0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        ts1Var7.setAlpha(f6);
        oa6 oa6Var4 = this.G0;
        if (!z && this.F0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        oa6Var4.setAlpha(f7);
    }

    public final void Wc(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.Wc(boolean):void");
    }

    public final void X4(boolean z) {
        if (this.f7 == 0) {
            if (z && !this.g7.isEmpty()) {
                this.f7 = System.currentTimeMillis();
            } else {
                this.f7 = 1L;
            }
            g8();
            xr1 xr1Var = this.A0;
            if (xr1Var != null) {
                xr1Var.invalidate();
            }
        }
    }

    public final void X5() {
        if (this.Y3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = qf6.M0(2131742436, null);
        tL_message.id = 0;
        u87 u87Var = new u87(this.currentAccount, tL_message, false, false);
        this.Y3 = u87Var;
        u87Var.D = 10;
        u87Var.U = 1;
    }

    public final naa X6() {
        ?? obj = new Object();
        int i = this.g4;
        if (i == 9) {
            obj.b = this.Sa;
        }
        if (i == 5) {
            String str = this.f4;
            int d7 = d7();
            obj.c = str;
            obj.a = d7;
        }
        return new naa(obj);
    }

    public boolean X7() {
        if (this.m1.getKeyboardHeight() > pl.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void X8(TLRPC.ReactionCount reactionCount) {
        M5(true);
        a2a.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Da);
    }

    public final void X9(boolean z) {
        TLRPC.Chat chat;
        if (this.Ga == null && (chat = this.e) != null && oe2.k(chat) && this.a0 != null && !oe2.p0(this.e)) {
            TLRPC.TL_channels_sendAsPeers L1 = getMessagesController().L1(this.l6, false);
            this.Ga = L1;
            if (L1 != null) {
                this.a0.H2(false, z);
            }
        }
    }

    public final boolean Xa(View view, RectF rectF) {
        if (rectF != null && this.A0 != null && view != null) {
            RectF rectF2 = this.yc;
            rectF2.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
            return !rectF2.intersect(rectF);
        }
        return false;
    }

    public final void Xb(Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = qf6.M0(2131752686, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131752687, null);
        alertDialog$Builder.j(qf6.M0(2131751363, null), new be(runnable, (byte) 5));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, getResourceProvider());
        }
    }

    public final void Xc() {
        u87 u87Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                xr1 xr1Var = this.A0;
                if (xr1Var != null) {
                    int childCount = xr1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.A0.getChildAt(i);
                        if (childAt instanceof md2) {
                            u87Var = ((md2) childAt).getMessageObject();
                        } else {
                            u87Var = null;
                        }
                        if (u87Var != null && u87Var.f1() < 0) {
                            long j = u87Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.z();
                return;
            }
            u87 u87Var2 = SecretMediaViewer.d().g0;
            if (u87Var2 != null && !u87Var2.O3()) {
                MediaController.z();
                u87Var2.f1();
            }
        }
    }

    public final void Y4(CharSequence charSequence) {
        boolean z;
        TLRPC.WebPage webPage;
        u87 u87Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        u87 u87Var2 = this.H5;
        if (u87Var2 != null && (message = u87Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.x5 != null && u87Var2 != null) {
            int i = u87Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.Y5) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            pl.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (y87.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                }
                if (z) {
                    this.Y5 = null;
                    os1 os1Var = this.a0;
                    if (os1Var != null) {
                        os1Var.M3 = null;
                        os1Var.N3 = true;
                    }
                    y87 y87Var = this.x5;
                    if (y87Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = os1Var.getFieldText();
                        u87 u87Var3 = this.F5;
                        if (u87Var3 == this.m4) {
                            u87Var = null;
                        } else {
                            u87Var = u87Var3;
                        }
                        y87Var.e(i2, null, fieldText, u87Var, this.D5, this.H5);
                    }
                    B6();
                    D6();
                }
            }
        }
    }

    public final boolean Y5(android.view.View r92, boolean r93, boolean r94, float r95, float r96, boolean r97, boolean r98, boolean r99) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.Y5(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final boolean Y7() {
        if (oe2.V(this.e) && !j8() && this.g4 == 0 && getMessagesController().F3()) {
            return true;
        }
        return false;
    }

    public final void Y8(md2 md2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        dy5 L = dy5.L(this, md2Var);
        wz9 wz9Var = new wz9(getParentActivity(), this.Da);
        L.p = new fn1(wz9Var, (byte) 0);
        if (z && getMessagesController().n4.w0.f) {
            L.b(2131231281, qf6.M0(2131742632, null), new jm1(this, str, (byte) 9), false);
        }
        L.b(2131232111, qf6.M0(2131742787, null), new on1(this, wz9Var, str, (byte) 1), false);
        if (z) {
            L.b(2131232362, qf6.M0(2131742505, null), new jm1(this, str, (byte) 10), false);
            L.k();
            TLRPC.User user = userArr[0];
            if (user != null) {
                L.j(this.currentAccount, user.id, new lk1(this, userArr, (byte) 6));
            } else {
                L.p(13, -1, qf6.M0(2131742833, null));
            }
        }
        wz9Var.e(L);
        wz9Var.f(md2Var, characterStyle, null, false);
        showDialog(wz9Var);
    }

    public final void Y9(u87 u87Var, boolean z, boolean z2) {
        if (u87Var != null && u87Var.r4()) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = u87Var.R0;
            tL_messages_clickSponsoredMessage.media = z;
            tL_messages_clickSponsoredMessage.fullscreen = z2;
            getConnectionsManager().sendRequest(tL_messages_clickSponsoredMessage, null);
        }
    }

    public final void Ya() {
        as1 as1Var;
        if (this.yb != 0 && !this.wb && (as1Var = this.C0) != null) {
            as1Var.G = true;
        }
        if (this.Bb) {
            this.Bb = false;
            N7();
        }
        this.yb = 0;
        this.zb = Integer.MIN_VALUE;
    }

    public final void Yb(int i) {
        int i2;
        if (getParentActivity() != null && this.e != null) {
            TextPaint textPaint = new TextPaint(1);
            ep9.o(textPaint, pl.M(15.0f));
            int i3 = 0;
            SpannableStringBuilder U2 = pl.U2(qf6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, pl.M(120.0f), TextUtils.TruncateAt.END)));
            if (i == 2131752425) {
                i3 = 2131623980;
            } else if (i == 2131752232) {
                i3 = 2131623984;
            } else if (i == 2131752380) {
                i3 = 2131624054;
            } else if (i == 2131752302) {
                i3 = 2131624060;
            }
            if (i3 != 0) {
                c41 b0 = c41.b0(this);
                b0.getClass();
                bj8 bj8Var = new bj8(b0.X(), b0.c, null, U2);
                bj8Var.c.f(i3, 24, 24, null);
                u31 b = b0.b(bj8Var, 1780);
                b.l = true;
                y21 y21Var = b.e;
                y21Var.pillStyle = true;
                y21Var.f();
                b.a = 1313167187;
                b.j();
                return;
            }
            if (i == 2131752271) {
                i2 = 2131232463;
            } else if (i == 2131752488) {
                i2 = 2131232453;
            } else {
                i2 = 2131232455;
            }
            Drawable mutate = getParentActivity().getResources().getDrawable(i2).mutate();
            c41 b02 = c41.b0(this);
            b02.getClass();
            u31 b2 = b02.b(new bj8(b02.X(), b02.c, mutate, U2), 1780);
            b2.l = true;
            y21 y21Var2 = b2.e;
            y21Var2.pillStyle = true;
            y21Var2.f();
            b2.a = 1313167187;
            b2.j();
        }
    }

    public final void Yc(u87 u87Var, boolean z) {
        if (this.D0 == null) {
            return;
        }
        getNotificationCenter().d(new ie7(this, u87Var, z, (byte) 9));
    }

    public final void Z4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.Z4():void");
    }

    public final int Z6(defpackage.u87 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.Z6(u87):int");
    }

    public final boolean Z7() {
        if (this.e != null) {
            return getMessagesController().m2(this.e);
        }
        ah7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.t8;
        messagesController.getClass();
        return ah7.Q2(userFull);
    }

    public final void Z8(Object[] objArr, nab nabVar, boolean z, TLRPC.StickerSet stickerSet) {
        int i;
        if (objArr.length > 2) {
            Object obj = objArr[2];
            if (obj instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) obj;
                if (objArr.length > 3) {
                    Object obj2 = objArr[3];
                    if (obj2 instanceof String) {
                        document.localThumbPath = (String) obj2;
                    }
                }
                c41 c41Var = new c41(nabVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744485;
                } else {
                    i = 2131744486;
                }
                u31 q = c41Var.q(document, qf6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final er1 Z9(md2 md2Var, CharacterStyle characterStyle) {
        k11 k11Var = this.tc;
        if (k11Var != null) {
            k11Var.a(true);
            this.tc = null;
        }
        if (characterStyle != null && md2Var != null && md2Var.getMessageObject() != null) {
            er1 er1Var = new er1(this, md2Var.getMessageObject().f1(), characterStyle, md2Var, (byte) 0);
            this.tc = er1Var;
            return er1Var;
        }
        this.tc = null;
        return null;
    }

    public final void Za() {
        int i;
        this.V4.clear();
        this.X4.clear();
        this.Z4 = 0;
        this.d5 = 0;
        this.e5 = 0;
        gd(0, true);
        iw6 mediaDataController = getMediaDataController();
        long a = a();
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull == null) {
            i = 0;
        } else {
            i = chatFull.pinned_msg_id;
        }
        mediaDataController.T0(0, i, a);
        this.f5 = true;
        hd();
    }

    public final void Zb() {
        TLRPC.Chat chat = this.e;
        if (chat != null) {
            boolean n0 = oe2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (oe2.N(chat2)) {
                    zf5 zf5Var = new zf5(a());
                    zf5Var.m0 = this;
                    presentFragment(zf5Var);
                    return;
                }
                return;
            } else if (oe2.w(1, chat2)) {
                yi1 yi1Var = new yi1(a());
                yi1Var.m0 = this;
                presentFragment(yi1Var);
                return;
            } else {
                return;
            }
        }
        this.Aa = new fg2(this, this.Da);
        this.A0.setOnInterceptTouchListener(new pn0((byte) 24));
        Ib(this.m1, false);
        showDialog(this.Aa, new nm1(this, (byte) 1));
    }

    public final void Zc(u87 u87Var, boolean z) {
        u87 u87Var2;
        if (this.D0 != null && this.fragmentView != null) {
            p87 p87Var = (p87) this.P6.f(u87Var.d1());
            if (p87Var != null) {
                ArrayList arrayList = p87Var.d;
                zr1 zr1Var = this.B0;
                if (zr1Var != null) {
                    zr1Var.U(p87Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((u87) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((u87) arrayList.get(i)).H = true;
                    }
                }
                this.D0.J(true);
                return;
            }
            u87 u87Var3 = (u87) this.G6[0].get(u87Var.f1());
            if (z) {
                u87Var.M1 = true;
                u87Var.H = true;
            }
            if (this.D0.O) {
                bm6 bm6Var = this.Lb;
                if (bm6Var != null) {
                    u87Var2 = (u87) bm6Var.f(u87Var.f1());
                } else {
                    u87Var2 = null;
                }
                int indexOf = this.D0.Q.indexOf(u87Var2);
                if (u87Var2 != null && z) {
                    u87Var2.M1 = true;
                    u87Var2.H = true;
                }
                if (indexOf >= 0) {
                    lu1 lu1Var = this.D0;
                    lu1Var.g(lu1Var.K + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.M6.indexOf(u87Var3);
            if (indexOf2 >= 0) {
                lu1 lu1Var2 = this.D0;
                lu1Var2.g(lu1Var2.K + indexOf2);
            }
        }
    }

    @Override
    public long a() {
        return this.l6;
    }

    public final void a5(boolean z) {
        TLRPC.ChatFull chatFull;
        String str;
        me2 me2Var = this.p8;
        if (me2Var != null && (((str = this.z8) != null || this.A8) && this.f6)) {
            brc.l(this.e, str, this.r8, Boolean.valueOf(!me2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z8 = null;
            this.A8 = false;
            return;
        }
        if (this.z8 != null && z && (chatFull = this.s8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            zt2.v(null, 2131748656, c41.b0(this), 2131624080, 36);
            this.z8 = null;
        }
        this.q8 = !this.f6;
    }

    public final ej8 a6(View view, nj1 nj1Var) {
        jm0 jm0Var;
        a35 a35Var;
        zl0 k;
        kra simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        c35 c35Var = this.K;
        if (c35Var != null) {
            c35 c35Var2 = this.J;
            if (c35Var2 == null) {
                c35Var2 = c35Var;
            }
            a35 a35Var2 = new a35(c35Var2, c35Var);
            jm0Var = new jm0(a35Var2, a35Var2, a35Var2);
            jm0Var.k = true;
            jm0Var.j = S6();
            zoc zocVar = this.l1;
            cw1 cw1Var = this.Ca;
            if (cw1Var == null) {
                cw1Var = this;
            }
            qu1 qu1Var = cw1Var.m1;
            jm0Var.h = zocVar;
            jm0Var.i = qu1Var;
            jm0Var.g = this.F;
            a35Var = a35Var2;
        } else {
            jm0Var = this.M;
            a35Var = null;
        }
        jm0 jm0Var2 = jm0Var;
        if (jm0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = h0e.k(this.Da);
        }
        return new ej8(getParentActivity(), view, nj1Var, simpleMenuOverlay, jm0Var2, a35Var, k, this.x, this.Da);
    }

    public final int a7() {
        so5 so5Var = this.parentLayout;
        int i = 0;
        if (so5Var == null || so5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof cw1) && ((cw1) eVar).l6 == this.l6) {
                    break;
                }
                i++;
            } else {
                i = indexOf;
                break;
            }
        }
        return i - indexOf;
    }

    public final boolean a8() {
        int i = this.g4;
        if (i != 5 && i != 9) {
            return false;
        }
        return true;
    }

    public final void a9(int i) {
        so5 so5Var = this.parentLayout;
        if (so5Var == null) {
            return;
        }
        e backgroundFragment = so5Var.getBackgroundFragment();
        if (backgroundFragment instanceof cw1) {
            cw1 cw1Var = (cw1) backgroundFragment;
            if (cw1Var.a() == this.l6) {
                finishFragment();
                cw1Var.k(i, 0, true, 0, true, 0);
                return;
            }
        }
        presentFragment(fa(i, this.l6));
    }

    public final void aa(u87 u87Var) {
        if (u87Var != null && u87Var.r4() && !u87Var.u0) {
            u87Var.u0 = true;
            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
            tL_messages_viewSponsoredMessage.random_id = u87Var.R0;
            getConnectionsManager().sendRequest(tL_messages_viewSponsoredMessage, null);
            getMessagesController().getClass();
        }
    }

    public final void ab(u87 u87Var) {
        if (u87Var == this.Fc) {
            this.Fc = null;
            zd(true);
            return;
        }
        xg7 N1 = getMessagesController().N1(this.l6);
        if (N1 != null) {
            N1.a.remove(u87Var);
        }
    }

    public final void ac(boolean r31, defpackage.u87 r32, defpackage.u87 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.rv1 r38, boolean r39, long r40, defpackage.fb7 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.ac(boolean, u87, u87, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, rv1, boolean, long, fb7, boolean):void");
    }

    public final void ad() {
        m8 m8Var;
        int i;
        if (this.h != null) {
            return;
        }
        xr1 xr1Var = this.A0;
        gs1 gs1Var = this.X1;
        if ((gs1Var != null && gs1Var.K) || ((m8Var = this.i9) != null && m8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        xr1Var.setImportantForAccessibility(i);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.og));
        hashSet.add(Integer.valueOf(wtb.K5));
        hashSet.add(Integer.valueOf(wtb.A5));
        hashSet.add(Integer.valueOf(wtb.q5));
        hashSet.add(Integer.valueOf(wtb.i5));
        hashSet.add(Integer.valueOf(wtb.h5));
        hashSet.add(Integer.valueOf(wtb.X9));
        hashSet.add(Integer.valueOf(wtb.da));
        hashSet.add(Integer.valueOf(wtb.oa));
        hashSet.add(Integer.valueOf(wtb.ia));
        hashSet.add(Integer.valueOf(wtb.na));
        hashSet.add(Integer.valueOf(wtb.ma));
        hashSet.add(Integer.valueOf(wtb.la));
        hashSet.add(Integer.valueOf(wtb.ka));
        hashSet.add(Integer.valueOf(wtb.ja));
        hashSet.add(Integer.valueOf(wtb.cd));
        hashSet.add(Integer.valueOf(wtb.gg));
        hashSet.add(Integer.valueOf(wtb.ae));
        hashSet.add(Integer.valueOf(wtb.Zd));
        hashSet.add(Integer.valueOf(wtb.J6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.yf));
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.uf));
        hashSet.add(Integer.valueOf(wtb.wf));
        hashSet.add(Integer.valueOf(wtb.vf));
        hashSet.add(Integer.valueOf(wtb.Je));
        hashSet.add(Integer.valueOf(wtb.kg));
        hashSet.add(Integer.valueOf(wtb.Ol));
        hashSet.add(Integer.valueOf(wtb.nf));
        hashSet.add(Integer.valueOf(wtb.Ve));
        hashSet.add(Integer.valueOf(wtb.t7));
        hashSet.add(Integer.valueOf(wtb.w7));
        hashSet.add(Integer.valueOf(wtb.yj));
        hashSet.add(Integer.valueOf(wtb.xj));
        hashSet.add(Integer.valueOf(wtb.zf));
        hashSet.add(Integer.valueOf(wtb.Sf));
        hashSet.add(Integer.valueOf(wtb.ag));
        hashSet.add(Integer.valueOf(wtb.Se));
        hashSet.add(Integer.valueOf(wtb.Tf));
        hashSet.add(Integer.valueOf(wtb.Pe));
        hashSet.add(Integer.valueOf(wtb.Ne));
        hashSet.add(Integer.valueOf(wtb.Le));
        hashSet.add(Integer.valueOf(wtb.Ke));
        hashSet.add(Integer.valueOf(wtb.v9));
        hashSet.add(Integer.valueOf(wtb.u9));
        hashSet.add(Integer.valueOf(wtb.q9));
        hashSet.add(Integer.valueOf(wtb.p9));
        hashSet.add(Integer.valueOf(wtb.o9));
        hashSet.add(Integer.valueOf(wtb.k9));
        hashSet.add(Integer.valueOf(wtb.m9));
        hashSet.add(Integer.valueOf(wtb.i9));
        hashSet.add(Integer.valueOf(wtb.j9));
        hashSet.add(Integer.valueOf(wtb.a9));
        hashSet.add(Integer.valueOf(wtb.Z8));
        hashSet.add(Integer.valueOf(wtb.X8));
        hashSet.add(Integer.valueOf(wtb.U8));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.Ib));
        hashSet.add(Integer.valueOf(wtb.od));
        hashSet.add(Integer.valueOf(wtb.Ob));
        hashSet.add(Integer.valueOf(wtb.Bd));
        hashSet.add(Integer.valueOf(wtb.ha));
        hashSet.add(Integer.valueOf(wtb.ga));
        hashSet.add(Integer.valueOf(wtb.fa));
        hashSet.add(Integer.valueOf(wtb.ea));
        hashSet.add(Integer.valueOf(wtb.Gc));
        hashSet.add(Integer.valueOf(wtb.hf));
        hashSet.add(Integer.valueOf(wtb.Ic));
        hashSet.add(Integer.valueOf(wtb.Hc));
        hashSet.add(Integer.valueOf(wtb.kf));
        hashSet.add(Integer.valueOf(wtb.jf));
        hashSet.add(Integer.valueOf(wtb.md));
        hashSet.add(Integer.valueOf(wtb.af));
        hashSet.add(Integer.valueOf(wtb.ld));
        hashSet.add(Integer.valueOf(wtb.Ze));
        hashSet.add(Integer.valueOf(wtb.Hb));
        hashSet.add(Integer.valueOf(wtb.Fc));
        hashSet.add(Integer.valueOf(wtb.Gb));
        hashSet.add(Integer.valueOf(wtb.Ec));
        hashSet.add(Integer.valueOf(wtb.Ld));
        hashSet.add(Integer.valueOf(wtb.Rb));
        hashSet.add(Integer.valueOf(wtb.Ce));
        hashSet.add(Integer.valueOf(wtb.Be));
        hashSet.add(Integer.valueOf(wtb.Cc));
        hashSet.add(Integer.valueOf(wtb.Ae));
        hashSet.add(Integer.valueOf(wtb.Bc));
        hashSet.add(Integer.valueOf(wtb.ze));
        hashSet.add(Integer.valueOf(wtb.Ac));
        hashSet.add(Integer.valueOf(wtb.ye));
        hashSet.add(Integer.valueOf(wtb.zc));
        hashSet.add(Integer.valueOf(wtb.xe));
        hashSet.add(Integer.valueOf(wtb.yc));
        hashSet.add(Integer.valueOf(wtb.we));
        hashSet.add(Integer.valueOf(wtb.xc));
        hashSet.add(Integer.valueOf(wtb.ve));
        hashSet.add(Integer.valueOf(wtb.wc));
        hashSet.add(Integer.valueOf(wtb.ue));
        hashSet.add(Integer.valueOf(wtb.vc));
        hashSet.add(Integer.valueOf(wtb.te));
        hashSet.add(Integer.valueOf(wtb.uc));
        hashSet.add(Integer.valueOf(wtb.se));
        hashSet.add(Integer.valueOf(wtb.tc));
        hashSet.add(Integer.valueOf(wtb.re));
        hashSet.add(Integer.valueOf(wtb.sc));
        hashSet.add(Integer.valueOf(wtb.qe));
        hashSet.add(Integer.valueOf(wtb.rc));
        hashSet.add(Integer.valueOf(wtb.pe));
        hashSet.add(Integer.valueOf(wtb.qc));
        hashSet.add(Integer.valueOf(wtb.me));
        hashSet.add(Integer.valueOf(wtb.oe));
        hashSet.add(Integer.valueOf(wtb.ne));
        hashSet.add(Integer.valueOf(wtb.le));
        hashSet.add(Integer.valueOf(wtb.mc));
        hashSet.add(Integer.valueOf(wtb.ke));
        hashSet.add(Integer.valueOf(wtb.lc));
        hashSet.add(Integer.valueOf(wtb.je));
        hashSet.add(Integer.valueOf(wtb.kc));
        hashSet.add(Integer.valueOf(wtb.ie));
        hashSet.add(Integer.valueOf(wtb.dc));
        hashSet.add(Integer.valueOf(wtb.cc));
        hashSet.add(Integer.valueOf(wtb.he));
        hashSet.add(Integer.valueOf(wtb.ge));
        hashSet.add(Integer.valueOf(wtb.ec));
        hashSet.add(Integer.valueOf(wtb.gc));
        hashSet.add(Integer.valueOf(wtb.fc));
        hashSet.add(Integer.valueOf(wtb.de));
        hashSet.add(Integer.valueOf(wtb.ce));
        hashSet.add(Integer.valueOf(wtb.fe));
        hashSet.add(Integer.valueOf(wtb.jc));
        hashSet.add(Integer.valueOf(wtb.ee));
        hashSet.add(Integer.valueOf(wtb.be));
        hashSet.add(Integer.valueOf(wtb.ic));
        hashSet.add(Integer.valueOf(wtb.hc));
        hashSet.add(Integer.valueOf(wtb.Yd));
        hashSet.add(Integer.valueOf(wtb.Xd));
        hashSet.add(Integer.valueOf(wtb.Yb));
        hashSet.add(Integer.valueOf(wtb.Ud));
        hashSet.add(Integer.valueOf(wtb.Xb));
        hashSet.add(Integer.valueOf(wtb.Td));
        hashSet.add(Integer.valueOf(wtb.Sd));
        hashSet.add(Integer.valueOf(wtb.Wb));
        hashSet.add(Integer.valueOf(wtb.Rd));
        hashSet.add(Integer.valueOf(wtb.Vb));
        hashSet.add(Integer.valueOf(wtb.Qd));
        hashSet.add(Integer.valueOf(wtb.Ub));
        hashSet.add(Integer.valueOf(wtb.Pd));
        hashSet.add(Integer.valueOf(wtb.Od));
        hashSet.add(Integer.valueOf(wtb.Md));
        hashSet.add(Integer.valueOf(wtb.Id));
        hashSet.add(Integer.valueOf(wtb.Qb));
        hashSet.add(Integer.valueOf(wtb.Hd));
        hashSet.add(Integer.valueOf(wtb.Qc));
        hashSet.add(Integer.valueOf(wtb.Gd));
        hashSet.add(Integer.valueOf(wtb.Pb));
        hashSet.add(Integer.valueOf(wtb.Fd));
        hashSet.add(Integer.valueOf(wtb.nd));
        hashSet.add(Integer.valueOf(wtb.Ed));
        hashSet.add(Integer.valueOf(wtb.Dd));
        hashSet.add(Integer.valueOf(wtb.Cd));
        hashSet.add(Integer.valueOf(wtb.Ad));
        hashSet.add(Integer.valueOf(wtb.zd));
        hashSet.add(Integer.valueOf(wtb.yd));
        hashSet.add(Integer.valueOf(wtb.xd));
        hashSet.add(Integer.valueOf(wtb.wd));
        hashSet.add(Integer.valueOf(wtb.qa));
        hashSet.add(Integer.valueOf(wtb.r7));
        hashSet.add(Integer.valueOf(wtb.zb));
        hashSet.add(Integer.valueOf(wtb.vd));
        hashSet.add(Integer.valueOf(wtb.ud));
        hashSet.add(Integer.valueOf(wtb.Mb));
        hashSet.add(Integer.valueOf(wtb.td));
        hashSet.add(Integer.valueOf(wtb.sd));
        hashSet.add(Integer.valueOf(wtb.rd));
        hashSet.add(Integer.valueOf(wtb.Lb));
        hashSet.add(Integer.valueOf(wtb.Kb));
        hashSet.add(Integer.valueOf(wtb.qd));
        hashSet.add(Integer.valueOf(wtb.pd));
        hashSet.add(Integer.valueOf(wtb.Jb));
        hashSet.add(Integer.valueOf(wtb.kd));
        hashSet.add(Integer.valueOf(wtb.jd));
        hashSet.add(Integer.valueOf(wtb.Fb));
        hashSet.add(Integer.valueOf(wtb.Eb));
        hashSet.add(Integer.valueOf(wtb.Db));
        hashSet.add(Integer.valueOf(wtb.Cb));
        hashSet.add(Integer.valueOf(wtb.Bb));
        hashSet.add(Integer.valueOf(wtb.Ab));
        hashSet.add(Integer.valueOf(wtb.Yc));
        hashSet.add(Integer.valueOf(wtb.Wc));
        hashSet.add(Integer.valueOf(wtb.Vc));
        hashSet.add(Integer.valueOf(wtb.dd));
        hashSet.add(Integer.valueOf(wtb.bd));
        hashSet.add(Integer.valueOf(wtb.ad));
        hashSet.add(Integer.valueOf(wtb.sb));
        hashSet.add(Integer.valueOf(wtb.rb));
        hashSet.add(Integer.valueOf(wtb.Uc));
        hashSet.add(Integer.valueOf(wtb.ra));
        hashSet.add(Integer.valueOf(wtb.o8));
        hashSet.add(Integer.valueOf(wtb.n8));
        hashSet.add(Integer.valueOf(wtb.m8));
        hashSet.add(Integer.valueOf(wtb.l8));
        hashSet.add(Integer.valueOf(wtb.k8));
        hashSet.add(Integer.valueOf(wtb.j8));
        hashSet.add(Integer.valueOf(wtb.i8));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.gd));
        hashSet.add(Integer.valueOf(wtb.fd));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.pa));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.B8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
    }

    @Override
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return !this.inPreviewMode;
    }

    @Override
    public final boolean allowPresentFragment() {
        return !this.inPreviewMode;
    }

    @Override
    public void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        bda d = bda.d(messageMedia, this.l6, this.F5, this.m4, null, null, z, i2);
        d.K = X6();
        d.Q = j;
        d.R = j7();
        d.T = this.y5;
        getSendMessagesHelper().q0(d);
        if (this.g4 == 0) {
            da(false);
        }
        if (i == 0 || i == 1) {
            E4();
        }
        if (this.I5) {
            this.i6 = true;
        }
    }

    public final void b5() {
        TLRPC.ChatFull N0;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        if (this.N1 == null && oe2.n0(this.e) && (N0 = getMessagesController().N0(this.e.id)) != null && this.a0 != null && getParentActivity() != null && (stickerSet = N0.emojiset) != null) {
            ss1 ss1Var = this.d1;
            if (ss1Var == null || ss1Var.getVisibility() != 0) {
                ik5 ik5Var = ik5.n;
                if (ik5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (a0 = getMediaDataController().a0(stickerSet)) != null && !a0.documents.isEmpty()) {
                        j = a0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        ik5Var.b();
                        gk5 gk5Var = new gk5(getParentActivity(), 3);
                        this.N1 = gk5Var;
                        gk5Var.j(true);
                        this.N1.q(true);
                        gk5 gk5Var2 = this.N1;
                        gk5Var2.L = Layout.Alignment.ALIGN_CENTER;
                        gk5Var2.r(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new pm(j, this.N1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new zdc(pl.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.N1.u(pl.I2(qf6.M0(2131749188, null), spannableStringBuilder, "%s"));
                        gk5 gk5Var3 = this.N1;
                        gk5Var3.h = gk5.a(gk5Var3.getText(), this.N1.getTextPaint());
                        gk5 gk5Var4 = this.N1;
                        gk5Var4.d = -1L;
                        gk5Var4.setPadding(pl.M(6.0f), 0, pl.M(6.0f), 0);
                        this.N1.l(this.L);
                        pl.f3(new mz(this, (byte) 4), 300L);
                    }
                }
            }
        }
    }

    public final void b6() {
        if (this.h == null && this.M2 == null && getParentActivity() != null) {
            ot1 ot1Var = new ot1(this, getParentActivity());
            this.M2 = ot1Var;
            ot1Var.setTag(1);
            this.b1.addView(this.M2, sye.o(-1, 48));
            this.b1.i(1, this.M2);
            this.b1.h(this.M2);
            this.M2.setOnClickListener(new om1(this, (byte) 11));
            this.M2.setEnabled(!isInPreviewMode());
            this.M2.setBackground(wtb.L0(false));
            mj8 mj8Var = new mj8(getParentActivity(), this.Da);
            this.O2 = mj8Var;
            this.M2.addView(mj8Var, sye.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.M2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.U2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.U2.setTextColor(getThemedColor(wtb.We));
            this.U2.setTypeface(pl.o());
            this.M2.addView(this.U2, sye.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                bw1 bw1Var = new bw1(this, getParentActivity());
                bw1[] bw1VarArr = this.R2;
                bw1VarArr[i] = bw1Var;
                bw1Var.setTextSize(14);
                uub.W(bw1VarArr[i], wtb.We, getResourceProvider());
                bw1VarArr[i].setTypeface(pl.o());
                this.M2.addView(bw1VarArr[i], sye.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                pt1 pt1Var = new pt1((byte) 0, getParentActivity(), this);
                ura[] uraVarArr = this.S2;
                uraVarArr[i] = pt1Var;
                pt1Var.setTextSize(14);
                uub.W(uraVarArr[i], wtb.Xe, getResourceProvider());
                this.M2.addView(uraVarArr[i], sye.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                qv1 qv1Var = new qv1(this, getParentActivity());
                qv1[] qv1VarArr = this.T2;
                qv1VarArr[i] = qv1Var;
                this.M2.addView(qv1Var, sye.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                qt1 qt1Var = new qt1(getParentActivity());
                bf0[] bf0VarArr = this.Q2;
                bf0VarArr[i] = qt1Var;
                qt1Var.setBlurAllowed(true);
                bf0VarArr[i].setRoundRadius(pl.M(2.0f));
                this.M2.addView(bf0VarArr[i], sye.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    bw1VarArr[i].setVisibility(4);
                    qv1VarArr[i].setVisibility(4);
                    uraVarArr[i].setVisibility(4);
                    bf0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.a3 = imageView;
            imageView.setImageResource(2131232305);
            ImageView imageView2 = this.a3;
            int i2 = wtb.Ue;
            stb resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.a3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.a3.setContentDescription(qf6.M0(2131754718, null));
            this.a3.setVisibility(4);
            this.a3.setAlpha(0.0f);
            this.a3.setScaleX(0.4f);
            this.a3.setScaleY(0.4f);
            ImageView imageView4 = this.a3;
            int i3 = wtb.x7;
            uub.R(imageView4, wtb.f0(getThemedColor(i3) & 436207615, 1, -1), null, uub.g(i3, 25), getResourceProvider());
            this.M2.addView(this.a3, sye.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.a3.setOnClickListener(new om1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.Y2 = imageView5;
            imageView5.setImageResource(2131231990);
            uub.s(this.Y2, i2, getResourceProvider(), mode);
            this.Y2.setScaleType(scaleType);
            this.Y2.setVisibility(8);
            this.Y2.setContentDescription(qf6.M0(2131751998, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Da);
            this.Z2 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.Z2.setSize(pl.M(16.0f));
            this.Z2.setStrokeWidth(2.0f);
            this.Z2.setProgressColor(getThemedColor(wtb.Ve));
            this.M2.addView(this.Z2, sye.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            uub.R(this.Y2, wtb.f0(getThemedColor(i3) & 436207615, 1, pl.M(14.0f)), null, uub.g(i3, 25), getResourceProvider());
            this.M2.addView(this.Y2, sye.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.Y2.setOnClickListener(new om1(this, (byte) 13));
            fd(false);
        }
    }

    public final int b7() {
        return Math.max(this.d5, this.e5);
    }

    public final boolean b8() {
        return !TextUtils.isEmpty(this.j4);
    }

    public final void b9(int i) {
        if (this.fragmentView != null) {
            hg0 L6 = L6(i, false);
            if (L6 instanceof md2) {
                md2 md2Var = (md2) L6;
                ha9 ha9Var = md2Var.O;
                TLRPC.MessagePeerReaction L1 = md2Var.getMessageObject().L1();
                if (L1 != null && (ha9Var.H || L1.big)) {
                    ca9.d(this, null, L6, null, 0.0f, 0.0f, ga9.d(L1.reaction), this.currentAccount, !L1.big ? 1 : 0);
                    ca9.f();
                }
                ha9Var.H = false;
                u87 u87Var = md2Var.T5;
                if (u87Var != null) {
                    u87Var.i5();
                }
            } else if (L6 instanceof fm1) {
                fm1 fm1Var = (fm1) L6;
                ha9 ha9Var2 = fm1Var.F0;
                TLRPC.MessagePeerReaction L12 = fm1Var.getMessageObject().L1();
                if (L12 != null && (ha9Var2.H || L12.big)) {
                    ca9.d(this, null, L6, null, 0.0f, 0.0f, ga9.d(L12.reaction), this.currentAccount, !L12.big ? 1 : 0);
                    ca9.f();
                }
                ha9Var2.H = false;
                u87 u87Var2 = fm1Var.Q0;
                if (u87Var2 != null) {
                    u87Var2.i5();
                }
            }
        }
    }

    public final boolean ba() {
        u87 u87Var;
        tm tmVar;
        u87 u87Var2;
        ImageReceiver photoImage;
        tm m;
        boolean z;
        md2 md2Var;
        boolean z2;
        if (this.A0 != null && ((u87Var = MediaController.z().v0) == null || u87.L4(u87Var.k))) {
            gk5 gk5Var = this.I2;
            ArrayList arrayList = null;
            if (gk5Var != null && gk5Var.W && (md2Var = this.ac) != null) {
                ImageReceiver photoImage2 = md2Var.getPhotoImage();
                tmVar = photoImage2.m();
                if (tmVar != null) {
                    u87Var2 = md2Var.getMessageObject();
                    if (photoImage2.x() + md2Var.getTop() > this.A0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.O8 = z2;
                } else {
                    u87Var2 = null;
                }
            } else {
                tmVar = null;
                u87Var2 = null;
            }
            if (u87Var2 == null) {
                int childCount = this.A0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof md2) {
                        md2 md2Var2 = (md2) childAt;
                        u87 messageObject = md2Var2.getMessageObject();
                        boolean h4 = messageObject.h4();
                        if (!messageObject.g4() && !messageObject.S4() && ((u87.L4(messageObject.k) || h4) && messageObject.r0 == null && (m = (photoImage = md2Var2.getPhotoImage()).m()) != null)) {
                            float top = childAt.getTop() + photoImage.M0;
                            float f = photoImage.O0 + top;
                            if (f >= 0.0f && top <= this.A0.getMeasuredHeight()) {
                                if (u87Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.O8 = z;
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    u87Var2 = messageObject;
                                    tmVar = m;
                                    break;
                                }
                                u87Var2 = messageObject;
                                tmVar = m;
                            }
                        }
                    }
                    i++;
                }
            }
            if (u87Var2 != null && !MediaController.z().H(u87Var2)) {
                G7(true);
                if (u87Var2.h4()) {
                    boolean V = MediaController.z().V(u87Var2);
                    MediaController z3 = MediaController.z();
                    if (V) {
                        arrayList = j6(u87Var2, false);
                    }
                    z3.u0(arrayList, false);
                    return V;
                }
                mka.C(true);
                u87Var2.b0 = tmVar.n();
                u87Var2.d0 = tmVar.o();
                tmVar.stop();
                if (PhotoViewer.O0(u87Var2)) {
                    PhotoViewer.l9.M();
                }
                return MediaController.z().V(u87Var2);
            }
        }
        return false;
    }

    public final void bb(u87 u87Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(u87Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            lu1 lu1Var = this.D0;
            if (lu1Var != null && !lu1Var.O) {
                lu1Var.s(lu1Var.K + indexOf);
            }
        }
    }

    public final void bc(ArrayList arrayList) {
        ac(true, null, null, arrayList, null, true, 0, null, false, 0L, null, true);
    }

    public final void bd(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.D0.M((u87) arrayList.get(i), false, z);
        }
    }

    @Override
    public final long c() {
        int i;
        if (!this.x4 && (i = this.g4) != 3 && i != 5 && i != 8) {
            return 0L;
        }
        return this.s4;
    }

    public final void c5() {
        ArrayList arrayList;
        int i;
        if (this.pb) {
            int i2 = -1;
            int i3 = 0;
            long j = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= arrayList.size()) {
                    break;
                }
                long e1 = ((u87) arrayList.get(i3)).e1();
                if (j != e1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((u87) arrayList.remove(i2));
                        }
                        Collections.sort(arrayList2, new ta((byte) 22));
                        arrayList.addAll(i2, arrayList2);
                    }
                    i2 = i3;
                    j = e1;
                }
                i3++;
            }
            if (i2 >= 0 && j != 0 && arrayList.size() - i2 > 1) {
                int size = arrayList.size() - i2;
                ArrayList arrayList3 = new ArrayList();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList3.add((u87) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void c6() {
        int i;
        int i2;
        if (this.g3 == null && getParentActivity() != null) {
            rs1 rs1Var = new rs1(this, getParentActivity(), (byte) 1);
            this.g3 = rs1Var;
            rs1Var.setClickable(false);
            this.g3.setWillNotDraw(false);
            this.Bd.s(4, false, false);
            this.g3.setClipToPadding(false);
            vn vnVar = new vn(getParentActivity(), true, true, true);
            this.j3 = vnVar;
            k63 k63Var = k63.h;
            vnVar.b(0.25f, 280L, k63Var);
            this.j3.setTextSize(pl.M(15.0f));
            this.j3.setTypeface(pl.o());
            uub.U(this.j3, wtb.qf, getResourceProvider());
            this.j3.setGravity(3);
            this.g3.addView(this.j3, sye.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.W.addView(this.g3, sye.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            vn vnVar2 = new vn(getParentActivity(), true, false, true);
            this.k3 = vnVar2;
            vnVar2.b(0.0f, 420L, k63Var);
            this.k3.setScaleProperty(0.7f);
            this.k3.setTextSize(pl.M(15.0f));
            this.k3.setGravity(5);
            this.k3.setTypeface(pl.o());
            uub.U(this.k3, wtb.o6, getResourceProvider());
            vn vnVar3 = this.k3;
            if (this.yd.f) {
                i = 2131745531;
            } else {
                i = 2131745530;
            }
            vnVar3.setText(qf6.M0(i, null));
            vn vnVar4 = this.k3;
            vnVar4.n = false;
            vnVar4.setPadding(pl.M(15.33f), 0, pl.M(15.33f), 0);
            this.k3.setOnClickListener(new om1(this, (byte) 2));
            this.k3.setAlpha(0.5f);
            this.k3.setClickable(false);
            this.g3.addView(this.k3, sye.e(-2, -1, 117));
            vn vnVar5 = new vn(getParentActivity(), true, true, true);
            this.l3 = vnVar5;
            vnVar5.setGravity(17);
            this.l3.setTypeface(pl.o());
            uub.U(this.l3, wtb.sf, getResourceProvider());
            this.l3.setTextSize(pl.M(15.0f));
            vn vnVar6 = this.l3;
            int i3 = wtb.d6;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = wtb.i6;
            uub.R(vnVar6, wtb.g0(themedColor, wtb.v(themedColor2, getThemedColor(i4))), uub.M(i3), uub.p(i3, i4), getResourceProvider());
            vn vnVar7 = this.l3;
            if (this.D0.O) {
                i2 = 2131745596;
            } else {
                i2 = 2131745579;
            }
            vnVar7.setText(qf6.M0(i2, null));
            this.l3.setOnClickListener(new om1(this, (byte) 3));
            this.l3.setVisibility(8);
            this.l3.setAlpha(0.0f);
            this.g3.addView(this.l3, sye.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!oe2.T(chat) || this.e.megagroup) && this.g4 != 7 && !oe2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.i3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.i3.setImageResource(2131232425);
                uub.s(this.i3, wtb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.i3;
                int i5 = wtb.z8;
                uub.R(imageView2, wtb.f0(getThemedColor(i5), 1, -1), null, uub.M(i5), getResourceProvider());
                this.g3.addView(this.i3, sye.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.i3.setOnClickListener(new om1(this, (byte) 4));
                this.i3.setContentDescription(qf6.M0(2131754775, null));
            }
            if (this.g4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.h3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.h3.setImageResource(2131232084);
                uub.s(this.h3, wtb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.h3;
                int i6 = wtb.z8;
                uub.R(imageView4, wtb.f0(getThemedColor(i6), 1, -1), null, uub.M(i6), getResourceProvider());
                this.g3.addView(this.h3, sye.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.h3.setOnClickListener(new om1(this, (byte) 5));
                this.h3.setContentDescription(qf6.M0(2131748811, null));
            }
        }
    }

    public final defpackage.ii8 c7(defpackage.u87 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.c7(u87, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ii8");
    }

    public final boolean c8() {
        int i = this.g4;
        if (((i == 0 && this.s4 == 0) || i == 3) && this.l6 == getUserConfig().e() && !b8()) {
            return true;
        }
        return false;
    }

    public final void c9(long j, boolean z, boolean z2) {
        if (!pl.E1(getParentActivity())) {
            return;
        }
        ppb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void ca(u87 u87Var) {
        e eVar;
        cw1 cw1Var;
        so5 so5Var = this.parentLayout;
        if (so5Var == null) {
            return;
        }
        long j = u87Var.k.action.channel_id;
        if (so5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        so5 so5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof cw1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = so5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) so5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof cw1) {
                    ((ActionBarLayout) so5Var2).b(indexOf, new cw1(x07.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) so5Var2).b(indexOf, new ProfileActivity(x07.k(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof va2) {
                    ((ActionBarLayout) so5Var2).b(indexOf, new va2(x07.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof sh2) {
                    if (((sh2) eVar2).e1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) so5Var2).b(indexOf, new sh2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            cw1Var = this;
        } else {
            cw1Var = this;
            pl.e3(new dd7(cw1Var, eVar, u87Var, so5Var2, (byte) 27));
        }
        pl.f3(new vo0(cw1Var, j, (byte) 1), 1000L);
    }

    @Override
    public final boolean canBeginSlide() {
        l6c l6cVar;
        t69 t69Var;
        ux1 ux1Var;
        if ((this.g4 != 5 || (!this.M6.isEmpty() && this.s4 != 0)) && (((l6cVar = this.n0) == null || (l6cVar.y <= 0.0f && !l6cVar.c0)) && !this.A9 && !this.yd.f && this.M9)) {
            os1 os1Var = this.a0;
            if (!os1Var.u3 && ((!os1Var.d1 || (ux1Var = os1Var.f1) == null || ux1Var.getVisibility() != 0) && ((!os1Var.J0() || !os1Var.m0.w) && !e.hasSheets(os1Var.E3) && this.ma == 0.0f && ((t69Var = this.wa) == null || !t69Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb(u87 u87Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(u87Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            lu1 lu1Var = this.D0;
            if (lu1Var != null && !lu1Var.O) {
                lu1Var.K(lu1Var.K + indexOf, true);
            }
        }
    }

    public final void cc(u87 u87Var) {
        ac(true, u87Var, null, null, null, true, 0, null, false, 0L, null, true);
    }

    public final void cd() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.cd():void");
    }

    @Override
    public final android.view.View createView(android.content.Context r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.createView(android.content.Context):android.view.View");
    }

    public final void d5(boolean z) {
        eh7 eh7Var;
        if (this.d4 == 2 && (eh7Var = this.b4) != null) {
            String str = this.J3;
            pf7 pf7Var = eh7Var.F;
            if (!TextUtils.equals(eh7Var.y, str)) {
                String trim = str.trim();
                String str2 = null;
                if (trim.charAt(0) != '$' && trim.charAt(0) != '#') {
                    trim = null;
                } else {
                    int indexOf = trim.indexOf(64);
                    if (indexOf >= 0) {
                        String substring = trim.substring(0, indexOf);
                        str2 = trim.substring(indexOf + 1);
                        trim = substring;
                    }
                }
                pl.r(pf7Var);
                lbb lbbVar = eh7Var.E;
                if (lbbVar != null && lbbVar.I != 0) {
                    ConnectionsManager.getInstance(lbbVar.c).cancelRequest(lbbVar.I, true);
                    lbbVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    eh7Var.y = str;
                    eh7Var.E = new lbb(eh7Var.r, str2, trim);
                    if (z) {
                        pf7Var.run();
                    } else {
                        pl.f3(pf7Var, 1000L);
                    }
                }
                lbb lbbVar2 = eh7Var.E;
                if (lbbVar2 != null && lbbVar2.J > 0) {
                    eh7Var.f();
                }
            }
        }
    }

    public final void d6() {
        if (this.s2 == null && this.I1 == null) {
            mn4 mn4Var = new mn4(getParentActivity(), this.Da);
            this.r2 = mn4Var;
            mn4Var.setViewType(7);
            t8b t8bVar = new t8b(getParentActivity(), this.r2, 1, null);
            this.s2 = t8bVar;
            t8bVar.setClickable(true);
            this.s2.d.setText(qf6.M0(2131747885, null));
            this.s2.setVisibility(8);
            this.s2.addView(this.r2, 0);
            this.s2.e(true, false);
            this.Z3.addView(this.s2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            ri5 ri5Var = new ri5(this.currentAccount, this.resourceProvider, parentActivity);
            this.I1 = ri5Var;
            ri5Var.setOnHashtagClickListener(new im1(this, (byte) 1));
            this.I1.setOnScrollListener(new y(this, (byte) 15));
            this.I1.setVisibility(8);
            this.Z3.addView(this.I1, -1, -1);
            D5();
            B5();
        }
    }

    public final int d7() {
        if (this.g4 == 5) {
            return (int) this.s4;
        }
        return 0;
    }

    public final boolean d8() {
        j7c j7cVar = this.g2;
        if (j7cVar != null && j7cVar.U && j7cVar.a.f) {
            return true;
        }
        return false;
    }

    public final void d9() {
        U5(false);
        boolean z = this.fragmentBeginToShow;
        xr1 xr1Var = this.A0;
        if (!z) {
            xr1Var.X1 = false;
            xr1Var.Y1 = false;
            xr1Var.setEmptyView(this.f1);
            xr1 xr1Var2 = this.A0;
            xr1Var2.X1 = true;
            xr1Var2.Y1 = true;
            return;
        }
        xr1Var.setEmptyView(this.f1);
    }

    public final void da(boolean z) {
        int i;
        if (this.A0 != null) {
            ArrayList arrayList = this.M6;
            if (!arrayList.isEmpty() && !this.Va.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((u87) arrayList.get(i)).r4()) {
                        i++;
                    }
                } else {
                    i = 0;
                }
                this.C0.g1(i, 0);
                this.A0.G0();
            }
        }
    }

    public final void db() {
        if (this.i8 == null && this.j8 == null && this.k8 == null) {
            mz mzVar = this.n8;
            if (mzVar != null) {
                pl.r(mzVar);
                this.n8 = null;
            }
            this.e8 = Integer.MAX_VALUE;
            this.g8 = false;
            this.h8 = 0L;
            this.i8 = null;
            this.j8 = null;
            this.k8 = null;
        }
    }

    public final void dc(u87 u87Var, rv1 rv1Var) {
        ac(true, u87Var, null, null, null, true, 0, rv1Var, false, 0L, null, true);
    }

    public final void dd() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.y1 == null) {
            return;
        }
        boolean z4 = false;
        if (this.F9 && !A7() && !this.a0.W0() && !this.ob && (!this.H3 || getMediaDataController().Z0.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.h6 != 0 && SystemClock.elapsedRealtime() >= this.h6 + 150) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.z1 = false;
        } else {
            this.U7 = 0;
            this.B6 = 0;
            z2 = true;
        }
        os1 os1Var = this.a0;
        if (os1Var != null && os1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        x02 x02Var = this.y1;
        if (z && !z3) {
            z4 = true;
        }
        x02Var.e(1, z4, z2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        u87 u87Var;
        TLRPC.MessageReplies messageReplies;
        u87 u87Var2;
        so5 so5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull Y1;
        TLRPC.User X1;
        boolean z;
        TLRPC.User X12;
        sr1 sr1Var;
        os1 os1Var;
        TLRPC.Chat chat;
        aw3 editField;
        boolean z2;
        boolean z3;
        nab nabVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        os1 os1Var2;
        cw1 cw1Var = this;
        if (i == es7.C) {
            cw1Var.u6(objArr);
            return;
        }
        if (i == es7.m4) {
            xr1 xr1Var = cw1Var.A0;
            if (xr1Var != null) {
                xr1Var.m1();
            }
            v77 v77Var = cw1Var.la;
            if (v77Var != null) {
                v77Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == es7.H) {
                if (((Integer) objArr[0]).intValue() == cw1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        cw1Var.finishFragment();
                        i5.b(cw1Var.currentAccount);
                    }
                }
            } else if (i == es7.t3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                e51 e51Var = cw1Var.Y1;
                if (e51Var != null && e51Var.isShowing()) {
                    cw1Var.Y1.W(true);
                }
                if (z2 && (os1Var2 = cw1Var.a0) != null && os1Var2.T0()) {
                    cw1Var.a0.M0(true);
                }
                if (objArr.length > 1) {
                    Object obj2 = objArr[1];
                    if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                        final TLRPC.StickerSet stickerSet2 = ((TLRPC.TL_messages_stickerSet) obj2).set;
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        if (objArr.length > 4) {
                            z3 = ((Boolean) objArr[4]).booleanValue();
                        } else {
                            z3 = false;
                        }
                        Dialog dialog = cw1Var.visibleDialog;
                        if ((dialog instanceof nab) && (tL_messages_stickerSet = (nabVar = (nab) dialog).I1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            nabVar.I1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (nabVar.j1 != null) {
                                nabVar.Q0();
                                nabVar.O0();
                                nabVar.j1.f();
                            }
                            nabVar.N0();
                            iw6.d0(nabVar.a).s1(nabVar.I1);
                            nabVar.y0();
                            if (objArr.length > 2) {
                                Object obj3 = objArr[2];
                                if (obj3 instanceof TLRPC.Document) {
                                    TLRPC.Document document = (TLRPC.Document) obj3;
                                    if (objArr.length > 3) {
                                        Object obj4 = objArr[3];
                                        if (obj4 instanceof String) {
                                            document.localThumbPath = (String) obj4;
                                        }
                                    }
                                    c41 c41Var = new c41(nabVar.c, cw1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744485;
                                    } else {
                                        i3 = 2131744486;
                                    }
                                    u31 q = c41Var.q(document, qf6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final nab nabVar2 = new nab(cw1Var.getParentActivity(), cw1Var, tL_inputStickerSetID, null, cw1Var.a0, cw1Var.Da);
                            final boolean z6 = z3;
                            cw1Var = this;
                            nabVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    cw1.this.Z8(objArr, nabVar2, z6, stickerSet2);
                                }
                            });
                            cw1Var.showDialog(nabVar2);
                        }
                    }
                }
            } else if (i == es7.l4) {
                xr1 xr1Var2 = cw1Var.A0;
                if (xr1Var2 != null) {
                    xr1Var2.m1();
                }
                TextView textView = cw1Var.f3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    ura uraVar = cw1Var.S2[i5];
                    if (uraVar != null) {
                        uraVar.invalidate();
                    }
                }
                gs1 gs1Var = cw1Var.X1;
                if (gs1Var != null) {
                    gs1Var.getListView().m1();
                }
                su suVar = cw1Var.a4;
                if (suVar != null) {
                    suVar.m1();
                }
                UndoView undoView = cw1Var.N3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                os1 os1Var3 = cw1Var.a0;
                if (os1Var3 != null && (editField = os1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                qv1[] qv1VarArr = cw1Var.T2;
                qv1 qv1Var = qv1VarArr[0];
                if (qv1Var != null) {
                    qv1Var.invalidate();
                }
                qv1 qv1Var2 = qv1VarArr[1];
                if (qv1Var2 != null) {
                    qv1Var2.invalidate();
                }
            } else if (i == es7.T1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == es7.g1) {
                Long l = (Long) objArr[0];
                if (cw1Var.s8 != null && (chat = cw1Var.e) != null && chat.id == l.longValue()) {
                    cw1Var.s8.online_count = ((Integer) objArr[1]).intValue();
                    sr1 sr1Var2 = cw1Var.p1;
                    if (sr1Var2 != null) {
                        sr1Var2.m();
                        cw1Var.p1.n(false);
                    }
                }
            } else if (i == es7.F) {
                if (((Long) objArr[0]).longValue() == cw1Var.l6 && (os1Var = cw1Var.a0) != null) {
                    os1Var.H2(false, true);
                }
            } else if (i == es7.j3) {
                os1 os1Var4 = cw1Var.a0;
                if (os1Var4 != null) {
                    os1Var4.I2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = ah7.u5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (cw1Var.e != null) {
                        TLRPC.Chat M0 = cw1Var.getMessagesController().M0(Long.valueOf(cw1Var.e.id));
                        if (M0 != null) {
                            cw1Var.e = M0;
                        }
                    } else if (cw1Var.f != null && (X1 = cw1Var.getMessagesController().X1(Long.valueOf(cw1Var.f.id))) != null) {
                        cw1Var.f = X1;
                    }
                    cw1Var.wd(true);
                }
                if (!cw1Var.j8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (cw1Var.e != null && (sr1Var = cw1Var.p1) != null) {
                        sr1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    cw1Var.s();
                    cw1Var.Gd(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && cw1Var.e != null) {
                    cw1Var.Z7();
                    TLRPC.Chat M02 = cw1Var.getMessagesController().M0(Long.valueOf(cw1Var.e.id));
                    if (M02 != null) {
                        cw1Var.e = M02;
                        cw1Var.Z7();
                        z = !cw1Var.j8();
                        cw1Var.Oc(false);
                        os1 os1Var5 = cw1Var.a0;
                        if (os1Var5 != null) {
                            os1Var5.L1(cw1Var.currentAccount, cw1Var.l6);
                        }
                        g54 g54Var = cw1Var.T3;
                        if (g54Var != null) {
                            g54Var.i();
                        }
                    }
                }
                TLRPC.User user = cw1Var.f;
                if (user != null && mhc.w(user) && (X12 = cw1Var.getMessagesController().X1(Long.valueOf(cw1Var.f.id))) != null) {
                    cw1Var.f = X12;
                }
                if (cw1Var.g2 != null) {
                    boolean I4 = cw1Var.I4();
                    j7c j7cVar = cw1Var.g2;
                    if (j7cVar.c != I4) {
                        j7cVar.setTabsEnabled(I4);
                        if (cw1Var.n0 != null && !cw1Var.k8()) {
                            cw1Var.n0.d();
                        }
                        cw1Var.Dd();
                    }
                }
                sr1 sr1Var3 = cw1Var.p1;
                if (sr1Var3 != null && z) {
                    sr1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    cw1Var.zd(true);
                }
                r7 r7Var = cw1Var.j0;
                if (r7Var != null) {
                    if (oe2.T(cw1Var.e) && !oe2.p0(cw1Var.e)) {
                        long j2 = cw1Var.e.linked_monoforum_id;
                        if (j2 != 0 && oe2.z(cw1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    r7Var.Q(70, z4);
                }
            } else if (i == 1) {
                ve4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!cw1Var.ob) {
                    if (longValue == cw1Var.l6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = cw1Var.g4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !cw1Var.isPaused && LaunchActivity.S() == cw1Var && cw1Var.x5 == null && !arrayList.isEmpty() && ((u87) arrayList.get(0)).f1() < 0) {
                                int f1 = ((u87) arrayList.get(0)).f1();
                                if (((u87) arrayList.get(0)).k != null && ((u87) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                cw1Var.za(f1, z5);
                            }
                            ve4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !cw1Var.qd && cw1Var.f != null && cw1Var.a() != cw1Var.getUserConfig().e() && (Y1 = cw1Var.getMessagesController().Y1(cw1Var.f.id)) != null && Y1.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    u87 u87Var3 = (u87) arrayList.get(i4);
                                    if (u87Var3.f1() > 0 && !u87Var3.O3() && !u87Var3.r4()) {
                                        cw1Var.qd = true;
                                        cw1Var.getMessagesController().f3(cw1Var.f, cw1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            cw1Var.Qa(arrayList, true);
                        }
                    } else if (oe2.T(cw1Var.e) && !cw1Var.e.megagroup && (chatFull = cw1Var.s8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            u87 u87Var4 = (u87) arrayList.get(i9);
                            if (u87Var4.e4()) {
                                cw1Var.N6.put(u87Var4.f1(), u87Var4);
                            }
                        }
                        cw1Var.I5();
                    }
                    ve4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == es7.E) {
                cw1Var.X9(true);
            } else if (i == es7.D) {
                cw1Var.z4();
            } else if (i == es7.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == cw1Var.l6) {
                        cw1Var.finishFragment();
                    }
                } else if (pl.Q1() && (so5Var = cw1Var.parentLayout) != null && so5Var.getFragmentStack().size() > 1) {
                    cw1Var.finishFragment();
                } else {
                    cw1Var.removeSelfFromStack(true);
                }
            } else if (i == es7.t) {
                long longValue2 = ((Long) objArr[0]).longValue();
                boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                if (longValue2 == cw1Var.a() && (booleanValue2 || cw1Var.parentLayout.getLastFragment() != cw1Var)) {
                    if (cw1Var.parentLayout.getLastFragment() == cw1Var) {
                        cw1Var.finishFragment();
                    } else {
                        cw1Var.removeSelfFromStack(true);
                    }
                }
            } else {
                int i10 = es7.A;
                SparseArray[] sparseArrayArr = cw1Var.G6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = cw1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (u87Var2 = (u87) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && u87Var2.y2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (cw1Var.I5) {
                            wm1 wm1Var = cw1Var.D4;
                            if (wm1Var != null) {
                                pl.r(wm1Var);
                                cw1Var.D4 = null;
                            }
                            u87Var2.k.replies.read_max_id = intValue3;
                        } else {
                            wm1 wm1Var2 = new wm1(cw1Var, u87Var2, intValue3);
                            cw1Var.D4 = wm1Var2;
                            pl.f3(wm1Var2, 500L);
                        }
                    }
                } else if (i == es7.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = cw1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (u87Var = (u87) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = u87Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer y1 = cw1Var.getMessagesController().y1(oe2.M(cw1Var.e, cw1Var.getMessagesController().N0(cw1Var.e.id), false));
                            int size3 = u87Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (u87.C1(u87Var.k.replies.recent_repliers.get(i11)) == u87.C1(y1)) {
                                    u87Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            u87Var.k.replies.recent_repliers.add(0, y1);
                        }
                        TLRPC.MessageReplies messageReplies2 = u87Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = es7.z;
                    int i13 = es7.y;
                    if ((i == i13 || i == i12) && cw1Var.l6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = cw1Var.s4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = cw1Var.A4;
                            ArrayList arrayList2 = cw1Var.M6;
                            if (intValue4 > i14) {
                                cw1Var.A4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    u87 u87Var5 = (u87) arrayList2.get(i15);
                                    int f12 = u87Var5.f1();
                                    if (!u87Var5.O3() && f12 > 0 && f12 <= cw1Var.A4) {
                                        if (!u87Var5.F4()) {
                                            break;
                                        }
                                        u87Var5.J5();
                                        lu1 lu1Var = cw1Var.D0;
                                        if (lu1Var != null) {
                                            lu1Var.H(u87Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > cw1Var.B4) {
                                cw1Var.B4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    u87 u87Var6 = (u87) arrayList2.get(i16);
                                    int f13 = u87Var6.f1();
                                    if (u87Var6.O3() && f13 > 0 && f13 <= cw1Var.B4) {
                                        if (!u87Var6.F4()) {
                                            break;
                                        }
                                        u87Var6.J5();
                                        lu1 lu1Var2 = cw1Var.D0;
                                        if (lu1Var2 != null) {
                                            lu1Var2.M(u87Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        cw1Var.p6(i, objArr);
        cw1Var.q6(i, objArr);
        cw1Var.r6(i, objArr);
        cw1Var.s6(i, objArr);
        cw1Var.t6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        e51 e51Var = this.Y1;
        if (e51Var != null && this.visibleDialog == e51Var) {
            e51Var.p1.p0(false);
            this.Y1.d();
            this.Y1.p1.v0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.Y1 && dialog != this.Aa && !(dialog instanceof vx0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e5() {
        this.U.d();
        ed();
        Nc();
        y5();
        v5();
        A5();
        z5();
        D5();
        O7();
        boolean z = true;
        if (this.w.s == 1) {
            z = false;
        }
        if (this.Ib != z) {
            this.Ib = z;
            checkSystemBarColors();
        }
    }

    public final TextureView e6(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        pl.r(this.Q8);
        if (this.K8 == null) {
            rs1 rs1Var = new rs1(this, getParentActivity(), (byte) 2);
            this.K8 = rs1Var;
            rs1Var.setOutlineProvider(new bm0(this, (byte) 3));
            this.K8.setClipToOutline(true);
            this.K8.setWillNotDraw(false);
            vx vxVar = new vx(getParentActivity());
            this.M8 = vxVar;
            vxVar.setBackgroundColor(0);
            if (z) {
                this.K8.addView(this.M8, sye.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.N8 = textureView;
            textureView.setOpaque(false);
            this.M8.addView(this.N8, sye.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.K8.getParent();
        if (viewGroup != null && viewGroup != this.m1) {
            viewGroup.removeView(this.K8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            this.m1.addView(this.K8, 1, new FrameLayout.LayoutParams(pl.d3(e8(), T7()), pl.d3(e8(), T7())));
        }
        this.K8.setTag(null);
        this.M8.setDrawingReady(false);
        return this.N8;
    }

    public final long e7() {
        if (this.g4 == 3) {
            return this.s4;
        }
        return 0L;
    }

    public final boolean e8() {
        j7c j7cVar = this.g2;
        if (j7cVar != null) {
            return j7cVar.c;
        }
        if (oe2.c0(this.e) && I4()) {
            return true;
        }
        return false;
    }

    public final void e9() {
        long j;
        Integer valueOf = Integer.valueOf(this.n6);
        ArrayList arrayList = this.z6;
        arrayList.add(valueOf);
        if (this.g4 == 7) {
            yi5 a = yi5.a(this.currentAccount);
            String str = this.J3;
            int i = this.classGuid;
            int i2 = this.d4;
            int i3 = this.n6;
            this.n6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.O7 != 0) {
            ah7 messagesController = getMessagesController();
            long j2 = this.l6;
            long j3 = this.d7;
            int i4 = this.O7;
            int i5 = this.classGuid;
            int i6 = this.g4;
            long j4 = this.s4;
            int i7 = this.C4;
            int i8 = this.n6;
            this.n6 = i8 + 1;
            messagesController.g3(j2, j3, false, 30, 0, i4, true, 0, i5, 4, i6, j4, i7, i8, this.x4);
        } else if (this.M7 != 0 && (!j8() || this.M7 == this.e8 || this.x4)) {
            this.P7 = this.M7;
            int i9 = this.B7;
            if (i9 != 0) {
                this.d7 = i9;
                ah7 messagesController2 = getMessagesController();
                long j5 = this.d7;
                boolean z = this.z7;
                byte b = this.y7;
                int i10 = this.M7;
                int i11 = this.classGuid;
                int i12 = this.g4;
                long j6 = this.s4;
                int i13 = this.C4;
                int i14 = this.n6;
                this.n6 = i14 + 1;
                messagesController2.g3(j5, 0L, z, b, i10, 0, true, 0, i11, 3, i12, j6, i13, i14, this.x4);
            } else {
                ah7 messagesController3 = getMessagesController();
                long j7 = this.l6;
                long j8 = this.d7;
                boolean z2 = this.z7;
                byte b2 = this.y7;
                int i15 = this.M7;
                int i16 = this.classGuid;
                int i17 = this.g4;
                long j9 = this.s4;
                int i18 = this.C4;
                int i19 = this.n6;
                this.n6 = i19 + 1;
                messagesController3.g3(j7, j8, z2, b2, i15, 0, true, 0, i16, 3, i17, j9, i18, i19, this.x4);
            }
        } else if (this.A7) {
            this.n6++;
        } else {
            ah7 messagesController4 = getMessagesController();
            long j10 = this.l6;
            long j11 = this.d7;
            boolean z3 = this.z7;
            byte b3 = this.y7;
            int i20 = this.M7;
            int i21 = this.classGuid;
            int i22 = this.g4;
            long j12 = this.s4;
            int i23 = this.C4;
            int i24 = this.n6;
            this.n6 = i24 + 1;
            messagesController4.g3(j10, j11, z3, b3, i20, 0, true, 0, i21, 2, i22, j12, i23, i24, this.x4);
        }
        int i25 = this.g4;
        if (i25 == 0 || (i25 == 3 && e7() == getUserConfig().e())) {
            if (j8() && !this.x4) {
                return;
            }
            arrayList.add(Integer.valueOf(this.n6));
            ah7 messagesController5 = getMessagesController();
            long j13 = this.l6;
            long j14 = this.d7;
            int i26 = this.classGuid;
            if (this.g4 == 3) {
                j = 0;
            } else {
                j = this.s4;
            }
            long j15 = j;
            int i27 = this.C4;
            int i28 = this.n6;
            this.n6 = i28 + 1;
            messagesController5.g3(j13, j14, false, 1, 0, 0, true, 0, i26, 2, 1, j15, i27, i28, this.x4);
        }
    }

    public final boolean ea() {
        os1 os1Var = this.a0;
        boolean z = os1Var.o3;
        if (z) {
            os1Var.g2();
            this.S3 = true;
        }
        pl.i3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void eb(boolean z) {
        u87 u87Var = this.c8;
        if (u87Var != null) {
            if (z) {
                boolean[] zArr = this.W6;
                zArr[1] = true;
                zArr[0] = true;
                this.a8 = 0;
                this.c7 = 0;
            }
            this.W7 = 0;
            this.X7 = false;
            bb(u87Var);
            this.c8 = null;
        }
    }

    public final void ec(fb7 fb7Var) {
        ac(true, null, null, null, null, true, 0, null, false, 0L, fb7Var, true);
    }

    public final void ed() {
        x02 x02Var = this.y1;
        py pyVar = this.w;
        if (x02Var != null) {
            this.y1.setTranslationY((((-pyVar.d()) - this.U.getInputBubbleHeight()) - t7(f7c.c)) - pl.M(13.0f));
        }
        if (this.s1 != null) {
            this.s1.setTranslationY((-pyVar.d()) - pl.M(16.0f));
        }
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.extendActionMode(android.view.Menu):boolean");
    }

    @Override
    public final TLRPC.Chat f() {
        return this.e;
    }

    public final void f5() {
        TLRPC.Chat M0;
        long j = getArguments().getInt("search_from_user_id", 0);
        if (j != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                Ba("");
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                vb(null, X1);
                return;
            }
            return;
        }
        long j2 = getArguments().getInt("search_from_chat_id", 0);
        if (j2 != 0 && (M0 = getMessagesController().M0(Long.valueOf(j2))) != null) {
            Ba("");
            ImageView imageView2 = this.i3;
            if (imageView2 != null) {
                imageView2.callOnClick();
            }
            vb(M0, null);
        }
    }

    public final void f6() {
        if (this.m1 != null && this.Z1 == null && getParentActivity() != null) {
            this.Z1 = new k7((byte) 1, getParentActivity(), this);
            N7();
            TextView textView = new TextView(getParentActivity());
            this.Tc = textView;
            int i = wtb.Xe;
            uub.X(textView, i, getResourceProvider());
            this.Tc.setTextSize(1, 14.0f);
            this.Tc.setGravity(17);
            this.Tc.setPadding(pl.M(16.0f), pl.M(10.0f), pl.M(16.0f), pl.M(10.0f));
            this.Tc.setText(qf6.M0(2131744986, null));
            this.b1.addView(this.Tc, sye.o(-1, -2));
            this.b1.i(2, this.Tc);
            this.b1.h(this.Tc);
            this.b1.j(this.Tc, false, false);
            this.Z1.setClickable(true);
            this.b1.addView(this.Z1, sye.o(-1, 44));
            this.b1.i(2, this.Z1);
            this.b1.h(this.Z1);
            TextView textView2 = new TextView(getParentActivity());
            this.c2 = textView2;
            int i2 = wtb.q7;
            uub.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.c2;
            float M = pl.M(18.0f);
            int M2 = pl.M(4.0f);
            uub.R(textView3, wtb.W(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, uub.g(i2, 25), getResourceProvider());
            this.c2.setTag(Integer.valueOf(i2));
            this.c2.setTextSize(1, 14.0f);
            this.c2.setTypeface(pl.o());
            this.c2.setSingleLine(true);
            this.c2.setMaxLines(1);
            this.c2.setGravity(17);
            this.Z1.addView(this.c2, sye.e(-1, -1, 51));
            this.c2.setOnClickListener(new om1(this, (byte) 7));
            oa6 oa6Var = new oa6(getParentActivity(), this.Da);
            this.i2 = oa6Var;
            uub.X(oa6Var, i, getResourceProvider());
            this.i2.setTextSize(1, 13.3f);
            this.i2.setDisablePaddingsOffset(true);
            uub.G(this.i2, wtb.Zl, getResourceProvider());
            this.i2.setGravity(17);
            this.i2.setPadding(0, pl.M(9.0f), 0, pl.M(9.0f));
            this.b1.addView(this.i2, sye.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.b1.i(8, this.i2);
            this.b1.h(this.i2);
            TextView textView4 = new TextView(getParentActivity());
            this.a2 = textView4;
            int i3 = wtb.Ye;
            uub.X(textView4, i3, getResourceProvider());
            this.a2.setVisibility(8);
            this.a2.setTextSize(1, 14.0f);
            this.a2.setTypeface(pl.o());
            this.a2.setSingleLine(true);
            this.a2.setMaxLines(1);
            this.a2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
            this.a2.setGravity(17);
            TextView textView5 = this.a2;
            float M3 = pl.M(18.0f);
            int M4 = pl.M(4.0f);
            uub.R(textView5, wtb.W(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, uub.g(i3, 25), getResourceProvider());
            this.Z1.addView(this.a2, sye.e(-1, -1, 51));
            this.a2.setOnClickListener(new om1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.d2 = textView6;
            uub.X(textView6, i3, getResourceProvider());
            this.d2.setVisibility(8);
            this.d2.setTextSize(1, 14.0f);
            this.d2.setTypeface(pl.o());
            this.d2.setSingleLine(true);
            this.d2.setMaxLines(1);
            this.d2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
            this.d2.setGravity(17);
            this.d2.setText(qf6.M0(2131745796, null));
            uub.R(this.d2, wtb.f0(getThemedColor(i3) & 436207615, 3, -1), null, uub.g(i3, 25), getResourceProvider());
            this.b1.addView(this.d2, sye.o(-1, 48));
            this.b1.i(4, this.d2);
            this.b1.h(this.d2);
            this.d2.setOnClickListener(new om1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.j2 = imageView;
            imageView.setImageResource(2131231990);
            this.j2.setContentDescription(qf6.M0(2131751998, null));
            ImageView imageView2 = this.j2;
            int i4 = wtb.i6;
            uub.R(imageView2, wtb.N(getThemedColor(i4), 0, 0), null, uub.M(i4), getResourceProvider());
            uub.s(this.j2, wtb.Ue, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.j2.setScaleType(ImageView.ScaleType.CENTER);
            this.Z1.addView(this.j2, sye.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.j2.setOnClickListener(new om1(this, (byte) 10));
        }
    }

    public final int f7(int i) {
        return (int) dq1.g((((this.A0.getMeasuredHeight() - this.ab) - this.R9) - this.w.e()) - pl.M(53.0f), i, 2.0f, -pl.M(2.0f));
    }

    public final boolean f8() {
        if (this.m0 != null && k8()) {
            return true;
        }
        return false;
    }

    public final void f9(View view, boolean[] zArr, m8 m8Var, View view2) {
        int i;
        int i2;
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets != null) {
            i = rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom;
        } else {
            i = 0;
        }
        if (i > 0 && !zArr[0] && m8Var == this.i9 && m8Var.isShowing() && view2.isLaidOut()) {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            int height = (view2.getHeight() + iArr[1]) - (view.getHeight() - i);
            int i3 = pl.m;
            int i4 = this.l9;
            if (height > 0) {
                i2 = pl.M(8.0f) + height;
            } else {
                i2 = 0;
            }
            int max = Math.max(i3, i4 - i2);
            if (max != this.l9) {
                zArr[0] = true;
                int i5 = this.k9;
                this.l9 = max;
                m8Var.update(i5, max, -1, -1);
            }
        }
    }

    public final void fb(int r23, java.util.ArrayList r24, boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.fb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void fc(boolean z, TLRPC.WebPage webPage, boolean z2) {
        ac(z, null, null, null, webPage, true, 0, null, z2, 0L, null, true);
    }

    public final void fd(boolean z) {
        boolean z2;
        Object[] objArr;
        Object[] objArr2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Integer num;
        boolean z8;
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        float f5;
        float f6;
        int i2;
        float f7;
        float f8;
        float f9;
        int i3;
        Integer num2;
        Integer num3;
        Integer num4;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        if ((!j8() || this.x4) && this.a3 != null) {
            if (!this.g6) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (this.V4.size() > 1 && !this.X2) {
                objArr = 1;
            } else {
                objArr = null;
            }
            if (this.a3.getTag() != null) {
                objArr2 = 1;
            } else {
                objArr2 = null;
            }
            if (this.Z2.getTag() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.Y2.getTag() != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (objArr == null && !this.uc && !this.X2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (objArr != null && !this.uc && !this.X2) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.uc && !this.X2) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (objArr2 == objArr && z3 == z7 && z4 == z5) {
                z8 = false;
            } else {
                AnimatorSet animatorSet = this.b3;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.b3 = null;
                }
                if (z2) {
                    if (objArr != null) {
                        this.a3.setVisibility(0);
                    } else if (z5) {
                        this.Y2.setVisibility(0);
                    }
                    if (z7) {
                        this.Z2.setVisibility(0);
                        this.Z2.setAlpha(0.0f);
                        this.Z2.setScaleX(0.4f);
                        this.Z2.setScaleY(0.4f);
                    }
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.b3 = animatorSet2;
                    ImageView imageView = this.a3;
                    Property property = View.ALPHA;
                    if (z6) {
                        f10 = 1.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, property, f10);
                    ImageView imageView2 = this.a3;
                    Property property2 = View.SCALE_X;
                    if (z6) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.4f;
                    }
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property2, f11);
                    ImageView imageView3 = this.a3;
                    Property property3 = View.SCALE_Y;
                    if (z6) {
                        f12 = 1.0f;
                    } else {
                        f12 = 0.4f;
                    }
                    z8 = false;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView3, property3, f12);
                    ImageView imageView4 = this.Y2;
                    if (z5) {
                        f13 = 1.0f;
                    } else {
                        f13 = 0.0f;
                    }
                    num = 1;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(imageView4, property, f13);
                    ImageView imageView5 = this.Y2;
                    if (z5) {
                        f14 = 1.0f;
                    } else {
                        f14 = 0.4f;
                    }
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(imageView5, property2, f14);
                    ImageView imageView6 = this.Y2;
                    if (z5) {
                        f15 = 1.0f;
                    } else {
                        f15 = 0.4f;
                    }
                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(imageView6, property3, f15);
                    RadialProgressView radialProgressView = this.Z2;
                    if (!z7) {
                        f16 = 0.0f;
                    } else {
                        f16 = 1.0f;
                    }
                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(radialProgressView, property, f16);
                    RadialProgressView radialProgressView2 = this.Z2;
                    if (!z7) {
                        f17 = 0.4f;
                    } else {
                        f17 = 1.0f;
                    }
                    ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(radialProgressView2, property2, f17);
                    RadialProgressView radialProgressView3 = this.Z2;
                    if (!z7) {
                        f18 = 0.4f;
                    } else {
                        f18 = 1.0f;
                    }
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(radialProgressView3, property3, f18));
                    this.b3.setInterpolator(k63.h);
                    this.b3.setDuration(360L);
                    this.b3.addListener(new eq1(this, z5, z6, z7));
                    this.b3.start();
                } else {
                    num = 1;
                    z8 = false;
                    ImageView imageView7 = this.Y2;
                    if (z5) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    imageView7.setAlpha(f);
                    ImageView imageView8 = this.Y2;
                    if (z5) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.4f;
                    }
                    imageView8.setScaleX(f2);
                    ImageView imageView9 = this.Y2;
                    if (z5) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.4f;
                    }
                    imageView9.setScaleY(f3);
                    ImageView imageView10 = this.Y2;
                    if (z5) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    imageView10.setVisibility(i);
                    ImageView imageView11 = this.a3;
                    if (z6) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    imageView11.setAlpha(f4);
                    ImageView imageView12 = this.a3;
                    if (z6) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.4f;
                    }
                    imageView12.setScaleX(f5);
                    ImageView imageView13 = this.a3;
                    if (z6) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.4f;
                    }
                    imageView13.setScaleY(f6);
                    ImageView imageView14 = this.a3;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    imageView14.setVisibility(i2);
                    RadialProgressView radialProgressView4 = this.Z2;
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    radialProgressView4.setAlpha(f7);
                    RadialProgressView radialProgressView5 = this.Z2;
                    if (z7) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.4f;
                    }
                    radialProgressView5.setScaleX(f8);
                    RadialProgressView radialProgressView6 = this.Z2;
                    if (z7) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.4f;
                    }
                    radialProgressView6.setScaleY(f9);
                    RadialProgressView radialProgressView7 = this.Z2;
                    if (z7) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    radialProgressView7.setVisibility(i3);
                }
                ImageView imageView15 = this.Y2;
                if (z5) {
                    num2 = num;
                } else {
                    num2 = null;
                }
                imageView15.setTag(num2);
                ImageView imageView16 = this.a3;
                if (objArr != null) {
                    num3 = num;
                } else {
                    num3 = null;
                }
                imageView16.setTag(num3);
                RadialProgressView radialProgressView8 = this.Z2;
                if (z7) {
                    num4 = num;
                } else {
                    num4 = null;
                }
                radialProgressView8.setTag(num4);
            }
            if (this.O2 != null) {
                if (j8() && !this.x4) {
                    boolean z9 = z8;
                    this.O2.c(z9 ? 1 : 0, 1, z9);
                    return;
                }
                this.O2.c((this.V4.size() - 1) - Collections.binarySearch(this.V4, Integer.valueOf(this.Z4), Comparator$CC.reverseOrder()), this.V4.size(), z2);
            }
        }
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        m8 m8Var = this.i9;
        if (m8Var != null) {
            m8Var.e = false;
            M5(true);
        }
    }

    public final void g5() {
        u87 u87Var;
        if (!this.R4 && (u87Var = this.c8) != null) {
            if (this.M6.indexOf(u87Var) >= 0) {
                this.S4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.Q4 != null) {
        } else {
            jn1 jn1Var = new jn1(this, (byte) 12);
            this.Q4 = jn1Var;
            pl.e3(jn1Var);
        }
    }

    public final void g6() {
        int i;
        if (this.g2 == null && getParentActivity() != null) {
            if (this.M2 == null) {
                b6();
            }
            j7c j7cVar = new j7c(getParentActivity(), this, this.currentAccount, a(), I4(), getResourceProvider());
            this.g2 = j7cVar;
            j7cVar.S = new bq1(this, (byte) 2);
            j7cVar.setSideMenuBackgroundDrawable(this.L.c(j7cVar, h0e.o(this.Da), false));
            j7c j7cVar2 = this.g2;
            j7cVar2.setTopMenuBackgroundDrawable(this.L.c(j7cVar2, h0e.o(this.Da), false));
            this.g2.setCurrentTopic(c());
            this.g2.setOnNewTopicSelected(new bq1(this, (byte) 3));
            this.g2.setOnTopicSelected(new sm1(this, (byte) 3));
            this.g2.setOnDialogSelected(new sm1(this, (byte) 4));
            int indexOfChild = this.m1.indexOfChild(this.Z);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.m1.addView(this.g2, i, sye.f(-1.0f, -1, 51, 0, -pl.M(5.0f), 0, 0));
            this.g2.m();
            Dd();
            gs1 gs1Var = this.X1;
            if (gs1Var != null) {
                gs1Var.bringToFront();
            }
        }
    }

    public final int g7(u87 u87Var) {
        return f7(V6(u87Var, !TextUtils.isEmpty(this.i8))) - qb(u87Var);
    }

    public final boolean g8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.A0 != null && mka.c()) {
            Boolean bool = this.Xb;
            if (bool == null) {
                bool = Boolean.valueOf(hc6.e(360928));
                this.Xb = bool;
            }
            if (bool.booleanValue()) {
                int i = Integer.MAX_VALUE;
                int i2 = 0;
                for (int i3 = 0; i3 < this.A0.getChildCount(); i3++) {
                    i2 += this.A0.getChildAt(i3).getHeight();
                    int top = this.A0.getChildAt(i3).getTop();
                    if (top < i) {
                        i = top;
                    }
                }
                float f2 = i;
                if (f2 <= this.R9) {
                    X4(this.fragmentBeginToShow);
                }
                boolean[] zArr = this.U6;
                boolean z3 = zArr[0];
                ArrayList arrayList = this.M6;
                if ((!z3 || ((this.d7 != 0 && !zArr[1]) || arrayList.isEmpty())) && this.Y6 && f2 > this.R9 && (!arrayList.isEmpty() ? i2 != 0 : this.Wb)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || !this.inTransitionAnimation || (frameLayout = this.f1) == null || frameLayout.getVisibility() != 0 || this.f1.getChildCount() <= 0) {
                    if (!z && this.f7 == 0) {
                        X4(this.fragmentBeginToShow);
                    }
                    if (mka.o() != 0 && !this.qa && this.fragmentBeginToShow) {
                        if (z && this.f7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable l = this.Da.l();
                        qu1 qu1Var = this.m1;
                        if (qu1Var != null) {
                            l = qu1Var.getBackgroundImage();
                        }
                        if (l instanceof nl7) {
                            nl7 nl7Var = (nl7) l;
                            if (nl7Var.F != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    nl7Var.d();
                                    if (nl7Var.F) {
                                        nl7Var.f = 1.0f - ((nl7Var.f - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        nl7Var.d = true;
                                    }
                                }
                                nl7Var.F = z2;
                                nl7Var.a();
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                nl7Var.E = f3;
                                nl7Var.z();
                            } else if (z2) {
                                nl7Var.z();
                            }
                        }
                    }
                    if (z || (this.f7 != 0 && System.currentTimeMillis() - this.f7 <= 200)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void g9(long j) {
        getMediaDataController().J0(j, j, true, this.classGuid, null);
    }

    public final void gb() {
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.classGuid = ConnectionsManager.generateClassGuid();
        this.M7 = 0;
        this.C7 = false;
        this.D7 = true;
        this.z6.clear();
    }

    public final void gc(boolean z) {
        if (this.m3 != null && !a8()) {
            if (this.m3.getTag() == null) {
                AnimatorSet animatorSet = this.v3;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.m3.setTag(1);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.v3 = animatorSet2;
                animatorSet2.setDuration(150L);
                this.v3.playTogether(ObjectAnimator.ofFloat(this.m3, View.ALPHA, 1.0f));
                this.v3.addListener(new br1(this, (byte) 4));
                this.v3.start();
            }
            if (!z) {
                P7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void gd(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.gd(int, boolean):void");
    }

    @Override
    public final no5 getBackButtonState() {
        return no5.a;
    }

    @Override
    public final mv3 getEdgeToEdgeSupportMode() {
        return mv3.c;
    }

    @Override
    public final me2 getGroupCall() {
        me2 me2Var;
        if (this.g4 == 0 && (me2Var = this.p8) != null && (me2Var.b instanceof TLRPC.TL_groupCall)) {
            return me2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.g4 == 2) {
            ArrayList arrayList = this.M6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pl.M(80.0f) + V6((u87) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public stb getResourceProvider() {
        return this.Da;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ura uraVar;
        ura uraVar2;
        View view;
        s44 s44Var;
        s44 s44Var2;
        s44 s44Var3;
        s44 s44Var4;
        s44 s44Var5;
        s44 s44Var6;
        s44 s44Var7;
        s44 s44Var8;
        s44 s44Var9;
        s44 s44Var10;
        s44 s44Var11;
        s44 s44Var12;
        View view2;
        if (this.w7) {
            return null;
        }
        int i = 0;
        if (this.za) {
            this.za = false;
            return null;
        }
        s10 s10Var = new s10(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ee));
        arrayList.add(new wub(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Fe));
        arrayList.add(new wub(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ge));
        arrayList.add(new wub(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.He));
        b8();
        arrayList.add(new wub(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, wtb.G8));
        arrayList.add(new wub(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, wtb.E8));
        arrayList.add(new wub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, wtb.F8));
        sr1 sr1Var = this.p1;
        if (sr1Var != null) {
            uraVar = sr1Var.getTitleTextView();
        } else {
            uraVar = null;
        }
        arrayList.add(new wub(uraVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.A8));
        sr1 sr1Var2 = this.p1;
        if (sr1Var2 != null) {
            uraVar2 = sr1Var2.getTitleTextView();
        } else {
            uraVar2 = null;
        }
        int i2 = wtb.B8;
        arrayList.add(new wub(uraVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        sr1 sr1Var3 = this.p1;
        if (sr1Var3 != null) {
            view = sr1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new wub(i2, view));
        arrayList.add(new wub(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.C8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = wtb.D8;
        arrayList.add(new wub(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.x8));
        t77 t77Var = (t77) getThemedDrawable("drawableMsgIn");
        t77 t77Var2 = (t77) getThemedDrawable("drawableMsgInMedia");
        t77 t77Var3 = (t77) getThemedDrawable("drawableMsgInSelected");
        t77 t77Var4 = (t77) getThemedDrawable("drawableMsgInMediaSelected");
        t77 t77Var5 = (t77) getThemedDrawable("drawableMsgOut");
        t77 t77Var6 = (t77) getThemedDrawable("drawableMsgOutMedia");
        t77 t77Var7 = (t77) getThemedDrawable("drawableMsgOutSelected");
        t77 t77Var8 = (t77) getThemedDrawable("drawableMsgOutMediaSelected");
        if (t77Var != null) {
            Drawable[] drawableArr = t77Var.A;
            int i4 = wtb.ta;
            arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, drawableArr, (vub) null, i4));
            arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, t77Var2.A, (vub) null, i4));
            Drawable[] drawableArr2 = t77Var5.A;
            int i5 = wtb.tb;
            arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, drawableArr2, (vub) null, i5));
            arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, t77Var6.A, (vub) null, i5));
        }
        if (!this.Da.p(false)) {
            arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, new Drawable[]{t77Var5, t77Var6}, (vub) null, wtb.ub));
            arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, new Drawable[]{t77Var5, t77Var6}, (vub) null, wtb.vb));
            arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, new Drawable[]{t77Var5, t77Var6}, (vub) null, wtb.wb));
        }
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, new Drawable[]{t77Var7, t77Var8}, (vub) null, wtb.Sc));
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.hd));
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.id));
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nd));
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Tb));
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Vd));
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Zb));
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Wd));
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.ac));
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.bc));
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.nc));
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.pc));
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.oc));
        arrayList.add(new wub(this.A0, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.gf));
        this.Da.getClass();
        rs1 rs1Var = this.g3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = wtb.Je;
        arrayList.add(new wub(rs1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (vub) null, i6));
        arrayList.add(new wub(this.T, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (vub) null, i6));
        arrayList.add(new wub(this.a0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (vub) null, wtb.Ol));
        arrayList.add(new wub(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Qe));
        arrayList.add(new wub(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Re));
        arrayList.add(new wub(this.a0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (vub) null, wtb.bg));
        arrayList.add(new wub(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.eg));
        os1 os1Var = this.a0;
        int i7 = wtb.dg;
        arrayList.add(new wub(os1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
        arrayList.add(new wub(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
        arrayList.add(new wub(this.a0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (vub) null, wtb.fg));
        arrayList.add(new wub(this.a0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (vub) null, wtb.Uf));
        arrayList.add(new wub(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, s10Var, wtb.Xf));
        os1 os1Var2 = this.a0;
        if (os1Var2 != null) {
            s44Var = os1Var2.getEmojiView();
        } else {
            s44Var = null;
        }
        arrayList.add(new wub(s44Var, 0, new Class[]{s44.class}, (String[]) null, (Drawable[]) null, s10Var, wtb.Cf));
        os1 os1Var3 = this.a0;
        if (os1Var3 != null) {
            s44Var2 = os1Var3.getEmojiView();
        } else {
            s44Var2 = null;
        }
        arrayList.add(new wub(s44Var2, 0, new Class[]{s44.class}, (String[]) null, (Drawable[]) null, s10Var, wtb.Df));
        os1 os1Var4 = this.a0;
        if (os1Var4 != null) {
            s44Var3 = os1Var4.getEmojiView();
        } else {
            s44Var3 = null;
        }
        arrayList.add(new wub(s44Var3, 0, new Class[]{s44.class}, (String[]) null, (Drawable[]) null, s10Var, wtb.Ef));
        os1 os1Var5 = this.a0;
        if (os1Var5 != null) {
            s44Var4 = os1Var5.getEmojiView();
        } else {
            s44Var4 = null;
        }
        arrayList.add(new wub(s44Var4, 0, new Class[]{s44.class}, (String[]) null, (Drawable[]) null, s10Var, wtb.Gf));
        os1 os1Var6 = this.a0;
        if (os1Var6 != null) {
            s44Var5 = os1Var6.getEmojiView();
        } else {
            s44Var5 = null;
        }
        arrayList.add(new wub(s44Var5, 0, new Class[]{s44.class}, (String[]) null, (Drawable[]) null, s10Var, wtb.Hf));
        os1 os1Var7 = this.a0;
        if (os1Var7 != null) {
            s44Var6 = os1Var7.getEmojiView();
        } else {
            s44Var6 = null;
        }
        arrayList.add(new wub(s44Var6, 0, new Class[]{s44.class}, (String[]) null, (Drawable[]) null, s10Var, wtb.Jf));
        os1 os1Var8 = this.a0;
        if (os1Var8 != null) {
            s44Var7 = os1Var8.getEmojiView();
        } else {
            s44Var7 = null;
        }
        arrayList.add(new wub(s44Var7, 0, new Class[]{s44.class}, (String[]) null, (Drawable[]) null, s10Var, wtb.Kf));
        os1 os1Var9 = this.a0;
        if (os1Var9 != null) {
            s44Var8 = os1Var9.getEmojiView();
        } else {
            s44Var8 = null;
        }
        arrayList.add(new wub(s44Var8, 0, new Class[]{s44.class}, (String[]) null, (Drawable[]) null, s10Var, wtb.Of));
        os1 os1Var10 = this.a0;
        if (os1Var10 != null) {
            s44Var9 = os1Var10.getEmojiView();
        } else {
            s44Var9 = null;
        }
        arrayList.add(new wub(s44Var9, 0, new Class[]{s44.class}, (String[]) null, (Drawable[]) null, s10Var, wtb.Ff));
        os1 os1Var11 = this.a0;
        if (os1Var11 != null) {
            s44Var10 = os1Var11.getEmojiView();
        } else {
            s44Var10 = null;
        }
        arrayList.add(new wub(s44Var10, 0, new Class[]{s44.class}, (String[]) null, (Drawable[]) null, s10Var, wtb.Bf));
        os1 os1Var12 = this.a0;
        if (os1Var12 != null) {
            s44Var11 = os1Var12.getEmojiView();
        } else {
            s44Var11 = null;
        }
        arrayList.add(new wub(s44Var11, 0, new Class[]{s44.class}, (String[]) null, (Drawable[]) null, s10Var, wtb.Mf));
        os1 os1Var13 = this.a0;
        if (os1Var13 != null) {
            s44Var12 = os1Var13.getEmojiView();
        } else {
            s44Var12 = null;
        }
        arrayList.add(new wub(s44Var12, 0, new Class[]{s44.class}, (String[]) null, (Drawable[]) null, s10Var, wtb.If));
        os1 os1Var14 = this.a0;
        if (os1Var14 != null) {
            nbc trendingStickersAlert = os1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.P());
            }
            arrayList.add(new wub((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.a0.getStickersArrowDrawable()}, (vub) null, wtb.Nl));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.N3;
            } else {
                view2 = this.O3;
            }
            arrayList.add(new wub(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.wj));
        }
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Pf));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Qf));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Rf));
        arrayList.add(new wub(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (vub) null, wtb.v7));
        arrayList.add(new wub(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (vub) null, wtb.u7));
        arrayList.add(new wub(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (vub) null, wtb.A7));
        arrayList.add(new wub(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (vub) null, wtb.y7));
        arrayList.add(new wub(this.O2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, wtb.d6));
        NumberTextView numberTextView = this.U2;
        int i9 = wtb.We;
        arrayList.add(new wub(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i9));
        ImageView imageView = this.h3;
        int i10 = wtb.z8;
        arrayList.add(new wub(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i10));
        arrayList.add(new wub(this.i3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i10));
        arrayList.add(new wub(this.n1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Zc));
        arrayList.add(new wub(this.A0, 131072, new Class[]{sg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (vub) null, wtb.xf));
        z81 z81Var = this.S;
        int i11 = wtb.cd;
        arrayList.add(new wub(z81Var, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i11));
        arrayList.add(new wub(this.q2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i11));
        arrayList.add(new wub(this.n1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i11));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.K6));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.k6));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Mc));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.lg));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.mg));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Kh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Lh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Mh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Oh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ph));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Qh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Rh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Sh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Th));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Uh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Vh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Wh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Zh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.ai));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.bi));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Xh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Yh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.a7));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Jc));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.tk));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.vk));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.uk));
        int i12 = wtb.wk;
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i12));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i12));
        r02 r02Var = this.Ea;
        if (r02Var != null) {
            arrayList.add(new wub(r02Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i9));
            arrayList.add(new wub(r02Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ue));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wub) obj).n = this.Da;
        }
        return arrayList;
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable = this.Da.getDrawable(str);
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    @Override
    public final Paint getThemedPaint(String str) {
        Paint e = this.Da.e(str);
        if (e != null) {
            return e;
        }
        return wtb.T0(str);
    }

    public final void h5(boolean z) {
        if (this.F5 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i < arrayList.size()) {
                    u87 u87Var = (u87) arrayList.get(i);
                    if (u87Var != null && u87Var.f1() == this.F5.f1() && u87.B0(u87Var.k) == u87.B0(this.F5.k)) {
                        this.F5 = u87Var;
                        rv1 rv1Var = this.D5;
                        if (rv1Var != null) {
                            rv1Var.a(u87Var);
                        }
                        if (z) {
                            y87 y87Var = this.x5;
                            if (y87Var != null) {
                                u87 u87Var2 = this.F5;
                                p87 p87Var = this.B5;
                                if (p87Var == null) {
                                    p87Var = T6(u87Var2.d1());
                                }
                                y87Var.f(u87Var2, p87Var, this.l6, this.D5);
                            }
                            D6();
                            return;
                        }
                        return;
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void h6() {
        if (this.e2 == null && getParentActivity() != null) {
            f6();
            if (this.b1 != null) {
                bt1 bt1Var = new bt1(this, getParentActivity(), this, this.Da);
                this.e2 = bt1Var;
                this.b1.addView(bt1Var, sye.r(-1, 36, 83));
                this.b1.i(12, this.e2);
                this.b1.h(this.e2);
            }
        }
    }

    public final int h7(View view) {
        ve4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom()) + "} chatHeight=" + this.A0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.A0.getPaddingBottom());
        return (this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom();
    }

    public final boolean h8() {
        if (this.f != null && this.h == null && this.g4 == 0 && getMessagesController().r2(this.f.id)) {
            return true;
        }
        return false;
    }

    public final void h9() {
        if (this.o5) {
            this.o5 = false;
            MediaController z = MediaController.z();
            if (z.I() && !z.J() && z.h1 == this.classGuid) {
                z.H0(false);
            }
        }
    }

    public final void ha() {
        U4(5, this.e1, true);
        U4(1, this.a0, false);
        U4(4, this.g3, true);
        U4(3, this.d1, false);
        U4(2, this.T, false);
        float f = this.wd.e;
        prf prfVar = this.Bd;
        float z = x07.z(1.0f, f, 1.0f - ((float[]) prfVar.b)[5], 1.0f);
        dw1 dw1Var = this.e1;
        if (dw1Var != null) {
            dw1Var.setTotalVisibilityFactor(z);
        }
        os1 os1Var = this.a0;
        if (os1Var != null) {
            os1Var.setTranslationY(pl.M(54.0f) * z);
        }
        rs1 rs1Var = this.g3;
        if (rs1Var != null) {
            rs1Var.setTranslationY(pl.M(54.0f) * z);
        }
        ss1 ss1Var = this.d1;
        if (ss1Var != null) {
            ss1Var.setTranslationY(pl.M(54.0f) * z);
        }
        rs1 rs1Var2 = this.T;
        if (rs1Var2 != null) {
            rs1Var2.setTranslationY(pl.M(54.0f) * z);
        }
        pb2 pb2Var = this.U;
        if (pb2Var != null) {
            pb2Var.setInputBubbleAlpha((int) ((1.0f - z) * 255.0f));
            this.U.setInputBubbleTranslationY(pl.M(54.0f) * z);
        }
        Rc();
        ss1 ss1Var2 = this.d1;
        dn0 dn0Var = this.ud;
        if (ss1Var2 != null) {
            ss1Var2.setTotalVisibilityFactor((1.0f - dn0Var.e) * ((float[]) prfVar.b)[3]);
        }
        re2 re2Var = this.oa;
        if (re2Var != null) {
            float f2 = dn0Var.e;
            if (re2Var.T != f2) {
                re2Var.T = f2;
                this.fragmentView.invalidate();
            }
        }
        C5();
    }

    public final void hb() {
        this.rc = null;
        this.pc = 0;
        this.qc = -1;
        this.sc = null;
        this.tc = null;
        this.y1.d(false);
    }

    public final void hc(boolean z) {
        if (this.n3 != null && !a8()) {
            if (this.n3.getTag() == null) {
                ValueAnimator valueAnimator = this.w3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.n3.setTag(1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x3, 1.0f);
                this.w3 = ofFloat;
                ofFloat.setDuration(150L);
                this.w3.addUpdateListener(new tm1(this, (byte) 3));
                this.w3.addListener(new br1(this, (byte) 6));
                this.w3.start();
            }
            if (!z) {
                P7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void hd() {
        u87 u87Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.x4 && !this.X4.isEmpty() && this.V4.size() == 1 && ((Integer) this.V4.get(0)).intValue() == c() + 1) {
            u87Var = (u87) this.X4.get(this.V4.get(0));
        } else {
            u87Var = null;
        }
        this.n4 = u87Var;
        if (this.x4 && u87Var != null && (message = u87Var.k) != null && (tL_forumTopic = this.r4) != null && !u87.w5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.n4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (oe2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!oe2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
                    return;
                }
            }
            this.n4 = null;
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        u87 u87Var = this.m4;
        if (u87Var != null && u87Var.N1() == 0 && oe2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    @Override
    public TLRPC.User i() {
        return this.f;
    }

    public final void i5() {
        ss1 ss1Var;
        rs1 rs1Var;
        rs1 rs1Var2;
        os1 os1Var = this.a0;
        if (os1Var != null && os1Var.o4) {
            MediaController.z().O = false;
            return;
        }
        TLRPC.Chat chat = this.e;
        if (chat != null && !oe2.v(chat)) {
            MediaController.z().O = false;
        } else if (!a.x && (((ss1Var = this.d1) == null || ss1Var.getVisibility() != 0) && (((rs1Var = this.T) == null || rs1Var.getVisibility() != 0) && ((rs1Var2 = this.g3) == null || rs1Var2.getVisibility() != 0)))) {
            MediaController.z().O = true;
        } else {
            MediaController.z().O = false;
        }
    }

    public final void i6() {
        if (this.N3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Da);
            this.N3 = undoView;
            undoView.setAdditionalTranslationY(pl.M(51.0f));
            this.m1.addView(this.N3, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final tv1 i7() {
        tv1 tv1Var = this.nd;
        if (tv1Var == null) {
            tv1 tv1Var2 = new tv1(this);
            this.nd = tv1Var2;
            return tv1Var2;
        }
        return tv1Var;
    }

    public final boolean i8() {
        if (getUserConfig().e() == a() && !getMessagesController().F1().b && getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void i9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        if (tL_error == null) {
            iw6.d0(this.currentAccount).H0(false, true, null);
            la(user.id, this.D8, false);
        }
    }

    public final void ia(boolean z, boolean z2) {
        if (this.S3) {
            pl.f3(new mz(this, (byte) 18), 200L);
            if (z2) {
                this.S3 = false;
            }
        }
        if (z && !this.ob) {
            pl.X2(getParentActivity(), this.classGuid);
        }
    }

    public final void ib(defpackage.md2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.ib(md2):void");
    }

    public final boolean ic() {
        os1 os1Var = this.a0;
        if (os1Var != null && os1Var.getVisibility() == 0) {
            SharedPreferences e1 = ah7.e1();
            if (!e1.getBoolean("gifhint", false)) {
                e1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.t2 == null) {
                    if (!this.t5) {
                        os1 os1Var2 = this.a0;
                        if (os1Var2 != null) {
                            os1Var2.a0();
                            iw6.d0(os1Var2.R).Y0(true, true, false, 0);
                            pz1 pz1Var = os1Var2.V0;
                            pz1Var.L(false, false);
                            pz1Var.Q(false, false);
                            pz1Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        qu1 qu1Var = this.m1;
                        int indexOfChild = qu1Var.indexOfChild(this.U);
                        if (indexOfChild != -1) {
                            os1 os1Var3 = this.a0;
                            os1Var3.a0();
                            iw6.d0(os1Var3.R).Y0(true, true, false, 0);
                            pz1 pz1Var2 = os1Var3.V0;
                            pz1Var2.L(false, false);
                            pz1Var2.Q(false, false);
                            pz1Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.L2 = view;
                            view.setBackgroundResource(2131232694);
                            int i = indexOfChild + 1;
                            qu1Var.addView(this.L2, i, sye.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            gk5 x4 = x4(310.0f, 3, i, false);
                            this.t2 = x4;
                            x4.d = 2300L;
                            x4.u(qf6.M0(2131743905, null));
                            this.L2.setAlpha(0.0f);
                            this.L2.animate().alpha(1.0f).setDuration(300L).start();
                            View emojiButton = this.a0.getEmojiButton();
                            if (emojiButton != null) {
                                this.t2.y(emojiButton, true);
                            }
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void id(boolean z) {
        boolean z2;
        int i;
        if (getParentActivity() == null) {
            return;
        }
        if (this.B1 > 0 && ((i = this.g4) == 0 || i == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.y1.e(4, z2, z);
        this.y1.c(4, this.B1, z);
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int w0;
        if (b8()) {
            stb resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                w0 = resourceProvider.g(wtb.w8);
            } else {
                w0 = wtb.w0(null, wtb.w8, true);
            }
            if (mo2.h(w0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = wtb.I.o();
        } else {
            z = this.wc;
        }
        return !z;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        l6c l6cVar;
        mt1 mt1Var;
        t69 t69Var;
        if ((this.g4 == 5 && (this.M6.isEmpty() || this.s4 == 0)) || (((l6cVar = this.n0) != null && (l6cVar.y > 0.0f || l6cVar.c0)) || this.A9 || this.yd.f || !this.M9 || (((mt1Var = this.eb) != null && mt1Var.s) || ((t69Var = this.wa) != null && t69Var.a())))) {
            return false;
        }
        return true;
    }

    public final boolean j5(boolean z, boolean z2) {
        os1 os1Var = this.a0;
        if (os1Var == null || !os1Var.V0()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
            boolean z3 = this.a0.d1;
            qd qdVar = alertDialog$Builder.a;
            if (z3) {
                qdVar.S = qf6.M0(2131751352, null);
                qdVar.U = qf6.M0(2131751353, null);
            } else {
                qdVar.S = qf6.M0(2131751349, null);
                qdVar.U = qf6.M0(2131751350, null);
            }
            alertDialog$Builder.j(qf6.M0(2131751351, null), new s51((byte) 2, this, z2));
            alertDialog$Builder.g(qf6.M0(2131751728, null), null);
            showDialog(qdVar);
            return true;
        }
        return true;
    }

    public final ArrayList j6(u87 u87Var, boolean z) {
        ArrayList t = en4.t(u87Var);
        int f1 = u87Var.f1();
        u87Var.A0();
        if (f1 != 0) {
            ArrayList arrayList = this.M6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                u87 u87Var2 = (u87) arrayList.get(size);
                if ((u87.B0(u87Var2.k) != this.d7 || u87.B0(u87Var.k) == this.d7) && (((this.h == null && u87Var2.f1() > f1) || (this.h != null && u87Var2.f1() < f1)) && ((u87.R4(u87Var2.k) || u87Var2.h4()) && !u87Var2.S4() && !u87Var2.g4() && (!z || (u87Var2.k.media_unread && !u87Var2.O3()))))) {
                    t.add(u87Var2);
                }
            }
        }
        return t;
    }

    public final long j7() {
        u87 u87Var;
        TLRPC.Message message;
        u87 u87Var2;
        TLRPC.Message message2;
        if (!oe2.p0(this.e) || !oe2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.s4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (u87Var2 = this.H5) != null && (message2 = u87Var2.k) != null) {
            return vh3.n(message2.saved_peer_id);
        }
        if (i == 0 && (u87Var = this.F5) != null && (message = u87Var.k) != null) {
            return vh3.n(message.saved_peer_id);
        }
        return j;
    }

    public final boolean j8() {
        if (this.m4 != null) {
            return true;
        }
        return false;
    }

    public final void j9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ah7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new op1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void ja() {
        this.R4 = true;
        ru1 ru1Var = this.w9;
        pl.r(ru1Var.f0);
        ru1Var.z = false;
        jn1 jn1Var = new jn1(this, (byte) 29);
        int i = this.W7;
        if (i != 0) {
            tb(i, 0, false, this.V7 ? 1 : 0, true, 0, null, null, jn1Var);
            return;
        }
        int i2 = this.U7;
        if (i2 > 0) {
            tb(i2, 0, true, this.V7 ? 1 : 0, true, 0, null, null, jn1Var);
            return;
        }
        sb(!this.Rb, jn1Var);
        this.Rb = false;
        if (!this.V4.isEmpty()) {
            this.c5 = true;
            this.b5 = ((Integer) this.V4.get(0)).intValue();
        }
    }

    public final void jb() {
        nl7 j;
        aw1 aw1Var = this.Da;
        if (aw1Var != null) {
            Drawable l = aw1Var.l();
            if (this.fragmentView != null) {
                l = this.m1.getBackgroundImage();
            }
            if (l instanceof v92) {
                l = ((v92) l).c(true);
            }
            if (l instanceof nl7) {
                ((nl7) l).x(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof t77) && (j = ((t77) themedDrawable).j()) != null) {
                j.x(false);
            }
        }
    }

    public final void jc() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                pl.f3(new mz(this, (byte) 6), 1000L);
            }
        }
    }

    public final void jd(boolean z) {
        boolean z2;
        int i;
        if (getParentActivity() == null) {
            return;
        }
        if (this.A1 > 0 && ((i = this.g4) == 0 || i == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.y1.e(3, z2, z);
        this.y1.c(3, this.A1, z);
    }

    @Override
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
        tb(i, i2, z, i3, z2, i4, null, null, null);
    }

    public final void k5() {
        if (!this.Lc) {
            this.Lc = true;
            if (!this.Mc && this.g4 == 0 && !getMessagesController().F1().b && getMessagesController().F1().c() > 2) {
                if (this.K1 != null && ah7.e1().getInt("savedhint", 0) < 1) {
                    this.K1.w();
                    this.Mc = true;
                    ah7.e1().edit().putInt("savedhint", ah7.e1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", ah7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.L1 != null && ah7.e1().getInt("savedsearchhint", 0) < 1) {
                    this.L1.w();
                    this.Mc = true;
                    ah7.e1().edit().putInt("savedsearchhint", ah7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else {
                    l5();
                }
            }
        }
    }

    public final void k6(int i, int i2, boolean z) {
        this.D0.N.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.M6;
            if (i3 >= arrayList.size()) {
                break;
            }
            u87 u87Var = (u87) arrayList.get(i3);
            int i4 = u87Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.D0.N.add(u87Var);
            }
            i3++;
        }
        xr1 xr1Var = this.A0;
        if (xr1Var != null) {
            xr1Var.setEmptyView(null);
        }
        if (this.D0.N.isEmpty()) {
            rc(true);
        }
        lu1 lu1Var = this.D0;
        lu1Var.M = true;
        lu1Var.J(true);
        i6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 81, new pp1(this, i, i2, z), new no1(this, (byte) 19));
    }

    public final int k7() {
        return this.m1.getBackgroundSizeY();
    }

    public final boolean k8() {
        if (c8()) {
            return getMessagesController().F1().e();
        }
        j7c j7cVar = this.g2;
        if (j7cVar == null || !j7cVar.a.f) {
            return false;
        }
        if (!oe2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!mhc.w(user) || !user.bot_forum_sidebar) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void k9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        if (tL_error == null) {
            tL_attachMenuBot.side_menu_disclaimer_needed = false;
            tL_attachMenuBot.inactive = false;
            iw6.d0(this.currentAccount).H0(false, true, null);
            la(user.id, this.D8, false);
        }
    }

    public final void kb() {
        boolean z;
        u87 u87Var;
        CharSequence charSequence;
        boolean z2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j;
        ss1 ss1Var;
        os1 os1Var = this.a0;
        if (os1Var != null && os1Var.s2) {
            return;
        }
        TLRPC.SuggestedPost suggestedPost = null;
        if (!this.m5 && os1Var != null && (ss1Var = this.d1) != null && ss1Var.getVisibility() != 0) {
            u87Var = this.F5;
            charSequence = pl.o1(this.a0.getDraftMessage());
            z = this.a0.N3;
        } else {
            z = true;
            u87Var = null;
            charSequence = null;
        }
        if (this.E5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        iw6 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && pl.X0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Y = mediaDataController.Y(charSequenceArr, z2, false);
        long N5 = N5(u87Var);
        TLRPC.DraftMessage T = getMediaDataController().T(this.l6, N5);
        if (T != null) {
            richMessage = T.rich_message;
        } else {
            richMessage = null;
        }
        iw6 mediaDataController2 = getMediaDataController();
        long j2 = this.l6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (u87Var != null && !u87Var.p && u87Var.j1 == null && !this.E5) {
            message = u87Var.k;
        } else {
            message = null;
        }
        rv1 rv1Var = this.D5;
        fb7 fb7Var = this.y5;
        if (fb7Var != null) {
            suggestedPost = fb7Var.c();
        }
        TLRPC.SuggestedPost suggestedPost2 = suggestedPost;
        os1 os1Var2 = this.a0;
        if (os1Var2 != null) {
            j = os1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.U1(j2, N5, charSequence2, Y, message, rv1Var, suggestedPost2, j, !z, false, richMessage);
    }

    public final void kc(u87 u87Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        u31 G = c41.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new km1(this, i);
        G.k(true);
        this.V3 = u87Var;
        this.W3 = i;
    }

    public final void kd(boolean z) {
        String M0;
        if (this.g4 != 3 && !mhc.w(this.f)) {
            sr1 sr1Var = this.p1;
            if (sr1Var != null && this.s4 != 0) {
                if (this.x4) {
                    Bd();
                } else {
                    boolean z2 = this.v4;
                    u87 u87Var = this.m4;
                    if (z2) {
                        if (u87Var != null && u87Var.y2()) {
                            this.p1.setTitle(qf6.G(this.m4.N1(), "Comments", new Object[0]));
                        } else {
                            this.p1.setTitle(qf6.M0(2131751953, null));
                        }
                    } else if (u87Var != null) {
                        sr1Var.setTitle(qf6.G(u87Var.N1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.q4 != null) {
                if (this.m4.N1() == 0) {
                    if (this.v4) {
                        M0 = qf6.M0(2131747944, null);
                    } else {
                        M0 = qf6.M0(2131747886, null);
                    }
                } else {
                    M0 = qf6.M0(2131751332, null);
                }
                u87 u87Var2 = this.q4;
                u87Var2.k.message = M0;
                u87Var2.v = M0;
                if (z) {
                    this.D0.M(u87Var2, true, false);
                }
            }
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean z3;
        String str2;
        F6(str, null);
        if (r5()) {
            if (!arrayList3.isEmpty() && !TextUtils.isEmpty(str)) {
                bda b = bda.b(str, this.l6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = X6();
                z3 = z2;
                b.L = z3;
                b.Q = j2;
                b.R = j7();
                b.T = this.y5;
                dda.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.l6, false, false, true, 0, 0, null, -1, j2, j7(), this.y5);
            k5 accountInstance = getAccountInstance();
            dda.U(i, this.l6, j, j2, j7(), accountInstance, this.D5, null, this.F5, this.m4, this.H5, this.y5, null, X6(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            E4();
        }
    }

    public final void l5() {
        md2 md2Var;
        gk5 gk5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        gk5 gk5Var2 = this.M1;
        if (gk5Var2 != null && !gk5Var2.W && !this.Oc && this.Lc && !this.yd.f && System.currentTimeMillis() - this.Nc > 1800 && ah7.e1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof md2) {
                        md2Var = (md2) childAt;
                        ha9 ha9Var = md2Var.O;
                        u87 primaryMessageObject = md2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !ha9Var.s.isEmpty()) {
                            md2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + ha9Var.c;
                            if (f >= pl.M(240.0f) && f <= (pl.q.y - pl.M(25.0f)) - pl.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    md2Var = null;
                    break;
                }
            }
            if (md2Var != null) {
                ha9 ha9Var2 = md2Var.O;
                this.Oc = true;
                md2Var.getLocationInWindow(iArr);
                this.M1.setTranslationY(((iArr[1] - gk5Var.getTop()) - pl.M(120.0f)) + ha9Var2.c);
                this.M1.p(0.0f, (((ea9) ha9Var2.s.get(0)).z / 2.0f) + (-pl.M(16.0f)) + iArr[0] + ha9Var2.b);
                this.M1.w();
                ah7.e1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            pl.r(new mz(this, (byte) 17));
            pl.f3(new mz(this, (byte) 17), 2000L);
        }
    }

    public final void l6(md2 md2Var, u87 u87Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        md2 md2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        u87 u87Var2 = u87Var;
        final sv0 sv0Var = new sv0(this, u87Var2, characterStyle, (byte) 26);
        dy5 L = dy5.L(this, md2Var);
        wz9 wz9Var = new wz9(getParentActivity(), this.Da);
        L.p = new fn1(wz9Var, (byte) 0);
        if (!str.startsWith("video?") && !l11.g(Uri.parse(str), false, null)) {
            z = true;
        } else {
            z = false;
        }
        boolean T2 = getMessagesController().T2(str);
        if (T2 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!str.startsWith("#") && !str.startsWith("$")) {
            z3 = false;
        } else {
            z3 = true;
        }
        boolean startsWith = str.startsWith("mailto:");
        if (startsWith) {
            str2 = "mailto:";
            z4 = z;
            i = 2131232273;
            z5 = z3;
            characterStyle2 = characterStyle;
            z6 = z2;
            md2Var2 = md2Var;
        } else {
            if (z2 && !z3) {
                i3 = 2131231932;
            } else {
                i3 = 2131232273;
            }
            if (z2 && !z3) {
                i4 = 2131747505;
            } else {
                i4 = 2131747531;
            }
            String M0 = qf6.M0(i4, null);
            z4 = z;
            i = 2131232273;
            str2 = "mailto:";
            be7 be7Var = new be7(this, str, characterStyle, u87Var2, md2Var, z2, z3, sv0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            u87Var2 = u87Var2;
            z6 = z2;
            md2Var2 = md2Var;
            L.b(i3, M0, be7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, qf6.M0(2131747507, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    sv0 sv0Var2 = sv0Var;
                    cw1 cw1Var = this;
                    switch (b) {
                        case 0:
                            cw1Var.S8(sv0Var2, str3);
                            return;
                        default:
                            cw1Var.T8(sv0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !T2) {
            L.b(2131231932, qf6.M0(2131747505, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    sv0 sv0Var2 = sv0Var;
                    cw1 cw1Var = this;
                    switch (b) {
                        case 0:
                            cw1Var.S8(sv0Var2, str3);
                            return;
                        default:
                            cw1Var.T8(sv0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia n1 = u87.n1(u87Var2);
        if ((n1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = n1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            L.b(2131231841, qf6.M0(2131747504, null), new hn1(this, u87Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751720;
        } else if (startsWith) {
            i2 = 2131751718;
        } else {
            i2 = 2131751719;
        }
        L.b(2131232111, qf6.M0(i2, null), new tg(this, str, u87Var2, startsWith, (byte) 5), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232524, qf6.M0(2131742483, null), new jm1(this, str, (byte) 2), false);
        }
        wz9Var.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            wz9Var.f(md2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof iec) {
            String d = l11.d(((iec) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            wz9Var.f(md2Var2, characterStyle2, spannableString2, false);
        } else {
            wz9Var.f(md2Var2, characterStyle2, null, false);
        }
        showDialog(wz9Var);
    }

    public final float l7(View view) {
        return ((view.getY() + this.actionBar.getMeasuredHeight()) - this.m1.getBackgroundTranslationY()) - ((1.0f - this.W9) * this.R9);
    }

    public final void l8(int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        ArrayList arrayList = this.M6;
        if (!arrayList.isEmpty()) {
            int i4 = 1;
            u87 u87Var = (u87) a10.g(1, arrayList);
            if ((((u87) arrayList.get(0)).k.date >= i && u87Var.k.date <= i) || (u87Var.k.date >= i && this.U6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    u87 u87Var2 = (u87) arrayList.get(size);
                    if (u87Var2.k.date >= i && u87Var2.f1() != 0) {
                        int f1 = u87Var2.f1();
                        if (u87.B0(u87Var2.k) != this.d7) {
                            i4 = 0;
                        }
                        k(f1, 0, false, i4, true, 0);
                        return;
                    }
                }
            } else if (!vh3.B(this.l6)) {
                int M0 = this.C0.M0();
                int K0 = this.C0.K0();
                while (true) {
                    if (K0 <= M0) {
                        lu1 lu1Var = this.D0;
                        int i5 = lu1Var.K;
                        if (K0 >= i5 && K0 < lu1Var.L && (message = ((u87) arrayList.get(K0 - i5)).k) != null) {
                            if (message.date < i) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            if (y()) {
                                i3 ^= 1;
                            }
                            i2 = i3 ^ 1;
                        } else {
                            K0++;
                        }
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                this.q9.p(i2);
                qd qdVar = this.ic;
                if (qdVar != null) {
                    qdVar.dismiss();
                }
                fd(false);
                qd qdVar2 = new qd(3, this.Da, getParentActivity());
                this.ic = qdVar2;
                qdVar2.setOnCancelListener(this.La);
                this.ic.q(1000L);
                int i6 = this.n6;
                this.s9 = i6;
                this.u9 = false;
                this.z6.add(Integer.valueOf(i6));
                this.t9 = 0;
                this.v9 = false;
                ah7 messagesController = getMessagesController();
                long j = this.l6;
                long j2 = this.d7;
                int i7 = this.classGuid;
                int i8 = this.g4;
                long j3 = this.s4;
                int i9 = this.C4;
                int i10 = this.n6;
                this.n6 = i10 + 1;
                messagesController.g3(j, j2, false, 30, 0, i, true, 0, i7, 4, i8, j3, i9, i10, this.x4);
                this.m3.setAlpha(0.0f);
                this.m3.setTag(null);
                this.x3 = 0.0f;
                Tc();
                this.n3.setTag(null);
            }
        }
    }

    public final void l9(TLRPC.User user, AtomicBoolean atomicBoolean, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ah7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new op1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void la(long j, String str, boolean z) {
        ma();
        e51 e51Var = this.Y1;
        if (e51Var != null) {
            e51Var.a1(j, str, z, false);
        }
    }

    public final void lb() {
        md2 md2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.A0.getChildCount()) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof sg2) && childAt.getBottom() > 0 && childAt.getTop() < this.A0.getHeight()) {
                md2Var = childAt;
                break;
            }
            if (childAt instanceof md2) {
                md2 md2Var2 = (md2) childAt;
                int min = Math.min(md2Var2.getBottom(), this.A0.getHeight()) - Math.max(0, md2Var2.getTop());
                if (min > i2) {
                    md2Var = md2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (md2Var != null) {
            as1 as1Var = this.C0;
            this.A0.getClass();
            as1Var.h1(RecyclerView.S(md2Var), md2Var.getTop() - ((int) this.R9), false);
        }
    }

    public final void lc(boolean z) {
        boolean z2;
        x02 x02Var = this.y1;
        if (x02Var != null) {
            if (z && !oe2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            x02Var.e(2, z2, true);
            if (!z) {
                this.U7 = 0;
            }
        }
    }

    public final void ld(int i, u87 u87Var) {
        u87 u87Var2;
        SparseArray sparseArray = this.I6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (u87Var == null) {
            u87Var2 = new u87(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            u87Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            u87 u87Var3 = (u87) this.G6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (u87Var3 != null) {
                if (u87Var == null) {
                    u87Var3.C = u87Var2;
                } else {
                    u87Var3.C = u87Var;
                }
                lu1 lu1Var = this.D0;
                if (lu1Var != null) {
                    lu1Var.M(u87Var3, true, false);
                }
            }
        }
        if (u87Var == null) {
            sparseArray.remove(i);
        }
    }

    public final void m5(boolean z) {
        int i;
        if (this.C0 != null && !this.I5 && !this.D0.M && !this.x7) {
            final int i2 = 0;
            int i3 = -1;
            final int i4 = -1;
            for (int i5 = 0; i5 < this.A0.getChildCount(); i5++) {
                int S = RecyclerView.S(this.A0.getChildAt(i5));
                if (S != -1) {
                    if (i4 == -1 || S < i4) {
                        i4 = S;
                    }
                    if (i3 == -1 || S > i3) {
                        i3 = S;
                    }
                    i2++;
                }
            }
            lu1 lu1Var = this.D0;
            if (lu1Var.O) {
                int i6 = lu1Var.F;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().R0();
                    return;
                }
                return;
            }
            final int b = lu1Var.b();
            if (z) {
                i = 25;
            } else {
                i = 5;
            }
            final int i7 = i;
            if (this.g4 == 7) {
                if ((b - i4) - i2 <= i7 && !this.Y6 && !this.U6[0]) {
                    this.Y6 = true;
                    this.z6.add(Integer.valueOf(this.n6));
                    yi5 a = yi5.a(this.currentAccount);
                    String str = this.J3;
                    int i8 = this.classGuid;
                    int i9 = this.d4;
                    int i10 = this.n6;
                    this.n6 = i10 + 1;
                    a.e(i8, i9, i10, str);
                    return;
                }
                return;
            }
            pl.e3(new Runnable() {
                @Override
                public final void run() {
                    cw1.this.p8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void m6(CharacterStyle characterStyle, boolean z, u87 u87Var, md2 md2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        u87 u87Var2;
        u87 u87Var3;
        u87 u87Var4;
        TLRPC.WebPage webPage2;
        u87 u87Var5;
        md2 md2Var2;
        u87 messageObject;
        ArrayList arrayList;
        p87 p87Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!Z7() && (u87Var == null || (message = u87Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            md2 md2Var3 = null;
            if (characterStyle instanceof fec) {
                if (objArr == null || a() == 489000) {
                    ((fec) characterStyle).a();
                    i6();
                    UndoView undoView = this.N3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && md2Var != null) {
                    md2Var.i3(-1);
                }
            } else if (characterStyle instanceof jec) {
                TLRPC.User X1 = getMessagesController().X1(Utilities.A(((jec) characterStyle).getURL()));
                if (X1 != null) {
                    ah7.s1(this.currentAccount).J3(X1, null, this, 0);
                }
                if (z && md2Var != null) {
                    md2Var.i3(-1);
                }
                Y9(u87Var, false, false);
            } else if (characterStyle instanceof hr4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((hr4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = md2Var.getMessageObject()) == null) {
                    md2Var2 = md2Var;
                } else {
                    if (messageObject.d1() != 0 && (p87Var = (p87) this.P6.f(messageObject.d1())) != null) {
                        arrayList = p87Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = en4.t(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = qf6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    dy5 L = dy5.L(this, md2Var);
                    wz9 wz9Var = new wz9(getParentActivity(), this.Da);
                    L.p = new fn1(wz9Var, (byte) 0);
                    L.b(2131232111, qf6.M0(2131746046, null), new on1(this, wz9Var, A, (byte) 0), false);
                    md2Var2 = md2Var;
                    L.b(2131232085, qf6.M0(2131746047, null), new we7(this, L, messageObject, md2Var, A, tL_messageEntityFormattedDate, wz9Var, (byte) 5), false);
                    L.b(2131232270, qf6.M0(2131746045, null), new pn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, wz9Var, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    wz9Var.e(L);
                    wz9Var.f(md2Var2, characterStyle, spannableString, false);
                    showDialog(wz9Var);
                }
                if (md2Var2 != null) {
                    md2Var2.i3(-1);
                }
            } else if (characterStyle instanceof gec) {
                String url = ((gec) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    n6(md2Var, characterStyle, url.substring(4));
                    if (z && md2Var != null) {
                        md2Var.i3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.G6;
                if (u87Var != null) {
                    if (url.startsWith("/")) {
                        if (dec.h) {
                            os1 os1Var = this.a0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            os1Var.K1(u87Var, url, z, z4);
                            if (!z && this.a0.getFieldText() == null) {
                                D7(false);
                            }
                        }
                        if (z && md2Var != null) {
                            md2Var.i3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (u87Var.e5()) {
                            webPage2 = u87Var.k.media.webpage;
                            u87Var4 = u87Var;
                        } else {
                            u87 u87Var6 = u87Var.C;
                            if (u87Var6 != null && u87Var6.e5()) {
                                u87Var4 = u87Var.C;
                                webPage2 = u87Var4.k.media.webpage;
                            } else {
                                u87Var4 = u87Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            mx3.D0(this, u87Var4, this.fb, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, X7());
                            return;
                        }
                        if (!u87.L4(u87Var4.k) && (u87Var5 = u87Var4.C) != null) {
                            if (u87.B0(u87Var5.k) == this.l6) {
                                c = 0;
                            }
                            u87 u87Var7 = (u87) sparseArrayArr[c].get(u87Var4.C.f1());
                            if (u87Var7 == null) {
                                u87Var4 = u87Var4.C;
                            } else {
                                u87Var4 = u87Var7;
                            }
                        } else {
                            md2Var3 = md2Var;
                        }
                        u87Var4.c0 = intValue / ((float) u87Var4.M0());
                        wa(md2Var3, u87Var4);
                        return;
                    }
                }
                if (u87Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!u87Var.J3() && (u87Var3 = u87Var.C) != null) {
                        if (u87.B0(u87Var3.k) == this.l6) {
                            c2 = 0;
                        }
                        u87Var2 = (u87) sparseArrayArr[c2].get(u87Var.C.f1());
                    } else {
                        u87Var2 = u87Var;
                    }
                    if (u87Var2 != null) {
                        float f = intValue2;
                        float M0 = f / ((float) u87Var2.M0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(u87Var2)) {
                            u87Var2.b0 = M0;
                            mediaController.k0(u87Var2, M0);
                            if (mediaController.G()) {
                                mediaController.V(u87Var2);
                            }
                        } else {
                            u87Var2.c0 = f / ((float) u87Var2.M0());
                            mediaController.V(u87Var2);
                        }
                        if (z && md2Var != null) {
                            md2Var.i3(-1);
                        }
                        if (!u87.R4(u87Var2.k)) {
                            showDialog(new g30(getParentActivity(), this.Da));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c D = c.D(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    jca jcaVar = new jca(this, md2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        er1 Z9 = Z9(md2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (Z9 != null) {
                            Z9.b = new qn1(zArr, (byte) 0);
                            Z9.d();
                        }
                        D.m0(new rn1(this, zArr, Z9, userArr, jcaVar, (byte) 0), substring);
                    } else {
                        jcaVar.run();
                    }
                    if (md2Var != null) {
                        md2Var.i3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    er1 Z92 = Z9(md2Var, characterStyle);
                    TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
                    tL_payments_getBankCardData.number = substring2;
                    Z92.b = new xm1(this, getConnectionsManager().sendRequest(tL_payments_getBankCardData, new go0(this, Z92, md2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().u3, 1, true), (byte) 5);
                    Z92.d();
                    md2Var.i3(-1);
                } else {
                    oa(characterStyle, url, z, md2Var, u87Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    n6(md2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    l6(md2Var, u87Var, characterStyle, url2);
                    if (md2Var != null) {
                        md2Var.i3(-1);
                    }
                } else {
                    Y9(u87Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        l11.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof iec;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || pl.F3(url2)) {
                        if (u87Var != null) {
                            i2 = u87Var.f1();
                        } else {
                            i2 = 0;
                        }
                        if (ta(url2, md2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (u87Var != null) {
                            TLRPC.MessageMedia messageMedia = u87Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = u87Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || l11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    wc4.g.M(url2);
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(u87Var) == null) {
                                        createArticleViewer(false).L(u87Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (u87Var != null) {
                            i = u87Var.f1();
                        } else {
                            i = 0;
                        }
                        if (!ta(url2, md2Var, characterStyle, i, 1)) {
                            z3 = z5;
                        } else {
                            return;
                        }
                    }
                    if (l11.A(url2)) {
                        z2 = false;
                    } else {
                        z2 = z3;
                    }
                    Oa(2, url2, characterStyle, md2Var, z2);
                }
            }
        }
    }

    public final float m7() {
        j7c j7cVar = this.g2;
        if (j7cVar != null) {
            return j7cVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void m8(m8 m8Var) {
        if (Build.VERSION.SDK_INT >= 30 && m8Var != null && m8Var.isShowing()) {
            View contentView = m8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final pe7 pe7Var = new pe7(this, rootView, zArr, m8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(pe7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new rl1(pe7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void m9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof TLRPC.TL_attachMenuBotsBot) {
            TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject;
            ah7.s1(this.currentAccount).k4(tL_attachMenuBotsBot.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
            if (i() != null) {
                tLObject2 = i();
            } else {
                tLObject2 = this.e;
            }
            if (!iw6.v(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    zzb.x(null, 2131753089, c41.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    zzb.x(null, 2131753092, c41.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    zzb.x(null, 2131753088, c41.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !oe2.V(chat)) {
                        zzb.x(null, 2131753090, c41.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && oe2.V(chat2)) {
                        zzb.x(null, 2131753091, c41.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                la(user.id, this.D8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                ly lyVar = new ly(getParentActivity());
                lyVar.setColor(wtb.w0(null, wtb.ia, false));
                uub.h(wtb.L5, null, lyVar);
                lyVar.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                qd qdVar = alertDialog$Builder.a;
                qdVar.W = lyVar;
                qdVar.U = pl.U2(qf6.a0("BotRequestAttachPermission", null, 2131752969, mhc.r(user)));
                alertDialog$Builder.j(qf6.M0(2131753138, null), new bu(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    ji2 ji2Var = new ji2(5, getResourceProvider(), getParentActivity());
                    ji2Var.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
                    ji2Var.setBackground(wtb.L0(false));
                    ji2Var.setMultiline(true);
                    ji2Var.e(pl.U2(qf6.a0(null, null, 2131747494, mhc.r(user))), "", true, false, false);
                    if (qf6.a0) {
                        M = pl.M(16.0f);
                    } else {
                        M = pl.M(8.0f);
                    }
                    if (qf6.a0) {
                        M2 = pl.M(8.0f);
                    } else {
                        M2 = pl.M(16.0f);
                    }
                    ji2Var.setPadding(M, 0, M2, 0);
                    ji2Var.setOnClickListener(new sc1(ji2Var, atomicBoolean, (byte) 7));
                    qdVar.H = (byte) 6;
                    alertDialog$Builder.n(ji2Var);
                }
                alertDialog$Builder.o();
            } else {
                w3d.a(getParentActivity(), new tt(this, user, tL_attachMenuBot, (byte) 9), null);
            }
        }
    }

    public final void ma() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            os1 os1Var = this.a0;
            if (os1Var == null || TextUtils.isEmpty(os1Var.getSlowModeTimer())) {
                os1 os1Var2 = this.a0;
                if (os1Var2 != null && os1Var2.O7.f) {
                    z = true;
                } else {
                    z = false;
                }
                S5();
                e51 e51Var = this.Y1;
                if (!z && this.g4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                e51Var.V2 = z2;
                e51Var.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                TLRPC.Chat chat = this.e;
                if ((chat == null || this.y5 == null) && !z && this.g4 != 9) {
                    if (chat != null && !oe2.N(chat) && this.e.slowmode_enabled) {
                        this.Y1.X0(10, true);
                    } else {
                        this.Y1.X0(-1, true);
                    }
                } else {
                    this.Y1.X0(1, true);
                }
                e51 e51Var2 = this.Y1;
                e51Var2.b2 = true;
                e51Var2.B2.setVisibility(0);
                e51Var2.Z1 = (byte) 0;
                e51Var2.G0 = false;
                e51Var2.H0 = false;
                e51Var2.o1 = true;
                e51Var2.K0 = null;
                r7 r7Var = e51Var2.w2;
                if (r7Var != null) {
                    e51Var2.v2.setTranslationY(0.0f);
                    r7Var.setVisibility(8);
                }
                this.Y1.v0();
                this.Y1.j0().setText(this.a0.getFieldText());
                e51 e51Var3 = this.Y1;
                e51Var3.z0 = this.Da;
                showDialog(e51Var3);
            }
        }
    }

    public final void mb(defpackage.u87 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.mb(u87):void");
    }

    public final void mc(boolean z) {
        int i;
        if (this.Z3 != null) {
            dn0 dn0Var = this.yd;
            if (dn0Var.f != z) {
                dn0Var.a(z, true);
                if (!z && this.g4 == 7) {
                    w86 w86Var = (w86) this.a4.getLayoutManager();
                    Object E = this.b4.E((w86Var.M0() + w86Var.K0()) / 2);
                    Object E2 = this.b4.E(w86Var.K0());
                    Object E3 = this.b4.E(w86Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.D0.G();
                        int K0 = this.C0.K0();
                        int M0 = this.C0.M0();
                        int i2 = ((u87) E).k.id;
                        int i3 = ((u87) E2).k.id;
                        int i4 = ((u87) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((u87) G.get(i6)).k.id == i3) {
                                int i7 = this.D0.K + i6;
                                if (K0 <= i7 && M0 >= i7) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    break;
                                }
                            }
                            if (((u87) G.get(i6)).k.id == i4) {
                                int i8 = this.D0.K + i6;
                                if (K0 <= i8 && M0 >= i8) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    break;
                                }
                            }
                            if (((u87) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.C0.g1(this.D0.K + i5, (this.A0.getHeight() - V6((u87) G.get(i5), true)) / 2);
                        }
                    }
                }
                vn vnVar = this.k3;
                if (vnVar != null) {
                    if (dn0Var.f) {
                        i = 2131745531;
                    } else {
                        i = 2131745530;
                    }
                    vnVar.c(qf6.M0(i, null), !qf6.a0, true);
                }
                gk5 gk5Var = this.M1;
                if (gk5Var != null && gk5Var.W) {
                    gk5Var.f(true);
                }
                au1 au1Var = this.Q1;
                if (au1Var != null && au1Var.W) {
                    au1Var.f(true);
                }
                os1 os1Var = this.a0;
                if (os1Var != null) {
                    os1Var.L0();
                }
                od();
            }
        }
    }

    public final void md(boolean z) {
        os1 os1Var = this.a0;
        if (os1Var != null) {
            os1Var.F2(z);
        }
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        F6(((cda) arrayList.get(0)).d, ((cda) arrayList.get(0)).i);
        dda.W(getAccountInstance(), arrayList, this.l6, this.F5, this.m4, null, this.D5, true, false, this.H5, null, z, i, 0, ((cda) arrayList.get(0)).t, null, X6(), 0L, false, j, j7(), this.y5, null, false);
        E4();
        if (i != 0) {
            int i2 = this.h4;
            if (i2 == -1) {
                this.h4 = 0;
                i2 = 0;
            }
            this.h4 = arrayList.size() + i2;
            md(true);
        }
    }

    public final void n5(u87 u87Var) {
        if (u87Var.D == 4 && !this.I8) {
            boolean z = mka.a;
            if (!ah7.e1().contains("mapPreviewType")) {
                this.I8 = true;
                rj.p0(getParentActivity(), this.currentAccount, new jn1(this, (byte) 8), true, this.Da);
            }
        }
    }

    public final void n6(md2 md2Var, CharacterStyle characterStyle, String str) {
        er1 Z9 = Z9(md2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().l0.get(fc8.i(str, false));
        gv0 gv0Var = new gv0(this, md2Var, str, tL_contact, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                gv0Var.a(X1);
                return;
            } else {
                getMessagesStorage().a.b(new sv0(this, tL_contact, gv0Var, (byte) 27));
                return;
            }
        }
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = fc8.i(str, false);
        Z9.b = new xm1(this, getConnectionsManager().sendRequest(tL_contacts_resolvePhone, new do0(this, Z9, gv0Var, (byte) 15)), (byte) 2);
        Z9.d();
    }

    public final int n7() {
        return (int) (m7() * pl.M(71.0f));
    }

    public final boolean n8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.n8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void n9(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                TLRPC.User user = tL_contacts_resolvedPeer.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    TLRPC.TL_messages_getAttachMenuBot tL_messages_getAttachMenuBot = new TLRPC.TL_messages_getAttachMenuBot();
                    tL_messages_getAttachMenuBot.bot = ah7.s1(this.currentAccount).o1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getAttachMenuBot, new yl(this, user, (byte) 14));
                }
            }
        }
    }

    public final void na() {
        py2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        S5();
        this.Y1.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.Y1.X0(1, false);
        e51 e51Var = this.Y1;
        e51Var.Y2 = true;
        e51Var.b0(null);
        this.Y1.v0();
        e51 e51Var2 = this.Y1;
        e51Var2.z0 = this.Da;
        if (this.visibleDialog != null) {
            e51Var2.show();
        } else {
            showDialog(e51Var2);
        }
    }

    public final void nb(long j) {
        as1 as1Var;
        u87 messageObject;
        int h7;
        int abs;
        int i = -1;
        if (this.A0 != null && (as1Var = this.C0) != null && as1Var.y < 0) {
            int i2 = 0;
            if (this.W6[0] && as1Var.K0() == 0) {
                this.F7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                if (RecyclerView.S(childAt) >= 0 && (childAt instanceof md2) && (messageObject = ((md2) childAt).getMessageObject()) != null && messageObject.Z1() == j && (abs = Math.abs((h7 = h7(childAt)))) < i3) {
                    i = messageObject.f1();
                    i2 = h7;
                    i3 = abs;
                }
            }
            this.F7 = i;
            this.G7 = i2;
            return;
        }
        this.F7 = -1;
    }

    public final void nc(TLRPC.TL_game tL_game, u87 u87Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
            String M0 = qf6.M0(2131689472, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            if (X1 != null) {
                str3 = jx2.m(0, X1.first_name, X1.last_name);
            }
            qdVar.U = qf6.a0(null, null, 2131752991, str3);
            alertDialog$Builder.j(qf6.M0(2131747545, null), new rp1(this, tL_game, u87Var, str, j));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            showDialog(qdVar);
            return;
        }
        String p = mhc.p(X1);
        if (!pl.Q1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (X1 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new a6d(str, str2, tL_game.title, tL_game.short_name, u87Var));
                    return;
                }
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        String str6 = tL_game.short_name;
        if (X1 != null && p != null) {
            str3 = p;
        }
        a6d.a0(str, u87Var, parentActivity, str6, str3);
    }

    public final void nd(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        x02 x02Var = this.y1;
        boolean z3 = false;
        if (x02Var != null) {
            int i5 = 2;
            if (this.pb) {
                i4 = 2;
            } else {
                i4 = 1;
            }
            if ((i4 & i) != 0) {
                z = true;
            } else {
                z = false;
            }
            x02Var.b(6).c = z;
            p17 p17Var = x02Var.e[6];
            if (p17Var != null) {
                ((fw1) p17Var.b).b(z, true);
            }
            x02 x02Var2 = this.y1;
            if (this.pb) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            x02Var2.b(5).c = z2;
            p17 p17Var2 = x02Var2.e[5];
            if (p17Var2 != null) {
                ((fw1) p17Var2.b).b(z2, true);
            }
        }
        this.L3 = i3;
        this.M3 = i2;
        od();
        vn vnVar = this.k3;
        if (vnVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            vnVar.setClickable(z3);
            ViewPropertyAnimator animate = this.k3.animate();
            if (i3 > 0) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            animate.alpha(f).start();
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.g4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof cw1) && ((cw1) eVar).X7()) {
                return false;
            }
        }
        if (this.Z6 && !this.wb) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean o() {
        return this.Q9;
    }

    public final void o5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.o5(boolean):void");
    }

    public final void o6(defpackage.hg0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.o6(hg0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
    }

    public final r7 o7() {
        r7 r7Var = this.m0;
        if (r7Var != null && r7Var.getVisibility() == 0 && this.m0.getWidth() != 0 && this.actionBar != null && (this.m0.getParent() instanceof View)) {
            return this.m0;
        }
        return null;
    }

    public final void o8(boolean z, TLRPC.TL_error tL_error, TLObject tLObject, long j, boolean z2, boolean z3, boolean z4, TLObject tLObject2) {
        int i;
        boolean z5;
        this.tb = false;
        if (!z && (tL_error != null || !(tLObject instanceof TLRPC.Updates))) {
            if (z3) {
                this.ub = false;
            }
            if (tL_error != null) {
                rj.c0(this.currentAccount, tL_error, this, tLObject2, new Object[0]);
            }
        } else {
            if (tLObject instanceof TLRPC.Updates) {
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                getMessagesController().k4(updates.users, false);
                getMessagesController().d4(updates.chats, false);
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
            if (M0 != null) {
                if (z2 && !z3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                M0.in_news = z5;
                if (z3) {
                    M0.left = true;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(M0);
                getMessagesStorage().o1(null, arrayList, true, true);
                this.e = M0;
            }
            if (z3) {
                getMessagesController().V(3, -j, false);
            }
            getNotificationCenter().k(es7.Q, Long.valueOf(j));
            getMessagesController().i5(null);
            getNotificationCenter().k(es7.r, new Object[0]);
            es7 notificationCenter = getNotificationCenter();
            int i2 = ah7.u5;
            notificationCenter.k(2, 8192);
            if (!isFinishing()) {
                if (z4) {
                    i = 2131752488;
                } else if (z3) {
                    i = 2131752271;
                } else if (z2) {
                    i = 2131752272;
                } else {
                    i = 2131752490;
                }
                Yb(i);
            }
        }
        if (this.E0 != null) {
            Wb(false, true);
            Oc(false);
        }
    }

    public final void o9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.u87 r11, defpackage.md2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.o9(java.lang.String, android.text.style.CharacterStyle, u87, md2, int, int):void");
    }

    public final void oa(final CharacterStyle characterStyle, final String str, boolean z, final md2 md2Var, final u87 u87Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (md2Var != null) {
                    md2Var.i3(-1);
                }
                String substring = str.substring(1);
                er1 Z9 = Z9(md2Var, characterStyle);
                TLObject c2 = getMessagesController().c2(substring);
                rn1 rn1Var = new rn1(this, Z9, md2Var, substring, characterStyle);
                TL_account.checkUsername checkusername = new TL_account.checkUsername();
                checkusername.username = substring;
                Z9.b = new xm1(this, getConnectionsManager().sendRequest(checkusername, new go0(this, c2, rn1Var, substring, Z9, (byte) 4)), (byte) 6);
                Z9.d();
                return;
            } else if (characterStyle == null) {
                ly0 ly0Var = new ly0(1, (stb) this.Da, (Context) getParentActivity(), false);
                ly0Var.F();
                if (str.startsWith("video?")) {
                    i = Utilities.z(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    ly0Var.O = pl.h0(i2, false, false);
                    ly0Var.P = false;
                } else {
                    ly0Var.O = l11.d(str, true);
                    ly0Var.P = false;
                    ly0Var.Q = true;
                }
                CharSequence[] charSequenceArr = (Z7() || !(u87Var == null || (message = u87Var.k) == null || !message.noforwards)) ? new CharSequence[]{qf6.M0(2131747531, null)} : new CharSequence[]{qf6.M0(2131747531, null), qf6.M0(2131751724, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        cw1.this.o9(str, characterStyle, u87Var, md2Var, i2, i3);
                    }
                };
                ly0Var.L = charSequenceArr;
                ly0Var.K = onClickListener;
                ly0Var.G0 = new o1(md2Var, (byte) 12);
                showDialog(ly0Var);
                return;
            } else {
                if (md2Var != null) {
                    md2Var.i3(-1);
                }
                l6(md2Var, u87Var, characterStyle, str);
                return;
            }
        }
        Y9(u87Var, false, false);
        String c = l11.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!oe2.O(lowerCase, this.e) && !mhc.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().I3(lowerCase, this, 0, Z9(md2Var, characterStyle));
                    return;
                } else {
                    Oa(0, str, characterStyle, md2Var, false);
                    return;
                }
            }
            sr1 sr1Var = this.p1;
            if (sr1Var != null) {
                sr1Var.e(false, false);
            } else {
                Qb();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Oa(0, str, characterStyle, md2Var, false);
        } else {
            int i3 = this.g4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new pi5(str, this.resourceProvider));
                    return;
                } else {
                    sa(str, false);
                    return;
                }
            }
            this.p9.h(str);
            if (this.g4 != 7) {
                finishFragment();
            }
        }
    }

    public final void ob() {
        int i;
        int i2;
        xr1 xr1Var = this.A0;
        if (xr1Var != null && this.C0 != null) {
            for (int childCount = xr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                i2 = RecyclerView.S(childAt);
                if (i2 >= 0) {
                    if (childAt instanceof md2) {
                        if (((md2) childAt).getCurrentMessagesGroup() == null) {
                            i = h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof fm1) {
                        i = h7(childAt);
                        break;
                    }
                }
            }
        }
        i = 0;
        i2 = -1;
        if (i2 >= 0) {
            this.C0.g1(i2, i);
        }
    }

    public final void oc(boolean z) {
        mz mzVar = this.vc;
        if (z) {
            if (mzVar == null) {
                mz mzVar2 = new mz(this, (byte) 2);
                this.vc = mzVar2;
                pl.f3(mzVar2, 100L);
                return;
            }
            return;
        }
        if (mzVar != null) {
            pl.r(mzVar);
        }
        this.vc = null;
        this.uc = false;
        fd(true);
    }

    public final void od() {
        vn vnVar = this.j3;
        if (vnVar != null) {
            boolean z = !qf6.a0;
            int i = this.L3;
            if (i < 0) {
                vnVar.c("", z, true);
            } else if (i == 0) {
                vnVar.c(qf6.M0(2131747885, null), z, true);
            } else if (this.G3) {
                vnVar.c(qf6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.g4 != 7 && !this.yd.f) {
                vnVar.c(qf6.a0(null, null, 2131747543, Integer.valueOf(this.M3 + 1), Integer.valueOf(this.L3)), z, true);
            } else {
                vnVar.c(qf6.G(i, "SearchMessagesResultCount", qf6.E(i, ' ')), z, true);
            }
        }
    }

    @Override
    public final void onActivityResultFragment(int r12, int r13, final android.content.Intent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.onActivityResultFragment(int, int, android.content.Intent):void");
    }

    @Override
    public final boolean onBackPressed(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.onBackPressed(boolean):boolean");
    }

    @Override
    public final void onBecomeFullyHidden() {
        ArrayList arrayList;
        J7();
        if (!getMessagesController().N3() && getMessagesController().J3 <= 0 && getMessagesController().d4 < 2 && !getUserConfig().p() && (arrayList = this.M6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                u87 u87Var = (u87) arrayList.get(i);
                if (u87Var != null && !u87Var.P3() && ((u87.R4(u87Var.k) || u87Var.h4()) && !u87Var.F4() && (u87Var.k.media_unread || oe2.V(this.e)))) {
                    s8c.z(u87Var, false);
                }
            }
        }
        this.U3 = false;
        K7();
        ArrayList arrayList2 = s8c.R;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        k11 k11Var = this.tc;
        if (k11Var != null) {
            k11Var.a(false);
            this.tc = null;
        }
        this.T3.g();
        super.onBecomeFullyHidden();
    }

    @Override
    public void onBecomeFullyVisible() {
        this.U3 = true;
        super.onBecomeFullyVisible();
        if (this.Q) {
            showDialog(this.P);
        }
        if (this.Tb) {
            os1 os1Var = this.a0;
            if (os1Var != null) {
                os1Var.o1();
                os1 os1Var2 = this.a0;
                os1Var2.U0 = false;
                pz1 pz1Var = os1Var2.V0;
                if (pz1Var != null) {
                    pz1Var.s(false);
                }
            }
            this.Tb = false;
        }
        if (this.K1 != null) {
            pl.f3(new no1(this, (byte) 29), 600L);
        }
        if (this.H4 && !this.I4) {
            this.I4 = true;
            u31 I = c41.b0(this).I(2131623993, qf6.M0(2131743236, null), qf6.M0(2131743238, null));
            I.j = 5000;
            I.w = new bq1(this, (byte) 0);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        nf2 nf2Var = this.xa;
        if (nf2Var != null && nf2Var.d()) {
            this.xa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        u87 u87Var;
        long j;
        long j2;
        long j3;
        sr1 sr1Var = this.p1;
        if (sr1Var != null) {
            ViewTreeObserver viewTreeObserver = sr1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new iq1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        M5(true);
        if (!pl.Q1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.C0() || !PhotoViewer.r0().V0()) && (u87Var = MediaController.z().v0) != null && u87.L4(u87Var.k)) {
                    PhotoViewer.r0().T1(null, this, this.Da);
                    getFileLoader().e0(u87Var.F0(), false);
                    MediaController.z().m(true, true, false, true);
                    PhotoViewer r0 = PhotoViewer.r0();
                    if (u87Var.D != 0) {
                        j = this.l6;
                        j2 = this.d7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (r0.m1(u87Var, null, null, null, null, null, null, 0, this.fb, null, j, j2, j3, false, null, null)) {
                        PhotoViewer.r0().k4 = this;
                    }
                    G7(false);
                    MediaController.z().w0 = null;
                }
            } else if (PhotoViewer.C0() && PhotoViewer.r0().m2) {
                PhotoViewer r02 = PhotoViewer.r0();
                if (r02.G2.c0()) {
                    if (r02.Z2) {
                        r02.G2.r0(false);
                    }
                    MediaController z = MediaController.z();
                    mlc mlcVar = r02.G2;
                    u87 u87Var2 = r02.S4;
                    if (mlcVar != null && u87Var2 != null) {
                        int i = u87Var2.K1;
                        qe4.H(i).e0(u87Var2.F0(), true);
                        z.G0 = false;
                        z.n();
                        z.F0 = mlcVar;
                        z.v0 = u87Var2;
                        int i2 = z.n0 + 1;
                        z.n0 = i2;
                        mlcVar.K = new rr6(z, i2, u87Var2, (byte) 1);
                        z.Q0 = false;
                        TextureView textureView = z.H0;
                        if (textureView != null) {
                            mlcVar.z0(textureView);
                        }
                        z.e(u87Var2);
                        z.p0();
                        z.h0 = false;
                        u87 u87Var3 = z.v0;
                        z.v0 = u87Var2;
                        if (!mka.k(true)) {
                            z.A0(z.s);
                        }
                        z.z0(z.v0);
                        es7.f(i).k(es7.h2, u87Var2, u87Var3);
                    }
                    r02.G2 = null;
                }
                PhotoViewer.r0().z(false, true);
            }
        }
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        ValueAnimator ofFloat;
        int measuredHeight;
        int measuredHeight2;
        int measuredHeight3;
        int measuredHeight4;
        ws1 ws1Var = this.va;
        float f = 0.0f;
        if (z && this.qa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof cw1) {
                this.R4 = true;
                cw1 cw1Var = (cw1) eVar;
                cw1Var.sa = this;
                this.fragmentView.setAlpha(0.0f);
                this.m1.setSkipBackgroundDrawing(true);
                this.p1.setTranslationY(pl.M(8.0f));
                this.p1.getAvatarImageView().setAlpha(0.0f);
                this.p1.getAvatarImageView().setTranslationY(-pl.M(8.0f));
                this.ra = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                os1 os1Var = this.a0;
                if (os1Var != null) {
                    os1Var.measure(View.MeasureSpec.makeMeasureSpec(pl.q.x, 1073741824), -2146483649);
                }
                rs1 rs1Var = this.T;
                if (rs1Var != null) {
                    rs1Var.measure(View.MeasureSpec.makeMeasureSpec(pl.q.x, 1073741824), -2146483649);
                }
                os1 os1Var2 = this.a0;
                if (os1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = os1Var2.getMeasuredHeight();
                }
                rs1 rs1Var2 = this.T;
                if (rs1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = rs1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                os1 os1Var3 = cw1Var.a0;
                if (os1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = os1Var3.getMeasuredHeight();
                }
                rs1 rs1Var3 = this.T;
                if (rs1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = rs1Var3.getMeasuredHeight();
                }
                this.na = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new tk(this, cw1Var, (byte) 6));
                Qc();
                AnimatorSet animatorSet = new AnimatorSet();
                this.ua = animatorSet;
                animatorSet.addListener(new gr1(this, cw1Var, runnable));
                this.ua.setDuration(300L);
                this.ua.setInterpolator(k63.f);
                this.ua.playTogether(ofFloat2);
                pl.f3(ws1Var, 200L);
                return this.ua;
            }
        }
        if (this.Ia && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof r5c) {
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                eVar2.getFragmentView().getWidth();
                if (!z) {
                    f = 1.0f;
                }
                this.Ka = f;
                ofFloat.addUpdateListener(new af0(this, (byte) 2));
                this.Ja = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                qu1 qu1Var = this.m1;
                if (qu1Var != null) {
                    qu1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.ua = animatorSet2;
                animatorSet2.addListener(new hr1(this, z, runnable));
                this.ua.setDuration(150L);
                this.ua.playTogether(ofFloat);
                if (z) {
                    pl.f3(ws1Var, 200L);
                } else {
                    this.ua.start();
                }
                return this.ua;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        qd qdVar = this.P;
        if (qdVar != null && dialog == qdVar) {
            getMessagesController().V(0, this.l6, false);
            so5 so5Var = this.parentLayout;
            if (so5Var != null && !so5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
                removeSelfFromStack();
                ((e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1)).finishFragment();
                return;
            }
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        boolean z;
        moa moaVar;
        u00 u00Var = this.rb;
        if (u00Var != null) {
            u00Var.w = null;
            kra kraVar = (kra) u00Var.d;
            if (kraVar.e(u00Var)) {
                kraVar.a(false);
            }
        }
        long j = this.l6;
        int[] iArr = s8c.O;
        ArrayList arrayList = new ArrayList(s8c.T.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u87 u87Var = (u87) obj;
            if (u87.B0(u87Var.k) == j) {
                s8c.B(u87Var);
            }
        }
        getMessagesController().E4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        u02 u02Var = this.c4;
        if (u02Var != null) {
            pl.r(u02Var.f);
            u02Var.I = false;
            gd4 gd4Var = u02Var.h;
            gd4Var.e &= gd4Var.d;
            gd4Var.b();
            vc4 vc4Var = u02Var.G;
            if (vc4Var != null) {
                vc4Var.a.b(false);
                vc4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = wc4.a.a;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        os1 os1Var = this.a0;
        if (os1Var != null) {
            os1Var.f1();
        }
        sr1 sr1Var = this.p1;
        if (sr1Var != null && (moaVar = sr1Var.d0) != null) {
            moaVar.b(sr1Var.H);
        }
        gs1 gs1Var = this.X1;
        if (gs1Var != null && gs1Var.getAdapter() != null) {
            this.X1.getAdapter().P();
        }
        e51 e51Var = this.Y1;
        if (e51Var != null) {
            e51Var.d();
        }
        r rVar = this.q3;
        if (rVar != null) {
            rVar.j();
        }
        py2 e = py2.e();
        if (e.l == this.J9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.ea);
        es7.e().j(this.fa);
        getNotificationCenter().j(this.ga);
        getNotificationCenter().j(this.ha);
        K7();
        no1 no1Var = this.d6;
        if (no1Var != null) {
            pl.r(no1Var);
            this.d6 = null;
        }
        es7 notificationCenter = getNotificationCenter();
        et1 et1Var = this.Ma;
        notificationCenter.getClass();
        boolean z2 = e21.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(et1Var)) {
                notificationCenter.o();
            }
            ah7 messagesController = getMessagesController();
            long j2 = this.l6;
            if (this.g4 == 1) {
                z = true;
            } else {
                z = false;
            }
            messagesController.Z4(j2, z, false);
            if (this.w4) {
                this.w4 = false;
                getMessagesController().m4(this.l6);
            }
            hea heaVar = this.Eb;
            if (heaVar != null) {
                heaVar.a();
                this.Eb = null;
            }
            getNotificationCenter().n(this, es7.s);
            if (this.g4 == 0 && pl.Q1()) {
                getNotificationCenter().k(es7.h0, Long.valueOf(this.l6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController z3 = MediaController.z();
                if (z3.T1 == null) {
                    z3.T1 = new fw(z3, (byte) 9);
                }
                a.d.postDelayed(z3.T1, 5000L);
            }
            g54 g54Var = this.T3;
            if (g54Var != null) {
                g54Var.g();
            }
            if (this.f != null) {
                getMessagesController().j1.remove(Long.valueOf(this.f.id));
            }
            pl.A2(getParentActivity(), this.classGuid);
            e51 e51Var2 = this.Y1;
            if (e51Var2 != null) {
                e51Var2.C0();
                this.Y1 = null;
            }
            pl.M3(getParentActivity());
            if (oe2.T(this.e)) {
                getMessagesController().k5(this.e, this.classGuid, true, null);
                TLRPC.ChatFull chatFull = this.s8;
                if (chatFull != null && chatFull.linked_chat_id != 0) {
                    getMessagesController().k5(getMessagesController().M0(Long.valueOf(this.s8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            ru1 ru1Var = this.w9;
            if (ru1Var != null) {
                ru1Var.e(false);
            }
            zr1 zr1Var = this.B0;
            if (zr1Var != null) {
                zr1Var.N();
            }
            xs1 xs1Var = this.Va;
            if (xs1Var != null) {
                xs1Var.c();
            }
            this.Aa = null;
            so5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!Od ? 1 : 0);
                so5 parentLayout2 = getParentLayout();
                if (parentLayout2 != null && parentLayout2.getPulledDialogs() != null) {
                    int i3 = 0;
                    while (i3 < parentLayout2.getPulledDialogs().size()) {
                        if (((ce0) parentLayout2.getPulledDialogs().get(i3)).b > indexOf) {
                            parentLayout2.getPulledDialogs().remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                }
            }
            Od = false;
            k11 k11Var = this.tc;
            if (k11Var != null) {
                k11Var.a(false);
                this.tc = null;
            }
            wd2 wd2Var = this.Fa;
            cw1 cw1Var = wd2Var.a;
            ArrayList arrayList2 = wd2Var.f;
            ArrayList arrayList3 = wd2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                cw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                cw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            vx8 vx8Var = this.v8;
            if (vx8Var != null) {
                vx8Var.b(true);
                this.v8 = null;
            }
            e1b e1bVar = this.pd;
            if (e1bVar != null) {
                e1bVar.setMessageCell(null);
                pl.D2(this.pd);
                this.pd = null;
                return;
            }
            return;
        }
        el4.i("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.dc = true;
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null && u87.L4(u87Var.k)) {
            MediaController.z().m(true, true, false, false);
        } else {
            MediaController.z().s0(this.N8, null, null, false);
        }
        e1b e1bVar = this.pd;
        if (e1bVar != null) {
            e1bVar.setMessageCell(null);
            pl.D2(this.pd);
            this.pd = null;
        }
        super.onRemoveFromParent();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e51 e51Var;
        e51 e51Var2;
        boolean z;
        boolean z2;
        boolean z3;
        x22 x22Var;
        os1 os1Var = this.a0;
        boolean z4 = false;
        if (os1Var != null && i == 2 && os1Var.Y3 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                dda.B(os1Var.R).n0(os1Var.X3, os1Var.Y3);
            }
            os1Var.Y3 = null;
            os1Var.X3 = null;
        }
        gs1 gs1Var = this.X1;
        if (gs1Var != null && gs1Var.getAdapter() != null) {
            q57 adapter = this.X1.getAdapter();
            if (i == 2) {
                TLRPC.User user = adapter.x0;
                if (user != null && user.bot_inline_geo) {
                    if (iArr.length > 0 && iArr[0] == 0) {
                        adapter.J0.n();
                    } else {
                        adapter.Q();
                    }
                }
            } else {
                adapter.getClass();
            }
        }
        if (i == 4) {
            e51 e51Var3 = this.Y1;
            if (e51Var3 != null) {
                e51Var3.p1.n0();
            }
            fg2 fg2Var = this.Aa;
            if (fg2Var != null && (x22Var = fg2Var.N1) != null) {
                x22Var.p1.n0();
            }
        } else if ((i == 5 || i == 30) && (e51Var = this.Y1) != null) {
            if (i == 5 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                e51Var.K0();
            }
        } else if ((i == 17 || i == 18) && (e51Var2 = this.Y1) != null) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = e51Var2.p1;
            if (iArr.length > 0 && iArr[0] == 0) {
                z4 = true;
            }
            chatAttachAlertPhotoLayout.j0(z4);
            this.Y1.p1.n0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                String M0 = qf6.M0(2131689472, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131747026, null);
                alertDialog$Builder.g(qf6.M0(2131747014, null), new xp1(this, (byte) 2));
                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                alertDialog$Builder.o();
            }
        } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Sa(0);
        } else if (i == 20 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Sa(2);
        } else if (((i != 101 && i != 102) || this.f == null) && (i != 103 || this.e == null)) {
        } else {
            int i2 = 0;
            while (true) {
                if (i2 < iArr.length) {
                    if (iArr[i2] != 0) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (iArr.length > 0 && z) {
                if (i == 103) {
                    brc.l(this.e, null, this.r8, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                TLRPC.User user2 = this.f;
                if (i == 102) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                TLRPC.UserFull userFull = this.t8;
                if (userFull != null && userFull.video_calls_available) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                brc.m(user2, z2, z3, getParentActivity(), getMessagesController().Y1(this.f.id), getAccountInstance());
                return;
            }
            brc.h(getParentActivity(), null, i);
        }
    }

    @Override
    public final void onResume() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.onResume():void");
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        int themedColor;
        int themedColor2;
        int themedColor3;
        int themedColor4;
        int i2;
        try {
            super.onThemeColorsChanged();
            c35 c35Var = this.J;
            if (c35Var != null) {
                Iterator it = c35Var.w.iterator();
                while (it.hasNext()) {
                    fm0 fm0Var = ((hm0) it.next()).h0;
                    if (fm0Var != null) {
                        fm0Var.h = true;
                    }
                }
            }
            c35 c35Var2 = this.K;
            if (c35Var2 != null) {
                Iterator it2 = c35Var2.w.iterator();
                while (it2.hasNext()) {
                    fm0 fm0Var2 = ((hm0) it2.next()).h0;
                    if (fm0Var2 != null) {
                        fm0Var2.h = true;
                    }
                }
            }
            Paint paint = this.Y8;
            if (paint != null) {
                paint.setColor(getThemedColor(wtb.s8));
            }
            RadialProgressView radialProgressView = this.s0;
            if (radialProgressView != null) {
                if (T7()) {
                    i2 = wtb.Ka;
                } else {
                    i2 = wtb.Zc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            ss1 ss1Var = this.d1;
            if (ss1Var != null) {
                ss1Var.setAccentColor(getThemedColor(wtb.Fi));
            }
            dy0 dy0Var = this.I0;
            if (dy0Var != null && dy0Var.getBackground() != null && ((themedColor4 = getThemedColor(wtb.Fi)) != this.L0 || this.Sb != wtb.I.o())) {
                this.L0 = themedColor4;
                this.Sb = wtb.I.o();
                Drawable background = this.I0.getBackground();
                wtb.F1(background, themedColor4, false);
                wtb.F1(background, otb.b(themedColor4), true);
            }
            xb();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        Set<p7> set = this.V0;
        Set<p7> set2 = this.U0;
        try {
            RadialProgressView radialProgressView2 = this.J0;
            if (radialProgressView2 != null) {
                radialProgressView2.setProgressColor(getThemedColor(this.K0));
            }
            NumberTextView numberTextView = this.U2;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(wtb.We));
            }
            RadialProgressView radialProgressView3 = this.Z2;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(wtb.Ve));
            }
            oa6 oa6Var = this.i2;
            if (oa6Var != null && this.S0) {
                oa6Var.setEmojiColor(getThemedColor(wtb.Xe));
            }
            if (this.P0 != null && (themedColor3 = getThemedColor(wtb.y6)) != this.M0) {
                this.M0 = themedColor3;
                this.P0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.Q0 != null && (themedColor2 = getThemedColor(wtb.Fi)) != this.N0) {
                this.N0 = themedColor2;
                this.Q0.setTint(themedColor2);
            }
            if (this.R0 != null && (themedColor = getThemedColor(wtb.H6)) != this.O0) {
                this.O0 = themedColor;
                this.R0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            dm8 dm8Var = this.Fd;
            if (dm8Var != null && (i = this.T0) >= 0) {
                dm8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(wtb.p7);
                for (p7 p7Var : set2) {
                    if (p7Var != null) {
                        p7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int w0 = wtb.w0(null, wtb.p7, false);
                for (p7 p7Var2 : set) {
                    if (p7Var2 != null) {
                        p7Var2.a(w0, w0);
                    }
                }
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        pw1 pw1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = es7.r;
        int i2 = es7.J2;
        int i3 = es7.G0;
        int i4 = es7.s;
        if (z) {
            if (!this.g6) {
                this.g6 = true;
                cd();
            }
            iArr = this.ea == 0 ? new int[]{i, i4, i3, i2, es7.C} : new int[]{i, i4, i3, i2};
            this.f6 = false;
            if (!z2) {
                this.h6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = mhc.D(this.f) ? new int[]{i, i4, i3, i2, es7.V} : null;
            os1 os1Var = this.a0;
            if (os1Var != null && (pw1Var = os1Var.H2) != null) {
                pl.r(pw1Var);
                os1Var.H2 = null;
            }
        }
        p5();
        this.ea = getNotificationCenter().p(iArr, this.ea, true);
    }

    public final void p5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.p5():void");
    }

    public final void p6(int r35, java.lang.Object... r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.p6(int, java.lang.Object[]):void");
    }

    public final u87 p7() {
        View view = this.x9;
        if (view instanceof md2) {
            return ((md2) view).getMessageObject();
        }
        if (view instanceof fm1) {
            return ((fm1) view).getMessageObject();
        }
        return null;
    }

    public final void p8(int i, int i2, int i3, int i4) {
        char c;
        long j;
        int i5 = (i - i2) - i3;
        ArrayList arrayList = this.z6;
        if (i5 <= i4 && !this.Y6) {
            boolean[] zArr = this.U6;
            boolean z = zArr[0];
            int[] iArr = this.Q6;
            int[] iArr2 = this.T6;
            boolean[] zArr2 = this.V6;
            if (!z) {
                this.Y6 = true;
                arrayList.add(Integer.valueOf(this.n6));
                if (this.J6.size() != 0) {
                    ah7 messagesController = getMessagesController();
                    long j2 = this.l6;
                    j = 0;
                    long j3 = this.d7;
                    int i6 = iArr[0];
                    boolean z2 = !zArr2[0];
                    int i7 = iArr2[0];
                    int i8 = this.classGuid;
                    int i9 = this.g4;
                    long j4 = this.s4;
                    int i10 = this.C4;
                    int i11 = this.n6;
                    c = 0;
                    this.n6 = i11 + 1;
                    messagesController.g3(j2, j3, false, 50, i6, 0, z2, i7, i8, 0, i9, j4, i10, i11, this.x4);
                } else {
                    c = 0;
                    j = 0;
                    ah7 messagesController2 = getMessagesController();
                    long j5 = this.l6;
                    long j6 = this.d7;
                    boolean z3 = !zArr2[0];
                    int i12 = iArr2[0];
                    int i13 = this.classGuid;
                    int i14 = this.g4;
                    long j7 = this.s4;
                    int i15 = this.C4;
                    int i16 = this.n6;
                    this.n6 = i16 + 1;
                    messagesController2.g3(j5, j6, false, 50, 0, 0, z3, i12, i13, 0, i14, j7, i15, i16, this.x4);
                }
            } else {
                c = 0;
                j = 0;
                if (this.d7 != 0 && !zArr[1]) {
                    this.Y6 = true;
                    arrayList.add(Integer.valueOf(this.n6));
                    ah7 messagesController3 = getMessagesController();
                    long j8 = this.d7;
                    int i17 = iArr[1];
                    boolean z4 = !zArr2[1];
                    int i18 = iArr2[1];
                    int i19 = this.classGuid;
                    int i20 = this.g4;
                    long j9 = this.s4;
                    int i21 = this.C4;
                    int i22 = this.n6;
                    this.n6 = i22 + 1;
                    messagesController3.g3(j8, 0L, false, 50, i17, 0, z4, i18, i19, 0, i20, j9, i21, i22, this.x4);
                }
            }
        } else {
            c = 0;
            j = 0;
        }
        if (i3 > 0 && !this.b8 && i2 <= 10) {
            int i23 = (this.d7 > j ? 1 : (this.d7 == j ? 0 : -1));
            int[] iArr3 = this.S6;
            int[] iArr4 = this.R6;
            boolean[] zArr3 = this.W6;
            if (i23 != 0 && !zArr3[1]) {
                arrayList.add(Integer.valueOf(this.n6));
                ah7 messagesController4 = getMessagesController();
                long j10 = this.d7;
                int i24 = iArr4[1];
                int i25 = iArr3[1];
                int i26 = this.classGuid;
                int i27 = this.g4;
                long j11 = this.s4;
                int i28 = this.C4;
                int i29 = this.n6;
                this.n6 = i29 + 1;
                messagesController4.g3(j10, 0L, false, 50, i24, 0, true, i25, i26, 1, i27, j11, i28, i29, this.x4);
                this.b8 = true;
            } else if (!zArr3[c]) {
                arrayList.add(Integer.valueOf(this.n6));
                ah7 messagesController5 = getMessagesController();
                long j12 = this.l6;
                long j13 = this.d7;
                int i30 = iArr4[c];
                int i31 = iArr3[c];
                int i32 = this.classGuid;
                int i33 = this.g4;
                long j14 = this.s4;
                int i34 = this.C4;
                int i35 = this.n6;
                this.n6 = i35 + 1;
                messagesController5.g3(j12, j13, false, 50, i30, 0, true, i31, i32, 1, i33, j14, i34, i35, this.x4);
                this.b8 = true;
            }
        }
    }

    public final void p9(long j, boolean z) {
        if (!this.V4.isEmpty()) {
            SharedPreferences.Editor edit = ah7.s1(this.currentAccount).Z3.edit();
            edit.putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
            this.V4.clear();
            this.X4.clear();
            this.Z4 = 0;
            this.d5 = 0;
            this.e5 = 0;
            gd(0, true);
        }
        if (oe2.p0(this.e) && oe2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                pj7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new hi7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().g0(j, 0, getMessagesController().j1(-this.e.id));
                getMessagesController().j4.s(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.l6, z);
            pj7 messagesStorage2 = getMessagesStorage();
            long j2 = this.l6;
            messagesStorage2.getClass();
            messagesStorage2.J(new ri7(messagesStorage2, j2, (byte) 0));
            q4c q4cVar = getMessagesController().j4;
            q4cVar.getClass();
            pl.e3(new uq2((Object) q4cVar, -this.l6, true, (byte) 4));
        }
        this.e6.put(j, 0);
        j7c j7cVar = this.g2;
        if (j7cVar != null) {
            j7cVar.setAllTopicsHidden(false);
        }
        if (j == this.s4) {
            K5(false, null);
            this.D0.J(false);
        }
    }

    public final void pa(long j, final u87 u87Var, int i, final long j2, final int i2, final int i3, final u87 u87Var2) {
        int i4 = i;
        final TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = ah7.l1(M0);
        tL_messages_getDiscussionMessage.msg_id = i4;
        if (e21.a) {
            ve4.b("getDiscussionMessage chat = " + M0.id + " msg_id = " + i4);
        }
        this.hd = 0;
        this.id = false;
        this.kd = null;
        this.ld = null;
        xr1 xr1Var = this.A0;
        if (xr1Var != null) {
            xr1Var.m1();
        }
        if (this.gd != -1) {
            getConnectionsManager().cancelRequest(this.gd, false);
        }
        if (this.fd != -1) {
            getConnectionsManager().cancelRequest(this.fd, false);
        }
        if (u87Var2 != null) {
            i4 = u87Var2.f1();
        }
        this.hd = i4;
        this.id = false;
        this.jd = System.currentTimeMillis();
        xr1 xr1Var2 = this.A0;
        if (xr1Var2 != null) {
            xr1Var2.m1();
        }
        final int i5 = this.dd + 1;
        this.dd = i5;
        this.fd = getConnectionsManager().sendRequest(tL_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final cw1 cw1Var = cw1.this;
                final int i6 = i5;
                final int i7 = i2;
                final long j3 = j2;
                final int i8 = i3;
                final u87 u87Var3 = u87Var2;
                final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage2 = tL_messages_getDiscussionMessage;
                final TLRPC.Chat chat = M0;
                final u87 u87Var4 = u87Var;
                pl.e3(new lk1(cw1Var, new Runnable(i6, i7, j3, tLObject, i8, u87Var3, tL_messages_getDiscussionMessage2, chat, u87Var4) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final u87 f;
                    public final TLRPC.TL_messages_getDiscussionMessage h;
                    public final TLRPC.Chat n;
                    public final u87 r;

                    {
                        this.d = tLObject;
                        this.e = i8;
                        this.f = u87Var3;
                        this.h = tL_messages_getDiscussionMessage2;
                        this.n = chat;
                        this.r = u87Var4;
                    }

                    @Override
                    public final void run() {
                        int i9;
                        final cw1 cw1Var2 = cw1.this;
                        if (this.b != cw1Var2.dd) {
                            return;
                        }
                        cw1Var2.fd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            cw1Var2.kd = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            cw1Var2.getMessagesController().k4(cw1Var2.kd.users, false);
                            cw1Var2.getMessagesController().d4(cw1Var2.kd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = cw1Var2.kd;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i10 = 0; i10 < cw1Var2.kd.messages.size(); i10++) {
                                TLRPC.Message message = cw1Var2.kd.messages.get(i10);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i11 = this.c;
                        final int i12 = this.e;
                        final u87 u87Var5 = this.f;
                        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage3 = this.h;
                        final TLRPC.Chat chat2 = this.n;
                        final u87 u87Var6 = this.r;
                        if (size > 0) {
                            TLRPC.Message message2 = (TLRPC.Message) arrayList.get(0);
                            TLRPC.TL_messages_getReplies tL_messages_getReplies = new TLRPC.TL_messages_getReplies();
                            tL_messages_getReplies.peer = cw1Var2.getMessagesController().m1(message2.peer_id);
                            tL_messages_getReplies.msg_id = message2.id;
                            tL_messages_getReplies.offset_date = 0;
                            tL_messages_getReplies.limit = 30;
                            if (i12 > 0) {
                                tL_messages_getReplies.offset_id = i12;
                                tL_messages_getReplies.add_offset = -15;
                            } else {
                                if (i11 == 0) {
                                    i9 = 1;
                                } else {
                                    i9 = i11;
                                }
                                tL_messages_getReplies.offset_id = i9;
                                tL_messages_getReplies.add_offset = -20;
                            }
                            final int i13 = cw1Var2.ed + 1;
                            cw1Var2.ed = i13;
                            cw1Var2.gd = cw1Var2.getConnectionsManager().sendRequest(tL_messages_getReplies, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    pl.e3(new up1(cw1.this, i13, tLObject3, tL_error2, i11, u87Var5, tL_messages_getDiscussionMessage3, chat2, i12, u87Var6, (byte) 0));
                                }
                            });
                            return;
                        }
                        cw1Var2.Pa(cw1Var2.kd, cw1Var2.ld, i11, u87Var5, tL_messages_getDiscussionMessage3, chat2, i12, u87Var6);
                    }
                }, (byte) 13));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.fd, this.classGuid);
    }

    public final boolean pb() {
        os1 os1Var = this.a0;
        if (os1Var != null && os1Var.W0() && !this.a0.d1 && !MediaController.z().J()) {
            this.o5 = true;
            os1 os1Var2 = this.a0;
            this.p5 = os1Var2.P;
            this.q5 = os1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void pc(md2 md2Var, int i, int i2, int i3) {
        if (!this.C2.W || this.bc != md2Var || this.cc != i3) {
            u87 messageObject = md2Var.getMessageObject();
            if (messageObject != null && (u87.n1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) u87.n1(messageObject);
                if (u87.W4(tL_messageMediaPoll) && !u87.U4(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.C2.u(qf6.M0(2131746873, null));
                        this.bc = md2Var;
                        this.cc = i3;
                        this.C2.x(v7(md2Var, i2), w7(md2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.C2.u(qf6.M0(2131746872, null));
                this.bc = md2Var;
                this.cc = i3;
                this.C2.x(v7(md2Var, i2), w7(md2Var, i3), true);
            }
        }
    }

    public final void pd() {
        d6();
        String str = this.J3;
        if (str != null) {
            this.s2.e.setText(qf6.a0(null, null, 2131749100, str));
            this.a4.setEmptyView(this.s2);
            return;
        }
        this.a4.setEmptyView(null);
        this.s2.setVisibility(8);
    }

    @Override
    public final u92 q() {
        return this.p1;
    }

    public final boolean q5(View view) {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer != null) {
            uc(view, slowModeTimer, true);
            return true;
        }
        return false;
    }

    public final void q6(int r29, java.lang.Object... r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.q6(int, java.lang.Object[]):void");
    }

    public final int q7(int i) {
        SparseIntArray sparseIntArray = this.j5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Jd;
            Jd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void q8(wj wjVar, Runnable runnable) {
        if (!this.isFinished) {
            if (wj.n(c3b.u(this.currentAccount, wjVar.a).m()).b < wjVar.b) {
                xj xjVar = wjVar.a;
                if (xjVar == xj.a) {
                    new v4b(getParentActivity(), getResourceProvider(), wjVar.a(), 13, lr4.i(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (xjVar == xj.b) {
                    new onb(getParentActivity(), getResourceProvider(), wjVar, null).show();
                    return;
                } else {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void q9(TLRPC.TL_inlineBotWebView tL_inlineBotWebView) {
        long j;
        TLRPC.User user = this.X1.getAdapter().x0;
        int i = this.currentAccount;
        TLRPC.User user2 = this.f;
        if (user2 != null) {
            j = user2.id;
        } else {
            j = this.e.id;
        }
        x5d b = x5d.b(i, j, user.id, tL_inlineBotWebView.text, tL_inlineBotWebView.url, 1, 0, j7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
            return;
        }
        String E1 = ah7.s1(this.currentAccount).E1(user.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            ah7.s1(this.currentAccount);
            ah7.g5(E1, this);
            return;
        }
        vx0 vx0Var = new vx0(getParentActivity(), getResourceProvider());
        vx0Var.B(false);
        vx0Var.C0 = true;
        vx0Var.m0 = getParentActivity();
        vx0Var.x(this, b);
        vx0Var.show();
    }

    public final void qa(boolean z) {
        CharSequence M0;
        if (!Z7() && !z7()) {
            int i = 0;
            boolean z2 = false;
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.o6;
                    if (i3 >= sparseArrayArr[i2].size()) {
                        break;
                    }
                    u87 u87Var = (u87) sparseArrayArr[i2].valueAt(i3);
                    if (u87Var.D4()) {
                        i = 3;
                    } else if (u87Var.T3()) {
                        if (u87Var.Z3()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (u87Var.A3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            nf2 nf2Var = this.xa;
            if (nf2Var != null && nf2Var.d()) {
                this.xa.setHiddenByScroll(true);
            }
            Bundle j = en4.j(3, "onlySelect", "dialogsType", true);
            j.putInt("messagesCount", this.u6);
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            j.putBoolean("canSelectTopics", true);
            sl3 sl3Var = new sl3(j);
            sl3Var.E2 = this;
            presentFragment(sl3Var);
            return;
        }
        if (Z7()) {
            if (a() > 0) {
                M0 = qf6.M0(2131750486, null);
            } else if (oe2.T(this.e) && !this.e.megagroup) {
                M0 = qf6.M0(2131750488, null);
            } else {
                M0 = qf6.M0(2131750487, null);
            }
        } else {
            M0 = qf6.M0(2131750489, null);
        }
        if (z) {
            gk5 gk5Var = this.z2;
            if (gk5Var == null) {
                int indexOfChild = this.m1.indexOfChild(this.U);
                if (indexOfChild != -1) {
                    gk5Var = x4(310.0f, 1, indexOfChild + 1, false);
                    this.z2 = gk5Var;
                } else {
                    return;
                }
            }
            gk5Var.u(M0);
            this.z2.y(this.actionBar.getActionMode().j(11), true);
            return;
        }
        gk5 gk5Var2 = this.A2;
        if (gk5Var2 == null) {
            int indexOfChild2 = this.m1.indexOfChild(this.U);
            if (indexOfChild2 == -1) {
                return;
            }
            gk5Var2 = x4(310.0f, 3, indexOfChild2 + 1, false);
            this.A2 = gk5Var2;
        }
        gk5Var2.u(M0);
        this.A2.y(this.e1.getForwardButton(), true);
    }

    public final int qb(defpackage.u87 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.qb(u87):int");
    }

    public final void qc(boolean z) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= ah7.s1(this.currentAccount).n4.t2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!ygc.h(this.currentAccount).p() && !ah7.s1(this.currentAccount).N3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = ah7.s1(i3).n4.z3.i;
                } else {
                    d = ah7.s1(i3).n4.A3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new zdc(pl.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    c41 b0 = c41.b0(this);
                    if (z) {
                        i = 2131743441;
                    } else {
                        i = 2131751305;
                    }
                    String M0 = qf6.M0(i, null);
                    if (z) {
                        i2 = 2131743440;
                    } else {
                        i2 = 2131751304;
                    }
                    u31 I = b0.I(2131624207, M0, pl.I2(pl.P2(qf6.M0(i2, null), -1, 2, new km1(this, z, (byte) 1), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void qd() {
        boolean z;
        if (this.y1 == null) {
            return;
        }
        if ((!getMediaDataController().Z0.isEmpty() && this.H3 && !this.G3) || (this.g4 == 7 && this.d4 == 2 && !this.M6.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.y1.e(6, z, true);
        this.y1.e(5, z, true);
        if (z) {
            this.y1.e(1, false, true);
        } else {
            this.U7 = 0;
        }
        this.m1.invalidate();
    }

    @Override
    public final boolean r(final defpackage.sl3 r24, final java.util.ArrayList r25, final java.lang.CharSequence r26, boolean r27, final boolean r28, final int r29, final int r30, defpackage.r5c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.r(sl3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, r5c):boolean");
    }

    public final boolean r5() {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qf6.M0(2131745023, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = pl.U2(qf6.a0("SlowModeHint", null, 2131745024, slowModeTimer));
        a10.u(null, 2131747545, alertDialog$Builder, null);
        return false;
    }

    public final void r6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.r6(int, java.lang.Object[]):void");
    }

    public final int r7(int i) {
        SparseIntArray sparseIntArray = this.i5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Jd;
            Jd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void r8(TLRPC.Document document) {
        this.L4.put(document, 0);
        dda.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, X6(), 0L, j7(), this.y5);
    }

    public final void r9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, final int i, u87 u87Var, int i2, int i3, u87 u87Var2) {
        boolean z;
        int i4;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.MessageReplies messageReplies;
        TLRPC.MessageReplies messageReplies2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && tL_messages_discussionMessage != null) {
            this.id = true;
            this.A0.m1();
            Bundle bundle = new Bundle();
            final long B0 = u87.B0(((u87) arrayList.get(0)).k);
            bundle.putLong("chat_id", -B0);
            bundle.putInt("message_id", Math.max(1, tL_messages_discussionMessage.read_inbox_max_id));
            bundle.putInt("unread_count", tL_messages_discussionMessage.unread_count);
            if (messages_messages != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            cw1 cw1Var = new cw1(bundle);
            cw1Var.Ob(arrayList, chat, tL_messages_getDiscussionMessage.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
            if (i != 0) {
                cw1Var.e8 = i;
            }
            if (u87Var != null && (messageReplies = u87Var.k.replies) != null && (messageReplies2 = cw1Var.m4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (u87Var != null && (tL_messageReactions = u87Var.k.reactions) != null) {
                cw1Var.m4.k.reactions = tL_messageReactions;
            }
            ft6 ft6Var = new ft6(this, new boolean[]{false}, i2, cw1Var, (byte) 12);
            if (messages_messages != null) {
                if (!messages_messages.messages.isEmpty()) {
                    for (int size = messages_messages.messages.size() - 1; size >= 0; size--) {
                        TLRPC.Message message = messages_messages.messages.get(size);
                        int i6 = message.id;
                        i4 = i3;
                        if (i6 > i4 && !message.out) {
                            i5 = i6;
                            break;
                        }
                    }
                }
                i4 = i3;
                final int classGuid = cw1Var.getClassGuid();
                es7.f(this.currentAccount).a(new dr1(this, classGuid, ft6Var, cw1Var), es7.C);
                final int i7 = i4;
                Utilities.d.b(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        cw1 cw1Var2 = cw1.this;
                        ah7 messagesController = cw1Var2.getMessagesController();
                        TLRPC.messages_Messages messages_messages2 = messages_messages;
                        int size2 = messages_messages2.messages.size();
                        int i10 = i;
                        if (i10 > 0) {
                            i8 = i10;
                        } else {
                            i8 = i7;
                        }
                        if (i10 > 0) {
                            i9 = 3;
                        } else {
                            i9 = 2;
                        }
                        int i11 = i9;
                        messagesController.V3(messages_messages2, size2, B0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((u87) a10.g(1, arrayList)).f1(), 1, false, 0, true, cw1Var2.x4, null);
                    }
                });
                return;
            }
            ft6Var.run();
            return;
        }
        this.hd = 0;
        this.id = false;
        this.A0.m1();
        if (u87Var2 != null) {
            va(u87Var2);
        } else if (getParentActivity() != null) {
            c41.b0(this).t(qf6.M0(2131752292, null), this.Da).j();
        }
    }

    public final void ra(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        u87 u87Var;
        y87 y87Var = this.x5;
        if (y87Var != null && this.eb == null) {
            TLRPC.Peer peer = null;
            if (y87Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.Y5;
                CharSequence fieldText = this.a0.getFieldText();
                u87 u87Var2 = this.F5;
                if (u87Var2 == this.m4) {
                    u87Var = null;
                } else {
                    u87Var = u87Var2;
                }
                y87Var.e(i2, webPage, fieldText, u87Var, this.D5, this.H5);
            }
            if (!this.x5.c()) {
                this.Tb = this.a0.o3;
                Context context = this.m1.getContext();
                jm0 jm0Var = this.S8;
                y87 y87Var2 = this.x5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                aw1 aw1Var = this.Da;
                rv1 rv1Var = this.D5;
                if (rv1Var != null && rv1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                mt1 mt1Var = new mt1(this, context, this, jm0Var, y87Var2, user, chat, i3, aw1Var, i, z);
                this.eb = mt1Var;
                this.x5.x = mt1Var;
                TLRPC.ChatFull chatFull = this.s8;
                if (chatFull != null) {
                    peer = chatFull.default_send_as;
                }
                if (peer == null && (tL_channels_sendAsPeers = this.Ga) != null && !tL_channels_sendAsPeers.peers.isEmpty()) {
                    peer = this.Ga.peers.get(0).peer;
                }
                this.eb.setSendAsPeer(peer);
                p5();
                this.m1.addView(this.eb);
                if (this.Tb) {
                    os1 os1Var = this.a0;
                    os1Var.U0 = true;
                    pz1 pz1Var = os1Var.V0;
                    if (pz1Var != null) {
                        pz1Var.s(true);
                    }
                    this.a0.g2();
                    this.S3 = true;
                }
                pl.i3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void rb() {
        sb(false, null);
    }

    public final void rc(boolean z) {
        if (this.R != null) {
            if (!pl.Q1() && !this.v4 && this.f == null) {
                Boolean bool = this.Xb;
                if (bool == null) {
                    bool = Boolean.valueOf(hc6.e(360928));
                    this.Xb = bool;
                }
                if (bool.booleanValue()) {
                    this.Wb = z;
                    return;
                }
            }
            int i = 0;
            if (this.g6 && mka.c()) {
                if (z == this.Wb) {
                    return;
                }
                this.Wb = z;
                FrameLayout frameLayout = this.R;
                if (z) {
                    if (frameLayout.getVisibility() != 0) {
                        this.R.setVisibility(0);
                        this.R.setAlpha(0.0f);
                        this.R.setScaleX(0.3f);
                        this.R.setScaleY(0.3f);
                    }
                    this.R.animate().setListener(null).cancel();
                    this.R.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    return;
                }
                frameLayout.animate().setListener(null).cancel();
                this.R.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new br1(this, (byte) 3)).start();
                return;
            }
            this.Wb = z;
            FrameLayout frameLayout2 = this.R;
            if (!z) {
                i = 4;
            }
            frameLayout2.setVisibility(i);
        }
    }

    public final void rd(String str) {
        if (this.g4 == 7 && !TextUtils.equals(this.J3, str)) {
            d6();
            mc(true);
            this.J3 = str;
            this.I3 = str;
            d5(false);
            J5(true);
            this.f7 = 0L;
            this.C7 = false;
            yi5.a(this.currentAccount).b(this.d4).a();
            this.b4.f();
            this.a4.requestLayout();
            if (this.a4.getLayoutManager() != null) {
                this.a4.getLayoutManager().m0(0);
            }
            pd();
            this.s2.e(true, true);
            N6();
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.o8 = bundle.getString("path");
    }

    @Override
    public final void s() {
        if (!this.x4) {
            if (this.f != null) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.f.id));
                if (X1 != null) {
                    this.f = X1;
                } else {
                    return;
                }
            } else if (this.e != null) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.e.id));
                if (M0 != null) {
                    this.e = M0;
                } else {
                    return;
                }
            }
            sr1 sr1Var = this.p1;
            if (sr1Var != null) {
                sr1Var.b();
            }
        }
    }

    public final void s5(Runnable runnable, wj wjVar, boolean z) {
        if (wjVar != null && z) {
            ko1 ko1Var = new ko1(this, wjVar, runnable, (byte) 1);
            c3b u = c3b.u(this.currentAccount, wjVar.a);
            if (!u.e) {
                u.n(ko1Var, true, true);
                return;
            } else {
                ko1Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void s6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.s6(int, java.lang.Object[]):void");
    }

    public final float s7(float f) {
        cw1 cw1Var = this.Ca;
        if (cw1Var != null) {
            this = cw1Var;
        }
        y02 y02Var = this.b1;
        if (y02Var == null) {
            return 0.0f;
        }
        return y02Var.c(f);
    }

    public final void s8(TLRPC.Document document) {
        this.L4.put(document, 0);
        dda.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, X6(), 0L, j7(), this.y5);
    }

    public final void s9(long j, long j2) {
        uq0.b(this.currentAccount).h(j, j2, false);
        this.Gc = null;
    }

    public final void sa(String str, boolean z) {
        boolean z2;
        ls1 ls1Var;
        r7 r7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                d6();
                gk5 gk5Var = this.K1;
                if (gk5Var != null && gk5Var.W) {
                    gk5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                gk5 gk5Var2 = this.L1;
                if (gk5Var2 != null && gk5Var2.W) {
                    gk5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    pl.f3(new jm1(this, str, (byte) 3), 200L);
                    return;
                }
                this.J3 = str;
                this.I3 = str;
                boolean contains = str.contains("@");
                d5(true);
                if (!this.actionBar.o0) {
                    this.zd.a(true, true);
                    r7 r7Var2 = this.j0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                    q6 q6Var = this.g0;
                    if (q6Var != null) {
                        q6Var.e(8);
                    }
                    ps2 ps2Var = this.f0;
                    if (ps2Var != null) {
                        ps2Var.b(false);
                    }
                    if ((this.s4 == 0 || (i = this.g4) == 3 || i == 8) && (r7Var = this.k0) != null) {
                        r7Var.setVisibility(0);
                    }
                    r7 r7Var3 = this.p0;
                    if (r7Var3 != null && this.ja) {
                        r7Var3.setVisibility(8);
                    }
                    q6 q6Var2 = this.q0;
                    if (q6Var2 != null && this.ka) {
                        q6Var2.e(8);
                    }
                    r7 r7Var4 = this.l0;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(8);
                    }
                    r7 r7Var5 = this.m0;
                    if (r7Var5 != null) {
                        r7Var5.setVisibility(8);
                    }
                    this.r0 = true;
                    nd(0, 0, -1);
                    Oc(false);
                }
                at1 at1Var = this.D1;
                if (at1Var != null && at1Var.F > 0.5f) {
                    at1Var.g(false);
                }
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!oe2.V(this.e) || !oe2.t0(this.e) || this.J3 == null)) {
                    this.G1 = (byte) 0;
                } else {
                    this.G1 = (byte) 2;
                }
                this.k5 = false;
                int i2 = this.d4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    yi5.a(i3).b(3).a();
                } else {
                    yi5 a = yi5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                js1 js1Var = this.F1;
                if (js1Var != null) {
                    js1Var.h.clear();
                }
                r7 r7Var6 = this.k0;
                if (r7Var6 != null) {
                    this.cd = true;
                    r7Var6.G(false);
                    this.cd = false;
                }
                r7 r7Var7 = this.k0;
                if (r7Var7 != null) {
                    r7Var7.setSearchFieldCaption(null);
                    this.k0.P(str, false);
                    this.k0.setSearchFieldHint(qf6.M0(2131745476, null));
                }
                getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, false, this.F3);
                gd(0, true);
                this.s2.e(true, true);
                mc(true);
                ls1 ls1Var2 = this.E1;
                if (ls1Var2 != null) {
                    ls1Var2.b(!contains);
                    pd();
                }
                if ((contains || z) && this.J3 != null && (ls1Var = this.E1) != null) {
                    int currentPosition = ls1Var.a.getCurrentPosition();
                    byte b = this.G1;
                    if (currentPosition != b) {
                        this.E1.a.e(b, b);
                    }
                }
                yi5.a(this.currentAccount).c(this.J3);
                this.I1.f.O(true);
                View currentView = this.F1.getCurrentView();
                if (currentView instanceof kw1) {
                    ((kw1) currentView).a.rd(this.J3);
                }
            }
        }
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        jn1 jn1Var = this.Pa;
        if (jn1Var != null) {
            pl.r(jn1Var);
        }
        os1 os1Var = this.a0;
        if (os1Var != null && this.m1 != null && os1Var.getAdjustPanLayoutHelper() != null && !this.a0.getAdjustPanLayoutHelper().f) {
            this.Oa = this.m1.getKeyboardHeight();
        } else {
            this.Oa = -1;
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.o8;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final void sb(boolean z, jn1 jn1Var) {
        ArrayList arrayList;
        int i;
        if (this.A0.W1) {
            return;
        }
        Ya();
        this.b5 = 0;
        this.jc = 0;
        this.c5 = false;
        this.q9.p(0);
        if (this.W6[0] && this.a8 == 0 && this.M7 == 0) {
            this.y1.d(false);
            if (this.C0.H0() == 0) {
                this.F9 = false;
                dd();
                db();
                Gd(false);
                return;
            }
            this.D0.O();
            nv1 nv1Var = this.lb;
            nv1Var.a = null;
            int i2 = 0;
            while (true) {
                arrayList = this.M6;
                if (i2 >= arrayList.size() || !((u87) arrayList.get(i2)).r4()) {
                    break;
                }
                i2++;
                z = false;
            }
            if (z && arrayList != null && !arrayList.isEmpty() && arrayList.get(i2) != null) {
                long d1 = ((u87) arrayList.get(i2)).d1();
                while (d1 != 0 && (i = i2 + 1) < arrayList.size() && d1 == ((u87) arrayList.get(i)).d1()) {
                    i2 = i;
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                i2 = Math.min(i2, arrayList.size() - 1);
            }
            us1 us1Var = this.q9;
            nv1Var.b = i2;
            nv1Var.d = 0;
            boolean z2 = !z;
            nv1Var.c = z2;
            us1Var.o(i2, 0, z2, true);
            this.F9 = false;
            dd();
            return;
        }
        qd qdVar = this.ic;
        if (qdVar != null) {
            qdVar.dismiss();
        }
        fd(false);
        if (jn1Var != null) {
            jn1Var.run();
        } else {
            hb();
            qd qdVar2 = new qd(3, this.Da, getParentActivity());
            this.ic = qdVar2;
            qdVar2.setOnCancelListener(this.La);
            this.ic.q(1000L);
        }
        this.s9 = this.n6;
        this.u9 = false;
        this.t9 = 0;
        this.v9 = false;
        ArrayList arrayList2 = this.z6;
        arrayList2.clear();
        arrayList2.add(Integer.valueOf(this.n6));
        pl.f3(new jn1(this, (byte) 28), 0L);
    }

    public final void sc() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = qf6.M0(2131752630, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131752631, null);
        alertDialog$Builder.j(qf6.M0(2131746035, null), new gm1(this, (byte) 6));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        showDialog(qdVar);
    }

    public final void sd() {
        os1 os1Var;
        if (this.T != null) {
            this.H0.setBackground(null);
            this.H0.setOnClickListener(null);
            boolean z = true;
            if (this.g4 == 3 && e7() == 2666000) {
                this.H0.setText(qf6.M0(2131753867, null));
                this.T.setVisibility(0);
                this.X1.setVisibility(8);
                this.X1.setTag(null);
                ad();
                wkb wkbVar = this.s1;
                if (wkbVar != null) {
                    wkbVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !oe2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!oe2.p(chat2) && !oe2.u(chat2) && !oe2.s(chat2) && !oe2.v(chat2) && !oe2.l(chat2) && !oe2.o(chat2) && !oe2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!oe2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (oe2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231132).mutate();
                                    int i = wtb.Fi;
                                    mutate.setTint(getThemedColor(i));
                                    this.Q0 = mutate;
                                    this.N0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, pl.M(14.0f), pl.M(14.0f));
                                    qo2 qo2Var = new qo2(null, mutate, pl.M(-6.0f), pl.M(-6.0f));
                                    int M = pl.M(14.0f);
                                    int M2 = pl.M(14.0f);
                                    qo2Var.e = M;
                                    qo2Var.f = M2;
                                    int M3 = pl.M(14.0f);
                                    int M4 = pl.M(14.0f);
                                    qo2Var.h = M3;
                                    qo2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(qf6.M0(2131753566, null)));
                                    spannableStringBuilder.setSpan(new br4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(qo2Var, 1), 0, 1, 33);
                                    TextView textView = this.H0;
                                    int i2 = wtb.i6;
                                    uub.R(textView, wtb.g0(0, wtb.w0(null, i2, false)), null, uub.M(i2), null);
                                    this.H0.setText(spannableStringBuilder);
                                    this.H0.setOnClickListener(new om1(this, (byte) 1));
                                } else {
                                    this.H0.setText(qf6.M0(2131749297, null));
                                }
                            } else {
                                boolean D1 = pl.D1(chat4.banned_rights);
                                TextView textView2 = this.H0;
                                if (D1) {
                                    textView2.setText(qf6.M0(2131745310, null));
                                } else {
                                    textView2.setText(qf6.a0("SendMessageRestricted", null, 2131745311, qf6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.T.setVisibility(0);
                            this.X1.setVisibility(8);
                            this.X1.setTag(null);
                            ad();
                            wkb wkbVar2 = this.s1;
                            if (wkbVar2 != null) {
                                wkbVar2.f();
                            }
                        }
                    }
                }
                U5(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.n1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.H0.setText(qf6.M0(2131751086, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        ep9.q("AwaitingEncryption", null, 2131753742, new Object[]{a10.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.H0);
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.H0.setText(qf6.M0(2131751085, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                        this.a0.setFieldText("");
                        getMediaDataController().F(this.l6, this.s4, false);
                    } else {
                        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                            this.T.setVisibility(4);
                            if (!this.inPreviewMode && !this.ob && this.g4 != 3) {
                                this.a0.setVisibility(0);
                            }
                        }
                        z = false;
                    }
                    i5();
                    R4(false);
                } else {
                    this.T.setVisibility(4);
                    if (this.s1 != null && (os1Var = this.a0) != null && os1Var.K0()) {
                        this.s1.e();
                        return;
                    }
                    return;
                }
            }
            if (this.inPreviewMode) {
                this.T.setVisibility(4);
            }
            if (z) {
                this.a0.M0(false);
                if (getParentActivity() != null) {
                    pl.v1(getParentActivity().getCurrentFocus());
                }
            }
        }
    }

    @Override
    public final void setInMenuMode(boolean z) {
        int i;
        super.setInMenuMode(z);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            r6 w = aVar.w();
            if (this.inMenuMode) {
                i = 8;
            } else {
                i = 0;
            }
            w.setVisibility(i);
        }
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        boolean z2;
        boolean z3;
        xr1 xr1Var;
        u87 u87Var;
        TLRPC.Message message;
        long j;
        ee0 ee0Var;
        float f;
        float f2;
        os1 os1Var;
        int i;
        float f3;
        super.setInPreviewMode(z);
        int i2 = 8;
        boolean z4 = true;
        if (this.f != null && this.q0 != null) {
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.f.id);
            if (Y1 != null && Y1.phone_calls_available) {
                this.ka = !this.inPreviewMode;
                this.q0.e(0);
            } else {
                this.ka = false;
                this.q0.e(8);
            }
        }
        sr1 sr1Var = this.p1;
        float f4 = 0.0f;
        if (sr1Var != null) {
            sr1Var.setOccupyStatusBar(!z);
            sr1 sr1Var2 = this.p1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            sr1Var2.setLayoutParams(sye.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        os1 os1Var2 = this.a0;
        if (os1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            os1Var2.setVisibility(i);
        }
        wkb wkbVar = this.s1;
        if (wkbVar != null) {
            if (this.r5 && !z && ((os1Var = this.a0) == null || !os1Var.o4)) {
                i2 = 0;
            }
            wkbVar.setVisibility(i2);
        }
        gs1 gs1Var = this.X1;
        if (gs1Var != null) {
            ViewPropertyAnimator animate = gs1Var.animate();
            if (!this.a0.o4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(k63.f).start();
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                ee0Var = new ee0(false);
            } else {
                ee0Var = null;
            }
            aVar.setBackButtonDrawable(ee0Var);
            r7 r7Var = this.j0;
            if (r7Var != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                r7Var.setAlpha(f);
            }
            q6 q6Var = this.g0;
            if (q6Var != null) {
                if (!z) {
                    f4 = 1.0f;
                }
                q6Var.i = f4;
                r7 r7Var2 = q6Var.m;
                if (r7Var2 != null) {
                    r7Var2.setAlpha(f4);
                }
            }
        }
        xr1 xr1Var2 = this.A0;
        if (xr1Var2 != null) {
            int childCount = xr1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                xr1Var = this.A0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = xr1Var.getChildAt(i3);
                boolean z5 = childAt instanceof md2;
                if (z5) {
                    u87Var = ((md2) childAt).getMessageObject();
                } else if (childAt instanceof fm1) {
                    u87Var = ((fm1) childAt).getMessageObject();
                } else {
                    u87Var = null;
                }
                if (u87Var != null && (message = u87Var.k) != null && message.media_unread && message.mentioned) {
                    if (!u87.R4(message) && !u87Var.h4()) {
                        int i4 = this.D6 - 1;
                        this.D6 = i4;
                        if (i4 <= 0) {
                            this.D6 = 0;
                            this.E6 = true;
                            lc(false);
                        } else {
                            this.y1.c(2, i4, true);
                        }
                        ah7 messagesController = getMessagesController();
                        int f1 = u87Var.f1();
                        if (oe2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.v3(j, f1, this.l6);
                        u87Var.k.media_unread = false;
                    }
                    if (z5) {
                        md2 md2Var = (md2) childAt;
                        md2Var.setHighlighted(false);
                        md2Var.r3();
                    }
                }
                i3++;
            }
            xr1Var.setItemAnimator(null);
        }
        Oc(false);
        sd();
        is1 is1Var = this.m2;
        if (is1Var != null) {
            if (!z && !this.ob) {
                z3 = true;
            } else {
                z3 = false;
            }
            is1Var.setEnabled(z3);
        }
        is1 is1Var2 = this.o2;
        if (is1Var2 != null) {
            if (!z && !this.ob) {
                z2 = true;
            } else {
                z2 = false;
            }
            is1Var2.setEnabled(z2);
        }
        ot1 ot1Var = this.M2;
        if (ot1Var != null) {
            ot1Var.setEnabled(!isInPreviewMode());
        }
        qu1 qu1Var = this.m1;
        if (qu1Var != null) {
            if (this.inBubbleMode || this.ob || this.inPreviewMode) {
                z4 = false;
            }
            qu1Var.setOccupyStatusBar(z4);
        }
    }

    @Override
    public final boolean t(sl3 sl3Var) {
        return false;
    }

    public final void t5() {
        if (this.O3 != null) {
            return;
        }
        nt1 nt1Var = new nt1(this, getParentActivity(), this, this.Da);
        this.O3 = nt1Var;
        this.m1.addView(nt1Var, 17, sye.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void t6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.t6(int, java.lang.Object[]):void");
    }

    public final float t7(f7c f7cVar) {
        float f;
        j7c j7cVar = this.g2;
        if (j7cVar != null) {
            float M = pl.M(7.0f);
            float h = j7cVar.h(f7cVar);
            if (f7cVar == f7c.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (pl.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void t8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            f5b.n1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.resourceProvider);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
        }
    }

    public final void t9(u87 u87Var, Long l, Runnable runnable) {
        c3b.v(this.currentAccount, false).k0(u87Var, l.longValue(), runnable, false);
    }

    public final boolean ta(String str, md2 md2Var, CharacterStyle characterStyle, int i, int i2) {
        cw1 cw1Var;
        tn1 tn1Var;
        boolean z;
        cw1 cw1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        TLRPC.TL_forumTopic f;
        if (this.e == null || str == null || this.g4 != 0) {
            return false;
        }
        if (md2Var != null && (characterStyle != null || i2 != 1)) {
            cw1Var = this;
            tn1Var = new tn1(cw1Var, i, i2, characterStyle, md2Var);
        } else {
            cw1Var = this;
            tn1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (oe2.K(cw1Var.e, false) != null) {
                try {
                    if (Kd == null) {
                        Kd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        Ld = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = Kd.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (oe2.O(matcher.group(2), cw1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g = om8.g(parse);
                                if (intValue != 0 || intValue2 != 0) {
                                    return false;
                                }
                                if (matcher.group(4) != null) {
                                    i3 = Integer.parseInt(matcher.group(3));
                                    parseInt = Integer.parseInt(matcher.group(4));
                                } else {
                                    parseInt = Integer.parseInt(matcher.group(3));
                                    i3 = 0;
                                }
                                if (oe2.c0(cw1Var.e) && i3 != cw1Var.c()) {
                                    return false;
                                }
                                cw1Var.L7 = true;
                                if (cw1Var.g4 == 2) {
                                    cw1Var.p9.j(parseInt);
                                    cw1Var.finishFragment();
                                    return true;
                                }
                                int U = LaunchActivity.U(parse);
                                cw1Var.R7 = U;
                                if (U >= 0) {
                                    cw1Var.S7 = parseInt;
                                }
                                cw1Var.tb(parseInt, i, true, 0, false, 0, num, g, tn1Var);
                                return true;
                            }
                            cw1Var2 = cw1Var;
                        } catch (Exception e) {
                            e = e;
                            ve4.g(e, true);
                            return z;
                        }
                    } else {
                        cw1Var2 = cw1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = Ld.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (oe2.O(matcher2.group(2), cw1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        cw1Var2.z8 = queryParameter2;
                                        cw1Var2.a5(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            ve4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (oe2.O(lowerCase, cw1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (cw1Var2.g4 == 2) {
                            cw1Var2.p9.j(intValue3);
                            cw1Var2.finishFragment();
                            return true;
                        }
                        cw1Var2.tb(intValue3, i, true, 0, false, 0, null, null, tn1Var);
                        return true;
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
            } else {
                cw1 cw1Var3 = cw1Var;
                try {
                    Pattern pattern = Md;
                    if (pattern == null) {
                        pattern = Pattern.compile("(https://)?t.me/c/([0-9]+)/([0-9]+)/?([0-9]+)?");
                        Md = pattern;
                    }
                    Matcher matcher3 = pattern.matcher(str);
                    if (!matcher3.find(2) || !matcher3.find(3) || matcher3.group(4) != null) {
                        return false;
                    }
                    long parseLong = Long.parseLong(matcher3.group(2));
                    int parseInt2 = Integer.parseInt(matcher3.group(3));
                    if (parseLong != cw1Var3.e.id || parseInt2 == 0) {
                        return false;
                    }
                    Uri parse3 = Uri.parse(str);
                    int intValue6 = Utilities.z(parse3.getQueryParameter("thread")).intValue();
                    int intValue7 = Utilities.z(parse3.getQueryParameter("topic")).intValue();
                    int intValue8 = Utilities.z(parse3.getQueryParameter("comment")).intValue();
                    String queryParameter3 = parse3.getQueryParameter("task");
                    if (queryParameter3 != null) {
                        num2 = Utilities.z(queryParameter3);
                    } else {
                        num2 = null;
                    }
                    byte[] g2 = om8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (oe2.c0(cw1Var3.e) && (f = cw1Var3.getMessagesController().j4.f(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = cw1Var3.r4;
                        if (tL_forumTopic == null || tL_forumTopic.id != f.id) {
                            return false;
                        }
                        return true;
                    }
                    cw1Var3.L7 = true;
                    if (cw1Var3.g4 == 2) {
                        cw1Var3.p9.j(parseInt2);
                        cw1Var3.finishFragment();
                        return true;
                    }
                    cw1Var3.tb(parseInt2, i, true, 0, false, 0, num2, g2, tn1Var);
                    return true;
                } catch (Exception e4) {
                    ve4.g(e4, true);
                    return false;
                }
            }
        } else {
            Uri parse4 = Uri.parse(str.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org"));
            int intValue9 = Utilities.z(parse4.getQueryParameter("post")).intValue();
            long longValue = Utilities.A(parse4.getQueryParameter("channel")).longValue();
            int intValue10 = Utilities.z(parse4.getQueryParameter("thread")).intValue();
            long j = cw1Var.e.id;
            if (longValue != j || intValue9 == 0) {
                return false;
            }
            if (intValue10 != 0) {
                pa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            cw1 cw1Var4 = cw1Var;
            cw1Var4.L7 = true;
            if (cw1Var4.g4 == 2) {
                cw1Var4.p9.j(intValue9);
                cw1Var4.finishFragment();
                return true;
            }
            cw1Var4.tb(intValue9, i, true, 0, false, 0, null, null, tn1Var);
            return true;
        }
    }

    public final void tb(int r26, int r27, boolean r28, int r29, boolean r30, int r31, java.lang.Integer r32, byte[] r33, java.lang.Runnable r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.tb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void tc() {
        String str;
        if (this.zc != null) {
            return;
        }
        if (this.F5 != null) {
            str = getMessagesController().c1(this.F5.S1());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = qf6.M0(2131743450, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = pl.U2(qf6.a0(null, null, 2131743451, str));
        alertDialog$Builder.j(qf6.M0(2131751292, null), new gm1(this, (byte) 15));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new gm1(this, (byte) 16));
        qdVar.setOnDismissListener(new nm1(this, (byte) 7));
        this.zc = alertDialog$Builder.o();
    }

    public final void td() {
        boolean z;
        int i;
        int i2;
        m87 m87Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.o6;
        if (i3 == 0) {
            ArrayList<u87> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    u87 u87Var = (u87) sparseArrayArr[i4].valueAt(i5);
                    if (u87Var.A2()) {
                        p87 u7 = u7(u87Var);
                        if (u7 != null) {
                            m87Var = u7.d(u87Var);
                        } else {
                            m87Var = null;
                        }
                        if (m87Var != null) {
                            if (!m87Var.h) {
                            }
                        }
                    }
                    arrayList.add(u87Var);
                }
            }
            it1 it1Var = this.Qb;
            if (it1Var != null) {
                it1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.Qb.getSelectedReactions().isEmpty();
                z = !isEmpty;
                it1 it1Var2 = this.Qb;
                if (isEmpty) {
                    i2 = 2131745585;
                } else {
                    i2 = 2131745584;
                }
                it1Var2.setHint(qf6.M0(i2, null));
                pl.f3(new mz(this, (byte) 3), 120L);
            } else {
                z = !s99.f(arrayList).isEmpty();
            }
            r7 j = this.actionBar.t(null).j(28);
            if (j != null) {
                if (z) {
                    i = 2131231905;
                } else {
                    i = 2131231907;
                }
                o79 o79Var = j.y;
                if (o79Var != null && j.E != i) {
                    j.E = i;
                    pl.N3(o79Var, i);
                }
            }
        }
        if (this.xa != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                arrayList2.add((u87) sparseArray.valueAt(i6));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i7 = 0; i7 < sparseArray2.size(); i7++) {
                arrayList2.add((u87) sparseArray2.valueAt(i7));
            }
            this.xa.setSelectedMessages(arrayList2);
        }
    }

    public final void u5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Ac > 1000) {
            z = true;
        }
        jn1 jn1Var = this.Bc;
        pl.r(jn1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        pl.f3(jn1Var, j);
    }

    public final void u6(java.lang.Object... r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.u6(java.lang.Object[]):void");
    }

    public final p87 u7(u87 u87Var) {
        if (u87Var.d1() != 0) {
            p87 p87Var = (p87) this.P6.f(u87Var.d1());
            if (p87Var == null || (p87Var.d.size() > 1 && p87Var.d(u87Var) != null)) {
                return p87Var;
            }
            return null;
        }
        return null;
    }

    public final void u8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, TL_iv.RichMessage richMessage, boolean z, ip1 ip1Var) {
        String str4;
        g9c g9cVar;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            no1 no1Var = new no1(this, (byte) 17);
            String[] strArr = p9c.N1;
            if (parentActivity == null) {
                g9cVar = null;
            } else {
                g9c g9cVar2 = new g9c(parentActivity, str, str4, inputPeer, i2, richMessage, no1Var);
                g9cVar2.I0(z);
                g9cVar2.I1 = this;
                g9cVar2.J1 = ip1Var;
                if (getParentActivity() != null) {
                    showDialog(g9cVar2);
                }
                g9cVar = g9cVar2;
            }
            g9cVar.n0 = false;
            M5(false);
            SharedPreferences sharedPreferences = ah7.s1(this.currentAccount).Z3;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = ah7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                zd(true);
            }
        }
    }

    public final void u9(TLRPC.TL_error tL_error, TLRPC.TL_messages_editMessage tL_messages_editMessage) {
        rj.c0(this.currentAccount, tL_error, this, tL_messages_editMessage, new Object[0]);
    }

    public final void ua(u87 u87Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = u87Var.k.peer_id;
        long j = peer.channel_id;
        if (j != 0) {
            bundle.putLong("chat_id", j);
        } else {
            long j2 = peer.chat_id;
            if (j2 != 0) {
                bundle.putLong("chat_id", j2);
            } else {
                long j3 = peer.user_id;
                if (j3 != 0) {
                    bundle.putLong("user_id", j3);
                }
            }
        }
        bundle.putInt("message_id", u87Var.M1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new cw1(bundle));
        }
    }

    public final void ub(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.ub(java.lang.CharSequence, boolean):void");
    }

    public final void uc(View view, CharSequence charSequence, boolean z) {
        gk5 gk5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((gk5Var = this.B2) != null && gk5Var.W)) {
                this.B2.u(pl.U2(qf6.a0("SlowModeHint", null, 2131745024, charSequence)));
                if (z) {
                    this.B2.y(view, true);
                }
            }
        }
    }

    public final void ud() {
        x02 x02Var;
        q6 q6Var;
        os1 os1Var = this.a0;
        if (os1Var != null) {
            if (this.g4 != 1 && !this.v4 && !f8()) {
                x02Var = null;
            } else {
                x02Var = this.y1;
            }
            os1Var.setSideButtonsForAttach(x02Var);
            boolean f8 = f8();
            if (this.Nb != f8) {
                this.Nb = f8;
                r7 r7Var = this.j0;
                if ((r7Var != null && r7Var.getVisibility() == 0) || ((q6Var = this.g0) != null && q6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.o0 && !aVar.B()) {
                        if (this.a0.K0() && TextUtils.isEmpty(this.a0.getSlowModeTimer()) && !f8()) {
                            q6 q6Var2 = this.g0;
                            if (q6Var2 != null) {
                                q6Var2.e(0);
                            }
                            r7 r7Var2 = this.j0;
                            if (r7Var2 != null) {
                                r7Var2.setVisibility(8);
                            }
                            ps2 ps2Var = this.f0;
                            if (ps2Var != null) {
                                ps2Var.b(true);
                            }
                        } else {
                            q6 q6Var3 = this.g0;
                            if (q6Var3 != null) {
                                q6Var3.e(8);
                            }
                            r7 r7Var3 = this.j0;
                            if (r7Var3 != null) {
                                r7Var3.setVisibility(0);
                            }
                            ps2 ps2Var2 = this.f0;
                            if (ps2Var2 != null) {
                                ps2Var2.b(false);
                            }
                        }
                        sr1 sr1Var = this.p1;
                        if (sr1Var != null) {
                            sr1Var.l0 = false;
                        }
                    }
                }
            }
        }
    }

    public final void v5() {
        int t7 = (int) (t7(f7c.c) + this.U.getInputBubbleHeight() + this.w.d() + pl.M(9.0f) + pl.M(7.0f));
        this.Z.setFadeZoneBottom(t7);
        int b = yze.b(pl.M(36.0f) + (this.m1.getMeasuredHeight() - t7), 0, this.m1.getMeasuredHeight());
        int measuredWidth = this.m1.getMeasuredWidth();
        Rect rect = Pd;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.Za, this.A0.getMeasuredWidth(), pl.M(36.0f) + ((this.A0.getMeasuredHeight() - this.ab) - t7));
    }

    public final void v6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        cw1 cw1Var;
        int i2;
        cw1 cw1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && cw1Var2.r5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    cda cdaVar = (cda) arrayList3.get(i3);
                    if (cdaVar.m == null && cdaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((cda) arrayList3.get(0)).d)) {
                    bda b = bda.b(((cda) arrayList3.get(0)).d, cw1Var2.l6, cw1Var2.F5, cw1Var2.m4, null, false, ((cda) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = cw1Var2.X6();
                    dda.B(cw1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                cda cdaVar2 = (cda) arrayList3.get(i4);
                if (cdaVar2.m != null && cdaVar2.k == null) {
                    k5 accountInstance = cw1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = cdaVar2.m;
                    HashMap hashMap = cdaVar2.n;
                    int i5 = i4;
                    dda.R(i, cw1Var2.l6, 0L, cw1Var2.j7(), accountInstance, cw1Var2.D5, cw1Var2.F5, cw1Var2.m4, cw1Var2.X6(), hashMap, botInlineResult, null, cw1Var2, z);
                    arrayList2 = arrayList;
                    cw1Var = cw1Var2;
                    arrayList2.remove(i5);
                    i2 = i5 - 1;
                } else {
                    arrayList2 = arrayList3;
                    cw1Var = cw1Var2;
                    i2 = i4;
                }
                i4 = i2 + 1;
                cw1Var2 = cw1Var;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList4 = arrayList3;
            cw1 cw1Var3 = cw1Var2;
            if (!arrayList4.isEmpty()) {
                cw1Var3.F6(((cda) arrayList4.get(0)).d, ((cda) arrayList4.get(0)).i);
                dda.W(cw1Var3.getAccountInstance(), arrayList4, cw1Var3.l6, cw1Var3.F5, cw1Var3.m4, null, cw1Var3.D5, false, true, cw1Var3.H5, null, z, i, 0, ((cda) arrayList4.get(0)).t, null, cw1Var3.X6(), 0L, false, 0L, cw1Var3.j7(), cw1Var3.y5, null, false);
                E4();
                if (i != 0) {
                    int i6 = this.h4;
                    if (i6 == -1) {
                        this.h4 = 0;
                        i6 = 0;
                    }
                    this.h4 = arrayList.size() + i6;
                    md(true);
                }
            }
        }
    }

    public final float v7(md2 md2Var, float f) {
        int[] iArr = this.Zb;
        md2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void v8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, ip1 ip1Var) {
        String str4;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            p9c.K0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, str, str4, charSequence, z, ip1Var, new no1(this, (byte) 16)).n0 = false;
            M5(false);
            SharedPreferences sharedPreferences = ah7.s1(this.currentAccount).Z3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = ah7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                zd(true);
            }
        }
    }

    public final void v9(TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages) {
        long j;
        es7 f = es7.f(this.currentAccount);
        ArrayList<Integer> arrayList = tL_messages_sendScheduledMessages.id;
        long e = getUserConfig().e();
        long j2 = this.l6;
        if (e == j2) {
            j = 0;
        } else {
            j = -j2;
        }
        Long valueOf = Long.valueOf(j);
        Boolean bool = Boolean.TRUE;
        f.k(es7.v, arrayList, valueOf, bool, bool);
    }

    public final void va(u87 u87Var) {
        if (mhc.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = u87Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                k(messageFwdHeader.saved_from_msg_id, u87Var.f1(), true, 0, true, 0);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = u87Var.k.fwd_from.saved_from_peer;
        long j = peer.channel_id;
        if (j != 0) {
            bundle.putLong("chat_id", j);
        } else {
            long j2 = peer.chat_id;
            if (j2 != 0) {
                bundle.putLong("chat_id", j2);
            } else {
                long j3 = peer.user_id;
                if (j3 != 0) {
                    bundle.putLong("user_id", j3);
                }
            }
        }
        bundle.putInt("message_id", u87Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new cw1(bundle));
        }
    }

    public final void vb(TLRPC.Chat chat, TLRPC.User user) {
        String str;
        this.D3 = user;
        this.E3 = chat;
        if (this.k0 != null && this.X1 != null) {
            if (user == null) {
                if (chat != null) {
                    str = chat.title;
                } else {
                    return;
                }
            } else {
                str = user.first_name;
                if (TextUtils.isEmpty(str)) {
                    str = this.D3.last_name;
                }
            }
            if (str != null) {
                if (str.length() > 10) {
                    str = str.substring(0, 10);
                }
                this.C3 = false;
                String M0 = qf6.M0(2131745479, null);
                SpannableString spannableString = new SpannableString(en4.x(M0, " ", str));
                spannableString.setSpan(new br4(wtb.B8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.k0.setSearchFieldCaption(spannableString);
                this.X1.getAdapter().U(null, 0, null, false, true);
                this.k0.setSearchFieldHint(null);
                this.k0.o();
                iw6 mediaDataController = getMediaDataController();
                this.I3 = "";
                mediaDataController.a2("", this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
            }
        }
    }

    public final void vc(fb7 fb7Var) {
        if (this.H5 == null) {
            return;
        }
        new eb7(getParentActivity(), this.currentAccount, this.l6, fb7Var, this, getResourceProvider(), 0, new im1(this, (byte) 8)).show();
    }

    public final void vd(boolean z, boolean z2) {
        boolean z3;
        u87 u87Var;
        bvc bvcVar;
        if (this.fragmentView != null && !this.I5) {
            int childCount = this.A0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof fm1) {
                        fm1 fm1Var = (fm1) childAt;
                        u87 messageObject = fm1Var.getMessageObject();
                        if (this.e8 != Integer.MAX_VALUE && messageObject != null && messageObject.f1() == this.e8 && fm1Var.V()) {
                            dvc dvcVar = fm1Var.J0;
                            if (!dvcVar.h0 && (dvcVar.e0 == 0 || (bvcVar = dvcVar.d0) == null || bvcVar.c())) {
                                dvcVar.e();
                                bvc bvcVar2 = dvcVar.d0;
                                bvcVar2.v = 600L;
                                bvcVar2.b = -1L;
                                bvcVar2.c = -1L;
                                dvcVar.e0 = SystemClock.elapsedRealtime();
                                dvcVar.f0 = false;
                                dvcVar.a.invalidate();
                            }
                        }
                    }
                    if (childAt instanceof md2) {
                        md2 md2Var = (md2) childAt;
                        u87 messageObject2 = md2Var.getMessageObject();
                        if (this.K8 != null && ((messageObject2.h4() || u87.L4(messageObject2.k)) && !messageObject2.T4() && MediaController.z().H(messageObject2))) {
                            ImageReceiver photoImage = md2Var.getPhotoImage();
                            this.K8.setTranslationX(md2Var.getX() + photoImage.L0);
                            this.K8.setTranslationY((this.A0.getY() + ((md2Var.getY() + md2Var.getPaddingTop()) + photoImage.M0)) - this.K8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.K8.getLayoutParams();
                            boolean h4 = messageObject2.h4();
                            rs1 rs1Var = this.K8;
                            if (h4) {
                                rs1Var.setTag(2131296593, null);
                                if (layoutParams.width != pl.d3(e8(), T7()) || layoutParams.height != pl.d3(e8(), T7())) {
                                    int d3 = pl.d3(e8(), T7());
                                    layoutParams.height = d3;
                                    layoutParams.width = d3;
                                    this.M8.setResizeMode(0);
                                    this.K8.setLayoutParams(layoutParams);
                                }
                                float d32 = (pl.d3(e8(), T7()) + (pl.x << 1)) / pl.d3(e8(), T7());
                                float d33 = md2Var.getPhotoImage().N0 / pl.d3(e8(), T7());
                                if (this.K8.getScaleX() != d33) {
                                    this.K8.invalidate();
                                    this.fragmentView.invalidate();
                                }
                                this.K8.setPivotX(0.0f);
                                this.K8.setPivotY(0.0f);
                                this.K8.setScaleX(d33);
                                this.K8.setScaleY(d33);
                                this.N8.setScaleX(d32);
                                this.N8.setScaleY(d32);
                            } else {
                                rs1Var.setTag(2131296593, photoImage);
                                if (layoutParams.width != photoImage.N0 || layoutParams.height != photoImage.O0) {
                                    this.M8.setResizeMode(3);
                                    layoutParams.width = (int) photoImage.N0;
                                    layoutParams.height = (int) photoImage.O0;
                                    this.K8.setLayoutParams(layoutParams);
                                }
                                this.N8.setScaleX(1.0f);
                                this.N8.setScaleY(1.0f);
                            }
                            this.fragmentView.invalidate();
                            this.K8.invalidate();
                            z3 = true;
                        }
                    }
                    i++;
                } else {
                    z3 = false;
                    break;
                }
            }
            if (z && this.K8 != null && (u87Var = MediaController.z().v0) != null && u87Var.T == 0) {
                if (!z3) {
                    if (this.B3 && u87.L4(u87Var.k)) {
                        MediaController.z().m(true, true, false, false);
                        return;
                    }
                    this.K8.setTranslationY((-pl.d3(e8(), T7())) - 100);
                    this.fragmentView.invalidate();
                    if (u87Var.h4() || u87.L4(u87Var.k)) {
                        if (!this.B3 && MediaController.z().I0 == null) {
                            if (z2) {
                                k(u87Var.f1(), 0, false, 0, true, 0);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m0(false);
                        return;
                    }
                    return;
                }
                MediaController.z().m0(true);
                if (!u87Var.h4() && !this.O8) {
                    this.A0.invalidate();
                }
            }
        }
    }

    public final void w5() {
        int i;
        if (this.p1 != null) {
            float actionModeFactor = (1.0f - this.zd.e) * (1.0f - this.actionBar.getActionModeFactor());
            float T1 = pl.T1(0.95f, 1.0f, actionModeFactor);
            this.p1.setScaleX(T1);
            this.p1.setScaleY(T1);
            this.p1.setAlpha(actionModeFactor);
            sr1 sr1Var = this.p1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            sr1Var.setVisibility(i);
        }
    }

    public final void w6(View view) {
        x6(view, false);
    }

    public final float w7(md2 md2Var, float f) {
        int[] iArr = this.Zb;
        md2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void w8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, ip1 ip1Var) {
        String str3;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            p9c.K0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, strArr[0], str3, charSequence, z, ip1Var, new no1(this, (byte) 15)).n0 = false;
            M5(false);
            SharedPreferences sharedPreferences = ah7.s1(this.currentAccount).Z3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = ah7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                zd(true);
            }
        }
    }

    public final void w9() {
        if (!q5(this.a0.getSendButton())) {
            if (getMediaController().H(this.v5)) {
                getMediaController().m(true, true, false, false);
            }
            TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = new TLRPC.TL_messages_sendScheduledMessages();
            tL_messages_sendScheduledMessages.peer = getMessagesController().j1(this.l6);
            if (this.w5 != null) {
                for (int i = 0; i < this.w5.d.size(); i++) {
                    tL_messages_sendScheduledMessages.id.add(Integer.valueOf(((u87) this.w5.d.get(i)).f1()));
                }
            } else {
                tL_messages_sendScheduledMessages.id.add(Integer.valueOf(this.v5.f1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_sendScheduledMessages, new yl(this, tL_messages_sendScheduledMessages, (byte) 16));
        }
    }

    public final boolean wa(md2 md2Var, u87 u87Var) {
        md2 md2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean l1;
        tm m;
        Bitmap m2;
        if (md2Var == null) {
            int childCount = this.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof md2) {
                    md2Var2 = (md2) childAt;
                    if (md2Var2.getMessageObject().T(u87Var)) {
                        break;
                    }
                }
            }
        }
        md2Var2 = md2Var;
        if (u87.L4(u87Var.k)) {
            Eb(u87Var, true);
        }
        if (u87.L4(u87Var.k) && !u87Var.E2(true) && mka.w0 && u87Var.B() && !vh3.B(u87.B0(u87Var.k)) && !u87Var.z0 && !u87Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            qe4 fileLoader = getFileLoader();
            TLRPC.Document F0 = u87Var.F0();
            fileLoader.getClass();
            qe4.K.b(new ex2(fileLoader, F0, u87Var, (byte) 26));
        }
        PhotoViewer.r0().T1(null, this, this.Da);
        u87 u87Var2 = MediaController.z().v0;
        if (md2Var2 != null && u87Var2 != null && u87.L4(u87Var2.k)) {
            getFileLoader().e0(u87Var2.F0(), false);
            if (u87Var2.T(u87Var) && (m = md2Var2.getPhotoImage().m()) != null && this.N8 != null && this.K8.getTag() != null && (m2 = m.m()) != null) {
                try {
                    Bitmap bitmap = this.N8.getBitmap(m2.getWidth(), m2.getHeight());
                    new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    ve4.g(th, true);
                }
            }
            MediaController.z().m(true, true, false, u87Var2.T(u87Var));
        }
        if (this.g4 == 1 && (u87.L4(u87Var.k) || u87Var.D == 1)) {
            PhotoViewer.r0().k4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.M6.size();
            for (int i2 = 0; i2 < size; i2++) {
                u87 u87Var3 = (u87) this.M6.get(i2);
                if (u87.L4(u87Var3.k) || u87Var3.D == 1) {
                    arrayList.add(0, u87Var3);
                }
            }
            l1 = PhotoViewer.r0().n1(arrayList, arrayList.indexOf(u87Var), this.l6, 0L, c(), this.fb);
        } else {
            PhotoViewer r0 = PhotoViewer.r0();
            if (u87Var.D != 0) {
                j = this.l6;
                j2 = this.d7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            l1 = r0.l1(u87Var, this, j, j2, j3, this.fb);
            if (!l1 && z) {
                getFileLoader().g(u87Var.F0());
            }
        }
        G7(false);
        MediaController.z().w0 = null;
        return l1;
    }

    public final void wb(View view, u87 u87Var, s99 s99Var, View view2, float f, float f2, ga9 ga9Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        ga9 ga9Var2;
        String str;
        TLRPC.Document e;
        u87 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        hg0 hg0Var;
        e1b e1bVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!W7() && u87Var != null) {
            if (getMessagesController().x2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (ga9Var != null && ga9Var.a) {
                M5(true);
                if (view == null) {
                    hg0Var = L6(u87Var.f1(), true);
                } else {
                    hg0Var = view;
                }
                String str2 = "";
                if (z2) {
                    if (hg0Var != null) {
                        try {
                            hg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    TLRPC.Message message2 = u87Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -v2b.b(u87Var).a;
                    TLRPC.ChatFull N0 = getMessagesController().N0(j);
                    if (N0 != null && !N0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
                        c41 b0 = c41.b0(this);
                        if (M0 != null) {
                            str2 = M0.title;
                        }
                        b0.Q(2131624223, 36, pl.U2(qf6.a0(null, null, 2131744673, str2))).k(true);
                        return;
                    }
                    a3b a3bVar = c3b.v(this.currentAccount, false).B;
                    if (a3bVar != null) {
                        a3bVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.l6;
                    if (N0 != null && !N0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    w5b w5bVar = new w5b(parentActivity, i3, j2, this, u87Var, arrayList, z6, false, 0L, this.Da);
                    u87Var.f1();
                    w5bVar.L1 = this;
                    w5bVar.M1 = hg0Var;
                    w5bVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -v2b.b(u87Var).a;
                TLRPC.ChatFull N02 = getMessagesController().N0(j3);
                if (N02 != null && !N02.paid_reactions_available) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j3));
                    c41 b02 = c41.b0(this);
                    if (M02 != null) {
                        str2 = M02.title;
                    }
                    b02.Q(2131624223, 36, pl.U2(qf6.a0(null, null, 2131744673, str2))).k(true);
                    return;
                }
                a3b c0 = c3b.v(this.currentAccount, false).c0(u87Var, this, 1L, true, true, null);
                if (c0 != null && (hg0Var instanceof hg0)) {
                    if (this.pd == null) {
                        this.pd = new e1b(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        e1bVar = null;
                    } else {
                        ViewParent parent = this.pd.getParent();
                        e1b e1bVar2 = this.pd;
                        if (parent != layoutContainer) {
                            pl.D2(e1bVar2);
                            layoutContainer.addView(this.pd, sye.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(e1bVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.pd.bringToFront();
                        }
                        e1bVar = this.pd;
                    }
                    e1bVar.setMessageCell((hg0) hg0Var);
                    c0.o = e1bVar;
                    e1bVar.J = false;
                    e1bVar.b(1.0f, null);
                    hg0Var.getLocationInWindow(new int[2]);
                    e1bVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (hg0Var instanceof md2) {
                        i = ((md2) hg0Var).W;
                    } else {
                        i = 0;
                    }
                    e1bVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = u87Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new dq8((e) this, 24, true).show();
            } else {
                if (u87Var.x2() && ga9Var != null) {
                    for (int i4 = 0; i4 < u87Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = u87Var.k.reactions.results.get(i4);
                        if (ga9Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !oe2.V(chat) && !oe2.w(26, this.e)) {
                    zt2.v(null, 2131745304, c41.b0(this), 2131624007, 36);
                    return;
                }
                ca9.b(false);
                int size = u87Var.y0().size();
                boolean I5 = u87Var.I5(ga9Var, z2);
                int f1 = u87Var.f1();
                long d1 = u87Var.d1();
                bm6 bm6Var = this.P6;
                if (bm6Var.f(d1) != null && (b = ((p87) bm6Var.f(u87Var.d1())).b(9)) != null) {
                    f1 = b.f1();
                }
                int i5 = f1;
                if (I5) {
                    hg0 L6 = L6(i5, true);
                    if (!mka.r1 && L6 != null && ga9Var != null && !getUserConfig().p() && size == 1) {
                        mka.B(true);
                        long j4 = ga9Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(i7).r.get(ga9Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = em.e(i7, j4);
                        }
                        if (e != null) {
                            u31 q = c41.b0(this).q(e, qf6.M0(2131752175, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (s99Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        ca9.d(this, s99Var, L6, view2, f, f2, ga9Var, i8, i2);
                    }
                }
                if (I5 && ga9Var != null && (str = ga9Var.f) != null) {
                    pl.i2(qf6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(u87Var.y0());
                dda sendMessagesHelper = getSendMessagesHelper();
                if (I5) {
                    ga9Var2 = ga9Var;
                } else {
                    ga9Var2 = null;
                }
                ar1 ar1Var = new ar1(this, z4, z, i5, I5, s99Var, f, f2, ga9Var, u87Var);
                this.bd = ar1Var;
                sendMessagesHelper.r0(u87Var, arrayList2, ga9Var2, z2, z3, this, ar1Var);
                if (z || z4) {
                    Yc(u87Var, true);
                    this.bd.run();
                }
                if (!z4) {
                    pl.f3(this.bd, 50L);
                }
            }
        }
    }

    public final void wc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.Qb == null) {
            it1 it1Var = new it1(this, this, getParentActivity(), this.currentAccount, this.Da);
            this.Qb = it1Var;
            it1Var.setPadding(pl.M(4.0f), pl.M(24.0f), pl.M(4.0f), pl.M(0.0f));
            this.Qb.setDelegate(new jt1(this));
            this.Qb.setTop(true);
            int i2 = 0;
            this.Qb.setClipChildren(false);
            this.Qb.setClipToPadding(false);
            this.Qb.setVisibility(0);
            it1 it1Var2 = this.Qb;
            if (it1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745585;
            } else {
                i = 2131745584;
            }
            it1Var2.setHint(qf6.M0(i, null));
            this.m1.addView(this.Qb, sye.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.Qb.m(null, null, true);
            this.Qb.setTranslationY(-pl.M(12.0f));
            this.Qb.setScaleY(0.4f);
            this.Qb.setScaleX(0.4f);
            this.Qb.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(k63.h).start();
            td();
            it1 it1Var3 = this.Qb;
            float f = this.V9;
            at1 at1Var = this.D1;
            if (at1Var != null) {
                i2 = at1Var.getCurrentHeight();
            }
            it1Var3.setTranslationY(f + i2);
        }
    }

    public final void wd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.wd(boolean):void");
    }

    public final gk5 x4(float f, int i, int i2, boolean z) {
        long j;
        gk5 gk5Var = new gk5(getParentActivity(), i);
        gk5Var.q(true);
        gk5Var.h = pl.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        gk5Var.d = j;
        gk5Var.U = true;
        gk5Var.e = true;
        gk5Var.j(z);
        gk5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        gk5Var.v0 = pl.M(4.0f);
        gk5Var.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        gk5Var.l(this.L);
        FrameLayout.LayoutParams e = sye.e(-1, 150, 55);
        qu1 qu1Var = this.m1;
        if (i2 >= 0) {
            qu1Var.addView(gk5Var, i2, e);
            return gk5Var;
        }
        qu1Var.addView(gk5Var, e);
        return gk5Var;
    }

    public final void x5() {
        boolean z;
        js1 js1Var;
        if (this.Ca != null) {
            return;
        }
        int i = 0;
        if (this.yd.e >= 1.0f && ((js1Var = this.F1) == null || js1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        jsa jsaVar = this.m1.M;
        if (!z) {
            i = 4;
        }
        jsaVar.setVisibility(i);
    }

    public final void x6(View view, boolean z) {
        boolean z2;
        Nb(view);
        if (view != this.y1) {
            z2 = true;
        } else {
            z2 = false;
        }
        y6(z, z2, 0.2f);
    }

    public final void x7(boolean z) {
        int i;
        int i2;
        if (this.g4 == 7) {
            yi5 a = yi5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.K3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            xi5 b = a.b(this.d4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                es7.f(a.a).k(es7.I0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((u87) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        iw6 mediaDataController = getMediaDataController();
        long j = this.l6;
        long j2 = this.d7;
        int i6 = this.classGuid;
        boolean z2 = this.pb;
        if (!z ? z2 : !z2) {
            i = 1;
        } else {
            i = 2;
        }
        mediaDataController.a2(null, j, j2, i6, i, this.s4, false, this.D3, this.E3, true, this.F3);
        mc(false);
    }

    public final void x8() {
        TLRPC.UserFull userFull;
        boolean z;
        if (getParentActivity() != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                if (oe2.j(chat) && !this.e.monoforum) {
                    z = true;
                }
                z = false;
            } else {
                if (this.h == null && (userFull = this.t8) != null) {
                    z = userFull.can_pin_message;
                }
                z = false;
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                String M0 = qf6.M0(2131743481, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131743482, null);
                alertDialog$Builder.j(qf6.M0(2131743483, null), new gm1(this, (byte) 21));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                showDialog(qdVar);
            } else if (!this.V4.isEmpty()) {
                ah7.s1(this.currentAccount).Z3.edit().putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
                gd(0, true);
            }
        }
    }

    public final void x9(p87 p87Var, u87 u87Var, int i, int i2) {
        if (p87Var != null) {
            ArrayList arrayList = p87Var.d;
            if (!arrayList.isEmpty()) {
                dda.B(this.currentAccount).t((u87) arrayList.get(0), this, i, i2);
                return;
            }
        }
        dda.B(this.currentAccount).t(u87Var, this, i, i2);
    }

    public final void xa(boolean z) {
        so5 so5Var;
        int i;
        if (getParentActivity() != null && (so5Var = this.parentLayout) != null && so5Var.getLastFragment() == this && !this.V4.isEmpty()) {
            Bundle bundle = new Bundle();
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                bundle.putLong("chat_id", chat.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            cw1 cw1Var = new cw1(bundle);
            cw1Var.V4 = new ArrayList(this.V4);
            cw1Var.X4 = new HashMap(this.X4);
            int size = this.V4.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.V4.get(i2);
                u87 u87Var = (u87) this.X4.get(num);
                u87 u87Var2 = (u87) this.G6[0].get(num.intValue());
                if (u87Var == null) {
                    u87Var = u87Var2;
                } else if (u87Var2 != null) {
                    u87Var.z0 = u87Var2.z0;
                    u87Var.y0 = u87Var2.y0;
                }
                if (u87Var != null) {
                    cw1Var.X4.put(num, u87Var);
                    cw1Var.hd();
                }
            }
            cw1Var.d5 = this.d5;
            if (this.x4) {
                i = this.V4.size();
            } else {
                i = this.e5;
            }
            cw1Var.e5 = i;
            cw1Var.g5 = this.g5;
            cw1Var.t8 = this.t8;
            cw1Var.s8 = this.s8;
            cw1Var.p9 = new st1(this, cw1Var);
            if (z) {
                presentFragmentAsPreview(cw1Var);
                p5();
                return;
            }
            presentFragment(cw1Var, false);
        }
    }

    public final void xb() {
        p17[] p17VarArr;
        fw1 fw1Var;
        ew1 ew1Var;
        nw1[] nw1VarArr;
        aw1 aw1Var = this.Da;
        if (aw1Var != null) {
            aw1Var.s();
        }
        mr1 mr1Var = this.y;
        if (mr1Var != null) {
            mr1Var.d();
        }
        mr1 mr1Var2 = this.x;
        if (mr1Var2 != null) {
            mr1Var2.d();
        }
        mr1 mr1Var3 = this.E;
        if (mr1Var3 != null) {
            mr1Var3.d();
        }
        os1 os1Var = this.a0;
        if (os1Var != null) {
            os1Var.updateColors();
        }
        e51 e51Var = this.Y1;
        if (e51Var != null) {
            e51Var.O();
        }
        xr1 xr1Var = this.A0;
        if (xr1Var != null) {
            int childCount = xr1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof md2) {
                    ((md2) childAt).B0(0);
                } else if (childAt instanceof fm1) {
                    ((fm1) childAt).setInvalidateColors(true);
                }
            }
        }
        m8 m8Var = this.i9;
        if (m8Var != null && m8Var.getContentView() != null) {
            View contentView = this.i9.getContentView();
            int themedColor = getThemedColor(wtb.G8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        mj8 mj8Var = this.O2;
        if (mj8Var != null) {
            mj8Var.d();
        }
        ps1 ps1Var = this.b0;
        if (ps1Var != null && ps1Var.getEditView() != null) {
            for (nw1 nw1Var : this.b0.getEditView().a) {
                if (nw1Var != null) {
                    nw1Var.d();
                }
            }
        }
        r7 r7Var = this.j0;
        if (r7Var != null) {
            r7Var.V();
        }
        is1 is1Var = this.m2;
        if (is1Var != null) {
            is1Var.updateColors();
        }
        sr1 sr1Var = this.p1;
        if (sr1Var != null) {
            sr1Var.updateColors();
        }
        qu1 qu1Var = this.m1;
        if (qu1Var != null) {
            qu1Var.N();
            jsa jsaVar = this.m1.M;
            if (jsaVar != null) {
                jsaVar.invalidate();
            }
        }
        y02 y02Var = this.b1;
        if (y02Var != null) {
            hm0 hm0Var = y02Var.s;
            if (hm0Var != null) {
                hm0Var.updateColors();
            }
            wtb.w0(null, wtb.d6, false);
            y02Var.invalidate();
        }
        wkb wkbVar = this.s1;
        if (wkbVar != null) {
            wkbVar.updateColors();
        }
        sr1 sr1Var2 = this.p1;
        if (sr1Var2 != null && sr1Var2.getTimeItem() != null) {
            this.p1.getTimeItem().invalidate();
        }
        pb2 pb2Var = this.U;
        if (pb2Var != null) {
            pb2Var.updateColors();
        }
        x02 x02Var = this.y1;
        if (x02Var != null) {
            for (p17 p17Var : x02Var.e) {
                if (p17Var != null && (ew1Var = (fw1Var = (fw1) p17Var.b).b) != null) {
                    ew1Var.updateColors();
                    fw1Var.invalidate();
                }
            }
        }
        ss1 ss1Var = this.d1;
        if (ss1Var != null) {
            ss1Var.updateColors();
        }
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((hm0) it.next()).updateColors();
        }
        this.m1.invalidate();
        Iterator it2 = this.F.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void xc(u87 u87Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().E2(u87.B0(u87Var.k))) {
            TLRPC.Message message = u87Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = u87Var.B2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = u87Var.v;
                    if (u87Var.B2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = u87Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && mka.H <= 2 && !this.H9 && this.I9 <= this.a0.getTop() - pl.M(60.0f)) {
                    this.H9 = true;
                    SharedPreferences.Editor edit = ah7.e1().edit();
                    int i = mka.H + 1;
                    mka.H = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.G9 == null) {
                        ut1 ut1Var = new ut1(this, this.Da, getParentActivity());
                        this.G9 = ut1Var;
                        this.m1.addView(ut1Var, sye.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.G9.c();
                }
            }
        }
    }

    public final void xd() {
        yd(false);
    }

    @Override
    public final boolean y() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final void y4(u87 u87Var, Integer num) {
        u87 u87Var2 = u87Var.C;
        if (u87Var2 != null) {
            int f1 = u87Var2.f1();
            SparseArray sparseArray = this.I6;
            ArrayList arrayList = (ArrayList) sparseArray.get(f1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(f1, arrayList);
            }
            int f12 = u87Var.f1();
            if (!arrayList.contains(Integer.valueOf(f12))) {
                arrayList.add(Integer.valueOf(f12));
            }
            if (num.intValue() != 0) {
                arrayList.remove(num);
            }
        }
    }

    public final void y5() {
        float f;
        ty1 ty1Var;
        float inputBubbleHeight = this.U.getInputBubbleHeight() + pl.M(15.0f) + t7(f7c.c) + this.w.d();
        os1 os1Var = this.a0;
        if (os1Var != null && (ty1Var = os1Var.n0) != null) {
            ty1Var.setTranslationY(-inputBubbleHeight);
        }
        gs1 gs1Var = this.X1;
        if (gs1Var != null) {
            if (gs1Var.g()) {
                f = pl.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            gs1Var.setTranslationY(f);
        }
    }

    public final void y6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        x02 x02Var;
        md2 md2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.b9;
        if (view instanceof md2) {
            md2 md2Var2 = (md2) view;
            md2Var2.setInvalidatesParent(z3);
            if (z3) {
                ib(md2Var2);
            }
        }
        this.m1.invalidate();
        this.A0.invalidate();
        AnimatorSet animatorSet = this.h9;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.h9.cancel();
        }
        this.h9 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float max = Math.max(this.Z8, f);
        float f2 = 1.0f;
        if (z3) {
            this.c9 = 1.0f;
            this.d9 = 0.0f;
            ValueAnimator valueAnimator = this.ad;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a9 = true;
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
            if (z) {
                wz9.d(new sm1(this, (byte) 1));
            }
        } else {
            float f3 = this.Z8;
            this.d9 = f3 / max;
            this.a9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new sn1(this, max, (byte) 0));
        if ((!z3 || z2) && (x02Var = this.y1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(x02Var, property, f2));
        }
        this.h9.playTogether(arrayList);
        this.h9.setInterpolator(k63.h);
        this.h9.setDuration(320L);
        View view2 = this.b9;
        if (view2 instanceof md2) {
            md2Var = (md2) view2;
        } else {
            md2Var = null;
        }
        this.h9.addListener(new dx(this, z3, md2Var, (byte) 1));
        if (this.b9 != null && this.c9 <= 0.0f) {
            Nb(null);
        }
        this.h9.start();
    }

    public final void y7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.y7():void");
    }

    public final void y8() {
        if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 5) {
            if (!this.Uc) {
                this.Uc = true;
                ah7 messagesController = getMessagesController();
                long j = this.l6;
                sm1 sm1Var = new sm1(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_messages_reportNotSpam tL_messages_reportNotSpam = new TLRPC.TL_messages_reportNotSpam();
                TLRPC.InputPeer j1 = messagesController.j1(j);
                tL_messages_reportNotSpam.peer = j1;
                if (j1 instanceof TLRPC.TL_inputPeerEmpty) {
                    sm1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tL_messages_reportNotSpam, new qc7(messagesController, j, sm1Var, (byte) 9));
                    return;
                }
            }
            return;
        }
        int i = 0;
        if (this.b2) {
            getMessagesController().b(0, 0, this.l6);
            i6();
            this.N3.j(23, this.l6, null);
            SharedPreferences.Editor edit = ah7.s1(this.currentAccount).Z3.edit();
            edit.putBoolean("dialog_bar_archived" + this.l6, false);
            edit.putBoolean("dialog_bar_block" + this.l6, false);
            edit.putBoolean("dialog_bar_report" + this.l6, false);
            edit.commit();
            zd(false);
            fu7 notificationsController = getNotificationsController();
            long j2 = this.l6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = fu7.p(j2, c, false);
            SharedPreferences.Editor remove = edit2.remove("notify2_" + p);
            remove.remove("custom_" + p);
            notificationsController.getMessagesStorage().H1(j2, 0L);
            TLRPC.Dialog dialog = (TLRPC.Dialog) notificationsController.getMessagesController().T.f(j2);
            if (dialog != null) {
                dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            }
            edit2.commit();
            notificationsController.getNotificationsController().c0(j2, c, true);
        } else if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 4) {
            TLRPC.ChatFull chatFull = this.s8;
            if (chatFull != null && chatFull.participants != null) {
                bm6 bm6Var = new bm6();
                while (true) {
                    int size = this.s8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.s8;
                    if (i < size) {
                        bm6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        ix5 ix5Var = new ix5(getParentActivity(), this.currentAccount, bm6Var, this.s8.id, this, this.Da);
                        ix5Var.b2 = new gm1(this, (byte) 19);
                        ix5Var.show();
                        return;
                    }
                }
            }
        } else if (this.a2.getTag() != null) {
            Sb(1, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.f.id);
            bundle.putBoolean("addContact", true);
            zv2 zv2Var = new zv2(bundle);
            zv2Var.P = new gm1(this, (byte) 20);
            presentFragment(zv2Var);
        }
    }

    public final void y9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, p pVar) {
        try {
            bm6 bm6Var = new bm6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new u87(this.currentAccount, tL_message, false, false));
            bm6Var.k(vh3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().O1().k.c(bm6Var, new lk1(bm6Var, pVar, (byte) 16), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void ya(long j) {
        int i;
        boolean z;
        wy9 wy9Var;
        if (j != e7()) {
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            kb();
            this.x5 = null;
            this.M7 = 0;
            this.F7 = -1;
            this.C7 = false;
            this.D7 = true;
            this.z6.clear();
            if (j != 0) {
                i = 3;
            } else {
                i = 0;
            }
            this.g4 = i;
            this.s4 = j;
            if (i == 3) {
                xy9 F1 = getMessagesController().F1();
                long c = c();
                ArrayList arrayList = F1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        wy9Var = (wy9) arrayList.get(i2);
                        if (wy9Var.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        wy9Var = null;
                        break;
                    }
                }
                if (wy9Var != null && !wy9Var.i) {
                    F1.f(c, null);
                }
            }
            N6();
            wd(true);
            sr1 sr1Var = this.p1;
            if (sr1Var != null) {
                sr1Var.n(true);
                this.p1.b();
            }
            l6c l6cVar = this.n0;
            if (l6cVar != null) {
                l6cVar.setCurrentTopic(j);
                l6c l6cVar2 = this.n0;
                if (this.j0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                l6cVar2.setMenuAvailable(z);
            }
            zd(true);
            Oc(true);
            E7(true);
            D7(true);
            os1 os1Var = this.a0;
            if (os1Var != null) {
                os1Var.M0(false);
                this.a0.x2(true);
            }
            H4(true, true);
            tv1 tv1Var = this.nd;
            if (tv1Var != null && this.actionBar.o0) {
                tv1Var.k(null);
            }
        }
    }

    public final void yb(TLRPC.Document document) {
        String V;
        if (document == null || (V = u87.V(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = V.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        bda b = bda.b(V, this.l6, this.F5, this.m4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = X6();
        dda.B(this.currentAccount).q0(b);
        E4();
    }

    public final void yc(boolean z, boolean z2) {
        os1 os1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.H2 != null) && this.g4 == 0 && (os1Var = this.a0) != null && os1Var.getAudioVideoButtonContainer() != null && this.a0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                gk5 gk5Var = this.H2;
                if (gk5Var == null) {
                    int indexOfChild = this.m1.indexOfChild(this.U);
                    if (indexOfChild != -1) {
                        gk5Var = x4(310.0f, 3, indexOfChild + 1, false);
                        this.H2 = gk5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    gk5Var.f(true);
                    return;
                }
                if (this.a0.T2) {
                    if (z2) {
                        i = 2131749036;
                    } else {
                        i = 2131749038;
                    }
                    gk5Var.u(qf6.M0(i, null));
                } else {
                    gk5Var.u(qf6.M0(2131749037, null));
                }
                this.H2.y(this.a0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void yd(boolean z) {
        Drawable mutate;
        Drawable drawable;
        p7 p7Var;
        if (this.p1 != null) {
            int i = this.g4;
            if (i == 0 || i == 8) {
                boolean p2 = getMessagesController().p2(this.l6, c(), null);
                if (z) {
                    p2 = !p2;
                }
                this.R0 = null;
                if (!oe2.e0(this.currentAccount, this.e) && !oe2.f0(this.currentAccount, this.f)) {
                    if (!mhc.B(this.f) && ((!j8() || this.x4) && p2)) {
                        mutate = getThemedDrawable("drawableMuteIcon");
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231949).mutate();
                    int i2 = wtb.H6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.R0 = mutate;
                    this.O0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null) {
                        drawable = this.p1.c(vh3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !mhc.D(user)) {
                            drawable = this.p1.c(vh3.c(this.f));
                        } else {
                            drawable = null;
                        }
                    }
                }
                this.p1.j(drawable, mutate);
                if (!z && (p7Var = this.t1) != null) {
                    byte b = p7Var.m;
                    if (p2) {
                        if (b != 8) {
                            p7Var.m = (byte) 8;
                            View view = p7Var.j;
                            if (view instanceof a8) {
                                ((a8) view).getRightIcon().setVisibility(p7Var.m);
                            }
                        }
                        this.t1.d(qf6.M0(2131743488, null));
                        this.t1.b(2131232264);
                    } else {
                        if (b != 0) {
                            p7Var.m = (byte) 0;
                            View view2 = p7Var.j;
                            if (view2 instanceof a8) {
                                ((a8) view2).getRightIcon().setVisibility(p7Var.m);
                            }
                        }
                        boolean q2 = getMessagesController().q2(this.l6, c());
                        p7 p7Var2 = this.t1;
                        if (q2) {
                            p7Var2.d(qf6.M0(2131748057, null));
                            this.t1.b(2131232420);
                        } else {
                            p7Var2.d(qf6.M0(2131748057, null));
                            this.t1.b(2131232374);
                        }
                    }
                }
                fe2 fe2Var = this.x1;
                if (fe2Var != null) {
                    fe2Var.e(this.l6, c(), null);
                }
            }
        }
    }

    @Override
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void z4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.z4():void");
    }

    public final void z5() {
        float d;
        boolean z;
        if (this.A0 != null) {
            if (this.ob && this.Ca == null) {
                d = pl.n;
            } else {
                d = this.w.d() + t7(f7c.c) + pl.M(16.0f) + this.ab + this.sd;
            }
            int i = (int) this.R9;
            j7c j7cVar = this.g2;
            if (j7cVar != null) {
                j7cVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            if9 if9Var = this.z0;
            if (!this.A0.W1 && this.yb == 0) {
                z = true;
            } else {
                z = false;
            }
            xr1 xr1Var = (xr1) if9Var.b;
            int i2 = (int) d;
            int paddingTop = xr1Var.getPaddingTop();
            int paddingBottom = xr1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = xr1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = xr1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        pl.K(xr1Var, new he(if9Var, i3, (byte) 26));
                    }
                }
                xr1Var.setPadding(xr1Var.getPaddingLeft(), i, xr1Var.getPaddingRight(), i2);
            }
            u02 u02Var = this.c4;
            if (u02Var != null) {
                RectF rectF = u02Var.b;
                rectF.set(t7(f7c.b), i - this.I, 0.0f, d - this.ab);
                u02Var.c.set(rectF.left, rectF.top, u02Var.getMeasuredWidth() - rectF.right, u02Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void z6(Runnable runnable) {
        es7.f(this.currentAccount).d(runnable);
    }

    public final boolean z7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.o6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    u87 u87Var = (u87) sparseArrayArr[i].valueAt(i2);
                    if (u87Var != null && (message = u87Var.k) != null && message.noforwards) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void z8(Integer num, Boolean bool) {
        TLRPC.TL_forumTopic tL_forumTopic;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic2;
        cw1 cw1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic f;
        if (num.intValue() != c()) {
            this.md = false;
            zm1 zm1Var = this.Gc;
            if (zm1Var != null) {
                pl.r(zm1Var);
                this.Gc.run();
                this.Gc = null;
            }
            lw1 lw1Var = this.Jc;
            if (lw1Var != null && num.intValue() == 0) {
                lw1Var.b(0, 0L);
            }
            j7c j7cVar = this.g2;
            long intValue = num.intValue();
            ArrayList l = ah7.s1(j7cVar.e).j4.l(-j7cVar.f);
            if (l != null) {
                int size = l.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = l.get(i3);
                    i3++;
                    tL_forumTopic = (TLRPC.TL_forumTopic) obj;
                    if (tL_forumTopic.id == intValue) {
                        break;
                    }
                }
            }
            tL_forumTopic = null;
            if (tL_forumTopic == null) {
                message = null;
            } else {
                message = tL_forumTopic.topicStartMessage;
            }
            if (message == null && tL_forumTopic != null && (f = getMessagesController().j4.f(-a(), tL_forumTopic.id)) != null) {
                message = f.topicStartMessage;
                tL_forumTopic2 = f;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null || num.intValue() == 0) {
                this.Pb = SystemClock.uptimeMillis();
                this.H7 = bool.booleanValue();
                if (num.intValue() == 0) {
                    nb(c());
                } else if (c() == 0) {
                    nb(num.intValue());
                } else {
                    this.F7 = -1;
                }
                getConnectionsManager().cancelRequestsForGuid(this.classGuid);
                getMessagesStorage().k(this.classGuid);
                this.classGuid = ConnectionsManager.generateClassGuid();
                kb();
                this.x5 = null;
                this.M7 = 0;
                this.C7 = false;
                this.D7 = true;
                this.Z7 = true;
                this.a8 = 0;
                this.c8 = null;
                this.z6.clear();
                this.c = false;
                if (message != null && num.intValue() != 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new u87(getCurrentAccount(), message, false, false));
                    cw1Var = this;
                    cw1Var.Ob(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                } else {
                    cw1Var = this;
                    cw1Var.r4 = null;
                    cw1Var.p4 = null;
                    cw1Var.m4 = null;
                    cw1Var.F5 = null;
                    cw1Var.A4 = 0;
                    cw1Var.B4 = 0;
                    cw1Var.C4 = 0;
                    cw1Var.s4 = 0L;
                    cw1Var.t4 = 0;
                    cw1Var.u4 = null;
                    cw1Var.x4 = false;
                    cw1Var.v4 = false;
                }
                lu1 lu1Var = cw1Var.D0;
                if (lu1Var != null) {
                    if (lu1Var.J >= 0 && !lu1Var.I()) {
                        lu1 lu1Var2 = cw1Var.D0;
                        lu1Var2.s(lu1Var2.J);
                    } else {
                        lu1 lu1Var3 = cw1Var.D0;
                        if (lu1Var3.J < 0 && lu1Var3.I()) {
                            cw1Var.D0.i(0);
                        }
                    }
                    cw1Var.D0.O();
                }
                cw1Var.N6();
                cw1Var.wd(true);
                cw1Var.p1.n(true);
                if (tL_forumTopic2 != null) {
                    cw1Var.Cd();
                } else {
                    cw1Var.p1.b();
                }
                cw1Var.g2.setCurrentTopic(cw1Var.c());
                cw1Var.zd(true);
                cw1Var.Oc(true);
                cw1Var.getMessagesController().Y4(-cw1Var.a(), cw1Var.c());
                cw1Var.Za();
                cw1Var.E7(true);
                cw1Var.D7(true);
                cw1Var.H4(true, true);
                if (cw1Var.a0 != null) {
                    if (!mhc.w(cw1Var.f)) {
                        cw1Var.a0.M0(false);
                    }
                    cw1Var.a0.x2(true);
                }
                if (tL_forumTopic2 != null) {
                    cw1Var.getMessagesController().j4.k(cw1Var.l6, tL_forumTopic2.id);
                    i = tL_forumTopic2.unread_reactions_count;
                } else {
                    i = 0;
                }
                cw1Var.A1 = i;
                if (tL_forumTopic2 != null) {
                    i2 = tL_forumTopic2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                cw1Var.B1 = i2;
                cw1Var.jd(false);
                cw1Var.id(false);
                cw1Var.Ad();
                tv1 tv1Var = cw1Var.nd;
                if (tv1Var != null && cw1Var.actionBar.o0) {
                    tv1Var.k(null);
                }
                if (mhc.w(cw1Var.f)) {
                    cw1Var.getMediaDataController().L0(oj7.a(cw1Var.l6, num.intValue()), true);
                }
            }
        }
    }

    public final void z9() {
        ah7 messagesController = getMessagesController();
        long j = this.l6;
        long j2 = this.d7;
        int i = this.classGuid;
        int i2 = this.g4;
        long j3 = this.s4;
        int i3 = this.C4;
        int i4 = this.n6;
        this.n6 = i4 + 1;
        messagesController.g3(j, j2, false, 30, 0, 0, true, 0, i, 0, i2, j3, i3, i4, this.x4);
    }

    public final void za(int i, boolean z) {
        so5 so5Var = this.parentLayout;
        if (so5Var != null && so5Var.getLastFragment() == this) {
            Bundle bundle = new Bundle();
            TLRPC.EncryptedChat encryptedChat = this.h;
            if (encryptedChat != null) {
                bundle.putInt("enc_id", encryptedChat.id);
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null) {
                    bundle.putLong("chat_id", chat.id);
                } else {
                    bundle.putLong("user_id", this.f.id);
                }
            }
            bundle.putInt("chatMode", 1);
            if (z) {
                bundle.putInt("converting_toast_from", i);
                bundle.putBoolean("converting_toast", true);
            }
            cw1 cw1Var = new cw1(bundle);
            if (this.x4) {
                lr4.a(cw1Var, oj7.a(a(), c()));
            }
            cw1Var.p9 = new tr1(this);
            presentFragment(cw1Var, false);
        }
    }

    public final void zb(TLRPC.BotInlineResult botInlineResult, boolean z, int i, long j) {
        long j2;
        String str;
        gs1 gs1Var = this.X1;
        if (gs1Var == null) {
            return;
        }
        TLRPC.User user = gs1Var.getAdapter().x0;
        if (user != null) {
            j2 = user.id;
        } else {
            j2 = 0;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("id", botInlineResult.id);
        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
        hashMap.put("bot", String.valueOf(j2));
        TLRPC.User user2 = this.X1.getAdapter().x0;
        if (user2 == null) {
            str = "";
        } else {
            str = user2.username;
        }
        hashMap.put("bot_name", str);
        k5 accountInstance = getAccountInstance();
        long j3 = this.l6;
        u87 u87Var = this.F5;
        u87 u87Var2 = this.m4;
        dda.R(i, j3, j, j7(), accountInstance, this.D5, u87Var, u87Var2, X6(), hashMap, botInlineResult, null, this, z);
        this.a0.setFieldText("");
        D7(false);
        getMediaDataController().w0(j2, false);
    }

    public final boolean zc(u87 u87Var) {
        if (this.g4 == 0 && u87Var != null && u87Var.b5()) {
            return true;
        }
        return false;
    }

    public final void zd(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw1.zd(boolean):void");
    }

    @Override
    public final void T() {
    }

    public void ka(boolean z) {
    }
}
