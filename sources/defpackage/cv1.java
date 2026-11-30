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
public class cv1 extends e implements hq7, ak3, ze6, p32, nz1, fm4, bt5, d94 {
    public static int Ed = 22;
    public static float Fd = 1.4f;
    public static int Gd = 10;
    public static Pattern Hd;
    public static Pattern Id;
    public static Pattern Jd;
    public static final int[] Kd = {lq7.x, lq7.y, lq7.z, lq7.A, lq7.Z, lq7.C0, lq7.t0, lq7.W0, lq7.e1, lq7.T1, lq7.F, lq7.s, lq7.U, lq7.E0, lq7.F0, lq7.C4, lq7.h3, lq7.s4, lq7.K};
    public static boolean Ld = false;
    public static final Rect Md = new Rect();
    public yq1 A0;
    public int A1;
    public ni5 A2;
    public boolean A3;
    public int A4;
    public v67 A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public boolean A9;
    public ye2 Aa;
    public int Ab;
    public long Ac;
    public final fm0 Ad;
    public ar1 B0;
    public int B1;
    public ni5 B2;
    public boolean B3;
    public int B4;
    public v67 B5;
    public int B6;
    public int B7;
    public boolean B8;
    public float B9;
    public av1 Ba;
    public boolean Bb;
    public final jm1 Bc;
    public final npf Bd;
    public br1 C0;
    public w21 C1;
    public ni5 C2;
    public boolean C3;
    public int C4;
    public a77 C5;
    public int C6;
    public boolean C7;
    public String C8;
    public float C9;
    public cv1 Ca;
    public uy0 Cb;
    public int Cc;
    public ik8 Cd;
    public lt1 D0;
    public bs1 D1;
    public ni5 D2;
    public TLRPC.User D3;
    public vl1 D4;
    public ru1 D5;
    public int D6;
    public boolean D7;
    public String D8;
    public VelocityTracker D9;
    public av1 Da;
    public jb4 Db;
    public boolean Dc;
    public final Rect Dd;
    public mq1 E;
    public ur1 E0;
    public mr1 E1;
    public fc2 E2;
    public TLRPC.Chat E3;
    public final SparseArray E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public a77 E8;
    public boolean E9;
    public sz1 Ea;
    public nca Eb;
    public Pattern Ec;
    public final gc9 F;
    public boolean F0;
    public kr1 F1;
    public int F2;
    public k89 F3;
    public final ArrayList F4;
    public a77 F5;
    public final ArrayList F6;
    public int F7;
    public a77 F8;
    public boolean F9;
    public final pc2 Fa;
    public boolean Fb;
    public a77 Fc;
    public final gc9 G;
    public v86 G0;
    public byte G1;
    public int G2;
    public boolean G3;
    public int G4;
    public int G5;
    public final SparseArray[] G6;
    public int G7;
    public int G8;
    public us1 G9;
    public TLRPC.TL_channels_sendAsPeers Ga;
    public int Gb;
    public yl1 Gc;
    public final gr3 H;
    public TextView H0;
    public boolean H1;
    public ni5 H2;
    public boolean H3;
    public boolean H4;
    public a77 H5;
    public final SparseArray H6;
    public boolean H7;
    public boolean H8;
    public boolean H9;
    public TL_account.resolvedBusinessChatLinks Ha;
    public int Hb;
    public ArrayList Hc;
    public final int I;
    public fx0 I0;
    public yg5 I1;
    public ni5 I2;
    public String I3;
    public boolean I4;
    public boolean I5;
    public final SparseArray I6;
    public jm1 I7;
    public boolean I8;
    public float I9;
    public boolean Ia;
    public boolean Ib;
    public final uh2 Ic;
    public final j15 J;
    public RadialProgressView J0;
    public id J1;
    public ni5 J2;
    public String J3;
    public int J4;
    public boolean J5;
    public final HashMap J6;
    public String J7;
    public String J8;
    public ir1 J9;
    public boolean Ja;
    public boolean Jb;
    public final lv1 Jc;
    public final j15 K;
    public int K0;
    public ni5 K1;
    public arc K2;
    public int K3;
    public final ArrayList K4;
    public boolean K5;
    public final SparseArray K6;
    public boolean K7;
    public sr1 K8;
    public fc2 K9;
    public float Ka;
    public ik6 Kb;
    public boolean Kc;
    public ll0 L;
    public int L0;
    public ni5 L1;
    public View L2;
    public int L3;
    public final HashMap L4;
    public boolean L5;
    public final ik6 L6;
    public boolean L7;
    public fc2 L8;
    public uk4 L9;
    public final cs0 La;
    public ik6 Lb;
    public boolean Lc;
    public ll0 M;
    public int M0;
    public ni5 M1;
    public os1 M2;
    public int M3;
    public a77 M4;
    public int M5;
    public final ArrayList M6;
    public int M7;
    public ix M8;
    public boolean M9;
    public final fs1 Ma;
    public boolean Mb;
    public boolean Mc;
    public final k15 N;
    public int N0;
    public ni5 N1;
    public b81 N2;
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
    public ll0 O;
    public int O0;
    public ni5 O1;
    public rh8 O2;
    public ns1 O3;
    public int O4;
    public TLRPC.PhotoSize O5;
    public final ik6 O6;
    public int O7;
    public boolean O8;
    public ValueAnimator O9;
    public int Oa;
    public Paint Ob;
    public boolean Oc;
    public id P;
    public Drawable P0;
    public ni5 P1;
    public boolean P2;
    public w21 P3;
    public final ArrayList P4;
    public TLRPC.PhotoSize P5;
    public final ik6 P6;
    public int P7;
    private Path P8;
    public ValueAnimator P9;
    public jm1 Pa;
    public long Pb;
    public boolean Pc;
    public boolean Q;
    public Drawable Q0;
    public at1 Q1;
    public final de0[] Q2;
    public boolean Q3;
    public jm1 Q4;
    public TLObject Q5;
    public final int[] Q6;
    public int Q7;
    public final jm1 Q8;
    public boolean Q9;
    public boolean Qa;
    public is1 Qb;
    public boolean Qc;
    public FrameLayout R;
    public Drawable R0;
    public float R1;
    public final bv1[] R2;
    public int R3;
    public boolean R4;
    public int R5;
    public final int[] R6;
    public int R7;
    public final f15 R8;
    public float R9;
    public boolean Ra;
    public boolean Rb;
    public boolean Rc;
    public b81 S;
    public boolean S0;
    public TL_stories.TL_premium_boostsStatus S1;
    public final xpa[] S2;
    public boolean S3;
    public boolean S4;
    public boolean S5;
    public final int[] S6;
    public int S7;
    public ll0 S8;
    public float S9;
    public long Sa;
    public boolean Sb;
    public boolean Sc;
    public sr1 T;
    public int T0;
    public yg1 T1;
    public final qu1[] T2;
    public o34 T3;
    public boolean T4;
    public boolean T5;
    public final int[] T6;
    public boolean T7;
    public Bitmap T8;
    public int T9;
    public int Ta;
    public boolean Tb;
    public TextView Tc;
    public ha2 U;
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
    public my V1;
    public int V2;
    public a77 V3;
    public ArrayList V4;
    public TLRPC.PhotoSize V5;
    public final boolean[] V6;
    public boolean V7;
    public Paint V8;
    public float V9;
    public yr1 Va;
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
    public as1 Wa;
    public boolean Wb;
    public s10 Wc;
    public FrameLayout X;
    public boolean X0;
    public hr1 X1;
    public boolean X2;
    public a77 X3;
    public HashMap X4;
    public int X5;
    public boolean X6;
    public boolean X7;
    public Paint X8;
    public float X9;
    public boolean Xa;
    public Boolean Xb;
    public int Xc;
    public final ozc Y;
    public ni5 Y0;
    public g41 Y1;
    public ImageView Y2;
    public a77 Y3;
    public final SparseArray Y4;
    public TLRPC.WebPage Y5;
    public boolean Y6;
    public boolean Y7;
    public final Paint Y8;
    public float Y9;
    public float Ya;
    public boolean Yb;
    public TLRPC.DraftMessage Yc;
    public mz1 Z;
    public ni5 Z0;
    public k7 Z1;
    public RadialProgressView Z2;
    public zc Z3;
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
    public pr1 a0;
    public ni5 a1;
    public TextView a2;
    public ImageView a3;
    public fu a4;
    public final int[] a5;
    public String a6;
    public boolean a7;
    public int a8;
    public boolean a9;
    public TLRPC.Document aa;
    public int ab;
    public fc2 ac;
    public ValueAnimator ad;
    public boolean b;
    public qr1 b0;
    public zz1 b1;
    public boolean b2;
    public AnimatorSet b3;
    public if7 b4;
    public int b5;
    public zt4 b6;
    public int b7;
    public boolean b8;
    public View b9;
    public boolean ba;
    public wz6 bb;
    public fc2 bc;
    public aq1 bd;
    public boolean c;
    public zc c0;
    public boolean c1;
    public TextView c2;
    public FrameLayout c3;
    public vz1 c4;
    public boolean c5;
    public TLRPC.ChatInvite c6;
    public int c7;
    public a77 c8;
    public float c9;
    public boolean ca;
    public ValueAnimator cb;
    public int cc;
    public boolean cd;
    public boolean d;
    public int d0;
    public tr1 d1;
    public TextView d2;
    public xr1 d3;
    public int d4;
    public int d5;
    public in1 d6;
    public long d7;
    public a77 d8;
    public float d9;
    public long da;
    public float db;
    public boolean dc;
    public int dd;
    public TLRPC.Chat e;
    public p7 e0;
    public dv1 e1;
    public cs1 e2;
    public TextView e3;
    public TL_account.TL_businessChatLink e4;
    public int e5;
    public final LongSparseIntArray e6;
    public boolean e7;
    public int e8;
    public Integer e9;
    public int ea;
    public ms1 eb;
    public int ec;
    public int ed;
    public TLRPC.User f;
    public ir2 f0;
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
    public final vs1 fb;
    public HashMap fc;
    public int fd;
    public q6 g0;
    public LinearLayout g1;
    public j5c g2;
    public sr1 g3;
    public int g4;
    public boolean g5;
    public boolean g6;
    public final ArrayList g7;
    public boolean g8;
    public boolean g9;
    public int ga;
    public final bt1 gb;
    public jm1 gc;
    public int gd;
    public TLRPC.EncryptedChat h;
    public p7 h0;
    public ga2 h1;
    public y31 h2;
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
    public yp1 i1;
    public v86 i2;
    public ImageView i3;
    public boolean i4;
    public final SparseIntArray i5;
    public boolean i6;
    public final Paint i7;
    public String i8;
    public m8 i9;
    public boolean ia;
    public final np1 ib;
    public id ic;
    public boolean id;
    public r7 j0;
    public r49 j1;
    public ImageView j2;
    public in j3;
    public String j4;
    public final SparseIntArray j5;
    public boolean j6;
    public final ColorMatrix j7;
    public Integer j8;
    public boolean j9;
    public boolean ja;
    public final sp1 jb;
    public int jc;
    public long jd;
    public r7 k0;
    public t41 k1;
    public no0 k2;
    public in k3;
    public byte[] k4;
    public boolean k5;
    public boolean k6;
    public final z57 k7;
    public byte[] k8;
    public int k9;
    public boolean ka;
    public final lq1 kb;
    public int kc;
    public TLRPC.TL_messages_discussionMessage kd;
    public r7 l0;
    public xmc l1;
    public TextView l2;
    public in l3;
    public String l4;
    public boolean l5;
    public long l6;
    public final a67 l7;
    public int l8;
    public int l9;
    public r12 la;
    public final nu1 lb;
    public boolean lc;
    public TLRPC.messages_Messages ld;
    public r7 m0;
    public qt1 m1;
    public jr1 m2;
    public gr1 m3;
    public a77 m4;
    public boolean m5;
    public Long m6;
    public long m7;
    public int m8;
    public a8[] m9;
    public float ma;
    public final jm1 mb;
    public boolean mc;
    public boolean md;
    public boolean n;
    public l4c n0;
    public o82 n1;
    public FrameLayout n2;
    public fr1 n3;
    public a77 n4;
    public boolean n5;
    public int n6;
    public int n7;
    public my n8;
    public a8 n9;
    public float na;
    public final jm1 nb;
    public boolean nc;
    public tu1 nd;
    public p7 o0;
    public final ArrayList o1;
    public jr1 o2;
    public fl1 o3;
    public boolean o4;
    public boolean o5;
    public final SparseArray[] o6;
    public int o7;
    public String o8;
    public final nr1 o9;
    public jd2 oa;
    public boolean ob;
    public int oc;
    public mu1 od;
    public r7 p0;
    public sq1 p1;
    public FrameLayout p2;
    public short p3;
    public ArrayList p4;
    public boolean p5;
    public final SparseArray[] p6;
    public final Matrix p7;
    public ed2 p8;
    public mt1 p9;
    public Animator pa;
    public boolean pb;
    public int pc;
    public gza pd;
    public q6 q0;
    public in q1;
    public TextView q2;
    public r q3;
    public a77 q4;
    public long q5;
    public final SparseArray[] q6;
    public LinearGradient q7;
    public boolean q8;
    public vr1 q9;
    public boolean qa;
    public long qb;
    public int qc;
    public boolean qd;
    public long r;
    public boolean r0;
    public pn1 r1;
    public ul4 r2;
    public View r3;
    public TLRPC.TL_forumTopic r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public boolean r8;
    public int r9;
    public boolean ra;
    public uz rb;
    public CharacterStyle rc;
    public boolean rd;
    public final HashMap s;
    public RadialProgressView s0;
    public xib s1;
    public u6b s2;
    public boolean s3;
    public long s4;
    public boolean s5;
    public int s6;
    public int s7;
    public TLRPC.ChatFull s8;
    public int s9;
    public cv1 sa;
    public boolean sb;
    public String sc;
    public float sd;
    public p7 t0;
    public p7 t1;
    public ni5 t2;
    public boolean t3;
    public int t4;
    public boolean t5;
    public int t6;
    public final Paint t7;
    public TLRPC.UserFull t8;
    public int t9;
    public float ta;
    public boolean tb;
    public m01 tc;
    public float td;
    public p7 u0;
    public p7 u1;
    public ni5 u2;
    public boolean u3;
    public TLRPC.Chat u4;
    public a77 u5;
    public int u6;
    public final Matrix u7;
    public iw8 u8;
    public boolean u9;
    public AnimatorSet ua;
    public boolean ub;
    public boolean uc;
    public final fm0 ud;
    public p7 v0;
    public p7 v1;
    public ni5 v2;
    public AnimatorSet v3;
    public boolean v4;
    public a77 v5;
    public int v6;
    public LinearGradient v7;
    public zv8 v8;
    public boolean v9;
    public final xr1 va;
    public a77 vb;
    public my vc;
    public final fm0 vd;
    public final tq1 w;
    public p7 w0;
    public p7 w1;
    public boolean w2;
    public ValueAnimator w3;
    public boolean w4;
    public v67 w5;
    public int w6;
    public boolean w7;
    public final ik6 w8;
    public rt1 w9;
    public x49 wa;
    public boolean wb;
    public boolean wc;
    public final fm0 wd;
    public mq1 x;
    public ClippingImageView x0;
    public xc2 x1;
    public ni5 x2;
    public float x3;
    public boolean x4;
    public e77 x5;
    public int x6;
    public boolean x7;
    public String x8;
    public View x9;
    public ge2 xa;
    public boolean xb;
    public boolean xc;
    public final fm0 xd;
    public mq1 y;
    public frb y0;
    public yz1 y1;
    public boolean y2;
    public boolean y3;
    public boolean y4;
    public k97 y5;
    public int y6;
    public byte y7;
    public long y8;
    public boolean y9;
    public c2a ya;
    public int yb;
    public final RectF yc;
    public final fm0 yd;
    public rq9 z0;
    public boolean z1;
    public ni5 z2;
    public boolean z3;
    public boolean z4;
    public a77 z5;
    public final ArrayList z6;
    public boolean z7;
    public String z8;
    public boolean z9;
    public boolean za;
    public int zb;
    public id zc;
    public final fm0 zd;

    public cv1(Bundle bundle) {
        super(bundle);
        ll0 ll0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new tq1(this, new jm1(this, (byte) 4));
        gc9 gc9Var = new gc9(0, false);
        this.F = gc9Var;
        gc9 gc9Var2 = new gc9(0, false);
        this.G = gc9Var2;
        this.Y = new ozc();
        this.K0 = xrb.Ji;
        this.T0 = -1;
        this.U0 = Collections.newSetFromMap(new WeakHashMap());
        this.V0 = Collections.newSetFromMap(new WeakHashMap());
        this.o1 = new ArrayList();
        this.Q2 = new de0[2];
        this.R2 = new bv1[2];
        this.S2 = new xpa[2];
        this.T2 = new qu1[2];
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
        this.L6 = new ik6();
        this.M6 = new ArrayList();
        this.N6 = new SparseArray();
        this.O6 = new ik6();
        this.P6 = new ik6();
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
        this.k7 = new z57();
        this.l7 = new a67(0, false, false, new gd(this, (byte) 2));
        this.p7 = new Matrix();
        Paint paint = new Paint(1);
        this.t7 = paint;
        this.u7 = new Matrix();
        this.F7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.M(1.0f));
        this.Q7 = Integer.MAX_VALUE;
        this.R7 = -1;
        this.Z7 = true;
        this.e8 = Integer.MAX_VALUE;
        this.l8 = -1;
        this.m8 = -10000;
        this.w8 = new ik6();
        this.Q8 = new jm1(this, (byte) 9);
        f15 f15Var = new f15();
        this.R8 = f15Var;
        this.S8 = new ll0(f15Var, f15Var, f15Var);
        this.Y8 = new Paint(1);
        this.Z8 = 0.0f;
        this.c9 = 1.0f;
        this.d9 = 0.0f;
        this.j9 = true;
        this.o9 = new nr1(this);
        this.M9 = true;
        this.va = new xr1(this, (byte) 0);
        this.Fa = new pc2(this);
        this.La = new cs0(this, (byte) 2);
        this.Ma = new fs1(this);
        this.Oa = -1;
        this.fb = new vs1(this);
        this.gb = new bt1(this);
        this.ib = new np1(this);
        this.jb = new sp1(this);
        this.kb = new lq1(this);
        this.lb = new nu1(this);
        this.mb = new jm1(this, (byte) 14);
        this.nb = new jm1(this, (byte) 17);
        this.zb = Integer.MIN_VALUE;
        this.Zb = new int[2];
        this.yc = new RectF();
        this.Bc = new jm1(this, (byte) 18);
        this.Ic = new uh2((byte) 11);
        this.Jc = new Object();
        this.cd = false;
        v43 v43Var = v43.h;
        this.ud = new fm0(0, this, v43Var, 320L, false);
        this.vd = new fm0(1, this, v43Var, 520L, false);
        this.wd = new fm0(2, this, v43Var, 520L, false);
        this.xd = new fm0(3, this, v43Var, 320L, false);
        this.yd = new fm0(4, this, v43Var, 320L, false);
        this.zd = new fm0(5, this, v43Var, 320L, false);
        this.Ad = new fm0(6, this, v43Var, 320L, false);
        this.Bd = new npf(new jm1(this, (byte) 21));
        this.Dd = new Rect();
        ?? obj = new Object();
        this.N = obj;
        if (Build.VERSION.SDK_INT >= 31 && qia.f()) {
            gr3 gr3Var = new gr3(false);
            this.H = gr3Var;
            this.I = Math.max(0, hl.M(48.0f) - Math.min(hl.n, hl.m));
            j15 j15Var = new j15(obj);
            this.K = j15Var;
            j15Var.d = gr3Var;
            j15Var.e = -3;
            j15Var.f = obj;
            ll0 ll0Var2 = new ll0(j15Var, j15Var, j15Var);
            this.M = ll0Var2;
            ll0Var2.k = true;
            if (oa6.e(262144)) {
                j15 j15Var2 = new j15(obj);
                this.J = j15Var2;
                j15Var2.d = gr3Var;
                j15Var2.e = -2;
                j15Var2.f = obj;
                ll0Var = new ll0(j15Var2, j15Var2, j15Var2);
                this.L = ll0Var;
                ll0Var.k = true;
            } else {
                this.J = null;
                ll0Var = this.M;
                this.L = ll0Var;
            }
        } else {
            this.H = null;
            this.I = 0;
            this.J = null;
            this.K = null;
            ll0Var = new ll0(obj, obj, obj);
            this.L = ll0Var;
            this.M = new ll0(obj, obj, obj);
        }
        ll0 ll0Var3 = new ll0(obj, obj, obj);
        this.O = ll0Var3;
        ll0Var3.g = gc9Var;
        ll0Var.g = gc9Var;
        this.M.g = gc9Var;
        this.S8.g = new gc9(0, false);
        this.O.f = gc9Var2;
        this.L.f = gc9Var2;
        this.M.f = gc9Var2;
        this.S8.f = gc9Var2;
    }

    public static void D6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, xd6.M0(2131746159, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, xd6.M0(2131744911, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new xbc(hl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xd6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new xbc(hl.o1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(xd6.M0(2131748096, null));
            spannableStringBuilder3.setSpan(new xbc(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || hl.X0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(xd6.M0(2131744082, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new qqb(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(xd6.M0(2131743536, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new qqb(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, xd6.M0(2131751701, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, xd6.M0(2131750542, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, xd6.M0(2131746056, null));
    }

    public static Integer J6(ArrayList arrayList, int i, int[] iArr) {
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

    public static TLRPC.TL_message N5(TLRPC.Message message) {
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

    public static boolean R7(String str) {
        if (!str.startsWith("https://") && !str.startsWith("@") && !str.startsWith("#") && !str.startsWith("$") && !str.startsWith("video?")) {
            return false;
        }
        return true;
    }

    public static ArrayList U5(ArrayList arrayList, boolean z, CharSequence charSequence) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            jba jbaVar = (jba) arrayList.get(i);
            String str = jbaVar.c;
            if (str == null) {
                if (jbaVar.a != null) {
                    try {
                        File r0 = hl.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(jbaVar.a);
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
                        ed4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair O0 = hl.O0(str2);
                uq6 uq6Var = new uq6(0, str2, ((Integer) O0.first).intValue(), jbaVar.o, 0, 0);
                uq6Var.m(O0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    uq6Var.a = charSequence;
                }
                arrayList2.add(uq6Var);
            }
        }
        return arrayList2;
    }

    public static CharSequence V6(a77 a77Var, v67 v67Var, int[] iArr) {
        if (a77Var != null) {
            String E1 = ef7.s1(a77Var.K1).E1(a77Var.k.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                return E1;
            }
            if (a77Var.S4() && !s6c.o(a77Var)) {
                return a77Var.i2();
            }
            CharSequence charSequence = a77Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (v67Var != null) {
                ArrayList arrayList = v67Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    a77 a77Var2 = (a77) arrayList.get(i);
                    CharSequence charSequence3 = a77Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = a77Var2.e1();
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

    public static SpannableStringBuilder X6(long j, a77 a77Var, boolean z) {
        TLRPC.Chat M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long Z0 = a77Var.Z0();
            int i = a77Var.K1;
            if (j != Z0) {
                int i2 = (Z0 > 0L ? 1 : (Z0 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(Z0));
                    if (X1 != null) {
                        spannableStringBuilder.append((CharSequence) wv2.m(0, X1.first_name, X1.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (M0 = ef7.s1(i).M0(Long.valueOf(-Z0))) != null) {
                    spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                }
            }
        }
        String E1 = ef7.s1(a77Var.K1).E1(a77Var.k.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            spannableStringBuilder.append((CharSequence) E1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = a77Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(a77Var.v);
        return spannableStringBuilder;
    }

    public static FrameLayout Y5(Activity activity, trb trbVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(hl.M(48.0f));
        frameLayout.setPadding(hl.M(14.0f), hl.M(4.0f), hl.M(14.0f), hl.M(4.0f));
        xb xbVar = new xb(activity, (byte) 17);
        int i2 = 3;
        xbVar.setMaxLines(3);
        xbVar.setGravity(3);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        vsb.X(xbVar, xrb.E8, trbVar);
        xbVar.setTextSize(1, i);
        xbVar.setMaxWidth(hl.M(170.0f));
        xbVar.setText(charSequence);
        if (xd6.a0) {
            i2 = 5;
        }
        frameLayout.addView(xbVar, rwe.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static cv1 ea(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new cv1(bundle);
    }

    public static cv1 fa(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new cv1(bundle);
    }

    public final void A4() {
        if (getParentLayout() == null) {
            return;
        }
        fd0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.l6, this.Ua, this.Ta);
    }

    public final void A5() {
        int i;
        float f = this.Ad.e;
        yg5 yg5Var = this.I1;
        int i2 = 8;
        if (yg5Var != null) {
            yg5Var.setAlpha(f);
            yg5 yg5Var2 = this.I1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            yg5Var2.setVisibility(i);
        }
        fu fuVar = this.a4;
        if (fuVar != null) {
            float f2 = 1.0f - f;
            fuVar.setAlpha(f2);
            fu fuVar2 = this.a4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            fuVar2.setVisibility(i2);
        }
    }

    public final void A6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        a77 a77Var = this.H5;
        if (a77Var != null && (message = a77Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final void A7() {
        lu3 editField;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (aVar.y()) {
                this.Bd.s(5, false, true);
                this.actionBar.x();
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
        pr1 pr1Var = this.a0;
        if (pr1Var != null && (editField = pr1Var.getEditField()) != null) {
            if (this.a0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        rt1 rt1Var = this.w9;
        if (rt1Var != null) {
            rt1Var.e(true);
            SparseArray sparseArray = this.w9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        us1 us1Var = this.G9;
        if (us1Var != null) {
            hl.r(us1Var.I);
            us1Var.a();
        }
        pr1 pr1Var2 = this.a0;
        if (pr1Var2 != null) {
            pr1Var2.b0 = false;
        }
        this.H9 = false;
        if (this.Qb != null) {
            I7();
        }
    }

    public final void A8(int i) {
        this.actionBar.setSubtitle(xd6.G(i, "messages", new Object[0]));
    }

    public final void A9(CharSequence charSequence, ef7 ef7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        gcc[] gccVarArr;
        if (this.X5 != 0) {
            getConnectionsManager().cancelRequest(this.X5, true);
            this.X5 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = hl.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (gccVarArr = (gcc[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), gcc.class)) != null && gccVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (gcc gccVar : gccVarArr) {
                    arrayList.add(gccVar.getURL());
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
            ed4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                hl.d3(new in1(this, (byte) 5));
                return;
            }
        }
        if (arrayList == null) {
            hl.d3(new in1(this, (byte) 4));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && ef7Var.z2 == 2) {
            hl.d3(new im1(this, ef7Var, charSequence, z));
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
            rn1 rn1Var = new rn1(this, i2, getwebpagepreview, (byte) 0);
            HashMap hashMap = this.fc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.fc = hashMap;
            }
            TLRPC.WebPage webPage2 = (TLRPC.WebPage) hashMap.get(getwebpagepreview.message);
            if (webPage2 != null) {
                rn1Var.a(Boolean.TRUE, webPage2);
                return;
            }
            p pVar = new p(this, getwebpagepreview, rn1Var, (byte) 6);
            if (this.X5 != 0) {
                getConnectionsManager().cancelRequest(this.X5, true);
            }
            this.X5 = getConnectionsManager().sendRequestTyped(getwebpagepreview, new ic((byte) 0), new af2(this, pVar, (byte) 6));
            getConnectionsManager().bindRequestToGuid(this.X5, this.classGuid);
        }
    }

    public final void Aa(String str) {
        boolean z;
        boolean z2;
        String str2;
        int i;
        r7 r7Var;
        int i2;
        ni5 ni5Var = this.K1;
        if (ni5Var != null && ni5Var.W) {
            ni5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ni5 ni5Var2 = this.L1;
        if (ni5Var2 != null && ni5Var2.W) {
            ni5Var2.f(true);
            z = true;
        }
        if (z) {
            hl.e3(new jl1(this, str, (byte) 1), 200L);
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
            ir2 ir2Var = this.f0;
            if (ir2Var != null) {
                ir2Var.b(false);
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
            md(0, 0, -1);
            Oc(false);
        }
        if ((this.s4 == 0 || this.x4 || (i = this.g4) == 3 || i == 8) && !jfc.B(this.f)) {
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
        qu6 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.I3 = str2;
        mediaDataController.a2(str2, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, !TextUtils.isEmpty(str), this.F3);
        fd(0, true);
    }

    public final void Ab(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (q5()) {
            if (!TextUtils.isEmpty(str)) {
                iba b = iba.b(str, this.l6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = W6();
                b.O = j;
                b.L = z2;
                b.Q = 0L;
                b.R = i7();
                b.T = this.y5;
                kba.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                iba g = iba.g((TLRPC.User) obj, this.l6, null, null, null, null, z, i, 0);
                g.K = W6();
                g.O = j2;
                g.L = z2;
                g.Q = 0L;
                g.R = i7();
                g.T = this.y5;
                getSendMessagesHelper().q0(g);
                j2 = 0;
            }
            D4();
        }
    }

    public final void Ac(float f) {
        View view = this.x9;
        if (view instanceof fc2) {
            ((fc2) view).setSlidingOffset(f);
        } else if (view instanceof fl1) {
            ((fl1) view).setWalletSlidingOffset(f);
        }
    }

    public final void Ad() {
        TLRPC.TL_forumTopic tL_forumTopic;
        sq1 sq1Var = this.p1;
        if (sq1Var != null && (tL_forumTopic = this.r4) != null) {
            sq1Var.setTitle(tL_forumTopic.title);
        }
        Bd();
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        boolean z;
        int i2;
        int i3;
        if (i == 0) {
            ga();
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
            ga();
            D5();
            ik8 ik8Var = this.Cd;
            if (ik8Var != null) {
                ik8Var.setAnimatedVisibility(this.wd.e);
            }
        } else {
            int i6 = 8;
            if (i == 3) {
                fm0 fm0Var = this.xd;
                float f3 = 1.0f - fm0Var.e;
                this.b1.setAlpha(f3);
                zz1 zz1Var = this.b1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                zz1Var.setVisibility(i3);
                float f4 = 1.0f - fm0Var.e;
                j5c j5cVar = this.g2;
                if (j5cVar != null) {
                    j5cVar.setAlpha(f4);
                    j5c j5cVar2 = this.g2;
                    if (f4 <= 0.0f) {
                        i5 = 8;
                    }
                    j5cVar2.setVisibility(i5);
                }
            } else if (i == 4) {
                zc zcVar = this.Z3;
                fm0 fm0Var2 = this.yd;
                if (zcVar != null) {
                    float f5 = fm0Var2.e;
                    zcVar.setAlpha(f5);
                    zc zcVar2 = this.Z3;
                    if (f5 > 0.0f) {
                        i6 = 0;
                    }
                    zcVar2.setVisibility(i6);
                }
                if (fm0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                mz1 mz1Var = this.Z;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                mz1Var.setVisibility(i2);
                w5();
                if (fm0Var2.e >= 1.0f) {
                    z2 = false;
                }
                yq1 yq1Var = this.A0;
                if (z2) {
                    i4 = 0;
                }
                yq1Var.setVisibility(i4);
                D5();
                G5();
                F5();
                this.glassEngine.g();
            } else if (i == 5) {
                v5();
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.setSearchFactor(f);
                }
            } else if (i == 6) {
                A5();
            }
        }
    }

    public final void B4(a77 a77Var, boolean z) {
        C4(a77Var, z, true);
    }

    public final void B5() {
        if (this.m1 == null) {
            return;
        }
        this.sd = J4(false);
        this.td = J4(true);
        this.U.setInputBubbleHeight(this.sd);
        dd();
        Nc();
        x5();
        u5();
        z5();
        y5();
    }

    public final l4c B6() {
        long c;
        boolean z;
        if (this.n0 == null && getParentActivity() != null && this.m1 != null) {
            l4c l4cVar = new l4c(getParentActivity(), this.currentAccount, a(), this.Da, new es1(this));
            this.n0 = l4cVar;
            this.m1.addView(l4cVar, rwe.c(-1.0f, -1));
        }
        l4c l4cVar2 = this.n0;
        if (l4cVar2 != null) {
            if (b8()) {
                c = d7();
            } else {
                c = c();
            }
            l4cVar2.setCurrentTopic(c);
            l4c l4cVar3 = this.n0;
            if (this.j0 != null) {
                z = true;
            } else {
                z = false;
            }
            l4cVar3.setMenuAvailable(z);
        }
        return this.n0;
    }

    public final void B7() {
        if (getUserConfig().p()) {
            e31.b0(this).c(xd6.M0(2131754481, null)).j();
            getMessagesController().n0(true);
            Za(this.v5);
            bb(this.v5);
            return;
        }
        showDialog(new io8((e) this, 3, true));
    }

    public final void B8(int i) {
        if (i != 0) {
            hl.d3(new wl1(this, i, (byte) 7));
        } else {
            this.actionBar.setSubtitle(xd6.M0(2131747915, null));
        }
    }

    public final void B9(int i, a77 a77Var) {
        if (i == 1) {
            TLRPC.TL_contacts_acceptContact tL_contacts_acceptContact = new TLRPC.TL_contacts_acceptContact();
            tL_contacts_acceptContact.id = getMessagesController().q1(this.f);
            getConnectionsManager().sendRequest(tL_contacts_acceptContact, new an1(this, (byte) 2));
            return;
        }
        iba g = iba.g(getUserConfig().f(), this.l6, a77Var, this.m4, null, null, true, 0, 0);
        g.K = W6();
        kba.B(this.currentAccount).q0(g);
        if (this.g4 == 0) {
            ca(false);
        }
        C7(false);
    }

    public final void Ba(TLRPC.User user) {
        boolean z;
        ni5 ni5Var = this.K1;
        if (ni5Var != null && ni5Var.W) {
            ni5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ni5 ni5Var2 = this.L1;
        if (ni5Var2 != null && ni5Var2.W) {
            ni5Var2.f(true);
            z = true;
        }
        if (z) {
            hl.e3(new yn1(this, user, (byte) 1), 200L);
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
            ir2 ir2Var = this.f0;
            if (ir2Var != null) {
                ir2Var.b(false);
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
            md(0, 0, -1);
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
        ub(null, user);
        fd(0, true);
    }

    public final void Bb(int i, ArrayList arrayList, boolean z, boolean z2) {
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
                uq6 uq6Var = (uq6) obj;
                ?? obj2 = new Object();
                if (!uq6Var.b && (str2 = uq6Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = uq6Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = uq6Var.c;
                obj2.f = uq6Var.g;
                obj2.p = uq6Var.d();
                obj2.o = uq6Var.b;
                obj2.q = uq6Var.i();
                obj2.z = uq6Var.m;
                obj2.A = uq6Var.P;
                CharSequence charSequence = uq6Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = uq6Var.n;
                obj2.j = uq6Var.r;
                obj2.h = uq6Var.x;
                obj2.k = uq6Var.s;
                obj2.r = uq6Var.L;
                obj2.x = uq6Var.c();
                arrayList2.add(obj2);
                uq6Var.e();
            }
            E6(((jba) arrayList2.get(0)).d, ((jba) arrayList2.get(0)).i);
            kba.W(getAccountInstance(), arrayList2, this.l6, this.F5, this.m4, null, this.D5, z2, true, null, null, z, i, 0, ((jba) arrayList2.get(0)).t, null, W6(), 0L, false, 0L, i7(), this.y5, null, false);
            D4();
            pr1 pr1Var = this.a0;
            if (pr1Var != null) {
                pr1Var.setFieldText("");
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
            ld(true);
        }
    }

    public final void Bc(a77 a77Var, boolean z) {
        TL_iv.RichMessage richMessage;
        if (a77Var != null && getParentActivity() != null) {
            ge2 ge2Var = this.xa;
            if (ge2Var != null && ge2Var.d()) {
                this.xa.setHiddenByScroll(true);
            }
            if (this.k0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.o0) {
                    aVar.o(true);
                    this.a0.P1();
                }
            }
            TLRPC.Message message = a77Var.k;
            if (message != null && (richMessage = message.rich_message) != null) {
                nk9 nk9Var = new nk9(richMessage);
                nk9Var.K = this;
                nk9Var.r = a77Var;
                presentFragment(nk9Var);
                return;
            }
            this.X1.getAdapter().g0 = false;
            this.a0.setVisibility(0);
            Zb(true, null, a77Var, null, null, true, 0, null, false, 0L, null, true);
            Oc(false);
            if (!z) {
                Y4();
            } else {
                this.y5 = k97.b(a77Var.k.suggested_post);
            }
            this.a0.G1(false, false, true);
            fd(0, true);
            Fd(false);
            if (!z && !a77Var.r1 && !a77.a4(a77Var.k) && this.g4 != 9) {
                TLRPC.TL_messages_getMessageEditData tL_messages_getMessageEditData = new TLRPC.TL_messages_getMessageEditData();
                tL_messages_getMessageEditData.peer = getMessagesController().j1(this.l6);
                tL_messages_getMessageEditData.id = a77Var.e1();
                this.G5 = getConnectionsManager().sendRequest(tL_messages_getMessageEditData, new an1(this, (byte) 1));
                return;
            }
            pr1 pr1Var = this.a0;
            ex1 ex1Var = pr1Var.u2;
            if (ex1Var != null) {
                ex1Var.setEnabled(true);
                pr1Var.u2.h(false);
            }
        }
    }

    public final void Bd() {
        sq1 sq1Var;
        sq1 sq1Var2;
        if (jfc.w(this.f) && (sq1Var2 = this.p1) != null) {
            sq1Var2.getAvatarImageView().setVisibility(0);
            this.p1.b();
        } else if (this.r4 != null && (sq1Var = this.p1) != null) {
            sq1Var.getAvatarImageView().setVisibility(0);
            up4.q(this.p1.getAvatarImageView(), this.r4, true, true, this.Da);
        }
    }

    @Override
    public final rqa C() {
        return this.m1;
    }

    public final void C4(defpackage.a77 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.C4(a77, boolean, boolean):void");
    }

    public final void C5() {
        int i;
        cv1 cv1Var = this.Ca;
        if (cv1Var != null) {
            cv1Var.C5();
        }
        int M = hl.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hl.m + ((int) r7(hl.M(7.0f)));
        bs1 bs1Var = this.D1;
        if (bs1Var != null) {
            i = hl.M(bs1Var.F * 35.0f);
        } else {
            i = 0;
        }
        int M2 = hl.M(T6() * 43.0f) + M + i;
        int M3 = hl.M(60.0f) + ((int) this.w.d());
        fu fuVar = this.a4;
        if (fuVar != null) {
            fuVar.setPadding(0, M2, 0, M3);
        }
        yg5 yg5Var = this.I1;
        if (yg5Var != null) {
            yg5Var.e.setPadding(0, M2, 0, M3);
            yg5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        zc zcVar = this.Z3;
        if (zcVar != null) {
            mz1 mz1Var = (mz1) zcVar.b;
            mz1Var.setFadeZoneTop(M2);
            mz1Var.setFadeZoneBottom(M3);
        }
        ul4 ul4Var = this.r2;
        if (ul4Var != null) {
            ul4Var.setTranslationY(M2);
        }
        u6b u6bVar = this.s2;
        if (u6bVar != null) {
            u6bVar.a.setTranslationY(((M2 - M3) / 2.0f) + hl.M(32.0f));
        }
    }

    public final void C6() {
        c77 c77Var;
        k97 k97Var = this.y5;
        if (k97Var != null) {
            ec(k97Var);
            return;
        }
        TLRPC.WebPage webPage = this.Y5;
        if (webPage != null) {
            fc(true, webPage, false);
            return;
        }
        ru1 ru1Var = this.D5;
        a77 a77Var = this.F5;
        if (ru1Var != null) {
            dc(a77Var, ru1Var);
        } else if (a77Var != null && a77Var != this.m4) {
            cc(a77Var);
        } else {
            e77 e77Var = this.x5;
            if (e77Var != null && (c77Var = e77Var.b) != null) {
                bc(c77Var.e);
                return;
            }
            a77 a77Var2 = this.H5;
            if (a77Var2 != null) {
                Zb(true, null, a77Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                fc(false, null, true);
            }
        }
    }

    public final void C7(boolean z) {
        ac(false, null, null, null, true, 0, null, false, 0L, z);
    }

    public final void C8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                tL_messages_getHistory.peer = getMessagesController().j1(this.l6);
                tL_messages_getHistory.offset_date = this.O7 + 86400;
                tL_messages_getHistory.limit = 1;
                getConnectionsManager().sendRequest(tL_messages_getHistory, new ql(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(xd6.M0(2131747915, null));
        }
    }

    public final void C9() {
        this.Aa = null;
        this.A0.setOnInterceptTouchListener(null);
        Hb(this.m1, true);
        kf2.e(this.currentAccount).a.clear();
    }

    public final void Ca(jw5 jw5Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) jw5Var.F;
        xc2 xc2Var = new xc2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new vz6(this, jw5Var, (byte) 13), getResourceProvider());
        xc2Var.e(this.l6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(xc2Var.f);
        jw5Var.y0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final ef2 Cb(a77 a77Var) {
        if (a77Var != null && !a77Var.N3() && a77Var.k4() && a77Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(a77Var.e1(), this.l6);
            a77Var.I0 = true;
            if (a77Var.O3() || (!a77Var.f4() && !a77Var.R4())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(a77Var);
                ad(arrayList, true);
            }
            return new ef2(this, T, a77Var, (byte) 14);
        }
        return null;
    }

    public final void Cc() {
        uk4 uk4Var = this.L9;
        if (uk4Var != null && !uk4Var.c) {
            uk4Var.c(false);
            try {
                this.L9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Cd() {
        boolean z;
        int i;
        float f;
        org.telegram.ui.ActionBar.a aVar;
        if (this.m0 == null) {
            return;
        }
        int i2 = 0;
        if (j8() && !this.r0 && ((aVar = this.actionBar) == null || !aVar.y())) {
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
                i2 = hl.M(48.0f);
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
        td();
    }

    @Override
    public final List D() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (gd2.T(this.e)) {
            arrayList.add(new em4(xd6.M0(2131751569, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = xd6.M0(2131751566, null);
                } else {
                    M0 = xd6.M0(2131751567, null);
                }
            } else {
                M0 = xd6.M0(2131751568, null);
            }
            arrayList.add(new em4(xd6.a0(null, null, 2131751565, M0), new in1(this, (byte) 2)));
            arrayList.add(new em4(xd6.M0(2131751564, null), new in1(this, (byte) 3)));
        }
        if (this.f == null) {
            arrayList.add(new em4(xd6.M0(2131751574, null)));
            arrayList.add(new em4(xd6.M0(2131751573, null), 0.0f, 255.0f, new qm("", (byte) 6)));
            arrayList.add(new em4(xd6.M0(2131751572, null), 1.0f, 10.0f, new v10(this)));
        }
        return arrayList;
    }

    public final void D4() {
        this.y5 = null;
        if (this.s4 == 0 || this.x4) {
            if (this.x4) {
                this.F5 = this.m4;
            } else {
                this.F5 = null;
            }
            this.D5 = null;
            pr1 pr1Var = this.a0;
            if (pr1Var != null) {
                pr1Var.Y1(null, null, null);
            }
        }
        C7(false);
        if (this.g4 == 0) {
            getMediaDataController().F(this.l6, this.s4, true);
        }
    }

    public final void D5() {
        int i;
        float f = (1.0f - this.yd.e) * (1.0f - this.wd.e);
        this.y1.setTranslationX((1.0f - f) * hl.M(80.0f));
        this.y1.setAlpha(f);
        yz1 yz1Var = this.y1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        yz1Var.setVisibility(i);
    }

    public final void D7(boolean z) {
        if (this.m3.getTag() != null && !this.s3) {
            if (!this.y3 || this.u3) {
                this.m3.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.v3 = animatorSet;
                    animatorSet.setDuration(150L);
                    this.v3.playTogether(ObjectAnimator.ofFloat(this.m3, View.ALPHA, 0.0f));
                    this.v3.addListener(new bq1(this, (byte) 5));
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

    public final vc2 D8(Context context) {
        xc2 xc2Var = new xc2(context, this.currentAccount, this.j0.getPopupLayout().getSwipeBack(), false, new vq1(this), getResourceProvider());
        this.x1 = xc2Var;
        xc2Var.e(this.l6, c(), null);
        return this.x1.f;
    }

    public final void D9() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = ef7.s1(this.currentAccount).X3;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = g11.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    gl1 gl1Var = new gl1(this, (byte) 10);
                    gl1 gl1Var2 = new gl1(this, (byte) 11);
                    Pattern pattern = jj.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String w2 = hl.w2(null, 2131624038);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new yi((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(ekb.e(hl.M(320.0f), hl.M(127.17949f), w2)));
                    frameLayout.addView(view, rwe.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    id idVar = alertDialog$Builder.a;
                    idVar.W = frameLayout;
                    idVar.P0 = 0.3974359f;
                    idVar.S = xd6.M0(2131749327, null);
                    idVar.U = hl.T2(xd6.M0(2131749328, null));
                    alertDialog$Builder.j(xd6.M0(2131749329, null), gl1Var);
                    alertDialog$Builder.g(xd6.M0(2131752562, null), gl1Var2);
                    showDialog(idVar);
                }
            }
        }
    }

    public final void Da(long j) {
        int i = 0;
        if (j < 0) {
            if (j == a()) {
                this.p1.e(true, false);
            } else if (getMessagesController().n2(j)) {
                showDialog(new hp2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new cv1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.p1.e(true, false);
                return;
            }
            e e0 = rr0.e0(this.currentAccount, j);
            if (e0 != null) {
                presentFragment(e0);
                return;
            }
            Bundle k = uv6.k(j, "user_id");
            if (this.h != null && j == this.f.id) {
                k.putLong("dialog_id", this.l6);
            }
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            TLRPC.User user = this.f;
            if (user != null && user.id == j) {
                i = 1;
            }
            profileActivity.x3(i);
            presentFragment(profileActivity);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", j);
            bundle2.putBoolean("my_profile", true);
            presentFragment(new ProfileActivity(bundle2, null));
        }
    }

    public final hm1 Db(a77 a77Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (a77Var != null && !a77Var.N3() && a77Var.k4()) {
            TLRPC.Message message = a77Var.k;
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
                        getMessagesController().x3(this.l6, i2, a77Var.k.random_id);
                        return null;
                    }
                    getMessagesController().y3(this.l6, a77Var.e1(), null, i2, 0L, z2);
                    return null;
                }
                return new hm1(this, a77Var, (byte) 7);
            }
        }
        return null;
    }

    public final void Dc() {
        long j;
        my myVar = this.n8;
        if (myVar != null) {
            hl.r(myVar);
        }
        my myVar2 = new my(this, (byte) 5);
        this.n8 = myVar2;
        if (this.i8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        hl.e3(myVar2, j);
    }

    public final void Dd() {
        int i;
        p7 p7Var = this.o0;
        if (p7Var == null) {
            return;
        }
        if (getMessagesController().j4.y(a()) && getMessagesController().j4.s(a())) {
            i = 0;
        } else {
            i = 8;
        }
        p7Var.e(i);
    }

    @Override
    public final boolean E() {
        return false;
    }

    public final void E4(a77 a77Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
        String M0 = xd6.M0(2131689472, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
        if (a77Var.D == 3) {
            idVar.U = xd6.M0(2131747901, null);
        } else {
            idVar.U = xd6.a0("NoHandleAppInstalled", null, 2131747928, a77Var.F0().mime_type);
        }
        showDialog(idVar);
    }

    public final void E5() {
        cv1 cv1Var = this.Ca;
        if (cv1Var != null) {
            cv1Var.E5();
        }
        float f = 0.0f;
        if (!this.ob) {
            f = hl.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float r7 = r7(hl.M(7.0f)) + f;
        if (this.g2 != null) {
            r7 += s7(f5c.a);
        }
        if (this.D1 != null) {
            r7 += hl.M(35.0f) * this.D1.F;
        }
        this.Z.setFadeZoneTop((int) ((T6() * hl.M(43.0f)) + r7));
    }

    public final void E6(CharSequence charSequence, ArrayList arrayList) {
        if (this.H5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            a77 a77Var = this.H5;
            if (!isEmpty) {
                a77Var.y1 = charSequence;
                a77Var.z1 = arrayList;
            } else if (a77Var.F3()) {
                a77 a77Var2 = this.H5;
                a77Var2.y1 = "";
                a77Var2.z1 = new ArrayList();
            } else {
                pr1 pr1Var = this.a0;
                if (pr1Var != null) {
                    this.H5.y1 = pr1Var.getFieldText();
                    a77 a77Var3 = this.H5;
                    if (a77Var3.y1 == null && !TextUtils.isEmpty(a77Var3.k.message)) {
                        this.H5.y1 = "";
                    }
                }
            }
        }
    }

    public final void E7(boolean z) {
        if (this.n3.getTag() != null && !this.t3) {
            if (!this.z3 || this.u3) {
                this.n3.setTag(null);
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x3, 0.0f);
                    this.w3 = ofFloat;
                    ofFloat.setDuration(150L);
                    this.w3.addUpdateListener(new sl1(this, (byte) 0));
                    this.w3.addListener(new bq1(this, (byte) 7));
                    this.w3.setStartDelay(this.p3);
                    this.w3.start();
                } else {
                    ValueAnimator valueAnimator = this.w3;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.w3 = null;
                    }
                    this.x3 = 0.0f;
                    Sc();
                }
                this.p3 = (short) 500;
            }
        }
    }

    public final void E8() {
        if (ef7.s1(this.currentAccount).p2(this.l6, c(), null)) {
            xd(true);
            hl.e3(new bp1(this, (byte) 4), 150L);
            this.j0.U(null, null);
            if (getParentActivity() != null) {
                e31.z(this, 4, 0, this.Da).j();
                return;
            }
            return;
        }
        View view = this.t1.j;
        if (view instanceof a8) {
            ((a8) view).b();
        }
    }

    public final void E9(TLRPC.TL_game tL_game, a77 a77Var, String str, long j) {
        nc(tL_game, a77Var, str, false, j);
        SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Ea(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = kba.q(1, str);
            PhotoViewer.r0().T1(null, this, this.Da);
            ArrayList arrayList = new ArrayList();
            uq6 uq6Var = new uq6(0, str, 0, true, 0, 0);
            uq6Var.a = charSequence;
            arrayList.add(uq6Var);
            if (PhotoViewer.r0().V0()) {
                PhotoViewer.r0().z(false, false);
            }
            PhotoViewer.r0().o1(arrayList, 0, 0, false, new ws1(this, q, arrayList), this);
            return;
        }
        E6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.l6;
        a77 a77Var = this.F5;
        a77 a77Var2 = this.m4;
        kba.a0(0, 0, j, 0L, 0L, i7(), accountInstance, this.D5, a77Var, a77Var2, this.H5, this.y5, W6(), null, null, str, null, null, null, null, true, false, false);
        D4();
    }

    public final void Eb(int i, ArrayList arrayList, boolean z) {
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
                    ed4.g(e, true);
                }
            }
            if (!g11.b) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(uri);
                arrayList4 = arrayList5;
            } else {
                String T0 = hl.T0(uri);
                if (T0 == null) {
                    String uri3 = uri.toString();
                    String q = MediaController.q(-1L, uri, "file");
                    if (q == null) {
                        Tb();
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
        F6();
        kba.U(i, this.l6, 0L, 0L, 0L, getAccountInstance(), this.D5, null, this.F5, this.m4, this.H5, null, null, W6(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        C7(false);
    }

    public final void Ec(int i) {
        int i2;
        boolean z;
        if (!this.ob && (i2 = i - this.D0.K) >= 0) {
            ArrayList arrayList = this.M6;
            if (i2 < arrayList.size()) {
                a77 a77Var = (a77) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.o6;
                if (sparseArrayArr[0].get(a77Var.e1(), null) == null && sparseArrayArr[1].get(a77Var.e1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (a77) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (a77) sparseArrayArr[1].valueAt(i4));
                }
                ra9 ra9Var = this.A0;
                ?? obj = new Object();
                obj.d = this;
                obj.b = z;
                obj.c = sparseArray;
                if (!ra9Var.c2) {
                    ra9Var.l2 = new int[2];
                    ra9Var.r1(ra9Var, true);
                    ra9Var.g2 = obj;
                    ra9Var.c2 = true;
                    ra9Var.f2 = i;
                    ra9Var.e2 = i;
                }
            }
        }
    }

    public final void Ed(ogc ogcVar) {
        int i;
        int i2;
        yq1 yq1Var = this.A0;
        if (yq1Var != null) {
            if (!this.R4 && this.c8 != null) {
                int childCount = yq1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i3);
                    if (childAt instanceof fc2) {
                        a77 messageObject = ((fc2) childAt).getMessageObject();
                        a77 a77Var = this.c8;
                        if (messageObject == a77Var) {
                            ArrayList arrayList = this.M6;
                            if (arrayList.indexOf(a77Var) >= 0) {
                                i = arrayList.indexOf(this.c8) + this.D0.K;
                                i2 = g7(childAt);
                            }
                        }
                    }
                    i3++;
                }
            }
            i = -1;
            i2 = 0;
            int childCount2 = this.A0.getChildCount();
            pr1 pr1Var = this.a0;
            if (pr1Var != null) {
                pr1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.A0.getChildAt(i4);
                if (childAt2 instanceof fc2) {
                    fc2 fc2Var = (fc2) childAt2;
                    a77 messageObject2 = fc2Var.getMessageObject();
                    if (((Boolean) ogcVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        fc2Var.z3(messageObject2, fc2Var.getCurrentMessagesGroup(), fc2Var.K2(), fc2Var.L2(), fc2Var.C2(), fc2Var.G2());
                        lt1 lt1Var = this.D0;
                        this.A0.getClass();
                        lt1Var.L(RecyclerView.S(fc2Var));
                    }
                }
            }
            if (i != -1) {
                this.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final void F(final uq6 uq6Var, final nic nicVar, final boolean z, final int i, final boolean z2, long j) {
        if (uq6Var == null) {
            return;
        }
        this.vd.a(false, true);
        a77 a77Var = this.H5;
        if (a77Var != null && a77Var.o5() && !gd2.z(this.currentAccount, 24, a77.B0(this.H5.k))) {
            k97 k97Var = this.y5;
            if (k97Var == null) {
                k97Var = k97.b(this.H5.k.suggested_post);
            }
            if (!e1b.R(this.currentAccount, k97Var.a)) {
                vc(k97Var);
                return;
            }
        }
        if (nicVar != null && nicVar.s) {
            jm1 jm1Var = new jm1(this, (byte) 16);
            this.I7 = jm1Var;
            hl.e3(jm1Var, 3000L);
        }
        E6(uq6Var.a, uq6Var.n);
        jj.Y(this.currentAccount, a(), 1, new ngc() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                cv1 cv1Var = cv1.this;
                a77 a77Var2 = cv1Var.H5;
                uq6 uq6Var2 = uq6Var;
                nic nicVar2 = nicVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (a77Var2 != null && a77Var2.o5()) {
                    k97 k97Var2 = cv1Var.y5;
                    if (k97Var2 == null) {
                        k97Var2 = k97.b(cv1Var.H5.k.suggested_post);
                    }
                    k97 k97Var3 = k97Var2;
                    if (uq6Var2.b) {
                        k5 accountInstance = cv1Var.getAccountInstance();
                        String str = uq6Var2.I;
                        String str2 = uq6Var2.g;
                        TLRPC.Photo photo = uq6Var2.e;
                        long j2 = cv1Var.l6;
                        a77 a77Var3 = cv1Var.H5;
                        a77 a77Var4 = cv1Var.m4;
                        ru1 ru1Var = cv1Var.D5;
                        ArrayList arrayList = uq6Var2.n;
                        int i3 = uq6Var2.x;
                        boolean z5 = uq6Var2.M;
                        CharSequence charSequence = uq6Var2.a;
                        kba.a0(i3, i2, j2, uq6Var2.y, l.longValue(), cv1Var.i7(), accountInstance, ru1Var, a77Var3, a77Var4, null, k97Var3, cv1Var.W6(), nicVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (uq6Var2.h != null) {
                        kba.Y(cv1Var.getAccountInstance(), uq6Var2.h, uq6Var2.c, null, cv1Var.l6, cv1Var.H5, cv1Var.m4, cv1Var.D5, uq6Var2.n, uq6Var2.r, null, uq6Var2.x, null, nicVar2, z3, i2, z4, uq6Var2.a, cv1Var.W6(), uq6Var2.y, l.longValue(), cv1Var.i7(), k97Var3);
                    } else if (uq6Var2.I != null) {
                        kba.Y(cv1Var.getAccountInstance(), uq6Var2.I, uq6Var2.c, null, cv1Var.l6, cv1Var.H5, cv1Var.m4, cv1Var.D5, uq6Var2.n, uq6Var2.r, null, uq6Var2.x, null, nicVar2, z3, i2, z4, uq6Var2.a, cv1Var.W6(), uq6Var2.y, l.longValue(), cv1Var.i7(), k97Var3);
                    }
                } else if (uq6Var2.b) {
                    k5 accountInstance2 = cv1Var.getAccountInstance();
                    String str3 = uq6Var2.I;
                    String str4 = uq6Var2.g;
                    TLRPC.Photo photo2 = uq6Var2.e;
                    long j3 = cv1Var.l6;
                    a77 a77Var5 = cv1Var.F5;
                    a77 a77Var6 = cv1Var.m4;
                    ru1 ru1Var2 = cv1Var.D5;
                    ArrayList arrayList2 = uq6Var2.n;
                    int i4 = uq6Var2.x;
                    a77 a77Var7 = cv1Var.H5;
                    boolean z6 = uq6Var2.M;
                    CharSequence charSequence2 = uq6Var2.a;
                    kba.a0(i4, i2, j3, uq6Var2.y, l.longValue(), cv1Var.i7(), accountInstance2, ru1Var2, a77Var5, a77Var6, a77Var7, cv1Var.y5, cv1Var.W6(), nicVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (uq6Var2.h != null) {
                    kba.Y(cv1Var.getAccountInstance(), uq6Var2.h, uq6Var2.c, null, cv1Var.l6, cv1Var.F5, cv1Var.m4, cv1Var.D5, uq6Var2.n, uq6Var2.r, null, uq6Var2.x, cv1Var.H5, nicVar2, z3, i2, z4, uq6Var2.a, cv1Var.W6(), uq6Var2.y, l.longValue(), cv1Var.i7(), cv1Var.y5);
                } else if (uq6Var2.I != null) {
                    kba.Y(cv1Var.getAccountInstance(), uq6Var2.I, uq6Var2.c, null, cv1Var.l6, cv1Var.F5, cv1Var.m4, cv1Var.D5, uq6Var2.n, uq6Var2.r, null, uq6Var2.x, cv1Var.H5, nicVar2, z3, i2, z4, uq6Var2.a, cv1Var.W6(), uq6Var2.y, l.longValue(), cv1Var.i7(), cv1Var.y5);
                }
                cv1Var.D4();
            }
        }, j);
    }

    public final void F4() {
        long j;
        jd2 jd2Var = this.oa;
        if (jd2Var != null) {
            if (this.x4) {
                if (jd2Var.I != null) {
                    if (getParentLayout() != null) {
                        fd0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.r4, this.l6, this.Ua, this.Ta);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.oa.I;
                    long j2 = this.l6;
                    int i = this.Ta;
                    int i2 = this.Ua;
                    if (getParentLayout() != null) {
                        fd0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.oa.a);
                    bundle.putInt("dialog_filter_id", this.oa.b);
                    bundle.putBoolean("pulled", true);
                    cv1 h = up4.h(this, -this.l6, this.oa.I, 0, bundle);
                    h.qa = true;
                    Ld = true;
                    presentFragment(h, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = jd2Var.H;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                A4();
                jd2 jd2Var2 = this.oa;
                TLRPC.Chat chat3 = jd2Var2.H;
                long j4 = jd2Var2.a0;
                int i3 = jd2Var2.a;
                int i4 = jd2Var2.b;
                if (getParentLayout() != null) {
                    fd0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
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
                ef7.s1(this.currentAccount).X3.edit().remove("diditem" + this.oa.a0).apply();
                cv1 cv1Var = new cv1(bundle2);
                ArrayList arrayList = this.Ub;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.Ub;
                    cv1Var.Ub = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                cv1Var.qa = true;
                Ld = true;
                presentFragment(cv1Var, true);
            }
        }
    }

    public final void F5() {
        if (this.b1 != null) {
            this.b1.setPadding(hl.M(7.0f) + ((int) ((1.0f - T6()) * (1.0f - this.yd.e) * m7())), hl.M(7.0f), hl.M(7.0f), hl.M(7.0f));
        }
    }

    public final void F6() {
        CharSequence charSequence;
        pr1 pr1Var = this.a0;
        if (pr1Var != null) {
            charSequence = pr1Var.getFieldText();
        } else {
            charSequence = null;
        }
        E6(charSequence, null);
    }

    public final void F7(boolean z) {
        if (!z) {
            ni5 ni5Var = this.B2;
            if (ni5Var != null) {
                ni5Var.f(true);
            }
            ni5 ni5Var2 = this.v2;
            if (ni5Var2 != null) {
                ni5Var2.f(true);
            }
            ni5 ni5Var3 = this.x2;
            if (ni5Var3 != null) {
                ni5Var3.f(true);
            }
        }
        ni5 ni5Var4 = this.A2;
        if (ni5Var4 != null) {
            ni5Var4.f(true);
        }
        ni5 ni5Var5 = this.z2;
        if (ni5Var5 != null) {
            ni5Var5.f(true);
        }
        ni5 ni5Var6 = this.I2;
        if (ni5Var6 != null) {
            ni5Var6.f(true);
        }
        ni5 ni5Var7 = this.J2;
        if (ni5Var7 != null) {
            ni5Var7.f(true);
        }
        ni5 ni5Var8 = this.C2;
        if (ni5Var8 != null) {
            ni5Var8.f(true);
        }
        ni5 ni5Var9 = this.D2;
        if (ni5Var9 != null) {
            ni5Var9.f(true);
        }
        arc arcVar = this.K2;
        if (arcVar != null) {
            arcVar.f(true);
        }
        ni5 ni5Var10 = this.Y0;
        if (ni5Var10 != null) {
            ni5Var10.f(true);
        }
        ni5 ni5Var11 = this.a1;
        if (ni5Var11 != null) {
            ni5Var11.f(true);
        }
        ni5 ni5Var12 = this.Z0;
        if (ni5Var12 != null) {
            ni5Var12.f(true);
        }
    }

    public final void F8() {
        if (this.m3.getAlpha() != 0.0f && !this.actionBar.y() && !a8()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.m3.getCustomDate() * 1000);
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            calendar.clear();
            calendar.set(i, i2, i3);
            k8((int) (calendar.getTime().getTime() / 1000));
        }
    }

    public final void F9(int i) {
        this.actionBar.getActionBarMenuOnItemClick().b(i);
    }

    public final void Fa() {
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

    public final void Fb(a77 a77Var, fc2 fc2Var, int i, boolean z) {
        boolean z2;
        v67 t7 = t7(a77Var);
        boolean z3 = false;
        if (t7 != null) {
            ArrayList arrayList = t7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.o6[i].indexOfKey(((a77) arrayList.get(i2)).e1()) < 0) {
                        break;
                    }
                    i2++;
                } else {
                    t7 = null;
                    break;
                }
            }
        }
        if (t7 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        fc2Var.setDrawSelectionBackground(z2);
        if (t7 == null) {
            z3 = true;
        }
        fc2Var.o3(true, z3, z);
    }

    public final void Fc() {
        hl.e0(this.A0, new sa((byte) 2, this, Q7()));
    }

    public final void Fd(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Fd(boolean):void");
    }

    public final void G4(boolean z, boolean z2) {
        long j;
        TLRPC.DraftMessage T;
        Long l;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j2;
        a77 a77Var;
        TLRPC.TL_forumTopic f;
        TLRPC.Message message2;
        a77 a77Var2;
        String str;
        int Y;
        TLRPC.SuggestedPost suggestedPost;
        long j3;
        int i;
        long j4;
        Paint.FontMetricsInt fontMetricsInt;
        hm hmVar;
        TLRPC.InputReplyTo inputReplyTo;
        long j5;
        TLRPC.Message message3;
        Pair pair;
        Long l2;
        TLRPC.DraftMessage draftMessage;
        if (this.a0 != null) {
            int i2 = this.g4;
            int i3 = 8;
            if (i2 == 0 || i2 == 8 || (i2 == 3 && getUserConfig().e() == d7())) {
                long j6 = 0;
                if (this.g4 == 8) {
                    if (gd2.p0(this.e)) {
                        if (this.s4 == 0 && gd2.A(this.currentAccount, this.e, 24)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                ru1 ru1Var = null;
                ru1 ru1Var2 = null;
                ru1Var = null;
                ru1Var = null;
                ru1Var = null;
                if (T7()) {
                    ik6 ik6Var = (ik6) getMediaDataController().u1.f(this.l6);
                    if (ik6Var != null && ik6Var.m() > 0) {
                        pair = new Pair(Long.valueOf(ik6Var.j(0)), ik6Var.n(0));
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
                    qu6 mediaDataController = getMediaDataController();
                    long j7 = this.l6;
                    if (this.g4 == 3) {
                        j = 0;
                    } else {
                        j = this.s4;
                    }
                    T = mediaDataController.T(j7, j);
                    l = null;
                }
                pr1 pr1Var = this.a0;
                if (T != null) {
                    richMessage = T.rich_message;
                } else {
                    richMessage = null;
                }
                pr1Var.setRichDraftPreview(richMessage);
                lu6 U = qu6.d0(this.currentAccount).U(this.l6, c());
                if (T != null && (inputReplyTo = T.reply_to) != null && inputReplyTo.reply_to_msg_id != 0) {
                    qu6 mediaDataController2 = getMediaDataController();
                    long j8 = this.l6;
                    if (l != null) {
                        j5 = l.longValue();
                    } else {
                        j5 = this.s4;
                    }
                    ik6 ik6Var2 = (ik6) mediaDataController2.v1.f(j8);
                    if (ik6Var2 == null) {
                        message3 = null;
                    } else {
                        message3 = (TLRPC.Message) ik6Var2.f(j5);
                    }
                    message = message3;
                } else {
                    message = null;
                }
                if ((!z2 || T == null) && this.a0.getFieldText() != null && (this.g4 != 0 || getUserConfig().e() != a() || T == null || this.Xc >= T.date)) {
                    if (z && T == null) {
                        this.a0.setFieldText("");
                        this.a0.setEffectId(0L);
                        C7(true);
                    }
                } else if (U != null) {
                    this.a0.setVoiceDraft(U);
                } else if (T != null) {
                    this.Xc = T.date;
                    pr1 pr1Var2 = this.a0;
                    pr1Var2.M3 = null;
                    pr1Var2.N3 = !T.no_webpage;
                    boolean isEmpty = T.entities.isEmpty();
                    ?? r11 = T.message;
                    if (!isEmpty) {
                        r11 = SpannableStringBuilder.valueOf(r11);
                        Collections.sort(T.entities, qu6.g2);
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
                                            qqb qqbVar = new qqb(obj, 0);
                                            int i5 = messageEntity.offset;
                                            qu6.f(qqbVar, i5, messageEntity.length + i5, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                            ?? obj2 = new Object();
                                            obj2.a |= 2;
                                            qqb qqbVar2 = new qqb(obj2, 0);
                                            int i6 = messageEntity.offset;
                                            qu6.f(qqbVar2, i6, messageEntity.length + i6, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                            ?? obj3 = new Object();
                                            obj3.a |= i;
                                            qqb qqbVar3 = new qqb(obj3, 0);
                                            int i7 = messageEntity.offset;
                                            qu6.f(qqbVar3, i7, messageEntity.length + i7, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                            ?? obj4 = new Object();
                                            obj4.a |= 16;
                                            qqb qqbVar4 = new qqb(obj4, 0);
                                            int i8 = messageEntity.offset;
                                            qu6.f(qqbVar4, i8, messageEntity.length + i8, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                            gcc gccVar = new gcc(messageEntity.url, null);
                                            int i9 = messageEntity.offset;
                                            r11.setSpan(gccVar, i9, messageEntity.length + i9, 33);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                            ?? obj5 = new Object();
                                            obj5.a |= 256;
                                            qqb qqbVar5 = new qqb(obj5, 0);
                                            int i10 = messageEntity.offset;
                                            qu6.f(qqbVar5, i10, messageEntity.length + i10, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
                                            int i11 = messageEntity.offset;
                                            f59.e(r11, i11, messageEntity.length + i11, messageEntity.collapsed);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                            try {
                                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                                            } catch (Exception e) {
                                                ed4.g(e, false);
                                                fontMetricsInt = null;
                                            }
                                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                            if (tL_messageEntityCustomEmoji.document != null) {
                                                hmVar = new hm(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                            } else {
                                                hmVar = new hm(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                            }
                                            int i12 = messageEntity.offset;
                                            r11.setSpan(hmVar, i12, messageEntity.length + i12, 33);
                                        }
                                    } else {
                                        ?? obj6 = new Object();
                                        obj6.a |= 4;
                                        qqb qqbVar6 = new qqb(obj6, 0);
                                        int i13 = messageEntity.offset;
                                        qu6.f(qqbVar6, i13, messageEntity.length + i13, r11, true);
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
                            hcc hccVar = new hcc(String.valueOf(j4), 3, null);
                            int i14 = messageEntity.offset;
                            r11.setSpan(hccVar, i14, messageEntity.length + i14, 33);
                            i4++;
                            i3 = i;
                            j6 = j3;
                        }
                    }
                    j2 = j6;
                    this.a0.Q1(r11, true);
                    if (getArguments().getBoolean("hasUrl", false)) {
                        this.a0.setSelection(T.message.indexOf(10) + 1);
                        hl.e3(new bp1(this, (byte) 1), 700L);
                    }
                    this.a0.setEffectId(T.effect);
                    if (T != null && (suggestedPost = T.suggested_post) != null) {
                        k97 b = k97.b(suggestedPost);
                        this.y5 = b;
                        ec(b);
                    }
                    a77Var = this.F5;
                    if (a77Var != null || this.m4 == a77Var) {
                        if (message == null && ((a77Var2 = this.m4) == null || a77Var2.e1() != message.id)) {
                            a77 a77Var3 = new a77(this.currentAccount, message, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.F5 = a77Var3;
                            TLRPC.InputReplyTo inputReplyTo2 = T.reply_to;
                            if (inputReplyTo2 != null) {
                                int i15 = inputReplyTo2.flags;
                                if ((i15 & 4) != 0 || inputReplyTo2.quote_rich != null) {
                                    ArrayList<TL_iv.RichText> arrayList = inputReplyTo2.quote_rich;
                                    int i16 = -1;
                                    if (arrayList != null) {
                                        int i17 = inputReplyTo2.quote_offset;
                                        if (!arrayList.isEmpty()) {
                                            a77.B0(a77Var3.k);
                                            ?? obj7 = new Object();
                                            obj7.a = a77Var3;
                                            obj7.b = -1;
                                            obj7.c = -1;
                                            obj7.d = -1;
                                            obj7.m = true;
                                            obj7.e(i17, arrayList);
                                            ru1Var2 = obj7;
                                        }
                                        this.D5 = ru1Var2;
                                    } else {
                                        String str2 = inputReplyTo2.quote_text;
                                        if ((i15 & 16) != 0) {
                                            i16 = inputReplyTo2.quote_offset;
                                        }
                                        TLRPC.Message message4 = a77Var3.k;
                                        if (message4 != null && (str = message4.message) != null && str2 != null && (Y = a77.Y(i16, str, str2)) >= 0) {
                                            a77.B0(a77Var3.k);
                                            ru1Var = new ru1(Y, str2.length() + Y, a77Var3);
                                        }
                                        this.D5 = ru1Var;
                                    }
                                }
                            }
                            g5(false);
                            ru1 ru1Var3 = this.D5;
                            a77 a77Var4 = this.F5;
                            if (ru1Var3 != null) {
                                dc(a77Var4, ru1Var3);
                            } else {
                                cc(a77Var4);
                            }
                            Oc(false);
                            return;
                        } else if (l == null && l.longValue() != j2 && this.e != null && (f = getMessagesController().h4.f(this.e.id, l.longValue())) != null && (message2 = f.topicStartMessage) != null) {
                            a77 a77Var5 = new a77(this.currentAccount, message2, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.F5 = a77Var5;
                            a77Var5.j1 = f;
                            cc(a77Var5);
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
                    k97 b2 = k97.b(suggestedPost);
                    this.y5 = b2;
                    ec(b2);
                }
                a77Var = this.F5;
                if (a77Var != null) {
                }
                if (message == null) {
                }
                if (l == null) {
                }
            }
        }
    }

    public final void G5() {
        float f = this.V9;
        bs1 bs1Var = this.D1;
        if (bs1Var != null) {
            bs1Var.setTranslationY(f);
            f += hl.M(35.0f) * this.D1.F;
        }
        mr1 mr1Var = this.E1;
        if (mr1Var != null) {
            mr1Var.setTranslationY(f);
        }
        float T6 = (T6() * hl.M(43.0f)) + f;
        j5c j5cVar = this.g2;
        f5c f5cVar = f5c.a;
        if (j5cVar != null) {
            j5cVar.setSideMenuBackgroundMarginTop((T6() * r7(hl.M(7.0f))) + T6);
            float s7 = s7(f5cVar);
            float a = ope.a(this.yd.e);
            float T62 = T6();
            T6 += ope.a(Math.min(xxe.a(ope.a(a), 0.0f, 1.0f), xxe.a(ope.a(T62), 0.0f, 1.0f))) * s7;
        }
        zz1 zz1Var = this.b1;
        if (zz1Var != null) {
            zz1Var.setTranslationY((T6 - hl.M(5.0f)) - (T6() * s7(f5cVar)));
        }
    }

    public final void G6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.s8 != null && !gd2.r0(chat) && !this.e.creator) {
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

    public final void G7() {
        ValueAnimator valueAnimator = this.Vb;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        fl1 fl1Var = this.o3;
        if (fl1Var != null && fl1Var.getTag() != null) {
            this.o3.setTag(null);
            fl1 fl1Var2 = this.o3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new ol1(this, fl1Var2, (byte) 1));
            ofFloat.addListener(new v5(this, fl1Var2, (byte) 7));
            ofFloat.setDuration(150L);
            this.Vb = ofFloat;
            ofFloat.start();
        }
    }

    public final void G8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        kba.B(this.currentAccount).t0(tL_document, str, this.l6, this.F5, this.m4, null, this.D5, null, z, i, 0, false, obj, W6(), 0L, i7(), this.y5);
    }

    public final void G9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.l6;
        av1 av1Var = this.Da;
        int i4 = ga2.M;
        nx0 nx0Var = new nx0(1, (trb) av1Var, (Context) parentActivity, false);
        nx0Var.L(xrb.h5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624078, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = hl.M(80.0f);
        int i5 = xrb.Fi;
        ShapeDrawable K = xrb.K(M, xrb.v0(i5, av1Var));
        rsb M2 = vsb.M(i5);
        imageView.setBackground(K);
        vsb.j(imageView, K, M2, null, av1Var);
        linearLayout.addView((View) imageView, rwe.t(80, 80, 1, 0, 16, 0, 16));
        boolean M3 = ef7.s1(i3).M3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        int i6 = xrb.j5;
        vsb.X(textView, i6, av1Var);
        textView.setTextSize(1, 20.0f);
        if (M3) {
            i = 2131746757;
        } else {
            i = 2131746758;
        }
        textView.setText(xd6.M0(i, null));
        linearLayout.addView(textView, rwe.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        vsb.X(textView2, i6, av1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = jfc.k(ef7.s1(i3).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (M3) {
            i2 = 2131746755;
        } else {
            i2 = 2131746756;
        }
        jl9.q(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, rwe.t(-1, -2, 1, 12, 9, 12, 19));
        if (!M3) {
            zn8 zn8Var = new zn8(av1Var, parentActivity, true);
            zn8Var.setOnClickListener(new rg(nx0Var, (byte) 4));
            zn8Var.c(xd6.M0(2131746759, null), false, false);
            linearLayout.addView(zn8Var, rwe.t(-1, 48, 1, 0, 0, 0, 4));
        }
        nx0Var.O = linearLayout;
        nx0Var.show();
    }

    public final void Ga(long j, boolean z) {
        if (this.g2 != null && jfc.w(this.f)) {
            this.g2.setAllTopicsHidden(true);
        }
        this.e6.put(j, 1);
        h6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 0, new nn1(this, j, z), new xn0(this, j, (byte) 2));
        this.D0.J(false);
    }

    public final void Gb(TLRPC.ChatTheme chatTheme) {
        boolean z;
        boolean z2;
        if (this.Da != null && this.Ba == null) {
            atb c = atb.c(chatTheme);
            kf2 e = kf2.e(this.currentAccount);
            e.q(this.l6, atb.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                qz3 g = e.g(c);
                if (g == null) {
                    g = new qz3(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.k();
                    g.m(this.currentAccount);
                }
                qz3 qz3Var = g;
                av1 av1Var = this.Da;
                TLRPC.WallPaper wallPaper = av1Var.g;
                if (this.h6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                av1Var.q(qz3Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                gl1 gl1Var = new gl1(this, (byte) 20);
                String str = c.b;
                if (c.b()) {
                    gl1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    qz3 qz3Var2 = (qz3) e.e.get(str);
                    if (qz3Var2 != null) {
                        qz3Var2.k();
                        gl1Var.onComplete(qz3Var2);
                    } else {
                        gl1Var.onComplete(null);
                    }
                } else {
                    e.o(new if2(c, gl1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.l6);
            av1 av1Var2 = this.Da;
            qz3 qz3Var3 = av1Var2.f;
            if (this.h6 != 0) {
                z = true;
            } else {
                z = false;
            }
            av1Var2.q(qz3Var3, c2, z, null, false);
        }
    }

    public final void Gc(boolean z) {
        if (!getMessagesController().p2(this.l6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.l6, c(), true);
                return;
            }
            nx0 C = jj.C(this.l6, c(), this.Da, this);
            boolean W7 = W7();
            C.i0 = W7;
            C.n = W7;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.l6, c(), false);
        if (!z) {
            e31.z(this, 4, 0, this.Da).j();
        }
    }

    public final boolean H4() {
        if (!gd2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!jfc.w(user) || !user.bot_forum_sidebar) {
                if (!jfc.w(this.f) && !gd2.a(this.e)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void H5() {
        ArrayList arrayList;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i;
        a77 a77Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.N6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            ik6 ik6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= size) {
                    break;
                }
                a77 a77Var2 = (a77) sparseArray.valueAt(i3);
                if (a77Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(a77Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = a77Var2.C.k.fwd_from) != null && a77.B1(messageFwdHeader.saved_from_peer) == this.l6 && (i = a77Var2.C.k.fwd_from.channel_post) != 0 && (a77Var = (a77) this.G6[i2].get(i)) != null && (messageReplies = a77Var.k.replies) != null) {
                        messageReplies.replies++;
                        a77Var.k1 = true;
                        TLRPC.Message message = a77Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (a77.B1(a77Var.k.replies.recent_repliers.get(i4)) == a77.B1(peer)) {
                                a77Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        a77Var.k.replies.recent_repliers.add(i2, peer);
                        if (!a77Var2.N3()) {
                            a77Var.k.replies.max_id = a77Var2.e1();
                        }
                        uh7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int e1 = a77Var.e1();
                        TLRPC.MessageReplies messageReplies2 = a77Var.k.replies;
                        messagesStorage.a.c(new pf7(messagesStorage, e1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (a77Var.z2()) {
                            v67 v67Var = (v67) this.P6.f(a77Var.c1());
                            if (v67Var != null) {
                                ArrayList arrayList4 = v67Var.d;
                                if (ik6Var == null) {
                                    ik6Var = new ik6();
                                }
                                ik6Var.k(v67Var.a, v67Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((a77) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.D0 != null && (indexOf = arrayList.indexOf(a77Var)) >= 0) {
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
                if (ik6Var != null) {
                    int m = ik6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        v67 v67Var2 = (v67) ik6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((a77) b00.g(1, v67Var2.d));
                        if (indexOf2 >= 0) {
                            lt1 lt1Var = this.D0;
                            if (!lt1Var.O) {
                                lt1Var.l(indexOf2 + lt1Var.K, v67Var2.d.size());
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

    public final void H6(defpackage.a77 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.H6(a77, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final boolean H7(boolean z) {
        os1 os1Var;
        os1 os1Var2 = this.M2;
        if (os1Var2 == null || os1Var2.getTag() != null) {
            return false;
        }
        zz1 zz1Var = this.b1;
        if (zz1Var != null && (os1Var = this.M2) != null) {
            zz1Var.j(os1Var, false, z);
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

    public final void H8(int i, View view) {
        hm hmVar;
        TLRPC.User user;
        char c;
        sr1 sr1Var;
        sr1 sr1Var2;
        if (i != 0) {
            x37 adapter = this.X1.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.X1.getAdapter().J(i2);
            int i3 = this.X1.getAdapter().Y;
            int i4 = this.X1.getAdapter().Z;
            if (this.X1.getAdapter().G != null && i2 == 1) {
                this.a0.y1(i3, i4, this.X1.getAdapter().G + "@" + gd2.K(this.e, false) + " ", false);
            } else if (this.X1.getAdapter().G != null && i2 == 0) {
                this.a0.y1(i3, i4, b00.k(new StringBuilder(), this.X1.getAdapter().G, " "), false);
            } else if (J instanceof o49) {
                if (!getUserConfig().p()) {
                    showDialog(new io8(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                o49 o49Var = (o49) J;
                jj.X(this.currentAccount, this.l6, Math.max(1, o49Var.a()), new y0(this, o49Var, (byte) 17));
            } else {
                w67 w67Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.g4 != 0 || !p5(view)) {
                        if (view instanceof p6b) {
                            w67Var = ((p6b) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        jj.X(this.currentAccount, a(), 1, new hu0(this, tL_document, a77.U(tL_document), this.X1.getAdapter().L(i2), w67Var, (byte) 4));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.C3 && (sr1Var2 = this.g3) != null && sr1Var2.getVisibility() == 0) {
                        ub(chat, null);
                        return;
                    }
                    String K = gd2.K(chat, false);
                    if (K != null) {
                        this.a0.y1(i3, i4, uv6.o("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.C3 && (sr1Var = this.g3) != null && sr1Var.getVisibility() == 0) {
                        ub(null, user2);
                    } else if (jfc.p(user2) != null) {
                        this.a0.y1(i3, i4, "@" + jfc.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(se4.p(jfc.k(user2, false), " "));
                        spannableString.setSpan(new hcc(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.a0.y1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof u37) {
                    if (this.X1.getAdapter().K != null && this.g4 != 1) {
                        u37 u37Var = (u37) J;
                        iba b = iba.b(u37Var.a, this.l6, this.F5, this.m4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = W6();
                        b.X = u37Var.b;
                        b.R = i7();
                        b.T = this.y5;
                        getSendMessagesHelper().q0(b);
                        this.a0.setFieldText("");
                        C7(false);
                    }
                } else if (J instanceof String) {
                    if (this.X1.getAdapter().K != null) {
                        if (this.g4 == 1) {
                            jj.J(getParentActivity(), this.l6, new i01(this, (String) J, (byte) 12), this.Da);
                            return;
                        } else if (!p5(view)) {
                            jj.X(this.currentAccount, this.l6, 1, new y0(this, (String) J, (byte) 18));
                            return;
                        } else {
                            return;
                        }
                    }
                    this.a0.y1(i3, i4, J + " ", false);
                } else if (J instanceof TLRPC.BotInlineResult) {
                    if (this.a0.getFieldText() != null) {
                        if (this.g4 == 1 || !p5(view)) {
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
                                    String M0 = xd6.M0(2131745316, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M0;
                                    if (c == 1) {
                                        idVar.U = xd6.M0(2131750428, null);
                                    } else {
                                        idVar.U = xd6.M0(2131748849, null);
                                    }
                                    alertDialog$Builder.g(xd6.M0(2131747550, null), null);
                                    showDialog(idVar);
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
                            jj.X(this.currentAccount, a(), 1, new y0(this, botInlineResult, (byte) 19));
                        }
                    }
                } else if (J instanceof TLRPC.TL_inlineBotWebView) {
                    lj1 lj1Var = new lj1(this, (TLRPC.TL_inlineBotWebView) J, (byte) 7);
                    if (this.Yb) {
                        lj1Var.run();
                    } else {
                        t1d.a(getParentActivity(), new y0(this, lj1Var, (byte) 23), null);
                    }
                } else if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = (TLRPC.TL_inlineBotSwitchPM) J;
                    hr1 hr1Var = this.X1;
                    if (hr1Var != null && (user = hr1Var.getAdapter().x0) != null) {
                        this.a0.setFieldText("");
                        long j = this.l6;
                        if (j == user.id) {
                            this.y8 = j;
                            getMessagesController().M4(tL_inlineBotSwitchPM.start_param, this.f);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        bundle.putString("inline_query", tL_inlineBotSwitchPM.start_param);
                        bundle.putLong("inline_return", this.l6);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new cv1(bundle));
                        }
                    }
                } else if (J instanceof mu6) {
                    String str = ((mu6) J).a;
                    pr1 pr1Var = this.a0;
                    pr1Var.a0();
                    pr1Var.V0.d(str);
                    if (str != null) {
                        try {
                        } catch (Exception unused) {
                            this.a0.y1(i3, i4, str, true);
                        }
                        if (str.startsWith("animated_")) {
                            try {
                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                ed4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = wl.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(a77.U(e2));
                            if (e2 != null) {
                                hmVar = new hm(e2, fontMetricsInt);
                            } else {
                                hmVar = new hm(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(hmVar, 0, spannableString2.length(), 33);
                            this.a0.y1(i3, i4, spannableString2, false);
                            this.X1.o(false);
                        }
                    }
                    this.a0.y1(i3, i4, str, true);
                    this.X1.o(false);
                }
            }
        }
    }

    public final void H9(long j) {
        if (e1b.v(this.currentAccount, false).m().amount < j) {
            new x2b(getParentActivity(), getResourceProvider(), j, 13, ig3.s(a()), new in1(this, (byte) 0), a()).show();
        } else {
            new y2b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Ha() {
        if (this.V4.size() != 1 || this.n4 == null || ((Integer) this.V4.get(0)).intValue() != this.n4.e1()) {
            return false;
        }
        return true;
    }

    public final void Hb(View view, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Hb(viewGroup.getChildAt(i), z);
            }
        }
        if (view != this.A0 && view != this.m1) {
            view.setEnabled(z);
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
    public final void I(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        sb(i, i2, z, i3, z2, i4, null, null, null);
    }

    public final int I4(int i) {
        a77 messageObject;
        int i2;
        int height = this.A0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View X0 = this.A0.X0(i);
            if (X0 == null) {
                break;
            }
            if (X0 instanceof fc2) {
                fc2 fc2Var = (fc2) X0;
                messageObject = fc2Var.getMessageObject();
                i2 = fc2Var.getAdditionalPaddingHeight();
            } else if (X0 instanceof fl1) {
                messageObject = ((fl1) X0).getMessageObject();
                i2 = 0;
            } else {
                continue;
                i++;
            }
            if (messageObject != null) {
                long c1 = messageObject.c1();
                boolean N3 = messageObject.N3();
                if (j != 0 && j != c1) {
                    break;
                }
                height = Math.min(height, X0.getTop());
                i3 = Math.max(i3, X0.getBottom() - i2);
                if (!N3) {
                    continue;
                } else if (c1 == 0) {
                    break;
                } else {
                    j = c1;
                }
            } else {
                continue;
            }
            i++;
        }
        return Math.max(0, i3 - height);
    }

    public final void I5(boolean z) {
        boolean z2;
        Xa();
        if (this.wb) {
            this.wb = false;
            this.xb = false;
            br1 br1Var = this.C0;
            if (br1Var != null) {
                br1Var.G = true;
            }
        }
        this.M6.clear();
        this.J6.clear();
        this.K6.clear();
        this.z6.clear();
        this.P6.b();
        this.y4 = false;
        lt1 lt1Var = this.D0;
        if (lt1Var != null) {
            if (lt1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            rc(z2);
        }
        yq1 yq1Var = this.A0;
        if (yq1Var != null) {
            yq1Var.setEmptyView(null);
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
        lt1 lt1Var2 = this.D0;
        if (lt1Var2 != null && !lt1Var2.O) {
            lt1Var2.J(false);
        }
    }

    public final int I6() {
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
            a77 a77Var = (a77) arrayList3.get(i12);
            Integer num = a77Var.a3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = a77Var.D;
                if (i16 == 0) {
                    int W5 = a77Var.W5();
                    if ((a77.n1(a77Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (a77.n1(a77Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = hl.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = W5 + i11;
                    if (a77Var.d4()) {
                        i10 = hl.M(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = hl.Z0(z);
                    } else if (i16 == 2) {
                        i10 = hl.M(72.0f);
                    } else if (i16 == 12) {
                        i10 = hl.M(71.0f);
                    } else if (i16 == 9) {
                        i10 = hl.M(100.0f);
                    } else if (i16 == 4) {
                        i10 = hl.M(114.0f);
                    } else if (i16 == 14) {
                        i10 = hl.M(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = hl.M(234.0f);
                                } else if (i16 == 5) {
                                    i10 = hl.u;
                                } else if (i16 == 19) {
                                    i6 = hl.M(30.0f) + a77Var.W5();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (hl.P1()) {
                                        min = hl.Q0() * 0.7f;
                                    } else {
                                        Point point = hl.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int M2 = hl.M(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > hl.Z0(z2)) {
                                        i17 = hl.Z0(z2);
                                    }
                                    if (M2 > hl.Z0(z2)) {
                                        M2 = hl.Z0(z2);
                                    }
                                    ArrayList arrayList8 = a77Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) a77Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = hl.M(100.0f);
                                        }
                                        if (i18 <= M2) {
                                            if (i18 < hl.M(120.0f)) {
                                                M2 = hl.M(120.0f);
                                            } else {
                                                M2 = i18;
                                            }
                                        }
                                    }
                                    i6 = hl.M(14.0f) + M2;
                                } else {
                                    i4 = i13;
                                    Point point2 = hl.q;
                                    float f2 = point2.y * 0.4f;
                                    if (hl.P1()) {
                                        i7 = hl.Q0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document F0 = a77Var.F0();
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
                                        i9 = hl.M(100.0f) + i8;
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
                                    i6 = hl.M(14.0f) + i8;
                                    a77Var.a3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                M = hl.M(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            M = hl.M(30.0f);
                        }
                        i6 = M;
                        a77Var.a3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                a77Var.a3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (a77Var.q4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (a77Var.A2()) {
                if (!hashSet.contains(Long.valueOf(a77Var.c1()))) {
                    hashSet.add(Long.valueOf(a77Var.c1()));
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
            a77 a77Var2 = (a77) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (a77Var2.A2()) {
                if (!hashSet.contains(Long.valueOf(a77Var2.c1()))) {
                    hashSet.add(Long.valueOf(a77Var2.c1()));
                }
                if (a77Var2.q4() && !a77Var2.A2() && a77Var2 != this.c8) {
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
                        if (Math.abs(i24 - indexOf) > this.Cc + 1 && Math.abs(i25 - i3) > this.Cc + 1 && Math.abs(i26 - (i15 + i30)) > hl.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Cc + 1 && Math.abs(i28 - i3) > this.Cc + 1 && Math.abs(i27 - i15) > hl.q.y)) {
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
            if (a77Var2.q4()) {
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
            a77 a77Var3 = (a77) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!a77Var3.A2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(a77Var3.c1()))) {
                hashSet.add(Long.valueOf(a77Var3.c1()));
                i32++;
            }
            if (!a77Var3.q4() && !a77Var3.A2() && a77Var3 != this.c8) {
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
                    if (Math.abs(i39 - i34) >= this.Cc + 1 && Math.abs(i40 - i32) >= this.Cc + 1 && Math.abs(i41 - (intValue3 + i33)) > hl.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Cc + 1 && Math.abs(i38 - i32) >= this.Cc + 1 && Math.abs(i37 - i33) > hl.q.y)) {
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

    public final void I7() {
        is1 is1Var = this.Qb;
        if (is1Var == null) {
            return;
        }
        this.Qb = null;
        is1Var.b();
        if (is1Var.getReactionsWindow() != null && is1Var.getReactionsWindow().a != null) {
            is1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        is1Var.animate().alpha(0.01f).translationY(-hl.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new lj1(this, is1Var, (byte) 19)).setDuration(180L).start();
    }

    public final void I8(int i) {
        if (this.g4 == 7) {
            Object E = this.b4.E(i);
            if (i == 0) {
                this.b4.getClass();
            }
            if (E instanceof a77) {
                ta((a77) E);
            }
        } else if (this.F3 != null) {
            if (i >= 0 && i < getMediaDataController().Z0.size()) {
                a77 a77Var = (a77) getMediaDataController().Z0.get(i);
                this.G3 = false;
                Jb(false, true, false);
                qu6 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.Z0.size()) {
                        mediaDataController.f1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                md(getMediaDataController().e0(), getMediaDataController().f1, getMediaDataController().k0());
                hl.d3(new hm1(this, a77Var, (byte) 1));
            }
        } else {
            qu6 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.Z0;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.f1 = i;
                a77 a77Var2 = (a77) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(lq7.H0, Integer.valueOf(i2), Integer.valueOf(a77Var2.e1()), Integer.valueOf(mediaDataController2.e0()), Long.valueOf(a77.B0(a77Var2.k)), Integer.valueOf(mediaDataController2.f1), Integer.valueOf(mediaDataController2.k0()), Boolean.TRUE);
            }
            mc(false);
        }
    }

    public final void I9(long j) {
        if (e1b.v(this.currentAccount, false).m().amount < j) {
            new x2b(getParentActivity(), getResourceProvider(), j, 13, ig3.s(a()), new in1(this, (byte) 0), a()).show();
        } else {
            new y2b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ia() {
        fc2 fc2Var;
        this.wd.a(false, true);
        ik8 ik8Var = this.Cd;
        if (ik8Var != null && (fc2Var = ik8Var.n) != null && fc2Var.getDelegate() != null) {
            ik8Var.n.getDelegate().l1(ik8Var.n, false);
        }
        pr1 pr1Var = this.a0;
        if (pr1Var != null) {
            pr1Var.G1(true, true, false);
            this.a0.w7 = null;
        }
    }

    public final void Ib(boolean z) {
        Jb(z, false, true);
    }

    public final void Ic(a77 a77Var) {
        if (a77Var == null) {
            return;
        }
        w21 w21Var = this.P3;
        if (w21Var != null) {
            w21Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.v5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(a77Var.e1()));
        int i = this.e5;
        getNotificationCenter().k(lq7.t0, Long.valueOf(this.l6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.e5 - 1), Boolean.valueOf(this.g5));
        this.P3 = e31.B(this, false, new nr6(this, arrayList2, arrayList, i, (byte) 11), new hm1(this, a77Var, (byte) 2), this.Da).j();
    }

    @Override
    public final boolean J() {
        return this.B8;
    }

    public final float J4(boolean z) {
        float f;
        float f2;
        float f3;
        pr1 pr1Var = this.a0;
        float f4 = 0.0f;
        if (pr1Var != null) {
            if (z) {
                f = pr1Var.P7;
            } else {
                f = pr1Var.O7;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, hl.M(44.0f));
        float M = hl.M(44.0f);
        fm0 fm0Var = this.wd;
        npf npfVar = this.Bd;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(npfVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(npfVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (fm0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) npfVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = fm0Var.e;
            f3 = f5;
        }
        if (!this.ob && !isInPreviewMode()) {
            return hl.S1(Math.max(hl.S1(M, max, f3) * f2, hl.M(44.0f)), -hl.M(7.0f), f4);
        }
        return hl.S1(M, max, f3) * f2;
    }

    public final void J5(boolean z, TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong) {
        TLRPC.User user;
        int[] iArr = this.R6;
        if (z) {
            if (g11.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.Z6);
                sb.append(" minMessage=");
                sb.append(iArr[0]);
                sb.append(" topMessage=");
                b00.q(tL_updates_channelDifferenceTooLong.dialog.top_message, sb);
            }
            TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
            int i = dialog.top_message;
            int i2 = iArr[0];
            if (i > i2) {
                this.W7 = Math.max(i2 + 1, dialog.read_inbox_max_id);
            }
            this.W6[0] = false;
            this.X6 = false;
            lt1 lt1Var = this.D0;
            if (lt1Var != null && lt1Var.G < 0) {
                lt1Var.i(0);
            }
            TLRPC.Dialog dialog2 = tL_updates_channelDifferenceTooLong.dialog;
            int i3 = dialog2.unread_count;
            this.B6 = i3;
            this.D6 = dialog2.unread_mentions_count;
            if (this.C6 != i3) {
                yz1 yz1Var = this.y1;
                if (yz1Var != null) {
                    yz1Var.c(1, i3, this.f6);
                }
                this.C6 = this.B6;
                cd();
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
                    yz1 yz1Var2 = this.y1;
                    if (yz1Var2 != null) {
                        yz1Var2.c(2, i5, true);
                    }
                    lc(true);
                }
            }
            l5(false);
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
        A7();
        fd(0, true);
        if (this.E8 != null) {
            this.E8 = null;
            pr1 pr1Var = this.a0;
            if (pr1Var != null) {
                pr1Var.K1(null, true, false);
            }
        }
        if (this.R != null) {
            rc(false);
            T5(false);
            this.A0.setEmptyView(this.f1);
        }
        lt1 lt1Var2 = this.D0;
        if (lt1Var2 != null) {
            lt1Var2.J(false);
        }
        if (this.h == null && (user = this.f) != null && user.bot && this.x8 == null) {
            this.x8 = "";
            Oc(false);
        }
    }

    public final void J7() {
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.d(0, true);
        }
        w21 w21Var = this.P3;
        if (w21Var != null) {
            w21Var.c(0L, false);
        }
        ns1 ns1Var = this.O3;
        if (ns1Var != null) {
            ns1Var.d(0, true);
        }
    }

    public final void J8(boolean[] zArr, Context context) {
        a77 a77Var;
        a77 a77Var2 = this.F5;
        if (a77Var2 == null || !a77.c3(a77Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.hc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.l6;
                k97 k97Var = this.y5;
                if (k97Var == null) {
                    k97Var = k97.a();
                }
                new j97(context, i, j, k97Var, this, getResourceProvider(), 0, new il1(this, (byte) 8)).show();
            } else if (b == 1 && (a77Var = this.H5) != null) {
                if (a77Var.o5() && !z) {
                    k97 k97Var2 = this.y5;
                    if (k97Var2 == null) {
                        k97Var2 = k97.a();
                    }
                    vc(k97Var2);
                } else if (this.H5.t() && this.G5 == 0) {
                    if (this.Y1 == null) {
                        R5();
                    }
                    this.Y1.s1(-1, this.H5);
                    la();
                } else {
                    I(this.H5.e1(), 0, 0, 0, true, true);
                }
            } else if (this.x5 != null) {
                if (b == 2) {
                    if (!ig3.B(this.l6) && !this.x5.u && this.g4 != 5) {
                        boolean z2 = qia.a;
                        SharedPreferences.Editor edit = ef7.e1().edit();
                        qia.P = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        qa(0);
                        return;
                    }
                    a77 a77Var3 = this.F5;
                    if (a77Var3 != null) {
                        I(a77Var3.e1(), 0, 0, 0, true, true);
                    }
                } else if (b == 3) {
                    boolean z3 = qia.a;
                    SharedPreferences.Editor edit2 = ef7.e1().edit();
                    qia.O = true;
                    edit2.putBoolean("forwardingOptionsHintShown", true);
                    edit2.apply();
                    qa(1);
                } else if (b == 4) {
                    qa(2);
                }
            }
        }
    }

    public final void J9(String str) {
        Uri parse = Uri.parse(str);
        qd5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Ja(fc2 fc2Var) {
        ik8 ik8Var;
        if (this.wd.f && (ik8Var = this.Cd) != null && ik8Var.n == fc2Var) {
            Editable text = ik8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().l4.T.f()) {
                kba B = kba.B(this.currentAccount);
                a77 messageObject = fc2Var.getMessageObject();
                kk8 attachedMedia = this.Cd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia m1 = a77.m1(messageObject);
                    if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                        long B0 = a77.B0(messageObject.k);
                        messageObject.e1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) m1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Y(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof ok8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((ok8) attachedMedia).c);
                            kba.W(B.getAccountInstance(), arrayList, B0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof uk8) {
                            uk8 uk8Var = (uk8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) uk8Var.b, null, null, null, false, false, uk8Var.c);
                        } else if (attachedMedia instanceof rk8) {
                            tL_inputPollAnswer.input_media = ywb.h(((rk8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof pk8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((pk8) attachedMedia).b;
                            tL_inputMediaWebPage.optional = true;
                            tL_inputPollAnswer.input_media = tL_inputMediaWebPage;
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else {
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        }
                    }
                }
                Ia();
                return;
            }
            hl.A3(this.Cd.a);
        }
    }

    public final void Jb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Jb(boolean, boolean, boolean):void");
    }

    public final void Jc() {
        boolean a8 = a8();
        SparseArray[] sparseArrayArr = this.o6;
        if (!a8) {
            if (this.actionBar.y() && this.q1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.q1.c(xd6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        ur1 ur1Var = this.E0;
        if (size == 0) {
            ur1Var.setText(xd6.M0(2131745932, null));
            this.E0.setAlpha(0.5f);
            this.E0.setEnabled(false);
            return;
        }
        ur1Var.setText(xd6.a0(null, null, 2131745933, xd6.G(size, "messages", new Object[0])));
        this.E0.setAlpha(1.0f);
        this.E0.setEnabled(true);
    }

    public final boolean K4(a77 a77Var) {
        if (!Y7()) {
            TLRPC.Message message = a77Var.k;
            if ((message == null || !message.noforwards) && !a77Var.f4() && !a77Var.R4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void K5(boolean z) {
        for (int i = 1; i >= 0; i--) {
            this.o6[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        A7();
        fd(0, true);
        Fd(z);
        sd();
    }

    public final jf0 K6(int i, boolean z) {
        a77 messageObject;
        yq1 yq1Var = this.A0;
        if (yq1Var != null) {
            int childCount = yq1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.A0.getChildAt(i2);
                if (childAt instanceof fc2) {
                    messageObject = ((fc2) childAt).getMessageObject();
                } else if (childAt instanceof fl1) {
                    messageObject = ((fl1) childAt).getMessageObject();
                } else {
                    continue;
                }
                if (messageObject != null && messageObject.e1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.R9 - this.T9) - hl.M(4.0f) || childAt.getY() > this.A0.getMeasuredHeight() - this.ab) {
                            return null;
                        }
                    }
                    return (jf0) childAt;
                }
            }
            return null;
        }
        return null;
    }

    public final void K7() {
        boolean z;
        md(0, 0, -1);
        getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
        if (TextUtils.isEmpty(this.I3) && this.F3 == null) {
            z = false;
        } else {
            z = true;
        }
        this.H3 = z;
        this.r0 = z;
        Oc(false);
        pd();
    }

    public final void K8() {
        a77 a77Var;
        a77 a77Var2;
        c77 c77Var;
        ArrayList arrayList;
        String a0;
        this.y5 = null;
        byte b = this.hc;
        if (b == 2) {
            this.D5 = null;
            this.F5 = null;
            e77 e77Var = this.x5;
            if (e77Var != null) {
                e77Var.f(null, null, this.l6, null);
            }
            C6();
        } else if (b == 3) {
            e77 e77Var2 = this.x5;
            if (e77Var2 != null && !e77Var2.c() && (c77Var = this.x5.b) != null && (arrayList = c77Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    a77 a77Var3 = (a77) this.x5.b.e.get(i);
                    if (j == 0) {
                        j2 = a77.B0(a77Var3.k);
                        j = a77Var3.Z0();
                    } else if (j != a77Var3.Z0()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                id idVar = alertDialog$Builder.a;
                idVar.J0 = true;
                if (j2 > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                    if (X1 != null) {
                        a0 = xd6.a0("CancelForwardPrivate", null, 2131752556, xd6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), wv2.m(0, X1.first_name, X1.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (M0 != null) {
                        a0 = xd6.a0("CancelForwardChat", null, 2131752557, xd6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), M0.title);
                    } else {
                        return;
                    }
                }
                idVar.U = hl.T2(a0);
                idVar.S = xd6.G(this.x5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(xd6.M0(2131752555, null), new gl1(this, (byte) 2));
                alertDialog$Builder.g(xd6.M0(2131745063, null), new gl1(this, (byte) 3));
                showDialog(idVar);
                TextView textView = (TextView) idVar.c(-1);
                if (textView != null) {
                    vsb.X(textView, xrb.q7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.Y5 = null;
            e77 e77Var3 = this.x5;
            if (e77Var3 != null) {
                int i2 = this.currentAccount;
                a77 a77Var4 = this.F5;
                if (a77Var4 == this.m4) {
                    a77Var2 = null;
                } else {
                    a77Var2 = a77Var4;
                }
                e77Var3.e(i2, null, null, a77Var2, this.D5, this.H5);
            }
            pr1 pr1Var = this.a0;
            pr1Var.M3 = null;
            pr1Var.N3 = false;
            A6();
            C6();
        } else {
            if (gd2.c0(this.e) && !this.x4 && (a77Var = this.F5) != null) {
                long b2 = a77.b2(this.currentAccount, a77Var.k, true, false);
                if (b2 != 0) {
                    getMediaDataController().F(this.l6, b2, false);
                }
            }
            Zb(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void K9(jw5 jw5Var) {
        if (this.Fc == null) {
            return;
        }
        jw5Var.v();
        X9(this.Fc, false, true);
        n01.t(getParentActivity(), Uri.parse(this.Fc.T0), true, false, false, null, null, false, ef7.s1(this.currentAccount).l4.J2.f, false, false);
    }

    public final void Ka(fc2 fc2Var) {
        gk8 gk8Var;
        int i;
        if (this.a0 != null) {
            fm0 fm0Var = this.wd;
            if (!fm0Var.f && fc2Var.getMessageObject() != null) {
                qt1 qt1Var = this.m1;
                RectF rectF = hl.P;
                xmc.c(fc2Var, qt1Var, rectF);
                Rect rect = hl.Q;
                lc2 lc2Var = fc2Var.x2;
                if (lc2Var != null && (gk8Var = lc2Var.l) != null && lc2Var.s) {
                    rect.set(gk8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.m1.getMeasuredHeight() - this.A0.getPaddingBottom()) + this.sd) - hl.M(2.0f)));
                    a77 messageObject = fc2Var.getMessageObject();
                    if (this.Cd == null) {
                        this.Cd = new ik8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.m1.indexOfChild(this.A0);
                        qt1 qt1Var2 = this.m1;
                        ik8 ik8Var = this.Cd;
                        if (indexOfChild >= 0) {
                            qt1Var2.addView(ik8Var, indexOfChild + 1, rwe.g());
                        } else {
                            qt1Var2.addView(ik8Var, rwe.g());
                        }
                    }
                    if (messageObject.O3()) {
                        if (fc2Var.A2()) {
                            i = xrb.ec;
                        } else {
                            i = xrb.jc;
                        }
                        this.T0 = i;
                    } else {
                        if (fc2Var.A2()) {
                            i = xrb.fe;
                        } else {
                            i = xrb.ee;
                        }
                        this.T0 = i;
                    }
                    this.Cd.setColor(getThemedColor(i));
                    this.Cd.setCellToWatch(fc2Var);
                    ((fm0) this.Cd.b.b).a(false, false);
                    this.Cd.setAnimatedVisibility(fm0Var.e);
                    this.Cd.b.setOnClickListener(new tt7(new in1(this, (byte) 10), (byte) 19));
                    ik8 ik8Var2 = this.Cd;
                    ik8Var2.s = new in1(this, (byte) 11);
                    py pyVar = ik8Var2.a;
                    pyVar.setOnKeyListener(new w6(this, (byte) 1));
                    pyVar.setOnEditorActionListener(new j(this, (byte) 5));
                    this.a0.w7 = pyVar;
                    hl.e3(new lh7(this, measuredHeight, pyVar, (byte) 12), 100L);
                    fm0Var.a(true, true);
                }
            }
        }
    }

    public final void Kb(int i, int i2, String str) {
        this.e8 = i;
        this.g8 = true;
        this.h8 = 0L;
        this.i8 = str;
        this.l8 = i2;
        this.f8 = true;
    }

    public final void Kc() {
        Drawable r0;
        qt1 qt1Var = this.m1;
        if (qt1Var != null && this.Ba == null) {
            if (this.Da.h == null || qt1Var.getBackgroundImage() == null) {
                if (this.m1.getBackgroundImage() == null || hl.P1()) {
                    if (S7()) {
                        r0 = this.m1.getCompactBackground();
                    } else {
                        r0 = xrb.r0();
                    }
                    qt1 qt1Var2 = this.m1;
                    if (!S7()) {
                        int i = xrb.a;
                    }
                    qt1Var2.U(r0);
                }
            }
        }
    }

    @Override
    public final long L() {
        return this.d7;
    }

    public final boolean L4() {
        if (!Z7() && !getMessagesController().B2(a())) {
            if ((!getMessagesController().v2(a()) || this.x4) && getMessagesController().M1(a()) <= 0 && this.h == null) {
                tr1 tr1Var = this.d1;
                if (tr1Var == null || tr1Var.getVisibility() != 0) {
                    if (!i8() || this.x4) {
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

    public final void L5(boolean z) {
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
            ofFloat.addUpdateListener(new sl1(this, (byte) 4));
            this.ad.setDuration(150L);
            this.ad.start();
        }
    }

    public final fl1 L6(TL_wallet.walletTransaction wallettransaction) {
        if (this.A0 != null && this.D0 != null) {
            for (int i = 0; i < this.A0.getChildCount(); i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof fl1) {
                    fl1 fl1Var = (fl1) childAt;
                    if (c.T(fl1Var.getMessageObject(), wallettransaction)) {
                        return fl1Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.T((a77) arrayList.get(i2), wallettransaction)) {
                    this.A0.F0();
                    this.C0.g1(this.D0.K + i2, 0);
                    return null;
                } else {
                    i2++;
                }
            }
        }
        return null;
    }

    public final void L7(int i) {
        gr3 gr3Var;
        if (Build.VERSION.SDK_INT >= 31 && (gr3Var = this.H) != null) {
            if (uxd.a(i, 4)) {
                x05 e = this.glassEngine.e();
                float M = hl.M(48.0f);
                float M2 = hl.M(48.0f);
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
                gr3Var.h(e);
            }
            qt1 qt1Var = this.m1;
            gr3Var.e(qt1Var.w0, qt1Var.getWidth(), this.m1.getHeight());
        }
    }

    public final void L8(defpackage.rr1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.L8(rr1, boolean[]):void");
    }

    public final boolean L9() {
        a77 a77Var = this.Fc;
        if (a77Var == null) {
            return false;
        }
        if (hl.g(a77Var.T0)) {
            new e31(p11.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void La(jf0 jf0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        a77 messageObject;
        boolean z;
        boolean z2;
        TLRPC.Message message;
        k89 d = k89.d(reactionCount.reaction);
        if (jf0Var instanceof fc2) {
            messageObject = ((fc2) jf0Var).getPrimaryMessageObject();
        } else if (jf0Var instanceof fl1) {
            messageObject = ((fl1) jf0Var).getMessageObject();
        } else {
            return;
        }
        a77 a77Var = messageObject;
        vb(jf0Var, a77Var, null, null, f, f2, d, false, false, false, false);
        if (a77Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (a77Var.k != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z & z2) {
            boolean z3 = this.D0.O;
            if (z3) {
                a77 a77Var2 = (a77) this.G6[0].get(a77Var.e1());
                if (a77Var2 != null && (message = a77Var2.k) != null) {
                    message.reactions = a77Var.k.reactions;
                }
            } else if (!z3 && this.F3 != null) {
                Rc(false);
            }
        }
        if (this.D0.O && !a77Var.v2(this.F3)) {
            v67 t7 = t7(a77Var);
            if (t7 != null) {
                ArrayList arrayList = t7.d;
                for (int i = 0; i < arrayList.size(); i++) {
                    getMediaDataController().Q1(((a77) arrayList.get(i)).e1());
                }
            } else {
                getMediaDataController().Q1(a77Var.e1());
            }
            if7 if7Var = this.b4;
            if (if7Var != null) {
                if7Var.f();
            }
            Rc(true);
        }
    }

    public final void Lb(long j) {
        this.s4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new a77(this.currentAccount, tL_message, false, false);
    }

    public final void Lc() {
        TLRPC.User user;
        boolean z;
        if (this.j0 != null && (user = this.f) != null && this.h == null && user.bot) {
            ik6 ik6Var = this.w8;
            boolean z2 = false;
            if (ik6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < ik6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) ik6Var.n(i);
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
        if (this.h == null) {
            tr1 tr1Var = this.d1;
            if (tr1Var == null || tr1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long M5(a77 a77Var) {
        if (this.g4 == 3) {
            return 0L;
        }
        if (gd2.c0(this.e) && !this.x4 && a77Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = a77Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return a77.b2(this.currentAccount, a77Var.k, gd2.c0(this.e), false);
        }
        return this.s4;
    }

    public final void M6() {
        TLRPC.User X1;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        id idVar;
        if (this.C7) {
            return;
        }
        this.C7 = true;
        my myVar = new my(this, (byte) 20);
        ef7 messagesController = getMessagesController();
        long j = this.l6;
        in1 in1Var = new in1(this, (byte) 7);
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
        if (messagesController.I2(arrayList) && !messagesController.L4.contains(Long.valueOf(j))) {
            Context parentActivity = getParentActivity();
            if (parentActivity == null) {
                parentActivity = hl.X(LaunchActivity.H1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.H1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                idVar = null;
            } else {
                idVar = new id(3, null, parentActivity);
            }
            if (idVar != null) {
                idVar.q(200L);
            }
            messagesController.R0(new nu5(messagesController, idVar, this, in1Var, j, myVar));
            return;
        }
        myVar.run();
    }

    public final void M7() {
        if (!this.ca) {
            this.ca = true;
            qt1 qt1Var = this.m1;
            if (qt1Var != null) {
                qt1Var.invalidate();
            }
            yq1 yq1Var = this.A0;
            if (yq1Var != null) {
                yq1Var.invalidate();
            }
        }
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(s7(f5c.c) + this.U.getInputBubbleHeight() + this.w.d() + hl.M(16.0f));
        }
        G5();
    }

    public final void M8() {
        pi5.h.a();
        showDialog(new qz4(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void M9() {
        if (hl.g(this.Fc.W0)) {
            new e31(p11.a(getParentActivity()), this.resourceProvider).i(xd6.M0(2131743839, null)).j();
        }
    }

    public final void Ma(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Ma(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Mb(View view) {
        View view2 = this.b9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof fl1)) {
                ((fl1) view2).setInvalidateWithParent(null);
            }
            this.b9 = view;
            if (view instanceof fl1) {
                ((fl1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void Mc(eq0 eq0Var) {
        String charSequence;
        if (ef7.s1(this.currentAccount).j4.r()) {
            CharSequence text = eq0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            uve.b(charSequence, new ie(this, eq0Var, text, (byte) 10), new ce1(eq0Var, (byte) 4), false);
            return;
        }
        eq0Var.setClickable(false);
    }

    public final boolean N4(a77 a77Var) {
        if (this.g4 != 8) {
            if (a77Var != null) {
                if (gd2.c0(this.e)) {
                    TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.e.id, a77.b2(this.currentAccount, a77Var.k, true, false));
                    if (this.g4 == 8 || (f != null && (!f.closed || gd2.i(this.currentAccount, this.e, f)))) {
                        return true;
                    }
                    return false;
                } else if (!gd2.p0(this.e) || !gd2.A(this.currentAccount, this.e, 24) || a77.u1(a77Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean N6() {
        boolean z;
        v67 currentMessagesGroup;
        int childCount = this.A0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof fc2) && (currentMessagesGroup = ((fc2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.M6.indexOf((a77) b00.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        lt1 lt1Var = this.D0;
                        lt1Var.l(indexOf + lt1Var.K, currentMessagesGroup.d.size());
                        this.A0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!hl.P1()) {
            return true;
        }
        if (hl.O1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new gd0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && !zm5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new gd0(z));
        return false;
    }

    public final void N7() {
        boolean z;
        Rect rect;
        if (this.m1 != null) {
            if (this.Gb <= 0 && this.Hb <= 0) {
                z = false;
            } else {
                z = true;
            }
            tq1 tq1Var = this.w;
            float c = tq1Var.c();
            ygc ygcVar = tq1Var.b;
            int max = (int) Math.max(0.0f, (c * ygcVar.a) - hl.M(29.0f));
            qt1 qt1Var = this.m1;
            eu8 eu8Var = qt1Var.M;
            Rect rect2 = this.Dd;
            if (eu8Var != null) {
                rect2.set(0, 0, qt1Var.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                this.m1.M.setClipBounds(rect2);
            }
            if (this.A0 != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                rect2.offset(0, -this.A0.getTop());
                yq1 yq1Var = this.A0;
                if (yq1Var.c1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                yq1Var.setClipBounds(rect);
            }
            if (this.Z != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(tq1Var.w, tq1Var.c() * ygcVar.a) - hl.M(29.0f))));
                mz1 mz1Var = this.Z;
                if (z) {
                    rect2 = null;
                }
                mz1Var.setClipBounds(rect2);
            }
        }
    }

    public final void N8() {
        if (this.g4 == 0 && getMessagesController().l4.h3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void N9() {
        if (hl.g(this.Fc.X0)) {
            new e31(p11.a(getParentActivity()), this.resourceProvider).i(xd6.M0(2131743839, null)).j();
        }
    }

    public final void Na(int i, String str, CharacterStyle characterStyle, fc2 fc2Var, boolean z) {
        boolean z2;
        pqb pqbVar;
        boolean z3;
        boolean z4 = false;
        try {
            String K0 = hl.K0(str, false);
            if ((this.h == null || getMessagesController().z2 == 1) && getMessagesController().l4.K3.f.contains(K0)) {
                kba sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                tL_messages_requestUrlAuth.url = str;
                tL_messages_requestUrlAuth.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_requestUrlAuth, new qg2(sendMessagesHelper, tL_messages_requestUrlAuth, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        if (!z && !hl.E3(str)) {
            if (i == 0) {
                n01.s(getParentActivity(), Uri.parse(str), true, true, Y9(fc2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                n01.s(parentActivity, parse, z4, true, Y9(fc2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                n01.s(parentActivity2, parse2, z4, true, Y9(fc2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                jj.o0(this, str, true, true, false, false, Y9(fc2Var, characterStyle), null, this.Da);
            }
        } else {
            if ((characterStyle instanceof gcc) && (pqbVar = ((gcc) characterStyle).a) != null && (pqbVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            jj.o0(this, str, true, true, true, z2, Y9(fc2Var, characterStyle), null, this.Da);
        }
    }

    public final void Nb(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.r4 = tL_forumTopic;
        this.p4 = arrayList;
        a77 a77Var = (a77) b00.g(1, arrayList);
        this.m4 = a77Var;
        this.F5 = a77Var;
        this.A4 = i2;
        this.B4 = i3;
        this.C4 = Math.max(1, i2);
        this.s4 = this.m4.e1();
        this.t4 = i;
        this.u4 = chat;
        if (tL_forumTopic != null) {
            z = true;
        } else {
            z = false;
        }
        this.x4 = z;
        a77 a77Var2 = this.F5;
        TLRPC.MessageFwdHeader messageFwdHeader = a77Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v4 = z2;
        if (z) {
            a77Var2.p = true;
        }
        gd();
        yd(false);
        Oc(false);
    }

    public final void Nc() {
        if (this.g2 == null) {
            return;
        }
        float d = this.w.d();
        this.g2.setSideMenuBackgroundMarginBottom(((this.U.getInputBubbleHeight() + hl.M(9.0f)) - hl.M(5.0f)) + d);
    }

    public final void O4(final boolean z, final boolean z2, final boolean z3) {
        TLRPC.TL_channels_editChannelNews tL_channels_editChannelNews;
        if (!this.tb && X7()) {
            this.tb = true;
            if (z2) {
                this.ub = true;
            }
            this.E0.setEnabled(false);
            Vb(true, true);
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
                    final cv1 cv1Var = cv1.this;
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
                        cv1Var.getMessagesController().Y3(updates, false);
                    }
                    final boolean z10 = z3;
                    final TLObject tLObject2 = tL_channels_editChannelNews3;
                    hl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            cv1.this.n8(z8, tL_error, tLObject, j2, z9, z6, z10, tLObject2);
                        }
                    });
                }
            });
        }
    }

    public final void O5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.O5():void");
    }

    public final void O6(ArrayList arrayList, boolean z, boolean z2, boolean z3, int i, long j) {
        boolean z4;
        if (!arrayList.isEmpty() && q5()) {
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
                lt1 lt1Var = this.D0;
                if (lt1Var != null) {
                    lt1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.l6, z, z2, z3, i, 0, this.m4, -1, j, i7(), this.y5);
            jj.q0(p0, this.Da, this);
            if (p0 != 0) {
                hl.d3(new jm1(this, (byte) 15));
            }
        }
    }

    public final void O7() {
        this.Qa = true;
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void O8(Context context, TLRPC.TL_error tL_error) {
        boolean z;
        ef7.s1(this.currentAccount).X3.edit().putLong("dialog_join_requested_time_" + this.l6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (gd2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = ny5.t1;
            ny5.F0(context, this, e31.b0(this), z);
        }
        Vb(false, true);
    }

    public final void O9(final defpackage.zf5[] r20, final defpackage.jw5 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.O9(zf5[], jw5):void");
    }

    public final void Oa(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r13, org.telegram.tgnet.TLRPC.messages_Messages r14, final int r15, final defpackage.a77 r16, final org.telegram.tgnet.TLRPC.TL_messages_getDiscussionMessage r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, final defpackage.a77 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Oa(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, a77, org.telegram.tgnet.TLRPC$TL_messages_getDiscussionMessage, org.telegram.tgnet.TLRPC$Chat, int, a77):void");
    }

    public final void Ob(ViewGroup viewGroup) {
        if (this.j0 != null && !this.inPreviewMode && !this.ob && this.Ca == null && (this.fragmentView instanceof FrameLayout)) {
            j15 j15Var = this.K;
            if (j15Var != null) {
                j15 j15Var2 = this.J;
                if (j15Var2 == null) {
                    j15Var2 = j15Var;
                }
                h15 h15Var = new h15(j15Var2, j15Var);
                ll0 ll0Var = new ll0(h15Var, h15Var, h15Var);
                ll0Var.k = true;
                ll0Var.j = R6();
                ll0Var.h = this.l1;
                ll0Var.i = viewGroup;
                ll0Var.g = this.F;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.X0 = ll0Var;
                aVar.Y0 = h15Var;
            }
            this.actionBar.setMenuRise(hl.M(8.0f));
            this.j0.setSubMenuOverlayProvider(new hl1(this, (byte) 0));
        }
    }

    public final void Oc(boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Oc(boolean):void");
    }

    public final SpannableStringBuilder P4(boolean z) {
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
            i2 = 2131232460;
        } else if (getMessagesController().p2(this.l6, 0L, null)) {
            i2 = 2131232459;
        } else {
            i2 = 2131232463;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!z || !this.e.in_news) {
            spannableStringBuilder.append((CharSequence) "￼ ");
            gn2 gn2Var = new gn2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            gn2Var.c(hl.M(f));
            spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) xd6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            gn2 gn2Var2 = new gn2(2131232457, 2);
            gn2Var2.c(hl.M(18.0f));
            spannableStringBuilder.setSpan(gn2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void P5() {
        if (this.f2 == null && getParentActivity() != null) {
            e6();
            if (this.b1 != null) {
                TextView textView = new TextView(getParentActivity());
                this.f2 = textView;
                textView.setGravity(17);
                this.f2.setTextSize(1, 14.0f);
                this.f2.setTypeface(hl.o());
                TextView textView2 = this.f2;
                int i = xrb.Fi;
                vsb.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new gn2(2131232496, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) xd6.M0(2131745236, null));
                this.f2.setText(spannableStringBuilder);
                TextView textView3 = this.f2;
                int p1 = xrb.p1(0.1f, getThemedColor(i));
                int M = hl.M(3.0f);
                vsb.R(textView3, xrb.W(hl.M(15.0f), p1, M, M, M, M), null, vsb.K(0.1f, i), getResourceProvider());
                this.f2.setOnClickListener(new nl1(this, (byte) 16));
                c3f.b(this.f2, 0.04f, 1.5f);
                this.b1.addView(this.f2, rwe.r(-1, 36, 83));
                this.b1.i(12, this.f2);
                this.b1.h(this.f2);
            }
        }
    }

    public final a7d P6(a7d a7dVar) {
        g41 g41Var;
        q6d m6dVar;
        if (a7dVar != null && (g41Var = this.Y1) != null && ((g41Var.isShowing() && !this.Y1.J) || this.Y1.r2)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                m6dVar = new p6d(a7dVar);
            } else if (i >= 30) {
                m6dVar = new o6d(a7dVar);
            } else if (i >= 29) {
                m6dVar = new n6d(a7dVar);
            } else {
                m6dVar = new m6d(a7dVar);
            }
            m6dVar.c(8, os5.e);
            m6dVar.i(8, false);
            return m6dVar.b();
        }
        return a7dVar;
    }

    public final void P7() {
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

    public final void P8(Context context) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        ll0 ll0Var;
        h15 h15Var;
        bl0 k;
        boolean z3;
        zz1 zz1Var;
        boolean z4;
        String str;
        if (getParentActivity() != null && this.ma == 0.0f) {
            if (this.g4 == 3) {
                Bundle bundle = new Bundle();
                long d7 = d7();
                if (d7 >= 0) {
                    bundle.putLong("user_id", d7);
                } else {
                    bundle.putLong("chat_id", -d7);
                }
                presentFragment(new cv1(bundle));
                return;
            }
            boolean z5 = false;
            if (a8()) {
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
                Vb(true, true);
                byte[] bArr = this.k4;
                String str2 = this.l4;
                il1 il1Var = new il1(this, (byte) 0);
                int i6 = ef9.v1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    ef9.E0(currentAccount, parentActivity, a, false, false, arrayList, e31.b0(this), getResourceProvider(), bArr, str2, il1Var);
                }
            } else if (this.g4 == 2) {
                finishFragment();
                mt1 mt1Var = this.p9;
                if (this.E0.getTag() == null) {
                    z5 = true;
                }
                mt1Var.E(true, z5);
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
                            getMessagesController().t5(new jl1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                        String M0 = xd6.M0(2131754050, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.U = M0;
                        alertDialog$Builder.j(xd6.M0(2131747550, null), new gl1(this, (byte) 4));
                        idVar.S = xd6.M0(2131689472, null);
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        showDialog(idVar);
                        return;
                    }
                }
                if (jfc.B(user)) {
                    Gc(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.x8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().M4(this.x8, this.f);
                    } else {
                        getSendMessagesHelper().q0(iba.b("/start", this.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.x8 = null;
                    Oc(false);
                    return;
                }
                if (gd2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.tb) {
                            if (gd2.r0(chat) && (!X7() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    Vb(true, true);
                                    ef7 s1 = ef7.s1(this.currentAccount);
                                    long j = this.e.id;
                                    TLRPC.User f = wec.h(this.currentAccount).f();
                                    my myVar = new my(this, (byte) 7);
                                    i01 i01Var = new i01(this, context, (byte) 11);
                                    if (X7() && this.sb) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    s1.j(j, f, 0, null, null, true, myVar, i01Var, null, z4);
                                    return;
                                }
                                in1 in1Var = this.d6;
                                if (in1Var != null) {
                                    hl.r(in1Var);
                                    this.d6 = null;
                                }
                                if (X7() && this.sb) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                Vb(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new kl1(this, z3, (byte) 0), null, null, z3);
                                lq7.e().k(lq7.L4, new Object[0]);
                                k7 k7Var = this.Z1;
                                if (k7Var != null && (zz1Var = this.b1) != null && zz1Var.d(k7Var) && this.c2.getVisibility() != 8 && this.c2.getTag(2131296587) != null) {
                                    ef7.s1(this.currentAccount).X3.edit().putInt("dialog_bar_vis3" + this.l6, 3).commit();
                                    getNotificationCenter().k(lq7.Q0, Long.valueOf(this.l6));
                                    return;
                                }
                                return;
                            } else if (X7()) {
                                if (X7() && !this.tb && getParentActivity() != null) {
                                    boolean z6 = this.e.in_news;
                                    boolean p2 = getMessagesController().p2(this.l6, 0L, null);
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(this.l6);
                                    if (dialog != null && dialog.folder_id == 1) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    uz uzVar = this.rb;
                                    if (uzVar == null || !((mpa) uzVar.d).d(uzVar)) {
                                        uz uzVar2 = this.rb;
                                        if (uzVar2 == null) {
                                            mpa simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                j15 j15Var = this.K;
                                                if (j15Var != null) {
                                                    j15 j15Var2 = this.J;
                                                    if (j15Var2 == null) {
                                                        j15Var2 = j15Var;
                                                    }
                                                    h15 h15Var2 = new h15(j15Var2, j15Var);
                                                    ll0Var = new ll0(h15Var2, h15Var2, h15Var2);
                                                    ll0Var.k = true;
                                                    ll0Var.j = R6();
                                                    xmc xmcVar = this.l1;
                                                    cv1 cv1Var = this.Ca;
                                                    if (cv1Var == null) {
                                                        cv1Var = this;
                                                    }
                                                    qt1 qt1Var = cv1Var.m1;
                                                    ll0Var.h = xmcVar;
                                                    ll0Var.i = qt1Var;
                                                    ll0Var.g = this.F;
                                                    h15Var = h15Var2;
                                                } else {
                                                    ll0Var = this.M;
                                                    h15Var = null;
                                                }
                                                ll0 ll0Var2 = ll0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = cyd.k(this.Da);
                                                }
                                                uz uzVar3 = new uz(this.d1, new zr1(this), simpleMenuOverlay, ll0Var2, h15Var, k, this.x, this.Da);
                                                this.rb = uzVar3;
                                                uzVar2 = uzVar3;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) uzVar2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z6) {
                                            if (p2) {
                                                i3 = 2131232270;
                                                i4 = 2131752303;
                                            } else {
                                                i3 = 2131231515;
                                                i4 = 2131752381;
                                            }
                                            uzVar2.e(i3, xd6.M0(i4, null), false, new kl1(this, p2, (byte) 2));
                                        }
                                        if (z6) {
                                            uzVar2.e(2131232029, xd6.M0(2131752496, null), false, new jm1(this, (byte) 5));
                                            uzVar2.e(2131232203, xd6.M0(2131752275, null), true, new jm1(this, (byte) 6));
                                        } else {
                                            if (z2) {
                                                i = 2131232417;
                                                i2 = 2131743562;
                                            } else {
                                                i = 2131232059;
                                                i2 = 2131754157;
                                            }
                                            uzVar2.e(i, xd6.M0(i2, null), false, new kl1(this, z2, (byte) 3));
                                            uzVar2.e(2131232098, xd6.M0(2131752276, null), true, new jm1(this, (byte) 7));
                                        }
                                        tr1 tr1Var = (tr1) uzVar2.b;
                                        mpa mpaVar = (mpa) uzVar2.d;
                                        if (!mpaVar.d(uzVar2) && tr1Var.getContainer().isAttachedToWindow() && tr1Var.getContainer().getWidth() != 0) {
                                            uzVar2.w = null;
                                            mpaVar.setOnClosed(new fv0(uzVar2, (byte) 26));
                                            mpaVar.e(uzVar2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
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
                jj.r(this, false, chat2, user3, z5, true, false, z, new gl1(this, (byte) 5));
            }
        }
    }

    public final void P9() {
        if (this.Fc == null) {
            return;
        }
        zf5[] zf5VarArr = {zf5.a1(getParentActivity(), this, this.resourceProvider, new y0(this, zf5VarArr, (byte) 20))};
    }

    public final void Pa(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Pa(java.util.ArrayList, boolean):void");
    }

    public final void Pb() {
        hl.B3(5.0f, this.A0, null);
        yw0.APP_ERROR.a();
        pr1 pr1Var = this.a0;
        for (int i = 0; i < pr1Var.getChildCount(); i++) {
            hl.B3(5.0f, pr1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            hl.B3(5.0f, actionBar.getChildAt(i2), null);
        }
    }

    public final void Pc() {
        Oc(false);
    }

    public final void Q4(boolean z) {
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.g4 != 0 || this.s4 != 0 || (chatFull = this.s8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (jfc.z(user) || (this.h == null && ((userFull = this.t8) == null || userFull.ttl_period == 0)))))) {
            p7 p7Var = this.e0;
            if (p7Var != null) {
                p7Var.e(8);
            }
            sq1 sq1Var = this.p1;
            if (sq1Var != null) {
                sq1Var.a.a(false, z);
            }
        } else {
            p7 p7Var2 = this.e0;
            if (p7Var2 != null) {
                p7Var2.e(0);
            }
            sq1 sq1Var2 = this.p1;
            if (sq1Var2 != null) {
                sq1Var2.a.a(true, z);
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
        sq1 sq1Var3 = this.p1;
        if (sq1Var3 != null) {
            TLRPC.Chat chat2 = this.e;
            if ((chat2 != null && chat2.linked_community_id != 0) || ((user2 = this.f) != null && user2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            sq1Var3.setCommunityItemVisible(z2);
            final sq1 sq1Var4 = this.p1;
            TLRPC.Chat chat3 = this.e;
            if (chat3 != null && (chat3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = sq1Var4.F;
            ImageView imageView2 = sq1Var4.E;
            if (imageView2 != null && imageView != null) {
                sq1Var4.n0 = z3;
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
                                    sq1 sq1Var5 = sq1Var4;
                                    if (!z5) {
                                        sq1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        sq1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    sq1 sq1Var6 = sq1Var4;
                                    if (!z6) {
                                        sq1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        sq1Var6.getClass();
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
                                    sq1 sq1Var5 = sq1Var4;
                                    if (!z5) {
                                        sq1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        sq1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    sq1 sq1Var6 = sq1Var4;
                                    if (!z6) {
                                        sq1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        sq1Var6.getClass();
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
            if (!chatFull2.can_delete_channel && gd2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || gd2.t0(chat4)) {
                    z4 = false;
                }
            }
            p7 p7Var4 = this.u0;
            if (z4) {
                i3 = 0;
            }
            p7Var4.e(i3);
        }
        r();
    }

    public final void Q5() {
        if (this.b1 != null && this.k2 == null && getParentActivity() != null) {
            no0 no0Var = new no0(getParentActivity(), this.Da);
            this.k2 = no0Var;
            this.b1.addView(no0Var, rwe.o(-1, -2));
            this.b1.i(10, this.k2);
            this.b1.h(this.k2);
        }
    }

    public final ArrayList Q6() {
        lt1 lt1Var = this.D0;
        if (lt1Var != null) {
            return lt1Var.Q;
        }
        return null;
    }

    public final boolean Q7() {
        if (this.g2 != null && this.s4 == 0) {
            return true;
        }
        return false;
    }

    public final void Q8(ArrayList arrayList, long j, dy9 dy9Var, boolean z, int i) {
        if (z) {
            kba.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            hl.e3(new xn0(this, j, (byte) 3), 400L);
            dy9Var.dismiss();
        }
    }

    public final void Q9(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        wo8 wo8Var = new wo8(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            wo8Var.y2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        de0 de0Var = new de0(getParentActivity());
        ul ulVar = new ul(hl.M(160.0f), 4, de0Var, false);
        de0Var.setImageDrawable(ulVar);
        de0Var.addOnAttachStateChangeListener(new hp1(ulVar, (byte) 0));
        ulVar.j(j, false);
        wo8Var.z2 = true;
        wo8Var.w2 = de0Var;
        showDialog(wo8Var);
    }

    public final void Qa(View view, float f, float f2, boolean z) {
        a77 a77Var;
        int i;
        int i2;
        if (view instanceof fc2) {
            fc2 fc2Var = (fc2) view;
            a77Var = fc2Var.getMessageObject();
            fc2Var.h1 = f;
            fc2Var.i1 = f2;
            s57 s57Var = fc2Var.gb;
            float f3 = fc2Var.i1;
            s57Var.h = fc2Var.getTranslationX() + f;
            s57Var.i = f3;
            s57Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof fl1) {
            a77Var = ((fl1) view).getMessageObject();
        } else {
            a77Var = null;
        }
        int Y6 = Y6(a77Var);
        if ((a77Var == null || ((i2 = a77Var.D) != 30 && i2 != 18 && i2 != 25)) && Y6 >= 2 && Y6 != 20 && Y6 != 21) {
            if (a77Var == null || ((i = a77Var.D) != 27 && i != 30 && !a77Var.W4() && !a77Var.q4() && !a77.c3(a77Var.k))) {
                C4(a77Var, z, true);
                Jc();
                Fd(false);
            }
        }
    }

    public final void Qb() {
        a77 a77Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.o6;
            if (a77Var == null && sparseArrayArr[i].size() != 0) {
                a77Var = (a77) this.G6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        if (getParentActivity() != null && a77Var != null && ((a77.Q4(a77Var.k) || a77Var.g4()) && a77Var.F0() != null)) {
            TLRPC.Document F0 = a77Var.F0();
            zc4.H(this.currentAccount);
            File K = zc4.K(F0, null, false, true);
            TLRPC.Message message = a77Var.k;
            if (message != null && message.attachPath != null && (K == null || !K.exists())) {
                K = new File(a77Var.k.attachPath);
            }
            if (K != null && K.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!a77.K4(a77Var.k) && !a77Var.g4()) {
                    intent.setType(a77Var.t1());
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
                        intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity, sb.toString(), K));
                        intent.setFlags(1);
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(K));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131745179, null)), 500);
            }
        }
        A7();
        fd(0, true);
        Fd(false);
        sd();
    }

    public final void Qc() {
        float f;
        int i;
        a21 a21Var;
        cs1 cs1Var;
        pr1 pr1Var;
        if (this.ca && this.A0 != null) {
            float f2 = 0.0f;
            if (this.Oa <= 0 || this.db != 0.0f) {
                float r7 = r7(hl.M(7.0f));
                if (this.Bb) {
                    f = hl.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(r7, f);
                bs1 bs1Var = this.D1;
                if (bs1Var != null) {
                    i = hl.M(bs1Var.F * 35.0f);
                } else {
                    i = 0;
                }
                float T6 = (T6() * hl.M(43.0f)) + max + i;
                float f3 = this.R9;
                this.S9 = T6;
                this.R9 = s7(f5c.a) + hl.M(4.0f) + this.U9 + T6;
                if (this.actionBar.getVisibility() == 0 || this.Ca != null) {
                    this.R9 += this.actionBar.getMeasuredHeight();
                }
                this.T9 = 0;
                this.R9 = this.R9 + this.Za + this.V9;
                if (this.db != 0.0f && (pr1Var = this.a0) != null && pr1Var.getVisibility() == 0) {
                    float f4 = this.R9;
                    float measuredHeight = this.db * (this.a0.getMeasuredHeight() - hl.M(44.0f));
                    this.R9 = f4 - measuredHeight;
                    f2 = measuredHeight;
                }
                fl1 fl1Var = this.o3;
                if (fl1Var != null) {
                    fl1Var.setTranslationY(((this.A0.getTranslationY() + this.R9) + this.Z9) - hl.M(30.0f));
                    float f5 = this.R9;
                    float f6 = this.Z9;
                    this.R9 = f5 + f6;
                    this.T9 = (int) (this.T9 + f6);
                }
                gr1 gr1Var = this.m3;
                if (gr1Var != null) {
                    gr1Var.setTranslationY((((this.A0.getTranslationY() - f2) + this.R9) + this.X9) - hl.M(4.0f));
                }
                Sc();
                yq1 yq1Var = this.A0;
                if (yq1Var != null && this.C0 != null && this.D0 != null) {
                    int paddingTop = yq1Var.getPaddingTop();
                    int paddingBottom = this.A0.getPaddingBottom();
                    y5();
                    if (this.A0.getPaddingTop() != paddingTop || this.A0.getPaddingBottom() != paddingBottom) {
                        O7();
                    }
                    this.A0.setTopGlowOffset((int) ((this.R9 - this.T9) - hl.M(4.0f)));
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
                    if (!i8() && !this.R4 && this.yb == 0 && this.c8 != null && this.A0 != null && ((cs1Var = this.e2) == null || cs1Var.getVisibility() != 0)) {
                        this.A0.scrollBy(0, (int) (f3 - this.R9));
                    }
                }
                this.ca = false;
                w21 w21Var = w21.x;
                if (w21Var != null && (a21Var = w21Var.e) != null) {
                    a21Var.updatePosition();
                }
                y5();
            }
        }
    }

    public final void R4() {
        if (this.ob) {
            return;
        }
        if (a8()) {
            hl.V2(getParentActivity(), this.classGuid);
        } else {
            hl.W2(getParentActivity(), this.classGuid);
        }
    }

    public final void R5() {
        if (getParentActivity() != null && getParentActivity() != null && this.Y1 == null) {
            g41 g41Var = new g41(this, getParentActivity(), this, this.Da, (byte) 1);
            this.Y1 = g41Var;
            g41Var.T1 = a();
            g41 g41Var2 = this.Y1;
            g41Var2.c2 = true;
            g41Var2.W3 = new ts1(this);
        }
    }

    public final n05 R6() {
        cv1 cv1Var = this.Ca;
        if (cv1Var != null) {
            return cv1Var.R6();
        }
        return this.glassEngine;
    }

    public final void R8(tu0 tu0Var, String str) {
        if (ef7.s1(this.currentAccount).R2(true)) {
            tu0Var.run();
            n01.o(getParentActivity(), str, false, null);
            return;
        }
        jj.l0(getParentActivity(), this.Da, str, true, new jn1((byte) 0, tu0Var, this, str));
    }

    public final void R9(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        e1b v = e1b.v(this.currentAccount, false);
        if (l.longValue() > 0 && bool.booleanValue()) {
            z = true;
        }
        v.h0(j, j2, z, true);
    }

    public final void Ra(int i) {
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
                File r0 = hl.r0(null, false);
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
                ed4.g(e, true);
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
                if (gd2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                bb8 bb8Var = new bb8(0, z, true, this);
                if (this.g4 == 9) {
                    bb8Var.J = (byte) 1;
                    bb8Var.K = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !gd2.N(chat) && this.e.slowmode_enabled) {
                        bb8Var.J = (byte) 10;
                        bb8Var.K = true;
                    } else {
                        if (this.H5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        bb8Var.J = b;
                        bb8Var.K = z2;
                    }
                }
                bb8Var.Y = new rq9(this, (byte) 18);
                presentFragment(bb8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File t0 = hl.t0(false);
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
                    ed4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void Rb(int i, a77 a77Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
        String M0 = xd6.M0(2131745140, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                idVar.U = xd6.M0(2131754054, null);
            } else {
                String l = irb.l(new StringBuilder("+"), getUserConfig().f().phone, ka8.f());
                TLRPC.User user2 = this.f;
                idVar.U = hl.T2(xd6.a0("AreYouSureShareMyContactInfoUser", null, 2131754052, l, wv2.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            idVar.U = xd6.M0(2131754055, null);
        }
        alertDialog$Builder.j(xd6.M0(2131745181, null), new bf(this, i, a77Var, (byte) 3));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        showDialog(idVar);
    }

    public final void Rc(boolean z) {
        ik6 ik6Var;
        ArrayList arrayList;
        boolean z2;
        lt1 lt1Var;
        lt1 lt1Var2;
        v67 v67Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        a77 a77Var;
        ArrayList arrayList2 = new ArrayList(qu6.d0(this.currentAccount).Z0);
        if (this.Lb == null) {
            this.Lb = new ik6();
        }
        ik6 ik6Var2 = this.Kb;
        if (ik6Var2 == null) {
            this.Kb = new ik6();
        } else {
            ik6Var2.b();
        }
        this.D0.Q.clear();
        this.Lb.b();
        ik6 ik6Var3 = null;
        ik6 ik6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            ik6Var = this.P6;
            arrayList = this.M6;
            z2 = true;
            if (i >= size) {
                break;
            }
            a77 a77Var2 = (a77) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    a77Var = (a77) arrayList.get(i2);
                    if (a77.B0(a77Var.k) == a77.B0(a77Var2.k) && a77Var.e1() == a77Var2.e1()) {
                        break;
                    }
                    i2++;
                } else {
                    a77Var = null;
                    break;
                }
            }
            if (a77Var2.m1 == 0) {
                if (a77Var == null) {
                    a77Var2.K(true);
                } else {
                    a77Var2.z0 = a77Var.z0;
                    a77Var2.y0 = a77Var.y0;
                }
            }
            if (a77Var != null) {
                a77Var2.n2 = a77Var.n2;
                if (this.D0.O && a77Var2.m1 != 0) {
                    a77Var.N(a77Var2);
                } else {
                    a77Var2.N(a77Var);
                }
            } else if (a77Var2.m1 == 0) {
                int i3 = Gd;
                Gd = i3 + 1;
                a77Var2.m1 = i3;
            }
            a77Var2.W2 = null;
            TLRPC.Message message2 = a77Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            a77Var2.O3();
            if (a77Var2.z2()) {
                v67 v67Var2 = (v67) ik6Var.f(a77Var2.d1());
                if (v67Var2 == null) {
                    v67Var2 = new v67();
                    v67Var2.n = this.pb;
                    long c1 = a77Var2.c1();
                    v67Var2.a = c1;
                    ik6Var.k(c1, v67Var2);
                } else if (ik6Var3 == null || ik6Var3.h(a77Var2.c1()) < 0) {
                    if (ik6Var4 == null) {
                        ik6Var4 = new ik6();
                    }
                    ik6Var4.k(a77Var2.c1(), v67Var2);
                }
                ArrayList arrayList3 = v67Var2.d;
                if (ik6Var3 == null) {
                    ik6Var3 = new ik6();
                }
                ik6Var3.k(v67Var2.a, v67Var2);
                if (v67Var2.d(a77Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((a77) arrayList3.get(i4)).e1() != a77Var2.e1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(a77Var2);
                            break;
                        }
                    }
                }
            } else if (a77Var2.d1() != 0) {
                a77Var2.k.grouped_id = 0L;
                a77Var2.e = 0L;
            }
            this.D0.Q.add(a77Var2);
            this.Lb.k(a77Var2.e1(), a77Var2);
            i++;
        }
        if (ik6Var3 != null) {
            for (int i5 = 0; i5 < ik6Var3.m(); i5++) {
                v67 v67Var3 = (v67) ik6Var3.n(i5);
                Collections.sort(v67Var3.d, new ta((byte) 20));
                v67Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.F3 != null && TextUtils.isEmpty(this.I3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                a77 a77Var3 = (a77) arrayList.get(i6);
                if (a77Var3 != null && (message = a77Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= a77Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.F3.f(a77Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(a77Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            a77 a77Var4 = (a77) arrayList4.get(i8);
            if (!this.Lb.d(a77Var4.e1())) {
                a77Var4.W2 = null;
                TLRPC.Message message3 = a77Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.D0.Q.add(a77Var4);
                this.Lb.k(a77Var4.e1(), a77Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.D0.Q.size();
            lt1Var = this.D0;
            if (i9 >= size2) {
                break;
            }
            a77 a77Var5 = (a77) lt1Var.Q.get(i9);
            if (a77Var5.z2() && (v67Var = (v67) ik6Var.f(a77Var5.c1())) != null) {
                ArrayList arrayList5 = v67Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    a77 a77Var6 = (a77) arrayList5.get(size3);
                    if (a77Var6 != a77Var5 && !this.Lb.d(a77Var6.e1())) {
                        this.D0.Q.add(i9, a77Var6);
                        this.Lb.k(a77Var6.e1(), a77Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(lt1Var.Q, new ta((byte) 21));
        a77 a77Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.D0.Q.size();
            lt1Var2 = this.D0;
            if (i10 >= size4) {
                break;
            }
            a77 a77Var8 = (a77) lt1Var2.Q.get(i10);
            if (this.pb && a77Var8 != null && i10 == 0) {
                Ua(i10, a77Var8);
                i10++;
            }
            if (!this.pb && a77Var7 != null && a77Var8.X != a77Var7.X) {
                Ua(i10, a77Var7);
                i10++;
            }
            ik6 ik6Var5 = this.Kb;
            int i11 = a77Var8.X;
            ArrayList arrayList6 = (ArrayList) ik6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = se4.t(this.Kb, i11);
            }
            arrayList6.add(a77Var8);
            if (this.pb && a77Var7 != null && i11 != a77Var7.X) {
                Ua(i10, a77Var8);
                i10++;
            }
            if (!this.pb && i10 >= this.D0.Q.size() - 1) {
                Ua(this.D0.Q.size(), a77Var8);
                i10++;
            }
            i10++;
            a77Var7 = a77Var8;
        }
        lt1Var2.P = qu6.d0(this.currentAccount).Z1();
        if (z) {
            this.D0.O();
            this.D0.J(true);
            if (this.D0.O ? getMediaDataController().M0 == 0 || !this.D0.Q.isEmpty() : !this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                z2 = false;
            }
            rc(z2);
            if (this.A0 != null) {
                T5(false);
                if (this.D0.O ? getMediaDataController().M0 != 0 || !this.D0.Q.isEmpty() : this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                    this.f1.setVisibility(8);
                    this.A0.setEmptyView(null);
                    return;
                }
                this.A0.setEmptyView(this.f1);
                yq1 yq1Var = this.A0;
                yq1Var.N0(yq1Var.z1());
            }
        }
    }

    public final void S4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.S4():void");
    }

    public final void S5(a77 a77Var, v67 v67Var, boolean z) {
        jm1 jm1Var;
        if (a77Var == null) {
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
        jm1 jm1Var2 = new jm1(this, (byte) 19);
        if (z) {
            jm1Var = new jm1(this, (byte) 20);
        } else {
            jm1Var = null;
        }
        jm1 jm1Var3 = jm1Var;
        jj.y(this, user, chat, encryptedChat, chatFull, j, a77Var, this.o6, v67Var, c, i, null, jm1Var2, jm1Var3, this.Da);
    }

    public final v67 S6(long j) {
        return (v67) this.P6.f(j);
    }

    public final boolean S7() {
        if (!qia.D0 && !this.Mb) {
            return false;
        }
        return true;
    }

    public final void S8(tu0 tu0Var, String str) {
        if (ef7.s1(this.currentAccount).R2(false)) {
            tu0Var.run();
            getParentActivity();
            n01.p(str);
            return;
        }
        jj.l0(getParentActivity(), this.Da, str, false, new jn1((byte) 1, tu0Var, this, str));
    }

    public final void S9(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = xd6.M0(2131746010, null);
        if (gd2.p0(this.e)) {
            i = 2131746014;
        } else {
            i = 2131746015;
        }
        SpannableStringBuilder T2 = hl.T2(xd6.a0(null, null, i, ig3.s(j)));
        if (l.longValue() > 0) {
            str = xd6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        jj.f0(parentActivity, M0, T2, str, xd6.M0(2131751774, null), new hn1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void Sa(int r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Sa(int):void");
    }

    public final boolean Sb() {
        if (T7() && this.F5 == null && this.H5 == null) {
            if (this.g4 != 8 && T7() && this.e != null) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.e.id, 1L);
                if (this.g4 != 8) {
                    if (f != null) {
                        if (f.closed && !gd2.i(this.currentAccount, this.e, f)) {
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

    public final void Sc() {
        int i;
        fr1 fr1Var = this.n3;
        if (fr1Var == null) {
            return;
        }
        fr1Var.setTranslationX(m7() / 2.0f);
        this.n3.setTranslationY((((this.A0.getTranslationY() + this.R9) + this.Y9) - hl.M(4.0f)) + hl.M(28.0f));
        float i2 = Utilities.i(hl.y1(this.Y9, -this.n3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.n3.setAlpha(this.x3 * i2);
        fr1 fr1Var2 = this.n3;
        if (this.x3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        fr1Var2.setVisibility(i);
        float S1 = hl.S1(0.5f, 1.0f, i2);
        this.n3.setScaleX(S1);
        this.n3.setScaleY(S1);
    }

    public final void T4(int i, View view, boolean z) {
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

    public final void T5(boolean z) {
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
                this.m1.addView(this.f1, 3, rwe.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.f1.setTranslationX(m7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.D0.O) {
                TextView textView = new TextView(getParentActivity());
                this.q2 = textView;
                textView.setText(xd6.M0(2131747933, null));
                this.q2.setTextSize(1, 14.0f);
                this.q2.setGravity(17);
                vsb.X(this.q2, xrb.Zc, getResourceProvider());
                this.q2.setBackground(new by9(this.q2, this.m1, hl.M(6.0f), getThemedPaint("paintChatActionBackground")));
                this.q2.setTypeface(hl.o());
                this.q2.setPadding(hl.M(10.0f), hl.M(2.0f), hl.M(10.0f), hl.M(3.0f));
                this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (Z7()) {
                r49 r49Var = new r49(getParentActivity(), this.g4, this.s4, this.f4, getResourceProvider());
                this.j1 = r49Var;
                int M = hl.M(24.0f);
                r49 r49Var2 = this.j1;
                qt1 qt1Var = this.m1;
                Paint themedPaint = getThemedPaint("paintChatActionBackground");
                int i3 = xrb.a;
                r49Var.setBackground(new by9(r49Var2, qt1Var, M, themedPaint));
                this.f1.addView(this.j1, rwe.e(-2, -2, 17));
                this.l1.d(this.j1, this.m1, new rm0((byte) 23), false);
            } else if (this.g4 == 6) {
                Activity parentActivity = getParentActivity();
                TL_account.TL_businessChatLink tL_businessChatLink = this.e4;
                trb resourceProvider = getResourceProvider();
                ?? linearLayout = new LinearLayout(parentActivity);
                linearLayout.setOrientation(1);
                int i4 = xrb.Zc;
                xrb.v0(i4, resourceProvider);
                xrb.u0(i4);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231101);
                linearLayout.addView(imageView, rwe.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                vsb.X(textView2, i4, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(hl.M(208.0f));
                textView2.setText(hl.T2(xd6.M0(2131752675, null)));
                linearLayout.addView(textView2, rwe.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                vsb.X(textView3, i4, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(hl.M(208.0f));
                String str2 = tL_businessChatLink.link;
                s41[] s41VarArr = s41.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(xrb.Z(503316480, 503316480, 5, 5));
                textView3.setPadding(hl.M(7.0f), 0, hl.M(7.0f), 0);
                textView3.setOnClickListener(new t(tL_businessChatLink, this, (byte) 26));
                linearLayout.addView(textView3, rwe.t(-2, -2, 49, 17, 0, 17, 17));
                this.k1 = linearLayout;
                linearLayout.setBackground(new by9(this.k1, this.m1, hl.M(24.0f), getThemedPaint("paintChatActionBackground")));
                this.f1.addView(this.k1, rwe.e(-2, -2, 17));
            } else if ((this.aa != null && this.f != null && !this.n) || (this.t8 != null && a() != getUserConfig().e() && ((this.t8.contact_require_premium && !getUserConfig().p()) || this.t8.send_paid_messages_stars > e1b.v(this.currentAccount, false).m().amount))) {
                this.h1 = new wp1(this, getParentActivity(), this.currentAccount, this.aa, this.Da);
                Uc();
                this.h1.setListener(new gl1(this, (byte) 0));
                LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                this.g1 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g1.setGravity(17);
                this.g1.addView(this.h1, rwe.e(-2, -2, 17));
                this.f1.addView(this.g1, rwe.e(-1, -2, 17));
                TLRPC.UserFull userFull = this.t8;
                if (userFull != null && (tL_businessIntro2 = userFull.business_intro) != null) {
                    this.h1.c(tL_businessIntro2.title, tL_businessIntro2.description);
                    this.h1.setSticker(this.t8.business_intro.sticker);
                }
                Tc();
            } else if (this.h == null) {
                if (this.x4 && this.g4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    qt1 qt1Var2 = this.m1;
                    av1 av1Var = this.Da;
                    LinearLayout linearLayout3 = new LinearLayout(parentActivity2);
                    int M2 = hl.M(18.0f);
                    if (av1Var != null) {
                        paint = av1Var.d("paintChatActionBackground");
                    } else {
                        paint = null;
                    }
                    if (paint == null) {
                        paint = xrb.T0("paintChatActionBackground");
                    }
                    int i5 = xrb.a;
                    linearLayout3.setBackground(new by9(linearLayout3, qt1Var2, M2, paint));
                    linearLayout3.setPadding(hl.M(16.0f), hl.M(12.0f), hl.M(16.0f), hl.M(12.0f));
                    linearLayout3.setOrientation(1);
                    de0 de0Var = new de0(parentActivity2);
                    if (xrb.g1(av1Var)) {
                        i = xrb.Ja;
                    } else {
                        i = xrb.Zc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    tn8.v(textView4, 1, 15.0f);
                    vsb.X(textView4, i, av1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(hl.M(210.0f));
                    textView4.setText(xd6.M0(2131754257, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    vsb.X(textView5, i, av1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(hl.M(160.0f));
                    textView5.setText(xd6.M0(2131743668, null));
                    linearLayout3.addView(de0Var, rwe.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout3.addView(textView4, rwe.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout3.addView(textView5, rwe.r(-2, -2, 1));
                    TLRPC.Document V = qu6.d0(wec.t0).V("🥳");
                    if (V != null) {
                        dkb d = yp3.d(V.thumbs, xrb.c7, 0.2f, false);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        de0Var.o(mp5.b(V), null, "tgs", d, null);
                    }
                    this.f1.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!i8() && this.g4 == 0 && (((user2 = this.f) != null && user2.self) || ((chat = this.e) != null && chat.creator && !gd2.V(chat)))) {
                    Activity parentActivity3 = getParentActivity();
                    qt1 qt1Var3 = this.m1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    o82 o82Var = new o82(parentActivity3, qt1Var3, i2, this.Da);
                    this.n1 = o82Var;
                    this.f1.addView(o82Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.n1.setStatusText(hl.T2(xd6.M0(2131749184, null)));
                    }
                } else {
                    if (i8() && this.g4 == 0) {
                        str = this.v4 ? xd6.M0(2131747949, null) : xd6.M0(2131747891, null);
                    } else if (this.g4 == 1) {
                        str = xd6.M0(2131747884, null);
                    } else {
                        TLRPC.User user3 = this.f;
                        if (user3 != null) {
                            long j = user3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && ef7.K2(user3)) {
                                str = xd6.M0(2131749295, null);
                            }
                        }
                        if (this.g4 != 8 && ((user = this.f) == null || user.self || user.deleted || this.n)) {
                            str = xd6.M0(2131747916, null);
                        }
                    }
                    if (str == null) {
                        this.h1 = new xp1(this, getParentActivity(), this.currentAccount, this.aa, this.Da);
                        Uc();
                        this.h1.setListener(new gl1(this, (byte) 1));
                        TLRPC.UserFull userFull2 = this.t8;
                        if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null) {
                            this.h1.c(tL_businessIntro.title, tL_businessIntro.description);
                            this.h1.setSticker(this.t8.business_intro.sticker);
                        }
                        LinearLayout linearLayout4 = new LinearLayout(getParentActivity());
                        this.g1 = linearLayout4;
                        linearLayout4.setOrientation(1);
                        this.g1.setGravity(17);
                        this.g1.addView(this.h1, rwe.e(-2, -2, 17));
                        this.f1.addView(this.g1, rwe.e(-1, -2, 17));
                        Tc();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.q2 = textView6;
                    textView6.setText(str);
                    this.q2.setTextSize(1, 14.0f);
                    this.q2.setGravity(17);
                    vsb.X(this.q2, xrb.Zc, getResourceProvider());
                    this.q2.setBackground(new by9(this.q2, this.m1, hl.M(30.0f), getThemedPaint("paintChatActionBackground")));
                    this.q2.setTypeface(hl.o());
                    this.q2.setPadding(hl.M(9.0f), hl.M(2.0f), hl.M(9.0f), hl.M(3.0f));
                    this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.n1 = new o82(getParentActivity(), this.m1, 0, this.Da);
                int i6 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                o82 o82Var2 = this.n1;
                TLRPC.User user4 = this.f;
                if (i6 == 0) {
                    o82Var2.setStatusText(xd6.a0(null, null, 2131751090, jfc.k(user4, true)));
                } else {
                    o82Var2.setStatusText(xd6.a0(null, null, 2131751091, jfc.k(user4, true)));
                }
                this.f1.addView(this.n1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final float T6() {
        cv1 cv1Var = this.Ca;
        if (cv1Var != null) {
            this = cv1Var;
        }
        mr1 mr1Var = this.E1;
        if (mr1Var == null) {
            return 0.0f;
        }
        return mr1Var.b;
    }

    public final boolean T7() {
        if (!gd2.c0(this.e) || this.x4) {
            if (gd2.p0(this.e) && c() == 0 && !this.i4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void T8(java.lang.String r9, defpackage.a77 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.T8(java.lang.String, a77, boolean):void");
    }

    public final void T9(long j, long j2) {
        e1b.v(this.currentAccount, false).z(j, j2, new um1(this, j, j2, (byte) 0));
    }

    public final boolean Ta(TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline) {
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
                if ((eVar instanceof cv1) && ((cv1) eVar).l6 == this.y8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = ig3.B(this.y8);
                long j = this.y8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = ig3.D(j);
                    long j2 = this.y8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                A4();
                presentFragment(new cv1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final void Tb() {
        if (getParentActivity() == null) {
            return;
        }
        e31.b0(this).t(xd6.M0(2131743480, null), this.Da).j();
    }

    public final void Tc() {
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
                yp1 yp1Var = new yp1(this, getResourceProvider(), getParentActivity());
                this.i1 = yp1Var;
                c3f.b(yp1Var, 0.02f, 1.2f);
                this.i1.setOnClickListener(new nl1(this, (byte) 14));
            }
            yp1 yp1Var2 = this.i1;
            if (yp1Var2 != null) {
                if (!z) {
                    yp1Var2.setVisibility(8);
                    return;
                }
                yp1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.t8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.t8.business_intro.title)) {
                    i = 2131749247;
                } else {
                    i = 2131749248;
                }
                String a0 = xd6.a0(null, null, i, jfc.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    vv8 vv8Var = new vv8(a0.substring(indexOf2, indexOf));
                    if (vv8Var.c != -1) {
                        vv8Var.c = -1;
                        vv8Var.invalidateSelf();
                    }
                    vv8Var.a(503316480);
                    vv8Var.setBounds(0, 0, vv8Var.getIntrinsicWidth(), hl.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(vv8Var), indexOf2, indexOf, 33);
                }
                this.i1.setCustomText(spannableStringBuilder);
                this.i1.setOverrideTextMaxWidth(ni5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.i1.getParent() != null && (!z || this.i1.getParent() != this.g1)) {
                    ((ViewGroup) this.i1.getParent()).removeView(this.i1);
                }
                if (z) {
                    ViewParent parent = this.i1.getParent();
                    LinearLayout linearLayout = this.g1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.i1, rwe.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
            }
        }
    }

    public final boolean U4() {
        boolean z;
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && chatFull.boosts_unrestrict > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            hl.u1(getParentActivity().getCurrentFocus());
            s66.o1(this, this.S1, this.T1, this.l6, false);
        }
        return z;
    }

    public final int U6(a77 a77Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        fc2 fc2Var = this.K9;
        if (fc2Var == null) {
            fc2 fc2Var2 = new fc2(getParentActivity(), this.currentAccount, true, this.bb, this.Da);
            this.K9 = fc2Var2;
            fc2Var = fc2Var2;
        }
        if (this.e == null && !jfc.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        fc2Var.f6 = z2;
        fc2 fc2Var3 = this.K9;
        int i = this.g4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        fc2Var3.h6 = z3;
        if (i == 3 && this.ob) {
            z4 = true;
        } else {
            z4 = false;
        }
        fc2Var3.i6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        fc2Var3.j6 = z5;
        if (gd2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        fc2Var3.k6 = z6;
        this.K9.W6 = Q7();
        this.K9.X6 = d8();
        this.K9.Y6 = c8();
        return this.K9.r0(a77Var, (v67) this.P6.f(a77Var.c1()), z);
    }

    public final boolean U7() {
        return jfc.w(this.f);
    }

    public final void U8(String str) {
        o.c(str, this.currentAccount, this.m1, null, this.Da);
    }

    public final void U9(ArrayList arrayList) {
        j5c j5cVar;
        if (arrayList != null && (j5cVar = this.g2) != null && j5cVar.U) {
            for (int i = 0; i < arrayList.size(); i++) {
                a77 a77Var = (a77) arrayList.get(i);
                if (a77Var != null && a77Var.D == 36) {
                    TLRPC.MessageMedia n1 = a77.n1(a77Var.k);
                    ConcurrentHashMap concurrentHashMap = z4d.a;
                    if (n1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!a77Var.U2) {
                            a77Var.U2 = true;
                            a77Var.n0(null);
                        }
                    }
                }
                if (a77Var != null && a77Var.P2() && !a77Var.O3() && a77Var.c1() != 0 && !a77Var.U2) {
                    a77Var.U2 = true;
                    a77Var.n0(null);
                }
            }
        }
    }

    public final void Ua(int i, a77 a77Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = xd6.u(a77Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(a77Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        a77 a77Var2 = new a77(this.currentAccount, tL_message, false, false);
        a77Var2.D = 10;
        a77Var2.U = 1;
        a77Var2.l0 = true;
        a77Var2.m1 = q7(a77Var.X);
        this.D0.Q.add(i, a77Var2);
    }

    public final void Ub(fc2 fc2Var) {
        if (getParentActivity() != null && fc2Var != null && fc2Var.M9 != null && fc2Var.getPrimaryMessageObject() != null && fc2Var.getPrimaryMessageObject().k != null && fc2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().Y3.getBoolean("bizbothint", false)) {
            getMessagesController().Y3.edit().putBoolean("bizbothint", true).apply();
            if (!this.Jb) {
                this.Jb = true;
                if (this.O1 != null) {
                    return;
                }
                ni5 ni5Var = new ni5(getParentActivity(), 3);
                ni5Var.q(true);
                ni5Var.L = Layout.Alignment.ALIGN_NORMAL;
                ni5Var.d = -1L;
                ni5Var.U = true;
                ni5Var.e = true;
                ni5Var.j(true);
                ni5Var.r(8.0f);
                this.O1 = ni5Var;
                ni5Var.u(hl.T2(xd6.M0(2131748344, null)));
                this.O1.l(this.L);
                ni5 ni5Var2 = this.O1;
                ni5Var2.h = ni5.a(ni5Var2.getText(), this.O1.getTextPaint());
                this.m1.addView(this.O1, rwe.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.m1.post(new lj1(this, fc2Var, (byte) 5));
            }
        }
    }

    public final void Uc() {
        boolean z;
        int i;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        String a0;
        if (this.h1 == null) {
            return;
        }
        String str = null;
        if (gd2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().u1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !gd2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = xd6.a0(null, null, 2131743994, ig3.s(-j2), xd6.E(j, ','));
                } else {
                    a0 = xd6.a0(null, null, 2131743977, ig3.s(-j2));
                }
                SpannableStringBuilder R2 = hl.R2(h3b.T0(a0, 1.0f, null));
                if (i2 > 0) {
                    str = xd6.M0(2131748218, null);
                }
                this.h1.b(true, true, R2, str, new View.OnClickListener(this) {
                    public final cv1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r4;
                        long j3 = j;
                        cv1 cv1Var = this.b;
                        switch (b) {
                            case 0:
                                cv1Var.H9(j3);
                                return;
                            default:
                                cv1Var.I9(j3);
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
                    ga2 ga2Var = this.h1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().M3()) {
                        i = 2131748327;
                    } else {
                        i = 2131748328;
                    }
                    ga2Var.b(z2, false, hl.T2(xd6.a0(null, null, i, ig3.s(this.l6))), xd6.M0(2131748284, null), new x00((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    ga2 ga2Var2 = this.h1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ga2Var2.b(z, false, hl.R2(h3b.T0(xd6.a0(null, null, 2131748326, ig3.s(this.l6), xd6.E(this.t8.send_paid_messages_stars, ',')), 1.0f, null)), xd6.M0(2131748218, null), new View.OnClickListener(this) {
                        public final cv1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r4;
                            long j32 = j3;
                            cv1 cv1Var = this.b;
                            switch (b) {
                                case 0:
                                    cv1Var.H9(j32);
                                    return;
                                default:
                                    cv1Var.I9(j32);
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

    public final void V4() {
        fc2 fc2Var;
        at1 at1Var;
        int i;
        if (!this.Kc && this.U3 && this.A0.H && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof fc2) {
                        fc2Var = (fc2) childAt;
                        if (fc2Var.getMessageObject() != null && fc2Var.getMessageObject().k != null && fc2Var.getMessageObject().k.video_processing_pending) {
                            if (fc2Var.getCurrentPosition() != null) {
                                if (fc2Var.getMessageObject() != null && (fc2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = fc2Var.getCurrentPosition().l;
                                    if (fc2Var.getMessageObject().O3()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            fc2Var.getLocationInWindow(iArr);
                            float timeY = fc2Var.getTimeY() + iArr[1];
                            if (timeY >= hl.M(240.0f) && timeY <= (hl.q.y - hl.M(25.0f)) - hl.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    fc2Var = null;
                    break;
                }
            }
            if (fc2Var != null) {
                this.Kc = true;
                at1 at1Var2 = new at1(this, getParentActivity());
                at1Var2.q(true);
                at1Var2.L = Layout.Alignment.ALIGN_CENTER;
                at1Var2.d = 3500L;
                at1Var2.U = true;
                at1Var2.e = true;
                at1Var2.h = hl.M(150.0f);
                at1Var2.r(8.0f);
                this.Q1 = at1Var2;
                at1Var2.u(xd6.M0(2131743245, null));
                this.Q1.l(this.L);
                this.m1.addView(this.Q1, rwe.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                fc2Var.getLocationInWindow(iArr);
                this.R1 = fc2Var.getTimeY() + iArr[1];
                this.Q1.setTranslationY(((-at1Var.getTop()) - hl.M(120.0f)) + this.R1);
                this.Q1.p(0.0f, (fc2Var.N9 / 2.0f) + (-hl.M(16.0f)) + iArr[0] + fc2Var.P9);
                this.Q1.w();
                return;
            }
            hl.r(new my(this, (byte) 11));
            hl.e3(new my(this, (byte) 11), 2000L);
        }
    }

    public final void V5() {
        if (this.X3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.g4;
        if (i == 3) {
            tL_message.message = xd6.M0(2131745614, null);
        } else if (i == 9) {
            tL_message.message = xd6.M0(2131742443, null);
        } else {
            tL_message.message = xd6.M0(2131752644, null);
        }
        tL_message.id = 0;
        a77 a77Var = new a77(this.currentAccount, tL_message, false, false);
        this.X3 = a77Var;
        a77Var.D = 10;
        a77Var.U = 1;
    }

    public final boolean V7() {
        if (this.g4 == 1) {
            return true;
        }
        return false;
    }

    public final void V8(String str) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", wv2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void V9() {
        this.R4 = true;
        if (this.E6) {
            uh7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new n30(messagesStorage, c(), this.l6, new en1(this, (byte) 1), (byte) 11));
            return;
        }
        uh7 messagesStorage2 = getMessagesStorage();
        TLRPC.TL_messages_getUnreadMentions tL_messages_getUnreadMentions = new TLRPC.TL_messages_getUnreadMentions();
        tL_messages_getUnreadMentions.peer = getMessagesController().j1(this.l6);
        tL_messages_getUnreadMentions.limit = 1;
        if (this.x4) {
            tL_messages_getUnreadMentions.top_msg_id = (int) this.s4;
            tL_messages_getUnreadMentions.flags |= 1;
        }
        tL_messages_getUnreadMentions.add_offset = this.D6 - 1;
        getConnectionsManager().sendRequest(tL_messages_getUnreadMentions, new ql(this, messagesStorage2, (byte) 15));
    }

    public final void Va(Bundle bundle, a77 a77Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && gd2.V(chat) && !gd2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().M0(Long.valueOf(this.e.linked_monoforum_id)) != null && !gd2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                ef7 messagesController = getMessagesController();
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
        TLRPC.Message message = a77Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = ig3.n(peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final void Vb(boolean z, boolean z2) {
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
        if (this.J0 != null && X7()) {
            TLRPC.Chat chat = this.e;
            if (!chat.in_news && gd2.r0(chat)) {
                i3 = xrb.Ji;
            } else {
                i3 = xrb.Fi;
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
                ur1 ur1Var = this.E0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ur1Var, property, 0.1f);
                ur1 ur1Var2 = this.E0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ur1Var2, property2, 0.1f);
                ur1 ur1Var3 = this.E0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(ur1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.J0, property, 1.0f), ObjectAnimator.ofFloat(this.J0, property2, 1.0f), ObjectAnimator.ofFloat(this.J0, property3, 1.0f));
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
        ur1 ur1Var4 = this.E0;
        if (!z && !this.F0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        ur1Var4.setVisibility(i2);
        v86 v86Var = this.G0;
        if (z || !this.F0) {
            i4 = 4;
        }
        v86Var.setVisibility(i4);
        ur1 ur1Var5 = this.E0;
        if (!z && !this.F0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        ur1Var5.setScaleX(f3);
        v86 v86Var2 = this.G0;
        if (!z && this.F0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        v86Var2.setScaleX(f4);
        ur1 ur1Var6 = this.E0;
        if (!z && !this.F0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        ur1Var6.setScaleY(f5);
        v86 v86Var3 = this.G0;
        if (!z && this.F0) {
            f8 = 1.0f;
        }
        v86Var3.setScaleY(f8);
        ur1 ur1Var7 = this.E0;
        if (!z && !this.F0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        ur1Var7.setAlpha(f6);
        v86 v86Var4 = this.G0;
        if (!z && this.F0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        v86Var4.setAlpha(f7);
    }

    public final void Vc(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Vc(boolean):void");
    }

    public final void W4(boolean z) {
        if (this.f7 == 0) {
            if (z && !this.g7.isEmpty()) {
                this.f7 = System.currentTimeMillis();
            } else {
                this.f7 = 1L;
            }
            f8();
            yq1 yq1Var = this.A0;
            if (yq1Var != null) {
                yq1Var.invalidate();
            }
        }
    }

    public final void W5() {
        if (this.Y3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = xd6.M0(2131742444, null);
        tL_message.id = 0;
        a77 a77Var = new a77(this.currentAccount, tL_message, false, false);
        this.Y3 = a77Var;
        a77Var.D = 10;
        a77Var.U = 1;
    }

    public final u8a W6() {
        ?? obj = new Object();
        int i = this.g4;
        if (i == 9) {
            obj.b = this.Sa;
        }
        if (i == 5) {
            String str = this.f4;
            int c7 = c7();
            obj.c = str;
            obj.a = c7;
        }
        return new u8a(obj);
    }

    public boolean W7() {
        if (this.m1.getKeyboardHeight() > hl.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void W8(TLRPC.ReactionCount reactionCount) {
        L5(true);
        g0a.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Da);
    }

    public final void W9(boolean z) {
        TLRPC.Chat chat;
        if (this.Ga == null && (chat = this.e) != null && gd2.k(chat) && this.a0 != null && !gd2.p0(this.e)) {
            TLRPC.TL_channels_sendAsPeers L1 = getMessagesController().L1(this.l6, false);
            this.Ga = L1;
            if (L1 != null) {
                this.a0.J2(false, z);
            }
        }
    }

    public final boolean Wa(View view, RectF rectF) {
        if (rectF != null && this.A0 != null && view != null) {
            RectF rectF2 = this.yc;
            rectF2.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
            return !rectF2.intersect(rectF);
        }
        return false;
    }

    public final void Wb(Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = xd6.M0(2131752686, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131752687, null);
        alertDialog$Builder.j(xd6.M0(2131751363, null), new td(runnable, (byte) 5));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        showDialog(idVar);
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, getResourceProvider());
        }
    }

    public final void Wc() {
        a77 a77Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                yq1 yq1Var = this.A0;
                if (yq1Var != null) {
                    int childCount = yq1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.A0.getChildAt(i);
                        if (childAt instanceof fc2) {
                            a77Var = ((fc2) childAt).getMessageObject();
                        } else {
                            a77Var = null;
                        }
                        if (a77Var != null && a77Var.e1() < 0) {
                            long j = a77Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.z();
                return;
            }
            a77 a77Var2 = SecretMediaViewer.d().g0;
            if (a77Var2 != null && !a77Var2.N3()) {
                MediaController.z();
                a77Var2.e1();
            }
        }
    }

    @Override
    public final void X(float f, int i) {
        if (i == 2 && f == 0.0f) {
            ik8 ik8Var = this.Cd;
            if (ik8Var != null) {
                this.m1.removeView(ik8Var);
                this.Cd = null;
            }
            pr1 pr1Var = this.a0;
            if (pr1Var != null) {
                pr1Var.o1();
            }
        }
    }

    public final void X4(CharSequence charSequence) {
        boolean z;
        TLRPC.WebPage webPage;
        a77 a77Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        a77 a77Var2 = this.H5;
        if (a77Var2 != null && (message = a77Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.x5 != null && a77Var2 != null) {
            int i = a77Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.Y5) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            hl.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (e77.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                    }
                }
                if (z) {
                    this.Y5 = null;
                    pr1 pr1Var = this.a0;
                    if (pr1Var != null) {
                        pr1Var.M3 = null;
                        pr1Var.N3 = true;
                    }
                    e77 e77Var = this.x5;
                    if (e77Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = pr1Var.getFieldText();
                        a77 a77Var3 = this.F5;
                        if (a77Var3 == this.m4) {
                            a77Var = null;
                        } else {
                            a77Var = a77Var3;
                        }
                        e77Var.e(i2, null, fieldText, a77Var, this.D5, this.H5);
                    }
                    A6();
                    C6();
                }
            }
        }
    }

    public final boolean X5(android.view.View r91, boolean r92, boolean r93, float r94, float r95, boolean r96, boolean r97, boolean r98) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.X5(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final boolean X7() {
        if (gd2.V(this.e) && !i8() && this.g4 == 0 && getMessagesController().E3()) {
            return true;
        }
        return false;
    }

    public final void X8(fc2 fc2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        jw5 L = jw5.L(this, fc2Var);
        dy9 dy9Var = new dy9(getParentActivity(), this.Da);
        L.p = new fm1(dy9Var, (byte) 0);
        if (z && getMessagesController().l4.v0.f) {
            L.b(2131231281, xd6.M0(2131742640, null), new jl1(this, str, (byte) 4), false);
        }
        L.b(2131232111, xd6.M0(2131742795, null), new om1(this, dy9Var, str, (byte) 1), false);
        if (z) {
            L.b(2131232362, xd6.M0(2131742513, null), new jl1(this, str, (byte) 5), false);
            L.k();
            TLRPC.User user = userArr[0];
            if (user != null) {
                L.j(this.currentAccount, user.id, new lj1(this, userArr, (byte) 6));
            } else {
                L.p(13, -1, xd6.M0(2131742841, null));
            }
        }
        dy9Var.e(L);
        dy9Var.f(fc2Var, characterStyle, null, false);
        showDialog(dy9Var);
    }

    public final void X9(a77 a77Var, boolean z, boolean z2) {
        if (a77Var != null && a77Var.q4()) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = a77Var.R0;
            tL_messages_clickSponsoredMessage.media = z;
            tL_messages_clickSponsoredMessage.fullscreen = z2;
            getConnectionsManager().sendRequest(tL_messages_clickSponsoredMessage, null);
        }
    }

    public final void Xa() {
        br1 br1Var;
        if (this.yb != 0 && !this.wb && (br1Var = this.C0) != null) {
            br1Var.G = true;
        }
        if (this.Bb) {
            this.Bb = false;
            M7();
        }
        this.yb = 0;
        this.zb = Integer.MIN_VALUE;
    }

    public final void Xb(int i) {
        int i2;
        if (getParentActivity() != null && this.e != null) {
            TextPaint textPaint = new TextPaint(1);
            jl9.o(textPaint, hl.M(15.0f));
            int i3 = 0;
            SpannableStringBuilder T2 = hl.T2(xd6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, hl.M(120.0f), TextUtils.TruncateAt.END)));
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
                e31 b0 = e31.b0(this);
                b0.getClass();
                gh8 gh8Var = new gh8(b0.X(), b0.c, null, T2);
                gh8Var.c.f(i3, 24, 24, null);
                w21 b = b0.b(gh8Var, 1780);
                b.l = true;
                a21 a21Var = b.e;
                a21Var.pillStyle = true;
                a21Var.f();
                b.a = 1313167187;
                b.j();
                return;
            }
            if (i == 2131752271) {
                i2 = 2131232462;
            } else if (i == 2131752488) {
                i2 = 2131232453;
            } else {
                i2 = 2131232454;
            }
            Drawable mutate = getParentActivity().getResources().getDrawable(i2).mutate();
            e31 b02 = e31.b0(this);
            b02.getClass();
            w21 b2 = b02.b(new gh8(b02.X(), b02.c, mutate, T2), 1780);
            b2.l = true;
            a21 a21Var2 = b2.e;
            a21Var2.pillStyle = true;
            a21Var2.f();
            b2.a = 1313167187;
            b2.j();
        }
    }

    public final void Xc(a77 a77Var, boolean z) {
        if (this.D0 == null) {
            return;
        }
        getNotificationCenter().d(new jc7(this, a77Var, z, (byte) 9));
    }

    public final void Y4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Y4():void");
    }

    public final int Y6(defpackage.a77 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Y6(a77):int");
    }

    public final boolean Y7() {
        if (this.e != null) {
            return getMessagesController().m2(this.e);
        }
        ef7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.t8;
        messagesController.getClass();
        return ef7.Q2(userFull);
    }

    public final void Y8(Object[] objArr, p8b p8bVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                e31 e31Var = new e31(p8bVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744493;
                } else {
                    i = 2131744494;
                }
                w21 q = e31Var.q(document, xd6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final eq1 Y9(fc2 fc2Var, CharacterStyle characterStyle) {
        m01 m01Var = this.tc;
        if (m01Var != null) {
            m01Var.a(true);
            this.tc = null;
        }
        if (characterStyle != null && fc2Var != null && fc2Var.getMessageObject() != null) {
            eq1 eq1Var = new eq1(this, fc2Var.getMessageObject().e1(), characterStyle, fc2Var, (byte) 0);
            this.tc = eq1Var;
            return eq1Var;
        }
        this.tc = null;
        return null;
    }

    public final void Ya() {
        int i;
        this.V4.clear();
        this.X4.clear();
        this.Z4 = 0;
        this.d5 = 0;
        this.e5 = 0;
        fd(0, true);
        qu6 mediaDataController = getMediaDataController();
        long a = a();
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull == null) {
            i = 0;
        } else {
            i = chatFull.pinned_msg_id;
        }
        mediaDataController.T0(0, i, a);
        this.f5 = true;
        gd();
    }

    public final void Yb() {
        TLRPC.Chat chat = this.e;
        if (chat != null) {
            boolean n0 = gd2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (gd2.N(chat2)) {
                    fe5 fe5Var = new fe5(a());
                    fe5Var.m0 = this;
                    presentFragment(fe5Var);
                    return;
                }
                return;
            } else if (gd2.w(1, chat2)) {
                yh1 yh1Var = new yh1(a());
                yh1Var.m0 = this;
                presentFragment(yh1Var);
                return;
            } else {
                return;
            }
        }
        this.Aa = new ye2(this, this.Da);
        this.A0.setOnInterceptTouchListener(new rm0((byte) 24));
        Hb(this.m1, false);
        showDialog(this.Aa, new ml1(this, (byte) 1));
    }

    public final void Yc(a77 a77Var, boolean z) {
        a77 a77Var2;
        if (this.D0 != null && this.fragmentView != null) {
            v67 v67Var = (v67) this.P6.f(a77Var.c1());
            if (v67Var != null) {
                ArrayList arrayList = v67Var.d;
                ar1 ar1Var = this.B0;
                if (ar1Var != null) {
                    ar1Var.U(v67Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((a77) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((a77) arrayList.get(i)).H = true;
                    }
                }
                this.D0.J(true);
                return;
            }
            a77 a77Var3 = (a77) this.G6[0].get(a77Var.e1());
            if (z) {
                a77Var.M1 = true;
                a77Var.H = true;
            }
            if (this.D0.O) {
                ik6 ik6Var = this.Lb;
                if (ik6Var != null) {
                    a77Var2 = (a77) ik6Var.f(a77Var.e1());
                } else {
                    a77Var2 = null;
                }
                int indexOf = this.D0.Q.indexOf(a77Var2);
                if (a77Var2 != null && z) {
                    a77Var2.M1 = true;
                    a77Var2.H = true;
                }
                if (indexOf >= 0) {
                    lt1 lt1Var = this.D0;
                    lt1Var.g(lt1Var.K + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.M6.indexOf(a77Var3);
            if (indexOf2 >= 0) {
                lt1 lt1Var2 = this.D0;
                lt1Var2.g(lt1Var2.K + indexOf2);
            }
        }
    }

    public final void Z4(boolean z) {
        TLRPC.ChatFull chatFull;
        String str;
        ed2 ed2Var = this.p8;
        if (ed2Var != null && (((str = this.z8) != null || this.A8) && this.f6)) {
            yoc.l(this.e, str, this.r8, Boolean.valueOf(!ed2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z8 = null;
            this.A8 = false;
            return;
        }
        if (this.z8 != null && z && (chatFull = this.s8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            ls2.u(null, 2131748659, e31.b0(this), 2131624080, 36);
            this.z8 = null;
        }
        this.q8 = !this.f6;
    }

    public final jh8 Z5(View view, ni1 ni1Var) {
        ll0 ll0Var;
        h15 h15Var;
        bl0 k;
        mpa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        j15 j15Var = this.K;
        if (j15Var != null) {
            j15 j15Var2 = this.J;
            if (j15Var2 == null) {
                j15Var2 = j15Var;
            }
            h15 h15Var2 = new h15(j15Var2, j15Var);
            ll0Var = new ll0(h15Var2, h15Var2, h15Var2);
            ll0Var.k = true;
            ll0Var.j = R6();
            xmc xmcVar = this.l1;
            cv1 cv1Var = this.Ca;
            if (cv1Var == null) {
                cv1Var = this;
            }
            qt1 qt1Var = cv1Var.m1;
            ll0Var.h = xmcVar;
            ll0Var.i = qt1Var;
            ll0Var.g = this.F;
            h15Var = h15Var2;
        } else {
            ll0Var = this.M;
            h15Var = null;
        }
        ll0 ll0Var2 = ll0Var;
        if (ll0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = cyd.k(this.Da);
        }
        return new jh8(getParentActivity(), view, ni1Var, simpleMenuOverlay, ll0Var2, h15Var, k, this.x, this.Da);
    }

    public final int Z6() {
        zm5 zm5Var = this.parentLayout;
        int i = 0;
        if (zm5Var == null || zm5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof cv1) && ((cv1) eVar).l6 == this.l6) {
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

    public final boolean Z7() {
        int i = this.g4;
        if (i != 5 && i != 9) {
            return false;
        }
        return true;
    }

    public final void Z8(int i) {
        zm5 zm5Var = this.parentLayout;
        if (zm5Var == null) {
            return;
        }
        e backgroundFragment = zm5Var.getBackgroundFragment();
        if (backgroundFragment instanceof cv1) {
            cv1 cv1Var = (cv1) backgroundFragment;
            if (cv1Var.a() == this.l6) {
                finishFragment();
                cv1Var.I(i, 0, 0, 0, true, true);
                return;
            }
        }
        presentFragment(ea(i, this.l6));
    }

    public final void Z9(a77 a77Var) {
        if (a77Var != null && a77Var.q4() && !a77Var.u0) {
            a77Var.u0 = true;
            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
            tL_messages_viewSponsoredMessage.random_id = a77Var.R0;
            getConnectionsManager().sendRequest(tL_messages_viewSponsoredMessage, null);
            getMessagesController().getClass();
        }
    }

    public final void Za(a77 a77Var) {
        if (a77Var == this.Fc) {
            this.Fc = null;
            yd(true);
            return;
        }
        bf7 N1 = getMessagesController().N1(this.l6);
        if (N1 != null) {
            N1.a.remove(a77Var);
        }
    }

    public final void Zb(boolean r31, defpackage.a77 r32, defpackage.a77 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.ru1 r38, boolean r39, long r40, defpackage.k97 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.Zb(boolean, a77, a77, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, ru1, boolean, long, k97, boolean):void");
    }

    public final void Zc() {
        m8 m8Var;
        int i;
        if (this.h != null) {
            return;
        }
        yq1 yq1Var = this.A0;
        hr1 hr1Var = this.X1;
        if ((hr1Var != null && hr1Var.K) || ((m8Var = this.i9) != null && m8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        yq1Var.setImportantForAccessibility(i);
    }

    @Override
    public long a() {
        return this.l6;
    }

    public final void a5() {
        TLRPC.ChatFull N0;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        if (this.N1 == null && gd2.n0(this.e) && (N0 = getMessagesController().N0(this.e.id)) != null && this.a0 != null && getParentActivity() != null && (stickerSet = N0.emojiset) != null) {
            tr1 tr1Var = this.d1;
            if (tr1Var == null || tr1Var.getVisibility() != 0) {
                pi5 pi5Var = pi5.n;
                if (pi5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (a0 = getMediaDataController().a0(stickerSet)) != null && !a0.documents.isEmpty()) {
                        j = a0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        pi5Var.b();
                        ni5 ni5Var = new ni5(getParentActivity(), 3);
                        this.N1 = ni5Var;
                        ni5Var.j(true);
                        this.N1.q(true);
                        ni5 ni5Var2 = this.N1;
                        ni5Var2.L = Layout.Alignment.ALIGN_CENTER;
                        ni5Var2.r(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new hm(j, this.N1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new xbc(hl.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.N1.u(hl.H2(xd6.M0(2131749188, null), spannableStringBuilder, "%s"));
                        ni5 ni5Var3 = this.N1;
                        ni5Var3.h = ni5.a(ni5Var3.getText(), this.N1.getTextPaint());
                        ni5 ni5Var4 = this.N1;
                        ni5Var4.d = -1L;
                        ni5Var4.setPadding(hl.M(6.0f), 0, hl.M(6.0f), 0);
                        this.N1.l(this.L);
                        hl.e3(new my(this, (byte) 6), 300L);
                    }
                }
            }
        }
    }

    public final void a6() {
        if (this.h == null && this.M2 == null && getParentActivity() != null) {
            os1 os1Var = new os1(this, getParentActivity());
            this.M2 = os1Var;
            os1Var.setTag(1);
            this.b1.addView(this.M2, rwe.o(-1, 48));
            this.b1.i(1, this.M2);
            this.b1.h(this.M2);
            this.M2.setOnClickListener(new nl1(this, (byte) 11));
            this.M2.setEnabled(!isInPreviewMode());
            this.M2.setBackground(xrb.L0(false));
            rh8 rh8Var = new rh8(getParentActivity(), this.Da);
            this.O2 = rh8Var;
            this.M2.addView(rh8Var, rwe.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.M2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.U2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.U2.setTextColor(getThemedColor(xrb.We));
            this.U2.setTypeface(hl.o());
            this.M2.addView(this.U2, rwe.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                bv1 bv1Var = new bv1(this, getParentActivity());
                bv1[] bv1VarArr = this.R2;
                bv1VarArr[i] = bv1Var;
                bv1Var.setTextSize(14);
                vsb.W(bv1VarArr[i], xrb.We, getResourceProvider());
                bv1VarArr[i].setTypeface(hl.o());
                this.M2.addView(bv1VarArr[i], rwe.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                ps1 ps1Var = new ps1((byte) 0, getParentActivity(), this);
                xpa[] xpaVarArr = this.S2;
                xpaVarArr[i] = ps1Var;
                ps1Var.setTextSize(14);
                vsb.W(xpaVarArr[i], xrb.Xe, getResourceProvider());
                this.M2.addView(xpaVarArr[i], rwe.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                qu1 qu1Var = new qu1(this, getParentActivity());
                qu1[] qu1VarArr = this.T2;
                qu1VarArr[i] = qu1Var;
                this.M2.addView(qu1Var, rwe.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                qs1 qs1Var = new qs1(getParentActivity());
                de0[] de0VarArr = this.Q2;
                de0VarArr[i] = qs1Var;
                qs1Var.setBlurAllowed(true);
                de0VarArr[i].setRoundRadius(hl.M(2.0f));
                this.M2.addView(de0VarArr[i], rwe.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    bv1VarArr[i].setVisibility(4);
                    qu1VarArr[i].setVisibility(4);
                    xpaVarArr[i].setVisibility(4);
                    de0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.a3 = imageView;
            imageView.setImageResource(2131232305);
            ImageView imageView2 = this.a3;
            int i2 = xrb.Ue;
            trb resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            vsb.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.a3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.a3.setContentDescription(xd6.M0(2131754718, null));
            this.a3.setVisibility(4);
            this.a3.setAlpha(0.0f);
            this.a3.setScaleX(0.4f);
            this.a3.setScaleY(0.4f);
            ImageView imageView4 = this.a3;
            int i3 = xrb.x7;
            vsb.R(imageView4, xrb.f0(getThemedColor(i3) & 436207615, 1, -1), null, vsb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.a3, rwe.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.a3.setOnClickListener(new nl1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.Y2 = imageView5;
            imageView5.setImageResource(2131231990);
            vsb.s(this.Y2, i2, getResourceProvider(), mode);
            this.Y2.setScaleType(scaleType);
            this.Y2.setVisibility(8);
            this.Y2.setContentDescription(xd6.M0(2131751998, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Da);
            this.Z2 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.Z2.setSize(hl.M(16.0f));
            this.Z2.setStrokeWidth(2.0f);
            this.Z2.setProgressColor(getThemedColor(xrb.Ve));
            this.M2.addView(this.Z2, rwe.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            vsb.R(this.Y2, xrb.f0(getThemedColor(i3) & 436207615, 1, hl.M(14.0f)), null, vsb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.Y2, rwe.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.Y2.setOnClickListener(new nl1(this, (byte) 13));
            ed(false);
        }
    }

    public final int a7() {
        return Math.max(this.d5, this.e5);
    }

    public final boolean a8() {
        return !TextUtils.isEmpty(this.j4);
    }

    public final void a9(int i) {
        if (this.fragmentView != null) {
            jf0 K6 = K6(i, false);
            if (K6 instanceof fc2) {
                fc2 fc2Var = (fc2) K6;
                l89 l89Var = fc2Var.O;
                TLRPC.MessagePeerReaction K1 = fc2Var.getMessageObject().K1();
                if (K1 != null && (l89Var.H || K1.big)) {
                    g89.d(this, null, K6, null, 0.0f, 0.0f, k89.d(K1.reaction), this.currentAccount, !K1.big ? 1 : 0);
                    g89.f();
                }
                l89Var.H = false;
                a77 a77Var = fc2Var.Q5;
                if (a77Var != null) {
                    a77Var.g5();
                }
            } else if (K6 instanceof fl1) {
                fl1 fl1Var = (fl1) K6;
                l89 l89Var2 = fl1Var.F0;
                TLRPC.MessagePeerReaction K12 = fl1Var.getMessageObject().K1();
                if (K12 != null && (l89Var2.H || K12.big)) {
                    g89.d(this, null, K6, null, 0.0f, 0.0f, k89.d(K12.reaction), this.currentAccount, !K12.big ? 1 : 0);
                    g89.f();
                }
                l89Var2.H = false;
                a77 a77Var2 = fl1Var.Q0;
                if (a77Var2 != null) {
                    a77Var2.g5();
                }
            }
        }
    }

    public final boolean aa() {
        a77 a77Var;
        lm lmVar;
        a77 a77Var2;
        ImageReceiver photoImage;
        lm m;
        boolean z;
        fc2 fc2Var;
        boolean z2;
        if (this.A0 != null && ((a77Var = MediaController.z().v0) == null || a77.K4(a77Var.k))) {
            ni5 ni5Var = this.I2;
            ArrayList arrayList = null;
            if (ni5Var != null && ni5Var.W && (fc2Var = this.ac) != null) {
                ImageReceiver photoImage2 = fc2Var.getPhotoImage();
                lmVar = photoImage2.m();
                if (lmVar != null) {
                    a77Var2 = fc2Var.getMessageObject();
                    if (photoImage2.x() + fc2Var.getTop() > this.A0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.O8 = z2;
                } else {
                    a77Var2 = null;
                }
            } else {
                lmVar = null;
                a77Var2 = null;
            }
            if (a77Var2 == null) {
                int childCount = this.A0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof fc2) {
                        fc2 fc2Var2 = (fc2) childAt;
                        a77 messageObject = fc2Var2.getMessageObject();
                        boolean g4 = messageObject.g4();
                        if (!messageObject.f4() && !messageObject.R4() && ((a77.K4(messageObject.k) || g4) && messageObject.r0 == null && (m = (photoImage = fc2Var2.getPhotoImage()).m()) != null)) {
                            float top = childAt.getTop() + photoImage.M0;
                            float f = photoImage.O0 + top;
                            if (f >= 0.0f && top <= this.A0.getMeasuredHeight()) {
                                if (a77Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.O8 = z;
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    a77Var2 = messageObject;
                                    lmVar = m;
                                    break;
                                }
                                a77Var2 = messageObject;
                                lmVar = m;
                            }
                        }
                    }
                    i++;
                }
            }
            if (a77Var2 != null && !MediaController.z().H(a77Var2)) {
                F7(true);
                if (a77Var2.g4()) {
                    boolean V = MediaController.z().V(a77Var2);
                    MediaController z3 = MediaController.z();
                    if (V) {
                        arrayList = i6(a77Var2, false);
                    }
                    z3.u0(arrayList, false);
                    return V;
                }
                qia.C(true);
                a77Var2.b0 = lmVar.n();
                a77Var2.d0 = lmVar.o();
                lmVar.stop();
                if (PhotoViewer.O0(a77Var2)) {
                    PhotoViewer.l9.L();
                }
                return MediaController.z().V(a77Var2);
            }
        }
        return false;
    }

    public final void ab(a77 a77Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(a77Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            lt1 lt1Var = this.D0;
            if (lt1Var != null && !lt1Var.O) {
                lt1Var.s(lt1Var.K + indexOf);
            }
        }
    }

    public final void ac(boolean z, a77 a77Var, ArrayList arrayList, TLRPC.WebPage webPage, boolean z2, int i, ru1 ru1Var, boolean z3, long j, boolean z4) {
        Zb(z, a77Var, null, arrayList, webPage, z2, i, ru1Var, z3, j, null, z4);
    }

    public final void ad(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.D0.M((a77) arrayList.get(i), false, z);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.og));
        hashSet.add(Integer.valueOf(xrb.K5));
        hashSet.add(Integer.valueOf(xrb.A5));
        hashSet.add(Integer.valueOf(xrb.q5));
        hashSet.add(Integer.valueOf(xrb.i5));
        hashSet.add(Integer.valueOf(xrb.h5));
        hashSet.add(Integer.valueOf(xrb.X9));
        hashSet.add(Integer.valueOf(xrb.da));
        hashSet.add(Integer.valueOf(xrb.oa));
        hashSet.add(Integer.valueOf(xrb.ia));
        hashSet.add(Integer.valueOf(xrb.na));
        hashSet.add(Integer.valueOf(xrb.ma));
        hashSet.add(Integer.valueOf(xrb.la));
        hashSet.add(Integer.valueOf(xrb.ka));
        hashSet.add(Integer.valueOf(xrb.ja));
        hashSet.add(Integer.valueOf(xrb.cd));
        hashSet.add(Integer.valueOf(xrb.gg));
        hashSet.add(Integer.valueOf(xrb.ae));
        hashSet.add(Integer.valueOf(xrb.Zd));
        hashSet.add(Integer.valueOf(xrb.J6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.yf));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.uf));
        hashSet.add(Integer.valueOf(xrb.wf));
        hashSet.add(Integer.valueOf(xrb.vf));
        hashSet.add(Integer.valueOf(xrb.Je));
        hashSet.add(Integer.valueOf(xrb.kg));
        hashSet.add(Integer.valueOf(xrb.Ol));
        hashSet.add(Integer.valueOf(xrb.nf));
        hashSet.add(Integer.valueOf(xrb.Ve));
        hashSet.add(Integer.valueOf(xrb.t7));
        hashSet.add(Integer.valueOf(xrb.w7));
        hashSet.add(Integer.valueOf(xrb.yj));
        hashSet.add(Integer.valueOf(xrb.xj));
        hashSet.add(Integer.valueOf(xrb.zf));
        hashSet.add(Integer.valueOf(xrb.Sf));
        hashSet.add(Integer.valueOf(xrb.ag));
        hashSet.add(Integer.valueOf(xrb.Se));
        hashSet.add(Integer.valueOf(xrb.Tf));
        hashSet.add(Integer.valueOf(xrb.Pe));
        hashSet.add(Integer.valueOf(xrb.Ne));
        hashSet.add(Integer.valueOf(xrb.Le));
        hashSet.add(Integer.valueOf(xrb.Ke));
        hashSet.add(Integer.valueOf(xrb.v9));
        hashSet.add(Integer.valueOf(xrb.u9));
        hashSet.add(Integer.valueOf(xrb.q9));
        hashSet.add(Integer.valueOf(xrb.p9));
        hashSet.add(Integer.valueOf(xrb.o9));
        hashSet.add(Integer.valueOf(xrb.k9));
        hashSet.add(Integer.valueOf(xrb.m9));
        hashSet.add(Integer.valueOf(xrb.i9));
        hashSet.add(Integer.valueOf(xrb.j9));
        hashSet.add(Integer.valueOf(xrb.a9));
        hashSet.add(Integer.valueOf(xrb.Z8));
        hashSet.add(Integer.valueOf(xrb.X8));
        hashSet.add(Integer.valueOf(xrb.U8));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.Ib));
        hashSet.add(Integer.valueOf(xrb.od));
        hashSet.add(Integer.valueOf(xrb.Ob));
        hashSet.add(Integer.valueOf(xrb.Bd));
        hashSet.add(Integer.valueOf(xrb.ha));
        hashSet.add(Integer.valueOf(xrb.ga));
        hashSet.add(Integer.valueOf(xrb.fa));
        hashSet.add(Integer.valueOf(xrb.ea));
        hashSet.add(Integer.valueOf(xrb.Gc));
        hashSet.add(Integer.valueOf(xrb.hf));
        hashSet.add(Integer.valueOf(xrb.Ic));
        hashSet.add(Integer.valueOf(xrb.Hc));
        hashSet.add(Integer.valueOf(xrb.kf));
        hashSet.add(Integer.valueOf(xrb.jf));
        hashSet.add(Integer.valueOf(xrb.md));
        hashSet.add(Integer.valueOf(xrb.af));
        hashSet.add(Integer.valueOf(xrb.ld));
        hashSet.add(Integer.valueOf(xrb.Ze));
        hashSet.add(Integer.valueOf(xrb.Hb));
        hashSet.add(Integer.valueOf(xrb.Fc));
        hashSet.add(Integer.valueOf(xrb.Gb));
        hashSet.add(Integer.valueOf(xrb.Ec));
        hashSet.add(Integer.valueOf(xrb.Ld));
        hashSet.add(Integer.valueOf(xrb.Rb));
        hashSet.add(Integer.valueOf(xrb.Ce));
        hashSet.add(Integer.valueOf(xrb.Be));
        hashSet.add(Integer.valueOf(xrb.Cc));
        hashSet.add(Integer.valueOf(xrb.Ae));
        hashSet.add(Integer.valueOf(xrb.Bc));
        hashSet.add(Integer.valueOf(xrb.ze));
        hashSet.add(Integer.valueOf(xrb.Ac));
        hashSet.add(Integer.valueOf(xrb.ye));
        hashSet.add(Integer.valueOf(xrb.zc));
        hashSet.add(Integer.valueOf(xrb.xe));
        hashSet.add(Integer.valueOf(xrb.yc));
        hashSet.add(Integer.valueOf(xrb.we));
        hashSet.add(Integer.valueOf(xrb.xc));
        hashSet.add(Integer.valueOf(xrb.ve));
        hashSet.add(Integer.valueOf(xrb.wc));
        hashSet.add(Integer.valueOf(xrb.ue));
        hashSet.add(Integer.valueOf(xrb.vc));
        hashSet.add(Integer.valueOf(xrb.te));
        hashSet.add(Integer.valueOf(xrb.uc));
        hashSet.add(Integer.valueOf(xrb.se));
        hashSet.add(Integer.valueOf(xrb.tc));
        hashSet.add(Integer.valueOf(xrb.re));
        hashSet.add(Integer.valueOf(xrb.sc));
        hashSet.add(Integer.valueOf(xrb.qe));
        hashSet.add(Integer.valueOf(xrb.rc));
        hashSet.add(Integer.valueOf(xrb.pe));
        hashSet.add(Integer.valueOf(xrb.qc));
        hashSet.add(Integer.valueOf(xrb.me));
        hashSet.add(Integer.valueOf(xrb.oe));
        hashSet.add(Integer.valueOf(xrb.ne));
        hashSet.add(Integer.valueOf(xrb.le));
        hashSet.add(Integer.valueOf(xrb.mc));
        hashSet.add(Integer.valueOf(xrb.ke));
        hashSet.add(Integer.valueOf(xrb.lc));
        hashSet.add(Integer.valueOf(xrb.je));
        hashSet.add(Integer.valueOf(xrb.kc));
        hashSet.add(Integer.valueOf(xrb.ie));
        hashSet.add(Integer.valueOf(xrb.dc));
        hashSet.add(Integer.valueOf(xrb.cc));
        hashSet.add(Integer.valueOf(xrb.he));
        hashSet.add(Integer.valueOf(xrb.ge));
        hashSet.add(Integer.valueOf(xrb.ec));
        hashSet.add(Integer.valueOf(xrb.gc));
        hashSet.add(Integer.valueOf(xrb.fc));
        hashSet.add(Integer.valueOf(xrb.de));
        hashSet.add(Integer.valueOf(xrb.ce));
        hashSet.add(Integer.valueOf(xrb.fe));
        hashSet.add(Integer.valueOf(xrb.jc));
        hashSet.add(Integer.valueOf(xrb.ee));
        hashSet.add(Integer.valueOf(xrb.be));
        hashSet.add(Integer.valueOf(xrb.ic));
        hashSet.add(Integer.valueOf(xrb.hc));
        hashSet.add(Integer.valueOf(xrb.Yd));
        hashSet.add(Integer.valueOf(xrb.Xd));
        hashSet.add(Integer.valueOf(xrb.Yb));
        hashSet.add(Integer.valueOf(xrb.Ud));
        hashSet.add(Integer.valueOf(xrb.Xb));
        hashSet.add(Integer.valueOf(xrb.Td));
        hashSet.add(Integer.valueOf(xrb.Sd));
        hashSet.add(Integer.valueOf(xrb.Wb));
        hashSet.add(Integer.valueOf(xrb.Rd));
        hashSet.add(Integer.valueOf(xrb.Vb));
        hashSet.add(Integer.valueOf(xrb.Qd));
        hashSet.add(Integer.valueOf(xrb.Ub));
        hashSet.add(Integer.valueOf(xrb.Pd));
        hashSet.add(Integer.valueOf(xrb.Od));
        hashSet.add(Integer.valueOf(xrb.Md));
        hashSet.add(Integer.valueOf(xrb.Id));
        hashSet.add(Integer.valueOf(xrb.Qb));
        hashSet.add(Integer.valueOf(xrb.Hd));
        hashSet.add(Integer.valueOf(xrb.Qc));
        hashSet.add(Integer.valueOf(xrb.Gd));
        hashSet.add(Integer.valueOf(xrb.Pb));
        hashSet.add(Integer.valueOf(xrb.Fd));
        hashSet.add(Integer.valueOf(xrb.nd));
        hashSet.add(Integer.valueOf(xrb.Ed));
        hashSet.add(Integer.valueOf(xrb.Dd));
        hashSet.add(Integer.valueOf(xrb.Cd));
        hashSet.add(Integer.valueOf(xrb.Ad));
        hashSet.add(Integer.valueOf(xrb.zd));
        hashSet.add(Integer.valueOf(xrb.yd));
        hashSet.add(Integer.valueOf(xrb.xd));
        hashSet.add(Integer.valueOf(xrb.wd));
        hashSet.add(Integer.valueOf(xrb.qa));
        hashSet.add(Integer.valueOf(xrb.r7));
        hashSet.add(Integer.valueOf(xrb.zb));
        hashSet.add(Integer.valueOf(xrb.vd));
        hashSet.add(Integer.valueOf(xrb.ud));
        hashSet.add(Integer.valueOf(xrb.Mb));
        hashSet.add(Integer.valueOf(xrb.td));
        hashSet.add(Integer.valueOf(xrb.sd));
        hashSet.add(Integer.valueOf(xrb.rd));
        hashSet.add(Integer.valueOf(xrb.Lb));
        hashSet.add(Integer.valueOf(xrb.Kb));
        hashSet.add(Integer.valueOf(xrb.qd));
        hashSet.add(Integer.valueOf(xrb.pd));
        hashSet.add(Integer.valueOf(xrb.Jb));
        hashSet.add(Integer.valueOf(xrb.kd));
        hashSet.add(Integer.valueOf(xrb.jd));
        hashSet.add(Integer.valueOf(xrb.Fb));
        hashSet.add(Integer.valueOf(xrb.Eb));
        hashSet.add(Integer.valueOf(xrb.Db));
        hashSet.add(Integer.valueOf(xrb.Cb));
        hashSet.add(Integer.valueOf(xrb.Bb));
        hashSet.add(Integer.valueOf(xrb.Ab));
        hashSet.add(Integer.valueOf(xrb.Yc));
        hashSet.add(Integer.valueOf(xrb.Wc));
        hashSet.add(Integer.valueOf(xrb.Vc));
        hashSet.add(Integer.valueOf(xrb.dd));
        hashSet.add(Integer.valueOf(xrb.bd));
        hashSet.add(Integer.valueOf(xrb.ad));
        hashSet.add(Integer.valueOf(xrb.sb));
        hashSet.add(Integer.valueOf(xrb.rb));
        hashSet.add(Integer.valueOf(xrb.Uc));
        hashSet.add(Integer.valueOf(xrb.ra));
        hashSet.add(Integer.valueOf(xrb.o8));
        hashSet.add(Integer.valueOf(xrb.n8));
        hashSet.add(Integer.valueOf(xrb.m8));
        hashSet.add(Integer.valueOf(xrb.l8));
        hashSet.add(Integer.valueOf(xrb.k8));
        hashSet.add(Integer.valueOf(xrb.j8));
        hashSet.add(Integer.valueOf(xrb.i8));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.gd));
        hashSet.add(Integer.valueOf(xrb.fd));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.pa));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.B8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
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
        iba d = iba.d(messageMedia, this.l6, this.F5, this.m4, null, null, z, i2);
        d.K = W6();
        d.Q = j;
        d.R = i7();
        d.T = this.y5;
        getSendMessagesHelper().q0(d);
        if (this.g4 == 0) {
            ca(false);
        }
        if (i == 0 || i == 1) {
            D4();
        }
        if (this.I5) {
            this.i6 = true;
        }
    }

    public final void b5() {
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
                long d1 = ((a77) arrayList.get(i3)).d1();
                if (j != d1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((a77) arrayList.remove(i2));
                        }
                        Collections.sort(arrayList2, new ta((byte) 22));
                        arrayList.addAll(i2, arrayList2);
                    }
                    i2 = i3;
                    j = d1;
                }
                i3++;
            }
            if (i2 >= 0 && j != 0 && arrayList.size() - i2 > 1) {
                int size = arrayList.size() - i2;
                ArrayList arrayList3 = new ArrayList();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList3.add((a77) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void b6() {
        int i;
        int i2;
        if (this.g3 == null && getParentActivity() != null) {
            sr1 sr1Var = new sr1(this, getParentActivity(), (byte) 1);
            this.g3 = sr1Var;
            sr1Var.setClickable(false);
            this.g3.setWillNotDraw(false);
            this.Bd.s(4, false, false);
            this.g3.setClipToPadding(false);
            in inVar = new in(getParentActivity(), true, true, true);
            this.j3 = inVar;
            v43 v43Var = v43.h;
            inVar.b(0.25f, 280L, v43Var);
            this.j3.setTextSize(hl.M(15.0f));
            this.j3.setTypeface(hl.o());
            vsb.U(this.j3, xrb.qf, getResourceProvider());
            this.j3.setGravity(3);
            this.g3.addView(this.j3, rwe.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.W.addView(this.g3, rwe.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            in inVar2 = new in(getParentActivity(), true, false, true);
            this.k3 = inVar2;
            inVar2.b(0.0f, 420L, v43Var);
            this.k3.setScaleProperty(0.7f);
            this.k3.setTextSize(hl.M(15.0f));
            this.k3.setGravity(5);
            this.k3.setTypeface(hl.o());
            vsb.U(this.k3, xrb.o6, getResourceProvider());
            in inVar3 = this.k3;
            if (this.yd.f) {
                i = 2131745538;
            } else {
                i = 2131745537;
            }
            inVar3.setText(xd6.M0(i, null));
            in inVar4 = this.k3;
            inVar4.n = false;
            inVar4.setPadding(hl.M(15.33f), 0, hl.M(15.33f), 0);
            this.k3.setOnClickListener(new nl1(this, (byte) 2));
            this.k3.setAlpha(0.5f);
            this.k3.setClickable(false);
            this.g3.addView(this.k3, rwe.e(-2, -1, 117));
            in inVar5 = new in(getParentActivity(), true, true, true);
            this.l3 = inVar5;
            inVar5.setGravity(17);
            this.l3.setTypeface(hl.o());
            vsb.U(this.l3, xrb.sf, getResourceProvider());
            this.l3.setTextSize(hl.M(15.0f));
            in inVar6 = this.l3;
            int i3 = xrb.d6;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = xrb.i6;
            vsb.R(inVar6, xrb.g0(themedColor, xrb.v(themedColor2, getThemedColor(i4))), vsb.M(i3), vsb.p(i3, i4), getResourceProvider());
            in inVar7 = this.l3;
            if (this.D0.O) {
                i2 = 2131745603;
            } else {
                i2 = 2131745586;
            }
            inVar7.setText(xd6.M0(i2, null));
            this.l3.setOnClickListener(new nl1(this, (byte) 3));
            this.l3.setVisibility(8);
            this.l3.setAlpha(0.0f);
            this.g3.addView(this.l3, rwe.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!gd2.T(chat) || this.e.megagroup) && this.g4 != 7 && !gd2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.i3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.i3.setImageResource(2131232425);
                vsb.s(this.i3, xrb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.i3;
                int i5 = xrb.z8;
                vsb.R(imageView2, xrb.f0(getThemedColor(i5), 1, -1), null, vsb.M(i5), getResourceProvider());
                this.g3.addView(this.i3, rwe.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.i3.setOnClickListener(new nl1(this, (byte) 4));
                this.i3.setContentDescription(xd6.M0(2131754775, null));
            }
            if (this.g4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.h3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.h3.setImageResource(2131232084);
                vsb.s(this.h3, xrb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.h3;
                int i6 = xrb.z8;
                vsb.R(imageView4, xrb.f0(getThemedColor(i6), 1, -1), null, vsb.M(i6), getResourceProvider());
                this.g3.addView(this.h3, rwe.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.h3.setOnClickListener(new nl1(this, (byte) 5));
                this.h3.setContentDescription(xd6.M0(2131748811, null));
            }
        }
    }

    public final defpackage.ng8 b7(defpackage.a77 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.b7(a77, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ng8");
    }

    public final boolean b8() {
        int i = this.g4;
        if (((i == 0 && this.s4 == 0) || i == 3) && this.l6 == getUserConfig().e() && !a8()) {
            return true;
        }
        return false;
    }

    public final void b9(long j, boolean z, boolean z2) {
        if (!hl.D1(getParentActivity())) {
            return;
        }
        pnb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void ba(a77 a77Var) {
        e eVar;
        cv1 cv1Var;
        zm5 zm5Var = this.parentLayout;
        if (zm5Var == null) {
            return;
        }
        long j = a77Var.k.action.channel_id;
        if (zm5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        zm5 zm5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof cv1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = zm5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) zm5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof cv1) {
                    ((ActionBarLayout) zm5Var2).b(indexOf, new cv1(uv6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) zm5Var2).b(indexOf, new ProfileActivity(uv6.k(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof n92) {
                    ((ActionBarLayout) zm5Var2).b(indexOf, new n92(uv6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof lg2) {
                    if (((lg2) eVar2).e1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) zm5Var2).b(indexOf, new lg2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            cv1Var = this;
        } else {
            cv1Var = this;
            hl.d3(new xb7(cv1Var, eVar, a77Var, zm5Var2, (byte) 27));
        }
        hl.e3(new xn0(cv1Var, j, (byte) 1), 1000L);
    }

    public final void bb(a77 a77Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(a77Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            lt1 lt1Var = this.D0;
            if (lt1Var != null && !lt1Var.O) {
                lt1Var.K(lt1Var.K + indexOf, true);
            }
        }
    }

    public final void bc(ArrayList arrayList) {
        ac(true, null, arrayList, null, true, 0, null, false, 0L, true);
    }

    public final void bd() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.bd():void");
    }

    @Override
    public final long c() {
        int i;
        if (!this.x4 && (i = this.g4) != 3 && i != 5 && i != 8) {
            return 0L;
        }
        return this.s4;
    }

    public final void c5(boolean z) {
        if7 if7Var;
        if (this.d4 == 2 && (if7Var = this.b4) != null) {
            String str = this.J3;
            hb6 hb6Var = if7Var.F;
            if (!TextUtils.equals(if7Var.y, str)) {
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
                hl.r(hb6Var);
                n9b n9bVar = if7Var.E;
                if (n9bVar != null && n9bVar.I != 0) {
                    ConnectionsManager.getInstance(n9bVar.c).cancelRequest(n9bVar.I, true);
                    n9bVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    if7Var.y = str;
                    if7Var.E = new n9b(if7Var.r, str2, trim);
                    if (z) {
                        hb6Var.run();
                    } else {
                        hl.e3(hb6Var, 1000L);
                    }
                }
                n9b n9bVar2 = if7Var.E;
                if (n9bVar2 != null && n9bVar2.J > 0) {
                    if7Var.f();
                }
            }
        }
    }

    public final void c6() {
        if (this.s2 == null && this.I1 == null) {
            ul4 ul4Var = new ul4(getParentActivity(), this.Da);
            this.r2 = ul4Var;
            ul4Var.setViewType(7);
            u6b u6bVar = new u6b(getParentActivity(), this.r2, 1, null);
            this.s2 = u6bVar;
            u6bVar.setClickable(true);
            this.s2.d.setText(xd6.M0(2131747890, null));
            this.s2.setVisibility(8);
            this.s2.addView(this.r2, 0);
            this.s2.e(true, false);
            this.Z3.addView(this.s2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            yg5 yg5Var = new yg5(this.currentAccount, this.resourceProvider, parentActivity);
            this.I1 = yg5Var;
            yg5Var.setOnHashtagClickListener(new il1(this, (byte) 1));
            this.I1.setOnScrollListener(new y(this, (byte) 15));
            this.I1.setVisibility(8);
            this.Z3.addView(this.I1, -1, -1);
            C5();
            A5();
        }
    }

    public final int c7() {
        if (this.g4 == 5) {
            return (int) this.s4;
        }
        return 0;
    }

    public final boolean c8() {
        j5c j5cVar = this.g2;
        if (j5cVar != null && j5cVar.U && j5cVar.a.f) {
            return true;
        }
        return false;
    }

    public final void c9() {
        T5(false);
        boolean z = this.fragmentBeginToShow;
        yq1 yq1Var = this.A0;
        if (!z) {
            yq1Var.X1 = false;
            yq1Var.Y1 = false;
            yq1Var.setEmptyView(this.f1);
            yq1 yq1Var2 = this.A0;
            yq1Var2.X1 = true;
            yq1Var2.Y1 = true;
            return;
        }
        yq1Var.setEmptyView(this.f1);
    }

    public final void ca(boolean z) {
        int i;
        if (this.A0 != null) {
            ArrayList arrayList = this.M6;
            if (!arrayList.isEmpty() && !this.Va.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((a77) arrayList.get(i)).q4()) {
                        i++;
                    }
                } else {
                    i = 0;
                }
                this.C0.g1(i, 0);
                this.A0.F0();
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        l4c l4cVar;
        x49 x49Var;
        uw1 uw1Var;
        if ((this.g4 != 5 || (!this.M6.isEmpty() && this.s4 != 0)) && (((l4cVar = this.n0) == null || (l4cVar.y <= 0.0f && !l4cVar.c0)) && !this.A9 && !this.yd.f && this.M9)) {
            pr1 pr1Var = this.a0;
            if (!pr1Var.u3 && ((!pr1Var.d1 || (uw1Var = pr1Var.f1) == null || uw1Var.getVisibility() != 0) && ((!pr1Var.K0() || !pr1Var.m0.w) && !e.hasSheets(pr1Var.E3) && this.ma == 0.0f && ((x49Var = this.wa) == null || !x49Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb() {
        if (this.i8 == null && this.j8 == null && this.k8 == null) {
            my myVar = this.n8;
            if (myVar != null) {
                hl.r(myVar);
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

    public final void cc(a77 a77Var) {
        ac(true, a77Var, null, null, true, 0, null, false, 0L, true);
    }

    public final void cd() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.y1 == null) {
            return;
        }
        boolean z4 = false;
        if (this.F9 && !z7() && !this.a0.X0() && !this.ob && (!this.H3 || getMediaDataController().Z0.isEmpty())) {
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
        pr1 pr1Var = this.a0;
        if (pr1Var != null && pr1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        yz1 yz1Var = this.y1;
        if (z && !z3) {
            z4 = true;
        }
        yz1Var.e(1, z4, z2);
    }

    @Override
    public final android.view.View createView(android.content.Context r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.createView(android.content.Context):android.view.View");
    }

    public final void d5() {
        this.U.d();
        dd();
        Nc();
        x5();
        u5();
        z5();
        y5();
        C5();
        N7();
        boolean z = true;
        if (this.w.s == 1) {
            z = false;
        }
        if (this.Ib != z) {
            this.Ib = z;
            checkSystemBarColors();
        }
    }

    public final TextureView d6(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        hl.r(this.Q8);
        if (this.K8 == null) {
            sr1 sr1Var = new sr1(this, getParentActivity(), (byte) 2);
            this.K8 = sr1Var;
            sr1Var.setOutlineProvider(new dl0(this, (byte) 3));
            this.K8.setClipToOutline(true);
            this.K8.setWillNotDraw(false);
            ix ixVar = new ix(getParentActivity());
            this.M8 = ixVar;
            ixVar.setBackgroundColor(0);
            if (z) {
                this.K8.addView(this.M8, rwe.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.N8 = textureView;
            textureView.setOpaque(false);
            this.M8.addView(this.N8, rwe.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.K8.getParent();
        if (viewGroup != null && viewGroup != this.m1) {
            viewGroup.removeView(this.K8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            this.m1.addView(this.K8, 1, new FrameLayout.LayoutParams(hl.c3(d8(), S7()), hl.c3(d8(), S7())));
        }
        this.K8.setTag(null);
        this.M8.setDrawingReady(false);
        return this.N8;
    }

    public final long d7() {
        if (this.g4 == 3) {
            return this.s4;
        }
        return 0L;
    }

    public final boolean d8() {
        j5c j5cVar = this.g2;
        if (j5cVar != null) {
            return j5cVar.c;
        }
        if (gd2.c0(this.e) && H4()) {
            return true;
        }
        return false;
    }

    public final void d9() {
        long j;
        Integer valueOf = Integer.valueOf(this.n6);
        ArrayList arrayList = this.z6;
        arrayList.add(valueOf);
        if (this.g4 == 7) {
            fh5 a = fh5.a(this.currentAccount);
            String str = this.J3;
            int i = this.classGuid;
            int i2 = this.d4;
            int i3 = this.n6;
            this.n6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.O7 != 0) {
            ef7 messagesController = getMessagesController();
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
        } else if (this.M7 != 0 && (!i8() || this.M7 == this.e8 || this.x4)) {
            this.P7 = this.M7;
            int i9 = this.B7;
            if (i9 != 0) {
                this.d7 = i9;
                ef7 messagesController2 = getMessagesController();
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
                ef7 messagesController3 = getMessagesController();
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
            ef7 messagesController4 = getMessagesController();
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
        if (i25 == 0 || (i25 == 3 && d7() == getUserConfig().e())) {
            if (i8() && !this.x4) {
                return;
            }
            arrayList.add(Integer.valueOf(this.n6));
            ef7 messagesController5 = getMessagesController();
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

    public final boolean da() {
        pr1 pr1Var = this.a0;
        boolean z = pr1Var.o3;
        if (z) {
            pr1Var.h2();
            this.S3 = true;
        }
        hl.h3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void db(boolean z) {
        a77 a77Var = this.c8;
        if (a77Var != null) {
            if (z) {
                boolean[] zArr = this.W6;
                zArr[1] = true;
                zArr[0] = true;
                this.a8 = 0;
                this.c7 = 0;
            }
            this.W7 = 0;
            this.X7 = false;
            ab(a77Var);
            this.c8 = null;
        }
    }

    public final void dc(a77 a77Var, ru1 ru1Var) {
        ac(true, a77Var, null, null, true, 0, ru1Var, false, 0L, true);
    }

    public final void dd() {
        yz1 yz1Var = this.y1;
        tq1 tq1Var = this.w;
        if (yz1Var != null) {
            this.y1.setTranslationY((((-tq1Var.d()) - this.U.getInputBubbleHeight()) - s7(f5c.c)) - hl.M(13.0f));
        }
        if (this.s1 != null) {
            this.s1.setTranslationY((-tq1Var.d()) - hl.M(16.0f));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        a77 a77Var;
        TLRPC.MessageReplies messageReplies;
        a77 a77Var2;
        zm5 zm5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull Y1;
        TLRPC.User X1;
        boolean z;
        TLRPC.User X12;
        sq1 sq1Var;
        pr1 pr1Var;
        TLRPC.Chat chat;
        lu3 editField;
        boolean z2;
        boolean z3;
        p8b p8bVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        pr1 pr1Var2;
        cv1 cv1Var = this;
        if (i == lq7.C) {
            cv1Var.t6(objArr);
            return;
        }
        if (i == lq7.m4) {
            yq1 yq1Var = cv1Var.A0;
            if (yq1Var != null) {
                yq1Var.k1();
            }
            r12 r12Var = cv1Var.la;
            if (r12Var != null) {
                r12Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == lq7.H) {
                if (((Integer) objArr[0]).intValue() == cv1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        cv1Var.finishFragment();
                        i5.b(cv1Var.currentAccount);
                    }
                }
            } else if (i == lq7.t3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                g41 g41Var = cv1Var.Y1;
                if (g41Var != null && g41Var.isShowing()) {
                    cv1Var.Y1.a(true);
                }
                if (z2 && (pr1Var2 = cv1Var.a0) != null && pr1Var2.U0()) {
                    cv1Var.a0.N0(true);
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
                        Dialog dialog = cv1Var.visibleDialog;
                        if ((dialog instanceof p8b) && (tL_messages_stickerSet = (p8bVar = (p8b) dialog).M1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            p8bVar.M1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (p8bVar.n1 != null) {
                                p8bVar.W0();
                                p8bVar.U0();
                                p8bVar.n1.f();
                            }
                            p8bVar.T0();
                            qu6.d0(p8bVar.a).s1(p8bVar.M1);
                            p8bVar.E0();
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
                                    e31 e31Var = new e31(p8bVar.c, cv1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744493;
                                    } else {
                                        i3 = 2131744494;
                                    }
                                    w21 q = e31Var.q(document, xd6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final p8b p8bVar2 = new p8b(cv1Var.getParentActivity(), cv1Var, tL_inputStickerSetID, null, cv1Var.a0, cv1Var.Da);
                            final boolean z6 = z3;
                            cv1Var = this;
                            p8bVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    cv1.this.Y8(objArr, p8bVar2, z6, stickerSet2);
                                }
                            });
                            cv1Var.showDialog(p8bVar2);
                        }
                    }
                }
            } else if (i == lq7.l4) {
                yq1 yq1Var2 = cv1Var.A0;
                if (yq1Var2 != null) {
                    yq1Var2.k1();
                }
                TextView textView = cv1Var.f3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    xpa xpaVar = cv1Var.S2[i5];
                    if (xpaVar != null) {
                        xpaVar.invalidate();
                    }
                }
                hr1 hr1Var = cv1Var.X1;
                if (hr1Var != null) {
                    hr1Var.getListView().k1();
                }
                fu fuVar = cv1Var.a4;
                if (fuVar != null) {
                    fuVar.k1();
                }
                UndoView undoView = cv1Var.N3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                pr1 pr1Var3 = cv1Var.a0;
                if (pr1Var3 != null && (editField = pr1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                qu1[] qu1VarArr = cv1Var.T2;
                qu1 qu1Var = qu1VarArr[0];
                if (qu1Var != null) {
                    qu1Var.invalidate();
                }
                qu1 qu1Var2 = qu1VarArr[1];
                if (qu1Var2 != null) {
                    qu1Var2.invalidate();
                }
            } else if (i == lq7.T1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == lq7.g1) {
                Long l = (Long) objArr[0];
                if (cv1Var.s8 != null && (chat = cv1Var.e) != null && chat.id == l.longValue()) {
                    cv1Var.s8.online_count = ((Integer) objArr[1]).intValue();
                    sq1 sq1Var2 = cv1Var.p1;
                    if (sq1Var2 != null) {
                        sq1Var2.m();
                        cv1Var.p1.n(false);
                    }
                }
            } else if (i == lq7.F) {
                if (((Long) objArr[0]).longValue() == cv1Var.l6 && (pr1Var = cv1Var.a0) != null) {
                    pr1Var.J2(false, true);
                }
            } else if (i == lq7.j3) {
                pr1 pr1Var4 = cv1Var.a0;
                if (pr1Var4 != null) {
                    pr1Var4.K2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = ef7.s5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (cv1Var.e != null) {
                        TLRPC.Chat M0 = cv1Var.getMessagesController().M0(Long.valueOf(cv1Var.e.id));
                        if (M0 != null) {
                            cv1Var.e = M0;
                        }
                    } else if (cv1Var.f != null && (X1 = cv1Var.getMessagesController().X1(Long.valueOf(cv1Var.f.id))) != null) {
                        cv1Var.f = X1;
                    }
                    cv1Var.vd(true);
                }
                if (!cv1Var.i8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (cv1Var.e != null && (sq1Var = cv1Var.p1) != null) {
                        sq1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    cv1Var.r();
                    cv1Var.Fd(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && cv1Var.e != null) {
                    cv1Var.Y7();
                    TLRPC.Chat M02 = cv1Var.getMessagesController().M0(Long.valueOf(cv1Var.e.id));
                    if (M02 != null) {
                        cv1Var.e = M02;
                        cv1Var.Y7();
                        z = !cv1Var.i8();
                        cv1Var.Oc(false);
                        pr1 pr1Var5 = cv1Var.a0;
                        if (pr1Var5 != null) {
                            pr1Var5.M1(cv1Var.currentAccount, cv1Var.l6);
                        }
                        o34 o34Var = cv1Var.T3;
                        if (o34Var != null) {
                            o34Var.i();
                        }
                    }
                }
                TLRPC.User user = cv1Var.f;
                if (user != null && jfc.w(user) && (X12 = cv1Var.getMessagesController().X1(Long.valueOf(cv1Var.f.id))) != null) {
                    cv1Var.f = X12;
                }
                if (cv1Var.g2 != null) {
                    boolean H4 = cv1Var.H4();
                    j5c j5cVar = cv1Var.g2;
                    if (j5cVar.c != H4) {
                        j5cVar.setTabsEnabled(H4);
                        if (cv1Var.n0 != null && !cv1Var.j8()) {
                            cv1Var.n0.d();
                        }
                        cv1Var.Cd();
                    }
                }
                sq1 sq1Var3 = cv1Var.p1;
                if (sq1Var3 != null && z) {
                    sq1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    cv1Var.yd(true);
                }
                r7 r7Var = cv1Var.j0;
                if (r7Var != null) {
                    if (gd2.T(cv1Var.e) && !gd2.p0(cv1Var.e)) {
                        long j2 = cv1Var.e.linked_monoforum_id;
                        if (j2 != 0 && gd2.z(cv1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    r7Var.Q(70, z4);
                }
            } else if (i == 1) {
                ed4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!cv1Var.ob) {
                    if (longValue == cv1Var.l6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = cv1Var.g4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !cv1Var.isPaused && LaunchActivity.S() == cv1Var && cv1Var.x5 == null && !arrayList.isEmpty() && ((a77) arrayList.get(0)).e1() < 0) {
                                int e1 = ((a77) arrayList.get(0)).e1();
                                if (((a77) arrayList.get(0)).k != null && ((a77) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                cv1Var.ya(e1, z5);
                            }
                            ed4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !cv1Var.qd && cv1Var.f != null && cv1Var.a() != cv1Var.getUserConfig().e() && (Y1 = cv1Var.getMessagesController().Y1(cv1Var.f.id)) != null && Y1.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    a77 a77Var3 = (a77) arrayList.get(i4);
                                    if (a77Var3.e1() > 0 && !a77Var3.N3() && !a77Var3.q4()) {
                                        cv1Var.qd = true;
                                        cv1Var.getMessagesController().f3(cv1Var.f, cv1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            cv1Var.Pa(arrayList, true);
                        }
                    } else if (gd2.T(cv1Var.e) && !cv1Var.e.megagroup && (chatFull = cv1Var.s8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            a77 a77Var4 = (a77) arrayList.get(i9);
                            if (a77Var4.d4()) {
                                cv1Var.N6.put(a77Var4.e1(), a77Var4);
                            }
                        }
                        cv1Var.H5();
                    }
                    ed4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == lq7.E) {
                cv1Var.W9(true);
            } else if (i == lq7.D) {
                cv1Var.y4();
            } else if (i == lq7.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == cv1Var.l6) {
                        cv1Var.finishFragment();
                    }
                } else if (hl.P1() && (zm5Var = cv1Var.parentLayout) != null && zm5Var.getFragmentStack().size() > 1) {
                    cv1Var.finishFragment();
                } else {
                    cv1Var.removeSelfFromStack(true);
                }
            } else if (i == lq7.t) {
                long longValue2 = ((Long) objArr[0]).longValue();
                boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                if (longValue2 == cv1Var.a() && (booleanValue2 || cv1Var.parentLayout.getLastFragment() != cv1Var)) {
                    if (cv1Var.parentLayout.getLastFragment() == cv1Var) {
                        cv1Var.finishFragment();
                    } else {
                        cv1Var.removeSelfFromStack(true);
                    }
                }
            } else {
                int i10 = lq7.A;
                SparseArray[] sparseArrayArr = cv1Var.G6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = cv1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (a77Var2 = (a77) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && a77Var2.x2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (cv1Var.I5) {
                            vl1 vl1Var = cv1Var.D4;
                            if (vl1Var != null) {
                                hl.r(vl1Var);
                                cv1Var.D4 = null;
                            }
                            a77Var2.k.replies.read_max_id = intValue3;
                        } else {
                            vl1 vl1Var2 = new vl1(cv1Var, a77Var2, intValue3);
                            cv1Var.D4 = vl1Var2;
                            hl.e3(vl1Var2, 500L);
                        }
                    }
                } else if (i == lq7.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = cv1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (a77Var = (a77) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = a77Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer y1 = cv1Var.getMessagesController().y1(gd2.M(cv1Var.e, cv1Var.getMessagesController().N0(cv1Var.e.id), false));
                            int size3 = a77Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (a77.B1(a77Var.k.replies.recent_repliers.get(i11)) == a77.B1(y1)) {
                                    a77Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            a77Var.k.replies.recent_repliers.add(0, y1);
                        }
                        TLRPC.MessageReplies messageReplies2 = a77Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = lq7.z;
                    int i13 = lq7.y;
                    if ((i == i13 || i == i12) && cv1Var.l6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = cv1Var.s4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = cv1Var.A4;
                            ArrayList arrayList2 = cv1Var.M6;
                            if (intValue4 > i14) {
                                cv1Var.A4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    a77 a77Var5 = (a77) arrayList2.get(i15);
                                    int e12 = a77Var5.e1();
                                    if (!a77Var5.N3() && e12 > 0 && e12 <= cv1Var.A4) {
                                        if (!a77Var5.E4()) {
                                            break;
                                        }
                                        a77Var5.H5();
                                        lt1 lt1Var = cv1Var.D0;
                                        if (lt1Var != null) {
                                            lt1Var.H(a77Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > cv1Var.B4) {
                                cv1Var.B4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    a77 a77Var6 = (a77) arrayList2.get(i16);
                                    int e13 = a77Var6.e1();
                                    if (a77Var6.N3() && e13 > 0 && e13 <= cv1Var.B4) {
                                        if (!a77Var6.E4()) {
                                            break;
                                        }
                                        a77Var6.H5();
                                        lt1 lt1Var2 = cv1Var.D0;
                                        if (lt1Var2 != null) {
                                            lt1Var2.M(a77Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        cv1Var.o6(i, objArr);
        cv1Var.p6(i, objArr);
        cv1Var.q6(i, objArr);
        cv1Var.r6(i, objArr);
        cv1Var.s6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        g41 g41Var = this.Y1;
        if (g41Var != null && this.visibleDialog == g41Var) {
            g41Var.d2.c0(false);
            this.Y1.H();
            this.Y1.d2.g0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.Y1 && dialog != this.Aa && !(dialog instanceof xw0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final TLRPC.Chat e() {
        return this.e;
    }

    public final void e5() {
        TLRPC.Chat M0;
        long j = getArguments().getInt("search_from_user_id", 0);
        if (j != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                Aa("");
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                ub(null, X1);
                return;
            }
            return;
        }
        long j2 = getArguments().getInt("search_from_chat_id", 0);
        if (j2 != 0 && (M0 = getMessagesController().M0(Long.valueOf(j2))) != null) {
            Aa("");
            ImageView imageView2 = this.i3;
            if (imageView2 != null) {
                imageView2.callOnClick();
            }
            ub(M0, null);
        }
    }

    public final void e6() {
        if (this.m1 != null && this.Z1 == null && getParentActivity() != null) {
            this.Z1 = new k7((byte) 1, getParentActivity(), this);
            M7();
            TextView textView = new TextView(getParentActivity());
            this.Tc = textView;
            int i = xrb.Xe;
            vsb.X(textView, i, getResourceProvider());
            this.Tc.setTextSize(1, 14.0f);
            this.Tc.setGravity(17);
            this.Tc.setPadding(hl.M(16.0f), hl.M(10.0f), hl.M(16.0f), hl.M(10.0f));
            this.Tc.setText(xd6.M0(2131744993, null));
            this.b1.addView(this.Tc, rwe.o(-1, -2));
            this.b1.i(2, this.Tc);
            this.b1.h(this.Tc);
            this.b1.j(this.Tc, false, false);
            this.Z1.setClickable(true);
            this.b1.addView(this.Z1, rwe.o(-1, 44));
            this.b1.i(2, this.Z1);
            this.b1.h(this.Z1);
            TextView textView2 = new TextView(getParentActivity());
            this.c2 = textView2;
            int i2 = xrb.q7;
            vsb.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.c2;
            float M = hl.M(18.0f);
            int M2 = hl.M(4.0f);
            vsb.R(textView3, xrb.W(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, vsb.g(i2, 25), getResourceProvider());
            this.c2.setTag(Integer.valueOf(i2));
            this.c2.setTextSize(1, 14.0f);
            this.c2.setTypeface(hl.o());
            this.c2.setSingleLine(true);
            this.c2.setMaxLines(1);
            this.c2.setGravity(17);
            this.Z1.addView(this.c2, rwe.e(-1, -1, 51));
            this.c2.setOnClickListener(new nl1(this, (byte) 7));
            v86 v86Var = new v86(getParentActivity(), this.Da);
            this.i2 = v86Var;
            vsb.X(v86Var, i, getResourceProvider());
            this.i2.setTextSize(1, 13.3f);
            this.i2.setDisablePaddingsOffset(true);
            vsb.G(this.i2, xrb.Zl, getResourceProvider());
            this.i2.setGravity(17);
            this.i2.setPadding(0, hl.M(9.0f), 0, hl.M(9.0f));
            this.b1.addView(this.i2, rwe.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.b1.i(8, this.i2);
            this.b1.h(this.i2);
            TextView textView4 = new TextView(getParentActivity());
            this.a2 = textView4;
            int i3 = xrb.Ye;
            vsb.X(textView4, i3, getResourceProvider());
            this.a2.setVisibility(8);
            this.a2.setTextSize(1, 14.0f);
            this.a2.setTypeface(hl.o());
            this.a2.setSingleLine(true);
            this.a2.setMaxLines(1);
            this.a2.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
            this.a2.setGravity(17);
            TextView textView5 = this.a2;
            float M3 = hl.M(18.0f);
            int M4 = hl.M(4.0f);
            vsb.R(textView5, xrb.W(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, vsb.g(i3, 25), getResourceProvider());
            this.Z1.addView(this.a2, rwe.e(-1, -1, 51));
            this.a2.setOnClickListener(new nl1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.d2 = textView6;
            vsb.X(textView6, i3, getResourceProvider());
            this.d2.setVisibility(8);
            this.d2.setTextSize(1, 14.0f);
            this.d2.setTypeface(hl.o());
            this.d2.setSingleLine(true);
            this.d2.setMaxLines(1);
            this.d2.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
            this.d2.setGravity(17);
            this.d2.setText(xd6.M0(2131745803, null));
            vsb.R(this.d2, xrb.f0(getThemedColor(i3) & 436207615, 3, -1), null, vsb.g(i3, 25), getResourceProvider());
            this.b1.addView(this.d2, rwe.o(-1, 48));
            this.b1.i(4, this.d2);
            this.b1.h(this.d2);
            this.d2.setOnClickListener(new nl1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.j2 = imageView;
            imageView.setImageResource(2131231990);
            this.j2.setContentDescription(xd6.M0(2131751998, null));
            ImageView imageView2 = this.j2;
            int i4 = xrb.i6;
            vsb.R(imageView2, xrb.N(getThemedColor(i4), 0, 0), null, vsb.M(i4), getResourceProvider());
            vsb.s(this.j2, xrb.Ue, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.j2.setScaleType(ImageView.ScaleType.CENTER);
            this.Z1.addView(this.j2, rwe.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.j2.setOnClickListener(new nl1(this, (byte) 10));
        }
    }

    public final int e7(int i) {
        return (int) dp1.f((((this.A0.getMeasuredHeight() - this.ab) - this.R9) - this.w.e()) - hl.M(53.0f), i, 2.0f, -hl.M(2.0f));
    }

    public final boolean e8() {
        if (this.m0 != null && j8()) {
            return true;
        }
        return false;
    }

    public final void e9(View view, boolean[] zArr, m8 m8Var, View view2) {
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
            int i3 = hl.m;
            int i4 = this.l9;
            if (height > 0) {
                i2 = hl.M(8.0f) + height;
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

    public final void eb(int r23, java.util.ArrayList r24, boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.eb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void ec(k97 k97Var) {
        Zb(true, null, null, null, null, true, 0, null, false, 0L, k97Var, true);
    }

    public final void ed(boolean z) {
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
        if ((!i8() || this.x4) && this.a3 != null) {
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
                    this.b3.setInterpolator(v43.h);
                    this.b3.setDuration(360L);
                    this.b3.addListener(new ep1(this, z5, z6, z7));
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
                if (i8() && !this.x4) {
                    boolean z9 = z8;
                    this.O2.c(z9 ? 1 : 0, 1, z9);
                    return;
                }
                this.O2.c((this.V4.size() - 1) - Collections.binarySearch(this.V4, Integer.valueOf(this.Z4), Comparator$CC.reverseOrder()), this.V4.size(), z2);
            }
        }
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.extendActionMode(android.view.Menu):boolean");
    }

    public final void f5() {
        a77 a77Var;
        if (!this.R4 && (a77Var = this.c8) != null) {
            if (this.M6.indexOf(a77Var) >= 0) {
                this.S4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.Q4 != null) {
        } else {
            jm1 jm1Var = new jm1(this, (byte) 12);
            this.Q4 = jm1Var;
            hl.d3(jm1Var);
        }
    }

    public final void f6() {
        int i;
        if (this.g2 == null && getParentActivity() != null) {
            if (this.M2 == null) {
                a6();
            }
            j5c j5cVar = new j5c(getParentActivity(), this, this.currentAccount, a(), H4(), getResourceProvider());
            this.g2 = j5cVar;
            j5cVar.S = new bp1(this, (byte) 2);
            j5cVar.setSideMenuBackgroundDrawable(this.L.c(j5cVar, cyd.o(this.Da), false));
            j5c j5cVar2 = this.g2;
            j5cVar2.setTopMenuBackgroundDrawable(this.L.c(j5cVar2, cyd.o(this.Da), false));
            this.g2.setCurrentTopic(c());
            this.g2.setOnNewTopicSelected(new bp1(this, (byte) 3));
            this.g2.setOnTopicSelected(new rl1(this, (byte) 3));
            this.g2.setOnDialogSelected(new rl1(this, (byte) 4));
            int indexOfChild = this.m1.indexOfChild(this.Z);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.m1.addView(this.g2, i, rwe.f(-1.0f, -1, 51, 0, -hl.M(5.0f), 0, 0));
            this.g2.m();
            Cd();
            hr1 hr1Var = this.X1;
            if (hr1Var != null) {
                hr1Var.bringToFront();
            }
        }
    }

    public final int f7(a77 a77Var) {
        return e7(U6(a77Var, !TextUtils.isEmpty(this.i8))) - pb(a77Var);
    }

    public final boolean f8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.A0 != null && qia.c()) {
            Boolean bool = this.Xb;
            if (bool == null) {
                bool = Boolean.valueOf(oa6.e(360928));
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
                    W4(this.fragmentBeginToShow);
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
                        W4(this.fragmentBeginToShow);
                    }
                    if (qia.o() != 0 && !this.qa && this.fragmentBeginToShow) {
                        if (z && this.f7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable l = this.Da.l();
                        qt1 qt1Var = this.m1;
                        if (qt1Var != null) {
                            l = qt1Var.getBackgroundImage();
                        }
                        if (l instanceof sj7) {
                            sj7 sj7Var = (sj7) l;
                            if (sj7Var.M != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    sj7Var.d();
                                    if (sj7Var.M) {
                                        sj7Var.h = 1.0f - ((sj7Var.h - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        sj7Var.d = true;
                                    }
                                }
                                sj7Var.M = z2;
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                sj7Var.L = f3;
                                sj7Var.x();
                            } else if (z2) {
                                sj7Var.x();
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

    public final void f9(long j) {
        getMediaDataController().J0(j, j, true, this.classGuid, null);
    }

    public final void fb() {
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.classGuid = ConnectionsManager.generateClassGuid();
        this.M7 = 0;
        this.C7 = false;
        this.D7 = true;
        this.z6.clear();
    }

    public final void fc(boolean z, TLRPC.WebPage webPage, boolean z2) {
        ac(z, null, null, webPage, true, 0, null, z2, 0L, true);
    }

    public final void fd(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.fd(int, boolean):void");
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        m8 m8Var = this.i9;
        if (m8Var != null) {
            m8Var.e = false;
            L5(true);
        }
    }

    public final void g5(boolean z) {
        if (this.F5 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i < arrayList.size()) {
                    a77 a77Var = (a77) arrayList.get(i);
                    if (a77Var != null && a77Var.e1() == this.F5.e1() && a77.B0(a77Var.k) == a77.B0(this.F5.k)) {
                        this.F5 = a77Var;
                        ru1 ru1Var = this.D5;
                        if (ru1Var != null) {
                            ru1Var.a(a77Var);
                        }
                        if (z) {
                            e77 e77Var = this.x5;
                            if (e77Var != null) {
                                a77 a77Var2 = this.F5;
                                v67 v67Var = this.B5;
                                if (v67Var == null) {
                                    v67Var = S6(a77Var2.c1());
                                }
                                e77Var.f(a77Var2, v67Var, this.l6, this.D5);
                            }
                            C6();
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

    public final void g6() {
        if (this.e2 == null && getParentActivity() != null) {
            e6();
            if (this.b1 != null) {
                cs1 cs1Var = new cs1(this, getParentActivity(), this, this.Da);
                this.e2 = cs1Var;
                this.b1.addView(cs1Var, rwe.r(-1, 36, 83));
                this.b1.i(12, this.e2);
                this.b1.h(this.e2);
            }
        }
    }

    public final int g7(View view) {
        ed4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom()) + "} chatHeight=" + this.A0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.A0.getPaddingBottom());
        return (this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom();
    }

    public final boolean g8() {
        if (this.f != null && this.h == null && this.g4 == 0 && getMessagesController().r2(this.f.id)) {
            return true;
        }
        return false;
    }

    public final void g9() {
        if (this.o5) {
            this.o5 = false;
            MediaController z = MediaController.z();
            if (z.I() && !z.J() && z.h1 == this.classGuid) {
                z.H0(false);
            }
        }
    }

    public final void ga() {
        T4(5, this.e1, true);
        T4(1, this.a0, false);
        T4(4, this.g3, true);
        T4(3, this.d1, false);
        T4(2, this.T, false);
        float f = this.wd.e;
        npf npfVar = this.Bd;
        float B = uv6.B(1.0f, f, 1.0f - ((float[]) npfVar.b)[5], 1.0f);
        dv1 dv1Var = this.e1;
        if (dv1Var != null) {
            dv1Var.setTotalVisibilityFactor(B);
        }
        pr1 pr1Var = this.a0;
        if (pr1Var != null) {
            pr1Var.setTranslationY(hl.M(54.0f) * B);
        }
        sr1 sr1Var = this.g3;
        if (sr1Var != null) {
            sr1Var.setTranslationY(hl.M(54.0f) * B);
        }
        tr1 tr1Var = this.d1;
        if (tr1Var != null) {
            tr1Var.setTranslationY(hl.M(54.0f) * B);
        }
        sr1 sr1Var2 = this.T;
        if (sr1Var2 != null) {
            sr1Var2.setTranslationY(hl.M(54.0f) * B);
        }
        ha2 ha2Var = this.U;
        if (ha2Var != null) {
            ha2Var.setInputBubbleAlpha((int) ((1.0f - B) * 255.0f));
            this.U.setInputBubbleTranslationY(hl.M(54.0f) * B);
        }
        tr1 tr1Var2 = this.d1;
        fm0 fm0Var = this.ud;
        if (tr1Var2 != null) {
            tr1Var2.setTotalVisibilityFactor((1.0f - fm0Var.e) * ((float[]) npfVar.b)[3]);
        }
        jd2 jd2Var = this.oa;
        if (jd2Var != null) {
            float f2 = fm0Var.e;
            if (jd2Var.T != f2) {
                jd2Var.T = f2;
                this.fragmentView.invalidate();
            }
        }
        B5();
    }

    public final void gb() {
        this.rc = null;
        this.pc = 0;
        this.qc = -1;
        this.sc = null;
        this.tc = null;
        this.y1.d(false);
    }

    public final void gc(boolean z) {
        if (this.m3 != null && !Z7()) {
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
                this.v3.addListener(new bq1(this, (byte) 4));
                this.v3.start();
            }
            if (!z) {
                O7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void gd() {
        a77 a77Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.x4 && !this.X4.isEmpty() && this.V4.size() == 1 && ((Integer) this.V4.get(0)).intValue() == c() + 1) {
            a77Var = (a77) this.X4.get(this.V4.get(0));
        } else {
            a77Var = null;
        }
        this.n4 = a77Var;
        if (this.x4 && a77Var != null && (message = a77Var.k) != null && (tL_forumTopic = this.r4) != null && !a77.u5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.n4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (gd2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!gd2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
                    return;
                }
            }
            this.n4 = null;
        }
    }

    @Override
    public final um5 getBackButtonState() {
        return um5.a;
    }

    @Override
    public final xt3 getEdgeToEdgeSupportMode() {
        return xt3.c;
    }

    @Override
    public final ed2 getGroupCall() {
        ed2 ed2Var;
        if (this.g4 == 0 && (ed2Var = this.p8) != null && (ed2Var.b instanceof TLRPC.TL_groupCall)) {
            return ed2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.g4 == 2) {
            ArrayList arrayList = this.M6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hl.M(80.0f) + U6((a77) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public trb getResourceProvider() {
        return this.Da;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        xpa xpaVar;
        xpa xpaVar2;
        View view;
        a34 a34Var;
        a34 a34Var2;
        a34 a34Var3;
        a34 a34Var4;
        a34 a34Var5;
        a34 a34Var6;
        a34 a34Var7;
        a34 a34Var8;
        a34 a34Var9;
        a34 a34Var10;
        a34 a34Var11;
        a34 a34Var12;
        View view2;
        if (this.w7) {
            return null;
        }
        int i = 0;
        if (this.za) {
            this.za = false;
            return null;
        }
        t00 t00Var = new t00(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ee));
        arrayList.add(new xsb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Fe));
        arrayList.add(new xsb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ge));
        arrayList.add(new xsb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.He));
        a8();
        arrayList.add(new xsb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.G8));
        arrayList.add(new xsb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.E8));
        arrayList.add(new xsb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.F8));
        sq1 sq1Var = this.p1;
        if (sq1Var != null) {
            xpaVar = sq1Var.getTitleTextView();
        } else {
            xpaVar = null;
        }
        arrayList.add(new xsb(xpaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.A8));
        sq1 sq1Var2 = this.p1;
        if (sq1Var2 != null) {
            xpaVar2 = sq1Var2.getTitleTextView();
        } else {
            xpaVar2 = null;
        }
        int i2 = xrb.B8;
        arrayList.add(new xsb(xpaVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        sq1 sq1Var3 = this.p1;
        if (sq1Var3 != null) {
            view = sq1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new xsb(i2, view));
        arrayList.add(new xsb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.C8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = xrb.D8;
        arrayList.add(new xsb(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.x8));
        a67 a67Var = (a67) getThemedDrawable("drawableMsgIn");
        a67 a67Var2 = (a67) getThemedDrawable("drawableMsgInMedia");
        a67 a67Var3 = (a67) getThemedDrawable("drawableMsgInSelected");
        a67 a67Var4 = (a67) getThemedDrawable("drawableMsgInMediaSelected");
        a67 a67Var5 = (a67) getThemedDrawable("drawableMsgOut");
        a67 a67Var6 = (a67) getThemedDrawable("drawableMsgOutMedia");
        a67 a67Var7 = (a67) getThemedDrawable("drawableMsgOutSelected");
        a67 a67Var8 = (a67) getThemedDrawable("drawableMsgOutMediaSelected");
        if (a67Var != null) {
            Drawable[] drawableArr = a67Var.A;
            int i4 = xrb.ta;
            arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, drawableArr, (wsb) null, i4));
            arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, a67Var2.A, (wsb) null, i4));
            Drawable[] drawableArr2 = a67Var5.A;
            int i5 = xrb.tb;
            arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, drawableArr2, (wsb) null, i5));
            arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, a67Var6.A, (wsb) null, i5));
        }
        if (!this.Da.p(false)) {
            arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, new Drawable[]{a67Var5, a67Var6}, (wsb) null, xrb.ub));
            arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, new Drawable[]{a67Var5, a67Var6}, (wsb) null, xrb.vb));
            arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, new Drawable[]{a67Var5, a67Var6}, (wsb) null, xrb.wb));
        }
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, new Drawable[]{a67Var7, a67Var8}, (wsb) null, xrb.Sc));
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.hd));
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.id));
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Nd));
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Tb));
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Vd));
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Zb));
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Wd));
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.ac));
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.bc));
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.nc));
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.pc));
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.oc));
        arrayList.add(new xsb(this.A0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.gf));
        this.Da.getClass();
        sr1 sr1Var = this.g3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = xrb.Je;
        arrayList.add(new xsb(sr1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (wsb) null, i6));
        arrayList.add(new xsb(this.T, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (wsb) null, i6));
        arrayList.add(new xsb(this.a0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (wsb) null, xrb.Ol));
        arrayList.add(new xsb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Qe));
        arrayList.add(new xsb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Re));
        arrayList.add(new xsb(this.a0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (wsb) null, xrb.bg));
        arrayList.add(new xsb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.eg));
        pr1 pr1Var = this.a0;
        int i7 = xrb.dg;
        arrayList.add(new xsb(pr1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i7));
        arrayList.add(new xsb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i7));
        arrayList.add(new xsb(this.a0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (wsb) null, xrb.fg));
        arrayList.add(new xsb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (wsb) null, xrb.Uf));
        arrayList.add(new xsb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, t00Var, xrb.Xf));
        pr1 pr1Var2 = this.a0;
        if (pr1Var2 != null) {
            a34Var = pr1Var2.getEmojiView();
        } else {
            a34Var = null;
        }
        arrayList.add(new xsb(a34Var, 0, new Class[]{a34.class}, (String[]) null, (Drawable[]) null, t00Var, xrb.Cf));
        pr1 pr1Var3 = this.a0;
        if (pr1Var3 != null) {
            a34Var2 = pr1Var3.getEmojiView();
        } else {
            a34Var2 = null;
        }
        arrayList.add(new xsb(a34Var2, 0, new Class[]{a34.class}, (String[]) null, (Drawable[]) null, t00Var, xrb.Df));
        pr1 pr1Var4 = this.a0;
        if (pr1Var4 != null) {
            a34Var3 = pr1Var4.getEmojiView();
        } else {
            a34Var3 = null;
        }
        arrayList.add(new xsb(a34Var3, 0, new Class[]{a34.class}, (String[]) null, (Drawable[]) null, t00Var, xrb.Ef));
        pr1 pr1Var5 = this.a0;
        if (pr1Var5 != null) {
            a34Var4 = pr1Var5.getEmojiView();
        } else {
            a34Var4 = null;
        }
        arrayList.add(new xsb(a34Var4, 0, new Class[]{a34.class}, (String[]) null, (Drawable[]) null, t00Var, xrb.Gf));
        pr1 pr1Var6 = this.a0;
        if (pr1Var6 != null) {
            a34Var5 = pr1Var6.getEmojiView();
        } else {
            a34Var5 = null;
        }
        arrayList.add(new xsb(a34Var5, 0, new Class[]{a34.class}, (String[]) null, (Drawable[]) null, t00Var, xrb.Hf));
        pr1 pr1Var7 = this.a0;
        if (pr1Var7 != null) {
            a34Var6 = pr1Var7.getEmojiView();
        } else {
            a34Var6 = null;
        }
        arrayList.add(new xsb(a34Var6, 0, new Class[]{a34.class}, (String[]) null, (Drawable[]) null, t00Var, xrb.Jf));
        pr1 pr1Var8 = this.a0;
        if (pr1Var8 != null) {
            a34Var7 = pr1Var8.getEmojiView();
        } else {
            a34Var7 = null;
        }
        arrayList.add(new xsb(a34Var7, 0, new Class[]{a34.class}, (String[]) null, (Drawable[]) null, t00Var, xrb.Kf));
        pr1 pr1Var9 = this.a0;
        if (pr1Var9 != null) {
            a34Var8 = pr1Var9.getEmojiView();
        } else {
            a34Var8 = null;
        }
        arrayList.add(new xsb(a34Var8, 0, new Class[]{a34.class}, (String[]) null, (Drawable[]) null, t00Var, xrb.Of));
        pr1 pr1Var10 = this.a0;
        if (pr1Var10 != null) {
            a34Var9 = pr1Var10.getEmojiView();
        } else {
            a34Var9 = null;
        }
        arrayList.add(new xsb(a34Var9, 0, new Class[]{a34.class}, (String[]) null, (Drawable[]) null, t00Var, xrb.Ff));
        pr1 pr1Var11 = this.a0;
        if (pr1Var11 != null) {
            a34Var10 = pr1Var11.getEmojiView();
        } else {
            a34Var10 = null;
        }
        arrayList.add(new xsb(a34Var10, 0, new Class[]{a34.class}, (String[]) null, (Drawable[]) null, t00Var, xrb.Bf));
        pr1 pr1Var12 = this.a0;
        if (pr1Var12 != null) {
            a34Var11 = pr1Var12.getEmojiView();
        } else {
            a34Var11 = null;
        }
        arrayList.add(new xsb(a34Var11, 0, new Class[]{a34.class}, (String[]) null, (Drawable[]) null, t00Var, xrb.Mf));
        pr1 pr1Var13 = this.a0;
        if (pr1Var13 != null) {
            a34Var12 = pr1Var13.getEmojiView();
        } else {
            a34Var12 = null;
        }
        arrayList.add(new xsb(a34Var12, 0, new Class[]{a34.class}, (String[]) null, (Drawable[]) null, t00Var, xrb.If));
        pr1 pr1Var14 = this.a0;
        if (pr1Var14 != null) {
            m9c trendingStickersAlert = pr1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.S());
            }
            arrayList.add(new xsb((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.a0.getStickersArrowDrawable()}, (wsb) null, xrb.Nl));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.N3;
            } else {
                view2 = this.O3;
            }
            arrayList.add(new xsb(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.wj));
        }
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Pf));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Qf));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Rf));
        arrayList.add(new xsb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wsb) null, xrb.v7));
        arrayList.add(new xsb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (wsb) null, xrb.u7));
        arrayList.add(new xsb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (wsb) null, xrb.A7));
        arrayList.add(new xsb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wsb) null, xrb.y7));
        arrayList.add(new xsb(this.O2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.d6));
        NumberTextView numberTextView = this.U2;
        int i9 = xrb.We;
        arrayList.add(new xsb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i9));
        ImageView imageView = this.h3;
        int i10 = xrb.z8;
        arrayList.add(new xsb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i10));
        arrayList.add(new xsb(this.i3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i10));
        arrayList.add(new xsb(this.n1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Zc));
        arrayList.add(new xsb(this.A0, 131072, new Class[]{lf2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (wsb) null, xrb.xf));
        b81 b81Var = this.S;
        int i11 = xrb.cd;
        arrayList.add(new xsb(b81Var, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i11));
        arrayList.add(new xsb(this.q2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i11));
        arrayList.add(new xsb(this.n1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i11));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.K6));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.k6));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Mc));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.lg));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.mg));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Kh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Lh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Mh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Nh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Oh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ph));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Qh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Rh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Sh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Th));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Uh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Vh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Wh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Zh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.ai));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.bi));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Xh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Yh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.a7));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Jc));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.tk));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.vk));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.uk));
        int i12 = xrb.wk;
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i12));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i12));
        sz1 sz1Var = this.Ea;
        if (sz1Var != null) {
            arrayList.add(new xsb(sz1Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i9));
            arrayList.add(new xsb(sz1Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ue));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xsb) obj).n = this.Da;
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
        Paint d = this.Da.d(str);
        if (d != null) {
            return d;
        }
        return xrb.T0(str);
    }

    public final void h5() {
        tr1 tr1Var;
        sr1 sr1Var;
        sr1 sr1Var2;
        pr1 pr1Var = this.a0;
        if (pr1Var != null && pr1Var.o4) {
            MediaController.z().O = false;
            return;
        }
        TLRPC.Chat chat = this.e;
        if (chat != null && !gd2.v(chat)) {
            MediaController.z().O = false;
        } else if (!a.x && (((tr1Var = this.d1) == null || tr1Var.getVisibility() != 0) && (((sr1Var = this.T) == null || sr1Var.getVisibility() != 0) && ((sr1Var2 = this.g3) == null || sr1Var2.getVisibility() != 0)))) {
            MediaController.z().O = true;
        } else {
            MediaController.z().O = false;
        }
    }

    public final void h6() {
        if (this.N3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Da);
            this.N3 = undoView;
            undoView.setAdditionalTranslationY(hl.M(51.0f));
            this.m1.addView(this.N3, rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final tu1 h7() {
        tu1 tu1Var = this.nd;
        if (tu1Var == null) {
            tu1 tu1Var2 = new tu1(this);
            this.nd = tu1Var2;
            return tu1Var2;
        }
        return tu1Var;
    }

    public final boolean h8() {
        if (getUserConfig().e() == a() && !getMessagesController().F1().b && getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void h9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        if (tL_error == null) {
            qu6.d0(this.currentAccount).H0(false, true, null);
            ka(user.id, this.D8, false);
        }
    }

    public final void ha(boolean z, boolean z2) {
        if (this.S3) {
            hl.e3(new my(this, (byte) 17), 200L);
            if (z2) {
                this.S3 = false;
            }
        }
        if (z && !this.ob) {
            hl.W2(getParentActivity(), this.classGuid);
        }
    }

    public final void hb(defpackage.fc2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.hb(fc2):void");
    }

    public final void hc(boolean z) {
        if (this.n3 != null && !Z7()) {
            if (this.n3.getTag() == null) {
                ValueAnimator valueAnimator = this.w3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.n3.setTag(1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x3, 1.0f);
                this.w3 = ofFloat;
                ofFloat.setDuration(150L);
                this.w3.addUpdateListener(new sl1(this, (byte) 3));
                this.w3.addListener(new bq1(this, (byte) 6));
                this.w3.start();
            }
            if (!z) {
                O7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void hd(boolean z) {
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
    public final boolean hideKeyboardOnShow() {
        a77 a77Var = this.m4;
        if (a77Var != null && a77Var.M1() == 0 && gd2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    @Override
    public TLRPC.User i() {
        return this.f;
    }

    public final boolean i5(boolean z, boolean z2) {
        pr1 pr1Var = this.a0;
        if (pr1Var == null || !pr1Var.W0()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
            boolean z3 = this.a0.d1;
            id idVar = alertDialog$Builder.a;
            if (z3) {
                idVar.S = xd6.M0(2131751352, null);
                idVar.U = xd6.M0(2131751353, null);
            } else {
                idVar.S = xd6.M0(2131751349, null);
                idVar.U = xd6.M0(2131751350, null);
            }
            alertDialog$Builder.j(xd6.M0(2131751351, null), new u41((byte) 2, this, z2));
            alertDialog$Builder.g(xd6.M0(2131751728, null), null);
            showDialog(idVar);
            return true;
        }
        return true;
    }

    public final ArrayList i6(a77 a77Var, boolean z) {
        ArrayList u = se4.u(a77Var);
        int e1 = a77Var.e1();
        a77Var.A0();
        if (e1 != 0) {
            ArrayList arrayList = this.M6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a77 a77Var2 = (a77) arrayList.get(size);
                if ((a77.B0(a77Var2.k) != this.d7 || a77.B0(a77Var.k) == this.d7) && (((this.h == null && a77Var2.e1() > e1) || (this.h != null && a77Var2.e1() < e1)) && ((a77.Q4(a77Var2.k) || a77Var2.g4()) && !a77Var2.R4() && !a77Var2.f4() && (!z || (a77Var2.k.media_unread && !a77Var2.N3()))))) {
                    u.add(a77Var2);
                }
            }
        }
        return u;
    }

    public final long i7() {
        a77 a77Var;
        TLRPC.Message message;
        a77 a77Var2;
        TLRPC.Message message2;
        if (!gd2.p0(this.e) || !gd2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.s4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (a77Var2 = this.H5) != null && (message2 = a77Var2.k) != null) {
            return ig3.n(message2.saved_peer_id);
        }
        if (i == 0 && (a77Var = this.F5) != null && (message = a77Var.k) != null) {
            return ig3.n(message.saved_peer_id);
        }
        return j;
    }

    public final boolean i8() {
        if (this.m4 != null) {
            return true;
        }
        return false;
    }

    public final void i9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ef7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new mo1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void ia() {
        this.R4 = true;
        rt1 rt1Var = this.w9;
        hl.r(rt1Var.f0);
        rt1Var.z = false;
        jm1 jm1Var = new jm1(this, (byte) 29);
        int i = this.W7;
        if (i != 0) {
            sb(i, 0, false, this.V7 ? 1 : 0, true, 0, null, null, jm1Var);
            return;
        }
        int i2 = this.U7;
        if (i2 > 0) {
            sb(i2, 0, true, this.V7 ? 1 : 0, true, 0, null, null, jm1Var);
            return;
        }
        rb(!this.Rb, jm1Var);
        this.Rb = false;
        if (!this.V4.isEmpty()) {
            this.c5 = true;
            this.b5 = ((Integer) this.V4.get(0)).intValue();
        }
    }

    public final void ib() {
        sj7 j;
        av1 av1Var = this.Da;
        if (av1Var != null) {
            Drawable l = av1Var.l();
            if (this.fragmentView != null) {
                l = this.m1.getBackgroundImage();
            }
            if (l instanceof n82) {
                l = ((n82) l).c(true);
            }
            if (l instanceof sj7) {
                ((sj7) l).v(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof a67) && (j = ((a67) themedDrawable).j()) != null) {
                j.v(false);
            }
        }
    }

    public final boolean ic() {
        pr1 pr1Var = this.a0;
        if (pr1Var != null && pr1Var.getVisibility() == 0) {
            SharedPreferences e1 = ef7.e1();
            if (!e1.getBoolean("gifhint", false)) {
                e1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.t2 == null) {
                    if (!this.t5) {
                        pr1 pr1Var2 = this.a0;
                        if (pr1Var2 != null) {
                            pr1Var2.a0();
                            qu6.d0(pr1Var2.R).Y0(true, true, false, 0);
                            py1 py1Var = pr1Var2.V0;
                            py1Var.K(false, false);
                            py1Var.P(false, false);
                            py1Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        qt1 qt1Var = this.m1;
                        int indexOfChild = qt1Var.indexOfChild(this.U);
                        if (indexOfChild != -1) {
                            pr1 pr1Var3 = this.a0;
                            pr1Var3.a0();
                            qu6.d0(pr1Var3.R).Y0(true, true, false, 0);
                            py1 py1Var2 = pr1Var3.V0;
                            py1Var2.K(false, false);
                            py1Var2.P(false, false);
                            py1Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.L2 = view;
                            view.setBackgroundResource(2131232693);
                            int i = indexOfChild + 1;
                            qt1Var.addView(this.L2, i, rwe.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            ni5 w4 = w4(310.0f, 3, i, false);
                            this.t2 = w4;
                            w4.d = 2300L;
                            w4.u(xd6.M0(2131743913, null));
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
        if (this.A1 > 0 && ((i = this.g4) == 0 || i == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.y1.e(3, z2, z);
        this.y1.c(3, this.A1, z);
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int w0;
        if (a8()) {
            trb resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                w0 = resourceProvider.f(xrb.w8);
            } else {
                w0 = xrb.w0(null, xrb.w8, true);
            }
            if (fn2.h(w0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = xrb.I.o();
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
        l4c l4cVar;
        ms1 ms1Var;
        x49 x49Var;
        if ((this.g4 == 5 && (this.M6.isEmpty() || this.s4 == 0)) || (((l4cVar = this.n0) != null && (l4cVar.y > 0.0f || l4cVar.c0)) || this.A9 || this.yd.f || !this.M9 || (((ms1Var = this.eb) != null && ms1Var.s) || ((x49Var = this.wa) != null && x49Var.a())))) {
            return false;
        }
        return true;
    }

    public final void j5() {
        if (!this.Lc) {
            this.Lc = true;
            if (!this.Mc && this.g4 == 0 && !getMessagesController().F1().b && getMessagesController().F1().c() > 2) {
                if (this.K1 != null && ef7.e1().getInt("savedhint", 0) < 1) {
                    this.K1.w();
                    this.Mc = true;
                    ef7.e1().edit().putInt("savedhint", ef7.e1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", ef7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.L1 != null && ef7.e1().getInt("savedsearchhint", 0) < 1) {
                    this.L1.w();
                    this.Mc = true;
                    ef7.e1().edit().putInt("savedsearchhint", ef7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else {
                    k5();
                }
            }
        }
    }

    public final void j6(int i, int i2, boolean z) {
        this.D0.N.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.M6;
            if (i3 >= arrayList.size()) {
                break;
            }
            a77 a77Var = (a77) arrayList.get(i3);
            int i4 = a77Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.D0.N.add(a77Var);
            }
            i3++;
        }
        yq1 yq1Var = this.A0;
        if (yq1Var != null) {
            yq1Var.setEmptyView(null);
        }
        if (this.D0.N.isEmpty()) {
            rc(true);
        }
        lt1 lt1Var = this.D0;
        lt1Var.M = true;
        lt1Var.J(true);
        h6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 81, new po1(this, i, i2, z), new in1(this, (byte) 18));
    }

    public final int j7() {
        return this.m1.getBackgroundSizeY();
    }

    public final boolean j8() {
        if (b8()) {
            return getMessagesController().F1().e();
        }
        j5c j5cVar = this.g2;
        if (j5cVar == null || !j5cVar.a.f) {
            return false;
        }
        if (!gd2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!jfc.w(user) || !user.bot_forum_sidebar) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void j9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        if (tL_error == null) {
            tL_attachMenuBot.side_menu_disclaimer_needed = false;
            tL_attachMenuBot.inactive = false;
            qu6.d0(this.currentAccount).H0(false, true, null);
            ka(user.id, this.D8, false);
        }
    }

    public final void jb() {
        boolean z;
        a77 a77Var;
        CharSequence charSequence;
        boolean z2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j;
        tr1 tr1Var;
        pr1 pr1Var = this.a0;
        if (pr1Var != null && pr1Var.s2) {
            return;
        }
        TLRPC.SuggestedPost suggestedPost = null;
        if (!this.m5 && pr1Var != null && (tr1Var = this.d1) != null && tr1Var.getVisibility() != 0) {
            a77Var = this.F5;
            charSequence = hl.n1(this.a0.getDraftMessage());
            z = this.a0.N3;
        } else {
            z = true;
            a77Var = null;
            charSequence = null;
        }
        if (this.E5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        qu6 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && hl.X0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Y = mediaDataController.Y(charSequenceArr, z2, false);
        long M5 = M5(a77Var);
        TLRPC.DraftMessage T = getMediaDataController().T(this.l6, M5);
        if (T != null) {
            richMessage = T.rich_message;
        } else {
            richMessage = null;
        }
        qu6 mediaDataController2 = getMediaDataController();
        long j2 = this.l6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (a77Var != null && !a77Var.p && a77Var.j1 == null && !this.E5) {
            message = a77Var.k;
        } else {
            message = null;
        }
        ru1 ru1Var = this.D5;
        k97 k97Var = this.y5;
        if (k97Var != null) {
            suggestedPost = k97Var.c();
        }
        TLRPC.SuggestedPost suggestedPost2 = suggestedPost;
        pr1 pr1Var2 = this.a0;
        if (pr1Var2 != null) {
            j = pr1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.U1(j2, M5, charSequence2, Y, message, ru1Var, suggestedPost2, j, !z, false, richMessage);
    }

    public final void jc() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                hl.e3(new my(this, (byte) 4), 1000L);
            }
        }
    }

    public final void jd(boolean z) {
        String M0;
        if (this.g4 != 3 && !jfc.w(this.f)) {
            sq1 sq1Var = this.p1;
            if (sq1Var != null && this.s4 != 0) {
                if (this.x4) {
                    Ad();
                } else {
                    boolean z2 = this.v4;
                    a77 a77Var = this.m4;
                    if (z2) {
                        if (a77Var != null && a77Var.x2()) {
                            this.p1.setTitle(xd6.G(this.m4.M1(), "Comments", new Object[0]));
                        } else {
                            this.p1.setTitle(xd6.M0(2131751953, null));
                        }
                    } else if (a77Var != null) {
                        sq1Var.setTitle(xd6.G(a77Var.M1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.q4 != null) {
                if (this.m4.M1() == 0) {
                    if (this.v4) {
                        M0 = xd6.M0(2131747949, null);
                    } else {
                        M0 = xd6.M0(2131747891, null);
                    }
                } else {
                    M0 = xd6.M0(2131751332, null);
                }
                a77 a77Var2 = this.q4;
                a77Var2.k.message = M0;
                a77Var2.v = M0;
                if (z) {
                    this.D0.M(a77Var2, true, false);
                }
            }
        }
    }

    @Override
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean z3;
        String str2;
        E6(str, null);
        if (q5()) {
            if (!arrayList3.isEmpty() && !TextUtils.isEmpty(str)) {
                iba b = iba.b(str, this.l6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = W6();
                z3 = z2;
                b.L = z3;
                b.Q = j2;
                b.R = i7();
                b.T = this.y5;
                kba.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.l6, false, false, true, 0, 0, null, -1, j2, i7(), this.y5);
            k5 accountInstance = getAccountInstance();
            kba.U(i, this.l6, j, j2, i7(), accountInstance, this.D5, null, this.F5, this.m4, this.H5, this.y5, null, W6(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            D4();
        }
    }

    public final void k5() {
        fc2 fc2Var;
        ni5 ni5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        ni5 ni5Var2 = this.M1;
        if (ni5Var2 != null && !ni5Var2.W && !this.Oc && this.Lc && !this.yd.f && System.currentTimeMillis() - this.Nc > 1800 && ef7.e1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof fc2) {
                        fc2Var = (fc2) childAt;
                        l89 l89Var = fc2Var.O;
                        a77 primaryMessageObject = fc2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !l89Var.s.isEmpty()) {
                            fc2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + l89Var.c;
                            if (f >= hl.M(240.0f) && f <= (hl.q.y - hl.M(25.0f)) - hl.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    fc2Var = null;
                    break;
                }
            }
            if (fc2Var != null) {
                l89 l89Var2 = fc2Var.O;
                this.Oc = true;
                fc2Var.getLocationInWindow(iArr);
                this.M1.setTranslationY(((iArr[1] - ni5Var.getTop()) - hl.M(120.0f)) + l89Var2.c);
                this.M1.p(0.0f, (((i89) l89Var2.s.get(0)).z / 2.0f) + (-hl.M(16.0f)) + iArr[0] + l89Var2.b);
                this.M1.w();
                ef7.e1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            hl.r(new my(this, (byte) 16));
            hl.e3(new my(this, (byte) 16), 2000L);
        }
    }

    public final void k6(fc2 fc2Var, a77 a77Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        fc2 fc2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        a77 a77Var2 = a77Var;
        final tu0 tu0Var = new tu0(this, a77Var2, characterStyle, (byte) 26);
        jw5 L = jw5.L(this, fc2Var);
        dy9 dy9Var = new dy9(getParentActivity(), this.Da);
        L.p = new fm1(dy9Var, (byte) 0);
        if (!str.startsWith("video?") && !n01.g(Uri.parse(str), false, null)) {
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
            fc2Var2 = fc2Var;
        } else {
            if (z2 && !z3) {
                i3 = 2131231932;
            } else {
                i3 = 2131232273;
            }
            if (z2 && !z3) {
                i4 = 2131747510;
            } else {
                i4 = 2131747536;
            }
            String M0 = xd6.M0(i4, null);
            z4 = z;
            i = 2131232273;
            str2 = "mailto:";
            mc7 mc7Var = new mc7(this, str, characterStyle, a77Var2, fc2Var, z2, z3, tu0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            a77Var2 = a77Var2;
            z6 = z2;
            fc2Var2 = fc2Var;
            L.b(i3, M0, mc7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, xd6.M0(2131747512, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    tu0 tu0Var2 = tu0Var;
                    cv1 cv1Var = this;
                    switch (b) {
                        case 0:
                            cv1Var.R8(tu0Var2, str3);
                            return;
                        default:
                            cv1Var.S8(tu0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !T2) {
            L.b(2131231932, xd6.M0(2131747510, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    tu0 tu0Var2 = tu0Var;
                    cv1 cv1Var = this;
                    switch (b) {
                        case 0:
                            cv1Var.R8(tu0Var2, str3);
                            return;
                        default:
                            cv1Var.S8(tu0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia m1 = a77.m1(a77Var2);
        if ((m1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = m1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            L.b(2131231841, xd6.M0(2131747509, null), new hm1(this, a77Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751720;
        } else if (startsWith) {
            i2 = 2131751718;
        } else {
            i2 = 2131751719;
        }
        L.b(2131232111, xd6.M0(i2, null), new lg(this, str, a77Var2, startsWith, (byte) 5), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232523, xd6.M0(2131742491, null), new jl1(this, str, (byte) 2), false);
        }
        dy9Var.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            dy9Var.f(fc2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof gcc) {
            String d = n01.d(((gcc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            dy9Var.f(fc2Var2, characterStyle2, spannableString2, false);
        } else {
            dy9Var.f(fc2Var2, characterStyle2, null, false);
        }
        showDialog(dy9Var);
    }

    public final float k7(View view) {
        return ((view.getY() + this.actionBar.getMeasuredHeight()) - this.m1.getBackgroundTranslationY()) - ((1.0f - this.W9) * this.R9);
    }

    public final void k8(int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        int i4;
        ArrayList arrayList = this.M6;
        if (!arrayList.isEmpty()) {
            a77 a77Var = (a77) b00.g(1, arrayList);
            if ((((a77) arrayList.get(0)).k.date >= i && a77Var.k.date <= i) || (a77Var.k.date >= i && this.U6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    a77 a77Var2 = (a77) arrayList.get(size);
                    if (a77Var2.k.date >= i && a77Var2.e1() != 0) {
                        int e1 = a77Var2.e1();
                        if (a77.B0(a77Var2.k) == this.d7) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                        I(e1, 0, i4, 0, false, true);
                        return;
                    }
                }
            } else if (!ig3.B(this.l6)) {
                int M0 = this.C0.M0();
                int K0 = this.C0.K0();
                while (true) {
                    if (K0 <= M0) {
                        lt1 lt1Var = this.D0;
                        int i5 = lt1Var.K;
                        if (K0 >= i5 && K0 < lt1Var.L && (message = ((a77) arrayList.get(K0 - i5)).k) != null) {
                            if (message.date < i) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            if (x()) {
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
                this.q9.l(i2);
                id idVar = this.ic;
                if (idVar != null) {
                    idVar.dismiss();
                }
                ed(false);
                id idVar2 = new id(3, this.Da, getParentActivity());
                this.ic = idVar2;
                idVar2.setOnCancelListener(this.La);
                this.ic.q(1000L);
                int i6 = this.n6;
                this.s9 = i6;
                this.u9 = false;
                this.z6.add(Integer.valueOf(i6));
                this.t9 = 0;
                this.v9 = false;
                ef7 messagesController = getMessagesController();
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
                Sc();
                this.n3.setTag(null);
            }
        }
    }

    public final void k9(TLRPC.User user, AtomicBoolean atomicBoolean, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ef7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new mo1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void ka(long j, String str, boolean z) {
        la();
        g41 g41Var = this.Y1;
        if (g41Var != null) {
            g41Var.y1(j, str, z, false);
        }
    }

    public final void kb() {
        fc2 fc2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.A0.getChildCount()) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof lf2) && childAt.getBottom() > 0 && childAt.getTop() < this.A0.getHeight()) {
                fc2Var = childAt;
                break;
            }
            if (childAt instanceof fc2) {
                fc2 fc2Var2 = (fc2) childAt;
                int min = Math.min(fc2Var2.getBottom(), this.A0.getHeight()) - Math.max(0, fc2Var2.getTop());
                if (min > i2) {
                    fc2Var = fc2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (fc2Var != null) {
            br1 br1Var = this.C0;
            this.A0.getClass();
            br1Var.h1(RecyclerView.S(fc2Var), fc2Var.getTop() - ((int) this.R9), false);
        }
    }

    public final void kc(a77 a77Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        w21 G = e31.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new kl1(this, i);
        G.k(true);
        this.V3 = a77Var;
        this.W3 = i;
    }

    public final void kd(int i, a77 a77Var) {
        a77 a77Var2;
        SparseArray sparseArray = this.I6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (a77Var == null) {
            a77Var2 = new a77(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            a77Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            a77 a77Var3 = (a77) this.G6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (a77Var3 != null) {
                if (a77Var == null) {
                    a77Var3.C = a77Var2;
                } else {
                    a77Var3.C = a77Var;
                }
                lt1 lt1Var = this.D0;
                if (lt1Var != null) {
                    lt1Var.M(a77Var3, true, false);
                }
            }
        }
        if (a77Var == null) {
            sparseArray.remove(i);
        }
    }

    public final void l5(boolean z) {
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
            lt1 lt1Var = this.D0;
            if (lt1Var.O) {
                int i6 = lt1Var.F;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().R0();
                    return;
                }
                return;
            }
            final int b = lt1Var.b();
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
                    fh5 a = fh5.a(this.currentAccount);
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
            hl.d3(new Runnable() {
                @Override
                public final void run() {
                    cv1.this.o8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void l6(CharacterStyle characterStyle, boolean z, a77 a77Var, fc2 fc2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        a77 a77Var2;
        a77 a77Var3;
        a77 a77Var4;
        TLRPC.WebPage webPage2;
        a77 a77Var5;
        fc2 fc2Var2;
        a77 messageObject;
        ArrayList arrayList;
        v67 v67Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!Y7() && (a77Var == null || (message = a77Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            fc2 fc2Var3 = null;
            if (characterStyle instanceof dcc) {
                if (objArr == null || a() == 489000) {
                    ((dcc) characterStyle).a();
                    h6();
                    UndoView undoView = this.N3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && fc2Var != null) {
                    fc2Var.i3(-1);
                }
            } else if (characterStyle instanceof hcc) {
                TLRPC.User X1 = getMessagesController().X1(Utilities.A(((hcc) characterStyle).getURL()));
                if (X1 != null) {
                    ef7.s1(this.currentAccount).I3(X1, null, this, 0);
                }
                if (z && fc2Var != null) {
                    fc2Var.i3(-1);
                }
                X9(a77Var, false, false);
            } else if (characterStyle instanceof qp4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((qp4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = fc2Var.getMessageObject()) == null) {
                    fc2Var2 = fc2Var;
                } else {
                    if (messageObject.c1() != 0 && (v67Var = (v67) this.P6.f(messageObject.c1())) != null) {
                        arrayList = v67Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = se4.u(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = xd6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    jw5 L = jw5.L(this, fc2Var);
                    dy9 dy9Var = new dy9(getParentActivity(), this.Da);
                    L.p = new fm1(dy9Var, (byte) 0);
                    L.b(2131232111, xd6.M0(2131746051, null), new om1(this, dy9Var, A, (byte) 0), false);
                    fc2Var2 = fc2Var;
                    L.b(2131232085, xd6.M0(2131746052, null), new bd7(this, L, messageObject, fc2Var, A, tL_messageEntityFormattedDate, dy9Var, (byte) 5), false);
                    L.b(2131232270, xd6.M0(2131746050, null), new pm1(this, L, e, tL_messageEntityFormattedDate, arrayList2, dy9Var, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    dy9Var.e(L);
                    dy9Var.f(fc2Var2, characterStyle, spannableString, false);
                    showDialog(dy9Var);
                }
                if (fc2Var2 != null) {
                    fc2Var2.i3(-1);
                }
            } else if (characterStyle instanceof ecc) {
                String url = ((ecc) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    m6(fc2Var, characterStyle, url.substring(4));
                    if (z && fc2Var != null) {
                        fc2Var.i3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.G6;
                if (a77Var != null) {
                    if (url.startsWith("/")) {
                        if (bcc.h) {
                            pr1 pr1Var = this.a0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            pr1Var.L1(a77Var, url, z, z4);
                            if (!z && this.a0.getFieldText() == null) {
                                C7(false);
                            }
                        }
                        if (z && fc2Var != null) {
                            fc2Var.i3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (a77Var.d5()) {
                            webPage2 = a77Var.k.media.webpage;
                            a77Var4 = a77Var;
                        } else {
                            a77 a77Var6 = a77Var.C;
                            if (a77Var6 != null && a77Var6.d5()) {
                                a77Var4 = a77Var.C;
                                webPage2 = a77Var4.k.media.webpage;
                            } else {
                                a77Var4 = a77Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            uv3.J0(this, a77Var4, this.fb, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, W7());
                            return;
                        }
                        if (!a77.K4(a77Var4.k) && (a77Var5 = a77Var4.C) != null) {
                            if (a77.B0(a77Var5.k) == this.l6) {
                                c = 0;
                            }
                            a77 a77Var7 = (a77) sparseArrayArr[c].get(a77Var4.C.e1());
                            if (a77Var7 == null) {
                                a77Var4 = a77Var4.C;
                            } else {
                                a77Var4 = a77Var7;
                            }
                        } else {
                            fc2Var3 = fc2Var;
                        }
                        a77Var4.c0 = intValue / ((float) a77Var4.L0());
                        va(fc2Var3, a77Var4);
                        return;
                    }
                }
                if (a77Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!a77Var.I3() && (a77Var3 = a77Var.C) != null) {
                        if (a77.B0(a77Var3.k) == this.l6) {
                            c2 = 0;
                        }
                        a77Var2 = (a77) sparseArrayArr[c2].get(a77Var.C.e1());
                    } else {
                        a77Var2 = a77Var;
                    }
                    if (a77Var2 != null) {
                        float f = intValue2;
                        float L0 = f / ((float) a77Var2.L0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(a77Var2)) {
                            a77Var2.b0 = L0;
                            mediaController.k0(a77Var2, L0);
                            if (mediaController.G()) {
                                mediaController.V(a77Var2);
                            }
                        } else {
                            a77Var2.c0 = f / ((float) a77Var2.L0());
                            mediaController.V(a77Var2);
                        }
                        if (z && fc2Var != null) {
                            fc2Var.i3(-1);
                        }
                        if (!a77.Q4(a77Var2.k)) {
                            showDialog(new i20(getParentActivity(), this.Da));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c D = c.D(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    qaa qaaVar = new qaa(this, fc2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        eq1 Y9 = Y9(fc2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (Y9 != null) {
                            Y9.b = new qm1(zArr, (byte) 0);
                            Y9.d();
                        }
                        D.m0(new rm1(this, zArr, Y9, userArr, qaaVar, (byte) 0), substring);
                    } else {
                        qaaVar.run();
                    }
                    if (fc2Var != null) {
                        fc2Var.i3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    eq1 Y92 = Y9(fc2Var, characterStyle);
                    TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
                    tL_payments_getBankCardData.number = substring2;
                    Y92.b = new wl1(this, getConnectionsManager().sendRequest(tL_payments_getBankCardData, new in0(this, Y92, fc2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().s3, 1, true), (byte) 5);
                    Y92.d();
                    fc2Var.i3(-1);
                } else {
                    na(characterStyle, url, z, fc2Var, a77Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    m6(fc2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    k6(fc2Var, a77Var, characterStyle, url2);
                    if (fc2Var != null) {
                        fc2Var.i3(-1);
                    }
                } else {
                    X9(a77Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        n01.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof gcc;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || hl.E3(url2)) {
                        if (a77Var != null) {
                            i2 = a77Var.e1();
                        } else {
                            i2 = 0;
                        }
                        if (sa(url2, fc2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (a77Var != null) {
                            TLRPC.MessageMedia messageMedia = a77Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = a77Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || n01.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    gb4.g.G(url2);
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(a77Var) == null) {
                                        createArticleViewer(false).L(a77Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (a77Var != null) {
                            i = a77Var.e1();
                        } else {
                            i = 0;
                        }
                        if (!sa(url2, fc2Var, characterStyle, i, 1)) {
                            z3 = z5;
                        } else {
                            return;
                        }
                    }
                    if (n01.A(url2)) {
                        z2 = false;
                    } else {
                        z2 = z3;
                    }
                    Na(2, url2, characterStyle, fc2Var, z2);
                }
            }
        }
    }

    public final float l7() {
        j5c j5cVar = this.g2;
        if (j5cVar != null) {
            return j5cVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void l8(m8 m8Var) {
        if (Build.VERSION.SDK_INT >= 30 && m8Var != null && m8Var.isShowing()) {
            View contentView = m8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final vc7 vc7Var = new vc7(this, rootView, zArr, m8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(vc7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new rk1(vc7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void l9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof TLRPC.TL_attachMenuBotsBot) {
            TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject;
            ef7.s1(this.currentAccount).j4(tL_attachMenuBotsBot.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
            if (i() != null) {
                tLObject2 = i();
            } else {
                tLObject2 = this.e;
            }
            if (!qu6.v(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    irb.y(null, 2131753089, e31.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    irb.y(null, 2131753092, e31.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    irb.y(null, 2131753088, e31.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !gd2.V(chat)) {
                        irb.y(null, 2131753090, e31.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && gd2.V(chat2)) {
                        irb.y(null, 2131753091, e31.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                ka(user.id, this.D8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                xx xxVar = new xx(getParentActivity());
                xxVar.setColor(xrb.w0(null, xrb.ia, false));
                vsb.h(xrb.L5, null, xxVar);
                xxVar.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                id idVar = alertDialog$Builder.a;
                idVar.W = xxVar;
                idVar.U = hl.T2(xd6.a0("BotRequestAttachPermission", null, 2131752969, jfc.r(user)));
                alertDialog$Builder.j(xd6.M0(2131753138, null), new ot(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    ch2 ch2Var = new ch2(5, getResourceProvider(), getParentActivity());
                    ch2Var.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
                    ch2Var.setBackground(xrb.L0(false));
                    ch2Var.setMultiline(true);
                    ch2Var.e(hl.T2(xd6.a0(null, null, 2131747499, jfc.r(user))), "", true, false, false);
                    if (xd6.a0) {
                        M = hl.M(16.0f);
                    } else {
                        M = hl.M(8.0f);
                    }
                    if (xd6.a0) {
                        M2 = hl.M(8.0f);
                    } else {
                        M2 = hl.M(16.0f);
                    }
                    ch2Var.setPadding(M, 0, M2, 0);
                    ch2Var.setOnClickListener(new ub1(ch2Var, atomicBoolean, (byte) 7));
                    idVar.H = (byte) 6;
                    alertDialog$Builder.n(ch2Var);
                }
                alertDialog$Builder.o();
            } else {
                t1d.a(getParentActivity(), new ft(this, user, tL_attachMenuBot, (byte) 9), null);
            }
        }
    }

    public final void la() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            pr1 pr1Var = this.a0;
            if (pr1Var == null || TextUtils.isEmpty(pr1Var.getSlowModeTimer())) {
                pr1 pr1Var2 = this.a0;
                if (pr1Var2 != null && pr1Var2.N7.f) {
                    z = true;
                } else {
                    z = false;
                }
                R5();
                g41 g41Var = this.Y1;
                if (!z && this.g4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                g41Var.O3 = z2;
                g41Var.d2.getClass();
                ChatAttachAlertPhotoLayout.i0();
                TLRPC.Chat chat = this.e;
                if ((chat == null || this.y5 == null) && !z && this.g4 != 9) {
                    if (chat != null && !gd2.N(chat) && this.e.slowmode_enabled) {
                        this.Y1.u1(10, true);
                    } else {
                        this.Y1.u1(-1, true);
                    }
                } else {
                    this.Y1.u1(1, true);
                }
                g41 g41Var2 = this.Y1;
                g41Var2.P2 = true;
                g41Var2.u3.setVisibility(0);
                g41Var2.N2 = (byte) 0;
                g41Var2.z1 = false;
                g41Var2.A1 = false;
                g41Var2.c2 = true;
                g41Var2.D1 = null;
                r7 r7Var = g41Var2.h3;
                if (r7Var != null) {
                    g41Var2.g3.setTranslationY(0.0f);
                    r7Var.setVisibility(8);
                }
                this.Y1.a1();
                this.Y1.V0().setText(this.a0.getFieldText());
                g41 g41Var3 = this.Y1;
                g41Var3.s1 = this.Da;
                showDialog(g41Var3);
            }
        }
    }

    public final void lb(defpackage.a77 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.lb(a77):void");
    }

    public final void lc(boolean z) {
        boolean z2;
        yz1 yz1Var = this.y1;
        if (yz1Var != null) {
            if (z && !gd2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            yz1Var.e(2, z2, true);
            if (!z) {
                this.U7 = 0;
            }
        }
    }

    public final void ld(boolean z) {
        pr1 pr1Var = this.a0;
        if (pr1Var != null) {
            pr1Var.G2(z);
        }
    }

    @Override
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        E6(((jba) arrayList.get(0)).d, ((jba) arrayList.get(0)).i);
        kba.W(getAccountInstance(), arrayList, this.l6, this.F5, this.m4, null, this.D5, true, false, this.H5, null, z, i, 0, ((jba) arrayList.get(0)).t, null, W6(), 0L, false, j, i7(), this.y5, null, false);
        D4();
        if (i != 0) {
            int i2 = this.h4;
            if (i2 == -1) {
                this.h4 = 0;
                i2 = 0;
            }
            this.h4 = arrayList.size() + i2;
            ld(true);
        }
    }

    public final void m5(a77 a77Var) {
        if (a77Var.D == 4 && !this.I8) {
            boolean z = qia.a;
            if (!ef7.e1().contains("mapPreviewType")) {
                this.I8 = true;
                jj.p0(getParentActivity(), this.currentAccount, new jm1(this, (byte) 8), true, this.Da);
            }
        }
    }

    public final void m6(fc2 fc2Var, CharacterStyle characterStyle, String str) {
        eq1 Y9 = Y9(fc2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().l0.get(ka8.h(str, false));
        hu0 hu0Var = new hu0(this, fc2Var, str, tL_contact, characterStyle, (byte) 3);
        if (tL_contact != null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                hu0Var.a(X1);
                return;
            } else {
                getMessagesStorage().a.c(new tu0(this, tL_contact, hu0Var, (byte) 27));
                return;
            }
        }
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = ka8.h(str, false);
        Y9.b = new wl1(this, getConnectionsManager().sendRequest(tL_contacts_resolvePhone, new fn0(this, Y9, hu0Var, (byte) 15)), (byte) 2);
        Y9.d();
    }

    public final int m7() {
        return (int) (l7() * hl.M(71.0f));
    }

    public final boolean m8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.m8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void m9(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                TLRPC.User user = tL_contacts_resolvedPeer.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    TLRPC.TL_messages_getAttachMenuBot tL_messages_getAttachMenuBot = new TLRPC.TL_messages_getAttachMenuBot();
                    tL_messages_getAttachMenuBot.bot = ef7.s1(this.currentAccount).o1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getAttachMenuBot, new ql(this, user, (byte) 14));
                }
            }
        }
    }

    public final void ma() {
        cx2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        R5();
        this.Y1.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        this.Y1.u1(1, false);
        g41 g41Var = this.Y1;
        g41Var.R3 = true;
        g41Var.R0(null);
        this.Y1.a1();
        g41 g41Var2 = this.Y1;
        g41Var2.s1 = this.Da;
        if (this.visibleDialog != null) {
            g41Var2.show();
        } else {
            showDialog(g41Var2);
        }
    }

    public final void mb(long j) {
        br1 br1Var;
        a77 messageObject;
        int g7;
        int abs;
        int i = -1;
        if (this.A0 != null && (br1Var = this.C0) != null && br1Var.y < 0) {
            int i2 = 0;
            if (this.W6[0] && br1Var.K0() == 0) {
                this.F7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                if (RecyclerView.S(childAt) >= 0 && (childAt instanceof fc2) && (messageObject = ((fc2) childAt).getMessageObject()) != null && messageObject.Y1() == j && (abs = Math.abs((g7 = g7(childAt)))) < i3) {
                    i = messageObject.e1();
                    i2 = g7;
                    i3 = abs;
                }
            }
            this.F7 = i;
            this.G7 = i2;
            return;
        }
        this.F7 = -1;
    }

    public final void mc(boolean z) {
        int i;
        if (this.Z3 != null) {
            fm0 fm0Var = this.yd;
            if (fm0Var.f != z) {
                fm0Var.a(z, true);
                if (!z && this.g4 == 7) {
                    e76 e76Var = (e76) this.a4.getLayoutManager();
                    Object E = this.b4.E((e76Var.M0() + e76Var.K0()) / 2);
                    Object E2 = this.b4.E(e76Var.K0());
                    Object E3 = this.b4.E(e76Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.D0.G();
                        int K0 = this.C0.K0();
                        int M0 = this.C0.M0();
                        int i2 = ((a77) E).k.id;
                        int i3 = ((a77) E2).k.id;
                        int i4 = ((a77) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((a77) G.get(i6)).k.id == i3) {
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
                            if (((a77) G.get(i6)).k.id == i4) {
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
                            if (((a77) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.C0.g1(this.D0.K + i5, (this.A0.getHeight() - U6((a77) G.get(i5), true)) / 2);
                        }
                    }
                }
                in inVar = this.k3;
                if (inVar != null) {
                    if (fm0Var.f) {
                        i = 2131745538;
                    } else {
                        i = 2131745537;
                    }
                    inVar.c(xd6.M0(i, null), !xd6.a0, true);
                }
                ni5 ni5Var = this.M1;
                if (ni5Var != null && ni5Var.W) {
                    ni5Var.f(true);
                }
                at1 at1Var = this.Q1;
                if (at1Var != null && at1Var.W) {
                    at1Var.f(true);
                }
                pr1 pr1Var = this.a0;
                if (pr1Var != null) {
                    pr1Var.M0();
                }
                nd();
            }
        }
    }

    public final void md(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        yz1 yz1Var = this.y1;
        boolean z3 = false;
        if (yz1Var != null) {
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
            yz1Var.b(6).c = z;
            wz6 wz6Var = yz1Var.e[6];
            if (wz6Var != null) {
                ((fv1) wz6Var.b).b(z, true);
            }
            yz1 yz1Var2 = this.y1;
            if (this.pb) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            yz1Var2.b(5).c = z2;
            wz6 wz6Var2 = yz1Var2.e[5];
            if (wz6Var2 != null) {
                ((fv1) wz6Var2.b).b(z2, true);
            }
        }
        this.L3 = i3;
        this.M3 = i2;
        nd();
        in inVar = this.k3;
        if (inVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            inVar.setClickable(z3);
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
    public final boolean n() {
        return this.Q9;
    }

    public final void n5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.n5(boolean):void");
    }

    public final void n6(defpackage.jf0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.n6(jf0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
    }

    public final r7 n7() {
        r7 r7Var = this.m0;
        if (r7Var != null && r7Var.getVisibility() == 0 && this.m0.getWidth() != 0 && this.actionBar != null && (this.m0.getParent() instanceof View)) {
            return this.m0;
        }
        return null;
    }

    public final void n8(boolean z, TLRPC.TL_error tL_error, TLObject tLObject, long j, boolean z2, boolean z3, boolean z4, TLObject tLObject2) {
        int i;
        boolean z5;
        this.tb = false;
        if (!z && (tL_error != null || !(tLObject instanceof TLRPC.Updates))) {
            if (z3) {
                this.ub = false;
            }
            if (tL_error != null) {
                jj.c0(this.currentAccount, tL_error, this, tLObject2, new Object[0]);
            }
        } else {
            if (tLObject instanceof TLRPC.Updates) {
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                getMessagesController().j4(updates.users, false);
                getMessagesController().c4(updates.chats, false);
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
                getMessagesStorage().n1(null, arrayList, true, true);
                this.e = M0;
            }
            if (z3) {
                getMessagesController().V(3, -j, false);
            }
            getNotificationCenter().k(lq7.Q, Long.valueOf(j));
            getMessagesController().h5(null);
            getNotificationCenter().k(lq7.r, new Object[0]);
            lq7 notificationCenter = getNotificationCenter();
            int i2 = ef7.s5;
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
                Xb(i);
            }
        }
        if (this.E0 != null) {
            Vb(false, true);
            Oc(false);
        }
    }

    public final void n9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.a77 r11, defpackage.fc2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.n9(java.lang.String, android.text.style.CharacterStyle, a77, fc2, int, int):void");
    }

    public final void na(final CharacterStyle characterStyle, final String str, boolean z, final fc2 fc2Var, final a77 a77Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (fc2Var != null) {
                    fc2Var.i3(-1);
                }
                String substring = str.substring(1);
                eq1 Y9 = Y9(fc2Var, characterStyle);
                TLObject c2 = getMessagesController().c2(substring);
                rm1 rm1Var = new rm1(this, Y9, fc2Var, substring, characterStyle);
                TL_account.checkUsername checkusername = new TL_account.checkUsername();
                checkusername.username = substring;
                Y9.b = new wl1(this, getConnectionsManager().sendRequest(checkusername, new in0(this, c2, rm1Var, substring, Y9, (byte) 4)), (byte) 6);
                Y9.d();
                return;
            } else if (characterStyle == null) {
                nx0 nx0Var = new nx0(1, (trb) this.Da, (Context) getParentActivity(), false);
                nx0Var.J();
                if (str.startsWith("video?")) {
                    i = Utilities.z(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    nx0Var.P = hl.h0(i2, false, false);
                    nx0Var.Q = false;
                } else {
                    nx0Var.P = n01.d(str, true);
                    nx0Var.Q = false;
                    nx0Var.R = true;
                }
                CharSequence[] charSequenceArr = (Y7() || !(a77Var == null || (message = a77Var.k) == null || !message.noforwards)) ? new CharSequence[]{xd6.M0(2131747536, null)} : new CharSequence[]{xd6.M0(2131747536, null), xd6.M0(2131751724, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        cv1.this.n9(str, characterStyle, a77Var, fc2Var, i2, i3);
                    }
                };
                nx0Var.M = charSequenceArr;
                nx0Var.L = onClickListener;
                nx0Var.I0 = new o1(fc2Var, (byte) 12);
                showDialog(nx0Var);
                return;
            } else {
                if (fc2Var != null) {
                    fc2Var.i3(-1);
                }
                k6(fc2Var, a77Var, characterStyle, str);
                return;
            }
        }
        X9(a77Var, false, false);
        String c = n01.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!gd2.O(lowerCase, this.e) && !jfc.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().H3(lowerCase, this, 0, Y9(fc2Var, characterStyle));
                    return;
                } else {
                    Na(0, str, characterStyle, fc2Var, false);
                    return;
                }
            }
            sq1 sq1Var = this.p1;
            if (sq1Var != null) {
                sq1Var.e(false, false);
            } else {
                Pb();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Na(0, str, characterStyle, fc2Var, false);
        } else {
            int i3 = this.g4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new wg5(str, this.resourceProvider));
                    return;
                } else {
                    ra(str, false);
                    return;
                }
            }
            this.p9.N(str);
            if (this.g4 != 7) {
                finishFragment();
            }
        }
    }

    public final void nb() {
        int i;
        int i2;
        yq1 yq1Var = this.A0;
        if (yq1Var != null && this.C0 != null) {
            for (int childCount = yq1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                i2 = RecyclerView.S(childAt);
                if (i2 >= 0) {
                    if (childAt instanceof fc2) {
                        if (((fc2) childAt).getCurrentMessagesGroup() == null) {
                            i = g7(childAt);
                            break;
                        }
                    } else if (childAt instanceof fl1) {
                        i = g7(childAt);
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

    public final void nc(TLRPC.TL_game tL_game, a77 a77Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
            String M0 = xd6.M0(2131689472, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            if (X1 != null) {
                str3 = wv2.m(0, X1.first_name, X1.last_name);
            }
            idVar.U = xd6.a0(null, null, 2131752991, str3);
            alertDialog$Builder.j(xd6.M0(2131747550, null), new qo1(this, tL_game, a77Var, str, j));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            showDialog(idVar);
            return;
        }
        String p = jfc.p(X1);
        if (!hl.P1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (X1 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new x3d(str, str2, tL_game.title, tL_game.short_name, a77Var));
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
        x3d.Z(str, a77Var, parentActivity, str6, str3);
    }

    public final void nd() {
        in inVar = this.j3;
        if (inVar != null) {
            boolean z = !xd6.a0;
            int i = this.L3;
            if (i < 0) {
                inVar.c("", z, true);
            } else if (i == 0) {
                inVar.c(xd6.M0(2131747890, null), z, true);
            } else if (this.G3) {
                inVar.c(xd6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.g4 != 7 && !this.yd.f) {
                inVar.c(xd6.a0(null, null, 2131747548, Integer.valueOf(this.M3 + 1), Integer.valueOf(this.L3)), z, true);
            } else {
                inVar.c(xd6.G(i, "SearchMessagesResultCount", xd6.E(i, ' ')), z, true);
            }
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.g4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof cv1) && ((cv1) eVar).W7()) {
                return false;
            }
        }
        if (this.Z6 && !this.wb) {
            return true;
        }
        return false;
    }

    public final void o5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.o5():void");
    }

    public final void o6(int r35, java.lang.Object... r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.o6(int, java.lang.Object[]):void");
    }

    public final a77 o7() {
        View view = this.x9;
        if (view instanceof fc2) {
            return ((fc2) view).getMessageObject();
        }
        if (view instanceof fl1) {
            return ((fl1) view).getMessageObject();
        }
        return null;
    }

    public final void o8(int i, int i2, int i3, int i4) {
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
                    ef7 messagesController = getMessagesController();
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
                    ef7 messagesController2 = getMessagesController();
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
                    ef7 messagesController3 = getMessagesController();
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
                ef7 messagesController4 = getMessagesController();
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
                ef7 messagesController5 = getMessagesController();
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

    public final void o9(long j, boolean z) {
        if (!this.V4.isEmpty()) {
            SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
            edit.putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
            this.V4.clear();
            this.X4.clear();
            this.Z4 = 0;
            this.d5 = 0;
            this.e5 = 0;
            fd(0, true);
        }
        if (gd2.p0(this.e) && gd2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                uh7 messagesStorage = getMessagesStorage();
                messagesStorage.a.c(new ig7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().g0(j, 0, getMessagesController().j1(-this.e.id));
                getMessagesController().h4.s(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.l6, z);
            uh7 messagesStorage2 = getMessagesStorage();
            long j2 = this.l6;
            messagesStorage2.getClass();
            messagesStorage2.J(new wg7(messagesStorage2, j2, (byte) 0));
            p2c p2cVar = getMessagesController().h4;
            p2cVar.getClass();
            hl.d3(new np2((Object) p2cVar, -this.l6, true, (byte) 4));
        }
        this.e6.put(j, 0);
        j5c j5cVar = this.g2;
        if (j5cVar != null) {
            j5cVar.setAllTopicsHidden(false);
        }
        if (j == this.s4) {
            J5(false, null);
            this.D0.J(false);
        }
    }

    public final void oa(long j, final a77 a77Var, int i, final long j2, final int i2, final int i3, final a77 a77Var2) {
        int i4 = i;
        final TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = ef7.l1(M0);
        tL_messages_getDiscussionMessage.msg_id = i4;
        if (g11.a) {
            ed4.b("getDiscussionMessage chat = " + M0.id + " msg_id = " + i4);
        }
        this.hd = 0;
        this.id = false;
        this.kd = null;
        this.ld = null;
        yq1 yq1Var = this.A0;
        if (yq1Var != null) {
            yq1Var.k1();
        }
        if (this.gd != -1) {
            getConnectionsManager().cancelRequest(this.gd, false);
        }
        if (this.fd != -1) {
            getConnectionsManager().cancelRequest(this.fd, false);
        }
        if (a77Var2 != null) {
            i4 = a77Var2.e1();
        }
        this.hd = i4;
        this.id = false;
        this.jd = System.currentTimeMillis();
        yq1 yq1Var2 = this.A0;
        if (yq1Var2 != null) {
            yq1Var2.k1();
        }
        final int i5 = this.dd + 1;
        this.dd = i5;
        this.fd = getConnectionsManager().sendRequest(tL_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final cv1 cv1Var = cv1.this;
                final int i6 = i5;
                final int i7 = i2;
                final long j3 = j2;
                final int i8 = i3;
                final a77 a77Var3 = a77Var2;
                final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage2 = tL_messages_getDiscussionMessage;
                final TLRPC.Chat chat = M0;
                final a77 a77Var4 = a77Var;
                hl.d3(new lj1(cv1Var, new Runnable(i6, i7, j3, tLObject, i8, a77Var3, tL_messages_getDiscussionMessage2, chat, a77Var4) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final a77 f;
                    public final TLRPC.TL_messages_getDiscussionMessage h;
                    public final TLRPC.Chat n;
                    public final a77 r;

                    {
                        this.d = tLObject;
                        this.e = i8;
                        this.f = a77Var3;
                        this.h = tL_messages_getDiscussionMessage2;
                        this.n = chat;
                        this.r = a77Var4;
                    }

                    @Override
                    public final void run() {
                        int i9;
                        final cv1 cv1Var2 = cv1.this;
                        if (this.b != cv1Var2.dd) {
                            return;
                        }
                        cv1Var2.fd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            cv1Var2.kd = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            cv1Var2.getMessagesController().j4(cv1Var2.kd.users, false);
                            cv1Var2.getMessagesController().c4(cv1Var2.kd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = cv1Var2.kd;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i10 = 0; i10 < cv1Var2.kd.messages.size(); i10++) {
                                TLRPC.Message message = cv1Var2.kd.messages.get(i10);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i11 = this.c;
                        final int i12 = this.e;
                        final a77 a77Var5 = this.f;
                        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage3 = this.h;
                        final TLRPC.Chat chat2 = this.n;
                        final a77 a77Var6 = this.r;
                        if (size > 0) {
                            TLRPC.Message message2 = (TLRPC.Message) arrayList.get(0);
                            TLRPC.TL_messages_getReplies tL_messages_getReplies = new TLRPC.TL_messages_getReplies();
                            tL_messages_getReplies.peer = cv1Var2.getMessagesController().m1(message2.peer_id);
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
                            final int i13 = cv1Var2.ed + 1;
                            cv1Var2.ed = i13;
                            cv1Var2.gd = cv1Var2.getConnectionsManager().sendRequest(tL_messages_getReplies, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    hl.d3(new uo1(cv1.this, i13, tLObject3, tL_error2, i11, a77Var5, tL_messages_getDiscussionMessage3, chat2, i12, a77Var6, (byte) 0));
                                }
                            });
                            return;
                        }
                        cv1Var2.Oa(cv1Var2.kd, cv1Var2.ld, i11, a77Var5, tL_messages_getDiscussionMessage3, chat2, i12, a77Var6);
                    }
                }, (byte) 13));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.fd, this.classGuid);
    }

    public final boolean ob() {
        pr1 pr1Var = this.a0;
        if (pr1Var != null && pr1Var.X0() && !this.a0.d1 && !MediaController.z().J()) {
            this.o5 = true;
            pr1 pr1Var2 = this.a0;
            this.p5 = pr1Var2.P;
            this.q5 = pr1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void oc(boolean z) {
        my myVar = this.vc;
        if (z) {
            if (myVar == null) {
                my myVar2 = new my(this, (byte) 2);
                this.vc = myVar2;
                hl.e3(myVar2, 100L);
                return;
            }
            return;
        }
        if (myVar != null) {
            hl.r(myVar);
        }
        this.vc = null;
        this.uc = false;
        ed(true);
    }

    public final void od() {
        c6();
        String str = this.J3;
        if (str != null) {
            this.s2.e.setText(xd6.a0(null, null, 2131749100, str));
            this.a4.setEmptyView(this.s2);
            return;
        }
        this.a4.setEmptyView(null);
        this.s2.setVisibility(8);
    }

    @Override
    public final void onActivityResultFragment(int r12, int r13, final android.content.Intent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.onActivityResultFragment(int, int, android.content.Intent):void");
    }

    @Override
    public final boolean onBackPressed(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.onBackPressed(boolean):boolean");
    }

    @Override
    public final void onBecomeFullyHidden() {
        ArrayList arrayList;
        I7();
        if (!getMessagesController().M3() && getMessagesController().H3 <= 0 && getMessagesController().b4 < 2 && !getUserConfig().p() && (arrayList = this.M6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                a77 a77Var = (a77) arrayList.get(i);
                if (a77Var != null && !a77Var.O3() && ((a77.Q4(a77Var.k) || a77Var.g4()) && !a77Var.E4() && (a77Var.k.media_unread || gd2.V(this.e)))) {
                    s6c.z(a77Var, false);
                }
            }
        }
        this.U3 = false;
        J7();
        ArrayList arrayList2 = s6c.R;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        m01 m01Var = this.tc;
        if (m01Var != null) {
            m01Var.a(false);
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
            pr1 pr1Var = this.a0;
            if (pr1Var != null) {
                pr1Var.p1();
                pr1 pr1Var2 = this.a0;
                pr1Var2.U0 = false;
                py1 py1Var = pr1Var2.V0;
                if (py1Var != null) {
                    py1Var.s(false);
                }
            }
            this.Tb = false;
        }
        if (this.K1 != null) {
            hl.e3(new in1(this, (byte) 29), 600L);
        }
        if (this.H4 && !this.I4) {
            this.I4 = true;
            w21 I = e31.b0(this).I(2131623993, xd6.M0(2131743244, null), xd6.M0(2131743246, null));
            I.j = 5000;
            I.w = new bp1(this, (byte) 0);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        ge2 ge2Var = this.xa;
        if (ge2Var != null && ge2Var.d()) {
            this.xa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        a77 a77Var;
        long j;
        long j2;
        long j3;
        sq1 sq1Var = this.p1;
        if (sq1Var != null) {
            ViewTreeObserver viewTreeObserver = sq1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new ip1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        L5(true);
        if (!hl.P1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.C0() || !PhotoViewer.r0().V0()) && (a77Var = MediaController.z().v0) != null && a77.K4(a77Var.k)) {
                    PhotoViewer.r0().T1(null, this, this.Da);
                    getFileLoader().d0(a77Var.F0(), false);
                    MediaController.z().m(true, true, false, true);
                    PhotoViewer r0 = PhotoViewer.r0();
                    if (a77Var.D != 0) {
                        j = this.l6;
                        j2 = this.d7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (r0.m1(a77Var, null, null, null, null, null, null, 0, this.fb, null, j, j2, j3, false, null, null)) {
                        PhotoViewer.r0().k4 = this;
                    }
                    F7(false);
                    MediaController.z().w0 = null;
                }
            } else if (PhotoViewer.C0() && PhotoViewer.r0().m2) {
                PhotoViewer r02 = PhotoViewer.r0();
                if (r02.G2.c0()) {
                    if (r02.Z2) {
                        r02.G2.r0(false);
                    }
                    MediaController z = MediaController.z();
                    jjc jjcVar = r02.G2;
                    a77 a77Var2 = r02.S4;
                    if (jjcVar != null && a77Var2 != null) {
                        int i = a77Var2.K1;
                        zc4.H(i).d0(a77Var2.F0(), true);
                        z.G0 = false;
                        z.n();
                        z.F0 = jjcVar;
                        z.v0 = a77Var2;
                        int i2 = z.n0 + 1;
                        z.n0 = i2;
                        jjcVar.K = new zp6(z, i2, a77Var2, (byte) 1);
                        z.Q0 = false;
                        TextureView textureView = z.H0;
                        if (textureView != null) {
                            jjcVar.z0(textureView);
                        }
                        z.e(a77Var2);
                        z.p0();
                        z.h0 = false;
                        a77 a77Var3 = z.v0;
                        z.v0 = a77Var2;
                        if (!qia.k(true)) {
                            z.A0(z.s);
                        }
                        z.z0(z.v0);
                        lq7.f(i).k(lq7.h2, a77Var2, a77Var3);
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
        xr1 xr1Var = this.va;
        float f = 0.0f;
        if (z && this.qa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof cv1) {
                this.R4 = true;
                cv1 cv1Var = (cv1) eVar;
                cv1Var.sa = this;
                this.fragmentView.setAlpha(0.0f);
                this.m1.setSkipBackgroundDrawing(true);
                this.p1.setTranslationY(hl.M(8.0f));
                this.p1.getAvatarImageView().setAlpha(0.0f);
                this.p1.getAvatarImageView().setTranslationY(-hl.M(8.0f));
                this.ra = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                pr1 pr1Var = this.a0;
                if (pr1Var != null) {
                    pr1Var.measure(View.MeasureSpec.makeMeasureSpec(hl.q.x, 1073741824), -2146483649);
                }
                sr1 sr1Var = this.T;
                if (sr1Var != null) {
                    sr1Var.measure(View.MeasureSpec.makeMeasureSpec(hl.q.x, 1073741824), -2146483649);
                }
                pr1 pr1Var2 = this.a0;
                if (pr1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = pr1Var2.getMeasuredHeight();
                }
                sr1 sr1Var2 = this.T;
                if (sr1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = sr1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                pr1 pr1Var3 = cv1Var.a0;
                if (pr1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = pr1Var3.getMeasuredHeight();
                }
                sr1 sr1Var3 = this.T;
                if (sr1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = sr1Var3.getMeasuredHeight();
                }
                this.na = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new lk(this, cv1Var, (byte) 6));
                Qc();
                AnimatorSet animatorSet = new AnimatorSet();
                this.ua = animatorSet;
                animatorSet.addListener(new gq1(this, cv1Var, runnable));
                this.ua.setDuration(300L);
                this.ua.setInterpolator(v43.f);
                this.ua.playTogether(ofFloat2);
                hl.e3(xr1Var, 200L);
                return this.ua;
            }
        }
        if (this.Ia && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof r3c) {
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
                ofFloat.addUpdateListener(new ce0(this, (byte) 2));
                this.Ja = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                qt1 qt1Var = this.m1;
                if (qt1Var != null) {
                    qt1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.ua = animatorSet2;
                animatorSet2.addListener(new hq1(this, z, runnable));
                this.ua.setDuration(150L);
                this.ua.playTogether(ofFloat);
                if (z) {
                    hl.e3(xr1Var, 200L);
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
        id idVar = this.P;
        if (idVar != null && dialog == idVar) {
            getMessagesController().V(0, this.l6, false);
            zm5 zm5Var = this.parentLayout;
            if (zm5Var != null && !zm5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
                removeSelfFromStack();
                ((e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1)).finishFragment();
                return;
            }
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        boolean z;
        qma qmaVar;
        uz uzVar = this.rb;
        if (uzVar != null) {
            uzVar.w = null;
            mpa mpaVar = (mpa) uzVar.d;
            if (mpaVar.d(uzVar)) {
                mpaVar.a(false);
            }
        }
        long j = this.l6;
        int[] iArr = s6c.O;
        ArrayList arrayList = new ArrayList(s6c.T.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a77 a77Var = (a77) obj;
            if (a77.B0(a77Var.k) == j) {
                s6c.B(a77Var);
            }
        }
        getMessagesController().C4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        vz1 vz1Var = this.c4;
        if (vz1Var != null) {
            hl.r(vz1Var.f);
            vz1Var.I = false;
            pb4 pb4Var = vz1Var.h;
            pb4Var.e &= pb4Var.d;
            pb4Var.b();
            fb4 fb4Var = vz1Var.G;
            if (fb4Var != null) {
                fb4Var.a.b(false);
                fb4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = (HashMap) gb4.a.a;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        pr1 pr1Var = this.a0;
        if (pr1Var != null) {
            pr1Var.g1();
        }
        sq1 sq1Var = this.p1;
        if (sq1Var != null && (qmaVar = sq1Var.d0) != null) {
            qmaVar.b(sq1Var.H);
        }
        hr1 hr1Var = this.X1;
        if (hr1Var != null && hr1Var.getAdapter() != null) {
            this.X1.getAdapter().P();
        }
        g41 g41Var = this.Y1;
        if (g41Var != null) {
            g41Var.H();
        }
        r rVar = this.q3;
        if (rVar != null) {
            rVar.j();
        }
        cx2 e = cx2.e();
        if (e.l == this.J9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.ea);
        lq7.e().j(this.fa);
        getNotificationCenter().j(this.ga);
        getNotificationCenter().j(this.ha);
        J7();
        in1 in1Var = this.d6;
        if (in1Var != null) {
            hl.r(in1Var);
            this.d6 = null;
        }
        lq7 notificationCenter = getNotificationCenter();
        fs1 fs1Var = this.Ma;
        notificationCenter.getClass();
        boolean z2 = g11.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(fs1Var)) {
                notificationCenter.o();
            }
            ef7 messagesController = getMessagesController();
            long j2 = this.l6;
            if (this.g4 == 1) {
                z = true;
            } else {
                z = false;
            }
            messagesController.Y4(j2, z, false);
            if (this.w4) {
                this.w4 = false;
                getMessagesController().l4(this.l6);
            }
            nca ncaVar = this.Eb;
            if (ncaVar != null) {
                ncaVar.a();
                this.Eb = null;
            }
            getNotificationCenter().n(this, lq7.s);
            if (this.g4 == 0 && hl.P1()) {
                getNotificationCenter().k(lq7.h0, Long.valueOf(this.l6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController z3 = MediaController.z();
                if (z3.T1 == null) {
                    z3.T1 = new sv(z3, (byte) 9);
                }
                a.d.postDelayed(z3.T1, 5000L);
            }
            o34 o34Var = this.T3;
            if (o34Var != null) {
                o34Var.g();
            }
            if (this.f != null) {
                getMessagesController().h1.remove(Long.valueOf(this.f.id));
            }
            hl.z2(getParentActivity(), this.classGuid);
            g41 g41Var2 = this.Y1;
            if (g41Var2 != null) {
                g41Var2.f1();
                this.Y1 = null;
            }
            hl.L3(getParentActivity());
            if (gd2.T(this.e)) {
                getMessagesController().j5(this.e, this.classGuid, true, null);
                TLRPC.ChatFull chatFull = this.s8;
                if (chatFull != null && chatFull.linked_chat_id != 0) {
                    getMessagesController().j5(getMessagesController().M0(Long.valueOf(this.s8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            rt1 rt1Var = this.w9;
            if (rt1Var != null) {
                rt1Var.e(false);
            }
            ar1 ar1Var = this.B0;
            if (ar1Var != null) {
                ar1Var.N();
            }
            yr1 yr1Var = this.Va;
            if (yr1Var != null) {
                yr1Var.c();
            }
            this.Aa = null;
            zm5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!Ld ? 1 : 0);
                zm5 parentLayout2 = getParentLayout();
                if (parentLayout2 != null && parentLayout2.getPulledDialogs() != null) {
                    int i3 = 0;
                    while (i3 < parentLayout2.getPulledDialogs().size()) {
                        if (((ed0) parentLayout2.getPulledDialogs().get(i3)).b > indexOf) {
                            parentLayout2.getPulledDialogs().remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                }
            }
            Ld = false;
            m01 m01Var = this.tc;
            if (m01Var != null) {
                m01Var.a(false);
                this.tc = null;
            }
            pc2 pc2Var = this.Fa;
            cv1 cv1Var = pc2Var.a;
            ArrayList arrayList2 = pc2Var.f;
            ArrayList arrayList3 = pc2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                cv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                cv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            zv8 zv8Var = this.v8;
            if (zv8Var != null) {
                zv8Var.b(true);
                this.v8 = null;
            }
            gza gzaVar = this.pd;
            if (gzaVar != null) {
                gzaVar.setMessageCell(null);
                hl.C2(this.pd);
                this.pd = null;
                return;
            }
            return;
        }
        oj4.i("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.dc = true;
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null && a77.K4(a77Var.k)) {
            MediaController.z().l(true, true);
        } else {
            MediaController.z().s0(this.N8, null, null, false);
        }
        gza gzaVar = this.pd;
        if (gzaVar != null) {
            gzaVar.setMessageCell(null);
            hl.C2(this.pd);
            this.pd = null;
        }
        super.onRemoveFromParent();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        g41 g41Var;
        g41 g41Var2;
        boolean z;
        boolean z2;
        boolean z3;
        s12 s12Var;
        pr1 pr1Var = this.a0;
        boolean z4 = false;
        if (pr1Var != null && i == 2 && pr1Var.Y3 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                kba.B(pr1Var.R).n0(pr1Var.X3, pr1Var.Y3);
            }
            pr1Var.Y3 = null;
            pr1Var.X3 = null;
        }
        hr1 hr1Var = this.X1;
        if (hr1Var != null && hr1Var.getAdapter() != null) {
            x37 adapter = this.X1.getAdapter();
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
            g41 g41Var3 = this.Y1;
            if (g41Var3 != null) {
                g41Var3.d2.a0();
            }
            ye2 ye2Var = this.Aa;
            if (ye2Var != null && (s12Var = ye2Var.R1) != null) {
                s12Var.d2.a0();
            }
        } else if ((i == 5 || i == 30) && (g41Var = this.Y1) != null) {
            if (i == 5 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                g41Var.m1();
            }
        } else if ((i == 17 || i == 18) && (g41Var2 = this.Y1) != null) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = g41Var2.d2;
            if (iArr.length > 0 && iArr[0] == 0) {
                z4 = true;
            }
            chatAttachAlertPhotoLayout.V(z4);
            this.Y1.d2.a0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                String M0 = xd6.M0(2131689472, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131747031, null);
                alertDialog$Builder.g(xd6.M0(2131747019, null), new wo1(this, (byte) 2));
                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                alertDialog$Builder.o();
            }
        } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Ra(0);
        } else if (i == 20 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Ra(2);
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
                    yoc.l(this.e, null, this.r8, null, getParentActivity(), this, getAccountInstance());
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
                yoc.m(user2, z2, z3, getParentActivity(), getMessagesController().Y1(this.f.id), getAccountInstance());
                return;
            }
            yoc.h(getParentActivity(), null, i);
        }
    }

    @Override
    public final void onResume() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.onResume():void");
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
            j15 j15Var = this.J;
            if (j15Var != null) {
                Iterator it = j15Var.w.iterator();
                while (it.hasNext()) {
                    hl0 hl0Var = ((jl0) it.next()).h0;
                    if (hl0Var != null) {
                        hl0Var.h = true;
                    }
                }
            }
            j15 j15Var2 = this.K;
            if (j15Var2 != null) {
                Iterator it2 = j15Var2.w.iterator();
                while (it2.hasNext()) {
                    hl0 hl0Var2 = ((jl0) it2.next()).h0;
                    if (hl0Var2 != null) {
                        hl0Var2.h = true;
                    }
                }
            }
            Paint paint = this.Y8;
            if (paint != null) {
                paint.setColor(getThemedColor(xrb.s8));
            }
            RadialProgressView radialProgressView = this.s0;
            if (radialProgressView != null) {
                if (S7()) {
                    i2 = xrb.Ka;
                } else {
                    i2 = xrb.Zc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            tr1 tr1Var = this.d1;
            if (tr1Var != null) {
                tr1Var.setAccentColor(getThemedColor(xrb.Fi));
            }
            fx0 fx0Var = this.I0;
            if (fx0Var != null && fx0Var.getBackground() != null && ((themedColor4 = getThemedColor(xrb.Fi)) != this.L0 || this.Sb != xrb.I.o())) {
                this.L0 = themedColor4;
                this.Sb = xrb.I.o();
                Drawable background = this.I0.getBackground();
                xrb.F1(background, themedColor4, false);
                xrb.F1(background, prb.b(themedColor4), true);
            }
            wb();
        } catch (Exception e) {
            ed4.g(e, true);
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
                numberTextView.setTextColor(getThemedColor(xrb.We));
            }
            RadialProgressView radialProgressView3 = this.Z2;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(xrb.Ve));
            }
            v86 v86Var = this.i2;
            if (v86Var != null && this.S0) {
                v86Var.setEmojiColor(getThemedColor(xrb.Xe));
            }
            if (this.P0 != null && (themedColor3 = getThemedColor(xrb.y6)) != this.M0) {
                this.M0 = themedColor3;
                this.P0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.Q0 != null && (themedColor2 = getThemedColor(xrb.Fi)) != this.N0) {
                this.N0 = themedColor2;
                this.Q0.setTint(themedColor2);
            }
            if (this.R0 != null && (themedColor = getThemedColor(xrb.H6)) != this.O0) {
                this.O0 = themedColor;
                this.R0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            ik8 ik8Var = this.Cd;
            if (ik8Var != null && (i = this.T0) >= 0) {
                ik8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(xrb.p7);
                for (p7 p7Var : set2) {
                    if (p7Var != null) {
                        p7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int w0 = xrb.w0(null, xrb.p7, false);
                for (p7 p7Var2 : set) {
                    if (p7Var2 != null) {
                        p7Var2.a(w0, w0);
                    }
                }
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        pv1 pv1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = lq7.r;
        int i2 = lq7.J2;
        int i3 = lq7.G0;
        int i4 = lq7.s;
        if (z) {
            if (!this.g6) {
                this.g6 = true;
                bd();
            }
            iArr = this.ea == 0 ? new int[]{i, i4, i3, i2, lq7.C} : new int[]{i, i4, i3, i2};
            this.f6 = false;
            if (!z2) {
                this.h6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = jfc.D(this.f) ? new int[]{i, i4, i3, i2, lq7.V} : null;
            pr1 pr1Var = this.a0;
            if (pr1Var != null && (pv1Var = pr1Var.H2) != null) {
                hl.r(pv1Var);
                pr1Var.H2 = null;
            }
        }
        o5();
        this.ea = getNotificationCenter().p(iArr, this.ea, true);
    }

    @Override
    public final m82 p() {
        return this.p1;
    }

    public final boolean p5(View view) {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer != null) {
            uc(view, slowModeTimer, true);
            return true;
        }
        return false;
    }

    public final void p6(int r29, java.lang.Object... r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.p6(int, java.lang.Object[]):void");
    }

    public final int p7(int i) {
        SparseIntArray sparseIntArray = this.j5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Gd;
            Gd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void p8(oj ojVar, Runnable runnable) {
        if (!this.isFinished) {
            if (oj.n(e1b.u(this.currentAccount, ojVar.a).m()).b < ojVar.b) {
                pj pjVar = ojVar.a;
                if (pjVar == pj.a) {
                    new x2b(getParentActivity(), getResourceProvider(), ojVar.a(), 13, up4.i(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (pjVar == pj.b) {
                    new plb(getParentActivity(), getResourceProvider(), ojVar, null).show();
                    return;
                } else {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void p9(TLRPC.TL_inlineBotWebView tL_inlineBotWebView) {
        long j;
        TLRPC.User user = this.X1.getAdapter().x0;
        int i = this.currentAccount;
        TLRPC.User user2 = this.f;
        if (user2 != null) {
            j = user2.id;
        } else {
            j = this.e.id;
        }
        u3d b = u3d.b(i, j, user.id, tL_inlineBotWebView.text, tL_inlineBotWebView.url, 1, 0, i7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
            return;
        }
        String E1 = ef7.s1(this.currentAccount).E1(user.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            ef7.s1(this.currentAccount);
            ef7.f5(E1, this);
            return;
        }
        xw0 xw0Var = new xw0(getParentActivity(), getResourceProvider());
        xw0Var.B(false);
        xw0Var.C0 = true;
        xw0Var.m0 = getParentActivity();
        xw0Var.x(this, b);
        xw0Var.show();
    }

    public final void pa(boolean z) {
        CharSequence M0;
        if (!Y7() && !y7()) {
            int i = 0;
            boolean z2 = false;
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.o6;
                    if (i3 >= sparseArrayArr[i2].size()) {
                        break;
                    }
                    a77 a77Var = (a77) sparseArrayArr[i2].valueAt(i3);
                    if (a77Var.C4()) {
                        i = 3;
                    } else if (a77Var.S3()) {
                        if (a77Var.Y3()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (a77Var.z3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            ge2 ge2Var = this.xa;
            if (ge2Var != null && ge2Var.d()) {
                this.xa.setHiddenByScroll(true);
            }
            Bundle j = se4.j(3, "onlySelect", "dialogsType", true);
            j.putInt("messagesCount", this.u6);
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            j.putBoolean("canSelectTopics", true);
            gk3 gk3Var = new gk3(j);
            gk3Var.E2 = this;
            presentFragment(gk3Var);
            return;
        }
        if (Y7()) {
            if (a() > 0) {
                M0 = xd6.M0(2131750486, null);
            } else if (gd2.T(this.e) && !this.e.megagroup) {
                M0 = xd6.M0(2131750488, null);
            } else {
                M0 = xd6.M0(2131750487, null);
            }
        } else {
            M0 = xd6.M0(2131750489, null);
        }
        if (z) {
            ni5 ni5Var = this.z2;
            if (ni5Var == null) {
                int indexOfChild = this.m1.indexOfChild(this.U);
                if (indexOfChild != -1) {
                    ni5Var = w4(310.0f, 1, indexOfChild + 1, false);
                    this.z2 = ni5Var;
                } else {
                    return;
                }
            }
            ni5Var.u(M0);
            this.z2.y(this.actionBar.getActionMode().j(11), true);
            return;
        }
        ni5 ni5Var2 = this.A2;
        if (ni5Var2 == null) {
            int indexOfChild2 = this.m1.indexOfChild(this.U);
            if (indexOfChild2 == -1) {
                return;
            }
            ni5Var2 = w4(310.0f, 3, indexOfChild2 + 1, false);
            this.A2 = ni5Var2;
        }
        ni5Var2.u(M0);
        this.A2.y(this.e1.getForwardButton(), true);
    }

    public final int pb(defpackage.a77 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.pb(a77):int");
    }

    public final void pc(fc2 fc2Var, int i, int i2, int i3) {
        if (!this.C2.W || this.bc != fc2Var || this.cc != i3) {
            a77 messageObject = fc2Var.getMessageObject();
            if (messageObject != null && (a77.m1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) a77.m1(messageObject);
                if (a77.V4(tL_messageMediaPoll) && !a77.T4(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.C2.u(xd6.M0(2131746878, null));
                        this.bc = fc2Var;
                        this.cc = i3;
                        this.C2.x(u7(fc2Var, i2), v7(fc2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.C2.u(xd6.M0(2131746877, null));
                this.bc = fc2Var;
                this.cc = i3;
                this.C2.x(u7(fc2Var, i2), v7(fc2Var, i3), true);
            }
        }
    }

    public final void pd() {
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
    public final boolean q(final gk3 gk3Var, final ArrayList arrayList, final CharSequence charSequence, boolean z, final boolean z2, final int i, final int i2, r3c r3cVar) {
        int i3;
        pr1 pr1Var;
        boolean z3;
        pr1 pr1Var2;
        a77 a77Var;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z4;
        e77 e77Var = this.x5;
        SparseArray[] sparseArrayArr = this.o6;
        int i8 = 0;
        int i9 = 1;
        if (((e77Var == null && (!gk3Var.P0 || this.F5 == null)) || (gk3Var.P0 && this.F5 == null)) && this.z5 == null && sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
            return false;
        }
        final ArrayList arrayList2 = new ArrayList();
        a77 a77Var2 = this.z5;
        if (a77Var2 != null) {
            v67 v67Var = this.A5;
            if (v67Var != null) {
                arrayList2.addAll(v67Var.d);
            } else {
                arrayList2.add(a77Var2);
            }
        } else {
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList3 = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr[i10].size(); i11++) {
                    arrayList3.add(Integer.valueOf(sparseArrayArr[i10].keyAt(i11)));
                }
                Collections.sort(arrayList3);
                for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                    a77 a77Var3 = (a77) sparseArrayArr[i10].get(((Integer) arrayList3.get(i12)).intValue());
                    if (a77Var3 != null) {
                        arrayList2.add(a77Var3);
                    }
                }
            }
        }
        int i13 = 0;
        while (true) {
            int i14 = 8;
            if (i13 < arrayList.size()) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((th7) arrayList.get(i13)).a));
                if (M0 != null) {
                    int i15 = i8;
                    while (i15 < arrayList2.size()) {
                        a77 a77Var4 = (a77) arrayList2.get(i15);
                        gp3 gp3Var = kba.J;
                        boolean t = gd2.t(M0);
                        boolean p = gd2.p(M0);
                        boolean u = gd2.u(M0);
                        boolean l = gd2.l(M0);
                        gd2.m(M0);
                        boolean r = gd2.r(M0);
                        boolean s = gd2.s(M0);
                        boolean v = gd2.v(M0);
                        boolean o = gd2.o(M0);
                        if (!a77Var4.s4() && !a77Var4.J2() && !a77.t3(a77Var4.k) && !(a77.n1(a77Var4.k) instanceof TLRPC.TL_messageMediaGame)) {
                            i4 = i8;
                        } else {
                            i4 = i9;
                        }
                        if (!t && i4 != 0) {
                            if (gd2.P(i14, M0)) {
                                i6 = 4;
                                z4 = i8;
                            } else {
                                i7 = i8;
                                i6 = i9;
                                z4 = i7;
                            }
                        } else {
                            if (!p) {
                                TLRPC.Message message = a77Var4.k;
                                int i16 = i8;
                                i5 = i16;
                                if (message.media instanceof TLRPC.TL_messageMediaPhoto) {
                                    i5 = i16;
                                    i5 = i16;
                                    if (!a77.K4(message) && i4 == 0) {
                                        if (gd2.P(16, M0)) {
                                            i6 = 10;
                                            z4 = i16;
                                        } else {
                                            i6 = 12;
                                            z4 = i16;
                                        }
                                    }
                                }
                            } else {
                                i5 = i8;
                            }
                            if (!o && a77Var4.I3()) {
                                if (gd2.P(18, M0)) {
                                    i6 = 19;
                                    z4 = i5;
                                } else {
                                    i6 = 20;
                                    z4 = i5;
                                }
                            } else if (!u && a77.K4(a77Var4.k) && i4 == 0) {
                                if (gd2.P(17, M0)) {
                                    i6 = 9;
                                    z4 = i5;
                                } else {
                                    i6 = 11;
                                    z4 = i5;
                                }
                            } else {
                                i9 = 21;
                                if (!r) {
                                    TLRPC.MessageMedia messageMedia = a77Var4.k.media;
                                    if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                        if (gd2.P(10, M0)) {
                                            i6 = 6;
                                            z4 = i5;
                                        } else {
                                            i6 = 3;
                                            z4 = i5;
                                        }
                                    } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                        i7 = i5;
                                        if (!gd2.P(10, M0)) {
                                            i6 = 22;
                                            z4 = i5;
                                        }
                                        i6 = i9;
                                        z4 = i7;
                                    }
                                }
                                if (!v && a77.Q4(a77Var4.k)) {
                                    if (gd2.P(20, M0)) {
                                        i6 = 13;
                                        z4 = i5;
                                    } else {
                                        i6 = 14;
                                        z4 = i5;
                                    }
                                } else if (!s && a77.i4(a77Var4.k)) {
                                    if (gd2.P(21, M0)) {
                                        i6 = 15;
                                        z4 = i5;
                                    } else {
                                        i6 = 16;
                                        z4 = i5;
                                    }
                                } else if (!l && (a77Var4.k.media instanceof TLRPC.TL_messageMediaDocument) && i4 == 0) {
                                    if (gd2.P(19, M0)) {
                                        i6 = 17;
                                        z4 = i5;
                                    } else {
                                        i6 = 18;
                                        z4 = i5;
                                    }
                                } else {
                                    i6 = i5 == 1 ? 1 : 0;
                                    z4 = i5;
                                }
                            }
                        }
                        if (i6 != 0) {
                            jj.q0(i6, null, gk3Var);
                            return z4;
                        }
                        i15++;
                        i8 = z4;
                        i14 = 8;
                        i9 = 1;
                    }
                    continue;
                }
                i13++;
                i8 = i8;
                i9 = 1;
            } else {
                int i17 = i8;
                if (!gk3Var.P0 && (arrayList.size() > 1 || ((th7) arrayList.get(i17)).a == getUserConfig().e() || charSequence != null || i != 0 || !z2)) {
                    int i18 = this.currentAccount;
                    int size = arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0);
                    ngc ngcVar = new ngc() {
                        @Override
                        public final void a(Object obj) {
                            ArrayList arrayList4;
                            ArrayList arrayList5;
                            Long l2;
                            int i19;
                            int i20;
                            boolean z5;
                            long longValue;
                            long longValue2;
                            HashMap hashMap = (HashMap) obj;
                            gk3 gk3Var2 = gk3Var;
                            if (gk3Var2.k2) {
                                gk3Var2.E2 = null;
                            }
                            cv1 cv1Var = cv1.this;
                            if (cv1Var.z5 != null) {
                                cv1Var.z5 = null;
                                cv1Var.A5 = null;
                            } else {
                                for (int i21 = 1; i21 >= 0; i21--) {
                                    cv1Var.p6[i21].clear();
                                    cv1Var.q6[i21].clear();
                                    cv1Var.o6[i21].clear();
                                }
                                cv1Var.A7();
                                cv1Var.fd(0, true);
                                cv1Var.Fd(false);
                            }
                            cv1Var.x5 = null;
                            cv1Var.C7(false);
                            int i22 = 0;
                            while (true) {
                                arrayList4 = arrayList;
                                int size2 = arrayList4.size();
                                arrayList5 = arrayList2;
                                if (i22 >= size2) {
                                    break;
                                }
                                long j = ((th7) arrayList4.get(i22)).a;
                                if (hashMap == null) {
                                    l2 = 0L;
                                } else {
                                    l2 = (Long) hashMap.get(Long.valueOf(j));
                                }
                                CharSequence charSequence2 = charSequence;
                                boolean z6 = z2;
                                int i23 = i;
                                int i24 = i2;
                                if (charSequence2 != null) {
                                    z5 = z6;
                                    iba b = iba.b(charSequence2.toString(), j, null, null, null, true, null, null, null, z5, i23, i24, null, false);
                                    j = j;
                                    i20 = i23;
                                    i19 = i24;
                                    b.K = cv1Var.W6();
                                    if (l2 == null) {
                                        longValue2 = 0;
                                    } else {
                                        longValue2 = l2.longValue();
                                    }
                                    b.Q = longValue2;
                                    b.R = cv1Var.i7();
                                    b.T = cv1Var.y5;
                                    cv1Var.getSendMessagesHelper().q0(b);
                                } else {
                                    i19 = i24;
                                    i20 = i23;
                                    z5 = z6;
                                }
                                kba sendMessagesHelper = cv1Var.getSendMessagesHelper();
                                if (l2 == null) {
                                    longValue = 0;
                                } else {
                                    longValue = l2.longValue();
                                }
                                sendMessagesHelper.p0(arrayList5, j, false, false, z5, i20, i19, null, -1, longValue, cv1Var.i7(), cv1Var.y5);
                                i22++;
                            }
                            gk3Var2.finishFragment();
                            cv1Var.h6();
                            if (cv1Var.N3 != null) {
                                if (arrayList4.size() == 1) {
                                    if (!e31.b0(cv1Var).h0(arrayList5.size(), ((th7) arrayList4.get(0)).a)) {
                                        cv1Var.N3.m(((th7) arrayList4.get(0)).a, Integer.valueOf(arrayList5.size()), 53);
                                        return;
                                    }
                                    return;
                                }
                                cv1Var.N3.k(0L, 53, Integer.valueOf(arrayList5.size()), Integer.valueOf(arrayList4.size()), null, null);
                            }
                        }
                    };
                    Pattern pattern = jj.a;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList.size();
                    int i19 = 0;
                    while (i19 < size2) {
                        Object obj = arrayList.get(i19);
                        i19++;
                        hashSet.add(Long.valueOf(((th7) obj).a));
                    }
                    return !jj.Z(i18, new ArrayList(hashSet), size, ngcVar);
                }
                if (this.z5 != null) {
                    this.z5 = null;
                    this.A5 = null;
                    i3 = 0;
                } else {
                    for (int i20 = 1; i20 >= 0; i20--) {
                        this.p6[i20].clear();
                        this.q6[i20].clear();
                        sparseArrayArr[i20].clear();
                    }
                    A7();
                    i3 = 0;
                    fd(0, true);
                    Fd(false);
                }
                th7 th7Var = (th7) arrayList.get(i3);
                long j = th7Var.a;
                if (j == this.l6 && c() == th7Var.b && this.g4 != 2) {
                    ArrayList arrayList4 = new ArrayList(getParentLayout().getFragmentStack());
                    if (!arrayList4.isEmpty() && b00.g(1, arrayList4) == gk3Var) {
                        gk3Var.finishFragment();
                    } else {
                        int indexOf = arrayList4.indexOf(gk3Var);
                        if (indexOf > 0) {
                            while (indexOf < arrayList4.size()) {
                                if (indexOf == arrayList4.size() - 1) {
                                    ((e) arrayList4.get(indexOf)).finishFragment();
                                } else {
                                    gk3Var.removeSelfFromStack();
                                }
                                indexOf++;
                            }
                        }
                    }
                    ca(false);
                    if (gk3Var.P0 && (a77Var = this.F5) != null) {
                        dc(a77Var, this.D5);
                    } else {
                        bc(arrayList2);
                    }
                    if (hl.P1()) {
                        A7();
                        z3 = false;
                        fd(0, true);
                    } else {
                        z3 = false;
                    }
                    Fd(z3);
                    if (this.Tb && (pr1Var2 = this.a0) != null) {
                        pr1Var2.p1();
                        pr1 pr1Var3 = this.a0;
                        pr1Var3.U0 = z3;
                        py1 py1Var = pr1Var3.V0;
                        if (py1Var != null) {
                            py1Var.s(z3);
                        }
                        this.Tb = z3;
                        return true;
                    }
                    return true;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", this.i6);
                if (ig3.B(j)) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    if (ig3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    if (!getMessagesController().C(bundle, gk3Var, null, null)) {
                        return true;
                    }
                }
                if (getMessagesController().B2(th7Var.a)) {
                    bundle.putInt("chatMode", 8);
                    if (!getMessagesController().C2(th7Var.a)) {
                        bundle.putBoolean("isSubscriberSuggestions", true);
                    }
                }
                bundle.putBoolean("historyPreloaded", false);
                A4();
                cv1 cv1Var = new cv1(bundle);
                if (th7Var.b != 0 || r3cVar != null) {
                    up4.a(cv1Var, th7Var);
                    gk3Var.removeSelfFromStack();
                }
                if (presentFragment(cv1Var, true)) {
                    if (gk3Var.P0 && this.F5 != null) {
                        pr1 pr1Var4 = this.a0;
                        if (pr1Var4 != null && (pr1Var = cv1Var.a0) != null) {
                            pr1Var.setFieldText(pr1Var4.getFieldText());
                        }
                        v67 v67Var2 = this.B5;
                        if (v67Var2 != null) {
                            cv1Var.B5 = v67Var2;
                        } else {
                            a77 a77Var5 = this.F5;
                            if (a77Var5 != null) {
                                cv1Var.B5 = S6(a77Var5.c1());
                            }
                        }
                        a77 a77Var6 = this.C5;
                        if (a77Var6 != null) {
                            cv1Var.C5 = a77Var6;
                        } else {
                            a77 a77Var7 = this.m4;
                            if (a77Var7 != null) {
                                cv1Var.C5 = a77Var7;
                            }
                        }
                        cv1Var.gc = new jm1(this, (byte) 22);
                        cv1Var.dc(this.F5, this.D5);
                    } else {
                        cv1Var.bc(arrayList2);
                    }
                    if (cv1Var.l6 == a() && !hl.P1()) {
                        removeSelfFromStack();
                        return true;
                    }
                    return true;
                }
                gk3Var.finishFragment();
                return true;
            }
        }
    }

    public final boolean q5() {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xd6.M0(2131745030, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = hl.T2(xd6.a0("SlowModeHint", null, 2131745031, slowModeTimer));
        b00.u(null, 2131747550, alertDialog$Builder, null);
        return false;
    }

    public final void q6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.q6(int, java.lang.Object[]):void");
    }

    public final int q7(int i) {
        SparseIntArray sparseIntArray = this.i5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Gd;
            Gd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void q8(TLRPC.Document document) {
        this.L4.put(document, 0);
        kba.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, W6(), 0L, i7(), this.y5);
    }

    public final void q9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, final int i, a77 a77Var, int i2, int i3, a77 a77Var2) {
        boolean z;
        int i4;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.MessageReplies messageReplies;
        TLRPC.MessageReplies messageReplies2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && tL_messages_discussionMessage != null) {
            this.id = true;
            this.A0.k1();
            Bundle bundle = new Bundle();
            final long B0 = a77.B0(((a77) arrayList.get(0)).k);
            bundle.putLong("chat_id", -B0);
            bundle.putInt("message_id", Math.max(1, tL_messages_discussionMessage.read_inbox_max_id));
            bundle.putInt("unread_count", tL_messages_discussionMessage.unread_count);
            if (messages_messages != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            cv1 cv1Var = new cv1(bundle);
            cv1Var.Nb(arrayList, chat, tL_messages_getDiscussionMessage.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
            if (i != 0) {
                cv1Var.e8 = i;
            }
            if (a77Var != null && (messageReplies = a77Var.k.replies) != null && (messageReplies2 = cv1Var.m4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (a77Var != null && (tL_messageReactions = a77Var.k.reactions) != null) {
                cv1Var.m4.k.reactions = tL_messageReactions;
            }
            nr6 nr6Var = new nr6(this, new boolean[]{false}, i2, cv1Var, (byte) 12);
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
                final int classGuid = cv1Var.getClassGuid();
                lq7.f(this.currentAccount).a(new dq1(this, classGuid, nr6Var, cv1Var), lq7.C);
                final int i7 = i4;
                Utilities.d.c(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        cv1 cv1Var2 = cv1.this;
                        ef7 messagesController = cv1Var2.getMessagesController();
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
                        messagesController.U3(messages_messages2, size2, B0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((a77) b00.g(1, arrayList)).e1(), 1, false, 0, true, cv1Var2.x4, null);
                    }
                });
                return;
            }
            nr6Var.run();
            return;
        }
        this.hd = 0;
        this.id = false;
        this.A0.k1();
        if (a77Var2 != null) {
            ua(a77Var2);
        } else if (getParentActivity() != null) {
            e31.b0(this).t(xd6.M0(2131752292, null), this.Da).j();
        }
    }

    public final void qa(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        a77 a77Var;
        e77 e77Var = this.x5;
        if (e77Var != null && this.eb == null) {
            TLRPC.Peer peer = null;
            if (e77Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.Y5;
                CharSequence fieldText = this.a0.getFieldText();
                a77 a77Var2 = this.F5;
                if (a77Var2 == this.m4) {
                    a77Var = null;
                } else {
                    a77Var = a77Var2;
                }
                e77Var.e(i2, webPage, fieldText, a77Var, this.D5, this.H5);
            }
            if (!this.x5.c()) {
                this.Tb = this.a0.o3;
                Context context = this.m1.getContext();
                ll0 ll0Var = this.S8;
                e77 e77Var2 = this.x5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                av1 av1Var = this.Da;
                ru1 ru1Var = this.D5;
                if (ru1Var != null && ru1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                ms1 ms1Var = new ms1(this, context, this, ll0Var, e77Var2, user, chat, i3, av1Var, i, z);
                this.eb = ms1Var;
                this.x5.x = ms1Var;
                TLRPC.ChatFull chatFull = this.s8;
                if (chatFull != null) {
                    peer = chatFull.default_send_as;
                }
                if (peer == null && (tL_channels_sendAsPeers = this.Ga) != null && !tL_channels_sendAsPeers.peers.isEmpty()) {
                    peer = this.Ga.peers.get(0).peer;
                }
                this.eb.setSendAsPeer(peer);
                o5();
                this.m1.addView(this.eb);
                if (this.Tb) {
                    pr1 pr1Var = this.a0;
                    pr1Var.U0 = true;
                    py1 py1Var = pr1Var.V0;
                    if (py1Var != null) {
                        py1Var.s(true);
                    }
                    this.a0.h2();
                    this.S3 = true;
                }
                hl.h3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void qb() {
        rb(false, null);
    }

    public final void qc(boolean z) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= ef7.s1(this.currentAccount).l4.s2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!wec.h(this.currentAccount).p() && !ef7.s1(this.currentAccount).M3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = ef7.s1(i3).l4.y3.i;
                } else {
                    d = ef7.s1(i3).l4.z3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new xbc(hl.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    e31 b0 = e31.b0(this);
                    if (z) {
                        i = 2131743449;
                    } else {
                        i = 2131751305;
                    }
                    String M0 = xd6.M0(i, null);
                    if (z) {
                        i2 = 2131743448;
                    } else {
                        i2 = 2131751304;
                    }
                    w21 I = b0.I(2131624207, M0, hl.H2(hl.O2(xd6.M0(i2, null), -1, 2, new kl1(this, z, (byte) 1), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void qd(String str) {
        if (this.g4 == 7 && !TextUtils.equals(this.J3, str)) {
            c6();
            mc(true);
            this.J3 = str;
            this.I3 = str;
            c5(false);
            I5(true);
            this.f7 = 0L;
            this.C7 = false;
            fh5.a(this.currentAccount).b(this.d4).a();
            this.b4.f();
            this.a4.requestLayout();
            if (this.a4.getLayoutManager() != null) {
                this.a4.getLayoutManager().m0(0);
            }
            od();
            this.s2.e(true, true);
            M6();
        }
    }

    @Override
    public final void r() {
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
            sq1 sq1Var = this.p1;
            if (sq1Var != null) {
                sq1Var.b();
            }
        }
    }

    public final void r5(Runnable runnable, oj ojVar, boolean z) {
        if (ojVar != null && z) {
            tu0 tu0Var = new tu0(this, ojVar, runnable, (byte) 29);
            e1b u = e1b.u(this.currentAccount, ojVar.a);
            if (!u.e) {
                u.n(tu0Var, true, true);
                return;
            } else {
                tu0Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void r6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.r6(int, java.lang.Object[]):void");
    }

    public final float r7(float f) {
        cv1 cv1Var = this.Ca;
        if (cv1Var != null) {
            this = cv1Var;
        }
        zz1 zz1Var = this.b1;
        if (zz1Var == null) {
            return 0.0f;
        }
        return zz1Var.c(f);
    }

    public final void r8(TLRPC.Document document) {
        this.L4.put(document, 0);
        kba.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, W6(), 0L, i7(), this.y5);
    }

    public final void r9(long j, long j2) {
        wp0.b(this.currentAccount).h(j, j2, false);
        this.Gc = null;
    }

    public final void ra(String str, boolean z) {
        boolean z2;
        mr1 mr1Var;
        r7 r7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                c6();
                ni5 ni5Var = this.K1;
                if (ni5Var != null && ni5Var.W) {
                    ni5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                ni5 ni5Var2 = this.L1;
                if (ni5Var2 != null && ni5Var2.W) {
                    ni5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    hl.e3(new jl1(this, str, (byte) 3), 200L);
                    return;
                }
                this.J3 = str;
                this.I3 = str;
                boolean contains = str.contains("@");
                c5(true);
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
                    ir2 ir2Var = this.f0;
                    if (ir2Var != null) {
                        ir2Var.b(false);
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
                    md(0, 0, -1);
                    Oc(false);
                }
                bs1 bs1Var = this.D1;
                if (bs1Var != null && bs1Var.F > 0.5f) {
                    bs1Var.g(false);
                }
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!gd2.V(this.e) || !gd2.t0(this.e) || this.J3 == null)) {
                    this.G1 = (byte) 0;
                } else {
                    this.G1 = (byte) 2;
                }
                this.k5 = false;
                int i2 = this.d4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    fh5.a(i3).b(3).a();
                } else {
                    fh5 a = fh5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                kr1 kr1Var = this.F1;
                if (kr1Var != null) {
                    kr1Var.h.clear();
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
                    this.k0.setSearchFieldHint(xd6.M0(2131745483, null));
                }
                getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, false, this.F3);
                fd(0, true);
                this.s2.e(true, true);
                mc(true);
                mr1 mr1Var2 = this.E1;
                if (mr1Var2 != null) {
                    mr1Var2.b(!contains);
                    od();
                }
                if ((contains || z) && this.J3 != null && (mr1Var = this.E1) != null) {
                    int currentPosition = mr1Var.a.getCurrentPosition();
                    byte b = this.G1;
                    if (currentPosition != b) {
                        this.E1.a.e(b, b);
                    }
                }
                fh5.a(this.currentAccount).c(this.J3);
                this.I1.f.O(true);
                View currentView = this.F1.getCurrentView();
                if (currentView instanceof kv1) {
                    ((kv1) currentView).a.qd(this.J3);
                }
            }
        }
    }

    public final void rb(boolean z, jm1 jm1Var) {
        ArrayList arrayList;
        int i;
        if (this.A0.W1) {
            return;
        }
        Xa();
        this.b5 = 0;
        this.jc = 0;
        this.c5 = false;
        this.q9.l(0);
        if (this.W6[0] && this.a8 == 0 && this.M7 == 0) {
            this.y1.d(false);
            if (this.C0.H0() == 0) {
                this.F9 = false;
                cd();
                cb();
                Fd(false);
                return;
            }
            this.D0.O();
            nu1 nu1Var = this.lb;
            nu1Var.a = null;
            int i2 = 0;
            while (true) {
                arrayList = this.M6;
                if (i2 >= arrayList.size() || !((a77) arrayList.get(i2)).q4()) {
                    break;
                }
                i2++;
                z = false;
            }
            if (z && arrayList != null && !arrayList.isEmpty() && arrayList.get(i2) != null) {
                long c1 = ((a77) arrayList.get(i2)).c1();
                while (c1 != 0 && (i = i2 + 1) < arrayList.size() && c1 == ((a77) arrayList.get(i)).c1()) {
                    i2 = i;
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                i2 = Math.min(i2, arrayList.size() - 1);
            }
            vr1 vr1Var = this.q9;
            nu1Var.b = i2;
            nu1Var.d = 0;
            boolean z2 = !z;
            nu1Var.c = z2;
            vr1Var.k(i2, 0, z2, true);
            this.F9 = false;
            cd();
            return;
        }
        id idVar = this.ic;
        if (idVar != null) {
            idVar.dismiss();
        }
        ed(false);
        if (jm1Var != null) {
            jm1Var.run();
        } else {
            gb();
            id idVar2 = new id(3, this.Da, getParentActivity());
            this.ic = idVar2;
            idVar2.setOnCancelListener(this.La);
            this.ic.q(1000L);
        }
        this.s9 = this.n6;
        this.u9 = false;
        this.t9 = 0;
        this.v9 = false;
        ArrayList arrayList2 = this.z6;
        arrayList2.clear();
        arrayList2.add(Integer.valueOf(this.n6));
        hl.e3(new jm1(this, (byte) 28), 0L);
    }

    public final void rc(boolean z) {
        if (this.R != null) {
            if (!hl.P1() && !this.v4 && this.f == null) {
                Boolean bool = this.Xb;
                if (bool == null) {
                    bool = Boolean.valueOf(oa6.e(360928));
                    this.Xb = bool;
                }
                if (bool.booleanValue()) {
                    this.Wb = z;
                    return;
                }
            }
            int i = 0;
            if (this.g6 && qia.c()) {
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
                this.R.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new bq1(this, (byte) 3)).start();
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

    public final void rd() {
        pr1 pr1Var;
        if (this.T != null) {
            this.H0.setBackground(null);
            this.H0.setOnClickListener(null);
            boolean z = true;
            if (this.g4 == 3 && d7() == 2666000) {
                this.H0.setText(xd6.M0(2131753867, null));
                this.T.setVisibility(0);
                this.X1.setVisibility(8);
                this.X1.setTag(null);
                Zc();
                xib xibVar = this.s1;
                if (xibVar != null) {
                    xibVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !gd2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!gd2.p(chat2) && !gd2.u(chat2) && !gd2.s(chat2) && !gd2.v(chat2) && !gd2.l(chat2) && !gd2.o(chat2) && !gd2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!gd2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (gd2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231132).mutate();
                                    int i = xrb.Fi;
                                    mutate.setTint(getThemedColor(i));
                                    this.Q0 = mutate;
                                    this.N0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, hl.M(14.0f), hl.M(14.0f));
                                    jn2 jn2Var = new jn2(null, mutate, hl.M(-6.0f), hl.M(-6.0f));
                                    int M = hl.M(14.0f);
                                    int M2 = hl.M(14.0f);
                                    jn2Var.e = M;
                                    jn2Var.f = M2;
                                    int M3 = hl.M(14.0f);
                                    int M4 = hl.M(14.0f);
                                    jn2Var.h = M3;
                                    jn2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(xd6.M0(2131753566, null)));
                                    spannableStringBuilder.setSpan(new kp4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new xbc(hl.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(jn2Var, 1), 0, 1, 33);
                                    TextView textView = this.H0;
                                    int i2 = xrb.i6;
                                    vsb.R(textView, xrb.g0(0, xrb.w0(null, i2, false)), null, vsb.M(i2), null);
                                    this.H0.setText(spannableStringBuilder);
                                    this.H0.setOnClickListener(new nl1(this, (byte) 1));
                                } else {
                                    this.H0.setText(xd6.M0(2131749297, null));
                                }
                            } else {
                                boolean C1 = hl.C1(chat4.banned_rights);
                                TextView textView2 = this.H0;
                                if (C1) {
                                    textView2.setText(xd6.M0(2131745317, null));
                                } else {
                                    textView2.setText(xd6.a0("SendMessageRestricted", null, 2131745318, xd6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.T.setVisibility(0);
                            this.X1.setVisibility(8);
                            this.X1.setTag(null);
                            Zc();
                            xib xibVar2 = this.s1;
                            if (xibVar2 != null) {
                                xibVar2.f();
                            }
                        }
                    }
                }
                T5(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.n1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.H0.setText(xd6.M0(2131751086, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        jl9.q("AwaitingEncryption", null, 2131753742, new Object[]{b00.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.H0);
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.H0.setText(xd6.M0(2131751085, null));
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
                    h5();
                    Q4(false);
                } else {
                    this.T.setVisibility(4);
                    if (this.s1 != null && (pr1Var = this.a0) != null && pr1Var.L0()) {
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
                this.a0.N0(false);
                if (getParentActivity() != null) {
                    hl.u1(getParentActivity().getCurrentFocus());
                }
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.o8 = bundle.getString("path");
    }

    @Override
    public final boolean s(gk3 gk3Var) {
        return false;
    }

    public final void s5() {
        if (this.O3 != null) {
            return;
        }
        ns1 ns1Var = new ns1(this, getParentActivity(), this, this.Da);
        this.O3 = ns1Var;
        this.m1.addView(ns1Var, 17, rwe.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void s6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.s6(int, java.lang.Object[]):void");
    }

    public final float s7(f5c f5cVar) {
        float f;
        j5c j5cVar = this.g2;
        if (j5cVar != null) {
            float M = hl.M(7.0f);
            float h = j5cVar.h(f5cVar);
            if (f5cVar == f5c.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (hl.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void s8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            h3b.m1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.resourceProvider);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
        }
    }

    public final void s9(a77 a77Var, Long l, Runnable runnable) {
        e1b.v(this.currentAccount, false).k0(a77Var, l.longValue(), runnable, false);
    }

    public final boolean sa(String str, fc2 fc2Var, CharacterStyle characterStyle, int i, int i2) {
        cv1 cv1Var;
        tm1 tm1Var;
        boolean z;
        cv1 cv1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        TLRPC.TL_forumTopic f;
        if (this.e == null || str == null || this.g4 != 0) {
            return false;
        }
        if (fc2Var != null && (characterStyle != null || i2 != 1)) {
            cv1Var = this;
            tm1Var = new tm1(cv1Var, i, i2, characterStyle, fc2Var);
        } else {
            cv1Var = this;
            tm1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (gd2.K(cv1Var.e, false) != null) {
                try {
                    if (Hd == null) {
                        Hd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        Id = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = Hd.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (gd2.O(matcher.group(2), cv1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g = tk8.g(parse);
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
                                if (gd2.c0(cv1Var.e) && i3 != cv1Var.c()) {
                                    return false;
                                }
                                cv1Var.L7 = true;
                                if (cv1Var.g4 == 2) {
                                    cv1Var.p9.a0(parseInt);
                                    cv1Var.finishFragment();
                                    return true;
                                }
                                int U = LaunchActivity.U(parse);
                                cv1Var.R7 = U;
                                if (U >= 0) {
                                    cv1Var.S7 = parseInt;
                                }
                                cv1Var.sb(parseInt, i, true, 0, false, 0, num, g, tm1Var);
                                return true;
                            }
                            cv1Var2 = cv1Var;
                        } catch (Exception e) {
                            e = e;
                            ed4.g(e, true);
                            return z;
                        }
                    } else {
                        cv1Var2 = cv1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = Id.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (gd2.O(matcher2.group(2), cv1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        cv1Var2.z8 = queryParameter2;
                                        cv1Var2.Z4(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            ed4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (gd2.O(lowerCase, cv1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (cv1Var2.g4 == 2) {
                            cv1Var2.p9.a0(intValue3);
                            cv1Var2.finishFragment();
                            return true;
                        }
                        cv1Var2.sb(intValue3, i, true, 0, false, 0, null, null, tm1Var);
                        return true;
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
            } else {
                cv1 cv1Var3 = cv1Var;
                try {
                    Pattern pattern = Jd;
                    if (pattern == null) {
                        pattern = Pattern.compile("(https://)?t.me/c/([0-9]+)/([0-9]+)/?([0-9]+)?");
                        Jd = pattern;
                    }
                    Matcher matcher3 = pattern.matcher(str);
                    if (!matcher3.find(2) || !matcher3.find(3) || matcher3.group(4) != null) {
                        return false;
                    }
                    long parseLong = Long.parseLong(matcher3.group(2));
                    int parseInt2 = Integer.parseInt(matcher3.group(3));
                    if (parseLong != cv1Var3.e.id || parseInt2 == 0) {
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
                    byte[] g2 = tk8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (gd2.c0(cv1Var3.e) && (f = cv1Var3.getMessagesController().h4.f(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = cv1Var3.r4;
                        if (tL_forumTopic == null || tL_forumTopic.id != f.id) {
                            return false;
                        }
                        return true;
                    }
                    cv1Var3.L7 = true;
                    if (cv1Var3.g4 == 2) {
                        cv1Var3.p9.a0(parseInt2);
                        cv1Var3.finishFragment();
                        return true;
                    }
                    cv1Var3.sb(parseInt2, i, true, 0, false, 0, num2, g2, tm1Var);
                    return true;
                } catch (Exception e4) {
                    ed4.g(e4, true);
                    return false;
                }
            }
        } else {
            Uri parse4 = Uri.parse(str.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org"));
            int intValue9 = Utilities.z(parse4.getQueryParameter("post")).intValue();
            long longValue = Utilities.A(parse4.getQueryParameter("channel")).longValue();
            int intValue10 = Utilities.z(parse4.getQueryParameter("thread")).intValue();
            long j = cv1Var.e.id;
            if (longValue != j || intValue9 == 0) {
                return false;
            }
            if (intValue10 != 0) {
                oa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            cv1 cv1Var4 = cv1Var;
            cv1Var4.L7 = true;
            if (cv1Var4.g4 == 2) {
                cv1Var4.p9.a0(intValue9);
                cv1Var4.finishFragment();
                return true;
            }
            cv1Var4.sb(intValue9, i, true, 0, false, 0, null, null, tm1Var);
            return true;
        }
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        jm1 jm1Var = this.Pa;
        if (jm1Var != null) {
            hl.r(jm1Var);
        }
        pr1 pr1Var = this.a0;
        if (pr1Var != null && this.m1 != null && pr1Var.getAdjustPanLayoutHelper() != null && !this.a0.getAdjustPanLayoutHelper().f) {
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

    public final void sb(int r26, int r27, boolean r28, int r29, boolean r30, int r31, java.lang.Integer r32, byte[] r33, java.lang.Runnable r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.sb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void sc() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = xd6.M0(2131752630, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131752631, null);
        alertDialog$Builder.j(xd6.M0(2131746040, null), new gl1(this, (byte) 6));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        showDialog(idVar);
    }

    public final void sd() {
        boolean z;
        int i;
        int i2;
        s67 s67Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.o6;
        if (i3 == 0) {
            ArrayList<a77> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    a77 a77Var = (a77) sparseArrayArr[i4].valueAt(i5);
                    if (a77Var.z2()) {
                        v67 t7 = t7(a77Var);
                        if (t7 != null) {
                            s67Var = t7.d(a77Var);
                        } else {
                            s67Var = null;
                        }
                        if (s67Var != null) {
                            if (!s67Var.h) {
                            }
                        }
                    }
                    arrayList.add(a77Var);
                }
            }
            is1 is1Var = this.Qb;
            if (is1Var != null) {
                is1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.Qb.getSelectedReactions().isEmpty();
                z = !isEmpty;
                is1 is1Var2 = this.Qb;
                if (isEmpty) {
                    i2 = 2131745592;
                } else {
                    i2 = 2131745591;
                }
                is1Var2.setHint(xd6.M0(i2, null));
                hl.e3(new my(this, (byte) 3), 120L);
            } else {
                z = !w79.f(arrayList).isEmpty();
            }
            r7 j = this.actionBar.q(null).j(28);
            if (j != null) {
                if (z) {
                    i = 2131231905;
                } else {
                    i = 2131231907;
                }
                s59 s59Var = j.y;
                if (s59Var != null && j.E != i) {
                    j.E = i;
                    hl.M3(s59Var, i);
                }
            }
        }
        if (this.xa != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                arrayList2.add((a77) sparseArray.valueAt(i6));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i7 = 0; i7 < sparseArray2.size(); i7++) {
                arrayList2.add((a77) sparseArray2.valueAt(i7));
            }
            this.xa.setSelectedMessages(arrayList2);
        }
    }

    @Override
    public final void setInMenuMode(boolean z) {
        int i;
        super.setInMenuMode(z);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            r6 t = aVar.t();
            if (this.inMenuMode) {
                i = 8;
            } else {
                i = 0;
            }
            t.setVisibility(i);
        }
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        boolean z2;
        boolean z3;
        yq1 yq1Var;
        a77 a77Var;
        TLRPC.Message message;
        long j;
        gd0 gd0Var;
        float f;
        float f2;
        pr1 pr1Var;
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
        sq1 sq1Var = this.p1;
        float f4 = 0.0f;
        if (sq1Var != null) {
            sq1Var.setOccupyStatusBar(!z);
            sq1 sq1Var2 = this.p1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            sq1Var2.setLayoutParams(rwe.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        pr1 pr1Var2 = this.a0;
        if (pr1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            pr1Var2.setVisibility(i);
        }
        xib xibVar = this.s1;
        if (xibVar != null) {
            if (this.r5 && !z && ((pr1Var = this.a0) == null || !pr1Var.o4)) {
                i2 = 0;
            }
            xibVar.setVisibility(i2);
        }
        hr1 hr1Var = this.X1;
        if (hr1Var != null) {
            ViewPropertyAnimator animate = hr1Var.animate();
            if (!this.a0.o4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(v43.f).start();
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                gd0Var = new gd0(false);
            } else {
                gd0Var = null;
            }
            aVar.setBackButtonDrawable(gd0Var);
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
        yq1 yq1Var2 = this.A0;
        if (yq1Var2 != null) {
            int childCount = yq1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                yq1Var = this.A0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = yq1Var.getChildAt(i3);
                boolean z5 = childAt instanceof fc2;
                if (z5) {
                    a77Var = ((fc2) childAt).getMessageObject();
                } else if (childAt instanceof fl1) {
                    a77Var = ((fl1) childAt).getMessageObject();
                } else {
                    a77Var = null;
                }
                if (a77Var != null && (message = a77Var.k) != null && message.media_unread && message.mentioned) {
                    if (!a77.Q4(message) && !a77Var.g4()) {
                        int i4 = this.D6 - 1;
                        this.D6 = i4;
                        if (i4 <= 0) {
                            this.D6 = 0;
                            this.E6 = true;
                            lc(false);
                        } else {
                            this.y1.c(2, i4, true);
                        }
                        ef7 messagesController = getMessagesController();
                        int e1 = a77Var.e1();
                        if (gd2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.v3(j, e1, this.l6);
                        a77Var.k.media_unread = false;
                    }
                    if (z5) {
                        fc2 fc2Var = (fc2) childAt;
                        fc2Var.setHighlighted(false);
                        fc2Var.r3();
                    }
                }
                i3++;
            }
            yq1Var.setItemAnimator(null);
        }
        Oc(false);
        rd();
        jr1 jr1Var = this.m2;
        if (jr1Var != null) {
            if (!z && !this.ob) {
                z3 = true;
            } else {
                z3 = false;
            }
            jr1Var.setEnabled(z3);
        }
        jr1 jr1Var2 = this.o2;
        if (jr1Var2 != null) {
            if (!z && !this.ob) {
                z2 = true;
            } else {
                z2 = false;
            }
            jr1Var2.setEnabled(z2);
        }
        os1 os1Var = this.M2;
        if (os1Var != null) {
            os1Var.setEnabled(!isInPreviewMode());
        }
        qt1 qt1Var = this.m1;
        if (qt1Var != null) {
            if (this.inBubbleMode || this.ob || this.inPreviewMode) {
                z4 = false;
            }
            qt1Var.setOccupyStatusBar(z4);
        }
    }

    public final void t5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Ac > 1000) {
            z = true;
        }
        jm1 jm1Var = this.Bc;
        hl.r(jm1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        hl.e3(jm1Var, j);
    }

    public final void t6(java.lang.Object... r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.t6(java.lang.Object[]):void");
    }

    public final v67 t7(a77 a77Var) {
        if (a77Var.c1() != 0) {
            v67 v67Var = (v67) this.P6.f(a77Var.c1());
            if (v67Var == null || (v67Var.d.size() > 1 && v67Var.d(a77Var) != null)) {
                return v67Var;
            }
            return null;
        }
        return null;
    }

    public final void t8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, TL_iv.RichMessage richMessage, boolean z, fo1 fo1Var) {
        String str4;
        g7c g7cVar;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            in1 in1Var = new in1(this, (byte) 19);
            String[] strArr = p7c.R1;
            if (parentActivity == null) {
                g7cVar = null;
            } else {
                g7c g7cVar2 = new g7c(parentActivity, str, str4, inputPeer, i2, richMessage, in1Var);
                g7cVar2.O0(z);
                g7cVar2.M1 = this;
                g7cVar2.N1 = fo1Var;
                if (getParentActivity() != null) {
                    showDialog(g7cVar2);
                }
                g7cVar = g7cVar2;
            }
            g7cVar.p0 = false;
            L5(false);
            SharedPreferences sharedPreferences = ef7.s1(this.currentAccount).X3;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                yd(true);
            }
        }
    }

    public final void t9(TLRPC.TL_error tL_error, TLRPC.TL_messages_editMessage tL_messages_editMessage) {
        jj.c0(this.currentAccount, tL_error, this, tL_messages_editMessage, new Object[0]);
    }

    public final void ta(a77 a77Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = a77Var.k.peer_id;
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
        bundle.putInt("message_id", a77Var.L1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new cv1(bundle));
        }
    }

    public final void tb(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.tb(java.lang.CharSequence, boolean):void");
    }

    public final void tc() {
        String str;
        if (this.zc != null) {
            return;
        }
        if (this.F5 != null) {
            str = getMessagesController().c1(this.F5.R1());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = xd6.M0(2131743458, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = hl.T2(xd6.a0(null, null, 2131743459, str));
        alertDialog$Builder.j(xd6.M0(2131751292, null), new gl1(this, (byte) 15));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new gl1(this, (byte) 16));
        idVar.setOnDismissListener(new ml1(this, (byte) 7));
        this.zc = alertDialog$Builder.o();
    }

    public final void td() {
        yz1 yz1Var;
        q6 q6Var;
        pr1 pr1Var = this.a0;
        if (pr1Var != null) {
            if (this.g4 != 1 && !this.v4 && !e8()) {
                yz1Var = null;
            } else {
                yz1Var = this.y1;
            }
            pr1Var.setSideButtonsForAttach(yz1Var);
            boolean e8 = e8();
            if (this.Nb != e8) {
                this.Nb = e8;
                r7 r7Var = this.j0;
                if ((r7Var != null && r7Var.getVisibility() == 0) || ((q6Var = this.g0) != null && q6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.o0 && !aVar.y()) {
                        if (this.a0.L0() && TextUtils.isEmpty(this.a0.getSlowModeTimer()) && !e8()) {
                            q6 q6Var2 = this.g0;
                            if (q6Var2 != null) {
                                q6Var2.e(0);
                            }
                            r7 r7Var2 = this.j0;
                            if (r7Var2 != null) {
                                r7Var2.setVisibility(8);
                            }
                            ir2 ir2Var = this.f0;
                            if (ir2Var != null) {
                                ir2Var.b(true);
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
                            ir2 ir2Var2 = this.f0;
                            if (ir2Var2 != null) {
                                ir2Var2.b(false);
                            }
                        }
                        sq1 sq1Var = this.p1;
                        if (sq1Var != null) {
                            sq1Var.l0 = false;
                        }
                    }
                }
            }
        }
    }

    public final void u5() {
        int s7 = (int) (s7(f5c.c) + this.U.getInputBubbleHeight() + this.w.d() + hl.M(9.0f) + hl.M(7.0f));
        this.Z.setFadeZoneBottom(s7);
        int b = xxe.b(hl.M(36.0f) + (this.m1.getMeasuredHeight() - s7), 0, this.m1.getMeasuredHeight());
        int measuredWidth = this.m1.getMeasuredWidth();
        Rect rect = Md;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.Za, this.A0.getMeasuredWidth(), hl.M(36.0f) + ((this.A0.getMeasuredHeight() - this.ab) - s7));
    }

    public final void u6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        cv1 cv1Var;
        int i2;
        cv1 cv1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && cv1Var2.q5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    jba jbaVar = (jba) arrayList3.get(i3);
                    if (jbaVar.m == null && jbaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((jba) arrayList3.get(0)).d)) {
                    iba b = iba.b(((jba) arrayList3.get(0)).d, cv1Var2.l6, cv1Var2.F5, cv1Var2.m4, null, false, ((jba) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = cv1Var2.W6();
                    kba.B(cv1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                jba jbaVar2 = (jba) arrayList3.get(i4);
                if (jbaVar2.m != null && jbaVar2.k == null) {
                    k5 accountInstance = cv1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = jbaVar2.m;
                    HashMap hashMap = jbaVar2.n;
                    int i5 = i4;
                    kba.R(i, cv1Var2.l6, 0L, cv1Var2.i7(), accountInstance, cv1Var2.D5, cv1Var2.F5, cv1Var2.m4, cv1Var2.W6(), hashMap, botInlineResult, null, cv1Var2, z);
                    arrayList2 = arrayList;
                    cv1Var = cv1Var2;
                    arrayList2.remove(i5);
                    i2 = i5 - 1;
                } else {
                    arrayList2 = arrayList3;
                    cv1Var = cv1Var2;
                    i2 = i4;
                }
                i4 = i2 + 1;
                cv1Var2 = cv1Var;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList4 = arrayList3;
            cv1 cv1Var3 = cv1Var2;
            if (!arrayList4.isEmpty()) {
                cv1Var3.E6(((jba) arrayList4.get(0)).d, ((jba) arrayList4.get(0)).i);
                kba.W(cv1Var3.getAccountInstance(), arrayList4, cv1Var3.l6, cv1Var3.F5, cv1Var3.m4, null, cv1Var3.D5, false, true, cv1Var3.H5, null, z, i, 0, ((jba) arrayList4.get(0)).t, null, cv1Var3.W6(), 0L, false, 0L, cv1Var3.i7(), cv1Var3.y5, null, false);
                D4();
                if (i != 0) {
                    int i6 = this.h4;
                    if (i6 == -1) {
                        this.h4 = 0;
                        i6 = 0;
                    }
                    this.h4 = arrayList.size() + i6;
                    ld(true);
                }
            }
        }
    }

    public final float u7(fc2 fc2Var, float f) {
        int[] iArr = this.Zb;
        fc2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void u8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, fo1 fo1Var) {
        String str4;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            p7c.Q0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, str, str4, charSequence, z, fo1Var, new in1(this, (byte) 20)).p0 = false;
            L5(false);
            SharedPreferences sharedPreferences = ef7.s1(this.currentAccount).X3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                yd(true);
            }
        }
    }

    public final void u9(TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages) {
        long j;
        lq7 f = lq7.f(this.currentAccount);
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
        f.k(lq7.v, arrayList, valueOf, bool, bool);
    }

    public final void ua(a77 a77Var) {
        if (jfc.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = a77Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                I(messageFwdHeader.saved_from_msg_id, a77Var.e1(), 0, 0, true, true);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = a77Var.k.fwd_from.saved_from_peer;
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
        bundle.putInt("message_id", a77Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new cv1(bundle));
        }
    }

    public final void ub(TLRPC.Chat chat, TLRPC.User user) {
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
                String M0 = xd6.M0(2131745486, null);
                SpannableString spannableString = new SpannableString(uv6.o(M0, " ", str));
                spannableString.setSpan(new kp4(xrb.B8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.k0.setSearchFieldCaption(spannableString);
                this.X1.getAdapter().U(null, 0, null, false, true);
                this.k0.setSearchFieldHint(null);
                this.k0.o();
                qu6 mediaDataController = getMediaDataController();
                this.I3 = "";
                mediaDataController.a2("", this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
            }
        }
    }

    public final void uc(View view, CharSequence charSequence, boolean z) {
        ni5 ni5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((ni5Var = this.B2) != null && ni5Var.W)) {
                this.B2.u(hl.T2(xd6.a0("SlowModeHint", null, 2131745031, charSequence)));
                if (z) {
                    this.B2.y(view, true);
                }
            }
        }
    }

    public final void ud(boolean z, boolean z2) {
        boolean z3;
        a77 a77Var;
        btc btcVar;
        if (this.fragmentView != null && !this.I5) {
            int childCount = this.A0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof fl1) {
                        fl1 fl1Var = (fl1) childAt;
                        a77 messageObject = fl1Var.getMessageObject();
                        if (this.e8 != Integer.MAX_VALUE && messageObject != null && messageObject.e1() == this.e8 && fl1Var.U()) {
                            dtc dtcVar = fl1Var.J0;
                            if (!dtcVar.h0 && (dtcVar.e0 == 0 || (btcVar = dtcVar.d0) == null || btcVar.c())) {
                                dtcVar.e();
                                btc btcVar2 = dtcVar.d0;
                                btcVar2.v = 600L;
                                btcVar2.b = -1L;
                                btcVar2.c = -1L;
                                dtcVar.e0 = SystemClock.elapsedRealtime();
                                dtcVar.f0 = false;
                                dtcVar.a.invalidate();
                            }
                        }
                    }
                    if (childAt instanceof fc2) {
                        fc2 fc2Var = (fc2) childAt;
                        a77 messageObject2 = fc2Var.getMessageObject();
                        if (this.K8 != null && ((messageObject2.g4() || a77.K4(messageObject2.k)) && !messageObject2.S4() && MediaController.z().H(messageObject2))) {
                            ImageReceiver photoImage = fc2Var.getPhotoImage();
                            this.K8.setTranslationX(fc2Var.getX() + photoImage.L0);
                            this.K8.setTranslationY((this.A0.getY() + ((fc2Var.getY() + fc2Var.getPaddingTop()) + photoImage.M0)) - this.K8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.K8.getLayoutParams();
                            boolean g4 = messageObject2.g4();
                            sr1 sr1Var = this.K8;
                            if (g4) {
                                sr1Var.setTag(2131296593, null);
                                if (layoutParams.width != hl.c3(d8(), S7()) || layoutParams.height != hl.c3(d8(), S7())) {
                                    int c3 = hl.c3(d8(), S7());
                                    layoutParams.height = c3;
                                    layoutParams.width = c3;
                                    this.M8.setResizeMode(0);
                                    this.K8.setLayoutParams(layoutParams);
                                }
                                float c32 = (hl.c3(d8(), S7()) + (hl.x << 1)) / hl.c3(d8(), S7());
                                float c33 = fc2Var.getPhotoImage().N0 / hl.c3(d8(), S7());
                                if (this.K8.getScaleX() != c33) {
                                    this.K8.invalidate();
                                    this.fragmentView.invalidate();
                                }
                                this.K8.setPivotX(0.0f);
                                this.K8.setPivotY(0.0f);
                                this.K8.setScaleX(c33);
                                this.K8.setScaleY(c33);
                                this.N8.setScaleX(c32);
                                this.N8.setScaleY(c32);
                            } else {
                                sr1Var.setTag(2131296593, photoImage);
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
            if (z && this.K8 != null && (a77Var = MediaController.z().v0) != null && a77Var.T == 0) {
                if (!z3) {
                    if (this.B3 && a77.K4(a77Var.k)) {
                        MediaController.z().m(true, true, false, false);
                        return;
                    }
                    this.K8.setTranslationY((-hl.c3(d8(), S7())) - 100);
                    this.fragmentView.invalidate();
                    if (a77Var.g4() || a77.K4(a77Var.k)) {
                        if (!this.B3 && MediaController.z().I0 == null) {
                            if (z2) {
                                I(a77Var.e1(), 0, 0, 0, false, true);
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
                if (!a77Var.g4() && !this.O8) {
                    this.A0.invalidate();
                }
            }
        }
    }

    public final void v5() {
        int i;
        if (this.p1 != null) {
            float actionModeFactor = (1.0f - this.zd.e) * (1.0f - this.actionBar.getActionModeFactor());
            float S1 = hl.S1(0.95f, 1.0f, actionModeFactor);
            this.p1.setScaleX(S1);
            this.p1.setScaleY(S1);
            this.p1.setAlpha(actionModeFactor);
            sq1 sq1Var = this.p1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            sq1Var.setVisibility(i);
        }
    }

    public final void v6(View view) {
        w6(view, false);
    }

    public final float v7(fc2 fc2Var, float f) {
        int[] iArr = this.Zb;
        fc2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void v8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, fo1 fo1Var) {
        String str3;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            p7c.Q0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, strArr[0], str3, charSequence, z, fo1Var, new in1(this, (byte) 15)).p0 = false;
            L5(false);
            SharedPreferences sharedPreferences = ef7.s1(this.currentAccount).X3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                yd(true);
            }
        }
    }

    public final void v9() {
        if (!p5(this.a0.getSendButton())) {
            if (getMediaController().H(this.v5)) {
                getMediaController().m(true, true, false, false);
            }
            TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = new TLRPC.TL_messages_sendScheduledMessages();
            tL_messages_sendScheduledMessages.peer = getMessagesController().j1(this.l6);
            if (this.w5 != null) {
                for (int i = 0; i < this.w5.d.size(); i++) {
                    tL_messages_sendScheduledMessages.id.add(Integer.valueOf(((a77) this.w5.d.get(i)).e1()));
                }
            } else {
                tL_messages_sendScheduledMessages.id.add(Integer.valueOf(this.v5.e1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_sendScheduledMessages, new ql(this, tL_messages_sendScheduledMessages, (byte) 16));
        }
    }

    public final boolean va(fc2 fc2Var, a77 a77Var) {
        fc2 fc2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean l1;
        lm m;
        Bitmap m2;
        if (fc2Var == null) {
            int childCount = this.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof fc2) {
                    fc2Var2 = (fc2) childAt;
                    if (fc2Var2.getMessageObject().T(a77Var)) {
                        break;
                    }
                }
            }
        }
        fc2Var2 = fc2Var;
        if (a77.K4(a77Var.k)) {
            Db(a77Var, true);
        }
        if (a77.K4(a77Var.k) && !a77Var.D2(true) && qia.x0 && a77Var.B() && !ig3.B(a77.B0(a77Var.k)) && !a77Var.z0 && !a77Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            zc4 fileLoader = getFileLoader();
            TLRPC.Document F0 = a77Var.F0();
            fileLoader.getClass();
            zc4.K.c(new nv2(fileLoader, F0, a77Var, (byte) 27));
        }
        PhotoViewer.r0().T1(null, this, this.Da);
        a77 a77Var2 = MediaController.z().v0;
        if (fc2Var2 != null && a77Var2 != null && a77.K4(a77Var2.k)) {
            getFileLoader().d0(a77Var2.F0(), false);
            if (a77Var2.T(a77Var) && (m = fc2Var2.getPhotoImage().m()) != null && this.N8 != null && this.K8.getTag() != null && (m2 = m.m()) != null) {
                try {
                    Bitmap bitmap = this.N8.getBitmap(m2.getWidth(), m2.getHeight());
                    new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    ed4.g(th, true);
                }
            }
            MediaController.z().m(true, true, false, a77Var2.T(a77Var));
        }
        if (this.g4 == 1 && (a77.K4(a77Var.k) || a77Var.D == 1)) {
            PhotoViewer.r0().k4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.M6.size();
            for (int i2 = 0; i2 < size; i2++) {
                a77 a77Var3 = (a77) this.M6.get(i2);
                if (a77.K4(a77Var3.k) || a77Var3.D == 1) {
                    arrayList.add(0, a77Var3);
                }
            }
            l1 = PhotoViewer.r0().n1(arrayList, arrayList.indexOf(a77Var), this.l6, 0L, c(), this.fb);
        } else {
            PhotoViewer r0 = PhotoViewer.r0();
            if (a77Var.D != 0) {
                j = this.l6;
                j2 = this.d7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            l1 = r0.l1(a77Var, this, j, j2, j3, this.fb);
            if (!l1 && z) {
                getFileLoader().g(a77Var.F0());
            }
        }
        F7(false);
        MediaController.z().w0 = null;
        return l1;
    }

    public final void vb(View view, a77 a77Var, w79 w79Var, View view2, float f, float f2, k89 k89Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        k89 k89Var2;
        String str;
        TLRPC.Document e;
        a77 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        jf0 jf0Var;
        gza gzaVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!V7() && a77Var != null) {
            if (getMessagesController().x2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (k89Var != null && k89Var.a) {
                L5(true);
                if (view == null) {
                    jf0Var = K6(a77Var.e1(), true);
                } else {
                    jf0Var = view;
                }
                String str2 = "";
                if (z2) {
                    if (jf0Var != null) {
                        try {
                            jf0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    TLRPC.Message message2 = a77Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -x0b.b(a77Var).a;
                    TLRPC.ChatFull N0 = getMessagesController().N0(j);
                    if (N0 != null && !N0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
                        e31 b0 = e31.b0(this);
                        if (M0 != null) {
                            str2 = M0.title;
                        }
                        b0.Q(2131624223, 36, hl.T2(xd6.a0(null, null, 2131744681, str2))).k(true);
                        return;
                    }
                    c1b c1bVar = e1b.v(this.currentAccount, false).B;
                    if (c1bVar != null) {
                        c1bVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.l6;
                    if (N0 != null && !N0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    y3b y3bVar = new y3b(parentActivity, i3, j2, this, a77Var, arrayList, z6, false, 0L, this.Da);
                    a77Var.e1();
                    y3bVar.P1 = this;
                    y3bVar.Q1 = jf0Var;
                    y3bVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -x0b.b(a77Var).a;
                TLRPC.ChatFull N02 = getMessagesController().N0(j3);
                if (N02 != null && !N02.paid_reactions_available) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j3));
                    e31 b02 = e31.b0(this);
                    if (M02 != null) {
                        str2 = M02.title;
                    }
                    b02.Q(2131624223, 36, hl.T2(xd6.a0(null, null, 2131744681, str2))).k(true);
                    return;
                }
                c1b c0 = e1b.v(this.currentAccount, false).c0(a77Var, this, 1L, true, true, null);
                if (c0 != null && (jf0Var instanceof jf0)) {
                    if (this.pd == null) {
                        this.pd = new gza(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        gzaVar = null;
                    } else {
                        ViewParent parent = this.pd.getParent();
                        gza gzaVar2 = this.pd;
                        if (parent != layoutContainer) {
                            hl.C2(gzaVar2);
                            layoutContainer.addView(this.pd, rwe.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(gzaVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.pd.bringToFront();
                        }
                        gzaVar = this.pd;
                    }
                    gzaVar.setMessageCell((jf0) jf0Var);
                    c0.o = gzaVar;
                    gzaVar.J = false;
                    gzaVar.b(1.0f, null);
                    jf0Var.getLocationInWindow(new int[2]);
                    gzaVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (jf0Var instanceof fc2) {
                        i = ((fc2) jf0Var).W;
                    } else {
                        i = 0;
                    }
                    gzaVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = a77Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new io8((e) this, 24, true).show();
            } else {
                if (a77Var.w2() && k89Var != null) {
                    for (int i4 = 0; i4 < a77Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = a77Var.k.reactions.results.get(i4);
                        if (k89Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !gd2.V(chat) && !gd2.w(26, this.e)) {
                    ls2.u(null, 2131745311, e31.b0(this), 2131624007, 36);
                    return;
                }
                g89.b(false);
                int size = a77Var.y0().size();
                boolean G5 = a77Var.G5(k89Var, z2);
                int e1 = a77Var.e1();
                long c1 = a77Var.c1();
                ik6 ik6Var = this.P6;
                if (ik6Var.f(c1) != null && (b = ((v67) ik6Var.f(a77Var.c1())).b(9)) != null) {
                    e1 = b.e1();
                }
                int i5 = e1;
                if (G5) {
                    jf0 K6 = K6(i5, true);
                    if (!qia.s1 && K6 != null && k89Var != null && !getUserConfig().p() && size == 1) {
                        qia.B(true);
                        long j4 = k89Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(i7).r.get(k89Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = wl.e(i7, j4);
                        }
                        if (e != null) {
                            w21 q = e31.b0(this).q(e, xd6.M0(2131752175, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (w79Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        g89.d(this, w79Var, K6, view2, f, f2, k89Var, i8, i2);
                    }
                }
                if (G5 && k89Var != null && (str = k89Var.f) != null) {
                    hl.h2(xd6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(a77Var.y0());
                kba sendMessagesHelper = getSendMessagesHelper();
                if (G5) {
                    k89Var2 = k89Var;
                } else {
                    k89Var2 = null;
                }
                aq1 aq1Var = new aq1(this, z4, z, i5, G5, w79Var, f, f2, k89Var, a77Var);
                this.bd = aq1Var;
                sendMessagesHelper.r0(a77Var, arrayList2, k89Var2, z2, z3, this, aq1Var);
                if (z || z4) {
                    Xc(a77Var, true);
                    this.bd.run();
                }
                if (!z4) {
                    hl.e3(this.bd, 50L);
                }
            }
        }
    }

    public final void vc(k97 k97Var) {
        if (this.H5 == null) {
            return;
        }
        new j97(getParentActivity(), this.currentAccount, this.l6, k97Var, this, getResourceProvider(), 0, new il1(this, (byte) 7)).show();
    }

    public final void vd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.vd(boolean):void");
    }

    public final ni5 w4(float f, int i, int i2, boolean z) {
        long j;
        ni5 ni5Var = new ni5(getParentActivity(), i);
        ni5Var.q(true);
        ni5Var.h = hl.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        ni5Var.d = j;
        ni5Var.U = true;
        ni5Var.e = true;
        ni5Var.j(z);
        ni5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        ni5Var.v0 = hl.M(4.0f);
        ni5Var.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        ni5Var.l(this.L);
        FrameLayout.LayoutParams e = rwe.e(-1, 150, 55);
        qt1 qt1Var = this.m1;
        if (i2 >= 0) {
            qt1Var.addView(ni5Var, i2, e);
            return ni5Var;
        }
        qt1Var.addView(ni5Var, e);
        return ni5Var;
    }

    public final void w5() {
        boolean z;
        kr1 kr1Var;
        if (this.Ca != null) {
            return;
        }
        int i = 0;
        if (this.yd.e >= 1.0f && ((kr1Var = this.F1) == null || kr1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        eu8 eu8Var = this.m1.M;
        if (!z) {
            i = 4;
        }
        eu8Var.setVisibility(i);
    }

    public final void w6(View view, boolean z) {
        boolean z2;
        Mb(view);
        if (view != this.y1) {
            z2 = true;
        } else {
            z2 = false;
        }
        x6(z, z2, 0.2f);
    }

    public final void w7(boolean z) {
        int i;
        int i2;
        if (this.g4 == 7) {
            fh5 a = fh5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.K3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            eh5 b = a.b(this.d4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                lq7.f(a.a).k(lq7.I0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((a77) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        qu6 mediaDataController = getMediaDataController();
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

    public final void w8() {
        TLRPC.UserFull userFull;
        boolean z;
        if (getParentActivity() != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                if (gd2.j(chat) && !this.e.monoforum) {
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
                String M0 = xd6.M0(2131743489, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131743490, null);
                alertDialog$Builder.j(xd6.M0(2131743491, null), new gl1(this, (byte) 19));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                showDialog(idVar);
            } else if (!this.V4.isEmpty()) {
                ef7.s1(this.currentAccount).X3.edit().putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
                fd(0, true);
            }
        }
    }

    public final void w9(v67 v67Var, a77 a77Var, int i, int i2) {
        if (v67Var != null) {
            ArrayList arrayList = v67Var.d;
            if (!arrayList.isEmpty()) {
                kba.B(this.currentAccount).t((a77) arrayList.get(0), this, i, i2);
                return;
            }
        }
        kba.B(this.currentAccount).t(a77Var, this, i, i2);
    }

    public final void wa(boolean z) {
        zm5 zm5Var;
        int i;
        if (getParentActivity() != null && (zm5Var = this.parentLayout) != null && zm5Var.getLastFragment() == this && !this.V4.isEmpty()) {
            Bundle bundle = new Bundle();
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                bundle.putLong("chat_id", chat.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            cv1 cv1Var = new cv1(bundle);
            cv1Var.V4 = new ArrayList(this.V4);
            cv1Var.X4 = new HashMap(this.X4);
            int size = this.V4.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.V4.get(i2);
                a77 a77Var = (a77) this.X4.get(num);
                a77 a77Var2 = (a77) this.G6[0].get(num.intValue());
                if (a77Var == null) {
                    a77Var = a77Var2;
                } else if (a77Var2 != null) {
                    a77Var.z0 = a77Var2.z0;
                    a77Var.y0 = a77Var2.y0;
                }
                if (a77Var != null) {
                    cv1Var.X4.put(num, a77Var);
                    cv1Var.gd();
                }
            }
            cv1Var.d5 = this.d5;
            if (this.x4) {
                i = this.V4.size();
            } else {
                i = this.e5;
            }
            cv1Var.e5 = i;
            cv1Var.g5 = this.g5;
            cv1Var.t8 = this.t8;
            cv1Var.s8 = this.s8;
            cv1Var.p9 = new ss1(this, cv1Var);
            if (z) {
                presentFragmentAsPreview(cv1Var);
                o5();
                return;
            }
            presentFragment(cv1Var, false);
        }
    }

    public final void wb() {
        wz6[] wz6VarArr;
        fv1 fv1Var;
        ev1 ev1Var;
        nv1[] nv1VarArr;
        av1 av1Var = this.Da;
        if (av1Var != null) {
            av1Var.s();
        }
        mq1 mq1Var = this.y;
        if (mq1Var != null) {
            mq1Var.d();
        }
        mq1 mq1Var2 = this.x;
        if (mq1Var2 != null) {
            mq1Var2.d();
        }
        mq1 mq1Var3 = this.E;
        if (mq1Var3 != null) {
            mq1Var3.d();
        }
        pr1 pr1Var = this.a0;
        if (pr1Var != null) {
            pr1Var.updateColors();
        }
        g41 g41Var = this.Y1;
        if (g41Var != null) {
            g41Var.I0();
        }
        yq1 yq1Var = this.A0;
        if (yq1Var != null) {
            int childCount = yq1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof fc2) {
                    ((fc2) childAt).B0(0);
                } else if (childAt instanceof fl1) {
                    ((fl1) childAt).setInvalidateColors(true);
                }
            }
        }
        m8 m8Var = this.i9;
        if (m8Var != null && m8Var.getContentView() != null) {
            View contentView = this.i9.getContentView();
            int themedColor = getThemedColor(xrb.G8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        rh8 rh8Var = this.O2;
        if (rh8Var != null) {
            rh8Var.d();
        }
        qr1 qr1Var = this.b0;
        if (qr1Var != null && qr1Var.getEditView() != null) {
            for (nv1 nv1Var : this.b0.getEditView().a) {
                if (nv1Var != null) {
                    nv1Var.d();
                }
            }
        }
        r7 r7Var = this.j0;
        if (r7Var != null) {
            r7Var.V();
        }
        jr1 jr1Var = this.m2;
        if (jr1Var != null) {
            jr1Var.updateColors();
        }
        sq1 sq1Var = this.p1;
        if (sq1Var != null) {
            sq1Var.updateColors();
        }
        qt1 qt1Var = this.m1;
        if (qt1Var != null) {
            qt1Var.M();
            eu8 eu8Var = this.m1.M;
            if (eu8Var != null) {
                eu8Var.invalidate();
            }
        }
        zz1 zz1Var = this.b1;
        if (zz1Var != null) {
            jl0 jl0Var = zz1Var.s;
            if (jl0Var != null) {
                jl0Var.updateColors();
            }
            xrb.w0(null, xrb.d6, false);
            zz1Var.invalidate();
        }
        xib xibVar = this.s1;
        if (xibVar != null) {
            xibVar.updateColors();
        }
        sq1 sq1Var2 = this.p1;
        if (sq1Var2 != null && sq1Var2.getTimeItem() != null) {
            this.p1.getTimeItem().invalidate();
        }
        ha2 ha2Var = this.U;
        if (ha2Var != null) {
            ha2Var.updateColors();
        }
        yz1 yz1Var = this.y1;
        if (yz1Var != null) {
            for (wz6 wz6Var : yz1Var.e) {
                if (wz6Var != null && (ev1Var = (fv1Var = (fv1) wz6Var.b).b) != null) {
                    ev1Var.updateColors();
                    fv1Var.invalidate();
                }
            }
        }
        tr1 tr1Var = this.d1;
        if (tr1Var != null) {
            tr1Var.updateColors();
        }
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((jl0) it.next()).updateColors();
        }
        this.m1.invalidate();
        Iterator it2 = this.F.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void wc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.Qb == null) {
            is1 is1Var = new is1(this, this, getParentActivity(), this.currentAccount, this.Da);
            this.Qb = is1Var;
            is1Var.setPadding(hl.M(4.0f), hl.M(24.0f), hl.M(4.0f), hl.M(0.0f));
            this.Qb.setDelegate(new js1(this));
            this.Qb.setTop(true);
            int i2 = 0;
            this.Qb.setClipChildren(false);
            this.Qb.setClipToPadding(false);
            this.Qb.setVisibility(0);
            is1 is1Var2 = this.Qb;
            if (is1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745592;
            } else {
                i = 2131745591;
            }
            is1Var2.setHint(xd6.M0(i, null));
            this.m1.addView(this.Qb, rwe.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.Qb.m(null, null, true);
            this.Qb.setTranslationY(-hl.M(12.0f));
            this.Qb.setScaleY(0.4f);
            this.Qb.setScaleX(0.4f);
            this.Qb.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(v43.h).start();
            sd();
            is1 is1Var3 = this.Qb;
            float f = this.V9;
            bs1 bs1Var = this.D1;
            if (bs1Var != null) {
                i2 = bs1Var.getCurrentHeight();
            }
            is1Var3.setTranslationY(f + i2);
        }
    }

    public final void wd() {
        xd(false);
    }

    @Override
    public final boolean x() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final void x4(a77 a77Var, Integer num) {
        a77 a77Var2 = a77Var.C;
        if (a77Var2 != null) {
            int e1 = a77Var2.e1();
            SparseArray sparseArray = this.I6;
            ArrayList arrayList = (ArrayList) sparseArray.get(e1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(e1, arrayList);
            }
            int e12 = a77Var.e1();
            if (!arrayList.contains(Integer.valueOf(e12))) {
                arrayList.add(Integer.valueOf(e12));
            }
            if (num.intValue() != 0) {
                arrayList.remove(num);
            }
        }
    }

    public final void x5() {
        float f;
        tx1 tx1Var;
        float inputBubbleHeight = this.U.getInputBubbleHeight() + hl.M(15.0f) + s7(f5c.c) + this.w.d();
        pr1 pr1Var = this.a0;
        if (pr1Var != null && (tx1Var = pr1Var.n0) != null) {
            tx1Var.setTranslationY(-inputBubbleHeight);
        }
        hr1 hr1Var = this.X1;
        if (hr1Var != null) {
            if (hr1Var.g()) {
                f = hl.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            hr1Var.setTranslationY(f);
        }
    }

    public final void x6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        yz1 yz1Var;
        fc2 fc2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.b9;
        if (view instanceof fc2) {
            fc2 fc2Var2 = (fc2) view;
            fc2Var2.setInvalidatesParent(z3);
            if (z3) {
                hb(fc2Var2);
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
                dy9.d(new rl1(this, (byte) 1));
            }
        } else {
            float f3 = this.Z8;
            this.d9 = f3 / max;
            this.a9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new sm1(this, max, (byte) 0));
        if ((!z3 || z2) && (yz1Var = this.y1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(yz1Var, property, f2));
        }
        this.h9.playTogether(arrayList);
        this.h9.setInterpolator(v43.h);
        this.h9.setDuration(320L);
        View view2 = this.b9;
        if (view2 instanceof fc2) {
            fc2Var = (fc2) view2;
        } else {
            fc2Var = null;
        }
        this.h9.addListener(new qw(this, z3, fc2Var, (byte) 1));
        if (this.b9 != null && this.c9 <= 0.0f) {
            Mb(null);
        }
        this.h9.start();
    }

    public final void x7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.x7():void");
    }

    public final void x8() {
        if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 5) {
            if (!this.Uc) {
                this.Uc = true;
                ef7 messagesController = getMessagesController();
                long j = this.l6;
                rl1 rl1Var = new rl1(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_messages_reportNotSpam tL_messages_reportNotSpam = new TLRPC.TL_messages_reportNotSpam();
                TLRPC.InputPeer j1 = messagesController.j1(j);
                tL_messages_reportNotSpam.peer = j1;
                if (j1 instanceof TLRPC.TL_inputPeerEmpty) {
                    rl1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tL_messages_reportNotSpam, new za7(messagesController, j, rl1Var, (byte) 9));
                    return;
                }
            }
            return;
        }
        int i = 0;
        if (this.b2) {
            getMessagesController().b(0, 0, this.l6);
            h6();
            this.N3.j(23, this.l6, null);
            SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
            edit.putBoolean("dialog_bar_archived" + this.l6, false);
            edit.putBoolean("dialog_bar_block" + this.l6, false);
            edit.putBoolean("dialog_bar_report" + this.l6, false);
            edit.commit();
            yd(false);
            ls7 notificationsController = getNotificationsController();
            long j2 = this.l6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = ls7.p(j2, c, false);
            SharedPreferences.Editor remove = edit2.remove("notify2_" + p);
            remove.remove("custom_" + p);
            notificationsController.getMessagesStorage().G1(j2, 0L);
            TLRPC.Dialog dialog = (TLRPC.Dialog) notificationsController.getMessagesController().R.f(j2);
            if (dialog != null) {
                dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            }
            edit2.commit();
            notificationsController.getNotificationsController().c0(j2, c, true);
        } else if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 4) {
            TLRPC.ChatFull chatFull = this.s8;
            if (chatFull != null && chatFull.participants != null) {
                ik6 ik6Var = new ik6();
                while (true) {
                    int size = this.s8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.s8;
                    if (i < size) {
                        ik6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        ov5 ov5Var = new ov5(getParentActivity(), this.currentAccount, ik6Var, this.s8.id, this, this.Da);
                        ov5Var.f2 = new gl1(this, (byte) 23);
                        ov5Var.show();
                        return;
                    }
                }
            }
        } else if (this.a2.getTag() != null) {
            Rb(1, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.f.id);
            bundle.putBoolean("addContact", true);
            mu2 mu2Var = new mu2(bundle);
            mu2Var.P = new gl1(this, (byte) 24);
            presentFragment(mu2Var);
        }
    }

    public final void x9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, p pVar) {
        try {
            ik6 ik6Var = new ik6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new a77(this.currentAccount, tL_message, false, false));
            ik6Var.k(ig3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().O1().k.c(ik6Var, new lj1(ik6Var, pVar, (byte) 16), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void xa(long j) {
        int i;
        boolean z;
        dx9 dx9Var;
        if (j != d7()) {
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            jb();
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
                ex9 F1 = getMessagesController().F1();
                long c = c();
                ArrayList arrayList = F1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        dx9Var = (dx9) arrayList.get(i2);
                        if (dx9Var.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        dx9Var = null;
                        break;
                    }
                }
                if (dx9Var != null && !dx9Var.i) {
                    F1.f(c, null);
                }
            }
            M6();
            vd(true);
            sq1 sq1Var = this.p1;
            if (sq1Var != null) {
                sq1Var.n(true);
                this.p1.b();
            }
            l4c l4cVar = this.n0;
            if (l4cVar != null) {
                l4cVar.setCurrentTopic(j);
                l4c l4cVar2 = this.n0;
                if (this.j0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                l4cVar2.setMenuAvailable(z);
            }
            yd(true);
            Oc(true);
            D7(true);
            C7(true);
            pr1 pr1Var = this.a0;
            if (pr1Var != null) {
                pr1Var.N0(false);
                this.a0.y2(true);
            }
            G4(true, true);
            tu1 tu1Var = this.nd;
            if (tu1Var != null && this.actionBar.o0) {
                tu1Var.k(null);
            }
        }
    }

    public final void xb(TLRPC.Document document) {
        String V;
        if (document == null || (V = a77.V(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = V.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        iba b = iba.b(V, this.l6, this.F5, this.m4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = W6();
        kba.B(this.currentAccount).q0(b);
        D4();
    }

    public final void xc(a77 a77Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().E2(a77.B0(a77Var.k))) {
            TLRPC.Message message = a77Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = a77Var.B2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = a77Var.v;
                    if (a77Var.B2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = a77Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && qia.I <= 2 && !this.H9 && this.I9 <= this.a0.getTop() - hl.M(60.0f)) {
                    this.H9 = true;
                    SharedPreferences.Editor edit = ef7.e1().edit();
                    int i = qia.I + 1;
                    qia.I = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.G9 == null) {
                        us1 us1Var = new us1(this, this.Da, getParentActivity());
                        this.G9 = us1Var;
                        this.m1.addView(us1Var, rwe.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.G9.c();
                }
            }
        }
    }

    public final void xd(boolean z) {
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
                if (!gd2.e0(this.currentAccount, this.e) && !gd2.f0(this.currentAccount, this.f)) {
                    if (!jfc.B(this.f) && ((!i8() || this.x4) && p2)) {
                        mutate = getThemedDrawable("drawableMuteIcon");
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231949).mutate();
                    int i2 = xrb.H6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.R0 = mutate;
                    this.O0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null) {
                        drawable = this.p1.c(ig3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !jfc.D(user)) {
                            drawable = this.p1.c(ig3.c(this.f));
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
                        this.t1.d(xd6.M0(2131743496, null));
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
                            p7Var2.d(xd6.M0(2131748060, null));
                            this.t1.b(2131232420);
                        } else {
                            p7Var2.d(xd6.M0(2131748060, null));
                            this.t1.b(2131232374);
                        }
                    }
                }
                xc2 xc2Var = this.x1;
                if (xc2Var != null) {
                    xc2Var.e(this.l6, c(), null);
                }
            }
        }
    }

    @Override
    public final void y() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void y4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.y4():void");
    }

    public final void y5() {
        float d;
        boolean z;
        if (this.A0 != null) {
            if (this.ob && this.Ca == null) {
                d = hl.n;
            } else {
                d = this.w.d() + s7(f5c.c) + hl.M(16.0f) + this.ab + this.sd;
            }
            int i = (int) this.R9;
            j5c j5cVar = this.g2;
            if (j5cVar != null) {
                j5cVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            rq9 rq9Var = this.z0;
            if (!this.A0.W1 && this.yb == 0) {
                z = true;
            } else {
                z = false;
            }
            yq1 yq1Var = (yq1) rq9Var.b;
            int i2 = (int) d;
            int paddingTop = yq1Var.getPaddingTop();
            int paddingBottom = yq1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = yq1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = yq1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        hl.K(yq1Var, new zd(rq9Var, i3, (byte) 26));
                    }
                }
                yq1Var.setPadding(yq1Var.getPaddingLeft(), i, yq1Var.getPaddingRight(), i2);
            }
            vz1 vz1Var = this.c4;
            if (vz1Var != null) {
                RectF rectF = vz1Var.b;
                rectF.set(s7(f5c.b), i - this.I, 0.0f, d - this.ab);
                vz1Var.c.set(rectF.left, rectF.top, vz1Var.getMeasuredWidth() - rectF.right, vz1Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void y6(Runnable runnable) {
        lq7.f(this.currentAccount).d(runnable);
    }

    public final boolean y7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.o6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    a77 a77Var = (a77) sparseArrayArr[i].valueAt(i2);
                    if (a77Var != null && (message = a77Var.k) != null && message.noforwards) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void y8(Integer num, Boolean bool) {
        TLRPC.TL_forumTopic tL_forumTopic;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic2;
        cv1 cv1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic f;
        if (num.intValue() != c()) {
            this.md = false;
            yl1 yl1Var = this.Gc;
            if (yl1Var != null) {
                hl.r(yl1Var);
                this.Gc.run();
                this.Gc = null;
            }
            lv1 lv1Var = this.Jc;
            if (lv1Var != null && num.intValue() == 0) {
                lv1Var.b(0, 0L);
            }
            j5c j5cVar = this.g2;
            long intValue = num.intValue();
            ArrayList l = ef7.s1(j5cVar.e).h4.l(-j5cVar.f);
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
            if (message == null && tL_forumTopic != null && (f = getMessagesController().h4.f(-a(), tL_forumTopic.id)) != null) {
                message = f.topicStartMessage;
                tL_forumTopic2 = f;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null || num.intValue() == 0) {
                this.Pb = SystemClock.uptimeMillis();
                this.H7 = bool.booleanValue();
                if (num.intValue() == 0) {
                    mb(c());
                } else if (c() == 0) {
                    mb(num.intValue());
                } else {
                    this.F7 = -1;
                }
                getConnectionsManager().cancelRequestsForGuid(this.classGuid);
                getMessagesStorage().k(this.classGuid);
                this.classGuid = ConnectionsManager.generateClassGuid();
                jb();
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
                    arrayList.add(new a77(getCurrentAccount(), message, false, false));
                    cv1Var = this;
                    cv1Var.Nb(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                } else {
                    cv1Var = this;
                    cv1Var.r4 = null;
                    cv1Var.p4 = null;
                    cv1Var.m4 = null;
                    cv1Var.F5 = null;
                    cv1Var.A4 = 0;
                    cv1Var.B4 = 0;
                    cv1Var.C4 = 0;
                    cv1Var.s4 = 0L;
                    cv1Var.t4 = 0;
                    cv1Var.u4 = null;
                    cv1Var.x4 = false;
                    cv1Var.v4 = false;
                }
                lt1 lt1Var = cv1Var.D0;
                if (lt1Var != null) {
                    if (lt1Var.J >= 0 && !lt1Var.I()) {
                        lt1 lt1Var2 = cv1Var.D0;
                        lt1Var2.s(lt1Var2.J);
                    } else {
                        lt1 lt1Var3 = cv1Var.D0;
                        if (lt1Var3.J < 0 && lt1Var3.I()) {
                            cv1Var.D0.i(0);
                        }
                    }
                    cv1Var.D0.O();
                }
                cv1Var.M6();
                cv1Var.vd(true);
                cv1Var.p1.n(true);
                if (tL_forumTopic2 != null) {
                    cv1Var.Bd();
                } else {
                    cv1Var.p1.b();
                }
                cv1Var.g2.setCurrentTopic(cv1Var.c());
                cv1Var.yd(true);
                cv1Var.Oc(true);
                cv1Var.getMessagesController().X4(-cv1Var.a(), cv1Var.c());
                cv1Var.Ya();
                cv1Var.D7(true);
                cv1Var.C7(true);
                cv1Var.G4(true, true);
                if (cv1Var.a0 != null) {
                    if (!jfc.w(cv1Var.f)) {
                        cv1Var.a0.N0(false);
                    }
                    cv1Var.a0.y2(true);
                }
                if (tL_forumTopic2 != null) {
                    cv1Var.getMessagesController().h4.k(cv1Var.l6, tL_forumTopic2.id);
                    i = tL_forumTopic2.unread_reactions_count;
                } else {
                    i = 0;
                }
                cv1Var.A1 = i;
                if (tL_forumTopic2 != null) {
                    i2 = tL_forumTopic2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                cv1Var.B1 = i2;
                cv1Var.id(false);
                cv1Var.hd(false);
                cv1Var.zd();
                tu1 tu1Var = cv1Var.nd;
                if (tu1Var != null && cv1Var.actionBar.o0) {
                    tu1Var.k(null);
                }
                if (jfc.w(cv1Var.f)) {
                    cv1Var.getMediaDataController().L0(th7.a(cv1Var.l6, num.intValue()), true);
                }
            }
        }
    }

    public final void y9() {
        ef7 messagesController = getMessagesController();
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

    public final void ya(int i, boolean z) {
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && zm5Var.getLastFragment() == this) {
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
            cv1 cv1Var = new cv1(bundle);
            if (this.x4) {
                up4.a(cv1Var, th7.a(a(), c()));
            }
            cv1Var.p9 = new uq1(this);
            presentFragment(cv1Var, false);
        }
    }

    public final void yb(TLRPC.BotInlineResult botInlineResult, boolean z, int i, long j) {
        long j2;
        String str;
        hr1 hr1Var = this.X1;
        if (hr1Var == null) {
            return;
        }
        TLRPC.User user = hr1Var.getAdapter().x0;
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
        a77 a77Var = this.F5;
        a77 a77Var2 = this.m4;
        kba.R(i, j3, j, i7(), accountInstance, this.D5, a77Var, a77Var2, W6(), hashMap, botInlineResult, null, this, z);
        this.a0.setFieldText("");
        C7(false);
        getMediaDataController().w0(j2, false);
    }

    public final void yc(boolean z, boolean z2) {
        pr1 pr1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.H2 != null) && this.g4 == 0 && (pr1Var = this.a0) != null && pr1Var.getAudioVideoButtonContainer() != null && this.a0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                ni5 ni5Var = this.H2;
                if (ni5Var == null) {
                    int indexOfChild = this.m1.indexOfChild(this.U);
                    if (indexOfChild != -1) {
                        ni5Var = w4(310.0f, 3, indexOfChild + 1, false);
                        this.H2 = ni5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    ni5Var.f(true);
                    return;
                }
                if (this.a0.T2) {
                    if (z2) {
                        i = 2131749036;
                    } else {
                        i = 2131749038;
                    }
                    ni5Var.u(xd6.M0(i, null));
                } else {
                    ni5Var.u(xd6.M0(2131749037, null));
                }
                this.H2.y(this.a0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void yd(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv1.yd(boolean):void");
    }

    public final void z4(a77 a77Var, a77 a77Var2) {
        long D1 = a77Var.D1();
        if (D1 != 0) {
            ik6 ik6Var = this.O6;
            ArrayList arrayList = (ArrayList) ik6Var.f(D1);
            if (arrayList == null) {
                arrayList = se4.t(ik6Var, D1);
            }
            arrayList.add(a77Var);
            if (a77Var2 != null) {
                arrayList.remove(a77Var2);
            }
        }
    }

    public final void z5() {
        FrameLayout frameLayout = this.f1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.U.getInputBubbleHeight() + c + hl.M(9.0f)) * (-0.5f));
        }
    }

    public final void z6(Canvas canvas) {
        float f;
        r7 n7 = n7();
        if (n7 == null) {
            return;
        }
        View view = (View) n7.getParent();
        float x = this.actionBar.getX();
        l4c l4cVar = this.n0;
        if (l4cVar != null) {
            f = l4cVar.getProgress() * this.n0.getContentWidth();
        } else {
            f = 0.0f;
        }
        float x2 = (n7.getX() + (view.getX() + (x - f))) - this.n0.getX();
        float y = (n7.getY() + (view.getY() + this.actionBar.getY())) - this.n0.getY();
        Paint paint = this.Ob;
        if (paint == null) {
            paint = new Paint(1);
            this.Ob = paint;
        }
        paint.setColor(xrb.p1(this.n0.getProgress(), getThemedColor(xrb.d6)));
        canvas.drawCircle((n7.getWidth() / 2.0f) + x2, (n7.getHeight() / 2.0f) + y, hl.M(23.0f), this.Ob);
        canvas.save();
        canvas.translate(x2, y);
        n7.draw(canvas);
        canvas.restore();
    }

    public final boolean z7() {
        rt1 rt1Var = this.w9;
        if (rt1Var != null && rt1Var.w()) {
            return true;
        }
        return false;
    }

    public final void z8(Long l, Boolean bool) {
        int i;
        int i2;
        if (l.longValue() != c()) {
            this.Pb = SystemClock.uptimeMillis();
            this.H7 = bool.booleanValue();
            if (l.longValue() == 0) {
                mb(c());
            } else if (c() == 0) {
                mb(l.longValue());
            } else {
                this.F7 = -1;
            }
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            jb();
            this.x5 = null;
            this.M7 = 0;
            this.C7 = false;
            this.D7 = true;
            this.Z7 = true;
            this.a8 = 0;
            this.c8 = null;
            this.z6.clear();
            this.s4 = l.longValue();
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(-a(), l.longValue());
            if (l.longValue() != 0 && f != null) {
                int i3 = f.read_inbox_max_id;
                this.A4 = i3;
                this.B4 = f.read_outbox_max_id;
                this.C4 = Math.max(1, i3);
                getMessagesController().h4.k(this.l6, ig3.n(f.from_id));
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
            M6();
            vd(true);
            this.p1.n(true);
            this.p1.b();
            this.g2.setCurrentTopic(l.longValue());
            yd(true);
            Oc(true);
            getMessagesController().X4(-a(), c());
            E7(true);
            C7(true);
            pr1 pr1Var = this.a0;
            if (pr1Var != null) {
                pr1Var.N0(false);
                this.a0.y2(true);
            }
            G4(true, true);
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
            id(false);
            hd(false);
            zd();
            tu1 tu1Var = this.nd;
            if (tu1Var != null && this.actionBar.o0) {
                tu1Var.k(null);
            }
        }
    }

    public final void z9(int i, Boolean bool, TLRPC.WebPage webPage, TL_account.getWebPagePreview getwebpagepreview) {
        a77 a77Var;
        a77 a77Var2;
        if (this.ec != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.Y5 = webPage;
            String str = getwebpagepreview.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.Y5 = null;
                e77 e77Var = this.x5;
                if (e77Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.a0.getFieldText();
                    a77 a77Var3 = this.F5;
                    if (a77Var3 == this.m4) {
                        a77Var2 = null;
                    } else {
                        a77Var2 = a77Var3;
                    }
                    e77Var.e(i2, null, fieldText, a77Var2, this.D5, this.H5);
                }
                C6();
                return;
            }
            boolean z = webPage instanceof TLRPC.TL_webPagePending;
            if (z) {
                this.a6 = str;
            }
            if (this.h != null && z) {
                webPage.url = str;
            }
            e77 e77Var2 = this.x5;
            if (e77Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.a0.getFieldText();
                a77 a77Var4 = this.F5;
                if (a77Var4 == this.m4) {
                    a77Var = null;
                } else {
                    a77Var = a77Var4;
                }
                e77Var2.e(i3, null, fieldText2, a77Var, this.D5, this.H5);
            }
            fc(true, this.Y5, false);
            return;
        }
        this.Y5 = null;
        C6();
    }

    public final void za(TLRPC.Chat chat) {
        boolean z;
        ni5 ni5Var = this.K1;
        if (ni5Var != null && ni5Var.W) {
            ni5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ni5 ni5Var2 = this.L1;
        if (ni5Var2 != null && ni5Var2.W) {
            ni5Var2.f(true);
            z = true;
        }
        if (z) {
            hl.e3(new lj1(this, chat, (byte) 15), 200L);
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
            ir2 ir2Var = this.f0;
            if (ir2Var != null) {
                ir2Var.b(false);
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
            md(0, 0, -1);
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
        ub(chat, null);
        fd(0, true);
    }

    public final void zb(ClipData clipData, boolean z, int i) {
        int i2 = 0;
        if (this.H5 != null) {
            while (i2 < clipData.getItemCount()) {
                Uri uri = clipData.getItemAt(i2).getUri();
                if (uri != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(uri);
                    Eb(i, arrayList, z);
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
        Eb(i, arrayList2, z);
    }

    public final boolean zc(a77 a77Var) {
        if (this.g4 == 0 && a77Var != null && a77Var.a5()) {
            return true;
        }
        return false;
    }

    public final void zd() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        p7 p7Var = this.w0;
        if (p7Var != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && gd2.i(this.currentAccount, chat, this.r4) && (tL_forumTopic = this.r4) != null && !tL_forumTopic.closed) {
                i = 0;
            } else {
                i = 8;
            }
            p7Var.e(i);
        }
    }

    @Override
    public final void R() {
    }

    public void ja(boolean z) {
    }
}
