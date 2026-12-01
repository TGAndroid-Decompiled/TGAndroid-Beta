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
import org.telegram.ui.ActionBar.a;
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
public class ov1 extends e implements gr7, sk3, wf6, f42, yz1, cn4, yt5, y94 {
    public static int Ed = 22;
    public static float Fd = 1.4f;
    public static int Gd = 10;
    public static Pattern Hd;
    public static Pattern Id;
    public static Pattern Jd;
    public static final int[] Kd = {kr7.x, kr7.y, kr7.z, kr7.A, kr7.Z, kr7.C0, kr7.t0, kr7.W0, kr7.e1, kr7.T1, kr7.F, kr7.s, kr7.U, kr7.E0, kr7.F0, kr7.C4, kr7.h3, kr7.s4, kr7.K};
    public static boolean Ld = false;
    public static final Rect Md = new Rect();
    public jr1 A0;
    public int A1;
    public kj5 A2;
    public boolean A3;
    public int A4;
    public u77 A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public boolean A9;
    public rf2 Aa;
    public int Ab;
    public long Ac;
    public final qm0 Ad;
    public lr1 B0;
    public int B1;
    public kj5 B2;
    public boolean B3;
    public int B4;
    public u77 B5;
    public int B6;
    public int B7;
    public boolean B8;
    public float B9;
    public mv1 Ba;
    public boolean Bb;
    public final vm1 Bc;
    public final mqf Bd;
    public mr1 C0;
    public h31 C1;
    public kj5 C2;
    public boolean C3;
    public int C4;
    public z77 C5;
    public int C6;
    public boolean C7;
    public String C8;
    public float C9;
    public ov1 Ca;
    public fz0 Cb;
    public int Cc;
    public jl8 Cd;
    public xt1 D0;
    public ms1 D1;
    public kj5 D2;
    public TLRPC.User D3;
    public hm1 D4;
    public dv1 D5;
    public int D6;
    public boolean D7;
    public String D8;
    public VelocityTracker D9;
    public mv1 Da;
    public ec4 Db;
    public boolean Dc;
    public final Rect Dd;
    public yq1 E;
    public fs1 E0;
    public xr1 E1;
    public yc2 E2;
    public TLRPC.Chat E3;
    public final SparseArray E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public z77 E8;
    public boolean E9;
    public d02 Ea;
    public oda Eb;
    public Pattern Ec;
    public final hd9 F;
    public boolean F0;
    public vr1 F1;
    public int F2;
    public k99 F3;
    public final ArrayList F4;
    public z77 F5;
    public final ArrayList F6;
    public int F7;
    public z77 F8;
    public boolean F9;
    public final id2 Fa;
    public boolean Fb;
    public z77 Fc;
    public final hd9 G;
    public t96 G0;
    public byte G1;
    public int G2;
    public boolean G3;
    public int G4;
    public int G5;
    public final SparseArray[] G6;
    public int G7;
    public int G8;
    public gt1 G9;
    public TLRPC.TL_channels_sendAsPeers Ga;
    public int Gb;
    public km1 Gc;
    public final as3 H;
    public TextView H0;
    public boolean H1;
    public kj5 H2;
    public boolean H3;
    public boolean H4;
    public z77 H5;
    public final SparseArray H6;
    public boolean H7;
    public boolean H8;
    public boolean H9;
    public TL_account.resolvedBusinessChatLinks Ha;
    public int Hb;
    public ArrayList Hc;
    public final int I;
    public qx0 I0;
    public vh5 I1;
    public kj5 I2;
    public String I3;
    public boolean I4;
    public boolean I5;
    public final SparseArray I6;
    public vm1 I7;
    public boolean I8;
    public float I9;
    public boolean Ia;
    public boolean Ib;
    public final ni2 Ic;
    public final g25 J;
    public RadialProgressView J0;
    public hd J1;
    public kj5 J2;
    public String J3;
    public int J4;
    public boolean J5;
    public final HashMap J6;
    public String J7;
    public String J8;
    public tr1 J9;
    public boolean Ja;
    public boolean Jb;
    public final xv1 Jc;
    public final g25 K;
    public int K0;
    public kj5 K1;
    public asc K2;
    public int K3;
    public final ArrayList K4;
    public boolean K5;
    public final SparseArray K6;
    public boolean K7;
    public ds1 K8;
    public yc2 K9;
    public float Ka;
    public fl6 Kb;
    public boolean Kc;
    public wl0 L;
    public int L0;
    public kj5 L1;
    public View L2;
    public int L3;
    public final HashMap L4;
    public boolean L5;
    public final fl6 L6;
    public boolean L7;
    public yc2 L8;
    public rl4 L9;
    public final os0 La;
    public fl6 Lb;
    public boolean Lc;
    public wl0 M;
    public int M0;
    public kj5 M1;
    public at1 M2;
    public int M3;
    public z77 M4;
    public int M5;
    public final ArrayList M6;
    public int M7;
    public hx M8;
    public boolean M9;
    public final qs1 Ma;
    public boolean Mb;
    public boolean Mc;
    public final h25 N;
    public int N0;
    public kj5 N1;
    public m81 N2;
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
    public wl0 O;
    public int O0;
    public kj5 O1;
    public si8 O2;
    public zs1 O3;
    public int O4;
    public TLRPC.PhotoSize O5;
    public final fl6 O6;
    public int O7;
    public boolean O8;
    public ValueAnimator O9;
    public int Oa;
    public Paint Ob;
    public boolean Oc;
    public hd P;
    public Drawable P0;
    public kj5 P1;
    public boolean P2;
    public h31 P3;
    public final ArrayList P4;
    public TLRPC.PhotoSize P5;
    public final fl6 P6;
    public int P7;
    private Path P8;
    public ValueAnimator P9;
    public vm1 Pa;
    public long Pb;
    public boolean Pc;
    public boolean Q;
    public Drawable Q0;
    public mt1 Q1;
    public final ne0[] Q2;
    public boolean Q3;
    public vm1 Q4;
    public TLObject Q5;
    public final int[] Q6;
    public int Q7;
    public final vm1 Q8;
    public boolean Q9;
    public boolean Qa;
    public us1 Qb;
    public boolean Qc;
    public FrameLayout R;
    public Drawable R0;
    public float R1;
    public final nv1[] R2;
    public int R3;
    public boolean R4;
    public int R5;
    public final int[] R6;
    public int R7;
    public final c25 R8;
    public float R9;
    public boolean Ra;
    public boolean Rb;
    public boolean Rc;
    public m81 S;
    public boolean S0;
    public TL_stories.TL_premium_boostsStatus S1;
    public final ara[] S2;
    public boolean S3;
    public boolean S4;
    public boolean S5;
    public final int[] S6;
    public int S7;
    public wl0 S8;
    public float S9;
    public long Sa;
    public boolean Sb;
    public boolean Sc;
    public ds1 T;
    public int T0;
    public kh1 T1;
    public final cv1[] T2;
    public k44 T3;
    public boolean T4;
    public boolean T5;
    public final int[] T6;
    public boolean T7;
    public Bitmap T8;
    public int T9;
    public int Ta;
    public boolean Tb;
    public TextView Tc;
    public bb2 U;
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
    public yy V1;
    public int V2;
    public z77 V3;
    public ArrayList V4;
    public TLRPC.PhotoSize V5;
    public final boolean[] V6;
    public boolean V7;
    public Paint V8;
    public float V9;
    public js1 Va;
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
    public ls1 Wa;
    public boolean Wb;
    public fy Wc;
    public FrameLayout X;
    public boolean X0;
    public sr1 X1;
    public boolean X2;
    public z77 X3;
    public HashMap X4;
    public int X5;
    public boolean X6;
    public boolean X7;
    public Paint X8;
    public float X9;
    public boolean Xa;
    public Boolean Xb;
    public int Xc;
    public final o0d Y;
    public kj5 Y0;
    public r41 Y1;
    public ImageView Y2;
    public z77 Y3;
    public final SparseArray Y4;
    public TLRPC.WebPage Y5;
    public boolean Y6;
    public boolean Y7;
    public final Paint Y8;
    public float Y9;
    public float Ya;
    public boolean Yb;
    public TLRPC.DraftMessage Yc;
    public xz1 Z;
    public kj5 Z0;
    public k7 Z1;
    public RadialProgressView Z2;
    public yc Z3;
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
    public as1 a0;
    public kj5 a1;
    public TextView a2;
    public ImageView a3;
    public eu a4;
    public final int[] a5;
    public String a6;
    public boolean a7;
    public int a8;
    public boolean a9;
    public TLRPC.Document aa;
    public int ab;
    public yc2 ac;
    public ValueAnimator ad;
    public boolean b;
    public bs1 b0;
    public k02 b1;
    public boolean b2;
    public AnimatorSet b3;
    public jg7 b4;
    public int b5;
    public vu4 b6;
    public int b7;
    public boolean b8;
    public View b9;
    public boolean ba;
    public u07 bb;
    public yc2 bc;
    public mq1 bd;
    public boolean c;
    public yc c0;
    public boolean c1;
    public TextView c2;
    public FrameLayout c3;
    public g02 c4;
    public boolean c5;
    public TLRPC.ChatInvite c6;
    public int c7;
    public z77 c8;
    public float c9;
    public boolean ca;
    public ValueAnimator cb;
    public int cc;
    public boolean cd;
    public boolean d;
    public int d0;
    public es1 d1;
    public TextView d2;
    public is1 d3;
    public int d4;
    public int d5;
    public un1 d6;
    public long d7;
    public z77 d8;
    public float d9;
    public long da;
    public float db;
    public boolean dc;
    public int dd;
    public TLRPC.Chat e;
    public p7 e0;
    public pv1 e1;
    public ns1 e2;
    public TextView e3;
    public TL_account.TL_businessChatLink e4;
    public int e5;
    public final LongSparseIntArray e6;
    public boolean e7;
    public int e8;
    public Integer e9;
    public int ea;
    public ys1 eb;
    public int ec;
    public int ed;
    public TLRPC.User f;
    public bs2 f0;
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
    public final ht1 fb;
    public HashMap fc;
    public int fd;
    public q6 g0;
    public LinearLayout g1;
    public l6c g2;
    public ds1 g3;
    public int g4;
    public boolean g5;
    public boolean g6;
    public final ArrayList g7;
    public boolean g8;
    public boolean g9;
    public int ga;
    public final nt1 gb;
    public vm1 gc;
    public int gd;
    public TLRPC.EncryptedChat h;
    public p7 h0;
    public ab2 h1;
    public j41 h2;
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
    public kq1 i1;
    public t96 i2;
    public ImageView i3;
    public boolean i4;
    public final SparseIntArray i5;
    public boolean i6;
    public final Paint i7;
    public String i8;
    public m8 i9;
    public boolean ia;
    public final zp1 ib;
    public hd ic;
    public boolean id;
    public r7 j0;
    public q59 j1;
    public ImageView j2;
    public hn j3;
    public String j4;
    public final SparseIntArray j5;
    public boolean j6;
    public final ColorMatrix j7;
    public Integer j8;
    public boolean j9;
    public boolean ja;
    public final eq1 jb;
    public int jc;
    public long jd;
    public r7 k0;
    public e51 k1;
    public yo0 k2;
    public hn k3;
    public byte[] k4;
    public boolean k5;
    public boolean k6;
    public final x67 k7;
    public byte[] k8;
    public int k9;
    public boolean ka;
    public final xq1 kb;
    public int kc;
    public TLRPC.TL_messages_discussionMessage kd;
    public r7 l0;
    public xnc l1;
    public TextView l2;
    public hn l3;
    public String l4;
    public boolean l5;
    public long l6;
    public final y67 l7;
    public int l8;
    public int l9;
    public a77 la;
    public final zu1 lb;
    public boolean lc;
    public TLRPC.messages_Messages ld;
    public r7 m0;
    public cu1 m1;
    public ur1 m2;
    public rr1 m3;
    public z77 m4;
    public boolean m5;
    public Long m6;
    public long m7;
    public int m8;
    public a8[] m9;
    public float ma;
    public final vm1 mb;
    public boolean mc;
    public boolean md;
    public boolean n;
    public n5c n0;
    public i92 n1;
    public FrameLayout n2;
    public qr1 n3;
    public z77 n4;
    public boolean n5;
    public int n6;
    public int n7;
    public yy n8;
    public a8 n9;
    public float na;
    public final vm1 nb;
    public boolean nc;
    public fv1 nd;
    public p7 o0;
    public final ArrayList o1;
    public ur1 o2;
    public rl1 o3;
    public boolean o4;
    public boolean o5;
    public final SparseArray[] o6;
    public int o7;
    public String o8;
    public final yr1 o9;
    public de2 oa;
    public boolean ob;
    public int oc;
    public yu1 od;
    public r7 p0;
    public er1 p1;
    public FrameLayout p2;
    public short p3;
    public ArrayList p4;
    public boolean p5;
    public final SparseArray[] p6;
    public final Matrix p7;
    public yd2 p8;
    public yt1 p9;
    public Animator pa;
    public boolean pb;
    public int pc;
    public h0b pd;
    public q6 q0;
    public hn q1;
    public TextView q2;
    public r q3;
    public z77 q4;
    public long q5;
    public final SparseArray[] q6;
    public LinearGradient q7;
    public boolean q8;
    public gs1 q9;
    public boolean qa;
    public long qb;
    public int qc;
    public boolean qd;
    public long r;
    public boolean r0;
    public bo1 r1;
    public rm4 r2;
    public View r3;
    public TLRPC.TL_forumTopic r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public boolean r8;
    public int r9;
    public boolean ra;
    public g00 rb;
    public CharacterStyle rc;
    public boolean rd;
    public final HashMap s;
    public RadialProgressView s0;
    public zjb s1;
    public w7b s2;
    public boolean s3;
    public long s4;
    public boolean s5;
    public int s6;
    public int s7;
    public TLRPC.ChatFull s8;
    public int s9;
    public ov1 sa;
    public boolean sb;
    public String sc;
    public float sd;
    public p7 t0;
    public p7 t1;
    public kj5 t2;
    public boolean t3;
    public int t4;
    public boolean t5;
    public int t6;
    public final Paint t7;
    public TLRPC.UserFull t8;
    public int t9;
    public float ta;
    public boolean tb;
    public x01 tc;
    public float td;
    public p7 u0;
    public p7 u1;
    public kj5 u2;
    public boolean u3;
    public TLRPC.Chat u4;
    public z77 u5;
    public int u6;
    public final Matrix u7;
    public ix8 u8;
    public boolean u9;
    public AnimatorSet ua;
    public boolean ub;
    public boolean uc;
    public final qm0 ud;
    public p7 v0;
    public p7 v1;
    public kj5 v2;
    public AnimatorSet v3;
    public boolean v4;
    public z77 v5;
    public int v6;
    public LinearGradient v7;
    public zw8 v8;
    public boolean v9;
    public final is1 va;
    public z77 vb;
    public yy vc;
    public final qm0 vd;
    public final ay w;
    public p7 w0;
    public p7 w1;
    public boolean w2;
    public ValueAnimator w3;
    public boolean w4;
    public u77 w5;
    public int w6;
    public boolean w7;
    public final fl6 w8;
    public du1 w9;
    public w59 wa;
    public boolean wb;
    public boolean wc;
    public final qm0 wd;
    public yq1 x;
    public ClippingImageView x0;
    public rd2 x1;
    public kj5 x2;
    public float x3;
    public boolean x4;
    public d87 x5;
    public int x6;
    public boolean x7;
    public String x8;
    public View x9;
    public ze2 xa;
    public boolean xb;
    public boolean xc;
    public final qm0 xd;
    public yq1 y;
    public hsb y0;
    public j02 y1;
    public boolean y2;
    public boolean y3;
    public boolean y4;
    public la7 y5;
    public int y6;
    public byte y7;
    public long y8;
    public boolean y9;
    public b3a ya;
    public int yb;
    public final RectF yc;
    public final qm0 yd;
    public xl6 z0;
    public boolean z1;
    public kj5 z2;
    public boolean z3;
    public boolean z4;
    public z77 z5;
    public final ArrayList z6;
    public boolean z7;
    public String z8;
    public boolean z9;
    public boolean za;
    public int zb;
    public hd zc;
    public final qm0 zd;

    public ov1(Bundle bundle) {
        super(bundle);
        wl0 wl0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new ay(this, new vm1(this, (byte) 4), (byte) 1);
        hd9 hd9Var = new hd9(0, false);
        this.F = hd9Var;
        hd9 hd9Var2 = new hd9(0, false);
        this.G = hd9Var2;
        this.Y = new o0d();
        this.K0 = zsb.Ji;
        this.T0 = -1;
        this.U0 = Collections.newSetFromMap(new WeakHashMap());
        this.V0 = Collections.newSetFromMap(new WeakHashMap());
        this.o1 = new ArrayList();
        this.Q2 = new ne0[2];
        this.R2 = new nv1[2];
        this.S2 = new ara[2];
        this.T2 = new cv1[2];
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
        this.L6 = new fl6();
        this.M6 = new ArrayList();
        this.N6 = new SparseArray();
        this.O6 = new fl6();
        this.P6 = new fl6();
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
        this.k7 = new x67();
        this.l7 = new y67(0, false, false, new fd(this, (byte) 2));
        this.p7 = new Matrix();
        Paint paint = new Paint(1);
        this.t7 = paint;
        this.u7 = new Matrix();
        this.F7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(1.0f));
        this.Q7 = Integer.MAX_VALUE;
        this.R7 = -1;
        this.Z7 = true;
        this.e8 = Integer.MAX_VALUE;
        this.l8 = -1;
        this.m8 = -10000;
        this.w8 = new fl6();
        this.Q8 = new vm1(this, (byte) 9);
        c25 c25Var = new c25();
        this.R8 = c25Var;
        this.S8 = new wl0(c25Var, c25Var, c25Var);
        this.Y8 = new Paint(1);
        this.Z8 = 0.0f;
        this.c9 = 1.0f;
        this.d9 = 0.0f;
        this.j9 = true;
        this.o9 = new yr1(this);
        this.M9 = true;
        this.va = new is1(this, (byte) 0);
        this.Fa = new id2(this);
        this.La = new os0(this, (byte) 2);
        this.Ma = new qs1(this);
        this.Oa = -1;
        this.fb = new ht1(this);
        this.gb = new nt1(this);
        this.ib = new zp1(this);
        this.jb = new eq1(this);
        this.kb = new xq1(this);
        this.lb = new zu1(this);
        this.mb = new vm1(this, (byte) 14);
        this.nb = new vm1(this, (byte) 17);
        this.zb = Integer.MIN_VALUE;
        this.Zb = new int[2];
        this.yc = new RectF();
        this.Bc = new vm1(this, (byte) 18);
        this.Ic = new ni2((byte) 11);
        this.Jc = new Object();
        this.cd = false;
        q53 q53Var = q53.h;
        this.ud = new qm0(0, this, q53Var, 320L, false);
        this.vd = new qm0(1, this, q53Var, 520L, false);
        this.wd = new qm0(2, this, q53Var, 520L, false);
        this.xd = new qm0(3, this, q53Var, 320L, false);
        this.yd = new qm0(4, this, q53Var, 320L, false);
        this.zd = new qm0(5, this, q53Var, 320L, false);
        this.Ad = new qm0(6, this, q53Var, 320L, false);
        this.Bd = new mqf(new vm1(this, (byte) 21));
        this.Dd = new Rect();
        ?? obj = new Object();
        this.N = obj;
        if (Build.VERSION.SDK_INT >= 31 && sja.f()) {
            as3 as3Var = new as3(false);
            this.H = as3Var;
            this.I = Math.max(0, gl.M(48.0f) - Math.min(gl.n, gl.m));
            g25 g25Var = new g25(obj);
            this.K = g25Var;
            g25Var.d = as3Var;
            g25Var.e = -3;
            g25Var.f = obj;
            wl0 wl0Var2 = new wl0(g25Var, g25Var, g25Var);
            this.M = wl0Var2;
            wl0Var2.k = true;
            if (mb6.e(262144)) {
                g25 g25Var2 = new g25(obj);
                this.J = g25Var2;
                g25Var2.d = as3Var;
                g25Var2.e = -2;
                g25Var2.f = obj;
                wl0Var = new wl0(g25Var2, g25Var2, g25Var2);
                this.L = wl0Var;
                wl0Var.k = true;
            } else {
                this.J = null;
                wl0Var = this.M;
                this.L = wl0Var;
            }
        } else {
            this.H = null;
            this.I = 0;
            this.J = null;
            this.K = null;
            wl0Var = new wl0(obj, obj, obj);
            this.L = wl0Var;
            this.M = new wl0(obj, obj, obj);
        }
        wl0 wl0Var3 = new wl0(obj, obj, obj);
        this.O = wl0Var3;
        wl0Var3.g = hd9Var;
        wl0Var.g = hd9Var;
        this.M.g = hd9Var;
        this.S8.g = new hd9(0, false);
        this.O.f = hd9Var2;
        this.L.f = hd9Var2;
        this.M.f = hd9Var2;
        this.S8.f = hd9Var2;
    }

    public static a B3(ov1 ov1Var) {
        return ov1Var.actionBar;
    }

    public static a C3(ov1 ov1Var) {
        return ov1Var.actionBar;
    }

    public static void D6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, ue6.M0(2131746159, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, ue6.M0(2131744911, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new zcc(gl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ue6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new zcc(gl.o1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ue6.M0(2131748096, null));
            spannableStringBuilder3.setSpan(new zcc(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || gl.X0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(ue6.M0(2131744082, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new srb(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(ue6.M0(2131743536, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new srb(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, ue6.M0(2131751701, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, ue6.M0(2131750542, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, ue6.M0(2131746056, null));
    }

    public static int J3(ov1 ov1Var) {
        return ov1Var.currentAccount;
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
            jca jcaVar = (jca) arrayList.get(i);
            String str = jcaVar.c;
            if (str == null) {
                if (jcaVar.a != null) {
                    try {
                        File r0 = gl.r0("", z);
                        InputStream openInputStream = org.telegram.messenger.a.b.getContentResolver().openInputStream(jcaVar.a);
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
                        zd4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair O0 = gl.O0(str2);
                rr6 rr6Var = new rr6(0, str2, ((Integer) O0.first).intValue(), jcaVar.o, 0, 0);
                rr6Var.m(O0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    rr6Var.a = charSequence;
                }
                arrayList2.add(rr6Var);
            }
        }
        return arrayList2;
    }

    public static CharSequence V6(z77 z77Var, u77 u77Var, int[] iArr) {
        if (z77Var != null) {
            String E1 = fg7.s1(z77Var.K1).E1(z77Var.k.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                return E1;
            }
            if (z77Var.S4() && !u7c.o(z77Var)) {
                return z77Var.i2();
            }
            CharSequence charSequence = z77Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (u77Var != null) {
                ArrayList arrayList = u77Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    z77 z77Var2 = (z77) arrayList.get(i);
                    CharSequence charSequence3 = z77Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = z77Var2.e1();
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

    public static SpannableStringBuilder X6(long j, z77 z77Var, boolean z) {
        TLRPC.Chat M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long Z0 = z77Var.Z0();
            int i = z77Var.K1;
            if (j != Z0) {
                int i2 = (Z0 > 0L ? 1 : (Z0 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(Z0));
                    if (X1 != null) {
                        spannableStringBuilder.append((CharSequence) pw2.m(0, X1.first_name, X1.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (M0 = fg7.s1(i).M0(Long.valueOf(-Z0))) != null) {
                    spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                }
            }
        }
        String E1 = fg7.s1(z77Var.K1).E1(z77Var.k.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            spannableStringBuilder.append((CharSequence) E1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = z77Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(z77Var.v);
        return spannableStringBuilder;
    }

    public static FrameLayout Y5(Activity activity, vsb vsbVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(gl.M(48.0f));
        frameLayout.setPadding(gl.M(14.0f), gl.M(4.0f), gl.M(14.0f), gl.M(4.0f));
        wb wbVar = new wb(activity, (byte) 17);
        int i2 = 3;
        wbVar.setMaxLines(3);
        wbVar.setGravity(3);
        wbVar.setEllipsize(TextUtils.TruncateAt.END);
        xtb.X(wbVar, zsb.E8, vsbVar);
        wbVar.setTextSize(1, i);
        wbVar.setMaxWidth(gl.M(170.0f));
        wbVar.setText(charSequence);
        if (ue6.a0) {
            i2 = 5;
        }
        frameLayout.addView(wbVar, rxe.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static ov1 ea(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new ov1(bundle);
    }

    public static ov1 fa(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ov1(bundle);
    }

    public static a z3(ov1 ov1Var) {
        return ov1Var.actionBar;
    }

    public final void A4() {
        if (getParentLayout() == null) {
            return;
        }
        pd0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.l6, this.Ua, this.Ta);
    }

    public final void A5() {
        int i;
        float f = this.Ad.e;
        vh5 vh5Var = this.I1;
        int i2 = 8;
        if (vh5Var != null) {
            vh5Var.setAlpha(f);
            vh5 vh5Var2 = this.I1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            vh5Var2.setVisibility(i);
        }
        eu euVar = this.a4;
        if (euVar != null) {
            float f2 = 1.0f - f;
            euVar.setAlpha(f2);
            eu euVar2 = this.a4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            euVar2.setVisibility(i2);
        }
    }

    public final void A6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        z77 z77Var = this.H5;
        if (z77Var != null && (message = z77Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final void A7() {
        fv3 editField;
        a aVar = this.actionBar;
        if (aVar != null) {
            if (aVar.C()) {
                this.Bd.s(5, false, true);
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
        as1 as1Var = this.a0;
        if (as1Var != null && (editField = as1Var.getEditField()) != null) {
            if (this.a0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        du1 du1Var = this.w9;
        if (du1Var != null) {
            du1Var.e(true);
            SparseArray sparseArray = this.w9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        gt1 gt1Var = this.G9;
        if (gt1Var != null) {
            gl.r(gt1Var.I);
            gt1Var.a();
        }
        as1 as1Var2 = this.a0;
        if (as1Var2 != null) {
            as1Var2.b0 = false;
        }
        this.H9 = false;
        if (this.Qb != null) {
            I7();
        }
    }

    public final void A8(int i) {
        this.actionBar.setSubtitle(ue6.G(i, "messages", new Object[0]));
    }

    public final void A9(CharSequence charSequence, fg7 fg7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        idc[] idcVarArr;
        if (this.X5 != 0) {
            getConnectionsManager().cancelRequest(this.X5, true);
            this.X5 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = gl.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (idcVarArr = (idc[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), idc.class)) != null && idcVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (idc idcVar : idcVarArr) {
                    arrayList.add(idcVar.getURL());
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
            zd4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                gl.d3(new un1(this, (byte) 5));
                return;
            }
        }
        if (arrayList == null) {
            gl.d3(new un1(this, (byte) 4));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && fg7Var.z2 == 2) {
            gl.d3(new um1(this, fg7Var, charSequence, z));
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
            do1 do1Var = new do1(this, i2, getwebpagepreview, (byte) 0);
            HashMap hashMap = this.fc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.fc = hashMap;
            }
            TLRPC.WebPage webPage2 = (TLRPC.WebPage) hashMap.get(getwebpagepreview.message);
            if (webPage2 != null) {
                do1Var.a(Boolean.TRUE, webPage2);
                return;
            }
            p pVar = new p(this, getwebpagepreview, do1Var, (byte) 6);
            if (this.X5 != 0) {
                getConnectionsManager().cancelRequest(this.X5, true);
            }
            this.X5 = getConnectionsManager().sendRequestTyped(getwebpagepreview, new hc((byte) 0), new tf2(this, pVar, (byte) 6));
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
        kj5 kj5Var = this.K1;
        if (kj5Var != null && kj5Var.W) {
            kj5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        kj5 kj5Var2 = this.L1;
        if (kj5Var2 != null && kj5Var2.W) {
            kj5Var2.f(true);
            z = true;
        }
        if (z) {
            gl.e3(new vl1(this, str, (byte) 1), 200L);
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
            bs2 bs2Var = this.f0;
            if (bs2Var != null) {
                bs2Var.b(false);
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
            ld(0, 0, -1);
            Nc(false);
        }
        if ((this.s4 == 0 || this.x4 || (i = this.g4) == 3 || i == 8) && !lgc.B(this.f)) {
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
        nv6 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.I3 = str2;
        mediaDataController.a2(str2, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, !TextUtils.isEmpty(str), this.F3);
        ed(0, true);
    }

    public final void Ab(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (q5()) {
            if (!TextUtils.isEmpty(str)) {
                ica b = ica.b(str, this.l6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = W6();
                b.O = j;
                b.L = z2;
                b.Q = 0L;
                b.R = i7();
                b.T = this.y5;
                kca.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ica g = ica.g((TLRPC.User) obj, this.l6, null, null, null, null, z, i, 0);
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

    public final void Ac(z77 z77Var, boolean z) {
        TL_iv.RichMessage richMessage;
        if (z77Var != null && getParentActivity() != null) {
            ze2 ze2Var = this.xa;
            if (ze2Var != null && ze2Var.d()) {
                this.xa.setHiddenByScroll(true);
            }
            if (this.k0 != null) {
                a aVar = this.actionBar;
                if (aVar.o0) {
                    aVar.r(true);
                    this.a0.P1();
                }
            }
            TLRPC.Message message = z77Var.k;
            if (message != null && (richMessage = message.rich_message) != null) {
                nl9 nl9Var = new nl9(richMessage);
                nl9Var.K = this;
                nl9Var.r = z77Var;
                presentFragment(nl9Var);
                return;
            }
            this.X1.getAdapter().g0 = false;
            this.a0.setVisibility(0);
            Zb(true, null, z77Var, null, null, true, 0, null, false, 0L, null, true);
            Nc(false);
            if (!z) {
                Y4();
            } else {
                this.y5 = la7.b(z77Var.k.suggested_post);
            }
            this.a0.G1(false, false, true);
            ed(0, true);
            Ed(false);
            if (!z && !z77Var.r1 && !z77.a4(z77Var.k) && this.g4 != 9) {
                TLRPC.TL_messages_getMessageEditData tL_messages_getMessageEditData = new TLRPC.TL_messages_getMessageEditData();
                tL_messages_getMessageEditData.peer = getMessagesController().j1(this.l6);
                tL_messages_getMessageEditData.id = z77Var.e1();
                this.G5 = getConnectionsManager().sendRequest(tL_messages_getMessageEditData, new mn1(this, (byte) 1));
                return;
            }
            as1 as1Var = this.a0;
            qx1 qx1Var = as1Var.u2;
            if (qx1Var != null) {
                qx1Var.setEnabled(true);
                as1Var.u2.h(false);
            }
        }
    }

    public final void Ad() {
        er1 er1Var;
        er1 er1Var2;
        if (lgc.w(this.f) && (er1Var2 = this.p1) != null) {
            er1Var2.getAvatarImageView().setVisibility(0);
            this.p1.b();
        } else if (this.r4 != null && (er1Var = this.p1) != null) {
            er1Var.getAvatarImageView().setVisibility(0);
            qq4.q(this.p1.getAvatarImageView(), this.r4, true, true, this.Da);
        }
    }

    public final void B4(z77 z77Var, boolean z) {
        C4(z77Var, z, true);
    }

    public final void B5() {
        if (this.m1 == null) {
            return;
        }
        this.sd = J4(false);
        this.td = J4(true);
        this.U.setInputBubbleHeight(this.sd);
        cd();
        Mc();
        x5();
        u5();
        z5();
        y5();
    }

    public final n5c B6() {
        long c;
        boolean z;
        if (this.n0 == null && getParentActivity() != null && this.m1 != null) {
            n5c n5cVar = new n5c(getParentActivity(), this.currentAccount, a(), this.Da, new ps1(this));
            this.n0 = n5cVar;
            this.m1.addView(n5cVar, rxe.c(-1.0f, -1));
        }
        n5c n5cVar2 = this.n0;
        if (n5cVar2 != null) {
            if (b8()) {
                c = d7();
            } else {
                c = c();
            }
            n5cVar2.setCurrentTopic(c);
            n5c n5cVar3 = this.n0;
            if (this.j0 != null) {
                z = true;
            } else {
                z = false;
            }
            n5cVar3.setMenuAvailable(z);
        }
        return this.n0;
    }

    public final void B7() {
        if (getUserConfig().p()) {
            p31.b0(this).c(ue6.M0(2131754481, null)).j();
            getMessagesController().n0(true);
            Za(this.v5);
            bb(this.v5);
            return;
        }
        showDialog(new kp8((e) this, 3, true));
    }

    public final void B8(int i) {
        if (i != 0) {
            gl.d3(new im1(this, i, (byte) 7));
        } else {
            this.actionBar.setSubtitle(ue6.M0(2131747915, null));
        }
    }

    public final void B9(int i, z77 z77Var) {
        if (i == 1) {
            TLRPC.TL_contacts_acceptContact tL_contacts_acceptContact = new TLRPC.TL_contacts_acceptContact();
            tL_contacts_acceptContact.id = getMessagesController().q1(this.f);
            getConnectionsManager().sendRequest(tL_contacts_acceptContact, new mn1(this, (byte) 2));
            return;
        }
        ica g = ica.g(getUserConfig().f(), this.l6, z77Var, this.m4, null, null, true, 0, 0);
        g.K = W6();
        kca.B(this.currentAccount).q0(g);
        if (this.g4 == 0) {
            ca(false);
        }
        C7(false);
    }

    public final void Ba(TLRPC.User user) {
        boolean z;
        kj5 kj5Var = this.K1;
        if (kj5Var != null && kj5Var.W) {
            kj5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        kj5 kj5Var2 = this.L1;
        if (kj5Var2 != null && kj5Var2.W) {
            kj5Var2.f(true);
            z = true;
        }
        if (z) {
            gl.e3(new ko1(this, user, (byte) 1), 200L);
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
            bs2 bs2Var = this.f0;
            if (bs2Var != null) {
                bs2Var.b(false);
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
            ld(0, 0, -1);
            Nc(false);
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
        ed(0, true);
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
                rr6 rr6Var = (rr6) obj;
                ?? obj2 = new Object();
                if (!rr6Var.b && (str2 = rr6Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = rr6Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = rr6Var.c;
                obj2.f = rr6Var.g;
                obj2.p = rr6Var.d();
                obj2.o = rr6Var.b;
                obj2.q = rr6Var.i();
                obj2.z = rr6Var.m;
                obj2.A = rr6Var.P;
                CharSequence charSequence = rr6Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = rr6Var.n;
                obj2.j = rr6Var.r;
                obj2.h = rr6Var.x;
                obj2.k = rr6Var.s;
                obj2.r = rr6Var.L;
                obj2.x = rr6Var.c();
                arrayList2.add(obj2);
                rr6Var.e();
            }
            E6(((jca) arrayList2.get(0)).d, ((jca) arrayList2.get(0)).i);
            kca.W(getAccountInstance(), arrayList2, this.l6, this.F5, this.m4, null, this.D5, z2, true, null, null, z, i, 0, ((jca) arrayList2.get(0)).t, null, W6(), 0L, false, 0L, i7(), this.y5, null, false);
            D4();
            as1 as1Var = this.a0;
            if (as1Var != null) {
                as1Var.setFieldText("");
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
            kd(true);
        }
    }

    public final void Bc() {
        rl4 rl4Var = this.L9;
        if (rl4Var != null && !rl4Var.c) {
            rl4Var.c(false);
            try {
                this.L9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Bd() {
        boolean z;
        int i;
        float f;
        a aVar;
        if (this.m0 == null) {
            return;
        }
        int i2 = 0;
        if (j8() && !this.r0 && ((aVar = this.actionBar) == null || !aVar.C())) {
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
                i2 = gl.M(48.0f);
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
        sd();
    }

    @Override
    public final sra C() {
        return this.m1;
    }

    public final void C4(defpackage.z77 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.C4(z77, boolean, boolean):void");
    }

    public final void C5() {
        int i;
        ov1 ov1Var = this.Ca;
        if (ov1Var != null) {
            ov1Var.C5();
        }
        int M = gl.M(2.0f) + a.getCurrentActionBarHeight() + gl.m + ((int) r7(gl.M(7.0f)));
        ms1 ms1Var = this.D1;
        if (ms1Var != null) {
            i = gl.M(ms1Var.F * 35.0f);
        } else {
            i = 0;
        }
        int M2 = gl.M(T6() * 43.0f) + M + i;
        int M3 = gl.M(60.0f) + ((int) this.w.d());
        eu euVar = this.a4;
        if (euVar != null) {
            euVar.setPadding(0, M2, 0, M3);
        }
        vh5 vh5Var = this.I1;
        if (vh5Var != null) {
            vh5Var.e.setPadding(0, M2, 0, M3);
            vh5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        yc ycVar = this.Z3;
        if (ycVar != null) {
            xz1 xz1Var = (xz1) ycVar.b;
            xz1Var.setFadeZoneTop(M2);
            xz1Var.setFadeZoneBottom(M3);
        }
        rm4 rm4Var = this.r2;
        if (rm4Var != null) {
            rm4Var.setTranslationY(M2);
        }
        w7b w7bVar = this.s2;
        if (w7bVar != null) {
            w7bVar.a.setTranslationY(((M2 - M3) / 2.0f) + gl.M(32.0f));
        }
    }

    public final void C6() {
        b87 b87Var;
        la7 la7Var = this.y5;
        if (la7Var != null) {
            dc(la7Var);
            return;
        }
        TLRPC.WebPage webPage = this.Y5;
        if (webPage != null) {
            ec(true, webPage, false);
            return;
        }
        dv1 dv1Var = this.D5;
        z77 z77Var = this.F5;
        if (dv1Var != null) {
            cc(z77Var, dv1Var);
        } else if (z77Var != null && z77Var != this.m4) {
            bc(z77Var);
        } else {
            d87 d87Var = this.x5;
            if (d87Var != null && (b87Var = d87Var.b) != null) {
                ac(b87Var.e);
                return;
            }
            z77 z77Var2 = this.H5;
            if (z77Var2 != null) {
                Zb(true, null, z77Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                ec(false, null, true);
            }
        }
    }

    public final void C7(boolean z) {
        Zb(false, null, null, null, null, true, 0, null, false, 0L, null, z);
    }

    public final void C8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                tL_messages_getHistory.peer = getMessagesController().j1(this.l6);
                tL_messages_getHistory.offset_date = this.O7 + 86400;
                tL_messages_getHistory.limit = 1;
                getConnectionsManager().sendRequest(tL_messages_getHistory, new pl(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(ue6.M0(2131747915, null));
        }
    }

    public final void C9() {
        this.Aa = null;
        this.A0.setOnInterceptTouchListener(null);
        Hb(this.m1, true);
        dg2.e(this.currentAccount).a.clear();
    }

    public final void Ca(hx5 hx5Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) hx5Var.F;
        rd2 rd2Var = new rd2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new t07(this, hx5Var, (byte) 13), getResourceProvider());
        rd2Var.e(this.l6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(rd2Var.f);
        hx5Var.y0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final xf2 Cb(z77 z77Var) {
        if (z77Var != null && !z77Var.N3() && z77Var.k4() && z77Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(z77Var.e1(), this.l6);
            z77Var.I0 = true;
            if (z77Var.O3() || (!z77Var.f4() && !z77Var.R4())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(z77Var);
                Zc(arrayList, true);
            }
            return new xf2(this, T, z77Var, (byte) 14);
        }
        return null;
    }

    public final void Cc() {
        long j;
        yy yyVar = this.n8;
        if (yyVar != null) {
            gl.r(yyVar);
        }
        yy yyVar2 = new yy(this, (byte) 5);
        this.n8 = yyVar2;
        if (this.i8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        gl.e3(yyVar2, j);
    }

    public final void Cd() {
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
    public final void D(float f, int i) {
        if (i == 2 && f == 0.0f) {
            jl8 jl8Var = this.Cd;
            if (jl8Var != null) {
                this.m1.removeView(jl8Var);
                this.Cd = null;
            }
            as1 as1Var = this.a0;
            if (as1Var != null) {
                as1Var.o1();
            }
        }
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
            as1 as1Var = this.a0;
            if (as1Var != null) {
                as1Var.Y1(null, null, null);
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
        this.y1.setTranslationX((1.0f - f) * gl.M(80.0f));
        this.y1.setAlpha(f);
        j02 j02Var = this.y1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        j02Var.setVisibility(i);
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
                    this.v3.addListener(new nq1(this, (byte) 5));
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

    public final pd2 D8(Context context) {
        rd2 rd2Var = new rd2(context, this.currentAccount, this.j0.getPopupLayout().getSwipeBack(), false, new gr1(this), getResourceProvider());
        this.x1 = rd2Var;
        rd2Var.e(this.l6, c(), null);
        return this.x1.f;
    }

    public final void D9() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = fg7.s1(this.currentAccount).X3;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = r11.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    sl1 sl1Var = new sl1(this, (byte) 10);
                    sl1 sl1Var2 = new sl1(this, (byte) 11);
                    Pattern pattern = ij.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String w2 = gl.w2(null, 2131624038);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new xi((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(glb.e(gl.M(320.0f), gl.M(127.17949f), w2)));
                    frameLayout.addView(view, rxe.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.W = frameLayout;
                    hdVar.P0 = 0.3974359f;
                    hdVar.S = ue6.M0(2131749327, null);
                    hdVar.U = gl.T2(ue6.M0(2131749328, null));
                    alertDialog$Builder.j(ue6.M0(2131749329, null), sl1Var);
                    alertDialog$Builder.g(ue6.M0(2131752562, null), sl1Var2);
                    showDialog(hdVar);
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
                showDialog(new aq2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new ov1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.p1.e(true, false);
                return;
            }
            e e0 = cs0.e0(this.currentAccount, j);
            if (e0 != null) {
                presentFragment(e0);
                return;
            }
            Bundle k = rw6.k(j, "user_id");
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

    public final tm1 Db(z77 z77Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (z77Var != null && !z77Var.N3() && z77Var.k4()) {
            TLRPC.Message message = z77Var.k;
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
                        getMessagesController().x3(this.l6, i2, z77Var.k.random_id);
                        return null;
                    }
                    getMessagesController().y3(this.l6, z77Var.e1(), null, i2, 0L, z2);
                    return null;
                }
                return new tm1(this, z77Var, (byte) 7);
            }
        }
        return null;
    }

    public final void Dc(int i) {
        int i2;
        boolean z;
        if (!this.ob && (i2 = i - this.D0.K) >= 0) {
            ArrayList arrayList = this.M6;
            if (i2 < arrayList.size()) {
                z77 z77Var = (z77) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.o6;
                if (sparseArrayArr[0].get(z77Var.e1(), null) == null && sparseArrayArr[1].get(z77Var.e1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (z77) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (z77) sparseArrayArr[1].valueAt(i4));
                }
                qb9 qb9Var = this.A0;
                ?? obj = new Object();
                obj.d = this;
                obj.b = z;
                obj.c = sparseArray;
                if (!qb9Var.c2) {
                    qb9Var.l2 = new int[2];
                    qb9Var.u1(qb9Var, true);
                    qb9Var.g2 = obj;
                    qb9Var.c2 = true;
                    qb9Var.f2 = i;
                    qb9Var.e2 = i;
                }
            }
        }
    }

    public final void Dd(qhc qhcVar) {
        int i;
        int i2;
        jr1 jr1Var = this.A0;
        if (jr1Var != null) {
            if (!this.R4 && this.c8 != null) {
                int childCount = jr1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i3);
                    if (childAt instanceof yc2) {
                        z77 messageObject = ((yc2) childAt).getMessageObject();
                        z77 z77Var = this.c8;
                        if (messageObject == z77Var) {
                            ArrayList arrayList = this.M6;
                            if (arrayList.indexOf(z77Var) >= 0) {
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
            as1 as1Var = this.a0;
            if (as1Var != null) {
                as1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.A0.getChildAt(i4);
                if (childAt2 instanceof yc2) {
                    yc2 yc2Var = (yc2) childAt2;
                    z77 messageObject2 = yc2Var.getMessageObject();
                    if (((Boolean) qhcVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        yc2Var.z3(messageObject2, yc2Var.getCurrentMessagesGroup(), yc2Var.K2(), yc2Var.L2(), yc2Var.C2(), yc2Var.G2());
                        xt1 xt1Var = this.D0;
                        this.A0.getClass();
                        xt1Var.L(RecyclerView.S(yc2Var));
                    }
                }
            }
            if (i != -1) {
                this.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final List E() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (ae2.T(this.e)) {
            arrayList.add(new bn4(ue6.M0(2131751569, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = ue6.M0(2131751566, null);
                } else {
                    M0 = ue6.M0(2131751567, null);
                }
            } else {
                M0 = ue6.M0(2131751568, null);
            }
            arrayList.add(new bn4(ue6.a0(null, null, 2131751565, M0), new un1(this, (byte) 2)));
            arrayList.add(new bn4(ue6.M0(2131751564, null), new un1(this, (byte) 3)));
        }
        if (this.f == null) {
            arrayList.add(new bn4(ue6.M0(2131751574, null)));
            arrayList.add(new bn4(ue6.M0(2131751573, null), 0.0f, 255.0f, new pm("", (byte) 6)));
            arrayList.add(new bn4(ue6.M0(2131751572, null), 1.0f, 10.0f, new f20(this)));
        }
        return arrayList;
    }

    public final void E4(z77 z77Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
        String M0 = ue6.M0(2131689472, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(ue6.M0(2131747550, null), null);
        if (z77Var.D == 3) {
            hdVar.U = ue6.M0(2131747901, null);
        } else {
            hdVar.U = ue6.a0("NoHandleAppInstalled", null, 2131747928, z77Var.F0().mime_type);
        }
        showDialog(hdVar);
    }

    public final void E5() {
        ov1 ov1Var = this.Ca;
        if (ov1Var != null) {
            ov1Var.E5();
        }
        float f = 0.0f;
        if (!this.ob) {
            f = gl.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float r7 = r7(gl.M(7.0f)) + f;
        if (this.g2 != null) {
            r7 += s7(h6c.a);
        }
        if (this.D1 != null) {
            r7 += gl.M(35.0f) * this.D1.F;
        }
        this.Z.setFadeZoneTop((int) ((T6() * gl.M(43.0f)) + r7));
    }

    public final void E6(CharSequence charSequence, ArrayList arrayList) {
        if (this.H5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            z77 z77Var = this.H5;
            if (!isEmpty) {
                z77Var.y1 = charSequence;
                z77Var.z1 = arrayList;
            } else if (z77Var.F3()) {
                z77 z77Var2 = this.H5;
                z77Var2.y1 = "";
                z77Var2.z1 = new ArrayList();
            } else {
                as1 as1Var = this.a0;
                if (as1Var != null) {
                    this.H5.y1 = as1Var.getFieldText();
                    z77 z77Var3 = this.H5;
                    if (z77Var3.y1 == null && !TextUtils.isEmpty(z77Var3.k.message)) {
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
                    this.w3.addUpdateListener(new em1(this, (byte) 0));
                    this.w3.addListener(new nq1(this, (byte) 7));
                    this.w3.setStartDelay(this.p3);
                    this.w3.start();
                } else {
                    ValueAnimator valueAnimator = this.w3;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.w3 = null;
                    }
                    this.x3 = 0.0f;
                    Rc();
                }
                this.p3 = (short) 500;
            }
        }
    }

    public final void E8() {
        if (fg7.s1(this.currentAccount).p2(this.l6, c(), null)) {
            wd(true);
            gl.e3(new np1(this, (byte) 4), 150L);
            this.j0.U(null, null);
            if (getParentActivity() != null) {
                p31.z(this, 4, 0, this.Da).j();
                return;
            }
            return;
        }
        View view = this.t1.j;
        if (view instanceof a8) {
            ((a8) view).b();
        }
    }

    public final void E9(TLRPC.TL_game tL_game, z77 z77Var, String str, long j) {
        mc(tL_game, z77Var, str, false, j);
        SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Ea(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = kca.q(1, str);
            PhotoViewer.r0().T1(null, this, this.Da);
            ArrayList arrayList = new ArrayList();
            rr6 rr6Var = new rr6(0, str, 0, true, 0, 0);
            rr6Var.a = charSequence;
            arrayList.add(rr6Var);
            if (PhotoViewer.r0().V0()) {
                PhotoViewer.r0().A(false, false);
            }
            PhotoViewer.r0().o1(arrayList, 0, 0, false, new it1(this, q, arrayList), this);
            return;
        }
        E6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.l6;
        z77 z77Var = this.F5;
        z77 z77Var2 = this.m4;
        kca.a0(0, 0, j, 0L, 0L, i7(), accountInstance, this.D5, z77Var, z77Var2, this.H5, this.y5, W6(), null, null, str, null, null, null, null, true, false, false);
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
                    zd4.g(e, true);
                }
            }
            if (!r11.b) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(uri);
                arrayList4 = arrayList5;
            } else {
                String T0 = gl.T0(uri);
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
        kca.U(i, this.l6, 0L, 0L, 0L, getAccountInstance(), this.D5, null, this.F5, this.m4, this.H5, null, null, W6(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        C7(false);
    }

    public final void Ec() {
        gl.e0(this.A0, new ra((byte) 2, this, Q7()));
    }

    public final void Ed(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.Ed(boolean):void");
    }

    @Override
    public final boolean F() {
        return false;
    }

    public final void F4() {
        long j;
        de2 de2Var = this.oa;
        if (de2Var != null) {
            if (this.x4) {
                if (de2Var.I != null) {
                    if (getParentLayout() != null) {
                        pd0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.r4, this.l6, this.Ua, this.Ta);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.oa.I;
                    long j2 = this.l6;
                    int i = this.Ta;
                    int i2 = this.Ua;
                    if (getParentLayout() != null) {
                        pd0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.oa.a);
                    bundle.putInt("dialog_filter_id", this.oa.b);
                    bundle.putBoolean("pulled", true);
                    ov1 h = qq4.h(this, -this.l6, this.oa.I, 0, bundle);
                    h.qa = true;
                    Ld = true;
                    presentFragment(h, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = de2Var.H;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                A4();
                de2 de2Var2 = this.oa;
                TLRPC.Chat chat3 = de2Var2.H;
                long j4 = de2Var2.a0;
                int i3 = de2Var2.a;
                int i4 = de2Var2.b;
                if (getParentLayout() != null) {
                    pd0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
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
                fg7.s1(this.currentAccount).X3.edit().remove("diditem" + this.oa.a0).apply();
                ov1 ov1Var = new ov1(bundle2);
                ArrayList arrayList = this.Ub;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.Ub;
                    ov1Var.Ub = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                ov1Var.qa = true;
                Ld = true;
                presentFragment(ov1Var, true);
            }
        }
    }

    public final void F5() {
        if (this.b1 != null) {
            this.b1.setPadding(gl.M(7.0f) + ((int) ((1.0f - T6()) * (1.0f - this.yd.e) * m7())), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        }
    }

    public final void F6() {
        CharSequence charSequence;
        as1 as1Var = this.a0;
        if (as1Var != null) {
            charSequence = as1Var.getFieldText();
        } else {
            charSequence = null;
        }
        E6(charSequence, null);
    }

    public final void F7(boolean z) {
        if (!z) {
            kj5 kj5Var = this.B2;
            if (kj5Var != null) {
                kj5Var.f(true);
            }
            kj5 kj5Var2 = this.v2;
            if (kj5Var2 != null) {
                kj5Var2.f(true);
            }
            kj5 kj5Var3 = this.x2;
            if (kj5Var3 != null) {
                kj5Var3.f(true);
            }
        }
        kj5 kj5Var4 = this.A2;
        if (kj5Var4 != null) {
            kj5Var4.f(true);
        }
        kj5 kj5Var5 = this.z2;
        if (kj5Var5 != null) {
            kj5Var5.f(true);
        }
        kj5 kj5Var6 = this.I2;
        if (kj5Var6 != null) {
            kj5Var6.f(true);
        }
        kj5 kj5Var7 = this.J2;
        if (kj5Var7 != null) {
            kj5Var7.f(true);
        }
        kj5 kj5Var8 = this.C2;
        if (kj5Var8 != null) {
            kj5Var8.f(true);
        }
        kj5 kj5Var9 = this.D2;
        if (kj5Var9 != null) {
            kj5Var9.f(true);
        }
        asc ascVar = this.K2;
        if (ascVar != null) {
            ascVar.f(true);
        }
        kj5 kj5Var10 = this.Y0;
        if (kj5Var10 != null) {
            kj5Var10.f(true);
        }
        kj5 kj5Var11 = this.a1;
        if (kj5Var11 != null) {
            kj5Var11.f(true);
        }
        kj5 kj5Var12 = this.Z0;
        if (kj5Var12 != null) {
            kj5Var12.f(true);
        }
    }

    public final void F8() {
        if (this.m3.getAlpha() != 0.0f && !this.actionBar.C() && !a8()) {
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

    public final void Fb(z77 z77Var, yc2 yc2Var, int i, boolean z) {
        boolean z2;
        u77 t7 = t7(z77Var);
        boolean z3 = false;
        if (t7 != null) {
            ArrayList arrayList = t7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.o6[i].indexOfKey(((z77) arrayList.get(i2)).e1()) < 0) {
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
        yc2Var.setDrawSelectionBackground(z2);
        if (t7 == null) {
            z3 = true;
        }
        yc2Var.o3(true, z3, z);
    }

    public final void Fc(boolean z) {
        if (!getMessagesController().p2(this.l6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.l6, c(), true);
                return;
            }
            yx0 C = ij.C(this.l6, c(), this.Da, this);
            boolean W7 = W7();
            C.g0 = W7;
            C.h = W7;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.l6, c(), false);
        if (!z) {
            p31.z(this, 4, 0, this.Da).j();
        }
    }

    @Override
    public final void G(final rr6 rr6Var, final pjc pjcVar, final boolean z, final int i, final boolean z2, long j) {
        if (rr6Var == null) {
            return;
        }
        this.vd.a(false, true);
        z77 z77Var = this.H5;
        if (z77Var != null && z77Var.o5() && !ae2.z(this.currentAccount, 24, z77.B0(this.H5.k))) {
            la7 la7Var = this.y5;
            if (la7Var == null) {
                la7Var = la7.b(this.H5.k.suggested_post);
            }
            if (!f2b.R(this.currentAccount, la7Var.a)) {
                uc(la7Var);
                return;
            }
        }
        if (pjcVar != null && pjcVar.s) {
            vm1 vm1Var = new vm1(this, (byte) 16);
            this.I7 = vm1Var;
            gl.e3(vm1Var, 3000L);
        }
        E6(rr6Var.a, rr6Var.n);
        ij.Y(this.currentAccount, a(), 1, new phc() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                ov1 ov1Var = ov1.this;
                z77 z77Var2 = ov1Var.H5;
                rr6 rr6Var2 = rr6Var;
                pjc pjcVar2 = pjcVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (z77Var2 != null && z77Var2.o5()) {
                    la7 la7Var2 = ov1Var.y5;
                    if (la7Var2 == null) {
                        la7Var2 = la7.b(ov1Var.H5.k.suggested_post);
                    }
                    la7 la7Var3 = la7Var2;
                    if (rr6Var2.b) {
                        k5 accountInstance = ov1Var.getAccountInstance();
                        String str = rr6Var2.I;
                        String str2 = rr6Var2.g;
                        TLRPC.Photo photo = rr6Var2.e;
                        long j2 = ov1Var.l6;
                        z77 z77Var3 = ov1Var.H5;
                        z77 z77Var4 = ov1Var.m4;
                        dv1 dv1Var = ov1Var.D5;
                        ArrayList arrayList = rr6Var2.n;
                        int i3 = rr6Var2.x;
                        boolean z5 = rr6Var2.M;
                        CharSequence charSequence = rr6Var2.a;
                        kca.a0(i3, i2, j2, rr6Var2.y, l.longValue(), ov1Var.i7(), accountInstance, dv1Var, z77Var3, z77Var4, null, la7Var3, ov1Var.W6(), pjcVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (rr6Var2.h != null) {
                        kca.Y(ov1Var.getAccountInstance(), rr6Var2.h, rr6Var2.c, null, ov1Var.l6, ov1Var.H5, ov1Var.m4, ov1Var.D5, rr6Var2.n, rr6Var2.r, null, rr6Var2.x, null, pjcVar2, z3, i2, z4, rr6Var2.a, ov1Var.W6(), rr6Var2.y, l.longValue(), ov1Var.i7(), la7Var3);
                    } else if (rr6Var2.I != null) {
                        kca.Y(ov1Var.getAccountInstance(), rr6Var2.I, rr6Var2.c, null, ov1Var.l6, ov1Var.H5, ov1Var.m4, ov1Var.D5, rr6Var2.n, rr6Var2.r, null, rr6Var2.x, null, pjcVar2, z3, i2, z4, rr6Var2.a, ov1Var.W6(), rr6Var2.y, l.longValue(), ov1Var.i7(), la7Var3);
                    }
                } else if (rr6Var2.b) {
                    k5 accountInstance2 = ov1Var.getAccountInstance();
                    String str3 = rr6Var2.I;
                    String str4 = rr6Var2.g;
                    TLRPC.Photo photo2 = rr6Var2.e;
                    long j3 = ov1Var.l6;
                    z77 z77Var5 = ov1Var.F5;
                    z77 z77Var6 = ov1Var.m4;
                    dv1 dv1Var2 = ov1Var.D5;
                    ArrayList arrayList2 = rr6Var2.n;
                    int i4 = rr6Var2.x;
                    z77 z77Var7 = ov1Var.H5;
                    boolean z6 = rr6Var2.M;
                    CharSequence charSequence2 = rr6Var2.a;
                    kca.a0(i4, i2, j3, rr6Var2.y, l.longValue(), ov1Var.i7(), accountInstance2, dv1Var2, z77Var5, z77Var6, z77Var7, ov1Var.y5, ov1Var.W6(), pjcVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (rr6Var2.h != null) {
                    kca.Y(ov1Var.getAccountInstance(), rr6Var2.h, rr6Var2.c, null, ov1Var.l6, ov1Var.F5, ov1Var.m4, ov1Var.D5, rr6Var2.n, rr6Var2.r, null, rr6Var2.x, ov1Var.H5, pjcVar2, z3, i2, z4, rr6Var2.a, ov1Var.W6(), rr6Var2.y, l.longValue(), ov1Var.i7(), ov1Var.y5);
                } else if (rr6Var2.I != null) {
                    kca.Y(ov1Var.getAccountInstance(), rr6Var2.I, rr6Var2.c, null, ov1Var.l6, ov1Var.F5, ov1Var.m4, ov1Var.D5, rr6Var2.n, rr6Var2.r, null, rr6Var2.x, ov1Var.H5, pjcVar2, z3, i2, z4, rr6Var2.a, ov1Var.W6(), rr6Var2.y, l.longValue(), ov1Var.i7(), ov1Var.y5);
                }
                ov1Var.D4();
            }
        }, j);
    }

    public final void G4(boolean z, boolean z2) {
        long j;
        TLRPC.DraftMessage T;
        Long l;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j2;
        z77 z77Var;
        TLRPC.TL_forumTopic f;
        TLRPC.Message message2;
        z77 z77Var2;
        String str;
        int Y;
        TLRPC.SuggestedPost suggestedPost;
        long j3;
        int i;
        long j4;
        Paint.FontMetricsInt fontMetricsInt;
        gm gmVar;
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
                    if (ae2.p0(this.e)) {
                        if (this.s4 == 0 && ae2.A(this.currentAccount, this.e, 24)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                dv1 dv1Var = null;
                dv1 dv1Var2 = null;
                dv1Var = null;
                dv1Var = null;
                dv1Var = null;
                if (T7()) {
                    fl6 fl6Var = (fl6) getMediaDataController().u1.f(this.l6);
                    if (fl6Var != null && fl6Var.m() > 0) {
                        pair = new Pair(Long.valueOf(fl6Var.j(0)), fl6Var.n(0));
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
                    nv6 mediaDataController = getMediaDataController();
                    long j7 = this.l6;
                    if (this.g4 == 3) {
                        j = 0;
                    } else {
                        j = this.s4;
                    }
                    T = mediaDataController.T(j7, j);
                    l = null;
                }
                as1 as1Var = this.a0;
                if (T != null) {
                    richMessage = T.rich_message;
                } else {
                    richMessage = null;
                }
                as1Var.setRichDraftPreview(richMessage);
                iv6 U = nv6.d0(this.currentAccount).U(this.l6, c());
                if (T != null && (inputReplyTo = T.reply_to) != null && inputReplyTo.reply_to_msg_id != 0) {
                    nv6 mediaDataController2 = getMediaDataController();
                    long j8 = this.l6;
                    if (l != null) {
                        j5 = l.longValue();
                    } else {
                        j5 = this.s4;
                    }
                    fl6 fl6Var2 = (fl6) mediaDataController2.v1.f(j8);
                    if (fl6Var2 == null) {
                        message3 = null;
                    } else {
                        message3 = (TLRPC.Message) fl6Var2.f(j5);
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
                    as1 as1Var2 = this.a0;
                    as1Var2.M3 = null;
                    as1Var2.N3 = !T.no_webpage;
                    boolean isEmpty = T.entities.isEmpty();
                    ?? r11 = T.message;
                    if (!isEmpty) {
                        r11 = SpannableStringBuilder.valueOf(r11);
                        Collections.sort(T.entities, nv6.g2);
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
                                            srb srbVar = new srb(obj, 0);
                                            int i5 = messageEntity.offset;
                                            nv6.f(srbVar, i5, messageEntity.length + i5, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                            ?? obj2 = new Object();
                                            obj2.a |= 2;
                                            srb srbVar2 = new srb(obj2, 0);
                                            int i6 = messageEntity.offset;
                                            nv6.f(srbVar2, i6, messageEntity.length + i6, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                            ?? obj3 = new Object();
                                            obj3.a |= i;
                                            srb srbVar3 = new srb(obj3, 0);
                                            int i7 = messageEntity.offset;
                                            nv6.f(srbVar3, i7, messageEntity.length + i7, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                            ?? obj4 = new Object();
                                            obj4.a |= 16;
                                            srb srbVar4 = new srb(obj4, 0);
                                            int i8 = messageEntity.offset;
                                            nv6.f(srbVar4, i8, messageEntity.length + i8, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                            idc idcVar = new idc(messageEntity.url, null);
                                            int i9 = messageEntity.offset;
                                            r11.setSpan(idcVar, i9, messageEntity.length + i9, 33);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                            ?? obj5 = new Object();
                                            obj5.a |= 256;
                                            srb srbVar5 = new srb(obj5, 0);
                                            int i10 = messageEntity.offset;
                                            nv6.f(srbVar5, i10, messageEntity.length + i10, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
                                            int i11 = messageEntity.offset;
                                            e69.e(r11, i11, messageEntity.length + i11, messageEntity.collapsed);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                            try {
                                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                                            } catch (Exception e) {
                                                zd4.g(e, false);
                                                fontMetricsInt = null;
                                            }
                                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                            if (tL_messageEntityCustomEmoji.document != null) {
                                                gmVar = new gm(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                            } else {
                                                gmVar = new gm(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                            }
                                            int i12 = messageEntity.offset;
                                            r11.setSpan(gmVar, i12, messageEntity.length + i12, 33);
                                        }
                                    } else {
                                        ?? obj6 = new Object();
                                        obj6.a |= 4;
                                        srb srbVar6 = new srb(obj6, 0);
                                        int i13 = messageEntity.offset;
                                        nv6.f(srbVar6, i13, messageEntity.length + i13, r11, true);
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
                            jdc jdcVar = new jdc(String.valueOf(j4), 3, null);
                            int i14 = messageEntity.offset;
                            r11.setSpan(jdcVar, i14, messageEntity.length + i14, 33);
                            i4++;
                            i3 = i;
                            j6 = j3;
                        }
                    }
                    j2 = j6;
                    this.a0.Q1(r11, true);
                    if (getArguments().getBoolean("hasUrl", false)) {
                        this.a0.setSelection(T.message.indexOf(10) + 1);
                        gl.e3(new np1(this, (byte) 1), 700L);
                    }
                    this.a0.setEffectId(T.effect);
                    if (T != null && (suggestedPost = T.suggested_post) != null) {
                        la7 b = la7.b(suggestedPost);
                        this.y5 = b;
                        dc(b);
                    }
                    z77Var = this.F5;
                    if (z77Var != null || this.m4 == z77Var) {
                        if (message == null && ((z77Var2 = this.m4) == null || z77Var2.e1() != message.id)) {
                            z77 z77Var3 = new z77(this.currentAccount, message, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.F5 = z77Var3;
                            TLRPC.InputReplyTo inputReplyTo2 = T.reply_to;
                            if (inputReplyTo2 != null) {
                                int i15 = inputReplyTo2.flags;
                                if ((i15 & 4) != 0 || inputReplyTo2.quote_rich != null) {
                                    ArrayList<TL_iv.RichText> arrayList = inputReplyTo2.quote_rich;
                                    int i16 = -1;
                                    if (arrayList != null) {
                                        int i17 = inputReplyTo2.quote_offset;
                                        if (!arrayList.isEmpty()) {
                                            z77.B0(z77Var3.k);
                                            ?? obj7 = new Object();
                                            obj7.a = z77Var3;
                                            obj7.b = -1;
                                            obj7.c = -1;
                                            obj7.d = -1;
                                            obj7.m = true;
                                            obj7.e(i17, arrayList);
                                            dv1Var2 = obj7;
                                        }
                                        this.D5 = dv1Var2;
                                    } else {
                                        String str2 = inputReplyTo2.quote_text;
                                        if ((i15 & 16) != 0) {
                                            i16 = inputReplyTo2.quote_offset;
                                        }
                                        TLRPC.Message message4 = z77Var3.k;
                                        if (message4 != null && (str = message4.message) != null && str2 != null && (Y = z77.Y(i16, str, str2)) >= 0) {
                                            z77.B0(z77Var3.k);
                                            dv1Var = new dv1(Y, str2.length() + Y, z77Var3);
                                        }
                                        this.D5 = dv1Var;
                                    }
                                }
                            }
                            g5(false);
                            dv1 dv1Var3 = this.D5;
                            z77 z77Var4 = this.F5;
                            if (dv1Var3 != null) {
                                cc(z77Var4, dv1Var3);
                            } else {
                                bc(z77Var4);
                            }
                            Nc(false);
                            return;
                        } else if (l == null && l.longValue() != j2 && this.e != null && (f = getMessagesController().h4.f(this.e.id, l.longValue())) != null && (message2 = f.topicStartMessage) != null) {
                            z77 z77Var5 = new z77(this.currentAccount, message2, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.F5 = z77Var5;
                            z77Var5.j1 = f;
                            bc(z77Var5);
                            Nc(false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                j2 = 0;
                if (T != null) {
                    la7 b2 = la7.b(suggestedPost);
                    this.y5 = b2;
                    dc(b2);
                }
                z77Var = this.F5;
                if (z77Var != null) {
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
        ms1 ms1Var = this.D1;
        if (ms1Var != null) {
            ms1Var.setTranslationY(f);
            f += gl.M(35.0f) * this.D1.F;
        }
        xr1 xr1Var = this.E1;
        if (xr1Var != null) {
            xr1Var.setTranslationY(f);
        }
        float T6 = (T6() * gl.M(43.0f)) + f;
        l6c l6cVar = this.g2;
        h6c h6cVar = h6c.a;
        if (l6cVar != null) {
            l6cVar.setSideMenuBackgroundMarginTop((T6() * r7(gl.M(7.0f))) + T6);
            float s7 = s7(h6cVar);
            float a = sqe.a(this.yd.e);
            float T62 = T6();
            T6 += sqe.a(Math.min(xye.a(sqe.a(a), 0.0f, 1.0f), xye.a(sqe.a(T62), 0.0f, 1.0f))) * s7;
        }
        k02 k02Var = this.b1;
        if (k02Var != null) {
            k02Var.setTranslationY((T6 - gl.M(5.0f)) - (T6() * s7(h6cVar)));
        }
    }

    public final void G6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.s8 != null && !ae2.r0(chat) && !this.e.creator) {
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
        rl1 rl1Var = this.o3;
        if (rl1Var != null && rl1Var.getTag() != null) {
            this.o3.setTag(null);
            rl1 rl1Var2 = this.o3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new am1(this, rl1Var2, (byte) 1));
            ofFloat.addListener(new v5(this, rl1Var2, (byte) 7));
            ofFloat.setDuration(150L);
            this.Vb = ofFloat;
            ofFloat.start();
        }
    }

    public final void G8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        kca.B(this.currentAccount).t0(tL_document, str, this.l6, this.F5, this.m4, null, this.D5, null, z, i, 0, false, obj, W6(), 0L, i7(), this.y5);
    }

    public final void G9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.l6;
        mv1 mv1Var = this.Da;
        int i4 = ab2.M;
        yx0 yx0Var = new yx0(1, (vsb) mv1Var, (Context) parentActivity, false);
        yx0Var.I(zsb.h5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624078, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = gl.M(80.0f);
        int i5 = zsb.Fi;
        ShapeDrawable K = zsb.K(M, zsb.v0(i5, mv1Var));
        ttb M2 = xtb.M(i5);
        imageView.setBackground(K);
        xtb.j(imageView, K, M2, null, mv1Var);
        linearLayout.addView((View) imageView, rxe.t(80, 80, 1, 0, 16, 0, 16));
        boolean M3 = fg7.s1(i3).M3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        int i6 = zsb.j5;
        xtb.X(textView, i6, mv1Var);
        textView.setTextSize(1, 20.0f);
        if (M3) {
            i = 2131746757;
        } else {
            i = 2131746758;
        }
        textView.setText(ue6.M0(i, null));
        linearLayout.addView(textView, rxe.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        xtb.X(textView2, i6, mv1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = lgc.k(fg7.s1(i3).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (M3) {
            i2 = 2131746755;
        } else {
            i2 = 2131746756;
        }
        jm9.q(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, rxe.t(-1, -2, 1, 12, 9, 12, 19));
        if (!M3) {
            bp8 bp8Var = new bp8(mv1Var, parentActivity, true);
            bp8Var.setOnClickListener(new qg(yx0Var, (byte) 4));
            bp8Var.c(ue6.M0(2131746759, null), false, false);
            linearLayout.addView(bp8Var, rxe.t(-1, 48, 1, 0, 0, 0, 4));
        }
        yx0Var.N = linearLayout;
        yx0Var.show();
    }

    public final void Ga(long j, boolean z) {
        if (this.g2 != null && lgc.w(this.f)) {
            this.g2.setAllTopicsHidden(true);
        }
        this.e6.put(j, 1);
        h6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 0, new zn1(this, j, z), new io0(this, j, (byte) 2));
        this.D0.J(false);
    }

    public final void Gb(TLRPC.ChatTheme chatTheme) {
        boolean z;
        boolean z2;
        if (this.Da != null && this.Ba == null) {
            cub c = cub.c(chatTheme);
            dg2 e = dg2.e(this.currentAccount);
            e.q(this.l6, cub.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                m04 g = e.g(c);
                if (g == null) {
                    g = new m04(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.k();
                    g.m(this.currentAccount);
                }
                m04 m04Var = g;
                mv1 mv1Var = this.Da;
                TLRPC.WallPaper wallPaper = mv1Var.g;
                if (this.h6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mv1Var.q(m04Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                sl1 sl1Var = new sl1(this, (byte) 20);
                String str = c.b;
                if (c.b()) {
                    sl1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    m04 m04Var2 = (m04) e.e.get(str);
                    if (m04Var2 != null) {
                        m04Var2.k();
                        sl1Var.onComplete(m04Var2);
                    } else {
                        sl1Var.onComplete(null);
                    }
                } else {
                    e.o(new bg2(c, sl1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.l6);
            mv1 mv1Var2 = this.Da;
            m04 m04Var3 = mv1Var2.f;
            if (this.h6 != 0) {
                z = true;
            } else {
                z = false;
            }
            mv1Var2.q(m04Var3, c2, z, null, false);
        }
    }

    public final void Gc(p7 p7Var, boolean z) {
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

    public final boolean H4() {
        if (!ae2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!lgc.w(user) || !user.bot_forum_sidebar) {
                if (!lgc.w(this.f) && !ae2.a(this.e)) {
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
        z77 z77Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.N6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            fl6 fl6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= size) {
                    break;
                }
                z77 z77Var2 = (z77) sparseArray.valueAt(i3);
                if (z77Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(z77Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = z77Var2.C.k.fwd_from) != null && z77.B1(messageFwdHeader.saved_from_peer) == this.l6 && (i = z77Var2.C.k.fwd_from.channel_post) != 0 && (z77Var = (z77) this.G6[i2].get(i)) != null && (messageReplies = z77Var.k.replies) != null) {
                        messageReplies.replies++;
                        z77Var.k1 = true;
                        TLRPC.Message message = z77Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (z77.B1(z77Var.k.replies.recent_repliers.get(i4)) == z77.B1(peer)) {
                                z77Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        z77Var.k.replies.recent_repliers.add(i2, peer);
                        if (!z77Var2.N3()) {
                            z77Var.k.replies.max_id = z77Var2.e1();
                        }
                        ui7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int e1 = z77Var.e1();
                        TLRPC.MessageReplies messageReplies2 = z77Var.k.replies;
                        messagesStorage.a.c(new qg7(messagesStorage, e1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (z77Var.z2()) {
                            u77 u77Var = (u77) this.P6.f(z77Var.c1());
                            if (u77Var != null) {
                                ArrayList arrayList4 = u77Var.d;
                                if (fl6Var == null) {
                                    fl6Var = new fl6();
                                }
                                fl6Var.k(u77Var.a, u77Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((z77) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.D0 != null && (indexOf = arrayList.indexOf(z77Var)) >= 0) {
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
                if (fl6Var != null) {
                    int m = fl6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        u77 u77Var2 = (u77) fl6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((z77) m00.g(1, u77Var2.d));
                        if (indexOf2 >= 0) {
                            xt1 xt1Var = this.D0;
                            if (!xt1Var.O) {
                                xt1Var.l(indexOf2 + xt1Var.K, u77Var2.d.size());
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

    public final void H6(defpackage.z77 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.H6(z77, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final boolean H7(boolean z) {
        at1 at1Var;
        at1 at1Var2 = this.M2;
        if (at1Var2 == null || at1Var2.getTag() != null) {
            return false;
        }
        k02 k02Var = this.b1;
        if (k02Var != null && (at1Var = this.M2) != null) {
            k02Var.j(at1Var, false, z);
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
        gm gmVar;
        TLRPC.User user;
        char c;
        ds1 ds1Var;
        ds1 ds1Var2;
        if (i != 0) {
            v47 adapter = this.X1.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.X1.getAdapter().J(i2);
            int i3 = this.X1.getAdapter().Y;
            int i4 = this.X1.getAdapter().Z;
            if (this.X1.getAdapter().G != null && i2 == 1) {
                this.a0.y1(i3, i4, this.X1.getAdapter().G + "@" + ae2.K(this.e, false) + " ", false);
            } else if (this.X1.getAdapter().G != null && i2 == 0) {
                this.a0.y1(i3, i4, m00.k(new StringBuilder(), this.X1.getAdapter().G, " "), false);
            } else if (J instanceof n59) {
                if (!getUserConfig().p()) {
                    showDialog(new kp8(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                n59 n59Var = (n59) J;
                ij.X(this.currentAccount, this.l6, Math.max(1, n59Var.a()), new y0(this, n59Var, (byte) 17));
            } else {
                v77 v77Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.g4 != 0 || !p5(view)) {
                        if (view instanceof r7b) {
                            v77Var = ((r7b) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        ij.X(this.currentAccount, a(), 1, new tu0(this, tL_document, z77.U(tL_document), this.X1.getAdapter().L(i2), v77Var, (byte) 4));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.C3 && (ds1Var2 = this.g3) != null && ds1Var2.getVisibility() == 0) {
                        ub(chat, null);
                        return;
                    }
                    String K = ae2.K(chat, false);
                    if (K != null) {
                        this.a0.y1(i3, i4, rw6.o("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.C3 && (ds1Var = this.g3) != null && ds1Var.getVisibility() == 0) {
                        ub(null, user2);
                    } else if (lgc.p(user2) != null) {
                        this.a0.y1(i3, i4, "@" + lgc.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(nf4.p(lgc.k(user2, false), " "));
                        spannableString.setSpan(new jdc(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.a0.y1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof s47) {
                    if (this.X1.getAdapter().K != null && this.g4 != 1) {
                        s47 s47Var = (s47) J;
                        ica b = ica.b(s47Var.a, this.l6, this.F5, this.m4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = W6();
                        b.X = s47Var.b;
                        b.R = i7();
                        b.T = this.y5;
                        getSendMessagesHelper().q0(b);
                        this.a0.setFieldText("");
                        C7(false);
                    }
                } else if (J instanceof String) {
                    if (this.X1.getAdapter().K != null) {
                        if (this.g4 == 1) {
                            ij.I(getParentActivity(), this.l6, new t01(this, (String) J, (byte) 12), this.Da);
                            return;
                        } else if (!p5(view)) {
                            ij.X(this.currentAccount, this.l6, 1, new y0(this, (String) J, (byte) 18));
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
                                    String M0 = ue6.M0(2131745316, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    if (c == 1) {
                                        hdVar.U = ue6.M0(2131750428, null);
                                    } else {
                                        hdVar.U = ue6.M0(2131748849, null);
                                    }
                                    alertDialog$Builder.g(ue6.M0(2131747550, null), null);
                                    showDialog(hdVar);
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
                            ij.X(this.currentAccount, a(), 1, new y0(this, botInlineResult, (byte) 19));
                        }
                    }
                } else if (J instanceof TLRPC.TL_inlineBotWebView) {
                    xj1 xj1Var = new xj1(this, (TLRPC.TL_inlineBotWebView) J, (byte) 7);
                    if (this.Yb) {
                        xj1Var.run();
                    } else {
                        t2d.a(getParentActivity(), new y0(this, xj1Var, (byte) 23), null);
                    }
                } else if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = (TLRPC.TL_inlineBotSwitchPM) J;
                    sr1 sr1Var = this.X1;
                    if (sr1Var != null && (user = sr1Var.getAdapter().x0) != null) {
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
                            presentFragment(new ov1(bundle));
                        }
                    }
                } else if (J instanceof jv6) {
                    String str = ((jv6) J).a;
                    as1 as1Var = this.a0;
                    as1Var.a0();
                    as1Var.V0.d(str);
                    if (str != null) {
                        try {
                        } catch (Exception unused) {
                            this.a0.y1(i3, i4, str, true);
                        }
                        if (str.startsWith("animated_")) {
                            try {
                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                zd4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = vl.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(z77.U(e2));
                            if (e2 != null) {
                                gmVar = new gm(e2, fontMetricsInt);
                            } else {
                                gmVar = new gm(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(gmVar, 0, spannableString2.length(), 33);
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
        if (f2b.v(this.currentAccount, false).m().amount < j) {
            new y3b(getParentActivity(), getResourceProvider(), j, 13, bh3.s(a()), new un1(this, (byte) 0), a()).show();
        } else {
            new z3b(getParentActivity(), this.resourceProvider).show();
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

    public final void Hc(z77 z77Var) {
        if (z77Var == null) {
            return;
        }
        h31 h31Var = this.P3;
        if (h31Var != null) {
            h31Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.v5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(z77Var.e1()));
        int i = this.e5;
        getNotificationCenter().k(kr7.t0, Long.valueOf(this.l6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.e5 - 1), Boolean.valueOf(this.g5));
        this.P3 = p31.B(this, false, new ks6(this, arrayList2, arrayList, i, (byte) 11), new tm1(this, z77Var, (byte) 2), this.Da).j();
    }

    public final int I4(int i) {
        z77 messageObject;
        int i2;
        int height = this.A0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View Y0 = this.A0.Y0(i);
            if (Y0 == null) {
                break;
            }
            if (Y0 instanceof yc2) {
                yc2 yc2Var = (yc2) Y0;
                messageObject = yc2Var.getMessageObject();
                i2 = yc2Var.getAdditionalPaddingHeight();
            } else if (Y0 instanceof rl1) {
                messageObject = ((rl1) Y0).getMessageObject();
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

    public final void I5(boolean z) {
        boolean z2;
        Xa();
        if (this.wb) {
            this.wb = false;
            this.xb = false;
            mr1 mr1Var = this.C0;
            if (mr1Var != null) {
                mr1Var.G = true;
            }
        }
        this.M6.clear();
        this.J6.clear();
        this.K6.clear();
        this.z6.clear();
        this.P6.b();
        this.y4 = false;
        xt1 xt1Var = this.D0;
        if (xt1Var != null) {
            if (xt1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            qc(z2);
        }
        jr1 jr1Var = this.A0;
        if (jr1Var != null) {
            jr1Var.setEmptyView(null);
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
        xt1 xt1Var2 = this.D0;
        if (xt1Var2 != null && !xt1Var2.O) {
            xt1Var2.J(false);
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
            z77 z77Var = (z77) arrayList3.get(i12);
            Integer num = z77Var.a3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = z77Var.D;
                if (i16 == 0) {
                    int W5 = z77Var.W5();
                    if ((z77.n1(z77Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (z77.n1(z77Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = gl.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = W5 + i11;
                    if (z77Var.d4()) {
                        i10 = gl.M(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = gl.Z0(z);
                    } else if (i16 == 2) {
                        i10 = gl.M(72.0f);
                    } else if (i16 == 12) {
                        i10 = gl.M(71.0f);
                    } else if (i16 == 9) {
                        i10 = gl.M(100.0f);
                    } else if (i16 == 4) {
                        i10 = gl.M(114.0f);
                    } else if (i16 == 14) {
                        i10 = gl.M(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = gl.M(234.0f);
                                } else if (i16 == 5) {
                                    i10 = gl.u;
                                } else if (i16 == 19) {
                                    i6 = gl.M(30.0f) + z77Var.W5();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (gl.P1()) {
                                        min = gl.Q0() * 0.7f;
                                    } else {
                                        Point point = gl.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int M2 = gl.M(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > gl.Z0(z2)) {
                                        i17 = gl.Z0(z2);
                                    }
                                    if (M2 > gl.Z0(z2)) {
                                        M2 = gl.Z0(z2);
                                    }
                                    ArrayList arrayList8 = z77Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) z77Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = gl.M(100.0f);
                                        }
                                        if (i18 <= M2) {
                                            if (i18 < gl.M(120.0f)) {
                                                M2 = gl.M(120.0f);
                                            } else {
                                                M2 = i18;
                                            }
                                        }
                                    }
                                    i6 = gl.M(14.0f) + M2;
                                } else {
                                    i4 = i13;
                                    Point point2 = gl.q;
                                    float f2 = point2.y * 0.4f;
                                    if (gl.P1()) {
                                        i7 = gl.Q0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document F0 = z77Var.F0();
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
                                        i9 = gl.M(100.0f) + i8;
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
                                    i6 = gl.M(14.0f) + i8;
                                    z77Var.a3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                M = gl.M(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            M = gl.M(30.0f);
                        }
                        i6 = M;
                        z77Var.a3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                z77Var.a3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (z77Var.q4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (z77Var.A2()) {
                if (!hashSet.contains(Long.valueOf(z77Var.c1()))) {
                    hashSet.add(Long.valueOf(z77Var.c1()));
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
            z77 z77Var2 = (z77) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (z77Var2.A2()) {
                if (!hashSet.contains(Long.valueOf(z77Var2.c1()))) {
                    hashSet.add(Long.valueOf(z77Var2.c1()));
                }
                if (z77Var2.q4() && !z77Var2.A2() && z77Var2 != this.c8) {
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
                        if (Math.abs(i24 - indexOf) > this.Cc + 1 && Math.abs(i25 - i3) > this.Cc + 1 && Math.abs(i26 - (i15 + i30)) > gl.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Cc + 1 && Math.abs(i28 - i3) > this.Cc + 1 && Math.abs(i27 - i15) > gl.q.y)) {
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
            if (z77Var2.q4()) {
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
            z77 z77Var3 = (z77) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!z77Var3.A2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(z77Var3.c1()))) {
                hashSet.add(Long.valueOf(z77Var3.c1()));
                i32++;
            }
            if (!z77Var3.q4() && !z77Var3.A2() && z77Var3 != this.c8) {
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
                    if (Math.abs(i39 - i34) >= this.Cc + 1 && Math.abs(i40 - i32) >= this.Cc + 1 && Math.abs(i41 - (intValue3 + i33)) > gl.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Cc + 1 && Math.abs(i38 - i32) >= this.Cc + 1 && Math.abs(i37 - i33) > gl.q.y)) {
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
        us1 us1Var = this.Qb;
        if (us1Var == null) {
            return;
        }
        this.Qb = null;
        us1Var.b();
        if (us1Var.getReactionsWindow() != null && us1Var.getReactionsWindow().a != null) {
            us1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        us1Var.animate().alpha(0.01f).translationY(-gl.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new xj1(this, us1Var, (byte) 19)).setDuration(180L).start();
    }

    public final void I8(int i) {
        if (this.g4 == 7) {
            Object E = this.b4.E(i);
            if (i == 0) {
                this.b4.getClass();
            }
            if (E instanceof z77) {
                ta((z77) E);
            }
        } else if (this.F3 != null) {
            if (i >= 0 && i < getMediaDataController().Z0.size()) {
                z77 z77Var = (z77) getMediaDataController().Z0.get(i);
                this.G3 = false;
                Jb(false, true, false);
                nv6 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.Z0.size()) {
                        mediaDataController.f1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                ld(getMediaDataController().e0(), getMediaDataController().f1, getMediaDataController().k0());
                gl.d3(new tm1(this, z77Var, (byte) 1));
            }
        } else {
            nv6 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.Z0;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.f1 = i;
                z77 z77Var2 = (z77) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(kr7.H0, Integer.valueOf(i2), Integer.valueOf(z77Var2.e1()), Integer.valueOf(mediaDataController2.e0()), Long.valueOf(z77.B0(z77Var2.k)), Integer.valueOf(mediaDataController2.f1), Integer.valueOf(mediaDataController2.k0()), Boolean.TRUE);
            }
            lc(false);
        }
    }

    public final void I9(long j) {
        if (f2b.v(this.currentAccount, false).m().amount < j) {
            new y3b(getParentActivity(), getResourceProvider(), j, 13, bh3.s(a()), new un1(this, (byte) 0), a()).show();
        } else {
            new z3b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ia() {
        yc2 yc2Var;
        this.wd.a(false, true);
        jl8 jl8Var = this.Cd;
        if (jl8Var != null && (yc2Var = jl8Var.n) != null && yc2Var.getDelegate() != null) {
            jl8Var.n.getDelegate().o1(jl8Var.n, false);
        }
        as1 as1Var = this.a0;
        if (as1Var != null) {
            as1Var.G1(true, true, false);
            this.a0.w7 = null;
        }
    }

    public final void Ib(boolean z) {
        Jb(z, false, true);
    }

    public final void Ic() {
        boolean a8 = a8();
        SparseArray[] sparseArrayArr = this.o6;
        if (!a8) {
            if (this.actionBar.C() && this.q1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.q1.c(ue6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        fs1 fs1Var = this.E0;
        if (size == 0) {
            fs1Var.setText(ue6.M0(2131745932, null));
            this.E0.setAlpha(0.5f);
            this.E0.setEnabled(false);
            return;
        }
        fs1Var.setText(ue6.a0(null, null, 2131745933, ue6.G(size, "messages", new Object[0])));
        this.E0.setAlpha(1.0f);
        this.E0.setEnabled(true);
    }

    @Override
    public final void J(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        sb(i, i2, z, i3, z2, i4, null, null, null);
    }

    public final float J4(boolean z) {
        float f;
        float f2;
        float f3;
        as1 as1Var = this.a0;
        float f4 = 0.0f;
        if (as1Var != null) {
            if (z) {
                f = as1Var.P7;
            } else {
                f = as1Var.O7;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, gl.M(44.0f));
        float M = gl.M(44.0f);
        qm0 qm0Var = this.wd;
        mqf mqfVar = this.Bd;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(mqfVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(mqfVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (qm0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) mqfVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = qm0Var.e;
            f3 = f5;
        }
        if (!this.ob && !isInPreviewMode()) {
            return gl.S1(Math.max(gl.S1(M, max, f3) * f2, gl.M(44.0f)), -gl.M(7.0f), f4);
        }
        return gl.S1(M, max, f3) * f2;
    }

    public final void J5(boolean z, TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong) {
        TLRPC.User user;
        int[] iArr = this.R6;
        if (z) {
            if (r11.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.Z6);
                sb.append(" minMessage=");
                sb.append(iArr[0]);
                sb.append(" topMessage=");
                m00.q(tL_updates_channelDifferenceTooLong.dialog.top_message, sb);
            }
            TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
            int i = dialog.top_message;
            int i2 = iArr[0];
            if (i > i2) {
                this.W7 = Math.max(i2 + 1, dialog.read_inbox_max_id);
            }
            this.W6[0] = false;
            this.X6 = false;
            xt1 xt1Var = this.D0;
            if (xt1Var != null && xt1Var.G < 0) {
                xt1Var.i(0);
            }
            TLRPC.Dialog dialog2 = tL_updates_channelDifferenceTooLong.dialog;
            int i3 = dialog2.unread_count;
            this.B6 = i3;
            this.D6 = dialog2.unread_mentions_count;
            if (this.C6 != i3) {
                j02 j02Var = this.y1;
                if (j02Var != null) {
                    j02Var.c(1, i3, this.f6);
                }
                this.C6 = this.B6;
                bd();
            }
            int i4 = this.D6;
            int i5 = tL_updates_channelDifferenceTooLong.dialog.unread_mentions_count;
            if (i4 != i5) {
                this.D6 = i5;
                if (i5 <= 0) {
                    this.D6 = 0;
                    this.E6 = true;
                    kc(false);
                } else {
                    j02 j02Var2 = this.y1;
                    if (j02Var2 != null) {
                        j02Var2.c(2, i5, true);
                    }
                    kc(true);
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
        ed(0, true);
        if (this.E8 != null) {
            this.E8 = null;
            as1 as1Var = this.a0;
            if (as1Var != null) {
                as1Var.K1(null, true, false);
            }
        }
        if (this.R != null) {
            qc(false);
            T5(false);
            this.A0.setEmptyView(this.f1);
        }
        xt1 xt1Var2 = this.D0;
        if (xt1Var2 != null) {
            xt1Var2.J(false);
        }
        if (this.h == null && (user = this.f) != null && user.bot && this.x8 == null) {
            this.x8 = "";
            Nc(false);
        }
    }

    public final void J7() {
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.d(0, true);
        }
        h31 h31Var = this.P3;
        if (h31Var != null) {
            h31Var.c(0L, false);
        }
        zs1 zs1Var = this.O3;
        if (zs1Var != null) {
            zs1Var.d(0, true);
        }
    }

    public final void J8(boolean[] zArr, Context context) {
        z77 z77Var;
        z77 z77Var2 = this.F5;
        if (z77Var2 == null || !z77.c3(z77Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.hc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.l6;
                la7 la7Var = this.y5;
                if (la7Var == null) {
                    la7Var = la7.a();
                }
                new ka7(context, i, j, la7Var, this, getResourceProvider(), 0, new ul1(this, (byte) 8)).show();
            } else if (b == 1 && (z77Var = this.H5) != null) {
                if (z77Var.o5() && !z) {
                    la7 la7Var2 = this.y5;
                    if (la7Var2 == null) {
                        la7Var2 = la7.a();
                    }
                    uc(la7Var2);
                } else if (this.H5.t() && this.G5 == 0) {
                    if (this.Y1 == null) {
                        R5();
                    }
                    this.Y1.U0(-1, this.H5);
                    la();
                } else {
                    J(this.H5.e1(), 0, 0, 0, true, true);
                }
            } else if (this.x5 != null) {
                if (b == 2) {
                    if (!bh3.B(this.l6) && !this.x5.u && this.g4 != 5) {
                        boolean z2 = sja.a;
                        SharedPreferences.Editor edit = fg7.e1().edit();
                        sja.P = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        qa(0);
                        return;
                    }
                    z77 z77Var3 = this.F5;
                    if (z77Var3 != null) {
                        J(z77Var3.e1(), 0, 0, 0, true, true);
                    }
                } else if (b == 3) {
                    boolean z3 = sja.a;
                    SharedPreferences.Editor edit2 = fg7.e1().edit();
                    sja.O = true;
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
        oe5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Ja(yc2 yc2Var) {
        jl8 jl8Var;
        if (this.wd.f && (jl8Var = this.Cd) != null && jl8Var.n == yc2Var) {
            Editable text = jl8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().l4.T.f()) {
                kca B = kca.B(this.currentAccount);
                z77 messageObject = yc2Var.getMessageObject();
                ll8 attachedMedia = this.Cd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia m1 = z77.m1(messageObject);
                    if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                        long B0 = z77.B0(messageObject.k);
                        messageObject.e1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) m1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Y(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof pl8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((pl8) attachedMedia).c);
                            kca.W(B.getAccountInstance(), arrayList, B0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof vl8) {
                            vl8 vl8Var = (vl8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) vl8Var.b, null, null, null, false, false, vl8Var.c);
                        } else if (attachedMedia instanceof sl8) {
                            tL_inputPollAnswer.input_media = byb.h(((sl8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof ql8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((ql8) attachedMedia).b;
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
            gl.A3(this.Cd.a);
        }
    }

    public final void Jb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.Jb(boolean, boolean, boolean):void");
    }

    public final void Jc() {
        Drawable r0;
        cu1 cu1Var = this.m1;
        if (cu1Var != null && this.Ba == null) {
            if (this.Da.h == null || cu1Var.getBackgroundImage() == null) {
                if (this.m1.getBackgroundImage() == null || gl.P1()) {
                    if (S7()) {
                        r0 = this.m1.getCompactBackground();
                    } else {
                        r0 = zsb.r0();
                    }
                    cu1 cu1Var2 = this.m1;
                    if (!S7()) {
                        int i = zsb.a;
                    }
                    cu1Var2.U(r0);
                }
            }
        }
    }

    @Override
    public final boolean K() {
        return this.B8;
    }

    public final boolean K4(z77 z77Var) {
        if (!Y7()) {
            TLRPC.Message message = z77Var.k;
            if ((message == null || !message.noforwards) && !z77Var.f4() && !z77Var.R4()) {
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
        ed(0, true);
        Ed(z);
        rd();
    }

    public final tf0 K6(int i, boolean z) {
        z77 messageObject;
        jr1 jr1Var = this.A0;
        if (jr1Var != null) {
            int childCount = jr1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.A0.getChildAt(i2);
                if (childAt instanceof yc2) {
                    messageObject = ((yc2) childAt).getMessageObject();
                } else if (childAt instanceof rl1) {
                    messageObject = ((rl1) childAt).getMessageObject();
                } else {
                    continue;
                }
                if (messageObject != null && messageObject.e1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.R9 - this.T9) - gl.M(4.0f) || childAt.getY() > this.A0.getMeasuredHeight() - this.ab) {
                            return null;
                        }
                    }
                    return (tf0) childAt;
                }
            }
            return null;
        }
        return null;
    }

    public final void K7() {
        boolean z;
        ld(0, 0, -1);
        getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
        if (TextUtils.isEmpty(this.I3) && this.F3 == null) {
            z = false;
        } else {
            z = true;
        }
        this.H3 = z;
        this.r0 = z;
        Nc(false);
        od();
    }

    public final void K8() {
        z77 z77Var;
        z77 z77Var2;
        b87 b87Var;
        ArrayList arrayList;
        String a0;
        this.y5 = null;
        byte b = this.hc;
        if (b == 2) {
            this.D5 = null;
            this.F5 = null;
            d87 d87Var = this.x5;
            if (d87Var != null) {
                d87Var.f(null, null, this.l6, null);
            }
            C6();
        } else if (b == 3) {
            d87 d87Var2 = this.x5;
            if (d87Var2 != null && !d87Var2.c() && (b87Var = this.x5.b) != null && (arrayList = b87Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    z77 z77Var3 = (z77) this.x5.b.e.get(i);
                    if (j == 0) {
                        j2 = z77.B0(z77Var3.k);
                        j = z77Var3.Z0();
                    } else if (j != z77Var3.Z0()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                hd hdVar = alertDialog$Builder.a;
                hdVar.J0 = true;
                if (j2 > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                    if (X1 != null) {
                        a0 = ue6.a0("CancelForwardPrivate", null, 2131752556, ue6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), pw2.m(0, X1.first_name, X1.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (M0 != null) {
                        a0 = ue6.a0("CancelForwardChat", null, 2131752557, ue6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), M0.title);
                    } else {
                        return;
                    }
                }
                hdVar.U = gl.T2(a0);
                hdVar.S = ue6.G(this.x5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(ue6.M0(2131752555, null), new sl1(this, (byte) 2));
                alertDialog$Builder.g(ue6.M0(2131745063, null), new sl1(this, (byte) 3));
                showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    xtb.X(textView, zsb.q7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.Y5 = null;
            d87 d87Var3 = this.x5;
            if (d87Var3 != null) {
                int i2 = this.currentAccount;
                z77 z77Var4 = this.F5;
                if (z77Var4 == this.m4) {
                    z77Var2 = null;
                } else {
                    z77Var2 = z77Var4;
                }
                d87Var3.e(i2, null, null, z77Var2, this.D5, this.H5);
            }
            as1 as1Var = this.a0;
            as1Var.M3 = null;
            as1Var.N3 = false;
            A6();
            C6();
        } else {
            if (ae2.c0(this.e) && !this.x4 && (z77Var = this.F5) != null) {
                long b2 = z77.b2(this.currentAccount, z77Var.k, true, false);
                if (b2 != 0) {
                    getMediaDataController().F(this.l6, b2, false);
                }
            }
            Zb(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void K9(hx5 hx5Var) {
        if (this.Fc == null) {
            return;
        }
        hx5Var.v();
        X9(this.Fc, false, true);
        y01.t(getParentActivity(), Uri.parse(this.Fc.T0), true, false, false, null, null, false, fg7.s1(this.currentAccount).l4.J2.f, false, false);
    }

    public final void Ka(yc2 yc2Var) {
        il8 il8Var;
        int i;
        if (this.a0 != null) {
            qm0 qm0Var = this.wd;
            if (!qm0Var.f && yc2Var.getMessageObject() != null) {
                cu1 cu1Var = this.m1;
                RectF rectF = gl.P;
                xnc.c(yc2Var, cu1Var, rectF);
                Rect rect = gl.Q;
                ed2 ed2Var = yc2Var.x2;
                if (ed2Var != null && (il8Var = ed2Var.l) != null && ed2Var.s) {
                    rect.set(il8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.m1.getMeasuredHeight() - this.A0.getPaddingBottom()) + this.sd) - gl.M(2.0f)));
                    z77 messageObject = yc2Var.getMessageObject();
                    if (this.Cd == null) {
                        this.Cd = new jl8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.m1.indexOfChild(this.A0);
                        cu1 cu1Var2 = this.m1;
                        jl8 jl8Var = this.Cd;
                        if (indexOfChild >= 0) {
                            cu1Var2.addView(jl8Var, indexOfChild + 1, rxe.g());
                        } else {
                            cu1Var2.addView(jl8Var, rxe.g());
                        }
                    }
                    if (messageObject.O3()) {
                        if (yc2Var.A2()) {
                            i = zsb.ec;
                        } else {
                            i = zsb.jc;
                        }
                        this.T0 = i;
                    } else {
                        if (yc2Var.A2()) {
                            i = zsb.fe;
                        } else {
                            i = zsb.ee;
                        }
                        this.T0 = i;
                    }
                    this.Cd.setColor(getThemedColor(i));
                    this.Cd.setCellToWatch(yc2Var);
                    ((qm0) this.Cd.b.b).a(false, false);
                    this.Cd.setAnimatedVisibility(qm0Var.e);
                    this.Cd.b.setOnClickListener(new uu7(new un1(this, (byte) 10), (byte) 19));
                    jl8 jl8Var2 = this.Cd;
                    jl8Var2.s = new un1(this, (byte) 11);
                    bz bzVar = jl8Var2.a;
                    bzVar.setOnKeyListener(new w6(this, (byte) 1));
                    bzVar.setOnEditorActionListener(new j(this, (byte) 5));
                    this.a0.w7 = bzVar;
                    gl.e3(new li7(this, measuredHeight, bzVar, (byte) 12), 100L);
                    qm0Var.a(true, true);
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
        TLRPC.User user;
        boolean z;
        if (this.j0 != null && (user = this.f) != null && this.h == null && user.bot) {
            fl6 fl6Var = this.w8;
            boolean z2 = false;
            if (fl6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < fl6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) fl6Var.n(i);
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

    public final boolean L4() {
        if (!Z7() && !getMessagesController().B2(a())) {
            if ((!getMessagesController().v2(a()) || this.x4) && getMessagesController().M1(a()) <= 0 && this.h == null) {
                es1 es1Var = this.d1;
                if (es1Var == null || es1Var.getVisibility() != 0) {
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
            ofFloat.addUpdateListener(new em1(this, (byte) 4));
            this.ad.setDuration(150L);
            this.ad.start();
        }
    }

    public final rl1 L6(TL_wallet.walletTransaction wallettransaction) {
        if (this.A0 != null && this.D0 != null) {
            for (int i = 0; i < this.A0.getChildCount(); i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof rl1) {
                    rl1 rl1Var = (rl1) childAt;
                    if (c.T(rl1Var.getMessageObject(), wallettransaction)) {
                        return rl1Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.T((z77) arrayList.get(i2), wallettransaction)) {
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

    public final void L7(int i) {
        as3 as3Var;
        if (Build.VERSION.SDK_INT >= 31 && (as3Var = this.H) != null) {
            if (xyd.a(i, 4)) {
                t15 e = this.glassEngine.e();
                float M = gl.M(48.0f);
                float M2 = gl.M(48.0f);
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
                as3Var.h(e);
            }
            cu1 cu1Var = this.m1;
            as3Var.e(cu1Var.w0, cu1Var.getWidth(), this.m1.getHeight());
        }
    }

    public final void L8(defpackage.cs1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.L8(cs1, boolean[]):void");
    }

    public final boolean L9() {
        z77 z77Var = this.Fc;
        if (z77Var == null) {
            return false;
        }
        if (gl.g(z77Var.T0)) {
            new p31(a21.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void La(tf0 tf0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        z77 messageObject;
        boolean z;
        boolean z2;
        TLRPC.Message message;
        k99 d = k99.d(reactionCount.reaction);
        if (tf0Var instanceof yc2) {
            messageObject = ((yc2) tf0Var).getPrimaryMessageObject();
        } else if (tf0Var instanceof rl1) {
            messageObject = ((rl1) tf0Var).getMessageObject();
        } else {
            return;
        }
        z77 z77Var = messageObject;
        vb(tf0Var, z77Var, null, null, f, f2, d, false, false, false, false);
        if (z77Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z77Var.k != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z & z2) {
            boolean z3 = this.D0.O;
            if (z3) {
                z77 z77Var2 = (z77) this.G6[0].get(z77Var.e1());
                if (z77Var2 != null && (message = z77Var2.k) != null) {
                    message.reactions = z77Var.k.reactions;
                }
            } else if (!z3 && this.F3 != null) {
                Qc(false);
            }
        }
        if (this.D0.O && !z77Var.v2(this.F3)) {
            u77 t7 = t7(z77Var);
            if (t7 != null) {
                ArrayList arrayList = t7.d;
                for (int i = 0; i < arrayList.size(); i++) {
                    getMediaDataController().Q1(((z77) arrayList.get(i)).e1());
                }
            } else {
                getMediaDataController().Q1(z77Var.e1());
            }
            jg7 jg7Var = this.b4;
            if (jg7Var != null) {
                jg7Var.f();
            }
            Qc(true);
        }
    }

    public final void Lb(long j) {
        this.s4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new z77(this.currentAccount, tL_message, false, false);
    }

    public final void Lc(pq0 pq0Var) {
        String charSequence;
        if (fg7.s1(this.currentAccount).j4.r()) {
            CharSequence text = pq0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            ixe.b(charSequence, new he(this, pq0Var, text, (byte) 10), new fe1(pq0Var, (byte) 5), false);
            return;
        }
        pq0Var.setClickable(false);
    }

    @Override
    public final long M() {
        return this.d7;
    }

    public final boolean M4() {
        if (this.h == null) {
            es1 es1Var = this.d1;
            if (es1Var == null || es1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long M5(z77 z77Var) {
        if (this.g4 == 3) {
            return 0L;
        }
        if (ae2.c0(this.e) && !this.x4 && z77Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = z77Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return z77.b2(this.currentAccount, z77Var.k, ae2.c0(this.e), false);
        }
        return this.s4;
    }

    public final void M6() {
        TLRPC.User X1;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        hd hdVar;
        if (this.C7) {
            return;
        }
        this.C7 = true;
        yy yyVar = new yy(this, (byte) 20);
        fg7 messagesController = getMessagesController();
        long j = this.l6;
        un1 un1Var = new un1(this, (byte) 7);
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
                parentActivity = gl.X(LaunchActivity.H1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.H1;
            }
            if (parentActivity == null) {
                parentActivity = org.telegram.messenger.a.b;
            }
            if (parentActivity == null) {
                hdVar = null;
            } else {
                hdVar = new hd(3, null, parentActivity);
            }
            if (hdVar != null) {
                hdVar.q(200L);
            }
            messagesController.R0(new lv5(messagesController, hdVar, this, un1Var, j, yyVar));
            return;
        }
        yyVar.run();
    }

    public final void M7() {
        if (!this.ca) {
            this.ca = true;
            cu1 cu1Var = this.m1;
            if (cu1Var != null) {
                cu1Var.invalidate();
            }
            jr1 jr1Var = this.A0;
            if (jr1Var != null) {
                jr1Var.invalidate();
            }
        }
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(s7(h6c.c) + this.U.getInputBubbleHeight() + this.w.d() + gl.M(16.0f));
        }
        G5();
    }

    public final void M8() {
        mj5.h.a();
        showDialog(new m05(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void M9() {
        if (gl.g(this.Fc.W0)) {
            new p31(a21.a(getParentActivity()), this.resourceProvider).i(ue6.M0(2131743839, null)).j();
        }
    }

    public final void Ma(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.Ma(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Mb(View view) {
        View view2 = this.b9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof rl1)) {
                ((rl1) view2).setInvalidateWithParent(null);
            }
            this.b9 = view;
            if (view instanceof rl1) {
                ((rl1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void Mc() {
        if (this.g2 == null) {
            return;
        }
        float d = this.w.d();
        this.g2.setSideMenuBackgroundMarginBottom(((this.U.getInputBubbleHeight() + gl.M(9.0f)) - gl.M(5.0f)) + d);
    }

    public final boolean N4(z77 z77Var) {
        if (this.g4 != 8) {
            if (z77Var != null) {
                if (ae2.c0(this.e)) {
                    TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.e.id, z77.b2(this.currentAccount, z77Var.k, true, false));
                    if (this.g4 == 8 || (f != null && (!f.closed || ae2.i(this.currentAccount, this.e, f)))) {
                        return true;
                    }
                    return false;
                } else if (!ae2.p0(this.e) || !ae2.A(this.currentAccount, this.e, 24) || z77.u1(z77Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean N6() {
        boolean z;
        u77 currentMessagesGroup;
        int childCount = this.A0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof yc2) && (currentMessagesGroup = ((yc2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.M6.indexOf((z77) m00.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        xt1 xt1Var = this.D0;
                        xt1Var.l(indexOf + xt1Var.K, currentMessagesGroup.d.size());
                        this.A0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!gl.P1()) {
            return true;
        }
        if (gl.O1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new qd0(false));
            return false;
        }
        a aVar = this.actionBar;
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && !wn5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new qd0(z));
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
            ay ayVar = this.w;
            float c = ayVar.c();
            aic aicVar = ayVar.b;
            int max = (int) Math.max(0.0f, (c * aicVar.a) - gl.M(29.0f));
            cu1 cu1Var = this.m1;
            ev8 ev8Var = cu1Var.M;
            Rect rect2 = this.Dd;
            if (ev8Var != null) {
                rect2.set(0, 0, cu1Var.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                this.m1.M.setClipBounds(rect2);
            }
            if (this.A0 != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                rect2.offset(0, -this.A0.getTop());
                jr1 jr1Var = this.A0;
                if (jr1Var.d1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                jr1Var.setClipBounds(rect);
            }
            if (this.Z != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(ayVar.w, ayVar.c() * aicVar.a) - gl.M(29.0f))));
                xz1 xz1Var = this.Z;
                if (z) {
                    rect2 = null;
                }
                xz1Var.setClipBounds(rect2);
            }
        }
    }

    public final void N8() {
        if (this.g4 == 0 && getMessagesController().l4.h3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void N9() {
        if (gl.g(this.Fc.X0)) {
            new p31(a21.a(getParentActivity()), this.resourceProvider).i(ue6.M0(2131743839, null)).j();
        }
    }

    public final void Na(int i, String str, CharacterStyle characterStyle, yc2 yc2Var, boolean z) {
        boolean z2;
        rrb rrbVar;
        boolean z3;
        boolean z4 = false;
        try {
            String K0 = gl.K0(str, false);
            if ((this.h == null || getMessagesController().z2 == 1) && getMessagesController().l4.K3.f.contains(K0)) {
                kca sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                tL_messages_requestUrlAuth.url = str;
                tL_messages_requestUrlAuth.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_requestUrlAuth, new jh2(sendMessagesHelper, tL_messages_requestUrlAuth, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        if (!z && !gl.E3(str)) {
            if (i == 0) {
                y01.s(getParentActivity(), Uri.parse(str), true, true, Y9(yc2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                y01.s(parentActivity, parse, z4, true, Y9(yc2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.y8 == 0) {
                    z4 = true;
                }
                y01.s(parentActivity2, parse2, z4, true, Y9(yc2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                ij.o0(this, str, true, true, false, false, Y9(yc2Var, characterStyle), null, this.Da);
            }
        } else {
            if ((characterStyle instanceof idc) && (rrbVar = ((idc) characterStyle).a) != null && (rrbVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ij.o0(this, str, true, true, true, z2, Y9(yc2Var, characterStyle), null, this.Da);
        }
    }

    public final void Nb(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.r4 = tL_forumTopic;
        this.p4 = arrayList;
        z77 z77Var = (z77) m00.g(1, arrayList);
        this.m4 = z77Var;
        this.F5 = z77Var;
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
        z77 z77Var2 = this.F5;
        TLRPC.MessageFwdHeader messageFwdHeader = z77Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v4 = z2;
        if (z) {
            z77Var2.p = true;
        }
        fd();
        xd(false);
        Nc(false);
    }

    public final void Nc(boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.Nc(boolean):void");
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
                    final ov1 ov1Var = ov1.this;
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
                        ov1Var.getMessagesController().Y3(updates, false);
                    }
                    final boolean z10 = z3;
                    final TLObject tLObject2 = tL_channels_editChannelNews3;
                    gl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            ov1.this.n8(z8, tL_error, tLObject, j2, z9, z6, z10, tLObject2);
                        }
                    });
                }
            });
        }
    }

    public final void O5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.O5():void");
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
                xt1 xt1Var = this.D0;
                if (xt1Var != null) {
                    xt1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.l6, z, z2, z3, i, 0, this.m4, -1, j, i7(), this.y5);
            ij.q0(p0, this.Da, this);
            if (p0 != 0) {
                gl.d3(new vm1(this, (byte) 15));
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
        fg7.s1(this.currentAccount).X3.edit().putLong("dialog_join_requested_time_" + this.l6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (ae2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = lz5.p1;
            lz5.z0(context, this, p31.b0(this), z);
        }
        Vb(false, true);
    }

    public final void O9(final defpackage.wg5[] r20, final defpackage.hx5 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.O9(wg5[], hx5):void");
    }

    public final void Oa(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r13, org.telegram.tgnet.TLRPC.messages_Messages r14, final int r15, final defpackage.z77 r16, final org.telegram.tgnet.TLRPC.TL_messages_getDiscussionMessage r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, final defpackage.z77 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.Oa(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, z77, org.telegram.tgnet.TLRPC$TL_messages_getDiscussionMessage, org.telegram.tgnet.TLRPC$Chat, int, z77):void");
    }

    public final void Ob(ViewGroup viewGroup) {
        if (this.j0 != null && !this.inPreviewMode && !this.ob && this.Ca == null && (this.fragmentView instanceof FrameLayout)) {
            g25 g25Var = this.K;
            if (g25Var != null) {
                g25 g25Var2 = this.J;
                if (g25Var2 == null) {
                    g25Var2 = g25Var;
                }
                e25 e25Var = new e25(g25Var2, g25Var);
                wl0 wl0Var = new wl0(e25Var, e25Var, e25Var);
                wl0Var.k = true;
                wl0Var.j = R6();
                wl0Var.h = this.l1;
                wl0Var.i = viewGroup;
                wl0Var.g = this.F;
                a aVar = this.actionBar;
                aVar.X0 = wl0Var;
                aVar.Y0 = e25Var;
            }
            this.actionBar.setMenuRise(gl.M(8.0f));
            this.j0.setSubMenuOverlayProvider(new tl1(this, (byte) 0));
        }
    }

    public final void Oc() {
        Nc(false);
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
            zn2 zn2Var = new zn2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            zn2Var.c(gl.M(f));
            spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) ue6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            zn2 zn2Var2 = new zn2(2131232457, 2);
            zn2Var2.c(gl.M(18.0f));
            spannableStringBuilder.setSpan(zn2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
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
                this.f2.setTypeface(gl.o());
                TextView textView2 = this.f2;
                int i = zsb.Fi;
                xtb.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new zn2(2131232496, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) ue6.M0(2131745236, null));
                this.f2.setText(spannableStringBuilder);
                TextView textView3 = this.f2;
                int p1 = zsb.p1(0.1f, getThemedColor(i));
                int M = gl.M(3.0f);
                xtb.R(textView3, zsb.W(gl.M(15.0f), p1, M, M, M, M), null, xtb.K(0.1f, i), getResourceProvider());
                this.f2.setOnClickListener(new zl1(this, (byte) 16));
                c4f.b(this.f2, 0.04f, 1.5f);
                this.b1.addView(this.f2, rxe.r(-1, 36, 83));
                this.b1.i(12, this.f2);
                this.b1.h(this.f2);
            }
        }
    }

    public final b8d P6(b8d b8dVar) {
        r41 r41Var;
        r7d n7dVar;
        if (b8dVar != null && (r41Var = this.Y1) != null && ((r41Var.isShowing() && !this.Y1.N) || this.Y1.D1)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                n7dVar = new q7d(b8dVar);
            } else if (i >= 30) {
                n7dVar = new p7d(b8dVar);
            } else if (i >= 29) {
                n7dVar = new o7d(b8dVar);
            } else {
                n7dVar = new n7d(b8dVar);
            }
            n7dVar.c(8, kt5.e);
            n7dVar.i(8, false);
            return n7dVar.b();
        }
        return b8dVar;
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
        wl0 wl0Var;
        e25 e25Var;
        ml0 k;
        boolean z3;
        k02 k02Var;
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
                presentFragment(new ov1(bundle));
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
                ul1 ul1Var = new ul1(this, (byte) 0);
                int i6 = fg9.r1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    fg9.y0(currentAccount, parentActivity, a, false, false, arrayList, p31.b0(this), getResourceProvider(), bArr, str2, ul1Var);
                }
            } else if (this.g4 == 2) {
                finishFragment();
                yt1 yt1Var = this.p9;
                if (this.E0.getTag() == null) {
                    z5 = true;
                }
                yt1Var.b(true, z5);
            } else {
                TLRPC.User user = this.f;
                if (user != null) {
                    if (user.id == 489000) {
                        Fc(true);
                        return;
                    } else if (this.n) {
                        if (user.bot) {
                            String str3 = this.x8;
                            this.x8 = null;
                            getMessagesController().t5(new vl1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                        String M0 = ue6.M0(2131754050, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.U = M0;
                        alertDialog$Builder.j(ue6.M0(2131747550, null), new sl1(this, (byte) 4));
                        hdVar.S = ue6.M0(2131689472, null);
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        showDialog(hdVar);
                        return;
                    }
                }
                if (lgc.B(user)) {
                    Fc(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.x8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().M4(this.x8, this.f);
                    } else {
                        getSendMessagesHelper().q0(ica.b("/start", this.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.x8 = null;
                    Nc(false);
                    return;
                }
                if (ae2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.tb) {
                            if (ae2.r0(chat) && (!X7() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    Vb(true, true);
                                    fg7 s1 = fg7.s1(this.currentAccount);
                                    long j = this.e.id;
                                    TLRPC.User f = yfc.h(this.currentAccount).f();
                                    yy yyVar = new yy(this, (byte) 7);
                                    t01 t01Var = new t01(this, context, (byte) 11);
                                    if (X7() && this.sb) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    s1.j(j, f, 0, null, null, true, yyVar, t01Var, null, z4);
                                    return;
                                }
                                un1 un1Var = this.d6;
                                if (un1Var != null) {
                                    gl.r(un1Var);
                                    this.d6 = null;
                                }
                                if (X7() && this.sb) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                Vb(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new wl1(this, z3, (byte) 0), null, null, z3);
                                kr7.e().k(kr7.L4, new Object[0]);
                                k7 k7Var = this.Z1;
                                if (k7Var != null && (k02Var = this.b1) != null && k02Var.d(k7Var) && this.c2.getVisibility() != 8 && this.c2.getTag(2131296587) != null) {
                                    fg7.s1(this.currentAccount).X3.edit().putInt("dialog_bar_vis3" + this.l6, 3).commit();
                                    getNotificationCenter().k(kr7.Q0, Long.valueOf(this.l6));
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
                                    g00 g00Var = this.rb;
                                    if (g00Var == null || !((qqa) g00Var.d).e(g00Var)) {
                                        g00 g00Var2 = this.rb;
                                        if (g00Var2 == null) {
                                            qqa simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                g25 g25Var = this.K;
                                                if (g25Var != null) {
                                                    g25 g25Var2 = this.J;
                                                    if (g25Var2 == null) {
                                                        g25Var2 = g25Var;
                                                    }
                                                    e25 e25Var2 = new e25(g25Var2, g25Var);
                                                    wl0Var = new wl0(e25Var2, e25Var2, e25Var2);
                                                    wl0Var.k = true;
                                                    wl0Var.j = R6();
                                                    xnc xncVar = this.l1;
                                                    ov1 ov1Var = this.Ca;
                                                    if (ov1Var == null) {
                                                        ov1Var = this;
                                                    }
                                                    cu1 cu1Var = ov1Var.m1;
                                                    wl0Var.h = xncVar;
                                                    wl0Var.i = cu1Var;
                                                    wl0Var.g = this.F;
                                                    e25Var = e25Var2;
                                                } else {
                                                    wl0Var = this.M;
                                                    e25Var = null;
                                                }
                                                wl0 wl0Var2 = wl0Var;
                                                a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = ezd.k(this.Da);
                                                }
                                                g00 g00Var3 = new g00(this.d1, new ks1(this), simpleMenuOverlay, wl0Var2, e25Var, k, this.x, this.Da);
                                                this.rb = g00Var3;
                                                g00Var2 = g00Var3;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) g00Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z6) {
                                            if (p2) {
                                                i3 = 2131232270;
                                                i4 = 2131752303;
                                            } else {
                                                i3 = 2131231515;
                                                i4 = 2131752381;
                                            }
                                            g00Var2.f(i3, ue6.M0(i4, null), false, new wl1(this, p2, (byte) 2));
                                        }
                                        if (z6) {
                                            g00Var2.f(2131232029, ue6.M0(2131752496, null), false, new vm1(this, (byte) 5));
                                            g00Var2.f(2131232203, ue6.M0(2131752275, null), true, new vm1(this, (byte) 6));
                                        } else {
                                            if (z2) {
                                                i = 2131232417;
                                                i2 = 2131743562;
                                            } else {
                                                i = 2131232059;
                                                i2 = 2131754157;
                                            }
                                            g00Var2.f(i, ue6.M0(i2, null), false, new wl1(this, z2, (byte) 3));
                                            g00Var2.f(2131232098, ue6.M0(2131752276, null), true, new vm1(this, (byte) 7));
                                        }
                                        es1 es1Var = (es1) g00Var2.b;
                                        qqa qqaVar = (qqa) g00Var2.d;
                                        if (!qqaVar.e(g00Var2) && es1Var.getContainer().isAttachedToWindow() && es1Var.getContainer().getWidth() != 0) {
                                            g00Var2.w = null;
                                            qqaVar.setOnClosed(new gs0(g00Var2, (byte) 28));
                                            qqaVar.f(g00Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else {
                                Fc(true);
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
                ij.r(this, false, chat2, user3, z5, true, false, z, new sl1(this, (byte) 5));
            }
        }
    }

    public final void P9() {
        if (this.Fc == null) {
            return;
        }
        wg5[] wg5VarArr = {wg5.U0(getParentActivity(), this, this.resourceProvider, new y0(this, wg5VarArr, (byte) 20))};
    }

    public final void Pa(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.Pa(java.util.ArrayList, boolean):void");
    }

    public final void Pb() {
        gl.B3(5.0f, this.A0, null);
        jx0.APP_ERROR.a();
        as1 as1Var = this.a0;
        for (int i = 0; i < as1Var.getChildCount(); i++) {
            gl.B3(5.0f, as1Var.getChildAt(i), null);
        }
        a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            gl.B3(5.0f, actionBar.getChildAt(i2), null);
        }
    }

    public final void Pc() {
        float f;
        int i;
        l21 l21Var;
        ns1 ns1Var;
        as1 as1Var;
        if (this.ca && this.A0 != null) {
            float f2 = 0.0f;
            if (this.Oa <= 0 || this.db != 0.0f) {
                float r7 = r7(gl.M(7.0f));
                if (this.Bb) {
                    f = gl.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(r7, f);
                ms1 ms1Var = this.D1;
                if (ms1Var != null) {
                    i = gl.M(ms1Var.F * 35.0f);
                } else {
                    i = 0;
                }
                float T6 = (T6() * gl.M(43.0f)) + max + i;
                float f3 = this.R9;
                this.S9 = T6;
                this.R9 = s7(h6c.a) + gl.M(4.0f) + this.U9 + T6;
                if (this.actionBar.getVisibility() == 0 || this.Ca != null) {
                    this.R9 += this.actionBar.getMeasuredHeight();
                }
                this.T9 = 0;
                this.R9 = this.R9 + this.Za + this.V9;
                if (this.db != 0.0f && (as1Var = this.a0) != null && as1Var.getVisibility() == 0) {
                    float f4 = this.R9;
                    float measuredHeight = this.db * (this.a0.getMeasuredHeight() - gl.M(44.0f));
                    this.R9 = f4 - measuredHeight;
                    f2 = measuredHeight;
                }
                rl1 rl1Var = this.o3;
                if (rl1Var != null) {
                    rl1Var.setTranslationY(((this.A0.getTranslationY() + this.R9) + this.Z9) - gl.M(30.0f));
                    float f5 = this.R9;
                    float f6 = this.Z9;
                    this.R9 = f5 + f6;
                    this.T9 = (int) (this.T9 + f6);
                }
                rr1 rr1Var = this.m3;
                if (rr1Var != null) {
                    rr1Var.setTranslationY((((this.A0.getTranslationY() - f2) + this.R9) + this.X9) - gl.M(4.0f));
                }
                Rc();
                jr1 jr1Var = this.A0;
                if (jr1Var != null && this.C0 != null && this.D0 != null) {
                    int paddingTop = jr1Var.getPaddingTop();
                    int paddingBottom = this.A0.getPaddingBottom();
                    y5();
                    if (this.A0.getPaddingTop() != paddingTop || this.A0.getPaddingBottom() != paddingBottom) {
                        O7();
                    }
                    this.A0.setTopGlowOffset((int) ((this.R9 - this.T9) - gl.M(4.0f)));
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
                    if (!i8() && !this.R4 && this.yb == 0 && this.c8 != null && this.A0 != null && ((ns1Var = this.e2) == null || ns1Var.getVisibility() != 0)) {
                        this.A0.scrollBy(0, (int) (f3 - this.R9));
                    }
                }
                this.ca = false;
                h31 h31Var = h31.x;
                if (h31Var != null && (l21Var = h31Var.e) != null) {
                    l21Var.updatePosition();
                }
                y5();
            }
        }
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.g4 != 0 || this.s4 != 0 || (chatFull = this.s8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (lgc.z(user) || (this.h == null && ((userFull = this.t8) == null || userFull.ttl_period == 0)))))) {
            p7 p7Var = this.e0;
            if (p7Var != null) {
                p7Var.e(8);
            }
            er1 er1Var = this.p1;
            if (er1Var != null) {
                er1Var.a.a(false, z);
            }
        } else {
            p7 p7Var2 = this.e0;
            if (p7Var2 != null) {
                p7Var2.e(0);
            }
            er1 er1Var2 = this.p1;
            if (er1Var2 != null) {
                er1Var2.a.a(true, z);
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
        er1 er1Var3 = this.p1;
        if (er1Var3 != null) {
            TLRPC.Chat chat2 = this.e;
            if ((chat2 != null && chat2.linked_community_id != 0) || ((user2 = this.f) != null && user2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            er1Var3.setCommunityItemVisible(z2);
            final er1 er1Var4 = this.p1;
            TLRPC.Chat chat3 = this.e;
            if (chat3 != null && (chat3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = er1Var4.F;
            ImageView imageView2 = er1Var4.E;
            if (imageView2 != null && imageView != null) {
                er1Var4.n0 = z3;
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
                                    er1 er1Var5 = er1Var4;
                                    if (!z5) {
                                        er1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        er1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    er1 er1Var6 = er1Var4;
                                    if (!z6) {
                                        er1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        er1Var6.getClass();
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
                                    er1 er1Var5 = er1Var4;
                                    if (!z5) {
                                        er1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        er1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    er1 er1Var6 = er1Var4;
                                    if (!z6) {
                                        er1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        er1Var6.getClass();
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
            if (!chatFull2.can_delete_channel && ae2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || ae2.t0(chat4)) {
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
            yo0 yo0Var = new yo0(getParentActivity(), this.Da);
            this.k2 = yo0Var;
            this.b1.addView(yo0Var, rxe.o(-1, -2));
            this.b1.i(10, this.k2);
            this.b1.h(this.k2);
        }
    }

    public final ArrayList Q6() {
        xt1 xt1Var = this.D0;
        if (xt1Var != null) {
            return xt1Var.Q;
        }
        return null;
    }

    public final boolean Q7() {
        if (this.g2 != null && this.s4 == 0) {
            return true;
        }
        return false;
    }

    public final void Q8(ArrayList arrayList, long j, cz9 cz9Var, boolean z, int i) {
        if (z) {
            kca.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            gl.e3(new io0(this, j, (byte) 3), 400L);
            cz9Var.dismiss();
        }
    }

    public final void Q9(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        xp8 xp8Var = new xp8(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            xp8Var.u2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        ne0 ne0Var = new ne0(getParentActivity());
        tl tlVar = new tl(gl.M(160.0f), 4, ne0Var, false);
        ne0Var.setImageDrawable(tlVar);
        ne0Var.addOnAttachStateChangeListener(new tp1(tlVar, (byte) 0));
        tlVar.j(j, false);
        xp8Var.v2 = true;
        xp8Var.s2 = ne0Var;
        showDialog(xp8Var);
    }

    public final void Qa(View view, float f, float f2, boolean z) {
        z77 z77Var;
        int i;
        int i2;
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            z77Var = yc2Var.getMessageObject();
            yc2Var.h1 = f;
            yc2Var.i1 = f2;
            q67 q67Var = yc2Var.gb;
            float f3 = yc2Var.i1;
            q67Var.h = yc2Var.getTranslationX() + f;
            q67Var.i = f3;
            q67Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof rl1) {
            z77Var = ((rl1) view).getMessageObject();
        } else {
            z77Var = null;
        }
        int Y6 = Y6(z77Var);
        if ((z77Var == null || ((i2 = z77Var.D) != 30 && i2 != 18 && i2 != 25)) && Y6 >= 2 && Y6 != 20 && Y6 != 21) {
            if (z77Var == null || ((i = z77Var.D) != 27 && i != 30 && !z77Var.W4() && !z77Var.q4() && !z77.c3(z77Var.k))) {
                C4(z77Var, z, true);
                Ic();
                Ed(false);
            }
        }
    }

    public final void Qb() {
        z77 z77Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.o6;
            if (z77Var == null && sparseArrayArr[i].size() != 0) {
                z77Var = (z77) this.G6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        if (getParentActivity() != null && z77Var != null && ((z77.Q4(z77Var.k) || z77Var.g4()) && z77Var.F0() != null)) {
            TLRPC.Document F0 = z77Var.F0();
            ud4.H(this.currentAccount);
            File L = ud4.L(F0, null, false, true);
            TLRPC.Message message = z77Var.k;
            if (message != null && message.attachPath != null && (L == null || !L.exists())) {
                L = new File(z77Var.k.attachPath);
            }
            if (L != null && L.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!z77.K4(z77Var.k) && !z77Var.g4()) {
                    intent.setType(z77Var.t1());
                } else {
                    intent.setType("video/mp4");
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    try {
                        Activity parentActivity = getParentActivity();
                        StringBuilder sb = new StringBuilder();
                        org.telegram.messenger.a.d();
                        sb.append("org.telegram.messenger.beta");
                        sb.append(".provider");
                        intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity, sb.toString(), L));
                        intent.setFlags(1);
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(L));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, ue6.M0(2131745179, null)), 500);
            }
        }
        A7();
        ed(0, true);
        Ed(false);
        rd();
    }

    public final void Qc(boolean z) {
        fl6 fl6Var;
        ArrayList arrayList;
        boolean z2;
        xt1 xt1Var;
        xt1 xt1Var2;
        u77 u77Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        z77 z77Var;
        ArrayList arrayList2 = new ArrayList(nv6.d0(this.currentAccount).Z0);
        if (this.Lb == null) {
            this.Lb = new fl6();
        }
        fl6 fl6Var2 = this.Kb;
        if (fl6Var2 == null) {
            this.Kb = new fl6();
        } else {
            fl6Var2.b();
        }
        this.D0.Q.clear();
        this.Lb.b();
        fl6 fl6Var3 = null;
        fl6 fl6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            fl6Var = this.P6;
            arrayList = this.M6;
            z2 = true;
            if (i >= size) {
                break;
            }
            z77 z77Var2 = (z77) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    z77Var = (z77) arrayList.get(i2);
                    if (z77.B0(z77Var.k) == z77.B0(z77Var2.k) && z77Var.e1() == z77Var2.e1()) {
                        break;
                    }
                    i2++;
                } else {
                    z77Var = null;
                    break;
                }
            }
            if (z77Var2.m1 == 0) {
                if (z77Var == null) {
                    z77Var2.K(true);
                } else {
                    z77Var2.z0 = z77Var.z0;
                    z77Var2.y0 = z77Var.y0;
                }
            }
            if (z77Var != null) {
                z77Var2.n2 = z77Var.n2;
                if (this.D0.O && z77Var2.m1 != 0) {
                    z77Var.N(z77Var2);
                } else {
                    z77Var2.N(z77Var);
                }
            } else if (z77Var2.m1 == 0) {
                int i3 = Gd;
                Gd = i3 + 1;
                z77Var2.m1 = i3;
            }
            z77Var2.W2 = null;
            TLRPC.Message message2 = z77Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            z77Var2.O3();
            if (z77Var2.z2()) {
                u77 u77Var2 = (u77) fl6Var.f(z77Var2.d1());
                if (u77Var2 == null) {
                    u77Var2 = new u77();
                    u77Var2.n = this.pb;
                    long c1 = z77Var2.c1();
                    u77Var2.a = c1;
                    fl6Var.k(c1, u77Var2);
                } else if (fl6Var3 == null || fl6Var3.h(z77Var2.c1()) < 0) {
                    if (fl6Var4 == null) {
                        fl6Var4 = new fl6();
                    }
                    fl6Var4.k(z77Var2.c1(), u77Var2);
                }
                ArrayList arrayList3 = u77Var2.d;
                if (fl6Var3 == null) {
                    fl6Var3 = new fl6();
                }
                fl6Var3.k(u77Var2.a, u77Var2);
                if (u77Var2.d(z77Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((z77) arrayList3.get(i4)).e1() != z77Var2.e1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(z77Var2);
                            break;
                        }
                    }
                }
            } else if (z77Var2.d1() != 0) {
                z77Var2.k.grouped_id = 0L;
                z77Var2.e = 0L;
            }
            this.D0.Q.add(z77Var2);
            this.Lb.k(z77Var2.e1(), z77Var2);
            i++;
        }
        if (fl6Var3 != null) {
            for (int i5 = 0; i5 < fl6Var3.m(); i5++) {
                u77 u77Var3 = (u77) fl6Var3.n(i5);
                Collections.sort(u77Var3.d, new sa((byte) 20));
                u77Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.F3 != null && TextUtils.isEmpty(this.I3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                z77 z77Var3 = (z77) arrayList.get(i6);
                if (z77Var3 != null && (message = z77Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= z77Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.F3.f(z77Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(z77Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            z77 z77Var4 = (z77) arrayList4.get(i8);
            if (!this.Lb.d(z77Var4.e1())) {
                z77Var4.W2 = null;
                TLRPC.Message message3 = z77Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.D0.Q.add(z77Var4);
                this.Lb.k(z77Var4.e1(), z77Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.D0.Q.size();
            xt1Var = this.D0;
            if (i9 >= size2) {
                break;
            }
            z77 z77Var5 = (z77) xt1Var.Q.get(i9);
            if (z77Var5.z2() && (u77Var = (u77) fl6Var.f(z77Var5.c1())) != null) {
                ArrayList arrayList5 = u77Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    z77 z77Var6 = (z77) arrayList5.get(size3);
                    if (z77Var6 != z77Var5 && !this.Lb.d(z77Var6.e1())) {
                        this.D0.Q.add(i9, z77Var6);
                        this.Lb.k(z77Var6.e1(), z77Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(xt1Var.Q, new sa((byte) 21));
        z77 z77Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.D0.Q.size();
            xt1Var2 = this.D0;
            if (i10 >= size4) {
                break;
            }
            z77 z77Var8 = (z77) xt1Var2.Q.get(i10);
            if (this.pb && z77Var8 != null && i10 == 0) {
                Ua(i10, z77Var8);
                i10++;
            }
            if (!this.pb && z77Var7 != null && z77Var8.X != z77Var7.X) {
                Ua(i10, z77Var7);
                i10++;
            }
            fl6 fl6Var5 = this.Kb;
            int i11 = z77Var8.X;
            ArrayList arrayList6 = (ArrayList) fl6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = nf4.t(this.Kb, i11);
            }
            arrayList6.add(z77Var8);
            if (this.pb && z77Var7 != null && i11 != z77Var7.X) {
                Ua(i10, z77Var8);
                i10++;
            }
            if (!this.pb && i10 >= this.D0.Q.size() - 1) {
                Ua(this.D0.Q.size(), z77Var8);
                i10++;
            }
            i10++;
            z77Var7 = z77Var8;
        }
        xt1Var2.P = nv6.d0(this.currentAccount).Z1();
        if (z) {
            this.D0.O();
            this.D0.J(true);
            if (this.D0.O ? getMediaDataController().M0 == 0 || !this.D0.Q.isEmpty() : !this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                z2 = false;
            }
            qc(z2);
            if (this.A0 != null) {
                T5(false);
                if (this.D0.O ? getMediaDataController().M0 != 0 || !this.D0.Q.isEmpty() : this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                    this.f1.setVisibility(8);
                    this.A0.setEmptyView(null);
                    return;
                }
                this.A0.setEmptyView(this.f1);
                jr1 jr1Var = this.A0;
                jr1Var.O0(jr1Var.C1());
            }
        }
    }

    public final void R4() {
        if (this.ob) {
            return;
        }
        if (a8()) {
            gl.V2(getParentActivity(), this.classGuid);
        } else {
            gl.W2(getParentActivity(), this.classGuid);
        }
    }

    public final void R5() {
        if (getParentActivity() != null && getParentActivity() != null && this.Y1 == null) {
            r41 r41Var = new r41(this, getParentActivity(), this, this.Da, (byte) 1);
            this.Y1 = r41Var;
            r41Var.a1 = a();
            r41 r41Var2 = this.Y1;
            r41Var2.o1 = true;
            r41Var2.d3 = new ft1(this);
        }
    }

    public final j15 R6() {
        ov1 ov1Var = this.Ca;
        if (ov1Var != null) {
            return ov1Var.R6();
        }
        return this.glassEngine;
    }

    public final void R8(fv0 fv0Var, String str) {
        if (fg7.s1(this.currentAccount).R2(true)) {
            fv0Var.run();
            y01.o(getParentActivity(), str, false, null);
            return;
        }
        ij.l0(getParentActivity(), this.Da, str, true, new vn1((byte) 0, fv0Var, this, str));
    }

    public final void R9(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        f2b v = f2b.v(this.currentAccount, false);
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
                File r0 = gl.r0(null, false);
                if (r0 != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Activity parentActivity = getParentActivity();
                        org.telegram.messenger.a.d();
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
                zd4.g(e, true);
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
                if (ae2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                cc8 cc8Var = new cc8(0, z, true, this);
                if (this.g4 == 9) {
                    cc8Var.J = (byte) 1;
                    cc8Var.K = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !ae2.N(chat) && this.e.slowmode_enabled) {
                        cc8Var.J = (byte) 10;
                        cc8Var.K = true;
                    } else {
                        if (this.H5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        cc8Var.J = b;
                        cc8Var.K = z2;
                    }
                }
                cc8Var.Y = new qr9(this, (byte) 17);
                presentFragment(cc8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File t0 = gl.t0(false);
                    if (t0 != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Activity parentActivity3 = getParentActivity();
                            org.telegram.messenger.a.d();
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
                    zd4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void Rb(int i, z77 z77Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
        String M0 = ue6.M0(2131745140, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                hdVar.U = ue6.M0(2131754054, null);
            } else {
                String l = ksb.l(new StringBuilder("+"), getUserConfig().f().phone, lb8.f());
                TLRPC.User user2 = this.f;
                hdVar.U = gl.T2(ue6.a0("AreYouSureShareMyContactInfoUser", null, 2131754052, l, pw2.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            hdVar.U = ue6.M0(2131754055, null);
        }
        alertDialog$Builder.j(ue6.M0(2131745181, null), new af(this, i, z77Var, (byte) 3));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        showDialog(hdVar);
    }

    public final void Rc() {
        int i;
        qr1 qr1Var = this.n3;
        if (qr1Var == null) {
            return;
        }
        qr1Var.setTranslationX(m7() / 2.0f);
        this.n3.setTranslationY((((this.A0.getTranslationY() + this.R9) + this.Y9) - gl.M(4.0f)) + gl.M(28.0f));
        float i2 = Utilities.i(gl.y1(this.Y9, -this.n3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.n3.setAlpha(this.x3 * i2);
        qr1 qr1Var2 = this.n3;
        if (this.x3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        qr1Var2.setVisibility(i);
        float S1 = gl.S1(0.5f, 1.0f, i2);
        this.n3.setScaleX(S1);
        this.n3.setScaleY(S1);
    }

    public final void S4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.S4():void");
    }

    public final void S5(z77 z77Var, u77 u77Var, boolean z) {
        vm1 vm1Var;
        if (z77Var == null) {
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
        vm1 vm1Var2 = new vm1(this, (byte) 19);
        if (z) {
            vm1Var = new vm1(this, (byte) 20);
        } else {
            vm1Var = null;
        }
        vm1 vm1Var3 = vm1Var;
        ij.y(this, user, chat, encryptedChat, chatFull, j, z77Var, this.o6, u77Var, c, i, null, vm1Var2, vm1Var3, this.Da);
    }

    public final u77 S6(long j) {
        return (u77) this.P6.f(j);
    }

    public final boolean S7() {
        if (!sja.D0 && !this.Mb) {
            return false;
        }
        return true;
    }

    public final void S8(fv0 fv0Var, String str) {
        if (fg7.s1(this.currentAccount).R2(false)) {
            fv0Var.run();
            getParentActivity();
            y01.p(str);
            return;
        }
        ij.l0(getParentActivity(), this.Da, str, false, new vn1((byte) 1, fv0Var, this, str));
    }

    public final void S9(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = ue6.M0(2131746010, null);
        if (ae2.p0(this.e)) {
            i = 2131746014;
        } else {
            i = 2131746015;
        }
        SpannableStringBuilder T2 = gl.T2(ue6.a0(null, null, i, bh3.s(j)));
        if (l.longValue() > 0) {
            str = ue6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        ij.f0(parentActivity, M0, T2, str, ue6.M0(2131751774, null), new tn1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void Sa(int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.Sa(int):void");
    }

    public final boolean Sb() {
        if (T7() && this.F5 == null && this.H5 == null) {
            if (this.g4 != 8 && T7() && this.e != null) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.e.id, 1L);
                if (this.g4 != 8) {
                    if (f != null) {
                        if (f.closed && !ae2.i(this.currentAccount, this.e, f)) {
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
                kq1 kq1Var = new kq1(this, getResourceProvider(), getParentActivity());
                this.i1 = kq1Var;
                c4f.b(kq1Var, 0.02f, 1.2f);
                this.i1.setOnClickListener(new zl1(this, (byte) 14));
            }
            kq1 kq1Var2 = this.i1;
            if (kq1Var2 != null) {
                if (!z) {
                    kq1Var2.setVisibility(8);
                    return;
                }
                kq1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.t8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.t8.business_intro.title)) {
                    i = 2131749247;
                } else {
                    i = 2131749248;
                }
                String a0 = ue6.a0(null, null, i, lgc.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    vw8 vw8Var = new vw8(a0.substring(indexOf2, indexOf));
                    if (vw8Var.c != -1) {
                        vw8Var.c = -1;
                        vw8Var.invalidateSelf();
                    }
                    vw8Var.a(503316480);
                    vw8Var.setBounds(0, 0, vw8Var.getIntrinsicWidth(), gl.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(vw8Var), indexOf2, indexOf, 33);
                }
                this.i1.setCustomText(spannableStringBuilder);
                this.i1.setOverrideTextMaxWidth(kj5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.i1.getParent() != null && (!z || this.i1.getParent() != this.g1)) {
                    ((ViewGroup) this.i1.getParent()).removeView(this.i1);
                }
                if (z) {
                    ViewParent parent = this.i1.getParent();
                    LinearLayout linearLayout = this.g1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.i1, rxe.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
            }
        }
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
                this.m1.addView(this.f1, 3, rxe.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.f1.setTranslationX(m7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.D0.O) {
                TextView textView = new TextView(getParentActivity());
                this.q2 = textView;
                textView.setText(ue6.M0(2131747933, null));
                this.q2.setTextSize(1, 14.0f);
                this.q2.setGravity(17);
                xtb.X(this.q2, zsb.Zc, getResourceProvider());
                this.q2.setBackground(new az9(this.q2, this.m1, gl.M(6.0f), getThemedPaint("paintChatActionBackground")));
                this.q2.setTypeface(gl.o());
                this.q2.setPadding(gl.M(10.0f), gl.M(2.0f), gl.M(10.0f), gl.M(3.0f));
                this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (Z7()) {
                q59 q59Var = new q59(getParentActivity(), this.g4, this.s4, this.f4, getResourceProvider());
                this.j1 = q59Var;
                int M = gl.M(24.0f);
                q59 q59Var2 = this.j1;
                cu1 cu1Var = this.m1;
                Paint themedPaint = getThemedPaint("paintChatActionBackground");
                int i3 = zsb.a;
                q59Var.setBackground(new az9(q59Var2, cu1Var, M, themedPaint));
                this.f1.addView(this.j1, rxe.e(-2, -2, 17));
                this.l1.d(this.j1, this.m1, new cn0((byte) 23), false);
            } else if (this.g4 == 6) {
                Activity parentActivity = getParentActivity();
                TL_account.TL_businessChatLink tL_businessChatLink = this.e4;
                vsb resourceProvider = getResourceProvider();
                ?? linearLayout = new LinearLayout(parentActivity);
                linearLayout.setOrientation(1);
                int i4 = zsb.Zc;
                zsb.v0(i4, resourceProvider);
                zsb.u0(i4);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231101);
                linearLayout.addView(imageView, rxe.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                xtb.X(textView2, i4, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(gl.M(208.0f));
                textView2.setText(gl.T2(ue6.M0(2131752675, null)));
                linearLayout.addView(textView2, rxe.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                xtb.X(textView3, i4, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(gl.M(208.0f));
                String str2 = tL_businessChatLink.link;
                d51[] d51VarArr = d51.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(zsb.Z(503316480, 503316480, 5, 5));
                textView3.setPadding(gl.M(7.0f), 0, gl.M(7.0f), 0);
                textView3.setOnClickListener(new t(tL_businessChatLink, this, (byte) 26));
                linearLayout.addView(textView3, rxe.t(-2, -2, 49, 17, 0, 17, 17));
                this.k1 = linearLayout;
                linearLayout.setBackground(new az9(this.k1, this.m1, gl.M(24.0f), getThemedPaint("paintChatActionBackground")));
                this.f1.addView(this.k1, rxe.e(-2, -2, 17));
            } else if ((this.aa != null && this.f != null && !this.n) || (this.t8 != null && a() != getUserConfig().e() && ((this.t8.contact_require_premium && !getUserConfig().p()) || this.t8.send_paid_messages_stars > f2b.v(this.currentAccount, false).m().amount))) {
                this.h1 = new iq1(this, getParentActivity(), this.currentAccount, this.aa, this.Da);
                Tc();
                this.h1.setListener(new sl1(this, (byte) 0));
                LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                this.g1 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g1.setGravity(17);
                this.g1.addView(this.h1, rxe.e(-2, -2, 17));
                this.f1.addView(this.g1, rxe.e(-1, -2, 17));
                TLRPC.UserFull userFull = this.t8;
                if (userFull != null && (tL_businessIntro2 = userFull.business_intro) != null) {
                    this.h1.c(tL_businessIntro2.title, tL_businessIntro2.description);
                    this.h1.setSticker(this.t8.business_intro.sticker);
                }
                Sc();
            } else if (this.h == null) {
                if (this.x4 && this.g4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    cu1 cu1Var2 = this.m1;
                    mv1 mv1Var = this.Da;
                    LinearLayout linearLayout3 = new LinearLayout(parentActivity2);
                    int M2 = gl.M(18.0f);
                    if (mv1Var != null) {
                        paint = mv1Var.e("paintChatActionBackground");
                    } else {
                        paint = null;
                    }
                    if (paint == null) {
                        paint = zsb.T0("paintChatActionBackground");
                    }
                    int i5 = zsb.a;
                    linearLayout3.setBackground(new az9(linearLayout3, cu1Var2, M2, paint));
                    linearLayout3.setPadding(gl.M(16.0f), gl.M(12.0f), gl.M(16.0f), gl.M(12.0f));
                    linearLayout3.setOrientation(1);
                    ne0 ne0Var = new ne0(parentActivity2);
                    if (zsb.g1(mv1Var)) {
                        i = zsb.Ja;
                    } else {
                        i = zsb.Zc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    vo8.v(textView4, 1, 15.0f);
                    xtb.X(textView4, i, mv1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(gl.M(210.0f));
                    textView4.setText(ue6.M0(2131754257, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    xtb.X(textView5, i, mv1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(gl.M(160.0f));
                    textView5.setText(ue6.M0(2131743668, null));
                    linearLayout3.addView(ne0Var, rxe.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout3.addView(textView4, rxe.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout3.addView(textView5, rxe.r(-2, -2, 1));
                    TLRPC.Document V = nv6.d0(yfc.t0).V("🥳");
                    if (V != null) {
                        flb d = rq3.d(V.thumbs, zsb.c7, 0.2f, false);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        ne0Var.o(iq5.b(V), null, "tgs", d, null);
                    }
                    this.f1.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!i8() && this.g4 == 0 && (((user2 = this.f) != null && user2.self) || ((chat = this.e) != null && chat.creator && !ae2.V(chat)))) {
                    Activity parentActivity3 = getParentActivity();
                    cu1 cu1Var3 = this.m1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    i92 i92Var = new i92(parentActivity3, cu1Var3, i2, this.Da);
                    this.n1 = i92Var;
                    this.f1.addView(i92Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.n1.setStatusText(gl.T2(ue6.M0(2131749184, null)));
                    }
                } else {
                    if (i8() && this.g4 == 0) {
                        str = this.v4 ? ue6.M0(2131747949, null) : ue6.M0(2131747891, null);
                    } else if (this.g4 == 1) {
                        str = ue6.M0(2131747884, null);
                    } else {
                        TLRPC.User user3 = this.f;
                        if (user3 != null) {
                            long j = user3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && fg7.K2(user3)) {
                                str = ue6.M0(2131749295, null);
                            }
                        }
                        if (this.g4 != 8 && ((user = this.f) == null || user.self || user.deleted || this.n)) {
                            str = ue6.M0(2131747916, null);
                        }
                    }
                    if (str == null) {
                        this.h1 = new jq1(this, getParentActivity(), this.currentAccount, this.aa, this.Da);
                        Tc();
                        this.h1.setListener(new sl1(this, (byte) 1));
                        TLRPC.UserFull userFull2 = this.t8;
                        if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null) {
                            this.h1.c(tL_businessIntro.title, tL_businessIntro.description);
                            this.h1.setSticker(this.t8.business_intro.sticker);
                        }
                        LinearLayout linearLayout4 = new LinearLayout(getParentActivity());
                        this.g1 = linearLayout4;
                        linearLayout4.setOrientation(1);
                        this.g1.setGravity(17);
                        this.g1.addView(this.h1, rxe.e(-2, -2, 17));
                        this.f1.addView(this.g1, rxe.e(-1, -2, 17));
                        Sc();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.q2 = textView6;
                    textView6.setText(str);
                    this.q2.setTextSize(1, 14.0f);
                    this.q2.setGravity(17);
                    xtb.X(this.q2, zsb.Zc, getResourceProvider());
                    this.q2.setBackground(new az9(this.q2, this.m1, gl.M(30.0f), getThemedPaint("paintChatActionBackground")));
                    this.q2.setTypeface(gl.o());
                    this.q2.setPadding(gl.M(9.0f), gl.M(2.0f), gl.M(9.0f), gl.M(3.0f));
                    this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.n1 = new i92(getParentActivity(), this.m1, 0, this.Da);
                int i6 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                i92 i92Var2 = this.n1;
                TLRPC.User user4 = this.f;
                if (i6 == 0) {
                    i92Var2.setStatusText(ue6.a0(null, null, 2131751090, lgc.k(user4, true)));
                } else {
                    i92Var2.setStatusText(ue6.a0(null, null, 2131751091, lgc.k(user4, true)));
                }
                this.f1.addView(this.n1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final float T6() {
        ov1 ov1Var = this.Ca;
        if (ov1Var != null) {
            this = ov1Var;
        }
        xr1 xr1Var = this.E1;
        if (xr1Var == null) {
            return 0.0f;
        }
        return xr1Var.b;
    }

    public final boolean T7() {
        if (!ae2.c0(this.e) || this.x4) {
            if (ae2.p0(this.e) && c() == 0 && !this.i4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void T8(java.lang.String r9, defpackage.z77 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.T8(java.lang.String, z77, boolean):void");
    }

    public final void T9(long j, long j2) {
        f2b.v(this.currentAccount, false).z(j, j2, new gn1(this, j, j2, (byte) 0));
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
                if ((eVar instanceof ov1) && ((ov1) eVar).l6 == this.y8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = bh3.B(this.y8);
                long j = this.y8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = bh3.D(j);
                    long j2 = this.y8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                A4();
                presentFragment(new ov1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final void Tb() {
        if (getParentActivity() == null) {
            return;
        }
        p31.b0(this).t(ue6.M0(2131743480, null), this.Da).j();
    }

    public final void Tc() {
        boolean z;
        int i;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        String a0;
        if (this.h1 == null) {
            return;
        }
        String str = null;
        if (ae2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().u1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !ae2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = ue6.a0(null, null, 2131743994, bh3.s(-j2), ue6.E(j, ','));
                } else {
                    a0 = ue6.a0(null, null, 2131743977, bh3.s(-j2));
                }
                SpannableStringBuilder R2 = gl.R2(i4b.T0(a0, 1.0f, null));
                if (i2 > 0) {
                    str = ue6.M0(2131748218, null);
                }
                this.h1.b(true, true, R2, str, new View.OnClickListener(this) {
                    public final ov1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r4;
                        long j3 = j;
                        ov1 ov1Var = this.b;
                        switch (b) {
                            case 0:
                                ov1Var.H9(j3);
                                return;
                            default:
                                ov1Var.I9(j3);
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
                    ab2 ab2Var = this.h1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().M3()) {
                        i = 2131748327;
                    } else {
                        i = 2131748328;
                    }
                    ab2Var.b(z2, false, gl.T2(ue6.a0(null, null, i, bh3.s(this.l6))), ue6.M0(2131748284, null), new i10((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    ab2 ab2Var2 = this.h1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ab2Var2.b(z, false, gl.R2(i4b.T0(ue6.a0(null, null, 2131748326, bh3.s(this.l6), ue6.E(this.t8.send_paid_messages_stars, ',')), 1.0f, null)), ue6.M0(2131748218, null), new View.OnClickListener(this) {
                        public final ov1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r4;
                            long j32 = j3;
                            ov1 ov1Var = this.b;
                            switch (b) {
                                case 0:
                                    ov1Var.H9(j32);
                                    return;
                                default:
                                    ov1Var.I9(j32);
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

    public final boolean U4() {
        boolean z;
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && chatFull.boosts_unrestrict > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            gl.u1(getParentActivity().getCurrentFocus());
            o76.i1(this, this.S1, this.T1, this.l6, false);
        }
        return z;
    }

    public final int U6(z77 z77Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        yc2 yc2Var = this.K9;
        if (yc2Var == null) {
            yc2 yc2Var2 = new yc2(getParentActivity(), this.currentAccount, true, this.bb, this.Da);
            this.K9 = yc2Var2;
            yc2Var = yc2Var2;
        }
        if (this.e == null && !lgc.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        yc2Var.f6 = z2;
        yc2 yc2Var3 = this.K9;
        int i = this.g4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        yc2Var3.h6 = z3;
        if (i == 3 && this.ob) {
            z4 = true;
        } else {
            z4 = false;
        }
        yc2Var3.i6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        yc2Var3.j6 = z5;
        if (ae2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        yc2Var3.k6 = z6;
        this.K9.W6 = Q7();
        this.K9.X6 = d8();
        this.K9.Y6 = c8();
        return this.K9.q0(z77Var, (u77) this.P6.f(z77Var.c1()), z);
    }

    public final boolean U7() {
        return lgc.w(this.f);
    }

    public final void U8(String str) {
        o.c(str, this.currentAccount, this.m1, null, this.Da);
    }

    public final void U9(ArrayList arrayList) {
        l6c l6cVar;
        if (arrayList != null && (l6cVar = this.g2) != null && l6cVar.U) {
            for (int i = 0; i < arrayList.size(); i++) {
                z77 z77Var = (z77) arrayList.get(i);
                if (z77Var != null && z77Var.D == 36) {
                    TLRPC.MessageMedia n1 = z77.n1(z77Var.k);
                    ConcurrentHashMap concurrentHashMap = a6d.a;
                    if (n1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!z77Var.U2) {
                            z77Var.U2 = true;
                            z77Var.n0(null);
                        }
                    }
                }
                if (z77Var != null && z77Var.P2() && !z77Var.O3() && z77Var.c1() != 0 && !z77Var.U2) {
                    z77Var.U2 = true;
                    z77Var.n0(null);
                }
            }
        }
    }

    public final void Ua(int i, z77 z77Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = ue6.u(z77Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(z77Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        z77 z77Var2 = new z77(this.currentAccount, tL_message, false, false);
        z77Var2.D = 10;
        z77Var2.U = 1;
        z77Var2.l0 = true;
        z77Var2.m1 = q7(z77Var.X);
        this.D0.Q.add(i, z77Var2);
    }

    public final void Ub(yc2 yc2Var) {
        if (getParentActivity() != null && yc2Var != null && yc2Var.M9 != null && yc2Var.getPrimaryMessageObject() != null && yc2Var.getPrimaryMessageObject().k != null && yc2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().Y3.getBoolean("bizbothint", false)) {
            getMessagesController().Y3.edit().putBoolean("bizbothint", true).apply();
            if (!this.Jb) {
                this.Jb = true;
                if (this.O1 != null) {
                    return;
                }
                kj5 kj5Var = new kj5(getParentActivity(), 3);
                kj5Var.q(true);
                kj5Var.L = Layout.Alignment.ALIGN_NORMAL;
                kj5Var.d = -1L;
                kj5Var.U = true;
                kj5Var.e = true;
                kj5Var.j(true);
                kj5Var.r(8.0f);
                this.O1 = kj5Var;
                kj5Var.u(gl.T2(ue6.M0(2131748344, null)));
                this.O1.l(this.L);
                kj5 kj5Var2 = this.O1;
                kj5Var2.h = kj5.a(kj5Var2.getText(), this.O1.getTextPaint());
                this.m1.addView(this.O1, rxe.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.m1.post(new xj1(this, yc2Var, (byte) 5));
            }
        }
    }

    public final void Uc(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.Uc(boolean):void");
    }

    public final void V4() {
        yc2 yc2Var;
        mt1 mt1Var;
        int i;
        if (!this.Kc && this.U3 && this.A0.H && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof yc2) {
                        yc2Var = (yc2) childAt;
                        if (yc2Var.getMessageObject() != null && yc2Var.getMessageObject().k != null && yc2Var.getMessageObject().k.video_processing_pending) {
                            if (yc2Var.getCurrentPosition() != null) {
                                if (yc2Var.getMessageObject() != null && (yc2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = yc2Var.getCurrentPosition().l;
                                    if (yc2Var.getMessageObject().O3()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            yc2Var.getLocationInWindow(iArr);
                            float timeY = yc2Var.getTimeY() + iArr[1];
                            if (timeY >= gl.M(240.0f) && timeY <= (gl.q.y - gl.M(25.0f)) - gl.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    yc2Var = null;
                    break;
                }
            }
            if (yc2Var != null) {
                this.Kc = true;
                mt1 mt1Var2 = new mt1(this, getParentActivity());
                mt1Var2.q(true);
                mt1Var2.L = Layout.Alignment.ALIGN_CENTER;
                mt1Var2.d = 3500L;
                mt1Var2.U = true;
                mt1Var2.e = true;
                mt1Var2.h = gl.M(150.0f);
                mt1Var2.r(8.0f);
                this.Q1 = mt1Var2;
                mt1Var2.u(ue6.M0(2131743245, null));
                this.Q1.l(this.L);
                this.m1.addView(this.Q1, rxe.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                yc2Var.getLocationInWindow(iArr);
                this.R1 = yc2Var.getTimeY() + iArr[1];
                this.Q1.setTranslationY(((-mt1Var.getTop()) - gl.M(120.0f)) + this.R1);
                this.Q1.p(0.0f, (yc2Var.N9 / 2.0f) + (-gl.M(16.0f)) + iArr[0] + yc2Var.P9);
                this.Q1.w();
                return;
            }
            gl.r(new yy(this, (byte) 11));
            gl.e3(new yy(this, (byte) 11), 2000L);
        }
    }

    public final void V5() {
        if (this.X3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.g4;
        if (i == 3) {
            tL_message.message = ue6.M0(2131745614, null);
        } else if (i == 9) {
            tL_message.message = ue6.M0(2131742443, null);
        } else {
            tL_message.message = ue6.M0(2131752644, null);
        }
        tL_message.id = 0;
        z77 z77Var = new z77(this.currentAccount, tL_message, false, false);
        this.X3 = z77Var;
        z77Var.D = 10;
        z77Var.U = 1;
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
            intent.putExtra("sms_body", pw2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void V9() {
        this.R4 = true;
        if (this.E6) {
            ui7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new x30(messagesStorage, c(), this.l6, new qn1(this, (byte) 1), (byte) 11));
            return;
        }
        ui7 messagesStorage2 = getMessagesStorage();
        TLRPC.TL_messages_getUnreadMentions tL_messages_getUnreadMentions = new TLRPC.TL_messages_getUnreadMentions();
        tL_messages_getUnreadMentions.peer = getMessagesController().j1(this.l6);
        tL_messages_getUnreadMentions.limit = 1;
        if (this.x4) {
            tL_messages_getUnreadMentions.top_msg_id = (int) this.s4;
            tL_messages_getUnreadMentions.flags |= 1;
        }
        tL_messages_getUnreadMentions.add_offset = this.D6 - 1;
        getConnectionsManager().sendRequest(tL_messages_getUnreadMentions, new pl(this, messagesStorage2, (byte) 15));
    }

    public final void Va(Bundle bundle, z77 z77Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && ae2.V(chat) && !ae2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().M0(Long.valueOf(this.e.linked_monoforum_id)) != null && !ae2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                fg7 messagesController = getMessagesController();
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
        TLRPC.Message message = z77Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = bh3.n(peer);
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
            if (!chat.in_news && ae2.r0(chat)) {
                i3 = zsb.Ji;
            } else {
                i3 = zsb.Fi;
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
                fs1 fs1Var = this.E0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fs1Var, property, 0.1f);
                fs1 fs1Var2 = this.E0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fs1Var2, property2, 0.1f);
                fs1 fs1Var3 = this.E0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(fs1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.J0, property, 1.0f), ObjectAnimator.ofFloat(this.J0, property2, 1.0f), ObjectAnimator.ofFloat(this.J0, property3, 1.0f));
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
        fs1 fs1Var4 = this.E0;
        if (!z && !this.F0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        fs1Var4.setVisibility(i2);
        t96 t96Var = this.G0;
        if (z || !this.F0) {
            i4 = 4;
        }
        t96Var.setVisibility(i4);
        fs1 fs1Var5 = this.E0;
        if (!z && !this.F0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        fs1Var5.setScaleX(f3);
        t96 t96Var2 = this.G0;
        if (!z && this.F0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        t96Var2.setScaleX(f4);
        fs1 fs1Var6 = this.E0;
        if (!z && !this.F0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        fs1Var6.setScaleY(f5);
        t96 t96Var3 = this.G0;
        if (!z && this.F0) {
            f8 = 1.0f;
        }
        t96Var3.setScaleY(f8);
        fs1 fs1Var7 = this.E0;
        if (!z && !this.F0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        fs1Var7.setAlpha(f6);
        t96 t96Var4 = this.G0;
        if (!z && this.F0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        t96Var4.setAlpha(f7);
    }

    public final void Vc() {
        z77 z77Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                jr1 jr1Var = this.A0;
                if (jr1Var != null) {
                    int childCount = jr1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.A0.getChildAt(i);
                        if (childAt instanceof yc2) {
                            z77Var = ((yc2) childAt).getMessageObject();
                        } else {
                            z77Var = null;
                        }
                        if (z77Var != null && z77Var.e1() < 0) {
                            long j = z77Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.z();
                return;
            }
            z77 z77Var2 = SecretMediaViewer.d().g0;
            if (z77Var2 != null && !z77Var2.N3()) {
                MediaController.z();
                z77Var2.e1();
            }
        }
    }

    public final void W4(boolean z) {
        if (this.f7 == 0) {
            if (z && !this.g7.isEmpty()) {
                this.f7 = System.currentTimeMillis();
            } else {
                this.f7 = 1L;
            }
            f8();
            jr1 jr1Var = this.A0;
            if (jr1Var != null) {
                jr1Var.invalidate();
            }
        }
    }

    public final void W5() {
        if (this.Y3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = ue6.M0(2131742444, null);
        tL_message.id = 0;
        z77 z77Var = new z77(this.currentAccount, tL_message, false, false);
        this.Y3 = z77Var;
        z77Var.D = 10;
        z77Var.U = 1;
    }

    public final u9a W6() {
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
        return new u9a(obj);
    }

    public boolean W7() {
        if (this.m1.getKeyboardHeight() > gl.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void W8(TLRPC.ReactionCount reactionCount) {
        L5(true);
        g1a.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Da);
    }

    public final void W9(boolean z) {
        TLRPC.Chat chat;
        if (this.Ga == null && (chat = this.e) != null && ae2.k(chat) && this.a0 != null && !ae2.p0(this.e)) {
            TLRPC.TL_channels_sendAsPeers L1 = getMessagesController().L1(this.l6, false);
            this.Ga = L1;
            if (L1 != null) {
                this.a0.I2(false, z);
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
        String M0 = ue6.M0(2131752686, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131752687, null);
        alertDialog$Builder.j(ue6.M0(2131751363, null), new sd(runnable, (byte) 5));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            xtb.X(textView, zsb.q7, getResourceProvider());
        }
    }

    public final void Wc(z77 z77Var, boolean z) {
        if (this.D0 == null) {
            return;
        }
        getNotificationCenter().d(new kd7(this, z77Var, z, (byte) 9));
    }

    public final void X4(CharSequence charSequence) {
        boolean z;
        TLRPC.WebPage webPage;
        z77 z77Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        z77 z77Var2 = this.H5;
        if (z77Var2 != null && (message = z77Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.x5 != null && z77Var2 != null) {
            int i = z77Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.Y5) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            gl.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (d87.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                    }
                }
                if (z) {
                    this.Y5 = null;
                    as1 as1Var = this.a0;
                    if (as1Var != null) {
                        as1Var.M3 = null;
                        as1Var.N3 = true;
                    }
                    d87 d87Var = this.x5;
                    if (d87Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = as1Var.getFieldText();
                        z77 z77Var3 = this.F5;
                        if (z77Var3 == this.m4) {
                            z77Var = null;
                        } else {
                            z77Var = z77Var3;
                        }
                        d87Var.e(i2, null, fieldText, z77Var, this.D5, this.H5);
                    }
                    A6();
                    C6();
                }
            }
        }
    }

    public final boolean X5(android.view.View r91, boolean r92, boolean r93, float r94, float r95, boolean r96, boolean r97, boolean r98) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.X5(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final boolean X7() {
        if (ae2.V(this.e) && !i8() && this.g4 == 0 && getMessagesController().E3()) {
            return true;
        }
        return false;
    }

    public final void X8(yc2 yc2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        hx5 L = hx5.L(this, yc2Var);
        cz9 cz9Var = new cz9(getParentActivity(), this.Da);
        L.p = new rm1(cz9Var, (byte) 0);
        if (z && getMessagesController().l4.v0.f) {
            L.b(2131231281, ue6.M0(2131742640, null), new vl1(this, str, (byte) 4), false);
        }
        L.b(2131232111, ue6.M0(2131742795, null), new an1(this, cz9Var, str, (byte) 1), false);
        if (z) {
            L.b(2131232362, ue6.M0(2131742513, null), new vl1(this, str, (byte) 5), false);
            L.k();
            TLRPC.User user = userArr[0];
            if (user != null) {
                L.j(this.currentAccount, user.id, new xj1(this, userArr, (byte) 6));
            } else {
                L.p(13, -1, ue6.M0(2131742841, null));
            }
        }
        cz9Var.e(L);
        cz9Var.f(yc2Var, characterStyle, null, false);
        showDialog(cz9Var);
    }

    public final void X9(z77 z77Var, boolean z, boolean z2) {
        if (z77Var != null && z77Var.q4()) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = z77Var.R0;
            tL_messages_clickSponsoredMessage.media = z;
            tL_messages_clickSponsoredMessage.fullscreen = z2;
            getConnectionsManager().sendRequest(tL_messages_clickSponsoredMessage, null);
        }
    }

    public final void Xa() {
        mr1 mr1Var;
        if (this.yb != 0 && !this.wb && (mr1Var = this.C0) != null) {
            mr1Var.G = true;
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
            jm9.o(textPaint, gl.M(15.0f));
            int i3 = 0;
            SpannableStringBuilder T2 = gl.T2(ue6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, gl.M(120.0f), TextUtils.TruncateAt.END)));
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
                p31 b0 = p31.b0(this);
                b0.getClass();
                hi8 hi8Var = new hi8(b0.X(), b0.c, null, T2);
                hi8Var.c.f(i3, 24, 24, null);
                h31 b = b0.b(hi8Var, 1780);
                b.l = true;
                l21 l21Var = b.e;
                l21Var.pillStyle = true;
                l21Var.f();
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
            p31 b02 = p31.b0(this);
            b02.getClass();
            h31 b2 = b02.b(new hi8(b02.X(), b02.c, mutate, T2), 1780);
            b2.l = true;
            l21 l21Var2 = b2.e;
            l21Var2.pillStyle = true;
            l21Var2.f();
            b2.a = 1313167187;
            b2.j();
        }
    }

    public final void Xc(z77 z77Var, boolean z) {
        z77 z77Var2;
        if (this.D0 != null && this.fragmentView != null) {
            u77 u77Var = (u77) this.P6.f(z77Var.c1());
            if (u77Var != null) {
                ArrayList arrayList = u77Var.d;
                lr1 lr1Var = this.B0;
                if (lr1Var != null) {
                    lr1Var.U(u77Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((z77) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((z77) arrayList.get(i)).H = true;
                    }
                }
                this.D0.J(true);
                return;
            }
            z77 z77Var3 = (z77) this.G6[0].get(z77Var.e1());
            if (z) {
                z77Var.M1 = true;
                z77Var.H = true;
            }
            if (this.D0.O) {
                fl6 fl6Var = this.Lb;
                if (fl6Var != null) {
                    z77Var2 = (z77) fl6Var.f(z77Var.e1());
                } else {
                    z77Var2 = null;
                }
                int indexOf = this.D0.Q.indexOf(z77Var2);
                if (z77Var2 != null && z) {
                    z77Var2.M1 = true;
                    z77Var2.H = true;
                }
                if (indexOf >= 0) {
                    xt1 xt1Var = this.D0;
                    xt1Var.g(xt1Var.K + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.M6.indexOf(z77Var3);
            if (indexOf2 >= 0) {
                xt1 xt1Var2 = this.D0;
                xt1Var2.g(xt1Var2.K + indexOf2);
            }
        }
    }

    public final void Y4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.Y4():void");
    }

    public final int Y6(defpackage.z77 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.Y6(z77):int");
    }

    public final boolean Y7() {
        if (this.e != null) {
            return getMessagesController().m2(this.e);
        }
        fg7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.t8;
        messagesController.getClass();
        return fg7.Q2(userFull);
    }

    public final void Y8(Object[] objArr, q9b q9bVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                p31 p31Var = new p31(q9bVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744493;
                } else {
                    i = 2131744494;
                }
                h31 q = p31Var.q(document, ue6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final qq1 Y9(yc2 yc2Var, CharacterStyle characterStyle) {
        x01 x01Var = this.tc;
        if (x01Var != null) {
            x01Var.a(true);
            this.tc = null;
        }
        if (characterStyle != null && yc2Var != null && yc2Var.getMessageObject() != null) {
            qq1 qq1Var = new qq1(this, yc2Var.getMessageObject().e1(), characterStyle, yc2Var, (byte) 0);
            this.tc = qq1Var;
            return qq1Var;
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
        ed(0, true);
        nv6 mediaDataController = getMediaDataController();
        long a = a();
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull == null) {
            i = 0;
        } else {
            i = chatFull.pinned_msg_id;
        }
        mediaDataController.T0(0, i, a);
        this.f5 = true;
        fd();
    }

    public final void Yb() {
        TLRPC.Chat chat = this.e;
        if (chat != null) {
            boolean n0 = ae2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (ae2.N(chat2)) {
                    df5 df5Var = new df5(a());
                    df5Var.m0 = this;
                    presentFragment(df5Var);
                    return;
                }
                return;
            } else if (ae2.w(1, chat2)) {
                ki1 ki1Var = new ki1(a());
                ki1Var.m0 = this;
                presentFragment(ki1Var);
                return;
            } else {
                return;
            }
        }
        this.Aa = new rf2(this, this.Da);
        this.A0.setOnInterceptTouchListener(new cn0((byte) 24));
        Hb(this.m1, false);
        showDialog(this.Aa, new yl1(this, (byte) 1));
    }

    public final void Yc() {
        m8 m8Var;
        int i;
        if (this.h != null) {
            return;
        }
        jr1 jr1Var = this.A0;
        sr1 sr1Var = this.X1;
        if ((sr1Var != null && sr1Var.K) || ((m8Var = this.i9) != null && m8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        jr1Var.setImportantForAccessibility(i);
    }

    public final void Z4(boolean z) {
        TLRPC.ChatFull chatFull;
        String str;
        yd2 yd2Var = this.p8;
        if (yd2Var != null && (((str = this.z8) != null || this.A8) && this.f6)) {
            aqc.l(this.e, str, this.r8, Boolean.valueOf(!yd2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z8 = null;
            this.A8 = false;
            return;
        }
        if (this.z8 != null && z && (chatFull = this.s8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            et2.u(null, 2131748659, p31.b0(this), 2131624080, 36);
            this.z8 = null;
        }
        this.q8 = !this.f6;
    }

    public final ki8 Z5(View view, zi1 zi1Var) {
        wl0 wl0Var;
        e25 e25Var;
        ml0 k;
        qqa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        g25 g25Var = this.K;
        if (g25Var != null) {
            g25 g25Var2 = this.J;
            if (g25Var2 == null) {
                g25Var2 = g25Var;
            }
            e25 e25Var2 = new e25(g25Var2, g25Var);
            wl0Var = new wl0(e25Var2, e25Var2, e25Var2);
            wl0Var.k = true;
            wl0Var.j = R6();
            xnc xncVar = this.l1;
            ov1 ov1Var = this.Ca;
            if (ov1Var == null) {
                ov1Var = this;
            }
            cu1 cu1Var = ov1Var.m1;
            wl0Var.h = xncVar;
            wl0Var.i = cu1Var;
            wl0Var.g = this.F;
            e25Var = e25Var2;
        } else {
            wl0Var = this.M;
            e25Var = null;
        }
        wl0 wl0Var2 = wl0Var;
        if (wl0Var2 == null) {
            return null;
        }
        a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = ezd.k(this.Da);
        }
        return new ki8(getParentActivity(), view, zi1Var, simpleMenuOverlay, wl0Var2, e25Var, k, this.x, this.Da);
    }

    public final int Z6() {
        wn5 wn5Var = this.parentLayout;
        int i = 0;
        if (wn5Var == null || wn5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof ov1) && ((ov1) eVar).l6 == this.l6) {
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
        wn5 wn5Var = this.parentLayout;
        if (wn5Var == null) {
            return;
        }
        e backgroundFragment = wn5Var.getBackgroundFragment();
        if (backgroundFragment instanceof ov1) {
            ov1 ov1Var = (ov1) backgroundFragment;
            if (ov1Var.a() == this.l6) {
                finishFragment();
                ov1Var.J(i, 0, 0, 0, true, true);
                return;
            }
        }
        presentFragment(ea(i, this.l6));
    }

    public final void Z9(z77 z77Var) {
        if (z77Var != null && z77Var.q4() && !z77Var.u0) {
            z77Var.u0 = true;
            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
            tL_messages_viewSponsoredMessage.random_id = z77Var.R0;
            getConnectionsManager().sendRequest(tL_messages_viewSponsoredMessage, null);
            getMessagesController().getClass();
        }
    }

    public final void Za(z77 z77Var) {
        if (z77Var == this.Fc) {
            this.Fc = null;
            xd(true);
            return;
        }
        cg7 N1 = getMessagesController().N1(this.l6);
        if (N1 != null) {
            N1.a.remove(z77Var);
        }
    }

    public final void Zb(boolean r31, defpackage.z77 r32, defpackage.z77 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.dv1 r38, boolean r39, long r40, defpackage.la7 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.Zb(boolean, z77, z77, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, dv1, boolean, long, la7, boolean):void");
    }

    public final void Zc(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.D0.M((z77) arrayList.get(i), false, z);
        }
    }

    public long a() {
        return this.l6;
    }

    public final void a5() {
        TLRPC.ChatFull N0;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        if (this.N1 == null && ae2.n0(this.e) && (N0 = getMessagesController().N0(this.e.id)) != null && this.a0 != null && getParentActivity() != null && (stickerSet = N0.emojiset) != null) {
            es1 es1Var = this.d1;
            if (es1Var == null || es1Var.getVisibility() != 0) {
                mj5 mj5Var = mj5.n;
                if (mj5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (a0 = getMediaDataController().a0(stickerSet)) != null && !a0.documents.isEmpty()) {
                        j = a0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        mj5Var.b();
                        kj5 kj5Var = new kj5(getParentActivity(), 3);
                        this.N1 = kj5Var;
                        kj5Var.j(true);
                        this.N1.q(true);
                        kj5 kj5Var2 = this.N1;
                        kj5Var2.L = Layout.Alignment.ALIGN_CENTER;
                        kj5Var2.r(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new gm(j, this.N1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new zcc(gl.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.N1.u(gl.H2(ue6.M0(2131749188, null), spannableStringBuilder, "%s"));
                        kj5 kj5Var3 = this.N1;
                        kj5Var3.h = kj5.a(kj5Var3.getText(), this.N1.getTextPaint());
                        kj5 kj5Var4 = this.N1;
                        kj5Var4.d = -1L;
                        kj5Var4.setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
                        this.N1.l(this.L);
                        gl.e3(new yy(this, (byte) 6), 300L);
                    }
                }
            }
        }
    }

    public final void a6() {
        if (this.h == null && this.M2 == null && getParentActivity() != null) {
            at1 at1Var = new at1(this, getParentActivity());
            this.M2 = at1Var;
            at1Var.setTag(1);
            this.b1.addView(this.M2, rxe.o(-1, 48));
            this.b1.i(1, this.M2);
            this.b1.h(this.M2);
            this.M2.setOnClickListener(new zl1(this, (byte) 11));
            this.M2.setEnabled(!isInPreviewMode());
            this.M2.setBackground(zsb.L0(false));
            si8 si8Var = new si8(getParentActivity(), this.Da);
            this.O2 = si8Var;
            this.M2.addView(si8Var, rxe.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.M2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.U2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.U2.setTextColor(getThemedColor(zsb.We));
            this.U2.setTypeface(gl.o());
            this.M2.addView(this.U2, rxe.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                nv1 nv1Var = new nv1(this, getParentActivity());
                nv1[] nv1VarArr = this.R2;
                nv1VarArr[i] = nv1Var;
                nv1Var.setTextSize(14);
                xtb.W(nv1VarArr[i], zsb.We, getResourceProvider());
                nv1VarArr[i].setTypeface(gl.o());
                this.M2.addView(nv1VarArr[i], rxe.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                bt1 bt1Var = new bt1((byte) 0, getParentActivity(), this);
                ara[] araVarArr = this.S2;
                araVarArr[i] = bt1Var;
                bt1Var.setTextSize(14);
                xtb.W(araVarArr[i], zsb.Xe, getResourceProvider());
                this.M2.addView(araVarArr[i], rxe.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                cv1 cv1Var = new cv1(this, getParentActivity());
                cv1[] cv1VarArr = this.T2;
                cv1VarArr[i] = cv1Var;
                this.M2.addView(cv1Var, rxe.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                ct1 ct1Var = new ct1(getParentActivity());
                ne0[] ne0VarArr = this.Q2;
                ne0VarArr[i] = ct1Var;
                ct1Var.setBlurAllowed(true);
                ne0VarArr[i].setRoundRadius(gl.M(2.0f));
                this.M2.addView(ne0VarArr[i], rxe.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    nv1VarArr[i].setVisibility(4);
                    cv1VarArr[i].setVisibility(4);
                    araVarArr[i].setVisibility(4);
                    ne0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.a3 = imageView;
            imageView.setImageResource(2131232305);
            ImageView imageView2 = this.a3;
            int i2 = zsb.Ue;
            vsb resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            xtb.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.a3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.a3.setContentDescription(ue6.M0(2131754718, null));
            this.a3.setVisibility(4);
            this.a3.setAlpha(0.0f);
            this.a3.setScaleX(0.4f);
            this.a3.setScaleY(0.4f);
            ImageView imageView4 = this.a3;
            int i3 = zsb.x7;
            xtb.R(imageView4, zsb.f0(getThemedColor(i3) & 436207615, 1, -1), null, xtb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.a3, rxe.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.a3.setOnClickListener(new zl1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.Y2 = imageView5;
            imageView5.setImageResource(2131231990);
            xtb.s(this.Y2, i2, getResourceProvider(), mode);
            this.Y2.setScaleType(scaleType);
            this.Y2.setVisibility(8);
            this.Y2.setContentDescription(ue6.M0(2131751998, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Da);
            this.Z2 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.Z2.setSize(gl.M(16.0f));
            this.Z2.setStrokeWidth(2.0f);
            this.Z2.setProgressColor(getThemedColor(zsb.Ve));
            this.M2.addView(this.Z2, rxe.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            xtb.R(this.Y2, zsb.f0(getThemedColor(i3) & 436207615, 1, gl.M(14.0f)), null, xtb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.Y2, rxe.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.Y2.setOnClickListener(new zl1(this, (byte) 13));
            dd(false);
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
            tf0 K6 = K6(i, false);
            if (K6 instanceof yc2) {
                yc2 yc2Var = (yc2) K6;
                l99 l99Var = yc2Var.O;
                TLRPC.MessagePeerReaction K1 = yc2Var.getMessageObject().K1();
                if (K1 != null && (l99Var.H || K1.big)) {
                    g99.d(this, null, K6, null, 0.0f, 0.0f, k99.d(K1.reaction), this.currentAccount, !K1.big ? 1 : 0);
                    g99.f();
                }
                l99Var.H = false;
                z77 z77Var = yc2Var.Q5;
                if (z77Var != null) {
                    z77Var.g5();
                }
            } else if (K6 instanceof rl1) {
                rl1 rl1Var = (rl1) K6;
                l99 l99Var2 = rl1Var.F0;
                TLRPC.MessagePeerReaction K12 = rl1Var.getMessageObject().K1();
                if (K12 != null && (l99Var2.H || K12.big)) {
                    g99.d(this, null, K6, null, 0.0f, 0.0f, k99.d(K12.reaction), this.currentAccount, !K12.big ? 1 : 0);
                    g99.f();
                }
                l99Var2.H = false;
                z77 z77Var2 = rl1Var.Q0;
                if (z77Var2 != null) {
                    z77Var2.g5();
                }
            }
        }
    }

    public final boolean aa() {
        z77 z77Var;
        km kmVar;
        z77 z77Var2;
        ImageReceiver photoImage;
        km m;
        boolean z;
        yc2 yc2Var;
        boolean z2;
        if (this.A0 != null && ((z77Var = MediaController.z().v0) == null || z77.K4(z77Var.k))) {
            kj5 kj5Var = this.I2;
            ArrayList arrayList = null;
            if (kj5Var != null && kj5Var.W && (yc2Var = this.ac) != null) {
                ImageReceiver photoImage2 = yc2Var.getPhotoImage();
                kmVar = photoImage2.m();
                if (kmVar != null) {
                    z77Var2 = yc2Var.getMessageObject();
                    if (photoImage2.x() + yc2Var.getTop() > this.A0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.O8 = z2;
                } else {
                    z77Var2 = null;
                }
            } else {
                kmVar = null;
                z77Var2 = null;
            }
            if (z77Var2 == null) {
                int childCount = this.A0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof yc2) {
                        yc2 yc2Var2 = (yc2) childAt;
                        z77 messageObject = yc2Var2.getMessageObject();
                        boolean g4 = messageObject.g4();
                        if (!messageObject.f4() && !messageObject.R4() && ((z77.K4(messageObject.k) || g4) && messageObject.r0 == null && (m = (photoImage = yc2Var2.getPhotoImage()).m()) != null)) {
                            float top = childAt.getTop() + photoImage.M0;
                            float f = photoImage.O0 + top;
                            if (f >= 0.0f && top <= this.A0.getMeasuredHeight()) {
                                if (z77Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.O8 = z;
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    z77Var2 = messageObject;
                                    kmVar = m;
                                    break;
                                }
                                z77Var2 = messageObject;
                                kmVar = m;
                            }
                        }
                    }
                    i++;
                }
            }
            if (z77Var2 != null && !MediaController.z().H(z77Var2)) {
                F7(true);
                if (z77Var2.g4()) {
                    boolean V = MediaController.z().V(z77Var2);
                    MediaController z3 = MediaController.z();
                    if (V) {
                        arrayList = i6(z77Var2, false);
                    }
                    z3.u0(arrayList, false);
                    return V;
                }
                sja.C(true);
                z77Var2.b0 = kmVar.n();
                z77Var2.d0 = kmVar.o();
                kmVar.stop();
                if (PhotoViewer.O0(z77Var2)) {
                    PhotoViewer.l9.M();
                }
                return MediaController.z().V(z77Var2);
            }
        }
        return false;
    }

    public final void ab(z77 z77Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(z77Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            xt1 xt1Var = this.D0;
            if (xt1Var != null && !xt1Var.O) {
                xt1Var.s(xt1Var.K + indexOf);
            }
        }
    }

    public final void ac(ArrayList arrayList) {
        Zb(true, null, null, arrayList, null, true, 0, null, false, 0L, null, true);
    }

    public final void ad() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.ad():void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.og));
        hashSet.add(Integer.valueOf(zsb.K5));
        hashSet.add(Integer.valueOf(zsb.A5));
        hashSet.add(Integer.valueOf(zsb.q5));
        hashSet.add(Integer.valueOf(zsb.i5));
        hashSet.add(Integer.valueOf(zsb.h5));
        hashSet.add(Integer.valueOf(zsb.X9));
        hashSet.add(Integer.valueOf(zsb.da));
        hashSet.add(Integer.valueOf(zsb.oa));
        hashSet.add(Integer.valueOf(zsb.ia));
        hashSet.add(Integer.valueOf(zsb.na));
        hashSet.add(Integer.valueOf(zsb.ma));
        hashSet.add(Integer.valueOf(zsb.la));
        hashSet.add(Integer.valueOf(zsb.ka));
        hashSet.add(Integer.valueOf(zsb.ja));
        hashSet.add(Integer.valueOf(zsb.cd));
        hashSet.add(Integer.valueOf(zsb.gg));
        hashSet.add(Integer.valueOf(zsb.ae));
        hashSet.add(Integer.valueOf(zsb.Zd));
        hashSet.add(Integer.valueOf(zsb.J6));
        hashSet.add(Integer.valueOf(zsb.z6));
        hashSet.add(Integer.valueOf(zsb.yf));
        hashSet.add(Integer.valueOf(zsb.A6));
        hashSet.add(Integer.valueOf(zsb.uf));
        hashSet.add(Integer.valueOf(zsb.wf));
        hashSet.add(Integer.valueOf(zsb.vf));
        hashSet.add(Integer.valueOf(zsb.Je));
        hashSet.add(Integer.valueOf(zsb.kg));
        hashSet.add(Integer.valueOf(zsb.Ol));
        hashSet.add(Integer.valueOf(zsb.nf));
        hashSet.add(Integer.valueOf(zsb.Ve));
        hashSet.add(Integer.valueOf(zsb.t7));
        hashSet.add(Integer.valueOf(zsb.w7));
        hashSet.add(Integer.valueOf(zsb.yj));
        hashSet.add(Integer.valueOf(zsb.xj));
        hashSet.add(Integer.valueOf(zsb.zf));
        hashSet.add(Integer.valueOf(zsb.Sf));
        hashSet.add(Integer.valueOf(zsb.ag));
        hashSet.add(Integer.valueOf(zsb.Se));
        hashSet.add(Integer.valueOf(zsb.Tf));
        hashSet.add(Integer.valueOf(zsb.Pe));
        hashSet.add(Integer.valueOf(zsb.Ne));
        hashSet.add(Integer.valueOf(zsb.Le));
        hashSet.add(Integer.valueOf(zsb.Ke));
        hashSet.add(Integer.valueOf(zsb.v9));
        hashSet.add(Integer.valueOf(zsb.u9));
        hashSet.add(Integer.valueOf(zsb.q9));
        hashSet.add(Integer.valueOf(zsb.p9));
        hashSet.add(Integer.valueOf(zsb.o9));
        hashSet.add(Integer.valueOf(zsb.k9));
        hashSet.add(Integer.valueOf(zsb.m9));
        hashSet.add(Integer.valueOf(zsb.i9));
        hashSet.add(Integer.valueOf(zsb.j9));
        hashSet.add(Integer.valueOf(zsb.a9));
        hashSet.add(Integer.valueOf(zsb.Z8));
        hashSet.add(Integer.valueOf(zsb.X8));
        hashSet.add(Integer.valueOf(zsb.U8));
        hashSet.add(Integer.valueOf(zsb.J7));
        hashSet.add(Integer.valueOf(zsb.Ib));
        hashSet.add(Integer.valueOf(zsb.od));
        hashSet.add(Integer.valueOf(zsb.Ob));
        hashSet.add(Integer.valueOf(zsb.Bd));
        hashSet.add(Integer.valueOf(zsb.ha));
        hashSet.add(Integer.valueOf(zsb.ga));
        hashSet.add(Integer.valueOf(zsb.fa));
        hashSet.add(Integer.valueOf(zsb.ea));
        hashSet.add(Integer.valueOf(zsb.Gc));
        hashSet.add(Integer.valueOf(zsb.hf));
        hashSet.add(Integer.valueOf(zsb.Ic));
        hashSet.add(Integer.valueOf(zsb.Hc));
        hashSet.add(Integer.valueOf(zsb.kf));
        hashSet.add(Integer.valueOf(zsb.jf));
        hashSet.add(Integer.valueOf(zsb.md));
        hashSet.add(Integer.valueOf(zsb.af));
        hashSet.add(Integer.valueOf(zsb.ld));
        hashSet.add(Integer.valueOf(zsb.Ze));
        hashSet.add(Integer.valueOf(zsb.Hb));
        hashSet.add(Integer.valueOf(zsb.Fc));
        hashSet.add(Integer.valueOf(zsb.Gb));
        hashSet.add(Integer.valueOf(zsb.Ec));
        hashSet.add(Integer.valueOf(zsb.Ld));
        hashSet.add(Integer.valueOf(zsb.Rb));
        hashSet.add(Integer.valueOf(zsb.Ce));
        hashSet.add(Integer.valueOf(zsb.Be));
        hashSet.add(Integer.valueOf(zsb.Cc));
        hashSet.add(Integer.valueOf(zsb.Ae));
        hashSet.add(Integer.valueOf(zsb.Bc));
        hashSet.add(Integer.valueOf(zsb.ze));
        hashSet.add(Integer.valueOf(zsb.Ac));
        hashSet.add(Integer.valueOf(zsb.ye));
        hashSet.add(Integer.valueOf(zsb.zc));
        hashSet.add(Integer.valueOf(zsb.xe));
        hashSet.add(Integer.valueOf(zsb.yc));
        hashSet.add(Integer.valueOf(zsb.we));
        hashSet.add(Integer.valueOf(zsb.xc));
        hashSet.add(Integer.valueOf(zsb.ve));
        hashSet.add(Integer.valueOf(zsb.wc));
        hashSet.add(Integer.valueOf(zsb.ue));
        hashSet.add(Integer.valueOf(zsb.vc));
        hashSet.add(Integer.valueOf(zsb.te));
        hashSet.add(Integer.valueOf(zsb.uc));
        hashSet.add(Integer.valueOf(zsb.se));
        hashSet.add(Integer.valueOf(zsb.tc));
        hashSet.add(Integer.valueOf(zsb.re));
        hashSet.add(Integer.valueOf(zsb.sc));
        hashSet.add(Integer.valueOf(zsb.qe));
        hashSet.add(Integer.valueOf(zsb.rc));
        hashSet.add(Integer.valueOf(zsb.pe));
        hashSet.add(Integer.valueOf(zsb.qc));
        hashSet.add(Integer.valueOf(zsb.me));
        hashSet.add(Integer.valueOf(zsb.oe));
        hashSet.add(Integer.valueOf(zsb.ne));
        hashSet.add(Integer.valueOf(zsb.le));
        hashSet.add(Integer.valueOf(zsb.mc));
        hashSet.add(Integer.valueOf(zsb.ke));
        hashSet.add(Integer.valueOf(zsb.lc));
        hashSet.add(Integer.valueOf(zsb.je));
        hashSet.add(Integer.valueOf(zsb.kc));
        hashSet.add(Integer.valueOf(zsb.ie));
        hashSet.add(Integer.valueOf(zsb.dc));
        hashSet.add(Integer.valueOf(zsb.cc));
        hashSet.add(Integer.valueOf(zsb.he));
        hashSet.add(Integer.valueOf(zsb.ge));
        hashSet.add(Integer.valueOf(zsb.ec));
        hashSet.add(Integer.valueOf(zsb.gc));
        hashSet.add(Integer.valueOf(zsb.fc));
        hashSet.add(Integer.valueOf(zsb.de));
        hashSet.add(Integer.valueOf(zsb.ce));
        hashSet.add(Integer.valueOf(zsb.fe));
        hashSet.add(Integer.valueOf(zsb.jc));
        hashSet.add(Integer.valueOf(zsb.ee));
        hashSet.add(Integer.valueOf(zsb.be));
        hashSet.add(Integer.valueOf(zsb.ic));
        hashSet.add(Integer.valueOf(zsb.hc));
        hashSet.add(Integer.valueOf(zsb.Yd));
        hashSet.add(Integer.valueOf(zsb.Xd));
        hashSet.add(Integer.valueOf(zsb.Yb));
        hashSet.add(Integer.valueOf(zsb.Ud));
        hashSet.add(Integer.valueOf(zsb.Xb));
        hashSet.add(Integer.valueOf(zsb.Td));
        hashSet.add(Integer.valueOf(zsb.Sd));
        hashSet.add(Integer.valueOf(zsb.Wb));
        hashSet.add(Integer.valueOf(zsb.Rd));
        hashSet.add(Integer.valueOf(zsb.Vb));
        hashSet.add(Integer.valueOf(zsb.Qd));
        hashSet.add(Integer.valueOf(zsb.Ub));
        hashSet.add(Integer.valueOf(zsb.Pd));
        hashSet.add(Integer.valueOf(zsb.Od));
        hashSet.add(Integer.valueOf(zsb.Md));
        hashSet.add(Integer.valueOf(zsb.Id));
        hashSet.add(Integer.valueOf(zsb.Qb));
        hashSet.add(Integer.valueOf(zsb.Hd));
        hashSet.add(Integer.valueOf(zsb.Qc));
        hashSet.add(Integer.valueOf(zsb.Gd));
        hashSet.add(Integer.valueOf(zsb.Pb));
        hashSet.add(Integer.valueOf(zsb.Fd));
        hashSet.add(Integer.valueOf(zsb.nd));
        hashSet.add(Integer.valueOf(zsb.Ed));
        hashSet.add(Integer.valueOf(zsb.Dd));
        hashSet.add(Integer.valueOf(zsb.Cd));
        hashSet.add(Integer.valueOf(zsb.Ad));
        hashSet.add(Integer.valueOf(zsb.zd));
        hashSet.add(Integer.valueOf(zsb.yd));
        hashSet.add(Integer.valueOf(zsb.xd));
        hashSet.add(Integer.valueOf(zsb.wd));
        hashSet.add(Integer.valueOf(zsb.qa));
        hashSet.add(Integer.valueOf(zsb.r7));
        hashSet.add(Integer.valueOf(zsb.zb));
        hashSet.add(Integer.valueOf(zsb.vd));
        hashSet.add(Integer.valueOf(zsb.ud));
        hashSet.add(Integer.valueOf(zsb.Mb));
        hashSet.add(Integer.valueOf(zsb.td));
        hashSet.add(Integer.valueOf(zsb.sd));
        hashSet.add(Integer.valueOf(zsb.rd));
        hashSet.add(Integer.valueOf(zsb.Lb));
        hashSet.add(Integer.valueOf(zsb.Kb));
        hashSet.add(Integer.valueOf(zsb.qd));
        hashSet.add(Integer.valueOf(zsb.pd));
        hashSet.add(Integer.valueOf(zsb.Jb));
        hashSet.add(Integer.valueOf(zsb.kd));
        hashSet.add(Integer.valueOf(zsb.jd));
        hashSet.add(Integer.valueOf(zsb.Fb));
        hashSet.add(Integer.valueOf(zsb.Eb));
        hashSet.add(Integer.valueOf(zsb.Db));
        hashSet.add(Integer.valueOf(zsb.Cb));
        hashSet.add(Integer.valueOf(zsb.Bb));
        hashSet.add(Integer.valueOf(zsb.Ab));
        hashSet.add(Integer.valueOf(zsb.Yc));
        hashSet.add(Integer.valueOf(zsb.Wc));
        hashSet.add(Integer.valueOf(zsb.Vc));
        hashSet.add(Integer.valueOf(zsb.dd));
        hashSet.add(Integer.valueOf(zsb.bd));
        hashSet.add(Integer.valueOf(zsb.ad));
        hashSet.add(Integer.valueOf(zsb.sb));
        hashSet.add(Integer.valueOf(zsb.rb));
        hashSet.add(Integer.valueOf(zsb.Uc));
        hashSet.add(Integer.valueOf(zsb.ra));
        hashSet.add(Integer.valueOf(zsb.o8));
        hashSet.add(Integer.valueOf(zsb.n8));
        hashSet.add(Integer.valueOf(zsb.m8));
        hashSet.add(Integer.valueOf(zsb.l8));
        hashSet.add(Integer.valueOf(zsb.k8));
        hashSet.add(Integer.valueOf(zsb.j8));
        hashSet.add(Integer.valueOf(zsb.i8));
        hashSet.add(Integer.valueOf(zsb.U7));
        hashSet.add(Integer.valueOf(zsb.T7));
        hashSet.add(Integer.valueOf(zsb.S7));
        hashSet.add(Integer.valueOf(zsb.R7));
        hashSet.add(Integer.valueOf(zsb.Q7));
        hashSet.add(Integer.valueOf(zsb.P7));
        hashSet.add(Integer.valueOf(zsb.O7));
        hashSet.add(Integer.valueOf(zsb.gd));
        hashSet.add(Integer.valueOf(zsb.fd));
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.pa));
        hashSet.add(Integer.valueOf(zsb.s8));
        hashSet.add(Integer.valueOf(zsb.B8));
        hashSet.add(Integer.valueOf(zsb.A8));
        hashSet.add(Integer.valueOf(zsb.v8));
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
        ica d = ica.d(messageMedia, this.l6, this.F5, this.m4, null, null, z, i2);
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
                long d1 = ((z77) arrayList.get(i3)).d1();
                if (j != d1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((z77) arrayList.remove(i2));
                        }
                        Collections.sort(arrayList2, new sa((byte) 22));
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
                    arrayList3.add((z77) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void b6() {
        int i;
        int i2;
        if (this.g3 == null && getParentActivity() != null) {
            ds1 ds1Var = new ds1(this, getParentActivity(), (byte) 1);
            this.g3 = ds1Var;
            ds1Var.setClickable(false);
            this.g3.setWillNotDraw(false);
            this.Bd.s(4, false, false);
            this.g3.setClipToPadding(false);
            hn hnVar = new hn(getParentActivity(), true, true, true);
            this.j3 = hnVar;
            q53 q53Var = q53.h;
            hnVar.b(0.25f, 280L, q53Var);
            this.j3.setTextSize(gl.M(15.0f));
            this.j3.setTypeface(gl.o());
            xtb.U(this.j3, zsb.qf, getResourceProvider());
            this.j3.setGravity(3);
            this.g3.addView(this.j3, rxe.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.W.addView(this.g3, rxe.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            hn hnVar2 = new hn(getParentActivity(), true, false, true);
            this.k3 = hnVar2;
            hnVar2.b(0.0f, 420L, q53Var);
            this.k3.setScaleProperty(0.7f);
            this.k3.setTextSize(gl.M(15.0f));
            this.k3.setGravity(5);
            this.k3.setTypeface(gl.o());
            xtb.U(this.k3, zsb.o6, getResourceProvider());
            hn hnVar3 = this.k3;
            if (this.yd.f) {
                i = 2131745538;
            } else {
                i = 2131745537;
            }
            hnVar3.setText(ue6.M0(i, null));
            hn hnVar4 = this.k3;
            hnVar4.n = false;
            hnVar4.setPadding(gl.M(15.33f), 0, gl.M(15.33f), 0);
            this.k3.setOnClickListener(new zl1(this, (byte) 2));
            this.k3.setAlpha(0.5f);
            this.k3.setClickable(false);
            this.g3.addView(this.k3, rxe.e(-2, -1, 117));
            hn hnVar5 = new hn(getParentActivity(), true, true, true);
            this.l3 = hnVar5;
            hnVar5.setGravity(17);
            this.l3.setTypeface(gl.o());
            xtb.U(this.l3, zsb.sf, getResourceProvider());
            this.l3.setTextSize(gl.M(15.0f));
            hn hnVar6 = this.l3;
            int i3 = zsb.d6;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = zsb.i6;
            xtb.R(hnVar6, zsb.g0(themedColor, zsb.v(themedColor2, getThemedColor(i4))), xtb.M(i3), xtb.p(i3, i4), getResourceProvider());
            hn hnVar7 = this.l3;
            if (this.D0.O) {
                i2 = 2131745603;
            } else {
                i2 = 2131745586;
            }
            hnVar7.setText(ue6.M0(i2, null));
            this.l3.setOnClickListener(new zl1(this, (byte) 3));
            this.l3.setVisibility(8);
            this.l3.setAlpha(0.0f);
            this.g3.addView(this.l3, rxe.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!ae2.T(chat) || this.e.megagroup) && this.g4 != 7 && !ae2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.i3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.i3.setImageResource(2131232425);
                xtb.s(this.i3, zsb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.i3;
                int i5 = zsb.z8;
                xtb.R(imageView2, zsb.f0(getThemedColor(i5), 1, -1), null, xtb.M(i5), getResourceProvider());
                this.g3.addView(this.i3, rxe.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.i3.setOnClickListener(new zl1(this, (byte) 4));
                this.i3.setContentDescription(ue6.M0(2131754775, null));
            }
            if (this.g4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.h3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.h3.setImageResource(2131232084);
                xtb.s(this.h3, zsb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.h3;
                int i6 = zsb.z8;
                xtb.R(imageView4, zsb.f0(getThemedColor(i6), 1, -1), null, xtb.M(i6), getResourceProvider());
                this.g3.addView(this.h3, rxe.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.h3.setOnClickListener(new zl1(this, (byte) 5));
                this.h3.setContentDescription(ue6.M0(2131748811, null));
            }
        }
    }

    public final defpackage.oh8 b7(defpackage.z77 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.b7(z77, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):oh8");
    }

    public final boolean b8() {
        int i = this.g4;
        if (((i == 0 && this.s4 == 0) || i == 3) && this.l6 == getUserConfig().e() && !a8()) {
            return true;
        }
        return false;
    }

    public final void b9(long j, boolean z, boolean z2) {
        if (!gl.D1(getParentActivity())) {
            return;
        }
        sob.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void ba(z77 z77Var) {
        e eVar;
        ov1 ov1Var;
        wn5 wn5Var = this.parentLayout;
        if (wn5Var == null) {
            return;
        }
        long j = z77Var.k.action.channel_id;
        if (wn5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        wn5 wn5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof ov1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = wn5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) wn5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof ov1) {
                    ((ActionBarLayout) wn5Var2).b(indexOf, new ov1(rw6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) wn5Var2).b(indexOf, new ProfileActivity(rw6.k(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ha2) {
                    ((ActionBarLayout) wn5Var2).b(indexOf, new ha2(rw6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof eh2) {
                    if (((eh2) eVar2).e1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) wn5Var2).b(indexOf, new eh2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            ov1Var = this;
        } else {
            ov1Var = this;
            gl.d3(new yc7(ov1Var, eVar, z77Var, wn5Var2, (byte) 27));
        }
        gl.e3(new io0(ov1Var, j, (byte) 1), 1000L);
    }

    public final void bb(z77 z77Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(z77Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            xt1 xt1Var = this.D0;
            if (xt1Var != null && !xt1Var.O) {
                xt1Var.K(xt1Var.K + indexOf, true);
            }
        }
    }

    public final void bc(z77 z77Var) {
        Zb(true, z77Var, null, null, null, true, 0, null, false, 0L, null, true);
    }

    public final void bd() {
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
        as1 as1Var = this.a0;
        if (as1Var != null && as1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        j02 j02Var = this.y1;
        if (z && !z3) {
            z4 = true;
        }
        j02Var.e(1, z4, z2);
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
        jg7 jg7Var;
        if (this.d4 == 2 && (jg7Var = this.b4) != null) {
            String str = this.J3;
            ja7 ja7Var = jg7Var.F;
            if (!TextUtils.equals(jg7Var.y, str)) {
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
                gl.r(ja7Var);
                oab oabVar = jg7Var.E;
                if (oabVar != null && oabVar.I != 0) {
                    ConnectionsManager.getInstance(oabVar.c).cancelRequest(oabVar.I, true);
                    oabVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    jg7Var.y = str;
                    jg7Var.E = new oab(jg7Var.r, str2, trim);
                    if (z) {
                        ja7Var.run();
                    } else {
                        gl.e3(ja7Var, 1000L);
                    }
                }
                oab oabVar2 = jg7Var.E;
                if (oabVar2 != null && oabVar2.J > 0) {
                    jg7Var.f();
                }
            }
        }
    }

    public final void c6() {
        if (this.s2 == null && this.I1 == null) {
            rm4 rm4Var = new rm4(getParentActivity(), this.Da);
            this.r2 = rm4Var;
            rm4Var.setViewType(7);
            w7b w7bVar = new w7b(getParentActivity(), this.r2, 1, null);
            this.s2 = w7bVar;
            w7bVar.setClickable(true);
            this.s2.d.setText(ue6.M0(2131747890, null));
            this.s2.setVisibility(8);
            this.s2.addView(this.r2, 0);
            this.s2.e(true, false);
            this.Z3.addView(this.s2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            vh5 vh5Var = new vh5(this.currentAccount, this.resourceProvider, parentActivity);
            this.I1 = vh5Var;
            vh5Var.setOnHashtagClickListener(new ul1(this, (byte) 1));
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
        l6c l6cVar = this.g2;
        if (l6cVar != null && l6cVar.U && l6cVar.a.f) {
            return true;
        }
        return false;
    }

    public final void c9() {
        T5(false);
        boolean z = this.fragmentBeginToShow;
        jr1 jr1Var = this.A0;
        if (!z) {
            jr1Var.X1 = false;
            jr1Var.Y1 = false;
            jr1Var.setEmptyView(this.f1);
            jr1 jr1Var2 = this.A0;
            jr1Var2.X1 = true;
            jr1Var2.Y1 = true;
            return;
        }
        jr1Var.setEmptyView(this.f1);
    }

    public final void ca(boolean z) {
        int i;
        if (this.A0 != null) {
            ArrayList arrayList = this.M6;
            if (!arrayList.isEmpty() && !this.Va.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((z77) arrayList.get(i)).q4()) {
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

    @Override
    public final boolean canBeginSlide() {
        n5c n5cVar;
        w59 w59Var;
        gx1 gx1Var;
        if ((this.g4 != 5 || (!this.M6.isEmpty() && this.s4 != 0)) && (((n5cVar = this.n0) == null || (n5cVar.y <= 0.0f && !n5cVar.c0)) && !this.A9 && !this.yd.f && this.M9)) {
            as1 as1Var = this.a0;
            if (!as1Var.u3 && ((!as1Var.d1 || (gx1Var = as1Var.f1) == null || gx1Var.getVisibility() != 0) && ((!as1Var.K0() || !as1Var.m0.w) && !e.hasSheets(as1Var.E3) && this.ma == 0.0f && ((w59Var = this.wa) == null || !w59Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb() {
        if (this.i8 == null && this.j8 == null && this.k8 == null) {
            yy yyVar = this.n8;
            if (yyVar != null) {
                gl.r(yyVar);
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

    public final void cc(z77 z77Var, dv1 dv1Var) {
        Zb(true, z77Var, null, null, null, true, 0, dv1Var, false, 0L, null, true);
    }

    public final void cd() {
        j02 j02Var = this.y1;
        ay ayVar = this.w;
        if (j02Var != null) {
            this.y1.setTranslationY((((-ayVar.d()) - this.U.getInputBubbleHeight()) - s7(h6c.c)) - gl.M(13.0f));
        }
        if (this.s1 != null) {
            this.s1.setTranslationY((-ayVar.d()) - gl.M(16.0f));
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.createView(android.content.Context):android.view.View");
    }

    public final void d5() {
        this.U.d();
        cd();
        Mc();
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
        gl.r(this.Q8);
        if (this.K8 == null) {
            ds1 ds1Var = new ds1(this, getParentActivity(), (byte) 2);
            this.K8 = ds1Var;
            ds1Var.setOutlineProvider(new ol0(this, (byte) 3));
            this.K8.setClipToOutline(true);
            this.K8.setWillNotDraw(false);
            hx hxVar = new hx(getParentActivity());
            this.M8 = hxVar;
            hxVar.setBackgroundColor(0);
            if (z) {
                this.K8.addView(this.M8, rxe.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.N8 = textureView;
            textureView.setOpaque(false);
            this.M8.addView(this.N8, rxe.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.K8.getParent();
        if (viewGroup != null && viewGroup != this.m1) {
            viewGroup.removeView(this.K8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            this.m1.addView(this.K8, 1, new FrameLayout.LayoutParams(gl.c3(d8(), S7()), gl.c3(d8(), S7())));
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
        l6c l6cVar = this.g2;
        if (l6cVar != null) {
            return l6cVar.c;
        }
        if (ae2.c0(this.e) && H4()) {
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
            ci5 a = ci5.a(this.currentAccount);
            String str = this.J3;
            int i = this.classGuid;
            int i2 = this.d4;
            int i3 = this.n6;
            this.n6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.O7 != 0) {
            fg7 messagesController = getMessagesController();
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
                fg7 messagesController2 = getMessagesController();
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
                fg7 messagesController3 = getMessagesController();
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
            fg7 messagesController4 = getMessagesController();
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
            fg7 messagesController5 = getMessagesController();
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
        as1 as1Var = this.a0;
        boolean z = as1Var.o3;
        if (z) {
            as1Var.h2();
            this.S3 = true;
        }
        gl.h3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void db(boolean z) {
        z77 z77Var = this.c8;
        if (z77Var != null) {
            if (z) {
                boolean[] zArr = this.W6;
                zArr[1] = true;
                zArr[0] = true;
                this.a8 = 0;
                this.c7 = 0;
            }
            this.W7 = 0;
            this.X7 = false;
            ab(z77Var);
            this.c8 = null;
        }
    }

    public final void dc(la7 la7Var) {
        Zb(true, null, null, null, null, true, 0, null, false, 0L, la7Var, true);
    }

    public final void dd(boolean z) {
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
                    this.b3.setInterpolator(q53.h);
                    this.b3.setDuration(360L);
                    this.b3.addListener(new qp1(this, z5, z6, z7));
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
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        z77 z77Var;
        TLRPC.MessageReplies messageReplies;
        z77 z77Var2;
        wn5 wn5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull Y1;
        TLRPC.User X1;
        boolean z;
        TLRPC.User X12;
        er1 er1Var;
        as1 as1Var;
        TLRPC.Chat chat;
        fv3 editField;
        boolean z2;
        boolean z3;
        q9b q9bVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        as1 as1Var2;
        ov1 ov1Var = this;
        if (i == kr7.C) {
            ov1Var.t6(objArr);
            return;
        }
        if (i == kr7.m4) {
            jr1 jr1Var = ov1Var.A0;
            if (jr1Var != null) {
                jr1Var.l1();
            }
            a77 a77Var = ov1Var.la;
            if (a77Var != null) {
                a77Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == kr7.H) {
                if (((Integer) objArr[0]).intValue() == ov1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        ov1Var.finishFragment();
                        i5.b(ov1Var.currentAccount);
                    }
                }
            } else if (i == kr7.t3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                r41 r41Var = ov1Var.Y1;
                if (r41Var != null && r41Var.isShowing()) {
                    ov1Var.Y1.W(true);
                }
                if (z2 && (as1Var2 = ov1Var.a0) != null && as1Var2.U0()) {
                    ov1Var.a0.N0(true);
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
                        Dialog dialog = ov1Var.visibleDialog;
                        if ((dialog instanceof q9b) && (tL_messages_stickerSet = (q9bVar = (q9b) dialog).I1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            q9bVar.I1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (q9bVar.j1 != null) {
                                q9bVar.Q0();
                                q9bVar.O0();
                                q9bVar.j1.f();
                            }
                            q9bVar.N0();
                            nv6.d0(q9bVar.a).s1(q9bVar.I1);
                            q9bVar.y0();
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
                                    p31 p31Var = new p31(q9bVar.c, ov1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744493;
                                    } else {
                                        i3 = 2131744494;
                                    }
                                    h31 q = p31Var.q(document, ue6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final q9b q9bVar2 = new q9b(ov1Var.getParentActivity(), ov1Var, tL_inputStickerSetID, null, ov1Var.a0, ov1Var.Da);
                            final boolean z6 = z3;
                            ov1Var = this;
                            q9bVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    ov1.this.Y8(objArr, q9bVar2, z6, stickerSet2);
                                }
                            });
                            ov1Var.showDialog(q9bVar2);
                        }
                    }
                }
            } else if (i == kr7.l4) {
                jr1 jr1Var2 = ov1Var.A0;
                if (jr1Var2 != null) {
                    jr1Var2.l1();
                }
                TextView textView = ov1Var.f3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    ara araVar = ov1Var.S2[i5];
                    if (araVar != null) {
                        araVar.invalidate();
                    }
                }
                sr1 sr1Var = ov1Var.X1;
                if (sr1Var != null) {
                    sr1Var.getListView().l1();
                }
                eu euVar = ov1Var.a4;
                if (euVar != null) {
                    euVar.l1();
                }
                UndoView undoView = ov1Var.N3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                as1 as1Var3 = ov1Var.a0;
                if (as1Var3 != null && (editField = as1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                cv1[] cv1VarArr = ov1Var.T2;
                cv1 cv1Var = cv1VarArr[0];
                if (cv1Var != null) {
                    cv1Var.invalidate();
                }
                cv1 cv1Var2 = cv1VarArr[1];
                if (cv1Var2 != null) {
                    cv1Var2.invalidate();
                }
            } else if (i == kr7.T1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == kr7.g1) {
                Long l = (Long) objArr[0];
                if (ov1Var.s8 != null && (chat = ov1Var.e) != null && chat.id == l.longValue()) {
                    ov1Var.s8.online_count = ((Integer) objArr[1]).intValue();
                    er1 er1Var2 = ov1Var.p1;
                    if (er1Var2 != null) {
                        er1Var2.m();
                        ov1Var.p1.n(false);
                    }
                }
            } else if (i == kr7.F) {
                if (((Long) objArr[0]).longValue() == ov1Var.l6 && (as1Var = ov1Var.a0) != null) {
                    as1Var.I2(false, true);
                }
            } else if (i == kr7.j3) {
                as1 as1Var4 = ov1Var.a0;
                if (as1Var4 != null) {
                    as1Var4.J2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = fg7.s5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (ov1Var.e != null) {
                        TLRPC.Chat M0 = ov1Var.getMessagesController().M0(Long.valueOf(ov1Var.e.id));
                        if (M0 != null) {
                            ov1Var.e = M0;
                        }
                    } else if (ov1Var.f != null && (X1 = ov1Var.getMessagesController().X1(Long.valueOf(ov1Var.f.id))) != null) {
                        ov1Var.f = X1;
                    }
                    ov1Var.ud(true);
                }
                if (!ov1Var.i8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (ov1Var.e != null && (er1Var = ov1Var.p1) != null) {
                        er1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    ov1Var.r();
                    ov1Var.Ed(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && ov1Var.e != null) {
                    ov1Var.Y7();
                    TLRPC.Chat M02 = ov1Var.getMessagesController().M0(Long.valueOf(ov1Var.e.id));
                    if (M02 != null) {
                        ov1Var.e = M02;
                        ov1Var.Y7();
                        z = !ov1Var.i8();
                        ov1Var.Nc(false);
                        as1 as1Var5 = ov1Var.a0;
                        if (as1Var5 != null) {
                            as1Var5.M1(ov1Var.currentAccount, ov1Var.l6);
                        }
                        k44 k44Var = ov1Var.T3;
                        if (k44Var != null) {
                            k44Var.i();
                        }
                    }
                }
                TLRPC.User user = ov1Var.f;
                if (user != null && lgc.w(user) && (X12 = ov1Var.getMessagesController().X1(Long.valueOf(ov1Var.f.id))) != null) {
                    ov1Var.f = X12;
                }
                if (ov1Var.g2 != null) {
                    boolean H4 = ov1Var.H4();
                    l6c l6cVar = ov1Var.g2;
                    if (l6cVar.c != H4) {
                        l6cVar.setTabsEnabled(H4);
                        if (ov1Var.n0 != null && !ov1Var.j8()) {
                            ov1Var.n0.d();
                        }
                        ov1Var.Bd();
                    }
                }
                er1 er1Var3 = ov1Var.p1;
                if (er1Var3 != null && z) {
                    er1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    ov1Var.xd(true);
                }
                r7 r7Var = ov1Var.j0;
                if (r7Var != null) {
                    if (ae2.T(ov1Var.e) && !ae2.p0(ov1Var.e)) {
                        long j2 = ov1Var.e.linked_monoforum_id;
                        if (j2 != 0 && ae2.z(ov1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    r7Var.Q(70, z4);
                }
            } else if (i == 1) {
                zd4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!ov1Var.ob) {
                    if (longValue == ov1Var.l6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = ov1Var.g4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !ov1Var.isPaused && LaunchActivity.S() == ov1Var && ov1Var.x5 == null && !arrayList.isEmpty() && ((z77) arrayList.get(0)).e1() < 0) {
                                int e1 = ((z77) arrayList.get(0)).e1();
                                if (((z77) arrayList.get(0)).k != null && ((z77) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                ov1Var.ya(e1, z5);
                            }
                            zd4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !ov1Var.qd && ov1Var.f != null && ov1Var.a() != ov1Var.getUserConfig().e() && (Y1 = ov1Var.getMessagesController().Y1(ov1Var.f.id)) != null && Y1.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    z77 z77Var3 = (z77) arrayList.get(i4);
                                    if (z77Var3.e1() > 0 && !z77Var3.N3() && !z77Var3.q4()) {
                                        ov1Var.qd = true;
                                        ov1Var.getMessagesController().f3(ov1Var.f, ov1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            ov1Var.Pa(arrayList, true);
                        }
                    } else if (ae2.T(ov1Var.e) && !ov1Var.e.megagroup && (chatFull = ov1Var.s8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            z77 z77Var4 = (z77) arrayList.get(i9);
                            if (z77Var4.d4()) {
                                ov1Var.N6.put(z77Var4.e1(), z77Var4);
                            }
                        }
                        ov1Var.H5();
                    }
                    zd4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == kr7.E) {
                ov1Var.W9(true);
            } else if (i == kr7.D) {
                ov1Var.y4();
            } else if (i == kr7.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == ov1Var.l6) {
                        ov1Var.finishFragment();
                    }
                } else if (gl.P1() && (wn5Var = ov1Var.parentLayout) != null && wn5Var.getFragmentStack().size() > 1) {
                    ov1Var.finishFragment();
                } else {
                    ov1Var.removeSelfFromStack(true);
                }
            } else if (i == kr7.t) {
                long longValue2 = ((Long) objArr[0]).longValue();
                boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                if (longValue2 == ov1Var.a() && (booleanValue2 || ov1Var.parentLayout.getLastFragment() != ov1Var)) {
                    if (ov1Var.parentLayout.getLastFragment() == ov1Var) {
                        ov1Var.finishFragment();
                    } else {
                        ov1Var.removeSelfFromStack(true);
                    }
                }
            } else {
                int i10 = kr7.A;
                SparseArray[] sparseArrayArr = ov1Var.G6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = ov1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (z77Var2 = (z77) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && z77Var2.x2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (ov1Var.I5) {
                            hm1 hm1Var = ov1Var.D4;
                            if (hm1Var != null) {
                                gl.r(hm1Var);
                                ov1Var.D4 = null;
                            }
                            z77Var2.k.replies.read_max_id = intValue3;
                        } else {
                            hm1 hm1Var2 = new hm1(ov1Var, z77Var2, intValue3);
                            ov1Var.D4 = hm1Var2;
                            gl.e3(hm1Var2, 500L);
                        }
                    }
                } else if (i == kr7.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = ov1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (z77Var = (z77) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = z77Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer y1 = ov1Var.getMessagesController().y1(ae2.M(ov1Var.e, ov1Var.getMessagesController().N0(ov1Var.e.id), false));
                            int size3 = z77Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (z77.B1(z77Var.k.replies.recent_repliers.get(i11)) == z77.B1(y1)) {
                                    z77Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            z77Var.k.replies.recent_repliers.add(0, y1);
                        }
                        TLRPC.MessageReplies messageReplies2 = z77Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = kr7.z;
                    int i13 = kr7.y;
                    if ((i == i13 || i == i12) && ov1Var.l6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = ov1Var.s4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = ov1Var.A4;
                            ArrayList arrayList2 = ov1Var.M6;
                            if (intValue4 > i14) {
                                ov1Var.A4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    z77 z77Var5 = (z77) arrayList2.get(i15);
                                    int e12 = z77Var5.e1();
                                    if (!z77Var5.N3() && e12 > 0 && e12 <= ov1Var.A4) {
                                        if (!z77Var5.E4()) {
                                            break;
                                        }
                                        z77Var5.H5();
                                        xt1 xt1Var = ov1Var.D0;
                                        if (xt1Var != null) {
                                            xt1Var.H(z77Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > ov1Var.B4) {
                                ov1Var.B4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    z77 z77Var6 = (z77) arrayList2.get(i16);
                                    int e13 = z77Var6.e1();
                                    if (z77Var6.N3() && e13 > 0 && e13 <= ov1Var.B4) {
                                        if (!z77Var6.E4()) {
                                            break;
                                        }
                                        z77Var6.H5();
                                        xt1 xt1Var2 = ov1Var.D0;
                                        if (xt1Var2 != null) {
                                            xt1Var2.M(z77Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ov1Var.o6(i, objArr);
        ov1Var.p6(i, objArr);
        ov1Var.q6(i, objArr);
        ov1Var.r6(i, objArr);
        ov1Var.s6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        r41 r41Var = this.Y1;
        if (r41Var != null && this.visibleDialog == r41Var) {
            r41Var.p1.p0(false);
            this.Y1.d();
            this.Y1.p1.v0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.Y1 && dialog != this.Aa && !(dialog instanceof ix0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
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
            int i = zsb.Xe;
            xtb.X(textView, i, getResourceProvider());
            this.Tc.setTextSize(1, 14.0f);
            this.Tc.setGravity(17);
            this.Tc.setPadding(gl.M(16.0f), gl.M(10.0f), gl.M(16.0f), gl.M(10.0f));
            this.Tc.setText(ue6.M0(2131744993, null));
            this.b1.addView(this.Tc, rxe.o(-1, -2));
            this.b1.i(2, this.Tc);
            this.b1.h(this.Tc);
            this.b1.j(this.Tc, false, false);
            this.Z1.setClickable(true);
            this.b1.addView(this.Z1, rxe.o(-1, 44));
            this.b1.i(2, this.Z1);
            this.b1.h(this.Z1);
            TextView textView2 = new TextView(getParentActivity());
            this.c2 = textView2;
            int i2 = zsb.q7;
            xtb.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.c2;
            float M = gl.M(18.0f);
            int M2 = gl.M(4.0f);
            xtb.R(textView3, zsb.W(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, xtb.g(i2, 25), getResourceProvider());
            this.c2.setTag(Integer.valueOf(i2));
            this.c2.setTextSize(1, 14.0f);
            this.c2.setTypeface(gl.o());
            this.c2.setSingleLine(true);
            this.c2.setMaxLines(1);
            this.c2.setGravity(17);
            this.Z1.addView(this.c2, rxe.e(-1, -1, 51));
            this.c2.setOnClickListener(new zl1(this, (byte) 7));
            t96 t96Var = new t96(getParentActivity(), this.Da);
            this.i2 = t96Var;
            xtb.X(t96Var, i, getResourceProvider());
            this.i2.setTextSize(1, 13.3f);
            this.i2.setDisablePaddingsOffset(true);
            xtb.G(this.i2, zsb.Zl, getResourceProvider());
            this.i2.setGravity(17);
            this.i2.setPadding(0, gl.M(9.0f), 0, gl.M(9.0f));
            this.b1.addView(this.i2, rxe.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.b1.i(8, this.i2);
            this.b1.h(this.i2);
            TextView textView4 = new TextView(getParentActivity());
            this.a2 = textView4;
            int i3 = zsb.Ye;
            xtb.X(textView4, i3, getResourceProvider());
            this.a2.setVisibility(8);
            this.a2.setTextSize(1, 14.0f);
            this.a2.setTypeface(gl.o());
            this.a2.setSingleLine(true);
            this.a2.setMaxLines(1);
            this.a2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            this.a2.setGravity(17);
            TextView textView5 = this.a2;
            float M3 = gl.M(18.0f);
            int M4 = gl.M(4.0f);
            xtb.R(textView5, zsb.W(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, xtb.g(i3, 25), getResourceProvider());
            this.Z1.addView(this.a2, rxe.e(-1, -1, 51));
            this.a2.setOnClickListener(new zl1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.d2 = textView6;
            xtb.X(textView6, i3, getResourceProvider());
            this.d2.setVisibility(8);
            this.d2.setTextSize(1, 14.0f);
            this.d2.setTypeface(gl.o());
            this.d2.setSingleLine(true);
            this.d2.setMaxLines(1);
            this.d2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            this.d2.setGravity(17);
            this.d2.setText(ue6.M0(2131745803, null));
            xtb.R(this.d2, zsb.f0(getThemedColor(i3) & 436207615, 3, -1), null, xtb.g(i3, 25), getResourceProvider());
            this.b1.addView(this.d2, rxe.o(-1, 48));
            this.b1.i(4, this.d2);
            this.b1.h(this.d2);
            this.d2.setOnClickListener(new zl1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.j2 = imageView;
            imageView.setImageResource(2131231990);
            this.j2.setContentDescription(ue6.M0(2131751998, null));
            ImageView imageView2 = this.j2;
            int i4 = zsb.i6;
            xtb.R(imageView2, zsb.N(getThemedColor(i4), 0, 0), null, xtb.M(i4), getResourceProvider());
            xtb.s(this.j2, zsb.Ue, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.j2.setScaleType(ImageView.ScaleType.CENTER);
            this.Z1.addView(this.j2, rxe.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.j2.setOnClickListener(new zl1(this, (byte) 10));
        }
    }

    public final int e7(int i) {
        return (int) pp1.f((((this.A0.getMeasuredHeight() - this.ab) - this.R9) - this.w.e()) - gl.M(53.0f), i, 2.0f, -gl.M(2.0f));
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
            int i3 = gl.m;
            int i4 = this.l9;
            if (height > 0) {
                i2 = gl.M(8.0f) + height;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.eb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void ec(boolean z, TLRPC.WebPage webPage, boolean z2) {
        Zb(z, null, null, null, webPage, true, 0, null, z2, 0L, null, true);
    }

    public final void ed(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.ed(int, boolean):void");
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.extendActionMode(android.view.Menu):boolean");
    }

    @Override
    public final TLRPC.Chat f() {
        return this.e;
    }

    public final void f5() {
        z77 z77Var;
        if (!this.R4 && (z77Var = this.c8) != null) {
            if (this.M6.indexOf(z77Var) >= 0) {
                this.S4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.Q4 != null) {
        } else {
            vm1 vm1Var = new vm1(this, (byte) 12);
            this.Q4 = vm1Var;
            gl.d3(vm1Var);
        }
    }

    public final void f6() {
        int i;
        if (this.g2 == null && getParentActivity() != null) {
            if (this.M2 == null) {
                a6();
            }
            l6c l6cVar = new l6c(getParentActivity(), this, this.currentAccount, a(), H4(), getResourceProvider());
            this.g2 = l6cVar;
            l6cVar.S = new np1(this, (byte) 2);
            l6cVar.setSideMenuBackgroundDrawable(this.L.c(l6cVar, ezd.o(this.Da), false));
            l6c l6cVar2 = this.g2;
            l6cVar2.setTopMenuBackgroundDrawable(this.L.c(l6cVar2, ezd.o(this.Da), false));
            this.g2.setCurrentTopic(c());
            this.g2.setOnNewTopicSelected(new np1(this, (byte) 3));
            this.g2.setOnTopicSelected(new dm1(this, (byte) 3));
            this.g2.setOnDialogSelected(new dm1(this, (byte) 4));
            int indexOfChild = this.m1.indexOfChild(this.Z);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.m1.addView(this.g2, i, rxe.f(-1.0f, -1, 51, 0, -gl.M(5.0f), 0, 0));
            this.g2.m();
            Bd();
            sr1 sr1Var = this.X1;
            if (sr1Var != null) {
                sr1Var.bringToFront();
            }
        }
    }

    public final int f7(z77 z77Var) {
        return e7(U6(z77Var, !TextUtils.isEmpty(this.i8))) - pb(z77Var);
    }

    public final boolean f8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.A0 != null && sja.c()) {
            Boolean bool = this.Xb;
            if (bool == null) {
                bool = Boolean.valueOf(mb6.e(360928));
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
                    if (sja.o() != 0 && !this.qa && this.fragmentBeginToShow) {
                        if (z && this.f7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable l = this.Da.l();
                        cu1 cu1Var = this.m1;
                        if (cu1Var != null) {
                            l = cu1Var.getBackgroundImage();
                        }
                        if (l instanceof sk7) {
                            sk7 sk7Var = (sk7) l;
                            if (sk7Var.M != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    sk7Var.d();
                                    if (sk7Var.M) {
                                        sk7Var.h = 1.0f - ((sk7Var.h - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        sk7Var.d = true;
                                    }
                                }
                                sk7Var.M = z2;
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                sk7Var.L = f3;
                                sk7Var.x();
                            } else if (z2) {
                                sk7Var.x();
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

    public final void fc(boolean z) {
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
                this.v3.addListener(new nq1(this, (byte) 4));
                this.v3.start();
            }
            if (!z) {
                O7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void fd() {
        z77 z77Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.x4 && !this.X4.isEmpty() && this.V4.size() == 1 && ((Integer) this.V4.get(0)).intValue() == c() + 1) {
            z77Var = (z77) this.X4.get(this.V4.get(0));
        } else {
            z77Var = null;
        }
        this.n4 = z77Var;
        if (this.x4 && z77Var != null && (message = z77Var.k) != null && (tL_forumTopic = this.r4) != null && !z77.u5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.n4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (ae2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!ae2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
                    return;
                }
            }
            this.n4 = null;
        }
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
                    z77 z77Var = (z77) arrayList.get(i);
                    if (z77Var != null && z77Var.e1() == this.F5.e1() && z77.B0(z77Var.k) == z77.B0(this.F5.k)) {
                        this.F5 = z77Var;
                        dv1 dv1Var = this.D5;
                        if (dv1Var != null) {
                            dv1Var.a(z77Var);
                        }
                        if (z) {
                            d87 d87Var = this.x5;
                            if (d87Var != null) {
                                z77 z77Var2 = this.F5;
                                u77 u77Var = this.B5;
                                if (u77Var == null) {
                                    u77Var = S6(z77Var2.c1());
                                }
                                d87Var.f(z77Var2, u77Var, this.l6, this.D5);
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
                ns1 ns1Var = new ns1(this, getParentActivity(), this, this.Da);
                this.e2 = ns1Var;
                this.b1.addView(ns1Var, rxe.r(-1, 36, 83));
                this.b1.i(12, this.e2);
                this.b1.h(this.e2);
            }
        }
    }

    public final int g7(View view) {
        zd4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom()) + "} chatHeight=" + this.A0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.A0.getPaddingBottom());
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
        mqf mqfVar = this.Bd;
        float B = rw6.B(1.0f, f, 1.0f - ((float[]) mqfVar.b)[5], 1.0f);
        pv1 pv1Var = this.e1;
        if (pv1Var != null) {
            pv1Var.setTotalVisibilityFactor(B);
        }
        as1 as1Var = this.a0;
        if (as1Var != null) {
            as1Var.setTranslationY(gl.M(54.0f) * B);
        }
        ds1 ds1Var = this.g3;
        if (ds1Var != null) {
            ds1Var.setTranslationY(gl.M(54.0f) * B);
        }
        es1 es1Var = this.d1;
        if (es1Var != null) {
            es1Var.setTranslationY(gl.M(54.0f) * B);
        }
        ds1 ds1Var2 = this.T;
        if (ds1Var2 != null) {
            ds1Var2.setTranslationY(gl.M(54.0f) * B);
        }
        bb2 bb2Var = this.U;
        if (bb2Var != null) {
            bb2Var.setInputBubbleAlpha((int) ((1.0f - B) * 255.0f));
            this.U.setInputBubbleTranslationY(gl.M(54.0f) * B);
        }
        es1 es1Var2 = this.d1;
        qm0 qm0Var = this.ud;
        if (es1Var2 != null) {
            es1Var2.setTotalVisibilityFactor((1.0f - qm0Var.e) * ((float[]) mqfVar.b)[3]);
        }
        de2 de2Var = this.oa;
        if (de2Var != null) {
            float f2 = qm0Var.e;
            if (de2Var.T != f2) {
                de2Var.T = f2;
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
                this.w3.addUpdateListener(new em1(this, (byte) 3));
                this.w3.addListener(new nq1(this, (byte) 6));
                this.w3.start();
            }
            if (!z) {
                O7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void gd(boolean z) {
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
    public final rn5 getBackButtonState() {
        return rn5.a;
    }

    @Override
    public final ru3 getEdgeToEdgeSupportMode() {
        return ru3.c;
    }

    @Override
    public final yd2 getGroupCall() {
        yd2 yd2Var;
        if (this.g4 == 0 && (yd2Var = this.p8) != null && (yd2Var.b instanceof TLRPC.TL_groupCall)) {
            return yd2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.g4 == 2) {
            ArrayList arrayList = this.M6;
            if (arrayList.size() == 2) {
                return a.getCurrentActionBarHeight() + gl.M(80.0f) + U6((z77) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public vsb getResourceProvider() {
        return this.Da;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ara araVar;
        ara araVar2;
        View view;
        w34 w34Var;
        w34 w34Var2;
        w34 w34Var3;
        w34 w34Var4;
        w34 w34Var5;
        w34 w34Var6;
        w34 w34Var7;
        w34 w34Var8;
        w34 w34Var9;
        w34 w34Var10;
        w34 w34Var11;
        w34 w34Var12;
        View view2;
        if (this.w7) {
            return null;
        }
        int i = 0;
        if (this.za) {
            this.za = false;
            return null;
        }
        e10 e10Var = new e10(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ztb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Ee));
        arrayList.add(new ztb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Fe));
        arrayList.add(new ztb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Ge));
        arrayList.add(new ztb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.He));
        a8();
        arrayList.add(new ztb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, zsb.G8));
        arrayList.add(new ztb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, zsb.E8));
        arrayList.add(new ztb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, zsb.F8));
        er1 er1Var = this.p1;
        if (er1Var != null) {
            araVar = er1Var.getTitleTextView();
        } else {
            araVar = null;
        }
        arrayList.add(new ztb(araVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.A8));
        er1 er1Var2 = this.p1;
        if (er1Var2 != null) {
            araVar2 = er1Var2.getTitleTextView();
        } else {
            araVar2 = null;
        }
        int i2 = zsb.B8;
        arrayList.add(new ztb(araVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i2));
        er1 er1Var3 = this.p1;
        if (er1Var3 != null) {
            view = er1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new ztb(i2, view));
        arrayList.add(new ztb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.C8));
        a aVar = this.actionBar;
        int i3 = zsb.D8;
        arrayList.add(new ztb(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i3));
        arrayList.add(new ztb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i3));
        arrayList.add(new ztb(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.x8));
        y67 y67Var = (y67) getThemedDrawable("drawableMsgIn");
        y67 y67Var2 = (y67) getThemedDrawable("drawableMsgInMedia");
        y67 y67Var3 = (y67) getThemedDrawable("drawableMsgInSelected");
        y67 y67Var4 = (y67) getThemedDrawable("drawableMsgInMediaSelected");
        y67 y67Var5 = (y67) getThemedDrawable("drawableMsgOut");
        y67 y67Var6 = (y67) getThemedDrawable("drawableMsgOutMedia");
        y67 y67Var7 = (y67) getThemedDrawable("drawableMsgOutSelected");
        y67 y67Var8 = (y67) getThemedDrawable("drawableMsgOutMediaSelected");
        if (y67Var != null) {
            Drawable[] drawableArr = y67Var.A;
            int i4 = zsb.ta;
            arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, drawableArr, (ytb) null, i4));
            arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, y67Var2.A, (ytb) null, i4));
            Drawable[] drawableArr2 = y67Var5.A;
            int i5 = zsb.tb;
            arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, drawableArr2, (ytb) null, i5));
            arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, y67Var6.A, (ytb) null, i5));
        }
        if (!this.Da.p(false)) {
            arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, new Drawable[]{y67Var5, y67Var6}, (ytb) null, zsb.ub));
            arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, new Drawable[]{y67Var5, y67Var6}, (ytb) null, zsb.vb));
            arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, new Drawable[]{y67Var5, y67Var6}, (ytb) null, zsb.wb));
        }
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, new Drawable[]{y67Var7, y67Var8}, (ytb) null, zsb.Sc));
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.hd));
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.id));
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Nd));
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Tb));
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Vd));
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Zb));
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Wd));
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.ac));
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.bc));
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.nc));
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.pc));
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.oc));
        arrayList.add(new ztb(this.A0, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.gf));
        this.Da.getClass();
        ds1 ds1Var = this.g3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = zsb.Je;
        arrayList.add(new ztb(ds1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (ytb) null, i6));
        arrayList.add(new ztb(this.T, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (ytb) null, i6));
        arrayList.add(new ztb(this.a0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (ytb) null, zsb.Ol));
        arrayList.add(new ztb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Qe));
        arrayList.add(new ztb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Re));
        arrayList.add(new ztb(this.a0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (ytb) null, zsb.bg));
        arrayList.add(new ztb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.eg));
        as1 as1Var = this.a0;
        int i7 = zsb.dg;
        arrayList.add(new ztb(as1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i7));
        arrayList.add(new ztb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i7));
        arrayList.add(new ztb(this.a0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (ytb) null, zsb.fg));
        arrayList.add(new ztb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (ytb) null, zsb.Uf));
        arrayList.add(new ztb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.Xf));
        as1 as1Var2 = this.a0;
        if (as1Var2 != null) {
            w34Var = as1Var2.getEmojiView();
        } else {
            w34Var = null;
        }
        arrayList.add(new ztb(w34Var, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.Cf));
        as1 as1Var3 = this.a0;
        if (as1Var3 != null) {
            w34Var2 = as1Var3.getEmojiView();
        } else {
            w34Var2 = null;
        }
        arrayList.add(new ztb(w34Var2, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.Df));
        as1 as1Var4 = this.a0;
        if (as1Var4 != null) {
            w34Var3 = as1Var4.getEmojiView();
        } else {
            w34Var3 = null;
        }
        arrayList.add(new ztb(w34Var3, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.Ef));
        as1 as1Var5 = this.a0;
        if (as1Var5 != null) {
            w34Var4 = as1Var5.getEmojiView();
        } else {
            w34Var4 = null;
        }
        arrayList.add(new ztb(w34Var4, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.Gf));
        as1 as1Var6 = this.a0;
        if (as1Var6 != null) {
            w34Var5 = as1Var6.getEmojiView();
        } else {
            w34Var5 = null;
        }
        arrayList.add(new ztb(w34Var5, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.Hf));
        as1 as1Var7 = this.a0;
        if (as1Var7 != null) {
            w34Var6 = as1Var7.getEmojiView();
        } else {
            w34Var6 = null;
        }
        arrayList.add(new ztb(w34Var6, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.Jf));
        as1 as1Var8 = this.a0;
        if (as1Var8 != null) {
            w34Var7 = as1Var8.getEmojiView();
        } else {
            w34Var7 = null;
        }
        arrayList.add(new ztb(w34Var7, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.Kf));
        as1 as1Var9 = this.a0;
        if (as1Var9 != null) {
            w34Var8 = as1Var9.getEmojiView();
        } else {
            w34Var8 = null;
        }
        arrayList.add(new ztb(w34Var8, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.Of));
        as1 as1Var10 = this.a0;
        if (as1Var10 != null) {
            w34Var9 = as1Var10.getEmojiView();
        } else {
            w34Var9 = null;
        }
        arrayList.add(new ztb(w34Var9, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.Ff));
        as1 as1Var11 = this.a0;
        if (as1Var11 != null) {
            w34Var10 = as1Var11.getEmojiView();
        } else {
            w34Var10 = null;
        }
        arrayList.add(new ztb(w34Var10, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.Bf));
        as1 as1Var12 = this.a0;
        if (as1Var12 != null) {
            w34Var11 = as1Var12.getEmojiView();
        } else {
            w34Var11 = null;
        }
        arrayList.add(new ztb(w34Var11, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.Mf));
        as1 as1Var13 = this.a0;
        if (as1Var13 != null) {
            w34Var12 = as1Var13.getEmojiView();
        } else {
            w34Var12 = null;
        }
        arrayList.add(new ztb(w34Var12, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.If));
        as1 as1Var14 = this.a0;
        if (as1Var14 != null) {
            oac trendingStickersAlert = as1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.P());
            }
            arrayList.add(new ztb((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.a0.getStickersArrowDrawable()}, (ytb) null, zsb.Nl));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.N3;
            } else {
                view2 = this.O3;
            }
            arrayList.add(new ztb(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.wj));
        }
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Pf));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Qf));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Rf));
        arrayList.add(new ztb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ytb) null, zsb.v7));
        arrayList.add(new ztb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (ytb) null, zsb.u7));
        arrayList.add(new ztb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (ytb) null, zsb.A7));
        arrayList.add(new ztb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ytb) null, zsb.y7));
        arrayList.add(new ztb(this.O2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, zsb.d6));
        NumberTextView numberTextView = this.U2;
        int i9 = zsb.We;
        arrayList.add(new ztb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i9));
        ImageView imageView = this.h3;
        int i10 = zsb.z8;
        arrayList.add(new ztb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i10));
        arrayList.add(new ztb(this.i3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i10));
        arrayList.add(new ztb(this.n1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Zc));
        arrayList.add(new ztb(this.A0, 131072, new Class[]{eg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (ytb) null, zsb.xf));
        m81 m81Var = this.S;
        int i11 = zsb.cd;
        arrayList.add(new ztb(m81Var, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i11));
        arrayList.add(new ztb(this.q2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i11));
        arrayList.add(new ztb(this.n1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i11));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.K6));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.k6));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Mc));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.lg));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.mg));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Kh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Lh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Mh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Nh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Oh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Ph));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Qh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Rh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Sh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Th));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Uh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Vh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Wh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Zh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.ai));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.bi));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Xh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Yh));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.a7));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Jc));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.tk));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.vk));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.uk));
        int i12 = zsb.wk;
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i12));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i12));
        d02 d02Var = this.Ea;
        if (d02Var != null) {
            arrayList.add(new ztb(d02Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i9));
            arrayList.add(new ztb(d02Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Ue));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ztb) obj).n = this.Da;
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
        return zsb.T0(str);
    }

    public final void h5() {
        es1 es1Var;
        ds1 ds1Var;
        ds1 ds1Var2;
        as1 as1Var = this.a0;
        if (as1Var != null && as1Var.o4) {
            MediaController.z().O = false;
            return;
        }
        TLRPC.Chat chat = this.e;
        if (chat != null && !ae2.v(chat)) {
            MediaController.z().O = false;
        } else if (!org.telegram.messenger.a.x && (((es1Var = this.d1) == null || es1Var.getVisibility() != 0) && (((ds1Var = this.T) == null || ds1Var.getVisibility() != 0) && ((ds1Var2 = this.g3) == null || ds1Var2.getVisibility() != 0)))) {
            MediaController.z().O = true;
        } else {
            MediaController.z().O = false;
        }
    }

    public final void h6() {
        if (this.N3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Da);
            this.N3 = undoView;
            undoView.setAdditionalTranslationY(gl.M(51.0f));
            this.m1.addView(this.N3, rxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final fv1 h7() {
        fv1 fv1Var = this.nd;
        if (fv1Var == null) {
            fv1 fv1Var2 = new fv1(this);
            this.nd = fv1Var2;
            return fv1Var2;
        }
        return fv1Var;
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
            nv6.d0(this.currentAccount).H0(false, true, null);
            ka(user.id, this.D8, false);
        }
    }

    public final void ha(boolean z, boolean z2) {
        if (this.S3) {
            gl.e3(new yy(this, (byte) 17), 200L);
            if (z2) {
                this.S3 = false;
            }
        }
        if (z && !this.ob) {
            gl.W2(getParentActivity(), this.classGuid);
        }
    }

    public final void hb(defpackage.yc2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.hb(yc2):void");
    }

    public final boolean hc() {
        as1 as1Var = this.a0;
        if (as1Var != null && as1Var.getVisibility() == 0) {
            SharedPreferences e1 = fg7.e1();
            if (!e1.getBoolean("gifhint", false)) {
                e1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.t2 == null) {
                    if (!this.t5) {
                        as1 as1Var2 = this.a0;
                        if (as1Var2 != null) {
                            as1Var2.a0();
                            nv6.d0(as1Var2.R).Y0(true, true, false, 0);
                            bz1 bz1Var = as1Var2.V0;
                            bz1Var.L(false, false);
                            bz1Var.Q(false, false);
                            bz1Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        cu1 cu1Var = this.m1;
                        int indexOfChild = cu1Var.indexOfChild(this.U);
                        if (indexOfChild != -1) {
                            as1 as1Var3 = this.a0;
                            as1Var3.a0();
                            nv6.d0(as1Var3.R).Y0(true, true, false, 0);
                            bz1 bz1Var2 = as1Var3.V0;
                            bz1Var2.L(false, false);
                            bz1Var2.Q(false, false);
                            bz1Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.L2 = view;
                            view.setBackgroundResource(2131232693);
                            int i = indexOfChild + 1;
                            cu1Var.addView(this.L2, i, rxe.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            kj5 w4 = w4(310.0f, 3, i, false);
                            this.t2 = w4;
                            w4.d = 2300L;
                            w4.u(ue6.M0(2131743913, null));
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

    public final void hd(boolean z) {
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
    public final boolean hideKeyboardOnShow() {
        z77 z77Var = this.m4;
        if (z77Var != null && z77Var.M1() == 0 && ae2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    public TLRPC.User i() {
        return this.f;
    }

    public final boolean i5(boolean z, boolean z2) {
        as1 as1Var = this.a0;
        if (as1Var == null || !as1Var.W0()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
            boolean z3 = this.a0.d1;
            hd hdVar = alertDialog$Builder.a;
            if (z3) {
                hdVar.S = ue6.M0(2131751352, null);
                hdVar.U = ue6.M0(2131751353, null);
            } else {
                hdVar.S = ue6.M0(2131751349, null);
                hdVar.U = ue6.M0(2131751350, null);
            }
            alertDialog$Builder.j(ue6.M0(2131751351, null), new f51((byte) 2, this, z2));
            alertDialog$Builder.g(ue6.M0(2131751728, null), null);
            showDialog(hdVar);
            return true;
        }
        return true;
    }

    public final ArrayList i6(z77 z77Var, boolean z) {
        ArrayList u = nf4.u(z77Var);
        int e1 = z77Var.e1();
        z77Var.A0();
        if (e1 != 0) {
            ArrayList arrayList = this.M6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                z77 z77Var2 = (z77) arrayList.get(size);
                if ((z77.B0(z77Var2.k) != this.d7 || z77.B0(z77Var.k) == this.d7) && (((this.h == null && z77Var2.e1() > e1) || (this.h != null && z77Var2.e1() < e1)) && ((z77.Q4(z77Var2.k) || z77Var2.g4()) && !z77Var2.R4() && !z77Var2.f4() && (!z || (z77Var2.k.media_unread && !z77Var2.N3()))))) {
                    u.add(z77Var2);
                }
            }
        }
        return u;
    }

    public final long i7() {
        z77 z77Var;
        TLRPC.Message message;
        z77 z77Var2;
        TLRPC.Message message2;
        if (!ae2.p0(this.e) || !ae2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.s4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (z77Var2 = this.H5) != null && (message2 = z77Var2.k) != null) {
            return bh3.n(message2.saved_peer_id);
        }
        if (i == 0 && (z77Var = this.F5) != null && (message = z77Var.k) != null) {
            return bh3.n(message.saved_peer_id);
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
        tL_messages_toggleBotInAttachMenu.bot = fg7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new yo1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void ia() {
        this.R4 = true;
        du1 du1Var = this.w9;
        gl.r(du1Var.f0);
        du1Var.z = false;
        vm1 vm1Var = new vm1(this, (byte) 29);
        int i = this.W7;
        if (i != 0) {
            sb(i, 0, false, this.V7 ? 1 : 0, true, 0, null, null, vm1Var);
            return;
        }
        int i2 = this.U7;
        if (i2 > 0) {
            sb(i2, 0, true, this.V7 ? 1 : 0, true, 0, null, null, vm1Var);
            return;
        }
        rb(!this.Rb, vm1Var);
        this.Rb = false;
        if (!this.V4.isEmpty()) {
            this.c5 = true;
            this.b5 = ((Integer) this.V4.get(0)).intValue();
        }
    }

    public final void ib() {
        sk7 j;
        mv1 mv1Var = this.Da;
        if (mv1Var != null) {
            Drawable l = mv1Var.l();
            if (this.fragmentView != null) {
                l = this.m1.getBackgroundImage();
            }
            if (l instanceof h92) {
                l = ((h92) l).c(true);
            }
            if (l instanceof sk7) {
                ((sk7) l).v(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof y67) && (j = ((y67) themedDrawable).j()) != null) {
                j.v(false);
            }
        }
    }

    public final void ic() {
        TLRPC.ChatFull chatFull = this.s8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                gl.e3(new yy(this, (byte) 4), 1000L);
            }
        }
    }

    public final void id(boolean z) {
        String M0;
        if (this.g4 != 3 && !lgc.w(this.f)) {
            er1 er1Var = this.p1;
            if (er1Var != null && this.s4 != 0) {
                if (this.x4) {
                    zd();
                } else {
                    boolean z2 = this.v4;
                    z77 z77Var = this.m4;
                    if (z2) {
                        if (z77Var != null && z77Var.x2()) {
                            this.p1.setTitle(ue6.G(this.m4.M1(), "Comments", new Object[0]));
                        } else {
                            this.p1.setTitle(ue6.M0(2131751953, null));
                        }
                    } else if (z77Var != null) {
                        er1Var.setTitle(ue6.G(z77Var.M1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.q4 != null) {
                if (this.m4.M1() == 0) {
                    if (this.v4) {
                        M0 = ue6.M0(2131747949, null);
                    } else {
                        M0 = ue6.M0(2131747891, null);
                    }
                } else {
                    M0 = ue6.M0(2131751332, null);
                }
                z77 z77Var2 = this.q4;
                z77Var2.k.message = M0;
                z77Var2.v = M0;
                if (z) {
                    this.D0.M(z77Var2, true, false);
                }
            }
        }
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int w0;
        if (a8()) {
            vsb resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                w0 = resourceProvider.g(zsb.w8);
            } else {
                w0 = zsb.w0(null, zsb.w8, true);
            }
            if (yn2.h(w0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = zsb.I.o();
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
        n5c n5cVar;
        ys1 ys1Var;
        w59 w59Var;
        if ((this.g4 == 5 && (this.M6.isEmpty() || this.s4 == 0)) || (((n5cVar = this.n0) != null && (n5cVar.y > 0.0f || n5cVar.c0)) || this.A9 || this.yd.f || !this.M9 || (((ys1Var = this.eb) != null && ys1Var.s) || ((w59Var = this.wa) != null && w59Var.a())))) {
            return false;
        }
        return true;
    }

    public final void j5() {
        if (!this.Lc) {
            this.Lc = true;
            if (!this.Mc && this.g4 == 0 && !getMessagesController().F1().b && getMessagesController().F1().c() > 2) {
                if (this.K1 != null && fg7.e1().getInt("savedhint", 0) < 1) {
                    this.K1.w();
                    this.Mc = true;
                    fg7.e1().edit().putInt("savedhint", fg7.e1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", fg7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.L1 != null && fg7.e1().getInt("savedsearchhint", 0) < 1) {
                    this.L1.w();
                    this.Mc = true;
                    fg7.e1().edit().putInt("savedsearchhint", fg7.e1().getInt("savedsearchhint", 0) + 1).apply();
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
            z77 z77Var = (z77) arrayList.get(i3);
            int i4 = z77Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.D0.N.add(z77Var);
            }
            i3++;
        }
        jr1 jr1Var = this.A0;
        if (jr1Var != null) {
            jr1Var.setEmptyView(null);
        }
        if (this.D0.N.isEmpty()) {
            qc(true);
        }
        xt1 xt1Var = this.D0;
        xt1Var.M = true;
        xt1Var.J(true);
        h6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 81, new bp1(this, i, i2, z), new un1(this, (byte) 18));
    }

    public final int j7() {
        return this.m1.getBackgroundSizeY();
    }

    public final boolean j8() {
        if (b8()) {
            return getMessagesController().F1().e();
        }
        l6c l6cVar = this.g2;
        if (l6cVar == null || !l6cVar.a.f) {
            return false;
        }
        if (!ae2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!lgc.w(user) || !user.bot_forum_sidebar) {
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
            nv6.d0(this.currentAccount).H0(false, true, null);
            ka(user.id, this.D8, false);
        }
    }

    public final void jb() {
        boolean z;
        z77 z77Var;
        CharSequence charSequence;
        boolean z2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j;
        es1 es1Var;
        as1 as1Var = this.a0;
        if (as1Var != null && as1Var.s2) {
            return;
        }
        TLRPC.SuggestedPost suggestedPost = null;
        if (!this.m5 && as1Var != null && (es1Var = this.d1) != null && es1Var.getVisibility() != 0) {
            z77Var = this.F5;
            charSequence = gl.n1(this.a0.getDraftMessage());
            z = this.a0.N3;
        } else {
            z = true;
            z77Var = null;
            charSequence = null;
        }
        if (this.E5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        nv6 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && gl.X0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Y = mediaDataController.Y(charSequenceArr, z2, false);
        long M5 = M5(z77Var);
        TLRPC.DraftMessage T = getMediaDataController().T(this.l6, M5);
        if (T != null) {
            richMessage = T.rich_message;
        } else {
            richMessage = null;
        }
        nv6 mediaDataController2 = getMediaDataController();
        long j2 = this.l6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (z77Var != null && !z77Var.p && z77Var.j1 == null && !this.E5) {
            message = z77Var.k;
        } else {
            message = null;
        }
        dv1 dv1Var = this.D5;
        la7 la7Var = this.y5;
        if (la7Var != null) {
            suggestedPost = la7Var.c();
        }
        TLRPC.SuggestedPost suggestedPost2 = suggestedPost;
        as1 as1Var2 = this.a0;
        if (as1Var2 != null) {
            j = as1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.U1(j2, M5, charSequence2, Y, message, dv1Var, suggestedPost2, j, !z, false, richMessage);
    }

    public final void jc(z77 z77Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        h31 G = p31.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new wl1(this, i);
        G.k(true);
        this.V3 = z77Var;
        this.W3 = i;
    }

    public final void jd(int i, z77 z77Var) {
        z77 z77Var2;
        SparseArray sparseArray = this.I6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (z77Var == null) {
            z77Var2 = new z77(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            z77Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            z77 z77Var3 = (z77) this.G6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (z77Var3 != null) {
                if (z77Var == null) {
                    z77Var3.C = z77Var2;
                } else {
                    z77Var3.C = z77Var;
                }
                xt1 xt1Var = this.D0;
                if (xt1Var != null) {
                    xt1Var.M(z77Var3, true, false);
                }
            }
        }
        if (z77Var == null) {
            sparseArray.remove(i);
        }
    }

    @Override
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean z3;
        String str2;
        E6(str, null);
        if (q5()) {
            if (!arrayList3.isEmpty() && !TextUtils.isEmpty(str)) {
                ica b = ica.b(str, this.l6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = W6();
                z3 = z2;
                b.L = z3;
                b.Q = j2;
                b.R = i7();
                b.T = this.y5;
                kca.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.l6, false, false, true, 0, 0, null, -1, j2, i7(), this.y5);
            k5 accountInstance = getAccountInstance();
            kca.U(i, this.l6, j, j2, i7(), accountInstance, this.D5, null, this.F5, this.m4, this.H5, this.y5, null, W6(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            D4();
        }
    }

    public final void k5() {
        yc2 yc2Var;
        kj5 kj5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        kj5 kj5Var2 = this.M1;
        if (kj5Var2 != null && !kj5Var2.W && !this.Oc && this.Lc && !this.yd.f && System.currentTimeMillis() - this.Nc > 1800 && fg7.e1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof yc2) {
                        yc2Var = (yc2) childAt;
                        l99 l99Var = yc2Var.O;
                        z77 primaryMessageObject = yc2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !l99Var.s.isEmpty()) {
                            yc2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + l99Var.c;
                            if (f >= gl.M(240.0f) && f <= (gl.q.y - gl.M(25.0f)) - gl.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    yc2Var = null;
                    break;
                }
            }
            if (yc2Var != null) {
                l99 l99Var2 = yc2Var.O;
                this.Oc = true;
                yc2Var.getLocationInWindow(iArr);
                this.M1.setTranslationY(((iArr[1] - kj5Var.getTop()) - gl.M(120.0f)) + l99Var2.c);
                this.M1.p(0.0f, (((i99) l99Var2.s.get(0)).z / 2.0f) + (-gl.M(16.0f)) + iArr[0] + l99Var2.b);
                this.M1.w();
                fg7.e1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            gl.r(new yy(this, (byte) 16));
            gl.e3(new yy(this, (byte) 16), 2000L);
        }
    }

    public final void k6(yc2 yc2Var, z77 z77Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        yc2 yc2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        z77 z77Var2 = z77Var;
        final fv0 fv0Var = new fv0(this, z77Var2, characterStyle, (byte) 26);
        hx5 L = hx5.L(this, yc2Var);
        cz9 cz9Var = new cz9(getParentActivity(), this.Da);
        L.p = new rm1(cz9Var, (byte) 0);
        if (!str.startsWith("video?") && !y01.g(Uri.parse(str), false, null)) {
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
            yc2Var2 = yc2Var;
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
            String M0 = ue6.M0(i4, null);
            z4 = z;
            i = 2131232273;
            str2 = "mailto:";
            nd7 nd7Var = new nd7(this, str, characterStyle, z77Var2, yc2Var, z2, z3, fv0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            z77Var2 = z77Var2;
            z6 = z2;
            yc2Var2 = yc2Var;
            L.b(i3, M0, nd7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, ue6.M0(2131747512, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    fv0 fv0Var2 = fv0Var;
                    ov1 ov1Var = this;
                    switch (b) {
                        case 0:
                            ov1Var.R8(fv0Var2, str3);
                            return;
                        default:
                            ov1Var.S8(fv0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !T2) {
            L.b(2131231932, ue6.M0(2131747510, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    fv0 fv0Var2 = fv0Var;
                    ov1 ov1Var = this;
                    switch (b) {
                        case 0:
                            ov1Var.R8(fv0Var2, str3);
                            return;
                        default:
                            ov1Var.S8(fv0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia m1 = z77.m1(z77Var2);
        if ((m1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = m1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            L.b(2131231841, ue6.M0(2131747509, null), new tm1(this, z77Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751720;
        } else if (startsWith) {
            i2 = 2131751718;
        } else {
            i2 = 2131751719;
        }
        L.b(2131232111, ue6.M0(i2, null), new kg(this, str, z77Var2, startsWith, (byte) 5), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232523, ue6.M0(2131742491, null), new vl1(this, str, (byte) 2), false);
        }
        cz9Var.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            cz9Var.f(yc2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof idc) {
            String d = y01.d(((idc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            cz9Var.f(yc2Var2, characterStyle2, spannableString2, false);
        } else {
            cz9Var.f(yc2Var2, characterStyle2, null, false);
        }
        showDialog(cz9Var);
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
            z77 z77Var = (z77) m00.g(1, arrayList);
            if ((((z77) arrayList.get(0)).k.date >= i && z77Var.k.date <= i) || (z77Var.k.date >= i && this.U6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    z77 z77Var2 = (z77) arrayList.get(size);
                    if (z77Var2.k.date >= i && z77Var2.e1() != 0) {
                        int e1 = z77Var2.e1();
                        if (z77.B0(z77Var2.k) == this.d7) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                        J(e1, 0, i4, 0, false, true);
                        return;
                    }
                }
            } else if (!bh3.B(this.l6)) {
                int M0 = this.C0.M0();
                int K0 = this.C0.K0();
                while (true) {
                    if (K0 <= M0) {
                        xt1 xt1Var = this.D0;
                        int i5 = xt1Var.K;
                        if (K0 >= i5 && K0 < xt1Var.L && (message = ((z77) arrayList.get(K0 - i5)).k) != null) {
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
                this.q9.o(i2);
                hd hdVar = this.ic;
                if (hdVar != null) {
                    hdVar.dismiss();
                }
                dd(false);
                hd hdVar2 = new hd(3, this.Da, getParentActivity());
                this.ic = hdVar2;
                hdVar2.setOnCancelListener(this.La);
                this.ic.q(1000L);
                int i6 = this.n6;
                this.s9 = i6;
                this.u9 = false;
                this.z6.add(Integer.valueOf(i6));
                this.t9 = 0;
                this.v9 = false;
                fg7 messagesController = getMessagesController();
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
                Rc();
                this.n3.setTag(null);
            }
        }
    }

    public final void k9(TLRPC.User user, AtomicBoolean atomicBoolean, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = fg7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new yo1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void ka(long j, String str, boolean z) {
        la();
        r41 r41Var = this.Y1;
        if (r41Var != null) {
            r41Var.a1(j, str, z, false);
        }
    }

    public final void kb() {
        yc2 yc2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.A0.getChildCount()) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof eg2) && childAt.getBottom() > 0 && childAt.getTop() < this.A0.getHeight()) {
                yc2Var = childAt;
                break;
            }
            if (childAt instanceof yc2) {
                yc2 yc2Var2 = (yc2) childAt;
                int min = Math.min(yc2Var2.getBottom(), this.A0.getHeight()) - Math.max(0, yc2Var2.getTop());
                if (min > i2) {
                    yc2Var = yc2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (yc2Var != null) {
            mr1 mr1Var = this.C0;
            this.A0.getClass();
            mr1Var.h1(RecyclerView.S(yc2Var), yc2Var.getTop() - ((int) this.R9), false);
        }
    }

    public final void kc(boolean z) {
        boolean z2;
        j02 j02Var = this.y1;
        if (j02Var != null) {
            if (z && !ae2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            j02Var.e(2, z2, true);
            if (!z) {
                this.U7 = 0;
            }
        }
    }

    public final void kd(boolean z) {
        as1 as1Var = this.a0;
        if (as1Var != null) {
            as1Var.G2(z);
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
            xt1 xt1Var = this.D0;
            if (xt1Var.O) {
                int i6 = xt1Var.F;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().R0();
                    return;
                }
                return;
            }
            final int b = xt1Var.b();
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
                    ci5 a = ci5.a(this.currentAccount);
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
            gl.d3(new Runnable() {
                @Override
                public final void run() {
                    ov1.this.o8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void l6(CharacterStyle characterStyle, boolean z, z77 z77Var, yc2 yc2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        z77 z77Var2;
        z77 z77Var3;
        z77 z77Var4;
        TLRPC.WebPage webPage2;
        z77 z77Var5;
        yc2 yc2Var2;
        z77 messageObject;
        ArrayList arrayList;
        u77 u77Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!Y7() && (z77Var == null || (message = z77Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            yc2 yc2Var3 = null;
            if (characterStyle instanceof fdc) {
                if (objArr == null || a() == 489000) {
                    ((fdc) characterStyle).a();
                    h6();
                    UndoView undoView = this.N3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && yc2Var != null) {
                    yc2Var.i3(-1);
                }
            } else if (characterStyle instanceof jdc) {
                TLRPC.User X1 = getMessagesController().X1(Utilities.A(((jdc) characterStyle).getURL()));
                if (X1 != null) {
                    fg7.s1(this.currentAccount).I3(X1, null, this, 0);
                }
                if (z && yc2Var != null) {
                    yc2Var.i3(-1);
                }
                X9(z77Var, false, false);
            } else if (characterStyle instanceof mq4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((mq4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = yc2Var.getMessageObject()) == null) {
                    yc2Var2 = yc2Var;
                } else {
                    if (messageObject.c1() != 0 && (u77Var = (u77) this.P6.f(messageObject.c1())) != null) {
                        arrayList = u77Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = nf4.u(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = ue6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    hx5 L = hx5.L(this, yc2Var);
                    cz9 cz9Var = new cz9(getParentActivity(), this.Da);
                    L.p = new rm1(cz9Var, (byte) 0);
                    L.b(2131232111, ue6.M0(2131746051, null), new an1(this, cz9Var, A, (byte) 0), false);
                    yc2Var2 = yc2Var;
                    L.b(2131232085, ue6.M0(2131746052, null), new ce7(this, L, messageObject, yc2Var, A, tL_messageEntityFormattedDate, cz9Var, (byte) 5), false);
                    L.b(2131232270, ue6.M0(2131746050, null), new bn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, cz9Var, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    cz9Var.e(L);
                    cz9Var.f(yc2Var2, characterStyle, spannableString, false);
                    showDialog(cz9Var);
                }
                if (yc2Var2 != null) {
                    yc2Var2.i3(-1);
                }
            } else if (characterStyle instanceof gdc) {
                String url = ((gdc) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    m6(yc2Var, characterStyle, url.substring(4));
                    if (z && yc2Var != null) {
                        yc2Var.i3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.G6;
                if (z77Var != null) {
                    if (url.startsWith("/")) {
                        if (ddc.h) {
                            as1 as1Var = this.a0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            as1Var.L1(z77Var, url, z, z4);
                            if (!z && this.a0.getFieldText() == null) {
                                C7(false);
                            }
                        }
                        if (z && yc2Var != null) {
                            yc2Var.i3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (z77Var.d5()) {
                            webPage2 = z77Var.k.media.webpage;
                            z77Var4 = z77Var;
                        } else {
                            z77 z77Var6 = z77Var.C;
                            if (z77Var6 != null && z77Var6.d5()) {
                                z77Var4 = z77Var.C;
                                webPage2 = z77Var4.k.media.webpage;
                            } else {
                                z77Var4 = z77Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            rw3.D0(this, z77Var4, this.fb, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, W7());
                            return;
                        }
                        if (!z77.K4(z77Var4.k) && (z77Var5 = z77Var4.C) != null) {
                            if (z77.B0(z77Var5.k) == this.l6) {
                                c = 0;
                            }
                            z77 z77Var7 = (z77) sparseArrayArr[c].get(z77Var4.C.e1());
                            if (z77Var7 == null) {
                                z77Var4 = z77Var4.C;
                            } else {
                                z77Var4 = z77Var7;
                            }
                        } else {
                            yc2Var3 = yc2Var;
                        }
                        z77Var4.c0 = intValue / ((float) z77Var4.L0());
                        va(yc2Var3, z77Var4);
                        return;
                    }
                }
                if (z77Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!z77Var.I3() && (z77Var3 = z77Var.C) != null) {
                        if (z77.B0(z77Var3.k) == this.l6) {
                            c2 = 0;
                        }
                        z77Var2 = (z77) sparseArrayArr[c2].get(z77Var.C.e1());
                    } else {
                        z77Var2 = z77Var;
                    }
                    if (z77Var2 != null) {
                        float f = intValue2;
                        float L0 = f / ((float) z77Var2.L0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(z77Var2)) {
                            z77Var2.b0 = L0;
                            mediaController.k0(z77Var2, L0);
                            if (mediaController.G()) {
                                mediaController.V(z77Var2);
                            }
                        } else {
                            z77Var2.c0 = f / ((float) z77Var2.L0());
                            mediaController.V(z77Var2);
                        }
                        if (z && yc2Var != null) {
                            yc2Var.i3(-1);
                        }
                        if (!z77.Q4(z77Var2.k)) {
                            showDialog(new s20(getParentActivity(), this.Da));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c D = c.D(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    qba qbaVar = new qba(this, yc2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        qq1 Y9 = Y9(yc2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (Y9 != null) {
                            Y9.b = new cn1(zArr, (byte) 0);
                            Y9.d();
                        }
                        D.m0(new dn1(this, zArr, Y9, userArr, qbaVar, (byte) 0), substring);
                    } else {
                        qbaVar.run();
                    }
                    if (yc2Var != null) {
                        yc2Var.i3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    qq1 Y92 = Y9(yc2Var, characterStyle);
                    TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
                    tL_payments_getBankCardData.number = substring2;
                    Y92.b = new im1(this, getConnectionsManager().sendRequest(tL_payments_getBankCardData, new tn0(this, Y92, yc2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().s3, 1, true), (byte) 5);
                    Y92.d();
                    yc2Var.i3(-1);
                } else {
                    na(characterStyle, url, z, yc2Var, z77Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    m6(yc2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    k6(yc2Var, z77Var, characterStyle, url2);
                    if (yc2Var != null) {
                        yc2Var.i3(-1);
                    }
                } else {
                    X9(z77Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        y01.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof idc;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || gl.E3(url2)) {
                        if (z77Var != null) {
                            i2 = z77Var.e1();
                        } else {
                            i2 = 0;
                        }
                        if (sa(url2, yc2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (z77Var != null) {
                            TLRPC.MessageMedia messageMedia = z77Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = z77Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || y01.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    bc4.g.K(url2);
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(z77Var) == null) {
                                        createArticleViewer(false).L(z77Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (z77Var != null) {
                            i = z77Var.e1();
                        } else {
                            i = 0;
                        }
                        if (!sa(url2, yc2Var, characterStyle, i, 1)) {
                            z3 = z5;
                        } else {
                            return;
                        }
                    }
                    if (y01.A(url2)) {
                        z2 = false;
                    } else {
                        z2 = z3;
                    }
                    Na(2, url2, characterStyle, yc2Var, z2);
                }
            }
        }
    }

    public final float l7() {
        l6c l6cVar = this.g2;
        if (l6cVar != null) {
            return l6cVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void l8(m8 m8Var) {
        if (Build.VERSION.SDK_INT >= 30 && m8Var != null && m8Var.isShowing()) {
            View contentView = m8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final wd7 wd7Var = new wd7(this, rootView, zArr, m8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(wd7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new dl1(wd7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void l9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof TLRPC.TL_attachMenuBotsBot) {
            TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject;
            fg7.s1(this.currentAccount).j4(tL_attachMenuBotsBot.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
            if (i() != null) {
                tLObject2 = i();
            } else {
                tLObject2 = this.e;
            }
            if (!nv6.v(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    ksb.y(null, 2131753089, p31.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    ksb.y(null, 2131753092, p31.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    ksb.y(null, 2131753088, p31.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !ae2.V(chat)) {
                        ksb.y(null, 2131753090, p31.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && ae2.V(chat2)) {
                        ksb.y(null, 2131753091, p31.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                ka(user.id, this.D8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                wx wxVar = new wx(getParentActivity());
                wxVar.setColor(zsb.w0(null, zsb.ia, false));
                xtb.h(zsb.L5, null, wxVar);
                wxVar.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                hd hdVar = alertDialog$Builder.a;
                hdVar.W = wxVar;
                hdVar.U = gl.T2(ue6.a0("BotRequestAttachPermission", null, 2131752969, lgc.r(user)));
                alertDialog$Builder.j(ue6.M0(2131753138, null), new nt(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    vh2 vh2Var = new vh2(5, getResourceProvider(), getParentActivity());
                    vh2Var.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
                    vh2Var.setBackground(zsb.L0(false));
                    vh2Var.setMultiline(true);
                    vh2Var.e(gl.T2(ue6.a0(null, null, 2131747499, lgc.r(user))), "", true, false, false);
                    if (ue6.a0) {
                        M = gl.M(16.0f);
                    } else {
                        M = gl.M(8.0f);
                    }
                    if (ue6.a0) {
                        M2 = gl.M(8.0f);
                    } else {
                        M2 = gl.M(16.0f);
                    }
                    vh2Var.setPadding(M, 0, M2, 0);
                    vh2Var.setOnClickListener(new fc1(vh2Var, atomicBoolean, (byte) 7));
                    hdVar.H = (byte) 6;
                    alertDialog$Builder.n(vh2Var);
                }
                alertDialog$Builder.o();
            } else {
                t2d.a(getParentActivity(), new et(this, user, tL_attachMenuBot, (byte) 9), null);
            }
        }
    }

    public final void la() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            as1 as1Var = this.a0;
            if (as1Var == null || TextUtils.isEmpty(as1Var.getSlowModeTimer())) {
                as1 as1Var2 = this.a0;
                if (as1Var2 != null && as1Var2.N7.f) {
                    z = true;
                } else {
                    z = false;
                }
                R5();
                r41 r41Var = this.Y1;
                if (!z && this.g4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                r41Var.V2 = z2;
                r41Var.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                TLRPC.Chat chat = this.e;
                if ((chat == null || this.y5 == null) && !z && this.g4 != 9) {
                    if (chat != null && !ae2.N(chat) && this.e.slowmode_enabled) {
                        this.Y1.X0(10, true);
                    } else {
                        this.Y1.X0(-1, true);
                    }
                } else {
                    this.Y1.X0(1, true);
                }
                r41 r41Var2 = this.Y1;
                r41Var2.b2 = true;
                r41Var2.B2.setVisibility(0);
                r41Var2.Z1 = (byte) 0;
                r41Var2.G0 = false;
                r41Var2.H0 = false;
                r41Var2.o1 = true;
                r41Var2.K0 = null;
                r7 r7Var = r41Var2.w2;
                if (r7Var != null) {
                    r41Var2.v2.setTranslationY(0.0f);
                    r7Var.setVisibility(8);
                }
                this.Y1.v0();
                this.Y1.j0().setText(this.a0.getFieldText());
                r41 r41Var3 = this.Y1;
                r41Var3.z0 = this.Da;
                showDialog(r41Var3);
            }
        }
    }

    public final void lb(defpackage.z77 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.lb(z77):void");
    }

    public final void lc(boolean z) {
        int i;
        if (this.Z3 != null) {
            qm0 qm0Var = this.yd;
            if (qm0Var.f != z) {
                qm0Var.a(z, true);
                if (!z && this.g4 == 7) {
                    a86 a86Var = (a86) this.a4.getLayoutManager();
                    Object E = this.b4.E((a86Var.M0() + a86Var.K0()) / 2);
                    Object E2 = this.b4.E(a86Var.K0());
                    Object E3 = this.b4.E(a86Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.D0.G();
                        int K0 = this.C0.K0();
                        int M0 = this.C0.M0();
                        int i2 = ((z77) E).k.id;
                        int i3 = ((z77) E2).k.id;
                        int i4 = ((z77) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((z77) G.get(i6)).k.id == i3) {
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
                            if (((z77) G.get(i6)).k.id == i4) {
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
                            if (((z77) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.C0.g1(this.D0.K + i5, (this.A0.getHeight() - U6((z77) G.get(i5), true)) / 2);
                        }
                    }
                }
                hn hnVar = this.k3;
                if (hnVar != null) {
                    if (qm0Var.f) {
                        i = 2131745538;
                    } else {
                        i = 2131745537;
                    }
                    hnVar.c(ue6.M0(i, null), !ue6.a0, true);
                }
                kj5 kj5Var = this.M1;
                if (kj5Var != null && kj5Var.W) {
                    kj5Var.f(true);
                }
                mt1 mt1Var = this.Q1;
                if (mt1Var != null && mt1Var.W) {
                    mt1Var.f(true);
                }
                as1 as1Var = this.a0;
                if (as1Var != null) {
                    as1Var.M0();
                }
                md();
            }
        }
    }

    public final void ld(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        j02 j02Var = this.y1;
        boolean z3 = false;
        if (j02Var != null) {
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
            j02Var.b(6).c = z;
            u07 u07Var = j02Var.e[6];
            if (u07Var != null) {
                ((rv1) u07Var.b).b(z, true);
            }
            j02 j02Var2 = this.y1;
            if (this.pb) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            j02Var2.b(5).c = z2;
            u07 u07Var2 = j02Var2.e[5];
            if (u07Var2 != null) {
                ((rv1) u07Var2.b).b(z2, true);
            }
        }
        this.L3 = i3;
        this.M3 = i2;
        md();
        hn hnVar = this.k3;
        if (hnVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            hnVar.setClickable(z3);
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
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        E6(((jca) arrayList.get(0)).d, ((jca) arrayList.get(0)).i);
        kca.W(getAccountInstance(), arrayList, this.l6, this.F5, this.m4, null, this.D5, true, false, this.H5, null, z, i, 0, ((jca) arrayList.get(0)).t, null, W6(), 0L, false, j, i7(), this.y5, null, false);
        D4();
        if (i != 0) {
            int i2 = this.h4;
            if (i2 == -1) {
                this.h4 = 0;
                i2 = 0;
            }
            this.h4 = arrayList.size() + i2;
            kd(true);
        }
    }

    public final void m5(z77 z77Var) {
        if (z77Var.D == 4 && !this.I8) {
            boolean z = sja.a;
            if (!fg7.e1().contains("mapPreviewType")) {
                this.I8 = true;
                ij.p0(getParentActivity(), this.currentAccount, new vm1(this, (byte) 8), true, this.Da);
            }
        }
    }

    public final void m6(yc2 yc2Var, CharacterStyle characterStyle, String str) {
        qq1 Y9 = Y9(yc2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().l0.get(lb8.h(str, false));
        tu0 tu0Var = new tu0(this, yc2Var, str, tL_contact, characterStyle, (byte) 3);
        if (tL_contact != null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                tu0Var.a(X1);
                return;
            } else {
                getMessagesStorage().a.c(new fv0(this, tL_contact, tu0Var, (byte) 27));
                return;
            }
        }
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = lb8.h(str, false);
        Y9.b = new im1(this, getConnectionsManager().sendRequest(tL_contacts_resolvePhone, new qn0(this, Y9, tu0Var, (byte) 15)), (byte) 2);
        Y9.d();
    }

    public final int m7() {
        return (int) (l7() * gl.M(71.0f));
    }

    public final boolean m8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.m8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void m9(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                TLRPC.User user = tL_contacts_resolvedPeer.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    TLRPC.TL_messages_getAttachMenuBot tL_messages_getAttachMenuBot = new TLRPC.TL_messages_getAttachMenuBot();
                    tL_messages_getAttachMenuBot.bot = fg7.s1(this.currentAccount).o1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getAttachMenuBot, new pl(this, user, (byte) 14));
                }
            }
        }
    }

    public final void ma() {
        vx2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        R5();
        this.Y1.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.Y1.X0(1, false);
        r41 r41Var = this.Y1;
        r41Var.Y2 = true;
        r41Var.b0(null);
        this.Y1.v0();
        r41 r41Var2 = this.Y1;
        r41Var2.z0 = this.Da;
        if (this.visibleDialog != null) {
            r41Var2.show();
        } else {
            showDialog(r41Var2);
        }
    }

    public final void mb(long j) {
        mr1 mr1Var;
        z77 messageObject;
        int g7;
        int abs;
        int i = -1;
        if (this.A0 != null && (mr1Var = this.C0) != null && mr1Var.y < 0) {
            int i2 = 0;
            if (this.W6[0] && mr1Var.K0() == 0) {
                this.F7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                if (RecyclerView.S(childAt) >= 0 && (childAt instanceof yc2) && (messageObject = ((yc2) childAt).getMessageObject()) != null && messageObject.Y1() == j && (abs = Math.abs((g7 = g7(childAt)))) < i3) {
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

    public final void mc(TLRPC.TL_game tL_game, z77 z77Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
            String M0 = ue6.M0(2131689472, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            if (X1 != null) {
                str3 = pw2.m(0, X1.first_name, X1.last_name);
            }
            hdVar.U = ue6.a0(null, null, 2131752991, str3);
            alertDialog$Builder.j(ue6.M0(2131747550, null), new cp1(this, tL_game, z77Var, str, j));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            showDialog(hdVar);
            return;
        }
        String p = lgc.p(X1);
        if (!gl.P1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (X1 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new x4d(str, str2, tL_game.title, tL_game.short_name, z77Var));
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
        x4d.Z(str, z77Var, parentActivity, str6, str3);
    }

    public final void md() {
        hn hnVar = this.j3;
        if (hnVar != null) {
            boolean z = !ue6.a0;
            int i = this.L3;
            if (i < 0) {
                hnVar.c("", z, true);
            } else if (i == 0) {
                hnVar.c(ue6.M0(2131747890, null), z, true);
            } else if (this.G3) {
                hnVar.c(ue6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.g4 != 7 && !this.yd.f) {
                hnVar.c(ue6.a0(null, null, 2131747548, Integer.valueOf(this.M3 + 1), Integer.valueOf(this.L3)), z, true);
            } else {
                hnVar.c(ue6.G(i, "SearchMessagesResultCount", ue6.E(i, ' ')), z, true);
            }
        }
    }

    @Override
    public final boolean n() {
        return this.Q9;
    }

    public final void n5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.n5(boolean):void");
    }

    public final void n6(defpackage.tf0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.n6(tf0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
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
                ij.c0(this.currentAccount, tL_error, this, tLObject2, new Object[0]);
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
            getNotificationCenter().k(kr7.Q, Long.valueOf(j));
            getMessagesController().h5(null);
            getNotificationCenter().k(kr7.r, new Object[0]);
            kr7 notificationCenter = getNotificationCenter();
            int i2 = fg7.s5;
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
            Nc(false);
        }
    }

    public final void n9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.z77 r11, defpackage.yc2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.n9(java.lang.String, android.text.style.CharacterStyle, z77, yc2, int, int):void");
    }

    public final void na(final CharacterStyle characterStyle, final String str, boolean z, final yc2 yc2Var, final z77 z77Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (yc2Var != null) {
                    yc2Var.i3(-1);
                }
                String substring = str.substring(1);
                qq1 Y9 = Y9(yc2Var, characterStyle);
                TLObject c2 = getMessagesController().c2(substring);
                dn1 dn1Var = new dn1(this, Y9, yc2Var, substring, characterStyle);
                TL_account.checkUsername checkusername = new TL_account.checkUsername();
                checkusername.username = substring;
                Y9.b = new im1(this, getConnectionsManager().sendRequest(checkusername, new tn0(this, c2, dn1Var, substring, Y9, (byte) 4)), (byte) 6);
                Y9.d();
                return;
            } else if (characterStyle == null) {
                yx0 yx0Var = new yx0(1, (vsb) this.Da, (Context) getParentActivity(), false);
                yx0Var.G();
                if (str.startsWith("video?")) {
                    i = Utilities.z(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    yx0Var.O = gl.h0(i2, false, false);
                    yx0Var.P = false;
                } else {
                    yx0Var.O = y01.d(str, true);
                    yx0Var.P = false;
                    yx0Var.Q = true;
                }
                CharSequence[] charSequenceArr = (Y7() || !(z77Var == null || (message = z77Var.k) == null || !message.noforwards)) ? new CharSequence[]{ue6.M0(2131747536, null)} : new CharSequence[]{ue6.M0(2131747536, null), ue6.M0(2131751724, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        ov1.this.n9(str, characterStyle, z77Var, yc2Var, i2, i3);
                    }
                };
                yx0Var.L = charSequenceArr;
                yx0Var.K = onClickListener;
                yx0Var.G0 = new o1(yc2Var, (byte) 12);
                showDialog(yx0Var);
                return;
            } else {
                if (yc2Var != null) {
                    yc2Var.i3(-1);
                }
                k6(yc2Var, z77Var, characterStyle, str);
                return;
            }
        }
        X9(z77Var, false, false);
        String c = y01.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!ae2.O(lowerCase, this.e) && !lgc.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().H3(lowerCase, this, 0, Y9(yc2Var, characterStyle));
                    return;
                } else {
                    Na(0, str, characterStyle, yc2Var, false);
                    return;
                }
            }
            er1 er1Var = this.p1;
            if (er1Var != null) {
                er1Var.e(false, false);
            } else {
                Pb();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Na(0, str, characterStyle, yc2Var, false);
        } else {
            int i3 = this.g4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new th5(str, this.resourceProvider));
                    return;
                } else {
                    ra(str, false);
                    return;
                }
            }
            this.p9.h(str);
            if (this.g4 != 7) {
                finishFragment();
            }
        }
    }

    public final void nb() {
        int i;
        int i2;
        jr1 jr1Var = this.A0;
        if (jr1Var != null && this.C0 != null) {
            for (int childCount = jr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                i2 = RecyclerView.S(childAt);
                if (i2 >= 0) {
                    if (childAt instanceof yc2) {
                        if (((yc2) childAt).getCurrentMessagesGroup() == null) {
                            i = g7(childAt);
                            break;
                        }
                    } else if (childAt instanceof rl1) {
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

    public final void nc(boolean z) {
        yy yyVar = this.vc;
        if (z) {
            if (yyVar == null) {
                yy yyVar2 = new yy(this, (byte) 2);
                this.vc = yyVar2;
                gl.e3(yyVar2, 100L);
                return;
            }
            return;
        }
        if (yyVar != null) {
            gl.r(yyVar);
        }
        this.vc = null;
        this.uc = false;
        dd(true);
    }

    public final void nd() {
        c6();
        String str = this.J3;
        if (str != null) {
            this.s2.e.setText(ue6.a0(null, null, 2131749100, str));
            this.a4.setEmptyView(this.s2);
            return;
        }
        this.a4.setEmptyView(null);
        this.s2.setVisibility(8);
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.g4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof ov1) && ((ov1) eVar).W7()) {
                return false;
            }
        }
        if (this.Z6 && !this.wb) {
            return true;
        }
        return false;
    }

    public final void o5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.o5():void");
    }

    public final void o6(int r35, java.lang.Object... r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.o6(int, java.lang.Object[]):void");
    }

    public final z77 o7() {
        View view = this.x9;
        if (view instanceof yc2) {
            return ((yc2) view).getMessageObject();
        }
        if (view instanceof rl1) {
            return ((rl1) view).getMessageObject();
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
                    fg7 messagesController = getMessagesController();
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
                    fg7 messagesController2 = getMessagesController();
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
                    fg7 messagesController3 = getMessagesController();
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
                fg7 messagesController4 = getMessagesController();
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
                fg7 messagesController5 = getMessagesController();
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
            SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
            edit.putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
            this.V4.clear();
            this.X4.clear();
            this.Z4 = 0;
            this.d5 = 0;
            this.e5 = 0;
            ed(0, true);
        }
        if (ae2.p0(this.e) && ae2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                ui7 messagesStorage = getMessagesStorage();
                messagesStorage.a.c(new jh7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().g0(j, 0, getMessagesController().j1(-this.e.id));
                getMessagesController().h4.s(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.l6, z);
            ui7 messagesStorage2 = getMessagesStorage();
            long j2 = this.l6;
            messagesStorage2.getClass();
            messagesStorage2.J(new wh7(messagesStorage2, j2, (byte) 0));
            s3c s3cVar = getMessagesController().h4;
            s3cVar.getClass();
            gl.d3(new gq2((Object) s3cVar, -this.l6, true, (byte) 4));
        }
        this.e6.put(j, 0);
        l6c l6cVar = this.g2;
        if (l6cVar != null) {
            l6cVar.setAllTopicsHidden(false);
        }
        if (j == this.s4) {
            J5(false, null);
            this.D0.J(false);
        }
    }

    public final void oa(long j, final z77 z77Var, int i, final long j2, final int i2, final int i3, final z77 z77Var2) {
        int i4 = i;
        final TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = fg7.l1(M0);
        tL_messages_getDiscussionMessage.msg_id = i4;
        if (r11.a) {
            zd4.b("getDiscussionMessage chat = " + M0.id + " msg_id = " + i4);
        }
        this.hd = 0;
        this.id = false;
        this.kd = null;
        this.ld = null;
        jr1 jr1Var = this.A0;
        if (jr1Var != null) {
            jr1Var.l1();
        }
        if (this.gd != -1) {
            getConnectionsManager().cancelRequest(this.gd, false);
        }
        if (this.fd != -1) {
            getConnectionsManager().cancelRequest(this.fd, false);
        }
        if (z77Var2 != null) {
            i4 = z77Var2.e1();
        }
        this.hd = i4;
        this.id = false;
        this.jd = System.currentTimeMillis();
        jr1 jr1Var2 = this.A0;
        if (jr1Var2 != null) {
            jr1Var2.l1();
        }
        final int i5 = this.dd + 1;
        this.dd = i5;
        this.fd = getConnectionsManager().sendRequest(tL_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final ov1 ov1Var = ov1.this;
                final int i6 = i5;
                final int i7 = i2;
                final long j3 = j2;
                final int i8 = i3;
                final z77 z77Var3 = z77Var2;
                final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage2 = tL_messages_getDiscussionMessage;
                final TLRPC.Chat chat = M0;
                final z77 z77Var4 = z77Var;
                gl.d3(new xj1(ov1Var, new Runnable(i6, i7, j3, tLObject, i8, z77Var3, tL_messages_getDiscussionMessage2, chat, z77Var4) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final z77 f;
                    public final TLRPC.TL_messages_getDiscussionMessage h;
                    public final TLRPC.Chat n;
                    public final z77 r;

                    {
                        this.d = tLObject;
                        this.e = i8;
                        this.f = z77Var3;
                        this.h = tL_messages_getDiscussionMessage2;
                        this.n = chat;
                        this.r = z77Var4;
                    }

                    @Override
                    public final void run() {
                        int i9;
                        final ov1 ov1Var2 = ov1.this;
                        if (this.b != ov1Var2.dd) {
                            return;
                        }
                        ov1Var2.fd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            ov1Var2.kd = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            ov1Var2.getMessagesController().j4(ov1Var2.kd.users, false);
                            ov1Var2.getMessagesController().c4(ov1Var2.kd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = ov1Var2.kd;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i10 = 0; i10 < ov1Var2.kd.messages.size(); i10++) {
                                TLRPC.Message message = ov1Var2.kd.messages.get(i10);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i11 = this.c;
                        final int i12 = this.e;
                        final z77 z77Var5 = this.f;
                        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage3 = this.h;
                        final TLRPC.Chat chat2 = this.n;
                        final z77 z77Var6 = this.r;
                        if (size > 0) {
                            TLRPC.Message message2 = (TLRPC.Message) arrayList.get(0);
                            TLRPC.TL_messages_getReplies tL_messages_getReplies = new TLRPC.TL_messages_getReplies();
                            tL_messages_getReplies.peer = ov1Var2.getMessagesController().m1(message2.peer_id);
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
                            final int i13 = ov1Var2.ed + 1;
                            ov1Var2.ed = i13;
                            ov1Var2.gd = ov1Var2.getConnectionsManager().sendRequest(tL_messages_getReplies, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    gl.d3(new gp1(ov1.this, i13, tLObject3, tL_error2, i11, z77Var5, tL_messages_getDiscussionMessage3, chat2, i12, z77Var6, (byte) 0));
                                }
                            });
                            return;
                        }
                        ov1Var2.Oa(ov1Var2.kd, ov1Var2.ld, i11, z77Var5, tL_messages_getDiscussionMessage3, chat2, i12, z77Var6);
                    }
                }, (byte) 13));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.fd, this.classGuid);
    }

    public final boolean ob() {
        as1 as1Var = this.a0;
        if (as1Var != null && as1Var.X0() && !this.a0.d1 && !MediaController.z().J()) {
            this.o5 = true;
            as1 as1Var2 = this.a0;
            this.p5 = as1Var2.P;
            this.q5 = as1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void oc(yc2 yc2Var, int i, int i2, int i3) {
        if (!this.C2.W || this.bc != yc2Var || this.cc != i3) {
            z77 messageObject = yc2Var.getMessageObject();
            if (messageObject != null && (z77.m1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) z77.m1(messageObject);
                if (z77.V4(tL_messageMediaPoll) && !z77.T4(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.C2.u(ue6.M0(2131746878, null));
                        this.bc = yc2Var;
                        this.cc = i3;
                        this.C2.x(u7(yc2Var, i2), v7(yc2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.C2.u(ue6.M0(2131746877, null));
                this.bc = yc2Var;
                this.cc = i3;
                this.C2.x(u7(yc2Var, i2), v7(yc2Var, i3), true);
            }
        }
    }

    public final void od() {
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
    public final void onActivityResultFragment(int r12, int r13, final android.content.Intent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.onActivityResultFragment(int, int, android.content.Intent):void");
    }

    @Override
    public final boolean onBackPressed(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.onBackPressed(boolean):boolean");
    }

    @Override
    public final void onBecomeFullyHidden() {
        ArrayList arrayList;
        I7();
        if (!getMessagesController().M3() && getMessagesController().H3 <= 0 && getMessagesController().b4 < 2 && !getUserConfig().p() && (arrayList = this.M6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                z77 z77Var = (z77) arrayList.get(i);
                if (z77Var != null && !z77Var.O3() && ((z77.Q4(z77Var.k) || z77Var.g4()) && !z77Var.E4() && (z77Var.k.media_unread || ae2.V(this.e)))) {
                    u7c.z(z77Var, false);
                }
            }
        }
        this.U3 = false;
        J7();
        ArrayList arrayList2 = u7c.R;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        x01 x01Var = this.tc;
        if (x01Var != null) {
            x01Var.a(false);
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
            as1 as1Var = this.a0;
            if (as1Var != null) {
                as1Var.p1();
                as1 as1Var2 = this.a0;
                as1Var2.U0 = false;
                bz1 bz1Var = as1Var2.V0;
                if (bz1Var != null) {
                    bz1Var.s(false);
                }
            }
            this.Tb = false;
        }
        if (this.K1 != null) {
            gl.e3(new un1(this, (byte) 29), 600L);
        }
        if (this.H4 && !this.I4) {
            this.I4 = true;
            h31 I = p31.b0(this).I(2131623993, ue6.M0(2131743244, null), ue6.M0(2131743246, null));
            I.j = 5000;
            I.w = new np1(this, (byte) 0);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        ze2 ze2Var = this.xa;
        if (ze2Var != null && ze2Var.d()) {
            this.xa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        z77 z77Var;
        long j;
        long j2;
        long j3;
        er1 er1Var = this.p1;
        if (er1Var != null) {
            ViewTreeObserver viewTreeObserver = er1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new up1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        L5(true);
        if (!gl.P1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.C0() || !PhotoViewer.r0().V0()) && (z77Var = MediaController.z().v0) != null && z77.K4(z77Var.k)) {
                    PhotoViewer.r0().T1(null, this, this.Da);
                    getFileLoader().e0(z77Var.F0(), false);
                    MediaController.z().m(true, true, false, true);
                    PhotoViewer r0 = PhotoViewer.r0();
                    if (z77Var.D != 0) {
                        j = this.l6;
                        j2 = this.d7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (r0.m1(z77Var, null, null, null, null, null, null, 0, this.fb, null, j, j2, j3, false, null, null)) {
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
                    lkc lkcVar = r02.G2;
                    z77 z77Var2 = r02.S4;
                    if (lkcVar != null && z77Var2 != null) {
                        int i = z77Var2.K1;
                        ud4.H(i).e0(z77Var2.F0(), true);
                        z.G0 = false;
                        z.n();
                        z.F0 = lkcVar;
                        z.v0 = z77Var2;
                        int i2 = z.n0 + 1;
                        z.n0 = i2;
                        lkcVar.K = new wq6(z, i2, z77Var2, (byte) 1);
                        z.Q0 = false;
                        TextureView textureView = z.H0;
                        if (textureView != null) {
                            lkcVar.z0(textureView);
                        }
                        z.e(z77Var2);
                        z.p0();
                        z.h0 = false;
                        z77 z77Var3 = z.v0;
                        z.v0 = z77Var2;
                        if (!sja.k(true)) {
                            z.A0(z.s);
                        }
                        z.z0(z.v0);
                        kr7.f(i).k(kr7.h2, z77Var2, z77Var3);
                    }
                    r02.G2 = null;
                }
                PhotoViewer.r0().A(false, true);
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
        is1 is1Var = this.va;
        float f = 0.0f;
        if (z && this.qa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof ov1) {
                this.R4 = true;
                ov1 ov1Var = (ov1) eVar;
                ov1Var.sa = this;
                this.fragmentView.setAlpha(0.0f);
                this.m1.setSkipBackgroundDrawing(true);
                this.p1.setTranslationY(gl.M(8.0f));
                this.p1.getAvatarImageView().setAlpha(0.0f);
                this.p1.getAvatarImageView().setTranslationY(-gl.M(8.0f));
                this.ra = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                as1 as1Var = this.a0;
                if (as1Var != null) {
                    as1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, 1073741824), -2146483649);
                }
                ds1 ds1Var = this.T;
                if (ds1Var != null) {
                    ds1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, 1073741824), -2146483649);
                }
                as1 as1Var2 = this.a0;
                if (as1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = as1Var2.getMeasuredHeight();
                }
                ds1 ds1Var2 = this.T;
                if (ds1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = ds1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                as1 as1Var3 = ov1Var.a0;
                if (as1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = as1Var3.getMeasuredHeight();
                }
                ds1 ds1Var3 = this.T;
                if (ds1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = ds1Var3.getMeasuredHeight();
                }
                this.na = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new kk(this, ov1Var, (byte) 6));
                Pc();
                AnimatorSet animatorSet = new AnimatorSet();
                this.ua = animatorSet;
                animatorSet.addListener(new sq1(this, ov1Var, runnable));
                this.ua.setDuration(300L);
                this.ua.setInterpolator(q53.f);
                this.ua.playTogether(ofFloat2);
                gl.e3(is1Var, 200L);
                return this.ua;
            }
        }
        if (this.Ia && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof t4c) {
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
                ofFloat.addUpdateListener(new me0(this, (byte) 2));
                this.Ja = true;
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                cu1 cu1Var = this.m1;
                if (cu1Var != null) {
                    cu1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.ua = animatorSet2;
                animatorSet2.addListener(new tq1(this, z, runnable));
                this.ua.setDuration(150L);
                this.ua.playTogether(ofFloat);
                if (z) {
                    gl.e3(is1Var, 200L);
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
        hd hdVar = this.P;
        if (hdVar != null && dialog == hdVar) {
            getMessagesController().V(0, this.l6, false);
            wn5 wn5Var = this.parentLayout;
            if (wn5Var != null && !wn5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
                removeSelfFromStack();
                ((e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1)).finishFragment();
                return;
            }
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        boolean z;
        una unaVar;
        g00 g00Var = this.rb;
        if (g00Var != null) {
            g00Var.w = null;
            qqa qqaVar = (qqa) g00Var.d;
            if (qqaVar.e(g00Var)) {
                qqaVar.a(false);
            }
        }
        long j = this.l6;
        int[] iArr = u7c.O;
        ArrayList arrayList = new ArrayList(u7c.T.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z77 z77Var = (z77) obj;
            if (z77.B0(z77Var.k) == j) {
                u7c.B(z77Var);
            }
        }
        getMessagesController().C4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        g02 g02Var = this.c4;
        if (g02Var != null) {
            gl.r(g02Var.f);
            g02Var.I = false;
            kc4 kc4Var = g02Var.h;
            kc4Var.e &= kc4Var.d;
            kc4Var.b();
            ac4 ac4Var = g02Var.G;
            if (ac4Var != null) {
                ac4Var.a.b(false);
                ac4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = (HashMap) bc4.a.b;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        as1 as1Var = this.a0;
        if (as1Var != null) {
            as1Var.g1();
        }
        er1 er1Var = this.p1;
        if (er1Var != null && (unaVar = er1Var.d0) != null) {
            unaVar.b(er1Var.H);
        }
        sr1 sr1Var = this.X1;
        if (sr1Var != null && sr1Var.getAdapter() != null) {
            this.X1.getAdapter().P();
        }
        r41 r41Var = this.Y1;
        if (r41Var != null) {
            r41Var.d();
        }
        r rVar = this.q3;
        if (rVar != null) {
            rVar.j();
        }
        vx2 e = vx2.e();
        if (e.l == this.J9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.ea);
        kr7.e().j(this.fa);
        getNotificationCenter().j(this.ga);
        getNotificationCenter().j(this.ha);
        J7();
        un1 un1Var = this.d6;
        if (un1Var != null) {
            gl.r(un1Var);
            this.d6 = null;
        }
        kr7 notificationCenter = getNotificationCenter();
        qs1 qs1Var = this.Ma;
        notificationCenter.getClass();
        boolean z2 = r11.a;
        if (Thread.currentThread() == org.telegram.messenger.a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(qs1Var)) {
                notificationCenter.o();
            }
            fg7 messagesController = getMessagesController();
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
            oda odaVar = this.Eb;
            if (odaVar != null) {
                odaVar.a();
                this.Eb = null;
            }
            getNotificationCenter().n(this, kr7.s);
            if (this.g4 == 0 && gl.P1()) {
                getNotificationCenter().k(kr7.h0, Long.valueOf(this.l6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController z3 = MediaController.z();
                if (z3.T1 == null) {
                    z3.T1 = new rv(z3, (byte) 9);
                }
                org.telegram.messenger.a.d.postDelayed(z3.T1, 5000L);
            }
            k44 k44Var = this.T3;
            if (k44Var != null) {
                k44Var.g();
            }
            if (this.f != null) {
                getMessagesController().h1.remove(Long.valueOf(this.f.id));
            }
            gl.z2(getParentActivity(), this.classGuid);
            r41 r41Var2 = this.Y1;
            if (r41Var2 != null) {
                r41Var2.C0();
                this.Y1 = null;
            }
            gl.L3(getParentActivity());
            if (ae2.T(this.e)) {
                getMessagesController().j5(this.e, this.classGuid, true, null);
                TLRPC.ChatFull chatFull = this.s8;
                if (chatFull != null && chatFull.linked_chat_id != 0) {
                    getMessagesController().j5(getMessagesController().M0(Long.valueOf(this.s8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            du1 du1Var = this.w9;
            if (du1Var != null) {
                du1Var.e(false);
            }
            lr1 lr1Var = this.B0;
            if (lr1Var != null) {
                lr1Var.N();
            }
            js1 js1Var = this.Va;
            if (js1Var != null) {
                js1Var.c();
            }
            this.Aa = null;
            wn5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!Ld ? 1 : 0);
                wn5 parentLayout2 = getParentLayout();
                if (parentLayout2 != null && parentLayout2.getPulledDialogs() != null) {
                    int i3 = 0;
                    while (i3 < parentLayout2.getPulledDialogs().size()) {
                        if (((od0) parentLayout2.getPulledDialogs().get(i3)).b > indexOf) {
                            parentLayout2.getPulledDialogs().remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                }
            }
            Ld = false;
            x01 x01Var = this.tc;
            if (x01Var != null) {
                x01Var.a(false);
                this.tc = null;
            }
            id2 id2Var = this.Fa;
            ov1 ov1Var = id2Var.a;
            ArrayList arrayList2 = id2Var.f;
            ArrayList arrayList3 = id2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                ov1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ov1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            zw8 zw8Var = this.v8;
            if (zw8Var != null) {
                zw8Var.b(true);
                this.v8 = null;
            }
            h0b h0bVar = this.pd;
            if (h0bVar != null) {
                h0bVar.setMessageCell(null);
                gl.C2(this.pd);
                this.pd = null;
                return;
            }
            return;
        }
        kk4.j("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.dc = true;
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null && z77.K4(z77Var.k)) {
            MediaController.z().m(true, true, false, false);
        } else {
            MediaController.z().s0(this.N8, null, null, false);
        }
        h0b h0bVar = this.pd;
        if (h0bVar != null) {
            h0bVar.setMessageCell(null);
            gl.C2(this.pd);
            this.pd = null;
        }
        super.onRemoveFromParent();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        r41 r41Var;
        r41 r41Var2;
        boolean z;
        boolean z2;
        boolean z3;
        j22 j22Var;
        as1 as1Var = this.a0;
        boolean z4 = false;
        if (as1Var != null && i == 2 && as1Var.Y3 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                kca.B(as1Var.R).n0(as1Var.X3, as1Var.Y3);
            }
            as1Var.Y3 = null;
            as1Var.X3 = null;
        }
        sr1 sr1Var = this.X1;
        if (sr1Var != null && sr1Var.getAdapter() != null) {
            v47 adapter = this.X1.getAdapter();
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
            r41 r41Var3 = this.Y1;
            if (r41Var3 != null) {
                r41Var3.p1.n0();
            }
            rf2 rf2Var = this.Aa;
            if (rf2Var != null && (j22Var = rf2Var.N1) != null) {
                j22Var.p1.n0();
            }
        } else if ((i == 5 || i == 30) && (r41Var = this.Y1) != null) {
            if (i == 5 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                r41Var.K0();
            }
        } else if ((i == 17 || i == 18) && (r41Var2 = this.Y1) != null) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = r41Var2.p1;
            if (iArr.length > 0 && iArr[0] == 0) {
                z4 = true;
            }
            chatAttachAlertPhotoLayout.j0(z4);
            this.Y1.p1.n0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Da, getParentActivity());
                String M0 = ue6.M0(2131689472, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131747031, null);
                alertDialog$Builder.g(ue6.M0(2131747019, null), new ip1(this, (byte) 2));
                alertDialog$Builder.j(ue6.M0(2131747550, null), null);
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
                    aqc.l(this.e, null, this.r8, null, getParentActivity(), this, getAccountInstance());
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
                aqc.m(user2, z2, z3, getParentActivity(), getMessagesController().Y1(this.f.id), getAccountInstance());
                return;
            }
            aqc.h(getParentActivity(), null, i);
        }
    }

    @Override
    public final void onResume() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.onResume():void");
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
            g25 g25Var = this.J;
            if (g25Var != null) {
                Iterator it = g25Var.w.iterator();
                while (it.hasNext()) {
                    sl0 sl0Var = ((ul0) it.next()).h0;
                    if (sl0Var != null) {
                        sl0Var.h = true;
                    }
                }
            }
            g25 g25Var2 = this.K;
            if (g25Var2 != null) {
                Iterator it2 = g25Var2.w.iterator();
                while (it2.hasNext()) {
                    sl0 sl0Var2 = ((ul0) it2.next()).h0;
                    if (sl0Var2 != null) {
                        sl0Var2.h = true;
                    }
                }
            }
            Paint paint = this.Y8;
            if (paint != null) {
                paint.setColor(getThemedColor(zsb.s8));
            }
            RadialProgressView radialProgressView = this.s0;
            if (radialProgressView != null) {
                if (S7()) {
                    i2 = zsb.Ka;
                } else {
                    i2 = zsb.Zc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            es1 es1Var = this.d1;
            if (es1Var != null) {
                es1Var.setAccentColor(getThemedColor(zsb.Fi));
            }
            qx0 qx0Var = this.I0;
            if (qx0Var != null && qx0Var.getBackground() != null && ((themedColor4 = getThemedColor(zsb.Fi)) != this.L0 || this.Sb != zsb.I.o())) {
                this.L0 = themedColor4;
                this.Sb = zsb.I.o();
                Drawable background = this.I0.getBackground();
                zsb.F1(background, themedColor4, false);
                zsb.F1(background, rsb.b(themedColor4), true);
            }
            wb();
        } catch (Exception e) {
            zd4.g(e, true);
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
                numberTextView.setTextColor(getThemedColor(zsb.We));
            }
            RadialProgressView radialProgressView3 = this.Z2;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(zsb.Ve));
            }
            t96 t96Var = this.i2;
            if (t96Var != null && this.S0) {
                t96Var.setEmojiColor(getThemedColor(zsb.Xe));
            }
            if (this.P0 != null && (themedColor3 = getThemedColor(zsb.y6)) != this.M0) {
                this.M0 = themedColor3;
                this.P0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.Q0 != null && (themedColor2 = getThemedColor(zsb.Fi)) != this.N0) {
                this.N0 = themedColor2;
                this.Q0.setTint(themedColor2);
            }
            if (this.R0 != null && (themedColor = getThemedColor(zsb.H6)) != this.O0) {
                this.O0 = themedColor;
                this.R0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            jl8 jl8Var = this.Cd;
            if (jl8Var != null && (i = this.T0) >= 0) {
                jl8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(zsb.p7);
                for (p7 p7Var : set2) {
                    if (p7Var != null) {
                        p7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int w0 = zsb.w0(null, zsb.p7, false);
                for (p7 p7Var2 : set) {
                    if (p7Var2 != null) {
                        p7Var2.a(w0, w0);
                    }
                }
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        bw1 bw1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = kr7.r;
        int i2 = kr7.J2;
        int i3 = kr7.G0;
        int i4 = kr7.s;
        if (z) {
            if (!this.g6) {
                this.g6 = true;
                ad();
            }
            iArr = this.ea == 0 ? new int[]{i, i4, i3, i2, kr7.C} : new int[]{i, i4, i3, i2};
            this.f6 = false;
            if (!z2) {
                this.h6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = lgc.D(this.f) ? new int[]{i, i4, i3, i2, kr7.V} : null;
            as1 as1Var = this.a0;
            if (as1Var != null && (bw1Var = as1Var.H2) != null) {
                gl.r(bw1Var);
                as1Var.H2 = null;
            }
        }
        o5();
        this.ea = getNotificationCenter().p(iArr, this.ea, true);
    }

    @Override
    public final g92 p() {
        return this.p1;
    }

    public final boolean p5(View view) {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer != null) {
            tc(view, slowModeTimer, true);
            return true;
        }
        return false;
    }

    public final void p6(int r29, java.lang.Object... r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.p6(int, java.lang.Object[]):void");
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

    public final void p8(nj njVar, Runnable runnable) {
        if (!this.isFinished) {
            if (nj.n(f2b.u(this.currentAccount, njVar.a).m()).b < njVar.b) {
                oj ojVar = njVar.a;
                if (ojVar == oj.a) {
                    new y3b(getParentActivity(), getResourceProvider(), njVar.a(), 13, qq4.i(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (ojVar == oj.b) {
                    new rmb(getParentActivity(), getResourceProvider(), njVar, null).show();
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
        u4d b = u4d.b(i, j, user.id, tL_inlineBotWebView.text, tL_inlineBotWebView.url, 1, 0, i7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
            return;
        }
        String E1 = fg7.s1(this.currentAccount).E1(user.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            fg7.s1(this.currentAccount);
            fg7.f5(E1, this);
            return;
        }
        ix0 ix0Var = new ix0(getParentActivity(), getResourceProvider());
        ix0Var.B(false);
        ix0Var.C0 = true;
        ix0Var.m0 = getParentActivity();
        ix0Var.x(this, b);
        ix0Var.show();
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
                    z77 z77Var = (z77) sparseArrayArr[i2].valueAt(i3);
                    if (z77Var.C4()) {
                        i = 3;
                    } else if (z77Var.S3()) {
                        if (z77Var.Y3()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (z77Var.z3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            ze2 ze2Var = this.xa;
            if (ze2Var != null && ze2Var.d()) {
                this.xa.setHiddenByScroll(true);
            }
            Bundle j = nf4.j(3, "onlySelect", "dialogsType", true);
            j.putInt("messagesCount", this.u6);
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            j.putBoolean("canSelectTopics", true);
            yk3 yk3Var = new yk3(j);
            yk3Var.E2 = this;
            presentFragment(yk3Var);
            return;
        }
        if (Y7()) {
            if (a() > 0) {
                M0 = ue6.M0(2131750486, null);
            } else if (ae2.T(this.e) && !this.e.megagroup) {
                M0 = ue6.M0(2131750488, null);
            } else {
                M0 = ue6.M0(2131750487, null);
            }
        } else {
            M0 = ue6.M0(2131750489, null);
        }
        if (z) {
            kj5 kj5Var = this.z2;
            if (kj5Var == null) {
                int indexOfChild = this.m1.indexOfChild(this.U);
                if (indexOfChild != -1) {
                    kj5Var = w4(310.0f, 1, indexOfChild + 1, false);
                    this.z2 = kj5Var;
                } else {
                    return;
                }
            }
            kj5Var.u(M0);
            this.z2.y(this.actionBar.getActionMode().j(11), true);
            return;
        }
        kj5 kj5Var2 = this.A2;
        if (kj5Var2 == null) {
            int indexOfChild2 = this.m1.indexOfChild(this.U);
            if (indexOfChild2 == -1) {
                return;
            }
            kj5Var2 = w4(310.0f, 3, indexOfChild2 + 1, false);
            this.A2 = kj5Var2;
        }
        kj5Var2.u(M0);
        this.A2.y(this.e1.getForwardButton(), true);
    }

    public final int pb(defpackage.z77 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.pb(z77):int");
    }

    public final void pc(boolean z) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= fg7.s1(this.currentAccount).l4.s2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!yfc.h(this.currentAccount).p() && !fg7.s1(this.currentAccount).M3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = fg7.s1(i3).l4.y3.i;
                } else {
                    d = fg7.s1(i3).l4.z3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new zcc(gl.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    p31 b0 = p31.b0(this);
                    if (z) {
                        i = 2131743449;
                    } else {
                        i = 2131751305;
                    }
                    String M0 = ue6.M0(i, null);
                    if (z) {
                        i2 = 2131743448;
                    } else {
                        i2 = 2131751304;
                    }
                    h31 I = b0.I(2131624207, M0, gl.H2(gl.O2(ue6.M0(i2, null), -1, 2, new wl1(this, z, (byte) 1), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void pd(String str) {
        if (this.g4 == 7 && !TextUtils.equals(this.J3, str)) {
            c6();
            lc(true);
            this.J3 = str;
            this.I3 = str;
            c5(false);
            I5(true);
            this.f7 = 0L;
            this.C7 = false;
            ci5.a(this.currentAccount).b(this.d4).a();
            this.b4.f();
            this.a4.requestLayout();
            if (this.a4.getLayoutManager() != null) {
                this.a4.getLayoutManager().m0(0);
            }
            nd();
            this.s2.e(true, true);
            M6();
        }
    }

    @Override
    public final boolean q(final yk3 yk3Var, final ArrayList arrayList, final CharSequence charSequence, boolean z, final boolean z2, final int i, final int i2, t4c t4cVar) {
        int i3;
        as1 as1Var;
        boolean z3;
        as1 as1Var2;
        z77 z77Var;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z4;
        d87 d87Var = this.x5;
        SparseArray[] sparseArrayArr = this.o6;
        int i8 = 0;
        int i9 = 1;
        if (((d87Var == null && (!yk3Var.P0 || this.F5 == null)) || (yk3Var.P0 && this.F5 == null)) && this.z5 == null && sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
            return false;
        }
        final ArrayList arrayList2 = new ArrayList();
        z77 z77Var2 = this.z5;
        if (z77Var2 != null) {
            u77 u77Var = this.A5;
            if (u77Var != null) {
                arrayList2.addAll(u77Var.d);
            } else {
                arrayList2.add(z77Var2);
            }
        } else {
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList3 = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr[i10].size(); i11++) {
                    arrayList3.add(Integer.valueOf(sparseArrayArr[i10].keyAt(i11)));
                }
                Collections.sort(arrayList3);
                for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                    z77 z77Var3 = (z77) sparseArrayArr[i10].get(((Integer) arrayList3.get(i12)).intValue());
                    if (z77Var3 != null) {
                        arrayList2.add(z77Var3);
                    }
                }
            }
        }
        int i13 = 0;
        while (true) {
            int i14 = 8;
            if (i13 < arrayList.size()) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((ti7) arrayList.get(i13)).a));
                if (M0 != null) {
                    int i15 = i8;
                    while (i15 < arrayList2.size()) {
                        z77 z77Var4 = (z77) arrayList2.get(i15);
                        zp3 zp3Var = kca.J;
                        boolean t = ae2.t(M0);
                        boolean p = ae2.p(M0);
                        boolean u = ae2.u(M0);
                        boolean l = ae2.l(M0);
                        ae2.m(M0);
                        boolean r = ae2.r(M0);
                        boolean s = ae2.s(M0);
                        boolean v = ae2.v(M0);
                        boolean o = ae2.o(M0);
                        if (!z77Var4.s4() && !z77Var4.J2() && !z77.t3(z77Var4.k) && !(z77.n1(z77Var4.k) instanceof TLRPC.TL_messageMediaGame)) {
                            i4 = i8;
                        } else {
                            i4 = i9;
                        }
                        if (!t && i4 != 0) {
                            if (ae2.P(i14, M0)) {
                                i6 = 4;
                                z4 = i8;
                            } else {
                                i7 = i8;
                                i6 = i9;
                                z4 = i7;
                            }
                        } else {
                            if (!p) {
                                TLRPC.Message message = z77Var4.k;
                                int i16 = i8;
                                i5 = i16;
                                if (message.media instanceof TLRPC.TL_messageMediaPhoto) {
                                    i5 = i16;
                                    i5 = i16;
                                    if (!z77.K4(message) && i4 == 0) {
                                        if (ae2.P(16, M0)) {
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
                            if (!o && z77Var4.I3()) {
                                if (ae2.P(18, M0)) {
                                    i6 = 19;
                                    z4 = i5;
                                } else {
                                    i6 = 20;
                                    z4 = i5;
                                }
                            } else if (!u && z77.K4(z77Var4.k) && i4 == 0) {
                                if (ae2.P(17, M0)) {
                                    i6 = 9;
                                    z4 = i5;
                                } else {
                                    i6 = 11;
                                    z4 = i5;
                                }
                            } else {
                                i9 = 21;
                                if (!r) {
                                    TLRPC.MessageMedia messageMedia = z77Var4.k.media;
                                    if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                        if (ae2.P(10, M0)) {
                                            i6 = 6;
                                            z4 = i5;
                                        } else {
                                            i6 = 3;
                                            z4 = i5;
                                        }
                                    } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                        i7 = i5;
                                        if (!ae2.P(10, M0)) {
                                            i6 = 22;
                                            z4 = i5;
                                        }
                                        i6 = i9;
                                        z4 = i7;
                                    }
                                }
                                if (!v && z77.Q4(z77Var4.k)) {
                                    if (ae2.P(20, M0)) {
                                        i6 = 13;
                                        z4 = i5;
                                    } else {
                                        i6 = 14;
                                        z4 = i5;
                                    }
                                } else if (!s && z77.i4(z77Var4.k)) {
                                    if (ae2.P(21, M0)) {
                                        i6 = 15;
                                        z4 = i5;
                                    } else {
                                        i6 = 16;
                                        z4 = i5;
                                    }
                                } else if (!l && (z77Var4.k.media instanceof TLRPC.TL_messageMediaDocument) && i4 == 0) {
                                    if (ae2.P(19, M0)) {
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
                            ij.q0(i6, null, yk3Var);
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
                if (!yk3Var.P0 && (arrayList.size() > 1 || ((ti7) arrayList.get(i17)).a == getUserConfig().e() || charSequence != null || i != 0 || !z2)) {
                    int i18 = this.currentAccount;
                    int size = arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0);
                    phc phcVar = new phc() {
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
                            yk3 yk3Var2 = yk3Var;
                            if (yk3Var2.k2) {
                                yk3Var2.E2 = null;
                            }
                            ov1 ov1Var = ov1.this;
                            if (ov1Var.z5 != null) {
                                ov1Var.z5 = null;
                                ov1Var.A5 = null;
                            } else {
                                for (int i21 = 1; i21 >= 0; i21--) {
                                    ov1Var.p6[i21].clear();
                                    ov1Var.q6[i21].clear();
                                    ov1Var.o6[i21].clear();
                                }
                                ov1Var.A7();
                                ov1Var.ed(0, true);
                                ov1Var.Ed(false);
                            }
                            ov1Var.x5 = null;
                            ov1Var.C7(false);
                            int i22 = 0;
                            while (true) {
                                arrayList4 = arrayList;
                                int size2 = arrayList4.size();
                                arrayList5 = arrayList2;
                                if (i22 >= size2) {
                                    break;
                                }
                                long j = ((ti7) arrayList4.get(i22)).a;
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
                                    ica b = ica.b(charSequence2.toString(), j, null, null, null, true, null, null, null, z5, i23, i24, null, false);
                                    j = j;
                                    i20 = i23;
                                    i19 = i24;
                                    b.K = ov1Var.W6();
                                    if (l2 == null) {
                                        longValue2 = 0;
                                    } else {
                                        longValue2 = l2.longValue();
                                    }
                                    b.Q = longValue2;
                                    b.R = ov1Var.i7();
                                    b.T = ov1Var.y5;
                                    ov1Var.getSendMessagesHelper().q0(b);
                                } else {
                                    i19 = i24;
                                    i20 = i23;
                                    z5 = z6;
                                }
                                kca sendMessagesHelper = ov1Var.getSendMessagesHelper();
                                if (l2 == null) {
                                    longValue = 0;
                                } else {
                                    longValue = l2.longValue();
                                }
                                sendMessagesHelper.p0(arrayList5, j, false, false, z5, i20, i19, null, -1, longValue, ov1Var.i7(), ov1Var.y5);
                                i22++;
                            }
                            yk3Var2.finishFragment();
                            ov1Var.h6();
                            if (ov1Var.N3 != null) {
                                if (arrayList4.size() == 1) {
                                    if (!p31.b0(ov1Var).h0(arrayList5.size(), ((ti7) arrayList4.get(0)).a)) {
                                        ov1Var.N3.m(((ti7) arrayList4.get(0)).a, Integer.valueOf(arrayList5.size()), 53);
                                        return;
                                    }
                                    return;
                                }
                                ov1Var.N3.k(0L, 53, Integer.valueOf(arrayList5.size()), Integer.valueOf(arrayList4.size()), null, null);
                            }
                        }
                    };
                    Pattern pattern = ij.a;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList.size();
                    int i19 = 0;
                    while (i19 < size2) {
                        Object obj = arrayList.get(i19);
                        i19++;
                        hashSet.add(Long.valueOf(((ti7) obj).a));
                    }
                    return !ij.Z(i18, new ArrayList(hashSet), size, phcVar);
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
                    ed(0, true);
                    Ed(false);
                }
                ti7 ti7Var = (ti7) arrayList.get(i3);
                long j = ti7Var.a;
                if (j == this.l6 && c() == ti7Var.b && this.g4 != 2) {
                    ArrayList arrayList4 = new ArrayList(getParentLayout().getFragmentStack());
                    if (!arrayList4.isEmpty() && m00.g(1, arrayList4) == yk3Var) {
                        yk3Var.finishFragment();
                    } else {
                        int indexOf = arrayList4.indexOf(yk3Var);
                        if (indexOf > 0) {
                            while (indexOf < arrayList4.size()) {
                                if (indexOf == arrayList4.size() - 1) {
                                    ((e) arrayList4.get(indexOf)).finishFragment();
                                } else {
                                    yk3Var.removeSelfFromStack();
                                }
                                indexOf++;
                            }
                        }
                    }
                    ca(false);
                    if (yk3Var.P0 && (z77Var = this.F5) != null) {
                        cc(z77Var, this.D5);
                    } else {
                        ac(arrayList2);
                    }
                    if (gl.P1()) {
                        A7();
                        z3 = false;
                        ed(0, true);
                    } else {
                        z3 = false;
                    }
                    Ed(z3);
                    if (this.Tb && (as1Var2 = this.a0) != null) {
                        as1Var2.p1();
                        as1 as1Var3 = this.a0;
                        as1Var3.U0 = z3;
                        bz1 bz1Var = as1Var3.V0;
                        if (bz1Var != null) {
                            bz1Var.s(z3);
                        }
                        this.Tb = z3;
                        return true;
                    }
                    return true;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", this.i6);
                if (bh3.B(j)) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    if (bh3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    if (!getMessagesController().C(bundle, yk3Var, null, null)) {
                        return true;
                    }
                }
                if (getMessagesController().B2(ti7Var.a)) {
                    bundle.putInt("chatMode", 8);
                    if (!getMessagesController().C2(ti7Var.a)) {
                        bundle.putBoolean("isSubscriberSuggestions", true);
                    }
                }
                bundle.putBoolean("historyPreloaded", false);
                A4();
                ov1 ov1Var = new ov1(bundle);
                if (ti7Var.b != 0 || t4cVar != null) {
                    qq4.a(ov1Var, ti7Var);
                    yk3Var.removeSelfFromStack();
                }
                if (presentFragment(ov1Var, true)) {
                    if (yk3Var.P0 && this.F5 != null) {
                        as1 as1Var4 = this.a0;
                        if (as1Var4 != null && (as1Var = ov1Var.a0) != null) {
                            as1Var.setFieldText(as1Var4.getFieldText());
                        }
                        u77 u77Var2 = this.B5;
                        if (u77Var2 != null) {
                            ov1Var.B5 = u77Var2;
                        } else {
                            z77 z77Var5 = this.F5;
                            if (z77Var5 != null) {
                                ov1Var.B5 = S6(z77Var5.c1());
                            }
                        }
                        z77 z77Var6 = this.C5;
                        if (z77Var6 != null) {
                            ov1Var.C5 = z77Var6;
                        } else {
                            z77 z77Var7 = this.m4;
                            if (z77Var7 != null) {
                                ov1Var.C5 = z77Var7;
                            }
                        }
                        ov1Var.gc = new vm1(this, (byte) 22);
                        ov1Var.cc(this.F5, this.D5);
                    } else {
                        ov1Var.ac(arrayList2);
                    }
                    if (ov1Var.l6 == a() && !gl.P1()) {
                        removeSelfFromStack();
                        return true;
                    }
                    return true;
                }
                yk3Var.finishFragment();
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
        String M0 = ue6.M0(2131745030, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(ue6.a0("SlowModeHint", null, 2131745031, slowModeTimer));
        m00.u(null, 2131747550, alertDialog$Builder, null);
        return false;
    }

    public final void q6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.q6(int, java.lang.Object[]):void");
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
        kca.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, W6(), 0L, i7(), this.y5);
    }

    public final void q9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, final int i, z77 z77Var, int i2, int i3, z77 z77Var2) {
        boolean z;
        int i4;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.MessageReplies messageReplies;
        TLRPC.MessageReplies messageReplies2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && tL_messages_discussionMessage != null) {
            this.id = true;
            this.A0.l1();
            Bundle bundle = new Bundle();
            final long B0 = z77.B0(((z77) arrayList.get(0)).k);
            bundle.putLong("chat_id", -B0);
            bundle.putInt("message_id", Math.max(1, tL_messages_discussionMessage.read_inbox_max_id));
            bundle.putInt("unread_count", tL_messages_discussionMessage.unread_count);
            if (messages_messages != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            ov1 ov1Var = new ov1(bundle);
            ov1Var.Nb(arrayList, chat, tL_messages_getDiscussionMessage.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
            if (i != 0) {
                ov1Var.e8 = i;
            }
            if (z77Var != null && (messageReplies = z77Var.k.replies) != null && (messageReplies2 = ov1Var.m4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (z77Var != null && (tL_messageReactions = z77Var.k.reactions) != null) {
                ov1Var.m4.k.reactions = tL_messageReactions;
            }
            ks6 ks6Var = new ks6(this, new boolean[]{false}, i2, ov1Var, (byte) 12);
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
                final int classGuid = ov1Var.getClassGuid();
                kr7.f(this.currentAccount).a(new pq1(this, classGuid, ks6Var, ov1Var), kr7.C);
                final int i7 = i4;
                Utilities.d.c(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        ov1 ov1Var2 = ov1.this;
                        fg7 messagesController = ov1Var2.getMessagesController();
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
                        messagesController.U3(messages_messages2, size2, B0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((z77) m00.g(1, arrayList)).e1(), 1, false, 0, true, ov1Var2.x4, null);
                    }
                });
                return;
            }
            ks6Var.run();
            return;
        }
        this.hd = 0;
        this.id = false;
        this.A0.l1();
        if (z77Var2 != null) {
            ua(z77Var2);
        } else if (getParentActivity() != null) {
            p31.b0(this).t(ue6.M0(2131752292, null), this.Da).j();
        }
    }

    public final void qa(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        z77 z77Var;
        d87 d87Var = this.x5;
        if (d87Var != null && this.eb == null) {
            TLRPC.Peer peer = null;
            if (d87Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.Y5;
                CharSequence fieldText = this.a0.getFieldText();
                z77 z77Var2 = this.F5;
                if (z77Var2 == this.m4) {
                    z77Var = null;
                } else {
                    z77Var = z77Var2;
                }
                d87Var.e(i2, webPage, fieldText, z77Var, this.D5, this.H5);
            }
            if (!this.x5.c()) {
                this.Tb = this.a0.o3;
                Context context = this.m1.getContext();
                wl0 wl0Var = this.S8;
                d87 d87Var2 = this.x5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                mv1 mv1Var = this.Da;
                dv1 dv1Var = this.D5;
                if (dv1Var != null && dv1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                ys1 ys1Var = new ys1(this, context, this, wl0Var, d87Var2, user, chat, i3, mv1Var, i, z);
                this.eb = ys1Var;
                this.x5.x = ys1Var;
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
                    as1 as1Var = this.a0;
                    as1Var.U0 = true;
                    bz1 bz1Var = as1Var.V0;
                    if (bz1Var != null) {
                        bz1Var.s(true);
                    }
                    this.a0.h2();
                    this.S3 = true;
                }
                gl.h3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void qb() {
        rb(false, null);
    }

    public final void qc(boolean z) {
        if (this.R != null) {
            if (!gl.P1() && !this.v4 && this.f == null) {
                Boolean bool = this.Xb;
                if (bool == null) {
                    bool = Boolean.valueOf(mb6.e(360928));
                    this.Xb = bool;
                }
                if (bool.booleanValue()) {
                    this.Wb = z;
                    return;
                }
            }
            int i = 0;
            if (this.g6 && sja.c()) {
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
                this.R.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new nq1(this, (byte) 3)).start();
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

    public final void qd() {
        as1 as1Var;
        if (this.T != null) {
            this.H0.setBackground(null);
            this.H0.setOnClickListener(null);
            boolean z = true;
            if (this.g4 == 3 && d7() == 2666000) {
                this.H0.setText(ue6.M0(2131753867, null));
                this.T.setVisibility(0);
                this.X1.setVisibility(8);
                this.X1.setTag(null);
                Yc();
                zjb zjbVar = this.s1;
                if (zjbVar != null) {
                    zjbVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !ae2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!ae2.p(chat2) && !ae2.u(chat2) && !ae2.s(chat2) && !ae2.v(chat2) && !ae2.l(chat2) && !ae2.o(chat2) && !ae2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!ae2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (ae2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231132).mutate();
                                    int i = zsb.Fi;
                                    mutate.setTint(getThemedColor(i));
                                    this.Q0 = mutate;
                                    this.N0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, gl.M(14.0f), gl.M(14.0f));
                                    co2 co2Var = new co2(null, mutate, gl.M(-6.0f), gl.M(-6.0f));
                                    int M = gl.M(14.0f);
                                    int M2 = gl.M(14.0f);
                                    co2Var.e = M;
                                    co2Var.f = M2;
                                    int M3 = gl.M(14.0f);
                                    int M4 = gl.M(14.0f);
                                    co2Var.h = M3;
                                    co2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(ue6.M0(2131753566, null)));
                                    spannableStringBuilder.setSpan(new gq4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new zcc(gl.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(co2Var, 1), 0, 1, 33);
                                    TextView textView = this.H0;
                                    int i2 = zsb.i6;
                                    xtb.R(textView, zsb.g0(0, zsb.w0(null, i2, false)), null, xtb.M(i2), null);
                                    this.H0.setText(spannableStringBuilder);
                                    this.H0.setOnClickListener(new zl1(this, (byte) 1));
                                } else {
                                    this.H0.setText(ue6.M0(2131749297, null));
                                }
                            } else {
                                boolean C1 = gl.C1(chat4.banned_rights);
                                TextView textView2 = this.H0;
                                if (C1) {
                                    textView2.setText(ue6.M0(2131745317, null));
                                } else {
                                    textView2.setText(ue6.a0("SendMessageRestricted", null, 2131745318, ue6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.T.setVisibility(0);
                            this.X1.setVisibility(8);
                            this.X1.setTag(null);
                            Yc();
                            zjb zjbVar2 = this.s1;
                            if (zjbVar2 != null) {
                                zjbVar2.f();
                            }
                        }
                    }
                }
                T5(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.n1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.H0.setText(ue6.M0(2131751086, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        jm9.q("AwaitingEncryption", null, 2131753742, new Object[]{m00.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.H0);
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.H0.setText(ue6.M0(2131751085, null));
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
                    if (this.s1 != null && (as1Var = this.a0) != null && as1Var.L0()) {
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
                    gl.u1(getParentActivity().getCurrentFocus());
                }
            }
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
            er1 er1Var = this.p1;
            if (er1Var != null) {
                er1Var.b();
            }
        }
    }

    public final void r5(Runnable runnable, nj njVar, boolean z) {
        if (njVar != null && z) {
            fv0 fv0Var = new fv0(this, njVar, runnable, (byte) 29);
            f2b u = f2b.u(this.currentAccount, njVar.a);
            if (!u.e) {
                u.n(fv0Var, true, true);
                return;
            } else {
                fv0Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void r6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.r6(int, java.lang.Object[]):void");
    }

    public final float r7(float f) {
        ov1 ov1Var = this.Ca;
        if (ov1Var != null) {
            this = ov1Var;
        }
        k02 k02Var = this.b1;
        if (k02Var == null) {
            return 0.0f;
        }
        return k02Var.c(f);
    }

    public final void r8(TLRPC.Document document) {
        this.L4.put(document, 0);
        kca.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, W6(), 0L, i7(), this.y5);
    }

    public final void r9(long j, long j2) {
        hq0.b(this.currentAccount).h(j, j2, false);
        this.Gc = null;
    }

    public final void ra(String str, boolean z) {
        boolean z2;
        xr1 xr1Var;
        r7 r7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                c6();
                kj5 kj5Var = this.K1;
                if (kj5Var != null && kj5Var.W) {
                    kj5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                kj5 kj5Var2 = this.L1;
                if (kj5Var2 != null && kj5Var2.W) {
                    kj5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    gl.e3(new vl1(this, str, (byte) 3), 200L);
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
                    bs2 bs2Var = this.f0;
                    if (bs2Var != null) {
                        bs2Var.b(false);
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
                    ld(0, 0, -1);
                    Nc(false);
                }
                ms1 ms1Var = this.D1;
                if (ms1Var != null && ms1Var.F > 0.5f) {
                    ms1Var.g(false);
                }
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!ae2.V(this.e) || !ae2.t0(this.e) || this.J3 == null)) {
                    this.G1 = (byte) 0;
                } else {
                    this.G1 = (byte) 2;
                }
                this.k5 = false;
                int i2 = this.d4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    ci5.a(i3).b(3).a();
                } else {
                    ci5 a = ci5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                vr1 vr1Var = this.F1;
                if (vr1Var != null) {
                    vr1Var.h.clear();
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
                    this.k0.setSearchFieldHint(ue6.M0(2131745483, null));
                }
                getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, false, this.F3);
                ed(0, true);
                this.s2.e(true, true);
                lc(true);
                xr1 xr1Var2 = this.E1;
                if (xr1Var2 != null) {
                    xr1Var2.b(!contains);
                    nd();
                }
                if ((contains || z) && this.J3 != null && (xr1Var = this.E1) != null) {
                    int currentPosition = xr1Var.a.getCurrentPosition();
                    byte b = this.G1;
                    if (currentPosition != b) {
                        this.E1.a.e(b, b);
                    }
                }
                ci5.a(this.currentAccount).c(this.J3);
                this.I1.f.O(true);
                View currentView = this.F1.getCurrentView();
                if (currentView instanceof wv1) {
                    ((wv1) currentView).a.pd(this.J3);
                }
            }
        }
    }

    public final void rb(boolean z, vm1 vm1Var) {
        ArrayList arrayList;
        int i;
        if (this.A0.W1) {
            return;
        }
        Xa();
        this.b5 = 0;
        this.jc = 0;
        this.c5 = false;
        this.q9.o(0);
        if (this.W6[0] && this.a8 == 0 && this.M7 == 0) {
            this.y1.d(false);
            if (this.C0.H0() == 0) {
                this.F9 = false;
                bd();
                cb();
                Ed(false);
                return;
            }
            this.D0.O();
            zu1 zu1Var = this.lb;
            zu1Var.a = null;
            int i2 = 0;
            while (true) {
                arrayList = this.M6;
                if (i2 >= arrayList.size() || !((z77) arrayList.get(i2)).q4()) {
                    break;
                }
                i2++;
                z = false;
            }
            if (z && arrayList != null && !arrayList.isEmpty() && arrayList.get(i2) != null) {
                long c1 = ((z77) arrayList.get(i2)).c1();
                while (c1 != 0 && (i = i2 + 1) < arrayList.size() && c1 == ((z77) arrayList.get(i)).c1()) {
                    i2 = i;
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                i2 = Math.min(i2, arrayList.size() - 1);
            }
            gs1 gs1Var = this.q9;
            zu1Var.b = i2;
            zu1Var.d = 0;
            boolean z2 = !z;
            zu1Var.c = z2;
            gs1Var.n(i2, 0, z2, true);
            this.F9 = false;
            bd();
            return;
        }
        hd hdVar = this.ic;
        if (hdVar != null) {
            hdVar.dismiss();
        }
        dd(false);
        if (vm1Var != null) {
            vm1Var.run();
        } else {
            gb();
            hd hdVar2 = new hd(3, this.Da, getParentActivity());
            this.ic = hdVar2;
            hdVar2.setOnCancelListener(this.La);
            this.ic.q(1000L);
        }
        this.s9 = this.n6;
        this.u9 = false;
        this.t9 = 0;
        this.v9 = false;
        ArrayList arrayList2 = this.z6;
        arrayList2.clear();
        arrayList2.add(Integer.valueOf(this.n6));
        gl.e3(new vm1(this, (byte) 28), 0L);
    }

    public final void rc() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = ue6.M0(2131752630, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131752631, null);
        alertDialog$Builder.j(ue6.M0(2131746040, null), new sl1(this, (byte) 6));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        showDialog(hdVar);
    }

    public final void rd() {
        boolean z;
        int i;
        int i2;
        r77 r77Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.o6;
        if (i3 == 0) {
            ArrayList<z77> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    z77 z77Var = (z77) sparseArrayArr[i4].valueAt(i5);
                    if (z77Var.z2()) {
                        u77 t7 = t7(z77Var);
                        if (t7 != null) {
                            r77Var = t7.d(z77Var);
                        } else {
                            r77Var = null;
                        }
                        if (r77Var != null) {
                            if (!r77Var.h) {
                            }
                        }
                    }
                    arrayList.add(z77Var);
                }
            }
            us1 us1Var = this.Qb;
            if (us1Var != null) {
                us1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.Qb.getSelectedReactions().isEmpty();
                z = !isEmpty;
                us1 us1Var2 = this.Qb;
                if (isEmpty) {
                    i2 = 2131745592;
                } else {
                    i2 = 2131745591;
                }
                us1Var2.setHint(ue6.M0(i2, null));
                gl.e3(new yy(this, (byte) 3), 120L);
            } else {
                z = !w89.f(arrayList).isEmpty();
            }
            r7 j = this.actionBar.t(null).j(28);
            if (j != null) {
                if (z) {
                    i = 2131231905;
                } else {
                    i = 2131231907;
                }
                r69 r69Var = j.y;
                if (r69Var != null && j.E != i) {
                    j.E = i;
                    gl.M3(r69Var, i);
                }
            }
        }
        if (this.xa != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                arrayList2.add((z77) sparseArray.valueAt(i6));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i7 = 0; i7 < sparseArray2.size(); i7++) {
                arrayList2.add((z77) sparseArray2.valueAt(i7));
            }
            this.xa.setSelectedMessages(arrayList2);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.o8 = bundle.getString("path");
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        return false;
    }

    public final void s5() {
        if (this.O3 != null) {
            return;
        }
        zs1 zs1Var = new zs1(this, getParentActivity(), this, this.Da);
        this.O3 = zs1Var;
        this.m1.addView(zs1Var, 17, rxe.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void s6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.s6(int, java.lang.Object[]):void");
    }

    public final float s7(h6c h6cVar) {
        float f;
        l6c l6cVar = this.g2;
        if (l6cVar != null) {
            float M = gl.M(7.0f);
            float h = l6cVar.h(h6cVar);
            if (h6cVar == h6c.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (gl.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void s8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            i4b.m1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.resourceProvider);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
        }
    }

    public final void s9(z77 z77Var, Long l, Runnable runnable) {
        f2b.v(this.currentAccount, false).k0(z77Var, l.longValue(), runnable, false);
    }

    public final boolean sa(String str, yc2 yc2Var, CharacterStyle characterStyle, int i, int i2) {
        ov1 ov1Var;
        fn1 fn1Var;
        boolean z;
        ov1 ov1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        TLRPC.TL_forumTopic f;
        if (this.e == null || str == null || this.g4 != 0) {
            return false;
        }
        if (yc2Var != null && (characterStyle != null || i2 != 1)) {
            ov1Var = this;
            fn1Var = new fn1(ov1Var, i, i2, characterStyle, yc2Var);
        } else {
            ov1Var = this;
            fn1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (ae2.K(ov1Var.e, false) != null) {
                try {
                    if (Hd == null) {
                        Hd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        Id = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = Hd.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (ae2.O(matcher.group(2), ov1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g = ul8.g(parse);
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
                                if (ae2.c0(ov1Var.e) && i3 != ov1Var.c()) {
                                    return false;
                                }
                                ov1Var.L7 = true;
                                if (ov1Var.g4 == 2) {
                                    ov1Var.p9.m(parseInt);
                                    ov1Var.finishFragment();
                                    return true;
                                }
                                int U = LaunchActivity.U(parse);
                                ov1Var.R7 = U;
                                if (U >= 0) {
                                    ov1Var.S7 = parseInt;
                                }
                                ov1Var.sb(parseInt, i, true, 0, false, 0, num, g, fn1Var);
                                return true;
                            }
                            ov1Var2 = ov1Var;
                        } catch (Exception e) {
                            e = e;
                            zd4.g(e, true);
                            return z;
                        }
                    } else {
                        ov1Var2 = ov1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = Id.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (ae2.O(matcher2.group(2), ov1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        ov1Var2.z8 = queryParameter2;
                                        ov1Var2.Z4(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            zd4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (ae2.O(lowerCase, ov1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (ov1Var2.g4 == 2) {
                            ov1Var2.p9.m(intValue3);
                            ov1Var2.finishFragment();
                            return true;
                        }
                        ov1Var2.sb(intValue3, i, true, 0, false, 0, null, null, fn1Var);
                        return true;
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
            } else {
                ov1 ov1Var3 = ov1Var;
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
                    if (parseLong != ov1Var3.e.id || parseInt2 == 0) {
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
                    byte[] g2 = ul8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (ae2.c0(ov1Var3.e) && (f = ov1Var3.getMessagesController().h4.f(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = ov1Var3.r4;
                        if (tL_forumTopic == null || tL_forumTopic.id != f.id) {
                            return false;
                        }
                        return true;
                    }
                    ov1Var3.L7 = true;
                    if (ov1Var3.g4 == 2) {
                        ov1Var3.p9.m(parseInt2);
                        ov1Var3.finishFragment();
                        return true;
                    }
                    ov1Var3.sb(parseInt2, i, true, 0, false, 0, num2, g2, fn1Var);
                    return true;
                } catch (Exception e4) {
                    zd4.g(e4, true);
                    return false;
                }
            }
        } else {
            Uri parse4 = Uri.parse(str.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org"));
            int intValue9 = Utilities.z(parse4.getQueryParameter("post")).intValue();
            long longValue = Utilities.A(parse4.getQueryParameter("channel")).longValue();
            int intValue10 = Utilities.z(parse4.getQueryParameter("thread")).intValue();
            long j = ov1Var.e.id;
            if (longValue != j || intValue9 == 0) {
                return false;
            }
            if (intValue10 != 0) {
                oa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            ov1 ov1Var4 = ov1Var;
            ov1Var4.L7 = true;
            if (ov1Var4.g4 == 2) {
                ov1Var4.p9.m(intValue9);
                ov1Var4.finishFragment();
                return true;
            }
            ov1Var4.sb(intValue9, i, true, 0, false, 0, null, null, fn1Var);
            return true;
        }
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        vm1 vm1Var = this.Pa;
        if (vm1Var != null) {
            gl.r(vm1Var);
        }
        as1 as1Var = this.a0;
        if (as1Var != null && this.m1 != null && as1Var.getAdjustPanLayoutHelper() != null && !this.a0.getAdjustPanLayoutHelper().f) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.sb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void sc() {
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
        String M0 = ue6.M0(2131743458, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(ue6.a0(null, null, 2131743459, str));
        alertDialog$Builder.j(ue6.M0(2131751292, null), new sl1(this, (byte) 15));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new sl1(this, (byte) 16));
        hdVar.setOnDismissListener(new yl1(this, (byte) 7));
        this.zc = alertDialog$Builder.o();
    }

    public final void sd() {
        j02 j02Var;
        q6 q6Var;
        as1 as1Var = this.a0;
        if (as1Var != null) {
            if (this.g4 != 1 && !this.v4 && !e8()) {
                j02Var = null;
            } else {
                j02Var = this.y1;
            }
            as1Var.setSideButtonsForAttach(j02Var);
            boolean e8 = e8();
            if (this.Nb != e8) {
                this.Nb = e8;
                r7 r7Var = this.j0;
                if ((r7Var != null && r7Var.getVisibility() == 0) || ((q6Var = this.g0) != null && q6Var.l == 0)) {
                    a aVar = this.actionBar;
                    if (!aVar.o0 && !aVar.C()) {
                        if (this.a0.L0() && TextUtils.isEmpty(this.a0.getSlowModeTimer()) && !e8()) {
                            q6 q6Var2 = this.g0;
                            if (q6Var2 != null) {
                                q6Var2.e(0);
                            }
                            r7 r7Var2 = this.j0;
                            if (r7Var2 != null) {
                                r7Var2.setVisibility(8);
                            }
                            bs2 bs2Var = this.f0;
                            if (bs2Var != null) {
                                bs2Var.b(true);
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
                            bs2 bs2Var2 = this.f0;
                            if (bs2Var2 != null) {
                                bs2Var2.b(false);
                            }
                        }
                        er1 er1Var = this.p1;
                        if (er1Var != null) {
                            er1Var.l0 = false;
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void setInMenuMode(boolean z) {
        int i;
        super.setInMenuMode(z);
        a aVar = this.actionBar;
        if (aVar != null) {
            r6 x = aVar.x();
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
        jr1 jr1Var;
        z77 z77Var;
        TLRPC.Message message;
        long j;
        qd0 qd0Var;
        float f;
        float f2;
        as1 as1Var;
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
        er1 er1Var = this.p1;
        float f4 = 0.0f;
        if (er1Var != null) {
            er1Var.setOccupyStatusBar(!z);
            er1 er1Var2 = this.p1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            er1Var2.setLayoutParams(rxe.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        as1 as1Var2 = this.a0;
        if (as1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            as1Var2.setVisibility(i);
        }
        zjb zjbVar = this.s1;
        if (zjbVar != null) {
            if (this.r5 && !z && ((as1Var = this.a0) == null || !as1Var.o4)) {
                i2 = 0;
            }
            zjbVar.setVisibility(i2);
        }
        sr1 sr1Var = this.X1;
        if (sr1Var != null) {
            ViewPropertyAnimator animate = sr1Var.animate();
            if (!this.a0.o4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(q53.f).start();
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                qd0Var = new qd0(false);
            } else {
                qd0Var = null;
            }
            aVar.setBackButtonDrawable(qd0Var);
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
        jr1 jr1Var2 = this.A0;
        if (jr1Var2 != null) {
            int childCount = jr1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                jr1Var = this.A0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = jr1Var.getChildAt(i3);
                boolean z5 = childAt instanceof yc2;
                if (z5) {
                    z77Var = ((yc2) childAt).getMessageObject();
                } else if (childAt instanceof rl1) {
                    z77Var = ((rl1) childAt).getMessageObject();
                } else {
                    z77Var = null;
                }
                if (z77Var != null && (message = z77Var.k) != null && message.media_unread && message.mentioned) {
                    if (!z77.Q4(message) && !z77Var.g4()) {
                        int i4 = this.D6 - 1;
                        this.D6 = i4;
                        if (i4 <= 0) {
                            this.D6 = 0;
                            this.E6 = true;
                            kc(false);
                        } else {
                            this.y1.c(2, i4, true);
                        }
                        fg7 messagesController = getMessagesController();
                        int e1 = z77Var.e1();
                        if (ae2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.v3(j, e1, this.l6);
                        z77Var.k.media_unread = false;
                    }
                    if (z5) {
                        yc2 yc2Var = (yc2) childAt;
                        yc2Var.setHighlighted(false);
                        yc2Var.r3();
                    }
                }
                i3++;
            }
            jr1Var.setItemAnimator(null);
        }
        Nc(false);
        qd();
        ur1 ur1Var = this.m2;
        if (ur1Var != null) {
            if (!z && !this.ob) {
                z3 = true;
            } else {
                z3 = false;
            }
            ur1Var.setEnabled(z3);
        }
        ur1 ur1Var2 = this.o2;
        if (ur1Var2 != null) {
            if (!z && !this.ob) {
                z2 = true;
            } else {
                z2 = false;
            }
            ur1Var2.setEnabled(z2);
        }
        at1 at1Var = this.M2;
        if (at1Var != null) {
            at1Var.setEnabled(!isInPreviewMode());
        }
        cu1 cu1Var = this.m1;
        if (cu1Var != null) {
            if (this.inBubbleMode || this.ob || this.inPreviewMode) {
                z4 = false;
            }
            cu1Var.setOccupyStatusBar(z4);
        }
    }

    public final void t5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Ac > 1000) {
            z = true;
        }
        vm1 vm1Var = this.Bc;
        gl.r(vm1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        gl.e3(vm1Var, j);
    }

    public final void t6(java.lang.Object... r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.t6(java.lang.Object[]):void");
    }

    public final u77 t7(z77 z77Var) {
        if (z77Var.c1() != 0) {
            u77 u77Var = (u77) this.P6.f(z77Var.c1());
            if (u77Var == null || (u77Var.d.size() > 1 && u77Var.d(z77Var) != null)) {
                return u77Var;
            }
            return null;
        }
        return null;
    }

    public final void t8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, TL_iv.RichMessage richMessage, boolean z, so1 so1Var) {
        String str4;
        i8c i8cVar;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            un1 un1Var = new un1(this, (byte) 19);
            String[] strArr = r8c.N1;
            if (parentActivity == null) {
                i8cVar = null;
            } else {
                i8c i8cVar2 = new i8c(parentActivity, str, str4, inputPeer, i2, richMessage, un1Var);
                i8cVar2.I0(z);
                i8cVar2.I1 = this;
                i8cVar2.J1 = so1Var;
                if (getParentActivity() != null) {
                    showDialog(i8cVar2);
                }
                i8cVar = i8cVar2;
            }
            i8cVar.n0 = false;
            L5(false);
            SharedPreferences sharedPreferences = fg7.s1(this.currentAccount).X3;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                xd(true);
            }
        }
    }

    public final void t9(TLRPC.TL_error tL_error, TLRPC.TL_messages_editMessage tL_messages_editMessage) {
        ij.c0(this.currentAccount, tL_error, this, tL_messages_editMessage, new Object[0]);
    }

    public final void ta(z77 z77Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = z77Var.k.peer_id;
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
        bundle.putInt("message_id", z77Var.L1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new ov1(bundle));
        }
    }

    public final void tb(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.tb(java.lang.CharSequence, boolean):void");
    }

    public final void tc(View view, CharSequence charSequence, boolean z) {
        kj5 kj5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((kj5Var = this.B2) != null && kj5Var.W)) {
                this.B2.u(gl.T2(ue6.a0("SlowModeHint", null, 2131745031, charSequence)));
                if (z) {
                    this.B2.y(view, true);
                }
            }
        }
    }

    public final void td(boolean z, boolean z2) {
        boolean z3;
        z77 z77Var;
        buc bucVar;
        if (this.fragmentView != null && !this.I5) {
            int childCount = this.A0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof rl1) {
                        rl1 rl1Var = (rl1) childAt;
                        z77 messageObject = rl1Var.getMessageObject();
                        if (this.e8 != Integer.MAX_VALUE && messageObject != null && messageObject.e1() == this.e8 && rl1Var.T()) {
                            duc ducVar = rl1Var.J0;
                            if (!ducVar.h0 && (ducVar.e0 == 0 || (bucVar = ducVar.d0) == null || bucVar.c())) {
                                ducVar.e();
                                buc bucVar2 = ducVar.d0;
                                bucVar2.v = 600L;
                                bucVar2.b = -1L;
                                bucVar2.c = -1L;
                                ducVar.e0 = SystemClock.elapsedRealtime();
                                ducVar.f0 = false;
                                ducVar.a.invalidate();
                            }
                        }
                    }
                    if (childAt instanceof yc2) {
                        yc2 yc2Var = (yc2) childAt;
                        z77 messageObject2 = yc2Var.getMessageObject();
                        if (this.K8 != null && ((messageObject2.g4() || z77.K4(messageObject2.k)) && !messageObject2.S4() && MediaController.z().H(messageObject2))) {
                            ImageReceiver photoImage = yc2Var.getPhotoImage();
                            this.K8.setTranslationX(yc2Var.getX() + photoImage.L0);
                            this.K8.setTranslationY((this.A0.getY() + ((yc2Var.getY() + yc2Var.getPaddingTop()) + photoImage.M0)) - this.K8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.K8.getLayoutParams();
                            boolean g4 = messageObject2.g4();
                            ds1 ds1Var = this.K8;
                            if (g4) {
                                ds1Var.setTag(2131296593, null);
                                if (layoutParams.width != gl.c3(d8(), S7()) || layoutParams.height != gl.c3(d8(), S7())) {
                                    int c3 = gl.c3(d8(), S7());
                                    layoutParams.height = c3;
                                    layoutParams.width = c3;
                                    this.M8.setResizeMode(0);
                                    this.K8.setLayoutParams(layoutParams);
                                }
                                float c32 = (gl.c3(d8(), S7()) + (gl.x << 1)) / gl.c3(d8(), S7());
                                float c33 = yc2Var.getPhotoImage().N0 / gl.c3(d8(), S7());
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
                                ds1Var.setTag(2131296593, photoImage);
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
            if (z && this.K8 != null && (z77Var = MediaController.z().v0) != null && z77Var.T == 0) {
                if (!z3) {
                    if (this.B3 && z77.K4(z77Var.k)) {
                        MediaController.z().m(true, true, false, false);
                        return;
                    }
                    this.K8.setTranslationY((-gl.c3(d8(), S7())) - 100);
                    this.fragmentView.invalidate();
                    if (z77Var.g4() || z77.K4(z77Var.k)) {
                        if (!this.B3 && MediaController.z().I0 == null) {
                            if (z2) {
                                J(z77Var.e1(), 0, 0, 0, false, true);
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
                if (!z77Var.g4() && !this.O8) {
                    this.A0.invalidate();
                }
            }
        }
    }

    public final void u5() {
        int s7 = (int) (s7(h6c.c) + this.U.getInputBubbleHeight() + this.w.d() + gl.M(9.0f) + gl.M(7.0f));
        this.Z.setFadeZoneBottom(s7);
        int b = xye.b(gl.M(36.0f) + (this.m1.getMeasuredHeight() - s7), 0, this.m1.getMeasuredHeight());
        int measuredWidth = this.m1.getMeasuredWidth();
        Rect rect = Md;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.Za, this.A0.getMeasuredWidth(), gl.M(36.0f) + ((this.A0.getMeasuredHeight() - this.ab) - s7));
    }

    public final void u6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        ov1 ov1Var;
        int i2;
        ov1 ov1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && ov1Var2.q5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    jca jcaVar = (jca) arrayList3.get(i3);
                    if (jcaVar.m == null && jcaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((jca) arrayList3.get(0)).d)) {
                    ica b = ica.b(((jca) arrayList3.get(0)).d, ov1Var2.l6, ov1Var2.F5, ov1Var2.m4, null, false, ((jca) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = ov1Var2.W6();
                    kca.B(ov1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                jca jcaVar2 = (jca) arrayList3.get(i4);
                if (jcaVar2.m != null && jcaVar2.k == null) {
                    k5 accountInstance = ov1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = jcaVar2.m;
                    HashMap hashMap = jcaVar2.n;
                    int i5 = i4;
                    kca.R(i, ov1Var2.l6, 0L, ov1Var2.i7(), accountInstance, ov1Var2.D5, ov1Var2.F5, ov1Var2.m4, ov1Var2.W6(), hashMap, botInlineResult, null, ov1Var2, z);
                    arrayList2 = arrayList;
                    ov1Var = ov1Var2;
                    arrayList2.remove(i5);
                    i2 = i5 - 1;
                } else {
                    arrayList2 = arrayList3;
                    ov1Var = ov1Var2;
                    i2 = i4;
                }
                i4 = i2 + 1;
                ov1Var2 = ov1Var;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList4 = arrayList3;
            ov1 ov1Var3 = ov1Var2;
            if (!arrayList4.isEmpty()) {
                ov1Var3.E6(((jca) arrayList4.get(0)).d, ((jca) arrayList4.get(0)).i);
                kca.W(ov1Var3.getAccountInstance(), arrayList4, ov1Var3.l6, ov1Var3.F5, ov1Var3.m4, null, ov1Var3.D5, false, true, ov1Var3.H5, null, z, i, 0, ((jca) arrayList4.get(0)).t, null, ov1Var3.W6(), 0L, false, 0L, ov1Var3.i7(), ov1Var3.y5, null, false);
                D4();
                if (i != 0) {
                    int i6 = this.h4;
                    if (i6 == -1) {
                        this.h4 = 0;
                        i6 = 0;
                    }
                    this.h4 = arrayList.size() + i6;
                    kd(true);
                }
            }
        }
    }

    public final float u7(yc2 yc2Var, float f) {
        int[] iArr = this.Zb;
        yc2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void u8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, so1 so1Var) {
        String str4;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            r8c.K0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, str, str4, charSequence, z, so1Var, new un1(this, (byte) 20)).n0 = false;
            L5(false);
            SharedPreferences sharedPreferences = fg7.s1(this.currentAccount).X3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                xd(true);
            }
        }
    }

    public final void u9(TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages) {
        long j;
        kr7 f = kr7.f(this.currentAccount);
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
        f.k(kr7.v, arrayList, valueOf, bool, bool);
    }

    public final void ua(z77 z77Var) {
        if (lgc.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = z77Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                J(messageFwdHeader.saved_from_msg_id, z77Var.e1(), 0, 0, true, true);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = z77Var.k.fwd_from.saved_from_peer;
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
        bundle.putInt("message_id", z77Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new ov1(bundle));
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
                String M0 = ue6.M0(2131745486, null);
                SpannableString spannableString = new SpannableString(rw6.o(M0, " ", str));
                spannableString.setSpan(new gq4(zsb.B8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.k0.setSearchFieldCaption(spannableString);
                this.X1.getAdapter().U(null, 0, null, false, true);
                this.k0.setSearchFieldHint(null);
                this.k0.o();
                nv6 mediaDataController = getMediaDataController();
                this.I3 = "";
                mediaDataController.a2("", this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
            }
        }
    }

    public final void uc(la7 la7Var) {
        if (this.H5 == null) {
            return;
        }
        new ka7(getParentActivity(), this.currentAccount, this.l6, la7Var, this, getResourceProvider(), 0, new ul1(this, (byte) 7)).show();
    }

    public final void ud(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.ud(boolean):void");
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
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
            jl8 jl8Var = this.Cd;
            if (jl8Var != null) {
                jl8Var.setAnimatedVisibility(this.wd.e);
            }
        } else {
            int i6 = 8;
            if (i == 3) {
                qm0 qm0Var = this.xd;
                float f3 = 1.0f - qm0Var.e;
                this.b1.setAlpha(f3);
                k02 k02Var = this.b1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                k02Var.setVisibility(i3);
                float f4 = 1.0f - qm0Var.e;
                l6c l6cVar = this.g2;
                if (l6cVar != null) {
                    l6cVar.setAlpha(f4);
                    l6c l6cVar2 = this.g2;
                    if (f4 <= 0.0f) {
                        i5 = 8;
                    }
                    l6cVar2.setVisibility(i5);
                }
            } else if (i == 4) {
                yc ycVar = this.Z3;
                qm0 qm0Var2 = this.yd;
                if (ycVar != null) {
                    float f5 = qm0Var2.e;
                    ycVar.setAlpha(f5);
                    yc ycVar2 = this.Z3;
                    if (f5 > 0.0f) {
                        i6 = 0;
                    }
                    ycVar2.setVisibility(i6);
                }
                if (qm0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                xz1 xz1Var = this.Z;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                xz1Var.setVisibility(i2);
                w5();
                if (qm0Var2.e >= 1.0f) {
                    z2 = false;
                }
                jr1 jr1Var = this.A0;
                if (z2) {
                    i4 = 0;
                }
                jr1Var.setVisibility(i4);
                D5();
                G5();
                F5();
                this.glassEngine.g();
            } else if (i == 5) {
                v5();
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.setSearchFactor(f);
                }
            } else if (i == 6) {
                A5();
            }
        }
    }

    public final void v5() {
        int i;
        if (this.p1 != null) {
            float actionModeFactor = (1.0f - this.zd.e) * (1.0f - this.actionBar.getActionModeFactor());
            float S1 = gl.S1(0.95f, 1.0f, actionModeFactor);
            this.p1.setScaleX(S1);
            this.p1.setScaleY(S1);
            this.p1.setAlpha(actionModeFactor);
            er1 er1Var = this.p1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            er1Var.setVisibility(i);
        }
    }

    public final void v6(View view) {
        w6(view, false);
    }

    public final float v7(yc2 yc2Var, float f) {
        int[] iArr = this.Zb;
        yc2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void v8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, so1 so1Var) {
        String str3;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            r8c.K0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, strArr[0], str3, charSequence, z, so1Var, new un1(this, (byte) 15)).n0 = false;
            L5(false);
            SharedPreferences sharedPreferences = fg7.s1(this.currentAccount).X3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                xd(true);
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
                    tL_messages_sendScheduledMessages.id.add(Integer.valueOf(((z77) this.w5.d.get(i)).e1()));
                }
            } else {
                tL_messages_sendScheduledMessages.id.add(Integer.valueOf(this.v5.e1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_sendScheduledMessages, new pl(this, tL_messages_sendScheduledMessages, (byte) 16));
        }
    }

    public final boolean va(yc2 yc2Var, z77 z77Var) {
        yc2 yc2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean l1;
        km m;
        Bitmap m2;
        if (yc2Var == null) {
            int childCount = this.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof yc2) {
                    yc2Var2 = (yc2) childAt;
                    if (yc2Var2.getMessageObject().T(z77Var)) {
                        break;
                    }
                }
            }
        }
        yc2Var2 = yc2Var;
        if (z77.K4(z77Var.k)) {
            Db(z77Var, true);
        }
        if (z77.K4(z77Var.k) && !z77Var.D2(true) && sja.x0 && z77Var.B() && !bh3.B(z77.B0(z77Var.k)) && !z77Var.z0 && !z77Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ud4 fileLoader = getFileLoader();
            TLRPC.Document F0 = z77Var.F0();
            fileLoader.getClass();
            ud4.K.c(new kw2(fileLoader, F0, z77Var, (byte) 26));
        }
        PhotoViewer.r0().T1(null, this, this.Da);
        z77 z77Var2 = MediaController.z().v0;
        if (yc2Var2 != null && z77Var2 != null && z77.K4(z77Var2.k)) {
            getFileLoader().e0(z77Var2.F0(), false);
            if (z77Var2.T(z77Var) && (m = yc2Var2.getPhotoImage().m()) != null && this.N8 != null && this.K8.getTag() != null && (m2 = m.m()) != null) {
                try {
                    Bitmap bitmap = this.N8.getBitmap(m2.getWidth(), m2.getHeight());
                    new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    zd4.g(th, true);
                }
            }
            MediaController.z().m(true, true, false, z77Var2.T(z77Var));
        }
        if (this.g4 == 1 && (z77.K4(z77Var.k) || z77Var.D == 1)) {
            PhotoViewer.r0().k4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.M6.size();
            for (int i2 = 0; i2 < size; i2++) {
                z77 z77Var3 = (z77) this.M6.get(i2);
                if (z77.K4(z77Var3.k) || z77Var3.D == 1) {
                    arrayList.add(0, z77Var3);
                }
            }
            l1 = PhotoViewer.r0().n1(arrayList, arrayList.indexOf(z77Var), this.l6, 0L, c(), this.fb);
        } else {
            PhotoViewer r0 = PhotoViewer.r0();
            if (z77Var.D != 0) {
                j = this.l6;
                j2 = this.d7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            l1 = r0.l1(z77Var, this, j, j2, j3, this.fb);
            if (!l1 && z) {
                getFileLoader().g(z77Var.F0());
            }
        }
        F7(false);
        MediaController.z().w0 = null;
        return l1;
    }

    public final void vb(View view, z77 z77Var, w89 w89Var, View view2, float f, float f2, k99 k99Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        k99 k99Var2;
        String str;
        TLRPC.Document e;
        z77 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        tf0 tf0Var;
        h0b h0bVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!V7() && z77Var != null) {
            if (getMessagesController().x2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (k99Var != null && k99Var.a) {
                L5(true);
                if (view == null) {
                    tf0Var = K6(z77Var.e1(), true);
                } else {
                    tf0Var = view;
                }
                String str2 = "";
                if (z2) {
                    if (tf0Var != null) {
                        try {
                            tf0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    TLRPC.Message message2 = z77Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -y1b.b(z77Var).a;
                    TLRPC.ChatFull N0 = getMessagesController().N0(j);
                    if (N0 != null && !N0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
                        p31 b0 = p31.b0(this);
                        if (M0 != null) {
                            str2 = M0.title;
                        }
                        b0.Q(2131624223, 36, gl.T2(ue6.a0(null, null, 2131744681, str2))).k(true);
                        return;
                    }
                    d2b d2bVar = f2b.v(this.currentAccount, false).B;
                    if (d2bVar != null) {
                        d2bVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.l6;
                    if (N0 != null && !N0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    z4b z4bVar = new z4b(parentActivity, i3, j2, this, z77Var, arrayList, z6, false, 0L, this.Da);
                    z77Var.e1();
                    z4bVar.L1 = this;
                    z4bVar.M1 = tf0Var;
                    z4bVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -y1b.b(z77Var).a;
                TLRPC.ChatFull N02 = getMessagesController().N0(j3);
                if (N02 != null && !N02.paid_reactions_available) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j3));
                    p31 b02 = p31.b0(this);
                    if (M02 != null) {
                        str2 = M02.title;
                    }
                    b02.Q(2131624223, 36, gl.T2(ue6.a0(null, null, 2131744681, str2))).k(true);
                    return;
                }
                d2b c0 = f2b.v(this.currentAccount, false).c0(z77Var, this, 1L, true, true, null);
                if (c0 != null && (tf0Var instanceof tf0)) {
                    if (this.pd == null) {
                        this.pd = new h0b(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        h0bVar = null;
                    } else {
                        ViewParent parent = this.pd.getParent();
                        h0b h0bVar2 = this.pd;
                        if (parent != layoutContainer) {
                            gl.C2(h0bVar2);
                            layoutContainer.addView(this.pd, rxe.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(h0bVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.pd.bringToFront();
                        }
                        h0bVar = this.pd;
                    }
                    h0bVar.setMessageCell((tf0) tf0Var);
                    c0.o = h0bVar;
                    h0bVar.J = false;
                    h0bVar.b(1.0f, null);
                    tf0Var.getLocationInWindow(new int[2]);
                    h0bVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (tf0Var instanceof yc2) {
                        i = ((yc2) tf0Var).W;
                    } else {
                        i = 0;
                    }
                    h0bVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = z77Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new kp8((e) this, 24, true).show();
            } else {
                if (z77Var.w2() && k99Var != null) {
                    for (int i4 = 0; i4 < z77Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = z77Var.k.reactions.results.get(i4);
                        if (k99Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !ae2.V(chat) && !ae2.w(26, this.e)) {
                    et2.u(null, 2131745311, p31.b0(this), 2131624007, 36);
                    return;
                }
                g99.b(false);
                int size = z77Var.y0().size();
                boolean G5 = z77Var.G5(k99Var, z2);
                int e1 = z77Var.e1();
                long c1 = z77Var.c1();
                fl6 fl6Var = this.P6;
                if (fl6Var.f(c1) != null && (b = ((u77) fl6Var.f(z77Var.c1())).b(9)) != null) {
                    e1 = b.e1();
                }
                int i5 = e1;
                if (G5) {
                    tf0 K6 = K6(i5, true);
                    if (!sja.s1 && K6 != null && k99Var != null && !getUserConfig().p() && size == 1) {
                        sja.B(true);
                        long j4 = k99Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(i7).r.get(k99Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = vl.e(i7, j4);
                        }
                        if (e != null) {
                            h31 q = p31.b0(this).q(e, ue6.M0(2131752175, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (w89Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        g99.d(this, w89Var, K6, view2, f, f2, k99Var, i8, i2);
                    }
                }
                if (G5 && k99Var != null && (str = k99Var.f) != null) {
                    gl.h2(ue6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(z77Var.y0());
                kca sendMessagesHelper = getSendMessagesHelper();
                if (G5) {
                    k99Var2 = k99Var;
                } else {
                    k99Var2 = null;
                }
                mq1 mq1Var = new mq1(this, z4, z, i5, G5, w89Var, f, f2, k99Var, z77Var);
                this.bd = mq1Var;
                sendMessagesHelper.r0(z77Var, arrayList2, k99Var2, z2, z3, this, mq1Var);
                if (z || z4) {
                    Wc(z77Var, true);
                    this.bd.run();
                }
                if (!z4) {
                    gl.e3(this.bd, 50L);
                }
            }
        }
    }

    public final void vc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.Qb == null) {
            us1 us1Var = new us1(this, this, getParentActivity(), this.currentAccount, this.Da);
            this.Qb = us1Var;
            us1Var.setPadding(gl.M(4.0f), gl.M(24.0f), gl.M(4.0f), gl.M(0.0f));
            this.Qb.setDelegate(new vs1(this));
            this.Qb.setTop(true);
            int i2 = 0;
            this.Qb.setClipChildren(false);
            this.Qb.setClipToPadding(false);
            this.Qb.setVisibility(0);
            us1 us1Var2 = this.Qb;
            if (us1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745592;
            } else {
                i = 2131745591;
            }
            us1Var2.setHint(ue6.M0(i, null));
            this.m1.addView(this.Qb, rxe.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.Qb.m(null, null, true);
            this.Qb.setTranslationY(-gl.M(12.0f));
            this.Qb.setScaleY(0.4f);
            this.Qb.setScaleX(0.4f);
            this.Qb.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(q53.h).start();
            rd();
            us1 us1Var3 = this.Qb;
            float f = this.V9;
            ms1 ms1Var = this.D1;
            if (ms1Var != null) {
                i2 = ms1Var.getCurrentHeight();
            }
            us1Var3.setTranslationY(f + i2);
        }
    }

    public final void vd() {
        wd(false);
    }

    public final kj5 w4(float f, int i, int i2, boolean z) {
        long j;
        kj5 kj5Var = new kj5(getParentActivity(), i);
        kj5Var.q(true);
        kj5Var.h = gl.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        kj5Var.d = j;
        kj5Var.U = true;
        kj5Var.e = true;
        kj5Var.j(z);
        kj5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        kj5Var.v0 = gl.M(4.0f);
        kj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        kj5Var.l(this.L);
        FrameLayout.LayoutParams e = rxe.e(-1, 150, 55);
        cu1 cu1Var = this.m1;
        if (i2 >= 0) {
            cu1Var.addView(kj5Var, i2, e);
            return kj5Var;
        }
        cu1Var.addView(kj5Var, e);
        return kj5Var;
    }

    public final void w5() {
        boolean z;
        vr1 vr1Var;
        if (this.Ca != null) {
            return;
        }
        int i = 0;
        if (this.yd.e >= 1.0f && ((vr1Var = this.F1) == null || vr1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        ev8 ev8Var = this.m1.M;
        if (!z) {
            i = 4;
        }
        ev8Var.setVisibility(i);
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
            ci5 a = ci5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.K3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            bi5 b = a.b(this.d4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                kr7.f(a.a).k(kr7.I0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((z77) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        nv6 mediaDataController = getMediaDataController();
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
        lc(false);
    }

    public final void w8() {
        TLRPC.UserFull userFull;
        boolean z;
        if (getParentActivity() != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                if (ae2.j(chat) && !this.e.monoforum) {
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
                String M0 = ue6.M0(2131743489, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131743490, null);
                alertDialog$Builder.j(ue6.M0(2131743491, null), new sl1(this, (byte) 19));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                showDialog(hdVar);
            } else if (!this.V4.isEmpty()) {
                fg7.s1(this.currentAccount).X3.edit().putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
                ed(0, true);
            }
        }
    }

    public final void w9(u77 u77Var, z77 z77Var, int i, int i2) {
        if (u77Var != null) {
            ArrayList arrayList = u77Var.d;
            if (!arrayList.isEmpty()) {
                kca.B(this.currentAccount).t((z77) arrayList.get(0), this, i, i2);
                return;
            }
        }
        kca.B(this.currentAccount).t(z77Var, this, i, i2);
    }

    public final void wa(boolean z) {
        wn5 wn5Var;
        int i;
        if (getParentActivity() != null && (wn5Var = this.parentLayout) != null && wn5Var.getLastFragment() == this && !this.V4.isEmpty()) {
            Bundle bundle = new Bundle();
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                bundle.putLong("chat_id", chat.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            ov1 ov1Var = new ov1(bundle);
            ov1Var.V4 = new ArrayList(this.V4);
            ov1Var.X4 = new HashMap(this.X4);
            int size = this.V4.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.V4.get(i2);
                z77 z77Var = (z77) this.X4.get(num);
                z77 z77Var2 = (z77) this.G6[0].get(num.intValue());
                if (z77Var == null) {
                    z77Var = z77Var2;
                } else if (z77Var2 != null) {
                    z77Var.z0 = z77Var2.z0;
                    z77Var.y0 = z77Var2.y0;
                }
                if (z77Var != null) {
                    ov1Var.X4.put(num, z77Var);
                    ov1Var.fd();
                }
            }
            ov1Var.d5 = this.d5;
            if (this.x4) {
                i = this.V4.size();
            } else {
                i = this.e5;
            }
            ov1Var.e5 = i;
            ov1Var.g5 = this.g5;
            ov1Var.t8 = this.t8;
            ov1Var.s8 = this.s8;
            ov1Var.p9 = new et1(this, ov1Var);
            if (z) {
                presentFragmentAsPreview(ov1Var);
                o5();
                return;
            }
            presentFragment(ov1Var, false);
        }
    }

    public final void wb() {
        u07[] u07VarArr;
        rv1 rv1Var;
        qv1 qv1Var;
        zv1[] zv1VarArr;
        mv1 mv1Var = this.Da;
        if (mv1Var != null) {
            mv1Var.s();
        }
        yq1 yq1Var = this.y;
        if (yq1Var != null) {
            yq1Var.d();
        }
        yq1 yq1Var2 = this.x;
        if (yq1Var2 != null) {
            yq1Var2.d();
        }
        yq1 yq1Var3 = this.E;
        if (yq1Var3 != null) {
            yq1Var3.d();
        }
        as1 as1Var = this.a0;
        if (as1Var != null) {
            as1Var.updateColors();
        }
        r41 r41Var = this.Y1;
        if (r41Var != null) {
            r41Var.O();
        }
        jr1 jr1Var = this.A0;
        if (jr1Var != null) {
            int childCount = jr1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof yc2) {
                    ((yc2) childAt).A0(0);
                } else if (childAt instanceof rl1) {
                    ((rl1) childAt).setInvalidateColors(true);
                }
            }
        }
        m8 m8Var = this.i9;
        if (m8Var != null && m8Var.getContentView() != null) {
            View contentView = this.i9.getContentView();
            int themedColor = getThemedColor(zsb.G8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        si8 si8Var = this.O2;
        if (si8Var != null) {
            si8Var.d();
        }
        bs1 bs1Var = this.b0;
        if (bs1Var != null && bs1Var.getEditView() != null) {
            for (zv1 zv1Var : this.b0.getEditView().a) {
                if (zv1Var != null) {
                    zv1Var.d();
                }
            }
        }
        r7 r7Var = this.j0;
        if (r7Var != null) {
            r7Var.V();
        }
        ur1 ur1Var = this.m2;
        if (ur1Var != null) {
            ur1Var.updateColors();
        }
        er1 er1Var = this.p1;
        if (er1Var != null) {
            er1Var.updateColors();
        }
        cu1 cu1Var = this.m1;
        if (cu1Var != null) {
            cu1Var.M();
            ev8 ev8Var = this.m1.M;
            if (ev8Var != null) {
                ev8Var.invalidate();
            }
        }
        k02 k02Var = this.b1;
        if (k02Var != null) {
            ul0 ul0Var = k02Var.s;
            if (ul0Var != null) {
                ul0Var.updateColors();
            }
            zsb.w0(null, zsb.d6, false);
            k02Var.invalidate();
        }
        zjb zjbVar = this.s1;
        if (zjbVar != null) {
            zjbVar.updateColors();
        }
        er1 er1Var2 = this.p1;
        if (er1Var2 != null && er1Var2.getTimeItem() != null) {
            this.p1.getTimeItem().invalidate();
        }
        bb2 bb2Var = this.U;
        if (bb2Var != null) {
            bb2Var.updateColors();
        }
        j02 j02Var = this.y1;
        if (j02Var != null) {
            for (u07 u07Var : j02Var.e) {
                if (u07Var != null && (qv1Var = (rv1Var = (rv1) u07Var.b).b) != null) {
                    qv1Var.updateColors();
                    rv1Var.invalidate();
                }
            }
        }
        es1 es1Var = this.d1;
        if (es1Var != null) {
            es1Var.updateColors();
        }
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((ul0) it.next()).updateColors();
        }
        this.m1.invalidate();
        Iterator it2 = this.F.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void wc(z77 z77Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().E2(z77.B0(z77Var.k))) {
            TLRPC.Message message = z77Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = z77Var.B2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = z77Var.v;
                    if (z77Var.B2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = z77Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && sja.I <= 2 && !this.H9 && this.I9 <= this.a0.getTop() - gl.M(60.0f)) {
                    this.H9 = true;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    int i = sja.I + 1;
                    sja.I = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.G9 == null) {
                        gt1 gt1Var = new gt1(this, this.Da, getParentActivity());
                        this.G9 = gt1Var;
                        this.m1.addView(gt1Var, rxe.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.G9.c();
                }
            }
        }
    }

    public final void wd(boolean z) {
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
                if (!ae2.e0(this.currentAccount, this.e) && !ae2.f0(this.currentAccount, this.f)) {
                    if (!lgc.B(this.f) && ((!i8() || this.x4) && p2)) {
                        mutate = getThemedDrawable("drawableMuteIcon");
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231949).mutate();
                    int i2 = zsb.H6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.R0 = mutate;
                    this.O0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null) {
                        drawable = this.p1.c(bh3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !lgc.D(user)) {
                            drawable = this.p1.c(bh3.c(this.f));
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
                        this.t1.d(ue6.M0(2131743496, null));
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
                            p7Var2.d(ue6.M0(2131748060, null));
                            this.t1.b(2131232420);
                        } else {
                            p7Var2.d(ue6.M0(2131748060, null));
                            this.t1.b(2131232374);
                        }
                    }
                }
                rd2 rd2Var = this.x1;
                if (rd2Var != null) {
                    rd2Var.e(this.l6, c(), null);
                }
            }
        }
    }

    public final void x4(z77 z77Var, Integer num) {
        z77 z77Var2 = z77Var.C;
        if (z77Var2 != null) {
            int e1 = z77Var2.e1();
            SparseArray sparseArray = this.I6;
            ArrayList arrayList = (ArrayList) sparseArray.get(e1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(e1, arrayList);
            }
            int e12 = z77Var.e1();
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
        fy1 fy1Var;
        float inputBubbleHeight = this.U.getInputBubbleHeight() + gl.M(15.0f) + s7(h6c.c) + this.w.d();
        as1 as1Var = this.a0;
        if (as1Var != null && (fy1Var = as1Var.n0) != null) {
            fy1Var.setTranslationY(-inputBubbleHeight);
        }
        sr1 sr1Var = this.X1;
        if (sr1Var != null) {
            if (sr1Var.g()) {
                f = gl.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            sr1Var.setTranslationY(f);
        }
    }

    public final void x6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        j02 j02Var;
        yc2 yc2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.b9;
        if (view instanceof yc2) {
            yc2 yc2Var2 = (yc2) view;
            yc2Var2.setInvalidatesParent(z3);
            if (z3) {
                hb(yc2Var2);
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
                cz9.d(new dm1(this, (byte) 1));
            }
        } else {
            float f3 = this.Z8;
            this.d9 = f3 / max;
            this.a9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new en1(this, max, (byte) 0));
        if ((!z3 || z2) && (j02Var = this.y1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(j02Var, property, f2));
        }
        this.h9.playTogether(arrayList);
        this.h9.setInterpolator(q53.h);
        this.h9.setDuration(320L);
        View view2 = this.b9;
        if (view2 instanceof yc2) {
            yc2Var = (yc2) view2;
        } else {
            yc2Var = null;
        }
        this.h9.addListener(new pw(this, z3, yc2Var, (byte) 1));
        if (this.b9 != null && this.c9 <= 0.0f) {
            Mb(null);
        }
        this.h9.start();
    }

    public final void x7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.x7():void");
    }

    public final void x8() {
        if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 5) {
            if (!this.Uc) {
                this.Uc = true;
                fg7 messagesController = getMessagesController();
                long j = this.l6;
                dm1 dm1Var = new dm1(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_messages_reportNotSpam tL_messages_reportNotSpam = new TLRPC.TL_messages_reportNotSpam();
                TLRPC.InputPeer j1 = messagesController.j1(j);
                tL_messages_reportNotSpam.peer = j1;
                if (j1 instanceof TLRPC.TL_inputPeerEmpty) {
                    dm1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tL_messages_reportNotSpam, new zb7(messagesController, j, dm1Var, (byte) 9));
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
            SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
            edit.putBoolean("dialog_bar_archived" + this.l6, false);
            edit.putBoolean("dialog_bar_block" + this.l6, false);
            edit.putBoolean("dialog_bar_report" + this.l6, false);
            edit.commit();
            xd(false);
            lt7 notificationsController = getNotificationsController();
            long j2 = this.l6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = lt7.p(j2, c, false);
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
                fl6 fl6Var = new fl6();
                while (true) {
                    int size = this.s8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.s8;
                    if (i < size) {
                        fl6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        mw5 mw5Var = new mw5(getParentActivity(), this.currentAccount, fl6Var, this.s8.id, this, this.Da);
                        mw5Var.b2 = new sl1(this, (byte) 23);
                        mw5Var.show();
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
            fv2 fv2Var = new fv2(bundle);
            fv2Var.P = new sl1(this, (byte) 24);
            presentFragment(fv2Var);
        }
    }

    public final void x9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, p pVar) {
        try {
            fl6 fl6Var = new fl6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new z77(this.currentAccount, tL_message, false, false));
            fl6Var.k(bh3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().O1().k.c(fl6Var, new xj1(fl6Var, pVar, (byte) 16), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void xa(long j) {
        int i;
        boolean z;
        cy9 cy9Var;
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
                dy9 F1 = getMessagesController().F1();
                long c = c();
                ArrayList arrayList = F1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        cy9Var = (cy9) arrayList.get(i2);
                        if (cy9Var.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        cy9Var = null;
                        break;
                    }
                }
                if (cy9Var != null && !cy9Var.i) {
                    F1.f(c, null);
                }
            }
            M6();
            ud(true);
            er1 er1Var = this.p1;
            if (er1Var != null) {
                er1Var.n(true);
                this.p1.b();
            }
            n5c n5cVar = this.n0;
            if (n5cVar != null) {
                n5cVar.setCurrentTopic(j);
                n5c n5cVar2 = this.n0;
                if (this.j0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                n5cVar2.setMenuAvailable(z);
            }
            xd(true);
            Nc(true);
            D7(true);
            C7(true);
            as1 as1Var = this.a0;
            if (as1Var != null) {
                as1Var.N0(false);
                this.a0.y2(true);
            }
            G4(true, true);
            fv1 fv1Var = this.nd;
            if (fv1Var != null && this.actionBar.o0) {
                fv1Var.k(null);
            }
        }
    }

    public final void xb(TLRPC.Document document) {
        String V;
        if (document == null || (V = z77.V(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = V.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        ica b = ica.b(V, this.l6, this.F5, this.m4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = W6();
        kca.B(this.currentAccount).q0(b);
        D4();
    }

    public final void xc(boolean z, boolean z2) {
        as1 as1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.H2 != null) && this.g4 == 0 && (as1Var = this.a0) != null && as1Var.getAudioVideoButtonContainer() != null && this.a0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                kj5 kj5Var = this.H2;
                if (kj5Var == null) {
                    int indexOfChild = this.m1.indexOfChild(this.U);
                    if (indexOfChild != -1) {
                        kj5Var = w4(310.0f, 3, indexOfChild + 1, false);
                        this.H2 = kj5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    kj5Var.f(true);
                    return;
                }
                if (this.a0.T2) {
                    if (z2) {
                        i = 2131749036;
                    } else {
                        i = 2131749038;
                    }
                    kj5Var.u(ue6.M0(i, null));
                } else {
                    kj5Var.u(ue6.M0(2131749037, null));
                }
                this.H2.y(this.a0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void xd(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.xd(boolean):void");
    }

    @Override
    public final boolean y() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final void y4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.y4():void");
    }

    public final void y5() {
        float d;
        boolean z;
        if (this.A0 != null) {
            if (this.ob && this.Ca == null) {
                d = gl.n;
            } else {
                d = this.w.d() + s7(h6c.c) + gl.M(16.0f) + this.ab + this.sd;
            }
            int i = (int) this.R9;
            l6c l6cVar = this.g2;
            if (l6cVar != null) {
                l6cVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            xl6 xl6Var = this.z0;
            if (!this.A0.W1 && this.yb == 0) {
                z = true;
            } else {
                z = false;
            }
            jr1 jr1Var = (jr1) xl6Var.b;
            int i2 = (int) d;
            int paddingTop = jr1Var.getPaddingTop();
            int paddingBottom = jr1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = jr1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = jr1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        gl.K(jr1Var, new yd(xl6Var, i3, (byte) 26));
                    }
                }
                jr1Var.setPadding(jr1Var.getPaddingLeft(), i, jr1Var.getPaddingRight(), i2);
            }
            g02 g02Var = this.c4;
            if (g02Var != null) {
                RectF rectF = g02Var.b;
                rectF.set(s7(h6c.b), i - this.I, 0.0f, d - this.ab);
                g02Var.c.set(rectF.left, rectF.top, g02Var.getMeasuredWidth() - rectF.right, g02Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void y6(Runnable runnable) {
        kr7.f(this.currentAccount).d(runnable);
    }

    public final boolean y7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.o6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    z77 z77Var = (z77) sparseArrayArr[i].valueAt(i2);
                    if (z77Var != null && (message = z77Var.k) != null && message.noforwards) {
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
        ov1 ov1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic f;
        if (num.intValue() != c()) {
            this.md = false;
            km1 km1Var = this.Gc;
            if (km1Var != null) {
                gl.r(km1Var);
                this.Gc.run();
                this.Gc = null;
            }
            xv1 xv1Var = this.Jc;
            if (xv1Var != null && num.intValue() == 0) {
                xv1Var.b(0, 0L);
            }
            l6c l6cVar = this.g2;
            long intValue = num.intValue();
            ArrayList l = fg7.s1(l6cVar.e).h4.l(-l6cVar.f);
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
                    arrayList.add(new z77(getCurrentAccount(), message, false, false));
                    ov1Var = this;
                    ov1Var.Nb(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                } else {
                    ov1Var = this;
                    ov1Var.r4 = null;
                    ov1Var.p4 = null;
                    ov1Var.m4 = null;
                    ov1Var.F5 = null;
                    ov1Var.A4 = 0;
                    ov1Var.B4 = 0;
                    ov1Var.C4 = 0;
                    ov1Var.s4 = 0L;
                    ov1Var.t4 = 0;
                    ov1Var.u4 = null;
                    ov1Var.x4 = false;
                    ov1Var.v4 = false;
                }
                xt1 xt1Var = ov1Var.D0;
                if (xt1Var != null) {
                    if (xt1Var.J >= 0 && !xt1Var.I()) {
                        xt1 xt1Var2 = ov1Var.D0;
                        xt1Var2.s(xt1Var2.J);
                    } else {
                        xt1 xt1Var3 = ov1Var.D0;
                        if (xt1Var3.J < 0 && xt1Var3.I()) {
                            ov1Var.D0.i(0);
                        }
                    }
                    ov1Var.D0.O();
                }
                ov1Var.M6();
                ov1Var.ud(true);
                ov1Var.p1.n(true);
                if (tL_forumTopic2 != null) {
                    ov1Var.Ad();
                } else {
                    ov1Var.p1.b();
                }
                ov1Var.g2.setCurrentTopic(ov1Var.c());
                ov1Var.xd(true);
                ov1Var.Nc(true);
                ov1Var.getMessagesController().X4(-ov1Var.a(), ov1Var.c());
                ov1Var.Ya();
                ov1Var.D7(true);
                ov1Var.C7(true);
                ov1Var.G4(true, true);
                if (ov1Var.a0 != null) {
                    if (!lgc.w(ov1Var.f)) {
                        ov1Var.a0.N0(false);
                    }
                    ov1Var.a0.y2(true);
                }
                if (tL_forumTopic2 != null) {
                    ov1Var.getMessagesController().h4.k(ov1Var.l6, tL_forumTopic2.id);
                    i = tL_forumTopic2.unread_reactions_count;
                } else {
                    i = 0;
                }
                ov1Var.A1 = i;
                if (tL_forumTopic2 != null) {
                    i2 = tL_forumTopic2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                ov1Var.B1 = i2;
                ov1Var.hd(false);
                ov1Var.gd(false);
                ov1Var.yd();
                fv1 fv1Var = ov1Var.nd;
                if (fv1Var != null && ov1Var.actionBar.o0) {
                    fv1Var.k(null);
                }
                if (lgc.w(ov1Var.f)) {
                    ov1Var.getMediaDataController().L0(ti7.a(ov1Var.l6, num.intValue()), true);
                }
            }
        }
    }

    public final void y9() {
        fg7 messagesController = getMessagesController();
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
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && wn5Var.getLastFragment() == this) {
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
            ov1 ov1Var = new ov1(bundle);
            if (this.x4) {
                qq4.a(ov1Var, ti7.a(a(), c()));
            }
            ov1Var.p9 = new fr1(this);
            presentFragment(ov1Var, false);
        }
    }

    public final void yb(TLRPC.BotInlineResult botInlineResult, boolean z, int i, long j) {
        long j2;
        String str;
        sr1 sr1Var = this.X1;
        if (sr1Var == null) {
            return;
        }
        TLRPC.User user = sr1Var.getAdapter().x0;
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
        z77 z77Var = this.F5;
        z77 z77Var2 = this.m4;
        kca.R(i, j3, j, i7(), accountInstance, this.D5, z77Var, z77Var2, W6(), hashMap, botInlineResult, null, this, z);
        this.a0.setFieldText("");
        C7(false);
        getMediaDataController().w0(j2, false);
    }

    public final boolean yc(z77 z77Var) {
        if (this.g4 == 0 && z77Var != null && z77Var.a5()) {
            return true;
        }
        return false;
    }

    public final void yd() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        p7 p7Var = this.w0;
        if (p7Var != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && ae2.i(this.currentAccount, chat, this.r4) && (tL_forumTopic = this.r4) != null && !tL_forumTopic.closed) {
                i = 0;
            } else {
                i = 8;
            }
            p7Var.e(i);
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
            zd4.g(e, true);
        }
    }

    public final void z4(z77 z77Var, z77 z77Var2) {
        long D1 = z77Var.D1();
        if (D1 != 0) {
            fl6 fl6Var = this.O6;
            ArrayList arrayList = (ArrayList) fl6Var.f(D1);
            if (arrayList == null) {
                arrayList = nf4.t(fl6Var, D1);
            }
            arrayList.add(z77Var);
            if (z77Var2 != null) {
                arrayList.remove(z77Var2);
            }
        }
    }

    public final void z5() {
        FrameLayout frameLayout = this.f1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.U.getInputBubbleHeight() + c + gl.M(9.0f)) * (-0.5f));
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
        n5c n5cVar = this.n0;
        if (n5cVar != null) {
            f = n5cVar.getProgress() * this.n0.getContentWidth();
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
        paint.setColor(zsb.p1(this.n0.getProgress(), getThemedColor(zsb.d6)));
        canvas.drawCircle((n7.getWidth() / 2.0f) + x2, (n7.getHeight() / 2.0f) + y, gl.M(23.0f), this.Ob);
        canvas.save();
        canvas.translate(x2, y);
        n7.draw(canvas);
        canvas.restore();
    }

    public final boolean z7() {
        du1 du1Var = this.w9;
        if (du1Var != null && du1Var.w()) {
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
                getMessagesController().h4.k(this.l6, bh3.n(f.from_id));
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
            ud(true);
            this.p1.n(true);
            this.p1.b();
            this.g2.setCurrentTopic(l.longValue());
            xd(true);
            Nc(true);
            getMessagesController().X4(-a(), c());
            E7(true);
            C7(true);
            as1 as1Var = this.a0;
            if (as1Var != null) {
                as1Var.N0(false);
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
            hd(false);
            gd(false);
            yd();
            fv1 fv1Var = this.nd;
            if (fv1Var != null && this.actionBar.o0) {
                fv1Var.k(null);
            }
        }
    }

    public final void z9(int i, Boolean bool, TLRPC.WebPage webPage, TL_account.getWebPagePreview getwebpagepreview) {
        z77 z77Var;
        z77 z77Var2;
        if (this.ec != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.Y5 = webPage;
            String str = getwebpagepreview.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.Y5 = null;
                d87 d87Var = this.x5;
                if (d87Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.a0.getFieldText();
                    z77 z77Var3 = this.F5;
                    if (z77Var3 == this.m4) {
                        z77Var2 = null;
                    } else {
                        z77Var2 = z77Var3;
                    }
                    d87Var.e(i2, null, fieldText, z77Var2, this.D5, this.H5);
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
            d87 d87Var2 = this.x5;
            if (d87Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.a0.getFieldText();
                z77 z77Var4 = this.F5;
                if (z77Var4 == this.m4) {
                    z77Var = null;
                } else {
                    z77Var = z77Var4;
                }
                d87Var2.e(i3, null, fieldText2, z77Var, this.D5, this.H5);
            }
            ec(true, this.Y5, false);
            return;
        }
        this.Y5 = null;
        C6();
    }

    public final void za(TLRPC.Chat chat) {
        boolean z;
        kj5 kj5Var = this.K1;
        if (kj5Var != null && kj5Var.W) {
            kj5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        kj5 kj5Var2 = this.L1;
        if (kj5Var2 != null && kj5Var2.W) {
            kj5Var2.f(true);
            z = true;
        }
        if (z) {
            gl.e3(new xj1(this, chat, (byte) 15), 200L);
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
            bs2 bs2Var = this.f0;
            if (bs2Var != null) {
                bs2Var.b(false);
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
            ld(0, 0, -1);
            Nc(false);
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
        ed(0, true);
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

    public final void zc(float f) {
        View view = this.x9;
        if (view instanceof yc2) {
            ((yc2) view).setSlidingOffset(f);
        } else if (view instanceof rl1) {
            ((rl1) view).setWalletSlidingOffset(f);
        }
    }

    public final void zd() {
        TLRPC.TL_forumTopic tL_forumTopic;
        er1 er1Var = this.p1;
        if (er1Var != null && (tL_forumTopic = this.r4) != null) {
            er1Var.setTitle(tL_forumTopic.title);
        }
        Ad();
    }

    @Override
    public final void S() {
    }

    public void ja(boolean z) {
    }
}
