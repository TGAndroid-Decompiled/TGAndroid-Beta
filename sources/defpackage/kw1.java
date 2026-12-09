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
public class kw1 extends e implements zu7, vl3, mi6, b52, u02, mo4, lw5, ab4 {
    public static int Md = 22;
    public static float Nd = 1.4f;
    public static int Od = 10;
    public static Pattern Pd;
    public static Pattern Qd;
    public static Pattern Rd;
    public static final int[] Sd = {dv7.x, dv7.y, dv7.z, dv7.A, dv7.b0, dv7.E0, dv7.v0, dv7.Y0, dv7.g1, dv7.V1, dv7.F, dv7.s, dv7.W, dv7.G0, dv7.H0, dv7.E4, dv7.j3, dv7.u4, dv7.K};
    public static boolean Td = false;
    public static final Rect Ud = new Rect();
    public hs1 A0;
    public int A1;
    public yl5 A2;
    public boolean A3;
    public int A4;
    public ka7 A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public boolean A9;
    public ng2 Aa;
    public pa7 Ab;
    public xz Ac;
    public final nn0 Ad;
    public js1 B0;
    public int B1;
    public yl5 B2;
    public boolean B3;
    public int B4;
    public ka7 B5;
    public int B6;
    public int B7;
    public boolean B8;
    public float B9;
    public iw1 Ba;
    public boolean Bb;
    public boolean Bc;
    public final nn0 Bd;
    public ks1 C0;
    public e41 C1;
    public yl5 C2;
    public boolean C3;
    public int C4;
    public pa7 C5;
    public int C6;
    public boolean C7;
    public String C8;
    public float C9;
    public kw1 Ca;
    public boolean Cb;
    public boolean Cc;
    public final nn0 Cd;
    public tu1 D0;
    public kt1 D1;
    public yl5 D2;
    public TLRPC.User D3;
    public gn1 D4;
    public zv1 D5;
    public int D6;
    public boolean D7;
    public String D8;
    public VelocityTracker D9;
    public iw1 Da;
    public int Db;
    public final RectF Dc;
    public final nn0 Dd;
    public wr1 E;
    public dt1 E0;
    public vs1 E1;
    public vd2 E2;
    public TLRPC.Chat E3;
    public final SparseArray E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public pa7 E8;
    public boolean E9;
    public z02 Ea;
    public int Eb;
    public de Ec;
    public final nn0 Ed;
    public final ug9 F;
    public boolean F0;
    public ts1 F1;
    public int F2;
    public bd9 F3;
    public final ArrayList F4;
    public pa7 F5;
    public final ArrayList F6;
    public int F7;
    public pa7 F8;
    public boolean F9;
    public final fe2 Fa;
    public int Fb;
    public long Fc;
    public final nn0 Fd;
    public final ug9 G;
    public ic6 G0;
    public byte G1;
    public int G2;
    public boolean G3;
    public int G4;
    public int G5;
    public final SparseArray[] G6;
    public int G7;
    public int G8;
    public cu1 G9;
    public TLRPC.TL_channels_sendAsPeers Ga;
    public boolean Gb;
    public final sn1 Gc;
    public final duf Gd;
    public final et3 H;
    public TextView H0;
    public boolean H1;
    public yl5 H2;
    public boolean H3;
    public boolean H4;
    public pa7 H5;
    public final SparseArray H6;
    public boolean H7;
    public boolean H8;
    public boolean H9;
    public TL_account.resolvedBusinessChatLinks Ha;
    public c01 Hb;
    public int Hc;
    public final Rect Hd;
    public final int I;
    public ny0 I0;
    public jk5 I1;
    public yl5 I2;
    public String I3;
    public boolean I4;
    public boolean I5;
    public final SparseArray I6;
    public sn1 I7;
    public boolean I8;
    public float I9;
    public boolean Ia;
    public rd4 Ib;
    public boolean Ic;
    public final List Id;
    public final v45 J;
    public RadialProgressView J0;
    public de J1;
    public yl5 J2;
    public String J3;
    public int J4;
    public boolean J5;
    public final HashMap J6;
    public String J7;
    public String J8;
    public rs1 J9;
    public boolean Ja;
    public t7d Jb;
    public Pattern Jc;
    public boolean Jd;
    public final v45 K;
    public int K0;
    public yl5 K1;
    public pvc K2;
    public int K3;
    public final ArrayList K4;
    public boolean K5;
    public final SparseArray K6;
    public boolean K7;
    public bt1 K8;
    public vd2 K9;
    public float Ka;
    public boolean Kb;
    public pa7 Kc;
    public yo8 Kd;
    public sm0 L;
    public int L0;
    public yl5 L1;
    public View L2;
    public int L3;
    public final HashMap L4;
    public boolean L5;
    public final wn6 L6;
    public boolean L7;
    public vd2 L8;
    public bn4 L9;
    public final lt0 La;
    public int Lb;
    public jn1 Lc;
    public final Rect Ld;
    public sm0 M;
    public int M0;
    public yl5 M1;
    public wt1 M2;
    public int M3;
    public pa7 M4;
    public int M5;
    public final ArrayList M6;
    public int M7;
    public gy M8;
    public boolean M9;
    public final ot1 Ma;
    public int Mb;
    public ArrayList Mc;
    public final w45 N;
    public int N0;
    public yl5 N1;
    public k91 N2;
    public UndoView N3;
    public int N4;
    public boolean N5;
    public final SparseArray N6;
    public int N7;
    public TextureView N8;
    public boolean N9;
    public int Na;
    public boolean Nb;
    public final jj2 Nc;
    public sm0 O;
    public int O0;
    public yl5 O1;
    public im8 O2;
    public vt1 O3;
    public int O4;
    public TLRPC.PhotoSize O5;
    public final wn6 O6;
    public int O7;
    public boolean O8;
    public ValueAnimator O9;
    public int Oa;
    public boolean Ob;
    public final tw1 Oc;
    public de P;
    public Drawable P0;
    public yl5 P1;
    public boolean P2;
    public e41 P3;
    public final ArrayList P4;
    public TLRPC.PhotoSize P5;
    public final wn6 P6;
    public int P7;
    private Path P8;
    public ValueAnimator P9;
    public sn1 Pa;
    public wn6 Pb;
    public boolean Pc;
    public boolean Q;
    public Drawable Q0;
    public iu1 Q1;
    public final lf0[] Q2;
    public boolean Q3;
    public sn1 Q4;
    public TLObject Q5;
    public final int[] Q6;
    public int Q7;
    public final sn1 Q8;
    public boolean Q9;
    public boolean Qa;
    public wn6 Qb;
    public boolean Qc;
    public FrameLayout R;
    public Drawable R0;
    public float R1;
    public final jw1[] R2;
    public int R3;
    public boolean R4;
    public int R5;
    public final int[] R6;
    public int R7;
    public final r45 R8;
    public float R9;
    public boolean Ra;
    public boolean Rb;
    public boolean Rc;
    public k91 S;
    public boolean S0;
    public TL_stories.TL_premium_boostsStatus S1;
    public final qua[] S2;
    public boolean S3;
    public boolean S4;
    public boolean S5;
    public final int[] S6;
    public int S7;
    public sm0 S8;
    public float S9;
    public long Sa;
    public boolean Sb;
    public long Sc;
    public bt1 T;
    public int T0;
    public hi1 T1;
    public final yv1[] T2;
    public o54 T3;
    public boolean T4;
    public boolean T5;
    public final int[] T6;
    public boolean T7;
    public Bitmap T8;
    public int T9;
    public int Ta;
    public Paint Tb;
    public boolean Tc;
    public yb2 U;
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
    public xz V1;
    public int V2;
    public pa7 V3;
    public ArrayList V4;
    public TLRPC.PhotoSize V5;
    public final boolean[] V6;
    public boolean V7;
    public Paint V8;
    public float V9;
    public ht1 Va;
    public qt1 Vb;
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
    public jt1 Wa;
    public boolean Wb;
    public boolean Wc;
    public FrameLayout X;
    public boolean X0;
    public qs1 X1;
    public boolean X2;
    public pa7 X3;
    public HashMap X4;
    public int X5;
    public boolean X6;
    public boolean X7;
    public Paint X8;
    public float X9;
    public boolean Xa;
    public boolean Xb;
    public boolean Xc;
    public final f4d Y;
    public yl5 Y0;
    public o51 Y1;
    public ImageView Y2;
    public pa7 Y3;
    public final SparseArray Y4;
    public TLRPC.WebPage Y5;
    public boolean Y6;
    public boolean Y7;
    public final Paint Y8;
    public float Y9;
    public float Ya;
    public boolean Yb;
    public TextView Yc;
    public t02 Z;
    public yl5 Z0;
    public m7 Z1;
    public RadialProgressView Z2;
    public kd Z3;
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
    public ys1 a0;
    public yl5 a1;
    public TextView a2;
    public ImageView a3;
    public cv a4;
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
    public zs1 b0;
    public g12 b1;
    public boolean b2;
    public AnimatorSet b3;
    public bj7 b4;
    public int b5;
    public iw4 b6;
    public int b7;
    public boolean b8;
    public View b9;
    public boolean ba;
    public j37 bb;
    public boolean bc;
    public ez bd;
    public boolean c;
    public kd c0;
    public boolean c1;
    public TextView c2;
    public FrameLayout c3;
    public c12 c4;
    public boolean c5;
    public TLRPC.ChatInvite c6;
    public int c7;
    public pa7 c8;
    public float c9;
    public boolean ca;
    public ValueAnimator cb;
    public Boolean cc;
    public int cd;
    public boolean d;
    public int d0;
    public ct1 d1;
    public TextView d2;
    public gt1 d3;
    public int d4;
    public int d5;
    public so1 d6;
    public long d7;
    public pa7 d8;
    public float d9;
    public long da;
    public float db;
    public boolean dc;
    public TLRPC.DraftMessage dd;
    public TLRPC.Chat e;
    public r7 e0;
    public lw1 e1;
    public lt1 e2;
    public TextView e3;
    public TL_account.TL_businessChatLink e4;
    public int e5;
    public final LongSparseIntArray e6;
    public boolean e7;
    public int e8;
    public Integer e9;
    public int ea;
    public ut1 eb;
    public final int[] ec;
    public boolean ed;
    public TLRPC.User f;
    public ys2 f0;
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
    public final du1 fb;
    public vd2 fc;
    public ValueAnimator fd;
    public r6 g0;
    public LinearLayout g1;
    public x9c g2;
    public bt1 g3;
    public int g4;
    public boolean g5;
    public boolean g6;
    public final ArrayList g7;
    public boolean g8;
    public boolean g9;
    public int ga;
    public final ju1 gb;
    public vd2 gc;
    public kr1 gd;
    public TLRPC.EncryptedChat h;
    public r7 h0;
    public xb2 h1;
    public g51 h2;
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
    public ir1 i1;
    public ic6 i2;
    public ImageView i3;
    public boolean i4;
    public final SparseIntArray i5;
    public boolean i6;
    public final Paint i7;
    public String i8;
    public o8 i9;
    public boolean ia;
    public final xq1 ib;
    public boolean ic;
    public int id;
    public t7 j0;
    public k99 j1;
    public ImageView j2;
    public io j3;
    public String j4;
    public final SparseIntArray j5;
    public boolean j6;
    public final ColorMatrix j7;
    public Integer j8;
    public boolean j9;
    public boolean ja;
    public final cr1 jb;
    public int jc;
    public int jd;
    public t7 k0;
    public b61 k1;
    public vp0 k2;
    public io k3;
    public byte[] k4;
    public boolean k5;
    public boolean k6;
    public final m97 k7;
    public byte[] k8;
    public int k9;
    public boolean ka;
    public final vr1 kb;
    public HashMap kc;
    public int kd;
    public t7 l0;
    public prc l1;
    public TextView l2;
    public io l3;
    public String l4;
    public boolean l5;
    public long l6;
    public final n97 l7;
    public int l8;
    public int l9;
    public q97 la;
    public final vv1 lb;
    public sn1 lc;
    public int ld;
    public t7 m0;
    public yu1 m1;
    public ss1 m2;
    public ps1 m3;
    public pa7 m4;
    public boolean m5;
    public Long m6;
    public long m7;
    public int m8;
    public c8[] m9;
    public float ma;
    public final sn1 mb;
    public byte mc;
    public int md;
    public boolean n;
    public z8c n0;
    public ea2 n1;
    public FrameLayout n2;
    public os1 n3;
    public pa7 n4;
    public boolean n5;
    public int n6;
    public int n7;
    public xz n8;
    public c8 n9;
    public float na;
    public final sn1 nb;
    public de nc;
    public boolean nd;
    public r7 o0;
    public final ArrayList o1;
    public ss1 o2;
    public pm1 o3;
    public boolean o4;
    public boolean o5;
    public final SparseArray[] o6;
    public int o7;
    public String o8;
    public final ws1 o9;
    public ze2 oa;
    public boolean ob;
    public int oc;
    public long od;
    public t7 p0;
    public cs1 p1;
    public FrameLayout p2;
    public short p3;
    public ArrayList p4;
    public boolean p5;
    public final SparseArray[] p6;
    public final Matrix p7;
    public ue2 p8;
    public uu1 p9;
    public Animator pa;
    public boolean pb;
    public int pc;
    public TLRPC.TL_messages_discussionMessage pd;
    public r6 q0;
    public io q1;
    public TextView q2;
    public r q3;
    public pa7 q4;
    public long q5;
    public final SparseArray[] q6;
    public LinearGradient q7;
    public boolean q8;
    public et1 q9;
    public boolean qa;
    public long qb;
    public boolean qc;
    public TLRPC.messages_Messages qd;
    public long r;
    public boolean r0;
    public gp1 r1;
    public bo4 r2;
    public View r3;
    public TLRPC.TL_forumTopic r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public boolean r8;
    public int r9;
    public boolean ra;
    public e10 rb;
    public boolean rc;
    public boolean rd;
    public final HashMap s;
    public RadialProgressView s0;
    public nnb s1;
    public kbb s2;
    public boolean s3;
    public long s4;
    public boolean s5;
    public int s6;
    public int s7;
    public TLRPC.ChatFull s8;
    public int s9;
    public kw1 sa;
    public e41 sb;
    public boolean sc;
    public bw1 sd;
    public r7 t0;
    public r7 t1;
    public yl5 t2;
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
    public uv1 td;
    public r7 u0;
    public r7 u1;
    public yl5 u2;
    public boolean u3;
    public TLRPC.Chat u4;
    public pa7 u5;
    public int u6;
    public final Matrix u7;
    public d19 u8;
    public boolean u9;
    public AnimatorSet ua;
    public boolean ub;
    public int uc;
    public v3b ud;
    public r7 v0;
    public r7 v1;
    public yl5 v2;
    public AnimatorSet v3;
    public boolean v4;
    public pa7 v5;
    public int v6;
    public LinearGradient v7;
    public u09 v8;
    public boolean v9;
    public final gt1 va;
    public boolean vb;
    public int vc;
    public boolean vd;
    public final zy w;
    public r7 w0;
    public r7 w1;
    public boolean w2;
    public ValueAnimator w3;
    public boolean w4;
    public ka7 w5;
    public int w6;
    public boolean w7;
    public final wn6 w8;
    public zu1 w9;
    public q99 wa;
    public String wb;
    public CharacterStyle wc;
    public boolean wd;
    public wr1 x;
    public ClippingImageView x0;
    public ne2 x1;
    public yl5 x2;
    public float x3;
    public boolean x4;
    public ta7 x5;
    public int x6;
    public boolean x7;
    public String x8;
    public View x9;
    public vf2 xa;
    public String xb;
    public String xc;
    public float xd;
    public wr1 y;
    public vvb y0;
    public f12 y1;
    public boolean y2;
    public boolean y3;
    public boolean y4;
    public bd7 y5;
    public int y6;
    public byte y7;
    public long y8;
    public boolean y9;
    public h6a ya;
    public boolean yb;
    public u11 yc;
    public float yd;
    public a55 z0;
    public boolean z1;
    public yl5 z2;
    public boolean z3;
    public boolean z4;
    public pa7 z5;
    public final ArrayList z6;
    public boolean z7;
    public String z8;
    public boolean z9;
    public boolean za;
    public final sn1 zb;
    public boolean zc;
    public final nn0 zd;

    public kw1(Bundle bundle) {
        super(bundle);
        sm0 sm0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new zy(this, new sn1(this, (byte) 4), (byte) 1);
        ug9 ug9Var = new ug9(0, false);
        this.F = ug9Var;
        ug9 ug9Var2 = new ug9(0, false);
        this.G = ug9Var2;
        this.Y = new f4d();
        this.K0 = nwb.Hi;
        this.T0 = -1;
        this.U0 = Collections.newSetFromMap(new WeakHashMap());
        this.V0 = Collections.newSetFromMap(new WeakHashMap());
        this.o1 = new ArrayList();
        this.Q2 = new lf0[2];
        this.R2 = new jw1[2];
        this.S2 = new qua[2];
        this.T2 = new yv1[2];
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
        this.L6 = new wn6();
        this.M6 = new ArrayList();
        this.N6 = new SparseArray();
        this.O6 = new wn6();
        this.P6 = new wn6();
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
        this.k7 = new m97();
        this.l7 = new n97(0, false, false, new zd(this, (byte) 2));
        this.p7 = new Matrix();
        Paint paint = new Paint(1);
        this.t7 = paint;
        this.u7 = new Matrix();
        this.F7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(1.0f));
        this.Q7 = Integer.MAX_VALUE;
        this.R7 = -1;
        this.Z7 = true;
        this.e8 = Integer.MAX_VALUE;
        this.l8 = -1;
        this.m8 = -10000;
        this.w8 = new wn6();
        this.Q8 = new sn1(this, (byte) 5);
        r45 r45Var = new r45();
        this.R8 = r45Var;
        this.S8 = new sm0(r45Var, r45Var, r45Var);
        this.Y8 = new Paint(1);
        this.Z8 = 0.0f;
        this.c9 = 1.0f;
        this.d9 = 0.0f;
        this.j9 = true;
        this.o9 = new ws1(this);
        this.M9 = true;
        this.va = new gt1(this, (byte) 0);
        this.Fa = new fe2(this);
        this.La = new lt0(this, (byte) 2);
        this.Ma = new ot1(this);
        this.Oa = -1;
        this.fb = new du1(this);
        this.gb = new ju1(this);
        this.ib = new xq1(this);
        this.jb = new cr1(this);
        this.kb = new vr1(this);
        this.lb = new vv1(this);
        this.mb = new sn1(this, (byte) 12);
        this.nb = new sn1(this, (byte) 15);
        this.zb = new sn1(this, (byte) 17);
        this.Eb = Integer.MIN_VALUE;
        this.ec = new int[2];
        this.Dc = new RectF();
        this.Gc = new sn1(this, (byte) 18);
        this.Nc = new jj2((byte) 10);
        this.Oc = new Object();
        this.hd = false;
        t63 t63Var = t63.h;
        this.zd = new nn0(0, this, t63Var, 320L, false);
        this.Ad = new nn0(1, this, t63Var, 520L, false);
        this.Bd = new nn0(2, this, t63Var, 520L, false);
        this.Cd = new nn0(3, this, t63Var, 320L, false);
        this.Dd = new nn0(4, this, t63Var, 320L, false);
        this.Ed = new nn0(5, this, t63Var, 320L, false);
        this.Fd = new nn0(6, this, t63Var, 320L, false);
        this.Gd = new duf(new sn1(this, (byte) 22));
        Rect rect = new Rect();
        this.Hd = rect;
        this.Id = Collections.singletonList(rect);
        this.Ld = new Rect();
        ?? obj = new Object();
        this.N = obj;
        if (Build.VERSION.SDK_INT >= 31 && bna.f()) {
            et3 et3Var = new et3(false);
            this.H = et3Var;
            this.I = Math.max(0, bm.M(48.0f) - Math.min(bm.n, bm.m));
            v45 v45Var = new v45(obj);
            this.K = v45Var;
            v45Var.d = et3Var;
            v45Var.e = -3;
            v45Var.f = obj;
            sm0 sm0Var2 = new sm0(v45Var, v45Var, v45Var);
            this.M = sm0Var2;
            sm0Var2.k = true;
            if (be6.e(262144)) {
                v45 v45Var2 = new v45(obj);
                this.J = v45Var2;
                v45Var2.d = et3Var;
                v45Var2.e = -2;
                v45Var2.f = obj;
                sm0Var = new sm0(v45Var2, v45Var2, v45Var2);
                this.L = sm0Var;
                sm0Var.k = true;
            } else {
                this.J = null;
                sm0Var = this.M;
                this.L = sm0Var;
            }
        } else {
            this.H = null;
            this.I = 0;
            this.J = null;
            this.K = null;
            sm0Var = new sm0(obj, obj, obj);
            this.L = sm0Var;
            this.M = new sm0(obj, obj, obj);
        }
        sm0 sm0Var3 = new sm0(obj, obj, obj);
        this.O = sm0Var3;
        sm0Var3.g = ug9Var;
        sm0Var.g = ug9Var;
        this.M.g = ug9Var;
        this.S8.g = new ug9(0, false);
        this.O.f = ug9Var2;
        this.L.f = ug9Var2;
        this.M.f = ug9Var2;
        this.S8.f = ug9Var2;
    }

    public static void E6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, kh6.M0(2131746106, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, kh6.M0(2131744852, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131753657, null));
        spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6.M0(2131748825, null));
        spannableStringBuilder2.setSpan(new pgc(bm.q1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(kh6.M0(2131748085, null));
            spannableStringBuilder3.setSpan(new pgc(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || bm.Y0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(kh6.M0(2131744023, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new gvb(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(kh6.M0(2131743477, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new gvb(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, kh6.M0(2131751702, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, kh6.M0(2131750543, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, kh6.M0(2131746003, null));
    }

    public static int K3(kw1 kw1Var) {
        return kw1Var.currentAccount;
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
            pfa pfaVar = (pfa) arrayList.get(i);
            String str = pfaVar.c;
            if (str == null) {
                if (pfaVar.a != null) {
                    try {
                        File r0 = bm.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(pfaVar.a);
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
                        mf4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair O0 = bm.O0(str2);
                hu6 hu6Var = new hu6(0, str2, ((Integer) O0.first).intValue(), pfaVar.o, 0, 0);
                hu6Var.m(O0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    hu6Var.a = charSequence;
                }
                arrayList2.add(hu6Var);
            }
        }
        return arrayList2;
    }

    public static CharSequence W6(pa7 pa7Var, ka7 ka7Var, int[] iArr) {
        if (pa7Var != null) {
            String E1 = xi7.s1(pa7Var.K1).E1(pa7Var.k.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                return E1;
            }
            if (pa7Var.T4() && !gbc.o(pa7Var)) {
                return pa7Var.j2();
            }
            CharSequence charSequence = pa7Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (ka7Var != null) {
                ArrayList arrayList = ka7Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    pa7 pa7Var2 = (pa7) arrayList.get(i);
                    CharSequence charSequence3 = pa7Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = pa7Var2.f1();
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

    public static SpannableStringBuilder Y6(long j, pa7 pa7Var, boolean z) {
        TLRPC.Chat M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long a1 = pa7Var.a1();
            int i = pa7Var.K1;
            if (j != a1) {
                int i2 = (a1 > 0L ? 1 : (a1 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(a1));
                    if (X1 != null) {
                        spannableStringBuilder.append((CharSequence) sx2.m(0, X1.first_name, X1.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (M0 = xi7.s1(i).M0(Long.valueOf(-a1))) != null) {
                    spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                }
            }
        }
        String E1 = xi7.s1(pa7Var.K1).E1(pa7Var.k.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            spannableStringBuilder.append((CharSequence) E1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = pa7Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(pa7Var.v);
        return spannableStringBuilder;
    }

    public static FrameLayout Z5(Activity activity, iwb iwbVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(bm.M(48.0f));
        frameLayout.setPadding(bm.M(14.0f), bm.M(4.0f), bm.M(14.0f), bm.M(4.0f));
        ac acVar = new ac(activity, (byte) 17);
        int i2 = 3;
        acVar.setMaxLines(3);
        acVar.setGravity(3);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        lxb.X(acVar, nwb.E8, iwbVar);
        acVar.setTextSize(1, i);
        acVar.setMaxWidth(bm.M(170.0f));
        acVar.setText(charSequence);
        if (kh6.a0) {
            i2 = 5;
        }
        frameLayout.addView(acVar, k1f.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static kw1 fa(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new kw1(bundle);
    }

    public static kw1 ga(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new kw1(bundle);
    }

    public static int y2(kw1 kw1Var) {
        return kw1Var.currentAccount;
    }

    public static int z2(kw1 kw1Var) {
        return kw1Var.currentAccount;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void A4(pa7 pa7Var, pa7 pa7Var2) {
        long E1 = pa7Var.E1();
        if (E1 != 0) {
            wn6 wn6Var = this.O6;
            ArrayList arrayList = (ArrayList) wn6Var.f(E1);
            if (arrayList == null) {
                arrayList = bh4.s(wn6Var, E1);
            }
            arrayList.add(pa7Var);
            if (pa7Var2 != null) {
                arrayList.remove(pa7Var2);
            }
        }
    }

    public final void A5() {
        FrameLayout frameLayout = this.f1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.U.getInputBubbleHeight() + c + bm.M(9.0f)) * (-0.5f));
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
        z8c z8cVar = this.n0;
        if (z8cVar != null) {
            f = z8cVar.getProgress() * this.n0.getContentWidth();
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
        paint.setColor(nwb.r1(this.n0.getProgress(), getThemedColor(nwb.d6)));
        canvas.drawCircle((o7.getWidth() / 2.0f) + x2, (o7.getHeight() / 2.0f) + y, bm.M(23.0f), this.Tb);
        canvas.save();
        canvas.translate(x2, y);
        o7.draw(canvas);
        canvas.restore();
    }

    public final boolean A7() {
        zu1 zu1Var = this.w9;
        if (zu1Var != null && zu1Var.w()) {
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
                getMessagesController().j4.k(this.l6, gi3.n(f.from_id));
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
            ys1 ys1Var = this.a0;
            if (ys1Var != null) {
                ys1Var.M0(false);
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
            bw1 bw1Var = this.sd;
            if (bw1Var != null && this.actionBar.o0) {
                bw1Var.k(null);
            }
        }
    }

    public final void A9(int i, Boolean bool, TLRPC.WebPage webPage, TL_account.getWebPagePreview getwebpagepreview) {
        pa7 pa7Var;
        pa7 pa7Var2;
        if (this.jc != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.Y5 = webPage;
            String str = getwebpagepreview.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.Y5 = null;
                ta7 ta7Var = this.x5;
                if (ta7Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.a0.getFieldText();
                    pa7 pa7Var3 = this.F5;
                    if (pa7Var3 == this.m4) {
                        pa7Var2 = null;
                    } else {
                        pa7Var2 = pa7Var3;
                    }
                    ta7Var.e(i2, null, fieldText, pa7Var2, this.D5, this.H5);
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
            ta7 ta7Var2 = this.x5;
            if (ta7Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.a0.getFieldText();
                pa7 pa7Var4 = this.F5;
                if (pa7Var4 == this.m4) {
                    pa7Var = null;
                } else {
                    pa7Var = pa7Var4;
                }
                ta7Var2.e(i3, null, fieldText2, pa7Var, this.D5, this.H5);
            }
            hc(true, this.Y5, false);
            return;
        }
        this.Y5 = null;
        D6();
    }

    public final void Aa(TLRPC.Chat chat) {
        boolean z;
        yl5 yl5Var = this.K1;
        if (yl5Var != null && yl5Var.W) {
            yl5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        yl5 yl5Var2 = this.L1;
        if (yl5Var2 != null && yl5Var2.W) {
            yl5Var2.f(true);
            z = true;
        }
        if (z) {
            bm.g3(new hk1(this, chat, (byte) 16), 200L);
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
            ys2 ys2Var = this.f0;
            if (ys2Var != null) {
                ys2Var.b(false);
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
        ys1 ys1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.H2 != null) && this.g4 == 0 && (ys1Var = this.a0) != null && ys1Var.getAudioVideoButtonContainer() != null && this.a0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                yl5 yl5Var = this.H2;
                if (yl5Var == null) {
                    int indexOfChild = this.m1.indexOfChild(this.U);
                    if (indexOfChild != -1) {
                        yl5Var = x4(310.0f, 3, indexOfChild + 1, false);
                        this.H2 = yl5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    yl5Var.f(true);
                    return;
                }
                if (this.a0.T2) {
                    if (z2) {
                        i = 2131749028;
                    } else {
                        i = 2131749030;
                    }
                    yl5Var.u(kh6.M0(i, null));
                } else {
                    yl5Var.u(kh6.M0(2131749029, null));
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
                if (!we2.e0(this.currentAccount, this.e) && !we2.f0(this.currentAccount, this.f)) {
                    if (!bkc.B(this.f) && ((!j8() || this.x4) && p2)) {
                        mutate = getThemedDrawable("drawableMuteIcon");
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231950).mutate();
                    int i2 = nwb.H6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.R0 = mutate;
                    this.O0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null) {
                        drawable = this.p1.c(gi3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !bkc.D(user)) {
                            drawable = this.p1.c(gi3.c(this.f));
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
                        this.t1.d(kh6.M0(2131743437, null));
                        this.t1.b(2131232266);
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
                            r7Var2.d(kh6.M0(2131748049, null));
                            this.t1.b(2131232422);
                        } else {
                            r7Var2.d(kh6.M0(2131748049, null));
                            this.t1.b(2131232376);
                        }
                    }
                }
                ne2 ne2Var = this.x1;
                if (ne2Var != null) {
                    ne2Var.e(this.l6, c(), null);
                }
            }
        }
    }

    public final void B4() {
        if (getParentLayout() == null) {
            return;
        }
        ne0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.l6, this.Ua, this.Ta);
    }

    public final void B5() {
        int i;
        float f = this.Fd.e;
        jk5 jk5Var = this.I1;
        int i2 = 8;
        if (jk5Var != null) {
            jk5Var.setAlpha(f);
            jk5 jk5Var2 = this.I1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            jk5Var2.setVisibility(i);
        }
        cv cvVar = this.a4;
        if (cvVar != null) {
            float f2 = 1.0f - f;
            cvVar.setAlpha(f2);
            cv cvVar2 = this.a4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            cvVar2.setVisibility(i2);
        }
    }

    public final void B6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        pa7 pa7Var = this.H5;
        if (pa7Var != null && (message = pa7Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final void B7() {
        jw3 editField;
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
        ys1 ys1Var = this.a0;
        if (ys1Var != null && (editField = ys1Var.getEditField()) != null) {
            if (this.a0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        zu1 zu1Var = this.w9;
        if (zu1Var != null) {
            zu1Var.e(true);
            SparseArray sparseArray = this.w9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        cu1 cu1Var = this.G9;
        if (cu1Var != null) {
            bm.r(cu1Var.I);
            cu1Var.a();
        }
        ys1 ys1Var2 = this.a0;
        if (ys1Var2 != null) {
            ys1Var2.b0 = false;
        }
        this.H9 = false;
        if (this.Vb != null) {
            J7();
        }
    }

    public final void B8(int i) {
        this.actionBar.setSubtitle(kh6.G(i, "messages", new Object[0]));
    }

    public final void B9(CharSequence charSequence, xi7 xi7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        ygc[] ygcVarArr;
        if (this.X5 != 0) {
            getConnectionsManager().cancelRequest(this.X5, true);
            this.X5 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = bm.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (ygcVarArr = (ygc[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), ygc.class)) != null && ygcVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (ygc ygcVar : ygcVarArr) {
                    arrayList.add(ygcVar.getURL());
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
            mf4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                bm.f3(new so1(this, (byte) 5));
                return;
            }
        }
        if (arrayList == null) {
            bm.f3(new so1(this, (byte) 4));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && xi7Var.B2 == 2) {
            bm.f3(new tn1(this, xi7Var, charSequence, z));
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
            dp1 dp1Var = new dp1(this, i2, getwebpagepreview, (byte) 0);
            HashMap hashMap = this.kc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.kc = hashMap;
            }
            TLRPC.WebPage webPage2 = (TLRPC.WebPage) hashMap.get(getwebpagepreview.message);
            if (webPage2 != null) {
                dp1Var.a(Boolean.TRUE, webPage2);
                return;
            }
            p pVar = new p(this, getwebpagepreview, dp1Var, (byte) 6);
            if (this.X5 != 0) {
                getConnectionsManager().cancelRequest(this.X5, true);
            }
            this.X5 = getConnectionsManager().sendRequestTyped(getwebpagepreview, new tc((byte) 0), new pg2(this, pVar, (byte) 6));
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
        yl5 yl5Var = this.K1;
        if (yl5Var != null && yl5Var.W) {
            yl5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        yl5 yl5Var2 = this.L1;
        if (yl5Var2 != null && yl5Var2.W) {
            yl5Var2.f(true);
            z = true;
        }
        if (z) {
            bm.g3(new um1(this, str, (byte) 1), 200L);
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
            ys2 ys2Var = this.f0;
            if (ys2Var != null) {
                ys2Var.b(false);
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
        if ((this.s4 == 0 || this.x4 || (i = this.g4) == 3 || i == 8) && !bkc.B(this.f)) {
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
        dy6 mediaDataController = getMediaDataController();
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
                ofa b = ofa.b(str, this.l6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = X6();
                b.O = j;
                b.L = z2;
                b.Q = 0L;
                b.R = j7();
                b.T = this.y5;
                qfa.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ofa g = ofa.g((TLRPC.User) obj, this.l6, null, null, null, null, z, i, 0);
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

    public final boolean Bc(pa7 pa7Var) {
        if (this.g4 == 0 && pa7Var != null && pa7Var.b5()) {
            return true;
        }
        return false;
    }

    public final void Bd(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.Bd(boolean):void");
    }

    public final void C4(pa7 pa7Var, boolean z) {
        D4(pa7Var, z, true);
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

    public final z8c C6() {
        long c;
        boolean z;
        if (this.n0 == null && getParentActivity() != null && this.m1 != null) {
            z8c z8cVar = new z8c(getParentActivity(), this.currentAccount, a(), this.Da, new nt1(this));
            this.n0 = z8cVar;
            this.m1.addView(z8cVar, k1f.c(-1.0f, -1));
        }
        z8c z8cVar2 = this.n0;
        if (z8cVar2 != null) {
            if (c8()) {
                c = e7();
            } else {
                c = c();
            }
            z8cVar2.setCurrentTopic(c);
            z8c z8cVar3 = this.n0;
            if (this.j0 != null) {
                z = true;
            } else {
                z = false;
            }
            z8cVar3.setMenuAvailable(z);
        }
        return this.n0;
    }

    public final void C7() {
        if (getUserConfig().p()) {
            m41.b0(this).c(kh6.M0(2131754481, null)).j();
            getMessagesController().n0(true);
            ab(this.v5);
            cb(this.v5);
            return;
        }
        showDialog(new ys8((e) this, 3, true));
    }

    public final void C8(int i) {
        if (i != 0) {
            bm.f3(new hn1(this, i, (byte) 6));
        } else {
            this.actionBar.setSubtitle(kh6.M0(2131747862, null));
        }
    }

    public final void C9(int i, pa7 pa7Var) {
        if (i == 1) {
            TLRPC.TL_contacts_acceptContact tL_contacts_acceptContact = new TLRPC.TL_contacts_acceptContact();
            tL_contacts_acceptContact.id = getMessagesController().q1(this.f);
            getConnectionsManager().sendRequest(tL_contacts_acceptContact, new jo1(this, (byte) 2));
            return;
        }
        ofa g = ofa.g(getUserConfig().f(), this.l6, pa7Var, this.m4, null, null, true, 0, 0);
        g.K = X6();
        qfa.B(this.currentAccount).q0(g);
        if (this.g4 == 0) {
            da(false);
        }
        D7(false);
    }

    public final void Ca(TLRPC.User user) {
        boolean z;
        yl5 yl5Var = this.K1;
        if (yl5Var != null && yl5Var.W) {
            yl5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        yl5 yl5Var2 = this.L1;
        if (yl5Var2 != null && yl5Var2.W) {
            yl5Var2.f(true);
            z = true;
        }
        if (z) {
            bm.g3(new ap1(this, user, (byte) 1), 200L);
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
            ys2 ys2Var = this.f0;
            if (ys2Var != null) {
                ys2Var.b(false);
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
                hu6 hu6Var = (hu6) obj;
                ?? obj2 = new Object();
                if (!hu6Var.b && (str2 = hu6Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = hu6Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = hu6Var.c;
                obj2.f = hu6Var.g;
                obj2.p = hu6Var.d();
                obj2.o = hu6Var.b;
                obj2.q = hu6Var.i();
                obj2.z = hu6Var.m;
                obj2.A = hu6Var.P;
                CharSequence charSequence = hu6Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = hu6Var.n;
                obj2.j = hu6Var.r;
                obj2.h = hu6Var.x;
                obj2.k = hu6Var.s;
                obj2.r = hu6Var.L;
                obj2.x = hu6Var.c();
                arrayList2.add(obj2);
                hu6Var.e();
            }
            F6(((pfa) arrayList2.get(0)).d, ((pfa) arrayList2.get(0)).i);
            qfa.W(getAccountInstance(), arrayList2, this.l6, this.F5, this.m4, null, this.D5, z2, true, null, null, z, i, 0, ((pfa) arrayList2.get(0)).t, null, X6(), 0L, false, 0L, j7(), this.y5, null, false);
            E4();
            ys1 ys1Var = this.a0;
            if (ys1Var != null) {
                ys1Var.setFieldText("");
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
        if (view instanceof vd2) {
            ((vd2) view).setSlidingOffset(f);
        } else if (view instanceof pm1) {
            ((pm1) view).setWalletSlidingOffset(f);
        }
    }

    public final void Cd() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        r7 r7Var = this.w0;
        if (r7Var != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && we2.i(this.currentAccount, chat, this.r4) && (tL_forumTopic = this.r4) != null && !tL_forumTopic.closed) {
                i = 0;
            } else {
                i = 8;
            }
            r7Var.e(i);
        }
    }

    @Override
    public final void D(float f, int i) {
        if (i == 2 && f == 0.0f) {
            yo8 yo8Var = this.Kd;
            if (yo8Var != null) {
                this.m1.removeView(yo8Var);
                this.Kd = null;
            }
            ys1 ys1Var = this.a0;
            if (ys1Var != null) {
                ys1Var.n1();
            }
        }
    }

    public final void D4(defpackage.pa7 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.D4(pa7, boolean, boolean):void");
    }

    public final void D5() {
        int i;
        kw1 kw1Var = this.Ca;
        if (kw1Var != null) {
            kw1Var.D5();
        }
        int M = bm.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.m + ((int) s7(bm.M(7.0f)));
        kt1 kt1Var = this.D1;
        if (kt1Var != null) {
            i = bm.M(kt1Var.F * 35.0f);
        } else {
            i = 0;
        }
        int M2 = bm.M(U6() * 43.0f) + M + i;
        int M3 = bm.M(60.0f) + ((int) this.w.d());
        cv cvVar = this.a4;
        if (cvVar != null) {
            cvVar.setPadding(0, M2, 0, M3);
        }
        jk5 jk5Var = this.I1;
        if (jk5Var != null) {
            jk5Var.e.setPadding(0, M2, 0, M3);
            jk5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        kd kdVar = this.Z3;
        if (kdVar != null) {
            t02 t02Var = (t02) kdVar.b;
            t02Var.setFadeZoneTop(M2);
            t02Var.setFadeZoneBottom(M3);
        }
        bo4 bo4Var = this.r2;
        if (bo4Var != null) {
            bo4Var.setTranslationY(M2);
        }
        kbb kbbVar = this.s2;
        if (kbbVar != null) {
            kbbVar.a.setTranslationY(((M2 - M3) / 2.0f) + bm.M(32.0f));
        }
    }

    public final void D6() {
        ra7 ra7Var;
        bd7 bd7Var = this.y5;
        if (bd7Var != null) {
            gc(bd7Var);
            return;
        }
        TLRPC.WebPage webPage = this.Y5;
        if (webPage != null) {
            hc(true, webPage, false);
            return;
        }
        zv1 zv1Var = this.D5;
        pa7 pa7Var = this.F5;
        if (zv1Var != null) {
            fc(pa7Var, zv1Var);
        } else if (pa7Var != null && pa7Var != this.m4) {
            ec(pa7Var);
        } else {
            ta7 ta7Var = this.x5;
            if (ta7Var != null && (ra7Var = ta7Var.b) != null) {
                dc(ra7Var.e);
                return;
            }
            pa7 pa7Var2 = this.H5;
            if (pa7Var2 != null) {
                bc(true, null, pa7Var2, null, null, null, false, true);
            } else {
                hc(false, null, true);
            }
        }
    }

    public final void D7(boolean z) {
        bc(false, null, null, null, null, null, false, z);
    }

    public final void D8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                tL_messages_getHistory.peer = getMessagesController().j1(this.l6);
                tL_messages_getHistory.offset_date = this.O7 + 86400;
                tL_messages_getHistory.limit = 1;
                getConnectionsManager().sendRequest(tL_messages_getHistory, new km(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(kh6.M0(2131747862, null));
        }
    }

    public final void D9() {
        this.Aa = null;
        this.A0.setOnInterceptTouchListener(null);
        Jb(this.m1, true);
        zg2.e(this.currentAccount).a.clear();
    }

    public final void Da(wz5 wz5Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) wz5Var.H;
        ne2 ne2Var = new ne2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new i37(this, wz5Var, (byte) 12), getResourceProvider());
        ne2Var.e(this.l6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(ne2Var.f);
        wz5Var.G0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final tg2 Db(pa7 pa7Var) {
        if (pa7Var != null && !pa7Var.O3() && pa7Var.l4() && pa7Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(pa7Var.f1(), this.l6);
            pa7Var.I0 = true;
            if (pa7Var.P3() || (!pa7Var.g4() && !pa7Var.S4())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(pa7Var);
                dd(arrayList, true);
            }
            return new tg2(this, T, pa7Var, (byte) 14);
        }
        return null;
    }

    public final void Dc(pa7 pa7Var, boolean z) {
        TL_iv.RichMessage richMessage;
        if (pa7Var != null && getParentActivity() != null) {
            vf2 vf2Var = this.xa;
            if (vf2Var != null && vf2Var.d()) {
                this.xa.setHiddenByScroll(true);
            }
            if (this.k0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.o0) {
                    aVar.r(true);
                    this.a0.O1();
                }
            }
            TLRPC.Message message = pa7Var.k;
            if (message != null && (richMessage = message.rich_message) != null) {
                so9 so9Var = new so9(richMessage);
                so9Var.K = this;
                so9Var.r = pa7Var;
                presentFragment(so9Var);
                return;
            }
            this.X1.getAdapter().g0 = false;
            this.a0.setVisibility(0);
            bc(true, null, pa7Var, null, null, null, false, true);
            Qc(false);
            if (!z) {
                Z4();
            } else {
                this.y5 = bd7.b(pa7Var.k.suggested_post);
            }
            this.a0.F1(false, false, true);
            id(0, true);
            Id(false);
            if (!z && !pa7Var.r1 && !pa7.b4(pa7Var.k) && this.g4 != 9) {
                TLRPC.TL_messages_getMessageEditData tL_messages_getMessageEditData = new TLRPC.TL_messages_getMessageEditData();
                tL_messages_getMessageEditData.peer = getMessagesController().j1(this.l6);
                tL_messages_getMessageEditData.id = pa7Var.f1();
                this.G5 = getConnectionsManager().sendRequest(tL_messages_getMessageEditData, new jo1(this, (byte) 1));
                return;
            }
            ys1 ys1Var = this.a0;
            ny1 ny1Var = ys1Var.u2;
            if (ny1Var != null) {
                ny1Var.setEnabled(true);
                ys1Var.u2.h(false);
            }
        }
    }

    public final void Dd() {
        TLRPC.TL_forumTopic tL_forumTopic;
        cs1 cs1Var = this.p1;
        if (cs1Var != null && (tL_forumTopic = this.r4) != null) {
            cs1Var.setTitle(tL_forumTopic.title);
        }
        Ed();
    }

    @Override
    public final hva E() {
        return this.m1;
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
            ys1 ys1Var = this.a0;
            if (ys1Var != null) {
                ys1Var.X1(null, null, null);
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
        this.y1.setTranslationX((1.0f - f) * bm.M(80.0f));
        this.y1.setAlpha(f);
        f12 f12Var = this.y1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        f12Var.setVisibility(i);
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
                    this.v3.addListener(new lr1(this, (byte) 5));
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

    public final le2 E8(Context context) {
        ne2 ne2Var = new ne2(context, this.currentAccount, this.j0.getPopupLayout().getSwipeBack(), false, new es1(this), getResourceProvider());
        this.x1 = ne2Var;
        ne2Var.e(this.l6, c(), null);
        return this.x1.f;
    }

    public final void E9() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = xi7.s1(this.currentAccount).Z3;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = o21.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    sm1 sm1Var = new sm1(this, (byte) 12);
                    sm1 sm1Var2 = new sm1(this, (byte) 13);
                    Pattern pattern = dk.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String y2 = bm.y2(null, 2131624039);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new sj((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(uob.e(bm.M(320.0f), bm.M(127.17949f), y2)));
                    frameLayout.addView(view, k1f.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    de deVar = alertDialog$Builder.a;
                    deVar.W = frameLayout;
                    deVar.M0 = 0.3974359f;
                    deVar.S = kh6.M0(2131749319, null);
                    deVar.U = bm.V2(kh6.M0(2131749320, null));
                    alertDialog$Builder.j(kh6.M0(2131749321, null), sm1Var);
                    alertDialog$Builder.g(kh6.M0(2131752563, null), sm1Var2);
                    showDialog(deVar);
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
                showDialog(new xq2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new kw1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.p1.e(true, false);
                return;
            }
            e f0 = zs0.f0(this.currentAccount, j);
            if (f0 != null) {
                presentFragment(f0);
                return;
            }
            Bundle k = j07.k(j, "user_id");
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

    public final rn1 Eb(pa7 pa7Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (pa7Var != null && !pa7Var.O3() && pa7Var.l4()) {
            TLRPC.Message message = pa7Var.k;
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
                        getMessagesController().x3(this.l6, i2, pa7Var.k.random_id);
                        return null;
                    }
                    getMessagesController().y3(this.l6, pa7Var.f1(), null, i2, 0L, z2);
                    return null;
                }
                return new rn1(this, pa7Var, (byte) 7);
            }
        }
        return null;
    }

    public final void Ec() {
        bn4 bn4Var = this.L9;
        if (bn4Var != null && !bn4Var.c) {
            bn4Var.c(false);
            try {
                this.L9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Ed() {
        cs1 cs1Var;
        cs1 cs1Var2;
        if (bkc.w(this.f) && (cs1Var2 = this.p1) != null) {
            cs1Var2.getAvatarImageView().setVisibility(0);
            this.p1.b();
        } else if (this.r4 != null && (cs1Var = this.p1) != null) {
            cs1Var.getAvatarImageView().setVisibility(0);
            bs4.q(this.p1.getAvatarImageView(), this.r4, true, true, this.Da);
        }
    }

    @Override
    public final List F() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (we2.T(this.e)) {
            arrayList.add(new lo4(kh6.M0(2131751570, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = kh6.M0(2131751567, null);
                } else {
                    M0 = kh6.M0(2131751568, null);
                }
            } else {
                M0 = kh6.M0(2131751569, null);
            }
            arrayList.add(new lo4(kh6.a0(null, null, 2131751566, M0), new so1(this, (byte) 7)));
            arrayList.add(new lo4(kh6.M0(2131751565, null), new so1(this, (byte) 8)));
        }
        if (this.f == null) {
            arrayList.add(new lo4(kh6.M0(2131751575, null)));
            arrayList.add(new lo4(kh6.M0(2131751574, null), 0.0f, 255.0f, new pn("", (byte) 6)));
            arrayList.add(new lo4(kh6.M0(2131751573, null), 1.0f, 10.0f, new d30(this)));
        }
        return arrayList;
    }

    public final void F4(pa7 pa7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
        String M0 = kh6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        if (pa7Var.D == 3) {
            deVar.U = kh6.M0(2131747848, null);
        } else {
            deVar.U = kh6.a0("NoHandleAppInstalled", null, 2131747875, pa7Var.F0().mime_type);
        }
        showDialog(deVar);
    }

    public final void F5() {
        kw1 kw1Var = this.Ca;
        if (kw1Var != null) {
            kw1Var.F5();
        }
        float f = 0.0f;
        if (!this.ob) {
            f = bm.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float s7 = s7(bm.M(7.0f)) + f;
        if (this.g2 != null) {
            s7 += t7(t9c.a);
        }
        if (this.D1 != null) {
            s7 += bm.M(35.0f) * this.D1.F;
        }
        this.Z.setFadeZoneTop((int) ((U6() * bm.M(43.0f)) + s7));
    }

    public final void F6(CharSequence charSequence, ArrayList arrayList) {
        if (this.H5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            pa7 pa7Var = this.H5;
            if (!isEmpty) {
                pa7Var.y1 = charSequence;
                pa7Var.z1 = arrayList;
            } else if (pa7Var.G3()) {
                pa7 pa7Var2 = this.H5;
                pa7Var2.y1 = "";
                pa7Var2.z1 = new ArrayList();
            } else {
                ys1 ys1Var = this.a0;
                if (ys1Var != null) {
                    this.H5.y1 = ys1Var.getFieldText();
                    pa7 pa7Var3 = this.H5;
                    if (pa7Var3.y1 == null && !TextUtils.isEmpty(pa7Var3.k.message)) {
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
                    this.w3.addUpdateListener(new dn1(this, (byte) 0));
                    this.w3.addListener(new lr1(this, (byte) 7));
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
        if (xi7.s1(this.currentAccount).p2(this.l6, c(), null)) {
            Ad(true);
            bm.g3(new xz(this, (byte) 13), 150L);
            this.j0.U(null, null);
            if (getParentActivity() != null) {
                m41.z(this, 4, 0, this.Da).j();
                return;
            }
            return;
        }
        View view = this.t1.j;
        if (view instanceof c8) {
            ((c8) view).b();
        }
    }

    public final void F9(TLRPC.TL_game tL_game, pa7 pa7Var, String str, long j) {
        pc(tL_game, pa7Var, str, false, j);
        SharedPreferences.Editor edit = xi7.s1(this.currentAccount).Z3.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Fa(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = qfa.q(1, str);
            PhotoViewer.r0().T1(null, this, this.Da);
            ArrayList arrayList = new ArrayList();
            hu6 hu6Var = new hu6(0, str, 0, true, 0, 0);
            hu6Var.a = charSequence;
            arrayList.add(hu6Var);
            if (PhotoViewer.r0().V0()) {
                PhotoViewer.r0().B(false, false);
            }
            PhotoViewer.r0().o1(arrayList, 0, 0, false, new eu1(this, q, arrayList), this);
            return;
        }
        F6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.l6;
        pa7 pa7Var = this.F5;
        pa7 pa7Var2 = this.m4;
        qfa.a0(0, 0, j, 0L, 0L, j7(), accountInstance, this.D5, pa7Var, pa7Var2, this.H5, this.y5, X6(), null, null, str, null, null, null, null, true, false, false);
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
                    mf4.g(e, true);
                }
            }
            if (!o21.b) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(uri);
                arrayList4 = arrayList5;
            } else {
                String U0 = bm.U0(uri);
                if (U0 == null) {
                    String uri3 = uri.toString();
                    String q = MediaController.q(-1L, uri, "file");
                    if (q == null) {
                        Vb();
                    } else {
                        str = uri3;
                        U0 = q;
                    }
                } else {
                    str = U0;
                }
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    arrayList3 = new ArrayList();
                }
                ArrayList arrayList6 = arrayList2;
                ArrayList arrayList7 = arrayList3;
                arrayList6.add(U0);
                arrayList7.add(str);
                arrayList2 = arrayList6;
                arrayList3 = arrayList7;
            }
        }
        if (arrayList2 == null && arrayList4 == null) {
            return;
        }
        G6();
        qfa.U(i, this.l6, 0L, 0L, 0L, getAccountInstance(), this.D5, null, this.F5, this.m4, this.H5, null, null, X6(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        D7(false);
    }

    public final void Fc() {
        long j;
        xz xzVar = this.n8;
        if (xzVar != null) {
            bm.r(xzVar);
        }
        xz xzVar2 = new xz(this, (byte) 7);
        this.n8 = xzVar2;
        if (this.i8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        bm.g3(xzVar2, j);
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
                i2 = bm.M(48.0f);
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

    @Override
    public final boolean G() {
        return false;
    }

    public final void G4() {
        long j;
        ze2 ze2Var = this.oa;
        if (ze2Var != null) {
            if (this.x4) {
                if (ze2Var.I != null) {
                    if (getParentLayout() != null) {
                        ne0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.r4, this.l6, this.Ua, this.Ta);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.oa.I;
                    long j2 = this.l6;
                    int i = this.Ta;
                    int i2 = this.Ua;
                    if (getParentLayout() != null) {
                        ne0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.oa.a);
                    bundle.putInt("dialog_filter_id", this.oa.b);
                    bundle.putBoolean("pulled", true);
                    kw1 h = bs4.h(this, -this.l6, this.oa.I, 0, bundle);
                    h.qa = true;
                    Td = true;
                    presentFragment(h, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = ze2Var.H;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                B4();
                ze2 ze2Var2 = this.oa;
                TLRPC.Chat chat3 = ze2Var2.H;
                long j4 = ze2Var2.a0;
                int i3 = ze2Var2.a;
                int i4 = ze2Var2.b;
                if (getParentLayout() != null) {
                    ne0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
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
                xi7.s1(this.currentAccount).Z3.edit().remove("diditem" + this.oa.a0).apply();
                kw1 kw1Var = new kw1(bundle2);
                ArrayList arrayList = this.Zb;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.Zb;
                    kw1Var.Zb = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                kw1Var.qa = true;
                Td = true;
                presentFragment(kw1Var, true);
            }
        }
    }

    public final void G5() {
        if (this.b1 != null) {
            this.b1.setPadding(bm.M(7.0f) + ((int) ((1.0f - U6()) * (1.0f - this.Dd.e) * n7())), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        }
    }

    public final void G6() {
        CharSequence charSequence;
        ys1 ys1Var = this.a0;
        if (ys1Var != null) {
            charSequence = ys1Var.getFieldText();
        } else {
            charSequence = null;
        }
        F6(charSequence, null);
    }

    public final void G7(boolean z) {
        if (!z) {
            yl5 yl5Var = this.B2;
            if (yl5Var != null) {
                yl5Var.f(true);
            }
            yl5 yl5Var2 = this.v2;
            if (yl5Var2 != null) {
                yl5Var2.f(true);
            }
            yl5 yl5Var3 = this.x2;
            if (yl5Var3 != null) {
                yl5Var3.f(true);
            }
        }
        yl5 yl5Var4 = this.A2;
        if (yl5Var4 != null) {
            yl5Var4.f(true);
        }
        yl5 yl5Var5 = this.z2;
        if (yl5Var5 != null) {
            yl5Var5.f(true);
        }
        yl5 yl5Var6 = this.I2;
        if (yl5Var6 != null) {
            yl5Var6.f(true);
        }
        yl5 yl5Var7 = this.J2;
        if (yl5Var7 != null) {
            yl5Var7.f(true);
        }
        yl5 yl5Var8 = this.C2;
        if (yl5Var8 != null) {
            yl5Var8.f(true);
        }
        yl5 yl5Var9 = this.D2;
        if (yl5Var9 != null) {
            yl5Var9.f(true);
        }
        pvc pvcVar = this.K2;
        if (pvcVar != null) {
            pvcVar.f(true);
        }
        yl5 yl5Var10 = this.Y0;
        if (yl5Var10 != null) {
            yl5Var10.f(true);
        }
        yl5 yl5Var11 = this.a1;
        if (yl5Var11 != null) {
            yl5Var11.f(true);
        }
        yl5 yl5Var12 = this.Z0;
        if (yl5Var12 != null) {
            yl5Var12.f(true);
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

    public final void Gb(pa7 pa7Var, vd2 vd2Var, int i, boolean z) {
        boolean z2;
        ka7 u7 = u7(pa7Var);
        boolean z3 = false;
        if (u7 != null) {
            ArrayList arrayList = u7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.o6[i].indexOfKey(((pa7) arrayList.get(i2)).f1()) < 0) {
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
        vd2Var.setDrawSelectionBackground(z2);
        if (u7 == null) {
            z3 = true;
        }
        vd2Var.l3(true, z3, z);
    }

    public final void Gc(int i) {
        int i2;
        boolean z;
        if (!this.ob && (i2 = i - this.D0.K) >= 0) {
            ArrayList arrayList = this.M6;
            if (i2 < arrayList.size()) {
                pa7 pa7Var = (pa7) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.o6;
                if (sparseArrayArr[0].get(pa7Var.f1(), null) == null && sparseArrayArr[1].get(pa7Var.f1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (pa7) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (pa7) sparseArrayArr[1].valueAt(i4));
                }
                hf9 hf9Var = this.A0;
                ?? obj = new Object();
                obj.d = this;
                obj.b = z;
                obj.c = sparseArray;
                if (!hf9Var.c2) {
                    hf9Var.l2 = new int[2];
                    hf9Var.v1(hf9Var, true);
                    hf9Var.g2 = obj;
                    hf9Var.c2 = true;
                    hf9Var.f2 = i;
                    hf9Var.e2 = i;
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

    public final void H4(boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.H4(boolean, boolean):void");
    }

    public final void H5() {
        float f = this.V9;
        kt1 kt1Var = this.D1;
        if (kt1Var != null) {
            kt1Var.setTranslationY(f);
            f += bm.M(35.0f) * this.D1.F;
        }
        vs1 vs1Var = this.E1;
        if (vs1Var != null) {
            vs1Var.setTranslationY(f);
        }
        float U6 = (U6() * bm.M(43.0f)) + f;
        x9c x9cVar = this.g2;
        t9c t9cVar = t9c.a;
        if (x9cVar != null) {
            x9cVar.setSideMenuBackgroundMarginTop((U6() * s7(bm.M(7.0f))) + U6);
            float t7 = t7(t9cVar);
            float a = iue.a(this.Dd.e);
            float U62 = U6();
            U6 += iue.a(Math.min(r2f.a(iue.a(a), 0.0f, 1.0f), r2f.a(iue.a(U62), 0.0f, 1.0f))) * t7;
        }
        g12 g12Var = this.b1;
        if (g12Var != null) {
            g12Var.setTranslationY((U6 - bm.M(5.0f)) - (U6() * t7(t9cVar)));
        }
    }

    public final void H6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.s8 != null && !we2.r0(chat) && !this.e.creator) {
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
        pm1 pm1Var = this.o3;
        if (pm1Var != null && pm1Var.getTag() != null) {
            this.o3.setTag(null);
            pm1 pm1Var2 = this.o3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new zm1(this, pm1Var2, (byte) 1));
            ofFloat.addListener(new v5(this, pm1Var2, (byte) 8));
            ofFloat.setDuration(150L);
            this.ac = ofFloat;
            ofFloat.start();
        }
    }

    public final void H8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        qfa.B(this.currentAccount).t0(tL_document, str, this.l6, this.F5, this.m4, null, this.D5, null, z, i, 0, false, obj, X6(), 0L, j7(), this.y5);
    }

    public final void H9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.l6;
        iw1 iw1Var = this.Da;
        int i4 = xb2.M;
        vy0 vy0Var = new vy0(1, (iwb) iw1Var, (Context) parentActivity, false);
        vy0Var.I(nwb.h5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624079, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(80.0f);
        int i5 = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.w0(i5, iw1Var));
        hxb M2 = lxb.M(i5);
        imageView.setBackground(K);
        lxb.j(imageView, K, M2, null, iw1Var);
        linearLayout.addView((View) imageView, k1f.t(80, 80, 1, 0, 16, 0, 16));
        boolean N3 = xi7.s1(i3).N3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        int i6 = nwb.j5;
        lxb.X(textView, i6, iw1Var);
        textView.setTextSize(1, 20.0f);
        if (N3) {
            i = 2131746704;
        } else {
            i = 2131746705;
        }
        textView.setText(kh6.M0(i, null));
        linearLayout.addView(textView, k1f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        lxb.X(textView2, i6, iw1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = bkc.k(xi7.s1(i3).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (N3) {
            i2 = 2131746702;
        } else {
            i2 = 2131746703;
        }
        op9.r(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, k1f.t(-1, -2, 1, 12, 9, 12, 19));
        if (!N3) {
            ps8 ps8Var = new ps8(iw1Var, parentActivity, true);
            ps8Var.setOnClickListener(new lh(vy0Var, (byte) 4));
            ps8Var.c(kh6.M0(2131746706, null), false, false);
            linearLayout.addView(ps8Var, k1f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        vy0Var.N = linearLayout;
        vy0Var.show();
    }

    public final void Ha(long j, boolean z) {
        if (this.g2 != null && bkc.w(this.f)) {
            this.g2.setAllTopicsHidden(true);
        }
        this.e6.put(j, 1);
        i6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 0, new hp1(this, j, z), new fp0(this, j, (byte) 2));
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
        dt1 dt1Var = this.E0;
        if (z) {
            t63 t63Var = t63.h;
            dt1Var.O = (short) 320;
            dt1Var.P = t63Var;
            dt1Var.Q = 12.0f;
            dt1Var.setRollChangedWords(!"add_chats".equals(str));
            dt1 dt1Var2 = this.E0;
            if ("add_chats".equals(this.xb)) {
                f = 0.6f;
            } else {
                f = 1.0f;
            }
            dt1Var2.setReplaceOutEnd(f);
            this.E0.a(spannableStringBuilder, true);
            this.E0.setRollChangedWords(false);
            return;
        }
        dt1Var.setText(spannableStringBuilder);
    }

    public final void Hc() {
        bm.e0(this.A0, new va((byte) 2, this, R7()));
    }

    public final void Hd(hlc hlcVar) {
        int i;
        int i2;
        hs1 hs1Var = this.A0;
        if (hs1Var != null) {
            if (!this.R4 && this.c8 != null) {
                int childCount = hs1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i3);
                    if (childAt instanceof vd2) {
                        pa7 messageObject = ((vd2) childAt).getMessageObject();
                        pa7 pa7Var = this.c8;
                        if (messageObject == pa7Var) {
                            ArrayList arrayList = this.M6;
                            if (arrayList.indexOf(pa7Var) >= 0) {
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
            ys1 ys1Var = this.a0;
            if (ys1Var != null) {
                ys1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.A0.getChildAt(i4);
                if (childAt2 instanceof vd2) {
                    vd2 vd2Var = (vd2) childAt2;
                    pa7 messageObject2 = vd2Var.getMessageObject();
                    if (((Boolean) hlcVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        vd2Var.w3(messageObject2, vd2Var.getCurrentMessagesGroup(), vd2Var.I2(), vd2Var.J2(), vd2Var.A2(), vd2Var.E2());
                        tu1 tu1Var = this.D0;
                        this.A0.getClass();
                        tu1Var.L(RecyclerView.S(vd2Var));
                    }
                }
            }
            if (i != -1) {
                this.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final void I(final hu6 hu6Var, final gnc gncVar, final boolean z, final int i, final boolean z2, long j) {
        if (hu6Var == null) {
            return;
        }
        this.Ad.a(false, true);
        pa7 pa7Var = this.H5;
        if (pa7Var != null && pa7Var.q5() && !we2.z(this.currentAccount, 24, pa7.B0(this.H5.k))) {
            bd7 bd7Var = this.y5;
            if (bd7Var == null) {
                bd7Var = bd7.b(this.H5.k.suggested_post);
            }
            if (!s5b.R(this.currentAccount, bd7Var.a)) {
                xc(bd7Var);
                return;
            }
        }
        if (gncVar != null && gncVar.s) {
            sn1 sn1Var = new sn1(this, (byte) 16);
            this.I7 = sn1Var;
            bm.g3(sn1Var, 3000L);
        }
        F6(hu6Var.a, hu6Var.n);
        dk.Y(this.currentAccount, a(), 1, new glc() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                kw1 kw1Var = kw1.this;
                pa7 pa7Var2 = kw1Var.H5;
                hu6 hu6Var2 = hu6Var;
                gnc gncVar2 = gncVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (pa7Var2 != null && pa7Var2.q5()) {
                    bd7 bd7Var2 = kw1Var.y5;
                    if (bd7Var2 == null) {
                        bd7Var2 = bd7.b(kw1Var.H5.k.suggested_post);
                    }
                    bd7 bd7Var3 = bd7Var2;
                    if (hu6Var2.b) {
                        k5 accountInstance = kw1Var.getAccountInstance();
                        String str = hu6Var2.I;
                        String str2 = hu6Var2.g;
                        TLRPC.Photo photo = hu6Var2.e;
                        long j2 = kw1Var.l6;
                        pa7 pa7Var3 = kw1Var.H5;
                        pa7 pa7Var4 = kw1Var.m4;
                        zv1 zv1Var = kw1Var.D5;
                        ArrayList arrayList = hu6Var2.n;
                        int i3 = hu6Var2.x;
                        boolean z5 = hu6Var2.M;
                        CharSequence charSequence = hu6Var2.a;
                        qfa.a0(i3, i2, j2, hu6Var2.y, l.longValue(), kw1Var.j7(), accountInstance, zv1Var, pa7Var3, pa7Var4, null, bd7Var3, kw1Var.X6(), gncVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (hu6Var2.h != null) {
                        qfa.Y(kw1Var.getAccountInstance(), hu6Var2.h, hu6Var2.c, null, kw1Var.l6, kw1Var.H5, kw1Var.m4, kw1Var.D5, hu6Var2.n, hu6Var2.r, null, hu6Var2.x, null, gncVar2, z3, i2, z4, hu6Var2.a, kw1Var.X6(), hu6Var2.y, l.longValue(), kw1Var.j7(), bd7Var3);
                    } else if (hu6Var2.I != null) {
                        qfa.Y(kw1Var.getAccountInstance(), hu6Var2.I, hu6Var2.c, null, kw1Var.l6, kw1Var.H5, kw1Var.m4, kw1Var.D5, hu6Var2.n, hu6Var2.r, null, hu6Var2.x, null, gncVar2, z3, i2, z4, hu6Var2.a, kw1Var.X6(), hu6Var2.y, l.longValue(), kw1Var.j7(), bd7Var3);
                    }
                } else if (hu6Var2.b) {
                    k5 accountInstance2 = kw1Var.getAccountInstance();
                    String str3 = hu6Var2.I;
                    String str4 = hu6Var2.g;
                    TLRPC.Photo photo2 = hu6Var2.e;
                    long j3 = kw1Var.l6;
                    pa7 pa7Var5 = kw1Var.F5;
                    pa7 pa7Var6 = kw1Var.m4;
                    zv1 zv1Var2 = kw1Var.D5;
                    ArrayList arrayList2 = hu6Var2.n;
                    int i4 = hu6Var2.x;
                    pa7 pa7Var7 = kw1Var.H5;
                    boolean z6 = hu6Var2.M;
                    CharSequence charSequence2 = hu6Var2.a;
                    qfa.a0(i4, i2, j3, hu6Var2.y, l.longValue(), kw1Var.j7(), accountInstance2, zv1Var2, pa7Var5, pa7Var6, pa7Var7, kw1Var.y5, kw1Var.X6(), gncVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (hu6Var2.h != null) {
                    qfa.Y(kw1Var.getAccountInstance(), hu6Var2.h, hu6Var2.c, null, kw1Var.l6, kw1Var.F5, kw1Var.m4, kw1Var.D5, hu6Var2.n, hu6Var2.r, null, hu6Var2.x, kw1Var.H5, gncVar2, z3, i2, z4, hu6Var2.a, kw1Var.X6(), hu6Var2.y, l.longValue(), kw1Var.j7(), kw1Var.y5);
                } else if (hu6Var2.I != null) {
                    qfa.Y(kw1Var.getAccountInstance(), hu6Var2.I, hu6Var2.c, null, kw1Var.l6, kw1Var.F5, kw1Var.m4, kw1Var.D5, hu6Var2.n, hu6Var2.r, null, hu6Var2.x, kw1Var.H5, gncVar2, z3, i2, z4, hu6Var2.a, kw1Var.X6(), hu6Var2.y, l.longValue(), kw1Var.j7(), kw1Var.y5);
                }
                kw1Var.E4();
            }
        }, j);
    }

    public final boolean I4() {
        if (!we2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!bkc.w(user) || !user.bot_forum_sidebar) {
                if (!bkc.w(this.f) && !we2.a(this.e)) {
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
        pa7 pa7Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.N6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            wn6 wn6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= size) {
                    break;
                }
                pa7 pa7Var2 = (pa7) sparseArray.valueAt(i3);
                if (pa7Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(pa7Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = pa7Var2.C.k.fwd_from) != null && pa7.C1(messageFwdHeader.saved_from_peer) == this.l6 && (i = pa7Var2.C.k.fwd_from.channel_post) != 0 && (pa7Var = (pa7) this.G6[i2].get(i)) != null && (messageReplies = pa7Var.k.replies) != null) {
                        messageReplies.replies++;
                        pa7Var.k1 = true;
                        TLRPC.Message message = pa7Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (pa7.C1(pa7Var.k.replies.recent_repliers.get(i4)) == pa7.C1(peer)) {
                                pa7Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        pa7Var.k.replies.recent_repliers.add(i2, peer);
                        if (!pa7Var2.O3()) {
                            pa7Var.k.replies.max_id = pa7Var2.f1();
                        }
                        ml7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int f1 = pa7Var.f1();
                        TLRPC.MessageReplies messageReplies2 = pa7Var.k.replies;
                        messagesStorage.a.b(new ij7(messagesStorage, f1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (pa7Var.A2()) {
                            ka7 ka7Var = (ka7) this.P6.f(pa7Var.d1());
                            if (ka7Var != null) {
                                ArrayList arrayList4 = ka7Var.d;
                                if (wn6Var == null) {
                                    wn6Var = new wn6();
                                }
                                wn6Var.k(ka7Var.a, ka7Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((pa7) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.D0 != null && (indexOf = arrayList.indexOf(pa7Var)) >= 0) {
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
                if (wn6Var != null) {
                    int m = wn6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        ka7 ka7Var2 = (ka7) wn6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((pa7) k10.g(1, ka7Var2.d));
                        if (indexOf2 >= 0) {
                            tu1 tu1Var = this.D0;
                            if (!tu1Var.O) {
                                tu1Var.m(indexOf2 + tu1Var.K, ka7Var2.d.size());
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

    public final void I6(defpackage.pa7 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.I6(pa7, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final boolean I7(boolean z) {
        wt1 wt1Var;
        wt1 wt1Var2 = this.M2;
        if (wt1Var2 == null || wt1Var2.getTag() != null) {
            return false;
        }
        g12 g12Var = this.b1;
        if (g12Var != null && (wt1Var = this.M2) != null) {
            g12Var.j(wt1Var, false, z);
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
        bn bnVar;
        TLRPC.User user;
        char c;
        bt1 bt1Var;
        bt1 bt1Var2;
        if (i != 0) {
            k77 adapter = this.X1.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.X1.getAdapter().J(i2);
            int i3 = this.X1.getAdapter().Y;
            int i4 = this.X1.getAdapter().Z;
            if (this.X1.getAdapter().G != null && i2 == 1) {
                this.a0.x1(i3, i4, this.X1.getAdapter().G + "@" + we2.K(this.e, false) + " ", false);
            } else if (this.X1.getAdapter().G != null && i2 == 0) {
                this.a0.x1(i3, i4, k10.k(new StringBuilder(), this.X1.getAdapter().G, " "), false);
            } else if (J instanceof h99) {
                if (!getUserConfig().p()) {
                    showDialog(new ys8(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                h99 h99Var = (h99) J;
                dk.X(this.currentAccount, this.l6, Math.max(1, h99Var.a()), new y0(this, h99Var, (byte) 19));
            } else {
                la7 la7Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.g4 != 0 || !q5(view)) {
                        if (view instanceof fbb) {
                            la7Var = ((fbb) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        dk.X(this.currentAccount, a(), 1, new qv0(this, tL_document, pa7.U(tL_document), this.X1.getAdapter().L(i2), la7Var, (byte) 4));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.C3 && (bt1Var2 = this.g3) != null && bt1Var2.getVisibility() == 0) {
                        vb(chat, null);
                        return;
                    }
                    String K = we2.K(chat, false);
                    if (K != null) {
                        this.a0.x1(i3, i4, bh4.y("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.C3 && (bt1Var = this.g3) != null && bt1Var.getVisibility() == 0) {
                        vb(null, user2);
                    } else if (bkc.p(user2) != null) {
                        this.a0.x1(i3, i4, "@" + bkc.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(bh4.o(bkc.k(user2, false), " "));
                        spannableString.setSpan(new zgc(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.a0.x1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof h77) {
                    if (this.X1.getAdapter().K != null && this.g4 != 1) {
                        h77 h77Var = (h77) J;
                        ofa b = ofa.b(h77Var.a, this.l6, this.F5, this.m4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = X6();
                        b.X = h77Var.b;
                        b.R = j7();
                        b.T = this.y5;
                        getSendMessagesHelper().q0(b);
                        this.a0.setFieldText("");
                        D7(false);
                    }
                } else if (J instanceof String) {
                    if (this.X1.getAdapter().K != null) {
                        if (this.g4 == 1) {
                            dk.I(getParentActivity(), this.l6, new q11(this, (String) J, (byte) 12), this.Da);
                            return;
                        } else if (!q5(view)) {
                            dk.X(this.currentAccount, this.l6, 1, new y0(this, (String) J, (byte) 20));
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
                                    String M0 = kh6.M0(2131745260, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    if (c == 1) {
                                        deVar.U = kh6.M0(2131750429, null);
                                    } else {
                                        deVar.U = kh6.M0(2131748841, null);
                                    }
                                    alertDialog$Builder.g(kh6.M0(2131747497, null), null);
                                    showDialog(deVar);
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
                            dk.X(this.currentAccount, a(), 1, new y0(this, botInlineResult, (byte) 21));
                        }
                    }
                } else if (J instanceof TLRPC.TL_inlineBotWebView) {
                    hk1 hk1Var = new hk1(this, (TLRPC.TL_inlineBotWebView) J, (byte) 8);
                    if (this.dc) {
                        hk1Var.run();
                    } else {
                        l6d.a(getParentActivity(), new y0(this, hk1Var, (byte) 24), null);
                    }
                } else if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = (TLRPC.TL_inlineBotSwitchPM) J;
                    qs1 qs1Var = this.X1;
                    if (qs1Var != null && (user = qs1Var.getAdapter().x0) != null) {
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
                            presentFragment(new kw1(bundle));
                        }
                    }
                } else if (J instanceof zx6) {
                    String str = ((zx6) J).a;
                    ys1 ys1Var = this.a0;
                    ys1Var.a0();
                    ys1Var.V0.d(str);
                    if (str != null && str.startsWith("animated_")) {
                        try {
                            try {
                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                mf4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = qm.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(pa7.U(e2));
                            if (e2 != null) {
                                bnVar = new bn(e2, fontMetricsInt);
                            } else {
                                bnVar = new bn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(bnVar, 0, spannableString2.length(), 33);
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
        if (s5b.v(this.currentAccount, false).m().amount < j) {
            new m7b(getParentActivity(), getResourceProvider(), j, 13, gi3.s(a()), new so1(this, (byte) 6), a()).show();
        } else {
            new o7b(getParentActivity(), this.resourceProvider).show();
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
            qxb c = qxb.c(chatTheme);
            zg2 e = zg2.e(this.currentAccount);
            e.q(this.l6, qxb.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                r14 g = e.g(c);
                if (g == null) {
                    g = new r14(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.k();
                    g.m(this.currentAccount);
                }
                r14 r14Var = g;
                iw1 iw1Var = this.Da;
                TLRPC.WallPaper wallPaper = iw1Var.g;
                if (this.h6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                iw1Var.r(r14Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                sm1 sm1Var = new sm1(this, (byte) 21);
                String str = c.b;
                if (c.b()) {
                    sm1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    r14 r14Var2 = (r14) e.e.get(str);
                    if (r14Var2 != null) {
                        r14Var2.k();
                        sm1Var.onComplete(r14Var2);
                    } else {
                        sm1Var.onComplete(null);
                    }
                } else {
                    e.o(new xg2(c, sm1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.l6);
            iw1 iw1Var2 = this.Da;
            r14 r14Var3 = iw1Var2.f;
            if (this.h6 != 0) {
                z = true;
            } else {
                z = false;
            }
            iw1Var2.r(r14Var3, c2, z, null, false);
        }
    }

    public final void Ic(boolean z) {
        if (!getMessagesController().p2(this.l6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.l6, c(), true);
                return;
            }
            vy0 C = dk.C(this.l6, c(), this.Da, this);
            boolean X7 = X7();
            C.g0 = X7;
            C.h = X7;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.l6, c(), false);
        if (!z) {
            m41.z(this, 4, 0, this.Da).j();
        }
    }

    public final void Id(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.Id(boolean):void");
    }

    public final int J4(int i) {
        pa7 messageObject;
        int i2;
        int height = this.A0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View Z0 = this.A0.Z0(i);
            if (Z0 == null) {
                break;
            }
            if (Z0 instanceof vd2) {
                vd2 vd2Var = (vd2) Z0;
                messageObject = vd2Var.getMessageObject();
                i2 = vd2Var.getAdditionalPaddingHeight();
            } else if (Z0 instanceof pm1) {
                messageObject = ((pm1) Z0).getMessageObject();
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
            ks1 ks1Var = this.C0;
            if (ks1Var != null) {
                ks1Var.G = true;
            }
        }
        this.M6.clear();
        this.J6.clear();
        this.K6.clear();
        this.z6.clear();
        this.P6.b();
        this.y4 = false;
        tu1 tu1Var = this.D0;
        if (tu1Var != null) {
            if (tu1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            tc(z2);
        }
        hs1 hs1Var = this.A0;
        if (hs1Var != null) {
            hs1Var.setEmptyView(null);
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
        tu1 tu1Var2 = this.D0;
        if (tu1Var2 != null && !tu1Var2.O) {
            tu1Var2.J(false);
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
            pa7 pa7Var = (pa7) arrayList3.get(i12);
            Integer num = pa7Var.a3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = pa7Var.D;
                if (i16 == 0) {
                    int Y5 = pa7Var.Y5();
                    if ((pa7.o1(pa7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (pa7.o1(pa7Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = bm.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = Y5 + i11;
                    if (pa7Var.e4()) {
                        i10 = bm.M(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = bm.a1(z);
                    } else if (i16 == 2) {
                        i10 = bm.M(72.0f);
                    } else if (i16 == 12) {
                        i10 = bm.M(71.0f);
                    } else if (i16 == 9) {
                        i10 = bm.M(100.0f);
                    } else if (i16 == 4) {
                        i10 = bm.M(114.0f);
                    } else if (i16 == 14) {
                        i10 = bm.M(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = bm.M(234.0f);
                                } else if (i16 == 5) {
                                    i10 = bm.u;
                                } else if (i16 == 19) {
                                    i6 = bm.M(30.0f) + pa7Var.Y5();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (bm.R1()) {
                                        min = bm.R0() * 0.7f;
                                    } else {
                                        Point point = bm.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int M2 = bm.M(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > bm.a1(z2)) {
                                        i17 = bm.a1(z2);
                                    }
                                    if (M2 > bm.a1(z2)) {
                                        M2 = bm.a1(z2);
                                    }
                                    ArrayList arrayList8 = pa7Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) pa7Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = bm.M(100.0f);
                                        }
                                        if (i18 <= M2) {
                                            if (i18 < bm.M(120.0f)) {
                                                M2 = bm.M(120.0f);
                                            } else {
                                                M2 = i18;
                                            }
                                        }
                                    }
                                    i6 = bm.M(14.0f) + M2;
                                } else {
                                    i4 = i13;
                                    Point point2 = bm.q;
                                    float f2 = point2.y * 0.4f;
                                    if (bm.R1()) {
                                        i7 = bm.R0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document F0 = pa7Var.F0();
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
                                        i9 = bm.M(100.0f) + i8;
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
                                    i6 = bm.M(14.0f) + i8;
                                    pa7Var.a3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                M = bm.M(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            M = bm.M(30.0f);
                        }
                        i6 = M;
                        pa7Var.a3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                pa7Var.a3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (pa7Var.r4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (pa7Var.B2()) {
                if (!hashSet.contains(Long.valueOf(pa7Var.d1()))) {
                    hashSet.add(Long.valueOf(pa7Var.d1()));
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
            pa7 pa7Var2 = (pa7) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (pa7Var2.B2()) {
                if (!hashSet.contains(Long.valueOf(pa7Var2.d1()))) {
                    hashSet.add(Long.valueOf(pa7Var2.d1()));
                }
                if (pa7Var2.r4() && !pa7Var2.B2() && pa7Var2 != this.c8) {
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
                        if (Math.abs(i24 - indexOf) > this.Hc + 1 && Math.abs(i25 - i3) > this.Hc + 1 && Math.abs(i26 - (i15 + i30)) > bm.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Hc + 1 && Math.abs(i28 - i3) > this.Hc + 1 && Math.abs(i27 - i15) > bm.q.y)) {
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
            if (pa7Var2.r4()) {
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
            pa7 pa7Var3 = (pa7) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!pa7Var3.B2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(pa7Var3.d1()))) {
                hashSet.add(Long.valueOf(pa7Var3.d1()));
                i32++;
            }
            if (!pa7Var3.r4() && !pa7Var3.B2() && pa7Var3 != this.c8) {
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
                    if (Math.abs(i39 - i34) >= this.Hc + 1 && Math.abs(i40 - i32) >= this.Hc + 1 && Math.abs(i41 - (intValue3 + i33)) > bm.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Hc + 1 && Math.abs(i38 - i32) >= this.Hc + 1 && Math.abs(i37 - i33) > bm.q.y)) {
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
        qt1 qt1Var = this.Vb;
        if (qt1Var == null) {
            return;
        }
        this.Vb = null;
        qt1Var.b();
        if (qt1Var.getReactionsWindow() != null && qt1Var.getReactionsWindow().a != null) {
            qt1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        qt1Var.animate().alpha(0.01f).translationY(-bm.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new hk1(this, qt1Var, (byte) 20)).setDuration(180L).start();
    }

    public final void J8(int i) {
        if (this.g4 == 7) {
            Object E = this.b4.E(i);
            if (i == 0) {
                this.b4.getClass();
            }
            if (E instanceof pa7) {
                ua((pa7) E);
            }
        } else if (this.F3 != null) {
            if (i >= 0 && i < getMediaDataController().Z0.size()) {
                pa7 pa7Var = (pa7) getMediaDataController().Z0.get(i);
                this.G3 = false;
                Lb(false, true, false);
                dy6 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.Z0.size()) {
                        mediaDataController.f1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                pd(getMediaDataController().e0(), getMediaDataController().f1, getMediaDataController().k0());
                bm.f3(new rn1(this, pa7Var, (byte) 1));
            }
        } else {
            dy6 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.Z0;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.f1 = i;
                pa7 pa7Var2 = (pa7) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(dv7.J0, Integer.valueOf(i2), Integer.valueOf(pa7Var2.f1()), Integer.valueOf(mediaDataController2.e0()), Long.valueOf(pa7.B0(pa7Var2.k)), Integer.valueOf(mediaDataController2.f1), Integer.valueOf(mediaDataController2.k0()), Boolean.TRUE);
            }
            oc(false);
        }
    }

    public final void J9(long j) {
        if (s5b.v(this.currentAccount, false).m().amount < j) {
            new m7b(getParentActivity(), getResourceProvider(), j, 13, gi3.s(a()), new so1(this, (byte) 6), a()).show();
        } else {
            new o7b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ja() {
        vd2 vd2Var;
        this.Bd.a(false, true);
        yo8 yo8Var = this.Kd;
        if (yo8Var != null && (vd2Var = yo8Var.n) != null && vd2Var.getDelegate() != null) {
            yo8Var.n.getDelegate().o1(yo8Var.n, false);
        }
        ys1 ys1Var = this.a0;
        if (ys1Var != null) {
            ys1Var.F1(true, true, false);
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
        ys1 ys1Var = this.a0;
        float f4 = 0.0f;
        if (ys1Var != null) {
            if (z) {
                f = ys1Var.O7;
            } else {
                f = ys1Var.N7;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, bm.M(44.0f));
        float M = bm.M(44.0f);
        nn0 nn0Var = this.Bd;
        duf dufVar = this.Gd;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(dufVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(dufVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (nn0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) dufVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = nn0Var.e;
            f3 = f5;
        }
        if (!this.ob && !isInPreviewMode()) {
            return bm.U1(Math.max(bm.U1(M, max, f3) * f2, bm.M(44.0f)), -bm.M(7.0f), f4);
        }
        return bm.U1(M, max, f3) * f2;
    }

    public final void K5(boolean z, TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong) {
        TLRPC.User user;
        int[] iArr = this.R6;
        if (z) {
            if (o21.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.Z6);
                sb.append(" minMessage=");
                sb.append(iArr[0]);
                sb.append(" topMessage=");
                k10.q(tL_updates_channelDifferenceTooLong.dialog.top_message, sb);
            }
            TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
            int i = dialog.top_message;
            int i2 = iArr[0];
            if (i > i2) {
                this.W7 = Math.max(i2 + 1, dialog.read_inbox_max_id);
            }
            this.W6[0] = false;
            this.X6 = false;
            tu1 tu1Var = this.D0;
            if (tu1Var != null && tu1Var.G < 0) {
                tu1Var.i(0);
            }
            TLRPC.Dialog dialog2 = tL_updates_channelDifferenceTooLong.dialog;
            int i3 = dialog2.unread_count;
            this.B6 = i3;
            this.D6 = dialog2.unread_mentions_count;
            if (this.C6 != i3) {
                f12 f12Var = this.y1;
                if (f12Var != null) {
                    f12Var.c(1, i3, this.f6);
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
                    f12 f12Var2 = this.y1;
                    if (f12Var2 != null) {
                        f12Var2.c(2, i5, true);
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
            ys1 ys1Var = this.a0;
            if (ys1Var != null) {
                ys1Var.J1(null, true, false);
            }
        }
        if (this.R != null) {
            tc(false);
            U5(false);
            this.A0.setEmptyView(this.f1);
        }
        tu1 tu1Var2 = this.D0;
        if (tu1Var2 != null) {
            tu1Var2.J(false);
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
        e41 e41Var = this.P3;
        if (e41Var != null) {
            e41Var.c(0L, false);
        }
        vt1 vt1Var = this.O3;
        if (vt1Var != null) {
            vt1Var.d(0, true);
        }
    }

    public final void K8(boolean[] zArr, Context context) {
        pa7 pa7Var;
        pa7 pa7Var2 = this.F5;
        if (pa7Var2 == null || !pa7.d3(pa7Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.mc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.l6;
                bd7 bd7Var = this.y5;
                if (bd7Var == null) {
                    bd7Var = bd7.a();
                }
                new ad7(context, i, j, bd7Var, this, getResourceProvider(), 0, new tm1(this, (byte) 2)).show();
            } else if (b == 1 && (pa7Var = this.H5) != null) {
                if (pa7Var.q5() && !z) {
                    bd7 bd7Var2 = this.y5;
                    if (bd7Var2 == null) {
                        bd7Var2 = bd7.a();
                    }
                    xc(bd7Var2);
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
                    if (!gi3.B(this.l6) && !this.x5.u && this.g4 != 5) {
                        boolean z2 = bna.a;
                        SharedPreferences.Editor edit = xi7.e1().edit();
                        bna.P = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        ra(0);
                        return;
                    }
                    pa7 pa7Var3 = this.F5;
                    if (pa7Var3 != null) {
                        k(pa7Var3.f1(), 0, true, 0, true, 0);
                    }
                } else if (b == 3) {
                    boolean z3 = bna.a;
                    SharedPreferences.Editor edit2 = xi7.e1().edit();
                    bna.O = true;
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
        bh5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Ka(vd2 vd2Var) {
        yo8 yo8Var;
        if (this.Bd.f && (yo8Var = this.Kd) != null && yo8Var.n == vd2Var) {
            Editable text = yo8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().n4.V.f()) {
                qfa B = qfa.B(this.currentAccount);
                pa7 messageObject = vd2Var.getMessageObject();
                ap8 attachedMedia = this.Kd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia n1 = pa7.n1(messageObject);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        long B0 = pa7.B0(messageObject.k);
                        messageObject.f1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) n1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Y(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof ep8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((ep8) attachedMedia).c);
                            qfa.W(B.getAccountInstance(), arrayList, B0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof kp8) {
                            kp8 kp8Var = (kp8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) kp8Var.b, null, null, null, false, false, kp8Var.c);
                        } else if (attachedMedia instanceof hp8) {
                            tL_inputPollAnswer.input_media = p1c.h(((hp8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof fp8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((fp8) attachedMedia).b;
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
            bm.C3(this.Kd.a);
        }
    }

    public final void Kb(boolean z) {
        Lb(z, false, true);
    }

    public final void Kc(pa7 pa7Var) {
        if (pa7Var == null) {
            return;
        }
        e41 e41Var = this.P3;
        if (e41Var != null) {
            e41Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.v5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(pa7Var.f1()));
        int i = this.e5;
        getNotificationCenter().k(dv7.v0, Long.valueOf(this.l6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.e5 - 1), Boolean.valueOf(this.g5));
        this.P3 = m41.B(this, false, new av6(this, arrayList2, arrayList, i, (byte) 11), new rn1(this, pa7Var, (byte) 2), this.Da).j();
    }

    @Override
    public final boolean L() {
        return this.B8;
    }

    public final boolean L4(pa7 pa7Var) {
        if (!Z7()) {
            TLRPC.Message message = pa7Var.k;
            if ((message == null || !message.noforwards) && !pa7Var.g4() && !pa7Var.S4()) {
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

    public final rg0 L6(int i, boolean z) {
        pa7 messageObject;
        hs1 hs1Var = this.A0;
        if (hs1Var != null) {
            int childCount = hs1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.A0.getChildAt(i2);
                if (childAt instanceof vd2) {
                    messageObject = ((vd2) childAt).getMessageObject();
                } else if (childAt instanceof pm1) {
                    messageObject = ((pm1) childAt).getMessageObject();
                } else {
                    continue;
                }
                if (messageObject != null && messageObject.f1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.R9 - this.T9) - bm.M(4.0f) || childAt.getY() > this.A0.getMeasuredHeight() - this.ab) {
                            return null;
                        }
                    }
                    return (rg0) childAt;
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
        pa7 pa7Var;
        pa7 pa7Var2;
        ra7 ra7Var;
        ArrayList arrayList;
        String a0;
        this.y5 = null;
        byte b = this.mc;
        if (b == 2) {
            this.D5 = null;
            this.F5 = null;
            ta7 ta7Var = this.x5;
            if (ta7Var != null) {
                ta7Var.f(null, null, this.l6, null);
            }
            D6();
        } else if (b == 3) {
            ta7 ta7Var2 = this.x5;
            if (ta7Var2 != null && !ta7Var2.c() && (ra7Var = this.x5.b) != null && (arrayList = ra7Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    pa7 pa7Var3 = (pa7) this.x5.b.e.get(i);
                    if (j == 0) {
                        j2 = pa7.B0(pa7Var3.k);
                        j = pa7Var3.a1();
                    } else if (j != pa7Var3.a1()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                de deVar = alertDialog$Builder.a;
                deVar.G0 = true;
                if (j2 > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                    if (X1 != null) {
                        a0 = kh6.a0("CancelForwardPrivate", null, 2131752557, kh6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), sx2.m(0, X1.first_name, X1.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (M0 != null) {
                        a0 = kh6.a0("CancelForwardChat", null, 2131752558, kh6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), M0.title);
                    } else {
                        return;
                    }
                }
                deVar.U = bm.V2(a0);
                deVar.S = kh6.G(this.x5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(kh6.M0(2131752556, null), new sm1(this, (byte) 0));
                alertDialog$Builder.g(kh6.M0(2131745007, null), new sm1(this, (byte) 1));
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    lxb.X(textView, nwb.q7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.Y5 = null;
            ta7 ta7Var3 = this.x5;
            if (ta7Var3 != null) {
                int i2 = this.currentAccount;
                pa7 pa7Var4 = this.F5;
                if (pa7Var4 == this.m4) {
                    pa7Var2 = null;
                } else {
                    pa7Var2 = pa7Var4;
                }
                ta7Var3.e(i2, null, null, pa7Var2, this.D5, this.H5);
            }
            ys1 ys1Var = this.a0;
            ys1Var.M3 = null;
            ys1Var.N3 = false;
            B6();
            D6();
        } else {
            if (we2.c0(this.e) && !this.x4 && (pa7Var = this.F5) != null) {
                long c2 = pa7.c2(this.currentAccount, pa7Var.k, true, false);
                if (c2 != 0) {
                    getMediaDataController().F(this.l6, c2, false);
                }
            }
            cc(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void L9(wz5 wz5Var) {
        if (this.Kc == null) {
            return;
        }
        wz5Var.v();
        Y9(this.Kc, false, true);
        v11.t(getParentActivity(), Uri.parse(this.Kc.T0), true, false, false, null, null, false, xi7.s1(this.currentAccount).n4.L2.f, false, false);
    }

    public final void La(vd2 vd2Var) {
        xo8 xo8Var;
        int i;
        if (this.a0 != null) {
            nn0 nn0Var = this.Bd;
            if (!nn0Var.f && vd2Var.getMessageObject() != null) {
                yu1 yu1Var = this.m1;
                RectF rectF = bm.P;
                prc.c(vd2Var, yu1Var, rectF);
                Rect rect = bm.Q;
                be2 be2Var = vd2Var.w2;
                if (be2Var != null && (xo8Var = be2Var.l) != null && be2Var.s) {
                    rect.set(xo8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.m1.getMeasuredHeight() - this.A0.getPaddingBottom()) + this.xd) - bm.M(2.0f)));
                    pa7 messageObject = vd2Var.getMessageObject();
                    if (this.Kd == null) {
                        this.Kd = new yo8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.m1.indexOfChild(this.A0);
                        yu1 yu1Var2 = this.m1;
                        yo8 yo8Var = this.Kd;
                        if (indexOfChild >= 0) {
                            yu1Var2.addView(yo8Var, indexOfChild + 1, k1f.g());
                        } else {
                            yu1Var2.addView(yo8Var, k1f.g());
                        }
                    }
                    if (messageObject.P3()) {
                        if (vd2Var.y2()) {
                            i = nwb.ec;
                        } else {
                            i = nwb.jc;
                        }
                        this.T0 = i;
                    } else {
                        if (vd2Var.y2()) {
                            i = nwb.fe;
                        } else {
                            i = nwb.ee;
                        }
                        this.T0 = i;
                    }
                    this.Kd.setColor(getThemedColor(i));
                    this.Kd.setCellToWatch(vd2Var);
                    ((nn0) this.Kd.b.b).a(false, false);
                    this.Kd.setAnimatedVisibility(nn0Var.e);
                    this.Kd.b.setOnClickListener(new sc7(new so1(this, (byte) 11), (byte) 22));
                    yo8 yo8Var2 = this.Kd;
                    yo8Var2.s = new so1(this, (byte) 12);
                    a00 a00Var = yo8Var2.a;
                    a00Var.setOnKeyListener(new y6(this, (byte) 1));
                    a00Var.setOnEditorActionListener(new t6(this, (byte) 4));
                    this.a0.v7 = a00Var;
                    bm.g3(new cl7(this, measuredHeight, a00Var, (byte) 12), 100L);
                    nn0Var.a(true, true);
                }
            }
        }
    }

    public final void Lb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.Lb(boolean, boolean, boolean):void");
    }

    public final void Lc() {
        boolean b8 = b8();
        SparseArray[] sparseArrayArr = this.o6;
        if (!b8) {
            if (this.actionBar.C() && this.q1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.q1.c(kh6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        dt1 dt1Var = this.E0;
        if (size == 0) {
            dt1Var.setText(kh6.M0(2131745877, null));
            this.E0.setAlpha(0.5f);
            this.E0.setEnabled(false);
            return;
        }
        dt1Var.setText(kh6.a0(null, null, 2131745878, kh6.G(size, "messages", new Object[0])));
        this.E0.setAlpha(1.0f);
        this.E0.setEnabled(true);
    }

    public final boolean M4() {
        if (!a8() && !getMessagesController().B2(a())) {
            if ((!getMessagesController().v2(a()) || this.x4) && getMessagesController().M1(a()) <= 0 && this.h == null) {
                ct1 ct1Var = this.d1;
                if (ct1Var == null || ct1Var.getVisibility() != 0) {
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
            ofFloat.addUpdateListener(new dn1(this, (byte) 4));
            this.fd.setDuration(150L);
            this.fd.start();
        }
    }

    public final pm1 M6(TL_wallet.walletTransaction wallettransaction) {
        if (this.A0 != null && this.D0 != null) {
            for (int i = 0; i < this.A0.getChildCount(); i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof pm1) {
                    pm1 pm1Var = (pm1) childAt;
                    if (c.T(pm1Var.getMessageObject(), wallettransaction)) {
                        return pm1Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.T((pa7) arrayList.get(i2), wallettransaction)) {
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
        et3 et3Var;
        if (Build.VERSION.SDK_INT >= 31 && (et3Var = this.H) != null) {
            if (o2e.a(i, 4)) {
                i45 e = this.glassEngine.e();
                float M = bm.M(48.0f);
                float M2 = bm.M(48.0f);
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
                et3Var.h(e);
            }
            yu1 yu1Var = this.m1;
            et3Var.e(yu1Var.g0, yu1Var.getWidth(), this.m1.getHeight());
        }
    }

    public final void M8(defpackage.at1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.M8(at1, boolean[]):void");
    }

    public final boolean M9() {
        pa7 pa7Var = this.Kc;
        if (pa7Var == null) {
            return false;
        }
        if (bm.g(pa7Var.T0)) {
            new m41(x21.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void Ma(rg0 rg0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        pa7 messageObject;
        boolean z;
        boolean z2;
        TLRPC.Message message;
        bd9 d = bd9.d(reactionCount.reaction);
        if (rg0Var instanceof vd2) {
            messageObject = ((vd2) rg0Var).getPrimaryMessageObject();
        } else if (rg0Var instanceof pm1) {
            messageObject = ((pm1) rg0Var).getMessageObject();
        } else {
            return;
        }
        pa7 pa7Var = messageObject;
        wb(rg0Var, pa7Var, null, null, f, f2, d, false, false, false, false);
        if (pa7Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (pa7Var.k != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z & z2) {
            boolean z3 = this.D0.O;
            if (z3) {
                pa7 pa7Var2 = (pa7) this.G6[0].get(pa7Var.f1());
                if (pa7Var2 != null && (message = pa7Var2.k) != null) {
                    message.reactions = pa7Var.k.reactions;
                }
            } else if (!z3 && this.F3 != null) {
                Uc(false);
            }
        }
        if (this.D0.O && !pa7Var.w2(this.F3)) {
            ka7 u7 = u7(pa7Var);
            if (u7 != null) {
                ArrayList arrayList = u7.d;
                for (int i = 0; i < arrayList.size(); i++) {
                    getMediaDataController().Q1(((pa7) arrayList.get(i)).f1());
                }
            } else {
                getMediaDataController().Q1(pa7Var.f1());
            }
            bj7 bj7Var = this.b4;
            if (bj7Var != null) {
                bj7Var.f();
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
        yu1 yu1Var = this.m1;
        if (yu1Var != null && this.Ba == null) {
            if (this.Da.h == null || yu1Var.getBackgroundImage() == null) {
                if (this.m1.getBackgroundImage() == null || bm.R1()) {
                    if (T7()) {
                        r0 = this.m1.getCompactBackground();
                    } else {
                        r0 = nwb.r0();
                    }
                    yu1 yu1Var2 = this.m1;
                    if (!T7()) {
                        int i = nwb.a;
                    }
                    yu1Var2.P(r0);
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
            ct1 ct1Var = this.d1;
            if (ct1Var == null || ct1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long N5(pa7 pa7Var) {
        if (this.g4 == 3) {
            return 0L;
        }
        if (we2.c0(this.e) && !this.x4 && pa7Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = pa7Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return pa7.c2(this.currentAccount, pa7Var.k, we2.c0(this.e), false);
        }
        return this.s4;
    }

    public final void N6() {
        TLRPC.User X1;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        de deVar;
        if (this.C7) {
            return;
        }
        this.C7 = true;
        xz xzVar = new xz(this, (byte) 22);
        xi7 messagesController = getMessagesController();
        long j = this.l6;
        sn1 sn1Var = new sn1(this, (byte) 27);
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
                parentActivity = bm.X(LaunchActivity.H1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.H1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                deVar = null;
            } else {
                deVar = new de(3, null, parentActivity);
            }
            if (deVar != null) {
                deVar.r(200L);
            }
            messagesController.R0(new zx5(messagesController, deVar, this, sn1Var, j, xzVar));
            return;
        }
        xzVar.run();
    }

    public final void N7() {
        if (!this.ca) {
            this.ca = true;
            yu1 yu1Var = this.m1;
            if (yu1Var != null) {
                yu1Var.invalidate();
            }
            hs1 hs1Var = this.A0;
            if (hs1Var != null) {
                hs1Var.invalidate();
            }
        }
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(t7(t9c.c) + this.U.getInputBubbleHeight() + this.w.d() + bm.M(16.0f));
        }
        H5();
    }

    public final void N8() {
        am5.h.a();
        showDialog(new a35(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void N9() {
        if (bm.g(this.Kc.W0)) {
            new m41(x21.a(getParentActivity()), this.resourceProvider).i(kh6.M0(2131743780, null)).j();
        }
    }

    public final void Na(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.Na(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Nb(long j) {
        this.s4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new pa7(this.currentAccount, tL_message, false, false);
    }

    public final void Nc() {
        TLRPC.User user;
        boolean z;
        if (this.j0 != null && (user = this.f) != null && this.h == null && user.bot) {
            wn6 wn6Var = this.w8;
            boolean z2 = false;
            if (wn6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < wn6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) wn6Var.n(i);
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

    public final boolean O4(pa7 pa7Var) {
        if (this.g4 != 8) {
            if (pa7Var != null) {
                if (we2.c0(this.e)) {
                    TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.e.id, pa7.c2(this.currentAccount, pa7Var.k, true, false));
                    if (this.g4 == 8 || (f != null && (!f.closed || we2.i(this.currentAccount, this.e, f)))) {
                        return true;
                    }
                    return false;
                } else if (!we2.p0(this.e) || !we2.A(this.currentAccount, this.e, 24) || pa7.v1(pa7Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean O6() {
        boolean z;
        ka7 currentMessagesGroup;
        int childCount = this.A0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof vd2) && (currentMessagesGroup = ((vd2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.M6.indexOf((pa7) k10.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        tu1 tu1Var = this.D0;
                        tu1Var.m(indexOf + tu1Var.K, currentMessagesGroup.d.size());
                        this.A0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!bm.R1()) {
            return true;
        }
        if (bm.Q1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new oe0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && !jq5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new oe0(z));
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
            zy zyVar = this.w;
            float c = zyVar.c();
            rlc rlcVar = zyVar.b;
            int max = (int) Math.max(0.0f, (c * rlcVar.a) - bm.M(29.0f));
            yu1 yu1Var = this.m1;
            eva evaVar = yu1Var.M;
            Rect rect2 = this.Ld;
            if (evaVar != null) {
                rect2.set(0, 0, yu1Var.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                this.m1.M.setClipBounds(rect2);
            }
            if (this.A0 != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                rect2.offset(0, -this.A0.getTop());
                hs1 hs1Var = this.A0;
                if (hs1Var.e1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                hs1Var.setClipBounds(rect);
            }
            if (this.Z != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(zyVar.w, zyVar.c() * rlcVar.a) - bm.M(29.0f))));
                t02 t02Var = this.Z;
                if (z) {
                    rect2 = null;
                }
                t02Var.setClipBounds(rect2);
            }
        }
    }

    public final void O8() {
        if (this.g4 == 0 && getMessagesController().n4.j3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void O9() {
        if (bm.g(this.Kc.X0)) {
            new m41(x21.a(getParentActivity()), this.resourceProvider).i(kh6.M0(2131743780, null)).j();
        }
    }

    public final void Oa(int i, String str, CharacterStyle characterStyle, vd2 vd2Var, boolean z) {
        boolean z2;
        fvb fvbVar;
        boolean z3;
        boolean z4 = false;
        try {
            String K0 = bm.K0(str, false);
            if ((this.h == null || getMessagesController().B2 == 1) && getMessagesController().n4.M3.f.contains(K0)) {
                qfa sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                tL_messages_requestUrlAuth.url = str;
                tL_messages_requestUrlAuth.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_requestUrlAuth, new fi2(sendMessagesHelper, tL_messages_requestUrlAuth, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        if (!z && !bm.G3(str)) {
            if (i == 0) {
                v11.s(getParentActivity(), Uri.parse(str), true, true, Z9(vd2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                v11.s(parentActivity, parse, z4, true, Z9(vd2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                v11.s(parentActivity2, parse2, z4, true, Z9(vd2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                dk.o0(this, str, true, true, false, false, Z9(vd2Var, characterStyle), null, this.Da);
            }
        } else {
            if ((characterStyle instanceof ygc) && (fvbVar = ((ygc) characterStyle).a) != null && (fvbVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dk.o0(this, str, true, true, true, z2, Z9(vd2Var, characterStyle), null, this.Da);
        }
    }

    public final void Ob(View view) {
        View view2 = this.b9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof pm1)) {
                ((pm1) view2).setInvalidateWithParent(null);
            }
            this.b9 = view;
            if (view instanceof pm1) {
                ((pm1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void Oc(mr0 mr0Var) {
        String charSequence;
        if (xi7.s1(this.currentAccount).l4.s()) {
            CharSequence text = mr0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            z0f.b(charSequence, new cf(this, mr0Var, text, (byte) 10), new cf1(mr0Var, (byte) 5), false);
            return;
        }
        mr0Var.setClickable(false);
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
                    final kw1 kw1Var = kw1.this;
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
                        kw1Var.getMessagesController().Z3(updates, false);
                    }
                    final boolean z10 = z3;
                    final TLObject tLObject2 = tL_channels_editChannelNews3;
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            kw1.this.o8(z8, tL_error, tLObject, j2, z9, z6, z10, tLObject2);
                        }
                    });
                }
            });
        }
    }

    public final void P5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.P5():void");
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
                tu1 tu1Var = this.D0;
                if (tu1Var != null) {
                    tu1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.l6, z, z2, z3, i, 0, this.m4, -1, j, j7(), this.y5);
            dk.q0(p0, this.Da, this);
            if (p0 != 0) {
                bm.f3(new sn1(this, (byte) 14));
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
        xi7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.l6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (we2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = z16.p1;
            z16.z0(context, this, m41.b0(this), z);
        }
        Xb(false, true);
    }

    public final void P9(final defpackage.kj5[] r20, final defpackage.wz5 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.P9(kj5[], wz5):void");
    }

    public final void Pa(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r13, org.telegram.tgnet.TLRPC.messages_Messages r14, final int r15, final defpackage.pa7 r16, final org.telegram.tgnet.TLRPC.TL_messages_getDiscussionMessage r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, final defpackage.pa7 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.Pa(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, pa7, org.telegram.tgnet.TLRPC$TL_messages_getDiscussionMessage, org.telegram.tgnet.TLRPC$Chat, int, pa7):void");
    }

    public final void Pb(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.r4 = tL_forumTopic;
        this.p4 = arrayList;
        pa7 pa7Var = (pa7) k10.g(1, arrayList);
        this.m4 = pa7Var;
        this.F5 = pa7Var;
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
        pa7 pa7Var2 = this.F5;
        TLRPC.MessageFwdHeader messageFwdHeader = pa7Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v4 = z2;
        if (z) {
            pa7Var2.p = true;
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
        this.g2.setSideMenuBackgroundMarginBottom(((this.U.getInputBubbleHeight() + bm.M(9.0f)) - bm.M(5.0f)) + d);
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
            i2 = 2131232467;
        } else if (getMessagesController().p2(this.l6, 0L, null)) {
            i2 = 2131232466;
        } else {
            i2 = 2131232470;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!z || !this.e.in_news) {
            spannableStringBuilder.append((CharSequence) "￼ ");
            wo2 wo2Var = new wo2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            wo2Var.c(bm.M(f));
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) kh6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            wo2 wo2Var2 = new wo2(2131232463, 2);
            wo2Var2.c(bm.M(18.0f));
            spannableStringBuilder.setSpan(wo2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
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
                this.f2.setTypeface(bm.o());
                TextView textView2 = this.f2;
                int i = nwb.Di;
                lxb.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new wo2(2131232503, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) kh6.M0(2131745180, null));
                this.f2.setText(spannableStringBuilder);
                TextView textView3 = this.f2;
                int r1 = nwb.r1(0.1f, getThemedColor(i));
                int M = bm.M(3.0f);
                lxb.R(textView3, nwb.W(bm.M(15.0f), r1, M, M, M, M), null, lxb.K(0.1f, i), getResourceProvider());
                this.f2.setOnClickListener(new ym1(this, (byte) 15));
                w7f.b(this.f2, 0.04f, 1.5f);
                this.b1.addView(this.f2, k1f.r(-1, 36, 83));
                this.b1.i(12, this.f2);
                this.b1.h(this.f2);
            }
        }
    }

    public final sbd Q6(sbd sbdVar) {
        o51 o51Var;
        ibd ebdVar;
        if (sbdVar != null && (o51Var = this.Y1) != null && ((o51Var.isShowing() && !this.Y1.N) || this.Y1.D1)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                ebdVar = new hbd(sbdVar);
            } else if (i >= 30) {
                ebdVar = new gbd(sbdVar);
            } else if (i >= 29) {
                ebdVar = new fbd(sbdVar);
            } else {
                ebdVar = new ebd(sbdVar);
            }
            ebdVar.c(8, yv5.e);
            ebdVar.i(8, false);
            return ebdVar.b();
        }
        return sbdVar;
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
        sm0 sm0Var;
        t45 t45Var;
        im0 k;
        g12 g12Var;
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
                presentFragment(new kw1(bundle));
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
                tm1 tm1Var = new tm1(this, (byte) 0);
                int i6 = tj9.r1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    tj9.y0(currentAccount, parentActivity, a, false, false, arrayList, m41.b0(this), getResourceProvider(), bArr, str2, tm1Var);
                }
            } else if (this.g4 == 2) {
                finishFragment();
                uu1 uu1Var = this.p9;
                if (this.E0.getTag() == null) {
                    z4 = true;
                }
                uu1Var.f(true, z4);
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
                            getMessagesController().u5(new um1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                        String M0 = kh6.M0(2131754050, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.U = M0;
                        alertDialog$Builder.j(kh6.M0(2131747497, null), new sm1(this, (byte) 2));
                        deVar.S = kh6.M0(2131689472, null);
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        showDialog(deVar);
                        return;
                    }
                }
                if (bkc.B(user)) {
                    Ic(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.x8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().N4(this.x8, this.f);
                    } else {
                        getSendMessagesHelper().q0(ofa.b("/start", this.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.x8 = null;
                    Qc(false);
                    return;
                }
                if (we2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.tb) {
                            if (we2.r0(chat) && (!Y7() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    Xb(true, true);
                                    xi7.s1(this.currentAccount).j(this.e.id, njc.h(this.currentAccount).f(), 0, null, null, true, new xz(this, (byte) 5), new q11(this, context, (byte) 11), null, Y7());
                                    return;
                                }
                                so1 so1Var = this.d6;
                                if (so1Var != null) {
                                    bm.r(so1Var);
                                    this.d6 = null;
                                }
                                boolean Y7 = Y7();
                                Xb(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new wm1(this, Y7, (byte) 0), null, null, Y7);
                                dv7.e().k(dv7.N4, new Object[0]);
                                m7 m7Var = this.Z1;
                                if (m7Var != null && (g12Var = this.b1) != null && g12Var.e(m7Var) && this.c2.getVisibility() != 8 && this.c2.getTag(2131296587) != null) {
                                    xi7.s1(this.currentAccount).Z3.edit().putInt("dialog_bar_vis3" + this.l6, 3).commit();
                                    getNotificationCenter().k(dv7.S0, Long.valueOf(this.l6));
                                    return;
                                }
                                return;
                            } else if (Y7() && this.vb && this.e.in_news) {
                                this.vb = false;
                                bm.r(this.zb);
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
                                    e10 e10Var = this.rb;
                                    if (e10Var == null || !((gua) e10Var.d).e(e10Var)) {
                                        e41 e41Var = this.sb;
                                        if (e41Var != null) {
                                            if (e41Var.m) {
                                                e41Var.b();
                                            }
                                            this.sb = null;
                                        }
                                        e10 e10Var2 = this.rb;
                                        if (e10Var2 == null) {
                                            gua simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                v45 v45Var = this.K;
                                                if (v45Var != null) {
                                                    v45 v45Var2 = this.J;
                                                    if (v45Var2 == null) {
                                                        v45Var2 = v45Var;
                                                    }
                                                    t45 t45Var2 = new t45(v45Var2, v45Var);
                                                    sm0Var = new sm0(t45Var2, t45Var2, t45Var2);
                                                    sm0Var.k = true;
                                                    sm0Var.j = S6();
                                                    prc prcVar = this.l1;
                                                    kw1 kw1Var = this.Ca;
                                                    if (kw1Var == null) {
                                                        kw1Var = this;
                                                    }
                                                    yu1 yu1Var = kw1Var.m1;
                                                    sm0Var.h = prcVar;
                                                    sm0Var.i = yu1Var;
                                                    sm0Var.g = this.F;
                                                    t45Var = t45Var2;
                                                } else {
                                                    sm0Var = this.M;
                                                    t45Var = null;
                                                }
                                                sm0 sm0Var2 = sm0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = v2e.k(this.Da);
                                                }
                                                e10Var2 = new e10(this.d1, new it1(this), simpleMenuOverlay, sm0Var2, t45Var, k, this.x, this.Da);
                                                this.rb = e10Var2;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) e10Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z5) {
                                            if (p2) {
                                                i3 = 2131232272;
                                                i4 = 2131752304;
                                            } else {
                                                i3 = 2131231515;
                                                i4 = 2131752382;
                                            }
                                            e10Var2.d(i3, kh6.M0(i4, null), false, new wm1(this, p2, (byte) 2));
                                        }
                                        if (z5) {
                                            e10Var2.d(2131232031, kh6.M0(2131752497, null), false, new sn1(this, (byte) 6));
                                            e10Var2.d(2131232205, kh6.M0(2131752276, null), true, new sn1(this, (byte) 7));
                                        } else {
                                            if (z3) {
                                                i = 2131232419;
                                                i2 = 2131743503;
                                            } else {
                                                i = 2131232061;
                                                i2 = 2131754157;
                                            }
                                            e10Var2.d(i, kh6.M0(i2, null), false, new wm1(this, z3, (byte) 3));
                                            e10Var2.d(2131232100, kh6.M0(2131752277, null), true, new sn1(this, (byte) 8));
                                        }
                                        ct1 ct1Var = (ct1) e10Var2.b;
                                        gua guaVar = (gua) e10Var2.d;
                                        if (!guaVar.e(e10Var2) && ct1Var.getContainer().isAttachedToWindow() && ct1Var.getContainer().getWidth() != 0) {
                                            e10Var2.w = null;
                                            guaVar.setOnClosed(new wj1(e10Var2, (byte) 0));
                                            guaVar.f(e10Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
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
                dk.r(this, false, chat2, user3, z2, true, false, z, new sm1(this, (byte) 3));
            }
        }
    }

    public final void Q9() {
        if (this.Kc == null) {
            return;
        }
        kj5[] kj5VarArr = {kj5.U0(getParentActivity(), this, this.resourceProvider, new y0(this, kj5VarArr, (byte) 18))};
    }

    public final void Qa(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.Qa(java.util.ArrayList, boolean):void");
    }

    public final void Qb(ViewGroup viewGroup) {
        if (this.j0 != null && !this.inPreviewMode && !this.ob && this.Ca == null && (this.fragmentView instanceof FrameLayout)) {
            v45 v45Var = this.K;
            if (v45Var != null) {
                v45 v45Var2 = this.J;
                if (v45Var2 == null) {
                    v45Var2 = v45Var;
                }
                t45 t45Var = new t45(v45Var2, v45Var);
                sm0 sm0Var = new sm0(t45Var, t45Var, t45Var);
                sm0Var.k = true;
                sm0Var.j = S6();
                sm0Var.h = this.l1;
                sm0Var.i = viewGroup;
                sm0Var.g = this.F;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.X0 = sm0Var;
                aVar.Y0 = t45Var;
            }
            this.actionBar.setMenuRise(bm.M(8.0f));
            this.j0.setSubMenuOverlayProvider(new xm1(this, (byte) 0));
        }
    }

    public final void Qc(boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.Qc(boolean):void");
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.g4 != 0 || this.s4 != 0 || (chatFull = this.s8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (bkc.z(user) || (this.h == null && ((userFull = this.t8) == null || userFull.ttl_period == 0)))))) {
            r7 r7Var = this.e0;
            if (r7Var != null) {
                r7Var.e(8);
            }
            cs1 cs1Var = this.p1;
            if (cs1Var != null) {
                cs1Var.a.a(false, z);
            }
        } else {
            r7 r7Var2 = this.e0;
            if (r7Var2 != null) {
                r7Var2.e(0);
            }
            cs1 cs1Var2 = this.p1;
            if (cs1Var2 != null) {
                cs1Var2.a.a(true, z);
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
        cs1 cs1Var3 = this.p1;
        if (cs1Var3 != null) {
            TLRPC.Chat chat2 = this.e;
            if ((chat2 != null && chat2.linked_community_id != 0) || ((user2 = this.f) != null && user2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            cs1Var3.setCommunityItemVisible(z2);
            final cs1 cs1Var4 = this.p1;
            TLRPC.Chat chat3 = this.e;
            if (chat3 != null && (chat3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = cs1Var4.F;
            ImageView imageView2 = cs1Var4.E;
            if (imageView2 != null && imageView != null) {
                cs1Var4.n0 = z3;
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
                                    cs1 cs1Var5 = cs1Var4;
                                    if (!z5) {
                                        cs1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        cs1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    cs1 cs1Var6 = cs1Var4;
                                    if (!z6) {
                                        cs1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        cs1Var6.getClass();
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
                                    cs1 cs1Var5 = cs1Var4;
                                    if (!z5) {
                                        cs1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        cs1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    cs1 cs1Var6 = cs1Var4;
                                    if (!z6) {
                                        cs1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        cs1Var6.getClass();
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
            if (!chatFull2.can_delete_channel && we2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || we2.t0(chat4)) {
                    z4 = false;
                }
            }
            r7 r7Var4 = this.u0;
            if (z4) {
                i3 = 0;
            }
            r7Var4.e(i3);
        }
        s();
    }

    public final void R5() {
        if (this.b1 != null && this.k2 == null && getParentActivity() != null) {
            vp0 vp0Var = new vp0(getParentActivity(), this.Da);
            this.k2 = vp0Var;
            this.b1.addView(vp0Var, k1f.o(-1, -2));
            this.b1.i(10, this.k2);
            this.b1.h(this.k2);
        }
    }

    public final ArrayList R6() {
        tu1 tu1Var = this.D0;
        if (tu1Var != null) {
            return tu1Var.Q;
        }
        return null;
    }

    public final boolean R7() {
        if (this.g2 != null && this.s4 == 0) {
            return true;
        }
        return false;
    }

    public final void R8(ArrayList arrayList, long j, j2a j2aVar, boolean z, int i) {
        if (z) {
            qfa.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            bm.g3(new fp0(this, j, (byte) 3), 400L);
            j2aVar.dismiss();
        }
    }

    public final void R9(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        lt8 lt8Var = new lt8(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            lt8Var.u2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        lf0 lf0Var = new lf0(getParentActivity());
        om omVar = new om(bm.M(160.0f), 4, lf0Var, false);
        lf0Var.setImageDrawable(omVar);
        lf0Var.addOnAttachStateChangeListener(new rq1(omVar, (byte) 0));
        omVar.j(j, false);
        lt8Var.v2 = true;
        lt8Var.s2 = lf0Var;
        showDialog(lt8Var);
    }

    public final void Ra(View view, float f, float f2, boolean z) {
        pa7 pa7Var;
        int i;
        int i2;
        if (view instanceof vd2) {
            vd2 vd2Var = (vd2) view;
            pa7Var = vd2Var.getMessageObject();
            vd2Var.g1 = f;
            vd2Var.h1 = f2;
            f97 f97Var = vd2Var.ib;
            float f3 = vd2Var.h1;
            f97Var.h = vd2Var.getTranslationX() + f;
            f97Var.i = f3;
            f97Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof pm1) {
            pa7Var = ((pm1) view).getMessageObject();
        } else {
            pa7Var = null;
        }
        int Z6 = Z6(pa7Var);
        if ((pa7Var == null || ((i2 = pa7Var.D) != 30 && i2 != 18 && i2 != 25)) && Z6 >= 2 && Z6 != 20 && Z6 != 21) {
            if (pa7Var == null || ((i = pa7Var.D) != 27 && i != 30 && !pa7Var.X4() && !pa7Var.r4() && !pa7.d3(pa7Var.k))) {
                D4(pa7Var, z, true);
                Lc();
                Id(false);
            }
        }
    }

    public final void Rb() {
        bm.D3(5.0f, this.A0, null);
        gy0.APP_ERROR.a();
        ys1 ys1Var = this.a0;
        for (int i = 0; i < ys1Var.getChildCount(); i++) {
            bm.D3(5.0f, ys1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            bm.D3(5.0f, actionBar.getChildAt(i2), null);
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
            bm.X2(getParentActivity(), this.classGuid);
        } else {
            bm.Y2(getParentActivity(), this.classGuid);
        }
    }

    public final void S5() {
        if (getParentActivity() != null && getParentActivity() != null && this.Y1 == null) {
            o51 o51Var = new o51(this, getParentActivity(), this, this.Da, (byte) 1);
            this.Y1 = o51Var;
            o51Var.a1 = a();
            o51 o51Var2 = this.Y1;
            o51Var2.o1 = true;
            o51Var2.d3 = new bu1(this);
        }
    }

    public final y35 S6() {
        kw1 kw1Var = this.Ca;
        if (kw1Var != null) {
            return kw1Var.S6();
        }
        return this.glassEngine;
    }

    public final void S8(cw0 cw0Var, String str) {
        if (xi7.s1(this.currentAccount).R2(true)) {
            cw0Var.run();
            v11.o(getParentActivity(), str, false, null);
            return;
        }
        dk.l0(getParentActivity(), this.Da, str, true, new ip1((byte) 0, cw0Var, this, str));
    }

    public final void S9(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        s5b v = s5b.v(this.currentAccount, false);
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
                File r0 = bm.r0(null, false);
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
                mf4.g(e, true);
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
                if (we2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                qf8 qf8Var = new qf8(0, z, true, this);
                if (this.g4 == 9) {
                    qf8Var.J = (byte) 1;
                    qf8Var.K = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !we2.N(chat) && this.e.slowmode_enabled) {
                        qf8Var.J = (byte) 10;
                        qf8Var.K = true;
                    } else {
                        if (this.H5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        qf8Var.J = b;
                        qf8Var.K = z2;
                    }
                }
                qf8Var.Y = new fid(this, (byte) 18);
                presentFragment(qf8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File t0 = bm.t0(false);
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
                    mf4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void Sb() {
        pa7 pa7Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.o6;
            if (pa7Var == null && sparseArrayArr[i].size() != 0) {
                pa7Var = (pa7) this.G6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        if (getParentActivity() != null && pa7Var != null && ((pa7.R4(pa7Var.k) || pa7Var.h4()) && pa7Var.F0() != null)) {
            TLRPC.Document F0 = pa7Var.F0();
            hf4.H(this.currentAccount);
            File L = hf4.L(F0, null, false, true);
            TLRPC.Message message = pa7Var.k;
            if (message != null && message.attachPath != null && (L == null || !L.exists())) {
                L = new File(pa7Var.k.attachPath);
            }
            if (L != null && L.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!pa7.L4(pa7Var.k) && !pa7Var.h4()) {
                    intent.setType(pa7Var.u1());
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
                        mf4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(L));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, kh6.M0(2131745123, null)), 500);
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
        i31 i31Var;
        lt1 lt1Var;
        ys1 ys1Var;
        if (this.ca && this.A0 != null) {
            float f2 = 0.0f;
            if (this.Oa <= 0 || this.db != 0.0f) {
                float s7 = s7(bm.M(7.0f));
                if (this.Gb) {
                    f = bm.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(s7, f);
                kt1 kt1Var = this.D1;
                if (kt1Var != null) {
                    i = bm.M(kt1Var.F * 35.0f);
                } else {
                    i = 0;
                }
                float U6 = (U6() * bm.M(43.0f)) + max + i;
                float f3 = this.R9;
                this.S9 = U6;
                this.R9 = t7(t9c.a) + bm.M(4.0f) + this.U9 + U6;
                if (this.actionBar.getVisibility() == 0 || this.Ca != null) {
                    this.R9 += this.actionBar.getMeasuredHeight();
                }
                this.T9 = 0;
                this.R9 = this.R9 + this.Za + this.V9;
                if (this.db != 0.0f && (ys1Var = this.a0) != null && ys1Var.getVisibility() == 0) {
                    float f4 = this.R9;
                    float measuredHeight = this.db * (this.a0.getMeasuredHeight() - bm.M(44.0f));
                    this.R9 = f4 - measuredHeight;
                    f2 = measuredHeight;
                }
                pm1 pm1Var = this.o3;
                if (pm1Var != null) {
                    pm1Var.setTranslationY(((this.A0.getTranslationY() + this.R9) + this.Z9) - bm.M(30.0f));
                    float f5 = this.R9;
                    float f6 = this.Z9;
                    this.R9 = f5 + f6;
                    this.T9 = (int) (this.T9 + f6);
                }
                ps1 ps1Var = this.m3;
                if (ps1Var != null) {
                    ps1Var.setTranslationY((((this.A0.getTranslationY() - f2) + this.R9) + this.X9) - bm.M(4.0f));
                }
                Vc();
                hs1 hs1Var = this.A0;
                if (hs1Var != null && this.C0 != null && this.D0 != null) {
                    int paddingTop = hs1Var.getPaddingTop();
                    int paddingBottom = this.A0.getPaddingBottom();
                    z5();
                    if (this.A0.getPaddingTop() != paddingTop || this.A0.getPaddingBottom() != paddingBottom) {
                        P7();
                    }
                    this.A0.setTopGlowOffset((int) ((this.R9 - this.T9) - bm.M(4.0f)));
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
                    if (!j8() && !this.R4 && this.Db == 0 && this.c8 != null && this.A0 != null && ((lt1Var = this.e2) == null || lt1Var.getVisibility() != 0)) {
                        this.A0.scrollBy(0, (int) (f3 - this.R9));
                    }
                }
                this.ca = false;
                e41 e41Var = e41.x;
                if (e41Var != null && (i31Var = e41Var.e) != null) {
                    i31Var.updatePosition();
                }
                z5();
            }
        }
    }

    public final void T4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.T4():void");
    }

    public final void T5(pa7 pa7Var, ka7 ka7Var, boolean z) {
        sn1 sn1Var;
        if (pa7Var == null) {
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
        sn1 sn1Var2 = new sn1(this, (byte) 20);
        if (z) {
            sn1Var = new sn1(this, (byte) 21);
        } else {
            sn1Var = null;
        }
        sn1 sn1Var3 = sn1Var;
        dk.y(this, user, chat, encryptedChat, chatFull, j, pa7Var, this.o6, ka7Var, c, i, null, sn1Var2, sn1Var3, this.Da);
    }

    public final ka7 T6(long j) {
        return (ka7) this.P6.f(j);
    }

    public final boolean T7() {
        if (!bna.C0 && !this.Rb) {
            return false;
        }
        return true;
    }

    public final void T8(cw0 cw0Var, String str) {
        if (xi7.s1(this.currentAccount).R2(false)) {
            cw0Var.run();
            getParentActivity();
            v11.p(str);
            return;
        }
        dk.l0(getParentActivity(), this.Da, str, false, new ip1((byte) 1, cw0Var, this, str));
    }

    public final void T9(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = kh6.M0(2131745957, null);
        if (we2.p0(this.e)) {
            i = 2131745961;
        } else {
            i = 2131745962;
        }
        SpannableStringBuilder V2 = bm.V2(kh6.a0(null, null, i, gi3.s(j)));
        if (l.longValue() > 0) {
            str = kh6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        dk.f0(parentActivity, M0, V2, str, kh6.M0(2131751775, null), new jp1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void Ta(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.Ta(int):void");
    }

    public final void Tb(int i, pa7 pa7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
        String M0 = kh6.M0(2131745084, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                deVar.U = kh6.M0(2131754054, null);
            } else {
                String k = kwb.k(new StringBuilder("+"), getUserConfig().f().phone, ze8.g());
                TLRPC.User user2 = this.f;
                deVar.U = bm.V2(kh6.a0("AreYouSureShareMyContactInfoUser", null, 2131754052, k, sx2.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            deVar.U = kh6.M0(2131754055, null);
        }
        alertDialog$Builder.j(kh6.M0(2131745125, null), new wf(this, i, pa7Var, (byte) 3));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        showDialog(deVar);
    }

    public final void Tc() {
        FrameLayout frameLayout;
        ys1 ys1Var;
        dy1 dy1Var;
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 29 && (frameLayout = this.W) != null) {
            int width = frameLayout.getWidth();
            int height = this.W.getHeight();
            Rect rect = this.Hd;
            if (width > 0 && height > 0 && (ys1Var = this.a0) != null && ys1Var.getVisibility() == 0 && this.a0.getAlpha() > 0.0f && (dy1Var = this.a0.p2) != null && dy1Var.getVisibility() == 0) {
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
                        int M = bm.M(44.0f);
                        if (z2 && (sendButtonInternal instanceof l02)) {
                            M = Math.max(M, ((l02) sendButtonInternal).l());
                        }
                        int d = k10.d(4.0f, (width - (width - this.a0.getRight())) - M, 0);
                        int d2 = k10.d(4.0f, i, 0);
                        int min = Math.min(height, bm.M(4.0f) + this.a0.p2.getHeight() + i);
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
                this.m1.addView(this.f1, 3, k1f.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.f1.setTranslationX(n7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.D0.O) {
                TextView textView = new TextView(getParentActivity());
                this.q2 = textView;
                textView.setText(kh6.M0(2131747880, null));
                this.q2.setTextSize(1, 14.0f);
                this.q2.setGravity(17);
                lxb.X(this.q2, nwb.Zc, getResourceProvider());
                this.q2.setBackground(new h2a(this.q2, this.m1, bm.M(6.0f), getThemedPaint("paintChatActionBackground")));
                this.q2.setTypeface(bm.o());
                this.q2.setPadding(bm.M(10.0f), bm.M(2.0f), bm.M(10.0f), bm.M(3.0f));
                this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (a8()) {
                k99 k99Var = new k99(getParentActivity(), this.g4, this.s4, this.f4, getResourceProvider());
                this.j1 = k99Var;
                int M = bm.M(24.0f);
                k99 k99Var2 = this.j1;
                yu1 yu1Var = this.m1;
                Paint themedPaint = getThemedPaint("paintChatActionBackground");
                int i3 = nwb.a;
                k99Var.setBackground(new h2a(k99Var2, yu1Var, M, themedPaint));
                this.f1.addView(this.j1, k1f.e(-2, -2, 17));
                this.l1.d(this.j1, this.m1, new zn0((byte) 24), false);
            } else if (this.g4 == 6) {
                Activity parentActivity = getParentActivity();
                TL_account.TL_businessChatLink tL_businessChatLink = this.e4;
                iwb resourceProvider = getResourceProvider();
                ?? linearLayout = new LinearLayout(parentActivity);
                linearLayout.setOrientation(1);
                int i4 = nwb.Zc;
                nwb.w0(i4, resourceProvider);
                nwb.v0(i4);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231101);
                linearLayout.addView(imageView, k1f.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                lxb.X(textView2, i4, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(bm.M(208.0f));
                textView2.setText(bm.V2(kh6.M0(2131752676, null)));
                linearLayout.addView(textView2, k1f.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                lxb.X(textView3, i4, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(bm.M(208.0f));
                String str2 = tL_businessChatLink.link;
                a61[] a61VarArr = a61.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(nwb.Z(503316480, 503316480, 5, 5));
                textView3.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
                textView3.setOnClickListener(new t(tL_businessChatLink, this, (byte) 26));
                linearLayout.addView(textView3, k1f.t(-2, -2, 49, 17, 0, 17, 17));
                this.k1 = linearLayout;
                linearLayout.setBackground(new h2a(this.k1, this.m1, bm.M(24.0f), getThemedPaint("paintChatActionBackground")));
                this.f1.addView(this.k1, k1f.e(-2, -2, 17));
            } else if ((this.aa != null && this.f != null && !this.n) || (this.t8 != null && a() != getUserConfig().e() && ((this.t8.contact_require_premium && !getUserConfig().p()) || this.t8.send_paid_messages_stars > s5b.v(this.currentAccount, false).m().amount))) {
                this.h1 = new gr1(this, getParentActivity(), this.currentAccount, this.aa, this.Da);
                Xc();
                this.h1.setListener(new hq1(this, (byte) 3));
                LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                this.g1 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g1.setGravity(17);
                this.g1.addView(this.h1, k1f.e(-2, -2, 17));
                this.f1.addView(this.g1, k1f.e(-1, -2, 17));
                TLRPC.UserFull userFull = this.t8;
                if (userFull != null && (tL_businessIntro2 = userFull.business_intro) != null) {
                    this.h1.c(tL_businessIntro2.title, tL_businessIntro2.description);
                    this.h1.setSticker(this.t8.business_intro.sticker);
                }
                Wc();
            } else if (this.h == null) {
                if (this.x4 && this.g4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    yu1 yu1Var2 = this.m1;
                    iw1 iw1Var = this.Da;
                    LinearLayout linearLayout3 = new LinearLayout(parentActivity2);
                    int M2 = bm.M(18.0f);
                    if (iw1Var != null) {
                        paint = iw1Var.e("paintChatActionBackground");
                    } else {
                        paint = null;
                    }
                    if (paint == null) {
                        paint = nwb.U0("paintChatActionBackground");
                    }
                    int i5 = nwb.a;
                    linearLayout3.setBackground(new h2a(linearLayout3, yu1Var2, M2, paint));
                    linearLayout3.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
                    linearLayout3.setOrientation(1);
                    lf0 lf0Var = new lf0(parentActivity2);
                    if (nwb.i1(iw1Var)) {
                        i = nwb.Ja;
                    } else {
                        i = nwb.Zc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    js8.v(textView4, 1, 15.0f);
                    lxb.X(textView4, i, iw1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(bm.M(210.0f));
                    textView4.setText(kh6.M0(2131754257, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    lxb.X(textView5, i, iw1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(bm.M(160.0f));
                    textView5.setText(kh6.M0(2131743609, null));
                    linearLayout3.addView(lf0Var, k1f.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout3.addView(textView4, k1f.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout3.addView(textView5, k1f.r(-2, -2, 1));
                    TLRPC.Document V = dy6.d0(njc.t0).V("🥳");
                    if (V != null) {
                        tob d = vr3.d(V.thumbs, nwb.c7, 0.2f, false);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        lf0Var.o(ws5.b(V), null, "tgs", d, null);
                    }
                    this.f1.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!j8() && this.g4 == 0 && (((user2 = this.f) != null && user2.self) || ((chat = this.e) != null && chat.creator && !we2.V(chat)))) {
                    Activity parentActivity3 = getParentActivity();
                    yu1 yu1Var3 = this.m1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    ea2 ea2Var = new ea2(parentActivity3, yu1Var3, i2, this.Da);
                    this.n1 = ea2Var;
                    this.f1.addView(ea2Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.n1.setStatusText(bm.V2(kh6.M0(2131749176, null)));
                    }
                } else {
                    if (j8() && this.g4 == 0) {
                        str = this.v4 ? kh6.M0(2131747896, null) : kh6.M0(2131747838, null);
                    } else if (this.g4 == 1) {
                        str = kh6.M0(2131747831, null);
                    } else {
                        TLRPC.User user3 = this.f;
                        if (user3 != null) {
                            long j = user3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && xi7.K2(user3)) {
                                str = kh6.M0(2131749287, null);
                            }
                        }
                        if (this.g4 != 8 && ((user = this.f) == null || user.self || user.deleted || this.n)) {
                            str = kh6.M0(2131747863, null);
                        }
                    }
                    if (str == null) {
                        this.h1 = new hr1(this, getParentActivity(), this.currentAccount, this.aa, this.Da);
                        Xc();
                        this.h1.setListener(new hq1(this, (byte) 4));
                        TLRPC.UserFull userFull2 = this.t8;
                        if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null) {
                            this.h1.c(tL_businessIntro.title, tL_businessIntro.description);
                            this.h1.setSticker(this.t8.business_intro.sticker);
                        }
                        LinearLayout linearLayout4 = new LinearLayout(getParentActivity());
                        this.g1 = linearLayout4;
                        linearLayout4.setOrientation(1);
                        this.g1.setGravity(17);
                        this.g1.addView(this.h1, k1f.e(-2, -2, 17));
                        this.f1.addView(this.g1, k1f.e(-1, -2, 17));
                        Wc();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.q2 = textView6;
                    textView6.setText(str);
                    this.q2.setTextSize(1, 14.0f);
                    this.q2.setGravity(17);
                    lxb.X(this.q2, nwb.Zc, getResourceProvider());
                    this.q2.setBackground(new h2a(this.q2, this.m1, bm.M(30.0f), getThemedPaint("paintChatActionBackground")));
                    this.q2.setTypeface(bm.o());
                    this.q2.setPadding(bm.M(9.0f), bm.M(2.0f), bm.M(9.0f), bm.M(3.0f));
                    this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.n1 = new ea2(getParentActivity(), this.m1, 0, this.Da);
                int i6 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                ea2 ea2Var2 = this.n1;
                TLRPC.User user4 = this.f;
                if (i6 == 0) {
                    ea2Var2.setStatusText(kh6.a0(null, null, 2131751091, bkc.k(user4, true)));
                } else {
                    ea2Var2.setStatusText(kh6.a0(null, null, 2131751092, bkc.k(user4, true)));
                }
                this.f1.addView(this.n1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final float U6() {
        kw1 kw1Var = this.Ca;
        if (kw1Var != null) {
            this = kw1Var;
        }
        vs1 vs1Var = this.E1;
        if (vs1Var == null) {
            return 0.0f;
        }
        return vs1Var.b;
    }

    public final boolean U7() {
        if (!we2.c0(this.e) || this.x4) {
            if (we2.p0(this.e) && c() == 0 && !this.i4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void U8(java.lang.String r9, defpackage.pa7 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.U8(java.lang.String, pa7, boolean):void");
    }

    public final void U9(long j, long j2) {
        s5b.v(this.currentAccount, false).z(j, j2, new ro1(this, j, j2, (byte) 0));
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
                if ((eVar instanceof kw1) && ((kw1) eVar).l6 == this.y8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = gi3.B(this.y8);
                long j = this.y8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = gi3.D(j);
                    long j2 = this.y8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                B4();
                presentFragment(new kw1(bundle), true);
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
                        if (f.closed && !we2.i(this.currentAccount, this.e, f)) {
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
        wn6 wn6Var;
        ArrayList arrayList;
        boolean z2;
        tu1 tu1Var;
        tu1 tu1Var2;
        ka7 ka7Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        pa7 pa7Var;
        ArrayList arrayList2 = new ArrayList(dy6.d0(this.currentAccount).Z0);
        if (this.Qb == null) {
            this.Qb = new wn6();
        }
        wn6 wn6Var2 = this.Pb;
        if (wn6Var2 == null) {
            this.Pb = new wn6();
        } else {
            wn6Var2.b();
        }
        this.D0.Q.clear();
        this.Qb.b();
        wn6 wn6Var3 = null;
        wn6 wn6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            wn6Var = this.P6;
            arrayList = this.M6;
            z2 = true;
            if (i >= size) {
                break;
            }
            pa7 pa7Var2 = (pa7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    pa7Var = (pa7) arrayList.get(i2);
                    if (pa7.B0(pa7Var.k) == pa7.B0(pa7Var2.k) && pa7Var.f1() == pa7Var2.f1()) {
                        break;
                    }
                    i2++;
                } else {
                    pa7Var = null;
                    break;
                }
            }
            if (pa7Var2.m1 == 0) {
                if (pa7Var == null) {
                    pa7Var2.K(true);
                } else {
                    pa7Var2.z0 = pa7Var.z0;
                    pa7Var2.y0 = pa7Var.y0;
                }
            }
            if (pa7Var != null) {
                pa7Var2.n2 = pa7Var.n2;
                if (this.D0.O && pa7Var2.m1 != 0) {
                    pa7Var.N(pa7Var2);
                } else {
                    pa7Var2.N(pa7Var);
                }
            } else if (pa7Var2.m1 == 0) {
                int i3 = Od;
                Od = i3 + 1;
                pa7Var2.m1 = i3;
            }
            pa7Var2.W2 = null;
            TLRPC.Message message2 = pa7Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            pa7Var2.P3();
            if (pa7Var2.A2()) {
                ka7 ka7Var2 = (ka7) wn6Var.f(pa7Var2.e1());
                if (ka7Var2 == null) {
                    ka7Var2 = new ka7();
                    ka7Var2.n = this.pb;
                    long d1 = pa7Var2.d1();
                    ka7Var2.a = d1;
                    wn6Var.k(d1, ka7Var2);
                } else if (wn6Var3 == null || wn6Var3.h(pa7Var2.d1()) < 0) {
                    if (wn6Var4 == null) {
                        wn6Var4 = new wn6();
                    }
                    wn6Var4.k(pa7Var2.d1(), ka7Var2);
                }
                ArrayList arrayList3 = ka7Var2.d;
                if (wn6Var3 == null) {
                    wn6Var3 = new wn6();
                }
                wn6Var3.k(ka7Var2.a, ka7Var2);
                if (ka7Var2.d(pa7Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((pa7) arrayList3.get(i4)).f1() != pa7Var2.f1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(pa7Var2);
                            break;
                        }
                    }
                }
            } else if (pa7Var2.e1() != 0) {
                pa7Var2.k.grouped_id = 0L;
                pa7Var2.e = 0L;
            }
            this.D0.Q.add(pa7Var2);
            this.Qb.k(pa7Var2.f1(), pa7Var2);
            i++;
        }
        if (wn6Var3 != null) {
            for (int i5 = 0; i5 < wn6Var3.m(); i5++) {
                ka7 ka7Var3 = (ka7) wn6Var3.n(i5);
                Collections.sort(ka7Var3.d, new wa((byte) 20));
                ka7Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.F3 != null && TextUtils.isEmpty(this.I3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                pa7 pa7Var3 = (pa7) arrayList.get(i6);
                if (pa7Var3 != null && (message = pa7Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= pa7Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.F3.f(pa7Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(pa7Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            pa7 pa7Var4 = (pa7) arrayList4.get(i8);
            if (!this.Qb.d(pa7Var4.f1())) {
                pa7Var4.W2 = null;
                TLRPC.Message message3 = pa7Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.D0.Q.add(pa7Var4);
                this.Qb.k(pa7Var4.f1(), pa7Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.D0.Q.size();
            tu1Var = this.D0;
            if (i9 >= size2) {
                break;
            }
            pa7 pa7Var5 = (pa7) tu1Var.Q.get(i9);
            if (pa7Var5.A2() && (ka7Var = (ka7) wn6Var.f(pa7Var5.d1())) != null) {
                ArrayList arrayList5 = ka7Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    pa7 pa7Var6 = (pa7) arrayList5.get(size3);
                    if (pa7Var6 != pa7Var5 && !this.Qb.d(pa7Var6.f1())) {
                        this.D0.Q.add(i9, pa7Var6);
                        this.Qb.k(pa7Var6.f1(), pa7Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(tu1Var.Q, new wa((byte) 21));
        pa7 pa7Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.D0.Q.size();
            tu1Var2 = this.D0;
            if (i10 >= size4) {
                break;
            }
            pa7 pa7Var8 = (pa7) tu1Var2.Q.get(i10);
            if (this.pb && pa7Var8 != null && i10 == 0) {
                Va(i10, pa7Var8);
                i10++;
            }
            if (!this.pb && pa7Var7 != null && pa7Var8.X != pa7Var7.X) {
                Va(i10, pa7Var7);
                i10++;
            }
            wn6 wn6Var5 = this.Pb;
            int i11 = pa7Var8.X;
            ArrayList arrayList6 = (ArrayList) wn6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = bh4.s(this.Pb, i11);
            }
            arrayList6.add(pa7Var8);
            if (this.pb && pa7Var7 != null && i11 != pa7Var7.X) {
                Va(i10, pa7Var8);
                i10++;
            }
            if (!this.pb && i10 >= this.D0.Q.size() - 1) {
                Va(this.D0.Q.size(), pa7Var8);
                i10++;
            }
            i10++;
            pa7Var7 = pa7Var8;
        }
        tu1Var2.P = dy6.d0(this.currentAccount).Z1();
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
                hs1 hs1Var = this.A0;
                hs1Var.P0(hs1Var.D1());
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
            bm.w1(getParentActivity().getCurrentFocus());
            fa6.i1(this, this.S1, this.T1, this.l6, false);
        }
        return z;
    }

    public final int V6(pa7 pa7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        vd2 vd2Var = this.K9;
        if (vd2Var == null) {
            vd2 vd2Var2 = new vd2(getParentActivity(), this.currentAccount, true, this.bb, this.Da);
            this.K9 = vd2Var2;
            vd2Var = vd2Var2;
        }
        if (this.e == null && !bkc.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        vd2Var.h6 = z2;
        vd2 vd2Var3 = this.K9;
        int i = this.g4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        vd2Var3.j6 = z3;
        if (i == 3 && this.ob) {
            z4 = true;
        } else {
            z4 = false;
        }
        vd2Var3.k6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        vd2Var3.l6 = z5;
        if (we2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        vd2Var3.m6 = z6;
        this.K9.Y6 = R7();
        this.K9.Z6 = e8();
        this.K9.a7 = d8();
        return this.K9.p0(pa7Var, (ka7) this.P6.f(pa7Var.d1()), z);
    }

    public final boolean V7() {
        return bkc.w(this.f);
    }

    public final void V8(String str) {
        o.c(str, this.currentAccount, this.m1, null, this.Da);
    }

    public final void V9(ArrayList arrayList) {
        x9c x9cVar;
        if (arrayList != null && (x9cVar = this.g2) != null && x9cVar.U) {
            for (int i = 0; i < arrayList.size(); i++) {
                pa7 pa7Var = (pa7) arrayList.get(i);
                if (pa7Var != null && pa7Var.D == 36) {
                    TLRPC.MessageMedia o1 = pa7.o1(pa7Var.k);
                    ConcurrentHashMap concurrentHashMap = s9d.a;
                    if (o1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!pa7Var.U2) {
                            pa7Var.U2 = true;
                            pa7Var.n0(null);
                        }
                    }
                }
                if (pa7Var != null && pa7Var.Q2() && !pa7Var.P3() && pa7Var.d1() != 0 && !pa7Var.U2) {
                    pa7Var.U2 = true;
                    pa7Var.n0(null);
                }
            }
        }
    }

    public final void Va(int i, pa7 pa7Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = kh6.u(pa7Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(pa7Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        pa7 pa7Var2 = new pa7(this.currentAccount, tL_message, false, false);
        pa7Var2.D = 10;
        pa7Var2.U = 1;
        pa7Var2.l0 = true;
        pa7Var2.m1 = r7(pa7Var.X);
        this.D0.Q.add(i, pa7Var2);
    }

    public final void Vb() {
        if (getParentActivity() == null) {
            return;
        }
        m41.b0(this).t(kh6.M0(2131743421, null), this.Da).j();
    }

    public final void Vc() {
        int i;
        os1 os1Var = this.n3;
        if (os1Var == null) {
            return;
        }
        os1Var.setTranslationX(n7() / 2.0f);
        this.n3.setTranslationY((((this.A0.getTranslationY() + this.R9) + this.Y9) - bm.M(4.0f)) + bm.M(28.0f));
        float i2 = Utilities.i(bm.A1(this.Y9, -this.n3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.n3.setAlpha(this.x3 * i2);
        os1 os1Var2 = this.n3;
        if (this.x3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        os1Var2.setVisibility(i);
        float U1 = bm.U1(0.5f, 1.0f, i2);
        this.n3.setScaleX(U1);
        this.n3.setScaleY(U1);
    }

    public final void W4() {
        vd2 vd2Var;
        iu1 iu1Var;
        int i;
        if (!this.Pc && this.U3 && this.A0.H && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof vd2) {
                        vd2Var = (vd2) childAt;
                        if (vd2Var.getMessageObject() != null && vd2Var.getMessageObject().k != null && vd2Var.getMessageObject().k.video_processing_pending) {
                            if (vd2Var.getCurrentPosition() != null) {
                                if (vd2Var.getMessageObject() != null && (vd2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = vd2Var.getCurrentPosition().l;
                                    if (vd2Var.getMessageObject().P3()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            vd2Var.getLocationInWindow(iArr);
                            float timeY = vd2Var.getTimeY() + iArr[1];
                            if (timeY >= bm.M(240.0f) && timeY <= (bm.q.y - bm.M(25.0f)) - bm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    vd2Var = null;
                    break;
                }
            }
            if (vd2Var != null) {
                this.Pc = true;
                iu1 iu1Var2 = new iu1(this, getParentActivity());
                iu1Var2.q(true);
                iu1Var2.L = Layout.Alignment.ALIGN_CENTER;
                iu1Var2.d = 3500L;
                iu1Var2.U = true;
                iu1Var2.e = true;
                iu1Var2.h = bm.M(150.0f);
                iu1Var2.r(8.0f);
                this.Q1 = iu1Var2;
                iu1Var2.u(kh6.M0(2131743186, null));
                this.Q1.l(this.L);
                this.m1.addView(this.Q1, k1f.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                vd2Var.getLocationInWindow(iArr);
                this.R1 = vd2Var.getTimeY() + iArr[1];
                this.Q1.setTranslationY(((-iu1Var.getTop()) - bm.M(120.0f)) + this.R1);
                this.Q1.p(0.0f, (vd2Var.P9 / 2.0f) + (-bm.M(16.0f)) + iArr[0] + vd2Var.R9);
                this.Q1.w();
                return;
            }
            bm.r(new xz(this, (byte) 12));
            bm.g3(new xz(this, (byte) 12), 2000L);
        }
    }

    public final void W5() {
        if (this.X3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.g4;
        if (i == 3) {
            tL_message.message = kh6.M0(2131745558, null);
        } else if (i == 9) {
            tL_message.message = kh6.M0(2131742384, null);
        } else {
            tL_message.message = kh6.M0(2131752645, null);
        }
        tL_message.id = 0;
        pa7 pa7Var = new pa7(this.currentAccount, tL_message, false, false);
        this.X3 = pa7Var;
        pa7Var.D = 10;
        pa7Var.U = 1;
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
            intent.putExtra("sms_body", sx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void W9() {
        this.R4 = true;
        if (this.E6) {
            ml7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new v40(messagesStorage, c(), this.l6, new oo1(this, (byte) 1), (byte) 11));
            return;
        }
        ml7 messagesStorage2 = getMessagesStorage();
        TLRPC.TL_messages_getUnreadMentions tL_messages_getUnreadMentions = new TLRPC.TL_messages_getUnreadMentions();
        tL_messages_getUnreadMentions.peer = getMessagesController().j1(this.l6);
        tL_messages_getUnreadMentions.limit = 1;
        if (this.x4) {
            tL_messages_getUnreadMentions.top_msg_id = (int) this.s4;
            tL_messages_getUnreadMentions.flags |= 1;
        }
        tL_messages_getUnreadMentions.add_offset = this.D6 - 1;
        getConnectionsManager().sendRequest(tL_messages_getUnreadMentions, new km(this, messagesStorage2, (byte) 16));
    }

    public final void Wa(Bundle bundle, pa7 pa7Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && we2.V(chat) && !we2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().M0(Long.valueOf(this.e.linked_monoforum_id)) != null && !we2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                xi7 messagesController = getMessagesController();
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
        TLRPC.Message message = pa7Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = gi3.n(peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final void Wb(vd2 vd2Var) {
        if (getParentActivity() != null && vd2Var != null && vd2Var.O9 != null && vd2Var.getPrimaryMessageObject() != null && vd2Var.getPrimaryMessageObject().k != null && vd2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().a4.getBoolean("bizbothint", false)) {
            getMessagesController().a4.edit().putBoolean("bizbothint", true).apply();
            if (!this.Ob) {
                this.Ob = true;
                if (this.O1 != null) {
                    return;
                }
                yl5 yl5Var = new yl5(getParentActivity(), 3);
                yl5Var.q(true);
                yl5Var.L = Layout.Alignment.ALIGN_NORMAL;
                yl5Var.d = -1L;
                yl5Var.U = true;
                yl5Var.e = true;
                yl5Var.j(true);
                yl5Var.r(8.0f);
                this.O1 = yl5Var;
                yl5Var.u(bm.V2(kh6.M0(2131748333, null)));
                this.O1.l(this.L);
                yl5 yl5Var2 = this.O1;
                yl5Var2.h = yl5.a(yl5Var2.getText(), this.O1.getTextPaint());
                this.m1.addView(this.O1, k1f.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.m1.post(new hk1(this, vd2Var, (byte) 6));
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
                ir1 ir1Var = new ir1(this, getResourceProvider(), getParentActivity());
                this.i1 = ir1Var;
                w7f.b(ir1Var, 0.02f, 1.2f);
                this.i1.setOnClickListener(new ym1(this, (byte) 14));
            }
            ir1 ir1Var2 = this.i1;
            if (ir1Var2 != null) {
                if (!z) {
                    ir1Var2.setVisibility(8);
                    return;
                }
                ir1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.t8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.t8.business_intro.title)) {
                    i = 2131749239;
                } else {
                    i = 2131749240;
                }
                String a0 = kh6.a0(null, null, i, bkc.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    p09 p09Var = new p09(a0.substring(indexOf2, indexOf));
                    if (p09Var.c != -1) {
                        p09Var.c = -1;
                        p09Var.invalidateSelf();
                    }
                    p09Var.a(503316480);
                    p09Var.setBounds(0, 0, p09Var.getIntrinsicWidth(), bm.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(p09Var), indexOf2, indexOf, 33);
                }
                this.i1.setCustomText(spannableStringBuilder);
                this.i1.setOverrideTextMaxWidth(yl5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.i1.getParent() != null && (!z || this.i1.getParent() != this.g1)) {
                    ((ViewGroup) this.i1.getParent()).removeView(this.i1);
                }
                if (z) {
                    ViewParent parent = this.i1.getParent();
                    LinearLayout linearLayout = this.g1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.i1, k1f.t(-1, -2, 80, 0, 10, 0, 0));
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
            hs1 hs1Var = this.A0;
            if (hs1Var != null) {
                hs1Var.invalidate();
            }
        }
    }

    public final void X5() {
        if (this.Y3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = kh6.M0(2131742385, null);
        tL_message.id = 0;
        pa7 pa7Var = new pa7(this.currentAccount, tL_message, false, false);
        this.Y3 = pa7Var;
        pa7Var.D = 10;
        pa7Var.U = 1;
    }

    public final ada X6() {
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
        return new ada(obj);
    }

    public boolean X7() {
        if (this.m1.getKeyboardHeight() > bm.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void X8(TLRPC.ReactionCount reactionCount) {
        M5(true);
        m4a.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Da);
    }

    public final void X9(boolean z) {
        TLRPC.Chat chat;
        if (this.Ga == null && (chat = this.e) != null && we2.k(chat) && this.a0 != null && !we2.p0(this.e)) {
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
            if (!chat.in_news && we2.r0(chat)) {
                i3 = nwb.Hi;
            } else {
                i3 = nwb.Di;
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
                dt1 dt1Var = this.E0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dt1Var, property, 0.1f);
                dt1 dt1Var2 = this.E0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(dt1Var2, property2, 0.1f);
                dt1 dt1Var3 = this.E0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(dt1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.J0, property, 1.0f), ObjectAnimator.ofFloat(this.J0, property2, 1.0f), ObjectAnimator.ofFloat(this.J0, property3, 1.0f));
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
        dt1 dt1Var4 = this.E0;
        if (!z && !this.F0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        dt1Var4.setVisibility(i2);
        ic6 ic6Var = this.G0;
        if (z || !this.F0) {
            i4 = 4;
        }
        ic6Var.setVisibility(i4);
        dt1 dt1Var5 = this.E0;
        if (!z && !this.F0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        dt1Var5.setScaleX(f3);
        ic6 ic6Var2 = this.G0;
        if (!z && this.F0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        ic6Var2.setScaleX(f4);
        dt1 dt1Var6 = this.E0;
        if (!z && !this.F0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        dt1Var6.setScaleY(f5);
        ic6 ic6Var3 = this.G0;
        if (!z && this.F0) {
            f8 = 1.0f;
        }
        ic6Var3.setScaleY(f8);
        dt1 dt1Var7 = this.E0;
        if (!z && !this.F0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        dt1Var7.setAlpha(f6);
        ic6 ic6Var4 = this.G0;
        if (!z && this.F0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        ic6Var4.setAlpha(f7);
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
        if (we2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().u1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !we2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = kh6.a0(null, null, 2131743935, gi3.s(-j2), kh6.E(j, ','));
                } else {
                    a0 = kh6.a0(null, null, 2131743918, gi3.s(-j2));
                }
                SpannableStringBuilder T2 = bm.T2(y7b.U0(a0, 1.0f, null));
                if (i2 > 0) {
                    str = kh6.M0(2131748207, null);
                }
                this.h1.b(true, true, T2, str, new View.OnClickListener(this) {
                    public final kw1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r4;
                        long j3 = j;
                        kw1 kw1Var = this.b;
                        switch (b) {
                            case 0:
                                kw1Var.I9(j3);
                                return;
                            default:
                                kw1Var.J9(j3);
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
                    xb2 xb2Var = this.h1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().N3()) {
                        i = 2131748316;
                    } else {
                        i = 2131748317;
                    }
                    xb2Var.b(z2, false, bm.V2(kh6.a0(null, null, i, gi3.s(this.l6))), kh6.M0(2131748273, null), new g20((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    xb2 xb2Var2 = this.h1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xb2Var2.b(z, false, bm.T2(y7b.U0(kh6.a0(null, null, 2131748315, gi3.s(this.l6), kh6.E(this.t8.send_paid_messages_stars, ',')), 1.0f, null)), kh6.M0(2131748207, null), new View.OnClickListener(this) {
                        public final kw1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r4;
                            long j32 = j3;
                            kw1 kw1Var = this.b;
                            switch (b) {
                                case 0:
                                    kw1Var.I9(j32);
                                    return;
                                default:
                                    kw1Var.J9(j32);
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
        pa7 pa7Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        pa7 pa7Var2 = this.H5;
        if (pa7Var2 != null && (message = pa7Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.x5 != null && pa7Var2 != null) {
            int i = pa7Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.Y5) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            bm.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (ta7.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                }
                if (z) {
                    this.Y5 = null;
                    ys1 ys1Var = this.a0;
                    if (ys1Var != null) {
                        ys1Var.M3 = null;
                        ys1Var.N3 = true;
                    }
                    ta7 ta7Var = this.x5;
                    if (ta7Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = ys1Var.getFieldText();
                        pa7 pa7Var3 = this.F5;
                        if (pa7Var3 == this.m4) {
                            pa7Var = null;
                        } else {
                            pa7Var = pa7Var3;
                        }
                        ta7Var.e(i2, null, fieldText, pa7Var, this.D5, this.H5);
                    }
                    B6();
                    D6();
                }
            }
        }
    }

    public final boolean Y5(android.view.View r94, boolean r95, boolean r96, float r97, float r98, boolean r99, boolean r100, boolean r101) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.Y5(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final boolean Y7() {
        if (we2.V(this.e) && !j8() && this.g4 == 0 && getMessagesController().F3()) {
            return true;
        }
        return false;
    }

    public final void Y8(vd2 vd2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        wz5 L = wz5.L(this, vd2Var);
        j2a j2aVar = new j2a(getParentActivity(), this.Da);
        L.p = new pn1(j2aVar, (byte) 0);
        if (z && getMessagesController().n4.x0.f) {
            L.b(2131231281, kh6.M0(2131742581, null), new um1(this, str, (byte) 9), false);
        }
        L.b(2131232113, kh6.M0(2131742736, null), new yn1(this, j2aVar, str, (byte) 1), false);
        if (z) {
            L.b(2131232364, kh6.M0(2131742454, null), new um1(this, str, (byte) 10), false);
            L.k();
            TLRPC.User user = userArr[0];
            if (user != null) {
                L.j(this.currentAccount, user.id, new hk1(this, userArr, (byte) 9));
            } else {
                L.p(13, -1, kh6.M0(2131742782, null));
            }
        }
        j2aVar.e(L);
        j2aVar.f(vd2Var, characterStyle, null, false);
        showDialog(j2aVar);
    }

    public final void Y9(pa7 pa7Var, boolean z, boolean z2) {
        if (pa7Var != null && pa7Var.r4()) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = pa7Var.R0;
            tL_messages_clickSponsoredMessage.media = z;
            tL_messages_clickSponsoredMessage.fullscreen = z2;
            getConnectionsManager().sendRequest(tL_messages_clickSponsoredMessage, null);
        }
    }

    public final void Ya() {
        ks1 ks1Var;
        if (this.Db != 0 && !this.Bb && (ks1Var = this.C0) != null) {
            ks1Var.G = true;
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
        String M0 = kh6.M0(2131752687, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131752688, null);
        alertDialog$Builder.j(kh6.M0(2131751364, null), new oe(runnable, (byte) 5));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            lxb.X(textView, nwb.q7, getResourceProvider());
        }
    }

    public final void Yc(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.Yc(boolean):void");
    }

    public final void Z4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.Z4():void");
    }

    public final int Z6(defpackage.pa7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.Z6(pa7):int");
    }

    public final boolean Z7() {
        if (this.e != null) {
            return getMessagesController().m2(this.e);
        }
        xi7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.t8;
        messagesController.getClass();
        return xi7.Q2(userFull);
    }

    public final void Z8(Object[] objArr, fdb fdbVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                m41 m41Var = new m41(fdbVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744434;
                } else {
                    i = 2131744435;
                }
                e41 q = m41Var.q(document, kh6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final or1 Z9(vd2 vd2Var, CharacterStyle characterStyle) {
        u11 u11Var = this.yc;
        if (u11Var != null) {
            u11Var.a(true);
            this.yc = null;
        }
        if (characterStyle != null && vd2Var != null && vd2Var.getMessageObject() != null) {
            or1 or1Var = new or1(this, vd2Var.getMessageObject().f1(), characterStyle, vd2Var, (byte) 0);
            this.yc = or1Var;
            return or1Var;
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
        dy6 mediaDataController = getMediaDataController();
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
            op9.p(textPaint, bm.M(15.0f));
            SpannableStringBuilder V2 = bm.V2(kh6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, bm.M(120.0f), TextUtils.TruncateAt.END)));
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
                m41 b0 = m41.b0(this);
                b0.getClass();
                xl8 xl8Var = new xl8(b0.X(), b0.c, null, V2);
                xl8Var.c.f(i2, 24, 24, null);
                e41 b = b0.b(xl8Var, 1780);
                b.l = true;
                i31 i31Var = b.e;
                i31Var.pillStyle = true;
                i31Var.f();
                b.a = 1313167187;
                this.sb = b;
                b.j();
                return;
            }
            if (i == 2131752272) {
                i3 = 2131232469;
            } else if (i == 2131752489) {
                i3 = 2131232455;
            } else {
                i3 = 2131232458;
            }
            Drawable mutate = getParentActivity().getResources().getDrawable(i3).mutate();
            m41 b02 = m41.b0(this);
            b02.getClass();
            e41 b2 = b02.b(new xl8(b02.X(), b02.c, mutate, V2), 1780);
            i31 i31Var2 = b2.e;
            b2.l = true;
            i31Var2.pillStyle = true;
            i31Var2.f();
            b2.a = 1313167187;
            if (i31Var2 instanceof xl8) {
                xl8 xl8Var2 = (xl8) i31Var2;
                xl8Var2.x = true;
                xl8Var2.a.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
                ((LinearLayout.LayoutParams) xl8Var2.b.getLayoutParams()).leftMargin = bm.M(10.0f);
                xl8Var2.requestLayout();
            }
            this.sb = b2;
            b2.j();
        }
    }

    public final void Zc() {
        pa7 pa7Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                hs1 hs1Var = this.A0;
                if (hs1Var != null) {
                    int childCount = hs1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.A0.getChildAt(i);
                        if (childAt instanceof vd2) {
                            pa7Var = ((vd2) childAt).getMessageObject();
                        } else {
                            pa7Var = null;
                        }
                        if (pa7Var != null && pa7Var.f1() < 0) {
                            long j = pa7Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.z();
                return;
            }
            pa7 pa7Var2 = SecretMediaViewer.d().g0;
            if (pa7Var2 != null && !pa7Var2.O3()) {
                MediaController.z();
                pa7Var2.f1();
            }
        }
    }

    public long a() {
        return this.l6;
    }

    public final void a5(boolean z) {
        TLRPC.ChatFull chatFull;
        String str;
        ue2 ue2Var = this.p8;
        if (ue2Var != null && (((str = this.z8) != null || this.A8) && this.f6)) {
            ptc.l(this.e, str, this.r8, Boolean.valueOf(!ue2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z8 = null;
            this.A8 = false;
            return;
        }
        if (this.z8 != null && z && (chatFull = this.s8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            lu2.u(null, 2131748648, m41.b0(this), 2131624081, 36);
            this.z8 = null;
        }
        this.q8 = !this.f6;
    }

    public final am8 a6(View view, xj1 xj1Var) {
        sm0 sm0Var;
        t45 t45Var;
        im0 k;
        gua simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        v45 v45Var = this.K;
        if (v45Var != null) {
            v45 v45Var2 = this.J;
            if (v45Var2 == null) {
                v45Var2 = v45Var;
            }
            t45 t45Var2 = new t45(v45Var2, v45Var);
            sm0Var = new sm0(t45Var2, t45Var2, t45Var2);
            sm0Var.k = true;
            sm0Var.j = S6();
            prc prcVar = this.l1;
            kw1 kw1Var = this.Ca;
            if (kw1Var == null) {
                kw1Var = this;
            }
            yu1 yu1Var = kw1Var.m1;
            sm0Var.h = prcVar;
            sm0Var.i = yu1Var;
            sm0Var.g = this.F;
            t45Var = t45Var2;
        } else {
            sm0Var = this.M;
            t45Var = null;
        }
        sm0 sm0Var2 = sm0Var;
        if (sm0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = v2e.k(this.Da);
        }
        return new am8(getParentActivity(), view, xj1Var, simpleMenuOverlay, sm0Var2, t45Var, k, this.x, this.Da);
    }

    public final int a7() {
        jq5 jq5Var = this.parentLayout;
        int i = 0;
        if (jq5Var == null || jq5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof kw1) && ((kw1) eVar).l6 == this.l6) {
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
        jq5 jq5Var = this.parentLayout;
        if (jq5Var == null) {
            return;
        }
        e backgroundFragment = jq5Var.getBackgroundFragment();
        if (backgroundFragment instanceof kw1) {
            kw1 kw1Var = (kw1) backgroundFragment;
            if (kw1Var.a() == this.l6) {
                finishFragment();
                kw1Var.k(i, 0, true, 0, true, 0);
                return;
            }
        }
        presentFragment(fa(i, this.l6));
    }

    public final void aa(pa7 pa7Var) {
        if (pa7Var != null && pa7Var.r4() && !pa7Var.u0) {
            pa7Var.u0 = true;
            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
            tL_messages_viewSponsoredMessage.random_id = pa7Var.R0;
            getConnectionsManager().sendRequest(tL_messages_viewSponsoredMessage, null);
            getMessagesController().getClass();
        }
    }

    public final void ab(pa7 pa7Var) {
        if (pa7Var == this.Kc) {
            this.Kc = null;
            Bd(true);
            return;
        }
        ui7 N1 = getMessagesController().N1(this.l6);
        if (N1 != null) {
            N1.a.remove(pa7Var);
        }
    }

    public final void ac() {
        TLRPC.Chat chat = this.e;
        if (chat != null) {
            boolean n0 = we2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (we2.N(chat2)) {
                    qh5 qh5Var = new qh5(a());
                    qh5Var.m0 = this;
                    presentFragment(qh5Var);
                    return;
                }
                return;
            } else if (we2.w(1, chat2)) {
                hj1 hj1Var = new hj1(a());
                hj1Var.m0 = this;
                presentFragment(hj1Var);
                return;
            } else {
                return;
            }
        }
        this.Aa = new ng2(this, this.Da);
        this.A0.setOnInterceptTouchListener(new zn0((byte) 23));
        Jb(this.m1, false);
        showDialog(this.Aa, new vm1(this, (byte) 1));
    }

    public final void ad(pa7 pa7Var, boolean z) {
        if (this.D0 == null) {
            return;
        }
        getNotificationCenter().d(new bg7(this, pa7Var, z, (byte) 9));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.K5));
        hashSet.add(Integer.valueOf(nwb.A5));
        hashSet.add(Integer.valueOf(nwb.q5));
        hashSet.add(Integer.valueOf(nwb.i5));
        hashSet.add(Integer.valueOf(nwb.h5));
        hashSet.add(Integer.valueOf(nwb.X9));
        hashSet.add(Integer.valueOf(nwb.da));
        hashSet.add(Integer.valueOf(nwb.oa));
        hashSet.add(Integer.valueOf(nwb.ia));
        hashSet.add(Integer.valueOf(nwb.na));
        hashSet.add(Integer.valueOf(nwb.ma));
        hashSet.add(Integer.valueOf(nwb.la));
        hashSet.add(Integer.valueOf(nwb.ka));
        hashSet.add(Integer.valueOf(nwb.ja));
        hashSet.add(Integer.valueOf(nwb.cd));
        hashSet.add(Integer.valueOf(nwb.gg));
        hashSet.add(Integer.valueOf(nwb.ae));
        hashSet.add(Integer.valueOf(nwb.Zd));
        hashSet.add(Integer.valueOf(nwb.J6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.yf));
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.uf));
        hashSet.add(Integer.valueOf(nwb.wf));
        hashSet.add(Integer.valueOf(nwb.vf));
        hashSet.add(Integer.valueOf(nwb.Je));
        hashSet.add(Integer.valueOf(nwb.kg));
        hashSet.add(Integer.valueOf(nwb.Ml));
        hashSet.add(Integer.valueOf(nwb.nf));
        hashSet.add(Integer.valueOf(nwb.Ve));
        hashSet.add(Integer.valueOf(nwb.t7));
        hashSet.add(Integer.valueOf(nwb.w7));
        hashSet.add(Integer.valueOf(nwb.wj));
        hashSet.add(Integer.valueOf(nwb.vj));
        hashSet.add(Integer.valueOf(nwb.zf));
        hashSet.add(Integer.valueOf(nwb.Sf));
        hashSet.add(Integer.valueOf(nwb.ag));
        hashSet.add(Integer.valueOf(nwb.Se));
        hashSet.add(Integer.valueOf(nwb.Tf));
        hashSet.add(Integer.valueOf(nwb.Pe));
        hashSet.add(Integer.valueOf(nwb.Ne));
        hashSet.add(Integer.valueOf(nwb.Le));
        hashSet.add(Integer.valueOf(nwb.Ke));
        hashSet.add(Integer.valueOf(nwb.v9));
        hashSet.add(Integer.valueOf(nwb.u9));
        hashSet.add(Integer.valueOf(nwb.q9));
        hashSet.add(Integer.valueOf(nwb.p9));
        hashSet.add(Integer.valueOf(nwb.o9));
        hashSet.add(Integer.valueOf(nwb.k9));
        hashSet.add(Integer.valueOf(nwb.m9));
        hashSet.add(Integer.valueOf(nwb.i9));
        hashSet.add(Integer.valueOf(nwb.j9));
        hashSet.add(Integer.valueOf(nwb.a9));
        hashSet.add(Integer.valueOf(nwb.Z8));
        hashSet.add(Integer.valueOf(nwb.X8));
        hashSet.add(Integer.valueOf(nwb.U8));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.Ib));
        hashSet.add(Integer.valueOf(nwb.od));
        hashSet.add(Integer.valueOf(nwb.Ob));
        hashSet.add(Integer.valueOf(nwb.Bd));
        hashSet.add(Integer.valueOf(nwb.ha));
        hashSet.add(Integer.valueOf(nwb.ga));
        hashSet.add(Integer.valueOf(nwb.fa));
        hashSet.add(Integer.valueOf(nwb.ea));
        hashSet.add(Integer.valueOf(nwb.Gc));
        hashSet.add(Integer.valueOf(nwb.hf));
        hashSet.add(Integer.valueOf(nwb.Ic));
        hashSet.add(Integer.valueOf(nwb.Hc));
        hashSet.add(Integer.valueOf(nwb.kf));
        hashSet.add(Integer.valueOf(nwb.jf));
        hashSet.add(Integer.valueOf(nwb.md));
        hashSet.add(Integer.valueOf(nwb.af));
        hashSet.add(Integer.valueOf(nwb.ld));
        hashSet.add(Integer.valueOf(nwb.Ze));
        hashSet.add(Integer.valueOf(nwb.Hb));
        hashSet.add(Integer.valueOf(nwb.Fc));
        hashSet.add(Integer.valueOf(nwb.Gb));
        hashSet.add(Integer.valueOf(nwb.Ec));
        hashSet.add(Integer.valueOf(nwb.Ld));
        hashSet.add(Integer.valueOf(nwb.Rb));
        hashSet.add(Integer.valueOf(nwb.Ce));
        hashSet.add(Integer.valueOf(nwb.Be));
        hashSet.add(Integer.valueOf(nwb.Cc));
        hashSet.add(Integer.valueOf(nwb.Ae));
        hashSet.add(Integer.valueOf(nwb.Bc));
        hashSet.add(Integer.valueOf(nwb.ze));
        hashSet.add(Integer.valueOf(nwb.Ac));
        hashSet.add(Integer.valueOf(nwb.ye));
        hashSet.add(Integer.valueOf(nwb.zc));
        hashSet.add(Integer.valueOf(nwb.xe));
        hashSet.add(Integer.valueOf(nwb.yc));
        hashSet.add(Integer.valueOf(nwb.we));
        hashSet.add(Integer.valueOf(nwb.xc));
        hashSet.add(Integer.valueOf(nwb.ve));
        hashSet.add(Integer.valueOf(nwb.wc));
        hashSet.add(Integer.valueOf(nwb.ue));
        hashSet.add(Integer.valueOf(nwb.vc));
        hashSet.add(Integer.valueOf(nwb.te));
        hashSet.add(Integer.valueOf(nwb.uc));
        hashSet.add(Integer.valueOf(nwb.se));
        hashSet.add(Integer.valueOf(nwb.tc));
        hashSet.add(Integer.valueOf(nwb.re));
        hashSet.add(Integer.valueOf(nwb.sc));
        hashSet.add(Integer.valueOf(nwb.qe));
        hashSet.add(Integer.valueOf(nwb.rc));
        hashSet.add(Integer.valueOf(nwb.pe));
        hashSet.add(Integer.valueOf(nwb.qc));
        hashSet.add(Integer.valueOf(nwb.me));
        hashSet.add(Integer.valueOf(nwb.oe));
        hashSet.add(Integer.valueOf(nwb.ne));
        hashSet.add(Integer.valueOf(nwb.le));
        hashSet.add(Integer.valueOf(nwb.mc));
        hashSet.add(Integer.valueOf(nwb.ke));
        hashSet.add(Integer.valueOf(nwb.lc));
        hashSet.add(Integer.valueOf(nwb.je));
        hashSet.add(Integer.valueOf(nwb.kc));
        hashSet.add(Integer.valueOf(nwb.ie));
        hashSet.add(Integer.valueOf(nwb.dc));
        hashSet.add(Integer.valueOf(nwb.cc));
        hashSet.add(Integer.valueOf(nwb.he));
        hashSet.add(Integer.valueOf(nwb.ge));
        hashSet.add(Integer.valueOf(nwb.ec));
        hashSet.add(Integer.valueOf(nwb.gc));
        hashSet.add(Integer.valueOf(nwb.fc));
        hashSet.add(Integer.valueOf(nwb.de));
        hashSet.add(Integer.valueOf(nwb.ce));
        hashSet.add(Integer.valueOf(nwb.fe));
        hashSet.add(Integer.valueOf(nwb.jc));
        hashSet.add(Integer.valueOf(nwb.ee));
        hashSet.add(Integer.valueOf(nwb.be));
        hashSet.add(Integer.valueOf(nwb.ic));
        hashSet.add(Integer.valueOf(nwb.hc));
        hashSet.add(Integer.valueOf(nwb.Yd));
        hashSet.add(Integer.valueOf(nwb.Xd));
        hashSet.add(Integer.valueOf(nwb.Yb));
        hashSet.add(Integer.valueOf(nwb.Ud));
        hashSet.add(Integer.valueOf(nwb.Xb));
        hashSet.add(Integer.valueOf(nwb.Td));
        hashSet.add(Integer.valueOf(nwb.Sd));
        hashSet.add(Integer.valueOf(nwb.Wb));
        hashSet.add(Integer.valueOf(nwb.Rd));
        hashSet.add(Integer.valueOf(nwb.Vb));
        hashSet.add(Integer.valueOf(nwb.Qd));
        hashSet.add(Integer.valueOf(nwb.Ub));
        hashSet.add(Integer.valueOf(nwb.Pd));
        hashSet.add(Integer.valueOf(nwb.Od));
        hashSet.add(Integer.valueOf(nwb.Md));
        hashSet.add(Integer.valueOf(nwb.Id));
        hashSet.add(Integer.valueOf(nwb.Qb));
        hashSet.add(Integer.valueOf(nwb.Hd));
        hashSet.add(Integer.valueOf(nwb.Qc));
        hashSet.add(Integer.valueOf(nwb.Gd));
        hashSet.add(Integer.valueOf(nwb.Pb));
        hashSet.add(Integer.valueOf(nwb.Fd));
        hashSet.add(Integer.valueOf(nwb.nd));
        hashSet.add(Integer.valueOf(nwb.Ed));
        hashSet.add(Integer.valueOf(nwb.Dd));
        hashSet.add(Integer.valueOf(nwb.Cd));
        hashSet.add(Integer.valueOf(nwb.Ad));
        hashSet.add(Integer.valueOf(nwb.zd));
        hashSet.add(Integer.valueOf(nwb.yd));
        hashSet.add(Integer.valueOf(nwb.xd));
        hashSet.add(Integer.valueOf(nwb.wd));
        hashSet.add(Integer.valueOf(nwb.qa));
        hashSet.add(Integer.valueOf(nwb.r7));
        hashSet.add(Integer.valueOf(nwb.zb));
        hashSet.add(Integer.valueOf(nwb.vd));
        hashSet.add(Integer.valueOf(nwb.ud));
        hashSet.add(Integer.valueOf(nwb.Mb));
        hashSet.add(Integer.valueOf(nwb.td));
        hashSet.add(Integer.valueOf(nwb.sd));
        hashSet.add(Integer.valueOf(nwb.rd));
        hashSet.add(Integer.valueOf(nwb.Lb));
        hashSet.add(Integer.valueOf(nwb.Kb));
        hashSet.add(Integer.valueOf(nwb.qd));
        hashSet.add(Integer.valueOf(nwb.pd));
        hashSet.add(Integer.valueOf(nwb.Jb));
        hashSet.add(Integer.valueOf(nwb.kd));
        hashSet.add(Integer.valueOf(nwb.jd));
        hashSet.add(Integer.valueOf(nwb.Fb));
        hashSet.add(Integer.valueOf(nwb.Eb));
        hashSet.add(Integer.valueOf(nwb.Db));
        hashSet.add(Integer.valueOf(nwb.Cb));
        hashSet.add(Integer.valueOf(nwb.Bb));
        hashSet.add(Integer.valueOf(nwb.Ab));
        hashSet.add(Integer.valueOf(nwb.Yc));
        hashSet.add(Integer.valueOf(nwb.Wc));
        hashSet.add(Integer.valueOf(nwb.Vc));
        hashSet.add(Integer.valueOf(nwb.dd));
        hashSet.add(Integer.valueOf(nwb.bd));
        hashSet.add(Integer.valueOf(nwb.ad));
        hashSet.add(Integer.valueOf(nwb.sb));
        hashSet.add(Integer.valueOf(nwb.rb));
        hashSet.add(Integer.valueOf(nwb.Uc));
        hashSet.add(Integer.valueOf(nwb.ra));
        hashSet.add(Integer.valueOf(nwb.o8));
        hashSet.add(Integer.valueOf(nwb.n8));
        hashSet.add(Integer.valueOf(nwb.m8));
        hashSet.add(Integer.valueOf(nwb.l8));
        hashSet.add(Integer.valueOf(nwb.k8));
        hashSet.add(Integer.valueOf(nwb.j8));
        hashSet.add(Integer.valueOf(nwb.i8));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.gd));
        hashSet.add(Integer.valueOf(nwb.fd));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.pa));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.B8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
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
        ofa d = ofa.d(messageMedia, this.l6, this.F5, this.m4, null, null, z, i2);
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
        if (this.N1 == null && we2.n0(this.e) && (N0 = getMessagesController().N0(this.e.id)) != null && this.a0 != null && getParentActivity() != null && (stickerSet = N0.emojiset) != null) {
            ct1 ct1Var = this.d1;
            if (ct1Var == null || ct1Var.getVisibility() != 0) {
                am5 am5Var = am5.n;
                if (am5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (a0 = getMediaDataController().a0(stickerSet)) != null && !a0.documents.isEmpty()) {
                        j = a0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        am5Var.b();
                        yl5 yl5Var = new yl5(getParentActivity(), 3);
                        this.N1 = yl5Var;
                        yl5Var.j(true);
                        this.N1.q(true);
                        yl5 yl5Var2 = this.N1;
                        yl5Var2.L = Layout.Alignment.ALIGN_CENTER;
                        yl5Var2.r(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new bn(j, this.N1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new pgc(bm.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.N1.u(bm.J2(kh6.M0(2131749180, null), spannableStringBuilder, "%s"));
                        yl5 yl5Var3 = this.N1;
                        yl5Var3.h = yl5.a(yl5Var3.getText(), this.N1.getTextPaint());
                        yl5 yl5Var4 = this.N1;
                        yl5Var4.d = -1L;
                        yl5Var4.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
                        this.N1.l(this.L);
                        bm.g3(new mq1(this, (byte) 5), 300L);
                    }
                }
            }
        }
    }

    public final void b6() {
        if (this.h == null && this.M2 == null && getParentActivity() != null) {
            wt1 wt1Var = new wt1(this, getParentActivity());
            this.M2 = wt1Var;
            wt1Var.setTag(1);
            this.b1.addView(this.M2, k1f.o(-1, 48));
            this.b1.i(1, this.M2);
            this.b1.h(this.M2);
            this.M2.setOnClickListener(new ym1(this, (byte) 11));
            this.M2.setEnabled(!isInPreviewMode());
            this.M2.setBackground(nwb.M0(false));
            im8 im8Var = new im8(getParentActivity(), this.Da);
            this.O2 = im8Var;
            this.M2.addView(im8Var, k1f.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.M2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.U2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.U2.setTextColor(getThemedColor(nwb.We));
            this.U2.setTypeface(bm.o());
            this.M2.addView(this.U2, k1f.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                jw1 jw1Var = new jw1(this, getParentActivity());
                jw1[] jw1VarArr = this.R2;
                jw1VarArr[i] = jw1Var;
                jw1Var.setTextSize(14);
                lxb.W(jw1VarArr[i], nwb.We, getResourceProvider());
                jw1VarArr[i].setTypeface(bm.o());
                this.M2.addView(jw1VarArr[i], k1f.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                xt1 xt1Var = new xt1((byte) 0, getParentActivity(), this);
                qua[] quaVarArr = this.S2;
                quaVarArr[i] = xt1Var;
                xt1Var.setTextSize(14);
                lxb.W(quaVarArr[i], nwb.Xe, getResourceProvider());
                this.M2.addView(quaVarArr[i], k1f.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                yv1 yv1Var = new yv1(this, getParentActivity());
                yv1[] yv1VarArr = this.T2;
                yv1VarArr[i] = yv1Var;
                this.M2.addView(yv1Var, k1f.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                yt1 yt1Var = new yt1(getParentActivity());
                lf0[] lf0VarArr = this.Q2;
                lf0VarArr[i] = yt1Var;
                yt1Var.setBlurAllowed(true);
                lf0VarArr[i].setRoundRadius(bm.M(2.0f));
                this.M2.addView(lf0VarArr[i], k1f.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    jw1VarArr[i].setVisibility(4);
                    yv1VarArr[i].setVisibility(4);
                    quaVarArr[i].setVisibility(4);
                    lf0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.a3 = imageView;
            imageView.setImageResource(2131232307);
            ImageView imageView2 = this.a3;
            int i2 = nwb.Ue;
            iwb resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            lxb.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.a3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.a3.setContentDescription(kh6.M0(2131754718, null));
            this.a3.setVisibility(4);
            this.a3.setAlpha(0.0f);
            this.a3.setScaleX(0.4f);
            this.a3.setScaleY(0.4f);
            ImageView imageView4 = this.a3;
            int i3 = nwb.x7;
            lxb.R(imageView4, nwb.f0(getThemedColor(i3) & 436207615, 1, -1), null, lxb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.a3, k1f.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.a3.setOnClickListener(new ym1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.Y2 = imageView5;
            imageView5.setImageResource(2131231992);
            lxb.s(this.Y2, i2, getResourceProvider(), mode);
            this.Y2.setScaleType(scaleType);
            this.Y2.setVisibility(8);
            this.Y2.setContentDescription(kh6.M0(2131751999, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Da);
            this.Z2 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.Z2.setSize(bm.M(16.0f));
            this.Z2.setStrokeWidth(2.0f);
            this.Z2.setProgressColor(getThemedColor(nwb.Ve));
            this.M2.addView(this.Z2, k1f.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            lxb.R(this.Y2, nwb.f0(getThemedColor(i3) & 436207615, 1, bm.M(14.0f)), null, lxb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.Y2, k1f.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.Y2.setOnClickListener(new ym1(this, (byte) 13));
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
            rg0 L6 = L6(i, false);
            if (L6 instanceof vd2) {
                vd2 vd2Var = (vd2) L6;
                cd9 cd9Var = vd2Var.N;
                TLRPC.MessagePeerReaction L1 = vd2Var.getMessageObject().L1();
                if (L1 != null && (cd9Var.H || L1.big)) {
                    xc9.d(this, null, L6, null, 0.0f, 0.0f, bd9.d(L1.reaction), this.currentAccount, !L1.big ? 1 : 0);
                    xc9.f();
                }
                cd9Var.H = false;
                pa7 pa7Var = vd2Var.S5;
                if (pa7Var != null) {
                    pa7Var.i5();
                }
            } else if (L6 instanceof pm1) {
                pm1 pm1Var = (pm1) L6;
                cd9 cd9Var2 = pm1Var.E0;
                TLRPC.MessagePeerReaction L12 = pm1Var.getMessageObject().L1();
                if (L12 != null && (cd9Var2.H || L12.big)) {
                    xc9.d(this, null, L6, null, 0.0f, 0.0f, bd9.d(L12.reaction), this.currentAccount, !L12.big ? 1 : 0);
                    xc9.f();
                }
                cd9Var2.H = false;
                pa7 pa7Var2 = pm1Var.P0;
                if (pa7Var2 != null) {
                    pa7Var2.i5();
                }
            }
        }
    }

    public final boolean ba() {
        pa7 pa7Var;
        fn fnVar;
        pa7 pa7Var2;
        ImageReceiver photoImage;
        fn m;
        boolean z;
        vd2 vd2Var;
        boolean z2;
        if (this.A0 != null && ((pa7Var = MediaController.z().v0) == null || pa7.L4(pa7Var.k))) {
            yl5 yl5Var = this.I2;
            ArrayList arrayList = null;
            if (yl5Var != null && yl5Var.W && (vd2Var = this.fc) != null) {
                ImageReceiver photoImage2 = vd2Var.getPhotoImage();
                fnVar = photoImage2.m();
                if (fnVar != null) {
                    pa7Var2 = vd2Var.getMessageObject();
                    if (photoImage2.x() + vd2Var.getTop() > this.A0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.O8 = z2;
                } else {
                    pa7Var2 = null;
                }
            } else {
                fnVar = null;
                pa7Var2 = null;
            }
            if (pa7Var2 == null) {
                int childCount = this.A0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof vd2) {
                        vd2 vd2Var2 = (vd2) childAt;
                        pa7 messageObject = vd2Var2.getMessageObject();
                        boolean h4 = messageObject.h4();
                        if (!messageObject.g4() && !messageObject.S4() && ((pa7.L4(messageObject.k) || h4) && messageObject.r0 == null && (m = (photoImage = vd2Var2.getPhotoImage()).m()) != null)) {
                            float top = childAt.getTop() + photoImage.M0;
                            float f = photoImage.O0 + top;
                            if (f >= 0.0f && top <= this.A0.getMeasuredHeight()) {
                                if (pa7Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.O8 = z;
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    pa7Var2 = messageObject;
                                    fnVar = m;
                                    break;
                                }
                                pa7Var2 = messageObject;
                                fnVar = m;
                            }
                        }
                    }
                    i++;
                }
            }
            if (pa7Var2 != null && !MediaController.z().H(pa7Var2)) {
                G7(true);
                if (pa7Var2.h4()) {
                    boolean V = MediaController.z().V(pa7Var2);
                    MediaController z3 = MediaController.z();
                    if (V) {
                        arrayList = j6(pa7Var2, false);
                    }
                    z3.u0(arrayList, false);
                    return V;
                }
                bna.C(true);
                pa7Var2.b0 = fnVar.n();
                pa7Var2.d0 = fnVar.o();
                fnVar.stop();
                if (PhotoViewer.O0(pa7Var2)) {
                    PhotoViewer.m9.M();
                }
                return MediaController.z().V(pa7Var2);
            }
        }
        return false;
    }

    public final void bb(pa7 pa7Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(pa7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            tu1 tu1Var = this.D0;
            if (tu1Var != null && !tu1Var.O) {
                tu1Var.s(tu1Var.K + indexOf);
            }
        }
    }

    public final void bc(boolean z, pa7 pa7Var, pa7 pa7Var2, ArrayList arrayList, TLRPC.WebPage webPage, zv1 zv1Var, boolean z2, boolean z3) {
        cc(z, pa7Var, pa7Var2, arrayList, webPage, true, 0, zv1Var, z2, 0L, null, z3);
    }

    public final void bd(pa7 pa7Var, boolean z) {
        pa7 pa7Var2;
        if (this.D0 != null && this.fragmentView != null) {
            ka7 ka7Var = (ka7) this.P6.f(pa7Var.d1());
            if (ka7Var != null) {
                ArrayList arrayList = ka7Var.d;
                js1 js1Var = this.B0;
                if (js1Var != null) {
                    js1Var.U(ka7Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((pa7) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((pa7) arrayList.get(i)).H = true;
                    }
                }
                this.D0.J(true);
                return;
            }
            pa7 pa7Var3 = (pa7) this.G6[0].get(pa7Var.f1());
            if (z) {
                pa7Var.M1 = true;
                pa7Var.H = true;
            }
            if (this.D0.O) {
                wn6 wn6Var = this.Qb;
                if (wn6Var != null) {
                    pa7Var2 = (pa7) wn6Var.f(pa7Var.f1());
                } else {
                    pa7Var2 = null;
                }
                int indexOf = this.D0.Q.indexOf(pa7Var2);
                if (pa7Var2 != null && z) {
                    pa7Var2.M1 = true;
                    pa7Var2.H = true;
                }
                if (indexOf >= 0) {
                    tu1 tu1Var = this.D0;
                    tu1Var.g(tu1Var.K + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.M6.indexOf(pa7Var3);
            if (indexOf2 >= 0) {
                tu1 tu1Var2 = this.D0;
                tu1Var2.g(tu1Var2.K + indexOf2);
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
                long e1 = ((pa7) arrayList.get(i3)).e1();
                if (j != e1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((pa7) arrayList.remove(i2));
                        }
                        Collections.sort(arrayList2, new wa((byte) 22));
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
                    arrayList3.add((pa7) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void c6() {
        int i;
        int i2;
        if (this.g3 == null && getParentActivity() != null) {
            bt1 bt1Var = new bt1(this, getParentActivity(), (byte) 1);
            this.g3 = bt1Var;
            bt1Var.setClickable(false);
            this.g3.setWillNotDraw(false);
            this.Gd.s(4, false, false);
            this.g3.setClipToPadding(false);
            io ioVar = new io(getParentActivity(), true, true, true);
            this.j3 = ioVar;
            t63 t63Var = t63.h;
            ioVar.b(0.25f, 280L, t63Var);
            this.j3.setTextSize(bm.M(15.0f));
            this.j3.setTypeface(bm.o());
            lxb.U(this.j3, nwb.qf, getResourceProvider());
            this.j3.setGravity(3);
            this.g3.addView(this.j3, k1f.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.W.addView(this.g3, k1f.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            io ioVar2 = new io(getParentActivity(), true, false, true);
            this.k3 = ioVar2;
            ioVar2.b(0.0f, 420L, t63Var);
            this.k3.setScaleProperty(0.7f);
            this.k3.setTextSize(bm.M(15.0f));
            this.k3.setGravity(5);
            this.k3.setTypeface(bm.o());
            lxb.U(this.k3, nwb.o6, getResourceProvider());
            io ioVar3 = this.k3;
            if (this.Dd.f) {
                i = 2131745482;
            } else {
                i = 2131745481;
            }
            ioVar3.setText(kh6.M0(i, null));
            io ioVar4 = this.k3;
            ioVar4.n = false;
            ioVar4.setPadding(bm.M(15.33f), 0, bm.M(15.33f), 0);
            this.k3.setOnClickListener(new ym1(this, (byte) 2));
            this.k3.setAlpha(0.5f);
            this.k3.setClickable(false);
            this.g3.addView(this.k3, k1f.e(-2, -1, 117));
            io ioVar5 = new io(getParentActivity(), true, true, true);
            this.l3 = ioVar5;
            ioVar5.setGravity(17);
            this.l3.setTypeface(bm.o());
            lxb.U(this.l3, nwb.sf, getResourceProvider());
            this.l3.setTextSize(bm.M(15.0f));
            io ioVar6 = this.l3;
            int i3 = nwb.d6;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = nwb.i6;
            lxb.R(ioVar6, nwb.g0(themedColor, nwb.v(themedColor2, getThemedColor(i4))), lxb.M(i3), lxb.p(i3, i4), getResourceProvider());
            io ioVar7 = this.l3;
            if (this.D0.O) {
                i2 = 2131745547;
            } else {
                i2 = 2131745530;
            }
            ioVar7.setText(kh6.M0(i2, null));
            this.l3.setOnClickListener(new ym1(this, (byte) 3));
            this.l3.setVisibility(8);
            this.l3.setAlpha(0.0f);
            this.g3.addView(this.l3, k1f.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!we2.T(chat) || this.e.megagroup) && this.g4 != 7 && !we2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.i3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.i3.setImageResource(2131232427);
                lxb.s(this.i3, nwb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.i3;
                int i5 = nwb.z8;
                lxb.R(imageView2, nwb.f0(getThemedColor(i5), 1, -1), null, lxb.M(i5), getResourceProvider());
                this.g3.addView(this.i3, k1f.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.i3.setOnClickListener(new ym1(this, (byte) 4));
                this.i3.setContentDescription(kh6.M0(2131754775, null));
            }
            if (this.g4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.h3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.h3.setImageResource(2131232086);
                lxb.s(this.h3, nwb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.h3;
                int i6 = nwb.z8;
                lxb.R(imageView4, nwb.f0(getThemedColor(i6), 1, -1), null, lxb.M(i6), getResourceProvider());
                this.g3.addView(this.h3, k1f.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.h3.setOnClickListener(new ym1(this, (byte) 5));
                this.h3.setContentDescription(kh6.M0(2131748803, null));
            }
        }
    }

    public final defpackage.el8 c7(defpackage.pa7 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.c7(pa7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):el8");
    }

    public final boolean c8() {
        int i = this.g4;
        if (((i == 0 && this.s4 == 0) || i == 3) && this.l6 == getUserConfig().e() && !b8()) {
            return true;
        }
        return false;
    }

    public final void c9(long j, boolean z, boolean z2) {
        if (!bm.F1(getParentActivity())) {
            return;
        }
        esb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void ca(pa7 pa7Var) {
        e eVar;
        kw1 kw1Var;
        jq5 jq5Var = this.parentLayout;
        if (jq5Var == null) {
            return;
        }
        long j = pa7Var.k.action.channel_id;
        if (jq5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        jq5 jq5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof kw1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = jq5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) jq5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof kw1) {
                    ((ActionBarLayout) jq5Var2).b(indexOf, new kw1(j07.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) jq5Var2).b(indexOf, new ProfileActivity(j07.k(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof eb2) {
                    ((ActionBarLayout) jq5Var2).b(indexOf, new eb2(j07.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ai2) {
                    if (((ai2) eVar2).e1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) jq5Var2).b(indexOf, new ai2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            kw1Var = this;
        } else {
            kw1Var = this;
            bm.f3(new nf7(kw1Var, eVar, pa7Var, jq5Var2, (byte) 27));
        }
        bm.g3(new fp0(kw1Var, j, (byte) 1), 1000L);
    }

    @Override
    public final boolean canBeginSlide() {
        z8c z8cVar;
        q99 q99Var;
        dy1 dy1Var;
        if ((this.g4 != 5 || (!this.M6.isEmpty() && this.s4 != 0)) && (((z8cVar = this.n0) == null || (z8cVar.y <= 0.0f && !z8cVar.c0)) && !this.A9 && !this.Dd.f && this.M9)) {
            ys1 ys1Var = this.a0;
            if (!ys1Var.u3 && ((!ys1Var.d1 || (dy1Var = ys1Var.f1) == null || dy1Var.getVisibility() != 0) && ((!ys1Var.J0() || !ys1Var.m0.w) && !e.hasSheets(ys1Var.E3) && this.ma == 0.0f && ((q99Var = this.wa) == null || !q99Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb(pa7 pa7Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(pa7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            tu1 tu1Var = this.D0;
            if (tu1Var != null && !tu1Var.O) {
                tu1Var.K(tu1Var.K + indexOf, true);
            }
        }
    }

    public final void cc(boolean r31, defpackage.pa7 r32, defpackage.pa7 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.zv1 r38, boolean r39, long r40, defpackage.bd7 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.cc(boolean, pa7, pa7, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, zv1, boolean, long, bd7, boolean):void");
    }

    public final void cd() {
        o8 o8Var;
        int i;
        if (this.h != null) {
            return;
        }
        hs1 hs1Var = this.A0;
        qs1 qs1Var = this.X1;
        if ((qs1Var != null && qs1Var.K) || ((o8Var = this.i9) != null && o8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        hs1Var.setImportantForAccessibility(i);
    }

    @Override
    public final android.view.View createView(android.content.Context r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.createView(android.content.Context):android.view.View");
    }

    public final void d5(boolean z) {
        bj7 bj7Var;
        if (this.d4 == 2 && (bj7Var = this.b4) != null) {
            String str = this.J3;
            o97 o97Var = bj7Var.F;
            if (!TextUtils.equals(bj7Var.y, str)) {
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
                bm.r(o97Var);
                feb febVar = bj7Var.E;
                if (febVar != null && febVar.I != 0) {
                    ConnectionsManager.getInstance(febVar.c).cancelRequest(febVar.I, true);
                    febVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    bj7Var.y = str;
                    bj7Var.E = new feb(bj7Var.r, str2, trim);
                    if (z) {
                        o97Var.run();
                    } else {
                        bm.g3(o97Var, 1000L);
                    }
                }
                feb febVar2 = bj7Var.E;
                if (febVar2 != null && febVar2.J > 0) {
                    bj7Var.f();
                }
            }
        }
    }

    public final void d6() {
        if (this.s2 == null && this.I1 == null) {
            bo4 bo4Var = new bo4(getParentActivity(), this.Da);
            this.r2 = bo4Var;
            bo4Var.setViewType(7);
            kbb kbbVar = new kbb(getParentActivity(), this.r2, 1, null);
            this.s2 = kbbVar;
            kbbVar.setClickable(true);
            this.s2.d.setText(kh6.M0(2131747837, null));
            this.s2.setVisibility(8);
            this.s2.addView(this.r2, 0);
            this.s2.e(true, false);
            this.Z3.addView(this.s2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            jk5 jk5Var = new jk5(this.currentAccount, this.resourceProvider, parentActivity);
            this.I1 = jk5Var;
            jk5Var.setOnHashtagClickListener(new tm1(this, (byte) 1));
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
        x9c x9cVar = this.g2;
        if (x9cVar != null && x9cVar.U && x9cVar.a.f) {
            return true;
        }
        return false;
    }

    public final void d9() {
        U5(false);
        boolean z = this.fragmentBeginToShow;
        hs1 hs1Var = this.A0;
        if (!z) {
            hs1Var.X1 = false;
            hs1Var.Y1 = false;
            hs1Var.setEmptyView(this.f1);
            hs1 hs1Var2 = this.A0;
            hs1Var2.X1 = true;
            hs1Var2.Y1 = true;
            return;
        }
        hs1Var.setEmptyView(this.f1);
    }

    public final void da(boolean z) {
        int i;
        if (this.A0 != null) {
            ArrayList arrayList = this.M6;
            if (!arrayList.isEmpty() && !this.Va.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((pa7) arrayList.get(i)).r4()) {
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
            xz xzVar = this.n8;
            if (xzVar != null) {
                bm.r(xzVar);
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
        bc(true, null, null, arrayList, null, null, false, true);
    }

    public final void dd(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.D0.M((pa7) arrayList.get(i), false, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        pa7 pa7Var;
        TLRPC.MessageReplies messageReplies;
        pa7 pa7Var2;
        jq5 jq5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull Y1;
        TLRPC.User X1;
        boolean z;
        TLRPC.User X12;
        cs1 cs1Var;
        ys1 ys1Var;
        TLRPC.Chat chat;
        jw3 editField;
        boolean z2;
        boolean z3;
        fdb fdbVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        ys1 ys1Var2;
        kw1 kw1Var = this;
        if (i == dv7.C) {
            kw1Var.u6(objArr);
            return;
        }
        if (i == dv7.o4) {
            hs1 hs1Var = kw1Var.A0;
            if (hs1Var != null) {
                hs1Var.m1();
            }
            q97 q97Var = kw1Var.la;
            if (q97Var != null) {
                q97Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == dv7.H) {
                if (((Integer) objArr[0]).intValue() == kw1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        kw1Var.finishFragment();
                        i5.b(kw1Var.currentAccount);
                    }
                }
            } else if (i == dv7.v3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                o51 o51Var = kw1Var.Y1;
                if (o51Var != null && o51Var.isShowing()) {
                    kw1Var.Y1.W(true);
                }
                if (z2 && (ys1Var2 = kw1Var.a0) != null && ys1Var2.T0()) {
                    kw1Var.a0.M0(true);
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
                        Dialog dialog = kw1Var.visibleDialog;
                        if ((dialog instanceof fdb) && (tL_messages_stickerSet = (fdbVar = (fdb) dialog).I1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            fdbVar.I1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (fdbVar.j1 != null) {
                                fdbVar.Q0();
                                fdbVar.O0();
                                fdbVar.j1.f();
                            }
                            fdbVar.N0();
                            dy6.d0(fdbVar.a).s1(fdbVar.I1);
                            fdbVar.y0();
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
                                    m41 m41Var = new m41(fdbVar.c, kw1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744434;
                                    } else {
                                        i3 = 2131744435;
                                    }
                                    e41 q = m41Var.q(document, kh6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final fdb fdbVar2 = new fdb(kw1Var.getParentActivity(), kw1Var, tL_inputStickerSetID, null, kw1Var.a0, kw1Var.Da);
                            final boolean z6 = z3;
                            kw1Var = this;
                            fdbVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    kw1.this.Z8(objArr, fdbVar2, z6, stickerSet2);
                                }
                            });
                            kw1Var.showDialog(fdbVar2);
                        }
                    }
                }
            } else if (i == dv7.n4) {
                hs1 hs1Var2 = kw1Var.A0;
                if (hs1Var2 != null) {
                    hs1Var2.m1();
                }
                TextView textView = kw1Var.f3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    qua quaVar = kw1Var.S2[i5];
                    if (quaVar != null) {
                        quaVar.invalidate();
                    }
                }
                qs1 qs1Var = kw1Var.X1;
                if (qs1Var != null) {
                    qs1Var.getListView().m1();
                }
                cv cvVar = kw1Var.a4;
                if (cvVar != null) {
                    cvVar.m1();
                }
                UndoView undoView = kw1Var.N3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                ys1 ys1Var3 = kw1Var.a0;
                if (ys1Var3 != null && (editField = ys1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                yv1[] yv1VarArr = kw1Var.T2;
                yv1 yv1Var = yv1VarArr[0];
                if (yv1Var != null) {
                    yv1Var.invalidate();
                }
                yv1 yv1Var2 = yv1VarArr[1];
                if (yv1Var2 != null) {
                    yv1Var2.invalidate();
                }
            } else if (i == dv7.V1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == dv7.i1) {
                Long l = (Long) objArr[0];
                if (kw1Var.s8 != null && (chat = kw1Var.e) != null && chat.id == l.longValue()) {
                    kw1Var.s8.online_count = ((Integer) objArr[1]).intValue();
                    cs1 cs1Var2 = kw1Var.p1;
                    if (cs1Var2 != null) {
                        cs1Var2.m();
                        kw1Var.p1.n(false);
                    }
                }
            } else if (i == dv7.F) {
                if (((Long) objArr[0]).longValue() == kw1Var.l6 && (ys1Var = kw1Var.a0) != null) {
                    ys1Var.G2(false, true);
                }
            } else if (i == dv7.l3) {
                ys1 ys1Var4 = kw1Var.a0;
                if (ys1Var4 != null) {
                    ys1Var4.H2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = xi7.w5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (kw1Var.e != null) {
                        TLRPC.Chat M0 = kw1Var.getMessagesController().M0(Long.valueOf(kw1Var.e.id));
                        if (M0 != null) {
                            kw1Var.e = M0;
                        }
                    } else if (kw1Var.f != null && (X1 = kw1Var.getMessagesController().X1(Long.valueOf(kw1Var.f.id))) != null) {
                        kw1Var.f = X1;
                    }
                    kw1Var.yd(true);
                }
                if (!kw1Var.j8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (kw1Var.e != null && (cs1Var = kw1Var.p1) != null) {
                        cs1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    kw1Var.s();
                    kw1Var.Id(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && kw1Var.e != null) {
                    kw1Var.Z7();
                    TLRPC.Chat M02 = kw1Var.getMessagesController().M0(Long.valueOf(kw1Var.e.id));
                    if (M02 != null) {
                        kw1Var.e = M02;
                        kw1Var.Z7();
                        z = !kw1Var.j8();
                        kw1Var.Qc(false);
                        ys1 ys1Var5 = kw1Var.a0;
                        if (ys1Var5 != null) {
                            ys1Var5.L1(kw1Var.currentAccount, kw1Var.l6);
                        }
                        o54 o54Var = kw1Var.T3;
                        if (o54Var != null) {
                            o54Var.i();
                        }
                    }
                }
                TLRPC.User user = kw1Var.f;
                if (user != null && bkc.w(user) && (X12 = kw1Var.getMessagesController().X1(Long.valueOf(kw1Var.f.id))) != null) {
                    kw1Var.f = X12;
                }
                if (kw1Var.g2 != null) {
                    boolean I4 = kw1Var.I4();
                    x9c x9cVar = kw1Var.g2;
                    if (x9cVar.c != I4) {
                        x9cVar.setTabsEnabled(I4);
                        if (kw1Var.n0 != null && !kw1Var.k8()) {
                            kw1Var.n0.d();
                        }
                        kw1Var.Fd();
                    }
                }
                cs1 cs1Var3 = kw1Var.p1;
                if (cs1Var3 != null && z) {
                    cs1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    kw1Var.Bd(true);
                }
                t7 t7Var = kw1Var.j0;
                if (t7Var != null) {
                    if (we2.T(kw1Var.e) && !we2.p0(kw1Var.e)) {
                        long j2 = kw1Var.e.linked_monoforum_id;
                        if (j2 != 0 && we2.z(kw1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    t7Var.Q(70, z4);
                }
            } else if (i == 1) {
                mf4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!kw1Var.ob) {
                    if (longValue == kw1Var.l6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = kw1Var.g4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !kw1Var.isPaused && LaunchActivity.S() == kw1Var && kw1Var.x5 == null && !arrayList.isEmpty() && ((pa7) arrayList.get(0)).f1() < 0) {
                                int f1 = ((pa7) arrayList.get(0)).f1();
                                if (((pa7) arrayList.get(0)).k != null && ((pa7) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                kw1Var.za(f1, z5);
                            }
                            mf4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !kw1Var.vd && kw1Var.f != null && kw1Var.a() != kw1Var.getUserConfig().e() && (Y1 = kw1Var.getMessagesController().Y1(kw1Var.f.id)) != null && Y1.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    pa7 pa7Var3 = (pa7) arrayList.get(i4);
                                    if (pa7Var3.f1() > 0 && !pa7Var3.O3() && !pa7Var3.r4()) {
                                        kw1Var.vd = true;
                                        kw1Var.getMessagesController().f3(kw1Var.f, kw1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            kw1Var.Qa(arrayList, true);
                        }
                    } else if (we2.T(kw1Var.e) && !kw1Var.e.megagroup && (chatFull = kw1Var.s8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            pa7 pa7Var4 = (pa7) arrayList.get(i9);
                            if (pa7Var4.e4()) {
                                kw1Var.N6.put(pa7Var4.f1(), pa7Var4);
                            }
                        }
                        kw1Var.I5();
                    }
                    mf4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == dv7.E) {
                kw1Var.X9(true);
            } else if (i == dv7.D) {
                kw1Var.z4();
            } else if (i == dv7.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == kw1Var.l6) {
                        kw1Var.finishFragment();
                    }
                } else if (bm.R1() && (jq5Var = kw1Var.parentLayout) != null && jq5Var.getFragmentStack().size() > 1) {
                    kw1Var.finishFragment();
                } else {
                    kw1Var.removeSelfFromStack(true);
                }
            } else if (i == dv7.t) {
                long longValue2 = ((Long) objArr[0]).longValue();
                boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                if (longValue2 == kw1Var.a() && (booleanValue2 || kw1Var.parentLayout.getLastFragment() != kw1Var)) {
                    if (kw1Var.parentLayout.getLastFragment() == kw1Var) {
                        kw1Var.finishFragment();
                    } else {
                        kw1Var.removeSelfFromStack(true);
                    }
                }
            } else {
                int i10 = dv7.A;
                SparseArray[] sparseArrayArr = kw1Var.G6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = kw1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (pa7Var2 = (pa7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && pa7Var2.y2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (kw1Var.I5) {
                            gn1 gn1Var = kw1Var.D4;
                            if (gn1Var != null) {
                                bm.r(gn1Var);
                                kw1Var.D4 = null;
                            }
                            pa7Var2.k.replies.read_max_id = intValue3;
                        } else {
                            gn1 gn1Var2 = new gn1(kw1Var, pa7Var2, intValue3);
                            kw1Var.D4 = gn1Var2;
                            bm.g3(gn1Var2, 500L);
                        }
                    }
                } else if (i == dv7.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = kw1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (pa7Var = (pa7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = pa7Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer y1 = kw1Var.getMessagesController().y1(we2.M(kw1Var.e, kw1Var.getMessagesController().N0(kw1Var.e.id), false));
                            int size3 = pa7Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (pa7.C1(pa7Var.k.replies.recent_repliers.get(i11)) == pa7.C1(y1)) {
                                    pa7Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            pa7Var.k.replies.recent_repliers.add(0, y1);
                        }
                        TLRPC.MessageReplies messageReplies2 = pa7Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = dv7.z;
                    int i13 = dv7.y;
                    if ((i == i13 || i == i12) && kw1Var.l6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = kw1Var.s4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = kw1Var.A4;
                            ArrayList arrayList2 = kw1Var.M6;
                            if (intValue4 > i14) {
                                kw1Var.A4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    pa7 pa7Var5 = (pa7) arrayList2.get(i15);
                                    int f12 = pa7Var5.f1();
                                    if (!pa7Var5.O3() && f12 > 0 && f12 <= kw1Var.A4) {
                                        if (!pa7Var5.F4()) {
                                            break;
                                        }
                                        pa7Var5.J5();
                                        tu1 tu1Var = kw1Var.D0;
                                        if (tu1Var != null) {
                                            tu1Var.H(pa7Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > kw1Var.B4) {
                                kw1Var.B4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    pa7 pa7Var6 = (pa7) arrayList2.get(i16);
                                    int f13 = pa7Var6.f1();
                                    if (pa7Var6.O3() && f13 > 0 && f13 <= kw1Var.B4) {
                                        if (!pa7Var6.F4()) {
                                            break;
                                        }
                                        pa7Var6.J5();
                                        tu1 tu1Var2 = kw1Var.D0;
                                        if (tu1Var2 != null) {
                                            tu1Var2.M(pa7Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        kw1Var.p6(i, objArr);
        kw1Var.q6(i, objArr);
        kw1Var.r6(i, objArr);
        kw1Var.s6(i, objArr);
        kw1Var.t6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        o51 o51Var = this.Y1;
        if (o51Var != null && this.visibleDialog == o51Var) {
            o51Var.p1.p0(false);
            this.Y1.d();
            this.Y1.p1.v0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.Y1 && dialog != this.Aa && !(dialog instanceof fy0) && super.dismissDialogOnPause(dialog)) {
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
        bm.r(this.Q8);
        if (this.K8 == null) {
            bt1 bt1Var = new bt1(this, getParentActivity(), (byte) 2);
            this.K8 = bt1Var;
            bt1Var.setOutlineProvider(new km0(this, (byte) 3));
            this.K8.setClipToOutline(true);
            this.K8.setWillNotDraw(false);
            gy gyVar = new gy(getParentActivity());
            this.M8 = gyVar;
            gyVar.setBackgroundColor(0);
            if (z) {
                this.K8.addView(this.M8, k1f.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.N8 = textureView;
            textureView.setOpaque(false);
            this.M8.addView(this.N8, k1f.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.K8.getParent();
        if (viewGroup != null && viewGroup != this.m1) {
            viewGroup.removeView(this.K8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            this.m1.addView(this.K8, 1, new FrameLayout.LayoutParams(bm.e3(e8(), T7()), bm.e3(e8(), T7())));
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
        x9c x9cVar = this.g2;
        if (x9cVar != null) {
            return x9cVar.c;
        }
        if (we2.c0(this.e) && I4()) {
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
            qk5 a = qk5.a(this.currentAccount);
            String str = this.J3;
            int i = this.classGuid;
            int i2 = this.d4;
            int i3 = this.n6;
            this.n6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.O7 != 0) {
            xi7 messagesController = getMessagesController();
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
                xi7 messagesController2 = getMessagesController();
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
                xi7 messagesController3 = getMessagesController();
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
            xi7 messagesController4 = getMessagesController();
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
            xi7 messagesController5 = getMessagesController();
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
        ys1 ys1Var = this.a0;
        boolean z = ys1Var.o3;
        if (z) {
            ys1Var.g2();
            this.S3 = true;
        }
        bm.j3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void eb(boolean z) {
        pa7 pa7Var = this.c8;
        if (pa7Var != null) {
            if (z) {
                boolean[] zArr = this.W6;
                zArr[1] = true;
                zArr[0] = true;
                this.a8 = 0;
                this.c7 = 0;
            }
            this.W7 = 0;
            this.X7 = false;
            bb(pa7Var);
            this.c8 = null;
        }
    }

    public final void ec(pa7 pa7Var) {
        cc(true, pa7Var, null, null, null, true, 0, null, false, 0L, null, true);
    }

    public final void ed() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.ed():void");
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.extendActionMode(android.view.Menu):boolean");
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
            int i = nwb.Xe;
            lxb.X(textView, i, getResourceProvider());
            this.Yc.setTextSize(1, 14.0f);
            this.Yc.setGravity(17);
            this.Yc.setPadding(bm.M(16.0f), bm.M(10.0f), bm.M(16.0f), bm.M(10.0f));
            this.Yc.setText(kh6.M0(2131744937, null));
            this.b1.addView(this.Yc, k1f.o(-1, -2));
            this.b1.i(2, this.Yc);
            this.b1.h(this.Yc);
            this.b1.j(this.Yc, false, false);
            this.Z1.setClickable(true);
            this.b1.addView(this.Z1, k1f.o(-1, 44));
            this.b1.i(2, this.Z1);
            this.b1.h(this.Z1);
            TextView textView2 = new TextView(getParentActivity());
            this.c2 = textView2;
            int i2 = nwb.q7;
            lxb.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.c2;
            float M = bm.M(18.0f);
            int M2 = bm.M(4.0f);
            lxb.R(textView3, nwb.W(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, lxb.g(i2, 25), getResourceProvider());
            this.c2.setTag(Integer.valueOf(i2));
            this.c2.setTextSize(1, 14.0f);
            this.c2.setTypeface(bm.o());
            this.c2.setSingleLine(true);
            this.c2.setMaxLines(1);
            this.c2.setGravity(17);
            this.Z1.addView(this.c2, k1f.e(-1, -1, 51));
            this.c2.setOnClickListener(new ym1(this, (byte) 7));
            ic6 ic6Var = new ic6(getParentActivity(), this.Da);
            this.i2 = ic6Var;
            lxb.X(ic6Var, i, getResourceProvider());
            this.i2.setTextSize(1, 13.3f);
            this.i2.setDisablePaddingsOffset(true);
            lxb.G(this.i2, nwb.Xl, getResourceProvider());
            this.i2.setGravity(17);
            this.i2.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
            this.b1.addView(this.i2, k1f.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.b1.i(8, this.i2);
            this.b1.h(this.i2);
            TextView textView4 = new TextView(getParentActivity());
            this.a2 = textView4;
            int i3 = nwb.Ye;
            lxb.X(textView4, i3, getResourceProvider());
            this.a2.setVisibility(8);
            this.a2.setTextSize(1, 14.0f);
            this.a2.setTypeface(bm.o());
            this.a2.setSingleLine(true);
            this.a2.setMaxLines(1);
            this.a2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            this.a2.setGravity(17);
            TextView textView5 = this.a2;
            float M3 = bm.M(18.0f);
            int M4 = bm.M(4.0f);
            lxb.R(textView5, nwb.W(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, lxb.g(i3, 25), getResourceProvider());
            this.Z1.addView(this.a2, k1f.e(-1, -1, 51));
            this.a2.setOnClickListener(new ym1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.d2 = textView6;
            lxb.X(textView6, i3, getResourceProvider());
            this.d2.setVisibility(8);
            this.d2.setTextSize(1, 14.0f);
            this.d2.setTypeface(bm.o());
            this.d2.setSingleLine(true);
            this.d2.setMaxLines(1);
            this.d2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            this.d2.setGravity(17);
            this.d2.setText(kh6.M0(2131745747, null));
            lxb.R(this.d2, nwb.f0(getThemedColor(i3) & 436207615, 3, -1), null, lxb.g(i3, 25), getResourceProvider());
            this.b1.addView(this.d2, k1f.o(-1, 48));
            this.b1.i(4, this.d2);
            this.b1.h(this.d2);
            this.d2.setOnClickListener(new ym1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.j2 = imageView;
            imageView.setImageResource(2131231992);
            this.j2.setContentDescription(kh6.M0(2131751999, null));
            ImageView imageView2 = this.j2;
            int i4 = nwb.i6;
            lxb.R(imageView2, nwb.N(getThemedColor(i4), 0, 0), null, lxb.M(i4), getResourceProvider());
            lxb.s(this.j2, nwb.Ue, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.j2.setScaleType(ImageView.ScaleType.CENTER);
            this.Z1.addView(this.j2, k1f.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.j2.setOnClickListener(new ym1(this, (byte) 10));
        }
    }

    public final int f7(int i) {
        return (int) lu2.B((((this.A0.getMeasuredHeight() - this.ab) - this.R9) - this.w.e()) - bm.M(53.0f), i, 2.0f, -bm.M(2.0f));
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
            int i3 = bm.m;
            int i4 = this.l9;
            if (height > 0) {
                i2 = bm.M(8.0f) + height;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.fb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void fc(pa7 pa7Var, zv1 zv1Var) {
        bc(true, pa7Var, null, null, null, zv1Var, false, true);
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
        ys1 ys1Var = this.a0;
        if (ys1Var != null && ys1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        f12 f12Var = this.y1;
        if (z && !z3) {
            z4 = true;
        }
        f12Var.e(1, z4, z2);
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
        pa7 pa7Var;
        if (!this.R4 && (pa7Var = this.c8) != null) {
            if (this.M6.indexOf(pa7Var) >= 0) {
                this.S4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.Q4 != null) {
        } else {
            sn1 sn1Var = new sn1(this, (byte) 13);
            this.Q4 = sn1Var;
            bm.f3(sn1Var);
        }
    }

    public final void g6() {
        int i;
        if (this.g2 == null && getParentActivity() != null) {
            if (this.M2 == null) {
                b6();
            }
            x9c x9cVar = new x9c(getParentActivity(), this, this.currentAccount, a(), I4(), getResourceProvider());
            this.g2 = x9cVar;
            x9cVar.S = new mq1(this, (byte) 3);
            x9cVar.setSideMenuBackgroundDrawable(this.L.c(x9cVar, v2e.o(this.Da), false));
            x9c x9cVar2 = this.g2;
            x9cVar2.setTopMenuBackgroundDrawable(this.L.c(x9cVar2, v2e.o(this.Da), false));
            this.g2.setCurrentTopic(c());
            this.g2.setOnNewTopicSelected(new mq1(this, (byte) 4));
            this.g2.setOnTopicSelected(new cn1(this, (byte) 3));
            this.g2.setOnDialogSelected(new cn1(this, (byte) 4));
            int indexOfChild = this.m1.indexOfChild(this.Z);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.m1.addView(this.g2, i, k1f.f(-1.0f, -1, 51, 0, -bm.M(5.0f), 0, 0));
            this.g2.m();
            Fd();
            qs1 qs1Var = this.X1;
            if (qs1Var != null) {
                qs1Var.bringToFront();
            }
        }
    }

    public final int g7(pa7 pa7Var) {
        return f7(V6(pa7Var, !TextUtils.isEmpty(this.i8))) - qb(pa7Var);
    }

    public final boolean g8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.A0 != null && bna.c()) {
            Boolean bool = this.cc;
            if (bool == null) {
                bool = Boolean.valueOf(be6.e(360928));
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
                    if (bna.o() != 0 && !this.qa && this.fragmentBeginToShow) {
                        if (z && this.f7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable m = this.Da.m();
                        yu1 yu1Var = this.m1;
                        if (yu1Var != null) {
                            m = yu1Var.getBackgroundImage();
                        }
                        if (m instanceof kn7) {
                            kn7 kn7Var = (kn7) m;
                            if (kn7Var.F != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    kn7Var.d();
                                    if (kn7Var.F) {
                                        kn7Var.f = 1.0f - ((kn7Var.f - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        kn7Var.d = true;
                                    }
                                }
                                kn7Var.F = z2;
                                kn7Var.a();
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                kn7Var.E = f3;
                                kn7Var.z();
                            } else if (z2) {
                                kn7Var.z();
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

    public final void gc(bd7 bd7Var) {
        cc(true, null, null, null, null, true, 0, null, false, 0L, bd7Var, true);
    }

    public final void gd() {
        f12 f12Var = this.y1;
        zy zyVar = this.w;
        if (f12Var != null) {
            this.y1.setTranslationY((((-zyVar.d()) - this.U.getInputBubbleHeight()) - t7(t9c.c)) - bm.M(13.0f));
        }
        if (this.s1 != null) {
            this.s1.setTranslationY((-zyVar.d()) - bm.M(16.0f));
        }
    }

    @Override
    public final eq5 getBackButtonState() {
        return eq5.a;
    }

    @Override
    public final vv3 getEdgeToEdgeSupportMode() {
        return vv3.c;
    }

    @Override
    public final ue2 getGroupCall() {
        ue2 ue2Var;
        if (this.g4 == 0 && (ue2Var = this.p8) != null && (ue2Var.b instanceof TLRPC.TL_groupCall)) {
            return ue2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.g4 == 2) {
            ArrayList arrayList = this.M6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.M(80.0f) + V6((pa7) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public iwb getResourceProvider() {
        return this.Da;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        qua quaVar;
        qua quaVar2;
        View view;
        a54 a54Var;
        a54 a54Var2;
        a54 a54Var3;
        a54 a54Var4;
        a54 a54Var5;
        a54 a54Var6;
        a54 a54Var7;
        a54 a54Var8;
        a54 a54Var9;
        a54 a54Var10;
        a54 a54Var11;
        a54 a54Var12;
        View view2;
        if (this.w7) {
            return null;
        }
        int i = 0;
        if (this.za) {
            this.za = false;
            return null;
        }
        c20 c20Var = new c20(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ee));
        arrayList.add(new nxb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Fe));
        arrayList.add(new nxb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ge));
        arrayList.add(new nxb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.He));
        b8();
        arrayList.add(new nxb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.G8));
        arrayList.add(new nxb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.E8));
        arrayList.add(new nxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.F8));
        cs1 cs1Var = this.p1;
        if (cs1Var != null) {
            quaVar = cs1Var.getTitleTextView();
        } else {
            quaVar = null;
        }
        arrayList.add(new nxb(quaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.A8));
        cs1 cs1Var2 = this.p1;
        if (cs1Var2 != null) {
            quaVar2 = cs1Var2.getTitleTextView();
        } else {
            quaVar2 = null;
        }
        int i2 = nwb.B8;
        arrayList.add(new nxb(quaVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        cs1 cs1Var3 = this.p1;
        if (cs1Var3 != null) {
            view = cs1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new nxb(i2, view));
        arrayList.add(new nxb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.C8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = nwb.D8;
        arrayList.add(new nxb(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.x8));
        n97 n97Var = (n97) getThemedDrawable("drawableMsgIn");
        n97 n97Var2 = (n97) getThemedDrawable("drawableMsgInMedia");
        n97 n97Var3 = (n97) getThemedDrawable("drawableMsgInSelected");
        n97 n97Var4 = (n97) getThemedDrawable("drawableMsgInMediaSelected");
        n97 n97Var5 = (n97) getThemedDrawable("drawableMsgOut");
        n97 n97Var6 = (n97) getThemedDrawable("drawableMsgOutMedia");
        n97 n97Var7 = (n97) getThemedDrawable("drawableMsgOutSelected");
        n97 n97Var8 = (n97) getThemedDrawable("drawableMsgOutMediaSelected");
        if (n97Var != null) {
            Drawable[] drawableArr = n97Var.A;
            int i4 = nwb.ta;
            arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, drawableArr, (mxb) null, i4));
            arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, n97Var2.A, (mxb) null, i4));
            Drawable[] drawableArr2 = n97Var5.A;
            int i5 = nwb.tb;
            arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, drawableArr2, (mxb) null, i5));
            arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, n97Var6.A, (mxb) null, i5));
        }
        if (!this.Da.q(false)) {
            arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, new Drawable[]{n97Var5, n97Var6}, (mxb) null, nwb.ub));
            arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, new Drawable[]{n97Var5, n97Var6}, (mxb) null, nwb.vb));
            arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, new Drawable[]{n97Var5, n97Var6}, (mxb) null, nwb.wb));
        }
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, new Drawable[]{n97Var7, n97Var8}, (mxb) null, nwb.Sc));
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.hd));
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.id));
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Nd));
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Tb));
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Vd));
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Zb));
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Wd));
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ac));
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.bc));
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.nc));
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.pc));
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.oc));
        arrayList.add(new nxb(this.A0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.gf));
        this.Da.getClass();
        bt1 bt1Var = this.g3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = nwb.Je;
        arrayList.add(new nxb(bt1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (mxb) null, i6));
        arrayList.add(new nxb(this.T, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (mxb) null, i6));
        arrayList.add(new nxb(this.a0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (mxb) null, nwb.Ml));
        arrayList.add(new nxb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Qe));
        arrayList.add(new nxb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Re));
        arrayList.add(new nxb(this.a0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (mxb) null, nwb.bg));
        arrayList.add(new nxb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.eg));
        ys1 ys1Var = this.a0;
        int i7 = nwb.dg;
        arrayList.add(new nxb(ys1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i7));
        arrayList.add(new nxb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i7));
        arrayList.add(new nxb(this.a0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (mxb) null, nwb.fg));
        arrayList.add(new nxb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (mxb) null, nwb.Uf));
        arrayList.add(new nxb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.Xf));
        ys1 ys1Var2 = this.a0;
        if (ys1Var2 != null) {
            a54Var = ys1Var2.getEmojiView();
        } else {
            a54Var = null;
        }
        arrayList.add(new nxb(a54Var, 0, new Class[]{a54.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.Cf));
        ys1 ys1Var3 = this.a0;
        if (ys1Var3 != null) {
            a54Var2 = ys1Var3.getEmojiView();
        } else {
            a54Var2 = null;
        }
        arrayList.add(new nxb(a54Var2, 0, new Class[]{a54.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.Df));
        ys1 ys1Var4 = this.a0;
        if (ys1Var4 != null) {
            a54Var3 = ys1Var4.getEmojiView();
        } else {
            a54Var3 = null;
        }
        arrayList.add(new nxb(a54Var3, 0, new Class[]{a54.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.Ef));
        ys1 ys1Var5 = this.a0;
        if (ys1Var5 != null) {
            a54Var4 = ys1Var5.getEmojiView();
        } else {
            a54Var4 = null;
        }
        arrayList.add(new nxb(a54Var4, 0, new Class[]{a54.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.Gf));
        ys1 ys1Var6 = this.a0;
        if (ys1Var6 != null) {
            a54Var5 = ys1Var6.getEmojiView();
        } else {
            a54Var5 = null;
        }
        arrayList.add(new nxb(a54Var5, 0, new Class[]{a54.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.Hf));
        ys1 ys1Var7 = this.a0;
        if (ys1Var7 != null) {
            a54Var6 = ys1Var7.getEmojiView();
        } else {
            a54Var6 = null;
        }
        arrayList.add(new nxb(a54Var6, 0, new Class[]{a54.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.Jf));
        ys1 ys1Var8 = this.a0;
        if (ys1Var8 != null) {
            a54Var7 = ys1Var8.getEmojiView();
        } else {
            a54Var7 = null;
        }
        arrayList.add(new nxb(a54Var7, 0, new Class[]{a54.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.Kf));
        ys1 ys1Var9 = this.a0;
        if (ys1Var9 != null) {
            a54Var8 = ys1Var9.getEmojiView();
        } else {
            a54Var8 = null;
        }
        arrayList.add(new nxb(a54Var8, 0, new Class[]{a54.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.Of));
        ys1 ys1Var10 = this.a0;
        if (ys1Var10 != null) {
            a54Var9 = ys1Var10.getEmojiView();
        } else {
            a54Var9 = null;
        }
        arrayList.add(new nxb(a54Var9, 0, new Class[]{a54.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.Ff));
        ys1 ys1Var11 = this.a0;
        if (ys1Var11 != null) {
            a54Var10 = ys1Var11.getEmojiView();
        } else {
            a54Var10 = null;
        }
        arrayList.add(new nxb(a54Var10, 0, new Class[]{a54.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.Bf));
        ys1 ys1Var12 = this.a0;
        if (ys1Var12 != null) {
            a54Var11 = ys1Var12.getEmojiView();
        } else {
            a54Var11 = null;
        }
        arrayList.add(new nxb(a54Var11, 0, new Class[]{a54.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.Mf));
        ys1 ys1Var13 = this.a0;
        if (ys1Var13 != null) {
            a54Var12 = ys1Var13.getEmojiView();
        } else {
            a54Var12 = null;
        }
        arrayList.add(new nxb(a54Var12, 0, new Class[]{a54.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.If));
        ys1 ys1Var14 = this.a0;
        if (ys1Var14 != null) {
            bec trendingStickersAlert = ys1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.P());
            }
            arrayList.add(new nxb((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.a0.getStickersArrowDrawable()}, (mxb) null, nwb.Ll));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.N3;
            } else {
                view2 = this.O3;
            }
            arrayList.add(new nxb(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.uj));
        }
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Pf));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Qf));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Rf));
        arrayList.add(new nxb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (mxb) null, nwb.v7));
        arrayList.add(new nxb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (mxb) null, nwb.u7));
        arrayList.add(new nxb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (mxb) null, nwb.A7));
        arrayList.add(new nxb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (mxb) null, nwb.y7));
        arrayList.add(new nxb(this.O2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.d6));
        NumberTextView numberTextView = this.U2;
        int i9 = nwb.We;
        arrayList.add(new nxb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i9));
        ImageView imageView = this.h3;
        int i10 = nwb.z8;
        arrayList.add(new nxb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i10));
        arrayList.add(new nxb(this.i3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i10));
        arrayList.add(new nxb(this.n1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Zc));
        arrayList.add(new nxb(this.A0, 131072, new Class[]{ah2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (mxb) null, nwb.xf));
        k91 k91Var = this.S;
        int i11 = nwb.cd;
        arrayList.add(new nxb(k91Var, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i11));
        arrayList.add(new nxb(this.q2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i11));
        arrayList.add(new nxb(this.n1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i11));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.K6));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.k6));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Mc));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.lg));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.mg));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ih));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Jh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Kh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Lh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Mh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Nh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Oh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ph));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Qh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Rh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Sh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Th));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Uh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Xh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Yh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Zh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Vh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Wh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.a7));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Jc));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.rk));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.tk));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.sk));
        int i12 = nwb.uk;
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i12));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i12));
        z02 z02Var = this.Ea;
        if (z02Var != null) {
            arrayList.add(new nxb(z02Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i9));
            arrayList.add(new nxb(z02Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ue));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((nxb) obj).n = this.Da;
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
        return nwb.U0(str);
    }

    public final void h5(boolean z) {
        if (this.F5 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i < arrayList.size()) {
                    pa7 pa7Var = (pa7) arrayList.get(i);
                    if (pa7Var != null && pa7Var.f1() == this.F5.f1() && pa7.B0(pa7Var.k) == pa7.B0(this.F5.k)) {
                        this.F5 = pa7Var;
                        zv1 zv1Var = this.D5;
                        if (zv1Var != null) {
                            zv1Var.a(pa7Var);
                        }
                        if (z) {
                            ta7 ta7Var = this.x5;
                            if (ta7Var != null) {
                                pa7 pa7Var2 = this.F5;
                                ka7 ka7Var = this.B5;
                                if (ka7Var == null) {
                                    ka7Var = T6(pa7Var2.d1());
                                }
                                ta7Var.f(pa7Var2, ka7Var, this.l6, this.D5);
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
                lt1 lt1Var = new lt1(this, getParentActivity(), this, this.Da);
                this.e2 = lt1Var;
                this.b1.addView(lt1Var, k1f.r(-1, 36, 83));
                this.b1.i(12, this.e2);
                this.b1.h(this.e2);
            }
        }
    }

    public final int h7(View view) {
        mf4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom()) + "} chatHeight=" + this.A0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.A0.getPaddingBottom());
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
        duf dufVar = this.Gd;
        float B = j07.B(1.0f, f, 1.0f - ((float[]) dufVar.b)[5], 1.0f);
        lw1 lw1Var = this.e1;
        if (lw1Var != null) {
            lw1Var.setTotalVisibilityFactor(B);
        }
        ys1 ys1Var = this.a0;
        if (ys1Var != null) {
            ys1Var.setTranslationY(bm.M(54.0f) * B);
        }
        bt1 bt1Var = this.g3;
        if (bt1Var != null) {
            bt1Var.setTranslationY(bm.M(54.0f) * B);
        }
        ct1 ct1Var = this.d1;
        if (ct1Var != null) {
            ct1Var.setTranslationY(bm.M(54.0f) * B);
        }
        bt1 bt1Var2 = this.T;
        if (bt1Var2 != null) {
            bt1Var2.setTranslationY(bm.M(54.0f) * B);
        }
        yb2 yb2Var = this.U;
        if (yb2Var != null) {
            yb2Var.setInputBubbleAlpha((int) ((1.0f - B) * 255.0f));
            this.U.setInputBubbleTranslationY(bm.M(54.0f) * B);
        }
        Tc();
        ct1 ct1Var2 = this.d1;
        nn0 nn0Var = this.zd;
        if (ct1Var2 != null) {
            ct1Var2.setTotalVisibilityFactor((1.0f - nn0Var.e) * ((float[]) dufVar.b)[3]);
        }
        ze2 ze2Var = this.oa;
        if (ze2Var != null) {
            float f2 = nn0Var.e;
            if (ze2Var.T != f2) {
                ze2Var.T = f2;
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
        bc(z, null, null, null, webPage, null, z2, true);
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
                    this.b3.setInterpolator(t63.h);
                    this.b3.setDuration(360L);
                    this.b3.addListener(new oq1(this, z5, z6, z7));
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
        pa7 pa7Var = this.m4;
        if (pa7Var != null && pa7Var.N1() == 0 && we2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    public TLRPC.User i() {
        return this.f;
    }

    public final void i5() {
        ct1 ct1Var;
        bt1 bt1Var;
        bt1 bt1Var2;
        ys1 ys1Var = this.a0;
        if (ys1Var != null && ys1Var.o4) {
            MediaController.z().O = false;
            return;
        }
        TLRPC.Chat chat = this.e;
        if (chat != null && !we2.v(chat)) {
            MediaController.z().O = false;
        } else if (!a.x && (((ct1Var = this.d1) == null || ct1Var.getVisibility() != 0) && (((bt1Var = this.T) == null || bt1Var.getVisibility() != 0) && ((bt1Var2 = this.g3) == null || bt1Var2.getVisibility() != 0)))) {
            MediaController.z().O = true;
        } else {
            MediaController.z().O = false;
        }
    }

    public final void i6() {
        if (this.N3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Da);
            this.N3 = undoView;
            undoView.setAdditionalTranslationY(bm.M(51.0f));
            this.m1.addView(this.N3, k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final bw1 i7() {
        bw1 bw1Var = this.sd;
        if (bw1Var == null) {
            bw1 bw1Var2 = new bw1(this);
            this.sd = bw1Var2;
            return bw1Var2;
        }
        return bw1Var;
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
            dy6.d0(this.currentAccount).H0(false, true, null);
            la(user.id, this.D8, false);
        }
    }

    public final void ia(boolean z, boolean z2) {
        if (this.S3) {
            bm.g3(new xz(this, (byte) 19), 200L);
            if (z2) {
                this.S3 = false;
            }
        }
        if (z && !this.ob) {
            bm.Y2(getParentActivity(), this.classGuid);
        }
    }

    public final void ib(defpackage.vd2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.ib(vd2):void");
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
                this.v3.addListener(new lr1(this, (byte) 4));
                this.v3.start();
            }
            if (!z) {
                P7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void id(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.id(int, boolean):void");
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int x0;
        if (b8()) {
            iwb resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                x0 = resourceProvider.g(nwb.w8);
            } else {
                x0 = nwb.x0(null, nwb.w8, true);
            }
            if (vo2.h(x0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = nwb.I.o();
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
        z8c z8cVar;
        ut1 ut1Var;
        q99 q99Var;
        if ((this.g4 == 5 && (this.M6.isEmpty() || this.s4 == 0)) || (((z8cVar = this.n0) != null && (z8cVar.y > 0.0f || z8cVar.c0)) || this.A9 || this.Dd.f || !this.M9 || (((ut1Var = this.eb) != null && ut1Var.s) || ((q99Var = this.wa) != null && q99Var.a())))) {
            return false;
        }
        return true;
    }

    public final boolean j5(boolean z, boolean z2) {
        ys1 ys1Var = this.a0;
        if (ys1Var == null || !ys1Var.V0()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
            boolean z3 = this.a0.d1;
            de deVar = alertDialog$Builder.a;
            if (z3) {
                deVar.S = kh6.M0(2131751353, null);
                deVar.U = kh6.M0(2131751354, null);
            } else {
                deVar.S = kh6.M0(2131751350, null);
                deVar.U = kh6.M0(2131751351, null);
            }
            alertDialog$Builder.j(kh6.M0(2131751352, null), new c61((byte) 2, this, z2));
            alertDialog$Builder.g(kh6.M0(2131751729, null), null);
            showDialog(deVar);
            return true;
        }
        return true;
    }

    public final ArrayList j6(pa7 pa7Var, boolean z) {
        ArrayList t = bh4.t(pa7Var);
        int f1 = pa7Var.f1();
        pa7Var.A0();
        if (f1 != 0) {
            ArrayList arrayList = this.M6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                pa7 pa7Var2 = (pa7) arrayList.get(size);
                if ((pa7.B0(pa7Var2.k) != this.d7 || pa7.B0(pa7Var.k) == this.d7) && (((this.h == null && pa7Var2.f1() > f1) || (this.h != null && pa7Var2.f1() < f1)) && ((pa7.R4(pa7Var2.k) || pa7Var2.h4()) && !pa7Var2.S4() && !pa7Var2.g4() && (!z || (pa7Var2.k.media_unread && !pa7Var2.O3()))))) {
                    t.add(pa7Var2);
                }
            }
        }
        return t;
    }

    public final long j7() {
        pa7 pa7Var;
        TLRPC.Message message;
        pa7 pa7Var2;
        TLRPC.Message message2;
        if (!we2.p0(this.e) || !we2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.s4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (pa7Var2 = this.H5) != null && (message2 = pa7Var2.k) != null) {
            return gi3.n(message2.saved_peer_id);
        }
        if (i == 0 && (pa7Var = this.F5) != null && (message = pa7Var.k) != null) {
            return gi3.n(message.saved_peer_id);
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
        tL_messages_toggleBotInAttachMenu.bot = xi7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new zp1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void ja() {
        this.R4 = true;
        zu1 zu1Var = this.w9;
        bm.r(zu1Var.f0);
        zu1Var.z = false;
        so1 so1Var = new so1(this, (byte) 2);
        int i = this.W7;
        if (i != 0) {
            tb(i, 0, false, this.V7 ? 1 : 0, true, 0, null, null, so1Var);
            return;
        }
        int i2 = this.U7;
        if (i2 > 0) {
            tb(i2, 0, true, this.V7 ? 1 : 0, true, 0, null, null, so1Var);
            return;
        }
        sb(!this.Wb, so1Var);
        this.Wb = false;
        if (!this.V4.isEmpty()) {
            this.c5 = true;
            this.b5 = ((Integer) this.V4.get(0)).intValue();
        }
    }

    public final void jb() {
        kn7 j;
        iw1 iw1Var = this.Da;
        if (iw1Var != null) {
            Drawable m = iw1Var.m();
            if (this.fragmentView != null) {
                m = this.m1.getBackgroundImage();
            }
            if (m instanceof da2) {
                m = ((da2) m).c(true);
            }
            if (m instanceof kn7) {
                ((kn7) m).x(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof n97) && (j = ((n97) themedDrawable).j()) != null) {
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
                this.w3.addUpdateListener(new dn1(this, (byte) 3));
                this.w3.addListener(new lr1(this, (byte) 6));
                this.w3.start();
            }
            if (!z) {
                P7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void jd() {
        pa7 pa7Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.x4 && !this.X4.isEmpty() && this.V4.size() == 1 && ((Integer) this.V4.get(0)).intValue() == c() + 1) {
            pa7Var = (pa7) this.X4.get(this.V4.get(0));
        } else {
            pa7Var = null;
        }
        this.n4 = pa7Var;
        if (this.x4 && pa7Var != null && (message = pa7Var.k) != null && (tL_forumTopic = this.r4) != null && !pa7.w5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.n4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (we2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!we2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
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
                if (this.K1 != null && xi7.e1().getInt("savedhint", 0) < 1) {
                    this.K1.w();
                    this.Rc = true;
                    xi7.e1().edit().putInt("savedhint", xi7.e1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", xi7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.L1 != null && xi7.e1().getInt("savedsearchhint", 0) < 1) {
                    this.L1.w();
                    this.Rc = true;
                    xi7.e1().edit().putInt("savedsearchhint", xi7.e1().getInt("savedsearchhint", 0) + 1).apply();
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
            pa7 pa7Var = (pa7) arrayList.get(i3);
            int i4 = pa7Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.D0.N.add(pa7Var);
            }
            i3++;
        }
        hs1 hs1Var = this.A0;
        if (hs1Var != null) {
            hs1Var.setEmptyView(null);
        }
        if (this.D0.N.isEmpty()) {
            tc(true);
        }
        tu1 tu1Var = this.D0;
        tu1Var.M = true;
        tu1Var.J(true);
        i6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 81, new xp1(this, i, i2, z), new so1(this, (byte) 18));
    }

    public final int k7() {
        return this.m1.getBackgroundSizeY();
    }

    public final boolean k8() {
        if (c8()) {
            return getMessagesController().F1().e();
        }
        x9c x9cVar = this.g2;
        if (x9cVar == null || !x9cVar.a.f) {
            return false;
        }
        if (!we2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!bkc.w(user) || !user.bot_forum_sidebar) {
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
            dy6.d0(this.currentAccount).H0(false, true, null);
            la(user.id, this.D8, false);
        }
    }

    public final void kb() {
        boolean z;
        pa7 pa7Var;
        CharSequence charSequence;
        boolean z2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j;
        ct1 ct1Var;
        ys1 ys1Var = this.a0;
        if (ys1Var != null && ys1Var.s2) {
            return;
        }
        TLRPC.SuggestedPost suggestedPost = null;
        if (!this.m5 && ys1Var != null && (ct1Var = this.d1) != null && ct1Var.getVisibility() != 0) {
            pa7Var = this.F5;
            charSequence = bm.p1(this.a0.getDraftMessage());
            z = this.a0.N3;
        } else {
            z = true;
            pa7Var = null;
            charSequence = null;
        }
        if (this.E5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        dy6 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && bm.Y0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Y = mediaDataController.Y(charSequenceArr, z2, false);
        long N5 = N5(pa7Var);
        TLRPC.DraftMessage T = getMediaDataController().T(this.l6, N5);
        if (T != null) {
            richMessage = T.rich_message;
        } else {
            richMessage = null;
        }
        dy6 mediaDataController2 = getMediaDataController();
        long j2 = this.l6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (pa7Var != null && !pa7Var.p && pa7Var.j1 == null && !this.E5) {
            message = pa7Var.k;
        } else {
            message = null;
        }
        zv1 zv1Var = this.D5;
        bd7 bd7Var = this.y5;
        if (bd7Var != null) {
            suggestedPost = bd7Var.c();
        }
        TLRPC.SuggestedPost suggestedPost2 = suggestedPost;
        ys1 ys1Var2 = this.a0;
        if (ys1Var2 != null) {
            j = ys1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.U1(j2, N5, charSequence2, Y, message, zv1Var, suggestedPost2, j, !z, false, richMessage);
    }

    public final boolean kc() {
        ys1 ys1Var = this.a0;
        if (ys1Var != null && ys1Var.getVisibility() == 0) {
            SharedPreferences e1 = xi7.e1();
            if (!e1.getBoolean("gifhint", false)) {
                e1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.t2 == null) {
                    if (!this.t5) {
                        ys1 ys1Var2 = this.a0;
                        if (ys1Var2 != null) {
                            ys1Var2.a0();
                            dy6.d0(ys1Var2.R).Y0(true, true, false, 0);
                            xz1 xz1Var = ys1Var2.V0;
                            xz1Var.L(false, false);
                            xz1Var.Q(false, false);
                            xz1Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        yu1 yu1Var = this.m1;
                        int indexOfChild = yu1Var.indexOfChild(this.U);
                        if (indexOfChild != -1) {
                            ys1 ys1Var3 = this.a0;
                            ys1Var3.a0();
                            dy6.d0(ys1Var3.R).Y0(true, true, false, 0);
                            xz1 xz1Var2 = ys1Var3.V0;
                            xz1Var2.L(false, false);
                            xz1Var2.Q(false, false);
                            xz1Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.L2 = view;
                            view.setBackgroundResource(2131232700);
                            int i = indexOfChild + 1;
                            yu1Var.addView(this.L2, i, k1f.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            yl5 x4 = x4(310.0f, 3, i, false);
                            this.t2 = x4;
                            x4.d = 2300L;
                            x4.u(kh6.M0(2131743854, null));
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
                ofa b = ofa.b(str, this.l6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = X6();
                z3 = z2;
                b.L = z3;
                b.Q = j2;
                b.R = j7();
                b.T = this.y5;
                qfa.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.l6, false, false, true, 0, 0, null, -1, j2, j7(), this.y5);
            k5 accountInstance = getAccountInstance();
            qfa.U(i, this.l6, j, j2, j7(), accountInstance, this.D5, null, this.F5, this.m4, this.H5, this.y5, null, X6(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            E4();
        }
    }

    public final void l5() {
        vd2 vd2Var;
        yl5 yl5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        yl5 yl5Var2 = this.M1;
        if (yl5Var2 != null && !yl5Var2.W && !this.Tc && this.Qc && !this.Dd.f && System.currentTimeMillis() - this.Sc > 1800 && xi7.e1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof vd2) {
                        vd2Var = (vd2) childAt;
                        cd9 cd9Var = vd2Var.N;
                        pa7 primaryMessageObject = vd2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !cd9Var.s.isEmpty()) {
                            vd2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + cd9Var.c;
                            if (f >= bm.M(240.0f) && f <= (bm.q.y - bm.M(25.0f)) - bm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    vd2Var = null;
                    break;
                }
            }
            if (vd2Var != null) {
                cd9 cd9Var2 = vd2Var.N;
                this.Tc = true;
                vd2Var.getLocationInWindow(iArr);
                this.M1.setTranslationY(((iArr[1] - yl5Var.getTop()) - bm.M(120.0f)) + cd9Var2.c);
                this.M1.p(0.0f, (((zc9) cd9Var2.s.get(0)).z / 2.0f) + (-bm.M(16.0f)) + iArr[0] + cd9Var2.b);
                this.M1.w();
                xi7.e1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            bm.r(new xz(this, (byte) 17));
            bm.g3(new xz(this, (byte) 17), 2000L);
        }
    }

    public final void l6(vd2 vd2Var, pa7 pa7Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        vd2 vd2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        pa7 pa7Var2 = pa7Var;
        final cw0 cw0Var = new cw0(this, pa7Var2, characterStyle, (byte) 26);
        wz5 L = wz5.L(this, vd2Var);
        j2a j2aVar = new j2a(getParentActivity(), this.Da);
        L.p = new pn1(j2aVar, (byte) 0);
        if (!str.startsWith("video?") && !v11.g(Uri.parse(str), false, null)) {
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
            i = 2131232275;
            z5 = z3;
            characterStyle2 = characterStyle;
            z6 = z2;
            vd2Var2 = vd2Var;
        } else {
            if (z2 && !z3) {
                i3 = 2131231933;
            } else {
                i3 = 2131232275;
            }
            if (z2 && !z3) {
                i4 = 2131747457;
            } else {
                i4 = 2131747483;
            }
            String M0 = kh6.M0(i4, null);
            z4 = z;
            i = 2131232275;
            str2 = "mailto:";
            fg7 fg7Var = new fg7(this, str, characterStyle, pa7Var2, vd2Var, z2, z3, cw0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            pa7Var2 = pa7Var2;
            z6 = z2;
            vd2Var2 = vd2Var;
            L.b(i3, M0, fg7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, kh6.M0(2131747459, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    cw0 cw0Var2 = cw0Var;
                    kw1 kw1Var = this;
                    switch (b) {
                        case 0:
                            kw1Var.S8(cw0Var2, str3);
                            return;
                        default:
                            kw1Var.T8(cw0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !T2) {
            L.b(2131231933, kh6.M0(2131747457, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    cw0 cw0Var2 = cw0Var;
                    kw1 kw1Var = this;
                    switch (b) {
                        case 0:
                            kw1Var.S8(cw0Var2, str3);
                            return;
                        default:
                            kw1Var.T8(cw0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia n1 = pa7.n1(pa7Var2);
        if ((n1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = n1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            L.b(2131231842, kh6.M0(2131747456, null), new rn1(this, pa7Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751721;
        } else if (startsWith) {
            i2 = 2131751719;
        } else {
            i2 = 2131751720;
        }
        L.b(2131232113, kh6.M0(i2, null), new fh(this, str, pa7Var2, startsWith, (byte) 5), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232530, kh6.M0(2131742432, null), new um1(this, str, (byte) 2), false);
        }
        j2aVar.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            j2aVar.f(vd2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof ygc) {
            String d = v11.d(((ygc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            j2aVar.f(vd2Var2, characterStyle2, spannableString2, false);
        } else {
            j2aVar.f(vd2Var2, characterStyle2, null, false);
        }
        showDialog(j2aVar);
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
            pa7 pa7Var = (pa7) k10.g(1, arrayList);
            if ((((pa7) arrayList.get(0)).k.date >= i && pa7Var.k.date <= i) || (pa7Var.k.date >= i && this.U6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    pa7 pa7Var2 = (pa7) arrayList.get(size);
                    if (pa7Var2.k.date >= i && pa7Var2.f1() != 0) {
                        int f1 = pa7Var2.f1();
                        if (pa7.B0(pa7Var2.k) != this.d7) {
                            i4 = 0;
                        }
                        k(f1, 0, false, i4, true, 0);
                        return;
                    }
                }
            } else if (!gi3.B(this.l6)) {
                int M0 = this.C0.M0();
                int K0 = this.C0.K0();
                while (true) {
                    if (K0 <= M0) {
                        tu1 tu1Var = this.D0;
                        int i5 = tu1Var.K;
                        if (K0 >= i5 && K0 < tu1Var.L && (message = ((pa7) arrayList.get(K0 - i5)).k) != null) {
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
                this.q9.o(i2);
                de deVar = this.nc;
                if (deVar != null) {
                    deVar.dismiss();
                }
                hd(false);
                de deVar2 = new de(3, this.Da, getParentActivity());
                this.nc = deVar2;
                deVar2.setOnCancelListener(this.La);
                this.nc.r(1000L);
                int i6 = this.n6;
                this.s9 = i6;
                this.u9 = false;
                this.z6.add(Integer.valueOf(i6));
                this.t9 = 0;
                this.v9 = false;
                xi7 messagesController = getMessagesController();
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
        tL_messages_toggleBotInAttachMenu.bot = xi7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new zp1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void la(long j, String str, boolean z) {
        ma();
        o51 o51Var = this.Y1;
        if (o51Var != null) {
            o51Var.a1(j, str, z, false);
        }
    }

    public final void lb() {
        vd2 vd2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.A0.getChildCount()) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof ah2) && childAt.getBottom() > 0 && childAt.getTop() < this.A0.getHeight()) {
                vd2Var = childAt;
                break;
            }
            if (childAt instanceof vd2) {
                vd2 vd2Var2 = (vd2) childAt;
                int min = Math.min(vd2Var2.getBottom(), this.A0.getHeight()) - Math.max(0, vd2Var2.getTop());
                if (min > i2) {
                    vd2Var = vd2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (vd2Var != null) {
            ks1 ks1Var = this.C0;
            this.A0.getClass();
            ks1Var.h1(RecyclerView.S(vd2Var), vd2Var.getTop() - ((int) this.R9), false);
        }
    }

    public final void lc() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                bm.g3(new xz(this, (byte) 6), 1000L);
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
            tu1 tu1Var = this.D0;
            if (tu1Var.O) {
                int i6 = tu1Var.F;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().R0();
                    return;
                }
                return;
            }
            final int b = tu1Var.b();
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
                    qk5 a = qk5.a(this.currentAccount);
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
            bm.f3(new Runnable() {
                @Override
                public final void run() {
                    kw1.this.p8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void m6(CharacterStyle characterStyle, boolean z, pa7 pa7Var, vd2 vd2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        pa7 pa7Var2;
        pa7 pa7Var3;
        pa7 pa7Var4;
        TLRPC.WebPage webPage2;
        pa7 pa7Var5;
        vd2 vd2Var2;
        pa7 messageObject;
        ArrayList arrayList;
        ka7 ka7Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!Z7() && (pa7Var == null || (message = pa7Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            vd2 vd2Var3 = null;
            if (characterStyle instanceof vgc) {
                if (objArr == null || a() == 489000) {
                    ((vgc) characterStyle).a();
                    i6();
                    UndoView undoView = this.N3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && vd2Var != null) {
                    vd2Var.f3(-1);
                }
            } else if (characterStyle instanceof zgc) {
                TLRPC.User X1 = getMessagesController().X1(Utilities.A(((zgc) characterStyle).getURL()));
                if (X1 != null) {
                    xi7.s1(this.currentAccount).J3(X1, null, this, 0);
                }
                if (z && vd2Var != null) {
                    vd2Var.f3(-1);
                }
                Y9(pa7Var, false, false);
            } else if (characterStyle instanceof xr4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((xr4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = vd2Var.getMessageObject()) == null) {
                    vd2Var2 = vd2Var;
                } else {
                    if (messageObject.d1() != 0 && (ka7Var = (ka7) this.P6.f(messageObject.d1())) != null) {
                        arrayList = ka7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = bh4.t(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = kh6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    wz5 L = wz5.L(this, vd2Var);
                    j2a j2aVar = new j2a(getParentActivity(), this.Da);
                    L.p = new pn1(j2aVar, (byte) 0);
                    L.b(2131232113, kh6.M0(2131745998, null), new yn1(this, j2aVar, A, (byte) 0), false);
                    vd2Var2 = vd2Var;
                    L.b(2131232087, kh6.M0(2131745999, null), new rg7(this, L, messageObject, vd2Var, A, tL_messageEntityFormattedDate, j2aVar, (byte) 5), false);
                    L.b(2131232272, kh6.M0(2131745997, null), new zn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, j2aVar, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    j2aVar.e(L);
                    j2aVar.f(vd2Var2, characterStyle, spannableString, false);
                    showDialog(j2aVar);
                }
                if (vd2Var2 != null) {
                    vd2Var2.f3(-1);
                }
            } else if (characterStyle instanceof wgc) {
                String url = ((wgc) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    n6(vd2Var, characterStyle, url.substring(4));
                    if (z && vd2Var != null) {
                        vd2Var.f3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.G6;
                if (pa7Var != null) {
                    if (url.startsWith("/")) {
                        if (tgc.h) {
                            ys1 ys1Var = this.a0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            ys1Var.K1(pa7Var, url, z, z4);
                            if (!z && this.a0.getFieldText() == null) {
                                D7(false);
                            }
                        }
                        if (z && vd2Var != null) {
                            vd2Var.f3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (pa7Var.e5()) {
                            webPage2 = pa7Var.k.media.webpage;
                            pa7Var4 = pa7Var;
                        } else {
                            pa7 pa7Var6 = pa7Var.C;
                            if (pa7Var6 != null && pa7Var6.e5()) {
                                pa7Var4 = pa7Var.C;
                                webPage2 = pa7Var4.k.media.webpage;
                            } else {
                                pa7Var4 = pa7Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            wx3.D0(this, pa7Var4, this.fb, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, X7());
                            return;
                        }
                        if (!pa7.L4(pa7Var4.k) && (pa7Var5 = pa7Var4.C) != null) {
                            if (pa7.B0(pa7Var5.k) == this.l6) {
                                c = 0;
                            }
                            pa7 pa7Var7 = (pa7) sparseArrayArr[c].get(pa7Var4.C.f1());
                            if (pa7Var7 == null) {
                                pa7Var4 = pa7Var4.C;
                            } else {
                                pa7Var4 = pa7Var7;
                            }
                        } else {
                            vd2Var3 = vd2Var;
                        }
                        pa7Var4.c0 = intValue / ((float) pa7Var4.M0());
                        wa(vd2Var3, pa7Var4);
                        return;
                    }
                }
                if (pa7Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!pa7Var.J3() && (pa7Var3 = pa7Var.C) != null) {
                        if (pa7.B0(pa7Var3.k) == this.l6) {
                            c2 = 0;
                        }
                        pa7Var2 = (pa7) sparseArrayArr[c2].get(pa7Var.C.f1());
                    } else {
                        pa7Var2 = pa7Var;
                    }
                    if (pa7Var2 != null) {
                        float f = intValue2;
                        float M0 = f / ((float) pa7Var2.M0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(pa7Var2)) {
                            pa7Var2.b0 = M0;
                            mediaController.k0(pa7Var2, M0);
                            if (mediaController.G()) {
                                mediaController.V(pa7Var2);
                            }
                        } else {
                            pa7Var2.c0 = f / ((float) pa7Var2.M0());
                            mediaController.V(pa7Var2);
                        }
                        if (z && vd2Var != null) {
                            vd2Var.f3(-1);
                        }
                        if (!pa7.R4(pa7Var2.k)) {
                            showDialog(new q30(getParentActivity(), this.Da));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c D = c.D(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    xea xeaVar = new xea(this, vd2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        or1 Z9 = Z9(vd2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (Z9 != null) {
                            Z9.b = new ao1(zArr, (byte) 0);
                            Z9.d();
                        }
                        D.m0(new bo1(this, zArr, Z9, userArr, xeaVar, (byte) 0), substring);
                    } else {
                        xeaVar.run();
                    }
                    if (vd2Var != null) {
                        vd2Var.f3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    or1 Z92 = Z9(vd2Var, characterStyle);
                    TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
                    tL_payments_getBankCardData.number = substring2;
                    Z92.b = new hn1(this, getConnectionsManager().sendRequest(tL_payments_getBankCardData, new qo0(this, Z92, vd2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().u3, 1, true), (byte) 4);
                    Z92.d();
                    vd2Var.f3(-1);
                } else {
                    oa(characterStyle, url, z, vd2Var, pa7Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    n6(vd2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    l6(vd2Var, pa7Var, characterStyle, url2);
                    if (vd2Var != null) {
                        vd2Var.f3(-1);
                    }
                } else {
                    Y9(pa7Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        v11.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof ygc;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || bm.G3(url2)) {
                        if (pa7Var != null) {
                            i2 = pa7Var.f1();
                        } else {
                            i2 = 0;
                        }
                        if (ta(url2, vd2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (pa7Var != null) {
                            TLRPC.MessageMedia messageMedia = pa7Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = pa7Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || v11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    od4.g.G(url2);
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(pa7Var) == null) {
                                        createArticleViewer(false).L(pa7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (pa7Var != null) {
                            i = pa7Var.f1();
                        } else {
                            i = 0;
                        }
                        if (!ta(url2, vd2Var, characterStyle, i, 1)) {
                            z3 = z5;
                        } else {
                            return;
                        }
                    }
                    if (v11.A(url2)) {
                        z2 = false;
                    } else {
                        z2 = z3;
                    }
                    Oa(2, url2, characterStyle, vd2Var, z2);
                }
            }
        }
    }

    public final float m7() {
        x9c x9cVar = this.g2;
        if (x9cVar != null) {
            return x9cVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void m8(o8 o8Var) {
        if (Build.VERSION.SDK_INT >= 30 && o8Var != null && o8Var.isShowing()) {
            View contentView = o8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final ig7 ig7Var = new ig7(this, rootView, zArr, o8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(ig7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new bm1(ig7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void m9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof TLRPC.TL_attachMenuBotsBot) {
            TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject;
            xi7.s1(this.currentAccount).k4(tL_attachMenuBotsBot.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
            if (i() != null) {
                tLObject2 = i();
            } else {
                tLObject2 = this.e;
            }
            if (!dy6.v(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    kwb.x(null, 2131753090, m41.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    kwb.x(null, 2131753093, m41.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    kwb.x(null, 2131753089, m41.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !we2.V(chat)) {
                        kwb.x(null, 2131753091, m41.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && we2.V(chat2)) {
                        kwb.x(null, 2131753092, m41.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                la(user.id, this.D8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                vy vyVar = new vy(getParentActivity());
                vyVar.setColor(nwb.x0(null, nwb.ia, false));
                lxb.h(nwb.L5, null, vyVar);
                vyVar.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                de deVar = alertDialog$Builder.a;
                deVar.W = vyVar;
                deVar.U = bm.V2(kh6.a0("BotRequestAttachPermission", null, 2131752970, bkc.r(user)));
                alertDialog$Builder.j(kh6.M0(2131753139, null), new lu(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    ri2 ri2Var = new ri2(5, getResourceProvider(), getParentActivity());
                    ri2Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
                    ri2Var.setBackground(nwb.M0(false));
                    ri2Var.setMultiline(true);
                    ri2Var.e(bm.V2(kh6.a0(null, null, 2131747446, bkc.r(user))), "", true, false, false);
                    if (kh6.a0) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(8.0f);
                    }
                    if (kh6.a0) {
                        M2 = bm.M(8.0f);
                    } else {
                        M2 = bm.M(16.0f);
                    }
                    ri2Var.setPadding(M, 0, M2, 0);
                    ri2Var.setOnClickListener(new cd1(ri2Var, atomicBoolean, (byte) 7));
                    deVar.H = (byte) 6;
                    alertDialog$Builder.n(ri2Var);
                }
                alertDialog$Builder.o();
            } else {
                l6d.a(getParentActivity(), new rd(this, user, tL_attachMenuBot, (byte) 10), null);
            }
        }
    }

    public final void ma() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            ys1 ys1Var = this.a0;
            if (ys1Var == null || TextUtils.isEmpty(ys1Var.getSlowModeTimer())) {
                ys1 ys1Var2 = this.a0;
                if (ys1Var2 != null && ys1Var2.M7.f) {
                    z = true;
                } else {
                    z = false;
                }
                S5();
                o51 o51Var = this.Y1;
                if (!z && this.g4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                o51Var.V2 = z2;
                o51Var.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                TLRPC.Chat chat = this.e;
                if ((chat == null || this.y5 == null) && !z && this.g4 != 9) {
                    if (chat != null && !we2.N(chat) && this.e.slowmode_enabled) {
                        this.Y1.X0(10, true);
                    } else {
                        this.Y1.X0(-1, true);
                    }
                } else {
                    this.Y1.X0(1, true);
                }
                o51 o51Var2 = this.Y1;
                o51Var2.b2 = true;
                o51Var2.B2.setVisibility(0);
                o51Var2.Z1 = (byte) 0;
                o51Var2.G0 = false;
                o51Var2.H0 = false;
                o51Var2.o1 = true;
                o51Var2.K0 = null;
                t7 t7Var = o51Var2.w2;
                if (t7Var != null) {
                    o51Var2.v2.setTranslationY(0.0f);
                    t7Var.setVisibility(8);
                }
                this.Y1.v0();
                this.Y1.j0().setText(this.a0.getFieldText());
                o51 o51Var3 = this.Y1;
                o51Var3.z0 = this.Da;
                showDialog(o51Var3);
            }
        }
    }

    public final void mb(defpackage.pa7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.mb(pa7):void");
    }

    public final void mc(pa7 pa7Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        e41 G = m41.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new wm1(this, i);
        G.k(true);
        this.V3 = pa7Var;
        this.W3 = i;
    }

    public final void md(boolean z) {
        String M0;
        if (this.g4 != 3 && !bkc.w(this.f)) {
            cs1 cs1Var = this.p1;
            if (cs1Var != null && this.s4 != 0) {
                if (this.x4) {
                    Dd();
                } else {
                    boolean z2 = this.v4;
                    pa7 pa7Var = this.m4;
                    if (z2) {
                        if (pa7Var != null && pa7Var.y2()) {
                            this.p1.setTitle(kh6.G(this.m4.N1(), "Comments", new Object[0]));
                        } else {
                            this.p1.setTitle(kh6.M0(2131751954, null));
                        }
                    } else if (pa7Var != null) {
                        cs1Var.setTitle(kh6.G(pa7Var.N1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.q4 != null) {
                if (this.m4.N1() == 0) {
                    if (this.v4) {
                        M0 = kh6.M0(2131747896, null);
                    } else {
                        M0 = kh6.M0(2131747838, null);
                    }
                } else {
                    M0 = kh6.M0(2131751333, null);
                }
                pa7 pa7Var2 = this.q4;
                pa7Var2.k.message = M0;
                pa7Var2.v = M0;
                if (z) {
                    this.D0.M(pa7Var2, true, false);
                }
            }
        }
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        F6(((pfa) arrayList.get(0)).d, ((pfa) arrayList.get(0)).i);
        qfa.W(getAccountInstance(), arrayList, this.l6, this.F5, this.m4, null, this.D5, true, false, this.H5, null, z, i, 0, ((pfa) arrayList.get(0)).t, null, X6(), 0L, false, j, j7(), this.y5, null, false);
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

    public final void n5(pa7 pa7Var) {
        if (pa7Var.D == 4 && !this.I8) {
            boolean z = bna.a;
            if (!xi7.e1().contains("mapPreviewType")) {
                this.I8 = true;
                dk.p0(getParentActivity(), this.currentAccount, new sn1(this, (byte) 10), true, this.Da);
            }
        }
    }

    public final void n6(vd2 vd2Var, CharacterStyle characterStyle, String str) {
        or1 Z9 = Z9(vd2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().l0.get(ze8.i(str, false));
        qv0 qv0Var = new qv0(this, vd2Var, str, tL_contact, characterStyle, (byte) 3);
        if (tL_contact != null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                qv0Var.a(X1);
                return;
            } else {
                getMessagesStorage().a.b(new cw0(this, tL_contact, qv0Var, (byte) 27));
                return;
            }
        }
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = ze8.i(str, false);
        Z9.b = new hn1(this, getConnectionsManager().sendRequest(tL_contacts_resolvePhone, new no0(this, Z9, qv0Var, (byte) 15)), (byte) 2);
        Z9.d();
    }

    public final int n7() {
        return (int) (m7() * bm.M(71.0f));
    }

    public final boolean n8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.n8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void n9(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                TLRPC.User user = tL_contacts_resolvedPeer.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    TLRPC.TL_messages_getAttachMenuBot tL_messages_getAttachMenuBot = new TLRPC.TL_messages_getAttachMenuBot();
                    tL_messages_getAttachMenuBot.bot = xi7.s1(this.currentAccount).o1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getAttachMenuBot, new km(this, user, (byte) 14));
                }
            }
        }
    }

    public final void na() {
        yy2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        S5();
        this.Y1.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.Y1.X0(1, false);
        o51 o51Var = this.Y1;
        o51Var.Y2 = true;
        o51Var.b0(null);
        this.Y1.v0();
        o51 o51Var2 = this.Y1;
        o51Var2.z0 = this.Da;
        if (this.visibleDialog != null) {
            o51Var2.show();
        } else {
            showDialog(o51Var2);
        }
    }

    public final void nb(long j) {
        ks1 ks1Var;
        pa7 messageObject;
        int h7;
        int abs;
        int i = -1;
        if (this.A0 != null && (ks1Var = this.C0) != null && ks1Var.y < 0) {
            int i2 = 0;
            if (this.W6[0] && ks1Var.K0() == 0) {
                this.F7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                if (RecyclerView.S(childAt) >= 0 && (childAt instanceof vd2) && (messageObject = ((vd2) childAt).getMessageObject()) != null && messageObject.Z1() == j && (abs = Math.abs((h7 = h7(childAt)))) < i3) {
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
        f12 f12Var = this.y1;
        if (f12Var != null) {
            if (z && !we2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            f12Var.e(2, z2, true);
            if (!z) {
                this.U7 = 0;
            }
        }
    }

    public final void nd(int i, pa7 pa7Var) {
        pa7 pa7Var2;
        SparseArray sparseArray = this.I6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (pa7Var == null) {
            pa7Var2 = new pa7(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            pa7Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            pa7 pa7Var3 = (pa7) this.G6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (pa7Var3 != null) {
                if (pa7Var == null) {
                    pa7Var3.C = pa7Var2;
                } else {
                    pa7Var3.C = pa7Var;
                }
                tu1 tu1Var = this.D0;
                if (tu1Var != null) {
                    tu1Var.M(pa7Var3, true, false);
                }
            }
        }
        if (pa7Var == null) {
            sparseArray.remove(i);
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.g4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof kw1) && ((kw1) eVar).X7()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.o5(boolean):void");
    }

    public final void o6(defpackage.rg0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.o6(rg0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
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
                dk.c0(this.currentAccount, tL_error, this, tLObject2, new Object[0]);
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
            getNotificationCenter().k(dv7.Q, Long.valueOf(j));
            getMessagesController().i5(null);
            getNotificationCenter().k(dv7.r, new Object[0]);
            dv7 notificationCenter = getNotificationCenter();
            int i2 = xi7.w5;
            notificationCenter.k(2, 8192);
            if (z4 && z2 && !z3 && Y7() && !isFinishing()) {
                this.vb = true;
                sn1 sn1Var = this.zb;
                bm.r(sn1Var);
                bm.g3(sn1Var, 3000L);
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

    public final void o9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.pa7 r11, defpackage.vd2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.o9(java.lang.String, android.text.style.CharacterStyle, pa7, vd2, int, int):void");
    }

    public final void oa(final CharacterStyle characterStyle, final String str, boolean z, final vd2 vd2Var, final pa7 pa7Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (vd2Var != null) {
                    vd2Var.f3(-1);
                }
                String substring = str.substring(1);
                or1 Z9 = Z9(vd2Var, characterStyle);
                TLObject c2 = getMessagesController().c2(substring);
                bo1 bo1Var = new bo1(this, Z9, vd2Var, substring, characterStyle);
                TL_account.checkUsername checkusername = new TL_account.checkUsername();
                checkusername.username = substring;
                Z9.b = new hn1(this, getConnectionsManager().sendRequest(checkusername, new qo0(this, c2, bo1Var, substring, Z9, (byte) 4)), (byte) 7);
                Z9.d();
                return;
            } else if (characterStyle == null) {
                vy0 vy0Var = new vy0(1, (iwb) this.Da, (Context) getParentActivity(), false);
                vy0Var.G();
                if (str.startsWith("video?")) {
                    i = Utilities.z(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    vy0Var.O = bm.h0(i2, false, false);
                    vy0Var.P = false;
                } else {
                    vy0Var.O = v11.d(str, true);
                    vy0Var.P = false;
                    vy0Var.Q = true;
                }
                CharSequence[] charSequenceArr = (Z7() || !(pa7Var == null || (message = pa7Var.k) == null || !message.noforwards)) ? new CharSequence[]{kh6.M0(2131747483, null)} : new CharSequence[]{kh6.M0(2131747483, null), kh6.M0(2131751725, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        kw1.this.o9(str, characterStyle, pa7Var, vd2Var, i2, i3);
                    }
                };
                vy0Var.L = charSequenceArr;
                vy0Var.K = onClickListener;
                vy0Var.G0 = new o1(vd2Var, (byte) 12);
                showDialog(vy0Var);
                return;
            } else {
                if (vd2Var != null) {
                    vd2Var.f3(-1);
                }
                l6(vd2Var, pa7Var, characterStyle, str);
                return;
            }
        }
        Y9(pa7Var, false, false);
        String c = v11.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!we2.O(lowerCase, this.e) && !bkc.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().I3(lowerCase, this, 0, Z9(vd2Var, characterStyle));
                    return;
                } else {
                    Oa(0, str, characterStyle, vd2Var, false);
                    return;
                }
            }
            cs1 cs1Var = this.p1;
            if (cs1Var != null) {
                cs1Var.e(false, false);
            } else {
                Rb();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Oa(0, str, characterStyle, vd2Var, false);
        } else {
            int i3 = this.g4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new hk5(str, this.resourceProvider));
                    return;
                } else {
                    sa(str, false);
                    return;
                }
            }
            this.p9.k(str);
            if (this.g4 != 7) {
                finishFragment();
            }
        }
    }

    public final void ob() {
        int i;
        int i2;
        hs1 hs1Var = this.A0;
        if (hs1Var != null && this.C0 != null) {
            for (int childCount = hs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                i2 = RecyclerView.S(childAt);
                if (i2 >= 0) {
                    if (childAt instanceof vd2) {
                        if (((vd2) childAt).getCurrentMessagesGroup() == null) {
                            i = h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof pm1) {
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
            nn0 nn0Var = this.Dd;
            if (nn0Var.f != z) {
                nn0Var.a(z, true);
                if (!z && this.g4 == 7) {
                    ra6 ra6Var = (ra6) this.a4.getLayoutManager();
                    Object E = this.b4.E((ra6Var.M0() + ra6Var.K0()) / 2);
                    Object E2 = this.b4.E(ra6Var.K0());
                    Object E3 = this.b4.E(ra6Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.D0.G();
                        int K0 = this.C0.K0();
                        int M0 = this.C0.M0();
                        int i2 = ((pa7) E).k.id;
                        int i3 = ((pa7) E2).k.id;
                        int i4 = ((pa7) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((pa7) G.get(i6)).k.id == i3) {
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
                            if (((pa7) G.get(i6)).k.id == i4) {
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
                            if (((pa7) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.C0.g1(this.D0.K + i5, (this.A0.getHeight() - V6((pa7) G.get(i5), true)) / 2);
                        }
                    }
                }
                io ioVar = this.k3;
                if (ioVar != null) {
                    if (nn0Var.f) {
                        i = 2131745482;
                    } else {
                        i = 2131745481;
                    }
                    ioVar.c(kh6.M0(i, null), !kh6.a0, true);
                }
                yl5 yl5Var = this.M1;
                if (yl5Var != null && yl5Var.W) {
                    yl5Var.f(true);
                }
                iu1 iu1Var = this.Q1;
                if (iu1Var != null && iu1Var.W) {
                    iu1Var.f(true);
                }
                ys1 ys1Var = this.a0;
                if (ys1Var != null) {
                    ys1Var.L0();
                }
                qd();
            }
        }
    }

    public final void od(boolean z) {
        ys1 ys1Var = this.a0;
        if (ys1Var != null) {
            ys1Var.E2(z);
        }
    }

    @Override
    public final void onActivityResultFragment(int r12, int r13, final android.content.Intent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.onActivityResultFragment(int, int, android.content.Intent):void");
    }

    @Override
    public final boolean onBackPressed(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.onBackPressed(boolean):boolean");
    }

    @Override
    public final void onBecomeFullyHidden() {
        ArrayList arrayList;
        J7();
        if (!getMessagesController().N3() && getMessagesController().J3 <= 0 && getMessagesController().d4 < 2 && !getUserConfig().p() && (arrayList = this.M6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                pa7 pa7Var = (pa7) arrayList.get(i);
                if (pa7Var != null && !pa7Var.P3() && ((pa7.R4(pa7Var.k) || pa7Var.h4()) && !pa7Var.F4() && (pa7Var.k.media_unread || we2.V(this.e)))) {
                    gbc.z(pa7Var, false);
                }
            }
        }
        this.U3 = false;
        K7();
        ArrayList arrayList2 = gbc.R;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        u11 u11Var = this.yc;
        if (u11Var != null) {
            u11Var.a(false);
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
            ys1 ys1Var = this.a0;
            if (ys1Var != null) {
                ys1Var.o1();
                ys1 ys1Var2 = this.a0;
                ys1Var2.U0 = false;
                xz1 xz1Var = ys1Var2.V0;
                if (xz1Var != null) {
                    xz1Var.s(false);
                }
            }
            this.Yb = false;
        }
        if (this.K1 != null) {
            bm.g3(new mq1(this, (byte) 0), 600L);
        }
        if (this.H4 && !this.I4) {
            this.I4 = true;
            e41 I = m41.b0(this).I(2131623993, kh6.M0(2131743185, null), kh6.M0(2131743187, null));
            I.j = 5000;
            I.w = new mq1(this, (byte) 1);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        vf2 vf2Var = this.xa;
        if (vf2Var != null && vf2Var.d()) {
            this.xa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        pa7 pa7Var;
        long j;
        long j2;
        long j3;
        cs1 cs1Var = this.p1;
        if (cs1Var != null) {
            ViewTreeObserver viewTreeObserver = cs1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new sq1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        M5(true);
        if (!bm.R1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.C0() || !PhotoViewer.r0().V0()) && (pa7Var = MediaController.z().v0) != null && pa7.L4(pa7Var.k)) {
                    PhotoViewer.r0().T1(null, this, this.Da);
                    getFileLoader().e0(pa7Var.F0(), false);
                    MediaController.z().m(true, true, false, true);
                    PhotoViewer r0 = PhotoViewer.r0();
                    if (pa7Var.D != 0) {
                        j = this.l6;
                        j2 = this.d7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (r0.m1(pa7Var, null, null, null, null, null, null, 0, this.fb, null, j, j2, j3, false, null, null)) {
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
                    doc docVar = r02.G2;
                    pa7 pa7Var2 = r02.S4;
                    if (docVar != null && pa7Var2 != null) {
                        int i = pa7Var2.K1;
                        hf4.H(i).e0(pa7Var2.F0(), true);
                        z.G0 = false;
                        z.n();
                        z.F0 = docVar;
                        z.v0 = pa7Var2;
                        int i2 = z.n0 + 1;
                        z.n0 = i2;
                        docVar.K = new mt6(z, i2, pa7Var2, (byte) 1);
                        z.Q0 = false;
                        TextureView textureView = z.H0;
                        if (textureView != null) {
                            docVar.z0(textureView);
                        }
                        z.e(pa7Var2);
                        z.p0();
                        z.h0 = false;
                        pa7 pa7Var3 = z.v0;
                        z.v0 = pa7Var2;
                        if (!bna.k(true)) {
                            z.A0(z.s);
                        }
                        z.z0(z.v0);
                        dv7.f(i).k(dv7.j2, pa7Var2, pa7Var3);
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
        gt1 gt1Var = this.va;
        float f = 0.0f;
        if (z && this.qa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof kw1) {
                this.R4 = true;
                kw1 kw1Var = (kw1) eVar;
                kw1Var.sa = this;
                this.fragmentView.setAlpha(0.0f);
                this.m1.setSkipBackgroundDrawing(true);
                this.p1.setTranslationY(bm.M(8.0f));
                this.p1.getAvatarImageView().setAlpha(0.0f);
                this.p1.getAvatarImageView().setTranslationY(-bm.M(8.0f));
                this.ra = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ys1 ys1Var = this.a0;
                if (ys1Var != null) {
                    ys1Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), -2146483649);
                }
                bt1 bt1Var = this.T;
                if (bt1Var != null) {
                    bt1Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), -2146483649);
                }
                ys1 ys1Var2 = this.a0;
                if (ys1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = ys1Var2.getMeasuredHeight();
                }
                bt1 bt1Var2 = this.T;
                if (bt1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = bt1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                ys1 ys1Var3 = kw1Var.a0;
                if (ys1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = ys1Var3.getMeasuredHeight();
                }
                bt1 bt1Var3 = this.T;
                if (bt1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = bt1Var3.getMeasuredHeight();
                }
                this.na = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new fl(this, kw1Var, (byte) 6));
                Sc();
                AnimatorSet animatorSet = new AnimatorSet();
                this.ua = animatorSet;
                animatorSet.addListener(new qr1(this, kw1Var, runnable));
                this.ua.setDuration(300L);
                this.ua.setInterpolator(t63.f);
                this.ua.playTogether(ofFloat2);
                bm.g3(gt1Var, 200L);
                return this.ua;
            }
        }
        if (this.Ia && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof f8c) {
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
                ofFloat.addUpdateListener(new kf0(this, (byte) 2));
                this.Ja = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                yu1 yu1Var = this.m1;
                if (yu1Var != null) {
                    yu1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.ua = animatorSet2;
                animatorSet2.addListener(new rr1(this, z, runnable));
                this.ua.setDuration(150L);
                this.ua.playTogether(ofFloat);
                if (z) {
                    bm.g3(gt1Var, 200L);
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
        de deVar = this.P;
        if (deVar != null && dialog == deVar) {
            getMessagesController().V(0, this.l6, false);
            jq5 jq5Var = this.parentLayout;
            if (jq5Var != null && !jq5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
                removeSelfFromStack();
                ((e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1)).finishFragment();
                return;
            }
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        boolean z;
        cra craVar;
        bm.r(this.zb);
        e10 e10Var = this.rb;
        if (e10Var != null) {
            e10Var.w = null;
            gua guaVar = (gua) e10Var.d;
            if (guaVar.e(e10Var)) {
                guaVar.a(false);
            }
        }
        long j = this.l6;
        int[] iArr = gbc.O;
        ArrayList arrayList = new ArrayList(gbc.T.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pa7 pa7Var = (pa7) obj;
            if (pa7.B0(pa7Var.k) == j) {
                gbc.B(pa7Var);
            }
        }
        getMessagesController().G4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        c12 c12Var = this.c4;
        if (c12Var != null) {
            bm.r(c12Var.f);
            c12Var.I = false;
            xd4 xd4Var = c12Var.h;
            xd4Var.e &= xd4Var.d;
            xd4Var.b();
            nd4 nd4Var = c12Var.G;
            if (nd4Var != null) {
                nd4Var.a.b(false);
                nd4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = od4.a.a;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        ys1 ys1Var = this.a0;
        if (ys1Var != null) {
            ys1Var.f1();
        }
        cs1 cs1Var = this.p1;
        if (cs1Var != null && (craVar = cs1Var.d0) != null) {
            craVar.b(cs1Var.H);
        }
        qs1 qs1Var = this.X1;
        if (qs1Var != null && qs1Var.getAdapter() != null) {
            this.X1.getAdapter().P();
        }
        o51 o51Var = this.Y1;
        if (o51Var != null) {
            o51Var.d();
        }
        r rVar = this.q3;
        if (rVar != null) {
            rVar.j();
        }
        yy2 e = yy2.e();
        if (e.l == this.J9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.ea);
        dv7.e().j(this.fa);
        getNotificationCenter().j(this.ga);
        getNotificationCenter().j(this.ha);
        K7();
        so1 so1Var = this.d6;
        if (so1Var != null) {
            bm.r(so1Var);
            this.d6 = null;
        }
        dv7 notificationCenter = getNotificationCenter();
        ot1 ot1Var = this.Ma;
        notificationCenter.getClass();
        boolean z2 = o21.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(ot1Var)) {
                notificationCenter.o();
            }
            xi7 messagesController = getMessagesController();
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
            t7d t7dVar = this.Jb;
            if (t7dVar != null) {
                t7dVar.a();
                this.Jb = null;
            }
            getNotificationCenter().n(this, dv7.s);
            if (this.g4 == 0 && bm.R1()) {
                getNotificationCenter().k(dv7.j0, Long.valueOf(this.l6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController z3 = MediaController.z();
                if (z3.T1 == null) {
                    z3.T1 = new pw(z3, (byte) 9);
                }
                a.d.postDelayed(z3.T1, 5000L);
            }
            o54 o54Var = this.T3;
            if (o54Var != null) {
                o54Var.g();
            }
            if (this.f != null) {
                getMessagesController().j1.remove(Long.valueOf(this.f.id));
            }
            bm.B2(getParentActivity(), this.classGuid);
            o51 o51Var2 = this.Y1;
            if (o51Var2 != null) {
                o51Var2.C0();
                this.Y1 = null;
            }
            bm.N3(getParentActivity());
            if (we2.T(this.e)) {
                getMessagesController().k5(this.e, this.classGuid, true, null);
                TLRPC.ChatFull chatFull = this.s8;
                if (chatFull != null && chatFull.linked_chat_id != 0) {
                    getMessagesController().k5(getMessagesController().M0(Long.valueOf(this.s8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            zu1 zu1Var = this.w9;
            if (zu1Var != null) {
                zu1Var.e(false);
            }
            js1 js1Var = this.B0;
            if (js1Var != null) {
                js1Var.N();
            }
            ht1 ht1Var = this.Va;
            if (ht1Var != null) {
                ht1Var.c();
            }
            this.Aa = null;
            jq5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!Td ? 1 : 0);
                jq5 parentLayout2 = getParentLayout();
                if (parentLayout2 != null && parentLayout2.getPulledDialogs() != null) {
                    int i3 = 0;
                    while (i3 < parentLayout2.getPulledDialogs().size()) {
                        if (((me0) parentLayout2.getPulledDialogs().get(i3)).b > indexOf) {
                            parentLayout2.getPulledDialogs().remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                }
            }
            Td = false;
            u11 u11Var = this.yc;
            if (u11Var != null) {
                u11Var.a(false);
                this.yc = null;
            }
            fe2 fe2Var = this.Fa;
            kw1 kw1Var = fe2Var.a;
            ArrayList arrayList2 = fe2Var.f;
            ArrayList arrayList3 = fe2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                kw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                kw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            u09 u09Var = this.v8;
            if (u09Var != null) {
                u09Var.b(true);
                this.v8 = null;
            }
            v3b v3bVar = this.ud;
            if (v3bVar != null) {
                v3bVar.setMessageCell(null);
                bm.E2(this.ud);
                this.ud = null;
                return;
            }
            return;
        }
        ul4.j("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.ic = true;
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null && pa7.L4(pa7Var.k)) {
            MediaController.z().l(true, true);
        } else {
            MediaController.z().s0(this.N8, null, null, false);
        }
        v3b v3bVar = this.ud;
        if (v3bVar != null) {
            v3bVar.setMessageCell(null);
            bm.E2(this.ud);
            this.ud = null;
        }
        super.onRemoveFromParent();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        o51 o51Var;
        o51 o51Var2;
        boolean z;
        boolean z2;
        boolean z3;
        f32 f32Var;
        ys1 ys1Var = this.a0;
        boolean z4 = false;
        if (ys1Var != null && i == 2 && ys1Var.Y3 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                qfa.B(ys1Var.R).n0(ys1Var.X3, ys1Var.Y3);
            }
            ys1Var.Y3 = null;
            ys1Var.X3 = null;
        }
        qs1 qs1Var = this.X1;
        if (qs1Var != null && qs1Var.getAdapter() != null) {
            k77 adapter = this.X1.getAdapter();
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
            o51 o51Var3 = this.Y1;
            if (o51Var3 != null) {
                o51Var3.p1.n0();
            }
            ng2 ng2Var = this.Aa;
            if (ng2Var != null && (f32Var = ng2Var.N1) != null) {
                f32Var.p1.n0();
            }
        } else if ((i == 5 || i == 30) && (o51Var = this.Y1) != null) {
            if (i == 5 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                o51Var.K0();
            }
        } else if ((i == 17 || i == 18) && (o51Var2 = this.Y1) != null) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o51Var2.p1;
            if (iArr.length > 0 && iArr[0] == 0) {
                z4 = true;
            }
            chatAttachAlertPhotoLayout.j0(z4);
            this.Y1.p1.n0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                String M0 = kh6.M0(2131689472, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131746978, null);
                alertDialog$Builder.g(kh6.M0(2131746966, null), new hq1(this, (byte) 2));
                alertDialog$Builder.j(kh6.M0(2131747497, null), null);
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
                    ptc.l(this.e, null, this.r8, null, getParentActivity(), this, getAccountInstance());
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
                ptc.m(user2, z2, z3, getParentActivity(), getMessagesController().Y1(this.f.id), getAccountInstance());
                return;
            }
            ptc.h(getParentActivity(), null, i);
        }
    }

    @Override
    public final void onResume() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.onResume():void");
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
            v45 v45Var = this.J;
            if (v45Var != null) {
                Iterator it = v45Var.w.iterator();
                while (it.hasNext()) {
                    om0 om0Var = ((qm0) it.next()).j0;
                    if (om0Var != null) {
                        om0Var.h = true;
                    }
                }
            }
            v45 v45Var2 = this.K;
            if (v45Var2 != null) {
                Iterator it2 = v45Var2.w.iterator();
                while (it2.hasNext()) {
                    om0 om0Var2 = ((qm0) it2.next()).j0;
                    if (om0Var2 != null) {
                        om0Var2.h = true;
                    }
                }
            }
            Paint paint = this.Y8;
            if (paint != null) {
                paint.setColor(getThemedColor(nwb.s8));
            }
            RadialProgressView radialProgressView = this.s0;
            if (radialProgressView != null) {
                if (T7()) {
                    i2 = nwb.Ka;
                } else {
                    i2 = nwb.Zc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            ct1 ct1Var = this.d1;
            if (ct1Var != null) {
                ct1Var.setAccentColor(getThemedColor(nwb.Di));
            }
            ny0 ny0Var = this.I0;
            if (ny0Var != null && ny0Var.getBackground() != null && ((themedColor4 = getThemedColor(nwb.Di)) != this.L0 || this.Xb != nwb.I.o())) {
                this.L0 = themedColor4;
                this.Xb = nwb.I.o();
                Drawable background = this.I0.getBackground();
                nwb.H1(background, themedColor4, false);
                nwb.H1(background, ewb.b(themedColor4), true);
            }
            xb();
        } catch (Exception e) {
            mf4.g(e, true);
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
                numberTextView.setTextColor(getThemedColor(nwb.We));
            }
            RadialProgressView radialProgressView3 = this.Z2;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(nwb.Ve));
            }
            ic6 ic6Var = this.i2;
            if (ic6Var != null && this.S0) {
                ic6Var.setEmojiColor(getThemedColor(nwb.Xe));
            }
            if (this.P0 != null && (themedColor3 = getThemedColor(nwb.y6)) != this.M0) {
                this.M0 = themedColor3;
                this.P0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.Q0 != null && (themedColor2 = getThemedColor(nwb.Di)) != this.N0) {
                this.N0 = themedColor2;
                this.Q0.setTint(themedColor2);
            }
            if (this.R0 != null && (themedColor = getThemedColor(nwb.H6)) != this.O0) {
                this.O0 = themedColor;
                this.R0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            yo8 yo8Var = this.Kd;
            if (yo8Var != null && (i = this.T0) >= 0) {
                yo8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(nwb.p7);
                for (r7 r7Var : set2) {
                    if (r7Var != null) {
                        r7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int x0 = nwb.x0(null, nwb.p7, false);
                for (r7 r7Var2 : set) {
                    if (r7Var2 != null) {
                        r7Var2.a(x0, x0);
                    }
                }
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        xw1 xw1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = dv7.r;
        int i2 = dv7.L2;
        int i3 = dv7.I0;
        int i4 = dv7.s;
        if (z) {
            if (!this.g6) {
                this.g6 = true;
                ed();
            }
            iArr = this.ea == 0 ? new int[]{i, i4, i3, i2, dv7.C} : new int[]{i, i4, i3, i2};
            this.f6 = false;
            if (!z2) {
                this.h6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = bkc.D(this.f) ? new int[]{i, i4, i3, i2, dv7.X} : null;
            ys1 ys1Var = this.a0;
            if (ys1Var != null && (xw1Var = ys1Var.H2) != null) {
                bm.r(xw1Var);
                ys1Var.H2 = null;
            }
        }
        p5();
        this.ea = getNotificationCenter().p(iArr, this.ea, true);
    }

    public final void p5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.p5():void");
    }

    public final void p6(int r35, java.lang.Object... r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.p6(int, java.lang.Object[]):void");
    }

    public final pa7 p7() {
        View view = this.x9;
        if (view instanceof vd2) {
            return ((vd2) view).getMessageObject();
        }
        if (view instanceof pm1) {
            return ((pm1) view).getMessageObject();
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
                    xi7 messagesController = getMessagesController();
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
                    xi7 messagesController2 = getMessagesController();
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
                    xi7 messagesController3 = getMessagesController();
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
                xi7 messagesController4 = getMessagesController();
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
                xi7 messagesController5 = getMessagesController();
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
            SharedPreferences.Editor edit = xi7.s1(this.currentAccount).Z3.edit();
            edit.putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
            this.V4.clear();
            this.X4.clear();
            this.Z4 = 0;
            this.d5 = 0;
            this.e5 = 0;
            id(0, true);
        }
        if (we2.p0(this.e) && we2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                ml7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new ek7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().g0(j, 0, getMessagesController().j1(-this.e.id));
                getMessagesController().j4.s(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.l6, z);
            ml7 messagesStorage2 = getMessagesStorage();
            long j2 = this.l6;
            messagesStorage2.getClass();
            messagesStorage2.J(new nk7(messagesStorage2, j2, (byte) 0));
            f7c f7cVar = getMessagesController().j4;
            f7cVar.getClass();
            bm.f3(new dr2((Object) f7cVar, -this.l6, true, (byte) 4));
        }
        this.e6.put(j, 0);
        x9c x9cVar = this.g2;
        if (x9cVar != null) {
            x9cVar.setAllTopicsHidden(false);
        }
        if (j == this.s4) {
            K5(false, null);
            this.D0.J(false);
        }
    }

    public final void pa(long j, final pa7 pa7Var, int i, final long j2, final int i2, final int i3, final pa7 pa7Var2) {
        int i4 = i;
        final TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = xi7.l1(M0);
        tL_messages_getDiscussionMessage.msg_id = i4;
        if (o21.a) {
            mf4.b("getDiscussionMessage chat = " + M0.id + " msg_id = " + i4);
        }
        this.md = 0;
        this.nd = false;
        this.pd = null;
        this.qd = null;
        hs1 hs1Var = this.A0;
        if (hs1Var != null) {
            hs1Var.m1();
        }
        if (this.ld != -1) {
            getConnectionsManager().cancelRequest(this.ld, false);
        }
        if (this.kd != -1) {
            getConnectionsManager().cancelRequest(this.kd, false);
        }
        if (pa7Var2 != null) {
            i4 = pa7Var2.f1();
        }
        this.md = i4;
        this.nd = false;
        this.od = System.currentTimeMillis();
        hs1 hs1Var2 = this.A0;
        if (hs1Var2 != null) {
            hs1Var2.m1();
        }
        final int i5 = this.id + 1;
        this.id = i5;
        this.kd = getConnectionsManager().sendRequest(tL_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final kw1 kw1Var = kw1.this;
                final int i6 = i5;
                final int i7 = i2;
                final long j3 = j2;
                final int i8 = i3;
                final pa7 pa7Var3 = pa7Var2;
                final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage2 = tL_messages_getDiscussionMessage;
                final TLRPC.Chat chat = M0;
                final pa7 pa7Var4 = pa7Var;
                bm.f3(new hk1(kw1Var, new Runnable(i6, i7, j3, tLObject, i8, pa7Var3, tL_messages_getDiscussionMessage2, chat, pa7Var4) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final pa7 f;
                    public final TLRPC.TL_messages_getDiscussionMessage h;
                    public final TLRPC.Chat n;
                    public final pa7 r;

                    {
                        this.d = tLObject;
                        this.e = i8;
                        this.f = pa7Var3;
                        this.h = tL_messages_getDiscussionMessage2;
                        this.n = chat;
                        this.r = pa7Var4;
                    }

                    @Override
                    public final void run() {
                        int i9;
                        final kw1 kw1Var2 = kw1.this;
                        if (this.b != kw1Var2.id) {
                            return;
                        }
                        kw1Var2.kd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            kw1Var2.pd = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            kw1Var2.getMessagesController().k4(kw1Var2.pd.users, false);
                            kw1Var2.getMessagesController().d4(kw1Var2.pd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = kw1Var2.pd;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i10 = 0; i10 < kw1Var2.pd.messages.size(); i10++) {
                                TLRPC.Message message = kw1Var2.pd.messages.get(i10);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i11 = this.c;
                        final int i12 = this.e;
                        final pa7 pa7Var5 = this.f;
                        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage3 = this.h;
                        final TLRPC.Chat chat2 = this.n;
                        final pa7 pa7Var6 = this.r;
                        if (size > 0) {
                            TLRPC.Message message2 = (TLRPC.Message) arrayList.get(0);
                            TLRPC.TL_messages_getReplies tL_messages_getReplies = new TLRPC.TL_messages_getReplies();
                            tL_messages_getReplies.peer = kw1Var2.getMessagesController().m1(message2.peer_id);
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
                            final int i13 = kw1Var2.jd + 1;
                            kw1Var2.jd = i13;
                            kw1Var2.ld = kw1Var2.getConnectionsManager().sendRequest(tL_messages_getReplies, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    bm.f3(new cq1(kw1.this, i13, tLObject3, tL_error2, i11, pa7Var5, tL_messages_getDiscussionMessage3, chat2, i12, pa7Var6, (byte) 0));
                                }
                            });
                            return;
                        }
                        kw1Var2.Pa(kw1Var2.pd, kw1Var2.qd, i11, pa7Var5, tL_messages_getDiscussionMessage3, chat2, i12, pa7Var6);
                    }
                }, (byte) 14));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.kd, this.classGuid);
    }

    public final boolean pb() {
        ys1 ys1Var = this.a0;
        if (ys1Var != null && ys1Var.W0() && !this.a0.d1 && !MediaController.z().J()) {
            this.o5 = true;
            ys1 ys1Var2 = this.a0;
            this.p5 = ys1Var2.P;
            this.q5 = ys1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void pc(TLRPC.TL_game tL_game, pa7 pa7Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
            String M0 = kh6.M0(2131689472, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (X1 != null) {
                str3 = sx2.m(0, X1.first_name, X1.last_name);
            }
            deVar.U = kh6.a0(null, null, 2131752992, str3);
            alertDialog$Builder.j(kh6.M0(2131747497, null), new aq1(this, tL_game, pa7Var, str, j));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            showDialog(deVar);
            return;
        }
        String p = bkc.p(X1);
        if (!bm.R1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (X1 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new q8d(str, str2, tL_game.title, tL_game.short_name, pa7Var));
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
        q8d.a0(str, pa7Var, parentActivity, str6, str3);
    }

    public final void pd(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        f12 f12Var = this.y1;
        boolean z3 = false;
        if (f12Var != null) {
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
            f12Var.b(6).c = z;
            j37 j37Var = f12Var.e[6];
            if (j37Var != null) {
                ((nw1) j37Var.b).b(z, true);
            }
            f12 f12Var2 = this.y1;
            if (this.pb) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            f12Var2.b(5).c = z2;
            j37 j37Var2 = f12Var2.e[5];
            if (j37Var2 != null) {
                ((nw1) j37Var2.b).b(z2, true);
            }
        }
        this.L3 = i3;
        this.M3 = i2;
        qd();
        io ioVar = this.k3;
        if (ioVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            ioVar.setClickable(z3);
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
    public final ca2 q() {
        return this.p1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.q6(int, java.lang.Object[]):void");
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

    public final void q8(ik ikVar, Runnable runnable) {
        if (!this.isFinished) {
            if (ik.n(s5b.u(this.currentAccount, ikVar.a).m()).b < ikVar.b) {
                jk jkVar = ikVar.a;
                if (jkVar == jk.a) {
                    new m7b(getParentActivity(), getResourceProvider(), ikVar.a(), 13, bs4.i(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (jkVar == jk.b) {
                    new fqb(getParentActivity(), getResourceProvider(), ikVar, null).show();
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
        n8d b = n8d.b(i, j, user.id, tL_inlineBotWebView.text, tL_inlineBotWebView.url, 1, 0, j7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
            return;
        }
        String E1 = xi7.s1(this.currentAccount).E1(user.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            xi7.s1(this.currentAccount);
            xi7.g5(E1, this);
            return;
        }
        fy0 fy0Var = new fy0(getParentActivity(), getResourceProvider());
        fy0Var.B(false);
        fy0Var.C0 = true;
        fy0Var.m0 = getParentActivity();
        fy0Var.x(this, b);
        fy0Var.show();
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
                    pa7 pa7Var = (pa7) sparseArrayArr[i2].valueAt(i3);
                    if (pa7Var.D4()) {
                        i = 3;
                    } else if (pa7Var.T3()) {
                        if (pa7Var.Z3()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (pa7Var.A3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            vf2 vf2Var = this.xa;
            if (vf2Var != null && vf2Var.d()) {
                this.xa.setHiddenByScroll(true);
            }
            Bundle j = bh4.j(3, "onlySelect", "dialogsType", true);
            j.putInt("messagesCount", this.u6);
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            j.putBoolean("canSelectTopics", true);
            bm3 bm3Var = new bm3(j);
            bm3Var.E2 = this;
            presentFragment(bm3Var);
            return;
        }
        if (Z7()) {
            if (a() > 0) {
                M0 = kh6.M0(2131750487, null);
            } else if (we2.T(this.e) && !this.e.megagroup) {
                M0 = kh6.M0(2131750489, null);
            } else {
                M0 = kh6.M0(2131750488, null);
            }
        } else {
            M0 = kh6.M0(2131750490, null);
        }
        if (z) {
            yl5 yl5Var = this.z2;
            if (yl5Var == null) {
                int indexOfChild = this.m1.indexOfChild(this.U);
                if (indexOfChild != -1) {
                    yl5Var = x4(310.0f, 1, indexOfChild + 1, false);
                    this.z2 = yl5Var;
                } else {
                    return;
                }
            }
            yl5Var.u(M0);
            this.z2.y(this.actionBar.getActionMode().j(11), true);
            return;
        }
        yl5 yl5Var2 = this.A2;
        if (yl5Var2 == null) {
            int indexOfChild2 = this.m1.indexOfChild(this.U);
            if (indexOfChild2 == -1) {
                return;
            }
            yl5Var2 = x4(310.0f, 3, indexOfChild2 + 1, false);
            this.A2 = yl5Var2;
        }
        yl5Var2.u(M0);
        this.A2.y(this.e1.getForwardButton(), true);
    }

    public final int qb(defpackage.pa7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.qb(pa7):int");
    }

    public final void qc(boolean z) {
        xz xzVar = this.Ac;
        if (z) {
            if (xzVar == null) {
                xz xzVar2 = new xz(this, (byte) 3);
                this.Ac = xzVar2;
                bm.g3(xzVar2, 100L);
                return;
            }
            return;
        }
        if (xzVar != null) {
            bm.r(xzVar);
        }
        this.Ac = null;
        this.zc = false;
        hd(true);
    }

    public final void qd() {
        io ioVar = this.j3;
        if (ioVar != null) {
            boolean z = !kh6.a0;
            int i = this.L3;
            if (i < 0) {
                ioVar.c("", z, true);
            } else if (i == 0) {
                ioVar.c(kh6.M0(2131747837, null), z, true);
            } else if (this.G3) {
                ioVar.c(kh6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.g4 != 7 && !this.Dd.f) {
                ioVar.c(kh6.a0(null, null, 2131747495, Integer.valueOf(this.M3 + 1), Integer.valueOf(this.L3)), z, true);
            } else {
                ioVar.c(kh6.G(i, "SearchMessagesResultCount", kh6.E(i, ' ')), z, true);
            }
        }
    }

    @Override
    public final boolean r(final defpackage.bm3 r24, final java.util.ArrayList r25, final java.lang.CharSequence r26, boolean r27, final boolean r28, final int r29, final int r30, defpackage.f8c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.r(bm3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, f8c):boolean");
    }

    public final boolean r5() {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(2131744974, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(kh6.a0("SlowModeHint", null, 2131744975, slowModeTimer));
        k10.u(null, 2131747497, alertDialog$Builder, null);
        return false;
    }

    public final void r6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.r6(int, java.lang.Object[]):void");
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
        qfa.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, X6(), 0L, j7(), this.y5);
    }

    public final void r9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, final int i, pa7 pa7Var, int i2, int i3, pa7 pa7Var2) {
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
            final long B0 = pa7.B0(((pa7) arrayList.get(0)).k);
            bundle.putLong("chat_id", -B0);
            bundle.putInt("message_id", Math.max(1, tL_messages_discussionMessage.read_inbox_max_id));
            bundle.putInt("unread_count", tL_messages_discussionMessage.unread_count);
            if (messages_messages != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            kw1 kw1Var = new kw1(bundle);
            kw1Var.Pb(arrayList, chat, tL_messages_getDiscussionMessage.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
            if (i != 0) {
                kw1Var.e8 = i;
            }
            if (pa7Var != null && (messageReplies = pa7Var.k.replies) != null && (messageReplies2 = kw1Var.m4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (pa7Var != null && (tL_messageReactions = pa7Var.k.reactions) != null) {
                kw1Var.m4.k.reactions = tL_messageReactions;
            }
            av6 av6Var = new av6(this, new boolean[]{false}, i2, kw1Var, (byte) 12);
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
                final int classGuid = kw1Var.getClassGuid();
                dv7.f(this.currentAccount).a(new nr1(this, classGuid, av6Var, kw1Var), dv7.C);
                final int i7 = i4;
                Utilities.d.b(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        kw1 kw1Var2 = kw1.this;
                        xi7 messagesController = kw1Var2.getMessagesController();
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
                        messagesController.V3(messages_messages2, size2, B0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((pa7) k10.g(1, arrayList)).f1(), 1, false, 0, true, kw1Var2.x4, null);
                    }
                });
                return;
            }
            av6Var.run();
            return;
        }
        this.md = 0;
        this.nd = false;
        this.A0.m1();
        if (pa7Var2 != null) {
            va(pa7Var2);
        } else if (getParentActivity() != null) {
            m41.b0(this).t(kh6.M0(2131752293, null), this.Da).j();
        }
    }

    public final void ra(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        pa7 pa7Var;
        ta7 ta7Var = this.x5;
        if (ta7Var != null && this.eb == null) {
            TLRPC.Peer peer = null;
            if (ta7Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.Y5;
                CharSequence fieldText = this.a0.getFieldText();
                pa7 pa7Var2 = this.F5;
                if (pa7Var2 == this.m4) {
                    pa7Var = null;
                } else {
                    pa7Var = pa7Var2;
                }
                ta7Var.e(i2, webPage, fieldText, pa7Var, this.D5, this.H5);
            }
            if (!this.x5.c()) {
                this.Yb = this.a0.o3;
                Context context = this.m1.getContext();
                sm0 sm0Var = this.S8;
                ta7 ta7Var2 = this.x5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                iw1 iw1Var = this.Da;
                zv1 zv1Var = this.D5;
                if (zv1Var != null && zv1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                ut1 ut1Var = new ut1(this, context, this, sm0Var, ta7Var2, user, chat, i3, iw1Var, i, z);
                this.eb = ut1Var;
                this.x5.x = ut1Var;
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
                    ys1 ys1Var = this.a0;
                    ys1Var.U0 = true;
                    xz1 xz1Var = ys1Var.V0;
                    if (xz1Var != null) {
                        xz1Var.s(true);
                    }
                    this.a0.g2();
                    this.S3 = true;
                }
                bm.j3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void rb() {
        sb(false, null);
    }

    public final void rc(vd2 vd2Var, int i, int i2, int i3) {
        if (!this.C2.W || this.gc != vd2Var || this.hc != i3) {
            pa7 messageObject = vd2Var.getMessageObject();
            if (messageObject != null && (pa7.n1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) pa7.n1(messageObject);
                if (pa7.W4(tL_messageMediaPoll) && !pa7.U4(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.C2.u(kh6.M0(2131746825, null));
                        this.gc = vd2Var;
                        this.hc = i3;
                        this.C2.x(v7(vd2Var, i2), w7(vd2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.C2.u(kh6.M0(2131746824, null));
                this.gc = vd2Var;
                this.hc = i3;
                this.C2.x(v7(vd2Var, i2), w7(vd2Var, i3), true);
            }
        }
    }

    public final void rd() {
        d6();
        String str = this.J3;
        if (str != null) {
            this.s2.e.setText(kh6.a0(null, null, 2131749092, str));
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
            cs1 cs1Var = this.p1;
            if (cs1Var != null) {
                cs1Var.b();
            }
        }
    }

    public final void s5(Runnable runnable, ik ikVar, boolean z) {
        if (ikVar != null && z) {
            cw0 cw0Var = new cw0(this, ikVar, runnable, (byte) 29);
            s5b u = s5b.u(this.currentAccount, ikVar.a);
            if (!u.e) {
                u.n(cw0Var, true, true);
                return;
            } else {
                cw0Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void s6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.s6(int, java.lang.Object[]):void");
    }

    public final float s7(float f) {
        kw1 kw1Var = this.Ca;
        if (kw1Var != null) {
            this = kw1Var;
        }
        g12 g12Var = this.b1;
        if (g12Var == null) {
            return 0.0f;
        }
        return g12Var.c(f);
    }

    public final void s8(TLRPC.Document document) {
        this.L4.put(document, 0);
        qfa.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, X6(), 0L, j7(), this.y5);
    }

    public final void s9(long j, long j2) {
        er0.b(this.currentAccount).i(j, j2, false);
        this.Lc = null;
    }

    public final void sa(String str, boolean z) {
        boolean z2;
        vs1 vs1Var;
        t7 t7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                d6();
                yl5 yl5Var = this.K1;
                if (yl5Var != null && yl5Var.W) {
                    yl5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                yl5 yl5Var2 = this.L1;
                if (yl5Var2 != null && yl5Var2.W) {
                    yl5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    bm.g3(new um1(this, str, (byte) 3), 200L);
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
                    ys2 ys2Var = this.f0;
                    if (ys2Var != null) {
                        ys2Var.b(false);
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
                kt1 kt1Var = this.D1;
                if (kt1Var != null && kt1Var.F > 0.5f) {
                    kt1Var.g(false);
                }
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!we2.V(this.e) || !we2.t0(this.e) || this.J3 == null)) {
                    this.G1 = (byte) 0;
                } else {
                    this.G1 = (byte) 2;
                }
                this.k5 = false;
                int i2 = this.d4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    qk5.a(i3).b(3).a();
                } else {
                    qk5 a = qk5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                ts1 ts1Var = this.F1;
                if (ts1Var != null) {
                    ts1Var.h.clear();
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
                    this.k0.setSearchFieldHint(kh6.M0(2131745427, null));
                }
                getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, false, this.F3);
                id(0, true);
                this.s2.e(true, true);
                oc(true);
                vs1 vs1Var2 = this.E1;
                if (vs1Var2 != null) {
                    vs1Var2.b(!contains);
                    rd();
                }
                if ((contains || z) && this.J3 != null && (vs1Var = this.E1) != null) {
                    int currentPosition = vs1Var.a.getCurrentPosition();
                    byte b = this.G1;
                    if (currentPosition != b) {
                        this.E1.a.e(b, b);
                    }
                }
                qk5.a(this.currentAccount).c(this.J3);
                this.I1.f.O(true);
                View currentView = this.F1.getCurrentView();
                if (currentView instanceof sw1) {
                    ((sw1) currentView).a.td(this.J3);
                }
            }
        }
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        sn1 sn1Var = this.Pa;
        if (sn1Var != null) {
            bm.r(sn1Var);
        }
        ys1 ys1Var = this.a0;
        if (ys1Var != null && this.m1 != null && ys1Var.getAdjustPanLayoutHelper() != null && !this.a0.getAdjustPanLayoutHelper().f) {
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

    public final void sb(boolean r12, defpackage.so1 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.sb(boolean, so1):void");
    }

    public final void sc(boolean z) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= xi7.s1(this.currentAccount).n4.u2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!njc.h(this.currentAccount).p() && !xi7.s1(this.currentAccount).N3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = xi7.s1(i3).n4.A3.i;
                } else {
                    d = xi7.s1(i3).n4.B3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new pgc(bm.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    m41 b0 = m41.b0(this);
                    if (z) {
                        i = 2131743390;
                    } else {
                        i = 2131751306;
                    }
                    String M0 = kh6.M0(i, null);
                    if (z) {
                        i2 = 2131743389;
                    } else {
                        i2 = 2131751305;
                    }
                    e41 I = b0.I(2131624208, M0, bm.J2(bm.Q2(kh6.M0(i2, null), -1, 2, new wm1(this, z, (byte) 1), null), spannableString, "%d"));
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
        hs1 hs1Var;
        pa7 pa7Var;
        TLRPC.Message message;
        long j;
        oe0 oe0Var;
        float f;
        float f2;
        ys1 ys1Var;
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
        cs1 cs1Var = this.p1;
        float f4 = 0.0f;
        if (cs1Var != null) {
            cs1Var.setOccupyStatusBar(!z);
            cs1 cs1Var2 = this.p1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            cs1Var2.setLayoutParams(k1f.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        ys1 ys1Var2 = this.a0;
        if (ys1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            ys1Var2.setVisibility(i);
        }
        nnb nnbVar = this.s1;
        if (nnbVar != null) {
            if (this.r5 && !z && ((ys1Var = this.a0) == null || !ys1Var.o4)) {
                i2 = 0;
            }
            nnbVar.setVisibility(i2);
        }
        qs1 qs1Var = this.X1;
        if (qs1Var != null) {
            ViewPropertyAnimator animate = qs1Var.animate();
            if (!this.a0.o4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(t63.f).start();
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                oe0Var = new oe0(false);
            } else {
                oe0Var = null;
            }
            aVar.setBackButtonDrawable(oe0Var);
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
        hs1 hs1Var2 = this.A0;
        if (hs1Var2 != null) {
            int childCount = hs1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                hs1Var = this.A0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = hs1Var.getChildAt(i3);
                boolean z5 = childAt instanceof vd2;
                if (z5) {
                    pa7Var = ((vd2) childAt).getMessageObject();
                } else if (childAt instanceof pm1) {
                    pa7Var = ((pm1) childAt).getMessageObject();
                } else {
                    pa7Var = null;
                }
                if (pa7Var != null && (message = pa7Var.k) != null && message.media_unread && message.mentioned) {
                    if (!pa7.R4(message) && !pa7Var.h4()) {
                        int i4 = this.D6 - 1;
                        this.D6 = i4;
                        if (i4 <= 0) {
                            this.D6 = 0;
                            this.E6 = true;
                            nc(false);
                        } else {
                            this.y1.c(2, i4, true);
                        }
                        xi7 messagesController = getMessagesController();
                        int f1 = pa7Var.f1();
                        if (we2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.v3(j, f1, this.l6);
                        pa7Var.k.media_unread = false;
                    }
                    if (z5) {
                        vd2 vd2Var = (vd2) childAt;
                        vd2Var.setHighlighted(false);
                        vd2Var.o3();
                    }
                }
                i3++;
            }
            hs1Var.setItemAnimator(null);
        }
        Qc(false);
        ud();
        ss1 ss1Var = this.m2;
        if (ss1Var != null) {
            if (!z && !this.ob) {
                z3 = true;
            } else {
                z3 = false;
            }
            ss1Var.setEnabled(z3);
        }
        ss1 ss1Var2 = this.o2;
        if (ss1Var2 != null) {
            if (!z && !this.ob) {
                z2 = true;
            } else {
                z2 = false;
            }
            ss1Var2.setEnabled(z2);
        }
        wt1 wt1Var = this.M2;
        if (wt1Var != null) {
            wt1Var.setEnabled(!isInPreviewMode());
        }
        yu1 yu1Var = this.m1;
        if (yu1Var != null) {
            if (this.inBubbleMode || this.ob || this.inPreviewMode) {
                z4 = false;
            }
            yu1Var.setOccupyStatusBar(z4);
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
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
            yo8 yo8Var = this.Kd;
            if (yo8Var != null) {
                yo8Var.setAnimatedVisibility(this.Bd.e);
            }
        } else {
            int i6 = 8;
            if (i == 3) {
                nn0 nn0Var = this.Cd;
                float f3 = 1.0f - nn0Var.e;
                this.b1.setAlpha(f3);
                g12 g12Var = this.b1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                g12Var.setVisibility(i3);
                float f4 = 1.0f - nn0Var.e;
                x9c x9cVar = this.g2;
                if (x9cVar != null) {
                    x9cVar.setAlpha(f4);
                    x9c x9cVar2 = this.g2;
                    if (f4 <= 0.0f) {
                        i5 = 8;
                    }
                    x9cVar2.setVisibility(i5);
                }
            } else if (i == 4) {
                kd kdVar = this.Z3;
                nn0 nn0Var2 = this.Dd;
                if (kdVar != null) {
                    float f5 = nn0Var2.e;
                    kdVar.setAlpha(f5);
                    kd kdVar2 = this.Z3;
                    if (f5 > 0.0f) {
                        i6 = 0;
                    }
                    kdVar2.setVisibility(i6);
                }
                if (nn0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                t02 t02Var = this.Z;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                t02Var.setVisibility(i2);
                x5();
                if (nn0Var2.e >= 1.0f) {
                    z2 = false;
                }
                hs1 hs1Var = this.A0;
                if (z2) {
                    i4 = 0;
                }
                hs1Var.setVisibility(i4);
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

    public final void t5() {
        if (this.O3 != null) {
            return;
        }
        vt1 vt1Var = new vt1(this, getParentActivity(), this, this.Da);
        this.O3 = vt1Var;
        this.m1.addView(vt1Var, 17, k1f.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void t6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.t6(int, java.lang.Object[]):void");
    }

    public final float t7(t9c t9cVar) {
        float f;
        x9c x9cVar = this.g2;
        if (x9cVar != null) {
            float M = bm.M(7.0f);
            float h = x9cVar.h(t9cVar);
            if (t9cVar == t9c.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (bm.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void t8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            y7b.n1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.resourceProvider);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
        }
    }

    public final void t9(pa7 pa7Var, Long l, Runnable runnable) {
        s5b.v(this.currentAccount, false).k0(pa7Var, l.longValue(), runnable, false);
    }

    public final boolean ta(String str, vd2 vd2Var, CharacterStyle characterStyle, int i, int i2) {
        kw1 kw1Var;
        do1 do1Var;
        boolean z;
        kw1 kw1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        TLRPC.TL_forumTopic f;
        if (this.e == null || str == null || this.g4 != 0) {
            return false;
        }
        if (vd2Var != null && (characterStyle != null || i2 != 1)) {
            kw1Var = this;
            do1Var = new do1(kw1Var, i, i2, characterStyle, vd2Var);
        } else {
            kw1Var = this;
            do1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (we2.K(kw1Var.e, false) != null) {
                try {
                    if (Pd == null) {
                        Pd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        Qd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = Pd.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (we2.O(matcher.group(2), kw1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g = jp8.g(parse);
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
                                if (we2.c0(kw1Var.e) && i3 != kw1Var.c()) {
                                    return false;
                                }
                                kw1Var.L7 = true;
                                if (kw1Var.g4 == 2) {
                                    kw1Var.p9.p(parseInt);
                                    kw1Var.finishFragment();
                                    return true;
                                }
                                int U = LaunchActivity.U(parse);
                                kw1Var.R7 = U;
                                if (U >= 0) {
                                    kw1Var.S7 = parseInt;
                                }
                                kw1Var.tb(parseInt, i, true, 0, false, 0, num, g, do1Var);
                                return true;
                            }
                            kw1Var2 = kw1Var;
                        } catch (Exception e) {
                            e = e;
                            mf4.g(e, true);
                            return z;
                        }
                    } else {
                        kw1Var2 = kw1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = Qd.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (we2.O(matcher2.group(2), kw1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        kw1Var2.z8 = queryParameter2;
                                        kw1Var2.a5(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (we2.O(lowerCase, kw1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (kw1Var2.g4 == 2) {
                            kw1Var2.p9.p(intValue3);
                            kw1Var2.finishFragment();
                            return true;
                        }
                        kw1Var2.tb(intValue3, i, true, 0, false, 0, null, null, do1Var);
                        return true;
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
            } else {
                kw1 kw1Var3 = kw1Var;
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
                    if (parseLong != kw1Var3.e.id || parseInt2 == 0) {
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
                    byte[] g2 = jp8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (we2.c0(kw1Var3.e) && (f = kw1Var3.getMessagesController().j4.f(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = kw1Var3.r4;
                        if (tL_forumTopic == null || tL_forumTopic.id != f.id) {
                            return false;
                        }
                        return true;
                    }
                    kw1Var3.L7 = true;
                    if (kw1Var3.g4 == 2) {
                        kw1Var3.p9.p(parseInt2);
                        kw1Var3.finishFragment();
                        return true;
                    }
                    kw1Var3.tb(parseInt2, i, true, 0, false, 0, num2, g2, do1Var);
                    return true;
                } catch (Exception e4) {
                    mf4.g(e4, true);
                    return false;
                }
            }
        } else {
            Uri parse4 = Uri.parse(str.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org"));
            int intValue9 = Utilities.z(parse4.getQueryParameter("post")).intValue();
            long longValue = Utilities.A(parse4.getQueryParameter("channel")).longValue();
            int intValue10 = Utilities.z(parse4.getQueryParameter("thread")).intValue();
            long j = kw1Var.e.id;
            if (longValue != j || intValue9 == 0) {
                return false;
            }
            if (intValue10 != 0) {
                pa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            kw1 kw1Var4 = kw1Var;
            kw1Var4.L7 = true;
            if (kw1Var4.g4 == 2) {
                kw1Var4.p9.p(intValue9);
                kw1Var4.finishFragment();
                return true;
            }
            kw1Var4.tb(intValue9, i, true, 0, false, 0, null, null, do1Var);
            return true;
        }
    }

    public final void tb(int r28, int r29, boolean r30, int r31, boolean r32, int r33, java.lang.Integer r34, byte[] r35, java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.tb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void tc(boolean z) {
        if (this.R != null) {
            if (!bm.R1() && !this.v4 && this.f == null) {
                Boolean bool = this.cc;
                if (bool == null) {
                    bool = Boolean.valueOf(be6.e(360928));
                    this.cc = bool;
                }
                if (bool.booleanValue()) {
                    this.bc = z;
                    return;
                }
            }
            int i = 0;
            if (this.g6 && bna.c()) {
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
                this.R.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new lr1(this, (byte) 3)).start();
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
            qk5.a(this.currentAccount).b(this.d4).a();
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
    public final boolean u(bm3 bm3Var) {
        return false;
    }

    public final void u5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Fc > 1000) {
            z = true;
        }
        sn1 sn1Var = this.Gc;
        bm.r(sn1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        bm.g3(sn1Var, j);
    }

    public final void u6(java.lang.Object... r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.u6(java.lang.Object[]):void");
    }

    public final ka7 u7(pa7 pa7Var) {
        if (pa7Var.d1() != 0) {
            ka7 ka7Var = (ka7) this.P6.f(pa7Var.d1());
            if (ka7Var == null || (ka7Var.d.size() > 1 && ka7Var.d(pa7Var) != null)) {
                return ka7Var;
            }
            return null;
        }
        return null;
    }

    public final void u8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, TL_iv.RichMessage richMessage, boolean z, rp1 rp1Var) {
        String str4;
        ubc ubcVar;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            so1 so1Var = new so1(this, (byte) 17);
            String[] strArr = dcc.N1;
            if (parentActivity == null) {
                ubcVar = null;
            } else {
                ubc ubcVar2 = new ubc(parentActivity, str, str4, inputPeer, i2, richMessage, so1Var);
                ubcVar2.J0(z);
                ubcVar2.I1 = this;
                ubcVar2.J1 = rp1Var;
                if (getParentActivity() != null) {
                    showDialog(ubcVar2);
                }
                ubcVar = ubcVar2;
            }
            ubcVar.n0 = false;
            M5(false);
            SharedPreferences sharedPreferences = xi7.s1(this.currentAccount).Z3;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = xi7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                Bd(true);
            }
        }
    }

    public final void u9(TLRPC.TL_error tL_error, TLRPC.TL_messages_editMessage tL_messages_editMessage) {
        dk.c0(this.currentAccount, tL_error, this, tL_messages_editMessage, new Object[0]);
    }

    public final void ua(pa7 pa7Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = pa7Var.k.peer_id;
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
        bundle.putInt("message_id", pa7Var.M1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new kw1(bundle));
        }
    }

    public final void ub(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.ub(java.lang.CharSequence, boolean):void");
    }

    public final void uc() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = kh6.M0(2131752631, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131752632, null);
        alertDialog$Builder.j(kh6.M0(2131745987, null), new sm1(this, (byte) 4));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        showDialog(deVar);
    }

    public final void ud() {
        ys1 ys1Var;
        if (this.T != null) {
            this.H0.setBackground(null);
            this.H0.setOnClickListener(null);
            boolean z = true;
            if (this.g4 == 3 && e7() == 2666000) {
                this.H0.setText(kh6.M0(2131753867, null));
                this.T.setVisibility(0);
                this.X1.setVisibility(8);
                this.X1.setTag(null);
                cd();
                nnb nnbVar = this.s1;
                if (nnbVar != null) {
                    nnbVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !we2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!we2.p(chat2) && !we2.u(chat2) && !we2.s(chat2) && !we2.v(chat2) && !we2.l(chat2) && !we2.o(chat2) && !we2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!we2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (we2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231132).mutate();
                                    int i = nwb.Di;
                                    mutate.setTint(getThemedColor(i));
                                    this.Q0 = mutate;
                                    this.N0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, bm.M(14.0f), bm.M(14.0f));
                                    zo2 zo2Var = new zo2(null, mutate, bm.M(-6.0f), bm.M(-6.0f));
                                    int M = bm.M(14.0f);
                                    int M2 = bm.M(14.0f);
                                    zo2Var.e = M;
                                    zo2Var.f = M2;
                                    int M3 = bm.M(14.0f);
                                    int M4 = bm.M(14.0f);
                                    zo2Var.h = M3;
                                    zo2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(kh6.M0(2131753567, null)));
                                    spannableStringBuilder.setSpan(new rr4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(zo2Var, 1), 0, 1, 33);
                                    TextView textView = this.H0;
                                    int i2 = nwb.i6;
                                    lxb.R(textView, nwb.g0(0, nwb.x0(null, i2, false)), null, lxb.M(i2), null);
                                    this.H0.setText(spannableStringBuilder);
                                    this.H0.setOnClickListener(new ym1(this, (byte) 1));
                                } else {
                                    this.H0.setText(kh6.M0(2131749289, null));
                                }
                            } else {
                                boolean E1 = bm.E1(chat4.banned_rights);
                                TextView textView2 = this.H0;
                                if (E1) {
                                    textView2.setText(kh6.M0(2131745261, null));
                                } else {
                                    textView2.setText(kh6.a0("SendMessageRestricted", null, 2131745262, kh6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.T.setVisibility(0);
                            this.X1.setVisibility(8);
                            this.X1.setTag(null);
                            cd();
                            nnb nnbVar2 = this.s1;
                            if (nnbVar2 != null) {
                                nnbVar2.f();
                            }
                        }
                    }
                }
                U5(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.n1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.H0.setText(kh6.M0(2131751087, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        op9.r("AwaitingEncryption", null, 2131753742, new Object[]{k10.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.H0);
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.H0.setText(kh6.M0(2131751086, null));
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
                    if (this.s1 != null && (ys1Var = this.a0) != null && ys1Var.K0()) {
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
                    bm.w1(getParentActivity().getCurrentFocus());
                }
            }
        }
    }

    public final void v5() {
        int t7 = (int) (t7(t9c.c) + this.U.getInputBubbleHeight() + this.w.d() + bm.M(9.0f) + bm.M(7.0f));
        this.Z.setFadeZoneBottom(t7);
        int b = r2f.b(bm.M(36.0f) + (this.m1.getMeasuredHeight() - t7), 0, this.m1.getMeasuredHeight());
        int measuredWidth = this.m1.getMeasuredWidth();
        Rect rect = Ud;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.Za, this.A0.getMeasuredWidth(), bm.M(36.0f) + ((this.A0.getMeasuredHeight() - this.ab) - t7));
    }

    public final void v6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        kw1 kw1Var;
        int i2;
        kw1 kw1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && kw1Var2.r5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    pfa pfaVar = (pfa) arrayList3.get(i3);
                    if (pfaVar.m == null && pfaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((pfa) arrayList3.get(0)).d)) {
                    ofa b = ofa.b(((pfa) arrayList3.get(0)).d, kw1Var2.l6, kw1Var2.F5, kw1Var2.m4, null, false, ((pfa) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = kw1Var2.X6();
                    qfa.B(kw1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                pfa pfaVar2 = (pfa) arrayList3.get(i4);
                if (pfaVar2.m != null && pfaVar2.k == null) {
                    k5 accountInstance = kw1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = pfaVar2.m;
                    HashMap hashMap = pfaVar2.n;
                    int i5 = i4;
                    qfa.R(i, kw1Var2.l6, 0L, kw1Var2.j7(), accountInstance, kw1Var2.D5, kw1Var2.F5, kw1Var2.m4, kw1Var2.X6(), hashMap, botInlineResult, null, kw1Var2, z);
                    arrayList2 = arrayList;
                    kw1Var = kw1Var2;
                    arrayList2.remove(i5);
                    i2 = i5 - 1;
                } else {
                    arrayList2 = arrayList3;
                    kw1Var = kw1Var2;
                    i2 = i4;
                }
                i4 = i2 + 1;
                kw1Var2 = kw1Var;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList4 = arrayList3;
            kw1 kw1Var3 = kw1Var2;
            if (!arrayList4.isEmpty()) {
                kw1Var3.F6(((pfa) arrayList4.get(0)).d, ((pfa) arrayList4.get(0)).i);
                qfa.W(kw1Var3.getAccountInstance(), arrayList4, kw1Var3.l6, kw1Var3.F5, kw1Var3.m4, null, kw1Var3.D5, false, true, kw1Var3.H5, null, z, i, 0, ((pfa) arrayList4.get(0)).t, null, kw1Var3.X6(), 0L, false, 0L, kw1Var3.j7(), kw1Var3.y5, null, false);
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

    public final float v7(vd2 vd2Var, float f) {
        int[] iArr = this.ec;
        vd2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void v8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, rp1 rp1Var) {
        String str4;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            dcc.L0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, str, str4, charSequence, z, rp1Var, new so1(this, (byte) 16)).n0 = false;
            M5(false);
            SharedPreferences sharedPreferences = xi7.s1(this.currentAccount).Z3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = xi7.s1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Bd(true);
            }
        }
    }

    public final void v9(TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages) {
        long j;
        dv7 f = dv7.f(this.currentAccount);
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
        f.k(dv7.v, arrayList, valueOf, bool, bool);
    }

    public final void va(pa7 pa7Var) {
        if (bkc.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = pa7Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                k(messageFwdHeader.saved_from_msg_id, pa7Var.f1(), true, 0, true, 0);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = pa7Var.k.fwd_from.saved_from_peer;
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
        bundle.putInt("message_id", pa7Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new kw1(bundle));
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
                String M0 = kh6.M0(2131745430, null);
                SpannableString spannableString = new SpannableString(bh4.y(M0, " ", str));
                spannableString.setSpan(new rr4(nwb.B8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.k0.setSearchFieldCaption(spannableString);
                this.X1.getAdapter().U(null, 0, null, false, true);
                this.k0.setSearchFieldHint(null);
                this.k0.o();
                dy6 mediaDataController = getMediaDataController();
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
        String M0 = kh6.M0(2131743399, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(kh6.a0(null, null, 2131743400, str));
        alertDialog$Builder.j(kh6.M0(2131751293, null), new sm1(this, (byte) 14));
        alertDialog$Builder.g(kh6.M0(2131752563, null), new sm1(this, (byte) 15));
        deVar.setOnDismissListener(new vm1(this, (byte) 7));
        this.Ec = alertDialog$Builder.o();
    }

    public final void vd() {
        boolean z;
        int i;
        int i2;
        ha7 ha7Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.o6;
        if (i3 == 0) {
            ArrayList<pa7> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    pa7 pa7Var = (pa7) sparseArrayArr[i4].valueAt(i5);
                    if (pa7Var.A2()) {
                        ka7 u7 = u7(pa7Var);
                        if (u7 != null) {
                            ha7Var = u7.d(pa7Var);
                        } else {
                            ha7Var = null;
                        }
                        if (ha7Var != null) {
                            if (!ha7Var.h) {
                            }
                        }
                    }
                    arrayList.add(pa7Var);
                }
            }
            qt1 qt1Var = this.Vb;
            if (qt1Var != null) {
                qt1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.Vb.getSelectedReactions().isEmpty();
                z = !isEmpty;
                qt1 qt1Var2 = this.Vb;
                if (isEmpty) {
                    i2 = 2131745536;
                } else {
                    i2 = 2131745535;
                }
                qt1Var2.setHint(kh6.M0(i2, null));
                bm.g3(new xz(this, (byte) 4), 120L);
            } else {
                z = !nc9.f(arrayList).isEmpty();
            }
            t7 j = this.actionBar.u(null).j(28);
            if (j != null) {
                if (z) {
                    i = 2131231906;
                } else {
                    i = 2131231908;
                }
                la9 la9Var = j.y;
                if (la9Var != null && j.E != i) {
                    j.E = i;
                    bm.O3(la9Var, i);
                }
            }
        }
        if (this.xa != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                arrayList2.add((pa7) sparseArray.valueAt(i6));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i7 = 0; i7 < sparseArray2.size(); i7++) {
                arrayList2.add((pa7) sparseArray2.valueAt(i7));
            }
            this.xa.setSelectedMessages(arrayList2);
        }
    }

    public final void w5() {
        int i;
        if (this.p1 != null) {
            float actionModeFactor = (1.0f - this.Ed.e) * (1.0f - this.actionBar.getActionModeFactor());
            float U1 = bm.U1(0.95f, 1.0f, actionModeFactor);
            this.p1.setScaleX(U1);
            this.p1.setScaleY(U1);
            this.p1.setAlpha(actionModeFactor);
            cs1 cs1Var = this.p1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            cs1Var.setVisibility(i);
        }
    }

    public final void w6(View view) {
        x6(view, false);
    }

    public final float w7(vd2 vd2Var, float f) {
        int[] iArr = this.ec;
        vd2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void w8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, rp1 rp1Var) {
        String str3;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            dcc.L0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, strArr[0], str3, charSequence, z, rp1Var, new so1(this, (byte) 19)).n0 = false;
            M5(false);
            SharedPreferences sharedPreferences = xi7.s1(this.currentAccount).Z3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = xi7.s1(this.currentAccount).Z3.edit();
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
                    tL_messages_sendScheduledMessages.id.add(Integer.valueOf(((pa7) this.w5.d.get(i)).f1()));
                }
            } else {
                tL_messages_sendScheduledMessages.id.add(Integer.valueOf(this.v5.f1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_sendScheduledMessages, new km(this, tL_messages_sendScheduledMessages, (byte) 15));
        }
    }

    public final boolean wa(vd2 vd2Var, pa7 pa7Var) {
        vd2 vd2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean l1;
        fn m;
        Bitmap m2;
        if (vd2Var == null) {
            int childCount = this.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof vd2) {
                    vd2Var2 = (vd2) childAt;
                    if (vd2Var2.getMessageObject().T(pa7Var)) {
                        break;
                    }
                }
            }
        }
        vd2Var2 = vd2Var;
        if (pa7.L4(pa7Var.k)) {
            Eb(pa7Var, true);
        }
        if (pa7.L4(pa7Var.k) && !pa7Var.E2(true) && bna.w0 && pa7Var.B() && !gi3.B(pa7.B0(pa7Var.k)) && !pa7Var.z0 && !pa7Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            hf4 fileLoader = getFileLoader();
            TLRPC.Document F0 = pa7Var.F0();
            fileLoader.getClass();
            hf4.K.b(new nx2(fileLoader, F0, pa7Var, (byte) 26));
        }
        PhotoViewer.r0().T1(null, this, this.Da);
        pa7 pa7Var2 = MediaController.z().v0;
        if (vd2Var2 != null && pa7Var2 != null && pa7.L4(pa7Var2.k)) {
            getFileLoader().e0(pa7Var2.F0(), false);
            if (pa7Var2.T(pa7Var) && (m = vd2Var2.getPhotoImage().m()) != null && this.N8 != null && this.K8.getTag() != null && (m2 = m.m()) != null) {
                try {
                    Bitmap bitmap = this.N8.getBitmap(m2.getWidth(), m2.getHeight());
                    new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    mf4.g(th, true);
                }
            }
            MediaController.z().m(true, true, false, pa7Var2.T(pa7Var));
        }
        if (this.g4 == 1 && (pa7.L4(pa7Var.k) || pa7Var.D == 1)) {
            PhotoViewer.r0().k4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.M6.size();
            for (int i2 = 0; i2 < size; i2++) {
                pa7 pa7Var3 = (pa7) this.M6.get(i2);
                if (pa7.L4(pa7Var3.k) || pa7Var3.D == 1) {
                    arrayList.add(0, pa7Var3);
                }
            }
            l1 = PhotoViewer.r0().n1(arrayList, arrayList.indexOf(pa7Var), this.l6, 0L, c(), this.fb);
        } else {
            PhotoViewer r0 = PhotoViewer.r0();
            if (pa7Var.D != 0) {
                j = this.l6;
                j2 = this.d7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            l1 = r0.l1(pa7Var, this, j, j2, j3, this.fb);
            if (!l1 && z) {
                getFileLoader().g(pa7Var.F0());
            }
        }
        G7(false);
        MediaController.z().w0 = null;
        return l1;
    }

    public final void wb(View view, pa7 pa7Var, nc9 nc9Var, View view2, float f, float f2, bd9 bd9Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        bd9 bd9Var2;
        String str;
        TLRPC.Document e;
        pa7 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        rg0 rg0Var;
        v3b v3bVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!W7() && pa7Var != null) {
            if (getMessagesController().x2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (bd9Var != null && bd9Var.a) {
                M5(true);
                if (view == null) {
                    rg0Var = L6(pa7Var.f1(), true);
                } else {
                    rg0Var = view;
                }
                String str2 = "";
                if (z2) {
                    if (rg0Var != null) {
                        try {
                            rg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    TLRPC.Message message2 = pa7Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -l5b.b(pa7Var).a;
                    TLRPC.ChatFull N0 = getMessagesController().N0(j);
                    if (N0 != null && !N0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
                        m41 b0 = m41.b0(this);
                        if (M0 != null) {
                            str2 = M0.title;
                        }
                        b0.Q(2131624224, 36, bm.V2(kh6.a0(null, null, 2131744622, str2))).k(true);
                        return;
                    }
                    q5b q5bVar = s5b.v(this.currentAccount, false).B;
                    if (q5bVar != null) {
                        q5bVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.l6;
                    if (N0 != null && !N0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    p8b p8bVar = new p8b(parentActivity, i3, j2, this, pa7Var, arrayList, z6, false, 0L, this.Da);
                    pa7Var.f1();
                    p8bVar.L1 = this;
                    p8bVar.M1 = rg0Var;
                    p8bVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -l5b.b(pa7Var).a;
                TLRPC.ChatFull N02 = getMessagesController().N0(j3);
                if (N02 != null && !N02.paid_reactions_available) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j3));
                    m41 b02 = m41.b0(this);
                    if (M02 != null) {
                        str2 = M02.title;
                    }
                    b02.Q(2131624224, 36, bm.V2(kh6.a0(null, null, 2131744622, str2))).k(true);
                    return;
                }
                q5b c0 = s5b.v(this.currentAccount, false).c0(pa7Var, this, 1L, true, true, null);
                if (c0 != null && (rg0Var instanceof rg0)) {
                    if (this.ud == null) {
                        this.ud = new v3b(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        v3bVar = null;
                    } else {
                        ViewParent parent = this.ud.getParent();
                        v3b v3bVar2 = this.ud;
                        if (parent != layoutContainer) {
                            bm.E2(v3bVar2);
                            layoutContainer.addView(this.ud, k1f.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(v3bVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.ud.bringToFront();
                        }
                        v3bVar = this.ud;
                    }
                    v3bVar.setMessageCell((rg0) rg0Var);
                    c0.o = v3bVar;
                    v3bVar.J = false;
                    v3bVar.b(1.0f, null);
                    rg0Var.getLocationInWindow(new int[2]);
                    v3bVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (rg0Var instanceof vd2) {
                        i = ((vd2) rg0Var).V;
                    } else {
                        i = 0;
                    }
                    v3bVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = pa7Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new ys8((e) this, 24, true).show();
            } else {
                if (pa7Var.x2() && bd9Var != null) {
                    for (int i4 = 0; i4 < pa7Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = pa7Var.k.reactions.results.get(i4);
                        if (bd9Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !we2.V(chat) && !we2.w(26, this.e)) {
                    lu2.u(null, 2131745255, m41.b0(this), 2131624007, 36);
                    return;
                }
                xc9.b(false);
                int size = pa7Var.y0().size();
                boolean I5 = pa7Var.I5(bd9Var, z2);
                int f1 = pa7Var.f1();
                long d1 = pa7Var.d1();
                wn6 wn6Var = this.P6;
                if (wn6Var.f(d1) != null && (b = ((ka7) wn6Var.f(pa7Var.d1())).b(9)) != null) {
                    f1 = b.f1();
                }
                int i5 = f1;
                if (I5) {
                    rg0 L6 = L6(i5, true);
                    if (!bna.r1 && L6 != null && bd9Var != null && !getUserConfig().p() && size == 1) {
                        bna.B(true);
                        long j4 = bd9Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(i7).r.get(bd9Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = qm.e(i7, j4);
                        }
                        if (e != null) {
                            e41 q = m41.b0(this).q(e, kh6.M0(2131752176, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (nc9Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        xc9.d(this, nc9Var, L6, view2, f, f2, bd9Var, i8, i2);
                    }
                }
                if (I5 && bd9Var != null && (str = bd9Var.f) != null) {
                    bm.j2(kh6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(pa7Var.y0());
                qfa sendMessagesHelper = getSendMessagesHelper();
                if (I5) {
                    bd9Var2 = bd9Var;
                } else {
                    bd9Var2 = null;
                }
                kr1 kr1Var = new kr1(this, z4, z, i5, I5, nc9Var, f, f2, bd9Var, pa7Var);
                this.gd = kr1Var;
                sendMessagesHelper.r0(pa7Var, arrayList2, bd9Var2, z2, z3, this, kr1Var);
                if (z || z4) {
                    ad(pa7Var, true);
                    this.gd.run();
                }
                if (!z4) {
                    bm.g3(this.gd, 50L);
                }
            }
        }
    }

    public final void wc(View view, CharSequence charSequence, boolean z) {
        yl5 yl5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((yl5Var = this.B2) != null && yl5Var.W)) {
                this.B2.u(bm.V2(kh6.a0("SlowModeHint", null, 2131744975, charSequence)));
                if (z) {
                    this.B2.y(view, true);
                }
            }
        }
    }

    public final void wd() {
        f12 f12Var;
        r6 r6Var;
        ys1 ys1Var = this.a0;
        if (ys1Var != null) {
            if (this.g4 != 1 && !this.v4 && !f8()) {
                f12Var = null;
            } else {
                f12Var = this.y1;
            }
            ys1Var.setSideButtonsForAttach(f12Var);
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
                            ys2 ys2Var = this.f0;
                            if (ys2Var != null) {
                                ys2Var.b(true);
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
                            ys2 ys2Var2 = this.f0;
                            if (ys2Var2 != null) {
                                ys2Var2.b(false);
                            }
                        }
                        cs1 cs1Var = this.p1;
                        if (cs1Var != null) {
                            cs1Var.l0 = false;
                        }
                    }
                }
            }
        }
    }

    public final yl5 x4(float f, int i, int i2, boolean z) {
        long j;
        yl5 yl5Var = new yl5(getParentActivity(), i);
        yl5Var.q(true);
        yl5Var.h = bm.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        yl5Var.d = j;
        yl5Var.U = true;
        yl5Var.e = true;
        yl5Var.j(z);
        yl5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        yl5Var.v0 = bm.M(4.0f);
        yl5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        yl5Var.l(this.L);
        FrameLayout.LayoutParams e = k1f.e(-1, 150, 55);
        yu1 yu1Var = this.m1;
        if (i2 >= 0) {
            yu1Var.addView(yl5Var, i2, e);
            return yl5Var;
        }
        yu1Var.addView(yl5Var, e);
        return yl5Var;
    }

    public final void x5() {
        boolean z;
        ts1 ts1Var;
        if (this.Ca != null) {
            return;
        }
        int i = 0;
        if (this.Dd.e >= 1.0f && ((ts1Var = this.F1) == null || ts1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        eva evaVar = this.m1.M;
        if (!z) {
            i = 4;
        }
        evaVar.setVisibility(i);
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
            qk5 a = qk5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.K3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            pk5 b = a.b(this.d4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                dv7.f(a.a).k(dv7.K0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((pa7) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        dy6 mediaDataController = getMediaDataController();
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
                if (we2.j(chat) && !this.e.monoforum) {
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
                String M0 = kh6.M0(2131743430, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131743431, null);
                alertDialog$Builder.j(kh6.M0(2131743432, null), new sm1(this, (byte) 23));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                showDialog(deVar);
            } else if (!this.V4.isEmpty()) {
                xi7.s1(this.currentAccount).Z3.edit().putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
                id(0, true);
            }
        }
    }

    public final void x9(ka7 ka7Var, pa7 pa7Var, int i, int i2) {
        if (ka7Var != null) {
            ArrayList arrayList = ka7Var.d;
            if (!arrayList.isEmpty()) {
                qfa.B(this.currentAccount).t((pa7) arrayList.get(0), this, i, i2);
                return;
            }
        }
        qfa.B(this.currentAccount).t(pa7Var, this, i, i2);
    }

    public final void xa(boolean z) {
        jq5 jq5Var;
        int i;
        if (getParentActivity() != null && (jq5Var = this.parentLayout) != null && jq5Var.getLastFragment() == this && !this.V4.isEmpty()) {
            Bundle bundle = new Bundle();
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                bundle.putLong("chat_id", chat.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            kw1 kw1Var = new kw1(bundle);
            kw1Var.V4 = new ArrayList(this.V4);
            kw1Var.X4 = new HashMap(this.X4);
            int size = this.V4.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.V4.get(i2);
                pa7 pa7Var = (pa7) this.X4.get(num);
                pa7 pa7Var2 = (pa7) this.G6[0].get(num.intValue());
                if (pa7Var == null) {
                    pa7Var = pa7Var2;
                } else if (pa7Var2 != null) {
                    pa7Var.z0 = pa7Var2.z0;
                    pa7Var.y0 = pa7Var2.y0;
                }
                if (pa7Var != null) {
                    kw1Var.X4.put(num, pa7Var);
                    kw1Var.jd();
                }
            }
            kw1Var.d5 = this.d5;
            if (this.x4) {
                i = this.V4.size();
            } else {
                i = this.e5;
            }
            kw1Var.e5 = i;
            kw1Var.g5 = this.g5;
            kw1Var.t8 = this.t8;
            kw1Var.s8 = this.s8;
            kw1Var.p9 = new au1(this, kw1Var);
            if (z) {
                presentFragmentAsPreview(kw1Var);
                p5();
                return;
            }
            presentFragment(kw1Var, false);
        }
    }

    public final void xb() {
        j37[] j37VarArr;
        nw1 nw1Var;
        mw1 mw1Var;
        eva evaVar;
        vw1[] vw1VarArr;
        iw1 iw1Var = this.Da;
        if (iw1Var != null) {
            iw1Var.t();
        }
        wr1 wr1Var = this.y;
        if (wr1Var != null) {
            wr1Var.d();
        }
        wr1 wr1Var2 = this.x;
        if (wr1Var2 != null) {
            wr1Var2.d();
        }
        wr1 wr1Var3 = this.E;
        if (wr1Var3 != null) {
            wr1Var3.d();
        }
        ys1 ys1Var = this.a0;
        if (ys1Var != null) {
            ys1Var.updateColors();
        }
        o51 o51Var = this.Y1;
        if (o51Var != null) {
            o51Var.O();
        }
        hs1 hs1Var = this.A0;
        if (hs1Var != null) {
            int childCount = hs1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof vd2) {
                    ((vd2) childAt).A0(0);
                } else if (childAt instanceof pm1) {
                    ((pm1) childAt).setInvalidateColors(true);
                }
            }
        }
        o8 o8Var = this.i9;
        if (o8Var != null && o8Var.getContentView() != null) {
            View contentView = this.i9.getContentView();
            int themedColor = getThemedColor(nwb.G8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        im8 im8Var = this.O2;
        if (im8Var != null) {
            im8Var.d();
        }
        zs1 zs1Var = this.b0;
        if (zs1Var != null && zs1Var.getEditView() != null) {
            for (vw1 vw1Var : this.b0.getEditView().a) {
                if (vw1Var != null) {
                    vw1Var.d();
                }
            }
        }
        t7 t7Var = this.j0;
        if (t7Var != null) {
            t7Var.V();
        }
        ss1 ss1Var = this.m2;
        if (ss1Var != null) {
            ss1Var.updateColors();
        }
        cs1 cs1Var = this.p1;
        if (cs1Var != null) {
            cs1Var.updateColors();
        }
        yu1 yu1Var = this.m1;
        if (yu1Var != null && (evaVar = yu1Var.M) != null) {
            evaVar.invalidate();
        }
        g12 g12Var = this.b1;
        if (g12Var != null) {
            qm0 qm0Var = g12Var.s;
            if (qm0Var != null) {
                qm0Var.updateColors();
            }
            nwb.x0(null, nwb.d6, false);
            g12Var.invalidate();
        }
        nnb nnbVar = this.s1;
        if (nnbVar != null) {
            nnbVar.updateColors();
        }
        cs1 cs1Var2 = this.p1;
        if (cs1Var2 != null && cs1Var2.getTimeItem() != null) {
            this.p1.getTimeItem().invalidate();
        }
        yb2 yb2Var = this.U;
        if (yb2Var != null) {
            yb2Var.updateColors();
        }
        f12 f12Var = this.y1;
        if (f12Var != null) {
            for (j37 j37Var : f12Var.e) {
                if (j37Var != null && (mw1Var = (nw1Var = (nw1) j37Var.b).b) != null) {
                    mw1Var.updateColors();
                    nw1Var.invalidate();
                }
            }
        }
        ct1 ct1Var = this.d1;
        if (ct1Var != null) {
            ct1Var.updateColors();
        }
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((qm0) it.next()).updateColors();
        }
        this.m1.invalidate();
        Iterator it2 = this.F.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void xc(bd7 bd7Var) {
        if (this.H5 == null) {
            return;
        }
        new ad7(getParentActivity(), this.currentAccount, this.l6, bd7Var, this, getResourceProvider(), 0, new tm1(this, (byte) 8)).show();
    }

    public final void xd(boolean z, boolean z2) {
        boolean z3;
        pa7 pa7Var;
        rxc rxcVar;
        if (this.fragmentView != null && !this.I5) {
            int childCount = this.A0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof pm1) {
                        pm1 pm1Var = (pm1) childAt;
                        pa7 messageObject = pm1Var.getMessageObject();
                        if (this.e8 != Integer.MAX_VALUE && messageObject != null && messageObject.f1() == this.e8 && pm1Var.S()) {
                            txc txcVar = pm1Var.I0;
                            if (!txcVar.h0 && (txcVar.e0 == 0 || (rxcVar = txcVar.d0) == null || rxcVar.c())) {
                                txcVar.e();
                                rxc rxcVar2 = txcVar.d0;
                                rxcVar2.v = 600L;
                                rxcVar2.b = -1L;
                                rxcVar2.c = -1L;
                                txcVar.e0 = SystemClock.elapsedRealtime();
                                txcVar.f0 = false;
                                txcVar.a.invalidate();
                            }
                        }
                    }
                    if (childAt instanceof vd2) {
                        vd2 vd2Var = (vd2) childAt;
                        pa7 messageObject2 = vd2Var.getMessageObject();
                        if (this.K8 != null && ((messageObject2.h4() || pa7.L4(messageObject2.k)) && !messageObject2.T4() && MediaController.z().H(messageObject2))) {
                            ImageReceiver photoImage = vd2Var.getPhotoImage();
                            this.K8.setTranslationX(vd2Var.getX() + photoImage.L0);
                            this.K8.setTranslationY((this.A0.getY() + ((vd2Var.getY() + vd2Var.getPaddingTop()) + photoImage.M0)) - this.K8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.K8.getLayoutParams();
                            boolean h4 = messageObject2.h4();
                            bt1 bt1Var = this.K8;
                            if (h4) {
                                bt1Var.setTag(2131296593, null);
                                if (layoutParams.width != bm.e3(e8(), T7()) || layoutParams.height != bm.e3(e8(), T7())) {
                                    int e3 = bm.e3(e8(), T7());
                                    layoutParams.height = e3;
                                    layoutParams.width = e3;
                                    this.M8.setResizeMode(0);
                                    this.K8.setLayoutParams(layoutParams);
                                }
                                float e32 = (bm.e3(e8(), T7()) + (bm.x << 1)) / bm.e3(e8(), T7());
                                float e33 = vd2Var.getPhotoImage().N0 / bm.e3(e8(), T7());
                                if (this.K8.getScaleX() != e33) {
                                    this.K8.invalidate();
                                    this.fragmentView.invalidate();
                                }
                                this.K8.setPivotX(0.0f);
                                this.K8.setPivotY(0.0f);
                                this.K8.setScaleX(e33);
                                this.K8.setScaleY(e33);
                                this.N8.setScaleX(e32);
                                this.N8.setScaleY(e32);
                            } else {
                                bt1Var.setTag(2131296593, photoImage);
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
            if (z && this.K8 != null && (pa7Var = MediaController.z().v0) != null && pa7Var.T == 0) {
                if (!z3) {
                    if (this.B3 && pa7.L4(pa7Var.k)) {
                        MediaController.z().m(true, true, false, false);
                        return;
                    }
                    this.K8.setTranslationY((-bm.e3(e8(), T7())) - 100);
                    this.fragmentView.invalidate();
                    if (pa7Var.h4() || pa7.L4(pa7Var.k)) {
                        if (!this.B3 && MediaController.z().I0 == null) {
                            if (z2) {
                                k(pa7Var.f1(), 0, false, 0, true, 0);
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
                if (!pa7Var.h4() && !this.O8) {
                    this.A0.invalidate();
                }
            }
        }
    }

    public final void y4(pa7 pa7Var, Integer num) {
        pa7 pa7Var2 = pa7Var.C;
        if (pa7Var2 != null) {
            int f1 = pa7Var2.f1();
            SparseArray sparseArray = this.I6;
            ArrayList arrayList = (ArrayList) sparseArray.get(f1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(f1, arrayList);
            }
            int f12 = pa7Var.f1();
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
        cz1 cz1Var;
        float inputBubbleHeight = this.U.getInputBubbleHeight() + bm.M(15.0f) + t7(t9c.c) + this.w.d();
        ys1 ys1Var = this.a0;
        if (ys1Var != null && (cz1Var = ys1Var.n0) != null) {
            cz1Var.setTranslationY(-inputBubbleHeight);
        }
        qs1 qs1Var = this.X1;
        if (qs1Var != null) {
            if (qs1Var.g()) {
                f = bm.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            qs1Var.setTranslationY(f);
        }
    }

    public final void y6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        f12 f12Var;
        vd2 vd2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.b9;
        if (view instanceof vd2) {
            vd2 vd2Var2 = (vd2) view;
            vd2Var2.setInvalidatesParent(z3);
            if (z3) {
                ib(vd2Var2);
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
                j2a.d(new cn1(this, (byte) 1));
            }
        } else {
            float f3 = this.Z8;
            this.d9 = f3 / max;
            this.a9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new co1(this, max, (byte) 0));
        if ((!z3 || z2) && (f12Var = this.y1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(f12Var, property, f2));
        }
        this.h9.playTogether(arrayList);
        this.h9.setInterpolator(t63.h);
        this.h9.setDuration(320L);
        View view2 = this.b9;
        if (view2 instanceof vd2) {
            vd2Var = (vd2) view2;
        } else {
            vd2Var = null;
        }
        this.h9.addListener(new nx(this, z3, vd2Var, (byte) 1));
        if (this.b9 != null && this.c9 <= 0.0f) {
            Ob(null);
        }
        this.h9.start();
    }

    public final void y7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.y7():void");
    }

    public final void y8() {
        if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 5) {
            if (!this.Zc) {
                this.Zc = true;
                xi7 messagesController = getMessagesController();
                long j = this.l6;
                cn1 cn1Var = new cn1(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_messages_reportNotSpam tL_messages_reportNotSpam = new TLRPC.TL_messages_reportNotSpam();
                TLRPC.InputPeer j1 = messagesController.j1(j);
                tL_messages_reportNotSpam.peer = j1;
                if (j1 instanceof TLRPC.TL_inputPeerEmpty) {
                    cn1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tL_messages_reportNotSpam, new pe7(messagesController, j, cn1Var, (byte) 9));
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
            SharedPreferences.Editor edit = xi7.s1(this.currentAccount).Z3.edit();
            edit.putBoolean("dialog_bar_archived" + this.l6, false);
            edit.putBoolean("dialog_bar_block" + this.l6, false);
            edit.putBoolean("dialog_bar_report" + this.l6, false);
            edit.commit();
            Bd(false);
            cx7 notificationsController = getNotificationsController();
            long j2 = this.l6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = cx7.p(j2, c, false);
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
                wn6 wn6Var = new wn6();
                while (true) {
                    int size = this.s8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.s8;
                    if (i < size) {
                        wn6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        az5 az5Var = new az5(getParentActivity(), this.currentAccount, wn6Var, this.s8.id, this, this.Da);
                        az5Var.b2 = new sm1(this, (byte) 19);
                        az5Var.show();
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
            iw2 iw2Var = new iw2(bundle);
            iw2Var.P = new sm1(this, (byte) 20);
            presentFragment(iw2Var);
        }
    }

    public final void y9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, p pVar) {
        try {
            wn6 wn6Var = new wn6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new pa7(this.currentAccount, tL_message, false, false));
            wn6Var.k(gi3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().O1().k.c(wn6Var, new hk1(wn6Var, pVar, (byte) 17), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void ya(long j) {
        int i;
        boolean z;
        j1a j1aVar;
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
                k1a F1 = getMessagesController().F1();
                long c = c();
                ArrayList arrayList = F1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        j1aVar = (j1a) arrayList.get(i2);
                        if (j1aVar.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        j1aVar = null;
                        break;
                    }
                }
                if (j1aVar != null && !j1aVar.i) {
                    F1.f(c, null);
                }
            }
            N6();
            yd(true);
            cs1 cs1Var = this.p1;
            if (cs1Var != null) {
                cs1Var.n(true);
                this.p1.b();
            }
            z8c z8cVar = this.n0;
            if (z8cVar != null) {
                z8cVar.setCurrentTopic(j);
                z8c z8cVar2 = this.n0;
                if (this.j0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                z8cVar2.setMenuAvailable(z);
            }
            Bd(true);
            Qc(true);
            E7(true);
            D7(true);
            ys1 ys1Var = this.a0;
            if (ys1Var != null) {
                ys1Var.M0(false);
                this.a0.w2(true);
            }
            H4(true, true);
            bw1 bw1Var = this.sd;
            if (bw1Var != null && this.actionBar.o0) {
                bw1Var.k(null);
            }
        }
    }

    public final void yb(TLRPC.Document document) {
        String V;
        if (document == null || (V = pa7.V(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = V.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        ofa b = ofa.b(V, this.l6, this.F5, this.m4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = X6();
        qfa.B(this.currentAccount).q0(b);
        E4();
    }

    public final void yc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.Vb == null) {
            qt1 qt1Var = new qt1(this, this, getParentActivity(), this.currentAccount, this.Da);
            this.Vb = qt1Var;
            qt1Var.setPadding(bm.M(4.0f), bm.M(24.0f), bm.M(4.0f), bm.M(0.0f));
            this.Vb.setDelegate(new rt1(this));
            this.Vb.setTop(true);
            int i2 = 0;
            this.Vb.setClipChildren(false);
            this.Vb.setClipToPadding(false);
            this.Vb.setVisibility(0);
            qt1 qt1Var2 = this.Vb;
            if (qt1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745536;
            } else {
                i = 2131745535;
            }
            qt1Var2.setHint(kh6.M0(i, null));
            this.m1.addView(this.Vb, k1f.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.Vb.m(null, null, true);
            this.Vb.setTranslationY(-bm.M(12.0f));
            this.Vb.setScaleY(0.4f);
            this.Vb.setScaleX(0.4f);
            this.Vb.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(t63.h).start();
            vd();
            qt1 qt1Var3 = this.Vb;
            float f = this.V9;
            kt1 kt1Var = this.D1;
            if (kt1Var != null) {
                i2 = kt1Var.getCurrentHeight();
            }
            qt1Var3.setTranslationY(f + i2);
        }
    }

    public final void yd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.yd(boolean):void");
    }

    @Override
    public final boolean z() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final void z4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.z4():void");
    }

    public final void z5() {
        float d;
        boolean z;
        if (this.A0 != null) {
            if (this.ob && this.Ca == null) {
                d = bm.n;
            } else {
                d = this.w.d() + t7(t9c.c) + bm.M(16.0f) + this.ab + this.xd;
            }
            int i = (int) this.R9;
            x9c x9cVar = this.g2;
            if (x9cVar != null) {
                x9cVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            a55 a55Var = this.z0;
            if (!this.A0.W1 && this.Db == 0) {
                z = true;
            } else {
                z = false;
            }
            hs1 hs1Var = (hs1) a55Var.b;
            int i2 = (int) d;
            int paddingTop = hs1Var.getPaddingTop();
            int paddingBottom = hs1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = hs1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = hs1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        bm.K(hs1Var, new be(a55Var, i3, (byte) 27));
                    }
                }
                hs1Var.setPadding(hs1Var.getPaddingLeft(), i, hs1Var.getPaddingRight(), i2);
            }
            c12 c12Var = this.c4;
            if (c12Var != null) {
                RectF rectF = c12Var.b;
                rectF.set(t7(t9c.b), i - this.I, 0.0f, d - this.ab);
                c12Var.c.set(rectF.left, rectF.top, c12Var.getMeasuredWidth() - rectF.right, c12Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void z6(Runnable runnable) {
        dv7.f(this.currentAccount).d(runnable);
    }

    public final boolean z7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.o6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    pa7 pa7Var = (pa7) sparseArrayArr[i].valueAt(i2);
                    if (pa7Var != null && (message = pa7Var.k) != null && message.noforwards) {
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
        kw1 kw1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic f;
        if (num.intValue() != c()) {
            this.rd = false;
            jn1 jn1Var = this.Lc;
            if (jn1Var != null) {
                bm.r(jn1Var);
                this.Lc.run();
                this.Lc = null;
            }
            tw1 tw1Var = this.Oc;
            if (tw1Var != null && num.intValue() == 0) {
                tw1Var.b(0, 0L);
            }
            x9c x9cVar = this.g2;
            long intValue = num.intValue();
            ArrayList l = xi7.s1(x9cVar.e).j4.l(-x9cVar.f);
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
                    arrayList.add(new pa7(getCurrentAccount(), message, false, false));
                    kw1Var = this;
                    kw1Var.Pb(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                } else {
                    kw1Var = this;
                    kw1Var.r4 = null;
                    kw1Var.p4 = null;
                    kw1Var.m4 = null;
                    kw1Var.F5 = null;
                    kw1Var.A4 = 0;
                    kw1Var.B4 = 0;
                    kw1Var.C4 = 0;
                    kw1Var.s4 = 0L;
                    kw1Var.t4 = 0;
                    kw1Var.u4 = null;
                    kw1Var.x4 = false;
                    kw1Var.v4 = false;
                }
                tu1 tu1Var = kw1Var.D0;
                if (tu1Var != null) {
                    if (tu1Var.J >= 0 && !tu1Var.I()) {
                        tu1 tu1Var2 = kw1Var.D0;
                        tu1Var2.s(tu1Var2.J);
                    } else {
                        tu1 tu1Var3 = kw1Var.D0;
                        if (tu1Var3.J < 0 && tu1Var3.I()) {
                            kw1Var.D0.i(0);
                        }
                    }
                    kw1Var.D0.O();
                }
                kw1Var.N6();
                kw1Var.yd(true);
                kw1Var.p1.n(true);
                if (tL_forumTopic2 != null) {
                    kw1Var.Ed();
                } else {
                    kw1Var.p1.b();
                }
                kw1Var.g2.setCurrentTopic(kw1Var.c());
                kw1Var.Bd(true);
                kw1Var.Qc(true);
                kw1Var.getMessagesController().Y4(-kw1Var.a(), kw1Var.c());
                kw1Var.Za();
                kw1Var.E7(true);
                kw1Var.D7(true);
                kw1Var.H4(true, true);
                if (kw1Var.a0 != null) {
                    if (!bkc.w(kw1Var.f)) {
                        kw1Var.a0.M0(false);
                    }
                    kw1Var.a0.w2(true);
                }
                if (tL_forumTopic2 != null) {
                    kw1Var.getMessagesController().j4.k(kw1Var.l6, tL_forumTopic2.id);
                    i = tL_forumTopic2.unread_reactions_count;
                } else {
                    i = 0;
                }
                kw1Var.A1 = i;
                if (tL_forumTopic2 != null) {
                    i2 = tL_forumTopic2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                kw1Var.B1 = i2;
                kw1Var.ld(false);
                kw1Var.kd(false);
                kw1Var.Cd();
                bw1 bw1Var = kw1Var.sd;
                if (bw1Var != null && kw1Var.actionBar.o0) {
                    bw1Var.k(null);
                }
                if (bkc.w(kw1Var.f)) {
                    kw1Var.getMediaDataController().L0(ll7.a(kw1Var.l6, num.intValue()), true);
                }
            }
        }
    }

    public final void z9() {
        xi7 messagesController = getMessagesController();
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
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && jq5Var.getLastFragment() == this) {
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
            kw1 kw1Var = new kw1(bundle);
            if (this.x4) {
                bs4.a(kw1Var, ll7.a(a(), c()));
            }
            kw1Var.p9 = new ds1(this);
            presentFragment(kw1Var, false);
        }
    }

    public final void zb(TLRPC.BotInlineResult botInlineResult, boolean z, int i, long j) {
        long j2;
        String str;
        qs1 qs1Var = this.X1;
        if (qs1Var == null) {
            return;
        }
        TLRPC.User user = qs1Var.getAdapter().x0;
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
        pa7 pa7Var = this.F5;
        pa7 pa7Var2 = this.m4;
        qfa.R(i, j3, j, j7(), accountInstance, this.D5, pa7Var, pa7Var2, X6(), hashMap, botInlineResult, null, this, z);
        this.a0.setFieldText("");
        D7(false);
        getMediaDataController().w0(j2, false);
    }

    public final void zc(pa7 pa7Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().E2(pa7.B0(pa7Var.k))) {
            TLRPC.Message message = pa7Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = pa7Var.B2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = pa7Var.v;
                    if (pa7Var.B2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = pa7Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && bna.I <= 2 && !this.H9 && this.I9 <= this.a0.getTop() - bm.M(60.0f)) {
                    this.H9 = true;
                    SharedPreferences.Editor edit = xi7.e1().edit();
                    int i = bna.I + 1;
                    bna.I = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.G9 == null) {
                        cu1 cu1Var = new cu1(this, this.Da, getParentActivity());
                        this.G9 = cu1Var;
                        this.m1.addView(cu1Var, k1f.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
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
