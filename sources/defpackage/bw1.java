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
public class bw1 extends e implements zr7, ll3, qg6, s42, l02, vn4, su5, sa4 {
    public static int Ed = 22;
    public static float Fd = 1.4f;
    public static int Gd = 10;
    public static Pattern Hd;
    public static Pattern Id;
    public static Pattern Jd;
    public static final int[] Kd = {ds7.x, ds7.y, ds7.z, ds7.A, ds7.Z, ds7.C0, ds7.t0, ds7.W0, ds7.e1, ds7.T1, ds7.F, ds7.s, ds7.U, ds7.E0, ds7.F0, ds7.C4, ds7.h3, ds7.s4, ds7.K};
    public static boolean Ld = false;
    public static final Rect Md = new Rect();
    public wr1 A0;
    public int A1;
    public ek5 A2;
    public boolean A3;
    public int A4;
    public n87 A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public boolean A9;
    public eg2 Aa;
    public int Ab;
    public long Ac;
    public final cn0 Ad;
    public yr1 B0;
    public int B1;
    public ek5 B2;
    public boolean B3;
    public int B4;
    public n87 B5;
    public int B6;
    public int B7;
    public boolean B8;
    public float B9;
    public zv1 Ba;
    public boolean Bb;
    public final in1 Bc;
    public final prf Bd;
    public zr1 C0;
    public t31 C1;
    public ek5 C2;
    public boolean C3;
    public int C4;
    public s87 C5;
    public int C6;
    public boolean C7;
    public String C8;
    public float C9;
    public bw1 Ca;
    public rz0 Cb;
    public int Cc;
    public cm8 Cd;
    public ku1 D0;
    public zs1 D1;
    public ek5 D2;
    public TLRPC.User D3;
    public um1 D4;
    public qv1 D5;
    public int D6;
    public boolean D7;
    public String D8;
    public VelocityTracker D9;
    public zv1 Da;
    public yc4 Db;
    public boolean Dc;
    public final Rect Dd;
    public lr1 E;
    public ss1 E0;
    public ks1 E1;
    public ld2 E2;
    public TLRPC.Chat E3;
    public final SparseArray E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public s87 E8;
    public boolean E9;
    public q02 Ea;
    public gea Eb;
    public Pattern Ec;
    public final ae9 F;
    public boolean F0;
    public is1 F1;
    public int F2;
    public ea9 F3;
    public final ArrayList F4;
    public s87 F5;
    public final ArrayList F6;
    public int F7;
    public s87 F8;
    public boolean F9;
    public final vd2 Fa;
    public boolean Fb;
    public s87 Fc;
    public final ae9 G;
    public ma6 G0;
    public byte G1;
    public int G2;
    public boolean G3;
    public int G4;
    public int G5;
    public final SparseArray[] G6;
    public int G7;
    public int G8;
    public tt1 G9;
    public TLRPC.TL_channels_sendAsPeers Ga;
    public int Gb;
    public xm1 Gc;
    public final us3 H;
    public TextView H0;
    public boolean H1;
    public ek5 H2;
    public boolean H3;
    public boolean H4;
    public s87 H5;
    public final SparseArray H6;
    public boolean H7;
    public boolean H8;
    public boolean H9;
    public TL_account.resolvedBusinessChatLinks Ha;
    public int Hb;
    public ArrayList Hc;
    public final int I;
    public cy0 I0;
    public pi5 I1;
    public ek5 I2;
    public String I3;
    public boolean I4;
    public boolean I5;
    public final SparseArray I6;
    public in1 I7;
    public boolean I8;
    public float I9;
    public boolean Ia;
    public boolean Ib;
    public final aj2 Ic;
    public final a35 J;
    public RadialProgressView J0;
    public pd J1;
    public ek5 J2;
    public String J3;
    public int J4;
    public boolean J5;
    public final HashMap J6;
    public String J7;
    public String J8;
    public gs1 J9;
    public boolean Ja;
    public boolean Jb;
    public final kw1 Jc;
    public final a35 K;
    public int K0;
    public ek5 K1;
    public zsc K2;
    public int K3;
    public final ArrayList K4;
    public boolean K5;
    public final SparseArray K6;
    public boolean K7;
    public qs1 K8;
    public ld2 K9;
    public float Ka;
    public zl6 Kb;
    public boolean Kc;
    public im0 L;
    public int L0;
    public ek5 L1;
    public View L2;
    public int L3;
    public final HashMap L4;
    public boolean L5;
    public final zl6 L6;
    public boolean L7;
    public ld2 L8;
    public lm4 L9;
    public final at0 La;
    public zl6 Lb;
    public boolean Lc;
    public im0 M;
    public int M0;
    public ek5 M1;
    public nt1 M2;
    public int M3;
    public s87 M4;
    public int M5;
    public final ArrayList M6;
    public int M7;
    public ux M8;
    public boolean M9;
    public final dt1 Ma;
    public boolean Mb;
    public boolean Mc;
    public final b35 N;
    public int N0;
    public ek5 N1;
    public y81 N2;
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
    public im0 O;
    public int O0;
    public ek5 O1;
    public lj8 O2;
    public mt1 O3;
    public int O4;
    public TLRPC.PhotoSize O5;
    public final zl6 O6;
    public int O7;
    public boolean O8;
    public ValueAnimator O9;
    public int Oa;
    public Paint Ob;
    public boolean Oc;
    public pd P;
    public Drawable P0;
    public ek5 P1;
    public boolean P2;
    public t31 P3;
    public final ArrayList P4;
    public TLRPC.PhotoSize P5;
    public final zl6 P6;
    public int P7;
    private Path P8;
    public ValueAnimator P9;
    public in1 Pa;
    public long Pb;
    public boolean Pc;
    public boolean Q;
    public Drawable Q0;
    public zt1 Q1;
    public final af0[] Q2;
    public boolean Q3;
    public in1 Q4;
    public TLObject Q5;
    public final int[] Q6;
    public int Q7;
    public final in1 Q8;
    public boolean Q9;
    public boolean Qa;
    public ht1 Qb;
    public boolean Qc;
    public FrameLayout R;
    public Drawable R0;
    public float R1;
    public final aw1[] R2;
    public int R3;
    public boolean R4;
    public int R5;
    public final int[] R6;
    public int R7;
    public final w25 R8;
    public float R9;
    public boolean Ra;
    public boolean Rb;
    public boolean Rc;
    public y81 S;
    public boolean S0;
    public TL_stories.TL_premium_boostsStatus S1;
    public final tra[] S2;
    public boolean S3;
    public boolean S4;
    public boolean S5;
    public final int[] S6;
    public int S7;
    public im0 S8;
    public float S9;
    public long Sa;
    public boolean Sb;
    public boolean Sc;
    public qs1 T;
    public int T0;
    public xh1 T1;
    public final pv1[] T2;
    public f54 T3;
    public boolean T4;
    public boolean T5;
    public final int[] T6;
    public boolean T7;
    public Bitmap T8;
    public int T9;
    public int Ta;
    public boolean Tb;
    public TextView Tc;
    public ob2 U;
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
    public lz V1;
    public int V2;
    public s87 V3;
    public ArrayList V4;
    public TLRPC.PhotoSize V5;
    public final boolean[] V6;
    public boolean V7;
    public Paint V8;
    public float V9;
    public ws1 Va;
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
    public ys1 Wa;
    public boolean Wb;
    public sy Wc;
    public FrameLayout X;
    public boolean X0;
    public fs1 X1;
    public boolean X2;
    public s87 X3;
    public HashMap X4;
    public int X5;
    public boolean X6;
    public boolean X7;
    public Paint X8;
    public float X9;
    public boolean Xa;
    public Boolean Xb;
    public int Xc;
    public final m1d Y;
    public ek5 Y0;
    public d51 Y1;
    public ImageView Y2;
    public s87 Y3;
    public final SparseArray Y4;
    public TLRPC.WebPage Y5;
    public boolean Y6;
    public boolean Y7;
    public final Paint Y8;
    public float Y9;
    public float Ya;
    public boolean Yb;
    public TLRPC.DraftMessage Yc;
    public k02 Z;
    public ek5 Z0;
    public k7 Z1;
    public RadialProgressView Z2;
    public gd Z3;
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
    public ns1 a0;
    public ek5 a1;
    public TextView a2;
    public ImageView a3;
    public ru a4;
    public final int[] a5;
    public String a6;
    public boolean a7;
    public int a8;
    public boolean a9;
    public TLRPC.Document aa;
    public int ab;
    public ld2 ac;
    public ValueAnimator ad;
    public boolean b;
    public os1 b0;
    public x02 b1;
    public boolean b2;
    public AnimatorSet b3;
    public ch7 b4;
    public int b5;
    public ov4 b6;
    public int b7;
    public boolean b8;
    public View b9;
    public boolean ba;
    public n17 bb;
    public ld2 bc;
    public zq1 bd;
    public boolean c;
    public gd c0;
    public boolean c1;
    public TextView c2;
    public FrameLayout c3;
    public t02 c4;
    public boolean c5;
    public TLRPC.ChatInvite c6;
    public int c7;
    public s87 c8;
    public float c9;
    public boolean ca;
    public ValueAnimator cb;
    public int cc;
    public boolean cd;
    public boolean d;
    public int d0;
    public rs1 d1;
    public TextView d2;
    public vs1 d3;
    public int d4;
    public int d5;
    public ho1 d6;
    public long d7;
    public s87 d8;
    public float d9;
    public long da;
    public float db;
    public boolean dc;
    public int dd;
    public TLRPC.Chat e;
    public p7 e0;
    public cw1 e1;
    public at1 e2;
    public TextView e3;
    public TL_account.TL_businessChatLink e4;
    public int e5;
    public final LongSparseIntArray e6;
    public boolean e7;
    public int e8;
    public Integer e9;
    public int ea;
    public lt1 eb;
    public int ec;
    public int ed;
    public TLRPC.User f;
    public os2 f0;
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
    public final ut1 fb;
    public HashMap fc;
    public int fd;
    public q6 g0;
    public LinearLayout g1;
    public i7c g2;
    public qs1 g3;
    public int g4;
    public boolean g5;
    public boolean g6;
    public final ArrayList g7;
    public boolean g8;
    public boolean g9;
    public int ga;
    public final au1 gb;
    public in1 gc;
    public int gd;
    public TLRPC.EncryptedChat h;
    public p7 h0;
    public nb2 h1;
    public v41 h2;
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
    public xq1 i1;
    public ma6 i2;
    public ImageView i3;
    public boolean i4;
    public final SparseIntArray i5;
    public boolean i6;
    public final Paint i7;
    public String i8;
    public m8 i9;
    public boolean ia;
    public final mq1 ib;
    public pd ic;
    public boolean id;
    public r7 j0;
    public m69 j1;
    public ImageView j2;
    public un j3;
    public String j4;
    public final SparseIntArray j5;
    public boolean j6;
    public final ColorMatrix j7;
    public Integer j8;
    public boolean j9;
    public boolean ja;
    public final rq1 jb;
    public int jc;
    public long jd;
    public r7 k0;
    public q51 k1;
    public kp0 k2;
    public un k3;
    public byte[] k4;
    public boolean k5;
    public boolean k6;
    public final q77 k7;
    public byte[] k8;
    public int k9;
    public boolean ka;
    public final kr1 kb;
    public int kc;
    public TLRPC.TL_messages_discussionMessage kd;
    public r7 l0;
    public yoc l1;
    public TextView l2;
    public un l3;
    public String l4;
    public boolean l5;
    public long l6;
    public final r77 l7;
    public int l8;
    public int l9;
    public t77 la;
    public final mv1 lb;
    public boolean lc;
    public TLRPC.messages_Messages ld;
    public r7 m0;
    public pu1 m1;
    public hs1 m2;
    public es1 m3;
    public s87 m4;
    public boolean m5;
    public Long m6;
    public long m7;
    public int m8;
    public a8[] m9;
    public float ma;
    public final in1 mb;
    public boolean mc;
    public boolean md;
    public boolean n;
    public k6c n0;
    public v92 n1;
    public FrameLayout n2;
    public ds1 n3;
    public s87 n4;
    public boolean n5;
    public int n6;
    public int n7;
    public lz n8;
    public a8 n9;
    public float na;
    public final in1 nb;
    public boolean nc;
    public sv1 nd;
    public p7 o0;
    public final ArrayList o1;
    public hs1 o2;
    public em1 o3;
    public boolean o4;
    public boolean o5;
    public final SparseArray[] o6;
    public int o7;
    public String o8;
    public final ls1 o9;
    public qe2 oa;
    public boolean ob;
    public int oc;
    public lv1 od;
    public r7 p0;
    public rr1 p1;
    public FrameLayout p2;
    public short p3;
    public ArrayList p4;
    public boolean p5;
    public final SparseArray[] p6;
    public final Matrix p7;
    public le2 p8;
    public lu1 p9;
    public Animator pa;
    public boolean pb;
    public int pc;
    public d1b pd;
    public q6 q0;
    public un q1;
    public TextView q2;
    public r q3;
    public s87 q4;
    public long q5;
    public final SparseArray[] q6;
    public LinearGradient q7;
    public boolean q8;
    public ts1 q9;
    public boolean qa;
    public long qb;
    public int qc;
    public boolean qd;
    public long r;
    public boolean r0;
    public oo1 r1;
    public kn4 r2;
    public View r3;
    public TLRPC.TL_forumTopic r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public boolean r8;
    public int r9;
    public boolean ra;
    public t00 rb;
    public CharacterStyle rc;
    public boolean rd;
    public final HashMap s;
    public RadialProgressView s0;
    public vkb s1;
    public s8b s2;
    public boolean s3;
    public long s4;
    public boolean s5;
    public int s6;
    public int s7;
    public TLRPC.ChatFull s8;
    public int s9;
    public bw1 sa;
    public boolean sb;
    public String sc;
    public float sd;
    public p7 t0;
    public p7 t1;
    public ek5 t2;
    public boolean t3;
    public int t4;
    public boolean t5;
    public int t6;
    public final Paint t7;
    public TLRPC.UserFull t8;
    public int t9;
    public float ta;
    public boolean tb;
    public j11 tc;
    public float td;
    public p7 u0;
    public p7 u1;
    public ek5 u2;
    public boolean u3;
    public TLRPC.Chat u4;
    public s87 u5;
    public int u6;
    public final Matrix u7;
    public cy8 u8;
    public boolean u9;
    public AnimatorSet ua;
    public boolean ub;
    public boolean uc;
    public final cn0 ud;
    public p7 v0;
    public p7 v1;
    public ek5 v2;
    public AnimatorSet v3;
    public boolean v4;
    public s87 v5;
    public int v6;
    public LinearGradient v7;
    public tx8 v8;
    public boolean v9;
    public final vs1 va;
    public s87 vb;
    public lz vc;
    public final cn0 vd;
    public final oy w;
    public p7 w0;
    public p7 w1;
    public boolean w2;
    public ValueAnimator w3;
    public boolean w4;
    public n87 w5;
    public int w6;
    public boolean w7;
    public final zl6 w8;
    public qu1 w9;
    public s69 wa;
    public boolean wb;
    public boolean wc;
    public final cn0 wd;
    public lr1 x;
    public ClippingImageView x0;
    public ee2 x1;
    public ek5 x2;
    public float x3;
    public boolean x4;
    public w87 x5;
    public int x6;
    public boolean x7;
    public String x8;
    public View x9;
    public mf2 xa;
    public boolean xb;
    public boolean xc;
    public final cn0 xd;
    public lr1 y;
    public etb y0;
    public w02 y1;
    public boolean y2;
    public boolean y3;
    public boolean y4;
    public db7 y5;
    public int y6;
    public byte y7;
    public long y8;
    public boolean y9;
    public u3a ya;
    public int yb;
    public final RectF yc;
    public final cn0 yd;
    public hf9 z0;
    public boolean z1;
    public ek5 z2;
    public boolean z3;
    public boolean z4;
    public s87 z5;
    public final ArrayList z6;
    public boolean z7;
    public String z8;
    public boolean z9;
    public boolean za;
    public int zb;
    public pd zc;
    public final cn0 zd;

    public bw1(Bundle bundle) {
        super(bundle);
        im0 im0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new oy(this, new in1(this, (byte) 4), (byte) 1);
        ae9 ae9Var = new ae9(0, false);
        this.F = ae9Var;
        ae9 ae9Var2 = new ae9(0, false);
        this.G = ae9Var2;
        this.Y = new m1d();
        this.K0 = wtb.Ji;
        this.T0 = -1;
        this.U0 = Collections.newSetFromMap(new WeakHashMap());
        this.V0 = Collections.newSetFromMap(new WeakHashMap());
        this.o1 = new ArrayList();
        this.Q2 = new af0[2];
        this.R2 = new aw1[2];
        this.S2 = new tra[2];
        this.T2 = new pv1[2];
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
        this.L6 = new zl6();
        this.M6 = new ArrayList();
        this.N6 = new SparseArray();
        this.O6 = new zl6();
        this.P6 = new zl6();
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
        this.k7 = new q77();
        this.l7 = new r77(0, false, false, new nd(this, (byte) 2));
        this.p7 = new Matrix();
        Paint paint = new Paint(1);
        this.t7 = paint;
        this.u7 = new Matrix();
        this.F7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.M(1.0f));
        this.Q7 = Integer.MAX_VALUE;
        this.R7 = -1;
        this.Z7 = true;
        this.e8 = Integer.MAX_VALUE;
        this.l8 = -1;
        this.m8 = -10000;
        this.w8 = new zl6();
        this.Q8 = new in1(this, (byte) 9);
        w25 w25Var = new w25();
        this.R8 = w25Var;
        this.S8 = new im0(w25Var, w25Var, w25Var);
        this.Y8 = new Paint(1);
        this.Z8 = 0.0f;
        this.c9 = 1.0f;
        this.d9 = 0.0f;
        this.j9 = true;
        this.o9 = new ls1(this);
        this.M9 = true;
        this.va = new vs1(this, (byte) 0);
        this.Fa = new vd2(this);
        this.La = new at0(this, (byte) 2);
        this.Ma = new dt1(this);
        this.Oa = -1;
        this.fb = new ut1(this);
        this.gb = new au1(this);
        this.ib = new mq1(this);
        this.jb = new rq1(this);
        this.kb = new kr1(this);
        this.lb = new mv1(this);
        this.mb = new in1(this, (byte) 14);
        this.nb = new in1(this, (byte) 17);
        this.zb = Integer.MIN_VALUE;
        this.Zb = new int[2];
        this.yc = new RectF();
        this.Bc = new in1(this, (byte) 18);
        this.Ic = new aj2((byte) 11);
        this.Jc = new Object();
        this.cd = false;
        j63 j63Var = j63.h;
        this.ud = new cn0(0, this, j63Var, 320L, false);
        this.vd = new cn0(1, this, j63Var, 520L, false);
        this.wd = new cn0(2, this, j63Var, 520L, false);
        this.xd = new cn0(3, this, j63Var, 320L, false);
        this.yd = new cn0(4, this, j63Var, 320L, false);
        this.zd = new cn0(5, this, j63Var, 320L, false);
        this.Ad = new cn0(6, this, j63Var, 320L, false);
        this.Bd = new prf(new in1(this, (byte) 21));
        this.Dd = new Rect();
        ?? obj = new Object();
        this.N = obj;
        if (Build.VERSION.SDK_INT >= 31 && lka.f()) {
            us3 us3Var = new us3(false);
            this.H = us3Var;
            this.I = Math.max(0, ol.M(48.0f) - Math.min(ol.n, ol.m));
            a35 a35Var = new a35(obj);
            this.K = a35Var;
            a35Var.d = us3Var;
            a35Var.e = -3;
            a35Var.f = obj;
            im0 im0Var2 = new im0(a35Var, a35Var, a35Var);
            this.M = im0Var2;
            im0Var2.k = true;
            if (fc6.e(262144)) {
                a35 a35Var2 = new a35(obj);
                this.J = a35Var2;
                a35Var2.d = us3Var;
                a35Var2.e = -2;
                a35Var2.f = obj;
                im0Var = new im0(a35Var2, a35Var2, a35Var2);
                this.L = im0Var;
                im0Var.k = true;
            } else {
                this.J = null;
                im0Var = this.M;
                this.L = im0Var;
            }
        } else {
            this.H = null;
            this.I = 0;
            this.J = null;
            this.K = null;
            im0Var = new im0(obj, obj, obj);
            this.L = im0Var;
            this.M = new im0(obj, obj, obj);
        }
        im0 im0Var3 = new im0(obj, obj, obj);
        this.O = im0Var3;
        im0Var3.g = ae9Var;
        im0Var.g = ae9Var;
        this.M.g = ae9Var;
        this.S8.g = new ae9(0, false);
        this.O.f = ae9Var2;
        this.L.f = ae9Var2;
        this.M.f = ae9Var2;
        this.S8.f = ae9Var2;
    }

    public static void E6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, of6.M0(2131746154, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, of6.M0(2131744905, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new ydc(ol.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(of6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new ydc(ol.o1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(of6.M0(2131748093, null));
            spannableStringBuilder3.setSpan(new ydc(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || ol.X0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(of6.M0(2131744076, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new psb(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(of6.M0(2131743530, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new psb(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, of6.M0(2131751701, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, of6.M0(2131750542, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, of6.M0(2131746051, null));
    }

    public static int K3(bw1 bw1Var) {
        return bw1Var.currentAccount;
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
            bda bdaVar = (bda) arrayList.get(i);
            String str = bdaVar.c;
            if (str == null) {
                if (bdaVar.a != null) {
                    try {
                        File r0 = ol.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(bdaVar.a);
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
                        ue4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair O0 = ol.O0(str2);
                ks6 ks6Var = new ks6(0, str2, ((Integer) O0.first).intValue(), bdaVar.o, 0, 0);
                ks6Var.m(O0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    ks6Var.a = charSequence;
                }
                arrayList2.add(ks6Var);
            }
        }
        return arrayList2;
    }

    public static CharSequence W6(s87 s87Var, n87 n87Var, int[] iArr) {
        if (s87Var != null) {
            String E1 = yg7.s1(s87Var.K1).E1(s87Var.k.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                return E1;
            }
            if (s87Var.S4() && !r8c.o(s87Var)) {
                return s87Var.i2();
            }
            CharSequence charSequence = s87Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (n87Var != null) {
                ArrayList arrayList = n87Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    s87 s87Var2 = (s87) arrayList.get(i);
                    CharSequence charSequence3 = s87Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = s87Var2.e1();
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

    public static SpannableStringBuilder Y6(long j, s87 s87Var, boolean z) {
        TLRPC.Chat M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long Z0 = s87Var.Z0();
            int i = s87Var.K1;
            if (j != Z0) {
                int i2 = (Z0 > 0L ? 1 : (Z0 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(Z0));
                    if (X1 != null) {
                        spannableStringBuilder.append((CharSequence) ix2.m(0, X1.first_name, X1.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (M0 = yg7.s1(i).M0(Long.valueOf(-Z0))) != null) {
                    spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                }
            }
        }
        String E1 = yg7.s1(s87Var.K1).E1(s87Var.k.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            spannableStringBuilder.append((CharSequence) E1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = s87Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(s87Var.v);
        return spannableStringBuilder;
    }

    public static FrameLayout Z5(Activity activity, rtb rtbVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(ol.M(48.0f));
        frameLayout.setPadding(ol.M(14.0f), ol.M(4.0f), ol.M(14.0f), ol.M(4.0f));
        xb xbVar = new xb(activity, (byte) 17);
        int i2 = 3;
        xbVar.setMaxLines(3);
        xbVar.setGravity(3);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        uub.X(xbVar, wtb.E8, rtbVar);
        xbVar.setTextSize(1, i);
        xbVar.setMaxWidth(ol.M(170.0f));
        xbVar.setText(charSequence);
        if (of6.a0) {
            i2 = 5;
        }
        frameLayout.addView(xbVar, sye.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static bw1 fa(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new bw1(bundle);
    }

    public static bw1 ga(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new bw1(bundle);
    }

    public final void A4(s87 s87Var, s87 s87Var2) {
        long D1 = s87Var.D1();
        if (D1 != 0) {
            zl6 zl6Var = this.O6;
            ArrayList arrayList = (ArrayList) zl6Var.f(D1);
            if (arrayList == null) {
                arrayList = ig4.s(zl6Var, D1);
            }
            arrayList.add(s87Var);
            if (s87Var2 != null) {
                arrayList.remove(s87Var2);
            }
        }
    }

    public final void A5() {
        FrameLayout frameLayout = this.f1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.U.getInputBubbleHeight() + c + ol.M(9.0f)) * (-0.5f));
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
        k6c k6cVar = this.n0;
        if (k6cVar != null) {
            f = k6cVar.getProgress() * this.n0.getContentWidth();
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
        canvas.drawCircle((o7.getWidth() / 2.0f) + x2, (o7.getHeight() / 2.0f) + y, ol.M(23.0f), this.Ob);
        canvas.save();
        canvas.translate(x2, y);
        o7.draw(canvas);
        canvas.restore();
    }

    public final boolean A7() {
        qu1 qu1Var = this.w9;
        if (qu1Var != null && qu1Var.w()) {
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
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(-a(), l.longValue());
            if (l.longValue() != 0 && f != null) {
                int i3 = f.read_inbox_max_id;
                this.A4 = i3;
                this.B4 = f.read_outbox_max_id;
                this.C4 = Math.max(1, i3);
                getMessagesController().h4.k(this.l6, uh3.n(f.from_id));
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
            Pc(true);
            getMessagesController().W4(-a(), c());
            F7(true);
            D7(true);
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.N0(false);
                this.a0.y2(true);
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
            sv1 sv1Var = this.nd;
            if (sv1Var != null && this.actionBar.o0) {
                sv1Var.k(null);
            }
        }
    }

    public final void A9(int i, Boolean bool, TLRPC.WebPage webPage, TL_account.getWebPagePreview getwebpagepreview) {
        s87 s87Var;
        s87 s87Var2;
        if (this.ec != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.Y5 = webPage;
            String str = getwebpagepreview.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.Y5 = null;
                w87 w87Var = this.x5;
                if (w87Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.a0.getFieldText();
                    s87 s87Var3 = this.F5;
                    if (s87Var3 == this.m4) {
                        s87Var2 = null;
                    } else {
                        s87Var2 = s87Var3;
                    }
                    w87Var.e(i2, null, fieldText, s87Var2, this.D5, this.H5);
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
            w87 w87Var2 = this.x5;
            if (w87Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.a0.getFieldText();
                s87 s87Var4 = this.F5;
                if (s87Var4 == this.m4) {
                    s87Var = null;
                } else {
                    s87Var = s87Var4;
                }
                w87Var2.e(i3, null, fieldText2, s87Var, this.D5, this.H5);
            }
            bc(true, this.Y5, false, true);
            return;
        }
        this.Y5 = null;
        D6();
    }

    public final void Aa(TLRPC.Chat chat) {
        boolean z;
        ek5 ek5Var = this.K1;
        if (ek5Var != null && ek5Var.W) {
            ek5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ek5 ek5Var2 = this.L1;
        if (ek5Var2 != null && ek5Var2.W) {
            ek5Var2.f(true);
            z = true;
        }
        if (z) {
            ol.e3(new kk1(this, chat, (byte) 15), 200L);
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
            os2 os2Var = this.f0;
            if (os2Var != null) {
                os2Var.b(false);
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
            Pc(false);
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

    public final boolean Ac(s87 s87Var) {
        if (this.g4 == 0 && s87Var != null && s87Var.a5()) {
            return true;
        }
        return false;
    }

    public final void Ad() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        p7 p7Var = this.w0;
        if (p7Var != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && ne2.i(this.currentAccount, chat, this.r4) && (tL_forumTopic = this.r4) != null && !tL_forumTopic.closed) {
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
        ce0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.l6, this.Ua, this.Ta);
    }

    public final void B5() {
        int i;
        float f = this.Ad.e;
        pi5 pi5Var = this.I1;
        int i2 = 8;
        if (pi5Var != null) {
            pi5Var.setAlpha(f);
            pi5 pi5Var2 = this.I1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            pi5Var2.setVisibility(i);
        }
        ru ruVar = this.a4;
        if (ruVar != null) {
            float f2 = 1.0f - f;
            ruVar.setAlpha(f2);
            ru ruVar2 = this.a4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            ruVar2.setVisibility(i2);
        }
    }

    public final void B6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        s87 s87Var = this.H5;
        if (s87Var != null && (message = s87Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final void B7() {
        zv3 editField;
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
        ns1 ns1Var = this.a0;
        if (ns1Var != null && (editField = ns1Var.getEditField()) != null) {
            if (this.a0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        qu1 qu1Var = this.w9;
        if (qu1Var != null) {
            qu1Var.e(true);
            SparseArray sparseArray = this.w9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        tt1 tt1Var = this.G9;
        if (tt1Var != null) {
            ol.r(tt1Var.I);
            tt1Var.a();
        }
        ns1 ns1Var2 = this.a0;
        if (ns1Var2 != null) {
            ns1Var2.b0 = false;
        }
        this.H9 = false;
        if (this.Qb != null) {
            J7();
        }
    }

    public final void B8(int i) {
        this.actionBar.setSubtitle(of6.G(i, "messages", new Object[0]));
    }

    public final void B9(CharSequence charSequence, yg7 yg7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        hec[] hecVarArr;
        if (this.X5 != 0) {
            getConnectionsManager().cancelRequest(this.X5, true);
            this.X5 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = ol.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (hecVarArr = (hec[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), hec.class)) != null && hecVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (hec hecVar : hecVarArr) {
                    arrayList.add(hecVar.getURL());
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
            ue4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                ol.d3(new ho1(this, (byte) 5));
                return;
            }
        }
        if (arrayList == null) {
            ol.d3(new ho1(this, (byte) 4));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && yg7Var.z2 == 2) {
            ol.d3(new hn1(this, yg7Var, charSequence, z));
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
            qo1 qo1Var = new qo1(this, i2, getwebpagepreview, (byte) 0);
            HashMap hashMap = this.fc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.fc = hashMap;
            }
            TLRPC.WebPage webPage2 = (TLRPC.WebPage) hashMap.get(getwebpagepreview.message);
            if (webPage2 != null) {
                qo1Var.a(Boolean.TRUE, webPage2);
                return;
            }
            p pVar = new p(this, getwebpagepreview, qo1Var, (byte) 6);
            if (this.X5 != 0) {
                getConnectionsManager().cancelRequest(this.X5, true);
            }
            this.X5 = getConnectionsManager().sendRequestTyped(getwebpagepreview, new pc((byte) 0), new gg2(this, pVar, (byte) 6));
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
        ek5 ek5Var = this.K1;
        if (ek5Var != null && ek5Var.W) {
            ek5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ek5 ek5Var2 = this.L1;
        if (ek5Var2 != null && ek5Var2.W) {
            ek5Var2.f(true);
            z = true;
        }
        if (z) {
            ol.e3(new im1(this, str, (byte) 1), 200L);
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
            os2 os2Var = this.f0;
            if (os2Var != null) {
                os2Var.b(false);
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
            Pc(false);
        }
        if ((this.s4 == 0 || this.x4 || (i = this.g4) == 3 || i == 8) && !lhc.B(this.f)) {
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
        gw6 mediaDataController = getMediaDataController();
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
                ada b = ada.b(str, this.l6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = X6();
                b.O = j;
                b.L = z2;
                b.Q = 0L;
                b.R = j7();
                b.T = this.y5;
                cda.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ada g = ada.g((TLRPC.User) obj, this.l6, null, null, null, null, z, i, 0);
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

    public final void Bc(float f) {
        View view = this.x9;
        if (view instanceof ld2) {
            ((ld2) view).setSlidingOffset(f);
        } else if (view instanceof em1) {
            ((em1) view).setWalletSlidingOffset(f);
        }
    }

    public final void Bd() {
        TLRPC.TL_forumTopic tL_forumTopic;
        rr1 rr1Var = this.p1;
        if (rr1Var != null && (tL_forumTopic = this.r4) != null) {
            rr1Var.setTitle(tL_forumTopic.title);
        }
        Cd();
    }

    @Override
    public final osa C() {
        return this.m1;
    }

    public final void C4(s87 s87Var, boolean z) {
        D4(s87Var, z, true);
    }

    public final void C5() {
        if (this.m1 == null) {
            return;
        }
        this.sd = K4(false);
        this.td = K4(true);
        this.U.setInputBubbleHeight(this.sd);
        ed();
        Oc();
        y5();
        v5();
        A5();
        z5();
    }

    public final k6c C6() {
        long c;
        boolean z;
        if (this.n0 == null && getParentActivity() != null && this.m1 != null) {
            k6c k6cVar = new k6c(getParentActivity(), this.currentAccount, a(), this.Da, new ct1(this));
            this.n0 = k6cVar;
            this.m1.addView(k6cVar, sye.c(-1.0f, -1));
        }
        k6c k6cVar2 = this.n0;
        if (k6cVar2 != null) {
            if (c8()) {
                c = e7();
            } else {
                c = c();
            }
            k6cVar2.setCurrentTopic(c);
            k6c k6cVar3 = this.n0;
            if (this.j0 != null) {
                z = true;
            } else {
                z = false;
            }
            k6cVar3.setMenuAvailable(z);
        }
        return this.n0;
    }

    public final void C7() {
        if (getUserConfig().p()) {
            b41.b0(this).c(of6.M0(2131754481, null)).j();
            getMessagesController().n0(true);
            ab(this.v5);
            cb(this.v5);
            return;
        }
        showDialog(new cq8((e) this, 3, true));
    }

    public final void C8(int i) {
        if (i != 0) {
            ol.d3(new vm1(this, i, (byte) 7));
        } else {
            this.actionBar.setSubtitle(of6.M0(2131747910, null));
        }
    }

    public final void C9(int i, s87 s87Var) {
        if (i == 1) {
            TLRPC.TL_contacts_acceptContact tL_contacts_acceptContact = new TLRPC.TL_contacts_acceptContact();
            tL_contacts_acceptContact.id = getMessagesController().q1(this.f);
            getConnectionsManager().sendRequest(tL_contacts_acceptContact, new zn1(this, (byte) 2));
            return;
        }
        ada g = ada.g(getUserConfig().f(), this.l6, s87Var, this.m4, null, null, true, 0, 0);
        g.K = X6();
        cda.B(this.currentAccount).q0(g);
        if (this.g4 == 0) {
            da(false);
        }
        D7(false);
    }

    public final void Ca(TLRPC.User user) {
        boolean z;
        ek5 ek5Var = this.K1;
        if (ek5Var != null && ek5Var.W) {
            ek5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ek5 ek5Var2 = this.L1;
        if (ek5Var2 != null && ek5Var2.W) {
            ek5Var2.f(true);
            z = true;
        }
        if (z) {
            ol.e3(new xo1(this, user, (byte) 1), 200L);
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
            os2 os2Var = this.f0;
            if (os2Var != null) {
                os2Var.b(false);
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
            Pc(false);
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
                ks6 ks6Var = (ks6) obj;
                ?? obj2 = new Object();
                if (!ks6Var.b && (str2 = ks6Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = ks6Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = ks6Var.c;
                obj2.f = ks6Var.g;
                obj2.p = ks6Var.d();
                obj2.o = ks6Var.b;
                obj2.q = ks6Var.i();
                obj2.z = ks6Var.m;
                obj2.A = ks6Var.P;
                CharSequence charSequence = ks6Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = ks6Var.n;
                obj2.j = ks6Var.r;
                obj2.h = ks6Var.x;
                obj2.k = ks6Var.s;
                obj2.r = ks6Var.L;
                obj2.x = ks6Var.c();
                arrayList2.add(obj2);
                ks6Var.e();
            }
            F6(((bda) arrayList2.get(0)).d, ((bda) arrayList2.get(0)).i);
            cda.W(getAccountInstance(), arrayList2, this.l6, this.F5, this.m4, null, this.D5, z2, true, null, null, z, i, 0, ((bda) arrayList2.get(0)).t, null, X6(), 0L, false, 0L, j7(), this.y5, null, false);
            E4();
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.setFieldText("");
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

    public final void Cc(s87 s87Var, boolean z) {
        TL_iv.RichMessage richMessage;
        if (s87Var != null && getParentActivity() != null) {
            mf2 mf2Var = this.xa;
            if (mf2Var != null && mf2Var.d()) {
                this.xa.setHiddenByScroll(true);
            }
            if (this.k0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.o0) {
                    aVar.r(true);
                    this.a0.P1();
                }
            }
            TLRPC.Message message = s87Var.k;
            if (message != null && (richMessage = message.rich_message) != null) {
                gm9 gm9Var = new gm9(richMessage);
                gm9Var.K = this;
                gm9Var.r = s87Var;
                presentFragment(gm9Var);
                return;
            }
            this.X1.getAdapter().g0 = false;
            this.a0.setVisibility(0);
            ac(true, null, s87Var, null, null, true, 0, null, false, 0L, null, true);
            Pc(false);
            if (!z) {
                Z4();
            } else {
                this.y5 = db7.b(s87Var.k.suggested_post);
            }
            this.a0.G1(false, false, true);
            gd(0, true);
            Gd(false);
            if (!z && !s87Var.r1 && !s87.a4(s87Var.k) && this.g4 != 9) {
                TLRPC.TL_messages_getMessageEditData tL_messages_getMessageEditData = new TLRPC.TL_messages_getMessageEditData();
                tL_messages_getMessageEditData.peer = getMessagesController().j1(this.l6);
                tL_messages_getMessageEditData.id = s87Var.e1();
                this.G5 = getConnectionsManager().sendRequest(tL_messages_getMessageEditData, new zn1(this, (byte) 1));
                return;
            }
            ns1 ns1Var = this.a0;
            dy1 dy1Var = ns1Var.u2;
            if (dy1Var != null) {
                dy1Var.setEnabled(true);
                ns1Var.u2.h(false);
            }
        }
    }

    public final void Cd() {
        rr1 rr1Var;
        rr1 rr1Var2;
        if (lhc.w(this.f) && (rr1Var2 = this.p1) != null) {
            rr1Var2.getAvatarImageView().setVisibility(0);
            this.p1.b();
        } else if (this.r4 != null && (rr1Var = this.p1) != null) {
            rr1Var.getAvatarImageView().setVisibility(0);
            jr4.q(this.p1.getAvatarImageView(), this.r4, true, true, this.Da);
        }
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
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
            cm8 cm8Var = this.Cd;
            if (cm8Var != null) {
                cm8Var.setAnimatedVisibility(this.wd.e);
            }
        } else {
            int i6 = 8;
            if (i == 3) {
                cn0 cn0Var = this.xd;
                float f3 = 1.0f - cn0Var.e;
                this.b1.setAlpha(f3);
                x02 x02Var = this.b1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                x02Var.setVisibility(i3);
                float f4 = 1.0f - cn0Var.e;
                i7c i7cVar = this.g2;
                if (i7cVar != null) {
                    i7cVar.setAlpha(f4);
                    i7c i7cVar2 = this.g2;
                    if (f4 <= 0.0f) {
                        i5 = 8;
                    }
                    i7cVar2.setVisibility(i5);
                }
            } else if (i == 4) {
                gd gdVar = this.Z3;
                cn0 cn0Var2 = this.yd;
                if (gdVar != null) {
                    float f5 = cn0Var2.e;
                    gdVar.setAlpha(f5);
                    gd gdVar2 = this.Z3;
                    if (f5 > 0.0f) {
                        i6 = 0;
                    }
                    gdVar2.setVisibility(i6);
                }
                if (cn0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                k02 k02Var = this.Z;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                k02Var.setVisibility(i2);
                x5();
                if (cn0Var2.e >= 1.0f) {
                    z2 = false;
                }
                wr1 wr1Var = this.A0;
                if (z2) {
                    i4 = 0;
                }
                wr1Var.setVisibility(i4);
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

    public final void D4(defpackage.s87 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.D4(s87, boolean, boolean):void");
    }

    public final void D5() {
        int i;
        bw1 bw1Var = this.Ca;
        if (bw1Var != null) {
            bw1Var.D5();
        }
        int M = ol.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ol.m + ((int) s7(ol.M(7.0f)));
        zs1 zs1Var = this.D1;
        if (zs1Var != null) {
            i = ol.M(zs1Var.F * 35.0f);
        } else {
            i = 0;
        }
        int M2 = ol.M(U6() * 43.0f) + M + i;
        int M3 = ol.M(60.0f) + ((int) this.w.d());
        ru ruVar = this.a4;
        if (ruVar != null) {
            ruVar.setPadding(0, M2, 0, M3);
        }
        pi5 pi5Var = this.I1;
        if (pi5Var != null) {
            pi5Var.e.setPadding(0, M2, 0, M3);
            pi5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        gd gdVar = this.Z3;
        if (gdVar != null) {
            k02 k02Var = (k02) gdVar.b;
            k02Var.setFadeZoneTop(M2);
            k02Var.setFadeZoneBottom(M3);
        }
        kn4 kn4Var = this.r2;
        if (kn4Var != null) {
            kn4Var.setTranslationY(M2);
        }
        s8b s8bVar = this.s2;
        if (s8bVar != null) {
            s8bVar.a.setTranslationY(((M2 - M3) / 2.0f) + ol.M(32.0f));
        }
    }

    public final void D6() {
        u87 u87Var;
        db7 db7Var = this.y5;
        if (db7Var != null) {
            fc(db7Var);
            return;
        }
        TLRPC.WebPage webPage = this.Y5;
        if (webPage != null) {
            bc(true, webPage, false, true);
            return;
        }
        qv1 qv1Var = this.D5;
        s87 s87Var = this.F5;
        if (qv1Var != null) {
            ec(s87Var, qv1Var);
        } else if (s87Var != null && s87Var != this.m4) {
            dc(s87Var);
        } else {
            w87 w87Var = this.x5;
            if (w87Var != null && (u87Var = w87Var.b) != null) {
                cc(u87Var.e);
                return;
            }
            s87 s87Var2 = this.H5;
            if (s87Var2 != null) {
                ac(true, null, s87Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                bc(false, null, true, true);
            }
        }
    }

    public final void D7(boolean z) {
        bc(false, null, false, z);
    }

    public final void D8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                tL_messages_getHistory.peer = getMessagesController().j1(this.l6);
                tL_messages_getHistory.offset_date = this.O7 + 86400;
                tL_messages_getHistory.limit = 1;
                getConnectionsManager().sendRequest(tL_messages_getHistory, new xl(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(of6.M0(2131747910, null));
        }
    }

    public final void D9() {
        this.Aa = null;
        this.A0.setOnInterceptTouchListener(null);
        Ib(this.m1, true);
        qg2.e(this.currentAccount).a.clear();
    }

    public final void Da(by5 by5Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) by5Var.F;
        ee2 ee2Var = new ee2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new m17(this, by5Var, (byte) 13), getResourceProvider());
        ee2Var.e(this.l6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(ee2Var.f);
        by5Var.y0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final kg2 Db(s87 s87Var) {
        if (s87Var != null && !s87Var.N3() && s87Var.k4() && s87Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(s87Var.e1(), this.l6);
            s87Var.I0 = true;
            if (s87Var.O3() || (!s87Var.f4() && !s87Var.R4())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(s87Var);
                bd(arrayList, true);
            }
            return new kg2(this, T, s87Var, (byte) 14);
        }
        return null;
    }

    public final void Dc() {
        lm4 lm4Var = this.L9;
        if (lm4Var != null && !lm4Var.c) {
            lm4Var.c(false);
            try {
                this.L9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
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
                i2 = ol.M(48.0f);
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
        if (ne2.T(this.e)) {
            arrayList.add(new un4(of6.M0(2131751569, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = of6.M0(2131751566, null);
                } else {
                    M0 = of6.M0(2131751567, null);
                }
            } else {
                M0 = of6.M0(2131751568, null);
            }
            arrayList.add(new un4(of6.a0(null, null, 2131751565, M0), new ho1(this, (byte) 2)));
            arrayList.add(new un4(of6.M0(2131751564, null), new ho1(this, (byte) 3)));
        }
        if (this.f == null) {
            arrayList.add(new un4(of6.M0(2131751574, null)));
            arrayList.add(new un4(of6.M0(2131751573, null), 0.0f, 255.0f, new cn("", (byte) 6)));
            arrayList.add(new un4(of6.M0(2131751572, null), 1.0f, 10.0f, new s20(this)));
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
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.Y1(null, null, null);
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
        this.y1.setTranslationX((1.0f - f) * ol.M(80.0f));
        this.y1.setAlpha(f);
        w02 w02Var = this.y1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        w02Var.setVisibility(i);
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
                    this.v3.addListener(new ar1(this, (byte) 5));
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

    public final ce2 E8(Context context) {
        ee2 ee2Var = new ee2(context, this.currentAccount, this.j0.getPopupLayout().getSwipeBack(), false, new tr1(this), getResourceProvider());
        this.x1 = ee2Var;
        ee2Var.e(this.l6, c(), null);
        return this.x1.f;
    }

    public final void E9() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = yg7.s1(this.currentAccount).X3;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = d21.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    fm1 fm1Var = new fm1(this, (byte) 10);
                    fm1 fm1Var2 = new fm1(this, (byte) 11);
                    Pattern pattern = qj.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String w2 = ol.w2(null, 2131624038);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new fj((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(cmb.e(ol.M(320.0f), ol.M(127.17949f), w2)));
                    frameLayout.addView(view, sye.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.W = frameLayout;
                    pdVar.P0 = 0.3974359f;
                    pdVar.S = of6.M0(2131749327, null);
                    pdVar.U = ol.T2(of6.M0(2131749328, null));
                    alertDialog$Builder.j(of6.M0(2131749329, null), fm1Var);
                    alertDialog$Builder.g(of6.M0(2131752562, null), fm1Var2);
                    showDialog(pdVar);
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
                showDialog(new nq2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new bw1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.p1.e(true, false);
                return;
            }
            e f0 = os0.f0(this.currentAccount, j);
            if (f0 != null) {
                presentFragment(f0);
                return;
            }
            Bundle k = my6.k(j, "user_id");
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

    public final gn1 Eb(s87 s87Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (s87Var != null && !s87Var.N3() && s87Var.k4()) {
            TLRPC.Message message = s87Var.k;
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
                        getMessagesController().w3(this.l6, i2, s87Var.k.random_id);
                        return null;
                    }
                    getMessagesController().x3(this.l6, s87Var.e1(), null, i2, 0L, z2);
                    return null;
                }
                return new gn1(this, s87Var, (byte) 7);
            }
        }
        return null;
    }

    public final void Ec() {
        long j;
        lz lzVar = this.n8;
        if (lzVar != null) {
            ol.r(lzVar);
        }
        lz lzVar2 = new lz(this, (byte) 5);
        this.n8 = lzVar2;
        if (this.i8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        ol.e3(lzVar2, j);
    }

    public final void Ed() {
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
    public final boolean F() {
        return false;
    }

    public final void F4(s87 s87Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
        String M0 = of6.M0(2131689472, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        alertDialog$Builder.j(of6.M0(2131747545, null), null);
        if (s87Var.D == 3) {
            pdVar.U = of6.M0(2131747896, null);
        } else {
            pdVar.U = of6.a0("NoHandleAppInstalled", null, 2131747923, s87Var.F0().mime_type);
        }
        showDialog(pdVar);
    }

    public final void F5() {
        bw1 bw1Var = this.Ca;
        if (bw1Var != null) {
            bw1Var.F5();
        }
        float f = 0.0f;
        if (!this.ob) {
            f = ol.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float s7 = s7(ol.M(7.0f)) + f;
        if (this.g2 != null) {
            s7 += t7(e7c.a);
        }
        if (this.D1 != null) {
            s7 += ol.M(35.0f) * this.D1.F;
        }
        this.Z.setFadeZoneTop((int) ((U6() * ol.M(43.0f)) + s7));
    }

    public final void F6(CharSequence charSequence, ArrayList arrayList) {
        if (this.H5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            s87 s87Var = this.H5;
            if (!isEmpty) {
                s87Var.y1 = charSequence;
                s87Var.z1 = arrayList;
            } else if (s87Var.F3()) {
                s87 s87Var2 = this.H5;
                s87Var2.y1 = "";
                s87Var2.z1 = new ArrayList();
            } else {
                ns1 ns1Var = this.a0;
                if (ns1Var != null) {
                    this.H5.y1 = ns1Var.getFieldText();
                    s87 s87Var3 = this.H5;
                    if (s87Var3.y1 == null && !TextUtils.isEmpty(s87Var3.k.message)) {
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
                    this.w3.addUpdateListener(new rm1(this, (byte) 0));
                    this.w3.addListener(new ar1(this, (byte) 7));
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
        if (yg7.s1(this.currentAccount).p2(this.l6, c(), null)) {
            yd(true);
            ol.e3(new aq1(this, (byte) 4), 150L);
            this.j0.U(null, null);
            if (getParentActivity() != null) {
                b41.z(this, 4, 0, this.Da).j();
                return;
            }
            return;
        }
        View view = this.t1.j;
        if (view instanceof a8) {
            ((a8) view).b();
        }
    }

    public final void F9(TLRPC.TL_game tL_game, s87 s87Var, String str, long j) {
        oc(tL_game, s87Var, str, false, j);
        SharedPreferences.Editor edit = yg7.s1(this.currentAccount).X3.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Fa(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = cda.q(1, str);
            PhotoViewer.r0().T1(null, this, this.Da);
            ArrayList arrayList = new ArrayList();
            ks6 ks6Var = new ks6(0, str, 0, true, 0, 0);
            ks6Var.a = charSequence;
            arrayList.add(ks6Var);
            if (PhotoViewer.r0().V0()) {
                PhotoViewer.r0().z(false, false);
            }
            PhotoViewer.r0().o1(arrayList, 0, 0, false, new vt1(this, q, arrayList), this);
            return;
        }
        F6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.l6;
        s87 s87Var = this.F5;
        s87 s87Var2 = this.m4;
        cda.a0(0, 0, j, 0L, 0L, j7(), accountInstance, this.D5, s87Var, s87Var2, this.H5, this.y5, X6(), null, null, str, null, null, null, null, true, false, false);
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
                    ue4.g(e, true);
                }
            }
            if (!d21.b) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(uri);
                arrayList4 = arrayList5;
            } else {
                String T0 = ol.T0(uri);
                if (T0 == null) {
                    String uri3 = uri.toString();
                    String p = MediaController.p(-1L, uri, "file");
                    if (p == null) {
                        Ub();
                    } else {
                        str = uri3;
                        T0 = p;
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
        cda.U(i, this.l6, 0L, 0L, 0L, getAccountInstance(), this.D5, null, this.F5, this.m4, this.H5, null, null, X6(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        D7(false);
    }

    public final void Fc(int i) {
        int i2;
        boolean z;
        if (!this.ob && (i2 = i - this.D0.K) >= 0) {
            ArrayList arrayList = this.M6;
            if (i2 < arrayList.size()) {
                s87 s87Var = (s87) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.o6;
                if (sparseArrayArr[0].get(s87Var.e1(), null) == null && sparseArrayArr[1].get(s87Var.e1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (s87) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (s87) sparseArrayArr[1].valueAt(i4));
                }
                lc9 lc9Var = this.A0;
                ?? obj = new Object();
                obj.d = this;
                obj.b = z;
                obj.c = sparseArray;
                if (!lc9Var.c2) {
                    lc9Var.l2 = new int[2];
                    lc9Var.v1(lc9Var, true);
                    lc9Var.g2 = obj;
                    lc9Var.c2 = true;
                    lc9Var.f2 = i;
                    lc9Var.e2 = i;
                }
            }
        }
    }

    public final void Fd(qic qicVar) {
        int i;
        int i2;
        wr1 wr1Var = this.A0;
        if (wr1Var != null) {
            if (!this.R4 && this.c8 != null) {
                int childCount = wr1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i3);
                    if (childAt instanceof ld2) {
                        s87 messageObject = ((ld2) childAt).getMessageObject();
                        s87 s87Var = this.c8;
                        if (messageObject == s87Var) {
                            ArrayList arrayList = this.M6;
                            if (arrayList.indexOf(s87Var) >= 0) {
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
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.A0.getChildAt(i4);
                if (childAt2 instanceof ld2) {
                    ld2 ld2Var = (ld2) childAt2;
                    s87 messageObject2 = ld2Var.getMessageObject();
                    if (((Boolean) qicVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        ld2Var.z3(messageObject2, ld2Var.getCurrentMessagesGroup(), ld2Var.K2(), ld2Var.L2(), ld2Var.C2(), ld2Var.G2());
                        ku1 ku1Var = this.D0;
                        this.A0.getClass();
                        ku1Var.L(RecyclerView.S(ld2Var));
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
            cm8 cm8Var = this.Cd;
            if (cm8Var != null) {
                this.m1.removeView(cm8Var);
                this.Cd = null;
            }
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.o1();
            }
        }
    }

    public final void G4() {
        long j;
        qe2 qe2Var = this.oa;
        if (qe2Var != null) {
            if (this.x4) {
                if (qe2Var.I != null) {
                    if (getParentLayout() != null) {
                        ce0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.r4, this.l6, this.Ua, this.Ta);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.oa.I;
                    long j2 = this.l6;
                    int i = this.Ta;
                    int i2 = this.Ua;
                    if (getParentLayout() != null) {
                        ce0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.oa.a);
                    bundle.putInt("dialog_filter_id", this.oa.b);
                    bundle.putBoolean("pulled", true);
                    bw1 h = jr4.h(this, -this.l6, this.oa.I, 0, bundle);
                    h.qa = true;
                    Ld = true;
                    presentFragment(h, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = qe2Var.H;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                B4();
                qe2 qe2Var2 = this.oa;
                TLRPC.Chat chat3 = qe2Var2.H;
                long j4 = qe2Var2.a0;
                int i3 = qe2Var2.a;
                int i4 = qe2Var2.b;
                if (getParentLayout() != null) {
                    ce0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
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
                yg7.s1(this.currentAccount).X3.edit().remove("diditem" + this.oa.a0).apply();
                bw1 bw1Var = new bw1(bundle2);
                ArrayList arrayList = this.Ub;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.Ub;
                    bw1Var.Ub = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                bw1Var.qa = true;
                Ld = true;
                presentFragment(bw1Var, true);
            }
        }
    }

    public final void G5() {
        if (this.b1 != null) {
            this.b1.setPadding(ol.M(7.0f) + ((int) ((1.0f - U6()) * (1.0f - this.yd.e) * n7())), ol.M(7.0f), ol.M(7.0f), ol.M(7.0f));
        }
    }

    public final void G6() {
        CharSequence charSequence;
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            charSequence = ns1Var.getFieldText();
        } else {
            charSequence = null;
        }
        F6(charSequence, null);
    }

    public final void G7(boolean z) {
        if (!z) {
            ek5 ek5Var = this.B2;
            if (ek5Var != null) {
                ek5Var.f(true);
            }
            ek5 ek5Var2 = this.v2;
            if (ek5Var2 != null) {
                ek5Var2.f(true);
            }
            ek5 ek5Var3 = this.x2;
            if (ek5Var3 != null) {
                ek5Var3.f(true);
            }
        }
        ek5 ek5Var4 = this.A2;
        if (ek5Var4 != null) {
            ek5Var4.f(true);
        }
        ek5 ek5Var5 = this.z2;
        if (ek5Var5 != null) {
            ek5Var5.f(true);
        }
        ek5 ek5Var6 = this.I2;
        if (ek5Var6 != null) {
            ek5Var6.f(true);
        }
        ek5 ek5Var7 = this.J2;
        if (ek5Var7 != null) {
            ek5Var7.f(true);
        }
        ek5 ek5Var8 = this.C2;
        if (ek5Var8 != null) {
            ek5Var8.f(true);
        }
        ek5 ek5Var9 = this.D2;
        if (ek5Var9 != null) {
            ek5Var9.f(true);
        }
        zsc zscVar = this.K2;
        if (zscVar != null) {
            zscVar.f(true);
        }
        ek5 ek5Var10 = this.Y0;
        if (ek5Var10 != null) {
            ek5Var10.f(true);
        }
        ek5 ek5Var11 = this.a1;
        if (ek5Var11 != null) {
            ek5Var11.f(true);
        }
        ek5 ek5Var12 = this.Z0;
        if (ek5Var12 != null) {
            ek5Var12.f(true);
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

    public final void Gb(s87 s87Var, ld2 ld2Var, int i, boolean z) {
        boolean z2;
        n87 u7 = u7(s87Var);
        boolean z3 = false;
        if (u7 != null) {
            ArrayList arrayList = u7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.o6[i].indexOfKey(((s87) arrayList.get(i2)).e1()) < 0) {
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
        ld2Var.setDrawSelectionBackground(z2);
        if (u7 == null) {
            z3 = true;
        }
        ld2Var.o3(true, z3, z);
    }

    public final void Gc() {
        ol.e0(this.A0, new sa((byte) 2, this, R7()));
    }

    public final void Gd(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.Gd(boolean):void");
    }

    public final void H4(boolean z, boolean z2) {
        long j;
        TLRPC.DraftMessage T;
        Long l;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j2;
        s87 s87Var;
        TLRPC.TL_forumTopic f;
        TLRPC.Message message2;
        s87 s87Var2;
        String str;
        int Y;
        TLRPC.SuggestedPost suggestedPost;
        long j3;
        int i;
        long j4;
        Paint.FontMetricsInt fontMetricsInt;
        om omVar;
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
                    if (ne2.p0(this.e)) {
                        if (this.s4 == 0 && ne2.A(this.currentAccount, this.e, 24)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                qv1 qv1Var = null;
                qv1 qv1Var2 = null;
                qv1Var = null;
                qv1Var = null;
                qv1Var = null;
                if (U7()) {
                    zl6 zl6Var = (zl6) getMediaDataController().u1.f(this.l6);
                    if (zl6Var != null && zl6Var.m() > 0) {
                        pair = new Pair(Long.valueOf(zl6Var.j(0)), zl6Var.n(0));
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
                    gw6 mediaDataController = getMediaDataController();
                    long j7 = this.l6;
                    if (this.g4 == 3) {
                        j = 0;
                    } else {
                        j = this.s4;
                    }
                    T = mediaDataController.T(j7, j);
                    l = null;
                }
                ns1 ns1Var = this.a0;
                if (T != null) {
                    richMessage = T.rich_message;
                } else {
                    richMessage = null;
                }
                ns1Var.setRichDraftPreview(richMessage);
                bw6 U = gw6.d0(this.currentAccount).U(this.l6, c());
                if (T != null && (inputReplyTo = T.reply_to) != null && inputReplyTo.reply_to_msg_id != 0) {
                    gw6 mediaDataController2 = getMediaDataController();
                    long j8 = this.l6;
                    if (l != null) {
                        j5 = l.longValue();
                    } else {
                        j5 = this.s4;
                    }
                    zl6 zl6Var2 = (zl6) mediaDataController2.v1.f(j8);
                    if (zl6Var2 == null) {
                        message3 = null;
                    } else {
                        message3 = (TLRPC.Message) zl6Var2.f(j5);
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
                    ns1 ns1Var2 = this.a0;
                    ns1Var2.M3 = null;
                    ns1Var2.N3 = !T.no_webpage;
                    boolean isEmpty = T.entities.isEmpty();
                    ?? r11 = T.message;
                    if (!isEmpty) {
                        r11 = SpannableStringBuilder.valueOf(r11);
                        Collections.sort(T.entities, gw6.g2);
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
                                            psb psbVar = new psb(obj, 0);
                                            int i5 = messageEntity.offset;
                                            gw6.f(psbVar, i5, messageEntity.length + i5, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                            ?? obj2 = new Object();
                                            obj2.a |= 2;
                                            psb psbVar2 = new psb(obj2, 0);
                                            int i6 = messageEntity.offset;
                                            gw6.f(psbVar2, i6, messageEntity.length + i6, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                            ?? obj3 = new Object();
                                            obj3.a |= i;
                                            psb psbVar3 = new psb(obj3, 0);
                                            int i7 = messageEntity.offset;
                                            gw6.f(psbVar3, i7, messageEntity.length + i7, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                            ?? obj4 = new Object();
                                            obj4.a |= 16;
                                            psb psbVar4 = new psb(obj4, 0);
                                            int i8 = messageEntity.offset;
                                            gw6.f(psbVar4, i8, messageEntity.length + i8, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                            hec hecVar = new hec(messageEntity.url, null);
                                            int i9 = messageEntity.offset;
                                            r11.setSpan(hecVar, i9, messageEntity.length + i9, 33);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                            ?? obj5 = new Object();
                                            obj5.a |= 256;
                                            psb psbVar5 = new psb(obj5, 0);
                                            int i10 = messageEntity.offset;
                                            gw6.f(psbVar5, i10, messageEntity.length + i10, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
                                            int i11 = messageEntity.offset;
                                            a79.e(r11, i11, messageEntity.length + i11, messageEntity.collapsed);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                            try {
                                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                                            } catch (Exception e) {
                                                ue4.g(e, false);
                                                fontMetricsInt = null;
                                            }
                                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                            if (tL_messageEntityCustomEmoji.document != null) {
                                                omVar = new om(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                            } else {
                                                omVar = new om(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                            }
                                            int i12 = messageEntity.offset;
                                            r11.setSpan(omVar, i12, messageEntity.length + i12, 33);
                                        }
                                    } else {
                                        ?? obj6 = new Object();
                                        obj6.a |= 4;
                                        psb psbVar6 = new psb(obj6, 0);
                                        int i13 = messageEntity.offset;
                                        gw6.f(psbVar6, i13, messageEntity.length + i13, r11, true);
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
                            iec iecVar = new iec(String.valueOf(j4), 3, null);
                            int i14 = messageEntity.offset;
                            r11.setSpan(iecVar, i14, messageEntity.length + i14, 33);
                            i4++;
                            i3 = i;
                            j6 = j3;
                        }
                    }
                    j2 = j6;
                    this.a0.Q1(r11, true);
                    if (getArguments().getBoolean("hasUrl", false)) {
                        this.a0.setSelection(T.message.indexOf(10) + 1);
                        ol.e3(new aq1(this, (byte) 1), 700L);
                    }
                    this.a0.setEffectId(T.effect);
                    if (T != null && (suggestedPost = T.suggested_post) != null) {
                        db7 b = db7.b(suggestedPost);
                        this.y5 = b;
                        fc(b);
                    }
                    s87Var = this.F5;
                    if (s87Var != null || this.m4 == s87Var) {
                        if (message == null && ((s87Var2 = this.m4) == null || s87Var2.e1() != message.id)) {
                            s87 s87Var3 = new s87(this.currentAccount, message, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.F5 = s87Var3;
                            TLRPC.InputReplyTo inputReplyTo2 = T.reply_to;
                            if (inputReplyTo2 != null) {
                                int i15 = inputReplyTo2.flags;
                                if ((i15 & 4) != 0 || inputReplyTo2.quote_rich != null) {
                                    ArrayList<TL_iv.RichText> arrayList = inputReplyTo2.quote_rich;
                                    int i16 = -1;
                                    if (arrayList != null) {
                                        int i17 = inputReplyTo2.quote_offset;
                                        if (!arrayList.isEmpty()) {
                                            s87.B0(s87Var3.k);
                                            ?? obj7 = new Object();
                                            obj7.a = s87Var3;
                                            obj7.b = -1;
                                            obj7.c = -1;
                                            obj7.d = -1;
                                            obj7.m = true;
                                            obj7.e(i17, arrayList);
                                            qv1Var2 = obj7;
                                        }
                                        this.D5 = qv1Var2;
                                    } else {
                                        String str2 = inputReplyTo2.quote_text;
                                        if ((i15 & 16) != 0) {
                                            i16 = inputReplyTo2.quote_offset;
                                        }
                                        TLRPC.Message message4 = s87Var3.k;
                                        if (message4 != null && (str = message4.message) != null && str2 != null && (Y = s87.Y(i16, str, str2)) >= 0) {
                                            s87.B0(s87Var3.k);
                                            qv1Var = new qv1(Y, str2.length() + Y, s87Var3);
                                        }
                                        this.D5 = qv1Var;
                                    }
                                }
                            }
                            h5(false);
                            qv1 qv1Var3 = this.D5;
                            s87 s87Var4 = this.F5;
                            if (qv1Var3 != null) {
                                ec(s87Var4, qv1Var3);
                            } else {
                                dc(s87Var4);
                            }
                            Pc(false);
                            return;
                        } else if (l == null && l.longValue() != j2 && this.e != null && (f = getMessagesController().h4.f(this.e.id, l.longValue())) != null && (message2 = f.topicStartMessage) != null) {
                            s87 s87Var5 = new s87(this.currentAccount, message2, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.F5 = s87Var5;
                            s87Var5.j1 = f;
                            dc(s87Var5);
                            Pc(false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                j2 = 0;
                if (T != null) {
                    db7 b2 = db7.b(suggestedPost);
                    this.y5 = b2;
                    fc(b2);
                }
                s87Var = this.F5;
                if (s87Var != null) {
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
        zs1 zs1Var = this.D1;
        if (zs1Var != null) {
            zs1Var.setTranslationY(f);
            f += ol.M(35.0f) * this.D1.F;
        }
        ks1 ks1Var = this.E1;
        if (ks1Var != null) {
            ks1Var.setTranslationY(f);
        }
        float U6 = (U6() * ol.M(43.0f)) + f;
        i7c i7cVar = this.g2;
        e7c e7cVar = e7c.a;
        if (i7cVar != null) {
            i7cVar.setSideMenuBackgroundMarginTop((U6() * s7(ol.M(7.0f))) + U6);
            float t7 = t7(e7cVar);
            float a = ure.a(this.yd.e);
            float U62 = U6();
            U6 += ure.a(Math.min(yze.a(ure.a(a), 0.0f, 1.0f), yze.a(ure.a(U62), 0.0f, 1.0f))) * t7;
        }
        x02 x02Var = this.b1;
        if (x02Var != null) {
            x02Var.setTranslationY((U6 - ol.M(5.0f)) - (U6() * t7(e7cVar)));
        }
    }

    public final void H6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.s8 != null && !ne2.r0(chat) && !this.e.creator) {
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
        em1 em1Var = this.o3;
        if (em1Var != null && em1Var.getTag() != null) {
            this.o3.setTag(null);
            em1 em1Var2 = this.o3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new nm1(this, em1Var2, (byte) 1));
            ofFloat.addListener(new v5(this, em1Var2, (byte) 7));
            ofFloat.setDuration(150L);
            this.Vb = ofFloat;
            ofFloat.start();
        }
    }

    public final void H8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        cda.B(this.currentAccount).t0(tL_document, str, this.l6, this.F5, this.m4, null, this.D5, null, z, i, 0, false, obj, X6(), 0L, j7(), this.y5);
    }

    public final void H9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.l6;
        zv1 zv1Var = this.Da;
        int i4 = nb2.M;
        ky0 ky0Var = new ky0(1, (rtb) zv1Var, (Context) parentActivity, false);
        ky0Var.I(wtb.h5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624078, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ol.M(80.0f);
        int i5 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i5, zv1Var));
        qub M2 = uub.M(i5);
        imageView.setBackground(K);
        uub.j(imageView, K, M2, null, zv1Var);
        linearLayout.addView((View) imageView, sye.t(80, 80, 1, 0, 16, 0, 16));
        boolean L3 = yg7.s1(i3).L3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        int i6 = wtb.j5;
        uub.X(textView, i6, zv1Var);
        textView.setTextSize(1, 20.0f);
        if (L3) {
            i = 2131746752;
        } else {
            i = 2131746753;
        }
        textView.setText(of6.M0(i, null));
        linearLayout.addView(textView, sye.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        uub.X(textView2, i6, zv1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = lhc.k(yg7.s1(i3).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (L3) {
            i2 = 2131746750;
        } else {
            i2 = 2131746751;
        }
        cn9.r(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, sye.t(-1, -2, 1, 12, 9, 12, 19));
        if (!L3) {
            tp8 tp8Var = new tp8(zv1Var, parentActivity, true);
            tp8Var.setOnClickListener(new yg(ky0Var, (byte) 4));
            tp8Var.c(of6.M0(2131746754, null), false, false);
            linearLayout.addView(tp8Var, sye.t(-1, 48, 1, 0, 0, 0, 4));
        }
        ky0Var.N = linearLayout;
        ky0Var.show();
    }

    public final void Ha(long j, boolean z) {
        if (this.g2 != null && lhc.w(this.f)) {
            this.g2.setAllTopicsHidden(true);
        }
        this.e6.put(j, 1);
        i6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 0, new mo1(this, j, z), new uo0(this, j, (byte) 2));
        this.D0.J(false);
    }

    public final void Hb(TLRPC.ChatTheme chatTheme) {
        boolean z;
        boolean z2;
        if (this.Da != null && this.Ba == null) {
            zub c = zub.c(chatTheme);
            qg2 e = qg2.e(this.currentAccount);
            e.q(this.l6, zub.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                h14 g = e.g(c);
                if (g == null) {
                    g = new h14(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.k();
                    g.m(this.currentAccount);
                }
                h14 h14Var = g;
                zv1 zv1Var = this.Da;
                TLRPC.WallPaper wallPaper = zv1Var.g;
                if (this.h6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zv1Var.q(h14Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                fm1 fm1Var = new fm1(this, (byte) 20);
                String str = c.b;
                if (c.b()) {
                    fm1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    h14 h14Var2 = (h14) e.e.get(str);
                    if (h14Var2 != null) {
                        h14Var2.k();
                        fm1Var.onComplete(h14Var2);
                    } else {
                        fm1Var.onComplete(null);
                    }
                } else {
                    e.o(new og2(c, fm1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.l6);
            zv1 zv1Var2 = this.Da;
            h14 h14Var3 = zv1Var2.f;
            if (this.h6 != 0) {
                z = true;
            } else {
                z = false;
            }
            zv1Var2.q(h14Var3, c2, z, null, false);
        }
    }

    public final void Hc(boolean z) {
        if (!getMessagesController().p2(this.l6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.l6, c(), true);
                return;
            }
            ky0 C = qj.C(this.l6, c(), this.Da, this);
            boolean X7 = X7();
            C.g0 = X7;
            C.h = X7;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.l6, c(), false);
        if (!z) {
            b41.z(this, 4, 0, this.Da).j();
        }
    }

    @Override
    public final void I(final ks6 ks6Var, final okc okcVar, final boolean z, final int i, final boolean z2, long j) {
        if (ks6Var == null) {
            return;
        }
        this.vd.a(false, true);
        s87 s87Var = this.H5;
        if (s87Var != null && s87Var.p5() && !ne2.z(this.currentAccount, 24, s87.B0(this.H5.k))) {
            db7 db7Var = this.y5;
            if (db7Var == null) {
                db7Var = db7.b(this.H5.k.suggested_post);
            }
            if (!b3b.R(this.currentAccount, db7Var.a)) {
                wc(db7Var);
                return;
            }
        }
        if (okcVar != null && okcVar.s) {
            in1 in1Var = new in1(this, (byte) 16);
            this.I7 = in1Var;
            ol.e3(in1Var, 3000L);
        }
        F6(ks6Var.a, ks6Var.n);
        qj.Y(this.currentAccount, a(), 1, new pic() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                bw1 bw1Var = bw1.this;
                s87 s87Var2 = bw1Var.H5;
                ks6 ks6Var2 = ks6Var;
                okc okcVar2 = okcVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (s87Var2 != null && s87Var2.p5()) {
                    db7 db7Var2 = bw1Var.y5;
                    if (db7Var2 == null) {
                        db7Var2 = db7.b(bw1Var.H5.k.suggested_post);
                    }
                    db7 db7Var3 = db7Var2;
                    if (ks6Var2.b) {
                        k5 accountInstance = bw1Var.getAccountInstance();
                        String str = ks6Var2.I;
                        String str2 = ks6Var2.g;
                        TLRPC.Photo photo = ks6Var2.e;
                        long j2 = bw1Var.l6;
                        s87 s87Var3 = bw1Var.H5;
                        s87 s87Var4 = bw1Var.m4;
                        qv1 qv1Var = bw1Var.D5;
                        ArrayList arrayList = ks6Var2.n;
                        int i3 = ks6Var2.x;
                        boolean z5 = ks6Var2.M;
                        CharSequence charSequence = ks6Var2.a;
                        cda.a0(i3, i2, j2, ks6Var2.y, l.longValue(), bw1Var.j7(), accountInstance, qv1Var, s87Var3, s87Var4, null, db7Var3, bw1Var.X6(), okcVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (ks6Var2.h != null) {
                        cda.Y(bw1Var.getAccountInstance(), ks6Var2.h, ks6Var2.c, null, bw1Var.l6, bw1Var.H5, bw1Var.m4, bw1Var.D5, ks6Var2.n, ks6Var2.r, null, ks6Var2.x, null, okcVar2, z3, i2, z4, ks6Var2.a, bw1Var.X6(), ks6Var2.y, l.longValue(), bw1Var.j7(), db7Var3);
                    } else if (ks6Var2.I != null) {
                        cda.Y(bw1Var.getAccountInstance(), ks6Var2.I, ks6Var2.c, null, bw1Var.l6, bw1Var.H5, bw1Var.m4, bw1Var.D5, ks6Var2.n, ks6Var2.r, null, ks6Var2.x, null, okcVar2, z3, i2, z4, ks6Var2.a, bw1Var.X6(), ks6Var2.y, l.longValue(), bw1Var.j7(), db7Var3);
                    }
                } else if (ks6Var2.b) {
                    k5 accountInstance2 = bw1Var.getAccountInstance();
                    String str3 = ks6Var2.I;
                    String str4 = ks6Var2.g;
                    TLRPC.Photo photo2 = ks6Var2.e;
                    long j3 = bw1Var.l6;
                    s87 s87Var5 = bw1Var.F5;
                    s87 s87Var6 = bw1Var.m4;
                    qv1 qv1Var2 = bw1Var.D5;
                    ArrayList arrayList2 = ks6Var2.n;
                    int i4 = ks6Var2.x;
                    s87 s87Var7 = bw1Var.H5;
                    boolean z6 = ks6Var2.M;
                    CharSequence charSequence2 = ks6Var2.a;
                    cda.a0(i4, i2, j3, ks6Var2.y, l.longValue(), bw1Var.j7(), accountInstance2, qv1Var2, s87Var5, s87Var6, s87Var7, bw1Var.y5, bw1Var.X6(), okcVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (ks6Var2.h != null) {
                    cda.Y(bw1Var.getAccountInstance(), ks6Var2.h, ks6Var2.c, null, bw1Var.l6, bw1Var.F5, bw1Var.m4, bw1Var.D5, ks6Var2.n, ks6Var2.r, null, ks6Var2.x, bw1Var.H5, okcVar2, z3, i2, z4, ks6Var2.a, bw1Var.X6(), ks6Var2.y, l.longValue(), bw1Var.j7(), bw1Var.y5);
                } else if (ks6Var2.I != null) {
                    cda.Y(bw1Var.getAccountInstance(), ks6Var2.I, ks6Var2.c, null, bw1Var.l6, bw1Var.F5, bw1Var.m4, bw1Var.D5, ks6Var2.n, ks6Var2.r, null, ks6Var2.x, bw1Var.H5, okcVar2, z3, i2, z4, ks6Var2.a, bw1Var.X6(), ks6Var2.y, l.longValue(), bw1Var.j7(), bw1Var.y5);
                }
                bw1Var.E4();
            }
        }, j);
    }

    public final boolean I4() {
        if (!ne2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!lhc.w(user) || !user.bot_forum_sidebar) {
                if (!lhc.w(this.f) && !ne2.a(this.e)) {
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
        s87 s87Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.N6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            zl6 zl6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= size) {
                    break;
                }
                s87 s87Var2 = (s87) sparseArray.valueAt(i3);
                if (s87Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(s87Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = s87Var2.C.k.fwd_from) != null && s87.B1(messageFwdHeader.saved_from_peer) == this.l6 && (i = s87Var2.C.k.fwd_from.channel_post) != 0 && (s87Var = (s87) this.G6[i2].get(i)) != null && (messageReplies = s87Var.k.replies) != null) {
                        messageReplies.replies++;
                        s87Var.k1 = true;
                        TLRPC.Message message = s87Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (s87.B1(s87Var.k.replies.recent_repliers.get(i4)) == s87.B1(peer)) {
                                s87Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        s87Var.k.replies.recent_repliers.add(i2, peer);
                        if (!s87Var2.N3()) {
                            s87Var.k.replies.max_id = s87Var2.e1();
                        }
                        oj7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int e1 = s87Var.e1();
                        TLRPC.MessageReplies messageReplies2 = s87Var.k.replies;
                        messagesStorage.a.c(new jh7(messagesStorage, e1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (s87Var.z2()) {
                            n87 n87Var = (n87) this.P6.f(s87Var.c1());
                            if (n87Var != null) {
                                ArrayList arrayList4 = n87Var.d;
                                if (zl6Var == null) {
                                    zl6Var = new zl6();
                                }
                                zl6Var.k(n87Var.a, n87Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((s87) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.D0 != null && (indexOf = arrayList.indexOf(s87Var)) >= 0) {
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
                if (zl6Var != null) {
                    int m = zl6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        n87 n87Var2 = (n87) zl6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((s87) z00.g(1, n87Var2.d));
                        if (indexOf2 >= 0) {
                            ku1 ku1Var = this.D0;
                            if (!ku1Var.O) {
                                ku1Var.m(indexOf2 + ku1Var.K, n87Var2.d.size());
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

    public final void I6(defpackage.s87 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.I6(s87, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final boolean I7(boolean z) {
        nt1 nt1Var;
        nt1 nt1Var2 = this.M2;
        if (nt1Var2 == null || nt1Var2.getTag() != null) {
            return false;
        }
        x02 x02Var = this.b1;
        if (x02Var != null && (nt1Var = this.M2) != null) {
            x02Var.j(nt1Var, false, z);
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
        om omVar;
        TLRPC.User user;
        char c;
        qs1 qs1Var;
        qs1 qs1Var2;
        if (i != 0) {
            o57 adapter = this.X1.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.X1.getAdapter().J(i2);
            int i3 = this.X1.getAdapter().Y;
            int i4 = this.X1.getAdapter().Z;
            if (this.X1.getAdapter().G != null && i2 == 1) {
                this.a0.y1(i3, i4, this.X1.getAdapter().G + "@" + ne2.K(this.e, false) + " ", false);
            } else if (this.X1.getAdapter().G != null && i2 == 0) {
                this.a0.y1(i3, i4, z00.k(new StringBuilder(), this.X1.getAdapter().G, " "), false);
            } else if (J instanceof j69) {
                if (!getUserConfig().p()) {
                    showDialog(new cq8(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                j69 j69Var = (j69) J;
                qj.X(this.currentAccount, this.l6, Math.max(1, j69Var.a()), new y0(this, j69Var, (byte) 17));
            } else {
                o87 o87Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.g4 != 0 || !q5(view)) {
                        if (view instanceof n8b) {
                            o87Var = ((n8b) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        qj.X(this.currentAccount, a(), 1, new fv0(this, tL_document, s87.U(tL_document), this.X1.getAdapter().L(i2), o87Var, (byte) 4));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.C3 && (qs1Var2 = this.g3) != null && qs1Var2.getVisibility() == 0) {
                        vb(chat, null);
                        return;
                    }
                    String K = ne2.K(chat, false);
                    if (K != null) {
                        this.a0.y1(i3, i4, ig4.y("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.C3 && (qs1Var = this.g3) != null && qs1Var.getVisibility() == 0) {
                        vb(null, user2);
                    } else if (lhc.p(user2) != null) {
                        this.a0.y1(i3, i4, "@" + lhc.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(ig4.o(lhc.k(user2, false), " "));
                        spannableString.setSpan(new iec(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.a0.y1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof l57) {
                    if (this.X1.getAdapter().K != null && this.g4 != 1) {
                        l57 l57Var = (l57) J;
                        ada b = ada.b(l57Var.a, this.l6, this.F5, this.m4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = X6();
                        b.X = l57Var.b;
                        b.R = j7();
                        b.T = this.y5;
                        getSendMessagesHelper().q0(b);
                        this.a0.setFieldText("");
                        D7(false);
                    }
                } else if (J instanceof String) {
                    if (this.X1.getAdapter().K != null) {
                        if (this.g4 == 1) {
                            qj.I(getParentActivity(), this.l6, new f11(this, (String) J, (byte) 12), this.Da);
                            return;
                        } else if (!q5(view)) {
                            qj.X(this.currentAccount, this.l6, 1, new y0(this, (String) J, (byte) 18));
                            return;
                        } else {
                            return;
                        }
                    }
                    this.a0.y1(i3, i4, J + " ", false);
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
                                    String M0 = of6.M0(2131745311, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M0;
                                    if (c == 1) {
                                        pdVar.U = of6.M0(2131750428, null);
                                    } else {
                                        pdVar.U = of6.M0(2131748849, null);
                                    }
                                    alertDialog$Builder.g(of6.M0(2131747545, null), null);
                                    showDialog(pdVar);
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
                            qj.X(this.currentAccount, a(), 1, new y0(this, botInlineResult, (byte) 19));
                        }
                    }
                } else if (J instanceof TLRPC.TL_inlineBotWebView) {
                    kk1 kk1Var = new kk1(this, (TLRPC.TL_inlineBotWebView) J, (byte) 7);
                    if (this.Yb) {
                        kk1Var.run();
                    } else {
                        v3d.a(getParentActivity(), new y0(this, kk1Var, (byte) 23), null);
                    }
                } else if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = (TLRPC.TL_inlineBotSwitchPM) J;
                    fs1 fs1Var = this.X1;
                    if (fs1Var != null && (user = fs1Var.getAdapter().x0) != null) {
                        this.a0.setFieldText("");
                        long j = this.l6;
                        if (j == user.id) {
                            this.y8 = j;
                            getMessagesController().L4(tL_inlineBotSwitchPM.start_param, this.f);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        bundle.putString("inline_query", tL_inlineBotSwitchPM.start_param);
                        bundle.putLong("inline_return", this.l6);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new bw1(bundle));
                        }
                    }
                } else if (J instanceof cw6) {
                    String str = ((cw6) J).a;
                    ns1 ns1Var = this.a0;
                    ns1Var.a0();
                    ns1Var.V0.d(str);
                    if (str != null) {
                        try {
                        } catch (Exception unused) {
                            this.a0.y1(i3, i4, str, true);
                        }
                        if (str.startsWith("animated_")) {
                            try {
                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                ue4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = dm.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(s87.U(e2));
                            if (e2 != null) {
                                omVar = new om(e2, fontMetricsInt);
                            } else {
                                omVar = new om(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(omVar, 0, spannableString2.length(), 33);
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

    public final void I9(long j) {
        if (b3b.v(this.currentAccount, false).m().amount < j) {
            new u4b(getParentActivity(), getResourceProvider(), j, 13, uh3.s(a()), new ho1(this, (byte) 0), a()).show();
        } else {
            new v4b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Ia() {
        if (this.V4.size() != 1 || this.n4 == null || ((Integer) this.V4.get(0)).intValue() != this.n4.e1()) {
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

    public final void Ic(p7 p7Var, boolean z) {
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

    public final int J4(int i) {
        s87 messageObject;
        int i2;
        int height = this.A0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View Y0 = this.A0.Y0(i);
            if (Y0 == null) {
                break;
            }
            if (Y0 instanceof ld2) {
                ld2 ld2Var = (ld2) Y0;
                messageObject = ld2Var.getMessageObject();
                i2 = ld2Var.getAdditionalPaddingHeight();
            } else if (Y0 instanceof em1) {
                messageObject = ((em1) Y0).getMessageObject();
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
                height = Math.min(height, Y0.getTop());
                i3 = Math.max(i3, Y0.getBottom() - i2);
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

    public final void J5(boolean z) {
        boolean z2;
        Ya();
        if (this.wb) {
            this.wb = false;
            this.xb = false;
            zr1 zr1Var = this.C0;
            if (zr1Var != null) {
                zr1Var.G = true;
            }
        }
        this.M6.clear();
        this.J6.clear();
        this.K6.clear();
        this.z6.clear();
        this.P6.b();
        this.y4 = false;
        ku1 ku1Var = this.D0;
        if (ku1Var != null) {
            if (ku1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            sc(z2);
        }
        wr1 wr1Var = this.A0;
        if (wr1Var != null) {
            wr1Var.setEmptyView(null);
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
        ku1 ku1Var2 = this.D0;
        if (ku1Var2 != null && !ku1Var2.O) {
            ku1Var2.J(false);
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
            s87 s87Var = (s87) arrayList3.get(i12);
            Integer num = s87Var.a3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = s87Var.D;
                if (i16 == 0) {
                    int X5 = s87Var.X5();
                    if ((s87.n1(s87Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (s87.n1(s87Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = ol.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = X5 + i11;
                    if (s87Var.d4()) {
                        i10 = ol.M(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = ol.Z0(z);
                    } else if (i16 == 2) {
                        i10 = ol.M(72.0f);
                    } else if (i16 == 12) {
                        i10 = ol.M(71.0f);
                    } else if (i16 == 9) {
                        i10 = ol.M(100.0f);
                    } else if (i16 == 4) {
                        i10 = ol.M(114.0f);
                    } else if (i16 == 14) {
                        i10 = ol.M(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = ol.M(234.0f);
                                } else if (i16 == 5) {
                                    i10 = ol.u;
                                } else if (i16 == 19) {
                                    i6 = ol.M(30.0f) + s87Var.X5();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (ol.P1()) {
                                        min = ol.Q0() * 0.7f;
                                    } else {
                                        Point point = ol.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int M2 = ol.M(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > ol.Z0(z2)) {
                                        i17 = ol.Z0(z2);
                                    }
                                    if (M2 > ol.Z0(z2)) {
                                        M2 = ol.Z0(z2);
                                    }
                                    ArrayList arrayList8 = s87Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) s87Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = ol.M(100.0f);
                                        }
                                        if (i18 <= M2) {
                                            if (i18 < ol.M(120.0f)) {
                                                M2 = ol.M(120.0f);
                                            } else {
                                                M2 = i18;
                                            }
                                        }
                                    }
                                    i6 = ol.M(14.0f) + M2;
                                } else {
                                    i4 = i13;
                                    Point point2 = ol.q;
                                    float f2 = point2.y * 0.4f;
                                    if (ol.P1()) {
                                        i7 = ol.Q0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document F0 = s87Var.F0();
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
                                        i9 = ol.M(100.0f) + i8;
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
                                    i6 = ol.M(14.0f) + i8;
                                    s87Var.a3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                M = ol.M(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            M = ol.M(30.0f);
                        }
                        i6 = M;
                        s87Var.a3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                s87Var.a3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (s87Var.q4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (s87Var.A2()) {
                if (!hashSet.contains(Long.valueOf(s87Var.c1()))) {
                    hashSet.add(Long.valueOf(s87Var.c1()));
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
            s87 s87Var2 = (s87) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (s87Var2.A2()) {
                if (!hashSet.contains(Long.valueOf(s87Var2.c1()))) {
                    hashSet.add(Long.valueOf(s87Var2.c1()));
                }
                if (s87Var2.q4() && !s87Var2.A2() && s87Var2 != this.c8) {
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
                        if (Math.abs(i24 - indexOf) > this.Cc + 1 && Math.abs(i25 - i3) > this.Cc + 1 && Math.abs(i26 - (i15 + i30)) > ol.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Cc + 1 && Math.abs(i28 - i3) > this.Cc + 1 && Math.abs(i27 - i15) > ol.q.y)) {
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
            if (s87Var2.q4()) {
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
            s87 s87Var3 = (s87) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!s87Var3.A2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(s87Var3.c1()))) {
                hashSet.add(Long.valueOf(s87Var3.c1()));
                i32++;
            }
            if (!s87Var3.q4() && !s87Var3.A2() && s87Var3 != this.c8) {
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
                    if (Math.abs(i39 - i34) >= this.Cc + 1 && Math.abs(i40 - i32) >= this.Cc + 1 && Math.abs(i41 - (intValue3 + i33)) > ol.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Cc + 1 && Math.abs(i38 - i32) >= this.Cc + 1 && Math.abs(i37 - i33) > ol.q.y)) {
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
        ht1 ht1Var = this.Qb;
        if (ht1Var == null) {
            return;
        }
        this.Qb = null;
        ht1Var.b();
        if (ht1Var.getReactionsWindow() != null && ht1Var.getReactionsWindow().a != null) {
            ht1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        ht1Var.animate().alpha(0.01f).translationY(-ol.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new kk1(this, ht1Var, (byte) 19)).setDuration(180L).start();
    }

    public final void J8(int i) {
        if (this.g4 == 7) {
            Object E = this.b4.E(i);
            if (i == 0) {
                this.b4.getClass();
            }
            if (E instanceof s87) {
                ua((s87) E);
            }
        } else if (this.F3 != null) {
            if (i >= 0 && i < getMediaDataController().Z0.size()) {
                s87 s87Var = (s87) getMediaDataController().Z0.get(i);
                this.G3 = false;
                Kb(false, true, false);
                gw6 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.Z0.size()) {
                        mediaDataController.f1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                nd(getMediaDataController().e0(), getMediaDataController().f1, getMediaDataController().k0());
                ol.d3(new gn1(this, s87Var, (byte) 1));
            }
        } else {
            gw6 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.Z0;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.f1 = i;
                s87 s87Var2 = (s87) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(ds7.H0, Integer.valueOf(i2), Integer.valueOf(s87Var2.e1()), Integer.valueOf(mediaDataController2.e0()), Long.valueOf(s87.B0(s87Var2.k)), Integer.valueOf(mediaDataController2.f1), Integer.valueOf(mediaDataController2.k0()), Boolean.TRUE);
            }
            nc(false);
        }
    }

    public final void J9(long j) {
        if (b3b.v(this.currentAccount, false).m().amount < j) {
            new u4b(getParentActivity(), getResourceProvider(), j, 13, uh3.s(a()), new ho1(this, (byte) 0), a()).show();
        } else {
            new v4b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ja() {
        ld2 ld2Var;
        this.wd.a(false, true);
        cm8 cm8Var = this.Cd;
        if (cm8Var != null && (ld2Var = cm8Var.n) != null && ld2Var.getDelegate() != null) {
            cm8Var.n.getDelegate().l1(cm8Var.n, false);
        }
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            ns1Var.G1(true, true, false);
            this.a0.x7 = null;
        }
    }

    public final void Jb(boolean z) {
        Kb(z, false, true);
    }

    public final void Jc(s87 s87Var) {
        if (s87Var == null) {
            return;
        }
        t31 t31Var = this.P3;
        if (t31Var != null) {
            t31Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.v5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(s87Var.e1()));
        int i = this.e5;
        getNotificationCenter().k(ds7.t0, Long.valueOf(this.l6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.e5 - 1), Boolean.valueOf(this.g5));
        this.P3 = b41.B(this, false, new dt6(this, arrayList2, arrayList, i, (byte) 11), new gn1(this, s87Var, (byte) 2), this.Da).j();
    }

    public final float K4(boolean z) {
        float f;
        float f2;
        float f3;
        ns1 ns1Var = this.a0;
        float f4 = 0.0f;
        if (ns1Var != null) {
            if (z) {
                f = ns1Var.Q7;
            } else {
                f = ns1Var.P7;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, ol.M(44.0f));
        float M = ol.M(44.0f);
        cn0 cn0Var = this.wd;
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
            if (cn0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) prfVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = cn0Var.e;
            f3 = f5;
        }
        if (!this.ob && !isInPreviewMode()) {
            return ol.S1(Math.max(ol.S1(M, max, f3) * f2, ol.M(44.0f)), -ol.M(7.0f), f4);
        }
        return ol.S1(M, max, f3) * f2;
    }

    public final void K5(boolean z, TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong) {
        TLRPC.User user;
        int[] iArr = this.R6;
        if (z) {
            if (d21.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.Z6);
                sb.append(" minMessage=");
                sb.append(iArr[0]);
                sb.append(" topMessage=");
                z00.q(tL_updates_channelDifferenceTooLong.dialog.top_message, sb);
            }
            TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
            int i = dialog.top_message;
            int i2 = iArr[0];
            if (i > i2) {
                this.W7 = Math.max(i2 + 1, dialog.read_inbox_max_id);
            }
            this.W6[0] = false;
            this.X6 = false;
            ku1 ku1Var = this.D0;
            if (ku1Var != null && ku1Var.G < 0) {
                ku1Var.i(0);
            }
            TLRPC.Dialog dialog2 = tL_updates_channelDifferenceTooLong.dialog;
            int i3 = dialog2.unread_count;
            this.B6 = i3;
            this.D6 = dialog2.unread_mentions_count;
            if (this.C6 != i3) {
                w02 w02Var = this.y1;
                if (w02Var != null) {
                    w02Var.c(1, i3, this.f6);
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
                    mc(false);
                } else {
                    w02 w02Var2 = this.y1;
                    if (w02Var2 != null) {
                        w02Var2.c(2, i5, true);
                    }
                    mc(true);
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
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.K1(null, true, false);
            }
        }
        if (this.R != null) {
            sc(false);
            U5(false);
            this.A0.setEmptyView(this.f1);
        }
        ku1 ku1Var2 = this.D0;
        if (ku1Var2 != null) {
            ku1Var2.J(false);
        }
        if (this.h == null && (user = this.f) != null && user.bot && this.x8 == null) {
            this.x8 = "";
            Pc(false);
        }
    }

    public final void K7() {
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.d(0, true);
        }
        t31 t31Var = this.P3;
        if (t31Var != null) {
            t31Var.c(0L, false);
        }
        mt1 mt1Var = this.O3;
        if (mt1Var != null) {
            mt1Var.d(0, true);
        }
    }

    public final void K8(boolean[] zArr, Context context) {
        s87 s87Var;
        s87 s87Var2 = this.F5;
        if (s87Var2 == null || !s87.c3(s87Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.hc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.l6;
                db7 db7Var = this.y5;
                if (db7Var == null) {
                    db7Var = db7.a();
                }
                new cb7(context, i, j, db7Var, this, getResourceProvider(), 0, new hm1(this, (byte) 8)).show();
            } else if (b == 1 && (s87Var = this.H5) != null) {
                if (s87Var.p5() && !z) {
                    db7 db7Var2 = this.y5;
                    if (db7Var2 == null) {
                        db7Var2 = db7.a();
                    }
                    wc(db7Var2);
                } else if (this.H5.t() && this.G5 == 0) {
                    if (this.Y1 == null) {
                        S5();
                    }
                    this.Y1.U0(-1, this.H5);
                    ma();
                } else {
                    k(this.H5.e1(), 0, true, 0, true, 0);
                }
            } else if (this.x5 != null) {
                if (b == 2) {
                    if (!uh3.B(this.l6) && !this.x5.u && this.g4 != 5) {
                        boolean z2 = lka.a;
                        SharedPreferences.Editor edit = yg7.e1().edit();
                        lka.O = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        ra(0);
                        return;
                    }
                    s87 s87Var3 = this.F5;
                    if (s87Var3 != null) {
                        k(s87Var3.e1(), 0, true, 0, true, 0);
                    }
                } else if (b == 3) {
                    boolean z3 = lka.a;
                    SharedPreferences.Editor edit2 = yg7.e1().edit();
                    lka.N = true;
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
        if5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Ka(ld2 ld2Var) {
        cm8 cm8Var;
        if (this.wd.f && (cm8Var = this.Cd) != null && cm8Var.n == ld2Var) {
            Editable text = cm8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().l4.U.f()) {
                cda B = cda.B(this.currentAccount);
                s87 messageObject = ld2Var.getMessageObject();
                em8 attachedMedia = this.Cd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia m1 = s87.m1(messageObject);
                    if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                        long B0 = s87.B0(messageObject.k);
                        messageObject.e1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) m1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Y(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof im8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((im8) attachedMedia).c);
                            cda.W(B.getAccountInstance(), arrayList, B0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof om8) {
                            om8 om8Var = (om8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) om8Var.b, null, null, null, false, false, om8Var.c);
                        } else if (attachedMedia instanceof lm8) {
                            tL_inputPollAnswer.input_media = yyb.h(((lm8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof jm8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((jm8) attachedMedia).b;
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
            ol.A3(this.Cd.a);
        }
    }

    public final void Kb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.Kb(boolean, boolean, boolean):void");
    }

    public final void Kc() {
        boolean b8 = b8();
        SparseArray[] sparseArrayArr = this.o6;
        if (!b8) {
            if (this.actionBar.B() && this.q1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.q1.c(of6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        ss1 ss1Var = this.E0;
        if (size == 0) {
            ss1Var.setText(of6.M0(2131745927, null));
            this.E0.setAlpha(0.5f);
            this.E0.setEnabled(false);
            return;
        }
        ss1Var.setText(of6.a0(null, null, 2131745928, of6.G(size, "messages", new Object[0])));
        this.E0.setAlpha(1.0f);
        this.E0.setEnabled(true);
    }

    @Override
    public final boolean L() {
        return this.B8;
    }

    public final boolean L4(s87 s87Var) {
        if (!Z7()) {
            TLRPC.Message message = s87Var.k;
            if ((message == null || !message.noforwards) && !s87Var.f4() && !s87Var.R4()) {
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

    public final gg0 L6(int i, boolean z) {
        s87 messageObject;
        wr1 wr1Var = this.A0;
        if (wr1Var != null) {
            int childCount = wr1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.A0.getChildAt(i2);
                if (childAt instanceof ld2) {
                    messageObject = ((ld2) childAt).getMessageObject();
                } else if (childAt instanceof em1) {
                    messageObject = ((em1) childAt).getMessageObject();
                } else {
                    continue;
                }
                if (messageObject != null && messageObject.e1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.R9 - this.T9) - ol.M(4.0f) || childAt.getY() > this.A0.getMeasuredHeight() - this.ab) {
                            return null;
                        }
                    }
                    return (gg0) childAt;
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
        Pc(false);
        qd();
    }

    public final void L8() {
        s87 s87Var;
        s87 s87Var2;
        u87 u87Var;
        ArrayList arrayList;
        String a0;
        this.y5 = null;
        byte b = this.hc;
        if (b == 2) {
            this.D5 = null;
            this.F5 = null;
            w87 w87Var = this.x5;
            if (w87Var != null) {
                w87Var.f(null, null, this.l6, null);
            }
            D6();
        } else if (b == 3) {
            w87 w87Var2 = this.x5;
            if (w87Var2 != null && !w87Var2.c() && (u87Var = this.x5.b) != null && (arrayList = u87Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    s87 s87Var3 = (s87) this.x5.b.e.get(i);
                    if (j == 0) {
                        j2 = s87.B0(s87Var3.k);
                        j = s87Var3.Z0();
                    } else if (j != s87Var3.Z0()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                pd pdVar = alertDialog$Builder.a;
                pdVar.J0 = true;
                if (j2 > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                    if (X1 != null) {
                        a0 = of6.a0("CancelForwardPrivate", null, 2131752556, of6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), ix2.m(0, X1.first_name, X1.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (M0 != null) {
                        a0 = of6.a0("CancelForwardChat", null, 2131752557, of6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), M0.title);
                    } else {
                        return;
                    }
                }
                pdVar.U = ol.T2(a0);
                pdVar.S = of6.G(this.x5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(of6.M0(2131752555, null), new fm1(this, (byte) 2));
                alertDialog$Builder.g(of6.M0(2131745058, null), new fm1(this, (byte) 3));
                showDialog(pdVar);
                TextView textView = (TextView) pdVar.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.Y5 = null;
            w87 w87Var3 = this.x5;
            if (w87Var3 != null) {
                int i2 = this.currentAccount;
                s87 s87Var4 = this.F5;
                if (s87Var4 == this.m4) {
                    s87Var2 = null;
                } else {
                    s87Var2 = s87Var4;
                }
                w87Var3.e(i2, null, null, s87Var2, this.D5, this.H5);
            }
            ns1 ns1Var = this.a0;
            ns1Var.M3 = null;
            ns1Var.N3 = false;
            B6();
            D6();
        } else {
            if (ne2.c0(this.e) && !this.x4 && (s87Var = this.F5) != null) {
                long b2 = s87.b2(this.currentAccount, s87Var.k, true, false);
                if (b2 != 0) {
                    getMediaDataController().F(this.l6, b2, false);
                }
            }
            ac(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void L9(by5 by5Var) {
        if (this.Fc == null) {
            return;
        }
        by5Var.v();
        Y9(this.Fc, false, true);
        k11.t(getParentActivity(), Uri.parse(this.Fc.T0), true, false, false, null, null, false, yg7.s1(this.currentAccount).l4.K2.f, false, false);
    }

    public final void La(ld2 ld2Var) {
        bm8 bm8Var;
        int i;
        if (this.a0 != null) {
            cn0 cn0Var = this.wd;
            if (!cn0Var.f && ld2Var.getMessageObject() != null) {
                pu1 pu1Var = this.m1;
                RectF rectF = ol.P;
                yoc.c(ld2Var, pu1Var, rectF);
                Rect rect = ol.Q;
                rd2 rd2Var = ld2Var.x2;
                if (rd2Var != null && (bm8Var = rd2Var.l) != null && rd2Var.s) {
                    rect.set(bm8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.m1.getMeasuredHeight() - this.A0.getPaddingBottom()) + this.sd) - ol.M(2.0f)));
                    s87 messageObject = ld2Var.getMessageObject();
                    if (this.Cd == null) {
                        this.Cd = new cm8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.m1.indexOfChild(this.A0);
                        pu1 pu1Var2 = this.m1;
                        cm8 cm8Var = this.Cd;
                        if (indexOfChild >= 0) {
                            pu1Var2.addView(cm8Var, indexOfChild + 1, sye.g());
                        } else {
                            pu1Var2.addView(cm8Var, sye.g());
                        }
                    }
                    if (messageObject.O3()) {
                        if (ld2Var.A2()) {
                            i = wtb.ec;
                        } else {
                            i = wtb.jc;
                        }
                        this.T0 = i;
                    } else {
                        if (ld2Var.A2()) {
                            i = wtb.fe;
                        } else {
                            i = wtb.ee;
                        }
                        this.T0 = i;
                    }
                    this.Cd.setColor(getThemedColor(i));
                    this.Cd.setCellToWatch(ld2Var);
                    ((cn0) this.Cd.b.b).a(false, false);
                    this.Cd.setAnimatedVisibility(cn0Var.e);
                    this.Cd.b.setOnClickListener(new nv7(new ho1(this, (byte) 10), (byte) 19));
                    cm8 cm8Var2 = this.Cd;
                    cm8Var2.s = new ho1(this, (byte) 11);
                    oz ozVar = cm8Var2.a;
                    ozVar.setOnKeyListener(new w6(this, (byte) 1));
                    ozVar.setOnEditorActionListener(new j(this, (byte) 5));
                    this.a0.x7 = ozVar;
                    ol.e3(new ej7(this, measuredHeight, ozVar, (byte) 12), 100L);
                    cn0Var.a(true, true);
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
        Drawable r0;
        pu1 pu1Var = this.m1;
        if (pu1Var != null && this.Ba == null) {
            if (this.Da.h == null || pu1Var.getBackgroundImage() == null) {
                if (this.m1.getBackgroundImage() == null || ol.P1()) {
                    if (T7()) {
                        r0 = this.m1.getCompactBackground();
                    } else {
                        r0 = wtb.r0();
                    }
                    pu1 pu1Var2 = this.m1;
                    if (!T7()) {
                        int i = wtb.a;
                    }
                    pu1Var2.W(r0);
                }
            }
        }
    }

    public final boolean M4() {
        if (!a8() && !getMessagesController().A2(a())) {
            if ((!getMessagesController().u2(a()) || this.x4) && getMessagesController().M1(a()) <= 0 && this.h == null) {
                rs1 rs1Var = this.d1;
                if (rs1Var == null || rs1Var.getVisibility() != 0) {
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
            ofFloat.addUpdateListener(new rm1(this, (byte) 4));
            this.ad.setDuration(150L);
            this.ad.start();
        }
    }

    public final em1 M6(TL_wallet.walletTransaction wallettransaction) {
        if (this.A0 != null && this.D0 != null) {
            for (int i = 0; i < this.A0.getChildCount(); i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof em1) {
                    em1 em1Var = (em1) childAt;
                    if (c.T(em1Var.getMessageObject(), wallettransaction)) {
                        return em1Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.T((s87) arrayList.get(i2), wallettransaction)) {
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
        us3 us3Var;
        if (Build.VERSION.SDK_INT >= 31 && (us3Var = this.H) != null) {
            if (a0e.a(i, 4)) {
                n25 e = this.glassEngine.e();
                float M = ol.M(48.0f);
                float M2 = ol.M(48.0f);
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
                us3Var.h(e);
            }
            pu1 pu1Var = this.m1;
            us3Var.e(pu1Var.A0, pu1Var.getWidth(), this.m1.getHeight());
        }
    }

    public final void M8(defpackage.ps1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.M8(ps1, boolean[]):void");
    }

    public final boolean M9() {
        s87 s87Var = this.Fc;
        if (s87Var == null) {
            return false;
        }
        if (ol.g(s87Var.T0)) {
            new b41(m21.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void Ma(gg0 gg0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        s87 messageObject;
        boolean z;
        boolean z2;
        TLRPC.Message message;
        ea9 d = ea9.d(reactionCount.reaction);
        if (gg0Var instanceof ld2) {
            messageObject = ((ld2) gg0Var).getPrimaryMessageObject();
        } else if (gg0Var instanceof em1) {
            messageObject = ((em1) gg0Var).getMessageObject();
        } else {
            return;
        }
        s87 s87Var = messageObject;
        wb(gg0Var, s87Var, null, null, f, f2, d, false, false, false, false);
        if (s87Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (s87Var.k != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z & z2) {
            boolean z3 = this.D0.O;
            if (z3) {
                s87 s87Var2 = (s87) this.G6[0].get(s87Var.e1());
                if (s87Var2 != null && (message = s87Var2.k) != null) {
                    message.reactions = s87Var.k.reactions;
                }
            } else if (!z3 && this.F3 != null) {
                Sc(false);
            }
        }
        if (this.D0.O && !s87Var.v2(this.F3)) {
            n87 u7 = u7(s87Var);
            if (u7 != null) {
                ArrayList arrayList = u7.d;
                for (int i = 0; i < arrayList.size(); i++) {
                    getMediaDataController().Q1(((s87) arrayList.get(i)).e1());
                }
            } else {
                getMediaDataController().Q1(s87Var.e1());
            }
            ch7 ch7Var = this.b4;
            if (ch7Var != null) {
                ch7Var.f();
            }
            Sc(true);
        }
    }

    public final void Mb(long j) {
        this.s4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new s87(this.currentAccount, tL_message, false, false);
    }

    public final void Mc() {
        TLRPC.User user;
        boolean z;
        if (this.j0 != null && (user = this.f) != null && this.h == null && user.bot) {
            zl6 zl6Var = this.w8;
            boolean z2 = false;
            if (zl6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < zl6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) zl6Var.n(i);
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

    @Override
    public final long N() {
        return this.d7;
    }

    public final boolean N4() {
        if (this.h == null) {
            rs1 rs1Var = this.d1;
            if (rs1Var == null || rs1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long N5(s87 s87Var) {
        if (this.g4 == 3) {
            return 0L;
        }
        if (ne2.c0(this.e) && !this.x4 && s87Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = s87Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return s87.b2(this.currentAccount, s87Var.k, ne2.c0(this.e), false);
        }
        return this.s4;
    }

    public final void N6() {
        TLRPC.User X1;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        pd pdVar;
        if (this.C7) {
            return;
        }
        this.C7 = true;
        lz lzVar = new lz(this, (byte) 20);
        yg7 messagesController = getMessagesController();
        long j = this.l6;
        ho1 ho1Var = new ho1(this, (byte) 7);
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
        if (messagesController.H2(arrayList) && !messagesController.L4.contains(Long.valueOf(j))) {
            Context parentActivity = getParentActivity();
            if (parentActivity == null) {
                parentActivity = ol.X(LaunchActivity.H1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.H1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                pdVar = null;
            } else {
                pdVar = new pd(3, null, parentActivity);
            }
            if (pdVar != null) {
                pdVar.q(200L);
            }
            messagesController.R0(new fw5(messagesController, pdVar, this, ho1Var, j, lzVar));
            return;
        }
        lzVar.run();
    }

    public final void N7() {
        if (!this.ca) {
            this.ca = true;
            pu1 pu1Var = this.m1;
            if (pu1Var != null) {
                pu1Var.invalidate();
            }
            wr1 wr1Var = this.A0;
            if (wr1Var != null) {
                wr1Var.invalidate();
            }
        }
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(t7(e7c.c) + this.U.getInputBubbleHeight() + this.w.d() + ol.M(16.0f));
        }
        H5();
    }

    public final void N8() {
        gk5.h.a();
        showDialog(new g15(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void N9() {
        if (ol.g(this.Fc.W0)) {
            new b41(m21.a(getParentActivity()), this.resourceProvider).i(of6.M0(2131743833, null)).j();
        }
    }

    public final void Na(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.Na(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Nb(View view) {
        View view2 = this.b9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof em1)) {
                ((em1) view2).setInvalidateWithParent(null);
            }
            this.b9 = view;
            if (view instanceof em1) {
                ((em1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void Nc(br0 br0Var) {
        String charSequence;
        if (yg7.s1(this.currentAccount).j4.r()) {
            CharSequence text = br0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            jye.b(charSequence, new pe(this, br0Var, text, (byte) 10), new re1(br0Var, (byte) 5), false);
            return;
        }
        br0Var.setClickable(false);
    }

    public final boolean O4(s87 s87Var) {
        if (this.g4 != 8) {
            if (s87Var != null) {
                if (ne2.c0(this.e)) {
                    TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.e.id, s87.b2(this.currentAccount, s87Var.k, true, false));
                    if (this.g4 == 8 || (f != null && (!f.closed || ne2.i(this.currentAccount, this.e, f)))) {
                        return true;
                    }
                    return false;
                } else if (!ne2.p0(this.e) || !ne2.A(this.currentAccount, this.e, 24) || s87.u1(s87Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean O6() {
        boolean z;
        n87 currentMessagesGroup;
        int childCount = this.A0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof ld2) && (currentMessagesGroup = ((ld2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.M6.indexOf((s87) z00.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        ku1 ku1Var = this.D0;
                        ku1Var.m(indexOf + ku1Var.K, currentMessagesGroup.d.size());
                        this.A0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!ol.P1()) {
            return true;
        }
        if (ol.O1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new de0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && !qo5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new de0(z));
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
            oy oyVar = this.w;
            float c = oyVar.c();
            ajc ajcVar = oyVar.b;
            int max = (int) Math.max(0.0f, (c * ajcVar.a) - ol.M(29.0f));
            pu1 pu1Var = this.m1;
            isa isaVar = pu1Var.M;
            Rect rect2 = this.Dd;
            if (isaVar != null) {
                rect2.set(0, 0, pu1Var.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                this.m1.M.setClipBounds(rect2);
            }
            if (this.A0 != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                rect2.offset(0, -this.A0.getTop());
                wr1 wr1Var = this.A0;
                if (wr1Var.d1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                wr1Var.setClipBounds(rect);
            }
            if (this.Z != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(oyVar.w, oyVar.c() * ajcVar.a) - ol.M(29.0f))));
                k02 k02Var = this.Z;
                if (z) {
                    rect2 = null;
                }
                k02Var.setClipBounds(rect2);
            }
        }
    }

    public final void O8() {
        if (this.g4 == 0 && getMessagesController().l4.i3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void O9() {
        if (ol.g(this.Fc.X0)) {
            new b41(m21.a(getParentActivity()), this.resourceProvider).i(of6.M0(2131743833, null)).j();
        }
    }

    public final void Oa(int i, String str, CharacterStyle characterStyle, ld2 ld2Var, boolean z) {
        boolean z2;
        osb osbVar;
        boolean z3;
        boolean z4 = false;
        try {
            String K0 = ol.K0(str, false);
            if ((this.h == null || getMessagesController().z2 == 1) && getMessagesController().l4.L3.f.contains(K0)) {
                cda sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                tL_messages_requestUrlAuth.url = str;
                tL_messages_requestUrlAuth.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_requestUrlAuth, new wh2(sendMessagesHelper, tL_messages_requestUrlAuth, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        if (!z && !ol.E3(str)) {
            if (i == 0) {
                k11.s(getParentActivity(), Uri.parse(str), true, true, Z9(ld2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                k11.s(parentActivity, parse, z4, true, Z9(ld2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                k11.s(parentActivity2, parse2, z4, true, Z9(ld2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                qj.o0(this, str, true, true, false, false, Z9(ld2Var, characterStyle), null, this.Da);
            }
        } else {
            if ((characterStyle instanceof hec) && (osbVar = ((hec) characterStyle).a) != null && (osbVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            qj.o0(this, str, true, true, true, z2, Z9(ld2Var, characterStyle), null, this.Da);
        }
    }

    public final void Ob(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.r4 = tL_forumTopic;
        this.p4 = arrayList;
        s87 s87Var = (s87) z00.g(1, arrayList);
        this.m4 = s87Var;
        this.F5 = s87Var;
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
        s87 s87Var2 = this.F5;
        TLRPC.MessageFwdHeader messageFwdHeader = s87Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v4 = z2;
        if (z) {
            s87Var2.p = true;
        }
        hd();
        zd(false);
        Pc(false);
    }

    public final void Oc() {
        if (this.g2 == null) {
            return;
        }
        float d = this.w.d();
        this.g2.setSideMenuBackgroundMarginBottom(((this.U.getInputBubbleHeight() + ol.M(9.0f)) - ol.M(5.0f)) + d);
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
                    final bw1 bw1Var = bw1.this;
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
                        bw1Var.getMessagesController().X3(updates, false);
                    }
                    final boolean z10 = z3;
                    final TLObject tLObject2 = tL_channels_editChannelNews3;
                    ol.d3(new Runnable() {
                        @Override
                        public final void run() {
                            bw1.this.o8(z8, tL_error, tLObject, j2, z9, z6, z10, tLObject2);
                        }
                    });
                }
            });
        }
    }

    public final void P5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.P5():void");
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
                ku1 ku1Var = this.D0;
                if (ku1Var != null) {
                    ku1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.l6, z, z2, z3, i, 0, this.m4, -1, j, j7(), this.y5);
            qj.q0(p0, this.Da, this);
            if (p0 != 0) {
                ol.d3(new in1(this, (byte) 15));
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
        yg7.s1(this.currentAccount).X3.edit().putLong("dialog_join_requested_time_" + this.l6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (ne2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = f06.p1;
            f06.z0(context, this, b41.b0(this), z);
        }
        Wb(false, true);
    }

    public final void P9(final defpackage.qh5[] r20, final defpackage.by5 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.P9(qh5[], by5):void");
    }

    public final void Pa(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r13, org.telegram.tgnet.TLRPC.messages_Messages r14, final int r15, final defpackage.s87 r16, final org.telegram.tgnet.TLRPC.TL_messages_getDiscussionMessage r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, final defpackage.s87 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.Pa(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, s87, org.telegram.tgnet.TLRPC$TL_messages_getDiscussionMessage, org.telegram.tgnet.TLRPC$Chat, int, s87):void");
    }

    public final void Pb(ViewGroup viewGroup) {
        if (this.j0 != null && !this.inPreviewMode && !this.ob && this.Ca == null && (this.fragmentView instanceof FrameLayout)) {
            a35 a35Var = this.K;
            if (a35Var != null) {
                a35 a35Var2 = this.J;
                if (a35Var2 == null) {
                    a35Var2 = a35Var;
                }
                y25 y25Var = new y25(a35Var2, a35Var);
                im0 im0Var = new im0(y25Var, y25Var, y25Var);
                im0Var.k = true;
                im0Var.j = S6();
                im0Var.h = this.l1;
                im0Var.i = viewGroup;
                im0Var.g = this.F;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.X0 = im0Var;
                aVar.Y0 = y25Var;
            }
            this.actionBar.setMenuRise(ol.M(8.0f));
            this.j0.setSubMenuOverlayProvider(new gm1(this, (byte) 0));
        }
    }

    public final void Pc(boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.Pc(boolean):void");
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
            mo2 mo2Var = new mo2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            mo2Var.c(ol.M(f));
            spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) of6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            mo2 mo2Var2 = new mo2(2131232458, 2);
            mo2Var2.c(ol.M(18.0f));
            spannableStringBuilder.setSpan(mo2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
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
                this.f2.setTypeface(ol.o());
                TextView textView2 = this.f2;
                int i = wtb.Fi;
                uub.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new mo2(2131232497, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) of6.M0(2131745231, null));
                this.f2.setText(spannableStringBuilder);
                TextView textView3 = this.f2;
                int p1 = wtb.p1(0.1f, getThemedColor(i));
                int M = ol.M(3.0f);
                uub.R(textView3, wtb.W(ol.M(15.0f), p1, M, M, M, M), null, uub.K(0.1f, i), getResourceProvider());
                this.f2.setOnClickListener(new mm1(this, (byte) 16));
                d5f.b(this.f2, 0.04f, 1.5f);
                this.b1.addView(this.f2, sye.r(-1, 36, 83));
                this.b1.i(12, this.f2);
                this.b1.h(this.f2);
            }
        }
    }

    public final d9d Q6(d9d d9dVar) {
        d51 d51Var;
        t8d p8dVar;
        if (d9dVar != null && (d51Var = this.Y1) != null && ((d51Var.isShowing() && !this.Y1.N) || this.Y1.D1)) {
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
            p8dVar.c(8, eu5.e);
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
            if (getMessagesController().O2(a()) != null) {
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
        im0 im0Var;
        y25 y25Var;
        yl0 k;
        boolean z3;
        x02 x02Var;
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
                presentFragment(new bw1(bundle));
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
                hm1 hm1Var = new hm1(this, (byte) 0);
                int i6 = xg9.r1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    xg9.y0(currentAccount, parentActivity, a, false, false, arrayList, b41.b0(this), getResourceProvider(), bArr, str2, hm1Var);
                }
            } else if (this.g4 == 2) {
                finishFragment();
                lu1 lu1Var = this.p9;
                if (this.E0.getTag() == null) {
                    z5 = true;
                }
                lu1Var.b(true, z5);
            } else {
                TLRPC.User user = this.f;
                if (user != null) {
                    if (user.id == 489000) {
                        Hc(true);
                        return;
                    } else if (this.n) {
                        if (user.bot) {
                            String str3 = this.x8;
                            this.x8 = null;
                            getMessagesController().s5(new im1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                        String M0 = of6.M0(2131754050, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.U = M0;
                        alertDialog$Builder.j(of6.M0(2131747545, null), new fm1(this, (byte) 4));
                        pdVar.S = of6.M0(2131689472, null);
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        showDialog(pdVar);
                        return;
                    }
                }
                if (lhc.B(user)) {
                    Hc(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.x8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().L4(this.x8, this.f);
                    } else {
                        getSendMessagesHelper().q0(ada.b("/start", this.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.x8 = null;
                    Pc(false);
                    return;
                }
                if (ne2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.tb) {
                            if (ne2.r0(chat) && (!Y7() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    Wb(true, true);
                                    yg7 s1 = yg7.s1(this.currentAccount);
                                    long j = this.e.id;
                                    TLRPC.User f = xgc.h(this.currentAccount).f();
                                    lz lzVar = new lz(this, (byte) 7);
                                    f11 f11Var = new f11(this, context, (byte) 11);
                                    if (Y7() && this.sb) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    s1.j(j, f, 0, null, null, true, lzVar, f11Var, null, z4);
                                    return;
                                }
                                ho1 ho1Var = this.d6;
                                if (ho1Var != null) {
                                    ol.r(ho1Var);
                                    this.d6 = null;
                                }
                                if (Y7() && this.sb) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                Wb(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new jm1(this, z3, (byte) 0), null, null, z3);
                                ds7.e().k(ds7.L4, new Object[0]);
                                k7 k7Var = this.Z1;
                                if (k7Var != null && (x02Var = this.b1) != null && x02Var.d(k7Var) && this.c2.getVisibility() != 8 && this.c2.getTag(2131296587) != null) {
                                    yg7.s1(this.currentAccount).X3.edit().putInt("dialog_bar_vis3" + this.l6, 3).commit();
                                    getNotificationCenter().k(ds7.Q0, Long.valueOf(this.l6));
                                    return;
                                }
                                return;
                            } else if (Y7()) {
                                if (Y7() && !this.tb && getParentActivity() != null) {
                                    boolean z6 = this.e.in_news;
                                    boolean p2 = getMessagesController().p2(this.l6, 0L, null);
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(this.l6);
                                    if (dialog != null && dialog.folder_id == 1) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    t00 t00Var = this.rb;
                                    if (t00Var == null || !((jra) t00Var.d).e(t00Var)) {
                                        t00 t00Var2 = this.rb;
                                        if (t00Var2 == null) {
                                            jra simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                a35 a35Var = this.K;
                                                if (a35Var != null) {
                                                    a35 a35Var2 = this.J;
                                                    if (a35Var2 == null) {
                                                        a35Var2 = a35Var;
                                                    }
                                                    y25 y25Var2 = new y25(a35Var2, a35Var);
                                                    im0Var = new im0(y25Var2, y25Var2, y25Var2);
                                                    im0Var.k = true;
                                                    im0Var.j = S6();
                                                    yoc yocVar = this.l1;
                                                    bw1 bw1Var = this.Ca;
                                                    if (bw1Var == null) {
                                                        bw1Var = this;
                                                    }
                                                    pu1 pu1Var = bw1Var.m1;
                                                    im0Var.h = yocVar;
                                                    im0Var.i = pu1Var;
                                                    im0Var.g = this.F;
                                                    y25Var = y25Var2;
                                                } else {
                                                    im0Var = this.M;
                                                    y25Var = null;
                                                }
                                                im0 im0Var2 = im0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = h0e.k(this.Da);
                                                }
                                                t00 t00Var3 = new t00(this.d1, new xs1(this), simpleMenuOverlay, im0Var2, y25Var, k, this.x, this.Da);
                                                this.rb = t00Var3;
                                                t00Var2 = t00Var3;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) t00Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z6) {
                                            if (p2) {
                                                i3 = 2131232270;
                                                i4 = 2131752303;
                                            } else {
                                                i3 = 2131231515;
                                                i4 = 2131752381;
                                            }
                                            t00Var2.f(i3, of6.M0(i4, null), false, new jm1(this, p2, (byte) 2));
                                        }
                                        if (z6) {
                                            t00Var2.f(2131232029, of6.M0(2131752496, null), false, new in1(this, (byte) 5));
                                            t00Var2.f(2131232203, of6.M0(2131752275, null), true, new in1(this, (byte) 6));
                                        } else {
                                            if (z2) {
                                                i = 2131232417;
                                                i2 = 2131743556;
                                            } else {
                                                i = 2131232059;
                                                i2 = 2131754157;
                                            }
                                            t00Var2.f(i, of6.M0(i2, null), false, new jm1(this, z2, (byte) 3));
                                            t00Var2.f(2131232098, of6.M0(2131752276, null), true, new in1(this, (byte) 7));
                                        }
                                        rs1 rs1Var = (rs1) t00Var2.b;
                                        jra jraVar = (jra) t00Var2.d;
                                        if (!jraVar.e(t00Var2) && rs1Var.getContainer().isAttachedToWindow() && rs1Var.getContainer().getWidth() != 0) {
                                            t00Var2.w = null;
                                            jraVar.setOnClosed(new ss0(t00Var2, (byte) 28));
                                            jraVar.f(t00Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else {
                                Hc(true);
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
                qj.r(this, false, chat2, user3, z5, true, false, z, new fm1(this, (byte) 5));
            }
        }
    }

    public final void Q9() {
        if (this.Fc == null) {
            return;
        }
        qh5[] qh5VarArr = {qh5.U0(getParentActivity(), this, this.resourceProvider, new y0(this, qh5VarArr, (byte) 20))};
    }

    public final void Qa(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.Qa(java.util.ArrayList, boolean):void");
    }

    public final void Qb() {
        ol.B3(5.0f, this.A0, null);
        vx0.APP_ERROR.a();
        ns1 ns1Var = this.a0;
        for (int i = 0; i < ns1Var.getChildCount(); i++) {
            ol.B3(5.0f, ns1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            ol.B3(5.0f, actionBar.getChildAt(i2), null);
        }
    }

    public final void Qc() {
        Pc(false);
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.g4 != 0 || this.s4 != 0 || (chatFull = this.s8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (lhc.z(user) || (this.h == null && ((userFull = this.t8) == null || userFull.ttl_period == 0)))))) {
            p7 p7Var = this.e0;
            if (p7Var != null) {
                p7Var.e(8);
            }
            rr1 rr1Var = this.p1;
            if (rr1Var != null) {
                rr1Var.a.a(false, z);
            }
        } else {
            p7 p7Var2 = this.e0;
            if (p7Var2 != null) {
                p7Var2.e(0);
            }
            rr1 rr1Var2 = this.p1;
            if (rr1Var2 != null) {
                rr1Var2.a.a(true, z);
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
        rr1 rr1Var3 = this.p1;
        if (rr1Var3 != null) {
            TLRPC.Chat chat2 = this.e;
            if ((chat2 != null && chat2.linked_community_id != 0) || ((user2 = this.f) != null && user2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            rr1Var3.setCommunityItemVisible(z2);
            final rr1 rr1Var4 = this.p1;
            TLRPC.Chat chat3 = this.e;
            if (chat3 != null && (chat3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = rr1Var4.F;
            ImageView imageView2 = rr1Var4.E;
            if (imageView2 != null && imageView != null) {
                rr1Var4.n0 = z3;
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
                                    rr1 rr1Var5 = rr1Var4;
                                    if (!z5) {
                                        rr1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        rr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    rr1 rr1Var6 = rr1Var4;
                                    if (!z6) {
                                        rr1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        rr1Var6.getClass();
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
                                    rr1 rr1Var5 = rr1Var4;
                                    if (!z5) {
                                        rr1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        rr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    rr1 rr1Var6 = rr1Var4;
                                    if (!z6) {
                                        rr1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        rr1Var6.getClass();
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
            if (!chatFull2.can_delete_channel && ne2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || ne2.t0(chat4)) {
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
            kp0 kp0Var = new kp0(getParentActivity(), this.Da);
            this.k2 = kp0Var;
            this.b1.addView(kp0Var, sye.o(-1, -2));
            this.b1.i(10, this.k2);
            this.b1.h(this.k2);
        }
    }

    public final ArrayList R6() {
        ku1 ku1Var = this.D0;
        if (ku1Var != null) {
            return ku1Var.Q;
        }
        return null;
    }

    public final boolean R7() {
        if (this.g2 != null && this.s4 == 0) {
            return true;
        }
        return false;
    }

    public final void R8(ArrayList arrayList, long j, vz9 vz9Var, boolean z, int i) {
        if (z) {
            cda.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            ol.e3(new uo0(this, j, (byte) 3), 400L);
            vz9Var.dismiss();
        }
    }

    public final void R9(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        pq8 pq8Var = new pq8(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            pq8Var.u2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        af0 af0Var = new af0(getParentActivity());
        bm bmVar = new bm(ol.M(160.0f), 4, af0Var, false);
        af0Var.setImageDrawable(bmVar);
        af0Var.addOnAttachStateChangeListener(new gq1(bmVar, (byte) 0));
        bmVar.j(j, false);
        pq8Var.v2 = true;
        pq8Var.s2 = af0Var;
        showDialog(pq8Var);
    }

    public final void Ra(View view, float f, float f2, boolean z) {
        s87 s87Var;
        int i;
        int i2;
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            s87Var = ld2Var.getMessageObject();
            ld2Var.h1 = f;
            ld2Var.i1 = f2;
            j77 j77Var = ld2Var.jb;
            float f3 = ld2Var.i1;
            j77Var.h = ld2Var.getTranslationX() + f;
            j77Var.i = f3;
            j77Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof em1) {
            s87Var = ((em1) view).getMessageObject();
        } else {
            s87Var = null;
        }
        int Z6 = Z6(s87Var);
        if ((s87Var == null || ((i2 = s87Var.D) != 30 && i2 != 18 && i2 != 25)) && Z6 >= 2 && Z6 != 20 && Z6 != 21) {
            if (s87Var == null || ((i = s87Var.D) != 27 && i != 30 && !s87Var.W4() && !s87Var.q4() && !s87.c3(s87Var.k))) {
                D4(s87Var, z, true);
                Kc();
                Gd(false);
            }
        }
    }

    public final void Rb() {
        s87 s87Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.o6;
            if (s87Var == null && sparseArrayArr[i].size() != 0) {
                s87Var = (s87) this.G6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        if (getParentActivity() != null && s87Var != null && ((s87.Q4(s87Var.k) || s87Var.g4()) && s87Var.F0() != null)) {
            TLRPC.Document F0 = s87Var.F0();
            pe4.H(this.currentAccount);
            File L = pe4.L(F0, null, false, true);
            TLRPC.Message message = s87Var.k;
            if (message != null && message.attachPath != null && (L == null || !L.exists())) {
                L = new File(s87Var.k.attachPath);
            }
            if (L != null && L.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!s87.K4(s87Var.k) && !s87Var.g4()) {
                    intent.setType(s87Var.t1());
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
                        ue4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(L));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, of6.M0(2131745174, null)), 500);
            }
        }
        B7();
        gd(0, true);
        Gd(false);
        td();
    }

    public final void Rc() {
        float f;
        int i;
        x21 x21Var;
        at1 at1Var;
        ns1 ns1Var;
        if (this.ca && this.A0 != null) {
            float f2 = 0.0f;
            if (this.Oa <= 0 || this.db != 0.0f) {
                float s7 = s7(ol.M(7.0f));
                if (this.Bb) {
                    f = ol.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(s7, f);
                zs1 zs1Var = this.D1;
                if (zs1Var != null) {
                    i = ol.M(zs1Var.F * 35.0f);
                } else {
                    i = 0;
                }
                float U6 = (U6() * ol.M(43.0f)) + max + i;
                float f3 = this.R9;
                this.S9 = U6;
                this.R9 = t7(e7c.a) + ol.M(4.0f) + this.U9 + U6;
                if (this.actionBar.getVisibility() == 0 || this.Ca != null) {
                    this.R9 += this.actionBar.getMeasuredHeight();
                }
                this.T9 = 0;
                this.R9 = this.R9 + this.Za + this.V9;
                if (this.db != 0.0f && (ns1Var = this.a0) != null && ns1Var.getVisibility() == 0) {
                    float f4 = this.R9;
                    float measuredHeight = this.db * (this.a0.getMeasuredHeight() - ol.M(44.0f));
                    this.R9 = f4 - measuredHeight;
                    f2 = measuredHeight;
                }
                em1 em1Var = this.o3;
                if (em1Var != null) {
                    em1Var.setTranslationY(((this.A0.getTranslationY() + this.R9) + this.Z9) - ol.M(30.0f));
                    float f5 = this.R9;
                    float f6 = this.Z9;
                    this.R9 = f5 + f6;
                    this.T9 = (int) (this.T9 + f6);
                }
                es1 es1Var = this.m3;
                if (es1Var != null) {
                    es1Var.setTranslationY((((this.A0.getTranslationY() - f2) + this.R9) + this.X9) - ol.M(4.0f));
                }
                Tc();
                wr1 wr1Var = this.A0;
                if (wr1Var != null && this.C0 != null && this.D0 != null) {
                    int paddingTop = wr1Var.getPaddingTop();
                    int paddingBottom = this.A0.getPaddingBottom();
                    z5();
                    if (this.A0.getPaddingTop() != paddingTop || this.A0.getPaddingBottom() != paddingBottom) {
                        P7();
                    }
                    this.A0.setTopGlowOffset((int) ((this.R9 - this.T9) - ol.M(4.0f)));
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
                    if (!j8() && !this.R4 && this.yb == 0 && this.c8 != null && this.A0 != null && ((at1Var = this.e2) == null || at1Var.getVisibility() != 0)) {
                        this.A0.scrollBy(0, (int) (f3 - this.R9));
                    }
                }
                this.ca = false;
                t31 t31Var = t31.x;
                if (t31Var != null && (x21Var = t31Var.e) != null) {
                    x21Var.updatePosition();
                }
                z5();
            }
        }
    }

    public final void S4() {
        if (this.ob) {
            return;
        }
        if (b8()) {
            ol.V2(getParentActivity(), this.classGuid);
        } else {
            ol.W2(getParentActivity(), this.classGuid);
        }
    }

    public final void S5() {
        if (getParentActivity() != null && getParentActivity() != null && this.Y1 == null) {
            d51 d51Var = new d51(this, getParentActivity(), this, this.Da, (byte) 1);
            this.Y1 = d51Var;
            d51Var.a1 = a();
            d51 d51Var2 = this.Y1;
            d51Var2.o1 = true;
            d51Var2.d3 = new st1(this);
        }
    }

    public final d25 S6() {
        bw1 bw1Var = this.Ca;
        if (bw1Var != null) {
            return bw1Var.S6();
        }
        return this.glassEngine;
    }

    public final void S8(rv0 rv0Var, String str) {
        if (yg7.s1(this.currentAccount).Q2(true)) {
            rv0Var.run();
            k11.o(getParentActivity(), str, false, null);
            return;
        }
        qj.l0(getParentActivity(), this.Da, str, true, new io1((byte) 0, rv0Var, this, str));
    }

    public final void S9(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        b3b v = b3b.v(this.currentAccount, false);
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
                File r0 = ol.r0(null, false);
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
                ue4.g(e, true);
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
                if (ne2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                vc8 vc8Var = new vc8(0, z, true, this);
                if (this.g4 == 9) {
                    vc8Var.J = (byte) 1;
                    vc8Var.K = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !ne2.N(chat) && this.e.slowmode_enabled) {
                        vc8Var.J = (byte) 10;
                        vc8Var.K = true;
                    } else {
                        if (this.H5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        vc8Var.J = b;
                        vc8Var.K = z2;
                    }
                }
                vc8Var.Y = new ks9(this, (byte) 17);
                presentFragment(vc8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File t0 = ol.t0(false);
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
                    ue4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void Sb(int i, s87 s87Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
        String M0 = of6.M0(2131745135, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                pdVar.U = of6.M0(2131754054, null);
            } else {
                String k = ttb.k(new StringBuilder("+"), getUserConfig().f().phone, ec8.g());
                TLRPC.User user2 = this.f;
                pdVar.U = ol.T2(of6.a0("AreYouSureShareMyContactInfoUser", null, 2131754052, k, ix2.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            pdVar.U = of6.M0(2131754055, null);
        }
        alertDialog$Builder.j(of6.M0(2131745176, null), new jf(this, i, s87Var, (byte) 3));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        showDialog(pdVar);
    }

    public final void Sc(boolean z) {
        zl6 zl6Var;
        ArrayList arrayList;
        boolean z2;
        ku1 ku1Var;
        ku1 ku1Var2;
        n87 n87Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        s87 s87Var;
        ArrayList arrayList2 = new ArrayList(gw6.d0(this.currentAccount).Z0);
        if (this.Lb == null) {
            this.Lb = new zl6();
        }
        zl6 zl6Var2 = this.Kb;
        if (zl6Var2 == null) {
            this.Kb = new zl6();
        } else {
            zl6Var2.b();
        }
        this.D0.Q.clear();
        this.Lb.b();
        zl6 zl6Var3 = null;
        zl6 zl6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            zl6Var = this.P6;
            arrayList = this.M6;
            z2 = true;
            if (i >= size) {
                break;
            }
            s87 s87Var2 = (s87) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    s87Var = (s87) arrayList.get(i2);
                    if (s87.B0(s87Var.k) == s87.B0(s87Var2.k) && s87Var.e1() == s87Var2.e1()) {
                        break;
                    }
                    i2++;
                } else {
                    s87Var = null;
                    break;
                }
            }
            if (s87Var2.m1 == 0) {
                if (s87Var == null) {
                    s87Var2.K(true);
                } else {
                    s87Var2.z0 = s87Var.z0;
                    s87Var2.y0 = s87Var.y0;
                }
            }
            if (s87Var != null) {
                s87Var2.n2 = s87Var.n2;
                if (this.D0.O && s87Var2.m1 != 0) {
                    s87Var.N(s87Var2);
                } else {
                    s87Var2.N(s87Var);
                }
            } else if (s87Var2.m1 == 0) {
                int i3 = Gd;
                Gd = i3 + 1;
                s87Var2.m1 = i3;
            }
            s87Var2.W2 = null;
            TLRPC.Message message2 = s87Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            s87Var2.O3();
            if (s87Var2.z2()) {
                n87 n87Var2 = (n87) zl6Var.f(s87Var2.d1());
                if (n87Var2 == null) {
                    n87Var2 = new n87();
                    n87Var2.n = this.pb;
                    long c1 = s87Var2.c1();
                    n87Var2.a = c1;
                    zl6Var.k(c1, n87Var2);
                } else if (zl6Var3 == null || zl6Var3.h(s87Var2.c1()) < 0) {
                    if (zl6Var4 == null) {
                        zl6Var4 = new zl6();
                    }
                    zl6Var4.k(s87Var2.c1(), n87Var2);
                }
                ArrayList arrayList3 = n87Var2.d;
                if (zl6Var3 == null) {
                    zl6Var3 = new zl6();
                }
                zl6Var3.k(n87Var2.a, n87Var2);
                if (n87Var2.d(s87Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((s87) arrayList3.get(i4)).e1() != s87Var2.e1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(s87Var2);
                            break;
                        }
                    }
                }
            } else if (s87Var2.d1() != 0) {
                s87Var2.k.grouped_id = 0L;
                s87Var2.e = 0L;
            }
            this.D0.Q.add(s87Var2);
            this.Lb.k(s87Var2.e1(), s87Var2);
            i++;
        }
        if (zl6Var3 != null) {
            for (int i5 = 0; i5 < zl6Var3.m(); i5++) {
                n87 n87Var3 = (n87) zl6Var3.n(i5);
                Collections.sort(n87Var3.d, new ta((byte) 20));
                n87Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.F3 != null && TextUtils.isEmpty(this.I3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                s87 s87Var3 = (s87) arrayList.get(i6);
                if (s87Var3 != null && (message = s87Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= s87Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.F3.f(s87Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(s87Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            s87 s87Var4 = (s87) arrayList4.get(i8);
            if (!this.Lb.d(s87Var4.e1())) {
                s87Var4.W2 = null;
                TLRPC.Message message3 = s87Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.D0.Q.add(s87Var4);
                this.Lb.k(s87Var4.e1(), s87Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.D0.Q.size();
            ku1Var = this.D0;
            if (i9 >= size2) {
                break;
            }
            s87 s87Var5 = (s87) ku1Var.Q.get(i9);
            if (s87Var5.z2() && (n87Var = (n87) zl6Var.f(s87Var5.c1())) != null) {
                ArrayList arrayList5 = n87Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    s87 s87Var6 = (s87) arrayList5.get(size3);
                    if (s87Var6 != s87Var5 && !this.Lb.d(s87Var6.e1())) {
                        this.D0.Q.add(i9, s87Var6);
                        this.Lb.k(s87Var6.e1(), s87Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(ku1Var.Q, new ta((byte) 21));
        s87 s87Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.D0.Q.size();
            ku1Var2 = this.D0;
            if (i10 >= size4) {
                break;
            }
            s87 s87Var8 = (s87) ku1Var2.Q.get(i10);
            if (this.pb && s87Var8 != null && i10 == 0) {
                Va(i10, s87Var8);
                i10++;
            }
            if (!this.pb && s87Var7 != null && s87Var8.X != s87Var7.X) {
                Va(i10, s87Var7);
                i10++;
            }
            zl6 zl6Var5 = this.Kb;
            int i11 = s87Var8.X;
            ArrayList arrayList6 = (ArrayList) zl6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = ig4.s(this.Kb, i11);
            }
            arrayList6.add(s87Var8);
            if (this.pb && s87Var7 != null && i11 != s87Var7.X) {
                Va(i10, s87Var8);
                i10++;
            }
            if (!this.pb && i10 >= this.D0.Q.size() - 1) {
                Va(this.D0.Q.size(), s87Var8);
                i10++;
            }
            i10++;
            s87Var7 = s87Var8;
        }
        ku1Var2.P = gw6.d0(this.currentAccount).Z1();
        if (z) {
            this.D0.O();
            this.D0.J(true);
            if (this.D0.O ? getMediaDataController().M0 == 0 || !this.D0.Q.isEmpty() : !this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                z2 = false;
            }
            sc(z2);
            if (this.A0 != null) {
                U5(false);
                if (this.D0.O ? getMediaDataController().M0 != 0 || !this.D0.Q.isEmpty() : this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                    this.f1.setVisibility(8);
                    this.A0.setEmptyView(null);
                    return;
                }
                this.A0.setEmptyView(this.f1);
                wr1 wr1Var = this.A0;
                wr1Var.O0(wr1Var.D1());
            }
        }
    }

    public final void T4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.T4():void");
    }

    public final void T5(s87 s87Var, n87 n87Var, boolean z) {
        in1 in1Var;
        if (s87Var == null) {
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
        in1 in1Var2 = new in1(this, (byte) 19);
        if (z) {
            in1Var = new in1(this, (byte) 20);
        } else {
            in1Var = null;
        }
        in1 in1Var3 = in1Var;
        qj.y(this, user, chat, encryptedChat, chatFull, j, s87Var, this.o6, n87Var, c, i, null, in1Var2, in1Var3, this.Da);
    }

    public final n87 T6(long j) {
        return (n87) this.P6.f(j);
    }

    public final boolean T7() {
        if (!lka.C0 && !this.Mb) {
            return false;
        }
        return true;
    }

    public final void T8(rv0 rv0Var, String str) {
        if (yg7.s1(this.currentAccount).Q2(false)) {
            rv0Var.run();
            getParentActivity();
            k11.p(str);
            return;
        }
        qj.l0(getParentActivity(), this.Da, str, false, new io1((byte) 1, rv0Var, this, str));
    }

    public final void T9(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = of6.M0(2131746005, null);
        if (ne2.p0(this.e)) {
            i = 2131746009;
        } else {
            i = 2131746010;
        }
        SpannableStringBuilder T2 = ol.T2(of6.a0(null, null, i, uh3.s(j)));
        if (l.longValue() > 0) {
            str = of6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        qj.f0(parentActivity, M0, T2, str, of6.M0(2131751774, null), new go1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void Ta(int r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.Ta(int):void");
    }

    public final boolean Tb() {
        if (U7() && this.F5 == null && this.H5 == null) {
            if (this.g4 != 8 && U7() && this.e != null) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.e.id, 1L);
                if (this.g4 != 8) {
                    if (f != null) {
                        if (f.closed && !ne2.i(this.currentAccount, this.e, f)) {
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
        ds1 ds1Var = this.n3;
        if (ds1Var == null) {
            return;
        }
        ds1Var.setTranslationX(n7() / 2.0f);
        this.n3.setTranslationY((((this.A0.getTranslationY() + this.R9) + this.Y9) - ol.M(4.0f)) + ol.M(28.0f));
        float i2 = Utilities.i(ol.y1(this.Y9, -this.n3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.n3.setAlpha(this.x3 * i2);
        ds1 ds1Var2 = this.n3;
        if (this.x3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        ds1Var2.setVisibility(i);
        float S1 = ol.S1(0.5f, 1.0f, i2);
        this.n3.setScaleX(S1);
        this.n3.setScaleY(S1);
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
                textView.setText(of6.M0(2131747928, null));
                this.q2.setTextSize(1, 14.0f);
                this.q2.setGravity(17);
                uub.X(this.q2, wtb.Zc, getResourceProvider());
                this.q2.setBackground(new tz9(this.q2, this.m1, ol.M(6.0f), getThemedPaint("paintChatActionBackground")));
                this.q2.setTypeface(ol.o());
                this.q2.setPadding(ol.M(10.0f), ol.M(2.0f), ol.M(10.0f), ol.M(3.0f));
                this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (a8()) {
                m69 m69Var = new m69(getParentActivity(), this.g4, this.s4, this.f4, getResourceProvider());
                this.j1 = m69Var;
                int M = ol.M(24.0f);
                m69 m69Var2 = this.j1;
                pu1 pu1Var = this.m1;
                Paint themedPaint = getThemedPaint("paintChatActionBackground");
                int i3 = wtb.a;
                m69Var.setBackground(new tz9(m69Var2, pu1Var, M, themedPaint));
                this.f1.addView(this.j1, sye.e(-2, -2, 17));
                this.l1.d(this.j1, this.m1, new on0((byte) 23), false);
            } else if (this.g4 == 6) {
                Activity parentActivity = getParentActivity();
                TL_account.TL_businessChatLink tL_businessChatLink = this.e4;
                rtb resourceProvider = getResourceProvider();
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
                textView2.setMaxWidth(ol.M(208.0f));
                textView2.setText(ol.T2(of6.M0(2131752675, null)));
                linearLayout.addView(textView2, sye.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                uub.X(textView3, i4, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(ol.M(208.0f));
                String str2 = tL_businessChatLink.link;
                p51[] p51VarArr = p51.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(wtb.Z(503316480, 503316480, 5, 5));
                textView3.setPadding(ol.M(7.0f), 0, ol.M(7.0f), 0);
                textView3.setOnClickListener(new t(tL_businessChatLink, this, (byte) 26));
                linearLayout.addView(textView3, sye.t(-2, -2, 49, 17, 0, 17, 17));
                this.k1 = linearLayout;
                linearLayout.setBackground(new tz9(this.k1, this.m1, ol.M(24.0f), getThemedPaint("paintChatActionBackground")));
                this.f1.addView(this.k1, sye.e(-2, -2, 17));
            } else if ((this.aa != null && this.f != null && !this.n) || (this.t8 != null && a() != getUserConfig().e() && ((this.t8.contact_require_premium && !getUserConfig().p()) || this.t8.send_paid_messages_stars > b3b.v(this.currentAccount, false).m().amount))) {
                this.h1 = new vq1(this, getParentActivity(), this.currentAccount, this.aa, this.Da);
                Vc();
                this.h1.setListener(new fm1(this, (byte) 0));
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
                    pu1 pu1Var2 = this.m1;
                    zv1 zv1Var = this.Da;
                    LinearLayout linearLayout3 = new LinearLayout(parentActivity2);
                    int M2 = ol.M(18.0f);
                    if (zv1Var != null) {
                        paint = zv1Var.e("paintChatActionBackground");
                    } else {
                        paint = null;
                    }
                    if (paint == null) {
                        paint = wtb.T0("paintChatActionBackground");
                    }
                    int i5 = wtb.a;
                    linearLayout3.setBackground(new tz9(linearLayout3, pu1Var2, M2, paint));
                    linearLayout3.setPadding(ol.M(16.0f), ol.M(12.0f), ol.M(16.0f), ol.M(12.0f));
                    linearLayout3.setOrientation(1);
                    af0 af0Var = new af0(parentActivity2);
                    if (wtb.g1(zv1Var)) {
                        i = wtb.Ja;
                    } else {
                        i = wtb.Zc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    np8.v(textView4, 1, 15.0f);
                    uub.X(textView4, i, zv1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(ol.M(210.0f));
                    textView4.setText(of6.M0(2131754257, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    uub.X(textView5, i, zv1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(ol.M(160.0f));
                    textView5.setText(of6.M0(2131743662, null));
                    linearLayout3.addView(af0Var, sye.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout3.addView(textView4, sye.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout3.addView(textView5, sye.r(-2, -2, 1));
                    TLRPC.Document V = gw6.d0(xgc.t0).V("🥳");
                    if (V != null) {
                        bmb d = mr3.d(V.thumbs, wtb.c7, 0.2f, false);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        af0Var.o(cr5.b(V), null, "tgs", d, null);
                    }
                    this.f1.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!j8() && this.g4 == 0 && (((user2 = this.f) != null && user2.self) || ((chat = this.e) != null && chat.creator && !ne2.V(chat)))) {
                    Activity parentActivity3 = getParentActivity();
                    pu1 pu1Var3 = this.m1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    v92 v92Var = new v92(parentActivity3, pu1Var3, i2, this.Da);
                    this.n1 = v92Var;
                    this.f1.addView(v92Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.n1.setStatusText(ol.T2(of6.M0(2131749184, null)));
                    }
                } else {
                    if (j8() && this.g4 == 0) {
                        str = this.v4 ? of6.M0(2131747944, null) : of6.M0(2131747886, null);
                    } else if (this.g4 == 1) {
                        str = of6.M0(2131747879, null);
                    } else {
                        TLRPC.User user3 = this.f;
                        if (user3 != null) {
                            long j = user3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && yg7.J2(user3)) {
                                str = of6.M0(2131749295, null);
                            }
                        }
                        if (this.g4 != 8 && ((user = this.f) == null || user.self || user.deleted || this.n)) {
                            str = of6.M0(2131747911, null);
                        }
                    }
                    if (str == null) {
                        this.h1 = new wq1(this, getParentActivity(), this.currentAccount, this.aa, this.Da);
                        Vc();
                        this.h1.setListener(new fm1(this, (byte) 1));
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
                    this.q2.setBackground(new tz9(this.q2, this.m1, ol.M(30.0f), getThemedPaint("paintChatActionBackground")));
                    this.q2.setTypeface(ol.o());
                    this.q2.setPadding(ol.M(9.0f), ol.M(2.0f), ol.M(9.0f), ol.M(3.0f));
                    this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.n1 = new v92(getParentActivity(), this.m1, 0, this.Da);
                int i6 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                v92 v92Var2 = this.n1;
                TLRPC.User user4 = this.f;
                if (i6 == 0) {
                    v92Var2.setStatusText(of6.a0(null, null, 2131751090, lhc.k(user4, true)));
                } else {
                    v92Var2.setStatusText(of6.a0(null, null, 2131751091, lhc.k(user4, true)));
                }
                this.f1.addView(this.n1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final float U6() {
        bw1 bw1Var = this.Ca;
        if (bw1Var != null) {
            this = bw1Var;
        }
        ks1 ks1Var = this.E1;
        if (ks1Var == null) {
            return 0.0f;
        }
        return ks1Var.b;
    }

    public final boolean U7() {
        if (!ne2.c0(this.e) || this.x4) {
            if (ne2.p0(this.e) && c() == 0 && !this.i4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void U8(java.lang.String r9, defpackage.s87 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.U8(java.lang.String, s87, boolean):void");
    }

    public final void U9(long j, long j2) {
        b3b.v(this.currentAccount, false).z(j, j2, new tn1(this, j, j2, (byte) 0));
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
                if ((eVar instanceof bw1) && ((bw1) eVar).l6 == this.y8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = uh3.B(this.y8);
                long j = this.y8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = uh3.D(j);
                    long j2 = this.y8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                B4();
                presentFragment(new bw1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final void Ub() {
        if (getParentActivity() == null) {
            return;
        }
        b41.b0(this).t(of6.M0(2131743474, null), this.Da).j();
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
                xq1 xq1Var = new xq1(this, getResourceProvider(), getParentActivity());
                this.i1 = xq1Var;
                d5f.b(xq1Var, 0.02f, 1.2f);
                this.i1.setOnClickListener(new mm1(this, (byte) 14));
            }
            xq1 xq1Var2 = this.i1;
            if (xq1Var2 != null) {
                if (!z) {
                    xq1Var2.setVisibility(8);
                    return;
                }
                xq1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.t8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.t8.business_intro.title)) {
                    i = 2131749247;
                } else {
                    i = 2131749248;
                }
                String a0 = of6.a0(null, null, i, lhc.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    px8 px8Var = new px8(a0.substring(indexOf2, indexOf));
                    if (px8Var.c != -1) {
                        px8Var.c = -1;
                        px8Var.invalidateSelf();
                    }
                    px8Var.a(503316480);
                    px8Var.setBounds(0, 0, px8Var.getIntrinsicWidth(), ol.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(px8Var), indexOf2, indexOf, 33);
                }
                this.i1.setCustomText(spannableStringBuilder);
                this.i1.setOverrideTextMaxWidth(ek5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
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
            ol.u1(getParentActivity().getCurrentFocus());
            i86.i1(this, this.S1, this.T1, this.l6, false);
        }
        return z;
    }

    public final int V6(s87 s87Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        ld2 ld2Var = this.K9;
        if (ld2Var == null) {
            ld2 ld2Var2 = new ld2(getParentActivity(), this.currentAccount, true, this.bb, this.Da);
            this.K9 = ld2Var2;
            ld2Var = ld2Var2;
        }
        if (this.e == null && !lhc.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        ld2Var.i6 = z2;
        ld2 ld2Var3 = this.K9;
        int i = this.g4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        ld2Var3.k6 = z3;
        if (i == 3 && this.ob) {
            z4 = true;
        } else {
            z4 = false;
        }
        ld2Var3.l6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        ld2Var3.m6 = z5;
        if (ne2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        ld2Var3.n6 = z6;
        this.K9.Z6 = R7();
        this.K9.a7 = e8();
        this.K9.b7 = d8();
        return this.K9.r0(s87Var, (n87) this.P6.f(s87Var.c1()), z);
    }

    public final boolean V7() {
        return lhc.w(this.f);
    }

    public final void V8(String str) {
        o.c(str, this.currentAccount, this.m1, null, this.Da);
    }

    public final void V9(ArrayList arrayList) {
        i7c i7cVar;
        if (arrayList != null && (i7cVar = this.g2) != null && i7cVar.U) {
            for (int i = 0; i < arrayList.size(); i++) {
                s87 s87Var = (s87) arrayList.get(i);
                if (s87Var != null && s87Var.D == 36) {
                    TLRPC.MessageMedia n1 = s87.n1(s87Var.k);
                    ConcurrentHashMap concurrentHashMap = b7d.a;
                    if (n1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!s87Var.U2) {
                            s87Var.U2 = true;
                            s87Var.n0(null);
                        }
                    }
                }
                if (s87Var != null && s87Var.P2() && !s87Var.O3() && s87Var.c1() != 0 && !s87Var.U2) {
                    s87Var.U2 = true;
                    s87Var.n0(null);
                }
            }
        }
    }

    public final void Va(int i, s87 s87Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = of6.u(s87Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(s87Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        s87 s87Var2 = new s87(this.currentAccount, tL_message, false, false);
        s87Var2.D = 10;
        s87Var2.U = 1;
        s87Var2.l0 = true;
        s87Var2.m1 = r7(s87Var.X);
        this.D0.Q.add(i, s87Var2);
    }

    public final void Vb(ld2 ld2Var) {
        if (getParentActivity() != null && ld2Var != null && ld2Var.P9 != null && ld2Var.getPrimaryMessageObject() != null && ld2Var.getPrimaryMessageObject().k != null && ld2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().Y3.getBoolean("bizbothint", false)) {
            getMessagesController().Y3.edit().putBoolean("bizbothint", true).apply();
            if (!this.Jb) {
                this.Jb = true;
                if (this.O1 != null) {
                    return;
                }
                ek5 ek5Var = new ek5(getParentActivity(), 3);
                ek5Var.q(true);
                ek5Var.L = Layout.Alignment.ALIGN_NORMAL;
                ek5Var.d = -1L;
                ek5Var.U = true;
                ek5Var.e = true;
                ek5Var.j(true);
                ek5Var.r(8.0f);
                this.O1 = ek5Var;
                ek5Var.u(ol.T2(of6.M0(2131748341, null)));
                this.O1.l(this.L);
                ek5 ek5Var2 = this.O1;
                ek5Var2.h = ek5.a(ek5Var2.getText(), this.O1.getTextPaint());
                this.m1.addView(this.O1, sye.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.m1.post(new kk1(this, ld2Var, (byte) 5));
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
        if (ne2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().u1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !ne2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = of6.a0(null, null, 2131743988, uh3.s(-j2), of6.E(j, ','));
                } else {
                    a0 = of6.a0(null, null, 2131743971, uh3.s(-j2));
                }
                SpannableStringBuilder R2 = ol.R2(e5b.U0(a0, 1.0f, null));
                if (i2 > 0) {
                    str = of6.M0(2131748215, null);
                }
                this.h1.b(true, true, R2, str, new View.OnClickListener(this) {
                    public final bw1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r4;
                        long j3 = j;
                        bw1 bw1Var = this.b;
                        switch (b) {
                            case 0:
                                bw1Var.I9(j3);
                                return;
                            default:
                                bw1Var.J9(j3);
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
                    nb2 nb2Var = this.h1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().L3()) {
                        i = 2131748324;
                    } else {
                        i = 2131748325;
                    }
                    nb2Var.b(z2, false, ol.T2(of6.a0(null, null, i, uh3.s(this.l6))), of6.M0(2131748281, null), new v10((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    nb2 nb2Var2 = this.h1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nb2Var2.b(z, false, ol.R2(e5b.U0(of6.a0(null, null, 2131748323, uh3.s(this.l6), of6.E(this.t8.send_paid_messages_stars, ',')), 1.0f, null)), of6.M0(2131748215, null), new View.OnClickListener(this) {
                        public final bw1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r4;
                            long j32 = j3;
                            bw1 bw1Var = this.b;
                            switch (b) {
                                case 0:
                                    bw1Var.I9(j32);
                                    return;
                                default:
                                    bw1Var.J9(j32);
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
        ld2 ld2Var;
        zt1 zt1Var;
        int i;
        if (!this.Kc && this.U3 && this.A0.H && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof ld2) {
                        ld2Var = (ld2) childAt;
                        if (ld2Var.getMessageObject() != null && ld2Var.getMessageObject().k != null && ld2Var.getMessageObject().k.video_processing_pending) {
                            if (ld2Var.getCurrentPosition() != null) {
                                if (ld2Var.getMessageObject() != null && (ld2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = ld2Var.getCurrentPosition().l;
                                    if (ld2Var.getMessageObject().O3()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            ld2Var.getLocationInWindow(iArr);
                            float timeY = ld2Var.getTimeY() + iArr[1];
                            if (timeY >= ol.M(240.0f) && timeY <= (ol.q.y - ol.M(25.0f)) - ol.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    ld2Var = null;
                    break;
                }
            }
            if (ld2Var != null) {
                this.Kc = true;
                zt1 zt1Var2 = new zt1(this, getParentActivity());
                zt1Var2.q(true);
                zt1Var2.L = Layout.Alignment.ALIGN_CENTER;
                zt1Var2.d = 3500L;
                zt1Var2.U = true;
                zt1Var2.e = true;
                zt1Var2.h = ol.M(150.0f);
                zt1Var2.r(8.0f);
                this.Q1 = zt1Var2;
                zt1Var2.u(of6.M0(2131743239, null));
                this.Q1.l(this.L);
                this.m1.addView(this.Q1, sye.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                ld2Var.getLocationInWindow(iArr);
                this.R1 = ld2Var.getTimeY() + iArr[1];
                this.Q1.setTranslationY(((-zt1Var.getTop()) - ol.M(120.0f)) + this.R1);
                this.Q1.p(0.0f, (ld2Var.Q9 / 2.0f) + (-ol.M(16.0f)) + iArr[0] + ld2Var.S9);
                this.Q1.w();
                return;
            }
            ol.r(new lz(this, (byte) 11));
            ol.e3(new lz(this, (byte) 11), 2000L);
        }
    }

    public final void W5() {
        if (this.X3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.g4;
        if (i == 3) {
            tL_message.message = of6.M0(2131745609, null);
        } else if (i == 9) {
            tL_message.message = of6.M0(2131742437, null);
        } else {
            tL_message.message = of6.M0(2131752644, null);
        }
        tL_message.id = 0;
        s87 s87Var = new s87(this.currentAccount, tL_message, false, false);
        this.X3 = s87Var;
        s87Var.D = 10;
        s87Var.U = 1;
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
            intent.putExtra("sms_body", ix2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void W9() {
        this.R4 = true;
        if (this.E6) {
            oj7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new k40(messagesStorage, c(), this.l6, new do1(this, (byte) 1), (byte) 11));
            return;
        }
        oj7 messagesStorage2 = getMessagesStorage();
        TLRPC.TL_messages_getUnreadMentions tL_messages_getUnreadMentions = new TLRPC.TL_messages_getUnreadMentions();
        tL_messages_getUnreadMentions.peer = getMessagesController().j1(this.l6);
        tL_messages_getUnreadMentions.limit = 1;
        if (this.x4) {
            tL_messages_getUnreadMentions.top_msg_id = (int) this.s4;
            tL_messages_getUnreadMentions.flags |= 1;
        }
        tL_messages_getUnreadMentions.add_offset = this.D6 - 1;
        getConnectionsManager().sendRequest(tL_messages_getUnreadMentions, new xl(this, messagesStorage2, (byte) 15));
    }

    public final void Wa(Bundle bundle, s87 s87Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && ne2.V(chat) && !ne2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().M0(Long.valueOf(this.e.linked_monoforum_id)) != null && !ne2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                yg7 messagesController = getMessagesController();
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
        TLRPC.Message message = s87Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = uh3.n(peer);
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
            if (!chat.in_news && ne2.r0(chat)) {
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
                ss1 ss1Var = this.E0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ss1Var, property, 0.1f);
                ss1 ss1Var2 = this.E0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ss1Var2, property2, 0.1f);
                ss1 ss1Var3 = this.E0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(ss1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.J0, property, 1.0f), ObjectAnimator.ofFloat(this.J0, property2, 1.0f), ObjectAnimator.ofFloat(this.J0, property3, 1.0f));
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
        ss1 ss1Var4 = this.E0;
        if (!z && !this.F0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        ss1Var4.setVisibility(i2);
        ma6 ma6Var = this.G0;
        if (z || !this.F0) {
            i4 = 4;
        }
        ma6Var.setVisibility(i4);
        ss1 ss1Var5 = this.E0;
        if (!z && !this.F0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        ss1Var5.setScaleX(f3);
        ma6 ma6Var2 = this.G0;
        if (!z && this.F0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        ma6Var2.setScaleX(f4);
        ss1 ss1Var6 = this.E0;
        if (!z && !this.F0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        ss1Var6.setScaleY(f5);
        ma6 ma6Var3 = this.G0;
        if (!z && this.F0) {
            f8 = 1.0f;
        }
        ma6Var3.setScaleY(f8);
        ss1 ss1Var7 = this.E0;
        if (!z && !this.F0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        ss1Var7.setAlpha(f6);
        ma6 ma6Var4 = this.G0;
        if (!z && this.F0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        ma6Var4.setAlpha(f7);
    }

    public final void Wc(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.Wc(boolean):void");
    }

    public final void X4(boolean z) {
        if (this.f7 == 0) {
            if (z && !this.g7.isEmpty()) {
                this.f7 = System.currentTimeMillis();
            } else {
                this.f7 = 1L;
            }
            g8();
            wr1 wr1Var = this.A0;
            if (wr1Var != null) {
                wr1Var.invalidate();
            }
        }
    }

    public final void X5() {
        if (this.Y3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = of6.M0(2131742438, null);
        tL_message.id = 0;
        s87 s87Var = new s87(this.currentAccount, tL_message, false, false);
        this.Y3 = s87Var;
        s87Var.D = 10;
        s87Var.U = 1;
    }

    public final maa X6() {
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
        return new maa(obj);
    }

    public boolean X7() {
        if (this.m1.getKeyboardHeight() > ol.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void X8(TLRPC.ReactionCount reactionCount) {
        M5(true);
        z1a.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Da);
    }

    public final void X9(boolean z) {
        TLRPC.Chat chat;
        if (this.Ga == null && (chat = this.e) != null && ne2.k(chat) && this.a0 != null && !ne2.p0(this.e)) {
            TLRPC.TL_channels_sendAsPeers L1 = getMessagesController().L1(this.l6, false);
            this.Ga = L1;
            if (L1 != null) {
                this.a0.I2(false, z);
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
        String M0 = of6.M0(2131752686, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131752687, null);
        alertDialog$Builder.j(of6.M0(2131751363, null), new ae(runnable, (byte) 5));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, getResourceProvider());
        }
    }

    public final void Xc() {
        s87 s87Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                wr1 wr1Var = this.A0;
                if (wr1Var != null) {
                    int childCount = wr1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.A0.getChildAt(i);
                        if (childAt instanceof ld2) {
                            s87Var = ((ld2) childAt).getMessageObject();
                        } else {
                            s87Var = null;
                        }
                        if (s87Var != null && s87Var.e1() < 0) {
                            long j = s87Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.y();
                return;
            }
            s87 s87Var2 = SecretMediaViewer.d().g0;
            if (s87Var2 != null && !s87Var2.N3()) {
                MediaController.y();
                s87Var2.e1();
            }
        }
    }

    public final void Y4(CharSequence charSequence) {
        boolean z;
        TLRPC.WebPage webPage;
        s87 s87Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        s87 s87Var2 = this.H5;
        if (s87Var2 != null && (message = s87Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.x5 != null && s87Var2 != null) {
            int i = s87Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.Y5) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            ol.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            ue4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (w87.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        ue4.g(e2, true);
                    }
                }
                if (z) {
                    this.Y5 = null;
                    ns1 ns1Var = this.a0;
                    if (ns1Var != null) {
                        ns1Var.M3 = null;
                        ns1Var.N3 = true;
                    }
                    w87 w87Var = this.x5;
                    if (w87Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = ns1Var.getFieldText();
                        s87 s87Var3 = this.F5;
                        if (s87Var3 == this.m4) {
                            s87Var = null;
                        } else {
                            s87Var = s87Var3;
                        }
                        w87Var.e(i2, null, fieldText, s87Var, this.D5, this.H5);
                    }
                    B6();
                    D6();
                }
            }
        }
    }

    public final boolean Y5(android.view.View r91, boolean r92, boolean r93, float r94, float r95, boolean r96, boolean r97, boolean r98) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.Y5(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final boolean Y7() {
        if (ne2.V(this.e) && !j8() && this.g4 == 0 && getMessagesController().D3()) {
            return true;
        }
        return false;
    }

    public final void Y8(ld2 ld2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        by5 L = by5.L(this, ld2Var);
        vz9 vz9Var = new vz9(getParentActivity(), this.Da);
        L.p = new en1(vz9Var, (byte) 0);
        if (z && getMessagesController().l4.w0.f) {
            L.b(2131231281, of6.M0(2131742634, null), new im1(this, str, (byte) 4), false);
        }
        L.b(2131232111, of6.M0(2131742789, null), new nn1(this, vz9Var, str, (byte) 1), false);
        if (z) {
            L.b(2131232362, of6.M0(2131742507, null), new im1(this, str, (byte) 5), false);
            L.k();
            TLRPC.User user = userArr[0];
            if (user != null) {
                L.j(this.currentAccount, user.id, new kk1(this, userArr, (byte) 6));
            } else {
                L.p(13, -1, of6.M0(2131742835, null));
            }
        }
        vz9Var.e(L);
        vz9Var.f(ld2Var, characterStyle, null, false);
        showDialog(vz9Var);
    }

    public final void Y9(s87 s87Var, boolean z, boolean z2) {
        if (s87Var != null && s87Var.q4()) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = s87Var.R0;
            tL_messages_clickSponsoredMessage.media = z;
            tL_messages_clickSponsoredMessage.fullscreen = z2;
            getConnectionsManager().sendRequest(tL_messages_clickSponsoredMessage, null);
        }
    }

    public final void Ya() {
        zr1 zr1Var;
        if (this.yb != 0 && !this.wb && (zr1Var = this.C0) != null) {
            zr1Var.G = true;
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
            cn9.p(textPaint, ol.M(15.0f));
            int i3 = 0;
            SpannableStringBuilder T2 = ol.T2(of6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, ol.M(120.0f), TextUtils.TruncateAt.END)));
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
                b41 b0 = b41.b0(this);
                b0.getClass();
                aj8 aj8Var = new aj8(b0.X(), b0.c, null, T2);
                aj8Var.c.f(i3, 24, 24, null);
                t31 b = b0.b(aj8Var, 1780);
                b.l = true;
                x21 x21Var = b.e;
                x21Var.pillStyle = true;
                x21Var.f();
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
            b41 b02 = b41.b0(this);
            b02.getClass();
            t31 b2 = b02.b(new aj8(b02.X(), b02.c, mutate, T2), 1780);
            b2.l = true;
            x21 x21Var2 = b2.e;
            x21Var2.pillStyle = true;
            x21Var2.f();
            b2.a = 1313167187;
            b2.j();
        }
    }

    public final void Yc(s87 s87Var, boolean z) {
        if (this.D0 == null) {
            return;
        }
        getNotificationCenter().d(new ce7(this, s87Var, z, (byte) 9));
    }

    public final void Z4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.Z4():void");
    }

    public final int Z6(defpackage.s87 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.Z6(s87):int");
    }

    public final boolean Z7() {
        if (this.e != null) {
            return getMessagesController().m2(this.e);
        }
        yg7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.t8;
        messagesController.getClass();
        return yg7.P2(userFull);
    }

    public final void Z8(Object[] objArr, mab mabVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                b41 b41Var = new b41(mabVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744487;
                } else {
                    i = 2131744488;
                }
                t31 q = b41Var.q(document, of6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final dr1 Z9(ld2 ld2Var, CharacterStyle characterStyle) {
        j11 j11Var = this.tc;
        if (j11Var != null) {
            j11Var.a(true);
            this.tc = null;
        }
        if (characterStyle != null && ld2Var != null && ld2Var.getMessageObject() != null) {
            dr1 dr1Var = new dr1(this, ld2Var.getMessageObject().e1(), characterStyle, ld2Var, (byte) 0);
            this.tc = dr1Var;
            return dr1Var;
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
        gw6 mediaDataController = getMediaDataController();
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
            boolean n0 = ne2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (ne2.N(chat2)) {
                    xf5 xf5Var = new xf5(a());
                    xf5Var.m0 = this;
                    presentFragment(xf5Var);
                    return;
                }
                return;
            } else if (ne2.w(1, chat2)) {
                xi1 xi1Var = new xi1(a());
                xi1Var.m0 = this;
                presentFragment(xi1Var);
                return;
            } else {
                return;
            }
        }
        this.Aa = new eg2(this, this.Da);
        this.A0.setOnInterceptTouchListener(new on0((byte) 24));
        Ib(this.m1, false);
        showDialog(this.Aa, new lm1(this, (byte) 1));
    }

    public final void Zc(s87 s87Var, boolean z) {
        s87 s87Var2;
        if (this.D0 != null && this.fragmentView != null) {
            n87 n87Var = (n87) this.P6.f(s87Var.c1());
            if (n87Var != null) {
                ArrayList arrayList = n87Var.d;
                yr1 yr1Var = this.B0;
                if (yr1Var != null) {
                    yr1Var.U(n87Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((s87) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((s87) arrayList.get(i)).H = true;
                    }
                }
                this.D0.J(true);
                return;
            }
            s87 s87Var3 = (s87) this.G6[0].get(s87Var.e1());
            if (z) {
                s87Var.M1 = true;
                s87Var.H = true;
            }
            if (this.D0.O) {
                zl6 zl6Var = this.Lb;
                if (zl6Var != null) {
                    s87Var2 = (s87) zl6Var.f(s87Var.e1());
                } else {
                    s87Var2 = null;
                }
                int indexOf = this.D0.Q.indexOf(s87Var2);
                if (s87Var2 != null && z) {
                    s87Var2.M1 = true;
                    s87Var2.H = true;
                }
                if (indexOf >= 0) {
                    ku1 ku1Var = this.D0;
                    ku1Var.g(ku1Var.K + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.M6.indexOf(s87Var3);
            if (indexOf2 >= 0) {
                ku1 ku1Var2 = this.D0;
                ku1Var2.g(ku1Var2.K + indexOf2);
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
        le2 le2Var = this.p8;
        if (le2Var != null && (((str = this.z8) != null || this.A8) && this.f6)) {
            arc.l(this.e, str, this.r8, Boolean.valueOf(!le2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z8 = null;
            this.A8 = false;
            return;
        }
        if (this.z8 != null && z && (chatFull = this.s8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            wt2.v(null, 2131748656, b41.b0(this), 2131624080, 36);
            this.z8 = null;
        }
        this.q8 = !this.f6;
    }

    public final dj8 a6(View view, mj1 mj1Var) {
        im0 im0Var;
        y25 y25Var;
        yl0 k;
        jra simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        a35 a35Var = this.K;
        if (a35Var != null) {
            a35 a35Var2 = this.J;
            if (a35Var2 == null) {
                a35Var2 = a35Var;
            }
            y25 y25Var2 = new y25(a35Var2, a35Var);
            im0Var = new im0(y25Var2, y25Var2, y25Var2);
            im0Var.k = true;
            im0Var.j = S6();
            yoc yocVar = this.l1;
            bw1 bw1Var = this.Ca;
            if (bw1Var == null) {
                bw1Var = this;
            }
            pu1 pu1Var = bw1Var.m1;
            im0Var.h = yocVar;
            im0Var.i = pu1Var;
            im0Var.g = this.F;
            y25Var = y25Var2;
        } else {
            im0Var = this.M;
            y25Var = null;
        }
        im0 im0Var2 = im0Var;
        if (im0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = h0e.k(this.Da);
        }
        return new dj8(getParentActivity(), view, mj1Var, simpleMenuOverlay, im0Var2, y25Var, k, this.x, this.Da);
    }

    public final int a7() {
        qo5 qo5Var = this.parentLayout;
        int i = 0;
        if (qo5Var == null || qo5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof bw1) && ((bw1) eVar).l6 == this.l6) {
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
        qo5 qo5Var = this.parentLayout;
        if (qo5Var == null) {
            return;
        }
        e backgroundFragment = qo5Var.getBackgroundFragment();
        if (backgroundFragment instanceof bw1) {
            bw1 bw1Var = (bw1) backgroundFragment;
            if (bw1Var.a() == this.l6) {
                finishFragment();
                bw1Var.k(i, 0, true, 0, true, 0);
                return;
            }
        }
        presentFragment(fa(i, this.l6));
    }

    public final void aa(s87 s87Var) {
        if (s87Var != null && s87Var.q4() && !s87Var.u0) {
            s87Var.u0 = true;
            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
            tL_messages_viewSponsoredMessage.random_id = s87Var.R0;
            getConnectionsManager().sendRequest(tL_messages_viewSponsoredMessage, null);
            getMessagesController().getClass();
        }
    }

    public final void ab(s87 s87Var) {
        if (s87Var == this.Fc) {
            this.Fc = null;
            zd(true);
            return;
        }
        vg7 N1 = getMessagesController().N1(this.l6);
        if (N1 != null) {
            N1.a.remove(s87Var);
        }
    }

    public final void ac(boolean r31, defpackage.s87 r32, defpackage.s87 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.qv1 r38, boolean r39, long r40, defpackage.db7 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.ac(boolean, s87, s87, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, qv1, boolean, long, db7, boolean):void");
    }

    public final void ad() {
        m8 m8Var;
        int i;
        if (this.h != null) {
            return;
        }
        wr1 wr1Var = this.A0;
        fs1 fs1Var = this.X1;
        if ((fs1Var != null && fs1Var.K) || ((m8Var = this.i9) != null && m8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        wr1Var.setImportantForAccessibility(i);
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
        ada d = ada.d(messageMedia, this.l6, this.F5, this.m4, null, null, z, i2);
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
        if (this.N1 == null && ne2.n0(this.e) && (N0 = getMessagesController().N0(this.e.id)) != null && this.a0 != null && getParentActivity() != null && (stickerSet = N0.emojiset) != null) {
            rs1 rs1Var = this.d1;
            if (rs1Var == null || rs1Var.getVisibility() != 0) {
                gk5 gk5Var = gk5.n;
                if (gk5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (a0 = getMediaDataController().a0(stickerSet)) != null && !a0.documents.isEmpty()) {
                        j = a0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        gk5Var.b();
                        ek5 ek5Var = new ek5(getParentActivity(), 3);
                        this.N1 = ek5Var;
                        ek5Var.j(true);
                        this.N1.q(true);
                        ek5 ek5Var2 = this.N1;
                        ek5Var2.L = Layout.Alignment.ALIGN_CENTER;
                        ek5Var2.r(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new om(j, this.N1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new ydc(ol.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.N1.u(ol.H2(of6.M0(2131749188, null), spannableStringBuilder, "%s"));
                        ek5 ek5Var3 = this.N1;
                        ek5Var3.h = ek5.a(ek5Var3.getText(), this.N1.getTextPaint());
                        ek5 ek5Var4 = this.N1;
                        ek5Var4.d = -1L;
                        ek5Var4.setPadding(ol.M(6.0f), 0, ol.M(6.0f), 0);
                        this.N1.l(this.L);
                        ol.e3(new lz(this, (byte) 6), 300L);
                    }
                }
            }
        }
    }

    public final void b6() {
        if (this.h == null && this.M2 == null && getParentActivity() != null) {
            nt1 nt1Var = new nt1(this, getParentActivity());
            this.M2 = nt1Var;
            nt1Var.setTag(1);
            this.b1.addView(this.M2, sye.o(-1, 48));
            this.b1.i(1, this.M2);
            this.b1.h(this.M2);
            this.M2.setOnClickListener(new mm1(this, (byte) 11));
            this.M2.setEnabled(!isInPreviewMode());
            this.M2.setBackground(wtb.L0(false));
            lj8 lj8Var = new lj8(getParentActivity(), this.Da);
            this.O2 = lj8Var;
            this.M2.addView(lj8Var, sye.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.M2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.U2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.U2.setTextColor(getThemedColor(wtb.We));
            this.U2.setTypeface(ol.o());
            this.M2.addView(this.U2, sye.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                aw1 aw1Var = new aw1(this, getParentActivity());
                aw1[] aw1VarArr = this.R2;
                aw1VarArr[i] = aw1Var;
                aw1Var.setTextSize(14);
                uub.W(aw1VarArr[i], wtb.We, getResourceProvider());
                aw1VarArr[i].setTypeface(ol.o());
                this.M2.addView(aw1VarArr[i], sye.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                ot1 ot1Var = new ot1((byte) 0, getParentActivity(), this);
                tra[] traVarArr = this.S2;
                traVarArr[i] = ot1Var;
                ot1Var.setTextSize(14);
                uub.W(traVarArr[i], wtb.Xe, getResourceProvider());
                this.M2.addView(traVarArr[i], sye.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                pv1 pv1Var = new pv1(this, getParentActivity());
                pv1[] pv1VarArr = this.T2;
                pv1VarArr[i] = pv1Var;
                this.M2.addView(pv1Var, sye.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                pt1 pt1Var = new pt1(getParentActivity());
                af0[] af0VarArr = this.Q2;
                af0VarArr[i] = pt1Var;
                pt1Var.setBlurAllowed(true);
                af0VarArr[i].setRoundRadius(ol.M(2.0f));
                this.M2.addView(af0VarArr[i], sye.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    aw1VarArr[i].setVisibility(4);
                    pv1VarArr[i].setVisibility(4);
                    traVarArr[i].setVisibility(4);
                    af0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.a3 = imageView;
            imageView.setImageResource(2131232305);
            ImageView imageView2 = this.a3;
            int i2 = wtb.Ue;
            rtb resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.a3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.a3.setContentDescription(of6.M0(2131754718, null));
            this.a3.setVisibility(4);
            this.a3.setAlpha(0.0f);
            this.a3.setScaleX(0.4f);
            this.a3.setScaleY(0.4f);
            ImageView imageView4 = this.a3;
            int i3 = wtb.x7;
            uub.R(imageView4, wtb.f0(getThemedColor(i3) & 436207615, 1, -1), null, uub.g(i3, 25), getResourceProvider());
            this.M2.addView(this.a3, sye.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.a3.setOnClickListener(new mm1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.Y2 = imageView5;
            imageView5.setImageResource(2131231990);
            uub.s(this.Y2, i2, getResourceProvider(), mode);
            this.Y2.setScaleType(scaleType);
            this.Y2.setVisibility(8);
            this.Y2.setContentDescription(of6.M0(2131751998, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Da);
            this.Z2 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.Z2.setSize(ol.M(16.0f));
            this.Z2.setStrokeWidth(2.0f);
            this.Z2.setProgressColor(getThemedColor(wtb.Ve));
            this.M2.addView(this.Z2, sye.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            uub.R(this.Y2, wtb.f0(getThemedColor(i3) & 436207615, 1, ol.M(14.0f)), null, uub.g(i3, 25), getResourceProvider());
            this.M2.addView(this.Y2, sye.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.Y2.setOnClickListener(new mm1(this, (byte) 13));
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
            gg0 L6 = L6(i, false);
            if (L6 instanceof ld2) {
                ld2 ld2Var = (ld2) L6;
                fa9 fa9Var = ld2Var.O;
                TLRPC.MessagePeerReaction K1 = ld2Var.getMessageObject().K1();
                if (K1 != null && (fa9Var.H || K1.big)) {
                    aa9.d(this, null, L6, null, 0.0f, 0.0f, ea9.d(K1.reaction), this.currentAccount, !K1.big ? 1 : 0);
                    aa9.f();
                }
                fa9Var.H = false;
                s87 s87Var = ld2Var.T5;
                if (s87Var != null) {
                    s87Var.h5();
                }
            } else if (L6 instanceof em1) {
                em1 em1Var = (em1) L6;
                fa9 fa9Var2 = em1Var.F0;
                TLRPC.MessagePeerReaction K12 = em1Var.getMessageObject().K1();
                if (K12 != null && (fa9Var2.H || K12.big)) {
                    aa9.d(this, null, L6, null, 0.0f, 0.0f, ea9.d(K12.reaction), this.currentAccount, !K12.big ? 1 : 0);
                    aa9.f();
                }
                fa9Var2.H = false;
                s87 s87Var2 = em1Var.Q0;
                if (s87Var2 != null) {
                    s87Var2.h5();
                }
            }
        }
    }

    public final boolean ba() {
        s87 s87Var;
        sm smVar;
        s87 s87Var2;
        ImageReceiver photoImage;
        sm m;
        boolean z;
        ld2 ld2Var;
        boolean z2;
        if (this.A0 != null && ((s87Var = MediaController.y().v0) == null || s87.K4(s87Var.k))) {
            ek5 ek5Var = this.I2;
            ArrayList arrayList = null;
            if (ek5Var != null && ek5Var.W && (ld2Var = this.ac) != null) {
                ImageReceiver photoImage2 = ld2Var.getPhotoImage();
                smVar = photoImage2.m();
                if (smVar != null) {
                    s87Var2 = ld2Var.getMessageObject();
                    if (photoImage2.x() + ld2Var.getTop() > this.A0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.O8 = z2;
                } else {
                    s87Var2 = null;
                }
            } else {
                smVar = null;
                s87Var2 = null;
            }
            if (s87Var2 == null) {
                int childCount = this.A0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof ld2) {
                        ld2 ld2Var2 = (ld2) childAt;
                        s87 messageObject = ld2Var2.getMessageObject();
                        boolean g4 = messageObject.g4();
                        if (!messageObject.f4() && !messageObject.R4() && ((s87.K4(messageObject.k) || g4) && messageObject.r0 == null && (m = (photoImage = ld2Var2.getPhotoImage()).m()) != null)) {
                            float top = childAt.getTop() + photoImage.M0;
                            float f = photoImage.O0 + top;
                            if (f >= 0.0f && top <= this.A0.getMeasuredHeight()) {
                                if (s87Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.O8 = z;
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    s87Var2 = messageObject;
                                    smVar = m;
                                    break;
                                }
                                s87Var2 = messageObject;
                                smVar = m;
                            }
                        }
                    }
                    i++;
                }
            }
            if (s87Var2 != null && !MediaController.y().G(s87Var2)) {
                G7(true);
                if (s87Var2.g4()) {
                    boolean U = MediaController.y().U(s87Var2);
                    MediaController y = MediaController.y();
                    if (U) {
                        arrayList = j6(s87Var2, false);
                    }
                    y.t0(arrayList, false);
                    return U;
                }
                lka.C(true);
                s87Var2.b0 = smVar.n();
                s87Var2.d0 = smVar.o();
                smVar.stop();
                if (PhotoViewer.O0(s87Var2)) {
                    PhotoViewer.l9.M();
                }
                return MediaController.y().U(s87Var2);
            }
        }
        return false;
    }

    public final void bb(s87 s87Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(s87Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            ku1 ku1Var = this.D0;
            if (ku1Var != null && !ku1Var.O) {
                ku1Var.s(ku1Var.K + indexOf);
            }
        }
    }

    public final void bc(boolean z, TLRPC.WebPage webPage, boolean z2, boolean z3) {
        ac(z, null, null, null, webPage, true, 0, null, z2, 0L, null, z3);
    }

    public final void bd(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.D0.M((s87) arrayList.get(i), false, z);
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
                long d1 = ((s87) arrayList.get(i3)).d1();
                if (j != d1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((s87) arrayList.remove(i2));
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
                    arrayList3.add((s87) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void c6() {
        int i;
        int i2;
        if (this.g3 == null && getParentActivity() != null) {
            qs1 qs1Var = new qs1(this, getParentActivity(), (byte) 1);
            this.g3 = qs1Var;
            qs1Var.setClickable(false);
            this.g3.setWillNotDraw(false);
            this.Bd.s(4, false, false);
            this.g3.setClipToPadding(false);
            un unVar = new un(getParentActivity(), true, true, true);
            this.j3 = unVar;
            j63 j63Var = j63.h;
            unVar.b(0.25f, 280L, j63Var);
            this.j3.setTextSize(ol.M(15.0f));
            this.j3.setTypeface(ol.o());
            uub.U(this.j3, wtb.qf, getResourceProvider());
            this.j3.setGravity(3);
            this.g3.addView(this.j3, sye.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.W.addView(this.g3, sye.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            un unVar2 = new un(getParentActivity(), true, false, true);
            this.k3 = unVar2;
            unVar2.b(0.0f, 420L, j63Var);
            this.k3.setScaleProperty(0.7f);
            this.k3.setTextSize(ol.M(15.0f));
            this.k3.setGravity(5);
            this.k3.setTypeface(ol.o());
            uub.U(this.k3, wtb.o6, getResourceProvider());
            un unVar3 = this.k3;
            if (this.yd.f) {
                i = 2131745533;
            } else {
                i = 2131745532;
            }
            unVar3.setText(of6.M0(i, null));
            un unVar4 = this.k3;
            unVar4.n = false;
            unVar4.setPadding(ol.M(15.33f), 0, ol.M(15.33f), 0);
            this.k3.setOnClickListener(new mm1(this, (byte) 2));
            this.k3.setAlpha(0.5f);
            this.k3.setClickable(false);
            this.g3.addView(this.k3, sye.e(-2, -1, 117));
            un unVar5 = new un(getParentActivity(), true, true, true);
            this.l3 = unVar5;
            unVar5.setGravity(17);
            this.l3.setTypeface(ol.o());
            uub.U(this.l3, wtb.sf, getResourceProvider());
            this.l3.setTextSize(ol.M(15.0f));
            un unVar6 = this.l3;
            int i3 = wtb.d6;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = wtb.i6;
            uub.R(unVar6, wtb.g0(themedColor, wtb.v(themedColor2, getThemedColor(i4))), uub.M(i3), uub.p(i3, i4), getResourceProvider());
            un unVar7 = this.l3;
            if (this.D0.O) {
                i2 = 2131745598;
            } else {
                i2 = 2131745581;
            }
            unVar7.setText(of6.M0(i2, null));
            this.l3.setOnClickListener(new mm1(this, (byte) 3));
            this.l3.setVisibility(8);
            this.l3.setAlpha(0.0f);
            this.g3.addView(this.l3, sye.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!ne2.T(chat) || this.e.megagroup) && this.g4 != 7 && !ne2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.i3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.i3.setImageResource(2131232425);
                uub.s(this.i3, wtb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.i3;
                int i5 = wtb.z8;
                uub.R(imageView2, wtb.f0(getThemedColor(i5), 1, -1), null, uub.M(i5), getResourceProvider());
                this.g3.addView(this.i3, sye.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.i3.setOnClickListener(new mm1(this, (byte) 4));
                this.i3.setContentDescription(of6.M0(2131754775, null));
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
                this.h3.setOnClickListener(new mm1(this, (byte) 5));
                this.h3.setContentDescription(of6.M0(2131748811, null));
            }
        }
    }

    public final defpackage.hi8 c7(defpackage.s87 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.c7(s87, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):hi8");
    }

    public final boolean c8() {
        int i = this.g4;
        if (((i == 0 && this.s4 == 0) || i == 3) && this.l6 == getUserConfig().e() && !b8()) {
            return true;
        }
        return false;
    }

    public final void c9(long j, boolean z, boolean z2) {
        if (!ol.D1(getParentActivity())) {
            return;
        }
        opb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void ca(s87 s87Var) {
        e eVar;
        bw1 bw1Var;
        qo5 qo5Var = this.parentLayout;
        if (qo5Var == null) {
            return;
        }
        long j = s87Var.k.action.channel_id;
        if (qo5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        qo5 qo5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof bw1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = qo5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) qo5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof bw1) {
                    ((ActionBarLayout) qo5Var2).b(indexOf, new bw1(my6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) qo5Var2).b(indexOf, new ProfileActivity(my6.k(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ua2) {
                    ((ActionBarLayout) qo5Var2).b(indexOf, new ua2(my6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof rh2) {
                    if (((rh2) eVar2).e1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) qo5Var2).b(indexOf, new rh2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            bw1Var = this;
        } else {
            bw1Var = this;
            ol.d3(new qd7(bw1Var, eVar, s87Var, qo5Var2, (byte) 27));
        }
        ol.e3(new uo0(bw1Var, j, (byte) 1), 1000L);
    }

    @Override
    public final boolean canBeginSlide() {
        k6c k6cVar;
        s69 s69Var;
        tx1 tx1Var;
        if ((this.g4 != 5 || (!this.M6.isEmpty() && this.s4 != 0)) && (((k6cVar = this.n0) == null || (k6cVar.y <= 0.0f && !k6cVar.c0)) && !this.A9 && !this.yd.f && this.M9)) {
            ns1 ns1Var = this.a0;
            if (!ns1Var.u3 && ((!ns1Var.d1 || (tx1Var = ns1Var.f1) == null || tx1Var.getVisibility() != 0) && ((!ns1Var.K0() || !ns1Var.m0.w) && !e.hasSheets(ns1Var.E3) && this.ma == 0.0f && ((s69Var = this.wa) == null || !s69Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb(s87 s87Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(s87Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            ku1 ku1Var = this.D0;
            if (ku1Var != null && !ku1Var.O) {
                ku1Var.K(ku1Var.K + indexOf, true);
            }
        }
    }

    public final void cc(ArrayList arrayList) {
        ac(true, null, null, arrayList, null, true, 0, null, false, 0L, null, true);
    }

    public final void cd() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.cd():void");
    }

    @Override
    public final android.view.View createView(android.content.Context r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.createView(android.content.Context):android.view.View");
    }

    public final void d5(boolean z) {
        ch7 ch7Var;
        if (this.d4 == 2 && (ch7Var = this.b4) != null) {
            String str = this.J3;
            nf7 nf7Var = ch7Var.F;
            if (!TextUtils.equals(ch7Var.y, str)) {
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
                ol.r(nf7Var);
                kbb kbbVar = ch7Var.E;
                if (kbbVar != null && kbbVar.I != 0) {
                    ConnectionsManager.getInstance(kbbVar.c).cancelRequest(kbbVar.I, true);
                    kbbVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    ch7Var.y = str;
                    ch7Var.E = new kbb(ch7Var.r, str2, trim);
                    if (z) {
                        nf7Var.run();
                    } else {
                        ol.e3(nf7Var, 1000L);
                    }
                }
                kbb kbbVar2 = ch7Var.E;
                if (kbbVar2 != null && kbbVar2.J > 0) {
                    ch7Var.f();
                }
            }
        }
    }

    public final void d6() {
        if (this.s2 == null && this.I1 == null) {
            kn4 kn4Var = new kn4(getParentActivity(), this.Da);
            this.r2 = kn4Var;
            kn4Var.setViewType(7);
            s8b s8bVar = new s8b(getParentActivity(), this.r2, 1, null);
            this.s2 = s8bVar;
            s8bVar.setClickable(true);
            this.s2.d.setText(of6.M0(2131747885, null));
            this.s2.setVisibility(8);
            this.s2.addView(this.r2, 0);
            this.s2.e(true, false);
            this.Z3.addView(this.s2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            pi5 pi5Var = new pi5(this.currentAccount, this.resourceProvider, parentActivity);
            this.I1 = pi5Var;
            pi5Var.setOnHashtagClickListener(new hm1(this, (byte) 1));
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
        i7c i7cVar = this.g2;
        if (i7cVar != null && i7cVar.U && i7cVar.a.f) {
            return true;
        }
        return false;
    }

    public final void d9() {
        U5(false);
        boolean z = this.fragmentBeginToShow;
        wr1 wr1Var = this.A0;
        if (!z) {
            wr1Var.X1 = false;
            wr1Var.Y1 = false;
            wr1Var.setEmptyView(this.f1);
            wr1 wr1Var2 = this.A0;
            wr1Var2.X1 = true;
            wr1Var2.Y1 = true;
            return;
        }
        wr1Var.setEmptyView(this.f1);
    }

    public final void da(boolean z) {
        int i;
        if (this.A0 != null) {
            ArrayList arrayList = this.M6;
            if (!arrayList.isEmpty() && !this.Va.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((s87) arrayList.get(i)).q4()) {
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
            lz lzVar = this.n8;
            if (lzVar != null) {
                ol.r(lzVar);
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

    public final void dc(s87 s87Var) {
        ac(true, s87Var, null, null, null, true, 0, null, false, 0L, null, true);
    }

    public final void dd() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.y1 == null) {
            return;
        }
        boolean z4 = false;
        if (this.F9 && !A7() && !this.a0.X0() && !this.ob && (!this.H3 || getMediaDataController().Z0.isEmpty())) {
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
        ns1 ns1Var = this.a0;
        if (ns1Var != null && ns1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        w02 w02Var = this.y1;
        if (z && !z3) {
            z4 = true;
        }
        w02Var.e(1, z4, z2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        s87 s87Var;
        TLRPC.MessageReplies messageReplies;
        s87 s87Var2;
        qo5 qo5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull Y1;
        TLRPC.User X1;
        boolean z;
        TLRPC.User X12;
        rr1 rr1Var;
        ns1 ns1Var;
        TLRPC.Chat chat;
        zv3 editField;
        boolean z2;
        boolean z3;
        mab mabVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        ns1 ns1Var2;
        bw1 bw1Var = this;
        if (i == ds7.C) {
            bw1Var.u6(objArr);
            return;
        }
        if (i == ds7.m4) {
            wr1 wr1Var = bw1Var.A0;
            if (wr1Var != null) {
                wr1Var.m1();
            }
            t77 t77Var = bw1Var.la;
            if (t77Var != null) {
                t77Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == ds7.H) {
                if (((Integer) objArr[0]).intValue() == bw1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        bw1Var.finishFragment();
                        i5.b(bw1Var.currentAccount);
                    }
                }
            } else if (i == ds7.t3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                d51 d51Var = bw1Var.Y1;
                if (d51Var != null && d51Var.isShowing()) {
                    bw1Var.Y1.W(true);
                }
                if (z2 && (ns1Var2 = bw1Var.a0) != null && ns1Var2.U0()) {
                    bw1Var.a0.N0(true);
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
                        Dialog dialog = bw1Var.visibleDialog;
                        if ((dialog instanceof mab) && (tL_messages_stickerSet = (mabVar = (mab) dialog).I1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            mabVar.I1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (mabVar.j1 != null) {
                                mabVar.Q0();
                                mabVar.O0();
                                mabVar.j1.f();
                            }
                            mabVar.N0();
                            gw6.d0(mabVar.a).s1(mabVar.I1);
                            mabVar.y0();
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
                                    b41 b41Var = new b41(mabVar.c, bw1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744487;
                                    } else {
                                        i3 = 2131744488;
                                    }
                                    t31 q = b41Var.q(document, of6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final mab mabVar2 = new mab(bw1Var.getParentActivity(), bw1Var, tL_inputStickerSetID, null, bw1Var.a0, bw1Var.Da);
                            final boolean z6 = z3;
                            bw1Var = this;
                            mabVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    bw1.this.Z8(objArr, mabVar2, z6, stickerSet2);
                                }
                            });
                            bw1Var.showDialog(mabVar2);
                        }
                    }
                }
            } else if (i == ds7.l4) {
                wr1 wr1Var2 = bw1Var.A0;
                if (wr1Var2 != null) {
                    wr1Var2.m1();
                }
                TextView textView = bw1Var.f3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    tra traVar = bw1Var.S2[i5];
                    if (traVar != null) {
                        traVar.invalidate();
                    }
                }
                fs1 fs1Var = bw1Var.X1;
                if (fs1Var != null) {
                    fs1Var.getListView().m1();
                }
                ru ruVar = bw1Var.a4;
                if (ruVar != null) {
                    ruVar.m1();
                }
                UndoView undoView = bw1Var.N3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                ns1 ns1Var3 = bw1Var.a0;
                if (ns1Var3 != null && (editField = ns1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                pv1[] pv1VarArr = bw1Var.T2;
                pv1 pv1Var = pv1VarArr[0];
                if (pv1Var != null) {
                    pv1Var.invalidate();
                }
                pv1 pv1Var2 = pv1VarArr[1];
                if (pv1Var2 != null) {
                    pv1Var2.invalidate();
                }
            } else if (i == ds7.T1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == ds7.g1) {
                Long l = (Long) objArr[0];
                if (bw1Var.s8 != null && (chat = bw1Var.e) != null && chat.id == l.longValue()) {
                    bw1Var.s8.online_count = ((Integer) objArr[1]).intValue();
                    rr1 rr1Var2 = bw1Var.p1;
                    if (rr1Var2 != null) {
                        rr1Var2.m();
                        bw1Var.p1.n(false);
                    }
                }
            } else if (i == ds7.F) {
                if (((Long) objArr[0]).longValue() == bw1Var.l6 && (ns1Var = bw1Var.a0) != null) {
                    ns1Var.I2(false, true);
                }
            } else if (i == ds7.j3) {
                ns1 ns1Var4 = bw1Var.a0;
                if (ns1Var4 != null) {
                    ns1Var4.J2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = yg7.s5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (bw1Var.e != null) {
                        TLRPC.Chat M0 = bw1Var.getMessagesController().M0(Long.valueOf(bw1Var.e.id));
                        if (M0 != null) {
                            bw1Var.e = M0;
                        }
                    } else if (bw1Var.f != null && (X1 = bw1Var.getMessagesController().X1(Long.valueOf(bw1Var.f.id))) != null) {
                        bw1Var.f = X1;
                    }
                    bw1Var.wd(true);
                }
                if (!bw1Var.j8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (bw1Var.e != null && (rr1Var = bw1Var.p1) != null) {
                        rr1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    bw1Var.s();
                    bw1Var.Gd(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && bw1Var.e != null) {
                    bw1Var.Z7();
                    TLRPC.Chat M02 = bw1Var.getMessagesController().M0(Long.valueOf(bw1Var.e.id));
                    if (M02 != null) {
                        bw1Var.e = M02;
                        bw1Var.Z7();
                        z = !bw1Var.j8();
                        bw1Var.Pc(false);
                        ns1 ns1Var5 = bw1Var.a0;
                        if (ns1Var5 != null) {
                            ns1Var5.M1(bw1Var.currentAccount, bw1Var.l6);
                        }
                        f54 f54Var = bw1Var.T3;
                        if (f54Var != null) {
                            f54Var.i();
                        }
                    }
                }
                TLRPC.User user = bw1Var.f;
                if (user != null && lhc.w(user) && (X12 = bw1Var.getMessagesController().X1(Long.valueOf(bw1Var.f.id))) != null) {
                    bw1Var.f = X12;
                }
                if (bw1Var.g2 != null) {
                    boolean I4 = bw1Var.I4();
                    i7c i7cVar = bw1Var.g2;
                    if (i7cVar.c != I4) {
                        i7cVar.setTabsEnabled(I4);
                        if (bw1Var.n0 != null && !bw1Var.k8()) {
                            bw1Var.n0.d();
                        }
                        bw1Var.Dd();
                    }
                }
                rr1 rr1Var3 = bw1Var.p1;
                if (rr1Var3 != null && z) {
                    rr1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    bw1Var.zd(true);
                }
                r7 r7Var = bw1Var.j0;
                if (r7Var != null) {
                    if (ne2.T(bw1Var.e) && !ne2.p0(bw1Var.e)) {
                        long j2 = bw1Var.e.linked_monoforum_id;
                        if (j2 != 0 && ne2.z(bw1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    r7Var.Q(70, z4);
                }
            } else if (i == 1) {
                ue4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!bw1Var.ob) {
                    if (longValue == bw1Var.l6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = bw1Var.g4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !bw1Var.isPaused && LaunchActivity.S() == bw1Var && bw1Var.x5 == null && !arrayList.isEmpty() && ((s87) arrayList.get(0)).e1() < 0) {
                                int e1 = ((s87) arrayList.get(0)).e1();
                                if (((s87) arrayList.get(0)).k != null && ((s87) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                bw1Var.za(e1, z5);
                            }
                            ue4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !bw1Var.qd && bw1Var.f != null && bw1Var.a() != bw1Var.getUserConfig().e() && (Y1 = bw1Var.getMessagesController().Y1(bw1Var.f.id)) != null && Y1.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    s87 s87Var3 = (s87) arrayList.get(i4);
                                    if (s87Var3.e1() > 0 && !s87Var3.N3() && !s87Var3.q4()) {
                                        bw1Var.qd = true;
                                        bw1Var.getMessagesController().e3(bw1Var.f, bw1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            bw1Var.Qa(arrayList, true);
                        }
                    } else if (ne2.T(bw1Var.e) && !bw1Var.e.megagroup && (chatFull = bw1Var.s8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            s87 s87Var4 = (s87) arrayList.get(i9);
                            if (s87Var4.d4()) {
                                bw1Var.N6.put(s87Var4.e1(), s87Var4);
                            }
                        }
                        bw1Var.I5();
                    }
                    ue4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == ds7.E) {
                bw1Var.X9(true);
            } else if (i == ds7.D) {
                bw1Var.z4();
            } else if (i == ds7.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == bw1Var.l6) {
                        bw1Var.finishFragment();
                    }
                } else if (ol.P1() && (qo5Var = bw1Var.parentLayout) != null && qo5Var.getFragmentStack().size() > 1) {
                    bw1Var.finishFragment();
                } else {
                    bw1Var.removeSelfFromStack(true);
                }
            } else if (i == ds7.t) {
                long longValue2 = ((Long) objArr[0]).longValue();
                boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                if (longValue2 == bw1Var.a() && (booleanValue2 || bw1Var.parentLayout.getLastFragment() != bw1Var)) {
                    if (bw1Var.parentLayout.getLastFragment() == bw1Var) {
                        bw1Var.finishFragment();
                    } else {
                        bw1Var.removeSelfFromStack(true);
                    }
                }
            } else {
                int i10 = ds7.A;
                SparseArray[] sparseArrayArr = bw1Var.G6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = bw1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (s87Var2 = (s87) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && s87Var2.x2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (bw1Var.I5) {
                            um1 um1Var = bw1Var.D4;
                            if (um1Var != null) {
                                ol.r(um1Var);
                                bw1Var.D4 = null;
                            }
                            s87Var2.k.replies.read_max_id = intValue3;
                        } else {
                            um1 um1Var2 = new um1(bw1Var, s87Var2, intValue3);
                            bw1Var.D4 = um1Var2;
                            ol.e3(um1Var2, 500L);
                        }
                    }
                } else if (i == ds7.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = bw1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (s87Var = (s87) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = s87Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer y1 = bw1Var.getMessagesController().y1(ne2.M(bw1Var.e, bw1Var.getMessagesController().N0(bw1Var.e.id), false));
                            int size3 = s87Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (s87.B1(s87Var.k.replies.recent_repliers.get(i11)) == s87.B1(y1)) {
                                    s87Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            s87Var.k.replies.recent_repliers.add(0, y1);
                        }
                        TLRPC.MessageReplies messageReplies2 = s87Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = ds7.z;
                    int i13 = ds7.y;
                    if ((i == i13 || i == i12) && bw1Var.l6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = bw1Var.s4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = bw1Var.A4;
                            ArrayList arrayList2 = bw1Var.M6;
                            if (intValue4 > i14) {
                                bw1Var.A4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    s87 s87Var5 = (s87) arrayList2.get(i15);
                                    int e12 = s87Var5.e1();
                                    if (!s87Var5.N3() && e12 > 0 && e12 <= bw1Var.A4) {
                                        if (!s87Var5.E4()) {
                                            break;
                                        }
                                        s87Var5.I5();
                                        ku1 ku1Var = bw1Var.D0;
                                        if (ku1Var != null) {
                                            ku1Var.H(s87Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > bw1Var.B4) {
                                bw1Var.B4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    s87 s87Var6 = (s87) arrayList2.get(i16);
                                    int e13 = s87Var6.e1();
                                    if (s87Var6.N3() && e13 > 0 && e13 <= bw1Var.B4) {
                                        if (!s87Var6.E4()) {
                                            break;
                                        }
                                        s87Var6.I5();
                                        ku1 ku1Var2 = bw1Var.D0;
                                        if (ku1Var2 != null) {
                                            ku1Var2.M(s87Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        bw1Var.p6(i, objArr);
        bw1Var.q6(i, objArr);
        bw1Var.r6(i, objArr);
        bw1Var.s6(i, objArr);
        bw1Var.t6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        d51 d51Var = this.Y1;
        if (d51Var != null && this.visibleDialog == d51Var) {
            d51Var.p1.p0(false);
            this.Y1.d();
            this.Y1.p1.v0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.Y1 && dialog != this.Aa && !(dialog instanceof ux0) && super.dismissDialogOnPause(dialog)) {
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
        Oc();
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
        ol.r(this.Q8);
        if (this.K8 == null) {
            qs1 qs1Var = new qs1(this, getParentActivity(), (byte) 2);
            this.K8 = qs1Var;
            qs1Var.setOutlineProvider(new am0(this, (byte) 3));
            this.K8.setClipToOutline(true);
            this.K8.setWillNotDraw(false);
            ux uxVar = new ux(getParentActivity());
            this.M8 = uxVar;
            uxVar.setBackgroundColor(0);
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
            this.m1.addView(this.K8, 1, new FrameLayout.LayoutParams(ol.c3(e8(), T7()), ol.c3(e8(), T7())));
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
        i7c i7cVar = this.g2;
        if (i7cVar != null) {
            return i7cVar.c;
        }
        if (ne2.c0(this.e) && I4()) {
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
            wi5 a = wi5.a(this.currentAccount);
            String str = this.J3;
            int i = this.classGuid;
            int i2 = this.d4;
            int i3 = this.n6;
            this.n6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.O7 != 0) {
            yg7 messagesController = getMessagesController();
            long j2 = this.l6;
            long j3 = this.d7;
            int i4 = this.O7;
            int i5 = this.classGuid;
            int i6 = this.g4;
            long j4 = this.s4;
            int i7 = this.C4;
            int i8 = this.n6;
            this.n6 = i8 + 1;
            messagesController.f3(j2, j3, false, 30, 0, i4, true, 0, i5, 4, i6, j4, i7, i8, this.x4);
        } else if (this.M7 != 0 && (!j8() || this.M7 == this.e8 || this.x4)) {
            this.P7 = this.M7;
            int i9 = this.B7;
            if (i9 != 0) {
                this.d7 = i9;
                yg7 messagesController2 = getMessagesController();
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
                messagesController2.f3(j5, 0L, z, b, i10, 0, true, 0, i11, 3, i12, j6, i13, i14, this.x4);
            } else {
                yg7 messagesController3 = getMessagesController();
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
                messagesController3.f3(j7, j8, z2, b2, i15, 0, true, 0, i16, 3, i17, j9, i18, i19, this.x4);
            }
        } else if (this.A7) {
            this.n6++;
        } else {
            yg7 messagesController4 = getMessagesController();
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
            messagesController4.f3(j10, j11, z3, b3, i20, 0, true, 0, i21, 2, i22, j12, i23, i24, this.x4);
        }
        int i25 = this.g4;
        if (i25 == 0 || (i25 == 3 && e7() == getUserConfig().e())) {
            if (j8() && !this.x4) {
                return;
            }
            arrayList.add(Integer.valueOf(this.n6));
            yg7 messagesController5 = getMessagesController();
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
            messagesController5.f3(j13, j14, false, 1, 0, 0, true, 0, i26, 2, 1, j15, i27, i28, this.x4);
        }
    }

    public final boolean ea() {
        ns1 ns1Var = this.a0;
        boolean z = ns1Var.o3;
        if (z) {
            ns1Var.h2();
            this.S3 = true;
        }
        ol.h3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void eb(boolean z) {
        s87 s87Var = this.c8;
        if (s87Var != null) {
            if (z) {
                boolean[] zArr = this.W6;
                zArr[1] = true;
                zArr[0] = true;
                this.a8 = 0;
                this.c7 = 0;
            }
            this.W7 = 0;
            this.X7 = false;
            bb(s87Var);
            this.c8 = null;
        }
    }

    public final void ec(s87 s87Var, qv1 qv1Var) {
        ac(true, s87Var, null, null, null, true, 0, qv1Var, false, 0L, null, true);
    }

    public final void ed() {
        w02 w02Var = this.y1;
        oy oyVar = this.w;
        if (w02Var != null) {
            this.y1.setTranslationY((((-oyVar.d()) - this.U.getInputBubbleHeight()) - t7(e7c.c)) - ol.M(13.0f));
        }
        if (this.s1 != null) {
            this.s1.setTranslationY((-oyVar.d()) - ol.M(16.0f));
        }
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.extendActionMode(android.view.Menu):boolean");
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
            this.Tc.setPadding(ol.M(16.0f), ol.M(10.0f), ol.M(16.0f), ol.M(10.0f));
            this.Tc.setText(of6.M0(2131744988, null));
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
            float M = ol.M(18.0f);
            int M2 = ol.M(4.0f);
            uub.R(textView3, wtb.W(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, uub.g(i2, 25), getResourceProvider());
            this.c2.setTag(Integer.valueOf(i2));
            this.c2.setTextSize(1, 14.0f);
            this.c2.setTypeface(ol.o());
            this.c2.setSingleLine(true);
            this.c2.setMaxLines(1);
            this.c2.setGravity(17);
            this.Z1.addView(this.c2, sye.e(-1, -1, 51));
            this.c2.setOnClickListener(new mm1(this, (byte) 7));
            ma6 ma6Var = new ma6(getParentActivity(), this.Da);
            this.i2 = ma6Var;
            uub.X(ma6Var, i, getResourceProvider());
            this.i2.setTextSize(1, 13.3f);
            this.i2.setDisablePaddingsOffset(true);
            uub.G(this.i2, wtb.Zl, getResourceProvider());
            this.i2.setGravity(17);
            this.i2.setPadding(0, ol.M(9.0f), 0, ol.M(9.0f));
            this.b1.addView(this.i2, sye.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.b1.i(8, this.i2);
            this.b1.h(this.i2);
            TextView textView4 = new TextView(getParentActivity());
            this.a2 = textView4;
            int i3 = wtb.Ye;
            uub.X(textView4, i3, getResourceProvider());
            this.a2.setVisibility(8);
            this.a2.setTextSize(1, 14.0f);
            this.a2.setTypeface(ol.o());
            this.a2.setSingleLine(true);
            this.a2.setMaxLines(1);
            this.a2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
            this.a2.setGravity(17);
            TextView textView5 = this.a2;
            float M3 = ol.M(18.0f);
            int M4 = ol.M(4.0f);
            uub.R(textView5, wtb.W(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, uub.g(i3, 25), getResourceProvider());
            this.Z1.addView(this.a2, sye.e(-1, -1, 51));
            this.a2.setOnClickListener(new mm1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.d2 = textView6;
            uub.X(textView6, i3, getResourceProvider());
            this.d2.setVisibility(8);
            this.d2.setTextSize(1, 14.0f);
            this.d2.setTypeface(ol.o());
            this.d2.setSingleLine(true);
            this.d2.setMaxLines(1);
            this.d2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
            this.d2.setGravity(17);
            this.d2.setText(of6.M0(2131745798, null));
            uub.R(this.d2, wtb.f0(getThemedColor(i3) & 436207615, 3, -1), null, uub.g(i3, 25), getResourceProvider());
            this.b1.addView(this.d2, sye.o(-1, 48));
            this.b1.i(4, this.d2);
            this.b1.h(this.d2);
            this.d2.setOnClickListener(new mm1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.j2 = imageView;
            imageView.setImageResource(2131231990);
            this.j2.setContentDescription(of6.M0(2131751998, null));
            ImageView imageView2 = this.j2;
            int i4 = wtb.i6;
            uub.R(imageView2, wtb.N(getThemedColor(i4), 0, 0), null, uub.M(i4), getResourceProvider());
            uub.s(this.j2, wtb.Ue, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.j2.setScaleType(ImageView.ScaleType.CENTER);
            this.Z1.addView(this.j2, sye.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.j2.setOnClickListener(new mm1(this, (byte) 10));
        }
    }

    public final int f7(int i) {
        return (int) cq1.f((((this.A0.getMeasuredHeight() - this.ab) - this.R9) - this.w.e()) - ol.M(53.0f), i, 2.0f, -ol.M(2.0f));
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
            int i3 = ol.m;
            int i4 = this.l9;
            if (height > 0) {
                i2 = ol.M(8.0f) + height;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.fb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void fc(db7 db7Var) {
        ac(true, null, null, null, null, true, 0, null, false, 0L, db7Var, true);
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
                    this.b3.setInterpolator(j63.h);
                    this.b3.setDuration(360L);
                    this.b3.addListener(new dq1(this, z5, z6, z7));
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
        s87 s87Var;
        if (!this.R4 && (s87Var = this.c8) != null) {
            if (this.M6.indexOf(s87Var) >= 0) {
                this.S4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.Q4 != null) {
        } else {
            in1 in1Var = new in1(this, (byte) 12);
            this.Q4 = in1Var;
            ol.d3(in1Var);
        }
    }

    public final void g6() {
        int i;
        if (this.g2 == null && getParentActivity() != null) {
            if (this.M2 == null) {
                b6();
            }
            i7c i7cVar = new i7c(getParentActivity(), this, this.currentAccount, a(), I4(), getResourceProvider());
            this.g2 = i7cVar;
            i7cVar.S = new aq1(this, (byte) 2);
            i7cVar.setSideMenuBackgroundDrawable(this.L.c(i7cVar, h0e.o(this.Da), false));
            i7c i7cVar2 = this.g2;
            i7cVar2.setTopMenuBackgroundDrawable(this.L.c(i7cVar2, h0e.o(this.Da), false));
            this.g2.setCurrentTopic(c());
            this.g2.setOnNewTopicSelected(new aq1(this, (byte) 3));
            this.g2.setOnTopicSelected(new qm1(this, (byte) 3));
            this.g2.setOnDialogSelected(new qm1(this, (byte) 4));
            int indexOfChild = this.m1.indexOfChild(this.Z);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.m1.addView(this.g2, i, sye.f(-1.0f, -1, 51, 0, -ol.M(5.0f), 0, 0));
            this.g2.m();
            Dd();
            fs1 fs1Var = this.X1;
            if (fs1Var != null) {
                fs1Var.bringToFront();
            }
        }
    }

    public final int g7(s87 s87Var) {
        return f7(V6(s87Var, !TextUtils.isEmpty(this.i8))) - qb(s87Var);
    }

    public final boolean g8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.A0 != null && lka.c()) {
            Boolean bool = this.Xb;
            if (bool == null) {
                bool = Boolean.valueOf(fc6.e(360928));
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
                    if (lka.o() != 0 && !this.qa && this.fragmentBeginToShow) {
                        if (z && this.f7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable l = this.Da.l();
                        pu1 pu1Var = this.m1;
                        if (pu1Var != null) {
                            l = pu1Var.getBackgroundImage();
                        }
                        if (l instanceof ml7) {
                            ml7 ml7Var = (ml7) l;
                            if (ml7Var.B != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    ml7Var.d();
                                    if (ml7Var.B) {
                                        ml7Var.f = 1.0f - ((ml7Var.f - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        ml7Var.d = true;
                                    }
                                }
                                ml7Var.B = z2;
                                ml7Var.a();
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                ml7Var.A = f3;
                                ml7Var.z();
                            } else if (z2) {
                                ml7Var.z();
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

    public final void gc(boolean z, TLRPC.WebPage webPage, boolean z2) {
        bc(z, webPage, z2, true);
    }

    public final void gd(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.gd(int, boolean):void");
    }

    @Override
    public final lo5 getBackButtonState() {
        return lo5.a;
    }

    @Override
    public final lv3 getEdgeToEdgeSupportMode() {
        return lv3.c;
    }

    @Override
    public final le2 getGroupCall() {
        le2 le2Var;
        if (this.g4 == 0 && (le2Var = this.p8) != null && (le2Var.b instanceof TLRPC.TL_groupCall)) {
            return le2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.g4 == 2) {
            ArrayList arrayList = this.M6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ol.M(80.0f) + V6((s87) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public rtb getResourceProvider() {
        return this.Da;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        tra traVar;
        tra traVar2;
        View view;
        r44 r44Var;
        r44 r44Var2;
        r44 r44Var3;
        r44 r44Var4;
        r44 r44Var5;
        r44 r44Var6;
        r44 r44Var7;
        r44 r44Var8;
        r44 r44Var9;
        r44 r44Var10;
        r44 r44Var11;
        r44 r44Var12;
        View view2;
        if (this.w7) {
            return null;
        }
        int i = 0;
        if (this.za) {
            this.za = false;
            return null;
        }
        r10 r10Var = new r10(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ee));
        arrayList.add(new wub(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Fe));
        arrayList.add(new wub(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ge));
        arrayList.add(new wub(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.He));
        b8();
        arrayList.add(new wub(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, wtb.G8));
        arrayList.add(new wub(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, wtb.E8));
        arrayList.add(new wub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, wtb.F8));
        rr1 rr1Var = this.p1;
        if (rr1Var != null) {
            traVar = rr1Var.getTitleTextView();
        } else {
            traVar = null;
        }
        arrayList.add(new wub(traVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.A8));
        rr1 rr1Var2 = this.p1;
        if (rr1Var2 != null) {
            traVar2 = rr1Var2.getTitleTextView();
        } else {
            traVar2 = null;
        }
        int i2 = wtb.B8;
        arrayList.add(new wub(traVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        rr1 rr1Var3 = this.p1;
        if (rr1Var3 != null) {
            view = rr1Var3.getSubtitleTextView();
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
        r77 r77Var = (r77) getThemedDrawable("drawableMsgIn");
        r77 r77Var2 = (r77) getThemedDrawable("drawableMsgInMedia");
        r77 r77Var3 = (r77) getThemedDrawable("drawableMsgInSelected");
        r77 r77Var4 = (r77) getThemedDrawable("drawableMsgInMediaSelected");
        r77 r77Var5 = (r77) getThemedDrawable("drawableMsgOut");
        r77 r77Var6 = (r77) getThemedDrawable("drawableMsgOutMedia");
        r77 r77Var7 = (r77) getThemedDrawable("drawableMsgOutSelected");
        r77 r77Var8 = (r77) getThemedDrawable("drawableMsgOutMediaSelected");
        if (r77Var != null) {
            Drawable[] drawableArr = r77Var.A;
            int i4 = wtb.ta;
            arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, drawableArr, (vub) null, i4));
            arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, r77Var2.A, (vub) null, i4));
            Drawable[] drawableArr2 = r77Var5.A;
            int i5 = wtb.tb;
            arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, drawableArr2, (vub) null, i5));
            arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, r77Var6.A, (vub) null, i5));
        }
        if (!this.Da.p(false)) {
            arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, new Drawable[]{r77Var5, r77Var6}, (vub) null, wtb.ub));
            arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, new Drawable[]{r77Var5, r77Var6}, (vub) null, wtb.vb));
            arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, new Drawable[]{r77Var5, r77Var6}, (vub) null, wtb.wb));
        }
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, new Drawable[]{r77Var7, r77Var8}, (vub) null, wtb.Sc));
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.hd));
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.id));
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nd));
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Tb));
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Vd));
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Zb));
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Wd));
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.ac));
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.bc));
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.nc));
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.pc));
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.oc));
        arrayList.add(new wub(this.A0, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.gf));
        this.Da.getClass();
        qs1 qs1Var = this.g3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = wtb.Je;
        arrayList.add(new wub(qs1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (vub) null, i6));
        arrayList.add(new wub(this.T, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (vub) null, i6));
        arrayList.add(new wub(this.a0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (vub) null, wtb.Ol));
        arrayList.add(new wub(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Qe));
        arrayList.add(new wub(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Re));
        arrayList.add(new wub(this.a0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (vub) null, wtb.bg));
        arrayList.add(new wub(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.eg));
        ns1 ns1Var = this.a0;
        int i7 = wtb.dg;
        arrayList.add(new wub(ns1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
        arrayList.add(new wub(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
        arrayList.add(new wub(this.a0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (vub) null, wtb.fg));
        arrayList.add(new wub(this.a0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (vub) null, wtb.Uf));
        arrayList.add(new wub(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, r10Var, wtb.Xf));
        ns1 ns1Var2 = this.a0;
        if (ns1Var2 != null) {
            r44Var = ns1Var2.getEmojiView();
        } else {
            r44Var = null;
        }
        arrayList.add(new wub(r44Var, 0, new Class[]{r44.class}, (String[]) null, (Drawable[]) null, r10Var, wtb.Cf));
        ns1 ns1Var3 = this.a0;
        if (ns1Var3 != null) {
            r44Var2 = ns1Var3.getEmojiView();
        } else {
            r44Var2 = null;
        }
        arrayList.add(new wub(r44Var2, 0, new Class[]{r44.class}, (String[]) null, (Drawable[]) null, r10Var, wtb.Df));
        ns1 ns1Var4 = this.a0;
        if (ns1Var4 != null) {
            r44Var3 = ns1Var4.getEmojiView();
        } else {
            r44Var3 = null;
        }
        arrayList.add(new wub(r44Var3, 0, new Class[]{r44.class}, (String[]) null, (Drawable[]) null, r10Var, wtb.Ef));
        ns1 ns1Var5 = this.a0;
        if (ns1Var5 != null) {
            r44Var4 = ns1Var5.getEmojiView();
        } else {
            r44Var4 = null;
        }
        arrayList.add(new wub(r44Var4, 0, new Class[]{r44.class}, (String[]) null, (Drawable[]) null, r10Var, wtb.Gf));
        ns1 ns1Var6 = this.a0;
        if (ns1Var6 != null) {
            r44Var5 = ns1Var6.getEmojiView();
        } else {
            r44Var5 = null;
        }
        arrayList.add(new wub(r44Var5, 0, new Class[]{r44.class}, (String[]) null, (Drawable[]) null, r10Var, wtb.Hf));
        ns1 ns1Var7 = this.a0;
        if (ns1Var7 != null) {
            r44Var6 = ns1Var7.getEmojiView();
        } else {
            r44Var6 = null;
        }
        arrayList.add(new wub(r44Var6, 0, new Class[]{r44.class}, (String[]) null, (Drawable[]) null, r10Var, wtb.Jf));
        ns1 ns1Var8 = this.a0;
        if (ns1Var8 != null) {
            r44Var7 = ns1Var8.getEmojiView();
        } else {
            r44Var7 = null;
        }
        arrayList.add(new wub(r44Var7, 0, new Class[]{r44.class}, (String[]) null, (Drawable[]) null, r10Var, wtb.Kf));
        ns1 ns1Var9 = this.a0;
        if (ns1Var9 != null) {
            r44Var8 = ns1Var9.getEmojiView();
        } else {
            r44Var8 = null;
        }
        arrayList.add(new wub(r44Var8, 0, new Class[]{r44.class}, (String[]) null, (Drawable[]) null, r10Var, wtb.Of));
        ns1 ns1Var10 = this.a0;
        if (ns1Var10 != null) {
            r44Var9 = ns1Var10.getEmojiView();
        } else {
            r44Var9 = null;
        }
        arrayList.add(new wub(r44Var9, 0, new Class[]{r44.class}, (String[]) null, (Drawable[]) null, r10Var, wtb.Ff));
        ns1 ns1Var11 = this.a0;
        if (ns1Var11 != null) {
            r44Var10 = ns1Var11.getEmojiView();
        } else {
            r44Var10 = null;
        }
        arrayList.add(new wub(r44Var10, 0, new Class[]{r44.class}, (String[]) null, (Drawable[]) null, r10Var, wtb.Bf));
        ns1 ns1Var12 = this.a0;
        if (ns1Var12 != null) {
            r44Var11 = ns1Var12.getEmojiView();
        } else {
            r44Var11 = null;
        }
        arrayList.add(new wub(r44Var11, 0, new Class[]{r44.class}, (String[]) null, (Drawable[]) null, r10Var, wtb.Mf));
        ns1 ns1Var13 = this.a0;
        if (ns1Var13 != null) {
            r44Var12 = ns1Var13.getEmojiView();
        } else {
            r44Var12 = null;
        }
        arrayList.add(new wub(r44Var12, 0, new Class[]{r44.class}, (String[]) null, (Drawable[]) null, r10Var, wtb.If));
        ns1 ns1Var14 = this.a0;
        if (ns1Var14 != null) {
            mbc trendingStickersAlert = ns1Var14.getTrendingStickersAlert();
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
        arrayList.add(new wub(this.O2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, wtb.d6));
        NumberTextView numberTextView = this.U2;
        int i9 = wtb.We;
        arrayList.add(new wub(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i9));
        ImageView imageView = this.h3;
        int i10 = wtb.z8;
        arrayList.add(new wub(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i10));
        arrayList.add(new wub(this.i3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i10));
        arrayList.add(new wub(this.n1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Zc));
        arrayList.add(new wub(this.A0, 131072, new Class[]{rg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (vub) null, wtb.xf));
        y81 y81Var = this.S;
        int i11 = wtb.cd;
        arrayList.add(new wub(y81Var, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i11));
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
        q02 q02Var = this.Ea;
        if (q02Var != null) {
            arrayList.add(new wub(q02Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i9));
            arrayList.add(new wub(q02Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ue));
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
                    s87 s87Var = (s87) arrayList.get(i);
                    if (s87Var != null && s87Var.e1() == this.F5.e1() && s87.B0(s87Var.k) == s87.B0(this.F5.k)) {
                        this.F5 = s87Var;
                        qv1 qv1Var = this.D5;
                        if (qv1Var != null) {
                            qv1Var.a(s87Var);
                        }
                        if (z) {
                            w87 w87Var = this.x5;
                            if (w87Var != null) {
                                s87 s87Var2 = this.F5;
                                n87 n87Var = this.B5;
                                if (n87Var == null) {
                                    n87Var = T6(s87Var2.c1());
                                }
                                w87Var.f(s87Var2, n87Var, this.l6, this.D5);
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
                at1 at1Var = new at1(this, getParentActivity(), this, this.Da);
                this.e2 = at1Var;
                this.b1.addView(at1Var, sye.r(-1, 36, 83));
                this.b1.i(12, this.e2);
                this.b1.h(this.e2);
            }
        }
    }

    public final int h7(View view) {
        ue4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom()) + "} chatHeight=" + this.A0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.A0.getPaddingBottom());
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
            MediaController y = MediaController.y();
            if (y.H() && !y.I() && y.h1 == this.classGuid) {
                y.G0(false);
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
        float B = my6.B(1.0f, f, 1.0f - ((float[]) prfVar.b)[5], 1.0f);
        cw1 cw1Var = this.e1;
        if (cw1Var != null) {
            cw1Var.setTotalVisibilityFactor(B);
        }
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            ns1Var.setTranslationY(ol.M(54.0f) * B);
        }
        qs1 qs1Var = this.g3;
        if (qs1Var != null) {
            qs1Var.setTranslationY(ol.M(54.0f) * B);
        }
        rs1 rs1Var = this.d1;
        if (rs1Var != null) {
            rs1Var.setTranslationY(ol.M(54.0f) * B);
        }
        qs1 qs1Var2 = this.T;
        if (qs1Var2 != null) {
            qs1Var2.setTranslationY(ol.M(54.0f) * B);
        }
        ob2 ob2Var = this.U;
        if (ob2Var != null) {
            ob2Var.setInputBubbleAlpha((int) ((1.0f - B) * 255.0f));
            this.U.setInputBubbleTranslationY(ol.M(54.0f) * B);
        }
        rs1 rs1Var2 = this.d1;
        cn0 cn0Var = this.ud;
        if (rs1Var2 != null) {
            rs1Var2.setTotalVisibilityFactor((1.0f - cn0Var.e) * ((float[]) prfVar.b)[3]);
        }
        qe2 qe2Var = this.oa;
        if (qe2Var != null) {
            float f2 = cn0Var.e;
            if (qe2Var.T != f2) {
                qe2Var.T = f2;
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
                this.v3.addListener(new ar1(this, (byte) 4));
                this.v3.start();
            }
            if (!z) {
                P7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void hd() {
        s87 s87Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.x4 && !this.X4.isEmpty() && this.V4.size() == 1 && ((Integer) this.V4.get(0)).intValue() == c() + 1) {
            s87Var = (s87) this.X4.get(this.V4.get(0));
        } else {
            s87Var = null;
        }
        this.n4 = s87Var;
        if (this.x4 && s87Var != null && (message = s87Var.k) != null && (tL_forumTopic = this.r4) != null && !s87.v5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.n4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (ne2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!ne2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
                    return;
                }
            }
            this.n4 = null;
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        s87 s87Var = this.m4;
        if (s87Var != null && s87Var.M1() == 0 && ne2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    @Override
    public TLRPC.User i() {
        return this.f;
    }

    public final void i5() {
        rs1 rs1Var;
        qs1 qs1Var;
        qs1 qs1Var2;
        ns1 ns1Var = this.a0;
        if (ns1Var != null && ns1Var.o4) {
            MediaController.y().O = false;
            return;
        }
        TLRPC.Chat chat = this.e;
        if (chat != null && !ne2.v(chat)) {
            MediaController.y().O = false;
        } else if (!a.x && (((rs1Var = this.d1) == null || rs1Var.getVisibility() != 0) && (((qs1Var = this.T) == null || qs1Var.getVisibility() != 0) && ((qs1Var2 = this.g3) == null || qs1Var2.getVisibility() != 0)))) {
            MediaController.y().O = true;
        } else {
            MediaController.y().O = false;
        }
    }

    public final void i6() {
        if (this.N3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Da);
            this.N3 = undoView;
            undoView.setAdditionalTranslationY(ol.M(51.0f));
            this.m1.addView(this.N3, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final sv1 i7() {
        sv1 sv1Var = this.nd;
        if (sv1Var == null) {
            sv1 sv1Var2 = new sv1(this);
            this.nd = sv1Var2;
            return sv1Var2;
        }
        return sv1Var;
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
            gw6.d0(this.currentAccount).H0(false, true, null);
            la(user.id, this.D8, false);
        }
    }

    public final void ia(boolean z, boolean z2) {
        if (this.S3) {
            ol.e3(new lz(this, (byte) 17), 200L);
            if (z2) {
                this.S3 = false;
            }
        }
        if (z && !this.ob) {
            ol.W2(getParentActivity(), this.classGuid);
        }
    }

    public final void ib(defpackage.ld2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.ib(ld2):void");
    }

    public final void ic(boolean z) {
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
                this.w3.addUpdateListener(new rm1(this, (byte) 3));
                this.w3.addListener(new ar1(this, (byte) 6));
                this.w3.start();
            }
            if (!z) {
                P7();
                this.p3 = (short) 1000;
            }
        }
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
            rtb resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                w0 = resourceProvider.g(wtb.w8);
            } else {
                w0 = wtb.w0(null, wtb.w8, true);
            }
            if (lo2.h(w0) > 0.699999988079071d) {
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
        k6c k6cVar;
        lt1 lt1Var;
        s69 s69Var;
        if ((this.g4 == 5 && (this.M6.isEmpty() || this.s4 == 0)) || (((k6cVar = this.n0) != null && (k6cVar.y > 0.0f || k6cVar.c0)) || this.A9 || this.yd.f || !this.M9 || (((lt1Var = this.eb) != null && lt1Var.s) || ((s69Var = this.wa) != null && s69Var.a())))) {
            return false;
        }
        return true;
    }

    public final boolean j5(boolean z, boolean z2) {
        ns1 ns1Var = this.a0;
        if (ns1Var == null || !ns1Var.W0()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
            boolean z3 = this.a0.d1;
            pd pdVar = alertDialog$Builder.a;
            if (z3) {
                pdVar.S = of6.M0(2131751352, null);
                pdVar.U = of6.M0(2131751353, null);
            } else {
                pdVar.S = of6.M0(2131751349, null);
                pdVar.U = of6.M0(2131751350, null);
            }
            alertDialog$Builder.j(of6.M0(2131751351, null), new r51((byte) 2, this, z2));
            alertDialog$Builder.g(of6.M0(2131751728, null), null);
            showDialog(pdVar);
            return true;
        }
        return true;
    }

    public final ArrayList j6(s87 s87Var, boolean z) {
        ArrayList t = ig4.t(s87Var);
        int e1 = s87Var.e1();
        s87Var.A0();
        if (e1 != 0) {
            ArrayList arrayList = this.M6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                s87 s87Var2 = (s87) arrayList.get(size);
                if ((s87.B0(s87Var2.k) != this.d7 || s87.B0(s87Var.k) == this.d7) && (((this.h == null && s87Var2.e1() > e1) || (this.h != null && s87Var2.e1() < e1)) && ((s87.Q4(s87Var2.k) || s87Var2.g4()) && !s87Var2.R4() && !s87Var2.f4() && (!z || (s87Var2.k.media_unread && !s87Var2.N3()))))) {
                    t.add(s87Var2);
                }
            }
        }
        return t;
    }

    public final long j7() {
        s87 s87Var;
        TLRPC.Message message;
        s87 s87Var2;
        TLRPC.Message message2;
        if (!ne2.p0(this.e) || !ne2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.s4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (s87Var2 = this.H5) != null && (message2 = s87Var2.k) != null) {
            return uh3.n(message2.saved_peer_id);
        }
        if (i == 0 && (s87Var = this.F5) != null && (message = s87Var.k) != null) {
            return uh3.n(message.saved_peer_id);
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
        tL_messages_toggleBotInAttachMenu.bot = yg7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new lp1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void ja() {
        this.R4 = true;
        qu1 qu1Var = this.w9;
        ol.r(qu1Var.f0);
        qu1Var.z = false;
        in1 in1Var = new in1(this, (byte) 29);
        int i = this.W7;
        if (i != 0) {
            tb(i, 0, false, this.V7 ? 1 : 0, true, 0, null, null, in1Var);
            return;
        }
        int i2 = this.U7;
        if (i2 > 0) {
            tb(i2, 0, true, this.V7 ? 1 : 0, true, 0, null, null, in1Var);
            return;
        }
        sb(!this.Rb, in1Var);
        this.Rb = false;
        if (!this.V4.isEmpty()) {
            this.c5 = true;
            this.b5 = ((Integer) this.V4.get(0)).intValue();
        }
    }

    public final void jb() {
        ml7 j;
        zv1 zv1Var = this.Da;
        if (zv1Var != null) {
            Drawable l = zv1Var.l();
            if (this.fragmentView != null) {
                l = this.m1.getBackgroundImage();
            }
            if (l instanceof u92) {
                l = ((u92) l).c(true);
            }
            if (l instanceof ml7) {
                ((ml7) l).x(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof r77) && (j = ((r77) themedDrawable).j()) != null) {
                j.x(false);
            }
        }
    }

    public final boolean jc() {
        ns1 ns1Var = this.a0;
        if (ns1Var != null && ns1Var.getVisibility() == 0) {
            SharedPreferences e1 = yg7.e1();
            if (!e1.getBoolean("gifhint", false)) {
                e1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.t2 == null) {
                    if (!this.t5) {
                        ns1 ns1Var2 = this.a0;
                        if (ns1Var2 != null) {
                            ns1Var2.a0();
                            gw6.d0(ns1Var2.R).Y0(true, true, false, 0);
                            oz1 oz1Var = ns1Var2.V0;
                            oz1Var.L(false, false);
                            oz1Var.Q(false, false);
                            oz1Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        pu1 pu1Var = this.m1;
                        int indexOfChild = pu1Var.indexOfChild(this.U);
                        if (indexOfChild != -1) {
                            ns1 ns1Var3 = this.a0;
                            ns1Var3.a0();
                            gw6.d0(ns1Var3.R).Y0(true, true, false, 0);
                            oz1 oz1Var2 = ns1Var3.V0;
                            oz1Var2.L(false, false);
                            oz1Var2.Q(false, false);
                            oz1Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.L2 = view;
                            view.setBackgroundResource(2131232694);
                            int i = indexOfChild + 1;
                            pu1Var.addView(this.L2, i, sye.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            ek5 x4 = x4(310.0f, 3, i, false);
                            this.t2 = x4;
                            x4.d = 2300L;
                            x4.u(of6.M0(2131743907, null));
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
                if (this.K1 != null && yg7.e1().getInt("savedhint", 0) < 1) {
                    this.K1.w();
                    this.Mc = true;
                    yg7.e1().edit().putInt("savedhint", yg7.e1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", yg7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.L1 != null && yg7.e1().getInt("savedsearchhint", 0) < 1) {
                    this.L1.w();
                    this.Mc = true;
                    yg7.e1().edit().putInt("savedsearchhint", yg7.e1().getInt("savedsearchhint", 0) + 1).apply();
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
            s87 s87Var = (s87) arrayList.get(i3);
            int i4 = s87Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.D0.N.add(s87Var);
            }
            i3++;
        }
        wr1 wr1Var = this.A0;
        if (wr1Var != null) {
            wr1Var.setEmptyView(null);
        }
        if (this.D0.N.isEmpty()) {
            sc(true);
        }
        ku1 ku1Var = this.D0;
        ku1Var.M = true;
        ku1Var.J(true);
        i6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 81, new op1(this, i, i2, z), new ho1(this, (byte) 18));
    }

    public final int k7() {
        return this.m1.getBackgroundSizeY();
    }

    public final boolean k8() {
        if (c8()) {
            return getMessagesController().F1().e();
        }
        i7c i7cVar = this.g2;
        if (i7cVar == null || !i7cVar.a.f) {
            return false;
        }
        if (!ne2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!lhc.w(user) || !user.bot_forum_sidebar) {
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
            gw6.d0(this.currentAccount).H0(false, true, null);
            la(user.id, this.D8, false);
        }
    }

    public final void kb() {
        boolean z;
        s87 s87Var;
        CharSequence charSequence;
        boolean z2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j;
        rs1 rs1Var;
        ns1 ns1Var = this.a0;
        if (ns1Var != null && ns1Var.s2) {
            return;
        }
        TLRPC.SuggestedPost suggestedPost = null;
        if (!this.m5 && ns1Var != null && (rs1Var = this.d1) != null && rs1Var.getVisibility() != 0) {
            s87Var = this.F5;
            charSequence = ol.n1(this.a0.getDraftMessage());
            z = this.a0.N3;
        } else {
            z = true;
            s87Var = null;
            charSequence = null;
        }
        if (this.E5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        gw6 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && ol.X0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Y = mediaDataController.Y(charSequenceArr, z2, false);
        long N5 = N5(s87Var);
        TLRPC.DraftMessage T = getMediaDataController().T(this.l6, N5);
        if (T != null) {
            richMessage = T.rich_message;
        } else {
            richMessage = null;
        }
        gw6 mediaDataController2 = getMediaDataController();
        long j2 = this.l6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (s87Var != null && !s87Var.p && s87Var.j1 == null && !this.E5) {
            message = s87Var.k;
        } else {
            message = null;
        }
        qv1 qv1Var = this.D5;
        db7 db7Var = this.y5;
        if (db7Var != null) {
            suggestedPost = db7Var.c();
        }
        TLRPC.SuggestedPost suggestedPost2 = suggestedPost;
        ns1 ns1Var2 = this.a0;
        if (ns1Var2 != null) {
            j = ns1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.U1(j2, N5, charSequence2, Y, message, qv1Var, suggestedPost2, j, !z, false, richMessage);
    }

    public final void kc() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                ol.e3(new lz(this, (byte) 4), 1000L);
            }
        }
    }

    public final void kd(boolean z) {
        String M0;
        if (this.g4 != 3 && !lhc.w(this.f)) {
            rr1 rr1Var = this.p1;
            if (rr1Var != null && this.s4 != 0) {
                if (this.x4) {
                    Bd();
                } else {
                    boolean z2 = this.v4;
                    s87 s87Var = this.m4;
                    if (z2) {
                        if (s87Var != null && s87Var.x2()) {
                            this.p1.setTitle(of6.G(this.m4.M1(), "Comments", new Object[0]));
                        } else {
                            this.p1.setTitle(of6.M0(2131751953, null));
                        }
                    } else if (s87Var != null) {
                        rr1Var.setTitle(of6.G(s87Var.M1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.q4 != null) {
                if (this.m4.M1() == 0) {
                    if (this.v4) {
                        M0 = of6.M0(2131747944, null);
                    } else {
                        M0 = of6.M0(2131747886, null);
                    }
                } else {
                    M0 = of6.M0(2131751332, null);
                }
                s87 s87Var2 = this.q4;
                s87Var2.k.message = M0;
                s87Var2.v = M0;
                if (z) {
                    this.D0.M(s87Var2, true, false);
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
                ada b = ada.b(str, this.l6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = X6();
                z3 = z2;
                b.L = z3;
                b.Q = j2;
                b.R = j7();
                b.T = this.y5;
                cda.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.l6, false, false, true, 0, 0, null, -1, j2, j7(), this.y5);
            k5 accountInstance = getAccountInstance();
            cda.U(i, this.l6, j, j2, j7(), accountInstance, this.D5, null, this.F5, this.m4, this.H5, this.y5, null, X6(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            E4();
        }
    }

    public final void l5() {
        ld2 ld2Var;
        ek5 ek5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        ek5 ek5Var2 = this.M1;
        if (ek5Var2 != null && !ek5Var2.W && !this.Oc && this.Lc && !this.yd.f && System.currentTimeMillis() - this.Nc > 1800 && yg7.e1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof ld2) {
                        ld2Var = (ld2) childAt;
                        fa9 fa9Var = ld2Var.O;
                        s87 primaryMessageObject = ld2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !fa9Var.s.isEmpty()) {
                            ld2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + fa9Var.c;
                            if (f >= ol.M(240.0f) && f <= (ol.q.y - ol.M(25.0f)) - ol.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    ld2Var = null;
                    break;
                }
            }
            if (ld2Var != null) {
                fa9 fa9Var2 = ld2Var.O;
                this.Oc = true;
                ld2Var.getLocationInWindow(iArr);
                this.M1.setTranslationY(((iArr[1] - ek5Var.getTop()) - ol.M(120.0f)) + fa9Var2.c);
                this.M1.p(0.0f, (((ca9) fa9Var2.s.get(0)).z / 2.0f) + (-ol.M(16.0f)) + iArr[0] + fa9Var2.b);
                this.M1.w();
                yg7.e1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            ol.r(new lz(this, (byte) 16));
            ol.e3(new lz(this, (byte) 16), 2000L);
        }
    }

    public final void l6(ld2 ld2Var, s87 s87Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        ld2 ld2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        s87 s87Var2 = s87Var;
        final rv0 rv0Var = new rv0(this, s87Var2, characterStyle, (byte) 26);
        by5 L = by5.L(this, ld2Var);
        vz9 vz9Var = new vz9(getParentActivity(), this.Da);
        L.p = new en1(vz9Var, (byte) 0);
        if (!str.startsWith("video?") && !k11.g(Uri.parse(str), false, null)) {
            z = true;
        } else {
            z = false;
        }
        boolean S2 = getMessagesController().S2(str);
        if (S2 && z) {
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
            ld2Var2 = ld2Var;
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
            String M0 = of6.M0(i4, null);
            z4 = z;
            i = 2131232273;
            str2 = "mailto:";
            fe7 fe7Var = new fe7(this, str, characterStyle, s87Var2, ld2Var, z2, z3, rv0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            s87Var2 = s87Var2;
            z6 = z2;
            ld2Var2 = ld2Var;
            L.b(i3, M0, fe7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, of6.M0(2131747507, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    rv0 rv0Var2 = rv0Var;
                    bw1 bw1Var = this;
                    switch (b) {
                        case 0:
                            bw1Var.S8(rv0Var2, str3);
                            return;
                        default:
                            bw1Var.T8(rv0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !S2) {
            L.b(2131231932, of6.M0(2131747505, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    rv0 rv0Var2 = rv0Var;
                    bw1 bw1Var = this;
                    switch (b) {
                        case 0:
                            bw1Var.S8(rv0Var2, str3);
                            return;
                        default:
                            bw1Var.T8(rv0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia m1 = s87.m1(s87Var2);
        if ((m1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = m1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            L.b(2131231841, of6.M0(2131747504, null), new gn1(this, s87Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751720;
        } else if (startsWith) {
            i2 = 2131751718;
        } else {
            i2 = 2131751719;
        }
        L.b(2131232111, of6.M0(i2, null), new sg(this, str, s87Var2, startsWith, (byte) 5), false);
        if (S2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232524, of6.M0(2131742485, null), new im1(this, str, (byte) 2), false);
        }
        vz9Var.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            vz9Var.f(ld2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof hec) {
            String d = k11.d(((hec) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            vz9Var.f(ld2Var2, characterStyle2, spannableString2, false);
        } else {
            vz9Var.f(ld2Var2, characterStyle2, null, false);
        }
        showDialog(vz9Var);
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
            s87 s87Var = (s87) z00.g(1, arrayList);
            if ((((s87) arrayList.get(0)).k.date >= i && s87Var.k.date <= i) || (s87Var.k.date >= i && this.U6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    s87 s87Var2 = (s87) arrayList.get(size);
                    if (s87Var2.k.date >= i && s87Var2.e1() != 0) {
                        int e1 = s87Var2.e1();
                        if (s87.B0(s87Var2.k) != this.d7) {
                            i4 = 0;
                        }
                        k(e1, 0, false, i4, true, 0);
                        return;
                    }
                }
            } else if (!uh3.B(this.l6)) {
                int M0 = this.C0.M0();
                int K0 = this.C0.K0();
                while (true) {
                    if (K0 <= M0) {
                        ku1 ku1Var = this.D0;
                        int i5 = ku1Var.K;
                        if (K0 >= i5 && K0 < ku1Var.L && (message = ((s87) arrayList.get(K0 - i5)).k) != null) {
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
                pd pdVar = this.ic;
                if (pdVar != null) {
                    pdVar.dismiss();
                }
                fd(false);
                pd pdVar2 = new pd(3, this.Da, getParentActivity());
                this.ic = pdVar2;
                pdVar2.setOnCancelListener(this.La);
                this.ic.q(1000L);
                int i6 = this.n6;
                this.s9 = i6;
                this.u9 = false;
                this.z6.add(Integer.valueOf(i6));
                this.t9 = 0;
                this.v9 = false;
                yg7 messagesController = getMessagesController();
                long j = this.l6;
                long j2 = this.d7;
                int i7 = this.classGuid;
                int i8 = this.g4;
                long j3 = this.s4;
                int i9 = this.C4;
                int i10 = this.n6;
                this.n6 = i10 + 1;
                messagesController.f3(j, j2, false, 30, 0, i, true, 0, i7, 4, i8, j3, i9, i10, this.x4);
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
        tL_messages_toggleBotInAttachMenu.bot = yg7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new lp1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void la(long j, String str, boolean z) {
        ma();
        d51 d51Var = this.Y1;
        if (d51Var != null) {
            d51Var.a1(j, str, z, false);
        }
    }

    public final void lb() {
        ld2 ld2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.A0.getChildCount()) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof rg2) && childAt.getBottom() > 0 && childAt.getTop() < this.A0.getHeight()) {
                ld2Var = childAt;
                break;
            }
            if (childAt instanceof ld2) {
                ld2 ld2Var2 = (ld2) childAt;
                int min = Math.min(ld2Var2.getBottom(), this.A0.getHeight()) - Math.max(0, ld2Var2.getTop());
                if (min > i2) {
                    ld2Var = ld2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (ld2Var != null) {
            zr1 zr1Var = this.C0;
            this.A0.getClass();
            zr1Var.h1(RecyclerView.S(ld2Var), ld2Var.getTop() - ((int) this.R9), false);
        }
    }

    public final void lc(s87 s87Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        t31 G = b41.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new jm1(this, i);
        G.k(true);
        this.V3 = s87Var;
        this.W3 = i;
    }

    public final void ld(int i, s87 s87Var) {
        s87 s87Var2;
        SparseArray sparseArray = this.I6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (s87Var == null) {
            s87Var2 = new s87(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            s87Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            s87 s87Var3 = (s87) this.G6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (s87Var3 != null) {
                if (s87Var == null) {
                    s87Var3.C = s87Var2;
                } else {
                    s87Var3.C = s87Var;
                }
                ku1 ku1Var = this.D0;
                if (ku1Var != null) {
                    ku1Var.M(s87Var3, true, false);
                }
            }
        }
        if (s87Var == null) {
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
            ku1 ku1Var = this.D0;
            if (ku1Var.O) {
                int i6 = ku1Var.F;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().R0();
                    return;
                }
                return;
            }
            final int b = ku1Var.b();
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
                    wi5 a = wi5.a(this.currentAccount);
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
            ol.d3(new Runnable() {
                @Override
                public final void run() {
                    bw1.this.p8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void m6(CharacterStyle characterStyle, boolean z, s87 s87Var, ld2 ld2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        s87 s87Var2;
        s87 s87Var3;
        s87 s87Var4;
        TLRPC.WebPage webPage2;
        s87 s87Var5;
        ld2 ld2Var2;
        s87 messageObject;
        ArrayList arrayList;
        n87 n87Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!Z7() && (s87Var == null || (message = s87Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            ld2 ld2Var3 = null;
            if (characterStyle instanceof eec) {
                if (objArr == null || a() == 489000) {
                    ((eec) characterStyle).a();
                    i6();
                    UndoView undoView = this.N3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && ld2Var != null) {
                    ld2Var.i3(-1);
                }
            } else if (characterStyle instanceof iec) {
                TLRPC.User X1 = getMessagesController().X1(Utilities.A(((iec) characterStyle).getURL()));
                if (X1 != null) {
                    yg7.s1(this.currentAccount).H3(X1, null, this, 0);
                }
                if (z && ld2Var != null) {
                    ld2Var.i3(-1);
                }
                Y9(s87Var, false, false);
            } else if (characterStyle instanceof fr4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((fr4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = ld2Var.getMessageObject()) == null) {
                    ld2Var2 = ld2Var;
                } else {
                    if (messageObject.c1() != 0 && (n87Var = (n87) this.P6.f(messageObject.c1())) != null) {
                        arrayList = n87Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = ig4.t(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = of6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    by5 L = by5.L(this, ld2Var);
                    vz9 vz9Var = new vz9(getParentActivity(), this.Da);
                    L.p = new en1(vz9Var, (byte) 0);
                    L.b(2131232111, of6.M0(2131746046, null), new nn1(this, vz9Var, A, (byte) 0), false);
                    ld2Var2 = ld2Var;
                    L.b(2131232085, of6.M0(2131746047, null), new ue7(this, L, messageObject, ld2Var, A, tL_messageEntityFormattedDate, vz9Var, (byte) 5), false);
                    L.b(2131232270, of6.M0(2131746045, null), new on1(this, L, e, tL_messageEntityFormattedDate, arrayList2, vz9Var, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    vz9Var.e(L);
                    vz9Var.f(ld2Var2, characterStyle, spannableString, false);
                    showDialog(vz9Var);
                }
                if (ld2Var2 != null) {
                    ld2Var2.i3(-1);
                }
            } else if (characterStyle instanceof fec) {
                String url = ((fec) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    n6(ld2Var, characterStyle, url.substring(4));
                    if (z && ld2Var != null) {
                        ld2Var.i3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.G6;
                if (s87Var != null) {
                    if (url.startsWith("/")) {
                        if (cec.h) {
                            ns1 ns1Var = this.a0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            ns1Var.L1(s87Var, url, z, z4);
                            if (!z && this.a0.getFieldText() == null) {
                                D7(false);
                            }
                        }
                        if (z && ld2Var != null) {
                            ld2Var.i3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (s87Var.d5()) {
                            webPage2 = s87Var.k.media.webpage;
                            s87Var4 = s87Var;
                        } else {
                            s87 s87Var6 = s87Var.C;
                            if (s87Var6 != null && s87Var6.d5()) {
                                s87Var4 = s87Var.C;
                                webPage2 = s87Var4.k.media.webpage;
                            } else {
                                s87Var4 = s87Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            lx3.D0(this, s87Var4, this.fb, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, X7());
                            return;
                        }
                        if (!s87.K4(s87Var4.k) && (s87Var5 = s87Var4.C) != null) {
                            if (s87.B0(s87Var5.k) == this.l6) {
                                c = 0;
                            }
                            s87 s87Var7 = (s87) sparseArrayArr[c].get(s87Var4.C.e1());
                            if (s87Var7 == null) {
                                s87Var4 = s87Var4.C;
                            } else {
                                s87Var4 = s87Var7;
                            }
                        } else {
                            ld2Var3 = ld2Var;
                        }
                        s87Var4.c0 = intValue / ((float) s87Var4.L0());
                        wa(ld2Var3, s87Var4);
                        return;
                    }
                }
                if (s87Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!s87Var.I3() && (s87Var3 = s87Var.C) != null) {
                        if (s87.B0(s87Var3.k) == this.l6) {
                            c2 = 0;
                        }
                        s87Var2 = (s87) sparseArrayArr[c2].get(s87Var.C.e1());
                    } else {
                        s87Var2 = s87Var;
                    }
                    if (s87Var2 != null) {
                        float f = intValue2;
                        float L0 = f / ((float) s87Var2.L0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.G(s87Var2)) {
                            s87Var2.b0 = L0;
                            mediaController.j0(s87Var2, L0);
                            if (mediaController.F()) {
                                mediaController.U(s87Var2);
                            }
                        } else {
                            s87Var2.c0 = f / ((float) s87Var2.L0());
                            mediaController.U(s87Var2);
                        }
                        if (z && ld2Var != null) {
                            ld2Var.i3(-1);
                        }
                        if (!s87.Q4(s87Var2.k)) {
                            showDialog(new f30(getParentActivity(), this.Da));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c D = c.D(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    ica icaVar = new ica(this, ld2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        dr1 Z9 = Z9(ld2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (Z9 != null) {
                            Z9.b = new pn1(zArr, (byte) 0);
                            Z9.d();
                        }
                        D.m0(new qn1(this, zArr, Z9, userArr, icaVar, (byte) 0), substring);
                    } else {
                        icaVar.run();
                    }
                    if (ld2Var != null) {
                        ld2Var.i3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    dr1 Z92 = Z9(ld2Var, characterStyle);
                    TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
                    tL_payments_getBankCardData.number = substring2;
                    Z92.b = new vm1(this, getConnectionsManager().sendRequest(tL_payments_getBankCardData, new fo0(this, Z92, ld2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().s3, 1, true), (byte) 5);
                    Z92.d();
                    ld2Var.i3(-1);
                } else {
                    oa(characterStyle, url, z, ld2Var, s87Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    n6(ld2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    l6(ld2Var, s87Var, characterStyle, url2);
                    if (ld2Var != null) {
                        ld2Var.i3(-1);
                    }
                } else {
                    Y9(s87Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        k11.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof hec;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || ol.E3(url2)) {
                        if (s87Var != null) {
                            i2 = s87Var.e1();
                        } else {
                            i2 = 0;
                        }
                        if (ta(url2, ld2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (s87Var != null) {
                            TLRPC.MessageMedia messageMedia = s87Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = s87Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || k11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    vc4.g.M(url2);
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(s87Var) == null) {
                                        createArticleViewer(false).L(s87Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (s87Var != null) {
                            i = s87Var.e1();
                        } else {
                            i = 0;
                        }
                        if (!ta(url2, ld2Var, characterStyle, i, 1)) {
                            z3 = z5;
                        } else {
                            return;
                        }
                    }
                    if (k11.A(url2)) {
                        z2 = false;
                    } else {
                        z2 = z3;
                    }
                    Oa(2, url2, characterStyle, ld2Var, z2);
                }
            }
        }
    }

    public final float m7() {
        i7c i7cVar = this.g2;
        if (i7cVar != null) {
            return i7cVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void m8(m8 m8Var) {
        if (Build.VERSION.SDK_INT >= 30 && m8Var != null && m8Var.isShowing()) {
            View contentView = m8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final oe7 oe7Var = new oe7(this, rootView, zArr, m8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(oe7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new ql1(oe7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void m9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof TLRPC.TL_attachMenuBotsBot) {
            TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject;
            yg7.s1(this.currentAccount).i4(tL_attachMenuBotsBot.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
            if (i() != null) {
                tLObject2 = i();
            } else {
                tLObject2 = this.e;
            }
            if (!gw6.v(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    ttb.x(null, 2131753089, b41.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    ttb.x(null, 2131753092, b41.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    ttb.x(null, 2131753088, b41.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !ne2.V(chat)) {
                        ttb.x(null, 2131753090, b41.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && ne2.V(chat2)) {
                        ttb.x(null, 2131753091, b41.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                la(user.id, this.D8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                ky kyVar = new ky(getParentActivity());
                kyVar.setColor(wtb.w0(null, wtb.ia, false));
                uub.h(wtb.L5, null, kyVar);
                kyVar.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                pd pdVar = alertDialog$Builder.a;
                pdVar.W = kyVar;
                pdVar.U = ol.T2(of6.a0("BotRequestAttachPermission", null, 2131752969, lhc.r(user)));
                alertDialog$Builder.j(of6.M0(2131753138, null), new au(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    ii2 ii2Var = new ii2(5, getResourceProvider(), getParentActivity());
                    ii2Var.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
                    ii2Var.setBackground(wtb.L0(false));
                    ii2Var.setMultiline(true);
                    ii2Var.e(ol.T2(of6.a0(null, null, 2131747494, lhc.r(user))), "", true, false, false);
                    if (of6.a0) {
                        M = ol.M(16.0f);
                    } else {
                        M = ol.M(8.0f);
                    }
                    if (of6.a0) {
                        M2 = ol.M(8.0f);
                    } else {
                        M2 = ol.M(16.0f);
                    }
                    ii2Var.setPadding(M, 0, M2, 0);
                    ii2Var.setOnClickListener(new rc1(ii2Var, atomicBoolean, (byte) 7));
                    pdVar.H = (byte) 6;
                    alertDialog$Builder.n(ii2Var);
                }
                alertDialog$Builder.o();
            } else {
                v3d.a(getParentActivity(), new st(this, user, tL_attachMenuBot, (byte) 9), null);
            }
        }
    }

    public final void ma() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            ns1 ns1Var = this.a0;
            if (ns1Var == null || TextUtils.isEmpty(ns1Var.getSlowModeTimer())) {
                ns1 ns1Var2 = this.a0;
                if (ns1Var2 != null && ns1Var2.O7.f) {
                    z = true;
                } else {
                    z = false;
                }
                S5();
                d51 d51Var = this.Y1;
                if (!z && this.g4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                d51Var.V2 = z2;
                d51Var.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                TLRPC.Chat chat = this.e;
                if ((chat == null || this.y5 == null) && !z && this.g4 != 9) {
                    if (chat != null && !ne2.N(chat) && this.e.slowmode_enabled) {
                        this.Y1.X0(10, true);
                    } else {
                        this.Y1.X0(-1, true);
                    }
                } else {
                    this.Y1.X0(1, true);
                }
                d51 d51Var2 = this.Y1;
                d51Var2.b2 = true;
                d51Var2.B2.setVisibility(0);
                d51Var2.Z1 = (byte) 0;
                d51Var2.G0 = false;
                d51Var2.H0 = false;
                d51Var2.o1 = true;
                d51Var2.K0 = null;
                r7 r7Var = d51Var2.w2;
                if (r7Var != null) {
                    d51Var2.v2.setTranslationY(0.0f);
                    r7Var.setVisibility(8);
                }
                this.Y1.v0();
                this.Y1.j0().setText(this.a0.getFieldText());
                d51 d51Var3 = this.Y1;
                d51Var3.z0 = this.Da;
                showDialog(d51Var3);
            }
        }
    }

    public final void mb(defpackage.s87 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.mb(s87):void");
    }

    public final void mc(boolean z) {
        boolean z2;
        w02 w02Var = this.y1;
        if (w02Var != null) {
            if (z && !ne2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            w02Var.e(2, z2, true);
            if (!z) {
                this.U7 = 0;
            }
        }
    }

    public final void md(boolean z) {
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            ns1Var.G2(z);
        }
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        F6(((bda) arrayList.get(0)).d, ((bda) arrayList.get(0)).i);
        cda.W(getAccountInstance(), arrayList, this.l6, this.F5, this.m4, null, this.D5, true, false, this.H5, null, z, i, 0, ((bda) arrayList.get(0)).t, null, X6(), 0L, false, j, j7(), this.y5, null, false);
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

    public final void n5(s87 s87Var) {
        if (s87Var.D == 4 && !this.I8) {
            boolean z = lka.a;
            if (!yg7.e1().contains("mapPreviewType")) {
                this.I8 = true;
                qj.p0(getParentActivity(), this.currentAccount, new in1(this, (byte) 8), true, this.Da);
            }
        }
    }

    public final void n6(ld2 ld2Var, CharacterStyle characterStyle, String str) {
        dr1 Z9 = Z9(ld2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().l0.get(ec8.i(str, false));
        fv0 fv0Var = new fv0(this, ld2Var, str, tL_contact, characterStyle, (byte) 3);
        if (tL_contact != null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                fv0Var.a(X1);
                return;
            } else {
                getMessagesStorage().a.c(new rv0(this, tL_contact, fv0Var, (byte) 27));
                return;
            }
        }
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = ec8.i(str, false);
        Z9.b = new vm1(this, getConnectionsManager().sendRequest(tL_contacts_resolvePhone, new co0(this, Z9, fv0Var, (byte) 15)), (byte) 2);
        Z9.d();
    }

    public final int n7() {
        return (int) (m7() * ol.M(71.0f));
    }

    public final boolean n8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.n8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void n9(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                TLRPC.User user = tL_contacts_resolvedPeer.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    TLRPC.TL_messages_getAttachMenuBot tL_messages_getAttachMenuBot = new TLRPC.TL_messages_getAttachMenuBot();
                    tL_messages_getAttachMenuBot.bot = yg7.s1(this.currentAccount).o1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getAttachMenuBot, new xl(this, user, (byte) 14));
                }
            }
        }
    }

    public final void na() {
        oy2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        S5();
        this.Y1.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.Y1.X0(1, false);
        d51 d51Var = this.Y1;
        d51Var.Y2 = true;
        d51Var.b0(null);
        this.Y1.v0();
        d51 d51Var2 = this.Y1;
        d51Var2.z0 = this.Da;
        if (this.visibleDialog != null) {
            d51Var2.show();
        } else {
            showDialog(d51Var2);
        }
    }

    public final void nb(long j) {
        zr1 zr1Var;
        s87 messageObject;
        int h7;
        int abs;
        int i = -1;
        if (this.A0 != null && (zr1Var = this.C0) != null && zr1Var.y < 0) {
            int i2 = 0;
            if (this.W6[0] && zr1Var.K0() == 0) {
                this.F7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                if (RecyclerView.S(childAt) >= 0 && (childAt instanceof ld2) && (messageObject = ((ld2) childAt).getMessageObject()) != null && messageObject.Y1() == j && (abs = Math.abs((h7 = h7(childAt)))) < i3) {
                    i = messageObject.e1();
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
        int i;
        if (this.Z3 != null) {
            cn0 cn0Var = this.yd;
            if (cn0Var.f != z) {
                cn0Var.a(z, true);
                if (!z && this.g4 == 7) {
                    u86 u86Var = (u86) this.a4.getLayoutManager();
                    Object E = this.b4.E((u86Var.M0() + u86Var.K0()) / 2);
                    Object E2 = this.b4.E(u86Var.K0());
                    Object E3 = this.b4.E(u86Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.D0.G();
                        int K0 = this.C0.K0();
                        int M0 = this.C0.M0();
                        int i2 = ((s87) E).k.id;
                        int i3 = ((s87) E2).k.id;
                        int i4 = ((s87) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((s87) G.get(i6)).k.id == i3) {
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
                            if (((s87) G.get(i6)).k.id == i4) {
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
                            if (((s87) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.C0.g1(this.D0.K + i5, (this.A0.getHeight() - V6((s87) G.get(i5), true)) / 2);
                        }
                    }
                }
                un unVar = this.k3;
                if (unVar != null) {
                    if (cn0Var.f) {
                        i = 2131745533;
                    } else {
                        i = 2131745532;
                    }
                    unVar.c(of6.M0(i, null), !of6.a0, true);
                }
                ek5 ek5Var = this.M1;
                if (ek5Var != null && ek5Var.W) {
                    ek5Var.f(true);
                }
                zt1 zt1Var = this.Q1;
                if (zt1Var != null && zt1Var.W) {
                    zt1Var.f(true);
                }
                ns1 ns1Var = this.a0;
                if (ns1Var != null) {
                    ns1Var.M0();
                }
                od();
            }
        }
    }

    public final void nd(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        w02 w02Var = this.y1;
        boolean z3 = false;
        if (w02Var != null) {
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
            w02Var.b(6).c = z;
            n17 n17Var = w02Var.e[6];
            if (n17Var != null) {
                ((ew1) n17Var.b).b(z, true);
            }
            w02 w02Var2 = this.y1;
            if (this.pb) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            w02Var2.b(5).c = z2;
            n17 n17Var2 = w02Var2.e[5];
            if (n17Var2 != null) {
                ((ew1) n17Var2.b).b(z2, true);
            }
        }
        this.L3 = i3;
        this.M3 = i2;
        od();
        un unVar = this.k3;
        if (unVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            unVar.setClickable(z3);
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
            if ((eVar instanceof bw1) && ((bw1) eVar).X7()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.o5(boolean):void");
    }

    public final void o6(defpackage.gg0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.o6(gg0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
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
                qj.c0(this.currentAccount, tL_error, this, tLObject2, new Object[0]);
            }
        } else {
            if (tLObject instanceof TLRPC.Updates) {
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                getMessagesController().i4(updates.users, false);
                getMessagesController().b4(updates.chats, false);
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
            getNotificationCenter().k(ds7.Q, Long.valueOf(j));
            getMessagesController().g5(null);
            getNotificationCenter().k(ds7.r, new Object[0]);
            ds7 notificationCenter = getNotificationCenter();
            int i2 = yg7.s5;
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
            Pc(false);
        }
    }

    public final void o9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.s87 r11, defpackage.ld2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.o9(java.lang.String, android.text.style.CharacterStyle, s87, ld2, int, int):void");
    }

    public final void oa(final CharacterStyle characterStyle, final String str, boolean z, final ld2 ld2Var, final s87 s87Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (ld2Var != null) {
                    ld2Var.i3(-1);
                }
                String substring = str.substring(1);
                dr1 Z9 = Z9(ld2Var, characterStyle);
                TLObject c2 = getMessagesController().c2(substring);
                qn1 qn1Var = new qn1(this, Z9, ld2Var, substring, characterStyle);
                TL_account.checkUsername checkusername = new TL_account.checkUsername();
                checkusername.username = substring;
                Z9.b = new vm1(this, getConnectionsManager().sendRequest(checkusername, new fo0(this, c2, qn1Var, substring, Z9, (byte) 4)), (byte) 6);
                Z9.d();
                return;
            } else if (characterStyle == null) {
                ky0 ky0Var = new ky0(1, (rtb) this.Da, (Context) getParentActivity(), false);
                ky0Var.F();
                if (str.startsWith("video?")) {
                    i = Utilities.z(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    ky0Var.O = ol.h0(i2, false, false);
                    ky0Var.P = false;
                } else {
                    ky0Var.O = k11.d(str, true);
                    ky0Var.P = false;
                    ky0Var.Q = true;
                }
                CharSequence[] charSequenceArr = (Z7() || !(s87Var == null || (message = s87Var.k) == null || !message.noforwards)) ? new CharSequence[]{of6.M0(2131747531, null)} : new CharSequence[]{of6.M0(2131747531, null), of6.M0(2131751724, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        bw1.this.o9(str, characterStyle, s87Var, ld2Var, i2, i3);
                    }
                };
                ky0Var.L = charSequenceArr;
                ky0Var.K = onClickListener;
                ky0Var.G0 = new o1(ld2Var, (byte) 12);
                showDialog(ky0Var);
                return;
            } else {
                if (ld2Var != null) {
                    ld2Var.i3(-1);
                }
                l6(ld2Var, s87Var, characterStyle, str);
                return;
            }
        }
        Y9(s87Var, false, false);
        String c = k11.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!ne2.O(lowerCase, this.e) && !lhc.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().G3(lowerCase, this, 0, Z9(ld2Var, characterStyle));
                    return;
                } else {
                    Oa(0, str, characterStyle, ld2Var, false);
                    return;
                }
            }
            rr1 rr1Var = this.p1;
            if (rr1Var != null) {
                rr1Var.e(false, false);
            } else {
                Qb();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Oa(0, str, characterStyle, ld2Var, false);
        } else {
            int i3 = this.g4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new ni5(str, this.resourceProvider));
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
        wr1 wr1Var = this.A0;
        if (wr1Var != null && this.C0 != null) {
            for (int childCount = wr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                i2 = RecyclerView.S(childAt);
                if (i2 >= 0) {
                    if (childAt instanceof ld2) {
                        if (((ld2) childAt).getCurrentMessagesGroup() == null) {
                            i = h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof em1) {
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

    public final void oc(TLRPC.TL_game tL_game, s87 s87Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
            String M0 = of6.M0(2131689472, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            if (X1 != null) {
                str3 = ix2.m(0, X1.first_name, X1.last_name);
            }
            pdVar.U = of6.a0(null, null, 2131752991, str3);
            alertDialog$Builder.j(of6.M0(2131747545, null), new pp1(this, tL_game, s87Var, str, j));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            showDialog(pdVar);
            return;
        }
        String p = lhc.p(X1);
        if (!ol.P1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (X1 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new z5d(str, str2, tL_game.title, tL_game.short_name, s87Var));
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
        z5d.a0(str, s87Var, parentActivity, str6, str3);
    }

    public final void od() {
        un unVar = this.j3;
        if (unVar != null) {
            boolean z = !of6.a0;
            int i = this.L3;
            if (i < 0) {
                unVar.c("", z, true);
            } else if (i == 0) {
                unVar.c(of6.M0(2131747885, null), z, true);
            } else if (this.G3) {
                unVar.c(of6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.g4 != 7 && !this.yd.f) {
                unVar.c(of6.a0(null, null, 2131747543, Integer.valueOf(this.M3 + 1), Integer.valueOf(this.L3)), z, true);
            } else {
                unVar.c(of6.G(i, "SearchMessagesResultCount", of6.E(i, ' ')), z, true);
            }
        }
    }

    @Override
    public final void onActivityResultFragment(int r12, int r13, final android.content.Intent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.onActivityResultFragment(int, int, android.content.Intent):void");
    }

    @Override
    public final boolean onBackPressed(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.onBackPressed(boolean):boolean");
    }

    @Override
    public final void onBecomeFullyHidden() {
        ArrayList arrayList;
        J7();
        if (!getMessagesController().L3() && getMessagesController().H3 <= 0 && getMessagesController().b4 < 2 && !getUserConfig().p() && (arrayList = this.M6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                s87 s87Var = (s87) arrayList.get(i);
                if (s87Var != null && !s87Var.O3() && ((s87.Q4(s87Var.k) || s87Var.g4()) && !s87Var.E4() && (s87Var.k.media_unread || ne2.V(this.e)))) {
                    r8c.z(s87Var, false);
                }
            }
        }
        this.U3 = false;
        K7();
        ArrayList arrayList2 = r8c.R;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        j11 j11Var = this.tc;
        if (j11Var != null) {
            j11Var.a(false);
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
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.p1();
                ns1 ns1Var2 = this.a0;
                ns1Var2.U0 = false;
                oz1 oz1Var = ns1Var2.V0;
                if (oz1Var != null) {
                    oz1Var.s(false);
                }
            }
            this.Tb = false;
        }
        if (this.K1 != null) {
            ol.e3(new ho1(this, (byte) 29), 600L);
        }
        if (this.H4 && !this.I4) {
            this.I4 = true;
            t31 I = b41.b0(this).I(2131623993, of6.M0(2131743238, null), of6.M0(2131743240, null));
            I.j = 5000;
            I.w = new aq1(this, (byte) 0);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        mf2 mf2Var = this.xa;
        if (mf2Var != null && mf2Var.d()) {
            this.xa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        s87 s87Var;
        long j;
        long j2;
        long j3;
        rr1 rr1Var = this.p1;
        if (rr1Var != null) {
            ViewTreeObserver viewTreeObserver = rr1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new hq1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        M5(true);
        if (!ol.P1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.C0() || !PhotoViewer.r0().V0()) && (s87Var = MediaController.y().v0) != null && s87.K4(s87Var.k)) {
                    PhotoViewer.r0().T1(null, this, this.Da);
                    getFileLoader().e0(s87Var.F0(), false);
                    MediaController.y().m(true, true, false, true);
                    PhotoViewer r0 = PhotoViewer.r0();
                    if (s87Var.D != 0) {
                        j = this.l6;
                        j2 = this.d7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (r0.m1(s87Var, null, null, null, null, null, null, 0, this.fb, null, j, j2, j3, false, null, null)) {
                        PhotoViewer.r0().k4 = this;
                    }
                    G7(false);
                    MediaController.y().w0 = null;
                }
            } else if (PhotoViewer.C0() && PhotoViewer.r0().m2) {
                PhotoViewer r02 = PhotoViewer.r0();
                if (r02.G2.c0()) {
                    if (r02.Z2) {
                        r02.G2.r0(false);
                    }
                    MediaController y = MediaController.y();
                    llc llcVar = r02.G2;
                    s87 s87Var2 = r02.S4;
                    if (llcVar != null && s87Var2 != null) {
                        int i = s87Var2.K1;
                        pe4.H(i).e0(s87Var2.F0(), true);
                        y.G0 = false;
                        y.n();
                        y.F0 = llcVar;
                        y.v0 = s87Var2;
                        int i2 = y.n0 + 1;
                        y.n0 = i2;
                        llcVar.K = new pr6(y, i2, s87Var2, (byte) 1);
                        y.Q0 = false;
                        TextureView textureView = y.H0;
                        if (textureView != null) {
                            llcVar.z0(textureView);
                        }
                        y.e(s87Var2);
                        y.o0();
                        y.h0 = false;
                        s87 s87Var3 = y.v0;
                        y.v0 = s87Var2;
                        if (!lka.k(true)) {
                            y.z0(y.s);
                        }
                        y.y0(y.v0);
                        ds7.f(i).k(ds7.h2, s87Var2, s87Var3);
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
        vs1 vs1Var = this.va;
        float f = 0.0f;
        if (z && this.qa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof bw1) {
                this.R4 = true;
                bw1 bw1Var = (bw1) eVar;
                bw1Var.sa = this;
                this.fragmentView.setAlpha(0.0f);
                this.m1.setSkipBackgroundDrawing(true);
                this.p1.setTranslationY(ol.M(8.0f));
                this.p1.getAvatarImageView().setAlpha(0.0f);
                this.p1.getAvatarImageView().setTranslationY(-ol.M(8.0f));
                this.ra = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ns1 ns1Var = this.a0;
                if (ns1Var != null) {
                    ns1Var.measure(View.MeasureSpec.makeMeasureSpec(ol.q.x, 1073741824), -2146483649);
                }
                qs1 qs1Var = this.T;
                if (qs1Var != null) {
                    qs1Var.measure(View.MeasureSpec.makeMeasureSpec(ol.q.x, 1073741824), -2146483649);
                }
                ns1 ns1Var2 = this.a0;
                if (ns1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = ns1Var2.getMeasuredHeight();
                }
                qs1 qs1Var2 = this.T;
                if (qs1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = qs1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                ns1 ns1Var3 = bw1Var.a0;
                if (ns1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = ns1Var3.getMeasuredHeight();
                }
                qs1 qs1Var3 = this.T;
                if (qs1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = qs1Var3.getMeasuredHeight();
                }
                this.na = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new sk(this, bw1Var, (byte) 6));
                Rc();
                AnimatorSet animatorSet = new AnimatorSet();
                this.ua = animatorSet;
                animatorSet.addListener(new fr1(this, bw1Var, runnable));
                this.ua.setDuration(300L);
                this.ua.setInterpolator(j63.f);
                this.ua.playTogether(ofFloat2);
                ol.e3(vs1Var, 200L);
                return this.ua;
            }
        }
        if (this.Ia && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof q5c) {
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
                ofFloat.addUpdateListener(new ze0(this, (byte) 2));
                this.Ja = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                pu1 pu1Var = this.m1;
                if (pu1Var != null) {
                    pu1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.ua = animatorSet2;
                animatorSet2.addListener(new gr1(this, z, runnable));
                this.ua.setDuration(150L);
                this.ua.playTogether(ofFloat);
                if (z) {
                    ol.e3(vs1Var, 200L);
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
        pd pdVar = this.P;
        if (pdVar != null && dialog == pdVar) {
            getMessagesController().V(0, this.l6, false);
            qo5 qo5Var = this.parentLayout;
            if (qo5Var != null && !qo5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
                removeSelfFromStack();
                ((e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1)).finishFragment();
                return;
            }
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        boolean z;
        loa loaVar;
        t00 t00Var = this.rb;
        if (t00Var != null) {
            t00Var.w = null;
            jra jraVar = (jra) t00Var.d;
            if (jraVar.e(t00Var)) {
                jraVar.a(false);
            }
        }
        long j = this.l6;
        int[] iArr = r8c.O;
        ArrayList arrayList = new ArrayList(r8c.T.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s87 s87Var = (s87) obj;
            if (s87.B0(s87Var.k) == j) {
                r8c.B(s87Var);
            }
        }
        getMessagesController().C4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        t02 t02Var = this.c4;
        if (t02Var != null) {
            ol.r(t02Var.f);
            t02Var.I = false;
            fd4 fd4Var = t02Var.h;
            fd4Var.e &= fd4Var.d;
            fd4Var.b();
            uc4 uc4Var = t02Var.G;
            if (uc4Var != null) {
                uc4Var.a.b(false);
                uc4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = vc4.a.a;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            ns1Var.g1();
        }
        rr1 rr1Var = this.p1;
        if (rr1Var != null && (loaVar = rr1Var.d0) != null) {
            loaVar.b(rr1Var.H);
        }
        fs1 fs1Var = this.X1;
        if (fs1Var != null && fs1Var.getAdapter() != null) {
            this.X1.getAdapter().P();
        }
        d51 d51Var = this.Y1;
        if (d51Var != null) {
            d51Var.d();
        }
        r rVar = this.q3;
        if (rVar != null) {
            rVar.j();
        }
        oy2 e = oy2.e();
        if (e.l == this.J9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.ea);
        ds7.e().j(this.fa);
        getNotificationCenter().j(this.ga);
        getNotificationCenter().j(this.ha);
        K7();
        ho1 ho1Var = this.d6;
        if (ho1Var != null) {
            ol.r(ho1Var);
            this.d6 = null;
        }
        ds7 notificationCenter = getNotificationCenter();
        dt1 dt1Var = this.Ma;
        notificationCenter.getClass();
        boolean z2 = d21.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(dt1Var)) {
                notificationCenter.o();
            }
            yg7 messagesController = getMessagesController();
            long j2 = this.l6;
            if (this.g4 == 1) {
                z = true;
            } else {
                z = false;
            }
            messagesController.X4(j2, z, false);
            if (this.w4) {
                this.w4 = false;
                getMessagesController().k4(this.l6);
            }
            gea geaVar = this.Eb;
            if (geaVar != null) {
                geaVar.a();
                this.Eb = null;
            }
            getNotificationCenter().n(this, ds7.s);
            if (this.g4 == 0 && ol.P1()) {
                getNotificationCenter().k(ds7.h0, Long.valueOf(this.l6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController y = MediaController.y();
                if (y.T1 == null) {
                    y.T1 = new ew(y, (byte) 9);
                }
                a.d.postDelayed(y.T1, 5000L);
            }
            f54 f54Var = this.T3;
            if (f54Var != null) {
                f54Var.g();
            }
            if (this.f != null) {
                getMessagesController().h1.remove(Long.valueOf(this.f.id));
            }
            ol.z2(getParentActivity(), this.classGuid);
            d51 d51Var2 = this.Y1;
            if (d51Var2 != null) {
                d51Var2.C0();
                this.Y1 = null;
            }
            ol.L3(getParentActivity());
            if (ne2.T(this.e)) {
                getMessagesController().i5(this.e, this.classGuid, true, null);
                TLRPC.ChatFull chatFull = this.s8;
                if (chatFull != null && chatFull.linked_chat_id != 0) {
                    getMessagesController().i5(getMessagesController().M0(Long.valueOf(this.s8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            qu1 qu1Var = this.w9;
            if (qu1Var != null) {
                qu1Var.e(false);
            }
            yr1 yr1Var = this.B0;
            if (yr1Var != null) {
                yr1Var.N();
            }
            ws1 ws1Var = this.Va;
            if (ws1Var != null) {
                ws1Var.c();
            }
            this.Aa = null;
            qo5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!Ld ? 1 : 0);
                qo5 parentLayout2 = getParentLayout();
                if (parentLayout2 != null && parentLayout2.getPulledDialogs() != null) {
                    int i3 = 0;
                    while (i3 < parentLayout2.getPulledDialogs().size()) {
                        if (((be0) parentLayout2.getPulledDialogs().get(i3)).b > indexOf) {
                            parentLayout2.getPulledDialogs().remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                }
            }
            Ld = false;
            j11 j11Var = this.tc;
            if (j11Var != null) {
                j11Var.a(false);
                this.tc = null;
            }
            vd2 vd2Var = this.Fa;
            bw1 bw1Var = vd2Var.a;
            ArrayList arrayList2 = vd2Var.f;
            ArrayList arrayList3 = vd2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                bw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                bw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            tx8 tx8Var = this.v8;
            if (tx8Var != null) {
                tx8Var.b(true);
                this.v8 = null;
            }
            d1b d1bVar = this.pd;
            if (d1bVar != null) {
                d1bVar.setMessageCell(null);
                ol.C2(this.pd);
                this.pd = null;
                return;
            }
            return;
        }
        dl4.i("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.dc = true;
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null && s87.K4(s87Var.k)) {
            MediaController.y().m(true, true, false, false);
        } else {
            MediaController.y().r0(this.N8, null, null, false);
        }
        d1b d1bVar = this.pd;
        if (d1bVar != null) {
            d1bVar.setMessageCell(null);
            ol.C2(this.pd);
            this.pd = null;
        }
        super.onRemoveFromParent();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        d51 d51Var;
        d51 d51Var2;
        boolean z;
        boolean z2;
        boolean z3;
        w22 w22Var;
        ns1 ns1Var = this.a0;
        boolean z4 = false;
        if (ns1Var != null && i == 2 && ns1Var.Y3 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                cda.B(ns1Var.R).n0(ns1Var.X3, ns1Var.Y3);
            }
            ns1Var.Y3 = null;
            ns1Var.X3 = null;
        }
        fs1 fs1Var = this.X1;
        if (fs1Var != null && fs1Var.getAdapter() != null) {
            o57 adapter = this.X1.getAdapter();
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
            d51 d51Var3 = this.Y1;
            if (d51Var3 != null) {
                d51Var3.p1.n0();
            }
            eg2 eg2Var = this.Aa;
            if (eg2Var != null && (w22Var = eg2Var.N1) != null) {
                w22Var.p1.n0();
            }
        } else if ((i == 5 || i == 30) && (d51Var = this.Y1) != null) {
            if (i == 5 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                d51Var.K0();
            }
        } else if ((i == 17 || i == 18) && (d51Var2 = this.Y1) != null) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d51Var2.p1;
            if (iArr.length > 0 && iArr[0] == 0) {
                z4 = true;
            }
            chatAttachAlertPhotoLayout.j0(z4);
            this.Y1.p1.n0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                String M0 = of6.M0(2131689472, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.M0(2131747026, null);
                alertDialog$Builder.g(of6.M0(2131747014, null), new vp1(this, (byte) 2));
                alertDialog$Builder.j(of6.M0(2131747545, null), null);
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
                    arc.l(this.e, null, this.r8, null, getParentActivity(), this, getAccountInstance());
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
                arc.m(user2, z2, z3, getParentActivity(), getMessagesController().Y1(this.f.id), getAccountInstance());
                return;
            }
            arc.h(getParentActivity(), null, i);
        }
    }

    @Override
    public final void onResume() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.onResume():void");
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
            a35 a35Var = this.J;
            if (a35Var != null) {
                Iterator it = a35Var.w.iterator();
                while (it.hasNext()) {
                    em0 em0Var = ((gm0) it.next()).h0;
                    if (em0Var != null) {
                        em0Var.h = true;
                    }
                }
            }
            a35 a35Var2 = this.K;
            if (a35Var2 != null) {
                Iterator it2 = a35Var2.w.iterator();
                while (it2.hasNext()) {
                    em0 em0Var2 = ((gm0) it2.next()).h0;
                    if (em0Var2 != null) {
                        em0Var2.h = true;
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
            rs1 rs1Var = this.d1;
            if (rs1Var != null) {
                rs1Var.setAccentColor(getThemedColor(wtb.Fi));
            }
            cy0 cy0Var = this.I0;
            if (cy0Var != null && cy0Var.getBackground() != null && ((themedColor4 = getThemedColor(wtb.Fi)) != this.L0 || this.Sb != wtb.I.o())) {
                this.L0 = themedColor4;
                this.Sb = wtb.I.o();
                Drawable background = this.I0.getBackground();
                wtb.F1(background, themedColor4, false);
                wtb.F1(background, ntb.b(themedColor4), true);
            }
            xb();
        } catch (Exception e) {
            ue4.g(e, true);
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
            ma6 ma6Var = this.i2;
            if (ma6Var != null && this.S0) {
                ma6Var.setEmojiColor(getThemedColor(wtb.Xe));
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
            cm8 cm8Var = this.Cd;
            if (cm8Var != null && (i = this.T0) >= 0) {
                cm8Var.setColor(getThemedColor(i));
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
            ue4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        ow1 ow1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = ds7.r;
        int i2 = ds7.J2;
        int i3 = ds7.G0;
        int i4 = ds7.s;
        if (z) {
            if (!this.g6) {
                this.g6 = true;
                cd();
            }
            iArr = this.ea == 0 ? new int[]{i, i4, i3, i2, ds7.C} : new int[]{i, i4, i3, i2};
            this.f6 = false;
            if (!z2) {
                this.h6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = lhc.D(this.f) ? new int[]{i, i4, i3, i2, ds7.V} : null;
            ns1 ns1Var = this.a0;
            if (ns1Var != null && (ow1Var = ns1Var.H2) != null) {
                ol.r(ow1Var);
                ns1Var.H2 = null;
            }
        }
        p5();
        this.ea = getNotificationCenter().p(iArr, this.ea, true);
    }

    public final void p5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.p5():void");
    }

    public final void p6(int r35, java.lang.Object... r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.p6(int, java.lang.Object[]):void");
    }

    public final s87 p7() {
        View view = this.x9;
        if (view instanceof ld2) {
            return ((ld2) view).getMessageObject();
        }
        if (view instanceof em1) {
            return ((em1) view).getMessageObject();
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
                    yg7 messagesController = getMessagesController();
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
                    messagesController.f3(j2, j3, false, 50, i6, 0, z2, i7, i8, 0, i9, j4, i10, i11, this.x4);
                } else {
                    c = 0;
                    j = 0;
                    yg7 messagesController2 = getMessagesController();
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
                    messagesController2.f3(j5, j6, false, 50, 0, 0, z3, i12, i13, 0, i14, j7, i15, i16, this.x4);
                }
            } else {
                c = 0;
                j = 0;
                if (this.d7 != 0 && !zArr[1]) {
                    this.Y6 = true;
                    arrayList.add(Integer.valueOf(this.n6));
                    yg7 messagesController3 = getMessagesController();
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
                    messagesController3.f3(j8, 0L, false, 50, i17, 0, z4, i18, i19, 0, i20, j9, i21, i22, this.x4);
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
                yg7 messagesController4 = getMessagesController();
                long j10 = this.d7;
                int i24 = iArr4[1];
                int i25 = iArr3[1];
                int i26 = this.classGuid;
                int i27 = this.g4;
                long j11 = this.s4;
                int i28 = this.C4;
                int i29 = this.n6;
                this.n6 = i29 + 1;
                messagesController4.f3(j10, 0L, false, 50, i24, 0, true, i25, i26, 1, i27, j11, i28, i29, this.x4);
                this.b8 = true;
            } else if (!zArr3[c]) {
                arrayList.add(Integer.valueOf(this.n6));
                yg7 messagesController5 = getMessagesController();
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
                messagesController5.f3(j12, j13, false, 50, i30, 0, true, i31, i32, 1, i33, j14, i34, i35, this.x4);
                this.b8 = true;
            }
        }
    }

    public final void p9(long j, boolean z) {
        if (!this.V4.isEmpty()) {
            SharedPreferences.Editor edit = yg7.s1(this.currentAccount).X3.edit();
            edit.putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
            this.V4.clear();
            this.X4.clear();
            this.Z4 = 0;
            this.d5 = 0;
            this.e5 = 0;
            gd(0, true);
        }
        if (ne2.p0(this.e) && ne2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                oj7 messagesStorage = getMessagesStorage();
                messagesStorage.a.c(new fi7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().g0(j, 0, getMessagesController().j1(-this.e.id));
                getMessagesController().h4.s(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.l6, z);
            oj7 messagesStorage2 = getMessagesStorage();
            long j2 = this.l6;
            messagesStorage2.getClass();
            messagesStorage2.J(new qi7(messagesStorage2, j2, (byte) 0));
            p4c p4cVar = getMessagesController().h4;
            p4cVar.getClass();
            ol.d3(new tq2((Object) p4cVar, -this.l6, true, (byte) 4));
        }
        this.e6.put(j, 0);
        i7c i7cVar = this.g2;
        if (i7cVar != null) {
            i7cVar.setAllTopicsHidden(false);
        }
        if (j == this.s4) {
            K5(false, null);
            this.D0.J(false);
        }
    }

    public final void pa(long j, final s87 s87Var, int i, final long j2, final int i2, final int i3, final s87 s87Var2) {
        int i4 = i;
        final TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = yg7.l1(M0);
        tL_messages_getDiscussionMessage.msg_id = i4;
        if (d21.a) {
            ue4.b("getDiscussionMessage chat = " + M0.id + " msg_id = " + i4);
        }
        this.hd = 0;
        this.id = false;
        this.kd = null;
        this.ld = null;
        wr1 wr1Var = this.A0;
        if (wr1Var != null) {
            wr1Var.m1();
        }
        if (this.gd != -1) {
            getConnectionsManager().cancelRequest(this.gd, false);
        }
        if (this.fd != -1) {
            getConnectionsManager().cancelRequest(this.fd, false);
        }
        if (s87Var2 != null) {
            i4 = s87Var2.e1();
        }
        this.hd = i4;
        this.id = false;
        this.jd = System.currentTimeMillis();
        wr1 wr1Var2 = this.A0;
        if (wr1Var2 != null) {
            wr1Var2.m1();
        }
        final int i5 = this.dd + 1;
        this.dd = i5;
        this.fd = getConnectionsManager().sendRequest(tL_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                bw1 bw1Var = bw1.this;
                ol.d3(new kk1(bw1Var, new Runnable(i5, i2, j2, tLObject, i3, s87Var2, tL_messages_getDiscussionMessage, M0, s87Var) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final s87 f;
                    public final TLRPC.TL_messages_getDiscussionMessage h;
                    public final TLRPC.Chat n;
                    public final s87 r;

                    {
                        this.d = tLObject;
                        this.e = r7;
                        this.f = r8;
                        this.h = r9;
                        this.n = r10;
                        this.r = r11;
                    }

                    @Override
                    public final void run() {
                        int i6;
                        final bw1 bw1Var2 = bw1.this;
                        if (this.b != bw1Var2.dd) {
                            return;
                        }
                        bw1Var2.fd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            bw1Var2.kd = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            bw1Var2.getMessagesController().i4(bw1Var2.kd.users, false);
                            bw1Var2.getMessagesController().b4(bw1Var2.kd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = bw1Var2.kd;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i7 = 0; i7 < bw1Var2.kd.messages.size(); i7++) {
                                TLRPC.Message message = bw1Var2.kd.messages.get(i7);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i8 = this.c;
                        final int i9 = this.e;
                        final s87 s87Var3 = this.f;
                        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage2 = this.h;
                        final TLRPC.Chat chat = this.n;
                        final s87 s87Var4 = this.r;
                        if (size > 0) {
                            TLRPC.Message message2 = (TLRPC.Message) arrayList.get(0);
                            TLRPC.TL_messages_getReplies tL_messages_getReplies = new TLRPC.TL_messages_getReplies();
                            tL_messages_getReplies.peer = bw1Var2.getMessagesController().m1(message2.peer_id);
                            tL_messages_getReplies.msg_id = message2.id;
                            tL_messages_getReplies.offset_date = 0;
                            tL_messages_getReplies.limit = 30;
                            if (i9 > 0) {
                                tL_messages_getReplies.offset_id = i9;
                                tL_messages_getReplies.add_offset = -15;
                            } else {
                                if (i8 == 0) {
                                    i6 = 1;
                                } else {
                                    i6 = i8;
                                }
                                tL_messages_getReplies.offset_id = i6;
                                tL_messages_getReplies.add_offset = -20;
                            }
                            final int i10 = bw1Var2.ed + 1;
                            bw1Var2.ed = i10;
                            bw1Var2.gd = bw1Var2.getConnectionsManager().sendRequest(tL_messages_getReplies, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    ol.d3(new tp1(bw1.this, i10, tLObject3, tL_error2, i8, s87Var3, tL_messages_getDiscussionMessage2, chat, i9, s87Var4, (byte) 0));
                                }
                            });
                            return;
                        }
                        bw1Var2.Pa(bw1Var2.kd, bw1Var2.ld, i8, s87Var3, tL_messages_getDiscussionMessage2, chat, i9, s87Var4);
                    }
                }, (byte) 13));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.fd, this.classGuid);
    }

    public final boolean pb() {
        ns1 ns1Var = this.a0;
        if (ns1Var != null && ns1Var.X0() && !this.a0.d1 && !MediaController.y().I()) {
            this.o5 = true;
            ns1 ns1Var2 = this.a0;
            this.p5 = ns1Var2.P;
            this.q5 = ns1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void pc(boolean z) {
        lz lzVar = this.vc;
        if (z) {
            if (lzVar == null) {
                lz lzVar2 = new lz(this, (byte) 2);
                this.vc = lzVar2;
                ol.e3(lzVar2, 100L);
                return;
            }
            return;
        }
        if (lzVar != null) {
            ol.r(lzVar);
        }
        this.vc = null;
        this.uc = false;
        fd(true);
    }

    public final void pd() {
        d6();
        String str = this.J3;
        if (str != null) {
            this.s2.e.setText(of6.a0(null, null, 2131749100, str));
            this.a4.setEmptyView(this.s2);
            return;
        }
        this.a4.setEmptyView(null);
        this.s2.setVisibility(8);
    }

    @Override
    public final t92 q() {
        return this.p1;
    }

    public final boolean q5(View view) {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer != null) {
            vc(view, slowModeTimer, true);
            return true;
        }
        return false;
    }

    public final void q6(int r29, java.lang.Object... r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.q6(int, java.lang.Object[]):void");
    }

    public final int q7(int i) {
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

    public final void q8(vj vjVar, Runnable runnable) {
        if (!this.isFinished) {
            if (vj.n(b3b.u(this.currentAccount, vjVar.a).m()).b < vjVar.b) {
                wj wjVar = vjVar.a;
                if (wjVar == wj.a) {
                    new u4b(getParentActivity(), getResourceProvider(), vjVar.a(), 13, jr4.i(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (wjVar == wj.b) {
                    new nnb(getParentActivity(), getResourceProvider(), vjVar, null).show();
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
        w5d b = w5d.b(i, j, user.id, tL_inlineBotWebView.text, tL_inlineBotWebView.url, 1, 0, j7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
            return;
        }
        String E1 = yg7.s1(this.currentAccount).E1(user.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            yg7.s1(this.currentAccount);
            yg7.e5(E1, this);
            return;
        }
        ux0 ux0Var = new ux0(getParentActivity(), getResourceProvider());
        ux0Var.B(false);
        ux0Var.C0 = true;
        ux0Var.m0 = getParentActivity();
        ux0Var.x(this, b);
        ux0Var.show();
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
                    s87 s87Var = (s87) sparseArrayArr[i2].valueAt(i3);
                    if (s87Var.C4()) {
                        i = 3;
                    } else if (s87Var.S3()) {
                        if (s87Var.Y3()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (s87Var.z3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            mf2 mf2Var = this.xa;
            if (mf2Var != null && mf2Var.d()) {
                this.xa.setHiddenByScroll(true);
            }
            Bundle j = ig4.j(3, "onlySelect", "dialogsType", true);
            j.putInt("messagesCount", this.u6);
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            j.putBoolean("canSelectTopics", true);
            rl3 rl3Var = new rl3(j);
            rl3Var.E2 = this;
            presentFragment(rl3Var);
            return;
        }
        if (Z7()) {
            if (a() > 0) {
                M0 = of6.M0(2131750486, null);
            } else if (ne2.T(this.e) && !this.e.megagroup) {
                M0 = of6.M0(2131750488, null);
            } else {
                M0 = of6.M0(2131750487, null);
            }
        } else {
            M0 = of6.M0(2131750489, null);
        }
        if (z) {
            ek5 ek5Var = this.z2;
            if (ek5Var == null) {
                int indexOfChild = this.m1.indexOfChild(this.U);
                if (indexOfChild != -1) {
                    ek5Var = x4(310.0f, 1, indexOfChild + 1, false);
                    this.z2 = ek5Var;
                } else {
                    return;
                }
            }
            ek5Var.u(M0);
            this.z2.y(this.actionBar.getActionMode().j(11), true);
            return;
        }
        ek5 ek5Var2 = this.A2;
        if (ek5Var2 == null) {
            int indexOfChild2 = this.m1.indexOfChild(this.U);
            if (indexOfChild2 == -1) {
                return;
            }
            ek5Var2 = x4(310.0f, 3, indexOfChild2 + 1, false);
            this.A2 = ek5Var2;
        }
        ek5Var2.u(M0);
        this.A2.y(this.e1.getForwardButton(), true);
    }

    public final int qb(defpackage.s87 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.qb(s87):int");
    }

    public final void qc(ld2 ld2Var, int i, int i2, int i3) {
        if (!this.C2.W || this.bc != ld2Var || this.cc != i3) {
            s87 messageObject = ld2Var.getMessageObject();
            if (messageObject != null && (s87.m1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) s87.m1(messageObject);
                if (s87.V4(tL_messageMediaPoll) && !s87.T4(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.C2.u(of6.M0(2131746873, null));
                        this.bc = ld2Var;
                        this.cc = i3;
                        this.C2.x(v7(ld2Var, i2), w7(ld2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.C2.u(of6.M0(2131746872, null));
                this.bc = ld2Var;
                this.cc = i3;
                this.C2.x(v7(ld2Var, i2), w7(ld2Var, i3), true);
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
    public final boolean r(final rl3 rl3Var, final ArrayList arrayList, final CharSequence charSequence, boolean z, final boolean z2, final int i, final int i2, q5c q5cVar) {
        int i3;
        ns1 ns1Var;
        boolean z3;
        ns1 ns1Var2;
        s87 s87Var;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z4;
        w87 w87Var = this.x5;
        SparseArray[] sparseArrayArr = this.o6;
        int i8 = 0;
        int i9 = 1;
        if (((w87Var == null && (!rl3Var.P0 || this.F5 == null)) || (rl3Var.P0 && this.F5 == null)) && this.z5 == null && sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
            return false;
        }
        final ArrayList arrayList2 = new ArrayList();
        s87 s87Var2 = this.z5;
        if (s87Var2 != null) {
            n87 n87Var = this.A5;
            if (n87Var != null) {
                arrayList2.addAll(n87Var.d);
            } else {
                arrayList2.add(s87Var2);
            }
        } else {
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList3 = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr[i10].size(); i11++) {
                    arrayList3.add(Integer.valueOf(sparseArrayArr[i10].keyAt(i11)));
                }
                Collections.sort(arrayList3);
                for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                    s87 s87Var3 = (s87) sparseArrayArr[i10].get(((Integer) arrayList3.get(i12)).intValue());
                    if (s87Var3 != null) {
                        arrayList2.add(s87Var3);
                    }
                }
            }
        }
        int i13 = 0;
        while (true) {
            int i14 = 8;
            if (i13 < arrayList.size()) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((nj7) arrayList.get(i13)).a));
                if (M0 != null) {
                    int i15 = i8;
                    while (i15 < arrayList2.size()) {
                        s87 s87Var4 = (s87) arrayList2.get(i15);
                        uq3 uq3Var = cda.J;
                        boolean t = ne2.t(M0);
                        boolean p = ne2.p(M0);
                        boolean u = ne2.u(M0);
                        boolean l = ne2.l(M0);
                        ne2.m(M0);
                        boolean r = ne2.r(M0);
                        boolean s = ne2.s(M0);
                        boolean v = ne2.v(M0);
                        boolean o = ne2.o(M0);
                        if (!s87Var4.s4() && !s87Var4.J2() && !s87.t3(s87Var4.k) && !(s87.n1(s87Var4.k) instanceof TLRPC.TL_messageMediaGame)) {
                            i4 = i8;
                        } else {
                            i4 = i9;
                        }
                        if (!t && i4 != 0) {
                            if (ne2.P(i14, M0)) {
                                i6 = 4;
                                z4 = i8;
                            } else {
                                i7 = i8;
                                i6 = i9;
                                z4 = i7;
                            }
                        } else {
                            if (!p) {
                                TLRPC.Message message = s87Var4.k;
                                int i16 = i8;
                                i5 = i16;
                                if (message.media instanceof TLRPC.TL_messageMediaPhoto) {
                                    i5 = i16;
                                    i5 = i16;
                                    if (!s87.K4(message) && i4 == 0) {
                                        if (ne2.P(16, M0)) {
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
                            if (!o && s87Var4.I3()) {
                                if (ne2.P(18, M0)) {
                                    i6 = 19;
                                    z4 = i5;
                                } else {
                                    i6 = 20;
                                    z4 = i5;
                                }
                            } else if (!u && s87.K4(s87Var4.k) && i4 == 0) {
                                if (ne2.P(17, M0)) {
                                    i6 = 9;
                                    z4 = i5;
                                } else {
                                    i6 = 11;
                                    z4 = i5;
                                }
                            } else {
                                i9 = 21;
                                if (!r) {
                                    TLRPC.MessageMedia messageMedia = s87Var4.k.media;
                                    if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                        if (ne2.P(10, M0)) {
                                            i6 = 6;
                                            z4 = i5;
                                        } else {
                                            i6 = 3;
                                            z4 = i5;
                                        }
                                    } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                        i7 = i5;
                                        if (!ne2.P(10, M0)) {
                                            i6 = 22;
                                            z4 = i5;
                                        }
                                        i6 = i9;
                                        z4 = i7;
                                    }
                                }
                                if (!v && s87.Q4(s87Var4.k)) {
                                    if (ne2.P(20, M0)) {
                                        i6 = 13;
                                        z4 = i5;
                                    } else {
                                        i6 = 14;
                                        z4 = i5;
                                    }
                                } else if (!s && s87.i4(s87Var4.k)) {
                                    if (ne2.P(21, M0)) {
                                        i6 = 15;
                                        z4 = i5;
                                    } else {
                                        i6 = 16;
                                        z4 = i5;
                                    }
                                } else if (!l && (s87Var4.k.media instanceof TLRPC.TL_messageMediaDocument) && i4 == 0) {
                                    if (ne2.P(19, M0)) {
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
                            qj.q0(i6, null, rl3Var);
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
                if (!rl3Var.P0 && (arrayList.size() > 1 || ((nj7) arrayList.get(i17)).a == getUserConfig().e() || charSequence != null || i != 0 || !z2)) {
                    int i18 = this.currentAccount;
                    int size = arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0);
                    pic picVar = new pic() {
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
                            rl3 rl3Var2 = rl3Var;
                            if (rl3Var2.k2) {
                                rl3Var2.E2 = null;
                            }
                            bw1 bw1Var = bw1.this;
                            if (bw1Var.z5 != null) {
                                bw1Var.z5 = null;
                                bw1Var.A5 = null;
                            } else {
                                for (int i21 = 1; i21 >= 0; i21--) {
                                    bw1Var.p6[i21].clear();
                                    bw1Var.q6[i21].clear();
                                    bw1Var.o6[i21].clear();
                                }
                                bw1Var.B7();
                                bw1Var.gd(0, true);
                                bw1Var.Gd(false);
                            }
                            bw1Var.x5 = null;
                            bw1Var.D7(false);
                            int i22 = 0;
                            while (true) {
                                arrayList4 = arrayList;
                                int size2 = arrayList4.size();
                                arrayList5 = arrayList2;
                                if (i22 >= size2) {
                                    break;
                                }
                                long j = ((nj7) arrayList4.get(i22)).a;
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
                                    ada b = ada.b(charSequence2.toString(), j, null, null, null, true, null, null, null, z5, i23, i24, null, false);
                                    j = j;
                                    i20 = i23;
                                    i19 = i24;
                                    b.K = bw1Var.X6();
                                    if (l2 == null) {
                                        longValue2 = 0;
                                    } else {
                                        longValue2 = l2.longValue();
                                    }
                                    b.Q = longValue2;
                                    b.R = bw1Var.j7();
                                    b.T = bw1Var.y5;
                                    bw1Var.getSendMessagesHelper().q0(b);
                                } else {
                                    i19 = i24;
                                    i20 = i23;
                                    z5 = z6;
                                }
                                cda sendMessagesHelper = bw1Var.getSendMessagesHelper();
                                if (l2 == null) {
                                    longValue = 0;
                                } else {
                                    longValue = l2.longValue();
                                }
                                sendMessagesHelper.p0(arrayList5, j, false, false, z5, i20, i19, null, -1, longValue, bw1Var.j7(), bw1Var.y5);
                                i22++;
                            }
                            rl3Var2.finishFragment();
                            bw1Var.i6();
                            if (bw1Var.N3 != null) {
                                if (arrayList4.size() == 1) {
                                    if (!b41.b0(bw1Var).h0(arrayList5.size(), ((nj7) arrayList4.get(0)).a)) {
                                        bw1Var.N3.m(((nj7) arrayList4.get(0)).a, Integer.valueOf(arrayList5.size()), 53);
                                        return;
                                    }
                                    return;
                                }
                                bw1Var.N3.k(0L, 53, Integer.valueOf(arrayList5.size()), Integer.valueOf(arrayList4.size()), null, null);
                            }
                        }
                    };
                    Pattern pattern = qj.a;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList.size();
                    int i19 = 0;
                    while (i19 < size2) {
                        Object obj = arrayList.get(i19);
                        i19++;
                        hashSet.add(Long.valueOf(((nj7) obj).a));
                    }
                    return !qj.Z(i18, new ArrayList(hashSet), size, picVar);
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
                    B7();
                    i3 = 0;
                    gd(0, true);
                    Gd(false);
                }
                nj7 nj7Var = (nj7) arrayList.get(i3);
                long j = nj7Var.a;
                if (j == this.l6 && c() == nj7Var.b && this.g4 != 2) {
                    ArrayList arrayList4 = new ArrayList(getParentLayout().getFragmentStack());
                    if (!arrayList4.isEmpty() && z00.g(1, arrayList4) == rl3Var) {
                        rl3Var.finishFragment();
                    } else {
                        int indexOf = arrayList4.indexOf(rl3Var);
                        if (indexOf > 0) {
                            while (indexOf < arrayList4.size()) {
                                if (indexOf == arrayList4.size() - 1) {
                                    ((e) arrayList4.get(indexOf)).finishFragment();
                                } else {
                                    rl3Var.removeSelfFromStack();
                                }
                                indexOf++;
                            }
                        }
                    }
                    da(false);
                    if (rl3Var.P0 && (s87Var = this.F5) != null) {
                        ec(s87Var, this.D5);
                    } else {
                        cc(arrayList2);
                    }
                    if (ol.P1()) {
                        B7();
                        z3 = false;
                        gd(0, true);
                    } else {
                        z3 = false;
                    }
                    Gd(z3);
                    if (this.Tb && (ns1Var2 = this.a0) != null) {
                        ns1Var2.p1();
                        ns1 ns1Var3 = this.a0;
                        ns1Var3.U0 = z3;
                        oz1 oz1Var = ns1Var3.V0;
                        if (oz1Var != null) {
                            oz1Var.s(z3);
                        }
                        this.Tb = z3;
                        return true;
                    }
                    return true;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", this.i6);
                if (uh3.B(j)) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    if (uh3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    if (!getMessagesController().C(bundle, rl3Var, null, null)) {
                        return true;
                    }
                }
                if (getMessagesController().A2(nj7Var.a)) {
                    bundle.putInt("chatMode", 8);
                    if (!getMessagesController().B2(nj7Var.a)) {
                        bundle.putBoolean("isSubscriberSuggestions", true);
                    }
                }
                bundle.putBoolean("historyPreloaded", false);
                B4();
                bw1 bw1Var = new bw1(bundle);
                if (nj7Var.b != 0 || q5cVar != null) {
                    jr4.a(bw1Var, nj7Var);
                    rl3Var.removeSelfFromStack();
                }
                if (presentFragment(bw1Var, true)) {
                    if (rl3Var.P0 && this.F5 != null) {
                        ns1 ns1Var4 = this.a0;
                        if (ns1Var4 != null && (ns1Var = bw1Var.a0) != null) {
                            ns1Var.setFieldText(ns1Var4.getFieldText());
                        }
                        n87 n87Var2 = this.B5;
                        if (n87Var2 != null) {
                            bw1Var.B5 = n87Var2;
                        } else {
                            s87 s87Var5 = this.F5;
                            if (s87Var5 != null) {
                                bw1Var.B5 = T6(s87Var5.c1());
                            }
                        }
                        s87 s87Var6 = this.C5;
                        if (s87Var6 != null) {
                            bw1Var.C5 = s87Var6;
                        } else {
                            s87 s87Var7 = this.m4;
                            if (s87Var7 != null) {
                                bw1Var.C5 = s87Var7;
                            }
                        }
                        bw1Var.gc = new in1(this, (byte) 22);
                        bw1Var.ec(this.F5, this.D5);
                    } else {
                        bw1Var.cc(arrayList2);
                    }
                    if (bw1Var.l6 == a() && !ol.P1()) {
                        removeSelfFromStack();
                        return true;
                    }
                    return true;
                }
                rl3Var.finishFragment();
                return true;
            }
        }
    }

    public final boolean r5() {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = of6.M0(2131745025, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = ol.T2(of6.a0("SlowModeHint", null, 2131745026, slowModeTimer));
        z00.u(null, 2131747545, alertDialog$Builder, null);
        return false;
    }

    public final void r6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.r6(int, java.lang.Object[]):void");
    }

    public final int r7(int i) {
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

    public final void r8(TLRPC.Document document) {
        this.L4.put(document, 0);
        cda.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, X6(), 0L, j7(), this.y5);
    }

    public final void r9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, final int i, s87 s87Var, int i2, int i3, s87 s87Var2) {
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
            final long B0 = s87.B0(((s87) arrayList.get(0)).k);
            bundle.putLong("chat_id", -B0);
            bundle.putInt("message_id", Math.max(1, tL_messages_discussionMessage.read_inbox_max_id));
            bundle.putInt("unread_count", tL_messages_discussionMessage.unread_count);
            if (messages_messages != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            bw1 bw1Var = new bw1(bundle);
            bw1Var.Ob(arrayList, chat, tL_messages_getDiscussionMessage.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
            if (i != 0) {
                bw1Var.e8 = i;
            }
            if (s87Var != null && (messageReplies = s87Var.k.replies) != null && (messageReplies2 = bw1Var.m4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (s87Var != null && (tL_messageReactions = s87Var.k.reactions) != null) {
                bw1Var.m4.k.reactions = tL_messageReactions;
            }
            dt6 dt6Var = new dt6(this, new boolean[]{false}, i2, bw1Var, (byte) 12);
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
                final int classGuid = bw1Var.getClassGuid();
                ds7.f(this.currentAccount).a(new cr1(this, classGuid, dt6Var, bw1Var), ds7.C);
                final int i7 = i4;
                Utilities.d.c(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        bw1 bw1Var2 = bw1.this;
                        yg7 messagesController = bw1Var2.getMessagesController();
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
                        messagesController.T3(messages_messages2, size2, B0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((s87) z00.g(1, arrayList)).e1(), 1, false, 0, true, bw1Var2.x4, null);
                    }
                });
                return;
            }
            dt6Var.run();
            return;
        }
        this.hd = 0;
        this.id = false;
        this.A0.m1();
        if (s87Var2 != null) {
            va(s87Var2);
        } else if (getParentActivity() != null) {
            b41.b0(this).t(of6.M0(2131752292, null), this.Da).j();
        }
    }

    public final void ra(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        s87 s87Var;
        w87 w87Var = this.x5;
        if (w87Var != null && this.eb == null) {
            TLRPC.Peer peer = null;
            if (w87Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.Y5;
                CharSequence fieldText = this.a0.getFieldText();
                s87 s87Var2 = this.F5;
                if (s87Var2 == this.m4) {
                    s87Var = null;
                } else {
                    s87Var = s87Var2;
                }
                w87Var.e(i2, webPage, fieldText, s87Var, this.D5, this.H5);
            }
            if (!this.x5.c()) {
                this.Tb = this.a0.o3;
                Context context = this.m1.getContext();
                im0 im0Var = this.S8;
                w87 w87Var2 = this.x5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                zv1 zv1Var = this.Da;
                qv1 qv1Var = this.D5;
                if (qv1Var != null && qv1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                lt1 lt1Var = new lt1(this, context, this, im0Var, w87Var2, user, chat, i3, zv1Var, i, z);
                this.eb = lt1Var;
                this.x5.x = lt1Var;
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
                    ns1 ns1Var = this.a0;
                    ns1Var.U0 = true;
                    oz1 oz1Var = ns1Var.V0;
                    if (oz1Var != null) {
                        oz1Var.s(true);
                    }
                    this.a0.h2();
                    this.S3 = true;
                }
                ol.h3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void rb() {
        sb(false, null);
    }

    public final void rc(boolean z) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= yg7.s1(this.currentAccount).l4.t2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!xgc.h(this.currentAccount).p() && !yg7.s1(this.currentAccount).L3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = yg7.s1(i3).l4.z3.i;
                } else {
                    d = yg7.s1(i3).l4.A3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new ydc(ol.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    b41 b0 = b41.b0(this);
                    if (z) {
                        i = 2131743443;
                    } else {
                        i = 2131751305;
                    }
                    String M0 = of6.M0(i, null);
                    if (z) {
                        i2 = 2131743442;
                    } else {
                        i2 = 2131751304;
                    }
                    t31 I = b0.I(2131624207, M0, ol.H2(ol.O2(of6.M0(i2, null), -1, 2, new jm1(this, z, (byte) 1), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void rd(String str) {
        if (this.g4 == 7 && !TextUtils.equals(this.J3, str)) {
            d6();
            nc(true);
            this.J3 = str;
            this.I3 = str;
            d5(false);
            J5(true);
            this.f7 = 0L;
            this.C7 = false;
            wi5.a(this.currentAccount).b(this.d4).a();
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
            rr1 rr1Var = this.p1;
            if (rr1Var != null) {
                rr1Var.b();
            }
        }
    }

    public final void s5(Runnable runnable, vj vjVar, boolean z) {
        if (vjVar != null && z) {
            rv0 rv0Var = new rv0(this, vjVar, runnable, (byte) 29);
            b3b u = b3b.u(this.currentAccount, vjVar.a);
            if (!u.e) {
                u.n(rv0Var, true, true);
                return;
            } else {
                rv0Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void s6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.s6(int, java.lang.Object[]):void");
    }

    public final float s7(float f) {
        bw1 bw1Var = this.Ca;
        if (bw1Var != null) {
            this = bw1Var;
        }
        x02 x02Var = this.b1;
        if (x02Var == null) {
            return 0.0f;
        }
        return x02Var.c(f);
    }

    public final void s8(TLRPC.Document document) {
        this.L4.put(document, 0);
        cda.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, X6(), 0L, j7(), this.y5);
    }

    public final void s9(long j, long j2) {
        tq0.b(this.currentAccount).h(j, j2, false);
        this.Gc = null;
    }

    public final void sa(String str, boolean z) {
        boolean z2;
        ks1 ks1Var;
        r7 r7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                d6();
                ek5 ek5Var = this.K1;
                if (ek5Var != null && ek5Var.W) {
                    ek5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                ek5 ek5Var2 = this.L1;
                if (ek5Var2 != null && ek5Var2.W) {
                    ek5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    ol.e3(new im1(this, str, (byte) 3), 200L);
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
                    os2 os2Var = this.f0;
                    if (os2Var != null) {
                        os2Var.b(false);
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
                    Pc(false);
                }
                zs1 zs1Var = this.D1;
                if (zs1Var != null && zs1Var.F > 0.5f) {
                    zs1Var.g(false);
                }
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!ne2.V(this.e) || !ne2.t0(this.e) || this.J3 == null)) {
                    this.G1 = (byte) 0;
                } else {
                    this.G1 = (byte) 2;
                }
                this.k5 = false;
                int i2 = this.d4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    wi5.a(i3).b(3).a();
                } else {
                    wi5 a = wi5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                is1 is1Var = this.F1;
                if (is1Var != null) {
                    is1Var.h.clear();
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
                    this.k0.setSearchFieldHint(of6.M0(2131745478, null));
                }
                getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, false, this.F3);
                gd(0, true);
                this.s2.e(true, true);
                nc(true);
                ks1 ks1Var2 = this.E1;
                if (ks1Var2 != null) {
                    ks1Var2.b(!contains);
                    pd();
                }
                if ((contains || z) && this.J3 != null && (ks1Var = this.E1) != null) {
                    int currentPosition = ks1Var.a.getCurrentPosition();
                    byte b = this.G1;
                    if (currentPosition != b) {
                        this.E1.a.e(b, b);
                    }
                }
                wi5.a(this.currentAccount).c(this.J3);
                this.I1.f.O(true);
                View currentView = this.F1.getCurrentView();
                if (currentView instanceof jw1) {
                    ((jw1) currentView).a.rd(this.J3);
                }
            }
        }
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        in1 in1Var = this.Pa;
        if (in1Var != null) {
            ol.r(in1Var);
        }
        ns1 ns1Var = this.a0;
        if (ns1Var != null && this.m1 != null && ns1Var.getAdjustPanLayoutHelper() != null && !this.a0.getAdjustPanLayoutHelper().f) {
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

    public final void sb(boolean z, in1 in1Var) {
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
            mv1 mv1Var = this.lb;
            mv1Var.a = null;
            int i2 = 0;
            while (true) {
                arrayList = this.M6;
                if (i2 >= arrayList.size() || !((s87) arrayList.get(i2)).q4()) {
                    break;
                }
                i2++;
                z = false;
            }
            if (z && arrayList != null && !arrayList.isEmpty() && arrayList.get(i2) != null) {
                long c1 = ((s87) arrayList.get(i2)).c1();
                while (c1 != 0 && (i = i2 + 1) < arrayList.size() && c1 == ((s87) arrayList.get(i)).c1()) {
                    i2 = i;
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                i2 = Math.min(i2, arrayList.size() - 1);
            }
            ts1 ts1Var = this.q9;
            mv1Var.b = i2;
            mv1Var.d = 0;
            boolean z2 = !z;
            mv1Var.c = z2;
            ts1Var.o(i2, 0, z2, true);
            this.F9 = false;
            dd();
            return;
        }
        pd pdVar = this.ic;
        if (pdVar != null) {
            pdVar.dismiss();
        }
        fd(false);
        if (in1Var != null) {
            in1Var.run();
        } else {
            hb();
            pd pdVar2 = new pd(3, this.Da, getParentActivity());
            this.ic = pdVar2;
            pdVar2.setOnCancelListener(this.La);
            this.ic.q(1000L);
        }
        this.s9 = this.n6;
        this.u9 = false;
        this.t9 = 0;
        this.v9 = false;
        ArrayList arrayList2 = this.z6;
        arrayList2.clear();
        arrayList2.add(Integer.valueOf(this.n6));
        ol.e3(new in1(this, (byte) 28), 0L);
    }

    public final void sc(boolean z) {
        if (this.R != null) {
            if (!ol.P1() && !this.v4 && this.f == null) {
                Boolean bool = this.Xb;
                if (bool == null) {
                    bool = Boolean.valueOf(fc6.e(360928));
                    this.Xb = bool;
                }
                if (bool.booleanValue()) {
                    this.Wb = z;
                    return;
                }
            }
            int i = 0;
            if (this.g6 && lka.c()) {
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
                this.R.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new ar1(this, (byte) 3)).start();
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

    public final void sd() {
        ns1 ns1Var;
        if (this.T != null) {
            this.H0.setBackground(null);
            this.H0.setOnClickListener(null);
            boolean z = true;
            if (this.g4 == 3 && e7() == 2666000) {
                this.H0.setText(of6.M0(2131753867, null));
                this.T.setVisibility(0);
                this.X1.setVisibility(8);
                this.X1.setTag(null);
                ad();
                vkb vkbVar = this.s1;
                if (vkbVar != null) {
                    vkbVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !ne2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!ne2.p(chat2) && !ne2.u(chat2) && !ne2.s(chat2) && !ne2.v(chat2) && !ne2.l(chat2) && !ne2.o(chat2) && !ne2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!ne2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (ne2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231132).mutate();
                                    int i = wtb.Fi;
                                    mutate.setTint(getThemedColor(i));
                                    this.Q0 = mutate;
                                    this.N0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, ol.M(14.0f), ol.M(14.0f));
                                    po2 po2Var = new po2(null, mutate, ol.M(-6.0f), ol.M(-6.0f));
                                    int M = ol.M(14.0f);
                                    int M2 = ol.M(14.0f);
                                    po2Var.e = M;
                                    po2Var.f = M2;
                                    int M3 = ol.M(14.0f);
                                    int M4 = ol.M(14.0f);
                                    po2Var.h = M3;
                                    po2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(of6.M0(2131753566, null)));
                                    spannableStringBuilder.setSpan(new zq4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ydc(ol.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(po2Var, 1), 0, 1, 33);
                                    TextView textView = this.H0;
                                    int i2 = wtb.i6;
                                    uub.R(textView, wtb.g0(0, wtb.w0(null, i2, false)), null, uub.M(i2), null);
                                    this.H0.setText(spannableStringBuilder);
                                    this.H0.setOnClickListener(new mm1(this, (byte) 1));
                                } else {
                                    this.H0.setText(of6.M0(2131749297, null));
                                }
                            } else {
                                boolean C1 = ol.C1(chat4.banned_rights);
                                TextView textView2 = this.H0;
                                if (C1) {
                                    textView2.setText(of6.M0(2131745312, null));
                                } else {
                                    textView2.setText(of6.a0("SendMessageRestricted", null, 2131745313, of6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.T.setVisibility(0);
                            this.X1.setVisibility(8);
                            this.X1.setTag(null);
                            ad();
                            vkb vkbVar2 = this.s1;
                            if (vkbVar2 != null) {
                                vkbVar2.f();
                            }
                        }
                    }
                }
                U5(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.n1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.H0.setText(of6.M0(2131751086, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        cn9.r("AwaitingEncryption", null, 2131753742, new Object[]{z00.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.H0);
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.H0.setText(of6.M0(2131751085, null));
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
                    if (this.s1 != null && (ns1Var = this.a0) != null && ns1Var.L0()) {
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
                    ol.u1(getParentActivity().getCurrentFocus());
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
        wr1 wr1Var;
        s87 s87Var;
        TLRPC.Message message;
        long j;
        de0 de0Var;
        float f;
        float f2;
        ns1 ns1Var;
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
        rr1 rr1Var = this.p1;
        float f4 = 0.0f;
        if (rr1Var != null) {
            rr1Var.setOccupyStatusBar(!z);
            rr1 rr1Var2 = this.p1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            rr1Var2.setLayoutParams(sye.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        ns1 ns1Var2 = this.a0;
        if (ns1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            ns1Var2.setVisibility(i);
        }
        vkb vkbVar = this.s1;
        if (vkbVar != null) {
            if (this.r5 && !z && ((ns1Var = this.a0) == null || !ns1Var.o4)) {
                i2 = 0;
            }
            vkbVar.setVisibility(i2);
        }
        fs1 fs1Var = this.X1;
        if (fs1Var != null) {
            ViewPropertyAnimator animate = fs1Var.animate();
            if (!this.a0.o4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(j63.f).start();
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                de0Var = new de0(false);
            } else {
                de0Var = null;
            }
            aVar.setBackButtonDrawable(de0Var);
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
        wr1 wr1Var2 = this.A0;
        if (wr1Var2 != null) {
            int childCount = wr1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                wr1Var = this.A0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = wr1Var.getChildAt(i3);
                boolean z5 = childAt instanceof ld2;
                if (z5) {
                    s87Var = ((ld2) childAt).getMessageObject();
                } else if (childAt instanceof em1) {
                    s87Var = ((em1) childAt).getMessageObject();
                } else {
                    s87Var = null;
                }
                if (s87Var != null && (message = s87Var.k) != null && message.media_unread && message.mentioned) {
                    if (!s87.Q4(message) && !s87Var.g4()) {
                        int i4 = this.D6 - 1;
                        this.D6 = i4;
                        if (i4 <= 0) {
                            this.D6 = 0;
                            this.E6 = true;
                            mc(false);
                        } else {
                            this.y1.c(2, i4, true);
                        }
                        yg7 messagesController = getMessagesController();
                        int e1 = s87Var.e1();
                        if (ne2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.u3(j, e1, this.l6);
                        s87Var.k.media_unread = false;
                    }
                    if (z5) {
                        ld2 ld2Var = (ld2) childAt;
                        ld2Var.setHighlighted(false);
                        ld2Var.r3();
                    }
                }
                i3++;
            }
            wr1Var.setItemAnimator(null);
        }
        Pc(false);
        sd();
        hs1 hs1Var = this.m2;
        if (hs1Var != null) {
            if (!z && !this.ob) {
                z3 = true;
            } else {
                z3 = false;
            }
            hs1Var.setEnabled(z3);
        }
        hs1 hs1Var2 = this.o2;
        if (hs1Var2 != null) {
            if (!z && !this.ob) {
                z2 = true;
            } else {
                z2 = false;
            }
            hs1Var2.setEnabled(z2);
        }
        nt1 nt1Var = this.M2;
        if (nt1Var != null) {
            nt1Var.setEnabled(!isInPreviewMode());
        }
        pu1 pu1Var = this.m1;
        if (pu1Var != null) {
            if (this.inBubbleMode || this.ob || this.inPreviewMode) {
                z4 = false;
            }
            pu1Var.setOccupyStatusBar(z4);
        }
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    public final void t5() {
        if (this.O3 != null) {
            return;
        }
        mt1 mt1Var = new mt1(this, getParentActivity(), this, this.Da);
        this.O3 = mt1Var;
        this.m1.addView(mt1Var, 17, sye.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void t6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.t6(int, java.lang.Object[]):void");
    }

    public final float t7(e7c e7cVar) {
        float f;
        i7c i7cVar = this.g2;
        if (i7cVar != null) {
            float M = ol.M(7.0f);
            float h = i7cVar.h(e7cVar);
            if (e7cVar == e7c.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (ol.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void t8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            e5b.n1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.resourceProvider);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
        }
    }

    public final void t9(s87 s87Var, Long l, Runnable runnable) {
        b3b.v(this.currentAccount, false).k0(s87Var, l.longValue(), runnable, false);
    }

    public final boolean ta(String str, ld2 ld2Var, CharacterStyle characterStyle, int i, int i2) {
        bw1 bw1Var;
        sn1 sn1Var;
        boolean z;
        bw1 bw1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        TLRPC.TL_forumTopic f;
        if (this.e == null || str == null || this.g4 != 0) {
            return false;
        }
        if (ld2Var != null && (characterStyle != null || i2 != 1)) {
            bw1Var = this;
            sn1Var = new sn1(bw1Var, i, i2, characterStyle, ld2Var);
        } else {
            bw1Var = this;
            sn1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (ne2.K(bw1Var.e, false) != null) {
                try {
                    if (Hd == null) {
                        Hd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        Id = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = Hd.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (ne2.O(matcher.group(2), bw1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g = nm8.g(parse);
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
                                if (ne2.c0(bw1Var.e) && i3 != bw1Var.c()) {
                                    return false;
                                }
                                bw1Var.L7 = true;
                                if (bw1Var.g4 == 2) {
                                    bw1Var.p9.j(parseInt);
                                    bw1Var.finishFragment();
                                    return true;
                                }
                                int U = LaunchActivity.U(parse);
                                bw1Var.R7 = U;
                                if (U >= 0) {
                                    bw1Var.S7 = parseInt;
                                }
                                bw1Var.tb(parseInt, i, true, 0, false, 0, num, g, sn1Var);
                                return true;
                            }
                            bw1Var2 = bw1Var;
                        } catch (Exception e) {
                            e = e;
                            ue4.g(e, true);
                            return z;
                        }
                    } else {
                        bw1Var2 = bw1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = Id.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (ne2.O(matcher2.group(2), bw1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        bw1Var2.z8 = queryParameter2;
                                        bw1Var2.a5(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            ue4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (ne2.O(lowerCase, bw1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (bw1Var2.g4 == 2) {
                            bw1Var2.p9.j(intValue3);
                            bw1Var2.finishFragment();
                            return true;
                        }
                        bw1Var2.tb(intValue3, i, true, 0, false, 0, null, null, sn1Var);
                        return true;
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
            } else {
                bw1 bw1Var3 = bw1Var;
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
                    if (parseLong != bw1Var3.e.id || parseInt2 == 0) {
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
                    byte[] g2 = nm8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (ne2.c0(bw1Var3.e) && (f = bw1Var3.getMessagesController().h4.f(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = bw1Var3.r4;
                        if (tL_forumTopic == null || tL_forumTopic.id != f.id) {
                            return false;
                        }
                        return true;
                    }
                    bw1Var3.L7 = true;
                    if (bw1Var3.g4 == 2) {
                        bw1Var3.p9.j(parseInt2);
                        bw1Var3.finishFragment();
                        return true;
                    }
                    bw1Var3.tb(parseInt2, i, true, 0, false, 0, num2, g2, sn1Var);
                    return true;
                } catch (Exception e4) {
                    ue4.g(e4, true);
                    return false;
                }
            }
        } else {
            Uri parse4 = Uri.parse(str.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org"));
            int intValue9 = Utilities.z(parse4.getQueryParameter("post")).intValue();
            long longValue = Utilities.A(parse4.getQueryParameter("channel")).longValue();
            int intValue10 = Utilities.z(parse4.getQueryParameter("thread")).intValue();
            long j = bw1Var.e.id;
            if (longValue != j || intValue9 == 0) {
                return false;
            }
            if (intValue10 != 0) {
                pa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            bw1 bw1Var4 = bw1Var;
            bw1Var4.L7 = true;
            if (bw1Var4.g4 == 2) {
                bw1Var4.p9.j(intValue9);
                bw1Var4.finishFragment();
                return true;
            }
            bw1Var4.tb(intValue9, i, true, 0, false, 0, null, null, sn1Var);
            return true;
        }
    }

    public final void tb(int r26, int r27, boolean r28, int r29, boolean r30, int r31, java.lang.Integer r32, byte[] r33, java.lang.Runnable r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.tb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void tc() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = of6.M0(2131752630, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131752631, null);
        alertDialog$Builder.j(of6.M0(2131746035, null), new fm1(this, (byte) 6));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        showDialog(pdVar);
    }

    public final void td() {
        boolean z;
        int i;
        int i2;
        k87 k87Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.o6;
        if (i3 == 0) {
            ArrayList<s87> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    s87 s87Var = (s87) sparseArrayArr[i4].valueAt(i5);
                    if (s87Var.z2()) {
                        n87 u7 = u7(s87Var);
                        if (u7 != null) {
                            k87Var = u7.d(s87Var);
                        } else {
                            k87Var = null;
                        }
                        if (k87Var != null) {
                            if (!k87Var.h) {
                            }
                        }
                    }
                    arrayList.add(s87Var);
                }
            }
            ht1 ht1Var = this.Qb;
            if (ht1Var != null) {
                ht1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.Qb.getSelectedReactions().isEmpty();
                z = !isEmpty;
                ht1 ht1Var2 = this.Qb;
                if (isEmpty) {
                    i2 = 2131745587;
                } else {
                    i2 = 2131745586;
                }
                ht1Var2.setHint(of6.M0(i2, null));
                ol.e3(new lz(this, (byte) 3), 120L);
            } else {
                z = !q99.f(arrayList).isEmpty();
            }
            r7 j = this.actionBar.t(null).j(28);
            if (j != null) {
                if (z) {
                    i = 2131231905;
                } else {
                    i = 2131231907;
                }
                n79 n79Var = j.y;
                if (n79Var != null && j.E != i) {
                    j.E = i;
                    ol.M3(n79Var, i);
                }
            }
        }
        if (this.xa != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                arrayList2.add((s87) sparseArray.valueAt(i6));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i7 = 0; i7 < sparseArray2.size(); i7++) {
                arrayList2.add((s87) sparseArray2.valueAt(i7));
            }
            this.xa.setSelectedMessages(arrayList2);
        }
    }

    public final void u5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Ac > 1000) {
            z = true;
        }
        in1 in1Var = this.Bc;
        ol.r(in1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        ol.e3(in1Var, j);
    }

    public final void u6(java.lang.Object... r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.u6(java.lang.Object[]):void");
    }

    public final n87 u7(s87 s87Var) {
        if (s87Var.c1() != 0) {
            n87 n87Var = (n87) this.P6.f(s87Var.c1());
            if (n87Var == null || (n87Var.d.size() > 1 && n87Var.d(s87Var) != null)) {
                return n87Var;
            }
            return null;
        }
        return null;
    }

    public final void u8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, TL_iv.RichMessage richMessage, boolean z, fp1 fp1Var) {
        String str4;
        f9c f9cVar;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            ho1 ho1Var = new ho1(this, (byte) 19);
            String[] strArr = o9c.N1;
            if (parentActivity == null) {
                f9cVar = null;
            } else {
                f9c f9cVar2 = new f9c(parentActivity, str, str4, inputPeer, i2, richMessage, ho1Var);
                f9cVar2.I0(z);
                f9cVar2.I1 = this;
                f9cVar2.J1 = fp1Var;
                if (getParentActivity() != null) {
                    showDialog(f9cVar2);
                }
                f9cVar = f9cVar2;
            }
            f9cVar.n0 = false;
            M5(false);
            SharedPreferences sharedPreferences = yg7.s1(this.currentAccount).X3;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = yg7.s1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                zd(true);
            }
        }
    }

    public final void u9(TLRPC.TL_error tL_error, TLRPC.TL_messages_editMessage tL_messages_editMessage) {
        qj.c0(this.currentAccount, tL_error, this, tL_messages_editMessage, new Object[0]);
    }

    public final void ua(s87 s87Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = s87Var.k.peer_id;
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
        bundle.putInt("message_id", s87Var.L1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new bw1(bundle));
        }
    }

    public final void ub(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.ub(java.lang.CharSequence, boolean):void");
    }

    public final void uc() {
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
        String M0 = of6.M0(2131743452, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = ol.T2(of6.a0(null, null, 2131743453, str));
        alertDialog$Builder.j(of6.M0(2131751292, null), new fm1(this, (byte) 15));
        alertDialog$Builder.g(of6.M0(2131752562, null), new fm1(this, (byte) 16));
        pdVar.setOnDismissListener(new lm1(this, (byte) 7));
        this.zc = alertDialog$Builder.o();
    }

    public final void ud() {
        w02 w02Var;
        q6 q6Var;
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            if (this.g4 != 1 && !this.v4 && !f8()) {
                w02Var = null;
            } else {
                w02Var = this.y1;
            }
            ns1Var.setSideButtonsForAttach(w02Var);
            boolean f8 = f8();
            if (this.Nb != f8) {
                this.Nb = f8;
                r7 r7Var = this.j0;
                if ((r7Var != null && r7Var.getVisibility() == 0) || ((q6Var = this.g0) != null && q6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.o0 && !aVar.B()) {
                        if (this.a0.L0() && TextUtils.isEmpty(this.a0.getSlowModeTimer()) && !f8()) {
                            q6 q6Var2 = this.g0;
                            if (q6Var2 != null) {
                                q6Var2.e(0);
                            }
                            r7 r7Var2 = this.j0;
                            if (r7Var2 != null) {
                                r7Var2.setVisibility(8);
                            }
                            os2 os2Var = this.f0;
                            if (os2Var != null) {
                                os2Var.b(true);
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
                            os2 os2Var2 = this.f0;
                            if (os2Var2 != null) {
                                os2Var2.b(false);
                            }
                        }
                        rr1 rr1Var = this.p1;
                        if (rr1Var != null) {
                            rr1Var.l0 = false;
                        }
                    }
                }
            }
        }
    }

    public final void v5() {
        int t7 = (int) (t7(e7c.c) + this.U.getInputBubbleHeight() + this.w.d() + ol.M(9.0f) + ol.M(7.0f));
        this.Z.setFadeZoneBottom(t7);
        int b = yze.b(ol.M(36.0f) + (this.m1.getMeasuredHeight() - t7), 0, this.m1.getMeasuredHeight());
        int measuredWidth = this.m1.getMeasuredWidth();
        Rect rect = Md;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.Za, this.A0.getMeasuredWidth(), ol.M(36.0f) + ((this.A0.getMeasuredHeight() - this.ab) - t7));
    }

    public final void v6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        bw1 bw1Var;
        int i2;
        bw1 bw1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && bw1Var2.r5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    bda bdaVar = (bda) arrayList3.get(i3);
                    if (bdaVar.m == null && bdaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((bda) arrayList3.get(0)).d)) {
                    ada b = ada.b(((bda) arrayList3.get(0)).d, bw1Var2.l6, bw1Var2.F5, bw1Var2.m4, null, false, ((bda) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = bw1Var2.X6();
                    cda.B(bw1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                bda bdaVar2 = (bda) arrayList3.get(i4);
                if (bdaVar2.m != null && bdaVar2.k == null) {
                    k5 accountInstance = bw1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = bdaVar2.m;
                    HashMap hashMap = bdaVar2.n;
                    int i5 = i4;
                    cda.R(i, bw1Var2.l6, 0L, bw1Var2.j7(), accountInstance, bw1Var2.D5, bw1Var2.F5, bw1Var2.m4, bw1Var2.X6(), hashMap, botInlineResult, null, bw1Var2, z);
                    arrayList2 = arrayList;
                    bw1Var = bw1Var2;
                    arrayList2.remove(i5);
                    i2 = i5 - 1;
                } else {
                    arrayList2 = arrayList3;
                    bw1Var = bw1Var2;
                    i2 = i4;
                }
                i4 = i2 + 1;
                bw1Var2 = bw1Var;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList4 = arrayList3;
            bw1 bw1Var3 = bw1Var2;
            if (!arrayList4.isEmpty()) {
                bw1Var3.F6(((bda) arrayList4.get(0)).d, ((bda) arrayList4.get(0)).i);
                cda.W(bw1Var3.getAccountInstance(), arrayList4, bw1Var3.l6, bw1Var3.F5, bw1Var3.m4, null, bw1Var3.D5, false, true, bw1Var3.H5, null, z, i, 0, ((bda) arrayList4.get(0)).t, null, bw1Var3.X6(), 0L, false, 0L, bw1Var3.j7(), bw1Var3.y5, null, false);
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

    public final float v7(ld2 ld2Var, float f) {
        int[] iArr = this.Zb;
        ld2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void v8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, fp1 fp1Var) {
        String str4;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            o9c.K0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, str, str4, charSequence, z, fp1Var, new ho1(this, (byte) 20)).n0 = false;
            M5(false);
            SharedPreferences sharedPreferences = yg7.s1(this.currentAccount).X3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = yg7.s1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                zd(true);
            }
        }
    }

    public final void v9(TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages) {
        long j;
        ds7 f = ds7.f(this.currentAccount);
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
        f.k(ds7.v, arrayList, valueOf, bool, bool);
    }

    public final void va(s87 s87Var) {
        if (lhc.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = s87Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                k(messageFwdHeader.saved_from_msg_id, s87Var.e1(), true, 0, true, 0);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = s87Var.k.fwd_from.saved_from_peer;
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
        bundle.putInt("message_id", s87Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new bw1(bundle));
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
                String M0 = of6.M0(2131745481, null);
                SpannableString spannableString = new SpannableString(ig4.y(M0, " ", str));
                spannableString.setSpan(new zq4(wtb.B8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.k0.setSearchFieldCaption(spannableString);
                this.X1.getAdapter().U(null, 0, null, false, true);
                this.k0.setSearchFieldHint(null);
                this.k0.o();
                gw6 mediaDataController = getMediaDataController();
                this.I3 = "";
                mediaDataController.a2("", this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
            }
        }
    }

    public final void vc(View view, CharSequence charSequence, boolean z) {
        ek5 ek5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((ek5Var = this.B2) != null && ek5Var.W)) {
                this.B2.u(ol.T2(of6.a0("SlowModeHint", null, 2131745026, charSequence)));
                if (z) {
                    this.B2.y(view, true);
                }
            }
        }
    }

    public final void vd(boolean z, boolean z2) {
        boolean z3;
        s87 s87Var;
        avc avcVar;
        if (this.fragmentView != null && !this.I5) {
            int childCount = this.A0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof em1) {
                        em1 em1Var = (em1) childAt;
                        s87 messageObject = em1Var.getMessageObject();
                        if (this.e8 != Integer.MAX_VALUE && messageObject != null && messageObject.e1() == this.e8 && em1Var.V()) {
                            cvc cvcVar = em1Var.J0;
                            if (!cvcVar.h0 && (cvcVar.e0 == 0 || (avcVar = cvcVar.d0) == null || avcVar.c())) {
                                cvcVar.e();
                                avc avcVar2 = cvcVar.d0;
                                avcVar2.v = 600L;
                                avcVar2.b = -1L;
                                avcVar2.c = -1L;
                                cvcVar.e0 = SystemClock.elapsedRealtime();
                                cvcVar.f0 = false;
                                cvcVar.a.invalidate();
                            }
                        }
                    }
                    if (childAt instanceof ld2) {
                        ld2 ld2Var = (ld2) childAt;
                        s87 messageObject2 = ld2Var.getMessageObject();
                        if (this.K8 != null && ((messageObject2.g4() || s87.K4(messageObject2.k)) && !messageObject2.S4() && MediaController.y().G(messageObject2))) {
                            ImageReceiver photoImage = ld2Var.getPhotoImage();
                            this.K8.setTranslationX(ld2Var.getX() + photoImage.L0);
                            this.K8.setTranslationY((this.A0.getY() + ((ld2Var.getY() + ld2Var.getPaddingTop()) + photoImage.M0)) - this.K8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.K8.getLayoutParams();
                            boolean g4 = messageObject2.g4();
                            qs1 qs1Var = this.K8;
                            if (g4) {
                                qs1Var.setTag(2131296593, null);
                                if (layoutParams.width != ol.c3(e8(), T7()) || layoutParams.height != ol.c3(e8(), T7())) {
                                    int c3 = ol.c3(e8(), T7());
                                    layoutParams.height = c3;
                                    layoutParams.width = c3;
                                    this.M8.setResizeMode(0);
                                    this.K8.setLayoutParams(layoutParams);
                                }
                                float c32 = (ol.c3(e8(), T7()) + (ol.x << 1)) / ol.c3(e8(), T7());
                                float c33 = ld2Var.getPhotoImage().N0 / ol.c3(e8(), T7());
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
                                qs1Var.setTag(2131296593, photoImage);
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
            if (z && this.K8 != null && (s87Var = MediaController.y().v0) != null && s87Var.T == 0) {
                if (!z3) {
                    if (this.B3 && s87.K4(s87Var.k)) {
                        MediaController.y().m(true, true, false, false);
                        return;
                    }
                    this.K8.setTranslationY((-ol.c3(e8(), T7())) - 100);
                    this.fragmentView.invalidate();
                    if (s87Var.g4() || s87.K4(s87Var.k)) {
                        if (!this.B3 && MediaController.y().I0 == null) {
                            if (z2) {
                                k(s87Var.e1(), 0, false, 0, true, 0);
                                return;
                            }
                            return;
                        }
                        MediaController.y().l0(false);
                        return;
                    }
                    return;
                }
                MediaController.y().l0(true);
                if (!s87Var.g4() && !this.O8) {
                    this.A0.invalidate();
                }
            }
        }
    }

    public final void w5() {
        int i;
        if (this.p1 != null) {
            float actionModeFactor = (1.0f - this.zd.e) * (1.0f - this.actionBar.getActionModeFactor());
            float S1 = ol.S1(0.95f, 1.0f, actionModeFactor);
            this.p1.setScaleX(S1);
            this.p1.setScaleY(S1);
            this.p1.setAlpha(actionModeFactor);
            rr1 rr1Var = this.p1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            rr1Var.setVisibility(i);
        }
    }

    public final void w6(View view) {
        x6(view, false);
    }

    public final float w7(ld2 ld2Var, float f) {
        int[] iArr = this.Zb;
        ld2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void w8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, fp1 fp1Var) {
        String str3;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            o9c.K0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, strArr[0], str3, charSequence, z, fp1Var, new ho1(this, (byte) 15)).n0 = false;
            M5(false);
            SharedPreferences sharedPreferences = yg7.s1(this.currentAccount).X3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = yg7.s1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                zd(true);
            }
        }
    }

    public final void w9() {
        if (!q5(this.a0.getSendButton())) {
            if (getMediaController().G(this.v5)) {
                getMediaController().m(true, true, false, false);
            }
            TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = new TLRPC.TL_messages_sendScheduledMessages();
            tL_messages_sendScheduledMessages.peer = getMessagesController().j1(this.l6);
            if (this.w5 != null) {
                for (int i = 0; i < this.w5.d.size(); i++) {
                    tL_messages_sendScheduledMessages.id.add(Integer.valueOf(((s87) this.w5.d.get(i)).e1()));
                }
            } else {
                tL_messages_sendScheduledMessages.id.add(Integer.valueOf(this.v5.e1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_sendScheduledMessages, new xl(this, tL_messages_sendScheduledMessages, (byte) 16));
        }
    }

    public final boolean wa(ld2 ld2Var, s87 s87Var) {
        ld2 ld2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean l1;
        sm m;
        Bitmap m2;
        if (ld2Var == null) {
            int childCount = this.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof ld2) {
                    ld2Var2 = (ld2) childAt;
                    if (ld2Var2.getMessageObject().T(s87Var)) {
                        break;
                    }
                }
            }
        }
        ld2Var2 = ld2Var;
        if (s87.K4(s87Var.k)) {
            Eb(s87Var, true);
        }
        if (s87.K4(s87Var.k) && !s87Var.D2(true) && lka.w0 && s87Var.B() && !uh3.B(s87.B0(s87Var.k)) && !s87Var.z0 && !s87Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            pe4 fileLoader = getFileLoader();
            TLRPC.Document F0 = s87Var.F0();
            fileLoader.getClass();
            pe4.K.c(new dx2(fileLoader, F0, s87Var, (byte) 26));
        }
        PhotoViewer.r0().T1(null, this, this.Da);
        s87 s87Var2 = MediaController.y().v0;
        if (ld2Var2 != null && s87Var2 != null && s87.K4(s87Var2.k)) {
            getFileLoader().e0(s87Var2.F0(), false);
            if (s87Var2.T(s87Var) && (m = ld2Var2.getPhotoImage().m()) != null && this.N8 != null && this.K8.getTag() != null && (m2 = m.m()) != null) {
                try {
                    Bitmap bitmap = this.N8.getBitmap(m2.getWidth(), m2.getHeight());
                    new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    ue4.g(th, true);
                }
            }
            MediaController.y().m(true, true, false, s87Var2.T(s87Var));
        }
        if (this.g4 == 1 && (s87.K4(s87Var.k) || s87Var.D == 1)) {
            PhotoViewer.r0().k4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.M6.size();
            for (int i2 = 0; i2 < size; i2++) {
                s87 s87Var3 = (s87) this.M6.get(i2);
                if (s87.K4(s87Var3.k) || s87Var3.D == 1) {
                    arrayList.add(0, s87Var3);
                }
            }
            l1 = PhotoViewer.r0().n1(arrayList, arrayList.indexOf(s87Var), this.l6, 0L, c(), this.fb);
        } else {
            PhotoViewer r0 = PhotoViewer.r0();
            if (s87Var.D != 0) {
                j = this.l6;
                j2 = this.d7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            l1 = r0.l1(s87Var, this, j, j2, j3, this.fb);
            if (!l1 && z) {
                getFileLoader().g(s87Var.F0());
            }
        }
        G7(false);
        MediaController.y().w0 = null;
        return l1;
    }

    public final void wb(View view, s87 s87Var, q99 q99Var, View view2, float f, float f2, ea9 ea9Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        ea9 ea9Var2;
        String str;
        TLRPC.Document e;
        s87 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        gg0 gg0Var;
        d1b d1bVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!W7() && s87Var != null) {
            if (getMessagesController().w2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (ea9Var != null && ea9Var.a) {
                M5(true);
                if (view == null) {
                    gg0Var = L6(s87Var.e1(), true);
                } else {
                    gg0Var = view;
                }
                String str2 = "";
                if (z2) {
                    if (gg0Var != null) {
                        try {
                            gg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    TLRPC.Message message2 = s87Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -u2b.b(s87Var).a;
                    TLRPC.ChatFull N0 = getMessagesController().N0(j);
                    if (N0 != null && !N0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
                        b41 b0 = b41.b0(this);
                        if (M0 != null) {
                            str2 = M0.title;
                        }
                        b0.Q(2131624223, 36, ol.T2(of6.a0(null, null, 2131744675, str2))).k(true);
                        return;
                    }
                    z2b z2bVar = b3b.v(this.currentAccount, false).B;
                    if (z2bVar != null) {
                        z2bVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.l6;
                    if (N0 != null && !N0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    v5b v5bVar = new v5b(parentActivity, i3, j2, this, s87Var, arrayList, z6, false, 0L, this.Da);
                    s87Var.e1();
                    v5bVar.L1 = this;
                    v5bVar.M1 = gg0Var;
                    v5bVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -u2b.b(s87Var).a;
                TLRPC.ChatFull N02 = getMessagesController().N0(j3);
                if (N02 != null && !N02.paid_reactions_available) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j3));
                    b41 b02 = b41.b0(this);
                    if (M02 != null) {
                        str2 = M02.title;
                    }
                    b02.Q(2131624223, 36, ol.T2(of6.a0(null, null, 2131744675, str2))).k(true);
                    return;
                }
                z2b c0 = b3b.v(this.currentAccount, false).c0(s87Var, this, 1L, true, true, null);
                if (c0 != null && (gg0Var instanceof gg0)) {
                    if (this.pd == null) {
                        this.pd = new d1b(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        d1bVar = null;
                    } else {
                        ViewParent parent = this.pd.getParent();
                        d1b d1bVar2 = this.pd;
                        if (parent != layoutContainer) {
                            ol.C2(d1bVar2);
                            layoutContainer.addView(this.pd, sye.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(d1bVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.pd.bringToFront();
                        }
                        d1bVar = this.pd;
                    }
                    d1bVar.setMessageCell((gg0) gg0Var);
                    c0.o = d1bVar;
                    d1bVar.J = false;
                    d1bVar.b(1.0f, null);
                    gg0Var.getLocationInWindow(new int[2]);
                    d1bVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (gg0Var instanceof ld2) {
                        i = ((ld2) gg0Var).W;
                    } else {
                        i = 0;
                    }
                    d1bVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = s87Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new cq8((e) this, 24, true).show();
            } else {
                if (s87Var.w2() && ea9Var != null) {
                    for (int i4 = 0; i4 < s87Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = s87Var.k.reactions.results.get(i4);
                        if (ea9Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !ne2.V(chat) && !ne2.w(26, this.e)) {
                    wt2.v(null, 2131745306, b41.b0(this), 2131624007, 36);
                    return;
                }
                aa9.b(false);
                int size = s87Var.y0().size();
                boolean H5 = s87Var.H5(ea9Var, z2);
                int e1 = s87Var.e1();
                long c1 = s87Var.c1();
                zl6 zl6Var = this.P6;
                if (zl6Var.f(c1) != null && (b = ((n87) zl6Var.f(s87Var.c1())).b(9)) != null) {
                    e1 = b.e1();
                }
                int i5 = e1;
                if (H5) {
                    gg0 L6 = L6(i5, true);
                    if (!lka.r1 && L6 != null && ea9Var != null && !getUserConfig().p() && size == 1) {
                        lka.B(true);
                        long j4 = ea9Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(i7).r.get(ea9Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = dm.e(i7, j4);
                        }
                        if (e != null) {
                            t31 q = b41.b0(this).q(e, of6.M0(2131752175, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (q99Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        aa9.d(this, q99Var, L6, view2, f, f2, ea9Var, i8, i2);
                    }
                }
                if (H5 && ea9Var != null && (str = ea9Var.f) != null) {
                    ol.h2(of6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(s87Var.y0());
                cda sendMessagesHelper = getSendMessagesHelper();
                if (H5) {
                    ea9Var2 = ea9Var;
                } else {
                    ea9Var2 = null;
                }
                zq1 zq1Var = new zq1(this, z4, z, i5, H5, q99Var, f, f2, ea9Var, s87Var);
                this.bd = zq1Var;
                sendMessagesHelper.r0(s87Var, arrayList2, ea9Var2, z2, z3, this, zq1Var);
                if (z || z4) {
                    Yc(s87Var, true);
                    this.bd.run();
                }
                if (!z4) {
                    ol.e3(this.bd, 50L);
                }
            }
        }
    }

    public final void wc(db7 db7Var) {
        if (this.H5 == null) {
            return;
        }
        new cb7(getParentActivity(), this.currentAccount, this.l6, db7Var, this, getResourceProvider(), 0, new hm1(this, (byte) 7)).show();
    }

    public final void wd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.wd(boolean):void");
    }

    public final ek5 x4(float f, int i, int i2, boolean z) {
        long j;
        ek5 ek5Var = new ek5(getParentActivity(), i);
        ek5Var.q(true);
        ek5Var.h = ol.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        ek5Var.d = j;
        ek5Var.U = true;
        ek5Var.e = true;
        ek5Var.j(z);
        ek5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        ek5Var.v0 = ol.M(4.0f);
        ek5Var.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        ek5Var.l(this.L);
        FrameLayout.LayoutParams e = sye.e(-1, 150, 55);
        pu1 pu1Var = this.m1;
        if (i2 >= 0) {
            pu1Var.addView(ek5Var, i2, e);
            return ek5Var;
        }
        pu1Var.addView(ek5Var, e);
        return ek5Var;
    }

    public final void x5() {
        boolean z;
        is1 is1Var;
        if (this.Ca != null) {
            return;
        }
        int i = 0;
        if (this.yd.e >= 1.0f && ((is1Var = this.F1) == null || is1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        isa isaVar = this.m1.M;
        if (!z) {
            i = 4;
        }
        isaVar.setVisibility(i);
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
            wi5 a = wi5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.K3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            vi5 b = a.b(this.d4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                ds7.f(a.a).k(ds7.I0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((s87) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        gw6 mediaDataController = getMediaDataController();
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
        nc(false);
    }

    public final void x8() {
        TLRPC.UserFull userFull;
        boolean z;
        if (getParentActivity() != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                if (ne2.j(chat) && !this.e.monoforum) {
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
                String M0 = of6.M0(2131743483, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.M0(2131743484, null);
                alertDialog$Builder.j(of6.M0(2131743485, null), new fm1(this, (byte) 19));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                showDialog(pdVar);
            } else if (!this.V4.isEmpty()) {
                yg7.s1(this.currentAccount).X3.edit().putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
                gd(0, true);
            }
        }
    }

    public final void x9(n87 n87Var, s87 s87Var, int i, int i2) {
        if (n87Var != null) {
            ArrayList arrayList = n87Var.d;
            if (!arrayList.isEmpty()) {
                cda.B(this.currentAccount).t((s87) arrayList.get(0), this, i, i2);
                return;
            }
        }
        cda.B(this.currentAccount).t(s87Var, this, i, i2);
    }

    public final void xa(boolean z) {
        qo5 qo5Var;
        int i;
        if (getParentActivity() != null && (qo5Var = this.parentLayout) != null && qo5Var.getLastFragment() == this && !this.V4.isEmpty()) {
            Bundle bundle = new Bundle();
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                bundle.putLong("chat_id", chat.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            bw1 bw1Var = new bw1(bundle);
            bw1Var.V4 = new ArrayList(this.V4);
            bw1Var.X4 = new HashMap(this.X4);
            int size = this.V4.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.V4.get(i2);
                s87 s87Var = (s87) this.X4.get(num);
                s87 s87Var2 = (s87) this.G6[0].get(num.intValue());
                if (s87Var == null) {
                    s87Var = s87Var2;
                } else if (s87Var2 != null) {
                    s87Var.z0 = s87Var2.z0;
                    s87Var.y0 = s87Var2.y0;
                }
                if (s87Var != null) {
                    bw1Var.X4.put(num, s87Var);
                    bw1Var.hd();
                }
            }
            bw1Var.d5 = this.d5;
            if (this.x4) {
                i = this.V4.size();
            } else {
                i = this.e5;
            }
            bw1Var.e5 = i;
            bw1Var.g5 = this.g5;
            bw1Var.t8 = this.t8;
            bw1Var.s8 = this.s8;
            bw1Var.p9 = new rt1(this, bw1Var);
            if (z) {
                presentFragmentAsPreview(bw1Var);
                p5();
                return;
            }
            presentFragment(bw1Var, false);
        }
    }

    public final void xb() {
        n17[] n17VarArr;
        ew1 ew1Var;
        dw1 dw1Var;
        mw1[] mw1VarArr;
        zv1 zv1Var = this.Da;
        if (zv1Var != null) {
            zv1Var.s();
        }
        lr1 lr1Var = this.y;
        if (lr1Var != null) {
            lr1Var.d();
        }
        lr1 lr1Var2 = this.x;
        if (lr1Var2 != null) {
            lr1Var2.d();
        }
        lr1 lr1Var3 = this.E;
        if (lr1Var3 != null) {
            lr1Var3.d();
        }
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            ns1Var.updateColors();
        }
        d51 d51Var = this.Y1;
        if (d51Var != null) {
            d51Var.O();
        }
        wr1 wr1Var = this.A0;
        if (wr1Var != null) {
            int childCount = wr1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof ld2) {
                    ((ld2) childAt).B0(0);
                } else if (childAt instanceof em1) {
                    ((em1) childAt).setInvalidateColors(true);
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
        lj8 lj8Var = this.O2;
        if (lj8Var != null) {
            lj8Var.d();
        }
        os1 os1Var = this.b0;
        if (os1Var != null && os1Var.getEditView() != null) {
            for (mw1 mw1Var : this.b0.getEditView().a) {
                if (mw1Var != null) {
                    mw1Var.d();
                }
            }
        }
        r7 r7Var = this.j0;
        if (r7Var != null) {
            r7Var.V();
        }
        hs1 hs1Var = this.m2;
        if (hs1Var != null) {
            hs1Var.updateColors();
        }
        rr1 rr1Var = this.p1;
        if (rr1Var != null) {
            rr1Var.updateColors();
        }
        pu1 pu1Var = this.m1;
        if (pu1Var != null) {
            pu1Var.N();
            isa isaVar = this.m1.M;
            if (isaVar != null) {
                isaVar.invalidate();
            }
        }
        x02 x02Var = this.b1;
        if (x02Var != null) {
            gm0 gm0Var = x02Var.s;
            if (gm0Var != null) {
                gm0Var.updateColors();
            }
            wtb.w0(null, wtb.d6, false);
            x02Var.invalidate();
        }
        vkb vkbVar = this.s1;
        if (vkbVar != null) {
            vkbVar.updateColors();
        }
        rr1 rr1Var2 = this.p1;
        if (rr1Var2 != null && rr1Var2.getTimeItem() != null) {
            this.p1.getTimeItem().invalidate();
        }
        ob2 ob2Var = this.U;
        if (ob2Var != null) {
            ob2Var.updateColors();
        }
        w02 w02Var = this.y1;
        if (w02Var != null) {
            for (n17 n17Var : w02Var.e) {
                if (n17Var != null && (dw1Var = (ew1Var = (ew1) n17Var.b).b) != null) {
                    dw1Var.updateColors();
                    ew1Var.invalidate();
                }
            }
        }
        rs1 rs1Var = this.d1;
        if (rs1Var != null) {
            rs1Var.updateColors();
        }
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((gm0) it.next()).updateColors();
        }
        this.m1.invalidate();
        Iterator it2 = this.F.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void xc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.Qb == null) {
            ht1 ht1Var = new ht1(this, this, getParentActivity(), this.currentAccount, this.Da);
            this.Qb = ht1Var;
            ht1Var.setPadding(ol.M(4.0f), ol.M(24.0f), ol.M(4.0f), ol.M(0.0f));
            this.Qb.setDelegate(new it1(this));
            this.Qb.setTop(true);
            int i2 = 0;
            this.Qb.setClipChildren(false);
            this.Qb.setClipToPadding(false);
            this.Qb.setVisibility(0);
            ht1 ht1Var2 = this.Qb;
            if (ht1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745587;
            } else {
                i = 2131745586;
            }
            ht1Var2.setHint(of6.M0(i, null));
            this.m1.addView(this.Qb, sye.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.Qb.m(null, null, true);
            this.Qb.setTranslationY(-ol.M(12.0f));
            this.Qb.setScaleY(0.4f);
            this.Qb.setScaleX(0.4f);
            this.Qb.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(j63.h).start();
            td();
            ht1 ht1Var3 = this.Qb;
            float f = this.V9;
            zs1 zs1Var = this.D1;
            if (zs1Var != null) {
                i2 = zs1Var.getCurrentHeight();
            }
            ht1Var3.setTranslationY(f + i2);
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

    public final void y4(s87 s87Var, Integer num) {
        s87 s87Var2 = s87Var.C;
        if (s87Var2 != null) {
            int e1 = s87Var2.e1();
            SparseArray sparseArray = this.I6;
            ArrayList arrayList = (ArrayList) sparseArray.get(e1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(e1, arrayList);
            }
            int e12 = s87Var.e1();
            if (!arrayList.contains(Integer.valueOf(e12))) {
                arrayList.add(Integer.valueOf(e12));
            }
            if (num.intValue() != 0) {
                arrayList.remove(num);
            }
        }
    }

    public final void y5() {
        float f;
        sy1 sy1Var;
        float inputBubbleHeight = this.U.getInputBubbleHeight() + ol.M(15.0f) + t7(e7c.c) + this.w.d();
        ns1 ns1Var = this.a0;
        if (ns1Var != null && (sy1Var = ns1Var.n0) != null) {
            sy1Var.setTranslationY(-inputBubbleHeight);
        }
        fs1 fs1Var = this.X1;
        if (fs1Var != null) {
            if (fs1Var.g()) {
                f = ol.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            fs1Var.setTranslationY(f);
        }
    }

    public final void y6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        w02 w02Var;
        ld2 ld2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.b9;
        if (view instanceof ld2) {
            ld2 ld2Var2 = (ld2) view;
            ld2Var2.setInvalidatesParent(z3);
            if (z3) {
                ib(ld2Var2);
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
                vz9.d(new qm1(this, (byte) 1));
            }
        } else {
            float f3 = this.Z8;
            this.d9 = f3 / max;
            this.a9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new rn1(this, max, (byte) 0));
        if ((!z3 || z2) && (w02Var = this.y1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(w02Var, property, f2));
        }
        this.h9.playTogether(arrayList);
        this.h9.setInterpolator(j63.h);
        this.h9.setDuration(320L);
        View view2 = this.b9;
        if (view2 instanceof ld2) {
            ld2Var = (ld2) view2;
        } else {
            ld2Var = null;
        }
        this.h9.addListener(new cx(this, z3, ld2Var, (byte) 1));
        if (this.b9 != null && this.c9 <= 0.0f) {
            Nb(null);
        }
        this.h9.start();
    }

    public final void y7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.y7():void");
    }

    public final void y8() {
        if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 5) {
            if (!this.Uc) {
                this.Uc = true;
                yg7 messagesController = getMessagesController();
                long j = this.l6;
                qm1 qm1Var = new qm1(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_messages_reportNotSpam tL_messages_reportNotSpam = new TLRPC.TL_messages_reportNotSpam();
                TLRPC.InputPeer j1 = messagesController.j1(j);
                tL_messages_reportNotSpam.peer = j1;
                if (j1 instanceof TLRPC.TL_inputPeerEmpty) {
                    qm1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tL_messages_reportNotSpam, new rc7(messagesController, j, qm1Var, (byte) 9));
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
            SharedPreferences.Editor edit = yg7.s1(this.currentAccount).X3.edit();
            edit.putBoolean("dialog_bar_archived" + this.l6, false);
            edit.putBoolean("dialog_bar_block" + this.l6, false);
            edit.putBoolean("dialog_bar_report" + this.l6, false);
            edit.commit();
            zd(false);
            eu7 notificationsController = getNotificationsController();
            long j2 = this.l6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = eu7.p(j2, c, false);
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
                zl6 zl6Var = new zl6();
                while (true) {
                    int size = this.s8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.s8;
                    if (i < size) {
                        zl6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        gx5 gx5Var = new gx5(getParentActivity(), this.currentAccount, zl6Var, this.s8.id, this, this.Da);
                        gx5Var.b2 = new fm1(this, (byte) 23);
                        gx5Var.show();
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
            yv2 yv2Var = new yv2(bundle);
            yv2Var.P = new fm1(this, (byte) 24);
            presentFragment(yv2Var);
        }
    }

    public final void y9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, p pVar) {
        try {
            zl6 zl6Var = new zl6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new s87(this.currentAccount, tL_message, false, false));
            zl6Var.k(uh3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().O1().k.c(zl6Var, new kk1(zl6Var, pVar, (byte) 16), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void ya(long j) {
        int i;
        boolean z;
        vy9 vy9Var;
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
                wy9 F1 = getMessagesController().F1();
                long c = c();
                ArrayList arrayList = F1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        vy9Var = (vy9) arrayList.get(i2);
                        if (vy9Var.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        vy9Var = null;
                        break;
                    }
                }
                if (vy9Var != null && !vy9Var.i) {
                    F1.f(c, null);
                }
            }
            N6();
            wd(true);
            rr1 rr1Var = this.p1;
            if (rr1Var != null) {
                rr1Var.n(true);
                this.p1.b();
            }
            k6c k6cVar = this.n0;
            if (k6cVar != null) {
                k6cVar.setCurrentTopic(j);
                k6c k6cVar2 = this.n0;
                if (this.j0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                k6cVar2.setMenuAvailable(z);
            }
            zd(true);
            Pc(true);
            E7(true);
            D7(true);
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.N0(false);
                this.a0.y2(true);
            }
            H4(true, true);
            sv1 sv1Var = this.nd;
            if (sv1Var != null && this.actionBar.o0) {
                sv1Var.k(null);
            }
        }
    }

    public final void yb(TLRPC.Document document) {
        String V;
        if (document == null || (V = s87.V(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = V.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        ada b = ada.b(V, this.l6, this.F5, this.m4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = X6();
        cda.B(this.currentAccount).q0(b);
        E4();
    }

    public final void yc(s87 s87Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().D2(s87.B0(s87Var.k))) {
            TLRPC.Message message = s87Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = s87Var.B2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = s87Var.v;
                    if (s87Var.B2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = s87Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && lka.H <= 2 && !this.H9 && this.I9 <= this.a0.getTop() - ol.M(60.0f)) {
                    this.H9 = true;
                    SharedPreferences.Editor edit = yg7.e1().edit();
                    int i = lka.H + 1;
                    lka.H = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.G9 == null) {
                        tt1 tt1Var = new tt1(this, this.Da, getParentActivity());
                        this.G9 = tt1Var;
                        this.m1.addView(tt1Var, sye.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.G9.c();
                }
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
                if (!ne2.e0(this.currentAccount, this.e) && !ne2.f0(this.currentAccount, this.f)) {
                    if (!lhc.B(this.f) && ((!j8() || this.x4) && p2)) {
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
                        drawable = this.p1.c(uh3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !lhc.D(user)) {
                            drawable = this.p1.c(uh3.c(this.f));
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
                        this.t1.d(of6.M0(2131743490, null));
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
                            p7Var2.d(of6.M0(2131748057, null));
                            this.t1.b(2131232420);
                        } else {
                            p7Var2.d(of6.M0(2131748057, null));
                            this.t1.b(2131232374);
                        }
                    }
                }
                ee2 ee2Var = this.x1;
                if (ee2Var != null) {
                    ee2Var.e(this.l6, c(), null);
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
            ue4.g(e, true);
        }
    }

    public final void z4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.z4():void");
    }

    public final void z5() {
        float d;
        boolean z;
        if (this.A0 != null) {
            if (this.ob && this.Ca == null) {
                d = ol.n;
            } else {
                d = this.w.d() + t7(e7c.c) + ol.M(16.0f) + this.ab + this.sd;
            }
            int i = (int) this.R9;
            i7c i7cVar = this.g2;
            if (i7cVar != null) {
                i7cVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            hf9 hf9Var = this.z0;
            if (!this.A0.W1 && this.yb == 0) {
                z = true;
            } else {
                z = false;
            }
            wr1 wr1Var = (wr1) hf9Var.b;
            int i2 = (int) d;
            int paddingTop = wr1Var.getPaddingTop();
            int paddingBottom = wr1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = wr1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = wr1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        ol.K(wr1Var, new ge(hf9Var, i3, (byte) 26));
                    }
                }
                wr1Var.setPadding(wr1Var.getPaddingLeft(), i, wr1Var.getPaddingRight(), i2);
            }
            t02 t02Var = this.c4;
            if (t02Var != null) {
                RectF rectF = t02Var.b;
                rectF.set(t7(e7c.b), i - this.I, 0.0f, d - this.ab);
                t02Var.c.set(rectF.left, rectF.top, t02Var.getMeasuredWidth() - rectF.right, t02Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void z6(Runnable runnable) {
        ds7.f(this.currentAccount).d(runnable);
    }

    public final boolean z7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.o6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    s87 s87Var = (s87) sparseArrayArr[i].valueAt(i2);
                    if (s87Var != null && (message = s87Var.k) != null && message.noforwards) {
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
        bw1 bw1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic f;
        if (num.intValue() != c()) {
            this.md = false;
            xm1 xm1Var = this.Gc;
            if (xm1Var != null) {
                ol.r(xm1Var);
                this.Gc.run();
                this.Gc = null;
            }
            kw1 kw1Var = this.Jc;
            if (kw1Var != null && num.intValue() == 0) {
                kw1Var.b(0, 0L);
            }
            i7c i7cVar = this.g2;
            long intValue = num.intValue();
            ArrayList l = yg7.s1(i7cVar.e).h4.l(-i7cVar.f);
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
                    arrayList.add(new s87(getCurrentAccount(), message, false, false));
                    bw1Var = this;
                    bw1Var.Ob(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                } else {
                    bw1Var = this;
                    bw1Var.r4 = null;
                    bw1Var.p4 = null;
                    bw1Var.m4 = null;
                    bw1Var.F5 = null;
                    bw1Var.A4 = 0;
                    bw1Var.B4 = 0;
                    bw1Var.C4 = 0;
                    bw1Var.s4 = 0L;
                    bw1Var.t4 = 0;
                    bw1Var.u4 = null;
                    bw1Var.x4 = false;
                    bw1Var.v4 = false;
                }
                ku1 ku1Var = bw1Var.D0;
                if (ku1Var != null) {
                    if (ku1Var.J >= 0 && !ku1Var.I()) {
                        ku1 ku1Var2 = bw1Var.D0;
                        ku1Var2.s(ku1Var2.J);
                    } else {
                        ku1 ku1Var3 = bw1Var.D0;
                        if (ku1Var3.J < 0 && ku1Var3.I()) {
                            bw1Var.D0.i(0);
                        }
                    }
                    bw1Var.D0.O();
                }
                bw1Var.N6();
                bw1Var.wd(true);
                bw1Var.p1.n(true);
                if (tL_forumTopic2 != null) {
                    bw1Var.Cd();
                } else {
                    bw1Var.p1.b();
                }
                bw1Var.g2.setCurrentTopic(bw1Var.c());
                bw1Var.zd(true);
                bw1Var.Pc(true);
                bw1Var.getMessagesController().W4(-bw1Var.a(), bw1Var.c());
                bw1Var.Za();
                bw1Var.E7(true);
                bw1Var.D7(true);
                bw1Var.H4(true, true);
                if (bw1Var.a0 != null) {
                    if (!lhc.w(bw1Var.f)) {
                        bw1Var.a0.N0(false);
                    }
                    bw1Var.a0.y2(true);
                }
                if (tL_forumTopic2 != null) {
                    bw1Var.getMessagesController().h4.k(bw1Var.l6, tL_forumTopic2.id);
                    i = tL_forumTopic2.unread_reactions_count;
                } else {
                    i = 0;
                }
                bw1Var.A1 = i;
                if (tL_forumTopic2 != null) {
                    i2 = tL_forumTopic2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                bw1Var.B1 = i2;
                bw1Var.jd(false);
                bw1Var.id(false);
                bw1Var.Ad();
                sv1 sv1Var = bw1Var.nd;
                if (sv1Var != null && bw1Var.actionBar.o0) {
                    sv1Var.k(null);
                }
                if (lhc.w(bw1Var.f)) {
                    bw1Var.getMediaDataController().L0(nj7.a(bw1Var.l6, num.intValue()), true);
                }
            }
        }
    }

    public final void z9() {
        yg7 messagesController = getMessagesController();
        long j = this.l6;
        long j2 = this.d7;
        int i = this.classGuid;
        int i2 = this.g4;
        long j3 = this.s4;
        int i3 = this.C4;
        int i4 = this.n6;
        this.n6 = i4 + 1;
        messagesController.f3(j, j2, false, 30, 0, 0, true, 0, i, 0, i2, j3, i3, i4, this.x4);
    }

    public final void za(int i, boolean z) {
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && qo5Var.getLastFragment() == this) {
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
            bw1 bw1Var = new bw1(bundle);
            if (this.x4) {
                jr4.a(bw1Var, nj7.a(a(), c()));
            }
            bw1Var.p9 = new sr1(this);
            presentFragment(bw1Var, false);
        }
    }

    public final void zb(TLRPC.BotInlineResult botInlineResult, boolean z, int i, long j) {
        long j2;
        String str;
        fs1 fs1Var = this.X1;
        if (fs1Var == null) {
            return;
        }
        TLRPC.User user = fs1Var.getAdapter().x0;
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
        s87 s87Var = this.F5;
        s87 s87Var2 = this.m4;
        cda.R(i, j3, j, j7(), accountInstance, this.D5, s87Var, s87Var2, X6(), hashMap, botInlineResult, null, this, z);
        this.a0.setFieldText("");
        D7(false);
        getMediaDataController().w0(j2, false);
    }

    public final void zc(boolean z, boolean z2) {
        ns1 ns1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.H2 != null) && this.g4 == 0 && (ns1Var = this.a0) != null && ns1Var.getAudioVideoButtonContainer() != null && this.a0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                ek5 ek5Var = this.H2;
                if (ek5Var == null) {
                    int indexOfChild = this.m1.indexOfChild(this.U);
                    if (indexOfChild != -1) {
                        ek5Var = x4(310.0f, 3, indexOfChild + 1, false);
                        this.H2 = ek5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    ek5Var.f(true);
                    return;
                }
                if (this.a0.T2) {
                    if (z2) {
                        i = 2131749036;
                    } else {
                        i = 2131749038;
                    }
                    ek5Var.u(of6.M0(i, null));
                } else {
                    ek5Var.u(of6.M0(2131749037, null));
                }
                this.H2.y(this.a0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void zd(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw1.zd(boolean):void");
    }

    @Override
    public final void T() {
    }

    public void ka(boolean z) {
    }
}
