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
public class gw1 extends e implements ut7, rl3, hh6, x42, q02, ho4, hv5, wa4 {
    public static int Md = 22;
    public static float Nd = 1.4f;
    public static int Od = 10;
    public static Pattern Pd;
    public static Pattern Qd;
    public static Pattern Rd;
    public static final int[] Sd = {yt7.x, yt7.y, yt7.z, yt7.A, yt7.b0, yt7.E0, yt7.v0, yt7.Y0, yt7.g1, yt7.V1, yt7.F, yt7.s, yt7.W, yt7.G0, yt7.H0, yt7.E4, yt7.j3, yt7.u4, yt7.K};
    public static boolean Td = false;
    public static final Rect Ud = new Rect();
    public cs1 A0;
    public int A1;
    public uk5 A2;
    public boolean A3;
    public int A4;
    public f97 A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public boolean A9;
    public jg2 Aa;
    public k97 Ab;
    public rz Ac;
    public final in0 Ad;
    public es1 B0;
    public int B1;
    public uk5 B2;
    public boolean B3;
    public int B4;
    public f97 B5;
    public int B6;
    public int B7;
    public boolean B8;
    public float B9;
    public ew1 Ba;
    public boolean Bb;
    public boolean Bc;
    public final in0 Bd;
    public fs1 C0;
    public z31 C1;
    public uk5 C2;
    public boolean C3;
    public int C4;
    public k97 C5;
    public int C6;
    public boolean C7;
    public String C8;
    public float C9;
    public gw1 Ca;
    public boolean Cb;
    public boolean Cc;
    public final in0 Cd;
    public pu1 D0;
    public ft1 D1;
    public uk5 D2;
    public TLRPC.User D3;
    public bn1 D4;
    public vv1 D5;
    public int D6;
    public boolean D7;
    public String D8;
    public VelocityTracker D9;
    public ew1 Da;
    public int Db;
    public final RectF Dc;
    public final in0 Dd;
    public rr1 E;
    public ys1 E0;
    public qs1 E1;
    public qd2 E2;
    public TLRPC.Chat E3;
    public final SparseArray E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public k97 E8;
    public boolean E9;
    public v02 Ea;
    public int Eb;
    public wd Ec;
    public final in0 Ed;
    public final qf9 F;
    public boolean F0;
    public os1 F1;
    public int F2;
    public wb9 F3;
    public final ArrayList F4;
    public k97 F5;
    public final ArrayList F6;
    public int F7;
    public k97 F8;
    public boolean F9;
    public final ae2 Fa;
    public int Fb;
    public long Fc;
    public final in0 Fd;
    public final qf9 G;
    public db6 G0;
    public byte G1;
    public int G2;
    public boolean G3;
    public int G4;
    public int G5;
    public final SparseArray[] G6;
    public int G7;
    public int G8;
    public yt1 G9;
    public TLRPC.TL_channels_sendAsPeers Ga;
    public boolean Gb;
    public final nn1 Gc;
    public final ktf Gd;
    public final at3 H;
    public TextView H0;
    public boolean H1;
    public uk5 H2;
    public boolean H3;
    public boolean H4;
    public k97 H5;
    public final SparseArray H6;
    public boolean H7;
    public boolean H8;
    public boolean H9;
    public TL_account.resolvedBusinessChatLinks Ha;
    public xz0 Hb;
    public int Hc;
    public final Rect Hd;
    public final int I;
    public iy0 I0;
    public fj5 I1;
    public uk5 I2;
    public String I3;
    public boolean I4;
    public boolean I5;
    public final SparseArray I6;
    public nn1 I7;
    public boolean I8;
    public float I9;
    public boolean Ia;
    public nd4 Ib;
    public boolean Ic;
    public final List Id;
    public final q35 J;
    public RadialProgressView J0;
    public wd J1;
    public uk5 J2;
    public String J3;
    public int J4;
    public boolean J5;
    public final HashMap J6;
    public String J7;
    public String J8;
    public ms1 J9;
    public boolean Ja;
    public zfa Jb;
    public Pattern Jc;
    public boolean Jd;
    public final q35 K;
    public int K0;
    public uk5 K1;
    public wuc K2;
    public int K3;
    public final ArrayList K4;
    public boolean K5;
    public final SparseArray K6;
    public boolean K7;
    public ws1 K8;
    public qd2 K9;
    public float Ka;
    public boolean Kb;
    public k97 Kc;
    public rn8 Kd;
    public nm0 L;
    public int L0;
    public uk5 L1;
    public View L2;
    public int L3;
    public final HashMap L4;
    public boolean L5;
    public final qm6 L6;
    public boolean L7;
    public qd2 L8;
    public xm4 L9;
    public final gt0 La;
    public int Lb;
    public en1 Lc;
    public final Rect Ld;
    public nm0 M;
    public int M0;
    public uk5 M1;
    public st1 M2;
    public int M3;
    public k97 M4;
    public int M5;
    public final ArrayList M6;
    public int M7;
    public ay M8;
    public boolean M9;
    public final jt1 Ma;
    public int Mb;
    public ArrayList Mc;
    public final r35 N;
    public int N0;
    public uk5 N1;
    public e91 N2;
    public UndoView N3;
    public int N4;
    public boolean N5;
    public final SparseArray N6;
    public int N7;
    public TextureView N8;
    public boolean N9;
    public int Na;
    public boolean Nb;
    public final fj2 Nc;
    public nm0 O;
    public int O0;
    public uk5 O1;
    public bl8 O2;
    public rt1 O3;
    public int O4;
    public TLRPC.PhotoSize O5;
    public final qm6 O6;
    public int O7;
    public boolean O8;
    public ValueAnimator O9;
    public int Oa;
    public boolean Ob;
    public final pw1 Oc;
    public wd P;
    public Drawable P0;
    public uk5 P1;
    public boolean P2;
    public z31 P3;
    public final ArrayList P4;
    public TLRPC.PhotoSize P5;
    public final qm6 P6;
    public int P7;
    private Path P8;
    public ValueAnimator P9;
    public nn1 Pa;
    public qm6 Pb;
    public boolean Pc;
    public boolean Q;
    public Drawable Q0;
    public eu1 Q1;
    public final gf0[] Q2;
    public boolean Q3;
    public nn1 Q4;
    public TLObject Q5;
    public final int[] Q6;
    public int Q7;
    public final nn1 Q8;
    public boolean Q9;
    public boolean Qa;
    public qm6 Qb;
    public boolean Qc;
    public FrameLayout R;
    public Drawable R0;
    public float R1;
    public final fw1[] R2;
    public int R3;
    public boolean R4;
    public int R5;
    public final int[] R6;
    public int R7;
    public final m35 R8;
    public float R9;
    public boolean Ra;
    public boolean Rb;
    public boolean Rc;
    public e91 S;
    public boolean S0;
    public TL_stories.TL_premium_boostsStatus S1;
    public final tta[] S2;
    public boolean S3;
    public boolean S4;
    public boolean S5;
    public final int[] S6;
    public int S7;
    public nm0 S8;
    public float S9;
    public long Sa;
    public boolean Sb;
    public long Sc;
    public ws1 T;
    public int T0;
    public di1 T1;
    public final uv1[] T2;
    public k54 T3;
    public boolean T4;
    public boolean T5;
    public final int[] T6;
    public boolean T7;
    public Bitmap T8;
    public int T9;
    public int Ta;
    public Paint Tb;
    public boolean Tc;
    public tb2 U;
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
    public long Ub;
    public boolean Uc;
    public View V;
    public final Set V0;
    public rz V1;
    public int V2;
    public k97 V3;
    public ArrayList V4;
    public TLRPC.PhotoSize V5;
    public final boolean[] V6;
    public boolean V7;
    public Paint V8;
    public float V9;
    public ct1 Va;
    public mt1 Vb;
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
    public et1 Wa;
    public boolean Wb;
    public boolean Wc;
    public FrameLayout X;
    public boolean X0;
    public ls1 X1;
    public boolean X2;
    public k97 X3;
    public HashMap X4;
    public int X5;
    public boolean X6;
    public boolean X7;
    public Paint X8;
    public float X9;
    public boolean Xa;
    public boolean Xb;
    public boolean Xc;
    public final k3d Y;
    public uk5 Y0;
    public j51 Y1;
    public ImageView Y2;
    public k97 Y3;
    public final SparseArray Y4;
    public TLRPC.WebPage Y5;
    public boolean Y6;
    public boolean Y7;
    public final Paint Y8;
    public float Y9;
    public float Ya;
    public boolean Yb;
    public TextView Yc;
    public p02 Z;
    public uk5 Z0;
    public m7 Z1;
    public RadialProgressView Z2;
    public ld Z3;
    public int Z4;
    public ArrayList Z5;
    public boolean Z6;
    public boolean Z7;
    public float Z8;
    public float Z9;
    public int Za;
    public ArrayList Zb;
    public boolean Zc;
    public int a;
    public ts1 a0;
    public uk5 a1;
    public TextView a2;
    public ImageView a3;
    public xu a4;
    public final int[] a5;
    public String a6;
    public boolean a7;
    public int a8;
    public boolean a9;
    public TLRPC.Document aa;
    public int ab;
    public ValueAnimator ac;
    public boolean ad;
    public boolean b;
    public us1 b0;
    public c12 b1;
    public boolean b2;
    public AnimatorSet b3;
    public uh7 b4;
    public int b5;
    public dw4 b6;
    public int b7;
    public boolean b8;
    public View b9;
    public boolean ba;
    public f27 bb;
    public boolean bc;
    public yy bd;
    public boolean c;
    public ld c0;
    public boolean c1;
    public TextView c2;
    public FrameLayout c3;
    public y02 c4;
    public boolean c5;
    public TLRPC.ChatInvite c6;
    public int c7;
    public k97 c8;
    public float c9;
    public boolean ca;
    public ValueAnimator cb;
    public Boolean cc;
    public int cd;
    public boolean d;
    public int d0;
    public xs1 d1;
    public TextView d2;
    public bt1 d3;
    public int d4;
    public int d5;
    public no1 d6;
    public long d7;
    public k97 d8;
    public float d9;
    public long da;
    public float db;
    public boolean dc;
    public TLRPC.DraftMessage dd;
    public TLRPC.Chat e;
    public r7 e0;
    public hw1 e1;
    public gt1 e2;
    public TextView e3;
    public TL_account.TL_businessChatLink e4;
    public int e5;
    public final LongSparseIntArray e6;
    public boolean e7;
    public int e8;
    public Integer e9;
    public int ea;
    public qt1 eb;
    public final int[] ec;
    public boolean ed;
    public TLRPC.User f;
    public ts2 f0;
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
    public final zt1 fb;
    public qd2 fc;
    public ValueAnimator fd;
    public r6 g0;
    public LinearLayout g1;
    public d9c g2;
    public ws1 g3;
    public int g4;
    public boolean g5;
    public boolean g6;
    public final ArrayList g7;
    public boolean g8;
    public boolean g9;
    public int ga;
    public final fu1 gb;
    public qd2 gc;
    public fr1 gd;
    public TLRPC.EncryptedChat h;
    public r7 h0;
    public sb2 h1;
    public b51 h2;
    public ImageView h3;
    public int h4;
    public AnimatorSet h5;
    public long h6;
    public final Paint h7;
    public long h8;
    public AnimatorSet h9;
    public int ha;
    public ArrayList hb;
    public int hc;
    public boolean hd;
    public r7 i0;
    public dr1 i1;
    public db6 i2;
    public ImageView i3;
    public boolean i4;
    public final SparseIntArray i5;
    public boolean i6;
    public final Paint i7;
    public String i8;
    public o8 i9;
    public boolean ia;
    public final sq1 ib;
    public boolean ic;
    public int id;
    public t7 j0;
    public f89 j1;
    public ImageView j2;
    public ao j3;
    public String j4;
    public final SparseIntArray j5;
    public boolean j6;
    public final ColorMatrix j7;
    public Integer j8;
    public boolean j9;
    public boolean ja;
    public final xq1 jb;
    public int jc;
    public int jd;
    public t7 k0;
    public w51 k1;
    public qp0 k2;
    public ao k3;
    public byte[] k4;
    public boolean k5;
    public boolean k6;
    public final i87 k7;
    public byte[] k8;
    public int k9;
    public boolean ka;
    public final qr1 kb;
    public HashMap kc;
    public int kd;
    public t7 l0;
    public wqc l1;
    public TextView l2;
    public ao l3;
    public String l4;
    public boolean l5;
    public long l6;
    public final j87 l7;
    public int l8;
    public int l9;
    public l87 la;
    public final rv1 lb;
    public nn1 lc;
    public int ld;
    public t7 m0;
    public uu1 m1;
    public ns1 m2;
    public ks1 m3;
    public k97 m4;
    public boolean m5;
    public Long m6;
    public long m7;
    public int m8;
    public c8[] m9;
    public float ma;
    public final nn1 mb;
    public byte mc;
    public int md;
    public boolean n;
    public f8c n0;
    public aa2 n1;
    public FrameLayout n2;
    public js1 n3;
    public k97 n4;
    public boolean n5;
    public int n6;
    public int n7;
    public rz n8;
    public c8 n9;
    public float na;
    public final nn1 nb;
    public wd nc;
    public boolean nd;
    public r7 o0;
    public final ArrayList o1;
    public ns1 o2;
    public km1 o3;
    public boolean o4;
    public boolean o5;
    public final SparseArray[] o6;
    public int o7;
    public String o8;
    public final rs1 o9;
    public ve2 oa;
    public boolean ob;
    public int oc;
    public long od;
    public t7 p0;
    public xr1 p1;
    public FrameLayout p2;
    public short p3;
    public ArrayList p4;
    public boolean p5;
    public final SparseArray[] p6;
    public final Matrix p7;
    public qe2 p8;
    public qu1 p9;
    public Animator pa;
    public boolean pb;
    public int pc;
    public TLRPC.TL_messages_discussionMessage pd;
    public r6 q0;
    public ao q1;
    public TextView q2;
    public r q3;
    public k97 q4;
    public long q5;
    public final SparseArray[] q6;
    public LinearGradient q7;
    public boolean q8;
    public zs1 q9;
    public boolean qa;
    public long qb;
    public boolean qc;
    public TLRPC.messages_Messages qd;
    public long r;
    public boolean r0;
    public bp1 r1;
    public wn4 r2;
    public View r3;
    public TLRPC.TL_forumTopic r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public boolean r8;
    public int r9;
    public boolean ra;
    public z00 rb;
    public boolean rc;
    public boolean rd;
    public final HashMap s;
    public RadialProgressView s0;
    public rmb s1;
    public pab s2;
    public boolean s3;
    public long s4;
    public boolean s5;
    public int s6;
    public int s7;
    public TLRPC.ChatFull s8;
    public int s9;
    public gw1 sa;
    public z31 sb;
    public boolean sc;
    public xv1 sd;
    public r7 t0;
    public r7 t1;
    public uk5 t2;
    public boolean t3;
    public int t4;
    public boolean t5;
    public int t6;
    public final Paint t7;
    public TLRPC.UserFull t8;
    public int t9;
    public float ta;
    public boolean tb;
    public int tc;
    public qv1 td;
    public r7 u0;
    public r7 u1;
    public uk5 u2;
    public boolean u3;
    public TLRPC.Chat u4;
    public k97 u5;
    public int u6;
    public final Matrix u7;
    public vz8 u8;
    public boolean u9;
    public AnimatorSet ua;
    public boolean ub;
    public int uc;
    public a3b ud;
    public r7 v0;
    public r7 v1;
    public uk5 v2;
    public AnimatorSet v3;
    public boolean v4;
    public k97 v5;
    public int v6;
    public LinearGradient v7;
    public mz8 v8;
    public boolean v9;
    public final bt1 va;
    public boolean vb;
    public int vc;
    public boolean vd;
    public final uy w;
    public r7 w0;
    public r7 w1;
    public boolean w2;
    public ValueAnimator w3;
    public boolean w4;
    public f97 w5;
    public int w6;
    public boolean w7;
    public final qm6 w8;
    public vu1 w9;
    public l89 wa;
    public String wb;
    public CharacterStyle wc;
    public boolean wd;
    public rr1 x;
    public ClippingImageView x0;
    public je2 x1;
    public uk5 x2;
    public float x3;
    public boolean x4;
    public o97 x5;
    public int x6;
    public boolean x7;
    public String x8;
    public View x9;
    public rf2 xa;
    public String xb;
    public String xc;
    public float xd;
    public rr1 y;
    public avb y0;
    public b12 y1;
    public boolean y2;
    public boolean y3;
    public boolean y4;
    public wb7 y5;
    public int y6;
    public byte y7;
    public long y8;
    public boolean y9;
    public n5a ya;
    public boolean yb;
    public p11 yc;
    public float yd;
    public v35 z0;
    public boolean z1;
    public uk5 z2;
    public boolean z3;
    public boolean z4;
    public k97 z5;
    public final ArrayList z6;
    public boolean z7;
    public String z8;
    public boolean z9;
    public boolean za;
    public final nn1 zb;
    public boolean zc;
    public final in0 zd;

    public gw1(Bundle bundle) {
        super(bundle);
        nm0 nm0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new uy(this, new nn1(this, (byte) 4), (byte) 1);
        qf9 qf9Var = new qf9(0, false);
        this.F = qf9Var;
        qf9 qf9Var2 = new qf9(0, false);
        this.G = qf9Var2;
        this.Y = new k3d();
        this.K0 = svb.Hi;
        this.T0 = -1;
        this.U0 = Collections.newSetFromMap(new WeakHashMap());
        this.V0 = Collections.newSetFromMap(new WeakHashMap());
        this.o1 = new ArrayList();
        this.Q2 = new gf0[2];
        this.R2 = new fw1[2];
        this.S2 = new tta[2];
        this.T2 = new uv1[2];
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
        this.L6 = new qm6();
        this.M6 = new ArrayList();
        this.N6 = new SparseArray();
        this.O6 = new qm6();
        this.P6 = new qm6();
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
        this.k7 = new i87();
        this.l7 = new j87(0, false, false, new ud(this, (byte) 2));
        this.p7 = new Matrix();
        Paint paint = new Paint(1);
        this.t7 = paint;
        this.u7 = new Matrix();
        this.F7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.M(1.0f));
        this.Q7 = Integer.MAX_VALUE;
        this.R7 = -1;
        this.Z7 = true;
        this.e8 = Integer.MAX_VALUE;
        this.l8 = -1;
        this.m8 = -10000;
        this.w8 = new qm6();
        this.Q8 = new nn1(this, (byte) 5);
        m35 m35Var = new m35();
        this.R8 = m35Var;
        this.S8 = new nm0(m35Var, m35Var, m35Var);
        this.Y8 = new Paint(1);
        this.Z8 = 0.0f;
        this.c9 = 1.0f;
        this.d9 = 0.0f;
        this.j9 = true;
        this.o9 = new rs1(this);
        this.M9 = true;
        this.va = new bt1(this, (byte) 0);
        this.Fa = new ae2(this);
        this.La = new gt0(this, (byte) 2);
        this.Ma = new jt1(this);
        this.Oa = -1;
        this.fb = new zt1(this);
        this.gb = new fu1(this);
        this.ib = new sq1(this);
        this.jb = new xq1(this);
        this.kb = new qr1(this);
        this.lb = new rv1(this);
        this.mb = new nn1(this, (byte) 12);
        this.nb = new nn1(this, (byte) 15);
        this.zb = new nn1(this, (byte) 17);
        this.Eb = Integer.MIN_VALUE;
        this.ec = new int[2];
        this.Dc = new RectF();
        this.Gc = new nn1(this, (byte) 18);
        this.Nc = new fj2((byte) 10);
        this.Oc = new Object();
        this.hd = false;
        n63 n63Var = n63.h;
        this.zd = new in0(0, this, n63Var, 320L, false);
        this.Ad = new in0(1, this, n63Var, 520L, false);
        this.Bd = new in0(2, this, n63Var, 520L, false);
        this.Cd = new in0(3, this, n63Var, 320L, false);
        this.Dd = new in0(4, this, n63Var, 320L, false);
        this.Ed = new in0(5, this, n63Var, 320L, false);
        this.Fd = new in0(6, this, n63Var, 320L, false);
        this.Gd = new ktf(new nn1(this, (byte) 22));
        Rect rect = new Rect();
        this.Hd = rect;
        this.Id = Collections.singletonList(rect);
        this.Ld = new Rect();
        ?? obj = new Object();
        this.N = obj;
        if (Build.VERSION.SDK_INT >= 31 && fma.f()) {
            at3 at3Var = new at3(false);
            this.H = at3Var;
            this.I = Math.max(0, ul.M(48.0f) - Math.min(ul.n, ul.m));
            q35 q35Var = new q35(obj);
            this.K = q35Var;
            q35Var.d = at3Var;
            q35Var.e = -3;
            q35Var.f = obj;
            nm0 nm0Var2 = new nm0(q35Var, q35Var, q35Var);
            this.M = nm0Var2;
            nm0Var2.k = true;
            if (wc6.e(262144)) {
                q35 q35Var2 = new q35(obj);
                this.J = q35Var2;
                q35Var2.d = at3Var;
                q35Var2.e = -2;
                q35Var2.f = obj;
                nm0Var = new nm0(q35Var2, q35Var2, q35Var2);
                this.L = nm0Var;
                nm0Var.k = true;
            } else {
                this.J = null;
                nm0Var = this.M;
                this.L = nm0Var;
            }
        } else {
            this.H = null;
            this.I = 0;
            this.J = null;
            this.K = null;
            nm0Var = new nm0(obj, obj, obj);
            this.L = nm0Var;
            this.M = new nm0(obj, obj, obj);
        }
        nm0 nm0Var3 = new nm0(obj, obj, obj);
        this.O = nm0Var3;
        nm0Var3.g = qf9Var;
        nm0Var.g = qf9Var;
        this.M.g = qf9Var;
        this.S8.g = new qf9(0, false);
        this.O.f = qf9Var2;
        this.L.f = qf9Var2;
        this.M.f = qf9Var2;
        this.S8.f = qf9Var2;
    }

    public static void E6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, fg6.M0(2131746115, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, fg6.M0(2131744861, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131753657, null));
        spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fg6.M0(2131748834, null));
        spannableStringBuilder2.setSpan(new vfc(ul.p1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(fg6.M0(2131748094, null));
            spannableStringBuilder3.setSpan(new vfc(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || ul.X0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(fg6.M0(2131744032, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new kub(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(fg6.M0(2131743486, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new kub(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, fg6.M0(2131751702, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, fg6.M0(2131750543, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, fg6.M0(2131746012, null));
    }

    public static int K3(gw1 gw1Var) {
        return gw1Var.currentAccount;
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
            uea ueaVar = (uea) arrayList.get(i);
            String str = ueaVar.c;
            if (str == null) {
                if (ueaVar.a != null) {
                    try {
                        File r0 = ul.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(ueaVar.a);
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
                        if4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair O0 = ul.O0(str2);
                ct6 ct6Var = new ct6(0, str2, ((Integer) O0.first).intValue(), ueaVar.o, 0, 0);
                ct6Var.m(O0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    ct6Var.a = charSequence;
                }
                arrayList2.add(ct6Var);
            }
        }
        return arrayList2;
    }

    public static CharSequence W6(k97 k97Var, f97 f97Var, int[] iArr) {
        if (k97Var != null) {
            String E1 = qh7.s1(k97Var.K1).E1(k97Var.k.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                return E1;
            }
            if (k97Var.T4() && !mac.o(k97Var)) {
                return k97Var.j2();
            }
            CharSequence charSequence = k97Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (f97Var != null) {
                ArrayList arrayList = f97Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    k97 k97Var2 = (k97) arrayList.get(i);
                    CharSequence charSequence3 = k97Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = k97Var2.f1();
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

    public static SpannableStringBuilder Y6(long j, k97 k97Var, boolean z) {
        TLRPC.Chat M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long a1 = k97Var.a1();
            int i = k97Var.K1;
            if (j != a1) {
                int i2 = (a1 > 0L ? 1 : (a1 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(a1));
                    if (X1 != null) {
                        spannableStringBuilder.append((CharSequence) nx2.m(0, X1.first_name, X1.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (M0 = qh7.s1(i).M0(Long.valueOf(-a1))) != null) {
                    spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                }
            }
        }
        String E1 = qh7.s1(k97Var.K1).E1(k97Var.k.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            spannableStringBuilder.append((CharSequence) E1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = k97Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(k97Var.v);
        return spannableStringBuilder;
    }

    public static FrameLayout Z5(Activity activity, nvb nvbVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(ul.M(48.0f));
        frameLayout.setPadding(ul.M(14.0f), ul.M(4.0f), ul.M(14.0f), ul.M(4.0f));
        zb zbVar = new zb(activity, (byte) 17);
        int i2 = 3;
        zbVar.setMaxLines(3);
        zbVar.setGravity(3);
        zbVar.setEllipsize(TextUtils.TruncateAt.END);
        qwb.X(zbVar, svb.E8, nvbVar);
        zbVar.setTextSize(1, i);
        zbVar.setMaxWidth(ul.M(170.0f));
        zbVar.setText(charSequence);
        if (fg6.a0) {
            i2 = 5;
        }
        frameLayout.addView(zbVar, n0f.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static gw1 fa(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new gw1(bundle);
    }

    public static gw1 ga(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new gw1(bundle);
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void A4(k97 k97Var, k97 k97Var2) {
        long E1 = k97Var.E1();
        if (E1 != 0) {
            qm6 qm6Var = this.O6;
            ArrayList arrayList = (ArrayList) qm6Var.f(E1);
            if (arrayList == null) {
                arrayList = xg4.s(qm6Var, E1);
            }
            arrayList.add(k97Var);
            if (k97Var2 != null) {
                arrayList.remove(k97Var2);
            }
        }
    }

    public final void A5() {
        FrameLayout frameLayout = this.f1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.U.getInputBubbleHeight() + c + ul.M(9.0f)) * (-0.5f));
        }
    }

    public final void A6(Canvas canvas) {
        float f;
        t7 o7 = o7();
        if (o7 == null) {
            return;
        }
        View view = (View) o7.getParent();
        float x = this.actionBar.getX();
        f8c f8cVar = this.n0;
        if (f8cVar != null) {
            f = f8cVar.getProgress() * this.n0.getContentWidth();
        } else {
            f = 0.0f;
        }
        float x2 = (o7.getX() + (view.getX() + (x - f))) - this.n0.getX();
        float y = (o7.getY() + (view.getY() + this.actionBar.getY())) - this.n0.getY();
        Paint paint = this.Tb;
        if (paint == null) {
            paint = new Paint(1);
            this.Tb = paint;
        }
        paint.setColor(svb.r1(this.n0.getProgress(), getThemedColor(svb.d6)));
        canvas.drawCircle((o7.getWidth() / 2.0f) + x2, (o7.getHeight() / 2.0f) + y, ul.M(23.0f), this.Tb);
        canvas.save();
        canvas.translate(x2, y);
        o7.draw(canvas);
        canvas.restore();
    }

    public final boolean A7() {
        vu1 vu1Var = this.w9;
        if (vu1Var != null && vu1Var.w()) {
            return true;
        }
        return false;
    }

    public final void A8(Long l, Boolean bool) {
        int i;
        int i2;
        if (l.longValue() != c()) {
            this.Ub = SystemClock.uptimeMillis();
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
                getMessagesController().j4.k(this.l6, ai3.n(f.from_id));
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
            yd(true);
            this.p1.n(true);
            this.p1.b();
            this.g2.setCurrentTopic(l.longValue());
            Bd(true);
            Qc(true);
            getMessagesController().Y4(-a(), c());
            F7(true);
            D7(true);
            ts1 ts1Var = this.a0;
            if (ts1Var != null) {
                ts1Var.M0(false);
                this.a0.w2(true);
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
            ld(false);
            kd(false);
            Cd();
            xv1 xv1Var = this.sd;
            if (xv1Var != null && this.actionBar.o0) {
                xv1Var.k(null);
            }
        }
    }

    public final void A9(int i, Boolean bool, TLRPC.WebPage webPage, TL_account.getWebPagePreview getwebpagepreview) {
        k97 k97Var;
        k97 k97Var2;
        if (this.jc != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.Y5 = webPage;
            String str = getwebpagepreview.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.Y5 = null;
                o97 o97Var = this.x5;
                if (o97Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.a0.getFieldText();
                    k97 k97Var3 = this.F5;
                    if (k97Var3 == this.m4) {
                        k97Var2 = null;
                    } else {
                        k97Var2 = k97Var3;
                    }
                    o97Var.e(i2, null, fieldText, k97Var2, this.D5, this.H5);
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
            o97 o97Var2 = this.x5;
            if (o97Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.a0.getFieldText();
                k97 k97Var4 = this.F5;
                if (k97Var4 == this.m4) {
                    k97Var = null;
                } else {
                    k97Var = k97Var4;
                }
                o97Var2.e(i3, null, fieldText2, k97Var, this.D5, this.H5);
            }
            hc(true, this.Y5, false);
            return;
        }
        this.Y5 = null;
        D6();
    }

    public final void Aa(TLRPC.Chat chat) {
        boolean z;
        uk5 uk5Var = this.K1;
        if (uk5Var != null && uk5Var.W) {
            uk5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        uk5 uk5Var2 = this.L1;
        if (uk5Var2 != null && uk5Var2.W) {
            uk5Var2.f(true);
            z = true;
        }
        if (z) {
            ul.f3(new qk1(this, chat, (byte) 15), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.Ed.a(true, true);
            t7 t7Var = this.j0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ts2 ts2Var = this.f0;
            if (ts2Var != null) {
                ts2Var.b(false);
            }
            t7 t7Var2 = this.k0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.p0;
            if (t7Var3 != null && this.ja) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.q0;
            if (r6Var2 != null && this.ka) {
                r6Var2.e(8);
            }
            t7 t7Var4 = this.l0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.m0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.r0 = true;
            pd(0, 0, -1);
            Qc(false);
            ImageView imageView = this.h3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.i3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        t7 t7Var6 = this.k0;
        if (t7Var6 != null) {
            this.hd = true;
            this.k5 = false;
            t7Var6.G(false);
            this.hd = false;
        }
        vb(chat, null);
        id(0, true);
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

    public final void Ac(boolean z, boolean z2) {
        ts1 ts1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.H2 != null) && this.g4 == 0 && (ts1Var = this.a0) != null && ts1Var.getAudioVideoButtonContainer() != null && this.a0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                uk5 uk5Var = this.H2;
                if (uk5Var == null) {
                    int indexOfChild = this.m1.indexOfChild(this.U);
                    if (indexOfChild != -1) {
                        uk5Var = x4(310.0f, 3, indexOfChild + 1, false);
                        this.H2 = uk5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    uk5Var.f(true);
                    return;
                }
                if (this.a0.T2) {
                    if (z2) {
                        i = 2131749037;
                    } else {
                        i = 2131749039;
                    }
                    uk5Var.u(fg6.M0(i, null));
                } else {
                    uk5Var.u(fg6.M0(2131749038, null));
                }
                this.H2.y(this.a0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void Ad(boolean z) {
        Drawable mutate;
        Drawable drawable;
        r7 r7Var;
        if (this.p1 != null) {
            int i = this.g4;
            if (i == 0 || i == 8) {
                boolean p2 = getMessagesController().p2(this.l6, c(), null);
                if (z) {
                    p2 = !p2;
                }
                this.R0 = null;
                if (!se2.e0(this.currentAccount, this.e) && !se2.f0(this.currentAccount, this.f)) {
                    if (!ijc.B(this.f) && ((!j8() || this.x4) && p2)) {
                        mutate = getThemedDrawable("drawableMuteIcon");
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231949).mutate();
                    int i2 = svb.H6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.R0 = mutate;
                    this.O0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null) {
                        drawable = this.p1.c(ai3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !ijc.D(user)) {
                            drawable = this.p1.c(ai3.c(this.f));
                        } else {
                            drawable = null;
                        }
                    }
                }
                this.p1.j(drawable, mutate);
                if (!z && (r7Var = this.t1) != null) {
                    byte b = r7Var.m;
                    if (p2) {
                        if (b != 8) {
                            r7Var.m = (byte) 8;
                            View view = r7Var.j;
                            if (view instanceof c8) {
                                ((c8) view).getRightIcon().setVisibility(r7Var.m);
                            }
                        }
                        this.t1.d(fg6.M0(2131743446, null));
                        this.t1.b(2131232264);
                    } else {
                        if (b != 0) {
                            r7Var.m = (byte) 0;
                            View view2 = r7Var.j;
                            if (view2 instanceof c8) {
                                ((c8) view2).getRightIcon().setVisibility(r7Var.m);
                            }
                        }
                        boolean q2 = getMessagesController().q2(this.l6, c());
                        r7 r7Var2 = this.t1;
                        if (q2) {
                            r7Var2.d(fg6.M0(2131748058, null));
                            this.t1.b(2131232420);
                        } else {
                            r7Var2.d(fg6.M0(2131748058, null));
                            this.t1.b(2131232374);
                        }
                    }
                }
                je2 je2Var = this.x1;
                if (je2Var != null) {
                    je2Var.e(this.l6, c(), null);
                }
            }
        }
    }

    public final void B4() {
        if (getParentLayout() == null) {
            return;
        }
        ie0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.l6, this.Ua, this.Ta);
    }

    public final void B5() {
        int i;
        float f = this.Fd.e;
        fj5 fj5Var = this.I1;
        int i2 = 8;
        if (fj5Var != null) {
            fj5Var.setAlpha(f);
            fj5 fj5Var2 = this.I1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            fj5Var2.setVisibility(i);
        }
        xu xuVar = this.a4;
        if (xuVar != null) {
            float f2 = 1.0f - f;
            xuVar.setAlpha(f2);
            xu xuVar2 = this.a4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            xuVar2.setVisibility(i2);
        }
    }

    public final void B6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        k97 k97Var = this.H5;
        if (k97Var != null && (message = k97Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final void B7() {
        fw3 editField;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (aVar.C()) {
                this.Gd.s(5, false, true);
                this.actionBar.B();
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
        ts1 ts1Var = this.a0;
        if (ts1Var != null && (editField = ts1Var.getEditField()) != null) {
            if (this.a0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        vu1 vu1Var = this.w9;
        if (vu1Var != null) {
            vu1Var.e(true);
            SparseArray sparseArray = this.w9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        yt1 yt1Var = this.G9;
        if (yt1Var != null) {
            ul.r(yt1Var.I);
            yt1Var.a();
        }
        ts1 ts1Var2 = this.a0;
        if (ts1Var2 != null) {
            ts1Var2.b0 = false;
        }
        this.H9 = false;
        if (this.Vb != null) {
            J7();
        }
    }

    public final void B8(int i) {
        this.actionBar.setSubtitle(fg6.G(i, "messages", new Object[0]));
    }

    public final void B9(CharSequence charSequence, qh7 qh7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        egc[] egcVarArr;
        if (this.X5 != 0) {
            getConnectionsManager().cancelRequest(this.X5, true);
            this.X5 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = ul.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (egcVarArr = (egc[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), egc.class)) != null && egcVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (egc egcVar : egcVarArr) {
                    arrayList.add(egcVar.getURL());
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
            if4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                ul.e3(new no1(this, (byte) 5));
                return;
            }
        }
        if (arrayList == null) {
            ul.e3(new no1(this, (byte) 4));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && qh7Var.B2 == 2) {
            ul.e3(new on1(this, qh7Var, charSequence, z));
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
            int i2 = this.jc + 1;
            this.jc = i2;
            yo1 yo1Var = new yo1(this, i2, getwebpagepreview, (byte) 0);
            HashMap hashMap = this.kc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.kc = hashMap;
            }
            TLRPC.WebPage webPage2 = (TLRPC.WebPage) hashMap.get(getwebpagepreview.message);
            if (webPage2 != null) {
                yo1Var.a(Boolean.TRUE, webPage2);
                return;
            }
            p pVar = new p(this, getwebpagepreview, yo1Var, (byte) 6);
            if (this.X5 != 0) {
                getConnectionsManager().cancelRequest(this.X5, true);
            }
            this.X5 = getConnectionsManager().sendRequestTyped(getwebpagepreview, new sc((byte) 0), new lg2(this, pVar, (byte) 6));
            getConnectionsManager().bindRequestToGuid(this.X5, this.classGuid);
        }
    }

    public final void Ba(String str) {
        boolean z;
        boolean z2;
        String str2;
        int i;
        t7 t7Var;
        int i2;
        uk5 uk5Var = this.K1;
        if (uk5Var != null && uk5Var.W) {
            uk5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        uk5 uk5Var2 = this.L1;
        if (uk5Var2 != null && uk5Var2.W) {
            uk5Var2.f(true);
            z = true;
        }
        if (z) {
            ul.f3(new pm1(this, str, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.Ed.a(true, true);
            t7 t7Var2 = this.j0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = this.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ts2 ts2Var = this.f0;
            if (ts2Var != null) {
                ts2Var.b(false);
            }
            if ((this.s4 == 0 || (i2 = this.g4) == 3 || i2 == 8) && (t7Var = this.k0) != null) {
                t7Var.setVisibility(0);
            }
            t7 t7Var3 = this.p0;
            if (t7Var3 != null && this.ja) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.q0;
            if (r6Var2 != null && this.ka) {
                r6Var2.e(8);
            }
            t7 t7Var4 = this.l0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.m0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.r0 = true;
            pd(0, 0, -1);
            Qc(false);
        }
        if ((this.s4 == 0 || this.x4 || (i = this.g4) == 3 || i == 8) && !ijc.B(this.f)) {
            if (str == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.k5 = z2;
            t7 t7Var6 = this.k0;
            if (t7Var6 != null) {
                t7Var6.G(z2);
            }
        }
        t7 t7Var7 = this.k0;
        if (t7Var7 != null) {
            t7Var7.P(str, false);
        }
        yw6 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.I3 = str2;
        mediaDataController.a2(str2, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, !TextUtils.isEmpty(str), this.F3);
        id(0, true);
    }

    public final void Bb(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (r5()) {
            if (!TextUtils.isEmpty(str)) {
                tea b = tea.b(str, this.l6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = X6();
                b.O = j;
                b.L = z2;
                b.Q = 0L;
                b.R = j7();
                b.T = this.y5;
                vea.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                tea g = tea.g((TLRPC.User) obj, this.l6, null, null, null, null, z, i, 0);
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

    public final boolean Bc(k97 k97Var) {
        if (this.g4 == 0 && k97Var != null && k97Var.b5()) {
            return true;
        }
        return false;
    }

    public final void Bd(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Bd(boolean):void");
    }

    public final void C4(k97 k97Var, boolean z) {
        D4(k97Var, z, true);
    }

    public final void C5() {
        if (this.m1 == null) {
            return;
        }
        this.xd = K4(false);
        this.yd = K4(true);
        this.U.setInputBubbleHeight(this.xd);
        gd();
        Pc();
        y5();
        v5();
        A5();
        z5();
    }

    public final f8c C6() {
        long c;
        boolean z;
        if (this.n0 == null && getParentActivity() != null && this.m1 != null) {
            f8c f8cVar = new f8c(getParentActivity(), this.currentAccount, a(), this.Da, new it1(this));
            this.n0 = f8cVar;
            this.m1.addView(f8cVar, n0f.c(-1.0f, -1));
        }
        f8c f8cVar2 = this.n0;
        if (f8cVar2 != null) {
            if (c8()) {
                c = e7();
            } else {
                c = c();
            }
            f8cVar2.setCurrentTopic(c);
            f8c f8cVar3 = this.n0;
            if (this.j0 != null) {
                z = true;
            } else {
                z = false;
            }
            f8cVar3.setMenuAvailable(z);
        }
        return this.n0;
    }

    public final void C7() {
        if (getUserConfig().p()) {
            h41.b0(this).c(fg6.M0(2131754481, null)).j();
            getMessagesController().n0(true);
            ab(this.v5);
            cb(this.v5);
            return;
        }
        showDialog(new tr8((e) this, 3, true));
    }

    public final void C8(int i) {
        if (i != 0) {
            ul.e3(new cn1(this, i, (byte) 6));
        } else {
            this.actionBar.setSubtitle(fg6.M0(2131747871, null));
        }
    }

    public final void C9(int i, k97 k97Var) {
        if (i == 1) {
            TLRPC.TL_contacts_acceptContact tL_contacts_acceptContact = new TLRPC.TL_contacts_acceptContact();
            tL_contacts_acceptContact.id = getMessagesController().q1(this.f);
            getConnectionsManager().sendRequest(tL_contacts_acceptContact, new eo1(this, (byte) 2));
            return;
        }
        tea g = tea.g(getUserConfig().f(), this.l6, k97Var, this.m4, null, null, true, 0, 0);
        g.K = X6();
        vea.B(this.currentAccount).q0(g);
        if (this.g4 == 0) {
            da(false);
        }
        D7(false);
    }

    public final void Ca(TLRPC.User user) {
        boolean z;
        uk5 uk5Var = this.K1;
        if (uk5Var != null && uk5Var.W) {
            uk5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        uk5 uk5Var2 = this.L1;
        if (uk5Var2 != null && uk5Var2.W) {
            uk5Var2.f(true);
            z = true;
        }
        if (z) {
            ul.f3(new vo1(this, user, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.Ed.a(true, true);
            t7 t7Var = this.j0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.g0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ts2 ts2Var = this.f0;
            if (ts2Var != null) {
                ts2Var.b(false);
            }
            t7 t7Var2 = this.k0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.p0;
            if (t7Var3 != null && this.ja) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.q0;
            if (r6Var2 != null && this.ka) {
                r6Var2.e(8);
            }
            t7 t7Var4 = this.l0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.m0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.r0 = true;
            pd(0, 0, -1);
            Qc(false);
            ImageView imageView = this.h3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.i3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        t7 t7Var6 = this.k0;
        if (t7Var6 != null) {
            this.hd = true;
            this.k5 = false;
            t7Var6.G(false);
            this.hd = false;
        }
        vb(null, user);
        id(0, true);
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
                ct6 ct6Var = (ct6) obj;
                ?? obj2 = new Object();
                if (!ct6Var.b && (str2 = ct6Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = ct6Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = ct6Var.c;
                obj2.f = ct6Var.g;
                obj2.p = ct6Var.d();
                obj2.o = ct6Var.b;
                obj2.q = ct6Var.i();
                obj2.z = ct6Var.m;
                obj2.A = ct6Var.P;
                CharSequence charSequence = ct6Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = ct6Var.n;
                obj2.j = ct6Var.r;
                obj2.h = ct6Var.x;
                obj2.k = ct6Var.s;
                obj2.r = ct6Var.L;
                obj2.x = ct6Var.c();
                arrayList2.add(obj2);
                ct6Var.e();
            }
            F6(((uea) arrayList2.get(0)).d, ((uea) arrayList2.get(0)).i);
            vea.W(getAccountInstance(), arrayList2, this.l6, this.F5, this.m4, null, this.D5, z2, true, null, null, z, i, 0, ((uea) arrayList2.get(0)).t, null, X6(), 0L, false, 0L, j7(), this.y5, null, false);
            E4();
            ts1 ts1Var = this.a0;
            if (ts1Var != null) {
                ts1Var.setFieldText("");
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
            od(true);
        }
    }

    public final void Cc(float f) {
        View view = this.x9;
        if (view instanceof qd2) {
            ((qd2) view).setSlidingOffset(f);
        } else if (view instanceof km1) {
            ((km1) view).setWalletSlidingOffset(f);
        }
    }

    public final void Cd() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        r7 r7Var = this.w0;
        if (r7Var != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && se2.i(this.currentAccount, chat, this.r4) && (tL_forumTopic = this.r4) != null && !tL_forumTopic.closed) {
                i = 0;
            } else {
                i = 8;
            }
            r7Var.e(i);
        }
    }

    @Override
    public final kua D() {
        return this.m1;
    }

    public final void D4(defpackage.k97 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.D4(k97, boolean, boolean):void");
    }

    public final void D5() {
        int i;
        gw1 gw1Var = this.Ca;
        if (gw1Var != null) {
            gw1Var.D5();
        }
        int M = ul.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ul.m + ((int) s7(ul.M(7.0f)));
        ft1 ft1Var = this.D1;
        if (ft1Var != null) {
            i = ul.M(ft1Var.F * 35.0f);
        } else {
            i = 0;
        }
        int M2 = ul.M(U6() * 43.0f) + M + i;
        int M3 = ul.M(60.0f) + ((int) this.w.d());
        xu xuVar = this.a4;
        if (xuVar != null) {
            xuVar.setPadding(0, M2, 0, M3);
        }
        fj5 fj5Var = this.I1;
        if (fj5Var != null) {
            fj5Var.e.setPadding(0, M2, 0, M3);
            fj5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        ld ldVar = this.Z3;
        if (ldVar != null) {
            p02 p02Var = (p02) ldVar.b;
            p02Var.setFadeZoneTop(M2);
            p02Var.setFadeZoneBottom(M3);
        }
        wn4 wn4Var = this.r2;
        if (wn4Var != null) {
            wn4Var.setTranslationY(M2);
        }
        pab pabVar = this.s2;
        if (pabVar != null) {
            pabVar.a.setTranslationY(((M2 - M3) / 2.0f) + ul.M(32.0f));
        }
    }

    public final void D6() {
        m97 m97Var;
        wb7 wb7Var = this.y5;
        if (wb7Var != null) {
            gc(wb7Var);
            return;
        }
        TLRPC.WebPage webPage = this.Y5;
        if (webPage != null) {
            hc(true, webPage, false);
            return;
        }
        vv1 vv1Var = this.D5;
        k97 k97Var = this.F5;
        if (vv1Var != null) {
            fc(k97Var, vv1Var);
        } else if (k97Var != null && k97Var != this.m4) {
            ec(k97Var);
        } else {
            o97 o97Var = this.x5;
            if (o97Var != null && (m97Var = o97Var.b) != null) {
                dc(m97Var.e);
                return;
            }
            k97 k97Var2 = this.H5;
            if (k97Var2 != null) {
                bc(true, null, k97Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                hc(false, null, true);
            }
        }
    }

    public final void D7(boolean z) {
        cc(false, null, null, null, true, 0, null, false, 0L, z);
    }

    public final void D8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                tL_messages_getHistory.peer = getMessagesController().j1(this.l6);
                tL_messages_getHistory.offset_date = this.O7 + 86400;
                tL_messages_getHistory.limit = 1;
                getConnectionsManager().sendRequest(tL_messages_getHistory, new dm(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(fg6.M0(2131747871, null));
        }
    }

    public final void D9() {
        this.Aa = null;
        this.A0.setOnInterceptTouchListener(null);
        Jb(this.m1, true);
        vg2.e(this.currentAccount).a.clear();
    }

    public final void Da(sy5 sy5Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) sy5Var.H;
        je2 je2Var = new je2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new e27(this, sy5Var, (byte) 12), getResourceProvider());
        je2Var.e(this.l6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(je2Var.f);
        sy5Var.G0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final pg2 Db(k97 k97Var) {
        if (k97Var != null && !k97Var.O3() && k97Var.l4() && k97Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(k97Var.f1(), this.l6);
            k97Var.I0 = true;
            if (k97Var.P3() || (!k97Var.g4() && !k97Var.S4())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(k97Var);
                dd(arrayList, true);
            }
            return new pg2(this, T, k97Var, (byte) 14);
        }
        return null;
    }

    public final void Dc(k97 k97Var, boolean z) {
        TL_iv.RichMessage richMessage;
        if (k97Var != null && getParentActivity() != null) {
            rf2 rf2Var = this.xa;
            if (rf2Var != null && rf2Var.d()) {
                this.xa.setHiddenByScroll(true);
            }
            if (this.k0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.o0) {
                    aVar.s(true);
                    this.a0.O1();
                }
            }
            TLRPC.Message message = k97Var.k;
            if (message != null && (richMessage = message.rich_message) != null) {
                yn9 yn9Var = new yn9(richMessage);
                yn9Var.K = this;
                yn9Var.r = k97Var;
                presentFragment(yn9Var);
                return;
            }
            this.X1.getAdapter().g0 = false;
            this.a0.setVisibility(0);
            bc(true, null, k97Var, null, null, true, 0, null, false, 0L, null, true);
            Qc(false);
            if (!z) {
                Z4();
            } else {
                this.y5 = wb7.b(k97Var.k.suggested_post);
            }
            this.a0.F1(false, false, true);
            id(0, true);
            Id(false);
            if (!z && !k97Var.r1 && !k97.b4(k97Var.k) && this.g4 != 9) {
                TLRPC.TL_messages_getMessageEditData tL_messages_getMessageEditData = new TLRPC.TL_messages_getMessageEditData();
                tL_messages_getMessageEditData.peer = getMessagesController().j1(this.l6);
                tL_messages_getMessageEditData.id = k97Var.f1();
                this.G5 = getConnectionsManager().sendRequest(tL_messages_getMessageEditData, new eo1(this, (byte) 1));
                return;
            }
            ts1 ts1Var = this.a0;
            iy1 iy1Var = ts1Var.u2;
            if (iy1Var != null) {
                iy1Var.setEnabled(true);
                ts1Var.u2.h(false);
            }
        }
    }

    public final void Dd() {
        TLRPC.TL_forumTopic tL_forumTopic;
        xr1 xr1Var = this.p1;
        if (xr1Var != null && (tL_forumTopic = this.r4) != null) {
            xr1Var.setTitle(tL_forumTopic.title);
        }
        Ed();
    }

    @Override
    public final List E() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (se2.T(this.e)) {
            arrayList.add(new go4(fg6.M0(2131751570, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = fg6.M0(2131751567, null);
                } else {
                    M0 = fg6.M0(2131751568, null);
                }
            } else {
                M0 = fg6.M0(2131751569, null);
            }
            arrayList.add(new go4(fg6.a0(null, null, 2131751566, M0), new no1(this, (byte) 7)));
            arrayList.add(new go4(fg6.M0(2131751565, null), new no1(this, (byte) 8)));
        }
        if (this.f == null) {
            arrayList.add(new go4(fg6.M0(2131751575, null)));
            arrayList.add(new go4(fg6.M0(2131751574, null), 0.0f, 255.0f, new in("", (byte) 6)));
            arrayList.add(new go4(fg6.M0(2131751573, null), 1.0f, 10.0f, new y20(this)));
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
            ts1 ts1Var = this.a0;
            if (ts1Var != null) {
                ts1Var.X1(null, null, null);
            }
        }
        D7(false);
        if (this.g4 == 0) {
            getMediaDataController().F(this.l6, this.s4, true);
        }
    }

    public final void E5() {
        int i;
        float f = (1.0f - this.Dd.e) * (1.0f - this.Bd.e);
        this.y1.setTranslationX((1.0f - f) * ul.M(80.0f));
        this.y1.setAlpha(f);
        b12 b12Var = this.y1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        b12Var.setVisibility(i);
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
                    this.v3.addListener(new gr1(this, (byte) 5));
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

    public final he2 E8(Context context) {
        je2 je2Var = new je2(context, this.currentAccount, this.j0.getPopupLayout().getSwipeBack(), false, new zr1(this), getResourceProvider());
        this.x1 = je2Var;
        je2Var.e(this.l6, c(), null);
        return this.x1.f;
    }

    public final void E9() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = qh7.s1(this.currentAccount).Z3;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = j21.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    nm1 nm1Var = new nm1(this, (byte) 12);
                    nm1 nm1Var2 = new nm1(this, (byte) 13);
                    Pattern pattern = xj.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String x2 = ul.x2(null, 2131624039);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new mj((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(ynb.e(ul.M(320.0f), ul.M(127.17949f), x2)));
                    frameLayout.addView(view, n0f.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.W = frameLayout;
                    wdVar.M0 = 0.3974359f;
                    wdVar.S = fg6.M0(2131749328, null);
                    wdVar.U = ul.U2(fg6.M0(2131749329, null));
                    alertDialog$Builder.j(fg6.M0(2131749330, null), nm1Var);
                    alertDialog$Builder.g(fg6.M0(2131752563, null), nm1Var2);
                    showDialog(wdVar);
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
                showDialog(new sq2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new gw1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.p1.e(true, false);
                return;
            }
            e f0 = us0.f0(this.currentAccount, j);
            if (f0 != null) {
                presentFragment(f0);
                return;
            }
            Bundle k = ez6.k(j, "user_id");
            if (this.h != null && j == this.f.id) {
                k.putLong("dialog_id", this.l6);
            }
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            TLRPC.User user = this.f;
            if (user != null && user.id == j) {
                i = 1;
            }
            profileActivity.I3(i);
            presentFragment(profileActivity);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", j);
            bundle2.putBoolean("my_profile", true);
            presentFragment(new ProfileActivity(bundle2, null));
        }
    }

    public final mn1 Eb(k97 k97Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (k97Var != null && !k97Var.O3() && k97Var.l4()) {
            TLRPC.Message message = k97Var.k;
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
                        getMessagesController().x3(this.l6, i2, k97Var.k.random_id);
                        return null;
                    }
                    getMessagesController().y3(this.l6, k97Var.f1(), null, i2, 0L, z2);
                    return null;
                }
                return new mn1(this, k97Var, (byte) 7);
            }
        }
        return null;
    }

    public final void Ec() {
        xm4 xm4Var = this.L9;
        if (xm4Var != null && !xm4Var.c) {
            xm4Var.c(false);
            try {
                this.L9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Ed() {
        xr1 xr1Var;
        xr1 xr1Var2;
        if (ijc.w(this.f) && (xr1Var2 = this.p1) != null) {
            xr1Var2.getAvatarImageView().setVisibility(0);
            this.p1.b();
        } else if (this.r4 != null && (xr1Var = this.p1) != null) {
            xr1Var.getAvatarImageView().setVisibility(0);
            vr4.q(this.p1.getAvatarImageView(), this.r4, true, true, this.Da);
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    public final void F4(k97 k97Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
        String M0 = fg6.M0(2131689472, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
        if (k97Var.D == 3) {
            wdVar.U = fg6.M0(2131747857, null);
        } else {
            wdVar.U = fg6.a0("NoHandleAppInstalled", null, 2131747884, k97Var.F0().mime_type);
        }
        showDialog(wdVar);
    }

    public final void F5() {
        gw1 gw1Var = this.Ca;
        if (gw1Var != null) {
            gw1Var.F5();
        }
        float f = 0.0f;
        if (!this.ob) {
            f = ul.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float s7 = s7(ul.M(7.0f)) + f;
        if (this.g2 != null) {
            s7 += t7(z8c.a);
        }
        if (this.D1 != null) {
            s7 += ul.M(35.0f) * this.D1.F;
        }
        this.Z.setFadeZoneTop((int) ((U6() * ul.M(43.0f)) + s7));
    }

    public final void F6(CharSequence charSequence, ArrayList arrayList) {
        if (this.H5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            k97 k97Var = this.H5;
            if (!isEmpty) {
                k97Var.y1 = charSequence;
                k97Var.z1 = arrayList;
            } else if (k97Var.G3()) {
                k97 k97Var2 = this.H5;
                k97Var2.y1 = "";
                k97Var2.z1 = new ArrayList();
            } else {
                ts1 ts1Var = this.a0;
                if (ts1Var != null) {
                    this.H5.y1 = ts1Var.getFieldText();
                    k97 k97Var3 = this.H5;
                    if (k97Var3.y1 == null && !TextUtils.isEmpty(k97Var3.k.message)) {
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
                    this.w3.addUpdateListener(new ym1(this, (byte) 0));
                    this.w3.addListener(new gr1(this, (byte) 7));
                    this.w3.setStartDelay(this.p3);
                    this.w3.start();
                } else {
                    ValueAnimator valueAnimator = this.w3;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.w3 = null;
                    }
                    this.x3 = 0.0f;
                    Vc();
                }
                this.p3 = (short) 500;
            }
        }
    }

    public final void F8() {
        if (qh7.s1(this.currentAccount).p2(this.l6, c(), null)) {
            Ad(true);
            ul.f3(new rz(this, (byte) 13), 150L);
            this.j0.U(null, null);
            if (getParentActivity() != null) {
                h41.z(this, 4, 0, this.Da).j();
                return;
            }
            return;
        }
        View view = this.t1.j;
        if (view instanceof c8) {
            ((c8) view).b();
        }
    }

    public final void F9(TLRPC.TL_game tL_game, k97 k97Var, String str, long j) {
        pc(tL_game, k97Var, str, false, j);
        SharedPreferences.Editor edit = qh7.s1(this.currentAccount).Z3.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Fa(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = vea.q(1, str);
            PhotoViewer.r0().T1(null, this, this.Da);
            ArrayList arrayList = new ArrayList();
            ct6 ct6Var = new ct6(0, str, 0, true, 0, 0);
            ct6Var.a = charSequence;
            arrayList.add(ct6Var);
            if (PhotoViewer.r0().V0()) {
                PhotoViewer.r0().B(false, false);
            }
            PhotoViewer.r0().o1(arrayList, 0, 0, false, new au1(this, q, arrayList), this);
            return;
        }
        F6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.l6;
        k97 k97Var = this.F5;
        k97 k97Var2 = this.m4;
        vea.a0(0, 0, j, 0L, 0L, j7(), accountInstance, this.D5, k97Var, k97Var2, this.H5, this.y5, X6(), null, null, str, null, null, null, null, true, false, false);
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
                    if4.g(e, true);
                }
            }
            if (!j21.b) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(uri);
                arrayList4 = arrayList5;
            } else {
                String T0 = ul.T0(uri);
                if (T0 == null) {
                    String uri3 = uri.toString();
                    String q = MediaController.q(-1L, uri, "file");
                    if (q == null) {
                        Vb();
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
        vea.U(i, this.l6, 0L, 0L, 0L, getAccountInstance(), this.D5, null, this.F5, this.m4, this.H5, null, null, X6(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        D7(false);
    }

    public final void Fc() {
        long j;
        rz rzVar = this.n8;
        if (rzVar != null) {
            ul.r(rzVar);
        }
        rz rzVar2 = new rz(this, (byte) 7);
        this.n8 = rzVar2;
        if (this.i8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        ul.f3(rzVar2, j);
    }

    public final void Fd() {
        boolean z;
        int i;
        float f;
        org.telegram.ui.ActionBar.a aVar;
        if (this.m0 == null) {
            return;
        }
        int i2 = 0;
        if (k8() && !this.r0 && ((aVar = this.actionBar) == null || !aVar.C())) {
            z = true;
        } else {
            z = false;
        }
        t7 t7Var = this.m0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        t7Var.setVisibility(i);
        t7 t7Var2 = this.j0;
        if (t7Var2 != null && (t7Var2.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = this.j0.getLayoutParams();
            if (!z) {
                i2 = ul.M(48.0f);
            }
            if (layoutParams.width != i2) {
                layoutParams.width = i2;
                this.j0.setLayoutParams(layoutParams);
            }
            t7 t7Var3 = this.j0;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            t7Var3.setAlpha(f);
            this.j0.setClickable(!z);
        }
        wd();
    }

    public final void G4() {
        long j;
        ve2 ve2Var = this.oa;
        if (ve2Var != null) {
            if (this.x4) {
                if (ve2Var.I != null) {
                    if (getParentLayout() != null) {
                        ie0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.r4, this.l6, this.Ua, this.Ta);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.oa.I;
                    long j2 = this.l6;
                    int i = this.Ta;
                    int i2 = this.Ua;
                    if (getParentLayout() != null) {
                        ie0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.oa.a);
                    bundle.putInt("dialog_filter_id", this.oa.b);
                    bundle.putBoolean("pulled", true);
                    gw1 h = vr4.h(this, -this.l6, this.oa.I, 0, bundle);
                    h.qa = true;
                    Td = true;
                    presentFragment(h, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = ve2Var.H;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                B4();
                ve2 ve2Var2 = this.oa;
                TLRPC.Chat chat3 = ve2Var2.H;
                long j4 = ve2Var2.a0;
                int i3 = ve2Var2.a;
                int i4 = ve2Var2.b;
                if (getParentLayout() != null) {
                    ie0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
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
                qh7.s1(this.currentAccount).Z3.edit().remove("diditem" + this.oa.a0).apply();
                gw1 gw1Var = new gw1(bundle2);
                ArrayList arrayList = this.Zb;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.Zb;
                    gw1Var.Zb = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                gw1Var.qa = true;
                Td = true;
                presentFragment(gw1Var, true);
            }
        }
    }

    public final void G5() {
        if (this.b1 != null) {
            this.b1.setPadding(ul.M(7.0f) + ((int) ((1.0f - U6()) * (1.0f - this.Dd.e) * n7())), ul.M(7.0f), ul.M(7.0f), ul.M(7.0f));
        }
    }

    public final void G6() {
        CharSequence charSequence;
        ts1 ts1Var = this.a0;
        if (ts1Var != null) {
            charSequence = ts1Var.getFieldText();
        } else {
            charSequence = null;
        }
        F6(charSequence, null);
    }

    public final void G7(boolean z) {
        if (!z) {
            uk5 uk5Var = this.B2;
            if (uk5Var != null) {
                uk5Var.f(true);
            }
            uk5 uk5Var2 = this.v2;
            if (uk5Var2 != null) {
                uk5Var2.f(true);
            }
            uk5 uk5Var3 = this.x2;
            if (uk5Var3 != null) {
                uk5Var3.f(true);
            }
        }
        uk5 uk5Var4 = this.A2;
        if (uk5Var4 != null) {
            uk5Var4.f(true);
        }
        uk5 uk5Var5 = this.z2;
        if (uk5Var5 != null) {
            uk5Var5.f(true);
        }
        uk5 uk5Var6 = this.I2;
        if (uk5Var6 != null) {
            uk5Var6.f(true);
        }
        uk5 uk5Var7 = this.J2;
        if (uk5Var7 != null) {
            uk5Var7.f(true);
        }
        uk5 uk5Var8 = this.C2;
        if (uk5Var8 != null) {
            uk5Var8.f(true);
        }
        uk5 uk5Var9 = this.D2;
        if (uk5Var9 != null) {
            uk5Var9.f(true);
        }
        wuc wucVar = this.K2;
        if (wucVar != null) {
            wucVar.f(true);
        }
        uk5 uk5Var10 = this.Y0;
        if (uk5Var10 != null) {
            uk5Var10.f(true);
        }
        uk5 uk5Var11 = this.a1;
        if (uk5Var11 != null) {
            uk5Var11.f(true);
        }
        uk5 uk5Var12 = this.Z0;
        if (uk5Var12 != null) {
            uk5Var12.f(true);
        }
    }

    public final void G8() {
        if (this.m3.getAlpha() != 0.0f && !this.actionBar.C() && !b8()) {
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

    public final void Gb(k97 k97Var, qd2 qd2Var, int i, boolean z) {
        boolean z2;
        f97 u7 = u7(k97Var);
        boolean z3 = false;
        if (u7 != null) {
            ArrayList arrayList = u7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.o6[i].indexOfKey(((k97) arrayList.get(i2)).f1()) < 0) {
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
        qd2Var.setDrawSelectionBackground(z2);
        if (u7 == null) {
            z3 = true;
        }
        qd2Var.l3(true, z3, z);
    }

    public final void Gc(int i) {
        int i2;
        boolean z;
        if (!this.ob && (i2 = i - this.D0.K) >= 0) {
            ArrayList arrayList = this.M6;
            if (i2 < arrayList.size()) {
                k97 k97Var = (k97) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.o6;
                if (sparseArrayArr[0].get(k97Var.f1(), null) == null && sparseArrayArr[1].get(k97Var.f1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (k97) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (k97) sparseArrayArr[1].valueAt(i4));
                }
                ce9 ce9Var = this.A0;
                ?? obj = new Object();
                obj.d = this;
                obj.b = z;
                obj.c = sparseArray;
                if (!ce9Var.c2) {
                    ce9Var.l2 = new int[2];
                    ce9Var.v1(ce9Var, true);
                    ce9Var.g2 = obj;
                    ce9Var.c2 = true;
                    ce9Var.f2 = i;
                    ce9Var.e2 = i;
                }
            }
        }
    }

    public final void Gd() {
        int i;
        r7 r7Var = this.o0;
        if (r7Var == null) {
            return;
        }
        if (getMessagesController().l4.z(a()) && getMessagesController().l4.t(a())) {
            i = 0;
        } else {
            i = 8;
        }
        r7Var.e(i);
    }

    @Override
    public final void H(final ct6 ct6Var, final lmc lmcVar, final boolean z, final int i, final boolean z2, long j) {
        if (ct6Var == null) {
            return;
        }
        this.Ad.a(false, true);
        k97 k97Var = this.H5;
        if (k97Var != null && k97Var.q5() && !se2.z(this.currentAccount, 24, k97.B0(this.H5.k))) {
            wb7 wb7Var = this.y5;
            if (wb7Var == null) {
                wb7Var = wb7.b(this.H5.k.suggested_post);
            }
            if (!x4b.R(this.currentAccount, wb7Var.a)) {
                xc(wb7Var);
                return;
            }
        }
        if (lmcVar != null && lmcVar.s) {
            nn1 nn1Var = new nn1(this, (byte) 16);
            this.I7 = nn1Var;
            ul.f3(nn1Var, 3000L);
        }
        F6(ct6Var.a, ct6Var.n);
        xj.Y(this.currentAccount, a(), 1, new mkc() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                gw1 gw1Var = gw1.this;
                k97 k97Var2 = gw1Var.H5;
                ct6 ct6Var2 = ct6Var;
                lmc lmcVar2 = lmcVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (k97Var2 != null && k97Var2.q5()) {
                    wb7 wb7Var2 = gw1Var.y5;
                    if (wb7Var2 == null) {
                        wb7Var2 = wb7.b(gw1Var.H5.k.suggested_post);
                    }
                    wb7 wb7Var3 = wb7Var2;
                    if (ct6Var2.b) {
                        k5 accountInstance = gw1Var.getAccountInstance();
                        String str = ct6Var2.I;
                        String str2 = ct6Var2.g;
                        TLRPC.Photo photo = ct6Var2.e;
                        long j2 = gw1Var.l6;
                        k97 k97Var3 = gw1Var.H5;
                        k97 k97Var4 = gw1Var.m4;
                        vv1 vv1Var = gw1Var.D5;
                        ArrayList arrayList = ct6Var2.n;
                        int i3 = ct6Var2.x;
                        boolean z5 = ct6Var2.M;
                        CharSequence charSequence = ct6Var2.a;
                        vea.a0(i3, i2, j2, ct6Var2.y, l.longValue(), gw1Var.j7(), accountInstance, vv1Var, k97Var3, k97Var4, null, wb7Var3, gw1Var.X6(), lmcVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (ct6Var2.h != null) {
                        vea.Y(gw1Var.getAccountInstance(), ct6Var2.h, ct6Var2.c, null, gw1Var.l6, gw1Var.H5, gw1Var.m4, gw1Var.D5, ct6Var2.n, ct6Var2.r, null, ct6Var2.x, null, lmcVar2, z3, i2, z4, ct6Var2.a, gw1Var.X6(), ct6Var2.y, l.longValue(), gw1Var.j7(), wb7Var3);
                    } else if (ct6Var2.I != null) {
                        vea.Y(gw1Var.getAccountInstance(), ct6Var2.I, ct6Var2.c, null, gw1Var.l6, gw1Var.H5, gw1Var.m4, gw1Var.D5, ct6Var2.n, ct6Var2.r, null, ct6Var2.x, null, lmcVar2, z3, i2, z4, ct6Var2.a, gw1Var.X6(), ct6Var2.y, l.longValue(), gw1Var.j7(), wb7Var3);
                    }
                } else if (ct6Var2.b) {
                    k5 accountInstance2 = gw1Var.getAccountInstance();
                    String str3 = ct6Var2.I;
                    String str4 = ct6Var2.g;
                    TLRPC.Photo photo2 = ct6Var2.e;
                    long j3 = gw1Var.l6;
                    k97 k97Var5 = gw1Var.F5;
                    k97 k97Var6 = gw1Var.m4;
                    vv1 vv1Var2 = gw1Var.D5;
                    ArrayList arrayList2 = ct6Var2.n;
                    int i4 = ct6Var2.x;
                    k97 k97Var7 = gw1Var.H5;
                    boolean z6 = ct6Var2.M;
                    CharSequence charSequence2 = ct6Var2.a;
                    vea.a0(i4, i2, j3, ct6Var2.y, l.longValue(), gw1Var.j7(), accountInstance2, vv1Var2, k97Var5, k97Var6, k97Var7, gw1Var.y5, gw1Var.X6(), lmcVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (ct6Var2.h != null) {
                    vea.Y(gw1Var.getAccountInstance(), ct6Var2.h, ct6Var2.c, null, gw1Var.l6, gw1Var.F5, gw1Var.m4, gw1Var.D5, ct6Var2.n, ct6Var2.r, null, ct6Var2.x, gw1Var.H5, lmcVar2, z3, i2, z4, ct6Var2.a, gw1Var.X6(), ct6Var2.y, l.longValue(), gw1Var.j7(), gw1Var.y5);
                } else if (ct6Var2.I != null) {
                    vea.Y(gw1Var.getAccountInstance(), ct6Var2.I, ct6Var2.c, null, gw1Var.l6, gw1Var.F5, gw1Var.m4, gw1Var.D5, ct6Var2.n, ct6Var2.r, null, ct6Var2.x, gw1Var.H5, lmcVar2, z3, i2, z4, ct6Var2.a, gw1Var.X6(), ct6Var2.y, l.longValue(), gw1Var.j7(), gw1Var.y5);
                }
                gw1Var.E4();
            }
        }, j);
    }

    public final void H4(boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.H4(boolean, boolean):void");
    }

    public final void H5() {
        float f = this.V9;
        ft1 ft1Var = this.D1;
        if (ft1Var != null) {
            ft1Var.setTranslationY(f);
            f += ul.M(35.0f) * this.D1.F;
        }
        qs1 qs1Var = this.E1;
        if (qs1Var != null) {
            qs1Var.setTranslationY(f);
        }
        float U6 = (U6() * ul.M(43.0f)) + f;
        d9c d9cVar = this.g2;
        z8c z8cVar = z8c.a;
        if (d9cVar != null) {
            d9cVar.setSideMenuBackgroundMarginTop((U6() * s7(ul.M(7.0f))) + U6);
            float t7 = t7(z8cVar);
            float a = pte.a(this.Dd.e);
            float U62 = U6();
            U6 += pte.a(Math.min(t1f.a(pte.a(a), 0.0f, 1.0f), t1f.a(pte.a(U62), 0.0f, 1.0f))) * t7;
        }
        c12 c12Var = this.b1;
        if (c12Var != null) {
            c12Var.setTranslationY((U6 - ul.M(5.0f)) - (U6() * t7(z8cVar)));
        }
    }

    public final void H6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.s8 != null && !se2.r0(chat) && !this.e.creator) {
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
        ValueAnimator valueAnimator = this.ac;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        km1 km1Var = this.o3;
        if (km1Var != null && km1Var.getTag() != null) {
            this.o3.setTag(null);
            km1 km1Var2 = this.o3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new um1(this, km1Var2, (byte) 1));
            ofFloat.addListener(new v5(this, km1Var2, (byte) 8));
            ofFloat.setDuration(150L);
            this.ac = ofFloat;
            ofFloat.start();
        }
    }

    public final void H8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        vea.B(this.currentAccount).t0(tL_document, str, this.l6, this.F5, this.m4, null, this.D5, null, z, i, 0, false, obj, X6(), 0L, j7(), this.y5);
    }

    public final void H9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.l6;
        ew1 ew1Var = this.Da;
        int i4 = sb2.M;
        qy0 qy0Var = new qy0(1, (nvb) ew1Var, (Context) parentActivity, false);
        qy0Var.H(svb.h5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624079, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ul.M(80.0f);
        int i5 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.w0(i5, ew1Var));
        mwb M2 = qwb.M(i5);
        imageView.setBackground(K);
        qwb.j(imageView, K, M2, null, ew1Var);
        linearLayout.addView((View) imageView, n0f.t(80, 80, 1, 0, 16, 0, 16));
        boolean N3 = qh7.s1(i3).N3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        int i6 = svb.j5;
        qwb.X(textView, i6, ew1Var);
        textView.setTextSize(1, 20.0f);
        if (N3) {
            i = 2131746713;
        } else {
            i = 2131746714;
        }
        textView.setText(fg6.M0(i, null));
        linearLayout.addView(textView, n0f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        qwb.X(textView2, i6, ew1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = ijc.k(qh7.s1(i3).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (N3) {
            i2 = 2131746711;
        } else {
            i2 = 2131746712;
        }
        to9.r(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, n0f.t(-1, -2, 1, 12, 9, 12, 19));
        if (!N3) {
            kr8 kr8Var = new kr8(ew1Var, parentActivity, true);
            kr8Var.setOnClickListener(new fh(qy0Var, (byte) 4));
            kr8Var.c(fg6.M0(2131746715, null), false, false);
            linearLayout.addView(kr8Var, n0f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        qy0Var.N = linearLayout;
        qy0Var.show();
    }

    public final void Ha(long j, boolean z) {
        if (this.g2 != null && ijc.w(this.f)) {
            this.g2.setAllTopicsHidden(true);
        }
        this.e6.put(j, 1);
        i6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 0, new cp1(this, j, z), new ap0(this, j, (byte) 2));
        this.D0.J(false);
    }

    public final void Hb(SpannableStringBuilder spannableStringBuilder, String str) {
        boolean z;
        float f;
        String str2 = this.wb;
        if (str2 != null && !str2.equals(str) && this.E0.isAttachedToWindow() && this.E0.getMeasuredWidth() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.xb = this.wb;
        this.wb = str;
        ys1 ys1Var = this.E0;
        if (z) {
            n63 n63Var = n63.h;
            ys1Var.O = (short) 320;
            ys1Var.P = n63Var;
            ys1Var.Q = 12.0f;
            ys1Var.setRollChangedWords(!"add_chats".equals(str));
            ys1 ys1Var2 = this.E0;
            if ("add_chats".equals(this.xb)) {
                f = 0.6f;
            } else {
                f = 1.0f;
            }
            ys1Var2.setReplaceOutEnd(f);
            this.E0.a(spannableStringBuilder, true);
            this.E0.setRollChangedWords(false);
            return;
        }
        ys1Var.setText(spannableStringBuilder);
    }

    public final void Hc() {
        ul.e0(this.A0, new ua((byte) 2, this, R7()));
    }

    public final void Hd(nkc nkcVar) {
        int i;
        int i2;
        cs1 cs1Var = this.A0;
        if (cs1Var != null) {
            if (!this.R4 && this.c8 != null) {
                int childCount = cs1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i3);
                    if (childAt instanceof qd2) {
                        k97 messageObject = ((qd2) childAt).getMessageObject();
                        k97 k97Var = this.c8;
                        if (messageObject == k97Var) {
                            ArrayList arrayList = this.M6;
                            if (arrayList.indexOf(k97Var) >= 0) {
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
            ts1 ts1Var = this.a0;
            if (ts1Var != null) {
                ts1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.A0.getChildAt(i4);
                if (childAt2 instanceof qd2) {
                    qd2 qd2Var = (qd2) childAt2;
                    k97 messageObject2 = qd2Var.getMessageObject();
                    if (((Boolean) nkcVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        qd2Var.w3(messageObject2, qd2Var.getCurrentMessagesGroup(), qd2Var.I2(), qd2Var.J2(), qd2Var.A2(), qd2Var.E2());
                        pu1 pu1Var = this.D0;
                        this.A0.getClass();
                        pu1Var.L(RecyclerView.S(qd2Var));
                    }
                }
            }
            if (i != -1) {
                this.C0.g1(i, i2);
            }
        }
    }

    public final boolean I4() {
        if (!se2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!ijc.w(user) || !user.bot_forum_sidebar) {
                if (!ijc.w(this.f) && !se2.a(this.e)) {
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
        k97 k97Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.N6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            qm6 qm6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= size) {
                    break;
                }
                k97 k97Var2 = (k97) sparseArray.valueAt(i3);
                if (k97Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(k97Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = k97Var2.C.k.fwd_from) != null && k97.C1(messageFwdHeader.saved_from_peer) == this.l6 && (i = k97Var2.C.k.fwd_from.channel_post) != 0 && (k97Var = (k97) this.G6[i2].get(i)) != null && (messageReplies = k97Var.k.replies) != null) {
                        messageReplies.replies++;
                        k97Var.k1 = true;
                        TLRPC.Message message = k97Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (k97.C1(k97Var.k.replies.recent_repliers.get(i4)) == k97.C1(peer)) {
                                k97Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        k97Var.k.replies.recent_repliers.add(i2, peer);
                        if (!k97Var2.O3()) {
                            k97Var.k.replies.max_id = k97Var2.f1();
                        }
                        gk7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int f1 = k97Var.f1();
                        TLRPC.MessageReplies messageReplies2 = k97Var.k.replies;
                        messagesStorage.a.b(new bi7(messagesStorage, f1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (k97Var.A2()) {
                            f97 f97Var = (f97) this.P6.f(k97Var.d1());
                            if (f97Var != null) {
                                ArrayList arrayList4 = f97Var.d;
                                if (qm6Var == null) {
                                    qm6Var = new qm6();
                                }
                                qm6Var.k(f97Var.a, f97Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((k97) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.D0 != null && (indexOf = arrayList.indexOf(k97Var)) >= 0) {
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
                if (qm6Var != null) {
                    int m = qm6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        f97 f97Var2 = (f97) qm6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((k97) f10.g(1, f97Var2.d));
                        if (indexOf2 >= 0) {
                            pu1 pu1Var = this.D0;
                            if (!pu1Var.O) {
                                pu1Var.m(indexOf2 + pu1Var.K, f97Var2.d.size());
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

    public final void I6(defpackage.k97 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.I6(k97, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final boolean I7(boolean z) {
        st1 st1Var;
        st1 st1Var2 = this.M2;
        if (st1Var2 == null || st1Var2.getTag() != null) {
            return false;
        }
        c12 c12Var = this.b1;
        if (c12Var != null && (st1Var = this.M2) != null) {
            c12Var.j(st1Var, false, z);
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
        um umVar;
        TLRPC.User user;
        char c;
        ws1 ws1Var;
        ws1 ws1Var2;
        if (i != 0) {
            g67 adapter = this.X1.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.X1.getAdapter().J(i2);
            int i3 = this.X1.getAdapter().Y;
            int i4 = this.X1.getAdapter().Z;
            if (this.X1.getAdapter().G != null && i2 == 1) {
                this.a0.x1(i3, i4, this.X1.getAdapter().G + "@" + se2.K(this.e, false) + " ", false);
            } else if (this.X1.getAdapter().G != null && i2 == 0) {
                this.a0.x1(i3, i4, f10.k(new StringBuilder(), this.X1.getAdapter().G, " "), false);
            } else if (J instanceof c89) {
                if (!getUserConfig().p()) {
                    showDialog(new tr8(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                c89 c89Var = (c89) J;
                xj.X(this.currentAccount, this.l6, Math.max(1, c89Var.a()), new y0(this, c89Var, (byte) 18));
            } else {
                g97 g97Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.g4 != 0 || !q5(view)) {
                        if (view instanceof kab) {
                            g97Var = ((kab) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        xj.X(this.currentAccount, a(), 1, new lv0(this, tL_document, k97.U(tL_document), this.X1.getAdapter().L(i2), g97Var, (byte) 4));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.C3 && (ws1Var2 = this.g3) != null && ws1Var2.getVisibility() == 0) {
                        vb(chat, null);
                        return;
                    }
                    String K = se2.K(chat, false);
                    if (K != null) {
                        this.a0.x1(i3, i4, xg4.y("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.C3 && (ws1Var = this.g3) != null && ws1Var.getVisibility() == 0) {
                        vb(null, user2);
                    } else if (ijc.p(user2) != null) {
                        this.a0.x1(i3, i4, "@" + ijc.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(xg4.o(ijc.k(user2, false), " "));
                        spannableString.setSpan(new fgc(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.a0.x1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof d67) {
                    if (this.X1.getAdapter().K != null && this.g4 != 1) {
                        d67 d67Var = (d67) J;
                        tea b = tea.b(d67Var.a, this.l6, this.F5, this.m4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = X6();
                        b.X = d67Var.b;
                        b.R = j7();
                        b.T = this.y5;
                        getSendMessagesHelper().q0(b);
                        this.a0.setFieldText("");
                        D7(false);
                    }
                } else if (J instanceof String) {
                    if (this.X1.getAdapter().K != null) {
                        if (this.g4 == 1) {
                            xj.I(getParentActivity(), this.l6, new l11(this, (String) J, (byte) 12), this.Da);
                            return;
                        } else if (!q5(view)) {
                            xj.X(this.currentAccount, this.l6, 1, new y0(this, (String) J, (byte) 19));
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
                                    String M0 = fg6.M0(2131745269, null);
                                    wd wdVar = alertDialog$Builder.a;
                                    wdVar.S = M0;
                                    if (c == 1) {
                                        wdVar.U = fg6.M0(2131750429, null);
                                    } else {
                                        wdVar.U = fg6.M0(2131748850, null);
                                    }
                                    alertDialog$Builder.g(fg6.M0(2131747506, null), null);
                                    showDialog(wdVar);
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
                            xj.X(this.currentAccount, a(), 1, new y0(this, botInlineResult, (byte) 20));
                        }
                    }
                } else if (J instanceof TLRPC.TL_inlineBotWebView) {
                    qk1 qk1Var = new qk1(this, (TLRPC.TL_inlineBotWebView) J, (byte) 7);
                    if (this.dc) {
                        qk1Var.run();
                    } else {
                        s5d.a(getParentActivity(), new y0(this, qk1Var, (byte) 23), null);
                    }
                } else if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = (TLRPC.TL_inlineBotSwitchPM) J;
                    ls1 ls1Var = this.X1;
                    if (ls1Var != null && (user = ls1Var.getAdapter().x0) != null) {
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
                            presentFragment(new gw1(bundle));
                        }
                    }
                } else if (J instanceof uw6) {
                    String str = ((uw6) J).a;
                    ts1 ts1Var = this.a0;
                    ts1Var.a0();
                    ts1Var.V0.d(str);
                    if (str != null) {
                        try {
                        } catch (Exception unused) {
                            this.a0.x1(i3, i4, str, true);
                        }
                        if (str.startsWith("animated_")) {
                            try {
                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                if4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = jm.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(k97.U(e2));
                            if (e2 != null) {
                                umVar = new um(e2, fontMetricsInt);
                            } else {
                                umVar = new um(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(umVar, 0, spannableString2.length(), 33);
                            this.a0.x1(i3, i4, spannableString2, false);
                            this.X1.o(false);
                        }
                    }
                    this.a0.x1(i3, i4, str, true);
                    this.X1.o(false);
                }
            }
        }
    }

    public final void I9(long j) {
        if (x4b.v(this.currentAccount, false).m().amount < j) {
            new q6b(getParentActivity(), getResourceProvider(), j, 13, ai3.s(a()), new no1(this, (byte) 6), a()).show();
        } else {
            new r6b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Ia() {
        if (this.V4.size() != 1 || this.n4 == null || ((Integer) this.V4.get(0)).intValue() != this.n4.f1()) {
            return false;
        }
        return true;
    }

    public final void Ib(TLRPC.ChatTheme chatTheme) {
        boolean z;
        boolean z2;
        if (this.Da != null && this.Ba == null) {
            vwb c = vwb.c(chatTheme);
            vg2 e = vg2.e(this.currentAccount);
            e.q(this.l6, vwb.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                m14 g = e.g(c);
                if (g == null) {
                    g = new m14(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.k();
                    g.m(this.currentAccount);
                }
                m14 m14Var = g;
                ew1 ew1Var = this.Da;
                TLRPC.WallPaper wallPaper = ew1Var.g;
                if (this.h6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ew1Var.r(m14Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                nm1 nm1Var = new nm1(this, (byte) 21);
                String str = c.b;
                if (c.b()) {
                    nm1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    m14 m14Var2 = (m14) e.e.get(str);
                    if (m14Var2 != null) {
                        m14Var2.k();
                        nm1Var.onComplete(m14Var2);
                    } else {
                        nm1Var.onComplete(null);
                    }
                } else {
                    e.o(new tg2(c, nm1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.l6);
            ew1 ew1Var2 = this.Da;
            m14 m14Var3 = ew1Var2.f;
            if (this.h6 != 0) {
                z = true;
            } else {
                z = false;
            }
            ew1Var2.r(m14Var3, c2, z, null, false);
        }
    }

    public final void Ic(boolean z) {
        if (!getMessagesController().p2(this.l6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.l6, c(), true);
                return;
            }
            qy0 C = xj.C(this.l6, c(), this.Da, this);
            boolean X7 = X7();
            C.g0 = X7;
            C.h = X7;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.l6, c(), false);
        if (!z) {
            h41.z(this, 4, 0, this.Da).j();
        }
    }

    public final void Id(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Id(boolean):void");
    }

    @Override
    public final void J(float f, int i) {
        if (i == 2 && f == 0.0f) {
            rn8 rn8Var = this.Kd;
            if (rn8Var != null) {
                this.m1.removeView(rn8Var);
                this.Kd = null;
            }
            ts1 ts1Var = this.a0;
            if (ts1Var != null) {
                ts1Var.n1();
            }
        }
    }

    public final int J4(int i) {
        k97 messageObject;
        int i2;
        int height = this.A0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View Z0 = this.A0.Z0(i);
            if (Z0 == null) {
                break;
            }
            if (Z0 instanceof qd2) {
                qd2 qd2Var = (qd2) Z0;
                messageObject = qd2Var.getMessageObject();
                i2 = qd2Var.getAdditionalPaddingHeight();
            } else if (Z0 instanceof km1) {
                messageObject = ((km1) Z0).getMessageObject();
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
                height = Math.min(height, Z0.getTop());
                i3 = Math.max(i3, Z0.getBottom() - i2);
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
        if (this.Bb) {
            this.Bb = false;
            this.Cb = false;
            fs1 fs1Var = this.C0;
            if (fs1Var != null) {
                fs1Var.G = true;
            }
        }
        this.M6.clear();
        this.J6.clear();
        this.K6.clear();
        this.z6.clear();
        this.P6.b();
        this.y4 = false;
        pu1 pu1Var = this.D0;
        if (pu1Var != null) {
            if (pu1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            tc(z2);
        }
        cs1 cs1Var = this.A0;
        if (cs1Var != null) {
            cs1Var.setEmptyView(null);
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
        pu1 pu1Var2 = this.D0;
        if (pu1Var2 != null && !pu1Var2.O) {
            pu1Var2.J(false);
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
            k97 k97Var = (k97) arrayList3.get(i12);
            Integer num = k97Var.a3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = k97Var.D;
                if (i16 == 0) {
                    int Y5 = k97Var.Y5();
                    if ((k97.o1(k97Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (k97.o1(k97Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = ul.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = Y5 + i11;
                    if (k97Var.e4()) {
                        i10 = ul.M(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = ul.Z0(z);
                    } else if (i16 == 2) {
                        i10 = ul.M(72.0f);
                    } else if (i16 == 12) {
                        i10 = ul.M(71.0f);
                    } else if (i16 == 9) {
                        i10 = ul.M(100.0f);
                    } else if (i16 == 4) {
                        i10 = ul.M(114.0f);
                    } else if (i16 == 14) {
                        i10 = ul.M(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = ul.M(234.0f);
                                } else if (i16 == 5) {
                                    i10 = ul.u;
                                } else if (i16 == 19) {
                                    i6 = ul.M(30.0f) + k97Var.Y5();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (ul.Q1()) {
                                        min = ul.Q0() * 0.7f;
                                    } else {
                                        Point point = ul.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int M2 = ul.M(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > ul.Z0(z2)) {
                                        i17 = ul.Z0(z2);
                                    }
                                    if (M2 > ul.Z0(z2)) {
                                        M2 = ul.Z0(z2);
                                    }
                                    ArrayList arrayList8 = k97Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) k97Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = ul.M(100.0f);
                                        }
                                        if (i18 <= M2) {
                                            if (i18 < ul.M(120.0f)) {
                                                M2 = ul.M(120.0f);
                                            } else {
                                                M2 = i18;
                                            }
                                        }
                                    }
                                    i6 = ul.M(14.0f) + M2;
                                } else {
                                    i4 = i13;
                                    Point point2 = ul.q;
                                    float f2 = point2.y * 0.4f;
                                    if (ul.Q1()) {
                                        i7 = ul.Q0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document F0 = k97Var.F0();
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
                                        i9 = ul.M(100.0f) + i8;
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
                                    i6 = ul.M(14.0f) + i8;
                                    k97Var.a3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                M = ul.M(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            M = ul.M(30.0f);
                        }
                        i6 = M;
                        k97Var.a3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                k97Var.a3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (k97Var.r4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (k97Var.B2()) {
                if (!hashSet.contains(Long.valueOf(k97Var.d1()))) {
                    hashSet.add(Long.valueOf(k97Var.d1()));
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
            k97 k97Var2 = (k97) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (k97Var2.B2()) {
                if (!hashSet.contains(Long.valueOf(k97Var2.d1()))) {
                    hashSet.add(Long.valueOf(k97Var2.d1()));
                }
                if (k97Var2.r4() && !k97Var2.B2() && k97Var2 != this.c8) {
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
                        if (Math.abs(i24 - indexOf) > this.Hc + 1 && Math.abs(i25 - i3) > this.Hc + 1 && Math.abs(i26 - (i15 + i30)) > ul.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Hc + 1 && Math.abs(i28 - i3) > this.Hc + 1 && Math.abs(i27 - i15) > ul.q.y)) {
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
            if (k97Var2.r4()) {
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
            k97 k97Var3 = (k97) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!k97Var3.B2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(k97Var3.d1()))) {
                hashSet.add(Long.valueOf(k97Var3.d1()));
                i32++;
            }
            if (!k97Var3.r4() && !k97Var3.B2() && k97Var3 != this.c8) {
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
                    if (Math.abs(i39 - i34) >= this.Hc + 1 && Math.abs(i40 - i32) >= this.Hc + 1 && Math.abs(i41 - (intValue3 + i33)) > ul.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Hc + 1 && Math.abs(i38 - i32) >= this.Hc + 1 && Math.abs(i37 - i33) > ul.q.y)) {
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
        mt1 mt1Var = this.Vb;
        if (mt1Var == null) {
            return;
        }
        this.Vb = null;
        mt1Var.b();
        if (mt1Var.getReactionsWindow() != null && mt1Var.getReactionsWindow().a != null) {
            mt1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        mt1Var.animate().alpha(0.01f).translationY(-ul.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new qk1(this, mt1Var, (byte) 19)).setDuration(180L).start();
    }

    public final void J8(int i) {
        if (this.g4 == 7) {
            Object E = this.b4.E(i);
            if (i == 0) {
                this.b4.getClass();
            }
            if (E instanceof k97) {
                ua((k97) E);
            }
        } else if (this.F3 != null) {
            if (i >= 0 && i < getMediaDataController().Z0.size()) {
                k97 k97Var = (k97) getMediaDataController().Z0.get(i);
                this.G3 = false;
                Lb(false, true, false);
                yw6 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.Z0.size()) {
                        mediaDataController.f1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                pd(getMediaDataController().e0(), getMediaDataController().f1, getMediaDataController().k0());
                ul.e3(new mn1(this, k97Var, (byte) 1));
            }
        } else {
            yw6 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.Z0;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.f1 = i;
                k97 k97Var2 = (k97) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(yt7.J0, Integer.valueOf(i2), Integer.valueOf(k97Var2.f1()), Integer.valueOf(mediaDataController2.e0()), Long.valueOf(k97.B0(k97Var2.k)), Integer.valueOf(mediaDataController2.f1), Integer.valueOf(mediaDataController2.k0()), Boolean.TRUE);
            }
            oc(false);
        }
    }

    public final void J9(long j) {
        if (x4b.v(this.currentAccount, false).m().amount < j) {
            new q6b(getParentActivity(), getResourceProvider(), j, 13, ai3.s(a()), new no1(this, (byte) 6), a()).show();
        } else {
            new r6b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ja() {
        qd2 qd2Var;
        this.Bd.a(false, true);
        rn8 rn8Var = this.Kd;
        if (rn8Var != null && (qd2Var = rn8Var.n) != null && qd2Var.getDelegate() != null) {
            rn8Var.n.getDelegate().o1(rn8Var.n, false);
        }
        ts1 ts1Var = this.a0;
        if (ts1Var != null) {
            ts1Var.F1(true, true, false);
            this.a0.v7 = null;
        }
    }

    public final void Jb(View view, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Jb(viewGroup.getChildAt(i), z);
            }
        }
        if (view != this.A0 && view != this.m1) {
            view.setEnabled(z);
        }
    }

    public final void Jc(r7 r7Var, boolean z) {
        Set set;
        if (r7Var != null) {
            if (z) {
                set = this.V0;
            } else {
                set = this.U0;
            }
            set.add(r7Var);
        }
    }

    public final float K4(boolean z) {
        float f;
        float f2;
        float f3;
        ts1 ts1Var = this.a0;
        float f4 = 0.0f;
        if (ts1Var != null) {
            if (z) {
                f = ts1Var.O7;
            } else {
                f = ts1Var.N7;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, ul.M(44.0f));
        float M = ul.M(44.0f);
        in0 in0Var = this.Bd;
        ktf ktfVar = this.Gd;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(ktfVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(ktfVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (in0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) ktfVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = in0Var.e;
            f3 = f5;
        }
        if (!this.ob && !isInPreviewMode()) {
            return ul.T1(Math.max(ul.T1(M, max, f3) * f2, ul.M(44.0f)), -ul.M(7.0f), f4);
        }
        return ul.T1(M, max, f3) * f2;
    }

    public final void K5(boolean z, TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong) {
        TLRPC.User user;
        int[] iArr = this.R6;
        if (z) {
            if (j21.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.Z6);
                sb.append(" minMessage=");
                sb.append(iArr[0]);
                sb.append(" topMessage=");
                f10.q(tL_updates_channelDifferenceTooLong.dialog.top_message, sb);
            }
            TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
            int i = dialog.top_message;
            int i2 = iArr[0];
            if (i > i2) {
                this.W7 = Math.max(i2 + 1, dialog.read_inbox_max_id);
            }
            this.W6[0] = false;
            this.X6 = false;
            pu1 pu1Var = this.D0;
            if (pu1Var != null && pu1Var.G < 0) {
                pu1Var.i(0);
            }
            TLRPC.Dialog dialog2 = tL_updates_channelDifferenceTooLong.dialog;
            int i3 = dialog2.unread_count;
            this.B6 = i3;
            this.D6 = dialog2.unread_mentions_count;
            if (this.C6 != i3) {
                b12 b12Var = this.y1;
                if (b12Var != null) {
                    b12Var.c(1, i3, this.f6);
                }
                this.C6 = this.B6;
                fd();
            }
            int i4 = this.D6;
            int i5 = tL_updates_channelDifferenceTooLong.dialog.unread_mentions_count;
            if (i4 != i5) {
                this.D6 = i5;
                if (i5 <= 0) {
                    this.D6 = 0;
                    this.E6 = true;
                    nc(false);
                } else {
                    b12 b12Var2 = this.y1;
                    if (b12Var2 != null) {
                        b12Var2.c(2, i5, true);
                    }
                    nc(true);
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
        id(0, true);
        if (this.E8 != null) {
            this.E8 = null;
            ts1 ts1Var = this.a0;
            if (ts1Var != null) {
                ts1Var.J1(null, true, false);
            }
        }
        if (this.R != null) {
            tc(false);
            U5(false);
            this.A0.setEmptyView(this.f1);
        }
        pu1 pu1Var2 = this.D0;
        if (pu1Var2 != null) {
            pu1Var2.J(false);
        }
        if (this.h == null && (user = this.f) != null && user.bot && this.x8 == null) {
            this.x8 = "";
            Qc(false);
        }
    }

    public final void K7() {
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.d(0, true);
        }
        z31 z31Var = this.P3;
        if (z31Var != null) {
            z31Var.c(0L, false);
        }
        rt1 rt1Var = this.O3;
        if (rt1Var != null) {
            rt1Var.d(0, true);
        }
    }

    public final void K8(boolean[] zArr, Context context) {
        k97 k97Var;
        k97 k97Var2 = this.F5;
        if (k97Var2 == null || !k97.d3(k97Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.mc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.l6;
                wb7 wb7Var = this.y5;
                if (wb7Var == null) {
                    wb7Var = wb7.a();
                }
                new vb7(context, i, j, wb7Var, this, getResourceProvider(), 0, new om1(this, (byte) 2)).show();
            } else if (b == 1 && (k97Var = this.H5) != null) {
                if (k97Var.q5() && !z) {
                    wb7 wb7Var2 = this.y5;
                    if (wb7Var2 == null) {
                        wb7Var2 = wb7.a();
                    }
                    xc(wb7Var2);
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
                    if (!ai3.B(this.l6) && !this.x5.u && this.g4 != 5) {
                        boolean z2 = fma.a;
                        SharedPreferences.Editor edit = qh7.e1().edit();
                        fma.P = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        ra(0);
                        return;
                    }
                    k97 k97Var3 = this.F5;
                    if (k97Var3 != null) {
                        k(k97Var3.f1(), 0, true, 0, true, 0);
                    }
                } else if (b == 3) {
                    boolean z3 = fma.a;
                    SharedPreferences.Editor edit2 = qh7.e1().edit();
                    fma.O = true;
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
        xf5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Ka(qd2 qd2Var) {
        rn8 rn8Var;
        if (this.Bd.f && (rn8Var = this.Kd) != null && rn8Var.n == qd2Var) {
            Editable text = rn8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().n4.V.f()) {
                vea B = vea.B(this.currentAccount);
                k97 messageObject = qd2Var.getMessageObject();
                tn8 attachedMedia = this.Kd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia n1 = k97.n1(messageObject);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        long B0 = k97.B0(messageObject.k);
                        messageObject.f1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) n1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Y(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof xn8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((xn8) attachedMedia).c);
                            vea.W(B.getAccountInstance(), arrayList, B0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof do8) {
                            do8 do8Var = (do8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) do8Var.b, null, null, null, false, false, do8Var.c);
                        } else if (attachedMedia instanceof ao8) {
                            tL_inputPollAnswer.input_media = u0c.h(((ao8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof yn8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((yn8) attachedMedia).b;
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
            ul.B3(this.Kd.a);
        }
    }

    public final void Kb(boolean z) {
        Lb(z, false, true);
    }

    public final void Kc(k97 k97Var) {
        if (k97Var == null) {
            return;
        }
        z31 z31Var = this.P3;
        if (z31Var != null) {
            z31Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.v5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(k97Var.f1()));
        int i = this.e5;
        getNotificationCenter().k(yt7.v0, Long.valueOf(this.l6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.e5 - 1), Boolean.valueOf(this.g5));
        this.P3 = h41.B(this, false, new vt6(this, arrayList2, arrayList, i, (byte) 11), new mn1(this, k97Var, (byte) 2), this.Da).j();
    }

    @Override
    public final boolean L() {
        return this.B8;
    }

    public final boolean L4(k97 k97Var) {
        if (!Z7()) {
            TLRPC.Message message = k97Var.k;
            if ((message == null || !message.noforwards) && !k97Var.g4() && !k97Var.S4()) {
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
        id(0, true);
        Id(z);
        vd();
    }

    public final mg0 L6(int i, boolean z) {
        k97 messageObject;
        cs1 cs1Var = this.A0;
        if (cs1Var != null) {
            int childCount = cs1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.A0.getChildAt(i2);
                if (childAt instanceof qd2) {
                    messageObject = ((qd2) childAt).getMessageObject();
                } else if (childAt instanceof km1) {
                    messageObject = ((km1) childAt).getMessageObject();
                } else {
                    continue;
                }
                if (messageObject != null && messageObject.f1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.R9 - this.T9) - ul.M(4.0f) || childAt.getY() > this.A0.getMeasuredHeight() - this.ab) {
                            return null;
                        }
                    }
                    return (mg0) childAt;
                }
            }
            return null;
        }
        return null;
    }

    public final void L7() {
        boolean z;
        pd(0, 0, -1);
        getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
        if (TextUtils.isEmpty(this.I3) && this.F3 == null) {
            z = false;
        } else {
            z = true;
        }
        this.H3 = z;
        this.r0 = z;
        Qc(false);
        sd();
    }

    public final void L8() {
        k97 k97Var;
        k97 k97Var2;
        m97 m97Var;
        ArrayList arrayList;
        String a0;
        this.y5 = null;
        byte b = this.mc;
        if (b == 2) {
            this.D5 = null;
            this.F5 = null;
            o97 o97Var = this.x5;
            if (o97Var != null) {
                o97Var.f(null, null, this.l6, null);
            }
            D6();
        } else if (b == 3) {
            o97 o97Var2 = this.x5;
            if (o97Var2 != null && !o97Var2.c() && (m97Var = this.x5.b) != null && (arrayList = m97Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    k97 k97Var3 = (k97) this.x5.b.e.get(i);
                    if (j == 0) {
                        j2 = k97.B0(k97Var3.k);
                        j = k97Var3.a1();
                    } else if (j != k97Var3.a1()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                wd wdVar = alertDialog$Builder.a;
                wdVar.G0 = true;
                if (j2 > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                    if (X1 != null) {
                        a0 = fg6.a0("CancelForwardPrivate", null, 2131752557, fg6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), nx2.m(0, X1.first_name, X1.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (M0 != null) {
                        a0 = fg6.a0("CancelForwardChat", null, 2131752558, fg6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), M0.title);
                    } else {
                        return;
                    }
                }
                wdVar.U = ul.U2(a0);
                wdVar.S = fg6.G(this.x5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(fg6.M0(2131752556, null), new nm1(this, (byte) 0));
                alertDialog$Builder.g(fg6.M0(2131745016, null), new nm1(this, (byte) 1));
                showDialog(wdVar);
                TextView textView = (TextView) wdVar.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.Y5 = null;
            o97 o97Var3 = this.x5;
            if (o97Var3 != null) {
                int i2 = this.currentAccount;
                k97 k97Var4 = this.F5;
                if (k97Var4 == this.m4) {
                    k97Var2 = null;
                } else {
                    k97Var2 = k97Var4;
                }
                o97Var3.e(i2, null, null, k97Var2, this.D5, this.H5);
            }
            ts1 ts1Var = this.a0;
            ts1Var.M3 = null;
            ts1Var.N3 = false;
            B6();
            D6();
        } else {
            if (se2.c0(this.e) && !this.x4 && (k97Var = this.F5) != null) {
                long c2 = k97.c2(this.currentAccount, k97Var.k, true, false);
                if (c2 != 0) {
                    getMediaDataController().F(this.l6, c2, false);
                }
            }
            bc(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void L9(sy5 sy5Var) {
        if (this.Kc == null) {
            return;
        }
        sy5Var.v();
        Y9(this.Kc, false, true);
        q11.t(getParentActivity(), Uri.parse(this.Kc.T0), true, false, false, null, null, false, qh7.s1(this.currentAccount).n4.L2.f, false, false);
    }

    public final void La(qd2 qd2Var) {
        qn8 qn8Var;
        int i;
        if (this.a0 != null) {
            in0 in0Var = this.Bd;
            if (!in0Var.f && qd2Var.getMessageObject() != null) {
                uu1 uu1Var = this.m1;
                RectF rectF = ul.P;
                wqc.c(qd2Var, uu1Var, rectF);
                Rect rect = ul.Q;
                wd2 wd2Var = qd2Var.w2;
                if (wd2Var != null && (qn8Var = wd2Var.l) != null && wd2Var.s) {
                    rect.set(qn8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.m1.getMeasuredHeight() - this.A0.getPaddingBottom()) + this.xd) - ul.M(2.0f)));
                    k97 messageObject = qd2Var.getMessageObject();
                    if (this.Kd == null) {
                        this.Kd = new rn8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.m1.indexOfChild(this.A0);
                        uu1 uu1Var2 = this.m1;
                        rn8 rn8Var = this.Kd;
                        if (indexOfChild >= 0) {
                            uu1Var2.addView(rn8Var, indexOfChild + 1, n0f.g());
                        } else {
                            uu1Var2.addView(rn8Var, n0f.g());
                        }
                    }
                    if (messageObject.P3()) {
                        if (qd2Var.y2()) {
                            i = svb.ec;
                        } else {
                            i = svb.jc;
                        }
                        this.T0 = i;
                    } else {
                        if (qd2Var.y2()) {
                            i = svb.fe;
                        } else {
                            i = svb.ee;
                        }
                        this.T0 = i;
                    }
                    this.Kd.setColor(getThemedColor(i));
                    this.Kd.setCellToWatch(qd2Var);
                    ((in0) this.Kd.b.b).a(false, false);
                    this.Kd.setAnimatedVisibility(in0Var.e);
                    this.Kd.b.setOnClickListener(new os7(new no1(this, (byte) 11), (byte) 20));
                    rn8 rn8Var2 = this.Kd;
                    rn8Var2.s = new no1(this, (byte) 12);
                    uz uzVar = rn8Var2.a;
                    uzVar.setOnKeyListener(new y6(this, (byte) 1));
                    uzVar.setOnEditorActionListener(new t6(this, (byte) 4));
                    this.a0.v7 = uzVar;
                    ul.f3(new wj7(this, measuredHeight, uzVar, (byte) 12), 100L);
                    in0Var.a(true, true);
                }
            }
        }
    }

    public final void Lb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Lb(boolean, boolean, boolean):void");
    }

    public final void Lc() {
        boolean b8 = b8();
        SparseArray[] sparseArrayArr = this.o6;
        if (!b8) {
            if (this.actionBar.C() && this.q1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.q1.c(fg6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        ys1 ys1Var = this.E0;
        if (size == 0) {
            ys1Var.setText(fg6.M0(2131745886, null));
            this.E0.setAlpha(0.5f);
            this.E0.setEnabled(false);
            return;
        }
        ys1Var.setText(fg6.a0(null, null, 2131745887, fg6.G(size, "messages", new Object[0])));
        this.E0.setAlpha(1.0f);
        this.E0.setEnabled(true);
    }

    public final boolean M4() {
        if (!a8() && !getMessagesController().B2(a())) {
            if ((!getMessagesController().v2(a()) || this.x4) && getMessagesController().M1(a()) <= 0 && this.h == null) {
                xs1 xs1Var = this.d1;
                if (xs1Var == null || xs1Var.getVisibility() != 0) {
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
        o8 o8Var = this.i9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
        if (!z) {
            ValueAnimator valueAnimator = this.fd;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.fd.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.fd = ofFloat;
            ofFloat.addUpdateListener(new ym1(this, (byte) 4));
            this.fd.setDuration(150L);
            this.fd.start();
        }
    }

    public final km1 M6(TL_wallet.walletTransaction wallettransaction) {
        if (this.A0 != null && this.D0 != null) {
            for (int i = 0; i < this.A0.getChildCount(); i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof km1) {
                    km1 km1Var = (km1) childAt;
                    if (c.T(km1Var.getMessageObject(), wallettransaction)) {
                        return km1Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.T((k97) arrayList.get(i2), wallettransaction)) {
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
        at3 at3Var;
        if (Build.VERSION.SDK_INT >= 31 && (at3Var = this.H) != null) {
            if (v1e.a(i, 4)) {
                d35 e = this.glassEngine.e();
                float M = ul.M(48.0f);
                float M2 = ul.M(48.0f);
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
                at3Var.h(e);
            }
            uu1 uu1Var = this.m1;
            at3Var.e(uu1Var.g0, uu1Var.getWidth(), this.m1.getHeight());
        }
    }

    public final void M8(defpackage.vs1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.M8(vs1, boolean[]):void");
    }

    public final boolean M9() {
        k97 k97Var = this.Kc;
        if (k97Var == null) {
            return false;
        }
        if (ul.g(k97Var.T0)) {
            new h41(s21.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void Ma(mg0 mg0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        k97 messageObject;
        boolean z;
        boolean z2;
        TLRPC.Message message;
        wb9 d = wb9.d(reactionCount.reaction);
        if (mg0Var instanceof qd2) {
            messageObject = ((qd2) mg0Var).getPrimaryMessageObject();
        } else if (mg0Var instanceof km1) {
            messageObject = ((km1) mg0Var).getMessageObject();
        } else {
            return;
        }
        k97 k97Var = messageObject;
        wb(mg0Var, k97Var, null, null, f, f2, d, false, false, false, false);
        if (k97Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (k97Var.k != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z & z2) {
            boolean z3 = this.D0.O;
            if (z3) {
                k97 k97Var2 = (k97) this.G6[0].get(k97Var.f1());
                if (k97Var2 != null && (message = k97Var2.k) != null) {
                    message.reactions = k97Var.k.reactions;
                }
            } else if (!z3 && this.F3 != null) {
                Uc(false);
            }
        }
        if (this.D0.O && !k97Var.w2(this.F3)) {
            f97 u7 = u7(k97Var);
            if (u7 != null) {
                ArrayList arrayList = u7.d;
                for (int i = 0; i < arrayList.size(); i++) {
                    getMediaDataController().Q1(((k97) arrayList.get(i)).f1());
                }
            } else {
                getMediaDataController().Q1(k97Var.f1());
            }
            uh7 uh7Var = this.b4;
            if (uh7Var != null) {
                uh7Var.f();
            }
            Uc(true);
        }
    }

    public final void Mb(int i, int i2, String str) {
        this.e8 = i;
        this.g8 = true;
        this.h8 = 0L;
        this.i8 = str;
        this.l8 = i2;
        this.f8 = true;
    }

    public final void Mc() {
        Drawable r0;
        uu1 uu1Var = this.m1;
        if (uu1Var != null && this.Ba == null) {
            if (this.Da.h == null || uu1Var.getBackgroundImage() == null) {
                if (this.m1.getBackgroundImage() == null || ul.Q1()) {
                    if (T7()) {
                        r0 = this.m1.getCompactBackground();
                    } else {
                        r0 = svb.r0();
                    }
                    uu1 uu1Var2 = this.m1;
                    if (!T7()) {
                        int i = svb.a;
                    }
                    uu1Var2.P(r0);
                }
            }
        }
    }

    @Override
    public final long N() {
        return this.d7;
    }

    public final boolean N4() {
        if (this.h == null) {
            xs1 xs1Var = this.d1;
            if (xs1Var == null || xs1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long N5(k97 k97Var) {
        if (this.g4 == 3) {
            return 0L;
        }
        if (se2.c0(this.e) && !this.x4 && k97Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = k97Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return k97.c2(this.currentAccount, k97Var.k, se2.c0(this.e), false);
        }
        return this.s4;
    }

    public final void N6() {
        TLRPC.User X1;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        wd wdVar;
        if (this.C7) {
            return;
        }
        this.C7 = true;
        rz rzVar = new rz(this, (byte) 22);
        qh7 messagesController = getMessagesController();
        long j = this.l6;
        nn1 nn1Var = new nn1(this, (byte) 27);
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
        if (messagesController.I2(arrayList) && !messagesController.P4.contains(Long.valueOf(j))) {
            Context parentActivity = getParentActivity();
            if (parentActivity == null) {
                parentActivity = ul.X(LaunchActivity.H1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.H1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                wdVar = null;
            } else {
                wdVar = new wd(3, null, parentActivity);
            }
            if (wdVar != null) {
                wdVar.t(200L);
            }
            messagesController.R0(new uw5(messagesController, wdVar, this, nn1Var, j, rzVar));
            return;
        }
        rzVar.run();
    }

    public final void N7() {
        if (!this.ca) {
            this.ca = true;
            uu1 uu1Var = this.m1;
            if (uu1Var != null) {
                uu1Var.invalidate();
            }
            cs1 cs1Var = this.A0;
            if (cs1Var != null) {
                cs1Var.invalidate();
            }
        }
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(t7(z8c.c) + this.U.getInputBubbleHeight() + this.w.d() + ul.M(16.0f));
        }
        H5();
    }

    public final void N8() {
        wk5.h.a();
        showDialog(new w15(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void N9() {
        if (ul.g(this.Kc.W0)) {
            new h41(s21.a(getParentActivity()), this.resourceProvider).i(fg6.M0(2131743789, null)).j();
        }
    }

    public final void Na(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Na(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Nb(long j) {
        this.s4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new k97(this.currentAccount, tL_message, false, false);
    }

    public final void Nc() {
        TLRPC.User user;
        boolean z;
        if (this.j0 != null && (user = this.f) != null && this.h == null && user.bot) {
            qm6 qm6Var = this.w8;
            boolean z2 = false;
            if (qm6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < qm6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) qm6Var.n(i);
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
            t7 t7Var = this.j0;
            if (z2) {
                t7Var.S(30);
            } else {
                t7Var.u(30);
            }
            t7 t7Var2 = this.j0;
            if (z) {
                t7Var2.S(31);
            } else {
                t7Var2.u(31);
            }
        }
    }

    public final boolean O4(k97 k97Var) {
        if (this.g4 != 8) {
            if (k97Var != null) {
                if (se2.c0(this.e)) {
                    TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.e.id, k97.c2(this.currentAccount, k97Var.k, true, false));
                    if (this.g4 == 8 || (f != null && (!f.closed || se2.i(this.currentAccount, this.e, f)))) {
                        return true;
                    }
                    return false;
                } else if (!se2.p0(this.e) || !se2.A(this.currentAccount, this.e, 24) || k97.v1(k97Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean O6() {
        boolean z;
        f97 currentMessagesGroup;
        int childCount = this.A0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof qd2) && (currentMessagesGroup = ((qd2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.M6.indexOf((k97) f10.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        pu1 pu1Var = this.D0;
                        pu1Var.m(indexOf + pu1Var.K, currentMessagesGroup.d.size());
                        this.A0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!ul.Q1()) {
            return true;
        }
        if (ul.P1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new je0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && !fp5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new je0(z));
        return false;
    }

    public final void O7() {
        boolean z;
        Rect rect;
        if (this.m1 != null) {
            if (this.Lb <= 0 && this.Mb <= 0) {
                z = false;
            } else {
                z = true;
            }
            uy uyVar = this.w;
            float c = uyVar.c();
            xkc xkcVar = uyVar.b;
            int max = (int) Math.max(0.0f, (c * xkcVar.a) - ul.M(29.0f));
            uu1 uu1Var = this.m1;
            hua huaVar = uu1Var.M;
            Rect rect2 = this.Ld;
            if (huaVar != null) {
                rect2.set(0, 0, uu1Var.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                this.m1.M.setClipBounds(rect2);
            }
            if (this.A0 != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                rect2.offset(0, -this.A0.getTop());
                cs1 cs1Var = this.A0;
                if (cs1Var.e1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                cs1Var.setClipBounds(rect);
            }
            if (this.Z != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(uyVar.w, uyVar.c() * xkcVar.a) - ul.M(29.0f))));
                p02 p02Var = this.Z;
                if (z) {
                    rect2 = null;
                }
                p02Var.setClipBounds(rect2);
            }
        }
    }

    public final void O8() {
        if (this.g4 == 0 && getMessagesController().n4.j3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void O9() {
        if (ul.g(this.Kc.X0)) {
            new h41(s21.a(getParentActivity()), this.resourceProvider).i(fg6.M0(2131743789, null)).j();
        }
    }

    public final void Oa(int i, String str, CharacterStyle characterStyle, qd2 qd2Var, boolean z) {
        boolean z2;
        jub jubVar;
        boolean z3;
        boolean z4 = false;
        try {
            String K0 = ul.K0(str, false);
            if ((this.h == null || getMessagesController().B2 == 1) && getMessagesController().n4.M3.f.contains(K0)) {
                vea sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                tL_messages_requestUrlAuth.url = str;
                tL_messages_requestUrlAuth.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_requestUrlAuth, new bi2(sendMessagesHelper, tL_messages_requestUrlAuth, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        if (!z && !ul.F3(str)) {
            if (i == 0) {
                q11.s(getParentActivity(), Uri.parse(str), true, true, Z9(qd2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                q11.s(parentActivity, parse, z4, true, Z9(qd2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                q11.s(parentActivity2, parse2, z4, true, Z9(qd2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                xj.o0(this, str, true, true, false, false, Z9(qd2Var, characterStyle), null, this.Da);
            }
        } else {
            if ((characterStyle instanceof egc) && (jubVar = ((egc) characterStyle).a) != null && (jubVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            xj.o0(this, str, true, true, true, z2, Z9(qd2Var, characterStyle), null, this.Da);
        }
    }

    public final void Ob(View view) {
        View view2 = this.b9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof km1)) {
                ((km1) view2).setInvalidateWithParent(null);
            }
            this.b9 = view;
            if (view instanceof km1) {
                ((km1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void Oc(hr0 hr0Var) {
        String charSequence;
        if (qh7.s1(this.currentAccount).l4.s()) {
            CharSequence text = hr0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            e0f.b(charSequence, new we(this, hr0Var, text, (byte) 10), new gf1(hr0Var, (byte) 4), false);
            return;
        }
        hr0Var.setClickable(false);
    }

    public final void P4(final boolean z, final boolean z2, final boolean z3) {
        TLRPC.TL_channels_editChannelNews tL_channels_editChannelNews;
        if (!this.tb && Y7()) {
            this.tb = true;
            if (z2) {
                this.ub = true;
            }
            this.E0.setEnabled(false);
            Xb(true, true);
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
                    final gw1 gw1Var = gw1.this;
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
                        gw1Var.getMessagesController().Z3(updates, false);
                    }
                    final boolean z10 = z3;
                    final TLObject tLObject2 = tL_channels_editChannelNews3;
                    ul.e3(new Runnable() {
                        @Override
                        public final void run() {
                            gw1.this.o8(z8, tL_error, tLObject, j2, z9, z6, z10, tLObject2);
                        }
                    });
                }
            });
        }
    }

    public final void P5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.P5():void");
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
                pu1 pu1Var = this.D0;
                if (pu1Var != null) {
                    pu1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.l6, z, z2, z3, i, 0, this.m4, -1, j, j7(), this.y5);
            xj.q0(p0, this.Da, this);
            if (p0 != 0) {
                ul.e3(new nn1(this, (byte) 14));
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
        qh7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.l6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (se2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = v06.p1;
            v06.z0(context, this, h41.b0(this), z);
        }
        Xb(false, true);
    }

    public final void P9(final defpackage.gi5[] r20, final defpackage.sy5 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.P9(gi5[], sy5):void");
    }

    public final void Pa(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r13, org.telegram.tgnet.TLRPC.messages_Messages r14, final int r15, final defpackage.k97 r16, final org.telegram.tgnet.TLRPC.TL_messages_getDiscussionMessage r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, final defpackage.k97 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Pa(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, k97, org.telegram.tgnet.TLRPC$TL_messages_getDiscussionMessage, org.telegram.tgnet.TLRPC$Chat, int, k97):void");
    }

    public final void Pb(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.r4 = tL_forumTopic;
        this.p4 = arrayList;
        k97 k97Var = (k97) f10.g(1, arrayList);
        this.m4 = k97Var;
        this.F5 = k97Var;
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
        k97 k97Var2 = this.F5;
        TLRPC.MessageFwdHeader messageFwdHeader = k97Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v4 = z2;
        if (z) {
            k97Var2.p = true;
        }
        jd();
        Bd(false);
        Qc(false);
    }

    public final void Pc() {
        if (this.g2 == null) {
            return;
        }
        float d = this.w.d();
        this.g2.setSideMenuBackgroundMarginBottom(((this.U.getInputBubbleHeight() + ul.M(9.0f)) - ul.M(5.0f)) + d);
    }

    public final SpannableStringBuilder Q4(boolean z) {
        int i;
        int i2;
        float f;
        if (!z) {
            i = 2131752495;
        } else if (this.e.in_news) {
            i = 2131752490;
        } else {
            i = 2131752492;
        }
        if (!z) {
            i2 = 2131232465;
        } else if (getMessagesController().p2(this.l6, 0L, null)) {
            i2 = 2131232464;
        } else {
            i2 = 2131232468;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!z || !this.e.in_news) {
            spannableStringBuilder.append((CharSequence) "￼ ");
            ro2 ro2Var = new ro2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            ro2Var.c(ul.M(f));
            spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) fg6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            ro2 ro2Var2 = new ro2(2131232461, 2);
            ro2Var2.c(ul.M(18.0f));
            spannableStringBuilder.setSpan(ro2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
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
                this.f2.setTypeface(ul.o());
                TextView textView2 = this.f2;
                int i = svb.Di;
                qwb.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new ro2(2131232501, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) fg6.M0(2131745189, null));
                this.f2.setText(spannableStringBuilder);
                TextView textView3 = this.f2;
                int r1 = svb.r1(0.1f, getThemedColor(i));
                int M = ul.M(3.0f);
                qwb.R(textView3, svb.W(ul.M(15.0f), r1, M, M, M, M), null, qwb.K(0.1f, i), getResourceProvider());
                this.f2.setOnClickListener(new tm1(this, (byte) 15));
                b7f.b(this.f2, 0.04f, 1.5f);
                this.b1.addView(this.f2, n0f.r(-1, 36, 83));
                this.b1.i(12, this.f2);
                this.b1.h(this.f2);
            }
        }
    }

    public final zad Q6(zad zadVar) {
        j51 j51Var;
        pad ladVar;
        if (zadVar != null && (j51Var = this.Y1) != null && ((j51Var.isShowing() && !this.Y1.N) || this.Y1.D1)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                ladVar = new oad(zadVar);
            } else if (i >= 30) {
                ladVar = new nad(zadVar);
            } else if (i >= 29) {
                ladVar = new mad(zadVar);
            } else {
                ladVar = new lad(zadVar);
            }
            ladVar.c(8, uu5.e);
            ladVar.i(8, false);
            return ladVar.b();
        }
        return zadVar;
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
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        nm0 nm0Var;
        o35 o35Var;
        dm0 k;
        c12 c12Var;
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
                presentFragment(new gw1(bundle));
                return;
            }
            boolean z4 = false;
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
                Xb(true, true);
                byte[] bArr = this.k4;
                String str2 = this.l4;
                om1 om1Var = new om1(this, (byte) 0);
                int i6 = oi9.r1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    oi9.y0(currentAccount, parentActivity, a, false, false, arrayList, h41.b0(this), getResourceProvider(), bArr, str2, om1Var);
                }
            } else if (this.g4 == 2) {
                finishFragment();
                qu1 qu1Var = this.p9;
                if (this.E0.getTag() == null) {
                    z4 = true;
                }
                qu1Var.g(true, z4);
            } else {
                TLRPC.User user = this.f;
                if (user != null) {
                    if (user.id == 489000) {
                        Ic(true);
                        return;
                    } else if (this.n) {
                        if (user.bot) {
                            String str3 = this.x8;
                            this.x8 = null;
                            getMessagesController().u5(new pm1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                        String M0 = fg6.M0(2131754050, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.U = M0;
                        alertDialog$Builder.j(fg6.M0(2131747506, null), new nm1(this, (byte) 2));
                        wdVar.S = fg6.M0(2131689472, null);
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        showDialog(wdVar);
                        return;
                    }
                }
                if (ijc.B(user)) {
                    Ic(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.x8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().N4(this.x8, this.f);
                    } else {
                        getSendMessagesHelper().q0(tea.b("/start", this.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.x8 = null;
                    Qc(false);
                    return;
                }
                if (se2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.tb) {
                            if (se2.r0(chat) && (!Y7() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    Xb(true, true);
                                    qh7.s1(this.currentAccount).j(this.e.id, uic.h(this.currentAccount).f(), 0, null, null, true, new rz(this, (byte) 5), new l11(this, context, (byte) 11), null, Y7());
                                    return;
                                }
                                no1 no1Var = this.d6;
                                if (no1Var != null) {
                                    ul.r(no1Var);
                                    this.d6 = null;
                                }
                                boolean Y7 = Y7();
                                Xb(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new rm1(this, Y7, (byte) 0), null, null, Y7);
                                yt7.e().k(yt7.N4, new Object[0]);
                                m7 m7Var = this.Z1;
                                if (m7Var != null && (c12Var = this.b1) != null && c12Var.d(m7Var) && this.c2.getVisibility() != 8 && this.c2.getTag(2131296587) != null) {
                                    qh7.s1(this.currentAccount).Z3.edit().putInt("dialog_bar_vis3" + this.l6, 3).commit();
                                    getNotificationCenter().k(yt7.S0, Long.valueOf(this.l6));
                                    return;
                                }
                                return;
                            } else if (Y7() && this.vb && this.e.in_news) {
                                this.vb = false;
                                ul.r(this.zb);
                                this.yb = true;
                                P4(false, false, false);
                                return;
                            } else if (Y7()) {
                                if (Y7() && !this.tb && getParentActivity() != null) {
                                    boolean z5 = this.e.in_news;
                                    boolean p2 = getMessagesController().p2(this.l6, 0L, null);
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(this.l6);
                                    if (dialog != null && dialog.folder_id == 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    z00 z00Var = this.rb;
                                    if (z00Var == null || !((jta) z00Var.d).e(z00Var)) {
                                        z31 z31Var = this.sb;
                                        if (z31Var != null) {
                                            if (z31Var.m) {
                                                z31Var.b();
                                            }
                                            this.sb = null;
                                        }
                                        z00 z00Var2 = this.rb;
                                        if (z00Var2 == null) {
                                            jta simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                q35 q35Var = this.K;
                                                if (q35Var != null) {
                                                    q35 q35Var2 = this.J;
                                                    if (q35Var2 == null) {
                                                        q35Var2 = q35Var;
                                                    }
                                                    o35 o35Var2 = new o35(q35Var2, q35Var);
                                                    nm0Var = new nm0(o35Var2, o35Var2, o35Var2);
                                                    nm0Var.k = true;
                                                    nm0Var.j = S6();
                                                    wqc wqcVar = this.l1;
                                                    gw1 gw1Var = this.Ca;
                                                    if (gw1Var == null) {
                                                        gw1Var = this;
                                                    }
                                                    uu1 uu1Var = gw1Var.m1;
                                                    nm0Var.h = wqcVar;
                                                    nm0Var.i = uu1Var;
                                                    nm0Var.g = this.F;
                                                    o35Var = o35Var2;
                                                } else {
                                                    nm0Var = this.M;
                                                    o35Var = null;
                                                }
                                                nm0 nm0Var2 = nm0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = c2e.k(this.Da);
                                                }
                                                z00Var2 = new z00(this.d1, new dt1(this), simpleMenuOverlay, nm0Var2, o35Var, k, this.x, this.Da);
                                                this.rb = z00Var2;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) z00Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z5) {
                                            if (p2) {
                                                i3 = 2131232270;
                                                i4 = 2131752304;
                                            } else {
                                                i3 = 2131231515;
                                                i4 = 2131752382;
                                            }
                                            z00Var2.f(i3, fg6.M0(i4, null), false, new rm1(this, p2, (byte) 2));
                                        }
                                        if (z5) {
                                            z00Var2.f(2131232029, fg6.M0(2131752497, null), false, new nn1(this, (byte) 6));
                                            z00Var2.f(2131232203, fg6.M0(2131752276, null), true, new nn1(this, (byte) 7));
                                        } else {
                                            if (z3) {
                                                i = 2131232417;
                                                i2 = 2131743512;
                                            } else {
                                                i = 2131232059;
                                                i2 = 2131754157;
                                            }
                                            z00Var2.f(i, fg6.M0(i2, null), false, new rm1(this, z3, (byte) 3));
                                            z00Var2.f(2131232098, fg6.M0(2131752277, null), true, new nn1(this, (byte) 8));
                                        }
                                        xs1 xs1Var = (xs1) z00Var2.b;
                                        jta jtaVar = (jta) z00Var2.d;
                                        if (!jtaVar.e(z00Var2) && xs1Var.getContainer().isAttachedToWindow() && xs1Var.getContainer().getWidth() != 0) {
                                            z00Var2.w = null;
                                            jtaVar.setOnClosed(new ys0(z00Var2, (byte) 28));
                                            jtaVar.f(z00Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else {
                                Ic(true);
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
                    z2 = true;
                } else {
                    z2 = false;
                }
                xj.r(this, false, chat2, user3, z2, true, false, z, new nm1(this, (byte) 3));
            }
        }
    }

    public final void Q9() {
        if (this.Kc == null) {
            return;
        }
        gi5[] gi5VarArr = {gi5.U0(getParentActivity(), this, this.resourceProvider, new y0(this, gi5VarArr, (byte) 17))};
    }

    public final void Qa(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Qa(java.util.ArrayList, boolean):void");
    }

    public final void Qb(ViewGroup viewGroup) {
        if (this.j0 != null && !this.inPreviewMode && !this.ob && this.Ca == null && (this.fragmentView instanceof FrameLayout)) {
            q35 q35Var = this.K;
            if (q35Var != null) {
                q35 q35Var2 = this.J;
                if (q35Var2 == null) {
                    q35Var2 = q35Var;
                }
                o35 o35Var = new o35(q35Var2, q35Var);
                nm0 nm0Var = new nm0(o35Var, o35Var, o35Var);
                nm0Var.k = true;
                nm0Var.j = S6();
                nm0Var.h = this.l1;
                nm0Var.i = viewGroup;
                nm0Var.g = this.F;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.X0 = nm0Var;
                aVar.Y0 = o35Var;
            }
            this.actionBar.setMenuRise(ul.M(8.0f));
            this.j0.setSubMenuOverlayProvider(new sm1(this, (byte) 0));
        }
    }

    public final void Qc(boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Qc(boolean):void");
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.g4 != 0 || this.s4 != 0 || (chatFull = this.s8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (ijc.z(user) || (this.h == null && ((userFull = this.t8) == null || userFull.ttl_period == 0)))))) {
            r7 r7Var = this.e0;
            if (r7Var != null) {
                r7Var.e(8);
            }
            xr1 xr1Var = this.p1;
            if (xr1Var != null) {
                xr1Var.a.a(false, z);
            }
        } else {
            r7 r7Var2 = this.e0;
            if (r7Var2 != null) {
                r7Var2.e(0);
            }
            xr1 xr1Var2 = this.p1;
            if (xr1Var2 != null) {
                xr1Var2.a.a(true, z);
            }
        }
        r7 r7Var3 = this.v0;
        if (r7Var3 != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && chat.forum) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            r7Var3.e(i2);
        }
        xr1 xr1Var3 = this.p1;
        if (xr1Var3 != null) {
            TLRPC.Chat chat2 = this.e;
            if ((chat2 != null && chat2.linked_community_id != 0) || ((user2 = this.f) != null && user2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            xr1Var3.setCommunityItemVisible(z2);
            final xr1 xr1Var4 = this.p1;
            TLRPC.Chat chat3 = this.e;
            if (chat3 != null && (chat3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = xr1Var4.F;
            ImageView imageView2 = xr1Var4.E;
            if (imageView2 != null && imageView != null) {
                xr1Var4.n0 = z3;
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
                                    xr1 xr1Var5 = xr1Var4;
                                    if (!z5) {
                                        xr1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        xr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    xr1 xr1Var6 = xr1Var4;
                                    if (!z6) {
                                        xr1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        xr1Var6.getClass();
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
                                    xr1 xr1Var5 = xr1Var4;
                                    if (!z5) {
                                        xr1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        xr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    xr1 xr1Var6 = xr1Var4;
                                    if (!z6) {
                                        xr1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        xr1Var6.getClass();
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
            if (!chatFull2.can_delete_channel && se2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || se2.t0(chat4)) {
                    z4 = false;
                }
            }
            r7 r7Var4 = this.u0;
            if (z4) {
                i3 = 0;
            }
            r7Var4.e(i3);
        }
        t();
    }

    public final void R5() {
        if (this.b1 != null && this.k2 == null && getParentActivity() != null) {
            qp0 qp0Var = new qp0(getParentActivity(), this.Da);
            this.k2 = qp0Var;
            this.b1.addView(qp0Var, n0f.o(-1, -2));
            this.b1.i(10, this.k2);
            this.b1.h(this.k2);
        }
    }

    public final ArrayList R6() {
        pu1 pu1Var = this.D0;
        if (pu1Var != null) {
            return pu1Var.Q;
        }
        return null;
    }

    public final boolean R7() {
        if (this.g2 != null && this.s4 == 0) {
            return true;
        }
        return false;
    }

    public final void R8(ArrayList arrayList, long j, o1a o1aVar, boolean z, int i) {
        if (z) {
            vea.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            ul.f3(new ap0(this, j, (byte) 3), 400L);
            o1aVar.dismiss();
        }
    }

    public final void R9(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        gs8 gs8Var = new gs8(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            gs8Var.u2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        gf0 gf0Var = new gf0(getParentActivity());
        hm hmVar = new hm(ul.M(160.0f), 4, gf0Var, false);
        gf0Var.setImageDrawable(hmVar);
        gf0Var.addOnAttachStateChangeListener(new mq1(hmVar, (byte) 0));
        hmVar.j(j, false);
        gs8Var.v2 = true;
        gs8Var.s2 = gf0Var;
        showDialog(gs8Var);
    }

    public final void Ra(View view, float f, float f2, boolean z) {
        k97 k97Var;
        int i;
        int i2;
        if (view instanceof qd2) {
            qd2 qd2Var = (qd2) view;
            k97Var = qd2Var.getMessageObject();
            qd2Var.g1 = f;
            qd2Var.h1 = f2;
            b87 b87Var = qd2Var.ib;
            float f3 = qd2Var.h1;
            b87Var.h = qd2Var.getTranslationX() + f;
            b87Var.i = f3;
            b87Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof km1) {
            k97Var = ((km1) view).getMessageObject();
        } else {
            k97Var = null;
        }
        int Z6 = Z6(k97Var);
        if ((k97Var == null || ((i2 = k97Var.D) != 30 && i2 != 18 && i2 != 25)) && Z6 >= 2 && Z6 != 20 && Z6 != 21) {
            if (k97Var == null || ((i = k97Var.D) != 27 && i != 30 && !k97Var.X4() && !k97Var.r4() && !k97.d3(k97Var.k))) {
                D4(k97Var, z, true);
                Lc();
                Id(false);
            }
        }
    }

    public final void Rb() {
        ul.C3(5.0f, this.A0, null);
        by0.APP_ERROR.a();
        ts1 ts1Var = this.a0;
        for (int i = 0; i < ts1Var.getChildCount(); i++) {
            ul.C3(5.0f, ts1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            ul.C3(5.0f, actionBar.getChildAt(i2), null);
        }
    }

    public final void Rc() {
        Qc(false);
    }

    public final void S4() {
        if (this.ob) {
            return;
        }
        if (b8()) {
            ul.W2(getParentActivity(), this.classGuid);
        } else {
            ul.X2(getParentActivity(), this.classGuid);
        }
    }

    public final void S5() {
        if (getParentActivity() != null && getParentActivity() != null && this.Y1 == null) {
            j51 j51Var = new j51(this, getParentActivity(), this, this.Da, (byte) 1);
            this.Y1 = j51Var;
            j51Var.a1 = a();
            j51 j51Var2 = this.Y1;
            j51Var2.o1 = true;
            j51Var2.d3 = new xt1(this);
        }
    }

    public final t25 S6() {
        gw1 gw1Var = this.Ca;
        if (gw1Var != null) {
            return gw1Var.S6();
        }
        return this.glassEngine;
    }

    public final void S8(xv0 xv0Var, String str) {
        if (qh7.s1(this.currentAccount).R2(true)) {
            xv0Var.run();
            q11.o(getParentActivity(), str, false, null);
            return;
        }
        xj.l0(getParentActivity(), this.Da, str, true, new dp1((byte) 0, xv0Var, this, str));
    }

    public final void S9(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        x4b v = x4b.v(this.currentAccount, false);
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
                File r0 = ul.r0(null, false);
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
                if4.g(e, true);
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
                if (se2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                le8 le8Var = new le8(0, z, true, this);
                if (this.g4 == 9) {
                    le8Var.J = (byte) 1;
                    le8Var.K = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !se2.N(chat) && this.e.slowmode_enabled) {
                        le8Var.J = (byte) 10;
                        le8Var.K = true;
                    } else {
                        if (this.H5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        le8Var.J = b;
                        le8Var.K = z2;
                    }
                }
                le8Var.Y = new mhd(this);
                presentFragment(le8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File t0 = ul.t0(false);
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
                    if4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void Sb() {
        k97 k97Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.o6;
            if (k97Var == null && sparseArrayArr[i].size() != 0) {
                k97Var = (k97) this.G6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        if (getParentActivity() != null && k97Var != null && ((k97.R4(k97Var.k) || k97Var.h4()) && k97Var.F0() != null)) {
            TLRPC.Document F0 = k97Var.F0();
            df4.H(this.currentAccount);
            File L = df4.L(F0, null, false, true);
            TLRPC.Message message = k97Var.k;
            if (message != null && message.attachPath != null && (L == null || !L.exists())) {
                L = new File(k97Var.k.attachPath);
            }
            if (L != null && L.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!k97.L4(k97Var.k) && !k97Var.h4()) {
                    intent.setType(k97Var.u1());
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
                        if4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(L));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, fg6.M0(2131745132, null)), 500);
            }
        }
        B7();
        id(0, true);
        Id(false);
        vd();
    }

    public final void Sc() {
        float f;
        int i;
        d31 d31Var;
        gt1 gt1Var;
        ts1 ts1Var;
        if (this.ca && this.A0 != null) {
            float f2 = 0.0f;
            if (this.Oa <= 0 || this.db != 0.0f) {
                float s7 = s7(ul.M(7.0f));
                if (this.Gb) {
                    f = ul.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(s7, f);
                ft1 ft1Var = this.D1;
                if (ft1Var != null) {
                    i = ul.M(ft1Var.F * 35.0f);
                } else {
                    i = 0;
                }
                float U6 = (U6() * ul.M(43.0f)) + max + i;
                float f3 = this.R9;
                this.S9 = U6;
                this.R9 = t7(z8c.a) + ul.M(4.0f) + this.U9 + U6;
                if (this.actionBar.getVisibility() == 0 || this.Ca != null) {
                    this.R9 += this.actionBar.getMeasuredHeight();
                }
                this.T9 = 0;
                this.R9 = this.R9 + this.Za + this.V9;
                if (this.db != 0.0f && (ts1Var = this.a0) != null && ts1Var.getVisibility() == 0) {
                    float f4 = this.R9;
                    float measuredHeight = this.db * (this.a0.getMeasuredHeight() - ul.M(44.0f));
                    this.R9 = f4 - measuredHeight;
                    f2 = measuredHeight;
                }
                km1 km1Var = this.o3;
                if (km1Var != null) {
                    km1Var.setTranslationY(((this.A0.getTranslationY() + this.R9) + this.Z9) - ul.M(30.0f));
                    float f5 = this.R9;
                    float f6 = this.Z9;
                    this.R9 = f5 + f6;
                    this.T9 = (int) (this.T9 + f6);
                }
                ks1 ks1Var = this.m3;
                if (ks1Var != null) {
                    ks1Var.setTranslationY((((this.A0.getTranslationY() - f2) + this.R9) + this.X9) - ul.M(4.0f));
                }
                Vc();
                cs1 cs1Var = this.A0;
                if (cs1Var != null && this.C0 != null && this.D0 != null) {
                    int paddingTop = cs1Var.getPaddingTop();
                    int paddingBottom = this.A0.getPaddingBottom();
                    z5();
                    if (this.A0.getPaddingTop() != paddingTop || this.A0.getPaddingBottom() != paddingBottom) {
                        P7();
                    }
                    this.A0.setTopGlowOffset((int) ((this.R9 - this.T9) - ul.M(4.0f)));
                    if (f3 != this.R9 && this.Db == 0) {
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
                    if (!j8() && !this.R4 && this.Db == 0 && this.c8 != null && this.A0 != null && ((gt1Var = this.e2) == null || gt1Var.getVisibility() != 0)) {
                        this.A0.scrollBy(0, (int) (f3 - this.R9));
                    }
                }
                this.ca = false;
                z31 z31Var = z31.x;
                if (z31Var != null && (d31Var = z31Var.e) != null) {
                    d31Var.updatePosition();
                }
                z5();
            }
        }
    }

    public final void T4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.T4():void");
    }

    public final void T5(k97 k97Var, f97 f97Var, boolean z) {
        nn1 nn1Var;
        if (k97Var == null) {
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
        nn1 nn1Var2 = new nn1(this, (byte) 20);
        if (z) {
            nn1Var = new nn1(this, (byte) 21);
        } else {
            nn1Var = null;
        }
        nn1 nn1Var3 = nn1Var;
        xj.y(this, user, chat, encryptedChat, chatFull, j, k97Var, this.o6, f97Var, c, i, null, nn1Var2, nn1Var3, this.Da);
    }

    public final f97 T6(long j) {
        return (f97) this.P6.f(j);
    }

    public final boolean T7() {
        if (!fma.C0 && !this.Rb) {
            return false;
        }
        return true;
    }

    public final void T8(xv0 xv0Var, String str) {
        if (qh7.s1(this.currentAccount).R2(false)) {
            xv0Var.run();
            getParentActivity();
            q11.p(str);
            return;
        }
        xj.l0(getParentActivity(), this.Da, str, false, new dp1((byte) 1, xv0Var, this, str));
    }

    public final void T9(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = fg6.M0(2131745966, null);
        if (se2.p0(this.e)) {
            i = 2131745970;
        } else {
            i = 2131745971;
        }
        SpannableStringBuilder U2 = ul.U2(fg6.a0(null, null, i, ai3.s(j)));
        if (l.longValue() > 0) {
            str = fg6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        xj.f0(parentActivity, M0, U2, str, fg6.M0(2131751775, null), new ep1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void Ta(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Ta(int):void");
    }

    public final void Tb(int i, k97 k97Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
        String M0 = fg6.M0(2131745093, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                wdVar.U = fg6.M0(2131754054, null);
            } else {
                String k = pvb.k(new StringBuilder("+"), getUserConfig().f().phone, ud8.g());
                TLRPC.User user2 = this.f;
                wdVar.U = ul.U2(fg6.a0("AreYouSureShareMyContactInfoUser", null, 2131754052, k, nx2.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            wdVar.U = fg6.M0(2131754055, null);
        }
        alertDialog$Builder.j(fg6.M0(2131745134, null), new qf(this, i, k97Var, (byte) 3));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        showDialog(wdVar);
    }

    public final void Tc() {
        FrameLayout frameLayout;
        ts1 ts1Var;
        yx1 yx1Var;
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 29 && (frameLayout = this.W) != null) {
            int width = frameLayout.getWidth();
            int height = this.W.getHeight();
            Rect rect = this.Hd;
            if (width > 0 && height > 0 && (ts1Var = this.a0) != null && ts1Var.getVisibility() == 0 && this.a0.getAlpha() > 0.0f && (yx1Var = this.a0.p2) != null && yx1Var.getVisibility() == 0) {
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
                        int M = ul.M(44.0f);
                        if (z2 && (sendButtonInternal instanceof h02)) {
                            M = Math.max(M, ((h02) sendButtonInternal).l());
                        }
                        int d = f10.d(4.0f, (width - (width - this.a0.getRight())) - M, 0);
                        int d2 = f10.d(4.0f, i, 0);
                        int min = Math.min(height, ul.M(4.0f) + this.a0.p2.getHeight() + i);
                        if (min > d2 && width > d) {
                            if (!this.Jd || rect.left != d || rect.top != d2 || rect.right != width || rect.bottom != min) {
                                rect.set(d, d2, width, min);
                                this.W.setSystemGestureExclusionRects(this.Id);
                                this.Jd = true;
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            if (this.Jd) {
                rect.setEmpty();
                this.W.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
                this.Jd = false;
            }
        }
    }

    public final void U4(int i, View view, boolean z) {
        int i2;
        if (view != null) {
            float f = ((float[]) this.Gd.b)[i];
            float f2 = (1.0f - this.Bd.e) * (1.0f - this.zd.e) * f;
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
                this.m1.addView(this.f1, 3, n0f.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.f1.setTranslationX(n7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.D0.O) {
                TextView textView = new TextView(getParentActivity());
                this.q2 = textView;
                textView.setText(fg6.M0(2131747889, null));
                this.q2.setTextSize(1, 14.0f);
                this.q2.setGravity(17);
                qwb.X(this.q2, svb.Zc, getResourceProvider());
                this.q2.setBackground(new m1a(this.q2, this.m1, ul.M(6.0f), getThemedPaint("paintChatActionBackground")));
                this.q2.setTypeface(ul.o());
                this.q2.setPadding(ul.M(10.0f), ul.M(2.0f), ul.M(10.0f), ul.M(3.0f));
                this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (a8()) {
                f89 f89Var = new f89(getParentActivity(), this.g4, this.s4, this.f4, getResourceProvider());
                this.j1 = f89Var;
                int M = ul.M(24.0f);
                f89 f89Var2 = this.j1;
                uu1 uu1Var = this.m1;
                Paint themedPaint = getThemedPaint("paintChatActionBackground");
                int i3 = svb.a;
                f89Var.setBackground(new m1a(f89Var2, uu1Var, M, themedPaint));
                this.f1.addView(this.j1, n0f.e(-2, -2, 17));
                this.l1.d(this.j1, this.m1, new un0((byte) 24), false);
            } else if (this.g4 == 6) {
                Activity parentActivity = getParentActivity();
                TL_account.TL_businessChatLink tL_businessChatLink = this.e4;
                nvb resourceProvider = getResourceProvider();
                ?? linearLayout = new LinearLayout(parentActivity);
                linearLayout.setOrientation(1);
                int i4 = svb.Zc;
                svb.w0(i4, resourceProvider);
                svb.v0(i4);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231101);
                linearLayout.addView(imageView, n0f.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                qwb.X(textView2, i4, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(ul.M(208.0f));
                textView2.setText(ul.U2(fg6.M0(2131752676, null)));
                linearLayout.addView(textView2, n0f.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                qwb.X(textView3, i4, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(ul.M(208.0f));
                String str2 = tL_businessChatLink.link;
                v51[] v51VarArr = v51.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(svb.Z(503316480, 503316480, 5, 5));
                textView3.setPadding(ul.M(7.0f), 0, ul.M(7.0f), 0);
                textView3.setOnClickListener(new t(tL_businessChatLink, this, (byte) 26));
                linearLayout.addView(textView3, n0f.t(-2, -2, 49, 17, 0, 17, 17));
                this.k1 = linearLayout;
                linearLayout.setBackground(new m1a(this.k1, this.m1, ul.M(24.0f), getThemedPaint("paintChatActionBackground")));
                this.f1.addView(this.k1, n0f.e(-2, -2, 17));
            } else if ((this.aa != null && this.f != null && !this.n) || (this.t8 != null && a() != getUserConfig().e() && ((this.t8.contact_require_premium && !getUserConfig().p()) || this.t8.send_paid_messages_stars > x4b.v(this.currentAccount, false).m().amount))) {
                this.h1 = new br1(this, getParentActivity(), this.currentAccount, this.aa, this.Da);
                Xc();
                this.h1.setListener(new cq1(this, (byte) 3));
                LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                this.g1 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g1.setGravity(17);
                this.g1.addView(this.h1, n0f.e(-2, -2, 17));
                this.f1.addView(this.g1, n0f.e(-1, -2, 17));
                TLRPC.UserFull userFull = this.t8;
                if (userFull != null && (tL_businessIntro2 = userFull.business_intro) != null) {
                    this.h1.c(tL_businessIntro2.title, tL_businessIntro2.description);
                    this.h1.setSticker(this.t8.business_intro.sticker);
                }
                Wc();
            } else if (this.h == null) {
                if (this.x4 && this.g4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    uu1 uu1Var2 = this.m1;
                    ew1 ew1Var = this.Da;
                    LinearLayout linearLayout3 = new LinearLayout(parentActivity2);
                    int M2 = ul.M(18.0f);
                    if (ew1Var != null) {
                        paint = ew1Var.e("paintChatActionBackground");
                    } else {
                        paint = null;
                    }
                    if (paint == null) {
                        paint = svb.U0("paintChatActionBackground");
                    }
                    int i5 = svb.a;
                    linearLayout3.setBackground(new m1a(linearLayout3, uu1Var2, M2, paint));
                    linearLayout3.setPadding(ul.M(16.0f), ul.M(12.0f), ul.M(16.0f), ul.M(12.0f));
                    linearLayout3.setOrientation(1);
                    gf0 gf0Var = new gf0(parentActivity2);
                    if (svb.i1(ew1Var)) {
                        i = svb.Ja;
                    } else {
                        i = svb.Zc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    er8.v(textView4, 1, 15.0f);
                    qwb.X(textView4, i, ew1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(ul.M(210.0f));
                    textView4.setText(fg6.M0(2131754257, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    qwb.X(textView5, i, ew1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(ul.M(160.0f));
                    textView5.setText(fg6.M0(2131743618, null));
                    linearLayout3.addView(gf0Var, n0f.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout3.addView(textView4, n0f.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout3.addView(textView5, n0f.r(-2, -2, 1));
                    TLRPC.Document V = yw6.d0(uic.t0).V("🥳");
                    if (V != null) {
                        xnb d = sr3.d(V.thumbs, svb.c7, 0.2f, false);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        gf0Var.o(sr5.b(V), null, "tgs", d, null);
                    }
                    this.f1.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!j8() && this.g4 == 0 && (((user2 = this.f) != null && user2.self) || ((chat = this.e) != null && chat.creator && !se2.V(chat)))) {
                    Activity parentActivity3 = getParentActivity();
                    uu1 uu1Var3 = this.m1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    aa2 aa2Var = new aa2(parentActivity3, uu1Var3, i2, this.Da);
                    this.n1 = aa2Var;
                    this.f1.addView(aa2Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.n1.setStatusText(ul.U2(fg6.M0(2131749185, null)));
                    }
                } else {
                    if (j8() && this.g4 == 0) {
                        str = this.v4 ? fg6.M0(2131747905, null) : fg6.M0(2131747847, null);
                    } else if (this.g4 == 1) {
                        str = fg6.M0(2131747840, null);
                    } else {
                        TLRPC.User user3 = this.f;
                        if (user3 != null) {
                            long j = user3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && qh7.K2(user3)) {
                                str = fg6.M0(2131749296, null);
                            }
                        }
                        if (this.g4 != 8 && ((user = this.f) == null || user.self || user.deleted || this.n)) {
                            str = fg6.M0(2131747872, null);
                        }
                    }
                    if (str == null) {
                        this.h1 = new cr1(this, getParentActivity(), this.currentAccount, this.aa, this.Da);
                        Xc();
                        this.h1.setListener(new cq1(this, (byte) 4));
                        TLRPC.UserFull userFull2 = this.t8;
                        if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null) {
                            this.h1.c(tL_businessIntro.title, tL_businessIntro.description);
                            this.h1.setSticker(this.t8.business_intro.sticker);
                        }
                        LinearLayout linearLayout4 = new LinearLayout(getParentActivity());
                        this.g1 = linearLayout4;
                        linearLayout4.setOrientation(1);
                        this.g1.setGravity(17);
                        this.g1.addView(this.h1, n0f.e(-2, -2, 17));
                        this.f1.addView(this.g1, n0f.e(-1, -2, 17));
                        Wc();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.q2 = textView6;
                    textView6.setText(str);
                    this.q2.setTextSize(1, 14.0f);
                    this.q2.setGravity(17);
                    qwb.X(this.q2, svb.Zc, getResourceProvider());
                    this.q2.setBackground(new m1a(this.q2, this.m1, ul.M(30.0f), getThemedPaint("paintChatActionBackground")));
                    this.q2.setTypeface(ul.o());
                    this.q2.setPadding(ul.M(9.0f), ul.M(2.0f), ul.M(9.0f), ul.M(3.0f));
                    this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.n1 = new aa2(getParentActivity(), this.m1, 0, this.Da);
                int i6 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                aa2 aa2Var2 = this.n1;
                TLRPC.User user4 = this.f;
                if (i6 == 0) {
                    aa2Var2.setStatusText(fg6.a0(null, null, 2131751091, ijc.k(user4, true)));
                } else {
                    aa2Var2.setStatusText(fg6.a0(null, null, 2131751092, ijc.k(user4, true)));
                }
                this.f1.addView(this.n1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final float U6() {
        gw1 gw1Var = this.Ca;
        if (gw1Var != null) {
            this = gw1Var;
        }
        qs1 qs1Var = this.E1;
        if (qs1Var == null) {
            return 0.0f;
        }
        return qs1Var.b;
    }

    public final boolean U7() {
        if (!se2.c0(this.e) || this.x4) {
            if (se2.p0(this.e) && c() == 0 && !this.i4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void U8(java.lang.String r9, defpackage.k97 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.U8(java.lang.String, k97, boolean):void");
    }

    public final void U9(long j, long j2) {
        x4b.v(this.currentAccount, false).z(j, j2, new mo1(this, j, j2, (byte) 0));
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
                if ((eVar instanceof gw1) && ((gw1) eVar).l6 == this.y8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = ai3.B(this.y8);
                long j = this.y8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = ai3.D(j);
                    long j2 = this.y8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                B4();
                presentFragment(new gw1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final boolean Ub() {
        if (U7() && this.F5 == null && this.H5 == null) {
            if (this.g4 != 8 && U7() && this.e != null) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.e.id, 1L);
                if (this.g4 != 8) {
                    if (f != null) {
                        if (f.closed && !se2.i(this.currentAccount, this.e, f)) {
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

    public final void Uc(boolean z) {
        qm6 qm6Var;
        ArrayList arrayList;
        boolean z2;
        pu1 pu1Var;
        pu1 pu1Var2;
        f97 f97Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        k97 k97Var;
        ArrayList arrayList2 = new ArrayList(yw6.d0(this.currentAccount).Z0);
        if (this.Qb == null) {
            this.Qb = new qm6();
        }
        qm6 qm6Var2 = this.Pb;
        if (qm6Var2 == null) {
            this.Pb = new qm6();
        } else {
            qm6Var2.b();
        }
        this.D0.Q.clear();
        this.Qb.b();
        qm6 qm6Var3 = null;
        qm6 qm6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            qm6Var = this.P6;
            arrayList = this.M6;
            z2 = true;
            if (i >= size) {
                break;
            }
            k97 k97Var2 = (k97) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    k97Var = (k97) arrayList.get(i2);
                    if (k97.B0(k97Var.k) == k97.B0(k97Var2.k) && k97Var.f1() == k97Var2.f1()) {
                        break;
                    }
                    i2++;
                } else {
                    k97Var = null;
                    break;
                }
            }
            if (k97Var2.m1 == 0) {
                if (k97Var == null) {
                    k97Var2.K(true);
                } else {
                    k97Var2.z0 = k97Var.z0;
                    k97Var2.y0 = k97Var.y0;
                }
            }
            if (k97Var != null) {
                k97Var2.n2 = k97Var.n2;
                if (this.D0.O && k97Var2.m1 != 0) {
                    k97Var.N(k97Var2);
                } else {
                    k97Var2.N(k97Var);
                }
            } else if (k97Var2.m1 == 0) {
                int i3 = Od;
                Od = i3 + 1;
                k97Var2.m1 = i3;
            }
            k97Var2.W2 = null;
            TLRPC.Message message2 = k97Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            k97Var2.P3();
            if (k97Var2.A2()) {
                f97 f97Var2 = (f97) qm6Var.f(k97Var2.e1());
                if (f97Var2 == null) {
                    f97Var2 = new f97();
                    f97Var2.n = this.pb;
                    long d1 = k97Var2.d1();
                    f97Var2.a = d1;
                    qm6Var.k(d1, f97Var2);
                } else if (qm6Var3 == null || qm6Var3.h(k97Var2.d1()) < 0) {
                    if (qm6Var4 == null) {
                        qm6Var4 = new qm6();
                    }
                    qm6Var4.k(k97Var2.d1(), f97Var2);
                }
                ArrayList arrayList3 = f97Var2.d;
                if (qm6Var3 == null) {
                    qm6Var3 = new qm6();
                }
                qm6Var3.k(f97Var2.a, f97Var2);
                if (f97Var2.d(k97Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((k97) arrayList3.get(i4)).f1() != k97Var2.f1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(k97Var2);
                            break;
                        }
                    }
                }
            } else if (k97Var2.e1() != 0) {
                k97Var2.k.grouped_id = 0L;
                k97Var2.e = 0L;
            }
            this.D0.Q.add(k97Var2);
            this.Qb.k(k97Var2.f1(), k97Var2);
            i++;
        }
        if (qm6Var3 != null) {
            for (int i5 = 0; i5 < qm6Var3.m(); i5++) {
                f97 f97Var3 = (f97) qm6Var3.n(i5);
                Collections.sort(f97Var3.d, new va((byte) 20));
                f97Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.F3 != null && TextUtils.isEmpty(this.I3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                k97 k97Var3 = (k97) arrayList.get(i6);
                if (k97Var3 != null && (message = k97Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= k97Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.F3.f(k97Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(k97Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            k97 k97Var4 = (k97) arrayList4.get(i8);
            if (!this.Qb.d(k97Var4.f1())) {
                k97Var4.W2 = null;
                TLRPC.Message message3 = k97Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.D0.Q.add(k97Var4);
                this.Qb.k(k97Var4.f1(), k97Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.D0.Q.size();
            pu1Var = this.D0;
            if (i9 >= size2) {
                break;
            }
            k97 k97Var5 = (k97) pu1Var.Q.get(i9);
            if (k97Var5.A2() && (f97Var = (f97) qm6Var.f(k97Var5.d1())) != null) {
                ArrayList arrayList5 = f97Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    k97 k97Var6 = (k97) arrayList5.get(size3);
                    if (k97Var6 != k97Var5 && !this.Qb.d(k97Var6.f1())) {
                        this.D0.Q.add(i9, k97Var6);
                        this.Qb.k(k97Var6.f1(), k97Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(pu1Var.Q, new va((byte) 21));
        k97 k97Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.D0.Q.size();
            pu1Var2 = this.D0;
            if (i10 >= size4) {
                break;
            }
            k97 k97Var8 = (k97) pu1Var2.Q.get(i10);
            if (this.pb && k97Var8 != null && i10 == 0) {
                Va(i10, k97Var8);
                i10++;
            }
            if (!this.pb && k97Var7 != null && k97Var8.X != k97Var7.X) {
                Va(i10, k97Var7);
                i10++;
            }
            qm6 qm6Var5 = this.Pb;
            int i11 = k97Var8.X;
            ArrayList arrayList6 = (ArrayList) qm6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = xg4.s(this.Pb, i11);
            }
            arrayList6.add(k97Var8);
            if (this.pb && k97Var7 != null && i11 != k97Var7.X) {
                Va(i10, k97Var8);
                i10++;
            }
            if (!this.pb && i10 >= this.D0.Q.size() - 1) {
                Va(this.D0.Q.size(), k97Var8);
                i10++;
            }
            i10++;
            k97Var7 = k97Var8;
        }
        pu1Var2.P = yw6.d0(this.currentAccount).Z1();
        if (z) {
            this.D0.O();
            this.D0.J(true);
            if (this.D0.O ? getMediaDataController().M0 == 0 || !this.D0.Q.isEmpty() : !this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                z2 = false;
            }
            tc(z2);
            if (this.A0 != null) {
                U5(false);
                if (this.D0.O ? getMediaDataController().M0 != 0 || !this.D0.Q.isEmpty() : this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                    this.f1.setVisibility(8);
                    this.A0.setEmptyView(null);
                    return;
                }
                this.A0.setEmptyView(this.f1);
                cs1 cs1Var = this.A0;
                cs1Var.P0(cs1Var.D1());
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
            ul.v1(getParentActivity().getCurrentFocus());
            z86.i1(this, this.S1, this.T1, this.l6, false);
        }
        return z;
    }

    public final int V6(k97 k97Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        qd2 qd2Var = this.K9;
        if (qd2Var == null) {
            qd2 qd2Var2 = new qd2(getParentActivity(), this.currentAccount, true, this.bb, this.Da);
            this.K9 = qd2Var2;
            qd2Var = qd2Var2;
        }
        if (this.e == null && !ijc.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        qd2Var.h6 = z2;
        qd2 qd2Var3 = this.K9;
        int i = this.g4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        qd2Var3.j6 = z3;
        if (i == 3 && this.ob) {
            z4 = true;
        } else {
            z4 = false;
        }
        qd2Var3.k6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        qd2Var3.l6 = z5;
        if (se2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        qd2Var3.m6 = z6;
        this.K9.Y6 = R7();
        this.K9.Z6 = e8();
        this.K9.a7 = d8();
        return this.K9.q0(k97Var, (f97) this.P6.f(k97Var.d1()), z);
    }

    public final boolean V7() {
        return ijc.w(this.f);
    }

    public final void V8(String str) {
        o.c(str, this.currentAccount, this.m1, null, this.Da);
    }

    public final void V9(ArrayList arrayList) {
        d9c d9cVar;
        if (arrayList != null && (d9cVar = this.g2) != null && d9cVar.U) {
            for (int i = 0; i < arrayList.size(); i++) {
                k97 k97Var = (k97) arrayList.get(i);
                if (k97Var != null && k97Var.D == 36) {
                    TLRPC.MessageMedia o1 = k97.o1(k97Var.k);
                    ConcurrentHashMap concurrentHashMap = z8d.a;
                    if (o1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!k97Var.U2) {
                            k97Var.U2 = true;
                            k97Var.n0(null);
                        }
                    }
                }
                if (k97Var != null && k97Var.Q2() && !k97Var.P3() && k97Var.d1() != 0 && !k97Var.U2) {
                    k97Var.U2 = true;
                    k97Var.n0(null);
                }
            }
        }
    }

    public final void Va(int i, k97 k97Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = fg6.u(k97Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(k97Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        k97 k97Var2 = new k97(this.currentAccount, tL_message, false, false);
        k97Var2.D = 10;
        k97Var2.U = 1;
        k97Var2.l0 = true;
        k97Var2.m1 = r7(k97Var.X);
        this.D0.Q.add(i, k97Var2);
    }

    public final void Vb() {
        if (getParentActivity() == null) {
            return;
        }
        h41.b0(this).t(fg6.M0(2131743430, null), this.Da).j();
    }

    public final void Vc() {
        int i;
        js1 js1Var = this.n3;
        if (js1Var == null) {
            return;
        }
        js1Var.setTranslationX(n7() / 2.0f);
        this.n3.setTranslationY((((this.A0.getTranslationY() + this.R9) + this.Y9) - ul.M(4.0f)) + ul.M(28.0f));
        float i2 = Utilities.i(ul.z1(this.Y9, -this.n3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.n3.setAlpha(this.x3 * i2);
        js1 js1Var2 = this.n3;
        if (this.x3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        js1Var2.setVisibility(i);
        float T1 = ul.T1(0.5f, 1.0f, i2);
        this.n3.setScaleX(T1);
        this.n3.setScaleY(T1);
    }

    public final void W4() {
        qd2 qd2Var;
        eu1 eu1Var;
        int i;
        if (!this.Pc && this.U3 && this.A0.H && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof qd2) {
                        qd2Var = (qd2) childAt;
                        if (qd2Var.getMessageObject() != null && qd2Var.getMessageObject().k != null && qd2Var.getMessageObject().k.video_processing_pending) {
                            if (qd2Var.getCurrentPosition() != null) {
                                if (qd2Var.getMessageObject() != null && (qd2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = qd2Var.getCurrentPosition().l;
                                    if (qd2Var.getMessageObject().P3()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            qd2Var.getLocationInWindow(iArr);
                            float timeY = qd2Var.getTimeY() + iArr[1];
                            if (timeY >= ul.M(240.0f) && timeY <= (ul.q.y - ul.M(25.0f)) - ul.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    qd2Var = null;
                    break;
                }
            }
            if (qd2Var != null) {
                this.Pc = true;
                eu1 eu1Var2 = new eu1(this, getParentActivity());
                eu1Var2.q(true);
                eu1Var2.L = Layout.Alignment.ALIGN_CENTER;
                eu1Var2.d = 3500L;
                eu1Var2.U = true;
                eu1Var2.e = true;
                eu1Var2.h = ul.M(150.0f);
                eu1Var2.r(8.0f);
                this.Q1 = eu1Var2;
                eu1Var2.u(fg6.M0(2131743195, null));
                this.Q1.l(this.L);
                this.m1.addView(this.Q1, n0f.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                qd2Var.getLocationInWindow(iArr);
                this.R1 = qd2Var.getTimeY() + iArr[1];
                this.Q1.setTranslationY(((-eu1Var.getTop()) - ul.M(120.0f)) + this.R1);
                this.Q1.p(0.0f, (qd2Var.P9 / 2.0f) + (-ul.M(16.0f)) + iArr[0] + qd2Var.R9);
                this.Q1.w();
                return;
            }
            ul.r(new rz(this, (byte) 12));
            ul.f3(new rz(this, (byte) 12), 2000L);
        }
    }

    public final void W5() {
        if (this.X3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.g4;
        if (i == 3) {
            tL_message.message = fg6.M0(2131745567, null);
        } else if (i == 9) {
            tL_message.message = fg6.M0(2131742393, null);
        } else {
            tL_message.message = fg6.M0(2131752645, null);
        }
        tL_message.id = 0;
        k97 k97Var = new k97(this.currentAccount, tL_message, false, false);
        this.X3 = k97Var;
        k97Var.D = 10;
        k97Var.U = 1;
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
            intent.putExtra("sms_body", nx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void W9() {
        this.R4 = true;
        if (this.E6) {
            gk7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new q40(messagesStorage, c(), this.l6, new jo1(this, (byte) 1), (byte) 11));
            return;
        }
        gk7 messagesStorage2 = getMessagesStorage();
        TLRPC.TL_messages_getUnreadMentions tL_messages_getUnreadMentions = new TLRPC.TL_messages_getUnreadMentions();
        tL_messages_getUnreadMentions.peer = getMessagesController().j1(this.l6);
        tL_messages_getUnreadMentions.limit = 1;
        if (this.x4) {
            tL_messages_getUnreadMentions.top_msg_id = (int) this.s4;
            tL_messages_getUnreadMentions.flags |= 1;
        }
        tL_messages_getUnreadMentions.add_offset = this.D6 - 1;
        getConnectionsManager().sendRequest(tL_messages_getUnreadMentions, new dm(this, messagesStorage2, (byte) 16));
    }

    public final void Wa(Bundle bundle, k97 k97Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && se2.V(chat) && !se2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().M0(Long.valueOf(this.e.linked_monoforum_id)) != null && !se2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                qh7 messagesController = getMessagesController();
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
        TLRPC.Message message = k97Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = ai3.n(peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final void Wb(qd2 qd2Var) {
        if (getParentActivity() != null && qd2Var != null && qd2Var.O9 != null && qd2Var.getPrimaryMessageObject() != null && qd2Var.getPrimaryMessageObject().k != null && qd2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().a4.getBoolean("bizbothint", false)) {
            getMessagesController().a4.edit().putBoolean("bizbothint", true).apply();
            if (!this.Ob) {
                this.Ob = true;
                if (this.O1 != null) {
                    return;
                }
                uk5 uk5Var = new uk5(getParentActivity(), 3);
                uk5Var.q(true);
                uk5Var.L = Layout.Alignment.ALIGN_NORMAL;
                uk5Var.d = -1L;
                uk5Var.U = true;
                uk5Var.e = true;
                uk5Var.j(true);
                uk5Var.r(8.0f);
                this.O1 = uk5Var;
                uk5Var.u(ul.U2(fg6.M0(2131748342, null)));
                this.O1.l(this.L);
                uk5 uk5Var2 = this.O1;
                uk5Var2.h = uk5.a(uk5Var2.getText(), this.O1.getTextPaint());
                this.m1.addView(this.O1, n0f.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.m1.post(new qk1(this, qd2Var, (byte) 5));
            }
        }
    }

    public final void Wc() {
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
                dr1 dr1Var = new dr1(this, getResourceProvider(), getParentActivity());
                this.i1 = dr1Var;
                b7f.b(dr1Var, 0.02f, 1.2f);
                this.i1.setOnClickListener(new tm1(this, (byte) 14));
            }
            dr1 dr1Var2 = this.i1;
            if (dr1Var2 != null) {
                if (!z) {
                    dr1Var2.setVisibility(8);
                    return;
                }
                dr1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.t8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.t8.business_intro.title)) {
                    i = 2131749248;
                } else {
                    i = 2131749249;
                }
                String a0 = fg6.a0(null, null, i, ijc.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    hz8 hz8Var = new hz8(a0.substring(indexOf2, indexOf));
                    if (hz8Var.c != -1) {
                        hz8Var.c = -1;
                        hz8Var.invalidateSelf();
                    }
                    hz8Var.a(503316480);
                    hz8Var.setBounds(0, 0, hz8Var.getIntrinsicWidth(), ul.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(hz8Var), indexOf2, indexOf, 33);
                }
                this.i1.setCustomText(spannableStringBuilder);
                this.i1.setOverrideTextMaxWidth(uk5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.i1.getParent() != null && (!z || this.i1.getParent() != this.g1)) {
                    ((ViewGroup) this.i1.getParent()).removeView(this.i1);
                }
                if (z) {
                    ViewParent parent = this.i1.getParent();
                    LinearLayout linearLayout = this.g1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.i1, n0f.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
            }
        }
    }

    public final void X4(boolean z) {
        if (this.f7 == 0) {
            if (z && !this.g7.isEmpty()) {
                this.f7 = System.currentTimeMillis();
            } else {
                this.f7 = 1L;
            }
            g8();
            cs1 cs1Var = this.A0;
            if (cs1Var != null) {
                cs1Var.invalidate();
            }
        }
    }

    public final void X5() {
        if (this.Y3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = fg6.M0(2131742394, null);
        tL_message.id = 0;
        k97 k97Var = new k97(this.currentAccount, tL_message, false, false);
        this.Y3 = k97Var;
        k97Var.D = 10;
        k97Var.U = 1;
    }

    public final gca X6() {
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
        return new gca(obj);
    }

    public boolean X7() {
        if (this.m1.getKeyboardHeight() > ul.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void X8(TLRPC.ReactionCount reactionCount) {
        M5(true);
        r3a.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Da);
    }

    public final void X9(boolean z) {
        TLRPC.Chat chat;
        if (this.Ga == null && (chat = this.e) != null && se2.k(chat) && this.a0 != null && !se2.p0(this.e)) {
            TLRPC.TL_channels_sendAsPeers L1 = getMessagesController().L1(this.l6, false);
            this.Ga = L1;
            if (L1 != null) {
                this.a0.G2(false, z);
            }
        }
    }

    public final boolean Xa(View view, RectF rectF) {
        if (rectF != null && this.A0 != null && view != null) {
            RectF rectF2 = this.Dc;
            rectF2.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
            return !rectF2.intersect(rectF);
        }
        return false;
    }

    public final void Xb(boolean z, boolean z2) {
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
            if (!chat.in_news && se2.r0(chat)) {
                i3 = svb.Hi;
            } else {
                i3 = svb.Di;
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
                ys1 ys1Var = this.E0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ys1Var, property, 0.1f);
                ys1 ys1Var2 = this.E0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ys1Var2, property2, 0.1f);
                ys1 ys1Var3 = this.E0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(ys1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.J0, property, 1.0f), ObjectAnimator.ofFloat(this.J0, property2, 1.0f), ObjectAnimator.ofFloat(this.J0, property3, 1.0f));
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
            this.W0.addListener(new a8((byte) 14, this, z));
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
        ys1 ys1Var4 = this.E0;
        if (!z && !this.F0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        ys1Var4.setVisibility(i2);
        db6 db6Var = this.G0;
        if (z || !this.F0) {
            i4 = 4;
        }
        db6Var.setVisibility(i4);
        ys1 ys1Var5 = this.E0;
        if (!z && !this.F0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        ys1Var5.setScaleX(f3);
        db6 db6Var2 = this.G0;
        if (!z && this.F0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        db6Var2.setScaleX(f4);
        ys1 ys1Var6 = this.E0;
        if (!z && !this.F0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        ys1Var6.setScaleY(f5);
        db6 db6Var3 = this.G0;
        if (!z && this.F0) {
            f8 = 1.0f;
        }
        db6Var3.setScaleY(f8);
        ys1 ys1Var7 = this.E0;
        if (!z && !this.F0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        ys1Var7.setAlpha(f6);
        db6 db6Var4 = this.G0;
        if (!z && this.F0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        db6Var4.setAlpha(f7);
    }

    public final void Xc() {
        boolean z;
        int i;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        String a0;
        if (this.h1 == null) {
            return;
        }
        String str = null;
        if (se2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().u1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !se2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = fg6.a0(null, null, 2131743944, ai3.s(-j2), fg6.E(j, ','));
                } else {
                    a0 = fg6.a0(null, null, 2131743927, ai3.s(-j2));
                }
                SpannableStringBuilder S2 = ul.S2(c7b.U0(a0, 1.0f, null));
                if (i2 > 0) {
                    str = fg6.M0(2131748216, null);
                }
                this.h1.b(true, true, S2, str, new View.OnClickListener(this) {
                    public final gw1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r4;
                        long j3 = j;
                        gw1 gw1Var = this.b;
                        switch (b) {
                            case 0:
                                gw1Var.I9(j3);
                                return;
                            default:
                                gw1Var.J9(j3);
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
                    sb2 sb2Var = this.h1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().N3()) {
                        i = 2131748325;
                    } else {
                        i = 2131748326;
                    }
                    sb2Var.b(z2, false, ul.U2(fg6.a0(null, null, i, ai3.s(this.l6))), fg6.M0(2131748282, null), new b20((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    sb2 sb2Var2 = this.h1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb2Var2.b(z, false, ul.S2(c7b.U0(fg6.a0(null, null, 2131748324, ai3.s(this.l6), fg6.E(this.t8.send_paid_messages_stars, ',')), 1.0f, null)), fg6.M0(2131748216, null), new View.OnClickListener(this) {
                        public final gw1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r4;
                            long j32 = j3;
                            gw1 gw1Var = this.b;
                            switch (b) {
                                case 0:
                                    gw1Var.I9(j32);
                                    return;
                                default:
                                    gw1Var.J9(j32);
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

    public final void Y4(CharSequence charSequence) {
        boolean z;
        TLRPC.WebPage webPage;
        k97 k97Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        k97 k97Var2 = this.H5;
        if (k97Var2 != null && (message = k97Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.x5 != null && k97Var2 != null) {
            int i = k97Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.Y5) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            ul.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (o97.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        if4.g(e2, true);
                    }
                }
                if (z) {
                    this.Y5 = null;
                    ts1 ts1Var = this.a0;
                    if (ts1Var != null) {
                        ts1Var.M3 = null;
                        ts1Var.N3 = true;
                    }
                    o97 o97Var = this.x5;
                    if (o97Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = ts1Var.getFieldText();
                        k97 k97Var3 = this.F5;
                        if (k97Var3 == this.m4) {
                            k97Var = null;
                        } else {
                            k97Var = k97Var3;
                        }
                        o97Var.e(i2, null, fieldText, k97Var, this.D5, this.H5);
                    }
                    B6();
                    D6();
                }
            }
        }
    }

    public final boolean Y5(android.view.View r94, boolean r95, boolean r96, float r97, float r98, boolean r99, boolean r100, boolean r101) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Y5(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final boolean Y7() {
        if (se2.V(this.e) && !j8() && this.g4 == 0 && getMessagesController().F3()) {
            return true;
        }
        return false;
    }

    public final void Y8(qd2 qd2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        sy5 L = sy5.L(this, qd2Var);
        o1a o1aVar = new o1a(getParentActivity(), this.Da);
        L.p = new kn1(o1aVar, (byte) 0);
        if (z && getMessagesController().n4.x0.f) {
            L.b(2131231281, fg6.M0(2131742590, null), new pm1(this, str, (byte) 9), false);
        }
        L.b(2131232111, fg6.M0(2131742745, null), new tn1(this, o1aVar, str, (byte) 1), false);
        if (z) {
            L.b(2131232362, fg6.M0(2131742463, null), new pm1(this, str, (byte) 10), false);
            L.k();
            TLRPC.User user = userArr[0];
            if (user != null) {
                L.j(this.currentAccount, user.id, new qk1(this, userArr, (byte) 8));
            } else {
                L.p(13, -1, fg6.M0(2131742791, null));
            }
        }
        o1aVar.e(L);
        o1aVar.f(qd2Var, characterStyle, null, false);
        showDialog(o1aVar);
    }

    public final void Y9(k97 k97Var, boolean z, boolean z2) {
        if (k97Var != null && k97Var.r4()) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = k97Var.R0;
            tL_messages_clickSponsoredMessage.media = z;
            tL_messages_clickSponsoredMessage.fullscreen = z2;
            getConnectionsManager().sendRequest(tL_messages_clickSponsoredMessage, null);
        }
    }

    public final void Ya() {
        fs1 fs1Var;
        if (this.Db != 0 && !this.Bb && (fs1Var = this.C0) != null) {
            fs1Var.G = true;
        }
        if (this.Gb) {
            this.Gb = false;
            N7();
        }
        this.Db = 0;
        this.Eb = Integer.MIN_VALUE;
    }

    public final void Yb(Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = fg6.M0(2131752687, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131752688, null);
        alertDialog$Builder.j(fg6.M0(2131751364, null), new he(runnable, (byte) 5));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, getResourceProvider());
        }
    }

    public final void Yc(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Yc(boolean):void");
    }

    public final void Z4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Z4():void");
    }

    public final int Z6(defpackage.k97 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.Z6(k97):int");
    }

    public final boolean Z7() {
        if (this.e != null) {
            return getMessagesController().m2(this.e);
        }
        qh7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.t8;
        messagesController.getClass();
        return qh7.Q2(userFull);
    }

    public final void Z8(Object[] objArr, icb icbVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                h41 h41Var = new h41(icbVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744443;
                } else {
                    i = 2131744444;
                }
                z31 q = h41Var.q(document, fg6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final jr1 Z9(qd2 qd2Var, CharacterStyle characterStyle) {
        p11 p11Var = this.yc;
        if (p11Var != null) {
            p11Var.a(true);
            this.yc = null;
        }
        if (characterStyle != null && qd2Var != null && qd2Var.getMessageObject() != null) {
            jr1 jr1Var = new jr1(this, qd2Var.getMessageObject().f1(), characterStyle, qd2Var, (byte) 0);
            this.yc = jr1Var;
            return jr1Var;
        }
        this.yc = null;
        return null;
    }

    public final void Za() {
        int i;
        this.V4.clear();
        this.X4.clear();
        this.Z4 = 0;
        this.d5 = 0;
        this.e5 = 0;
        id(0, true);
        yw6 mediaDataController = getMediaDataController();
        long a = a();
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull == null) {
            i = 0;
        } else {
            i = chatFull.pinned_msg_id;
        }
        mediaDataController.T0(0, i, a);
        this.f5 = true;
        jd();
    }

    public final void Zb(int i) {
        int i2;
        int i3;
        if (getParentActivity() != null && this.e != null) {
            TextPaint textPaint = new TextPaint(1);
            to9.p(textPaint, ul.M(15.0f));
            SpannableStringBuilder U2 = ul.U2(fg6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, ul.M(120.0f), TextUtils.TruncateAt.END)));
            if (i == 2131752426) {
                i2 = 2131623980;
            } else if (i == 2131752233) {
                i2 = 2131623984;
            } else if (i == 2131752381) {
                i2 = 2131624055;
            } else if (i == 2131752303) {
                i2 = 2131624061;
            } else {
                i2 = 0;
            }
            if (i2 != 0) {
                h41 b0 = h41.b0(this);
                b0.getClass();
                qk8 qk8Var = new qk8(b0.X(), b0.c, null, U2);
                qk8Var.c.f(i2, 24, 24, null);
                z31 b = b0.b(qk8Var, 1780);
                b.l = true;
                d31 d31Var = b.e;
                d31Var.pillStyle = true;
                d31Var.f();
                b.a = 1313167187;
                this.sb = b;
                b.j();
                return;
            }
            if (i == 2131752272) {
                i3 = 2131232467;
            } else if (i == 2131752489) {
                i3 = 2131232453;
            } else {
                i3 = 2131232456;
            }
            Drawable mutate = getParentActivity().getResources().getDrawable(i3).mutate();
            h41 b02 = h41.b0(this);
            b02.getClass();
            z31 b2 = b02.b(new qk8(b02.X(), b02.c, mutate, U2), 1780);
            d31 d31Var2 = b2.e;
            b2.l = true;
            d31Var2.pillStyle = true;
            d31Var2.f();
            b2.a = 1313167187;
            if (d31Var2 instanceof qk8) {
                qk8 qk8Var2 = (qk8) d31Var2;
                qk8Var2.x = true;
                qk8Var2.a.setPadding(ul.M(14.0f), 0, ul.M(16.0f), 0);
                ((LinearLayout.LayoutParams) qk8Var2.b.getLayoutParams()).leftMargin = ul.M(10.0f);
                qk8Var2.requestLayout();
            }
            this.sb = b2;
            b2.j();
        }
    }

    public final void Zc() {
        k97 k97Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                cs1 cs1Var = this.A0;
                if (cs1Var != null) {
                    int childCount = cs1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.A0.getChildAt(i);
                        if (childAt instanceof qd2) {
                            k97Var = ((qd2) childAt).getMessageObject();
                        } else {
                            k97Var = null;
                        }
                        if (k97Var != null && k97Var.f1() < 0) {
                            long j = k97Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.z();
                return;
            }
            k97 k97Var2 = SecretMediaViewer.d().g0;
            if (k97Var2 != null && !k97Var2.O3()) {
                MediaController.z();
                k97Var2.f1();
            }
        }
    }

    public long a() {
        return this.l6;
    }

    public final void a5(boolean z) {
        TLRPC.ChatFull chatFull;
        String str;
        qe2 qe2Var = this.p8;
        if (qe2Var != null && (((str = this.z8) != null || this.A8) && this.f6)) {
            xsc.l(this.e, str, this.r8, Boolean.valueOf(!qe2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z8 = null;
            this.A8 = false;
            return;
        }
        if (this.z8 != null && z && (chatFull = this.s8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            gu2.u(null, 2131748657, h41.b0(this), 2131624081, 36);
            this.z8 = null;
        }
        this.q8 = !this.f6;
    }

    public final tk8 a6(View view, sj1 sj1Var) {
        nm0 nm0Var;
        o35 o35Var;
        dm0 k;
        jta simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        q35 q35Var = this.K;
        if (q35Var != null) {
            q35 q35Var2 = this.J;
            if (q35Var2 == null) {
                q35Var2 = q35Var;
            }
            o35 o35Var2 = new o35(q35Var2, q35Var);
            nm0Var = new nm0(o35Var2, o35Var2, o35Var2);
            nm0Var.k = true;
            nm0Var.j = S6();
            wqc wqcVar = this.l1;
            gw1 gw1Var = this.Ca;
            if (gw1Var == null) {
                gw1Var = this;
            }
            uu1 uu1Var = gw1Var.m1;
            nm0Var.h = wqcVar;
            nm0Var.i = uu1Var;
            nm0Var.g = this.F;
            o35Var = o35Var2;
        } else {
            nm0Var = this.M;
            o35Var = null;
        }
        nm0 nm0Var2 = nm0Var;
        if (nm0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = c2e.k(this.Da);
        }
        return new tk8(getParentActivity(), view, sj1Var, simpleMenuOverlay, nm0Var2, o35Var, k, this.x, this.Da);
    }

    public final int a7() {
        fp5 fp5Var = this.parentLayout;
        int i = 0;
        if (fp5Var == null || fp5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof gw1) && ((gw1) eVar).l6 == this.l6) {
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
        fp5 fp5Var = this.parentLayout;
        if (fp5Var == null) {
            return;
        }
        e backgroundFragment = fp5Var.getBackgroundFragment();
        if (backgroundFragment instanceof gw1) {
            gw1 gw1Var = (gw1) backgroundFragment;
            if (gw1Var.a() == this.l6) {
                finishFragment();
                gw1Var.k(i, 0, true, 0, true, 0);
                return;
            }
        }
        presentFragment(fa(i, this.l6));
    }

    public final void aa(k97 k97Var) {
        if (k97Var != null && k97Var.r4() && !k97Var.u0) {
            k97Var.u0 = true;
            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
            tL_messages_viewSponsoredMessage.random_id = k97Var.R0;
            getConnectionsManager().sendRequest(tL_messages_viewSponsoredMessage, null);
            getMessagesController().getClass();
        }
    }

    public final void ab(k97 k97Var) {
        if (k97Var == this.Kc) {
            this.Kc = null;
            Bd(true);
            return;
        }
        nh7 N1 = getMessagesController().N1(this.l6);
        if (N1 != null) {
            N1.a.remove(k97Var);
        }
    }

    public final void ac() {
        TLRPC.Chat chat = this.e;
        if (chat != null) {
            boolean n0 = se2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (se2.N(chat2)) {
                    mg5 mg5Var = new mg5(a());
                    mg5Var.m0 = this;
                    presentFragment(mg5Var);
                    return;
                }
                return;
            } else if (se2.w(1, chat2)) {
                dj1 dj1Var = new dj1(a());
                dj1Var.m0 = this;
                presentFragment(dj1Var);
                return;
            } else {
                return;
            }
        }
        this.Aa = new jg2(this, this.Da);
        this.A0.setOnInterceptTouchListener(new un0((byte) 23));
        Jb(this.m1, false);
        showDialog(this.Aa, new qm1(this, (byte) 1));
    }

    public final void ad(k97 k97Var, boolean z) {
        if (this.D0 == null) {
            return;
        }
        getNotificationCenter().d(new we7(this, k97Var, z, (byte) 9));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.K5));
        hashSet.add(Integer.valueOf(svb.A5));
        hashSet.add(Integer.valueOf(svb.q5));
        hashSet.add(Integer.valueOf(svb.i5));
        hashSet.add(Integer.valueOf(svb.h5));
        hashSet.add(Integer.valueOf(svb.X9));
        hashSet.add(Integer.valueOf(svb.da));
        hashSet.add(Integer.valueOf(svb.oa));
        hashSet.add(Integer.valueOf(svb.ia));
        hashSet.add(Integer.valueOf(svb.na));
        hashSet.add(Integer.valueOf(svb.ma));
        hashSet.add(Integer.valueOf(svb.la));
        hashSet.add(Integer.valueOf(svb.ka));
        hashSet.add(Integer.valueOf(svb.ja));
        hashSet.add(Integer.valueOf(svb.cd));
        hashSet.add(Integer.valueOf(svb.gg));
        hashSet.add(Integer.valueOf(svb.ae));
        hashSet.add(Integer.valueOf(svb.Zd));
        hashSet.add(Integer.valueOf(svb.J6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.yf));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.uf));
        hashSet.add(Integer.valueOf(svb.wf));
        hashSet.add(Integer.valueOf(svb.vf));
        hashSet.add(Integer.valueOf(svb.Je));
        hashSet.add(Integer.valueOf(svb.kg));
        hashSet.add(Integer.valueOf(svb.Ml));
        hashSet.add(Integer.valueOf(svb.nf));
        hashSet.add(Integer.valueOf(svb.Ve));
        hashSet.add(Integer.valueOf(svb.t7));
        hashSet.add(Integer.valueOf(svb.w7));
        hashSet.add(Integer.valueOf(svb.wj));
        hashSet.add(Integer.valueOf(svb.vj));
        hashSet.add(Integer.valueOf(svb.zf));
        hashSet.add(Integer.valueOf(svb.Sf));
        hashSet.add(Integer.valueOf(svb.ag));
        hashSet.add(Integer.valueOf(svb.Se));
        hashSet.add(Integer.valueOf(svb.Tf));
        hashSet.add(Integer.valueOf(svb.Pe));
        hashSet.add(Integer.valueOf(svb.Ne));
        hashSet.add(Integer.valueOf(svb.Le));
        hashSet.add(Integer.valueOf(svb.Ke));
        hashSet.add(Integer.valueOf(svb.v9));
        hashSet.add(Integer.valueOf(svb.u9));
        hashSet.add(Integer.valueOf(svb.q9));
        hashSet.add(Integer.valueOf(svb.p9));
        hashSet.add(Integer.valueOf(svb.o9));
        hashSet.add(Integer.valueOf(svb.k9));
        hashSet.add(Integer.valueOf(svb.m9));
        hashSet.add(Integer.valueOf(svb.i9));
        hashSet.add(Integer.valueOf(svb.j9));
        hashSet.add(Integer.valueOf(svb.a9));
        hashSet.add(Integer.valueOf(svb.Z8));
        hashSet.add(Integer.valueOf(svb.X8));
        hashSet.add(Integer.valueOf(svb.U8));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.Ib));
        hashSet.add(Integer.valueOf(svb.od));
        hashSet.add(Integer.valueOf(svb.Ob));
        hashSet.add(Integer.valueOf(svb.Bd));
        hashSet.add(Integer.valueOf(svb.ha));
        hashSet.add(Integer.valueOf(svb.ga));
        hashSet.add(Integer.valueOf(svb.fa));
        hashSet.add(Integer.valueOf(svb.ea));
        hashSet.add(Integer.valueOf(svb.Gc));
        hashSet.add(Integer.valueOf(svb.hf));
        hashSet.add(Integer.valueOf(svb.Ic));
        hashSet.add(Integer.valueOf(svb.Hc));
        hashSet.add(Integer.valueOf(svb.kf));
        hashSet.add(Integer.valueOf(svb.jf));
        hashSet.add(Integer.valueOf(svb.md));
        hashSet.add(Integer.valueOf(svb.af));
        hashSet.add(Integer.valueOf(svb.ld));
        hashSet.add(Integer.valueOf(svb.Ze));
        hashSet.add(Integer.valueOf(svb.Hb));
        hashSet.add(Integer.valueOf(svb.Fc));
        hashSet.add(Integer.valueOf(svb.Gb));
        hashSet.add(Integer.valueOf(svb.Ec));
        hashSet.add(Integer.valueOf(svb.Ld));
        hashSet.add(Integer.valueOf(svb.Rb));
        hashSet.add(Integer.valueOf(svb.Ce));
        hashSet.add(Integer.valueOf(svb.Be));
        hashSet.add(Integer.valueOf(svb.Cc));
        hashSet.add(Integer.valueOf(svb.Ae));
        hashSet.add(Integer.valueOf(svb.Bc));
        hashSet.add(Integer.valueOf(svb.ze));
        hashSet.add(Integer.valueOf(svb.Ac));
        hashSet.add(Integer.valueOf(svb.ye));
        hashSet.add(Integer.valueOf(svb.zc));
        hashSet.add(Integer.valueOf(svb.xe));
        hashSet.add(Integer.valueOf(svb.yc));
        hashSet.add(Integer.valueOf(svb.we));
        hashSet.add(Integer.valueOf(svb.xc));
        hashSet.add(Integer.valueOf(svb.ve));
        hashSet.add(Integer.valueOf(svb.wc));
        hashSet.add(Integer.valueOf(svb.ue));
        hashSet.add(Integer.valueOf(svb.vc));
        hashSet.add(Integer.valueOf(svb.te));
        hashSet.add(Integer.valueOf(svb.uc));
        hashSet.add(Integer.valueOf(svb.se));
        hashSet.add(Integer.valueOf(svb.tc));
        hashSet.add(Integer.valueOf(svb.re));
        hashSet.add(Integer.valueOf(svb.sc));
        hashSet.add(Integer.valueOf(svb.qe));
        hashSet.add(Integer.valueOf(svb.rc));
        hashSet.add(Integer.valueOf(svb.pe));
        hashSet.add(Integer.valueOf(svb.qc));
        hashSet.add(Integer.valueOf(svb.me));
        hashSet.add(Integer.valueOf(svb.oe));
        hashSet.add(Integer.valueOf(svb.ne));
        hashSet.add(Integer.valueOf(svb.le));
        hashSet.add(Integer.valueOf(svb.mc));
        hashSet.add(Integer.valueOf(svb.ke));
        hashSet.add(Integer.valueOf(svb.lc));
        hashSet.add(Integer.valueOf(svb.je));
        hashSet.add(Integer.valueOf(svb.kc));
        hashSet.add(Integer.valueOf(svb.ie));
        hashSet.add(Integer.valueOf(svb.dc));
        hashSet.add(Integer.valueOf(svb.cc));
        hashSet.add(Integer.valueOf(svb.he));
        hashSet.add(Integer.valueOf(svb.ge));
        hashSet.add(Integer.valueOf(svb.ec));
        hashSet.add(Integer.valueOf(svb.gc));
        hashSet.add(Integer.valueOf(svb.fc));
        hashSet.add(Integer.valueOf(svb.de));
        hashSet.add(Integer.valueOf(svb.ce));
        hashSet.add(Integer.valueOf(svb.fe));
        hashSet.add(Integer.valueOf(svb.jc));
        hashSet.add(Integer.valueOf(svb.ee));
        hashSet.add(Integer.valueOf(svb.be));
        hashSet.add(Integer.valueOf(svb.ic));
        hashSet.add(Integer.valueOf(svb.hc));
        hashSet.add(Integer.valueOf(svb.Yd));
        hashSet.add(Integer.valueOf(svb.Xd));
        hashSet.add(Integer.valueOf(svb.Yb));
        hashSet.add(Integer.valueOf(svb.Ud));
        hashSet.add(Integer.valueOf(svb.Xb));
        hashSet.add(Integer.valueOf(svb.Td));
        hashSet.add(Integer.valueOf(svb.Sd));
        hashSet.add(Integer.valueOf(svb.Wb));
        hashSet.add(Integer.valueOf(svb.Rd));
        hashSet.add(Integer.valueOf(svb.Vb));
        hashSet.add(Integer.valueOf(svb.Qd));
        hashSet.add(Integer.valueOf(svb.Ub));
        hashSet.add(Integer.valueOf(svb.Pd));
        hashSet.add(Integer.valueOf(svb.Od));
        hashSet.add(Integer.valueOf(svb.Md));
        hashSet.add(Integer.valueOf(svb.Id));
        hashSet.add(Integer.valueOf(svb.Qb));
        hashSet.add(Integer.valueOf(svb.Hd));
        hashSet.add(Integer.valueOf(svb.Qc));
        hashSet.add(Integer.valueOf(svb.Gd));
        hashSet.add(Integer.valueOf(svb.Pb));
        hashSet.add(Integer.valueOf(svb.Fd));
        hashSet.add(Integer.valueOf(svb.nd));
        hashSet.add(Integer.valueOf(svb.Ed));
        hashSet.add(Integer.valueOf(svb.Dd));
        hashSet.add(Integer.valueOf(svb.Cd));
        hashSet.add(Integer.valueOf(svb.Ad));
        hashSet.add(Integer.valueOf(svb.zd));
        hashSet.add(Integer.valueOf(svb.yd));
        hashSet.add(Integer.valueOf(svb.xd));
        hashSet.add(Integer.valueOf(svb.wd));
        hashSet.add(Integer.valueOf(svb.qa));
        hashSet.add(Integer.valueOf(svb.r7));
        hashSet.add(Integer.valueOf(svb.zb));
        hashSet.add(Integer.valueOf(svb.vd));
        hashSet.add(Integer.valueOf(svb.ud));
        hashSet.add(Integer.valueOf(svb.Mb));
        hashSet.add(Integer.valueOf(svb.td));
        hashSet.add(Integer.valueOf(svb.sd));
        hashSet.add(Integer.valueOf(svb.rd));
        hashSet.add(Integer.valueOf(svb.Lb));
        hashSet.add(Integer.valueOf(svb.Kb));
        hashSet.add(Integer.valueOf(svb.qd));
        hashSet.add(Integer.valueOf(svb.pd));
        hashSet.add(Integer.valueOf(svb.Jb));
        hashSet.add(Integer.valueOf(svb.kd));
        hashSet.add(Integer.valueOf(svb.jd));
        hashSet.add(Integer.valueOf(svb.Fb));
        hashSet.add(Integer.valueOf(svb.Eb));
        hashSet.add(Integer.valueOf(svb.Db));
        hashSet.add(Integer.valueOf(svb.Cb));
        hashSet.add(Integer.valueOf(svb.Bb));
        hashSet.add(Integer.valueOf(svb.Ab));
        hashSet.add(Integer.valueOf(svb.Yc));
        hashSet.add(Integer.valueOf(svb.Wc));
        hashSet.add(Integer.valueOf(svb.Vc));
        hashSet.add(Integer.valueOf(svb.dd));
        hashSet.add(Integer.valueOf(svb.bd));
        hashSet.add(Integer.valueOf(svb.ad));
        hashSet.add(Integer.valueOf(svb.sb));
        hashSet.add(Integer.valueOf(svb.rb));
        hashSet.add(Integer.valueOf(svb.Uc));
        hashSet.add(Integer.valueOf(svb.ra));
        hashSet.add(Integer.valueOf(svb.o8));
        hashSet.add(Integer.valueOf(svb.n8));
        hashSet.add(Integer.valueOf(svb.m8));
        hashSet.add(Integer.valueOf(svb.l8));
        hashSet.add(Integer.valueOf(svb.k8));
        hashSet.add(Integer.valueOf(svb.j8));
        hashSet.add(Integer.valueOf(svb.i8));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.gd));
        hashSet.add(Integer.valueOf(svb.fd));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.pa));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.B8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
    }

    @Override
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return !this.inPreviewMode;
    }

    @Override
    public final boolean allowPresentFragment() {
        return !this.inPreviewMode;
    }

    public void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        tea d = tea.d(messageMedia, this.l6, this.F5, this.m4, null, null, z, i2);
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
        if (this.N1 == null && se2.n0(this.e) && (N0 = getMessagesController().N0(this.e.id)) != null && this.a0 != null && getParentActivity() != null && (stickerSet = N0.emojiset) != null) {
            xs1 xs1Var = this.d1;
            if (xs1Var == null || xs1Var.getVisibility() != 0) {
                wk5 wk5Var = wk5.n;
                if (wk5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (a0 = getMediaDataController().a0(stickerSet)) != null && !a0.documents.isEmpty()) {
                        j = a0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        wk5Var.b();
                        uk5 uk5Var = new uk5(getParentActivity(), 3);
                        this.N1 = uk5Var;
                        uk5Var.j(true);
                        this.N1.q(true);
                        uk5 uk5Var2 = this.N1;
                        uk5Var2.L = Layout.Alignment.ALIGN_CENTER;
                        uk5Var2.r(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new um(j, this.N1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new vfc(ul.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.N1.u(ul.I2(fg6.M0(2131749189, null), spannableStringBuilder, "%s"));
                        uk5 uk5Var3 = this.N1;
                        uk5Var3.h = uk5.a(uk5Var3.getText(), this.N1.getTextPaint());
                        uk5 uk5Var4 = this.N1;
                        uk5Var4.d = -1L;
                        uk5Var4.setPadding(ul.M(6.0f), 0, ul.M(6.0f), 0);
                        this.N1.l(this.L);
                        ul.f3(new hq1(this, (byte) 5), 300L);
                    }
                }
            }
        }
    }

    public final void b6() {
        if (this.h == null && this.M2 == null && getParentActivity() != null) {
            st1 st1Var = new st1(this, getParentActivity());
            this.M2 = st1Var;
            st1Var.setTag(1);
            this.b1.addView(this.M2, n0f.o(-1, 48));
            this.b1.i(1, this.M2);
            this.b1.h(this.M2);
            this.M2.setOnClickListener(new tm1(this, (byte) 11));
            this.M2.setEnabled(!isInPreviewMode());
            this.M2.setBackground(svb.M0(false));
            bl8 bl8Var = new bl8(getParentActivity(), this.Da);
            this.O2 = bl8Var;
            this.M2.addView(bl8Var, n0f.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.M2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.U2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.U2.setTextColor(getThemedColor(svb.We));
            this.U2.setTypeface(ul.o());
            this.M2.addView(this.U2, n0f.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                fw1 fw1Var = new fw1(this, getParentActivity());
                fw1[] fw1VarArr = this.R2;
                fw1VarArr[i] = fw1Var;
                fw1Var.setTextSize(14);
                qwb.W(fw1VarArr[i], svb.We, getResourceProvider());
                fw1VarArr[i].setTypeface(ul.o());
                this.M2.addView(fw1VarArr[i], n0f.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                tt1 tt1Var = new tt1((byte) 0, getParentActivity(), this);
                tta[] ttaVarArr = this.S2;
                ttaVarArr[i] = tt1Var;
                tt1Var.setTextSize(14);
                qwb.W(ttaVarArr[i], svb.Xe, getResourceProvider());
                this.M2.addView(ttaVarArr[i], n0f.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                uv1 uv1Var = new uv1(this, getParentActivity());
                uv1[] uv1VarArr = this.T2;
                uv1VarArr[i] = uv1Var;
                this.M2.addView(uv1Var, n0f.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                ut1 ut1Var = new ut1(getParentActivity());
                gf0[] gf0VarArr = this.Q2;
                gf0VarArr[i] = ut1Var;
                ut1Var.setBlurAllowed(true);
                gf0VarArr[i].setRoundRadius(ul.M(2.0f));
                this.M2.addView(gf0VarArr[i], n0f.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    fw1VarArr[i].setVisibility(4);
                    uv1VarArr[i].setVisibility(4);
                    ttaVarArr[i].setVisibility(4);
                    gf0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.a3 = imageView;
            imageView.setImageResource(2131232305);
            ImageView imageView2 = this.a3;
            int i2 = svb.Ue;
            nvb resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qwb.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.a3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.a3.setContentDescription(fg6.M0(2131754718, null));
            this.a3.setVisibility(4);
            this.a3.setAlpha(0.0f);
            this.a3.setScaleX(0.4f);
            this.a3.setScaleY(0.4f);
            ImageView imageView4 = this.a3;
            int i3 = svb.x7;
            qwb.R(imageView4, svb.f0(getThemedColor(i3) & 436207615, 1, -1), null, qwb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.a3, n0f.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.a3.setOnClickListener(new tm1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.Y2 = imageView5;
            imageView5.setImageResource(2131231990);
            qwb.s(this.Y2, i2, getResourceProvider(), mode);
            this.Y2.setScaleType(scaleType);
            this.Y2.setVisibility(8);
            this.Y2.setContentDescription(fg6.M0(2131751999, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Da);
            this.Z2 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.Z2.setSize(ul.M(16.0f));
            this.Z2.setStrokeWidth(2.0f);
            this.Z2.setProgressColor(getThemedColor(svb.Ve));
            this.M2.addView(this.Z2, n0f.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            qwb.R(this.Y2, svb.f0(getThemedColor(i3) & 436207615, 1, ul.M(14.0f)), null, qwb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.Y2, n0f.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.Y2.setOnClickListener(new tm1(this, (byte) 13));
            hd(false);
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
            mg0 L6 = L6(i, false);
            if (L6 instanceof qd2) {
                qd2 qd2Var = (qd2) L6;
                xb9 xb9Var = qd2Var.N;
                TLRPC.MessagePeerReaction L1 = qd2Var.getMessageObject().L1();
                if (L1 != null && (xb9Var.H || L1.big)) {
                    sb9.d(this, null, L6, null, 0.0f, 0.0f, wb9.d(L1.reaction), this.currentAccount, !L1.big ? 1 : 0);
                    sb9.f();
                }
                xb9Var.H = false;
                k97 k97Var = qd2Var.S5;
                if (k97Var != null) {
                    k97Var.i5();
                }
            } else if (L6 instanceof km1) {
                km1 km1Var = (km1) L6;
                xb9 xb9Var2 = km1Var.E0;
                TLRPC.MessagePeerReaction L12 = km1Var.getMessageObject().L1();
                if (L12 != null && (xb9Var2.H || L12.big)) {
                    sb9.d(this, null, L6, null, 0.0f, 0.0f, wb9.d(L12.reaction), this.currentAccount, !L12.big ? 1 : 0);
                    sb9.f();
                }
                xb9Var2.H = false;
                k97 k97Var2 = km1Var.P0;
                if (k97Var2 != null) {
                    k97Var2.i5();
                }
            }
        }
    }

    public final boolean ba() {
        k97 k97Var;
        ym ymVar;
        k97 k97Var2;
        ImageReceiver photoImage;
        ym m;
        boolean z;
        qd2 qd2Var;
        boolean z2;
        if (this.A0 != null && ((k97Var = MediaController.z().v0) == null || k97.L4(k97Var.k))) {
            uk5 uk5Var = this.I2;
            ArrayList arrayList = null;
            if (uk5Var != null && uk5Var.W && (qd2Var = this.fc) != null) {
                ImageReceiver photoImage2 = qd2Var.getPhotoImage();
                ymVar = photoImage2.m();
                if (ymVar != null) {
                    k97Var2 = qd2Var.getMessageObject();
                    if (photoImage2.x() + qd2Var.getTop() > this.A0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.O8 = z2;
                } else {
                    k97Var2 = null;
                }
            } else {
                ymVar = null;
                k97Var2 = null;
            }
            if (k97Var2 == null) {
                int childCount = this.A0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof qd2) {
                        qd2 qd2Var2 = (qd2) childAt;
                        k97 messageObject = qd2Var2.getMessageObject();
                        boolean h4 = messageObject.h4();
                        if (!messageObject.g4() && !messageObject.S4() && ((k97.L4(messageObject.k) || h4) && messageObject.r0 == null && (m = (photoImage = qd2Var2.getPhotoImage()).m()) != null)) {
                            float top = childAt.getTop() + photoImage.M0;
                            float f = photoImage.O0 + top;
                            if (f >= 0.0f && top <= this.A0.getMeasuredHeight()) {
                                if (k97Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.O8 = z;
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    k97Var2 = messageObject;
                                    ymVar = m;
                                    break;
                                }
                                k97Var2 = messageObject;
                                ymVar = m;
                            }
                        }
                    }
                    i++;
                }
            }
            if (k97Var2 != null && !MediaController.z().H(k97Var2)) {
                G7(true);
                if (k97Var2.h4()) {
                    boolean V = MediaController.z().V(k97Var2);
                    MediaController z3 = MediaController.z();
                    if (V) {
                        arrayList = j6(k97Var2, false);
                    }
                    z3.u0(arrayList, false);
                    return V;
                }
                fma.C(true);
                k97Var2.b0 = ymVar.n();
                k97Var2.d0 = ymVar.o();
                ymVar.stop();
                if (PhotoViewer.O0(k97Var2)) {
                    PhotoViewer.l9.M();
                }
                return MediaController.z().V(k97Var2);
            }
        }
        return false;
    }

    public final void bb(k97 k97Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(k97Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            pu1 pu1Var = this.D0;
            if (pu1Var != null && !pu1Var.O) {
                pu1Var.r(pu1Var.K + indexOf);
            }
        }
    }

    public final void bc(boolean r31, defpackage.k97 r32, defpackage.k97 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.vv1 r38, boolean r39, long r40, defpackage.wb7 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.bc(boolean, k97, k97, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, vv1, boolean, long, wb7, boolean):void");
    }

    public final void bd(k97 k97Var, boolean z) {
        k97 k97Var2;
        if (this.D0 != null && this.fragmentView != null) {
            f97 f97Var = (f97) this.P6.f(k97Var.d1());
            if (f97Var != null) {
                ArrayList arrayList = f97Var.d;
                es1 es1Var = this.B0;
                if (es1Var != null) {
                    es1Var.U(f97Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((k97) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((k97) arrayList.get(i)).H = true;
                    }
                }
                this.D0.J(true);
                return;
            }
            k97 k97Var3 = (k97) this.G6[0].get(k97Var.f1());
            if (z) {
                k97Var.M1 = true;
                k97Var.H = true;
            }
            if (this.D0.O) {
                qm6 qm6Var = this.Qb;
                if (qm6Var != null) {
                    k97Var2 = (k97) qm6Var.f(k97Var.f1());
                } else {
                    k97Var2 = null;
                }
                int indexOf = this.D0.Q.indexOf(k97Var2);
                if (k97Var2 != null && z) {
                    k97Var2.M1 = true;
                    k97Var2.H = true;
                }
                if (indexOf >= 0) {
                    pu1 pu1Var = this.D0;
                    pu1Var.g(pu1Var.K + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.M6.indexOf(k97Var3);
            if (indexOf2 >= 0) {
                pu1 pu1Var2 = this.D0;
                pu1Var2.g(pu1Var2.K + indexOf2);
            }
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
                long e1 = ((k97) arrayList.get(i3)).e1();
                if (j != e1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((k97) arrayList.remove(i2));
                        }
                        Collections.sort(arrayList2, new va((byte) 22));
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
                    arrayList3.add((k97) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void c6() {
        int i;
        int i2;
        if (this.g3 == null && getParentActivity() != null) {
            ws1 ws1Var = new ws1(this, getParentActivity(), (byte) 1);
            this.g3 = ws1Var;
            ws1Var.setClickable(false);
            this.g3.setWillNotDraw(false);
            this.Gd.s(4, false, false);
            this.g3.setClipToPadding(false);
            ao aoVar = new ao(getParentActivity(), true, true, true);
            this.j3 = aoVar;
            n63 n63Var = n63.h;
            aoVar.b(0.25f, 280L, n63Var);
            this.j3.setTextSize(ul.M(15.0f));
            this.j3.setTypeface(ul.o());
            qwb.U(this.j3, svb.qf, getResourceProvider());
            this.j3.setGravity(3);
            this.g3.addView(this.j3, n0f.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.W.addView(this.g3, n0f.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            ao aoVar2 = new ao(getParentActivity(), true, false, true);
            this.k3 = aoVar2;
            aoVar2.b(0.0f, 420L, n63Var);
            this.k3.setScaleProperty(0.7f);
            this.k3.setTextSize(ul.M(15.0f));
            this.k3.setGravity(5);
            this.k3.setTypeface(ul.o());
            qwb.U(this.k3, svb.o6, getResourceProvider());
            ao aoVar3 = this.k3;
            if (this.Dd.f) {
                i = 2131745491;
            } else {
                i = 2131745490;
            }
            aoVar3.setText(fg6.M0(i, null));
            ao aoVar4 = this.k3;
            aoVar4.n = false;
            aoVar4.setPadding(ul.M(15.33f), 0, ul.M(15.33f), 0);
            this.k3.setOnClickListener(new tm1(this, (byte) 2));
            this.k3.setAlpha(0.5f);
            this.k3.setClickable(false);
            this.g3.addView(this.k3, n0f.e(-2, -1, 117));
            ao aoVar5 = new ao(getParentActivity(), true, true, true);
            this.l3 = aoVar5;
            aoVar5.setGravity(17);
            this.l3.setTypeface(ul.o());
            qwb.U(this.l3, svb.sf, getResourceProvider());
            this.l3.setTextSize(ul.M(15.0f));
            ao aoVar6 = this.l3;
            int i3 = svb.d6;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = svb.i6;
            qwb.R(aoVar6, svb.g0(themedColor, svb.v(themedColor2, getThemedColor(i4))), qwb.M(i3), qwb.p(i3, i4), getResourceProvider());
            ao aoVar7 = this.l3;
            if (this.D0.O) {
                i2 = 2131745556;
            } else {
                i2 = 2131745539;
            }
            aoVar7.setText(fg6.M0(i2, null));
            this.l3.setOnClickListener(new tm1(this, (byte) 3));
            this.l3.setVisibility(8);
            this.l3.setAlpha(0.0f);
            this.g3.addView(this.l3, n0f.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!se2.T(chat) || this.e.megagroup) && this.g4 != 7 && !se2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.i3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.i3.setImageResource(2131232425);
                qwb.s(this.i3, svb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.i3;
                int i5 = svb.z8;
                qwb.R(imageView2, svb.f0(getThemedColor(i5), 1, -1), null, qwb.M(i5), getResourceProvider());
                this.g3.addView(this.i3, n0f.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.i3.setOnClickListener(new tm1(this, (byte) 4));
                this.i3.setContentDescription(fg6.M0(2131754775, null));
            }
            if (this.g4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.h3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.h3.setImageResource(2131232084);
                qwb.s(this.h3, svb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.h3;
                int i6 = svb.z8;
                qwb.R(imageView4, svb.f0(getThemedColor(i6), 1, -1), null, qwb.M(i6), getResourceProvider());
                this.g3.addView(this.h3, n0f.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.h3.setOnClickListener(new tm1(this, (byte) 5));
                this.h3.setContentDescription(fg6.M0(2131748812, null));
            }
        }
    }

    public final defpackage.xj8 c7(defpackage.k97 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.c7(k97, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):xj8");
    }

    public final boolean c8() {
        int i = this.g4;
        if (((i == 0 && this.s4 == 0) || i == 3) && this.l6 == getUserConfig().e() && !b8()) {
            return true;
        }
        return false;
    }

    public final void c9(long j, boolean z, boolean z2) {
        if (!ul.E1(getParentActivity())) {
            return;
        }
        jrb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void ca(k97 k97Var) {
        e eVar;
        gw1 gw1Var;
        fp5 fp5Var = this.parentLayout;
        if (fp5Var == null) {
            return;
        }
        long j = k97Var.k.action.channel_id;
        if (fp5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        fp5 fp5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof gw1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = fp5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) fp5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof gw1) {
                    ((ActionBarLayout) fp5Var2).b(indexOf, new gw1(ez6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) fp5Var2).b(indexOf, new ProfileActivity(ez6.k(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof za2) {
                    ((ActionBarLayout) fp5Var2).b(indexOf, new za2(ez6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof wh2) {
                    if (((wh2) eVar2).e1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) fp5Var2).b(indexOf, new wh2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            gw1Var = this;
        } else {
            gw1Var = this;
            ul.e3(new ie7(gw1Var, eVar, k97Var, fp5Var2, (byte) 27));
        }
        ul.f3(new ap0(gw1Var, j, (byte) 1), 1000L);
    }

    @Override
    public final boolean canBeginSlide() {
        f8c f8cVar;
        l89 l89Var;
        yx1 yx1Var;
        if ((this.g4 != 5 || (!this.M6.isEmpty() && this.s4 != 0)) && (((f8cVar = this.n0) == null || (f8cVar.y <= 0.0f && !f8cVar.c0)) && !this.A9 && !this.Dd.f && this.M9)) {
            ts1 ts1Var = this.a0;
            if (!ts1Var.u3 && ((!ts1Var.d1 || (yx1Var = ts1Var.f1) == null || yx1Var.getVisibility() != 0) && ((!ts1Var.J0() || !ts1Var.m0.w) && !e.hasSheets(ts1Var.E3) && this.ma == 0.0f && ((l89Var = this.wa) == null || !l89Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb(k97 k97Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(k97Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            pu1 pu1Var = this.D0;
            if (pu1Var != null && !pu1Var.O) {
                pu1Var.K(pu1Var.K + indexOf, true);
            }
        }
    }

    public final void cc(boolean z, k97 k97Var, ArrayList arrayList, TLRPC.WebPage webPage, boolean z2, int i, vv1 vv1Var, boolean z3, long j, boolean z4) {
        bc(z, k97Var, null, arrayList, webPage, z2, i, vv1Var, z3, j, null, z4);
    }

    public final void cd() {
        o8 o8Var;
        int i;
        if (this.h != null) {
            return;
        }
        cs1 cs1Var = this.A0;
        ls1 ls1Var = this.X1;
        if ((ls1Var != null && ls1Var.K) || ((o8Var = this.i9) != null && o8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        cs1Var.setImportantForAccessibility(i);
    }

    @Override
    public final android.view.View createView(android.content.Context r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.createView(android.content.Context):android.view.View");
    }

    public final void d5(boolean z) {
        uh7 uh7Var;
        if (this.d4 == 2 && (uh7Var = this.b4) != null) {
            String str = this.J3;
            ub7 ub7Var = uh7Var.F;
            if (!TextUtils.equals(uh7Var.y, str)) {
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
                ul.r(ub7Var);
                jdb jdbVar = uh7Var.E;
                if (jdbVar != null && jdbVar.I != 0) {
                    ConnectionsManager.getInstance(jdbVar.c).cancelRequest(jdbVar.I, true);
                    jdbVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    uh7Var.y = str;
                    uh7Var.E = new jdb(uh7Var.r, str2, trim);
                    if (z) {
                        ub7Var.run();
                    } else {
                        ul.f3(ub7Var, 1000L);
                    }
                }
                jdb jdbVar2 = uh7Var.E;
                if (jdbVar2 != null && jdbVar2.J > 0) {
                    uh7Var.f();
                }
            }
        }
    }

    public final void d6() {
        if (this.s2 == null && this.I1 == null) {
            wn4 wn4Var = new wn4(getParentActivity(), this.Da);
            this.r2 = wn4Var;
            wn4Var.setViewType(7);
            pab pabVar = new pab(getParentActivity(), this.r2, 1, null);
            this.s2 = pabVar;
            pabVar.setClickable(true);
            this.s2.d.setText(fg6.M0(2131747846, null));
            this.s2.setVisibility(8);
            this.s2.addView(this.r2, 0);
            this.s2.e(true, false);
            this.Z3.addView(this.s2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            fj5 fj5Var = new fj5(this.currentAccount, this.resourceProvider, parentActivity);
            this.I1 = fj5Var;
            fj5Var.setOnHashtagClickListener(new om1(this, (byte) 1));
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
        d9c d9cVar = this.g2;
        if (d9cVar != null && d9cVar.U && d9cVar.a.f) {
            return true;
        }
        return false;
    }

    public final void d9() {
        U5(false);
        boolean z = this.fragmentBeginToShow;
        cs1 cs1Var = this.A0;
        if (!z) {
            cs1Var.X1 = false;
            cs1Var.Y1 = false;
            cs1Var.setEmptyView(this.f1);
            cs1 cs1Var2 = this.A0;
            cs1Var2.X1 = true;
            cs1Var2.Y1 = true;
            return;
        }
        cs1Var.setEmptyView(this.f1);
    }

    public final void da(boolean z) {
        int i;
        if (this.A0 != null) {
            ArrayList arrayList = this.M6;
            if (!arrayList.isEmpty() && !this.Va.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((k97) arrayList.get(i)).r4()) {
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
            rz rzVar = this.n8;
            if (rzVar != null) {
                ul.r(rzVar);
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

    public final void dc(ArrayList arrayList) {
        cc(true, null, arrayList, null, true, 0, null, false, 0L, true);
    }

    public final void dd(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.D0.M((k97) arrayList.get(i), false, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        k97 k97Var;
        TLRPC.MessageReplies messageReplies;
        k97 k97Var2;
        fp5 fp5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull Y1;
        TLRPC.User X1;
        boolean z;
        TLRPC.User X12;
        xr1 xr1Var;
        ts1 ts1Var;
        TLRPC.Chat chat;
        fw3 editField;
        boolean z2;
        boolean z3;
        icb icbVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        ts1 ts1Var2;
        gw1 gw1Var = this;
        if (i == yt7.C) {
            gw1Var.u6(objArr);
            return;
        }
        if (i == yt7.o4) {
            cs1 cs1Var = gw1Var.A0;
            if (cs1Var != null) {
                cs1Var.m1();
            }
            l87 l87Var = gw1Var.la;
            if (l87Var != null) {
                l87Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == yt7.H) {
                if (((Integer) objArr[0]).intValue() == gw1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        gw1Var.finishFragment();
                        i5.b(gw1Var.currentAccount);
                    }
                }
            } else if (i == yt7.v3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                j51 j51Var = gw1Var.Y1;
                if (j51Var != null && j51Var.isShowing()) {
                    gw1Var.Y1.W(true);
                }
                if (z2 && (ts1Var2 = gw1Var.a0) != null && ts1Var2.T0()) {
                    gw1Var.a0.M0(true);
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
                        Dialog dialog = gw1Var.visibleDialog;
                        if ((dialog instanceof icb) && (tL_messages_stickerSet = (icbVar = (icb) dialog).I1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            icbVar.I1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (icbVar.j1 != null) {
                                icbVar.Q0();
                                icbVar.O0();
                                icbVar.j1.f();
                            }
                            icbVar.N0();
                            yw6.d0(icbVar.a).s1(icbVar.I1);
                            icbVar.y0();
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
                                    h41 h41Var = new h41(icbVar.c, gw1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744443;
                                    } else {
                                        i3 = 2131744444;
                                    }
                                    z31 q = h41Var.q(document, fg6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final icb icbVar2 = new icb(gw1Var.getParentActivity(), gw1Var, tL_inputStickerSetID, null, gw1Var.a0, gw1Var.Da);
                            final boolean z6 = z3;
                            gw1Var = this;
                            icbVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    gw1.this.Z8(objArr, icbVar2, z6, stickerSet2);
                                }
                            });
                            gw1Var.showDialog(icbVar2);
                        }
                    }
                }
            } else if (i == yt7.n4) {
                cs1 cs1Var2 = gw1Var.A0;
                if (cs1Var2 != null) {
                    cs1Var2.m1();
                }
                TextView textView = gw1Var.f3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    tta ttaVar = gw1Var.S2[i5];
                    if (ttaVar != null) {
                        ttaVar.invalidate();
                    }
                }
                ls1 ls1Var = gw1Var.X1;
                if (ls1Var != null) {
                    ls1Var.getListView().m1();
                }
                xu xuVar = gw1Var.a4;
                if (xuVar != null) {
                    xuVar.m1();
                }
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                ts1 ts1Var3 = gw1Var.a0;
                if (ts1Var3 != null && (editField = ts1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                uv1[] uv1VarArr = gw1Var.T2;
                uv1 uv1Var = uv1VarArr[0];
                if (uv1Var != null) {
                    uv1Var.invalidate();
                }
                uv1 uv1Var2 = uv1VarArr[1];
                if (uv1Var2 != null) {
                    uv1Var2.invalidate();
                }
            } else if (i == yt7.V1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == yt7.i1) {
                Long l = (Long) objArr[0];
                if (gw1Var.s8 != null && (chat = gw1Var.e) != null && chat.id == l.longValue()) {
                    gw1Var.s8.online_count = ((Integer) objArr[1]).intValue();
                    xr1 xr1Var2 = gw1Var.p1;
                    if (xr1Var2 != null) {
                        xr1Var2.m();
                        gw1Var.p1.n(false);
                    }
                }
            } else if (i == yt7.F) {
                if (((Long) objArr[0]).longValue() == gw1Var.l6 && (ts1Var = gw1Var.a0) != null) {
                    ts1Var.G2(false, true);
                }
            } else if (i == yt7.l3) {
                ts1 ts1Var4 = gw1Var.a0;
                if (ts1Var4 != null) {
                    ts1Var4.H2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = qh7.w5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (gw1Var.e != null) {
                        TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(gw1Var.e.id));
                        if (M0 != null) {
                            gw1Var.e = M0;
                        }
                    } else if (gw1Var.f != null && (X1 = gw1Var.getMessagesController().X1(Long.valueOf(gw1Var.f.id))) != null) {
                        gw1Var.f = X1;
                    }
                    gw1Var.yd(true);
                }
                if (!gw1Var.j8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (gw1Var.e != null && (xr1Var = gw1Var.p1) != null) {
                        xr1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    gw1Var.t();
                    gw1Var.Id(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && gw1Var.e != null) {
                    gw1Var.Z7();
                    TLRPC.Chat M02 = gw1Var.getMessagesController().M0(Long.valueOf(gw1Var.e.id));
                    if (M02 != null) {
                        gw1Var.e = M02;
                        gw1Var.Z7();
                        z = !gw1Var.j8();
                        gw1Var.Qc(false);
                        ts1 ts1Var5 = gw1Var.a0;
                        if (ts1Var5 != null) {
                            ts1Var5.L1(gw1Var.currentAccount, gw1Var.l6);
                        }
                        k54 k54Var = gw1Var.T3;
                        if (k54Var != null) {
                            k54Var.i();
                        }
                    }
                }
                TLRPC.User user = gw1Var.f;
                if (user != null && ijc.w(user) && (X12 = gw1Var.getMessagesController().X1(Long.valueOf(gw1Var.f.id))) != null) {
                    gw1Var.f = X12;
                }
                if (gw1Var.g2 != null) {
                    boolean I4 = gw1Var.I4();
                    d9c d9cVar = gw1Var.g2;
                    if (d9cVar.c != I4) {
                        d9cVar.setTabsEnabled(I4);
                        if (gw1Var.n0 != null && !gw1Var.k8()) {
                            gw1Var.n0.d();
                        }
                        gw1Var.Fd();
                    }
                }
                xr1 xr1Var3 = gw1Var.p1;
                if (xr1Var3 != null && z) {
                    xr1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    gw1Var.Bd(true);
                }
                t7 t7Var = gw1Var.j0;
                if (t7Var != null) {
                    if (se2.T(gw1Var.e) && !se2.p0(gw1Var.e)) {
                        long j2 = gw1Var.e.linked_monoforum_id;
                        if (j2 != 0 && se2.z(gw1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    t7Var.Q(70, z4);
                }
            } else if (i == 1) {
                if4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!gw1Var.ob) {
                    if (longValue == gw1Var.l6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = gw1Var.g4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !gw1Var.isPaused && LaunchActivity.S() == gw1Var && gw1Var.x5 == null && !arrayList.isEmpty() && ((k97) arrayList.get(0)).f1() < 0) {
                                int f1 = ((k97) arrayList.get(0)).f1();
                                if (((k97) arrayList.get(0)).k != null && ((k97) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                gw1Var.za(f1, z5);
                            }
                            if4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !gw1Var.vd && gw1Var.f != null && gw1Var.a() != gw1Var.getUserConfig().e() && (Y1 = gw1Var.getMessagesController().Y1(gw1Var.f.id)) != null && Y1.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    k97 k97Var3 = (k97) arrayList.get(i4);
                                    if (k97Var3.f1() > 0 && !k97Var3.O3() && !k97Var3.r4()) {
                                        gw1Var.vd = true;
                                        gw1Var.getMessagesController().f3(gw1Var.f, gw1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            gw1Var.Qa(arrayList, true);
                        }
                    } else if (se2.T(gw1Var.e) && !gw1Var.e.megagroup && (chatFull = gw1Var.s8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            k97 k97Var4 = (k97) arrayList.get(i9);
                            if (k97Var4.e4()) {
                                gw1Var.N6.put(k97Var4.f1(), k97Var4);
                            }
                        }
                        gw1Var.I5();
                    }
                    if4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == yt7.E) {
                gw1Var.X9(true);
            } else if (i == yt7.D) {
                gw1Var.z4();
            } else if (i == yt7.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == gw1Var.l6) {
                        gw1Var.finishFragment();
                    }
                } else if (ul.Q1() && (fp5Var = gw1Var.parentLayout) != null && fp5Var.getFragmentStack().size() > 1) {
                    gw1Var.finishFragment();
                } else {
                    gw1Var.removeSelfFromStack(true);
                }
            } else if (i == yt7.t) {
                long longValue2 = ((Long) objArr[0]).longValue();
                boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                if (longValue2 == gw1Var.a() && (booleanValue2 || gw1Var.parentLayout.getLastFragment() != gw1Var)) {
                    if (gw1Var.parentLayout.getLastFragment() == gw1Var) {
                        gw1Var.finishFragment();
                    } else {
                        gw1Var.removeSelfFromStack(true);
                    }
                }
            } else {
                int i10 = yt7.A;
                SparseArray[] sparseArrayArr = gw1Var.G6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = gw1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (k97Var2 = (k97) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && k97Var2.y2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (gw1Var.I5) {
                            bn1 bn1Var = gw1Var.D4;
                            if (bn1Var != null) {
                                ul.r(bn1Var);
                                gw1Var.D4 = null;
                            }
                            k97Var2.k.replies.read_max_id = intValue3;
                        } else {
                            bn1 bn1Var2 = new bn1(gw1Var, k97Var2, intValue3);
                            gw1Var.D4 = bn1Var2;
                            ul.f3(bn1Var2, 500L);
                        }
                    }
                } else if (i == yt7.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = gw1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (k97Var = (k97) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = k97Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer y1 = gw1Var.getMessagesController().y1(se2.M(gw1Var.e, gw1Var.getMessagesController().N0(gw1Var.e.id), false));
                            int size3 = k97Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (k97.C1(k97Var.k.replies.recent_repliers.get(i11)) == k97.C1(y1)) {
                                    k97Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            k97Var.k.replies.recent_repliers.add(0, y1);
                        }
                        TLRPC.MessageReplies messageReplies2 = k97Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = yt7.z;
                    int i13 = yt7.y;
                    if ((i == i13 || i == i12) && gw1Var.l6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = gw1Var.s4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = gw1Var.A4;
                            ArrayList arrayList2 = gw1Var.M6;
                            if (intValue4 > i14) {
                                gw1Var.A4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    k97 k97Var5 = (k97) arrayList2.get(i15);
                                    int f12 = k97Var5.f1();
                                    if (!k97Var5.O3() && f12 > 0 && f12 <= gw1Var.A4) {
                                        if (!k97Var5.F4()) {
                                            break;
                                        }
                                        k97Var5.J5();
                                        pu1 pu1Var = gw1Var.D0;
                                        if (pu1Var != null) {
                                            pu1Var.H(k97Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > gw1Var.B4) {
                                gw1Var.B4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    k97 k97Var6 = (k97) arrayList2.get(i16);
                                    int f13 = k97Var6.f1();
                                    if (k97Var6.O3() && f13 > 0 && f13 <= gw1Var.B4) {
                                        if (!k97Var6.F4()) {
                                            break;
                                        }
                                        k97Var6.J5();
                                        pu1 pu1Var2 = gw1Var.D0;
                                        if (pu1Var2 != null) {
                                            pu1Var2.M(k97Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        gw1Var.p6(i, objArr);
        gw1Var.q6(i, objArr);
        gw1Var.r6(i, objArr);
        gw1Var.s6(i, objArr);
        gw1Var.t6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        j51 j51Var = this.Y1;
        if (j51Var != null && this.visibleDialog == j51Var) {
            j51Var.p1.p0(false);
            this.Y1.d();
            this.Y1.p1.v0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.Y1 && dialog != this.Aa && !(dialog instanceof ay0) && super.dismissDialogOnPause(dialog)) {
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
        gd();
        Pc();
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
        if (this.Nb != z) {
            this.Nb = z;
            checkSystemBarColors();
        }
    }

    public final TextureView e6(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        ul.r(this.Q8);
        if (this.K8 == null) {
            ws1 ws1Var = new ws1(this, getParentActivity(), (byte) 2);
            this.K8 = ws1Var;
            ws1Var.setOutlineProvider(new fm0(this, (byte) 3));
            this.K8.setClipToOutline(true);
            this.K8.setWillNotDraw(false);
            ay ayVar = new ay(getParentActivity());
            this.M8 = ayVar;
            ayVar.setBackgroundColor(0);
            if (z) {
                this.K8.addView(this.M8, n0f.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.N8 = textureView;
            textureView.setOpaque(false);
            this.M8.addView(this.N8, n0f.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.K8.getParent();
        if (viewGroup != null && viewGroup != this.m1) {
            viewGroup.removeView(this.K8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            this.m1.addView(this.K8, 1, new FrameLayout.LayoutParams(ul.d3(e8(), T7()), ul.d3(e8(), T7())));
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
        d9c d9cVar = this.g2;
        if (d9cVar != null) {
            return d9cVar.c;
        }
        if (se2.c0(this.e) && I4()) {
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
            mj5 a = mj5.a(this.currentAccount);
            String str = this.J3;
            int i = this.classGuid;
            int i2 = this.d4;
            int i3 = this.n6;
            this.n6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.O7 != 0) {
            qh7 messagesController = getMessagesController();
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
                qh7 messagesController2 = getMessagesController();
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
                qh7 messagesController3 = getMessagesController();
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
            qh7 messagesController4 = getMessagesController();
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
            qh7 messagesController5 = getMessagesController();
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
        ts1 ts1Var = this.a0;
        boolean z = ts1Var.o3;
        if (z) {
            ts1Var.g2();
            this.S3 = true;
        }
        ul.i3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void eb(boolean z) {
        k97 k97Var = this.c8;
        if (k97Var != null) {
            if (z) {
                boolean[] zArr = this.W6;
                zArr[1] = true;
                zArr[0] = true;
                this.a8 = 0;
                this.c7 = 0;
            }
            this.W7 = 0;
            this.X7 = false;
            bb(k97Var);
            this.c8 = null;
        }
    }

    public final void ec(k97 k97Var) {
        cc(true, k97Var, null, null, true, 0, null, false, 0L, true);
    }

    public final void ed() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.ed():void");
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.extendActionMode(android.view.Menu):boolean");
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
            this.Z1 = new m7((byte) 1, getParentActivity(), this);
            N7();
            TextView textView = new TextView(getParentActivity());
            this.Yc = textView;
            int i = svb.Xe;
            qwb.X(textView, i, getResourceProvider());
            this.Yc.setTextSize(1, 14.0f);
            this.Yc.setGravity(17);
            this.Yc.setPadding(ul.M(16.0f), ul.M(10.0f), ul.M(16.0f), ul.M(10.0f));
            this.Yc.setText(fg6.M0(2131744946, null));
            this.b1.addView(this.Yc, n0f.o(-1, -2));
            this.b1.i(2, this.Yc);
            this.b1.h(this.Yc);
            this.b1.j(this.Yc, false, false);
            this.Z1.setClickable(true);
            this.b1.addView(this.Z1, n0f.o(-1, 44));
            this.b1.i(2, this.Z1);
            this.b1.h(this.Z1);
            TextView textView2 = new TextView(getParentActivity());
            this.c2 = textView2;
            int i2 = svb.q7;
            qwb.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.c2;
            float M = ul.M(18.0f);
            int M2 = ul.M(4.0f);
            qwb.R(textView3, svb.W(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, qwb.g(i2, 25), getResourceProvider());
            this.c2.setTag(Integer.valueOf(i2));
            this.c2.setTextSize(1, 14.0f);
            this.c2.setTypeface(ul.o());
            this.c2.setSingleLine(true);
            this.c2.setMaxLines(1);
            this.c2.setGravity(17);
            this.Z1.addView(this.c2, n0f.e(-1, -1, 51));
            this.c2.setOnClickListener(new tm1(this, (byte) 7));
            db6 db6Var = new db6(getParentActivity(), this.Da);
            this.i2 = db6Var;
            qwb.X(db6Var, i, getResourceProvider());
            this.i2.setTextSize(1, 13.3f);
            this.i2.setDisablePaddingsOffset(true);
            qwb.G(this.i2, svb.Xl, getResourceProvider());
            this.i2.setGravity(17);
            this.i2.setPadding(0, ul.M(9.0f), 0, ul.M(9.0f));
            this.b1.addView(this.i2, n0f.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.b1.i(8, this.i2);
            this.b1.h(this.i2);
            TextView textView4 = new TextView(getParentActivity());
            this.a2 = textView4;
            int i3 = svb.Ye;
            qwb.X(textView4, i3, getResourceProvider());
            this.a2.setVisibility(8);
            this.a2.setTextSize(1, 14.0f);
            this.a2.setTypeface(ul.o());
            this.a2.setSingleLine(true);
            this.a2.setMaxLines(1);
            this.a2.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
            this.a2.setGravity(17);
            TextView textView5 = this.a2;
            float M3 = ul.M(18.0f);
            int M4 = ul.M(4.0f);
            qwb.R(textView5, svb.W(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, qwb.g(i3, 25), getResourceProvider());
            this.Z1.addView(this.a2, n0f.e(-1, -1, 51));
            this.a2.setOnClickListener(new tm1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.d2 = textView6;
            qwb.X(textView6, i3, getResourceProvider());
            this.d2.setVisibility(8);
            this.d2.setTextSize(1, 14.0f);
            this.d2.setTypeface(ul.o());
            this.d2.setSingleLine(true);
            this.d2.setMaxLines(1);
            this.d2.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
            this.d2.setGravity(17);
            this.d2.setText(fg6.M0(2131745756, null));
            qwb.R(this.d2, svb.f0(getThemedColor(i3) & 436207615, 3, -1), null, qwb.g(i3, 25), getResourceProvider());
            this.b1.addView(this.d2, n0f.o(-1, 48));
            this.b1.i(4, this.d2);
            this.b1.h(this.d2);
            this.d2.setOnClickListener(new tm1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.j2 = imageView;
            imageView.setImageResource(2131231990);
            this.j2.setContentDescription(fg6.M0(2131751999, null));
            ImageView imageView2 = this.j2;
            int i4 = svb.i6;
            qwb.R(imageView2, svb.N(getThemedColor(i4), 0, 0), null, qwb.M(i4), getResourceProvider());
            qwb.s(this.j2, svb.Ue, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.j2.setScaleType(ImageView.ScaleType.CENTER);
            this.Z1.addView(this.j2, n0f.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.j2.setOnClickListener(new tm1(this, (byte) 10));
        }
    }

    public final int f7(int i) {
        return (int) gu2.B((((this.A0.getMeasuredHeight() - this.ab) - this.R9) - this.w.e()) - ul.M(53.0f), i, 2.0f, -ul.M(2.0f));
    }

    public final boolean f8() {
        if (this.m0 != null && k8()) {
            return true;
        }
        return false;
    }

    public final void f9(View view, boolean[] zArr, o8 o8Var, View view2) {
        int i;
        int i2;
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets != null) {
            i = rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom;
        } else {
            i = 0;
        }
        if (i > 0 && !zArr[0] && o8Var == this.i9 && o8Var.isShowing() && view2.isLaidOut()) {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            int height = (view2.getHeight() + iArr[1]) - (view.getHeight() - i);
            int i3 = ul.m;
            int i4 = this.l9;
            if (height > 0) {
                i2 = ul.M(8.0f) + height;
            } else {
                i2 = 0;
            }
            int max = Math.max(i3, i4 - i2);
            if (max != this.l9) {
                zArr[0] = true;
                int i5 = this.k9;
                this.l9 = max;
                o8Var.update(i5, max, -1, -1);
            }
        }
    }

    public final void fb(int r23, java.util.ArrayList r24, boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.fb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void fc(k97 k97Var, vv1 vv1Var) {
        cc(true, k97Var, null, null, true, 0, vv1Var, false, 0L, true);
    }

    public final void fd() {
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
        ts1 ts1Var = this.a0;
        if (ts1Var != null && ts1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        b12 b12Var = this.y1;
        if (z && !z3) {
            z4 = true;
        }
        b12Var.e(1, z4, z2);
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        o8 o8Var = this.i9;
        if (o8Var != null) {
            o8Var.e = false;
            M5(true);
        }
    }

    public final void g5() {
        k97 k97Var;
        if (!this.R4 && (k97Var = this.c8) != null) {
            if (this.M6.indexOf(k97Var) >= 0) {
                this.S4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.Q4 != null) {
        } else {
            nn1 nn1Var = new nn1(this, (byte) 13);
            this.Q4 = nn1Var;
            ul.e3(nn1Var);
        }
    }

    public final void g6() {
        int i;
        if (this.g2 == null && getParentActivity() != null) {
            if (this.M2 == null) {
                b6();
            }
            d9c d9cVar = new d9c(getParentActivity(), this, this.currentAccount, a(), I4(), getResourceProvider());
            this.g2 = d9cVar;
            d9cVar.S = new hq1(this, (byte) 3);
            d9cVar.setSideMenuBackgroundDrawable(this.L.c(d9cVar, c2e.o(this.Da), false));
            d9c d9cVar2 = this.g2;
            d9cVar2.setTopMenuBackgroundDrawable(this.L.c(d9cVar2, c2e.o(this.Da), false));
            this.g2.setCurrentTopic(c());
            this.g2.setOnNewTopicSelected(new hq1(this, (byte) 4));
            this.g2.setOnTopicSelected(new xm1(this, (byte) 3));
            this.g2.setOnDialogSelected(new xm1(this, (byte) 4));
            int indexOfChild = this.m1.indexOfChild(this.Z);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.m1.addView(this.g2, i, n0f.f(-1.0f, -1, 51, 0, -ul.M(5.0f), 0, 0));
            this.g2.m();
            Fd();
            ls1 ls1Var = this.X1;
            if (ls1Var != null) {
                ls1Var.bringToFront();
            }
        }
    }

    public final int g7(k97 k97Var) {
        return f7(V6(k97Var, !TextUtils.isEmpty(this.i8))) - qb(k97Var);
    }

    public final boolean g8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.A0 != null && fma.c()) {
            Boolean bool = this.cc;
            if (bool == null) {
                bool = Boolean.valueOf(wc6.e(360928));
                this.cc = bool;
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
                if ((!z3 || ((this.d7 != 0 && !zArr[1]) || arrayList.isEmpty())) && this.Y6 && f2 > this.R9 && (!arrayList.isEmpty() ? i2 != 0 : this.bc)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || !this.inTransitionAnimation || (frameLayout = this.f1) == null || frameLayout.getVisibility() != 0 || this.f1.getChildCount() <= 0) {
                    if (!z && this.f7 == 0) {
                        X4(this.fragmentBeginToShow);
                    }
                    if (fma.o() != 0 && !this.qa && this.fragmentBeginToShow) {
                        if (z && this.f7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable m = this.Da.m();
                        uu1 uu1Var = this.m1;
                        if (uu1Var != null) {
                            m = uu1Var.getBackgroundImage();
                        }
                        if (m instanceof em7) {
                            em7 em7Var = (em7) m;
                            if (em7Var.F != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    em7Var.d();
                                    if (em7Var.F) {
                                        em7Var.f = 1.0f - ((em7Var.f - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        em7Var.d = true;
                                    }
                                }
                                em7Var.F = z2;
                                em7Var.a();
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                em7Var.E = f3;
                                em7Var.z();
                            } else if (z2) {
                                em7Var.z();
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

    public final void gc(wb7 wb7Var) {
        bc(true, null, null, null, null, true, 0, null, false, 0L, wb7Var, true);
    }

    public final void gd() {
        b12 b12Var = this.y1;
        uy uyVar = this.w;
        if (b12Var != null) {
            this.y1.setTranslationY((((-uyVar.d()) - this.U.getInputBubbleHeight()) - t7(z8c.c)) - ul.M(13.0f));
        }
        if (this.s1 != null) {
            this.s1.setTranslationY((-uyVar.d()) - ul.M(16.0f));
        }
    }

    @Override
    public final ap5 getBackButtonState() {
        return ap5.a;
    }

    @Override
    public final rv3 getEdgeToEdgeSupportMode() {
        return rv3.c;
    }

    @Override
    public final qe2 getGroupCall() {
        qe2 qe2Var;
        if (this.g4 == 0 && (qe2Var = this.p8) != null && (qe2Var.b instanceof TLRPC.TL_groupCall)) {
            return qe2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.g4 == 2) {
            ArrayList arrayList = this.M6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ul.M(80.0f) + V6((k97) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public nvb getResourceProvider() {
        return this.Da;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        tta ttaVar;
        tta ttaVar2;
        View view;
        w44 w44Var;
        w44 w44Var2;
        w44 w44Var3;
        w44 w44Var4;
        w44 w44Var5;
        w44 w44Var6;
        w44 w44Var7;
        w44 w44Var8;
        w44 w44Var9;
        w44 w44Var10;
        w44 w44Var11;
        w44 w44Var12;
        View view2;
        if (this.w7) {
            return null;
        }
        int i = 0;
        if (this.za) {
            this.za = false;
            return null;
        }
        x10 x10Var = new x10(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ee));
        arrayList.add(new swb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Fe));
        arrayList.add(new swb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ge));
        arrayList.add(new swb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.He));
        b8();
        arrayList.add(new swb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, svb.G8));
        arrayList.add(new swb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, svb.E8));
        arrayList.add(new swb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, svb.F8));
        xr1 xr1Var = this.p1;
        if (xr1Var != null) {
            ttaVar = xr1Var.getTitleTextView();
        } else {
            ttaVar = null;
        }
        arrayList.add(new swb(ttaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.A8));
        xr1 xr1Var2 = this.p1;
        if (xr1Var2 != null) {
            ttaVar2 = xr1Var2.getTitleTextView();
        } else {
            ttaVar2 = null;
        }
        int i2 = svb.B8;
        arrayList.add(new swb(ttaVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        xr1 xr1Var3 = this.p1;
        if (xr1Var3 != null) {
            view = xr1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new swb(i2, view));
        arrayList.add(new swb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.C8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = svb.D8;
        arrayList.add(new swb(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.x8));
        j87 j87Var = (j87) getThemedDrawable("drawableMsgIn");
        j87 j87Var2 = (j87) getThemedDrawable("drawableMsgInMedia");
        j87 j87Var3 = (j87) getThemedDrawable("drawableMsgInSelected");
        j87 j87Var4 = (j87) getThemedDrawable("drawableMsgInMediaSelected");
        j87 j87Var5 = (j87) getThemedDrawable("drawableMsgOut");
        j87 j87Var6 = (j87) getThemedDrawable("drawableMsgOutMedia");
        j87 j87Var7 = (j87) getThemedDrawable("drawableMsgOutSelected");
        j87 j87Var8 = (j87) getThemedDrawable("drawableMsgOutMediaSelected");
        if (j87Var != null) {
            Drawable[] drawableArr = j87Var.A;
            int i4 = svb.ta;
            arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, drawableArr, (rwb) null, i4));
            arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, j87Var2.A, (rwb) null, i4));
            Drawable[] drawableArr2 = j87Var5.A;
            int i5 = svb.tb;
            arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, drawableArr2, (rwb) null, i5));
            arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, j87Var6.A, (rwb) null, i5));
        }
        if (!this.Da.q(false)) {
            arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, new Drawable[]{j87Var5, j87Var6}, (rwb) null, svb.ub));
            arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, new Drawable[]{j87Var5, j87Var6}, (rwb) null, svb.vb));
            arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, new Drawable[]{j87Var5, j87Var6}, (rwb) null, svb.wb));
        }
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, new Drawable[]{j87Var7, j87Var8}, (rwb) null, svb.Sc));
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.hd));
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.id));
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Nd));
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Tb));
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Vd));
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Zb));
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Wd));
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.ac));
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.bc));
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.nc));
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.pc));
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.oc));
        arrayList.add(new swb(this.A0, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.gf));
        this.Da.getClass();
        ws1 ws1Var = this.g3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = svb.Je;
        arrayList.add(new swb(ws1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (rwb) null, i6));
        arrayList.add(new swb(this.T, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (rwb) null, i6));
        arrayList.add(new swb(this.a0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (rwb) null, svb.Ml));
        arrayList.add(new swb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Qe));
        arrayList.add(new swb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Re));
        arrayList.add(new swb(this.a0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (rwb) null, svb.bg));
        arrayList.add(new swb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.eg));
        ts1 ts1Var = this.a0;
        int i7 = svb.dg;
        arrayList.add(new swb(ts1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i7));
        arrayList.add(new swb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i7));
        arrayList.add(new swb(this.a0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (rwb) null, svb.fg));
        arrayList.add(new swb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (rwb) null, svb.Uf));
        arrayList.add(new swb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, x10Var, svb.Xf));
        ts1 ts1Var2 = this.a0;
        if (ts1Var2 != null) {
            w44Var = ts1Var2.getEmojiView();
        } else {
            w44Var = null;
        }
        arrayList.add(new swb(w44Var, 0, new Class[]{w44.class}, (String[]) null, (Drawable[]) null, x10Var, svb.Cf));
        ts1 ts1Var3 = this.a0;
        if (ts1Var3 != null) {
            w44Var2 = ts1Var3.getEmojiView();
        } else {
            w44Var2 = null;
        }
        arrayList.add(new swb(w44Var2, 0, new Class[]{w44.class}, (String[]) null, (Drawable[]) null, x10Var, svb.Df));
        ts1 ts1Var4 = this.a0;
        if (ts1Var4 != null) {
            w44Var3 = ts1Var4.getEmojiView();
        } else {
            w44Var3 = null;
        }
        arrayList.add(new swb(w44Var3, 0, new Class[]{w44.class}, (String[]) null, (Drawable[]) null, x10Var, svb.Ef));
        ts1 ts1Var5 = this.a0;
        if (ts1Var5 != null) {
            w44Var4 = ts1Var5.getEmojiView();
        } else {
            w44Var4 = null;
        }
        arrayList.add(new swb(w44Var4, 0, new Class[]{w44.class}, (String[]) null, (Drawable[]) null, x10Var, svb.Gf));
        ts1 ts1Var6 = this.a0;
        if (ts1Var6 != null) {
            w44Var5 = ts1Var6.getEmojiView();
        } else {
            w44Var5 = null;
        }
        arrayList.add(new swb(w44Var5, 0, new Class[]{w44.class}, (String[]) null, (Drawable[]) null, x10Var, svb.Hf));
        ts1 ts1Var7 = this.a0;
        if (ts1Var7 != null) {
            w44Var6 = ts1Var7.getEmojiView();
        } else {
            w44Var6 = null;
        }
        arrayList.add(new swb(w44Var6, 0, new Class[]{w44.class}, (String[]) null, (Drawable[]) null, x10Var, svb.Jf));
        ts1 ts1Var8 = this.a0;
        if (ts1Var8 != null) {
            w44Var7 = ts1Var8.getEmojiView();
        } else {
            w44Var7 = null;
        }
        arrayList.add(new swb(w44Var7, 0, new Class[]{w44.class}, (String[]) null, (Drawable[]) null, x10Var, svb.Kf));
        ts1 ts1Var9 = this.a0;
        if (ts1Var9 != null) {
            w44Var8 = ts1Var9.getEmojiView();
        } else {
            w44Var8 = null;
        }
        arrayList.add(new swb(w44Var8, 0, new Class[]{w44.class}, (String[]) null, (Drawable[]) null, x10Var, svb.Of));
        ts1 ts1Var10 = this.a0;
        if (ts1Var10 != null) {
            w44Var9 = ts1Var10.getEmojiView();
        } else {
            w44Var9 = null;
        }
        arrayList.add(new swb(w44Var9, 0, new Class[]{w44.class}, (String[]) null, (Drawable[]) null, x10Var, svb.Ff));
        ts1 ts1Var11 = this.a0;
        if (ts1Var11 != null) {
            w44Var10 = ts1Var11.getEmojiView();
        } else {
            w44Var10 = null;
        }
        arrayList.add(new swb(w44Var10, 0, new Class[]{w44.class}, (String[]) null, (Drawable[]) null, x10Var, svb.Bf));
        ts1 ts1Var12 = this.a0;
        if (ts1Var12 != null) {
            w44Var11 = ts1Var12.getEmojiView();
        } else {
            w44Var11 = null;
        }
        arrayList.add(new swb(w44Var11, 0, new Class[]{w44.class}, (String[]) null, (Drawable[]) null, x10Var, svb.Mf));
        ts1 ts1Var13 = this.a0;
        if (ts1Var13 != null) {
            w44Var12 = ts1Var13.getEmojiView();
        } else {
            w44Var12 = null;
        }
        arrayList.add(new swb(w44Var12, 0, new Class[]{w44.class}, (String[]) null, (Drawable[]) null, x10Var, svb.If));
        ts1 ts1Var14 = this.a0;
        if (ts1Var14 != null) {
            hdc trendingStickersAlert = ts1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.P());
            }
            arrayList.add(new swb((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.a0.getStickersArrowDrawable()}, (rwb) null, svb.Ll));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.N3;
            } else {
                view2 = this.O3;
            }
            arrayList.add(new swb(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.uj));
        }
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Pf));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Qf));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Rf));
        arrayList.add(new swb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rwb) null, svb.v7));
        arrayList.add(new swb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (rwb) null, svb.u7));
        arrayList.add(new swb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (rwb) null, svb.A7));
        arrayList.add(new swb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rwb) null, svb.y7));
        arrayList.add(new swb(this.O2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, svb.d6));
        NumberTextView numberTextView = this.U2;
        int i9 = svb.We;
        arrayList.add(new swb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i9));
        ImageView imageView = this.h3;
        int i10 = svb.z8;
        arrayList.add(new swb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i10));
        arrayList.add(new swb(this.i3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i10));
        arrayList.add(new swb(this.n1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Zc));
        arrayList.add(new swb(this.A0, 131072, new Class[]{wg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (rwb) null, svb.xf));
        e91 e91Var = this.S;
        int i11 = svb.cd;
        arrayList.add(new swb(e91Var, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i11));
        arrayList.add(new swb(this.q2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i11));
        arrayList.add(new swb(this.n1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i11));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.K6));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.k6));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Mc));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.lg));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.mg));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ih));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Jh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Kh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Lh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Mh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Nh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Oh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ph));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Qh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Rh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Sh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Th));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Uh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Xh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Yh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Zh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Vh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Wh));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.a7));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Jc));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.rk));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.tk));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.sk));
        int i12 = svb.uk;
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i12));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i12));
        v02 v02Var = this.Ea;
        if (v02Var != null) {
            arrayList.add(new swb(v02Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i9));
            arrayList.add(new swb(v02Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ue));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((swb) obj).n = this.Da;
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
        return svb.U0(str);
    }

    public final void h5(boolean z) {
        if (this.F5 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i < arrayList.size()) {
                    k97 k97Var = (k97) arrayList.get(i);
                    if (k97Var != null && k97Var.f1() == this.F5.f1() && k97.B0(k97Var.k) == k97.B0(this.F5.k)) {
                        this.F5 = k97Var;
                        vv1 vv1Var = this.D5;
                        if (vv1Var != null) {
                            vv1Var.a(k97Var);
                        }
                        if (z) {
                            o97 o97Var = this.x5;
                            if (o97Var != null) {
                                k97 k97Var2 = this.F5;
                                f97 f97Var = this.B5;
                                if (f97Var == null) {
                                    f97Var = T6(k97Var2.d1());
                                }
                                o97Var.f(k97Var2, f97Var, this.l6, this.D5);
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
                gt1 gt1Var = new gt1(this, getParentActivity(), this, this.Da);
                this.e2 = gt1Var;
                this.b1.addView(gt1Var, n0f.r(-1, 36, 83));
                this.b1.i(12, this.e2);
                this.b1.h(this.e2);
            }
        }
    }

    public final int h7(View view) {
        if4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom()) + "} chatHeight=" + this.A0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.A0.getPaddingBottom());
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
        float f = this.Bd.e;
        ktf ktfVar = this.Gd;
        float B = ez6.B(1.0f, f, 1.0f - ((float[]) ktfVar.b)[5], 1.0f);
        hw1 hw1Var = this.e1;
        if (hw1Var != null) {
            hw1Var.setTotalVisibilityFactor(B);
        }
        ts1 ts1Var = this.a0;
        if (ts1Var != null) {
            ts1Var.setTranslationY(ul.M(54.0f) * B);
        }
        ws1 ws1Var = this.g3;
        if (ws1Var != null) {
            ws1Var.setTranslationY(ul.M(54.0f) * B);
        }
        xs1 xs1Var = this.d1;
        if (xs1Var != null) {
            xs1Var.setTranslationY(ul.M(54.0f) * B);
        }
        ws1 ws1Var2 = this.T;
        if (ws1Var2 != null) {
            ws1Var2.setTranslationY(ul.M(54.0f) * B);
        }
        tb2 tb2Var = this.U;
        if (tb2Var != null) {
            tb2Var.setInputBubbleAlpha((int) ((1.0f - B) * 255.0f));
            this.U.setInputBubbleTranslationY(ul.M(54.0f) * B);
        }
        Tc();
        xs1 xs1Var2 = this.d1;
        in0 in0Var = this.zd;
        if (xs1Var2 != null) {
            xs1Var2.setTotalVisibilityFactor((1.0f - in0Var.e) * ((float[]) ktfVar.b)[3]);
        }
        ve2 ve2Var = this.oa;
        if (ve2Var != null) {
            float f2 = in0Var.e;
            if (ve2Var.T != f2) {
                ve2Var.T = f2;
                this.fragmentView.invalidate();
            }
        }
        C5();
    }

    public final void hb() {
        this.wc = null;
        this.uc = 0;
        this.vc = -1;
        this.xc = null;
        this.yc = null;
        this.y1.d(false);
    }

    public final void hc(boolean z, TLRPC.WebPage webPage, boolean z2) {
        cc(z, null, null, webPage, true, 0, null, z2, 0L, true);
    }

    public final void hd(boolean z) {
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
            if (objArr == null && !this.zc && !this.X2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (objArr != null && !this.zc && !this.X2) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.zc && !this.X2) {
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
                    this.b3.setInterpolator(n63.h);
                    this.b3.setDuration(360L);
                    this.b3.addListener(new jq1(this, z5, z6, z7));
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
    public final boolean hideKeyboardOnShow() {
        k97 k97Var = this.m4;
        if (k97Var != null && k97Var.N1() == 0 && se2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    public TLRPC.User i() {
        return this.f;
    }

    public final void i5() {
        xs1 xs1Var;
        ws1 ws1Var;
        ws1 ws1Var2;
        ts1 ts1Var = this.a0;
        if (ts1Var != null && ts1Var.o4) {
            MediaController.z().O = false;
            return;
        }
        TLRPC.Chat chat = this.e;
        if (chat != null && !se2.v(chat)) {
            MediaController.z().O = false;
        } else if (!a.x && (((xs1Var = this.d1) == null || xs1Var.getVisibility() != 0) && (((ws1Var = this.T) == null || ws1Var.getVisibility() != 0) && ((ws1Var2 = this.g3) == null || ws1Var2.getVisibility() != 0)))) {
            MediaController.z().O = true;
        } else {
            MediaController.z().O = false;
        }
    }

    public final void i6() {
        if (this.N3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Da);
            this.N3 = undoView;
            undoView.setAdditionalTranslationY(ul.M(51.0f));
            this.m1.addView(this.N3, n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final xv1 i7() {
        xv1 xv1Var = this.sd;
        if (xv1Var == null) {
            xv1 xv1Var2 = new xv1(this);
            this.sd = xv1Var2;
            return xv1Var2;
        }
        return xv1Var;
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
            yw6.d0(this.currentAccount).H0(false, true, null);
            la(user.id, this.D8, false);
        }
    }

    public final void ia(boolean z, boolean z2) {
        if (this.S3) {
            ul.f3(new rz(this, (byte) 19), 200L);
            if (z2) {
                this.S3 = false;
            }
        }
        if (z && !this.ob) {
            ul.X2(getParentActivity(), this.classGuid);
        }
    }

    public final void ib(defpackage.qd2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.ib(qd2):void");
    }

    public final void ic(boolean z) {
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
                this.v3.addListener(new gr1(this, (byte) 4));
                this.v3.start();
            }
            if (!z) {
                P7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void id(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.id(int, boolean):void");
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int x0;
        if (b8()) {
            nvb resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                x0 = resourceProvider.g(svb.w8);
            } else {
                x0 = svb.x0(null, svb.w8, true);
            }
            if (qo2.h(x0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = svb.I.o();
        } else {
            z = this.Bc;
        }
        return !z;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        f8c f8cVar;
        qt1 qt1Var;
        l89 l89Var;
        if ((this.g4 == 5 && (this.M6.isEmpty() || this.s4 == 0)) || (((f8cVar = this.n0) != null && (f8cVar.y > 0.0f || f8cVar.c0)) || this.A9 || this.Dd.f || !this.M9 || (((qt1Var = this.eb) != null && qt1Var.s) || ((l89Var = this.wa) != null && l89Var.a())))) {
            return false;
        }
        return true;
    }

    public final boolean j5(boolean z, boolean z2) {
        ts1 ts1Var = this.a0;
        if (ts1Var == null || !ts1Var.V0()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
            boolean z3 = this.a0.d1;
            wd wdVar = alertDialog$Builder.a;
            if (z3) {
                wdVar.S = fg6.M0(2131751353, null);
                wdVar.U = fg6.M0(2131751354, null);
            } else {
                wdVar.S = fg6.M0(2131751350, null);
                wdVar.U = fg6.M0(2131751351, null);
            }
            alertDialog$Builder.j(fg6.M0(2131751352, null), new x51((byte) 2, this, z2));
            alertDialog$Builder.g(fg6.M0(2131751729, null), null);
            showDialog(wdVar);
            return true;
        }
        return true;
    }

    public final ArrayList j6(k97 k97Var, boolean z) {
        ArrayList t = xg4.t(k97Var);
        int f1 = k97Var.f1();
        k97Var.A0();
        if (f1 != 0) {
            ArrayList arrayList = this.M6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                k97 k97Var2 = (k97) arrayList.get(size);
                if ((k97.B0(k97Var2.k) != this.d7 || k97.B0(k97Var.k) == this.d7) && (((this.h == null && k97Var2.f1() > f1) || (this.h != null && k97Var2.f1() < f1)) && ((k97.R4(k97Var2.k) || k97Var2.h4()) && !k97Var2.S4() && !k97Var2.g4() && (!z || (k97Var2.k.media_unread && !k97Var2.O3()))))) {
                    t.add(k97Var2);
                }
            }
        }
        return t;
    }

    public final long j7() {
        k97 k97Var;
        TLRPC.Message message;
        k97 k97Var2;
        TLRPC.Message message2;
        if (!se2.p0(this.e) || !se2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.s4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (k97Var2 = this.H5) != null && (message2 = k97Var2.k) != null) {
            return ai3.n(message2.saved_peer_id);
        }
        if (i == 0 && (k97Var = this.F5) != null && (message = k97Var.k) != null) {
            return ai3.n(message.saved_peer_id);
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
        tL_messages_toggleBotInAttachMenu.bot = qh7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new vp1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void ja() {
        this.R4 = true;
        vu1 vu1Var = this.w9;
        ul.r(vu1Var.f0);
        vu1Var.z = false;
        no1 no1Var = new no1(this, (byte) 2);
        int i = this.W7;
        if (i != 0) {
            tb(i, 0, false, this.V7 ? 1 : 0, true, 0, null, null, no1Var);
            return;
        }
        int i2 = this.U7;
        if (i2 > 0) {
            tb(i2, 0, true, this.V7 ? 1 : 0, true, 0, null, null, no1Var);
            return;
        }
        sb(!this.Wb, no1Var);
        this.Wb = false;
        if (!this.V4.isEmpty()) {
            this.c5 = true;
            this.b5 = ((Integer) this.V4.get(0)).intValue();
        }
    }

    public final void jb() {
        em7 j;
        ew1 ew1Var = this.Da;
        if (ew1Var != null) {
            Drawable m = ew1Var.m();
            if (this.fragmentView != null) {
                m = this.m1.getBackgroundImage();
            }
            if (m instanceof z92) {
                m = ((z92) m).c(true);
            }
            if (m instanceof em7) {
                ((em7) m).x(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof j87) && (j = ((j87) themedDrawable).j()) != null) {
                j.x(false);
            }
        }
    }

    public final void jc(boolean z) {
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
                this.w3.addUpdateListener(new ym1(this, (byte) 3));
                this.w3.addListener(new gr1(this, (byte) 6));
                this.w3.start();
            }
            if (!z) {
                P7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void jd() {
        k97 k97Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.x4 && !this.X4.isEmpty() && this.V4.size() == 1 && ((Integer) this.V4.get(0)).intValue() == c() + 1) {
            k97Var = (k97) this.X4.get(this.V4.get(0));
        } else {
            k97Var = null;
        }
        this.n4 = k97Var;
        if (this.x4 && k97Var != null && (message = k97Var.k) != null && (tL_forumTopic = this.r4) != null && !k97.w5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.n4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (se2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!se2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
                    return;
                }
            }
            this.n4 = null;
        }
    }

    @Override
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
        tb(i, i2, z, i3, z2, i4, null, null, null);
    }

    public final void k5() {
        if (!this.Qc) {
            this.Qc = true;
            if (!this.Rc && this.g4 == 0 && !getMessagesController().F1().b && getMessagesController().F1().c() > 2) {
                if (this.K1 != null && qh7.e1().getInt("savedhint", 0) < 1) {
                    this.K1.w();
                    this.Rc = true;
                    qh7.e1().edit().putInt("savedhint", qh7.e1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", qh7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.L1 != null && qh7.e1().getInt("savedsearchhint", 0) < 1) {
                    this.L1.w();
                    this.Rc = true;
                    qh7.e1().edit().putInt("savedsearchhint", qh7.e1().getInt("savedsearchhint", 0) + 1).apply();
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
            k97 k97Var = (k97) arrayList.get(i3);
            int i4 = k97Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.D0.N.add(k97Var);
            }
            i3++;
        }
        cs1 cs1Var = this.A0;
        if (cs1Var != null) {
            cs1Var.setEmptyView(null);
        }
        if (this.D0.N.isEmpty()) {
            tc(true);
        }
        pu1 pu1Var = this.D0;
        pu1Var.M = true;
        pu1Var.J(true);
        i6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 81, new tp1(this, i, i2, z), new no1(this, (byte) 18));
    }

    public final int k7() {
        return this.m1.getBackgroundSizeY();
    }

    public final boolean k8() {
        if (c8()) {
            return getMessagesController().F1().e();
        }
        d9c d9cVar = this.g2;
        if (d9cVar == null || !d9cVar.a.f) {
            return false;
        }
        if (!se2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!ijc.w(user) || !user.bot_forum_sidebar) {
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
            yw6.d0(this.currentAccount).H0(false, true, null);
            la(user.id, this.D8, false);
        }
    }

    public final void kb() {
        boolean z;
        k97 k97Var;
        CharSequence charSequence;
        boolean z2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j;
        xs1 xs1Var;
        ts1 ts1Var = this.a0;
        if (ts1Var != null && ts1Var.s2) {
            return;
        }
        TLRPC.SuggestedPost suggestedPost = null;
        if (!this.m5 && ts1Var != null && (xs1Var = this.d1) != null && xs1Var.getVisibility() != 0) {
            k97Var = this.F5;
            charSequence = ul.o1(this.a0.getDraftMessage());
            z = this.a0.N3;
        } else {
            z = true;
            k97Var = null;
            charSequence = null;
        }
        if (this.E5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        yw6 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && ul.X0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Y = mediaDataController.Y(charSequenceArr, z2, false);
        long N5 = N5(k97Var);
        TLRPC.DraftMessage T = getMediaDataController().T(this.l6, N5);
        if (T != null) {
            richMessage = T.rich_message;
        } else {
            richMessage = null;
        }
        yw6 mediaDataController2 = getMediaDataController();
        long j2 = this.l6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (k97Var != null && !k97Var.p && k97Var.j1 == null && !this.E5) {
            message = k97Var.k;
        } else {
            message = null;
        }
        vv1 vv1Var = this.D5;
        wb7 wb7Var = this.y5;
        if (wb7Var != null) {
            suggestedPost = wb7Var.c();
        }
        TLRPC.SuggestedPost suggestedPost2 = suggestedPost;
        ts1 ts1Var2 = this.a0;
        if (ts1Var2 != null) {
            j = ts1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.U1(j2, N5, charSequence2, Y, message, vv1Var, suggestedPost2, j, !z, false, richMessage);
    }

    public final boolean kc() {
        ts1 ts1Var = this.a0;
        if (ts1Var != null && ts1Var.getVisibility() == 0) {
            SharedPreferences e1 = qh7.e1();
            if (!e1.getBoolean("gifhint", false)) {
                e1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.t2 == null) {
                    if (!this.t5) {
                        ts1 ts1Var2 = this.a0;
                        if (ts1Var2 != null) {
                            ts1Var2.a0();
                            yw6.d0(ts1Var2.R).Y0(true, true, false, 0);
                            tz1 tz1Var = ts1Var2.V0;
                            tz1Var.L(false, false);
                            tz1Var.Q(false, false);
                            tz1Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        uu1 uu1Var = this.m1;
                        int indexOfChild = uu1Var.indexOfChild(this.U);
                        if (indexOfChild != -1) {
                            ts1 ts1Var3 = this.a0;
                            ts1Var3.a0();
                            yw6.d0(ts1Var3.R).Y0(true, true, false, 0);
                            tz1 tz1Var2 = ts1Var3.V0;
                            tz1Var2.L(false, false);
                            tz1Var2.Q(false, false);
                            tz1Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.L2 = view;
                            view.setBackgroundResource(2131232698);
                            int i = indexOfChild + 1;
                            uu1Var.addView(this.L2, i, n0f.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            uk5 x4 = x4(310.0f, 3, i, false);
                            this.t2 = x4;
                            x4.d = 2300L;
                            x4.u(fg6.M0(2131743863, null));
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

    public final void kd(boolean z) {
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
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean z3;
        String str2;
        F6(str, null);
        if (r5()) {
            if (!arrayList3.isEmpty() && !TextUtils.isEmpty(str)) {
                tea b = tea.b(str, this.l6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = X6();
                z3 = z2;
                b.L = z3;
                b.Q = j2;
                b.R = j7();
                b.T = this.y5;
                vea.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.l6, false, false, true, 0, 0, null, -1, j2, j7(), this.y5);
            k5 accountInstance = getAccountInstance();
            vea.U(i, this.l6, j, j2, j7(), accountInstance, this.D5, null, this.F5, this.m4, this.H5, this.y5, null, X6(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            E4();
        }
    }

    public final void l5() {
        qd2 qd2Var;
        uk5 uk5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        uk5 uk5Var2 = this.M1;
        if (uk5Var2 != null && !uk5Var2.W && !this.Tc && this.Qc && !this.Dd.f && System.currentTimeMillis() - this.Sc > 1800 && qh7.e1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof qd2) {
                        qd2Var = (qd2) childAt;
                        xb9 xb9Var = qd2Var.N;
                        k97 primaryMessageObject = qd2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !xb9Var.s.isEmpty()) {
                            qd2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + xb9Var.c;
                            if (f >= ul.M(240.0f) && f <= (ul.q.y - ul.M(25.0f)) - ul.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    qd2Var = null;
                    break;
                }
            }
            if (qd2Var != null) {
                xb9 xb9Var2 = qd2Var.N;
                this.Tc = true;
                qd2Var.getLocationInWindow(iArr);
                this.M1.setTranslationY(((iArr[1] - uk5Var.getTop()) - ul.M(120.0f)) + xb9Var2.c);
                this.M1.p(0.0f, (((ub9) xb9Var2.s.get(0)).z / 2.0f) + (-ul.M(16.0f)) + iArr[0] + xb9Var2.b);
                this.M1.w();
                qh7.e1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            ul.r(new rz(this, (byte) 17));
            ul.f3(new rz(this, (byte) 17), 2000L);
        }
    }

    public final void l6(qd2 qd2Var, k97 k97Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        qd2 qd2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        k97 k97Var2 = k97Var;
        final xv0 xv0Var = new xv0(this, k97Var2, characterStyle, (byte) 26);
        sy5 L = sy5.L(this, qd2Var);
        o1a o1aVar = new o1a(getParentActivity(), this.Da);
        L.p = new kn1(o1aVar, (byte) 0);
        if (!str.startsWith("video?") && !q11.g(Uri.parse(str), false, null)) {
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
            qd2Var2 = qd2Var;
        } else {
            if (z2 && !z3) {
                i3 = 2131231932;
            } else {
                i3 = 2131232273;
            }
            if (z2 && !z3) {
                i4 = 2131747466;
            } else {
                i4 = 2131747492;
            }
            String M0 = fg6.M0(i4, null);
            z4 = z;
            i = 2131232273;
            str2 = "mailto:";
            ze7 ze7Var = new ze7(this, str, characterStyle, k97Var2, qd2Var, z2, z3, xv0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            k97Var2 = k97Var2;
            z6 = z2;
            qd2Var2 = qd2Var;
            L.b(i3, M0, ze7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, fg6.M0(2131747468, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    xv0 xv0Var2 = xv0Var;
                    gw1 gw1Var = this;
                    switch (b) {
                        case 0:
                            gw1Var.S8(xv0Var2, str3);
                            return;
                        default:
                            gw1Var.T8(xv0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !T2) {
            L.b(2131231932, fg6.M0(2131747466, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    xv0 xv0Var2 = xv0Var;
                    gw1 gw1Var = this;
                    switch (b) {
                        case 0:
                            gw1Var.S8(xv0Var2, str3);
                            return;
                        default:
                            gw1Var.T8(xv0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia n1 = k97.n1(k97Var2);
        if ((n1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = n1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            L.b(2131231841, fg6.M0(2131747465, null), new mn1(this, k97Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751721;
        } else if (startsWith) {
            i2 = 2131751719;
        } else {
            i2 = 2131751720;
        }
        L.b(2131232111, fg6.M0(i2, null), new zg(this, str, k97Var2, startsWith, (byte) 5), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232528, fg6.M0(2131742441, null), new pm1(this, str, (byte) 2), false);
        }
        o1aVar.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            o1aVar.f(qd2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof egc) {
            String d = q11.d(((egc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            o1aVar.f(qd2Var2, characterStyle2, spannableString2, false);
        } else {
            o1aVar.f(qd2Var2, characterStyle2, null, false);
        }
        showDialog(o1aVar);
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
            k97 k97Var = (k97) f10.g(1, arrayList);
            if ((((k97) arrayList.get(0)).k.date >= i && k97Var.k.date <= i) || (k97Var.k.date >= i && this.U6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    k97 k97Var2 = (k97) arrayList.get(size);
                    if (k97Var2.k.date >= i && k97Var2.f1() != 0) {
                        int f1 = k97Var2.f1();
                        if (k97.B0(k97Var2.k) != this.d7) {
                            i4 = 0;
                        }
                        k(f1, 0, false, i4, true, 0);
                        return;
                    }
                }
            } else if (!ai3.B(this.l6)) {
                int M0 = this.C0.M0();
                int K0 = this.C0.K0();
                while (true) {
                    if (K0 <= M0) {
                        pu1 pu1Var = this.D0;
                        int i5 = pu1Var.K;
                        if (K0 >= i5 && K0 < pu1Var.L && (message = ((k97) arrayList.get(K0 - i5)).k) != null) {
                            if (message.date < i) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            if (z()) {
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
                wd wdVar = this.nc;
                if (wdVar != null) {
                    wdVar.dismiss();
                }
                hd(false);
                wd wdVar2 = new wd(3, this.Da, getParentActivity());
                this.nc = wdVar2;
                wdVar2.setOnCancelListener(this.La);
                this.nc.t(1000L);
                int i6 = this.n6;
                this.s9 = i6;
                this.u9 = false;
                this.z6.add(Integer.valueOf(i6));
                this.t9 = 0;
                this.v9 = false;
                qh7 messagesController = getMessagesController();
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
                Vc();
                this.n3.setTag(null);
            }
        }
    }

    public final void l9(TLRPC.User user, AtomicBoolean atomicBoolean, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = qh7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new vp1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void la(long j, String str, boolean z) {
        ma();
        j51 j51Var = this.Y1;
        if (j51Var != null) {
            j51Var.a1(j, str, z, false);
        }
    }

    public final void lb() {
        qd2 qd2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.A0.getChildCount()) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof wg2) && childAt.getBottom() > 0 && childAt.getTop() < this.A0.getHeight()) {
                qd2Var = childAt;
                break;
            }
            if (childAt instanceof qd2) {
                qd2 qd2Var2 = (qd2) childAt;
                int min = Math.min(qd2Var2.getBottom(), this.A0.getHeight()) - Math.max(0, qd2Var2.getTop());
                if (min > i2) {
                    qd2Var = qd2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (qd2Var != null) {
            fs1 fs1Var = this.C0;
            this.A0.getClass();
            fs1Var.h1(RecyclerView.S(qd2Var), qd2Var.getTop() - ((int) this.R9), false);
        }
    }

    public final void lc() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                ul.f3(new rz(this, (byte) 6), 1000L);
            }
        }
    }

    public final void ld(boolean z) {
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
            pu1 pu1Var = this.D0;
            if (pu1Var.O) {
                int i6 = pu1Var.F;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().R0();
                    return;
                }
                return;
            }
            final int b = pu1Var.b();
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
                    mj5 a = mj5.a(this.currentAccount);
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
            ul.e3(new Runnable() {
                @Override
                public final void run() {
                    gw1.this.p8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void m6(CharacterStyle characterStyle, boolean z, k97 k97Var, qd2 qd2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        k97 k97Var2;
        k97 k97Var3;
        k97 k97Var4;
        TLRPC.WebPage webPage2;
        k97 k97Var5;
        qd2 qd2Var2;
        k97 messageObject;
        ArrayList arrayList;
        f97 f97Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!Z7() && (k97Var == null || (message = k97Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            qd2 qd2Var3 = null;
            if (characterStyle instanceof bgc) {
                if (objArr == null || a() == 489000) {
                    ((bgc) characterStyle).a();
                    i6();
                    UndoView undoView = this.N3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && qd2Var != null) {
                    qd2Var.f3(-1);
                }
            } else if (characterStyle instanceof fgc) {
                TLRPC.User X1 = getMessagesController().X1(Utilities.A(((fgc) characterStyle).getURL()));
                if (X1 != null) {
                    qh7.s1(this.currentAccount).J3(X1, null, this, 0);
                }
                if (z && qd2Var != null) {
                    qd2Var.f3(-1);
                }
                Y9(k97Var, false, false);
            } else if (characterStyle instanceof rr4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((rr4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = qd2Var.getMessageObject()) == null) {
                    qd2Var2 = qd2Var;
                } else {
                    if (messageObject.d1() != 0 && (f97Var = (f97) this.P6.f(messageObject.d1())) != null) {
                        arrayList = f97Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = xg4.t(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = fg6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    sy5 L = sy5.L(this, qd2Var);
                    o1a o1aVar = new o1a(getParentActivity(), this.Da);
                    L.p = new kn1(o1aVar, (byte) 0);
                    L.b(2131232111, fg6.M0(2131746007, null), new tn1(this, o1aVar, A, (byte) 0), false);
                    qd2Var2 = qd2Var;
                    L.b(2131232085, fg6.M0(2131746008, null), new lf7(this, L, messageObject, qd2Var, A, tL_messageEntityFormattedDate, o1aVar, (byte) 5), false);
                    L.b(2131232270, fg6.M0(2131746006, null), new un1(this, L, e, tL_messageEntityFormattedDate, arrayList2, o1aVar, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    o1aVar.e(L);
                    o1aVar.f(qd2Var2, characterStyle, spannableString, false);
                    showDialog(o1aVar);
                }
                if (qd2Var2 != null) {
                    qd2Var2.f3(-1);
                }
            } else if (characterStyle instanceof cgc) {
                String url = ((cgc) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    n6(qd2Var, characterStyle, url.substring(4));
                    if (z && qd2Var != null) {
                        qd2Var.f3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.G6;
                if (k97Var != null) {
                    if (url.startsWith("/")) {
                        if (zfc.h) {
                            ts1 ts1Var = this.a0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            ts1Var.K1(k97Var, url, z, z4);
                            if (!z && this.a0.getFieldText() == null) {
                                D7(false);
                            }
                        }
                        if (z && qd2Var != null) {
                            qd2Var.f3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (k97Var.e5()) {
                            webPage2 = k97Var.k.media.webpage;
                            k97Var4 = k97Var;
                        } else {
                            k97 k97Var6 = k97Var.C;
                            if (k97Var6 != null && k97Var6.e5()) {
                                k97Var4 = k97Var.C;
                                webPage2 = k97Var4.k.media.webpage;
                            } else {
                                k97Var4 = k97Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            rx3.D0(this, k97Var4, this.fb, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, X7());
                            return;
                        }
                        if (!k97.L4(k97Var4.k) && (k97Var5 = k97Var4.C) != null) {
                            if (k97.B0(k97Var5.k) == this.l6) {
                                c = 0;
                            }
                            k97 k97Var7 = (k97) sparseArrayArr[c].get(k97Var4.C.f1());
                            if (k97Var7 == null) {
                                k97Var4 = k97Var4.C;
                            } else {
                                k97Var4 = k97Var7;
                            }
                        } else {
                            qd2Var3 = qd2Var;
                        }
                        k97Var4.c0 = intValue / ((float) k97Var4.M0());
                        wa(qd2Var3, k97Var4);
                        return;
                    }
                }
                if (k97Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!k97Var.J3() && (k97Var3 = k97Var.C) != null) {
                        if (k97.B0(k97Var3.k) == this.l6) {
                            c2 = 0;
                        }
                        k97Var2 = (k97) sparseArrayArr[c2].get(k97Var.C.f1());
                    } else {
                        k97Var2 = k97Var;
                    }
                    if (k97Var2 != null) {
                        float f = intValue2;
                        float M0 = f / ((float) k97Var2.M0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(k97Var2)) {
                            k97Var2.b0 = M0;
                            mediaController.k0(k97Var2, M0);
                            if (mediaController.G()) {
                                mediaController.V(k97Var2);
                            }
                        } else {
                            k97Var2.c0 = f / ((float) k97Var2.M0());
                            mediaController.V(k97Var2);
                        }
                        if (z && qd2Var != null) {
                            qd2Var.f3(-1);
                        }
                        if (!k97.R4(k97Var2.k)) {
                            showDialog(new l30(getParentActivity(), this.Da));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c D = c.D(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    cea ceaVar = new cea(this, qd2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        jr1 Z9 = Z9(qd2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (Z9 != null) {
                            Z9.b = new vn1(zArr, (byte) 0);
                            Z9.d();
                        }
                        D.m0(new wn1(this, zArr, Z9, userArr, ceaVar, (byte) 0), substring);
                    } else {
                        ceaVar.run();
                    }
                    if (qd2Var != null) {
                        qd2Var.f3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    jr1 Z92 = Z9(qd2Var, characterStyle);
                    TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
                    tL_payments_getBankCardData.number = substring2;
                    Z92.b = new cn1(this, getConnectionsManager().sendRequest(tL_payments_getBankCardData, new lo0(this, Z92, qd2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().u3, 1, true), (byte) 4);
                    Z92.d();
                    qd2Var.f3(-1);
                } else {
                    oa(characterStyle, url, z, qd2Var, k97Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    n6(qd2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    l6(qd2Var, k97Var, characterStyle, url2);
                    if (qd2Var != null) {
                        qd2Var.f3(-1);
                    }
                } else {
                    Y9(k97Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        q11.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof egc;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || ul.F3(url2)) {
                        if (k97Var != null) {
                            i2 = k97Var.f1();
                        } else {
                            i2 = 0;
                        }
                        if (ta(url2, qd2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (k97Var != null) {
                            TLRPC.MessageMedia messageMedia = k97Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = k97Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || q11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    kd4.g.J(url2);
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(k97Var) == null) {
                                        createArticleViewer(false).L(k97Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (k97Var != null) {
                            i = k97Var.f1();
                        } else {
                            i = 0;
                        }
                        if (!ta(url2, qd2Var, characterStyle, i, 1)) {
                            z3 = z5;
                        } else {
                            return;
                        }
                    }
                    if (q11.A(url2)) {
                        z2 = false;
                    } else {
                        z2 = z3;
                    }
                    Oa(2, url2, characterStyle, qd2Var, z2);
                }
            }
        }
    }

    public final float m7() {
        d9c d9cVar = this.g2;
        if (d9cVar != null) {
            return d9cVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void m8(o8 o8Var) {
        if (Build.VERSION.SDK_INT >= 30 && o8Var != null && o8Var.isShowing()) {
            View contentView = o8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final cf7 cf7Var = new cf7(this, rootView, zArr, o8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(cf7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new wl1(cf7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void m9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof TLRPC.TL_attachMenuBotsBot) {
            TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject;
            qh7.s1(this.currentAccount).k4(tL_attachMenuBotsBot.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
            if (i() != null) {
                tLObject2 = i();
            } else {
                tLObject2 = this.e;
            }
            if (!yw6.v(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    pvb.x(null, 2131753090, h41.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    pvb.x(null, 2131753093, h41.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    pvb.x(null, 2131753089, h41.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !se2.V(chat)) {
                        pvb.x(null, 2131753091, h41.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && se2.V(chat2)) {
                        pvb.x(null, 2131753092, h41.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                la(user.id, this.D8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                qy qyVar = new qy(getParentActivity());
                qyVar.setColor(svb.x0(null, svb.ia, false));
                qwb.h(svb.L5, null, qyVar);
                qyVar.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                wd wdVar = alertDialog$Builder.a;
                wdVar.W = qyVar;
                wdVar.U = ul.U2(fg6.a0("BotRequestAttachPermission", null, 2131752970, ijc.r(user)));
                alertDialog$Builder.j(fg6.M0(2131753139, null), new gu(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    ni2 ni2Var = new ni2(5, getResourceProvider(), getParentActivity());
                    ni2Var.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
                    ni2Var.setBackground(svb.M0(false));
                    ni2Var.setMultiline(true);
                    ni2Var.e(ul.U2(fg6.a0(null, null, 2131747455, ijc.r(user))), "", true, false, false);
                    if (fg6.a0) {
                        M = ul.M(16.0f);
                    } else {
                        M = ul.M(8.0f);
                    }
                    if (fg6.a0) {
                        M2 = ul.M(8.0f);
                    } else {
                        M2 = ul.M(16.0f);
                    }
                    ni2Var.setPadding(M, 0, M2, 0);
                    ni2Var.setOnClickListener(new xc1(ni2Var, atomicBoolean, (byte) 7));
                    wdVar.H = (byte) 6;
                    alertDialog$Builder.n(ni2Var);
                }
                alertDialog$Builder.o();
            } else {
                s5d.a(getParentActivity(), new yt(this, user, tL_attachMenuBot, (byte) 9), null);
            }
        }
    }

    public final void ma() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            ts1 ts1Var = this.a0;
            if (ts1Var == null || TextUtils.isEmpty(ts1Var.getSlowModeTimer())) {
                ts1 ts1Var2 = this.a0;
                if (ts1Var2 != null && ts1Var2.M7.f) {
                    z = true;
                } else {
                    z = false;
                }
                S5();
                j51 j51Var = this.Y1;
                if (!z && this.g4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                j51Var.V2 = z2;
                j51Var.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                TLRPC.Chat chat = this.e;
                if ((chat == null || this.y5 == null) && !z && this.g4 != 9) {
                    if (chat != null && !se2.N(chat) && this.e.slowmode_enabled) {
                        this.Y1.X0(10, true);
                    } else {
                        this.Y1.X0(-1, true);
                    }
                } else {
                    this.Y1.X0(1, true);
                }
                j51 j51Var2 = this.Y1;
                j51Var2.b2 = true;
                j51Var2.B2.setVisibility(0);
                j51Var2.Z1 = (byte) 0;
                j51Var2.G0 = false;
                j51Var2.H0 = false;
                j51Var2.o1 = true;
                j51Var2.K0 = null;
                t7 t7Var = j51Var2.w2;
                if (t7Var != null) {
                    j51Var2.v2.setTranslationY(0.0f);
                    t7Var.setVisibility(8);
                }
                this.Y1.v0();
                this.Y1.j0().setText(this.a0.getFieldText());
                j51 j51Var3 = this.Y1;
                j51Var3.z0 = this.Da;
                showDialog(j51Var3);
            }
        }
    }

    public final void mb(defpackage.k97 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.mb(k97):void");
    }

    public final void mc(k97 k97Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        z31 G = h41.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new rm1(this, i);
        G.k(true);
        this.V3 = k97Var;
        this.W3 = i;
    }

    public final void md(boolean z) {
        String M0;
        if (this.g4 != 3 && !ijc.w(this.f)) {
            xr1 xr1Var = this.p1;
            if (xr1Var != null && this.s4 != 0) {
                if (this.x4) {
                    Dd();
                } else {
                    boolean z2 = this.v4;
                    k97 k97Var = this.m4;
                    if (z2) {
                        if (k97Var != null && k97Var.y2()) {
                            this.p1.setTitle(fg6.G(this.m4.N1(), "Comments", new Object[0]));
                        } else {
                            this.p1.setTitle(fg6.M0(2131751954, null));
                        }
                    } else if (k97Var != null) {
                        xr1Var.setTitle(fg6.G(k97Var.N1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.q4 != null) {
                if (this.m4.N1() == 0) {
                    if (this.v4) {
                        M0 = fg6.M0(2131747905, null);
                    } else {
                        M0 = fg6.M0(2131747847, null);
                    }
                } else {
                    M0 = fg6.M0(2131751333, null);
                }
                k97 k97Var2 = this.q4;
                k97Var2.k.message = M0;
                k97Var2.v = M0;
                if (z) {
                    this.D0.M(k97Var2, true, false);
                }
            }
        }
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        F6(((uea) arrayList.get(0)).d, ((uea) arrayList.get(0)).i);
        vea.W(getAccountInstance(), arrayList, this.l6, this.F5, this.m4, null, this.D5, true, false, this.H5, null, z, i, 0, ((uea) arrayList.get(0)).t, null, X6(), 0L, false, j, j7(), this.y5, null, false);
        E4();
        if (i != 0) {
            int i2 = this.h4;
            if (i2 == -1) {
                this.h4 = 0;
                i2 = 0;
            }
            this.h4 = arrayList.size() + i2;
            od(true);
        }
    }

    public final void n5(k97 k97Var) {
        if (k97Var.D == 4 && !this.I8) {
            boolean z = fma.a;
            if (!qh7.e1().contains("mapPreviewType")) {
                this.I8 = true;
                xj.p0(getParentActivity(), this.currentAccount, new nn1(this, (byte) 10), true, this.Da);
            }
        }
    }

    public final void n6(qd2 qd2Var, CharacterStyle characterStyle, String str) {
        jr1 Z9 = Z9(qd2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().l0.get(ud8.i(str, false));
        lv0 lv0Var = new lv0(this, qd2Var, str, tL_contact, characterStyle, (byte) 3);
        if (tL_contact != null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                lv0Var.a(X1);
                return;
            } else {
                getMessagesStorage().a.b(new xv0(this, tL_contact, lv0Var, (byte) 27));
                return;
            }
        }
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = ud8.i(str, false);
        Z9.b = new cn1(this, getConnectionsManager().sendRequest(tL_contacts_resolvePhone, new io0(this, Z9, lv0Var, (byte) 15)), (byte) 2);
        Z9.d();
    }

    public final int n7() {
        return (int) (m7() * ul.M(71.0f));
    }

    public final boolean n8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.n8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void n9(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                TLRPC.User user = tL_contacts_resolvedPeer.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    TLRPC.TL_messages_getAttachMenuBot tL_messages_getAttachMenuBot = new TLRPC.TL_messages_getAttachMenuBot();
                    tL_messages_getAttachMenuBot.bot = qh7.s1(this.currentAccount).o1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getAttachMenuBot, new dm(this, user, (byte) 14));
                }
            }
        }
    }

    public final void na() {
        ty2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        S5();
        this.Y1.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.Y1.X0(1, false);
        j51 j51Var = this.Y1;
        j51Var.Y2 = true;
        j51Var.b0(null);
        this.Y1.v0();
        j51 j51Var2 = this.Y1;
        j51Var2.z0 = this.Da;
        if (this.visibleDialog != null) {
            j51Var2.show();
        } else {
            showDialog(j51Var2);
        }
    }

    public final void nb(long j) {
        fs1 fs1Var;
        k97 messageObject;
        int h7;
        int abs;
        int i = -1;
        if (this.A0 != null && (fs1Var = this.C0) != null && fs1Var.y < 0) {
            int i2 = 0;
            if (this.W6[0] && fs1Var.K0() == 0) {
                this.F7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                if (RecyclerView.S(childAt) >= 0 && (childAt instanceof qd2) && (messageObject = ((qd2) childAt).getMessageObject()) != null && messageObject.Z1() == j && (abs = Math.abs((h7 = h7(childAt)))) < i3) {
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

    public final void nc(boolean z) {
        boolean z2;
        b12 b12Var = this.y1;
        if (b12Var != null) {
            if (z && !se2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            b12Var.e(2, z2, true);
            if (!z) {
                this.U7 = 0;
            }
        }
    }

    public final void nd(int i, k97 k97Var) {
        k97 k97Var2;
        SparseArray sparseArray = this.I6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (k97Var == null) {
            k97Var2 = new k97(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            k97Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            k97 k97Var3 = (k97) this.G6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (k97Var3 != null) {
                if (k97Var == null) {
                    k97Var3.C = k97Var2;
                } else {
                    k97Var3.C = k97Var;
                }
                pu1 pu1Var = this.D0;
                if (pu1Var != null) {
                    pu1Var.M(k97Var3, true, false);
                }
            }
        }
        if (k97Var == null) {
            sparseArray.remove(i);
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.g4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof gw1) && ((gw1) eVar).X7()) {
                return false;
            }
        }
        if (this.Z6 && !this.Bb) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean o() {
        return this.Q9;
    }

    public final void o5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.o5(boolean):void");
    }

    public final void o6(defpackage.mg0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.o6(mg0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
    }

    public final t7 o7() {
        t7 t7Var = this.m0;
        if (t7Var != null && t7Var.getVisibility() == 0 && this.m0.getWidth() != 0 && this.actionBar != null && (this.m0.getParent() instanceof View)) {
            return this.m0;
        }
        return null;
    }

    public final void o8(boolean z, TLRPC.TL_error tL_error, TLObject tLObject, long j, boolean z2, boolean z3, boolean z4, TLObject tLObject2) {
        int i;
        boolean z5;
        this.tb = false;
        boolean z6 = true;
        if (!z && (tL_error != null || !(tLObject instanceof TLRPC.Updates))) {
            if (z3) {
                this.ub = false;
            }
            if (tL_error != null) {
                xj.c0(this.currentAccount, tL_error, this, tLObject2, new Object[0]);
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
            getNotificationCenter().k(yt7.Q, Long.valueOf(j));
            getMessagesController().i5(null);
            getNotificationCenter().k(yt7.r, new Object[0]);
            yt7 notificationCenter = getNotificationCenter();
            int i2 = qh7.w5;
            notificationCenter.k(2, 8192);
            if (z4 && z2 && !z3 && Y7() && !isFinishing()) {
                this.vb = true;
                nn1 nn1Var = this.zb;
                ul.r(nn1Var);
                ul.f3(nn1Var, 3000L);
            }
            if (!isFinishing()) {
                if (z4) {
                    i = 2131752489;
                } else if (z3) {
                    i = 2131752272;
                } else if (z2) {
                    i = 2131752273;
                } else {
                    i = 2131752491;
                }
                Zb(i);
            }
        }
        if (this.E0 != null) {
            Xb(false, true);
            if (!this.vb && !this.yb) {
                z6 = false;
            }
            Qc(z6);
            this.yb = false;
        }
    }

    public final void o9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.k97 r11, defpackage.qd2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.o9(java.lang.String, android.text.style.CharacterStyle, k97, qd2, int, int):void");
    }

    public final void oa(final CharacterStyle characterStyle, final String str, boolean z, final qd2 qd2Var, final k97 k97Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (qd2Var != null) {
                    qd2Var.f3(-1);
                }
                String substring = str.substring(1);
                jr1 Z9 = Z9(qd2Var, characterStyle);
                TLObject c2 = getMessagesController().c2(substring);
                wn1 wn1Var = new wn1(this, Z9, qd2Var, substring, characterStyle);
                TL_account.checkUsername checkusername = new TL_account.checkUsername();
                checkusername.username = substring;
                Z9.b = new cn1(this, getConnectionsManager().sendRequest(checkusername, new lo0(this, c2, wn1Var, substring, Z9, (byte) 4)), (byte) 7);
                Z9.d();
                return;
            } else if (characterStyle == null) {
                qy0 qy0Var = new qy0(1, (nvb) this.Da, (Context) getParentActivity(), false);
                qy0Var.F();
                if (str.startsWith("video?")) {
                    i = Utilities.z(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    qy0Var.O = ul.h0(i2, false, false);
                    qy0Var.P = false;
                } else {
                    qy0Var.O = q11.d(str, true);
                    qy0Var.P = false;
                    qy0Var.Q = true;
                }
                CharSequence[] charSequenceArr = (Z7() || !(k97Var == null || (message = k97Var.k) == null || !message.noforwards)) ? new CharSequence[]{fg6.M0(2131747492, null)} : new CharSequence[]{fg6.M0(2131747492, null), fg6.M0(2131751725, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        gw1.this.o9(str, characterStyle, k97Var, qd2Var, i2, i3);
                    }
                };
                qy0Var.L = charSequenceArr;
                qy0Var.K = onClickListener;
                qy0Var.G0 = new o1(qd2Var, (byte) 12);
                showDialog(qy0Var);
                return;
            } else {
                if (qd2Var != null) {
                    qd2Var.f3(-1);
                }
                l6(qd2Var, k97Var, characterStyle, str);
                return;
            }
        }
        Y9(k97Var, false, false);
        String c = q11.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!se2.O(lowerCase, this.e) && !ijc.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().I3(lowerCase, this, 0, Z9(qd2Var, characterStyle));
                    return;
                } else {
                    Oa(0, str, characterStyle, qd2Var, false);
                    return;
                }
            }
            xr1 xr1Var = this.p1;
            if (xr1Var != null) {
                xr1Var.e(false, false);
            } else {
                Rb();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Oa(0, str, characterStyle, qd2Var, false);
        } else {
            int i3 = this.g4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new dj5(str, this.resourceProvider));
                    return;
                } else {
                    sa(str, false);
                    return;
                }
            }
            this.p9.j(str);
            if (this.g4 != 7) {
                finishFragment();
            }
        }
    }

    public final void ob() {
        int i;
        int i2;
        cs1 cs1Var = this.A0;
        if (cs1Var != null && this.C0 != null) {
            for (int childCount = cs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                i2 = RecyclerView.S(childAt);
                if (i2 >= 0) {
                    if (childAt instanceof qd2) {
                        if (((qd2) childAt).getCurrentMessagesGroup() == null) {
                            i = h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof km1) {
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
        int i;
        if (this.Z3 != null) {
            in0 in0Var = this.Dd;
            if (in0Var.f != z) {
                in0Var.a(z, true);
                if (!z && this.g4 == 7) {
                    l96 l96Var = (l96) this.a4.getLayoutManager();
                    Object E = this.b4.E((l96Var.M0() + l96Var.K0()) / 2);
                    Object E2 = this.b4.E(l96Var.K0());
                    Object E3 = this.b4.E(l96Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.D0.G();
                        int K0 = this.C0.K0();
                        int M0 = this.C0.M0();
                        int i2 = ((k97) E).k.id;
                        int i3 = ((k97) E2).k.id;
                        int i4 = ((k97) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((k97) G.get(i6)).k.id == i3) {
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
                            if (((k97) G.get(i6)).k.id == i4) {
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
                            if (((k97) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.C0.g1(this.D0.K + i5, (this.A0.getHeight() - V6((k97) G.get(i5), true)) / 2);
                        }
                    }
                }
                ao aoVar = this.k3;
                if (aoVar != null) {
                    if (in0Var.f) {
                        i = 2131745491;
                    } else {
                        i = 2131745490;
                    }
                    aoVar.c(fg6.M0(i, null), !fg6.a0, true);
                }
                uk5 uk5Var = this.M1;
                if (uk5Var != null && uk5Var.W) {
                    uk5Var.f(true);
                }
                eu1 eu1Var = this.Q1;
                if (eu1Var != null && eu1Var.W) {
                    eu1Var.f(true);
                }
                ts1 ts1Var = this.a0;
                if (ts1Var != null) {
                    ts1Var.L0();
                }
                qd();
            }
        }
    }

    public final void od(boolean z) {
        ts1 ts1Var = this.a0;
        if (ts1Var != null) {
            ts1Var.E2(z);
        }
    }

    @Override
    public final void onActivityResultFragment(int r12, int r13, final android.content.Intent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.onActivityResultFragment(int, int, android.content.Intent):void");
    }

    @Override
    public final boolean onBackPressed(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.onBackPressed(boolean):boolean");
    }

    @Override
    public final void onBecomeFullyHidden() {
        ArrayList arrayList;
        J7();
        if (!getMessagesController().N3() && getMessagesController().J3 <= 0 && getMessagesController().d4 < 2 && !getUserConfig().p() && (arrayList = this.M6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                k97 k97Var = (k97) arrayList.get(i);
                if (k97Var != null && !k97Var.P3() && ((k97.R4(k97Var.k) || k97Var.h4()) && !k97Var.F4() && (k97Var.k.media_unread || se2.V(this.e)))) {
                    mac.z(k97Var, false);
                }
            }
        }
        this.U3 = false;
        K7();
        ArrayList arrayList2 = mac.R;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        p11 p11Var = this.yc;
        if (p11Var != null) {
            p11Var.a(false);
            this.yc = null;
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
        if (this.Yb) {
            ts1 ts1Var = this.a0;
            if (ts1Var != null) {
                ts1Var.o1();
                ts1 ts1Var2 = this.a0;
                ts1Var2.U0 = false;
                tz1 tz1Var = ts1Var2.V0;
                if (tz1Var != null) {
                    tz1Var.t(false);
                }
            }
            this.Yb = false;
        }
        if (this.K1 != null) {
            ul.f3(new hq1(this, (byte) 0), 600L);
        }
        if (this.H4 && !this.I4) {
            this.I4 = true;
            z31 I = h41.b0(this).I(2131623993, fg6.M0(2131743194, null), fg6.M0(2131743196, null));
            I.j = 5000;
            I.w = new hq1(this, (byte) 1);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        rf2 rf2Var = this.xa;
        if (rf2Var != null && rf2Var.d()) {
            this.xa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        k97 k97Var;
        long j;
        long j2;
        long j3;
        xr1 xr1Var = this.p1;
        if (xr1Var != null) {
            ViewTreeObserver viewTreeObserver = xr1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new nq1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        M5(true);
        if (!ul.Q1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.C0() || !PhotoViewer.r0().V0()) && (k97Var = MediaController.z().v0) != null && k97.L4(k97Var.k)) {
                    PhotoViewer.r0().T1(null, this, this.Da);
                    getFileLoader().e0(k97Var.F0(), false);
                    MediaController.z().m(true, true, false, true);
                    PhotoViewer r0 = PhotoViewer.r0();
                    if (k97Var.D != 0) {
                        j = this.l6;
                        j2 = this.d7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (r0.m1(k97Var, null, null, null, null, null, null, 0, this.fb, null, j, j2, j3, false, null, null)) {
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
                    inc incVar = r02.G2;
                    k97 k97Var2 = r02.S4;
                    if (incVar != null && k97Var2 != null) {
                        int i = k97Var2.K1;
                        df4.H(i).e0(k97Var2.F0(), true);
                        z.G0 = false;
                        z.n();
                        z.F0 = incVar;
                        z.v0 = k97Var2;
                        int i2 = z.n0 + 1;
                        z.n0 = i2;
                        incVar.K = new hs6(z, i2, k97Var2, (byte) 1);
                        z.Q0 = false;
                        TextureView textureView = z.H0;
                        if (textureView != null) {
                            incVar.z0(textureView);
                        }
                        z.e(k97Var2);
                        z.p0();
                        z.h0 = false;
                        k97 k97Var3 = z.v0;
                        z.v0 = k97Var2;
                        if (!fma.k(true)) {
                            z.A0(z.s);
                        }
                        z.z0(z.v0);
                        yt7.f(i).k(yt7.j2, k97Var2, k97Var3);
                    }
                    r02.G2 = null;
                }
                PhotoViewer.r0().B(false, true);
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
        bt1 bt1Var = this.va;
        float f = 0.0f;
        if (z && this.qa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof gw1) {
                this.R4 = true;
                gw1 gw1Var = (gw1) eVar;
                gw1Var.sa = this;
                this.fragmentView.setAlpha(0.0f);
                this.m1.setSkipBackgroundDrawing(true);
                this.p1.setTranslationY(ul.M(8.0f));
                this.p1.getAvatarImageView().setAlpha(0.0f);
                this.p1.getAvatarImageView().setTranslationY(-ul.M(8.0f));
                this.ra = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ts1 ts1Var = this.a0;
                if (ts1Var != null) {
                    ts1Var.measure(View.MeasureSpec.makeMeasureSpec(ul.q.x, 1073741824), -2146483649);
                }
                ws1 ws1Var = this.T;
                if (ws1Var != null) {
                    ws1Var.measure(View.MeasureSpec.makeMeasureSpec(ul.q.x, 1073741824), -2146483649);
                }
                ts1 ts1Var2 = this.a0;
                if (ts1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = ts1Var2.getMeasuredHeight();
                }
                ws1 ws1Var2 = this.T;
                if (ws1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = ws1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                ts1 ts1Var3 = gw1Var.a0;
                if (ts1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = ts1Var3.getMeasuredHeight();
                }
                ws1 ws1Var3 = this.T;
                if (ws1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = ws1Var3.getMeasuredHeight();
                }
                this.na = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new zk(this, gw1Var, (byte) 6));
                Sc();
                AnimatorSet animatorSet = new AnimatorSet();
                this.ua = animatorSet;
                animatorSet.addListener(new lr1(this, gw1Var, runnable));
                this.ua.setDuration(300L);
                this.ua.setInterpolator(n63.f);
                this.ua.playTogether(ofFloat2);
                ul.f3(bt1Var, 200L);
                return this.ua;
            }
        }
        if (this.Ia && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof l7c) {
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
                ofFloat.addUpdateListener(new ff0(this, (byte) 2));
                this.Ja = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                uu1 uu1Var = this.m1;
                if (uu1Var != null) {
                    uu1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.ua = animatorSet2;
                animatorSet2.addListener(new mr1(this, z, runnable));
                this.ua.setDuration(150L);
                this.ua.playTogether(ofFloat);
                if (z) {
                    ul.f3(bt1Var, 200L);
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
        wd wdVar = this.P;
        if (wdVar != null && dialog == wdVar) {
            getMessagesController().V(0, this.l6, false);
            fp5 fp5Var = this.parentLayout;
            if (fp5Var != null && !fp5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
                removeSelfFromStack();
                ((e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1)).finishFragment();
                return;
            }
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        boolean z;
        gqa gqaVar;
        ul.r(this.zb);
        z00 z00Var = this.rb;
        if (z00Var != null) {
            z00Var.w = null;
            jta jtaVar = (jta) z00Var.d;
            if (jtaVar.e(z00Var)) {
                jtaVar.a(false);
            }
        }
        long j = this.l6;
        int[] iArr = mac.O;
        ArrayList arrayList = new ArrayList(mac.T.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k97 k97Var = (k97) obj;
            if (k97.B0(k97Var.k) == j) {
                mac.B(k97Var);
            }
        }
        getMessagesController().G4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        y02 y02Var = this.c4;
        if (y02Var != null) {
            ul.r(y02Var.f);
            y02Var.I = false;
            td4 td4Var = y02Var.h;
            td4Var.e &= td4Var.d;
            td4Var.b();
            jd4 jd4Var = y02Var.G;
            if (jd4Var != null) {
                jd4Var.a.b(false);
                jd4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = kd4.a.a;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        ts1 ts1Var = this.a0;
        if (ts1Var != null) {
            ts1Var.f1();
        }
        xr1 xr1Var = this.p1;
        if (xr1Var != null && (gqaVar = xr1Var.d0) != null) {
            gqaVar.b(xr1Var.H);
        }
        ls1 ls1Var = this.X1;
        if (ls1Var != null && ls1Var.getAdapter() != null) {
            this.X1.getAdapter().P();
        }
        j51 j51Var = this.Y1;
        if (j51Var != null) {
            j51Var.d();
        }
        r rVar = this.q3;
        if (rVar != null) {
            rVar.j();
        }
        ty2 e = ty2.e();
        if (e.l == this.J9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.ea);
        yt7.e().j(this.fa);
        getNotificationCenter().j(this.ga);
        getNotificationCenter().j(this.ha);
        K7();
        no1 no1Var = this.d6;
        if (no1Var != null) {
            ul.r(no1Var);
            this.d6 = null;
        }
        yt7 notificationCenter = getNotificationCenter();
        jt1 jt1Var = this.Ma;
        notificationCenter.getClass();
        boolean z2 = j21.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(jt1Var)) {
                notificationCenter.o();
            }
            qh7 messagesController = getMessagesController();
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
            zfa zfaVar = this.Jb;
            if (zfaVar != null) {
                zfaVar.a();
                this.Jb = null;
            }
            getNotificationCenter().n(this, yt7.s);
            if (this.g4 == 0 && ul.Q1()) {
                getNotificationCenter().k(yt7.j0, Long.valueOf(this.l6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController z3 = MediaController.z();
                if (z3.T1 == null) {
                    z3.T1 = new kw(z3, (byte) 9);
                }
                a.d.postDelayed(z3.T1, 5000L);
            }
            k54 k54Var = this.T3;
            if (k54Var != null) {
                k54Var.g();
            }
            if (this.f != null) {
                getMessagesController().j1.remove(Long.valueOf(this.f.id));
            }
            ul.A2(getParentActivity(), this.classGuid);
            j51 j51Var2 = this.Y1;
            if (j51Var2 != null) {
                j51Var2.C0();
                this.Y1 = null;
            }
            ul.M3(getParentActivity());
            if (se2.T(this.e)) {
                getMessagesController().k5(this.e, this.classGuid, true, null);
                TLRPC.ChatFull chatFull = this.s8;
                if (chatFull != null && chatFull.linked_chat_id != 0) {
                    getMessagesController().k5(getMessagesController().M0(Long.valueOf(this.s8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            vu1 vu1Var = this.w9;
            if (vu1Var != null) {
                vu1Var.e(false);
            }
            es1 es1Var = this.B0;
            if (es1Var != null) {
                es1Var.N();
            }
            ct1 ct1Var = this.Va;
            if (ct1Var != null) {
                ct1Var.c();
            }
            this.Aa = null;
            fp5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!Td ? 1 : 0);
                fp5 parentLayout2 = getParentLayout();
                if (parentLayout2 != null && parentLayout2.getPulledDialogs() != null) {
                    int i3 = 0;
                    while (i3 < parentLayout2.getPulledDialogs().size()) {
                        if (((he0) parentLayout2.getPulledDialogs().get(i3)).b > indexOf) {
                            parentLayout2.getPulledDialogs().remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                }
            }
            Td = false;
            p11 p11Var = this.yc;
            if (p11Var != null) {
                p11Var.a(false);
                this.yc = null;
            }
            ae2 ae2Var = this.Fa;
            gw1 gw1Var = ae2Var.a;
            ArrayList arrayList2 = ae2Var.f;
            ArrayList arrayList3 = ae2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                gw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                gw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            mz8 mz8Var = this.v8;
            if (mz8Var != null) {
                mz8Var.b(true);
                this.v8 = null;
            }
            a3b a3bVar = this.ud;
            if (a3bVar != null) {
                a3bVar.setMessageCell(null);
                ul.D2(this.ud);
                this.ud = null;
                return;
            }
            return;
        }
        ql4.i("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.ic = true;
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null && k97.L4(k97Var.k)) {
            MediaController.z().l(true, true);
        } else {
            MediaController.z().s0(this.N8, null, null, false);
        }
        a3b a3bVar = this.ud;
        if (a3bVar != null) {
            a3bVar.setMessageCell(null);
            ul.D2(this.ud);
            this.ud = null;
        }
        super.onRemoveFromParent();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        j51 j51Var;
        j51 j51Var2;
        boolean z;
        boolean z2;
        boolean z3;
        b32 b32Var;
        ts1 ts1Var = this.a0;
        boolean z4 = false;
        if (ts1Var != null && i == 2 && ts1Var.Y3 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                vea.B(ts1Var.R).n0(ts1Var.X3, ts1Var.Y3);
            }
            ts1Var.Y3 = null;
            ts1Var.X3 = null;
        }
        ls1 ls1Var = this.X1;
        if (ls1Var != null && ls1Var.getAdapter() != null) {
            g67 adapter = this.X1.getAdapter();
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
            j51 j51Var3 = this.Y1;
            if (j51Var3 != null) {
                j51Var3.p1.n0();
            }
            jg2 jg2Var = this.Aa;
            if (jg2Var != null && (b32Var = jg2Var.N1) != null) {
                b32Var.p1.n0();
            }
        } else if ((i == 5 || i == 30) && (j51Var = this.Y1) != null) {
            if (i == 5 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                j51Var.K0();
            }
        } else if ((i == 17 || i == 18) && (j51Var2 = this.Y1) != null) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j51Var2.p1;
            if (iArr.length > 0 && iArr[0] == 0) {
                z4 = true;
            }
            chatAttachAlertPhotoLayout.j0(z4);
            this.Y1.p1.n0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                String M0 = fg6.M0(2131689472, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131746987, null);
                alertDialog$Builder.g(fg6.M0(2131746975, null), new cq1(this, (byte) 2));
                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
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
                    xsc.l(this.e, null, this.r8, null, getParentActivity(), this, getAccountInstance());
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
                xsc.m(user2, z2, z3, getParentActivity(), getMessagesController().Y1(this.f.id), getAccountInstance());
                return;
            }
            xsc.h(getParentActivity(), null, i);
        }
    }

    @Override
    public final void onResume() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.onResume():void");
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
            q35 q35Var = this.J;
            if (q35Var != null) {
                Iterator it = q35Var.w.iterator();
                while (it.hasNext()) {
                    jm0 jm0Var = ((lm0) it.next()).j0;
                    if (jm0Var != null) {
                        jm0Var.h = true;
                    }
                }
            }
            q35 q35Var2 = this.K;
            if (q35Var2 != null) {
                Iterator it2 = q35Var2.w.iterator();
                while (it2.hasNext()) {
                    jm0 jm0Var2 = ((lm0) it2.next()).j0;
                    if (jm0Var2 != null) {
                        jm0Var2.h = true;
                    }
                }
            }
            Paint paint = this.Y8;
            if (paint != null) {
                paint.setColor(getThemedColor(svb.s8));
            }
            RadialProgressView radialProgressView = this.s0;
            if (radialProgressView != null) {
                if (T7()) {
                    i2 = svb.Ka;
                } else {
                    i2 = svb.Zc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            xs1 xs1Var = this.d1;
            if (xs1Var != null) {
                xs1Var.setAccentColor(getThemedColor(svb.Di));
            }
            iy0 iy0Var = this.I0;
            if (iy0Var != null && iy0Var.getBackground() != null && ((themedColor4 = getThemedColor(svb.Di)) != this.L0 || this.Xb != svb.I.o())) {
                this.L0 = themedColor4;
                this.Xb = svb.I.o();
                Drawable background = this.I0.getBackground();
                svb.H1(background, themedColor4, false);
                svb.H1(background, jvb.b(themedColor4), true);
            }
            xb();
        } catch (Exception e) {
            if4.g(e, true);
        }
        Set<r7> set = this.V0;
        Set<r7> set2 = this.U0;
        try {
            RadialProgressView radialProgressView2 = this.J0;
            if (radialProgressView2 != null) {
                radialProgressView2.setProgressColor(getThemedColor(this.K0));
            }
            NumberTextView numberTextView = this.U2;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(svb.We));
            }
            RadialProgressView radialProgressView3 = this.Z2;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(svb.Ve));
            }
            db6 db6Var = this.i2;
            if (db6Var != null && this.S0) {
                db6Var.setEmojiColor(getThemedColor(svb.Xe));
            }
            if (this.P0 != null && (themedColor3 = getThemedColor(svb.y6)) != this.M0) {
                this.M0 = themedColor3;
                this.P0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.Q0 != null && (themedColor2 = getThemedColor(svb.Di)) != this.N0) {
                this.N0 = themedColor2;
                this.Q0.setTint(themedColor2);
            }
            if (this.R0 != null && (themedColor = getThemedColor(svb.H6)) != this.O0) {
                this.O0 = themedColor;
                this.R0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            rn8 rn8Var = this.Kd;
            if (rn8Var != null && (i = this.T0) >= 0) {
                rn8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(svb.p7);
                for (r7 r7Var : set2) {
                    if (r7Var != null) {
                        r7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int x0 = svb.x0(null, svb.p7, false);
                for (r7 r7Var2 : set) {
                    if (r7Var2 != null) {
                        r7Var2.a(x0, x0);
                    }
                }
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        tw1 tw1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = yt7.r;
        int i2 = yt7.L2;
        int i3 = yt7.I0;
        int i4 = yt7.s;
        if (z) {
            if (!this.g6) {
                this.g6 = true;
                ed();
            }
            iArr = this.ea == 0 ? new int[]{i, i4, i3, i2, yt7.C} : new int[]{i, i4, i3, i2};
            this.f6 = false;
            if (!z2) {
                this.h6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = ijc.D(this.f) ? new int[]{i, i4, i3, i2, yt7.X} : null;
            ts1 ts1Var = this.a0;
            if (ts1Var != null && (tw1Var = ts1Var.H2) != null) {
                ul.r(tw1Var);
                ts1Var.H2 = null;
            }
        }
        p5();
        this.ea = getNotificationCenter().p(iArr, this.ea, true);
    }

    public final void p5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.p5():void");
    }

    public final void p6(int r35, java.lang.Object... r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.p6(int, java.lang.Object[]):void");
    }

    public final k97 p7() {
        View view = this.x9;
        if (view instanceof qd2) {
            return ((qd2) view).getMessageObject();
        }
        if (view instanceof km1) {
            return ((km1) view).getMessageObject();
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
                    qh7 messagesController = getMessagesController();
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
                    qh7 messagesController2 = getMessagesController();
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
                    qh7 messagesController3 = getMessagesController();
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
                qh7 messagesController4 = getMessagesController();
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
                qh7 messagesController5 = getMessagesController();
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
            SharedPreferences.Editor edit = qh7.s1(this.currentAccount).Z3.edit();
            edit.putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
            this.V4.clear();
            this.X4.clear();
            this.Z4 = 0;
            this.d5 = 0;
            this.e5 = 0;
            id(0, true);
        }
        if (se2.p0(this.e) && se2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                gk7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new xi7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().g0(j, 0, getMessagesController().j1(-this.e.id));
                getMessagesController().j4.s(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.l6, z);
            gk7 messagesStorage2 = getMessagesStorage();
            long j2 = this.l6;
            messagesStorage2.getClass();
            messagesStorage2.J(new hj7(messagesStorage2, j2, (byte) 0));
            l6c l6cVar = getMessagesController().j4;
            l6cVar.getClass();
            ul.e3(new yq2((Object) l6cVar, -this.l6, true, (byte) 4));
        }
        this.e6.put(j, 0);
        d9c d9cVar = this.g2;
        if (d9cVar != null) {
            d9cVar.setAllTopicsHidden(false);
        }
        if (j == this.s4) {
            K5(false, null);
            this.D0.J(false);
        }
    }

    public final void pa(long j, final k97 k97Var, int i, final long j2, final int i2, final int i3, final k97 k97Var2) {
        int i4 = i;
        final TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = qh7.l1(M0);
        tL_messages_getDiscussionMessage.msg_id = i4;
        if (j21.a) {
            if4.b("getDiscussionMessage chat = " + M0.id + " msg_id = " + i4);
        }
        this.md = 0;
        this.nd = false;
        this.pd = null;
        this.qd = null;
        cs1 cs1Var = this.A0;
        if (cs1Var != null) {
            cs1Var.m1();
        }
        if (this.ld != -1) {
            getConnectionsManager().cancelRequest(this.ld, false);
        }
        if (this.kd != -1) {
            getConnectionsManager().cancelRequest(this.kd, false);
        }
        if (k97Var2 != null) {
            i4 = k97Var2.f1();
        }
        this.md = i4;
        this.nd = false;
        this.od = System.currentTimeMillis();
        cs1 cs1Var2 = this.A0;
        if (cs1Var2 != null) {
            cs1Var2.m1();
        }
        final int i5 = this.id + 1;
        this.id = i5;
        this.kd = getConnectionsManager().sendRequest(tL_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final gw1 gw1Var = gw1.this;
                final int i6 = i5;
                final int i7 = i2;
                final long j3 = j2;
                final int i8 = i3;
                final k97 k97Var3 = k97Var2;
                final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage2 = tL_messages_getDiscussionMessage;
                final TLRPC.Chat chat = M0;
                final k97 k97Var4 = k97Var;
                ul.e3(new qk1(gw1Var, new Runnable(i6, i7, j3, tLObject, i8, k97Var3, tL_messages_getDiscussionMessage2, chat, k97Var4) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final k97 f;
                    public final TLRPC.TL_messages_getDiscussionMessage h;
                    public final TLRPC.Chat n;
                    public final k97 r;

                    {
                        this.d = tLObject;
                        this.e = i8;
                        this.f = k97Var3;
                        this.h = tL_messages_getDiscussionMessage2;
                        this.n = chat;
                        this.r = k97Var4;
                    }

                    @Override
                    public final void run() {
                        int i9;
                        final gw1 gw1Var2 = gw1.this;
                        if (this.b != gw1Var2.id) {
                            return;
                        }
                        gw1Var2.kd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            gw1Var2.pd = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            gw1Var2.getMessagesController().k4(gw1Var2.pd.users, false);
                            gw1Var2.getMessagesController().d4(gw1Var2.pd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = gw1Var2.pd;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i10 = 0; i10 < gw1Var2.pd.messages.size(); i10++) {
                                TLRPC.Message message = gw1Var2.pd.messages.get(i10);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i11 = this.c;
                        final int i12 = this.e;
                        final k97 k97Var5 = this.f;
                        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage3 = this.h;
                        final TLRPC.Chat chat2 = this.n;
                        final k97 k97Var6 = this.r;
                        if (size > 0) {
                            TLRPC.Message message2 = (TLRPC.Message) arrayList.get(0);
                            TLRPC.TL_messages_getReplies tL_messages_getReplies = new TLRPC.TL_messages_getReplies();
                            tL_messages_getReplies.peer = gw1Var2.getMessagesController().m1(message2.peer_id);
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
                            final int i13 = gw1Var2.jd + 1;
                            gw1Var2.jd = i13;
                            gw1Var2.ld = gw1Var2.getConnectionsManager().sendRequest(tL_messages_getReplies, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    ul.e3(new yp1(gw1.this, i13, tLObject3, tL_error2, i11, k97Var5, tL_messages_getDiscussionMessage3, chat2, i12, k97Var6, (byte) 0));
                                }
                            });
                            return;
                        }
                        gw1Var2.Pa(gw1Var2.pd, gw1Var2.qd, i11, k97Var5, tL_messages_getDiscussionMessage3, chat2, i12, k97Var6);
                    }
                }, (byte) 13));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.kd, this.classGuid);
    }

    public final boolean pb() {
        ts1 ts1Var = this.a0;
        if (ts1Var != null && ts1Var.W0() && !this.a0.d1 && !MediaController.z().J()) {
            this.o5 = true;
            ts1 ts1Var2 = this.a0;
            this.p5 = ts1Var2.P;
            this.q5 = ts1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void pc(TLRPC.TL_game tL_game, k97 k97Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
            String M0 = fg6.M0(2131689472, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            if (X1 != null) {
                str3 = nx2.m(0, X1.first_name, X1.last_name);
            }
            wdVar.U = fg6.a0(null, null, 2131752992, str3);
            alertDialog$Builder.j(fg6.M0(2131747506, null), new wp1(this, tL_game, k97Var, str, j));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            showDialog(wdVar);
            return;
        }
        String p = ijc.p(X1);
        if (!ul.Q1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (X1 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new w7d(str, str2, tL_game.title, tL_game.short_name, k97Var));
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
        w7d.a0(str, k97Var, parentActivity, str6, str3);
    }

    public final void pd(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        b12 b12Var = this.y1;
        boolean z3 = false;
        if (b12Var != null) {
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
            b12Var.b(6).c = z;
            f27 f27Var = b12Var.e[6];
            if (f27Var != null) {
                ((jw1) f27Var.b).b(z, true);
            }
            b12 b12Var2 = this.y1;
            if (this.pb) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            b12Var2.b(5).c = z2;
            f27 f27Var2 = b12Var2.e[5];
            if (f27Var2 != null) {
                ((jw1) f27Var2.b).b(z2, true);
            }
        }
        this.L3 = i3;
        this.M3 = i2;
        qd();
        ao aoVar = this.k3;
        if (aoVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            aoVar.setClickable(z3);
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
    public final void q(int i, float f, float f2, xa4 xa4Var) {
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
            rn8 rn8Var = this.Kd;
            if (rn8Var != null) {
                rn8Var.setAnimatedVisibility(this.Bd.e);
            }
        } else {
            int i6 = 8;
            if (i == 3) {
                in0 in0Var = this.Cd;
                float f3 = 1.0f - in0Var.e;
                this.b1.setAlpha(f3);
                c12 c12Var = this.b1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                c12Var.setVisibility(i3);
                float f4 = 1.0f - in0Var.e;
                d9c d9cVar = this.g2;
                if (d9cVar != null) {
                    d9cVar.setAlpha(f4);
                    d9c d9cVar2 = this.g2;
                    if (f4 <= 0.0f) {
                        i5 = 8;
                    }
                    d9cVar2.setVisibility(i5);
                }
            } else if (i == 4) {
                ld ldVar = this.Z3;
                in0 in0Var2 = this.Dd;
                if (ldVar != null) {
                    float f5 = in0Var2.e;
                    ldVar.setAlpha(f5);
                    ld ldVar2 = this.Z3;
                    if (f5 > 0.0f) {
                        i6 = 0;
                    }
                    ldVar2.setVisibility(i6);
                }
                if (in0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                p02 p02Var = this.Z;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                p02Var.setVisibility(i2);
                x5();
                if (in0Var2.e >= 1.0f) {
                    z2 = false;
                }
                cs1 cs1Var = this.A0;
                if (z2) {
                    i4 = 0;
                }
                cs1Var.setVisibility(i4);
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

    public final boolean q5(View view) {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer != null) {
            wc(view, slowModeTimer, true);
            return true;
        }
        return false;
    }

    public final void q6(int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.q6(int, java.lang.Object[]):void");
    }

    public final int q7(int i) {
        SparseIntArray sparseIntArray = this.j5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Od;
            Od = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void q8(ck ckVar, Runnable runnable) {
        if (!this.isFinished) {
            if (ck.n(x4b.u(this.currentAccount, ckVar.a).m()).b < ckVar.b) {
                dk dkVar = ckVar.a;
                if (dkVar == dk.a) {
                    new q6b(getParentActivity(), getResourceProvider(), ckVar.a(), 13, vr4.i(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (dkVar == dk.b) {
                    new jpb(getParentActivity(), getResourceProvider(), ckVar, null).show();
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
        t7d b = t7d.b(i, j, user.id, tL_inlineBotWebView.text, tL_inlineBotWebView.url, 1, 0, j7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
            return;
        }
        String E1 = qh7.s1(this.currentAccount).E1(user.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            qh7.s1(this.currentAccount);
            qh7.g5(E1, this);
            return;
        }
        ay0 ay0Var = new ay0(getParentActivity(), getResourceProvider());
        ay0Var.B(false);
        ay0Var.C0 = true;
        ay0Var.m0 = getParentActivity();
        ay0Var.x(this, b);
        ay0Var.show();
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
                    k97 k97Var = (k97) sparseArrayArr[i2].valueAt(i3);
                    if (k97Var.D4()) {
                        i = 3;
                    } else if (k97Var.T3()) {
                        if (k97Var.Z3()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (k97Var.A3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            rf2 rf2Var = this.xa;
            if (rf2Var != null && rf2Var.d()) {
                this.xa.setHiddenByScroll(true);
            }
            Bundle j = xg4.j(3, "onlySelect", "dialogsType", true);
            j.putInt("messagesCount", this.u6);
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            j.putBoolean("canSelectTopics", true);
            xl3 xl3Var = new xl3(j);
            xl3Var.E2 = this;
            presentFragment(xl3Var);
            return;
        }
        if (Z7()) {
            if (a() > 0) {
                M0 = fg6.M0(2131750487, null);
            } else if (se2.T(this.e) && !this.e.megagroup) {
                M0 = fg6.M0(2131750489, null);
            } else {
                M0 = fg6.M0(2131750488, null);
            }
        } else {
            M0 = fg6.M0(2131750490, null);
        }
        if (z) {
            uk5 uk5Var = this.z2;
            if (uk5Var == null) {
                int indexOfChild = this.m1.indexOfChild(this.U);
                if (indexOfChild != -1) {
                    uk5Var = x4(310.0f, 1, indexOfChild + 1, false);
                    this.z2 = uk5Var;
                } else {
                    return;
                }
            }
            uk5Var.u(M0);
            this.z2.y(this.actionBar.getActionMode().j(11), true);
            return;
        }
        uk5 uk5Var2 = this.A2;
        if (uk5Var2 == null) {
            int indexOfChild2 = this.m1.indexOfChild(this.U);
            if (indexOfChild2 == -1) {
                return;
            }
            uk5Var2 = x4(310.0f, 3, indexOfChild2 + 1, false);
            this.A2 = uk5Var2;
        }
        uk5Var2.u(M0);
        this.A2.y(this.e1.getForwardButton(), true);
    }

    public final int qb(defpackage.k97 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.qb(k97):int");
    }

    public final void qc(boolean z) {
        rz rzVar = this.Ac;
        if (z) {
            if (rzVar == null) {
                rz rzVar2 = new rz(this, (byte) 3);
                this.Ac = rzVar2;
                ul.f3(rzVar2, 100L);
                return;
            }
            return;
        }
        if (rzVar != null) {
            ul.r(rzVar);
        }
        this.Ac = null;
        this.zc = false;
        hd(true);
    }

    public final void qd() {
        ao aoVar = this.j3;
        if (aoVar != null) {
            boolean z = !fg6.a0;
            int i = this.L3;
            if (i < 0) {
                aoVar.c("", z, true);
            } else if (i == 0) {
                aoVar.c(fg6.M0(2131747846, null), z, true);
            } else if (this.G3) {
                aoVar.c(fg6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.g4 != 7 && !this.Dd.f) {
                aoVar.c(fg6.a0(null, null, 2131747504, Integer.valueOf(this.M3 + 1), Integer.valueOf(this.L3)), z, true);
            } else {
                aoVar.c(fg6.G(i, "SearchMessagesResultCount", fg6.E(i, ' ')), z, true);
            }
        }
    }

    @Override
    public final y92 r() {
        return this.p1;
    }

    public final boolean r5() {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fg6.M0(2131744983, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = ul.U2(fg6.a0("SlowModeHint", null, 2131744984, slowModeTimer));
        f10.u(null, 2131747506, alertDialog$Builder, null);
        return false;
    }

    public final void r6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.r6(int, java.lang.Object[]):void");
    }

    public final int r7(int i) {
        SparseIntArray sparseIntArray = this.i5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Od;
            Od = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void r8(TLRPC.Document document) {
        this.L4.put(document, 0);
        vea.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, X6(), 0L, j7(), this.y5);
    }

    public final void r9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, final int i, k97 k97Var, int i2, int i3, k97 k97Var2) {
        boolean z;
        int i4;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.MessageReplies messageReplies;
        TLRPC.MessageReplies messageReplies2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && tL_messages_discussionMessage != null) {
            this.nd = true;
            this.A0.m1();
            Bundle bundle = new Bundle();
            final long B0 = k97.B0(((k97) arrayList.get(0)).k);
            bundle.putLong("chat_id", -B0);
            bundle.putInt("message_id", Math.max(1, tL_messages_discussionMessage.read_inbox_max_id));
            bundle.putInt("unread_count", tL_messages_discussionMessage.unread_count);
            if (messages_messages != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            gw1 gw1Var = new gw1(bundle);
            gw1Var.Pb(arrayList, chat, tL_messages_getDiscussionMessage.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
            if (i != 0) {
                gw1Var.e8 = i;
            }
            if (k97Var != null && (messageReplies = k97Var.k.replies) != null && (messageReplies2 = gw1Var.m4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (k97Var != null && (tL_messageReactions = k97Var.k.reactions) != null) {
                gw1Var.m4.k.reactions = tL_messageReactions;
            }
            vt6 vt6Var = new vt6(this, new boolean[]{false}, i2, gw1Var, (byte) 12);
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
                final int classGuid = gw1Var.getClassGuid();
                yt7.f(this.currentAccount).a(new ir1(this, classGuid, vt6Var, gw1Var), yt7.C);
                final int i7 = i4;
                Utilities.d.b(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        gw1 gw1Var2 = gw1.this;
                        qh7 messagesController = gw1Var2.getMessagesController();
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
                        messagesController.V3(messages_messages2, size2, B0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((k97) f10.g(1, arrayList)).f1(), 1, false, 0, true, gw1Var2.x4, null);
                    }
                });
                return;
            }
            vt6Var.run();
            return;
        }
        this.md = 0;
        this.nd = false;
        this.A0.m1();
        if (k97Var2 != null) {
            va(k97Var2);
        } else if (getParentActivity() != null) {
            h41.b0(this).t(fg6.M0(2131752293, null), this.Da).j();
        }
    }

    public final void ra(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        k97 k97Var;
        o97 o97Var = this.x5;
        if (o97Var != null && this.eb == null) {
            TLRPC.Peer peer = null;
            if (o97Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.Y5;
                CharSequence fieldText = this.a0.getFieldText();
                k97 k97Var2 = this.F5;
                if (k97Var2 == this.m4) {
                    k97Var = null;
                } else {
                    k97Var = k97Var2;
                }
                o97Var.e(i2, webPage, fieldText, k97Var, this.D5, this.H5);
            }
            if (!this.x5.c()) {
                this.Yb = this.a0.o3;
                Context context = this.m1.getContext();
                nm0 nm0Var = this.S8;
                o97 o97Var2 = this.x5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                ew1 ew1Var = this.Da;
                vv1 vv1Var = this.D5;
                if (vv1Var != null && vv1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                qt1 qt1Var = new qt1(this, context, this, nm0Var, o97Var2, user, chat, i3, ew1Var, i, z);
                this.eb = qt1Var;
                this.x5.x = qt1Var;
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
                if (this.Yb) {
                    ts1 ts1Var = this.a0;
                    ts1Var.U0 = true;
                    tz1 tz1Var = ts1Var.V0;
                    if (tz1Var != null) {
                        tz1Var.t(true);
                    }
                    this.a0.g2();
                    this.S3 = true;
                }
                ul.i3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void rb() {
        sb(false, null);
    }

    public final void rc(qd2 qd2Var, int i, int i2, int i3) {
        if (!this.C2.W || this.gc != qd2Var || this.hc != i3) {
            k97 messageObject = qd2Var.getMessageObject();
            if (messageObject != null && (k97.n1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) k97.n1(messageObject);
                if (k97.W4(tL_messageMediaPoll) && !k97.U4(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.C2.u(fg6.M0(2131746834, null));
                        this.gc = qd2Var;
                        this.hc = i3;
                        this.C2.x(v7(qd2Var, i2), w7(qd2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.C2.u(fg6.M0(2131746833, null));
                this.gc = qd2Var;
                this.hc = i3;
                this.C2.x(v7(qd2Var, i2), w7(qd2Var, i3), true);
            }
        }
    }

    public final void rd() {
        d6();
        String str = this.J3;
        if (str != null) {
            this.s2.e.setText(fg6.a0(null, null, 2131749101, str));
            this.a4.setEmptyView(this.s2);
            return;
        }
        this.a4.setEmptyView(null);
        this.s2.setVisibility(8);
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.o8 = bundle.getString("path");
    }

    @Override
    public final boolean s(final defpackage.xl3 r24, final java.util.ArrayList r25, final java.lang.CharSequence r26, boolean r27, final boolean r28, final int r29, final int r30, defpackage.l7c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.s(xl3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, l7c):boolean");
    }

    public final void s5(Runnable runnable, ck ckVar, boolean z) {
        if (ckVar != null && z) {
            xv0 xv0Var = new xv0(this, ckVar, runnable, (byte) 29);
            x4b u = x4b.u(this.currentAccount, ckVar.a);
            if (!u.e) {
                u.n(xv0Var, true, true);
                return;
            } else {
                xv0Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void s6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.s6(int, java.lang.Object[]):void");
    }

    public final float s7(float f) {
        gw1 gw1Var = this.Ca;
        if (gw1Var != null) {
            this = gw1Var;
        }
        c12 c12Var = this.b1;
        if (c12Var == null) {
            return 0.0f;
        }
        return c12Var.c(f);
    }

    public final void s8(TLRPC.Document document) {
        this.L4.put(document, 0);
        vea.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, X6(), 0L, j7(), this.y5);
    }

    public final void s9(long j, long j2) {
        zq0.b(this.currentAccount).i(j, j2, false);
        this.Lc = null;
    }

    public final void sa(String str, boolean z) {
        boolean z2;
        qs1 qs1Var;
        t7 t7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                d6();
                uk5 uk5Var = this.K1;
                if (uk5Var != null && uk5Var.W) {
                    uk5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                uk5 uk5Var2 = this.L1;
                if (uk5Var2 != null && uk5Var2.W) {
                    uk5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    ul.f3(new pm1(this, str, (byte) 3), 200L);
                    return;
                }
                this.J3 = str;
                this.I3 = str;
                boolean contains = str.contains("@");
                d5(true);
                if (!this.actionBar.o0) {
                    this.Ed.a(true, true);
                    t7 t7Var2 = this.j0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    r6 r6Var = this.g0;
                    if (r6Var != null) {
                        r6Var.e(8);
                    }
                    ts2 ts2Var = this.f0;
                    if (ts2Var != null) {
                        ts2Var.b(false);
                    }
                    if ((this.s4 == 0 || (i = this.g4) == 3 || i == 8) && (t7Var = this.k0) != null) {
                        t7Var.setVisibility(0);
                    }
                    t7 t7Var3 = this.p0;
                    if (t7Var3 != null && this.ja) {
                        t7Var3.setVisibility(8);
                    }
                    r6 r6Var2 = this.q0;
                    if (r6Var2 != null && this.ka) {
                        r6Var2.e(8);
                    }
                    t7 t7Var4 = this.l0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = this.m0;
                    if (t7Var5 != null) {
                        t7Var5.setVisibility(8);
                    }
                    this.r0 = true;
                    pd(0, 0, -1);
                    Qc(false);
                }
                ft1 ft1Var = this.D1;
                if (ft1Var != null && ft1Var.F > 0.5f) {
                    ft1Var.g(false);
                }
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!se2.V(this.e) || !se2.t0(this.e) || this.J3 == null)) {
                    this.G1 = (byte) 0;
                } else {
                    this.G1 = (byte) 2;
                }
                this.k5 = false;
                int i2 = this.d4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    mj5.a(i3).b(3).a();
                } else {
                    mj5 a = mj5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                os1 os1Var = this.F1;
                if (os1Var != null) {
                    os1Var.h.clear();
                }
                t7 t7Var6 = this.k0;
                if (t7Var6 != null) {
                    this.hd = true;
                    t7Var6.G(false);
                    this.hd = false;
                }
                t7 t7Var7 = this.k0;
                if (t7Var7 != null) {
                    t7Var7.setSearchFieldCaption(null);
                    this.k0.P(str, false);
                    this.k0.setSearchFieldHint(fg6.M0(2131745436, null));
                }
                getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, false, this.F3);
                id(0, true);
                this.s2.e(true, true);
                oc(true);
                qs1 qs1Var2 = this.E1;
                if (qs1Var2 != null) {
                    qs1Var2.b(!contains);
                    rd();
                }
                if ((contains || z) && this.J3 != null && (qs1Var = this.E1) != null) {
                    int currentPosition = qs1Var.a.getCurrentPosition();
                    byte b = this.G1;
                    if (currentPosition != b) {
                        this.E1.a.e(b, b);
                    }
                }
                mj5.a(this.currentAccount).c(this.J3);
                this.I1.f.O(true);
                View currentView = this.F1.getCurrentView();
                if (currentView instanceof ow1) {
                    ((ow1) currentView).a.td(this.J3);
                }
            }
        }
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        nn1 nn1Var = this.Pa;
        if (nn1Var != null) {
            ul.r(nn1Var);
        }
        ts1 ts1Var = this.a0;
        if (ts1Var != null && this.m1 != null && ts1Var.getAdjustPanLayoutHelper() != null && !this.a0.getAdjustPanLayoutHelper().f) {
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

    public final void sb(boolean r12, defpackage.no1 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.sb(boolean, no1):void");
    }

    public final void sc(boolean z) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= qh7.s1(this.currentAccount).n4.u2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!uic.h(this.currentAccount).p() && !qh7.s1(this.currentAccount).N3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = qh7.s1(i3).n4.A3.i;
                } else {
                    d = qh7.s1(i3).n4.B3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new vfc(ul.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    h41 b0 = h41.b0(this);
                    if (z) {
                        i = 2131743399;
                    } else {
                        i = 2131751306;
                    }
                    String M0 = fg6.M0(i, null);
                    if (z) {
                        i2 = 2131743398;
                    } else {
                        i2 = 2131751305;
                    }
                    z31 I = b0.I(2131624208, M0, ul.I2(ul.P2(fg6.M0(i2, null), -1, 2, new rm1(this, z, (byte) 1), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void sd() {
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
    public final void setInMenuMode(boolean z) {
        int i;
        super.setInMenuMode(z);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            s6 x = aVar.x();
            if (this.inMenuMode) {
                i = 8;
            } else {
                i = 0;
            }
            x.setVisibility(i);
        }
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        boolean z2;
        boolean z3;
        cs1 cs1Var;
        k97 k97Var;
        TLRPC.Message message;
        long j;
        je0 je0Var;
        float f;
        float f2;
        ts1 ts1Var;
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
        xr1 xr1Var = this.p1;
        float f4 = 0.0f;
        if (xr1Var != null) {
            xr1Var.setOccupyStatusBar(!z);
            xr1 xr1Var2 = this.p1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            xr1Var2.setLayoutParams(n0f.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        ts1 ts1Var2 = this.a0;
        if (ts1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            ts1Var2.setVisibility(i);
        }
        rmb rmbVar = this.s1;
        if (rmbVar != null) {
            if (this.r5 && !z && ((ts1Var = this.a0) == null || !ts1Var.o4)) {
                i2 = 0;
            }
            rmbVar.setVisibility(i2);
        }
        ls1 ls1Var = this.X1;
        if (ls1Var != null) {
            ViewPropertyAnimator animate = ls1Var.animate();
            if (!this.a0.o4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(n63.f).start();
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                je0Var = new je0(false);
            } else {
                je0Var = null;
            }
            aVar.setBackButtonDrawable(je0Var);
            t7 t7Var = this.j0;
            if (t7Var != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                t7Var.setAlpha(f);
            }
            r6 r6Var = this.g0;
            if (r6Var != null) {
                if (!z) {
                    f4 = 1.0f;
                }
                r6Var.i = f4;
                t7 t7Var2 = r6Var.m;
                if (t7Var2 != null) {
                    t7Var2.setAlpha(f4);
                }
            }
        }
        cs1 cs1Var2 = this.A0;
        if (cs1Var2 != null) {
            int childCount = cs1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                cs1Var = this.A0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = cs1Var.getChildAt(i3);
                boolean z5 = childAt instanceof qd2;
                if (z5) {
                    k97Var = ((qd2) childAt).getMessageObject();
                } else if (childAt instanceof km1) {
                    k97Var = ((km1) childAt).getMessageObject();
                } else {
                    k97Var = null;
                }
                if (k97Var != null && (message = k97Var.k) != null && message.media_unread && message.mentioned) {
                    if (!k97.R4(message) && !k97Var.h4()) {
                        int i4 = this.D6 - 1;
                        this.D6 = i4;
                        if (i4 <= 0) {
                            this.D6 = 0;
                            this.E6 = true;
                            nc(false);
                        } else {
                            this.y1.c(2, i4, true);
                        }
                        qh7 messagesController = getMessagesController();
                        int f1 = k97Var.f1();
                        if (se2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.v3(j, f1, this.l6);
                        k97Var.k.media_unread = false;
                    }
                    if (z5) {
                        qd2 qd2Var = (qd2) childAt;
                        qd2Var.setHighlighted(false);
                        qd2Var.o3();
                    }
                }
                i3++;
            }
            cs1Var.setItemAnimator(null);
        }
        Qc(false);
        ud();
        ns1 ns1Var = this.m2;
        if (ns1Var != null) {
            if (!z && !this.ob) {
                z3 = true;
            } else {
                z3 = false;
            }
            ns1Var.setEnabled(z3);
        }
        ns1 ns1Var2 = this.o2;
        if (ns1Var2 != null) {
            if (!z && !this.ob) {
                z2 = true;
            } else {
                z2 = false;
            }
            ns1Var2.setEnabled(z2);
        }
        st1 st1Var = this.M2;
        if (st1Var != null) {
            st1Var.setEnabled(!isInPreviewMode());
        }
        uu1 uu1Var = this.m1;
        if (uu1Var != null) {
            if (this.inBubbleMode || this.ob || this.inPreviewMode) {
                z4 = false;
            }
            uu1Var.setOccupyStatusBar(z4);
        }
    }

    @Override
    public final void t() {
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
            xr1 xr1Var = this.p1;
            if (xr1Var != null) {
                xr1Var.b();
            }
        }
    }

    public final void t5() {
        if (this.O3 != null) {
            return;
        }
        rt1 rt1Var = new rt1(this, getParentActivity(), this, this.Da);
        this.O3 = rt1Var;
        this.m1.addView(rt1Var, 17, n0f.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void t6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.t6(int, java.lang.Object[]):void");
    }

    public final float t7(z8c z8cVar) {
        float f;
        d9c d9cVar = this.g2;
        if (d9cVar != null) {
            float M = ul.M(7.0f);
            float h = d9cVar.h(z8cVar);
            if (z8cVar == z8c.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (ul.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void t8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            c7b.n1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.resourceProvider);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
        }
    }

    public final void t9(k97 k97Var, Long l, Runnable runnable) {
        x4b.v(this.currentAccount, false).k0(k97Var, l.longValue(), runnable, false);
    }

    public final boolean ta(String str, qd2 qd2Var, CharacterStyle characterStyle, int i, int i2) {
        gw1 gw1Var;
        yn1 yn1Var;
        boolean z;
        gw1 gw1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        TLRPC.TL_forumTopic f;
        if (this.e == null || str == null || this.g4 != 0) {
            return false;
        }
        if (qd2Var != null && (characterStyle != null || i2 != 1)) {
            gw1Var = this;
            yn1Var = new yn1(gw1Var, i, i2, characterStyle, qd2Var);
        } else {
            gw1Var = this;
            yn1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (se2.K(gw1Var.e, false) != null) {
                try {
                    if (Pd == null) {
                        Pd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        Qd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = Pd.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (se2.O(matcher.group(2), gw1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g = co8.g(parse);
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
                                if (se2.c0(gw1Var.e) && i3 != gw1Var.c()) {
                                    return false;
                                }
                                gw1Var.L7 = true;
                                if (gw1Var.g4 == 2) {
                                    gw1Var.p9.o(parseInt);
                                    gw1Var.finishFragment();
                                    return true;
                                }
                                int U = LaunchActivity.U(parse);
                                gw1Var.R7 = U;
                                if (U >= 0) {
                                    gw1Var.S7 = parseInt;
                                }
                                gw1Var.tb(parseInt, i, true, 0, false, 0, num, g, yn1Var);
                                return true;
                            }
                            gw1Var2 = gw1Var;
                        } catch (Exception e) {
                            e = e;
                            if4.g(e, true);
                            return z;
                        }
                    } else {
                        gw1Var2 = gw1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = Qd.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (se2.O(matcher2.group(2), gw1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        gw1Var2.z8 = queryParameter2;
                                        gw1Var2.a5(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            if4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (se2.O(lowerCase, gw1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (gw1Var2.g4 == 2) {
                            gw1Var2.p9.o(intValue3);
                            gw1Var2.finishFragment();
                            return true;
                        }
                        gw1Var2.tb(intValue3, i, true, 0, false, 0, null, null, yn1Var);
                        return true;
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
            } else {
                gw1 gw1Var3 = gw1Var;
                try {
                    Pattern pattern = Rd;
                    if (pattern == null) {
                        pattern = Pattern.compile("(https://)?t.me/c/([0-9]+)/([0-9]+)/?([0-9]+)?");
                        Rd = pattern;
                    }
                    Matcher matcher3 = pattern.matcher(str);
                    if (!matcher3.find(2) || !matcher3.find(3) || matcher3.group(4) != null) {
                        return false;
                    }
                    long parseLong = Long.parseLong(matcher3.group(2));
                    int parseInt2 = Integer.parseInt(matcher3.group(3));
                    if (parseLong != gw1Var3.e.id || parseInt2 == 0) {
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
                    byte[] g2 = co8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (se2.c0(gw1Var3.e) && (f = gw1Var3.getMessagesController().j4.f(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = gw1Var3.r4;
                        if (tL_forumTopic == null || tL_forumTopic.id != f.id) {
                            return false;
                        }
                        return true;
                    }
                    gw1Var3.L7 = true;
                    if (gw1Var3.g4 == 2) {
                        gw1Var3.p9.o(parseInt2);
                        gw1Var3.finishFragment();
                        return true;
                    }
                    gw1Var3.tb(parseInt2, i, true, 0, false, 0, num2, g2, yn1Var);
                    return true;
                } catch (Exception e4) {
                    if4.g(e4, true);
                    return false;
                }
            }
        } else {
            Uri parse4 = Uri.parse(str.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org"));
            int intValue9 = Utilities.z(parse4.getQueryParameter("post")).intValue();
            long longValue = Utilities.A(parse4.getQueryParameter("channel")).longValue();
            int intValue10 = Utilities.z(parse4.getQueryParameter("thread")).intValue();
            long j = gw1Var.e.id;
            if (longValue != j || intValue9 == 0) {
                return false;
            }
            if (intValue10 != 0) {
                pa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            gw1 gw1Var4 = gw1Var;
            gw1Var4.L7 = true;
            if (gw1Var4.g4 == 2) {
                gw1Var4.p9.o(intValue9);
                gw1Var4.finishFragment();
                return true;
            }
            gw1Var4.tb(intValue9, i, true, 0, false, 0, null, null, yn1Var);
            return true;
        }
    }

    public final void tb(int r28, int r29, boolean r30, int r31, boolean r32, int r33, java.lang.Integer r34, byte[] r35, java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.tb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void tc(boolean z) {
        if (this.R != null) {
            if (!ul.Q1() && !this.v4 && this.f == null) {
                Boolean bool = this.cc;
                if (bool == null) {
                    bool = Boolean.valueOf(wc6.e(360928));
                    this.cc = bool;
                }
                if (bool.booleanValue()) {
                    this.bc = z;
                    return;
                }
            }
            int i = 0;
            if (this.g6 && fma.c()) {
                if (z == this.bc) {
                    return;
                }
                this.bc = z;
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
                this.R.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new gr1(this, (byte) 3)).start();
                return;
            }
            this.bc = z;
            FrameLayout frameLayout2 = this.R;
            if (!z) {
                i = 4;
            }
            frameLayout2.setVisibility(i);
        }
    }

    public final void td(String str) {
        if (this.g4 == 7 && !TextUtils.equals(this.J3, str)) {
            d6();
            oc(true);
            this.J3 = str;
            this.I3 = str;
            d5(false);
            J5(true);
            this.f7 = 0L;
            this.C7 = false;
            mj5.a(this.currentAccount).b(this.d4).a();
            this.b4.f();
            this.a4.requestLayout();
            if (this.a4.getLayoutManager() != null) {
                this.a4.getLayoutManager().m0(0);
            }
            rd();
            this.s2.e(true, true);
            N6();
        }
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        return false;
    }

    public final void u5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Fc > 1000) {
            z = true;
        }
        nn1 nn1Var = this.Gc;
        ul.r(nn1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        ul.f3(nn1Var, j);
    }

    public final void u6(java.lang.Object... r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.u6(java.lang.Object[]):void");
    }

    public final f97 u7(k97 k97Var) {
        if (k97Var.d1() != 0) {
            f97 f97Var = (f97) this.P6.f(k97Var.d1());
            if (f97Var == null || (f97Var.d.size() > 1 && f97Var.d(k97Var) != null)) {
                return f97Var;
            }
            return null;
        }
        return null;
    }

    public final void u8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, TL_iv.RichMessage richMessage, boolean z, np1 np1Var) {
        String str4;
        abc abcVar;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            no1 no1Var = new no1(this, (byte) 17);
            String[] strArr = jbc.N1;
            if (parentActivity == null) {
                abcVar = null;
            } else {
                abc abcVar2 = new abc(parentActivity, str, str4, inputPeer, i2, richMessage, no1Var);
                abcVar2.J0(z);
                abcVar2.I1 = this;
                abcVar2.J1 = np1Var;
                if (getParentActivity() != null) {
                    showDialog(abcVar2);
                }
                abcVar = abcVar2;
            }
            abcVar.n0 = false;
            M5(false);
            SharedPreferences sharedPreferences = qh7.s1(this.currentAccount).Z3;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = qh7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                Bd(true);
            }
        }
    }

    public final void u9(TLRPC.TL_error tL_error, TLRPC.TL_messages_editMessage tL_messages_editMessage) {
        xj.c0(this.currentAccount, tL_error, this, tL_messages_editMessage, new Object[0]);
    }

    public final void ua(k97 k97Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = k97Var.k.peer_id;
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
        bundle.putInt("message_id", k97Var.M1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new gw1(bundle));
        }
    }

    public final void ub(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.ub(java.lang.CharSequence, boolean):void");
    }

    public final void uc() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = fg6.M0(2131752631, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131752632, null);
        alertDialog$Builder.j(fg6.M0(2131745996, null), new nm1(this, (byte) 4));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        showDialog(wdVar);
    }

    public final void ud() {
        ts1 ts1Var;
        if (this.T != null) {
            this.H0.setBackground(null);
            this.H0.setOnClickListener(null);
            boolean z = true;
            if (this.g4 == 3 && e7() == 2666000) {
                this.H0.setText(fg6.M0(2131753867, null));
                this.T.setVisibility(0);
                this.X1.setVisibility(8);
                this.X1.setTag(null);
                cd();
                rmb rmbVar = this.s1;
                if (rmbVar != null) {
                    rmbVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !se2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!se2.p(chat2) && !se2.u(chat2) && !se2.s(chat2) && !se2.v(chat2) && !se2.l(chat2) && !se2.o(chat2) && !se2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!se2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (se2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231132).mutate();
                                    int i = svb.Di;
                                    mutate.setTint(getThemedColor(i));
                                    this.Q0 = mutate;
                                    this.N0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, ul.M(14.0f), ul.M(14.0f));
                                    uo2 uo2Var = new uo2(null, mutate, ul.M(-6.0f), ul.M(-6.0f));
                                    int M = ul.M(14.0f);
                                    int M2 = ul.M(14.0f);
                                    uo2Var.e = M;
                                    uo2Var.f = M2;
                                    int M3 = ul.M(14.0f);
                                    int M4 = ul.M(14.0f);
                                    uo2Var.h = M3;
                                    uo2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(fg6.M0(2131753567, null)));
                                    spannableStringBuilder.setSpan(new lr4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(uo2Var, 1), 0, 1, 33);
                                    TextView textView = this.H0;
                                    int i2 = svb.i6;
                                    qwb.R(textView, svb.g0(0, svb.x0(null, i2, false)), null, qwb.M(i2), null);
                                    this.H0.setText(spannableStringBuilder);
                                    this.H0.setOnClickListener(new tm1(this, (byte) 1));
                                } else {
                                    this.H0.setText(fg6.M0(2131749298, null));
                                }
                            } else {
                                boolean D1 = ul.D1(chat4.banned_rights);
                                TextView textView2 = this.H0;
                                if (D1) {
                                    textView2.setText(fg6.M0(2131745270, null));
                                } else {
                                    textView2.setText(fg6.a0("SendMessageRestricted", null, 2131745271, fg6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.T.setVisibility(0);
                            this.X1.setVisibility(8);
                            this.X1.setTag(null);
                            cd();
                            rmb rmbVar2 = this.s1;
                            if (rmbVar2 != null) {
                                rmbVar2.f();
                            }
                        }
                    }
                }
                U5(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.n1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.H0.setText(fg6.M0(2131751087, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        to9.r("AwaitingEncryption", null, 2131753742, new Object[]{f10.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.H0);
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.H0.setText(fg6.M0(2131751086, null));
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
                    if (this.s1 != null && (ts1Var = this.a0) != null && ts1Var.K0()) {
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
                    ul.v1(getParentActivity().getCurrentFocus());
                }
            }
        }
    }

    public final void v5() {
        int t7 = (int) (t7(z8c.c) + this.U.getInputBubbleHeight() + this.w.d() + ul.M(9.0f) + ul.M(7.0f));
        this.Z.setFadeZoneBottom(t7);
        int b = t1f.b(ul.M(36.0f) + (this.m1.getMeasuredHeight() - t7), 0, this.m1.getMeasuredHeight());
        int measuredWidth = this.m1.getMeasuredWidth();
        Rect rect = Ud;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.Za, this.A0.getMeasuredWidth(), ul.M(36.0f) + ((this.A0.getMeasuredHeight() - this.ab) - t7));
    }

    public final void v6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        gw1 gw1Var;
        int i2;
        gw1 gw1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && gw1Var2.r5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    uea ueaVar = (uea) arrayList3.get(i3);
                    if (ueaVar.m == null && ueaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((uea) arrayList3.get(0)).d)) {
                    tea b = tea.b(((uea) arrayList3.get(0)).d, gw1Var2.l6, gw1Var2.F5, gw1Var2.m4, null, false, ((uea) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = gw1Var2.X6();
                    vea.B(gw1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                uea ueaVar2 = (uea) arrayList3.get(i4);
                if (ueaVar2.m != null && ueaVar2.k == null) {
                    k5 accountInstance = gw1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = ueaVar2.m;
                    HashMap hashMap = ueaVar2.n;
                    int i5 = i4;
                    vea.R(i, gw1Var2.l6, 0L, gw1Var2.j7(), accountInstance, gw1Var2.D5, gw1Var2.F5, gw1Var2.m4, gw1Var2.X6(), hashMap, botInlineResult, null, gw1Var2, z);
                    arrayList2 = arrayList;
                    gw1Var = gw1Var2;
                    arrayList2.remove(i5);
                    i2 = i5 - 1;
                } else {
                    arrayList2 = arrayList3;
                    gw1Var = gw1Var2;
                    i2 = i4;
                }
                i4 = i2 + 1;
                gw1Var2 = gw1Var;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList4 = arrayList3;
            gw1 gw1Var3 = gw1Var2;
            if (!arrayList4.isEmpty()) {
                gw1Var3.F6(((uea) arrayList4.get(0)).d, ((uea) arrayList4.get(0)).i);
                vea.W(gw1Var3.getAccountInstance(), arrayList4, gw1Var3.l6, gw1Var3.F5, gw1Var3.m4, null, gw1Var3.D5, false, true, gw1Var3.H5, null, z, i, 0, ((uea) arrayList4.get(0)).t, null, gw1Var3.X6(), 0L, false, 0L, gw1Var3.j7(), gw1Var3.y5, null, false);
                E4();
                if (i != 0) {
                    int i6 = this.h4;
                    if (i6 == -1) {
                        this.h4 = 0;
                        i6 = 0;
                    }
                    this.h4 = arrayList.size() + i6;
                    od(true);
                }
            }
        }
    }

    public final float v7(qd2 qd2Var, float f) {
        int[] iArr = this.ec;
        qd2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void v8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, np1 np1Var) {
        String str4;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            jbc.L0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, str, str4, charSequence, z, np1Var, new no1(this, (byte) 16)).n0 = false;
            M5(false);
            SharedPreferences sharedPreferences = qh7.s1(this.currentAccount).Z3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = qh7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Bd(true);
            }
        }
    }

    public final void v9(TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages) {
        long j;
        yt7 f = yt7.f(this.currentAccount);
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
        f.k(yt7.v, arrayList, valueOf, bool, bool);
    }

    public final void va(k97 k97Var) {
        if (ijc.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = k97Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                k(messageFwdHeader.saved_from_msg_id, k97Var.f1(), true, 0, true, 0);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = k97Var.k.fwd_from.saved_from_peer;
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
        bundle.putInt("message_id", k97Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new gw1(bundle));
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
                String M0 = fg6.M0(2131745439, null);
                SpannableString spannableString = new SpannableString(xg4.y(M0, " ", str));
                spannableString.setSpan(new lr4(svb.B8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.k0.setSearchFieldCaption(spannableString);
                this.X1.getAdapter().U(null, 0, null, false, true);
                this.k0.setSearchFieldHint(null);
                this.k0.o();
                yw6 mediaDataController = getMediaDataController();
                this.I3 = "";
                mediaDataController.a2("", this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
            }
        }
    }

    public final void vc() {
        String str;
        if (this.Ec != null) {
            return;
        }
        if (this.F5 != null) {
            str = getMessagesController().c1(this.F5.S1());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = fg6.M0(2131743408, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = ul.U2(fg6.a0(null, null, 2131743409, str));
        alertDialog$Builder.j(fg6.M0(2131751293, null), new nm1(this, (byte) 14));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new nm1(this, (byte) 15));
        wdVar.setOnDismissListener(new qm1(this, (byte) 7));
        this.Ec = alertDialog$Builder.o();
    }

    public final void vd() {
        boolean z;
        int i;
        int i2;
        c97 c97Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.o6;
        if (i3 == 0) {
            ArrayList<k97> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    k97 k97Var = (k97) sparseArrayArr[i4].valueAt(i5);
                    if (k97Var.A2()) {
                        f97 u7 = u7(k97Var);
                        if (u7 != null) {
                            c97Var = u7.d(k97Var);
                        } else {
                            c97Var = null;
                        }
                        if (c97Var != null) {
                            if (!c97Var.h) {
                            }
                        }
                    }
                    arrayList.add(k97Var);
                }
            }
            mt1 mt1Var = this.Vb;
            if (mt1Var != null) {
                mt1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.Vb.getSelectedReactions().isEmpty();
                z = !isEmpty;
                mt1 mt1Var2 = this.Vb;
                if (isEmpty) {
                    i2 = 2131745545;
                } else {
                    i2 = 2131745544;
                }
                mt1Var2.setHint(fg6.M0(i2, null));
                ul.f3(new rz(this, (byte) 4), 120L);
            } else {
                z = !ib9.f(arrayList).isEmpty();
            }
            t7 j = this.actionBar.u(null).j(28);
            if (j != null) {
                if (z) {
                    i = 2131231905;
                } else {
                    i = 2131231907;
                }
                g99 g99Var = j.y;
                if (g99Var != null && j.E != i) {
                    j.E = i;
                    ul.N3(g99Var, i);
                }
            }
        }
        if (this.xa != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                arrayList2.add((k97) sparseArray.valueAt(i6));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i7 = 0; i7 < sparseArray2.size(); i7++) {
                arrayList2.add((k97) sparseArray2.valueAt(i7));
            }
            this.xa.setSelectedMessages(arrayList2);
        }
    }

    public final void w5() {
        int i;
        if (this.p1 != null) {
            float actionModeFactor = (1.0f - this.Ed.e) * (1.0f - this.actionBar.getActionModeFactor());
            float T1 = ul.T1(0.95f, 1.0f, actionModeFactor);
            this.p1.setScaleX(T1);
            this.p1.setScaleY(T1);
            this.p1.setAlpha(actionModeFactor);
            xr1 xr1Var = this.p1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            xr1Var.setVisibility(i);
        }
    }

    public final void w6(View view) {
        x6(view, false);
    }

    public final float w7(qd2 qd2Var, float f) {
        int[] iArr = this.ec;
        qd2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void w8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, np1 np1Var) {
        String str3;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            jbc.L0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, strArr[0], str3, charSequence, z, np1Var, new no1(this, (byte) 19)).n0 = false;
            M5(false);
            SharedPreferences sharedPreferences = qh7.s1(this.currentAccount).Z3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = qh7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Bd(true);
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
                    tL_messages_sendScheduledMessages.id.add(Integer.valueOf(((k97) this.w5.d.get(i)).f1()));
                }
            } else {
                tL_messages_sendScheduledMessages.id.add(Integer.valueOf(this.v5.f1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_sendScheduledMessages, new dm(this, tL_messages_sendScheduledMessages, (byte) 15));
        }
    }

    public final boolean wa(qd2 qd2Var, k97 k97Var) {
        qd2 qd2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean l1;
        ym m;
        Bitmap m2;
        if (qd2Var == null) {
            int childCount = this.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof qd2) {
                    qd2Var2 = (qd2) childAt;
                    if (qd2Var2.getMessageObject().T(k97Var)) {
                        break;
                    }
                }
            }
        }
        qd2Var2 = qd2Var;
        if (k97.L4(k97Var.k)) {
            Eb(k97Var, true);
        }
        if (k97.L4(k97Var.k) && !k97Var.E2(true) && fma.w0 && k97Var.B() && !ai3.B(k97.B0(k97Var.k)) && !k97Var.z0 && !k97Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            df4 fileLoader = getFileLoader();
            TLRPC.Document F0 = k97Var.F0();
            fileLoader.getClass();
            df4.K.b(new ix2(fileLoader, F0, k97Var, (byte) 26));
        }
        PhotoViewer.r0().T1(null, this, this.Da);
        k97 k97Var2 = MediaController.z().v0;
        if (qd2Var2 != null && k97Var2 != null && k97.L4(k97Var2.k)) {
            getFileLoader().e0(k97Var2.F0(), false);
            if (k97Var2.T(k97Var) && (m = qd2Var2.getPhotoImage().m()) != null && this.N8 != null && this.K8.getTag() != null && (m2 = m.m()) != null) {
                try {
                    Bitmap bitmap = this.N8.getBitmap(m2.getWidth(), m2.getHeight());
                    new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    if4.g(th, true);
                }
            }
            MediaController.z().m(true, true, false, k97Var2.T(k97Var));
        }
        if (this.g4 == 1 && (k97.L4(k97Var.k) || k97Var.D == 1)) {
            PhotoViewer.r0().k4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.M6.size();
            for (int i2 = 0; i2 < size; i2++) {
                k97 k97Var3 = (k97) this.M6.get(i2);
                if (k97.L4(k97Var3.k) || k97Var3.D == 1) {
                    arrayList.add(0, k97Var3);
                }
            }
            l1 = PhotoViewer.r0().n1(arrayList, arrayList.indexOf(k97Var), this.l6, 0L, c(), this.fb);
        } else {
            PhotoViewer r0 = PhotoViewer.r0();
            if (k97Var.D != 0) {
                j = this.l6;
                j2 = this.d7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            l1 = r0.l1(k97Var, this, j, j2, j3, this.fb);
            if (!l1 && z) {
                getFileLoader().g(k97Var.F0());
            }
        }
        G7(false);
        MediaController.z().w0 = null;
        return l1;
    }

    public final void wb(View view, k97 k97Var, ib9 ib9Var, View view2, float f, float f2, wb9 wb9Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        wb9 wb9Var2;
        String str;
        TLRPC.Document e;
        k97 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        mg0 mg0Var;
        a3b a3bVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!W7() && k97Var != null) {
            if (getMessagesController().x2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (wb9Var != null && wb9Var.a) {
                M5(true);
                if (view == null) {
                    mg0Var = L6(k97Var.f1(), true);
                } else {
                    mg0Var = view;
                }
                String str2 = "";
                if (z2) {
                    if (mg0Var != null) {
                        try {
                            mg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    TLRPC.Message message2 = k97Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -q4b.b(k97Var).a;
                    TLRPC.ChatFull N0 = getMessagesController().N0(j);
                    if (N0 != null && !N0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
                        h41 b0 = h41.b0(this);
                        if (M0 != null) {
                            str2 = M0.title;
                        }
                        b0.Q(2131624224, 36, ul.U2(fg6.a0(null, null, 2131744631, str2))).k(true);
                        return;
                    }
                    v4b v4bVar = x4b.v(this.currentAccount, false).B;
                    if (v4bVar != null) {
                        v4bVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.l6;
                    if (N0 != null && !N0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    t7b t7bVar = new t7b(parentActivity, i3, j2, this, k97Var, arrayList, z6, false, 0L, this.Da);
                    k97Var.f1();
                    t7bVar.L1 = this;
                    t7bVar.M1 = mg0Var;
                    t7bVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -q4b.b(k97Var).a;
                TLRPC.ChatFull N02 = getMessagesController().N0(j3);
                if (N02 != null && !N02.paid_reactions_available) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j3));
                    h41 b02 = h41.b0(this);
                    if (M02 != null) {
                        str2 = M02.title;
                    }
                    b02.Q(2131624224, 36, ul.U2(fg6.a0(null, null, 2131744631, str2))).k(true);
                    return;
                }
                v4b c0 = x4b.v(this.currentAccount, false).c0(k97Var, this, 1L, true, true, null);
                if (c0 != null && (mg0Var instanceof mg0)) {
                    if (this.ud == null) {
                        this.ud = new a3b(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        a3bVar = null;
                    } else {
                        ViewParent parent = this.ud.getParent();
                        a3b a3bVar2 = this.ud;
                        if (parent != layoutContainer) {
                            ul.D2(a3bVar2);
                            layoutContainer.addView(this.ud, n0f.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(a3bVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.ud.bringToFront();
                        }
                        a3bVar = this.ud;
                    }
                    a3bVar.setMessageCell((mg0) mg0Var);
                    c0.o = a3bVar;
                    a3bVar.J = false;
                    a3bVar.b(1.0f, null);
                    mg0Var.getLocationInWindow(new int[2]);
                    a3bVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (mg0Var instanceof qd2) {
                        i = ((qd2) mg0Var).V;
                    } else {
                        i = 0;
                    }
                    a3bVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = k97Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new tr8((e) this, 24, true).show();
            } else {
                if (k97Var.x2() && wb9Var != null) {
                    for (int i4 = 0; i4 < k97Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = k97Var.k.reactions.results.get(i4);
                        if (wb9Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !se2.V(chat) && !se2.w(26, this.e)) {
                    gu2.u(null, 2131745264, h41.b0(this), 2131624007, 36);
                    return;
                }
                sb9.b(false);
                int size = k97Var.y0().size();
                boolean I5 = k97Var.I5(wb9Var, z2);
                int f1 = k97Var.f1();
                long d1 = k97Var.d1();
                qm6 qm6Var = this.P6;
                if (qm6Var.f(d1) != null && (b = ((f97) qm6Var.f(k97Var.d1())).b(9)) != null) {
                    f1 = b.f1();
                }
                int i5 = f1;
                if (I5) {
                    mg0 L6 = L6(i5, true);
                    if (!fma.r1 && L6 != null && wb9Var != null && !getUserConfig().p() && size == 1) {
                        fma.B(true);
                        long j4 = wb9Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(i7).r.get(wb9Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = jm.e(i7, j4);
                        }
                        if (e != null) {
                            z31 q = h41.b0(this).q(e, fg6.M0(2131752176, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (ib9Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        sb9.d(this, ib9Var, L6, view2, f, f2, wb9Var, i8, i2);
                    }
                }
                if (I5 && wb9Var != null && (str = wb9Var.f) != null) {
                    ul.i2(fg6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(k97Var.y0());
                vea sendMessagesHelper = getSendMessagesHelper();
                if (I5) {
                    wb9Var2 = wb9Var;
                } else {
                    wb9Var2 = null;
                }
                fr1 fr1Var = new fr1(this, z4, z, i5, I5, ib9Var, f, f2, wb9Var, k97Var);
                this.gd = fr1Var;
                sendMessagesHelper.r0(k97Var, arrayList2, wb9Var2, z2, z3, this, fr1Var);
                if (z || z4) {
                    ad(k97Var, true);
                    this.gd.run();
                }
                if (!z4) {
                    ul.f3(this.gd, 50L);
                }
            }
        }
    }

    public final void wc(View view, CharSequence charSequence, boolean z) {
        uk5 uk5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((uk5Var = this.B2) != null && uk5Var.W)) {
                this.B2.u(ul.U2(fg6.a0("SlowModeHint", null, 2131744984, charSequence)));
                if (z) {
                    this.B2.y(view, true);
                }
            }
        }
    }

    public final void wd() {
        b12 b12Var;
        r6 r6Var;
        ts1 ts1Var = this.a0;
        if (ts1Var != null) {
            if (this.g4 != 1 && !this.v4 && !f8()) {
                b12Var = null;
            } else {
                b12Var = this.y1;
            }
            ts1Var.setSideButtonsForAttach(b12Var);
            boolean f8 = f8();
            if (this.Sb != f8) {
                this.Sb = f8;
                t7 t7Var = this.j0;
                if ((t7Var != null && t7Var.getVisibility() == 0) || ((r6Var = this.g0) != null && r6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.o0 && !aVar.C()) {
                        if (this.a0.K0() && TextUtils.isEmpty(this.a0.getSlowModeTimer()) && !f8()) {
                            r6 r6Var2 = this.g0;
                            if (r6Var2 != null) {
                                r6Var2.e(0);
                            }
                            t7 t7Var2 = this.j0;
                            if (t7Var2 != null) {
                                t7Var2.setVisibility(8);
                            }
                            ts2 ts2Var = this.f0;
                            if (ts2Var != null) {
                                ts2Var.b(true);
                            }
                        } else {
                            r6 r6Var3 = this.g0;
                            if (r6Var3 != null) {
                                r6Var3.e(8);
                            }
                            t7 t7Var3 = this.j0;
                            if (t7Var3 != null) {
                                t7Var3.setVisibility(0);
                            }
                            ts2 ts2Var2 = this.f0;
                            if (ts2Var2 != null) {
                                ts2Var2.b(false);
                            }
                        }
                        xr1 xr1Var = this.p1;
                        if (xr1Var != null) {
                            xr1Var.l0 = false;
                        }
                    }
                }
            }
        }
    }

    public final uk5 x4(float f, int i, int i2, boolean z) {
        long j;
        uk5 uk5Var = new uk5(getParentActivity(), i);
        uk5Var.q(true);
        uk5Var.h = ul.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        uk5Var.d = j;
        uk5Var.U = true;
        uk5Var.e = true;
        uk5Var.j(z);
        uk5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        uk5Var.v0 = ul.M(4.0f);
        uk5Var.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        uk5Var.l(this.L);
        FrameLayout.LayoutParams e = n0f.e(-1, 150, 55);
        uu1 uu1Var = this.m1;
        if (i2 >= 0) {
            uu1Var.addView(uk5Var, i2, e);
            return uk5Var;
        }
        uu1Var.addView(uk5Var, e);
        return uk5Var;
    }

    public final void x5() {
        boolean z;
        os1 os1Var;
        if (this.Ca != null) {
            return;
        }
        int i = 0;
        if (this.Dd.e >= 1.0f && ((os1Var = this.F1) == null || os1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        hua huaVar = this.m1.M;
        if (!z) {
            i = 4;
        }
        huaVar.setVisibility(i);
    }

    public final void x6(View view, boolean z) {
        boolean z2;
        Ob(view);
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
            mj5 a = mj5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.K3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            lj5 b = a.b(this.d4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                yt7.f(a.a).k(yt7.K0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((k97) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        yw6 mediaDataController = getMediaDataController();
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
        oc(false);
    }

    public final void x8() {
        TLRPC.UserFull userFull;
        boolean z;
        if (getParentActivity() != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                if (se2.j(chat) && !this.e.monoforum) {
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
                String M0 = fg6.M0(2131743439, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131743440, null);
                alertDialog$Builder.j(fg6.M0(2131743441, null), new nm1(this, (byte) 23));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                showDialog(wdVar);
            } else if (!this.V4.isEmpty()) {
                qh7.s1(this.currentAccount).Z3.edit().putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
                id(0, true);
            }
        }
    }

    public final void x9(f97 f97Var, k97 k97Var, int i, int i2) {
        if (f97Var != null) {
            ArrayList arrayList = f97Var.d;
            if (!arrayList.isEmpty()) {
                vea.B(this.currentAccount).t((k97) arrayList.get(0), this, i, i2);
                return;
            }
        }
        vea.B(this.currentAccount).t(k97Var, this, i, i2);
    }

    public final void xa(boolean z) {
        fp5 fp5Var;
        int i;
        if (getParentActivity() != null && (fp5Var = this.parentLayout) != null && fp5Var.getLastFragment() == this && !this.V4.isEmpty()) {
            Bundle bundle = new Bundle();
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                bundle.putLong("chat_id", chat.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            gw1 gw1Var = new gw1(bundle);
            gw1Var.V4 = new ArrayList(this.V4);
            gw1Var.X4 = new HashMap(this.X4);
            int size = this.V4.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.V4.get(i2);
                k97 k97Var = (k97) this.X4.get(num);
                k97 k97Var2 = (k97) this.G6[0].get(num.intValue());
                if (k97Var == null) {
                    k97Var = k97Var2;
                } else if (k97Var2 != null) {
                    k97Var.z0 = k97Var2.z0;
                    k97Var.y0 = k97Var2.y0;
                }
                if (k97Var != null) {
                    gw1Var.X4.put(num, k97Var);
                    gw1Var.jd();
                }
            }
            gw1Var.d5 = this.d5;
            if (this.x4) {
                i = this.V4.size();
            } else {
                i = this.e5;
            }
            gw1Var.e5 = i;
            gw1Var.g5 = this.g5;
            gw1Var.t8 = this.t8;
            gw1Var.s8 = this.s8;
            gw1Var.p9 = new wt1(this, gw1Var);
            if (z) {
                presentFragmentAsPreview(gw1Var);
                p5();
                return;
            }
            presentFragment(gw1Var, false);
        }
    }

    public final void xb() {
        f27[] f27VarArr;
        jw1 jw1Var;
        iw1 iw1Var;
        hua huaVar;
        rw1[] rw1VarArr;
        ew1 ew1Var = this.Da;
        if (ew1Var != null) {
            ew1Var.t();
        }
        rr1 rr1Var = this.y;
        if (rr1Var != null) {
            rr1Var.d();
        }
        rr1 rr1Var2 = this.x;
        if (rr1Var2 != null) {
            rr1Var2.d();
        }
        rr1 rr1Var3 = this.E;
        if (rr1Var3 != null) {
            rr1Var3.d();
        }
        ts1 ts1Var = this.a0;
        if (ts1Var != null) {
            ts1Var.updateColors();
        }
        j51 j51Var = this.Y1;
        if (j51Var != null) {
            j51Var.O();
        }
        cs1 cs1Var = this.A0;
        if (cs1Var != null) {
            int childCount = cs1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof qd2) {
                    ((qd2) childAt).A0(0);
                } else if (childAt instanceof km1) {
                    ((km1) childAt).setInvalidateColors(true);
                }
            }
        }
        o8 o8Var = this.i9;
        if (o8Var != null && o8Var.getContentView() != null) {
            View contentView = this.i9.getContentView();
            int themedColor = getThemedColor(svb.G8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        bl8 bl8Var = this.O2;
        if (bl8Var != null) {
            bl8Var.d();
        }
        us1 us1Var = this.b0;
        if (us1Var != null && us1Var.getEditView() != null) {
            for (rw1 rw1Var : this.b0.getEditView().a) {
                if (rw1Var != null) {
                    rw1Var.d();
                }
            }
        }
        t7 t7Var = this.j0;
        if (t7Var != null) {
            t7Var.V();
        }
        ns1 ns1Var = this.m2;
        if (ns1Var != null) {
            ns1Var.updateColors();
        }
        xr1 xr1Var = this.p1;
        if (xr1Var != null) {
            xr1Var.updateColors();
        }
        uu1 uu1Var = this.m1;
        if (uu1Var != null && (huaVar = uu1Var.M) != null) {
            huaVar.invalidate();
        }
        c12 c12Var = this.b1;
        if (c12Var != null) {
            lm0 lm0Var = c12Var.s;
            if (lm0Var != null) {
                lm0Var.updateColors();
            }
            svb.x0(null, svb.d6, false);
            c12Var.invalidate();
        }
        rmb rmbVar = this.s1;
        if (rmbVar != null) {
            rmbVar.updateColors();
        }
        xr1 xr1Var2 = this.p1;
        if (xr1Var2 != null && xr1Var2.getTimeItem() != null) {
            this.p1.getTimeItem().invalidate();
        }
        tb2 tb2Var = this.U;
        if (tb2Var != null) {
            tb2Var.updateColors();
        }
        b12 b12Var = this.y1;
        if (b12Var != null) {
            for (f27 f27Var : b12Var.e) {
                if (f27Var != null && (iw1Var = (jw1Var = (jw1) f27Var.b).b) != null) {
                    iw1Var.updateColors();
                    jw1Var.invalidate();
                }
            }
        }
        xs1 xs1Var = this.d1;
        if (xs1Var != null) {
            xs1Var.updateColors();
        }
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((lm0) it.next()).updateColors();
        }
        this.m1.invalidate();
        Iterator it2 = this.F.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void xc(wb7 wb7Var) {
        if (this.H5 == null) {
            return;
        }
        new vb7(getParentActivity(), this.currentAccount, this.l6, wb7Var, this, getResourceProvider(), 0, new om1(this, (byte) 8)).show();
    }

    public final void xd(boolean z, boolean z2) {
        boolean z3;
        k97 k97Var;
        ywc ywcVar;
        if (this.fragmentView != null && !this.I5) {
            int childCount = this.A0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof km1) {
                        km1 km1Var = (km1) childAt;
                        k97 messageObject = km1Var.getMessageObject();
                        if (this.e8 != Integer.MAX_VALUE && messageObject != null && messageObject.f1() == this.e8 && km1Var.U()) {
                            axc axcVar = km1Var.I0;
                            if (!axcVar.h0 && (axcVar.e0 == 0 || (ywcVar = axcVar.d0) == null || ywcVar.c())) {
                                axcVar.e();
                                ywc ywcVar2 = axcVar.d0;
                                ywcVar2.v = 600L;
                                ywcVar2.b = -1L;
                                ywcVar2.c = -1L;
                                axcVar.e0 = SystemClock.elapsedRealtime();
                                axcVar.f0 = false;
                                axcVar.a.invalidate();
                            }
                        }
                    }
                    if (childAt instanceof qd2) {
                        qd2 qd2Var = (qd2) childAt;
                        k97 messageObject2 = qd2Var.getMessageObject();
                        if (this.K8 != null && ((messageObject2.h4() || k97.L4(messageObject2.k)) && !messageObject2.T4() && MediaController.z().H(messageObject2))) {
                            ImageReceiver photoImage = qd2Var.getPhotoImage();
                            this.K8.setTranslationX(qd2Var.getX() + photoImage.L0);
                            this.K8.setTranslationY((this.A0.getY() + ((qd2Var.getY() + qd2Var.getPaddingTop()) + photoImage.M0)) - this.K8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.K8.getLayoutParams();
                            boolean h4 = messageObject2.h4();
                            ws1 ws1Var = this.K8;
                            if (h4) {
                                ws1Var.setTag(2131296593, null);
                                if (layoutParams.width != ul.d3(e8(), T7()) || layoutParams.height != ul.d3(e8(), T7())) {
                                    int d3 = ul.d3(e8(), T7());
                                    layoutParams.height = d3;
                                    layoutParams.width = d3;
                                    this.M8.setResizeMode(0);
                                    this.K8.setLayoutParams(layoutParams);
                                }
                                float d32 = (ul.d3(e8(), T7()) + (ul.x << 1)) / ul.d3(e8(), T7());
                                float d33 = qd2Var.getPhotoImage().N0 / ul.d3(e8(), T7());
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
                                ws1Var.setTag(2131296593, photoImage);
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
            if (z && this.K8 != null && (k97Var = MediaController.z().v0) != null && k97Var.T == 0) {
                if (!z3) {
                    if (this.B3 && k97.L4(k97Var.k)) {
                        MediaController.z().m(true, true, false, false);
                        return;
                    }
                    this.K8.setTranslationY((-ul.d3(e8(), T7())) - 100);
                    this.fragmentView.invalidate();
                    if (k97Var.h4() || k97.L4(k97Var.k)) {
                        if (!this.B3 && MediaController.z().I0 == null) {
                            if (z2) {
                                k(k97Var.f1(), 0, false, 0, true, 0);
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
                if (!k97Var.h4() && !this.O8) {
                    this.A0.invalidate();
                }
            }
        }
    }

    public final void y4(k97 k97Var, Integer num) {
        k97 k97Var2 = k97Var.C;
        if (k97Var2 != null) {
            int f1 = k97Var2.f1();
            SparseArray sparseArray = this.I6;
            ArrayList arrayList = (ArrayList) sparseArray.get(f1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(f1, arrayList);
            }
            int f12 = k97Var.f1();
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
        xy1 xy1Var;
        float inputBubbleHeight = this.U.getInputBubbleHeight() + ul.M(15.0f) + t7(z8c.c) + this.w.d();
        ts1 ts1Var = this.a0;
        if (ts1Var != null && (xy1Var = ts1Var.n0) != null) {
            xy1Var.setTranslationY(-inputBubbleHeight);
        }
        ls1 ls1Var = this.X1;
        if (ls1Var != null) {
            if (ls1Var.g()) {
                f = ul.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            ls1Var.setTranslationY(f);
        }
    }

    public final void y6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        b12 b12Var;
        qd2 qd2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.b9;
        if (view instanceof qd2) {
            qd2 qd2Var2 = (qd2) view;
            qd2Var2.setInvalidatesParent(z3);
            if (z3) {
                ib(qd2Var2);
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
            ValueAnimator valueAnimator = this.fd;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a9 = true;
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
            if (z) {
                o1a.d(new xm1(this, (byte) 1));
            }
        } else {
            float f3 = this.Z8;
            this.d9 = f3 / max;
            this.a9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new xn1(this, max, (byte) 0));
        if ((!z3 || z2) && (b12Var = this.y1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(b12Var, property, f2));
        }
        this.h9.playTogether(arrayList);
        this.h9.setInterpolator(n63.h);
        this.h9.setDuration(320L);
        View view2 = this.b9;
        if (view2 instanceof qd2) {
            qd2Var = (qd2) view2;
        } else {
            qd2Var = null;
        }
        this.h9.addListener(new ix(this, z3, qd2Var, (byte) 1));
        if (this.b9 != null && this.c9 <= 0.0f) {
            Ob(null);
        }
        this.h9.start();
    }

    public final void y7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.y7():void");
    }

    public final void y8() {
        if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 5) {
            if (!this.Zc) {
                this.Zc = true;
                qh7 messagesController = getMessagesController();
                long j = this.l6;
                xm1 xm1Var = new xm1(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_messages_reportNotSpam tL_messages_reportNotSpam = new TLRPC.TL_messages_reportNotSpam();
                TLRPC.InputPeer j1 = messagesController.j1(j);
                tL_messages_reportNotSpam.peer = j1;
                if (j1 instanceof TLRPC.TL_inputPeerEmpty) {
                    xm1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tL_messages_reportNotSpam, new jd7(messagesController, j, xm1Var, (byte) 9));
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
            SharedPreferences.Editor edit = qh7.s1(this.currentAccount).Z3.edit();
            edit.putBoolean("dialog_bar_archived" + this.l6, false);
            edit.putBoolean("dialog_bar_block" + this.l6, false);
            edit.putBoolean("dialog_bar_report" + this.l6, false);
            edit.commit();
            Bd(false);
            xv7 notificationsController = getNotificationsController();
            long j2 = this.l6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = xv7.p(j2, c, false);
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
                qm6 qm6Var = new qm6();
                while (true) {
                    int size = this.s8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.s8;
                    if (i < size) {
                        qm6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        vx5 vx5Var = new vx5(getParentActivity(), this.currentAccount, qm6Var, this.s8.id, this, this.Da);
                        vx5Var.b2 = new nm1(this, (byte) 19);
                        vx5Var.show();
                        return;
                    }
                }
            }
        } else if (this.a2.getTag() != null) {
            Tb(1, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.f.id);
            bundle.putBoolean("addContact", true);
            dw2 dw2Var = new dw2(bundle);
            dw2Var.P = new nm1(this, (byte) 20);
            presentFragment(dw2Var);
        }
    }

    public final void y9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, p pVar) {
        try {
            qm6 qm6Var = new qm6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new k97(this.currentAccount, tL_message, false, false));
            qm6Var.k(ai3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().O1().k.c(qm6Var, new qk1(qm6Var, pVar, (byte) 16), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void ya(long j) {
        int i;
        boolean z;
        o0a o0aVar;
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
                p0a F1 = getMessagesController().F1();
                long c = c();
                ArrayList arrayList = F1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        o0aVar = (o0a) arrayList.get(i2);
                        if (o0aVar.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        o0aVar = null;
                        break;
                    }
                }
                if (o0aVar != null && !o0aVar.i) {
                    F1.f(c, null);
                }
            }
            N6();
            yd(true);
            xr1 xr1Var = this.p1;
            if (xr1Var != null) {
                xr1Var.n(true);
                this.p1.b();
            }
            f8c f8cVar = this.n0;
            if (f8cVar != null) {
                f8cVar.setCurrentTopic(j);
                f8c f8cVar2 = this.n0;
                if (this.j0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                f8cVar2.setMenuAvailable(z);
            }
            Bd(true);
            Qc(true);
            E7(true);
            D7(true);
            ts1 ts1Var = this.a0;
            if (ts1Var != null) {
                ts1Var.M0(false);
                this.a0.w2(true);
            }
            H4(true, true);
            xv1 xv1Var = this.sd;
            if (xv1Var != null && this.actionBar.o0) {
                xv1Var.k(null);
            }
        }
    }

    public final void yb(TLRPC.Document document) {
        String V;
        if (document == null || (V = k97.V(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = V.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        tea b = tea.b(V, this.l6, this.F5, this.m4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = X6();
        vea.B(this.currentAccount).q0(b);
        E4();
    }

    public final void yc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.Vb == null) {
            mt1 mt1Var = new mt1(this, this, getParentActivity(), this.currentAccount, this.Da);
            this.Vb = mt1Var;
            mt1Var.setPadding(ul.M(4.0f), ul.M(24.0f), ul.M(4.0f), ul.M(0.0f));
            this.Vb.setDelegate(new nt1(this));
            this.Vb.setTop(true);
            int i2 = 0;
            this.Vb.setClipChildren(false);
            this.Vb.setClipToPadding(false);
            this.Vb.setVisibility(0);
            mt1 mt1Var2 = this.Vb;
            if (mt1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745545;
            } else {
                i = 2131745544;
            }
            mt1Var2.setHint(fg6.M0(i, null));
            this.m1.addView(this.Vb, n0f.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.Vb.m(null, null, true);
            this.Vb.setTranslationY(-ul.M(12.0f));
            this.Vb.setScaleY(0.4f);
            this.Vb.setScaleX(0.4f);
            this.Vb.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(n63.h).start();
            vd();
            mt1 mt1Var3 = this.Vb;
            float f = this.V9;
            ft1 ft1Var = this.D1;
            if (ft1Var != null) {
                i2 = ft1Var.getCurrentHeight();
            }
            mt1Var3.setTranslationY(f + i2);
        }
    }

    public final void yd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.yd(boolean):void");
    }

    @Override
    public final boolean z() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final void z4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.z4():void");
    }

    public final void z5() {
        float d;
        boolean z;
        if (this.A0 != null) {
            if (this.ob && this.Ca == null) {
                d = ul.n;
            } else {
                d = this.w.d() + t7(z8c.c) + ul.M(16.0f) + this.ab + this.xd;
            }
            int i = (int) this.R9;
            d9c d9cVar = this.g2;
            if (d9cVar != null) {
                d9cVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            v35 v35Var = this.z0;
            if (!this.A0.W1 && this.Db == 0) {
                z = true;
            } else {
                z = false;
            }
            cs1 cs1Var = (cs1) v35Var.b;
            int i2 = (int) d;
            int paddingTop = cs1Var.getPaddingTop();
            int paddingBottom = cs1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = cs1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = cs1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        ul.K(cs1Var, new ne(v35Var, i3, (byte) 26));
                    }
                }
                cs1Var.setPadding(cs1Var.getPaddingLeft(), i, cs1Var.getPaddingRight(), i2);
            }
            y02 y02Var = this.c4;
            if (y02Var != null) {
                RectF rectF = y02Var.b;
                rectF.set(t7(z8c.b), i - this.I, 0.0f, d - this.ab);
                y02Var.c.set(rectF.left, rectF.top, y02Var.getMeasuredWidth() - rectF.right, y02Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void z6(Runnable runnable) {
        yt7.f(this.currentAccount).d(runnable);
    }

    public final boolean z7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.o6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    k97 k97Var = (k97) sparseArrayArr[i].valueAt(i2);
                    if (k97Var != null && (message = k97Var.k) != null && message.noforwards) {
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
        gw1 gw1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic f;
        if (num.intValue() != c()) {
            this.rd = false;
            en1 en1Var = this.Lc;
            if (en1Var != null) {
                ul.r(en1Var);
                this.Lc.run();
                this.Lc = null;
            }
            pw1 pw1Var = this.Oc;
            if (pw1Var != null && num.intValue() == 0) {
                pw1Var.b(0, 0L);
            }
            d9c d9cVar = this.g2;
            long intValue = num.intValue();
            ArrayList l = qh7.s1(d9cVar.e).j4.l(-d9cVar.f);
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
                this.Ub = SystemClock.uptimeMillis();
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
                    arrayList.add(new k97(getCurrentAccount(), message, false, false));
                    gw1Var = this;
                    gw1Var.Pb(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                } else {
                    gw1Var = this;
                    gw1Var.r4 = null;
                    gw1Var.p4 = null;
                    gw1Var.m4 = null;
                    gw1Var.F5 = null;
                    gw1Var.A4 = 0;
                    gw1Var.B4 = 0;
                    gw1Var.C4 = 0;
                    gw1Var.s4 = 0L;
                    gw1Var.t4 = 0;
                    gw1Var.u4 = null;
                    gw1Var.x4 = false;
                    gw1Var.v4 = false;
                }
                pu1 pu1Var = gw1Var.D0;
                if (pu1Var != null) {
                    if (pu1Var.J >= 0 && !pu1Var.I()) {
                        pu1 pu1Var2 = gw1Var.D0;
                        pu1Var2.r(pu1Var2.J);
                    } else {
                        pu1 pu1Var3 = gw1Var.D0;
                        if (pu1Var3.J < 0 && pu1Var3.I()) {
                            gw1Var.D0.i(0);
                        }
                    }
                    gw1Var.D0.O();
                }
                gw1Var.N6();
                gw1Var.yd(true);
                gw1Var.p1.n(true);
                if (tL_forumTopic2 != null) {
                    gw1Var.Ed();
                } else {
                    gw1Var.p1.b();
                }
                gw1Var.g2.setCurrentTopic(gw1Var.c());
                gw1Var.Bd(true);
                gw1Var.Qc(true);
                gw1Var.getMessagesController().Y4(-gw1Var.a(), gw1Var.c());
                gw1Var.Za();
                gw1Var.E7(true);
                gw1Var.D7(true);
                gw1Var.H4(true, true);
                if (gw1Var.a0 != null) {
                    if (!ijc.w(gw1Var.f)) {
                        gw1Var.a0.M0(false);
                    }
                    gw1Var.a0.w2(true);
                }
                if (tL_forumTopic2 != null) {
                    gw1Var.getMessagesController().j4.k(gw1Var.l6, tL_forumTopic2.id);
                    i = tL_forumTopic2.unread_reactions_count;
                } else {
                    i = 0;
                }
                gw1Var.A1 = i;
                if (tL_forumTopic2 != null) {
                    i2 = tL_forumTopic2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                gw1Var.B1 = i2;
                gw1Var.ld(false);
                gw1Var.kd(false);
                gw1Var.Cd();
                xv1 xv1Var = gw1Var.sd;
                if (xv1Var != null && gw1Var.actionBar.o0) {
                    xv1Var.k(null);
                }
                if (ijc.w(gw1Var.f)) {
                    gw1Var.getMediaDataController().L0(fk7.a(gw1Var.l6, num.intValue()), true);
                }
            }
        }
    }

    public final void z9() {
        qh7 messagesController = getMessagesController();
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
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && fp5Var.getLastFragment() == this) {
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
            gw1 gw1Var = new gw1(bundle);
            if (this.x4) {
                vr4.a(gw1Var, fk7.a(a(), c()));
            }
            gw1Var.p9 = new yr1(this);
            presentFragment(gw1Var, false);
        }
    }

    public final void zb(TLRPC.BotInlineResult botInlineResult, boolean z, int i, long j) {
        long j2;
        String str;
        ls1 ls1Var = this.X1;
        if (ls1Var == null) {
            return;
        }
        TLRPC.User user = ls1Var.getAdapter().x0;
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
        k97 k97Var = this.F5;
        k97 k97Var2 = this.m4;
        vea.R(i, j3, j, j7(), accountInstance, this.D5, k97Var, k97Var2, X6(), hashMap, botInlineResult, null, this, z);
        this.a0.setFieldText("");
        D7(false);
        getMediaDataController().w0(j2, false);
    }

    public final void zc(k97 k97Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().E2(k97.B0(k97Var.k))) {
            TLRPC.Message message = k97Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = k97Var.B2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = k97Var.v;
                    if (k97Var.B2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = k97Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && fma.I <= 2 && !this.H9 && this.I9 <= this.a0.getTop() - ul.M(60.0f)) {
                    this.H9 = true;
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    int i = fma.I + 1;
                    fma.I = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.G9 == null) {
                        yt1 yt1Var = new yt1(this, this.Da, getParentActivity());
                        this.G9 = yt1Var;
                        this.m1.addView(yt1Var, n0f.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.G9.c();
                }
            }
        }
    }

    public final void zd() {
        Ad(false);
    }

    @Override
    public final void T() {
    }

    public void ka(boolean z) {
    }
}
